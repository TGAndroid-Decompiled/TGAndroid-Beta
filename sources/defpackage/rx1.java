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
import android.view.animation.AnimationUtils;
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
import java.util.TimeZone;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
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
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.telegram.ui.p;
public class rx1 extends e implements a38, tp3, tp6, p62, j22, tt4, m36, ag4 {
    public static int Yd = 22;
    public static float Zd = 1.4f;
    public static int ae = 10;
    public static Pattern be;
    public static Pattern ce;
    public static Pattern de;
    public static final int[] ee = {e38.x, e38.y, e38.z, e38.A, e38.b0, e38.E0, e38.v0, e38.Y0, e38.g1, e38.V1, e38.F, e38.s, e38.W, e38.G0, e38.H0, e38.I4, e38.m3, e38.y4, e38.K};
    public static boolean fe = false;
    public static final int[] ge = {1, 1, 1, 2, 2, 3, 4, 6};
    public static final int[] he = {3, 4, 5, 7, 9};
    public static final Rect ie = new Rect();
    public r7 A0;
    public r7 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public vh7 A5;
    public int A6;
    public LinearGradient A7;
    public aa9 A8;
    public int A9;
    public boolean Aa;
    public long Ab;
    public int Ac;
    public long Ad;
    public ClippingImageView B0;
    public pg2 B1;
    public ns5 B2;
    public float B3;
    public boolean B4;
    public qh7 B5;
    public int B6;
    public boolean B7;
    public r99 B8;
    public boolean B9;
    public boolean Ba;
    public i20 Bb;
    public int Bc;
    public TLRPC.TL_messages_discussionMessage Bd;
    public xqd C0;
    public u22 C1;
    public boolean C2;
    public boolean C3;
    public boolean C4;
    public zh7 C5;
    public int C6;
    public boolean C7;
    public final fv6 C8;
    public boolean C9;
    public rx1 Ca;
    public q51 Cb;
    public boolean Cc;
    public TLRPC.messages_Messages Cd;
    public kb5 D0;
    public boolean D1;
    public ns5 D2;
    public boolean D3;
    public boolean D4;
    public kk7 D5;
    public int D6;
    public byte D7;
    public String D8;
    public fw1 D9;
    public float Da;
    public boolean Db;
    public boolean Dc;
    public boolean Dd;
    public pt1 E0;
    public int E1;
    public ns5 E2;
    public boolean E3;
    public int E4;
    public vh7 E5;
    public final ArrayList E6;
    public boolean E7;
    public long E8;
    public View E9;
    public AnimatorSet Ea;
    public boolean Eb;
    public boolean Ec;
    public ix1 Ed;
    public rt1 F0;
    public int F1;
    public ns5 F2;
    public boolean F3;
    public int F4;
    public qh7 F5;
    public boolean F6;
    public boolean F7;
    public String F8;
    public boolean F9;
    public final zr1 Fa;
    public boolean Fb;
    public int Fc;
    public bx1 Fd;
    public st1 G0;
    public q51 G1;
    public ns5 G2;
    public boolean G3;
    public int G4;
    public qh7 G5;
    public int G6;
    public int G7;
    public boolean G8;
    public boolean G9;
    public yi9 Ga;
    public String Gb;
    public int Gc;
    public ueb Gd;
    public et1 H;
    public zv1 H0;
    public pu1 H1;
    public ns5 H2;
    public TLRPC.User H3;
    public po1 H4;
    public vh7 H5;
    public int H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public ai2 Ha;
    public String Hb;
    public int Hc;
    public boolean Hd;
    public et1 I;
    public ju1 I0;
    public cu1 I1;
    public wf2 I2;
    public TLRPC.Chat I3;
    public final SparseArray I4;
    public gx1 I5;
    public int I6;
    public boolean I7;
    public String I8;
    public float I9;
    public iga Ia;
    public boolean Ib;
    public CharacterStyle Ic;
    public boolean Id;
    public final bq9 J;
    public boolean J0;
    public zt1 J1;
    public int J2;
    public jm9 J3;
    public final ArrayList J4;
    public boolean J5;
    public boolean J6;
    public boolean J7;
    public String J8;
    public float J9;
    public boolean Ja;
    public final ro1 Jb;
    public String Jc;
    public float Jd;
    public final bq9 K;
    public pj6 K0;
    public byte K1;
    public int K2;
    public boolean K3;
    public final ArrayList K4;
    public vh7 K5;
    public final ArrayList K6;
    public int K7;
    public vh7 K8;
    public VelocityTracker K9;
    public ti2 Ka;
    public vh7 Kb;
    public f31 Kc;
    public float Kd;
    public final kx3 L;
    public TextView L0;
    public boolean L1;
    public ns5 L2;
    public boolean L3;
    public int L4;
    public int L5;
    public final SparseArray[] L6;
    public int L7;
    public vh7 L8;
    public boolean L9;
    public px1 La;
    public boolean Lb;
    public boolean Lc;
    public final bp0 Ld;
    public final int M;
    public vz0 M0;
    public yq5 M1;
    public ns5 M2;
    public String M3;
    public boolean M4;
    public vh7 M5;
    public final SparseArray M6;
    public boolean M7;
    public int M8;
    public boolean M9;
    public rx1 Ma;
    public boolean Mb;
    public b10 Mc;
    public final bp0 Md;
    public final fb5 N;
    public RadialProgressView N0;
    public df N1;
    public ns5 N2;
    public String N3;
    public boolean N4;
    public boolean N5;
    public final SparseArray N6;
    public ro1 N7;
    public boolean N8;
    public iv1 N9;
    public px1 Na;
    public int Nb;
    public boolean Nc;
    public final bp0 Nd;
    public final fb5 O;
    public int O0;
    public ns5 O1;
    public nte O2;
    public int O3;
    public int O4;
    public boolean O5;
    public final HashMap O6;
    public String O7;
    public boolean O8;
    public boolean O9;
    public o22 Oa;
    public int Ob;
    public boolean Oc;
    public final bp0 Od;
    public go0 P;
    public int P0;
    public ns5 P1;
    public View P2;
    public int P3;
    public final ArrayList P4;
    public boolean P5;
    public final SparseArray P6;
    public boolean P7;
    public String P8;
    public float P9;
    public final gg2 Pa;
    public int Pb;
    public final RectF Pc;
    public final bp0 Pd;
    public go0 Q;
    public int Q0;
    public ns5 Q1;
    public cv1 Q2;
    public int Q3;
    public final HashMap Q4;
    public boolean Q5;
    public final fv6 Q6;
    public boolean Q7;
    public hu1 Q8;
    public xt1 Q9;
    public TLRPC.TL_channels_sendAsPeers Qa;
    public boolean Qb;
    public df Qc;
    public final bp0 Qd;
    public final gb5 R;
    public int R0;
    public ns5 R1;
    public ya1 R2;
    public UndoView R3;
    public vh7 R4;
    public int R5;
    public final ArrayList R6;
    public int R7;
    public wf2 R8;
    public wf2 R9;
    public TL_account.resolvedBusinessChatLinks Ra;
    public k11 Rb;
    public long Rc;
    public final bp0 Rd;
    public go0 S;
    public int S0;
    public ns5 S1;
    public cv8 S2;
    public bv1 S3;
    public int S4;
    public boolean S5;
    public final SparseArray S6;
    public int S7;
    public gz S8;
    public hs4 S9;
    public boolean Sa;
    public qi4 Sb;
    public final ro1 Sc;
    public final bsh Sd;
    public df T;
    public Drawable T0;
    public ns5 T1;
    public boolean T2;
    public q51 T3;
    public int T4;
    public TLRPC.PhotoSize T5;
    public final fv6 T6;
    public int T7;
    public g6a T8;
    public boolean T9;
    public boolean Ta;
    public t5f Tb;
    public int Tc;
    public final Rect Td;
    public boolean U;
    public Drawable U0;
    public ov1 U1;
    public final vg0[] U2;
    public boolean U3;
    public final ArrayList U4;
    public TLRPC.PhotoSize U5;
    public final fv6 U6;
    public int U7;
    public TextureView U8;
    public boolean U9;
    public float Ua;
    public boolean Ub;
    public boolean Uc;
    public final List Ud;
    public FrameLayout V;
    public Drawable V0;
    public float V1;
    public final qx1[] V2;
    public int V3;
    public ro1 V4;
    public TLObject V5;
    public final int[] V6;
    public int V7;
    public boolean V8;
    public ValueAnimator V9;
    public final tu0 Va;
    public int Vb;
    public Pattern Vc;
    public boolean Vd;
    public dd W;
    public boolean W0;
    public opc W1;
    public final i5b[] W2;
    public boolean W3;
    public boolean W4;
    public int W5;
    public final int[] W6;
    public int W7;
    private Path W8;
    public ValueAnimator W9;
    public final su1 Wa;
    public int Wb;
    public vh7 Wc;
    public tx8 Wd;
    public hu1 X;
    public int X0;
    public uj1 X1;
    public final fx1[] X2;
    public x94 X3;
    public boolean X4;
    public boolean X5;
    public final int[] X6;
    public int X7;
    public final ro1 X8;
    public boolean X9;
    public int Xa;
    public boolean Xb;
    public to1 Xc;
    public final Rect Xd;
    public wd2 Y;
    public final Set Y0;
    public boolean Y1;
    public NumberTextView Y2;
    public boolean Y3;
    public boolean Y4;
    public boolean Y5;
    public final int[] Y6;
    public int Y7;
    public final ab5 Y8;
    public float Y9;
    public int Ya;
    public boolean Yb;
    public ArrayList Yc;
    public View Z;
    public final Set Z0;
    public b10 Z1;
    public int Z2;
    public vh7 Z3;
    public byte Z4;
    public TLRPC.PhotoSize Z5;
    public final boolean[] Z6;
    public boolean Z7;
    public go0 Z8;
    public float Z9;
    public bq1 Za;
    public fv6 Zb;
    public final sa7 Zc;
    public int a;
    public FrameLayout a0;
    public AnimatorSet a1;
    public ImageView a2;
    public final AnimatorSet[] a3;
    public boolean a4;
    public ArrayList a5;
    public TLRPC.PhotoSize a6;
    public final boolean[] a7;
    public int a8;
    public Bitmap a9;
    public int aa;
    public boolean ab;
    public fv6 ac;
    public final by1 ad;
    public boolean b;
    public FrameLayout b0;
    public boolean b1;
    public wt1 b2;
    public boolean b3;
    public vh7 b4;
    public int b5;
    public TLObject b6;
    public final boolean[] b7;
    public boolean b8;
    public BitmapShader b9;
    public int ba;
    public boolean bb;
    public boolean bc;
    public boolean bd;
    public boolean c;
    public final g2f c0;
    public ns5 c1;
    public z61 c2;
    public ImageView c3;
    public vh7 c4;
    public HashMap c5;
    public int c6;
    public boolean c7;
    public int c8;
    public Paint c9;
    public float ca;
    public long cb;
    public boolean cc;
    public boolean cd;
    public boolean d;
    public i22 d0;
    public ns5 d1;
    public m7 d2;
    public RadialProgressView d3;
    public me d4;
    public final SparseArray d5;
    public TLRPC.WebPage d6;
    public boolean d7;
    public boolean d8;
    public Matrix d9;
    public float da;
    public int db;
    public Paint dc;
    public boolean dd;
    public TLRPC.Chat e;
    public eu1 e0;
    public ns5 e1;
    public TextView e2;
    public ImageView e3;
    public cw e4;
    public int e5;
    public ArrayList e6;
    public boolean e7;
    public boolean e8;
    public Paint e9;
    public boolean ea;
    public int eb;
    public long ec;
    public long ed;
    public TLRPC.User f;
    public fu1 f0;
    public v22 f1;
    public boolean f2;
    public AnimatorSet f3;
    public oq7 f4;
    public final int[] f5;
    public String f6;
    public boolean f7;
    public boolean f8;
    public final Paint f9;
    public boolean fa;
    public mu1 fb;
    public wu1 fc;
    public boolean fd;
    public me g0;
    public boolean g1;
    public TextView g2;
    public FrameLayout g3;
    public r22 g4;
    public int g5;
    public z15 g6;
    public int g7;
    public int g8;
    public float g9;
    public int ga;
    public ou1 gb;
    public boolean gc;
    public boolean gd;
    public TLRPC.EncryptedChat h;
    public int h0;
    public iu1 h1;
    public TextView h2;
    public zr1 h3;
    public int h4;
    public boolean h5;
    public TLRPC.ChatInvite h6;
    public int h7;
    public boolean h8;
    public boolean h9;
    public long ha;
    public boolean hb;
    public boolean hc;
    public boolean hd;
    public r7 i0;
    public sx1 i1;
    public qu1 i2;
    public TextView i3;
    public TL_account.TL_businessChatLink i4;
    public int i5;
    public vr1 i6;
    public long i7;
    public vh7 i8;
    public View i9;
    public float ia;
    public float ib;
    public boolean ic;
    public boolean id;
    public jv2 j0;
    public FrameLayout j1;
    public TextView j2;
    public TextView j3;
    public String j4;
    public int j5;
    public final LongSparseIntArray j6;
    public boolean j7;
    public vh7 j8;
    public float j9;
    public float ja;
    public int jb;
    public ArrayList jc;
    public boolean jd;
    public r6 k0;
    public LinearLayout k1;
    public m5e k2;
    public hu1 k3;
    public int k4;
    public boolean k5;
    public boolean k6;
    public long k7;
    public int k8;
    public float k9;
    public TLRPC.Document ka;
    public int kb;
    public ValueAnimator kc;
    public TextView kd;
    public r7 l0;
    public vd2 l1;
    public r61 l2;
    public ImageView l3;
    public int l4;
    public boolean l5;
    public boolean l6;
    public final ArrayList l7;
    public boolean l8;
    public Integer l9;
    public boolean la;
    public ta7 lb;
    public boolean lc;
    public boolean ld;
    public r7 m0;
    public zn1 m1;
    public pj6 m2;
    public ImageView m3;
    public boolean m4;
    public AnimatorSet m5;
    public long m6;
    public final Paint m7;
    public boolean m8;
    public int m9;
    public boolean ma;
    public ValueAnimator mb;
    public Boolean mc;
    public boolean md;
    public boolean n;
    public t7 n0;
    public ri9 n1;
    public ImageView n2;
    public ip n3;
    public String n4;
    public final SparseIntArray n5;
    public boolean n6;
    public final Paint n7;
    public long n8;
    public boolean n9;
    public long na;
    public float nb;
    public boolean nc;
    public i00 nd;
    public t7 o0;
    public m71 o1;
    public hr0 o2;
    public ip o3;
    public byte[] o4;
    public final SparseIntArray o5;
    public boolean o6;
    public final ColorMatrix o7;
    public String o8;
    public AnimatorSet o9;
    public int oa;
    public av1 ob;
    public final int[] oc;
    public int od;
    public t7 p0;
    public ipe p1;
    public TextView p2;
    public ip p3;
    public String p4;
    public boolean p5;
    public boolean p6;
    public final ug7 p7;
    public Integer p8;
    public o8 p9;
    public int pa;
    public final jv1 pb;
    public wf2 pc;
    public TLRPC.DraftMessage pd;
    public t7 q0;
    public ew1 q1;
    public yt1 q2;
    public vt1 q3;
    public vh7 q4;
    public boolean q5;
    public long q6;
    public final vg7 q7;
    public byte[] q8;
    public boolean q9;
    public int qa;
    public final pv1 qb;
    public wf2 qc;
    public boolean qd;
    public long r;
    public n4e r0;
    public yb2 r1;
    public FrameLayout r2;
    public ut1 r3;
    public vh7 r4;
    public boolean r5;
    public Long r6;
    public long r7;
    public int r8;
    public int r9;
    public int ra;
    public ArrayList rb;
    public int rc;
    public ValueAnimator rd;
    public final HashMap s;
    public r7 s0;
    public final ArrayList s1;
    public yt1 s2;
    public zn1 s3;
    public boolean s4;
    public boolean s5;
    public int s6;
    public int s7;
    public int s8;
    public int s9;
    public boolean sa;
    public final gs1 sb;
    public boolean sc;
    public ts1 sd;
    public t7 t0;
    public kt1 t1;
    public FrameLayout t2;
    public short t3;
    public ArrayList t4;
    public boolean t5;
    public final SparseArray[] t6;
    public int t7;
    public b10 t8;
    public c8[] t9;
    public boolean ta;
    public final ns1 tb;
    public int tc;
    public boolean td;
    public r6 u0;
    public ip u1;
    public TextView u2;
    public s u3;
    public vh7 u4;
    public boolean u5;
    public final SparseArray[] u6;
    public final Matrix u7;
    public String u8;
    public c8 u9;
    public boolean ua;
    public final dt1 ub;
    public HashMap uc;
    public int ud;
    public boolean v0;
    public nq1 v1;
    public it4 v2;
    public View v3;
    public TLRPC.TL_forumTopic v4;
    public long v5;
    public final SparseArray[] v6;
    public LinearGradient v7;
    public wg2 v8;
    public final bu1 v9;
    public xg7 va;
    public final cx1 vb;
    public ro1 vc;
    public int vd;
    public final d00 w;
    public RadialProgressView w0;
    public czb w1;
    public hmb w2;
    public boolean w3;
    public long w4;
    public boolean w5;
    public boolean w6;
    public int w7;
    public boolean w8;
    public aw1 w9;
    public float wa;
    public final ro1 wb;
    public byte wc;
    public int wd;
    public et1 x;
    public r7 x0;
    public r7 x1;
    public ns5 x2;
    public boolean x3;
    public int x4;
    public boolean x5;
    public int x6;
    public int x7;
    public boolean x8;
    public ku1 x9;
    public float xa;
    public final ro1 xb;
    public fd xc;
    public int xd;
    public et1 y;
    public r7 y0;
    public r7 y1;
    public ns5 y2;
    public boolean y3;
    public TLRPC.Chat y4;
    public boolean y5;
    public int y6;
    public final Paint y7;
    public TLRPC.ChatFull y8;
    public int y9;
    public eh2 ya;
    public boolean yb;
    public jq2 yc;
    public int yd;
    public r7 z0;
    public r7 z1;
    public ns5 z2;
    public AnimatorSet z3;
    public boolean z4;
    public vh7 z5;
    public int z6;
    public final Matrix z7;
    public TLRPC.UserFull z8;
    public int z9;
    public Animator za;
    public boolean zb;
    public df zc;
    public boolean zd;

    public rx1(Bundle bundle) {
        super(bundle);
        go0 go0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new d00(this, new ro1(this, (byte) 5), (byte) 1);
        bq9 bq9Var = new bq9(0, false);
        this.J = bq9Var;
        bq9 bq9Var2 = new bq9(0, false);
        this.K = bq9Var2;
        this.c0 = new g2f();
        this.O0 = ord.Bi;
        this.X0 = -1;
        this.Y0 = Collections.newSetFromMap(new WeakHashMap());
        this.Z0 = Collections.newSetFromMap(new WeakHashMap());
        this.s1 = new ArrayList();
        this.U2 = new vg0[2];
        this.V2 = new qx1[2];
        this.W2 = new i5b[2];
        this.X2 = new fx1[2];
        this.a3 = new AnimatorSet[2];
        this.b3 = false;
        this.t3 = (short) 500;
        this.i4 = null;
        this.l4 = -1;
        this.s4 = true;
        this.I4 = new SparseArray();
        this.J4 = new ArrayList();
        this.K4 = new ArrayList();
        this.P4 = new ArrayList();
        this.Q4 = new HashMap();
        this.S4 = -1;
        this.T4 = 0;
        this.U4 = new ArrayList(10);
        this.a5 = new ArrayList();
        this.c5 = new HashMap();
        this.d5 = new SparseArray();
        this.f5 = new int[1];
        this.n5 = new SparseIntArray();
        this.o5 = new SparseIntArray();
        this.w5 = true;
        this.y5 = true;
        this.N5 = true;
        this.Q5 = true;
        this.j6 = new LongSparseIntArray();
        this.s6 = 1;
        this.t6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.u6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.v6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.E6 = new ArrayList();
        this.F6 = true;
        this.H6 = Integer.MIN_VALUE;
        this.K6 = new ArrayList();
        this.L6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.M6 = new SparseArray();
        this.N6 = new SparseArray();
        this.O6 = new HashMap();
        this.P6 = new SparseArray();
        this.Q6 = new fv6();
        this.R6 = new ArrayList();
        this.S6 = new SparseArray();
        this.T6 = new fv6();
        this.U6 = new fv6();
        this.V6 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.W6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.X6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.Y6 = new int[2];
        this.Z6 = new boolean[2];
        this.a7 = new boolean[2];
        this.b7 = new boolean[]{true, true};
        this.d7 = true;
        this.e7 = true;
        this.h7 = 0;
        this.l7 = new ArrayList();
        this.m7 = new Paint(1);
        this.n7 = new Paint(1);
        this.o7 = new ColorMatrix();
        this.p7 = new ug7();
        this.q7 = new vg7(0, false, false, new ze(this, (byte) 2));
        this.u7 = new Matrix();
        Paint paint = new Paint(1);
        this.y7 = paint;
        this.z7 = new Matrix();
        this.K7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(1.0f));
        this.W7 = Integer.MAX_VALUE;
        this.X7 = -1;
        this.f8 = true;
        this.k8 = Integer.MAX_VALUE;
        this.r8 = -1;
        this.s8 = -10000;
        this.C8 = new fv6();
        this.X8 = new ro1(this, (byte) 6);
        ab5 ab5Var = new ab5();
        this.Y8 = ab5Var;
        this.Z8 = new go0(ab5Var, ab5Var, ab5Var);
        this.f9 = new Paint(1);
        this.g9 = 0.0f;
        this.j9 = 1.0f;
        this.k9 = 0.0f;
        this.q9 = true;
        this.v9 = new bu1(this);
        this.T9 = true;
        this.Fa = new zr1(this, (byte) 1);
        this.Pa = new gg2(this);
        this.Va = new tu0(this, (byte) 2);
        this.Wa = new su1(this);
        this.Ya = -1;
        this.pb = new jv1(this);
        this.qb = new pv1(this);
        this.sb = new gs1(this);
        this.tb = new ns1(this);
        this.ub = new dt1(this);
        this.vb = new cx1(this);
        this.wb = new ro1(this, (byte) 13);
        this.xb = new ro1(this, (byte) 16);
        this.Jb = new ro1(this, (byte) 18);
        this.Ob = Integer.MIN_VALUE;
        this.oc = new int[2];
        this.Pc = new RectF();
        this.Sc = new ro1(this, (byte) 19);
        this.Zc = new sa7((byte) 9);
        this.ad = new Object();
        this.td = false;
        d93 d93Var = d93.h;
        this.Ld = new bp0(0, this, d93Var, 320L, false);
        this.Md = new bp0(1, this, d93.g, 420L, false);
        this.Nd = new bp0(2, this, d93Var, 520L, false);
        this.Od = new bp0(3, this, d93Var, 320L, false);
        this.Pd = new bp0(4, this, d93Var, 320L, false);
        this.Qd = new bp0(5, this, d93Var, 320L, false);
        this.Rd = new bp0(6, this, d93Var, 320L, false);
        ro1 ro1Var = new ro1(this, (byte) 23);
        ?? obj = new Object();
        obj.b = new float[32];
        obj.a = 1;
        obj.d = new is9(obj, up.a, 240L);
        obj.c = ro1Var;
        this.Sd = obj;
        Rect rect = new Rect();
        this.Td = rect;
        this.Ud = Collections.singletonList(rect);
        this.Xd = new Rect();
        ?? obj2 = new Object();
        this.R = obj2;
        if (Build.VERSION.SDK_INT >= 31 && pxa.f()) {
            kx3 kx3Var = new kx3(false);
            this.L = kx3Var;
            this.M = Math.max(0, an.M(48.0f) - Math.min(an.n, an.m));
            fb5 fb5Var = new fb5(obj2);
            this.O = fb5Var;
            fb5Var.d = kx3Var;
            fb5Var.e = -3;
            fb5Var.f = obj2;
            go0 go0Var2 = new go0(fb5Var, fb5Var, fb5Var);
            this.Q = go0Var2;
            go0Var2.k = true;
            if (il6.e(262144)) {
                fb5 fb5Var2 = new fb5(obj2);
                this.N = fb5Var2;
                fb5Var2.d = kx3Var;
                fb5Var2.e = -2;
                fb5Var2.f = obj2;
                go0Var = new go0(fb5Var2, fb5Var2, fb5Var2);
                this.P = go0Var;
                go0Var.k = true;
            } else {
                this.N = null;
                go0Var = this.Q;
                this.P = go0Var;
            }
        } else {
            this.L = null;
            this.M = 0;
            this.N = null;
            this.O = null;
            go0Var = new go0(obj2, obj2, obj2);
            this.P = go0Var;
            this.Q = new go0(obj2, obj2, obj2);
        }
        go0 go0Var3 = new go0(obj2, obj2, obj2);
        this.S = go0Var3;
        go0Var3.g = bq9Var;
        go0Var.g = bq9Var;
        this.Q.g = bq9Var;
        this.Z8.g = new bq9(0, false);
        this.S.f = bq9Var2;
        this.P.f = bq9Var2;
        this.Q.f = bq9Var2;
        this.Z8.f = bq9Var2;
    }

    public static void M6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, qo6.M0(2131746004, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, qo6.M0(2131744715, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new ice(an.r1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qo6.M0(2131747984, null));
            spannableStringBuilder3.setSpan(new ice(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || an.Z0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(qo6.M0(2131743886, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new hqd(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(qo6.M0(2131743338, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new hqd(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, qo6.M0(2131751667, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, qo6.M0(2131750508, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, qo6.M0(2131745901, null));
    }

    public static Integer S6(ArrayList arrayList, int i, int[] iArr) {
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

    public static TLRPC.TL_message V5(TLRPC.Message message) {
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

    public static boolean b8(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static void bc(float f, int i, View view) {
        vh7 vh7Var;
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            wf2Var.Bb = i;
            if (wf2Var.Ab != f) {
                wf2Var.Ab = f;
                if (!wf2Var.O5.isEmpty() || (wf2Var.q2() && (vh7Var = wf2Var.W5) != null && vh7Var.d6())) {
                    wf2Var.invalidate();
                }
            }
        } else if (view instanceof zn1) {
            ((zn1) view).g0(f, i);
        } else if (view instanceof ze2) {
            ze2 ze2Var = (ze2) view;
            if (ze2Var.e != f) {
                ze2Var.invalidate();
            }
            ze2Var.e = f;
            ze2Var.f = i;
        } else if (view instanceof ufe) {
            ufe ufeVar = (ufe) view;
            if (Math.abs(ufeVar.R - f) > 0.01f || i != ufeVar.S) {
                ufeVar.invalidate();
            }
            ufeVar.S = i;
            ufeVar.R = f;
        } else if (view instanceof ir0) {
            ir0 ir0Var = (ir0) view;
            ir0Var.d = i;
            ir0Var.e = f;
        }
    }

    public static ArrayList c6(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            vpa vpaVar = (vpa) arrayList.get(i);
            String str = vpaVar.c;
            if (str == null) {
                if (vpaVar.a != null) {
                    try {
                        File r0 = an.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(vpaVar.a);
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
                        mk4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair P0 = an.P0(str2);
                t17 t17Var = new t17(0, str2, ((Integer) P0.first).intValue(), vpaVar.o, 0, 0);
                t17Var.m(P0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    t17Var.a = charSequence;
                }
                arrayList2.add(t17Var);
            }
        }
        return arrayList2;
    }

    public static boolean c8(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject != null && pxa.B0 && !messageObject.a4()) {
            return true;
        }
        return false;
    }

    public static FrameLayout g6(Activity activity, krd krdVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(an.M(48.0f));
        frameLayout.setPadding(an.M(14.0f), an.M(4.0f), an.M(14.0f), an.M(4.0f));
        ac acVar = new ac(activity, (byte) 17);
        int i2 = 3;
        acVar.setMaxLines(3);
        acVar.setGravity(3);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        qsd.X(acVar, ord.y8, krdVar);
        acVar.setTextSize(1, i);
        acVar.setMaxWidth(an.M(170.0f));
        acVar.setText(charSequence);
        if (qo6.a0) {
            i2 = 5;
        }
        frameLayout.addView(acVar, tzg.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static CharSequence g7(vh7 vh7Var, qh7 qh7Var, int[] iArr) {
        if (vh7Var != null) {
            String I1 = kq7.w1(vh7Var.K1).I1(vh7Var.k.restriction_reason);
            if (!TextUtils.isEmpty(I1)) {
                return I1;
            }
            if (vh7Var.f5() && !v6e.o(vh7Var)) {
                return vh7Var.q2();
            }
            CharSequence charSequence = vh7Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (qh7Var != null) {
                ArrayList arrayList = qh7Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    vh7 vh7Var2 = (vh7) arrayList.get(i);
                    CharSequence charSequence3 = vh7Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = vh7Var2.i1();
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

    public static SpannableStringBuilder i7(long j, vh7 vh7Var, boolean z) {
        TLRPC.Chat O0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long d1 = vh7Var.d1();
            int i = vh7Var.K1;
            if (j != d1) {
                int i2 = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(d1));
                    if (b2 != null) {
                        spannableStringBuilder.append((CharSequence) b03.m(0, b2.first_name, b2.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (O0 = kq7.w1(i).O0(Long.valueOf(-d1))) != null) {
                    spannableStringBuilder.append((CharSequence) O0.title).append((CharSequence) ":\n");
                }
            }
        }
        String I1 = kq7.w1(vh7Var.K1).I1(vh7Var.k.restriction_reason);
        if (!TextUtils.isEmpty(I1)) {
            spannableStringBuilder.append((CharSequence) I1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = vh7Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(vh7Var.v);
        return spannableStringBuilder;
    }

    public static rx1 qa(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new rx1(bundle);
    }

    public static rx1 ra(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new rx1(bundle);
    }

    public static long v7(vh7 vh7Var) {
        long j;
        return (vh7Var.k.date + (TimeZone.getDefault().getOffset(1000 * j) / 1000)) / 60;
    }

    public final void A5() {
        if (this.S3 != null) {
            return;
        }
        bv1 bv1Var = new bv1(this, getParentActivity(), this, this.Na);
        this.S3 = bv1Var;
        this.q1.addView(bv1Var, 17, tzg.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void A6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.A6(int, java.lang.Object[]):void");
    }

    public final int A7(int i) {
        SparseIntArray sparseIntArray = this.n5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = ae;
            ae = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void A8(int i, int i2, int i3, int i4) {
        char c;
        long j;
        int i5 = (i - i2) - i3;
        ArrayList arrayList = this.E6;
        if (i5 <= i4 && !this.d7) {
            boolean[] zArr = this.Z6;
            boolean z = zArr[0];
            int[] iArr = this.V6;
            int[] iArr2 = this.Y6;
            boolean[] zArr2 = this.a7;
            if (!z) {
                this.d7 = true;
                arrayList.add(Integer.valueOf(this.s6));
                if (this.O6.size() != 0) {
                    kq7 messagesController = getMessagesController();
                    long j2 = this.q6;
                    j = 0;
                    long j3 = this.i7;
                    int i6 = iArr[0];
                    boolean z2 = !zArr2[0];
                    int i7 = iArr2[0];
                    int i8 = this.classGuid;
                    int i9 = this.k4;
                    long j4 = this.w4;
                    int i10 = this.G4;
                    int i11 = this.s6;
                    c = 0;
                    this.s6 = i11 + 1;
                    messagesController.l3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.B4);
                } else {
                    c = 0;
                    j = 0;
                    kq7 messagesController2 = getMessagesController();
                    long j5 = this.q6;
                    long j6 = this.i7;
                    boolean z3 = !zArr2[0];
                    int i12 = iArr2[0];
                    int i13 = this.classGuid;
                    int i14 = this.k4;
                    long j7 = this.w4;
                    int i15 = this.G4;
                    int i16 = this.s6;
                    this.s6 = i16 + 1;
                    messagesController2.l3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.B4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.i7 != 0 && !zArr[1]) {
                    this.d7 = true;
                    arrayList.add(Integer.valueOf(this.s6));
                    kq7 messagesController3 = getMessagesController();
                    long j8 = this.i7;
                    int i17 = iArr[1];
                    boolean z4 = !zArr2[1];
                    int i18 = iArr2[1];
                    int i19 = this.classGuid;
                    int i20 = this.k4;
                    long j9 = this.w4;
                    int i21 = this.G4;
                    int i22 = this.s6;
                    this.s6 = i22 + 1;
                    messagesController3.l3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.B4);
                }
            }
        } else {
            c = 0;
            j = 0;
        }
        if (i3 > 0 && !this.h8 && i2 <= 10) {
            int i23 = (this.i7 > j ? 1 : (this.i7 == j ? 0 : -1));
            int[] iArr3 = this.X6;
            int[] iArr4 = this.W6;
            boolean[] zArr3 = this.b7;
            if (i23 != 0 && !zArr3[1]) {
                arrayList.add(Integer.valueOf(this.s6));
                kq7 messagesController4 = getMessagesController();
                long j10 = this.i7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.k4;
                long j11 = this.w4;
                int i28 = this.G4;
                int i29 = this.s6;
                this.s6 = i29 + 1;
                messagesController4.l3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.B4);
                this.h8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.s6));
                kq7 messagesController5 = getMessagesController();
                long j12 = this.q6;
                long j13 = this.i7;
                int i30 = iArr4[c];
                int i31 = iArr3[c];
                int i32 = this.classGuid;
                int i33 = this.k4;
                long j14 = this.w4;
                int i34 = this.G4;
                int i35 = this.s6;
                this.s6 = i35 + 1;
                messagesController5.l3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.B4);
                this.h8 = true;
            }
        }
    }

    public final void A9(long j, boolean z) {
        if (!this.a5.isEmpty()) {
            SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
            edit.putInt("pin_" + this.q6, ((Integer) this.a5.get(0)).intValue()).commit();
            this.a5.clear();
            this.c5.clear();
            this.e5 = 0;
            this.i5 = 0;
            this.j5 = 0;
            zd(0, true);
        }
        if (yg2.p0(this.e) && yg2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                at7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new er7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().h0(j, 0, getMessagesController().n1(-this.e.id));
                getMessagesController().m4.t(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.q6, z);
            at7 messagesStorage2 = getMessagesStorage();
            long j2 = this.q6;
            messagesStorage2.getClass();
            messagesStorage2.K(new bs7(messagesStorage2, j2, (byte) 0));
            u2e u2eVar = getMessagesController().m4;
            u2eVar.getClass();
            an.h3(new ot2((Object) u2eVar, -this.q6, true, (byte) 6));
        }
        this.j6.put(j, 0);
        m5e m5eVar = this.k2;
        if (m5eVar != null) {
            m5eVar.setAllTopicsHidden(false);
        }
        if (j == this.w4) {
            R5(false, null);
            this.H0.J(false);
        }
    }

    public final void Aa(long j, final vh7 vh7Var, int i, final long j2, final int i2, final int i3, final vh7 vh7Var2) {
        int i4 = i;
        final TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
        final ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.p1(O0);
        tLMethod.msg_id = i4;
        if (a41.a) {
            mk4.b("getDiscussionMessage chat = " + O0.id + " msg_id = " + i4);
        }
        this.yd = 0;
        this.zd = false;
        this.Bd = null;
        this.Cd = null;
        pt1 pt1Var = this.E0;
        if (pt1Var != null) {
            pt1Var.n1();
        }
        if (this.xd != -1) {
            getConnectionsManager().cancelRequest(this.xd, false);
        }
        if (this.wd != -1) {
            getConnectionsManager().cancelRequest(this.wd, false);
        }
        if (vh7Var2 != null) {
            i4 = vh7Var2.i1();
        }
        this.yd = i4;
        this.zd = false;
        this.Ad = System.currentTimeMillis();
        pt1 pt1Var2 = this.E0;
        if (pt1Var2 != null) {
            pt1Var2.n1();
        }
        final int i5 = this.ud + 1;
        this.ud = i5;
        this.wd = getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                rx1 rx1Var = rx1.this;
                an.h3(new xk1(rx1Var, new Runnable(i5, i2, j2, tLObject, i3, vh7Var2, tLMethod, O0, vh7Var) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final vh7 f;
                    public final z5d h;
                    public final TLRPC.Chat n;
                    public final vh7 r;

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
                        final rx1 rx1Var2 = rx1.this;
                        if (this.b != rx1Var2.ud) {
                            return;
                        }
                        rx1Var2.wd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            rx1Var2.Bd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            rx1Var2.getMessagesController().q4(rx1Var2.Bd.users, false);
                            rx1Var2.getMessagesController().j4(rx1Var2.Bd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = rx1Var2.Bd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i7 = 0; i7 < rx1Var2.Bd.messages.size(); i7++) {
                                TLRPC.Message message = rx1Var2.Bd.messages.get(i7);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i8 = this.c;
                        final int i9 = this.e;
                        final vh7 vh7Var3 = this.f;
                        final z5d z5dVar = this.h;
                        final TLRPC.Chat chat = this.n;
                        final vh7 vh7Var4 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.peer = rx1Var2.getMessagesController().q1(message2.peer_id);
                            tLMethod2.msg_id = message2.id;
                            tLMethod2.offset_date = 0;
                            tLMethod2.limit = 30;
                            if (i9 > 0) {
                                tLMethod2.offset_id = i9;
                                tLMethod2.add_offset = -15;
                            } else {
                                if (i8 == 0) {
                                    i6 = 1;
                                } else {
                                    i6 = i8;
                                }
                                tLMethod2.offset_id = i6;
                                tLMethod2.add_offset = -20;
                            }
                            final int i10 = rx1Var2.vd + 1;
                            rx1Var2.vd = i10;
                            rx1Var2.xd = rx1Var2.getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    an.h3(new nr1(rx1.this, i10, tLObject3, tL_error2, i8, vh7Var3, z5dVar, chat, i9, vh7Var4, (byte) 0));
                                }
                            });
                            return;
                        }
                        rx1Var2.ab(rx1Var2.Bd, rx1Var2.Cd, i8, vh7Var3, z5dVar, chat, i9, vh7Var4);
                    }
                }, (byte) 15));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.wd, this.classGuid);
    }

    public final boolean Ab() {
        eu1 eu1Var = this.e0;
        if (eu1Var != null && eu1Var.c1() && !this.e0.g1 && !MediaController.x().J()) {
            this.t5 = true;
            eu1 eu1Var2 = this.e0;
            this.u5 = eu1Var2.S;
            this.v5 = eu1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void Ac(vh7 vh7Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        q51 G = x51.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new fo1(this, i);
        G.k(true);
        this.Z3 = vh7Var;
        this.a4 = i;
    }

    public final void Ad() {
        vh7 vh7Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.B4 && !this.c5.isEmpty() && this.a5.size() == 1 && ((Integer) this.a5.get(0)).intValue() == c() + 1) {
            vh7Var = (vh7) this.c5.get(this.a5.get(0));
        } else {
            vh7Var = null;
        }
        this.r4 = vh7Var;
        if (this.B4 && vh7Var != null && (message = vh7Var.k) != null && (tL_forumTopic = this.v4) != null && !vh7.J5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.r4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (yg2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!yg2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.r4 = null;
        }
    }

    @Override
    public final boolean B() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void B5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Rc > 1000) {
            z = true;
        }
        ro1 ro1Var = this.Sc;
        an.r(ro1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        an.i3(ro1Var, j);
    }

    public final void B6(java.lang.Object... r90) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.B6(java.lang.Object[]):void");
    }

    public final float B7(float f) {
        rx1 rx1Var = this.Ma;
        if (rx1Var != null) {
            this = rx1Var;
        }
        v22 v22Var = this.f1;
        if (v22Var == null) {
            return 0.0f;
        }
        return v22Var.c(f);
    }

    public final void B8(hl hlVar, Runnable runnable) {
        if (!this.isFinished) {
            if (hl.n(sgb.u(this.currentAccount, hlVar.a).m()).b < hlVar.b) {
                il ilVar = hlVar.a;
                if (ilVar == il.a) {
                    new lib(getParentActivity(), getResourceProvider(), hlVar.a(), 13, jx4.h(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (ilVar == il.b) {
                    new hld(getParentActivity(), getResourceProvider(), hlVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void B9(o3c o3cVar) {
        long j;
        TLRPC.User user = this.b2.getAdapter().A0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        o6f b = o6f.b(i, j, user.id, o3cVar.text, o3cVar.url, 1, 0, t7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().l(b) != null) {
            return;
        }
        String I1 = kq7.w1(this.currentAccount).I1(user.restriction_reason);
        if (!TextUtils.isEmpty(I1)) {
            kq7.w1(this.currentAccount);
            kq7.m5(I1, this);
            return;
        }
        nz0 nz0Var = new nz0(getParentActivity(), getResourceProvider());
        nz0Var.B(false);
        nz0Var.F0 = true;
        nz0Var.p0 = getParentActivity();
        nz0Var.x(this, b);
        nz0Var.show();
    }

    public final void Ba(boolean z) {
        CharSequence M0;
        if (!i8() && !I7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.t6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    vh7 vh7Var = (vh7) sparseArrayArr[i2].valueAt(i3);
                    if (vh7Var.O4()) {
                        i = 3;
                    } else if (vh7Var.e4()) {
                        if (vh7Var.k4()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (vh7Var.L3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            ai2 ai2Var = this.Ha;
            if (ai2Var != null && ai2Var.d()) {
                this.Ha.setHiddenByScroll(true);
            }
            Bundle k = kl4.k(3, "onlySelect", "dialogsType", true);
            k.putInt("messagesCount", this.z6);
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            k.putBoolean("canSelectTopics", true);
            zp3 zp3Var = new zp3(k);
            zp3Var.H2 = this;
            presentFragment(zp3Var);
            return;
        }
        if (i8()) {
            if (a() > 0) {
                M0 = qo6.M0(2131750452, null);
            } else if (yg2.T(this.e) && !this.e.megagroup) {
                M0 = qo6.M0(2131750454, null);
            } else {
                M0 = qo6.M0(2131750453, null);
            }
        } else {
            M0 = qo6.M0(2131750455, null);
        }
        if (z) {
            ns5 ns5Var = this.D2;
            if (ns5Var == null) {
                int indexOfChild = this.q1.indexOfChild(this.Y);
                if (indexOfChild != -1) {
                    ns5Var = D4(310.0f, 1, indexOfChild + 1, false);
                    this.D2 = ns5Var;
                } else {
                    return;
                }
            }
            ns5Var.v(M0);
            this.D2.A(this.actionBar.getActionMode().i(11), true);
            return;
        }
        ns5 ns5Var2 = this.E2;
        if (ns5Var2 == null) {
            int indexOfChild2 = this.q1.indexOfChild(this.Y);
            if (indexOfChild2 == -1) {
                return;
            }
            ns5Var2 = D4(310.0f, 3, indexOfChild2 + 1, false);
            this.E2 = ns5Var2;
        }
        ns5Var2.v(M0);
        this.E2.A(this.i1.getForwardButton(), true);
    }

    public final int Bb(defpackage.vh7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Bb(vh7):int");
    }

    public final void Bc(boolean z) {
        boolean z2;
        u22 u22Var = this.C1;
        if (u22Var != null) {
            if (z && !yg2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            u22Var.e(2, z2, true);
            if (!z) {
                this.a8 = 0;
            }
        }
    }

    public final void Bd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.F1 > 0 && ((i = this.k4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.C1.e(4, z2, z);
        this.C1.c(4, this.F1, z);
    }

    @Override
    public final boolean C(int[] iArr) {
        y12 y12Var;
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            RectF rectF = eu1Var.Y7;
            int[] iArr2 = eu1Var.c8;
            if (!eu1Var.G7 && (y12Var = eu1Var.d2) != null && y12Var.isShown() && eu1Var.d2.getWidth() > 0) {
                eu1Var.d2.getLocationInWindow(iArr2);
                iArr[0] = (int) ((eu1Var.d2.getWidth() / 2.0f) + iArr2[0]);
                iArr[1] = (int) ((eu1Var.d2.getHeight() / 2.0f) + iArr2[1]);
                return true;
            } else if (eu1Var.c3(!eu1Var.G7)) {
                eu1Var.getLocationInWindow(iArr2);
                iArr[0] = (int) (rectF.centerX() + iArr2[0]);
                iArr[1] = (int) (rectF.centerY() + iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final void C5() {
        int C7 = (int) (C7(i5e.c) + this.Y.getInputBubbleHeight() + this.w.d() + an.M(9.0f) + an.M(7.0f));
        this.d0.setFadeZoneBottom(C7);
        int b = x0h.b(an.M(36.0f) + (this.q1.getMeasuredHeight() - C7), 0, this.q1.getMeasuredHeight());
        int measuredWidth = this.q1.getMeasuredWidth();
        Rect rect = ie;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.jb, this.E0.getMeasuredWidth(), an.M(36.0f) + ((this.E0.getMeasuredHeight() - this.kb) - C7));
    }

    public final void C6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        rx1 rx1Var;
        int i2;
        rx1 rx1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && rx1Var2.y5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    vpa vpaVar = (vpa) arrayList3.get(i3);
                    if (vpaVar.m == null && vpaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((vpa) arrayList3.get(0)).d)) {
                    upa b = upa.b(((vpa) arrayList3.get(0)).d, rx1Var2.q6, rx1Var2.K5, rx1Var2.q4, null, false, ((vpa) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = rx1Var2.h7();
                    wpa.B(rx1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                vpa vpaVar2 = (vpa) arrayList3.get(i4);
                if (vpaVar2.m != null && vpaVar2.k == null) {
                    k5 accountInstance = rx1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = vpaVar2.m;
                    HashMap hashMap = vpaVar2.n;
                    int i5 = i4;
                    wpa.R(i, rx1Var2.q6, 0L, rx1Var2.t7(), accountInstance, rx1Var2.I5, rx1Var2.K5, rx1Var2.q4, rx1Var2.h7(), hashMap, botInlineResult, null, rx1Var2, z);
                    arrayList2 = arrayList;
                    rx1Var = rx1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    rx1Var = rx1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                rx1Var2 = rx1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            rx1 rx1Var3 = rx1Var2;
            if (!arrayList4.isEmpty()) {
                rx1Var3.N6(((vpa) arrayList4.get(0)).d, ((vpa) arrayList4.get(0)).i);
                wpa.W(rx1Var3.getAccountInstance(), arrayList4, rx1Var3.q6, rx1Var3.K5, rx1Var3.q4, null, rx1Var3.I5, false, true, rx1Var3.M5, null, z, i, 0, ((vpa) arrayList4.get(0)).t, null, rx1Var3.h7(), 0L, false, 0L, rx1Var3.t7(), rx1Var3.D5, null, false);
                K4();
                if (i != 0) {
                    int i6 = this.l4;
                    if (i6 == -1) {
                        this.l4 = 0;
                        i6 = 0;
                    }
                    this.l4 = arrayList.size() + i6;
                    Fd(true);
                }
            }
        }
    }

    public final float C7(i5e i5eVar) {
        float f;
        m5e m5eVar = this.k2;
        if (m5eVar != null) {
            float M = an.M(7.0f);
            float h = m5eVar.h(i5eVar);
            if (i5eVar == i5e.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (an.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void C8(TLRPC.Document document) {
        this.Q4.put(document, 0);
        wpa.B(this.currentAccount).t0(document, null, this.q6, null, null, null, this.I5, null, true, 0, 0, false, null, h7(), 0L, t7(), this.D5);
    }

    public final void C9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, z5d z5dVar, final int i, vh7 vh7Var, int i2, int i3, vh7 vh7Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.zd = true;
            this.E0.n1();
            Bundle bundle = new Bundle();
            final long E0 = vh7.E0(((vh7) arrayList.get(0)).k);
            bundle.putLong("chat_id", -E0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            rx1 rx1Var = new rx1(bundle);
            rx1Var.cc(arrayList, chat, z5dVar.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                rx1Var.k8 = i;
            }
            if (vh7Var != null && (messageReplies = vh7Var.k.replies) != null && (messageReplies2 = rx1Var.q4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (vh7Var != null && (tL_messageReactions = vh7Var.k.reactions) != null) {
                rx1Var.q4.k.reactions = tL_messageReactions;
            }
            n27 n27Var = new n27(this, new boolean[]{false}, i2, rx1Var, (byte) 12);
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
                final int classGuid = rx1Var.getClassGuid();
                e38.f(this.currentAccount).a(new vs1(this, classGuid, n27Var, rx1Var), e38.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        rx1 rx1Var2 = rx1.this;
                        kq7 messagesController = rx1Var2.getMessagesController();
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
                        messagesController.b4(messages_messages2, size2, E0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((vh7) w50.g(1, arrayList)).i1(), 1, false, 0, true, rx1Var2.B4, null);
                    }
                });
                return;
            }
            n27Var.run();
            return;
        }
        this.yd = 0;
        this.zd = false;
        this.E0.n1();
        if (vh7Var2 != null) {
            Ga(vh7Var2);
        } else if (getParentActivity() != null) {
            x51.b0(this).t(qo6.M0(2131752259, null), this.Na).j();
        }
    }

    public final void Ca(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        vh7 vh7Var;
        zh7 zh7Var = this.C5;
        if (zh7Var != null && this.ob == null) {
            TLRPC.Peer peer = null;
            if (zh7Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.d6;
                CharSequence fieldText = this.e0.getFieldText();
                vh7 vh7Var2 = this.K5;
                if (vh7Var2 == this.q4) {
                    vh7Var = null;
                } else {
                    vh7Var = vh7Var2;
                }
                zh7Var.e(i2, webPage, fieldText, vh7Var, this.I5, this.M5);
            }
            if (!this.C5.c()) {
                this.ic = this.e0.r3;
                Context context = this.q1.getContext();
                go0 go0Var = this.Z8;
                zh7 zh7Var2 = this.C5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                px1 px1Var = this.Na;
                gx1 gx1Var = this.I5;
                if (gx1Var != null && gx1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                av1 av1Var = new av1(this, context, this, go0Var, zh7Var2, user, chat, i3, px1Var, i, z);
                this.ob = av1Var;
                this.C5.x = av1Var;
                TLRPC.ChatFull chatFull = this.y8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Qa) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Qa.peers.get(0).peer;
                }
                this.ob.setSendAsPeer(peer);
                w5();
                this.q1.addView(this.ob);
                if (this.ic) {
                    eu1 eu1Var = this.e0;
                    eu1Var.X0 = true;
                    j12 j12Var = eu1Var.Y0;
                    if (j12Var != null) {
                        j12Var.s(true);
                    }
                    this.e0.n2();
                    this.W3 = true;
                }
                an.l3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void Cb() {
        Db(false, null);
    }

    public final void Cc(boolean z) {
        int i;
        if (this.d4 != null) {
            bp0 bp0Var = this.Pd;
            if (bp0Var.f != z) {
                bp0Var.a(z, true);
                if (!z && this.k4 == 7) {
                    xh6 xh6Var = (xh6) this.e4.getLayoutManager();
                    Object E = this.f4.E((xh6Var.M0() + xh6Var.K0()) / 2);
                    Object E2 = this.f4.E(xh6Var.K0());
                    Object E3 = this.f4.E(xh6Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.H0.G();
                        int K0 = this.G0.K0();
                        int M0 = this.G0.M0();
                        int i2 = ((vh7) E).k.id;
                        int i3 = ((vh7) E2).k.id;
                        int i4 = ((vh7) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((vh7) G.get(i6)).k.id == i3) {
                                int i7 = this.H0.N + i6;
                                if (K0 <= i7 && M0 >= i7) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    break;
                                }
                            }
                            if (((vh7) G.get(i6)).k.id == i4) {
                                int i8 = this.H0.N + i6;
                                if (K0 <= i8 && M0 >= i8) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    break;
                                }
                            }
                            if (((vh7) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.G0.g1(this.H0.N + i5, (this.E0.getHeight() - f7((vh7) G.get(i5), true)) / 2);
                        }
                    }
                }
                ip ipVar = this.o3;
                if (ipVar != null) {
                    if (bp0Var.f) {
                        i = 2131745380;
                    } else {
                        i = 2131745379;
                    }
                    ipVar.c(qo6.M0(i, null), !qo6.a0, true);
                }
                ns5 ns5Var = this.Q1;
                if (ns5Var != null && ns5Var.c0) {
                    ns5Var.f(true);
                }
                ov1 ov1Var = this.U1;
                if (ov1Var != null && ov1Var.c0) {
                    ov1Var.f(true);
                }
                eu1 eu1Var = this.e0;
                if (eu1Var != null) {
                    eu1Var.P0();
                }
                Hd();
            }
        }
    }

    public final void Cd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.E1 > 0 && ((i = this.k4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.C1.e(3, z2, z);
        this.C1.c(3, this.E1, z);
    }

    @Override
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final ns5 D4(float f, int i, int i2, boolean z) {
        long j;
        ns5 ns5Var = new ns5(getParentActivity(), i);
        ns5Var.r(true);
        ns5Var.h = an.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        ns5Var.d = j;
        ns5Var.a0 = true;
        ns5Var.e = true;
        ns5Var.j(z);
        ns5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ns5Var.y0 = an.M(4.0f);
        ns5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        ns5Var.l(this.P, null);
        FrameLayout.LayoutParams e = tzg.e(-1, 150, 55);
        ew1 ew1Var = this.q1;
        if (i2 >= 0) {
            ew1Var.addView(ns5Var, i2, e);
            return ns5Var;
        }
        ew1Var.addView(ns5Var, e);
        return ns5Var;
    }

    public final void D5() {
        int i;
        if (this.t1 != null) {
            float actionModeFactor = (1.0f - this.Qd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float V1 = an.V1(0.95f, 1.0f, actionModeFactor);
            this.t1.setScaleX(V1);
            this.t1.setScaleY(V1);
            this.t1.setAlpha(actionModeFactor);
            kt1 kt1Var = this.t1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            kt1Var.setVisibility(i);
        }
    }

    public final void D6(View view) {
        E6(view, false);
    }

    public final qh7 D7(vh7 vh7Var) {
        if (vh7Var.g1() != 0) {
            qh7 qh7Var = (qh7) this.U6.f(vh7Var.g1());
            if (qh7Var == null || (qh7Var.d.size() > 1 && qh7Var.e(vh7Var) != null)) {
                return qh7Var;
            }
            return null;
        }
        return null;
    }

    public final void D8(TLRPC.Document document) {
        this.Q4.put(document, 0);
        wpa.B(this.currentAccount).t0(document, null, this.q6, null, null, null, this.I5, null, true, 0, 0, false, null, h7(), 0L, t7(), this.D5);
    }

    public final void D9(long j, long j2) {
        qs0.b(this.currentAccount).i(j, j2, false);
        this.Xc = null;
    }

    public final void Da(String str, boolean z) {
        boolean z2;
        cu1 cu1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                k6();
                ns5 ns5Var = this.O1;
                if (ns5Var != null && ns5Var.c0) {
                    ns5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                ns5 ns5Var2 = this.P1;
                if (ns5Var2 != null && ns5Var2.c0) {
                    ns5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    an.i3(new do1(this, str, (byte) 3), 200L);
                    return;
                }
                this.N3 = str;
                this.M3 = str;
                boolean contains = str.contains("@");
                k5(true);
                if (!this.actionBar.r0) {
                    this.Qd.a(true, true);
                    t7 t7Var2 = this.n0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    r6 r6Var = this.k0;
                    if (r6Var != null) {
                        r6Var.e(8);
                    }
                    jv2 jv2Var = this.j0;
                    if (jv2Var != null) {
                        jv2Var.b(false);
                    }
                    if ((this.w4 == 0 || (i = this.k4) == 3 || i == 8) && (t7Var = this.o0) != null) {
                        t7Var.setVisibility(0);
                    }
                    t7 t7Var3 = this.t0;
                    if (t7Var3 != null && this.ta) {
                        t7Var3.setVisibility(8);
                    }
                    r6 r6Var2 = this.u0;
                    if (r6Var2 != null && this.ua) {
                        r6Var2.e(8);
                    }
                    t7 t7Var4 = this.p0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = this.q0;
                    if (t7Var5 != null) {
                        t7Var5.setVisibility(8);
                    }
                    this.v0 = true;
                    Gd(0, 0, -1);
                    fd(false);
                }
                pu1 pu1Var = this.H1;
                if (pu1Var != null && pu1Var.I > 0.5f) {
                    pu1Var.g(false);
                }
                ImageView imageView = this.m3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!yg2.V(this.e) || !yg2.t0(this.e) || this.N3 == null)) {
                    this.K1 = (byte) 0;
                } else {
                    this.K1 = (byte) 2;
                }
                this.p5 = false;
                int i2 = this.h4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    fr5.a(i3).b(3).a();
                } else {
                    fr5 a = fr5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                zt1 zt1Var = this.J1;
                if (zt1Var != null) {
                    zt1Var.h.clear();
                }
                t7 t7Var6 = this.o0;
                if (t7Var6 != null) {
                    this.td = true;
                    t7Var6.G(false);
                    this.td = false;
                }
                t7 t7Var7 = this.o0;
                if (t7Var7 != null) {
                    t7Var7.setSearchFieldCaption(null);
                    this.o0.P(str, false);
                    this.o0.setSearchFieldHint(qo6.M0(2131745325, null));
                }
                getMediaDataController().b2(this.M3, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, false, this.J3);
                zd(0, true);
                this.w2.e(true, true);
                Cc(true);
                cu1 cu1Var2 = this.I1;
                if (cu1Var2 != null) {
                    cu1Var2.b(!contains);
                    Id();
                }
                if ((contains || z) && this.N3 != null && (cu1Var = this.I1) != null) {
                    int currentPosition = cu1Var.a.getCurrentPosition();
                    byte b = this.K1;
                    if (currentPosition != b) {
                        this.I1.a.f(b, b);
                    }
                }
                fr5.a(this.currentAccount).c(this.N3);
                this.M1.f.O(true);
                View currentView = this.J1.getCurrentView();
                if (currentView instanceof ay1) {
                    ((ay1) currentView).a.Kd(this.N3);
                }
            }
        }
    }

    public final void Db(boolean z, bq1 bq1Var) {
        ArrayList arrayList;
        int i;
        if (this.E0.Z1) {
            return;
        }
        jb();
        this.g5 = 0;
        this.Ac = 0;
        this.h5 = false;
        this.x9.e(0);
        if (this.b7[0] && this.g8 == 0 && this.R7 == 0) {
            this.C1.d(false);
            if (this.G0.H0() == 0) {
                this.M9 = false;
                wd();
                ob();
                Zd(false);
                return;
            }
            this.H0.O();
            cx1 cx1Var = this.vb;
            cx1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.R6;
                if (i2 >= arrayList.size() || !((vh7) arrayList.get(i2)).C4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long g1 = ((vh7) arrayList.get(i2)).g1();
                while (g1 != 0 && (i = i2 + 1) < arrayList.size() && g1 == ((vh7) arrayList.get(i)).g1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            ku1 ku1Var = this.x9;
            cx1Var.b = i2;
            cx1Var.d = 0;
            boolean z2 = !z;
            cx1Var.c = z2;
            ku1Var.d(i2, 0, z2, true);
            this.M9 = false;
            wd();
            return;
        }
        df dfVar = this.zc;
        if (dfVar != null) {
            dfVar.dismiss();
        }
        yd(false);
        if (bq1Var != null) {
            bq1Var.run();
        } else {
            sb();
            df dfVar2 = new df(3, this.Na, getParentActivity());
            this.zc = dfVar2;
            dfVar2.setOnCancelListener(this.Va);
            this.zc.r(1000L);
        }
        this.z9 = this.s6;
        this.B9 = false;
        this.A9 = 0;
        this.C9 = false;
        ArrayList arrayList2 = this.E6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.s6));
        an.i3(new bq1(this, (byte) 2), 0L);
    }

    public final void Dc(TLRPC.TL_game tL_game, vh7 vh7Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
            String M0 = qo6.M0(2131689472, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (b2 != null) {
                str3 = b03.m(0, b2.first_name, b2.last_name);
            }
            dfVar.X = qo6.a0(null, null, 2131752961, str3);
            alertDialog$Builder.j(qo6.M0(2131747396, null), new lr1(this, tL_game, vh7Var, str, j));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            showDialog(dfVar);
            return;
        }
        String p = zfe.p(b2);
        if (!an.S1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (b2 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new r6f(str, str2, tL_game.title, tL_game.short_name, vh7Var));
                    return;
                }
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        String str6 = tL_game.short_name;
        if (b2 != null && p != null) {
            str3 = p;
        }
        r6f.i0(str, vh7Var, parentActivity, str6, str3);
    }

    public final void Dd(boolean z) {
        String M0;
        if (this.k4 != 3 && !zfe.w(this.f)) {
            kt1 kt1Var = this.t1;
            if (kt1Var != null && this.w4 != 0) {
                if (this.B4) {
                    Ud();
                } else {
                    boolean z2 = this.z4;
                    vh7 vh7Var = this.q4;
                    if (z2) {
                        if (vh7Var != null && vh7Var.G2()) {
                            this.t1.setTitle(qo6.G(this.q4.Q1(), "Comments", new Object[0]));
                        } else {
                            this.t1.setTitle(qo6.M0(2131751919, null));
                        }
                    } else if (vh7Var != null) {
                        kt1Var.setTitle(qo6.G(vh7Var.Q1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.u4 != null) {
                if (this.q4.Q1() == 0) {
                    if (this.z4) {
                        M0 = qo6.M0(2131747795, null);
                    } else {
                        M0 = qo6.M0(2131747737, null);
                    }
                } else {
                    M0 = qo6.M0(2131751298, null);
                }
                vh7 vh7Var2 = this.u4;
                vh7Var2.k.message = M0;
                vh7Var2.v = M0;
                if (z) {
                    this.H0.M(vh7Var2, true, false);
                }
            }
        }
    }

    public final void E4(vh7 vh7Var, Integer num) {
        vh7 vh7Var2 = vh7Var.C;
        if (vh7Var2 != null) {
            int i1 = vh7Var2.i1();
            SparseArray sparseArray = this.N6;
            ArrayList arrayList = (ArrayList) sparseArray.get(i1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(i1, arrayList);
            }
            int i12 = vh7Var.i1();
            if (!arrayList.contains(Integer.valueOf(i12))) {
                arrayList.add(Integer.valueOf(i12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void E5() {
        boolean z;
        zt1 zt1Var;
        if (this.Ma != null) {
            return;
        }
        int i = 0;
        if (this.Pd.e >= 1.0f && ((zt1Var = this.J1) == null || zt1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        y5b y5bVar = this.q1.P;
        if (!z) {
            i = 4;
        }
        y5bVar.setVisibility(i);
    }

    public final void E6(View view, boolean z) {
        boolean z2;
        ac(view);
        if (view != this.C1) {
            z2 = true;
        } else {
            z2 = false;
        }
        F6(z, z2, 0.2f);
    }

    public final float E7(wf2 wf2Var, float f) {
        int[] iArr = this.oc;
        wf2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.q1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void E8(TLObject tLObject) {
        if (tLObject instanceof foc) {
            wib.v1(getParentActivity(), this.currentAccount, (foc) tLObject, this.resourceProvider);
        } else if (tLObject instanceof doc) {
            presentFragment(new p((doc) tLObject));
        }
    }

    public final void E9(vh7 vh7Var, Long l, Runnable runnable) {
        sgb.v(this.currentAccount, false).k0(vh7Var, l.longValue(), runnable, false);
    }

    public final boolean Ea(String str, wf2 wf2Var, CharacterStyle characterStyle, int i, int i2) {
        rx1 rx1Var;
        mp1 mp1Var;
        boolean z;
        rx1 rx1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic g;
        if (this.e == null || str == null || this.k4 != 0) {
            return false;
        }
        if (wf2Var != null && (characterStyle != null || i2 != 1)) {
            rx1Var = this;
            mp1Var = new mp1(rx1Var, i, i2, characterStyle, wf2Var);
        } else {
            rx1Var = this;
            mp1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (yg2.K(rx1Var.e, false) != null) {
                try {
                    if (be == null) {
                        be = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        ce = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = be.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (yg2.O(matcher.group(2), rx1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g2 = ey8.g(parse);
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
                                if (yg2.c0(rx1Var.e) && i3 != rx1Var.c()) {
                                    return false;
                                }
                                rx1Var.Q7 = true;
                                if (rx1Var.k4 == 2) {
                                    rx1Var.w9.n(parseInt);
                                    rx1Var.finishFragment();
                                    return true;
                                }
                                int V = LaunchActivity.V(parse);
                                rx1Var.X7 = V;
                                if (V >= 0) {
                                    rx1Var.Y7 = parseInt;
                                }
                                rx1Var.Eb(parseInt, i, true, 0, false, 0, num, g2, mp1Var);
                                return true;
                            }
                            rx1Var2 = rx1Var;
                        } catch (Exception e) {
                            e = e;
                            mk4.g(e, true);
                            return z;
                        }
                    } else {
                        rx1Var2 = rx1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = ce.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (yg2.O(matcher2.group(2), rx1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        rx1Var2.F8 = queryParameter2;
                                        rx1Var2.h5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (yg2.O(lowerCase, rx1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (rx1Var2.k4 == 2) {
                            rx1Var2.w9.n(intValue3);
                            rx1Var2.finishFragment();
                            return true;
                        }
                        rx1Var2.Eb(intValue3, i, true, 0, false, 0, null, null, mp1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                rx1 rx1Var3 = rx1Var;
                try {
                    Pattern pattern = de;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        de = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != rx1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g3 = ey8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (yg2.c0(rx1Var3.e) && (g = rx1Var3.getMessagesController().m4.g(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = rx1Var3.v4;
                        if (tL_forumTopic == null || tL_forumTopic.id != g.id) {
                            return false;
                        }
                        return true;
                    }
                    rx1Var3.Q7 = true;
                    if (rx1Var3.k4 == 2) {
                        rx1Var3.w9.n(parseInt2);
                        rx1Var3.finishFragment();
                        return true;
                    }
                    rx1Var3.Eb(parseInt2, i, true, 0, false, 0, num2, g3, mp1Var);
                    return true;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = rx1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                Aa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            rx1 rx1Var4 = rx1Var;
            rx1Var4.Q7 = true;
            if (rx1Var4.k4 == 2) {
                rx1Var4.w9.n(intValue9);
                rx1Var4.finishFragment();
                return true;
            }
            rx1Var4.Eb(intValue9, i, true, 0, false, 0, null, null, mp1Var);
            return true;
        }
    }

    public final void Eb(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Eb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void Ec(boolean z) {
        b10 b10Var = this.Mc;
        if (z) {
            if (b10Var == null) {
                b10 b10Var2 = new b10(this, (byte) 3);
                this.Mc = b10Var2;
                an.i3(b10Var2, 100L);
                return;
            }
            return;
        }
        if (b10Var != null) {
            an.r(b10Var);
        }
        this.Mc = null;
        this.Lc = false;
        yd(true);
    }

    public final void Ed(int i, vh7 vh7Var) {
        vh7 vh7Var2;
        SparseArray sparseArray = this.N6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (vh7Var == null) {
            vh7Var2 = new vh7(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            vh7Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vh7 vh7Var3 = (vh7) this.L6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (vh7Var3 != null) {
                if (vh7Var == null) {
                    vh7Var3.C = vh7Var2;
                } else {
                    vh7Var3.C = vh7Var;
                }
                zv1 zv1Var = this.H0;
                if (zv1Var != null) {
                    zv1Var.M(vh7Var3, true, false);
                }
            }
        }
        if (vh7Var == null) {
            sparseArray.remove(i);
        }
    }

    public final void F4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.F4():void");
    }

    public final void F5() {
        float f;
        n02 n02Var;
        float inputBubbleHeight = this.Y.getInputBubbleHeight() + an.M(15.0f) + C7(i5e.c) + this.w.d();
        eu1 eu1Var = this.e0;
        if (eu1Var != null && (n02Var = eu1Var.q0) != null) {
            n02Var.setTranslationY(-inputBubbleHeight);
        }
        wt1 wt1Var = this.b2;
        if (wt1Var != null) {
            if (wt1Var.g()) {
                f = an.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            wt1Var.setTranslationY(f);
        }
    }

    public final void F6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        u22 u22Var;
        wf2 wf2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.i9;
        if (view instanceof wf2) {
            wf2 wf2Var2 = (wf2) view;
            wf2Var2.setInvalidatesParent(z3);
            if (z3) {
                tb(wf2Var2);
            }
        }
        this.q1.invalidate();
        this.E0.invalidate();
        AnimatorSet animatorSet = this.o9;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.o9.cancel();
        }
        this.o9 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float max = Math.max(this.g9, f);
        float f2 = 1.0f;
        if (z3) {
            this.j9 = 1.0f;
            this.k9 = 0.0f;
            ValueAnimator valueAnimator = this.rd;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.h9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                ica.d(new lo1(this, (byte) 1));
            }
        } else {
            float f3 = this.g9;
            this.k9 = f3 / max;
            this.h9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new lp1(this, max, (byte) 0));
        if ((!z3 || z2) && (u22Var = this.C1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(u22Var, property, f2));
        }
        this.o9.playTogether(arrayList);
        this.o9.setInterpolator(d93.h);
        this.o9.setDuration(320L);
        View view2 = this.i9;
        if (view2 instanceof wf2) {
            wf2Var = (wf2) view2;
        } else {
            wf2Var = null;
        }
        this.o9.addListener(new oy(this, z3, wf2Var, (byte) 1));
        if (this.i9 != null && this.j9 <= 0.0f) {
            ac(null);
        }
        this.o9.start();
    }

    public final float F7(wf2 wf2Var, float f) {
        int[] iArr = this.oc;
        wf2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.q1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void F8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, r7c r7cVar, boolean z, ar1 ar1Var) {
        String str4;
        r7e r7eVar;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            bq1 bq1Var = new bq1(this, (byte) 22);
            String[] strArr = a8e.Q1;
            if (parentActivity == null) {
                r7eVar = null;
            } else {
                r7e r7eVar2 = new r7e(parentActivity, str, str4, inputPeer, i2, r7cVar, bq1Var);
                r7eVar2.K0(z);
                r7eVar2.L1 = this;
                r7eVar2.M1 = ar1Var;
                if (getParentActivity() != null) {
                    showDialog(r7eVar2);
                }
                r7eVar = r7eVar2;
            }
            r7eVar.q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Sd(true);
            }
        }
    }

    public final void F9(TLRPC.TL_error tL_error, a5d a5dVar) {
        dl.c0(this.currentAccount, tL_error, this, a5dVar, new Object[0]);
    }

    public final void Fa(vh7 vh7Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = vh7Var.k.peer_id;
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
        bundle.putInt("message_id", vh7Var.P1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new rx1(bundle));
        }
    }

    public final void Fb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Fb(java.lang.CharSequence, boolean):void");
    }

    public final void Fc(wf2 wf2Var, int i, int i2, int i3) {
        if (!this.G2.c0 || this.qc != wf2Var || this.rc != i3) {
            vh7 messageObject = wf2Var.getMessageObject();
            if (messageObject != null && (vh7.q1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) vh7.q1(messageObject);
                if (vh7.i5(tL_messageMediaPoll) && !vh7.g5(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.G2.v(qo6.M0(2131746723, null));
                        this.qc = wf2Var;
                        this.rc = i3;
                        this.G2.z(E7(wf2Var, i2), F7(wf2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.G2.v(qo6.M0(2131746722, null));
                this.qc = wf2Var;
                this.rc = i3;
                this.G2.z(E7(wf2Var, i2), F7(wf2Var, i3), true);
            }
        }
    }

    public final void Fd(boolean z) {
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            eu1Var.N2(z);
        }
    }

    @Override
    public final b6b G() {
        return this.q1;
    }

    public final void G4(vh7 vh7Var, vh7 vh7Var2) {
        long H1 = vh7Var.H1();
        if (H1 != 0) {
            fv6 fv6Var = this.T6;
            ArrayList arrayList = (ArrayList) fv6Var.f(H1);
            if (arrayList == null) {
                arrayList = qz6.r(fv6Var, H1);
            }
            arrayList.add(vh7Var);
            if (vh7Var2 != null) {
                arrayList.remove(vh7Var2);
            }
        }
    }

    public final void G5() {
        float d;
        boolean z;
        if (this.E0 != null) {
            if (this.yb && this.Ma == null) {
                d = an.n;
            } else {
                d = this.w.d() + C7(i5e.c) + an.M(16.0f) + this.kb + this.Jd;
            }
            int i = (int) this.Y9;
            m5e m5eVar = this.k2;
            if (m5eVar != null) {
                m5eVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            kb5 kb5Var = this.D0;
            if (!this.E0.Z1 && this.Nb == 0) {
                z = true;
            } else {
                z = false;
            }
            pt1 pt1Var = (pt1) kb5Var.a;
            int i2 = (int) d;
            int paddingTop = pt1Var.getPaddingTop();
            int paddingBottom = pt1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = pt1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = pt1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        an.K(pt1Var, new bf(kb5Var, i3, (byte) 27));
                    }
                }
                pt1Var.setPadding(pt1Var.getPaddingLeft(), i, pt1Var.getPaddingRight(), i2);
            }
            r22 r22Var = this.g4;
            if (r22Var != null) {
                RectF rectF = r22Var.b;
                rectF.set(C7(i5e.b), i - this.M, 0.0f, d - this.kb);
                r22Var.c.set(rectF.left, rectF.top, r22Var.getMeasuredWidth() - rectF.right, r22Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void G6(Runnable runnable) {
        e38.f(this.currentAccount).d(runnable);
    }

    public final void G7(boolean z) {
        int i;
        int i2;
        if (this.k4 == 7) {
            fr5 a = fr5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.O3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            er5 b = a.b(this.h4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                e38.f(a.a).k(e38.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((vh7) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        q57 mediaDataController = getMediaDataController();
        long j = this.q6;
        long j2 = this.i7;
        int i6 = this.classGuid;
        boolean z2 = this.zb;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.b2(null, j, j2, i6, i, this.w4, false, this.H3, this.I3, true, this.J3);
        Cc(false);
    }

    public final void G8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, ar1 ar1Var) {
        String str4;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            a8e.M0(getParentActivity(), this, inputPeer, iArr[0], this.A5.N2, str, str4, charSequence, z, ar1Var, new bq1(this, (byte) 17)).q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Sd(true);
            }
        }
    }

    public final void G9(ebd ebdVar) {
        long j;
        e38 f = e38.f(this.currentAccount);
        ArrayList<Integer> arrayList = ebdVar.id;
        long e = getUserConfig().e();
        long j2 = this.q6;
        if (e == j2) {
            j = 0;
        } else {
            j = -j2;
        }
        Long valueOf = Long.valueOf(j);
        Boolean bool = Boolean.TRUE;
        f.k(e38.v, arrayList, valueOf, bool, bool);
    }

    public final void Ga(vh7 vh7Var) {
        if (zfe.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = vh7Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                l(messageFwdHeader.saved_from_msg_id, vh7Var.i1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = vh7Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", vh7Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new rx1(bundle));
        }
    }

    public final void Gb(TLRPC.Chat chat, TLRPC.User user) {
        String str;
        this.H3 = user;
        this.I3 = chat;
        if (this.o0 != null && this.b2 != null) {
            if (user == null) {
                if (chat != null) {
                    str = chat.title;
                } else {
                    return;
                }
            } else {
                str = user.first_name;
                if (TextUtils.isEmpty(str)) {
                    str = this.H3.last_name;
                }
            }
            if (str != null) {
                if (str.length() > 10) {
                    str = str.substring(0, 10);
                }
                this.G3 = false;
                String M0 = qo6.M0(2131745328, null);
                SpannableString spannableString = new SpannableString(qz6.n(M0, " ", str));
                spannableString.setSpan(new zw4(ord.v8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.o0.setSearchFieldCaption(spannableString);
                this.b2.getAdapter().U(null, 0, null, false, true);
                this.o0.setSearchFieldHint(null);
                this.o0.o();
                q57 mediaDataController = getMediaDataController();
                this.M3 = "";
                mediaDataController.b2("", this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, true, this.J3);
            }
        }
    }

    public final void Gc(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= kq7.w1(this.currentAccount).r4.A2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!mfe.h(this.currentAccount).p() && !kq7.w1(this.currentAccount).T3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = kq7.w1(i3).r4.G3.i;
                } else {
                    d = kq7.w1(i3).r4.H3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new ice(an.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    x51 b0 = x51.b0(this);
                    if (z) {
                        i = 2131743251;
                    } else {
                        i = 2131751271;
                    }
                    String M0 = qo6.M0(i, null);
                    if (z) {
                        i2 = 2131743250;
                    } else {
                        i2 = 2131751270;
                    }
                    q51 I = b0.I(2131624222, M0, an.L2(an.S2(qo6.M0(i2, null), -1, 2, new b10(this, (byte) 22), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void Gd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        u22 u22Var = this.C1;
        boolean z3 = false;
        if (u22Var != null) {
            int i5 = 2;
            if (this.zb) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            if ((i4 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            u22Var.b(6).c = z;
            ta7 ta7Var = u22Var.e[6];
            if (ta7Var != null) {
                ((vx1) ta7Var.b).b(z, true);
            }
            u22 u22Var2 = this.C1;
            if (this.zb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            u22Var2.b(5).c = z2;
            ta7 ta7Var2 = u22Var2.e[5];
            if (ta7Var2 != null) {
                ((vx1) ta7Var2.b).b(z2, true);
            }
        }
        this.P3 = i3;
        this.Q3 = i2;
        Hd();
        ip ipVar = this.o3;
        if (ipVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            ipVar.setClickable(z3);
            ViewPropertyAnimator animate = this.o3.animate();
            if (i3 > 0) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            animate.alpha(f).start();
        }
    }

    @Override
    public final List H() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (yg2.T(this.e)) {
            arrayList.add(new st4(qo6.M0(2131751535, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = qo6.M0(2131751532, null);
                } else {
                    M0 = qo6.M0(2131751533, null);
                }
            } else {
                M0 = qo6.M0(2131751534, null);
            }
            arrayList.add(new st4(qo6.a0(null, null, 2131751531, M0), new bq1(this, (byte) 8)));
            arrayList.add(new st4(qo6.M0(2131751530, null), new bq1(this, (byte) 9)));
        }
        if (this.f == null) {
            arrayList.add(new st4(qo6.M0(2131751540, null)));
            arrayList.add(new st4(qo6.M0(2131751539, null), 0.0f, 255.0f, new po("", (byte) 6)));
            arrayList.add(new st4(qo6.M0(2131751538, null), 1.0f, 10.0f, new l40(this)));
        }
        return arrayList;
    }

    public final void H4() {
        if (getParentLayout() == null) {
            return;
        }
        xf0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.q6, this.eb, this.db);
    }

    public final void H5() {
        FrameLayout frameLayout = this.j1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.Y.getInputBubbleHeight() + c + an.M(9.0f)) * (-0.5f));
        }
    }

    public final void H6(float f, float f2, float f3, Canvas canvas, boolean z) {
        float M = an.M(5.0f);
        RectF rectF = an.P;
        rectF.set(f, f2 - M, f3 + f, f2 + M);
        if (z) {
            canvas.drawRoundRect(rectF, M, M, this.n7);
        }
        canvas.drawRoundRect(rectF, M, M, this.m7);
        canvas.drawRoundRect(rectF, M, M, this.y7);
    }

    public final void H7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.H7():void");
    }

    public final void H8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, ar1 ar1Var) {
        String str3;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            a8e.M0(getParentActivity(), this, inputPeer, iArr[0], this.A5.N2, strArr[0], str3, charSequence, z, ar1Var, new bq1(this, (byte) 21)).q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Sd(true);
            }
        }
    }

    public final void H9() {
        if (!x5(this.e0.getSendButton())) {
            if (getMediaController().H(this.A5)) {
                getMediaController().l(true, true, false, false);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            tLMethod.peer = getMessagesController().n1(this.q6);
            if (this.B5 != null) {
                for (int i = 0; i < this.B5.d.size(); i++) {
                    tLMethod.id.add(Integer.valueOf(((vh7) this.B5.d.get(i)).i1()));
                }
            } else {
                tLMethod.id.add(Integer.valueOf(this.A5.i1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new jn(this, tLMethod, (byte) 16));
        }
    }

    public final boolean Ha(wf2 wf2Var, vh7 vh7Var) {
        wf2 wf2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean m1;
        fo l;
        Bitmap m;
        if (wf2Var == null) {
            int childCount = this.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof wf2) {
                    wf2Var2 = (wf2) childAt;
                    if (wf2Var2.getMessageObject().U(vh7Var)) {
                        break;
                    }
                }
            }
        }
        wf2Var2 = wf2Var;
        if (vh7.X4(vh7Var.k)) {
            Pb(vh7Var, true);
        }
        if (vh7.X4(vh7Var.k) && !vh7Var.N2(true) && pxa.v0 && vh7Var.B() && !dm3.B(vh7.E0(vh7Var.k)) && !vh7Var.z0 && !vh7Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            hk4 fileLoader = getFileLoader();
            TLRPC.Document I0 = vh7Var.I0();
            fileLoader.getClass();
            hk4.N.b(new p33(fileLoader, I0, vh7Var, (byte) 26));
        }
        PhotoViewer.s0().U1(null, this, this.Na);
        vh7 vh7Var2 = MediaController.x().y0;
        if (wf2Var2 != null && vh7Var2 != null && vh7.X4(vh7Var2.k)) {
            getFileLoader().f0(vh7Var2.I0(), false);
            if (vh7Var2.U(vh7Var) && (l = wf2Var2.getPhotoImage().l()) != null && this.U8 != null && this.Q8.getTag() != null && (m = l.m()) != null) {
                try {
                    Bitmap bitmap = this.U8.getBitmap(m.getWidth(), m.getHeight());
                    new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
            }
            MediaController.x().l(true, true, false, vh7Var2.U(vh7Var));
        }
        if (this.k4 == 1 && (vh7.X4(vh7Var.k) || vh7Var.D == 1)) {
            PhotoViewer.s0().n4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.R6.size();
            for (int i2 = 0; i2 < size; i2++) {
                vh7 vh7Var3 = (vh7) this.R6.get(i2);
                if (vh7.X4(vh7Var3.k) || vh7Var3.D == 1) {
                    arrayList.add(0, vh7Var3);
                }
            }
            m1 = PhotoViewer.s0().o1(arrayList, arrayList.indexOf(vh7Var), this.q6, 0L, c(), this.pb);
        } else {
            PhotoViewer s0 = PhotoViewer.s0();
            if (vh7Var.D != 0) {
                j = this.q6;
                j2 = this.i7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            m1 = s0.m1(vh7Var, this, j, j2, j3, this.pb);
            if (!m1 && z) {
                getFileLoader().g(vh7Var.I0());
            }
        }
        P7(false);
        MediaController.x().z0 = null;
        return m1;
    }

    public final void Hb(View view, vh7 vh7Var, vl9 vl9Var, View view2, float f, float f2, jm9 jm9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        jm9 jm9Var2;
        String str;
        TLRPC.Document e;
        vh7 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ai0 ai0Var;
        ueb uebVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!f8() && vh7Var != null) {
            if (getMessagesController().B2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (jm9Var != null && jm9Var.a) {
                T5(true);
                if (view == null) {
                    ai0Var = U6(vh7Var.i1(), true);
                } else {
                    ai0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (ai0Var != null) {
                        try {
                            ai0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = vh7Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -lgb.b(vh7Var).a;
                    TLRPC.ChatFull P0 = getMessagesController().P0(j);
                    if (P0 != null && !P0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
                        x51 b0 = x51.b0(this);
                        if (O0 != null) {
                            str2 = O0.title;
                        }
                        b0.Q(2131624238, 36, an.X2(qo6.a0(null, null, 2131744485, str2))).k(true);
                        return;
                    }
                    qgb qgbVar = sgb.v(this.currentAccount, false).B;
                    if (qgbVar != null) {
                        qgbVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.q6;
                    if (P0 != null && !P0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    njb njbVar = new njb(parentActivity, i3, j2, this, vh7Var, arrayList, z6, false, 0L, this.Na);
                    vh7Var.i1();
                    njbVar.O1 = this;
                    njbVar.P1 = ai0Var;
                    njbVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -lgb.b(vh7Var).a;
                TLRPC.ChatFull P02 = getMessagesController().P0(j3);
                if (P02 != null && !P02.paid_reactions_available) {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(j3));
                    x51 b02 = x51.b0(this);
                    if (O02 != null) {
                        str2 = O02.title;
                    }
                    b02.Q(2131624238, 36, an.X2(qo6.a0(null, null, 2131744485, str2))).k(true);
                    return;
                }
                qgb c0 = sgb.v(this.currentAccount, false).c0(vh7Var, this, 1L, true, true, null);
                if (c0 != null && (ai0Var instanceof ai0)) {
                    if (this.Gd == null) {
                        this.Gd = new ueb(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        uebVar = null;
                    } else {
                        ViewParent parent = this.Gd.getParent();
                        ueb uebVar2 = this.Gd;
                        if (parent != layoutContainer) {
                            an.F2(uebVar2);
                            layoutContainer.addView(this.Gd, tzg.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(uebVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.Gd.bringToFront();
                        }
                        uebVar = this.Gd;
                    }
                    uebVar.setMessageCell((ai0) ai0Var);
                    c0.o = uebVar;
                    uebVar.M = false;
                    uebVar.b(1.0f, null);
                    ai0Var.getLocationInWindow(new int[2]);
                    uebVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (ai0Var instanceof wf2) {
                        i = ((wf2) ai0Var).c0;
                    } else {
                        i = 0;
                    }
                    uebVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = vh7Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new w19((e) this, 24, true).show();
            } else {
                if (vh7Var.F2() && jm9Var != null) {
                    for (int i4 = 0; i4 < vh7Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = vh7Var.k.reactions.results.get(i4);
                        if (jm9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !yg2.V(chat) && !yg2.w(26, this.e)) {
                    sw2.v(null, 2131745147, x51.b0(this), 2131624007, 36);
                    return;
                }
                fm9.b(false);
                int size = vh7Var.z0().size();
                boolean V5 = vh7Var.V5(jm9Var, z2);
                int i1 = vh7Var.i1();
                long g1 = vh7Var.g1();
                fv6 fv6Var = this.U6;
                if (fv6Var.f(g1) != null && (b = ((qh7) fv6Var.f(vh7Var.g1())).b(9)) != null) {
                    i1 = b.i1();
                }
                int i5 = i1;
                if (V5) {
                    ai0 U6 = U6(i5, true);
                    if (!pxa.s1 && U6 != null && jm9Var != null && !getUserConfig().p() && size == 1) {
                        pxa.D(true);
                        long j4 = jm9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i7).r.get(jm9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = pn.e(i7, j4);
                        }
                        if (e != null) {
                            q51 q = x51.b0(this).q(e, qo6.M0(2131752142, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (vl9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        fm9.d(this, vl9Var, U6, view2, f, f2, jm9Var, i8, i2);
                    }
                }
                if (V5 && jm9Var != null && (str = jm9Var.f) != null) {
                    an.k2(qo6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(vh7Var.z0());
                wpa sendMessagesHelper = getSendMessagesHelper();
                if (V5) {
                    jm9Var2 = jm9Var;
                } else {
                    jm9Var2 = null;
                }
                ts1 ts1Var = new ts1(this, z4, z, i5, V5, vl9Var, f, f2, jm9Var, vh7Var);
                this.sd = ts1Var;
                sendMessagesHelper.r0(vh7Var, arrayList2, jm9Var2, z2, z3, this, ts1Var);
                if (z || z4) {
                    rd(vh7Var, true);
                    this.sd.run();
                }
                if (!z4) {
                    an.i3(this.sd, 50L);
                }
            }
        }
    }

    public final void Hc(boolean z) {
        if (this.V != null) {
            if (!an.S1() && !this.z4 && this.f == null) {
                Boolean bool = this.mc;
                if (bool == null) {
                    bool = Boolean.valueOf(il6.e(360928));
                    this.mc = bool;
                }
                if (bool.booleanValue()) {
                    this.lc = z;
                    return;
                }
            }
            int i = 4;
            if (this.l6 && pxa.c()) {
                if (z == this.lc) {
                    return;
                }
                this.lc = z;
                FrameLayout frameLayout = this.V;
                if (z) {
                    if (frameLayout.getVisibility() != 0) {
                        this.V.setVisibility(0);
                        this.V.setAlpha(0.0f);
                        this.V.setScaleX(0.3f);
                        this.V.setScaleY(0.3f);
                    }
                    this.V.animate().setListener(null).cancel();
                    this.V.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    return;
                }
                frameLayout.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new yr1(this, (byte) 4)).start();
                return;
            }
            this.lc = z;
            FrameLayout frameLayout2 = this.V;
            if (z) {
                i = 0;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void Hd() {
        ip ipVar = this.n3;
        if (ipVar != null) {
            boolean z = !qo6.a0;
            int i = this.P3;
            if (i < 0) {
                ipVar.c("", z, true);
            } else if (i == 0) {
                ipVar.c(qo6.M0(2131747736, null), z, true);
            } else if (this.K3) {
                ipVar.c(qo6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.k4 != 7 && !this.Pd.f) {
                ipVar.c(qo6.a0(null, null, 2131747394, Integer.valueOf(this.Q3 + 1), Integer.valueOf(this.P3)), z, true);
            } else {
                ipVar.c(qo6.G(i, "SearchMessagesResultCount", qo6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    public final void I4(vh7 vh7Var, boolean z) {
        J4(vh7Var, z, true);
    }

    public final void I5() {
        int i;
        float f = this.Rd.e;
        yq5 yq5Var = this.M1;
        int i2 = 8;
        if (yq5Var != null) {
            yq5Var.setAlpha(f);
            yq5 yq5Var2 = this.M1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            yq5Var2.setVisibility(i);
        }
        cw cwVar = this.e4;
        if (cwVar != null) {
            float f2 = 1.0f - f;
            cwVar.setAlpha(f2);
            cw cwVar2 = this.e4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            cwVar2.setVisibility(i2);
        }
    }

    public final void I6(Canvas canvas) {
        float f;
        t7 y7 = y7();
        if (y7 == null) {
            return;
        }
        View view = (View) y7.getParent();
        float x = this.actionBar.getX();
        n4e n4eVar = this.r0;
        if (n4eVar != null) {
            f = n4eVar.getProgress() * this.r0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (y7.getX() + (view.getX() + (x - f))) - this.r0.getX();
        float y = (y7.getY() + (view.getY() + this.actionBar.getY())) - this.r0.getY();
        Paint paint = this.dc;
        if (paint == null) {
            paint = new Paint(1);
            this.dc = paint;
        }
        paint.setColor(ord.q1(this.r0.getProgress(), getThemedColor(ord.X5)));
        canvas.drawCircle((y7.getWidth() / 2.0f) + x2, (y7.getHeight() / 2.0f) + y, an.M(23.0f), this.dc);
        canvas.save();
        canvas.translate(x2, y);
        y7.draw(canvas);
        canvas.restore();
    }

    public final boolean I7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.t6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    vh7 vh7Var = (vh7) sparseArrayArr[i].valueAt(i2);
                    if (vh7Var != null && (message = vh7Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void I8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (yg2.j(chat) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (userFull = this.z8) != null) {
                    z = userFull.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                String M0 = qo6.M0(2131743291, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131743292, null);
                alertDialog$Builder.j(qo6.M0(2131743293, null), new bo1(this, (byte) 24));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar);
            } else if (!this.a5.isEmpty()) {
                kq7.w1(this.currentAccount).c4.edit().putInt("pin_" + this.q6, ((Integer) this.a5.get(0)).intValue()).commit();
                zd(0, true);
            }
        }
    }

    public final void I9(qh7 qh7Var, vh7 vh7Var, int i, int i2) {
        if (qh7Var != null) {
            ArrayList arrayList = qh7Var.d;
            if (!arrayList.isEmpty()) {
                wpa.B(this.currentAccount).t((vh7) arrayList.get(0), this, i, i2);
                return;
            }
        }
        wpa.B(this.currentAccount).t(vh7Var, this, i, i2);
    }

    public final void Ia(boolean z) {
        yw5 yw5Var;
        int i;
        if (getParentActivity() != null && (yw5Var = this.parentLayout) != null && yw5Var.getLastFragment() == this && !this.a5.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            rx1 rx1Var = new rx1(bundle);
            rx1Var.a5 = new ArrayList(this.a5);
            rx1Var.c5 = new HashMap(this.c5);
            int size = this.a5.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.a5.get(i2);
                vh7 vh7Var = (vh7) this.c5.get(num);
                vh7 vh7Var2 = (vh7) this.L6[0].get(num.intValue());
                if (vh7Var == null) {
                    vh7Var = vh7Var2;
                } else if (vh7Var2 != null) {
                    vh7Var.z0 = vh7Var2.z0;
                    vh7Var.y0 = vh7Var2.y0;
                }
                if (vh7Var != null) {
                    rx1Var.c5.put(num, vh7Var);
                    rx1Var.Ad();
                }
            }
            rx1Var.i5 = this.i5;
            if (this.B4) {
                i = this.a5.size();
            } else {
                i = this.j5;
            }
            rx1Var.j5 = i;
            rx1Var.l5 = this.l5;
            rx1Var.z8 = this.z8;
            rx1Var.y8 = this.y8;
            rx1Var.w9 = new gv1(this, rx1Var);
            if (z) {
                presentFragmentAsPreview(rx1Var);
                w5();
                return;
            }
            presentFragment(rx1Var, false);
        }
    }

    public final void Ib() {
        ta7[] ta7VarArr;
        vx1 vx1Var;
        ux1 ux1Var;
        y5b y5bVar;
        dy1[] dy1VarArr;
        px1 px1Var = this.Na;
        if (px1Var != null) {
            px1Var.u();
        }
        et1 et1Var = this.H;
        if (et1Var != null) {
            et1Var.d();
        }
        et1 et1Var2 = this.y;
        if (et1Var2 != null) {
            et1Var2.d();
        }
        et1 et1Var3 = this.x;
        if (et1Var3 != null) {
            et1Var3.d();
        }
        et1 et1Var4 = this.I;
        if (et1Var4 != null) {
            et1Var4.d();
        }
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            eu1Var.updateColors();
        }
        z61 z61Var = this.c2;
        if (z61Var != null) {
            z61Var.M();
        }
        pt1 pt1Var = this.E0;
        if (pt1Var != null) {
            int childCount = pt1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof wf2) {
                    ((wf2) childAt).B0(0);
                } else if (childAt instanceof zn1) {
                    ((zn1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.p9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.p9.getContentView();
            int themedColor = getThemedColor(ord.A8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        cv8 cv8Var = this.S2;
        if (cv8Var != null) {
            cv8Var.d();
        }
        fu1 fu1Var = this.f0;
        if (fu1Var != null && fu1Var.getEditView() != null) {
            for (dy1 dy1Var : this.f0.getEditView().a) {
                if (dy1Var != null) {
                    dy1Var.d();
                }
            }
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.V();
        }
        yt1 yt1Var = this.q2;
        if (yt1Var != null) {
            yt1Var.updateColors();
        }
        kt1 kt1Var = this.t1;
        if (kt1Var != null) {
            kt1Var.updateColors();
        }
        ew1 ew1Var = this.q1;
        if (ew1Var != null && (y5bVar = ew1Var.P) != null) {
            y5bVar.invalidate();
        }
        v22 v22Var = this.f1;
        if (v22Var != null) {
            eo0 eo0Var = v22Var.s;
            if (eo0Var != null) {
                eo0Var.updateColors();
            }
            ord.v0(null, ord.X5, false);
            v22Var.invalidate();
        }
        czb czbVar = this.w1;
        if (czbVar != null) {
            czbVar.updateColors();
        }
        kt1 kt1Var2 = this.t1;
        if (kt1Var2 != null && kt1Var2.getTimeItem() != null) {
            this.t1.getTimeItem().invalidate();
        }
        wd2 wd2Var = this.Y;
        if (wd2Var != null) {
            wd2Var.updateColors();
        }
        u22 u22Var = this.C1;
        if (u22Var != null) {
            for (ta7 ta7Var : u22Var.e) {
                if (ta7Var != null && (ux1Var = (vx1Var = (vx1) ta7Var.b).b) != null) {
                    ux1Var.updateColors();
                    vx1Var.invalidate();
                }
            }
        }
        iu1 iu1Var = this.h1;
        if (iu1Var != null) {
            iu1Var.updateColors();
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((eo0) it.next()).updateColors();
        }
        this.q1.invalidate();
        Iterator it2 = this.J.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void Ic() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = qo6.M0(2131752600, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131752601, null);
        alertDialog$Builder.j(qo6.M0(2131745885, null), new bo1(this, (byte) 4));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        showDialog(dfVar);
    }

    public final void Id() {
        k6();
        String str = this.N3;
        if (str != null) {
            this.w2.e.setText(qo6.a0(null, null, 2131748996, str));
            this.e4.setEmptyView(this.w2);
            return;
        }
        this.e4.setEmptyView(null);
        this.w2.setVisibility(8);
    }

    public final void J4(defpackage.vh7 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.J4(vh7, boolean, boolean):void");
    }

    public final void J5() {
        if (this.q1 == null) {
            return;
        }
        this.Jd = R4(false);
        this.Kd = R4(true);
        this.Y.setInputBubbleHeight(this.Jd);
        xd();
        ed();
        F5();
        C5();
        H5();
        G5();
    }

    public final void J6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        vh7 vh7Var = this.M5;
        if (vh7Var != null && (message = vh7Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final boolean J7() {
        fw1 fw1Var = this.D9;
        if (fw1Var != null && fw1Var.w()) {
            return true;
        }
        return false;
    }

    public final void J8() {
        if (this.e2.getTag() != null && ((Integer) this.e2.getTag()).intValue() == 5) {
            if (!this.ld) {
                this.ld = true;
                kq7 messagesController = getMessagesController();
                long j = this.q6;
                lo1 lo1Var = new lo1(this, (byte) 2);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                TLRPC.InputPeer n1 = messagesController.n1(j);
                tLMethod.peer = n1;
                if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
                    lo1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tLMethod, new zl7(messagesController, j, lo1Var, (byte) 9));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.f2) {
            getMessagesController().b(0, 0, this.q6);
            o6();
            this.R3.j(23, this.q6, null);
            SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
            edit.putBoolean("dialog_bar_archived" + this.q6, false);
            edit.putBoolean("dialog_bar_block" + this.q6, false);
            edit.putBoolean("dialog_bar_report" + this.q6, false);
            edit.commit();
            Sd(false);
            c58 notificationsController = getNotificationsController();
            long j2 = this.q6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = c58.p(j2, c, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().K1(j2, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsController.getMessagesController().W.f(j2);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, c, true);
        } else if (this.e2.getTag() != null && ((Integer) this.e2.getTag()).intValue() == 4) {
            TLRPC.ChatFull chatFull = this.y8;
            if (chatFull != null && chatFull.participants != null) {
                fv6 fv6Var = new fv6();
                while (true) {
                    int size = this.y8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.y8;
                    if (i < size) {
                        fv6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        c66 c66Var = new c66(getParentActivity(), this.currentAccount, fv6Var, this.y8.id, this, this.Na);
                        c66Var.e2 = new bo1(this, (byte) 20);
                        c66Var.show();
                        return;
                    }
                }
            }
        } else if (this.e2.getTag() != null) {
            gc(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            ty2 ty2Var = new ty2(bundle);
            ty2Var.S = new bo1(this, (byte) 21);
            presentFragment(ty2Var);
        }
    }

    public final void J9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, o oVar) {
        try {
            fv6 fv6Var = new fv6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new vh7(this.currentAccount, tL_message, false, false));
            fv6Var.k(dm3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().S1().k.c(fv6Var, new xk1(fv6Var, oVar, (byte) 17), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void Ja(long j) {
        int i;
        boolean z;
        hba hbaVar;
        if (j != o7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            vb();
            this.C5 = null;
            this.R7 = 0;
            this.K7 = -1;
            this.H7 = false;
            this.I7 = true;
            this.E6.clear();
            if (j != 0) {
                i = 3;
            } else {
                i = 0;
            }
            this.k4 = i;
            this.w4 = j;
            if (i == 3) {
                iba J1 = getMessagesController().J1();
                long c = c();
                ArrayList arrayList = J1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        hbaVar = (hba) arrayList.get(i2);
                        if (hbaVar.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        hbaVar = null;
                        break;
                    }
                }
                if (hbaVar != null && !hbaVar.i) {
                    J1.f(c, null);
                }
            }
            X6();
            Pd(true);
            kt1 kt1Var = this.t1;
            if (kt1Var != null) {
                kt1Var.n(true);
                this.t1.b();
            }
            n4e n4eVar = this.r0;
            if (n4eVar != null) {
                n4eVar.setCurrentTopic(j);
                n4e n4eVar2 = this.r0;
                if (this.n0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                n4eVar2.setMenuAvailable(z);
            }
            Sd(true);
            fd(true);
            N7(true);
            M7(true);
            eu1 eu1Var = this.e0;
            if (eu1Var != null) {
                eu1Var.Q0(false);
                this.e0.F2(true);
            }
            N4(true, true);
            ix1 ix1Var = this.Ed;
            if (ix1Var != null && this.actionBar.r0) {
                ix1Var.k(null);
            }
        }
    }

    public final void Jb(TLRPC.Document document) {
        String W;
        if (document == null || (W = vh7.W(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = W.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        upa b = upa.b(W, this.q6, this.K5, this.q4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = h7();
        wpa.B(this.currentAccount).q0(b);
        K4();
    }

    public final void Jc() {
        String str;
        if (this.Qc != null) {
            return;
        }
        if (this.K5 != null) {
            str = getMessagesController().e1(this.K5.Y1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = qo6.M0(2131743260, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.a0(null, null, 2131743261, str));
        alertDialog$Builder.j(qo6.M0(2131751258, null), new bo1(this, (byte) 15));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new bo1(this, (byte) 16));
        dfVar.setOnDismissListener(new eo1(this, (byte) 7));
        this.Qc = alertDialog$Builder.o();
    }

    public final void Jd() {
        boolean z;
        if (this.C1 == null) {
            return;
        }
        if ((!getMediaDataController().c1.isEmpty() && this.L3 && !this.K3) || (this.k4 == 7 && this.h4 == 2 && !this.R6.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.C1.e(6, z, true);
        this.C1.e(5, z, true);
        if (z) {
            this.C1.e(1, false, true);
        } else {
            this.a8 = 0;
        }
        this.q1.invalidate();
    }

    @Override
    public final void K(final t17 t17Var, final sje sjeVar, final boolean z, final int i, final boolean z2, long j) {
        if (t17Var == null) {
            return;
        }
        this.Md.a(false, true);
        vh7 vh7Var = this.M5;
        if (vh7Var != null && vh7Var.D5() && !yg2.z(this.currentAccount, 24, vh7.E0(this.M5.k))) {
            kk7 kk7Var = this.D5;
            if (kk7Var == null) {
                kk7Var = kk7.b(this.M5.k.suggested_post);
            }
            if (!sgb.R(this.currentAccount, kk7Var.a)) {
                Lc(kk7Var);
                return;
            }
        }
        if (sjeVar != null && sjeVar.s) {
            ro1 ro1Var = new ro1(this, (byte) 17);
            this.N7 = ro1Var;
            an.i3(ro1Var, 3000L);
        }
        N6(t17Var.a, t17Var.n);
        dl.Y(this.currentAccount, a(), 1, new qhe() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                rx1 rx1Var = rx1.this;
                vh7 vh7Var2 = rx1Var.M5;
                t17 t17Var2 = t17Var;
                sje sjeVar2 = sjeVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (vh7Var2 != null && vh7Var2.D5()) {
                    kk7 kk7Var2 = rx1Var.D5;
                    if (kk7Var2 == null) {
                        kk7Var2 = kk7.b(rx1Var.M5.k.suggested_post);
                    }
                    kk7 kk7Var3 = kk7Var2;
                    if (t17Var2.b) {
                        k5 accountInstance = rx1Var.getAccountInstance();
                        String str = t17Var2.I;
                        String str2 = t17Var2.g;
                        TLRPC.Photo photo = t17Var2.e;
                        long j2 = rx1Var.q6;
                        vh7 vh7Var3 = rx1Var.M5;
                        vh7 vh7Var4 = rx1Var.q4;
                        gx1 gx1Var = rx1Var.I5;
                        ArrayList arrayList = t17Var2.n;
                        int i3 = t17Var2.x;
                        boolean z5 = t17Var2.M;
                        CharSequence charSequence = t17Var2.a;
                        wpa.a0(i3, i2, j2, t17Var2.y, l.longValue(), rx1Var.t7(), accountInstance, gx1Var, vh7Var3, vh7Var4, null, kk7Var3, rx1Var.h7(), sjeVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (t17Var2.h != null) {
                        wpa.Y(rx1Var.getAccountInstance(), t17Var2.h, t17Var2.c, null, rx1Var.q6, rx1Var.M5, rx1Var.q4, rx1Var.I5, t17Var2.n, t17Var2.r, null, t17Var2.x, null, sjeVar2, z3, i2, z4, t17Var2.a, rx1Var.h7(), t17Var2.y, l.longValue(), rx1Var.t7(), kk7Var3);
                    } else if (t17Var2.I != null) {
                        wpa.Y(rx1Var.getAccountInstance(), t17Var2.I, t17Var2.c, null, rx1Var.q6, rx1Var.M5, rx1Var.q4, rx1Var.I5, t17Var2.n, t17Var2.r, null, t17Var2.x, null, sjeVar2, z3, i2, z4, t17Var2.a, rx1Var.h7(), t17Var2.y, l.longValue(), rx1Var.t7(), kk7Var3);
                    }
                } else if (t17Var2.b) {
                    k5 accountInstance2 = rx1Var.getAccountInstance();
                    String str3 = t17Var2.I;
                    String str4 = t17Var2.g;
                    TLRPC.Photo photo2 = t17Var2.e;
                    long j3 = rx1Var.q6;
                    vh7 vh7Var5 = rx1Var.K5;
                    vh7 vh7Var6 = rx1Var.q4;
                    gx1 gx1Var2 = rx1Var.I5;
                    ArrayList arrayList2 = t17Var2.n;
                    int i4 = t17Var2.x;
                    vh7 vh7Var7 = rx1Var.M5;
                    boolean z6 = t17Var2.M;
                    CharSequence charSequence2 = t17Var2.a;
                    wpa.a0(i4, i2, j3, t17Var2.y, l.longValue(), rx1Var.t7(), accountInstance2, gx1Var2, vh7Var5, vh7Var6, vh7Var7, rx1Var.D5, rx1Var.h7(), sjeVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (t17Var2.h != null) {
                    wpa.Y(rx1Var.getAccountInstance(), t17Var2.h, t17Var2.c, null, rx1Var.q6, rx1Var.K5, rx1Var.q4, rx1Var.I5, t17Var2.n, t17Var2.r, null, t17Var2.x, rx1Var.M5, sjeVar2, z3, i2, z4, t17Var2.a, rx1Var.h7(), t17Var2.y, l.longValue(), rx1Var.t7(), rx1Var.D5);
                } else if (t17Var2.I != null) {
                    wpa.Y(rx1Var.getAccountInstance(), t17Var2.I, t17Var2.c, null, rx1Var.q6, rx1Var.K5, rx1Var.q4, rx1Var.I5, t17Var2.n, t17Var2.r, null, t17Var2.x, rx1Var.M5, sjeVar2, z3, i2, z4, t17Var2.a, rx1Var.h7(), t17Var2.y, l.longValue(), rx1Var.t7(), rx1Var.D5);
                }
                rx1Var.K4();
            }
        }, j);
    }

    public final void K4() {
        this.D5 = null;
        if (this.w4 == 0 || this.B4) {
            if (this.B4) {
                this.K5 = this.q4;
            } else {
                this.K5 = null;
            }
            this.I5 = null;
            eu1 eu1Var = this.e0;
            if (eu1Var != null) {
                eu1Var.e2(null, null, null);
            }
        }
        M7(false);
        if (this.k4 == 0) {
            getMediaDataController().G(this.q6, this.w4, true);
        }
    }

    public final void K5() {
        int i;
        rx1 rx1Var = this.Ma;
        if (rx1Var != null) {
            rx1Var.K5();
        }
        int M = an.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m + ((int) B7(an.M(7.0f)));
        pu1 pu1Var = this.H1;
        if (pu1Var != null) {
            i = an.M(pu1Var.I * 35.0f);
        } else {
            i = 0;
        }
        int M2 = an.M(e7() * 43.0f) + M + i;
        int M3 = an.M(60.0f) + ((int) this.w.d());
        cw cwVar = this.e4;
        if (cwVar != null) {
            cwVar.setPadding(0, M2, 0, M3);
        }
        yq5 yq5Var = this.M1;
        if (yq5Var != null) {
            yq5Var.e.setPadding(0, M2, 0, M3);
            yq5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        me meVar = this.d4;
        if (meVar != null) {
            i22 i22Var = (i22) meVar.b;
            i22Var.setFadeZoneTop(M2);
            i22Var.setFadeZoneBottom(M3);
        }
        it4 it4Var = this.v2;
        if (it4Var != null) {
            it4Var.setTranslationY(M2);
        }
        hmb hmbVar = this.w2;
        if (hmbVar != null) {
            hmbVar.a.setTranslationY(((M2 - M3) / 2.0f) + an.M(32.0f));
        }
    }

    public final n4e K6() {
        long c;
        boolean z;
        if (this.r0 == null && getParentActivity() != null && this.q1 != null) {
            n4e n4eVar = new n4e(getParentActivity(), this.currentAccount, a(), this.Na, new tu1(this));
            this.r0 = n4eVar;
            this.q1.addView(n4eVar, tzg.c(-1.0f, -1));
        }
        n4e n4eVar2 = this.r0;
        if (n4eVar2 != null) {
            if (n8()) {
                c = o7();
            } else {
                c = c();
            }
            n4eVar2.setCurrentTopic(c);
            n4e n4eVar3 = this.r0;
            if (this.n0 != null) {
                z = true;
            } else {
                z = false;
            }
            n4eVar3.setMenuAvailable(z);
        }
        return this.r0;
    }

    public final void K7() {
        o04 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.D()) {
                this.Sd.s(5, false, true);
                this.actionBar.C();
            } else {
                return;
            }
        }
        this.x6 = 0;
        this.A6 = 0;
        this.y6 = 0;
        this.C6 = 0;
        this.D6 = 0;
        this.B6 = 0;
        eu1 eu1Var = this.e0;
        if (eu1Var != null && (editField = eu1Var.getEditField()) != null) {
            if (this.e0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        fw1 fw1Var = this.D9;
        if (fw1Var != null) {
            fw1Var.e(true);
            SparseArray sparseArray = this.D9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        iv1 iv1Var = this.N9;
        if (iv1Var != null) {
            an.r(iv1Var.L);
            iv1Var.a();
        }
        eu1 eu1Var2 = this.e0;
        if (eu1Var2 != null) {
            eu1Var2.e0 = false;
        }
        this.O9 = false;
        if (this.fc != null) {
            S7();
        }
    }

    public final void K8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        rx1 rx1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic g;
        if (num.intValue() != c()) {
            this.Dd = false;
            to1 to1Var = this.Xc;
            if (to1Var != null) {
                an.r(to1Var);
                this.Xc.run();
                this.Xc = null;
            }
            by1 by1Var = this.ad;
            if (by1Var != null && num.intValue() == 0) {
                by1Var.b(0, 0L);
            }
            m5e m5eVar = this.k2;
            long intValue = num.intValue();
            ArrayList m = kq7.w1(m5eVar.e).m4.m(-m5eVar.f);
            if (m != null) {
                int size = m.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = m.get(i3);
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
            if (message == null && tL_forumTopic != null && (g = getMessagesController().m4.g(-a(), tL_forumTopic.id)) != null) {
                message = g.topicStartMessage;
                tL_forumTopic2 = g;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null || num.intValue() == 0) {
                this.ec = SystemClock.uptimeMillis();
                this.M7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    yb(c());
                } else if (c() == 0) {
                    yb(num.intValue());
                } else {
                    this.K7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                vb();
                this.C5 = null;
                this.R7 = 0;
                this.H7 = false;
                this.I7 = true;
                this.f8 = true;
                this.g8 = 0;
                this.i8 = null;
                this.E6.clear();
                this.c = false;
                if (message != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new vh7(getCurrentAccount(), message, false, false));
                    rx1Var = this;
                    rx1Var.cc(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    rx1Var = this;
                    rx1Var.v4 = null;
                    rx1Var.t4 = null;
                    rx1Var.q4 = null;
                    rx1Var.K5 = null;
                    rx1Var.E4 = 0;
                    rx1Var.F4 = 0;
                    rx1Var.G4 = 0;
                    rx1Var.w4 = 0L;
                    rx1Var.x4 = 0;
                    rx1Var.y4 = null;
                    rx1Var.B4 = false;
                    rx1Var.z4 = false;
                }
                zv1 zv1Var = rx1Var.H0;
                if (zv1Var != null) {
                    if (zv1Var.M >= 0 && !zv1Var.I()) {
                        zv1 zv1Var2 = rx1Var.H0;
                        zv1Var2.s(zv1Var2.M);
                    } else {
                        zv1 zv1Var3 = rx1Var.H0;
                        if (zv1Var3.M < 0 && zv1Var3.I()) {
                            rx1Var.H0.i(0);
                        }
                    }
                    rx1Var.H0.O();
                }
                rx1Var.X6();
                rx1Var.Pd(true);
                rx1Var.t1.n(true);
                if (tL_forumTopic2 != null) {
                    rx1Var.Vd();
                } else {
                    rx1Var.t1.b();
                }
                rx1Var.k2.setCurrentTopic(rx1Var.c());
                rx1Var.Sd(true);
                rx1Var.fd(true);
                rx1Var.getMessagesController().e5(-rx1Var.a(), rx1Var.c());
                rx1Var.kb();
                rx1Var.N7(true);
                rx1Var.M7(true);
                rx1Var.N4(true, true);
                if (rx1Var.e0 != null) {
                    if (!zfe.w(rx1Var.f)) {
                        rx1Var.e0.Q0(false);
                    }
                    rx1Var.e0.F2(true);
                }
                if (tL_forumTopic2 != null) {
                    rx1Var.getMessagesController().m4.l(rx1Var.q6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                rx1Var.E1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                rx1Var.F1 = i2;
                rx1Var.Cd(false);
                rx1Var.Bd(false);
                rx1Var.Td();
                ix1 ix1Var = rx1Var.Ed;
                if (ix1Var != null && rx1Var.actionBar.r0) {
                    ix1Var.k(null);
                }
                if (zfe.w(rx1Var.f)) {
                    rx1Var.getMediaDataController().M0(zs7.a(rx1Var.q6, num.intValue()), true);
                }
            }
        }
    }

    public final void K9() {
        kq7 messagesController = getMessagesController();
        long j = this.q6;
        long j2 = this.i7;
        int i = this.classGuid;
        int i2 = this.k4;
        long j3 = this.w4;
        int i3 = this.G4;
        int i4 = this.s6;
        this.s6 = i4 + 1;
        messagesController.l3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.B4);
    }

    public final void Ka(int i, boolean z) {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && yw5Var.getLastFragment() == this) {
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
            rx1 rx1Var = new rx1(bundle);
            if (this.B4) {
                jx4.a(rx1Var, zs7.a(a(), c()));
            }
            rx1Var.w9 = new lt1(this);
            presentFragment(rx1Var, false);
        }
    }

    public final void Kb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        wt1 wt1Var = this.b2;
        if (wt1Var == null) {
            return;
        }
        TLRPC.User user = wt1Var.getAdapter().A0;
        if (user != null) {
            j2 = user.id;
        } else {
            j2 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", botInlineResult.id);
        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
        hashMap.put("bot", String.valueOf(j2));
        TLRPC.User user2 = this.b2.getAdapter().A0;
        if (user2 == null) {
            str = "";
        } else {
            str = user2.username;
        }
        hashMap.put("bot_name", str);
        k5 accountInstance = getAccountInstance();
        long j3 = this.q6;
        vh7 vh7Var = this.K5;
        vh7 vh7Var2 = this.q4;
        wpa.R(i, j3, j, t7(), accountInstance, this.I5, vh7Var, vh7Var2, h7(), hashMap, botInlineResult, null, this, z);
        this.e0.setFieldText("");
        M7(false);
        getMediaDataController().x0(j2, false);
    }

    public final void Kc(View view, CharSequence charSequence, boolean z) {
        ns5 ns5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((ns5Var = this.F2) != null && ns5Var.c0)) {
                this.F2.v(an.X2(qo6.a0("SlowModeHint", null, 2131744838, charSequence)));
                if (z) {
                    this.F2.A(view, true);
                }
            }
        }
    }

    public final void Kd(String str) {
        if (this.k4 == 7 && !TextUtils.equals(this.N3, str)) {
            k6();
            Cc(true);
            this.N3 = str;
            this.M3 = str;
            k5(false);
            Q5(true);
            this.k7 = 0L;
            this.H7 = false;
            fr5.a(this.currentAccount).b(this.h4).a();
            this.f4.f();
            this.e4.requestLayout();
            if (this.e4.getLayoutManager() != null) {
                this.e4.getLayoutManager().m0(0);
            }
            Id();
            this.w2.e(true, true);
            X6();
        }
    }

    public final void L4(vh7 vh7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
        String M0 = qo6.M0(2131689472, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        if (vh7Var.D == 3) {
            dfVar.X = qo6.M0(2131747747, null);
        } else {
            dfVar.X = qo6.a0("NoHandleAppInstalled", null, 2131747774, vh7Var.I0().mime_type);
        }
        showDialog(dfVar);
    }

    public final void L5() {
        int i;
        float f = (1.0f - this.Pd.e) * (1.0f - this.Nd.e);
        this.C1.setTranslationX((1.0f - f) * an.M(80.0f));
        this.C1.setAlpha(f);
        u22 u22Var = this.C1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        u22Var.setVisibility(i);
    }

    public final void L6() {
        xh7 xh7Var;
        kk7 kk7Var = this.D5;
        if (kk7Var != null) {
            uc(kk7Var);
            return;
        }
        TLRPC.WebPage webPage = this.d6;
        if (webPage != null) {
            qc(true, webPage, false, true);
            return;
        }
        gx1 gx1Var = this.I5;
        vh7 vh7Var = this.K5;
        if (gx1Var != null) {
            tc(vh7Var, gx1Var);
        } else if (vh7Var != null && vh7Var != this.q4) {
            sc(vh7Var);
        } else {
            zh7 zh7Var = this.C5;
            if (zh7Var != null && (xh7Var = zh7Var.b) != null) {
                rc(xh7Var.e);
                return;
            }
            vh7 vh7Var2 = this.M5;
            if (vh7Var2 != null) {
                pc(true, null, vh7Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                qc(false, null, true, true);
            }
        }
    }

    public final void L7() {
        if (getUserConfig().p()) {
            x51.b0(this).c(qo6.M0(2131754481, null)).j();
            getMessagesController().o0(true);
            lb(this.A5);
            nb(this.A5);
            return;
        }
        showDialog(new w19((e) this, 3, true));
    }

    public final void L8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.ec = SystemClock.uptimeMillis();
            this.M7 = bool.booleanValue();
            if (l.longValue() == 0) {
                yb(c());
            } else if (c() == 0) {
                yb(l.longValue());
            } else {
                this.K7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            vb();
            this.C5 = null;
            this.R7 = 0;
            this.H7 = false;
            this.I7 = true;
            this.f8 = true;
            this.g8 = 0;
            this.i8 = null;
            this.E6.clear();
            this.w4 = l.longValue();
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-a(), l.longValue());
            if (l.longValue() != 0 && g != null) {
                int i3 = g.read_inbox_max_id;
                this.E4 = i3;
                this.F4 = g.read_outbox_max_id;
                this.G4 = Math.max(1, i3);
                getMessagesController().m4.l(this.q6, dm3.n(g.from_id));
            } else {
                this.v4 = null;
                this.t4 = null;
                this.q4 = null;
                this.K5 = null;
                this.E4 = 0;
                this.F4 = 0;
                this.G4 = 0;
                this.w4 = 0L;
                this.x4 = 0;
                this.y4 = null;
                this.B4 = false;
                this.z4 = false;
            }
            X6();
            Pd(true);
            this.t1.n(true);
            this.t1.b();
            this.k2.setCurrentTopic(l.longValue());
            Sd(true);
            fd(true);
            getMessagesController().e5(-a(), c());
            O7(true);
            M7(true);
            eu1 eu1Var = this.e0;
            if (eu1Var != null) {
                eu1Var.Q0(false);
                this.e0.F2(true);
            }
            N4(true, true);
            if (g != null) {
                i = g.unread_reactions_count;
            } else {
                i = 0;
            }
            this.E1 = i;
            if (g != null) {
                i2 = g.unread_poll_votes_count;
            } else {
                i2 = 0;
            }
            this.F1 = i2;
            Cd(false);
            Bd(false);
            Td();
            ix1 ix1Var = this.Ed;
            if (ix1Var != null && this.actionBar.r0) {
                ix1Var.k(null);
            }
        }
    }

    public final void L9(int i, Boolean bool, TLRPC.WebPage webPage, t8d t8dVar) {
        vh7 vh7Var;
        vh7 vh7Var2;
        if (this.tc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.d6 = webPage;
            String str = t8dVar.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.d6 = null;
                zh7 zh7Var = this.C5;
                if (zh7Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.e0.getFieldText();
                    vh7 vh7Var3 = this.K5;
                    if (vh7Var3 == this.q4) {
                        vh7Var2 = null;
                    } else {
                        vh7Var2 = vh7Var3;
                    }
                    zh7Var.e(i2, null, fieldText, vh7Var2, this.I5, this.M5);
                }
                L6();
                return;
            }
            boolean z = webPage instanceof TLRPC.TL_webPagePending;
            if (z) {
                this.f6 = str;
            }
            if (this.h != null && z) {
                webPage.url = str;
            }
            zh7 zh7Var2 = this.C5;
            if (zh7Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.e0.getFieldText();
                vh7 vh7Var4 = this.K5;
                if (vh7Var4 == this.q4) {
                    vh7Var = null;
                } else {
                    vh7Var = vh7Var4;
                }
                zh7Var2.e(i3, null, fieldText2, vh7Var, this.I5, this.M5);
            }
            qc(true, this.d6, false, true);
            return;
        }
        this.d6 = null;
        L6();
    }

    public final void La(TLRPC.Chat chat) {
        boolean z;
        ns5 ns5Var = this.O1;
        if (ns5Var != null && ns5Var.c0) {
            ns5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ns5 ns5Var2 = this.P1;
        if (ns5Var2 != null && ns5Var2.c0) {
            ns5Var2.f(true);
            z = true;
        }
        if (z) {
            an.i3(new xk1(this, chat, (byte) 16), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jv2 jv2Var = this.j0;
            if (jv2Var != null) {
                jv2Var.b(false);
            }
            t7 t7Var2 = this.o0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.ta) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.u0;
            if (r6Var2 != null && this.ua) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.v0 = true;
            Gd(0, 0, -1);
            fd(false);
            ImageView imageView = this.l3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.o0;
        if (t7Var6 != null) {
            this.td = true;
            this.p5 = false;
            t7Var6.G(false);
            this.td = false;
        }
        Gb(chat, null);
        zd(0, true);
    }

    public final void Lb(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.M5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Qb(i, arrayList, z);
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
        Qb(i, arrayList2, z);
    }

    public final void Lc(kk7 kk7Var) {
        if (this.M5 == null) {
            return;
        }
        new jk7(getParentActivity(), this.currentAccount, this.q6, kk7Var, this, getResourceProvider(), 0, new co1(this, (byte) 9)).show();
    }

    public final void Ld() {
        eu1 eu1Var;
        if (this.X != null) {
            this.L0.setBackground(null);
            this.L0.setOnClickListener(null);
            boolean z = true;
            if (this.k4 == 3 && o7() == 2666000) {
                this.L0.setText(qo6.M0(2131753836, null));
                this.X.setVisibility(0);
                this.b2.setVisibility(8);
                this.b2.setTag(null);
                td();
                czb czbVar = this.w1;
                if (czbVar != null) {
                    czbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !yg2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!yg2.p(chat2) && !yg2.u(chat2) && !yg2.s(chat2) && !yg2.v(chat2) && !yg2.l(chat2) && !yg2.o(chat2) && !yg2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!yg2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (yg2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231133).mutate();
                                    int i = ord.xi;
                                    mutate.setTint(getThemedColor(i));
                                    this.U0 = mutate;
                                    this.R0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, an.M(14.0f), an.M(14.0f));
                                    kr2 kr2Var = new kr2(null, mutate, an.M(-6.0f), an.M(-6.0f));
                                    int M = an.M(14.0f);
                                    int M2 = an.M(14.0f);
                                    kr2Var.e = M;
                                    kr2Var.f = M2;
                                    int M3 = an.M(14.0f);
                                    int M4 = an.M(14.0f);
                                    kr2Var.h = M3;
                                    kr2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(qo6.M0(2131753536, null)));
                                    spannableStringBuilder.setSpan(new zw4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(kr2Var, 1), 0, 1, 33);
                                    TextView textView = this.L0;
                                    int i2 = ord.c6;
                                    qsd.R(textView, ord.e0(0, ord.v0(null, i2, false)), null, qsd.M(i2), null);
                                    this.L0.setText(spannableStringBuilder);
                                    this.L0.setOnClickListener(new ho1(this, (byte) 1));
                                } else {
                                    this.L0.setText(qo6.M0(2131749193, null));
                                }
                            } else {
                                boolean F1 = an.F1(chat4.banned_rights);
                                TextView textView2 = this.L0;
                                if (F1) {
                                    textView2.setText(qo6.M0(2131745153, null));
                                } else {
                                    textView2.setText(qo6.a0("SendMessageRestricted", null, 2131745154, qo6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.X.setVisibility(0);
                            this.b2.setVisibility(8);
                            this.b2.setTag(null);
                            td();
                            czb czbVar2 = this.w1;
                            if (czbVar2 != null) {
                                czbVar2.f();
                            }
                        }
                    }
                }
                b6(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.r1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.L0.setText(qo6.M0(2131751052, null));
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        de9.q("AwaitingEncryption", null, 2131753711, new Object[]{w50.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.L0);
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.L0.setText(qo6.M0(2131751051, null));
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                        this.e0.setFieldText("");
                        getMediaDataController().G(this.q6, this.w4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.X.setVisibility(4);
                            if (!this.inPreviewMode && !this.yb && this.k4 != 3) {
                                this.e0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    p5();
                    Y4(false);
                } else {
                    this.X.setVisibility(4);
                    if (this.w1 != null && (eu1Var = this.e0) != null && eu1Var.O0()) {
                        this.w1.e();
                        return;
                    }
                    return;
                }
            }
            if (this.inPreviewMode) {
                this.X.setVisibility(4);
            }
            if (z) {
                this.e0.Q0(false);
                if (getParentActivity() != null) {
                    an.x1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    public final void M4() {
        long j;
        eh2 eh2Var = this.ya;
        if (eh2Var != null) {
            if (this.B4) {
                if (eh2Var.L != null) {
                    if (getParentLayout() != null) {
                        xf0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.v4, this.q6, this.eb, this.db);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.ya.L;
                    long j2 = this.q6;
                    int i = this.db;
                    int i2 = this.eb;
                    if (getParentLayout() != null) {
                        xf0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.ya.a);
                    bundle.putInt("dialog_filter_id", this.ya.b);
                    bundle.putBoolean("pulled", true);
                    rx1 g = jx4.g(this, -this.q6, this.ya.L, 0, bundle);
                    g.Aa = true;
                    fe = true;
                    presentFragment(g, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = eh2Var.K;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                H4();
                eh2 eh2Var2 = this.ya;
                TLRPC.Chat chat3 = eh2Var2.K;
                long j4 = eh2Var2.d0;
                int i3 = eh2Var2.a;
                int i4 = eh2Var2.b;
                if (getParentLayout() != null) {
                    xf0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.ya.K;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.ya.a);
                bundle2.putInt("dialog_filter_id", this.ya.b);
                bundle2.putBoolean("pulled", true);
                kq7.w1(this.currentAccount).c4.edit().remove("diditem" + this.ya.d0).apply();
                rx1 rx1Var = new rx1(bundle2);
                ArrayList arrayList = this.jc;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.jc;
                    rx1Var.jc = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                rx1Var.Aa = true;
                fe = true;
                presentFragment(rx1Var, true);
            }
        }
    }

    public final void M5() {
        rx1 rx1Var = this.Ma;
        if (rx1Var != null) {
            rx1Var.M5();
        }
        float f = 0.0f;
        if (!this.yb) {
            f = an.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float B7 = B7(an.M(7.0f)) + f;
        if (this.k2 != null) {
            B7 += C7(i5e.a);
        }
        if (this.H1 != null) {
            B7 += an.M(35.0f) * this.H1.I;
        }
        this.d0.setFadeZoneTop((int) ((e7() * an.M(43.0f)) + B7));
    }

    public final void M7(boolean z) {
        qc(false, null, false, z);
    }

    public final void M8(int i) {
        this.actionBar.setSubtitle(qo6.G(i, "messages", new Object[0]));
    }

    public final void M9(CharSequence charSequence, kq7 kq7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        rce[] rceVarArr;
        if (this.c6 != 0) {
            getConnectionsManager().cancelRequest(this.c6, true);
            this.c6 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = an.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (rceVarArr = (rce[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), rce.class)) != null && rceVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (rce rceVar : rceVarArr) {
                    arrayList.add(rceVar.getURL());
                }
            }
            if (arrayList != null && this.e6 != null && arrayList.size() == this.e6.size()) {
                boolean z3 = true;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) this.e6.get(i))) {
                        z3 = false;
                    }
                }
                if (z3 && !z2) {
                    return;
                }
            }
            this.e6 = arrayList;
        } catch (Exception e) {
            mk4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                an.h3(new bq1(this, (byte) 7));
                return;
            }
        }
        if (arrayList == null) {
            an.h3(new bq1(this, (byte) 6));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && kq7Var.E2 == 2) {
            an.h3(new cp1(this, kq7Var, charSequence, z));
            return;
        }
        t8d t8dVar = new t8d();
        if (str instanceof String) {
            charSequence2 = str;
            t8dVar.message = charSequence2;
        } else {
            charSequence2 = str.toString();
            t8dVar.message = charSequence2;
        }
        TLRPC.WebPage webPage = this.d6;
        if (webPage == null || !charSequence2.equals(webPage.displayedText)) {
            int i2 = this.tc + 1;
            this.tc = i2;
            hq1 hq1Var = new hq1(this, i2, t8dVar, (byte) 0);
            HashMap hashMap = this.uc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.uc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(t8dVar.message);
            if (webPage2 != null) {
                hq1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            o oVar = new o(this, t8dVar, hq1Var, (byte) 6);
            if (this.c6 != 0) {
                getConnectionsManager().cancelRequest(this.c6, true);
            }
            this.c6 = getConnectionsManager().sendRequestTyped(t8dVar, new oc((byte) 0), new vi2(this, oVar, (byte) 7));
            getConnectionsManager().bindRequestToGuid(this.c6, this.classGuid);
        }
    }

    public final void Ma(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        t7 t7Var;
        int i2;
        ns5 ns5Var = this.O1;
        if (ns5Var != null && ns5Var.c0) {
            ns5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ns5 ns5Var2 = this.P1;
        if (ns5Var2 != null && ns5Var2.c0) {
            ns5Var2.f(true);
            z = true;
        }
        if (z) {
            an.i3(new do1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            t7 t7Var2 = this.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = this.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jv2 jv2Var = this.j0;
            if (jv2Var != null) {
                jv2Var.b(false);
            }
            if ((this.w4 == 0 || (i2 = this.k4) == 3 || i2 == 8) && (t7Var = this.o0) != null) {
                t7Var.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.ta) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.u0;
            if (r6Var2 != null && this.ua) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.v0 = true;
            Gd(0, 0, -1);
            fd(false);
        }
        if ((this.w4 == 0 || this.B4 || (i = this.k4) == 3 || i == 8) && !zfe.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.p5 = z2;
            t7 t7Var6 = this.o0;
            if (t7Var6 != null) {
                t7Var6.G(z2);
            }
        }
        t7 t7Var7 = this.o0;
        if (t7Var7 != null) {
            t7Var7.P(str, false);
        }
        q57 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.M3 = str2;
        mediaDataController.b2(str2, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, !TextUtils.isEmpty(str), this.J3);
        zd(0, true);
    }

    public final void Mb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (y5()) {
            if (!TextUtils.isEmpty(str)) {
                upa b = upa.b(str, this.q6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = h7();
                b.Q = j;
                b.L = z2;
                b.S = 0L;
                b.T = t7();
                b.V = this.D5;
                wpa.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                upa g = upa.g((TLRPC.User) obj, this.q6, null, null, null, null, z, i, 0);
                g.K = h7();
                g.Q = j2;
                g.L = z2;
                g.S = 0L;
                g.T = t7();
                g.V = this.D5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            K4();
        }
    }

    public final void Mc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.fc == null) {
            wu1 wu1Var = new wu1(this, this, getParentActivity(), this.currentAccount, this.Na);
            this.fc = wu1Var;
            wu1Var.setPadding(an.M(4.0f), an.M(24.0f), an.M(4.0f), an.M(0.0f));
            this.fc.setDelegate(new xu1(this));
            this.fc.setTop(true);
            int i2 = 0;
            this.fc.setClipChildren(false);
            this.fc.setClipToPadding(false);
            this.fc.setVisibility(0);
            wu1 wu1Var2 = this.fc;
            if (wu1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745434;
            } else {
                i = 2131745433;
            }
            wu1Var2.setHint(qo6.M0(i, null));
            this.q1.addView(this.fc, tzg.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.fc.m(null, null, true);
            this.fc.setTranslationY(-an.M(12.0f));
            this.fc.setScaleY(0.4f);
            this.fc.setScaleX(0.4f);
            this.fc.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(d93.h).start();
            Md();
            wu1 wu1Var3 = this.fc;
            float f = this.ca;
            pu1 pu1Var = this.H1;
            if (pu1Var != null) {
                i2 = pu1Var.getCurrentHeight();
            }
            wu1Var3.setTranslationY(f + i2);
        }
    }

    public final void Md() {
        boolean z;
        int i;
        int i2;
        nh7 nh7Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.t6;
        if (i3 == 0) {
            ArrayList<vh7> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    vh7 vh7Var = (vh7) sparseArrayArr[i4].valueAt(i5);
                    if (vh7Var.J2()) {
                        qh7 D7 = D7(vh7Var);
                        if (D7 != null) {
                            nh7Var = D7.e(vh7Var);
                        } else {
                            nh7Var = null;
                        }
                        if (nh7Var != null) {
                            if (!nh7Var.h) {
                            }
                        }
                    }
                    arrayList.add(vh7Var);
                }
            }
            wu1 wu1Var = this.fc;
            if (wu1Var != null) {
                wu1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.fc.getSelectedReactions().isEmpty();
                z = !isEmpty;
                wu1 wu1Var2 = this.fc;
                if (isEmpty) {
                    i2 = 2131745434;
                } else {
                    i2 = 2131745433;
                }
                wu1Var2.setHint(qo6.M0(i2, null));
                an.i3(new b10(this, (byte) 4), 120L);
            } else {
                z = !vl9.f(arrayList).isEmpty();
            }
            t7 i6 = this.actionBar.v(null).i(28);
            if (i6 != null) {
                if (z) {
                    i = 2131231911;
                } else {
                    i = 2131231913;
                }
                tj9 tj9Var = i6.y;
                if (tj9Var != null && i6.H != i) {
                    i6.H = i;
                    an.Q3(tj9Var, i);
                }
            }
        }
        if (this.Ha != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                arrayList2.add((vh7) sparseArray.valueAt(i7));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                arrayList2.add((vh7) sparseArray2.valueAt(i8));
            }
            this.Ha.setSelectedMessages(arrayList2);
        }
    }

    @Override
    public final boolean N() {
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            if (!eu1Var.G7) {
                y12 y12Var = eu1Var.d2;
                if (y12Var != null && y12Var.isShown()) {
                    return true;
                }
                return false;
            }
            eu1Var.u8 = SystemClock.uptimeMillis();
            eu1Var.v8 = true;
            if (SystemClock.uptimeMillis() - eu1Var.x8 > 500) {
                eu1Var.k3();
            }
            tj9 tj9Var = eu1Var.k1;
            if (tj9Var != null) {
                tj9Var.setAlpha(0.0f);
            }
            wd2 I0 = eu1Var.I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            eu1Var.h8 = 1.0f;
            ValueAnimator valueAnimator = eu1Var.i8;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (eu1Var.R7 != null) {
                eu1Var.l3(1000L);
            }
            try {
                eu1Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            eu1Var.invalidate();
            return true;
        }
        return false;
    }

    public final void N4(boolean z, boolean z2) {
        long j;
        TLRPC.DraftMessage U;
        Long l;
        r7c r7cVar;
        TLRPC.Message message;
        long j2;
        vh7 vh7Var;
        TLRPC.TL_forumTopic g;
        TLRPC.Message message2;
        vh7 vh7Var2;
        String str;
        int Z;
        TLRPC.SuggestedPost suggestedPost;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        ao aoVar;
        TLRPC.InputReplyTo inputReplyTo;
        long j5;
        TLRPC.Message message3;
        Pair pair;
        Long l2;
        TLRPC.DraftMessage draftMessage;
        if (this.e0 != null) {
            int i2 = this.k4;
            int i3 = 8;
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == o7())) {
                long j6 = 0;
                if (this.k4 == 8) {
                    if (yg2.p0(this.e)) {
                        if (this.w4 == 0 && yg2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                gx1 gx1Var = null;
                gx1 gx1Var2 = null;
                gx1Var = null;
                gx1Var = null;
                gx1Var = null;
                if (d8()) {
                    fv6 fv6Var = (fv6) getMediaDataController().x1.f(this.q6);
                    if (fv6Var != null && fv6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(fv6Var.j(0)), fv6Var.n(0));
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
                    U = draftMessage;
                    l = l2;
                } else {
                    q57 mediaDataController = getMediaDataController();
                    long j7 = this.q6;
                    if (this.k4 == 3) {
                        j = 0;
                    } else {
                        j = this.w4;
                    }
                    U = mediaDataController.U(j7, j);
                    l = null;
                }
                eu1 eu1Var = this.e0;
                if (U != null) {
                    r7cVar = U.rich_message;
                } else {
                    r7cVar = null;
                }
                eu1Var.setRichDraftPreview(r7cVar);
                l57 V = q57.e0(this.currentAccount).V(this.q6, c());
                if (U != null && (inputReplyTo = U.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    q57 mediaDataController2 = getMediaDataController();
                    long j8 = this.q6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.w4;
                    }
                    fv6 fv6Var2 = (fv6) mediaDataController2.y1.f(j8);
                    if (fv6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) fv6Var2.f(j5);
                    }
                    message = message3;
                } else {
                    message = null;
                }
                if ((!z2 || U == null) && this.e0.getFieldText() != null && (this.k4 != 0 || getUserConfig().e() != a() || U == null || this.od >= U.date)) {
                    if (z && U == null) {
                        this.e0.setFieldText("");
                        this.e0.setEffectId(0L);
                        M7(true);
                    }
                } else if (V != null) {
                    this.e0.setVoiceDraft(V);
                } else if (U != null) {
                    this.od = U.date;
                    eu1 eu1Var2 = this.e0;
                    eu1Var2.P3 = null;
                    eu1Var2.Q3 = !U.no_webpage;
                    boolean isEmpty = U.entities.isEmpty();
                    ?? r11 = U.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(U.entities, q57.j2);
                        int i4 = 0;
                        while (i4 < U.entities.size()) {
                            TLRPC.MessageEntity messageEntity = U.entities.get(i4);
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
                                            hqd hqdVar = new hqd(obj, 0);
                                            int i5 = messageEntity.offset;
                                            q57.f(hqdVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            hqd hqdVar2 = new hqd(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            q57.f(hqdVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            hqd hqdVar3 = new hqd(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            q57.f(hqdVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            hqd hqdVar4 = new hqd(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            q57.f(hqdVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            rce rceVar = new rce(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(rceVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            hqd hqdVar5 = new hqd(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            q57.f(hqdVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            gj9.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.e0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                mk4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                aoVar = new ao(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                aoVar = new ao(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(aoVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        hqd hqdVar6 = new hqd(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        q57.f(hqdVar6, i13, messageEntity.length + i13, r11, true);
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
                            sce sceVar = new sce(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(sceVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.e0.W1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.e0.setSelection(U.message.indexOf(10) + 1);
                        an.i3(new vr1(this, (byte) 3), 700L);
                    }
                    this.e0.setEffectId(U.effect);
                    if (U != null && (suggestedPost = U.suggested_post) != null) {
                        kk7 b = kk7.b(suggestedPost);
                        this.D5 = b;
                        uc(b);
                    }
                    vh7Var = this.K5;
                    if (vh7Var != null || this.q4 == vh7Var) {
                        if (message == null && ((vh7Var2 = this.q4) == null || vh7Var2.i1() != message.id)) {
                            vh7 vh7Var3 = new vh7(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.K5 = vh7Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = U.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            vh7.E0(vh7Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = vh7Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            gx1Var2 = obj7;
                                        }
                                        this.I5 = gx1Var2;
                                    } else {
                                        String str2 = inputReplyTo2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = inputReplyTo2.quote_offset;
                                        }
                                        TLRPC.Message message4 = vh7Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Z = vh7.Z(i16, str, str2)) >= 0) {
                                            vh7.E0(vh7Var3.k);
                                            gx1Var = new gx1(Z, str2.length() + Z, vh7Var3);
                                        }
                                        this.I5 = gx1Var;
                                    }
                                }
                            }
                            o5(false);
                            gx1 gx1Var3 = this.I5;
                            vh7 vh7Var4 = this.K5;
                            if (gx1Var3 != null) {
                                tc(vh7Var4, gx1Var3);
                            } else {
                                sc(vh7Var4);
                            }
                            fd(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (g = getMessagesController().m4.g(this.e.id, l.longValue())) != null && (message2 = g.topicStartMessage) != null) {
                            vh7 vh7Var5 = new vh7(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.K5 = vh7Var5;
                            vh7Var5.j1 = g;
                            sc(vh7Var5);
                            fd(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (U != null) {
                    kk7 b2 = kk7.b(suggestedPost);
                    this.D5 = b2;
                    uc(b2);
                }
                vh7Var = this.K5;
                if (vh7Var != null) {
                }
                if (message == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void N5() {
        if (this.f1 != null) {
            this.f1.setPadding(an.M(7.0f) + ((int) ((1.0f - e7()) * (1.0f - this.Pd.e) * x7())), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        }
    }

    public final void N6(CharSequence charSequence, ArrayList arrayList) {
        if (this.M5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            vh7 vh7Var = this.M5;
            if (!isEmpty) {
                vh7Var.y1 = charSequence;
                vh7Var.z1 = arrayList;
            } else if (vh7Var.R3()) {
                vh7 vh7Var2 = this.M5;
                vh7Var2.y1 = "";
                vh7Var2.z1 = new ArrayList();
            } else {
                eu1 eu1Var = this.e0;
                if (eu1Var != null) {
                    this.M5.y1 = eu1Var.getFieldText();
                    vh7 vh7Var3 = this.M5;
                    if (vh7Var3.y1 == null && !TextUtils.isEmpty(vh7Var3.k.message)) {
                        this.M5.y1 = "";
                    }
                }
            }
        }
    }

    public final void N7(boolean z) {
        if (this.q3.getTag() != null && !this.w3) {
            if (!this.C3 || this.y3) {
                this.q3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.z3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.z3.playTogether(ObjectAnimator.ofFloat(this.q3, View.ALPHA, 0.0f));
                    this.z3.addListener(new yr1(this, (byte) 6));
                    this.z3.setStartDelay(this.t3);
                    this.z3.start();
                } else {
                    AnimatorSet animatorSet2 = this.z3;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                        this.z3 = null;
                    }
                    this.q3.setAlpha(0.0f);
                }
                this.t3 = (short) 500;
            }
        }
    }

    public final void N8(int i) {
        if (i != 0) {
            an.h3(new qo1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(qo6.M0(2131747761, null));
        }
    }

    public final void N9(int i, vh7 vh7Var) {
        if (i == 1) {
            ?? tLMethod = new TLMethod();
            tLMethod.id = getMessagesController().u1(this.f);
            getConnectionsManager().sendRequest(tLMethod, new sp1(this, (byte) 2));
            return;
        }
        upa g = upa.g(getUserConfig().f(), this.q6, vh7Var, this.q4, null, null, true, 0, 0);
        g.K = h7();
        wpa.B(this.currentAccount).q0(g);
        if (this.k4 == 0) {
            oa(false);
        }
        M7(false);
    }

    public final void Na(TLRPC.User user) {
        boolean z;
        ns5 ns5Var = this.O1;
        if (ns5Var != null && ns5Var.c0) {
            ns5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ns5 ns5Var2 = this.P1;
        if (ns5Var2 != null && ns5Var2.c0) {
            ns5Var2.f(true);
            z = true;
        }
        if (z) {
            an.i3(new uq1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jv2 jv2Var = this.j0;
            if (jv2Var != null) {
                jv2Var.b(false);
            }
            t7 t7Var2 = this.o0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.ta) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.u0;
            if (r6Var2 != null && this.ua) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.v0 = true;
            Gd(0, 0, -1);
            fd(false);
            ImageView imageView = this.l3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.o0;
        if (t7Var6 != null) {
            this.td = true;
            this.p5 = false;
            t7Var6.G(false);
            this.td = false;
        }
        Gb(null, user);
        zd(0, true);
    }

    public final void Nb(int i, ArrayList arrayList, boolean z, boolean z2) {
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
                t17 t17Var = (t17) obj;
                ?? obj2 = new Object();
                if (!t17Var.b && (str2 = t17Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = t17Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = t17Var.c;
                obj2.f = t17Var.g;
                obj2.p = t17Var.d();
                obj2.o = t17Var.b;
                obj2.q = t17Var.i();
                obj2.z = t17Var.m;
                obj2.A = t17Var.P;
                CharSequence charSequence = t17Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = t17Var.n;
                obj2.j = t17Var.r;
                obj2.h = t17Var.x;
                obj2.k = t17Var.s;
                obj2.r = t17Var.L;
                obj2.x = t17Var.c();
                arrayList2.add(obj2);
                t17Var.e();
            }
            N6(((vpa) arrayList2.get(0)).d, ((vpa) arrayList2.get(0)).i);
            wpa.W(getAccountInstance(), arrayList2, this.q6, this.K5, this.q4, null, this.I5, z2, true, null, null, z, i, 0, ((vpa) arrayList2.get(0)).t, null, h7(), 0L, false, 0L, t7(), this.D5, null, false);
            K4();
            eu1 eu1Var = this.e0;
            if (eu1Var != null) {
                eu1Var.setFieldText("");
            }
        }
        if (i != 0) {
            int i4 = this.l4;
            if (i4 == -1) {
                this.l4 = 0;
            } else {
                i2 = i4;
            }
            this.l4 = arrayList.size() + i2;
            Fd(true);
        }
    }

    public final void Nc(vh7 vh7Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().I2(vh7.E0(vh7Var.k))) {
            TLRPC.Message message = vh7Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = vh7Var.C2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = vh7Var.v;
                    if (vh7Var.C2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = vh7Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && pxa.H <= 2 && !this.O9 && this.P9 <= this.e0.getTop() - an.M(60.0f)) {
                    this.O9 = true;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    int i = pxa.H + 1;
                    pxa.H = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.N9 == null) {
                        iv1 iv1Var = new iv1(this, this.Na, getParentActivity());
                        this.N9 = iv1Var;
                        this.q1.addView(iv1Var, tzg.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.N9.c();
                }
            }
        }
    }

    public final void Nd() {
        u22 u22Var;
        r6 r6Var;
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            if (this.k4 != 1 && !this.z4 && !q8()) {
                u22Var = null;
            } else {
                u22Var = this.C1;
            }
            eu1Var.setSideButtonsForAttach(u22Var);
            boolean q8 = q8();
            if (this.cc != q8) {
                this.cc = q8;
                t7 t7Var = this.n0;
                if ((t7Var != null && t7Var.getVisibility() == 0) || ((r6Var = this.k0) != null && r6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.r0 && !aVar.D()) {
                        if (this.e0.O0() && TextUtils.isEmpty(this.e0.getSlowModeTimer()) && !q8()) {
                            r6 r6Var2 = this.k0;
                            if (r6Var2 != null) {
                                r6Var2.e(0);
                            }
                            t7 t7Var2 = this.n0;
                            if (t7Var2 != null) {
                                t7Var2.setVisibility(8);
                            }
                            jv2 jv2Var = this.j0;
                            if (jv2Var != null) {
                                jv2Var.b(true);
                            }
                        } else {
                            r6 r6Var3 = this.k0;
                            if (r6Var3 != null) {
                                r6Var3.e(8);
                            }
                            t7 t7Var3 = this.n0;
                            if (t7Var3 != null) {
                                t7Var3.setVisibility(0);
                            }
                            jv2 jv2Var2 = this.j0;
                            if (jv2Var2 != null) {
                                jv2Var2.b(false);
                            }
                        }
                        kt1 kt1Var = this.t1;
                        if (kt1Var != null) {
                            kt1Var.o0 = false;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean O() {
        return this.H8;
    }

    public final boolean O4() {
        if (!yg2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!zfe.w(user) || !user.bot_forum_sidebar) {
                if (!zfe.w(this.f) && !yg2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void O5() {
        float f = this.ca;
        pu1 pu1Var = this.H1;
        if (pu1Var != null) {
            pu1Var.setTranslationY(f);
            f += an.M(35.0f) * this.H1.I;
        }
        cu1 cu1Var = this.I1;
        if (cu1Var != null) {
            cu1Var.setTranslationY(f);
        }
        float e7 = (e7() * an.M(43.0f)) + f;
        m5e m5eVar = this.k2;
        i5e i5eVar = i5e.a;
        if (m5eVar != null) {
            m5eVar.setSideMenuBackgroundMarginTop((e7() * B7(an.M(7.0f))) + e7);
            float C7 = C7(i5eVar);
            float a = ttg.a(this.Pd.e);
            float e72 = e7();
            e7 += ttg.a(Math.min(x0h.a(ttg.a(a), 0.0f, 1.0f), x0h.a(ttg.a(e72), 0.0f, 1.0f))) * C7;
        }
        v22 v22Var = this.f1;
        if (v22Var != null) {
            v22Var.setTranslationY((e7 - an.M(5.0f)) - (e7() * C7(i5eVar)));
        }
    }

    public final void O6() {
        CharSequence charSequence;
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            charSequence = eu1Var.getFieldText();
        } else {
            charSequence = null;
        }
        N6(charSequence, null);
    }

    public final void O7(boolean z) {
        if (this.r3.getTag() != null && !this.x3) {
            if (!this.D3 || this.y3) {
                this.r3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B3, 0.0f);
                    this.A3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.A3.addUpdateListener(new mo1(this, (byte) 0));
                    this.A3.addListener(new yr1(this, (byte) 8));
                    this.A3.setStartDelay(this.t3);
                    this.A3.start();
                } else {
                    ValueAnimator valueAnimator = this.A3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.A3 = null;
                    }
                    this.B3 = 0.0f;
                    md();
                }
                this.t3 = (short) 500;
            }
        }
    }

    public final void O8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(this.q6);
                tLMethod.offset_date = this.U7 + 86400;
                tLMethod.limit = 1;
                getConnectionsManager().sendRequest(tLMethod, new jn(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(qo6.M0(2131747761, null));
        }
    }

    public final void O9() {
        this.Ka = null;
        this.E0.setOnInterceptTouchListener(null);
        Ub(this.q1, true);
        fj2.e(this.currentAccount).a.clear();
    }

    public final void Oa(y66 y66Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) y66Var.H;
        pg2 pg2Var = new pg2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new sa7(this, y66Var, false, (byte) 13), getResourceProvider());
        pg2Var.e(this.q6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(pg2Var.f);
        y66Var.J0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final zi2 Ob(vh7 vh7Var) {
        if (vh7Var != null && !vh7Var.Z3() && vh7Var.w4() && vh7Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(vh7Var.i1(), this.q6);
            vh7Var.I0 = true;
            if (vh7Var.a4() || (!vh7Var.r4() && !vh7Var.e5())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(vh7Var);
                ud(arrayList, true);
            }
            return new zi2(this, T, vh7Var, (byte) 14);
        }
        return null;
    }

    public final void Oc(boolean z, boolean z2) {
        eu1 eu1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.L2 != null) && this.k4 == 0 && (eu1Var = this.e0) != null && eu1Var.getAudioVideoButtonContainer() != null && this.e0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                ns5 ns5Var = this.L2;
                boolean z3 = false;
                if (ns5Var == null) {
                    int indexOfChild = this.q1.indexOfChild(this.Y);
                    if (indexOfChild != -1) {
                        ns5Var = D4(310.0f, 3, indexOfChild + 1, false);
                        this.L2 = ns5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    ns5Var.f(true);
                    return;
                }
                eu1 eu1Var2 = this.e0;
                if (eu1Var2.W2 && !eu1Var2.V0()) {
                    z3 = true;
                }
                ns5 ns5Var2 = this.L2;
                if (z3) {
                    if (z2) {
                        i = 2131748932;
                    } else {
                        i = 2131748934;
                    }
                    ns5Var2.v(qo6.M0(i, null));
                } else {
                    ns5Var2.v(qo6.M0(2131748933, null));
                }
                this.L2.A(this.e0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Od(boolean z, boolean z2) {
        boolean z3;
        vh7 vh7Var;
        boolean z4;
        float f;
        rve rveVar;
        if (this.fragmentView != null && !this.N5) {
            int childCount = this.E0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.E0.getChildAt(i);
                    if (childAt instanceof zn1) {
                        zn1 zn1Var = (zn1) childAt;
                        vh7 messageObject = zn1Var.getMessageObject();
                        if (this.k8 != Integer.MAX_VALUE && messageObject != null && messageObject.i1() == this.k8 && (zn1Var instanceof jk2)) {
                            jk2 jk2Var = (jk2) zn1Var;
                            if (jk2Var.l0()) {
                                tve tveVar = jk2Var.H0;
                                if (!tveVar.h0 && (tveVar.e0 == 0 || (rveVar = tveVar.d0) == null || rveVar.c())) {
                                    tveVar.n();
                                    rve rveVar2 = tveVar.d0;
                                    rveVar2.v = 600L;
                                    rveVar2.b = -1L;
                                    rveVar2.c = -1L;
                                    tveVar.e0 = SystemClock.elapsedRealtime();
                                    tveVar.f0 = false;
                                    tveVar.a.invalidate();
                                }
                            }
                        }
                    }
                    if (childAt instanceof wf2) {
                        wf2 wf2Var = (wf2) childAt;
                        vh7 messageObject2 = wf2Var.getMessageObject();
                        if (this.Q8 != null && ((messageObject2.s4() || vh7.X4(messageObject2.k)) && !messageObject2.f5() && MediaController.x().H(messageObject2))) {
                            ImageReceiver photoImage = wf2Var.getPhotoImage();
                            this.Q8.setTranslationX(wf2Var.getX() + photoImage.O0);
                            this.Q8.setTranslationY((this.E0.getY() + ((wf2Var.getY() + wf2Var.getPaddingTop()) + photoImage.P0)) - this.Q8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q8.getLayoutParams();
                            boolean s4 = messageObject2.s4();
                            hu1 hu1Var = this.Q8;
                            float f2 = 1.0f;
                            if (s4) {
                                hu1Var.setTag(2131296593, null);
                                if (layoutParams.width != an.g3(p8(), pxa.B0) || layoutParams.height != an.g3(p8(), pxa.B0)) {
                                    int g3 = an.g3(p8(), pxa.B0);
                                    layoutParams.height = g3;
                                    layoutParams.width = g3;
                                    this.S8.setResizeMode(0);
                                    this.Q8.setLayoutParams(layoutParams);
                                }
                                float g32 = (an.g3(p8(), pxa.B0) + (an.x << 1)) / an.g3(p8(), pxa.B0);
                                float g33 = wf2Var.getPhotoImage().Q0 / an.g3(p8(), pxa.B0);
                                if (this.Q8.getScaleX() != g33) {
                                    this.Q8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.Q8.setPivotX(0.0f);
                                this.Q8.setPivotY(0.0f);
                                this.Q8.setScaleX(g33);
                                this.Q8.setScaleY(g33);
                                TLRPC.Document I0 = messageObject2.I0();
                                if (I0 != null && messageObject2.V1(f7a.a(I0.id)) != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                this.Q8.setClipToOutline(!z4);
                                TextureView textureView = this.U8;
                                if (z4) {
                                    f = 1.0f;
                                } else {
                                    f = g32;
                                }
                                textureView.setScaleX(f);
                                TextureView textureView2 = this.U8;
                                if (!z4) {
                                    f2 = g32;
                                }
                                textureView2.setScaleY(f2);
                            } else {
                                hu1Var.setClipToOutline(true);
                                this.Q8.setTag(2131296593, photoImage);
                                if (layoutParams.width != photoImage.Q0 || layoutParams.height != photoImage.R0) {
                                    this.S8.setResizeMode(3);
                                    layoutParams.width = (int) photoImage.Q0;
                                    layoutParams.height = (int) photoImage.R0;
                                    this.Q8.setLayoutParams(layoutParams);
                                }
                                this.U8.setScaleX(1.0f);
                                this.U8.setScaleY(1.0f);
                            }
                            this.fragmentView.invalidate();
                            this.Q8.invalidate();
                            z3 = true;
                        }
                    }
                    i++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (z && this.Q8 != null && (vh7Var = MediaController.x().y0) != null && vh7Var.T == 0) {
                if (!z3) {
                    if (this.F3 && vh7.X4(vh7Var.k)) {
                        MediaController.x().l(true, true, false, false);
                        return;
                    }
                    this.Q8.setTranslationY((-an.g3(p8(), pxa.B0)) - 100);
                    this.fragmentView.invalidate();
                    if (vh7Var.s4() || vh7.X4(vh7Var.k)) {
                        if (!this.F3 && MediaController.x().L0 == null) {
                            if (z2) {
                                l(vh7Var.i1(), 0, false, 0, true, 0);
                                return;
                            }
                            return;
                        }
                        MediaController.x().i0(false);
                        return;
                    }
                    return;
                }
                MediaController.x().i0(true);
                if (!vh7Var.s4() && !this.V8) {
                    this.E0.invalidate();
                }
            }
        }
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        boolean z;
        int i2;
        int i3;
        i22 i22Var;
        if (i == 0) {
            sa();
            return;
        }
        int i4 = 2;
        int i5 = 4;
        boolean z2 = true;
        int i6 = 0;
        if (i == 1) {
            View view = this.Z;
            if (view != null) {
                view.setAlpha(f);
                View view2 = this.Z;
                if (f > 0.0f) {
                    i5 = 0;
                }
                view2.setVisibility(i5);
            }
            if (f < 1.0f) {
                z2 = false;
            }
            if (!z2) {
                i4 = 0;
            }
            pt1 pt1Var = this.E0;
            if (pt1Var != null && pt1Var.getLayerType() != i4) {
                this.E0.setLayerType(i4, null);
            }
            if (Build.VERSION.SDK_INT < 28 && (i22Var = this.d0) != null && i22Var.getLayerType() != i4) {
                this.d0.setLayerType(i4, null);
            }
        } else if (i == 2) {
            sa();
            L5();
            tx8 tx8Var = this.Wd;
            if (tx8Var != null) {
                tx8Var.setAnimatedVisibility(this.Nd.e);
            }
        } else {
            int i7 = 8;
            if (i == 3) {
                bp0 bp0Var = this.Od;
                float f3 = 1.0f - bp0Var.e;
                this.f1.setAlpha(f3);
                v22 v22Var = this.f1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                v22Var.setVisibility(i3);
                float f4 = 1.0f - bp0Var.e;
                m5e m5eVar = this.k2;
                if (m5eVar != null) {
                    m5eVar.setAlpha(f4);
                    m5e m5eVar2 = this.k2;
                    if (f4 <= 0.0f) {
                        i6 = 8;
                    }
                    m5eVar2.setVisibility(i6);
                }
            } else if (i == 4) {
                me meVar = this.d4;
                bp0 bp0Var2 = this.Pd;
                if (meVar != null) {
                    float f5 = bp0Var2.e;
                    meVar.setAlpha(f5);
                    me meVar2 = this.d4;
                    if (f5 > 0.0f) {
                        i7 = 0;
                    }
                    meVar2.setVisibility(i7);
                }
                if (bp0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                i22 i22Var2 = this.d0;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                i22Var2.setVisibility(i2);
                E5();
                if (bp0Var2.e >= 1.0f) {
                    z2 = false;
                }
                pt1 pt1Var2 = this.E0;
                if (z2) {
                    i5 = 0;
                }
                pt1Var2.setVisibility(i5);
                L5();
                O5();
                N5();
                this.glassEngine.g();
            } else if (i == 5) {
                D5();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                I5();
            }
        }
    }

    public final ArrayList P4(ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        ArrayList arrayList2 = this.K4;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vh7 vh7Var = (vh7) arrayList.get(i2);
            if (i2 <= 0 || vh7Var.g1() == 0 || vh7Var.g1() != ((vh7) arrayList.get(i2 - 1)).g1()) {
                while (i < arrayList2.size() && (((vh7) arrayList2.get(i)).k.date < vh7Var.k.date || (i > 0 && ((vh7) arrayList2.get(i)).g1() != 0 && ((vh7) arrayList2.get(i)).g1() == ((vh7) arrayList2.get(i - 1)).g1()))) {
                    arrayList3.add((vh7) arrayList2.get(i));
                    i++;
                }
            }
            arrayList3.add(vh7Var);
        }
        if (z) {
            while (i < arrayList2.size()) {
                arrayList3.add((vh7) arrayList2.get(i));
                i++;
            }
        }
        arrayList2.subList(0, i).clear();
        return arrayList3;
    }

    public final void P5() {
        ArrayList arrayList;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i;
        vh7 vh7Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.S6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            fv6 fv6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.R6;
                if (i3 >= size) {
                    break;
                }
                vh7 vh7Var2 = (vh7) sparseArray.valueAt(i3);
                if (vh7Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(vh7Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = vh7Var2.C.k.fwd_from) != null && vh7.F1(messageFwdHeader.saved_from_peer) == this.q6 && (i = vh7Var2.C.k.fwd_from.channel_post) != 0 && (vh7Var = (vh7) this.L6[i2].get(i)) != null && (messageReplies = vh7Var.k.replies) != null) {
                        messageReplies.replies++;
                        vh7Var.k1 = true;
                        TLRPC.Message message = vh7Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (vh7.F1(vh7Var.k.replies.recent_repliers.get(i4)) == vh7.F1(peer)) {
                                vh7Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        vh7Var.k.replies.recent_repliers.add(i2, peer);
                        if (!vh7Var2.Z3()) {
                            vh7Var.k.replies.max_id = vh7Var2.i1();
                        }
                        at7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int i1 = vh7Var.i1();
                        TLRPC.MessageReplies messageReplies2 = vh7Var.k.replies;
                        messagesStorage.a.b(new wq7(messagesStorage, i1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (vh7Var.J2()) {
                            qh7 qh7Var = (qh7) this.U6.f(vh7Var.g1());
                            if (qh7Var != null) {
                                ArrayList arrayList4 = qh7Var.d;
                                if (fv6Var == null) {
                                    fv6Var = new fv6();
                                }
                                fv6Var.k(qh7Var.a, qh7Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((vh7) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.H0 != null && (indexOf = arrayList.indexOf(vh7Var)) >= 0) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(Integer.valueOf(indexOf + this.H0.N));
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
            if (this.H0 != null) {
                if (fv6Var != null) {
                    int m = fv6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        qh7 qh7Var2 = (qh7) fv6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((vh7) w50.g(1, qh7Var2.d));
                        if (indexOf2 >= 0) {
                            zv1 zv1Var = this.H0;
                            if (!zv1Var.R) {
                                zv1Var.m(indexOf2 + zv1Var.N, qh7Var2.d.size());
                            }
                        }
                    }
                }
                if (arrayList3 != null && !this.H0.R) {
                    int size5 = arrayList3.size();
                    for (int i8 = 0; i8 < size5; i8++) {
                        this.H0.g(((Integer) arrayList3.get(i8)).intValue());
                    }
                }
            }
        }
    }

    public final void P6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.y8 != null && !yg2.r0(chat) && !this.e.creator) {
            TLRPC.ChatFull chatFull = this.y8;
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
                int size = this.y8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant2 = this.y8.participants.participants.get(i);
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

    public final void P7(boolean z) {
        if (!z) {
            ns5 ns5Var = this.F2;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            ns5 ns5Var2 = this.z2;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
            }
            ns5 ns5Var3 = this.B2;
            if (ns5Var3 != null) {
                ns5Var3.f(true);
            }
        }
        ns5 ns5Var4 = this.E2;
        if (ns5Var4 != null) {
            ns5Var4.f(true);
        }
        ns5 ns5Var5 = this.D2;
        if (ns5Var5 != null) {
            ns5Var5.f(true);
        }
        ns5 ns5Var6 = this.M2;
        if (ns5Var6 != null) {
            ns5Var6.f(true);
        }
        ns5 ns5Var7 = this.N2;
        if (ns5Var7 != null) {
            ns5Var7.f(true);
        }
        ns5 ns5Var8 = this.G2;
        if (ns5Var8 != null) {
            ns5Var8.f(true);
        }
        ns5 ns5Var9 = this.H2;
        if (ns5Var9 != null) {
            ns5Var9.f(true);
        }
        nte nteVar = this.O2;
        if (nteVar != null) {
            nteVar.f(true);
        }
        ns5 ns5Var10 = this.c1;
        if (ns5Var10 != null) {
            ns5Var10.f(true);
        }
        ns5 ns5Var11 = this.e1;
        if (ns5Var11 != null) {
            ns5Var11.f(true);
        }
        ns5 ns5Var12 = this.d1;
        if (ns5Var12 != null) {
            ns5Var12.f(true);
        }
    }

    public final ng2 P8(Context context) {
        pg2 pg2Var = new pg2(context, this.currentAccount, this.n0.getPopupLayout().getSwipeBack(), false, new mt1(this), getResourceProvider());
        this.B1 = pg2Var;
        pg2Var.e(this.q6, c(), null);
        return this.B1.f;
    }

    public final void P9() {
        TLRPC.ChatFull chatFull = this.y8;
        if (chatFull != null && !this.N5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = a41.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    bo1 bo1Var = new bo1(this, (byte) 13);
                    bo1 bo1Var2 = new bo1(this, (byte) 14);
                    Pattern pattern = dl.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String z2 = an.z2(null, 2131624054);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new sk((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(k0c.e(an.M(320.0f), an.M(127.17949f), z2)));
                    frameLayout.addView(view, tzg.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    df dfVar = alertDialog$Builder.a;
                    dfVar.Z = frameLayout;
                    dfVar.P0 = 0.3974359f;
                    dfVar.V = qo6.M0(2131749223, null);
                    dfVar.X = an.X2(qo6.M0(2131749224, null));
                    alertDialog$Builder.j(qo6.M0(2131749225, null), bo1Var);
                    alertDialog$Builder.g(qo6.M0(2131752532, null), bo1Var2);
                    showDialog(dfVar);
                }
            }
        }
    }

    public final void Pa(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.t1.e(true, false);
            } else if (getMessagesController().r2(j)) {
                showDialog(new it2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new rx1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.t1.e(true, false);
                return;
            }
            e n0 = iu0.n0(this.currentAccount, j);
            if (n0 != null) {
                presentFragment(n0);
                return;
            }
            Bundle j2 = qz6.j(j, "user_id");
            if (this.h != null && j == this.f.id) {
                j2.putLong("dialog_id", this.q6);
            }
            ProfileActivity profileActivity = new ProfileActivity(j2, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
                i = 1;
            }
            profileActivity.V3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final bp1 Pb(vh7 vh7Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (vh7Var != null && !vh7Var.Z3() && vh7Var.w4()) {
            TLRPC.Message message = vh7Var.k;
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
                        getMessagesController().C3(this.q6, i2, vh7Var.k.random_id);
                        return null;
                    }
                    getMessagesController().D3(this.q6, vh7Var.i1(), null, i2, 0L, z2);
                    return null;
                }
                return new bp1(this, vh7Var, (byte) 7);
            }
        }
        return null;
    }

    public final boolean Pc(vh7 vh7Var) {
        if (this.k4 == 0 && vh7Var != null && vh7Var.n5()) {
            return true;
        }
        return false;
    }

    public final void Pd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Pd(boolean):void");
    }

    public final int Q4(int i) {
        vh7 messageObject;
        int i2;
        int height = this.E0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View b1 = this.E0.b1(i);
            if (b1 == null) {
                break;
            }
            if (b1 instanceof wf2) {
                wf2 wf2Var = (wf2) b1;
                messageObject = wf2Var.getMessageObject();
                i2 = wf2Var.getAdditionalPaddingHeight();
            } else if (b1 instanceof zn1) {
                messageObject = ((zn1) b1).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long g1 = messageObject.g1();
                boolean Z3 = messageObject.Z3();
                if (j != 0 && j != g1) {
                    break;
                }
                height = Math.min(height, b1.getTop());
                i3 = Math.max(i3, b1.getBottom() - i2);
                if (!Z3) {
                    continue;
                } else if (g1 == 0) {
                    break;
                } else {
                    j = g1;
                }
            } else {
                continue;
            }
            i++;
        }
        return Math.max(0, i3 - height);
    }

    public final void Q5(boolean z) {
        boolean z2;
        jb();
        if (this.Lb) {
            this.Lb = false;
            this.Mb = false;
            st1 st1Var = this.G0;
            if (st1Var != null) {
                st1Var.G = true;
            }
        }
        this.R6.clear();
        this.O6.clear();
        this.P6.clear();
        this.E6.clear();
        this.U6.b();
        this.K4.clear();
        this.C4 = false;
        zv1 zv1Var = this.H0;
        if (zv1Var != null) {
            if (zv1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Hc(z2);
        }
        pt1 pt1Var = this.E0;
        if (pt1Var != null) {
            pt1Var.setEmptyView(null);
        }
        for (int i = 0; i < 2; i++) {
            this.L6[i].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr = this.W6;
            int[] iArr2 = this.V6;
            if (encryptedChat == null) {
                iArr2[i] = Integer.MAX_VALUE;
                iArr[i] = Integer.MIN_VALUE;
            } else {
                iArr2[i] = Integer.MIN_VALUE;
                iArr[i] = Integer.MAX_VALUE;
            }
            this.X6[i] = Integer.MIN_VALUE;
            this.Y6[i] = 0;
            this.Z6[i] = false;
            this.a7[i] = false;
            this.b7[i] = true;
        }
        if (z) {
            this.f8 = true;
            this.e7 = true;
            this.d7 = true;
            this.h8 = false;
        }
        this.q5 = false;
        this.R7 = 0;
        this.Q7 = false;
        this.h7 = 0;
        this.i8 = null;
        this.c8 = 0;
        this.d8 = false;
        this.Z7 = false;
        zv1 zv1Var2 = this.H0;
        if (zv1Var2 != null && !zv1Var2.R) {
            zv1Var2.J(false);
        }
    }

    public final void Q6(defpackage.vh7 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Q6(vh7, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void Q7() {
        ValueAnimator valueAnimator = this.kc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        zn1 zn1Var = this.s3;
        if (zn1Var != null && zn1Var.getTag() != null) {
            this.s3.setTag(null);
            zn1 zn1Var2 = this.s3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new io1(this, zn1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, zn1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.kc = ofFloat;
            ofFloat.start();
        }
    }

    public final void Q8() {
        if (kq7.w1(this.currentAccount).t2(this.q6, c(), null)) {
            Rd(true);
            an.i3(new b10(this, (byte) 13), 150L);
            this.n0.U(null, null);
            if (getParentActivity() != null) {
                x51.z(this, 4, 0, this.Na).j();
                return;
            }
            return;
        }
        View view = this.x1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void Q9(TLRPC.TL_game tL_game, vh7 vh7Var, String str, long j) {
        Dc(tL_game, vh7Var, str, false, j);
        SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Qa(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = wpa.q(1, str);
            PhotoViewer.s0().U1(null, this, this.Na);
            ArrayList arrayList = new ArrayList();
            t17 t17Var = new t17(0, str, 0, true, 0, 0);
            t17Var.a = charSequence;
            arrayList.add(t17Var);
            if (PhotoViewer.s0().W0()) {
                PhotoViewer.s0().B(false, false);
            }
            PhotoViewer.s0().p1(arrayList, 0, 0, false, new kv1(this, q, arrayList), this);
            return;
        }
        N6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.q6;
        vh7 vh7Var = this.K5;
        vh7 vh7Var2 = this.q4;
        wpa.a0(0, 0, j, 0L, 0L, t7(), accountInstance, this.I5, vh7Var, vh7Var2, this.M5, this.D5, h7(), null, null, str, null, null, null, null, true, false, false);
        K4();
    }

    public final void Qb(int i, ArrayList arrayList, boolean z) {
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
                    mk4.g(e, true);
                }
            }
            if (!a41.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String V0 = an.V0(uri);
                if (V0 == null) {
                    String uri3 = uri.toString();
                    String o = MediaController.o(-1L, uri, "file");
                    if (o == null) {
                        jc();
                    } else {
                        str = uri3;
                        V0 = o;
                    }
                } else {
                    str = V0;
                }
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    arrayList3 = new ArrayList();
                }
                ArrayList arrayList6 = arrayList2;
                ArrayList arrayList7 = arrayList3;
                arrayList6.add(V0);
                arrayList7.add(str);
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
            }
        }
        if (arrayList2 == null && arrayList4 == null) {
            return;
        }
        O6();
        wpa.U(i, this.q6, 0L, 0L, 0L, getAccountInstance(), this.I5, null, this.K5, this.q4, this.M5, null, null, h7(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        M7(false);
    }

    public final void Qc(float f) {
        View view = this.E9;
        if (view instanceof wf2) {
            ((wf2) view).setSlidingOffset(f);
        } else if (view instanceof jk2) {
            ((jk2) view).setWalletSlidingOffset(f);
        }
    }

    public final void Qd() {
        Rd(false);
    }

    @Override
    public final long R() {
        return this.i7;
    }

    public final float R4(boolean z) {
        float f;
        float f2;
        float f3;
        eu1 eu1Var = this.e0;
        float f4 = 0.0f;
        if (eu1Var != null) {
            if (z) {
                f = eu1Var.k9;
            } else {
                f = eu1Var.j9;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, an.M(44.0f));
        float M = an.M(44.0f);
        bp0 bp0Var = this.Nd;
        bsh bshVar = this.Sd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(bshVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(bshVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (bp0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) bshVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = bp0Var.e;
            f3 = f5;
        }
        if (!this.yb && !isInPreviewMode()) {
            return an.V1(Math.max(an.V1(M, max, f3) * f2, an.M(44.0f)), -an.M(7.0f), f4);
        }
        return an.V1(M, max, f3) * f2;
    }

    public final void R5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        boolean z2;
        int i;
        ArrayList arrayList = this.K4;
        int[] iArr = this.X6;
        fv6 fv6Var = this.U6;
        SparseArray sparseArray = this.P6;
        SparseArray[] sparseArrayArr = this.L6;
        ArrayList arrayList2 = this.R6;
        HashMap hashMap = this.O6;
        int[] iArr2 = this.W6;
        char c = 0;
        if (z) {
            if (a41.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.e7);
                sb.append(" minMessage=");
                sb.append(iArr2[0]);
                sb.append(" topMessage=");
                w50.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i2 = dialog.top_message;
            int i3 = iArr2[0];
            if (i2 > i3) {
                this.c8 = Math.max(i3 + 1, dialog.read_inbox_max_id);
            }
            this.b7[0] = false;
            this.c7 = false;
            zv1 zv1Var = this.H0;
            if (zv1Var != null && zv1Var.J < 0) {
                zv1Var.i(0);
            }
            if (this.k4 == 0 && this.h == null) {
                ArrayList arrayList3 = new ArrayList();
                int i4 = 0;
                while (true) {
                    if (i4 < arrayList2.size()) {
                        vh7 vh7Var = (vh7) arrayList2.get(i4);
                        if (!vh7Var.l0 && vh7Var.i1() != 0) {
                            if (vh7Var.i1() > 0) {
                                i = vh7Var.k.date;
                                break;
                            } else if (!vh7.r3(vh7Var.i1())) {
                                arrayList3.add(0, vh7Var);
                            }
                        }
                        i4++;
                    } else {
                        i = 0;
                        break;
                    }
                }
                if (!arrayList3.isEmpty() && i != 0) {
                    int i5 = 0;
                    while (i5 < arrayList3.size()) {
                        vh7 vh7Var2 = (vh7) arrayList3.get(i5);
                        int indexOf = arrayList2.indexOf(vh7Var2);
                        arrayList2.remove(indexOf);
                        SparseArray sparseArray2 = sparseArrayArr[c];
                        char c2 = c;
                        int i1 = vh7Var2.i1();
                        int[] iArr3 = iArr;
                        String str = vh7Var2.W;
                        sparseArray2.remove(i1);
                        this.P4.remove(vh7Var2);
                        ArrayList arrayList4 = (ArrayList) hashMap.get(str);
                        if (arrayList4 != null) {
                            arrayList4.remove(vh7Var2);
                            if (arrayList4.isEmpty()) {
                                hashMap.remove(str);
                                sparseArray.remove(vh7Var2.X);
                                if (indexOf < arrayList2.size() && ((vh7) arrayList2.get(indexOf)).l0) {
                                    arrayList2.remove(indexOf);
                                }
                            }
                        }
                        if (vh7Var2.g1() != 0) {
                            fv6Var.l(vh7Var2.g1());
                        }
                        i5++;
                        c = c2;
                        iArr = iArr3;
                    }
                    boolean z3 = c;
                    iArr[z3 ? 1 : 0] = i;
                    arrayList.addAll(arrayList3);
                    zv1 zv1Var2 = this.H0;
                    if (zv1Var2 != null) {
                        zv1Var2.J(z3);
                    }
                }
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i6 = dialog2.unread_count;
            this.G6 = i6;
            this.I6 = dialog2.unread_mentions_count;
            if (this.H6 != i6) {
                u22 u22Var = this.C1;
                if (u22Var != null) {
                    u22Var.c(1, i6, this.k6);
                }
                this.H6 = this.G6;
                wd();
            }
            int i7 = this.I6;
            int i8 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i7 != i8) {
                this.I6 = i8;
                z2 = false;
                if (i8 <= 0) {
                    this.I6 = 0;
                    this.J6 = true;
                    Bc(false);
                } else {
                    u22 u22Var2 = this.C1;
                    if (u22Var2 != null) {
                        u22Var2.c(2, i8, true);
                    }
                    Bc(true);
                }
            } else {
                z2 = false;
            }
            t5(z2);
            return;
        }
        arrayList2.clear();
        this.E6.clear();
        hashMap.clear();
        sparseArray.clear();
        fv6Var.b();
        arrayList.clear();
        this.C4 = false;
        for (int i9 = 1; i9 >= 0; i9--) {
            sparseArrayArr[i9].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr4 = this.V6;
            if (encryptedChat == null) {
                iArr4[i9] = Integer.MAX_VALUE;
                iArr2[i9] = Integer.MIN_VALUE;
            } else {
                iArr4[i9] = Integer.MIN_VALUE;
                iArr2[i9] = Integer.MAX_VALUE;
            }
            iArr[i9] = Integer.MIN_VALUE;
            this.Y6[i9] = 0;
            this.t6[i9].clear();
            this.u6[i9].clear();
            this.v6[i9].clear();
        }
        K7();
        zd(0, true);
        if (this.K8 != null) {
            this.K8 = null;
            eu1 eu1Var = this.e0;
            if (eu1Var != null) {
                eu1Var.Q1(null, true, false);
            }
        }
        if (this.V != null) {
            Hc(false);
            b6(false);
            this.E0.setEmptyView(this.j1);
        }
        zv1 zv1Var3 = this.H0;
        if (zv1Var3 != null) {
            zv1Var3.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.D8 == null) {
            this.D8 = "";
            fd(false);
        }
    }

    public final int R6() {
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
        ArrayList arrayList3 = this.R6;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int indexOf = arrayList3.indexOf(this.i8);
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
            vh7 vh7Var = (vh7) arrayList3.get(i12);
            Integer num = vh7Var.f3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = vh7Var.D;
                if (i16 == 0) {
                    int l6 = vh7Var.l6();
                    if ((vh7.r1(vh7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (vh7.r1(vh7Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = an.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = l6 + i11;
                    if (vh7Var.p4()) {
                        i10 = an.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = an.b1(z);
                    } else if (i16 == 2) {
                        i10 = an.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = an.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = an.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = an.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = an.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = an.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = an.u;
                                } else if (i16 == 19) {
                                    i6 = an.M(30.0f) + vh7Var.l6();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (an.S1()) {
                                        min = an.S0() * 0.7f;
                                    } else {
                                        Point point = an.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = an.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > an.b1(z2)) {
                                        i17 = an.b1(z2);
                                    }
                                    if (M2 > an.b1(z2)) {
                                        M2 = an.b1(z2);
                                    }
                                    ArrayList arrayList8 = vh7Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) vh7Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = an.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < an.M(120.0f)) {
                                                M2 = an.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = an.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = an.q;
                                    float f2 = point2.y * 0.4f;
                                    if (an.S1()) {
                                        i7 = an.S0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document I0 = vh7Var.I0();
                                    if (I0 != null) {
                                        int size = I0.attributes.size();
                                        f = f3;
                                        int i19 = 0;
                                        while (true) {
                                            i5 = i14;
                                            if (i19 >= size) {
                                                break;
                                            }
                                            TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i19);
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
                                        i9 = an.M(100.0f) + i8;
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
                                    i6 = an.M(14.0f) + i8;
                                    vh7Var.f3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = an.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = an.M(30.0f);
                        }
                        i6 = M;
                        vh7Var.f3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                vh7Var.f3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (vh7Var.C4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (vh7Var.K2()) {
                if (!hashSet.contains(Long.valueOf(vh7Var.g1()))) {
                    hashSet.add(Long.valueOf(vh7Var.g1()));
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
            vh7 vh7Var2 = (vh7) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (vh7Var2.K2()) {
                if (!hashSet.contains(Long.valueOf(vh7Var2.g1()))) {
                    hashSet.add(Long.valueOf(vh7Var2.g1()));
                }
                if (vh7Var2.C4() && !vh7Var2.K2() && vh7Var2 != this.i8) {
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
                        if (Math.abs(i24 - indexOf) > this.Tc + 1 && Math.abs(i25 - i3) > this.Tc + 1 && Math.abs(i26 - (i15 + i30)) > an.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Tc + 1 && Math.abs(i28 - i3) > this.Tc + 1 && Math.abs(i27 - i15) > an.q.y)) {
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
            if (vh7Var2.C4()) {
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
            vh7 vh7Var3 = (vh7) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!vh7Var3.K2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(vh7Var3.g1()))) {
                hashSet.add(Long.valueOf(vh7Var3.g1()));
                i32++;
            }
            if (!vh7Var3.C4() && !vh7Var3.K2() && vh7Var3 != this.i8) {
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
                    if (Math.abs(i39 - i34) >= this.Tc + 1 && Math.abs(i40 - i32) >= this.Tc + 1 && Math.abs(i41 - (intValue3 + i33)) > an.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Tc + 1 && Math.abs(i38 - i32) >= this.Tc + 1 && Math.abs(i37 - i33) > an.q.y)) {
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

    public final boolean R7(boolean z) {
        cv1 cv1Var;
        cv1 cv1Var2 = this.Q2;
        if (cv1Var2 == null || cv1Var2.getTag() != null) {
            return false;
        }
        v22 v22Var = this.f1;
        if (v22Var != null && (cv1Var = this.Q2) != null) {
            v22Var.j(cv1Var, false, z);
        }
        int i = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = this.a3;
            if (i < animatorSetArr.length) {
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[i] = null;
                }
                i++;
            } else {
                this.T2 = false;
                this.Q2.setTag(1);
                return true;
            }
        }
    }

    public final void R8() {
        if (this.q3.getAlpha() != 0.0f && !this.actionBar.D() && !m8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.q3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            w8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void R9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Ra() {
        this.l6 = true;
        this.fragmentBeginToShow = true;
        this.Ea = null;
        this.q1.invalidate();
        this.q1.setSkipBackgroundDrawing(false);
        this.Ba = false;
        this.fragmentView.setAlpha(1.0f);
        this.t1.setTranslationY(0.0f);
        this.t1.getAvatarImageView().setScaleX(1.0f);
        this.t1.getAvatarImageView().setScaleY(1.0f);
        this.t1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Rb(vh7 vh7Var, wf2 wf2Var, int i, boolean z) {
        boolean z2;
        qh7 D7 = D7(vh7Var);
        boolean z3 = false;
        if (D7 != null) {
            ArrayList arrayList = D7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.t6[i].indexOfKey(((vh7) arrayList.get(i2)).i1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    D7 = null;
                    break;
                }
            }
        }
        if (D7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        wf2Var.setDrawSelectionBackground(z2);
        if (D7 == null) {
            z3 = true;
        }
        wf2Var.B3(true, z3, z);
    }

    public final void Rc(vh7 vh7Var) {
        Sc(vh7Var, false);
    }

    public final void Rd(boolean z) {
        Drawable mutate;
        Drawable drawable;
        r7 r7Var;
        px1 px1Var;
        if (this.t1 != null) {
            int i = this.k4;
            if (i == 0 || i == 8) {
                boolean t2 = getMessagesController().t2(this.q6, c(), null);
                if (z) {
                    t2 = !t2;
                }
                this.V0 = null;
                if (!yg2.e0(this.currentAccount, this.e) && !yg2.f0(this.currentAccount, this.f)) {
                    if (!zfe.B(this.f) && ((!u8() || this.B4) && t2)) {
                        if (pxa.B0 && (px1Var = this.Na) != null && px1Var.a()) {
                            mutate = getParentActivity().getResources().getDrawable(2131231635).mutate();
                            mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(ord.v8), PorterDuff.Mode.SRC_IN));
                        } else {
                            mutate = getThemedDrawable("drawableMuteIcon");
                        }
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231955).mutate();
                    int i2 = ord.B6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.V0 = mutate;
                    this.S0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.t1.c(dm3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !zfe.D(user)) {
                            drawable = this.t1.c(dm3.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.t1.j(drawable, mutate);
                if (!z && (r7Var = this.x1) != null) {
                    byte b = r7Var.m;
                    if (t2) {
                        if (b != 8) {
                            r7Var.m = (byte) 8;
                            View view = r7Var.j;
                            if (view instanceof c8) {
                                ((c8) view).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        this.x1.d(qo6.M0(2131743298, null));
                        this.x1.b(2131232271);
                    } else {
                        if (b != 0) {
                            r7Var.m = (byte) 0;
                            View view2 = r7Var.j;
                            if (view2 instanceof c8) {
                                ((c8) view2).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        boolean u2 = getMessagesController().u2(this.q6, c());
                        r7 r7Var2 = this.x1;
                        if (u2) {
                            r7Var2.d(qo6.M0(2131747948, null));
                            this.x1.b(2131232427);
                        } else {
                            r7Var2.d(qo6.M0(2131747948, null));
                            this.x1.b(2131232381);
                        }
                    }
                }
                pg2 pg2Var = this.B1;
                if (pg2Var != null) {
                    pg2Var.e(this.q6, c(), null);
                }
            }
        }
    }

    public final boolean S4(vh7 vh7Var) {
        if (!i8()) {
            TLRPC.Message message = vh7Var.k;
            if ((message == null || !message.noforwards) && !vh7Var.r4() && !vh7Var.e5()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void S5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.t6[i].clear();
            this.u6[i].clear();
            this.v6[i].clear();
        }
        K7();
        zd(0, true);
        Zd(z);
        Md();
    }

    public final void S7() {
        wu1 wu1Var = this.fc;
        if (wu1Var == null) {
            return;
        }
        this.fc = null;
        wu1Var.b();
        if (wu1Var.getReactionsWindow() != null && wu1Var.getReactionsWindow().a != null) {
            wu1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        wu1Var.animate().alpha(0.01f).translationY(-an.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new xk1(this, wu1Var, (byte) 20)).setDuration(180L).start();
    }

    public final void S8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        wpa.B(this.currentAccount).t0(tL_document, str, this.q6, this.K5, this.q4, null, this.I5, null, z, i, 0, false, obj, h7(), 0L, t7(), this.D5);
    }

    public final void S9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.q6;
        px1 px1Var = this.Na;
        int i4 = vd2.M;
        d01 d01Var = new d01(1, (krd) px1Var, (Context) parentActivity, false);
        d01Var.G(ord.b5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624096, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(80.0f);
        int i5 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i5, px1Var));
        msd M2 = qsd.M(i5);
        imageView.setBackground(I);
        qsd.j(imageView, I, M2, null, px1Var);
        linearLayout.addView((View) imageView, tzg.t(80, 80, 1, 0, 16, 0, 16));
        boolean T3 = kq7.w1(i3).T3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        int i6 = ord.d5;
        qsd.X(textView, i6, px1Var);
        textView.setTextSize(1, 20.0f);
        if (T3) {
            i = 2131746602;
        } else {
            i = 2131746603;
        }
        textView.setText(qo6.M0(i, null));
        linearLayout.addView(textView, tzg.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        qsd.X(textView2, i6, px1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = zfe.k(kq7.w1(i3).b2(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (T3) {
            i2 = 2131746600;
        } else {
            i2 = 2131746601;
        }
        de9.q(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, tzg.t(-1, -2, 1, 12, 9, 12, 19));
        if (!T3) {
            n19 n19Var = new n19(px1Var, parentActivity, true);
            n19Var.setOnClickListener(new li(d01Var, (byte) 4));
            n19Var.c(qo6.M0(2131746604, null), false, false);
            linearLayout.addView(n19Var, tzg.t(-1, 48, 1, 0, 0, 0, 4));
        }
        d01Var.Q = linearLayout;
        d01Var.show();
    }

    public final void Sa(long j, boolean z) {
        if (this.k2 != null && zfe.w(this.f)) {
            this.k2.setAllTopicsHidden(true);
        }
        this.j6.put(j, 1);
        o6();
        UndoView undoView = this.R3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.q6, 0, new mq1(this, j, z), new sq0(this, j, (byte) 2));
        this.H0.J(false);
    }

    public final void Sb(SpannableStringBuilder spannableStringBuilder, String str) {
        boolean z;
        float f;
        String str2 = this.Gb;
        if (str2 != null && !str2.equals(str) && this.I0.isAttachedToWindow() && this.I0.getMeasuredWidth() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Hb = this.Gb;
        this.Gb = str;
        ju1 ju1Var = this.I0;
        if (z) {
            d93 d93Var = d93.h;
            ju1Var.R = (short) 320;
            ju1Var.S = d93Var;
            ju1Var.T = 12.0f;
            ju1Var.setRollChangedWords(!"add_chats".equals(str));
            ju1 ju1Var2 = this.I0;
            if ("add_chats".equals(this.Hb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            ju1Var2.setReplaceOutEnd(f);
            this.I0.a(spannableStringBuilder, true);
            this.I0.setRollChangedWords(false);
            return;
        }
        ju1Var.setText(spannableStringBuilder);
    }

    public final void Sc(vh7 vh7Var, boolean z) {
        r7c r7cVar;
        if (vh7Var != null && getParentActivity() != null) {
            ai2 ai2Var = this.Ha;
            if (ai2Var != null && ai2Var.d()) {
                this.Ha.setHiddenByScroll(true);
            }
            if (this.o0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.r0) {
                    aVar.t(true);
                    this.e0.V1();
                }
            }
            TLRPC.Message message = vh7Var.k;
            if (message != null && (r7cVar = message.rich_message) != null) {
                ey9 ey9Var = new ey9(r7cVar);
                ey9Var.N = this;
                ey9Var.r = vh7Var;
                presentFragment(ey9Var);
                return;
            }
            this.b2.getAdapter().j0 = false;
            this.e0.setVisibility(0);
            pc(true, null, vh7Var, null, null, true, 0, null, false, 0L, null, true);
            fd(false);
            if (!z) {
                g5();
            } else {
                this.D5 = kk7.b(vh7Var.k.suggested_post);
            }
            this.e0.M1(false, false, true);
            zd(0, true);
            Zd(false);
            if (!z && !vh7Var.r1 && !vh7.m4(vh7Var.k) && this.k4 != 9) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(this.q6);
                tLMethod.id = vh7Var.i1();
                this.L5 = getConnectionsManager().sendRequest(tLMethod, new sp1(this, (byte) 1));
                return;
            }
            eu1 eu1Var = this.e0;
            xz1 xz1Var = eu1Var.x2;
            if (xz1Var != null) {
                xz1Var.setEnabled(true);
                eu1Var.x2.h(false);
            }
        }
    }

    public final void Sd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Sd(boolean):void");
    }

    @Override
    public final boolean T(int[] iArr) {
        eu1 eu1Var = this.e0;
        if (eu1Var != null && eu1Var.K0(iArr)) {
            return true;
        }
        return false;
    }

    public final boolean T4() {
        if (!l8() && !getMessagesController().F2(a())) {
            if ((!getMessagesController().z2(a()) || this.B4) && getMessagesController().Q1(a()) <= 0 && this.h == null) {
                iu1 iu1Var = this.h1;
                if (iu1Var == null || iu1Var.getVisibility() != 0) {
                    if (!u8() || this.B4) {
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

    public final void T5(boolean z) {
        this.q9 = z;
        o8 o8Var = this.p9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.rd;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.rd.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.rd = ofFloat;
            ofFloat.addUpdateListener(new mo1(this, (byte) 4));
            this.rd.setDuration(150L);
            this.rd.start();
        }
    }

    public final vh7 T6(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.K4;
            if (i2 < arrayList.size()) {
                if (((vh7) arrayList.get(i2)).i1() == i) {
                    return (vh7) arrayList.get(i2);
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void T7() {
        UndoView undoView = this.R3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        q51 q51Var = this.T3;
        if (q51Var != null) {
            q51Var.c(0L, false);
        }
        bv1 bv1Var = this.S3;
        if (bv1Var != null) {
            bv1Var.d(0, true);
        }
    }

    public final void T8(int i, View view) {
        ao aoVar;
        TLRPC.User user;
        char c;
        hu1 hu1Var;
        hu1 hu1Var2;
        if (i != 0) {
            ue7 adapter = this.b2.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.b2.getAdapter().J(i2);
            int i3 = this.b2.getAdapter().b0;
            int i4 = this.b2.getAdapter().c0;
            if (this.b2.getAdapter().J != null && i2 == 1) {
                this.e0.E1(i3, i4, this.b2.getAdapter().J + "@" + yg2.K(this.e, false) + " ", false);
            } else if (this.b2.getAdapter().J != null && i2 == 0) {
                this.e0.E1(i3, i4, w50.k(new StringBuilder(), this.b2.getAdapter().J, " "), false);
            } else if (J instanceof oi9) {
                if (!getUserConfig().p()) {
                    showDialog(new w19(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                oi9 oi9Var = (oi9) J;
                dl.X(this.currentAccount, this.q6, Math.max(1, oi9Var.a()), new x0(this, oi9Var, (byte) 20));
            } else {
                rh7 rh7Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.k4 != 0 || !x5(view)) {
                        if (view instanceof cmb) {
                            rh7Var = ((cmb) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        dl.X(this.currentAccount, a(), 1, new yw0(this, tL_document, vh7.V(tL_document), this.b2.getAdapter().L(i2), rh7Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.G3 && (hu1Var2 = this.k3) != null && hu1Var2.getVisibility() == 0) {
                        Gb(chat, null);
                        return;
                    }
                    String K = yg2.K(chat, false);
                    if (K != null) {
                        this.e0.E1(i3, i4, qz6.n("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.G3 && (hu1Var = this.k3) != null && hu1Var.getVisibility() == 0) {
                        Gb(null, user2);
                    } else if (zfe.p(user2) != null) {
                        this.e0.E1(i3, i4, "@" + zfe.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(kl4.q(zfe.k(user2, false), " "));
                        spannableString.setSpan(new sce(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.e0.E1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof re7) {
                    if (this.b2.getAdapter().N != null && this.k4 != 1) {
                        re7 re7Var = (re7) J;
                        upa b = upa.b(re7Var.a, this.q6, this.K5, this.q4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = h7();
                        b.Z = re7Var.b;
                        b.T = t7();
                        b.V = this.D5;
                        getSendMessagesHelper().q0(b);
                        this.e0.setFieldText("");
                        M7(false);
                    }
                } else if (J instanceof String) {
                    if (this.b2.getAdapter().N != null) {
                        if (this.k4 == 1) {
                            dl.I(getParentActivity(), this.q6, new a31(this, (String) J, (byte) 12), this.Na);
                            return;
                        } else if (!x5(view)) {
                            dl.X(this.currentAccount, this.q6, 1, new x0(this, (String) J, (byte) 21));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.e0.E1(i3, i4, J + " ", false);
                } else if (J instanceof TLRPC.BotInlineResult) {
                    if (this.e0.getFieldText() != null) {
                        if (this.k4 == 1 || !x5(view)) {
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
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                                    String M0 = qo6.M0(2131745152, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    if (c == 1) {
                                        dfVar.X = qo6.M0(2131750355, null);
                                    } else {
                                        dfVar.X = qo6.M0(2131748745, null);
                                    }
                                    alertDialog$Builder.g(qo6.M0(2131747396, null), null);
                                    showDialog(dfVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.b2.getAdapter().V);
                                this.rb = arrayList;
                                PhotoViewer.s0().U1(null, this, this.Na);
                                PhotoViewer.s0().p1(arrayList, this.b2.getAdapter().M(i2), 3, false, this.sb, this);
                                return;
                            }
                            dl.X(this.currentAccount, a(), 1, new x0(this, botInlineResult, (byte) 22));
                        }
                    }
                } else if (J instanceof o3c) {
                    xk1 xk1Var = new xk1(this, (o3c) J, (byte) 7);
                    if (this.nc) {
                        xk1Var.run();
                    } else {
                        m4f.a(getParentActivity(), new x0(this, xk1Var, (byte) 25), null);
                    }
                } else if (J instanceof n3c) {
                    n3c n3cVar = (n3c) J;
                    wt1 wt1Var = this.b2;
                    if (wt1Var != null && (user = wt1Var.getAdapter().A0) != null) {
                        this.e0.setFieldText("");
                        long j = this.q6;
                        if (j == user.id) {
                            this.E8 = j;
                            getMessagesController().T4(n3cVar.start_param, this.f);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        bundle.putString("inline_query", n3cVar.start_param);
                        bundle.putLong("inline_return", this.q6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new rx1(bundle));
                        }
                    }
                } else if (J instanceof m57) {
                    String str = ((m57) J).a;
                    eu1 eu1Var = this.e0;
                    eu1Var.b0();
                    eu1Var.Y0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.e0.E1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.e0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                mk4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = pn.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(vh7.V(e2));
                            if (e2 != null) {
                                aoVar = new ao(e2, fontMetricsInt);
                            } else {
                                aoVar = new ao(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(aoVar, 0, spannableString2.length(), 33);
                            this.e0.E1(i3, i4, spannableString2, false);
                            this.b2.o(false);
                        }
                    }
                    this.e0.E1(i3, i4, str, true);
                    this.b2.o(false);
                }
            }
        }
    }

    public final void T9(long j) {
        if (sgb.v(this.currentAccount, false).m().amount < j) {
            new lib(getParentActivity(), getResourceProvider(), j, 13, dm3.s(a()), new bq1(this, (byte) 4), a()).show();
        } else {
            new mib(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ta() {
        if (this.a5.size() != 1 || this.r4 == null || ((Integer) this.a5.get(0)).intValue() != this.r4.i1()) {
            return false;
        }
        return true;
    }

    public final void Tb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Na != null && this.La == null) {
            vsd c = vsd.c(chatTheme);
            fj2 e = fj2.e(this.currentAccount);
            e.q(this.q6, vsd.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                b64 g = e.g(c);
                if (g == null) {
                    g = new b64(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.l();
                    g.n(this.currentAccount);
                }
                b64 b64Var = g;
                px1 px1Var = this.Na;
                TLRPC.WallPaper wallPaper = px1Var.g;
                if (this.m6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                px1Var.s(b64Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                bo1 bo1Var = new bo1(this, (byte) 22);
                String str = c.b;
                if (c.b()) {
                    bo1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    b64 b64Var2 = (b64) e.e.get(str);
                    if (b64Var2 != null) {
                        b64Var2.l();
                        bo1Var.onComplete(b64Var2);
                    } else {
                        bo1Var.onComplete(null);
                    }
                } else {
                    e.o(new dj2(c, bo1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.q6);
            px1 px1Var2 = this.Na;
            b64 b64Var3 = px1Var2.f;
            if (this.m6 != 0) {
                z = true;
            } else {
                z = false;
            }
            px1Var2.s(b64Var3, c2, z, null, false);
        }
    }

    public final void Tc() {
        hs4 hs4Var = this.S9;
        if (hs4Var != null && !hs4Var.c) {
            hs4Var.c(false);
            try {
                this.S9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Td() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        r7 r7Var = this.A0;
        if (r7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && yg2.i(this.currentAccount, chat, this.v4) && (tL_forumTopic = this.v4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    public final boolean U4() {
        if (this.h == null) {
            iu1 iu1Var = this.h1;
            if (iu1Var == null || iu1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long U5(vh7 vh7Var) {
        if (this.k4 == 3) {
            return 0L;
        }
        if (yg2.c0(this.e) && !this.B4 && vh7Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = vh7Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return vh7.i2(this.currentAccount, vh7Var.k, yg2.c0(this.e), false);
        }
        return this.w4;
    }

    public final ai0 U6(int i, boolean z) {
        pt1 pt1Var = this.E0;
        if (pt1Var != null) {
            int childCount = pt1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.E0.getChildAt(i2);
                vh7 a = a4g.a(childAt);
                if (a != null && a.i1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.Y9 - this.aa) - an.M(4.0f) || childAt.getY() > this.E0.getMeasuredHeight() - this.kb) {
                            return null;
                        }
                    }
                    return (ai0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void U7() {
        boolean z;
        Gd(0, 0, -1);
        getMediaDataController().b2(this.M3, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, true, this.J3);
        if (TextUtils.isEmpty(this.M3) && this.J3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.L3 = z;
        this.v0 = z;
        fd(false);
        Jd();
    }

    public final void U8(int i) {
        if (this.k4 == 7) {
            Object E = this.f4.E(i);
            if (i == 0) {
                this.f4.getClass();
            }
            if (E instanceof vh7) {
                Fa((vh7) E);
            }
        } else if (this.J3 != null) {
            if (i >= 0 && i < getMediaDataController().c1.size()) {
                vh7 vh7Var = (vh7) getMediaDataController().c1.get(i);
                this.K3 = false;
                Xb(false, true, false);
                q57 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.c1.size()) {
                        mediaDataController.i1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                Gd(getMediaDataController().f0(), getMediaDataController().i1, getMediaDataController().l0());
                an.h3(new bp1(this, vh7Var, (byte) 1));
            }
        } else {
            q57 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.c1;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.i1 = i;
                vh7 vh7Var2 = (vh7) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(e38.J0, Integer.valueOf(i2), Integer.valueOf(vh7Var2.i1()), Integer.valueOf(mediaDataController2.f0()), Long.valueOf(vh7.E0(vh7Var2.k)), Integer.valueOf(mediaDataController2.i1), Integer.valueOf(mediaDataController2.l0()), Boolean.TRUE);
            }
            Cc(false);
        }
    }

    public final void U9(long j) {
        if (sgb.v(this.currentAccount, false).m().amount < j) {
            new lib(getParentActivity(), getResourceProvider(), j, 13, dm3.s(a()), new bq1(this, (byte) 4), a()).show();
        } else {
            new mib(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ua() {
        wf2 wf2Var;
        this.Nd.a(false, true);
        tx8 tx8Var = this.Wd;
        if (tx8Var != null && (wf2Var = tx8Var.n) != null && wf2Var.getDelegate() != null) {
            tx8Var.n.getDelegate().l1(tx8Var.n, false);
        }
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            eu1Var.M1(true, true, false);
            this.e0.P8 = null;
        }
    }

    public final void Ub(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Ub(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.E0 && view != this.q1) {
            view.setEnabled(z);
        }
    }

    public final void Uc() {
        long j;
        b10 b10Var = this.t8;
        if (b10Var != null) {
            an.r(b10Var);
        }
        b10 b10Var2 = new b10(this, (byte) 7);
        this.t8 = b10Var2;
        if (this.o8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        an.i3(b10Var2, j);
    }

    public final void Ud() {
        TLRPC.TL_forumTopic tL_forumTopic;
        kt1 kt1Var = this.t1;
        if (kt1Var != null && (tL_forumTopic = this.v4) != null) {
            kt1Var.setTitle(tL_forumTopic.title);
        }
        Vd();
    }

    public final boolean V4(vh7 vh7Var) {
        if (this.k4 != 8) {
            if (vh7Var != null) {
                if (yg2.c0(this.e)) {
                    TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.e.id, vh7.i2(this.currentAccount, vh7Var.k, true, false));
                    if (this.k4 == 8 || (g != null && (!g.closed || yg2.i(this.currentAccount, this.e, g)))) {
                        return true;
                    }
                    return false;
                } else if (!yg2.p0(this.e) || !yg2.A(this.currentAccount, this.e, 24) || vh7.y1(vh7Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final wf2 V6() {
        wf2 wf2Var;
        vh7 messageObject;
        int childCount = this.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof wf2) && (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) != null && messageObject.i1() == this.Nb && vh7.E0(messageObject.k) == this.q6) {
                return wf2Var;
            }
        }
        return null;
    }

    public final void V7(int i) {
        kx3 kx3Var;
        if (Build.VERSION.SDK_INT >= 31 && (kx3Var = this.L) != null) {
            if (e1g.a(i, 4)) {
                oa5 e = this.glassEngine.e();
                float M = an.M(48.0f);
                float M2 = an.M(48.0f);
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
                e.b(this.E0.getY(), this.E0.getWidth(), this.E0.getY() + this.E0.getHeight());
                kx3Var.h(e);
            }
            ew1 ew1Var = this.q1;
            kx3Var.e(ew1Var.k0, ew1Var.getWidth(), this.q1.getHeight());
        }
    }

    public final void V8(boolean[] zArr, Context context) {
        vh7 vh7Var;
        vh7 vh7Var2 = this.K5;
        if (vh7Var2 == null || !vh7.o3(vh7Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.wc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.q6;
                kk7 kk7Var = this.D5;
                if (kk7Var == null) {
                    kk7Var = kk7.a();
                }
                new jk7(context, i, j, kk7Var, this, getResourceProvider(), 0, new co1(this, (byte) 2)).show();
            } else if (b == 1 && (vh7Var = this.M5) != null) {
                if (vh7Var.D5() && !z) {
                    kk7 kk7Var2 = this.D5;
                    if (kk7Var2 == null) {
                        kk7Var2 = kk7.a();
                    }
                    Lc(kk7Var2);
                } else if (this.M5.t() && this.L5 == 0) {
                    if (this.c2 == null) {
                        Z5();
                    }
                    this.c2.U0(-1, this.M5);
                    xa();
                } else {
                    l(this.M5.i1(), 0, true, 0, true, 0);
                }
            } else if (this.C5 != null) {
                if (b == 2) {
                    if (!dm3.B(this.q6) && !this.C5.u && this.k4 != 5) {
                        boolean z2 = pxa.a;
                        SharedPreferences.Editor edit = kq7.g1().edit();
                        pxa.O = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        Ca(0);
                        return;
                    }
                    vh7 vh7Var3 = this.K5;
                    if (vh7Var3 != null) {
                        l(vh7Var3.i1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = pxa.a;
                    SharedPreferences.Editor edit2 = kq7.g1().edit();
                    pxa.N = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    Ca(1);
                } else if (b == 4) {
                    Ca(2);
                }
            }
        }
    }

    public final void V9(String str) {
        Uri parse = Uri.parse(str);
        sn5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Va(wf2 wf2Var) {
        tx8 tx8Var;
        if (this.Nd.f && (tx8Var = this.Wd) != null && tx8Var.n == wf2Var) {
            Editable text = tx8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().r4.a0.f()) {
                wpa B = wpa.B(this.currentAccount);
                vh7 messageObject = wf2Var.getMessageObject();
                vx8 attachedMedia = this.Wd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia q1 = vh7.q1(messageObject);
                    if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                        long E0 = vh7.E0(messageObject.k);
                        messageObject.i1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) q1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Z(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof zx8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((zx8) attachedMedia).c);
                            wpa.W(B.getAccountInstance(), arrayList, E0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof fy8) {
                            fy8 fy8Var = (fy8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) fy8Var.b, null, null, null, false, false, fy8Var.c);
                        } else if (attachedMedia instanceof cy8) {
                            tL_inputPollAnswer.input_media = fxd.h(((cy8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof ay8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((ay8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ua();
                return;
            }
            an.E3(this.Wd.a);
        }
    }

    public final void Vb(int i, View view) {
        view.setBackground(ord.f0(i, view, this.q1, this.Na));
        this.p1.d(view, this.q1, new lo0((byte) 26), false);
    }

    public final void Vc(int i) {
        int i2;
        boolean z;
        if (!this.yb && (i2 = i - this.H0.N) >= 0) {
            ArrayList arrayList = this.R6;
            if (i2 < arrayList.size()) {
                vh7 vh7Var = (vh7) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.t6;
                if (sparseArrayArr[0].get(vh7Var.i1(), null) == null && sparseArrayArr[1].get(vh7Var.i1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (vh7) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (vh7) sparseArrayArr[1].valueAt(i4));
                }
                oo9 oo9Var = this.E0;
                x94 x94Var = new x94(this, z, sparseArray);
                if (!oo9Var.f2) {
                    oo9Var.o2 = new int[2];
                    oo9Var.w1(oo9Var, true);
                    oo9Var.j2 = x94Var;
                    oo9Var.f2 = true;
                    oo9Var.i2 = i;
                    oo9Var.h2 = i;
                }
            }
        }
    }

    public final void Vd() {
        kt1 kt1Var;
        kt1 kt1Var2;
        if (zfe.w(this.f) && (kt1Var2 = this.t1) != null) {
            kt1Var2.getAvatarImageView().setVisibility(0);
            this.t1.b();
        } else if (this.v4 != null && (kt1Var = this.t1) != null) {
            kt1Var.getAvatarImageView().setVisibility(0);
            jx4.p(this.t1.getAvatarImageView(), this.v4, true, true, this.Na);
        }
    }

    public final void W4(final boolean z, final boolean z2, final boolean z3) {
        TLMethod<?> tLMethod;
        if (!this.Db && h8()) {
            this.Db = true;
            if (z2) {
                this.Eb = true;
            }
            this.I0.setEnabled(false);
            lc(true, true);
            final long j = this.e.id;
            if (z2) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.channel = getMessagesController().j1(j);
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.channel = getMessagesController().j1(j);
                tLMethod3.news = z;
                tLMethod = tLMethod3;
            }
            final TLMethod<?> tLMethod4 = tLMethod;
            getConnectionsManager().sendRequest(tLMethod4, new RequestDelegate() {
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
                    final rx1 rx1Var = rx1.this;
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
                        rx1Var.getMessagesController().f4(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLMethod tLMethod5 = tLMethod4;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            rx1.this.z8(z8, tL_error, tLObject, j2, z9, z6, z10, tLMethod5);
                        }
                    });
                }
            });
        }
    }

    public final void W5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.W5():void");
    }

    public final jk2 W6(TL_wallet.walletTransaction wallettransaction) {
        if (this.E0 != null && this.H0 != null) {
            for (int i = 0; i < this.E0.getChildCount(); i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof jk2) {
                    jk2 jk2Var = (jk2) childAt;
                    if (jk2Var.H0 != null && c.W(jk2Var.getMessageObject(), wallettransaction)) {
                        return jk2Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.R6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.W((vh7) arrayList.get(i2), wallettransaction)) {
                    this.E0.I0();
                    this.G0.g1(this.H0.N + i2, 0);
                    return null;
                } else {
                    i2++;
                }
            }
        }
        return null;
    }

    public final void W7() {
        if (!this.ma) {
            this.ma = true;
            ew1 ew1Var = this.q1;
            if (ew1Var != null) {
                ew1Var.invalidate();
            }
            pt1 pt1Var = this.E0;
            if (pt1Var != null) {
                pt1Var.invalidate();
            }
        }
        UndoView undoView = this.R3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(C7(i5e.c) + this.Y.getInputBubbleHeight() + this.w.d() + an.M(16.0f));
        }
        O5();
    }

    public final void W8() {
        vh7 vh7Var;
        vh7 vh7Var2;
        xh7 xh7Var;
        ArrayList arrayList;
        String a0;
        this.D5 = null;
        byte b = this.wc;
        if (b == 2) {
            this.I5 = null;
            this.K5 = null;
            zh7 zh7Var = this.C5;
            if (zh7Var != null) {
                zh7Var.f(null, null, this.q6, null);
            }
            L6();
        } else if (b == 3) {
            zh7 zh7Var2 = this.C5;
            if (zh7Var2 != null && !zh7Var2.c() && (xh7Var = this.C5.b) != null && (arrayList = xh7Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    vh7 vh7Var3 = (vh7) this.C5.b.e.get(i);
                    if (j == 0) {
                        j2 = vh7.E0(vh7Var3.k);
                        j = vh7Var3.d1();
                    } else if (j != vh7Var3.d1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                df dfVar = alertDialog$Builder.a;
                dfVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
                    if (b2 != null) {
                        a0 = qo6.a0("CancelForwardPrivate", null, 2131752526, qo6.G(this.C5.b.e.size(), "MessagesBold", new Object[0]), b03.m(0, b2.first_name, b2.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (O0 != null) {
                        a0 = qo6.a0("CancelForwardChat", null, 2131752527, qo6.G(this.C5.b.e.size(), "MessagesBold", new Object[0]), O0.title);
                    } else {
                        return;
                    }
                }
                dfVar.X = an.X2(a0);
                dfVar.V = qo6.G(this.C5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(qo6.M0(2131752525, null), new bo1(this, (byte) 0));
                alertDialog$Builder.g(qo6.M0(2131744899, null), new bo1(this, (byte) 1));
                showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.d6 = null;
            zh7 zh7Var3 = this.C5;
            if (zh7Var3 != null) {
                int i2 = this.currentAccount;
                vh7 vh7Var4 = this.K5;
                if (vh7Var4 == this.q4) {
                    vh7Var2 = null;
                } else {
                    vh7Var2 = vh7Var4;
                }
                zh7Var3.e(i2, null, null, vh7Var2, this.I5, this.M5);
            }
            eu1 eu1Var = this.e0;
            eu1Var.P3 = null;
            eu1Var.Q3 = false;
            J6();
            L6();
        } else {
            if (yg2.c0(this.e) && !this.B4 && (vh7Var = this.K5) != null) {
                long i22 = vh7.i2(this.currentAccount, vh7Var.k, true, false);
                if (i22 != 0) {
                    getMediaDataController().G(this.q6, i22, false);
                }
            }
            pc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void W9(y66 y66Var) {
        if (this.Wc == null) {
            return;
        }
        y66Var.v();
        ja(this.Wc, false, true);
        g31.t(getParentActivity(), Uri.parse(this.Wc.T0), true, false, false, null, null, false, kq7.w1(this.currentAccount).r4.R2.f, false, false);
    }

    public final void Wa(wf2 wf2Var) {
        sx8 sx8Var;
        int i;
        if (this.e0 != null) {
            bp0 bp0Var = this.Nd;
            if (!bp0Var.f && wf2Var.getMessageObject() != null) {
                ew1 ew1Var = this.q1;
                RectF rectF = an.P;
                ipe.c(wf2Var, ew1Var, rectF);
                Rect rect = an.Q;
                cg2 cg2Var = wf2Var.A2;
                if (cg2Var != null && (sx8Var = cg2Var.l) != null && cg2Var.s) {
                    rect.set(sx8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.q1.getMeasuredHeight() - this.E0.getPaddingBottom()) + this.Jd) - an.M(2.0f)));
                    vh7 messageObject = wf2Var.getMessageObject();
                    if (this.Wd == null) {
                        this.Wd = new tx8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.q1.indexOfChild(this.E0);
                        ew1 ew1Var2 = this.q1;
                        tx8 tx8Var = this.Wd;
                        if (indexOfChild >= 0) {
                            ew1Var2.addView(tx8Var, indexOfChild + 1, tzg.g());
                        } else {
                            ew1Var2.addView(tx8Var, tzg.g());
                        }
                    }
                    if (messageObject.a4()) {
                        if (wf2Var.K2()) {
                            i = ord.Yb;
                        } else {
                            i = ord.dc;
                        }
                        this.X0 = i;
                    } else {
                        if (wf2Var.K2()) {
                            i = ord.Zd;
                        } else {
                            i = ord.Yd;
                        }
                        this.X0 = i;
                    }
                    this.Wd.setColor(getThemedColor(i));
                    this.Wd.setCellToWatch(wf2Var);
                    ((bp0) this.Wd.b.c).a(false, false);
                    this.Wd.setAnimatedVisibility(bp0Var.e);
                    this.Wd.b.setOnClickListener(new pw6(new bq1(this, (byte) 12), (byte) 26));
                    tx8 tx8Var2 = this.Wd;
                    tx8Var2.s = new bq1(this, (byte) 13);
                    e10 e10Var = tx8Var2.a;
                    e10Var.setOnKeyListener(new y6(this, (byte) 1));
                    e10Var.setOnEditorActionListener(new t6(this, (byte) 6));
                    this.e0.P8 = e10Var;
                    an.i3(new ps7(this, measuredHeight, e10Var, (byte) 12), 100L);
                    bp0Var.a(true, true);
                }
            }
        }
    }

    public final void Wb(boolean z) {
        Xb(z, false, true);
    }

    public final void Wc() {
        an.e0(this.E0, new va((byte) 2, this, a8()));
    }

    public final void Wd() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.q0 == null) {
            return;
        }
        int i2 = 0;
        if (v8() && !this.v0 && ((aVar = this.actionBar) == null || !aVar.D())) {
            z = true;
        } else {
            z = false;
        }
        t7 t7Var = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var.setVisibility(i);
        t7 t7Var2 = this.n0;
        if (t7Var2 != null && (t7Var2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.n0.getLayoutParams();
            if (!z) {
                i2 = an.M(48.0f);
            }
            if (layoutParams.width != i2) {
                layoutParams.width = i2;
                this.n0.setLayoutParams(layoutParams);
            }
            t7 t7Var3 = this.n0;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            t7Var3.setAlpha(f);
            this.n0.setClickable(!z);
        }
        Nd();
    }

    public final SpannableStringBuilder X4(boolean z) {
        int i;
        int i2;
        float f;
        if (!z) {
            i = 2131752464;
        } else if (this.e.in_news) {
            i = 2131752459;
        } else {
            i = 2131752461;
        }
        if (!z) {
            i2 = 2131232472;
        } else if (getMessagesController().t2(this.q6, 0L, null)) {
            i2 = 2131232471;
        } else {
            i2 = 2131232475;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            hr2 hr2Var = new hr2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            hr2Var.c(an.M(f));
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) qo6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            hr2 hr2Var2 = new hr2(2131232468, 2);
            hr2Var2.c(an.M(18.0f));
            spannableStringBuilder.setSpan(hr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void X5() {
        if (this.j2 == null && getParentActivity() != null) {
            m6();
            if (this.f1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.j2 = textView;
                textView.setGravity(17);
                this.j2.setTextSize(1, 14.0f);
                this.j2.setTypeface(an.o());
                TextView textView2 = this.j2;
                int i = ord.xi;
                qsd.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new hr2(2131232508, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) qo6.M0(2131745072, null));
                this.j2.setText(spannableStringBuilder);
                TextView textView3 = this.j2;
                int q1 = ord.q1(0.1f, getThemedColor(i));
                int M = an.M(3.0f);
                qsd.R(textView3, ord.U(an.M(15.0f), q1, M, M, M, M), null, qsd.K(0.1f, i), getResourceProvider());
                this.j2.setOnClickListener(new ho1(this, (byte) 15));
                m6h.b(this.j2, 0.04f, 1.5f);
                this.f1.addView(this.j2, tzg.r(-1, 36, 83));
                this.f1.i(12, this.j2);
                this.f1.h(this.j2);
            }
        }
    }

    public final void X6() {
        TLRPC.User b2;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        df dfVar;
        if (this.H7) {
            return;
        }
        this.H7 = true;
        b10 b10Var = new b10(this, (byte) 23);
        kq7 messagesController = getMessagesController();
        long j = this.q6;
        ro1 ro1Var = new ro1(this, (byte) 28);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(-j));
            if (O0 != null) {
                arrayList = O0.restriction_reason;
            }
            arrayList = null;
        } else {
            if (i >= 0 && (b2 = messagesController.b2(Long.valueOf(j))) != null) {
                arrayList = b2.restriction_reason;
            }
            arrayList = null;
        }
        if (messagesController.M2(arrayList) && !messagesController.T4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = an.X(LaunchActivity.N1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.N1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                dfVar = null;
            } else {
                dfVar = new df(3, null, parentActivity);
            }
            if (dfVar != null) {
                dfVar.r(200L);
            }
            messagesController.T0(new b56(messagesController, dfVar, this, ro1Var, j, b10Var));
            return;
        }
        b10Var.run();
    }

    public final void X7() {
        boolean z;
        Rect rect;
        if (this.q1 != null) {
            if (this.Vb <= 0 && this.Wb <= 0) {
                z = false;
            } else {
                z = true;
            }
            d00 d00Var = this.w;
            float c = d00Var.c();
            bie bieVar = d00Var.b;
            int max = (int) Math.max(0.0f, (c * bieVar.a) - an.M(29.0f));
            ew1 ew1Var = this.q1;
            y5b y5bVar = ew1Var.P;
            Rect rect2 = this.Xd;
            if (y5bVar != null) {
                rect2.set(0, 0, ew1Var.getMeasuredWidth(), this.q1.getMeasuredHeight() - max);
                this.q1.P.setClipBounds(rect2);
            }
            if (this.E0 != null) {
                rect2.set(0, 0, this.q1.getMeasuredWidth(), this.q1.getMeasuredHeight() - max);
                rect2.offset(0, -this.E0.getTop());
                pt1 pt1Var = this.E0;
                if (pt1Var.f1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                pt1Var.setClipBounds(rect);
            }
            if (this.d0 != null) {
                rect2.set(0, 0, this.q1.getMeasuredWidth(), this.q1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(d00Var.w, d00Var.c() * bieVar.a) - an.M(29.0f))));
                i22 i22Var = this.d0;
                if (z) {
                    rect2 = null;
                }
                i22Var.setClipBounds(rect2);
            }
        }
    }

    public final void X8(defpackage.gu1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.X8(gu1, boolean[]):void");
    }

    public final boolean X9() {
        vh7 vh7Var = this.Wc;
        if (vh7Var == null) {
            return false;
        }
        if (an.g(vh7Var.T0)) {
            new x51(j41.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Xa(ai0 ai0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        jm9 d = jm9.d(reactionCount.reaction);
        if (a4g.c(ai0Var)) {
            vh7 b = a4g.b(ai0Var);
            Hb(ai0Var, b, null, null, f, f2, d, false, false, false, false);
            if (b != null) {
                z = true;
            } else {
                z = false;
            }
            if (b.k != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z & z2) {
                boolean z3 = this.H0.R;
                if (z3) {
                    vh7 vh7Var = (vh7) this.L6[0].get(b.i1());
                    if (vh7Var != null && (message = vh7Var.k) != null) {
                        message.reactions = b.k.reactions;
                    }
                } else if (!z3 && this.J3 != null) {
                    kd(false);
                }
            }
            if (this.H0.R && !b.E2(this.J3)) {
                qh7 D7 = D7(b);
                if (D7 != null) {
                    ArrayList arrayList = D7.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        getMediaDataController().R1(((vh7) arrayList.get(i)).i1());
                    }
                } else {
                    getMediaDataController().R1(b.i1());
                }
                oq7 oq7Var = this.f4;
                if (oq7Var != null) {
                    oq7Var.f();
                }
                kd(true);
            }
        }
    }

    public final void Xb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Xb(boolean, boolean, boolean):void");
    }

    public final void Xc(boolean z) {
        if (!getMessagesController().t2(this.q6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.q6, c(), true);
                return;
            }
            d01 C = dl.C(this.q6, c(), this.Na, this);
            boolean g8 = g8();
            C.j0 = g8;
            C.h = g8;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.q6, c(), false);
        if (!z) {
            x51.z(this, 4, 0, this.Na).j();
        }
    }

    public final void Xd() {
        int i;
        r7 r7Var = this.s0;
        if (r7Var == null) {
            return;
        }
        if (getMessagesController().o4.A(a()) && getMessagesController().o4.u(a())) {
            i = 0;
        } else {
            i = 8;
        }
        r7Var.e(i);
    }

    public final void Y4(boolean z) {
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.k4 != 0 || this.w4 != 0 || (chatFull = this.y8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (zfe.z(user) || (this.h == null && ((userFull = this.z8) == null || userFull.ttl_period == 0)))))) {
            r7 r7Var = this.i0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            kt1 kt1Var = this.t1;
            if (kt1Var != null) {
                kt1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.i0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            kt1 kt1Var2 = this.t1;
            if (kt1Var2 != null) {
                kt1Var2.a.a(true, z);
            }
        }
        r7 r7Var3 = this.z0;
        if (r7Var3 != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && chat.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            r7Var3.e(i2);
        }
        kt1 kt1Var3 = this.t1;
        if (kt1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            kt1Var3.setCommunityItemVisible(z2);
            final kt1 kt1Var4 = this.t1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = kt1Var4.I;
            ImageView imageView2 = kt1Var4.H;
            if (imageView2 != null && imageView != null) {
                kt1Var4.q0 = z3;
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
                                    kt1 kt1Var5 = kt1Var4;
                                    if (!z5) {
                                        kt1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        kt1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    kt1 kt1Var6 = kt1Var4;
                                    if (!z6) {
                                        kt1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        kt1Var6.getClass();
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
                                    kt1 kt1Var5 = kt1Var4;
                                    if (!z5) {
                                        kt1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        kt1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    kt1 kt1Var6 = kt1Var4;
                                    if (!z6) {
                                        kt1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        kt1Var6.getClass();
                                        return;
                                    }
                            }
                        }
                    }).start();
                }
            }
            TLRPC.EncryptedChat encryptedChat2 = this.h;
            if (encryptedChat2 != null) {
                this.t1.g(encryptedChat2.ttl, z);
            } else {
                TLRPC.UserFull userFull2 = this.z8;
                if (userFull2 != null) {
                    this.t1.g(userFull2.ttl_period, z);
                } else {
                    TLRPC.ChatFull chatFull3 = this.y8;
                    if (chatFull3 != null) {
                        this.t1.g(chatFull3.ttl_period, z);
                    }
                }
            }
        }
        if (this.y0 != null && (chatFull2 = this.y8) != null) {
            if (!chatFull2.can_delete_channel && yg2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || yg2.t0(chat4)) {
                    z4 = false;
                }
            }
            r7 r7Var4 = this.y0;
            if (z4) {
                i3 = 0;
            }
            r7Var4.e(i3);
        }
        t();
    }

    public final void Y5() {
        if (this.f1 != null && this.o2 == null && getParentActivity() != null) {
            hr0 hr0Var = new hr0(getParentActivity(), this.Na);
            this.o2 = hr0Var;
            this.f1.addView(hr0Var, tzg.o(-1, -2));
            this.f1.i(10, this.o2);
            this.f1.h(this.o2);
        }
    }

    public final boolean Y6() {
        boolean z;
        qh7 currentMessagesGroup;
        int childCount = this.E0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof wf2) && (currentMessagesGroup = ((wf2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.R6.indexOf((vh7) w50.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        zv1 zv1Var = this.H0;
                        zv1Var.m(indexOf + zv1Var.N, currentMessagesGroup.d.size());
                        this.E0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!an.S1()) {
            return true;
        }
        if (an.R1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new yf0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && !yw5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new yf0(z));
        return false;
    }

    public final void Y7() {
        this.ab = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void Y8() {
        ps5.h.a();
        showDialog(new x85(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void Y9() {
        if (an.g(this.Wc.W0)) {
            new x51(j41.a(getParentActivity()), this.resourceProvider).i(qo6.M0(2131743643, null)).j();
        }
    }

    public final void Ya(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Ya(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Yb(int i, int i2, String str) {
        this.k8 = i;
        this.m8 = true;
        this.n8 = 0L;
        this.o8 = str;
        this.r8 = i2;
        this.l8 = true;
    }

    public final void Yc(r7 r7Var, boolean z) {
        Set set;
        if (r7Var != null) {
            if (z) {
                set = this.Z0;
            } else {
                set = this.Y0;
            }
            set.add(r7Var);
        }
    }

    public final void Yd(rhe rheVar) {
        int i;
        int i2;
        pt1 pt1Var = this.E0;
        if (pt1Var != null) {
            if (!this.W4 && this.i8 != null) {
                int childCount = pt1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.E0.getChildAt(i3);
                    if (childAt instanceof wf2) {
                        vh7 messageObject = ((wf2) childAt).getMessageObject();
                        vh7 vh7Var = this.i8;
                        if (messageObject == vh7Var) {
                            ArrayList arrayList = this.R6;
                            if (arrayList.indexOf(vh7Var) >= 0) {
                                i = arrayList.indexOf(this.i8) + this.H0.N;
                                i2 = r7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.E0.getChildCount();
            eu1 eu1Var = this.e0;
            if (eu1Var != null) {
                eu1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.E0.getChildAt(i4);
                if (childAt2 instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt2;
                    vh7 messageObject2 = wf2Var.getMessageObject();
                    if (((Boolean) rheVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        wf2Var.N3(messageObject2, wf2Var.getCurrentMessagesGroup(), wf2Var.V2(), wf2Var.W2(), wf2Var.M2(), wf2Var.Q2());
                        zv1 zv1Var = this.H0;
                        this.E0.getClass();
                        zv1Var.L(RecyclerView.U(wf2Var));
                    }
                }
            }
            if (i != -1) {
                this.G0.g1(i, i2);
            }
        }
    }

    @Override
    public final void Z(ArrayList arrayList) {
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            eu1Var.f3();
            eu1Var.o8 = arrayList;
            eu1Var.p8 = true;
            eu1Var.invalidate();
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    public final void Z4() {
        if (this.yb) {
            return;
        }
        if (m8()) {
            an.Z2(getParentActivity(), this.classGuid);
        } else {
            an.a3(getParentActivity(), this.classGuid);
        }
    }

    public final void Z5() {
        if (getParentActivity() != null && getParentActivity() != null && this.c2 == null) {
            z61 z61Var = new z61(this, getParentActivity(), this, this.Na, (byte) 1);
            this.c2 = z61Var;
            z61Var.d1 = a();
            z61 z61Var2 = this.c2;
            z61Var2.r1 = true;
            z61Var2.g3 = new hv1(this);
        }
    }

    public final void Z6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && y5()) {
            boolean z5 = false;
            if (i != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.k4 == 1) {
                z5 = true;
            }
            if (z4 == z5) {
                this.U9 = true;
                zv1 zv1Var = this.H0;
                if (zv1Var != null) {
                    zv1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.q6, z, z2, z3, i, 0, this.q4, -1, j, t7(), this.D5);
            dl.q0(p0, this.Na, this);
            if (p0 != 0) {
                an.h3(new ro1(this, (byte) 15));
            }
        }
    }

    public final void Z7() {
        TLRPC.User user;
        boolean z;
        if (a() != getUserConfig().e() && !getUserConfig().p() && (user = this.f) != null && user.contact_require_premium) {
            boolean isEmpty = this.R6.isEmpty();
            if (getMessagesController().T2(a()) != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEmpty != z) {
                getMessagesController().o2(this.classGuid, a());
            }
        }
    }

    public final void Z8() {
        if (this.k4 == 0 && getMessagesController().r4.p3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void Z9() {
        if (an.g(this.Wc.X0)) {
            new x51(j41.a(getParentActivity()), this.resourceProvider).i(qo6.M0(2131743643, null)).j();
        }
    }

    public final void Za(int i, String str, CharacterStyle characterStyle, wf2 wf2Var, boolean z) {
        boolean z2;
        gqd gqdVar;
        boolean z3;
        boolean z4 = false;
        try {
            String L0 = an.L0(str, false);
            if ((this.h == null || getMessagesController().E2 == 1) && getMessagesController().r4.S3.f.contains(L0)) {
                wpa sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.url = str;
                tLMethod.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod, new ok2(sendMessagesHelper, (jad) tLMethod, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (!z && !an.I3(str)) {
            if (i == 0) {
                g31.s(getParentActivity(), Uri.parse(str), true, true, ka(wf2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.E8 == 0) {
                    z4 = true;
                }
                g31.s(parentActivity, parse, z4, true, ka(wf2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.E8 == 0) {
                    z4 = true;
                }
                g31.s(parentActivity2, parse2, z4, true, ka(wf2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                dl.o0(this, str, true, true, false, false, ka(wf2Var, characterStyle), null, this.Na);
            }
        } else {
            if ((characterStyle instanceof rce) && (gqdVar = ((rce) characterStyle).a) != null && (gqdVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dl.o0(this, str, true, true, true, z2, ka(wf2Var, characterStyle), null, this.Na);
        }
    }

    public final void Zb(long j) {
        this.w4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new vh7(this.currentAccount, tL_message, false, false);
    }

    public final void Zc(vh7 vh7Var) {
        if (vh7Var == null) {
            return;
        }
        q51 q51Var = this.T3;
        if (q51Var != null) {
            q51Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.A5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(vh7Var.i1()));
        int i = this.j5;
        getNotificationCenter().k(e38.v0, Long.valueOf(this.q6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.j5 - 1), Boolean.valueOf(this.l5));
        this.T3 = x51.B(this, false, new n27(this, arrayList2, arrayList, i, (byte) 11), new bp1(this, vh7Var, (byte) 2), this.Na).j();
    }

    public final void Zd(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.Zd(boolean):void");
    }

    public long a() {
        return this.q6;
    }

    public final void a5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.a5():void");
    }

    public final void a6(vh7 vh7Var, qh7 qh7Var, boolean z) {
        ro1 ro1Var;
        if (vh7Var == null) {
            SparseArray[] sparseArrayArr = this.t6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        TLRPC.User user = this.f;
        TLRPC.Chat chat = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        TLRPC.ChatFull chatFull = this.y8;
        long j = this.i7;
        int c = (int) c();
        int i = this.k4;
        ro1 ro1Var2 = new ro1(this, (byte) 21);
        if (z) {
            ro1Var = new ro1(this, (byte) 22);
        } else {
            ro1Var = null;
        }
        ro1 ro1Var3 = ro1Var;
        dl.y(this, user, chat, encryptedChat, chatFull, j, vh7Var, this.t6, qh7Var, c, i, null, ro1Var2, ro1Var3, this.Na);
    }

    public final w9f a7(w9f w9fVar) {
        z61 z61Var;
        m9f i9fVar;
        if (w9fVar != null && (z61Var = this.c2) != null && ((z61Var.isShowing() && !this.c2.Q) || this.c2.G1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                i9fVar = new l9f(w9fVar);
            } else if (i >= 30) {
                i9fVar = new k9f(w9fVar);
            } else if (i >= 29) {
                i9fVar = new j9f(w9fVar);
            } else {
                i9fVar = new i9f(w9fVar);
            }
            i9fVar.c(8, t26.e);
            i9fVar.j(8, false);
            return i9fVar.b();
        }
        return w9fVar;
    }

    public final boolean a8() {
        if (this.k2 != null && this.w4 == 0) {
            return true;
        }
        return false;
    }

    public final void a9(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        kq7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.q6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (yg2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = d96.s1;
            d96.A0(context, this, x51.b0(this), z);
        }
        lc(false, true);
    }

    public final void aa(final defpackage.zp5[] r20, final defpackage.y66 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.aa(zp5[], y66):void");
    }

    public final void ab(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.vh7 r16, final defpackage.z5d r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.vh7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.ab(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, vh7, z5d, org.telegram.tgnet.TLRPC$Chat, int, vh7):void");
    }

    public final void ac(View view) {
        View view2 = this.i9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof zn1)) {
                ((zn1) view2).setInvalidateWithParent(null);
            }
            this.i9 = view;
            if (view instanceof zn1) {
                ((zn1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void ad() {
        boolean m8 = m8();
        SparseArray[] sparseArrayArr = this.t6;
        if (!m8) {
            if (this.actionBar.D() && this.u1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.u1.c(qo6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        ju1 ju1Var = this.I0;
        if (size == 0) {
            ju1Var.setText(qo6.M0(2131745775, null));
            this.I0.setAlpha(0.5f);
            this.I0.setEnabled(false);
            return;
        }
        ju1Var.setText(qo6.a0(null, null, 2131745776, qo6.G(size, "messages", new Object[0])));
        this.I0.setAlpha(1.0f);
        this.I0.setEnabled(true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.E5));
        hashSet.add(Integer.valueOf(ord.u5));
        hashSet.add(Integer.valueOf(ord.k5));
        hashSet.add(Integer.valueOf(ord.c5));
        hashSet.add(Integer.valueOf(ord.b5));
        hashSet.add(Integer.valueOf(ord.R9));
        hashSet.add(Integer.valueOf(ord.X9));
        hashSet.add(Integer.valueOf(ord.ia));
        hashSet.add(Integer.valueOf(ord.ca));
        hashSet.add(Integer.valueOf(ord.ha));
        hashSet.add(Integer.valueOf(ord.ga));
        hashSet.add(Integer.valueOf(ord.fa));
        hashSet.add(Integer.valueOf(ord.ea));
        hashSet.add(Integer.valueOf(ord.da));
        hashSet.add(Integer.valueOf(ord.Wc));
        hashSet.add(Integer.valueOf(ord.ag));
        hashSet.add(Integer.valueOf(ord.Ud));
        hashSet.add(Integer.valueOf(ord.Td));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.sf));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.of));
        hashSet.add(Integer.valueOf(ord.qf));
        hashSet.add(Integer.valueOf(ord.pf));
        hashSet.add(Integer.valueOf(ord.De));
        hashSet.add(Integer.valueOf(ord.eg));
        hashSet.add(Integer.valueOf(ord.Gl));
        hashSet.add(Integer.valueOf(ord.gf));
        hashSet.add(Integer.valueOf(ord.Pe));
        hashSet.add(Integer.valueOf(ord.n7));
        hashSet.add(Integer.valueOf(ord.q7));
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.pj));
        hashSet.add(Integer.valueOf(ord.tf));
        hashSet.add(Integer.valueOf(ord.Mf));
        hashSet.add(Integer.valueOf(ord.Uf));
        hashSet.add(Integer.valueOf(ord.Me));
        hashSet.add(Integer.valueOf(ord.Nf));
        hashSet.add(Integer.valueOf(ord.Je));
        hashSet.add(Integer.valueOf(ord.He));
        hashSet.add(Integer.valueOf(ord.Fe));
        hashSet.add(Integer.valueOf(ord.Ee));
        hashSet.add(Integer.valueOf(ord.p9));
        hashSet.add(Integer.valueOf(ord.o9));
        hashSet.add(Integer.valueOf(ord.k9));
        hashSet.add(Integer.valueOf(ord.j9));
        hashSet.add(Integer.valueOf(ord.i9));
        hashSet.add(Integer.valueOf(ord.e9));
        hashSet.add(Integer.valueOf(ord.g9));
        hashSet.add(Integer.valueOf(ord.c9));
        hashSet.add(Integer.valueOf(ord.d9));
        hashSet.add(Integer.valueOf(ord.U8));
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.O8));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.Cb));
        hashSet.add(Integer.valueOf(ord.id));
        hashSet.add(Integer.valueOf(ord.Ib));
        hashSet.add(Integer.valueOf(ord.vd));
        hashSet.add(Integer.valueOf(ord.ba));
        hashSet.add(Integer.valueOf(ord.aa));
        hashSet.add(Integer.valueOf(ord.Z9));
        hashSet.add(Integer.valueOf(ord.Y9));
        hashSet.add(Integer.valueOf(ord.Ac));
        hashSet.add(Integer.valueOf(ord.bf));
        hashSet.add(Integer.valueOf(ord.Cc));
        hashSet.add(Integer.valueOf(ord.Bc));
        hashSet.add(Integer.valueOf(ord.df));
        hashSet.add(Integer.valueOf(ord.cf));
        hashSet.add(Integer.valueOf(ord.gd));
        hashSet.add(Integer.valueOf(ord.Ue));
        hashSet.add(Integer.valueOf(ord.fd));
        hashSet.add(Integer.valueOf(ord.Te));
        hashSet.add(Integer.valueOf(ord.Bb));
        hashSet.add(Integer.valueOf(ord.zc));
        hashSet.add(Integer.valueOf(ord.Ab));
        hashSet.add(Integer.valueOf(ord.yc));
        hashSet.add(Integer.valueOf(ord.Fd));
        hashSet.add(Integer.valueOf(ord.Lb));
        hashSet.add(Integer.valueOf(ord.we));
        hashSet.add(Integer.valueOf(ord.ve));
        hashSet.add(Integer.valueOf(ord.wc));
        hashSet.add(Integer.valueOf(ord.ue));
        hashSet.add(Integer.valueOf(ord.vc));
        hashSet.add(Integer.valueOf(ord.te));
        hashSet.add(Integer.valueOf(ord.uc));
        hashSet.add(Integer.valueOf(ord.se));
        hashSet.add(Integer.valueOf(ord.tc));
        hashSet.add(Integer.valueOf(ord.re));
        hashSet.add(Integer.valueOf(ord.sc));
        hashSet.add(Integer.valueOf(ord.qe));
        hashSet.add(Integer.valueOf(ord.rc));
        hashSet.add(Integer.valueOf(ord.pe));
        hashSet.add(Integer.valueOf(ord.qc));
        hashSet.add(Integer.valueOf(ord.oe));
        hashSet.add(Integer.valueOf(ord.pc));
        hashSet.add(Integer.valueOf(ord.ne));
        hashSet.add(Integer.valueOf(ord.oc));
        hashSet.add(Integer.valueOf(ord.me));
        hashSet.add(Integer.valueOf(ord.nc));
        hashSet.add(Integer.valueOf(ord.le));
        hashSet.add(Integer.valueOf(ord.mc));
        hashSet.add(Integer.valueOf(ord.ke));
        hashSet.add(Integer.valueOf(ord.lc));
        hashSet.add(Integer.valueOf(ord.je));
        hashSet.add(Integer.valueOf(ord.kc));
        hashSet.add(Integer.valueOf(ord.ge));
        hashSet.add(Integer.valueOf(ord.ie));
        hashSet.add(Integer.valueOf(ord.he));
        hashSet.add(Integer.valueOf(ord.fe));
        hashSet.add(Integer.valueOf(ord.gc));
        hashSet.add(Integer.valueOf(ord.ee));
        hashSet.add(Integer.valueOf(ord.fc));
        hashSet.add(Integer.valueOf(ord.de));
        hashSet.add(Integer.valueOf(ord.ec));
        hashSet.add(Integer.valueOf(ord.ce));
        hashSet.add(Integer.valueOf(ord.Xb));
        hashSet.add(Integer.valueOf(ord.Wb));
        hashSet.add(Integer.valueOf(ord.be));
        hashSet.add(Integer.valueOf(ord.ae));
        hashSet.add(Integer.valueOf(ord.Yb));
        hashSet.add(Integer.valueOf(ord.ac));
        hashSet.add(Integer.valueOf(ord.Zb));
        hashSet.add(Integer.valueOf(ord.Xd));
        hashSet.add(Integer.valueOf(ord.Wd));
        hashSet.add(Integer.valueOf(ord.Zd));
        hashSet.add(Integer.valueOf(ord.dc));
        hashSet.add(Integer.valueOf(ord.Yd));
        hashSet.add(Integer.valueOf(ord.Vd));
        hashSet.add(Integer.valueOf(ord.cc));
        hashSet.add(Integer.valueOf(ord.bc));
        hashSet.add(Integer.valueOf(ord.Sd));
        hashSet.add(Integer.valueOf(ord.Rd));
        hashSet.add(Integer.valueOf(ord.Sb));
        hashSet.add(Integer.valueOf(ord.Od));
        hashSet.add(Integer.valueOf(ord.Rb));
        hashSet.add(Integer.valueOf(ord.Nd));
        hashSet.add(Integer.valueOf(ord.Md));
        hashSet.add(Integer.valueOf(ord.Qb));
        hashSet.add(Integer.valueOf(ord.Ld));
        hashSet.add(Integer.valueOf(ord.Pb));
        hashSet.add(Integer.valueOf(ord.Kd));
        hashSet.add(Integer.valueOf(ord.Ob));
        hashSet.add(Integer.valueOf(ord.Jd));
        hashSet.add(Integer.valueOf(ord.Id));
        hashSet.add(Integer.valueOf(ord.Gd));
        hashSet.add(Integer.valueOf(ord.Cd));
        hashSet.add(Integer.valueOf(ord.Kb));
        hashSet.add(Integer.valueOf(ord.Bd));
        hashSet.add(Integer.valueOf(ord.Kc));
        hashSet.add(Integer.valueOf(ord.Ad));
        hashSet.add(Integer.valueOf(ord.Jb));
        hashSet.add(Integer.valueOf(ord.zd));
        hashSet.add(Integer.valueOf(ord.hd));
        hashSet.add(Integer.valueOf(ord.yd));
        hashSet.add(Integer.valueOf(ord.xd));
        hashSet.add(Integer.valueOf(ord.wd));
        hashSet.add(Integer.valueOf(ord.ud));
        hashSet.add(Integer.valueOf(ord.td));
        hashSet.add(Integer.valueOf(ord.sd));
        hashSet.add(Integer.valueOf(ord.rd));
        hashSet.add(Integer.valueOf(ord.qd));
        hashSet.add(Integer.valueOf(ord.ka));
        hashSet.add(Integer.valueOf(ord.l7));
        hashSet.add(Integer.valueOf(ord.tb));
        hashSet.add(Integer.valueOf(ord.pd));
        hashSet.add(Integer.valueOf(ord.od));
        hashSet.add(Integer.valueOf(ord.Gb));
        hashSet.add(Integer.valueOf(ord.nd));
        hashSet.add(Integer.valueOf(ord.md));
        hashSet.add(Integer.valueOf(ord.ld));
        hashSet.add(Integer.valueOf(ord.Fb));
        hashSet.add(Integer.valueOf(ord.Eb));
        hashSet.add(Integer.valueOf(ord.kd));
        hashSet.add(Integer.valueOf(ord.jd));
        hashSet.add(Integer.valueOf(ord.Db));
        hashSet.add(Integer.valueOf(ord.ed));
        hashSet.add(Integer.valueOf(ord.dd));
        hashSet.add(Integer.valueOf(ord.zb));
        hashSet.add(Integer.valueOf(ord.yb));
        hashSet.add(Integer.valueOf(ord.xb));
        hashSet.add(Integer.valueOf(ord.wb));
        hashSet.add(Integer.valueOf(ord.vb));
        hashSet.add(Integer.valueOf(ord.ub));
        hashSet.add(Integer.valueOf(ord.Sc));
        hashSet.add(Integer.valueOf(ord.Qc));
        hashSet.add(Integer.valueOf(ord.Pc));
        hashSet.add(Integer.valueOf(ord.Xc));
        hashSet.add(Integer.valueOf(ord.Vc));
        hashSet.add(Integer.valueOf(ord.Uc));
        hashSet.add(Integer.valueOf(ord.mb));
        hashSet.add(Integer.valueOf(ord.lb));
        hashSet.add(Integer.valueOf(ord.Oc));
        hashSet.add(Integer.valueOf(ord.la));
        hashSet.add(Integer.valueOf(ord.i8));
        hashSet.add(Integer.valueOf(ord.h8));
        hashSet.add(Integer.valueOf(ord.g8));
        hashSet.add(Integer.valueOf(ord.f8));
        hashSet.add(Integer.valueOf(ord.e8));
        hashSet.add(Integer.valueOf(ord.d8));
        hashSet.add(Integer.valueOf(ord.c8));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.ad));
        hashSet.add(Integer.valueOf(ord.Zc));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.ja));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.v8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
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
        upa d = upa.d(messageMedia, this.q6, this.K5, this.q4, null, null, z, i2);
        d.K = h7();
        d.S = j;
        d.T = t7();
        d.V = this.D5;
        getSendMessagesHelper().q0(d);
        if (this.k4 == 0) {
            oa(false);
        }
        if (i == 0 || i == 1) {
            K4();
        }
        if (this.N5) {
            this.n6 = true;
        }
    }

    public final void b5(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Sd.b)[i];
            float f2 = (1.0f - this.Nd.e) * (1.0f - this.Ld.e) * f;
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

    public final void b6(boolean z) {
        TLRPC.User user;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.User user2;
        TLRPC.Chat chat;
        int i;
        TL_account.TL_businessIntro tL_businessIntro2;
        if ((this.j1 == null || z) && getParentActivity() != null) {
            FrameLayout frameLayout = this.j1;
            if (frameLayout == null) {
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                this.j1 = frameLayout2;
                frameLayout2.setVisibility(4);
                this.q1.addView(this.j1, 3, tzg.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.j1.setTranslationX(x7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.H0.R) {
                TextView textView = new TextView(getParentActivity());
                this.u2 = textView;
                textView.setText(qo6.M0(2131747779, null));
                this.u2.setTextSize(1, 14.0f);
                this.u2.setGravity(17);
                qsd.X(this.u2, ord.Tc, getResourceProvider());
                Vb(an.M(6.0f), this.u2);
                this.u2.setTypeface(an.o());
                this.u2.setPadding(an.M(10.0f), an.M(2.0f), an.M(10.0f), an.M(3.0f));
                this.j1.addView(this.u2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (l8()) {
                ri9 ri9Var = new ri9(getParentActivity(), this.k4, this.w4, this.j4, getResourceProvider());
                this.n1 = ri9Var;
                Vb(an.M(24.0f), ri9Var);
                this.j1.addView(this.n1, tzg.e(-2, -2, 17));
            } else if (this.k4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.i4;
                krd resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i3 = ord.Tc;
                ord.u0(i3, resourceProvider);
                ord.t0(i3);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231102);
                linearLayout.addView(imageView, tzg.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                qsd.X(textView2, i3, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(an.M(208.0f));
                textView2.setText(an.X2(qo6.M0(2131752645, null)));
                linearLayout.addView(textView2, tzg.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                qsd.X(textView3, i3, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(an.M(208.0f));
                String str2 = tL_businessChatLink.link;
                l71[] l71VarArr = l71.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(ord.X(503316480, 503316480, 5, 5));
                textView3.setPadding(an.M(7.0f), 0, an.M(7.0f), 0);
                textView3.setOnClickListener(new s(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, tzg.t(-2, -2, 49, 17, 0, 17, 17));
                this.o1 = linearLayout;
                Vb(an.M(24.0f), linearLayout);
                this.j1.addView(this.o1, tzg.e(-2, -2, 17));
            } else if ((this.ka != null && this.f != null && !this.n) || (this.z8 != null && a() != getUserConfig().e() && ((this.z8.contact_require_premium && !getUserConfig().p()) || this.z8.send_paid_messages_stars > sgb.v(this.currentAccount, false).m().amount))) {
                vd2 vd2Var = new vd2(getParentActivity(), this.currentAccount, this.ka, this.Na);
                this.l1 = vd2Var;
                Vb(an.M(16.0f), vd2Var);
                od();
                this.l1.setListener(new rr1(this, (byte) 4));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.k1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.k1.setGravity(17);
                this.k1.addView(this.l1, tzg.e(-2, -2, 17));
                this.j1.addView(this.k1, tzg.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.z8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.l1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.l1.setSticker(this.z8.business_intro.sticker);
                }
                nd();
            } else if (this.h == null) {
                if (this.B4 && this.k4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    ew1 ew1Var = this.q1;
                    px1 px1Var = this.Na;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    linearLayout3.setBackground(ord.f0(an.M(18.0f), linearLayout3, ew1Var, px1Var));
                    linearLayout3.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(12.0f));
                    linearLayout3.setOrientation(1);
                    vg0 vg0Var = new vg0(parentActivity2);
                    if (ord.h1(px1Var)) {
                        i = ord.Da;
                    } else {
                        i = ord.Tc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    g19.w(textView4, 1, 15.0f);
                    qsd.X(textView4, i, px1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(an.M(210.0f));
                    textView4.setText(qo6.M0(2131754225, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    qsd.X(textView5, i, px1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(an.M(160.0f));
                    textView5.setText(qo6.M0(2131743470, null));
                    linearLayout3.addView(vg0Var, tzg.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, tzg.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, tzg.r(-2, -2, 1));
                    TLRPC.Document W = q57.e0(mfe.w0).W("🥳");
                    if (W != null) {
                        j0c d = bw3.d(W.thumbs, ord.W6, 0.2f, false);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        vg0Var.o(oz5.b(W), null, "tgs", d, null);
                    }
                    this.j1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!u8() && this.k4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !yg2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    ew1 ew1Var2 = this.q1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    yb2 yb2Var = new yb2(parentActivity3, ew1Var2, i2, this.Na);
                    this.r1 = yb2Var;
                    this.j1.addView(yb2Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.r1.setStatusText(an.X2(qo6.M0(2131749080, null)));
                    }
                } else {
                    if (u8() && this.k4 == 0) {
                        str = this.z4 ? qo6.M0(2131747795, null) : qo6.M0(2131747737, null);
                    } else if (this.k4 == 1) {
                        str = qo6.M0(2131747730, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && kq7.O2(user3)) {
                                str = qo6.M0(2131749191, null);
                            }
                        }
                        if (this.k4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = qo6.M0(2131747762, null);
                        }
                    }
                    if (str == null) {
                        vd2 vd2Var2 = new vd2(getParentActivity(), this.currentAccount, this.ka, this.Na);
                        this.l1 = vd2Var2;
                        Vb(an.M(16.0f), vd2Var2);
                        od();
                        this.l1.setListener(new rr1(this, (byte) 5));
                        TLRPC.UserFull userFull2 = this.z8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.l1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.l1.setSticker(this.z8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.k1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.k1.setGravity(17);
                        this.k1.addView(this.l1, tzg.e(-2, -2, 17));
                        this.j1.addView(this.k1, tzg.e(-1, -2, 17));
                        nd();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.u2 = textView6;
                    textView6.setText(str);
                    this.u2.setTextSize(1, 14.0f);
                    this.u2.setGravity(17);
                    qsd.X(this.u2, ord.Tc, getResourceProvider());
                    Vb(an.M(30.0f), this.u2);
                    this.u2.setTypeface(an.o());
                    this.u2.setPadding(an.M(9.0f), an.M(2.0f), an.M(9.0f), an.M(3.0f));
                    this.j1.addView(this.u2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.r1 = new yb2(getParentActivity(), this.q1, 0, this.Na);
                int i4 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                yb2 yb2Var2 = this.r1;
                TLRPC.User user4 = this.f;
                if (i4 == 0) {
                    yb2Var2.setStatusText(qo6.a0(null, null, 2131751056, zfe.k(user4, true)));
                } else {
                    yb2Var2.setStatusText(qo6.a0(null, null, 2131751057, zfe.k(user4, true)));
                }
                this.j1.addView(this.r1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final ArrayList b7() {
        zv1 zv1Var = this.H0;
        if (zv1Var != null) {
            return zv1Var.T;
        }
        return null;
    }

    public final void b9(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        go0 go0Var;
        cb5 cb5Var;
        wn0 k;
        v22 v22Var;
        String str;
        if (getParentActivity() != null && this.wa == 0.0f) {
            if (this.k4 == 3) {
                Bundle bundle = new Bundle();
                long o7 = o7();
                if (o7 >= 0) {
                    bundle.putLong("user_id", o7);
                } else {
                    bundle.putLong("chat_id", -o7);
                }
                presentFragment(new rx1(bundle));
                return;
            }
            boolean z4 = false;
            if (m8()) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.t6;
                    if (i5 >= sparseArrayArr[0].size()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(sparseArrayArr[0].keyAt(i5)));
                    i5++;
                }
                lc(true, true);
                byte[] bArr = this.o4;
                String str2 = this.p4;
                co1 co1Var = new co1(this, (byte) 0);
                int i6 = zs9.u1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    zs9.z0(currentAccount, parentActivity, a, false, false, arrayList, x51.b0(this), getResourceProvider(), bArr, str2, co1Var);
                }
            } else if (this.k4 == 2) {
                finishFragment();
                aw1 aw1Var = this.w9;
                if (this.I0.getTag() == null) {
                    z4 = true;
                }
                aw1Var.l(true, z4);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Xc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.D8;
                            this.D8 = null;
                            getMessagesController().A5(new do1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                        String M0 = qo6.M0(2131754018, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.X = M0;
                        alertDialog$Builder.j(qo6.M0(2131747396, null), new bo1(this, (byte) 2));
                        dfVar.V = qo6.M0(2131689472, null);
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        showDialog(dfVar);
                        return;
                    }
                }
                if (zfe.B(user)) {
                    Xc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.D8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().T4(this.D8, this.f);
                    } else {
                        getSendMessagesHelper().q0(upa.b("/start", this.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.D8 = null;
                    fd(false);
                    return;
                }
                if (yg2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.Db) {
                            if (yg2.r0(chat) && (!h8() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    lc(true, true);
                                    kq7.w1(this.currentAccount).j(this.e.id, mfe.h(this.currentAccount).f(), 0, null, null, true, new b10(this, (byte) 5), new a31(this, context, (byte) 11), null, h8());
                                    return;
                                }
                                vr1 vr1Var = this.i6;
                                if (vr1Var != null) {
                                    an.r(vr1Var);
                                    this.i6 = null;
                                }
                                boolean h8 = h8();
                                lc(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new fo1(this, h8, (byte) 0), null, null, h8);
                                e38.e().k(e38.R4, new Object[0]);
                                m7 m7Var = this.d2;
                                if (m7Var != null && (v22Var = this.f1) != null && v22Var.d(m7Var) && this.g2.getVisibility() != 8 && this.g2.getTag(2131296587) != null) {
                                    kq7.w1(this.currentAccount).c4.edit().putInt("dialog_bar_vis3" + this.q6, 3).commit();
                                    getNotificationCenter().k(e38.S0, Long.valueOf(this.q6));
                                    return;
                                }
                                return;
                            } else if (h8() && this.Fb && this.e.in_news) {
                                this.Fb = false;
                                an.r(this.Jb);
                                this.Ib = true;
                                W4(false, false, false);
                                return;
                            } else if (h8()) {
                                if (h8() && !this.Db && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean t2 = getMessagesController().t2(this.q6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(this.q6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    i20 i20Var = this.Bb;
                                    if (i20Var == null || !((w4b) i20Var.d).g(i20Var)) {
                                        q51 q51Var = this.Cb;
                                        if (q51Var != null) {
                                            if (q51Var.m) {
                                                q51Var.b();
                                            }
                                            this.Cb = null;
                                        }
                                        i20 i20Var2 = this.Bb;
                                        if (i20Var2 == null) {
                                            w4b simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                fb5 fb5Var = this.O;
                                                if (fb5Var != null) {
                                                    fb5 fb5Var2 = this.N;
                                                    if (fb5Var2 == null) {
                                                        fb5Var2 = fb5Var;
                                                    }
                                                    cb5 cb5Var2 = new cb5(fb5Var2, fb5Var);
                                                    go0Var = new go0(cb5Var2, cb5Var2, cb5Var2);
                                                    go0Var.k = true;
                                                    go0Var.j = c7();
                                                    ipe ipeVar = this.p1;
                                                    rx1 rx1Var = this.Ma;
                                                    if (rx1Var == null) {
                                                        rx1Var = this;
                                                    }
                                                    ew1 ew1Var = rx1Var.q1;
                                                    go0Var.h = ipeVar;
                                                    go0Var.i = ew1Var;
                                                    go0Var.g = this.J;
                                                    cb5Var = cb5Var2;
                                                } else {
                                                    go0Var = this.Q;
                                                    cb5Var = null;
                                                }
                                                go0 go0Var2 = go0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = r1g.k(this.Na);
                                                }
                                                i20Var2 = new i20(this.h1, new nu1(this), simpleMenuOverlay, go0Var2, cb5Var, k, this.x, this.Na);
                                                this.Bb = i20Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) i20Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (t2) {
                                                i3 = 2131232277;
                                                i4 = 2131752270;
                                            } else {
                                                i3 = 2131231518;
                                                i4 = 2131752348;
                                            }
                                            i20Var2.e(i3, qo6.M0(i4, null), false, new fo1(this, t2, (byte) 1));
                                        }
                                        if (z5) {
                                            i20Var2.e(2131232036, qo6.M0(2131752466, null), false, new ro1(this, (byte) 7));
                                            i20Var2.e(2131232210, qo6.M0(2131752242, null), true, new ro1(this, (byte) 8));
                                        } else {
                                            if (z3) {
                                                i = 2131232424;
                                                i2 = 2131743364;
                                            } else {
                                                i = 2131232066;
                                                i2 = 2131754125;
                                            }
                                            i20Var2.e(i, qo6.M0(i2, null), false, new fo1(this, z3, (byte) 2));
                                            i20Var2.e(2131232105, qo6.M0(2131752243, null), true, new ro1(this, (byte) 9));
                                        }
                                        iu1 iu1Var = (iu1) i20Var2.b;
                                        w4b w4bVar = (w4b) i20Var2.d;
                                        if (!w4bVar.g(i20Var2) && iu1Var.getContainer().isAttachedToWindow() && iu1Var.getContainer().getWidth() != 0) {
                                            i20Var2.w = null;
                                            w4bVar.setOnClosed(new lu0(i20Var2, (byte) 29));
                                            w4bVar.h(i20Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Xc(true);
                                return;
                            }
                        }
                        return;
                    }
                }
                TLRPC.ChatFull chatFull = this.y8;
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
                dl.r(this, false, chat2, user3, z2, true, false, z, new bo1(this, (byte) 3));
            }
        }
    }

    public final void ba() {
        if (this.Wc == null) {
            return;
        }
        zp5[] zp5VarArr = {zp5.V0(getParentActivity(), this, this.resourceProvider, new x0(this, zp5VarArr, (byte) 19))};
    }

    public final void bb(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.bb(java.util.ArrayList, boolean):void");
    }

    public final void bd() {
        Drawable q0;
        ew1 ew1Var = this.q1;
        if (ew1Var != null && this.La == null) {
            if (this.Na.h == null || ew1Var.getBackgroundImage() == null) {
                if (this.q1.getBackgroundImage() == null || an.S1()) {
                    if (pxa.B0) {
                        q0 = this.q1.getCompactBackground();
                    } else {
                        q0 = ord.q0();
                    }
                    ew1 ew1Var2 = this.q1;
                    if (!pxa.B0) {
                        int i = ord.a;
                    }
                    ew1Var2.O(q0);
                }
            }
        }
    }

    @Override
    public final long c() {
        int i;
        if (!this.B4 && (i = this.k4) != 3 && i != 5 && i != 8) {
            return 0L;
        }
        return this.w4;
    }

    public final boolean c5() {
        boolean z;
        TLRPC.ChatFull chatFull = this.y8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            an.x1(getParentActivity().getCurrentFocus());
            kh6.j1(this, this.W1, this.X1, this.q6, false);
        }
        return z;
    }

    public final ea5 c7() {
        rx1 rx1Var = this.Ma;
        if (rx1Var != null) {
            return rx1Var.c7();
        }
        return this.glassEngine;
    }

    public final void c9(ArrayList arrayList, long j, ica icaVar, boolean z, int i) {
        if (z) {
            wpa.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            an.i3(new sq0(this, j, (byte) 3), 400L);
            icaVar.dismiss();
        }
    }

    public final void ca(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        j29 j29Var = new j29(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            j29Var.x2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        vg0 vg0Var = new vg0(getParentActivity());
        nn nnVar = new nn(an.M(160.0f), 4, vg0Var, false);
        vg0Var.setImageDrawable(nnVar);
        vg0Var.addOnAttachStateChangeListener(new ds1(nnVar, (byte) 0));
        nnVar.j(j, false);
        j29Var.y2 = true;
        j29Var.v2 = vg0Var;
        showDialog(j29Var);
    }

    @Override
    public final boolean canBeginSlide() {
        n4e n4eVar;
        yi9 yi9Var;
        mz1 mz1Var;
        if ((this.k4 != 5 || (!this.R6.isEmpty() && this.w4 != 0)) && (((n4eVar = this.r0) == null || (n4eVar.y <= 0.0f && !n4eVar.f0)) && !this.H9 && !this.Pd.f && this.T9)) {
            eu1 eu1Var = this.e0;
            if (!eu1Var.x3 && ((!eu1Var.g1 || (mz1Var = eu1Var.i1) == null || mz1Var.getVisibility() != 0) && ((!eu1Var.N0() || !eu1Var.p0.w) && !e.hasSheets(eu1Var.H3) && this.wa == 0.0f && ((yi9Var = this.Ga) == null || !yi9Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(View view, float f, float f2, boolean z) {
        vh7 vh7Var;
        int i;
        int i2;
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            vh7Var = wf2Var.getMessageObject();
            wf2Var.k1 = f;
            wf2Var.l1 = f2;
            og7 og7Var = wf2Var.sb;
            float f3 = wf2Var.l1;
            og7Var.h = wf2Var.getTranslationX() + f;
            og7Var.i = f3;
            og7Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof zn1) {
            vh7Var = ((zn1) view).getMessageObject();
        } else {
            vh7Var = null;
        }
        int j7 = j7(vh7Var);
        if ((vh7Var == null || ((i2 = vh7Var.D) != 30 && i2 != 18 && i2 != 25)) && j7 >= 2 && j7 != 20 && j7 != 21) {
            if (vh7Var == null || ((i = vh7Var.D) != 27 && i != 30 && !vh7Var.j5() && !vh7Var.C4() && !vh7.o3(vh7Var.k))) {
                J4(vh7Var, z, true);
                ad();
                Zd(false);
            }
        }
    }

    public final void cc(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.v4 = tL_forumTopic;
        this.t4 = arrayList;
        vh7 vh7Var = (vh7) w50.g(1, arrayList);
        this.q4 = vh7Var;
        this.K5 = vh7Var;
        this.E4 = i2;
        this.F4 = i3;
        this.G4 = Math.max(1, i2);
        this.w4 = this.q4.i1();
        this.x4 = i;
        this.y4 = chat;
        if (tL_forumTopic != null) {
            z = true;
        } else {
            z = false;
        }
        this.B4 = z;
        vh7 vh7Var2 = this.K5;
        TLRPC.MessageFwdHeader messageFwdHeader = vh7Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.z4 = z2;
        if (z) {
            vh7Var2.p = true;
        }
        Ad();
        Sd(false);
        fd(false);
    }

    public final void cd() {
        TLRPC.User user;
        boolean z;
        if (this.n0 != null && (user = this.f) != null && this.h == null && user.bot) {
            fv6 fv6Var = this.C8;
            boolean z2 = false;
            if (fv6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < fv6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) fv6Var.n(i);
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
            t7 t7Var = this.n0;
            if (z2) {
                t7Var.S(30);
            } else {
                t7Var.u(30);
            }
            t7 t7Var2 = this.n0;
            if (z) {
                t7Var2.S(31);
            } else {
                t7Var2.u(31);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.createView(android.content.Context):android.view.View");
    }

    public final void d5() {
        wf2 wf2Var;
        ov1 ov1Var;
        int i;
        if (!this.bd && this.Y3 && this.E0.K && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.E0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.E0.getChildAt(childCount);
                    if (childAt instanceof wf2) {
                        wf2Var = (wf2) childAt;
                        if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().k != null && wf2Var.getMessageObject().k.video_processing_pending) {
                            if (wf2Var.getCurrentPosition() != null) {
                                if (wf2Var.getMessageObject() != null && (wf2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = wf2Var.getCurrentPosition().l;
                                    if (wf2Var.getMessageObject().a4()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            wf2Var.getLocationInWindow(iArr);
                            float timeY = wf2Var.getTimeY() + iArr[1];
                            if (timeY >= an.M(240.0f) && timeY <= (an.q.y - an.M(25.0f)) - an.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    wf2Var = null;
                    break;
                }
            }
            if (wf2Var != null) {
                this.bd = true;
                ov1 ov1Var2 = new ov1(this, getParentActivity());
                ov1Var2.r(true);
                ov1Var2.O = Layout.Alignment.ALIGN_CENTER;
                ov1Var2.d = 3500L;
                ov1Var2.a0 = true;
                ov1Var2.e = true;
                ov1Var2.h = an.M(150.0f);
                ov1Var2.s(8.0f);
                this.U1 = ov1Var2;
                ov1Var2.v(qo6.M0(2131743047, null));
                this.U1.l(this.P, null);
                this.q1.addView(this.U1, tzg.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                wf2Var.getLocationInWindow(iArr);
                this.V1 = wf2Var.getTimeY() + iArr[1];
                this.U1.setTranslationY(((-ov1Var.getTop()) - an.M(120.0f)) + this.V1);
                this.U1.q(0.0f, (wf2Var.V9 / 2.0f) + (-an.M(16.0f)) + iArr[0] + wf2Var.X9);
                this.U1.y();
                return;
            }
            an.r(new b10(this, (byte) 12));
            an.i3(new b10(this, (byte) 12), 2000L);
        }
    }

    public final void d6() {
        if (this.b4 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.k4;
        if (i == 3) {
            tL_message.message = qo6.M0(2131745456, null);
        } else if (i == 9) {
            tL_message.message = qo6.M0(2131742239, null);
        } else {
            tL_message.message = qo6.M0(2131752614, null);
        }
        tL_message.id = 0;
        vh7 vh7Var = new vh7(this.currentAccount, tL_message, false, false);
        this.b4 = vh7Var;
        vh7Var.D = 10;
        vh7Var.U = xd2.b;
    }

    public final qh7 d7(long j) {
        return (qh7) this.U6.f(j);
    }

    public final boolean d8() {
        if (!yg2.c0(this.e) || this.B4) {
            if (yg2.p0(this.e) && c() == 0 && !this.m4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void d9(fy0 fy0Var, String str) {
        if (kq7.w1(this.currentAccount).V2(true)) {
            fy0Var.run();
            g31.o(getParentActivity(), str, false, null);
            return;
        }
        dl.l0(getParentActivity(), this.Na, str, true, new iq1((byte) 1, fy0Var, this, str));
    }

    public final void da(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        sgb v = sgb.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void db(int i) {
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
                File r0 = an.r0(null, false);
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
                    this.u8 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
                return;
            } catch (Exception e) {
                mk4.g(e, true);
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
                if (yg2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                no8 no8Var = new no8(0, z, true, this);
                if (this.k4 == 9) {
                    no8Var.M = (byte) 1;
                    no8Var.N = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !yg2.N(chat) && this.e.slowmode_enabled) {
                        no8Var.M = (byte) 10;
                        no8Var.N = true;
                    } else {
                        if (this.M5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        no8Var.M = b;
                        no8Var.N = z2;
                    }
                }
                no8Var.b0 = new g4a(this, (byte) 19);
                presentFragment(no8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = an.t0(false);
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
                        this.u8 = t0.getAbsolutePath();
                    }
                    startActivityForResult(intent2, 2);
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void dc(ViewGroup viewGroup) {
        if (this.n0 != null && !this.inPreviewMode && !this.yb && this.Ma == null && (this.fragmentView instanceof FrameLayout)) {
            fb5 fb5Var = this.O;
            if (fb5Var != null) {
                fb5 fb5Var2 = this.N;
                if (fb5Var2 == null) {
                    fb5Var2 = fb5Var;
                }
                cb5 cb5Var = new cb5(fb5Var2, fb5Var);
                go0 go0Var = new go0(cb5Var, cb5Var, cb5Var);
                go0Var.k = true;
                go0Var.j = c7();
                go0Var.h = this.p1;
                go0Var.i = viewGroup;
                go0Var.g = this.J;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.a1 = go0Var;
                aVar.b1 = cb5Var;
            }
            this.actionBar.setMenuRise(an.M(8.0f));
            this.n0.setSubMenuOverlayProvider(new go1(this, (byte) 0));
        }
    }

    public final void dd(ys0 ys0Var) {
        String charSequence;
        if (kq7.w1(this.currentAccount).o4.t()) {
            CharSequence text = ys0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            nzg.b(charSequence, new dg(this, ys0Var, text, (byte) 10), new ue1(ys0Var, (byte) 6), false);
            return;
        }
        ys0Var.setClickable(false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        vh7 vh7Var;
        TLRPC.MessageReplies messageReplies;
        vh7 vh7Var2;
        yw5 yw5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull c2;
        TLRPC.User b2;
        boolean z;
        TLRPC.User b22;
        kt1 kt1Var;
        eu1 eu1Var;
        TLRPC.Chat chat;
        o04 editField;
        boolean z2;
        boolean z3;
        bob bobVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        eu1 eu1Var2;
        final rx1 rx1Var = this;
        if (i == e38.C) {
            rx1Var.B6(objArr);
            return;
        }
        if (i == e38.s4) {
            pt1 pt1Var = rx1Var.E0;
            if (pt1Var != null) {
                pt1Var.n1();
            }
            xg7 xg7Var = rx1Var.va;
            if (xg7Var != null) {
                xg7Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == e38.H) {
                if (((Integer) objArr[0]).intValue() == rx1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        rx1Var.finishFragment();
                        i5.b(rx1Var.currentAccount);
                    }
                }
            } else if (i == e38.y3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                z61 z61Var = rx1Var.c2;
                if (z61Var != null && z61Var.isShowing()) {
                    rx1Var.c2.V(true);
                }
                if (z2 && (eu1Var2 = rx1Var.e0) != null && eu1Var2.Z0()) {
                    rx1Var.e0.Q0(true);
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
                        Dialog dialog = rx1Var.visibleDialog;
                        if ((dialog instanceof bob) && (tL_messages_stickerSet = (bobVar = (bob) dialog).L1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            bobVar.L1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (bobVar.m1 != null) {
                                bobVar.R0();
                                bobVar.P0();
                                bobVar.m1.f();
                            }
                            bobVar.O0();
                            q57.e0(bobVar.a).t1(bobVar.L1);
                            bobVar.z0();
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
                                    x51 x51Var = new x51(bobVar.c, rx1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744297;
                                    } else {
                                        i3 = 2131744298;
                                    }
                                    q51 q = x51Var.q(document, qo6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final bob bobVar2 = new bob(rx1Var.getParentActivity(), rx1Var, tL_inputStickerSetID, null, rx1Var.e0, rx1Var.Na);
                            final boolean z6 = z3;
                            rx1Var = this;
                            bobVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    rx1.this.k9(objArr, bobVar2, z6, stickerSet2);
                                }
                            });
                            rx1Var.showDialog(bobVar2);
                        }
                    }
                }
            } else if (i == e38.r4) {
                pt1 pt1Var2 = rx1Var.E0;
                if (pt1Var2 != null) {
                    pt1Var2.n1();
                }
                TextView textView = rx1Var.j3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    i5b i5bVar = rx1Var.W2[i5];
                    if (i5bVar != null) {
                        i5bVar.invalidate();
                    }
                }
                wt1 wt1Var = rx1Var.b2;
                if (wt1Var != null) {
                    wt1Var.getListView().n1();
                }
                cw cwVar = rx1Var.e4;
                if (cwVar != null) {
                    cwVar.n1();
                }
                UndoView undoView = rx1Var.R3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                eu1 eu1Var3 = rx1Var.e0;
                if (eu1Var3 != null && (editField = eu1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                fx1[] fx1VarArr = rx1Var.X2;
                fx1 fx1Var = fx1VarArr[0];
                if (fx1Var != null) {
                    fx1Var.invalidate();
                }
                fx1 fx1Var2 = fx1VarArr[1];
                if (fx1Var2 != null) {
                    fx1Var2.invalidate();
                }
            } else if (i == e38.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == e38.i1) {
                Long l = (Long) objArr[0];
                if (rx1Var.y8 != null && (chat = rx1Var.e) != null && chat.id == l.longValue()) {
                    rx1Var.y8.online_count = ((Integer) objArr[1]).intValue();
                    kt1 kt1Var2 = rx1Var.t1;
                    if (kt1Var2 != null) {
                        kt1Var2.m();
                        rx1Var.t1.n(false);
                    }
                }
            } else if (i == e38.F) {
                if (((Long) objArr[0]).longValue() == rx1Var.q6 && (eu1Var = rx1Var.e0) != null) {
                    eu1Var.P2(false, true);
                }
            } else if (i == e38.o3) {
                eu1 eu1Var4 = rx1Var.e0;
                if (eu1Var4 != null) {
                    eu1Var4.Q2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = kq7.A5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (rx1Var.e != null) {
                        TLRPC.Chat O0 = rx1Var.getMessagesController().O0(Long.valueOf(rx1Var.e.id));
                        if (O0 != null) {
                            rx1Var.e = O0;
                        }
                    } else if (rx1Var.f != null && (b2 = rx1Var.getMessagesController().b2(Long.valueOf(rx1Var.f.id))) != null) {
                        rx1Var.f = b2;
                    }
                    rx1Var.Pd(true);
                }
                if (!rx1Var.u8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (rx1Var.e != null && (kt1Var = rx1Var.t1) != null) {
                        kt1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    rx1Var.t();
                    rx1Var.Zd(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && rx1Var.e != null) {
                    rx1Var.i8();
                    TLRPC.Chat O02 = rx1Var.getMessagesController().O0(Long.valueOf(rx1Var.e.id));
                    if (O02 != null) {
                        rx1Var.e = O02;
                        rx1Var.i8();
                        z = !rx1Var.u8();
                        rx1Var.fd(false);
                        eu1 eu1Var5 = rx1Var.e0;
                        if (eu1Var5 != null) {
                            eu1Var5.S1(rx1Var.currentAccount, rx1Var.q6);
                        }
                        x94 x94Var = rx1Var.X3;
                        if (x94Var != null) {
                            x94Var.j();
                        }
                    }
                }
                TLRPC.User user = rx1Var.f;
                if (user != null && zfe.w(user) && (b22 = rx1Var.getMessagesController().b2(Long.valueOf(rx1Var.f.id))) != null) {
                    rx1Var.f = b22;
                }
                if (rx1Var.k2 != null) {
                    boolean O4 = rx1Var.O4();
                    m5e m5eVar = rx1Var.k2;
                    if (m5eVar.c != O4) {
                        m5eVar.setTabsEnabled(O4);
                        if (rx1Var.r0 != null && !rx1Var.v8()) {
                            rx1Var.r0.d();
                        }
                        rx1Var.Wd();
                    }
                }
                kt1 kt1Var3 = rx1Var.t1;
                if (kt1Var3 != null && z) {
                    kt1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    rx1Var.Sd(true);
                }
                t7 t7Var = rx1Var.n0;
                if (t7Var != null) {
                    if (yg2.T(rx1Var.e) && !yg2.p0(rx1Var.e)) {
                        long j2 = rx1Var.e.linked_monoforum_id;
                        if (j2 != 0 && yg2.z(rx1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.Q(70, z4);
                }
            } else if (i == 1) {
                mk4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!rx1Var.yb) {
                    if (longValue == rx1Var.q6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = rx1Var.k4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !rx1Var.isPaused && LaunchActivity.T() == rx1Var && rx1Var.C5 == null && !arrayList.isEmpty() && ((vh7) arrayList.get(0)).i1() < 0) {
                                int i1 = ((vh7) arrayList.get(0)).i1();
                                if (((vh7) arrayList.get(0)).k != null && ((vh7) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                rx1Var.Ka(i1, z5);
                            }
                            mk4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !rx1Var.Hd && rx1Var.f != null && rx1Var.a() != rx1Var.getUserConfig().e() && (c2 = rx1Var.getMessagesController().c2(rx1Var.f.id)) != null && c2.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    vh7 vh7Var3 = (vh7) arrayList.get(i4);
                                    if (vh7Var3.i1() > 0 && !vh7Var3.Z3() && !vh7Var3.C4()) {
                                        rx1Var.Hd = true;
                                        rx1Var.getMessagesController().k3(rx1Var.f, rx1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            rx1Var.bb(arrayList, true);
                        }
                    } else if (yg2.T(rx1Var.e) && !rx1Var.e.megagroup && (chatFull = rx1Var.y8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            vh7 vh7Var4 = (vh7) arrayList.get(i9);
                            if (vh7Var4.p4()) {
                                rx1Var.S6.put(vh7Var4.i1(), vh7Var4);
                            }
                        }
                        rx1Var.P5();
                    }
                    mk4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == e38.E) {
                rx1Var.ia(true);
            } else if (i == e38.D) {
                rx1Var.F4();
            } else if (i == e38.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == rx1Var.q6) {
                        rx1Var.finishFragment();
                    }
                } else if (an.S1() && (yw5Var = rx1Var.parentLayout) != null && yw5Var.getFragmentStack().size() > 1) {
                    rx1Var.finishFragment();
                } else {
                    rx1Var.removeSelfFromStack(true);
                }
            } else if (i == e38.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == rx1Var.a() && (booleanValue2 || rx1Var.parentLayout.getLastFragment() != rx1Var)) {
                    if (rx1Var.parentLayout.getLastFragment() == rx1Var) {
                        rx1Var.finishFragment();
                    } else {
                        rx1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = e38.A;
                SparseArray[] sparseArrayArr = rx1Var.L6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = rx1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (vh7Var2 = (vh7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && vh7Var2.G2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (rx1Var.N5) {
                            po1 po1Var = rx1Var.H4;
                            if (po1Var != null) {
                                an.r(po1Var);
                                rx1Var.H4 = null;
                            }
                            vh7Var2.k.replies.read_max_id = intValue3;
                        } else {
                            po1 po1Var2 = new po1(rx1Var, vh7Var2, intValue3);
                            rx1Var.H4 = po1Var2;
                            an.i3(po1Var2, 500L);
                        }
                    }
                } else if (i == e38.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = rx1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (vh7Var = (vh7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = vh7Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer C1 = rx1Var.getMessagesController().C1(yg2.M(rx1Var.e, rx1Var.getMessagesController().P0(rx1Var.e.id), false));
                            int size3 = vh7Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (vh7.F1(vh7Var.k.replies.recent_repliers.get(i11)) == vh7.F1(C1)) {
                                    vh7Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            vh7Var.k.replies.recent_repliers.add(0, C1);
                        }
                        TLRPC.MessageReplies messageReplies2 = vh7Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = e38.z;
                    int i13 = e38.y;
                    if ((i == i13 || i == i12) && rx1Var.q6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = rx1Var.w4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = rx1Var.E4;
                            ArrayList arrayList2 = rx1Var.R6;
                            if (intValue4 > i14) {
                                rx1Var.E4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    vh7 vh7Var5 = (vh7) arrayList2.get(i15);
                                    int i16 = vh7Var5.i1();
                                    if (!vh7Var5.Z3() && i16 > 0 && i16 <= rx1Var.E4) {
                                        if (!vh7Var5.R4()) {
                                            break;
                                        }
                                        vh7Var5.W5();
                                        zv1 zv1Var = rx1Var.H0;
                                        if (zv1Var != null) {
                                            zv1Var.H(vh7Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > rx1Var.F4) {
                                rx1Var.F4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i17 = 0; i17 < size5; i17++) {
                                    vh7 vh7Var6 = (vh7) arrayList2.get(i17);
                                    int i18 = vh7Var6.i1();
                                    if (vh7Var6.Z3() && i18 > 0 && i18 <= rx1Var.F4) {
                                        if (!vh7Var6.R4()) {
                                            break;
                                        }
                                        vh7Var6.W5();
                                        zv1 zv1Var2 = rx1Var.H0;
                                        if (zv1Var2 != null) {
                                            zv1Var2.M(vh7Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        rx1Var.w6(i, objArr);
        rx1Var.x6(i, objArr);
        rx1Var.y6(i, objArr);
        rx1Var.z6(i, objArr);
        rx1Var.A6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        z61 z61Var = this.c2;
        if (z61Var != null && this.visibleDialog == z61Var) {
            z61Var.s1.r0(false);
            this.c2.d();
            this.c2.s1.A0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.c2 && dialog != this.Ka && !(dialog instanceof nz0) && super.dismissDialogOnPause(dialog)) {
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

    @Override
    public final void e0(float f, int i) {
        if (i == 2 && f == 0.0f) {
            tx8 tx8Var = this.Wd;
            if (tx8Var != null) {
                this.q1.removeView(tx8Var);
                this.Wd = null;
            }
            eu1 eu1Var = this.e0;
            if (eu1Var != null) {
                eu1Var.u1();
            }
        }
    }

    public final void e5(boolean z) {
        if (this.k7 == 0) {
            if (z && !this.l7.isEmpty()) {
                this.k7 = System.currentTimeMillis();
            } else {
                this.k7 = 1L;
            }
            r8();
            pt1 pt1Var = this.E0;
            if (pt1Var != null) {
                pt1Var.invalidate();
            }
        }
    }

    public final void e6() {
        if (this.c4 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = qo6.M0(2131742240, null);
        tL_message.id = 0;
        vh7 vh7Var = new vh7(this.currentAccount, tL_message, false, false);
        this.c4 = vh7Var;
        vh7Var.D = 10;
        vh7Var.U = xd2.b;
    }

    public final float e7() {
        rx1 rx1Var = this.Ma;
        if (rx1Var != null) {
            this = rx1Var;
        }
        cu1 cu1Var = this.I1;
        if (cu1Var == null) {
            return 0.0f;
        }
        return cu1Var.b;
    }

    public final boolean e8() {
        return zfe.w(this.f);
    }

    public final void e9(fy0 fy0Var, String str) {
        if (kq7.w1(this.currentAccount).V2(false)) {
            fy0Var.run();
            getParentActivity();
            g31.p(str);
            return;
        }
        dl.l0(getParentActivity(), this.Na, str, false, new iq1((byte) 0, fy0Var, this, str));
    }

    public final void ea(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = qo6.M0(2131745855, null);
        if (yg2.p0(this.e)) {
            i = 2131745859;
        } else {
            i = 2131745860;
        }
        SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, i, dm3.s(j)));
        if (l.longValue() > 0) {
            str = qo6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        dl.f0(parentActivity, M0, X2, str, qo6.M0(2131751740, null), new oq1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void eb(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.eb(int):void");
    }

    public final void ec() {
        an.F3(5.0f, this.E0, null);
        oz0.APP_ERROR.a();
        eu1 eu1Var = this.e0;
        for (int i = 0; i < eu1Var.getChildCount(); i++) {
            an.F3(5.0f, eu1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            an.F3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void ed() {
        if (this.k2 == null) {
            return;
        }
        float d = this.w.d();
        this.k2.setSideMenuBackgroundMarginBottom(((this.Y.getInputBubbleHeight() + an.M(9.0f)) - an.M(5.0f)) + d);
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.extendActionMode(android.view.Menu):boolean");
    }

    @Override
    public final float f() {
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            return eu1Var.getVmButtonSlide();
        }
        return 0.0f;
    }

    public final void f5(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        vh7 vh7Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        vh7 vh7Var2 = this.M5;
        if (vh7Var2 != null && (message = vh7Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.C5 != null && vh7Var2 != null) {
            int i = vh7Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.d6) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            an.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (zh7.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
                if (z) {
                    this.d6 = null;
                    eu1 eu1Var = this.e0;
                    if (eu1Var != null) {
                        eu1Var.P3 = null;
                        eu1Var.Q3 = true;
                    }
                    zh7 zh7Var = this.C5;
                    if (zh7Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = eu1Var.getFieldText();
                        vh7 vh7Var3 = this.K5;
                        if (vh7Var3 == this.q4) {
                            vh7Var = null;
                        } else {
                            vh7Var = vh7Var3;
                        }
                        zh7Var.e(i2, null, fieldText, vh7Var, this.I5, this.M5);
                    }
                    J6();
                    L6();
                }
            }
        }
    }

    public final boolean f6(android.view.View r90, boolean r91, boolean r92, float r93, float r94, boolean r95, boolean r96, boolean r97) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.f6(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final int f7(vh7 vh7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        wf2 wf2Var = this.R9;
        if (wf2Var == null) {
            wf2 wf2Var2 = new wf2(getParentActivity(), this.currentAccount, true, this.lb, this.Na);
            this.R9 = wf2Var2;
            wf2Var = wf2Var2;
        }
        if (this.e == null && !zfe.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        wf2Var.l6 = z2;
        wf2 wf2Var3 = this.R9;
        int i = this.k4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        wf2Var3.n6 = z3;
        if (i == 3 && this.yb) {
            z4 = true;
        } else {
            z4 = false;
        }
        wf2Var3.o6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        wf2Var3.p6 = z5;
        if (yg2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        wf2Var3.q6 = z6;
        this.R9.e7 = a8();
        this.R9.f7 = p8();
        this.R9.g7 = o8();
        return this.R9.r0(vh7Var, (qh7) this.U6.f(vh7Var.g1()), z);
    }

    public final boolean f8() {
        if (this.k4 == 1) {
            return true;
        }
        return false;
    }

    public final void f9(java.lang.String r9, defpackage.vh7 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.f9(java.lang.String, vh7, boolean):void");
    }

    public final void fa(long j, long j2) {
        sgb.v(this.currentAccount, false).z(j, j2, new aq1(this, j, j2, (byte) 0));
    }

    public final boolean fb(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
        if (this.E8 != 0 && !tL_inlineButtonTypeSwitchInline.same_peer && this.parentLayout != null) {
            String str = "@" + this.f.username + " " + tL_inlineButtonTypeSwitchInline.query;
            if (this.E8 == this.q6) {
                this.E8 = 0L;
                this.e0.setFieldText(str);
                return true;
            }
            getMediaDataController().V1(this.E8, 0L, str, null, null, null, null, 0L, false, false, null);
            if (this.parentLayout.getFragmentStack().size() > 1) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if ((eVar instanceof rx1) && ((rx1) eVar).q6 == this.E8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = dm3.B(this.E8);
                long j = this.E8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = dm3.D(j);
                    long j2 = this.E8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                H4();
                presentFragment(new rx1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void fc() {
        vh7 vh7Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.t6;
            if (vh7Var == null && sparseArrayArr[i].size() != 0) {
                vh7Var = (vh7) this.L6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.u6[i].clear();
            this.v6[i].clear();
        }
        if (getParentActivity() != null && vh7Var != null && ((vh7.d5(vh7Var.k) || vh7Var.s4()) && vh7Var.I0() != null)) {
            TLRPC.Document I0 = vh7Var.I0();
            hk4.I(this.currentAccount);
            File M = hk4.M(I0, null, false, true);
            TLRPC.Message message = vh7Var.k;
            if (message != null && message.attachPath != null && (M == null || !M.exists())) {
                M = new File(vh7Var.k.attachPath);
            }
            if (M != null && M.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!vh7.X4(vh7Var.k) && !vh7Var.s4()) {
                    intent.setType(vh7Var.x1());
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
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb.toString(), M));
                        intent.setFlags(1);
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(M));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, qo6.M0(2131745015, null)), 500);
            }
        }
        K7();
        zd(0, true);
        Zd(false);
        Md();
    }

    public final void fd(boolean r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.fd(boolean):void");
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        o8 o8Var = this.p9;
        if (o8Var != null) {
            o8Var.e = false;
            T5(true);
        }
    }

    public final void g5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.g5():void");
    }

    public boolean g8() {
        if (this.q1.getKeyboardHeight() > an.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void g9(String str) {
        o.c(str, this.currentAccount, this.q1, null, this.Na);
    }

    public final void ga(ArrayList arrayList) {
        m5e m5eVar;
        if (arrayList != null && (m5eVar = this.k2) != null && m5eVar.a0) {
            for (int i = 0; i < arrayList.size(); i++) {
                vh7 vh7Var = (vh7) arrayList.get(i);
                if (vh7Var != null && vh7Var.D == 36) {
                    TLRPC.MessageMedia r1 = vh7.r1(vh7Var.k);
                    ConcurrentHashMap concurrentHashMap = v7f.a;
                    if (r1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!vh7Var.X2) {
                            vh7Var.X2 = true;
                            vh7Var.o0(null);
                        }
                    }
                }
                if (vh7Var != null && pxa.B0 && !vh7Var.a4() && vh7Var.g1() != 0 && !vh7Var.X2) {
                    vh7Var.X2 = true;
                    vh7Var.o0(null);
                }
            }
        }
    }

    public final void gb(int i, vh7 vh7Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = qo6.u(vh7Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(vh7Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        vh7 vh7Var2 = new vh7(this.currentAccount, tL_message, false, false);
        vh7Var2.D = 10;
        vh7Var2.U = xd2.b;
        vh7Var2.l0 = true;
        vh7Var2.m1 = A7(vh7Var.X);
        this.H0.T.add(i, vh7Var2);
    }

    public final void gc(int i, vh7 vh7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
        String M0 = qo6.M0(2131744976, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                dfVar.X = qo6.M0(2131754022, null);
            } else {
                String k = ayb.k(new StringBuilder("+"), getUserConfig().f().phone, wn8.g());
                TLRPC.User user2 = this.f;
                dfVar.X = an.X2(qo6.a0("AreYouSureShareMyContactInfoUser", null, 2131754020, k, b03.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            dfVar.X = qo6.M0(2131754023, null);
        }
        alertDialog$Builder.j(qo6.M0(2131745017, null), new wg(this, i, vh7Var, (byte) 3));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        showDialog(dfVar);
    }

    public final void gd() {
        fd(false);
    }

    @Override
    public final tw5 getBackButtonState() {
        return tw5.a;
    }

    @Override
    public final zz3 getEdgeToEdgeSupportMode() {
        return zz3.c;
    }

    @Override
    public final wg2 getGroupCall() {
        wg2 wg2Var;
        if (this.k4 == 0 && (wg2Var = this.v8) != null && (wg2Var.b instanceof TLRPC.TL_groupCall)) {
            return wg2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.k4 == 2) {
            ArrayList arrayList = this.R6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.M(80.0f) + f7((vh7) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public krd getResourceProvider() {
        return this.Na;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        i5b i5bVar;
        i5b i5bVar2;
        View view;
        j94 j94Var;
        j94 j94Var2;
        j94 j94Var3;
        j94 j94Var4;
        j94 j94Var5;
        j94 j94Var6;
        j94 j94Var7;
        j94 j94Var8;
        j94 j94Var9;
        j94 j94Var10;
        j94 j94Var11;
        j94 j94Var12;
        View view2;
        if (this.B7) {
            return null;
        }
        int i = 0;
        if (this.Ja) {
            this.Ja = false;
            return null;
        }
        k30 k30Var = new k30(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.ye));
        arrayList.add(new ssd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.ze));
        arrayList.add(new ssd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ae));
        arrayList.add(new ssd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Be));
        m8();
        arrayList.add(new ssd(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.A8));
        arrayList.add(new ssd(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.z8));
        kt1 kt1Var = this.t1;
        if (kt1Var != null) {
            i5bVar = kt1Var.getTitleTextView();
        } else {
            i5bVar = null;
        }
        arrayList.add(new ssd(i5bVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.u8));
        kt1 kt1Var2 = this.t1;
        if (kt1Var2 != null) {
            i5bVar2 = kt1Var2.getTitleTextView();
        } else {
            i5bVar2 = null;
        }
        int i2 = ord.v8;
        arrayList.add(new ssd(i5bVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        kt1 kt1Var3 = this.t1;
        if (kt1Var3 != null) {
            view = kt1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new ssd(i2, view));
        arrayList.add(new ssd(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.w8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = ord.x8;
        arrayList.add(new ssd(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.r8));
        vg7 vg7Var = (vg7) getThemedDrawable("drawableMsgIn");
        vg7 vg7Var2 = (vg7) getThemedDrawable("drawableMsgInMedia");
        vg7 vg7Var3 = (vg7) getThemedDrawable("drawableMsgInSelected");
        vg7 vg7Var4 = (vg7) getThemedDrawable("drawableMsgInMediaSelected");
        vg7 vg7Var5 = (vg7) getThemedDrawable("drawableMsgOut");
        vg7 vg7Var6 = (vg7) getThemedDrawable("drawableMsgOutMedia");
        vg7 vg7Var7 = (vg7) getThemedDrawable("drawableMsgOutSelected");
        vg7 vg7Var8 = (vg7) getThemedDrawable("drawableMsgOutMediaSelected");
        if (vg7Var != null) {
            Drawable[] drawableArr = vg7Var.A;
            int i4 = ord.na;
            arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, drawableArr, (rsd) null, i4));
            arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, vg7Var2.A, (rsd) null, i4));
            Drawable[] drawableArr2 = vg7Var5.A;
            int i5 = ord.nb;
            arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, drawableArr2, (rsd) null, i5));
            arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, vg7Var6.A, (rsd) null, i5));
        }
        if (!this.Na.q(false)) {
            arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{vg7Var5, vg7Var6}, (rsd) null, ord.ob));
            arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{vg7Var5, vg7Var6}, (rsd) null, ord.pb));
            arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{vg7Var5, vg7Var6}, (rsd) null, ord.qb));
        }
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{vg7Var7, vg7Var8}, (rsd) null, ord.Mc));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.bd));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.cd));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hd));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nb));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Pd));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Tb));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qd));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ub));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Vb));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.hc));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.jc));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.ic));
        arrayList.add(new ssd(this.E0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.af));
        this.Na.getClass();
        hu1 hu1Var = this.k3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = ord.De;
        arrayList.add(new ssd(hu1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (rsd) null, i6));
        arrayList.add(new ssd(this.X, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (rsd) null, i6));
        arrayList.add(new ssd(this.e0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (rsd) null, ord.Gl));
        arrayList.add(new ssd(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ke));
        arrayList.add(new ssd(this.e0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Le));
        arrayList.add(new ssd(this.e0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (rsd) null, ord.Vf));
        arrayList.add(new ssd(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Yf));
        eu1 eu1Var = this.e0;
        int i7 = ord.Xf;
        arrayList.add(new ssd(eu1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i7));
        arrayList.add(new ssd(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i7));
        arrayList.add(new ssd(this.e0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (rsd) null, ord.Zf));
        arrayList.add(new ssd(this.e0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (rsd) null, ord.Of));
        arrayList.add(new ssd(this.e0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, k30Var, ord.Rf));
        eu1 eu1Var2 = this.e0;
        if (eu1Var2 != null) {
            j94Var = eu1Var2.getEmojiView();
        } else {
            j94Var = null;
        }
        arrayList.add(new ssd(j94Var, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.wf));
        eu1 eu1Var3 = this.e0;
        if (eu1Var3 != null) {
            j94Var2 = eu1Var3.getEmojiView();
        } else {
            j94Var2 = null;
        }
        arrayList.add(new ssd(j94Var2, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.xf));
        eu1 eu1Var4 = this.e0;
        if (eu1Var4 != null) {
            j94Var3 = eu1Var4.getEmojiView();
        } else {
            j94Var3 = null;
        }
        arrayList.add(new ssd(j94Var3, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.yf));
        eu1 eu1Var5 = this.e0;
        if (eu1Var5 != null) {
            j94Var4 = eu1Var5.getEmojiView();
        } else {
            j94Var4 = null;
        }
        arrayList.add(new ssd(j94Var4, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.Af));
        eu1 eu1Var6 = this.e0;
        if (eu1Var6 != null) {
            j94Var5 = eu1Var6.getEmojiView();
        } else {
            j94Var5 = null;
        }
        arrayList.add(new ssd(j94Var5, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.Bf));
        eu1 eu1Var7 = this.e0;
        if (eu1Var7 != null) {
            j94Var6 = eu1Var7.getEmojiView();
        } else {
            j94Var6 = null;
        }
        arrayList.add(new ssd(j94Var6, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.Df));
        eu1 eu1Var8 = this.e0;
        if (eu1Var8 != null) {
            j94Var7 = eu1Var8.getEmojiView();
        } else {
            j94Var7 = null;
        }
        arrayList.add(new ssd(j94Var7, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.Ef));
        eu1 eu1Var9 = this.e0;
        if (eu1Var9 != null) {
            j94Var8 = eu1Var9.getEmojiView();
        } else {
            j94Var8 = null;
        }
        arrayList.add(new ssd(j94Var8, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.If));
        eu1 eu1Var10 = this.e0;
        if (eu1Var10 != null) {
            j94Var9 = eu1Var10.getEmojiView();
        } else {
            j94Var9 = null;
        }
        arrayList.add(new ssd(j94Var9, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.zf));
        eu1 eu1Var11 = this.e0;
        if (eu1Var11 != null) {
            j94Var10 = eu1Var11.getEmojiView();
        } else {
            j94Var10 = null;
        }
        arrayList.add(new ssd(j94Var10, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.vf));
        eu1 eu1Var12 = this.e0;
        if (eu1Var12 != null) {
            j94Var11 = eu1Var12.getEmojiView();
        } else {
            j94Var11 = null;
        }
        arrayList.add(new ssd(j94Var11, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.Gf));
        eu1 eu1Var13 = this.e0;
        if (eu1Var13 != null) {
            j94Var12 = eu1Var13.getEmojiView();
        } else {
            j94Var12 = null;
        }
        arrayList.add(new ssd(j94Var12, 0, new Class[]{j94.class}, (String[]) null, (Drawable[]) null, k30Var, ord.Cf));
        eu1 eu1Var14 = this.e0;
        if (eu1Var14 != null) {
            z9e trendingStickersAlert = eu1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.N());
            }
            arrayList.add(new ssd((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.e0.getStickersArrowDrawable()}, (rsd) null, ord.Fl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.R3;
            } else {
                view2 = this.S3;
            }
            arrayList.add(new ssd(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.oj));
        }
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Jf));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Kf));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Lf));
        arrayList.add(new ssd(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.p7));
        arrayList.add(new ssd(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rsd) null, ord.o7));
        arrayList.add(new ssd(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rsd) null, ord.u7));
        arrayList.add(new ssd(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.s7));
        arrayList.add(new ssd(this.S2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.X5));
        NumberTextView numberTextView = this.Y2;
        int i9 = ord.Qe;
        arrayList.add(new ssd(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i9));
        ImageView imageView = this.l3;
        int i10 = ord.t8;
        arrayList.add(new ssd(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i10));
        arrayList.add(new ssd(this.m3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i10));
        arrayList.add(new ssd(this.r1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Tc));
        arrayList.add(new ssd(this.E0, 131072, new Class[]{hj2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (rsd) null, ord.rf));
        dd ddVar = this.W;
        int i11 = ord.Wc;
        arrayList.add(new ssd(ddVar, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i11));
        arrayList.add(new ssd(this.u2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i11));
        arrayList.add(new ssd(this.r1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i11));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.E6));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Gc));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.fg));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.gg));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ch));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Dh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Eh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Fh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Gh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ih));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Jh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Kh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Lh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Mh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Oh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Rh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Sh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Th));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ph));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qh));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Dc));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.lk));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.nk));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.mk));
        int i12 = ord.ok;
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i12));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i12));
        o22 o22Var = this.Oa;
        if (o22Var != null) {
            arrayList.add(new ssd(o22Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i9));
            arrayList.add(new ssd(o22Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Oe));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ssd) obj).n = this.Na;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Na.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint c = this.Na.c(str);
        if (c != null) {
            return c;
        }
        return ord.W0(str);
    }

    public final void h5(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        wg2 wg2Var = this.v8;
        if (wg2Var != null && (((str = this.F8) != null || this.G8) && this.k6)) {
            lre.l(this.e, str, this.x8, Boolean.valueOf(!wg2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.F8 = null;
            this.G8 = false;
            return;
        }
        if (this.F8 != null && z && (chatFull = this.y8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            sw2.v(null, 2131748552, x51.b0(this), 2131624098, 36);
            this.F8 = null;
        }
        this.w8 = !this.k6;
    }

    public final uu8 h6(View view, kl1 kl1Var) {
        go0 go0Var;
        cb5 cb5Var;
        wn0 k;
        w4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        fb5 fb5Var = this.O;
        if (fb5Var != null) {
            fb5 fb5Var2 = this.N;
            if (fb5Var2 == null) {
                fb5Var2 = fb5Var;
            }
            cb5 cb5Var2 = new cb5(fb5Var2, fb5Var);
            go0Var = new go0(cb5Var2, cb5Var2, cb5Var2);
            go0Var.k = true;
            go0Var.j = c7();
            ipe ipeVar = this.p1;
            rx1 rx1Var = this.Ma;
            if (rx1Var == null) {
                rx1Var = this;
            }
            ew1 ew1Var = rx1Var.q1;
            go0Var.h = ipeVar;
            go0Var.i = ew1Var;
            go0Var.g = this.J;
            cb5Var = cb5Var2;
        } else {
            go0Var = this.Q;
            cb5Var = null;
        }
        go0 go0Var2 = go0Var;
        if (go0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = r1g.k(this.Na);
        }
        return new uu8(getParentActivity(), view, kl1Var, simpleMenuOverlay, go0Var2, cb5Var, k, this.x, this.Na);
    }

    public final hna h7() {
        ?? obj = new Object();
        int i = this.k4;
        if (i == 9) {
            obj.b = this.cb;
        }
        if (i == 5) {
            String str = this.j4;
            int n7 = n7();
            obj.c = str;
            obj.a = n7;
        }
        return new hna(obj);
    }

    public final boolean h8() {
        if (yg2.V(this.e) && !u8() && this.k4 == 0 && getMessagesController().K3()) {
            return true;
        }
        return false;
    }

    public final void h9(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", b03.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void ha() {
        this.W4 = true;
        if (this.J6) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new e60(messagesStorage, c(), this.q6, new xp1(this, (byte) 1), (byte) 11));
            return;
        }
        at7 messagesStorage2 = getMessagesStorage();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(this.q6);
        tLMethod.limit = 1;
        if (this.B4) {
            tLMethod.top_msg_id = (int) this.w4;
            tLMethod.flags |= 1;
        }
        tLMethod.add_offset = this.I6 - 1;
        getConnectionsManager().sendRequest(tLMethod, new jn(this, messagesStorage2, (byte) 15));
    }

    public final void hb(Bundle bundle, vh7 vh7Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && yg2.V(chat) && !yg2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().O0(Long.valueOf(this.e.linked_monoforum_id)) != null && !yg2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                kq7 messagesController = getMessagesController();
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
        TLRPC.Message message = vh7Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = dm3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final boolean hc() {
        if (d8() && this.K5 == null && this.M5 == null) {
            if (this.k4 != 8 && d8() && this.e != null) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.e.id, 1L);
                if (this.k4 != 8) {
                    if (g != null) {
                        if (g.closed && !yg2.i(this.currentAccount, this.e, g)) {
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

    public final void hd() {
        float f;
        int i;
        float f2;
        u41 u41Var;
        qu1 qu1Var;
        eu1 eu1Var;
        if (this.ma && this.E0 != null) {
            if (this.Ya <= 0 || this.nb != 0.0f) {
                float B7 = B7(an.M(7.0f));
                if (this.Qb) {
                    f = an.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(B7, f);
                pu1 pu1Var = this.H1;
                if (pu1Var != null) {
                    i = an.M(pu1Var.I * 35.0f);
                } else {
                    i = 0;
                }
                float e7 = (e7() * an.M(43.0f)) + max + i;
                float f3 = this.Y9;
                this.Z9 = e7;
                this.Y9 = C7(i5e.a) + an.M(4.0f) + this.ba + e7;
                if (this.actionBar.getVisibility() == 0 || this.Ma != null) {
                    this.Y9 += this.actionBar.getMeasuredHeight();
                }
                this.aa = 0;
                this.Y9 = this.Y9 + this.jb + this.ca;
                if (this.nb != 0.0f && (eu1Var = this.e0) != null && eu1Var.getVisibility() == 0) {
                    float f4 = this.Y9;
                    f2 = this.nb * (this.e0.getMeasuredHeight() - an.M(44.0f));
                    this.Y9 = f4 - f2;
                } else {
                    f2 = 0.0f;
                }
                zn1 zn1Var = this.s3;
                if (zn1Var != null) {
                    zn1Var.setTranslationY(((this.E0.getTranslationY() + this.Y9) + this.ja) - an.M(30.0f));
                    float f5 = this.Y9;
                    float f6 = this.ja;
                    this.Y9 = f5 + f6;
                    this.aa = (int) (this.aa + f6);
                }
                vt1 vt1Var = this.q3;
                if (vt1Var != null) {
                    vt1Var.setTranslationY((((this.E0.getTranslationY() - f2) + this.Y9) + this.da) - an.M(4.0f));
                    ld();
                }
                md();
                pt1 pt1Var = this.E0;
                if (pt1Var != null && this.G0 != null && this.H0 != null) {
                    int paddingTop = pt1Var.getPaddingTop();
                    int paddingBottom = this.E0.getPaddingBottom();
                    G5();
                    if (this.E0.getPaddingTop() != paddingTop || this.E0.getPaddingBottom() != paddingBottom) {
                        Y7();
                    }
                    this.E0.setTopGlowOffset((int) ((this.Y9 - this.aa) - an.M(4.0f)));
                    if (this.ga != 0) {
                        if (SystemClock.elapsedRealtime() > this.ha) {
                            this.ga = 0;
                        } else if (this.Y9 > f3) {
                            int childCount = this.E0.getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = this.E0.getChildAt(i2);
                                if (childAt instanceof wf2) {
                                    wf2 wf2Var = (wf2) childAt;
                                    if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().i1() == this.ga) {
                                        float f7 = this.Y9;
                                        float min = Math.min(f7 - f3, (f7 - childAt.getY()) - wf2Var.getVoiceHeaderTop());
                                        if (min > 0.0f) {
                                            this.E0.scrollBy(0, -((int) Math.ceil(min)));
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                    if (f3 != this.Y9 && this.Nb == 0) {
                        int childCount2 = this.E0.getChildCount();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= childCount2) {
                                break;
                            }
                            View childAt2 = this.E0.getChildAt(i3);
                            this.E0.getClass();
                            if (RecyclerView.U(childAt2) == this.H0.b() - 1) {
                                float f8 = this.Y9;
                                if (childAt2.getTop() > f8) {
                                    this.E0.scrollBy(0, (int) (childAt2.getTop() - f8));
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (!u8() && !this.W4 && this.Nb == 0 && this.i8 != null && this.E0 != null && ((qu1Var = this.i2) == null || qu1Var.getVisibility() != 0)) {
                        this.E0.scrollBy(0, (int) (f3 - this.Y9));
                    }
                }
                this.ma = false;
                q51 q51Var = q51.x;
                if (q51Var != null && (u41Var = q51Var.e) != null) {
                    u41Var.updatePosition();
                }
                G5();
            }
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        vh7 vh7Var = this.q4;
        if (vh7Var != null && vh7Var.Q1() == 0 && yg2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public final void i5() {
        TLRPC.ChatFull P0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        if (this.R1 == null && yg2.n0(this.e) && (P0 = getMessagesController().P0(this.e.id)) != null && this.e0 != null && getParentActivity() != null && (stickerSet = P0.emojiset) != null) {
            iu1 iu1Var = this.h1;
            if (iu1Var == null || iu1Var.getVisibility() != 0) {
                ps5 ps5Var = ps5.n;
                if (ps5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (b0 = getMediaDataController().b0(stickerSet)) != null && !b0.documents.isEmpty()) {
                        j = b0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        ps5Var.b();
                        ns5 ns5Var = new ns5(getParentActivity(), 3);
                        this.R1 = ns5Var;
                        ns5Var.j(true);
                        this.R1.r(true);
                        ns5 ns5Var2 = this.R1;
                        ns5Var2.O = Layout.Alignment.ALIGN_CENTER;
                        ns5Var2.s(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new ao(j, this.R1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new ice(an.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.R1.v(an.L2(qo6.M0(2131749084, null), spannableStringBuilder, "%s"));
                        ns5 ns5Var3 = this.R1;
                        ns5Var3.h = ns5.a(ns5Var3.getText(), this.R1.getTextPaint());
                        ns5 ns5Var4 = this.R1;
                        ns5Var4.d = -1L;
                        ns5Var4.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
                        this.R1.l(this.P, null);
                        an.i3(new vr1(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void i6() {
        if (this.h == null && this.Q2 == null && getParentActivity() != null) {
            cv1 cv1Var = new cv1(this, getParentActivity());
            this.Q2 = cv1Var;
            cv1Var.setTag(1);
            this.f1.addView(this.Q2, tzg.o(-1, 48));
            this.f1.i(1, this.Q2);
            this.f1.h(this.Q2);
            this.Q2.setOnClickListener(new ho1(this, (byte) 11));
            this.Q2.setEnabled(!isInPreviewMode());
            this.Q2.setBackground(ord.L0(false));
            cv8 cv8Var = new cv8(getParentActivity(), this.Na);
            this.S2 = cv8Var;
            this.Q2.addView(cv8Var, tzg.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.Q2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.Y2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.Y2.setTextColor(getThemedColor(ord.Qe));
            this.Y2.setTypeface(an.o());
            this.Q2.addView(this.Y2, tzg.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                qx1 qx1Var = new qx1(this, getParentActivity());
                qx1[] qx1VarArr = this.V2;
                qx1VarArr[i] = qx1Var;
                qx1Var.setTextSize(14);
                qsd.W(qx1VarArr[i], ord.Qe, getResourceProvider());
                qx1VarArr[i].setTypeface(an.o());
                this.Q2.addView(qx1VarArr[i], tzg.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                dv1 dv1Var = new dv1((byte) 0, getParentActivity(), this);
                i5b[] i5bVarArr = this.W2;
                i5bVarArr[i] = dv1Var;
                dv1Var.setTextSize(14);
                qsd.W(i5bVarArr[i], ord.Re, getResourceProvider());
                this.Q2.addView(i5bVarArr[i], tzg.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                fx1 fx1Var = new fx1(this, getParentActivity());
                fx1[] fx1VarArr = this.X2;
                fx1VarArr[i] = fx1Var;
                this.Q2.addView(fx1Var, tzg.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                ev1 ev1Var = new ev1(getParentActivity());
                vg0[] vg0VarArr = this.U2;
                vg0VarArr[i] = ev1Var;
                ev1Var.setBlurAllowed(true);
                vg0VarArr[i].setRoundRadius(an.M(2.0f));
                this.Q2.addView(vg0VarArr[i], tzg.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    qx1VarArr[i].setVisibility(4);
                    fx1VarArr[i].setVisibility(4);
                    i5bVarArr[i].setVisibility(4);
                    vg0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.e3 = imageView;
            imageView.setImageResource(2131232312);
            ImageView imageView2 = this.e3;
            int i2 = ord.Oe;
            krd resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.e3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.e3.setContentDescription(qo6.M0(2131754718, null));
            this.e3.setVisibility(4);
            this.e3.setAlpha(0.0f);
            this.e3.setScaleX(0.4f);
            this.e3.setScaleY(0.4f);
            ImageView imageView4 = this.e3;
            int i3 = ord.r7;
            qsd.R(imageView4, ord.d0(getThemedColor(i3) & 436207615, 1, -1), null, qsd.g(i3, 25), getResourceProvider());
            this.Q2.addView(this.e3, tzg.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.e3.setOnClickListener(new ho1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.c3 = imageView5;
            imageView5.setImageResource(2131231997);
            qsd.s(this.c3, i2, getResourceProvider(), mode);
            this.c3.setScaleType(scaleType);
            this.c3.setVisibility(8);
            this.c3.setContentDescription(qo6.M0(2131751964, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Na);
            this.d3 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.d3.setSize(an.M(16.0f));
            this.d3.setStrokeWidth(2.0f);
            this.d3.setProgressColor(getThemedColor(ord.Pe));
            this.Q2.addView(this.d3, tzg.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            qsd.R(this.c3, ord.d0(getThemedColor(i3) & 436207615, 1, an.M(14.0f)), null, qsd.g(i3, 25), getResourceProvider());
            this.Q2.addView(this.c3, tzg.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.c3.setOnClickListener(new ho1(this, (byte) 13));
            yd(false);
        }
    }

    public final boolean i8() {
        if (this.e != null) {
            return getMessagesController().q2(this.e);
        }
        kq7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.z8;
        messagesController.getClass();
        return kq7.U2(userFull);
    }

    public final void i9(TLRPC.ReactionCount reactionCount) {
        T5(true);
        mea.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Na);
    }

    public final void ia(boolean z) {
        TLRPC.Chat chat;
        if (this.Qa == null && (chat = this.e) != null && yg2.k(chat) && this.e0 != null && !yg2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers P1 = getMessagesController().P1(this.q6, false);
            this.Qa = P1;
            if (P1 != null) {
                this.e0.P2(false, z);
            }
        }
    }

    public final boolean ib(View view, RectF rectF) {
        if (rectF != null && this.E0 != null && view != null) {
            RectF rectF2 = this.Pc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void ic(View view) {
        String str;
        go0 go0Var;
        cb5 cb5Var;
        wn0 k;
        if (getParentActivity() != null && this.e0 != null) {
            fd fdVar = this.xc;
            if (fdVar == null || !fdVar.c.g(fdVar)) {
                jq2 jq2Var = this.yc;
                if (jq2Var == null) {
                    w4b simpleMenuOverlay = getSimpleMenuOverlay();
                    if (simpleMenuOverlay != null) {
                        fb5 fb5Var = this.O;
                        if (fb5Var != null) {
                            fb5 fb5Var2 = this.N;
                            if (fb5Var2 == null) {
                                fb5Var2 = fb5Var;
                            }
                            cb5 cb5Var2 = new cb5(fb5Var2, fb5Var);
                            go0Var = new go0(cb5Var2, cb5Var2, cb5Var2);
                            go0Var.k = true;
                            go0Var.j = c7();
                            ipe ipeVar = this.p1;
                            rx1 rx1Var = this.Ma;
                            if (rx1Var == null) {
                                rx1Var = this;
                            }
                            ew1 ew1Var = rx1Var.q1;
                            go0Var.h = ipeVar;
                            go0Var.i = ew1Var;
                            go0Var.g = this.J;
                            cb5Var = cb5Var2;
                        } else {
                            go0Var = this.Q;
                            cb5Var = null;
                        }
                        go0 go0Var2 = go0Var;
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                            k = this.actionBar.getMenuGlassColorProvider();
                        } else {
                            k = r1g.k(this.Na);
                        }
                        jq2 jq2Var2 = new jq2(simpleMenuOverlay, go0Var2, cb5Var, k, this.x, (byte) 1);
                        this.yc = jq2Var2;
                        jq2Var = jq2Var2;
                    } else {
                        return;
                    }
                }
                fd fdVar2 = this.xc;
                if (fdVar2 == null || fdVar2.b != view) {
                    fdVar2 = new fd(this.currentAccount, view, jq2Var, this.Na);
                    this.xc = fdVar2;
                }
                View view2 = fdVar2.b;
                w4b w4bVar = fdVar2.c;
                if (!w4bVar.g(fdVar2) && view2.isAttachedToWindow() && view2.getWidth() != 0) {
                    ArrayList arrayList = fdVar2.Q;
                    bd bdVar = fdVar2.H;
                    qc qcVar = fdVar2.y;
                    TL_agent.settings settingsVar = qcVar.d;
                    if (settingsVar != null && !TextUtils.isEmpty(settingsVar.active_provider)) {
                        fdVar2.P = null;
                        if (!TextUtils.equals(fdVar2.I, settingsVar.active_provider)) {
                            fdVar2.I = settingsVar.active_provider;
                            arrayList.clear();
                            fdVar2.K = "";
                            bdVar.a.setText("");
                            fdVar2.o(true);
                        } else if (!TextUtils.isEmpty(fdVar2.K)) {
                            fdVar2.K = "";
                            bdVar.a.setText("");
                            fdVar2.o(true);
                        } else if (fdVar2.J.isEmpty() && !fdVar2.N) {
                            fdVar2.o(true);
                        }
                        ArrayList arrayList2 = fdVar2.T;
                        arrayList2.clear();
                        TL_agent.settings settingsVar2 = qcVar.d;
                        ArrayList e = qcVar.e(fdVar2.I);
                        if (settingsVar2 != null && !TextUtils.isEmpty(settingsVar2.model)) {
                            bic e2 = fd.e(settingsVar2.model, arrayList);
                            ?? r10 = e2;
                            if (e2 == null) {
                                r10 = fd.e(settingsVar2.model, e);
                            }
                            if (r10 == 0) {
                                r10 = new TLObject();
                                r10.id = settingsVar2.model;
                                if (TextUtils.isEmpty(settingsVar2.model_name)) {
                                    str = settingsVar2.model;
                                } else {
                                    str = settingsVar2.model_name;
                                }
                                r10.name = str;
                                r10.effort_supported = settingsVar2.effort_supported;
                            }
                            arrayList2.add(r10);
                        }
                        int size = e.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = e.get(i);
                            i++;
                            bic bicVar = (bic) obj;
                            if (arrayList2.size() >= 4) {
                                break;
                            } else if (fd.e(bicVar.id, arrayList2) == null) {
                                arrayList2.add(bicVar);
                            }
                        }
                        bdVar.c();
                        bdVar.d(false);
                        bdVar.b.B0(0);
                        w4bVar.setOnClosed(null);
                        w4bVar.h(fdVar2, null, fdVar2.f);
                    }
                }
            }
        }
    }

    public final void id(wf2 wf2Var, int i) {
        vh7 vh7Var;
        boolean z;
        boolean z2;
        int i2;
        ArrayList G = this.H0.G();
        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
        nh7 currentPosition = wf2Var.getCurrentPosition();
        boolean z3 = false;
        if (i >= 0 && currentMessagesGroup != null && currentPosition != null && !currentMessagesGroup.n && !currentMessagesGroup.i && (currentPosition.l & 4) != 0) {
            i += Math.max(0, currentMessagesGroup.e.indexOf(currentPosition));
        }
        if (i >= 0 && (i2 = i + 1) < G.size()) {
            vh7Var = (vh7) G.get(i2);
        } else {
            vh7Var = null;
        }
        if (vh7Var != null && !vh7Var.l0 && vh7Var.a4()) {
            z = true;
        } else {
            z = false;
        }
        wf2Var.setCompactAfterOwn(z);
        if (vh7Var != null && !vh7Var.l0 && !(vh7Var.k instanceof TLRPC.TL_messageService)) {
            z2 = false;
        } else {
            z2 = true;
        }
        wf2Var.setCompactAfterService(z2);
        if (vh7Var != null && vh7Var.D == 6) {
            z3 = true;
        }
        wf2Var.setCompactAfterUnread(z3);
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int v0;
        if (m8()) {
            krd resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                v0 = resourceProvider.f(ord.q8);
            } else {
                v0 = ord.v0(null, ord.q8, true);
            }
            if (gr2.h(v0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = ord.I.o();
        } else {
            z = this.Nc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        n4e n4eVar;
        av1 av1Var;
        yi9 yi9Var;
        if ((this.k4 == 5 && (this.R6.isEmpty() || this.w4 == 0)) || (((n4eVar = this.r0) != null && (n4eVar.y > 0.0f || n4eVar.f0)) || this.H9 || this.Pd.f || !this.T9 || (((av1Var = this.ob) != null && av1Var.s) || ((yi9Var = this.Ga) != null && yi9Var.a())))) {
            return false;
        }
        return true;
    }

    public TLRPC.User j() {
        return this.f;
    }

    public final void j5() {
        ArrayList arrayList;
        int i;
        if (this.zb) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.R6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long h1 = ((vh7) arrayList.get(i3)).h1();
                if (j != h1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((vh7) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new wa((byte) 22));
                        arrayList.addAll(i2, arrayList2);
                    }
                    i2 = i3;
                    j = h1;
                }
                i3++;
            }
            if (i2 >= 0 && j != 0 && arrayList.size() - i2 > 1) {
                int size = arrayList.size() - i2;
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList3.add((vh7) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void j6() {
        int i;
        int i2;
        if (this.k3 == null && getParentActivity() != null) {
            hu1 hu1Var = new hu1(this, getParentActivity(), (byte) 1);
            this.k3 = hu1Var;
            hu1Var.setClickable(false);
            this.k3.setWillNotDraw(false);
            this.Sd.s(4, false, false);
            this.k3.setClipToPadding(false);
            ip ipVar = new ip(getParentActivity(), true, true, true);
            this.n3 = ipVar;
            d93 d93Var = d93.h;
            ipVar.b(0.25f, 280L, d93Var);
            this.n3.setTextSize(an.M(15.0f));
            this.n3.setTypeface(an.o());
            qsd.U(this.n3, ord.kf, getResourceProvider());
            this.n3.setGravity(3);
            this.k3.addView(this.n3, tzg.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.a0.addView(this.k3, tzg.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            ip ipVar2 = new ip(getParentActivity(), true, false, true);
            this.o3 = ipVar2;
            ipVar2.b(0.0f, 420L, d93Var);
            this.o3.setScaleProperty(0.7f);
            this.o3.setTextSize(an.M(15.0f));
            this.o3.setGravity(5);
            this.o3.setTypeface(an.o());
            qsd.U(this.o3, ord.i6, getResourceProvider());
            ip ipVar3 = this.o3;
            if (this.Pd.f) {
                i = 2131745380;
            } else {
                i = 2131745379;
            }
            ipVar3.setText(qo6.M0(i, null));
            ip ipVar4 = this.o3;
            ipVar4.n = false;
            ipVar4.setPadding(an.M(15.33f), 0, an.M(15.33f), 0);
            this.o3.setOnClickListener(new ho1(this, (byte) 2));
            this.o3.setAlpha(0.5f);
            this.o3.setClickable(false);
            this.k3.addView(this.o3, tzg.e(-2, -1, 117));
            ip ipVar5 = new ip(getParentActivity(), true, true, true);
            this.p3 = ipVar5;
            ipVar5.setGravity(17);
            this.p3.setTypeface(an.o());
            qsd.U(this.p3, ord.mf, getResourceProvider());
            this.p3.setTextSize(an.M(15.0f));
            ip ipVar6 = this.p3;
            int i3 = ord.X5;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = ord.c6;
            qsd.R(ipVar6, ord.e0(themedColor, ord.s(themedColor2, getThemedColor(i4))), qsd.M(i3), qsd.p(i3, i4), getResourceProvider());
            ip ipVar7 = this.p3;
            if (this.H0.R) {
                i2 = 2131745445;
            } else {
                i2 = 2131745428;
            }
            ipVar7.setText(qo6.M0(i2, null));
            this.p3.setOnClickListener(new ho1(this, (byte) 3));
            this.p3.setVisibility(8);
            this.p3.setAlpha(0.0f);
            this.k3.addView(this.p3, tzg.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!yg2.T(chat) || this.e.megagroup) && this.k4 != 7 && !yg2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.m3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.m3.setImageResource(2131232432);
                qsd.s(this.m3, ord.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.m3;
                int i5 = ord.t8;
                qsd.R(imageView2, ord.d0(getThemedColor(i5), 1, -1), null, qsd.M(i5), getResourceProvider());
                this.k3.addView(this.m3, tzg.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.m3.setOnClickListener(new ho1(this, (byte) 4));
                this.m3.setContentDescription(qo6.M0(2131754775, null));
            }
            if (this.k4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.l3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.l3.setImageResource(2131232091);
                qsd.s(this.l3, ord.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.l3;
                int i6 = ord.t8;
                qsd.R(imageView4, ord.d0(getThemedColor(i6), 1, -1), null, qsd.M(i6), getResourceProvider());
                this.k3.addView(this.l3, tzg.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.l3.setOnClickListener(new ho1(this, (byte) 5));
                this.l3.setContentDescription(qo6.M0(2131748707, null));
            }
        }
    }

    public final int j7(defpackage.vh7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.j7(vh7):int");
    }

    public final boolean j8(vh7 vh7Var, vh7 vh7Var2) {
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (pxa.B0 && vh7Var2 != null && vh7Var2.k != null && !vh7Var2.a4() && !o8() && vh7Var2.x2()) {
            if ((vh7Var == null || vh7Var2.g1() == 0 || vh7Var2.g1() != vh7Var.g1()) && (messageReplyHeader = vh7Var2.k.reply_to) != null) {
                if (messageReplyHeader.story_id == 0 && messageReplyHeader.reply_from == null) {
                    if ((messageReplyHeader.flags & 64) == 0 || messageReplyHeader.quote_text == null) {
                        if (messageReplyHeader.reply_to_msg_id != 0 || messageReplyHeader.reply_to_random_id != 0) {
                            if (vh7Var2.C == null || vh7Var2.L2()) {
                                if (!messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) {
                                    boolean c0 = yg2.c0(this.e);
                                    boolean p0 = yg2.p0(this.e);
                                    if ((this.w4 != 0 || (c0 && this.B4)) && !p0 && !vh7.m4(vh7Var2.k) && this.k4 != 3 && vh7Var2.T1(c0) == 0) {
                                        if (c0 && this.B4 && c() == 1) {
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
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j9(wf2 wf2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        y66 L = y66.L(this, wf2Var);
        ica icaVar = new ica(getParentActivity(), this.Na);
        L.p = new zo1(icaVar, (byte) 0);
        if (z && getMessagesController().r4.D0.f) {
            L.b(2131231284, qo6.M0(2131742439, null), new do1(this, str, (byte) 4), false);
        }
        L.b(2131232118, qo6.M0(2131742595, null), new hp1(this, icaVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232369, qo6.M0(2131742309, null), new do1(this, str, (byte) 5), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new xk1(this, userArr, (byte) 9));
            } else {
                L.p(13, -1, qo6.M0(2131742642, null));
            }
        }
        icaVar.e(L);
        icaVar.f(wf2Var, characterStyle, null, false);
        showDialog(icaVar);
    }

    public final void ja(vh7 vh7Var, boolean z, boolean z2) {
        if (vh7Var != null && vh7Var.C4()) {
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = vh7Var.R0;
            tLMethod.media = z;
            tLMethod.fullscreen = z2;
            getConnectionsManager().sendRequest(tLMethod, null);
        }
    }

    public final void jb() {
        st1 st1Var;
        if (this.Nb != 0 && !this.Lb && (st1Var = this.G0) != null) {
            st1Var.G = true;
        }
        if (this.Qb) {
            this.Qb = false;
            W7();
        }
        this.Nb = 0;
        this.Ob = Integer.MIN_VALUE;
    }

    public final void jc() {
        if (getParentActivity() == null) {
            return;
        }
        x51.b0(this).t(qo6.M0(2131743282, null), this.Na).j();
    }

    public final void jd() {
        FrameLayout frameLayout;
        eu1 eu1Var;
        mz1 mz1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.a0) != null) {
            int width = frameLayout.getWidth();
            int height = this.a0.getHeight();
            Rect rect = this.Td;
            if (width > 0 && height > 0 && (eu1Var = this.e0) != null && eu1Var.getVisibility() == 0 && this.e0.getAlpha() > 0.0f && (mz1Var = this.e0.s2) != null && mz1Var.getVisibility() == 0) {
                View audioVideoButtonContainer = this.e0.getAudioVideoButtonContainer();
                View sendButtonInternal = this.e0.getSendButtonInternal();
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
                    FrameLayout frameLayout2 = this.e0.s2;
                    int i = 0;
                    while (frameLayout2 != null && frameLayout2 != this.a0) {
                        i += Math.round(frameLayout2.getTranslationY()) + frameLayout2.getTop();
                        ViewParent parent = frameLayout2.getParent();
                        if (parent instanceof View) {
                            frameLayout2 = (View) parent;
                        } else {
                            frameLayout2 = null;
                        }
                    }
                    if (frameLayout2 == this.a0) {
                        int M = an.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof z12)) {
                            M = Math.max(M, ((z12) sendButtonInternal).l());
                        }
                        int d = w50.d(4.0f, (width - (width - this.e0.getRight())) - M, 0);
                        int d2 = w50.d(4.0f, i, 0);
                        int min = Math.min(height, an.M(4.0f) + this.e0.s2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Vd || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.a0.setSystemGestureExclusionRects(this.Ud);
                                this.Vd = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Vd) {
                rect.setEmpty();
                this.a0.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Vd = false;
            }
        }
    }

    public final void k5(boolean z) {
        oq7 oq7Var;
        if (this.h4 == 2 && (oq7Var = this.f4) != null) {
            String str = this.N3;
            c57 c57Var = oq7Var.I;
            if (!TextUtils.equals(oq7Var.y, str)) {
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
                an.r(c57Var);
                apb apbVar = oq7Var.H;
                if (apbVar != null && apbVar.I != 0) {
                    ConnectionsManager.getInstance(apbVar.c).cancelRequest(apbVar.I, true);
                    apbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    oq7Var.y = str;
                    oq7Var.H = new apb(oq7Var.r, str2, trim);
                    if (z) {
                        c57Var.run();
                    } else {
                        an.i3(c57Var, 1000L);
                    }
                }
                apb apbVar2 = oq7Var.H;
                if (apbVar2 != null && apbVar2.J > 0) {
                    oq7Var.f();
                }
            }
        }
    }

    public final void k6() {
        if (this.w2 == null && this.M1 == null) {
            it4 it4Var = new it4(getParentActivity(), this.Na);
            this.v2 = it4Var;
            it4Var.setViewType(7);
            hmb hmbVar = new hmb(getParentActivity(), this.v2, 1, null);
            this.w2 = hmbVar;
            hmbVar.setClickable(true);
            this.w2.d.setText(qo6.M0(2131747736, null));
            this.w2.setVisibility(8);
            this.w2.addView(this.v2, 0);
            this.w2.e(true, false);
            this.d4.addView(this.w2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            yq5 yq5Var = new yq5(this.currentAccount, this.resourceProvider, parentActivity);
            this.M1 = yq5Var;
            yq5Var.setOnHashtagClickListener(new co1(this, (byte) 1));
            this.M1.setOnScrollListener(new x(this, (byte) 16));
            this.M1.setVisibility(8);
            this.d4.addView(this.M1, -1, -1);
            K5();
            I5();
        }
    }

    public final int k7() {
        yw5 yw5Var = this.parentLayout;
        int i = 0;
        if (yw5Var == null || yw5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof rx1) && ((rx1) eVar).q6 == this.q6) {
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

    public final boolean k8(int i, ArrayList arrayList) {
        int i2;
        int i3;
        if (i >= 0 && (i2 = i + 1) < arrayList.size()) {
            vh7 vh7Var = (vh7) arrayList.get(i);
            vh7 vh7Var2 = (vh7) arrayList.get(i2);
            if (!vh7Var.a3() || (vh7Var.g1() != 0 && vh7Var.g1() == vh7Var2.g1())) {
                long v7 = v7((vh7) arrayList.get(i));
                if (Math.abs(v7 - v7((vh7) arrayList.get(i2))) < 2) {
                    int i4 = 0;
                    while (i4 < 60 && (i3 = i2 + 1) < arrayList.size()) {
                        vh7 vh7Var3 = (vh7) arrayList.get(i3);
                        vh7 vh7Var4 = (vh7) arrayList.get(i2);
                        if (vh7Var3 == null || vh7Var4 == null || vh7Var3.l0 || vh7Var4.l0 || (vh7Var3.k instanceof TLRPC.TL_messageService) || (vh7Var4.k instanceof TLRPC.TL_messageService) || vh7Var3.a4() != vh7Var4.a4() || vh7Var3.Y1() != vh7Var4.Y1() || j8(vh7Var3, vh7Var4) || Math.abs(v7(vh7Var4) - v7(vh7Var3)) >= 2) {
                            break;
                        }
                        i4++;
                        i2 = i3;
                    }
                    long v72 = v7((vh7) arrayList.get(i2));
                    for (int i5 = i2 - 1; i5 > i; i5--) {
                        long v73 = v7((vh7) arrayList.get(i5));
                        if (v73 - v72 >= 5) {
                            v72 = v73;
                        }
                    }
                    if (v7 - v72 < 5) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void k9(Object[] objArr, bob bobVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                x51 x51Var = new x51(bobVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744297;
                } else {
                    i = 2131744298;
                }
                q51 q = x51Var.q(document, qo6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final ws1 ka(wf2 wf2Var, CharacterStyle characterStyle) {
        f31 f31Var = this.Kc;
        if (f31Var != null) {
            f31Var.a(true);
            this.Kc = null;
        }
        if (characterStyle != null && wf2Var != null && wf2Var.getMessageObject() != null) {
            ws1 ws1Var = new ws1(this, wf2Var.getMessageObject().i1(), characterStyle, wf2Var, (byte) 0);
            this.Kc = ws1Var;
            return ws1Var;
        }
        this.Kc = null;
        return null;
    }

    public final void kb() {
        int i;
        this.a5.clear();
        this.c5.clear();
        this.e5 = 0;
        this.i5 = 0;
        this.j5 = 0;
        zd(0, true);
        q57 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.y8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.U0(0, i, a);
        this.k5 = true;
        Ad();
    }

    public final void kc(wf2 wf2Var) {
        if (getParentActivity() != null && wf2Var != null && wf2Var.U9 != null && wf2Var.getPrimaryMessageObject() != null && wf2Var.getPrimaryMessageObject().k != null && wf2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().d4.getBoolean("bizbothint", false)) {
            getMessagesController().d4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Yb) {
                this.Yb = true;
                if (this.S1 != null) {
                    return;
                }
                ns5 ns5Var = new ns5(getParentActivity(), 3);
                ns5Var.r(true);
                ns5Var.O = Layout.Alignment.ALIGN_NORMAL;
                ns5Var.d = -1L;
                ns5Var.a0 = true;
                ns5Var.e = true;
                ns5Var.j(true);
                ns5Var.s(8.0f);
                this.S1 = ns5Var;
                ns5Var.v(an.X2(qo6.M0(2131748237, null)));
                this.S1.l(this.P, null);
                ns5 ns5Var2 = this.S1;
                ns5Var2.h = ns5.a(ns5Var2.getText(), this.S1.getTextPaint());
                this.q1.addView(this.S1, tzg.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.q1.post(new xk1(this, wf2Var, (byte) 6));
            }
        }
    }

    public final void kd(boolean z) {
        fv6 fv6Var;
        ArrayList arrayList;
        boolean z2;
        zv1 zv1Var;
        zv1 zv1Var2;
        qh7 qh7Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        vh7 vh7Var;
        ArrayList arrayList2 = new ArrayList(q57.e0(this.currentAccount).c1);
        if (this.ac == null) {
            this.ac = new fv6();
        }
        fv6 fv6Var2 = this.Zb;
        if (fv6Var2 == null) {
            this.Zb = new fv6();
        } else {
            fv6Var2.b();
        }
        this.H0.T.clear();
        this.ac.b();
        fv6 fv6Var3 = null;
        fv6 fv6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            fv6Var = this.U6;
            arrayList = this.R6;
            z2 = true;
            if (i >= size) {
                break;
            }
            vh7 vh7Var2 = (vh7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    vh7Var = (vh7) arrayList.get(i2);
                    if (vh7.E0(vh7Var.k) == vh7.E0(vh7Var2.k) && vh7Var.i1() == vh7Var2.i1()) {
                        break;
                    }
                    i2++;
                } else {
                    vh7Var = null;
                    break;
                }
            }
            if (vh7Var2.m1 == 0) {
                if (vh7Var == null) {
                    vh7Var2.L(true);
                } else {
                    vh7Var2.z0 = vh7Var.z0;
                    vh7Var2.y0 = vh7Var.y0;
                }
            }
            if (vh7Var != null) {
                vh7Var2.o2 = vh7Var.o2;
                if (this.H0.R && vh7Var2.m1 != 0) {
                    vh7Var.O(vh7Var2);
                } else {
                    vh7Var2.O(vh7Var);
                }
            } else if (vh7Var2.m1 == 0) {
                int i3 = ae;
                ae = i3 + 1;
                vh7Var2.m1 = i3;
            }
            vh7Var2.c3 = null;
            TLRPC.Message message2 = vh7Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            vh7Var2.a4();
            if (vh7Var2.J2()) {
                qh7 qh7Var2 = (qh7) fv6Var.f(vh7Var2.h1());
                if (qh7Var2 == null) {
                    qh7Var2 = new qh7();
                    qh7Var2.n = this.zb;
                    long g1 = vh7Var2.g1();
                    qh7Var2.a = g1;
                    fv6Var.k(g1, qh7Var2);
                } else if (fv6Var3 == null || fv6Var3.h(vh7Var2.g1()) < 0) {
                    if (fv6Var4 == null) {
                        fv6Var4 = new fv6();
                    }
                    fv6Var4.k(vh7Var2.g1(), qh7Var2);
                }
                ArrayList arrayList3 = qh7Var2.d;
                if (fv6Var3 == null) {
                    fv6Var3 = new fv6();
                }
                fv6Var3.k(qh7Var2.a, qh7Var2);
                if (qh7Var2.e(vh7Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((vh7) arrayList3.get(i4)).i1() != vh7Var2.i1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(vh7Var2);
                            break;
                        }
                    }
                }
            } else if (vh7Var2.h1() != 0) {
                vh7Var2.k.grouped_id = 0L;
                vh7Var2.e = 0L;
            }
            this.H0.T.add(vh7Var2);
            this.ac.k(vh7Var2.i1(), vh7Var2);
            i++;
        }
        if (fv6Var3 != null) {
            for (int i5 = 0; i5 < fv6Var3.m(); i5++) {
                qh7 qh7Var3 = (qh7) fv6Var3.n(i5);
                Collections.sort(qh7Var3.d, new wa((byte) 20));
                qh7Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.J3 != null && TextUtils.isEmpty(this.M3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                vh7 vh7Var3 = (vh7) arrayList.get(i6);
                if (vh7Var3 != null && (message = vh7Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= vh7Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.J3.f(vh7Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(vh7Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            vh7 vh7Var4 = (vh7) arrayList4.get(i8);
            if (!this.ac.d(vh7Var4.i1())) {
                vh7Var4.c3 = null;
                TLRPC.Message message3 = vh7Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.H0.T.add(vh7Var4);
                this.ac.k(vh7Var4.i1(), vh7Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.H0.T.size();
            zv1Var = this.H0;
            if (i9 >= size2) {
                break;
            }
            vh7 vh7Var5 = (vh7) zv1Var.T.get(i9);
            if (vh7Var5.J2() && (qh7Var = (qh7) fv6Var.f(vh7Var5.g1())) != null) {
                ArrayList arrayList5 = qh7Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    vh7 vh7Var6 = (vh7) arrayList5.get(size3);
                    if (vh7Var6 != vh7Var5 && !this.ac.d(vh7Var6.i1())) {
                        this.H0.T.add(i9, vh7Var6);
                        this.ac.k(vh7Var6.i1(), vh7Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(zv1Var.T, new wa((byte) 21));
        vh7 vh7Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.H0.T.size();
            zv1Var2 = this.H0;
            if (i10 >= size4) {
                break;
            }
            vh7 vh7Var8 = (vh7) zv1Var2.T.get(i10);
            if (this.zb && vh7Var8 != null && i10 == 0) {
                gb(i10, vh7Var8);
                i10++;
            }
            if (!this.zb && vh7Var7 != null && vh7Var8.X != vh7Var7.X) {
                gb(i10, vh7Var7);
                i10++;
            }
            fv6 fv6Var5 = this.Zb;
            int i11 = vh7Var8.X;
            ArrayList arrayList6 = (ArrayList) fv6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = qz6.r(this.Zb, i11);
            }
            arrayList6.add(vh7Var8);
            if (this.zb && vh7Var7 != null && i11 != vh7Var7.X) {
                gb(i10, vh7Var8);
                i10++;
            }
            if (!this.zb && i10 >= this.H0.T.size() - 1) {
                gb(this.H0.T.size(), vh7Var8);
                i10++;
            }
            i10++;
            vh7Var7 = vh7Var8;
        }
        zv1Var2.S = q57.e0(this.currentAccount).a2();
        if (z) {
            this.H0.O();
            this.H0.J(true);
            if (this.H0.R ? getMediaDataController().P0 == 0 || !this.H0.T.isEmpty() : !this.d7 || !arrayList.isEmpty() || this.H0.x >= 0) {
                z2 = false;
            }
            Hc(z2);
            if (this.E0 != null) {
                b6(false);
                if (this.H0.R ? getMediaDataController().P0 != 0 || !this.H0.T.isEmpty() : this.d7 || !arrayList.isEmpty() || this.H0.x >= 0) {
                    this.j1.setVisibility(8);
                    this.E0.setEmptyView(null);
                    return;
                }
                this.E0.setEmptyView(this.j1);
                pt1 pt1Var = this.E0;
                pt1Var.R0(pt1Var.E1());
            }
        }
    }

    @Override
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        Eb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void l5() {
        this.Y.d();
        xd();
        ed();
        F5();
        C5();
        H5();
        G5();
        K5();
        X7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Xb != z) {
            this.Xb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView l6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        an.r(this.X8);
        if (this.Q8 == null) {
            hu1 hu1Var = new hu1(this, getParentActivity(), (byte) 2);
            this.Q8 = hu1Var;
            hu1Var.setOutlineProvider(new yn0(this, (byte) 3));
            this.Q8.setClipToOutline(true);
            this.Q8.setWillNotDraw(false);
            gz gzVar = new gz(getParentActivity());
            this.S8 = gzVar;
            gzVar.setBackgroundColor(0);
            if (z) {
                this.Q8.addView(this.S8, tzg.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.U8 = textureView;
            textureView.setOpaque(false);
            this.S8.addView(this.U8, tzg.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.Q8.getParent();
        if (viewGroup != null && viewGroup != this.q1) {
            viewGroup.removeView(this.Q8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            ew1 ew1Var = this.q1;
            ew1Var.addView(this.Q8, ew1Var.getIndexAboveBackground(), new FrameLayout.LayoutParams(an.g3(p8(), pxa.B0), an.g3(p8(), pxa.B0)));
        }
        this.Q8.setTag(null);
        this.S8.setDrawingReady(false);
        return this.U8;
    }

    public final int l7() {
        return Math.max(this.i5, this.j5);
    }

    public final boolean l8() {
        int i = this.k4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void l9(int i) {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var == null) {
            return;
        }
        e backgroundFragment = yw5Var.getBackgroundFragment();
        if (backgroundFragment instanceof rx1) {
            rx1 rx1Var = (rx1) backgroundFragment;
            if (rx1Var.a() == this.q6) {
                finishFragment();
                rx1Var.l(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(qa(i, this.q6));
    }

    public final void la(vh7 vh7Var) {
        if (vh7Var != null && vh7Var.C4() && !vh7Var.u0) {
            vh7Var.u0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = vh7Var.R0;
            getConnectionsManager().sendRequest(tLMethod, null);
            getMessagesController().getClass();
        }
    }

    public final void lb(vh7 vh7Var) {
        if (vh7Var == this.Wc) {
            this.Wc = null;
            Sd(true);
            return;
        }
        hq7 R1 = getMessagesController().R1(this.q6);
        if (R1 != null) {
            R1.a.remove(vh7Var);
        }
    }

    public final void lc(boolean z, boolean z2) {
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
        if (this.N0 != null && h8()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && yg2.r0(chat)) {
                i3 = ord.Bi;
            } else {
                i3 = ord.xi;
            }
            this.O0 = i3;
            this.N0.setProgressColor(getThemedColor(i3));
        }
        Object tag = this.N0.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.a1;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a1 = null;
        }
        RadialProgressView radialProgressView = this.N0;
        if (z) {
            num = 1;
        }
        radialProgressView.setTag(num);
        int i4 = 0;
        float f8 = 0.1f;
        if (z2) {
            this.a1 = new AnimatorSet();
            if (z) {
                this.N0.setVisibility(0);
                AnimatorSet animatorSet2 = this.a1;
                ju1 ju1Var = this.I0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ju1Var, property, 0.1f);
                ju1 ju1Var2 = this.I0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ju1Var2, property2, 0.1f);
                ju1 ju1Var3 = this.I0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ju1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.N0, property, 1.0f), ObjectAnimator.ofFloat(this.N0, property2, 1.0f), ObjectAnimator.ofFloat(this.N0, property3, 1.0f));
                this.a1.setStartDelay(200L);
            } else {
                if (this.J0) {
                    view = this.K0;
                } else {
                    view = this.I0;
                }
                view.setVisibility(0);
                AnimatorSet animatorSet3 = this.a1;
                RadialProgressView radialProgressView2 = this.N0;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(radialProgressView2, property4, 0.1f);
                RadialProgressView radialProgressView3 = this.N0;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(radialProgressView3, property5, 0.1f);
                RadialProgressView radialProgressView4 = this.N0;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(radialProgressView4, property6, 0.0f), ObjectAnimator.ofFloat(view, property4, 1.0f), ObjectAnimator.ofFloat(view, property5, 1.0f), ObjectAnimator.ofFloat(view, property6, 1.0f));
            }
            this.a1.addListener(new a8((byte) 13, this, z));
            this.a1.setDuration(150L);
            this.a1.start();
            return;
        }
        RadialProgressView radialProgressView5 = this.N0;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        radialProgressView5.setVisibility(i);
        RadialProgressView radialProgressView6 = this.N0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.1f;
        }
        radialProgressView6.setScaleX(f);
        RadialProgressView radialProgressView7 = this.N0;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.1f;
        }
        radialProgressView7.setScaleY(f2);
        this.N0.setAlpha(1.0f);
        ju1 ju1Var4 = this.I0;
        if (!z && !this.J0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ju1Var4.setVisibility(i2);
        pj6 pj6Var = this.K0;
        if (z || !this.J0) {
            i4 = 4;
        }
        pj6Var.setVisibility(i4);
        ju1 ju1Var5 = this.I0;
        if (!z && !this.J0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        ju1Var5.setScaleX(f3);
        pj6 pj6Var2 = this.K0;
        if (!z && this.J0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        pj6Var2.setScaleX(f4);
        ju1 ju1Var6 = this.I0;
        if (!z && !this.J0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ju1Var6.setScaleY(f5);
        pj6 pj6Var3 = this.K0;
        if (!z && this.J0) {
            f8 = 1.0f;
        }
        pj6Var3.setScaleY(f8);
        ju1 ju1Var7 = this.I0;
        if (!z && !this.J0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ju1Var7.setAlpha(f6);
        pj6 pj6Var4 = this.K0;
        if (!z && this.J0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        pj6Var4.setAlpha(f7);
    }

    public final void ld() {
        float u7 = u7(this.q3.getY()) - this.E0.getY();
        int backgroundSizeY = this.q1.getBackgroundSizeY();
        vt1 vt1Var = this.q3;
        float translationX = vt1Var.getTranslationX();
        if (vt1Var.U && vt1Var.R == u7 && vt1Var.S == translationX && vt1Var.T == backgroundSizeY) {
            return;
        }
        vt1 vt1Var2 = this.q3;
        vt1Var2.f0(u7, vt1Var2.getTranslationX(), 0.0f, backgroundSizeY);
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        N6(str, null);
        if (y5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                upa b = upa.b(str, this.q6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = h7();
                z3 = z2;
                b.L = z3;
                b.S = j2;
                b.T = t7();
                b.V = this.D5;
                wpa.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.q6, false, false, true, 0, 0, null, -1, j2, t7(), this.D5);
            k5 accountInstance = getAccountInstance();
            wpa.U(i, this.q6, j, j2, t7(), accountInstance, this.I5, null, this.K5, this.q4, this.M5, this.D5, null, h7(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            K4();
        }
    }

    public final void m5() {
        TLRPC.Chat O0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                Ma("");
                ImageView imageView = this.m3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                Gb(null, b2);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (O0 = getMessagesController().O0(Long.valueOf(j2))) != null) {
            Ma("");
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            Gb(O0, null);
        }
    }

    public final void m6() {
        if (this.q1 != null && this.d2 == null && getParentActivity() != null) {
            this.d2 = new m7((byte) 1, getParentActivity(), this);
            W7();
            TextView textView = new TextView(getParentActivity());
            this.kd = textView;
            int i = ord.Re;
            qsd.X(textView, i, getResourceProvider());
            this.kd.setTextSize(1, 14.0f);
            this.kd.setGravity(17);
            this.kd.setPadding(an.M(16.0f), an.M(10.0f), an.M(16.0f), an.M(10.0f));
            this.kd.setText(qo6.M0(2131744800, null));
            this.f1.addView(this.kd, tzg.o(-1, -2));
            this.f1.i(2, this.kd);
            this.f1.h(this.kd);
            this.f1.j(this.kd, false, false);
            this.d2.setClickable(true);
            this.f1.addView(this.d2, tzg.o(-1, 44));
            this.f1.i(2, this.d2);
            this.f1.h(this.d2);
            TextView textView2 = new TextView(getParentActivity());
            this.g2 = textView2;
            int i2 = ord.k7;
            qsd.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.g2;
            float M = an.M(18.0f);
            int M2 = an.M(4.0f);
            qsd.R(textView3, ord.U(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, qsd.g(i2, 25), getResourceProvider());
            this.g2.setTag(Integer.valueOf(i2));
            this.g2.setTextSize(1, 14.0f);
            this.g2.setTypeface(an.o());
            this.g2.setSingleLine(true);
            this.g2.setMaxLines(1);
            this.g2.setGravity(17);
            this.d2.addView(this.g2, tzg.e(-1, -1, 51));
            this.g2.setOnClickListener(new ho1(this, (byte) 7));
            pj6 pj6Var = new pj6(getParentActivity(), this.Na);
            this.m2 = pj6Var;
            qsd.X(pj6Var, i, getResourceProvider());
            this.m2.setTextSize(1, 13.3f);
            this.m2.setDisablePaddingsOffset(true);
            qsd.G(this.m2, ord.Rl, getResourceProvider());
            this.m2.setGravity(17);
            this.m2.setPadding(0, an.M(9.0f), 0, an.M(9.0f));
            this.f1.addView(this.m2, tzg.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.f1.i(8, this.m2);
            this.f1.h(this.m2);
            TextView textView4 = new TextView(getParentActivity());
            this.e2 = textView4;
            int i3 = ord.Se;
            qsd.X(textView4, i3, getResourceProvider());
            this.e2.setVisibility(8);
            this.e2.setTextSize(1, 14.0f);
            this.e2.setTypeface(an.o());
            this.e2.setSingleLine(true);
            this.e2.setMaxLines(1);
            this.e2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            this.e2.setGravity(17);
            TextView textView5 = this.e2;
            float M3 = an.M(18.0f);
            int M4 = an.M(4.0f);
            qsd.R(textView5, ord.U(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, qsd.g(i3, 25), getResourceProvider());
            this.d2.addView(this.e2, tzg.e(-1, -1, 51));
            this.e2.setOnClickListener(new ho1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.h2 = textView6;
            qsd.X(textView6, i3, getResourceProvider());
            this.h2.setVisibility(8);
            this.h2.setTextSize(1, 14.0f);
            this.h2.setTypeface(an.o());
            this.h2.setSingleLine(true);
            this.h2.setMaxLines(1);
            this.h2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            this.h2.setGravity(17);
            this.h2.setText(qo6.M0(2131745645, null));
            qsd.R(this.h2, ord.d0(getThemedColor(i3) & 436207615, 3, -1), null, qsd.g(i3, 25), getResourceProvider());
            this.f1.addView(this.h2, tzg.o(-1, 48));
            this.f1.i(4, this.h2);
            this.f1.h(this.h2);
            this.h2.setOnClickListener(new ho1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.n2 = imageView;
            imageView.setImageResource(2131231997);
            this.n2.setContentDescription(qo6.M0(2131751964, null));
            ImageView imageView2 = this.n2;
            int i4 = ord.c6;
            qsd.R(imageView2, ord.L(getThemedColor(i4), 0, 0), null, qsd.M(i4), getResourceProvider());
            qsd.s(this.n2, ord.Oe, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.n2.setScaleType(ImageView.ScaleType.CENTER);
            this.d2.addView(this.n2, tzg.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.n2.setOnClickListener(new ho1(this, (byte) 10));
        }
    }

    public final defpackage.zt8 m7(defpackage.vh7 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.m7(vh7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):zt8");
    }

    public final boolean m8() {
        return !TextUtils.isEmpty(this.n4);
    }

    public final void m9(int i) {
        if (this.fragmentView != null) {
            ai0 U6 = U6(i, false);
            if (U6 instanceof wf2) {
                wf2 wf2Var = (wf2) U6;
                km9 km9Var = wf2Var.R;
                TLRPC.MessagePeerReaction O1 = wf2Var.getMessageObject().O1();
                if (O1 != null && (km9Var.H || O1.big)) {
                    fm9.d(this, null, U6, null, 0.0f, 0.0f, jm9.d(O1.reaction), this.currentAccount, !O1.big ? 1 : 0);
                    fm9.f();
                }
                km9Var.H = false;
                vh7 vh7Var = wf2Var.W5;
                if (vh7Var != null) {
                    vh7Var.v5();
                }
            } else if (U6 instanceof zn1) {
                zn1 zn1Var = (zn1) U6;
                km9 km9Var2 = zn1Var.d0;
                TLRPC.MessagePeerReaction O12 = zn1Var.getMessageObject().O1();
                if (O12 != null && (km9Var2.H || O12.big)) {
                    fm9.d(this, null, U6, null, 0.0f, 0.0f, jm9.d(O12.reaction), this.currentAccount, !O12.big ? 1 : 0);
                    fm9.f();
                }
                km9Var2.H = false;
                vh7 vh7Var2 = zn1Var.g0;
                if (vh7Var2 != null) {
                    vh7Var2.v5();
                }
            }
        }
    }

    public final boolean ma() {
        vh7 vh7Var;
        fo foVar;
        vh7 vh7Var2;
        ImageReceiver photoImage;
        fo l;
        boolean z;
        wf2 wf2Var;
        boolean z2;
        if (this.E0 != null && ((vh7Var = MediaController.x().y0) == null || vh7.X4(vh7Var.k))) {
            ns5 ns5Var = this.M2;
            ArrayList arrayList = null;
            if (ns5Var != null && ns5Var.c0 && (wf2Var = this.pc) != null) {
                ImageReceiver photoImage2 = wf2Var.getPhotoImage();
                foVar = photoImage2.l();
                if (foVar != null) {
                    vh7Var2 = wf2Var.getMessageObject();
                    if (photoImage2.w() + wf2Var.getTop() > this.E0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.V8 = z2;
                } else {
                    vh7Var2 = null;
                }
            } else {
                foVar = null;
                vh7Var2 = null;
            }
            if (vh7Var2 == null) {
                int childCount = this.E0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.E0.getChildAt(i);
                    if (childAt instanceof wf2) {
                        wf2 wf2Var2 = (wf2) childAt;
                        vh7 messageObject = wf2Var2.getMessageObject();
                        boolean s4 = messageObject.s4();
                        if (!messageObject.r4() && !messageObject.e5() && ((vh7.X4(messageObject.k) || s4) && messageObject.r0 == null && (l = (photoImage = wf2Var2.getPhotoImage()).l()) != null)) {
                            float top = childAt.getTop() + photoImage.P0;
                            float f = photoImage.R0 + top;
                            if (f >= 0.0f && top <= this.E0.getMeasuredHeight()) {
                                if (vh7Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.E0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.V8 = z;
                                if (top >= 0.0f && f <= this.E0.getMeasuredHeight()) {
                                    vh7Var2 = messageObject;
                                    foVar = l;
                                    break;
                                }
                                vh7Var2 = messageObject;
                                foVar = l;
                            }
                        }
                    }
                    i++;
                }
            }
            if (vh7Var2 != null && !MediaController.x().H(vh7Var2)) {
                P7(true);
                if (vh7Var2.s4()) {
                    boolean Q = MediaController.x().Q(vh7Var2);
                    MediaController x = MediaController.x();
                    if (Q) {
                        arrayList = p6(vh7Var2, false);
                    }
                    x.q0(arrayList, false);
                    return Q;
                }
                pxa.E(true);
                vh7Var2.b0 = foVar.n();
                vh7Var2.d0 = foVar.o();
                foVar.stop();
                if (PhotoViewer.P0(vh7Var2)) {
                    PhotoViewer.p9.L();
                }
                return MediaController.x().Q(vh7Var2);
            }
        }
        return false;
    }

    public final void mb(vh7 vh7Var) {
        ArrayList arrayList = this.R6;
        int indexOf = arrayList.indexOf(vh7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            zv1 zv1Var = this.H0;
            if (zv1Var != null && !zv1Var.R) {
                zv1Var.s(zv1Var.N + indexOf);
            }
        }
    }

    public final void mc(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = qo6.M0(2131752656, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131752657, null);
        alertDialog$Builder.j(qo6.M0(2131751329, null), new pf(runnable, (byte) 5));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, getResourceProvider());
        }
    }

    public final void md() {
        int i;
        ut1 ut1Var = this.r3;
        if (ut1Var == null) {
            return;
        }
        ut1Var.setTranslationX(x7() / 2.0f);
        this.r3.setTranslationY((((this.E0.getTranslationY() + this.Y9) + this.ia) - an.M(4.0f)) + an.M(28.0f));
        float i2 = Utilities.i(an.B1(this.ia, -this.r3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.r3.setAlpha(this.B3 * i2);
        ut1 ut1Var2 = this.r3;
        if (this.B3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ut1Var2.setVisibility(i);
        float V1 = an.V1(0.5f, 1.0f, i2);
        this.r3.setScaleX(V1);
        this.r3.setScaleY(V1);
    }

    public final void n5() {
        vh7 vh7Var;
        if (!this.W4 && (vh7Var = this.i8) != null) {
            if (this.R6.indexOf(vh7Var) >= 0) {
                this.X4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.V4 != null) {
        } else {
            ro1 ro1Var = new ro1(this, (byte) 14);
            this.V4 = ro1Var;
            an.h3(ro1Var);
        }
    }

    public final void n6() {
        int i;
        if (this.k2 == null && getParentActivity() != null) {
            if (this.Q2 == null) {
                i6();
            }
            m5e m5eVar = new m5e(getParentActivity(), this, this.currentAccount, a(), O4(), getResourceProvider());
            this.k2 = m5eVar;
            m5eVar.V = new vr1(this, (byte) 4);
            m5eVar.setSideMenuBackgroundDrawable(this.P.c(m5eVar, r1g.p(this.Na), false));
            m5e m5eVar2 = this.k2;
            m5eVar2.setTopMenuBackgroundDrawable(this.P.c(m5eVar2, r1g.p(this.Na), false));
            this.k2.setCurrentTopic(c());
            this.k2.setOnNewTopicSelected(new vr1(this, (byte) 5));
            this.k2.setOnTopicSelected(new lo1(this, (byte) 3));
            this.k2.setOnDialogSelected(new lo1(this, (byte) 4));
            int indexOfChild = this.q1.indexOfChild(this.d0);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.q1.addView(this.k2, i, tzg.f(-1.0f, -1, 51, 0, -an.M(5.0f), 0, 0));
            this.k2.m();
            Wd();
            wt1 wt1Var = this.b2;
            if (wt1Var != null) {
                wt1Var.bringToFront();
            }
        }
    }

    public final int n7() {
        if (this.k4 == 5) {
            return (int) this.w4;
        }
        return 0;
    }

    public final boolean n8() {
        int i = this.k4;
        if (((i == 0 && this.w4 == 0) || i == 3) && this.q6 == getUserConfig().e() && !m8()) {
            return true;
        }
        return false;
    }

    public final void n9(long j, boolean z, boolean z2) {
        if (!an.G1(getParentActivity())) {
            return;
        }
        gnd.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void na(vh7 vh7Var) {
        e eVar;
        rx1 rx1Var;
        yw5 yw5Var = this.parentLayout;
        if (yw5Var == null) {
            return;
        }
        long j = vh7Var.k.action.channel_id;
        if (yw5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        yw5 yw5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof rx1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = yw5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) yw5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof rx1) {
                    ((ActionBarLayout) yw5Var2).b(indexOf, new rx1(qz6.j(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) yw5Var2).b(indexOf, new ProfileActivity(qz6.j(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof cd2) {
                    ((ActionBarLayout) yw5Var2).b(indexOf, new cd2(qz6.j(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof hk2) {
                    if (((hk2) eVar2).h1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) yw5Var2).b(indexOf, new hk2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            rx1Var = this;
        } else {
            rx1Var = this;
            an.h3(new dm7(rx1Var, eVar, vh7Var, yw5Var2, (byte) 27));
        }
        an.i3(new sq0(rx1Var, j, (byte) 1), 1000L);
    }

    public final void nb(vh7 vh7Var) {
        ArrayList arrayList = this.R6;
        int indexOf = arrayList.indexOf(vh7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            zv1 zv1Var = this.H0;
            if (zv1Var != null && !zv1Var.R) {
                zv1Var.K(zv1Var.N + indexOf, true);
            }
        }
    }

    public final void nc(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            de9.o(textPaint, an.M(15.0f));
            SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, an.M(120.0f), TextUtils.TruncateAt.END)));
            if (i == 2131752395) {
                i2 = 2131623980;
            } else if (i == 2131752199) {
                i2 = 2131623984;
            } else if (i == 2131752347) {
                i2 = 2131624070;
            } else if (i == 2131752269) {
                i2 = 2131624076;
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                x51 b0 = x51.b0(this);
                b0.getClass();
                ru8 ru8Var = new ru8(b0.X(), b0.c, null, X2);
                ru8Var.c.f(i2, 24, 24, null);
                q51 b = b0.b(ru8Var, 1780);
                b.l = true;
                u41 u41Var = b.e;
                u41Var.pillStyle = true;
                u41Var.f();
                b.a = 1313167187;
                this.Cb = b;
                b.j();
                return;
            }
            if (i == 2131752238) {
                i3 = 2131232474;
            } else if (i == 2131752458) {
                i3 = 2131232460;
            } else {
                i3 = 2131232463;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i3).mutate();
            x51 b02 = x51.b0(this);
            b02.getClass();
            q51 b2 = b02.b(new ru8(b02.X(), b02.c, mutate, X2), 1780);
            u41 u41Var2 = b2.e;
            b2.l = true;
            u41Var2.pillStyle = true;
            u41Var2.f();
            b2.a = 1313167187;
            if (u41Var2 instanceof ru8) {
                ru8 ru8Var2 = (ru8) u41Var2;
                ru8Var2.x = true;
                ru8Var2.a.setPadding(an.M(14.0f), 0, an.M(16.0f), 0);
                ((LinearLayout.LayoutParams) ru8Var2.b.getLayoutParams()).leftMargin = an.M(10.0f);
                ru8Var2.requestLayout();
            }
            this.Cb = b2;
            b2.j();
        }
    }

    public final void nd() {
        boolean z;
        int i;
        int indexOf;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.UserFull userFull;
        if (a() != getUserConfig().e() && (userFull = this.z8) != null && userFull.business_intro != null && ((!userFull.contact_require_premium || getUserConfig().p()) && this.z8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.k1 != null) {
            if (z && this.m1 == null) {
                zn1 zn1Var = new zn1(getResourceProvider(), getParentActivity(), false);
                this.m1 = zn1Var;
                this.p1.d(zn1Var, this.q1, new bo1(this, (byte) 10), false);
                m6h.b(this.m1, 0.02f, 1.2f);
                this.m1.setOnClickListener(new ho1(this, (byte) 14));
            }
            zn1 zn1Var2 = this.m1;
            if (zn1Var2 != null) {
                if (!z) {
                    zn1Var2.setVisibility(8);
                    return;
                }
                zn1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.z8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.z8.business_intro.title)) {
                    i = 2131749143;
                } else {
                    i = 2131749144;
                }
                String a0 = qo6.a0(null, null, i, zfe.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    n99 n99Var = new n99(a0.substring(indexOf2, indexOf));
                    if (n99Var.c != -1) {
                        n99Var.c = -1;
                        n99Var.invalidateSelf();
                    }
                    n99Var.a(503316480);
                    n99Var.setBounds(0, 0, n99Var.getIntrinsicWidth(), an.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(n99Var), indexOf2, indexOf, 33);
                }
                this.m1.setCustomText(spannableStringBuilder);
                this.m1.setOverrideTextMaxWidth(ns5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.m1.getParent() != null && (!z || this.m1.getParent() != this.k1)) {
                    ((ViewGroup) this.m1.getParent()).removeView(this.m1);
                }
                if (z) {
                    ViewParent parent = this.m1.getParent();
                    LinearLayout linearLayout = this.k1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.m1, tzg.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.k4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof rx1) && ((rx1) eVar).g8()) {
                return false;
            }
        }
        if (this.e7 && !this.Lb) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        N6(((vpa) arrayList.get(0)).d, ((vpa) arrayList.get(0)).i);
        wpa.W(getAccountInstance(), arrayList, this.q6, this.K5, this.q4, null, this.I5, true, false, this.M5, null, z, i, 0, ((vpa) arrayList.get(0)).t, null, h7(), 0L, false, j, t7(), this.D5, null, false);
        K4();
        if (i != 0) {
            int i2 = this.l4;
            if (i2 == -1) {
                this.l4 = 0;
                i2 = 0;
            }
            this.l4 = arrayList.size() + i2;
            Fd(true);
        }
    }

    public final void o5(boolean z) {
        if (this.K5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.R6;
                if (i < arrayList.size()) {
                    vh7 vh7Var = (vh7) arrayList.get(i);
                    if (vh7Var != null && vh7Var.i1() == this.K5.i1() && vh7.E0(vh7Var.k) == vh7.E0(this.K5.k)) {
                        this.K5 = vh7Var;
                        gx1 gx1Var = this.I5;
                        if (gx1Var != null) {
                            gx1Var.a(vh7Var);
                        }
                        if (z) {
                            zh7 zh7Var = this.C5;
                            if (zh7Var != null) {
                                vh7 vh7Var2 = this.K5;
                                qh7 qh7Var = this.G5;
                                if (qh7Var == null) {
                                    qh7Var = d7(vh7Var2.g1());
                                }
                                zh7Var.f(vh7Var2, qh7Var, this.q6, this.I5);
                            }
                            L6();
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

    public final void o6() {
        if (this.R3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Na);
            this.R3 = undoView;
            undoView.setAdditionalTranslationY(an.M(51.0f));
            this.q1.addView(this.R3, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final long o7() {
        if (this.k4 == 3) {
            return this.w4;
        }
        return 0L;
    }

    public final boolean o8() {
        m5e m5eVar = this.k2;
        if (m5eVar != null && m5eVar.a0 && m5eVar.a.f) {
            return true;
        }
        return false;
    }

    public final void o9() {
        b6(false);
        boolean z = this.fragmentBeginToShow;
        pt1 pt1Var = this.E0;
        if (!z) {
            pt1Var.a2 = false;
            pt1Var.b2 = false;
            pt1Var.setEmptyView(this.j1);
            pt1 pt1Var2 = this.E0;
            pt1Var2.a2 = true;
            pt1Var2.b2 = true;
            return;
        }
        pt1Var.setEmptyView(this.j1);
    }

    public final void oa(boolean z) {
        int i;
        if (this.E0 != null) {
            ArrayList arrayList = this.R6;
            if (!arrayList.isEmpty() && !this.fb.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((vh7) arrayList.get(i)).C4()) {
                        i++;
                    }
                } else {
                    i = 0;
                }
                this.G0.g1(i, 0);
                this.E0.I0();
            }
        }
    }

    public final void ob() {
        if (this.o8 == null && this.p8 == null && this.q8 == null) {
            b10 b10Var = this.t8;
            if (b10Var != null) {
                an.r(b10Var);
                this.t8 = null;
            }
            this.k8 = Integer.MAX_VALUE;
            this.m8 = false;
            this.n8 = 0L;
            this.o8 = null;
            this.p8 = null;
            this.q8 = null;
        }
    }

    public final void oc() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = yg2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (yg2.N(chat2)) {
                    ho5 ho5Var = new ho5(a());
                    ho5Var.p0 = this;
                    presentFragment(ho5Var);
                    return;
                }
                return;
            } else if (yg2.w(1, chat2)) {
                uk1 uk1Var = new uk1(a());
                uk1Var.p0 = this;
                presentFragment(uk1Var);
                return;
            } else {
                return;
            }
        }
        this.Ka = new ti2(this, this.Na);
        this.E0.setOnInterceptTouchListener(new lo0((byte) 25));
        Ub(this.q1, false);
        showDialog(this.Ka, new eo1(this, (byte) 1));
    }

    public final void od() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.l1 == null) {
            return;
        }
        String str = null;
        if (yg2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().y1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !yg2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = qo6.a0(null, null, 2131743798, dm3.s(-j2), qo6.E(j, ','));
                } else {
                    a0 = qo6.a0(null, null, 2131743781, dm3.s(-j2));
                }
                SpannableStringBuilder V2 = an.V2(wib.c1(a0, 1.0f, null));
                if (i2 > 0) {
                    str = qo6.M0(2131748111, null);
                }
                this.l1.b(true, true, V2, str, new View.OnClickListener(this) {
                    public final rx1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        rx1 rx1Var = this.b;
                        switch (b) {
                            case 0:
                                rx1Var.T9(j3);
                                return;
                            default:
                                rx1Var.U9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.l1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            TLRPC.UserFull userFull = this.z8;
            if (userFull != null) {
                if (userFull.contact_require_premium) {
                    vd2 vd2Var = this.l1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().T3()) {
                        i = 2131748220;
                    } else {
                        i = 2131748221;
                    }
                    vd2Var.b(z2, false, an.X2(qo6.a0(null, null, i, dm3.s(this.q6))), qo6.M0(2131748177, null), new o30((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    vd2 vd2Var2 = this.l1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vd2Var2.b(z, false, an.V2(wib.c1(qo6.a0(null, null, 2131748219, dm3.s(this.q6), qo6.E(this.z8.send_paid_messages_stars, ',')), 1.0f, null)), qo6.M0(2131748111, null), new View.OnClickListener(this) {
                        public final rx1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            rx1 rx1Var = this.b;
                            switch (b) {
                                case 0:
                                    rx1Var.T9(j32);
                                    return;
                                default:
                                    rx1Var.U9(j32);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
            this.l1.b(false, false, null, null, null);
        } else {
            this.l1.b(false, false, null, null, null);
        }
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        S7();
        if (!getMessagesController().T3() && getMessagesController().M3 <= 0 && getMessagesController().g4 < 2 && !getUserConfig().p() && (arrayList = this.R6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                vh7 vh7Var = (vh7) arrayList.get(i);
                if (vh7Var != null && !vh7Var.a4() && ((vh7.d5(vh7Var.k) || vh7Var.s4()) && !vh7Var.R4() && (vh7Var.k.media_unread || yg2.V(this.e)))) {
                    v6e.z(vh7Var, false);
                }
            }
        }
        this.Y3 = false;
        T7();
        ArrayList arrayList2 = v6e.S;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        f31 f31Var = this.Kc;
        if (f31Var != null) {
            f31Var.a(false);
            this.Kc = null;
        }
        this.X3.h();
        super.onBecomeFullyHidden();
    }

    @Override
    public void onBecomeFullyVisible() {
        this.Y3 = true;
        super.onBecomeFullyVisible();
        if (this.U) {
            showDialog(this.T);
        }
        if (this.ic) {
            eu1 eu1Var = this.e0;
            if (eu1Var != null) {
                eu1Var.v1();
                eu1 eu1Var2 = this.e0;
                eu1Var2.X0 = false;
                j12 j12Var = eu1Var2.Y0;
                if (j12Var != null) {
                    j12Var.s(false);
                }
            }
            this.ic = false;
        }
        if (this.O1 != null) {
            an.i3(new vr1(this, (byte) 1), 600L);
        }
        if (this.M4 && !this.N4) {
            this.N4 = true;
            q51 I = x51.b0(this).I(2131623993, qo6.M0(2131743046, null), qo6.M0(2131743048, null));
            I.j = 5000;
            I.w = new vr1(this, (byte) 2);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        ai2 ai2Var = this.Ha;
        if (ai2Var != null && ai2Var.d()) {
            this.Ha.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        vh7 vh7Var;
        long j;
        long j2;
        long j3;
        kt1 kt1Var = this.t1;
        if (kt1Var != null) {
            ViewTreeObserver viewTreeObserver = kt1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new es1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        T5(true);
        if (!an.S1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.D0() || !PhotoViewer.s0().W0()) && (vh7Var = MediaController.x().y0) != null && vh7.X4(vh7Var.k)) {
                    PhotoViewer.s0().U1(null, this, this.Na);
                    getFileLoader().f0(vh7Var.I0(), false);
                    MediaController.x().l(true, true, false, true);
                    PhotoViewer s0 = PhotoViewer.s0();
                    if (vh7Var.D != 0) {
                        j = this.q6;
                        j2 = this.i7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (s0.n1(vh7Var, null, null, null, null, null, null, 0, this.pb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.s0().n4 = this;
                    }
                    P7(false);
                    MediaController.x().z0 = null;
                }
            } else if (PhotoViewer.D0() && PhotoViewer.s0().p2) {
                PhotoViewer s02 = PhotoViewer.s0();
                if (s02.J2.c0()) {
                    if (s02.c3) {
                        s02.J2.r0(false);
                    }
                    MediaController x = MediaController.x();
                    rle rleVar = s02.J2;
                    vh7 vh7Var2 = s02.V4;
                    if (rleVar != null && vh7Var2 != null) {
                        int i = vh7Var2.K1;
                        hk4.I(i).f0(vh7Var2.I0(), true);
                        x.J0 = false;
                        x.m();
                        x.I0 = rleVar;
                        x.y0 = vh7Var2;
                        int i2 = x.q0 + 1;
                        x.q0 = i2;
                        rleVar.N = new i17(x, i2, vh7Var2, (byte) 0);
                        x.T0 = false;
                        TextureView textureView = x.K0;
                        if (textureView != null) {
                            rleVar.z0(textureView);
                        }
                        x.d(vh7Var2);
                        x.l0();
                        x.k0 = false;
                        vh7 vh7Var3 = x.y0;
                        x.y0 = vh7Var2;
                        if (!pxa.k(true)) {
                            x.v0(x.s);
                        }
                        x.u0(x.y0);
                        e38.f(i).k(e38.j2, vh7Var2, vh7Var3);
                    }
                    s02.J2 = null;
                }
                PhotoViewer.s0().B(false, true);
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
        zr1 zr1Var = this.Fa;
        float f = 0.0f;
        if (z && this.Aa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof rx1) {
                this.W4 = true;
                rx1 rx1Var = (rx1) eVar;
                rx1Var.Ca = this;
                this.fragmentView.setAlpha(0.0f);
                this.q1.setSkipBackgroundDrawing(true);
                this.t1.setTranslationY(an.M(8.0f));
                this.t1.getAvatarImageView().setAlpha(0.0f);
                this.t1.getAvatarImageView().setTranslationY(-an.M(8.0f));
                this.Ba = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                eu1 eu1Var = this.e0;
                if (eu1Var != null) {
                    eu1Var.measure(View.MeasureSpec.makeMeasureSpec(an.q.x, 1073741824), -2146483649);
                }
                hu1 hu1Var = this.X;
                if (hu1Var != null) {
                    hu1Var.measure(View.MeasureSpec.makeMeasureSpec(an.q.x, 1073741824), -2146483649);
                }
                eu1 eu1Var2 = this.e0;
                if (eu1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = eu1Var2.getMeasuredHeight();
                }
                hu1 hu1Var2 = this.X;
                if (hu1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = hu1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                eu1 eu1Var3 = rx1Var.e0;
                if (eu1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = eu1Var3.getMeasuredHeight();
                }
                hu1 hu1Var3 = this.X;
                if (hu1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = hu1Var3.getMeasuredHeight();
                }
                this.xa = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new em(this, rx1Var, (byte) 6));
                hd();
                AnimatorSet animatorSet = new AnimatorSet();
                this.Ea = animatorSet;
                animatorSet.addListener(new ys1(this, rx1Var, runnable));
                this.Ea.setDuration(300L);
                this.Ea.setInterpolator(d93.f);
                this.Ea.playTogether(ofFloat2);
                an.i3(zr1Var, 200L);
                return this.Ea;
            }
        }
        if (this.Sa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof u3e) {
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
                this.Ua = f;
                ofFloat.addUpdateListener(new ug0(this, (byte) 1));
                this.Ta = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                ew1 ew1Var = this.q1;
                if (ew1Var != null) {
                    ew1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Ea = animatorSet2;
                animatorSet2.addListener(new zs1(this, z, runnable));
                this.Ea.setDuration(150L);
                this.Ea.playTogether(ofFloat);
                if (z) {
                    an.i3(zr1Var, 200L);
                } else {
                    this.Ea.start();
                }
                return this.Ea;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        df dfVar = this.T;
        if (dfVar != null && dialog == dfVar) {
            getMessagesController().V(0, this.q6, false);
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && !yw5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        k1b k1bVar;
        an.r(this.Jb);
        i20 i20Var = this.Bb;
        if (i20Var != null) {
            i20Var.w = null;
            w4b w4bVar = (w4b) i20Var.d;
            if (w4bVar.g(i20Var)) {
                w4bVar.a(false);
            }
        }
        long j = this.q6;
        int[] iArr = v6e.P;
        ArrayList arrayList = new ArrayList(v6e.U.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vh7 vh7Var = (vh7) obj;
            if (vh7.E0(vh7Var.k) == j) {
                v6e.B(vh7Var);
            }
        }
        getMessagesController().K4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        r22 r22Var = this.g4;
        if (r22Var != null) {
            an.r(r22Var.f);
            r22Var.L = false;
            xi4 xi4Var = r22Var.h;
            xi4Var.e &= xi4Var.d;
            xi4Var.b();
            mi4 mi4Var = r22Var.J;
            if (mi4Var != null) {
                mi4Var.a.b(false);
                mi4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = ni4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            eu1Var.m1();
        }
        kt1 kt1Var = this.t1;
        if (kt1Var != null && (k1bVar = kt1Var.g0) != null) {
            k1bVar.b(kt1Var.K);
        }
        wt1 wt1Var = this.b2;
        if (wt1Var != null && wt1Var.getAdapter() != null) {
            this.b2.getAdapter().P();
        }
        z61 z61Var = this.c2;
        if (z61Var != null) {
            z61Var.d();
        }
        s sVar = this.u3;
        if (sVar != null) {
            sVar.q();
        }
        h13 e = h13.e();
        if (e.l == this.Q9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.oa);
        e38.e().j(this.pa);
        getNotificationCenter().j(this.qa);
        getNotificationCenter().j(this.ra);
        T7();
        vr1 vr1Var = this.i6;
        if (vr1Var != null) {
            an.r(vr1Var);
            this.i6 = null;
        }
        e38 notificationCenter = getNotificationCenter();
        su1 su1Var = this.Wa;
        notificationCenter.getClass();
        boolean z2 = a41.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(su1Var)) {
                notificationCenter.o();
            }
            kq7 messagesController = getMessagesController();
            long j2 = this.q6;
            if (this.k4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.f5(j2, z, false);
            if (this.A4) {
                this.A4 = false;
                getMessagesController().s4(this.q6);
            }
            t5f t5fVar = this.Tb;
            if (t5fVar != null) {
                t5fVar.a();
                this.Tb = null;
            }
            getNotificationCenter().n(this, e38.s);
            if (this.k4 == 0 && an.S1()) {
                getNotificationCenter().k(e38.j0, Long.valueOf(this.q6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController x = MediaController.x();
                if (x.J1 == null) {
                    x.J1 = new px(x, (byte) 9);
                }
                a.d.postDelayed(x.J1, 5000L);
            }
            x94 x94Var = this.X3;
            if (x94Var != null) {
                x94Var.h();
            }
            if (this.f != null) {
                getMessagesController().m1.remove(Long.valueOf(this.f.id));
            }
            an.C2(getParentActivity(), this.classGuid);
            z61 z61Var2 = this.c2;
            if (z61Var2 != null) {
                z61Var2.C0();
                this.c2 = null;
            }
            an.P3(getParentActivity());
            if (yg2.T(this.e)) {
                getMessagesController().q5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.y8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().q5(getMessagesController().O0(Long.valueOf(this.y8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            fw1 fw1Var = this.D9;
            if (fw1Var != null) {
                fw1Var.e(false);
            }
            rt1 rt1Var = this.F0;
            if (rt1Var != null) {
                rt1Var.N();
            }
            mu1 mu1Var = this.fb;
            if (mu1Var != null) {
                mu1Var.c();
            }
            this.Ka = null;
            yw5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!fe ? 1 : 0);
                yw5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((wf0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            fe = false;
            f31 f31Var = this.Kc;
            if (f31Var != null) {
                f31Var.a(false);
                this.Kc = null;
            }
            gg2 gg2Var = this.Pa;
            rx1 rx1Var = gg2Var.a;
            ArrayList arrayList2 = gg2Var.f;
            ArrayList arrayList3 = gg2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                rx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                rx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            r99 r99Var = this.B8;
            if (r99Var != null) {
                r99Var.b(true);
                this.B8 = null;
            }
            ueb uebVar = this.Gd;
            if (uebVar != null) {
                uebVar.setMessageCell(null);
                an.F2(this.Gd);
                this.Gd = null;
                return;
            }
            return;
        }
        ar4.i("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.sc = true;
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7.X4(vh7Var.k)) {
            MediaController.x().l(true, true, false, false);
        } else {
            MediaController.x().o0(this.U8, null, null, false);
        }
        ueb uebVar = this.Gd;
        if (uebVar != null) {
            uebVar.setMessageCell(null);
            an.F2(this.Gd);
            this.Gd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        z61 z61Var;
        z61 z61Var2;
        boolean z;
        boolean z2;
        boolean z3;
        t42 t42Var;
        eu1 eu1Var = this.e0;
        boolean z4 = false;
        if (eu1Var != null && i == 2 && eu1Var.b4 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                wpa.B(eu1Var.U).n0(eu1Var.a4, eu1Var.b4);
            }
            eu1Var.b4 = null;
            eu1Var.a4 = null;
        }
        wt1 wt1Var = this.b2;
        if (wt1Var != null && wt1Var.getAdapter() != null) {
            ue7 adapter = this.b2.getAdapter();
            if (i == 2) {
                TLRPC.User user = adapter.A0;
                if (user != null && user.bot_inline_geo) {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        adapter.M0.n();
                    } else {
                        adapter.Q();
                    }
                }
            } else {
                adapter.getClass();
            }
        }
        if (i == 4) {
            z61 z61Var3 = this.c2;
            if (z61Var3 != null) {
                z61Var3.s1.p0();
            }
            ti2 ti2Var = this.Ka;
            if (ti2Var != null && (t42Var = ti2Var.Q1) != null) {
                t42Var.s1.p0();
            }
        } else if ((i == 5 || i == 30) && (z61Var = this.c2) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                z61Var.K0();
            }
        } else if ((i == 17 || i == 18) && (z61Var2 = this.c2) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = z61Var2.s1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.l0(z4);
            this.c2.s1.p0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                String M0 = qo6.M0(2131689472, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131746877, null);
                alertDialog$Builder.g(qo6.M0(2131746865, null), new rr1(this, (byte) 3));
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            db(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            db(2);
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
                    lre.l(this.e, null, this.x8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                TLRPC.User user2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                TLRPC.UserFull userFull = this.z8;
                if (userFull != null && userFull.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                lre.m(user2, z2, z3, getParentActivity(), getMessagesController().c2(this.f.id), getAccountInstance());
                return;
            }
            lre.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.onResume():void");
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
            fb5 fb5Var = this.N;
            if (fb5Var != null) {
                Iterator it = fb5Var.w.iterator();
                while (it.hasNext()) {
                    co0 co0Var = ((eo0) it.next()).k0;
                    if (co0Var != null) {
                        co0Var.h = true;
                    }
                }
            }
            fb5 fb5Var2 = this.O;
            if (fb5Var2 != null) {
                Iterator it2 = fb5Var2.w.iterator();
                while (it2.hasNext()) {
                    co0 co0Var2 = ((eo0) it2.next()).k0;
                    if (co0Var2 != null) {
                        co0Var2.h = true;
                    }
                }
            }
            Paint paint = this.f9;
            if (paint != null) {
                paint.setColor(getThemedColor(ord.m8));
            }
            RadialProgressView radialProgressView = this.w0;
            if (radialProgressView != null) {
                if (pxa.B0) {
                    i2 = ord.Ea;
                } else {
                    i2 = ord.Tc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            iu1 iu1Var = this.h1;
            if (iu1Var != null) {
                iu1Var.setAccentColor(getThemedColor(ord.xi));
            }
            vz0 vz0Var = this.M0;
            if (vz0Var != null && vz0Var.getBackground() != null && ((themedColor4 = getThemedColor(ord.xi)) != this.P0 || this.hc != ord.I.o())) {
                this.P0 = themedColor4;
                this.hc = ord.I.o();
                Drawable background = this.M0.getBackground();
                ord.G1(background, themedColor4, false);
                ord.G1(background, grd.b(themedColor4), true);
            }
            Ib();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        Set<r7> set = this.Z0;
        Set<r7> set2 = this.Y0;
        try {
            RadialProgressView radialProgressView2 = this.N0;
            if (radialProgressView2 != null) {
                radialProgressView2.setProgressColor(getThemedColor(this.O0));
            }
            NumberTextView numberTextView = this.Y2;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ord.Qe));
            }
            RadialProgressView radialProgressView3 = this.d3;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(ord.Pe));
            }
            pj6 pj6Var = this.m2;
            if (pj6Var != null && this.W0) {
                pj6Var.setEmojiColor(getThemedColor(ord.Re));
            }
            if (this.T0 != null && (themedColor3 = getThemedColor(ord.s6)) != this.Q0) {
                this.Q0 = themedColor3;
                this.T0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.U0 != null && (themedColor2 = getThemedColor(ord.xi)) != this.R0) {
                this.R0 = themedColor2;
                this.U0.setTint(themedColor2);
            }
            if (this.V0 != null && (themedColor = getThemedColor(ord.B6)) != this.S0) {
                this.S0 = themedColor;
                this.V0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            tx8 tx8Var = this.Wd;
            if (tx8Var != null && (i = this.X0) >= 0) {
                tx8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(ord.j7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int v0 = ord.v0(null, ord.j7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(v0, v0);
                    }
                }
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        fy1 fy1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = e38.r;
        int i2 = e38.L2;
        int i3 = e38.I0;
        int i4 = e38.s;
        if (z) {
            if (!this.l6) {
                this.l6 = true;
                vd();
            }
            iArr = this.oa == 0 ? new int[]{i, i4, i3, i2, e38.C} : new int[]{i, i4, i3, i2};
            this.k6 = false;
            if (!z2) {
                this.m6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = zfe.D(this.f) ? new int[]{i, i4, i3, i2, e38.X} : null;
            eu1 eu1Var = this.e0;
            if (eu1Var != null && (fy1Var = eu1Var.K2) != null) {
                an.r(fy1Var);
                eu1Var.K2 = null;
            }
        }
        w5();
        this.oa = getNotificationCenter().p(iArr, this.oa, true);
    }

    @Override
    public final boolean p() {
        return this.X9;
    }

    public final void p5() {
        iu1 iu1Var;
        hu1 hu1Var;
        hu1 hu1Var2;
        eu1 eu1Var = this.e0;
        if (eu1Var != null && eu1Var.r4) {
            MediaController.x().R = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !yg2.v(chat)) {
            MediaController.x().R = false;
        } else if (!a.x && (((iu1Var = this.h1) == null || iu1Var.getVisibility() != 0) && (((hu1Var = this.X) == null || hu1Var.getVisibility() != 0) && ((hu1Var2 = this.k3) == null || hu1Var2.getVisibility() != 0)))) {
            MediaController.x().R = true;
        } else {
            MediaController.x().R = false;
        }
    }

    public final ArrayList p6(vh7 vh7Var, boolean z) {
        ArrayList s = qz6.s(vh7Var);
        int i1 = vh7Var.i1();
        vh7Var.D0();
        if (i1 != 0) {
            ArrayList arrayList = this.R6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                vh7 vh7Var2 = (vh7) arrayList.get(size);
                if ((vh7.E0(vh7Var2.k) != this.i7 || vh7.E0(vh7Var.k) == this.i7) && (((this.h == null && vh7Var2.i1() > i1) || (this.h != null && vh7Var2.i1() < i1)) && ((vh7.d5(vh7Var2.k) || vh7Var2.s4()) && !vh7Var2.e5() && !vh7Var2.r4() && (!z || (vh7Var2.k.media_unread && !vh7Var2.Z3()))))) {
                    s.add(vh7Var2);
                }
            }
        }
        return s;
    }

    public final int p7(int i) {
        return (int) sw2.C((((this.E0.getMeasuredHeight() - this.kb) - this.Y9) - this.w.e()) - an.M(53.0f), i, 2.0f, -an.M(2.0f));
    }

    public final boolean p8() {
        m5e m5eVar = this.k2;
        if (m5eVar != null) {
            return m5eVar.c;
        }
        if (yg2.c0(this.e) && O4()) {
            return true;
        }
        return false;
    }

    public final void p9() {
        long j;
        Integer valueOf = Integer.valueOf(this.s6);
        ArrayList arrayList = this.E6;
        arrayList.add(valueOf);
        if (this.k4 == 7) {
            fr5 a = fr5.a(this.currentAccount);
            String str = this.N3;
            int i = this.classGuid;
            int i2 = this.h4;
            int i3 = this.s6;
            this.s6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.U7 != 0) {
            kq7 messagesController = getMessagesController();
            long j2 = this.q6;
            long j3 = this.i7;
            int i4 = this.U7;
            int i5 = this.classGuid;
            int i6 = this.k4;
            long j4 = this.w4;
            int i7 = this.G4;
            int i8 = this.s6;
            this.s6 = i8 + 1;
            messagesController.l3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.B4);
        } else if (this.R7 != 0 && (!u8() || this.R7 == this.k8 || this.B4)) {
            this.V7 = this.R7;
            int i9 = this.G7;
            if (i9 != 0) {
                this.i7 = i9;
                kq7 messagesController2 = getMessagesController();
                long j5 = this.i7;
                boolean z = this.E7;
                byte b = this.D7;
                int i10 = this.R7;
                int i11 = this.classGuid;
                int i12 = this.k4;
                long j6 = this.w4;
                int i13 = this.G4;
                int i14 = this.s6;
                this.s6 = i14 + 1;
                messagesController2.l3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.B4);
            } else {
                kq7 messagesController3 = getMessagesController();
                long j7 = this.q6;
                long j8 = this.i7;
                boolean z2 = this.E7;
                byte b2 = this.D7;
                int i15 = this.R7;
                int i16 = this.classGuid;
                int i17 = this.k4;
                long j9 = this.w4;
                int i18 = this.G4;
                int i19 = this.s6;
                this.s6 = i19 + 1;
                messagesController3.l3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.B4);
            }
        } else if (this.F7) {
            this.s6++;
        } else {
            kq7 messagesController4 = getMessagesController();
            long j10 = this.q6;
            long j11 = this.i7;
            boolean z3 = this.E7;
            byte b3 = this.D7;
            int i20 = this.R7;
            int i21 = this.classGuid;
            int i22 = this.k4;
            long j12 = this.w4;
            int i23 = this.G4;
            int i24 = this.s6;
            this.s6 = i24 + 1;
            messagesController4.l3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.B4);
        }
        int i25 = this.k4;
        if (i25 == 0 || (i25 == 3 && o7() == getUserConfig().e())) {
            if (u8() && !this.B4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.s6));
            kq7 messagesController5 = getMessagesController();
            long j13 = this.q6;
            long j14 = this.i7;
            int i26 = this.classGuid;
            if (this.k4 == 3) {
                j = 0;
            } else {
                j = this.w4;
            }
            long j15 = j;
            int i27 = this.G4;
            int i28 = this.s6;
            this.s6 = i28 + 1;
            messagesController5.l3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.B4);
        }
    }

    public final boolean pa() {
        eu1 eu1Var = this.e0;
        boolean z = eu1Var.r3;
        if (z) {
            eu1Var.n2();
            this.W3 = true;
        }
        an.l3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void pb(boolean z) {
        vh7 vh7Var = this.i8;
        if (vh7Var != null) {
            if (z) {
                boolean[] zArr = this.b7;
                zArr[1] = true;
                zArr[0] = true;
                this.g8 = 0;
                this.h7 = 0;
            }
            this.c8 = 0;
            this.d8 = false;
            mb(vh7Var);
            this.i8 = null;
        }
    }

    public final void pc(boolean r31, defpackage.vh7 r32, defpackage.vh7 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.gx1 r38, boolean r39, long r40, defpackage.kk7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.pc(boolean, vh7, vh7, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, gx1, boolean, long, kk7, boolean):void");
    }

    public final void pd(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.pd(boolean):void");
    }

    public final boolean q5(boolean z, boolean z2) {
        eu1 eu1Var = this.e0;
        if (eu1Var == null || !eu1Var.b1()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
            boolean z3 = this.e0.g1;
            df dfVar = alertDialog$Builder.a;
            if (z3) {
                dfVar.V = qo6.M0(2131751318, null);
                dfVar.X = qo6.M0(2131751319, null);
            } else {
                dfVar.V = qo6.M0(2131751315, null);
                dfVar.X = qo6.M0(2131751316, null);
            }
            alertDialog$Builder.j(qo6.M0(2131751317, null), new n71((byte) 2, this, z2));
            alertDialog$Builder.g(qo6.M0(2131751694, null), null);
            showDialog(dfVar);
            return true;
        }
        return true;
    }

    public final void q6(final int i, final int i2, final boolean z) {
        this.H0.Q.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.R6;
            if (i3 >= arrayList.size()) {
                break;
            }
            vh7 vh7Var = (vh7) arrayList.get(i3);
            int i4 = vh7Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.H0.Q.add(vh7Var);
            }
            i3++;
        }
        pt1 pt1Var = this.E0;
        if (pt1Var != null) {
            pt1Var.setEmptyView(null);
        }
        if (this.H0.Q.isEmpty()) {
            Hc(true);
        }
        zv1 zv1Var = this.H0;
        zv1Var.P = true;
        zv1Var.J(true);
        o6();
        UndoView undoView = this.R3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.q6, 81, new Runnable() {
            @Override
            public final void run() {
                long j;
                rx1 rx1Var = rx1.this;
                kq7 messagesController = rx1Var.getMessagesController();
                long j2 = rx1Var.q6;
                if (yg2.T(rx1Var.e)) {
                    j = rx1Var.q6;
                } else {
                    j = 0;
                }
                messagesController.b0(j2, j, i, i2, z, new bq1(rx1Var, (byte) 25));
            }
        }, new bq1(this, (byte) 18));
    }

    public final int q7(vh7 vh7Var) {
        return p7(f7(vh7Var, !TextUtils.isEmpty(this.o8))) - Bb(vh7Var);
    }

    public final boolean q8() {
        if (this.q0 != null && v8()) {
            return true;
        }
        return false;
    }

    public final void q9(View view, boolean[] zArr, o8 o8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && o8Var == this.p9 && o8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = an.m;
            int i4 = this.s9;
            if (height > 0) {
                i2 = an.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.s9) {
                zArr[0] = true;
                int i5 = this.r9;
                this.s9 = max;
                o8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void qb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.qb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void qc(boolean z, TLRPC.WebPage webPage, boolean z2, boolean z3) {
        pc(z, null, null, null, webPage, true, 0, null, z2, 0L, null, z3);
    }

    public final void qd() {
        vh7 vh7Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                pt1 pt1Var = this.E0;
                if (pt1Var != null) {
                    int childCount = pt1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.E0.getChildAt(i);
                        if (childAt instanceof wf2) {
                            vh7Var = ((wf2) childAt).getMessageObject();
                        } else {
                            vh7Var = null;
                        }
                        if (vh7Var != null && vh7Var.i1() < 0) {
                            long j = vh7Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.x();
                return;
            }
            vh7 vh7Var2 = SecretMediaViewer.d().j0;
            if (vh7Var2 != null && !vh7Var2.Z3()) {
                MediaController.x();
                vh7Var2.i1();
            }
        }
    }

    @Override
    public final wb2 r() {
        return this.t1;
    }

    public final void r5() {
        if (!this.cd) {
            this.cd = true;
            if (!this.dd && this.k4 == 0 && !getMessagesController().J1().b && getMessagesController().J1().c() > 2) {
                if (this.O1 != null && kq7.g1().getInt("savedhint", 0) < 1) {
                    this.O1.y();
                    this.dd = true;
                    kq7.g1().edit().putInt("savedhint", kq7.g1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", kq7.g1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.P1 != null && kq7.g1().getInt("savedsearchhint", 0) < 1) {
                    this.P1.y();
                    this.dd = true;
                    kq7.g1().edit().putInt("savedsearchhint", kq7.g1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    s5();
                }
            }
        }
    }

    public final ArrayList r6(ArrayList arrayList) {
        ArrayList arrayList2 = this.K4;
        arrayList2.clear();
        int i = this.h7;
        if (i != 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((vh7) arrayList.get(i2)).i1() == i) {
                    return arrayList;
                }
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vh7 vh7Var = (vh7) arrayList.get(i4);
            if (vh7Var.i1() > 0) {
                i3 = Math.max(i3, vh7Var.k.date);
            }
        }
        if (i3 == 0) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            vh7 vh7Var2 = (vh7) arrayList.get(i5);
            if (vh7Var2.i1() < 0 && !vh7.r3(vh7Var2.i1()) && vh7Var2.k.date > i3) {
                arrayList2.add(0, vh7Var2);
            } else {
                arrayList3.add(vh7Var2);
            }
        }
        return arrayList3;
    }

    public final int r7(View view) {
        mk4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.E0.getMeasuredHeight() - view.getBottom()) - this.E0.getPaddingBottom()) + "} chatHeight=" + this.E0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.E0.getPaddingBottom());
        return (this.E0.getMeasuredHeight() - view.getBottom()) - this.E0.getPaddingBottom();
    }

    public final boolean r8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.E0 != null && pxa.c()) {
            Boolean bool = this.mc;
            if (bool == null) {
                bool = Boolean.valueOf(il6.e(360928));
                this.mc = bool;
            }
            if (bool.booleanValue()) {
                int i = Integer.MAX_VALUE;
                int i2 = 0;
                for (int i3 = 0; i3 < this.E0.getChildCount(); i3++) {
                    i2 += this.E0.getChildAt(i3).getHeight();
                    int top = this.E0.getChildAt(i3).getTop();
                    if (top < i) {
                        i = top;
                    }
                }
                float f2 = i;
                if (f2 <= this.Y9) {
                    e5(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.Z6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.R6;
                if ((!z3 || ((this.i7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.d7 && f2 > this.Y9 && (!arrayList.isEmpty() ? i2 != 0 : this.lc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.j1) == null || frameLayout.getVisibility() != 0 || this.j1.getChildCount() <= 0) {
                    if (!z && this.k7 == 0) {
                        e5(this.fragmentBeginToShow);
                    }
                    if (pxa.o() != 0 && !this.Aa && this.fragmentBeginToShow) {
                        if (z && this.k7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Na.m();
                        ew1 ew1Var = this.q1;
                        if (ew1Var != null) {
                            m = ew1Var.getBackgroundImage();
                        }
                        if (m instanceof zu7) {
                            zu7 zu7Var = (zu7) m;
                            if (zu7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    zu7Var.d();
                                    if (zu7Var.F) {
                                        zu7Var.f = 1.0f - ((zu7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        zu7Var.d = true;
                                    }
                                }
                                zu7Var.F = z2;
                                zu7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                zu7Var.E = f3;
                                zu7Var.A();
                            } else if (z2) {
                                zu7Var.A();
                            }
                        }
                    }
                    if (z || (this.k7 != 0 && System.currentTimeMillis() - this.k7 <= 200)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void r9(long j) {
        getMediaDataController().K0(j, j, true, this.classGuid, null);
    }

    public final void rb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.R7 = 0;
        this.H7 = false;
        this.I7 = true;
        this.E6.clear();
    }

    public final void rc(ArrayList arrayList) {
        pc(true, null, null, arrayList, null, true, 0, null, false, 0L, null, true);
    }

    public final void rd(vh7 vh7Var, boolean z) {
        if (this.H0 == null) {
            return;
        }
        getNotificationCenter().d(new pn7(this, vh7Var, z, (byte) 9));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.u8 = bundle.getString("path");
    }

    @Override
    public final boolean s(final defpackage.zp3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.u3e r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.s(zp3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, u3e):boolean");
    }

    public final void s5() {
        wf2 wf2Var;
        ns5 ns5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ns5 ns5Var2 = this.Q1;
        if (ns5Var2 != null && !ns5Var2.c0 && !this.fd && this.cd && !this.Pd.f && System.currentTimeMillis() - this.ed > 1800 && kq7.g1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.E0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.E0.getChildAt(childCount);
                    if (childAt instanceof wf2) {
                        wf2Var = (wf2) childAt;
                        km9 km9Var = wf2Var.R;
                        vh7 primaryMessageObject = wf2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !km9Var.s.isEmpty()) {
                            wf2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + km9Var.c;
                            if (f >= an.M(240.0f) && f <= (an.q.y - an.M(25.0f)) - an.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    wf2Var = null;
                    break;
                }
            }
            if (wf2Var != null) {
                km9 km9Var2 = wf2Var.R;
                this.fd = true;
                wf2Var.getLocationInWindow(iArr);
                this.Q1.setTranslationY(((iArr[1] - ns5Var.getTop()) - an.M(120.0f)) + km9Var2.c);
                this.Q1.q(0.0f, (((hm9) km9Var2.s.get(0)).z / 2.0f) + (-an.M(16.0f)) + iArr[0] + km9Var2.b);
                this.Q1.y();
                kq7.g1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            an.r(new b10(this, (byte) 17));
            an.i3(new b10(this, (byte) 17), 2000L);
        }
    }

    public final void s6(wf2 wf2Var, vh7 vh7Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        wf2 wf2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        vh7 vh7Var2 = vh7Var;
        final fy0 fy0Var = new fy0(this, vh7Var2, characterStyle, (byte) 23);
        y66 L = y66.L(this, wf2Var);
        ica icaVar = new ica(getParentActivity(), this.Na);
        L.p = new zo1(icaVar, (byte) 0);
        if (!str.startsWith("video?") && !g31.g(Uri.parse(str), false, null)) {
            z = true;
        } else {
            z = false;
        }
        boolean X2 = getMessagesController().X2(str);
        if (X2 && z) {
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
            i = 2131232280;
            z5 = z3;
            characterStyle2 = characterStyle;
            z6 = z2;
            wf2Var2 = wf2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231938;
            } else {
                i3 = 2131232280;
            }
            if (z2 && !z3) {
                i4 = 2131747356;
            } else {
                i4 = 2131747382;
            }
            String M0 = qo6.M0(i4, null);
            z4 = z;
            i = 2131232280;
            str2 = "mailto:";
            tn7 tn7Var = new tn7(this, str, characterStyle, vh7Var2, wf2Var, z2, z3, fy0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            vh7Var2 = vh7Var2;
            z6 = z2;
            wf2Var2 = wf2Var;
            L.b(i3, M0, tn7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, qo6.M0(2131747358, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    fy0 fy0Var2 = fy0Var;
                    rx1 rx1Var = this;
                    switch (b) {
                        case 0:
                            rx1Var.d9(fy0Var2, str3);
                            return;
                        default:
                            rx1Var.e9(fy0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !X2) {
            L.b(2131231938, qo6.M0(2131747356, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    fy0 fy0Var2 = fy0Var;
                    rx1 rx1Var = this;
                    switch (b) {
                        case 0:
                            rx1Var.d9(fy0Var2, str3);
                            return;
                        default:
                            rx1Var.e9(fy0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia q1 = vh7.q1(vh7Var2);
        if ((q1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = q1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231847, qo6.M0(2131747355, null), new bp1(this, vh7Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751686;
        } else if (startsWith) {
            i2 = 2131751684;
        } else {
            i2 = 2131751685;
        }
        L.b(2131232118, qo6.M0(i2, null), new fi(this, str, vh7Var2, startsWith, (byte) 5), false);
        if (X2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232535, qo6.M0(2131742287, null), new do1(this, str, (byte) 2), false);
        }
        icaVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            icaVar.f(wf2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof rce) {
            String d = g31.d(((rce) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            icaVar.f(wf2Var2, characterStyle2, spannableString2, false);
        } else {
            icaVar.f(wf2Var2, characterStyle2, null, false);
        }
        showDialog(icaVar);
    }

    public final ix1 s7() {
        ix1 ix1Var = this.Ed;
        if (ix1Var == null) {
            ix1 ix1Var2 = new ix1(this);
            this.Ed = ix1Var2;
            return ix1Var2;
        }
        return ix1Var;
    }

    public final boolean s8() {
        if (this.f != null && this.h == null && this.k4 == 0 && getMessagesController().v2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void s9() {
        if (this.t5) {
            this.t5 = false;
            MediaController x = MediaController.x();
            if (x.I() && !x.J() && x.i1 == this.classGuid) {
                x.B0(false);
            }
        }
    }

    public final void sa() {
        b5(5, this.i1, true);
        b5(1, this.e0, false);
        b5(4, this.k3, true);
        b5(3, this.h1, false);
        b5(2, this.X, false);
        float f = this.Nd.e;
        bsh bshVar = this.Sd;
        float d = de9.d(1.0f, f, 1.0f - ((float[]) bshVar.b)[5], 1.0f);
        sx1 sx1Var = this.i1;
        if (sx1Var != null) {
            sx1Var.setTotalVisibilityFactor(d);
        }
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            eu1Var.setTranslationY(an.M(54.0f) * d);
        }
        hu1 hu1Var = this.k3;
        if (hu1Var != null) {
            hu1Var.setTranslationY(an.M(54.0f) * d);
        }
        iu1 iu1Var = this.h1;
        if (iu1Var != null) {
            iu1Var.setTranslationY(an.M(54.0f) * d);
        }
        hu1 hu1Var2 = this.X;
        if (hu1Var2 != null) {
            hu1Var2.setTranslationY(an.M(54.0f) * d);
        }
        wd2 wd2Var = this.Y;
        if (wd2Var != null) {
            wd2Var.setInputBubbleAlpha((int) ((1.0f - d) * 255.0f));
            this.Y.setInputBubbleTranslationY(an.M(54.0f) * d);
        }
        jd();
        iu1 iu1Var2 = this.h1;
        bp0 bp0Var = this.Ld;
        if (iu1Var2 != null) {
            iu1Var2.setTotalVisibilityFactor((1.0f - bp0Var.e) * ((float[]) bshVar.b)[3]);
        }
        eh2 eh2Var = this.ya;
        if (eh2Var != null) {
            float f2 = bp0Var.e;
            if (eh2Var.W != f2) {
                eh2Var.W = f2;
                this.fragmentView.invalidate();
            }
        }
        J5();
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        bq1 bq1Var = this.Za;
        if (bq1Var != null) {
            an.r(bq1Var);
        }
        eu1 eu1Var = this.e0;
        if (eu1Var != null && this.q1 != null && eu1Var.getAdjustPanLayoutHelper() != null && !this.e0.getAdjustPanLayoutHelper().f) {
            this.Ya = this.q1.getKeyboardHeight();
        } else {
            this.Ya = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.u8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb() {
        this.Ic = null;
        this.Gc = 0;
        this.Hc = -1;
        this.Jc = null;
        this.Kc = null;
        this.C1.d(false);
    }

    public final void sc(vh7 vh7Var) {
        pc(true, vh7Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void sd(vh7 vh7Var, boolean z) {
        vh7 vh7Var2;
        if (this.H0 != null && this.fragmentView != null) {
            qh7 qh7Var = (qh7) this.U6.f(vh7Var.g1());
            if (qh7Var != null) {
                ArrayList arrayList = qh7Var.d;
                rt1 rt1Var = this.F0;
                if (rt1Var != null) {
                    rt1Var.U(qh7Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((vh7) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((vh7) arrayList.get(i)).H = true;
                    }
                }
                this.H0.J(true);
                return;
            }
            vh7 vh7Var3 = (vh7) this.L6[0].get(vh7Var.i1());
            if (z) {
                vh7Var.M1 = true;
                vh7Var.H = true;
            }
            if (this.H0.R) {
                fv6 fv6Var = this.ac;
                if (fv6Var != null) {
                    vh7Var2 = (vh7) fv6Var.f(vh7Var.i1());
                } else {
                    vh7Var2 = null;
                }
                int indexOf = this.H0.T.indexOf(vh7Var2);
                if (vh7Var2 != null && z) {
                    vh7Var2.M1 = true;
                    vh7Var2.H = true;
                }
                if (indexOf >= 0) {
                    zv1 zv1Var = this.H0;
                    zv1Var.g(zv1Var.N + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.R6.indexOf(vh7Var3);
            if (indexOf2 >= 0) {
                zv1 zv1Var2 = this.H0;
                zv1Var2.g(zv1Var2.N + indexOf2);
            }
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            s6 y = aVar.y();
            if (this.inMenuMode) {
                i = 8;
            } else {
                i = 0;
            }
            y.setVisibility(i);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        boolean z2;
        boolean z3;
        pt1 pt1Var;
        TLRPC.Message message;
        long j;
        yf0 yf0Var;
        float f;
        float f2;
        eu1 eu1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.u0 != null) {
            TLRPC.UserFull c2 = getMessagesController().c2(this.f.id);
            if (c2 != null && c2.phone_calls_available) {
                this.ua = !this.inPreviewMode;
                this.u0.e(0);
            } else {
                this.ua = false;
                this.u0.e(8);
            }
        }
        kt1 kt1Var = this.t1;
        float f4 = 0.0f;
        if (kt1Var != null) {
            kt1Var.setOccupyStatusBar(!z);
            kt1 kt1Var2 = this.t1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            kt1Var2.setLayoutParams(tzg.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        eu1 eu1Var2 = this.e0;
        if (eu1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            eu1Var2.setVisibility(i);
        }
        czb czbVar = this.w1;
        if (czbVar != null) {
            if (this.w5 && !z && ((eu1Var = this.e0) == null || !eu1Var.r4)) {
                i2 = 0;
            }
            czbVar.setVisibility(i2);
        }
        wt1 wt1Var = this.b2;
        if (wt1Var != null) {
            ViewPropertyAnimator animate = wt1Var.animate();
            if (!this.e0.r4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(d93.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                yf0Var = new yf0(false);
            } else {
                yf0Var = null;
            }
            aVar.setBackButtonDrawable(yf0Var);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                t7Var.setAlpha(f);
            }
            r6 r6Var = this.k0;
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
        pt1 pt1Var2 = this.E0;
        if (pt1Var2 != null) {
            int childCount = pt1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                pt1Var = this.E0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = pt1Var.getChildAt(i3);
                vh7 a = a4g.a(childAt);
                if (a != null && (message = a.k) != null && message.media_unread && message.mentioned) {
                    if (!vh7.d5(message) && !a.s4()) {
                        int i4 = this.I6 - 1;
                        this.I6 = i4;
                        if (i4 <= 0) {
                            this.I6 = 0;
                            this.J6 = true;
                            Bc(false);
                        } else {
                            this.C1.c(2, i4, true);
                        }
                        kq7 messagesController = getMessagesController();
                        int i1 = a.i1();
                        if (yg2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.A3(j, i1, this.q6);
                        a.k.media_unread = false;
                    }
                    if (childAt instanceof wf2) {
                        wf2 wf2Var = (wf2) childAt;
                        wf2Var.setHighlighted(false);
                        wf2Var.E3();
                    }
                }
                i3++;
            }
            pt1Var.setItemAnimator(null);
        }
        fd(false);
        Ld();
        yt1 yt1Var = this.q2;
        if (yt1Var != null) {
            if (!z && !this.yb) {
                z3 = true;
            } else {
                z3 = false;
            }
            yt1Var.setEnabled(z3);
        }
        yt1 yt1Var2 = this.s2;
        if (yt1Var2 != null) {
            if (!z && !this.yb) {
                z2 = true;
            } else {
                z2 = false;
            }
            yt1Var2.setEnabled(z2);
        }
        cv1 cv1Var = this.Q2;
        if (cv1Var != null) {
            cv1Var.setEnabled(!isInPreviewMode());
        }
        ew1 ew1Var = this.q1;
        if (ew1Var != null) {
            if (this.inBubbleMode || this.yb || this.inPreviewMode) {
                z4 = false;
            }
            ew1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final void t() {
        if (!this.B4) {
            if (this.f != null) {
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.f.id));
                if (b2 != null) {
                    this.f = b2;
                } else {
                    return;
                }
            } else if (this.e != null) {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.e.id));
                if (O0 != null) {
                    this.e = O0;
                } else {
                    return;
                }
            }
            kt1 kt1Var = this.t1;
            if (kt1Var != null) {
                kt1Var.b();
            }
        }
    }

    public final void t5(boolean z) {
        int i;
        if (this.G0 != null && !this.N5 && !this.H0.P && !this.C7) {
            final int i2 = 0;
            int i3 = -1;
            final int i4 = -1;
            for (int i5 = 0; i5 < this.E0.getChildCount(); i5++) {
                int U = RecyclerView.U(this.E0.getChildAt(i5));
                if (U != -1) {
                    if (i4 == -1 || U < i4) {
                        i4 = U;
                    }
                    if (i3 == -1 || U > i3) {
                        i3 = U;
                    }
                    i2++;
                }
            }
            zv1 zv1Var = this.H0;
            if (zv1Var.R) {
                int i6 = zv1Var.I;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().S0();
                    return;
                }
                return;
            }
            final int b = zv1Var.b();
            if (z) {
                i = 25;
            } else {
                i = 5;
            }
            final int i7 = i;
            if (this.k4 == 7) {
                if ((b - i4) - i2 <= i7 && !this.d7 && !this.Z6[0]) {
                    this.d7 = true;
                    this.E6.add(Integer.valueOf(this.s6));
                    fr5 a = fr5.a(this.currentAccount);
                    String str = this.N3;
                    int i8 = this.classGuid;
                    int i9 = this.h4;
                    int i10 = this.s6;
                    this.s6 = i10 + 1;
                    a.e(i8, i9, i10, str);
                    return;
                }
                return;
            }
            an.h3(new Runnable() {
                @Override
                public final void run() {
                    rx1.this.A8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void t6(CharacterStyle characterStyle, boolean z, vh7 vh7Var, wf2 wf2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        vh7 vh7Var2;
        vh7 vh7Var3;
        vh7 vh7Var4;
        TLRPC.WebPage webPage2;
        vh7 vh7Var5;
        wf2 wf2Var2;
        vh7 messageObject;
        ArrayList arrayList;
        qh7 qh7Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!i8() && (vh7Var == null || (message = vh7Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            wf2 wf2Var3 = null;
            if (characterStyle instanceof oce) {
                if (objArr == null || a() == 489000) {
                    ((oce) characterStyle).a();
                    o6();
                    UndoView undoView = this.R3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && wf2Var != null) {
                    wf2Var.v3(-1);
                }
            } else if (characterStyle instanceof sce) {
                TLRPC.User b2 = getMessagesController().b2(Utilities.A(((sce) characterStyle).getURL()));
                if (b2 != null) {
                    kq7.w1(this.currentAccount).P3(b2, null, this, 0);
                }
                if (z && wf2Var != null) {
                    wf2Var.v3(-1);
                }
                ja(vh7Var, false, false);
            } else if (characterStyle instanceof fx4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((fx4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = wf2Var.getMessageObject()) == null) {
                    wf2Var2 = wf2Var;
                } else {
                    if (messageObject.g1() != 0 && (qh7Var = (qh7) this.U6.f(messageObject.g1())) != null) {
                        arrayList = qh7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = qz6.s(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = qo6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    y66 L = y66.L(this, wf2Var);
                    ica icaVar = new ica(getParentActivity(), this.Na);
                    L.p = new zo1(icaVar, (byte) 0);
                    L.b(2131232118, qo6.M0(2131745896, null), new hp1(this, icaVar, A, (byte) 0), false);
                    wf2Var2 = wf2Var;
                    L.b(2131232092, qo6.M0(2131745897, null), new bo7(this, L, messageObject, wf2Var, A, tL_messageEntityFormattedDate, icaVar, (byte) 5), false);
                    L.b(2131232277, qo6.M0(2131745895, null), new ip1(this, L, e, tL_messageEntityFormattedDate, arrayList2, icaVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    icaVar.e(L);
                    icaVar.f(wf2Var2, characterStyle, spannableString, false);
                    showDialog(icaVar);
                }
                if (wf2Var2 != null) {
                    wf2Var2.v3(-1);
                }
            } else if (characterStyle instanceof pce) {
                String url = ((pce) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    u6(wf2Var, characterStyle, url.substring(4));
                    if (z && wf2Var != null) {
                        wf2Var.v3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.L6;
                if (vh7Var != null) {
                    if (url.startsWith("/")) {
                        if (mce.h) {
                            eu1 eu1Var = this.e0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            eu1Var.R1(vh7Var, url, z, z4);
                            if (!z && this.e0.getFieldText() == null) {
                                M7(false);
                            }
                        }
                        if (z && wf2Var != null) {
                            wf2Var.v3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (vh7Var.q5()) {
                            webPage2 = vh7Var.k.media.webpage;
                            vh7Var4 = vh7Var;
                        } else {
                            vh7 vh7Var6 = vh7Var.C;
                            if (vh7Var6 != null && vh7Var6.q5()) {
                                vh7Var4 = vh7Var.C;
                                webPage2 = vh7Var4.k.media.webpage;
                            } else {
                                vh7Var4 = vh7Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            i24.E0(this, vh7Var4, this.pb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, g8());
                            return;
                        }
                        if (!vh7.X4(vh7Var4.k) && (vh7Var5 = vh7Var4.C) != null) {
                            if (vh7.E0(vh7Var5.k) == this.q6) {
                                c = 0;
                            }
                            vh7 vh7Var7 = (vh7) sparseArrayArr[c].get(vh7Var4.C.i1());
                            if (vh7Var7 == null) {
                                vh7Var4 = vh7Var4.C;
                            } else {
                                vh7Var4 = vh7Var7;
                            }
                        } else {
                            wf2Var3 = wf2Var;
                        }
                        vh7Var4.c0 = intValue / ((float) vh7Var4.P0());
                        Ha(wf2Var3, vh7Var4);
                        return;
                    }
                }
                if (vh7Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!vh7Var.U3() && (vh7Var3 = vh7Var.C) != null) {
                        if (vh7.E0(vh7Var3.k) == this.q6) {
                            c2 = 0;
                        }
                        vh7Var2 = (vh7) sparseArrayArr[c2].get(vh7Var.C.i1());
                    } else {
                        vh7Var2 = vh7Var;
                    }
                    if (vh7Var2 != null) {
                        float f = intValue2;
                        float P0 = f / ((float) vh7Var2.P0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(vh7Var2)) {
                            vh7Var2.b0 = P0;
                            mediaController.f0(vh7Var2, P0);
                            if (mediaController.G()) {
                                mediaController.Q(vh7Var2);
                            }
                        } else {
                            vh7Var2.c0 = f / ((float) vh7Var2.P0());
                            mediaController.Q(vh7Var2);
                        }
                        if (z && wf2Var != null) {
                            wf2Var.v3(-1);
                        }
                        if (!vh7.d5(vh7Var2.k)) {
                            showDialog(new y40(getParentActivity(), this.Na));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c F = c.F(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    roa roaVar = new roa(this, wf2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        ws1 ka = ka(wf2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (ka != null) {
                            ka.b = new jp1(zArr, (byte) 0);
                            ka.d();
                        }
                        F.p0(new kp1(this, zArr, ka, userArr, roaVar, (byte) 0), substring);
                    } else {
                        roaVar.run();
                    }
                    if (wf2Var != null) {
                        wf2Var.v3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    ws1 ka2 = ka(wf2Var, characterStyle);
                    ?? tLMethod = new TLMethod();
                    tLMethod.number = substring2;
                    ka2.b = new qo1(this, getConnectionsManager().sendRequest(tLMethod, new dq0(this, ka2, wf2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().x3, 1, true), (byte) 4);
                    ka2.d();
                    wf2Var.v3(-1);
                } else {
                    za(characterStyle, url, z, wf2Var, vh7Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    u6(wf2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    s6(wf2Var, vh7Var, characterStyle, url2);
                    if (wf2Var != null) {
                        wf2Var.v3(-1);
                    }
                } else {
                    ja(vh7Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        g31.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof rce;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || an.I3(url2)) {
                        if (vh7Var != null) {
                            i2 = vh7Var.i1();
                        } else {
                            i2 = 0;
                        }
                        if (Ea(url2, wf2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (vh7Var != null) {
                            TLRPC.MessageMedia messageMedia = vh7Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = vh7Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || g31.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    ni4.h.r(url2);
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(vh7Var) == null) {
                                        createArticleViewer(false).L(vh7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (vh7Var != null) {
                            i = vh7Var.i1();
                        } else {
                            i = 0;
                        }
                        if (!Ea(url2, wf2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (g31.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Za(2, url2, characterStyle, wf2Var, z2);
                }
            }
        }
    }

    public final long t7() {
        vh7 vh7Var;
        TLRPC.Message message;
        vh7 vh7Var2;
        TLRPC.Message message2;
        if (!yg2.p0(this.e) || !yg2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.w4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (vh7Var2 = this.M5) != null && (message2 = vh7Var2.k) != null) {
            return dm3.n(message2.saved_peer_id);
        }
        if (i == 0 && (vh7Var = this.K5) != null && (message = vh7Var.k) != null) {
            return dm3.n(message.saved_peer_id);
        }
        return j;
    }

    public final boolean t8() {
        if (getUserConfig().e() == a() && !getMessagesController().J1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void t9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            q57.e0(this.currentAccount).I0(false, true, null);
            wa(user.id, this.J8, false);
        }
    }

    public final void ta(boolean z, boolean z2) {
        if (this.W3) {
            an.i3(new b10(this, (byte) 18), 200L);
            if (z2) {
                this.W3 = false;
            }
        }
        if (z && !this.yb) {
            an.a3(getParentActivity(), this.classGuid);
        }
    }

    public final void tb(defpackage.wf2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.tb(wf2):void");
    }

    public final void tc(vh7 vh7Var, gx1 gx1Var) {
        pc(true, vh7Var, null, null, null, true, 0, gx1Var, false, 0L, null, true);
    }

    public final void td() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        pt1 pt1Var = this.E0;
        wt1 wt1Var = this.b2;
        if ((wt1Var != null && wt1Var.N) || ((o8Var = this.p9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        pt1Var.setImportantForAccessibility(i);
    }

    @Override
    public final void u(Bitmap bitmap) {
        eu1 eu1Var = this.e0;
        if (eu1Var != null) {
            eu1Var.g8 = bitmap;
            if (eu1Var.G7 && eu1Var.H7) {
                eu1Var.Z2(1.0f, Math.max(0L, 90 - (AnimationUtils.currentAnimationTimeMillis() - eu1Var.S7)), 200L);
            }
        }
    }

    public final void u5(vh7 vh7Var) {
        if (vh7Var.D == 4 && !this.O8) {
            boolean z = pxa.a;
            if (!kq7.g1().contains("mapPreviewType")) {
                this.O8 = true;
                dl.p0(getParentActivity(), this.currentAccount, new ro1(this, (byte) 11), true, this.Na);
            }
        }
    }

    public final void u6(wf2 wf2Var, CharacterStyle characterStyle, String str) {
        ws1 ka = ka(wf2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().o0.get(wn8.i(str, false));
        yw0 yw0Var = new yw0(this, wf2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(tL_contact.user_id));
            if (b2 != null) {
                yw0Var.a(b2);
                return;
            } else {
                getMessagesStorage().a.b(new fy0(this, tL_contact, yw0Var, (byte) 24));
                return;
            }
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone = wn8.i(str, false);
        ka.b = new qo1(this, getConnectionsManager().sendRequest(tLMethod, new aq0(this, ka, yw0Var, (byte) 15)), (byte) 2);
        ka.d();
    }

    public final float u7(float f) {
        return (this.E0.getY() + f) - this.q1.getBackgroundTranslationY();
    }

    public final boolean u8() {
        if (this.q4 != null) {
            return true;
        }
        return false;
    }

    public final void u9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = kq7.w1(this.currentAccount).s1(user.id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ir1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ua() {
        this.W4 = true;
        fw1 fw1Var = this.D9;
        an.r(fw1Var.f0);
        fw1Var.z = false;
        bq1 bq1Var = new bq1(this, (byte) 3);
        int i = this.c8;
        if (i != 0) {
            Eb(i, 0, false, this.b8 ? 1 : 0, true, 0, null, null, bq1Var);
            return;
        }
        int i2 = this.a8;
        if (i2 > 0) {
            Eb(i2, 0, true, this.b8 ? 1 : 0, true, 0, null, null, bq1Var);
            return;
        }
        Db(!this.gc, bq1Var);
        this.gc = false;
        if (!this.a5.isEmpty()) {
            this.h5 = true;
            this.g5 = ((Integer) this.a5.get(0)).intValue();
        }
    }

    public final void ub() {
        zu7 j;
        px1 px1Var = this.Na;
        if (px1Var != null) {
            Drawable m = px1Var.m();
            if (this.fragmentView != null) {
                m = this.q1.getBackgroundImage();
            }
            if (m instanceof xb2) {
                m = ((xb2) m).c(true);
            }
            if (m instanceof zu7) {
                ((zu7) m).y(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof vg7) && (j = ((vg7) themedDrawable).j()) != null) {
                j.y(false);
            }
        }
    }

    public final void uc(kk7 kk7Var) {
        pc(true, null, null, null, null, true, 0, null, false, 0L, kk7Var, true);
    }

    public final void ud(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.H0.M((vh7) arrayList.get(i), false, z);
        }
    }

    public final void v5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.v5(boolean):void");
    }

    public final void v6(defpackage.ai0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.v6(ai0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final boolean v8() {
        if (n8()) {
            return getMessagesController().J1().e();
        }
        m5e m5eVar = this.k2;
        if (m5eVar == null || !m5eVar.a.f) {
            return false;
        }
        if (!yg2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!zfe.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void v9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            q57.e0(this.currentAccount).I0(false, true, null);
            wa(user.id, this.J8, false);
        }
    }

    public final void vb() {
        boolean z;
        vh7 vh7Var;
        CharSequence charSequence;
        boolean z2;
        r7c r7cVar;
        TLRPC.Message message;
        long j;
        iu1 iu1Var;
        eu1 eu1Var = this.e0;
        if (eu1Var != null && eu1Var.v2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.r5 && eu1Var != null && (iu1Var = this.h1) != null && iu1Var.getVisibility() != 0) {
            vh7Var = this.K5;
            charSequence = an.q1(this.e0.getDraftMessage());
            z = this.e0.Q3;
        } else {
            z = true;
            vh7Var = null;
            charSequence = null;
        }
        if (this.J5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        q57 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && an.Z0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Z = mediaDataController.Z(charSequenceArr, z2, false);
        long U5 = U5(vh7Var);
        TLRPC.DraftMessage U = getMediaDataController().U(this.q6, U5);
        if (U != null) {
            r7cVar = U.rich_message;
        } else {
            r7cVar = null;
        }
        q57 mediaDataController2 = getMediaDataController();
        long j2 = this.q6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (vh7Var != null && !vh7Var.p && vh7Var.j1 == null && !this.J5) {
            message = vh7Var.k;
        } else {
            message = null;
        }
        gx1 gx1Var = this.I5;
        kk7 kk7Var = this.D5;
        if (kk7Var != null) {
            suggestedPost = kk7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        eu1 eu1Var2 = this.e0;
        if (eu1Var2 != null) {
            j = eu1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.V1(j2, U5, charSequence2, Z, message, gx1Var, suggestedPost2, j, !z, false, r7cVar);
    }

    public final void vc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        qc(z, webPage, z2, true);
    }

    public final void vd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.vd():void");
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    public final void w5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.w5():void");
    }

    public final void w6(int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.w6(int, java.lang.Object[]):void");
    }

    public final float w7() {
        m5e m5eVar = this.k2;
        if (m5eVar != null) {
            return m5eVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void w8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        ArrayList arrayList = this.R6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            vh7 vh7Var = (vh7) w50.g(1, arrayList);
            if ((((vh7) arrayList.get(0)).k.date >= i && vh7Var.k.date <= i) || (vh7Var.k.date >= i && this.Z6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    vh7 vh7Var2 = (vh7) arrayList.get(size);
                    if (vh7Var2.k.date >= i && vh7Var2.i1() != 0) {
                        int i1 = vh7Var2.i1();
                        if (vh7.E0(vh7Var2.k) != this.i7) {
                            i4 = 0;
                        }
                        l(i1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!dm3.B(this.q6)) {
                int M0 = this.G0.M0();
                int K0 = this.G0.K0();
                while (true) {
                    if (K0 <= M0) {
                        zv1 zv1Var = this.H0;
                        int i5 = zv1Var.N;
                        if (K0 >= i5 && K0 < zv1Var.O && (message = ((vh7) arrayList.get(K0 - i5)).k) != null) {
                            if (message.date < i) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (B()) {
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
                this.x9.e(i2);
                df dfVar = this.zc;
                if (dfVar != null) {
                    dfVar.dismiss();
                }
                yd(false);
                df dfVar2 = new df(3, this.Na, getParentActivity());
                this.zc = dfVar2;
                dfVar2.setOnCancelListener(this.Va);
                this.zc.r(1000L);
                int i6 = this.s6;
                this.z9 = i6;
                this.B9 = false;
                this.E6.add(Integer.valueOf(i6));
                this.A9 = 0;
                this.C9 = false;
                kq7 messagesController = getMessagesController();
                long j = this.q6;
                long j2 = this.i7;
                int i7 = this.classGuid;
                int i8 = this.k4;
                long j3 = this.w4;
                int i9 = this.G4;
                int i10 = this.s6;
                this.s6 = i10 + 1;
                messagesController.l3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.B4);
                this.q3.setAlpha(0.0f);
                this.q3.setTag(null);
                this.B3 = 0.0f;
                md();
                this.r3.setTag(null);
            }
        }
    }

    public final void w9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = kq7.w1(this.currentAccount).s1(user.id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ir1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void wa(long j, String str, boolean z) {
        xa();
        z61 z61Var = this.c2;
        if (z61Var != null) {
            z61Var.a1(j, str, z, false);
        }
    }

    public final void wb() {
        wf2 wf2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.E0.getChildCount()) {
                break;
            }
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof hj2) && childAt.getBottom() > 0 && childAt.getTop() < this.E0.getHeight()) {
                wf2Var = childAt;
                break;
            }
            if (childAt instanceof wf2) {
                wf2 wf2Var2 = (wf2) childAt;
                int min = Math.min(wf2Var2.getBottom(), this.E0.getHeight()) - Math.max(0, wf2Var2.getTop());
                if (min > i2) {
                    wf2Var = wf2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (wf2Var != null) {
            st1 st1Var = this.G0;
            this.E0.getClass();
            st1Var.h1(RecyclerView.U(wf2Var), wf2Var.getTop() - ((int) this.Y9), false);
        }
    }

    public final void wc(boolean z) {
        if (this.q3 != null && !l8() && !this.ea) {
            if (this.q3.getTag() == null) {
                AnimatorSet animatorSet = this.z3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.q3.setTag(1);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.z3 = animatorSet2;
                animatorSet2.setDuration(150L);
                this.z3.playTogether(ObjectAnimator.ofFloat(this.q3, View.ALPHA, 1.0f));
                this.z3.addListener(new yr1(this, (byte) 5));
                this.z3.start();
            }
            if (!z) {
                Y7();
                this.t3 = (short) 1000;
            }
        }
    }

    public final void wd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.C1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.M9 && !J7() && !this.e0.c1() && !this.yb && (!this.L3 || getMediaDataController().c1.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.m6 != 0 && SystemClock.elapsedRealtime() >= this.m6 + 150) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.D1 = false;
        } else {
            this.a8 = 0;
            this.G6 = 0;
            z2 = true;
        }
        eu1 eu1Var = this.e0;
        if (eu1Var != null && eu1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        u22 u22Var = this.C1;
        if (z && !z3) {
            z4 = true;
        }
        u22Var.e(1, z4, z2);
    }

    public final boolean x5(View view) {
        CharSequence slowModeTimer = this.e0.getSlowModeTimer();
        if (slowModeTimer != null) {
            Kc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void x6(int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.x6(int, java.lang.Object[]):void");
    }

    public final int x7() {
        return (int) (w7() * an.M(71.0f));
    }

    public final void x8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final yn7 yn7Var = new yn7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(yn7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new pn1(yn7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void x9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof l1c) {
            l1c l1cVar = (l1c) tLObject;
            kq7.w1(this.currentAccount).q4(l1cVar.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = l1cVar.bot;
            if (j() != null) {
                tLObject2 = j();
            } else {
                tLObject2 = this.e;
            }
            if (!q57.w(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    ayb.v(null, 2131753059, x51.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    ayb.v(null, 2131753062, x51.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    ayb.v(null, 2131753058, x51.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !yg2.V(chat)) {
                        ayb.v(null, 2131753060, x51.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && yg2.V(chat2)) {
                        ayb.v(null, 2131753061, x51.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                wa(user.id, this.J8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                zz zzVar = new zz(getParentActivity());
                zzVar.setColor(ord.v0(null, ord.ca, false));
                qsd.h(ord.F5, null, zzVar);
                zzVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                df dfVar = alertDialog$Builder.a;
                dfVar.Z = zzVar;
                dfVar.X = an.X2(qo6.a0("BotRequestAttachPermission", null, 2131752939, zfe.r(user)));
                alertDialog$Builder.j(qo6.M0(2131753108, null), new mv(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    al2 al2Var = new al2(5, getResourceProvider(), getParentActivity());
                    al2Var.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
                    al2Var.setBackground(ord.L0(false));
                    al2Var.setMultiline(true);
                    al2Var.e(an.X2(qo6.a0(null, null, 2131747345, zfe.r(user))), "", true, false, false);
                    if (qo6.a0) {
                        M = an.M(16.0f);
                    } else {
                        M = an.M(8.0f);
                    }
                    if (qo6.a0) {
                        M2 = an.M(8.0f);
                    } else {
                        M2 = an.M(16.0f);
                    }
                    al2Var.setPadding(M, 0, M2, 0);
                    al2Var.setOnClickListener(new pe1(al2Var, atomicBoolean, (byte) 7));
                    dfVar.K = (byte) 6;
                    alertDialog$Builder.n(al2Var);
                }
                alertDialog$Builder.o();
            } else {
                m4f.a(getParentActivity(), new vo7(this, user, tL_attachMenuBot, (byte) 11), null);
            }
        }
    }

    public final void xa() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            eu1 eu1Var = this.e0;
            if (eu1Var == null || TextUtils.isEmpty(eu1Var.getSlowModeTimer())) {
                eu1 eu1Var2 = this.e0;
                if (eu1Var2 != null && eu1Var2.i9.f) {
                    z = true;
                } else {
                    z = false;
                }
                Z5();
                z61 z61Var = this.c2;
                if (!z && this.k4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                z61Var.Y2 = z2;
                z61Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.D5 == null) && !z && this.k4 != 9) {
                    if (chat != null && !yg2.N(chat) && this.e.slowmode_enabled) {
                        this.c2.X0(10, true);
                    } else {
                        this.c2.X0(-1, true);
                    }
                } else {
                    this.c2.X0(1, true);
                }
                z61 z61Var2 = this.c2;
                z61Var2.e2 = true;
                z61Var2.E2.setVisibility(0);
                z61Var2.c2 = (byte) 0;
                z61Var2.J0 = false;
                z61Var2.K0 = false;
                z61Var2.r1 = true;
                z61Var2.N0 = null;
                t7 t7Var = z61Var2.z2;
                if (t7Var != null) {
                    z61Var2.y2.setTranslationY(0.0f);
                    t7Var.setVisibility(8);
                }
                this.c2.v0();
                this.c2.j0().setText(this.e0.getFieldText());
                z61 z61Var3 = this.c2;
                z61Var3.C0 = this.Na;
                showDialog(z61Var3);
            }
        }
    }

    public final void xb(defpackage.vh7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.xb(vh7):void");
    }

    public final void xc(boolean z) {
        if (this.r3 != null && !l8()) {
            if (this.r3.getTag() == null) {
                ValueAnimator valueAnimator = this.A3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.r3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B3, 1.0f);
                this.A3 = ofFloat;
                ofFloat.setDuration(150L);
                this.A3.addUpdateListener(new mo1(this, (byte) 3));
                this.A3.addListener(new yr1(this, (byte) 7));
                this.A3.start();
            }
            if (!z) {
                Y7();
                this.t3 = (short) 1000;
            }
        }
    }

    public final void xd() {
        u22 u22Var = this.C1;
        d00 d00Var = this.w;
        if (u22Var != null) {
            this.C1.setTranslationY((((-d00Var.d()) - this.Y.getInputBubbleHeight()) - C7(i5e.c)) - an.M(13.0f));
        }
        if (this.w1 != null) {
            this.w1.setTranslationY((-d00Var.d()) - an.M(16.0f));
        }
    }

    public final boolean y5() {
        CharSequence slowModeTimer = this.e0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131744837, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.a0("SlowModeHint", null, 2131744838, slowModeTimer));
        w50.v(null, 2131747396, alertDialog$Builder, null);
        return false;
    }

    public final void y6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.y6(int, java.lang.Object[]):void");
    }

    public final t7 y7() {
        t7 t7Var = this.q0;
        if (t7Var != null && t7Var.getVisibility() == 0 && this.q0.getWidth() != 0 && this.actionBar != null && (this.q0.getParent() instanceof View)) {
            return this.q0;
        }
        return null;
    }

    public final boolean y8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.y8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void y9(TLObject tLObject) {
        if (tLObject != null) {
            ijc ijcVar = (ijc) tLObject;
            if (!ijcVar.users.isEmpty()) {
                TLRPC.User user = ijcVar.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = kq7.w1(this.currentAccount).s1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new jn(this, user, (byte) 14));
                }
            }
        }
    }

    public final void ya() {
        h13.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        Z5();
        this.c2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.c2.X0(1, false);
        z61 z61Var = this.c2;
        z61Var.b3 = true;
        z61Var.a0(null);
        this.c2.v0();
        z61 z61Var2 = this.c2;
        z61Var2.C0 = this.Na;
        if (this.visibleDialog != null) {
            z61Var2.show();
        } else {
            showDialog(z61Var2);
        }
    }

    public final void yb(long j) {
        st1 st1Var;
        vh7 messageObject;
        int r7;
        int abs;
        int i = -1;
        if (this.E0 != null && (st1Var = this.G0) != null && st1Var.y < 0) {
            int i2 = 0;
            if (this.b7[0] && st1Var.K0() == 0) {
                this.K7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.E0.getChildAt(childCount);
                this.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && (childAt instanceof wf2) && (messageObject = ((wf2) childAt).getMessageObject()) != null && messageObject.f2() == j && (abs = Math.abs((r7 = r7(childAt)))) < i3) {
                    i = messageObject.i1();
                    i2 = r7;
                    i3 = abs;
                }
            }
            this.K7 = i;
            this.L7 = i2;
            return;
        }
        this.K7 = -1;
    }

    public final boolean yc() {
        eu1 eu1Var = this.e0;
        if (eu1Var != null && eu1Var.getVisibility() == 0) {
            SharedPreferences g1 = kq7.g1();
            if (!g1.getBoolean("gifhint", false)) {
                g1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.x2 == null) {
                    if (!this.y5) {
                        eu1 eu1Var2 = this.e0;
                        if (eu1Var2 != null) {
                            eu1Var2.b0();
                            q57.e0(eu1Var2.U).Z0(true, true, false, 0);
                            j12 j12Var = eu1Var2.Y0;
                            j12Var.J(false, false);
                            j12Var.O(false, false);
                            j12Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        ew1 ew1Var = this.q1;
                        int indexOfChild = ew1Var.indexOfChild(this.Y);
                        if (indexOfChild != -1) {
                            eu1 eu1Var3 = this.e0;
                            eu1Var3.b0();
                            q57.e0(eu1Var3.U).Z0(true, true, false, 0);
                            j12 j12Var2 = eu1Var3.Y0;
                            j12Var2.J(false, false);
                            j12Var2.O(false, false);
                            j12Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.P2 = view;
                            view.setBackgroundResource(2131232705);
                            int i = indexOfChild + 1;
                            ew1Var.addView(this.P2, i, tzg.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            ns5 D4 = D4(310.0f, 3, i, false);
                            this.x2 = D4;
                            D4.d = 2300L;
                            D4.v(qo6.M0(2131743717, null));
                            this.P2.setAlpha(0.0f);
                            this.P2.animate().alpha(1.0f).setDuration(300L).start();
                            View emojiButton = this.e0.getEmojiButton();
                            if (emojiButton != null) {
                                this.x2.A(emojiButton, true);
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void yd(boolean z) {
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
        if ((!u8() || this.B4) && this.e3 != null) {
            if (!this.l6) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (this.a5.size() > 1 && !this.b3) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (this.e3.getTag() != null) {
                objArr2 = 1;
            } else {
                objArr2 = null;
            }
            if (this.d3.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.c3.getTag() != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (objArr == null && !this.Lc && !this.b3) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.Lc && !this.b3) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.Lc && !this.b3) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (objArr2 == objArr && z3 == z7 && z4 == z5) {
                z8 = false;
            } else {
                AnimatorSet animatorSet = this.f3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f3 = null;
                }
                if (z2) {
                    if (objArr != null) {
                        this.e3.setVisibility(0);
                    } else if (z5) {
                        this.c3.setVisibility(0);
                    }
                    if (z7) {
                        this.d3.setVisibility(0);
                        this.d3.setAlpha(0.0f);
                        this.d3.setScaleX(0.4f);
                        this.d3.setScaleY(0.4f);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.f3 = animatorSet2;
                    ImageView imageView = this.e3;
                    Property property = View.ALPHA;
                    if (z6) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, property, f10);
                    ImageView imageView2 = this.e3;
                    Property property2 = View.SCALE_X;
                    if (z6) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.4f;
                    }
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property2, f11);
                    ImageView imageView3 = this.e3;
                    Property property3 = View.SCALE_Y;
                    if (z6) {
                        f12 = 1.0f;
                    } else {
                        f12 = 0.4f;
                    }
                    z8 = false;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView3, property3, f12);
                    ImageView imageView4 = this.c3;
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    num = 1;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView4, property, f13);
                    ImageView imageView5 = this.c3;
                    if (z5) {
                        f14 = 1.0f;
                    } else {
                        f14 = 0.4f;
                    }
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(imageView5, property2, f14);
                    ImageView imageView6 = this.c3;
                    if (z5) {
                        f15 = 1.0f;
                    } else {
                        f15 = 0.4f;
                    }
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(imageView6, property3, f15);
                    RadialProgressView radialProgressView = this.d3;
                    if (!z7) {
                        f16 = 0.0f;
                    } else {
                        f16 = 1.0f;
                    }
                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(radialProgressView, property, f16);
                    RadialProgressView radialProgressView2 = this.d3;
                    if (!z7) {
                        f17 = 0.4f;
                    } else {
                        f17 = 1.0f;
                    }
                    ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(radialProgressView2, property2, f17);
                    RadialProgressView radialProgressView3 = this.d3;
                    if (!z7) {
                        f18 = 0.4f;
                    } else {
                        f18 = 1.0f;
                    }
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(radialProgressView3, property3, f18));
                    this.f3.setInterpolator(d93.h);
                    this.f3.setDuration(360L);
                    this.f3.addListener(new as1(this, z5, z6, z7));
                    this.f3.start();
                } else {
                    num = 1;
                    z8 = false;
                    ImageView imageView7 = this.c3;
                    if (z5) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    imageView7.setAlpha(f);
                    ImageView imageView8 = this.c3;
                    if (z5) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.4f;
                    }
                    imageView8.setScaleX(f2);
                    ImageView imageView9 = this.c3;
                    if (z5) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.4f;
                    }
                    imageView9.setScaleY(f3);
                    ImageView imageView10 = this.c3;
                    if (z5) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView10.setVisibility(i);
                    ImageView imageView11 = this.e3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    imageView11.setAlpha(f4);
                    ImageView imageView12 = this.e3;
                    if (z6) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.4f;
                    }
                    imageView12.setScaleX(f5);
                    ImageView imageView13 = this.e3;
                    if (z6) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.4f;
                    }
                    imageView13.setScaleY(f6);
                    ImageView imageView14 = this.e3;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    imageView14.setVisibility(i2);
                    RadialProgressView radialProgressView4 = this.d3;
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    radialProgressView4.setAlpha(f7);
                    RadialProgressView radialProgressView5 = this.d3;
                    if (z7) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.4f;
                    }
                    radialProgressView5.setScaleX(f8);
                    RadialProgressView radialProgressView6 = this.d3;
                    if (z7) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.4f;
                    }
                    radialProgressView6.setScaleY(f9);
                    RadialProgressView radialProgressView7 = this.d3;
                    if (z7) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    radialProgressView7.setVisibility(i3);
                }
                ImageView imageView15 = this.c3;
                if (z5) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                imageView15.setTag(num2);
                ImageView imageView16 = this.e3;
                if (objArr != null) {
                    num3 = num;
                } else {
                    num3 = null;
                }
                imageView16.setTag(num3);
                RadialProgressView radialProgressView8 = this.d3;
                if (z7) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                radialProgressView8.setTag(num4);
            }
            if (this.S2 != null) {
                if (u8() && !this.B4) {
                    boolean z9 = z8;
                    this.S2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.S2.c((this.a5.size() - 1) - Collections.binarySearch(this.a5, Integer.valueOf(this.e5), Comparator$CC.reverseOrder()), this.a5.size(), z2);
            }
        }
    }

    @Override
    public final boolean z() {
        eu1 eu1Var = this.e0;
        if (eu1Var != null && eu1Var.b1()) {
            return true;
        }
        return false;
    }

    public final void z5(Runnable runnable, hl hlVar, boolean z) {
        if (hlVar != null && z) {
            fy0 fy0Var = new fy0(this, hlVar, runnable, (byte) 26);
            sgb u = sgb.u(this.currentAccount, hlVar.a);
            if (!u.e) {
                u.n(fy0Var, true, true);
                return;
            } else {
                fy0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void z6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.z6(int, java.lang.Object[]):void");
    }

    public final int z7(int i) {
        SparseIntArray sparseIntArray = this.o5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = ae;
            ae = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void z8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLMethod tLMethod) {
        int i;
        boolean z5;
        this.Db = false;
        boolean z6 = true;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.Eb = false;
            }
            if (tL_error != null) {
                dl.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
            }
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                getMessagesController().q4(updates.users, false);
                getMessagesController().j4(updates.chats, false);
            }
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
            if (O0 != null) {
                if (z2 && !z3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                O0.in_news = z5;
                if (z3) {
                    O0.left = true;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(O0);
                getMessagesStorage().r1(null, arrayList, true, true);
                this.e = O0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(e38.Q, Long.valueOf(j));
            getMessagesController().o5(null);
            getNotificationCenter().k(e38.r, new Object[0]);
            e38 notificationCenter = getNotificationCenter();
            int i2 = kq7.A5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && h8() && !isFinishing()) {
                this.Fb = true;
                ro1 ro1Var = this.Jb;
                an.r(ro1Var);
                an.i3(ro1Var, 3000L);
            }
            if (!isFinishing()) {
                if (z4) {
                    i = 2131752458;
                } else if (z3) {
                    i = 2131752238;
                } else if (z2) {
                    i = 2131752239;
                } else {
                    i = 2131752460;
                }
                nc(i);
            }
        }
        if (this.I0 != null) {
            lc(false, true);
            if (!this.Fb && !this.Ib) {
                z6 = false;
            }
            fd(z6);
            this.Ib = false;
        }
    }

    public final void z9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.vh7 r11, defpackage.wf2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.z9(java.lang.String, android.text.style.CharacterStyle, vh7, wf2, int, int):void");
    }

    public final void za(final CharacterStyle characterStyle, final String str, boolean z, final wf2 wf2Var, final vh7 vh7Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (wf2Var != null) {
                    wf2Var.v3(-1);
                }
                String substring = str.substring(1);
                ws1 ka = ka(wf2Var, characterStyle);
                TLObject g2 = getMessagesController().g2(substring);
                kp1 kp1Var = new kp1(this, ka, wf2Var, substring, characterStyle);
                ?? tLMethod = new TLMethod();
                tLMethod.username = substring;
                ka.b = new qo1(this, getConnectionsManager().sendRequest(tLMethod, new dq0(this, g2, kp1Var, substring, ka, (byte) 4)), (byte) 7);
                ka.d();
                return;
            } else if (characterStyle == null) {
                d01 d01Var = new d01(1, (krd) this.Na, (Context) getParentActivity(), false);
                d01Var.D();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    d01Var.R = an.h0(i2, false, false);
                    d01Var.S = false;
                } else {
                    d01Var.R = g31.d(str, true);
                    d01Var.S = false;
                    d01Var.T = true;
                }
                CharSequence[] charSequenceArr = (i8() || !(vh7Var == null || (message = vh7Var.k) == null || !message.noforwards)) ? new CharSequence[]{qo6.M0(2131747382, null)} : new CharSequence[]{qo6.M0(2131747382, null), qo6.M0(2131751690, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        rx1.this.z9(str, characterStyle, vh7Var, wf2Var, i2, i3);
                    }
                };
                d01Var.O = charSequenceArr;
                d01Var.N = onClickListener;
                d01Var.J0 = new n1(wf2Var, (byte) 12);
                showDialog(d01Var);
                return;
            } else {
                if (wf2Var != null) {
                    wf2Var.v3(-1);
                }
                s6(wf2Var, vh7Var, characterStyle, str);
                return;
            }
        }
        ja(vh7Var, false, false);
        String c = g31.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!yg2.O(lowerCase, this.e) && !zfe.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().O3(lowerCase, this, 0, ka(wf2Var, characterStyle));
                    return;
                } else {
                    Za(0, str, characterStyle, wf2Var, false);
                    return;
                }
            }
            kt1 kt1Var = this.t1;
            if (kt1Var != null) {
                kt1Var.e(false, false);
            } else {
                ec();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Za(0, str, characterStyle, wf2Var, false);
        } else {
            int i3 = this.k4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new wq5(str, this.resourceProvider));
                    return;
                } else {
                    Da(str, false);
                    return;
                }
            }
            this.w9.m(str);
            if (this.k4 != 7) {
                finishFragment();
            }
        }
    }

    public final void zb() {
        int i;
        int i2;
        pt1 pt1Var = this.E0;
        if (pt1Var != null && this.G0 != null) {
            for (int childCount = pt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.E0.getChildAt(childCount);
                this.E0.getClass();
                i2 = RecyclerView.U(childAt);
                if (i2 >= 0 && a4g.d(childAt)) {
                    i = r7(childAt);
                    break;
                }
            }
        }
        i = 0;
        i2 = -1;
        if (i2 >= 0) {
            this.G0.g1(i2, i);
        }
    }

    public final void zc() {
        TLRPC.ChatFull chatFull = this.y8;
        if (chatFull != null && !this.N5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                an.i3(new b10(this, (byte) 6), 1000L);
            }
        }
    }

    public final void zd(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx1.zd(int, boolean):void");
    }

    @Override
    public final void Y() {
    }

    public void va(boolean z) {
    }
}
