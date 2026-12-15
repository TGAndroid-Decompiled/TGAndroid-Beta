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
public class gw1 extends e implements nv7, im3, jj6, x42, r02, bp4, hx5, pb4 {
    public static int Pd = 22;
    public static float Qd = 1.4f;
    public static int Rd = 10;
    public static Pattern Sd;
    public static Pattern Td;
    public static Pattern Ud;
    public static final int[] Vd = {rv7.x, rv7.y, rv7.z, rv7.A, rv7.b0, rv7.E0, rv7.v0, rv7.Y0, rv7.g1, rv7.V1, rv7.F, rv7.s, rv7.W, rv7.G0, rv7.H0, rv7.E4, rv7.j3, rv7.u4, rv7.K};
    public static boolean Wd = false;
    public static final Rect Xd = new Rect();
    public es1 A0;
    public int A1;
    public um5 A2;
    public boolean A3;
    public int A4;
    public va7 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public boolean A9;
    public dg2 Aa;
    public String Ab;
    public String Ac;
    public float Ad;
    public gs1 B0;
    public int B1;
    public um5 B2;
    public boolean B3;
    public int B4;
    public va7 B5;
    public int B6;
    public int B7;
    public boolean B8;
    public float B9;
    public g7a Ba;
    public boolean Bb;
    public u11 Bc;
    public float Bd;
    public hs1 C0;
    public e41 C1;
    public um5 C2;
    public boolean C3;
    public int C4;
    public ab7 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public float C9;
    public boolean Ca;
    public final on1 Cb;
    public boolean Cc;
    public final on0 Cd;
    public pu1 D0;
    public ht1 D1;
    public um5 D2;
    public TLRPC.User D3;
    public cn1 D4;
    public vv1 D5;
    public int D6;
    public boolean D7;
    public String D8;
    public VelocityTracker D9;
    public vg2 Da;
    public ab7 Db;
    public xz Dc;
    public final on0 Dd;
    public sr1 E;
    public bt1 E0;
    public ts1 E1;
    public yd2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public ab7 E8;
    public boolean E9;
    public ew1 Ea;
    public boolean Eb;
    public boolean Ec;
    public final on0 Ed;
    public final qh9 F;
    public boolean F0;
    public rs1 F1;
    public int F2;
    public xd9 F3;
    public final ArrayList F4;
    public ab7 F5;
    public final ArrayList F6;
    public int F7;
    public ab7 F8;
    public boolean F9;
    public gw1 Fa;
    public boolean Fb;
    public boolean Fc;
    public final on0 Fd;
    public final qh9 G;
    public fd6 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public int G8;
    public zt1 G9;
    public ew1 Ga;
    public int Gb;
    public final RectF Gc;
    public final on0 Gd;
    public final st3 H;
    public TextView H0;
    public boolean H1;
    public um5 H2;
    public boolean H3;
    public boolean H4;
    public ab7 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public w02 Ha;
    public int Hb;
    public de Hc;
    public final on0 Hd;
    public final int I;
    public ny0 I0;
    public fl5 I1;
    public um5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public on1 I7;
    public boolean I8;
    public float I9;
    public final ie2 Ia;
    public int Ib;
    public long Ic;
    public final on0 Id;
    public final m55 J;
    public RadialProgressView J0;
    public de J1;
    public um5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public String J8;
    public ps1 J9;
    public TLRPC.TL_channels_sendAsPeers Ja;
    public boolean Jb;
    public final on1 Jc;
    public final yvf Jd;
    public final m55 K;
    public int K0;
    public um5 K1;
    public hxc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public zs1 K8;
    public yd2 K9;
    public TL_account.resolvedBusinessChatLinks Ka;
    public c01 Kb;
    public int Kc;
    public final Rect Kd;
    public tm0 L;
    public int L0;
    public um5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final to6 L6;
    public boolean L7;
    public yd2 L8;
    public qn4 L9;
    public boolean La;
    public ge4 Lb;
    public boolean Lc;
    public final List Ld;
    public tm0 M;
    public int M0;
    public um5 M1;
    public tt1 M2;
    public int M3;
    public ab7 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public gy M8;
    public boolean M9;
    public boolean Ma;
    public o9d Mb;
    public Pattern Mc;
    public boolean Md;
    public final n55 N;
    public int N0;
    public um5 N1;
    public n91 N2;
    public UndoView N3;
    public int N4;
    public boolean N5;
    public final SparseArray N6;
    public int N7;
    public TextureView N8;
    public boolean N9;
    public float Na;
    public boolean Nb;
    public ab7 Nc;
    public rp8 Nd;
    public tm0 O;
    public int O0;
    public um5 O1;
    public bn8 O2;
    public st1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final to6 O6;
    public int O7;
    public boolean O8;
    public ValueAnimator O9;
    public final lt0 Oa;
    public int Ob;
    public fn1 Oc;
    public final Rect Od;
    public de P;
    public Drawable P0;
    public um5 P1;
    public boolean P2;
    public e41 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final to6 P6;
    public int P7;
    private Path P8;
    public ValueAnimator P9;
    public final lt1 Pa;
    public int Pb;
    public ArrayList Pc;
    public boolean Q;
    public Drawable Q0;
    public fu1 Q1;
    public final mf0[] Q2;
    public boolean Q3;
    public on1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final on1 Q8;
    public boolean Q9;
    public int Qa;
    public boolean Qb;
    public final vj2 Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final fw1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public final h55 R8;
    public float R9;
    public int Ra;
    public boolean Rb;
    public final qw1 Rc;
    public ls1 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final vva[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public int S7;
    public tm0 S8;
    public float S9;
    public on1 Sa;
    public to6 Sb;
    public boolean Sc;
    public zs1 T;
    public int T0;
    public ii1 T1;
    public final uv1[] T2;
    public c64 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public boolean T7;
    public Bitmap T8;
    public int T9;
    public boolean Ta;
    public to6 Tb;
    public boolean Tc;
    public ac2 U;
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
    public boolean Ub;
    public boolean Uc;
    public View V;
    public final Set V0;
    public xz V1;
    public int V2;
    public ab7 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Paint V8;
    public float V9;
    public long Va;
    public boolean Vb;
    public long Vc;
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
    public int Wa;
    public Paint Wb;
    public boolean Wc;
    public FrameLayout X;
    public boolean X0;
    public os1 X1;
    public boolean X2;
    public ab7 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public Paint X8;
    public boolean X9;
    public int Xa;
    public long Xb;
    public boolean Xc;
    public final y5d Y;
    public um5 Y0;
    public o51 Y1;
    public ImageView Y2;
    public ab7 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public final Paint Y8;
    public boolean Y9;
    public et1 Ya;
    public nt1 Yb;
    public boolean Yc;
    public q02 Z;
    public um5 Z0;
    public m7 Z1;
    public RadialProgressView Z2;
    public kd Z3;
    public int Z4;
    public ArrayList Z5;
    public boolean Z6;
    public boolean Z7;
    public float Z8;
    public int Z9;
    public gt1 Za;
    public boolean Zb;
    public boolean Zc;
    public int a;
    public ws1 a0;
    public um5 a1;
    public TextView a2;
    public ImageView a3;
    public cv a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public long aa;
    public boolean ab;
    public boolean ac;
    public boolean ad;
    public boolean b;
    public xs1 b0;
    public d12 b1;
    public boolean b2;
    public AnimatorSet b3;
    public pj7 b4;
    public int b5;
    public vw4 b6;
    public int b7;
    public boolean b8;
    public View b9;
    public float ba;
    public float bb;
    public boolean bc;
    public TextView bd;
    public boolean c;
    public kd c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public z02 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public ab7 c8;
    public float c9;
    public float ca;
    public int cb;
    public ArrayList cc;
    public boolean cd;
    public boolean d;
    public int d0;
    public at1 d1;
    public TextView d2;
    public jq1 d3;
    public int d4;
    public int d5;
    public oo1 d6;
    public long d7;
    public ab7 d8;
    public float d9;
    public TLRPC.Document da;
    public int db;
    public ValueAnimator dc;
    public boolean dd;
    public TLRPC.Chat e;
    public r7 e0;
    public hw1 e1;
    public it1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public int e8;
    public Integer e9;
    public boolean ea;
    public v37 eb;
    public boolean ec;
    public dz ed;
    public TLRPC.User f;
    public jt2 f0;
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
    public ValueAnimator fb;
    public Boolean fc;
    public int fd;
    public r6 g0;
    public LinearLayout g1;
    public rbc g2;
    public zs1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public boolean g8;
    public boolean g9;
    public long ga;
    public float gb;
    public boolean gc;
    public TLRPC.DraftMessage gd;
    public TLRPC.EncryptedChat h;
    public r7 h0;
    public zb2 h1;
    public g51 h2;
    public ImageView h3;
    public int h4;
    public AnimatorSet h5;
    public long h6;
    public final Paint h7;
    public long h8;
    public AnimatorSet h9;
    public int ha;
    public rt1 hb;
    public final int[] hc;
    public boolean hd;
    public r7 i0;
    public er1 i1;
    public fd6 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public String i8;
    public o8 i9;
    public int ia;
    public final au1 ib;
    public yd2 ic;
    public ValueAnimator id;
    public t7 j0;
    public fa9 j1;
    public ImageView j2;
    public jo j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public Integer j8;
    public boolean j9;
    public int ja;
    public final gu1 jb;
    public yd2 jc;
    public gr1 jd;
    public t7 k0;
    public b61 k1;
    public wp0 k2;
    public jo k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final y97 k7;
    public byte[] k8;
    public int k9;
    public int ka;
    public ArrayList kb;
    public int kc;
    public boolean kd;
    public t7 l0;
    public gtc l1;
    public TextView l2;
    public jo l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final z97 l7;
    public int l8;
    public int l9;
    public boolean la;
    public final sq1 lb;
    public boolean lc;
    public int ld;
    public t7 m0;
    public uu1 m1;
    public qs1 m2;
    public ns1 m3;
    public ab7 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public int m8;
    public c8[] m9;
    public boolean ma;
    public final yq1 mb;
    public int mc;
    public int md;
    public boolean n;
    public sac n0;
    public ca2 n1;
    public FrameLayout n2;
    public ms1 n3;
    public ab7 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public xz n8;
    public c8 n9;
    public boolean na;
    public final qr1 nb;
    public HashMap nc;
    public int nd;
    public r7 o0;
    public final ArrayList o1;
    public qs1 o2;
    public lm1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public String o8;
    public final us1 o9;
    public ba7 oa;
    public final rv1 ob;
    public on1 oc;
    public int od;
    public t7 p0;
    public yr1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public ze2 p8;
    public qu1 p9;
    public float pa;
    public final on1 pb;
    public byte pc;
    public int pd;
    public r6 q0;
    public jo q1;
    public TextView q2;
    public r q3;
    public ab7 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public ct1 q9;
    public float qa;
    public final on1 qb;
    public de qc;
    public boolean qd;
    public long r;
    public boolean r0;
    public bp1 r1;
    public qo4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public boolean r8;
    public int r9;
    public hf2 ra;
    public boolean rb;
    public int rc;
    public long rd;
    public final HashMap s;
    public RadialProgressView s0;
    public bpb s1;
    public wcb s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.ChatFull s8;
    public int s9;
    public Animator sa;
    public boolean sb;
    public int sc;
    public TLRPC.TL_messages_discussionMessage sd;
    public r7 t0;
    public r7 t1;
    public um5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public TLRPC.UserFull t8;
    public int t9;
    public boolean ta;
    public long tb;
    public boolean tc;
    public TLRPC.messages_Messages td;
    public r7 u0;
    public r7 u1;
    public um5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public ab7 u5;
    public int u6;
    public final Matrix u7;
    public y19 u8;
    public boolean u9;
    public boolean ua;
    public e10 ub;
    public boolean uc;
    public boolean ud;
    public r7 v0;
    public r7 v1;
    public um5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public ab7 v5;
    public int v6;
    public LinearGradient v7;
    public p19 v8;
    public boolean v9;
    public gw1 va;
    public e41 vb;
    public boolean vc;
    public xv1 vd;
    public final zy w;
    public r7 w0;
    public r7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public va7 w5;
    public int w6;
    public boolean w7;
    public final to6 w8;
    public vu1 w9;
    public float wa;
    public boolean wb;
    public int wc;
    public qv1 wd;
    public sr1 x;
    public ClippingImageView x0;
    public se2 x1;
    public um5 x2;
    public float x3;
    public boolean x4;
    public eb7 x5;
    public int x6;
    public boolean x7;
    public String x8;
    public View x9;
    public AnimatorSet xa;
    public boolean xb;
    public int xc;
    public g5b xd;
    public sr1 y;
    public lxb y0;
    public c12 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public pd7 y5;
    public int y6;
    public byte y7;
    public long y8;
    public boolean y9;
    public final jq1 ya;
    public boolean yb;
    public int yc;
    public boolean yd;
    public akd z0;
    public boolean z1;
    public um5 z2;
    public boolean z3;
    public boolean z4;
    public ab7 z5;
    public final ArrayList z6;
    public boolean z7;
    public String z8;
    public boolean z9;
    public la9 za;
    public String zb;
    public CharacterStyle zc;
    public boolean zd;

    public gw1(Bundle bundle) {
        super(bundle);
        tm0 tm0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new zy(this, new on1(this, (byte) 4), (byte) 1);
        qh9 qh9Var = new qh9(0, false);
        this.F = qh9Var;
        qh9 qh9Var2 = new qh9(0, false);
        this.G = qh9Var2;
        this.Y = new y5d();
        this.K0 = cyb.Bi;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new mf0[2];
        this.R2 = new fw1[2];
        this.S2 = new vva[2];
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
        this.L6 = new to6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new to6();
        this.P6 = new to6();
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
        this.k7 = new y97();
        this.l7 = new z97(0, false, false, new zd(this, (byte) 2));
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
        this.w8 = new to6();
        this.Q8 = new on1(this, (byte) 5);
        h55 h55Var = new h55();
        this.R8 = h55Var;
        this.S8 = new tm0(h55Var, h55Var, h55Var);
        this.Y8 = new Paint(1);
        this.Z8 = 0.0f;
        this.c9 = 1.0f;
        this.d9 = 0.0f;
        this.j9 = true;
        this.o9 = new us1(this);
        this.M9 = true;
        this.ya = new jq1(this, (byte) 1);
        this.Ia = new ie2(this);
        this.Oa = new lt0(this, (byte) 2);
        this.Pa = new lt1(this);
        this.Ra = -1;
        this.ib = new au1(this);
        this.jb = new gu1(this);
        this.lb = new sq1(this);
        this.mb = new yq1(this);
        this.nb = new qr1(this);
        this.ob = new rv1(this);
        this.pb = new on1(this, (byte) 12);
        this.qb = new on1(this, (byte) 15);
        this.Cb = new on1(this, (byte) 17);
        this.Hb = Integer.MIN_VALUE;
        this.hc = new int[2];
        this.Gc = new RectF();
        this.Jc = new on1(this, (byte) 18);
        this.Qc = new vj2((byte) 10);
        this.Rc = new Object();
        this.kd = false;
        f73 f73Var = f73.h;
        this.Cd = new on0(0, this, f73Var, 320L, false);
        this.Dd = new on0(1, this, f73Var, 520L, false);
        this.Ed = new on0(2, this, f73Var, 520L, false);
        this.Fd = new on0(3, this, f73Var, 320L, false);
        this.Gd = new on0(4, this, f73Var, 320L, false);
        this.Hd = new on0(5, this, f73Var, 320L, false);
        this.Id = new on0(6, this, f73Var, 320L, false);
        this.Jd = new yvf(new on1(this, (byte) 22));
        Rect rect = new Rect();
        this.Kd = rect;
        this.Ld = Collections.singletonList(rect);
        this.Od = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && goa.f()) {
            st3 st3Var = new st3(false);
            this.H = st3Var;
            this.I = Math.max(0, bm.M(48.0f) - Math.min(bm.n, bm.m));
            m55 m55Var = new m55(obj);
            this.K = m55Var;
            m55Var.d = st3Var;
            m55Var.e = -3;
            m55Var.f = obj;
            tm0 tm0Var2 = new tm0(m55Var, m55Var, m55Var);
            this.M = tm0Var2;
            tm0Var2.k = true;
            if (ye6.e(262144)) {
                m55 m55Var2 = new m55(obj);
                this.J = m55Var2;
                m55Var2.d = st3Var;
                m55Var2.e = -2;
                m55Var2.f = obj;
                tm0Var = new tm0(m55Var2, m55Var2, m55Var2);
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
        tm0Var3.g = qh9Var;
        tm0Var.g = qh9Var;
        this.M.g = qh9Var;
        this.S8.g = new qh9(0, false);
        this.O.f = qh9Var2;
        this.L.f = qh9Var2;
        this.M.f = qh9Var2;
        this.S8.f = qh9Var2;
    }

    public static void D6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, hi6.M0(2131746082, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, hi6.M0(2131744822, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(hi6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new dic(bm.q1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(hi6.M0(2131748061, null));
            spannableStringBuilder3.setSpan(new dic(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || bm.Y0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(hi6.M0(2131743993, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new wwb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(hi6.M0(2131743447, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new wwb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, hi6.M0(2131751703, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, hi6.M0(2131750544, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, hi6.M0(2131745979, null));
    }

    public static int F2(gw1 gw1Var) {
        return gw1Var.currentAccount;
    }

    public static int H3(gw1 gw1Var) {
        return gw1Var.currentAccount;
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

    public static void Mb(float f, int i, View view) {
        ab7 ab7Var;
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.ub = i;
            if (yd2Var.tb != f) {
                yd2Var.tb = f;
                if (!yd2Var.L5.isEmpty() || (yd2Var.j2() && (ab7Var = yd2Var.T5) != null && ab7Var.T5())) {
                    yd2Var.invalidate();
                }
            }
        } else if (view instanceof lm1) {
            ((lm1) view).g0(f, i);
        } else if (view instanceof dd2) {
            dd2 dd2Var = (dd2) view;
            if (dd2Var.e != f) {
                dd2Var.invalidate();
            }
            dd2Var.e = f;
            dd2Var.f = i;
        } else if (view instanceof mlc) {
            mlc mlcVar = (mlc) view;
            if (Math.abs(mlcVar.O - f) > 0.01f || i != mlcVar.P) {
                mlcVar.invalidate();
            }
            mlcVar.P = i;
            mlcVar.O = f;
        } else if (view instanceof xp0) {
            xp0 xp0Var = (xp0) view;
            xp0Var.d = i;
            xp0Var.e = f;
        }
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

    public static boolean P7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList U5(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            pga pgaVar = (pga) arrayList.get(i);
            String str = pgaVar.c;
            if (str == null) {
                if (pgaVar.a != null) {
                    try {
                        File r0 = bm.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(pgaVar.a);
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
                        bg4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = bm.O0(str2);
                tu6 tu6Var = new tu6(0, str2, ((Integer) O0.first).intValue(), pgaVar.o, 0, 0);
                tu6Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    tu6Var.a = charSequence;
                }
                arrayList2.add(tu6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence V6(ab7 ab7Var, va7 va7Var, int[] iArr) {
        if (ab7Var != null) {
            String E1 = lj7.s1(ab7Var.K1).E1(ab7Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (ab7Var.V4() && !adc.o(ab7Var)) {
                return ab7Var.j2();
            }
            CharSequence charSequence = ab7Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (va7Var != null) {
                ArrayList arrayList = va7Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    ab7 ab7Var2 = (ab7) arrayList.get(i);
                    CharSequence charSequence3 = ab7Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = ab7Var2.f1();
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

    public static SpannableStringBuilder X6(long j, ab7 ab7Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long a1 = ab7Var.a1();
            int i = ab7Var.K1;
            if (j != a1) {
                int i2 = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(a1));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) by2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = lj7.s1(i).M0(Long.valueOf(-a1))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = lj7.s1(ab7Var.K1).E1(ab7Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = ab7Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(ab7Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Y5(Activity activity, yxb yxbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(bm.M(48.0f));
        frameLayout.setPadding(bm.M(14.0f), bm.M(4.0f), bm.M(14.0f), bm.M(4.0f));
        ac acVar = new ac(activity, (byte) 17);
        int i2 = 3;
        acVar.setMaxLines(3);
        acVar.setGravity(3);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        ezb.X(acVar, cyb.y8, yxbVar);
        acVar.setTextSize(1, i);
        acVar.setMaxWidth(bm.M(170.0f));
        acVar.setText(charSequence);
        if (hi6.a0) {
            i2 = 5;
        }
        frameLayout.addView(acVar, h3f.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static gw1 ca(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new gw1(bundle);
    }

    public static gw1 da(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new gw1(bundle);
    }

    public static int x2(gw1 gw1Var) {
        return gw1Var.currentAccount;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void A4() {
        if (getParentLayout() == null) {
            return;
        }
        oe0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Xa, this.Wa);
    }

    public final void A5() {
        int i;
        float f = this.Id.e;
        fl5 fl5Var = this.I1;
        int i2 = 8;
        if (fl5Var != null) {
            fl5Var.setAlpha(f);
            fl5 fl5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            fl5Var2.setVisibility(i);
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

    public final void A6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        ab7 ab7Var = this.H5;
        if (ab7Var != null && (message = ab7Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void A7(boolean z) {
        ac(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void A8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new km(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(hi6.M0(2131747838, null));
        }
    }

    public final void A9() {
        this.Da = null;
        this.A0.setOnInterceptTouchListener(null);
        Gb(this.m1, true);
        hh2.e(this.currentAccount).a.clear();
    }

    public final void Aa(s06 s06Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) s06Var.H;
        se2 se2Var = new se2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new u37(this, s06Var, (byte) 12), getResourceProvider());
        se2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(se2Var.f);
        s06Var.G0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final bh2 Ab(ab7 ab7Var) {
        if (ab7Var != null && !ab7Var.P3() && ab7Var.m4() && ab7Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(ab7Var.f1(), this.l6);
            ab7Var.I0 = true;
            if (ab7Var.Q3() || (!ab7Var.h4() && !ab7Var.U4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ab7Var);
                cd(arrayList, true);
            }
            return new bh2(this, T, ab7Var, (byte) 14);
        }
        return null;
    }

    public final void Ac(float f) {
        View view = this.x9;
        if (view instanceof yd2) {
            ((yd2) view).setSlidingOffset(f);
        } else if (view instanceof li2) {
            ((li2) view).setWalletSlidingOffset(f);
        }
    }

    public final void Ad(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Ad(boolean):void");
    }

    public final void B4(ab7 ab7Var, boolean z) {
        C4(ab7Var, z, true);
    }

    public final void B5() {
        if (this.m1 == null) {
            return;
        }
        this.Ad = J4(false);
        this.Bd = J4(true);
        this.U.setInputBubbleHeight(this.Ad);
        fd();
        Nc();
        x5();
        u5();
        z5();
        y5();
    }

    public final sac B6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            sac sacVar = new sac(getParentActivity(), this.currentAccount, a(), this.Ga, new kt1(this));
            this.n0 = sacVar;
            this.m1.addView(sacVar, h3f.c(-1.0f, -1));
        }
        sac sacVar2 = this.n0;
        if (sacVar2 != null) {
            if (Z7()) {
                c = d7();
            } else {
                c = c();
            }
            sacVar2.setCurrentTopic(c);
            sac sacVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            sacVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void B7(boolean z) {
        if (this.m3.getTag() != null && !this.s3) {
            if (!this.y3 || this.u3) {
                this.m3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.v3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.v3.playTogether(ObjectAnimator.ofFloat(this.m3, View.ALPHA, 0.0f));
                    this.v3.addListener(new hr1(this, (byte) 5));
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

    public final qe2 B8(Context context) {
        se2 se2Var = new se2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new as1(this), getResourceProvider());
        this.x1 = se2Var;
        se2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void B9() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = lj7.s1(this.currentAccount).Z3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = o21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    om1 om1Var = new om1(this, (byte) 12);
                    om1 om1Var2 = new om1(this, (byte) 13);
                    Pattern pattern = dk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String y2 = bm.y2(null, 2131624039);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new sj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(iqb.e(bm.M(320.0f), bm.M(127.17949f), y2)));
                    frameLayout.addView(view, h3f.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    de deVar = alertDialog$Builder.a;
                    deVar.W = frameLayout;
                    deVar.M0 = 0.3974359f;
                    deVar.S = hi6.M0(2131749302, null);
                    deVar.U = bm.V2(hi6.M0(2131749303, null));
                    alertDialog$Builder.j(hi6.M0(2131749304, null), om1Var);
                    alertDialog$Builder.g(hi6.M0(2131752564, null), om1Var2);
                    showDialog(deVar);
                }
            }
        }
    }

    public final void Ba(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.p1.e(true, false);
            } else if (getMessagesController().n2(j)) {
                showDialog(new ir2(this, -j, null, null));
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
            e g0 = zs0.g0(this.currentAccount, j);
            if (g0 != null) {
                presentFragment(g0);
                return;
            }
            Bundle k = d37.k(j, "user_id");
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

    public final nn1 Bb(ab7 ab7Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (ab7Var != null && !ab7Var.P3() && ab7Var.m4()) {
            TLRPC.Message message = ab7Var.k;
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
                        getMessagesController().x3(this.l6, i2, ab7Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.l6, ab7Var.f1(), null, i2, 0L, z2);
                    return null;
                }
                return new nn1(this, ab7Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Bc(ab7 ab7Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (ab7Var != null && getParentActivity() != null) {
            dg2 dg2Var = this.Aa;
            if (dg2Var != null && dg2Var.d()) {
                this.Aa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.r(true);
                    this.a0.O1();
                }
            }
            TLRPC.Message message = ab7Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                tp9 tp9Var = new tp9(richMessage);
                tp9Var.K = this;
                tp9Var.r = ab7Var;
                presentFragment(tp9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            Zb(true, null, ab7Var, null, null, true, 0, null, false, 0L, null, true);
            Oc(false);
            if (!z) {
                Y4();
            } else {
                this.y5 = pd7.b(ab7Var.k.suggested_post);
            }
            this.a0.F1(false, false, true);
            hd(0, true);
            Hd(false);
            if (!z && !ab7Var.r1 && !ab7.c4(ab7Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = ab7Var.f1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new fo1(this, (byte) 1));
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

    public final void Bd() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        r7 r7Var = this.w0;
        if (r7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && bf2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    public final void C4(defpackage.ab7 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.C4(ab7, boolean, boolean):void");
    }

    public final void C5() {
        int i;
        gw1 gw1Var = this.Fa;
        if (gw1Var != null) {
            gw1Var.C5();
        }
        int M = bm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m + ((int) p7(bm.M(7.0f)));
        ht1 ht1Var = this.D1;
        if (ht1Var != null) {
            i = bm.M(ht1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = bm.M(T6() * 43.0f) + M + i;
        int M3 = bm.M(60.0f) + ((int) this.w.d());
        cv cvVar = this.a4;
        if (cvVar != null) {
            cvVar.setPadding(0, M2, 0, M3);
        }
        fl5 fl5Var = this.I1;
        if (fl5Var != null) {
            fl5Var.e.setPadding(0, M2, 0, M3);
            fl5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        kd kdVar = this.Z3;
        if (kdVar != null) {
            q02 q02Var = (q02) kdVar.b;
            q02Var.setFadeZoneTop(M2);
            q02Var.setFadeZoneBottom(M3);
        }
        qo4 qo4Var = this.r2;
        if (qo4Var != null) {
            qo4Var.setTranslationY(M2);
        }
        wcb wcbVar = this.s2;
        if (wcbVar != null) {
            wcbVar.a.setTranslationY(((M2 - M3) / 2.0f) + bm.M(32.0f));
        }
    }

    public final void C6() {
        cb7 cb7Var;
        pd7 pd7Var = this.y5;
        if (pd7Var != null) {
            ec(pd7Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            fc(true, webPage, false);
            return;
        }
        vv1 vv1Var = this.D5;
        ab7 ab7Var = this.F5;
        if (vv1Var != null) {
            dc(ab7Var, vv1Var);
        } else if (ab7Var != null && ab7Var != this.m4) {
            cc(ab7Var);
        } else {
            eb7 eb7Var = this.x5;
            if (eb7Var != null && (cb7Var = eb7Var.b) != null) {
                bc(cb7Var.e);
                return;
            }
            ab7 ab7Var2 = this.H5;
            if (ab7Var2 != null) {
                Zb(true, null, ab7Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                fc(false, null, true);
            }
        }
    }

    public final void C7(boolean z) {
        if (this.n3.getTag() != null && !this.t3) {
            if (!this.z3 || this.u3) {
                this.n3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 0.0f);
                    this.w3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.w3.addUpdateListener(new zm1(this, (byte) 0));
                    this.w3.addListener(new hr1(this, (byte) 7));
                    this.w3.setStartDelay(this.p3);
                    this.w3.start();
                } else {
                    ValueAnimator valueAnimator = this.w3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.w3 = null;
                    }
                    this.x3 = 0.0f;
                    Uc();
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final void C8() {
        if (lj7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            zd(true);
            bm.g3(new xz(this, (byte) 13), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                m41.z(this, 4, 0, this.Ga).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void C9(TLRPC.TL_game tL_game, ab7 ab7Var, String str, long j) {
        nc(tL_game, ab7Var, str, false, j);
        SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Ca(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = qga.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Ga);
            ArrayList arrayList = new ArrayList();
            tu6 tu6Var = new tu6(0, str, 0, true, 0, 0);
            tu6Var.a = charSequence;
            arrayList.add(tu6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().A(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new bu1(this, q, arrayList), this);
            return;
        }
        E6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        ab7 ab7Var = this.F5;
        ab7 ab7Var2 = this.m4;
        qga.a0(0, 0, j, 0L, 0L, i7(), accountInstance, this.D5, ab7Var, ab7Var2, this.H5, this.y5, W6(), null, null, str, null, null, null, null, true, false, false);
        D4();
    }

    public final void Cb(int i, ArrayList arrayList, boolean z) {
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
                    bg4.g(e, true);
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
                    String p = MediaController.p(-1L, uri, "file");
                    if (p == null) {
                        Tb();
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
        F6();
        qga.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, W6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        A7(false);
    }

    public final void Cc() {
        qn4 qn4Var = this.L9;
        if (qn4Var != null && !qn4Var.c) {
            qn4Var.c(false);
            try {
                this.L9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Cd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        yr1 yr1Var = this.p1;
        if (yr1Var != null && (tL_forumTopic = this.r4) != null) {
            yr1Var.setTitle(tL_forumTopic.title);
        }
        Dd();
    }

    @Override
    public final mwa D() {
        return this.m1;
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
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.X1(null, null, null);
            }
        }
        A7(false);
        if (this.g4 == 0) {
            getMediaDataController().F(this.l6, this.s4, true);
        }
    }

    public final void D5() {
        int i;
        float f = (1.0f - this.Gd.e) * (1.0f - this.Ed.e);
        this.y1.setTranslationX((1.0f - f) * bm.M(80.0f));
        this.y1.setAlpha(f);
        c12 c12Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        c12Var.setVisibility(i);
    }

    public final void D7(boolean z) {
        if (!z) {
            um5 um5Var = this.B2;
            if (um5Var != null) {
                um5Var.f(true);
            }
            um5 um5Var2 = this.v2;
            if (um5Var2 != null) {
                um5Var2.f(true);
            }
            um5 um5Var3 = this.x2;
            if (um5Var3 != null) {
                um5Var3.f(true);
            }
        }
        um5 um5Var4 = this.A2;
        if (um5Var4 != null) {
            um5Var4.f(true);
        }
        um5 um5Var5 = this.z2;
        if (um5Var5 != null) {
            um5Var5.f(true);
        }
        um5 um5Var6 = this.I2;
        if (um5Var6 != null) {
            um5Var6.f(true);
        }
        um5 um5Var7 = this.J2;
        if (um5Var7 != null) {
            um5Var7.f(true);
        }
        um5 um5Var8 = this.C2;
        if (um5Var8 != null) {
            um5Var8.f(true);
        }
        um5 um5Var9 = this.D2;
        if (um5Var9 != null) {
            um5Var9.f(true);
        }
        hxc hxcVar = this.K2;
        if (hxcVar != null) {
            hxcVar.f(true);
        }
        um5 um5Var10 = this.Y0;
        if (um5Var10 != null) {
            um5Var10.f(true);
        }
        um5 um5Var11 = this.a1;
        if (um5Var11 != null) {
            um5Var11.f(true);
        }
        um5 um5Var12 = this.Z0;
        if (um5Var12 != null) {
            um5Var12.f(true);
        }
    }

    public final void D8() {
        if (this.m3.getAlpha() != 0.0f && !this.actionBar.C() && !Y7()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.m3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            i8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void D9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Da() {
        this.g6 = true;
        this.fragmentBeginToShow = true;
        this.xa = null;
        this.m1.invalidate();
        this.m1.setSkipBackgroundDrawing(false);
        this.ua = false;
        this.fragmentView.setAlpha(1.0f);
        this.p1.setTranslationY(0.0f);
        this.p1.getAvatarImageView().setScaleX(1.0f);
        this.p1.getAvatarImageView().setScaleY(1.0f);
        this.p1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Db(ab7 ab7Var, yd2 yd2Var, int i, boolean z) {
        boolean z2;
        va7 r7 = r7(ab7Var);
        boolean z3 = false;
        if (r7 != null) {
            ArrayList arrayList = r7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((ab7) arrayList.get(i2)).f1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    r7 = null;
                    break;
                }
            }
        }
        if (r7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        yd2Var.setDrawSelectionBackground(z2);
        if (r7 == null) {
            z3 = true;
        }
        yd2Var.q3(true, z3, z);
    }

    public final void Dc() {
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

    public final void Dd() {
        yr1 yr1Var;
        yr1 yr1Var2;
        if (rlc.w(this.f) && (yr1Var2 = this.p1) != null) {
            yr1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (yr1Var = this.p1) != null) {
            yr1Var.getAvatarImageView().setVisibility(0);
            os4.p(this.p1.getAvatarImageView(), this.r4, true, true, this.Ga);
        }
    }

    @Override
    public final void E(float f, int i) {
        if (i == 2 && f == 0.0f) {
            rp8 rp8Var = this.Nd;
            if (rp8Var != null) {
                this.m1.removeView(rp8Var);
                this.Nd = null;
            }
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.n1();
            }
        }
    }

    public final void E4(ab7 ab7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
        String M0 = hi6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(hi6.M0(2131747473, null), null);
        if (ab7Var.D == 3) {
            deVar.U = hi6.M0(2131747824, null);
        } else {
            deVar.U = hi6.a0("NoHandleAppInstalled", null, 2131747851, ab7Var.F0().mime_type);
        }
        showDialog(deVar);
    }

    public final void E5() {
        gw1 gw1Var = this.Fa;
        if (gw1Var != null) {
            gw1Var.E5();
        }
        float f = 0.0f;
        if (!this.rb) {
            f = bm.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float p7 = p7(bm.M(7.0f)) + f;
        if (this.g2 != null) {
            p7 += q7(nbc.a);
        }
        if (this.D1 != null) {
            p7 += bm.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((T6() * bm.M(43.0f)) + p7));
    }

    public final void E6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            ab7 ab7Var = this.H5;
            if (!isEmpty) {
                ab7Var.y1 = charSequence;
                ab7Var.z1 = arrayList;
            } else if (ab7Var.H3()) {
                ab7 ab7Var2 = this.H5;
                ab7Var2.y1 = "";
                ab7Var2.z1 = new ArrayList();
            } else {
                ws1 ws1Var = this.a0;
                if (ws1Var != null) {
                    this.H5.y1 = ws1Var.getFieldText();
                    ab7 ab7Var3 = this.H5;
                    if (ab7Var3.y1 == null && !TextUtils.isEmpty(ab7Var3.k.message)) {
                        this.H5.y1 = "";
                    }
                }
            }
        }
    }

    public final void E7() {
        ValueAnimator valueAnimator = this.dc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        lm1 lm1Var = this.o3;
        if (lm1Var != null && lm1Var.getTag() != null) {
            this.o3.setTag(null);
            lm1 lm1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new vm1(this, lm1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, lm1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.dc = ofFloat;
            ofFloat.start();
        }
    }

    public final void E8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        qga.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, W6(), 0L, i7(), this.y5);
    }

    public final void E9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        ew1 ew1Var = this.Ga;
        int i4 = zb2.N;
        vy0 vy0Var = new vy0(1, (yxb) ew1Var, (Context) parentActivity, false);
        vy0Var.I(cyb.b5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624079, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i5 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.u0(i5, ew1Var));
        azb M2 = ezb.M(i5);
        imageView.setBackground(H);
        ezb.j(imageView, H, M2, null, ew1Var);
        linearLayout.addView((View) imageView, h3f.t(80, 80, 1, 0, 16, 0, 16));
        boolean N3 = lj7.s1(i3).N3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i6 = cyb.d5;
        ezb.X(textView, i6, ew1Var);
        textView.setTextSize(1, 20.0f);
        if (N3) {
            i = 2131746680;
        } else {
            i = 2131746681;
        }
        textView.setText(hi6.M0(i, null));
        linearLayout.addView(textView, h3f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        ezb.X(textView2, i6, ew1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = rlc.k(lj7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (N3) {
            i2 = 2131746678;
        } else {
            i2 = 2131746679;
        }
        ps9.q(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, h3f.t(-1, -2, 1, 12, 9, 12, 19));
        if (!N3) {
            it8 it8Var = new it8(ew1Var, parentActivity, true);
            it8Var.setOnClickListener(new lh(vy0Var, (byte) 4));
            it8Var.c(hi6.M0(2131746682, null), false, false);
            linearLayout.addView(it8Var, h3f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        vy0Var.N = linearLayout;
        vy0Var.show();
    }

    public final void Ea(long j, boolean z) {
        if (this.g2 != null && rlc.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        h6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new cp1(this, j, z), new gp0(this, j, (byte) 2));
        this.D0.J(false);
    }

    public final void Eb(SpannableStringBuilder spannableStringBuilder, String str) {
        boolean z;
        float f;
        String str2 = this.zb;
        if (str2 != null && !str2.equals(str) && this.E0.isAttachedToWindow() && this.E0.getMeasuredWidth() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Ab = this.zb;
        this.zb = str;
        bt1 bt1Var = this.E0;
        if (z) {
            f73 f73Var = f73.h;
            bt1Var.O = (short) 320;
            bt1Var.P = f73Var;
            bt1Var.Q = 12.0f;
            bt1Var.setRollChangedWords(!"add_chats".equals(str));
            bt1 bt1Var2 = this.E0;
            if ("add_chats".equals(this.Ab)) {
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

    public final void Ec(int i) {
        int i2;
        boolean z;
        if (!this.rb && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                ab7 ab7Var = (ab7) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(ab7Var.f1(), null) == null && sparseArrayArr[1].get(ab7Var.f1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (ab7) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (ab7) sparseArrayArr[1].valueAt(i4));
                }
                dg9 dg9Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!dg9Var.c2) {
                    dg9Var.l2 = new int[2];
                    dg9Var.v1(dg9Var, true);
                    dg9Var.g2 = obj;
                    dg9Var.c2 = true;
                    dg9Var.f2 = i;
                    dg9Var.e2 = i;
                }
            }
        }
    }

    public final void Ed() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.m0 == null) {
            return;
        }
        int i2 = 0;
        if (h8() && !this.r0 && ((aVar = this.actionBar) == null || !aVar.C())) {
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
        vd();
    }

    @Override
    public final List F() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (bf2.T(this.e)) {
            arrayList.add(new ap4(hi6.M0(2131751571, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = hi6.M0(2131751568, null);
                } else {
                    M0 = hi6.M0(2131751569, null);
                }
            } else {
                M0 = hi6.M0(2131751570, null);
            }
            arrayList.add(new ap4(hi6.a0(null, null, 2131751567, M0), new oo1(this, (byte) 7)));
            arrayList.add(new ap4(hi6.M0(2131751566, null), new oo1(this, (byte) 8)));
        }
        if (this.f == null) {
            arrayList.add(new ap4(hi6.M0(2131751576, null)));
            arrayList.add(new ap4(hi6.M0(2131751575, null), 0.0f, 255.0f, new pn("", (byte) 6)));
            arrayList.add(new ap4(hi6.M0(2131751574, null), 1.0f, 10.0f, new c30(this)));
        }
        return arrayList;
    }

    public final void F4() {
        long j;
        hf2 hf2Var = this.ra;
        if (hf2Var != null) {
            if (this.x4) {
                if (hf2Var.I != null) {
                    if (getParentLayout() != null) {
                        oe0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Xa, this.Wa);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.ra.I;
                    long j2 = this.l6;
                    int i = this.Wa;
                    int i2 = this.Xa;
                    if (getParentLayout() != null) {
                        oe0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.ra.a);
                    bundle.putInt("dialog_filter_id", this.ra.b);
                    bundle.putBoolean("pulled", true);
                    gw1 g = os4.g(this, -this.l6, this.ra.I, 0, bundle);
                    g.ta = true;
                    Wd = true;
                    presentFragment(g, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = hf2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                A4();
                hf2 hf2Var2 = this.ra;
                TLRPC.Chat chat3 = hf2Var2.H;
                long j4 = hf2Var2.a0;
                int i3 = hf2Var2.a;
                int i4 = hf2Var2.b;
                if (getParentLayout() != null) {
                    oe0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.ra.H;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.ra.a);
                bundle2.putInt("dialog_filter_id", this.ra.b);
                bundle2.putBoolean("pulled", true);
                lj7.s1(this.currentAccount).Z3.edit().remove("diditem" + this.ra.a0).apply();
                gw1 gw1Var = new gw1(bundle2);
                ArrayList arrayList = this.cc;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.cc;
                    gw1Var.cc = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                gw1Var.ta = true;
                Wd = true;
                presentFragment(gw1Var, true);
            }
        }
    }

    public final void F5() {
        if (this.b1 != null) {
            this.b1.setPadding(bm.M(7.0f) + ((int) ((1.0f - T6()) * (1.0f - this.Gd.e) * l7())), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        }
    }

    public final void F6() {
        CharSequence charSequence;
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            charSequence = ws1Var.getFieldText();
        } else {
            charSequence = null;
        }
        E6(charSequence, null);
    }

    public final boolean F7(boolean z) {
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

    public final void F8(int i, View view) {
        bn bnVar;
        TLRPC.User user;
        char c;
        zs1 zs1Var;
        zs1 zs1Var2;
        if (i != 0) {
            w77 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.x1(i3, i4, this.X1.getAdapter().G + "@" + bf2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.x1(i3, i4, o40.l(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof ca9) {
                if (!getUserConfig().p()) {
                    showDialog(new rt8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                ca9 ca9Var = (ca9) J;
                dk.X(this.currentAccount, this.l6, Math.max(1, ca9Var.a()), new y0(this, ca9Var, (byte) 19));
            } else {
                wa7 wa7Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !p5(view)) {
                        if (view instanceof rcb) {
                            wa7Var = ((rcb) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        dk.X(this.currentAccount, a(), 1, new qv0(this, tL_document, ab7.U(tL_document), this.X1.getAdapter().L(i2), wa7Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (zs1Var2 = this.g3) != null && zs1Var2.getVisibility() == 0) {
                        sb(chat, null);
                        return;
                    }
                    String K = bf2.K(chat, false);
                    if (K != null) {
                        this.a0.x1(i3, i4, io4.x("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (zs1Var = this.g3) != null && zs1Var.getVisibility() == 0) {
                        sb(null, user2);
                    } else if (rlc.p(user2) != null) {
                        this.a0.x1(i3, i4, "@" + rlc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(io4.o(rlc.k(user2, false), " "));
                        spannableString.setSpan(new nic(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.x1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof t77) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        t77 t77Var = (t77) J;
                        oga b = oga.b(t77Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = W6();
                        b.Z = t77Var.b;
                        b.T = i7();
                        b.V = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        A7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            dk.I(getParentActivity(), this.l6, new q11(this, (String) J, (byte) 12), this.Ga);
                            return;
                        } else if (!p5(view)) {
                            dk.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 20));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.a0.x1(i3, i4, J + " ", false);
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
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
                                    String M0 = hi6.M0(2131745230, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    if (c == 1) {
                                        deVar.U = hi6.M0(2131750426, null);
                                    } else {
                                        deVar.U = hi6.M0(2131748824, null);
                                    }
                                    alertDialog$Builder.g(hi6.M0(2131747473, null), null);
                                    showDialog(deVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.X1.getAdapter().S);
                                this.kb = arrayList;
                                PhotoViewer.r0().T1(null, this, this.Ga);
                                PhotoViewer.r0().o1(arrayList, this.X1.getAdapter().M(i2), 3, false, this.lb, this);
                                return;
                            }
                            dk.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 21));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    hk1 hk1Var = new hk1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 6);
                    if (this.gc) {
                        hk1Var.run();
                    } else {
                        f8d.a(getParentActivity(), new y0(this, hk1Var, (byte) 24), null);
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
                            presentFragment(new gw1(bundle));
                        }
                    }
                } else if (J instanceof ly6) {
                    String str = ((ly6) J).a;
                    ws1 ws1Var = this.a0;
                    ws1Var.a0();
                    ws1Var.V0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.a0.x1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                bg4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = qm.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(ab7.U(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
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

    public final void F9(long j) {
        if (d7b.v(this.currentAccount, false).m().amount < j) {
            new y8b(getParentActivity(), getResourceProvider(), j, 13, si3.s(a()), new oo1(this, (byte) 6), a()).show();
        } else {
            new z8b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Fa() {
        if (this.V4.size() != 1 || this.n4 == null || ((Integer) this.V4.get(0)).intValue() != this.n4.f1()) {
            return false;
        }
        return true;
    }

    public final void Fb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Ga != null && this.Ea == null) {
            jzb c = jzb.c(chatTheme);
            hh2 e = hh2.e(this.currentAccount);
            e.q(this.l6, jzb.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                e24 g = e.g(c);
                if (g == null) {
                    g = new e24(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                e24 e24Var = g;
                ew1 ew1Var = this.Ga;
                TLRPC.WallPaper wallPaper = ew1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ew1Var.r(e24Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                om1 om1Var = new om1(this, (byte) 21);
                String str = c.b;
                if (c.b()) {
                    om1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    e24 e24Var2 = (e24) e.e.get(str);
                    if (e24Var2 != null) {
                        e24Var2.k();
                        om1Var.onComplete(e24Var2);
                    } else {
                        om1Var.onComplete(null);
                    }
                } else {
                    e.o(new fh2(c, om1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            ew1 ew1Var2 = this.Ga;
            e24 e24Var3 = ew1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            ew1Var2.r(e24Var3, c2, z, null, false);
        }
    }

    public final void Fc() {
        bm.e0(this.A0, new va((byte) 2, this, O7()));
    }

    public final void Fd() {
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
    public final boolean G() {
        return false;
    }

    public final void G4(boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.G4(boolean, boolean):void");
    }

    public final void G5() {
        float f = this.V9;
        ht1 ht1Var = this.D1;
        if (ht1Var != null) {
            ht1Var.setTranslationY(f);
            f += bm.M(35.0f) * this.D1.F;
        }
        ts1 ts1Var = this.E1;
        if (ts1Var != null) {
            ts1Var.setTranslationY(f);
        }
        float T6 = (T6() * bm.M(43.0f)) + f;
        rbc rbcVar = this.g2;
        nbc nbcVar = nbc.a;
        if (rbcVar != null) {
            rbcVar.setSideMenuBackgroundMarginTop((T6() * p7(bm.M(7.0f))) + T6);
            float q7 = q7(nbcVar);
            float a = gwe.a(this.Gd.e);
            float T62 = T6();
            T6 += gwe.a(Math.min(m4f.a(gwe.a(a), 0.0f, 1.0f), m4f.a(gwe.a(T62), 0.0f, 1.0f))) * q7;
        }
        d12 d12Var = this.b1;
        if (d12Var != null) {
            d12Var.setTranslationY((T6 - bm.M(5.0f)) - (T6() * q7(nbcVar)));
        }
    }

    public final void G6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.s8 != null && !bf2.r0(chat) && !this.e.creator) {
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
        nt1 nt1Var = this.Yb;
        if (nt1Var == null) {
            return;
        }
        this.Yb = null;
        nt1Var.b();
        if (nt1Var.getReactionsWindow() != null && nt1Var.getReactionsWindow().a != null) {
            nt1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        nt1Var.animate().alpha(0.01f).translationY(-bm.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new hk1(this, nt1Var, (byte) 18)).setDuration(180L).start();
    }

    public final void G8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof ab7) {
                ra((ab7) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                ab7 ab7Var = (ab7) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Ib(false, true, false);
                py6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                od(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                bm.f3(new nn1(this, ab7Var, (byte) 1));
            }
        } else {
            py6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                ab7 ab7Var2 = (ab7) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(rv7.J0, Integer.valueOf(i2), Integer.valueOf(ab7Var2.f1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(ab7.B0(ab7Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            mc(false);
        }
    }

    public final void G9(long j) {
        if (d7b.v(this.currentAccount, false).m().amount < j) {
            new y8b(getParentActivity(), getResourceProvider(), j, 13, si3.s(a()), new oo1(this, (byte) 6), a()).show();
        } else {
            new z8b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ga() {
        yd2 yd2Var;
        this.Ed.a(false, true);
        rp8 rp8Var = this.Nd;
        if (rp8Var != null && (yd2Var = rp8Var.n) != null && yd2Var.getDelegate() != null) {
            rp8Var.n.getDelegate().D1(rp8Var.n, false);
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.F1(true, true, false);
            this.a0.t7 = null;
        }
    }

    public final void Gb(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Gb(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.A0 && view != this.m1) {
            view.setEnabled(z);
        }
    }

    public final void Gc(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            vy0 C = dk.C(this.l6, c(), this.Ga, this);
            boolean U7 = U7();
            C.g0 = U7;
            C.h = U7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            m41.z(this, 4, 0, this.Ga).j();
        }
    }

    public final void Gd(ymc ymcVar) {
        int i;
        int i2;
        es1 es1Var = this.A0;
        if (es1Var != null) {
            if (!this.R4 && this.c8 != null) {
                int childCount = es1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof yd2) {
                        ab7 messageObject = ((yd2) childAt).getMessageObject();
                        ab7 ab7Var = this.c8;
                        if (messageObject == ab7Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(ab7Var) >= 0) {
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
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt2;
                    ab7 messageObject2 = yd2Var.getMessageObject();
                    if (((Boolean) ymcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        yd2Var.B3(messageObject2, yd2Var.getCurrentMessagesGroup(), yd2Var.L2(), yd2Var.M2(), yd2Var.C2(), yd2Var.G2());
                        pu1 pu1Var = this.D0;
                        this.A0.getClass();
                        pu1Var.L(RecyclerView.T(yd2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    public final boolean H4() {
        if (!bf2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!rlc.w(user) || !user.bot_forum_sidebar) {
                if (!rlc.w(this.f) && !bf2.a(this.e)) {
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
        ab7 ab7Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            to6 to6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                ab7 ab7Var2 = (ab7) sparseArray.valueAt(i3);
                if (ab7Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(ab7Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = ab7Var2.C.k.fwd_from) != null && ab7.C1(messageFwdHeader.saved_from_peer) == this.l6 && (i = ab7Var2.C.k.fwd_from.channel_post) != 0 && (ab7Var = (ab7) this.G6[i2].get(i)) != null && (messageReplies = ab7Var.k.replies) != null) {
                        messageReplies.replies++;
                        ab7Var.k1 = true;
                        TLRPC.Message message = ab7Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (ab7.C1(ab7Var.k.replies.recent_repliers.get(i4)) == ab7.C1(peer)) {
                                ab7Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        ab7Var.k.replies.recent_repliers.add(i2, peer);
                        if (!ab7Var2.P3()) {
                            ab7Var.k.replies.max_id = ab7Var2.f1();
                        }
                        zl7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int f1 = ab7Var.f1();
                        TLRPC.MessageReplies messageReplies2 = ab7Var.k.replies;
                        messagesStorage.a.b(new wj7(messagesStorage, f1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (ab7Var.B2()) {
                            va7 va7Var = (va7) this.P6.f(ab7Var.d1());
                            if (va7Var != null) {
                                ArrayList arrayList4 = va7Var.d;
                                if (to6Var == null) {
                                    to6Var = new to6();
                                }
                                to6Var.k(va7Var.a, va7Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((ab7) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(ab7Var)) >= 0) {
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
                if (to6Var != null) {
                    int m = to6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        va7 va7Var2 = (va7) to6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((ab7) o40.h(1, va7Var2.d));
                        if (indexOf2 >= 0) {
                            pu1 pu1Var = this.D0;
                            if (!pu1Var.O) {
                                pu1Var.m(indexOf2 + pu1Var.K, va7Var2.d.size());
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

    public final void H6(defpackage.ab7 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.H6(ab7, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void H7() {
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

    public final void H8(boolean[] zArr, Context context) {
        ab7 ab7Var;
        ab7 ab7Var2 = this.F5;
        if (ab7Var2 == null || !ab7.e3(ab7Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.pc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                pd7 pd7Var = this.y5;
                if (pd7Var == null) {
                    pd7Var = pd7.a();
                }
                new od7(context, i, j, pd7Var, this, getResourceProvider(), 0, new pm1(this, (byte) 2)).show();
            } else if (b == 1 && (ab7Var = this.H5) != null) {
                if (ab7Var.t5() && !z) {
                    pd7 pd7Var2 = this.y5;
                    if (pd7Var2 == null) {
                        pd7Var2 = pd7.a();
                    }
                    vc(pd7Var2);
                } else if (this.H5.t() && this.G5 == 0) {
                    if (this.Y1 == null) {
                        R5();
                    }
                    this.Y1.U0(-1, this.H5);
                    ja();
                } else {
                    k(this.H5.f1(), 0, true, 0, true, 0);
                }
            } else if (this.x5 != null) {
                if (b == 2) {
                    if (!si3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = goa.a;
                        SharedPreferences.Editor edit = lj7.e1().edit();
                        goa.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        oa(0);
                        return;
                    }
                    ab7 ab7Var3 = this.F5;
                    if (ab7Var3 != null) {
                        k(ab7Var3.f1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = goa.a;
                    SharedPreferences.Editor edit2 = lj7.e1().edit();
                    goa.O = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    oa(1);
                } else if (b == 4) {
                    oa(2);
                }
            }
        }
    }

    public final void H9(String str) {
        Uri parse = Uri.parse(str);
        yh5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ha(yd2 yd2Var) {
        rp8 rp8Var;
        if (this.Ed.f && (rp8Var = this.Nd) != null && rp8Var.n == yd2Var) {
            Editable text = rp8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().n4.V.f()) {
                qga B = qga.B(this.currentAccount);
                ab7 messageObject = yd2Var.getMessageObject();
                tp8 attachedMedia = this.Nd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia n1 = ab7.n1(messageObject);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = ab7.B0(messageObject.k);
                        messageObject.f1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) n1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof xp8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((xp8) attachedMedia).c);
                            qga.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof dq8) {
                            dq8 dq8Var = (dq8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) dq8Var.b, null, null, null, false, false, dq8Var.c);
                        } else if (attachedMedia instanceof aq8) {
                            tL_inputPollAnswer.input_media = j3c.h(((aq8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof yp8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((yp8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ga();
                return;
            }
            bm.C3(this.Nd.a);
        }
    }

    public final void Hb(boolean z) {
        Ib(z, false, true);
    }

    public final void Hc(r7 r7Var, boolean z) {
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

    public final void Hd(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Hd(boolean):void");
    }

    @Override
    public final void I(final tu6 tu6Var, final xoc xocVar, final boolean z, final int i, final boolean z2, long j) {
        if (tu6Var == null) {
            return;
        }
        this.Dd.a(false, true);
        ab7 ab7Var = this.H5;
        if (ab7Var != null && ab7Var.t5() && !bf2.z(this.currentAccount, 24, ab7.B0(this.H5.k))) {
            pd7 pd7Var = this.y5;
            if (pd7Var == null) {
                pd7Var = pd7.b(this.H5.k.suggested_post);
            }
            if (!d7b.R(this.currentAccount, pd7Var.a)) {
                vc(pd7Var);
                return;
            }
        }
        if (xocVar != null && xocVar.s) {
            on1 on1Var = new on1(this, (byte) 16);
            this.I7 = on1Var;
            bm.g3(on1Var, 3000L);
        }
        E6(tu6Var.a, tu6Var.n);
        dk.Y(this.currentAccount, a(), 1, new xmc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                gw1 gw1Var = gw1.this;
                ab7 ab7Var2 = gw1Var.H5;
                tu6 tu6Var2 = tu6Var;
                xoc xocVar2 = xocVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (ab7Var2 != null && ab7Var2.t5()) {
                    pd7 pd7Var2 = gw1Var.y5;
                    if (pd7Var2 == null) {
                        pd7Var2 = pd7.b(gw1Var.H5.k.suggested_post);
                    }
                    pd7 pd7Var3 = pd7Var2;
                    if (tu6Var2.b) {
                        k5 accountInstance = gw1Var.getAccountInstance();
                        String str = tu6Var2.I;
                        String str2 = tu6Var2.g;
                        TLRPC.Photo photo = tu6Var2.e;
                        long j2 = gw1Var.l6;
                        ab7 ab7Var3 = gw1Var.H5;
                        ab7 ab7Var4 = gw1Var.m4;
                        vv1 vv1Var = gw1Var.D5;
                        ArrayList arrayList = tu6Var2.n;
                        int i3 = tu6Var2.x;
                        boolean z5 = tu6Var2.M;
                        CharSequence charSequence = tu6Var2.a;
                        qga.a0(i3, i2, j2, tu6Var2.y, l.longValue(), gw1Var.i7(), accountInstance, vv1Var, ab7Var3, ab7Var4, null, pd7Var3, gw1Var.W6(), xocVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (tu6Var2.h != null) {
                        qga.Y(gw1Var.getAccountInstance(), tu6Var2.h, tu6Var2.c, null, gw1Var.l6, gw1Var.H5, gw1Var.m4, gw1Var.D5, tu6Var2.n, tu6Var2.r, null, tu6Var2.x, null, xocVar2, z3, i2, z4, tu6Var2.a, gw1Var.W6(), tu6Var2.y, l.longValue(), gw1Var.i7(), pd7Var3);
                    } else if (tu6Var2.I != null) {
                        qga.Y(gw1Var.getAccountInstance(), tu6Var2.I, tu6Var2.c, null, gw1Var.l6, gw1Var.H5, gw1Var.m4, gw1Var.D5, tu6Var2.n, tu6Var2.r, null, tu6Var2.x, null, xocVar2, z3, i2, z4, tu6Var2.a, gw1Var.W6(), tu6Var2.y, l.longValue(), gw1Var.i7(), pd7Var3);
                    }
                } else if (tu6Var2.b) {
                    k5 accountInstance2 = gw1Var.getAccountInstance();
                    String str3 = tu6Var2.I;
                    String str4 = tu6Var2.g;
                    TLRPC.Photo photo2 = tu6Var2.e;
                    long j3 = gw1Var.l6;
                    ab7 ab7Var5 = gw1Var.F5;
                    ab7 ab7Var6 = gw1Var.m4;
                    vv1 vv1Var2 = gw1Var.D5;
                    ArrayList arrayList2 = tu6Var2.n;
                    int i4 = tu6Var2.x;
                    ab7 ab7Var7 = gw1Var.H5;
                    boolean z6 = tu6Var2.M;
                    CharSequence charSequence2 = tu6Var2.a;
                    qga.a0(i4, i2, j3, tu6Var2.y, l.longValue(), gw1Var.i7(), accountInstance2, vv1Var2, ab7Var5, ab7Var6, ab7Var7, gw1Var.y5, gw1Var.W6(), xocVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (tu6Var2.h != null) {
                    qga.Y(gw1Var.getAccountInstance(), tu6Var2.h, tu6Var2.c, null, gw1Var.l6, gw1Var.F5, gw1Var.m4, gw1Var.D5, tu6Var2.n, tu6Var2.r, null, tu6Var2.x, gw1Var.H5, xocVar2, z3, i2, z4, tu6Var2.a, gw1Var.W6(), tu6Var2.y, l.longValue(), gw1Var.i7(), gw1Var.y5);
                } else if (tu6Var2.I != null) {
                    qga.Y(gw1Var.getAccountInstance(), tu6Var2.I, tu6Var2.c, null, gw1Var.l6, gw1Var.F5, gw1Var.m4, gw1Var.D5, tu6Var2.n, tu6Var2.r, null, tu6Var2.x, gw1Var.H5, xocVar2, z3, i2, z4, tu6Var2.a, gw1Var.W6(), tu6Var2.y, l.longValue(), gw1Var.i7(), gw1Var.y5);
                }
                gw1Var.D4();
            }
        }, j);
    }

    public final int I4(int i) {
        ab7 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View a1 = this.A0.a1(i);
            if (a1 == null) {
                break;
            }
            if (a1 instanceof yd2) {
                yd2 yd2Var = (yd2) a1;
                messageObject = yd2Var.getMessageObject();
                i2 = yd2Var.getAdditionalPaddingHeight();
            } else if (a1 instanceof lm1) {
                messageObject = ((lm1) a1).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long d1 = messageObject.d1();
                boolean P3 = messageObject.P3();
                if (j != 0 && j != d1) {
                    break;
                }
                height = Math.min(height, a1.getTop());
                i3 = Math.max(i3, a1.getBottom() - i2);
                if (!P3) {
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

    public final void I5(boolean z) {
        boolean z2;
        Va();
        if (this.Eb) {
            this.Eb = false;
            this.Fb = false;
            hs1 hs1Var = this.C0;
            if (hs1Var != null) {
                hs1Var.G = true;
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
            rc(z2);
        }
        es1 es1Var = this.A0;
        if (es1Var != null) {
            es1Var.setEmptyView(null);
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
            ab7 ab7Var = (ab7) arrayList3.get(i12);
            Integer num = ab7Var.b3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = ab7Var.D;
                if (i16 == 0) {
                    int b6 = ab7Var.b6();
                    if ((ab7.o1(ab7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (ab7.o1(ab7Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = bm.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = b6 + i11;
                    if (ab7Var.f4()) {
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
                                    i6 = bm.M(30.0f) + ab7Var.b6();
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
                                    ArrayList arrayList8 = ab7Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) ab7Var.p0.get(z2 ? 1 : 0);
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
                                    TLRPC.Document F0 = ab7Var.F0();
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
                                    ab7Var.b3 = Integer.valueOf(i6);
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
                        ab7Var.b3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                ab7Var.b3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (ab7Var.s4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (ab7Var.C2()) {
                if (!hashSet.contains(Long.valueOf(ab7Var.d1()))) {
                    hashSet.add(Long.valueOf(ab7Var.d1()));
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
            ab7 ab7Var2 = (ab7) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (ab7Var2.C2()) {
                if (!hashSet.contains(Long.valueOf(ab7Var2.d1()))) {
                    hashSet.add(Long.valueOf(ab7Var2.d1()));
                }
                if (ab7Var2.s4() && !ab7Var2.C2() && ab7Var2 != this.c8) {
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
                        if (Math.abs(i24 - indexOf) > this.Kc + 1 && Math.abs(i25 - i3) > this.Kc + 1 && Math.abs(i26 - (i15 + i30)) > bm.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Kc + 1 && Math.abs(i28 - i3) > this.Kc + 1 && Math.abs(i27 - i15) > bm.q.y)) {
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
            if (ab7Var2.s4()) {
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
            ab7 ab7Var3 = (ab7) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!ab7Var3.C2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(ab7Var3.d1()))) {
                hashSet.add(Long.valueOf(ab7Var3.d1()));
                i32++;
            }
            if (!ab7Var3.s4() && !ab7Var3.C2() && ab7Var3 != this.c8) {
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
                    if (Math.abs(i39 - i34) >= this.Kc + 1 && Math.abs(i40 - i32) >= this.Kc + 1 && Math.abs(i41 - (intValue3 + i33)) > bm.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Kc + 1 && Math.abs(i38 - i32) >= this.Kc + 1 && Math.abs(i37 - i33) > bm.q.y)) {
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
        boolean z;
        od(0, 0, -1);
        getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
        if (TextUtils.isEmpty(this.I3) && this.F3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.H3 = z;
        this.r0 = z;
        Oc(false);
        rd();
    }

    public final void I8() {
        ab7 ab7Var;
        ab7 ab7Var2;
        cb7 cb7Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.pc;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            eb7 eb7Var = this.x5;
            if (eb7Var != null) {
                eb7Var.f(null, null, this.l6, null);
            }
            C6();
        } else if (b == 3) {
            eb7 eb7Var2 = this.x5;
            if (eb7Var2 != null && !eb7Var2.c() && (cb7Var = this.x5.b) != null && (arrayList = cb7Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    ab7 ab7Var3 = (ab7) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = ab7.B0(ab7Var3.k);
                        j = ab7Var3.a1();
                    } else if (j != ab7Var3.a1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
                de deVar = alertDialog$Builder.a;
                deVar.G0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = hi6.a0("CancelForwardPrivate", null, 2131752558, hi6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), by2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = hi6.a0("CancelForwardChat", null, 2131752559, hi6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                deVar.U = bm.V2(a0);
                deVar.S = hi6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(hi6.M0(2131752557, null), new om1(this, (byte) 0));
                alertDialog$Builder.g(hi6.M0(2131744977, null), new om1(this, (byte) 1));
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    ezb.X(textView, cyb.k7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            eb7 eb7Var3 = this.x5;
            if (eb7Var3 != null) {
                int i2 = this.currentAccount;
                ab7 ab7Var4 = this.F5;
                if (ab7Var4 == this.m4) {
                    ab7Var2 = null;
                } else {
                    ab7Var2 = ab7Var4;
                }
                eb7Var3.e(i2, null, null, ab7Var2, this.D5, this.H5);
            }
            ws1 ws1Var = this.a0;
            ws1Var.M3 = null;
            ws1Var.N3 = false;
            A6();
            C6();
        } else {
            if (bf2.c0(this.e) && !this.x4 && (ab7Var = this.F5) != null) {
                long c2 = ab7.c2(this.currentAccount, ab7Var.k, true, false);
                if (c2 != 0) {
                    getMediaDataController().F(this.l6, c2, false);
                }
            }
            Zb(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void I9(s06 s06Var) {
        if (this.Nc == null) {
            return;
        }
        s06Var.v();
        V9(this.Nc, false, true);
        v11.t(getParentActivity(), Uri.parse(this.Nc.T0), true, false, false, null, null, false, lj7.s1(this.currentAccount).n4.J2.f, false, false);
    }

    public final void Ia(yd2 yd2Var) {
        qp8 qp8Var;
        int i;
        if (this.a0 != null) {
            on0 on0Var = this.Ed;
            if (!on0Var.f && yd2Var.getMessageObject() != null) {
                uu1 uu1Var = this.m1;
                RectF rectF = bm.P;
                gtc.c(yd2Var, uu1Var, rectF);
                Rect rect = bm.Q;
                ee2 ee2Var = yd2Var.x2;
                if (ee2Var != null && (qp8Var = ee2Var.l) != null && ee2Var.s) {
                    rect.set(qp8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.Ad) - bm.M(2.0f)));
                    ab7 messageObject = yd2Var.getMessageObject();
                    if (this.Nd == null) {
                        this.Nd = new rp8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        uu1 uu1Var2 = this.m1;
                        rp8 rp8Var = this.Nd;
                        if (indexOfChild >= 0) {
                            uu1Var2.addView(rp8Var, indexOfChild + 1, h3f.g());
                        } else {
                            uu1Var2.addView(rp8Var, h3f.g());
                        }
                    }
                    if (messageObject.Q3()) {
                        if (yd2Var.A2()) {
                            i = cyb.Yb;
                        } else {
                            i = cyb.dc;
                        }
                        this.T0 = i;
                    } else {
                        if (yd2Var.A2()) {
                            i = cyb.Zd;
                        } else {
                            i = cyb.Yd;
                        }
                        this.T0 = i;
                    }
                    this.Nd.setColor(getThemedColor(i));
                    this.Nd.setCellToWatch(yd2Var);
                    ((on0) this.Nd.b.b).a(false, false);
                    this.Nd.setAnimatedVisibility(on0Var.e);
                    this.Nd.b.setOnClickListener(new dc7(new oo1(this, (byte) 11), (byte) 23));
                    rp8 rp8Var2 = this.Nd;
                    rp8Var2.s = new oo1(this, (byte) 12);
                    a00 a00Var = rp8Var2.a;
                    a00Var.setOnKeyListener(new y6(this, (byte) 1));
                    a00Var.setOnEditorActionListener(new t6(this, (byte) 5));
                    this.a0.t7 = a00Var;
                    bm.g3(new pl7(this, measuredHeight, a00Var, (byte) 12), 100L);
                    on0Var.a(true, true);
                }
            }
        }
    }

    public final void Ib(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Ib(boolean, boolean, boolean):void");
    }

    public final void Ic(ab7 ab7Var) {
        if (ab7Var == null) {
            return;
        }
        e41 e41Var = this.P3;
        if (e41Var != null) {
            e41Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(ab7Var.f1()));
        int i = this.e5;
        getNotificationCenter().k(rv7.v0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = m41.B(this, false, new mv6(this, arrayList2, arrayList, i, (byte) 11), new nn1(this, ab7Var, (byte) 2), this.Ga).j();
    }

    public final float J4(boolean z) {
        float f;
        float f2;
        float f3;
        ws1 ws1Var = this.a0;
        float f4 = 0.0f;
        if (ws1Var != null) {
            if (z) {
                f = ws1Var.M7;
            } else {
                f = ws1Var.L7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, bm.M(44.0f));
        float M = bm.M(44.0f);
        on0 on0Var = this.Ed;
        yvf yvfVar = this.Jd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(yvfVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(yvfVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (on0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) yvfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = on0Var.e;
            f3 = f5;
        }
        if (!this.rb && !isInPreviewMode()) {
            return bm.U1(Math.max(bm.U1(M, max, f3) * f2, bm.M(44.0f)), -bm.M(7.0f), f4);
        }
        return bm.U1(M, max, f3) * f2;
    }

    public final void J5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                o40.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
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
                c12 c12Var = this.y1;
                if (c12Var != null) {
                    c12Var.c(1, i3, this.f6);
                }
                this.C6 = this.B6;
                ed();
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
                    c12 c12Var2 = this.y1;
                    if (c12Var2 != null) {
                        c12Var2.c(2, i5, true);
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
        y7();
        hd(0, true);
        if (this.E8 != null) {
            this.E8 = null;
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.J1(null, true, false);
            }
        }
        if (this.R != null) {
            rc(false);
            T5(false);
            this.A0.setEmptyView(this.f1);
        }
        pu1 pu1Var2 = this.D0;
        if (pu1Var2 != null) {
            pu1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.x8 == null) {
            this.x8 = "";
            Oc(false);
        }
    }

    public final void J7(int i) {
        st3 st3Var;
        if (Build.VERSION.SDK_INT >= 31 && (st3Var = this.H) != null) {
            if (j4e.a(i, 4)) {
                v45 e = this.glassEngine.e();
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
                st3Var.h(e);
            }
            uu1 uu1Var = this.m1;
            st3Var.e(uu1Var.h0, uu1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void J8(defpackage.ys1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.J8(ys1, boolean[]):void");
    }

    public final boolean J9() {
        ab7 ab7Var = this.Nc;
        if (ab7Var == null) {
            return false;
        }
        if (bm.g(ab7Var.T0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Ja(rg0 rg0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        xd9 d = xd9.d(reactionCount.reaction);
        if (b7e.c(rg0Var)) {
            ab7 b = b7e.b(rg0Var);
            tb(rg0Var, b, null, null, f, f2, d, false, false, false, false);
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
                boolean z3 = this.D0.O;
                if (z3) {
                    ab7 ab7Var = (ab7) this.G6[0].get(b.f1());
                    if (ab7Var != null && (message = ab7Var.k) != null) {
                        message.reactions = b.k.reactions;
                    }
                } else if (!z3 && this.F3 != null) {
                    Sc(false);
                }
            }
            if (this.D0.O && !b.w2(this.F3)) {
                va7 r7 = r7(b);
                if (r7 != null) {
                    ArrayList arrayList = r7.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        getMediaDataController().Q1(((ab7) arrayList.get(i)).f1());
                    }
                } else {
                    getMediaDataController().Q1(b.f1());
                }
                pj7 pj7Var = this.b4;
                if (pj7Var != null) {
                    pj7Var.f();
                }
                Sc(true);
            }
        }
    }

    public final void Jb(int i, int i2, String str) {
        this.e8 = i;
        this.g8 = true;
        this.h8 = 0L;
        this.i8 = str;
        this.l8 = i2;
        this.f8 = true;
    }

    public final void Jc() {
        boolean Y7 = Y7();
        SparseArray[] sparseArrayArr = this.o6;
        if (!Y7) {
            if (this.actionBar.C() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(hi6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        bt1 bt1Var = this.E0;
        if (size == 0) {
            bt1Var.setText(hi6.M0(2131745853, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        bt1Var.setText(hi6.a0(null, null, 2131745854, hi6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    public final boolean K4(ab7 ab7Var) {
        if (!W7()) {
            TLRPC.Message message = ab7Var.k;
            if ((message == null || !message.noforwards) && !ab7Var.h4() && !ab7Var.U4()) {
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
        y7();
        hd(0, true);
        Hd(z);
        ud();
    }

    public final rg0 K6(int i, boolean z) {
        es1 es1Var = this.A0;
        if (es1Var != null) {
            int childCount = es1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                ab7 a = b7e.a(childAt);
                if (a != null && a.f1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.R9 - this.T9) - bm.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.db) {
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

    public final void K7() {
        if (!this.fa) {
            this.fa = true;
            uu1 uu1Var = this.m1;
            if (uu1Var != null) {
                uu1Var.invalidate();
            }
            es1 es1Var = this.A0;
            if (es1Var != null) {
                es1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(q7(nbc.c) + this.U.getInputBubbleHeight() + this.w.d() + bm.M(16.0f));
        }
        G5();
    }

    public final void K8() {
        wm5.h.a();
        showDialog(new p35(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void K9() {
        if (bm.g(this.Nc.W0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).i(hi6.M0(2131743750, null)).j();
        }
    }

    public final void Ka(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Ka(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Kb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new ab7(this.currentAccount, tL_message, false, false);
    }

    public final void Kc() {
        Drawable p0;
        uu1 uu1Var = this.m1;
        if (uu1Var != null && this.Ea == null) {
            if (this.Ga.h == null || uu1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || bm.R1()) {
                    if (Q7()) {
                        p0 = this.m1.getCompactBackground();
                    } else {
                        p0 = cyb.p0();
                    }
                    uu1 uu1Var2 = this.m1;
                    if (!Q7()) {
                        int i = cyb.a;
                    }
                    uu1Var2.P(p0);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return this.B8;
    }

    public final boolean L4() {
        if (!X7() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                at1 at1Var = this.d1;
                if (at1Var == null || at1Var.getVisibility() != 0) {
                    if (!g8() || this.x4) {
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
        o8 o8Var = this.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.id;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.id.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.id = ofFloat;
            ofFloat.addUpdateListener(new zm1(this, (byte) 4));
            this.id.setDuration(150L);
            this.id.start();
        }
    }

    public final li2 L6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof li2) {
                    li2 li2Var = (li2) childAt;
                    if (li2Var.E0 != null && c.T(li2Var.getMessageObject(), wallettransaction)) {
                        return li2Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((ab7) arrayList.get(i2), wallettransaction)) {
                    this.A0.H0();
                    this.C0.g1(this.D0.K + i2, 0);
                    return null;
                } else {
                    i2++;
                }
            }
        }
        return null;
    }

    public final void L7() {
        boolean z;
        Rect rect;
        if (this.m1 != null) {
            if (this.Ob <= 0 && this.Pb <= 0) {
                z = false;
            } else {
                z = true;
            }
            zy zyVar = this.w;
            float c = zyVar.c();
            inc incVar = zyVar.b;
            int max = (int) Math.max(0.0f, (c * incVar.a) - bm.M(29.0f));
            uu1 uu1Var = this.m1;
            jwa jwaVar = uu1Var.M;
            Rect rect2 = this.Od;
            if (jwaVar != null) {
                rect2.set(0, 0, uu1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                es1 es1Var = this.A0;
                if (es1Var.e1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                es1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(zyVar.w, zyVar.c() * incVar.a) - bm.M(29.0f))));
                q02 q02Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                q02Var.setClipBounds(rect2);
            }
        }
    }

    public final void L8() {
        if (this.g4 == 0 && getMessagesController().n4.h3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void L9() {
        if (bm.g(this.Nc.X0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).i(hi6.M0(2131743750, null)).j();
        }
    }

    public final void La(int i, String str, CharacterStyle characterStyle, yd2 yd2Var, boolean z) {
        boolean z2;
        vwb vwbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = bm.K0(str, false);
            if ((this.h == null || getMessagesController().B2 == 1) && getMessagesController().n4.K3.f.contains(K0)) {
                qga sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new qi2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
        if (!z && !bm.G3(str)) {
            if (i == 0) {
                v11.s(getParentActivity(), Uri.parse(str), true, true, W9(yd2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                v11.s(parentActivity, parse, z4, true, W9(yd2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                v11.s(parentActivity2, parse2, z4, true, W9(yd2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                dk.o0(this, str, true, true, false, false, W9(yd2Var, characterStyle), null, this.Ga);
            }
        } else {
            if ((characterStyle instanceof mic) && (vwbVar = ((mic) characterStyle).a) != null && (vwbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dk.o0(this, str, true, true, true, z2, W9(yd2Var, characterStyle), null, this.Ga);
        }
    }

    public final void Lb(View view) {
        View view2 = this.b9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof lm1)) {
                ((lm1) view2).setInvalidateWithParent(null);
            }
            this.b9 = view;
            if (view instanceof lm1) {
                ((lm1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Lc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            to6 to6Var = this.w8;
            boolean z2 = false;
            if (to6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < to6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) to6Var.n(i);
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

    public final boolean M4() {
        if (this.h == null) {
            at1 at1Var = this.d1;
            if (at1Var == null || at1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long M5(ab7 ab7Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (bf2.c0(this.e) && !this.x4 && ab7Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = ab7Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return ab7.c2(this.currentAccount, ab7Var.k, bf2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void M6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        de deVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        xz xzVar = new xz(this, (byte) 22);
        lj7 messagesController = getMessagesController();
        long j = this.l6;
        on1 on1Var = new on1(this, (byte) 27);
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
                parentActivity = bm.X(LaunchActivity.I1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.I1;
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
            messagesController.R0(new vy5(messagesController, deVar, this, on1Var, j, xzVar));
            return;
        }
        xzVar.run();
    }

    public final void M7() {
        this.Ta = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void M8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        lj7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (bf2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = v26.p1;
            v26.z0(context, this, m41.b0(this), z);
        }
        Vb(false, true);
    }

    public final void M9(final defpackage.gk5[] r20, final defpackage.s06 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.M9(gk5[], s06):void");
    }

    public final void Ma(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r14, org.telegram.tgnet.TLRPC.messages_Messages r15, final int r16, final defpackage.ab7 r17, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r18, final org.telegram.tgnet.TLRPC.Chat r19, final int r20, final defpackage.ab7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Ma(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, ab7, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, ab7):void");
    }

    public final void Mc(nr0 nr0Var) {
        String charSequence;
        if (lj7.s1(this.currentAccount).l4.s()) {
            CharSequence text = nr0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            a3f.b(charSequence, new cf(this, nr0Var, text, (byte) 10), new ff1(nr0Var, (byte) 4), false);
            return;
        }
        nr0Var.setClickable(false);
    }

    @Override
    public final long N() {
        return this.d7;
    }

    public final boolean N4(ab7 ab7Var) {
        if (this.g4 != 8) {
            if (ab7Var != null) {
                if (bf2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, ab7.c2(this.currentAccount, ab7Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || bf2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!bf2.p0(this.e) || !bf2.A(this.currentAccount, this.e, 24) || ab7.v1(ab7Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean N6() {
        boolean z;
        va7 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof yd2) && (currentMessagesGroup = ((yd2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((ab7) o40.h(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        pu1 pu1Var = this.D0;
                        pu1Var.m(indexOf + pu1Var.K, currentMessagesGroup.d.size());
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
            this.actionBar.setBackButtonDrawable(new pe0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && !fr5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new pe0(z));
        return false;
    }

    public final void N7() {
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

    public final void N8(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        tm0 tm0Var;
        j55 j55Var;
        jm0 k;
        d12 d12Var;
        String str;
        if (getParentActivity() != null && this.pa == 0.0f) {
            if (this.g4 == 3) {
                Bundle bundle = new Bundle();
                long d7 = d7();
                if (d7 >= 0) {
                    bundle.putLong("user_id", d7);
                } else {
                    bundle.putLong("chat_id", -d7);
                }
                presentFragment(new gw1(bundle));
                return;
            }
            boolean z4 = false;
            if (Y7()) {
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
                pm1 pm1Var = new pm1(this, (byte) 0);
                int i6 = ok9.r1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    ok9.y0(currentAccount, parentActivity, a, false, false, arrayList, m41.b0(this), getResourceProvider(), bArr, str2, pm1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                qu1 qu1Var = this.p9;
                if (this.E0.getTag() == null) {
                    z4 = true;
                }
                qu1Var.l(true, z4);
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
                            getMessagesController().u5(new qm1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
                        String M0 = hi6.M0(2131754050, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        alertDialog$Builder.j(hi6.M0(2131747473, null), new om1(this, (byte) 2));
                        deVar.S = hi6.M0(2131689472, null);
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        showDialog(deVar);
                        return;
                    }
                }
                if (rlc.B(user)) {
                    Gc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.x8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().N4(this.x8, this.f);
                    } else {
                        getSendMessagesHelper().q0(oga.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.x8 = null;
                    Oc(false);
                    return;
                }
                if (bf2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.wb) {
                            if (bf2.r0(chat) && (!V7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Vb(true, true);
                                    lj7.s1(this.currentAccount).j(this.e.id, dlc.h(this.currentAccount).f(), 0, null, null, true, new xz(this, (byte) 5), new q11(this, context, (byte) 11), null, V7());
                                    return;
                                }
                                oo1 oo1Var = this.d6;
                                if (oo1Var != null) {
                                    bm.r(oo1Var);
                                    this.d6 = null;
                                }
                                boolean V7 = V7();
                                Vb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new sm1(this, V7, (byte) 0), null, null, V7);
                                rv7.e().k(rv7.N4, new Object[0]);
                                m7 m7Var = this.Z1;
                                if (m7Var != null && (d12Var = this.b1) != null && d12Var.e(m7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    lj7.s1(this.currentAccount).Z3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(rv7.S0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (V7() && this.yb && this.e.in_news) {
                                this.yb = false;
                                bm.r(this.Cb);
                                this.Bb = true;
                                O4(false, false, false);
                                return;
                            } else if (V7()) {
                                if (V7() && !this.wb && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean p2 = getMessagesController().p2(this.l6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(this.l6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    e10 e10Var = this.ub;
                                    if (e10Var == null || !((kva) e10Var.d).e(e10Var)) {
                                        e41 e41Var = this.vb;
                                        if (e41Var != null) {
                                            if (e41Var.m) {
                                                e41Var.b();
                                            }
                                            this.vb = null;
                                        }
                                        e10 e10Var2 = this.ub;
                                        if (e10Var2 == null) {
                                            kva simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                m55 m55Var = this.K;
                                                if (m55Var != null) {
                                                    m55 m55Var2 = this.J;
                                                    if (m55Var2 == null) {
                                                        m55Var2 = m55Var;
                                                    }
                                                    j55 j55Var2 = new j55(m55Var2, m55Var);
                                                    tm0Var = new tm0(j55Var2, j55Var2, j55Var2);
                                                    tm0Var.k = true;
                                                    tm0Var.j = R6();
                                                    gtc gtcVar = this.l1;
                                                    gw1 gw1Var = this.Fa;
                                                    if (gw1Var == null) {
                                                        gw1Var = this;
                                                    }
                                                    uu1 uu1Var = gw1Var.m1;
                                                    tm0Var.h = gtcVar;
                                                    tm0Var.i = uu1Var;
                                                    tm0Var.g = this.F;
                                                    j55Var = j55Var2;
                                                } else {
                                                    tm0Var = this.M;
                                                    j55Var = null;
                                                }
                                                tm0 tm0Var2 = tm0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = q4e.k(this.Ga);
                                                }
                                                e10Var2 = new e10(this.d1, new ft1(this), simpleMenuOverlay, tm0Var2, j55Var, k, this.x, this.Ga);
                                                this.ub = e10Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) e10Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (p2) {
                                                i3 = 2131232272;
                                                i4 = 2131752305;
                                            } else {
                                                i3 = 2131231515;
                                                i4 = 2131752383;
                                            }
                                            e10Var2.d(i3, hi6.M0(i4, null), false, new sm1(this, p2, (byte) 2));
                                        }
                                        if (z5) {
                                            e10Var2.d(2131232031, hi6.M0(2131752498, null), false, new on1(this, (byte) 6));
                                            e10Var2.d(2131232205, hi6.M0(2131752277, null), true, new on1(this, (byte) 7));
                                        } else {
                                            if (z3) {
                                                i = 2131232419;
                                                i2 = 2131743473;
                                            } else {
                                                i = 2131232061;
                                                i2 = 2131754157;
                                            }
                                            e10Var2.d(i, hi6.M0(i2, null), false, new sm1(this, z3, (byte) 3));
                                            e10Var2.d(2131232100, hi6.M0(2131752278, null), true, new on1(this, (byte) 8));
                                        }
                                        at1 at1Var = (at1) e10Var2.b;
                                        kva kvaVar = (kva) e10Var2.d;
                                        if (!kvaVar.e(e10Var2) && at1Var.getContainer().isAttachedToWindow() && at1Var.getContainer().getWidth() != 0) {
                                            e10Var2.w = null;
                                            kvaVar.setOnClosed(new ct0(e10Var2, (byte) 28));
                                            kvaVar.f(e10Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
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
                    z2 = true;
                } else {
                    z2 = false;
                }
                dk.r(this, false, chat2, user3, z2, true, false, z, new om1(this, (byte) 3));
            }
        }
    }

    public final void N9() {
        if (this.Nc == null) {
            return;
        }
        gk5[] gk5VarArr = {gk5.U0(getParentActivity(), this, this.resourceProvider, new y0(this, gk5VarArr, (byte) 18))};
    }

    public final void Na(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Na(java.util.ArrayList, boolean):void");
    }

    public final void Nb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        ab7 ab7Var = (ab7) o40.h(1, arrayList);
        this.m4 = ab7Var;
        this.F5 = ab7Var;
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
        ab7 ab7Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = ab7Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            ab7Var2.p = true;
        }
        id();
        Ad(false);
        Oc(false);
    }

    public final void Nc() {
        if (this.g2 == null) {
            return;
        }
        float d = this.w.d();
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + bm.M(9.0f)) - bm.M(5.0f)) + d);
    }

    public final void O4(final boolean z, final boolean z2, final boolean z3) {
        TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews;
        if (!this.wb && V7()) {
            this.wb = true;
            if (z2) {
                this.xb = true;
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
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            gw1.this.l8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void O5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.O5():void");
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
                pu1 pu1Var = this.D0;
                if (pu1Var != null) {
                    pu1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, i7(), this.y5);
            dk.q0(p0, this.Ga, this);
            if (p0 != 0) {
                bm.f3(new on1(this, (byte) 14));
            }
        }
    }

    public final boolean O7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void O8(ArrayList arrayList, long j, j3a j3aVar, boolean z, int i) {
        if (z) {
            qga.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            bm.g3(new gp0(this, j, (byte) 3), 400L);
            j3aVar.dismiss();
        }
    }

    public final void O9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        eu8 eu8Var = new eu8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            eu8Var.u2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        mf0 mf0Var = new mf0(getParentActivity());
        om omVar = new om(bm.M(160.0f), 4, mf0Var, false);
        mf0Var.setImageDrawable(omVar);
        mf0Var.addOnAttachStateChangeListener(new nq1(omVar, (byte) 0));
        omVar.j(j, false);
        eu8Var.v2 = true;
        eu8Var.s2 = mf0Var;
        showDialog(eu8Var);
    }

    public final void Oa(View view, float f, float f2, boolean z) {
        ab7 ab7Var;
        int i;
        int i2;
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            ab7Var = yd2Var.getMessageObject();
            yd2Var.h1 = f;
            yd2Var.i1 = f2;
            r97 r97Var = yd2Var.lb;
            float f3 = yd2Var.i1;
            r97Var.h = yd2Var.getTranslationX() + f;
            r97Var.i = f3;
            r97Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof lm1) {
            ab7Var = ((lm1) view).getMessageObject();
        } else {
            ab7Var = null;
        }
        int Y6 = Y6(ab7Var);
        if ((ab7Var == null || ((i2 = ab7Var.D) != 30 && i2 != 18 && i2 != 25)) && Y6 >= 2 && Y6 != 20 && Y6 != 21) {
            if (ab7Var == null || ((i = ab7Var.D) != 27 && i != 30 && !ab7Var.Z4() && !ab7Var.s4() && !ab7.e3(ab7Var.k))) {
                C4(ab7Var, z, true);
                Jc();
                Hd(false);
            }
        }
    }

    public final void Ob(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.rb && this.Fa == null && (this.fragmentView instanceof FrameLayout)) {
            m55 m55Var = this.K;
            if (m55Var != null) {
                m55 m55Var2 = this.J;
                if (m55Var2 == null) {
                    m55Var2 = m55Var;
                }
                j55 j55Var = new j55(m55Var2, m55Var);
                tm0 tm0Var = new tm0(j55Var, j55Var, j55Var);
                tm0Var.k = true;
                tm0Var.j = R6();
                tm0Var.h = this.l1;
                tm0Var.i = viewGroup;
                tm0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = tm0Var;
                aVar.Y0 = j55Var;
            }
            this.actionBar.setMenuRise(bm.M(8.0f));
            this.j0.setSubMenuOverlayProvider(new tm1(this, (byte) 0));
        }
    }

    public final void Oc(boolean r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Oc(boolean):void");
    }

    public final SpannableStringBuilder P4(boolean z) {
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
            ip2 ip2Var = new ip2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            ip2Var.c(bm.M(f));
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) hi6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            ip2 ip2Var2 = new ip2(2131232463, 2);
            ip2Var2.c(bm.M(18.0f));
            spannableStringBuilder.setSpan(ip2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                this.f2.setTypeface(bm.o());
                TextView textView2 = this.f2;
                int i = cyb.xi;
                ezb.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new ip2(2131232503, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) hi6.M0(2131745150, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int p1 = cyb.p1(0.1f, getThemedColor(i));
                int M = bm.M(3.0f);
                ezb.R(textView3, cyb.T(bm.M(15.0f), p1, M, M, M, M), null, ezb.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new um1(this, (byte) 15));
                r9f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, h3f.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final ndd P6(ndd nddVar) {
        o51 o51Var;
        ddd zcdVar;
        if (nddVar != null && (o51Var = this.Y1) != null && ((o51Var.isShowing() && !this.Y1.N) || this.Y1.D1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                zcdVar = new cdd(nddVar);
            } else if (i >= 30) {
                zcdVar = new bdd(nddVar);
            } else if (i >= 29) {
                zcdVar = new add(nddVar);
            } else {
                zcdVar = new zcd(nddVar);
            }
            zcdVar.c(8, uw5.e);
            zcdVar.j(8, false);
            return zcdVar.b();
        }
        return nddVar;
    }

    public final void P8(xw0 xw0Var, String str) {
        if (lj7.s1(this.currentAccount).R2(true)) {
            xw0Var.run();
            v11.o(getParentActivity(), str, false, null);
            return;
        }
        dk.l0(getParentActivity(), this.Ga, str, true, new dp1((byte) 0, xw0Var, this, str));
    }

    public final void P9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        d7b v = d7b.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void Pa(int i) {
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
                bg4.g(e, true);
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
                if (bf2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                mg8 mg8Var = new mg8(0, z, true, this);
                if (this.g4 == 9) {
                    mg8Var.J = (byte) 1;
                    mg8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !bf2.N(chat) && this.e.slowmode_enabled) {
                        mg8Var.J = (byte) 10;
                        mg8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        mg8Var.J = b;
                        mg8Var.K = z2;
                    }
                }
                mg8Var.Y = new yv9(this, (byte) 19);
                presentFragment(mg8Var);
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
                    bg4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Pb() {
        bm.D3(5.0f, this.A0, null);
        gy0.APP_ERROR.a();
        ws1 ws1Var = this.a0;
        for (int i = 0; i < ws1Var.getChildCount(); i++) {
            bm.D3(5.0f, ws1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            bm.D3(5.0f, actionBar.getChildAt(i2), null);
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.s8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (rlc.z(user) || (this.h == null && ((userFull = this.t8) == null || userFull.ttl_period == 0)))))) {
            r7 r7Var = this.e0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            yr1 yr1Var = this.p1;
            if (yr1Var != null) {
                yr1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.e0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            yr1 yr1Var2 = this.p1;
            if (yr1Var2 != null) {
                yr1Var2.a.a(true, z);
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
        yr1 yr1Var3 = this.p1;
        if (yr1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            yr1Var3.setCommunityItemVisible(z2);
            final yr1 yr1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = yr1Var4.F;
            ImageView imageView2 = yr1Var4.E;
            if (imageView2 != null && imageView != null) {
                yr1Var4.n0 = z3;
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
                                    yr1 yr1Var5 = yr1Var4;
                                    if (!z5) {
                                        yr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        yr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    yr1 yr1Var6 = yr1Var4;
                                    if (!z6) {
                                        yr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        yr1Var6.getClass();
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
                                    yr1 yr1Var5 = yr1Var4;
                                    if (!z5) {
                                        yr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        yr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    yr1 yr1Var6 = yr1Var4;
                                    if (!z6) {
                                        yr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        yr1Var6.getClass();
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
            if (!chatFull2.can_delete_channel && bf2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || bf2.t0(chat4)) {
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

    public final void Q5() {
        if (this.b1 != null && this.k2 == null && getParentActivity() != null) {
            wp0 wp0Var = new wp0(getParentActivity(), this.Ga);
            this.k2 = wp0Var;
            this.b1.addView(wp0Var, h3f.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList Q6() {
        pu1 pu1Var = this.D0;
        if (pu1Var != null) {
            return pu1Var.Q;
        }
        return null;
    }

    public final boolean Q7() {
        if (!goa.C0) {
            return false;
        }
        return true;
    }

    public final void Q8(xw0 xw0Var, String str) {
        if (lj7.s1(this.currentAccount).R2(false)) {
            xw0Var.run();
            getParentActivity();
            v11.p(str);
            return;
        }
        dk.l0(getParentActivity(), this.Ga, str, false, new dp1((byte) 1, xw0Var, this, str));
    }

    public final void Q9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = hi6.M0(2131745933, null);
        if (bf2.p0(this.e)) {
            i = 2131745937;
        } else {
            i = 2131745938;
        }
        SpannableStringBuilder V2 = bm.V2(hi6.a0(null, null, i, si3.s(j)));
        if (l.longValue() > 0) {
            str = hi6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        dk.f0(parentActivity, M0, V2, str, hi6.M0(2131751776, null), new ep1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Qa(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Qa(int):void");
    }

    public final void Qb() {
        ab7 ab7Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (ab7Var == null && sparseArrayArr[i].size() != 0) {
                ab7Var = (ab7) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && ab7Var != null && ((ab7.T4(ab7Var.k) || ab7Var.i4()) && ab7Var.F0() != null)) {
            TLRPC.Document F0 = ab7Var.F0();
            wf4.H(this.currentAccount);
            File L = wf4.L(F0, null, false, true);
            TLRPC.Message message = ab7Var.k;
            if (message != null && message.attachPath != null && (L == null || !L.exists())) {
                L = new File(ab7Var.k.attachPath);
            }
            if (L != null && L.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!ab7.N4(ab7Var.k) && !ab7Var.i4()) {
                    intent.setType(ab7Var.u1());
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
                        bg4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(L));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, hi6.M0(2131745093, null)), 500);
            }
        }
        y7();
        hd(0, true);
        Hd(false);
        ud();
    }

    public final void Qc() {
        float f;
        int i;
        float f2;
        i31 i31Var;
        it1 it1Var;
        ws1 ws1Var;
        if (this.fa && this.A0 != null) {
            if (this.Ra <= 0 || this.gb != 0.0f) {
                float p7 = p7(bm.M(7.0f));
                if (this.Jb) {
                    f = bm.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(p7, f);
                ht1 ht1Var = this.D1;
                if (ht1Var != null) {
                    i = bm.M(ht1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float T6 = (T6() * bm.M(43.0f)) + max + i;
                float f3 = this.R9;
                this.S9 = T6;
                this.R9 = q7(nbc.a) + bm.M(4.0f) + this.U9 + T6;
                if (this.actionBar.getVisibility() == 0 || this.Fa != null) {
                    this.R9 += this.actionBar.getMeasuredHeight();
                }
                this.T9 = 0;
                this.R9 = this.R9 + this.cb + this.V9;
                if (this.gb != 0.0f && (ws1Var = this.a0) != null && ws1Var.getVisibility() == 0) {
                    float f4 = this.R9;
                    f2 = this.gb * (this.a0.getMeasuredHeight() - bm.M(44.0f));
                    this.R9 = f4 - f2;
                } else {
                    f2 = 0.0f;
                }
                lm1 lm1Var = this.o3;
                if (lm1Var != null) {
                    lm1Var.setTranslationY(((this.A0.getTranslationY() + this.R9) + this.ca) - bm.M(30.0f));
                    float f5 = this.R9;
                    float f6 = this.ca;
                    this.R9 = f5 + f6;
                    this.T9 = (int) (this.T9 + f6);
                }
                ns1 ns1Var = this.m3;
                if (ns1Var != null) {
                    ns1Var.setTranslationY((((this.A0.getTranslationY() - f2) + this.R9) + this.W9) - bm.M(4.0f));
                    Tc();
                }
                Uc();
                es1 es1Var = this.A0;
                if (es1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = es1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    y5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        M7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.R9 - this.T9) - bm.M(4.0f)));
                    if (this.Z9 != 0) {
                        if (SystemClock.elapsedRealtime() > this.aa) {
                            this.Z9 = 0;
                        } else if (this.R9 > f3) {
                            int childCount = this.A0.getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = this.A0.getChildAt(i2);
                                if (childAt instanceof yd2) {
                                    yd2 yd2Var = (yd2) childAt;
                                    if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().f1() == this.Z9) {
                                        float f7 = this.R9;
                                        float min = Math.min(f7 - f3, (f7 - childAt.getY()) - yd2Var.getVoiceHeaderTop());
                                        if (min > 0.0f) {
                                            this.A0.scrollBy(0, -((int) Math.ceil(min)));
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                    if (f3 != this.R9 && this.Gb == 0) {
                        int childCount2 = this.A0.getChildCount();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= childCount2) {
                                break;
                            }
                            View childAt2 = this.A0.getChildAt(i3);
                            this.A0.getClass();
                            if (RecyclerView.T(childAt2) == this.D0.b() - 1) {
                                float f8 = this.R9;
                                if (childAt2.getTop() > f8) {
                                    this.A0.scrollBy(0, (int) (childAt2.getTop() - f8));
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (!g8() && !this.R4 && this.Gb == 0 && this.c8 != null && this.A0 != null && ((it1Var = this.e2) == null || it1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f3 - this.R9));
                    }
                }
                this.fa = false;
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null) {
                    i31Var.updatePosition();
                }
                y5();
            }
        }
    }

    public final void R4() {
        if (this.rb) {
            return;
        }
        if (Y7()) {
            bm.X2(getParentActivity(), this.classGuid);
        } else {
            bm.Y2(getParentActivity(), this.classGuid);
        }
    }

    public final void R5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            o51 o51Var = new o51(this, getParentActivity(), this, this.Ga, (byte) 1);
            this.Y1 = o51Var;
            o51Var.a1 = a();
            o51 o51Var2 = this.Y1;
            o51Var2.o1 = true;
            o51Var2.d3 = new yt1(this);
        }
    }

    public final l45 R6() {
        gw1 gw1Var = this.Fa;
        if (gw1Var != null) {
            return gw1Var.R6();
        }
        return this.glassEngine;
    }

    public final boolean R7() {
        if (!bf2.c0(this.e) || this.x4) {
            if (bf2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void R8(java.lang.String r9, defpackage.ab7 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.R8(java.lang.String, ab7, boolean):void");
    }

    public final void R9(long j, long j2) {
        d7b.v(this.currentAccount, false).z(j, j2, new no1(this, j, j2, (byte) 0));
    }

    public final boolean Ra(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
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
                boolean B = si3.B(this.y8);
                long j = this.y8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = si3.D(j);
                    long j2 = this.y8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                A4();
                presentFragment(new gw1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void Rb(int i, ab7 ab7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
        String M0 = hi6.M0(2131745054, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                deVar.U = hi6.M0(2131754054, null);
            } else {
                String k = j4c.k(new StringBuilder("+"), getUserConfig().f().phone, vf8.g());
                TLRPC.User user2 = this.f;
                deVar.U = bm.V2(hi6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, k, by2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            deVar.U = hi6.M0(2131754055, null);
        }
        alertDialog$Builder.j(hi6.M0(2131745095, null), new wf(this, i, ab7Var, (byte) 3));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        showDialog(deVar);
    }

    public final void Rc() {
        FrameLayout frameLayout;
        ws1 ws1Var;
        zx1 zx1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.W) != null) {
            int width = frameLayout.getWidth();
            int height = this.W.getHeight();
            Rect rect = this.Kd;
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
                        int M = bm.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof i02)) {
                            M = Math.max(M, ((i02) sendButtonInternal).l());
                        }
                        int d = o40.d(4.0f, (width - (width - this.a0.getRight())) - M, 0);
                        int d2 = o40.d(4.0f, i, 0);
                        int min = Math.min(height, bm.M(4.0f) + this.a0.p2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Md || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.W.setSystemGestureExclusionRects(this.Ld);
                                this.Md = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Md) {
                rect.setEmpty();
                this.W.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Md = false;
            }
        }
    }

    public final void S4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.S4():void");
    }

    public final void S5(ab7 ab7Var, va7 va7Var, boolean z) {
        on1 on1Var;
        if (ab7Var == null) {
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
        on1 on1Var2 = new on1(this, (byte) 20);
        if (z) {
            on1Var = new on1(this, (byte) 21);
        } else {
            on1Var = null;
        }
        on1 on1Var3 = on1Var;
        dk.y(this, user, chat, encryptedChat, chatFull, j, ab7Var, this.o6, va7Var, c, i, null, on1Var2, on1Var3, this.Ga);
    }

    public final va7 S6(long j) {
        return (va7) this.P6.f(j);
    }

    public final boolean S7() {
        return rlc.w(this.f);
    }

    public final void S8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Ga);
    }

    public final void S9(ArrayList arrayList) {
        rbc rbcVar;
        if (arrayList != null && (rbcVar = this.g2) != null && rbcVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                ab7 ab7Var = (ab7) arrayList.get(i);
                if (ab7Var != null && ab7Var.D == 36) {
                    TLRPC.MessageMedia o1 = ab7.o1(ab7Var.k);
                    ConcurrentHashMap concurrentHashMap = nbd.a;
                    if (o1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!ab7Var.V2) {
                            ab7Var.V2 = true;
                            ab7Var.n0(null);
                        }
                    }
                }
                if (ab7Var != null && ab7Var.R2() && !ab7Var.Q3() && ab7Var.d1() != 0 && !ab7Var.V2) {
                    ab7Var.V2 = true;
                    ab7Var.n0(null);
                }
            }
        }
    }

    public final void Sa(int i, ab7 ab7Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = hi6.u(ab7Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(ab7Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        ab7 ab7Var2 = new ab7(this.currentAccount, tL_message, false, false);
        ab7Var2.D = 10;
        ab7Var2.U = bc2.b;
        ab7Var2.l0 = true;
        ab7Var2.m1 = o7(ab7Var.X);
        this.D0.Q.add(i, ab7Var2);
    }

    public final boolean Sb() {
        if (R7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && R7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !bf2.i(this.currentAccount, this.e, f)) {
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

    public final void Sc(boolean z) {
        to6 to6Var;
        ArrayList arrayList;
        boolean z2;
        pu1 pu1Var;
        pu1 pu1Var2;
        va7 va7Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ab7 ab7Var;
        ArrayList arrayList2 = new ArrayList(py6.d0(this.currentAccount).Z0);
        if (this.Tb == null) {
            this.Tb = new to6();
        }
        to6 to6Var2 = this.Sb;
        if (to6Var2 == null) {
            this.Sb = new to6();
        } else {
            to6Var2.b();
        }
        this.D0.Q.clear();
        this.Tb.b();
        to6 to6Var3 = null;
        to6 to6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            to6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            ab7 ab7Var2 = (ab7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    ab7Var = (ab7) arrayList.get(i2);
                    if (ab7.B0(ab7Var.k) == ab7.B0(ab7Var2.k) && ab7Var.f1() == ab7Var2.f1()) {
                        break;
                    }
                    i2++;
                } else {
                    ab7Var = null;
                    break;
                }
            }
            if (ab7Var2.m1 == 0) {
                if (ab7Var == null) {
                    ab7Var2.K(true);
                } else {
                    ab7Var2.z0 = ab7Var.z0;
                    ab7Var2.y0 = ab7Var.y0;
                }
            }
            if (ab7Var != null) {
                ab7Var2.n2 = ab7Var.n2;
                if (this.D0.O && ab7Var2.m1 != 0) {
                    ab7Var.N(ab7Var2);
                } else {
                    ab7Var2.N(ab7Var);
                }
            } else if (ab7Var2.m1 == 0) {
                int i3 = Rd;
                Rd = i3 + 1;
                ab7Var2.m1 = i3;
            }
            ab7Var2.X2 = null;
            TLRPC.Message message2 = ab7Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            ab7Var2.Q3();
            if (ab7Var2.B2()) {
                va7 va7Var2 = (va7) to6Var.f(ab7Var2.e1());
                if (va7Var2 == null) {
                    va7Var2 = new va7();
                    va7Var2.n = this.sb;
                    long d1 = ab7Var2.d1();
                    va7Var2.a = d1;
                    to6Var.k(d1, va7Var2);
                } else if (to6Var3 == null || to6Var3.h(ab7Var2.d1()) < 0) {
                    if (to6Var4 == null) {
                        to6Var4 = new to6();
                    }
                    to6Var4.k(ab7Var2.d1(), va7Var2);
                }
                ArrayList arrayList3 = va7Var2.d;
                if (to6Var3 == null) {
                    to6Var3 = new to6();
                }
                to6Var3.k(va7Var2.a, va7Var2);
                if (va7Var2.d(ab7Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((ab7) arrayList3.get(i4)).f1() != ab7Var2.f1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(ab7Var2);
                            break;
                        }
                    }
                }
            } else if (ab7Var2.e1() != 0) {
                ab7Var2.k.grouped_id = 0L;
                ab7Var2.e = 0L;
            }
            this.D0.Q.add(ab7Var2);
            this.Tb.k(ab7Var2.f1(), ab7Var2);
            i++;
        }
        if (to6Var3 != null) {
            for (int i5 = 0; i5 < to6Var3.m(); i5++) {
                va7 va7Var3 = (va7) to6Var3.n(i5);
                Collections.sort(va7Var3.d, new wa((byte) 20));
                va7Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ab7 ab7Var3 = (ab7) arrayList.get(i6);
                if (ab7Var3 != null && (message = ab7Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= ab7Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(ab7Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(ab7Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            ab7 ab7Var4 = (ab7) arrayList4.get(i8);
            if (!this.Tb.d(ab7Var4.f1())) {
                ab7Var4.X2 = null;
                TLRPC.Message message3 = ab7Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(ab7Var4);
                this.Tb.k(ab7Var4.f1(), ab7Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            pu1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            ab7 ab7Var5 = (ab7) pu1Var.Q.get(i9);
            if (ab7Var5.B2() && (va7Var = (va7) to6Var.f(ab7Var5.d1())) != null) {
                ArrayList arrayList5 = va7Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    ab7 ab7Var6 = (ab7) arrayList5.get(size3);
                    if (ab7Var6 != ab7Var5 && !this.Tb.d(ab7Var6.f1())) {
                        this.D0.Q.add(i9, ab7Var6);
                        this.Tb.k(ab7Var6.f1(), ab7Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(pu1Var.Q, new wa((byte) 21));
        ab7 ab7Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            pu1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            ab7 ab7Var8 = (ab7) pu1Var2.Q.get(i10);
            if (this.sb && ab7Var8 != null && i10 == 0) {
                Sa(i10, ab7Var8);
                i10++;
            }
            if (!this.sb && ab7Var7 != null && ab7Var8.X != ab7Var7.X) {
                Sa(i10, ab7Var7);
                i10++;
            }
            to6 to6Var5 = this.Sb;
            int i11 = ab7Var8.X;
            ArrayList arrayList6 = (ArrayList) to6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = io4.s(this.Sb, i11);
            }
            arrayList6.add(ab7Var8);
            if (this.sb && ab7Var7 != null && i11 != ab7Var7.X) {
                Sa(i10, ab7Var8);
                i10++;
            }
            if (!this.sb && i10 >= this.D0.Q.size() - 1) {
                Sa(this.D0.Q.size(), ab7Var8);
                i10++;
            }
            i10++;
            ab7Var7 = ab7Var8;
        }
        pu1Var2.P = py6.d0(this.currentAccount).Z1();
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
                es1 es1Var = this.A0;
                es1Var.Q0(es1Var.D1());
            }
        }
    }

    public final void T4(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Jd.b)[i];
            float f2 = (1.0f - this.Ed.e) * (1.0f - this.Cd.e) * f;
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

    public final void T5(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.T5(boolean):void");
    }

    public final float T6() {
        gw1 gw1Var = this.Fa;
        if (gw1Var != null) {
            this = gw1Var;
        }
        ts1 ts1Var = this.E1;
        if (ts1Var == null) {
            return 0.0f;
        }
        return ts1Var.b;
    }

    public final boolean T7() {
        if (this.g4 == 1) {
            return true;
        }
        return false;
    }

    public final void T8(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", by2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void T9() {
        this.R4 = true;
        if (this.E6) {
            zl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new w40(messagesStorage, c(), this.l6, new ko1(this, (byte) 1), (byte) 11));
            return;
        }
        zl7 messagesStorage2 = getMessagesStorage();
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

    public final void Ta(Bundle bundle, ab7 ab7Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && bf2.V(chat) && !bf2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !bf2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                lj7 messagesController = getMessagesController();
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
        TLRPC.Message message = ab7Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = si3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void Tb() {
        if (getParentActivity() == null) {
            return;
        }
        m41.b0(this).t(hi6.M0(2131743391, null), this.Ga).j();
    }

    public final void Tc() {
        float j7 = j7(this.m3.getY()) - this.A0.getY();
        int backgroundSizeY = this.m1.getBackgroundSizeY();
        ns1 ns1Var = this.m3;
        float translationX = ns1Var.getTranslationX();
        if (ns1Var.R && ns1Var.O == j7 && ns1Var.P == translationX && ns1Var.Q == backgroundSizeY) {
            return;
        }
        ns1 ns1Var2 = this.m3;
        float translationX2 = ns1Var2.getTranslationX();
        ns1Var2.R = true;
        ns1Var2.Q = backgroundSizeY;
        ns1Var2.O = j7;
        ns1Var2.P = translationX2;
        ns1Var2.n0 = 0.0f;
        ns1Var2.o0.setColor(hp2.o(-16777216, 0));
        ns1Var2.invalidate();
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
            bm.w1(getParentActivity().getCurrentFocus());
            bb6.i1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int U6(ab7 ab7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        yd2 yd2Var = this.K9;
        if (yd2Var == null) {
            yd2 yd2Var2 = new yd2(getParentActivity(), this.currentAccount, true, this.eb, this.Ga);
            this.K9 = yd2Var2;
            yd2Var = yd2Var2;
        }
        if (this.e == null && !rlc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        yd2Var.i6 = z2;
        yd2 yd2Var3 = this.K9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        yd2Var3.k6 = z3;
        if (i == 3 && this.rb) {
            z4 = true;
        } else {
            z4 = false;
        }
        yd2Var3.l6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        yd2Var3.m6 = z5;
        if (bf2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        yd2Var3.n6 = z6;
        this.K9.b7 = O7();
        this.K9.c7 = b8();
        this.K9.d7 = a8();
        return this.K9.q0(ab7Var, (va7) this.P6.f(ab7Var.d1()), z);
    }

    public boolean U7() {
        if (this.m1.getKeyboardHeight() > bm.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void U8(TLRPC.ReactionCount reactionCount) {
        L5(true);
        l5a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Ga);
    }

    public final void U9(boolean z) {
        TLRPC.Chat chat;
        if (this.Ja == null && (chat = this.e) != null && bf2.k(chat) && this.a0 != null && !bf2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.l6, false);
            this.Ja = L1;
            if (L1 != null) {
                this.a0.G2(false, z);
            }
        }
    }

    public final boolean Ua(View view, RectF rectF) {
        if (rectF != null && this.A0 != null && view != null) {
            RectF rectF2 = this.Gc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void Ub(yd2 yd2Var) {
        if (getParentActivity() != null && yd2Var != null && yd2Var.R9 != null && yd2Var.getPrimaryMessageObject() != null && yd2Var.getPrimaryMessageObject().k != null && yd2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().a4.getBoolean("bizbothint", false)) {
            getMessagesController().a4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Rb) {
                this.Rb = true;
                if (this.O1 != null) {
                    return;
                }
                um5 um5Var = new um5(getParentActivity(), 3);
                um5Var.q(true);
                um5Var.L = Layout.Alignment.ALIGN_NORMAL;
                um5Var.d = -1L;
                um5Var.U = true;
                um5Var.e = true;
                um5Var.j(true);
                um5Var.r(8.0f);
                this.O1 = um5Var;
                um5Var.u(bm.V2(hi6.M0(2131748316, null)));
                this.O1.l(this.L);
                um5 um5Var2 = this.O1;
                um5Var2.h = um5.a(um5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, h3f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new hk1(this, yd2Var, (byte) 4));
            }
        }
    }

    public final void Uc() {
        int i;
        ms1 ms1Var = this.n3;
        if (ms1Var == null) {
            return;
        }
        ms1Var.setTranslationX(l7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.R9) + this.ba) - bm.M(4.0f)) + bm.M(28.0f));
        float i2 = Utilities.i(bm.A1(this.ba, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        ms1 ms1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ms1Var2.setVisibility(i);
        float U1 = bm.U1(0.5f, 1.0f, i2);
        this.n3.setScaleX(U1);
        this.n3.setScaleY(U1);
    }

    public final void V4() {
        yd2 yd2Var;
        fu1 fu1Var;
        int i;
        if (!this.Sc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof yd2) {
                        yd2Var = (yd2) childAt;
                        if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().k != null && yd2Var.getMessageObject().k.video_processing_pending) {
                            if (yd2Var.getCurrentPosition() != null) {
                                if (yd2Var.getMessageObject() != null && (yd2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = yd2Var.getCurrentPosition().l;
                                    if (yd2Var.getMessageObject().Q3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            yd2Var.getLocationInWindow(iArr);
                            float timeY = yd2Var.getTimeY() + iArr[1];
                            if (timeY >= bm.M(240.0f) && timeY <= (bm.q.y - bm.M(25.0f)) - bm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    yd2Var = null;
                    break;
                }
            }
            if (yd2Var != null) {
                this.Sc = true;
                fu1 fu1Var2 = new fu1(this, getParentActivity());
                fu1Var2.q(true);
                fu1Var2.L = Layout.Alignment.ALIGN_CENTER;
                fu1Var2.d = 3500L;
                fu1Var2.U = true;
                fu1Var2.e = true;
                fu1Var2.h = bm.M(150.0f);
                fu1Var2.r(8.0f);
                this.Q1 = fu1Var2;
                fu1Var2.u(hi6.M0(2131743156, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, h3f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                yd2Var.getLocationInWindow(iArr);
                this.R1 = yd2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-fu1Var.getTop()) - bm.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (yd2Var.S9 / 2.0f) + (-bm.M(16.0f)) + iArr[0] + yd2Var.U9);
                this.Q1.w();
                return;
            }
            bm.r(new xz(this, (byte) 12));
            bm.g3(new xz(this, (byte) 12), 2000L);
        }
    }

    public final void V5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = hi6.M0(2131745534, null);
        } else if (i == 9) {
            tL_message.message = hi6.M0(2131742350, null);
        } else {
            tL_message.message = hi6.M0(2131752646, null);
        }
        tL_message.id = 0;
        ab7 ab7Var = new ab7(this.currentAccount, tL_message, false, false);
        this.X3 = ab7Var;
        ab7Var.D = 10;
        ab7Var.U = bc2.b;
    }

    public final boolean V7() {
        if (bf2.V(this.e) && !g8() && this.g4 == 0 && getMessagesController().F3()) {
            return true;
        }
        return false;
    }

    public final void V8(yd2 yd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        s06 L = s06.L(this, yd2Var);
        j3a j3aVar = new j3a(getParentActivity(), this.Ga);
        L.p = new ln1(j3aVar, (byte) 0);
        if (z && getMessagesController().n4.w0.f) {
            L.b(2131231281, hi6.M0(2131742550, null), new qm1(this, str, (byte) 9), false);
        }
        L.b(2131232113, hi6.M0(2131742705, null), new un1(this, j3aVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232364, hi6.M0(2131742420, null), new qm1(this, str, (byte) 10), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new hk1(this, userArr, (byte) 7));
            } else {
                L.p(13, -1, hi6.M0(2131742751, null));
            }
        }
        j3aVar.e(L);
        j3aVar.f(yd2Var, characterStyle, null, false);
        showDialog(j3aVar);
    }

    public final void V9(ab7 ab7Var, boolean z, boolean z2) {
        if (ab7Var != null && ab7Var.s4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = ab7Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Va() {
        hs1 hs1Var;
        if (this.Gb != 0 && !this.Eb && (hs1Var = this.C0) != null) {
            hs1Var.G = true;
        }
        if (this.Jb) {
            this.Jb = false;
            K7();
        }
        this.Gb = 0;
        this.Hb = Integer.MIN_VALUE;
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
        if (this.J0 != null && V7()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && bf2.r0(chat)) {
                i3 = cyb.Bi;
            } else {
                i3 = cyb.xi;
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
        fd6 fd6Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        fd6Var.setVisibility(i4);
        bt1 bt1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        bt1Var5.setScaleX(f3);
        fd6 fd6Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        fd6Var2.setScaleX(f4);
        bt1 bt1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        bt1Var6.setScaleY(f5);
        fd6 fd6Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        fd6Var3.setScaleY(f8);
        bt1 bt1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        bt1Var7.setAlpha(f6);
        fd6 fd6Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        fd6Var4.setAlpha(f7);
    }

    public final void Vc() {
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
                er1 er1Var = new er1(this, getResourceProvider(), getParentActivity());
                this.i1 = er1Var;
                r9f.b(er1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new um1(this, (byte) 14));
            }
            er1 er1Var2 = this.i1;
            if (er1Var2 != null) {
                if (!z) {
                    er1Var2.setVisibility(8);
                    return;
                }
                er1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.t8.business_intro.title)) {
                    i = 2131749222;
                } else {
                    i = 2131749223;
                }
                String a0 = hi6.a0(null, null, i, rlc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    k19 k19Var = new k19(a0.substring(indexOf2, indexOf));
                    if (k19Var.c != -1) {
                        k19Var.c = -1;
                        k19Var.invalidateSelf();
                    }
                    k19Var.a(503316480);
                    k19Var.setBounds(0, 0, k19Var.getIntrinsicWidth(), bm.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(k19Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(um5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, h3f.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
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
            d8();
            es1 es1Var = this.A0;
            if (es1Var != null) {
                es1Var.invalidate();
            }
        }
    }

    public final void W5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = hi6.M0(2131742351, null);
        tL_message.id = 0;
        ab7 ab7Var = new ab7(this.currentAccount, tL_message, false, false);
        this.Y3 = ab7Var;
        ab7Var.D = 10;
        ab7Var.U = bc2.b;
    }

    public final aea W6() {
        ?? obj = new Object();
        int i = this.g4;
        if (i == 9) {
            obj.b = this.Va;
        }
        if (i == 5) {
            String str = this.f4;
            int c7 = c7();
            obj.c = str;
            obj.a = c7;
        }
        return new aea(obj);
    }

    public final boolean W7() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        lj7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.t8;
        messagesController.getClass();
        return lj7.Q2(userFull);
    }

    public final void W8(Object[] objArr, peb pebVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                m41 m41Var = new m41(pebVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744404;
                } else {
                    i = 2131744405;
                }
                e41 q = m41Var.q(document, hi6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final kr1 W9(yd2 yd2Var, CharacterStyle characterStyle) {
        u11 u11Var = this.Bc;
        if (u11Var != null) {
            u11Var.a(true);
            this.Bc = null;
        }
        if (characterStyle != null && yd2Var != null && yd2Var.getMessageObject() != null) {
            kr1 kr1Var = new kr1(this, yd2Var.getMessageObject().f1(), characterStyle, yd2Var, (byte) 0);
            this.Bc = kr1Var;
            return kr1Var;
        }
        this.Bc = null;
        return null;
    }

    public final void Wa() {
        int i;
        this.V4.clear();
        this.X4.clear();
        this.Z4 = 0;
        this.d5 = 0;
        this.e5 = 0;
        hd(0, true);
        py6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.T0(0, i, a);
        this.f5 = true;
        id();
    }

    public final void Wb(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = hi6.M0(2131752688, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752689, null);
        alertDialog$Builder.j(hi6.M0(2131751365, null), new oe(runnable, (byte) 5));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, getResourceProvider());
        }
    }

    public final void Wc() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.h1 == null) {
            return;
        }
        String str = null;
        if (bf2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !bf2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = hi6.a0(null, null, 2131743905, si3.s(-j2), hi6.E(j, ','));
                } else {
                    a0 = hi6.a0(null, null, 2131743888, si3.s(-j2));
                }
                SpannableStringBuilder T2 = bm.T2(j9b.V0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = hi6.M0(2131748190, null);
                }
                this.h1.b(true, true, T2, str, new View.OnClickListener(this) {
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
                                gw1Var.F9(j3);
                                return;
                            default:
                                gw1Var.G9(j3);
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
                    zb2 zb2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().N3()) {
                        i = 2131748299;
                    } else {
                        i = 2131748300;
                    }
                    zb2Var.b(z2, false, bm.V2(hi6.a0(null, null, i, si3.s(this.l6))), hi6.M0(2131748256, null), new f20((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    zb2 zb2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zb2Var2.b(z, false, bm.T2(j9b.V0(hi6.a0(null, null, 2131748298, si3.s(this.l6), hi6.E(this.t8.send_paid_messages_stars, ',')), 1.0f, null)), hi6.M0(2131748190, null), new View.OnClickListener(this) {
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
                                    gw1Var.F9(j32);
                                    return;
                                default:
                                    gw1Var.G9(j32);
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

    public final void X4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        ab7 ab7Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        ab7 ab7Var2 = this.H5;
        if (ab7Var2 != null && (message = ab7Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && ab7Var2 != null) {
            int i = ab7Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            bm.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (eb7.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    ws1 ws1Var = this.a0;
                    if (ws1Var != null) {
                        ws1Var.M3 = null;
                        ws1Var.N3 = true;
                    }
                    eb7 eb7Var = this.x5;
                    if (eb7Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = ws1Var.getFieldText();
                        ab7 ab7Var3 = this.F5;
                        if (ab7Var3 == this.m4) {
                            ab7Var = null;
                        } else {
                            ab7Var = ab7Var3;
                        }
                        eb7Var.e(i2, null, fieldText, ab7Var, this.D5, this.H5);
                    }
                    A6();
                    C6();
                }
            }
        }
    }

    public final boolean X5(android.view.View r93, boolean r94, boolean r95, float r96, float r97, boolean r98, boolean r99, boolean r100) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.X5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean X7() {
        int i = this.g4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void X8(int i) {
        fr5 fr5Var = this.parentLayout;
        if (fr5Var == null) {
            return;
        }
        e backgroundFragment = fr5Var.getBackgroundFragment();
        if (backgroundFragment instanceof gw1) {
            gw1 gw1Var = (gw1) backgroundFragment;
            if (gw1Var.a() == this.l6) {
                finishFragment();
                gw1Var.k(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(ca(i, this.l6));
    }

    public final void X9(ab7 ab7Var) {
        if (ab7Var != null && ab7Var.s4() && !ab7Var.u0) {
            ab7Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = ab7Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void Xa(ab7 ab7Var) {
        if (ab7Var == this.Nc) {
            this.Nc = null;
            Ad(true);
            return;
        }
        ij7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(ab7Var);
        }
    }

    public final void Xb(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            ps9.o(textPaint, bm.M(15.0f));
            SpannableStringBuilder V2 = bm.V2(hi6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, bm.M(120.0f), TextUtils.TruncateAt.END)));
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
                qm8 qm8Var = new qm8(b0.X(), b0.c, null, V2);
                qm8Var.c.f(i2, 24, 24, null);
                e41 b = b0.b(qm8Var, 1780);
                b.l = true;
                i31 i31Var = b.e;
                i31Var.pillStyle = true;
                i31Var.f();
                b.a = 1313167187;
                this.vb = b;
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
            e41 b2 = b02.b(new qm8(b02.X(), b02.c, mutate, V2), 1780);
            i31 i31Var2 = b2.e;
            b2.l = true;
            i31Var2.pillStyle = true;
            i31Var2.f();
            b2.a = 1313167187;
            if (i31Var2 instanceof qm8) {
                qm8 qm8Var2 = (qm8) i31Var2;
                qm8Var2.x = true;
                qm8Var2.a.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                ((LinearLayout.LayoutParams) qm8Var2.b.getLayoutParams()).leftMargin = bm.M(10.0f);
                qm8Var2.requestLayout();
            }
            this.vb = b2;
            b2.j();
        }
    }

    public final void Xc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Xc(boolean):void");
    }

    public final void Y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Y4():void");
    }

    public final int Y6(defpackage.ab7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Y6(ab7):int");
    }

    public final boolean Y7() {
        return !TextUtils.isEmpty(this.j4);
    }

    public final void Y8(int i) {
        if (this.fragmentView != null) {
            rg0 K6 = K6(i, false);
            if (K6 instanceof yd2) {
                yd2 yd2Var = (yd2) K6;
                yd9 yd9Var = yd2Var.O;
                TLRPC.MessagePeerReaction L1 = yd2Var.getMessageObject().L1();
                if (L1 != null && (yd9Var.H || L1.big)) {
                    td9.d(this, null, K6, null, 0.0f, 0.0f, xd9.d(L1.reaction), this.currentAccount, !L1.big ? 1 : 0);
                    td9.f();
                }
                yd9Var.H = false;
                ab7 ab7Var = yd2Var.T5;
                if (ab7Var != null) {
                    ab7Var.l5();
                }
            } else if (K6 instanceof lm1) {
                lm1 lm1Var = (lm1) K6;
                yd9 yd9Var2 = lm1Var.a0;
                TLRPC.MessagePeerReaction L12 = lm1Var.getMessageObject().L1();
                if (L12 != null && (yd9Var2.H || L12.big)) {
                    td9.d(this, null, K6, null, 0.0f, 0.0f, xd9.d(L12.reaction), this.currentAccount, !L12.big ? 1 : 0);
                    td9.f();
                }
                yd9Var2.H = false;
                ab7 ab7Var2 = lm1Var.d0;
                if (ab7Var2 != null) {
                    ab7Var2.l5();
                }
            }
        }
    }

    public final boolean Y9() {
        ab7 ab7Var;
        fn fnVar;
        ab7 ab7Var2;
        ImageReceiver photoImage;
        fn m;
        boolean z;
        yd2 yd2Var;
        boolean z2;
        if (this.A0 != null && ((ab7Var = MediaController.y().v0) == null || ab7.N4(ab7Var.k))) {
            um5 um5Var = this.I2;
            ArrayList arrayList = null;
            if (um5Var != null && um5Var.W && (yd2Var = this.ic) != null) {
                ImageReceiver photoImage2 = yd2Var.getPhotoImage();
                fnVar = photoImage2.m();
                if (fnVar != null) {
                    ab7Var2 = yd2Var.getMessageObject();
                    if (photoImage2.x() + yd2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O8 = z2;
                } else {
                    ab7Var2 = null;
                }
            } else {
                fnVar = null;
                ab7Var2 = null;
            }
            if (ab7Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof yd2) {
                        yd2 yd2Var2 = (yd2) childAt;
                        ab7 messageObject = yd2Var2.getMessageObject();
                        boolean i4 = messageObject.i4();
                        if (!messageObject.h4() && !messageObject.U4() && ((ab7.N4(messageObject.k) || i4) && messageObject.r0 == null && (m = (photoImage = yd2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (ab7Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.O8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    ab7Var2 = messageObject;
                                    fnVar = m;
                                    break;
                                }
                                ab7Var2 = messageObject;
                                fnVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (ab7Var2 != null && !MediaController.y().H(ab7Var2)) {
                D7(true);
                if (ab7Var2.i4()) {
                    boolean Q = MediaController.y().Q(ab7Var2);
                    MediaController y = MediaController.y();
                    if (Q) {
                        arrayList = i6(ab7Var2, false);
                    }
                    y.q0(arrayList, false);
                    return Q;
                }
                goa.C(true);
                ab7Var2.b0 = fnVar.n();
                ab7Var2.d0 = fnVar.o();
                fnVar.stop();
                if (PhotoViewer.O0(ab7Var2)) {
                    PhotoViewer.m9.M();
                }
                return MediaController.y().Q(ab7Var2);
            }
        }
        return false;
    }

    public final void Ya(ab7 ab7Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(ab7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            pu1 pu1Var = this.D0;
            if (pu1Var != null && !pu1Var.O) {
                pu1Var.s(pu1Var.K + indexOf);
            }
        }
    }

    public final void Yb() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = bf2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (bf2.N(chat2)) {
                    ni5 ni5Var = new ni5(a());
                    ni5Var.m0 = this;
                    presentFragment(ni5Var);
                    return;
                }
                return;
            } else if (bf2.w(1, chat2)) {
                ij1 ij1Var = new ij1(a());
                ij1Var.m0 = this;
                presentFragment(ij1Var);
                return;
            } else {
                return;
            }
        }
        this.Da = new vg2(this, this.Ga);
        this.A0.setOnInterceptTouchListener(new ao0((byte) 23));
        Gb(this.m1, false);
        showDialog(this.Da, new rm1(this, (byte) 1));
    }

    public final void Yc() {
        ab7 ab7Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                es1 es1Var = this.A0;
                if (es1Var != null) {
                    int childCount = es1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof yd2) {
                            ab7Var = ((yd2) childAt).getMessageObject();
                        } else {
                            ab7Var = null;
                        }
                        if (ab7Var != null && ab7Var.f1() < 0) {
                            long j = ab7Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.y();
                return;
            }
            ab7 ab7Var2 = SecretMediaViewer.d().g0;
            if (ab7Var2 != null && !ab7Var2.P3()) {
                MediaController.y();
                ab7Var2.f1();
            }
        }
    }

    public final void Z4(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        ze2 ze2Var = this.p8;
        if (ze2Var != null && (((str = this.z8) != null || this.A8) && this.f6)) {
            hvc.l(this.e, str, this.r8, Boolean.valueOf(!ze2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z8 = null;
            this.A8 = false;
            return;
        }
        if (this.z8 != null && z && (chatFull = this.s8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            zu2.u(null, 2131748631, m41.b0(this), 2131624081, 36);
            this.z8 = null;
        }
        this.q8 = !this.f6;
    }

    public final tm8 Z5(View view, xj1 xj1Var) {
        tm0 tm0Var;
        j55 j55Var;
        jm0 k;
        kva simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        m55 m55Var = this.K;
        if (m55Var != null) {
            m55 m55Var2 = this.J;
            if (m55Var2 == null) {
                m55Var2 = m55Var;
            }
            j55 j55Var2 = new j55(m55Var2, m55Var);
            tm0Var = new tm0(j55Var2, j55Var2, j55Var2);
            tm0Var.k = true;
            tm0Var.j = R6();
            gtc gtcVar = this.l1;
            gw1 gw1Var = this.Fa;
            if (gw1Var == null) {
                gw1Var = this;
            }
            uu1 uu1Var = gw1Var.m1;
            tm0Var.h = gtcVar;
            tm0Var.i = uu1Var;
            tm0Var.g = this.F;
            j55Var = j55Var2;
        } else {
            tm0Var = this.M;
            j55Var = null;
        }
        tm0 tm0Var2 = tm0Var;
        if (tm0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = q4e.k(this.Ga);
        }
        return new tm8(getParentActivity(), view, xj1Var, simpleMenuOverlay, tm0Var2, j55Var, k, this.x, this.Ga);
    }

    public final int Z6() {
        fr5 fr5Var = this.parentLayout;
        int i = 0;
        if (fr5Var == null || fr5Var.getFragmentStack() == null) {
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

    public final boolean Z7() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !Y7()) {
            return true;
        }
        return false;
    }

    public final void Z8(long j, boolean z, boolean z2) {
        if (!bm.F1(getParentActivity())) {
            return;
        }
        ttb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void Z9(ab7 ab7Var) {
        e eVar;
        gw1 gw1Var;
        fr5 fr5Var = this.parentLayout;
        if (fr5Var == null) {
            return;
        }
        long j = ab7Var.k.action.channel_id;
        if (fr5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        fr5 fr5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof gw1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = fr5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) fr5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof gw1) {
                    ((ActionBarLayout) fr5Var2).b(indexOf, new gw1(d37.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) fr5Var2).b(indexOf, new ProfileActivity(d37.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof fb2) {
                    ((ActionBarLayout) fr5Var2).b(indexOf, new fb2(d37.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ji2) {
                    if (((ji2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) fr5Var2).b(indexOf, new ji2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            gw1Var = this;
        } else {
            gw1Var = this;
            bm.f3(new bg7(gw1Var, eVar, ab7Var, fr5Var2, (byte) 27));
        }
        bm.g3(new gp0(gw1Var, j, (byte) 1), 1000L);
    }

    public final void Za(ab7 ab7Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(ab7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            pu1 pu1Var = this.D0;
            if (pu1Var != null && !pu1Var.O) {
                pu1Var.K(pu1Var.K + indexOf, true);
            }
        }
    }

    public final void Zb(boolean r31, defpackage.ab7 r32, defpackage.ab7 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.vv1 r38, boolean r39, long r40, defpackage.pd7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Zb(boolean, ab7, ab7, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, vv1, boolean, long, pd7, boolean):void");
    }

    public final void Zc(ab7 ab7Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new pg7(this, ab7Var, z, (byte) 9));
    }

    @Override
    public long a() {
        return this.l6;
    }

    public final void a5() {
        TLRPC.ChatFull N0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        if (this.N1 == null && bf2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            at1 at1Var = this.d1;
            if (at1Var == null || at1Var.getVisibility() != 0) {
                wm5 wm5Var = wm5.n;
                if (wm5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        wm5Var.b();
                        um5 um5Var = new um5(getParentActivity(), 3);
                        this.N1 = um5Var;
                        um5Var.j(true);
                        this.N1.q(true);
                        um5 um5Var2 = this.N1;
                        um5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        um5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new bn(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new dic(bm.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(bm.J2(hi6.M0(2131749163, null), spannableStringBuilder, "%s"));
                        um5 um5Var3 = this.N1;
                        um5Var3.h = um5.a(um5Var3.getText(), this.N1.getTextPaint());
                        um5 um5Var4 = this.N1;
                        um5Var4.d = -1L;
                        um5Var4.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
                        this.N1.l(this.L);
                        bm.g3(new iq1(this, (byte) 5), 300L);
                    }
                }
            }
        }
    }

    public final void a6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            tt1 tt1Var = new tt1(this, getParentActivity());
            this.M2 = tt1Var;
            tt1Var.setTag(1);
            this.b1.addView(this.M2, h3f.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new um1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(cyb.K0(false));
            bn8 bn8Var = new bn8(getParentActivity(), this.Ga);
            this.O2 = bn8Var;
            this.M2.addView(bn8Var, h3f.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(cyb.Qe));
            this.U2.setTypeface(bm.o());
            this.M2.addView(this.U2, h3f.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                fw1 fw1Var = new fw1(this, getParentActivity());
                fw1[] fw1VarArr = this.R2;
                fw1VarArr[i] = fw1Var;
                fw1Var.setTextSize(14);
                ezb.W(fw1VarArr[i], cyb.Qe, getResourceProvider());
                fw1VarArr[i].setTypeface(bm.o());
                this.M2.addView(fw1VarArr[i], h3f.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                ut1 ut1Var = new ut1((byte) 0, getParentActivity(), this);
                vva[] vvaVarArr = this.S2;
                vvaVarArr[i] = ut1Var;
                ut1Var.setTextSize(14);
                ezb.W(vvaVarArr[i], cyb.Re, getResourceProvider());
                this.M2.addView(vvaVarArr[i], h3f.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                uv1 uv1Var = new uv1(this, getParentActivity());
                uv1[] uv1VarArr = this.T2;
                uv1VarArr[i] = uv1Var;
                this.M2.addView(uv1Var, h3f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                vt1 vt1Var = new vt1(getParentActivity());
                mf0[] mf0VarArr = this.Q2;
                mf0VarArr[i] = vt1Var;
                vt1Var.setBlurAllowed(true);
                mf0VarArr[i].setRoundRadius(bm.M(2.0f));
                this.M2.addView(mf0VarArr[i], h3f.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    fw1VarArr[i].setVisibility(4);
                    uv1VarArr[i].setVisibility(4);
                    vvaVarArr[i].setVisibility(4);
                    mf0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232307);
            ImageView imageView2 = this.a3;
            int i2 = cyb.Oe;
            yxb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ezb.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(hi6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = cyb.r7;
            ezb.R(imageView4, cyb.c0(getThemedColor(i3) & 436207615, 1, -1), null, ezb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, h3f.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new um1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231992);
            ezb.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(hi6.M0(2131752000, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Ga);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(bm.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(cyb.Pe));
            this.M2.addView(this.Z2, h3f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            ezb.R(this.Y2, cyb.c0(getThemedColor(i3) & 436207615, 1, bm.M(14.0f)), null, ezb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, h3f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new um1(this, (byte) 13));
            gd(false);
        }
    }

    public final int a7() {
        return Math.max(this.d5, this.e5);
    }

    public final boolean a8() {
        rbc rbcVar = this.g2;
        if (rbcVar != null && rbcVar.U && rbcVar.a.f) {
            return true;
        }
        return false;
    }

    public final void a9() {
        T5(false);
        boolean z = this.fragmentBeginToShow;
        es1 es1Var = this.A0;
        if (!z) {
            es1Var.X1 = false;
            es1Var.Y1 = false;
            es1Var.setEmptyView(this.f1);
            es1 es1Var2 = this.A0;
            es1Var2.X1 = true;
            es1Var2.Y1 = true;
            return;
        }
        es1Var.setEmptyView(this.f1);
    }

    public final void aa(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Ya.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((ab7) arrayList.get(i)).s4()) {
                        i++;
                    }
                } else {
                    i = 0;
                }
                this.C0.g1(i, 0);
                this.A0.H0();
            }
        }
    }

    public final void ab() {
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

    public final void ac(boolean z, ab7 ab7Var, ArrayList arrayList, TLRPC.WebPage webPage, boolean z2, int i, vv1 vv1Var, boolean z3, long j, boolean z4) {
        Zb(z, ab7Var, null, arrayList, webPage, z2, i, vv1Var, z3, j, null, z4);
    }

    public final void ad(ab7 ab7Var, boolean z) {
        ab7 ab7Var2;
        if (this.D0 != null && this.fragmentView != null) {
            va7 va7Var = (va7) this.P6.f(ab7Var.d1());
            if (va7Var != null) {
                ArrayList arrayList = va7Var.d;
                gs1 gs1Var = this.B0;
                if (gs1Var != null) {
                    gs1Var.U(va7Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ab7) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((ab7) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            ab7 ab7Var3 = (ab7) this.G6[0].get(ab7Var.f1());
            if (z) {
                ab7Var.M1 = true;
                ab7Var.H = true;
            }
            if (this.D0.O) {
                to6 to6Var = this.Tb;
                if (to6Var != null) {
                    ab7Var2 = (ab7) to6Var.f(ab7Var.f1());
                } else {
                    ab7Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(ab7Var2);
                if (ab7Var2 != null && z) {
                    ab7Var2.M1 = true;
                    ab7Var2.H = true;
                }
                if (indexOf >= 0) {
                    pu1 pu1Var = this.D0;
                    pu1Var.g(pu1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(ab7Var3);
            if (indexOf2 >= 0) {
                pu1 pu1Var2 = this.D0;
                pu1Var2.g(pu1Var2.K + indexOf2);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.E5));
        hashSet.add(Integer.valueOf(cyb.u5));
        hashSet.add(Integer.valueOf(cyb.k5));
        hashSet.add(Integer.valueOf(cyb.c5));
        hashSet.add(Integer.valueOf(cyb.b5));
        hashSet.add(Integer.valueOf(cyb.R9));
        hashSet.add(Integer.valueOf(cyb.X9));
        hashSet.add(Integer.valueOf(cyb.ia));
        hashSet.add(Integer.valueOf(cyb.ca));
        hashSet.add(Integer.valueOf(cyb.ha));
        hashSet.add(Integer.valueOf(cyb.ga));
        hashSet.add(Integer.valueOf(cyb.fa));
        hashSet.add(Integer.valueOf(cyb.ea));
        hashSet.add(Integer.valueOf(cyb.da));
        hashSet.add(Integer.valueOf(cyb.Wc));
        hashSet.add(Integer.valueOf(cyb.ag));
        hashSet.add(Integer.valueOf(cyb.Ud));
        hashSet.add(Integer.valueOf(cyb.Td));
        hashSet.add(Integer.valueOf(cyb.D6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.sf));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.of));
        hashSet.add(Integer.valueOf(cyb.qf));
        hashSet.add(Integer.valueOf(cyb.pf));
        hashSet.add(Integer.valueOf(cyb.De));
        hashSet.add(Integer.valueOf(cyb.eg));
        hashSet.add(Integer.valueOf(cyb.Gl));
        hashSet.add(Integer.valueOf(cyb.gf));
        hashSet.add(Integer.valueOf(cyb.Pe));
        hashSet.add(Integer.valueOf(cyb.n7));
        hashSet.add(Integer.valueOf(cyb.q7));
        hashSet.add(Integer.valueOf(cyb.qj));
        hashSet.add(Integer.valueOf(cyb.pj));
        hashSet.add(Integer.valueOf(cyb.tf));
        hashSet.add(Integer.valueOf(cyb.Mf));
        hashSet.add(Integer.valueOf(cyb.Uf));
        hashSet.add(Integer.valueOf(cyb.Me));
        hashSet.add(Integer.valueOf(cyb.Nf));
        hashSet.add(Integer.valueOf(cyb.Je));
        hashSet.add(Integer.valueOf(cyb.He));
        hashSet.add(Integer.valueOf(cyb.Fe));
        hashSet.add(Integer.valueOf(cyb.Ee));
        hashSet.add(Integer.valueOf(cyb.p9));
        hashSet.add(Integer.valueOf(cyb.o9));
        hashSet.add(Integer.valueOf(cyb.k9));
        hashSet.add(Integer.valueOf(cyb.j9));
        hashSet.add(Integer.valueOf(cyb.i9));
        hashSet.add(Integer.valueOf(cyb.e9));
        hashSet.add(Integer.valueOf(cyb.g9));
        hashSet.add(Integer.valueOf(cyb.c9));
        hashSet.add(Integer.valueOf(cyb.d9));
        hashSet.add(Integer.valueOf(cyb.U8));
        hashSet.add(Integer.valueOf(cyb.T8));
        hashSet.add(Integer.valueOf(cyb.R8));
        hashSet.add(Integer.valueOf(cyb.O8));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.Cb));
        hashSet.add(Integer.valueOf(cyb.id));
        hashSet.add(Integer.valueOf(cyb.Ib));
        hashSet.add(Integer.valueOf(cyb.vd));
        hashSet.add(Integer.valueOf(cyb.ba));
        hashSet.add(Integer.valueOf(cyb.aa));
        hashSet.add(Integer.valueOf(cyb.Z9));
        hashSet.add(Integer.valueOf(cyb.Y9));
        hashSet.add(Integer.valueOf(cyb.Ac));
        hashSet.add(Integer.valueOf(cyb.bf));
        hashSet.add(Integer.valueOf(cyb.Cc));
        hashSet.add(Integer.valueOf(cyb.Bc));
        hashSet.add(Integer.valueOf(cyb.df));
        hashSet.add(Integer.valueOf(cyb.cf));
        hashSet.add(Integer.valueOf(cyb.gd));
        hashSet.add(Integer.valueOf(cyb.Ue));
        hashSet.add(Integer.valueOf(cyb.fd));
        hashSet.add(Integer.valueOf(cyb.Te));
        hashSet.add(Integer.valueOf(cyb.Bb));
        hashSet.add(Integer.valueOf(cyb.zc));
        hashSet.add(Integer.valueOf(cyb.Ab));
        hashSet.add(Integer.valueOf(cyb.yc));
        hashSet.add(Integer.valueOf(cyb.Fd));
        hashSet.add(Integer.valueOf(cyb.Lb));
        hashSet.add(Integer.valueOf(cyb.we));
        hashSet.add(Integer.valueOf(cyb.ve));
        hashSet.add(Integer.valueOf(cyb.wc));
        hashSet.add(Integer.valueOf(cyb.ue));
        hashSet.add(Integer.valueOf(cyb.vc));
        hashSet.add(Integer.valueOf(cyb.te));
        hashSet.add(Integer.valueOf(cyb.uc));
        hashSet.add(Integer.valueOf(cyb.se));
        hashSet.add(Integer.valueOf(cyb.tc));
        hashSet.add(Integer.valueOf(cyb.re));
        hashSet.add(Integer.valueOf(cyb.sc));
        hashSet.add(Integer.valueOf(cyb.qe));
        hashSet.add(Integer.valueOf(cyb.rc));
        hashSet.add(Integer.valueOf(cyb.pe));
        hashSet.add(Integer.valueOf(cyb.qc));
        hashSet.add(Integer.valueOf(cyb.oe));
        hashSet.add(Integer.valueOf(cyb.pc));
        hashSet.add(Integer.valueOf(cyb.ne));
        hashSet.add(Integer.valueOf(cyb.oc));
        hashSet.add(Integer.valueOf(cyb.me));
        hashSet.add(Integer.valueOf(cyb.nc));
        hashSet.add(Integer.valueOf(cyb.le));
        hashSet.add(Integer.valueOf(cyb.mc));
        hashSet.add(Integer.valueOf(cyb.ke));
        hashSet.add(Integer.valueOf(cyb.lc));
        hashSet.add(Integer.valueOf(cyb.je));
        hashSet.add(Integer.valueOf(cyb.kc));
        hashSet.add(Integer.valueOf(cyb.ge));
        hashSet.add(Integer.valueOf(cyb.ie));
        hashSet.add(Integer.valueOf(cyb.he));
        hashSet.add(Integer.valueOf(cyb.fe));
        hashSet.add(Integer.valueOf(cyb.gc));
        hashSet.add(Integer.valueOf(cyb.ee));
        hashSet.add(Integer.valueOf(cyb.fc));
        hashSet.add(Integer.valueOf(cyb.de));
        hashSet.add(Integer.valueOf(cyb.ec));
        hashSet.add(Integer.valueOf(cyb.ce));
        hashSet.add(Integer.valueOf(cyb.Xb));
        hashSet.add(Integer.valueOf(cyb.Wb));
        hashSet.add(Integer.valueOf(cyb.be));
        hashSet.add(Integer.valueOf(cyb.ae));
        hashSet.add(Integer.valueOf(cyb.Yb));
        hashSet.add(Integer.valueOf(cyb.ac));
        hashSet.add(Integer.valueOf(cyb.Zb));
        hashSet.add(Integer.valueOf(cyb.Xd));
        hashSet.add(Integer.valueOf(cyb.Wd));
        hashSet.add(Integer.valueOf(cyb.Zd));
        hashSet.add(Integer.valueOf(cyb.dc));
        hashSet.add(Integer.valueOf(cyb.Yd));
        hashSet.add(Integer.valueOf(cyb.Vd));
        hashSet.add(Integer.valueOf(cyb.cc));
        hashSet.add(Integer.valueOf(cyb.bc));
        hashSet.add(Integer.valueOf(cyb.Sd));
        hashSet.add(Integer.valueOf(cyb.Rd));
        hashSet.add(Integer.valueOf(cyb.Sb));
        hashSet.add(Integer.valueOf(cyb.Od));
        hashSet.add(Integer.valueOf(cyb.Rb));
        hashSet.add(Integer.valueOf(cyb.Nd));
        hashSet.add(Integer.valueOf(cyb.Md));
        hashSet.add(Integer.valueOf(cyb.Qb));
        hashSet.add(Integer.valueOf(cyb.Ld));
        hashSet.add(Integer.valueOf(cyb.Pb));
        hashSet.add(Integer.valueOf(cyb.Kd));
        hashSet.add(Integer.valueOf(cyb.Ob));
        hashSet.add(Integer.valueOf(cyb.Jd));
        hashSet.add(Integer.valueOf(cyb.Id));
        hashSet.add(Integer.valueOf(cyb.Gd));
        hashSet.add(Integer.valueOf(cyb.Cd));
        hashSet.add(Integer.valueOf(cyb.Kb));
        hashSet.add(Integer.valueOf(cyb.Bd));
        hashSet.add(Integer.valueOf(cyb.Kc));
        hashSet.add(Integer.valueOf(cyb.Ad));
        hashSet.add(Integer.valueOf(cyb.Jb));
        hashSet.add(Integer.valueOf(cyb.zd));
        hashSet.add(Integer.valueOf(cyb.hd));
        hashSet.add(Integer.valueOf(cyb.yd));
        hashSet.add(Integer.valueOf(cyb.xd));
        hashSet.add(Integer.valueOf(cyb.wd));
        hashSet.add(Integer.valueOf(cyb.ud));
        hashSet.add(Integer.valueOf(cyb.td));
        hashSet.add(Integer.valueOf(cyb.sd));
        hashSet.add(Integer.valueOf(cyb.rd));
        hashSet.add(Integer.valueOf(cyb.qd));
        hashSet.add(Integer.valueOf(cyb.ka));
        hashSet.add(Integer.valueOf(cyb.l7));
        hashSet.add(Integer.valueOf(cyb.tb));
        hashSet.add(Integer.valueOf(cyb.pd));
        hashSet.add(Integer.valueOf(cyb.od));
        hashSet.add(Integer.valueOf(cyb.Gb));
        hashSet.add(Integer.valueOf(cyb.nd));
        hashSet.add(Integer.valueOf(cyb.md));
        hashSet.add(Integer.valueOf(cyb.ld));
        hashSet.add(Integer.valueOf(cyb.Fb));
        hashSet.add(Integer.valueOf(cyb.Eb));
        hashSet.add(Integer.valueOf(cyb.kd));
        hashSet.add(Integer.valueOf(cyb.jd));
        hashSet.add(Integer.valueOf(cyb.Db));
        hashSet.add(Integer.valueOf(cyb.ed));
        hashSet.add(Integer.valueOf(cyb.dd));
        hashSet.add(Integer.valueOf(cyb.zb));
        hashSet.add(Integer.valueOf(cyb.yb));
        hashSet.add(Integer.valueOf(cyb.xb));
        hashSet.add(Integer.valueOf(cyb.wb));
        hashSet.add(Integer.valueOf(cyb.vb));
        hashSet.add(Integer.valueOf(cyb.ub));
        hashSet.add(Integer.valueOf(cyb.Sc));
        hashSet.add(Integer.valueOf(cyb.Qc));
        hashSet.add(Integer.valueOf(cyb.Pc));
        hashSet.add(Integer.valueOf(cyb.Xc));
        hashSet.add(Integer.valueOf(cyb.Vc));
        hashSet.add(Integer.valueOf(cyb.Uc));
        hashSet.add(Integer.valueOf(cyb.mb));
        hashSet.add(Integer.valueOf(cyb.lb));
        hashSet.add(Integer.valueOf(cyb.Oc));
        hashSet.add(Integer.valueOf(cyb.la));
        hashSet.add(Integer.valueOf(cyb.i8));
        hashSet.add(Integer.valueOf(cyb.h8));
        hashSet.add(Integer.valueOf(cyb.g8));
        hashSet.add(Integer.valueOf(cyb.f8));
        hashSet.add(Integer.valueOf(cyb.e8));
        hashSet.add(Integer.valueOf(cyb.d8));
        hashSet.add(Integer.valueOf(cyb.c8));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.ad));
        hashSet.add(Integer.valueOf(cyb.Zc));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.ja));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.v8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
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
        oga d = oga.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
        d.K = W6();
        d.S = j;
        d.T = i7();
        d.V = this.y5;
        getSendMessagesHelper().q0(d);
        if (this.g4 == 0) {
            aa(false);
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
        if (this.sb) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long e1 = ((ab7) arrayList.get(i3)).e1();
                if (j != e1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((ab7) arrayList.remove(i2));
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
                    arrayList3.add((ab7) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void b6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            zs1 zs1Var = new zs1(this, getParentActivity(), (byte) 1);
            this.g3 = zs1Var;
            zs1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Jd.s(4, false, false);
            this.g3.setClipToPadding(false);
            jo joVar = new jo(getParentActivity(), true, true, true);
            this.j3 = joVar;
            f73 f73Var = f73.h;
            joVar.b(0.25f, 280L, f73Var);
            this.j3.setTextSize(bm.M(15.0f));
            this.j3.setTypeface(bm.o());
            ezb.U(this.j3, cyb.kf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, h3f.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, h3f.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            jo joVar2 = new jo(getParentActivity(), true, false, true);
            this.k3 = joVar2;
            joVar2.b(0.0f, 420L, f73Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(bm.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(bm.o());
            ezb.U(this.k3, cyb.i6, getResourceProvider());
            jo joVar3 = this.k3;
            if (this.Gd.f) {
                i = 2131745458;
            } else {
                i = 2131745457;
            }
            joVar3.setText(hi6.M0(i, null));
            jo joVar4 = this.k3;
            joVar4.n = false;
            joVar4.setPadding(bm.M(15.33f), 0, bm.M(15.33f), 0);
            this.k3.setOnClickListener(new um1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, h3f.e(-2, -1, 117));
            jo joVar5 = new jo(getParentActivity(), true, true, true);
            this.l3 = joVar5;
            joVar5.setGravity(17);
            this.l3.setTypeface(bm.o());
            ezb.U(this.l3, cyb.mf, getResourceProvider());
            this.l3.setTextSize(bm.M(15.0f));
            jo joVar6 = this.l3;
            int i3 = cyb.X5;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = cyb.c6;
            ezb.R(joVar6, cyb.d0(themedColor, cyb.s(themedColor2, getThemedColor(i4))), ezb.M(i3), ezb.p(i3, i4), getResourceProvider());
            jo joVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745523;
            } else {
                i2 = 2131745506;
            }
            joVar7.setText(hi6.M0(i2, null));
            this.l3.setOnClickListener(new um1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, h3f.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!bf2.T(chat) || this.e.megagroup) && this.g4 != 7 && !bf2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232427);
                ezb.s(this.i3, cyb.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = cyb.t8;
                ezb.R(imageView2, cyb.c0(getThemedColor(i5), 1, -1), null, ezb.M(i5), getResourceProvider());
                this.g3.addView(this.i3, h3f.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new um1(this, (byte) 4));
                this.i3.setContentDescription(hi6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232086);
                ezb.s(this.h3, cyb.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = cyb.t8;
                ezb.R(imageView4, cyb.c0(getThemedColor(i6), 1, -1), null, ezb.M(i6), getResourceProvider());
                this.g3.addView(this.h3, h3f.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new um1(this, (byte) 5));
                this.h3.setContentDescription(hi6.M0(2131748786, null));
            }
        }
    }

    public final defpackage.yl8 b7(defpackage.ab7 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.b7(ab7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):yl8");
    }

    public final boolean b8() {
        rbc rbcVar = this.g2;
        if (rbcVar != null) {
            return rbcVar.c;
        }
        if (bf2.c0(this.e) && H4()) {
            return true;
        }
        return false;
    }

    public final void b9() {
        long j;
        Integer valueOf = Integer.valueOf(this.n6);
        ArrayList arrayList = this.z6;
        arrayList.add(valueOf);
        if (this.g4 == 7) {
            ml5 a = ml5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            lj7 messagesController = getMessagesController();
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
        } else if (this.M7 != 0 && (!g8() || this.M7 == this.e8 || this.x4)) {
            this.P7 = this.M7;
            int i9 = this.B7;
            if (i9 != 0) {
                this.d7 = i9;
                lj7 messagesController2 = getMessagesController();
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
                lj7 messagesController3 = getMessagesController();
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
            lj7 messagesController4 = getMessagesController();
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
            if (g8() && !this.x4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.n6));
            lj7 messagesController5 = getMessagesController();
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

    public final boolean ba() {
        ws1 ws1Var = this.a0;
        boolean z = ws1Var.o3;
        if (z) {
            ws1Var.g2();
            this.S3 = true;
        }
        bm.j3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void bb(boolean z) {
        ab7 ab7Var = this.c8;
        if (ab7Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.a8 = 0;
                this.c7 = 0;
            }
            this.W7 = 0;
            this.X7 = false;
            Ya(ab7Var);
            this.c8 = null;
        }
    }

    public final void bc(ArrayList arrayList) {
        ac(true, null, arrayList, null, true, 0, null, false, 0L, true);
    }

    public final void bd() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        es1 es1Var = this.A0;
        os1 os1Var = this.X1;
        if ((os1Var != null && os1Var.K) || ((o8Var = this.i9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        es1Var.setImportantForAccessibility(i);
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
        pj7 pj7Var;
        if (this.d4 == 2 && (pj7Var = this.b4) != null) {
            String str = this.J3;
            ca7 ca7Var = pj7Var.F;
            if (!TextUtils.equals(pj7Var.y, str)) {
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
                bm.r(ca7Var);
                pfb pfbVar = pj7Var.E;
                if (pfbVar != null && pfbVar.I != 0) {
                    ConnectionsManager.getInstance(pfbVar.c).cancelRequest(pfbVar.I, true);
                    pfbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    pj7Var.y = str;
                    pj7Var.E = new pfb(pj7Var.r, str2, trim);
                    if (z) {
                        ca7Var.run();
                    } else {
                        bm.g3(ca7Var, 1000L);
                    }
                }
                pfb pfbVar2 = pj7Var.E;
                if (pfbVar2 != null && pfbVar2.J > 0) {
                    pj7Var.f();
                }
            }
        }
    }

    public final void c6() {
        if (this.s2 == null && this.I1 == null) {
            qo4 qo4Var = new qo4(getParentActivity(), this.Ga);
            this.r2 = qo4Var;
            qo4Var.setViewType(7);
            wcb wcbVar = new wcb(getParentActivity(), this.r2, 1, null);
            this.s2 = wcbVar;
            wcbVar.setClickable(true);
            this.s2.d.setText(hi6.M0(2131747813, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            fl5 fl5Var = new fl5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = fl5Var;
            fl5Var.setOnHashtagClickListener(new pm1(this, (byte) 1));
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
        if (this.m0 != null && h8()) {
            return true;
        }
        return false;
    }

    public final void c9(View view, boolean[] zArr, o8 o8Var, View view2) {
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

    @Override
    public final boolean canBeginSlide() {
        sac sacVar;
        la9 la9Var;
        zx1 zx1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((sacVar = this.n0) == null || (sacVar.y <= 0.0f && !sacVar.c0)) && !this.A9 && !this.Gd.f && this.M9)) {
            ws1 ws1Var = this.a0;
            if (!ws1Var.u3 && ((!ws1Var.d1 || (zx1Var = ws1Var.f1) == null || zx1Var.getVisibility() != 0) && ((!ws1Var.J0() || !ws1Var.m0.w) && !e.hasSheets(ws1Var.E3) && this.pa == 0.0f && ((la9Var = this.za) == null || !la9Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.cb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void cc(ab7 ab7Var) {
        ac(true, ab7Var, null, null, true, 0, null, false, 0L, true);
    }

    public final void cd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((ab7) arrayList.get(i), false, z);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.createView(android.content.Context):android.view.View");
    }

    public final void d5() {
        this.U.d();
        fd();
        Nc();
        x5();
        u5();
        z5();
        y5();
        C5();
        L7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Qb != z) {
            this.Qb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView d6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        bm.r(this.Q8);
        if (this.K8 == null) {
            zs1 zs1Var = new zs1(this, getParentActivity(), (byte) 2);
            this.K8 = zs1Var;
            zs1Var.setOutlineProvider(new lm0(this, (byte) 3));
            this.K8.setClipToOutline(true);
            this.K8.setWillNotDraw(false);
            gy gyVar = new gy(getParentActivity());
            this.M8 = gyVar;
            gyVar.setBackgroundColor(0);
            if (z) {
                this.K8.addView(this.M8, h3f.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.N8 = textureView;
            textureView.setOpaque(false);
            this.M8.addView(this.N8, h3f.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.K8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.K8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.K8, 1, new FrameLayout.LayoutParams(bm.e3(b8(), Q7()), bm.e3(b8(), Q7())));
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
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && goa.c()) {
            Boolean bool = this.fc;
            if (bool == null) {
                bool = Boolean.valueOf(ye6.e(360928));
                this.fc = bool;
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
                if ((!z3 || ((this.d7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.Y6 && f2 > this.R9 && (!arrayList.isEmpty() ? i2 != 0 : this.ec)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.f1) == null || frameLayout.getVisibility() != 0 || this.f1.getChildCount() <= 0) {
                    if (!z && this.f7 == 0) {
                        W4(this.fragmentBeginToShow);
                    }
                    if (goa.o() != 0 && !this.ta && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Ga.m();
                        uu1 uu1Var = this.m1;
                        if (uu1Var != null) {
                            m = uu1Var.getBackgroundImage();
                        }
                        if (m instanceof xn7) {
                            xn7 xn7Var = (xn7) m;
                            if (xn7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    xn7Var.d();
                                    if (xn7Var.F) {
                                        xn7Var.f = 1.0f - ((xn7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        xn7Var.d = true;
                                    }
                                }
                                xn7Var.F = z2;
                                xn7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                xn7Var.E = f3;
                                xn7Var.A();
                            } else if (z2) {
                                xn7Var.A();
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

    public final void d9(long j) {
        getMediaDataController().J0(j, j, true, this.classGuid, null);
    }

    public final void db() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.M7 = 0;
        this.C7 = false;
        this.D7 = true;
        this.z6.clear();
    }

    public final void dc(ab7 ab7Var, vv1 vv1Var) {
        ac(true, ab7Var, null, null, true, 0, vv1Var, false, 0L, true);
    }

    public final void dd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.dd():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        ab7 ab7Var;
        TLRPC.MessageReplies messageReplies;
        ab7 ab7Var2;
        fr5 fr5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        yr1 yr1Var;
        ws1 ws1Var;
        TLRPC.Chat chat;
        xw3 editField;
        boolean z2;
        boolean z3;
        peb pebVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        ws1 ws1Var2;
        gw1 gw1Var = this;
        if (i == rv7.C) {
            gw1Var.t6(objArr);
            return;
        }
        if (i == rv7.o4) {
            es1 es1Var = gw1Var.A0;
            if (es1Var != null) {
                es1Var.m1();
            }
            ba7 ba7Var = gw1Var.oa;
            if (ba7Var != null) {
                ba7Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == rv7.H) {
                if (((Integer) objArr[0]).intValue() == gw1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        gw1Var.finishFragment();
                        i5.b(gw1Var.currentAccount);
                    }
                }
            } else if (i == rv7.v3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                o51 o51Var = gw1Var.Y1;
                if (o51Var != null && o51Var.isShowing()) {
                    gw1Var.Y1.W(true);
                }
                if (z2 && (ws1Var2 = gw1Var.a0) != null && ws1Var2.T0()) {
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
                        if ((dialog instanceof peb) && (tL_messages_stickerSet = (pebVar = (peb) dialog).I1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            pebVar.I1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (pebVar.j1 != null) {
                                pebVar.Q0();
                                pebVar.O0();
                                pebVar.j1.f();
                            }
                            pebVar.N0();
                            py6.d0(pebVar.a).s1(pebVar.I1);
                            pebVar.y0();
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
                                    m41 m41Var = new m41(pebVar.c, gw1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744404;
                                    } else {
                                        i3 = 2131744405;
                                    }
                                    e41 q = m41Var.q(document, hi6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final peb pebVar2 = new peb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Ga);
                            final boolean z6 = z3;
                            gw1Var = this;
                            pebVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    gw1.this.W8(objArr, pebVar2, z6, stickerSet2);
                                }
                            });
                            gw1Var.showDialog(pebVar2);
                        }
                    }
                }
            } else if (i == rv7.n4) {
                es1 es1Var2 = gw1Var.A0;
                if (es1Var2 != null) {
                    es1Var2.m1();
                }
                TextView textView = gw1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    vva vvaVar = gw1Var.S2[i5];
                    if (vvaVar != null) {
                        vvaVar.invalidate();
                    }
                }
                os1 os1Var = gw1Var.X1;
                if (os1Var != null) {
                    os1Var.getListView().m1();
                }
                cv cvVar = gw1Var.a4;
                if (cvVar != null) {
                    cvVar.m1();
                }
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                ws1 ws1Var3 = gw1Var.a0;
                if (ws1Var3 != null && (editField = ws1Var3.getEditField()) != null) {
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
            } else if (i == rv7.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == rv7.i1) {
                Long l = (Long) objArr[0];
                if (gw1Var.s8 != null && (chat = gw1Var.e) != null && chat.id == l.longValue()) {
                    gw1Var.s8.online_count = ((Integer) objArr[1]).intValue();
                    yr1 yr1Var2 = gw1Var.p1;
                    if (yr1Var2 != null) {
                        yr1Var2.m();
                        gw1Var.p1.n(false);
                    }
                }
            } else if (i == rv7.F) {
                if (((Long) objArr[0]).longValue() == gw1Var.l6 && (ws1Var = gw1Var.a0) != null) {
                    ws1Var.G2(false, true);
                }
            } else if (i == rv7.l3) {
                ws1 ws1Var4 = gw1Var.a0;
                if (ws1Var4 != null) {
                    ws1Var4.H2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = lj7.w5;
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
                    gw1Var.xd(true);
                }
                if (!gw1Var.g8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (gw1Var.e != null && (yr1Var = gw1Var.p1) != null) {
                        yr1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    gw1Var.s();
                    gw1Var.Hd(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && gw1Var.e != null) {
                    gw1Var.W7();
                    TLRPC.Chat M02 = gw1Var.getMessagesController().M0(Long.valueOf(gw1Var.e.id));
                    if (M02 != null) {
                        gw1Var.e = M02;
                        gw1Var.W7();
                        z = !gw1Var.g8();
                        gw1Var.Oc(false);
                        ws1 ws1Var5 = gw1Var.a0;
                        if (ws1Var5 != null) {
                            ws1Var5.L1(gw1Var.currentAccount, gw1Var.l6);
                        }
                        c64 c64Var = gw1Var.T3;
                        if (c64Var != null) {
                            c64Var.i();
                        }
                    }
                }
                TLRPC.User user = gw1Var.f;
                if (user != null && rlc.w(user) && (X12 = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.f.id))) != null) {
                    gw1Var.f = X12;
                }
                if (gw1Var.g2 != null) {
                    boolean H4 = gw1Var.H4();
                    rbc rbcVar = gw1Var.g2;
                    if (rbcVar.c != H4) {
                        rbcVar.setTabsEnabled(H4);
                        if (gw1Var.n0 != null && !gw1Var.h8()) {
                            gw1Var.n0.d();
                        }
                        gw1Var.Ed();
                    }
                }
                yr1 yr1Var3 = gw1Var.p1;
                if (yr1Var3 != null && z) {
                    yr1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    gw1Var.Ad(true);
                }
                t7 t7Var = gw1Var.j0;
                if (t7Var != null) {
                    if (bf2.T(gw1Var.e) && !bf2.p0(gw1Var.e)) {
                        long j2 = gw1Var.e.linked_monoforum_id;
                        if (j2 != 0 && bf2.z(gw1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.Q(70, z4);
                }
            } else if (i == 1) {
                bg4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!gw1Var.rb) {
                    if (longValue == gw1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = gw1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !gw1Var.isPaused && LaunchActivity.S() == gw1Var && gw1Var.x5 == null && !arrayList.isEmpty() && ((ab7) arrayList.get(0)).f1() < 0) {
                                int f1 = ((ab7) arrayList.get(0)).f1();
                                if (((ab7) arrayList.get(0)).k != null && ((ab7) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                gw1Var.wa(f1, z5);
                            }
                            bg4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !gw1Var.yd && gw1Var.f != null && gw1Var.a() != gw1Var.getUserConfig().e() && (Y1 = gw1Var.getMessagesController().Y1(gw1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    ab7 ab7Var3 = (ab7) arrayList.get(i4);
                                    if (ab7Var3.f1() > 0 && !ab7Var3.P3() && !ab7Var3.s4()) {
                                        gw1Var.yd = true;
                                        gw1Var.getMessagesController().f3(gw1Var.f, gw1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            gw1Var.Na(arrayList, true);
                        }
                    } else if (bf2.T(gw1Var.e) && !gw1Var.e.megagroup && (chatFull = gw1Var.s8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            ab7 ab7Var4 = (ab7) arrayList.get(i9);
                            if (ab7Var4.f4()) {
                                gw1Var.N6.put(ab7Var4.f1(), ab7Var4);
                            }
                        }
                        gw1Var.H5();
                    }
                    bg4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == rv7.E) {
                gw1Var.U9(true);
            } else if (i == rv7.D) {
                gw1Var.y4();
            } else if (i == rv7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == gw1Var.l6) {
                        gw1Var.finishFragment();
                    }
                } else if (bm.R1() && (fr5Var = gw1Var.parentLayout) != null && fr5Var.getFragmentStack().size() > 1) {
                    gw1Var.finishFragment();
                } else {
                    gw1Var.removeSelfFromStack(true);
                }
            } else if (i == rv7.t) {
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
                int i10 = rv7.A;
                SparseArray[] sparseArrayArr = gw1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = gw1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (ab7Var2 = (ab7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && ab7Var2.y2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (gw1Var.I5) {
                            cn1 cn1Var = gw1Var.D4;
                            if (cn1Var != null) {
                                bm.r(cn1Var);
                                gw1Var.D4 = null;
                            }
                            ab7Var2.k.replies.read_max_id = intValue3;
                        } else {
                            cn1 cn1Var2 = new cn1(gw1Var, ab7Var2, intValue3);
                            gw1Var.D4 = cn1Var2;
                            bm.g3(cn1Var2, 500L);
                        }
                    }
                } else if (i == rv7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = gw1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (ab7Var = (ab7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = ab7Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = gw1Var.getMessagesController().y1(bf2.M(gw1Var.e, gw1Var.getMessagesController().N0(gw1Var.e.id), false));
                            int size3 = ab7Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (ab7.C1(ab7Var.k.replies.recent_repliers.get(i11)) == ab7.C1(y1)) {
                                    ab7Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            ab7Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = ab7Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = rv7.z;
                    int i13 = rv7.y;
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
                                    ab7 ab7Var5 = (ab7) arrayList2.get(i15);
                                    int f12 = ab7Var5.f1();
                                    if (!ab7Var5.P3() && f12 > 0 && f12 <= gw1Var.A4) {
                                        if (!ab7Var5.H4()) {
                                            break;
                                        }
                                        ab7Var5.M5();
                                        pu1 pu1Var = gw1Var.D0;
                                        if (pu1Var != null) {
                                            pu1Var.H(ab7Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > gw1Var.B4) {
                                gw1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    ab7 ab7Var6 = (ab7) arrayList2.get(i16);
                                    int f13 = ab7Var6.f1();
                                    if (ab7Var6.P3() && f13 > 0 && f13 <= gw1Var.B4) {
                                        if (!ab7Var6.H4()) {
                                            break;
                                        }
                                        ab7Var6.M5();
                                        pu1 pu1Var2 = gw1Var.D0;
                                        if (pu1Var2 != null) {
                                            pu1Var2.M(ab7Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        gw1Var.o6(i, objArr);
        gw1Var.p6(i, objArr);
        gw1Var.q6(i, objArr);
        gw1Var.r6(i, objArr);
        gw1Var.s6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        o51 o51Var = this.Y1;
        if (o51Var != null && this.visibleDialog == o51Var) {
            o51Var.p1.r0(false);
            this.Y1.d();
            this.Y1.p1.B0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.Da && !(dialog instanceof fy0) && super.dismissDialogOnPause(dialog)) {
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
                ya("");
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                sb(null, X1);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (M0 = getMessagesController().M0(Long.valueOf(j2))) != null) {
            ya("");
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            sb(M0, null);
        }
    }

    public final void e6() {
        if (this.m1 != null && this.Z1 == null && getParentActivity() != null) {
            this.Z1 = new m7((byte) 1, getParentActivity(), this);
            K7();
            TextView textView = new TextView(getParentActivity());
            this.bd = textView;
            int i = cyb.Re;
            ezb.X(textView, i, getResourceProvider());
            this.bd.setTextSize(1, 14.0f);
            this.bd.setGravity(17);
            this.bd.setPadding(bm.M(16.0f), bm.M(10.0f), bm.M(16.0f), bm.M(10.0f));
            this.bd.setText(hi6.M0(2131744907, null));
            this.b1.addView(this.bd, h3f.o(-1, -2));
            this.b1.i(2, this.bd);
            this.b1.h(this.bd);
            this.b1.j(this.bd, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, h3f.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = cyb.k7;
            ezb.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float M = bm.M(18.0f);
            int M2 = bm.M(4.0f);
            ezb.R(textView3, cyb.T(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, ezb.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(bm.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, h3f.e(-1, -1, 51));
            this.c2.setOnClickListener(new um1(this, (byte) 7));
            fd6 fd6Var = new fd6(getParentActivity(), this.Ga);
            this.i2 = fd6Var;
            ezb.X(fd6Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            ezb.G(this.i2, cyb.Rl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            this.b1.addView(this.i2, h3f.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = cyb.Se;
            ezb.X(textView4, i3, getResourceProvider());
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
            ezb.R(textView5, cyb.T(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, ezb.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, h3f.e(-1, -1, 51));
            this.a2.setOnClickListener(new um1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            ezb.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(bm.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(hi6.M0(2131745723, null));
            ezb.R(this.d2, cyb.c0(getThemedColor(i3) & 436207615, 3, -1), null, ezb.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, h3f.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new um1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231992);
            this.j2.setContentDescription(hi6.M0(2131752000, null));
            ImageView imageView2 = this.j2;
            int i4 = cyb.c6;
            ezb.R(imageView2, cyb.K(getThemedColor(i4), 0, 0), null, ezb.M(i4), getResourceProvider());
            ezb.s(this.j2, cyb.Oe, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, h3f.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new um1(this, (byte) 10));
        }
    }

    public final int e7(int i) {
        return (int) zu2.B((((this.A0.getMeasuredHeight() - this.db) - this.R9) - this.w.e()) - bm.M(53.0f), i, 2.0f, -bm.M(2.0f));
    }

    public final boolean e8() {
        if (this.f != null && this.h == null && this.g4 == 0 && getMessagesController().r2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void e9() {
        if (this.o5) {
            this.o5 = false;
            MediaController y = MediaController.y();
            if (y.I() && !y.J() && y.f1 == this.classGuid) {
                y.B0(false);
            }
        }
    }

    public final void ea() {
        T4(5, this.e1, true);
        T4(1, this.a0, false);
        T4(4, this.g3, true);
        T4(3, this.d1, false);
        T4(2, this.T, false);
        float f = this.Ed.e;
        yvf yvfVar = this.Jd;
        float z = d37.z(1.0f, f, 1.0f - ((float[]) yvfVar.b)[5], 1.0f);
        hw1 hw1Var = this.e1;
        if (hw1Var != null) {
            hw1Var.setTotalVisibilityFactor(z);
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.setTranslationY(bm.M(54.0f) * z);
        }
        zs1 zs1Var = this.g3;
        if (zs1Var != null) {
            zs1Var.setTranslationY(bm.M(54.0f) * z);
        }
        at1 at1Var = this.d1;
        if (at1Var != null) {
            at1Var.setTranslationY(bm.M(54.0f) * z);
        }
        zs1 zs1Var2 = this.T;
        if (zs1Var2 != null) {
            zs1Var2.setTranslationY(bm.M(54.0f) * z);
        }
        ac2 ac2Var = this.U;
        if (ac2Var != null) {
            ac2Var.setInputBubbleAlpha((int) ((1.0f - z) * 255.0f));
            this.U.setInputBubbleTranslationY(bm.M(54.0f) * z);
        }
        Rc();
        at1 at1Var2 = this.d1;
        on0 on0Var = this.Cd;
        if (at1Var2 != null) {
            at1Var2.setTotalVisibilityFactor((1.0f - on0Var.e) * ((float[]) yvfVar.b)[3]);
        }
        hf2 hf2Var = this.ra;
        if (hf2Var != null) {
            float f2 = on0Var.e;
            if (hf2Var.T != f2) {
                hf2Var.T = f2;
                this.fragmentView.invalidate();
            }
        }
        B5();
    }

    public final void eb() {
        this.zc = null;
        this.xc = 0;
        this.yc = -1;
        this.Ac = null;
        this.Bc = null;
        this.y1.d(false);
    }

    public final void ec(pd7 pd7Var) {
        Zb(true, null, null, null, null, true, 0, null, false, 0L, pd7Var, true);
    }

    public final void ed() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.y1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.F9 && !x7() && !this.a0.W0() && !this.rb && (!this.H3 || getMediaDataController().Z0.isEmpty())) {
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
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.extendActionMode(android.view.Menu):boolean");
    }

    @Override
    public final TLRPC.Chat f() {
        return this.e;
    }

    public final void f5() {
        ab7 ab7Var;
        if (!this.R4 && (ab7Var = this.c8) != null) {
            if (this.M6.indexOf(ab7Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            on1 on1Var = new on1(this, (byte) 13);
            this.Q4 = on1Var;
            bm.f3(on1Var);
        }
    }

    public final void f6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                a6();
            }
            rbc rbcVar = new rbc(getParentActivity(), this, this.currentAccount, a(), H4(), getResourceProvider());
            this.g2 = rbcVar;
            rbcVar.S = new iq1(this, (byte) 3);
            rbcVar.setSideMenuBackgroundDrawable(this.L.c(rbcVar, q4e.o(this.Ga), false));
            rbc rbcVar2 = this.g2;
            rbcVar2.setTopMenuBackgroundDrawable(this.L.c(rbcVar2, q4e.o(this.Ga), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new iq1(this, (byte) 4));
            this.g2.setOnTopicSelected(new ym1(this, (byte) 3));
            this.g2.setOnDialogSelected(new ym1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, h3f.f(-1.0f, -1, 51, 0, -bm.M(5.0f), 0, 0));
            this.g2.m();
            Ed();
            os1 os1Var = this.X1;
            if (os1Var != null) {
                os1Var.bringToFront();
            }
        }
    }

    public final int f7(ab7 ab7Var) {
        return e7(U6(ab7Var, !TextUtils.isEmpty(this.i8))) - nb(ab7Var);
    }

    public final boolean f8() {
        if (getUserConfig().e() == a() && !getMessagesController().F1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void f9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            py6.d0(this.currentAccount).H0(false, true, null);
            ia(user.id, this.D8, false);
        }
    }

    public final void fa(boolean z, boolean z2) {
        if (this.S3) {
            bm.g3(new xz(this, (byte) 19), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.rb) {
            bm.Y2(getParentActivity(), this.classGuid);
        }
    }

    public final void fb(defpackage.yd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.fb(yd2):void");
    }

    public final void fc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        ac(z, null, null, webPage, true, 0, null, z2, 0L, true);
    }

    public final void fd() {
        c12 c12Var = this.y1;
        zy zyVar = this.w;
        if (c12Var != null) {
            this.y1.setTranslationY((((-zyVar.d()) - this.U.getInputBubbleHeight()) - q7(nbc.c)) - bm.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-zyVar.d()) - bm.M(16.0f));
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        o8 o8Var = this.i9;
        if (o8Var != null) {
            o8Var.e = false;
            L5(true);
        }
    }

    public final void g5(boolean z) {
        if (this.F5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i < arrayList.size()) {
                    ab7 ab7Var = (ab7) arrayList.get(i);
                    if (ab7Var != null && ab7Var.f1() == this.F5.f1() && ab7.B0(ab7Var.k) == ab7.B0(this.F5.k)) {
                        this.F5 = ab7Var;
                        vv1 vv1Var = this.D5;
                        if (vv1Var != null) {
                            vv1Var.a(ab7Var);
                        }
                        if (z) {
                            eb7 eb7Var = this.x5;
                            if (eb7Var != null) {
                                ab7 ab7Var2 = this.F5;
                                va7 va7Var = this.B5;
                                if (va7Var == null) {
                                    va7Var = S6(ab7Var2.d1());
                                }
                                eb7Var.f(ab7Var2, va7Var, this.l6, this.D5);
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
                it1 it1Var = new it1(this, getParentActivity(), this, this.Ga);
                this.e2 = it1Var;
                this.b1.addView(it1Var, h3f.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int g7(View view) {
        bg4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
        return (this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom();
    }

    public final boolean g8() {
        if (this.m4 != null) {
            return true;
        }
        return false;
    }

    public final void g9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = lj7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new wp1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ga() {
        this.R4 = true;
        vu1 vu1Var = this.w9;
        bm.r(vu1Var.f0);
        vu1Var.z = false;
        oo1 oo1Var = new oo1(this, (byte) 2);
        int i = this.W7;
        if (i != 0) {
            qb(i, 0, false, this.V7 ? 1 : 0, true, 0, null, null, oo1Var);
            return;
        }
        int i2 = this.U7;
        if (i2 > 0) {
            qb(i2, 0, true, this.V7 ? 1 : 0, true, 0, null, null, oo1Var);
            return;
        }
        pb(!this.Zb, oo1Var);
        this.Zb = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void gb() {
        xn7 k;
        ew1 ew1Var = this.Ga;
        if (ew1Var != null) {
            Drawable m = ew1Var.m();
            if (this.fragmentView != null) {
                m = this.m1.getBackgroundImage();
            }
            if (m instanceof ba2) {
                m = ((ba2) m).c(true);
            }
            if (m instanceof xn7) {
                ((xn7) m).y(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof z97) && (k = ((z97) themedDrawable).k()) != null) {
                k.y(false);
            }
        }
    }

    public final void gc(boolean z) {
        if (this.m3 != null && !X7() && !this.X9) {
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
                this.v3.addListener(new hr1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                M7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void gd(boolean z) {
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
        if ((!g8() || this.x4) && this.a3 != null) {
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
            if (objArr == null && !this.Cc && !this.X2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.Cc && !this.X2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.Cc && !this.X2) {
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
                    this.b3.setInterpolator(f73.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new kq1(this, z5, z6, z7));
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
                if (g8() && !this.x4) {
                    boolean z9 = z8;
                    this.O2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.O2.c((this.V4.size() - 1) - Collections.binarySearch(this.V4, Integer.valueOf(this.Z4), Comparator$CC.reverseOrder()), this.V4.size(), z2);
            }
        }
    }

    @Override
    public final ar5 getBackButtonState() {
        return ar5.a;
    }

    @Override
    public final jw3 getEdgeToEdgeSupportMode() {
        return jw3.c;
    }

    @Override
    public final ze2 getGroupCall() {
        ze2 ze2Var;
        if (this.g4 == 0 && (ze2Var = this.p8) != null && (ze2Var.b instanceof TLRPC.TL_groupCall)) {
            return ze2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.M(80.0f) + U6((ab7) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public yxb getResourceProvider() {
        return this.Ga;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        vva vvaVar;
        vva vvaVar2;
        View view;
        o54 o54Var;
        o54 o54Var2;
        o54 o54Var3;
        o54 o54Var4;
        o54 o54Var5;
        o54 o54Var6;
        o54 o54Var7;
        o54 o54Var8;
        o54 o54Var9;
        o54 o54Var10;
        o54 o54Var11;
        o54 o54Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.Ca) {
            this.Ca = false;
            return null;
        }
        b20 b20Var = new b20(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.ye));
        arrayList.add(new gzb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.ze));
        arrayList.add(new gzb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ae));
        arrayList.add(new gzb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Be));
        Y7();
        arrayList.add(new gzb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.A8));
        arrayList.add(new gzb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.y8));
        arrayList.add(new gzb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.z8));
        yr1 yr1Var = this.p1;
        if (yr1Var != null) {
            vvaVar = yr1Var.getTitleTextView();
        } else {
            vvaVar = null;
        }
        arrayList.add(new gzb(vvaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.u8));
        yr1 yr1Var2 = this.p1;
        if (yr1Var2 != null) {
            vvaVar2 = yr1Var2.getTitleTextView();
        } else {
            vvaVar2 = null;
        }
        int i2 = cyb.v8;
        arrayList.add(new gzb(vvaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i2));
        yr1 yr1Var3 = this.p1;
        if (yr1Var3 != null) {
            view = yr1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new gzb(i2, view));
        arrayList.add(new gzb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.w8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = cyb.x8;
        arrayList.add(new gzb(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.r8));
        z97 z97Var = (z97) getThemedDrawable("drawableMsgIn");
        z97 z97Var2 = (z97) getThemedDrawable("drawableMsgInMedia");
        z97 z97Var3 = (z97) getThemedDrawable("drawableMsgInSelected");
        z97 z97Var4 = (z97) getThemedDrawable("drawableMsgInMediaSelected");
        z97 z97Var5 = (z97) getThemedDrawable("drawableMsgOut");
        z97 z97Var6 = (z97) getThemedDrawable("drawableMsgOutMedia");
        z97 z97Var7 = (z97) getThemedDrawable("drawableMsgOutSelected");
        z97 z97Var8 = (z97) getThemedDrawable("drawableMsgOutMediaSelected");
        if (z97Var != null) {
            Drawable[] drawableArr = z97Var.A;
            int i4 = cyb.na;
            arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, drawableArr, (fzb) null, i4));
            arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, z97Var2.A, (fzb) null, i4));
            Drawable[] drawableArr2 = z97Var5.A;
            int i5 = cyb.nb;
            arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, drawableArr2, (fzb) null, i5));
            arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, z97Var6.A, (fzb) null, i5));
        }
        if (!this.Ga.q(false)) {
            arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{z97Var5, z97Var6}, (fzb) null, cyb.ob));
            arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{z97Var5, z97Var6}, (fzb) null, cyb.pb));
            arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{z97Var5, z97Var6}, (fzb) null, cyb.qb));
        }
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{z97Var7, z97Var8}, (fzb) null, cyb.Mc));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.bd));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.cd));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Hd));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Nb));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Pd));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Tb));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Qd));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ub));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Vb));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.hc));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.jc));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.ic));
        arrayList.add(new gzb(this.A0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.af));
        this.Ga.getClass();
        zs1 zs1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = cyb.De;
        arrayList.add(new gzb(zs1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (fzb) null, i6));
        arrayList.add(new gzb(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (fzb) null, i6));
        arrayList.add(new gzb(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (fzb) null, cyb.Gl));
        arrayList.add(new gzb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ke));
        arrayList.add(new gzb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Le));
        arrayList.add(new gzb(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (fzb) null, cyb.Vf));
        arrayList.add(new gzb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Yf));
        ws1 ws1Var = this.a0;
        int i7 = cyb.Xf;
        arrayList.add(new gzb(ws1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i7));
        arrayList.add(new gzb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i7));
        arrayList.add(new gzb(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (fzb) null, cyb.Zf));
        arrayList.add(new gzb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (fzb) null, cyb.Of));
        arrayList.add(new gzb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.Rf));
        ws1 ws1Var2 = this.a0;
        if (ws1Var2 != null) {
            o54Var = ws1Var2.getEmojiView();
        } else {
            o54Var = null;
        }
        arrayList.add(new gzb(o54Var, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.wf));
        ws1 ws1Var3 = this.a0;
        if (ws1Var3 != null) {
            o54Var2 = ws1Var3.getEmojiView();
        } else {
            o54Var2 = null;
        }
        arrayList.add(new gzb(o54Var2, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.xf));
        ws1 ws1Var4 = this.a0;
        if (ws1Var4 != null) {
            o54Var3 = ws1Var4.getEmojiView();
        } else {
            o54Var3 = null;
        }
        arrayList.add(new gzb(o54Var3, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.yf));
        ws1 ws1Var5 = this.a0;
        if (ws1Var5 != null) {
            o54Var4 = ws1Var5.getEmojiView();
        } else {
            o54Var4 = null;
        }
        arrayList.add(new gzb(o54Var4, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.Af));
        ws1 ws1Var6 = this.a0;
        if (ws1Var6 != null) {
            o54Var5 = ws1Var6.getEmojiView();
        } else {
            o54Var5 = null;
        }
        arrayList.add(new gzb(o54Var5, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.Bf));
        ws1 ws1Var7 = this.a0;
        if (ws1Var7 != null) {
            o54Var6 = ws1Var7.getEmojiView();
        } else {
            o54Var6 = null;
        }
        arrayList.add(new gzb(o54Var6, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.Df));
        ws1 ws1Var8 = this.a0;
        if (ws1Var8 != null) {
            o54Var7 = ws1Var8.getEmojiView();
        } else {
            o54Var7 = null;
        }
        arrayList.add(new gzb(o54Var7, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.Ef));
        ws1 ws1Var9 = this.a0;
        if (ws1Var9 != null) {
            o54Var8 = ws1Var9.getEmojiView();
        } else {
            o54Var8 = null;
        }
        arrayList.add(new gzb(o54Var8, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.If));
        ws1 ws1Var10 = this.a0;
        if (ws1Var10 != null) {
            o54Var9 = ws1Var10.getEmojiView();
        } else {
            o54Var9 = null;
        }
        arrayList.add(new gzb(o54Var9, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.zf));
        ws1 ws1Var11 = this.a0;
        if (ws1Var11 != null) {
            o54Var10 = ws1Var11.getEmojiView();
        } else {
            o54Var10 = null;
        }
        arrayList.add(new gzb(o54Var10, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.vf));
        ws1 ws1Var12 = this.a0;
        if (ws1Var12 != null) {
            o54Var11 = ws1Var12.getEmojiView();
        } else {
            o54Var11 = null;
        }
        arrayList.add(new gzb(o54Var11, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.Gf));
        ws1 ws1Var13 = this.a0;
        if (ws1Var13 != null) {
            o54Var12 = ws1Var13.getEmojiView();
        } else {
            o54Var12 = null;
        }
        arrayList.add(new gzb(o54Var12, 0, new Class[]{o54.class}, (String[]) null, (Drawable[]) null, b20Var, cyb.Cf));
        ws1 ws1Var14 = this.a0;
        if (ws1Var14 != null) {
            wfc trendingStickersAlert = ws1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.P());
            }
            arrayList.add(new gzb((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (fzb) null, cyb.Fl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new gzb(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.oj));
        }
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Jf));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Kf));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Lf));
        arrayList.add(new gzb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (fzb) null, cyb.p7));
        arrayList.add(new gzb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (fzb) null, cyb.o7));
        arrayList.add(new gzb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (fzb) null, cyb.u7));
        arrayList.add(new gzb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (fzb) null, cyb.s7));
        arrayList.add(new gzb(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.X5));
        NumberTextView numberTextView = this.U2;
        int i9 = cyb.Qe;
        arrayList.add(new gzb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i9));
        ImageView imageView = this.h3;
        int i10 = cyb.t8;
        arrayList.add(new gzb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i10));
        arrayList.add(new gzb(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i10));
        arrayList.add(new gzb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Tc));
        arrayList.add(new gzb(this.A0, 131072, new Class[]{jh2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (fzb) null, cyb.rf));
        ls1 ls1Var = this.S;
        int i11 = cyb.Wc;
        arrayList.add(new gzb(ls1Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i11));
        arrayList.add(new gzb(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i11));
        arrayList.add(new gzb(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i11));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.E6));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.e6));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Gc));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.fg));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.gg));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ch));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Dh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Eh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Fh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Gh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Hh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ih));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Jh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Kh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Lh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Mh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Nh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Oh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Rh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Sh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Th));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ph));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Qh));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.U6));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Dc));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.lk));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.nk));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.mk));
        int i12 = cyb.ok;
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i12));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i12));
        w02 w02Var = this.Ha;
        if (w02Var != null) {
            arrayList.add(new gzb(w02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i9));
            arrayList.add(new gzb(w02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Oe));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gzb) obj).n = this.Ga;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Ga.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint c = this.Ga.c(str);
        if (c != null) {
            return c;
        }
        return cyb.U0(str);
    }

    @Override
    public TLRPC.User h() {
        return this.f;
    }

    public final void h5() {
        at1 at1Var;
        zs1 zs1Var;
        zs1 zs1Var2;
        ws1 ws1Var = this.a0;
        if (ws1Var != null && ws1Var.o4) {
            MediaController.y().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !bf2.v(chat)) {
            MediaController.y().O = false;
        } else if (!a.x && (((at1Var = this.d1) == null || at1Var.getVisibility() != 0) && (((zs1Var = this.T) == null || zs1Var.getVisibility() != 0) && ((zs1Var2 = this.g3) == null || zs1Var2.getVisibility() != 0)))) {
            MediaController.y().O = true;
        } else {
            MediaController.y().O = false;
        }
    }

    public final void h6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Ga);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(bm.M(51.0f));
            this.m1.addView(this.N3, h3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final xv1 h7() {
        xv1 xv1Var = this.vd;
        if (xv1Var == null) {
            xv1 xv1Var2 = new xv1(this);
            this.vd = xv1Var2;
            return xv1Var2;
        }
        return xv1Var;
    }

    public final boolean h8() {
        if (Z7()) {
            return getMessagesController().F1().e();
        }
        rbc rbcVar = this.g2;
        if (rbcVar == null || !rbcVar.a.f) {
            return false;
        }
        if (!bf2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!rlc.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void h9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            py6.d0(this.currentAccount).H0(false, true, null);
            ia(user.id, this.D8, false);
        }
    }

    public final void hb() {
        boolean z;
        ab7 ab7Var;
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
            ab7Var = this.F5;
            charSequence = bm.p1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            ab7Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        py6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && bm.Y0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long M5 = M5(ab7Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, M5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        py6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (ab7Var != null && !ab7Var.p && ab7Var.j1 == null && !this.E5) {
            message = ab7Var.k;
        } else {
            message = null;
        }
        vv1 vv1Var = this.D5;
        pd7 pd7Var = this.y5;
        if (pd7Var != null) {
            suggestedPost = pd7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        ws1 ws1Var2 = this.a0;
        if (ws1Var2 != null) {
            j = ws1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, M5, charSequence2, Y, message, vv1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final void hc(boolean z) {
        if (this.n3 != null && !X7()) {
            if (this.n3.getTag() == null) {
                ValueAnimator valueAnimator = this.w3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.n3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 1.0f);
                this.w3 = ofFloat;
                ofFloat.setDuration(150L);
                this.w3.addUpdateListener(new zm1(this, (byte) 3));
                this.w3.addListener(new hr1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                M7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void hd(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.hd(int, boolean):void");
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        ab7 ab7Var = this.m4;
        if (ab7Var != null && ab7Var.N1() == 0 && bf2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public final boolean i5(boolean z, boolean z2) {
        ws1 ws1Var = this.a0;
        if (ws1Var == null || !ws1Var.V0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
            boolean z3 = this.a0.d1;
            de deVar = alertDialog$Builder.a;
            if (z3) {
                deVar.S = hi6.M0(2131751354, null);
                deVar.U = hi6.M0(2131751355, null);
            } else {
                deVar.S = hi6.M0(2131751351, null);
                deVar.U = hi6.M0(2131751352, null);
            }
            alertDialog$Builder.j(hi6.M0(2131751353, null), new c61((byte) 2, this, z2));
            alertDialog$Builder.g(hi6.M0(2131751730, null), null);
            showDialog(deVar);
            return true;
        }
        return true;
    }

    public final ArrayList i6(ab7 ab7Var, boolean z) {
        ArrayList t = io4.t(ab7Var);
        int f1 = ab7Var.f1();
        ab7Var.A0();
        if (f1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ab7 ab7Var2 = (ab7) arrayList.get(size);
                if ((ab7.B0(ab7Var2.k) != this.d7 || ab7.B0(ab7Var.k) == this.d7) && (((this.h == null && ab7Var2.f1() > f1) || (this.h != null && ab7Var2.f1() < f1)) && ((ab7.T4(ab7Var2.k) || ab7Var2.i4()) && !ab7Var2.U4() && !ab7Var2.h4() && (!z || (ab7Var2.k.media_unread && !ab7Var2.P3()))))) {
                    t.add(ab7Var2);
                }
            }
        }
        return t;
    }

    public final long i7() {
        ab7 ab7Var;
        TLRPC.Message message;
        ab7 ab7Var2;
        TLRPC.Message message2;
        if (!bf2.p0(this.e) || !bf2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (ab7Var2 = this.H5) != null && (message2 = ab7Var2.k) != null) {
            return si3.n(message2.saved_peer_id);
        }
        if (i == 0 && (ab7Var = this.F5) != null && (message = ab7Var.k) != null) {
            return si3.n(message.saved_peer_id);
        }
        return j;
    }

    public final void i8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        ArrayList arrayList = this.M6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            ab7 ab7Var = (ab7) o40.h(1, arrayList);
            if ((((ab7) arrayList.get(0)).k.date >= i && ab7Var.k.date <= i) || (ab7Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ab7 ab7Var2 = (ab7) arrayList.get(size);
                    if (ab7Var2.k.date >= i && ab7Var2.f1() != 0) {
                        int f1 = ab7Var2.f1();
                        if (ab7.B0(ab7Var2.k) != this.d7) {
                            i4 = 0;
                        }
                        k(f1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!si3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        pu1 pu1Var = this.D0;
                        int i5 = pu1Var.K;
                        if (K0 >= i5 && K0 < pu1Var.L && (message = ((ab7) arrayList.get(K0 - i5)).k) != null) {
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
                de deVar = this.qc;
                if (deVar != null) {
                    deVar.dismiss();
                }
                gd(false);
                de deVar2 = new de(3, this.Ga, getParentActivity());
                this.qc = deVar2;
                deVar2.setOnCancelListener(this.Oa);
                this.qc.r(1000L);
                int i6 = this.n6;
                this.s9 = i6;
                this.u9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.t9 = 0;
                this.v9 = false;
                lj7 messagesController = getMessagesController();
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
                Uc();
                this.n3.setTag(null);
            }
        }
    }

    public final void i9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = lj7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new wp1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void ia(long j, String str, boolean z) {
        ja();
        o51 o51Var = this.Y1;
        if (o51Var != null) {
            o51Var.a1(j, str, z, false);
        }
    }

    public final void ib() {
        yd2 yd2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof jh2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                yd2Var = childAt;
                break;
            }
            if (childAt instanceof yd2) {
                yd2 yd2Var2 = (yd2) childAt;
                int min = Math.min(yd2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, yd2Var2.getTop());
                if (min > i2) {
                    yd2Var = yd2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (yd2Var != null) {
            hs1 hs1Var = this.C0;
            this.A0.getClass();
            hs1Var.h1(RecyclerView.T(yd2Var), yd2Var.getTop() - ((int) this.R9), false);
        }
    }

    public final boolean ic() {
        ws1 ws1Var = this.a0;
        if (ws1Var != null && ws1Var.getVisibility() == 0) {
            SharedPreferences e1 = lj7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        ws1 ws1Var2 = this.a0;
                        if (ws1Var2 != null) {
                            ws1Var2.a0();
                            py6.d0(ws1Var2.R).Y0(true, true, false, 0);
                            tz1 tz1Var = ws1Var2.V0;
                            tz1Var.L(false, false);
                            tz1Var.Q(false, false);
                            tz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        uu1 uu1Var = this.m1;
                        int indexOfChild = uu1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            ws1 ws1Var3 = this.a0;
                            ws1Var3.a0();
                            py6.d0(ws1Var3.R).Y0(true, true, false, 0);
                            tz1 tz1Var2 = ws1Var3.V0;
                            tz1Var2.L(false, false);
                            tz1Var2.Q(false, false);
                            tz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232700);
                            int i = indexOfChild + 1;
                            uu1Var.addView(this.L2, i, h3f.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            um5 w4 = w4(310.0f, 3, i, false);
                            this.t2 = w4;
                            w4.d = 2300L;
                            w4.u(hi6.M0(2131743824, null));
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

    public final void id() {
        ab7 ab7Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            ab7Var = (ab7) this.X4.get(this.V4.get(0));
        } else {
            ab7Var = null;
        }
        this.n4 = ab7Var;
        if (this.x4 && ab7Var != null && (message = ab7Var.k) != null && (tL_forumTopic = this.r4) != null && !ab7.z5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (bf2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!bf2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int v0;
        if (Y7()) {
            yxb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                v0 = resourceProvider.f(cyb.q8);
            } else {
                v0 = cyb.v0(null, cyb.q8, true);
            }
            if (hp2.h(v0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = cyb.I.o();
        } else {
            z = this.Ec;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        sac sacVar;
        rt1 rt1Var;
        la9 la9Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((sacVar = this.n0) != null && (sacVar.y > 0.0f || sacVar.c0)) || this.A9 || this.Gd.f || !this.M9 || (((rt1Var = this.hb) != null && rt1Var.s) || ((la9Var = this.za) != null && la9Var.a())))) {
            return false;
        }
        return true;
    }

    public final void j5() {
        if (!this.Tc) {
            this.Tc = true;
            if (!this.Uc && this.g4 == 0 && !getMessagesController().F1().b && getMessagesController().F1().c() > 2) {
                if (this.K1 != null && lj7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Uc = true;
                    lj7.e1().edit().putInt("savedhint", lj7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", lj7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && lj7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Uc = true;
                    lj7.e1().edit().putInt("savedsearchhint", lj7.e1().getInt("savedsearchhint", 0) + 1).apply();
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
            ab7 ab7Var = (ab7) arrayList.get(i3);
            int i4 = ab7Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(ab7Var);
            }
            i3++;
        }
        es1 es1Var = this.A0;
        if (es1Var != null) {
            es1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            rc(true);
        }
        pu1 pu1Var = this.D0;
        pu1Var.M = true;
        pu1Var.J(true);
        h6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new up1(this, i, i2, z), new oo1(this, (byte) 18));
    }

    public final float j7(float f) {
        return (this.A0.getY() + f) - this.m1.getBackgroundTranslationY();
    }

    public final void j8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final vg7 vg7Var = new vg7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(vg7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new bm1(vg7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void j9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            lj7.s1(this.currentAccount).k4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (h() != null) {
                tLObject2 = h();
            } else {
                tLObject2 = this.e;
            }
            if (!py6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    j4c.x(null, 2131753091, m41.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    j4c.x(null, 2131753094, m41.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    j4c.x(null, 2131753090, m41.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !bf2.V(chat)) {
                        j4c.x(null, 2131753092, m41.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && bf2.V(chat2)) {
                        j4c.x(null, 2131753093, m41.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                ia(user.id, this.D8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                vy vyVar = new vy(getParentActivity());
                vyVar.setColor(cyb.v0(null, cyb.ca, false));
                ezb.h(cyb.F5, null, vyVar);
                vyVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                de deVar = alertDialog$Builder.a;
                deVar.W = vyVar;
                deVar.U = bm.V2(hi6.a0("BotRequestAttachPermission", null, 2131752971, rlc.r(user)));
                alertDialog$Builder.j(hi6.M0(2131753140, null), new mu(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    dj2 dj2Var = new dj2(5, getResourceProvider(), getParentActivity());
                    dj2Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                    dj2Var.setBackground(cyb.K0(false));
                    dj2Var.setMultiline(true);
                    dj2Var.e(bm.V2(hi6.a0(null, null, 2131747422, rlc.r(user))), "", true, false, false);
                    if (hi6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (hi6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var.setPadding(M, 0, M2, 0);
                    dj2Var.setOnClickListener(new fd1(dj2Var, atomicBoolean, (byte) 7));
                    deVar.H = (byte) 6;
                    alertDialog$Builder.n(dj2Var);
                }
                alertDialog$Builder.o();
            } else {
                f8d.a(getParentActivity(), new rd(this, user, tL_attachMenuBot, (byte) 10), null);
            }
        }
    }

    public final void ja() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            ws1 ws1Var = this.a0;
            if (ws1Var == null || TextUtils.isEmpty(ws1Var.getSlowModeTimer())) {
                ws1 ws1Var2 = this.a0;
                if (ws1Var2 != null && ws1Var2.K7.f) {
                    z = true;
                } else {
                    z = false;
                }
                R5();
                o51 o51Var = this.Y1;
                if (!z && this.g4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                o51Var.V2 = z2;
                o51Var.p1.getClass();
                ChatAttachAlertPhotoLayout.E0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !bf2.N(chat) && this.e.slowmode_enabled) {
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
                o51Var3.z0 = this.Ga;
                showDialog(o51Var3);
            }
        }
    }

    public final void jb(defpackage.ab7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.jb(ab7):void");
    }

    public final void jc() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                bm.g3(new xz(this, (byte) 6), 1000L);
            }
        }
    }

    public final void jd(boolean z) {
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
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        qb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void k5() {
        yd2 yd2Var;
        um5 um5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        um5 um5Var2 = this.M1;
        if (um5Var2 != null && !um5Var2.W && !this.Wc && this.Tc && !this.Gd.f && System.currentTimeMillis() - this.Vc > 1800 && lj7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof yd2) {
                        yd2Var = (yd2) childAt;
                        yd9 yd9Var = yd2Var.O;
                        ab7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !yd9Var.s.isEmpty()) {
                            yd2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + yd9Var.c;
                            if (f >= bm.M(240.0f) && f <= (bm.q.y - bm.M(25.0f)) - bm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    yd2Var = null;
                    break;
                }
            }
            if (yd2Var != null) {
                yd9 yd9Var2 = yd2Var.O;
                this.Wc = true;
                yd2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - um5Var.getTop()) - bm.M(120.0f)) + yd9Var2.c);
                this.M1.p(0.0f, (((vd9) yd9Var2.s.get(0)).z / 2.0f) + (-bm.M(16.0f)) + iArr[0] + yd9Var2.b);
                this.M1.w();
                lj7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            bm.r(new xz(this, (byte) 17));
            bm.g3(new xz(this, (byte) 17), 2000L);
        }
    }

    public final void k6(yd2 yd2Var, ab7 ab7Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        yd2 yd2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        ab7 ab7Var2 = ab7Var;
        final xw0 xw0Var = new xw0(this, ab7Var2, characterStyle, (byte) 23);
        s06 L = s06.L(this, yd2Var);
        j3a j3aVar = new j3a(getParentActivity(), this.Ga);
        L.p = new ln1(j3aVar, (byte) 0);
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
            yd2Var2 = yd2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231933;
            } else {
                i3 = 2131232275;
            }
            if (z2 && !z3) {
                i4 = 2131747433;
            } else {
                i4 = 2131747459;
            }
            String M0 = hi6.M0(i4, null);
            z4 = z;
            i = 2131232275;
            str2 = "mailto:";
            sg7 sg7Var = new sg7(this, str, characterStyle, ab7Var2, yd2Var, z2, z3, xw0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            ab7Var2 = ab7Var2;
            z6 = z2;
            yd2Var2 = yd2Var;
            L.b(i3, M0, sg7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, hi6.M0(2131747435, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    xw0 xw0Var2 = xw0Var;
                    gw1 gw1Var = this;
                    switch (b) {
                        case 0:
                            gw1Var.P8(xw0Var2, str3);
                            return;
                        default:
                            gw1Var.Q8(xw0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231933, hi6.M0(2131747433, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    xw0 xw0Var2 = xw0Var;
                    gw1 gw1Var = this;
                    switch (b) {
                        case 0:
                            gw1Var.P8(xw0Var2, str3);
                            return;
                        default:
                            gw1Var.Q8(xw0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia n1 = ab7.n1(ab7Var2);
        if ((n1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = n1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231842, hi6.M0(2131747432, null), new nn1(this, ab7Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751722;
        } else if (startsWith) {
            i2 = 2131751720;
        } else {
            i2 = 2131751721;
        }
        L.b(2131232113, hi6.M0(i2, null), new fh(this, str, ab7Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232530, hi6.M0(2131742398, null), new qm1(this, str, (byte) 2), false);
        }
        j3aVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            j3aVar.f(yd2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof mic) {
            String d = v11.d(((mic) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            j3aVar.f(yd2Var2, characterStyle2, spannableString2, false);
        } else {
            j3aVar.f(yd2Var2, characterStyle2, null, false);
        }
        showDialog(j3aVar);
    }

    public final float k7() {
        rbc rbcVar = this.g2;
        if (rbcVar != null) {
            return rbcVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final boolean k8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.k8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void k9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = lj7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new km(this, user, (byte) 14));
                }
            }
        }
    }

    public final void ka() {
        iz2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        R5();
        this.Y1.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
        this.Y1.X0(1, false);
        o51 o51Var = this.Y1;
        o51Var.Y2 = true;
        o51Var.b0(null);
        this.Y1.v0();
        o51 o51Var2 = this.Y1;
        o51Var2.z0 = this.Ga;
        if (this.visibleDialog != null) {
            o51Var2.show();
        } else {
            showDialog(o51Var2);
        }
    }

    public final void kb(long j) {
        hs1 hs1Var;
        ab7 messageObject;
        int g7;
        int abs;
        int i = -1;
        if (this.A0 != null && (hs1Var = this.C0) != null && hs1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && hs1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.T(childAt) >= 0 && (childAt instanceof yd2) && (messageObject = ((yd2) childAt).getMessageObject()) != null && messageObject.Z1() == j && (abs = Math.abs((g7 = g7(childAt)))) < i3) {
                    i = messageObject.f1();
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

    public final void kc(ab7 ab7Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        e41 G = m41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new sm1(this, i);
        G.k(true);
        this.V3 = ab7Var;
        this.W3 = i;
    }

    public final void kd(boolean z) {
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
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        E6(str, null);
        if (q5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                oga b = oga.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = W6();
                z3 = z2;
                b.L = z3;
                b.S = j2;
                b.T = i7();
                b.V = this.y5;
                qga.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, i7(), this.y5);
            k5 accountInstance = getAccountInstance();
            qga.U(i, this.l6, j, j2, i7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, W6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            D4();
        }
    }

    public final void l5(boolean z) {
        int i;
        if (this.C0 != null && !this.I5 && !this.D0.M && !this.x7) {
            final int i2 = 0;
            int i3 = -1;
            final int i4 = -1;
            for (int i5 = 0; i5 < this.A0.getChildCount(); i5++) {
                int T = RecyclerView.T(this.A0.getChildAt(i5));
                if (T != -1) {
                    if (i4 == -1 || T < i4) {
                        i4 = T;
                    }
                    if (i3 == -1 || T > i3) {
                        i3 = T;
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
                    ml5 a = ml5.a(this.currentAccount);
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
                    gw1.this.m8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void l6(CharacterStyle characterStyle, boolean z, ab7 ab7Var, yd2 yd2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        ab7 ab7Var2;
        ab7 ab7Var3;
        ab7 ab7Var4;
        TLRPC.WebPage webPage2;
        ab7 ab7Var5;
        yd2 yd2Var2;
        ab7 messageObject;
        ArrayList arrayList;
        va7 va7Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!W7() && (ab7Var == null || (message = ab7Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            yd2 yd2Var3 = null;
            if (characterStyle instanceof jic) {
                if (objArr == null || a() == 489000) {
                    ((jic) characterStyle).a();
                    h6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && yd2Var != null) {
                    yd2Var.k3(-1);
                }
            } else if (characterStyle instanceof nic) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((nic) characterStyle).getURL()));
                if (X1 != null) {
                    lj7.s1(this.currentAccount).J3(X1, null, this, 0);
                }
                if (z && yd2Var != null) {
                    yd2Var.k3(-1);
                }
                V9(ab7Var, false, false);
            } else if (characterStyle instanceof ks4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((ks4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = yd2Var.getMessageObject()) == null) {
                    yd2Var2 = yd2Var;
                } else {
                    if (messageObject.d1() != 0 && (va7Var = (va7) this.P6.f(messageObject.d1())) != null) {
                        arrayList = va7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = io4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = hi6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    s06 L = s06.L(this, yd2Var);
                    j3a j3aVar = new j3a(getParentActivity(), this.Ga);
                    L.p = new ln1(j3aVar, (byte) 0);
                    L.b(2131232113, hi6.M0(2131745974, null), new un1(this, j3aVar, A, (byte) 0), false);
                    yd2Var2 = yd2Var;
                    L.b(2131232087, hi6.M0(2131745975, null), new eh7(this, L, messageObject, yd2Var, A, tL_messageEntityFormattedDate, j3aVar, (byte) 5), false);
                    L.b(2131232272, hi6.M0(2131745973, null), new vn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, j3aVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    j3aVar.e(L);
                    j3aVar.f(yd2Var2, characterStyle, spannableString, false);
                    showDialog(j3aVar);
                }
                if (yd2Var2 != null) {
                    yd2Var2.k3(-1);
                }
            } else if (characterStyle instanceof kic) {
                String url = ((kic) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    m6(yd2Var, characterStyle, url.substring(4));
                    if (z && yd2Var != null) {
                        yd2Var.k3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (ab7Var != null) {
                    if (url.startsWith("/")) {
                        if (hic.h) {
                            ws1 ws1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            ws1Var.K1(ab7Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                A7(false);
                            }
                        }
                        if (z && yd2Var != null) {
                            yd2Var.k3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (ab7Var.g5()) {
                            webPage2 = ab7Var.k.media.webpage;
                            ab7Var4 = ab7Var;
                        } else {
                            ab7 ab7Var6 = ab7Var.C;
                            if (ab7Var6 != null && ab7Var6.g5()) {
                                ab7Var4 = ab7Var.C;
                                webPage2 = ab7Var4.k.media.webpage;
                            } else {
                                ab7Var4 = ab7Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            jy3.D0(this, ab7Var4, this.ib, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, U7());
                            return;
                        }
                        if (!ab7.N4(ab7Var4.k) && (ab7Var5 = ab7Var4.C) != null) {
                            if (ab7.B0(ab7Var5.k) == this.l6) {
                                c = 0;
                            }
                            ab7 ab7Var7 = (ab7) sparseArrayArr[c].get(ab7Var4.C.f1());
                            if (ab7Var7 == null) {
                                ab7Var4 = ab7Var4.C;
                            } else {
                                ab7Var4 = ab7Var7;
                            }
                        } else {
                            yd2Var3 = yd2Var;
                        }
                        ab7Var4.c0 = intValue / ((float) ab7Var4.M0());
                        ta(yd2Var3, ab7Var4);
                        return;
                    }
                }
                if (ab7Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!ab7Var.K3() && (ab7Var3 = ab7Var.C) != null) {
                        if (ab7.B0(ab7Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        ab7Var2 = (ab7) sparseArrayArr[c2].get(ab7Var.C.f1());
                    } else {
                        ab7Var2 = ab7Var;
                    }
                    if (ab7Var2 != null) {
                        float f = intValue2;
                        float M0 = f / ((float) ab7Var2.M0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(ab7Var2)) {
                            ab7Var2.b0 = M0;
                            mediaController.f0(ab7Var2, M0);
                            if (mediaController.G()) {
                                mediaController.Q(ab7Var2);
                            }
                        } else {
                            ab7Var2.c0 = f / ((float) ab7Var2.M0());
                            mediaController.Q(ab7Var2);
                        }
                        if (z && yd2Var != null) {
                            yd2Var.k3(-1);
                        }
                        if (!ab7.T4(ab7Var2.k)) {
                            showDialog(new p30(getParentActivity(), this.Ga));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    xfa xfaVar = new xfa(this, yd2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        kr1 W9 = W9(yd2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (W9 != null) {
                            W9.b = new wn1(zArr, (byte) 0);
                            W9.d();
                        }
                        D.m0(new xn1(this, zArr, W9, userArr, xfaVar, (byte) 0), substring);
                    } else {
                        xfaVar.run();
                    }
                    if (yd2Var != null) {
                        yd2Var.k3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    kr1 W92 = W9(yd2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    W92.b = new dn1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new ro0(this, W92, yd2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().u3, 1, true), (byte) 4);
                    W92.d();
                    yd2Var.k3(-1);
                } else {
                    la(characterStyle, url, z, yd2Var, ab7Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    m6(yd2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    k6(yd2Var, ab7Var, characterStyle, url2);
                    if (yd2Var != null) {
                        yd2Var.k3(-1);
                    }
                } else {
                    V9(ab7Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        v11.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof mic;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || bm.G3(url2)) {
                        if (ab7Var != null) {
                            i2 = ab7Var.f1();
                        } else {
                            i2 = 0;
                        }
                        if (qa(url2, yd2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (ab7Var != null) {
                            TLRPC.MessageMedia messageMedia = ab7Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = ab7Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || v11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    de4.g.K(url2);
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ab7Var) == null) {
                                        createArticleViewer(false).L(ab7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (ab7Var != null) {
                            i = ab7Var.f1();
                        } else {
                            i = 0;
                        }
                        if (!qa(url2, yd2Var, characterStyle, i, 1)) {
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
                    La(2, url2, characterStyle, yd2Var, z2);
                }
            }
        }
    }

    public final int l7() {
        return (int) (k7() * bm.M(71.0f));
    }

    public final void l8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLObject tLObject2) {
        int i;
        boolean z5;
        this.wb = false;
        boolean z6 = true;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.xb = false;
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
                getMessagesStorage().q1(null, arrayList, true, true);
                this.e = M0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(rv7.Q, Long.valueOf(j));
            getMessagesController().i5(null);
            getNotificationCenter().k(rv7.r, new Object[0]);
            rv7 notificationCenter = getNotificationCenter();
            int i2 = lj7.w5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && V7() && !isFinishing()) {
                this.yb = true;
                on1 on1Var = this.Cb;
                bm.r(on1Var);
                bm.g3(on1Var, 3000L);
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
                Xb(i);
            }
        }
        if (this.E0 != null) {
            Vb(false, true);
            if (!this.yb && !this.Bb) {
                z6 = false;
            }
            Oc(z6);
            this.Bb = false;
        }
    }

    public final void l9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.ab7 r11, defpackage.yd2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.l9(java.lang.String, android.text.style.CharacterStyle, ab7, yd2, int, int):void");
    }

    public final void la(final CharacterStyle characterStyle, final String str, boolean z, final yd2 yd2Var, final ab7 ab7Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (yd2Var != null) {
                    yd2Var.k3(-1);
                }
                String substring = str.substring(1);
                kr1 W9 = W9(yd2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                xn1 xn1Var = new xn1(this, W9, yd2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                W9.b = new dn1(this, getConnectionsManager().sendRequest(checkusername, new ro0(this, c2, xn1Var, substring, W9, (byte) 4)), (byte) 7);
                W9.d();
                return;
            } else if (characterStyle == null) {
                vy0 vy0Var = new vy0(1, (yxb) this.Ga, (Context) getParentActivity(), false);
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
                CharSequence[] charSequenceArr = (W7() || !(ab7Var == null || (message = ab7Var.k) == null || !message.noforwards)) ? new CharSequence[]{hi6.M0(2131747459, null)} : new CharSequence[]{hi6.M0(2131747459, null), hi6.M0(2131751726, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        gw1.this.l9(str, characterStyle, ab7Var, yd2Var, i2, i3);
                    }
                };
                vy0Var.L = charSequenceArr;
                vy0Var.K = onClickListener;
                vy0Var.G0 = new o1(yd2Var, (byte) 12);
                showDialog(vy0Var);
                return;
            } else {
                if (yd2Var != null) {
                    yd2Var.k3(-1);
                }
                k6(yd2Var, ab7Var, characterStyle, str);
                return;
            }
        }
        V9(ab7Var, false, false);
        String c = v11.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!bf2.O(lowerCase, this.e) && !rlc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().I3(lowerCase, this, 0, W9(yd2Var, characterStyle));
                    return;
                } else {
                    La(0, str, characterStyle, yd2Var, false);
                    return;
                }
            }
            yr1 yr1Var = this.p1;
            if (yr1Var != null) {
                yr1Var.e(false, false);
            } else {
                Pb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            La(0, str, characterStyle, yd2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new dl5(str, this.resourceProvider));
                    return;
                } else {
                    pa(str, false);
                    return;
                }
            }
            this.p9.o(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
    }

    public final void lb() {
        int i;
        int i2;
        es1 es1Var = this.A0;
        if (es1Var != null && this.C0 != null) {
            for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.T(childAt);
                if (i2 >= 0 && b7e.d(childAt)) {
                    i = g7(childAt);
                    break;
                }
            }
        }
        i = 0;
        i2 = -1;
        if (i2 >= 0) {
            this.C0.g1(i2, i);
        }
    }

    public final void lc(boolean z) {
        boolean z2;
        c12 c12Var = this.y1;
        if (c12Var != null) {
            if (z && !bf2.p0(this.e)) {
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

    public final void ld(boolean z) {
        String M0;
        if (this.g4 != 3 && !rlc.w(this.f)) {
            yr1 yr1Var = this.p1;
            if (yr1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Cd();
                } else {
                    boolean z2 = this.v4;
                    ab7 ab7Var = this.m4;
                    if (z2) {
                        if (ab7Var != null && ab7Var.y2()) {
                            this.p1.setTitle(hi6.G(this.m4.N1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(hi6.M0(2131751955, null));
                        }
                    } else if (ab7Var != null) {
                        yr1Var.setTitle(hi6.G(ab7Var.N1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.N1() == 0) {
                    if (this.v4) {
                        M0 = hi6.M0(2131747872, null);
                    } else {
                        M0 = hi6.M0(2131747814, null);
                    }
                } else {
                    M0 = hi6.M0(2131751334, null);
                }
                ab7 ab7Var2 = this.q4;
                ab7Var2.k.message = M0;
                ab7Var2.v = M0;
                if (z) {
                    this.D0.M(ab7Var2, true, false);
                }
            }
        }
    }

    public final void m5(ab7 ab7Var) {
        if (ab7Var.D == 4 && !this.I8) {
            boolean z = goa.a;
            if (!lj7.e1().contains("mapPreviewType")) {
                this.I8 = true;
                dk.p0(getParentActivity(), this.currentAccount, new on1(this, (byte) 10), true, this.Ga);
            }
        }
    }

    public final void m6(yd2 yd2Var, CharacterStyle characterStyle, String str) {
        kr1 W9 = W9(yd2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(vf8.i(str, false));
        qv0 qv0Var = new qv0(this, yd2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                qv0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.b(new xw0(this, tL_contact, qv0Var, (byte) 24));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = vf8.i(str, false);
        W9.b = new dn1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new oo0(this, W9, qv0Var, (byte) 15)), (byte) 2);
        W9.d();
    }

    public final t7 m7() {
        t7 t7Var = this.m0;
        if (t7Var != null && t7Var.getVisibility() == 0 && this.m0.getWidth() != 0 && this.actionBar != null && (this.m0.getParent() instanceof View)) {
            return this.m0;
        }
        return null;
    }

    public final void m8(int i, int i2, int i3, int i4) {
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
                    lj7 messagesController = getMessagesController();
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
                    lj7 messagesController2 = getMessagesController();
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
                    lj7 messagesController3 = getMessagesController();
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
                lj7 messagesController4 = getMessagesController();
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
                lj7 messagesController5 = getMessagesController();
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

    public final void m9(long j, boolean z) {
        if (!this.V4.isEmpty()) {
            SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            hd(0, true);
        }
        if (bf2.p0(this.e) && bf2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                zl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ek7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().j4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            zl7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new bl7(messagesStorage2, j2, (byte) 0));
            z8c z8cVar = getMessagesController().j4;
            z8cVar.getClass();
            bm.f3(new or2((Object) z8cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        rbc rbcVar = this.g2;
        if (rbcVar != null) {
            rbcVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            J5(false, null);
            this.D0.J(false);
        }
    }

    public final void ma(long j, final ab7 ab7Var, int i, final long j2, final int i2, final int i3, final ab7 ab7Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = lj7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (o21.a) {
            bg4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.pd = 0;
        this.qd = false;
        this.sd = null;
        this.td = null;
        es1 es1Var = this.A0;
        if (es1Var != null) {
            es1Var.m1();
        }
        if (this.od != -1) {
            getConnectionsManager().cancelRequest(this.od, false);
        }
        if (this.nd != -1) {
            getConnectionsManager().cancelRequest(this.nd, false);
        }
        if (ab7Var2 != null) {
            i4 = ab7Var2.f1();
        }
        this.pd = i4;
        this.qd = false;
        this.rd = System.currentTimeMillis();
        es1 es1Var2 = this.A0;
        if (es1Var2 != null) {
            es1Var2.m1();
        }
        final int i5 = this.ld + 1;
        this.ld = i5;
        this.nd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final gw1 gw1Var = gw1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final ab7 ab7Var3 = ab7Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final ab7 ab7Var4 = ab7Var;
                bm.f3(new hk1(gw1Var, new Runnable(i6, i7, j3, tLObject, i8, ab7Var3, tL_messages_getDiscussionMessage2, chat, ab7Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final ab7 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final ab7 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = ab7Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = ab7Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final gw1 gw1Var2 = gw1.this;
                        if (this.b != gw1Var2.ld) {
                            return;
                        }
                        gw1Var2.nd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            gw1Var2.sd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            gw1Var2.getMessagesController().k4(gw1Var2.sd.users, false);
                            gw1Var2.getMessagesController().d4(gw1Var2.sd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = gw1Var2.sd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < gw1Var2.sd.messages.size(); i10++) {
                                TLRPC.Message message = gw1Var2.sd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final ab7 ab7Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final ab7 ab7Var6 = this.r;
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
                            final int i13 = gw1Var2.md + 1;
                            gw1Var2.md = i13;
                            gw1Var2.od = gw1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    bm.f3(new zp1(gw1.this, i13, tLObject3, tL_error2, i11, ab7Var5, tL_messages_getDiscussionMessage3, chat2, i12, ab7Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        gw1Var2.Ma(gw1Var2.sd, gw1Var2.td, i11, ab7Var5, tL_messages_getDiscussionMessage3, chat2, i12, ab7Var6);
                    }
                }, (byte) 12));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.nd, this.classGuid);
    }

    public final boolean mb() {
        ws1 ws1Var = this.a0;
        if (ws1Var != null && ws1Var.W0() && !this.a0.d1 && !MediaController.y().J()) {
            this.o5 = true;
            ws1 ws1Var2 = this.a0;
            this.p5 = ws1Var2.P;
            this.q5 = ws1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void mc(boolean z) {
        int i;
        if (this.Z3 != null) {
            on0 on0Var = this.Gd;
            if (on0Var.f != z) {
                on0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    nb6 nb6Var = (nb6) this.a4.getLayoutManager();
                    Object E = this.b4.E((nb6Var.M0() + nb6Var.K0()) / 2);
                    Object E2 = this.b4.E(nb6Var.K0());
                    Object E3 = this.b4.E(nb6Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((ab7) E).k.id;
                        int i3 = ((ab7) E2).k.id;
                        int i4 = ((ab7) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((ab7) G.get(i6)).k.id == i3) {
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
                            if (((ab7) G.get(i6)).k.id == i4) {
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
                            if (((ab7) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - U6((ab7) G.get(i5), true)) / 2);
                        }
                    }
                }
                jo joVar = this.k3;
                if (joVar != null) {
                    if (on0Var.f) {
                        i = 2131745458;
                    } else {
                        i = 2131745457;
                    }
                    joVar.c(hi6.M0(i, null), !hi6.a0, true);
                }
                um5 um5Var = this.M1;
                if (um5Var != null && um5Var.W) {
                    um5Var.f(true);
                }
                fu1 fu1Var = this.Q1;
                if (fu1Var != null && fu1Var.W) {
                    fu1Var.f(true);
                }
                ws1 ws1Var = this.a0;
                if (ws1Var != null) {
                    ws1Var.L0();
                }
                pd();
            }
        }
    }

    public final void md(int i, ab7 ab7Var) {
        ab7 ab7Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (ab7Var == null) {
            ab7Var2 = new ab7(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            ab7Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ab7 ab7Var3 = (ab7) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (ab7Var3 != null) {
                if (ab7Var == null) {
                    ab7Var3.C = ab7Var2;
                } else {
                    ab7Var3.C = ab7Var;
                }
                pu1 pu1Var = this.D0;
                if (pu1Var != null) {
                    pu1Var.M(ab7Var3, true, false);
                }
            }
        }
        if (ab7Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        E6(((pga) arrayList.get(0)).d, ((pga) arrayList.get(0)).i);
        qga.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((pga) arrayList.get(0)).t, null, W6(), 0L, false, j, i7(), this.y5, null, false);
        D4();
        if (i != 0) {
            int i2 = this.h4;
            if (i2 == -1) {
                this.h4 = 0;
                i2 = 0;
            }
            this.h4 = arrayList.size() + i2;
            nd(true);
        }
    }

    public final void n5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.n5(boolean):void");
    }

    public final void n6(defpackage.rg0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.n6(rg0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final int n7(int i) {
        SparseIntArray sparseIntArray = this.j5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Rd;
            Rd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void n8(ik ikVar, Runnable runnable) {
        if (!this.isFinished) {
            if (ik.n(d7b.u(this.currentAccount, ikVar.a).m()).b < ikVar.b) {
                jk jkVar = ikVar.a;
                if (jkVar == jk.a) {
                    new y8b(getParentActivity(), getResourceProvider(), ikVar.a(), 13, os4.h(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (jkVar == jk.b) {
                    new trb(getParentActivity(), getResourceProvider(), ikVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void n9(TLRPC.TL_inlineBotWebView tL_inlineBotWebView) {
        long j;
        TLRPC.User user = this.X1.getAdapter().x0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        iad b = iad.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, i7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.I1.O().l(b) != null) {
            return;
        }
        String E1 = lj7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            lj7.s1(this.currentAccount);
            lj7.g5(E1, this);
            return;
        }
        fy0 fy0Var = new fy0(getParentActivity(), getResourceProvider());
        fy0Var.B(false);
        fy0Var.C0 = true;
        fy0Var.m0 = getParentActivity();
        fy0Var.x(this, b);
        fy0Var.show();
    }

    public final void na(boolean z) {
        CharSequence M0;
        if (!W7() && !w7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.o6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    ab7 ab7Var = (ab7) sparseArrayArr[i2].valueAt(i3);
                    if (ab7Var.E4()) {
                        i = 3;
                    } else if (ab7Var.U3()) {
                        if (ab7Var.a4()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (ab7Var.B3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            dg2 dg2Var = this.Aa;
            if (dg2Var != null && dg2Var.d()) {
                this.Aa.setHiddenByScroll(true);
            }
            Bundle j = io4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            om3 om3Var = new om3(j);
            om3Var.E2 = this;
            presentFragment(om3Var);
            return;
        }
        if (W7()) {
            if (a() > 0) {
                M0 = hi6.M0(2131750488, null);
            } else if (bf2.T(this.e) && !this.e.megagroup) {
                M0 = hi6.M0(2131750490, null);
            } else {
                M0 = hi6.M0(2131750489, null);
            }
        } else {
            M0 = hi6.M0(2131750491, null);
        }
        if (z) {
            um5 um5Var = this.z2;
            if (um5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    um5Var = w4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = um5Var;
                } else {
                    return;
                }
            }
            um5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().i(11), true);
            return;
        }
        um5 um5Var2 = this.A2;
        if (um5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            um5Var2 = w4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = um5Var2;
        }
        um5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final int nb(defpackage.ab7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.nb(ab7):int");
    }

    public final void nc(TLRPC.TL_game tL_game, ab7 ab7Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
            String M0 = hi6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (X1 != null) {
                str3 = by2.m(0, X1.first_name, X1.last_name);
            }
            deVar.U = hi6.a0(null, null, 2131752993, str3);
            alertDialog$Builder.j(hi6.M0(2131747473, null), new xp1(this, tL_game, ab7Var, str, j));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            showDialog(deVar);
            return;
        }
        String p = rlc.p(X1);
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
                    presentFragment(new lad(str, str2, tL_game.title, tL_game.short_name, ab7Var));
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
        lad.b0(str, ab7Var, parentActivity, str6, str3);
    }

    public final void nd(boolean z) {
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.E2(z);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof gw1) && ((gw1) eVar).U7()) {
                return false;
            }
        }
        if (this.Z6 && !this.Eb) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean o() {
        return this.Q9;
    }

    public final void o5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.o5():void");
    }

    public final void o6(int r40, java.lang.Object... r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.o6(int, java.lang.Object[]):void");
    }

    public final int o7(int i) {
        SparseIntArray sparseIntArray = this.i5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Rd;
            Rd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void o8(TLRPC.Document document) {
        this.L4.put(document, 0);
        qga.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, W6(), 0L, i7(), this.y5);
    }

    public final void o9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, ab7 ab7Var, int i2, int i3, ab7 ab7Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.qd = true;
            this.A0.m1();
            Bundle bundle = new Bundle();
            final long B0 = ab7.B0(((ab7) arrayList.get(0)).k);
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
            gw1Var.Nb(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                gw1Var.e8 = i;
            }
            if (ab7Var != null && (messageReplies = ab7Var.k.replies) != null && (messageReplies2 = gw1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (ab7Var != null && (tL_messageReactions = ab7Var.k.reactions) != null) {
                gw1Var.m4.k.reactions = tL_messageReactions;
            }
            mv6 mv6Var = new mv6(this, new boolean[]{false}, i2, gw1Var, (byte) 12);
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
                rv7.f(this.currentAccount).a(new jr1(this, classGuid, mv6Var, gw1Var), rv7.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        gw1 gw1Var2 = gw1.this;
                        lj7 messagesController = gw1Var2.getMessagesController();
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
                        messagesController.V3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((ab7) o40.h(1, arrayList)).f1(), 1, false, 0, true, gw1Var2.x4, null);
                    }
                });
                return;
            }
            mv6Var.run();
            return;
        }
        this.pd = 0;
        this.qd = false;
        this.A0.m1();
        if (ab7Var2 != null) {
            sa(ab7Var2);
        } else if (getParentActivity() != null) {
            m41.b0(this).t(hi6.M0(2131752294, null), this.Ga).j();
        }
    }

    public final void oa(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        ab7 ab7Var;
        eb7 eb7Var = this.x5;
        if (eb7Var != null && this.hb == null) {
            TLRPC.Peer peer = null;
            if (eb7Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                ab7 ab7Var2 = this.F5;
                if (ab7Var2 == this.m4) {
                    ab7Var = null;
                } else {
                    ab7Var = ab7Var2;
                }
                eb7Var.e(i2, webPage, fieldText, ab7Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.bc = this.a0.o3;
                Context context = this.m1.getContext();
                tm0 tm0Var = this.S8;
                eb7 eb7Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                ew1 ew1Var = this.Ga;
                vv1 vv1Var = this.D5;
                if (vv1Var != null && vv1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                rt1 rt1Var = new rt1(this, context, this, tm0Var, eb7Var2, user, chat, i3, ew1Var, i, z);
                this.hb = rt1Var;
                this.x5.x = rt1Var;
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Ja) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Ja.peers.get(0).peer;
                }
                this.hb.setSendAsPeer(peer);
                o5();
                this.m1.addView(this.hb);
                if (this.bc) {
                    ws1 ws1Var = this.a0;
                    ws1Var.U0 = true;
                    tz1 tz1Var = ws1Var.V0;
                    if (tz1Var != null) {
                        tz1Var.s(true);
                    }
                    this.a0.g2();
                    this.S3 = true;
                }
                bm.j3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void ob() {
        pb(false, null);
    }

    public final void oc(boolean z) {
        xz xzVar = this.Dc;
        if (z) {
            if (xzVar == null) {
                xz xzVar2 = new xz(this, (byte) 3);
                this.Dc = xzVar2;
                bm.g3(xzVar2, 100L);
                return;
            }
            return;
        }
        if (xzVar != null) {
            bm.r(xzVar);
        }
        this.Dc = null;
        this.Cc = false;
        gd(true);
    }

    public final void od(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        c12 c12Var = this.y1;
        boolean z3 = false;
        if (c12Var != null) {
            int i5 = 2;
            if (this.sb) {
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
            v37 v37Var = c12Var.e[6];
            if (v37Var != null) {
                ((kw1) v37Var.b).b(z, true);
            }
            c12 c12Var2 = this.y1;
            if (this.sb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c12Var2.b(5).c = z2;
            v37 v37Var2 = c12Var2.e[5];
            if (v37Var2 != null) {
                ((kw1) v37Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        pd();
        jo joVar = this.k3;
        if (joVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            joVar.setClickable(z3);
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
        G7();
        if (!getMessagesController().N3() && getMessagesController().J3 <= 0 && getMessagesController().d4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ab7 ab7Var = (ab7) arrayList.get(i);
                if (ab7Var != null && !ab7Var.Q3() && ((ab7.T4(ab7Var.k) || ab7Var.i4()) && !ab7Var.H4() && (ab7Var.k.media_unread || bf2.V(this.e)))) {
                    adc.z(ab7Var, false);
                }
            }
        }
        this.U3 = false;
        H7();
        ArrayList arrayList2 = adc.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        u11 u11Var = this.Bc;
        if (u11Var != null) {
            u11Var.a(false);
            this.Bc = null;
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
        if (this.bc) {
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.o1();
                ws1 ws1Var2 = this.a0;
                ws1Var2.U0 = false;
                tz1 tz1Var = ws1Var2.V0;
                if (tz1Var != null) {
                    tz1Var.s(false);
                }
            }
            this.bc = false;
        }
        if (this.K1 != null) {
            bm.g3(new iq1(this, (byte) 0), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            e41 I = m41.b0(this).I(2131623993, hi6.M0(2131743155, null), hi6.M0(2131743157, null));
            I.j = 5000;
            I.w = new iq1(this, (byte) 1);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        dg2 dg2Var = this.Aa;
        if (dg2Var != null && dg2Var.d()) {
            this.Aa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ab7 ab7Var;
        long j;
        long j2;
        long j3;
        yr1 yr1Var = this.p1;
        if (yr1Var != null) {
            ViewTreeObserver viewTreeObserver = yr1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new oq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        L5(true);
        if (!bm.R1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (ab7Var = MediaController.y().v0) != null && ab7.N4(ab7Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Ga);
                    getFileLoader().e0(ab7Var.F0(), false);
                    MediaController.y().l(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (ab7Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(ab7Var, null, null, null, null, null, null, 0, this.ib, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.r0().k4 = this;
                    }
                    D7(false);
                    MediaController.y().w0 = null;
                }
            } else if (PhotoViewer.C0() && PhotoViewer.r0().m2) {
                PhotoViewer r02 = PhotoViewer.r0();
                if (r02.G2.c0()) {
                    if (r02.Z2) {
                        r02.G2.r0(false);
                    }
                    MediaController y = MediaController.y();
                    tpc tpcVar = r02.G2;
                    ab7 ab7Var2 = r02.S4;
                    if (tpcVar != null && ab7Var2 != null) {
                        int i = ab7Var2.K1;
                        wf4.H(i).e0(ab7Var2.F0(), true);
                        y.G0 = false;
                        y.m();
                        y.F0 = tpcVar;
                        y.v0 = ab7Var2;
                        int i2 = y.n0 + 1;
                        y.n0 = i2;
                        tpcVar.K = new gu6(y, i2, ab7Var2, (byte) 0);
                        y.Q0 = false;
                        TextureView textureView = y.H0;
                        if (textureView != null) {
                            tpcVar.z0(textureView);
                        }
                        y.d(ab7Var2);
                        y.l0();
                        y.h0 = false;
                        ab7 ab7Var3 = y.v0;
                        y.v0 = ab7Var2;
                        if (!goa.k(true)) {
                            y.v0(y.s);
                        }
                        y.u0(y.v0);
                        rv7.f(i).k(rv7.j2, ab7Var2, ab7Var3);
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
        jq1 jq1Var = this.ya;
        float f = 0.0f;
        if (z && this.ta && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof gw1) {
                this.R4 = true;
                gw1 gw1Var = (gw1) eVar;
                gw1Var.va = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(bm.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-bm.M(8.0f));
                this.ua = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ws1 ws1Var = this.a0;
                if (ws1Var != null) {
                    ws1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), -2146483649);
                }
                zs1 zs1Var = this.T;
                if (zs1Var != null) {
                    zs1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), -2146483649);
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
                ws1 ws1Var3 = gw1Var.a0;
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
                this.qa = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new fl(this, gw1Var, (byte) 6));
                Qc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.xa = animatorSet;
                animatorSet.addListener(new mr1(this, gw1Var, runnable));
                this.xa.setDuration(300L);
                this.xa.setInterpolator(f73.f);
                this.xa.playTogether(ofFloat2);
                bm.g3(jq1Var, 200L);
                return this.xa;
            }
        }
        if (this.La && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof z9c) {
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
                this.Na = f;
                ofFloat.addUpdateListener(new lf0(this, (byte) 2));
                this.Ma = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                uu1 uu1Var = this.m1;
                if (uu1Var != null) {
                    uu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.xa = animatorSet2;
                animatorSet2.addListener(new nr1(this, z, runnable));
                this.xa.setDuration(150L);
                this.xa.playTogether(ofFloat);
                if (z) {
                    bm.g3(jq1Var, 200L);
                } else {
                    this.xa.start();
                }
                return this.xa;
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
            fr5 fr5Var = this.parentLayout;
            if (fr5Var != null && !fr5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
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
        isa isaVar;
        bm.r(this.Cb);
        e10 e10Var = this.ub;
        if (e10Var != null) {
            e10Var.w = null;
            kva kvaVar = (kva) e10Var.d;
            if (kvaVar.e(e10Var)) {
                kvaVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = adc.O;
        ArrayList arrayList = new ArrayList(adc.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ab7 ab7Var = (ab7) obj;
            if (ab7.B0(ab7Var.k) == j) {
                adc.B(ab7Var);
            }
        }
        getMessagesController().G4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        z02 z02Var = this.c4;
        if (z02Var != null) {
            bm.r(z02Var.f);
            z02Var.I = false;
            me4 me4Var = z02Var.h;
            me4Var.e &= me4Var.d;
            me4Var.b();
            ce4 ce4Var = z02Var.G;
            if (ce4Var != null) {
                ce4Var.a.b(false);
                ce4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = (HashMap) de4.a.b;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.f1();
        }
        yr1 yr1Var = this.p1;
        if (yr1Var != null && (isaVar = yr1Var.d0) != null) {
            isaVar.b(yr1Var.H);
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
        iz2 e = iz2.e();
        if (e.l == this.J9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ha);
        rv7.e().j(this.ia);
        getNotificationCenter().j(this.ja);
        getNotificationCenter().j(this.ka);
        H7();
        oo1 oo1Var = this.d6;
        if (oo1Var != null) {
            bm.r(oo1Var);
            this.d6 = null;
        }
        rv7 notificationCenter = getNotificationCenter();
        lt1 lt1Var = this.Pa;
        notificationCenter.getClass();
        boolean z2 = o21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(lt1Var)) {
                notificationCenter.o();
            }
            lj7 messagesController = getMessagesController();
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
            o9d o9dVar = this.Mb;
            if (o9dVar != null) {
                o9dVar.a();
                this.Mb = null;
            }
            getNotificationCenter().n(this, rv7.s);
            if (this.g4 == 0 && bm.R1()) {
                getNotificationCenter().k(rv7.j0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController y = MediaController.y();
                if (y.G1 == null) {
                    y.G1 = new pw(y, (byte) 9);
                }
                a.d.postDelayed(y.G1, 5000L);
            }
            c64 c64Var = this.T3;
            if (c64Var != null) {
                c64Var.g();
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
            if (bf2.T(this.e)) {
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
            gs1 gs1Var = this.B0;
            if (gs1Var != null) {
                gs1Var.N();
            }
            et1 et1Var = this.Ya;
            if (et1Var != null) {
                et1Var.c();
            }
            this.Da = null;
            fr5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Wd ? 1 : 0);
                fr5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((ne0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Wd = false;
            u11 u11Var = this.Bc;
            if (u11Var != null) {
                u11Var.a(false);
                this.Bc = null;
            }
            ie2 ie2Var = this.Ia;
            gw1 gw1Var = ie2Var.a;
            ArrayList arrayList2 = ie2Var.f;
            ArrayList arrayList3 = ie2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                gw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                gw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            p19 p19Var = this.v8;
            if (p19Var != null) {
                p19Var.b(true);
                this.v8 = null;
            }
            g5b g5bVar = this.xd;
            if (g5bVar != null) {
                g5bVar.setMessageCell(null);
                bm.E2(this.xd);
                this.xd = null;
                return;
            }
            return;
        }
        km4.j("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.lc = true;
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null && ab7.N4(ab7Var.k)) {
            MediaController.y().k(true, true);
        } else {
            MediaController.y().o0(this.N8, null, null, false);
        }
        g5b g5bVar = this.xd;
        if (g5bVar != null) {
            g5bVar.setMessageCell(null);
            bm.E2(this.xd);
            this.xd = null;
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
                qga.B(ws1Var.R).n0(ws1Var.X3, ws1Var.Y3);
            }
            ws1Var.Y3 = null;
            ws1Var.X3 = null;
        }
        os1 os1Var = this.X1;
        if (os1Var != null && os1Var.getAdapter() != null) {
            w77 adapter = this.X1.getAdapter();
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
                o51Var3.p1.p0();
            }
            vg2 vg2Var = this.Da;
            if (vg2Var != null && (b32Var = vg2Var.N1) != null) {
                b32Var.p1.p0();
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
            chatAttachAlertPhotoLayout.l0(z4);
            this.Y1.p1.p0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
                String M0 = hi6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131746954, null);
                alertDialog$Builder.g(hi6.M0(2131746942, null), new dq1(this, (byte) 2));
                alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Pa(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Pa(2);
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
                    hvc.l(this.e, null, this.r8, null, getParentActivity(), this, getAccountInstance());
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
                hvc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            hvc.h(getParentActivity(), null, i);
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
            m55 m55Var = this.J;
            if (m55Var != null) {
                Iterator it = m55Var.w.iterator();
                while (it.hasNext()) {
                    pm0 pm0Var = ((rm0) it.next()).j0;
                    if (pm0Var != null) {
                        pm0Var.h = true;
                    }
                }
            }
            m55 m55Var2 = this.K;
            if (m55Var2 != null) {
                Iterator it2 = m55Var2.w.iterator();
                while (it2.hasNext()) {
                    pm0 pm0Var2 = ((rm0) it2.next()).j0;
                    if (pm0Var2 != null) {
                        pm0Var2.h = true;
                    }
                }
            }
            Paint paint = this.Y8;
            if (paint != null) {
                paint.setColor(getThemedColor(cyb.m8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (Q7()) {
                    i2 = cyb.Ea;
                } else {
                    i2 = cyb.Tc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            at1 at1Var = this.d1;
            if (at1Var != null) {
                at1Var.setAccentColor(getThemedColor(cyb.xi));
            }
            ny0 ny0Var = this.I0;
            if (ny0Var != null && ny0Var.getBackground() != null && ((themedColor4 = getThemedColor(cyb.xi)) != this.L0 || this.ac != cyb.I.o())) {
                this.L0 = themedColor4;
                this.ac = cyb.I.o();
                Drawable background = this.I0.getBackground();
                cyb.F1(background, themedColor4, false);
                cyb.F1(background, uxb.b(themedColor4), true);
            }
            ub();
        } catch (Exception e) {
            bg4.g(e, true);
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
                numberTextView.setTextColor(getThemedColor(cyb.Qe));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(cyb.Pe));
            }
            fd6 fd6Var = this.i2;
            if (fd6Var != null && this.S0) {
                fd6Var.setEmojiColor(getThemedColor(cyb.Re));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(cyb.s6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(cyb.xi)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(cyb.B6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            rp8 rp8Var = this.Nd;
            if (rp8Var != null && (i = this.T0) >= 0) {
                rp8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(cyb.j7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int v0 = cyb.v0(null, cyb.j7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(v0, v0);
                    }
                }
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        vw1 vw1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = rv7.r;
        int i2 = rv7.L2;
        int i3 = rv7.I0;
        int i4 = rv7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                dd();
            }
            iArr = this.ha == 0 ? new int[]{i, i4, i3, i2, rv7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = rlc.D(this.f) ? new int[]{i, i4, i3, i2, rv7.X} : null;
            ws1 ws1Var = this.a0;
            if (ws1Var != null && (vw1Var = ws1Var.H2) != null) {
                bm.r(vw1Var);
                ws1Var.H2 = null;
            }
        }
        o5();
        this.ha = getNotificationCenter().p(iArr, this.ha, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.p6(int, java.lang.Object[]):void");
    }

    public final float p7(float f) {
        gw1 gw1Var = this.Fa;
        if (gw1Var != null) {
            this = gw1Var;
        }
        d12 d12Var = this.b1;
        if (d12Var == null) {
            return 0.0f;
        }
        return d12Var.c(f);
    }

    public final void p8(TLRPC.Document document) {
        this.L4.put(document, 0);
        qga.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, W6(), 0L, i7(), this.y5);
    }

    public final void p9(long j, long j2) {
        fr0.b(this.currentAccount).i(j, j2, false);
        this.Oc = null;
    }

    public final void pa(String str, boolean z) {
        boolean z2;
        ts1 ts1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                c6();
                um5 um5Var = this.K1;
                if (um5Var != null && um5Var.W) {
                    um5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                um5 um5Var2 = this.L1;
                if (um5Var2 != null && um5Var2.W) {
                    um5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    bm.g3(new qm1(this, str, (byte) 3), 200L);
                    return;
                }
                this.J3 = str;
                this.I3 = str;
                boolean contains = str.contains("@");
                c5(true);
                if (!this.actionBar.o0) {
                    this.Hd.a(true, true);
                    t7 t7Var2 = this.j0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    r6 r6Var = this.g0;
                    if (r6Var != null) {
                        r6Var.e(8);
                    }
                    jt2 jt2Var = this.f0;
                    if (jt2Var != null) {
                        jt2Var.b(false);
                    }
                    if ((this.s4 == 0 || (i = this.g4) == 3 || i == 8) && (t7Var = this.k0) != null) {
                        t7Var.setVisibility(0);
                    }
                    t7 t7Var3 = this.p0;
                    if (t7Var3 != null && this.ma) {
                        t7Var3.setVisibility(8);
                    }
                    r6 r6Var2 = this.q0;
                    if (r6Var2 != null && this.na) {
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
                    od(0, 0, -1);
                    Oc(false);
                }
                ht1 ht1Var = this.D1;
                if (ht1Var != null && ht1Var.F > 0.5f) {
                    ht1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!bf2.V(this.e) || !bf2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    ml5.a(i3).b(3).a();
                } else {
                    ml5 a = ml5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                rs1 rs1Var = this.F1;
                if (rs1Var != null) {
                    rs1Var.h.clear();
                }
                t7 t7Var6 = this.k0;
                if (t7Var6 != null) {
                    this.kd = true;
                    t7Var6.G(false);
                    this.kd = false;
                }
                t7 t7Var7 = this.k0;
                if (t7Var7 != null) {
                    t7Var7.setSearchFieldCaption(null);
                    this.k0.P(str, false);
                    this.k0.setSearchFieldHint(hi6.M0(2131745403, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                hd(0, true);
                this.s2.e(true, true);
                mc(true);
                ts1 ts1Var2 = this.E1;
                if (ts1Var2 != null) {
                    ts1Var2.b(!contains);
                    qd();
                }
                if ((contains || z) && this.J3 != null && (ts1Var = this.E1) != null) {
                    int currentPosition = ts1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.f(b, b);
                    }
                }
                ml5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof pw1) {
                    ((pw1) currentView).a.sd(this.J3);
                }
            }
        }
    }

    public final void pb(boolean r12, defpackage.oo1 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.pb(boolean, oo1):void");
    }

    public final void pc(yd2 yd2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.jc != yd2Var || this.kc != i3) {
            ab7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null && (ab7.n1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ab7.n1(messageObject);
                if (ab7.Y4(tL_messageMediaPoll) && !ab7.W4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(hi6.M0(2131746801, null));
                        this.jc = yd2Var;
                        this.kc = i3;
                        this.C2.x(s7(yd2Var, i2), t7(yd2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(hi6.M0(2131746800, null));
                this.jc = yd2Var;
                this.kc = i3;
                this.C2.x(s7(yd2Var, i2), t7(yd2Var, i3), true);
            }
        }
    }

    public final void pd() {
        jo joVar = this.j3;
        if (joVar != null) {
            boolean z = !hi6.a0;
            int i = this.L3;
            if (i < 0) {
                joVar.c("", z, true);
            } else if (i == 0) {
                joVar.c(hi6.M0(2131747813, null), z, true);
            } else if (this.G3) {
                joVar.c(hi6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.Gd.f) {
                joVar.c(hi6.a0(null, null, 2131747471, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                joVar.c(hi6.G(i, "SearchMessagesResultCount", hi6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final aa2 q() {
        return this.p1;
    }

    public final boolean q5() {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = hi6.M0(2131744944, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(hi6.a0("SlowModeHint", null, 2131744945, slowModeTimer));
        o40.v(null, 2131747473, alertDialog$Builder, null);
        return false;
    }

    public final void q6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.q6(int, java.lang.Object[]):void");
    }

    public final float q7(nbc nbcVar) {
        float f;
        rbc rbcVar = this.g2;
        if (rbcVar != null) {
            float M = bm.M(7.0f);
            float h = rbcVar.h(nbcVar);
            if (nbcVar == nbc.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (bm.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void q8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            j9b.o1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void q9(ab7 ab7Var, Long l, Runnable runnable) {
        d7b.v(this.currentAccount, false).k0(ab7Var, l.longValue(), runnable, false);
    }

    public final boolean qa(String str, yd2 yd2Var, CharacterStyle characterStyle, int i, int i2) {
        gw1 gw1Var;
        zn1 zn1Var;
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
        if (yd2Var != null && (characterStyle != null || i2 != 1)) {
            gw1Var = this;
            zn1Var = new zn1(gw1Var, i, i2, characterStyle, yd2Var);
        } else {
            gw1Var = this;
            zn1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (bf2.K(gw1Var.e, false) != null) {
                try {
                    if (Sd == null) {
                        Sd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Td = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Sd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (bf2.O(matcher.group(2), gw1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = cq8.g(parse);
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
                                if (bf2.c0(gw1Var.e) && i3 != gw1Var.c()) {
                                    return false;
                                }
                                gw1Var.L7 = true;
                                if (gw1Var.g4 == 2) {
                                    gw1Var.p9.r(parseInt);
                                    gw1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                gw1Var.R7 = U;
                                if (U >= 0) {
                                    gw1Var.S7 = parseInt;
                                }
                                gw1Var.qb(parseInt, i, true, 0, false, 0, num, g, zn1Var);
                                return true;
                            }
                            gw1Var2 = gw1Var;
                        } catch (Exception e) {
                            e = e;
                            bg4.g(e, true);
                            return z;
                        }
                    } else {
                        gw1Var2 = gw1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Td.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (bf2.O(matcher2.group(2), gw1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        gw1Var2.z8 = queryParameter2;
                                        gw1Var2.Z4(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            bg4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (bf2.O(lowerCase, gw1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (gw1Var2.g4 == 2) {
                            gw1Var2.p9.r(intValue3);
                            gw1Var2.finishFragment();
                            return true;
                        }
                        gw1Var2.qb(intValue3, i, true, 0, false, 0, null, null, zn1Var);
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
                    Pattern pattern = Ud;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Ud = pattern;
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
                    byte[] g2 = cq8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (bf2.c0(gw1Var3.e) && (f = gw1Var3.getMessagesController().j4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = gw1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    gw1Var3.L7 = true;
                    if (gw1Var3.g4 == 2) {
                        gw1Var3.p9.r(parseInt2);
                        gw1Var3.finishFragment();
                        return true;
                    }
                    gw1Var3.qb(parseInt2, i, true, 0, false, 0, num2, g2, zn1Var);
                    return true;
                } catch (Exception e4) {
                    bg4.g(e4, true);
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
                ma(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            gw1 gw1Var4 = gw1Var;
            gw1Var4.L7 = true;
            if (gw1Var4.g4 == 2) {
                gw1Var4.p9.r(intValue9);
                gw1Var4.finishFragment();
                return true;
            }
            gw1Var4.qb(intValue9, i, true, 0, false, 0, null, null, zn1Var);
            return true;
        }
    }

    public final void qb(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.qb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void qc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= lj7.s1(this.currentAccount).n4.s2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!dlc.h(this.currentAccount).p() && !lj7.s1(this.currentAccount).N3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = lj7.s1(i3).n4.y3.i;
                } else {
                    d = lj7.s1(i3).n4.z3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new dic(bm.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    m41 b0 = m41.b0(this);
                    if (z) {
                        i = 2131743360;
                    } else {
                        i = 2131751307;
                    }
                    String M0 = hi6.M0(i, null);
                    if (z) {
                        i2 = 2131743359;
                    } else {
                        i2 = 2131751306;
                    }
                    e41 I = b0.I(2131624208, M0, bm.J2(bm.Q2(hi6.M0(i2, null), -1, 2, new sm1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void qd() {
        c6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(hi6.a0(null, null, 2131749075, str));
            this.a4.setEmptyView(this.s2);
            return;
        }
        this.a4.setEmptyView(null);
        this.s2.setVisibility(8);
    }

    @Override
    public final boolean r(final defpackage.om3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.z9c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.r(om3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, z9c):boolean");
    }

    public final void r5(Runnable runnable, ik ikVar, boolean z) {
        if (ikVar != null && z) {
            xw0 xw0Var = new xw0(this, ikVar, runnable, (byte) 26);
            d7b u = d7b.u(this.currentAccount, ikVar.a);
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

    public final void r6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.r6(int, java.lang.Object[]):void");
    }

    public final va7 r7(ab7 ab7Var) {
        if (ab7Var.d1() != 0) {
            va7 va7Var = (va7) this.P6.f(ab7Var.d1());
            if (va7Var == null || (va7Var.d.size() > 1 && va7Var.d(ab7Var) != null)) {
                return va7Var;
            }
            return null;
        }
        return null;
    }

    public final void r8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, op1 op1Var) {
        String str4;
        odc odcVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            oo1 oo1Var = new oo1(this, (byte) 17);
            String[] strArr = xdc.N1;
            if (parentActivity == null) {
                odcVar = null;
            } else {
                odc odcVar2 = new odc(parentActivity, str, str4, inputPeer, i2, richMessage, oo1Var);
                odcVar2.J0(z);
                odcVar2.I1 = this;
                odcVar2.J1 = op1Var;
                if (getParentActivity() != null) {
                    showDialog(odcVar2);
                }
                odcVar = odcVar2;
            }
            odcVar.n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = lj7.s1(this.currentAccount).Z3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Ad(true);
            }
        }
    }

    public final void r9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        dk.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ra(ab7 ab7Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = ab7Var.k.peer_id;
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
        bundle.putInt("message_id", ab7Var.M1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new gw1(bundle));
        }
    }

    public final void rb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.rb(java.lang.CharSequence, boolean):void");
    }

    public final void rc(boolean z) {
        if (this.R != null) {
            if (!bm.R1() && !this.v4 && this.f == null) {
                Boolean bool = this.fc;
                if (bool == null) {
                    bool = Boolean.valueOf(ye6.e(360928));
                    this.fc = bool;
                }
                if (bool.booleanValue()) {
                    this.ec = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && goa.c()) {
                if (z == this.ec) {
                    return;
                }
                this.ec = z;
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
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new hr1(this, (byte) 3)).start();
                return;
            }
            this.ec = z;
            FrameLayout frameLayout2 = this.R;
            if (!z) {
                i = 4;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void rd() {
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
            yr1 yr1Var = this.p1;
            if (yr1Var != null) {
                yr1Var.b();
            }
        }
    }

    public final void s5() {
        if (this.O3 != null) {
            return;
        }
        st1 st1Var = new st1(this, getParentActivity(), this, this.Ga);
        this.O3 = st1Var;
        this.m1.addView(st1Var, 17, h3f.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void s6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.s6(int, java.lang.Object[]):void");
    }

    public final float s7(yd2 yd2Var, float f) {
        int[] iArr = this.hc;
        yd2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void s8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, op1 op1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            xdc.L0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, op1Var, new oo1(this, (byte) 16)).n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = lj7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Ad(true);
            }
        }
    }

    public final void s9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        rv7 f = rv7.f(this.currentAccount);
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
        f.k(rv7.v, arrayList, valueOf, bool, bool);
    }

    public final void sa(ab7 ab7Var) {
        if (rlc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = ab7Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                k(messageFwdHeader.saved_from_msg_id, ab7Var.f1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = ab7Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", ab7Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        on1 on1Var = this.Sa;
        if (on1Var != null) {
            bm.r(on1Var);
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null && this.m1 != null && ws1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
            this.Ra = this.m1.getKeyboardHeight();
        } else {
            this.Ra = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.o8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb(TLRPC.Chat chat, TLRPC.User user) {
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
                String M0 = hi6.M0(2131745406, null);
                SpannableString spannableString = new SpannableString(io4.x(M0, " ", str));
                spannableString.setSpan(new es4(cyb.v8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                py6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void sc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = hi6.M0(2131752632, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752633, null);
        alertDialog$Builder.j(hi6.M0(2131745963, null), new om1(this, (byte) 4));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        showDialog(deVar);
    }

    public final void sd(String str) {
        if (this.g4 == 7 && !TextUtils.equals(this.J3, str)) {
            c6();
            mc(true);
            this.J3 = str;
            this.I3 = str;
            c5(false);
            I5(true);
            this.f7 = 0L;
            this.C7 = false;
            ml5.a(this.currentAccount).b(this.d4).a();
            this.b4.f();
            this.a4.requestLayout();
            if (this.a4.getLayoutManager() != null) {
                this.a4.getLayoutManager().m0(0);
            }
            qd();
            this.s2.e(true, true);
            M6();
        }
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
        es1 es1Var;
        TLRPC.Message message;
        long j;
        pe0 pe0Var;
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
                this.na = !this.inPreviewMode;
                this.q0.e(0);
            } else {
                this.na = false;
                this.q0.e(8);
            }
        }
        yr1 yr1Var = this.p1;
        float f4 = 0.0f;
        if (yr1Var != null) {
            yr1Var.setOccupyStatusBar(!z);
            yr1 yr1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            yr1Var2.setLayoutParams(h3f.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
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
        bpb bpbVar = this.s1;
        if (bpbVar != null) {
            if (this.r5 && !z && ((ws1Var = this.a0) == null || !ws1Var.o4)) {
                i2 = 0;
            }
            bpbVar.setVisibility(i2);
        }
        os1 os1Var = this.X1;
        if (os1Var != null) {
            ViewPropertyAnimator animate = os1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(f73.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                pe0Var = new pe0(false);
            } else {
                pe0Var = null;
            }
            aVar.setBackButtonDrawable(pe0Var);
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
        es1 es1Var2 = this.A0;
        if (es1Var2 != null) {
            int childCount = es1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                es1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = es1Var.getChildAt(i3);
                ab7 a = b7e.a(childAt);
                if (a != null && (message = a.k) != null && message.media_unread && message.mentioned) {
                    if (!ab7.T4(message) && !a.i4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            lc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        lj7 messagesController = getMessagesController();
                        int f1 = a.f1();
                        if (bf2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, f1, this.l6);
                        a.k.media_unread = false;
                    }
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        yd2Var.setHighlighted(false);
                        yd2Var.t3();
                    }
                }
                i3++;
            }
            es1Var.setItemAnimator(null);
        }
        Oc(false);
        td();
        qs1 qs1Var = this.m2;
        if (qs1Var != null) {
            if (!z && !this.rb) {
                z3 = true;
            } else {
                z3 = false;
            }
            qs1Var.setEnabled(z3);
        }
        qs1 qs1Var2 = this.o2;
        if (qs1Var2 != null) {
            if (!z && !this.rb) {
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
        uu1 uu1Var = this.m1;
        if (uu1Var != null) {
            if (this.inBubbleMode || this.rb || this.inPreviewMode) {
                z4 = false;
            }
            uu1Var.setOccupyStatusBar(z4);
        }
    }

    public final void t5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Ic > 1000) {
            z = true;
        }
        on1 on1Var = this.Jc;
        bm.r(on1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        bm.g3(on1Var, j);
    }

    public final void t6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.t6(java.lang.Object[]):void");
    }

    public final float t7(yd2 yd2Var, float f) {
        int[] iArr = this.hc;
        yd2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void t8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, op1 op1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            xdc.L0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, op1Var, new oo1(this, (byte) 19)).n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = lj7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Ad(true);
            }
        }
    }

    public final void t9() {
        if (!p5(this.a0.getSendButton())) {
            if (getMediaController().H(this.v5)) {
                getMediaController().l(true, true, false, false);
            }
            TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = new TLRPC.TL_messages_sendScheduledMessages();
            tL_messages_sendScheduledMessages.peer = getMessagesController().j1(this.l6);
            if (this.w5 != null) {
                for (int i = 0; i < this.w5.d.size(); i++) {
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((ab7) this.w5.d.get(i)).f1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.f1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new km(this, tL_messages_sendScheduledMessages, (byte) 15));
        }
    }

    public final boolean ta(yd2 yd2Var, ab7 ab7Var) {
        yd2 yd2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        fn m;
        Bitmap m2;
        if (yd2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2Var2 = (yd2) childAt;
                    if (yd2Var2.getMessageObject().T(ab7Var)) {
                        break;
                    }
                }
            }
        }
        yd2Var2 = yd2Var;
        if (ab7.N4(ab7Var.k)) {
            Bb(ab7Var, true);
        }
        if (ab7.N4(ab7Var.k) && !ab7Var.F2(true) && goa.w0 && ab7Var.B() && !si3.B(ab7.B0(ab7Var.k)) && !ab7Var.z0 && !ab7Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            wf4 fileLoader = getFileLoader();
            TLRPC.Document F0 = ab7Var.F0();
            fileLoader.getClass();
            wf4.K.b(new g33(fileLoader, F0, ab7Var, (byte) 24));
        }
        PhotoViewer.r0().T1(null, this, this.Ga);
        ab7 ab7Var2 = MediaController.y().v0;
        if (yd2Var2 != null && ab7Var2 != null && ab7.N4(ab7Var2.k)) {
            getFileLoader().e0(ab7Var2.F0(), false);
            if (ab7Var2.T(ab7Var) && (m = yd2Var2.getPhotoImage().m()) != null && this.N8 != null && this.K8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.N8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    bg4.g(th, true);
                }
            }
            MediaController.y().l(true, true, false, ab7Var2.T(ab7Var));
        }
        if (this.g4 == 1 && (ab7.N4(ab7Var.k) || ab7Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                ab7 ab7Var3 = (ab7) this.M6.get(i2);
                if (ab7.N4(ab7Var3.k) || ab7Var3.D == 1) {
                    arrayList.add(0, ab7Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(ab7Var), this.l6, 0L, c(), this.ib);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (ab7Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(ab7Var, this, j, j2, j3, this.ib);
            if (!l1 && z) {
                getFileLoader().g(ab7Var.F0());
            }
        }
        D7(false);
        MediaController.y().w0 = null;
        return l1;
    }

    public final void tb(View view, ab7 ab7Var, jd9 jd9Var, View view2, float f, float f2, xd9 xd9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        xd9 xd9Var2;
        String str;
        TLRPC.Document e;
        ab7 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        rg0 rg0Var;
        g5b g5bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!T7() && ab7Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (xd9Var != null && xd9Var.a) {
                L5(true);
                if (view == null) {
                    rg0Var = K6(ab7Var.f1(), true);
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
                    TLRPC.Message message2 = ab7Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -w6b.b(ab7Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        m41 b0 = m41.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624224, 36, bm.V2(hi6.a0(null, null, 2131744592, str2))).k(true);
                        return;
                    }
                    b7b b7bVar = d7b.v(this.currentAccount, false).B;
                    if (b7bVar != null) {
                        b7bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    aab aabVar = new aab(parentActivity, i3, j2, this, ab7Var, arrayList, z6, false, 0L, this.Ga);
                    ab7Var.f1();
                    aabVar.L1 = this;
                    aabVar.M1 = rg0Var;
                    aabVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -w6b.b(ab7Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    m41 b02 = m41.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624224, 36, bm.V2(hi6.a0(null, null, 2131744592, str2))).k(true);
                    return;
                }
                b7b c0 = d7b.v(this.currentAccount, false).c0(ab7Var, this, 1L, true, true, null);
                if (c0 != null && (rg0Var instanceof rg0)) {
                    if (this.xd == null) {
                        this.xd = new g5b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        g5bVar = null;
                    } else {
                        ViewParent parent = this.xd.getParent();
                        g5b g5bVar2 = this.xd;
                        if (parent != layoutContainer) {
                            bm.E2(g5bVar2);
                            layoutContainer.addView(this.xd, h3f.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(g5bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.xd.bringToFront();
                        }
                        g5bVar = this.xd;
                    }
                    g5bVar.setMessageCell((rg0) rg0Var);
                    c0.o = g5bVar;
                    g5bVar.J = false;
                    g5bVar.b(1.0f, null);
                    rg0Var.getLocationInWindow(new int[2]);
                    g5bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (rg0Var instanceof yd2) {
                        i = ((yd2) rg0Var).W;
                    } else {
                        i = 0;
                    }
                    g5bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = ab7Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new rt8((e) this, 24, true).show();
            } else {
                if (ab7Var.x2() && xd9Var != null) {
                    for (int i4 = 0; i4 < ab7Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = ab7Var.k.reactions.results.get(i4);
                        if (xd9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !bf2.V(chat) && !bf2.w(26, this.e)) {
                    zu2.u(null, 2131745225, m41.b0(this), 2131624007, 36);
                    return;
                }
                td9.b(false);
                int size = ab7Var.y0().size();
                boolean L5 = ab7Var.L5(xd9Var, z2);
                int f1 = ab7Var.f1();
                long d1 = ab7Var.d1();
                to6 to6Var = this.P6;
                if (to6Var.f(d1) != null && (b = ((va7) to6Var.f(ab7Var.d1())).b(9)) != null) {
                    f1 = b.f1();
                }
                int i5 = f1;
                if (L5) {
                    rg0 K6 = K6(i5, true);
                    if (!goa.s1 && K6 != null && xd9Var != null && !getUserConfig().p() && size == 1) {
                        goa.B(true);
                        long j4 = xd9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(i7).r.get(xd9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = qm.e(i7, j4);
                        }
                        if (e != null) {
                            e41 q = m41.b0(this).q(e, hi6.M0(2131752177, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (jd9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        td9.d(this, jd9Var, K6, view2, f, f2, xd9Var, i8, i2);
                    }
                }
                if (L5 && xd9Var != null && (str = xd9Var.f) != null) {
                    bm.j2(hi6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(ab7Var.y0());
                qga sendMessagesHelper = getSendMessagesHelper();
                if (L5) {
                    xd9Var2 = xd9Var;
                } else {
                    xd9Var2 = null;
                }
                gr1 gr1Var = new gr1(this, z4, z, i5, L5, jd9Var, f, f2, xd9Var, ab7Var);
                this.jd = gr1Var;
                sendMessagesHelper.r0(ab7Var, arrayList2, xd9Var2, z2, z3, this, gr1Var);
                if (z || z4) {
                    Zc(ab7Var, true);
                    this.jd.run();
                }
                if (!z4) {
                    bm.g3(this.jd, 50L);
                }
            }
        }
    }

    public final void tc() {
        String str;
        if (this.Hc != null) {
            return;
        }
        if (this.F5 != null) {
            str = getMessagesController().c1(this.F5.S1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = hi6.M0(2131743369, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(hi6.a0(null, null, 2131743370, str));
        alertDialog$Builder.j(hi6.M0(2131751294, null), new om1(this, (byte) 14));
        alertDialog$Builder.g(hi6.M0(2131752564, null), new om1(this, (byte) 15));
        deVar.setOnDismissListener(new rm1(this, (byte) 7));
        this.Hc = alertDialog$Builder.o();
    }

    public final void td() {
        ws1 ws1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && d7() == 2666000) {
                this.H0.setText(hi6.M0(2131753868, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                bd();
                bpb bpbVar = this.s1;
                if (bpbVar != null) {
                    bpbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !bf2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!bf2.p(chat2) && !bf2.u(chat2) && !bf2.s(chat2) && !bf2.v(chat2) && !bf2.l(chat2) && !bf2.o(chat2) && !bf2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!bf2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (bf2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = cyb.xi;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, bm.M(14.0f), bm.M(14.0f));
                                    lp2 lp2Var = new lp2(null, mutate, bm.M(-6.0f), bm.M(-6.0f));
                                    int M = bm.M(14.0f);
                                    int M2 = bm.M(14.0f);
                                    lp2Var.e = M;
                                    lp2Var.f = M2;
                                    int M3 = bm.M(14.0f);
                                    int M4 = bm.M(14.0f);
                                    lp2Var.h = M3;
                                    lp2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(hi6.M0(2131753568, null)));
                                    spannableStringBuilder.setSpan(new es4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(lp2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = cyb.c6;
                                    ezb.R(textView, cyb.d0(0, cyb.v0(null, i2, false)), null, ezb.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new um1(this, (byte) 1));
                                } else {
                                    this.H0.setText(hi6.M0(2131749272, null));
                                }
                            } else {
                                boolean E1 = bm.E1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (E1) {
                                    textView2.setText(hi6.M0(2131745231, null));
                                } else {
                                    textView2.setText(hi6.a0("SendMessageRestricted", null, 2131745232, hi6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            bd();
                            bpb bpbVar2 = this.s1;
                            if (bpbVar2 != null) {
                                bpbVar2.f();
                            }
                        }
                    }
                }
                T5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(hi6.M0(2131751088, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        ps9.q("AwaitingEncryption", null, 2131753743, new Object[]{o40.l(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(hi6.M0(2131751087, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                        this.a0.setFieldText("");
                        getMediaDataController().F(this.l6, this.s4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.T.setVisibility(4);
                            if (!this.inPreviewMode && !this.rb && this.g4 != 3) {
                                this.a0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    h5();
                    Q4(false);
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
                    bm.w1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        boolean z;
        int i2;
        int i3;
        if (i == 0) {
            ea();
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
            ea();
            D5();
            rp8 rp8Var = this.Nd;
            if (rp8Var != null) {
                rp8Var.setAnimatedVisibility(this.Ed.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                on0 on0Var = this.Fd;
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
                rbc rbcVar = this.g2;
                if (rbcVar != null) {
                    rbcVar.setAlpha(f4);
                    rbc rbcVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    rbcVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                kd kdVar = this.Z3;
                on0 on0Var2 = this.Gd;
                if (kdVar != null) {
                    float f5 = on0Var2.e;
                    kdVar.setAlpha(f5);
                    kd kdVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    kdVar2.setVisibility(i6);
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
                w5();
                if (on0Var2.e >= 1.0f) {
                    z2 = false;
                }
                es1 es1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                es1Var.setVisibility(i4);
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

    public final void u5() {
        int q7 = (int) (q7(nbc.c) + this.U.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f));
        this.Z.setFadeZoneBottom(q7);
        int b = m4f.b(bm.M(36.0f) + (this.m1.getMeasuredHeight() - q7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Xd;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.cb, this.A0.getMeasuredWidth(), bm.M(36.0f) + ((this.A0.getMeasuredHeight() - this.db) - q7));
    }

    public final void u6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        gw1 gw1Var;
        int i2;
        gw1 gw1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && gw1Var2.q5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    pga pgaVar = (pga) arrayList3.get(i3);
                    if (pgaVar.m == null && pgaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((pga) arrayList3.get(0)).d)) {
                    oga b = oga.b(((pga) arrayList3.get(0)).d, gw1Var2.l6, gw1Var2.F5, gw1Var2.m4, null, false, ((pga) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = gw1Var2.W6();
                    qga.B(gw1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                pga pgaVar2 = (pga) arrayList3.get(i4);
                if (pgaVar2.m != null && pgaVar2.k == null) {
                    k5 accountInstance = gw1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = pgaVar2.m;
                    HashMap hashMap = pgaVar2.n;
                    int i5 = i4;
                    qga.R(i, gw1Var2.l6, 0L, gw1Var2.i7(), accountInstance, gw1Var2.D5, gw1Var2.F5, gw1Var2.m4, gw1Var2.W6(), hashMap, botInlineResult, null, gw1Var2, z);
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
                gw1Var3.E6(((pga) arrayList4.get(0)).d, ((pga) arrayList4.get(0)).i);
                qga.W(gw1Var3.getAccountInstance(), arrayList4, gw1Var3.l6, gw1Var3.F5, gw1Var3.m4, null, gw1Var3.D5, false, true, gw1Var3.H5, null, z, i, 0, ((pga) arrayList4.get(0)).t, null, gw1Var3.W6(), 0L, false, 0L, gw1Var3.i7(), gw1Var3.y5, null, false);
                D4();
                if (i != 0) {
                    int i6 = this.h4;
                    if (i6 == -1) {
                        this.h4 = 0;
                        i6 = 0;
                    }
                    this.h4 = arrayList.size() + i6;
                    nd(true);
                }
            }
        }
    }

    public final void u7(boolean z) {
        int i;
        int i2;
        if (this.g4 == 7) {
            ml5 a = ml5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            ll5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                rv7.f(a.a).k(rv7.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((ab7) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        py6 mediaDataController = getMediaDataController();
        long j = this.l6;
        long j2 = this.d7;
        int i6 = this.classGuid;
        boolean z2 = this.sb;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.a2(null, j, j2, i6, i, this.s4, false, this.D3, this.E3, true, this.F3);
        mc(false);
    }

    public final void u8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (bf2.j(chat) && !this.e.monoforum) {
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
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ga, getParentActivity());
                String M0 = hi6.M0(2131743400, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131743401, null);
                alertDialog$Builder.j(hi6.M0(2131743402, null), new om1(this, (byte) 23));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                showDialog(deVar);
            } else if (!this.V4.isEmpty()) {
                lj7.s1(this.currentAccount).Z3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                hd(0, true);
            }
        }
    }

    public final void u9(va7 va7Var, ab7 ab7Var, int i, int i2) {
        if (va7Var != null) {
            ArrayList arrayList = va7Var.d;
            if (!arrayList.isEmpty()) {
                qga.B(this.currentAccount).t((ab7) arrayList.get(0), this, i, i2);
                return;
            }
        }
        qga.B(this.currentAccount).t(ab7Var, this, i, i2);
    }

    public final void ua(boolean z) {
        fr5 fr5Var;
        int i;
        if (getParentActivity() != null && (fr5Var = this.parentLayout) != null && fr5Var.getLastFragment() == this && !this.V4.isEmpty()) {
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
                ab7 ab7Var = (ab7) this.X4.get(num);
                ab7 ab7Var2 = (ab7) this.G6[0].get(num.intValue());
                if (ab7Var == null) {
                    ab7Var = ab7Var2;
                } else if (ab7Var2 != null) {
                    ab7Var.z0 = ab7Var2.z0;
                    ab7Var.y0 = ab7Var2.y0;
                }
                if (ab7Var != null) {
                    gw1Var.X4.put(num, ab7Var);
                    gw1Var.id();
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
            gw1Var.p9 = new xt1(this, gw1Var);
            if (z) {
                presentFragmentAsPreview(gw1Var);
                o5();
                return;
            }
            presentFragment(gw1Var, false);
        }
    }

    public final void ub() {
        v37[] v37VarArr;
        kw1 kw1Var;
        jw1 jw1Var;
        jwa jwaVar;
        sw1[] sw1VarArr;
        ew1 ew1Var = this.Ga;
        if (ew1Var != null) {
            ew1Var.t();
        }
        sr1 sr1Var = this.y;
        if (sr1Var != null) {
            sr1Var.d();
        }
        sr1 sr1Var2 = this.x;
        if (sr1Var2 != null) {
            sr1Var2.d();
        }
        sr1 sr1Var3 = this.E;
        if (sr1Var3 != null) {
            sr1Var3.d();
        }
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            ws1Var.updateColors();
        }
        o51 o51Var = this.Y1;
        if (o51Var != null) {
            o51Var.O();
        }
        es1 es1Var = this.A0;
        if (es1Var != null) {
            int childCount = es1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof yd2) {
                    ((yd2) childAt).A0(0);
                } else if (childAt instanceof lm1) {
                    ((lm1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.i9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.i9.getContentView();
            int themedColor = getThemedColor(cyb.A8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        bn8 bn8Var = this.O2;
        if (bn8Var != null) {
            bn8Var.d();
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
        yr1 yr1Var = this.p1;
        if (yr1Var != null) {
            yr1Var.updateColors();
        }
        uu1 uu1Var = this.m1;
        if (uu1Var != null && (jwaVar = uu1Var.M) != null) {
            jwaVar.invalidate();
        }
        d12 d12Var = this.b1;
        if (d12Var != null) {
            rm0 rm0Var = d12Var.s;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            cyb.v0(null, cyb.X5, false);
            d12Var.invalidate();
        }
        bpb bpbVar = this.s1;
        if (bpbVar != null) {
            bpbVar.updateColors();
        }
        yr1 yr1Var2 = this.p1;
        if (yr1Var2 != null && yr1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        ac2 ac2Var = this.U;
        if (ac2Var != null) {
            ac2Var.updateColors();
        }
        c12 c12Var = this.y1;
        if (c12Var != null) {
            for (v37 v37Var : c12Var.e) {
                if (v37Var != null && (jw1Var = (kw1Var = (kw1) v37Var.b).b) != null) {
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

    public final void uc(View view, CharSequence charSequence, boolean z) {
        um5 um5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((um5Var = this.B2) != null && um5Var.W)) {
                this.B2.u(bm.V2(hi6.a0("SlowModeHint", null, 2131744945, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void ud() {
        boolean z;
        int i;
        int i2;
        sa7 sa7Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<ab7> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    ab7 ab7Var = (ab7) sparseArrayArr[i4].valueAt(i5);
                    if (ab7Var.B2()) {
                        va7 r7 = r7(ab7Var);
                        if (r7 != null) {
                            sa7Var = r7.d(ab7Var);
                        } else {
                            sa7Var = null;
                        }
                        if (sa7Var != null) {
                            if (!sa7Var.h) {
                            }
                        }
                    }
                    arrayList.add(ab7Var);
                }
            }
            nt1 nt1Var = this.Yb;
            if (nt1Var != null) {
                nt1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Yb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                nt1 nt1Var2 = this.Yb;
                if (isEmpty) {
                    i2 = 2131745512;
                } else {
                    i2 = 2131745511;
                }
                nt1Var2.setHint(hi6.M0(i2, null));
                bm.g3(new xz(this, (byte) 4), 120L);
            } else {
                z = !jd9.f(arrayList).isEmpty();
            }
            t7 i6 = this.actionBar.t(null).i(28);
            if (i6 != null) {
                if (z) {
                    i = 2131231906;
                } else {
                    i = 2131231908;
                }
                gb9 gb9Var = i6.y;
                if (gb9Var != null && i6.E != i) {
                    i6.E = i;
                    bm.O3(gb9Var, i);
                }
            }
        }
        if (this.Aa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                arrayList2.add((ab7) sparseArray.valueAt(i7));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                arrayList2.add((ab7) sparseArray2.valueAt(i8));
            }
            this.Aa.setSelectedMessages(arrayList2);
        }
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
    }

    public final void v5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.Hd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float U1 = bm.U1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(U1);
            this.p1.setScaleY(U1);
            this.p1.setAlpha(actionModeFactor);
            yr1 yr1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            yr1Var.setVisibility(i);
        }
    }

    public final void v6(View view) {
        w6(view, false);
    }

    public final void v7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.v7():void");
    }

    public final void v8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.cd) {
                this.cd = true;
                lj7 messagesController = getMessagesController();
                long j = this.l6;
                ym1 ym1Var = new ym1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    ym1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new df7(messagesController, j, ym1Var, (byte) 9));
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
            SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            Ad(false);
            px7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = px7.p(j2, c, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().J1(j2, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsController.getMessagesController().T.f(j2);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, c, true);
        } else if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 4) {
            TLRPC.ChatFull chatFull = this.s8;
            if (chatFull != null && chatFull.participants != null) {
                to6 to6Var = new to6();
                while (true) {
                    int size = this.s8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.s8;
                    if (i < size) {
                        to6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        wz5 wz5Var = new wz5(getParentActivity(), this.currentAccount, to6Var, this.s8.id, this, this.Ga);
                        wz5Var.b2 = new om1(this, (byte) 19);
                        wz5Var.show();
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
            tw2 tw2Var = new tw2(bundle);
            tw2Var.P = new om1(this, (byte) 20);
            presentFragment(tw2Var);
        }
    }

    public final void v9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            to6 to6Var = new to6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ab7(this.currentAccount, tL_message, false, false));
            to6Var.k(si3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(to6Var, new hk1(to6Var, pVar, (byte) 15), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void va(long j) {
        int i;
        boolean z;
        j2a j2aVar;
        if (j != d7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            hb();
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
                k2a F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        j2aVar = (j2a) arrayList.get(i2);
                        if (j2aVar.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        j2aVar = null;
                        break;
                    }
                }
                if (j2aVar != null && !j2aVar.i) {
                    F1.f(c, null);
                }
            }
            M6();
            xd(true);
            yr1 yr1Var = this.p1;
            if (yr1Var != null) {
                yr1Var.n(true);
                this.p1.b();
            }
            sac sacVar = this.n0;
            if (sacVar != null) {
                sacVar.setCurrentTopic(j);
                sac sacVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                sacVar2.setMenuAvailable(z);
            }
            Ad(true);
            Oc(true);
            B7(true);
            A7(true);
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.M0(false);
                this.a0.w2(true);
            }
            G4(true, true);
            xv1 xv1Var = this.vd;
            if (xv1Var != null && this.actionBar.o0) {
                xv1Var.k(null);
            }
        }
    }

    public final void vb(TLRPC.Document document) {
        String V;
        if (document == null || (V = ab7.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        oga b = oga.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = W6();
        qga.B(this.currentAccount).q0(b);
        D4();
    }

    public final void vc(pd7 pd7Var) {
        if (this.H5 == null) {
            return;
        }
        new od7(getParentActivity(), this.currentAccount, this.l6, pd7Var, this, getResourceProvider(), 0, new pm1(this, (byte) 8)).show();
    }

    public final void vd() {
        c12 c12Var;
        r6 r6Var;
        ws1 ws1Var = this.a0;
        if (ws1Var != null) {
            if (this.g4 != 1 && !this.v4 && !c8()) {
                c12Var = null;
            } else {
                c12Var = this.y1;
            }
            ws1Var.setSideButtonsForAttach(c12Var);
            boolean c8 = c8();
            if (this.Vb != c8) {
                this.Vb = c8;
                t7 t7Var = this.j0;
                if ((t7Var != null && t7Var.getVisibility() == 0) || ((r6Var = this.g0) != null && r6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.C()) {
                        if (this.a0.K0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !c8()) {
                            r6 r6Var2 = this.g0;
                            if (r6Var2 != null) {
                                r6Var2.e(0);
                            }
                            t7 t7Var2 = this.j0;
                            if (t7Var2 != null) {
                                t7Var2.setVisibility(8);
                            }
                            jt2 jt2Var = this.f0;
                            if (jt2Var != null) {
                                jt2Var.b(true);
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
                            jt2 jt2Var2 = this.f0;
                            if (jt2Var2 != null) {
                                jt2Var2.b(false);
                            }
                        }
                        yr1 yr1Var = this.p1;
                        if (yr1Var != null) {
                            yr1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    public final um5 w4(float f, int i, int i2, boolean z) {
        long j;
        um5 um5Var = new um5(getParentActivity(), i);
        um5Var.q(true);
        um5Var.h = bm.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        um5Var.d = j;
        um5Var.U = true;
        um5Var.e = true;
        um5Var.j(z);
        um5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        um5Var.v0 = bm.M(4.0f);
        um5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        um5Var.l(this.L);
        FrameLayout.LayoutParams e = h3f.e(-1, 150, 55);
        uu1 uu1Var = this.m1;
        if (i2 >= 0) {
            uu1Var.addView(um5Var, i2, e);
            return um5Var;
        }
        uu1Var.addView(um5Var, e);
        return um5Var;
    }

    public final void w5() {
        boolean z;
        rs1 rs1Var;
        if (this.Fa != null) {
            return;
        }
        int i = 0;
        if (this.Gd.e >= 1.0f && ((rs1Var = this.F1) == null || rs1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        jwa jwaVar = this.m1.M;
        if (!z) {
            i = 4;
        }
        jwaVar.setVisibility(i);
    }

    public final void w6(View view, boolean z) {
        boolean z2;
        Lb(view);
        if (view != this.y1) {
            z2 = true;
        } else {
            z2 = false;
        }
        x6(z, z2, 0.2f);
    }

    public final boolean w7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    ab7 ab7Var = (ab7) sparseArrayArr[i].valueAt(i2);
                    if (ab7Var != null && (message = ab7Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void w8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        gw1 gw1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.ud = false;
            fn1 fn1Var = this.Oc;
            if (fn1Var != null) {
                bm.r(fn1Var);
                this.Oc.run();
                this.Oc = null;
            }
            qw1 qw1Var = this.Rc;
            if (qw1Var != null && num.intValue() == 0) {
                qw1Var.b(0, 0L);
            }
            rbc rbcVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = lj7.s1(rbcVar.e).j4.l(-rbcVar.f);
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
                this.Xb = SystemClock.uptimeMillis();
                this.H7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    kb(c());
                } else if (c() == 0) {
                    kb(num.intValue());
                } else {
                    this.F7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                hb();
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
                    arrayList.add(new ab7(getCurrentAccount(), message, false, false));
                    gw1Var = this;
                    gw1Var.Nb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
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
                        pu1Var2.s(pu1Var2.J);
                    } else {
                        pu1 pu1Var3 = gw1Var.D0;
                        if (pu1Var3.J < 0 && pu1Var3.I()) {
                            gw1Var.D0.i(0);
                        }
                    }
                    gw1Var.D0.O();
                }
                gw1Var.M6();
                gw1Var.xd(true);
                gw1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    gw1Var.Dd();
                } else {
                    gw1Var.p1.b();
                }
                gw1Var.g2.setCurrentTopic(gw1Var.c());
                gw1Var.Ad(true);
                gw1Var.Oc(true);
                gw1Var.getMessagesController().Y4(-gw1Var.a(), gw1Var.c());
                gw1Var.Wa();
                gw1Var.B7(true);
                gw1Var.A7(true);
                gw1Var.G4(true, true);
                if (gw1Var.a0 != null) {
                    if (!rlc.w(gw1Var.f)) {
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
                gw1Var.kd(false);
                gw1Var.jd(false);
                gw1Var.Bd();
                xv1 xv1Var = gw1Var.vd;
                if (xv1Var != null && gw1Var.actionBar.o0) {
                    xv1Var.k(null);
                }
                if (rlc.w(gw1Var.f)) {
                    gw1Var.getMediaDataController().L0(yl7.a(gw1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void w9() {
        lj7 messagesController = getMessagesController();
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

    public final void wa(int i, boolean z) {
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && fr5Var.getLastFragment() == this) {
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
                os4.a(gw1Var, yl7.a(a(), c()));
            }
            gw1Var.p9 = new zr1(this);
            presentFragment(gw1Var, false);
        }
    }

    public final void wb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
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
        ab7 ab7Var = this.F5;
        ab7 ab7Var2 = this.m4;
        qga.R(i, j3, j, i7(), accountInstance, this.D5, ab7Var, ab7Var2, W6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        A7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void wc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Yb == null) {
            nt1 nt1Var = new nt1(this, this, getParentActivity(), this.currentAccount, this.Ga);
            this.Yb = nt1Var;
            nt1Var.setPadding(bm.M(4.0f), bm.M(24.0f), bm.M(4.0f), bm.M(0.0f));
            this.Yb.setDelegate(new ot1(this));
            this.Yb.setTop(true);
            int i2 = 0;
            this.Yb.setClipChildren(false);
            this.Yb.setClipToPadding(false);
            this.Yb.setVisibility(0);
            nt1 nt1Var2 = this.Yb;
            if (nt1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745512;
            } else {
                i = 2131745511;
            }
            nt1Var2.setHint(hi6.M0(i, null));
            this.m1.addView(this.Yb, h3f.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Yb.m(null, null, true);
            this.Yb.setTranslationY(-bm.M(12.0f));
            this.Yb.setScaleY(0.4f);
            this.Yb.setScaleX(0.4f);
            this.Yb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(f73.h).start();
            ud();
            nt1 nt1Var3 = this.Yb;
            float f = this.V9;
            ht1 ht1Var = this.D1;
            if (ht1Var != null) {
                i2 = ht1Var.getCurrentHeight();
            }
            nt1Var3.setTranslationY(f + i2);
        }
    }

    public final void wd(boolean z, boolean z2) {
        boolean z3;
        ab7 ab7Var;
        kzc kzcVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof lm1) {
                        lm1 lm1Var = (lm1) childAt;
                        ab7 messageObject = lm1Var.getMessageObject();
                        if (this.e8 != Integer.MAX_VALUE && messageObject != null && messageObject.f1() == this.e8 && (lm1Var instanceof li2)) {
                            li2 li2Var = (li2) lm1Var;
                            if (li2Var.l0()) {
                                mzc mzcVar = li2Var.E0;
                                if (!mzcVar.h0 && (mzcVar.e0 == 0 || (kzcVar = mzcVar.d0) == null || kzcVar.c())) {
                                    mzcVar.n();
                                    kzc kzcVar2 = mzcVar.d0;
                                    kzcVar2.v = 600L;
                                    kzcVar2.b = -1L;
                                    kzcVar2.c = -1L;
                                    mzcVar.e0 = SystemClock.elapsedRealtime();
                                    mzcVar.f0 = false;
                                    mzcVar.a.invalidate();
                                }
                            }
                        }
                    }
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        ab7 messageObject2 = yd2Var.getMessageObject();
                        if (this.K8 != null && ((messageObject2.i4() || ab7.N4(messageObject2.k)) && !messageObject2.V4() && MediaController.y().H(messageObject2))) {
                            ImageReceiver photoImage = yd2Var.getPhotoImage();
                            this.K8.setTranslationX(yd2Var.getX() + photoImage.L0);
                            this.K8.setTranslationY((this.A0.getY() + ((yd2Var.getY() + yd2Var.getPaddingTop()) + photoImage.M0)) - this.K8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K8.getLayoutParams();
                            boolean i4 = messageObject2.i4();
                            zs1 zs1Var = this.K8;
                            if (i4) {
                                zs1Var.setTag(2131296593, null);
                                if (layoutParams.width != bm.e3(b8(), Q7()) || layoutParams.height != bm.e3(b8(), Q7())) {
                                    int e3 = bm.e3(b8(), Q7());
                                    layoutParams.height = e3;
                                    layoutParams.width = e3;
                                    this.M8.setResizeMode(0);
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                float e32 = (bm.e3(b8(), Q7()) + (bm.x << 1)) / bm.e3(b8(), Q7());
                                float e33 = yd2Var.getPhotoImage().N0 / bm.e3(b8(), Q7());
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
            if (z && this.K8 != null && (ab7Var = MediaController.y().v0) != null && ab7Var.T == 0) {
                if (!z3) {
                    if (this.B3 && ab7.N4(ab7Var.k)) {
                        MediaController.y().l(true, true, false, false);
                        return;
                    }
                    this.K8.setTranslationY((-bm.e3(b8(), Q7())) - 100);
                    this.fragmentView.invalidate();
                    if (ab7Var.i4() || ab7.N4(ab7Var.k)) {
                        if (!this.B3 && MediaController.y().I0 == null) {
                            if (z2) {
                                k(ab7Var.f1(), 0, false, 0, true, 0);
                                return;
                            }
                            return;
                        }
                        MediaController.y().i0(false);
                        return;
                    }
                    return;
                }
                MediaController.y().i0(true);
                if (!ab7Var.i4() && !this.O8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    public final void x4(ab7 ab7Var, Integer num) {
        ab7 ab7Var2 = ab7Var.C;
        if (ab7Var2 != null) {
            int f1 = ab7Var2.f1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(f1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(f1, arrayList);
            }
            int f12 = ab7Var.f1();
            if (!arrayList.contains(Integer.valueOf(f12))) {
                arrayList.add(Integer.valueOf(f12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void x5() {
        float f;
        yy1 yy1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + bm.M(15.0f) + q7(nbc.c) + this.w.d();
        ws1 ws1Var = this.a0;
        if (ws1Var != null && (yy1Var = ws1Var.n0) != null) {
            yy1Var.setTranslationY(-inputBubbleHeight);
        }
        os1 os1Var = this.X1;
        if (os1Var != null) {
            if (os1Var.g()) {
                f = bm.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            os1Var.setTranslationY(f);
        }
    }

    public final void x6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        c12 c12Var;
        yd2 yd2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.b9;
        if (view instanceof yd2) {
            yd2 yd2Var2 = (yd2) view;
            yd2Var2.setInvalidatesParent(z3);
            if (z3) {
                fb(yd2Var2);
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
            ValueAnimator valueAnimator = this.id;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                j3a.d(new ym1(this, (byte) 1));
            }
        } else {
            float f3 = this.Z8;
            this.d9 = f3 / max;
            this.a9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new yn1(this, max, (byte) 0));
        if ((!z3 || z2) && (c12Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(c12Var, property, f2));
        }
        this.h9.playTogether(arrayList);
        this.h9.setInterpolator(f73.h);
        this.h9.setDuration(320L);
        View view2 = this.b9;
        if (view2 instanceof yd2) {
            yd2Var = (yd2) view2;
        } else {
            yd2Var = null;
        }
        this.h9.addListener(new nx(this, z3, yd2Var, (byte) 1));
        if (this.b9 != null && this.c9 <= 0.0f) {
            Lb(null);
        }
        this.h9.start();
    }

    public final boolean x7() {
        vu1 vu1Var = this.w9;
        if (vu1Var != null && vu1Var.w()) {
            return true;
        }
        return false;
    }

    public final void x8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.Xb = SystemClock.uptimeMillis();
            this.H7 = bool.booleanValue();
            if (l.longValue() == 0) {
                kb(c());
            } else if (c() == 0) {
                kb(l.longValue());
            } else {
                this.F7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            hb();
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
                getMessagesController().j4.k(this.l6, si3.n(f.from_id));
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
            xd(true);
            this.p1.n(true);
            this.p1.b();
            this.g2.setCurrentTopic(l.longValue());
            Ad(true);
            Oc(true);
            getMessagesController().Y4(-a(), c());
            C7(true);
            A7(true);
            ws1 ws1Var = this.a0;
            if (ws1Var != null) {
                ws1Var.M0(false);
                this.a0.w2(true);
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
            kd(false);
            jd(false);
            Bd();
            xv1 xv1Var = this.vd;
            if (xv1Var != null && this.actionBar.o0) {
                xv1Var.k(null);
            }
        }
    }

    public final void x9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        ab7 ab7Var;
        ab7 ab7Var2;
        if (this.mc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                eb7 eb7Var = this.x5;
                if (eb7Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    ab7 ab7Var3 = this.F5;
                    if (ab7Var3 == this.m4) {
                        ab7Var2 = null;
                    } else {
                        ab7Var2 = ab7Var3;
                    }
                    eb7Var.e(i2, null, fieldText, ab7Var2, this.D5, this.H5);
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
            eb7 eb7Var2 = this.x5;
            if (eb7Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                ab7 ab7Var4 = this.F5;
                if (ab7Var4 == this.m4) {
                    ab7Var = null;
                } else {
                    ab7Var = ab7Var4;
                }
                eb7Var2.e(i3, null, fieldText2, ab7Var, this.D5, this.H5);
            }
            fc(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        C6();
    }

    public final void xa(TLRPC.Chat chat) {
        boolean z;
        um5 um5Var = this.K1;
        if (um5Var != null && um5Var.W) {
            um5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        um5 um5Var2 = this.L1;
        if (um5Var2 != null && um5Var2.W) {
            um5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.g3(new hk1(this, chat, (byte) 14), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Hd.a(true, true);
            t7 t7Var = this.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jt2 jt2Var = this.f0;
            if (jt2Var != null) {
                jt2Var.b(false);
            }
            t7 t7Var2 = this.k0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.ma) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.na) {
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
            od(0, 0, -1);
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
        t7 t7Var6 = this.k0;
        if (t7Var6 != null) {
            this.kd = true;
            this.k5 = false;
            t7Var6.G(false);
            this.kd = false;
        }
        sb(chat, null);
        hd(0, true);
    }

    public final void xb(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.H5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Cb(i, arrayList, z);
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
        Cb(i, arrayList2, z);
    }

    public final void xc(ab7 ab7Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(ab7.B0(ab7Var.k))) {
            TLRPC.Message message = ab7Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = ab7Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = ab7Var.v;
                    if (ab7Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = ab7Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && goa.I <= 2 && !this.H9 && this.I9 <= this.a0.getTop() - bm.M(60.0f)) {
                    this.H9 = true;
                    SharedPreferences.Editor edit = lj7.e1().edit();
                    int i = goa.I + 1;
                    goa.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.G9 == null) {
                        zt1 zt1Var = new zt1(this, this.Ga, getParentActivity());
                        this.G9 = zt1Var;
                        this.m1.addView(zt1Var, h3f.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.G9.c();
                }
            }
        }
    }

    public final void xd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.xd(boolean):void");
    }

    public final void y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.y4():void");
    }

    public final void y5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.rb && this.Fa == null) {
                d = bm.n;
            } else {
                d = this.w.d() + q7(nbc.c) + bm.M(16.0f) + this.db + this.Ad;
            }
            int i = (int) this.R9;
            rbc rbcVar = this.g2;
            if (rbcVar != null) {
                rbcVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            akd akdVar = this.z0;
            if (!this.A0.W1 && this.Gb == 0) {
                z = true;
            } else {
                z = false;
            }
            es1 es1Var = (es1) akdVar.a;
            int i2 = (int) d;
            int paddingTop = es1Var.getPaddingTop();
            int paddingBottom = es1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = es1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = es1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        bm.K(es1Var, new be(akdVar, i3, (byte) 27));
                    }
                }
                es1Var.setPadding(es1Var.getPaddingLeft(), i, es1Var.getPaddingRight(), i2);
            }
            z02 z02Var = this.c4;
            if (z02Var != null) {
                RectF rectF = z02Var.b;
                rectF.set(q7(nbc.b), i - this.I, 0.0f, d - this.db);
                z02Var.c.set(rectF.left, rectF.top, z02Var.getMeasuredWidth() - rectF.right, z02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void y6(Runnable runnable) {
        rv7.f(this.currentAccount).d(runnable);
    }

    public final void y7() {
        xw3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.C()) {
                this.Jd.s(5, false, true);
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
        vu1 vu1Var = this.w9;
        if (vu1Var != null) {
            vu1Var.e(true);
            SparseArray sparseArray = this.w9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        zt1 zt1Var = this.G9;
        if (zt1Var != null) {
            bm.r(zt1Var.I);
            zt1Var.a();
        }
        ws1 ws1Var2 = this.a0;
        if (ws1Var2 != null) {
            ws1Var2.b0 = false;
        }
        this.H9 = false;
        if (this.Yb != null) {
            G7();
        }
    }

    public final void y8(int i) {
        this.actionBar.setSubtitle(hi6.G(i, "messages", new Object[0]));
    }

    public final void y9(CharSequence charSequence, lj7 lj7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        mic[] micVarArr;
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
            if ((charSequence instanceof Spannable) && (micVarArr = (mic[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), mic.class)) != null && micVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (mic micVar : micVarArr) {
                    arrayList.add(micVar.getURL());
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
            bg4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                bm.f3(new oo1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            bm.f3(new oo1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && lj7Var.B2 == 2) {
            bm.f3(new pn1(this, lj7Var, charSequence, z));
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
            int i2 = this.mc + 1;
            this.mc = i2;
            yo1 yo1Var = new yo1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.nc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.nc = hashMap;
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
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new tc((byte) 0), new xg2(this, pVar, (byte) 5));
            getConnectionsManager().bindRequestToGuid(this.X5, this.classGuid);
        }
    }

    public final void ya(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        t7 t7Var;
        int i2;
        um5 um5Var = this.K1;
        if (um5Var != null && um5Var.W) {
            um5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        um5 um5Var2 = this.L1;
        if (um5Var2 != null && um5Var2.W) {
            um5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.g3(new qm1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Hd.a(true, true);
            t7 t7Var2 = this.j0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jt2 jt2Var = this.f0;
            if (jt2Var != null) {
                jt2Var.b(false);
            }
            if ((this.s4 == 0 || (i2 = this.g4) == 3 || i2 == 8) && (t7Var = this.k0) != null) {
                t7Var.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.ma) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.na) {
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
            od(0, 0, -1);
            Oc(false);
        }
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !rlc.B(this.f)) {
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
        py6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.I3 = str2;
        mediaDataController.a2(str2, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, !TextUtils.isEmpty(str), this.F3);
        hd(0, true);
    }

    public final void yb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (q5()) {
            if (!TextUtils.isEmpty(str)) {
                oga b = oga.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = W6();
                b.Q = j;
                b.L = z2;
                b.S = 0L;
                b.T = i7();
                b.V = this.y5;
                qga.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                oga g = oga.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
                g.K = W6();
                g.Q = j2;
                g.L = z2;
                g.S = 0L;
                g.T = i7();
                g.V = this.y5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            D4();
        }
    }

    public final void yc(boolean z, boolean z2) {
        ws1 ws1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (ws1Var = this.a0) != null && ws1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                um5 um5Var = this.H2;
                if (um5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        um5Var = w4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = um5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    um5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749011;
                    } else {
                        i = 2131749013;
                    }
                    um5Var.u(hi6.M0(i, null));
                } else {
                    um5Var.u(hi6.M0(2131749012, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void yd() {
        zd(false);
    }

    @Override
    public final boolean z() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void z4(ab7 ab7Var, ab7 ab7Var2) {
        long E1 = ab7Var.E1();
        if (E1 != 0) {
            to6 to6Var = this.O6;
            ArrayList arrayList = (ArrayList) to6Var.f(E1);
            if (arrayList == null) {
                arrayList = io4.s(to6Var, E1);
            }
            arrayList.add(ab7Var);
            if (ab7Var2 != null) {
                arrayList.remove(ab7Var2);
            }
        }
    }

    public final void z5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + bm.M(9.0f)) * (-0.5f));
        }
    }

    public final void z6(Canvas canvas) {
        float f;
        t7 m7 = m7();
        if (m7 == null) {
            return;
        }
        View view = (View) m7.getParent();
        float x = this.actionBar.getX();
        sac sacVar = this.n0;
        if (sacVar != null) {
            f = sacVar.getProgress() * this.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (m7.getX() + (view.getX() + (x - f))) - this.n0.getX();
        float y = (m7.getY() + (view.getY() + this.actionBar.getY())) - this.n0.getY();
        Paint paint = this.Wb;
        if (paint == null) {
            paint = new Paint(1);
            this.Wb = paint;
        }
        paint.setColor(cyb.p1(this.n0.getProgress(), getThemedColor(cyb.X5)));
        canvas.drawCircle((m7.getWidth() / 2.0f) + x2, (m7.getHeight() / 2.0f) + y, bm.M(23.0f), this.Wb);
        canvas.save();
        canvas.translate(x2, y);
        m7.draw(canvas);
        canvas.restore();
    }

    public final void z7() {
        if (getUserConfig().p()) {
            m41.b0(this).c(hi6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            Xa(this.v5);
            Za(this.v5);
            return;
        }
        showDialog(new rt8((e) this, 3, true));
    }

    public final void z8(int i) {
        if (i != 0) {
            bm.f3(new dn1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(hi6.M0(2131747838, null));
        }
    }

    public final void z9(int i, ab7 ab7Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new fo1(this, (byte) 2));
            return;
        }
        oga g = oga.g(getUserConfig().f(), this.l6, ab7Var, this.m4, null, null, true, 0, 0);
        g.K = W6();
        qga.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            aa(false);
        }
        A7(false);
    }

    public final void za(TLRPC.User user) {
        boolean z;
        um5 um5Var = this.K1;
        if (um5Var != null && um5Var.W) {
            um5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        um5 um5Var2 = this.L1;
        if (um5Var2 != null && um5Var2.W) {
            um5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.g3(new vo1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Hd.a(true, true);
            t7 t7Var = this.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            jt2 jt2Var = this.f0;
            if (jt2Var != null) {
                jt2Var.b(false);
            }
            t7 t7Var2 = this.k0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.ma) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.na) {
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
            od(0, 0, -1);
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
        t7 t7Var6 = this.k0;
        if (t7Var6 != null) {
            this.kd = true;
            this.k5 = false;
            t7Var6.G(false);
            this.kd = false;
        }
        sb(null, user);
        hd(0, true);
    }

    public final void zb(int i, ArrayList arrayList, boolean z, boolean z2) {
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
                tu6 tu6Var = (tu6) obj;
                ?? obj2 = new Object();
                if (!tu6Var.b && (str2 = tu6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = tu6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = tu6Var.c;
                obj2.f = tu6Var.g;
                obj2.p = tu6Var.d();
                obj2.o = tu6Var.b;
                obj2.q = tu6Var.i();
                obj2.z = tu6Var.m;
                obj2.A = tu6Var.P;
                CharSequence charSequence = tu6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = tu6Var.n;
                obj2.j = tu6Var.r;
                obj2.h = tu6Var.x;
                obj2.k = tu6Var.s;
                obj2.r = tu6Var.L;
                obj2.x = tu6Var.c();
                arrayList2.add(obj2);
                tu6Var.e();
            }
            E6(((pga) arrayList2.get(0)).d, ((pga) arrayList2.get(0)).i);
            qga.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((pga) arrayList2.get(0)).t, null, W6(), 0L, false, 0L, i7(), this.y5, null, false);
            D4();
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
            nd(true);
        }
    }

    public final boolean zc(ab7 ab7Var) {
        if (this.g4 == 0 && ab7Var != null && ab7Var.d5()) {
            return true;
        }
        return false;
    }

    public final void zd(boolean z) {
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
                if (!bf2.e0(this.currentAccount, this.e) && !bf2.f0(this.currentAccount, this.f)) {
                    if (!rlc.B(this.f) && ((!g8() || this.x4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231950).mutate();
                    int i2 = cyb.B6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(si3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !rlc.D(user)) {
                            drawable = this.p1.c(si3.c(this.f));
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
                        this.t1.d(hi6.M0(2131743407, null));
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
                            r7Var2.d(hi6.M0(2131748025, null));
                            this.t1.b(2131232422);
                        } else {
                            r7Var2.d(hi6.M0(2131748025, null));
                            this.t1.b(2131232376);
                        }
                    }
                }
                se2 se2Var = this.x1;
                if (se2Var != null) {
                    se2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    @Override
    public final void T() {
    }

    public void ha(boolean z) {
    }
}
