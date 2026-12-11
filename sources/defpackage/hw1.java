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
public class hw1 extends e implements nu7, ul3, li6, x42, r02, lo4, jw5, za4 {
    public static int Qd = 22;
    public static float Rd = 1.4f;
    public static int Sd = 10;
    public static Pattern Td;
    public static Pattern Ud;
    public static Pattern Vd;
    public static final int[] Wd = {ru7.x, ru7.y, ru7.z, ru7.A, ru7.b0, ru7.E0, ru7.v0, ru7.Y0, ru7.g1, ru7.V1, ru7.F, ru7.s, ru7.W, ru7.G0, ru7.H0, ru7.E4, ru7.j3, ru7.u4, ru7.K};
    public static boolean Xd = false;
    public static final Rect Yd = new Rect();
    public fs1 A0;
    public int A1;
    public xl5 A2;
    public boolean A3;
    public int A4;
    public x97 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public boolean A9;
    public h99 Aa;
    public String Ab;
    public CharacterStyle Ac;
    public boolean Ad;
    public hs1 B0;
    public int B1;
    public xl5 B2;
    public boolean B3;
    public int B4;
    public x97 B5;
    public int B6;
    public int B7;
    public boolean B8;
    public float B9;
    public uf2 Ba;
    public String Bb;
    public String Bc;
    public float Bd;
    public is1 C0;
    public e41 C1;
    public xl5 C2;
    public boolean C3;
    public int C4;
    public ca7 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public float C9;
    public z5a Ca;
    public boolean Cb;
    public u11 Cc;
    public float Cd;
    public qu1 D0;
    public ht1 D1;
    public xl5 D2;
    public TLRPC.User D3;
    public dn1 D4;
    public wv1 D5;
    public int D6;
    public boolean D7;
    public String D8;
    public VelocityTracker D9;
    public boolean Da;
    public final pn1 Db;
    public boolean Dc;
    public final on0 Dd;
    public ur1 E;
    public bt1 E0;
    public ts1 E1;
    public td2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public ca7 E8;
    public boolean E9;
    public mg2 Ea;
    public ca7 Eb;
    public wz Ec;
    public final on0 Ed;
    public final lg9 F;
    public boolean F0;
    public rs1 F1;
    public int F2;
    public sc9 F3;
    public final ArrayList F4;
    public ca7 F5;
    public final ArrayList F6;
    public int F7;
    public ca7 F8;
    public boolean F9;
    public fw1 Fa;
    public boolean Fb;
    public boolean Fc;
    public final on0 Fd;
    public final lg9 G;
    public hc6 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public int G8;
    public zt1 G9;
    public hw1 Ga;
    public boolean Gb;
    public boolean Gc;
    public final on0 Gd;
    public final ct3 H;
    public TextView H0;
    public boolean H1;
    public xl5 H2;
    public boolean H3;
    public boolean H4;
    public ca7 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public fw1 Ha;
    public int Hb;
    public final RectF Hc;
    public final on0 Hd;
    public final int I;
    public ny0 I0;
    public ik5 I1;
    public xl5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public pn1 I7;
    public boolean I8;
    public float I9;
    public w02 Ia;
    public int Ib;
    public ce Ic;
    public final on0 Id;
    public final v45 J;
    public RadialProgressView J0;
    public ce J1;
    public xl5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public String J8;
    public ps1 J9;
    public final de2 Ja;
    public int Jb;
    public long Jc;
    public final on0 Jd;
    public final v45 K;
    public int K0;
    public xl5 K1;
    public fvc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public zs1 K8;
    public td2 K9;
    public TLRPC.TL_channels_sendAsPeers Ka;
    public boolean Kb;
    public final pn1 Kc;
    public final vtf Kd;
    public tm0 L;
    public int L0;
    public xl5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final vn6 L6;
    public boolean L7;
    public td2 L8;
    public an4 L9;
    public TL_account.resolvedBusinessChatLinks La;
    public c01 Lb;
    public int Lc;
    public final Rect Ld;
    public tm0 M;
    public int M0;
    public xl5 M1;
    public tt1 M2;
    public int M3;
    public ca7 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public fy M8;
    public boolean M9;
    public boolean Ma;
    public qd4 Mb;
    public boolean Mc;
    public final List Md;
    public final w45 N;
    public int N0;
    public xl5 N1;
    public k91 N2;
    public UndoView N3;
    public int N4;
    public boolean N5;
    public final SparseArray N6;
    public int N7;
    public TextureView N8;
    public boolean N9;
    public boolean Na;
    public k7d Nb;
    public Pattern Nc;
    public boolean Nd;
    public tm0 O;
    public int O0;
    public xl5 O1;
    public yl8 O2;
    public st1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final vn6 O6;
    public int O7;
    public boolean O8;
    public ValueAnimator O9;
    public float Oa;
    public boolean Ob;
    public ca7 Oc;
    public oo8 Od;
    public ce P;
    public Drawable P0;
    public xl5 P1;
    public boolean P2;
    public e41 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final vn6 P6;
    public int P7;
    private Path P8;
    public ValueAnimator P9;
    public final lt0 Pa;
    public int Pb;
    public gn1 Pc;
    public final Rect Pd;
    public boolean Q;
    public Drawable Q0;
    public fu1 Q1;
    public final lf0[] Q2;
    public boolean Q3;
    public pn1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final pn1 Q8;
    public boolean Q9;
    public final lt1 Qa;
    public int Qb;
    public ArrayList Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final gw1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public final r45 R8;
    public float R9;
    public int Ra;
    public boolean Rb;
    public final jj2 Rc;
    public k91 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final kua[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public int S7;
    public tm0 S8;
    public float S9;
    public int Sa;
    public boolean Sb;
    public final qw1 Sc;
    public zs1 T;
    public int T0;
    public fi1 T1;
    public final vv1[] T2;
    public m54 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public boolean T7;
    public Bitmap T8;
    public int T9;
    public pn1 Ta;
    public vn6 Tb;
    public boolean Tc;
    public wb2 U;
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
    public boolean Ua;
    public vn6 Ub;
    public boolean Uc;
    public View V;
    public final Set V0;
    public wz V1;
    public int V2;
    public ca7 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Paint V8;
    public float V9;
    public boolean Va;
    public boolean Vb;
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
    public long Wa;
    public boolean Wb;
    public long Wc;
    public FrameLayout X;
    public boolean X0;
    public os1 X1;
    public boolean X2;
    public ca7 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public Paint X8;
    public float X9;
    public int Xa;
    public Paint Xb;
    public boolean Xc;
    public final v3d Y;
    public xl5 Y0;
    public o51 Y1;
    public ImageView Y2;
    public ca7 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public final Paint Y8;
    public boolean Y9;
    public int Ya;
    public long Yb;
    public boolean Yc;
    public q02 Z;
    public xl5 Z0;
    public m7 Z1;
    public RadialProgressView Z2;
    public jd Z3;
    public int Z4;
    public ArrayList Z5;
    public boolean Z6;
    public boolean Z7;
    public float Z8;
    public boolean Z9;
    public et1 Za;
    public nt1 Zb;
    public boolean Zc;
    public int a;
    public ws1 a0;
    public xl5 a1;
    public TextView a2;
    public ImageView a3;
    public bv a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public int aa;
    public gt1 ab;
    public boolean ac;
    public boolean ad;
    public boolean b;
    public xs1 b0;
    public d12 b1;
    public boolean b2;
    public AnimatorSet b3;
    public pi7 b4;
    public int b5;
    public gw4 b6;
    public int b7;
    public boolean b8;
    public View b9;
    public long ba;
    public boolean bb;
    public boolean bc;
    public boolean bd;
    public boolean c;
    public jd c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public z02 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public ca7 c8;
    public float c9;
    public float ca;
    public float cb;
    public boolean cc;
    public TextView cd;
    public boolean d;
    public int d0;
    public at1 d1;
    public TextView d2;
    public lq1 d3;
    public int d4;
    public int d5;
    public po1 d6;
    public long d7;
    public ca7 d8;
    public float d9;
    public float da;
    public int db;
    public ArrayList dc;
    public boolean dd;
    public TLRPC.Chat e;
    public r7 e0;
    public iw1 e1;
    public it1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public int e8;
    public Integer e9;
    public TLRPC.Document ea;
    public int eb;
    public ValueAnimator ec;
    public boolean ed;
    public TLRPC.User f;
    public xs2 f0;
    public FrameLayout f1;
    public TextView f2;
    public TextView f3;
    public String f4;
    public boolean f5;
    public boolean f6;
    public long f7;
    public boolean f8;
    public int f9;
    public boolean fa;
    public x27 fb;
    public boolean fc;
    public cz fd;
    public r6 g0;
    public LinearLayout g1;
    public r9c g2;
    public zs1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public boolean g8;
    public boolean g9;
    public boolean ga;
    public ValueAnimator gb;
    public Boolean gc;
    public int gd;
    public TLRPC.EncryptedChat h;
    public r7 h0;
    public vb2 h1;
    public g51 h2;
    public ImageView h3;
    public int h4;
    public AnimatorSet h5;
    public long h6;
    public final Paint h7;
    public long h8;
    public AnimatorSet h9;
    public long ha;
    public float hb;
    public boolean hc;
    public TLRPC.DraftMessage hd;
    public r7 i0;
    public gr1 i1;
    public hc6 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public String i8;
    public o8 i9;
    public int ia;
    public rt1 ib;
    public final int[] ic;
    public boolean id;
    public t7 j0;
    public b99 j1;
    public ImageView j2;
    public io j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public Integer j8;
    public boolean j9;
    public int ja;
    public final au1 jb;
    public td2 jc;
    public ValueAnimator jd;
    public t7 k0;
    public b61 k1;
    public wp0 k2;
    public io k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final a97 k7;
    public byte[] k8;
    public int k9;
    public int ka;
    public final gu1 kb;
    public td2 kc;
    public ir1 kd;
    public t7 l0;
    public frc l1;
    public TextView l2;
    public io l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final b97 l7;
    public int l8;
    public int l9;
    public int la;
    public ArrayList lb;
    public int lc;
    public boolean ld;
    public t7 m0;
    public vu1 m1;
    public qs1 m2;
    public ns1 m3;
    public ca7 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public int m8;
    public c8[] m9;
    public boolean ma;
    public final uq1 mb;
    public boolean mc;
    public int md;
    public boolean n;
    public s8c n0;
    public ca2 n1;
    public FrameLayout n2;
    public ms1 n3;
    public ca7 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public wz n8;
    public c8 n9;
    public boolean na;
    public final ar1 nb;
    public int nc;
    public int nd;
    public r7 o0;
    public final ArrayList o1;
    public qs1 o2;
    public mm1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public String o8;
    public final us1 o9;
    public boolean oa;
    public final sr1 ob;
    public HashMap oc;
    public int od;
    public t7 p0;
    public as1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public te2 p8;
    public ru1 p9;
    public d97 pa;
    public final sv1 pb;
    public pn1 pc;
    public int pd;
    public r6 q0;
    public io q1;
    public TextView q2;
    public r q3;
    public ca7 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public ct1 q9;
    public float qa;
    public final pn1 qb;
    public byte qc;
    public int qd;
    public long r;
    public boolean r0;
    public dp1 r1;
    public ao4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public boolean r8;
    public int r9;
    public float ra;
    public final pn1 rb;
    public ce rc;
    public boolean rd;
    public final HashMap s;
    public RadialProgressView s0;
    public jnb s1;
    public gbb s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.ChatFull s8;
    public int s9;
    public ye2 sa;
    public boolean sb;
    public int sc;
    public long sd;
    public r7 t0;
    public r7 t1;
    public xl5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public TLRPC.UserFull t8;
    public int t9;
    public Animator ta;
    public boolean tb;
    public int tc;
    public TLRPC.TL_messages_discussionMessage td;
    public r7 u0;
    public r7 u1;
    public xl5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public ca7 u5;
    public int u6;
    public final Matrix u7;
    public t09 u8;
    public boolean u9;
    public boolean ua;
    public long ub;
    public boolean uc;
    public TLRPC.messages_Messages ud;
    public r7 v0;
    public r7 v1;
    public xl5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public ca7 v5;
    public int v6;
    public LinearGradient v7;
    public k09 v8;
    public boolean v9;
    public boolean va;
    public d10 vb;
    public boolean vc;
    public boolean vd;
    public final yy w;
    public r7 w0;
    public r7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public x97 w5;
    public int w6;
    public boolean w7;
    public final vn6 w8;
    public wu1 w9;
    public hw1 wa;
    public e41 wb;
    public boolean wc;
    public yv1 wd;
    public ur1 x;
    public ClippingImageView x0;
    public me2 x1;
    public xl5 x2;
    public float x3;
    public boolean x4;
    public ga7 x5;
    public int x6;
    public boolean x7;
    public String x8;
    public View x9;
    public float xa;
    public boolean xb;
    public int xc;
    public rv1 xd;
    public ur1 y;
    public rvb y0;
    public c12 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public pc7 y5;
    public int y6;
    public byte y7;
    public long y8;
    public boolean y9;
    public AnimatorSet ya;
    public boolean yb;
    public int yc;
    public r3b yd;
    public no6 z0;
    public boolean z1;
    public xl5 z2;
    public boolean z3;
    public boolean z4;
    public ca7 z5;
    public final ArrayList z6;
    public boolean z7;
    public String z8;
    public boolean z9;
    public final lq1 za;
    public boolean zb;
    public int zc;
    public boolean zd;

    public hw1(Bundle bundle) {
        super(bundle);
        tm0 tm0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new yy(this, new pn1(this, (byte) 4), (byte) 1);
        lg9 lg9Var = new lg9(0, false);
        this.F = lg9Var;
        lg9 lg9Var2 = new lg9(0, false);
        this.G = lg9Var2;
        this.Y = new v3d();
        this.K0 = jwb.Hi;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new lf0[2];
        this.R2 = new gw1[2];
        this.S2 = new kua[2];
        this.T2 = new vv1[2];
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
        this.L6 = new vn6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new vn6();
        this.P6 = new vn6();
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
        this.k7 = new a97();
        this.l7 = new b97(0, false, false, new yd(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(1.0f));
        this.Q7 = Integer.MAX_VALUE;
        this.R7 = -1;
        this.Z7 = true;
        this.e8 = Integer.MAX_VALUE;
        this.l8 = -1;
        this.m8 = -10000;
        this.w8 = new vn6();
        this.Q8 = new pn1(this, (byte) 5);
        r45 r45Var = new r45();
        this.R8 = r45Var;
        this.S8 = new tm0(r45Var, r45Var, r45Var);
        this.Y8 = new Paint(1);
        this.Z8 = 0.0f;
        this.c9 = 1.0f;
        this.d9 = 0.0f;
        this.j9 = true;
        this.o9 = new us1(this);
        this.M9 = true;
        this.za = new lq1(this, (byte) 1);
        this.Ja = new de2(this);
        this.Pa = new lt0(this, (byte) 2);
        this.Qa = new lt1(this);
        this.Sa = -1;
        this.jb = new au1(this);
        this.kb = new gu1(this);
        this.mb = new uq1(this);
        this.nb = new ar1(this);
        this.ob = new sr1(this);
        this.pb = new sv1(this);
        this.qb = new pn1(this, (byte) 12);
        this.rb = new pn1(this, (byte) 15);
        this.Db = new pn1(this, (byte) 17);
        this.Ib = Integer.MIN_VALUE;
        this.ic = new int[2];
        this.Hc = new RectF();
        this.Kc = new pn1(this, (byte) 18);
        this.Rc = new jj2((byte) 10);
        this.Sc = new Object();
        this.ld = false;
        r63 r63Var = r63.h;
        this.Dd = new on0(0, this, r63Var, 320L, false);
        this.Ed = new on0(1, this, r63Var, 520L, false);
        this.Fd = new on0(2, this, r63Var, 520L, false);
        this.Gd = new on0(3, this, r63Var, 320L, false);
        this.Hd = new on0(4, this, r63Var, 320L, false);
        this.Id = new on0(5, this, r63Var, 320L, false);
        this.Jd = new on0(6, this, r63Var, 320L, false);
        this.Kd = new vtf(new pn1(this, (byte) 22));
        Rect rect = new Rect();
        this.Ld = rect;
        this.Md = Collections.singletonList(rect);
        this.Pd = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && uma.f()) {
            ct3 ct3Var = new ct3(false);
            this.H = ct3Var;
            this.I = Math.max(0, am.M(48.0f) - Math.min(am.n, am.m));
            v45 v45Var = new v45(obj);
            this.K = v45Var;
            v45Var.d = ct3Var;
            v45Var.e = -3;
            v45Var.f = obj;
            tm0 tm0Var2 = new tm0(v45Var, v45Var, v45Var);
            this.M = tm0Var2;
            tm0Var2.k = true;
            if (ae6.e(262144)) {
                v45 v45Var2 = new v45(obj);
                this.J = v45Var2;
                v45Var2.d = ct3Var;
                v45Var2.e = -2;
                v45Var2.f = obj;
                tm0Var = new tm0(v45Var2, v45Var2, v45Var2);
                this.L = tm0Var;
                tm0Var.k = true;
            } else {
                this.J = null;
                tm0Var = this.M;
                this.L = tm0Var;
            }
        } else {
            this.H = null;
            this.I = 0;
            this.J = null;
            this.K = null;
            tm0Var = new tm0(obj, obj, obj);
            this.L = tm0Var;
            this.M = new tm0(obj, obj, obj);
        }
        tm0 tm0Var3 = new tm0(obj, obj, obj);
        this.O = tm0Var3;
        tm0Var3.g = lg9Var;
        tm0Var.g = lg9Var;
        this.M.g = lg9Var;
        this.S8.g = new lg9(0, false);
        this.O.f = lg9Var2;
        this.L.f = lg9Var2;
        this.M.f = lg9Var2;
        this.S8.f = lg9Var2;
    }

    public static void F6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, jh6.M0(2131746098, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, jh6.M0(2131744838, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131748817, null));
        spannableStringBuilder2.setSpan(new dgc(am.q1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(jh6.M0(2131748077, null));
            spannableStringBuilder3.setSpan(new dgc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || am.Y0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(jh6.M0(2131744009, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new cvb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(jh6.M0(2131743463, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new cvb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, jh6.M0(2131751703, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, jh6.M0(2131750544, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, jh6.M0(2131745995, null));
    }

    public static int L3(hw1 hw1Var) {
        return hw1Var.currentAccount;
    }

    public static Integer L6(ArrayList arrayList, int i, int[] iArr) {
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

    public static TLRPC.TL_message P5(TLRPC.Message message) {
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

    public static boolean T7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList W5(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            hfa hfaVar = (hfa) arrayList.get(i);
            String str = hfaVar.c;
            if (str == null) {
                if (hfaVar.a != null) {
                    try {
                        File r0 = am.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(hfaVar.a);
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
                        lf4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = am.O0(str2);
                vt6 vt6Var = new vt6(0, str2, ((Integer) O0.first).intValue(), hfaVar.o, 0, 0);
                vt6Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    vt6Var.a = charSequence;
                }
                arrayList2.add(vt6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence X6(ca7 ca7Var, x97 x97Var, int[] iArr) {
        if (ca7Var != null) {
            String E1 = li7.s1(ca7Var.K1).E1(ca7Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (ca7Var.T4() && !abc.o(ca7Var)) {
                return ca7Var.j2();
            }
            CharSequence charSequence = ca7Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (x97Var != null) {
                ArrayList arrayList = x97Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    ca7 ca7Var2 = (ca7) arrayList.get(i);
                    CharSequence charSequence3 = ca7Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = ca7Var2.f1();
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

    public static SpannableStringBuilder Z6(long j, ca7 ca7Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long a1 = ca7Var.a1();
            int i = ca7Var.K1;
            if (j != a1) {
                int i2 = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(a1));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) px2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = li7.s1(i).M0(Long.valueOf(-a1))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = li7.s1(ca7Var.K1).E1(ca7Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = ca7Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(ca7Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout a6(Activity activity, ewb ewbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(am.M(48.0f));
        frameLayout.setPadding(am.M(14.0f), am.M(4.0f), am.M(14.0f), am.M(4.0f));
        zb zbVar = new zb(activity, (byte) 17);
        int i2 = 3;
        zbVar.setMaxLines(3);
        zbVar.setGravity(3);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        hxb.X(zbVar, jwb.E8, ewbVar);
        zbVar.setTextSize(1, i);
        zbVar.setMaxWidth(am.M(170.0f));
        zbVar.setText(charSequence);
        if (jh6.a0) {
            i2 = 5;
        }
        frameLayout.addView(zbVar, b1f.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static hw1 ga(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new hw1(bundle);
    }

    public static hw1 ha(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new hw1(bundle);
    }

    public static int z2(hw1 hw1Var) {
        return hw1Var.currentAccount;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void A4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.A4():void");
    }

    public final void A5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.sb && this.Ga == null) {
                d = am.n;
            } else {
                d = this.w.d() + u7(n9c.c) + am.M(16.0f) + this.eb + this.Bd;
            }
            int i = (int) this.R9;
            r9c r9cVar = this.g2;
            if (r9cVar != null) {
                r9cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            no6 no6Var = this.z0;
            if (!this.A0.W1 && this.Hb == 0) {
                z = true;
            } else {
                z = false;
            }
            fs1 fs1Var = (fs1) no6Var.a;
            int i2 = (int) d;
            int paddingTop = fs1Var.getPaddingTop();
            int paddingBottom = fs1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = fs1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = fs1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        am.K(fs1Var, new ae(no6Var, i3, (byte) 27));
                    }
                }
                fs1Var.setPadding(fs1Var.getPaddingLeft(), i, fs1Var.getPaddingRight(), i2);
            }
            z02 z02Var = this.c4;
            if (z02Var != null) {
                RectF rectF = z02Var.b;
                rectF.set(u7(n9c.b), i - this.I, 0.0f, d - this.eb);
                z02Var.c.set(rectF.left, rectF.top, z02Var.getMeasuredWidth() - rectF.right, z02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void A6(Runnable runnable) {
        ru7.f(this.currentAccount).d(runnable);
    }

    public final boolean A7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    ca7 ca7Var = (ca7) sparseArrayArr[i].valueAt(i2);
                    if (ca7Var != null && (message = ca7Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void A8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        hw1 hw1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.vd = false;
            gn1 gn1Var = this.Pc;
            if (gn1Var != null) {
                am.r(gn1Var);
                this.Pc.run();
                this.Pc = null;
            }
            qw1 qw1Var = this.Sc;
            if (qw1Var != null && num.intValue() == 0) {
                qw1Var.b(0, 0L);
            }
            r9c r9cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = li7.s1(r9cVar.e).j4.l(-r9cVar.f);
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
                this.Yb = SystemClock.uptimeMillis();
                this.H7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    ob(c());
                } else if (c() == 0) {
                    ob(num.intValue());
                } else {
                    this.F7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                lb();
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
                    arrayList.add(new ca7(getCurrentAccount(), message, false, false));
                    hw1Var = this;
                    hw1Var.Qb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    hw1Var = this;
                    hw1Var.r4 = null;
                    hw1Var.p4 = null;
                    hw1Var.m4 = null;
                    hw1Var.F5 = null;
                    hw1Var.A4 = 0;
                    hw1Var.B4 = 0;
                    hw1Var.C4 = 0;
                    hw1Var.s4 = 0L;
                    hw1Var.t4 = 0;
                    hw1Var.u4 = null;
                    hw1Var.x4 = false;
                    hw1Var.v4 = false;
                }
                qu1 qu1Var = hw1Var.D0;
                if (qu1Var != null) {
                    if (qu1Var.J >= 0 && !qu1Var.I()) {
                        qu1 qu1Var2 = hw1Var.D0;
                        qu1Var2.r(qu1Var2.J);
                    } else {
                        qu1 qu1Var3 = hw1Var.D0;
                        if (qu1Var3.J < 0 && qu1Var3.I()) {
                            hw1Var.D0.i(0);
                        }
                    }
                    hw1Var.D0.O();
                }
                hw1Var.O6();
                hw1Var.zd(true);
                hw1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    hw1Var.Fd();
                } else {
                    hw1Var.p1.b();
                }
                hw1Var.g2.setCurrentTopic(hw1Var.c());
                hw1Var.Cd(true);
                hw1Var.Rc(true);
                hw1Var.getMessagesController().Y4(-hw1Var.a(), hw1Var.c());
                hw1Var.ab();
                hw1Var.F7(true);
                hw1Var.E7(true);
                hw1Var.I4(true, true);
                if (hw1Var.a0 != null) {
                    if (!rjc.w(hw1Var.f)) {
                        hw1Var.a0.M0(false);
                    }
                    hw1Var.a0.w2(true);
                }
                if (tL_forumTopic2 != null) {
                    hw1Var.getMessagesController().j4.k(hw1Var.l6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                hw1Var.A1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                hw1Var.B1 = i2;
                hw1Var.md(false);
                hw1Var.ld(false);
                hw1Var.Dd();
                yv1 yv1Var = hw1Var.wd;
                if (yv1Var != null && hw1Var.actionBar.o0) {
                    yv1Var.k(null);
                }
                if (rjc.w(hw1Var.f)) {
                    hw1Var.getMediaDataController().L0(yk7.a(hw1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void A9() {
        li7 messagesController = getMessagesController();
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

    public final void Aa(int i, boolean z) {
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && iq5Var.getLastFragment() == this) {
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
            hw1 hw1Var = new hw1(bundle);
            if (this.x4) {
                zr4.a(hw1Var, yk7.a(a(), c()));
            }
            hw1Var.p9 = new bs1(this);
            presentFragment(hw1Var, false);
        }
    }

    public final void Ab(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        os1 os1Var = this.X1;
        if (os1Var == null) {
            return;
        }
        TLRPC.User user = os1Var.getAdapter().x0;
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
        ca7 ca7Var = this.F5;
        ca7 ca7Var2 = this.m4;
        ifa.R(i, j3, j, k7(), accountInstance, this.D5, ca7Var, ca7Var2, Y6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        E7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void Ac(ca7 ca7Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(ca7.B0(ca7Var.k))) {
            TLRPC.Message message = ca7Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = ca7Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = ca7Var.v;
                    if (ca7Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = ca7Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && uma.I <= 2 && !this.H9 && this.I9 <= this.a0.getTop() - am.M(60.0f)) {
                    this.H9 = true;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    int i = uma.I + 1;
                    uma.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.G9 == null) {
                        zt1 zt1Var = new zt1(this, this.Ha, getParentActivity());
                        this.G9 = zt1Var;
                        this.m1.addView(zt1Var, b1f.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.G9.c();
                }
            }
        }
    }

    public final void Ad() {
        Bd(false);
    }

    public final void B4(ca7 ca7Var, ca7 ca7Var2) {
        long E1 = ca7Var.E1();
        if (E1 != 0) {
            vn6 vn6Var = this.O6;
            ArrayList arrayList = (ArrayList) vn6Var.f(E1);
            if (arrayList == null) {
                arrayList = ah4.s(vn6Var, E1);
            }
            arrayList.add(ca7Var);
            if (ca7Var2 != null) {
                arrayList.remove(ca7Var2);
            }
        }
    }

    public final void B5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + am.M(9.0f)) * (-0.5f));
        }
    }

    public final void B6(Canvas canvas) {
        float f;
        t7 p7 = p7();
        if (p7 == null) {
            return;
        }
        View view = (View) p7.getParent();
        float x = this.actionBar.getX();
        s8c s8cVar = this.n0;
        if (s8cVar != null) {
            f = s8cVar.getProgress() * this.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (p7.getX() + (view.getX() + (x - f))) - this.n0.getX();
        float y = (p7.getY() + (view.getY() + this.actionBar.getY())) - this.n0.getY();
        Paint paint = this.Xb;
        if (paint == null) {
            paint = new Paint(1);
            this.Xb = paint;
        }
        paint.setColor(jwb.r1(this.n0.getProgress(), getThemedColor(jwb.d6)));
        canvas.drawCircle((p7.getWidth() / 2.0f) + x2, (p7.getHeight() / 2.0f) + y, am.M(23.0f), this.Xb);
        canvas.save();
        canvas.translate(x2, y);
        p7.draw(canvas);
        canvas.restore();
    }

    public final boolean B7() {
        wu1 wu1Var = this.w9;
        if (wu1Var != null && wu1Var.w()) {
            return true;
        }
        return false;
    }

    public final void B8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.Yb = SystemClock.uptimeMillis();
            this.H7 = bool.booleanValue();
            if (l.longValue() == 0) {
                ob(c());
            } else if (c() == 0) {
                ob(l.longValue());
            } else {
                this.F7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            lb();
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
                getMessagesController().j4.k(this.l6, fi3.n(f.from_id));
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
            O6();
            zd(true);
            this.p1.n(true);
            this.p1.b();
            this.g2.setCurrentTopic(l.longValue());
            Cd(true);
            Rc(true);
            getMessagesController().Y4(-a(), c());
            G7(true);
            E7(true);
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.M0(false);
                this.a0.w2(true);
            }
            I4(true, true);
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
            md(false);
            ld(false);
            Dd();
            yv1 yv1Var = this.wd;
            if (yv1Var != null && this.actionBar.o0) {
                yv1Var.k(null);
            }
        }
    }

    public final void B9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        ca7 ca7Var;
        ca7 ca7Var2;
        if (this.nc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                ga7 ga7Var = this.x5;
                if (ga7Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    ca7 ca7Var3 = this.F5;
                    if (ca7Var3 == this.m4) {
                        ca7Var2 = null;
                    } else {
                        ca7Var2 = ca7Var3;
                    }
                    ga7Var.e(i2, null, fieldText, ca7Var2, this.D5, this.H5);
                }
                E6();
                return;
            }
            boolean z = webPage instanceof TLRPC.TL_webPagePending;
            if (z) {
                this.a6 = str;
            }
            if (this.h != null && z) {
                webPage.url = str;
            }
            ga7 ga7Var2 = this.x5;
            if (ga7Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                ca7 ca7Var4 = this.F5;
                if (ca7Var4 == this.m4) {
                    ca7Var = null;
                } else {
                    ca7Var = ca7Var4;
                }
                ga7Var2.e(i3, null, fieldText2, ca7Var, this.D5, this.H5);
            }
            ic(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        E6();
    }

    public final void Ba(TLRPC.Chat chat) {
        boolean z;
        xl5 xl5Var = this.K1;
        if (xl5Var != null && xl5Var.W) {
            xl5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        xl5 xl5Var2 = this.L1;
        if (xl5Var2 != null && xl5Var2.W) {
            xl5Var2.f(true);
            z = true;
        }
        if (z) {
            am.g3(new ek1(this, chat, (byte) 16), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Id.a(true, true);
            t7 t7Var = this.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            xs2 xs2Var = this.f0;
            if (xs2Var != null) {
                xs2Var.b(false);
            }
            t7 t7Var2 = this.k0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.na) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.oa) {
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
            qd(0, 0, -1);
            Rc(false);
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
            this.ld = true;
            this.k5 = false;
            t7Var6.G(false);
            this.ld = false;
        }
        wb(chat, null);
        jd(0, true);
    }

    public final void Bb(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.H5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Gb(i, arrayList, z);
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
        Gb(i, arrayList2, z);
    }

    public final void Bc(boolean z, boolean z2) {
        ws1 ws1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (ws1Var = this.a0) != null && ws1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                xl5 xl5Var = this.H2;
                if (xl5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        xl5Var = y4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = xl5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    xl5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749020;
                    } else {
                        i = 2131749022;
                    }
                    xl5Var.u(jh6.M0(i, null));
                } else {
                    xl5Var.u(jh6.M0(2131749021, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Bd(boolean z) {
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
                if (!ve2.e0(this.currentAccount, this.e) && !ve2.f0(this.currentAccount, this.f)) {
                    if (!rjc.B(this.f) && ((!k8() || this.x4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231950).mutate();
                    int i2 = jwb.H6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(fi3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !rjc.D(user)) {
                            drawable = this.p1.c(fi3.c(this.f));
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
                        this.t1.d(jh6.M0(2131743423, null));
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
                            r7Var2.d(jh6.M0(2131748041, null));
                            this.t1.b(2131232422);
                        } else {
                            r7Var2.d(jh6.M0(2131748041, null));
                            this.t1.b(2131232376);
                        }
                    }
                }
                me2 me2Var = this.x1;
                if (me2Var != null) {
                    me2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    public final void C4() {
        if (getParentLayout() == null) {
            return;
        }
        ne0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ya, this.Xa);
    }

    public final void C5() {
        int i;
        float f = this.Jd.e;
        ik5 ik5Var = this.I1;
        int i2 = 8;
        if (ik5Var != null) {
            ik5Var.setAlpha(f);
            ik5 ik5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            ik5Var2.setVisibility(i);
        }
        bv bvVar = this.a4;
        if (bvVar != null) {
            float f2 = 1.0f - f;
            bvVar.setAlpha(f2);
            bv bvVar2 = this.a4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            bvVar2.setVisibility(i2);
        }
    }

    public final void C6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        ca7 ca7Var = this.H5;
        if (ca7Var != null && (message = ca7Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void C7() {
        hw3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.C()) {
                this.Kd.s(5, false, true);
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
        ws1 ws1Var = this.a0;
        if (ws1Var != null && (editField = ws1Var.getEditField()) != null) {
            if (this.a0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        wu1 wu1Var = this.w9;
        if (wu1Var != null) {
            wu1Var.e(true);
            SparseArray sparseArray = this.w9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        zt1 zt1Var = this.G9;
        if (zt1Var != null) {
            am.r(zt1Var.I);
            zt1Var.a();
        }
        ws1 ws1Var2 = this.a0;
        if (ws1Var2 != null) {
            ws1Var2.b0 = false;
        }
        this.H9 = false;
        if (this.Zb != null) {
            K7();
        }
    }

    public final void C8(int i) {
        this.actionBar.setSubtitle(jh6.G(i, "messages", new Object[0]));
    }

    public final void C9(CharSequence charSequence, li7 li7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        mgc[] mgcVarArr;
        if (this.X5 != 0) {
            getConnectionsManager().cancelRequest(this.X5, true);
            this.X5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = am.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (mgcVarArr = (mgc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), mgc.class)) != null && mgcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (mgc mgcVar : mgcVarArr) {
                    arrayList.add(mgcVar.getURL());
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
            lf4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                am.f3(new po1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            am.f3(new po1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && li7Var.B2 == 2) {
            am.f3(new qn1(this, li7Var, charSequence, z));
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
            int i2 = this.nc + 1;
            this.nc = i2;
            ap1 ap1Var = new ap1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.oc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.oc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                ap1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, getwebpagepreview, ap1Var, (byte) 6);
            if (this.X5 != 0) {
                getConnectionsManager().cancelRequest(this.X5, true);
            }
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new sc((byte) 0), new og2(this, pVar, (byte) 6));
            getConnectionsManager().bindRequestToGuid(this.X5, this.classGuid);
        }
    }

    public final void Ca(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        t7 t7Var;
        int i2;
        xl5 xl5Var = this.K1;
        if (xl5Var != null && xl5Var.W) {
            xl5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        xl5 xl5Var2 = this.L1;
        if (xl5Var2 != null && xl5Var2.W) {
            xl5Var2.f(true);
            z = true;
        }
        if (z) {
            am.g3(new rm1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Id.a(true, true);
            t7 t7Var2 = this.j0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            xs2 xs2Var = this.f0;
            if (xs2Var != null) {
                xs2Var.b(false);
            }
            if ((this.s4 == 0 || (i2 = this.g4) == 3 || i2 == 8) && (t7Var = this.k0) != null) {
                t7Var.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.na) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.oa) {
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
            qd(0, 0, -1);
            Rc(false);
        }
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !rjc.B(this.f)) {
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
        rx6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.I3 = str2;
        mediaDataController.a2(str2, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, !TextUtils.isEmpty(str), this.F3);
        jd(0, true);
    }

    public final void Cb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (s5()) {
            if (!TextUtils.isEmpty(str)) {
                gfa b = gfa.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = Y6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = k7();
                b.T = this.y5;
                ifa.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                gfa g = gfa.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
                g.K = Y6();
                g.O = j2;
                g.L = z2;
                g.Q = 0L;
                g.R = k7();
                g.T = this.y5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            F4();
        }
    }

    public final boolean Cc(ca7 ca7Var) {
        if (this.g4 == 0 && ca7Var != null && ca7Var.b5()) {
            return true;
        }
        return false;
    }

    public final void Cd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Cd(boolean):void");
    }

    @Override
    public final bva D() {
        return this.m1;
    }

    public final void D4(ca7 ca7Var, boolean z) {
        E4(ca7Var, z, true);
    }

    public final void D5() {
        if (this.m1 == null) {
            return;
        }
        this.Bd = L4(false);
        this.Cd = L4(true);
        this.U.setInputBubbleHeight(this.Bd);
        hd();
        Qc();
        z5();
        w5();
        B5();
        A5();
    }

    public final s8c D6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            s8c s8cVar = new s8c(getParentActivity(), this.currentAccount, a(), this.Ha, new kt1(this));
            this.n0 = s8cVar;
            this.m1.addView(s8cVar, b1f.c(-1.0f, -1));
        }
        s8c s8cVar2 = this.n0;
        if (s8cVar2 != null) {
            if (d8()) {
                c = f7();
            } else {
                c = c();
            }
            s8cVar2.setCurrentTopic(c);
            s8c s8cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            s8cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void D7() {
        if (getUserConfig().p()) {
            m41.b0(this).c(jh6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            bb(this.v5);
            db(this.v5);
            return;
        }
        showDialog(new os8((e) this, 3, true));
    }

    public final void D8(int i) {
        if (i != 0) {
            am.f3(new en1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(jh6.M0(2131747854, null));
        }
    }

    public final void D9(int i, ca7 ca7Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new go1(this, (byte) 2));
            return;
        }
        gfa g = gfa.g(getUserConfig().f(), this.l6, ca7Var, this.m4, null, null, true, 0, 0);
        g.K = Y6();
        ifa.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            ea(false);
        }
        E7(false);
    }

    public final void Da(TLRPC.User user) {
        boolean z;
        xl5 xl5Var = this.K1;
        if (xl5Var != null && xl5Var.W) {
            xl5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        xl5 xl5Var2 = this.L1;
        if (xl5Var2 != null && xl5Var2.W) {
            xl5Var2.f(true);
            z = true;
        }
        if (z) {
            am.g3(new xo1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Id.a(true, true);
            t7 t7Var = this.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            xs2 xs2Var = this.f0;
            if (xs2Var != null) {
                xs2Var.b(false);
            }
            t7 t7Var2 = this.k0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.na) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.oa) {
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
            qd(0, 0, -1);
            Rc(false);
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
            this.ld = true;
            this.k5 = false;
            t7Var6.G(false);
            this.ld = false;
        }
        wb(null, user);
        jd(0, true);
    }

    public final void Db(int i, ArrayList arrayList, boolean z, boolean z2) {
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
                vt6 vt6Var = (vt6) obj;
                ?? obj2 = new Object();
                if (!vt6Var.b && (str2 = vt6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = vt6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = vt6Var.c;
                obj2.f = vt6Var.g;
                obj2.p = vt6Var.d();
                obj2.o = vt6Var.b;
                obj2.q = vt6Var.i();
                obj2.z = vt6Var.m;
                obj2.A = vt6Var.P;
                CharSequence charSequence = vt6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = vt6Var.n;
                obj2.j = vt6Var.r;
                obj2.h = vt6Var.x;
                obj2.k = vt6Var.s;
                obj2.r = vt6Var.L;
                obj2.x = vt6Var.c();
                arrayList2.add(obj2);
                vt6Var.e();
            }
            G6(((hfa) arrayList2.get(0)).d, ((hfa) arrayList2.get(0)).i);
            ifa.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((hfa) arrayList2.get(0)).t, null, Y6(), 0L, false, 0L, k7(), this.y5, null, false);
            F4();
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.setFieldText("");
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
            pd(true);
        }
    }

    public final void Dc(float f) {
        View view = this.x9;
        if (view instanceof td2) {
            ((td2) view).setSlidingOffset(f);
        } else if (view instanceof mm1) {
            ((mm1) view).setWalletSlidingOffset(f);
        }
    }

    public final void Dd() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        r7 r7Var = this.w0;
        if (r7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && ve2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    @Override
    public final List E() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (ve2.T(this.e)) {
            arrayList.add(new ko4(jh6.M0(2131751571, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = jh6.M0(2131751568, null);
                } else {
                    M0 = jh6.M0(2131751569, null);
                }
            } else {
                M0 = jh6.M0(2131751570, null);
            }
            arrayList.add(new ko4(jh6.a0(null, null, 2131751567, M0), new po1(this, (byte) 7)));
            arrayList.add(new ko4(jh6.M0(2131751566, null), new po1(this, (byte) 8)));
        }
        if (this.f == null) {
            arrayList.add(new ko4(jh6.M0(2131751576, null)));
            arrayList.add(new ko4(jh6.M0(2131751575, null), 0.0f, 255.0f, new on("", (byte) 6)));
            arrayList.add(new ko4(jh6.M0(2131751574, null), 1.0f, 10.0f, new c30(this)));
        }
        return arrayList;
    }

    public final void E4(defpackage.ca7 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.E4(ca7, boolean, boolean):void");
    }

    public final void E5() {
        int i;
        hw1 hw1Var = this.Ga;
        if (hw1Var != null) {
            hw1Var.E5();
        }
        int M = am.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + am.m + ((int) t7(am.M(7.0f)));
        ht1 ht1Var = this.D1;
        if (ht1Var != null) {
            i = am.M(ht1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = am.M(V6() * 43.0f) + M + i;
        int M3 = am.M(60.0f) + ((int) this.w.d());
        bv bvVar = this.a4;
        if (bvVar != null) {
            bvVar.setPadding(0, M2, 0, M3);
        }
        ik5 ik5Var = this.I1;
        if (ik5Var != null) {
            ik5Var.e.setPadding(0, M2, 0, M3);
            ik5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        jd jdVar = this.Z3;
        if (jdVar != null) {
            q02 q02Var = (q02) jdVar.b;
            q02Var.setFadeZoneTop(M2);
            q02Var.setFadeZoneBottom(M3);
        }
        ao4 ao4Var = this.r2;
        if (ao4Var != null) {
            ao4Var.setTranslationY(M2);
        }
        gbb gbbVar = this.s2;
        if (gbbVar != null) {
            gbbVar.a.setTranslationY(((M2 - M3) / 2.0f) + am.M(32.0f));
        }
    }

    public final void E6() {
        ea7 ea7Var;
        pc7 pc7Var = this.y5;
        if (pc7Var != null) {
            hc(pc7Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            ic(true, webPage, false);
            return;
        }
        wv1 wv1Var = this.D5;
        ca7 ca7Var = this.F5;
        if (wv1Var != null) {
            gc(ca7Var, wv1Var);
        } else if (ca7Var != null && ca7Var != this.m4) {
            fc(ca7Var);
        } else {
            ga7 ga7Var = this.x5;
            if (ga7Var != null && (ea7Var = ga7Var.b) != null) {
                ec(ea7Var.e);
                return;
            }
            ca7 ca7Var2 = this.H5;
            if (ca7Var2 != null) {
                cc(true, null, ca7Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                ic(false, null, true);
            }
        }
    }

    public final void E7(boolean z) {
        dc(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void E8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new jm(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(jh6.M0(2131747854, null));
        }
    }

    public final void E9() {
        this.Ea = null;
        this.A0.setOnInterceptTouchListener(null);
        Kb(this.m1, true);
        yg2.e(this.currentAccount).a.clear();
    }

    public final void Ea(uz5 uz5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) uz5Var.H;
        me2 me2Var = new me2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new w27(this, uz5Var, (byte) 12), getResourceProvider());
        me2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(me2Var.f);
        uz5Var.G0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final sg2 Eb(ca7 ca7Var) {
        if (ca7Var != null && !ca7Var.O3() && ca7Var.l4() && ca7Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(ca7Var.f1(), this.l6);
            ca7Var.I0 = true;
            if (ca7Var.P3() || (!ca7Var.g4() && !ca7Var.S4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ca7Var);
                ed(arrayList, true);
            }
            return new sg2(this, T, ca7Var, (byte) 14);
        }
        return null;
    }

    public final void Ec(ca7 ca7Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (ca7Var != null && getParentActivity() != null) {
            uf2 uf2Var = this.Ba;
            if (uf2Var != null && uf2Var.d()) {
                this.Ba.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.s(true);
                    this.a0.O1();
                }
            }
            TLRPC.Message message = ca7Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                ko9 ko9Var = new ko9(richMessage);
                ko9Var.K = this;
                ko9Var.r = ca7Var;
                presentFragment(ko9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            cc(true, null, ca7Var, null, null, true, 0, null, false, 0L, null, true);
            Rc(false);
            if (!z) {
                a5();
            } else {
                this.y5 = pc7.b(ca7Var.k.suggested_post);
            }
            this.a0.F1(false, false, true);
            jd(0, true);
            Jd(false);
            if (!z && !ca7Var.r1 && !ca7.b4(ca7Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = ca7Var.f1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new go1(this, (byte) 1));
                return;
            }
            ws1 ws1Var = this.a0;
            jy1 jy1Var = ws1Var.u2;
            if (jy1Var != null) {
                jy1Var.setEnabled(true);
                ws1Var.u2.h(false);
            }
        }
    }

    public final void Ed() {
        TLRPC.TL_forumTopic tL_forumTopic;
        as1 as1Var = this.p1;
        if (as1Var != null && (tL_forumTopic = this.r4) != null) {
            as1Var.setTitle(tL_forumTopic.title);
        }
        Fd();
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F4() {
        this.y5 = null;
        if (this.s4 == 0 || this.x4) {
            if (this.x4) {
                this.F5 = this.m4;
            } else {
                this.F5 = null;
            }
            this.D5 = null;
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.X1(null, null, null);
            }
        }
        E7(false);
        if (this.g4 == 0) {
            getMediaDataController().F(this.l6, this.s4, true);
        }
    }

    public final void F5() {
        int i;
        float f = (1.0f - this.Hd.e) * (1.0f - this.Fd.e);
        this.y1.setTranslationX((1.0f - f) * am.M(80.0f));
        this.y1.setAlpha(f);
        c12 c12Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        c12Var.setVisibility(i);
    }

    public final void F7(boolean z) {
        if (this.m3.getTag() != null && !this.s3) {
            if (!this.y3 || this.u3) {
                this.m3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.v3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.v3.playTogether(ObjectAnimator.ofFloat(this.m3, View.ALPHA, 0.0f));
                    this.v3.addListener(new jr1(this, (byte) 5));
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

    public final ke2 F8(Context context) {
        me2 me2Var = new me2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new cs1(this), getResourceProvider());
        this.x1 = me2Var;
        me2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void F9() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = li7.s1(this.currentAccount).Z3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = o21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    pm1 pm1Var = new pm1(this, (byte) 12);
                    pm1 pm1Var2 = new pm1(this, (byte) 13);
                    Pattern pattern = ck.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String y2 = am.y2(null, 2131624039);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new rj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(qob.e(am.M(320.0f), am.M(127.17949f), y2)));
                    frameLayout.addView(view, b1f.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.W = frameLayout;
                    ceVar.M0 = 0.3974359f;
                    ceVar.S = jh6.M0(2131749311, null);
                    ceVar.U = am.V2(jh6.M0(2131749312, null));
                    alertDialog$Builder.j(jh6.M0(2131749313, null), pm1Var);
                    alertDialog$Builder.g(jh6.M0(2131752564, null), pm1Var2);
                    showDialog(ceVar);
                }
            }
        }
    }

    public final void Fa(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.p1.e(true, false);
            } else if (getMessagesController().n2(j)) {
                showDialog(new wq2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new hw1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.p1.e(true, false);
                return;
            }
            e g0 = zs0.g0(this.currentAccount, j);
            if (g0 != null) {
                presentFragment(g0);
                return;
            }
            Bundle k = xz6.k(j, "user_id");
            if (this.h != null && j == this.f.id) {
                k.putLong("dialog_id", this.l6);
            }
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
                i = 1;
            }
            profileActivity.J3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final on1 Fb(ca7 ca7Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (ca7Var != null && !ca7Var.O3() && ca7Var.l4()) {
            TLRPC.Message message = ca7Var.k;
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
                        getMessagesController().x3(this.l6, i2, ca7Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.l6, ca7Var.f1(), null, i2, 0L, z2);
                    return null;
                }
                return new on1(this, ca7Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Fc() {
        an4 an4Var = this.L9;
        if (an4Var != null && !an4Var.c) {
            an4Var.c(false);
            try {
                this.L9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Fd() {
        as1 as1Var;
        as1 as1Var2;
        if (rjc.w(this.f) && (as1Var2 = this.p1) != null) {
            as1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (as1Var = this.p1) != null) {
            as1Var.getAvatarImageView().setVisibility(0);
            zr4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Ha);
        }
    }

    public final void G4(ca7 ca7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
        String M0 = jh6.M0(2131689472, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        if (ca7Var.D == 3) {
            ceVar.U = jh6.M0(2131747840, null);
        } else {
            ceVar.U = jh6.a0("NoHandleAppInstalled", null, 2131747867, ca7Var.F0().mime_type);
        }
        showDialog(ceVar);
    }

    public final void G5() {
        hw1 hw1Var = this.Ga;
        if (hw1Var != null) {
            hw1Var.G5();
        }
        float f = 0.0f;
        if (!this.sb) {
            f = am.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float t7 = t7(am.M(7.0f)) + f;
        if (this.g2 != null) {
            t7 += u7(n9c.a);
        }
        if (this.D1 != null) {
            t7 += am.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((V6() * am.M(43.0f)) + t7));
    }

    public final void G6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            ca7 ca7Var = this.H5;
            if (!isEmpty) {
                ca7Var.y1 = charSequence;
                ca7Var.z1 = arrayList;
            } else if (ca7Var.G3()) {
                ca7 ca7Var2 = this.H5;
                ca7Var2.y1 = "";
                ca7Var2.z1 = new ArrayList();
            } else {
                ws1 ws1Var = this.a0;
                if (ws1Var != null) {
                    this.H5.y1 = ws1Var.getFieldText();
                    ca7 ca7Var3 = this.H5;
                    if (ca7Var3.y1 == null && !TextUtils.isEmpty(ca7Var3.k.message)) {
                        this.H5.y1 = "";
                    }
                }
            }
        }
    }

    public final void G7(boolean z) {
        if (this.n3.getTag() != null && !this.t3) {
            if (!this.z3 || this.u3) {
                this.n3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 0.0f);
                    this.w3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.w3.addUpdateListener(new an1(this, (byte) 0));
                    this.w3.addListener(new jr1(this, (byte) 7));
                    this.w3.setStartDelay(this.p3);
                    this.w3.start();
                } else {
                    ValueAnimator valueAnimator = this.w3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.w3 = null;
                    }
                    this.x3 = 0.0f;
                    Wc();
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final void G8() {
        if (li7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            Bd(true);
            am.g3(new wz(this, (byte) 13), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                m41.z(this, 4, 0, this.Ha).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void G9(TLRPC.TL_game tL_game, ca7 ca7Var, String str, long j) {
        qc(tL_game, ca7Var, str, false, j);
        SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Ga(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = ifa.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Ha);
            ArrayList arrayList = new ArrayList();
            vt6 vt6Var = new vt6(0, str, 0, true, 0, 0);
            vt6Var.a = charSequence;
            arrayList.add(vt6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().A(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new bu1(this, q, arrayList), this);
            return;
        }
        G6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        ca7 ca7Var = this.F5;
        ca7 ca7Var2 = this.m4;
        ifa.a0(0, 0, j, 0L, 0L, k7(), accountInstance, this.D5, ca7Var, ca7Var2, this.H5, this.y5, Y6(), null, null, str, null, null, null, null, true, false, false);
        F4();
    }

    public final void Gb(int i, ArrayList arrayList, boolean z) {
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
                    lf4.g(e, true);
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
                String U0 = am.U0(uri);
                if (U0 == null) {
                    String uri3 = uri.toString();
                    String p = MediaController.p(-1L, uri, "file");
                    if (p == null) {
                        Wb();
                    } else {
                        str = uri3;
                        U0 = p;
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
        H6();
        ifa.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, Y6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        E7(false);
    }

    public final void Gc() {
        long j;
        wz wzVar = this.n8;
        if (wzVar != null) {
            am.r(wzVar);
        }
        wz wzVar2 = new wz(this, (byte) 7);
        this.n8 = wzVar2;
        if (this.i8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        am.g3(wzVar2, j);
    }

    public final void Gd() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.m0 == null) {
            return;
        }
        int i2 = 0;
        if (l8() && !this.r0 && ((aVar = this.actionBar) == null || !aVar.C())) {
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
                i2 = am.M(48.0f);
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
        xd();
    }

    @Override
    public final void H(final vt6 vt6Var, final wmc wmcVar, final boolean z, final int i, final boolean z2, long j) {
        if (vt6Var == null) {
            return;
        }
        this.Ed.a(false, true);
        ca7 ca7Var = this.H5;
        if (ca7Var != null && ca7Var.r5() && !ve2.z(this.currentAccount, 24, ca7.B0(this.H5.k))) {
            pc7 pc7Var = this.y5;
            if (pc7Var == null) {
                pc7Var = pc7.b(this.H5.k.suggested_post);
            }
            if (!o5b.R(this.currentAccount, pc7Var.a)) {
                yc(pc7Var);
                return;
            }
        }
        if (wmcVar != null && wmcVar.s) {
            pn1 pn1Var = new pn1(this, (byte) 16);
            this.I7 = pn1Var;
            am.g3(pn1Var, 3000L);
        }
        G6(vt6Var.a, vt6Var.n);
        ck.Y(this.currentAccount, a(), 1, new xkc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                hw1 hw1Var = hw1.this;
                ca7 ca7Var2 = hw1Var.H5;
                vt6 vt6Var2 = vt6Var;
                wmc wmcVar2 = wmcVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (ca7Var2 != null && ca7Var2.r5()) {
                    pc7 pc7Var2 = hw1Var.y5;
                    if (pc7Var2 == null) {
                        pc7Var2 = pc7.b(hw1Var.H5.k.suggested_post);
                    }
                    pc7 pc7Var3 = pc7Var2;
                    if (vt6Var2.b) {
                        k5 accountInstance = hw1Var.getAccountInstance();
                        String str = vt6Var2.I;
                        String str2 = vt6Var2.g;
                        TLRPC.Photo photo = vt6Var2.e;
                        long j2 = hw1Var.l6;
                        ca7 ca7Var3 = hw1Var.H5;
                        ca7 ca7Var4 = hw1Var.m4;
                        wv1 wv1Var = hw1Var.D5;
                        ArrayList arrayList = vt6Var2.n;
                        int i3 = vt6Var2.x;
                        boolean z5 = vt6Var2.M;
                        CharSequence charSequence = vt6Var2.a;
                        ifa.a0(i3, i2, j2, vt6Var2.y, l.longValue(), hw1Var.k7(), accountInstance, wv1Var, ca7Var3, ca7Var4, null, pc7Var3, hw1Var.Y6(), wmcVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (vt6Var2.h != null) {
                        ifa.Y(hw1Var.getAccountInstance(), vt6Var2.h, vt6Var2.c, null, hw1Var.l6, hw1Var.H5, hw1Var.m4, hw1Var.D5, vt6Var2.n, vt6Var2.r, null, vt6Var2.x, null, wmcVar2, z3, i2, z4, vt6Var2.a, hw1Var.Y6(), vt6Var2.y, l.longValue(), hw1Var.k7(), pc7Var3);
                    } else if (vt6Var2.I != null) {
                        ifa.Y(hw1Var.getAccountInstance(), vt6Var2.I, vt6Var2.c, null, hw1Var.l6, hw1Var.H5, hw1Var.m4, hw1Var.D5, vt6Var2.n, vt6Var2.r, null, vt6Var2.x, null, wmcVar2, z3, i2, z4, vt6Var2.a, hw1Var.Y6(), vt6Var2.y, l.longValue(), hw1Var.k7(), pc7Var3);
                    }
                } else if (vt6Var2.b) {
                    k5 accountInstance2 = hw1Var.getAccountInstance();
                    String str3 = vt6Var2.I;
                    String str4 = vt6Var2.g;
                    TLRPC.Photo photo2 = vt6Var2.e;
                    long j3 = hw1Var.l6;
                    ca7 ca7Var5 = hw1Var.F5;
                    ca7 ca7Var6 = hw1Var.m4;
                    wv1 wv1Var2 = hw1Var.D5;
                    ArrayList arrayList2 = vt6Var2.n;
                    int i4 = vt6Var2.x;
                    ca7 ca7Var7 = hw1Var.H5;
                    boolean z6 = vt6Var2.M;
                    CharSequence charSequence2 = vt6Var2.a;
                    ifa.a0(i4, i2, j3, vt6Var2.y, l.longValue(), hw1Var.k7(), accountInstance2, wv1Var2, ca7Var5, ca7Var6, ca7Var7, hw1Var.y5, hw1Var.Y6(), wmcVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (vt6Var2.h != null) {
                    ifa.Y(hw1Var.getAccountInstance(), vt6Var2.h, vt6Var2.c, null, hw1Var.l6, hw1Var.F5, hw1Var.m4, hw1Var.D5, vt6Var2.n, vt6Var2.r, null, vt6Var2.x, hw1Var.H5, wmcVar2, z3, i2, z4, vt6Var2.a, hw1Var.Y6(), vt6Var2.y, l.longValue(), hw1Var.k7(), hw1Var.y5);
                } else if (vt6Var2.I != null) {
                    ifa.Y(hw1Var.getAccountInstance(), vt6Var2.I, vt6Var2.c, null, hw1Var.l6, hw1Var.F5, hw1Var.m4, hw1Var.D5, vt6Var2.n, vt6Var2.r, null, vt6Var2.x, hw1Var.H5, wmcVar2, z3, i2, z4, vt6Var2.a, hw1Var.Y6(), vt6Var2.y, l.longValue(), hw1Var.k7(), hw1Var.y5);
                }
                hw1Var.F4();
            }
        }, j);
    }

    public final void H4() {
        long j;
        ye2 ye2Var = this.sa;
        if (ye2Var != null) {
            if (this.x4) {
                if (ye2Var.I != null) {
                    if (getParentLayout() != null) {
                        ne0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ya, this.Xa);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.sa.I;
                    long j2 = this.l6;
                    int i = this.Xa;
                    int i2 = this.Ya;
                    if (getParentLayout() != null) {
                        ne0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.sa.a);
                    bundle.putInt("dialog_filter_id", this.sa.b);
                    bundle.putBoolean("pulled", true);
                    hw1 h = zr4.h(this, -this.l6, this.sa.I, 0, bundle);
                    h.ua = true;
                    Xd = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = ye2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                C4();
                ye2 ye2Var2 = this.sa;
                TLRPC.Chat chat3 = ye2Var2.H;
                long j4 = ye2Var2.a0;
                int i3 = ye2Var2.a;
                int i4 = ye2Var2.b;
                if (getParentLayout() != null) {
                    ne0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.sa.H;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.sa.a);
                bundle2.putInt("dialog_filter_id", this.sa.b);
                bundle2.putBoolean("pulled", true);
                li7.s1(this.currentAccount).Z3.edit().remove("diditem" + this.sa.a0).apply();
                hw1 hw1Var = new hw1(bundle2);
                ArrayList arrayList = this.dc;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.dc;
                    hw1Var.dc = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                hw1Var.ua = true;
                Xd = true;
                presentFragment(hw1Var, true);
            }
        }
    }

    public final void H5() {
        if (this.b1 != null) {
            this.b1.setPadding(am.M(7.0f) + ((int) ((1.0f - V6()) * (1.0f - this.Hd.e) * o7())), am.M(7.0f), am.M(7.0f), am.M(7.0f));
        }
    }

    public final void H6() {
        CharSequence charSequence;
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            charSequence = ws1Var.getFieldText();
        } else {
            charSequence = null;
        }
        G6(charSequence, null);
    }

    public final void H7(boolean z) {
        if (!z) {
            xl5 xl5Var = this.B2;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            xl5 xl5Var2 = this.v2;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
            }
            xl5 xl5Var3 = this.x2;
            if (xl5Var3 != null) {
                xl5Var3.f(true);
            }
        }
        xl5 xl5Var4 = this.A2;
        if (xl5Var4 != null) {
            xl5Var4.f(true);
        }
        xl5 xl5Var5 = this.z2;
        if (xl5Var5 != null) {
            xl5Var5.f(true);
        }
        xl5 xl5Var6 = this.I2;
        if (xl5Var6 != null) {
            xl5Var6.f(true);
        }
        xl5 xl5Var7 = this.J2;
        if (xl5Var7 != null) {
            xl5Var7.f(true);
        }
        xl5 xl5Var8 = this.C2;
        if (xl5Var8 != null) {
            xl5Var8.f(true);
        }
        xl5 xl5Var9 = this.D2;
        if (xl5Var9 != null) {
            xl5Var9.f(true);
        }
        fvc fvcVar = this.K2;
        if (fvcVar != null) {
            fvcVar.f(true);
        }
        xl5 xl5Var10 = this.Y0;
        if (xl5Var10 != null) {
            xl5Var10.f(true);
        }
        xl5 xl5Var11 = this.a1;
        if (xl5Var11 != null) {
            xl5Var11.f(true);
        }
        xl5 xl5Var12 = this.Z0;
        if (xl5Var12 != null) {
            xl5Var12.f(true);
        }
    }

    public final void H8() {
        if (this.m3.getAlpha() != 0.0f && !this.actionBar.C() && !c8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.m3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            m8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void H9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Ha() {
        this.g6 = true;
        this.fragmentBeginToShow = true;
        this.ya = null;
        this.m1.invalidate();
        this.m1.setSkipBackgroundDrawing(false);
        this.va = false;
        this.fragmentView.setAlpha(1.0f);
        this.p1.setTranslationY(0.0f);
        this.p1.getAvatarImageView().setScaleX(1.0f);
        this.p1.getAvatarImageView().setScaleY(1.0f);
        this.p1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Hb(ca7 ca7Var, td2 td2Var, int i, boolean z) {
        boolean z2;
        x97 v7 = v7(ca7Var);
        boolean z3 = false;
        if (v7 != null) {
            ArrayList arrayList = v7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((ca7) arrayList.get(i2)).f1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    v7 = null;
                    break;
                }
            }
        }
        if (v7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        td2Var.setDrawSelectionBackground(z2);
        if (v7 == null) {
            z3 = true;
        }
        td2Var.p3(true, z3, z);
    }

    public final void Hc(int i) {
        int i2;
        boolean z;
        if (!this.sb && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                ca7 ca7Var = (ca7) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(ca7Var.f1(), null) == null && sparseArrayArr[1].get(ca7Var.f1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (ca7) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (ca7) sparseArrayArr[1].valueAt(i4));
                }
                ye9 ye9Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!ye9Var.c2) {
                    ye9Var.l2 = new int[2];
                    ye9Var.v1(ye9Var, true);
                    ye9Var.g2 = obj;
                    ye9Var.c2 = true;
                    ye9Var.f2 = i;
                    ye9Var.e2 = i;
                }
            }
        }
    }

    public final void Hd() {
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
    public final void I(float f, int i) {
        if (i == 2 && f == 0.0f) {
            oo8 oo8Var = this.Od;
            if (oo8Var != null) {
                this.m1.removeView(oo8Var);
                this.Od = null;
            }
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.n1();
            }
        }
    }

    public final void I4(boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.I4(boolean, boolean):void");
    }

    public final void I5() {
        float f = this.V9;
        ht1 ht1Var = this.D1;
        if (ht1Var != null) {
            ht1Var.setTranslationY(f);
            f += am.M(35.0f) * this.D1.F;
        }
        ts1 ts1Var = this.E1;
        if (ts1Var != null) {
            ts1Var.setTranslationY(f);
        }
        float V6 = (V6() * am.M(43.0f)) + f;
        r9c r9cVar = this.g2;
        n9c n9cVar = n9c.a;
        if (r9cVar != null) {
            r9cVar.setSideMenuBackgroundMarginTop((V6() * t7(am.M(7.0f))) + V6);
            float u7 = u7(n9cVar);
            float a = aue.a(this.Hd.e);
            float V62 = V6();
            V6 += aue.a(Math.min(i2f.a(aue.a(a), 0.0f, 1.0f), i2f.a(aue.a(V62), 0.0f, 1.0f))) * u7;
        }
        d12 d12Var = this.b1;
        if (d12Var != null) {
            d12Var.setTranslationY((V6 - am.M(5.0f)) - (V6() * u7(n9cVar)));
        }
    }

    public final void I6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.s8 != null && !ve2.r0(chat) && !this.e.creator) {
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

    public final void I7() {
        ValueAnimator valueAnimator = this.ec;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        mm1 mm1Var = this.o3;
        if (mm1Var != null && mm1Var.getTag() != null) {
            this.o3.setTag(null);
            mm1 mm1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new wm1(this, mm1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, mm1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.ec = ofFloat;
            ofFloat.start();
        }
    }

    public final void I8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        ifa.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, Y6(), 0L, k7(), this.y5);
    }

    public final void I9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        fw1 fw1Var = this.Ha;
        int i4 = vb2.M;
        vy0 vy0Var = new vy0(1, (ewb) fw1Var, (Context) parentActivity, false);
        vy0Var.H(jwb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624079, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = am.M(80.0f);
        int i5 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i5, fw1Var));
        dxb M2 = hxb.M(i5);
        imageView.setBackground(K);
        hxb.j(imageView, K, M2, null, fw1Var);
        linearLayout.addView((View) imageView, b1f.t(80, 80, 1, 0, 16, 0, 16));
        boolean N3 = li7.s1(i3).N3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        int i6 = jwb.j5;
        hxb.X(textView, i6, fw1Var);
        textView.setTextSize(1, 20.0f);
        if (N3) {
            i = 2131746696;
        } else {
            i = 2131746697;
        }
        textView.setText(jh6.M0(i, null));
        linearLayout.addView(textView, b1f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        hxb.X(textView2, i6, fw1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = rjc.k(li7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (N3) {
            i2 = 2131746694;
        } else {
            i2 = 2131746695;
        }
        gp9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, b1f.t(-1, -2, 1, 12, 9, 12, 19));
        if (!N3) {
            fs8 fs8Var = new fs8(fw1Var, parentActivity, true);
            fs8Var.setOnClickListener(new kh(vy0Var, (byte) 4));
            fs8Var.c(jh6.M0(2131746698, null), false, false);
            linearLayout.addView(fs8Var, b1f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        vy0Var.N = linearLayout;
        vy0Var.show();
    }

    public final void Ia(long j, boolean z) {
        if (this.g2 != null && rjc.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        j6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new ep1(this, j, z), new gp0(this, j, (byte) 2));
        this.D0.J(false);
    }

    public final void Ib(SpannableStringBuilder spannableStringBuilder, String str) {
        boolean z;
        float f;
        String str2 = this.Ab;
        if (str2 != null && !str2.equals(str) && this.E0.isAttachedToWindow() && this.E0.getMeasuredWidth() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Bb = this.Ab;
        this.Ab = str;
        bt1 bt1Var = this.E0;
        if (z) {
            r63 r63Var = r63.h;
            bt1Var.O = (short) 320;
            bt1Var.P = r63Var;
            bt1Var.Q = 12.0f;
            bt1Var.setRollChangedWords(!"add_chats".equals(str));
            bt1 bt1Var2 = this.E0;
            if ("add_chats".equals(this.Bb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            bt1Var2.setReplaceOutEnd(f);
            this.E0.a(spannableStringBuilder, true);
            this.E0.setRollChangedWords(false);
            return;
        }
        bt1Var.setText(spannableStringBuilder);
    }

    public final void Ic() {
        am.e0(this.A0, new ua((byte) 2, this, S7()));
    }

    public final void Id(ykc ykcVar) {
        int i;
        int i2;
        fs1 fs1Var = this.A0;
        if (fs1Var != null) {
            if (!this.R4 && this.c8 != null) {
                int childCount = fs1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof td2) {
                        ca7 messageObject = ((td2) childAt).getMessageObject();
                        ca7 ca7Var = this.c8;
                        if (messageObject == ca7Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(ca7Var) >= 0) {
                                i = arrayList.indexOf(this.c8) + this.D0.K;
                                i2 = i7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.A0.getChildCount();
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof td2) {
                    td2 td2Var = (td2) childAt2;
                    ca7 messageObject2 = td2Var.getMessageObject();
                    if (((Boolean) ykcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        td2Var.A3(messageObject2, td2Var.getCurrentMessagesGroup(), td2Var.M2(), td2Var.N2(), td2Var.D2(), td2Var.H2());
                        qu1 qu1Var = this.D0;
                        this.A0.getClass();
                        qu1Var.L(RecyclerView.S(td2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    public final boolean J4() {
        if (!ve2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!rjc.w(user) || !user.bot_forum_sidebar) {
                if (!rjc.w(this.f) && !ve2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void J5() {
        ArrayList arrayList;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i;
        ca7 ca7Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            vn6 vn6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                ca7 ca7Var2 = (ca7) sparseArray.valueAt(i3);
                if (ca7Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(ca7Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = ca7Var2.C.k.fwd_from) != null && ca7.C1(messageFwdHeader.saved_from_peer) == this.l6 && (i = ca7Var2.C.k.fwd_from.channel_post) != 0 && (ca7Var = (ca7) this.G6[i2].get(i)) != null && (messageReplies = ca7Var.k.replies) != null) {
                        messageReplies.replies++;
                        ca7Var.k1 = true;
                        TLRPC.Message message = ca7Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (ca7.C1(ca7Var.k.replies.recent_repliers.get(i4)) == ca7.C1(peer)) {
                                ca7Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        ca7Var.k.replies.recent_repliers.add(i2, peer);
                        if (!ca7Var2.O3()) {
                            ca7Var.k.replies.max_id = ca7Var2.f1();
                        }
                        zk7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int f1 = ca7Var.f1();
                        TLRPC.MessageReplies messageReplies2 = ca7Var.k.replies;
                        messagesStorage.a.b(new wi7(messagesStorage, f1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (ca7Var.A2()) {
                            x97 x97Var = (x97) this.P6.f(ca7Var.d1());
                            if (x97Var != null) {
                                ArrayList arrayList4 = x97Var.d;
                                if (vn6Var == null) {
                                    vn6Var = new vn6();
                                }
                                vn6Var.k(x97Var.a, x97Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((ca7) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(ca7Var)) >= 0) {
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
                if (vn6Var != null) {
                    int m = vn6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        x97 x97Var2 = (x97) vn6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((ca7) j10.g(1, x97Var2.d));
                        if (indexOf2 >= 0) {
                            qu1 qu1Var = this.D0;
                            if (!qu1Var.O) {
                                qu1Var.m(indexOf2 + qu1Var.K, x97Var2.d.size());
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

    public final void J6(defpackage.ca7 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.J6(ca7, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final boolean J7(boolean z) {
        tt1 tt1Var;
        tt1 tt1Var2 = this.M2;
        if (tt1Var2 == null || tt1Var2.getTag() != null) {
            return false;
        }
        d12 d12Var = this.b1;
        if (d12Var != null && (tt1Var = this.M2) != null) {
            d12Var.j(tt1Var, false, z);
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

    public final void J8(int i, View view) {
        an anVar;
        TLRPC.User user;
        char c;
        zs1 zs1Var;
        zs1 zs1Var2;
        if (i != 0) {
            y67 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.x1(i3, i4, this.X1.getAdapter().G + "@" + ve2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.x1(i3, i4, j10.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof y89) {
                if (!getUserConfig().p()) {
                    showDialog(new os8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                y89 y89Var = (y89) J;
                ck.X(this.currentAccount, this.l6, Math.max(1, y89Var.a()), new y0(this, y89Var, (byte) 19));
            } else {
                y97 y97Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !r5(view)) {
                        if (view instanceof bbb) {
                            y97Var = ((bbb) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        ck.X(this.currentAccount, a(), 1, new qv0(this, tL_document, ca7.U(tL_document), this.X1.getAdapter().L(i2), y97Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (zs1Var2 = this.g3) != null && zs1Var2.getVisibility() == 0) {
                        wb(chat, null);
                        return;
                    }
                    String K = ve2.K(chat, false);
                    if (K != null) {
                        this.a0.x1(i3, i4, ah4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (zs1Var = this.g3) != null && zs1Var.getVisibility() == 0) {
                        wb(null, user2);
                    } else if (rjc.p(user2) != null) {
                        this.a0.x1(i3, i4, "@" + rjc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(ah4.o(rjc.k(user2, false), " "));
                        spannableString.setSpan(new ngc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.x1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof v67) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        v67 v67Var = (v67) J;
                        gfa b = gfa.b(v67Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = Y6();
                        b.X = v67Var.b;
                        b.R = k7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        E7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            ck.I(getParentActivity(), this.l6, new q11(this, (String) J, (byte) 12), this.Ha);
                            return;
                        } else if (!r5(view)) {
                            ck.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 20));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.a0.x1(i3, i4, J + " ", false);
                } else if (J instanceof TLRPC.BotInlineResult) {
                    if (this.a0.getFieldText() != null) {
                        if (this.g4 == 1 || !r5(view)) {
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
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
                                    String M0 = jh6.M0(2131745246, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.S = M0;
                                    if (c == 1) {
                                        ceVar.U = jh6.M0(2131750430, null);
                                    } else {
                                        ceVar.U = jh6.M0(2131748833, null);
                                    }
                                    alertDialog$Builder.g(jh6.M0(2131747489, null), null);
                                    showDialog(ceVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.X1.getAdapter().S);
                                this.lb = arrayList;
                                PhotoViewer.r0().T1(null, this, this.Ha);
                                PhotoViewer.r0().o1(arrayList, this.X1.getAdapter().M(i2), 3, false, this.mb, this);
                                return;
                            }
                            ck.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 21));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    ek1 ek1Var = new ek1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 8);
                    if (this.hc) {
                        ek1Var.run();
                    } else {
                        b6d.a(getParentActivity(), new y0(this, ek1Var, (byte) 24), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    os1 os1Var = this.X1;
                    if (os1Var != null && (user = os1Var.getAdapter().x0) != null) {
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
                            presentFragment(new hw1(bundle));
                        }
                    }
                } else if (J instanceof nx6) {
                    String str = ((nx6) J).a;
                    ws1 ws1Var = this.a0;
                    ws1Var.a0();
                    ws1Var.V0.d(str);
                    if (str != null && str.startsWith("animated_")) {
                        try {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                lf4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = pm.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(ca7.U(e2));
                            if (e2 != null) {
                                anVar = new an(e2, fontMetricsInt);
                            } else {
                                anVar = new an(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(anVar, 0, spannableString2.length(), 33);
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

    public final void J9(long j) {
        if (o5b.v(this.currentAccount, false).m().amount < j) {
            new i7b(getParentActivity(), getResourceProvider(), j, 13, fi3.s(a()), new po1(this, (byte) 6), a()).show();
        } else {
            new j7b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ja() {
        if (this.V4.size() != 1 || this.n4 == null || ((Integer) this.V4.get(0)).intValue() != this.n4.f1()) {
            return false;
        }
        return true;
    }

    public final void Jb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Ha != null && this.Fa == null) {
            mxb c = mxb.c(chatTheme);
            yg2 e = yg2.e(this.currentAccount);
            e.q(this.l6, mxb.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                p14 g = e.g(c);
                if (g == null) {
                    g = new p14(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                p14 p14Var = g;
                fw1 fw1Var = this.Ha;
                TLRPC.WallPaper wallPaper = fw1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fw1Var.r(p14Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                pm1 pm1Var = new pm1(this, (byte) 21);
                String str = c.b;
                if (c.b()) {
                    pm1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    p14 p14Var2 = (p14) e.e.get(str);
                    if (p14Var2 != null) {
                        p14Var2.k();
                        pm1Var.onComplete(p14Var2);
                    } else {
                        pm1Var.onComplete(null);
                    }
                } else {
                    e.o(new wg2(c, pm1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            fw1 fw1Var2 = this.Ha;
            p14 p14Var3 = fw1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            fw1Var2.r(p14Var3, c2, z, null, false);
        }
    }

    public final void Jc(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            vy0 C = ck.C(this.l6, c(), this.Ha, this);
            boolean Y7 = Y7();
            C.g0 = Y7;
            C.h = Y7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            m41.z(this, 4, 0, this.Ha).j();
        }
    }

    public final void Jd(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Jd(boolean):void");
    }

    public final int K4(int i) {
        ca7 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View Z0 = this.A0.Z0(i);
            if (Z0 == null) {
                break;
            }
            if (Z0 instanceof td2) {
                td2 td2Var = (td2) Z0;
                messageObject = td2Var.getMessageObject();
                i2 = td2Var.getAdditionalPaddingHeight();
            } else if (Z0 instanceof mm1) {
                messageObject = ((mm1) Z0).getMessageObject();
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

    public final void K5(boolean z) {
        boolean z2;
        Za();
        if (this.Fb) {
            this.Fb = false;
            this.Gb = false;
            is1 is1Var = this.C0;
            if (is1Var != null) {
                is1Var.G = true;
            }
        }
        this.M6.clear();
        this.J6.clear();
        this.K6.clear();
        this.z6.clear();
        this.P6.b();
        this.y4 = false;
        qu1 qu1Var = this.D0;
        if (qu1Var != null) {
            if (qu1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            uc(z2);
        }
        fs1 fs1Var = this.A0;
        if (fs1Var != null) {
            fs1Var.setEmptyView(null);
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
        qu1 qu1Var2 = this.D0;
        if (qu1Var2 != null && !qu1Var2.O) {
            qu1Var2.J(false);
        }
    }

    public final int K6() {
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
            ca7 ca7Var = (ca7) arrayList3.get(i12);
            Integer num = ca7Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = ca7Var.D;
                if (i16 == 0) {
                    int Z5 = ca7Var.Z5();
                    if ((ca7.o1(ca7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (ca7.o1(ca7Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = am.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = Z5 + i11;
                    if (ca7Var.e4()) {
                        i10 = am.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = am.a1(z);
                    } else if (i16 == 2) {
                        i10 = am.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = am.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = am.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = am.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = am.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = am.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = am.u;
                                } else if (i16 == 19) {
                                    i6 = am.M(30.0f) + ca7Var.Z5();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (am.R1()) {
                                        min = am.R0() * 0.7f;
                                    } else {
                                        Point point = am.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = am.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > am.a1(z2)) {
                                        i17 = am.a1(z2);
                                    }
                                    if (M2 > am.a1(z2)) {
                                        M2 = am.a1(z2);
                                    }
                                    ArrayList arrayList8 = ca7Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) ca7Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = am.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < am.M(120.0f)) {
                                                M2 = am.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = am.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = am.q;
                                    float f2 = point2.y * 0.4f;
                                    if (am.R1()) {
                                        i7 = am.R0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = ca7Var.F0();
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
                                        i9 = am.M(100.0f) + i8;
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
                                    i6 = am.M(14.0f) + i8;
                                    ca7Var.a3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = am.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = am.M(30.0f);
                        }
                        i6 = M;
                        ca7Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                ca7Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (ca7Var.r4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (ca7Var.B2()) {
                if (!hashSet.contains(Long.valueOf(ca7Var.d1()))) {
                    hashSet.add(Long.valueOf(ca7Var.d1()));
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
            ca7 ca7Var2 = (ca7) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (ca7Var2.B2()) {
                if (!hashSet.contains(Long.valueOf(ca7Var2.d1()))) {
                    hashSet.add(Long.valueOf(ca7Var2.d1()));
                }
                if (ca7Var2.r4() && !ca7Var2.B2() && ca7Var2 != this.c8) {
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
                        if (Math.abs(i24 - indexOf) > this.Lc + 1 && Math.abs(i25 - i3) > this.Lc + 1 && Math.abs(i26 - (i15 + i30)) > am.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Lc + 1 && Math.abs(i28 - i3) > this.Lc + 1 && Math.abs(i27 - i15) > am.q.y)) {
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
            if (ca7Var2.r4()) {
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
            ca7 ca7Var3 = (ca7) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!ca7Var3.B2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(ca7Var3.d1()))) {
                hashSet.add(Long.valueOf(ca7Var3.d1()));
                i32++;
            }
            if (!ca7Var3.r4() && !ca7Var3.B2() && ca7Var3 != this.c8) {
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
                    if (Math.abs(i39 - i34) >= this.Lc + 1 && Math.abs(i40 - i32) >= this.Lc + 1 && Math.abs(i41 - (intValue3 + i33)) > am.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Lc + 1 && Math.abs(i38 - i32) >= this.Lc + 1 && Math.abs(i37 - i33) > am.q.y)) {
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

    public final void K7() {
        nt1 nt1Var = this.Zb;
        if (nt1Var == null) {
            return;
        }
        this.Zb = null;
        nt1Var.b();
        if (nt1Var.getReactionsWindow() != null && nt1Var.getReactionsWindow().a != null) {
            nt1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        nt1Var.animate().alpha(0.01f).translationY(-am.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new ek1(this, nt1Var, (byte) 20)).setDuration(180L).start();
    }

    public final void K8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof ca7) {
                va((ca7) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                ca7 ca7Var = (ca7) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Mb(false, true, false);
                rx6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                qd(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                am.f3(new on1(this, ca7Var, (byte) 1));
            }
        } else {
            rx6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                ca7 ca7Var2 = (ca7) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(ru7.J0, Integer.valueOf(i2), Integer.valueOf(ca7Var2.f1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(ca7.B0(ca7Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            pc(false);
        }
    }

    public final void K9(long j) {
        if (o5b.v(this.currentAccount, false).m().amount < j) {
            new i7b(getParentActivity(), getResourceProvider(), j, 13, fi3.s(a()), new po1(this, (byte) 6), a()).show();
        } else {
            new j7b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ka() {
        td2 td2Var;
        this.Fd.a(false, true);
        oo8 oo8Var = this.Od;
        if (oo8Var != null && (td2Var = oo8Var.n) != null && td2Var.getDelegate() != null) {
            oo8Var.n.getDelegate().p1(oo8Var.n, false);
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.F1(true, true, false);
            this.a0.v7 = null;
        }
    }

    public final void Kb(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Kb(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.A0 && view != this.m1) {
            view.setEnabled(z);
        }
    }

    public final void Kc(r7 r7Var, boolean z) {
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

    @Override
    public final boolean L() {
        return this.B8;
    }

    public final float L4(boolean z) {
        float f;
        float f2;
        float f3;
        ws1 ws1Var = this.a0;
        float f4 = 0.0f;
        if (ws1Var != null) {
            if (z) {
                f = ws1Var.O7;
            } else {
                f = ws1Var.N7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, am.M(44.0f));
        float M = am.M(44.0f);
        on0 on0Var = this.Fd;
        vtf vtfVar = this.Kd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(vtfVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(vtfVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (on0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) vtfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = on0Var.e;
            f3 = f5;
        }
        if (!this.sb && !isInPreviewMode()) {
            return am.U1(Math.max(am.U1(M, max, f3) * f2, am.M(44.0f)), -am.M(7.0f), f4);
        }
        return am.U1(M, max, f3) * f2;
    }

    public final void L5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                j10.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.W7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.W6[0] = false;
            this.X6 = false;
            qu1 qu1Var = this.D0;
            if (qu1Var != null && qu1Var.G < 0) {
                qu1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.B6 = i3;
            this.D6 = dialog2.unread_mentions_count;
            if (this.C6 != i3) {
                c12 c12Var = this.y1;
                if (c12Var != null) {
                    c12Var.c(1, i3, this.f6);
                }
                this.C6 = this.B6;
                gd();
            }
            int i4 = this.D6;
            int i5 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i4 != i5) {
                this.D6 = i5;
                if (i5 <= 0) {
                    this.D6 = 0;
                    this.E6 = true;
                    oc(false);
                } else {
                    c12 c12Var2 = this.y1;
                    if (c12Var2 != null) {
                        c12Var2.c(2, i5, true);
                    }
                    oc(true);
                }
            }
            n5(false);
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
        C7();
        jd(0, true);
        if (this.E8 != null) {
            this.E8 = null;
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.J1(null, true, false);
            }
        }
        if (this.R != null) {
            uc(false);
            V5(false);
            this.A0.setEmptyView(this.f1);
        }
        qu1 qu1Var2 = this.D0;
        if (qu1Var2 != null) {
            qu1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.x8 == null) {
            this.x8 = "";
            Rc(false);
        }
    }

    public final void L7() {
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        e41 e41Var = this.P3;
        if (e41Var != null) {
            e41Var.c(0L, false);
        }
        st1 st1Var = this.O3;
        if (st1Var != null) {
            st1Var.d(0, true);
        }
    }

    public final void L8(boolean[] zArr, Context context) {
        ca7 ca7Var;
        ca7 ca7Var2 = this.F5;
        if (ca7Var2 == null || !ca7.d3(ca7Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.qc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                pc7 pc7Var = this.y5;
                if (pc7Var == null) {
                    pc7Var = pc7.a();
                }
                new oc7(context, i, j, pc7Var, this, getResourceProvider(), 0, new qm1(this, (byte) 2)).show();
            } else if (b == 1 && (ca7Var = this.H5) != null) {
                if (ca7Var.r5() && !z) {
                    pc7 pc7Var2 = this.y5;
                    if (pc7Var2 == null) {
                        pc7Var2 = pc7.a();
                    }
                    yc(pc7Var2);
                } else if (this.H5.t() && this.G5 == 0) {
                    if (this.Y1 == null) {
                        T5();
                    }
                    this.Y1.U0(-1, this.H5);
                    na();
                } else {
                    k(this.H5.f1(), 0, true, 0, true, 0);
                }
            } else if (this.x5 != null) {
                if (b == 2) {
                    if (!fi3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = uma.a;
                        SharedPreferences.Editor edit = li7.e1().edit();
                        uma.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        sa(0);
                        return;
                    }
                    ca7 ca7Var3 = this.F5;
                    if (ca7Var3 != null) {
                        k(ca7Var3.f1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = uma.a;
                    SharedPreferences.Editor edit2 = li7.e1().edit();
                    uma.O = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    sa(1);
                } else if (b == 4) {
                    sa(2);
                }
            }
        }
    }

    public final void L9(String str) {
        Uri parse = Uri.parse(str);
        bh5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void La(td2 td2Var) {
        oo8 oo8Var;
        if (this.Fd.f && (oo8Var = this.Od) != null && oo8Var.n == td2Var) {
            Editable text = oo8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().n4.V.f()) {
                ifa B = ifa.B(this.currentAccount);
                ca7 messageObject = td2Var.getMessageObject();
                qo8 attachedMedia = this.Od.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia n1 = ca7.n1(messageObject);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = ca7.B0(messageObject.k);
                        messageObject.f1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) n1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof uo8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((uo8) attachedMedia).c);
                            ifa.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof ap8) {
                            ap8 ap8Var = (ap8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) ap8Var.b, null, null, null, false, false, ap8Var.c);
                        } else if (attachedMedia instanceof xo8) {
                            tL_inputPollAnswer.input_media = j1c.h(((xo8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof vo8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((vo8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ka();
                return;
            }
            am.C3(this.Od.a);
        }
    }

    public final void Lb(boolean z) {
        Mb(z, false, true);
    }

    public final void Lc(ca7 ca7Var) {
        if (ca7Var == null) {
            return;
        }
        e41 e41Var = this.P3;
        if (e41Var != null) {
            e41Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(ca7Var.f1()));
        int i = this.e5;
        getNotificationCenter().k(ru7.v0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = m41.B(this, false, new ou6(this, arrayList2, arrayList, i, (byte) 11), new on1(this, ca7Var, (byte) 2), this.Ha).j();
    }

    public final boolean M4(ca7 ca7Var) {
        if (!a8()) {
            TLRPC.Message message = ca7Var.k;
            if ((message == null || !message.noforwards) && !ca7Var.g4() && !ca7Var.S4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void M5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.o6[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        C7();
        jd(0, true);
        Jd(z);
        wd();
    }

    public final rg0 M6(int i, boolean z) {
        ca7 messageObject;
        fs1 fs1Var = this.A0;
        if (fs1Var != null) {
            int childCount = fs1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof td2) {
                    messageObject = ((td2) childAt).getMessageObject();
                } else if (childAt instanceof mm1) {
                    messageObject = ((mm1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.f1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.R9 - this.T9) - am.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.eb) {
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

    public final void M7() {
        boolean z;
        qd(0, 0, -1);
        getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
        if (TextUtils.isEmpty(this.I3) && this.F3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.H3 = z;
        this.r0 = z;
        Rc(false);
        td();
    }

    public final void M8() {
        ca7 ca7Var;
        ca7 ca7Var2;
        ea7 ea7Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.qc;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            ga7 ga7Var = this.x5;
            if (ga7Var != null) {
                ga7Var.f(null, null, this.l6, null);
            }
            E6();
        } else if (b == 3) {
            ga7 ga7Var2 = this.x5;
            if (ga7Var2 != null && !ga7Var2.c() && (ea7Var = this.x5.b) != null && (arrayList = ea7Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    ca7 ca7Var3 = (ca7) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = ca7.B0(ca7Var3.k);
                        j = ca7Var3.a1();
                    } else if (j != ca7Var3.a1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
                ce ceVar = alertDialog$Builder.a;
                ceVar.G0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = jh6.a0("CancelForwardPrivate", null, 2131752558, jh6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), px2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = jh6.a0("CancelForwardChat", null, 2131752559, jh6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                ceVar.U = am.V2(a0);
                ceVar.S = jh6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(jh6.M0(2131752557, null), new pm1(this, (byte) 0));
                alertDialog$Builder.g(jh6.M0(2131744993, null), new pm1(this, (byte) 1));
                showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            ga7 ga7Var3 = this.x5;
            if (ga7Var3 != null) {
                int i2 = this.currentAccount;
                ca7 ca7Var4 = this.F5;
                if (ca7Var4 == this.m4) {
                    ca7Var2 = null;
                } else {
                    ca7Var2 = ca7Var4;
                }
                ga7Var3.e(i2, null, null, ca7Var2, this.D5, this.H5);
            }
            ws1 ws1Var = this.a0;
            ws1Var.M3 = null;
            ws1Var.N3 = false;
            C6();
            E6();
        } else {
            if (ve2.c0(this.e) && !this.x4 && (ca7Var = this.F5) != null) {
                long c2 = ca7.c2(this.currentAccount, ca7Var.k, true, false);
                if (c2 != 0) {
                    getMediaDataController().F(this.l6, c2, false);
                }
            }
            cc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void M9(uz5 uz5Var) {
        if (this.Oc == null) {
            return;
        }
        uz5Var.v();
        Z9(this.Oc, false, true);
        v11.t(getParentActivity(), Uri.parse(this.Oc.T0), true, false, false, null, null, false, li7.s1(this.currentAccount).n4.K2.f, false, false);
    }

    public final void Ma(td2 td2Var) {
        no8 no8Var;
        int i;
        if (this.a0 != null) {
            on0 on0Var = this.Fd;
            if (!on0Var.f && td2Var.getMessageObject() != null) {
                vu1 vu1Var = this.m1;
                RectF rectF = am.P;
                frc.c(td2Var, vu1Var, rectF);
                Rect rect = am.Q;
                zd2 zd2Var = td2Var.w2;
                if (zd2Var != null && (no8Var = zd2Var.l) != null && zd2Var.s) {
                    rect.set(no8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.Bd) - am.M(2.0f)));
                    ca7 messageObject = td2Var.getMessageObject();
                    if (this.Od == null) {
                        this.Od = new oo8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        vu1 vu1Var2 = this.m1;
                        oo8 oo8Var = this.Od;
                        if (indexOfChild >= 0) {
                            vu1Var2.addView(oo8Var, indexOfChild + 1, b1f.g());
                        } else {
                            vu1Var2.addView(oo8Var, b1f.g());
                        }
                    }
                    if (messageObject.P3()) {
                        if (td2Var.B2()) {
                            i = jwb.ec;
                        } else {
                            i = jwb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (td2Var.B2()) {
                            i = jwb.fe;
                        } else {
                            i = jwb.ee;
                        }
                        this.T0 = i;
                    }
                    this.Od.setColor(getThemedColor(i));
                    this.Od.setCellToWatch(td2Var);
                    ((on0) this.Od.b.b).a(false, false);
                    this.Od.setAnimatedVisibility(on0Var.e);
                    this.Od.b.setOnClickListener(new fb7(new po1(this, (byte) 11), (byte) 23));
                    oo8 oo8Var2 = this.Od;
                    oo8Var2.s = new po1(this, (byte) 12);
                    zz zzVar = oo8Var2.a;
                    zzVar.setOnKeyListener(new y6(this, (byte) 1));
                    zzVar.setOnEditorActionListener(new t6(this, (byte) 5));
                    this.a0.v7 = zzVar;
                    am.g3(new pk7(this, measuredHeight, zzVar, (byte) 12), 100L);
                    on0Var.a(true, true);
                }
            }
        }
    }

    public final void Mb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Mb(boolean, boolean, boolean):void");
    }

    public final void Mc() {
        boolean c8 = c8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!c8) {
            if (this.actionBar.C() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(jh6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        bt1 bt1Var = this.E0;
        if (size == 0) {
            bt1Var.setText(jh6.M0(2131745869, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        bt1Var.setText(jh6.a0(null, null, 2131745870, jh6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    @Override
    public final long N() {
        return this.d7;
    }

    public final boolean N4() {
        if (!b8() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                at1 at1Var = this.d1;
                if (at1Var == null || at1Var.getVisibility() != 0) {
                    if (!k8() || this.x4) {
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

    public final void N5(boolean z) {
        this.j9 = z;
        o8 o8Var = this.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.jd;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.jd.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.jd = ofFloat;
            ofFloat.addUpdateListener(new an1(this, (byte) 4));
            this.jd.setDuration(150L);
            this.jd.start();
        }
    }

    public final mm1 N6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof mm1) {
                    mm1 mm1Var = (mm1) childAt;
                    if (c.T(mm1Var.getMessageObject(), wallettransaction)) {
                        return mm1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((ca7) arrayList.get(i2), wallettransaction)) {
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

    public final void N7(int i) {
        ct3 ct3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ct3Var = this.H) != null) {
            if (h2e.a(i, 4)) {
                i45 e = this.glassEngine.e();
                float M = am.M(48.0f);
                float M2 = am.M(48.0f);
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
                ct3Var.h(e);
            }
            vu1 vu1Var = this.m1;
            ct3Var.e(vu1Var.g0, vu1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void N8(defpackage.ys1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.N8(ys1, boolean[]):void");
    }

    public final boolean N9() {
        ca7 ca7Var = this.Oc;
        if (ca7Var == null) {
            return false;
        }
        if (am.g(ca7Var.T0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Na(rg0 rg0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        ca7 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        sc9 d = sc9.d(reactionCount.reaction);
        if (rg0Var instanceof td2) {
            messageObject = ((td2) rg0Var).getPrimaryMessageObject();
        } else if (rg0Var instanceof mm1) {
            messageObject = ((mm1) rg0Var).getMessageObject();
        } else {
            return;
        }
        ca7 ca7Var = messageObject;
        xb(rg0Var, ca7Var, null, null, f, f2, d, false, false, false, false);
        if (ca7Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (ca7Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                ca7 ca7Var2 = (ca7) this.G6[0].get(ca7Var.f1());
                if (ca7Var2 != null && (message = ca7Var2.k) != null) {
                    message.reactions = ca7Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Vc(false);
            }
        }
        if (this.D0.O && !ca7Var.w2(this.F3)) {
            x97 v7 = v7(ca7Var);
            if (v7 != null) {
                ArrayList arrayList = v7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((ca7) arrayList.get(i)).f1());
                }
            } else {
                getMediaDataController().Q1(ca7Var.f1());
            }
            pi7 pi7Var = this.b4;
            if (pi7Var != null) {
                pi7Var.f();
            }
            Vc(true);
        }
    }

    public final void Nb(int i, int i2, String str) {
        this.e8 = i;
        this.g8 = true;
        this.h8 = 0L;
        this.i8 = str;
        this.l8 = i2;
        this.f8 = true;
    }

    public final void Nc() {
        Drawable r0;
        vu1 vu1Var = this.m1;
        if (vu1Var != null && this.Fa == null) {
            if (this.Ha.h == null || vu1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || am.R1()) {
                    if (U7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = jwb.r0();
                    }
                    vu1 vu1Var2 = this.m1;
                    if (!U7()) {
                        int i = jwb.a;
                    }
                    vu1Var2.P(r0);
                }
            }
        }
    }

    public final boolean O4() {
        if (this.h == null) {
            at1 at1Var = this.d1;
            if (at1Var == null || at1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long O5(ca7 ca7Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (ve2.c0(this.e) && !this.x4 && ca7Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = ca7Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return ca7.c2(this.currentAccount, ca7Var.k, ve2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void O6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        ce ceVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        wz wzVar = new wz(this, (byte) 22);
        li7 messagesController = getMessagesController();
        long j = this.l6;
        pn1 pn1Var = new pn1(this, (byte) 27);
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
                parentActivity = am.X(LaunchActivity.I1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.I1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                ceVar = null;
            } else {
                ceVar = new ce(3, null, parentActivity);
            }
            if (ceVar != null) {
                ceVar.r(200L);
            }
            messagesController.R0(new xx5(messagesController, ceVar, this, pn1Var, j, wzVar));
            return;
        }
        wzVar.run();
    }

    public final void O7() {
        if (!this.ga) {
            this.ga = true;
            vu1 vu1Var = this.m1;
            if (vu1Var != null) {
                vu1Var.invalidate();
            }
            fs1 fs1Var = this.A0;
            if (fs1Var != null) {
                fs1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(u7(n9c.c) + this.U.getInputBubbleHeight() + this.w.d() + am.M(16.0f));
        }
        I5();
    }

    public final void O8() {
        zl5.h.a();
        showDialog(new a35(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void O9() {
        if (am.g(this.Oc.W0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).i(jh6.M0(2131743766, null)).j();
        }
    }

    public final void Oa(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Oa(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Ob(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new ca7(this.currentAccount, tL_message, false, false);
    }

    public final void Oc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            vn6 vn6Var = this.w8;
            boolean z2 = false;
            if (vn6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < vn6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) vn6Var.n(i);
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

    public final boolean P4(ca7 ca7Var) {
        if (this.g4 != 8) {
            if (ca7Var != null) {
                if (ve2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, ca7.c2(this.currentAccount, ca7Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || ve2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!ve2.p0(this.e) || !ve2.A(this.currentAccount, this.e, 24) || ca7.v1(ca7Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean P6() {
        boolean z;
        x97 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof td2) && (currentMessagesGroup = ((td2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((ca7) j10.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        qu1 qu1Var = this.D0;
                        qu1Var.m(indexOf + qu1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!am.R1()) {
            return true;
        }
        if (am.Q1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new oe0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && !iq5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new oe0(z));
        return false;
    }

    public final void P7() {
        boolean z;
        Rect rect;
        if (this.m1 != null) {
            if (this.Pb <= 0 && this.Qb <= 0) {
                z = false;
            } else {
                z = true;
            }
            yy yyVar = this.w;
            float c = yyVar.c();
            ilc ilcVar = yyVar.b;
            int max = (int) Math.max(0.0f, (c * ilcVar.a) - am.M(29.0f));
            vu1 vu1Var = this.m1;
            yua yuaVar = vu1Var.M;
            Rect rect2 = this.Pd;
            if (yuaVar != null) {
                rect2.set(0, 0, vu1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                fs1 fs1Var = this.A0;
                if (fs1Var.e1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                fs1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(yyVar.w, yyVar.c() * ilcVar.a) - am.M(29.0f))));
                q02 q02Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                q02Var.setClipBounds(rect2);
            }
        }
    }

    public final void P8() {
        if (this.g4 == 0 && getMessagesController().n4.i3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void P9() {
        if (am.g(this.Oc.X0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).i(jh6.M0(2131743766, null)).j();
        }
    }

    public final void Pa(int i, String str, CharacterStyle characterStyle, td2 td2Var, boolean z) {
        boolean z2;
        bvb bvbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = am.K0(str, false);
            if ((this.h == null || getMessagesController().B2 == 1) && getMessagesController().n4.L3.f.contains(K0)) {
                ifa sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new ei2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (!z && !am.G3(str)) {
            if (i == 0) {
                v11.s(getParentActivity(), Uri.parse(str), true, true, aa(td2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                v11.s(parentActivity, parse, z4, true, aa(td2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                v11.s(parentActivity2, parse2, z4, true, aa(td2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                ck.o0(this, str, true, true, false, false, aa(td2Var, characterStyle), null, this.Ha);
            }
        } else {
            if ((characterStyle instanceof mgc) && (bvbVar = ((mgc) characterStyle).a) != null && (bvbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ck.o0(this, str, true, true, true, z2, aa(td2Var, characterStyle), null, this.Ha);
        }
    }

    public final void Pb(View view) {
        View view2 = this.b9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof mm1)) {
                ((mm1) view2).setInvalidateWithParent(null);
            }
            this.b9 = view;
            if (view instanceof mm1) {
                ((mm1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Pc(nr0 nr0Var) {
        String charSequence;
        if (li7.s1(this.currentAccount).l4.s()) {
            CharSequence text = nr0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            q0f.b(charSequence, new bf(this, nr0Var, text, (byte) 10), new bf1(nr0Var, (byte) 5), false);
            return;
        }
        nr0Var.setClickable(false);
    }

    public final void Q4(final boolean z, final boolean z2, final boolean z3) {
        TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews;
        if (!this.xb && Z7()) {
            this.xb = true;
            if (z2) {
                this.yb = true;
            }
            this.E0.setEnabled(false);
            Yb(true, true);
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
                    final hw1 hw1Var = hw1.this;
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
                        hw1Var.getMessagesController().Z3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    am.f3(new Runnable() {
                        @Override
                        public final void run() {
                            hw1.this.p8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void Q5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Q5():void");
    }

    public final void Q6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && s5()) {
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
                qu1 qu1Var = this.D0;
                if (qu1Var != null) {
                    qu1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, k7(), this.y5);
            ck.q0(p0, this.Ha, this);
            if (p0 != 0) {
                am.f3(new pn1(this, (byte) 14));
            }
        }
    }

    public final void Q7() {
        this.Ua = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void Q8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        li7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (ve2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = x16.p1;
            x16.z0(context, this, m41.b0(this), z);
        }
        Yb(false, true);
    }

    public final void Q9(final defpackage.jj5[] r20, final defpackage.uz5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Q9(jj5[], uz5):void");
    }

    public final void Qa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r14, org.telegram.tgnet.TLRPC.messages_Messages r15, final int r16, final defpackage.ca7 r17, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r18, final org.telegram.tgnet.TLRPC.Chat r19, final int r20, final defpackage.ca7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Qa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, ca7, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, ca7):void");
    }

    public final void Qb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        ca7 ca7Var = (ca7) j10.g(1, arrayList);
        this.m4 = ca7Var;
        this.F5 = ca7Var;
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
        ca7 ca7Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = ca7Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            ca7Var2.p = true;
        }
        kd();
        Cd(false);
        Rc(false);
    }

    public final void Qc() {
        if (this.g2 == null) {
            return;
        }
        float d = this.w.d();
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + am.M(9.0f)) - am.M(5.0f)) + d);
    }

    public final SpannableStringBuilder R4(boolean z) {
        int i;
        int i2;
        float f;
        if (!z) {
            i = 2131752496;
        } else if (this.e.in_news) {
            i = 2131752491;
        } else {
            i = 2131752493;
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
            wo2Var.c(am.M(f));
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) jh6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            wo2 wo2Var2 = new wo2(2131232463, 2);
            wo2Var2.c(am.M(18.0f));
            spannableStringBuilder.setSpan(wo2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void R5() {
        if (this.f2 == null && getParentActivity() != null) {
            g6();
            if (this.b1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.f2 = textView;
                textView.setGravity(17);
                this.f2.setTextSize(1, 14.0f);
                this.f2.setTypeface(am.o());
                TextView textView2 = this.f2;
                int i = jwb.Di;
                hxb.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new wo2(2131232503, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) jh6.M0(2131745166, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int r1 = jwb.r1(0.1f, getThemedColor(i));
                int M = am.M(3.0f);
                hxb.R(textView3, jwb.W(am.M(15.0f), r1, M, M, M, M), null, hxb.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new vm1(this, (byte) 15));
                n7f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, b1f.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final kbd R6(kbd kbdVar) {
        o51 o51Var;
        abd wadVar;
        if (kbdVar != null && (o51Var = this.Y1) != null && ((o51Var.isShowing() && !this.Y1.N) || this.Y1.D1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                wadVar = new zad(kbdVar);
            } else if (i >= 30) {
                wadVar = new yad(kbdVar);
            } else if (i >= 29) {
                wadVar = new xad(kbdVar);
            } else {
                wadVar = new wad(kbdVar);
            }
            wadVar.c(8, xv5.e);
            wadVar.j(8, false);
            return wadVar.b();
        }
        return kbdVar;
    }

    public final void R7() {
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

    public final void R8(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        tm0 tm0Var;
        t45 t45Var;
        jm0 k;
        d12 d12Var;
        String str;
        if (getParentActivity() != null && this.qa == 0.0f) {
            if (this.g4 == 3) {
                Bundle bundle = new Bundle();
                long f7 = f7();
                if (f7 >= 0) {
                    bundle.putLong("user_id", f7);
                } else {
                    bundle.putLong("chat_id", -f7);
                }
                presentFragment(new hw1(bundle));
                return;
            }
            boolean z4 = false;
            if (c8()) {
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
                Yb(true, true);
                byte[] bArr = this.k4;
                String str2 = this.l4;
                qm1 qm1Var = new qm1(this, (byte) 0);
                int i6 = kj9.r1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    kj9.y0(currentAccount, parentActivity, a, false, false, arrayList, m41.b0(this), getResourceProvider(), bArr, str2, qm1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                ru1 ru1Var = this.p9;
                if (this.E0.getTag() == null) {
                    z4 = true;
                }
                ru1Var.b(true, z4);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Jc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.x8;
                            this.x8 = null;
                            getMessagesController().u5(new rm1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
                        String M0 = jh6.M0(2131754050, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.U = M0;
                        alertDialog$Builder.j(jh6.M0(2131747489, null), new pm1(this, (byte) 2));
                        ceVar.S = jh6.M0(2131689472, null);
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        showDialog(ceVar);
                        return;
                    }
                }
                if (rjc.B(user)) {
                    Jc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.x8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().N4(this.x8, this.f);
                    } else {
                        getSendMessagesHelper().q0(gfa.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.x8 = null;
                    Rc(false);
                    return;
                }
                if (ve2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.xb) {
                            if (ve2.r0(chat) && (!Z7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Yb(true, true);
                                    li7.s1(this.currentAccount).j(this.e.id, djc.h(this.currentAccount).f(), 0, null, null, true, new wz(this, (byte) 5), new q11(this, context, (byte) 11), null, Z7());
                                    return;
                                }
                                po1 po1Var = this.d6;
                                if (po1Var != null) {
                                    am.r(po1Var);
                                    this.d6 = null;
                                }
                                boolean Z7 = Z7();
                                Yb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new tm1(this, Z7, (byte) 0), null, null, Z7);
                                ru7.e().k(ru7.N4, new Object[0]);
                                m7 m7Var = this.Z1;
                                if (m7Var != null && (d12Var = this.b1) != null && d12Var.e(m7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    li7.s1(this.currentAccount).Z3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(ru7.S0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (Z7() && this.zb && this.e.in_news) {
                                this.zb = false;
                                am.r(this.Db);
                                this.Cb = true;
                                Q4(false, false, false);
                                return;
                            } else if (Z7()) {
                                if (Z7() && !this.xb && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean p2 = getMessagesController().p2(this.l6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(this.l6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    d10 d10Var = this.vb;
                                    if (d10Var == null || !((zta) d10Var.d).e(d10Var)) {
                                        e41 e41Var = this.wb;
                                        if (e41Var != null) {
                                            if (e41Var.m) {
                                                e41Var.b();
                                            }
                                            this.wb = null;
                                        }
                                        d10 d10Var2 = this.vb;
                                        if (d10Var2 == null) {
                                            zta simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                v45 v45Var = this.K;
                                                if (v45Var != null) {
                                                    v45 v45Var2 = this.J;
                                                    if (v45Var2 == null) {
                                                        v45Var2 = v45Var;
                                                    }
                                                    t45 t45Var2 = new t45(v45Var2, v45Var);
                                                    tm0Var = new tm0(t45Var2, t45Var2, t45Var2);
                                                    tm0Var.k = true;
                                                    tm0Var.j = T6();
                                                    frc frcVar = this.l1;
                                                    hw1 hw1Var = this.Ga;
                                                    if (hw1Var == null) {
                                                        hw1Var = this;
                                                    }
                                                    vu1 vu1Var = hw1Var.m1;
                                                    tm0Var.h = frcVar;
                                                    tm0Var.i = vu1Var;
                                                    tm0Var.g = this.F;
                                                    t45Var = t45Var2;
                                                } else {
                                                    tm0Var = this.M;
                                                    t45Var = null;
                                                }
                                                tm0 tm0Var2 = tm0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = o2e.k(this.Ha);
                                                }
                                                d10Var2 = new d10(this.d1, new ft1(this), simpleMenuOverlay, tm0Var2, t45Var, k, this.x, this.Ha);
                                                this.vb = d10Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) d10Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (p2) {
                                                i3 = 2131232272;
                                                i4 = 2131752305;
                                            } else {
                                                i3 = 2131231515;
                                                i4 = 2131752383;
                                            }
                                            d10Var2.d(i3, jh6.M0(i4, null), false, new tm1(this, p2, (byte) 2));
                                        }
                                        if (z5) {
                                            d10Var2.d(2131232031, jh6.M0(2131752498, null), false, new pn1(this, (byte) 6));
                                            d10Var2.d(2131232205, jh6.M0(2131752277, null), true, new pn1(this, (byte) 7));
                                        } else {
                                            if (z3) {
                                                i = 2131232419;
                                                i2 = 2131743489;
                                            } else {
                                                i = 2131232061;
                                                i2 = 2131754157;
                                            }
                                            d10Var2.d(i, jh6.M0(i2, null), false, new tm1(this, z3, (byte) 3));
                                            d10Var2.d(2131232100, jh6.M0(2131752278, null), true, new pn1(this, (byte) 8));
                                        }
                                        at1 at1Var = (at1) d10Var2.b;
                                        zta ztaVar = (zta) d10Var2.d;
                                        if (!ztaVar.e(d10Var2) && at1Var.getContainer().isAttachedToWindow() && at1Var.getContainer().getWidth() != 0) {
                                            d10Var2.w = null;
                                            ztaVar.setOnClosed(new ct0(d10Var2, (byte) 28));
                                            ztaVar.f(d10Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Jc(true);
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
                ck.r(this, false, chat2, user3, z2, true, false, z, new pm1(this, (byte) 3));
            }
        }
    }

    public final void R9() {
        if (this.Oc == null) {
            return;
        }
        jj5[] jj5VarArr = {jj5.U0(getParentActivity(), this, this.resourceProvider, new y0(this, jj5VarArr, (byte) 18))};
    }

    public final void Ra(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Ra(java.util.ArrayList, boolean):void");
    }

    public final void Rb(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.sb && this.Ga == null && (this.fragmentView instanceof FrameLayout)) {
            v45 v45Var = this.K;
            if (v45Var != null) {
                v45 v45Var2 = this.J;
                if (v45Var2 == null) {
                    v45Var2 = v45Var;
                }
                t45 t45Var = new t45(v45Var2, v45Var);
                tm0 tm0Var = new tm0(t45Var, t45Var, t45Var);
                tm0Var.k = true;
                tm0Var.j = T6();
                tm0Var.h = this.l1;
                tm0Var.i = viewGroup;
                tm0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = tm0Var;
                aVar.Y0 = t45Var;
            }
            this.actionBar.setMenuRise(am.M(8.0f));
            this.j0.setSubMenuOverlayProvider(new um1(this, (byte) 0));
        }
    }

    public final void Rc(boolean r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Rc(boolean):void");
    }

    public final void S4(boolean z) {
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.s8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (rjc.z(user) || (this.h == null && ((userFull = this.t8) == null || userFull.ttl_period == 0)))))) {
            r7 r7Var = this.e0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            as1 as1Var = this.p1;
            if (as1Var != null) {
                as1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.e0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            as1 as1Var2 = this.p1;
            if (as1Var2 != null) {
                as1Var2.a.a(true, z);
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
        as1 as1Var3 = this.p1;
        if (as1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            as1Var3.setCommunityItemVisible(z2);
            final as1 as1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = as1Var4.F;
            ImageView imageView2 = as1Var4.E;
            if (imageView2 != null && imageView != null) {
                as1Var4.n0 = z3;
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
                                    as1 as1Var5 = as1Var4;
                                    if (!z5) {
                                        as1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        as1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    as1 as1Var6 = as1Var4;
                                    if (!z6) {
                                        as1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        as1Var6.getClass();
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
                                    as1 as1Var5 = as1Var4;
                                    if (!z5) {
                                        as1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        as1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    as1 as1Var6 = as1Var4;
                                    if (!z6) {
                                        as1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        as1Var6.getClass();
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
            if (!chatFull2.can_delete_channel && ve2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || ve2.t0(chat4)) {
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

    public final void S5() {
        if (this.b1 != null && this.k2 == null && getParentActivity() != null) {
            wp0 wp0Var = new wp0(getParentActivity(), this.Ha);
            this.k2 = wp0Var;
            this.b1.addView(wp0Var, b1f.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList S6() {
        qu1 qu1Var = this.D0;
        if (qu1Var != null) {
            return qu1Var.Q;
        }
        return null;
    }

    public final boolean S7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void S8(ArrayList arrayList, long j, a2a a2aVar, boolean z, int i) {
        if (z) {
            ifa.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            am.g3(new gp0(this, j, (byte) 3), 400L);
            a2aVar.dismiss();
        }
    }

    public final void S9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        bt8 bt8Var = new bt8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            bt8Var.u2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        lf0 lf0Var = new lf0(getParentActivity());
        nm nmVar = new nm(am.M(160.0f), 4, lf0Var, false);
        lf0Var.setImageDrawable(nmVar);
        lf0Var.addOnAttachStateChangeListener(new pq1(nmVar, (byte) 0));
        nmVar.j(j, false);
        bt8Var.v2 = true;
        bt8Var.s2 = lf0Var;
        showDialog(bt8Var);
    }

    public final void Sa(View view, float f, float f2, boolean z) {
        ca7 ca7Var;
        int i;
        int i2;
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            ca7Var = td2Var.getMessageObject();
            td2Var.g1 = f;
            td2Var.h1 = f2;
            t87 t87Var = td2Var.ib;
            float f3 = td2Var.h1;
            t87Var.h = td2Var.getTranslationX() + f;
            t87Var.i = f3;
            t87Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof mm1) {
            ca7Var = ((mm1) view).getMessageObject();
        } else {
            ca7Var = null;
        }
        int a7 = a7(ca7Var);
        if ((ca7Var == null || ((i2 = ca7Var.D) != 30 && i2 != 18 && i2 != 25)) && a7 >= 2 && a7 != 20 && a7 != 21) {
            if (ca7Var == null || ((i = ca7Var.D) != 27 && i != 30 && !ca7Var.X4() && !ca7Var.r4() && !ca7.d3(ca7Var.k))) {
                E4(ca7Var, z, true);
                Mc();
                Jd(false);
            }
        }
    }

    public final void Sb() {
        am.D3(5.0f, this.A0, null);
        gy0.APP_ERROR.a();
        ws1 ws1Var = this.a0;
        for (int i = 0; i < ws1Var.getChildCount(); i++) {
            am.D3(5.0f, ws1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            am.D3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Sc() {
        Rc(false);
    }

    public final void T4() {
        if (this.sb) {
            return;
        }
        if (c8()) {
            am.X2(getParentActivity(), this.classGuid);
        } else {
            am.Y2(getParentActivity(), this.classGuid);
        }
    }

    public final void T5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            o51 o51Var = new o51(this, getParentActivity(), this, this.Ha, (byte) 1);
            this.Y1 = o51Var;
            o51Var.a1 = a();
            o51 o51Var2 = this.Y1;
            o51Var2.o1 = true;
            o51Var2.d3 = new yt1(this);
        }
    }

    public final y35 T6() {
        hw1 hw1Var = this.Ga;
        if (hw1Var != null) {
            return hw1Var.T6();
        }
        return this.glassEngine;
    }

    public final void T8(xw0 xw0Var, String str) {
        if (li7.s1(this.currentAccount).R2(true)) {
            xw0Var.run();
            v11.o(getParentActivity(), str, false, null);
            return;
        }
        ck.l0(getParentActivity(), this.Ha, str, true, new fp1((byte) 0, xw0Var, this, str));
    }

    public final void T9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        o5b v = o5b.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void Ta(int i) {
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
                File r0 = am.r0(null, false);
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
                lf4.g(e, true);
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
                if (ve2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                hf8 hf8Var = new hf8(0, z, true, this);
                if (this.g4 == 9) {
                    hf8Var.J = (byte) 1;
                    hf8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !ve2.N(chat) && this.e.slowmode_enabled) {
                        hf8Var.J = (byte) 10;
                        hf8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        hf8Var.J = b;
                        hf8Var.K = z2;
                    }
                }
                hf8Var.Y = new ou9(this, (byte) 20);
                presentFragment(hf8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = am.t0(false);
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
                    lf4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Tb() {
        ca7 ca7Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (ca7Var == null && sparseArrayArr[i].size() != 0) {
                ca7Var = (ca7) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && ca7Var != null && ((ca7.R4(ca7Var.k) || ca7Var.h4()) && ca7Var.F0() != null)) {
            TLRPC.Document F0 = ca7Var.F0();
            gf4.H(this.currentAccount);
            File L = gf4.L(F0, null, false, true);
            TLRPC.Message message = ca7Var.k;
            if (message != null && message.attachPath != null && (L == null || !L.exists())) {
                L = new File(ca7Var.k.attachPath);
            }
            if (L != null && L.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!ca7.L4(ca7Var.k) && !ca7Var.h4()) {
                    intent.setType(ca7Var.u1());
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
                        lf4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(L));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, jh6.M0(2131745109, null)), 500);
            }
        }
        C7();
        jd(0, true);
        Jd(false);
        wd();
    }

    public final void Tc() {
        float f;
        int i;
        float f2;
        i31 i31Var;
        it1 it1Var;
        ws1 ws1Var;
        if (this.ga && this.A0 != null) {
            if (this.Sa <= 0 || this.hb != 0.0f) {
                float t7 = t7(am.M(7.0f));
                if (this.Kb) {
                    f = am.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(t7, f);
                ht1 ht1Var = this.D1;
                if (ht1Var != null) {
                    i = am.M(ht1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float V6 = (V6() * am.M(43.0f)) + max + i;
                float f3 = this.R9;
                this.S9 = V6;
                this.R9 = u7(n9c.a) + am.M(4.0f) + this.U9 + V6;
                if (this.actionBar.getVisibility() == 0 || this.Ga != null) {
                    this.R9 += this.actionBar.getMeasuredHeight();
                }
                this.T9 = 0;
                this.R9 = this.R9 + this.db + this.V9;
                if (this.hb != 0.0f && (ws1Var = this.a0) != null && ws1Var.getVisibility() == 0) {
                    float f4 = this.R9;
                    f2 = this.hb * (this.a0.getMeasuredHeight() - am.M(44.0f));
                    this.R9 = f4 - f2;
                } else {
                    f2 = 0.0f;
                }
                mm1 mm1Var = this.o3;
                if (mm1Var != null) {
                    mm1Var.setTranslationY(((this.A0.getTranslationY() + this.R9) + this.da) - am.M(30.0f));
                    float f5 = this.R9;
                    float f6 = this.da;
                    this.R9 = f5 + f6;
                    this.T9 = (int) (this.T9 + f6);
                }
                ns1 ns1Var = this.m3;
                if (ns1Var != null) {
                    ns1Var.setTranslationY((((this.A0.getTranslationY() - f2) + this.R9) + this.X9) - am.M(4.0f));
                }
                Wc();
                fs1 fs1Var = this.A0;
                if (fs1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = fs1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    A5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        Q7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.R9 - this.T9) - am.M(4.0f)));
                    if (this.aa != 0) {
                        if (SystemClock.elapsedRealtime() > this.ba) {
                            this.aa = 0;
                        } else if (this.R9 > f3) {
                            int childCount = this.A0.getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = this.A0.getChildAt(i2);
                                if (childAt instanceof td2) {
                                    td2 td2Var = (td2) childAt;
                                    if (td2Var.getMessageObject() != null && td2Var.getMessageObject().f1() == this.aa) {
                                        float f7 = this.R9;
                                        float min = Math.min(f7 - f3, (f7 - childAt.getY()) - td2Var.getVoiceHeaderTop());
                                        if (min > 0.0f) {
                                            this.A0.scrollBy(0, -((int) Math.ceil(min)));
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                    if (f3 != this.R9 && this.Hb == 0) {
                        int childCount2 = this.A0.getChildCount();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= childCount2) {
                                break;
                            }
                            View childAt2 = this.A0.getChildAt(i3);
                            this.A0.getClass();
                            if (RecyclerView.S(childAt2) == this.D0.b() - 1) {
                                float f8 = this.R9;
                                if (childAt2.getTop() > f8) {
                                    this.A0.scrollBy(0, (int) (childAt2.getTop() - f8));
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (!k8() && !this.R4 && this.Hb == 0 && this.c8 != null && this.A0 != null && ((it1Var = this.e2) == null || it1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f3 - this.R9));
                    }
                }
                this.ga = false;
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null) {
                    i31Var.updatePosition();
                }
                A5();
            }
        }
    }

    public final void U4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.U4():void");
    }

    public final void U5(ca7 ca7Var, x97 x97Var, boolean z) {
        pn1 pn1Var;
        if (ca7Var == null) {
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
        pn1 pn1Var2 = new pn1(this, (byte) 20);
        if (z) {
            pn1Var = new pn1(this, (byte) 21);
        } else {
            pn1Var = null;
        }
        pn1 pn1Var3 = pn1Var;
        ck.y(this, user, chat, encryptedChat, chatFull, j, ca7Var, this.o6, x97Var, c, i, null, pn1Var2, pn1Var3, this.Ha);
    }

    public final x97 U6(long j) {
        return (x97) this.P6.f(j);
    }

    public final boolean U7() {
        if (!uma.C0 && !this.Vb) {
            return false;
        }
        return true;
    }

    public final void U8(xw0 xw0Var, String str) {
        if (li7.s1(this.currentAccount).R2(false)) {
            xw0Var.run();
            getParentActivity();
            v11.p(str);
            return;
        }
        ck.l0(getParentActivity(), this.Ha, str, false, new fp1((byte) 1, xw0Var, this, str));
    }

    public final void U9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = jh6.M0(2131745949, null);
        if (ve2.p0(this.e)) {
            i = 2131745953;
        } else {
            i = 2131745954;
        }
        SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, i, fi3.s(j)));
        if (l.longValue() > 0) {
            str = jh6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        ck.f0(parentActivity, M0, V2, str, jh6.M0(2131751776, null), new gp1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Ua(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Ua(int):void");
    }

    public final void Ub(int i, ca7 ca7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
        String M0 = jh6.M0(2131745070, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                ceVar.U = jh6.M0(2131754054, null);
            } else {
                String k = gwb.k(new StringBuilder("+"), getUserConfig().f().phone, qe8.g());
                TLRPC.User user2 = this.f;
                ceVar.U = am.V2(jh6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, k, px2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            ceVar.U = jh6.M0(2131754055, null);
        }
        alertDialog$Builder.j(jh6.M0(2131745111, null), new vf(this, i, ca7Var, (byte) 3));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        showDialog(ceVar);
    }

    public final void Uc() {
        FrameLayout frameLayout;
        ws1 ws1Var;
        zx1 zx1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.W) != null) {
            int width = frameLayout.getWidth();
            int height = this.W.getHeight();
            Rect rect = this.Ld;
            if (width > 0 && height > 0 && (ws1Var = this.a0) != null && ws1Var.getVisibility() == 0 && this.a0.getAlpha() > 0.0f && (zx1Var = this.a0.p2) != null && zx1Var.getVisibility() == 0) {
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
                        int M = am.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof i02)) {
                            M = Math.max(M, ((i02) sendButtonInternal).l());
                        }
                        int d = j10.d(4.0f, (width - (width - this.a0.getRight())) - M, 0);
                        int d2 = j10.d(4.0f, i, 0);
                        int min = Math.min(height, am.M(4.0f) + this.a0.p2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Nd || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.W.setSystemGestureExclusionRects(this.Md);
                                this.Nd = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Nd) {
                rect.setEmpty();
                this.W.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Nd = false;
            }
        }
    }

    public final void V4(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Kd.b)[i];
            float f2 = (1.0f - this.Fd.e) * (1.0f - this.Dd.e) * f;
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

    public final void V5(boolean z) {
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
                this.m1.addView(this.f1, 3, b1f.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.f1.setTranslationX(o7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.D0.O) {
                TextView textView = new TextView(getParentActivity());
                this.q2 = textView;
                textView.setText(jh6.M0(2131747872, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                hxb.X(this.q2, jwb.Zc, getResourceProvider());
                this.q2.setBackground(new y1a(this.q2, this.m1, am.M(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(am.o());
                this.q2.setPadding(am.M(10.0f), am.M(2.0f), am.M(10.0f), am.M(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (b8()) {
                b99 b99Var = new b99(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = b99Var;
                int M = am.M(24.0f);
                b99 b99Var2 = this.j1;
                vu1 vu1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = jwb.a;
                b99Var.setBackground(new y1a(b99Var2, vu1Var, M, themedPaint));
                this.f1.addView(this.j1, b1f.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new ao0((byte) 24), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                ewb resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i4 = jwb.Zc;
                jwb.w0(i4, resourceProvider);
                jwb.v0(i4);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, b1f.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                hxb.X(textView2, i4, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(am.M(208.0f));
                textView2.setText(am.V2(jh6.M0(2131752677, null)));
                linearLayout.addView(textView2, b1f.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                hxb.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(am.M(208.0f));
                String str2 = tL_businessChatLink.link;
                a61[] a61VarArr = a61.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(jwb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(am.M(7.0f), 0, am.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, b1f.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new y1a(this.k1, this.m1, am.M(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, b1f.e(-2, -2, 17));
            } else if ((this.ea != null && this.f != null && !this.n) || (this.t8 != null && a() != getUserConfig().e() && ((this.t8.contact_require_premium && !getUserConfig().p()) || this.t8.send_paid_messages_stars > o5b.v(this.currentAccount, false).m().amount))) {
                this.h1 = new er1(this, getParentActivity(), this.currentAccount, this.ea, this.Ha);
                Yc();
                this.h1.setListener(new eq1(this, (byte) 3));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.g1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g1.setGravity(17);
                this.g1.addView(this.h1, b1f.e(-2, -2, 17));
                this.f1.addView(this.g1, b1f.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.t8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.h1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.h1.setSticker(this.t8.business_intro.sticker);
                }
                Xc();
            } else if (this.h == null) {
                if (this.x4 && this.g4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    vu1 vu1Var2 = this.m1;
                    fw1 fw1Var = this.Ha;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int M2 = am.M(18.0f);
                    if (fw1Var != null) {
                        paint = fw1Var.e("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = jwb.U0("paintChatActionBackground");
                    }
                    int i5 = jwb.a;
                    linearLayout3.setBackground(new y1a(linearLayout3, vu1Var2, M2, paint));
                    linearLayout3.setPadding(am.M(16.0f), am.M(12.0f), am.M(16.0f), am.M(12.0f));
                    linearLayout3.setOrientation(1);
                    lf0 lf0Var = new lf0(parentActivity2);
                    if (jwb.i1(fw1Var)) {
                        i = jwb.Ja;
                    } else {
                        i = jwb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    zr8.v(textView4, 1, 15.0f);
                    hxb.X(textView4, i, fw1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(am.M(210.0f));
                    textView4.setText(jh6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    hxb.X(textView5, i, fw1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(am.M(160.0f));
                    textView5.setText(jh6.M0(2131743595, null));
                    linearLayout3.addView(lf0Var, b1f.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, b1f.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, b1f.r(-2, -2, 1));
                    TLRPC.Document V = rx6.d0(djc.t0).V("🥳");
                    if (V != null) {
                        pob d = ur3.d(V.thumbs, jwb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        lf0Var.o(vs5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!k8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !ve2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    vu1 vu1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    ca2 ca2Var = new ca2(parentActivity3, vu1Var3, i2, this.Ha);
                    this.n1 = ca2Var;
                    this.f1.addView(ca2Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(am.V2(jh6.M0(2131749168, null)));
                    }
                } else {
                    if (k8() && this.g4 == 0) {
                        str = this.v4 ? jh6.M0(2131747888, null) : jh6.M0(2131747830, null);
                    } else if (this.g4 == 1) {
                        str = jh6.M0(2131747823, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && li7.K2(user3)) {
                                str = jh6.M0(2131749279, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = jh6.M0(2131747855, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new fr1(this, getParentActivity(), this.currentAccount, this.ea, this.Ha);
                        Yc();
                        this.h1.setListener(new eq1(this, (byte) 4));
                        TLRPC.UserFull userFull2 = this.t8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.h1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.h1.setSticker(this.t8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.g1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.g1.setGravity(17);
                        this.g1.addView(this.h1, b1f.e(-2, -2, 17));
                        this.f1.addView(this.g1, b1f.e(-1, -2, 17));
                        Xc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.q2 = textView6;
                    textView6.setText(str);
                    this.q2.setTextSize(1, 14.0f);
                    this.q2.setGravity(17);
                    hxb.X(this.q2, jwb.Zc, getResourceProvider());
                    this.q2.setBackground(new y1a(this.q2, this.m1, am.M(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(am.o());
                    this.q2.setPadding(am.M(9.0f), am.M(2.0f), am.M(9.0f), am.M(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new ca2(getParentActivity(), this.m1, 0, this.Ha);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                ca2 ca2Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    ca2Var2.setStatusText(jh6.a0(null, null, 2131751092, rjc.k(user4, true)));
                } else {
                    ca2Var2.setStatusText(jh6.a0(null, null, 2131751093, rjc.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float V6() {
        hw1 hw1Var = this.Ga;
        if (hw1Var != null) {
            this = hw1Var;
        }
        ts1 ts1Var = this.E1;
        if (ts1Var == null) {
            return 0.0f;
        }
        return ts1Var.b;
    }

    public final boolean V7() {
        if (!ve2.c0(this.e) || this.x4) {
            if (ve2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void V8(java.lang.String r9, defpackage.ca7 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.V8(java.lang.String, ca7, boolean):void");
    }

    public final void V9(long j, long j2) {
        o5b.v(this.currentAccount, false).z(j, j2, new oo1(this, j, j2, (byte) 0));
    }

    public final boolean Va(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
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
                if ((eVar instanceof hw1) && ((hw1) eVar).l6 == this.y8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = fi3.B(this.y8);
                long j = this.y8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = fi3.D(j);
                    long j2 = this.y8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                C4();
                presentFragment(new hw1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final boolean Vb() {
        if (V7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && V7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !ve2.i(this.currentAccount, this.e, f)) {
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

    public final void Vc(boolean z) {
        vn6 vn6Var;
        ArrayList arrayList;
        boolean z2;
        qu1 qu1Var;
        qu1 qu1Var2;
        x97 x97Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ca7 ca7Var;
        ArrayList arrayList2 = new ArrayList(rx6.d0(this.currentAccount).Z0);
        if (this.Ub == null) {
            this.Ub = new vn6();
        }
        vn6 vn6Var2 = this.Tb;
        if (vn6Var2 == null) {
            this.Tb = new vn6();
        } else {
            vn6Var2.b();
        }
        this.D0.Q.clear();
        this.Ub.b();
        vn6 vn6Var3 = null;
        vn6 vn6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            vn6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            ca7 ca7Var2 = (ca7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    ca7Var = (ca7) arrayList.get(i2);
                    if (ca7.B0(ca7Var.k) == ca7.B0(ca7Var2.k) && ca7Var.f1() == ca7Var2.f1()) {
                        break;
                    }
                    i2++;
                } else {
                    ca7Var = null;
                    break;
                }
            }
            if (ca7Var2.m1 == 0) {
                if (ca7Var == null) {
                    ca7Var2.K(true);
                } else {
                    ca7Var2.z0 = ca7Var.z0;
                    ca7Var2.y0 = ca7Var.y0;
                }
            }
            if (ca7Var != null) {
                ca7Var2.n2 = ca7Var.n2;
                if (this.D0.O && ca7Var2.m1 != 0) {
                    ca7Var.N(ca7Var2);
                } else {
                    ca7Var2.N(ca7Var);
                }
            } else if (ca7Var2.m1 == 0) {
                int i3 = Sd;
                Sd = i3 + 1;
                ca7Var2.m1 = i3;
            }
            ca7Var2.W2 = null;
            TLRPC.Message message2 = ca7Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            ca7Var2.P3();
            if (ca7Var2.A2()) {
                x97 x97Var2 = (x97) vn6Var.f(ca7Var2.e1());
                if (x97Var2 == null) {
                    x97Var2 = new x97();
                    x97Var2.n = this.tb;
                    long d1 = ca7Var2.d1();
                    x97Var2.a = d1;
                    vn6Var.k(d1, x97Var2);
                } else if (vn6Var3 == null || vn6Var3.h(ca7Var2.d1()) < 0) {
                    if (vn6Var4 == null) {
                        vn6Var4 = new vn6();
                    }
                    vn6Var4.k(ca7Var2.d1(), x97Var2);
                }
                ArrayList arrayList3 = x97Var2.d;
                if (vn6Var3 == null) {
                    vn6Var3 = new vn6();
                }
                vn6Var3.k(x97Var2.a, x97Var2);
                if (x97Var2.d(ca7Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((ca7) arrayList3.get(i4)).f1() != ca7Var2.f1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(ca7Var2);
                            break;
                        }
                    }
                }
            } else if (ca7Var2.e1() != 0) {
                ca7Var2.k.grouped_id = 0L;
                ca7Var2.e = 0L;
            }
            this.D0.Q.add(ca7Var2);
            this.Ub.k(ca7Var2.f1(), ca7Var2);
            i++;
        }
        if (vn6Var3 != null) {
            for (int i5 = 0; i5 < vn6Var3.m(); i5++) {
                x97 x97Var3 = (x97) vn6Var3.n(i5);
                Collections.sort(x97Var3.d, new va((byte) 20));
                x97Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ca7 ca7Var3 = (ca7) arrayList.get(i6);
                if (ca7Var3 != null && (message = ca7Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= ca7Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(ca7Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(ca7Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            ca7 ca7Var4 = (ca7) arrayList4.get(i8);
            if (!this.Ub.d(ca7Var4.f1())) {
                ca7Var4.W2 = null;
                TLRPC.Message message3 = ca7Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(ca7Var4);
                this.Ub.k(ca7Var4.f1(), ca7Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            qu1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            ca7 ca7Var5 = (ca7) qu1Var.Q.get(i9);
            if (ca7Var5.A2() && (x97Var = (x97) vn6Var.f(ca7Var5.d1())) != null) {
                ArrayList arrayList5 = x97Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    ca7 ca7Var6 = (ca7) arrayList5.get(size3);
                    if (ca7Var6 != ca7Var5 && !this.Ub.d(ca7Var6.f1())) {
                        this.D0.Q.add(i9, ca7Var6);
                        this.Ub.k(ca7Var6.f1(), ca7Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(qu1Var.Q, new va((byte) 21));
        ca7 ca7Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            qu1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            ca7 ca7Var8 = (ca7) qu1Var2.Q.get(i10);
            if (this.tb && ca7Var8 != null && i10 == 0) {
                Wa(i10, ca7Var8);
                i10++;
            }
            if (!this.tb && ca7Var7 != null && ca7Var8.X != ca7Var7.X) {
                Wa(i10, ca7Var7);
                i10++;
            }
            vn6 vn6Var5 = this.Tb;
            int i11 = ca7Var8.X;
            ArrayList arrayList6 = (ArrayList) vn6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = ah4.s(this.Tb, i11);
            }
            arrayList6.add(ca7Var8);
            if (this.tb && ca7Var7 != null && i11 != ca7Var7.X) {
                Wa(i10, ca7Var8);
                i10++;
            }
            if (!this.tb && i10 >= this.D0.Q.size() - 1) {
                Wa(this.D0.Q.size(), ca7Var8);
                i10++;
            }
            i10++;
            ca7Var7 = ca7Var8;
        }
        qu1Var2.P = rx6.d0(this.currentAccount).Z1();
        if (z) {
            this.D0.O();
            this.D0.J(true);
            if (this.D0.O ? getMediaDataController().M0 == 0 || !this.D0.Q.isEmpty() : !this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                z2 = false;
            }
            uc(z2);
            if (this.A0 != null) {
                V5(false);
                if (this.D0.O ? getMediaDataController().M0 != 0 || !this.D0.Q.isEmpty() : this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                    this.f1.setVisibility(8);
                    this.A0.setEmptyView(null);
                    return;
                }
                this.A0.setEmptyView(this.f1);
                fs1 fs1Var = this.A0;
                fs1Var.P0(fs1Var.D1());
            }
        }
    }

    public final boolean W4() {
        boolean z;
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            am.w1(getParentActivity().getCurrentFocus());
            da6.i1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int W6(ca7 ca7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        td2 td2Var = this.K9;
        if (td2Var == null) {
            td2 td2Var2 = new td2(getParentActivity(), this.currentAccount, true, this.fb, this.Ha);
            this.K9 = td2Var2;
            td2Var = td2Var2;
        }
        if (this.e == null && !rjc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        td2Var.h6 = z2;
        td2 td2Var3 = this.K9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        td2Var3.j6 = z3;
        if (i == 3 && this.sb) {
            z4 = true;
        } else {
            z4 = false;
        }
        td2Var3.k6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        td2Var3.l6 = z5;
        if (ve2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        td2Var3.m6 = z6;
        this.K9.Y6 = S7();
        this.K9.Z6 = f8();
        this.K9.a7 = e8();
        return this.K9.r0(ca7Var, (x97) this.P6.f(ca7Var.d1()), z);
    }

    public final boolean W7() {
        return rjc.w(this.f);
    }

    public final void W8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Ha);
    }

    public final void W9(ArrayList arrayList) {
        r9c r9cVar;
        if (arrayList != null && (r9cVar = this.g2) != null && r9cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                ca7 ca7Var = (ca7) arrayList.get(i);
                if (ca7Var != null && ca7Var.D == 36) {
                    TLRPC.MessageMedia o1 = ca7.o1(ca7Var.k);
                    ConcurrentHashMap concurrentHashMap = j9d.a;
                    if (o1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!ca7Var.U2) {
                            ca7Var.U2 = true;
                            ca7Var.n0(null);
                        }
                    }
                }
                if (ca7Var != null && ca7Var.Q2() && !ca7Var.P3() && ca7Var.d1() != 0 && !ca7Var.U2) {
                    ca7Var.U2 = true;
                    ca7Var.n0(null);
                }
            }
        }
    }

    public final void Wa(int i, ca7 ca7Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = jh6.u(ca7Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(ca7Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        ca7 ca7Var2 = new ca7(this.currentAccount, tL_message, false, false);
        ca7Var2.D = 10;
        ca7Var2.U = 1;
        ca7Var2.l0 = true;
        ca7Var2.m1 = s7(ca7Var.X);
        this.D0.Q.add(i, ca7Var2);
    }

    public final void Wb() {
        if (getParentActivity() == null) {
            return;
        }
        m41.b0(this).t(jh6.M0(2131743407, null), this.Ha).j();
    }

    public final void Wc() {
        int i;
        ms1 ms1Var = this.n3;
        if (ms1Var == null) {
            return;
        }
        ms1Var.setTranslationX(o7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.R9) + this.ca) - am.M(4.0f)) + am.M(28.0f));
        float i2 = Utilities.i(am.A1(this.ca, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        ms1 ms1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ms1Var2.setVisibility(i);
        float U1 = am.U1(0.5f, 1.0f, i2);
        this.n3.setScaleX(U1);
        this.n3.setScaleY(U1);
    }

    public final void X4() {
        td2 td2Var;
        fu1 fu1Var;
        int i;
        if (!this.Tc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof td2) {
                        td2Var = (td2) childAt;
                        if (td2Var.getMessageObject() != null && td2Var.getMessageObject().k != null && td2Var.getMessageObject().k.video_processing_pending) {
                            if (td2Var.getCurrentPosition() != null) {
                                if (td2Var.getMessageObject() != null && (td2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = td2Var.getCurrentPosition().l;
                                    if (td2Var.getMessageObject().P3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            td2Var.getLocationInWindow(iArr);
                            float timeY = td2Var.getTimeY() + iArr[1];
                            if (timeY >= am.M(240.0f) && timeY <= (am.q.y - am.M(25.0f)) - am.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    td2Var = null;
                    break;
                }
            }
            if (td2Var != null) {
                this.Tc = true;
                fu1 fu1Var2 = new fu1(this, getParentActivity());
                fu1Var2.q(true);
                fu1Var2.L = Layout.Alignment.ALIGN_CENTER;
                fu1Var2.d = 3500L;
                fu1Var2.U = true;
                fu1Var2.e = true;
                fu1Var2.h = am.M(150.0f);
                fu1Var2.r(8.0f);
                this.Q1 = fu1Var2;
                fu1Var2.u(jh6.M0(2131743172, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, b1f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                td2Var.getLocationInWindow(iArr);
                this.R1 = td2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-fu1Var.getTop()) - am.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (td2Var.P9 / 2.0f) + (-am.M(16.0f)) + iArr[0] + td2Var.R9);
                this.Q1.w();
                return;
            }
            am.r(new wz(this, (byte) 12));
            am.g3(new wz(this, (byte) 12), 2000L);
        }
    }

    public final void X5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = jh6.M0(2131745550, null);
        } else if (i == 9) {
            tL_message.message = jh6.M0(2131742370, null);
        } else {
            tL_message.message = jh6.M0(2131752646, null);
        }
        tL_message.id = 0;
        ca7 ca7Var = new ca7(this.currentAccount, tL_message, false, false);
        this.X3 = ca7Var;
        ca7Var.D = 10;
        ca7Var.U = 1;
    }

    public final boolean X7() {
        if (this.g4 == 1) {
            return true;
        }
        return false;
    }

    public final void X8(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", px2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void X9() {
        this.R4 = true;
        if (this.E6) {
            zk7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new v40(messagesStorage, c(), this.l6, new lo1(this, (byte) 1), (byte) 11));
            return;
        }
        zk7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().j1(this.l6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.x4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.s4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.D6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new jm(this, messagesStorage2, (byte) 16));
    }

    public final void Xa(Bundle bundle, ca7 ca7Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && ve2.V(chat) && !ve2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !ve2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                li7 messagesController = getMessagesController();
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
        TLRPC.Message message = ca7Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = fi3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void Xb(td2 td2Var) {
        if (getParentActivity() != null && td2Var != null && td2Var.O9 != null && td2Var.getPrimaryMessageObject() != null && td2Var.getPrimaryMessageObject().k != null && td2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().a4.getBoolean("bizbothint", false)) {
            getMessagesController().a4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Sb) {
                this.Sb = true;
                if (this.O1 != null) {
                    return;
                }
                xl5 xl5Var = new xl5(getParentActivity(), 3);
                xl5Var.q(true);
                xl5Var.L = Layout.Alignment.ALIGN_NORMAL;
                xl5Var.d = -1L;
                xl5Var.U = true;
                xl5Var.e = true;
                xl5Var.j(true);
                xl5Var.r(8.0f);
                this.O1 = xl5Var;
                xl5Var.u(am.V2(jh6.M0(2131748325, null)));
                this.O1.l(this.L);
                xl5 xl5Var2 = this.O1;
                xl5Var2.h = xl5.a(xl5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, b1f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new ek1(this, td2Var, (byte) 6));
            }
        }
    }

    public final void Xc() {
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
                gr1 gr1Var = new gr1(this, getResourceProvider(), getParentActivity());
                this.i1 = gr1Var;
                n7f.b(gr1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new vm1(this, (byte) 14));
            }
            gr1 gr1Var2 = this.i1;
            if (gr1Var2 != null) {
                if (!z) {
                    gr1Var2.setVisibility(8);
                    return;
                }
                gr1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.t8.business_intro.title)) {
                    i = 2131749231;
                } else {
                    i = 2131749232;
                }
                String a0 = jh6.a0(null, null, i, rjc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    f09 f09Var = new f09(a0.substring(indexOf2, indexOf));
                    if (f09Var.c != -1) {
                        f09Var.c = -1;
                        f09Var.invalidateSelf();
                    }
                    f09Var.a(503316480);
                    f09Var.setBounds(0, 0, f09Var.getIntrinsicWidth(), am.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(f09Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(xl5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, b1f.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    public final void Y4(boolean z) {
        if (this.f7 == 0) {
            if (z && !this.g7.isEmpty()) {
                this.f7 = System.currentTimeMillis();
            } else {
                this.f7 = 1L;
            }
            h8();
            fs1 fs1Var = this.A0;
            if (fs1Var != null) {
                fs1Var.invalidate();
            }
        }
    }

    public final void Y5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = jh6.M0(2131742371, null);
        tL_message.id = 0;
        ca7 ca7Var = new ca7(this.currentAccount, tL_message, false, false);
        this.Y3 = ca7Var;
        ca7Var.D = 10;
        ca7Var.U = 1;
    }

    public final tca Y6() {
        ?? obj = new Object();
        int i = this.g4;
        if (i == 9) {
            obj.b = this.Wa;
        }
        if (i == 5) {
            String str = this.f4;
            int e7 = e7();
            obj.c = str;
            obj.a = e7;
        }
        return new tca(obj);
    }

    public boolean Y7() {
        if (this.m1.getKeyboardHeight() > am.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void Y8(TLRPC.ReactionCount reactionCount) {
        N5(true);
        d4a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Ha);
    }

    public final void Y9(boolean z) {
        TLRPC.Chat chat;
        if (this.Ka == null && (chat = this.e) != null && ve2.k(chat) && this.a0 != null && !ve2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.l6, false);
            this.Ka = L1;
            if (L1 != null) {
                this.a0.H2(false, z);
            }
        }
    }

    public final boolean Ya(View view, RectF rectF) {
        if (rectF != null && this.A0 != null && view != null) {
            RectF rectF2 = this.Hc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void Yb(boolean z, boolean z2) {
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
        if (this.J0 != null && Z7()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && ve2.r0(chat)) {
                i3 = jwb.Hi;
            } else {
                i3 = jwb.Di;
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
                bt1 bt1Var = this.E0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bt1Var, property, 0.1f);
                bt1 bt1Var2 = this.E0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bt1Var2, property2, 0.1f);
                bt1 bt1Var3 = this.E0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(bt1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.J0, property, 1.0f), ObjectAnimator.ofFloat(this.J0, property2, 1.0f), ObjectAnimator.ofFloat(this.J0, property3, 1.0f));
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
        bt1 bt1Var4 = this.E0;
        if (!z && !this.F0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        bt1Var4.setVisibility(i2);
        hc6 hc6Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        hc6Var.setVisibility(i4);
        bt1 bt1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        bt1Var5.setScaleX(f3);
        hc6 hc6Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        hc6Var2.setScaleX(f4);
        bt1 bt1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        bt1Var6.setScaleY(f5);
        hc6 hc6Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        hc6Var3.setScaleY(f8);
        bt1 bt1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        bt1Var7.setAlpha(f6);
        hc6 hc6Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        hc6Var4.setAlpha(f7);
    }

    public final void Yc() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.h1 == null) {
            return;
        }
        String str = null;
        if (ve2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !ve2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = jh6.a0(null, null, 2131743921, fi3.s(-j2), jh6.E(j, ','));
                } else {
                    a0 = jh6.a0(null, null, 2131743904, fi3.s(-j2));
                }
                SpannableStringBuilder T2 = am.T2(t7b.V0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = jh6.M0(2131748199, null);
                }
                this.h1.b(true, true, T2, str, new View.OnClickListener(this) {
                    public final hw1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        hw1 hw1Var = this.b;
                        switch (b) {
                            case 0:
                                hw1Var.J9(j3);
                                return;
                            default:
                                hw1Var.K9(j3);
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
                    vb2 vb2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().N3()) {
                        i = 2131748308;
                    } else {
                        i = 2131748309;
                    }
                    vb2Var.b(z2, false, am.V2(jh6.a0(null, null, i, fi3.s(this.l6))), jh6.M0(2131748265, null), new f20((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    vb2 vb2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vb2Var2.b(z, false, am.T2(t7b.V0(jh6.a0(null, null, 2131748307, fi3.s(this.l6), jh6.E(this.t8.send_paid_messages_stars, ',')), 1.0f, null)), jh6.M0(2131748199, null), new View.OnClickListener(this) {
                        public final hw1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            hw1 hw1Var = this.b;
                            switch (b) {
                                case 0:
                                    hw1Var.J9(j32);
                                    return;
                                default:
                                    hw1Var.K9(j32);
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

    public final void Z4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        ca7 ca7Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        ca7 ca7Var2 = this.H5;
        if (ca7Var2 != null && (message = ca7Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && ca7Var2 != null) {
            int i = ca7Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            am.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (ga7.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    ws1 ws1Var = this.a0;
                    if (ws1Var != null) {
                        ws1Var.M3 = null;
                        ws1Var.N3 = true;
                    }
                    ga7 ga7Var = this.x5;
                    if (ga7Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = ws1Var.getFieldText();
                        ca7 ca7Var3 = this.F5;
                        if (ca7Var3 == this.m4) {
                            ca7Var = null;
                        } else {
                            ca7Var = ca7Var3;
                        }
                        ga7Var.e(i2, null, fieldText, ca7Var, this.D5, this.H5);
                    }
                    C6();
                    E6();
                }
            }
        }
    }

    public final boolean Z5(android.view.View r94, boolean r95, boolean r96, float r97, float r98, boolean r99, boolean r100, boolean r101) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Z5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean Z7() {
        if (ve2.V(this.e) && !k8() && this.g4 == 0 && getMessagesController().F3()) {
            return true;
        }
        return false;
    }

    public final void Z8(td2 td2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        uz5 L = uz5.L(this, td2Var);
        a2a a2aVar = new a2a(getParentActivity(), this.Ha);
        L.p = new mn1(a2aVar, (byte) 0);
        if (z && getMessagesController().n4.w0.f) {
            L.b(2131231281, jh6.M0(2131742567, null), new rm1(this, str, (byte) 9), false);
        }
        L.b(2131232113, jh6.M0(2131742722, null), new vn1(this, a2aVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232364, jh6.M0(2131742440, null), new rm1(this, str, (byte) 10), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new ek1(this, userArr, (byte) 9));
            } else {
                L.p(13, -1, jh6.M0(2131742768, null));
            }
        }
        a2aVar.e(L);
        a2aVar.f(td2Var, characterStyle, null, false);
        showDialog(a2aVar);
    }

    public final void Z9(ca7 ca7Var, boolean z, boolean z2) {
        if (ca7Var != null && ca7Var.r4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = ca7Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Za() {
        is1 is1Var;
        if (this.Hb != 0 && !this.Fb && (is1Var = this.C0) != null) {
            is1Var.G = true;
        }
        if (this.Kb) {
            this.Kb = false;
            O7();
        }
        this.Hb = 0;
        this.Ib = Integer.MIN_VALUE;
    }

    public final void Zb(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = jh6.M0(2131752688, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752689, null);
        alertDialog$Builder.j(jh6.M0(2131751365, null), new ne(runnable, (byte) 5));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, getResourceProvider());
        }
    }

    public final void Zc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.Zc(boolean):void");
    }

    public long a() {
        return this.l6;
    }

    public final void a5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.a5():void");
    }

    public final int a7(defpackage.ca7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.a7(ca7):int");
    }

    public final boolean a8() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        li7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.t8;
        messagesController.getClass();
        return li7.Q2(userFull);
    }

    public final void a9(Object[] objArr, adb adbVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                m41 m41Var = new m41(adbVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744420;
                } else {
                    i = 2131744421;
                }
                e41 q = m41Var.q(document, jh6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final mr1 aa(td2 td2Var, CharacterStyle characterStyle) {
        u11 u11Var = this.Cc;
        if (u11Var != null) {
            u11Var.a(true);
            this.Cc = null;
        }
        if (characterStyle != null && td2Var != null && td2Var.getMessageObject() != null) {
            mr1 mr1Var = new mr1(this, td2Var.getMessageObject().f1(), characterStyle, td2Var, (byte) 0);
            this.Cc = mr1Var;
            return mr1Var;
        }
        this.Cc = null;
        return null;
    }

    public final void ab() {
        int i;
        this.V4.clear();
        this.X4.clear();
        this.Z4 = 0;
        this.d5 = 0;
        this.e5 = 0;
        jd(0, true);
        rx6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.T0(0, i, a);
        this.f5 = true;
        kd();
    }

    public final void ac(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            gp9.p(textPaint, am.M(15.0f));
            SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, am.M(120.0f), TextUtils.TruncateAt.END)));
            if (i == 2131752427) {
                i2 = 2131623980;
            } else if (i == 2131752234) {
                i2 = 2131623984;
            } else if (i == 2131752382) {
                i2 = 2131624055;
            } else if (i == 2131752304) {
                i2 = 2131624061;
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                m41 b0 = m41.b0(this);
                b0.getClass();
                nl8 nl8Var = new nl8(b0.X(), b0.c, null, V2);
                nl8Var.c.f(i2, 24, 24, null);
                e41 b = b0.b(nl8Var, 1780);
                b.l = true;
                i31 i31Var = b.e;
                i31Var.pillStyle = true;
                i31Var.f();
                b.a = 1313167187;
                this.wb = b;
                b.j();
                return;
            }
            if (i == 2131752273) {
                i3 = 2131232469;
            } else if (i == 2131752490) {
                i3 = 2131232455;
            } else {
                i3 = 2131232458;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i3).mutate();
            m41 b02 = m41.b0(this);
            b02.getClass();
            e41 b2 = b02.b(new nl8(b02.X(), b02.c, mutate, V2), 1780);
            i31 i31Var2 = b2.e;
            b2.l = true;
            i31Var2.pillStyle = true;
            i31Var2.f();
            b2.a = 1313167187;
            if (i31Var2 instanceof nl8) {
                nl8 nl8Var2 = (nl8) i31Var2;
                nl8Var2.x = true;
                nl8Var2.a.setPadding(am.M(14.0f), 0, am.M(16.0f), 0);
                ((LinearLayout.LayoutParams) nl8Var2.b.getLayoutParams()).leftMargin = am.M(10.0f);
                nl8Var2.requestLayout();
            }
            this.wb = b2;
            b2.j();
        }
    }

    public final void ad() {
        ca7 ca7Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                fs1 fs1Var = this.A0;
                if (fs1Var != null) {
                    int childCount = fs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof td2) {
                            ca7Var = ((td2) childAt).getMessageObject();
                        } else {
                            ca7Var = null;
                        }
                        if (ca7Var != null && ca7Var.f1() < 0) {
                            long j = ca7Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.y();
                return;
            }
            ca7 ca7Var2 = SecretMediaViewer.d().g0;
            if (ca7Var2 != null && !ca7Var2.O3()) {
                MediaController.y();
                ca7Var2.f1();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.K5));
        hashSet.add(Integer.valueOf(jwb.A5));
        hashSet.add(Integer.valueOf(jwb.q5));
        hashSet.add(Integer.valueOf(jwb.i5));
        hashSet.add(Integer.valueOf(jwb.h5));
        hashSet.add(Integer.valueOf(jwb.X9));
        hashSet.add(Integer.valueOf(jwb.da));
        hashSet.add(Integer.valueOf(jwb.oa));
        hashSet.add(Integer.valueOf(jwb.ia));
        hashSet.add(Integer.valueOf(jwb.na));
        hashSet.add(Integer.valueOf(jwb.ma));
        hashSet.add(Integer.valueOf(jwb.la));
        hashSet.add(Integer.valueOf(jwb.ka));
        hashSet.add(Integer.valueOf(jwb.ja));
        hashSet.add(Integer.valueOf(jwb.cd));
        hashSet.add(Integer.valueOf(jwb.gg));
        hashSet.add(Integer.valueOf(jwb.ae));
        hashSet.add(Integer.valueOf(jwb.Zd));
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.yf));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.uf));
        hashSet.add(Integer.valueOf(jwb.wf));
        hashSet.add(Integer.valueOf(jwb.vf));
        hashSet.add(Integer.valueOf(jwb.Je));
        hashSet.add(Integer.valueOf(jwb.kg));
        hashSet.add(Integer.valueOf(jwb.Ml));
        hashSet.add(Integer.valueOf(jwb.nf));
        hashSet.add(Integer.valueOf(jwb.Ve));
        hashSet.add(Integer.valueOf(jwb.t7));
        hashSet.add(Integer.valueOf(jwb.w7));
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.vj));
        hashSet.add(Integer.valueOf(jwb.zf));
        hashSet.add(Integer.valueOf(jwb.Sf));
        hashSet.add(Integer.valueOf(jwb.ag));
        hashSet.add(Integer.valueOf(jwb.Se));
        hashSet.add(Integer.valueOf(jwb.Tf));
        hashSet.add(Integer.valueOf(jwb.Pe));
        hashSet.add(Integer.valueOf(jwb.Ne));
        hashSet.add(Integer.valueOf(jwb.Le));
        hashSet.add(Integer.valueOf(jwb.Ke));
        hashSet.add(Integer.valueOf(jwb.v9));
        hashSet.add(Integer.valueOf(jwb.u9));
        hashSet.add(Integer.valueOf(jwb.q9));
        hashSet.add(Integer.valueOf(jwb.p9));
        hashSet.add(Integer.valueOf(jwb.o9));
        hashSet.add(Integer.valueOf(jwb.k9));
        hashSet.add(Integer.valueOf(jwb.m9));
        hashSet.add(Integer.valueOf(jwb.i9));
        hashSet.add(Integer.valueOf(jwb.j9));
        hashSet.add(Integer.valueOf(jwb.a9));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.U8));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.Ib));
        hashSet.add(Integer.valueOf(jwb.od));
        hashSet.add(Integer.valueOf(jwb.Ob));
        hashSet.add(Integer.valueOf(jwb.Bd));
        hashSet.add(Integer.valueOf(jwb.ha));
        hashSet.add(Integer.valueOf(jwb.ga));
        hashSet.add(Integer.valueOf(jwb.fa));
        hashSet.add(Integer.valueOf(jwb.ea));
        hashSet.add(Integer.valueOf(jwb.Gc));
        hashSet.add(Integer.valueOf(jwb.hf));
        hashSet.add(Integer.valueOf(jwb.Ic));
        hashSet.add(Integer.valueOf(jwb.Hc));
        hashSet.add(Integer.valueOf(jwb.kf));
        hashSet.add(Integer.valueOf(jwb.jf));
        hashSet.add(Integer.valueOf(jwb.md));
        hashSet.add(Integer.valueOf(jwb.af));
        hashSet.add(Integer.valueOf(jwb.ld));
        hashSet.add(Integer.valueOf(jwb.Ze));
        hashSet.add(Integer.valueOf(jwb.Hb));
        hashSet.add(Integer.valueOf(jwb.Fc));
        hashSet.add(Integer.valueOf(jwb.Gb));
        hashSet.add(Integer.valueOf(jwb.Ec));
        hashSet.add(Integer.valueOf(jwb.Ld));
        hashSet.add(Integer.valueOf(jwb.Rb));
        hashSet.add(Integer.valueOf(jwb.Ce));
        hashSet.add(Integer.valueOf(jwb.Be));
        hashSet.add(Integer.valueOf(jwb.Cc));
        hashSet.add(Integer.valueOf(jwb.Ae));
        hashSet.add(Integer.valueOf(jwb.Bc));
        hashSet.add(Integer.valueOf(jwb.ze));
        hashSet.add(Integer.valueOf(jwb.Ac));
        hashSet.add(Integer.valueOf(jwb.ye));
        hashSet.add(Integer.valueOf(jwb.zc));
        hashSet.add(Integer.valueOf(jwb.xe));
        hashSet.add(Integer.valueOf(jwb.yc));
        hashSet.add(Integer.valueOf(jwb.we));
        hashSet.add(Integer.valueOf(jwb.xc));
        hashSet.add(Integer.valueOf(jwb.ve));
        hashSet.add(Integer.valueOf(jwb.wc));
        hashSet.add(Integer.valueOf(jwb.ue));
        hashSet.add(Integer.valueOf(jwb.vc));
        hashSet.add(Integer.valueOf(jwb.te));
        hashSet.add(Integer.valueOf(jwb.uc));
        hashSet.add(Integer.valueOf(jwb.se));
        hashSet.add(Integer.valueOf(jwb.tc));
        hashSet.add(Integer.valueOf(jwb.re));
        hashSet.add(Integer.valueOf(jwb.sc));
        hashSet.add(Integer.valueOf(jwb.qe));
        hashSet.add(Integer.valueOf(jwb.rc));
        hashSet.add(Integer.valueOf(jwb.pe));
        hashSet.add(Integer.valueOf(jwb.qc));
        hashSet.add(Integer.valueOf(jwb.me));
        hashSet.add(Integer.valueOf(jwb.oe));
        hashSet.add(Integer.valueOf(jwb.ne));
        hashSet.add(Integer.valueOf(jwb.le));
        hashSet.add(Integer.valueOf(jwb.mc));
        hashSet.add(Integer.valueOf(jwb.ke));
        hashSet.add(Integer.valueOf(jwb.lc));
        hashSet.add(Integer.valueOf(jwb.je));
        hashSet.add(Integer.valueOf(jwb.kc));
        hashSet.add(Integer.valueOf(jwb.ie));
        hashSet.add(Integer.valueOf(jwb.dc));
        hashSet.add(Integer.valueOf(jwb.cc));
        hashSet.add(Integer.valueOf(jwb.he));
        hashSet.add(Integer.valueOf(jwb.ge));
        hashSet.add(Integer.valueOf(jwb.ec));
        hashSet.add(Integer.valueOf(jwb.gc));
        hashSet.add(Integer.valueOf(jwb.fc));
        hashSet.add(Integer.valueOf(jwb.de));
        hashSet.add(Integer.valueOf(jwb.ce));
        hashSet.add(Integer.valueOf(jwb.fe));
        hashSet.add(Integer.valueOf(jwb.jc));
        hashSet.add(Integer.valueOf(jwb.ee));
        hashSet.add(Integer.valueOf(jwb.be));
        hashSet.add(Integer.valueOf(jwb.ic));
        hashSet.add(Integer.valueOf(jwb.hc));
        hashSet.add(Integer.valueOf(jwb.Yd));
        hashSet.add(Integer.valueOf(jwb.Xd));
        hashSet.add(Integer.valueOf(jwb.Yb));
        hashSet.add(Integer.valueOf(jwb.Ud));
        hashSet.add(Integer.valueOf(jwb.Xb));
        hashSet.add(Integer.valueOf(jwb.Td));
        hashSet.add(Integer.valueOf(jwb.Sd));
        hashSet.add(Integer.valueOf(jwb.Wb));
        hashSet.add(Integer.valueOf(jwb.Rd));
        hashSet.add(Integer.valueOf(jwb.Vb));
        hashSet.add(Integer.valueOf(jwb.Qd));
        hashSet.add(Integer.valueOf(jwb.Ub));
        hashSet.add(Integer.valueOf(jwb.Pd));
        hashSet.add(Integer.valueOf(jwb.Od));
        hashSet.add(Integer.valueOf(jwb.Md));
        hashSet.add(Integer.valueOf(jwb.Id));
        hashSet.add(Integer.valueOf(jwb.Qb));
        hashSet.add(Integer.valueOf(jwb.Hd));
        hashSet.add(Integer.valueOf(jwb.Qc));
        hashSet.add(Integer.valueOf(jwb.Gd));
        hashSet.add(Integer.valueOf(jwb.Pb));
        hashSet.add(Integer.valueOf(jwb.Fd));
        hashSet.add(Integer.valueOf(jwb.nd));
        hashSet.add(Integer.valueOf(jwb.Ed));
        hashSet.add(Integer.valueOf(jwb.Dd));
        hashSet.add(Integer.valueOf(jwb.Cd));
        hashSet.add(Integer.valueOf(jwb.Ad));
        hashSet.add(Integer.valueOf(jwb.zd));
        hashSet.add(Integer.valueOf(jwb.yd));
        hashSet.add(Integer.valueOf(jwb.xd));
        hashSet.add(Integer.valueOf(jwb.wd));
        hashSet.add(Integer.valueOf(jwb.qa));
        hashSet.add(Integer.valueOf(jwb.r7));
        hashSet.add(Integer.valueOf(jwb.zb));
        hashSet.add(Integer.valueOf(jwb.vd));
        hashSet.add(Integer.valueOf(jwb.ud));
        hashSet.add(Integer.valueOf(jwb.Mb));
        hashSet.add(Integer.valueOf(jwb.td));
        hashSet.add(Integer.valueOf(jwb.sd));
        hashSet.add(Integer.valueOf(jwb.rd));
        hashSet.add(Integer.valueOf(jwb.Lb));
        hashSet.add(Integer.valueOf(jwb.Kb));
        hashSet.add(Integer.valueOf(jwb.qd));
        hashSet.add(Integer.valueOf(jwb.pd));
        hashSet.add(Integer.valueOf(jwb.Jb));
        hashSet.add(Integer.valueOf(jwb.kd));
        hashSet.add(Integer.valueOf(jwb.jd));
        hashSet.add(Integer.valueOf(jwb.Fb));
        hashSet.add(Integer.valueOf(jwb.Eb));
        hashSet.add(Integer.valueOf(jwb.Db));
        hashSet.add(Integer.valueOf(jwb.Cb));
        hashSet.add(Integer.valueOf(jwb.Bb));
        hashSet.add(Integer.valueOf(jwb.Ab));
        hashSet.add(Integer.valueOf(jwb.Yc));
        hashSet.add(Integer.valueOf(jwb.Wc));
        hashSet.add(Integer.valueOf(jwb.Vc));
        hashSet.add(Integer.valueOf(jwb.dd));
        hashSet.add(Integer.valueOf(jwb.bd));
        hashSet.add(Integer.valueOf(jwb.ad));
        hashSet.add(Integer.valueOf(jwb.sb));
        hashSet.add(Integer.valueOf(jwb.rb));
        hashSet.add(Integer.valueOf(jwb.Uc));
        hashSet.add(Integer.valueOf(jwb.ra));
        hashSet.add(Integer.valueOf(jwb.o8));
        hashSet.add(Integer.valueOf(jwb.n8));
        hashSet.add(Integer.valueOf(jwb.m8));
        hashSet.add(Integer.valueOf(jwb.l8));
        hashSet.add(Integer.valueOf(jwb.k8));
        hashSet.add(Integer.valueOf(jwb.j8));
        hashSet.add(Integer.valueOf(jwb.i8));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.gd));
        hashSet.add(Integer.valueOf(jwb.fd));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.pa));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.B8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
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
        gfa d = gfa.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
        d.K = Y6();
        d.Q = j;
        d.R = k7();
        d.T = this.y5;
        getSendMessagesHelper().q0(d);
        if (this.g4 == 0) {
            ea(false);
        }
        if (i == 0 || i == 1) {
            F4();
        }
        if (this.I5) {
            this.i6 = true;
        }
    }

    public final void b5(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        te2 te2Var = this.p8;
        if (te2Var != null && (((str = this.z8) != null || this.A8) && this.f6)) {
            gtc.l(this.e, str, this.r8, Boolean.valueOf(!te2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z8 = null;
            this.A8 = false;
            return;
        }
        if (this.z8 != null && z && (chatFull = this.s8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            ku2.u(null, 2131748640, m41.b0(this), 2131624081, 36);
            this.z8 = null;
        }
        this.q8 = !this.f6;
    }

    public final ql8 b6(View view, uj1 uj1Var) {
        tm0 tm0Var;
        t45 t45Var;
        jm0 k;
        zta simpleMenuOverlay = getSimpleMenuOverlay();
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
            tm0Var = new tm0(t45Var2, t45Var2, t45Var2);
            tm0Var.k = true;
            tm0Var.j = T6();
            frc frcVar = this.l1;
            hw1 hw1Var = this.Ga;
            if (hw1Var == null) {
                hw1Var = this;
            }
            vu1 vu1Var = hw1Var.m1;
            tm0Var.h = frcVar;
            tm0Var.i = vu1Var;
            tm0Var.g = this.F;
            t45Var = t45Var2;
        } else {
            tm0Var = this.M;
            t45Var = null;
        }
        tm0 tm0Var2 = tm0Var;
        if (tm0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = o2e.k(this.Ha);
        }
        return new ql8(getParentActivity(), view, uj1Var, simpleMenuOverlay, tm0Var2, t45Var, k, this.x, this.Ha);
    }

    public final int b7() {
        iq5 iq5Var = this.parentLayout;
        int i = 0;
        if (iq5Var == null || iq5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof hw1) && ((hw1) eVar).l6 == this.l6) {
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

    public final boolean b8() {
        int i = this.g4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void b9(int i) {
        iq5 iq5Var = this.parentLayout;
        if (iq5Var == null) {
            return;
        }
        e backgroundFragment = iq5Var.getBackgroundFragment();
        if (backgroundFragment instanceof hw1) {
            hw1 hw1Var = (hw1) backgroundFragment;
            if (hw1Var.a() == this.l6) {
                finishFragment();
                hw1Var.k(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(ga(i, this.l6));
    }

    public final void ba(ca7 ca7Var) {
        if (ca7Var != null && ca7Var.r4() && !ca7Var.u0) {
            ca7Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = ca7Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void bb(ca7 ca7Var) {
        if (ca7Var == this.Oc) {
            this.Oc = null;
            Cd(true);
            return;
        }
        ii7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(ca7Var);
        }
    }

    public final void bc() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = ve2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (ve2.N(chat2)) {
                    qh5 qh5Var = new qh5(a());
                    qh5Var.m0 = this;
                    presentFragment(qh5Var);
                    return;
                }
                return;
            } else if (ve2.w(1, chat2)) {
                fj1 fj1Var = new fj1(a());
                fj1Var.m0 = this;
                presentFragment(fj1Var);
                return;
            } else {
                return;
            }
        }
        this.Ea = new mg2(this, this.Ha);
        this.A0.setOnInterceptTouchListener(new ao0((byte) 23));
        Kb(this.m1, false);
        showDialog(this.Ea, new sm1(this, (byte) 1));
    }

    public final void bd(ca7 ca7Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new pf7(this, ca7Var, z, (byte) 9));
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
        TLRPC.ChatFull N0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        if (this.N1 == null && ve2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            at1 at1Var = this.d1;
            if (at1Var == null || at1Var.getVisibility() != 0) {
                zl5 zl5Var = zl5.n;
                if (zl5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        zl5Var.b();
                        xl5 xl5Var = new xl5(getParentActivity(), 3);
                        this.N1 = xl5Var;
                        xl5Var.j(true);
                        this.N1.q(true);
                        xl5 xl5Var2 = this.N1;
                        xl5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        xl5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new an(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new dgc(am.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(am.J2(jh6.M0(2131749172, null), spannableStringBuilder, "%s"));
                        xl5 xl5Var3 = this.N1;
                        xl5Var3.h = xl5.a(xl5Var3.getText(), this.N1.getTextPaint());
                        xl5 xl5Var4 = this.N1;
                        xl5Var4.d = -1L;
                        xl5Var4.setPadding(am.M(6.0f), 0, am.M(6.0f), 0);
                        this.N1.l(this.L);
                        am.g3(new jq1(this, (byte) 5), 300L);
                    }
                }
            }
        }
    }

    public final void c6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            tt1 tt1Var = new tt1(this, getParentActivity());
            this.M2 = tt1Var;
            tt1Var.setTag(1);
            this.b1.addView(this.M2, b1f.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new vm1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(jwb.M0(false));
            yl8 yl8Var = new yl8(getParentActivity(), this.Ha);
            this.O2 = yl8Var;
            this.M2.addView(yl8Var, b1f.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(jwb.We));
            this.U2.setTypeface(am.o());
            this.M2.addView(this.U2, b1f.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                gw1 gw1Var = new gw1(this, getParentActivity());
                gw1[] gw1VarArr = this.R2;
                gw1VarArr[i] = gw1Var;
                gw1Var.setTextSize(14);
                hxb.W(gw1VarArr[i], jwb.We, getResourceProvider());
                gw1VarArr[i].setTypeface(am.o());
                this.M2.addView(gw1VarArr[i], b1f.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                ut1 ut1Var = new ut1((byte) 0, getParentActivity(), this);
                kua[] kuaVarArr = this.S2;
                kuaVarArr[i] = ut1Var;
                ut1Var.setTextSize(14);
                hxb.W(kuaVarArr[i], jwb.Xe, getResourceProvider());
                this.M2.addView(kuaVarArr[i], b1f.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                vv1 vv1Var = new vv1(this, getParentActivity());
                vv1[] vv1VarArr = this.T2;
                vv1VarArr[i] = vv1Var;
                this.M2.addView(vv1Var, b1f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                vt1 vt1Var = new vt1(getParentActivity());
                lf0[] lf0VarArr = this.Q2;
                lf0VarArr[i] = vt1Var;
                vt1Var.setBlurAllowed(true);
                lf0VarArr[i].setRoundRadius(am.M(2.0f));
                this.M2.addView(lf0VarArr[i], b1f.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    gw1VarArr[i].setVisibility(4);
                    vv1VarArr[i].setVisibility(4);
                    kuaVarArr[i].setVisibility(4);
                    lf0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232307);
            ImageView imageView2 = this.a3;
            int i2 = jwb.Ue;
            ewb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(jh6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = jwb.x7;
            hxb.R(imageView4, jwb.f0(getThemedColor(i3) & 436207615, 1, -1), null, hxb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, b1f.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new vm1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231992);
            hxb.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(jh6.M0(2131752000, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Ha);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(am.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(jwb.Ve));
            this.M2.addView(this.Z2, b1f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            hxb.R(this.Y2, jwb.f0(getThemedColor(i3) & 436207615, 1, am.M(14.0f)), null, hxb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, b1f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new vm1(this, (byte) 13));
            id(false);
        }
    }

    public final int c7() {
        return Math.max(this.d5, this.e5);
    }

    public final boolean c8() {
        return !TextUtils.isEmpty(this.j4);
    }

    public final void c9(int i) {
        if (this.fragmentView != null) {
            rg0 M6 = M6(i, false);
            if (M6 instanceof td2) {
                td2 td2Var = (td2) M6;
                tc9 tc9Var = td2Var.N;
                TLRPC.MessagePeerReaction L1 = td2Var.getMessageObject().L1();
                if (L1 != null && (tc9Var.H || L1.big)) {
                    oc9.d(this, null, M6, null, 0.0f, 0.0f, sc9.d(L1.reaction), this.currentAccount, !L1.big ? 1 : 0);
                    oc9.f();
                }
                tc9Var.H = false;
                ca7 ca7Var = td2Var.S5;
                if (ca7Var != null) {
                    ca7Var.j5();
                }
            } else if (M6 instanceof mm1) {
                mm1 mm1Var = (mm1) M6;
                tc9 tc9Var2 = mm1Var.E0;
                TLRPC.MessagePeerReaction L12 = mm1Var.getMessageObject().L1();
                if (L12 != null && (tc9Var2.H || L12.big)) {
                    oc9.d(this, null, M6, null, 0.0f, 0.0f, sc9.d(L12.reaction), this.currentAccount, !L12.big ? 1 : 0);
                    oc9.f();
                }
                tc9Var2.H = false;
                ca7 ca7Var2 = mm1Var.P0;
                if (ca7Var2 != null) {
                    ca7Var2.j5();
                }
            }
        }
    }

    public final boolean ca() {
        ca7 ca7Var;
        en enVar;
        ca7 ca7Var2;
        ImageReceiver photoImage;
        en m;
        boolean z;
        td2 td2Var;
        boolean z2;
        if (this.A0 != null && ((ca7Var = MediaController.y().v0) == null || ca7.L4(ca7Var.k))) {
            xl5 xl5Var = this.I2;
            ArrayList arrayList = null;
            if (xl5Var != null && xl5Var.W && (td2Var = this.jc) != null) {
                ImageReceiver photoImage2 = td2Var.getPhotoImage();
                enVar = photoImage2.m();
                if (enVar != null) {
                    ca7Var2 = td2Var.getMessageObject();
                    if (photoImage2.x() + td2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O8 = z2;
                } else {
                    ca7Var2 = null;
                }
            } else {
                enVar = null;
                ca7Var2 = null;
            }
            if (ca7Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof td2) {
                        td2 td2Var2 = (td2) childAt;
                        ca7 messageObject = td2Var2.getMessageObject();
                        boolean h4 = messageObject.h4();
                        if (!messageObject.g4() && !messageObject.S4() && ((ca7.L4(messageObject.k) || h4) && messageObject.r0 == null && (m = (photoImage = td2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (ca7Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.O8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    ca7Var2 = messageObject;
                                    enVar = m;
                                    break;
                                }
                                ca7Var2 = messageObject;
                                enVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (ca7Var2 != null && !MediaController.y().I(ca7Var2)) {
                H7(true);
                if (ca7Var2.h4()) {
                    boolean R = MediaController.y().R(ca7Var2);
                    MediaController y = MediaController.y();
                    if (R) {
                        arrayList = k6(ca7Var2, false);
                    }
                    y.r0(arrayList, false);
                    return R;
                }
                uma.C(true);
                ca7Var2.b0 = enVar.n();
                ca7Var2.d0 = enVar.o();
                enVar.stop();
                if (PhotoViewer.O0(ca7Var2)) {
                    PhotoViewer.m9.M();
                }
                return MediaController.y().R(ca7Var2);
            }
        }
        return false;
    }

    @Override
    public final boolean canBeginSlide() {
        s8c s8cVar;
        h99 h99Var;
        zx1 zx1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((s8cVar = this.n0) == null || (s8cVar.y <= 0.0f && !s8cVar.c0)) && !this.A9 && !this.Hd.f && this.M9)) {
            ws1 ws1Var = this.a0;
            if (!ws1Var.u3 && ((!ws1Var.d1 || (zx1Var = ws1Var.f1) == null || zx1Var.getVisibility() != 0) && ((!ws1Var.J0() || !ws1Var.m0.w) && !e.hasSheets(ws1Var.E3) && this.qa == 0.0f && ((h99Var = this.Aa) == null || !h99Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(ca7 ca7Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(ca7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            qu1 qu1Var = this.D0;
            if (qu1Var != null && !qu1Var.O) {
                qu1Var.r(qu1Var.K + indexOf);
            }
        }
    }

    public final void cc(boolean r31, defpackage.ca7 r32, defpackage.ca7 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.wv1 r38, boolean r39, long r40, defpackage.pc7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.cc(boolean, ca7, ca7, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, wv1, boolean, long, pc7, boolean):void");
    }

    public final void cd(ca7 ca7Var, boolean z) {
        ca7 ca7Var2;
        if (this.D0 != null && this.fragmentView != null) {
            x97 x97Var = (x97) this.P6.f(ca7Var.d1());
            if (x97Var != null) {
                ArrayList arrayList = x97Var.d;
                hs1 hs1Var = this.B0;
                if (hs1Var != null) {
                    hs1Var.U(x97Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ca7) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((ca7) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            ca7 ca7Var3 = (ca7) this.G6[0].get(ca7Var.f1());
            if (z) {
                ca7Var.M1 = true;
                ca7Var.H = true;
            }
            if (this.D0.O) {
                vn6 vn6Var = this.Ub;
                if (vn6Var != null) {
                    ca7Var2 = (ca7) vn6Var.f(ca7Var.f1());
                } else {
                    ca7Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(ca7Var2);
                if (ca7Var2 != null && z) {
                    ca7Var2.M1 = true;
                    ca7Var2.H = true;
                }
                if (indexOf >= 0) {
                    qu1 qu1Var = this.D0;
                    qu1Var.g(qu1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(ca7Var3);
            if (indexOf2 >= 0) {
                qu1 qu1Var2 = this.D0;
                qu1Var2.g(qu1Var2.K + indexOf2);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.createView(android.content.Context):android.view.View");
    }

    public final void d5() {
        ArrayList arrayList;
        int i;
        if (this.tb) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long e1 = ((ca7) arrayList.get(i3)).e1();
                if (j != e1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((ca7) arrayList.remove(i2));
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
                    arrayList3.add((ca7) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void d6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            zs1 zs1Var = new zs1(this, getParentActivity(), (byte) 1);
            this.g3 = zs1Var;
            zs1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Kd.s(4, false, false);
            this.g3.setClipToPadding(false);
            io ioVar = new io(getParentActivity(), true, true, true);
            this.j3 = ioVar;
            r63 r63Var = r63.h;
            ioVar.b(0.25f, 280L, r63Var);
            this.j3.setTextSize(am.M(15.0f));
            this.j3.setTypeface(am.o());
            hxb.U(this.j3, jwb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, b1f.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, b1f.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            io ioVar2 = new io(getParentActivity(), true, false, true);
            this.k3 = ioVar2;
            ioVar2.b(0.0f, 420L, r63Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(am.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(am.o());
            hxb.U(this.k3, jwb.o6, getResourceProvider());
            io ioVar3 = this.k3;
            if (this.Hd.f) {
                i = 2131745474;
            } else {
                i = 2131745473;
            }
            ioVar3.setText(jh6.M0(i, null));
            io ioVar4 = this.k3;
            ioVar4.n = false;
            ioVar4.setPadding(am.M(15.33f), 0, am.M(15.33f), 0);
            this.k3.setOnClickListener(new vm1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, b1f.e(-2, -1, 117));
            io ioVar5 = new io(getParentActivity(), true, true, true);
            this.l3 = ioVar5;
            ioVar5.setGravity(17);
            this.l3.setTypeface(am.o());
            hxb.U(this.l3, jwb.sf, getResourceProvider());
            this.l3.setTextSize(am.M(15.0f));
            io ioVar6 = this.l3;
            int i3 = jwb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = jwb.i6;
            hxb.R(ioVar6, jwb.g0(themedColor, jwb.v(themedColor2, getThemedColor(i4))), hxb.M(i3), hxb.p(i3, i4), getResourceProvider());
            io ioVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745539;
            } else {
                i2 = 2131745522;
            }
            ioVar7.setText(jh6.M0(i2, null));
            this.l3.setOnClickListener(new vm1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, b1f.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!ve2.T(chat) || this.e.megagroup) && this.g4 != 7 && !ve2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232427);
                hxb.s(this.i3, jwb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = jwb.z8;
                hxb.R(imageView2, jwb.f0(getThemedColor(i5), 1, -1), null, hxb.M(i5), getResourceProvider());
                this.g3.addView(this.i3, b1f.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new vm1(this, (byte) 4));
                this.i3.setContentDescription(jh6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232086);
                hxb.s(this.h3, jwb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = jwb.z8;
                hxb.R(imageView4, jwb.f0(getThemedColor(i6), 1, -1), null, hxb.M(i6), getResourceProvider());
                this.g3.addView(this.h3, b1f.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new vm1(this, (byte) 5));
                this.h3.setContentDescription(jh6.M0(2131748795, null));
            }
        }
    }

    public final defpackage.vk8 d7(defpackage.ca7 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.d7(ca7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):vk8");
    }

    public final boolean d8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !c8()) {
            return true;
        }
        return false;
    }

    public final void d9(long j, boolean z, boolean z2) {
        if (!am.F1(getParentActivity())) {
            return;
        }
        asb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void da(ca7 ca7Var) {
        e eVar;
        hw1 hw1Var;
        iq5 iq5Var = this.parentLayout;
        if (iq5Var == null) {
            return;
        }
        long j = ca7Var.k.action.channel_id;
        if (iq5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        iq5 iq5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof hw1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = iq5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) iq5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof hw1) {
                    ((ActionBarLayout) iq5Var2).b(indexOf, new hw1(xz6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) iq5Var2).b(indexOf, new ProfileActivity(xz6.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof cb2) {
                    ((ActionBarLayout) iq5Var2).b(indexOf, new cb2(xz6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof zh2) {
                    if (((zh2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) iq5Var2).b(indexOf, new zh2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            hw1Var = this;
        } else {
            hw1Var = this;
            am.f3(new bf7(hw1Var, eVar, ca7Var, iq5Var2, (byte) 27));
        }
        am.g3(new gp0(hw1Var, j, (byte) 1), 1000L);
    }

    public final void db(ca7 ca7Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(ca7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            qu1 qu1Var = this.D0;
            if (qu1Var != null && !qu1Var.O) {
                qu1Var.K(qu1Var.K + indexOf, true);
            }
        }
    }

    public final void dc(boolean z, ca7 ca7Var, ArrayList arrayList, TLRPC.WebPage webPage, boolean z2, int i, wv1 wv1Var, boolean z3, long j, boolean z4) {
        cc(z, ca7Var, null, arrayList, webPage, z2, i, wv1Var, z3, j, null, z4);
    }

    public final void dd() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        fs1 fs1Var = this.A0;
        os1 os1Var = this.X1;
        if ((os1Var != null && os1Var.K) || ((o8Var = this.i9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        fs1Var.setImportantForAccessibility(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        ca7 ca7Var;
        TLRPC.MessageReplies messageReplies;
        ca7 ca7Var2;
        iq5 iq5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        as1 as1Var;
        ws1 ws1Var;
        TLRPC.Chat chat;
        hw3 editField;
        boolean z2;
        boolean z3;
        adb adbVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        ws1 ws1Var2;
        hw1 hw1Var = this;
        if (i == ru7.C) {
            hw1Var.v6(objArr);
            return;
        }
        if (i == ru7.o4) {
            fs1 fs1Var = hw1Var.A0;
            if (fs1Var != null) {
                fs1Var.m1();
            }
            d97 d97Var = hw1Var.pa;
            if (d97Var != null) {
                d97Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == ru7.H) {
                if (((Integer) objArr[0]).intValue() == hw1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        hw1Var.finishFragment();
                        i5.b(hw1Var.currentAccount);
                    }
                }
            } else if (i == ru7.v3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                o51 o51Var = hw1Var.Y1;
                if (o51Var != null && o51Var.isShowing()) {
                    hw1Var.Y1.W(true);
                }
                if (z2 && (ws1Var2 = hw1Var.a0) != null && ws1Var2.T0()) {
                    hw1Var.a0.M0(true);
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
                        Dialog dialog = hw1Var.visibleDialog;
                        if ((dialog instanceof adb) && (tL_messages_stickerSet = (adbVar = (adb) dialog).I1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            adbVar.I1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (adbVar.j1 != null) {
                                adbVar.Q0();
                                adbVar.O0();
                                adbVar.j1.f();
                            }
                            adbVar.N0();
                            rx6.d0(adbVar.a).s1(adbVar.I1);
                            adbVar.y0();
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
                                    m41 m41Var = new m41(adbVar.c, hw1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744420;
                                    } else {
                                        i3 = 2131744421;
                                    }
                                    e41 q = m41Var.q(document, jh6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final adb adbVar2 = new adb(hw1Var.getParentActivity(), hw1Var, tL_inputStickerSetID, null, hw1Var.a0, hw1Var.Ha);
                            final boolean z6 = z3;
                            hw1Var = this;
                            adbVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    hw1.this.a9(objArr, adbVar2, z6, stickerSet2);
                                }
                            });
                            hw1Var.showDialog(adbVar2);
                        }
                    }
                }
            } else if (i == ru7.n4) {
                fs1 fs1Var2 = hw1Var.A0;
                if (fs1Var2 != null) {
                    fs1Var2.m1();
                }
                TextView textView = hw1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    kua kuaVar = hw1Var.S2[i5];
                    if (kuaVar != null) {
                        kuaVar.invalidate();
                    }
                }
                os1 os1Var = hw1Var.X1;
                if (os1Var != null) {
                    os1Var.getListView().m1();
                }
                bv bvVar = hw1Var.a4;
                if (bvVar != null) {
                    bvVar.m1();
                }
                UndoView undoView = hw1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                ws1 ws1Var3 = hw1Var.a0;
                if (ws1Var3 != null && (editField = ws1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                vv1[] vv1VarArr = hw1Var.T2;
                vv1 vv1Var = vv1VarArr[0];
                if (vv1Var != null) {
                    vv1Var.invalidate();
                }
                vv1 vv1Var2 = vv1VarArr[1];
                if (vv1Var2 != null) {
                    vv1Var2.invalidate();
                }
            } else if (i == ru7.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == ru7.i1) {
                Long l = (Long) objArr[0];
                if (hw1Var.s8 != null && (chat = hw1Var.e) != null && chat.id == l.longValue()) {
                    hw1Var.s8.online_count = ((Integer) objArr[1]).intValue();
                    as1 as1Var2 = hw1Var.p1;
                    if (as1Var2 != null) {
                        as1Var2.m();
                        hw1Var.p1.n(false);
                    }
                }
            } else if (i == ru7.F) {
                if (((Long) objArr[0]).longValue() == hw1Var.l6 && (ws1Var = hw1Var.a0) != null) {
                    ws1Var.H2(false, true);
                }
            } else if (i == ru7.l3) {
                ws1 ws1Var4 = hw1Var.a0;
                if (ws1Var4 != null) {
                    ws1Var4.I2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = li7.w5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (hw1Var.e != null) {
                        TLRPC.Chat M0 = hw1Var.getMessagesController().M0(Long.valueOf(hw1Var.e.id));
                        if (M0 != null) {
                            hw1Var.e = M0;
                        }
                    } else if (hw1Var.f != null && (X1 = hw1Var.getMessagesController().X1(Long.valueOf(hw1Var.f.id))) != null) {
                        hw1Var.f = X1;
                    }
                    hw1Var.zd(true);
                }
                if (!hw1Var.k8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (hw1Var.e != null && (as1Var = hw1Var.p1) != null) {
                        as1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    hw1Var.s();
                    hw1Var.Jd(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && hw1Var.e != null) {
                    hw1Var.a8();
                    TLRPC.Chat M02 = hw1Var.getMessagesController().M0(Long.valueOf(hw1Var.e.id));
                    if (M02 != null) {
                        hw1Var.e = M02;
                        hw1Var.a8();
                        z = !hw1Var.k8();
                        hw1Var.Rc(false);
                        ws1 ws1Var5 = hw1Var.a0;
                        if (ws1Var5 != null) {
                            ws1Var5.L1(hw1Var.currentAccount, hw1Var.l6);
                        }
                        m54 m54Var = hw1Var.T3;
                        if (m54Var != null) {
                            m54Var.i();
                        }
                    }
                }
                TLRPC.User user = hw1Var.f;
                if (user != null && rjc.w(user) && (X12 = hw1Var.getMessagesController().X1(Long.valueOf(hw1Var.f.id))) != null) {
                    hw1Var.f = X12;
                }
                if (hw1Var.g2 != null) {
                    boolean J4 = hw1Var.J4();
                    r9c r9cVar = hw1Var.g2;
                    if (r9cVar.c != J4) {
                        r9cVar.setTabsEnabled(J4);
                        if (hw1Var.n0 != null && !hw1Var.l8()) {
                            hw1Var.n0.d();
                        }
                        hw1Var.Gd();
                    }
                }
                as1 as1Var3 = hw1Var.p1;
                if (as1Var3 != null && z) {
                    as1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    hw1Var.Cd(true);
                }
                t7 t7Var = hw1Var.j0;
                if (t7Var != null) {
                    if (ve2.T(hw1Var.e) && !ve2.p0(hw1Var.e)) {
                        long j2 = hw1Var.e.linked_monoforum_id;
                        if (j2 != 0 && ve2.z(hw1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.Q(70, z4);
                }
            } else if (i == 1) {
                lf4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!hw1Var.sb) {
                    if (longValue == hw1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = hw1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !hw1Var.isPaused && LaunchActivity.S() == hw1Var && hw1Var.x5 == null && !arrayList.isEmpty() && ((ca7) arrayList.get(0)).f1() < 0) {
                                int f1 = ((ca7) arrayList.get(0)).f1();
                                if (((ca7) arrayList.get(0)).k != null && ((ca7) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                hw1Var.Aa(f1, z5);
                            }
                            lf4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !hw1Var.zd && hw1Var.f != null && hw1Var.a() != hw1Var.getUserConfig().e() && (Y1 = hw1Var.getMessagesController().Y1(hw1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    ca7 ca7Var3 = (ca7) arrayList.get(i4);
                                    if (ca7Var3.f1() > 0 && !ca7Var3.O3() && !ca7Var3.r4()) {
                                        hw1Var.zd = true;
                                        hw1Var.getMessagesController().f3(hw1Var.f, hw1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            hw1Var.Ra(arrayList, true);
                        }
                    } else if (ve2.T(hw1Var.e) && !hw1Var.e.megagroup && (chatFull = hw1Var.s8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            ca7 ca7Var4 = (ca7) arrayList.get(i9);
                            if (ca7Var4.e4()) {
                                hw1Var.N6.put(ca7Var4.f1(), ca7Var4);
                            }
                        }
                        hw1Var.J5();
                    }
                    lf4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == ru7.E) {
                hw1Var.Y9(true);
            } else if (i == ru7.D) {
                hw1Var.A4();
            } else if (i == ru7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == hw1Var.l6) {
                        hw1Var.finishFragment();
                    }
                } else if (am.R1() && (iq5Var = hw1Var.parentLayout) != null && iq5Var.getFragmentStack().size() > 1) {
                    hw1Var.finishFragment();
                } else {
                    hw1Var.removeSelfFromStack(true);
                }
            } else if (i == ru7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == hw1Var.a() && (booleanValue2 || hw1Var.parentLayout.getLastFragment() != hw1Var)) {
                    if (hw1Var.parentLayout.getLastFragment() == hw1Var) {
                        hw1Var.finishFragment();
                    } else {
                        hw1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = ru7.A;
                SparseArray[] sparseArrayArr = hw1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = hw1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (ca7Var2 = (ca7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && ca7Var2.y2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (hw1Var.I5) {
                            dn1 dn1Var = hw1Var.D4;
                            if (dn1Var != null) {
                                am.r(dn1Var);
                                hw1Var.D4 = null;
                            }
                            ca7Var2.k.replies.read_max_id = intValue3;
                        } else {
                            dn1 dn1Var2 = new dn1(hw1Var, ca7Var2, intValue3);
                            hw1Var.D4 = dn1Var2;
                            am.g3(dn1Var2, 500L);
                        }
                    }
                } else if (i == ru7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = hw1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (ca7Var = (ca7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = ca7Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = hw1Var.getMessagesController().y1(ve2.M(hw1Var.e, hw1Var.getMessagesController().N0(hw1Var.e.id), false));
                            int size3 = ca7Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (ca7.C1(ca7Var.k.replies.recent_repliers.get(i11)) == ca7.C1(y1)) {
                                    ca7Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            ca7Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = ca7Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = ru7.z;
                    int i13 = ru7.y;
                    if ((i == i13 || i == i12) && hw1Var.l6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = hw1Var.s4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = hw1Var.A4;
                            ArrayList arrayList2 = hw1Var.M6;
                            if (intValue4 > i14) {
                                hw1Var.A4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    ca7 ca7Var5 = (ca7) arrayList2.get(i15);
                                    int f12 = ca7Var5.f1();
                                    if (!ca7Var5.O3() && f12 > 0 && f12 <= hw1Var.A4) {
                                        if (!ca7Var5.F4()) {
                                            break;
                                        }
                                        ca7Var5.K5();
                                        qu1 qu1Var = hw1Var.D0;
                                        if (qu1Var != null) {
                                            qu1Var.H(ca7Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > hw1Var.B4) {
                                hw1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    ca7 ca7Var6 = (ca7) arrayList2.get(i16);
                                    int f13 = ca7Var6.f1();
                                    if (ca7Var6.O3() && f13 > 0 && f13 <= hw1Var.B4) {
                                        if (!ca7Var6.F4()) {
                                            break;
                                        }
                                        ca7Var6.K5();
                                        qu1 qu1Var2 = hw1Var.D0;
                                        if (qu1Var2 != null) {
                                            qu1Var2.M(ca7Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        hw1Var.q6(i, objArr);
        hw1Var.r6(i, objArr);
        hw1Var.s6(i, objArr);
        hw1Var.t6(i, objArr);
        hw1Var.u6(i, objArr);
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
        if (dialog != this.Y1 && dialog != this.Ea && !(dialog instanceof fy0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e5(boolean z) {
        pi7 pi7Var;
        if (this.d4 == 2 && (pi7Var = this.b4) != null) {
            String str = this.J3;
            qa7 qa7Var = pi7Var.F;
            if (!TextUtils.equals(pi7Var.y, str)) {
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
                am.r(qa7Var);
                aeb aebVar = pi7Var.E;
                if (aebVar != null && aebVar.I != 0) {
                    ConnectionsManager.getInstance(aebVar.c).cancelRequest(aebVar.I, true);
                    aebVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    pi7Var.y = str;
                    pi7Var.E = new aeb(pi7Var.r, str2, trim);
                    if (z) {
                        qa7Var.run();
                    } else {
                        am.g3(qa7Var, 1000L);
                    }
                }
                aeb aebVar2 = pi7Var.E;
                if (aebVar2 != null && aebVar2.J > 0) {
                    pi7Var.f();
                }
            }
        }
    }

    public final void e6() {
        if (this.s2 == null && this.I1 == null) {
            ao4 ao4Var = new ao4(getParentActivity(), this.Ha);
            this.r2 = ao4Var;
            ao4Var.setViewType(7);
            gbb gbbVar = new gbb(getParentActivity(), this.r2, 1, null);
            this.s2 = gbbVar;
            gbbVar.setClickable(true);
            this.s2.d.setText(jh6.M0(2131747829, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            ik5 ik5Var = new ik5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = ik5Var;
            ik5Var.setOnHashtagClickListener(new qm1(this, (byte) 1));
            this.I1.setOnScrollListener(new y(this, (byte) 15));
            this.I1.setVisibility(8);
            this.Z3.addView(this.I1, -1, -1);
            E5();
            C5();
        }
    }

    public final int e7() {
        if (this.g4 == 5) {
            return (int) this.s4;
        }
        return 0;
    }

    public final boolean e8() {
        r9c r9cVar = this.g2;
        if (r9cVar != null && r9cVar.U && r9cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void e9() {
        V5(false);
        boolean z = this.fragmentBeginToShow;
        fs1 fs1Var = this.A0;
        if (!z) {
            fs1Var.X1 = false;
            fs1Var.Y1 = false;
            fs1Var.setEmptyView(this.f1);
            fs1 fs1Var2 = this.A0;
            fs1Var2.X1 = true;
            fs1Var2.Y1 = true;
            return;
        }
        fs1Var.setEmptyView(this.f1);
    }

    public final void ea(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Za.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((ca7) arrayList.get(i)).r4()) {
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

    public final void eb() {
        if (this.i8 == null && this.j8 == null && this.k8 == null) {
            wz wzVar = this.n8;
            if (wzVar != null) {
                am.r(wzVar);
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

    public final void ec(ArrayList arrayList) {
        dc(true, null, arrayList, null, true, 0, null, false, 0L, true);
    }

    public final void ed(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((ca7) arrayList.get(i), false, z);
        }
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.extendActionMode(android.view.Menu):boolean");
    }

    @Override
    public final TLRPC.Chat f() {
        return this.e;
    }

    public final void f5() {
        this.U.d();
        hd();
        Qc();
        z5();
        w5();
        B5();
        A5();
        E5();
        P7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Rb != z) {
            this.Rb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView f6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        am.r(this.Q8);
        if (this.K8 == null) {
            zs1 zs1Var = new zs1(this, getParentActivity(), (byte) 2);
            this.K8 = zs1Var;
            zs1Var.setOutlineProvider(new lm0(this, (byte) 3));
            this.K8.setClipToOutline(true);
            this.K8.setWillNotDraw(false);
            fy fyVar = new fy(getParentActivity());
            this.M8 = fyVar;
            fyVar.setBackgroundColor(0);
            if (z) {
                this.K8.addView(this.M8, b1f.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.N8 = textureView;
            textureView.setOpaque(false);
            this.M8.addView(this.N8, b1f.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.K8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.K8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.K8, 1, new FrameLayout.LayoutParams(am.e3(f8(), U7()), am.e3(f8(), U7())));
        }
        this.K8.setTag(null);
        this.M8.setDrawingReady(false);
        return this.N8;
    }

    public final long f7() {
        if (this.g4 == 3) {
            return this.s4;
        }
        return 0L;
    }

    public final boolean f8() {
        r9c r9cVar = this.g2;
        if (r9cVar != null) {
            return r9cVar.c;
        }
        if (ve2.c0(this.e) && J4()) {
            return true;
        }
        return false;
    }

    public final void f9() {
        long j;
        Integer valueOf = Integer.valueOf(this.n6);
        ArrayList arrayList = this.z6;
        arrayList.add(valueOf);
        if (this.g4 == 7) {
            pk5 a = pk5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            li7 messagesController = getMessagesController();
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
        } else if (this.M7 != 0 && (!k8() || this.M7 == this.e8 || this.x4)) {
            this.P7 = this.M7;
            int i9 = this.B7;
            if (i9 != 0) {
                this.d7 = i9;
                li7 messagesController2 = getMessagesController();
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
                li7 messagesController3 = getMessagesController();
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
            li7 messagesController4 = getMessagesController();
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
        if (i25 == 0 || (i25 == 3 && f7() == getUserConfig().e())) {
            if (k8() && !this.x4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.n6));
            li7 messagesController5 = getMessagesController();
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

    public final boolean fa() {
        ws1 ws1Var = this.a0;
        boolean z = ws1Var.o3;
        if (z) {
            ws1Var.g2();
            this.S3 = true;
        }
        am.j3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void fb(boolean z) {
        ca7 ca7Var = this.c8;
        if (ca7Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.a8 = 0;
                this.c7 = 0;
            }
            this.W7 = 0;
            this.X7 = false;
            cb(ca7Var);
            this.c8 = null;
        }
    }

    public final void fc(ca7 ca7Var) {
        cc(true, ca7Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void fd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.fd():void");
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        o8 o8Var = this.i9;
        if (o8Var != null) {
            o8Var.e = false;
            N5(true);
        }
    }

    public final void g5() {
        TLRPC.Chat M0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                Ca("");
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                wb(null, X1);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (M0 = getMessagesController().M0(Long.valueOf(j2))) != null) {
            Ca("");
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            wb(M0, null);
        }
    }

    public final void g6() {
        if (this.m1 != null && this.Z1 == null && getParentActivity() != null) {
            this.Z1 = new m7((byte) 1, getParentActivity(), this);
            O7();
            TextView textView = new TextView(getParentActivity());
            this.cd = textView;
            int i = jwb.Xe;
            hxb.X(textView, i, getResourceProvider());
            this.cd.setTextSize(1, 14.0f);
            this.cd.setGravity(17);
            this.cd.setPadding(am.M(16.0f), am.M(10.0f), am.M(16.0f), am.M(10.0f));
            this.cd.setText(jh6.M0(2131744923, null));
            this.b1.addView(this.cd, b1f.o(-1, -2));
            this.b1.i(2, this.cd);
            this.b1.h(this.cd);
            this.b1.j(this.cd, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, b1f.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = jwb.q7;
            hxb.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float M = am.M(18.0f);
            int M2 = am.M(4.0f);
            hxb.R(textView3, jwb.W(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, hxb.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(am.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, b1f.e(-1, -1, 51));
            this.c2.setOnClickListener(new vm1(this, (byte) 7));
            hc6 hc6Var = new hc6(getParentActivity(), this.Ha);
            this.i2 = hc6Var;
            hxb.X(hc6Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            hxb.G(this.i2, jwb.Xl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, am.M(9.0f), 0, am.M(9.0f));
            this.b1.addView(this.i2, b1f.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = jwb.Ye;
            hxb.X(textView4, i3, getResourceProvider());
            this.a2.setVisibility(8);
            this.a2.setTextSize(1, 14.0f);
            this.a2.setTypeface(am.o());
            this.a2.setSingleLine(true);
            this.a2.setMaxLines(1);
            this.a2.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            this.a2.setGravity(17);
            TextView textView5 = this.a2;
            float M3 = am.M(18.0f);
            int M4 = am.M(4.0f);
            hxb.R(textView5, jwb.W(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, hxb.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, b1f.e(-1, -1, 51));
            this.a2.setOnClickListener(new vm1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            hxb.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(am.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(jh6.M0(2131745739, null));
            hxb.R(this.d2, jwb.f0(getThemedColor(i3) & 436207615, 3, -1), null, hxb.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, b1f.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new vm1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231992);
            this.j2.setContentDescription(jh6.M0(2131752000, null));
            ImageView imageView2 = this.j2;
            int i4 = jwb.i6;
            hxb.R(imageView2, jwb.N(getThemedColor(i4), 0, 0), null, hxb.M(i4), getResourceProvider());
            hxb.s(this.j2, jwb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, b1f.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new vm1(this, (byte) 10));
        }
    }

    public final int g7(int i) {
        return (int) ku2.B((((this.A0.getMeasuredHeight() - this.eb) - this.R9) - this.w.e()) - am.M(53.0f), i, 2.0f, -am.M(2.0f));
    }

    public final boolean g8() {
        if (this.m0 != null && l8()) {
            return true;
        }
        return false;
    }

    public final void g9(View view, boolean[] zArr, o8 o8Var, View view2) {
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
            int i3 = am.m;
            int i4 = this.l9;
            if (height > 0) {
                i2 = am.M(8.0f) + height;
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

    public final void gb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.gb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void gc(ca7 ca7Var, wv1 wv1Var) {
        dc(true, ca7Var, null, null, true, 0, wv1Var, false, 0L, true);
    }

    public final void gd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.y1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.F9 && !B7() && !this.a0.W0() && !this.sb && (!this.H3 || getMediaDataController().Z0.isEmpty())) {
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
        ws1 ws1Var = this.a0;
        if (ws1Var != null && ws1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        c12 c12Var = this.y1;
        if (z && !z3) {
            z4 = true;
        }
        c12Var.e(1, z4, z2);
    }

    @Override
    public final dq5 getBackButtonState() {
        return dq5.a;
    }

    @Override
    public final tv3 getEdgeToEdgeSupportMode() {
        return tv3.c;
    }

    @Override
    public final te2 getGroupCall() {
        te2 te2Var;
        if (this.g4 == 0 && (te2Var = this.p8) != null && (te2Var.b instanceof TLRPC.TL_groupCall)) {
            return te2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + am.M(80.0f) + W6((ca7) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public ewb getResourceProvider() {
        return this.Ha;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        kua kuaVar;
        kua kuaVar2;
        View view;
        y44 y44Var;
        y44 y44Var2;
        y44 y44Var3;
        y44 y44Var4;
        y44 y44Var5;
        y44 y44Var6;
        y44 y44Var7;
        y44 y44Var8;
        y44 y44Var9;
        y44 y44Var10;
        y44 y44Var11;
        y44 y44Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.Da) {
            this.Da = false;
            return null;
        }
        b20 b20Var = new b20(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ee));
        arrayList.add(new jxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Fe));
        arrayList.add(new jxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ge));
        arrayList.add(new jxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.He));
        c8();
        arrayList.add(new jxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.G8));
        arrayList.add(new jxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.E8));
        arrayList.add(new jxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.F8));
        as1 as1Var = this.p1;
        if (as1Var != null) {
            kuaVar = as1Var.getTitleTextView();
        } else {
            kuaVar = null;
        }
        arrayList.add(new jxb(kuaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.A8));
        as1 as1Var2 = this.p1;
        if (as1Var2 != null) {
            kuaVar2 = as1Var2.getTitleTextView();
        } else {
            kuaVar2 = null;
        }
        int i2 = jwb.B8;
        arrayList.add(new jxb(kuaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        as1 as1Var3 = this.p1;
        if (as1Var3 != null) {
            view = as1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new jxb(i2, view));
        arrayList.add(new jxb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.C8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = jwb.D8;
        arrayList.add(new jxb(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.x8));
        b97 b97Var = (b97) getThemedDrawable("drawableMsgIn");
        b97 b97Var2 = (b97) getThemedDrawable("drawableMsgInMedia");
        b97 b97Var3 = (b97) getThemedDrawable("drawableMsgInSelected");
        b97 b97Var4 = (b97) getThemedDrawable("drawableMsgInMediaSelected");
        b97 b97Var5 = (b97) getThemedDrawable("drawableMsgOut");
        b97 b97Var6 = (b97) getThemedDrawable("drawableMsgOutMedia");
        b97 b97Var7 = (b97) getThemedDrawable("drawableMsgOutSelected");
        b97 b97Var8 = (b97) getThemedDrawable("drawableMsgOutMediaSelected");
        if (b97Var != null) {
            Drawable[] drawableArr = b97Var.A;
            int i4 = jwb.ta;
            arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, drawableArr, (ixb) null, i4));
            arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, b97Var2.A, (ixb) null, i4));
            Drawable[] drawableArr2 = b97Var5.A;
            int i5 = jwb.tb;
            arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, drawableArr2, (ixb) null, i5));
            arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, b97Var6.A, (ixb) null, i5));
        }
        if (!this.Ha.q(false)) {
            arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, new Drawable[]{b97Var5, b97Var6}, (ixb) null, jwb.ub));
            arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, new Drawable[]{b97Var5, b97Var6}, (ixb) null, jwb.vb));
            arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, new Drawable[]{b97Var5, b97Var6}, (ixb) null, jwb.wb));
        }
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, new Drawable[]{b97Var7, b97Var8}, (ixb) null, jwb.Sc));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.hd));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.id));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Nd));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Tb));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Vd));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Zb));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wd));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ac));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.bc));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.nc));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.pc));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.oc));
        arrayList.add(new jxb(this.A0, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.gf));
        this.Ha.getClass();
        zs1 zs1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = jwb.Je;
        arrayList.add(new jxb(zs1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (ixb) null, i6));
        arrayList.add(new jxb(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (ixb) null, i6));
        arrayList.add(new jxb(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (ixb) null, jwb.Ml));
        arrayList.add(new jxb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Qe));
        arrayList.add(new jxb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Re));
        arrayList.add(new jxb(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (ixb) null, jwb.bg));
        arrayList.add(new jxb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.eg));
        ws1 ws1Var = this.a0;
        int i7 = jwb.dg;
        arrayList.add(new jxb(ws1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i7));
        arrayList.add(new jxb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i7));
        arrayList.add(new jxb(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (ixb) null, jwb.fg));
        arrayList.add(new jxb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (ixb) null, jwb.Uf));
        arrayList.add(new jxb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Xf));
        ws1 ws1Var2 = this.a0;
        if (ws1Var2 != null) {
            y44Var = ws1Var2.getEmojiView();
        } else {
            y44Var = null;
        }
        arrayList.add(new jxb(y44Var, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Cf));
        ws1 ws1Var3 = this.a0;
        if (ws1Var3 != null) {
            y44Var2 = ws1Var3.getEmojiView();
        } else {
            y44Var2 = null;
        }
        arrayList.add(new jxb(y44Var2, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Df));
        ws1 ws1Var4 = this.a0;
        if (ws1Var4 != null) {
            y44Var3 = ws1Var4.getEmojiView();
        } else {
            y44Var3 = null;
        }
        arrayList.add(new jxb(y44Var3, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Ef));
        ws1 ws1Var5 = this.a0;
        if (ws1Var5 != null) {
            y44Var4 = ws1Var5.getEmojiView();
        } else {
            y44Var4 = null;
        }
        arrayList.add(new jxb(y44Var4, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Gf));
        ws1 ws1Var6 = this.a0;
        if (ws1Var6 != null) {
            y44Var5 = ws1Var6.getEmojiView();
        } else {
            y44Var5 = null;
        }
        arrayList.add(new jxb(y44Var5, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Hf));
        ws1 ws1Var7 = this.a0;
        if (ws1Var7 != null) {
            y44Var6 = ws1Var7.getEmojiView();
        } else {
            y44Var6 = null;
        }
        arrayList.add(new jxb(y44Var6, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Jf));
        ws1 ws1Var8 = this.a0;
        if (ws1Var8 != null) {
            y44Var7 = ws1Var8.getEmojiView();
        } else {
            y44Var7 = null;
        }
        arrayList.add(new jxb(y44Var7, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Kf));
        ws1 ws1Var9 = this.a0;
        if (ws1Var9 != null) {
            y44Var8 = ws1Var9.getEmojiView();
        } else {
            y44Var8 = null;
        }
        arrayList.add(new jxb(y44Var8, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Of));
        ws1 ws1Var10 = this.a0;
        if (ws1Var10 != null) {
            y44Var9 = ws1Var10.getEmojiView();
        } else {
            y44Var9 = null;
        }
        arrayList.add(new jxb(y44Var9, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Ff));
        ws1 ws1Var11 = this.a0;
        if (ws1Var11 != null) {
            y44Var10 = ws1Var11.getEmojiView();
        } else {
            y44Var10 = null;
        }
        arrayList.add(new jxb(y44Var10, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Bf));
        ws1 ws1Var12 = this.a0;
        if (ws1Var12 != null) {
            y44Var11 = ws1Var12.getEmojiView();
        } else {
            y44Var11 = null;
        }
        arrayList.add(new jxb(y44Var11, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.Mf));
        ws1 ws1Var13 = this.a0;
        if (ws1Var13 != null) {
            y44Var12 = ws1Var13.getEmojiView();
        } else {
            y44Var12 = null;
        }
        arrayList.add(new jxb(y44Var12, 0, new Class[]{y44.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.If));
        ws1 ws1Var14 = this.a0;
        if (ws1Var14 != null) {
            wdc trendingStickersAlert = ws1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.P());
            }
            arrayList.add(new jxb((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (ixb) null, jwb.Ll));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new jxb(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.uj));
        }
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Pf));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Qf));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Rf));
        arrayList.add(new jxb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.v7));
        arrayList.add(new jxb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ixb) null, jwb.u7));
        arrayList.add(new jxb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ixb) null, jwb.A7));
        arrayList.add(new jxb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.y7));
        arrayList.add(new jxb(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = jwb.We;
        arrayList.add(new jxb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i9));
        ImageView imageView = this.h3;
        int i10 = jwb.z8;
        arrayList.add(new jxb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i10));
        arrayList.add(new jxb(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i10));
        arrayList.add(new jxb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Zc));
        arrayList.add(new jxb(this.A0, 131072, new Class[]{zg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (ixb) null, jwb.xf));
        k91 k91Var = this.S;
        int i11 = jwb.cd;
        arrayList.add(new jxb(k91Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i11));
        arrayList.add(new jxb(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i11));
        arrayList.add(new jxb(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i11));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.K6));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k6));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Mc));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.lg));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.mg));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ih));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Jh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Kh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Lh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Mh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Nh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Oh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ph));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Qh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Rh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Sh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Th));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Uh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Xh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Yh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Zh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Vh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.a7));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Jc));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.rk));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.tk));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.sk));
        int i12 = jwb.uk;
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i12));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i12));
        w02 w02Var = this.Ia;
        if (w02Var != null) {
            arrayList.add(new jxb(w02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i9));
            arrayList.add(new jxb(w02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ue));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jxb) obj).n = this.Ha;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Ha.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint e = this.Ha.e(str);
        if (e != null) {
            return e;
        }
        return jwb.U0(str);
    }

    public final void h5() {
        ca7 ca7Var;
        if (!this.R4 && (ca7Var = this.c8) != null) {
            if (this.M6.indexOf(ca7Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            pn1 pn1Var = new pn1(this, (byte) 13);
            this.Q4 = pn1Var;
            am.f3(pn1Var);
        }
    }

    public final void h6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                c6();
            }
            r9c r9cVar = new r9c(getParentActivity(), this, this.currentAccount, a(), J4(), getResourceProvider());
            this.g2 = r9cVar;
            r9cVar.S = new jq1(this, (byte) 3);
            r9cVar.setSideMenuBackgroundDrawable(this.L.c(r9cVar, o2e.o(this.Ha), false));
            r9c r9cVar2 = this.g2;
            r9cVar2.setTopMenuBackgroundDrawable(this.L.c(r9cVar2, o2e.o(this.Ha), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new jq1(this, (byte) 4));
            this.g2.setOnTopicSelected(new zm1(this, (byte) 3));
            this.g2.setOnDialogSelected(new zm1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, b1f.f(-1.0f, -1, 51, 0, -am.M(5.0f), 0, 0));
            this.g2.m();
            Gd();
            os1 os1Var = this.X1;
            if (os1Var != null) {
                os1Var.bringToFront();
            }
        }
    }

    public final int h7(ca7 ca7Var) {
        return g7(W6(ca7Var, !TextUtils.isEmpty(this.i8))) - rb(ca7Var);
    }

    public final boolean h8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && uma.c()) {
            Boolean bool = this.gc;
            if (bool == null) {
                bool = Boolean.valueOf(ae6.e(360928));
                this.gc = bool;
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
                    Y4(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.U6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.M6;
                if ((!z3 || ((this.d7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.Y6 && f2 > this.R9 && (!arrayList.isEmpty() ? i2 != 0 : this.fc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.f1) == null || frameLayout.getVisibility() != 0 || this.f1.getChildCount() <= 0) {
                    if (!z && this.f7 == 0) {
                        Y4(this.fragmentBeginToShow);
                    }
                    if (uma.o() != 0 && !this.ua && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Ha.m();
                        vu1 vu1Var = this.m1;
                        if (vu1Var != null) {
                            m = vu1Var.getBackgroundImage();
                        }
                        if (m instanceof xm7) {
                            xm7 xm7Var = (xm7) m;
                            if (xm7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    xm7Var.d();
                                    if (xm7Var.F) {
                                        xm7Var.f = 1.0f - ((xm7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        xm7Var.d = true;
                                    }
                                }
                                xm7Var.F = z2;
                                xm7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                xm7Var.E = f3;
                                xm7Var.z();
                            } else if (z2) {
                                xm7Var.z();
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

    public final void h9(long j) {
        getMediaDataController().J0(j, j, true, this.classGuid, null);
    }

    public final void hb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.M7 = 0;
        this.C7 = false;
        this.D7 = true;
        this.z6.clear();
    }

    public final void hc(pc7 pc7Var) {
        cc(true, null, null, null, null, true, 0, null, false, 0L, pc7Var, true);
    }

    public final void hd() {
        c12 c12Var = this.y1;
        yy yyVar = this.w;
        if (c12Var != null) {
            this.y1.setTranslationY((((-yyVar.d()) - this.U.getInputBubbleHeight()) - u7(n9c.c)) - am.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-yyVar.d()) - am.M(16.0f));
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        ca7 ca7Var = this.m4;
        if (ca7Var != null && ca7Var.N1() == 0 && ve2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public TLRPC.User i() {
        return this.f;
    }

    public final void i5(boolean z) {
        if (this.F5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i < arrayList.size()) {
                    ca7 ca7Var = (ca7) arrayList.get(i);
                    if (ca7Var != null && ca7Var.f1() == this.F5.f1() && ca7.B0(ca7Var.k) == ca7.B0(this.F5.k)) {
                        this.F5 = ca7Var;
                        wv1 wv1Var = this.D5;
                        if (wv1Var != null) {
                            wv1Var.a(ca7Var);
                        }
                        if (z) {
                            ga7 ga7Var = this.x5;
                            if (ga7Var != null) {
                                ca7 ca7Var2 = this.F5;
                                x97 x97Var = this.B5;
                                if (x97Var == null) {
                                    x97Var = U6(ca7Var2.d1());
                                }
                                ga7Var.f(ca7Var2, x97Var, this.l6, this.D5);
                            }
                            E6();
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

    public final void i6() {
        if (this.e2 == null && getParentActivity() != null) {
            g6();
            if (this.b1 != null) {
                it1 it1Var = new it1(this, getParentActivity(), this, this.Ha);
                this.e2 = it1Var;
                this.b1.addView(it1Var, b1f.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int i7(View view) {
        lf4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
        return (this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom();
    }

    public final boolean i8() {
        if (this.f != null && this.h == null && this.g4 == 0 && getMessagesController().r2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void i9() {
        if (this.o5) {
            this.o5 = false;
            MediaController y = MediaController.y();
            if (y.J() && !y.K() && y.f1 == this.classGuid) {
                y.C0(false);
            }
        }
    }

    public final void ia() {
        V4(5, this.e1, true);
        V4(1, this.a0, false);
        V4(4, this.g3, true);
        V4(3, this.d1, false);
        V4(2, this.T, false);
        float f = this.Fd.e;
        vtf vtfVar = this.Kd;
        float B = xz6.B(1.0f, f, 1.0f - ((float[]) vtfVar.b)[5], 1.0f);
        iw1 iw1Var = this.e1;
        if (iw1Var != null) {
            iw1Var.setTotalVisibilityFactor(B);
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.setTranslationY(am.M(54.0f) * B);
        }
        zs1 zs1Var = this.g3;
        if (zs1Var != null) {
            zs1Var.setTranslationY(am.M(54.0f) * B);
        }
        at1 at1Var = this.d1;
        if (at1Var != null) {
            at1Var.setTranslationY(am.M(54.0f) * B);
        }
        zs1 zs1Var2 = this.T;
        if (zs1Var2 != null) {
            zs1Var2.setTranslationY(am.M(54.0f) * B);
        }
        wb2 wb2Var = this.U;
        if (wb2Var != null) {
            wb2Var.setInputBubbleAlpha((int) ((1.0f - B) * 255.0f));
            this.U.setInputBubbleTranslationY(am.M(54.0f) * B);
        }
        Uc();
        at1 at1Var2 = this.d1;
        on0 on0Var = this.Dd;
        if (at1Var2 != null) {
            at1Var2.setTotalVisibilityFactor((1.0f - on0Var.e) * ((float[]) vtfVar.b)[3]);
        }
        ye2 ye2Var = this.sa;
        if (ye2Var != null) {
            float f2 = on0Var.e;
            if (ye2Var.T != f2) {
                ye2Var.T = f2;
                this.fragmentView.invalidate();
            }
        }
        D5();
    }

    public final void ib() {
        this.Ac = null;
        this.yc = 0;
        this.zc = -1;
        this.Bc = null;
        this.Cc = null;
        this.y1.d(false);
    }

    public final void ic(boolean z, TLRPC.WebPage webPage, boolean z2) {
        dc(z, null, null, webPage, true, 0, null, z2, 0L, true);
    }

    public final void id(boolean z) {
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
        if ((!k8() || this.x4) && this.a3 != null) {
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
            if (objArr == null && !this.Dc && !this.X2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.Dc && !this.X2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.Dc && !this.X2) {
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
                    this.b3.setInterpolator(r63.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new mq1(this, z5, z6, z7));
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
                if (k8() && !this.x4) {
                    boolean z9 = z8;
                    this.O2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.O2.c((this.V4.size() - 1) - Collections.binarySearch(this.V4, Integer.valueOf(this.Z4), Comparator$CC.reverseOrder()), this.V4.size(), z2);
            }
        }
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int x0;
        if (c8()) {
            ewb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                x0 = resourceProvider.g(jwb.w8);
            } else {
                x0 = jwb.x0(null, jwb.w8, true);
            }
            if (vo2.h(x0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = jwb.I.o();
        } else {
            z = this.Fc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s8c s8cVar;
        rt1 rt1Var;
        h99 h99Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((s8cVar = this.n0) != null && (s8cVar.y > 0.0f || s8cVar.c0)) || this.A9 || this.Hd.f || !this.M9 || (((rt1Var = this.ib) != null && rt1Var.s) || ((h99Var = this.Aa) != null && h99Var.a())))) {
            return false;
        }
        return true;
    }

    public final void j5() {
        at1 at1Var;
        zs1 zs1Var;
        zs1 zs1Var2;
        ws1 ws1Var = this.a0;
        if (ws1Var != null && ws1Var.o4) {
            MediaController.y().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !ve2.v(chat)) {
            MediaController.y().O = false;
        } else if (!a.x && (((at1Var = this.d1) == null || at1Var.getVisibility() != 0) && (((zs1Var = this.T) == null || zs1Var.getVisibility() != 0) && ((zs1Var2 = this.g3) == null || zs1Var2.getVisibility() != 0)))) {
            MediaController.y().O = true;
        } else {
            MediaController.y().O = false;
        }
    }

    public final void j6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Ha);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(am.M(51.0f));
            this.m1.addView(this.N3, b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final yv1 j7() {
        yv1 yv1Var = this.wd;
        if (yv1Var == null) {
            yv1 yv1Var2 = new yv1(this);
            this.wd = yv1Var2;
            return yv1Var2;
        }
        return yv1Var;
    }

    public final boolean j8() {
        if (getUserConfig().e() == a() && !getMessagesController().F1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void j9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            rx6.d0(this.currentAccount).H0(false, true, null);
            ma(user.id, this.D8, false);
        }
    }

    public final void ja(boolean z, boolean z2) {
        if (this.S3) {
            am.g3(new wz(this, (byte) 19), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.sb) {
            am.Y2(getParentActivity(), this.classGuid);
        }
    }

    public final void jb(defpackage.td2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.jb(td2):void");
    }

    public final void jc(boolean z) {
        if (this.m3 != null && !b8() && !this.Y9) {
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
                this.v3.addListener(new jr1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                Q7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void jd(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.jd(int, boolean):void");
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        ub(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final boolean k5(boolean z, boolean z2) {
        ws1 ws1Var = this.a0;
        if (ws1Var == null || !ws1Var.V0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
            boolean z3 = this.a0.d1;
            ce ceVar = alertDialog$Builder.a;
            if (z3) {
                ceVar.S = jh6.M0(2131751354, null);
                ceVar.U = jh6.M0(2131751355, null);
            } else {
                ceVar.S = jh6.M0(2131751351, null);
                ceVar.U = jh6.M0(2131751352, null);
            }
            alertDialog$Builder.j(jh6.M0(2131751353, null), new c61((byte) 2, this, z2));
            alertDialog$Builder.g(jh6.M0(2131751730, null), null);
            showDialog(ceVar);
            return true;
        }
        return true;
    }

    public final ArrayList k6(ca7 ca7Var, boolean z) {
        ArrayList t = ah4.t(ca7Var);
        int f1 = ca7Var.f1();
        ca7Var.A0();
        if (f1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ca7 ca7Var2 = (ca7) arrayList.get(size);
                if ((ca7.B0(ca7Var2.k) != this.d7 || ca7.B0(ca7Var.k) == this.d7) && (((this.h == null && ca7Var2.f1() > f1) || (this.h != null && ca7Var2.f1() < f1)) && ((ca7.R4(ca7Var2.k) || ca7Var2.h4()) && !ca7Var2.S4() && !ca7Var2.g4() && (!z || (ca7Var2.k.media_unread && !ca7Var2.O3()))))) {
                    t.add(ca7Var2);
                }
            }
        }
        return t;
    }

    public final long k7() {
        ca7 ca7Var;
        TLRPC.Message message;
        ca7 ca7Var2;
        TLRPC.Message message2;
        if (!ve2.p0(this.e) || !ve2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (ca7Var2 = this.H5) != null && (message2 = ca7Var2.k) != null) {
            return fi3.n(message2.saved_peer_id);
        }
        if (i == 0 && (ca7Var = this.F5) != null && (message = ca7Var.k) != null) {
            return fi3.n(message.saved_peer_id);
        }
        return j;
    }

    public final boolean k8() {
        if (this.m4 != null) {
            return true;
        }
        return false;
    }

    public final void k9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = li7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new xp1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ka() {
        this.R4 = true;
        wu1 wu1Var = this.w9;
        am.r(wu1Var.f0);
        wu1Var.z = false;
        po1 po1Var = new po1(this, (byte) 2);
        int i = this.W7;
        if (i != 0) {
            ub(i, 0, false, this.V7 ? 1 : 0, true, 0, null, null, po1Var);
            return;
        }
        int i2 = this.U7;
        if (i2 > 0) {
            ub(i2, 0, true, this.V7 ? 1 : 0, true, 0, null, null, po1Var);
            return;
        }
        tb(!this.ac, po1Var);
        this.ac = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void kb() {
        xm7 j;
        fw1 fw1Var = this.Ha;
        if (fw1Var != null) {
            Drawable m = fw1Var.m();
            if (this.fragmentView != null) {
                m = this.m1.getBackgroundImage();
            }
            if (m instanceof ba2) {
                m = ((ba2) m).c(true);
            }
            if (m instanceof xm7) {
                ((xm7) m).x(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof b97) && (j = ((b97) themedDrawable).j()) != null) {
                j.x(false);
            }
        }
    }

    public final void kc(boolean z) {
        if (this.n3 != null && !b8()) {
            if (this.n3.getTag() == null) {
                ValueAnimator valueAnimator = this.w3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.n3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 1.0f);
                this.w3 = ofFloat;
                ofFloat.setDuration(150L);
                this.w3.addUpdateListener(new an1(this, (byte) 3));
                this.w3.addListener(new jr1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                Q7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void kd() {
        ca7 ca7Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            ca7Var = (ca7) this.X4.get(this.V4.get(0));
        } else {
            ca7Var = null;
        }
        this.n4 = ca7Var;
        if (this.x4 && ca7Var != null && (message = ca7Var.k) != null && (tL_forumTopic = this.r4) != null && !ca7.x5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (ve2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!ve2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        G6(str, null);
        if (s5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                gfa b = gfa.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = Y6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = k7();
                b.T = this.y5;
                ifa.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, k7(), this.y5);
            k5 accountInstance = getAccountInstance();
            ifa.U(i, this.l6, j, j2, k7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, Y6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            F4();
        }
    }

    public final void l5() {
        if (!this.Uc) {
            this.Uc = true;
            if (!this.Vc && this.g4 == 0 && !getMessagesController().F1().b && getMessagesController().F1().c() > 2) {
                if (this.K1 != null && li7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Vc = true;
                    li7.e1().edit().putInt("savedhint", li7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", li7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && li7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Vc = true;
                    li7.e1().edit().putInt("savedsearchhint", li7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    m5();
                }
            }
        }
    }

    public final void l6(int i, int i2, boolean z) {
        this.D0.N.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.M6;
            if (i3 >= arrayList.size()) {
                break;
            }
            ca7 ca7Var = (ca7) arrayList.get(i3);
            int i4 = ca7Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(ca7Var);
            }
            i3++;
        }
        fs1 fs1Var = this.A0;
        if (fs1Var != null) {
            fs1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            uc(true);
        }
        qu1 qu1Var = this.D0;
        qu1Var.M = true;
        qu1Var.J(true);
        j6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new vp1(this, i, i2, z), new po1(this, (byte) 18));
    }

    public final int l7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean l8() {
        if (d8()) {
            return getMessagesController().F1().e();
        }
        r9c r9cVar = this.g2;
        if (r9cVar == null || !r9cVar.a.f) {
            return false;
        }
        if (!ve2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!rjc.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void l9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            rx6.d0(this.currentAccount).H0(false, true, null);
            ma(user.id, this.D8, false);
        }
    }

    public final void lb() {
        boolean z;
        ca7 ca7Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        at1 at1Var;
        ws1 ws1Var = this.a0;
        if (ws1Var != null && ws1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.m5 && ws1Var != null && (at1Var = this.d1) != null && at1Var.getVisibility() != 0) {
            ca7Var = this.F5;
            charSequence = am.p1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            ca7Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        rx6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && am.Y0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long O5 = O5(ca7Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, O5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        rx6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (ca7Var != null && !ca7Var.p && ca7Var.j1 == null && !this.E5) {
            message = ca7Var.k;
        } else {
            message = null;
        }
        wv1 wv1Var = this.D5;
        pc7 pc7Var = this.y5;
        if (pc7Var != null) {
            suggestedPost = pc7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        ws1 ws1Var2 = this.a0;
        if (ws1Var2 != null) {
            j = ws1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, O5, charSequence2, Y, message, wv1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final boolean lc() {
        ws1 ws1Var = this.a0;
        if (ws1Var != null && ws1Var.getVisibility() == 0) {
            SharedPreferences e1 = li7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        ws1 ws1Var2 = this.a0;
                        if (ws1Var2 != null) {
                            ws1Var2.a0();
                            rx6.d0(ws1Var2.R).Y0(true, true, false, 0);
                            tz1 tz1Var = ws1Var2.V0;
                            tz1Var.L(false, false);
                            tz1Var.Q(false, false);
                            tz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        vu1 vu1Var = this.m1;
                        int indexOfChild = vu1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            ws1 ws1Var3 = this.a0;
                            ws1Var3.a0();
                            rx6.d0(ws1Var3.R).Y0(true, true, false, 0);
                            tz1 tz1Var2 = ws1Var3.V0;
                            tz1Var2.L(false, false);
                            tz1Var2.Q(false, false);
                            tz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232700);
                            int i = indexOfChild + 1;
                            vu1Var.addView(this.L2, i, b1f.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            xl5 y4 = y4(310.0f, 3, i, false);
                            this.t2 = y4;
                            y4.d = 2300L;
                            y4.u(jh6.M0(2131743840, null));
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

    public final void ld(boolean z) {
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

    public final void m5() {
        td2 td2Var;
        xl5 xl5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        xl5 xl5Var2 = this.M1;
        if (xl5Var2 != null && !xl5Var2.W && !this.Xc && this.Uc && !this.Hd.f && System.currentTimeMillis() - this.Wc > 1800 && li7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof td2) {
                        td2Var = (td2) childAt;
                        tc9 tc9Var = td2Var.N;
                        ca7 primaryMessageObject = td2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !tc9Var.s.isEmpty()) {
                            td2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + tc9Var.c;
                            if (f >= am.M(240.0f) && f <= (am.q.y - am.M(25.0f)) - am.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    td2Var = null;
                    break;
                }
            }
            if (td2Var != null) {
                tc9 tc9Var2 = td2Var.N;
                this.Xc = true;
                td2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - xl5Var.getTop()) - am.M(120.0f)) + tc9Var2.c);
                this.M1.p(0.0f, (((qc9) tc9Var2.s.get(0)).z / 2.0f) + (-am.M(16.0f)) + iArr[0] + tc9Var2.b);
                this.M1.w();
                li7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            am.r(new wz(this, (byte) 17));
            am.g3(new wz(this, (byte) 17), 2000L);
        }
    }

    public final void m6(td2 td2Var, ca7 ca7Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        td2 td2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        ca7 ca7Var2 = ca7Var;
        final xw0 xw0Var = new xw0(this, ca7Var2, characterStyle, (byte) 25);
        uz5 L = uz5.L(this, td2Var);
        a2a a2aVar = new a2a(getParentActivity(), this.Ha);
        L.p = new mn1(a2aVar, (byte) 0);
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
            td2Var2 = td2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231933;
            } else {
                i3 = 2131232275;
            }
            if (z2 && !z3) {
                i4 = 2131747449;
            } else {
                i4 = 2131747475;
            }
            String M0 = jh6.M0(i4, null);
            z4 = z;
            i = 2131232275;
            str2 = "mailto:";
            sf7 sf7Var = new sf7(this, str, characterStyle, ca7Var2, td2Var, z2, z3, xw0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            ca7Var2 = ca7Var2;
            z6 = z2;
            td2Var2 = td2Var;
            L.b(i3, M0, sf7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, jh6.M0(2131747451, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    xw0 xw0Var2 = xw0Var;
                    hw1 hw1Var = this;
                    switch (b) {
                        case 0:
                            hw1Var.T8(xw0Var2, str3);
                            return;
                        default:
                            hw1Var.U8(xw0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231933, jh6.M0(2131747449, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    xw0 xw0Var2 = xw0Var;
                    hw1 hw1Var = this;
                    switch (b) {
                        case 0:
                            hw1Var.T8(xw0Var2, str3);
                            return;
                        default:
                            hw1Var.U8(xw0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia n1 = ca7.n1(ca7Var2);
        if ((n1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = n1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231842, jh6.M0(2131747448, null), new on1(this, ca7Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751722;
        } else if (startsWith) {
            i2 = 2131751720;
        } else {
            i2 = 2131751721;
        }
        L.b(2131232113, jh6.M0(i2, null), new eh(this, str, ca7Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232530, jh6.M0(2131742418, null), new rm1(this, str, (byte) 2), false);
        }
        a2aVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            a2aVar.f(td2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof mgc) {
            String d = v11.d(((mgc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            a2aVar.f(td2Var2, characterStyle2, spannableString2, false);
        } else {
            a2aVar.f(td2Var2, characterStyle2, null, false);
        }
        showDialog(a2aVar);
    }

    public final float m7(View view) {
        return ((view.getY() + this.actionBar.getMeasuredHeight()) - this.m1.getBackgroundTranslationY()) - ((1.0f - this.W9) * this.R9);
    }

    public final void m8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        ArrayList arrayList = this.M6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            ca7 ca7Var = (ca7) j10.g(1, arrayList);
            if ((((ca7) arrayList.get(0)).k.date >= i && ca7Var.k.date <= i) || (ca7Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ca7 ca7Var2 = (ca7) arrayList.get(size);
                    if (ca7Var2.k.date >= i && ca7Var2.f1() != 0) {
                        int f1 = ca7Var2.f1();
                        if (ca7.B0(ca7Var2.k) != this.d7) {
                            i4 = 0;
                        }
                        k(f1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!fi3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        qu1 qu1Var = this.D0;
                        int i5 = qu1Var.K;
                        if (K0 >= i5 && K0 < qu1Var.L && (message = ((ca7) arrayList.get(K0 - i5)).k) != null) {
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
                this.q9.e(i2);
                ce ceVar = this.rc;
                if (ceVar != null) {
                    ceVar.dismiss();
                }
                id(false);
                ce ceVar2 = new ce(3, this.Ha, getParentActivity());
                this.rc = ceVar2;
                ceVar2.setOnCancelListener(this.Pa);
                this.rc.r(1000L);
                int i6 = this.n6;
                this.s9 = i6;
                this.u9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.t9 = 0;
                this.v9 = false;
                li7 messagesController = getMessagesController();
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
                Wc();
                this.n3.setTag(null);
            }
        }
    }

    public final void m9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = li7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new xp1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void ma(long j, String str, boolean z) {
        na();
        o51 o51Var = this.Y1;
        if (o51Var != null) {
            o51Var.a1(j, str, z, false);
        }
    }

    public final void mb() {
        td2 td2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof zg2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                td2Var = childAt;
                break;
            }
            if (childAt instanceof td2) {
                td2 td2Var2 = (td2) childAt;
                int min = Math.min(td2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, td2Var2.getTop());
                if (min > i2) {
                    td2Var = td2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (td2Var != null) {
            is1 is1Var = this.C0;
            this.A0.getClass();
            is1Var.h1(RecyclerView.S(td2Var), td2Var.getTop() - ((int) this.R9), false);
        }
    }

    public final void mc() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                am.g3(new wz(this, (byte) 6), 1000L);
            }
        }
    }

    public final void md(boolean z) {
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
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        G6(((hfa) arrayList.get(0)).d, ((hfa) arrayList.get(0)).i);
        ifa.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((hfa) arrayList.get(0)).t, null, Y6(), 0L, false, j, k7(), this.y5, null, false);
        F4();
        if (i != 0) {
            int i2 = this.h4;
            if (i2 == -1) {
                this.h4 = 0;
                i2 = 0;
            }
            this.h4 = arrayList.size() + i2;
            pd(true);
        }
    }

    public final void n5(boolean z) {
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
            qu1 qu1Var = this.D0;
            if (qu1Var.O) {
                int i6 = qu1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = qu1Var.b();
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
                    pk5 a = pk5.a(this.currentAccount);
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
            am.f3(new Runnable() {
                @Override
                public final void run() {
                    hw1.this.q8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void n6(CharacterStyle characterStyle, boolean z, ca7 ca7Var, td2 td2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        ca7 ca7Var2;
        ca7 ca7Var3;
        ca7 ca7Var4;
        TLRPC.WebPage webPage2;
        ca7 ca7Var5;
        td2 td2Var2;
        ca7 messageObject;
        ArrayList arrayList;
        x97 x97Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!a8() && (ca7Var == null || (message = ca7Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            td2 td2Var3 = null;
            if (characterStyle instanceof jgc) {
                if (objArr == null || a() == 489000) {
                    ((jgc) characterStyle).a();
                    j6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && td2Var != null) {
                    td2Var.j3(-1);
                }
            } else if (characterStyle instanceof ngc) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((ngc) characterStyle).getURL()));
                if (X1 != null) {
                    li7.s1(this.currentAccount).J3(X1, null, this, 0);
                }
                if (z && td2Var != null) {
                    td2Var.j3(-1);
                }
                Z9(ca7Var, false, false);
            } else if (characterStyle instanceof vr4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((vr4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = td2Var.getMessageObject()) == null) {
                    td2Var2 = td2Var;
                } else {
                    if (messageObject.d1() != 0 && (x97Var = (x97) this.P6.f(messageObject.d1())) != null) {
                        arrayList = x97Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ah4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = jh6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    uz5 L = uz5.L(this, td2Var);
                    a2a a2aVar = new a2a(getParentActivity(), this.Ha);
                    L.p = new mn1(a2aVar, (byte) 0);
                    L.b(2131232113, jh6.M0(2131745990, null), new vn1(this, a2aVar, A, (byte) 0), false);
                    td2Var2 = td2Var;
                    L.b(2131232087, jh6.M0(2131745991, null), new eg7(this, L, messageObject, td2Var, A, tL_messageEntityFormattedDate, a2aVar, (byte) 5), false);
                    L.b(2131232272, jh6.M0(2131745989, null), new wn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, a2aVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    a2aVar.e(L);
                    a2aVar.f(td2Var2, characterStyle, spannableString, false);
                    showDialog(a2aVar);
                }
                if (td2Var2 != null) {
                    td2Var2.j3(-1);
                }
            } else if (characterStyle instanceof kgc) {
                String url = ((kgc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    o6(td2Var, characterStyle, url.substring(4));
                    if (z && td2Var != null) {
                        td2Var.j3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (ca7Var != null) {
                    if (url.startsWith("/")) {
                        if (hgc.h) {
                            ws1 ws1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            ws1Var.K1(ca7Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                E7(false);
                            }
                        }
                        if (z && td2Var != null) {
                            td2Var.j3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (ca7Var.e5()) {
                            webPage2 = ca7Var.k.media.webpage;
                            ca7Var4 = ca7Var;
                        } else {
                            ca7 ca7Var6 = ca7Var.C;
                            if (ca7Var6 != null && ca7Var6.e5()) {
                                ca7Var4 = ca7Var.C;
                                webPage2 = ca7Var4.k.media.webpage;
                            } else {
                                ca7Var4 = ca7Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            tx3.D0(this, ca7Var4, this.jb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, Y7());
                            return;
                        }
                        if (!ca7.L4(ca7Var4.k) && (ca7Var5 = ca7Var4.C) != null) {
                            if (ca7.B0(ca7Var5.k) == this.l6) {
                                c = 0;
                            }
                            ca7 ca7Var7 = (ca7) sparseArrayArr[c].get(ca7Var4.C.f1());
                            if (ca7Var7 == null) {
                                ca7Var4 = ca7Var4.C;
                            } else {
                                ca7Var4 = ca7Var7;
                            }
                        } else {
                            td2Var3 = td2Var;
                        }
                        ca7Var4.c0 = intValue / ((float) ca7Var4.M0());
                        xa(td2Var3, ca7Var4);
                        return;
                    }
                }
                if (ca7Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!ca7Var.J3() && (ca7Var3 = ca7Var.C) != null) {
                        if (ca7.B0(ca7Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        ca7Var2 = (ca7) sparseArrayArr[c2].get(ca7Var.C.f1());
                    } else {
                        ca7Var2 = ca7Var;
                    }
                    if (ca7Var2 != null) {
                        float f = intValue2;
                        float M0 = f / ((float) ca7Var2.M0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.I(ca7Var2)) {
                            ca7Var2.b0 = M0;
                            mediaController.g0(ca7Var2, M0);
                            if (mediaController.H()) {
                                mediaController.R(ca7Var2);
                            }
                        } else {
                            ca7Var2.c0 = f / ((float) ca7Var2.M0());
                            mediaController.R(ca7Var2);
                        }
                        if (z && td2Var != null) {
                            td2Var.j3(-1);
                        }
                        if (!ca7.R4(ca7Var2.k)) {
                            showDialog(new p30(getParentActivity(), this.Ha));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    pea peaVar = new pea(this, td2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        mr1 aa = aa(td2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (aa != null) {
                            aa.b = new xn1(zArr, (byte) 0);
                            aa.d();
                        }
                        D.m0(new yn1(this, zArr, aa, userArr, peaVar, (byte) 0), substring);
                    } else {
                        peaVar.run();
                    }
                    if (td2Var != null) {
                        td2Var.j3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    mr1 aa2 = aa(td2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    aa2.b = new en1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new ro0(this, aa2, td2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().u3, 1, true), (byte) 4);
                    aa2.d();
                    td2Var.j3(-1);
                } else {
                    pa(characterStyle, url, z, td2Var, ca7Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    o6(td2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    m6(td2Var, ca7Var, characterStyle, url2);
                    if (td2Var != null) {
                        td2Var.j3(-1);
                    }
                } else {
                    Z9(ca7Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        v11.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof mgc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || am.G3(url2)) {
                        if (ca7Var != null) {
                            i2 = ca7Var.f1();
                        } else {
                            i2 = 0;
                        }
                        if (ua(url2, td2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (ca7Var != null) {
                            TLRPC.MessageMedia messageMedia = ca7Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = ca7Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || v11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    nd4.g.L(url2);
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ca7Var) == null) {
                                        createArticleViewer(false).L(ca7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (ca7Var != null) {
                            i = ca7Var.f1();
                        } else {
                            i = 0;
                        }
                        if (!ua(url2, td2Var, characterStyle, i, 1)) {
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
                    Pa(2, url2, characterStyle, td2Var, z2);
                }
            }
        }
    }

    public final float n7() {
        r9c r9cVar = this.g2;
        if (r9cVar != null) {
            return r9cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void n8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final vf7 vf7Var = new vf7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(vf7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new yl1(vf7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void n9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            li7.s1(this.currentAccount).k4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!rx6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    gwb.x(null, 2131753091, m41.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    gwb.x(null, 2131753094, m41.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    gwb.x(null, 2131753090, m41.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !ve2.V(chat)) {
                        gwb.x(null, 2131753092, m41.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && ve2.V(chat2)) {
                        gwb.x(null, 2131753093, m41.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                ma(user.id, this.D8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                uy uyVar = new uy(getParentActivity());
                uyVar.setColor(jwb.x0(null, jwb.ia, false));
                hxb.h(jwb.L5, null, uyVar);
                uyVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ce ceVar = alertDialog$Builder.a;
                ceVar.W = uyVar;
                ceVar.U = am.V2(jh6.a0("BotRequestAttachPermission", null, 2131752971, rjc.r(user)));
                alertDialog$Builder.j(jh6.M0(2131753140, null), new lu(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    ri2 ri2Var = new ri2(5, getResourceProvider(), getParentActivity());
                    ri2Var.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
                    ri2Var.setBackground(jwb.M0(false));
                    ri2Var.setMultiline(true);
                    ri2Var.e(am.V2(jh6.a0(null, null, 2131747438, rjc.r(user))), "", true, false, false);
                    if (jh6.a0) {
                        M = am.M(16.0f);
                    } else {
                        M = am.M(8.0f);
                    }
                    if (jh6.a0) {
                        M2 = am.M(8.0f);
                    } else {
                        M2 = am.M(16.0f);
                    }
                    ri2Var.setPadding(M, 0, M2, 0);
                    ri2Var.setOnClickListener(new cd1(ri2Var, atomicBoolean, (byte) 7));
                    ceVar.H = (byte) 6;
                    alertDialog$Builder.n(ri2Var);
                }
                alertDialog$Builder.o();
            } else {
                b6d.a(getParentActivity(), new qd(this, user, tL_attachMenuBot, (byte) 10), null);
            }
        }
    }

    public final void na() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            ws1 ws1Var = this.a0;
            if (ws1Var == null || TextUtils.isEmpty(ws1Var.getSlowModeTimer())) {
                ws1 ws1Var2 = this.a0;
                if (ws1Var2 != null && ws1Var2.M7.f) {
                    z = true;
                } else {
                    z = false;
                }
                T5();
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
                    if (chat != null && !ve2.N(chat) && this.e.slowmode_enabled) {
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
                o51Var3.z0 = this.Ha;
                showDialog(o51Var3);
            }
        }
    }

    public final void nb(defpackage.ca7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.nb(ca7):void");
    }

    public final void nc(ca7 ca7Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        e41 G = m41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new tm1(this, i);
        G.k(true);
        this.V3 = ca7Var;
        this.W3 = i;
    }

    public final void nd(boolean z) {
        String M0;
        if (this.g4 != 3 && !rjc.w(this.f)) {
            as1 as1Var = this.p1;
            if (as1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Ed();
                } else {
                    boolean z2 = this.v4;
                    ca7 ca7Var = this.m4;
                    if (z2) {
                        if (ca7Var != null && ca7Var.y2()) {
                            this.p1.setTitle(jh6.G(this.m4.N1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(jh6.M0(2131751955, null));
                        }
                    } else if (ca7Var != null) {
                        as1Var.setTitle(jh6.G(ca7Var.N1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.N1() == 0) {
                    if (this.v4) {
                        M0 = jh6.M0(2131747888, null);
                    } else {
                        M0 = jh6.M0(2131747830, null);
                    }
                } else {
                    M0 = jh6.M0(2131751334, null);
                }
                ca7 ca7Var2 = this.q4;
                ca7Var2.k.message = M0;
                ca7Var2.v = M0;
                if (z) {
                    this.D0.M(ca7Var2, true, false);
                }
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof hw1) && ((hw1) eVar).Y7()) {
                return false;
            }
        }
        if (this.Z6 && !this.Fb) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean o() {
        return this.Q9;
    }

    public final void o5(ca7 ca7Var) {
        if (ca7Var.D == 4 && !this.I8) {
            boolean z = uma.a;
            if (!li7.e1().contains("mapPreviewType")) {
                this.I8 = true;
                ck.p0(getParentActivity(), this.currentAccount, new pn1(this, (byte) 10), true, this.Ha);
            }
        }
    }

    public final void o6(td2 td2Var, CharacterStyle characterStyle, String str) {
        mr1 aa = aa(td2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(qe8.i(str, false));
        qv0 qv0Var = new qv0(this, td2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                qv0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.b(new xw0(this, tL_contact, qv0Var, (byte) 26));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = qe8.i(str, false);
        aa.b = new en1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new oo0(this, aa, qv0Var, (byte) 15)), (byte) 2);
        aa.d();
    }

    public final int o7() {
        return (int) (n7() * am.M(71.0f));
    }

    public final boolean o8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.o8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void o9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = li7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new jm(this, user, (byte) 14));
                }
            }
        }
    }

    public final void oa() {
        vy2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        T5();
        this.Y1.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.Y1.X0(1, false);
        o51 o51Var = this.Y1;
        o51Var.Y2 = true;
        o51Var.b0(null);
        this.Y1.v0();
        o51 o51Var2 = this.Y1;
        o51Var2.z0 = this.Ha;
        if (this.visibleDialog != null) {
            o51Var2.show();
        } else {
            showDialog(o51Var2);
        }
    }

    public final void ob(long j) {
        is1 is1Var;
        ca7 messageObject;
        int i7;
        int abs;
        int i = -1;
        if (this.A0 != null && (is1Var = this.C0) != null && is1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && is1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof td2) && (messageObject = ((td2) childAt).getMessageObject()) != null && messageObject.Z1() == j && (abs = Math.abs((i7 = i7(childAt)))) < i3) {
                    i = messageObject.f1();
                    i2 = i7;
                    i3 = abs;
                }
            }
            this.F7 = i;
            this.G7 = i2;
            return;
        }
        this.F7 = -1;
    }

    public final void oc(boolean z) {
        boolean z2;
        c12 c12Var = this.y1;
        if (c12Var != null) {
            if (z && !ve2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            c12Var.e(2, z2, true);
            if (!z) {
                this.U7 = 0;
            }
        }
    }

    public final void od(int i, ca7 ca7Var) {
        ca7 ca7Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (ca7Var == null) {
            ca7Var2 = new ca7(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            ca7Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ca7 ca7Var3 = (ca7) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (ca7Var3 != null) {
                if (ca7Var == null) {
                    ca7Var3.C = ca7Var2;
                } else {
                    ca7Var3.C = ca7Var;
                }
                qu1 qu1Var = this.D0;
                if (qu1Var != null) {
                    qu1Var.M(ca7Var3, true, false);
                }
            }
        }
        if (ca7Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        K7();
        if (!getMessagesController().N3() && getMessagesController().J3 <= 0 && getMessagesController().d4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ca7 ca7Var = (ca7) arrayList.get(i);
                if (ca7Var != null && !ca7Var.P3() && ((ca7.R4(ca7Var.k) || ca7Var.h4()) && !ca7Var.F4() && (ca7Var.k.media_unread || ve2.V(this.e)))) {
                    abc.z(ca7Var, false);
                }
            }
        }
        this.U3 = false;
        L7();
        ArrayList arrayList2 = abc.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        u11 u11Var = this.Cc;
        if (u11Var != null) {
            u11Var.a(false);
            this.Cc = null;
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
        if (this.cc) {
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.o1();
                ws1 ws1Var2 = this.a0;
                ws1Var2.U0 = false;
                tz1 tz1Var = ws1Var2.V0;
                if (tz1Var != null) {
                    tz1Var.t(false);
                }
            }
            this.cc = false;
        }
        if (this.K1 != null) {
            am.g3(new jq1(this, (byte) 0), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            e41 I = m41.b0(this).I(2131623993, jh6.M0(2131743171, null), jh6.M0(2131743173, null));
            I.j = 5000;
            I.w = new jq1(this, (byte) 1);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        uf2 uf2Var = this.Ba;
        if (uf2Var != null && uf2Var.d()) {
            this.Ba.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ca7 ca7Var;
        long j;
        long j2;
        long j3;
        as1 as1Var = this.p1;
        if (as1Var != null) {
            ViewTreeObserver viewTreeObserver = as1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new qq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        N5(true);
        if (!am.R1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (ca7Var = MediaController.y().v0) != null && ca7.L4(ca7Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Ha);
                    getFileLoader().e0(ca7Var.F0(), false);
                    MediaController.y().l(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (ca7Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(ca7Var, null, null, null, null, null, null, 0, this.jb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.r0().k4 = this;
                    }
                    H7(false);
                    MediaController.y().w0 = null;
                }
            } else if (PhotoViewer.C0() && PhotoViewer.r0().m2) {
                PhotoViewer r02 = PhotoViewer.r0();
                if (r02.G2.c0()) {
                    if (r02.Z2) {
                        r02.G2.r0(false);
                    }
                    MediaController y = MediaController.y();
                    tnc tncVar = r02.G2;
                    ca7 ca7Var2 = r02.S4;
                    if (tncVar != null && ca7Var2 != null) {
                        int i = ca7Var2.K1;
                        gf4.H(i).e0(ca7Var2.F0(), true);
                        y.G0 = false;
                        y.m();
                        y.F0 = tncVar;
                        y.v0 = ca7Var2;
                        int i2 = y.n0 + 1;
                        y.n0 = i2;
                        tncVar.K = new jt6(y, i2, ca7Var2, (byte) 0);
                        y.Q0 = false;
                        TextureView textureView = y.H0;
                        if (textureView != null) {
                            tncVar.z0(textureView);
                        }
                        y.d(ca7Var2);
                        y.m0();
                        y.h0 = false;
                        ca7 ca7Var3 = y.v0;
                        y.v0 = ca7Var2;
                        if (!uma.k(true)) {
                            y.w0(y.s);
                        }
                        y.v0(y.v0);
                        ru7.f(i).k(ru7.j2, ca7Var2, ca7Var3);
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
        lq1 lq1Var = this.za;
        float f = 0.0f;
        if (z && this.ua && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof hw1) {
                this.R4 = true;
                hw1 hw1Var = (hw1) eVar;
                hw1Var.wa = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(am.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-am.M(8.0f));
                this.va = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ws1 ws1Var = this.a0;
                if (ws1Var != null) {
                    ws1Var.measure(View.MeasureSpec.makeMeasureSpec(am.q.x, 1073741824), -2146483649);
                }
                zs1 zs1Var = this.T;
                if (zs1Var != null) {
                    zs1Var.measure(View.MeasureSpec.makeMeasureSpec(am.q.x, 1073741824), -2146483649);
                }
                ws1 ws1Var2 = this.a0;
                if (ws1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = ws1Var2.getMeasuredHeight();
                }
                zs1 zs1Var2 = this.T;
                if (zs1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = zs1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                ws1 ws1Var3 = hw1Var.a0;
                if (ws1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = ws1Var3.getMeasuredHeight();
                }
                zs1 zs1Var3 = this.T;
                if (zs1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = zs1Var3.getMeasuredHeight();
                }
                this.ra = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new el(this, hw1Var, (byte) 6));
                Tc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ya = animatorSet;
                animatorSet.addListener(new or1(this, hw1Var, runnable));
                this.ya.setDuration(300L);
                this.ya.setInterpolator(r63.f);
                this.ya.playTogether(ofFloat2);
                am.g3(lq1Var, 200L);
                return this.ya;
            }
        }
        if (this.Ma && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof z7c) {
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
                this.Oa = f;
                ofFloat.addUpdateListener(new kf0(this, (byte) 2));
                this.Na = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                vu1 vu1Var = this.m1;
                if (vu1Var != null) {
                    vu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ya = animatorSet2;
                animatorSet2.addListener(new pr1(this, z, runnable));
                this.ya.setDuration(150L);
                this.ya.playTogether(ofFloat);
                if (z) {
                    am.g3(lq1Var, 200L);
                } else {
                    this.ya.start();
                }
                return this.ya;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ce ceVar = this.P;
        if (ceVar != null && dialog == ceVar) {
            getMessagesController().V(0, this.l6, false);
            iq5 iq5Var = this.parentLayout;
            if (iq5Var != null && !iq5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        wqa wqaVar;
        am.r(this.Db);
        d10 d10Var = this.vb;
        if (d10Var != null) {
            d10Var.w = null;
            zta ztaVar = (zta) d10Var.d;
            if (ztaVar.e(d10Var)) {
                ztaVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = abc.O;
        ArrayList arrayList = new ArrayList(abc.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ca7 ca7Var = (ca7) obj;
            if (ca7.B0(ca7Var.k) == j) {
                abc.B(ca7Var);
            }
        }
        getMessagesController().G4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        z02 z02Var = this.c4;
        if (z02Var != null) {
            am.r(z02Var.f);
            z02Var.I = false;
            wd4 wd4Var = z02Var.h;
            wd4Var.e &= wd4Var.d;
            wd4Var.b();
            md4 md4Var = z02Var.G;
            if (md4Var != null) {
                md4Var.a.b(false);
                md4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = (HashMap) nd4.a.b;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.f1();
        }
        as1 as1Var = this.p1;
        if (as1Var != null && (wqaVar = as1Var.d0) != null) {
            wqaVar.b(as1Var.H);
        }
        os1 os1Var = this.X1;
        if (os1Var != null && os1Var.getAdapter() != null) {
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
        vy2 e = vy2.e();
        if (e.l == this.J9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ia);
        ru7.e().j(this.ja);
        getNotificationCenter().j(this.ka);
        getNotificationCenter().j(this.la);
        L7();
        po1 po1Var = this.d6;
        if (po1Var != null) {
            am.r(po1Var);
            this.d6 = null;
        }
        ru7 notificationCenter = getNotificationCenter();
        lt1 lt1Var = this.Qa;
        notificationCenter.getClass();
        boolean z2 = o21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(lt1Var)) {
                notificationCenter.o();
            }
            li7 messagesController = getMessagesController();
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
            k7d k7dVar = this.Nb;
            if (k7dVar != null) {
                k7dVar.a();
                this.Nb = null;
            }
            getNotificationCenter().n(this, ru7.s);
            if (this.g4 == 0 && am.R1()) {
                getNotificationCenter().k(ru7.j0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController y = MediaController.y();
                if (y.G1 == null) {
                    y.G1 = new ow(y, (byte) 9);
                }
                a.d.postDelayed(y.G1, 5000L);
            }
            m54 m54Var = this.T3;
            if (m54Var != null) {
                m54Var.g();
            }
            if (this.f != null) {
                getMessagesController().j1.remove(Long.valueOf(this.f.id));
            }
            am.B2(getParentActivity(), this.classGuid);
            o51 o51Var2 = this.Y1;
            if (o51Var2 != null) {
                o51Var2.C0();
                this.Y1 = null;
            }
            am.N3(getParentActivity());
            if (ve2.T(this.e)) {
                getMessagesController().k5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().k5(getMessagesController().M0(Long.valueOf(this.s8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            wu1 wu1Var = this.w9;
            if (wu1Var != null) {
                wu1Var.e(false);
            }
            hs1 hs1Var = this.B0;
            if (hs1Var != null) {
                hs1Var.N();
            }
            et1 et1Var = this.Za;
            if (et1Var != null) {
                et1Var.c();
            }
            this.Ea = null;
            iq5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Xd ? 1 : 0);
                iq5 parentLayout2 = getParentLayout();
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
            Xd = false;
            u11 u11Var = this.Cc;
            if (u11Var != null) {
                u11Var.a(false);
                this.Cc = null;
            }
            de2 de2Var = this.Ja;
            hw1 hw1Var = de2Var.a;
            ArrayList arrayList2 = de2Var.f;
            ArrayList arrayList3 = de2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                hw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                hw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            k09 k09Var = this.v8;
            if (k09Var != null) {
                k09Var.b(true);
                this.v8 = null;
            }
            r3b r3bVar = this.yd;
            if (r3bVar != null) {
                r3bVar.setMessageCell(null);
                am.E2(this.yd);
                this.yd = null;
                return;
            }
            return;
        }
        ul4.i("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.mc = true;
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null && ca7.L4(ca7Var.k)) {
            MediaController.y().l(true, true, false, false);
        } else {
            MediaController.y().p0(this.N8, null, null, false);
        }
        r3b r3bVar = this.yd;
        if (r3bVar != null) {
            r3bVar.setMessageCell(null);
            am.E2(this.yd);
            this.yd = null;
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
        b32 b32Var;
        ws1 ws1Var = this.a0;
        boolean z4 = false;
        if (ws1Var != null && i == 2 && ws1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                ifa.B(ws1Var.R).n0(ws1Var.X3, ws1Var.Y3);
            }
            ws1Var.Y3 = null;
            ws1Var.X3 = null;
        }
        os1 os1Var = this.X1;
        if (os1Var != null && os1Var.getAdapter() != null) {
            y67 adapter = this.X1.getAdapter();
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
            mg2 mg2Var = this.Ea;
            if (mg2Var != null && (b32Var = mg2Var.N1) != null) {
                b32Var.p1.n0();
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
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
                String M0 = jh6.M0(2131689472, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131746970, null);
                alertDialog$Builder.g(jh6.M0(2131746958, null), new eq1(this, (byte) 2));
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Ta(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Ta(2);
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
                    gtc.l(this.e, null, this.r8, null, getParentActivity(), this, getAccountInstance());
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
                gtc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            gtc.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.onResume():void");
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
                    pm0 pm0Var = ((rm0) it.next()).j0;
                    if (pm0Var != null) {
                        pm0Var.h = true;
                    }
                }
            }
            v45 v45Var2 = this.K;
            if (v45Var2 != null) {
                Iterator it2 = v45Var2.w.iterator();
                while (it2.hasNext()) {
                    pm0 pm0Var2 = ((rm0) it2.next()).j0;
                    if (pm0Var2 != null) {
                        pm0Var2.h = true;
                    }
                }
            }
            Paint paint = this.Y8;
            if (paint != null) {
                paint.setColor(getThemedColor(jwb.s8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (U7()) {
                    i2 = jwb.Ka;
                } else {
                    i2 = jwb.Zc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            at1 at1Var = this.d1;
            if (at1Var != null) {
                at1Var.setAccentColor(getThemedColor(jwb.Di));
            }
            ny0 ny0Var = this.I0;
            if (ny0Var != null && ny0Var.getBackground() != null && ((themedColor4 = getThemedColor(jwb.Di)) != this.L0 || this.bc != jwb.I.o())) {
                this.L0 = themedColor4;
                this.bc = jwb.I.o();
                Drawable background = this.I0.getBackground();
                jwb.H1(background, themedColor4, false);
                jwb.H1(background, awb.b(themedColor4), true);
            }
            yb();
        } catch (Exception e) {
            lf4.g(e, true);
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
                numberTextView.setTextColor(getThemedColor(jwb.We));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(jwb.Ve));
            }
            hc6 hc6Var = this.i2;
            if (hc6Var != null && this.S0) {
                hc6Var.setEmojiColor(getThemedColor(jwb.Xe));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(jwb.y6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(jwb.Di)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(jwb.H6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            oo8 oo8Var = this.Od;
            if (oo8Var != null && (i = this.T0) >= 0) {
                oo8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(jwb.p7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int x0 = jwb.x0(null, jwb.p7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(x0, x0);
                    }
                }
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        uw1 uw1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = ru7.r;
        int i2 = ru7.L2;
        int i3 = ru7.I0;
        int i4 = ru7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                fd();
            }
            iArr = this.ia == 0 ? new int[]{i, i4, i3, i2, ru7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = rjc.D(this.f) ? new int[]{i, i4, i3, i2, ru7.X} : null;
            ws1 ws1Var = this.a0;
            if (ws1Var != null && (uw1Var = ws1Var.H2) != null) {
                am.r(uw1Var);
                ws1Var.H2 = null;
            }
        }
        q5();
        this.ia = getNotificationCenter().p(iArr, this.ia, true);
    }

    public final void p5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.p5(boolean):void");
    }

    public final void p6(defpackage.rg0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.p6(rg0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final t7 p7() {
        t7 t7Var = this.m0;
        if (t7Var != null && t7Var.getVisibility() == 0 && this.m0.getWidth() != 0 && this.actionBar != null && (this.m0.getParent() instanceof View)) {
            return this.m0;
        }
        return null;
    }

    public final void p8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLObject tLObject2) {
        int i;
        boolean z5;
        this.xb = false;
        boolean z6 = true;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.yb = false;
            }
            if (tL_error != null) {
                ck.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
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
            getNotificationCenter().k(ru7.Q, Long.valueOf(j));
            getMessagesController().i5(null);
            getNotificationCenter().k(ru7.r, new Object[0]);
            ru7 notificationCenter = getNotificationCenter();
            int i2 = li7.w5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && Z7() && !isFinishing()) {
                this.zb = true;
                pn1 pn1Var = this.Db;
                am.r(pn1Var);
                am.g3(pn1Var, 3000L);
            }
            if (!isFinishing()) {
                if (z4) {
                    i = 2131752490;
                } else if (z3) {
                    i = 2131752273;
                } else if (z2) {
                    i = 2131752274;
                } else {
                    i = 2131752492;
                }
                ac(i);
            }
        }
        if (this.E0 != null) {
            Yb(false, true);
            if (!this.zb && !this.Cb) {
                z6 = false;
            }
            Rc(z6);
            this.Cb = false;
        }
    }

    public final void p9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.ca7 r11, defpackage.td2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.p9(java.lang.String, android.text.style.CharacterStyle, ca7, td2, int, int):void");
    }

    public final void pa(final CharacterStyle characterStyle, final String str, boolean z, final td2 td2Var, final ca7 ca7Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (td2Var != null) {
                    td2Var.j3(-1);
                }
                String substring = str.substring(1);
                mr1 aa = aa(td2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                yn1 yn1Var = new yn1(this, aa, td2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                aa.b = new en1(this, getConnectionsManager().sendRequest(checkusername, new ro0(this, c2, yn1Var, substring, aa, (byte) 4)), (byte) 7);
                aa.d();
                return;
            } else if (characterStyle == null) {
                vy0 vy0Var = new vy0(1, (ewb) this.Ha, (Context) getParentActivity(), false);
                vy0Var.F();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    vy0Var.O = am.h0(i2, false, false);
                    vy0Var.P = false;
                } else {
                    vy0Var.O = v11.d(str, true);
                    vy0Var.P = false;
                    vy0Var.Q = true;
                }
                CharSequence[] charSequenceArr = (a8() || !(ca7Var == null || (message = ca7Var.k) == null || !message.noforwards)) ? new CharSequence[]{jh6.M0(2131747475, null)} : new CharSequence[]{jh6.M0(2131747475, null), jh6.M0(2131751726, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        hw1.this.p9(str, characterStyle, ca7Var, td2Var, i2, i3);
                    }
                };
                vy0Var.L = charSequenceArr;
                vy0Var.K = onClickListener;
                vy0Var.G0 = new o1(td2Var, (byte) 12);
                showDialog(vy0Var);
                return;
            } else {
                if (td2Var != null) {
                    td2Var.j3(-1);
                }
                m6(td2Var, ca7Var, characterStyle, str);
                return;
            }
        }
        Z9(ca7Var, false, false);
        String c = v11.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!ve2.O(lowerCase, this.e) && !rjc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().I3(lowerCase, this, 0, aa(td2Var, characterStyle));
                    return;
                } else {
                    Pa(0, str, characterStyle, td2Var, false);
                    return;
                }
            }
            as1 as1Var = this.p1;
            if (as1Var != null) {
                as1Var.e(false, false);
            } else {
                Sb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Pa(0, str, characterStyle, td2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new gk5(str, this.resourceProvider));
                    return;
                } else {
                    ta(str, false);
                    return;
                }
            }
            this.p9.j(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
    }

    public final void pb() {
        int i;
        int i2;
        fs1 fs1Var = this.A0;
        if (fs1Var != null && this.C0 != null) {
            for (int childCount = fs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.S(childAt);
                if (i2 >= 0) {
                    if (childAt instanceof td2) {
                        if (((td2) childAt).getCurrentMessagesGroup() == null) {
                            i = i7(childAt);
                            break;
                        }
                    } else if (childAt instanceof mm1) {
                        i = i7(childAt);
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

    public final void pc(boolean z) {
        int i;
        if (this.Z3 != null) {
            on0 on0Var = this.Hd;
            if (on0Var.f != z) {
                on0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    pa6 pa6Var = (pa6) this.a4.getLayoutManager();
                    Object E = this.b4.E((pa6Var.M0() + pa6Var.K0()) / 2);
                    Object E2 = this.b4.E(pa6Var.K0());
                    Object E3 = this.b4.E(pa6Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((ca7) E).k.id;
                        int i3 = ((ca7) E2).k.id;
                        int i4 = ((ca7) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((ca7) G.get(i6)).k.id == i3) {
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
                            if (((ca7) G.get(i6)).k.id == i4) {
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
                            if (((ca7) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - W6((ca7) G.get(i5), true)) / 2);
                        }
                    }
                }
                io ioVar = this.k3;
                if (ioVar != null) {
                    if (on0Var.f) {
                        i = 2131745474;
                    } else {
                        i = 2131745473;
                    }
                    ioVar.c(jh6.M0(i, null), !jh6.a0, true);
                }
                xl5 xl5Var = this.M1;
                if (xl5Var != null && xl5Var.W) {
                    xl5Var.f(true);
                }
                fu1 fu1Var = this.Q1;
                if (fu1Var != null && fu1Var.W) {
                    fu1Var.f(true);
                }
                ws1 ws1Var = this.a0;
                if (ws1Var != null) {
                    ws1Var.L0();
                }
                rd();
            }
        }
    }

    public final void pd(boolean z) {
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.E2(z);
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        boolean z;
        int i2;
        int i3;
        if (i == 0) {
            ia();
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
            ia();
            F5();
            oo8 oo8Var = this.Od;
            if (oo8Var != null) {
                oo8Var.setAnimatedVisibility(this.Fd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                on0 on0Var = this.Gd;
                float f3 = 1.0f - on0Var.e;
                this.b1.setAlpha(f3);
                d12 d12Var = this.b1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                d12Var.setVisibility(i3);
                float f4 = 1.0f - on0Var.e;
                r9c r9cVar = this.g2;
                if (r9cVar != null) {
                    r9cVar.setAlpha(f4);
                    r9c r9cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    r9cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                jd jdVar = this.Z3;
                on0 on0Var2 = this.Hd;
                if (jdVar != null) {
                    float f5 = on0Var2.e;
                    jdVar.setAlpha(f5);
                    jd jdVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    jdVar2.setVisibility(i6);
                }
                if (on0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                q02 q02Var = this.Z;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                q02Var.setVisibility(i2);
                y5();
                if (on0Var2.e >= 1.0f) {
                    z2 = false;
                }
                fs1 fs1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                fs1Var.setVisibility(i4);
                F5();
                I5();
                H5();
                this.glassEngine.g();
            } else if (i == 5) {
                x5();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                C5();
            }
        }
    }

    public final void q5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.q5():void");
    }

    public final void q6(int r35, java.lang.Object... r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.q6(int, java.lang.Object[]):void");
    }

    public final ca7 q7() {
        View view = this.x9;
        if (view instanceof td2) {
            return ((td2) view).getMessageObject();
        }
        if (view instanceof mm1) {
            return ((mm1) view).getMessageObject();
        }
        return null;
    }

    public final void q8(int i, int i2, int i3, int i4) {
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
                    li7 messagesController = getMessagesController();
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
                    li7 messagesController2 = getMessagesController();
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
                    li7 messagesController3 = getMessagesController();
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
                li7 messagesController4 = getMessagesController();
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
                li7 messagesController5 = getMessagesController();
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

    public final void q9(long j, boolean z) {
        if (!this.V4.isEmpty()) {
            SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            jd(0, true);
        }
        if (ve2.p0(this.e) && ve2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                zk7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new rj7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().j4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            zk7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new ak7(messagesStorage2, j2, (byte) 0));
            z6c z6cVar = getMessagesController().j4;
            z6cVar.getClass();
            am.f3(new cr2((Object) z6cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        r9c r9cVar = this.g2;
        if (r9cVar != null) {
            r9cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            L5(false, null);
            this.D0.J(false);
        }
    }

    public final void qa(long j, final ca7 ca7Var, int i, final long j2, final int i2, final int i3, final ca7 ca7Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = li7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (o21.a) {
            lf4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.qd = 0;
        this.rd = false;
        this.td = null;
        this.ud = null;
        fs1 fs1Var = this.A0;
        if (fs1Var != null) {
            fs1Var.m1();
        }
        if (this.pd != -1) {
            getConnectionsManager().cancelRequest(this.pd, false);
        }
        if (this.od != -1) {
            getConnectionsManager().cancelRequest(this.od, false);
        }
        if (ca7Var2 != null) {
            i4 = ca7Var2.f1();
        }
        this.qd = i4;
        this.rd = false;
        this.sd = System.currentTimeMillis();
        fs1 fs1Var2 = this.A0;
        if (fs1Var2 != null) {
            fs1Var2.m1();
        }
        final int i5 = this.md + 1;
        this.md = i5;
        this.od = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final hw1 hw1Var = hw1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final ca7 ca7Var3 = ca7Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final ca7 ca7Var4 = ca7Var;
                am.f3(new ek1(hw1Var, new Runnable(i6, i7, j3, tLObject, i8, ca7Var3, tL_messages_getDiscussionMessage2, chat, ca7Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final ca7 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final ca7 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = ca7Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = ca7Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final hw1 hw1Var2 = hw1.this;
                        if (this.b != hw1Var2.md) {
                            return;
                        }
                        hw1Var2.od = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            hw1Var2.td = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            hw1Var2.getMessagesController().k4(hw1Var2.td.users, false);
                            hw1Var2.getMessagesController().d4(hw1Var2.td.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = hw1Var2.td;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < hw1Var2.td.messages.size(); i10++) {
                                TLRPC.Message message = hw1Var2.td.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final ca7 ca7Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final ca7 ca7Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = hw1Var2.getMessagesController().m1(message2.peer_id);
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
                            final int i13 = hw1Var2.nd + 1;
                            hw1Var2.nd = i13;
                            hw1Var2.pd = hw1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    am.f3(new aq1(hw1.this, i13, tLObject3, tL_error2, i11, ca7Var5, tL_messages_getDiscussionMessage3, chat2, i12, ca7Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        hw1Var2.Qa(hw1Var2.td, hw1Var2.ud, i11, ca7Var5, tL_messages_getDiscussionMessage3, chat2, i12, ca7Var6);
                    }
                }, (byte) 14));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.od, this.classGuid);
    }

    public final boolean qb() {
        ws1 ws1Var = this.a0;
        if (ws1Var != null && ws1Var.W0() && !this.a0.d1 && !MediaController.y().K()) {
            this.o5 = true;
            ws1 ws1Var2 = this.a0;
            this.p5 = ws1Var2.P;
            this.q5 = ws1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void qc(TLRPC.TL_game tL_game, ca7 ca7Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
            String M0 = jh6.M0(2131689472, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            if (X1 != null) {
                str3 = px2.m(0, X1.first_name, X1.last_name);
            }
            ceVar.U = jh6.a0(null, null, 2131752993, str3);
            alertDialog$Builder.j(jh6.M0(2131747489, null), new yp1(this, tL_game, ca7Var, str, j));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            showDialog(ceVar);
            return;
        }
        String p = rjc.p(X1);
        if (!am.R1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (X1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new h8d(str, str2, tL_game.title, tL_game.short_name, ca7Var));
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
        h8d.b0(str, ca7Var, parentActivity, str6, str3);
    }

    public final void qd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        c12 c12Var = this.y1;
        boolean z3 = false;
        if (c12Var != null) {
            int i5 = 2;
            if (this.tb) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            if ((i4 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            c12Var.b(6).c = z;
            x27 x27Var = c12Var.e[6];
            if (x27Var != null) {
                ((kw1) x27Var.b).b(z, true);
            }
            c12 c12Var2 = this.y1;
            if (this.tb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c12Var2.b(5).c = z2;
            x27 x27Var2 = c12Var2.e[5];
            if (x27Var2 != null) {
                ((kw1) x27Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        rd();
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
    public final aa2 r() {
        return this.p1;
    }

    public final boolean r5(View view) {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer != null) {
            xc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void r6(int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.r6(int, java.lang.Object[]):void");
    }

    public final int r7(int i) {
        SparseIntArray sparseIntArray = this.j5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Sd;
            Sd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void r8(hk hkVar, Runnable runnable) {
        if (!this.isFinished) {
            if (hk.n(o5b.u(this.currentAccount, hkVar.a).m()).b < hkVar.b) {
                ik ikVar = hkVar.a;
                if (ikVar == ik.a) {
                    new i7b(getParentActivity(), getResourceProvider(), hkVar.a(), 13, zr4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (ikVar == ik.b) {
                    new bqb(getParentActivity(), getResourceProvider(), hkVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void r9(TLRPC.TL_inlineBotWebView tL_inlineBotWebView) {
        long j;
        TLRPC.User user = this.X1.getAdapter().x0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        e8d b = e8d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, k7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.I1.O().l(b) != null) {
            return;
        }
        String E1 = li7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            li7.s1(this.currentAccount);
            li7.g5(E1, this);
            return;
        }
        fy0 fy0Var = new fy0(getParentActivity(), getResourceProvider());
        fy0Var.B(false);
        fy0Var.C0 = true;
        fy0Var.m0 = getParentActivity();
        fy0Var.x(this, b);
        fy0Var.show();
    }

    public final void ra(boolean z) {
        CharSequence M0;
        if (!a8() && !A7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.o6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    ca7 ca7Var = (ca7) sparseArrayArr[i2].valueAt(i3);
                    if (ca7Var.D4()) {
                        i = 3;
                    } else if (ca7Var.T3()) {
                        if (ca7Var.Z3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (ca7Var.A3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            uf2 uf2Var = this.Ba;
            if (uf2Var != null && uf2Var.d()) {
                this.Ba.setHiddenByScroll(true);
            }
            Bundle j = ah4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            am3 am3Var = new am3(j);
            am3Var.E2 = this;
            presentFragment(am3Var);
            return;
        }
        if (a8()) {
            if (a() > 0) {
                M0 = jh6.M0(2131750488, null);
            } else if (ve2.T(this.e) && !this.e.megagroup) {
                M0 = jh6.M0(2131750490, null);
            } else {
                M0 = jh6.M0(2131750489, null);
            }
        } else {
            M0 = jh6.M0(2131750491, null);
        }
        if (z) {
            xl5 xl5Var = this.z2;
            if (xl5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    xl5Var = y4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = xl5Var;
                } else {
                    return;
                }
            }
            xl5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().i(11), true);
            return;
        }
        xl5 xl5Var2 = this.A2;
        if (xl5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            xl5Var2 = y4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = xl5Var2;
        }
        xl5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final int rb(defpackage.ca7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.rb(ca7):int");
    }

    public final void rc(boolean z) {
        wz wzVar = this.Ec;
        if (z) {
            if (wzVar == null) {
                wz wzVar2 = new wz(this, (byte) 3);
                this.Ec = wzVar2;
                am.g3(wzVar2, 100L);
                return;
            }
            return;
        }
        if (wzVar != null) {
            am.r(wzVar);
        }
        this.Ec = null;
        this.Dc = false;
        id(true);
    }

    public final void rd() {
        io ioVar = this.j3;
        if (ioVar != null) {
            boolean z = !jh6.a0;
            int i = this.L3;
            if (i < 0) {
                ioVar.c("", z, true);
            } else if (i == 0) {
                ioVar.c(jh6.M0(2131747829, null), z, true);
            } else if (this.G3) {
                ioVar.c(jh6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.Hd.f) {
                ioVar.c(jh6.a0(null, null, 2131747487, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                ioVar.c(jh6.G(i, "SearchMessagesResultCount", jh6.E(i, ' ')), z, true);
            }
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
            as1 as1Var = this.p1;
            if (as1Var != null) {
                as1Var.b();
            }
        }
    }

    public final boolean s5() {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131744960, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = am.V2(jh6.a0("SlowModeHint", null, 2131744961, slowModeTimer));
        j10.u(null, 2131747489, alertDialog$Builder, null);
        return false;
    }

    public final void s6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.s6(int, java.lang.Object[]):void");
    }

    public final int s7(int i) {
        SparseIntArray sparseIntArray = this.i5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Sd;
            Sd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void s8(TLRPC.Document document) {
        this.L4.put(document, 0);
        ifa.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, Y6(), 0L, k7(), this.y5);
    }

    public final void s9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, ca7 ca7Var, int i2, int i3, ca7 ca7Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.rd = true;
            this.A0.m1();
            Bundle bundle = new Bundle();
            final long B0 = ca7.B0(((ca7) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            hw1 hw1Var = new hw1(bundle);
            hw1Var.Qb(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                hw1Var.e8 = i;
            }
            if (ca7Var != null && (messageReplies = ca7Var.k.replies) != null && (messageReplies2 = hw1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (ca7Var != null && (tL_messageReactions = ca7Var.k.reactions) != null) {
                hw1Var.m4.k.reactions = tL_messageReactions;
            }
            ou6 ou6Var = new ou6(this, new boolean[]{false}, i2, hw1Var, (byte) 12);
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
                final int classGuid = hw1Var.getClassGuid();
                ru7.f(this.currentAccount).a(new lr1(this, classGuid, ou6Var, hw1Var), ru7.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        hw1 hw1Var2 = hw1.this;
                        li7 messagesController = hw1Var2.getMessagesController();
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
                        messagesController.V3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((ca7) j10.g(1, arrayList)).f1(), 1, false, 0, true, hw1Var2.x4, null);
                    }
                });
                return;
            }
            ou6Var.run();
            return;
        }
        this.qd = 0;
        this.rd = false;
        this.A0.m1();
        if (ca7Var2 != null) {
            wa(ca7Var2);
        } else if (getParentActivity() != null) {
            m41.b0(this).t(jh6.M0(2131752294, null), this.Ha).j();
        }
    }

    public final void sa(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        ca7 ca7Var;
        ga7 ga7Var = this.x5;
        if (ga7Var != null && this.ib == null) {
            TLRPC.Peer peer = null;
            if (ga7Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                ca7 ca7Var2 = this.F5;
                if (ca7Var2 == this.m4) {
                    ca7Var = null;
                } else {
                    ca7Var = ca7Var2;
                }
                ga7Var.e(i2, webPage, fieldText, ca7Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.cc = this.a0.o3;
                Context context = this.m1.getContext();
                tm0 tm0Var = this.S8;
                ga7 ga7Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                fw1 fw1Var = this.Ha;
                wv1 wv1Var = this.D5;
                if (wv1Var != null && wv1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                rt1 rt1Var = new rt1(this, context, this, tm0Var, ga7Var2, user, chat, i3, fw1Var, i, z);
                this.ib = rt1Var;
                this.x5.x = rt1Var;
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Ka) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Ka.peers.get(0).peer;
                }
                this.ib.setSendAsPeer(peer);
                q5();
                this.m1.addView(this.ib);
                if (this.cc) {
                    ws1 ws1Var = this.a0;
                    ws1Var.U0 = true;
                    tz1 tz1Var = ws1Var.V0;
                    if (tz1Var != null) {
                        tz1Var.t(true);
                    }
                    this.a0.g2();
                    this.S3 = true;
                }
                am.j3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        pn1 pn1Var = this.Ta;
        if (pn1Var != null) {
            am.r(pn1Var);
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null && this.m1 != null && ws1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
            this.Sa = this.m1.getKeyboardHeight();
        } else {
            this.Sa = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.o8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb() {
        tb(false, null);
    }

    public final void sc(td2 td2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.kc != td2Var || this.lc != i3) {
            ca7 messageObject = td2Var.getMessageObject();
            if (messageObject != null && (ca7.n1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ca7.n1(messageObject);
                if (ca7.W4(tL_messageMediaPoll) && !ca7.U4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(jh6.M0(2131746817, null));
                        this.kc = td2Var;
                        this.lc = i3;
                        this.C2.x(w7(td2Var, i2), x7(td2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(jh6.M0(2131746816, null));
                this.kc = td2Var;
                this.lc = i3;
                this.C2.x(w7(td2Var, i2), x7(td2Var, i3), true);
            }
        }
    }

    public final void sd() {
        e6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(jh6.a0(null, null, 2131749084, str));
            this.a4.setEmptyView(this.s2);
            return;
        }
        this.a4.setEmptyView(null);
        this.s2.setVisibility(8);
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
        fs1 fs1Var;
        ca7 ca7Var;
        TLRPC.Message message;
        long j;
        oe0 oe0Var;
        float f;
        float f2;
        ws1 ws1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.q0 != null) {
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.f.id);
            if (Y1 != null && Y1.phone_calls_available) {
                this.oa = !this.inPreviewMode;
                this.q0.e(0);
            } else {
                this.oa = false;
                this.q0.e(8);
            }
        }
        as1 as1Var = this.p1;
        float f4 = 0.0f;
        if (as1Var != null) {
            as1Var.setOccupyStatusBar(!z);
            as1 as1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            as1Var2.setLayoutParams(b1f.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        ws1 ws1Var2 = this.a0;
        if (ws1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            ws1Var2.setVisibility(i);
        }
        jnb jnbVar = this.s1;
        if (jnbVar != null) {
            if (this.r5 && !z && ((ws1Var = this.a0) == null || !ws1Var.o4)) {
                i2 = 0;
            }
            jnbVar.setVisibility(i2);
        }
        os1 os1Var = this.X1;
        if (os1Var != null) {
            ViewPropertyAnimator animate = os1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(r63.f).start();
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
        fs1 fs1Var2 = this.A0;
        if (fs1Var2 != null) {
            int childCount = fs1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                fs1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = fs1Var.getChildAt(i3);
                boolean z5 = childAt instanceof td2;
                if (z5) {
                    ca7Var = ((td2) childAt).getMessageObject();
                } else if (childAt instanceof mm1) {
                    ca7Var = ((mm1) childAt).getMessageObject();
                } else {
                    ca7Var = null;
                }
                if (ca7Var != null && (message = ca7Var.k) != null && message.media_unread && message.mentioned) {
                    if (!ca7.R4(message) && !ca7Var.h4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            oc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        li7 messagesController = getMessagesController();
                        int f1 = ca7Var.f1();
                        if (ve2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, f1, this.l6);
                        ca7Var.k.media_unread = false;
                    }
                    if (z5) {
                        td2 td2Var = (td2) childAt;
                        td2Var.setHighlighted(false);
                        td2Var.s3();
                    }
                }
                i3++;
            }
            fs1Var.setItemAnimator(null);
        }
        Rc(false);
        vd();
        qs1 qs1Var = this.m2;
        if (qs1Var != null) {
            if (!z && !this.sb) {
                z3 = true;
            } else {
                z3 = false;
            }
            qs1Var.setEnabled(z3);
        }
        qs1 qs1Var2 = this.o2;
        if (qs1Var2 != null) {
            if (!z && !this.sb) {
                z2 = true;
            } else {
                z2 = false;
            }
            qs1Var2.setEnabled(z2);
        }
        tt1 tt1Var = this.M2;
        if (tt1Var != null) {
            tt1Var.setEnabled(!isInPreviewMode());
        }
        vu1 vu1Var = this.m1;
        if (vu1Var != null) {
            if (this.inBubbleMode || this.sb || this.inPreviewMode) {
                z4 = false;
            }
            vu1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final boolean t(final defpackage.am3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.z7c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.t(am3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, z7c):boolean");
    }

    public final void t5(Runnable runnable, hk hkVar, boolean z) {
        if (hkVar != null && z) {
            xw0 xw0Var = new xw0(this, hkVar, runnable, (byte) 28);
            o5b u = o5b.u(this.currentAccount, hkVar.a);
            if (!u.e) {
                u.n(xw0Var, true, true);
                return;
            } else {
                xw0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void t6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.t6(int, java.lang.Object[]):void");
    }

    public final float t7(float f) {
        hw1 hw1Var = this.Ga;
        if (hw1Var != null) {
            this = hw1Var;
        }
        d12 d12Var = this.b1;
        if (d12Var == null) {
            return 0.0f;
        }
        return d12Var.c(f);
    }

    public final void t8(TLRPC.Document document) {
        this.L4.put(document, 0);
        ifa.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, Y6(), 0L, k7(), this.y5);
    }

    public final void t9(long j, long j2) {
        fr0.b(this.currentAccount).i(j, j2, false);
        this.Pc = null;
    }

    public final void ta(String str, boolean z) {
        boolean z2;
        ts1 ts1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                e6();
                xl5 xl5Var = this.K1;
                if (xl5Var != null && xl5Var.W) {
                    xl5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                xl5 xl5Var2 = this.L1;
                if (xl5Var2 != null && xl5Var2.W) {
                    xl5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    am.g3(new rm1(this, str, (byte) 3), 200L);
                    return;
                }
                this.J3 = str;
                this.I3 = str;
                boolean contains = str.contains("@");
                e5(true);
                if (!this.actionBar.o0) {
                    this.Id.a(true, true);
                    t7 t7Var2 = this.j0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    r6 r6Var = this.g0;
                    if (r6Var != null) {
                        r6Var.e(8);
                    }
                    xs2 xs2Var = this.f0;
                    if (xs2Var != null) {
                        xs2Var.b(false);
                    }
                    if ((this.s4 == 0 || (i = this.g4) == 3 || i == 8) && (t7Var = this.k0) != null) {
                        t7Var.setVisibility(0);
                    }
                    t7 t7Var3 = this.p0;
                    if (t7Var3 != null && this.na) {
                        t7Var3.setVisibility(8);
                    }
                    r6 r6Var2 = this.q0;
                    if (r6Var2 != null && this.oa) {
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
                    qd(0, 0, -1);
                    Rc(false);
                }
                ht1 ht1Var = this.D1;
                if (ht1Var != null && ht1Var.F > 0.5f) {
                    ht1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!ve2.V(this.e) || !ve2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    pk5.a(i3).b(3).a();
                } else {
                    pk5 a = pk5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                rs1 rs1Var = this.F1;
                if (rs1Var != null) {
                    rs1Var.h.clear();
                }
                t7 t7Var6 = this.k0;
                if (t7Var6 != null) {
                    this.ld = true;
                    t7Var6.G(false);
                    this.ld = false;
                }
                t7 t7Var7 = this.k0;
                if (t7Var7 != null) {
                    t7Var7.setSearchFieldCaption(null);
                    this.k0.P(str, false);
                    this.k0.setSearchFieldHint(jh6.M0(2131745419, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                jd(0, true);
                this.s2.e(true, true);
                pc(true);
                ts1 ts1Var2 = this.E1;
                if (ts1Var2 != null) {
                    ts1Var2.b(!contains);
                    sd();
                }
                if ((contains || z) && this.J3 != null && (ts1Var = this.E1) != null) {
                    int currentPosition = ts1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.f(b, b);
                    }
                }
                pk5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof pw1) {
                    ((pw1) currentView).a.ud(this.J3);
                }
            }
        }
    }

    public final void tb(boolean r12, defpackage.po1 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.tb(boolean, po1):void");
    }

    public final void tc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= li7.s1(this.currentAccount).n4.t2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!djc.h(this.currentAccount).p() && !li7.s1(this.currentAccount).N3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = li7.s1(i3).n4.z3.i;
                } else {
                    d = li7.s1(i3).n4.A3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new dgc(am.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    m41 b0 = m41.b0(this);
                    if (z) {
                        i = 2131743376;
                    } else {
                        i = 2131751307;
                    }
                    String M0 = jh6.M0(i, null);
                    if (z) {
                        i2 = 2131743375;
                    } else {
                        i2 = 2131751306;
                    }
                    e41 I = b0.I(2131624208, M0, am.J2(am.Q2(jh6.M0(i2, null), -1, 2, new tm1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void td() {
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
    public final boolean u(am3 am3Var) {
        return false;
    }

    public final void u5() {
        if (this.O3 != null) {
            return;
        }
        st1 st1Var = new st1(this, getParentActivity(), this, this.Ha);
        this.O3 = st1Var;
        this.m1.addView(st1Var, 17, b1f.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void u6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.u6(int, java.lang.Object[]):void");
    }

    public final float u7(n9c n9cVar) {
        float f;
        r9c r9cVar = this.g2;
        if (r9cVar != null) {
            float M = am.M(7.0f);
            float h = r9cVar.h(n9cVar);
            if (n9cVar == n9c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (am.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void u8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            t7b.o1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void u9(ca7 ca7Var, Long l, Runnable runnable) {
        o5b.v(this.currentAccount, false).k0(ca7Var, l.longValue(), runnable, false);
    }

    public final boolean ua(String str, td2 td2Var, CharacterStyle characterStyle, int i, int i2) {
        hw1 hw1Var;
        ao1 ao1Var;
        boolean z;
        hw1 hw1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.g4 != 0) {
            return false;
        }
        if (td2Var != null && (characterStyle != null || i2 != 1)) {
            hw1Var = this;
            ao1Var = new ao1(hw1Var, i, i2, characterStyle, td2Var);
        } else {
            hw1Var = this;
            ao1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (ve2.K(hw1Var.e, false) != null) {
                try {
                    if (Td == null) {
                        Td = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Ud = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Td.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (ve2.O(matcher.group(2), hw1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = zo8.g(parse);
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
                                if (ve2.c0(hw1Var.e) && i3 != hw1Var.c()) {
                                    return false;
                                }
                                hw1Var.L7 = true;
                                if (hw1Var.g4 == 2) {
                                    hw1Var.p9.k(parseInt);
                                    hw1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                hw1Var.R7 = U;
                                if (U >= 0) {
                                    hw1Var.S7 = parseInt;
                                }
                                hw1Var.ub(parseInt, i, true, 0, false, 0, num, g, ao1Var);
                                return true;
                            }
                            hw1Var2 = hw1Var;
                        } catch (Exception e) {
                            e = e;
                            lf4.g(e, true);
                            return z;
                        }
                    } else {
                        hw1Var2 = hw1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Ud.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (ve2.O(matcher2.group(2), hw1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        hw1Var2.z8 = queryParameter2;
                                        hw1Var2.b5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (ve2.O(lowerCase, hw1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (hw1Var2.g4 == 2) {
                            hw1Var2.p9.k(intValue3);
                            hw1Var2.finishFragment();
                            return true;
                        }
                        hw1Var2.ub(intValue3, i, true, 0, false, 0, null, null, ao1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                hw1 hw1Var3 = hw1Var;
                try {
                    Pattern pattern = Vd;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Vd = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != hw1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g2 = zo8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (ve2.c0(hw1Var3.e) && (f = hw1Var3.getMessagesController().j4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = hw1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    hw1Var3.L7 = true;
                    if (hw1Var3.g4 == 2) {
                        hw1Var3.p9.k(parseInt2);
                        hw1Var3.finishFragment();
                        return true;
                    }
                    hw1Var3.ub(parseInt2, i, true, 0, false, 0, num2, g2, ao1Var);
                    return true;
                } catch (Exception e4) {
                    lf4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = hw1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                qa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            hw1 hw1Var4 = hw1Var;
            hw1Var4.L7 = true;
            if (hw1Var4.g4 == 2) {
                hw1Var4.p9.k(intValue9);
                hw1Var4.finishFragment();
                return true;
            }
            hw1Var4.ub(intValue9, i, true, 0, false, 0, null, null, ao1Var);
            return true;
        }
    }

    public final void ub(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.ub(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void uc(boolean z) {
        if (this.R != null) {
            if (!am.R1() && !this.v4 && this.f == null) {
                Boolean bool = this.gc;
                if (bool == null) {
                    bool = Boolean.valueOf(ae6.e(360928));
                    this.gc = bool;
                }
                if (bool.booleanValue()) {
                    this.fc = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && uma.c()) {
                if (z == this.fc) {
                    return;
                }
                this.fc = z;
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
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new jr1(this, (byte) 3)).start();
                return;
            }
            this.fc = z;
            FrameLayout frameLayout2 = this.R;
            if (!z) {
                i = 4;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void ud(String str) {
        if (this.g4 == 7 && !TextUtils.equals(this.J3, str)) {
            e6();
            pc(true);
            this.J3 = str;
            this.I3 = str;
            e5(false);
            K5(true);
            this.f7 = 0L;
            this.C7 = false;
            pk5.a(this.currentAccount).b(this.d4).a();
            this.b4.f();
            this.a4.requestLayout();
            if (this.a4.getLayoutManager() != null) {
                this.a4.getLayoutManager().m0(0);
            }
            sd();
            this.s2.e(true, true);
            O6();
        }
    }

    public final void v5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Jc > 1000) {
            z = true;
        }
        pn1 pn1Var = this.Kc;
        am.r(pn1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        am.g3(pn1Var, j);
    }

    public final void v6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.v6(java.lang.Object[]):void");
    }

    public final x97 v7(ca7 ca7Var) {
        if (ca7Var.d1() != 0) {
            x97 x97Var = (x97) this.P6.f(ca7Var.d1());
            if (x97Var == null || (x97Var.d.size() > 1 && x97Var.d(ca7Var) != null)) {
                return x97Var;
            }
            return null;
        }
        return null;
    }

    public final void v8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, pp1 pp1Var) {
        String str4;
        obc obcVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            po1 po1Var = new po1(this, (byte) 17);
            String[] strArr = xbc.N1;
            if (parentActivity == null) {
                obcVar = null;
            } else {
                obc obcVar2 = new obc(parentActivity, str, str4, inputPeer, i2, richMessage, po1Var);
                obcVar2.J0(z);
                obcVar2.I1 = this;
                obcVar2.J1 = pp1Var;
                if (getParentActivity() != null) {
                    showDialog(obcVar2);
                }
                obcVar = obcVar2;
            }
            obcVar.n0 = false;
            N5(false);
            SharedPreferences sharedPreferences = li7.s1(this.currentAccount).Z3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Cd(true);
            }
        }
    }

    public final void v9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        ck.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void va(ca7 ca7Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = ca7Var.k.peer_id;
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
        bundle.putInt("message_id", ca7Var.M1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new hw1(bundle));
        }
    }

    public final void vb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.vb(java.lang.CharSequence, boolean):void");
    }

    public final void vc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = jh6.M0(2131752632, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752633, null);
        alertDialog$Builder.j(jh6.M0(2131745979, null), new pm1(this, (byte) 4));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        showDialog(ceVar);
    }

    public final void vd() {
        ws1 ws1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && f7() == 2666000) {
                this.H0.setText(jh6.M0(2131753868, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                dd();
                jnb jnbVar = this.s1;
                if (jnbVar != null) {
                    jnbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !ve2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!ve2.p(chat2) && !ve2.u(chat2) && !ve2.s(chat2) && !ve2.v(chat2) && !ve2.l(chat2) && !ve2.o(chat2) && !ve2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!ve2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (ve2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = jwb.Di;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, am.M(14.0f), am.M(14.0f));
                                    zo2 zo2Var = new zo2(null, mutate, am.M(-6.0f), am.M(-6.0f));
                                    int M = am.M(14.0f);
                                    int M2 = am.M(14.0f);
                                    zo2Var.e = M;
                                    zo2Var.f = M2;
                                    int M3 = am.M(14.0f);
                                    int M4 = am.M(14.0f);
                                    zo2Var.h = M3;
                                    zo2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(jh6.M0(2131753568, null)));
                                    spannableStringBuilder.setSpan(new pr4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(zo2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = jwb.i6;
                                    hxb.R(textView, jwb.g0(0, jwb.x0(null, i2, false)), null, hxb.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new vm1(this, (byte) 1));
                                } else {
                                    this.H0.setText(jh6.M0(2131749281, null));
                                }
                            } else {
                                boolean E1 = am.E1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (E1) {
                                    textView2.setText(jh6.M0(2131745247, null));
                                } else {
                                    textView2.setText(jh6.a0("SendMessageRestricted", null, 2131745248, jh6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            dd();
                            jnb jnbVar2 = this.s1;
                            if (jnbVar2 != null) {
                                jnbVar2.f();
                            }
                        }
                    }
                }
                V5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(jh6.M0(2131751088, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        gp9.r("AwaitingEncryption", null, 2131753743, new Object[]{j10.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(jh6.M0(2131751087, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                        this.a0.setFieldText("");
                        getMediaDataController().F(this.l6, this.s4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.T.setVisibility(4);
                            if (!this.inPreviewMode && !this.sb && this.g4 != 3) {
                                this.a0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    j5();
                    S4(false);
                } else {
                    this.T.setVisibility(4);
                    if (this.s1 != null && (ws1Var = this.a0) != null && ws1Var.K0()) {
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
                    am.w1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    public final void w5() {
        int u7 = (int) (u7(n9c.c) + this.U.getInputBubbleHeight() + this.w.d() + am.M(9.0f) + am.M(7.0f));
        this.Z.setFadeZoneBottom(u7);
        int b = i2f.b(am.M(36.0f) + (this.m1.getMeasuredHeight() - u7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Yd;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.db, this.A0.getMeasuredWidth(), am.M(36.0f) + ((this.A0.getMeasuredHeight() - this.eb) - u7));
    }

    public final void w6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        hw1 hw1Var;
        int i2;
        hw1 hw1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && hw1Var2.s5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    hfa hfaVar = (hfa) arrayList3.get(i3);
                    if (hfaVar.m == null && hfaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((hfa) arrayList3.get(0)).d)) {
                    gfa b = gfa.b(((hfa) arrayList3.get(0)).d, hw1Var2.l6, hw1Var2.F5, hw1Var2.m4, null, false, ((hfa) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = hw1Var2.Y6();
                    ifa.B(hw1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                hfa hfaVar2 = (hfa) arrayList3.get(i4);
                if (hfaVar2.m != null && hfaVar2.k == null) {
                    k5 accountInstance = hw1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = hfaVar2.m;
                    HashMap hashMap = hfaVar2.n;
                    int i5 = i4;
                    ifa.R(i, hw1Var2.l6, 0L, hw1Var2.k7(), accountInstance, hw1Var2.D5, hw1Var2.F5, hw1Var2.m4, hw1Var2.Y6(), hashMap, botInlineResult, null, hw1Var2, z);
                    arrayList2 = arrayList;
                    hw1Var = hw1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    hw1Var = hw1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                hw1Var2 = hw1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            hw1 hw1Var3 = hw1Var2;
            if (!arrayList4.isEmpty()) {
                hw1Var3.G6(((hfa) arrayList4.get(0)).d, ((hfa) arrayList4.get(0)).i);
                ifa.W(hw1Var3.getAccountInstance(), arrayList4, hw1Var3.l6, hw1Var3.F5, hw1Var3.m4, null, hw1Var3.D5, false, true, hw1Var3.H5, null, z, i, 0, ((hfa) arrayList4.get(0)).t, null, hw1Var3.Y6(), 0L, false, 0L, hw1Var3.k7(), hw1Var3.y5, null, false);
                F4();
                if (i != 0) {
                    int i6 = this.h4;
                    if (i6 == -1) {
                        this.h4 = 0;
                        i6 = 0;
                    }
                    this.h4 = arrayList.size() + i6;
                    pd(true);
                }
            }
        }
    }

    public final float w7(td2 td2Var, float f) {
        int[] iArr = this.ic;
        td2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void w8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, pp1 pp1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            xbc.L0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, pp1Var, new po1(this, (byte) 16)).n0 = false;
            N5(false);
            SharedPreferences sharedPreferences = li7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Cd(true);
            }
        }
    }

    public final void w9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        ru7 f = ru7.f(this.currentAccount);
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
        f.k(ru7.v, arrayList, valueOf, bool, bool);
    }

    public final void wa(ca7 ca7Var) {
        if (rjc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = ca7Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                k(messageFwdHeader.saved_from_msg_id, ca7Var.f1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = ca7Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", ca7Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new hw1(bundle));
        }
    }

    public final void wb(TLRPC.Chat chat, TLRPC.User user) {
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
                String M0 = jh6.M0(2131745422, null);
                SpannableString spannableString = new SpannableString(ah4.y(M0, " ", str));
                spannableString.setSpan(new pr4(jwb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                rx6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void wc() {
        String str;
        if (this.Ic != null) {
            return;
        }
        if (this.F5 != null) {
            str = getMessagesController().c1(this.F5.S1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = jh6.M0(2131743385, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = am.V2(jh6.a0(null, null, 2131743386, str));
        alertDialog$Builder.j(jh6.M0(2131751294, null), new pm1(this, (byte) 14));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new pm1(this, (byte) 15));
        ceVar.setOnDismissListener(new sm1(this, (byte) 7));
        this.Ic = alertDialog$Builder.o();
    }

    public final void wd() {
        boolean z;
        int i;
        int i2;
        u97 u97Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<ca7> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    ca7 ca7Var = (ca7) sparseArrayArr[i4].valueAt(i5);
                    if (ca7Var.A2()) {
                        x97 v7 = v7(ca7Var);
                        if (v7 != null) {
                            u97Var = v7.d(ca7Var);
                        } else {
                            u97Var = null;
                        }
                        if (u97Var != null) {
                            if (!u97Var.h) {
                            }
                        }
                    }
                    arrayList.add(ca7Var);
                }
            }
            nt1 nt1Var = this.Zb;
            if (nt1Var != null) {
                nt1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Zb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                nt1 nt1Var2 = this.Zb;
                if (isEmpty) {
                    i2 = 2131745528;
                } else {
                    i2 = 2131745527;
                }
                nt1Var2.setHint(jh6.M0(i2, null));
                am.g3(new wz(this, (byte) 4), 120L);
            } else {
                z = !ec9.f(arrayList).isEmpty();
            }
            t7 i6 = this.actionBar.u(null).i(28);
            if (i6 != null) {
                if (z) {
                    i = 2131231906;
                } else {
                    i = 2131231908;
                }
                ca9 ca9Var = i6.y;
                if (ca9Var != null && i6.E != i) {
                    i6.E = i;
                    am.O3(ca9Var, i);
                }
            }
        }
        if (this.Ba != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                arrayList2.add((ca7) sparseArray.valueAt(i7));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                arrayList2.add((ca7) sparseArray2.valueAt(i8));
            }
            this.Ba.setSelectedMessages(arrayList2);
        }
    }

    public final void x5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.Id.e) * (1.0f - this.actionBar.getActionModeFactor());
            float U1 = am.U1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(U1);
            this.p1.setScaleY(U1);
            this.p1.setAlpha(actionModeFactor);
            as1 as1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            as1Var.setVisibility(i);
        }
    }

    public final void x6(View view) {
        y6(view, false);
    }

    public final float x7(td2 td2Var, float f) {
        int[] iArr = this.ic;
        td2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void x8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, pp1 pp1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            xbc.L0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, pp1Var, new po1(this, (byte) 19)).n0 = false;
            N5(false);
            SharedPreferences sharedPreferences = li7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Cd(true);
            }
        }
    }

    public final void x9() {
        if (!r5(this.a0.getSendButton())) {
            if (getMediaController().I(this.v5)) {
                getMediaController().l(true, true, false, false);
            }
            TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = new TLRPC.TL_messages_sendScheduledMessages();
            tL_messages_sendScheduledMessages.peer = getMessagesController().j1(this.l6);
            if (this.w5 != null) {
                for (int i = 0; i < this.w5.d.size(); i++) {
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((ca7) this.w5.d.get(i)).f1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.f1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new jm(this, tL_messages_sendScheduledMessages, (byte) 15));
        }
    }

    public final boolean xa(td2 td2Var, ca7 ca7Var) {
        td2 td2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        en m;
        Bitmap m2;
        if (td2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof td2) {
                    td2Var2 = (td2) childAt;
                    if (td2Var2.getMessageObject().T(ca7Var)) {
                        break;
                    }
                }
            }
        }
        td2Var2 = td2Var;
        if (ca7.L4(ca7Var.k)) {
            Fb(ca7Var, true);
        }
        if (ca7.L4(ca7Var.k) && !ca7Var.E2(true) && uma.w0 && ca7Var.B() && !fi3.B(ca7.B0(ca7Var.k)) && !ca7Var.z0 && !ca7Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gf4 fileLoader = getFileLoader();
            TLRPC.Document F0 = ca7Var.F0();
            fileLoader.getClass();
            gf4.K.b(new d13(fileLoader, F0, ca7Var, (byte) 25));
        }
        PhotoViewer.r0().T1(null, this, this.Ha);
        ca7 ca7Var2 = MediaController.y().v0;
        if (td2Var2 != null && ca7Var2 != null && ca7.L4(ca7Var2.k)) {
            getFileLoader().e0(ca7Var2.F0(), false);
            if (ca7Var2.T(ca7Var) && (m = td2Var2.getPhotoImage().m()) != null && this.N8 != null && this.K8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.N8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
            }
            MediaController.y().l(true, true, false, ca7Var2.T(ca7Var));
        }
        if (this.g4 == 1 && (ca7.L4(ca7Var.k) || ca7Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                ca7 ca7Var3 = (ca7) this.M6.get(i2);
                if (ca7.L4(ca7Var3.k) || ca7Var3.D == 1) {
                    arrayList.add(0, ca7Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(ca7Var), this.l6, 0L, c(), this.jb);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (ca7Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(ca7Var, this, j, j2, j3, this.jb);
            if (!l1 && z) {
                getFileLoader().g(ca7Var.F0());
            }
        }
        H7(false);
        MediaController.y().w0 = null;
        return l1;
    }

    public final void xb(View view, ca7 ca7Var, ec9 ec9Var, View view2, float f, float f2, sc9 sc9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        sc9 sc9Var2;
        String str;
        TLRPC.Document e;
        ca7 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        rg0 rg0Var;
        r3b r3bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!X7() && ca7Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (sc9Var != null && sc9Var.a) {
                N5(true);
                if (view == null) {
                    rg0Var = M6(ca7Var.f1(), true);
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
                    TLRPC.Message message2 = ca7Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -h5b.b(ca7Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        m41 b0 = m41.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624224, 36, am.V2(jh6.a0(null, null, 2131744608, str2))).k(true);
                        return;
                    }
                    m5b m5bVar = o5b.v(this.currentAccount, false).B;
                    if (m5bVar != null) {
                        m5bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    k8b k8bVar = new k8b(parentActivity, i3, j2, this, ca7Var, arrayList, z6, false, 0L, this.Ha);
                    ca7Var.f1();
                    k8bVar.L1 = this;
                    k8bVar.M1 = rg0Var;
                    k8bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -h5b.b(ca7Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    m41 b02 = m41.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624224, 36, am.V2(jh6.a0(null, null, 2131744608, str2))).k(true);
                    return;
                }
                m5b c0 = o5b.v(this.currentAccount, false).c0(ca7Var, this, 1L, true, true, null);
                if (c0 != null && (rg0Var instanceof rg0)) {
                    if (this.yd == null) {
                        this.yd = new r3b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        r3bVar = null;
                    } else {
                        ViewParent parent = this.yd.getParent();
                        r3b r3bVar2 = this.yd;
                        if (parent != layoutContainer) {
                            am.E2(r3bVar2);
                            layoutContainer.addView(this.yd, b1f.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(r3bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.yd.bringToFront();
                        }
                        r3bVar = this.yd;
                    }
                    r3bVar.setMessageCell((rg0) rg0Var);
                    c0.o = r3bVar;
                    r3bVar.J = false;
                    r3bVar.b(1.0f, null);
                    rg0Var.getLocationInWindow(new int[2]);
                    r3bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (rg0Var instanceof td2) {
                        i = ((td2) rg0Var).V;
                    } else {
                        i = 0;
                    }
                    r3bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = ca7Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new os8((e) this, 24, true).show();
            } else {
                if (ca7Var.x2() && sc9Var != null) {
                    for (int i4 = 0; i4 < ca7Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = ca7Var.k.reactions.results.get(i4);
                        if (sc9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !ve2.V(chat) && !ve2.w(26, this.e)) {
                    ku2.u(null, 2131745241, m41.b0(this), 2131624007, 36);
                    return;
                }
                oc9.b(false);
                int size = ca7Var.y0().size();
                boolean J5 = ca7Var.J5(sc9Var, z2);
                int f1 = ca7Var.f1();
                long d1 = ca7Var.d1();
                vn6 vn6Var = this.P6;
                if (vn6Var.f(d1) != null && (b = ((x97) vn6Var.f(ca7Var.d1())).b(9)) != null) {
                    f1 = b.f1();
                }
                int i5 = f1;
                if (J5) {
                    rg0 M6 = M6(i5, true);
                    if (!uma.r1 && M6 != null && sc9Var != null && !getUserConfig().p() && size == 1) {
                        uma.B(true);
                        long j4 = sc9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i7).r.get(sc9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = pm.e(i7, j4);
                        }
                        if (e != null) {
                            e41 q = m41.b0(this).q(e, jh6.M0(2131752177, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (ec9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        oc9.d(this, ec9Var, M6, view2, f, f2, sc9Var, i8, i2);
                    }
                }
                if (J5 && sc9Var != null && (str = sc9Var.f) != null) {
                    am.j2(jh6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(ca7Var.y0());
                ifa sendMessagesHelper = getSendMessagesHelper();
                if (J5) {
                    sc9Var2 = sc9Var;
                } else {
                    sc9Var2 = null;
                }
                ir1 ir1Var = new ir1(this, z4, z, i5, J5, ec9Var, f, f2, sc9Var, ca7Var);
                this.kd = ir1Var;
                sendMessagesHelper.r0(ca7Var, arrayList2, sc9Var2, z2, z3, this, ir1Var);
                if (z || z4) {
                    bd(ca7Var, true);
                    this.kd.run();
                }
                if (!z4) {
                    am.g3(this.kd, 50L);
                }
            }
        }
    }

    public final void xc(View view, CharSequence charSequence, boolean z) {
        xl5 xl5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((xl5Var = this.B2) != null && xl5Var.W)) {
                this.B2.u(am.V2(jh6.a0("SlowModeHint", null, 2131744961, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void xd() {
        c12 c12Var;
        r6 r6Var;
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            if (this.g4 != 1 && !this.v4 && !g8()) {
                c12Var = null;
            } else {
                c12Var = this.y1;
            }
            ws1Var.setSideButtonsForAttach(c12Var);
            boolean g8 = g8();
            if (this.Wb != g8) {
                this.Wb = g8;
                t7 t7Var = this.j0;
                if ((t7Var != null && t7Var.getVisibility() == 0) || ((r6Var = this.g0) != null && r6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.C()) {
                        if (this.a0.K0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !g8()) {
                            r6 r6Var2 = this.g0;
                            if (r6Var2 != null) {
                                r6Var2.e(0);
                            }
                            t7 t7Var2 = this.j0;
                            if (t7Var2 != null) {
                                t7Var2.setVisibility(8);
                            }
                            xs2 xs2Var = this.f0;
                            if (xs2Var != null) {
                                xs2Var.b(true);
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
                            xs2 xs2Var2 = this.f0;
                            if (xs2Var2 != null) {
                                xs2Var2.b(false);
                            }
                        }
                        as1 as1Var = this.p1;
                        if (as1Var != null) {
                            as1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    public final xl5 y4(float f, int i, int i2, boolean z) {
        long j;
        xl5 xl5Var = new xl5(getParentActivity(), i);
        xl5Var.q(true);
        xl5Var.h = am.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        xl5Var.d = j;
        xl5Var.U = true;
        xl5Var.e = true;
        xl5Var.j(z);
        xl5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        xl5Var.v0 = am.M(4.0f);
        xl5Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        xl5Var.l(this.L);
        FrameLayout.LayoutParams e = b1f.e(-1, 150, 55);
        vu1 vu1Var = this.m1;
        if (i2 >= 0) {
            vu1Var.addView(xl5Var, i2, e);
            return xl5Var;
        }
        vu1Var.addView(xl5Var, e);
        return xl5Var;
    }

    public final void y5() {
        boolean z;
        rs1 rs1Var;
        if (this.Ga != null) {
            return;
        }
        int i = 0;
        if (this.Hd.e >= 1.0f && ((rs1Var = this.F1) == null || rs1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        yua yuaVar = this.m1.M;
        if (!z) {
            i = 4;
        }
        yuaVar.setVisibility(i);
    }

    public final void y6(View view, boolean z) {
        boolean z2;
        Pb(view);
        if (view != this.y1) {
            z2 = true;
        } else {
            z2 = false;
        }
        z6(z, z2, 0.2f);
    }

    public final void y7(boolean z) {
        int i;
        int i2;
        if (this.g4 == 7) {
            pk5 a = pk5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            ok5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                ru7.f(a.a).k(ru7.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((ca7) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        rx6 mediaDataController = getMediaDataController();
        long j = this.l6;
        long j2 = this.d7;
        int i6 = this.classGuid;
        boolean z2 = this.tb;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.a2(null, j, j2, i6, i, this.s4, false, this.D3, this.E3, true, this.F3);
        pc(false);
    }

    public final void y8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (ve2.j(chat) && !this.e.monoforum) {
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
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ha, getParentActivity());
                String M0 = jh6.M0(2131743416, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131743417, null);
                alertDialog$Builder.j(jh6.M0(2131743418, null), new pm1(this, (byte) 23));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                showDialog(ceVar);
            } else if (!this.V4.isEmpty()) {
                li7.s1(this.currentAccount).Z3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                jd(0, true);
            }
        }
    }

    public final void y9(x97 x97Var, ca7 ca7Var, int i, int i2) {
        if (x97Var != null) {
            ArrayList arrayList = x97Var.d;
            if (!arrayList.isEmpty()) {
                ifa.B(this.currentAccount).t((ca7) arrayList.get(0), this, i, i2);
                return;
            }
        }
        ifa.B(this.currentAccount).t(ca7Var, this, i, i2);
    }

    public final void ya(boolean z) {
        iq5 iq5Var;
        int i;
        if (getParentActivity() != null && (iq5Var = this.parentLayout) != null && iq5Var.getLastFragment() == this && !this.V4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            hw1 hw1Var = new hw1(bundle);
            hw1Var.V4 = new ArrayList(this.V4);
            hw1Var.X4 = new HashMap(this.X4);
            int size = this.V4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.V4.get(i2);
                ca7 ca7Var = (ca7) this.X4.get(num);
                ca7 ca7Var2 = (ca7) this.G6[0].get(num.intValue());
                if (ca7Var == null) {
                    ca7Var = ca7Var2;
                } else if (ca7Var2 != null) {
                    ca7Var.z0 = ca7Var2.z0;
                    ca7Var.y0 = ca7Var2.y0;
                }
                if (ca7Var != null) {
                    hw1Var.X4.put(num, ca7Var);
                    hw1Var.kd();
                }
            }
            hw1Var.d5 = this.d5;
            if (this.x4) {
                i = this.V4.size();
            } else {
                i = this.e5;
            }
            hw1Var.e5 = i;
            hw1Var.g5 = this.g5;
            hw1Var.t8 = this.t8;
            hw1Var.s8 = this.s8;
            hw1Var.p9 = new xt1(this, hw1Var);
            if (z) {
                presentFragmentAsPreview(hw1Var);
                q5();
                return;
            }
            presentFragment(hw1Var, false);
        }
    }

    public final void yb() {
        x27[] x27VarArr;
        kw1 kw1Var;
        jw1 jw1Var;
        yua yuaVar;
        sw1[] sw1VarArr;
        fw1 fw1Var = this.Ha;
        if (fw1Var != null) {
            fw1Var.t();
        }
        ur1 ur1Var = this.y;
        if (ur1Var != null) {
            ur1Var.d();
        }
        ur1 ur1Var2 = this.x;
        if (ur1Var2 != null) {
            ur1Var2.d();
        }
        ur1 ur1Var3 = this.E;
        if (ur1Var3 != null) {
            ur1Var3.d();
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.updateColors();
        }
        o51 o51Var = this.Y1;
        if (o51Var != null) {
            o51Var.O();
        }
        fs1 fs1Var = this.A0;
        if (fs1Var != null) {
            int childCount = fs1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof td2) {
                    ((td2) childAt).C0(0);
                } else if (childAt instanceof mm1) {
                    ((mm1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.i9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.i9.getContentView();
            int themedColor = getThemedColor(jwb.G8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        yl8 yl8Var = this.O2;
        if (yl8Var != null) {
            yl8Var.d();
        }
        xs1 xs1Var = this.b0;
        if (xs1Var != null && xs1Var.getEditView() != null) {
            for (sw1 sw1Var : this.b0.getEditView().a) {
                if (sw1Var != null) {
                    sw1Var.d();
                }
            }
        }
        t7 t7Var = this.j0;
        if (t7Var != null) {
            t7Var.V();
        }
        qs1 qs1Var = this.m2;
        if (qs1Var != null) {
            qs1Var.updateColors();
        }
        as1 as1Var = this.p1;
        if (as1Var != null) {
            as1Var.updateColors();
        }
        vu1 vu1Var = this.m1;
        if (vu1Var != null && (yuaVar = vu1Var.M) != null) {
            yuaVar.invalidate();
        }
        d12 d12Var = this.b1;
        if (d12Var != null) {
            rm0 rm0Var = d12Var.s;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            jwb.x0(null, jwb.d6, false);
            d12Var.invalidate();
        }
        jnb jnbVar = this.s1;
        if (jnbVar != null) {
            jnbVar.updateColors();
        }
        as1 as1Var2 = this.p1;
        if (as1Var2 != null && as1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        wb2 wb2Var = this.U;
        if (wb2Var != null) {
            wb2Var.updateColors();
        }
        c12 c12Var = this.y1;
        if (c12Var != null) {
            for (x27 x27Var : c12Var.e) {
                if (x27Var != null && (jw1Var = (kw1Var = (kw1) x27Var.b).b) != null) {
                    jw1Var.updateColors();
                    kw1Var.invalidate();
                }
            }
        }
        at1 at1Var = this.d1;
        if (at1Var != null) {
            at1Var.updateColors();
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((rm0) it.next()).updateColors();
        }
        this.m1.invalidate();
        Iterator it2 = this.F.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void yc(pc7 pc7Var) {
        if (this.H5 == null) {
            return;
        }
        new oc7(getParentActivity(), this.currentAccount, this.l6, pc7Var, this, getResourceProvider(), 0, new qm1(this, (byte) 8)).show();
    }

    public final void yd(boolean z, boolean z2) {
        boolean z3;
        ca7 ca7Var;
        ixc ixcVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof mm1) {
                        mm1 mm1Var = (mm1) childAt;
                        ca7 messageObject = mm1Var.getMessageObject();
                        if (this.e8 != Integer.MAX_VALUE && messageObject != null && messageObject.f1() == this.e8 && mm1Var.S()) {
                            kxc kxcVar = mm1Var.I0;
                            if (!kxcVar.h0 && (kxcVar.e0 == 0 || (ixcVar = kxcVar.d0) == null || ixcVar.c())) {
                                kxcVar.e();
                                ixc ixcVar2 = kxcVar.d0;
                                ixcVar2.v = 600L;
                                ixcVar2.b = -1L;
                                ixcVar2.c = -1L;
                                kxcVar.e0 = SystemClock.elapsedRealtime();
                                kxcVar.f0 = false;
                                kxcVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof td2) {
                        td2 td2Var = (td2) childAt;
                        ca7 messageObject2 = td2Var.getMessageObject();
                        if (this.K8 != null && ((messageObject2.h4() || ca7.L4(messageObject2.k)) && !messageObject2.T4() && MediaController.y().I(messageObject2))) {
                            ImageReceiver photoImage = td2Var.getPhotoImage();
                            this.K8.setTranslationX(td2Var.getX() + photoImage.L0);
                            this.K8.setTranslationY((this.A0.getY() + ((td2Var.getY() + td2Var.getPaddingTop()) + photoImage.M0)) - this.K8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K8.getLayoutParams();
                            boolean h4 = messageObject2.h4();
                            zs1 zs1Var = this.K8;
                            if (h4) {
                                zs1Var.setTag(2131296593, null);
                                if (layoutParams.width != am.e3(f8(), U7()) || layoutParams.height != am.e3(f8(), U7())) {
                                    int e3 = am.e3(f8(), U7());
                                    layoutParams.height = e3;
                                    layoutParams.width = e3;
                                    this.M8.setResizeMode(0);
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                float e32 = (am.e3(f8(), U7()) + (am.x << 1)) / am.e3(f8(), U7());
                                float e33 = td2Var.getPhotoImage().N0 / am.e3(f8(), U7());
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
                                zs1Var.setTag(2131296593, photoImage);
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
            if (z && this.K8 != null && (ca7Var = MediaController.y().v0) != null && ca7Var.T == 0) {
                if (!z3) {
                    if (this.B3 && ca7.L4(ca7Var.k)) {
                        MediaController.y().l(true, true, false, false);
                        return;
                    }
                    this.K8.setTranslationY((-am.e3(f8(), U7())) - 100);
                    this.fragmentView.invalidate();
                    if (ca7Var.h4() || ca7.L4(ca7Var.k)) {
                        if (!this.B3 && MediaController.y().I0 == null) {
                            if (z2) {
                                k(ca7Var.f1(), 0, false, 0, true, 0);
                                return;
                            }
                            return;
                        }
                        MediaController.y().j0(false);
                        return;
                    }
                    return;
                }
                MediaController.y().j0(true);
                if (!ca7Var.h4() && !this.O8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    @Override
    public final boolean z() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void z4(ca7 ca7Var, Integer num) {
        ca7 ca7Var2 = ca7Var.C;
        if (ca7Var2 != null) {
            int f1 = ca7Var2.f1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(f1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(f1, arrayList);
            }
            int f12 = ca7Var.f1();
            if (!arrayList.contains(Integer.valueOf(f12))) {
                arrayList.add(Integer.valueOf(f12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void z5() {
        float f;
        yy1 yy1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + am.M(15.0f) + u7(n9c.c) + this.w.d();
        ws1 ws1Var = this.a0;
        if (ws1Var != null && (yy1Var = ws1Var.n0) != null) {
            yy1Var.setTranslationY(-inputBubbleHeight);
        }
        os1 os1Var = this.X1;
        if (os1Var != null) {
            if (os1Var.g()) {
                f = am.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            os1Var.setTranslationY(f);
        }
    }

    public final void z6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        c12 c12Var;
        td2 td2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.b9;
        if (view instanceof td2) {
            td2 td2Var2 = (td2) view;
            td2Var2.setInvalidatesParent(z3);
            if (z3) {
                jb(td2Var2);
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
            ValueAnimator valueAnimator = this.jd;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                a2a.d(new zm1(this, (byte) 1));
            }
        } else {
            float f3 = this.Z8;
            this.d9 = f3 / max;
            this.a9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new zn1(this, max, (byte) 0));
        if ((!z3 || z2) && (c12Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(c12Var, property, f2));
        }
        this.h9.playTogether(arrayList);
        this.h9.setInterpolator(r63.h);
        this.h9.setDuration(320L);
        View view2 = this.b9;
        if (view2 instanceof td2) {
            td2Var = (td2) view2;
        } else {
            td2Var = null;
        }
        this.h9.addListener(new mx(this, z3, td2Var, (byte) 1));
        if (this.b9 != null && this.c9 <= 0.0f) {
            Pb(null);
        }
        this.h9.start();
    }

    public final void z7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.z7():void");
    }

    public final void z8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.dd) {
                this.dd = true;
                li7 messagesController = getMessagesController();
                long j = this.l6;
                zm1 zm1Var = new zm1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    zm1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new de7(messagesController, j, zm1Var, (byte) 9));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.b2) {
            getMessagesController().b(0, 0, this.l6);
            j6();
            this.N3.j(23, this.l6, null);
            SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            Cd(false);
            pw7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = pw7.p(j2, c, false);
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
                vn6 vn6Var = new vn6();
                while (true) {
                    int size = this.s8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.s8;
                    if (i < size) {
                        vn6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        yy5 yy5Var = new yy5(getParentActivity(), this.currentAccount, vn6Var, this.s8.id, this, this.Ha);
                        yy5Var.b2 = new pm1(this, (byte) 19);
                        yy5Var.show();
                        return;
                    }
                }
            }
        } else if (this.a2.getTag() != null) {
            Ub(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            gw2 gw2Var = new gw2(bundle);
            gw2Var.P = new pm1(this, (byte) 20);
            presentFragment(gw2Var);
        }
    }

    public final void z9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            vn6 vn6Var = new vn6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ca7(this.currentAccount, tL_message, false, false));
            vn6Var.k(fi3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(vn6Var, new ek1(vn6Var, pVar, (byte) 17), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void za(long j) {
        int i;
        boolean z;
        a1a a1aVar;
        if (j != f7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            lb();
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
                b1a F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        a1aVar = (a1a) arrayList.get(i2);
                        if (a1aVar.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        a1aVar = null;
                        break;
                    }
                }
                if (a1aVar != null && !a1aVar.i) {
                    F1.f(c, null);
                }
            }
            O6();
            zd(true);
            as1 as1Var = this.p1;
            if (as1Var != null) {
                as1Var.n(true);
                this.p1.b();
            }
            s8c s8cVar = this.n0;
            if (s8cVar != null) {
                s8cVar.setCurrentTopic(j);
                s8c s8cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                s8cVar2.setMenuAvailable(z);
            }
            Cd(true);
            Rc(true);
            F7(true);
            E7(true);
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.M0(false);
                this.a0.w2(true);
            }
            I4(true, true);
            yv1 yv1Var = this.wd;
            if (yv1Var != null && this.actionBar.o0) {
                yv1Var.k(null);
            }
        }
    }

    public final void zb(TLRPC.Document document) {
        String V;
        if (document == null || (V = ca7.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        gfa b = gfa.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = Y6();
        ifa.B(this.currentAccount).q0(b);
        F4();
    }

    public final void zc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Zb == null) {
            nt1 nt1Var = new nt1(this, this, getParentActivity(), this.currentAccount, this.Ha);
            this.Zb = nt1Var;
            nt1Var.setPadding(am.M(4.0f), am.M(24.0f), am.M(4.0f), am.M(0.0f));
            this.Zb.setDelegate(new ot1(this));
            this.Zb.setTop(true);
            int i2 = 0;
            this.Zb.setClipChildren(false);
            this.Zb.setClipToPadding(false);
            this.Zb.setVisibility(0);
            nt1 nt1Var2 = this.Zb;
            if (nt1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745528;
            } else {
                i = 2131745527;
            }
            nt1Var2.setHint(jh6.M0(i, null));
            this.m1.addView(this.Zb, b1f.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Zb.m(null, null, true);
            this.Zb.setTranslationY(-am.M(12.0f));
            this.Zb.setScaleY(0.4f);
            this.Zb.setScaleX(0.4f);
            this.Zb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(r63.h).start();
            wd();
            nt1 nt1Var3 = this.Zb;
            float f = this.V9;
            ht1 ht1Var = this.D1;
            if (ht1Var != null) {
                i2 = ht1Var.getCurrentHeight();
            }
            nt1Var3.setTranslationY(f + i2);
        }
    }

    public final void zd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw1.zd(boolean):void");
    }

    @Override
    public final void T() {
    }

    public void la(boolean z) {
    }
}
