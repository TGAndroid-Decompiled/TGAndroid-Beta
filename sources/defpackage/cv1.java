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
public class cv1 extends e implements ap7, xj3, ud6, p32, nz1, am4, yr5, b94 {
    public static int Bd = 22;
    public static float Cd = 1.4f;
    public static int Dd = 10;
    public static Pattern Ed;
    public static Pattern Fd;
    public static Pattern Gd;
    public static final int[] Hd = {ep7.x, ep7.y, ep7.z, ep7.A, ep7.Z, ep7.C0, ep7.t0, ep7.W0, ep7.e1, ep7.T1, ep7.F, ep7.s, ep7.U, ep7.E0, ep7.F0, ep7.C4, ep7.i3, ep7.s4, ep7.K};
    public static boolean Id = false;
    public static final Rect Jd = new Rect();
    public yq1 A0;
    public int A1;
    public jh5 A2;
    public boolean A3;
    public int A4;
    public t57 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public float A9;
    public av1 Aa;
    public db4 Ab;
    public boolean Ac;
    public final Rect Ad;
    public ar1 B0;
    public int B1;
    public jh5 B2;
    public boolean B3;
    public int B4;
    public t57 B5;
    public int B6;
    public int B7;
    public String B8;
    public float B9;
    public cv1 Ba;
    public hba Bb;
    public Pattern Bc;
    public br1 C0;
    public w21 C1;
    public jh5 C2;
    public boolean C3;
    public int C4;
    public y57 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public VelocityTracker C9;
    public av1 Ca;
    public boolean Cb;
    public y57 Cc;
    public lt1 D0;
    public bs1 D1;
    public jh5 D2;
    public TLRPC.User D3;
    public vl1 D4;
    public ru1 D5;
    public int D6;
    public boolean D7;
    public y57 D8;
    public boolean D9;
    public sz1 Da;
    public int Db;
    public yl1 Dc;
    public mq1 E;
    public ur1 E0;
    public mr1 E1;
    public ec2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public y57 E8;
    public boolean E9;
    public final oc2 Ea;
    public int Eb;
    public ArrayList Ec;
    public final za9 F;
    public boolean F0;
    public kr1 F1;
    public int F2;
    public e79 F3;
    public final ArrayList F4;
    public y57 F5;
    public final ArrayList F6;
    public int F7;
    public int F8;
    public us1 F9;
    public TLRPC.TL_channels_sendAsPeers Fa;
    public boolean Fb;
    public final th2 Fc;
    public final za9 G;
    public s76 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public boolean G8;
    public boolean G9;
    public TL_account.resolvedBusinessChatLinks Ga;
    public boolean Gb;
    public final lv1 Gc;
    public final dr3 H;
    public TextView H0;
    public boolean H1;
    public jh5 H2;
    public boolean H3;
    public boolean H4;
    public y57 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public float H9;
    public boolean Ha;
    public ej6 Hb;
    public boolean Hc;
    public final int I;
    public fx0 I0;
    public uf5 I1;
    public jh5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public jm1 I7;
    public String I8;
    public ir1 I9;
    public boolean Ia;
    public ej6 Ib;
    public boolean Ic;
    public final o05 J;
    public RadialProgressView J0;
    public hd J1;
    public jh5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public sr1 J8;
    public ec2 J9;
    public float Ja;
    public boolean Jb;
    public boolean Jc;
    public final o05 K;
    public int K0;
    public jh5 K1;
    public qpc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public ec2 K8;
    public pk4 K9;
    public final cs0 Ka;
    public boolean Kb;
    public long Kc;
    public ll0 L;
    public int L0;
    public jh5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final ej6 L6;
    public boolean L7;
    public ix L8;
    public boolean L9;
    public final fs1 La;
    public Paint Lb;
    public boolean Lc;
    public ll0 M;
    public int M0;
    public jh5 M1;
    public os1 M2;
    public int M3;
    public y57 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public TextureView M8;
    public boolean M9;
    public int Ma;
    public long Mb;
    public boolean Mc;
    public final p05 N;
    public int N0;
    public jh5 N1;
    public b81 N2;
    public UndoView N3;
    public int N4;
    public boolean N5;
    public final SparseArray N6;
    public int N7;
    public boolean N8;
    public ValueAnimator N9;
    public int Na;
    public is1 Nb;
    public boolean Nc;
    public ll0 O;
    public int O0;
    public jh5 O1;
    public jg8 O2;
    public ns1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final ej6 O6;
    public int O7;
    private Path O8;
    public ValueAnimator O9;
    public jm1 Oa;
    public boolean Ob;
    public boolean Oc;
    public hd P;
    public Drawable P0;
    public jh5 P1;
    public boolean P2;
    public w21 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final ej6 P6;
    public int P7;
    public final jm1 P8;
    public boolean P9;
    public boolean Pa;
    public boolean Pb;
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
    public final k05 Q8;
    public float Q9;
    public boolean Qa;
    public boolean Qb;
    public TextView Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final bv1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public ll0 R8;
    public float R9;
    public long Ra;
    public ArrayList Rb;
    public boolean Rc;
    public b81 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final qoa[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public boolean S7;
    public Bitmap S8;
    public int S9;
    public int Sa;
    public ValueAnimator Sb;
    public boolean Sc;
    public sr1 T;
    public int T0;
    public yg1 T1;
    public final qu1[] T2;
    public l34 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public int T7;
    public BitmapShader T8;
    public int T9;
    public int Ta;
    public boolean Tb;
    public s10 Tc;
    public ga2 U;
    public final Set U0;
    public boolean U1;
    public NumberTextView U2;
    public boolean U3;
    public byte U4;
    public TLRPC.PhotoSize U5;
    public final boolean[] U6;
    public boolean U7;
    public Paint U8;
    public float U9;
    public yr1 Ua;
    public Boolean Ub;
    public int Uc;
    public View V;
    public final Set V0;
    public my V1;
    public int V2;
    public y57 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public int V7;
    public Matrix V8;
    public float V9;
    public as1 Va;
    public boolean Vb;
    public TLRPC.DraftMessage Vc;
    public FrameLayout W;
    public AnimatorSet W0;
    public ImageView W1;
    public final AnimatorSet[] W2;
    public boolean W3;
    public int W4;
    public TLObject W5;
    public final boolean[] W6;
    public boolean W7;
    public Paint W8;
    public float W9;
    public boolean Wa;
    public final int[] Wb;
    public boolean Wc;
    public FrameLayout X;
    public boolean X0;
    public hr1 X1;
    public boolean X2;
    public y57 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public final Paint X8;
    public float X9;
    public float Xa;
    public ec2 Xb;
    public ValueAnimator Xc;
    public final wxc Y;
    public jh5 Y0;
    public g41 Y1;
    public ImageView Y2;
    public y57 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public float Y8;
    public float Y9;
    public int Ya;
    public ec2 Yb;
    public aq1 Yc;
    public mz1 Z;
    public jh5 Z0;
    public k7 Z1;
    public RadialProgressView Z2;
    public yc Z3;
    public int Z4;
    public ArrayList Z5;
    public boolean Z6;
    public int Z7;
    public boolean Z8;
    public TLRPC.Document Z9;
    public int Za;
    public int Zb;
    public boolean Zc;
    public int a;
    public pr1 a0;
    public jh5 a1;
    public TextView a2;
    public ImageView a3;
    public fu a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public boolean a8;
    public View a9;
    public boolean aa;
    public vy6 ab;
    public boolean ac;
    public int ad;
    public boolean b;
    public qr1 b0;
    public zz1 b1;
    public boolean b2;
    public AnimatorSet b3;
    public ge7 b4;
    public int b5;
    public ut4 b6;
    public int b7;
    public y57 b8;
    public float b9;
    public boolean ba;
    public ValueAnimator bb;
    public int bc;
    public int bd;
    public boolean c;
    public yc c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public vz1 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public y57 c8;
    public float c9;
    public long ca;
    public float cb;
    public HashMap cc;
    public int cd;
    public boolean d;
    public int d0;
    public tr1 d1;
    public TextView d2;
    public xr1 d3;
    public int d4;
    public int d5;
    public in1 d6;
    public long d7;
    public int d8;
    public Integer d9;
    public int da;
    public ms1 db;
    public jm1 dc;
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
    public boolean e8;
    public int e9;
    public int ea;
    public final vs1 eb;
    public byte ec;
    public int ed;
    public TLRPC.User f;
    public hr2 f0;
    public FrameLayout f1;
    public TextView f2;
    public TextView f3;
    public String f4;
    public boolean f5;
    public boolean f6;
    public long f7;
    public boolean f8;
    public boolean f9;
    public int fa;
    public final bt1 fb;
    public hd fc;
    public boolean fd;
    public q6 g0;
    public LinearLayout g1;
    public c4c g2;
    public sr1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public long g8;
    public AnimatorSet g9;
    public int ga;
    public ArrayList gb;
    public int gc;
    public long gd;
    public TLRPC.EncryptedChat h;
    public p7 h0;
    public fa2 h1;
    public y31 h2;
    public ImageView h3;
    public int h4;
    public AnimatorSet h5;
    public long h6;
    public final Paint h7;
    public String h8;
    public m8 h9;
    public boolean ha;
    public final np1 hb;
    public int hc;
    public TLRPC.TL_messages_discussionMessage hd;
    public p7 i0;
    public yp1 i1;
    public s76 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public Integer i8;
    public boolean i9;
    public boolean ia;
    public final sp1 ib;
    public boolean ic;
    public TLRPC.messages_Messages id;
    public r7 j0;
    public l39 j1;
    public ImageView j2;
    public hn j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public byte[] j8;
    public int j9;
    public boolean ja;
    public final lq1 jb;
    public boolean jc;
    public boolean jd;
    public r7 k0;
    public t41 k1;
    public no0 k2;
    public hn k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final x47 k7;
    public int k8;
    public int k9;
    public r12 ka;
    public final nu1 kb;
    public boolean kc;
    public tu1 kd;
    public r7 l0;
    public plc l1;
    public TextView l2;
    public hn l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final y47 l7;
    public int l8;
    public a8[] l9;
    public float la;
    public final jm1 lb;
    public int lc;
    public mu1 ld;
    public r7 m0;
    public qt1 m1;
    public jr1 m2;
    public gr1 m3;
    public y57 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public my m8;
    public a8 m9;
    public float ma;
    public final jm1 mb;
    public int mc;
    public zxa md;
    public boolean n;
    public e3c n0;
    public n82 n1;
    public FrameLayout n2;
    public fr1 n3;
    public y57 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public String n8;
    public final nr1 n9;
    public id2 na;
    public boolean nb;
    public int nc;
    public boolean nd;
    public p7 o0;
    public final ArrayList o1;
    public jr1 o2;
    public fl1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public dd2 o8;
    public mt1 o9;
    public Animator oa;
    public boolean ob;
    public CharacterStyle oc;
    public boolean od;
    public r7 p0;
    public sq1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public boolean p8;
    public vr1 p9;
    public boolean pa;
    public long pb;
    public String pc;
    public float pd;
    public q6 q0;
    public hn q1;
    public TextView q2;
    public r q3;
    public y57 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public int q9;
    public boolean qa;
    public uz qb;
    public m01 qc;
    public float qd;
    public long r;
    public boolean r0;
    public pn1 r1;
    public pl4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public TLRPC.ChatFull r8;
    public int r9;
    public cv1 ra;
    public boolean rb;
    public boolean rc;
    public final fm0 rd;
    public final HashMap s;
    public RadialProgressView s0;
    public qhb s1;
    public o5b s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.UserFull s8;
    public int s9;
    public float sa;
    public boolean sb;
    public my sc;
    public final fm0 sd;
    public p7 t0;
    public p7 t1;
    public jh5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public zu8 t8;
    public boolean t9;
    public AnimatorSet ta;
    public boolean tb;
    public boolean tc;
    public final fm0 td;
    public p7 u0;
    public p7 u1;
    public jh5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public y57 u5;
    public int u6;
    public final Matrix u7;
    public qu8 u8;
    public boolean u9;
    public final xr1 ua;
    public y57 ub;
    public boolean uc;
    public final fm0 ud;
    public p7 v0;
    public p7 v1;
    public jh5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public y57 v5;
    public int v6;
    public LinearGradient v7;
    public final ej6 v8;
    public rt1 v9;
    public r39 va;
    public boolean vb;
    public final RectF vc;
    public final fm0 vd;
    public final tq1 w;
    public p7 w0;
    public p7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public t57 w5;
    public int w6;
    public boolean w7;
    public String w8;
    public View w9;
    public fe2 wa;
    public boolean wb;
    public hd wc;
    public final fm0 wd;
    public mq1 x;
    public ClippingImageView x0;
    public wc2 x1;
    public jh5 x2;
    public float x3;
    public boolean x4;
    public c67 x5;
    public int x6;
    public boolean x7;
    public long x8;
    public boolean x9;
    public v0a xa;
    public int xb;
    public long xc;
    public final fm0 xd;
    public mq1 y;
    public xpb y0;
    public yz1 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public i87 y5;
    public int y6;
    public byte y7;
    public String y8;
    public boolean y9;
    public boolean ya;
    public int yb;
    public final jm1 yc;
    public final vnf yd;
    public kp9 z0;
    public boolean z1;
    public jh5 z2;
    public boolean z3;
    public boolean z4;
    public y57 z5;
    public final ArrayList z6;
    public boolean z7;
    public boolean z8;
    public boolean z9;
    public xe2 za;
    public uy0 zb;
    public int zc;
    public zi8 zd;

    public cv1(Bundle bundle) {
        super(bundle);
        ll0 ll0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new tq1(this, new jm1(this, (byte) 4));
        za9 za9Var = new za9(0, false);
        this.F = za9Var;
        za9 za9Var2 = new za9(0, false);
        this.G = za9Var2;
        this.Y = new wxc();
        this.K0 = pqb.Ji;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new de0[2];
        this.R2 = new bv1[2];
        this.S2 = new qoa[2];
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
        this.L6 = new ej6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new ej6();
        this.P6 = new ej6();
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
        this.k7 = new x47();
        this.l7 = new y47(0, false, false, new fd(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(1.0f));
        this.P7 = Integer.MAX_VALUE;
        this.Q7 = -1;
        this.Y7 = true;
        this.d8 = Integer.MAX_VALUE;
        this.k8 = -1;
        this.l8 = -10000;
        this.v8 = new ej6();
        this.P8 = new jm1(this, (byte) 9);
        k05 k05Var = new k05();
        this.Q8 = k05Var;
        this.R8 = new ll0(k05Var, k05Var, k05Var);
        this.X8 = new Paint(1);
        this.Y8 = 0.0f;
        this.b9 = 1.0f;
        this.c9 = 0.0f;
        this.i9 = true;
        this.n9 = new nr1(this);
        this.L9 = true;
        this.ua = new xr1(this, (byte) 0);
        this.Ea = new oc2(this);
        this.Ka = new cs0(this, (byte) 2);
        this.La = new fs1(this);
        this.Na = -1;
        this.eb = new vs1(this);
        this.fb = new bt1(this);
        this.hb = new np1(this);
        this.ib = new sp1(this);
        this.jb = new lq1(this);
        this.kb = new nu1(this);
        this.lb = new jm1(this, (byte) 14);
        this.mb = new jm1(this, (byte) 17);
        this.yb = Integer.MIN_VALUE;
        this.Wb = new int[2];
        this.vc = new RectF();
        this.yc = new jm1(this, (byte) 18);
        this.Fc = new th2((byte) 11);
        this.Gc = new Object();
        this.Zc = false;
        t43 t43Var = t43.h;
        this.rd = new fm0(0, this, t43Var, 320L, false);
        this.sd = new fm0(1, this, t43Var, 520L, false);
        this.td = new fm0(2, this, t43Var, 520L, false);
        this.ud = new fm0(3, this, t43Var, 320L, false);
        this.vd = new fm0(4, this, t43Var, 320L, false);
        this.wd = new fm0(5, this, t43Var, 320L, false);
        this.xd = new fm0(6, this, t43Var, 320L, false);
        this.yd = new vnf(new jm1(this, (byte) 21));
        this.Ad = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && kha.f()) {
            dr3 dr3Var = new dr3(false);
            this.H = dr3Var;
            this.I = Math.max(0, gl.M(48.0f) - Math.min(gl.n, gl.m));
            o05 o05Var = new o05(obj);
            this.K = o05Var;
            o05Var.d = dr3Var;
            o05Var.e = -3;
            o05Var.f = obj;
            ll0 ll0Var2 = new ll0(o05Var, o05Var, o05Var);
            this.M = ll0Var2;
            ll0Var2.k = true;
            if (l96.e(262144)) {
                o05 o05Var2 = new o05(obj);
                this.J = o05Var2;
                o05Var2.d = dr3Var;
                o05Var2.e = -2;
                o05Var2.f = obj;
                ll0Var = new ll0(o05Var2, o05Var2, o05Var2);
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
        ll0Var3.g = za9Var;
        ll0Var.g = za9Var;
        this.M.g = za9Var;
        this.R8.g = new za9(0, false);
        this.O.f = za9Var2;
        this.L.f = za9Var2;
        this.M.f = za9Var2;
        this.R8.f = za9Var2;
    }

    public static void D6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, sc6.M0(2131746159, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, sc6.M0(2131744911, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new qac(gl.o1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(sc6.M0(2131748096, null));
            spannableStringBuilder3.setSpan(new qac(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || gl.X0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(sc6.M0(2131744082, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new ipb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(sc6.M0(2131743536, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new ipb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, sc6.M0(2131751701, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, sc6.M0(2131750542, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, sc6.M0(2131746056, null));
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

    public static boolean S7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList U5(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            daa daaVar = (daa) arrayList.get(i);
            String str = daaVar.c;
            if (str == null) {
                if (daaVar.a != null) {
                    try {
                        File r0 = gl.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(daaVar.a);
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
                        yc4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = gl.O0(str2);
                rp6 rp6Var = new rp6(0, str2, ((Integer) O0.first).intValue(), daaVar.o, 0, 0);
                rp6Var.n(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    rp6Var.a = charSequence;
                }
                arrayList2.add(rp6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence V6(y57 y57Var, t57 t57Var, int[] iArr) {
        if (y57Var != null) {
            String E1 = ce7.s1(y57Var.K1).E1(y57Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (y57Var.S4() && !l5c.m(y57Var)) {
                return y57Var.i2();
            }
            CharSequence charSequence = y57Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (t57Var != null) {
                ArrayList arrayList = t57Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    y57 y57Var2 = (y57) arrayList.get(i);
                    CharSequence charSequence3 = y57Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = y57Var2.e1();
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

    public static SpannableStringBuilder X6(long j, y57 y57Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long Z0 = y57Var.Z0();
            int i = y57Var.K1;
            if (j != Z0) {
                int i2 = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(Z0));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) uv2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = ce7.s1(i).M0(Long.valueOf(-Z0))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = ce7.s1(y57Var.K1).E1(y57Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = y57Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(y57Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Y5(Activity activity, kqb kqbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(gl.M(48.0f));
        frameLayout.setPadding(gl.M(14.0f), gl.M(4.0f), gl.M(14.0f), gl.M(4.0f));
        wb wbVar = new wb(activity, (byte) 17);
        int i2 = 3;
        wbVar.setMaxLines(3);
        wbVar.setGravity(3);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        nrb.X(wbVar, pqb.E8, kqbVar);
        wbVar.setTextSize(1, i);
        wbVar.setMaxWidth(gl.M(170.0f));
        wbVar.setText(charSequence);
        if (sc6.a0) {
            i2 = 5;
        }
        frameLayout.addView(wbVar, que.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static int Z6() {
        return gl.M(102.0f);
    }

    public static cv1 fa(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new cv1(bundle);
    }

    public static cv1 ga(long j) {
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
        fd0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ta, this.Sa);
    }

    public final void A5() {
        int i;
        float f = this.xd.e;
        uf5 uf5Var = this.I1;
        int i2 = 8;
        if (uf5Var != null) {
            uf5Var.setAlpha(f);
            uf5 uf5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            uf5Var2.setVisibility(i);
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
        y57 y57Var = this.H5;
        if (y57Var != null && (message = y57Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final boolean A7() {
        rt1 rt1Var = this.v9;
        if (rt1Var != null && rt1Var.w()) {
            return true;
        }
        return false;
    }

    public final void A8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.Mb = SystemClock.uptimeMillis();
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
            this.Y7 = true;
            this.Z7 = 0;
            this.b8 = null;
            this.z6.clear();
            this.s4 = l.longValue();
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-a(), l.longValue());
            if (l.longValue() != 0 && f != null) {
                int i3 = f.read_inbox_max_id;
                this.A4 = i3;
                this.B4 = f.read_outbox_max_id;
                this.C4 = Math.max(1, i3);
                getMessagesController().h4.k(this.l6, fg3.n(f.from_id));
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
            F7(true);
            D7(true);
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
            tu1 tu1Var = this.kd;
            if (tu1Var != null && this.actionBar.o0) {
                tu1Var.k(null);
            }
        }
    }

    public final void A9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        y57 y57Var;
        y57 y57Var2;
        if (this.bc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                c67 c67Var = this.x5;
                if (c67Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    y57 y57Var3 = this.F5;
                    if (y57Var3 == this.m4) {
                        y57Var2 = null;
                    } else {
                        y57Var2 = y57Var3;
                    }
                    c67Var.e(i2, null, fieldText, y57Var2, this.D5, this.H5);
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
            c67 c67Var2 = this.x5;
            if (c67Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                y57 y57Var4 = this.F5;
                if (y57Var4 == this.m4) {
                    y57Var = null;
                } else {
                    y57Var = y57Var4;
                }
                c67Var2.e(i3, null, fieldText2, y57Var, this.D5, this.H5);
            }
            fc(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        C6();
    }

    public final void Aa(TLRPC.Chat chat) {
        boolean z;
        jh5 jh5Var = this.K1;
        if (jh5Var != null && jh5Var.W) {
            jh5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        jh5 jh5Var2 = this.L1;
        if (jh5Var2 != null && jh5Var2.W) {
            jh5Var2.f(true);
            z = true;
        }
        if (z) {
            gl.e3(new lj1(this, chat, (byte) 15), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.wd.a(true, true);
            r7 r7Var = this.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            hr2 hr2Var = this.f0;
            if (hr2Var != null) {
                hr2Var.b(false);
            }
            r7 r7Var2 = this.k0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ia) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ja) {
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
            this.Zc = true;
            this.k5 = false;
            r7Var6.G(false);
            this.Zc = false;
        }
        ub(chat, null);
        fd(0, true);
    }

    public final void Ab(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (q5()) {
            if (!TextUtils.isEmpty(str)) {
                caa b = caa.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = W6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = j7();
                b.T = this.y5;
                eaa.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                caa g = caa.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
                g.K = W6();
                g.O = j2;
                g.L = z2;
                g.Q = 0L;
                g.R = j7();
                g.T = this.y5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            D4();
        }
    }

    public final void Ac(float f) {
        View view = this.w9;
        if (view instanceof ec2) {
            ((ec2) view).setSlidingOffset(f);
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

    public final void B4(y57 y57Var, boolean z) {
        C4(y57Var, z, true);
    }

    public final void B5() {
        if (this.m1 == null) {
            return;
        }
        this.pd = J4(false);
        this.qd = J4(true);
        this.U.setInputBubbleHeight(this.pd);
        dd();
        Nc();
        x5();
        u5();
        z5();
        y5();
    }

    public final e3c B6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            e3c e3cVar = new e3c(getParentActivity(), this.currentAccount, a(), this.Ca, new es1(this));
            this.n0 = e3cVar;
            this.m1.addView(e3cVar, que.c(-1.0f, -1));
        }
        e3c e3cVar2 = this.n0;
        if (e3cVar2 != null) {
            if (c8()) {
                c = e7();
            } else {
                c = c();
            }
            e3cVar2.setCurrentTopic(c);
            e3c e3cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            e3cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void B7() {
        hu3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.z()) {
                this.yd.s(5, false, true);
                this.actionBar.y();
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
        rt1 rt1Var = this.v9;
        if (rt1Var != null) {
            rt1Var.e(true);
            SparseArray sparseArray = this.v9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        us1 us1Var = this.F9;
        if (us1Var != null) {
            gl.r(us1Var.I);
            us1Var.a();
        }
        pr1 pr1Var2 = this.a0;
        if (pr1Var2 != null) {
            pr1Var2.b0 = false;
        }
        this.G9 = false;
        if (this.Nb != null) {
            J7();
        }
    }

    public final void B8(int i) {
        this.actionBar.setSubtitle(sc6.G(i, "messages", new Object[0]));
    }

    public final void B9(CharSequence charSequence, ce7 ce7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        zac[] zacVarArr;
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
            if ((charSequence instanceof Spannable) && (zacVarArr = (zac[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), zac.class)) != null && zacVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (zac zacVar : zacVarArr) {
                    arrayList.add(zacVar.getURL());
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
            yc4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                gl.d3(new in1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            gl.d3(new in1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && ce7Var.z2 == 2) {
            gl.d3(new im1(this, ce7Var, charSequence, z));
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
            int i2 = this.bc + 1;
            this.bc = i2;
            rn1 rn1Var = new rn1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.cc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.cc = hashMap;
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
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new hc((byte) 0), new ze2(this, pVar, (byte) 6));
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
        jh5 jh5Var = this.K1;
        if (jh5Var != null && jh5Var.W) {
            jh5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        jh5 jh5Var2 = this.L1;
        if (jh5Var2 != null && jh5Var2.W) {
            jh5Var2.f(true);
            z = true;
        }
        if (z) {
            gl.e3(new jl1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.wd.a(true, true);
            r7 r7Var2 = this.j0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            hr2 hr2Var = this.f0;
            if (hr2Var != null) {
                hr2Var.b(false);
            }
            if ((this.s4 == 0 || (i2 = this.g4) == 3 || i2 == 8) && (r7Var = this.k0) != null) {
                r7Var.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ia) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ja) {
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
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !cec.B(this.f)) {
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
        ot6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.I3 = str2;
        mediaDataController.a2(str2, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, !TextUtils.isEmpty(str), this.F3);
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
                rp6 rp6Var = (rp6) obj;
                ?? obj2 = new Object();
                if (!rp6Var.b && (str2 = rp6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = rp6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = rp6Var.c;
                obj2.f = rp6Var.g;
                obj2.p = rp6Var.d();
                obj2.o = rp6Var.b;
                obj2.q = rp6Var.j();
                obj2.z = rp6Var.m;
                obj2.A = rp6Var.P;
                CharSequence charSequence = rp6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = rp6Var.n;
                obj2.j = rp6Var.r;
                obj2.h = rp6Var.x;
                obj2.k = rp6Var.s;
                obj2.r = rp6Var.L;
                obj2.x = rp6Var.c();
                arrayList2.add(obj2);
                rp6Var.e();
            }
            E6(((daa) arrayList2.get(0)).d, ((daa) arrayList2.get(0)).i);
            eaa.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((daa) arrayList2.get(0)).t, null, W6(), 0L, false, 0L, j7(), this.y5, null, false);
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

    public final void Bc(y57 y57Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (y57Var != null && getParentActivity() != null) {
            fe2 fe2Var = this.wa;
            if (fe2Var != null && fe2Var.d()) {
                this.wa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.o(true);
                    this.a0.P1();
                }
            }
            TLRPC.Message message = y57Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                gj9 gj9Var = new gj9(richMessage);
                gj9Var.K = this;
                gj9Var.r = y57Var;
                presentFragment(gj9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            Zb(true, null, y57Var, null, null, true, 0, null, false, 0L, null, true);
            Oc(false);
            if (!z) {
                Y4();
            } else {
                this.y5 = i87.b(y57Var.k.suggested_post);
            }
            this.a0.G1(false, false, true);
            fd(0, true);
            Fd(false);
            if (!z && !y57Var.r1 && !y57.a4(y57Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = y57Var.e1();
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
        if (cec.w(this.f) && (sq1Var2 = this.p1) != null) {
            sq1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (sq1Var = this.p1) != null) {
            sq1Var.getAvatarImageView().setVisibility(0);
            pp4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Ca);
        }
    }

    @Override
    public final jpa C() {
        return this.m1;
    }

    public final void C4(defpackage.y57 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.C4(y57, boolean, boolean):void");
    }

    public final void C5() {
        int i;
        cv1 cv1Var = this.Ba;
        if (cv1Var != null) {
            cv1Var.C5();
        }
        int M = gl.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m + ((int) s7(gl.M(7.0f)));
        bs1 bs1Var = this.D1;
        if (bs1Var != null) {
            i = gl.M(bs1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = gl.M(T6() * 43.0f) + M + i;
        int M3 = gl.M(60.0f) + ((int) this.w.d());
        fu fuVar = this.a4;
        if (fuVar != null) {
            fuVar.setPadding(0, M2, 0, M3);
        }
        uf5 uf5Var = this.I1;
        if (uf5Var != null) {
            uf5Var.e.setPadding(0, M2, 0, M3);
            uf5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        yc ycVar = this.Z3;
        if (ycVar != null) {
            mz1 mz1Var = (mz1) ycVar.b;
            mz1Var.setFadeZoneTop(M2);
            mz1Var.setFadeZoneBottom(M3);
        }
        pl4 pl4Var = this.r2;
        if (pl4Var != null) {
            pl4Var.setTranslationY(M2);
        }
        o5b o5bVar = this.s2;
        if (o5bVar != null) {
            o5bVar.a.setTranslationY(((M2 - M3) / 2.0f) + gl.M(32.0f));
        }
    }

    public final void C6() {
        a67 a67Var;
        i87 i87Var = this.y5;
        if (i87Var != null) {
            ec(i87Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            fc(true, webPage, false);
            return;
        }
        ru1 ru1Var = this.D5;
        y57 y57Var = this.F5;
        if (ru1Var != null) {
            dc(y57Var, ru1Var);
        } else if (y57Var != null && y57Var != this.m4) {
            cc(y57Var);
        } else {
            c67 c67Var = this.x5;
            if (c67Var != null && (a67Var = c67Var.b) != null) {
                bc(a67Var.e);
                return;
            }
            y57 y57Var2 = this.H5;
            if (y57Var2 != null) {
                Zb(true, null, y57Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                fc(false, null, true);
            }
        }
    }

    public final void C7() {
        if (getUserConfig().p()) {
            e31.b0(this).c(sc6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            Za(this.v5);
            bb(this.v5);
            return;
        }
        showDialog(new an8((e) this, 3, true));
    }

    public final void C8(int i) {
        if (i != 0) {
            gl.d3(new wl1(this, i, (byte) 7));
        } else {
            this.actionBar.setSubtitle(sc6.M0(2131747915, null));
        }
    }

    public final void C9(int i, y57 y57Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new an1(this, (byte) 2));
            return;
        }
        caa g = caa.g(getUserConfig().f(), this.l6, y57Var, this.m4, null, null, true, 0, 0);
        g.K = W6();
        eaa.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            da(false);
        }
        D7(false);
    }

    public final void Ca(TLRPC.User user) {
        boolean z;
        jh5 jh5Var = this.K1;
        if (jh5Var != null && jh5Var.W) {
            jh5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        jh5 jh5Var2 = this.L1;
        if (jh5Var2 != null && jh5Var2.W) {
            jh5Var2.f(true);
            z = true;
        }
        if (z) {
            gl.e3(new yn1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.wd.a(true, true);
            r7 r7Var = this.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            hr2 hr2Var = this.f0;
            if (hr2Var != null) {
                hr2Var.b(false);
            }
            r7 r7Var2 = this.k0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ia) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ja) {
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
            this.Zc = true;
            this.k5 = false;
            r7Var6.G(false);
            this.Zc = false;
        }
        ub(null, user);
        fd(0, true);
    }

    public final df2 Cb(y57 y57Var) {
        if (y57Var != null && !y57Var.N3() && y57Var.k4() && y57Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(y57Var.e1(), this.l6);
            y57Var.I0 = true;
            if (y57Var.O3() || (!y57Var.f4() && !y57Var.R4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(y57Var);
                ad(arrayList, true);
            }
            return new df2(this, T, y57Var, (byte) 14);
        }
        return null;
    }

    public final void Cc() {
        pk4 pk4Var = this.K9;
        if (pk4Var != null && !pk4Var.c) {
            pk4Var.c(false);
            try {
                this.K9.performHapticFeedback(3, 2);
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
        if (k8() && !this.r0 && ((aVar = this.actionBar) == null || !aVar.z())) {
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
        td();
    }

    @Override
    public final List D() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (fd2.T(this.e)) {
            arrayList.add(new zl4(sc6.M0(2131751569, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = sc6.M0(2131751566, null);
                } else {
                    M0 = sc6.M0(2131751567, null);
                }
            } else {
                M0 = sc6.M0(2131751568, null);
            }
            arrayList.add(new zl4(sc6.a0(null, null, 2131751565, M0), new in1(this, (byte) 2)));
            arrayList.add(new zl4(sc6.M0(2131751564, null), new in1(this, (byte) 3)));
        }
        if (this.f == null) {
            arrayList.add(new zl4(sc6.M0(2131751574, null)));
            arrayList.add(new zl4(sc6.M0(2131751573, null), 0.0f, 255.0f, new pm("", (byte) 6)));
            arrayList.add(new zl4(sc6.M0(2131751572, null), 1.0f, 10.0f, new v10(this)));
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
        D7(false);
        if (this.g4 == 0) {
            getMediaDataController().F(this.l6, this.s4, true);
        }
    }

    public final void D5() {
        int i;
        float f = (1.0f - this.vd.e) * (1.0f - this.td.e);
        this.y1.setTranslationX((1.0f - f) * gl.M(80.0f));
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
        ac(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void D8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new pl(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(sc6.M0(2131747915, null));
        }
    }

    public final void D9() {
        this.za = null;
        this.A0.setOnInterceptTouchListener(null);
        Hb(this.m1, true);
        jf2.e(this.currentAccount).a.clear();
    }

    public final void Da(gv5 gv5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) gv5Var.F;
        wc2 wc2Var = new wc2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new uy6(this, gv5Var, (byte) 13), getResourceProvider());
        wc2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(wc2Var.f);
        gv5Var.y0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final hm1 Db(y57 y57Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (y57Var != null && !y57Var.N3() && y57Var.k4()) {
            TLRPC.Message message = y57Var.k;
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
                        getMessagesController().x3(this.l6, i2, y57Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.l6, y57Var.e1(), null, i2, 0L, z2);
                    return null;
                }
                return new hm1(this, y57Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Dc() {
        long j;
        my myVar = this.m8;
        if (myVar != null) {
            gl.r(myVar);
        }
        my myVar2 = new my(this, (byte) 5);
        this.m8 = myVar2;
        if (this.h8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        gl.e3(myVar2, j);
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

    public final void E4(y57 y57Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
        String M0 = sc6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        if (y57Var.D == 3) {
            hdVar.U = sc6.M0(2131747901, null);
        } else {
            hdVar.U = sc6.a0("NoHandleAppInstalled", null, 2131747928, y57Var.F0().mime_type);
        }
        showDialog(hdVar);
    }

    public final void E5() {
        cv1 cv1Var = this.Ba;
        if (cv1Var != null) {
            cv1Var.E5();
        }
        float f = 0.0f;
        if (!this.nb) {
            f = gl.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float s7 = s7(gl.M(7.0f)) + f;
        if (this.g2 != null) {
            s7 += t7(y3c.a);
        }
        if (this.D1 != null) {
            s7 += gl.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((T6() * gl.M(43.0f)) + s7));
    }

    public final void E6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            y57 y57Var = this.H5;
            if (!isEmpty) {
                y57Var.y1 = charSequence;
                y57Var.z1 = arrayList;
            } else if (y57Var.F3()) {
                y57 y57Var2 = this.H5;
                y57Var2.y1 = "";
                y57Var2.z1 = new ArrayList();
            } else {
                pr1 pr1Var = this.a0;
                if (pr1Var != null) {
                    this.H5.y1 = pr1Var.getFieldText();
                    y57 y57Var3 = this.H5;
                    if (y57Var3.y1 == null && !TextUtils.isEmpty(y57Var3.k.message)) {
                        this.H5.y1 = "";
                    }
                }
            }
        }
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

    public final uc2 E8(Context context) {
        wc2 wc2Var = new wc2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new vq1(this), getResourceProvider());
        this.x1 = wc2Var;
        wc2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void E9() {
        TLRPC.ChatFull chatFull = this.r8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = ce7.s1(this.currentAccount).X3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = g11.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    gl1 gl1Var = new gl1(this, (byte) 10);
                    gl1 gl1Var2 = new gl1(this, (byte) 11);
                    Pattern pattern = ij.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String w2 = gl.w2(null, 2131624038);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new xi((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(xib.e(gl.M(320.0f), gl.M(127.17949f), w2)));
                    frameLayout.addView(view, que.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.W = frameLayout;
                    hdVar.P0 = 0.3974359f;
                    hdVar.S = sc6.M0(2131749327, null);
                    hdVar.U = gl.T2(sc6.M0(2131749328, null));
                    alertDialog$Builder.j(sc6.M0(2131749329, null), gl1Var);
                    alertDialog$Builder.g(sc6.M0(2131752562, null), gl1Var2);
                    showDialog(hdVar);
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
                showDialog(new gp2(this, -j, null, null));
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
            e d0 = rr0.d0(this.currentAccount, j);
            if (d0 != null) {
                presentFragment(d0);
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
                    yc4.g(e, true);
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
        eaa.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, W6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        D7(false);
    }

    public final void Ec(int i) {
        int i2;
        boolean z;
        if (!this.nb && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                y57 y57Var = (y57) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(y57Var.e1(), null) == null && sparseArrayArr[1].get(y57Var.e1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (y57) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (y57) sparseArrayArr[1].valueAt(i4));
                }
                l99 l99Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!l99Var.c2) {
                    l99Var.l2 = new int[2];
                    l99Var.r1(l99Var, true);
                    l99Var.g2 = obj;
                    l99Var.c2 = true;
                    l99Var.f2 = i;
                    l99Var.e2 = i;
                }
            }
        }
    }

    public final void Ed(hfc hfcVar) {
        int i;
        int i2;
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            if (!this.R4 && this.b8 != null) {
                int childCount = yq1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof ec2) {
                        y57 messageObject = ((ec2) childAt).getMessageObject();
                        y57 y57Var = this.b8;
                        if (messageObject == y57Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(y57Var) >= 0) {
                                i = arrayList.indexOf(this.b8) + this.D0.K;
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
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt2;
                    y57 messageObject2 = ec2Var.getMessageObject();
                    if (((Boolean) hfcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        ec2Var.z3(messageObject2, ec2Var.getCurrentMessagesGroup(), ec2Var.K2(), ec2Var.L2(), ec2Var.C2(), ec2Var.G2());
                        lt1 lt1Var = this.D0;
                        this.A0.getClass();
                        lt1Var.L(RecyclerView.S(ec2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final void F(final rp6 rp6Var, final fhc fhcVar, final boolean z, final int i, final boolean z2, long j) {
        if (rp6Var == null) {
            return;
        }
        this.sd.a(false, true);
        y57 y57Var = this.H5;
        if (y57Var != null && y57Var.o5() && !fd2.z(this.currentAccount, 24, y57.B0(this.H5.k))) {
            i87 i87Var = this.y5;
            if (i87Var == null) {
                i87Var = i87.b(this.H5.k.suggested_post);
            }
            if (!wza.R(this.currentAccount, i87Var.a)) {
                vc(i87Var);
                return;
            }
        }
        if (fhcVar != null && fhcVar.s) {
            jm1 jm1Var = new jm1(this, (byte) 16);
            this.I7 = jm1Var;
            gl.e3(jm1Var, 3000L);
        }
        E6(rp6Var.a, rp6Var.n);
        ij.Y(this.currentAccount, a(), 1, new gfc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                cv1 cv1Var = cv1.this;
                y57 y57Var2 = cv1Var.H5;
                rp6 rp6Var2 = rp6Var;
                fhc fhcVar2 = fhcVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (y57Var2 != null && y57Var2.o5()) {
                    i87 i87Var2 = cv1Var.y5;
                    if (i87Var2 == null) {
                        i87Var2 = i87.b(cv1Var.H5.k.suggested_post);
                    }
                    i87 i87Var3 = i87Var2;
                    if (rp6Var2.b) {
                        k5 accountInstance = cv1Var.getAccountInstance();
                        String str = rp6Var2.I;
                        String str2 = rp6Var2.g;
                        TLRPC.Photo photo = rp6Var2.e;
                        long j2 = cv1Var.l6;
                        y57 y57Var3 = cv1Var.H5;
                        y57 y57Var4 = cv1Var.m4;
                        ru1 ru1Var = cv1Var.D5;
                        ArrayList arrayList = rp6Var2.n;
                        int i3 = rp6Var2.x;
                        boolean z5 = rp6Var2.M;
                        CharSequence charSequence = rp6Var2.a;
                        eaa.a0(i3, i2, j2, rp6Var2.y, l.longValue(), cv1Var.j7(), accountInstance, ru1Var, y57Var3, y57Var4, null, i87Var3, cv1Var.W6(), fhcVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (rp6Var2.h != null) {
                        eaa.Y(cv1Var.getAccountInstance(), rp6Var2.h, rp6Var2.c, null, cv1Var.l6, cv1Var.H5, cv1Var.m4, cv1Var.D5, rp6Var2.n, rp6Var2.r, null, rp6Var2.x, null, fhcVar2, z3, i2, z4, rp6Var2.a, cv1Var.W6(), rp6Var2.y, l.longValue(), cv1Var.j7(), i87Var3);
                    } else if (rp6Var2.I != null) {
                        eaa.Y(cv1Var.getAccountInstance(), rp6Var2.I, rp6Var2.c, null, cv1Var.l6, cv1Var.H5, cv1Var.m4, cv1Var.D5, rp6Var2.n, rp6Var2.r, null, rp6Var2.x, null, fhcVar2, z3, i2, z4, rp6Var2.a, cv1Var.W6(), rp6Var2.y, l.longValue(), cv1Var.j7(), i87Var3);
                    }
                } else if (rp6Var2.b) {
                    k5 accountInstance2 = cv1Var.getAccountInstance();
                    String str3 = rp6Var2.I;
                    String str4 = rp6Var2.g;
                    TLRPC.Photo photo2 = rp6Var2.e;
                    long j3 = cv1Var.l6;
                    y57 y57Var5 = cv1Var.F5;
                    y57 y57Var6 = cv1Var.m4;
                    ru1 ru1Var2 = cv1Var.D5;
                    ArrayList arrayList2 = rp6Var2.n;
                    int i4 = rp6Var2.x;
                    y57 y57Var7 = cv1Var.H5;
                    boolean z6 = rp6Var2.M;
                    CharSequence charSequence2 = rp6Var2.a;
                    eaa.a0(i4, i2, j3, rp6Var2.y, l.longValue(), cv1Var.j7(), accountInstance2, ru1Var2, y57Var5, y57Var6, y57Var7, cv1Var.y5, cv1Var.W6(), fhcVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (rp6Var2.h != null) {
                    eaa.Y(cv1Var.getAccountInstance(), rp6Var2.h, rp6Var2.c, null, cv1Var.l6, cv1Var.F5, cv1Var.m4, cv1Var.D5, rp6Var2.n, rp6Var2.r, null, rp6Var2.x, cv1Var.H5, fhcVar2, z3, i2, z4, rp6Var2.a, cv1Var.W6(), rp6Var2.y, l.longValue(), cv1Var.j7(), cv1Var.y5);
                } else if (rp6Var2.I != null) {
                    eaa.Y(cv1Var.getAccountInstance(), rp6Var2.I, rp6Var2.c, null, cv1Var.l6, cv1Var.F5, cv1Var.m4, cv1Var.D5, rp6Var2.n, rp6Var2.r, null, rp6Var2.x, cv1Var.H5, fhcVar2, z3, i2, z4, rp6Var2.a, cv1Var.W6(), rp6Var2.y, l.longValue(), cv1Var.j7(), cv1Var.y5);
                }
                cv1Var.D4();
            }
        }, j);
    }

    public final void F4() {
        long j;
        id2 id2Var = this.na;
        if (id2Var != null) {
            if (this.x4) {
                if (id2Var.I != null) {
                    if (getParentLayout() != null) {
                        fd0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ta, this.Sa);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.na.I;
                    long j2 = this.l6;
                    int i = this.Sa;
                    int i2 = this.Ta;
                    if (getParentLayout() != null) {
                        fd0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.na.a);
                    bundle.putInt("dialog_filter_id", this.na.b);
                    bundle.putBoolean("pulled", true);
                    cv1 h = pp4.h(this, -this.l6, this.na.I, 0, bundle);
                    h.pa = true;
                    Id = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = id2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                A4();
                id2 id2Var2 = this.na;
                TLRPC.Chat chat3 = id2Var2.H;
                long j4 = id2Var2.a0;
                int i3 = id2Var2.a;
                int i4 = id2Var2.b;
                if (getParentLayout() != null) {
                    fd0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.na.H;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.na.a);
                bundle2.putInt("dialog_filter_id", this.na.b);
                bundle2.putBoolean("pulled", true);
                ce7.s1(this.currentAccount).X3.edit().remove("diditem" + this.na.a0).apply();
                cv1 cv1Var = new cv1(bundle2);
                ArrayList arrayList = this.Rb;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.Rb;
                    cv1Var.Rb = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                cv1Var.pa = true;
                Id = true;
                presentFragment(cv1Var, true);
            }
        }
    }

    public final void F5() {
        if (this.b1 != null) {
            this.b1.setPadding(gl.M(7.0f) + ((int) ((1.0f - T6()) * (1.0f - this.vd.e) * n7())), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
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

    public final void F8() {
        if (ce7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            xd(true);
            gl.e3(new bp1(this, (byte) 4), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                e31.z(this, 4, 0, this.Ca).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof a8) {
            ((a8) view).b();
        }
    }

    public final void F9(TLRPC.TL_game tL_game, y57 y57Var, String str, long j) {
        nc(tL_game, y57Var, str, false, j);
        SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Fa(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = eaa.q(1, str);
            PhotoViewer.q0().T1(null, this, this.Ca);
            ArrayList arrayList = new ArrayList();
            rp6 rp6Var = new rp6(0, str, 0, true, 0, 0);
            rp6Var.a = charSequence;
            arrayList.add(rp6Var);
            if (PhotoViewer.q0().V0()) {
                PhotoViewer.q0().A(false, false);
            }
            PhotoViewer.q0().o1(arrayList, 0, 0, false, new ws1(this, q, arrayList), this);
            return;
        }
        E6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        y57 y57Var = this.F5;
        y57 y57Var2 = this.m4;
        eaa.a0(0, 0, j, 0L, 0L, j7(), accountInstance, this.D5, y57Var, y57Var2, this.H5, this.y5, W6(), null, null, str, null, null, null, null, true, false, false);
        D4();
    }

    public final void Fb(y57 y57Var, ec2 ec2Var, int i, boolean z) {
        boolean z2;
        t57 u7 = u7(y57Var);
        boolean z3 = false;
        if (u7 != null) {
            ArrayList arrayList = u7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((y57) arrayList.get(i2)).e1()) < 0) {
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
        ec2Var.setDrawSelectionBackground(z2);
        if (u7 == null) {
            z3 = true;
        }
        ec2Var.o3(true, z3, z);
    }

    public final void Fc() {
        gl.e0(this.A0, new ra((byte) 2, this, R7()));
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
        y57 y57Var;
        TLRPC.TL_forumTopic f;
        TLRPC.Message message2;
        y57 y57Var2;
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
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == e7())) {
                long j6 = 0;
                if (this.g4 == 8) {
                    if (fd2.p0(this.e)) {
                        if (this.s4 == 0 && fd2.A(this.currentAccount, this.e, 24)) {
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
                if (U7()) {
                    ej6 ej6Var = (ej6) getMediaDataController().u1.f(this.l6);
                    if (ej6Var != null && ej6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(ej6Var.j(0)), ej6Var.n(0));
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
                    ot6 mediaDataController = getMediaDataController();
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
                jt6 U = ot6.d0(this.currentAccount).U(this.l6, c());
                if (T != null && (inputReplyTo = T.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    ot6 mediaDataController2 = getMediaDataController();
                    long j8 = this.l6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.s4;
                    }
                    ej6 ej6Var2 = (ej6) mediaDataController2.v1.f(j8);
                    if (ej6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) ej6Var2.f(j5);
                    }
                    message = message3;
                } else {
                    message = null;
                }
                if ((!z2 || T == null) && this.a0.getFieldText() != null && (this.g4 != 0 || getUserConfig().e() != a() || T == null || this.Uc >= T.date)) {
                    if (z && T == null) {
                        this.a0.setFieldText("");
                        this.a0.setEffectId(0L);
                        D7(true);
                    }
                } else if (U != null) {
                    this.a0.setVoiceDraft(U);
                } else if (T != null) {
                    this.Uc = T.date;
                    pr1 pr1Var2 = this.a0;
                    pr1Var2.M3 = null;
                    pr1Var2.N3 = !T.no_webpage;
                    boolean isEmpty = T.entities.isEmpty();
                    ?? r11 = T.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(T.entities, ot6.g2);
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
                                            ipb ipbVar = new ipb(obj, 0);
                                            int i5 = messageEntity.offset;
                                            ot6.f(ipbVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            ipb ipbVar2 = new ipb(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            ot6.f(ipbVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            ipb ipbVar3 = new ipb(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            ot6.f(ipbVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            ipb ipbVar4 = new ipb(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            ot6.f(ipbVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            zac zacVar = new zac(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(zacVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            ipb ipbVar5 = new ipb(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            ot6.f(ipbVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            z39.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                yc4.g(e, false);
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
                                        ipb ipbVar6 = new ipb(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        ot6.f(ipbVar6, i13, messageEntity.length + i13, r11, true);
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
                            abc abcVar = new abc(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(abcVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.a0.Q1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.a0.setSelection(T.message.indexOf(10) + 1);
                        gl.e3(new bp1(this, (byte) 1), 700L);
                    }
                    this.a0.setEffectId(T.effect);
                    if (T != null && (suggestedPost = T.suggested_post) != null) {
                        i87 b = i87.b(suggestedPost);
                        this.y5 = b;
                        ec(b);
                    }
                    y57Var = this.F5;
                    if (y57Var != null || this.m4 == y57Var) {
                        if (message == null && ((y57Var2 = this.m4) == null || y57Var2.e1() != message.id)) {
                            y57 y57Var3 = new y57(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = y57Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = T.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            y57.B0(y57Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = y57Var3;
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
                                        TLRPC.Message message4 = y57Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Y = y57.Y(i16, str, str2)) >= 0) {
                                            y57.B0(y57Var3.k);
                                            ru1Var = new ru1(Y, str2.length() + Y, y57Var3);
                                        }
                                        this.D5 = ru1Var;
                                    }
                                }
                            }
                            g5(false);
                            ru1 ru1Var3 = this.D5;
                            y57 y57Var4 = this.F5;
                            if (ru1Var3 != null) {
                                dc(y57Var4, ru1Var3);
                            } else {
                                cc(y57Var4);
                            }
                            Oc(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (f = getMessagesController().h4.f(this.e.id, l.longValue())) != null && (message2 = f.topicStartMessage) != null) {
                            y57 y57Var5 = new y57(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = y57Var5;
                            y57Var5.j1 = f;
                            cc(y57Var5);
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
                    i87 b2 = i87.b(suggestedPost);
                    this.y5 = b2;
                    ec(b2);
                }
                y57Var = this.F5;
                if (y57Var != null) {
                }
                if (message == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void G5() {
        float f = this.U9;
        bs1 bs1Var = this.D1;
        if (bs1Var != null) {
            bs1Var.setTranslationY(f);
            f += gl.M(35.0f) * this.D1.F;
        }
        mr1 mr1Var = this.E1;
        if (mr1Var != null) {
            mr1Var.setTranslationY(f);
        }
        float T6 = (T6() * gl.M(43.0f)) + f;
        c4c c4cVar = this.g2;
        y3c y3cVar = y3c.a;
        if (c4cVar != null) {
            c4cVar.setSideMenuBackgroundMarginTop((T6() * s7(gl.M(7.0f))) + T6);
            float t7 = t7(y3cVar);
            float a = nne.a(this.vd.e);
            float T62 = T6();
            T6 += nne.a(Math.min(bwe.a(nne.a(a), 0.0f, 1.0f), bwe.a(nne.a(T62), 0.0f, 1.0f))) * t7;
        }
        zz1 zz1Var = this.b1;
        if (zz1Var != null) {
            zz1Var.setTranslationY((T6 - gl.M(5.0f)) - (T6() * t7(y3cVar)));
        }
    }

    public final void G6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.r8 != null && !fd2.r0(chat) && !this.e.creator) {
            TLRPC.ChatFull chatFull = this.r8;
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
                int size = this.r8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant2 = this.r8.participants.participants.get(i);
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

    public final void G7(boolean z) {
        if (!z) {
            jh5 jh5Var = this.B2;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            jh5 jh5Var2 = this.v2;
            if (jh5Var2 != null) {
                jh5Var2.f(true);
            }
            jh5 jh5Var3 = this.x2;
            if (jh5Var3 != null) {
                jh5Var3.f(true);
            }
        }
        jh5 jh5Var4 = this.A2;
        if (jh5Var4 != null) {
            jh5Var4.f(true);
        }
        jh5 jh5Var5 = this.z2;
        if (jh5Var5 != null) {
            jh5Var5.f(true);
        }
        jh5 jh5Var6 = this.I2;
        if (jh5Var6 != null) {
            jh5Var6.f(true);
        }
        jh5 jh5Var7 = this.J2;
        if (jh5Var7 != null) {
            jh5Var7.f(true);
        }
        jh5 jh5Var8 = this.C2;
        if (jh5Var8 != null) {
            jh5Var8.f(true);
        }
        jh5 jh5Var9 = this.D2;
        if (jh5Var9 != null) {
            jh5Var9.f(true);
        }
        qpc qpcVar = this.K2;
        if (qpcVar != null) {
            qpcVar.f(true);
        }
        jh5 jh5Var10 = this.Y0;
        if (jh5Var10 != null) {
            jh5Var10.f(true);
        }
        jh5 jh5Var11 = this.a1;
        if (jh5Var11 != null) {
            jh5Var11.f(true);
        }
        jh5 jh5Var12 = this.Z0;
        if (jh5Var12 != null) {
            jh5Var12.f(true);
        }
    }

    public final void G8() {
        if (this.m3.getAlpha() != 0.0f && !this.actionBar.z() && !b8()) {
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
        this.ta = null;
        this.m1.invalidate();
        this.m1.setSkipBackgroundDrawing(false);
        this.qa = false;
        this.fragmentView.setAlpha(1.0f);
        this.p1.setTranslationY(0.0f);
        this.p1.getAvatarImageView().setScaleX(1.0f);
        this.p1.getAvatarImageView().setScaleY(1.0f);
        this.p1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Gb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Ca != null && this.Aa == null) {
            srb c = srb.c(chatTheme);
            jf2 e = jf2.e(this.currentAccount);
            e.q(this.l6, srb.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                nz3 g = e.g(c);
                if (g == null) {
                    g = new nz3(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                nz3 nz3Var = g;
                av1 av1Var = this.Ca;
                TLRPC.WallPaper wallPaper = av1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                av1Var.q(nz3Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                gl1 gl1Var = new gl1(this, (byte) 20);
                String str = c.b;
                if (c.b()) {
                    gl1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    nz3 nz3Var2 = (nz3) e.e.get(str);
                    if (nz3Var2 != null) {
                        nz3Var2.k();
                        gl1Var.onComplete(nz3Var2);
                    } else {
                        gl1Var.onComplete(null);
                    }
                } else {
                    e.o(new hf2(c, gl1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            av1 av1Var2 = this.Ca;
            nz3 nz3Var3 = av1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            av1Var2.q(nz3Var3, c2, z, null, false);
        }
    }

    public final void Gc(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            nx0 C = ij.C(this.l6, c(), this.Ca, this);
            boolean X7 = X7();
            C.i0 = X7;
            C.n = X7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            e31.z(this, 4, 0, this.Ca).j();
        }
    }

    public final boolean H4() {
        if (!fd2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!cec.w(user) || !user.bot_forum_sidebar) {
                if (!cec.w(this.f) && !fd2.a(this.e)) {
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
        y57 y57Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            ej6 ej6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                y57 y57Var2 = (y57) sparseArray.valueAt(i3);
                if (y57Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(y57Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = y57Var2.C.k.fwd_from) != null && y57.B1(messageFwdHeader.saved_from_peer) == this.l6 && (i = y57Var2.C.k.fwd_from.channel_post) != 0 && (y57Var = (y57) this.G6[i2].get(i)) != null && (messageReplies = y57Var.k.replies) != null) {
                        messageReplies.replies++;
                        y57Var.k1 = true;
                        TLRPC.Message message = y57Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (y57.B1(y57Var.k.replies.recent_repliers.get(i4)) == y57.B1(peer)) {
                                y57Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        y57Var.k.replies.recent_repliers.add(i2, peer);
                        if (!y57Var2.N3()) {
                            y57Var.k.replies.max_id = y57Var2.e1();
                        }
                        rg7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int e1 = y57Var.e1();
                        TLRPC.MessageReplies messageReplies2 = y57Var.k.replies;
                        messagesStorage.a.c(new ne7(messagesStorage, e1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (y57Var.z2()) {
                            t57 t57Var = (t57) this.P6.f(y57Var.c1());
                            if (t57Var != null) {
                                ArrayList arrayList4 = t57Var.d;
                                if (ej6Var == null) {
                                    ej6Var = new ej6();
                                }
                                ej6Var.k(t57Var.a, t57Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((y57) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(y57Var)) >= 0) {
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
                if (ej6Var != null) {
                    int m = ej6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        t57 t57Var2 = (t57) ej6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((y57) b00.g(1, t57Var2.d));
                        if (indexOf2 >= 0) {
                            lt1 lt1Var = this.D0;
                            if (!lt1Var.O) {
                                lt1Var.l(indexOf2 + lt1Var.K, t57Var2.d.size());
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

    public final void H6(defpackage.y57 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.H6(y57, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void H7() {
        ValueAnimator valueAnimator = this.Sb;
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
            this.Sb = ofFloat;
            ofFloat.start();
        }
    }

    public final void H8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        eaa.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, W6(), 0L, j7(), this.y5);
    }

    public final void H9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        av1 av1Var = this.Ca;
        int i4 = fa2.M;
        nx0 nx0Var = new nx0(1, (kqb) av1Var, (Context) parentActivity, false);
        nx0Var.L(pqb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624078, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(80.0f);
        int i5 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i5, av1Var));
        jrb M2 = nrb.M(i5);
        imageView.setBackground(K);
        nrb.j(imageView, K, M2, null, av1Var);
        linearLayout.addView((View) imageView, que.t(80, 80, 1, 0, 16, 0, 16));
        boolean M3 = ce7.s1(i3).M3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i6 = pqb.j5;
        nrb.X(textView, i6, av1Var);
        textView.setTextSize(1, 20.0f);
        if (M3) {
            i = 2131746757;
        } else {
            i = 2131746758;
        }
        textView.setText(sc6.M0(i, null));
        linearLayout.addView(textView, que.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        nrb.X(textView2, i6, av1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = cec.k(ce7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (M3) {
            i2 = 2131746755;
        } else {
            i2 = 2131746756;
        }
        ck9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, que.t(-1, -2, 1, 12, 9, 12, 19));
        if (!M3) {
            rm8 rm8Var = new rm8(av1Var, parentActivity, true);
            rm8Var.setOnClickListener(new qg(nx0Var, (byte) 4));
            rm8Var.c(sc6.M0(2131746759, null), false, false);
            linearLayout.addView(rm8Var, que.t(-1, 48, 1, 0, 0, 0, 4));
        }
        nx0Var.O = linearLayout;
        nx0Var.show();
    }

    public final void Ha(long j, boolean z) {
        if (this.g2 != null && cec.w(this.f)) {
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
        y57 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View X0 = this.A0.X0(i);
            if (X0 == null) {
                break;
            }
            if (X0 instanceof ec2) {
                ec2 ec2Var = (ec2) X0;
                messageObject = ec2Var.getMessageObject();
                i2 = ec2Var.getAdditionalPaddingHeight();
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
        this.xb = 0;
        this.yb = Integer.MIN_VALUE;
        if (this.vb) {
            this.vb = false;
            this.wb = false;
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
            this.Y7 = true;
            this.Z6 = true;
            this.Y6 = true;
            this.a8 = false;
        }
        this.l5 = false;
        this.M7 = 0;
        this.L7 = false;
        this.c7 = 0;
        this.b8 = null;
        this.V7 = 0;
        this.W7 = false;
        this.S7 = false;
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
        int indexOf = arrayList3.indexOf(this.b8);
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
            y57 y57Var = (y57) arrayList3.get(i12);
            Integer num = y57Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = y57Var.D;
                if (i16 == 0) {
                    int W5 = y57Var.W5();
                    if ((y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (y57.n1(y57Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = gl.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = W5 + i11;
                    if (y57Var.d4()) {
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
                                    i6 = gl.M(30.0f) + y57Var.W5();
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
                                    ArrayList arrayList8 = y57Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) y57Var.p0.get(z2 ? 1 : 0);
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
                                    TLRPC.Document F0 = y57Var.F0();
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
                                    y57Var.a3 = Integer.valueOf(i6);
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
                        y57Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                y57Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (y57Var.q4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (y57Var.A2()) {
                if (!hashSet.contains(Long.valueOf(y57Var.c1()))) {
                    hashSet.add(Long.valueOf(y57Var.c1()));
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
            y57 y57Var2 = (y57) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (y57Var2.A2()) {
                if (!hashSet.contains(Long.valueOf(y57Var2.c1()))) {
                    hashSet.add(Long.valueOf(y57Var2.c1()));
                }
                if (y57Var2.q4() && !y57Var2.A2() && y57Var2 != this.b8) {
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
                        if (Math.abs(i24 - indexOf) > this.zc + 1 && Math.abs(i25 - i3) > this.zc + 1 && Math.abs(i26 - (i15 + i30)) > gl.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.zc + 1 && Math.abs(i28 - i3) > this.zc + 1 && Math.abs(i27 - i15) > gl.q.y)) {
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
            if (y57Var2.q4()) {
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
            y57 y57Var3 = (y57) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!y57Var3.A2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(y57Var3.c1()))) {
                hashSet.add(Long.valueOf(y57Var3.c1()));
                i32++;
            }
            if (!y57Var3.q4() && !y57Var3.A2() && y57Var3 != this.b8) {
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
                    if (Math.abs(i39 - i34) >= this.zc + 1 && Math.abs(i40 - i32) >= this.zc + 1 && Math.abs(i41 - (intValue3 + i33)) > gl.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.zc + 1 && Math.abs(i38 - i32) >= this.zc + 1 && Math.abs(i37 - i33) > gl.q.y)) {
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

    public final boolean I7(boolean z) {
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

    public final void I8(int i, View view) {
        gm gmVar;
        TLRPC.User user;
        char c;
        sr1 sr1Var;
        sr1 sr1Var2;
        if (i != 0) {
            v27 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.y1(i3, i4, this.X1.getAdapter().G + "@" + fd2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.y1(i3, i4, b00.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof i39) {
                if (!getUserConfig().p()) {
                    showDialog(new an8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                i39 i39Var = (i39) J;
                ij.X(this.currentAccount, this.l6, Math.max(1, i39Var.a()), new y0(this, i39Var, (byte) 17));
            } else {
                u57 u57Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !p5(view)) {
                        if (view instanceof j5b) {
                            u57Var = ((j5b) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        ij.X(this.currentAccount, a(), 1, new hu0(this, tL_document, y57.U(tL_document), this.X1.getAdapter().L(i2), u57Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (sr1Var2 = this.g3) != null && sr1Var2.getVisibility() == 0) {
                        ub(chat, null);
                        return;
                    }
                    String K = fd2.K(chat, false);
                    if (K != null) {
                        this.a0.y1(i3, i4, me4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (sr1Var = this.g3) != null && sr1Var.getVisibility() == 0) {
                        ub(null, user2);
                    } else if (cec.p(user2) != null) {
                        this.a0.y1(i3, i4, "@" + cec.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(me4.o(cec.k(user2, false), " "));
                        spannableString.setSpan(new abc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.y1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof s27) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        s27 s27Var = (s27) J;
                        caa b = caa.b(s27Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = W6();
                        b.X = s27Var.b;
                        b.R = j7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        D7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            ij.J(getParentActivity(), this.l6, new i01(this, (String) J, (byte) 12), this.Ca);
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
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                                    String M0 = sc6.M0(2131745316, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    if (c == 1) {
                                        hdVar.U = sc6.M0(2131750428, null);
                                    } else {
                                        hdVar.U = sc6.M0(2131748849, null);
                                    }
                                    alertDialog$Builder.g(sc6.M0(2131747550, null), null);
                                    showDialog(hdVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.X1.getAdapter().S);
                                this.gb = arrayList;
                                PhotoViewer.q0().T1(null, this, this.Ca);
                                PhotoViewer.q0().o1(arrayList, this.X1.getAdapter().M(i2), 3, false, this.hb, this);
                                return;
                            }
                            ij.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 19));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    lj1 lj1Var = new lj1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 7);
                    if (this.Vb) {
                        lj1Var.run();
                    } else {
                        b0d.a(getParentActivity(), new y0(this, lj1Var, (byte) 23), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    hr1 hr1Var = this.X1;
                    if (hr1Var != null && (user = hr1Var.getAdapter().x0) != null) {
                        this.a0.setFieldText("");
                        long j = this.l6;
                        if (j == user.id) {
                            this.x8 = j;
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
                } else if (J instanceof kt6) {
                    String str = ((kt6) J).a;
                    pr1 pr1Var = this.a0;
                    pr1Var.Z();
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
                                yc4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = vl.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(y57.U(e2));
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

    public final void I9(long j) {
        if (wza.v(this.currentAccount, false).m().amount < j) {
            new r1b(getParentActivity(), getResourceProvider(), j, 13, fg3.s(a()), new in1(this, (byte) 0), a()).show();
        } else {
            new s1b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ia() {
        if (this.V4.size() != 1 || this.n4 == null || ((Integer) this.V4.get(0)).intValue() != this.n4.e1()) {
            return false;
        }
        return true;
    }

    public final void Ib(boolean z) {
        Jb(z, false, true);
    }

    public final void Ic(y57 y57Var) {
        if (y57Var == null) {
            return;
        }
        w21 w21Var = this.P3;
        if (w21Var != null) {
            w21Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(y57Var.e1()));
        int i = this.e5;
        getNotificationCenter().k(ep7.t0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = e31.B(this, false, new kq6(this, arrayList2, arrayList, i, (byte) 11), new hm1(this, y57Var, (byte) 2), this.Ca).j();
    }

    @Override
    public final boolean J() {
        return this.A8;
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
        float max = Math.max(f, gl.M(44.0f));
        float M = gl.M(44.0f);
        fm0 fm0Var = this.td;
        vnf vnfVar = this.yd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(vnfVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(vnfVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (fm0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) vnfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = fm0Var.e;
            f3 = f5;
        }
        if (!this.nb && !isInPreviewMode()) {
            return gl.S1(Math.max(gl.S1(M, max, f3) * f2, gl.M(44.0f)), -gl.M(7.0f), f4);
        }
        return gl.S1(M, max, f3) * f2;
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
                this.V7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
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
        B7();
        fd(0, true);
        if (this.D8 != null) {
            this.D8 = null;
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
        if (this.h == null && (user = this.f) != null && user.bot && this.w8 == null) {
            this.w8 = "";
            Oc(false);
        }
    }

    public final void J7() {
        is1 is1Var = this.Nb;
        if (is1Var == null) {
            return;
        }
        this.Nb = null;
        is1Var.b();
        if (is1Var.getReactionsWindow() != null && is1Var.getReactionsWindow().a != null) {
            is1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        is1Var.animate().alpha(0.01f).translationY(-gl.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new lj1(this, is1Var, (byte) 19)).setDuration(180L).start();
    }

    public final void J8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof y57) {
                ua((y57) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                y57 y57Var = (y57) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Jb(false, true, false);
                ot6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                md(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                gl.d3(new hm1(this, y57Var, (byte) 1));
            }
        } else {
            ot6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                y57 y57Var2 = (y57) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(ep7.H0, Integer.valueOf(i2), Integer.valueOf(y57Var2.e1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(y57.B0(y57Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            mc(false);
        }
    }

    public final void J9(long j) {
        if (wza.v(this.currentAccount, false).m().amount < j) {
            new r1b(getParentActivity(), getResourceProvider(), j, 13, fg3.s(a()), new in1(this, (byte) 0), a()).show();
        } else {
            new s1b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ja() {
        ec2 ec2Var;
        this.td.a(false, true);
        zi8 zi8Var = this.zd;
        if (zi8Var != null && (ec2Var = zi8Var.n) != null && ec2Var.getDelegate() != null) {
            zi8Var.n.getDelegate().l1(zi8Var.n, false);
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            pr1Var.G1(true, true, false);
            this.a0.w7 = null;
        }
    }

    public final void Jb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Jb(boolean, boolean, boolean):void");
    }

    public final void Jc() {
        boolean b8 = b8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!b8) {
            if (this.actionBar.z() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(sc6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        ur1 ur1Var = this.E0;
        if (size == 0) {
            ur1Var.setText(sc6.M0(2131745932, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        ur1Var.setText(sc6.a0(null, null, 2131745933, sc6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    public final boolean K4(y57 y57Var) {
        if (!Z7()) {
            TLRPC.Message message = y57Var.k;
            if ((message == null || !message.noforwards) && !y57Var.f4() && !y57Var.R4()) {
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
        B7();
        fd(0, true);
        Fd(z);
        sd();
    }

    public final jf0 K6(int i, boolean z) {
        y57 messageObject;
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            int childCount = yq1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof ec2) {
                    messageObject = ((ec2) childAt).getMessageObject();
                } else if (childAt instanceof fl1) {
                    messageObject = ((fl1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.e1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.Q9 - this.S9) - gl.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.Za) {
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

    public final void K8(boolean[] zArr, Context context) {
        y57 y57Var;
        y57 y57Var2 = this.F5;
        if (y57Var2 == null || !y57.c3(y57Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.ec;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                i87 i87Var = this.y5;
                if (i87Var == null) {
                    i87Var = i87.a();
                }
                new h87(context, i, j, i87Var, this, getResourceProvider(), 0, new il1(this, (byte) 8)).show();
            } else if (b == 1 && (y57Var = this.H5) != null) {
                if (y57Var.o5() && !z) {
                    i87 i87Var2 = this.y5;
                    if (i87Var2 == null) {
                        i87Var2 = i87.a();
                    }
                    vc(i87Var2);
                } else if (this.H5.t() && this.G5 == 0) {
                    if (this.Y1 == null) {
                        R5();
                    }
                    this.Y1.s1(-1, this.H5);
                    ma();
                } else {
                    I(this.H5.e1(), 0, 0, 0, true, true);
                }
            } else if (this.x5 != null) {
                if (b == 2) {
                    if (!fg3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = kha.a;
                        SharedPreferences.Editor edit = ce7.e1().edit();
                        kha.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        ra(0);
                        return;
                    }
                    y57 y57Var3 = this.F5;
                    if (y57Var3 != null) {
                        I(y57Var3.e1(), 0, 0, 0, true, true);
                    }
                } else if (b == 3) {
                    boolean z3 = kha.a;
                    SharedPreferences.Editor edit2 = ce7.e1().edit();
                    kha.O = true;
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
        mc5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ka(ec2 ec2Var) {
        zi8 zi8Var;
        if (this.td.f && (zi8Var = this.zd) != null && zi8Var.n == ec2Var) {
            Editable text = zi8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().l4.T.f()) {
                eaa B = eaa.B(this.currentAccount);
                y57 messageObject = ec2Var.getMessageObject();
                bj8 attachedMedia = this.zd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia m1 = y57.m1(messageObject);
                    if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = y57.B0(messageObject.k);
                        messageObject.e1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) m1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof fj8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((fj8) attachedMedia).c);
                            eaa.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof lj8) {
                            lj8 lj8Var = (lj8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) lj8Var.b, null, null, null, false, false, lj8Var.c);
                        } else if (attachedMedia instanceof ij8) {
                            tL_inputPollAnswer.input_media = svb.h(((ij8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof gj8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((gj8) attachedMedia).b;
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
            gl.A3(this.zd.a);
        }
    }

    public final void Kb(int i, int i2, String str) {
        this.d8 = i;
        this.f8 = true;
        this.g8 = 0L;
        this.h8 = str;
        this.k8 = i2;
        this.e8 = true;
    }

    public final void Kc() {
        Drawable r0;
        qt1 qt1Var = this.m1;
        if (qt1Var != null && this.Aa == null) {
            if (this.Ca.h == null || qt1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || gl.P1()) {
                    if (T7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = pqb.r0();
                    }
                    qt1 qt1Var2 = this.m1;
                    if (!T7()) {
                        int i = pqb.a;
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
        if (!a8() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                tr1 tr1Var = this.d1;
                if (tr1Var == null || tr1Var.getVisibility() != 0) {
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

    public final void L5(boolean z) {
        this.i9 = z;
        m8 m8Var = this.h9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.Xc;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.Xc.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.Xc = ofFloat;
            ofFloat.addUpdateListener(new sl1(this, (byte) 4));
            this.Xc.setDuration(150L);
            this.Xc.start();
        }
    }

    public final fl1 L6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    if (c.Q(fl1Var.getMessageObject(), wallettransaction)) {
                        return fl1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.Q((y57) arrayList.get(i2), wallettransaction)) {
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

    public final void L7() {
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

    public final void L8() {
        y57 y57Var;
        y57 y57Var2;
        a67 a67Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.ec;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            c67 c67Var = this.x5;
            if (c67Var != null) {
                c67Var.f(null, null, this.l6, null);
            }
            C6();
        } else if (b == 3) {
            c67 c67Var2 = this.x5;
            if (c67Var2 != null && !c67Var2.c() && (a67Var = this.x5.b) != null && (arrayList = a67Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    y57 y57Var3 = (y57) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = y57.B0(y57Var3.k);
                        j = y57Var3.Z0();
                    } else if (j != y57Var3.Z0()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                hd hdVar = alertDialog$Builder.a;
                hdVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = sc6.a0("CancelForwardPrivate", null, 2131752556, sc6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), uv2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = sc6.a0("CancelForwardChat", null, 2131752557, sc6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                hdVar.U = gl.T2(a0);
                hdVar.S = sc6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(sc6.M0(2131752555, null), new gl1(this, (byte) 2));
                alertDialog$Builder.g(sc6.M0(2131745063, null), new gl1(this, (byte) 3));
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            c67 c67Var3 = this.x5;
            if (c67Var3 != null) {
                int i2 = this.currentAccount;
                y57 y57Var4 = this.F5;
                if (y57Var4 == this.m4) {
                    y57Var2 = null;
                } else {
                    y57Var2 = y57Var4;
                }
                c67Var3.e(i2, null, null, y57Var2, this.D5, this.H5);
            }
            pr1 pr1Var = this.a0;
            pr1Var.M3 = null;
            pr1Var.N3 = false;
            A6();
            C6();
        } else {
            if (fd2.c0(this.e) && !this.x4 && (y57Var = this.F5) != null) {
                long b2 = y57.b2(this.currentAccount, y57Var.k, true, false);
                if (b2 != 0) {
                    getMediaDataController().F(this.l6, b2, false);
                }
            }
            Zb(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void L9(gv5 gv5Var) {
        if (this.Cc == null) {
            return;
        }
        gv5Var.v();
        Y9(this.Cc, false, true);
        n01.t(getParentActivity(), Uri.parse(this.Cc.T0), true, false, false, null, null, false, ce7.s1(this.currentAccount).l4.I2.f, false, false);
    }

    public final void La(ec2 ec2Var) {
        yi8 yi8Var;
        int i;
        if (this.a0 != null) {
            fm0 fm0Var = this.td;
            if (!fm0Var.f && ec2Var.getMessageObject() != null) {
                qt1 qt1Var = this.m1;
                RectF rectF = gl.P;
                plc.c(ec2Var, qt1Var, rectF);
                Rect rect = gl.Q;
                kc2 kc2Var = ec2Var.x2;
                if (kc2Var != null && (yi8Var = kc2Var.l) != null && kc2Var.s) {
                    rect.set(yi8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.pd) - gl.M(2.0f)));
                    y57 messageObject = ec2Var.getMessageObject();
                    if (this.zd == null) {
                        this.zd = new zi8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        qt1 qt1Var2 = this.m1;
                        zi8 zi8Var = this.zd;
                        if (indexOfChild >= 0) {
                            qt1Var2.addView(zi8Var, indexOfChild + 1, que.g());
                        } else {
                            qt1Var2.addView(zi8Var, que.g());
                        }
                    }
                    if (messageObject.O3()) {
                        if (ec2Var.A2()) {
                            i = pqb.ec;
                        } else {
                            i = pqb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (ec2Var.A2()) {
                            i = pqb.fe;
                        } else {
                            i = pqb.ee;
                        }
                        this.T0 = i;
                    }
                    this.zd.setColor(getThemedColor(i));
                    this.zd.setCellToWatch(ec2Var);
                    ((fm0) this.zd.b.b).a(false, false);
                    this.zd.setAnimatedVisibility(fm0Var.e);
                    this.zd.b.setOnClickListener(new ls7(new in1(this, (byte) 10), (byte) 19));
                    zi8 zi8Var2 = this.zd;
                    zi8Var2.s = new in1(this, (byte) 11);
                    py pyVar = zi8Var2.a;
                    pyVar.setOnKeyListener(new w6(this, (byte) 1));
                    pyVar.setOnEditorActionListener(new j(this, (byte) 5));
                    this.a0.w7 = pyVar;
                    gl.e3(new ig7(this, measuredHeight, pyVar, (byte) 12), 100L);
                    fm0Var.a(true, true);
                }
            }
        }
    }

    public final void Lb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new y57(this.currentAccount, tL_message, false, false);
    }

    public final void Lc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            ej6 ej6Var = this.v8;
            boolean z2 = false;
            if (ej6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < ej6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) ej6Var.n(i);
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

    public final long M5(y57 y57Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (fd2.c0(this.e) && !this.x4 && y57Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = y57Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return y57.b2(this.currentAccount, y57Var.k, fd2.c0(this.e), false);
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
        my myVar = new my(this, (byte) 20);
        ce7 messagesController = getMessagesController();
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
                parentActivity = gl.X(LaunchActivity.H1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.H1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                hdVar = null;
            } else {
                hdVar = new hd(3, null, parentActivity);
            }
            if (hdVar != null) {
                hdVar.q(200L);
            }
            messagesController.R0(new kt5(messagesController, hdVar, this, in1Var, j, myVar));
            return;
        }
        myVar.run();
    }

    public final void M7(int i) {
        dr3 dr3Var;
        if (Build.VERSION.SDK_INT >= 31 && (dr3Var = this.H) != null) {
            if (svd.a(i, 4)) {
                c05 e = this.glassEngine.e();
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
                dr3Var.h(e);
            }
            qt1 qt1Var = this.m1;
            dr3Var.e(qt1Var.q0, qt1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void M8(defpackage.rr1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.M8(rr1, boolean[]):void");
    }

    public final boolean M9() {
        y57 y57Var = this.Cc;
        if (y57Var == null) {
            return false;
        }
        if (gl.g(y57Var.T0)) {
            new e31(p11.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Ma(jf0 jf0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        y57 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        e79 d = e79.d(reactionCount.reaction);
        if (jf0Var instanceof ec2) {
            messageObject = ((ec2) jf0Var).getPrimaryMessageObject();
        } else if (jf0Var instanceof fl1) {
            messageObject = ((fl1) jf0Var).getMessageObject();
        } else {
            return;
        }
        y57 y57Var = messageObject;
        vb(jf0Var, y57Var, null, null, f, f2, d, false, false, false, false);
        if (y57Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (y57Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                y57 y57Var2 = (y57) this.G6[0].get(y57Var.e1());
                if (y57Var2 != null && (message = y57Var2.k) != null) {
                    message.reactions = y57Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Rc(false);
            }
        }
        if (this.D0.O && !y57Var.v2(this.F3)) {
            t57 u7 = u7(y57Var);
            if (u7 != null) {
                ArrayList arrayList = u7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((y57) arrayList.get(i)).e1());
                }
            } else {
                getMediaDataController().Q1(y57Var.e1());
            }
            ge7 ge7Var = this.b4;
            if (ge7Var != null) {
                ge7Var.f();
            }
            Rc(true);
        }
    }

    public final void Mb(View view) {
        View view2 = this.a9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof fl1)) {
                ((fl1) view2).setInvalidateWithParent(null);
            }
            this.a9 = view;
            if (view instanceof fl1) {
                ((fl1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Mc(eq0 eq0Var) {
        String charSequence;
        if (ce7.s1(this.currentAccount).j4.r()) {
            CharSequence text = eq0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            ute.b(charSequence, new he(this, eq0Var, text, (byte) 10), new td1(eq0Var, (byte) 5), false);
            return;
        }
        eq0Var.setClickable(false);
    }

    public final boolean N4(y57 y57Var) {
        if (this.g4 != 8) {
            if (y57Var != null) {
                if (fd2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, y57.b2(this.currentAccount, y57Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || fd2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!fd2.p0(this.e) || !fd2.A(this.currentAccount, this.e, 24) || y57.u1(y57Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean N6() {
        boolean z;
        t57 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof ec2) && (currentMessagesGroup = ((ec2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((y57) b00.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        lt1 lt1Var = this.D0;
                        lt1Var.l(indexOf + lt1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!gl.P1()) {
            return true;
        }
        if (gl.O1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new gd0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && !vl5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new gd0(z));
        return false;
    }

    public final void N7() {
        if (!this.ba) {
            this.ba = true;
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
            undoView.setAdditionalTranslationY(t7(y3c.c) + this.U.getInputBubbleHeight() + this.w.d() + gl.M(16.0f));
        }
        G5();
    }

    public final void N8() {
        lh5.h.a();
        showDialog(new vy4(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void N9() {
        if (gl.g(this.Cc.W0)) {
            new e31(p11.a(getParentActivity()), this.resourceProvider).i(sc6.M0(2131743839, null)).j();
        }
    }

    public final void Na(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Na(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Nb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        y57 y57Var = (y57) b00.g(1, arrayList);
        this.m4 = y57Var;
        this.F5 = y57Var;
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
        y57 y57Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = y57Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            y57Var2.p = true;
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
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + gl.M(9.0f)) - gl.M(5.0f)) + d);
    }

    public final void O4(final boolean z, final boolean z2, final boolean z3) {
        TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews;
        if (!this.sb && Y7()) {
            this.sb = true;
            if (z2) {
                this.tb = true;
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
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            cv1.this.o8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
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
                this.M9 = true;
                lt1 lt1Var = this.D0;
                if (lt1Var != null) {
                    lt1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, j7(), this.y5);
            ij.q0(p0, this.Ca, this);
            if (p0 != 0) {
                gl.d3(new jm1(this, (byte) 15));
            }
        }
    }

    public final void O7() {
        boolean z;
        Rect rect;
        if (this.m1 != null) {
            if (this.Db <= 0 && this.Eb <= 0) {
                z = false;
            } else {
                z = true;
            }
            tq1 tq1Var = this.w;
            float c = tq1Var.c();
            rfc rfcVar = tq1Var.b;
            int max = (int) Math.max(0.0f, (c * rfcVar.a) - gl.M(29.0f));
            qt1 qt1Var = this.m1;
            vs8 vs8Var = qt1Var.M;
            Rect rect2 = this.Ad;
            if (vs8Var != null) {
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
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(tq1Var.w, tq1Var.c() * rfcVar.a) - gl.M(29.0f))));
                mz1 mz1Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                mz1Var.setClipBounds(rect2);
            }
        }
    }

    public final void O8() {
        if (this.g4 == 0 && getMessagesController().l4.g3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void O9() {
        if (gl.g(this.Cc.X0)) {
            new e31(p11.a(getParentActivity()), this.resourceProvider).i(sc6.M0(2131743839, null)).j();
        }
    }

    public final void Oa(int i, String str, CharacterStyle characterStyle, ec2 ec2Var, boolean z) {
        boolean z2;
        hpb hpbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = gl.K0(str, false);
            if ((this.h == null || getMessagesController().z2 == 1) && getMessagesController().l4.J3.f.contains(K0)) {
                eaa sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new pg2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (!z && !gl.E3(str)) {
            if (i == 0) {
                n01.s(getParentActivity(), Uri.parse(str), true, true, Z9(ec2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.x8 == 0) {
                    z4 = true;
                }
                n01.s(parentActivity, parse, z4, true, Z9(ec2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.x8 == 0) {
                    z4 = true;
                }
                n01.s(parentActivity2, parse2, z4, true, Z9(ec2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                ij.o0(this, str, true, true, false, false, Z9(ec2Var, characterStyle), null, this.Ca);
            }
        } else {
            if ((characterStyle instanceof zac) && (hpbVar = ((zac) characterStyle).a) != null && (hpbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ij.o0(this, str, true, true, true, z2, Z9(ec2Var, characterStyle), null, this.Ca);
        }
    }

    public final void Ob(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.nb && this.Ba == null && (this.fragmentView instanceof FrameLayout)) {
            o05 o05Var = this.K;
            if (o05Var != null) {
                o05 o05Var2 = this.J;
                if (o05Var2 == null) {
                    o05Var2 = o05Var;
                }
                m05 m05Var = new m05(o05Var2, o05Var);
                ll0 ll0Var = new ll0(m05Var, m05Var, m05Var);
                ll0Var.k = true;
                ll0Var.j = R6();
                ll0Var.h = this.l1;
                ll0Var.i = viewGroup;
                ll0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = ll0Var;
                aVar.Y0 = m05Var;
            }
            this.actionBar.setMenuRise(gl.M(8.0f));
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
            fn2 fn2Var = new fn2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            fn2Var.c(gl.M(f));
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) sc6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            fn2 fn2Var2 = new fn2(2131232457, 2);
            fn2Var2.c(gl.M(18.0f));
            spannableStringBuilder.setSpan(fn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                int i = pqb.Fi;
                nrb.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new fn2(2131232496, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) sc6.M0(2131745236, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int p1 = pqb.p1(0.1f, getThemedColor(i));
                int M = gl.M(3.0f);
                nrb.R(textView3, pqb.W(gl.M(15.0f), p1, M, M, M, M), null, nrb.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new nl1(this, (byte) 16));
                g1f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, que.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final i5d P6(i5d i5dVar) {
        g41 g41Var;
        y4d u4dVar;
        if (i5dVar != null && (g41Var = this.Y1) != null && ((g41Var.isShowing() && !this.Y1.J) || this.Y1.r2)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                u4dVar = new x4d(i5dVar);
            } else if (i >= 30) {
                u4dVar = new w4d(i5dVar);
            } else if (i >= 29) {
                u4dVar = new v4d(i5dVar);
            } else {
                u4dVar = new u4d(i5dVar);
            }
            u4dVar.c(8, lr5.e);
            u4dVar.i(8, false);
            return u4dVar.b();
        }
        return i5dVar;
    }

    public final void P7() {
        this.Pa = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void P8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        ce7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (fd2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = kx5.t1;
            kx5.F0(context, this, e31.b0(this), z);
        }
        Vb(false, true);
    }

    public final void P9(final defpackage.ve5[] r20, final defpackage.gv5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.P9(ve5[], gv5):void");
    }

    public final void Pa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.y57 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.y57 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Pa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, y57, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, y57):void");
    }

    public final void Pb() {
        gl.B3(5.0f, this.A0, null);
        yw0.APP_ERROR.a();
        pr1 pr1Var = this.a0;
        for (int i = 0; i < pr1Var.getChildCount(); i++) {
            gl.B3(5.0f, pr1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            gl.B3(5.0f, actionBar.getChildAt(i2), null);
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.r8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (cec.z(user) || (this.h == null && ((userFull = this.s8) == null || userFull.ttl_period == 0)))))) {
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
                TLRPC.UserFull userFull2 = this.s8;
                if (userFull2 != null) {
                    this.p1.g(userFull2.ttl_period, z);
                } else {
                    TLRPC.ChatFull chatFull3 = this.r8;
                    if (chatFull3 != null) {
                        this.p1.g(chatFull3.ttl_period, z);
                    }
                }
            }
        }
        if (this.u0 != null && (chatFull2 = this.r8) != null) {
            if (!chatFull2.can_delete_channel && fd2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || fd2.t0(chat4)) {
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
            no0 no0Var = new no0(getParentActivity(), this.Ca);
            this.k2 = no0Var;
            this.b1.addView(no0Var, que.o(-1, -2));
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
        ll0 ll0Var;
        m05 m05Var;
        bl0 k;
        boolean z3;
        zz1 zz1Var;
        boolean z4;
        String str;
        if (getParentActivity() != null && this.la == 0.0f) {
            if (this.g4 == 3) {
                Bundle bundle = new Bundle();
                long e7 = e7();
                if (e7 >= 0) {
                    bundle.putLong("user_id", e7);
                } else {
                    bundle.putLong("chat_id", -e7);
                }
                presentFragment(new cv1(bundle));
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
                Vb(true, true);
                byte[] bArr = this.k4;
                String str2 = this.l4;
                il1 il1Var = new il1(this, (byte) 0);
                int i6 = xd9.v1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    xd9.E0(currentAccount, parentActivity, a, false, false, arrayList, e31.b0(this), getResourceProvider(), bArr, str2, il1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                mt1 mt1Var = this.o9;
                if (this.E0.getTag() == null) {
                    z5 = true;
                }
                mt1Var.F(true, z5);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Gc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.w8;
                            this.w8 = null;
                            getMessagesController().t5(new jl1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                        String M0 = sc6.M0(2131754050, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = M0;
                        alertDialog$Builder.j(sc6.M0(2131747550, null), new gl1(this, (byte) 4));
                        hdVar.S = sc6.M0(2131689472, null);
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        showDialog(hdVar);
                        return;
                    }
                }
                if (cec.B(user)) {
                    Gc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.w8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().M4(this.w8, this.f);
                    } else {
                        getSendMessagesHelper().q0(caa.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.w8 = null;
                    Oc(false);
                    return;
                }
                if (fd2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.sb) {
                            if (fd2.r0(chat) && (!Y7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Vb(true, true);
                                    ce7 s1 = ce7.s1(this.currentAccount);
                                    long j = this.e.id;
                                    TLRPC.User f = pdc.h(this.currentAccount).f();
                                    my myVar = new my(this, (byte) 7);
                                    i01 i01Var = new i01(this, context, (byte) 11);
                                    if (Y7() && this.rb) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    s1.j(j, f, 0, null, null, true, myVar, i01Var, null, z4);
                                    return;
                                }
                                in1 in1Var = this.d6;
                                if (in1Var != null) {
                                    gl.r(in1Var);
                                    this.d6 = null;
                                }
                                if (Y7() && this.rb) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                Vb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new kl1(this, z3, (byte) 0), null, null, z3);
                                ep7.e().k(ep7.L4, new Object[0]);
                                k7 k7Var = this.Z1;
                                if (k7Var != null && (zz1Var = this.b1) != null && zz1Var.d(k7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    ce7.s1(this.currentAccount).X3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(ep7.Q0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (Y7()) {
                                if (Y7() && !this.sb && getParentActivity() != null) {
                                    boolean z6 = this.e.in_news;
                                    boolean p2 = getMessagesController().p2(this.l6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(this.l6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    uz uzVar = this.qb;
                                    if (uzVar == null || !((foa) uzVar.d).d(uzVar)) {
                                        uz uzVar2 = this.qb;
                                        if (uzVar2 == null) {
                                            foa simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                o05 o05Var = this.K;
                                                if (o05Var != null) {
                                                    o05 o05Var2 = this.J;
                                                    if (o05Var2 == null) {
                                                        o05Var2 = o05Var;
                                                    }
                                                    m05 m05Var2 = new m05(o05Var2, o05Var);
                                                    ll0Var = new ll0(m05Var2, m05Var2, m05Var2);
                                                    ll0Var.k = true;
                                                    ll0Var.j = R6();
                                                    plc plcVar = this.l1;
                                                    cv1 cv1Var = this.Ba;
                                                    if (cv1Var == null) {
                                                        cv1Var = this;
                                                    }
                                                    qt1 qt1Var = cv1Var.m1;
                                                    ll0Var.h = plcVar;
                                                    ll0Var.i = qt1Var;
                                                    ll0Var.g = this.F;
                                                    m05Var = m05Var2;
                                                } else {
                                                    ll0Var = this.M;
                                                    m05Var = null;
                                                }
                                                ll0 ll0Var2 = ll0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = awd.k(this.Ca);
                                                }
                                                uz uzVar3 = new uz(this.d1, new zr1(this), simpleMenuOverlay, ll0Var2, m05Var, k, this.x, this.Ca);
                                                this.qb = uzVar3;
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
                                            uzVar2.e(i3, sc6.M0(i4, null), false, new kl1(this, p2, (byte) 2));
                                        }
                                        if (z6) {
                                            uzVar2.e(2131232029, sc6.M0(2131752496, null), false, new jm1(this, (byte) 5));
                                            uzVar2.e(2131232203, sc6.M0(2131752275, null), true, new jm1(this, (byte) 6));
                                        } else {
                                            if (z2) {
                                                i = 2131232417;
                                                i2 = 2131743562;
                                            } else {
                                                i = 2131232059;
                                                i2 = 2131754157;
                                            }
                                            uzVar2.e(i, sc6.M0(i2, null), false, new kl1(this, z2, (byte) 3));
                                            uzVar2.e(2131232098, sc6.M0(2131752276, null), true, new jm1(this, (byte) 7));
                                        }
                                        tr1 tr1Var = (tr1) uzVar2.b;
                                        foa foaVar = (foa) uzVar2.d;
                                        if (!foaVar.d(uzVar2) && tr1Var.getContainer().isAttachedToWindow() && tr1Var.getContainer().getWidth() != 0) {
                                            uzVar2.w = null;
                                            foaVar.setOnClosed(new fv0(uzVar2, (byte) 26));
                                            foaVar.e(uzVar2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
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
                TLRPC.ChatFull chatFull = this.r8;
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
                ij.r(this, false, chat2, user3, z5, true, false, z, new gl1(this, (byte) 5));
            }
        }
    }

    public final void Q9() {
        if (this.Cc == null) {
            return;
        }
        ve5[] ve5VarArr = {ve5.a1(getParentActivity(), this, this.resourceProvider, new y0(this, ve5VarArr, (byte) 20))};
    }

    public final void Qa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Qa(java.util.ArrayList, boolean):void");
    }

    public final void Qb() {
        y57 y57Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (y57Var == null && sparseArrayArr[i].size() != 0) {
                y57Var = (y57) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && y57Var != null && ((y57.Q4(y57Var.k) || y57Var.g4()) && y57Var.F0() != null)) {
            TLRPC.Document F0 = y57Var.F0();
            tc4.H(this.currentAccount);
            File K = tc4.K(F0, null, false, true);
            TLRPC.Message message = y57Var.k;
            if (message != null && message.attachPath != null && (K == null || !K.exists())) {
                K = new File(y57Var.k.attachPath);
            }
            if (K != null && K.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!y57.K4(y57Var.k) && !y57Var.g4()) {
                    intent.setType(y57Var.t1());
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
                        yc4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(K));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131745179, null)), 500);
            }
        }
        B7();
        fd(0, true);
        Fd(false);
        sd();
    }

    public final void Qc() {
        int i;
        a21 a21Var;
        cs1 cs1Var;
        pr1 pr1Var;
        if (this.ba && this.A0 != null) {
            float f = 0.0f;
            if (this.Na <= 0 || this.cb != 0.0f) {
                float s7 = s7(gl.M(7.0f));
                bs1 bs1Var = this.D1;
                if (bs1Var != null) {
                    i = gl.M(bs1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float T6 = (T6() * gl.M(43.0f)) + s7 + i;
                float f2 = this.Q9;
                this.R9 = T6;
                this.Q9 = t7(y3c.a) + gl.M(4.0f) + this.T9 + T6;
                if (this.actionBar.getVisibility() == 0 || this.Ba != null) {
                    this.Q9 += this.actionBar.getMeasuredHeight();
                }
                this.S9 = 0;
                this.Q9 = this.Q9 + this.Ya + this.U9;
                if (this.cb != 0.0f && (pr1Var = this.a0) != null && pr1Var.getVisibility() == 0) {
                    float f3 = this.Q9;
                    float measuredHeight = this.cb * (this.a0.getMeasuredHeight() - gl.M(44.0f));
                    this.Q9 = f3 - measuredHeight;
                    f = measuredHeight;
                }
                fl1 fl1Var = this.o3;
                if (fl1Var != null) {
                    fl1Var.setTranslationY(((this.A0.getTranslationY() + this.Q9) + this.Y9) - gl.M(30.0f));
                    float f4 = this.Q9;
                    float f5 = this.Y9;
                    this.Q9 = f4 + f5;
                    this.S9 = (int) (this.S9 + f5);
                }
                gr1 gr1Var = this.m3;
                if (gr1Var != null) {
                    gr1Var.setTranslationY((((this.A0.getTranslationY() - f) + this.Q9) + this.W9) - gl.M(4.0f));
                }
                Sc();
                yq1 yq1Var = this.A0;
                if (yq1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = yq1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    y5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        P7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.Q9 - this.S9) - gl.M(4.0f)));
                    if (f2 != this.Q9 && this.xb == 0) {
                        int childCount = this.A0.getChildCount();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= childCount) {
                                break;
                            }
                            View childAt = this.A0.getChildAt(i2);
                            this.A0.getClass();
                            if (RecyclerView.S(childAt) == this.D0.b() - 1) {
                                float f6 = this.Q9;
                                if (childAt.getTop() > f6) {
                                    this.A0.scrollBy(0, (int) (childAt.getTop() - f6));
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (!j8() && !this.R4 && this.xb == 0 && this.b8 != null && this.A0 != null && ((cs1Var = this.e2) == null || cs1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f2 - this.Q9));
                    }
                }
                this.ba = false;
                w21 w21Var = w21.x;
                if (w21Var != null && (a21Var = w21Var.e) != null) {
                    a21Var.updatePosition();
                }
                y5();
            }
        }
    }

    public final void R4() {
        if (this.nb) {
            return;
        }
        if (b8()) {
            gl.V2(getParentActivity(), this.classGuid);
        } else {
            gl.W2(getParentActivity(), this.classGuid);
        }
    }

    public final void R5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            g41 g41Var = new g41(this, getParentActivity(), this, this.Ca, (byte) 1);
            this.Y1 = g41Var;
            g41Var.T1 = a();
            g41 g41Var2 = this.Y1;
            g41Var2.c2 = true;
            g41Var2.W3 = new ts1(this);
        }
    }

    public final sz4 R6() {
        cv1 cv1Var = this.Ba;
        if (cv1Var != null) {
            return cv1Var.R6();
        }
        return this.glassEngine;
    }

    public final boolean R7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void R8(ArrayList arrayList, long j, ww9 ww9Var, boolean z, int i) {
        if (z) {
            eaa.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            gl.e3(new xn0(this, j, (byte) 3), 400L);
            ww9Var.dismiss();
        }
    }

    public final void R9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        on8 on8Var = new on8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            on8Var.y2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        de0 de0Var = new de0(getParentActivity());
        tl tlVar = new tl(gl.M(160.0f), 4, de0Var, false);
        de0Var.setImageDrawable(tlVar);
        de0Var.addOnAttachStateChangeListener(new hp1(tlVar, (byte) 0));
        tlVar.j(j, false);
        on8Var.z2 = true;
        on8Var.w2 = de0Var;
        showDialog(on8Var);
    }

    public final void Ra(View view, float f, float f2, boolean z) {
        y57 y57Var;
        int i;
        int i2;
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            y57Var = ec2Var.getMessageObject();
            ec2Var.h1 = f;
            ec2Var.i1 = f2;
            q47 q47Var = ec2Var.gb;
            float f3 = ec2Var.i1;
            q47Var.h = ec2Var.getTranslationX() + f;
            q47Var.i = f3;
            q47Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof fl1) {
            y57Var = ((fl1) view).getMessageObject();
        } else {
            y57Var = null;
        }
        int Y6 = Y6(y57Var);
        if ((y57Var == null || ((i2 = y57Var.D) != 30 && i2 != 18 && i2 != 25)) && Y6 >= 2 && Y6 != 20 && Y6 != 21) {
            if (y57Var == null || ((i = y57Var.D) != 27 && i != 30 && !y57Var.W4() && !y57Var.q4() && !y57.c3(y57Var.k))) {
                C4(y57Var, z, true);
                Jc();
                Fd(false);
            }
        }
    }

    public final void Rb(int i, y57 y57Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
        String M0 = sc6.M0(2131745140, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                hdVar.U = sc6.M0(2131754054, null);
            } else {
                String k = mqb.k(new StringBuilder("+"), getUserConfig().f().phone, d98.f());
                TLRPC.User user2 = this.f;
                hdVar.U = gl.T2(sc6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, k, uv2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            hdVar.U = sc6.M0(2131754055, null);
        }
        alertDialog$Builder.j(sc6.M0(2131745181, null), new af(this, i, y57Var, (byte) 3));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        showDialog(hdVar);
    }

    public final void Rc(boolean z) {
        ej6 ej6Var;
        ArrayList arrayList;
        boolean z2;
        lt1 lt1Var;
        lt1 lt1Var2;
        t57 t57Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        y57 y57Var;
        ArrayList arrayList2 = new ArrayList(ot6.d0(this.currentAccount).Z0);
        if (this.Ib == null) {
            this.Ib = new ej6();
        }
        ej6 ej6Var2 = this.Hb;
        if (ej6Var2 == null) {
            this.Hb = new ej6();
        } else {
            ej6Var2.b();
        }
        this.D0.Q.clear();
        this.Ib.b();
        ej6 ej6Var3 = null;
        ej6 ej6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            ej6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            y57 y57Var2 = (y57) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    y57Var = (y57) arrayList.get(i2);
                    if (y57.B0(y57Var.k) == y57.B0(y57Var2.k) && y57Var.e1() == y57Var2.e1()) {
                        break;
                    }
                    i2++;
                } else {
                    y57Var = null;
                    break;
                }
            }
            if (y57Var2.m1 == 0) {
                if (y57Var == null) {
                    y57Var2.K(true);
                } else {
                    y57Var2.z0 = y57Var.z0;
                    y57Var2.y0 = y57Var.y0;
                }
            }
            if (y57Var != null) {
                y57Var2.n2 = y57Var.n2;
                if (this.D0.O && y57Var2.m1 != 0) {
                    y57Var.N(y57Var2);
                } else {
                    y57Var2.N(y57Var);
                }
            } else if (y57Var2.m1 == 0) {
                int i3 = Dd;
                Dd = i3 + 1;
                y57Var2.m1 = i3;
            }
            y57Var2.W2 = null;
            TLRPC.Message message2 = y57Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            y57Var2.O3();
            if (y57Var2.z2()) {
                t57 t57Var2 = (t57) ej6Var.f(y57Var2.d1());
                if (t57Var2 == null) {
                    t57Var2 = new t57();
                    t57Var2.n = this.ob;
                    long c1 = y57Var2.c1();
                    t57Var2.a = c1;
                    ej6Var.k(c1, t57Var2);
                } else if (ej6Var3 == null || ej6Var3.h(y57Var2.c1()) < 0) {
                    if (ej6Var4 == null) {
                        ej6Var4 = new ej6();
                    }
                    ej6Var4.k(y57Var2.c1(), t57Var2);
                }
                ArrayList arrayList3 = t57Var2.d;
                if (ej6Var3 == null) {
                    ej6Var3 = new ej6();
                }
                ej6Var3.k(t57Var2.a, t57Var2);
                if (t57Var2.d(y57Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((y57) arrayList3.get(i4)).e1() != y57Var2.e1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(y57Var2);
                            break;
                        }
                    }
                }
            } else if (y57Var2.d1() != 0) {
                y57Var2.k.grouped_id = 0L;
                y57Var2.e = 0L;
            }
            this.D0.Q.add(y57Var2);
            this.Ib.k(y57Var2.e1(), y57Var2);
            i++;
        }
        if (ej6Var3 != null) {
            for (int i5 = 0; i5 < ej6Var3.m(); i5++) {
                t57 t57Var3 = (t57) ej6Var3.n(i5);
                Collections.sort(t57Var3.d, new sa((byte) 20));
                t57Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                y57 y57Var3 = (y57) arrayList.get(i6);
                if (y57Var3 != null && (message = y57Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= y57Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(y57Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(y57Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            y57 y57Var4 = (y57) arrayList4.get(i8);
            if (!this.Ib.d(y57Var4.e1())) {
                y57Var4.W2 = null;
                TLRPC.Message message3 = y57Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(y57Var4);
                this.Ib.k(y57Var4.e1(), y57Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            lt1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            y57 y57Var5 = (y57) lt1Var.Q.get(i9);
            if (y57Var5.z2() && (t57Var = (t57) ej6Var.f(y57Var5.c1())) != null) {
                ArrayList arrayList5 = t57Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    y57 y57Var6 = (y57) arrayList5.get(size3);
                    if (y57Var6 != y57Var5 && !this.Ib.d(y57Var6.e1())) {
                        this.D0.Q.add(i9, y57Var6);
                        this.Ib.k(y57Var6.e1(), y57Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(lt1Var.Q, new sa((byte) 21));
        y57 y57Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            lt1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            y57 y57Var8 = (y57) lt1Var2.Q.get(i10);
            if (this.ob && y57Var8 != null && i10 == 0) {
                Va(i10, y57Var8);
                i10++;
            }
            if (!this.ob && y57Var7 != null && y57Var8.X != y57Var7.X) {
                Va(i10, y57Var7);
                i10++;
            }
            ej6 ej6Var5 = this.Hb;
            int i11 = y57Var8.X;
            ArrayList arrayList6 = (ArrayList) ej6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = me4.s(this.Hb, i11);
            }
            arrayList6.add(y57Var8);
            if (this.ob && y57Var7 != null && i11 != y57Var7.X) {
                Va(i10, y57Var8);
                i10++;
            }
            if (!this.ob && i10 >= this.D0.Q.size() - 1) {
                Va(this.D0.Q.size(), y57Var8);
                i10++;
            }
            i10++;
            y57Var7 = y57Var8;
        }
        lt1Var2.P = ot6.d0(this.currentAccount).Z1();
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

    public final void S5(y57 y57Var, t57 t57Var, boolean z) {
        jm1 jm1Var;
        if (y57Var == null) {
            SparseArray[] sparseArrayArr = this.o6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        TLRPC.User user = this.f;
        TLRPC.Chat chat = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        TLRPC.ChatFull chatFull = this.r8;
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
        ij.y(this, user, chat, encryptedChat, chatFull, j, y57Var, this.o6, t57Var, c, i, null, jm1Var2, jm1Var3, this.Ca);
    }

    public final t57 S6(long j) {
        return (t57) this.P6.f(j);
    }

    public final void S8(tu0 tu0Var, String str) {
        if (ce7.s1(this.currentAccount).R2(true)) {
            tu0Var.run();
            n01.o(getParentActivity(), str, false, null);
            return;
        }
        ij.l0(getParentActivity(), this.Ca, str, true, new jn1((byte) 0, tu0Var, this, str));
    }

    public final void S9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        wza v = wza.v(this.currentAccount, false);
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
                File r0 = gl.r0(null, false);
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
                    this.n8 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
                return;
            } catch (Exception e) {
                yc4.g(e, true);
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
                if (fd2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                u98 u98Var = new u98(0, z, true, this);
                if (this.g4 == 9) {
                    u98Var.H = (byte) 1;
                    u98Var.I = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !fd2.N(chat) && this.e.slowmode_enabled) {
                        u98Var.H = (byte) 10;
                        u98Var.I = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        u98Var.H = b;
                        u98Var.I = z2;
                    }
                }
                u98Var.W = new kp9(this, (byte) 17);
                presentFragment(u98Var);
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
                            a.d();
                            intent2.putExtra("output", FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", t0));
                            intent2.addFlags(2);
                            intent2.addFlags(1);
                        } else {
                            intent2.putExtra("output", Uri.fromFile(t0));
                        }
                        intent2.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                        this.n8 = t0.getAbsolutePath();
                    }
                    startActivityForResult(intent2, 2);
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean Sb() {
        if (U7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && U7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !fd2.i(this.currentAccount, this.e, f)) {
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
        fr1Var.setTranslationX(n7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.Q9) + this.X9) - gl.M(4.0f)) + gl.M(28.0f));
        float i2 = Utilities.i(gl.y1(this.X9, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        fr1 fr1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        fr1Var2.setVisibility(i);
        float S1 = gl.S1(0.5f, 1.0f, i2);
        this.n3.setScaleX(S1);
        this.n3.setScaleY(S1);
    }

    public final void T4(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.yd.b)[i];
            float f2 = (1.0f - this.td.e) * (1.0f - this.rd.e) * f;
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
                this.m1.addView(this.f1, 3, que.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.f1.setTranslationX(n7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.D0.O) {
                TextView textView = new TextView(getParentActivity());
                this.q2 = textView;
                textView.setText(sc6.M0(2131747933, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                nrb.X(this.q2, pqb.Zc, getResourceProvider());
                this.q2.setBackground(new uw9(this.q2, this.m1, gl.M(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(gl.o());
                this.q2.setPadding(gl.M(10.0f), gl.M(2.0f), gl.M(10.0f), gl.M(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (a8()) {
                l39 l39Var = new l39(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = l39Var;
                int M = gl.M(24.0f);
                l39 l39Var2 = this.j1;
                qt1 qt1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = pqb.a;
                l39Var.setBackground(new uw9(l39Var2, qt1Var, M, themedPaint));
                this.f1.addView(this.j1, que.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new rm0((byte) 23), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                kqb resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i4 = pqb.Zc;
                pqb.v0(i4, resourceProvider);
                pqb.u0(i4);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, que.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                nrb.X(textView2, i4, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(gl.M(208.0f));
                textView2.setText(gl.T2(sc6.M0(2131752675, null)));
                linearLayout.addView(textView2, que.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                nrb.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(gl.M(208.0f));
                String str2 = tL_businessChatLink.link;
                s41[] s41VarArr = s41.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(pqb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, que.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new uw9(this.k1, this.m1, gl.M(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, que.e(-2, -2, 17));
            } else if ((this.Z9 != null && this.f != null && !this.n) || (this.s8 != null && a() != getUserConfig().e() && ((this.s8.contact_require_premium && !getUserConfig().p()) || this.s8.send_paid_messages_stars > wza.v(this.currentAccount, false).m().amount))) {
                this.h1 = new wp1(this, getParentActivity(), this.currentAccount, this.Z9, this.Ca);
                Uc();
                this.h1.setListener(new gl1(this, (byte) 0));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.g1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g1.setGravity(17);
                this.g1.addView(this.h1, que.e(-2, -2, 17));
                this.f1.addView(this.g1, que.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.s8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.h1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.h1.setSticker(this.s8.business_intro.sticker);
                }
                Tc();
            } else if (this.h == null) {
                if (this.x4 && this.g4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    qt1 qt1Var2 = this.m1;
                    av1 av1Var = this.Ca;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int M2 = gl.M(18.0f);
                    if (av1Var != null) {
                        paint = av1Var.d("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = pqb.T0("paintChatActionBackground");
                    }
                    int i5 = pqb.a;
                    linearLayout3.setBackground(new uw9(linearLayout3, qt1Var2, M2, paint));
                    linearLayout3.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
                    linearLayout3.setOrientation(1);
                    de0 de0Var = new de0(parentActivity2);
                    if (pqb.g1(av1Var)) {
                        i = pqb.Ja;
                    } else {
                        i = pqb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    km8.v(textView4, 1, 15.0f);
                    nrb.X(textView4, i, av1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(gl.M(210.0f));
                    textView4.setText(sc6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    nrb.X(textView5, i, av1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(gl.M(160.0f));
                    textView5.setText(sc6.M0(2131743668, null));
                    linearLayout3.addView(de0Var, que.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, que.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, que.r(-2, -2, 1));
                    TLRPC.Document V = ot6.d0(pdc.t0).V("🥳");
                    if (V != null) {
                        wib d = vp3.d(V.thumbs, pqb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        de0Var.o(io5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!j8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !fd2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    qt1 qt1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    n82 n82Var = new n82(parentActivity3, qt1Var3, i2, this.Ca);
                    this.n1 = n82Var;
                    this.f1.addView(n82Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(gl.T2(sc6.M0(2131749184, null)));
                    }
                } else {
                    if (j8() && this.g4 == 0) {
                        str = this.v4 ? sc6.M0(2131747949, null) : sc6.M0(2131747891, null);
                    } else if (this.g4 == 1) {
                        str = sc6.M0(2131747884, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && ce7.K2(user3)) {
                                str = sc6.M0(2131749295, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = sc6.M0(2131747916, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new xp1(this, getParentActivity(), this.currentAccount, this.Z9, this.Ca);
                        Uc();
                        this.h1.setListener(new gl1(this, (byte) 1));
                        TLRPC.UserFull userFull2 = this.s8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.h1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.h1.setSticker(this.s8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.g1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.g1.setGravity(17);
                        this.g1.addView(this.h1, que.e(-2, -2, 17));
                        this.f1.addView(this.g1, que.e(-1, -2, 17));
                        Tc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.q2 = textView6;
                    textView6.setText(str);
                    this.q2.setTextSize(1, 14.0f);
                    this.q2.setGravity(17);
                    nrb.X(this.q2, pqb.Zc, getResourceProvider());
                    this.q2.setBackground(new uw9(this.q2, this.m1, gl.M(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(gl.o());
                    this.q2.setPadding(gl.M(9.0f), gl.M(2.0f), gl.M(9.0f), gl.M(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new n82(getParentActivity(), this.m1, 0, this.Ca);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                n82 n82Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    n82Var2.setStatusText(sc6.a0(null, null, 2131751090, cec.k(user4, true)));
                } else {
                    n82Var2.setStatusText(sc6.a0(null, null, 2131751091, cec.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float T6() {
        cv1 cv1Var = this.Ba;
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
        if (!kha.D0 && !this.Jb) {
            return false;
        }
        return true;
    }

    public final void T8(tu0 tu0Var, String str) {
        if (ce7.s1(this.currentAccount).R2(false)) {
            tu0Var.run();
            getParentActivity();
            n01.p(str);
            return;
        }
        ij.l0(getParentActivity(), this.Ca, str, false, new jn1((byte) 1, tu0Var, this, str));
    }

    public final void T9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = sc6.M0(2131746010, null);
        if (fd2.p0(this.e)) {
            i = 2131746014;
        } else {
            i = 2131746015;
        }
        SpannableStringBuilder T2 = gl.T2(sc6.a0(null, null, i, fg3.s(j)));
        if (l.longValue() > 0) {
            str = sc6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        ij.f0(parentActivity, M0, T2, str, sc6.M0(2131751774, null), new hn1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Ta(int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Ta(int):void");
    }

    public final void Tb() {
        if (getParentActivity() == null) {
            return;
        }
        e31.b0(this).t(sc6.M0(2131743480, null), this.Ca).j();
    }

    public final void Tc() {
        boolean z;
        int i;
        int indexOf;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.UserFull userFull;
        if (a() != getUserConfig().e() && (userFull = this.s8) != null && userFull.business_intro != null && ((!userFull.contact_require_premium || getUserConfig().p()) && this.s8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.g1 != null) {
            if (z && this.i1 == null) {
                yp1 yp1Var = new yp1(this, getResourceProvider(), getParentActivity());
                this.i1 = yp1Var;
                g1f.b(yp1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new nl1(this, (byte) 14));
            }
            yp1 yp1Var2 = this.i1;
            if (yp1Var2 != null) {
                if (!z) {
                    yp1Var2.setVisibility(8);
                    return;
                }
                yp1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.s8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.s8.business_intro.title)) {
                    i = 2131749247;
                } else {
                    i = 2131749248;
                }
                String a0 = sc6.a0(null, null, i, cec.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    mu8 mu8Var = new mu8(a0.substring(indexOf2, indexOf));
                    if (mu8Var.c != -1) {
                        mu8Var.c = -1;
                        mu8Var.invalidateSelf();
                    }
                    mu8Var.a(503316480);
                    mu8Var.setBounds(0, 0, mu8Var.getIntrinsicWidth(), gl.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(mu8Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(jh5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, que.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    public final boolean U4() {
        boolean z;
        TLRPC.ChatFull chatFull = this.r8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gl.u1(getParentActivity().getCurrentFocus());
            o56.o1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int U6(y57 y57Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        ec2 ec2Var = this.J9;
        if (ec2Var == null) {
            ec2 ec2Var2 = new ec2(getParentActivity(), this.currentAccount, true, this.ab, this.Ca);
            this.J9 = ec2Var2;
            ec2Var = ec2Var2;
        }
        if (this.e == null && !cec.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ec2Var.f6 = z2;
        ec2 ec2Var3 = this.J9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        ec2Var3.h6 = z3;
        if (i == 3 && this.nb) {
            z4 = true;
        } else {
            z4 = false;
        }
        ec2Var3.i6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        ec2Var3.j6 = z5;
        if (fd2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        ec2Var3.k6 = z6;
        this.J9.W6 = R7();
        this.J9.X6 = e8();
        this.J9.Y6 = d8();
        return this.J9.q0(y57Var, (t57) this.P6.f(y57Var.c1()), z);
    }

    public final boolean U7() {
        if (!fd2.c0(this.e) || this.x4) {
            if (fd2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void U8(java.lang.String r9, defpackage.y57 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.U8(java.lang.String, y57, boolean):void");
    }

    public final void U9(long j, long j2) {
        wza.v(this.currentAccount, false).z(j, j2, new um1(this, j, j2, (byte) 0));
    }

    public final boolean Ua(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
        if (this.x8 != 0 && !tL_inlineButtonTypeSwitchInline.same_peer && this.parentLayout != null) {
            String str = "@" + this.f.username + " " + tL_inlineButtonTypeSwitchInline.query;
            if (this.x8 == this.l6) {
                this.x8 = 0L;
                this.a0.setFieldText(str);
                return true;
            }
            getMediaDataController().U1(this.x8, 0L, str, null, null, null, null, 0L, false, false, null);
            if (this.parentLayout.getFragmentStack().size() > 1) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if ((eVar instanceof cv1) && ((cv1) eVar).l6 == this.x8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = fg3.B(this.x8);
                long j = this.x8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = fg3.D(j);
                    long j2 = this.x8;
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

    public final void Ub(ec2 ec2Var) {
        if (getParentActivity() != null && ec2Var != null && ec2Var.M9 != null && ec2Var.getPrimaryMessageObject() != null && ec2Var.getPrimaryMessageObject().k != null && ec2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().Y3.getBoolean("bizbothint", false)) {
            getMessagesController().Y3.edit().putBoolean("bizbothint", true).apply();
            if (!this.Gb) {
                this.Gb = true;
                if (this.O1 != null) {
                    return;
                }
                jh5 jh5Var = new jh5(getParentActivity(), 3);
                jh5Var.q(true);
                jh5Var.L = Layout.Alignment.ALIGN_NORMAL;
                jh5Var.d = -1L;
                jh5Var.U = true;
                jh5Var.e = true;
                jh5Var.j(true);
                jh5Var.r(8.0f);
                this.O1 = jh5Var;
                jh5Var.u(gl.T2(sc6.M0(2131748344, null)));
                this.O1.l(this.L);
                jh5 jh5Var2 = this.O1;
                jh5Var2.h = jh5.a(jh5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, que.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new lj1(this, ec2Var, (byte) 5));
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
        if (fd2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !fd2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = sc6.a0(null, null, 2131743994, fg3.s(-j2), sc6.E(j, ','));
                } else {
                    a0 = sc6.a0(null, null, 2131743977, fg3.s(-j2));
                }
                SpannableStringBuilder R2 = gl.R2(b2b.T0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = sc6.M0(2131748218, null);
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
                                cv1Var.I9(j3);
                                return;
                            default:
                                cv1Var.J9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.h1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            TLRPC.UserFull userFull = this.s8;
            if (userFull != null) {
                if (userFull.contact_require_premium) {
                    fa2 fa2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().M3()) {
                        i = 2131748327;
                    } else {
                        i = 2131748328;
                    }
                    fa2Var.b(z2, false, gl.T2(sc6.a0(null, null, i, fg3.s(this.l6))), sc6.M0(2131748284, null), new x00((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    fa2 fa2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fa2Var2.b(z, false, gl.R2(b2b.T0(sc6.a0(null, null, 2131748326, fg3.s(this.l6), sc6.E(this.s8.send_paid_messages_stars, ',')), 1.0f, null)), sc6.M0(2131748218, null), new View.OnClickListener(this) {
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
                                    cv1Var.I9(j32);
                                    return;
                                default:
                                    cv1Var.J9(j32);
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
        ec2 ec2Var;
        at1 at1Var;
        int i;
        if (!this.Hc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof ec2) {
                        ec2Var = (ec2) childAt;
                        if (ec2Var.getMessageObject() != null && ec2Var.getMessageObject().k != null && ec2Var.getMessageObject().k.video_processing_pending) {
                            if (ec2Var.getCurrentPosition() != null) {
                                if (ec2Var.getMessageObject() != null && (ec2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = ec2Var.getCurrentPosition().l;
                                    if (ec2Var.getMessageObject().O3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            ec2Var.getLocationInWindow(iArr);
                            float timeY = ec2Var.getTimeY() + iArr[1];
                            if (timeY >= gl.M(240.0f) && timeY <= (gl.q.y - gl.M(25.0f)) - gl.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    ec2Var = null;
                    break;
                }
            }
            if (ec2Var != null) {
                this.Hc = true;
                at1 at1Var2 = new at1(this, getParentActivity());
                at1Var2.q(true);
                at1Var2.L = Layout.Alignment.ALIGN_CENTER;
                at1Var2.d = 3500L;
                at1Var2.U = true;
                at1Var2.e = true;
                at1Var2.h = gl.M(150.0f);
                at1Var2.r(8.0f);
                this.Q1 = at1Var2;
                at1Var2.u(sc6.M0(2131743245, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, que.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                ec2Var.getLocationInWindow(iArr);
                this.R1 = ec2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-at1Var.getTop()) - gl.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (ec2Var.N9 / 2.0f) + (-gl.M(16.0f)) + iArr[0] + ec2Var.P9);
                this.Q1.w();
                return;
            }
            gl.r(new my(this, (byte) 11));
            gl.e3(new my(this, (byte) 11), 2000L);
        }
    }

    public final void V5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = sc6.M0(2131745614, null);
        } else if (i == 9) {
            tL_message.message = sc6.M0(2131742516, null);
        } else {
            tL_message.message = sc6.M0(2131752644, null);
        }
        tL_message.id = 0;
        y57 y57Var = new y57(this.currentAccount, tL_message, false, false);
        this.X3 = y57Var;
        y57Var.D = 10;
        y57Var.U = 1;
    }

    public final boolean V7() {
        return cec.w(this.f);
    }

    public final void V8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Ca);
    }

    public final void V9(ArrayList arrayList) {
        c4c c4cVar;
        if (arrayList != null && (c4cVar = this.g2) != null && c4cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                y57 y57Var = (y57) arrayList.get(i);
                if (y57Var != null && y57Var.D == 36) {
                    TLRPC.MessageMedia n1 = y57.n1(y57Var.k);
                    ConcurrentHashMap concurrentHashMap = h3d.a;
                    if (n1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!y57Var.U2) {
                            y57Var.U2 = true;
                            y57Var.n0(null);
                        }
                    }
                }
                if (y57Var != null && y57Var.P2() && !y57Var.O3() && y57Var.c1() != 0 && !y57Var.U2) {
                    y57Var.U2 = true;
                    y57Var.n0(null);
                }
            }
        }
    }

    public final void Va(int i, y57 y57Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = sc6.u(y57Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(y57Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        y57 y57Var2 = new y57(this.currentAccount, tL_message, false, false);
        y57Var2.D = 10;
        y57Var2.U = 1;
        y57Var2.l0 = true;
        y57Var2.m1 = r7(y57Var.X);
        this.D0.Q.add(i, y57Var2);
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
        if (this.J0 != null && Y7()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && fd2.r0(chat)) {
                i3 = pqb.Ji;
            } else {
                i3 = pqb.Fi;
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
        s76 s76Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        s76Var.setVisibility(i4);
        ur1 ur1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        ur1Var5.setScaleX(f3);
        s76 s76Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        s76Var2.setScaleX(f4);
        ur1 ur1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ur1Var6.setScaleY(f5);
        s76 s76Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        s76Var3.setScaleY(f8);
        ur1 ur1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ur1Var7.setAlpha(f6);
        s76 s76Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        s76Var4.setAlpha(f7);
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
            g8();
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
        tL_message.message = sc6.M0(2131742517, null);
        tL_message.id = 0;
        y57 y57Var = new y57(this.currentAccount, tL_message, false, false);
        this.Y3 = y57Var;
        y57Var.D = 10;
        y57Var.U = 1;
    }

    public final n7a W6() {
        ?? obj = new Object();
        int i = this.g4;
        if (i == 9) {
            obj.b = this.Ra;
        }
        if (i == 5) {
            String str = this.f4;
            int d7 = d7();
            obj.c = str;
            obj.a = d7;
        }
        return new n7a(obj);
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
            intent.putExtra("sms_body", uv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void W9() {
        this.R4 = true;
        if (this.E6) {
            rg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new n30(messagesStorage, c(), this.l6, new en1(this, (byte) 1), (byte) 11));
            return;
        }
        rg7 messagesStorage2 = getMessagesStorage();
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

    public final void Wa(Bundle bundle, y57 y57Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && fd2.V(chat) && !fd2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !fd2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                ce7 messagesController = getMessagesController();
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
        TLRPC.Message message = y57Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = fg3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void Wb(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = sc6.M0(2131752686, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752687, null);
        alertDialog$Builder.j(sc6.M0(2131751363, null), new sd(runnable, (byte) 5));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, getResourceProvider());
        }
    }

    public final void Wc() {
        y57 y57Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                yq1 yq1Var = this.A0;
                if (yq1Var != null) {
                    int childCount = yq1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof ec2) {
                            y57Var = ((ec2) childAt).getMessageObject();
                        } else {
                            y57Var = null;
                        }
                        if (y57Var != null && y57Var.e1() < 0) {
                            long j = y57Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.z();
                return;
            }
            y57 y57Var2 = SecretMediaViewer.d().g0;
            if (y57Var2 != null && !y57Var2.N3()) {
                MediaController.z();
                y57Var2.e1();
            }
        }
    }

    public final void X4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        y57 y57Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        y57 y57Var2 = this.H5;
        if (y57Var2 != null && (message = y57Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && y57Var2 != null) {
            int i = y57Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            gl.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (c67.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    pr1 pr1Var = this.a0;
                    if (pr1Var != null) {
                        pr1Var.M3 = null;
                        pr1Var.N3 = true;
                    }
                    c67 c67Var = this.x5;
                    if (c67Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = pr1Var.getFieldText();
                        y57 y57Var3 = this.F5;
                        if (y57Var3 == this.m4) {
                            y57Var = null;
                        } else {
                            y57Var = y57Var3;
                        }
                        c67Var.e(i2, null, fieldText, y57Var, this.D5, this.H5);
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

    public boolean X7() {
        if (this.m1.getKeyboardHeight() > gl.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void X8(TLRPC.ReactionCount reactionCount) {
        L5(true);
        zy9.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Ca);
    }

    public final void X9(boolean z) {
        TLRPC.Chat chat;
        if (this.Fa == null && (chat = this.e) != null && fd2.k(chat) && this.a0 != null && !fd2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.l6, false);
            this.Fa = L1;
            if (L1 != null) {
                this.a0.J2(false, z);
            }
        }
    }

    public final boolean Xa(View view, RectF rectF) {
        if (rectF != null && this.A0 != null && view != null) {
            RectF rectF2 = this.vc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void Xb(int i) {
        int i2;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            ck9.p(textPaint, gl.M(15.0f));
            int i3 = 0;
            SpannableStringBuilder T2 = gl.T2(sc6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, gl.M(120.0f), TextUtils.TruncateAt.END)));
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
                yf8 yf8Var = new yf8(b0.X(), b0.c, null, T2);
                yf8Var.c.f(i3, 24, 24, null);
                w21 b = b0.b(yf8Var, 1780);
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
            w21 b2 = b02.b(new yf8(b02.X(), b02.c, mutate, T2), 1780);
            b2.l = true;
            a21 a21Var2 = b2.e;
            a21Var2.pillStyle = true;
            a21Var2.f();
            b2.a = 1313167187;
            b2.j();
        }
    }

    public final void Xc(y57 y57Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new hb7(this, y57Var, z, (byte) 9));
    }

    public final void Y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Y4():void");
    }

    public final int Y6(defpackage.y57 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Y6(y57):int");
    }

    public final boolean Y7() {
        if (fd2.V(this.e) && !j8() && this.g4 == 0 && getMessagesController().E3()) {
            return true;
        }
        return false;
    }

    public final void Y8(ec2 ec2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        gv5 L = gv5.L(this, ec2Var);
        ww9 ww9Var = new ww9(getParentActivity(), this.Ca);
        L.p = new fm1(ww9Var, (byte) 0);
        if (z && getMessagesController().l4.v0.f) {
            L.b(2131231281, sc6.M0(2131742640, null), new jl1(this, str, (byte) 4), false);
        }
        L.b(2131232111, sc6.M0(2131742795, null), new om1(this, ww9Var, str, (byte) 1), false);
        if (z) {
            L.b(2131232362, sc6.M0(2131742586, null), new jl1(this, str, (byte) 5), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new lj1(this, userArr, (byte) 6));
            } else {
                L.p(13, -1, sc6.M0(2131742841, null));
            }
        }
        ww9Var.e(L);
        ww9Var.f(ec2Var, characterStyle, null, false);
        showDialog(ww9Var);
    }

    public final void Y9(y57 y57Var, boolean z, boolean z2) {
        if (y57Var != null && y57Var.q4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = y57Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Ya() {
        int i;
        this.V4.clear();
        this.X4.clear();
        this.Z4 = 0;
        this.d5 = 0;
        this.e5 = 0;
        fd(0, true);
        ot6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.r8;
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
            boolean n0 = fd2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (fd2.N(chat2)) {
                    bd5 bd5Var = new bd5(a());
                    bd5Var.m0 = this;
                    presentFragment(bd5Var);
                    return;
                }
                return;
            } else if (fd2.w(1, chat2)) {
                yh1 yh1Var = new yh1(a());
                yh1Var.m0 = this;
                presentFragment(yh1Var);
                return;
            } else {
                return;
            }
        }
        this.za = new xe2(this, this.Ca);
        this.A0.setOnInterceptTouchListener(new rm0((byte) 24));
        Hb(this.m1, false);
        showDialog(this.za, new ml1(this, (byte) 1));
    }

    public final void Yc(y57 y57Var, boolean z) {
        y57 y57Var2;
        if (this.D0 != null && this.fragmentView != null) {
            t57 t57Var = (t57) this.P6.f(y57Var.c1());
            if (t57Var != null) {
                ArrayList arrayList = t57Var.d;
                ar1 ar1Var = this.B0;
                if (ar1Var != null) {
                    ar1Var.U(t57Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((y57) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((y57) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            y57 y57Var3 = (y57) this.G6[0].get(y57Var.e1());
            if (z) {
                y57Var.M1 = true;
                y57Var.H = true;
            }
            if (this.D0.O) {
                ej6 ej6Var = this.Ib;
                if (ej6Var != null) {
                    y57Var2 = (y57) ej6Var.f(y57Var.e1());
                } else {
                    y57Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(y57Var2);
                if (y57Var2 != null && z) {
                    y57Var2.M1 = true;
                    y57Var2.H = true;
                }
                if (indexOf >= 0) {
                    lt1 lt1Var = this.D0;
                    lt1Var.g(lt1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(y57Var3);
            if (indexOf2 >= 0) {
                lt1 lt1Var2 = this.D0;
                lt1Var2.g(lt1Var2.K + indexOf2);
            }
        }
    }

    public final void Z4(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        dd2 dd2Var = this.o8;
        if (dd2Var != null && (((str = this.y8) != null || this.z8) && this.f6)) {
            pnc.l(this.e, str, this.q8, Boolean.valueOf(!dd2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.y8 = null;
            this.z8 = false;
            return;
        }
        if (this.y8 != null && z && (chatFull = this.r8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            ks2.v(null, 2131748659, e31.b0(this), 2131624080, 36);
            this.y8 = null;
        }
        this.p8 = !this.f6;
    }

    public final bg8 Z5(View view, ni1 ni1Var) {
        ll0 ll0Var;
        m05 m05Var;
        bl0 k;
        foa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        o05 o05Var = this.K;
        if (o05Var != null) {
            o05 o05Var2 = this.J;
            if (o05Var2 == null) {
                o05Var2 = o05Var;
            }
            m05 m05Var2 = new m05(o05Var2, o05Var);
            ll0Var = new ll0(m05Var2, m05Var2, m05Var2);
            ll0Var.k = true;
            ll0Var.j = R6();
            plc plcVar = this.l1;
            cv1 cv1Var = this.Ba;
            if (cv1Var == null) {
                cv1Var = this;
            }
            qt1 qt1Var = cv1Var.m1;
            ll0Var.h = plcVar;
            ll0Var.i = qt1Var;
            ll0Var.g = this.F;
            m05Var = m05Var2;
        } else {
            ll0Var = this.M;
            m05Var = null;
        }
        ll0 ll0Var2 = ll0Var;
        if (ll0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = awd.k(this.Ca);
        }
        return new bg8(getParentActivity(), view, ni1Var, simpleMenuOverlay, ll0Var2, m05Var, k, this.x, this.Ca);
    }

    public final boolean Z7() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        ce7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.s8;
        messagesController.getClass();
        return ce7.Q2(userFull);
    }

    public final void Z8(Object[] objArr, i7b i7bVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                e31 e31Var = new e31(i7bVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744493;
                } else {
                    i = 2131744494;
                }
                w21 q = e31Var.q(document, sc6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final eq1 Z9(ec2 ec2Var, CharacterStyle characterStyle) {
        m01 m01Var = this.qc;
        if (m01Var != null) {
            m01Var.a(true);
            this.qc = null;
        }
        if (characterStyle != null && ec2Var != null && ec2Var.getMessageObject() != null) {
            eq1 eq1Var = new eq1(this, ec2Var.getMessageObject().e1(), characterStyle, ec2Var, (byte) 0);
            this.qc = eq1Var;
            return eq1Var;
        }
        this.qc = null;
        return null;
    }

    public final void Za(y57 y57Var) {
        if (y57Var == this.Cc) {
            this.Cc = null;
            yd(true);
            return;
        }
        zd7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(y57Var);
        }
    }

    public final void Zb(boolean r31, defpackage.y57 r32, defpackage.y57 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.ru1 r38, boolean r39, long r40, defpackage.i87 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Zb(boolean, y57, y57, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, ru1, boolean, long, i87, boolean):void");
    }

    public final void Zc() {
        m8 m8Var;
        int i;
        if (this.h != null) {
            return;
        }
        yq1 yq1Var = this.A0;
        hr1 hr1Var = this.X1;
        if ((hr1Var != null && hr1Var.K) || ((m8Var = this.h9) != null && m8Var.isShowing())) {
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
        if (this.N1 == null && fd2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            tr1 tr1Var = this.d1;
            if (tr1Var == null || tr1Var.getVisibility() != 0) {
                lh5 lh5Var = lh5.n;
                if (lh5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        lh5Var.b();
                        jh5 jh5Var = new jh5(getParentActivity(), 3);
                        this.N1 = jh5Var;
                        jh5Var.j(true);
                        this.N1.q(true);
                        jh5 jh5Var2 = this.N1;
                        jh5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        jh5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new gm(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new qac(gl.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(gl.H2(sc6.M0(2131749188, null), spannableStringBuilder, "%s"));
                        jh5 jh5Var3 = this.N1;
                        jh5Var3.h = jh5.a(jh5Var3.getText(), this.N1.getTextPaint());
                        jh5 jh5Var4 = this.N1;
                        jh5Var4.d = -1L;
                        jh5Var4.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
                        this.N1.l(this.L);
                        gl.e3(new my(this, (byte) 6), 300L);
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
            this.b1.addView(this.M2, que.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new nl1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(pqb.L0(false));
            jg8 jg8Var = new jg8(getParentActivity(), this.Ca);
            this.O2 = jg8Var;
            this.M2.addView(jg8Var, que.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(pqb.We));
            this.U2.setTypeface(gl.o());
            this.M2.addView(this.U2, que.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                bv1 bv1Var = new bv1(this, getParentActivity());
                bv1[] bv1VarArr = this.R2;
                bv1VarArr[i] = bv1Var;
                bv1Var.setTextSize(14);
                nrb.W(bv1VarArr[i], pqb.We, getResourceProvider());
                bv1VarArr[i].setTypeface(gl.o());
                this.M2.addView(bv1VarArr[i], que.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                ps1 ps1Var = new ps1((byte) 0, getParentActivity(), this);
                qoa[] qoaVarArr = this.S2;
                qoaVarArr[i] = ps1Var;
                ps1Var.setTextSize(14);
                nrb.W(qoaVarArr[i], pqb.Xe, getResourceProvider());
                this.M2.addView(qoaVarArr[i], que.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                qu1 qu1Var = new qu1(this, getParentActivity());
                qu1[] qu1VarArr = this.T2;
                qu1VarArr[i] = qu1Var;
                this.M2.addView(qu1Var, que.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                qs1 qs1Var = new qs1(getParentActivity());
                de0[] de0VarArr = this.Q2;
                de0VarArr[i] = qs1Var;
                qs1Var.setBlurAllowed(true);
                de0VarArr[i].setRoundRadius(gl.M(2.0f));
                this.M2.addView(de0VarArr[i], que.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    bv1VarArr[i].setVisibility(4);
                    qu1VarArr[i].setVisibility(4);
                    qoaVarArr[i].setVisibility(4);
                    de0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232305);
            ImageView imageView2 = this.a3;
            int i2 = pqb.Ue;
            kqb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(sc6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = pqb.x7;
            nrb.R(imageView4, pqb.f0(getThemedColor(i3) & 436207615, 1, -1), null, nrb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, que.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new nl1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231990);
            nrb.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(sc6.M0(2131751998, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Ca);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(gl.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(pqb.Ve));
            this.M2.addView(this.Z2, que.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            nrb.R(this.Y2, pqb.f0(getThemedColor(i3) & 436207615, 1, gl.M(14.0f)), null, nrb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, que.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new nl1(this, (byte) 13));
            ed(false);
        }
    }

    public final int a7() {
        vl5 vl5Var = this.parentLayout;
        int i = 0;
        if (vl5Var == null || vl5Var.getFragmentStack() == null) {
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

    public final boolean a8() {
        int i = this.g4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void a9(int i) {
        vl5 vl5Var = this.parentLayout;
        if (vl5Var == null) {
            return;
        }
        e backgroundFragment = vl5Var.getBackgroundFragment();
        if (backgroundFragment instanceof cv1) {
            cv1 cv1Var = (cv1) backgroundFragment;
            if (cv1Var.a() == this.l6) {
                finishFragment();
                cv1Var.I(i, 0, 0, 0, true, true);
                return;
            }
        }
        presentFragment(fa(i, this.l6));
    }

    public final void aa(y57 y57Var) {
        if (y57Var != null && y57Var.q4() && !y57Var.u0) {
            y57Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = y57Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void ab(y57 y57Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(y57Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            lt1 lt1Var = this.D0;
            if (lt1Var != null && !lt1Var.O) {
                lt1Var.s(lt1Var.K + indexOf);
            }
        }
    }

    public final void ac(boolean z, y57 y57Var, ArrayList arrayList, TLRPC.WebPage webPage, boolean z2, int i, ru1 ru1Var, boolean z3, long j, boolean z4) {
        Zb(z, y57Var, null, arrayList, webPage, z2, i, ru1Var, z3, j, null, z4);
    }

    public final void ad(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((y57) arrayList.get(i), false, z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.og));
        hashSet.add(Integer.valueOf(pqb.K5));
        hashSet.add(Integer.valueOf(pqb.A5));
        hashSet.add(Integer.valueOf(pqb.q5));
        hashSet.add(Integer.valueOf(pqb.i5));
        hashSet.add(Integer.valueOf(pqb.h5));
        hashSet.add(Integer.valueOf(pqb.X9));
        hashSet.add(Integer.valueOf(pqb.da));
        hashSet.add(Integer.valueOf(pqb.oa));
        hashSet.add(Integer.valueOf(pqb.ia));
        hashSet.add(Integer.valueOf(pqb.na));
        hashSet.add(Integer.valueOf(pqb.ma));
        hashSet.add(Integer.valueOf(pqb.la));
        hashSet.add(Integer.valueOf(pqb.ka));
        hashSet.add(Integer.valueOf(pqb.ja));
        hashSet.add(Integer.valueOf(pqb.cd));
        hashSet.add(Integer.valueOf(pqb.gg));
        hashSet.add(Integer.valueOf(pqb.ae));
        hashSet.add(Integer.valueOf(pqb.Zd));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.yf));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.uf));
        hashSet.add(Integer.valueOf(pqb.wf));
        hashSet.add(Integer.valueOf(pqb.vf));
        hashSet.add(Integer.valueOf(pqb.Je));
        hashSet.add(Integer.valueOf(pqb.kg));
        hashSet.add(Integer.valueOf(pqb.Ol));
        hashSet.add(Integer.valueOf(pqb.nf));
        hashSet.add(Integer.valueOf(pqb.Ve));
        hashSet.add(Integer.valueOf(pqb.t7));
        hashSet.add(Integer.valueOf(pqb.w7));
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.zf));
        hashSet.add(Integer.valueOf(pqb.Sf));
        hashSet.add(Integer.valueOf(pqb.ag));
        hashSet.add(Integer.valueOf(pqb.Se));
        hashSet.add(Integer.valueOf(pqb.Tf));
        hashSet.add(Integer.valueOf(pqb.Pe));
        hashSet.add(Integer.valueOf(pqb.Ne));
        hashSet.add(Integer.valueOf(pqb.Le));
        hashSet.add(Integer.valueOf(pqb.Ke));
        hashSet.add(Integer.valueOf(pqb.v9));
        hashSet.add(Integer.valueOf(pqb.u9));
        hashSet.add(Integer.valueOf(pqb.q9));
        hashSet.add(Integer.valueOf(pqb.p9));
        hashSet.add(Integer.valueOf(pqb.o9));
        hashSet.add(Integer.valueOf(pqb.k9));
        hashSet.add(Integer.valueOf(pqb.m9));
        hashSet.add(Integer.valueOf(pqb.i9));
        hashSet.add(Integer.valueOf(pqb.j9));
        hashSet.add(Integer.valueOf(pqb.a9));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.U8));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.Ib));
        hashSet.add(Integer.valueOf(pqb.od));
        hashSet.add(Integer.valueOf(pqb.Ob));
        hashSet.add(Integer.valueOf(pqb.Bd));
        hashSet.add(Integer.valueOf(pqb.ha));
        hashSet.add(Integer.valueOf(pqb.ga));
        hashSet.add(Integer.valueOf(pqb.fa));
        hashSet.add(Integer.valueOf(pqb.ea));
        hashSet.add(Integer.valueOf(pqb.Gc));
        hashSet.add(Integer.valueOf(pqb.hf));
        hashSet.add(Integer.valueOf(pqb.Ic));
        hashSet.add(Integer.valueOf(pqb.Hc));
        hashSet.add(Integer.valueOf(pqb.kf));
        hashSet.add(Integer.valueOf(pqb.jf));
        hashSet.add(Integer.valueOf(pqb.md));
        hashSet.add(Integer.valueOf(pqb.af));
        hashSet.add(Integer.valueOf(pqb.ld));
        hashSet.add(Integer.valueOf(pqb.Ze));
        hashSet.add(Integer.valueOf(pqb.Hb));
        hashSet.add(Integer.valueOf(pqb.Fc));
        hashSet.add(Integer.valueOf(pqb.Gb));
        hashSet.add(Integer.valueOf(pqb.Ec));
        hashSet.add(Integer.valueOf(pqb.Ld));
        hashSet.add(Integer.valueOf(pqb.Rb));
        hashSet.add(Integer.valueOf(pqb.Ce));
        hashSet.add(Integer.valueOf(pqb.Be));
        hashSet.add(Integer.valueOf(pqb.Cc));
        hashSet.add(Integer.valueOf(pqb.Ae));
        hashSet.add(Integer.valueOf(pqb.Bc));
        hashSet.add(Integer.valueOf(pqb.ze));
        hashSet.add(Integer.valueOf(pqb.Ac));
        hashSet.add(Integer.valueOf(pqb.ye));
        hashSet.add(Integer.valueOf(pqb.zc));
        hashSet.add(Integer.valueOf(pqb.xe));
        hashSet.add(Integer.valueOf(pqb.yc));
        hashSet.add(Integer.valueOf(pqb.we));
        hashSet.add(Integer.valueOf(pqb.xc));
        hashSet.add(Integer.valueOf(pqb.ve));
        hashSet.add(Integer.valueOf(pqb.wc));
        hashSet.add(Integer.valueOf(pqb.ue));
        hashSet.add(Integer.valueOf(pqb.vc));
        hashSet.add(Integer.valueOf(pqb.te));
        hashSet.add(Integer.valueOf(pqb.uc));
        hashSet.add(Integer.valueOf(pqb.se));
        hashSet.add(Integer.valueOf(pqb.tc));
        hashSet.add(Integer.valueOf(pqb.re));
        hashSet.add(Integer.valueOf(pqb.sc));
        hashSet.add(Integer.valueOf(pqb.qe));
        hashSet.add(Integer.valueOf(pqb.rc));
        hashSet.add(Integer.valueOf(pqb.pe));
        hashSet.add(Integer.valueOf(pqb.qc));
        hashSet.add(Integer.valueOf(pqb.me));
        hashSet.add(Integer.valueOf(pqb.oe));
        hashSet.add(Integer.valueOf(pqb.ne));
        hashSet.add(Integer.valueOf(pqb.le));
        hashSet.add(Integer.valueOf(pqb.mc));
        hashSet.add(Integer.valueOf(pqb.ke));
        hashSet.add(Integer.valueOf(pqb.lc));
        hashSet.add(Integer.valueOf(pqb.je));
        hashSet.add(Integer.valueOf(pqb.kc));
        hashSet.add(Integer.valueOf(pqb.ie));
        hashSet.add(Integer.valueOf(pqb.dc));
        hashSet.add(Integer.valueOf(pqb.cc));
        hashSet.add(Integer.valueOf(pqb.he));
        hashSet.add(Integer.valueOf(pqb.ge));
        hashSet.add(Integer.valueOf(pqb.ec));
        hashSet.add(Integer.valueOf(pqb.gc));
        hashSet.add(Integer.valueOf(pqb.fc));
        hashSet.add(Integer.valueOf(pqb.de));
        hashSet.add(Integer.valueOf(pqb.ce));
        hashSet.add(Integer.valueOf(pqb.fe));
        hashSet.add(Integer.valueOf(pqb.jc));
        hashSet.add(Integer.valueOf(pqb.ee));
        hashSet.add(Integer.valueOf(pqb.be));
        hashSet.add(Integer.valueOf(pqb.ic));
        hashSet.add(Integer.valueOf(pqb.hc));
        hashSet.add(Integer.valueOf(pqb.Yd));
        hashSet.add(Integer.valueOf(pqb.Xd));
        hashSet.add(Integer.valueOf(pqb.Yb));
        hashSet.add(Integer.valueOf(pqb.Ud));
        hashSet.add(Integer.valueOf(pqb.Xb));
        hashSet.add(Integer.valueOf(pqb.Td));
        hashSet.add(Integer.valueOf(pqb.Sd));
        hashSet.add(Integer.valueOf(pqb.Wb));
        hashSet.add(Integer.valueOf(pqb.Rd));
        hashSet.add(Integer.valueOf(pqb.Vb));
        hashSet.add(Integer.valueOf(pqb.Qd));
        hashSet.add(Integer.valueOf(pqb.Ub));
        hashSet.add(Integer.valueOf(pqb.Pd));
        hashSet.add(Integer.valueOf(pqb.Od));
        hashSet.add(Integer.valueOf(pqb.Md));
        hashSet.add(Integer.valueOf(pqb.Id));
        hashSet.add(Integer.valueOf(pqb.Qb));
        hashSet.add(Integer.valueOf(pqb.Hd));
        hashSet.add(Integer.valueOf(pqb.Qc));
        hashSet.add(Integer.valueOf(pqb.Gd));
        hashSet.add(Integer.valueOf(pqb.Pb));
        hashSet.add(Integer.valueOf(pqb.Fd));
        hashSet.add(Integer.valueOf(pqb.nd));
        hashSet.add(Integer.valueOf(pqb.Ed));
        hashSet.add(Integer.valueOf(pqb.Dd));
        hashSet.add(Integer.valueOf(pqb.Cd));
        hashSet.add(Integer.valueOf(pqb.Ad));
        hashSet.add(Integer.valueOf(pqb.zd));
        hashSet.add(Integer.valueOf(pqb.yd));
        hashSet.add(Integer.valueOf(pqb.xd));
        hashSet.add(Integer.valueOf(pqb.wd));
        hashSet.add(Integer.valueOf(pqb.qa));
        hashSet.add(Integer.valueOf(pqb.r7));
        hashSet.add(Integer.valueOf(pqb.zb));
        hashSet.add(Integer.valueOf(pqb.vd));
        hashSet.add(Integer.valueOf(pqb.ud));
        hashSet.add(Integer.valueOf(pqb.Mb));
        hashSet.add(Integer.valueOf(pqb.td));
        hashSet.add(Integer.valueOf(pqb.sd));
        hashSet.add(Integer.valueOf(pqb.rd));
        hashSet.add(Integer.valueOf(pqb.Lb));
        hashSet.add(Integer.valueOf(pqb.Kb));
        hashSet.add(Integer.valueOf(pqb.qd));
        hashSet.add(Integer.valueOf(pqb.pd));
        hashSet.add(Integer.valueOf(pqb.Jb));
        hashSet.add(Integer.valueOf(pqb.kd));
        hashSet.add(Integer.valueOf(pqb.jd));
        hashSet.add(Integer.valueOf(pqb.Fb));
        hashSet.add(Integer.valueOf(pqb.Eb));
        hashSet.add(Integer.valueOf(pqb.Db));
        hashSet.add(Integer.valueOf(pqb.Cb));
        hashSet.add(Integer.valueOf(pqb.Bb));
        hashSet.add(Integer.valueOf(pqb.Ab));
        hashSet.add(Integer.valueOf(pqb.Yc));
        hashSet.add(Integer.valueOf(pqb.Wc));
        hashSet.add(Integer.valueOf(pqb.Vc));
        hashSet.add(Integer.valueOf(pqb.dd));
        hashSet.add(Integer.valueOf(pqb.bd));
        hashSet.add(Integer.valueOf(pqb.ad));
        hashSet.add(Integer.valueOf(pqb.sb));
        hashSet.add(Integer.valueOf(pqb.rb));
        hashSet.add(Integer.valueOf(pqb.Uc));
        hashSet.add(Integer.valueOf(pqb.ra));
        hashSet.add(Integer.valueOf(pqb.o8));
        hashSet.add(Integer.valueOf(pqb.n8));
        hashSet.add(Integer.valueOf(pqb.m8));
        hashSet.add(Integer.valueOf(pqb.l8));
        hashSet.add(Integer.valueOf(pqb.k8));
        hashSet.add(Integer.valueOf(pqb.j8));
        hashSet.add(Integer.valueOf(pqb.i8));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.gd));
        hashSet.add(Integer.valueOf(pqb.fd));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.pa));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.B8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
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
        caa d = caa.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
        d.K = W6();
        d.Q = j;
        d.R = j7();
        d.T = this.y5;
        getSendMessagesHelper().q0(d);
        if (this.g4 == 0) {
            da(false);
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
        if (this.ob) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long d1 = ((y57) arrayList.get(i3)).d1();
                if (j != d1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((y57) arrayList.remove(i2));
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
                    arrayList3.add((y57) arrayList.remove(i2));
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
            this.yd.s(4, false, false);
            this.g3.setClipToPadding(false);
            hn hnVar = new hn(getParentActivity(), true, true, true);
            this.j3 = hnVar;
            t43 t43Var = t43.h;
            hnVar.b(0.25f, 280L, t43Var);
            this.j3.setTextSize(gl.M(15.0f));
            this.j3.setTypeface(gl.o());
            nrb.U(this.j3, pqb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, que.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, que.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            hn hnVar2 = new hn(getParentActivity(), true, false, true);
            this.k3 = hnVar2;
            hnVar2.b(0.0f, 420L, t43Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(gl.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(gl.o());
            nrb.U(this.k3, pqb.o6, getResourceProvider());
            hn hnVar3 = this.k3;
            if (this.vd.f) {
                i = 2131745538;
            } else {
                i = 2131745537;
            }
            hnVar3.setText(sc6.M0(i, null));
            hn hnVar4 = this.k3;
            hnVar4.n = false;
            hnVar4.setPadding(gl.M(15.33f), 0, gl.M(15.33f), 0);
            this.k3.setOnClickListener(new nl1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, que.e(-2, -1, 117));
            hn hnVar5 = new hn(getParentActivity(), true, true, true);
            this.l3 = hnVar5;
            hnVar5.setGravity(17);
            this.l3.setTypeface(gl.o());
            nrb.U(this.l3, pqb.sf, getResourceProvider());
            this.l3.setTextSize(gl.M(15.0f));
            hn hnVar6 = this.l3;
            int i3 = pqb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = pqb.i6;
            nrb.R(hnVar6, pqb.g0(themedColor, pqb.v(themedColor2, getThemedColor(i4))), nrb.M(i3), nrb.p(i3, i4), getResourceProvider());
            hn hnVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745603;
            } else {
                i2 = 2131745586;
            }
            hnVar7.setText(sc6.M0(i2, null));
            this.l3.setOnClickListener(new nl1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, que.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!fd2.T(chat) || this.e.megagroup) && this.g4 != 7 && !fd2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232425);
                nrb.s(this.i3, pqb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = pqb.z8;
                nrb.R(imageView2, pqb.f0(getThemedColor(i5), 1, -1), null, nrb.M(i5), getResourceProvider());
                this.g3.addView(this.i3, que.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new nl1(this, (byte) 4));
                this.i3.setContentDescription(sc6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232084);
                nrb.s(this.h3, pqb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = pqb.z8;
                nrb.R(imageView4, pqb.f0(getThemedColor(i6), 1, -1), null, nrb.M(i6), getResourceProvider());
                this.g3.addView(this.h3, que.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new nl1(this, (byte) 5));
                this.h3.setContentDescription(sc6.M0(2131748811, null));
            }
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
            jf0 K6 = K6(i, false);
            if (K6 instanceof ec2) {
                ec2 ec2Var = (ec2) K6;
                f79 f79Var = ec2Var.O;
                TLRPC.MessagePeerReaction K1 = ec2Var.getMessageObject().K1();
                if (K1 != null && (f79Var.H || K1.big)) {
                    a79.d(this, null, K6, null, 0.0f, 0.0f, e79.d(K1.reaction), this.currentAccount, !K1.big ? 1 : 0);
                    a79.f();
                }
                f79Var.H = false;
                y57 y57Var = ec2Var.Q5;
                if (y57Var != null) {
                    y57Var.g5();
                }
            } else if (K6 instanceof fl1) {
                fl1 fl1Var = (fl1) K6;
                f79 f79Var2 = fl1Var.F0;
                TLRPC.MessagePeerReaction K12 = fl1Var.getMessageObject().K1();
                if (K12 != null && (f79Var2.H || K12.big)) {
                    a79.d(this, null, K6, null, 0.0f, 0.0f, e79.d(K12.reaction), this.currentAccount, !K12.big ? 1 : 0);
                    a79.f();
                }
                f79Var2.H = false;
                y57 y57Var2 = fl1Var.Q0;
                if (y57Var2 != null) {
                    y57Var2.g5();
                }
            }
        }
    }

    public final boolean ba() {
        y57 y57Var;
        km kmVar;
        y57 y57Var2;
        ImageReceiver photoImage;
        km m;
        boolean z;
        ec2 ec2Var;
        boolean z2;
        if (this.A0 != null && ((y57Var = MediaController.z().v0) == null || y57.K4(y57Var.k))) {
            jh5 jh5Var = this.I2;
            ArrayList arrayList = null;
            if (jh5Var != null && jh5Var.W && (ec2Var = this.Xb) != null) {
                ImageReceiver photoImage2 = ec2Var.getPhotoImage();
                kmVar = photoImage2.m();
                if (kmVar != null) {
                    y57Var2 = ec2Var.getMessageObject();
                    if (photoImage2.x() + ec2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.N8 = z2;
                } else {
                    y57Var2 = null;
                }
            } else {
                kmVar = null;
                y57Var2 = null;
            }
            if (y57Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof ec2) {
                        ec2 ec2Var2 = (ec2) childAt;
                        y57 messageObject = ec2Var2.getMessageObject();
                        boolean g4 = messageObject.g4();
                        if (!messageObject.f4() && !messageObject.R4() && ((y57.K4(messageObject.k) || g4) && messageObject.r0 == null && (m = (photoImage = ec2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (y57Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.N8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    y57Var2 = messageObject;
                                    kmVar = m;
                                    break;
                                }
                                y57Var2 = messageObject;
                                kmVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (y57Var2 != null && !MediaController.z().H(y57Var2)) {
                G7(true);
                if (y57Var2.g4()) {
                    boolean W = MediaController.z().W(y57Var2);
                    MediaController z3 = MediaController.z();
                    if (W) {
                        arrayList = i6(y57Var2, false);
                    }
                    z3.v0(arrayList, false);
                    return W;
                }
                kha.C(true);
                y57Var2.b0 = kmVar.n();
                y57Var2.d0 = kmVar.o();
                kmVar.stop();
                if (PhotoViewer.O0(y57Var2)) {
                    PhotoViewer.k9.L();
                }
                return MediaController.z().W(y57Var2);
            }
        }
        return false;
    }

    public final void bb(y57 y57Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(y57Var);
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
        ge7 ge7Var;
        if (this.d4 == 2 && (ge7Var = this.b4) != null) {
            String str = this.J3;
            gb6 gb6Var = ge7Var.F;
            if (!TextUtils.equals(ge7Var.y, str)) {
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
                gl.r(gb6Var);
                g8b g8bVar = ge7Var.E;
                if (g8bVar != null && g8bVar.I != 0) {
                    ConnectionsManager.getInstance(g8bVar.c).cancelRequest(g8bVar.I, true);
                    g8bVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    ge7Var.y = str;
                    ge7Var.E = new g8b(ge7Var.r, str2, trim);
                    if (z) {
                        gb6Var.run();
                    } else {
                        gl.e3(gb6Var, 1000L);
                    }
                }
                g8b g8bVar2 = ge7Var.E;
                if (g8bVar2 != null && g8bVar2.J > 0) {
                    ge7Var.f();
                }
            }
        }
    }

    public final void c6() {
        if (this.s2 == null && this.I1 == null) {
            pl4 pl4Var = new pl4(getParentActivity(), this.Ca);
            this.r2 = pl4Var;
            pl4Var.setViewType(7);
            o5b o5bVar = new o5b(getParentActivity(), this.r2, 1, null);
            this.s2 = o5bVar;
            o5bVar.setClickable(true);
            this.s2.d.setText(sc6.M0(2131747890, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            uf5 uf5Var = new uf5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = uf5Var;
            uf5Var.setOnHashtagClickListener(new il1(this, (byte) 1));
            this.I1.setOnScrollListener(new y(this, (byte) 15));
            this.I1.setVisibility(8);
            this.Z3.addView(this.I1, -1, -1);
            C5();
            A5();
        }
    }

    public final defpackage.ff8 c7(defpackage.y57 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.c7(y57, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ff8");
    }

    public final boolean c8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !b8()) {
            return true;
        }
        return false;
    }

    public final void c9(long j, boolean z, boolean z2) {
        if (!gl.D1(getParentActivity())) {
            return;
        }
        hmb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ca(y57 y57Var) {
        e eVar;
        cv1 cv1Var;
        vl5 vl5Var = this.parentLayout;
        if (vl5Var == null) {
            return;
        }
        long j = y57Var.k.action.channel_id;
        if (vl5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        vl5 vl5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof cv1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = vl5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) vl5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof cv1) {
                    ((ActionBarLayout) vl5Var2).b(indexOf, new cv1(uv6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) vl5Var2).b(indexOf, new ProfileActivity(uv6.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof m92) {
                    ((ActionBarLayout) vl5Var2).b(indexOf, new m92(uv6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof kg2) {
                    if (((kg2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) vl5Var2).b(indexOf, new kg2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            cv1Var = this;
        } else {
            cv1Var = this;
            gl.d3(new va7(cv1Var, eVar, y57Var, vl5Var2, (byte) 27));
        }
        gl.e3(new xn0(cv1Var, j, (byte) 1), 1000L);
    }

    @Override
    public final boolean canBeginSlide() {
        e3c e3cVar;
        r39 r39Var;
        uw1 uw1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((e3cVar = this.n0) == null || (e3cVar.y <= 0.0f && !e3cVar.c0)) && !this.z9 && !this.vd.f && this.L9)) {
            pr1 pr1Var = this.a0;
            if (!pr1Var.u3 && ((!pr1Var.d1 || (uw1Var = pr1Var.f1) == null || uw1Var.getVisibility() != 0) && ((!pr1Var.K0() || !pr1Var.m0.w) && !e.hasSheets(pr1Var.E3) && this.la == 0.0f && ((r39Var = this.va) == null || !r39Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb() {
        if (this.h8 == null && this.i8 == null && this.j8 == null) {
            my myVar = this.m8;
            if (myVar != null) {
                gl.r(myVar);
                this.m8 = null;
            }
            this.d8 = Integer.MAX_VALUE;
            this.f8 = false;
            this.g8 = 0L;
            this.h8 = null;
            this.i8 = null;
            this.j8 = null;
        }
    }

    public final void cc(y57 y57Var) {
        ac(true, y57Var, null, null, true, 0, null, false, 0L, true);
    }

    public final void cd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.y1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.E9 && !A7() && !this.a0.X0() && !this.nb && (!this.H3 || getMediaDataController().Z0.isEmpty())) {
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
            this.T7 = 0;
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
    public final android.view.View createView(android.content.Context r52) {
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
        O7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Fb != z) {
            this.Fb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView d6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        gl.r(this.P8);
        if (this.J8 == null) {
            sr1 sr1Var = new sr1(this, getParentActivity(), (byte) 2);
            this.J8 = sr1Var;
            sr1Var.setOutlineProvider(new dl0(this, (byte) 3));
            this.J8.setClipToOutline(true);
            this.J8.setWillNotDraw(false);
            ix ixVar = new ix(getParentActivity());
            this.L8 = ixVar;
            ixVar.setBackgroundColor(0);
            if (z) {
                this.J8.addView(this.L8, que.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.M8 = textureView;
            textureView.setOpaque(false);
            this.L8.addView(this.M8, que.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.J8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.J8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.J8, 1, new FrameLayout.LayoutParams(gl.c3(e8(), T7()), gl.c3(e8(), T7())));
        }
        this.J8.setTag(null);
        this.L8.setDrawingReady(false);
        return this.M8;
    }

    public final int d7() {
        if (this.g4 == 5) {
            return (int) this.s4;
        }
        return 0;
    }

    public final boolean d8() {
        c4c c4cVar = this.g2;
        if (c4cVar != null && c4cVar.U && c4cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void d9() {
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

    public final void da(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Ua.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((y57) arrayList.get(i)).q4()) {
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

    public final void db(boolean z) {
        y57 y57Var = this.b8;
        if (y57Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.Z7 = 0;
                this.c7 = 0;
            }
            this.V7 = 0;
            this.W7 = false;
            ab(y57Var);
            this.b8 = null;
        }
    }

    public final void dc(y57 y57Var, ru1 ru1Var) {
        ac(true, y57Var, null, null, true, 0, ru1Var, false, 0L, true);
    }

    public final void dd() {
        yz1 yz1Var = this.y1;
        tq1 tq1Var = this.w;
        if (yz1Var != null) {
            this.y1.setTranslationY((((-tq1Var.d()) - this.U.getInputBubbleHeight()) - t7(y3c.c)) - gl.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-tq1Var.d()) - gl.M(16.0f));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        y57 y57Var;
        TLRPC.MessageReplies messageReplies;
        y57 y57Var2;
        vl5 vl5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        sq1 sq1Var;
        pr1 pr1Var;
        TLRPC.Chat chat;
        hu3 editField;
        boolean z2;
        boolean z3;
        i7b i7bVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        pr1 pr1Var2;
        cv1 cv1Var = this;
        if (i == ep7.C) {
            cv1Var.t6(objArr);
            return;
        }
        if (i == ep7.m4) {
            yq1 yq1Var = cv1Var.A0;
            if (yq1Var != null) {
                yq1Var.k1();
            }
            r12 r12Var = cv1Var.ka;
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
            if (i == ep7.H) {
                if (((Integer) objArr[0]).intValue() == cv1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        cv1Var.finishFragment();
                        i5.b(cv1Var.currentAccount);
                    }
                }
            } else if (i == ep7.u3) {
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
                        if ((dialog instanceof i7b) && (tL_messages_stickerSet = (i7bVar = (i7b) dialog).M1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            i7bVar.M1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (i7bVar.n1 != null) {
                                i7bVar.W0();
                                i7bVar.U0();
                                i7bVar.n1.f();
                            }
                            i7bVar.T0();
                            ot6.d0(i7bVar.a).s1(i7bVar.M1);
                            i7bVar.E0();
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
                                    e31 e31Var = new e31(i7bVar.c, cv1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744493;
                                    } else {
                                        i3 = 2131744494;
                                    }
                                    w21 q = e31Var.q(document, sc6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final i7b i7bVar2 = new i7b(cv1Var.getParentActivity(), cv1Var, tL_inputStickerSetID, null, cv1Var.a0, cv1Var.Ca);
                            final boolean z6 = z3;
                            cv1Var = this;
                            i7bVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    cv1.this.Z8(objArr, i7bVar2, z6, stickerSet2);
                                }
                            });
                            cv1Var.showDialog(i7bVar2);
                        }
                    }
                }
            } else if (i == ep7.l4) {
                yq1 yq1Var2 = cv1Var.A0;
                if (yq1Var2 != null) {
                    yq1Var2.k1();
                }
                TextView textView = cv1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    qoa qoaVar = cv1Var.S2[i5];
                    if (qoaVar != null) {
                        qoaVar.invalidate();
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
            } else if (i == ep7.T1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == ep7.g1) {
                Long l = (Long) objArr[0];
                if (cv1Var.r8 != null && (chat = cv1Var.e) != null && chat.id == l.longValue()) {
                    cv1Var.r8.online_count = ((Integer) objArr[1]).intValue();
                    sq1 sq1Var2 = cv1Var.p1;
                    if (sq1Var2 != null) {
                        sq1Var2.m();
                        cv1Var.p1.n(false);
                    }
                }
            } else if (i == ep7.F) {
                if (((Long) objArr[0]).longValue() == cv1Var.l6 && (pr1Var = cv1Var.a0) != null) {
                    pr1Var.J2(false, true);
                }
            } else if (i == ep7.k3) {
                pr1 pr1Var4 = cv1Var.a0;
                if (pr1Var4 != null) {
                    pr1Var4.K2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = ce7.s5;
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
                if (!cv1Var.j8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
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
                    cv1Var.Z7();
                    TLRPC.Chat M02 = cv1Var.getMessagesController().M0(Long.valueOf(cv1Var.e.id));
                    if (M02 != null) {
                        cv1Var.e = M02;
                        cv1Var.Z7();
                        z = !cv1Var.j8();
                        cv1Var.Oc(false);
                        pr1 pr1Var5 = cv1Var.a0;
                        if (pr1Var5 != null) {
                            pr1Var5.M1(cv1Var.currentAccount, cv1Var.l6);
                        }
                        l34 l34Var = cv1Var.T3;
                        if (l34Var != null) {
                            l34Var.i();
                        }
                    }
                }
                TLRPC.User user = cv1Var.f;
                if (user != null && cec.w(user) && (X12 = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.f.id))) != null) {
                    cv1Var.f = X12;
                }
                if (cv1Var.g2 != null) {
                    boolean H4 = cv1Var.H4();
                    c4c c4cVar = cv1Var.g2;
                    if (c4cVar.c != H4) {
                        c4cVar.setTabsEnabled(H4);
                        if (cv1Var.n0 != null && !cv1Var.k8()) {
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
                    if (fd2.T(cv1Var.e) && !fd2.p0(cv1Var.e)) {
                        long j2 = cv1Var.e.linked_monoforum_id;
                        if (j2 != 0 && fd2.z(cv1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    r7Var.Q(70, z4);
                }
            } else if (i == 1) {
                yc4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!cv1Var.nb) {
                    if (longValue == cv1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = cv1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !cv1Var.isPaused && LaunchActivity.S() == cv1Var && cv1Var.x5 == null && !arrayList.isEmpty() && ((y57) arrayList.get(0)).e1() < 0) {
                                int e1 = ((y57) arrayList.get(0)).e1();
                                if (((y57) arrayList.get(0)).k != null && ((y57) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                cv1Var.za(e1, z5);
                            }
                            yc4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !cv1Var.nd && cv1Var.f != null && cv1Var.a() != cv1Var.getUserConfig().e() && (Y1 = cv1Var.getMessagesController().Y1(cv1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    y57 y57Var3 = (y57) arrayList.get(i4);
                                    if (y57Var3.e1() > 0 && !y57Var3.N3() && !y57Var3.q4()) {
                                        cv1Var.nd = true;
                                        cv1Var.getMessagesController().f3(cv1Var.f, cv1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            cv1Var.Qa(arrayList, true);
                        }
                    } else if (fd2.T(cv1Var.e) && !cv1Var.e.megagroup && (chatFull = cv1Var.r8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            y57 y57Var4 = (y57) arrayList.get(i9);
                            if (y57Var4.d4()) {
                                cv1Var.N6.put(y57Var4.e1(), y57Var4);
                            }
                        }
                        cv1Var.H5();
                    }
                    yc4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == ep7.E) {
                cv1Var.X9(true);
            } else if (i == ep7.D) {
                cv1Var.y4();
            } else if (i == ep7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == cv1Var.l6) {
                        cv1Var.finishFragment();
                    }
                } else if (gl.P1() && (vl5Var = cv1Var.parentLayout) != null && vl5Var.getFragmentStack().size() > 1) {
                    cv1Var.finishFragment();
                } else {
                    cv1Var.removeSelfFromStack(true);
                }
            } else if (i == ep7.t) {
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
                int i10 = ep7.A;
                SparseArray[] sparseArrayArr = cv1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = cv1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (y57Var2 = (y57) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && y57Var2.x2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (cv1Var.I5) {
                            vl1 vl1Var = cv1Var.D4;
                            if (vl1Var != null) {
                                gl.r(vl1Var);
                                cv1Var.D4 = null;
                            }
                            y57Var2.k.replies.read_max_id = intValue3;
                        } else {
                            vl1 vl1Var2 = new vl1(cv1Var, y57Var2, intValue3);
                            cv1Var.D4 = vl1Var2;
                            gl.e3(vl1Var2, 500L);
                        }
                    }
                } else if (i == ep7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = cv1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (y57Var = (y57) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = y57Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = cv1Var.getMessagesController().y1(fd2.M(cv1Var.e, cv1Var.getMessagesController().N0(cv1Var.e.id), false));
                            int size3 = y57Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (y57.B1(y57Var.k.replies.recent_repliers.get(i11)) == y57.B1(y1)) {
                                    y57Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            y57Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = y57Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = ep7.z;
                    int i13 = ep7.y;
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
                                    y57 y57Var5 = (y57) arrayList2.get(i15);
                                    int e12 = y57Var5.e1();
                                    if (!y57Var5.N3() && e12 > 0 && e12 <= cv1Var.A4) {
                                        if (!y57Var5.E4()) {
                                            break;
                                        }
                                        y57Var5.H5();
                                        lt1 lt1Var = cv1Var.D0;
                                        if (lt1Var != null) {
                                            lt1Var.H(y57Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > cv1Var.B4) {
                                cv1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    y57 y57Var6 = (y57) arrayList2.get(i16);
                                    int e13 = y57Var6.e1();
                                    if (y57Var6.N3() && e13 > 0 && e13 <= cv1Var.B4) {
                                        if (!y57Var6.E4()) {
                                            break;
                                        }
                                        y57Var6.H5();
                                        lt1 lt1Var2 = cv1Var.D0;
                                        if (lt1Var2 != null) {
                                            lt1Var2.M(y57Var6, false, false);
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
            g41Var.d2.a0(false);
            this.Y1.H();
            this.Y1.d2.e0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.za && !(dialog instanceof xw0) && super.dismissDialogOnPause(dialog)) {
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
                Ba("");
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
            Ba("");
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
            N7();
            TextView textView = new TextView(getParentActivity());
            this.Qc = textView;
            int i = pqb.Xe;
            nrb.X(textView, i, getResourceProvider());
            this.Qc.setTextSize(1, 14.0f);
            this.Qc.setGravity(17);
            this.Qc.setPadding(gl.M(16.0f), gl.M(10.0f), gl.M(16.0f), gl.M(10.0f));
            this.Qc.setText(sc6.M0(2131744993, null));
            this.b1.addView(this.Qc, que.o(-1, -2));
            this.b1.i(2, this.Qc);
            this.b1.h(this.Qc);
            this.b1.j(this.Qc, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, que.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = pqb.q7;
            nrb.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float M = gl.M(18.0f);
            int M2 = gl.M(4.0f);
            nrb.R(textView3, pqb.W(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, nrb.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(gl.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, que.e(-1, -1, 51));
            this.c2.setOnClickListener(new nl1(this, (byte) 7));
            s76 s76Var = new s76(getParentActivity(), this.Ca);
            this.i2 = s76Var;
            nrb.X(s76Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            nrb.G(this.i2, pqb.Zl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
            this.b1.addView(this.i2, que.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = pqb.Ye;
            nrb.X(textView4, i3, getResourceProvider());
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
            nrb.R(textView5, pqb.W(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, nrb.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, que.e(-1, -1, 51));
            this.a2.setOnClickListener(new nl1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            nrb.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(gl.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(sc6.M0(2131745803, null));
            nrb.R(this.d2, pqb.f0(getThemedColor(i3) & 436207615, 3, -1), null, nrb.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, que.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new nl1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231990);
            this.j2.setContentDescription(sc6.M0(2131751998, null));
            ImageView imageView2 = this.j2;
            int i4 = pqb.i6;
            nrb.R(imageView2, pqb.N(getThemedColor(i4), 0, 0), null, nrb.M(i4), getResourceProvider());
            nrb.s(this.j2, pqb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, que.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new nl1(this, (byte) 10));
        }
    }

    public final long e7() {
        if (this.g4 == 3) {
            return this.s4;
        }
        return 0L;
    }

    public final boolean e8() {
        c4c c4cVar = this.g2;
        if (c4cVar != null) {
            return c4cVar.c;
        }
        if (fd2.c0(this.e) && H4()) {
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
            bg5 a = bg5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            ce7 messagesController = getMessagesController();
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
        } else if (this.M7 != 0 && (!j8() || this.M7 == this.d8 || this.x4)) {
            int i9 = this.B7;
            if (i9 != 0) {
                this.d7 = i9;
                ce7 messagesController2 = getMessagesController();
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
                ce7 messagesController3 = getMessagesController();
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
            ce7 messagesController4 = getMessagesController();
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
            ce7 messagesController5 = getMessagesController();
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
        pr1 pr1Var = this.a0;
        boolean z = pr1Var.o3;
        if (z) {
            pr1Var.h2();
            this.S3 = true;
        }
        gl.h3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void eb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.eb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void ec(i87 i87Var) {
        Zb(true, null, null, null, null, true, 0, null, false, 0L, i87Var, true);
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
            if (objArr == null && !this.rc && !this.X2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.rc && !this.X2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.rc && !this.X2) {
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
                    this.b3.setInterpolator(t43.h);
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
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.extendActionMode(android.view.Menu):boolean");
    }

    public final void f5() {
        y57 y57Var;
        if (!this.R4 && (y57Var = this.b8) != null) {
            if (this.M6.indexOf(y57Var) >= 0) {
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
            gl.d3(jm1Var);
        }
    }

    public final void f6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                a6();
            }
            c4c c4cVar = new c4c(getParentActivity(), this, this.currentAccount, a(), H4(), getResourceProvider());
            this.g2 = c4cVar;
            c4cVar.S = new bp1(this, (byte) 2);
            c4cVar.setSideMenuBackgroundDrawable(this.L.c(c4cVar, awd.o(this.Ca), false));
            c4c c4cVar2 = this.g2;
            c4cVar2.setTopMenuBackgroundDrawable(this.L.c(c4cVar2, awd.o(this.Ca), false));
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
            this.m1.addView(this.g2, i, que.f(-1.0f, -1, 51, 0, -gl.M(5.0f), 0, 0));
            this.g2.m();
            Cd();
            hr1 hr1Var = this.X1;
            if (hr1Var != null) {
                hr1Var.bringToFront();
            }
        }
    }

    public final int f7(int i) {
        return (int) dp1.f((((this.A0.getMeasuredHeight() - this.Za) - this.Q9) - this.w.e()) - gl.M(53.0f), i, 2.0f, -gl.M(2.0f));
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
        if (i > 0 && !zArr[0] && m8Var == this.h9 && m8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = gl.m;
            int i4 = this.k9;
            if (height > 0) {
                i2 = gl.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.k9) {
                zArr[0] = true;
                int i5 = this.j9;
                this.k9 = max;
                m8Var.update(i5, max, -1, -1);
            }
        }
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
        m8 m8Var = this.h9;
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
                    y57 y57Var = (y57) arrayList.get(i);
                    if (y57Var != null && y57Var.e1() == this.F5.e1() && y57.B0(y57Var.k) == y57.B0(this.F5.k)) {
                        this.F5 = y57Var;
                        ru1 ru1Var = this.D5;
                        if (ru1Var != null) {
                            ru1Var.a(y57Var);
                        }
                        if (z) {
                            c67 c67Var = this.x5;
                            if (c67Var != null) {
                                y57 y57Var2 = this.F5;
                                t57 t57Var = this.B5;
                                if (t57Var == null) {
                                    t57Var = S6(y57Var2.c1());
                                }
                                c67Var.f(y57Var2, t57Var, this.l6, this.D5);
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
                cs1 cs1Var = new cs1(this, getParentActivity(), this, this.Ca);
                this.e2 = cs1Var;
                this.b1.addView(cs1Var, que.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int g7(y57 y57Var) {
        return f7(U6(y57Var, !TextUtils.isEmpty(this.h8))) - pb(y57Var);
    }

    public final boolean g8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && kha.c()) {
            Boolean bool = this.Ub;
            if (bool == null) {
                bool = Boolean.valueOf(l96.e(360928));
                this.Ub = bool;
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
                if (f2 <= this.Q9) {
                    W4(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.U6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.M6;
                if ((!z3 || ((this.d7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.Y6 && f2 > this.Q9 && (!arrayList.isEmpty() ? i2 != 0 : this.Tb)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.f1) == null || frameLayout.getVisibility() != 0 || this.f1.getChildCount() <= 0) {
                    if (!z && this.f7 == 0) {
                        W4(this.fragmentBeginToShow);
                    }
                    if (kha.o() != 0 && !this.pa && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable l = this.Ca.l();
                        qt1 qt1Var = this.m1;
                        if (qt1Var != null) {
                            l = qt1Var.getBackgroundImage();
                        }
                        if (l instanceof pi7) {
                            pi7 pi7Var = (pi7) l;
                            if (pi7Var.M != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    pi7Var.d();
                                    if (pi7Var.M) {
                                        pi7Var.h = 1.0f - ((pi7Var.h - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        pi7Var.d = true;
                                    }
                                }
                                pi7Var.M = z2;
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                pi7Var.L = f3;
                                pi7Var.x();
                            } else if (z2) {
                                pi7Var.x();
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
        this.oc = null;
        this.mc = 0;
        this.nc = -1;
        this.pc = null;
        this.qc = null;
        this.y1.d(false);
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
                this.v3.addListener(new bq1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void gd() {
        y57 y57Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            y57Var = (y57) this.X4.get(this.V4.get(0));
        } else {
            y57Var = null;
        }
        this.n4 = y57Var;
        if (this.x4 && y57Var != null && (message = y57Var.k) != null && (tL_forumTopic = this.r4) != null && !y57.u5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (fd2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!fd2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
    }

    @Override
    public final ql5 getBackButtonState() {
        return ql5.a;
    }

    @Override
    public final tt3 getEdgeToEdgeSupportMode() {
        return tt3.c;
    }

    @Override
    public final dd2 getGroupCall() {
        dd2 dd2Var;
        if (this.g4 == 0 && (dd2Var = this.o8) != null && (dd2Var.b instanceof TLRPC.TL_groupCall)) {
            return dd2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.M(80.0f) + U6((y57) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public kqb getResourceProvider() {
        return this.Ca;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        qoa qoaVar;
        qoa qoaVar2;
        View view;
        x24 x24Var;
        x24 x24Var2;
        x24 x24Var3;
        x24 x24Var4;
        x24 x24Var5;
        x24 x24Var6;
        x24 x24Var7;
        x24 x24Var8;
        x24 x24Var9;
        x24 x24Var10;
        x24 x24Var11;
        x24 x24Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.ya) {
            this.ya = false;
            return null;
        }
        t00 t00Var = new t00(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ee));
        arrayList.add(new prb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Fe));
        arrayList.add(new prb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ge));
        arrayList.add(new prb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.He));
        b8();
        arrayList.add(new prb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.G8));
        arrayList.add(new prb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.E8));
        arrayList.add(new prb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.F8));
        sq1 sq1Var = this.p1;
        if (sq1Var != null) {
            qoaVar = sq1Var.getTitleTextView();
        } else {
            qoaVar = null;
        }
        arrayList.add(new prb(qoaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.A8));
        sq1 sq1Var2 = this.p1;
        if (sq1Var2 != null) {
            qoaVar2 = sq1Var2.getTitleTextView();
        } else {
            qoaVar2 = null;
        }
        int i2 = pqb.B8;
        arrayList.add(new prb(qoaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        sq1 sq1Var3 = this.p1;
        if (sq1Var3 != null) {
            view = sq1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new prb(i2, view));
        arrayList.add(new prb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.C8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = pqb.D8;
        arrayList.add(new prb(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.x8));
        y47 y47Var = (y47) getThemedDrawable("drawableMsgIn");
        y47 y47Var2 = (y47) getThemedDrawable("drawableMsgInMedia");
        y47 y47Var3 = (y47) getThemedDrawable("drawableMsgInSelected");
        y47 y47Var4 = (y47) getThemedDrawable("drawableMsgInMediaSelected");
        y47 y47Var5 = (y47) getThemedDrawable("drawableMsgOut");
        y47 y47Var6 = (y47) getThemedDrawable("drawableMsgOutMedia");
        y47 y47Var7 = (y47) getThemedDrawable("drawableMsgOutSelected");
        y47 y47Var8 = (y47) getThemedDrawable("drawableMsgOutMediaSelected");
        if (y47Var != null) {
            Drawable[] drawableArr = y47Var.A;
            int i4 = pqb.ta;
            arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, drawableArr, (orb) null, i4));
            arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, y47Var2.A, (orb) null, i4));
            Drawable[] drawableArr2 = y47Var5.A;
            int i5 = pqb.tb;
            arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, drawableArr2, (orb) null, i5));
            arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, y47Var6.A, (orb) null, i5));
        }
        if (!this.Ca.p(false)) {
            arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, new Drawable[]{y47Var5, y47Var6}, (orb) null, pqb.ub));
            arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, new Drawable[]{y47Var5, y47Var6}, (orb) null, pqb.vb));
            arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, new Drawable[]{y47Var5, y47Var6}, (orb) null, pqb.wb));
        }
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, new Drawable[]{y47Var7, y47Var8}, (orb) null, pqb.Sc));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.hd));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.id));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Nd));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Tb));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Vd));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Zb));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Wd));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.ac));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.bc));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.nc));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.pc));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.oc));
        arrayList.add(new prb(this.A0, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.gf));
        this.Ca.getClass();
        sr1 sr1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = pqb.Je;
        arrayList.add(new prb(sr1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (orb) null, i6));
        arrayList.add(new prb(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (orb) null, i6));
        arrayList.add(new prb(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (orb) null, pqb.Ol));
        arrayList.add(new prb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Qe));
        arrayList.add(new prb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Re));
        arrayList.add(new prb(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (orb) null, pqb.bg));
        arrayList.add(new prb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.eg));
        pr1 pr1Var = this.a0;
        int i7 = pqb.dg;
        arrayList.add(new prb(pr1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
        arrayList.add(new prb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
        arrayList.add(new prb(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (orb) null, pqb.fg));
        arrayList.add(new prb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (orb) null, pqb.Uf));
        arrayList.add(new prb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Xf));
        pr1 pr1Var2 = this.a0;
        if (pr1Var2 != null) {
            x24Var = pr1Var2.getEmojiView();
        } else {
            x24Var = null;
        }
        arrayList.add(new prb(x24Var, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Cf));
        pr1 pr1Var3 = this.a0;
        if (pr1Var3 != null) {
            x24Var2 = pr1Var3.getEmojiView();
        } else {
            x24Var2 = null;
        }
        arrayList.add(new prb(x24Var2, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Df));
        pr1 pr1Var4 = this.a0;
        if (pr1Var4 != null) {
            x24Var3 = pr1Var4.getEmojiView();
        } else {
            x24Var3 = null;
        }
        arrayList.add(new prb(x24Var3, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Ef));
        pr1 pr1Var5 = this.a0;
        if (pr1Var5 != null) {
            x24Var4 = pr1Var5.getEmojiView();
        } else {
            x24Var4 = null;
        }
        arrayList.add(new prb(x24Var4, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Gf));
        pr1 pr1Var6 = this.a0;
        if (pr1Var6 != null) {
            x24Var5 = pr1Var6.getEmojiView();
        } else {
            x24Var5 = null;
        }
        arrayList.add(new prb(x24Var5, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Hf));
        pr1 pr1Var7 = this.a0;
        if (pr1Var7 != null) {
            x24Var6 = pr1Var7.getEmojiView();
        } else {
            x24Var6 = null;
        }
        arrayList.add(new prb(x24Var6, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Jf));
        pr1 pr1Var8 = this.a0;
        if (pr1Var8 != null) {
            x24Var7 = pr1Var8.getEmojiView();
        } else {
            x24Var7 = null;
        }
        arrayList.add(new prb(x24Var7, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Kf));
        pr1 pr1Var9 = this.a0;
        if (pr1Var9 != null) {
            x24Var8 = pr1Var9.getEmojiView();
        } else {
            x24Var8 = null;
        }
        arrayList.add(new prb(x24Var8, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Of));
        pr1 pr1Var10 = this.a0;
        if (pr1Var10 != null) {
            x24Var9 = pr1Var10.getEmojiView();
        } else {
            x24Var9 = null;
        }
        arrayList.add(new prb(x24Var9, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Ff));
        pr1 pr1Var11 = this.a0;
        if (pr1Var11 != null) {
            x24Var10 = pr1Var11.getEmojiView();
        } else {
            x24Var10 = null;
        }
        arrayList.add(new prb(x24Var10, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Bf));
        pr1 pr1Var12 = this.a0;
        if (pr1Var12 != null) {
            x24Var11 = pr1Var12.getEmojiView();
        } else {
            x24Var11 = null;
        }
        arrayList.add(new prb(x24Var11, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.Mf));
        pr1 pr1Var13 = this.a0;
        if (pr1Var13 != null) {
            x24Var12 = pr1Var13.getEmojiView();
        } else {
            x24Var12 = null;
        }
        arrayList.add(new prb(x24Var12, 0, new Class[]{x24.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.If));
        pr1 pr1Var14 = this.a0;
        if (pr1Var14 != null) {
            f8c trendingStickersAlert = pr1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.S());
            }
            arrayList.add(new prb((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (orb) null, pqb.Nl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new prb(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.wj));
        }
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Pf));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Qf));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Rf));
        arrayList.add(new prb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (orb) null, pqb.v7));
        arrayList.add(new prb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (orb) null, pqb.u7));
        arrayList.add(new prb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (orb) null, pqb.A7));
        arrayList.add(new prb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (orb) null, pqb.y7));
        arrayList.add(new prb(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = pqb.We;
        arrayList.add(new prb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i9));
        ImageView imageView = this.h3;
        int i10 = pqb.z8;
        arrayList.add(new prb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i10));
        arrayList.add(new prb(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i10));
        arrayList.add(new prb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Zc));
        arrayList.add(new prb(this.A0, 131072, new Class[]{kf2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (orb) null, pqb.xf));
        b81 b81Var = this.S;
        int i11 = pqb.cd;
        arrayList.add(new prb(b81Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i11));
        arrayList.add(new prb(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i11));
        arrayList.add(new prb(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i11));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.K6));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Mc));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.lg));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.mg));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Kh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Lh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Mh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Nh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Oh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ph));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Qh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Rh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Sh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Th));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Uh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Vh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Wh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Zh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ai));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.bi));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Xh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Yh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Jc));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.tk));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.vk));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.uk));
        int i12 = pqb.wk;
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i12));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i12));
        sz1 sz1Var = this.Da;
        if (sz1Var != null) {
            arrayList.add(new prb(sz1Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i9));
            arrayList.add(new prb(sz1Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ue));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((prb) obj).n = this.Ca;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Ca.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint d = this.Ca.d(str);
        if (d != null) {
            return d;
        }
        return pqb.T0(str);
    }

    @Override
    public TLRPC.User h() {
        return this.f;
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
        if (chat != null && !fd2.v(chat)) {
            MediaController.z().O = false;
        } else if (!a.x && (((tr1Var = this.d1) == null || tr1Var.getVisibility() != 0) && (((sr1Var = this.T) == null || sr1Var.getVisibility() != 0) && ((sr1Var2 = this.g3) == null || sr1Var2.getVisibility() != 0)))) {
            MediaController.z().O = true;
        } else {
            MediaController.z().O = false;
        }
    }

    public final void h6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Ca);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(gl.M(51.0f));
            this.m1.addView(this.N3, que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final int h7(View view) {
        yc4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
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
                z.I0(false);
            }
        }
    }

    public final void ha() {
        T4(5, this.e1, true);
        T4(1, this.a0, false);
        T4(4, this.g3, true);
        T4(3, this.d1, false);
        T4(2, this.T, false);
        float f = this.td.e;
        vnf vnfVar = this.yd;
        float B = uv6.B(1.0f, f, 1.0f - ((float[]) vnfVar.b)[5], 1.0f);
        dv1 dv1Var = this.e1;
        if (dv1Var != null) {
            dv1Var.setTotalVisibilityFactor(B);
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            pr1Var.setTranslationY(gl.M(54.0f) * B);
        }
        sr1 sr1Var = this.g3;
        if (sr1Var != null) {
            sr1Var.setTranslationY(gl.M(54.0f) * B);
        }
        tr1 tr1Var = this.d1;
        if (tr1Var != null) {
            tr1Var.setTranslationY(gl.M(54.0f) * B);
        }
        sr1 sr1Var2 = this.T;
        if (sr1Var2 != null) {
            sr1Var2.setTranslationY(gl.M(54.0f) * B);
        }
        ga2 ga2Var = this.U;
        if (ga2Var != null) {
            ga2Var.setInputBubbleAlpha((int) ((1.0f - B) * 255.0f));
            this.U.setInputBubbleTranslationY(gl.M(54.0f) * B);
        }
        tr1 tr1Var2 = this.d1;
        fm0 fm0Var = this.rd;
        if (tr1Var2 != null) {
            tr1Var2.setTotalVisibilityFactor((1.0f - fm0Var.e) * ((float[]) vnfVar.b)[3]);
        }
        id2 id2Var = this.na;
        if (id2Var != null) {
            float f2 = fm0Var.e;
            if (id2Var.T != f2) {
                id2Var.T = f2;
                this.fragmentView.invalidate();
            }
        }
        B5();
    }

    public final void hb(defpackage.ec2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.hb(ec2):void");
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
                this.w3.addUpdateListener(new sl1(this, (byte) 3));
                this.w3.addListener(new bq1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                P7();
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
        y57 y57Var = this.m4;
        if (y57Var != null && y57Var.M1() == 0 && fd2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public final boolean i5(boolean z, boolean z2) {
        pr1 pr1Var = this.a0;
        if (pr1Var == null || !pr1Var.W0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
            boolean z3 = this.a0.d1;
            hd hdVar = alertDialog$Builder.a;
            if (z3) {
                hdVar.S = sc6.M0(2131751352, null);
                hdVar.U = sc6.M0(2131751353, null);
            } else {
                hdVar.S = sc6.M0(2131751349, null);
                hdVar.U = sc6.M0(2131751350, null);
            }
            alertDialog$Builder.j(sc6.M0(2131751351, null), new u41((byte) 2, this, z2));
            alertDialog$Builder.g(sc6.M0(2131751728, null), null);
            showDialog(hdVar);
            return true;
        }
        return true;
    }

    public final ArrayList i6(y57 y57Var, boolean z) {
        ArrayList t = me4.t(y57Var);
        int e1 = y57Var.e1();
        y57Var.A0();
        if (e1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                y57 y57Var2 = (y57) arrayList.get(size);
                if ((y57.B0(y57Var2.k) != this.d7 || y57.B0(y57Var.k) == this.d7) && (((this.h == null && y57Var2.e1() > e1) || (this.h != null && y57Var2.e1() < e1)) && ((y57.Q4(y57Var2.k) || y57Var2.g4()) && !y57Var2.R4() && !y57Var2.f4() && (!z || (y57Var2.k.media_unread && !y57Var2.N3()))))) {
                    t.add(y57Var2);
                }
            }
        }
        return t;
    }

    public final tu1 i7() {
        tu1 tu1Var = this.kd;
        if (tu1Var == null) {
            tu1 tu1Var2 = new tu1(this);
            this.kd = tu1Var2;
            return tu1Var2;
        }
        return tu1Var;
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
            ot6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.C8, false);
        }
    }

    public final void ia(boolean z, boolean z2) {
        if (this.S3) {
            gl.e3(new my(this, (byte) 17), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.nb) {
            gl.W2(getParentActivity(), this.classGuid);
        }
    }

    public final void ib() {
        pi7 j;
        av1 av1Var = this.Ca;
        if (av1Var != null) {
            Drawable l = av1Var.l();
            if (this.fragmentView != null) {
                l = this.m1.getBackgroundImage();
            }
            if (l instanceof m82) {
                l = ((m82) l).c(true);
            }
            if (l instanceof pi7) {
                ((pi7) l).v(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof y47) && (j = ((y47) themedDrawable).j()) != null) {
                j.v(false);
            }
        }
    }

    public final boolean ic() {
        pr1 pr1Var = this.a0;
        if (pr1Var != null && pr1Var.getVisibility() == 0) {
            SharedPreferences e1 = ce7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        pr1 pr1Var2 = this.a0;
                        if (pr1Var2 != null) {
                            pr1Var2.Z();
                            ot6.d0(pr1Var2.R).Y0(true, true, false, 0);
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
                            pr1Var3.Z();
                            ot6.d0(pr1Var3.R).Y0(true, true, false, 0);
                            py1 py1Var2 = pr1Var3.V0;
                            py1Var2.K(false, false);
                            py1Var2.P(false, false);
                            py1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232693);
                            int i = indexOfChild + 1;
                            qt1Var.addView(this.L2, i, que.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            jh5 w4 = w4(310.0f, 3, i, false);
                            this.t2 = w4;
                            w4.d = 2300L;
                            w4.u(sc6.M0(2131743913, null));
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
        if (b8()) {
            kqb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                w0 = resourceProvider.f(pqb.w8);
            } else {
                w0 = pqb.w0(null, pqb.w8, true);
            }
            if (en2.h(w0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = pqb.I.o();
        } else {
            z = this.tc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        e3c e3cVar;
        ms1 ms1Var;
        r39 r39Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((e3cVar = this.n0) != null && (e3cVar.y > 0.0f || e3cVar.c0)) || this.z9 || this.vd.f || !this.L9 || (((ms1Var = this.db) != null && ms1Var.s) || ((r39Var = this.va) != null && r39Var.a())))) {
            return false;
        }
        return true;
    }

    public final void j5() {
        if (!this.Ic) {
            this.Ic = true;
            if (!this.Jc && this.g4 == 0 && !getMessagesController().F1().b && getMessagesController().F1().c() > 2) {
                if (this.K1 != null && ce7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Jc = true;
                    ce7.e1().edit().putInt("savedhint", ce7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", ce7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && ce7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Jc = true;
                    ce7.e1().edit().putInt("savedsearchhint", ce7.e1().getInt("savedsearchhint", 0) + 1).apply();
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
            y57 y57Var = (y57) arrayList.get(i3);
            int i4 = y57Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(y57Var);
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

    public final long j7() {
        y57 y57Var;
        TLRPC.Message message;
        y57 y57Var2;
        TLRPC.Message message2;
        if (!fd2.p0(this.e) || !fd2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (y57Var2 = this.H5) != null && (message2 = y57Var2.k) != null) {
            return fg3.n(message2.saved_peer_id);
        }
        if (i == 0 && (y57Var = this.F5) != null && (message = y57Var.k) != null) {
            return fg3.n(message.saved_peer_id);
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
        tL_messages_toggleBotInAttachMenu.bot = ce7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new mo1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ja() {
        this.R4 = true;
        rt1 rt1Var = this.v9;
        gl.r(rt1Var.f0);
        rt1Var.z = false;
        jm1 jm1Var = new jm1(this, (byte) 29);
        int i = this.V7;
        if (i != 0) {
            sb(i, 0, false, this.U7 ? 1 : 0, true, 0, null, null, jm1Var);
            return;
        }
        int i2 = this.T7;
        if (i2 > 0) {
            sb(i2, 0, true, this.U7 ? 1 : 0, true, 0, null, null, jm1Var);
            return;
        }
        rb(!this.Ob, jm1Var);
        this.Ob = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void jb() {
        boolean z;
        y57 y57Var;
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
            y57Var = this.F5;
            charSequence = gl.n1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            y57Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        ot6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && gl.X0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long M5 = M5(y57Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, M5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        ot6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (y57Var != null && !y57Var.p && y57Var.j1 == null && !this.E5) {
            message = y57Var.k;
        } else {
            message = null;
        }
        ru1 ru1Var = this.D5;
        i87 i87Var = this.y5;
        if (i87Var != null) {
            suggestedPost = i87Var.c();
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
        TLRPC.ChatFull chatFull = this.r8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                gl.e3(new my(this, (byte) 4), 1000L);
            }
        }
    }

    public final void jd(boolean z) {
        String M0;
        if (this.g4 != 3 && !cec.w(this.f)) {
            sq1 sq1Var = this.p1;
            if (sq1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Ad();
                } else {
                    boolean z2 = this.v4;
                    y57 y57Var = this.m4;
                    if (z2) {
                        if (y57Var != null && y57Var.x2()) {
                            this.p1.setTitle(sc6.G(this.m4.M1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(sc6.M0(2131751953, null));
                        }
                    } else if (y57Var != null) {
                        sq1Var.setTitle(sc6.G(y57Var.M1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.M1() == 0) {
                    if (this.v4) {
                        M0 = sc6.M0(2131747949, null);
                    } else {
                        M0 = sc6.M0(2131747891, null);
                    }
                } else {
                    M0 = sc6.M0(2131751332, null);
                }
                y57 y57Var2 = this.q4;
                y57Var2.k.message = M0;
                y57Var2.v = M0;
                if (z) {
                    this.D0.M(y57Var2, true, false);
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
                caa b = caa.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = W6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = j7();
                b.T = this.y5;
                eaa.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, j7(), this.y5);
            k5 accountInstance = getAccountInstance();
            eaa.U(i, this.l6, j, j2, j7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, W6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            D4();
        }
    }

    public final void k5() {
        ec2 ec2Var;
        jh5 jh5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        jh5 jh5Var2 = this.M1;
        if (jh5Var2 != null && !jh5Var2.W && !this.Lc && this.Ic && !this.vd.f && System.currentTimeMillis() - this.Kc > 1800 && ce7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof ec2) {
                        ec2Var = (ec2) childAt;
                        f79 f79Var = ec2Var.O;
                        y57 primaryMessageObject = ec2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !f79Var.s.isEmpty()) {
                            ec2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + f79Var.c;
                            if (f >= gl.M(240.0f) && f <= (gl.q.y - gl.M(25.0f)) - gl.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    ec2Var = null;
                    break;
                }
            }
            if (ec2Var != null) {
                f79 f79Var2 = ec2Var.O;
                this.Lc = true;
                ec2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - jh5Var.getTop()) - gl.M(120.0f)) + f79Var2.c);
                this.M1.p(0.0f, (((c79) f79Var2.s.get(0)).z / 2.0f) + (-gl.M(16.0f)) + iArr[0] + f79Var2.b);
                this.M1.w();
                ce7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            gl.r(new my(this, (byte) 16));
            gl.e3(new my(this, (byte) 16), 2000L);
        }
    }

    public final void k6(ec2 ec2Var, y57 y57Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        ec2 ec2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        y57 y57Var2 = y57Var;
        final tu0 tu0Var = new tu0(this, y57Var2, characterStyle, (byte) 26);
        gv5 L = gv5.L(this, ec2Var);
        ww9 ww9Var = new ww9(getParentActivity(), this.Ca);
        L.p = new fm1(ww9Var, (byte) 0);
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
            ec2Var2 = ec2Var;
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
            String M0 = sc6.M0(i4, null);
            z4 = z;
            i = 2131232273;
            str2 = "mailto:";
            kb7 kb7Var = new kb7(this, str, characterStyle, y57Var2, ec2Var, z2, z3, tu0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            y57Var2 = y57Var2;
            z6 = z2;
            ec2Var2 = ec2Var;
            L.b(i3, M0, kb7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, sc6.M0(2131747512, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    tu0 tu0Var2 = tu0Var;
                    cv1 cv1Var = this;
                    switch (b) {
                        case 0:
                            cv1Var.S8(tu0Var2, str3);
                            return;
                        default:
                            cv1Var.T8(tu0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231932, sc6.M0(2131747510, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    tu0 tu0Var2 = tu0Var;
                    cv1 cv1Var = this;
                    switch (b) {
                        case 0:
                            cv1Var.S8(tu0Var2, str3);
                            return;
                        default:
                            cv1Var.T8(tu0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia m1 = y57.m1(y57Var2);
        if ((m1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = m1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231841, sc6.M0(2131747509, null), new hm1(this, y57Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751720;
        } else if (startsWith) {
            i2 = 2131751718;
        } else {
            i2 = 2131751719;
        }
        L.b(2131232111, sc6.M0(i2, null), new kg(this, str, y57Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232523, sc6.M0(2131742564, null), new jl1(this, str, (byte) 2), false);
        }
        ww9Var.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            ww9Var.f(ec2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof zac) {
            String d = n01.d(((zac) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            ww9Var.f(ec2Var2, characterStyle2, spannableString2, false);
        } else {
            ww9Var.f(ec2Var2, characterStyle2, null, false);
        }
        showDialog(ww9Var);
    }

    public final int k7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean k8() {
        if (c8()) {
            return getMessagesController().F1().e();
        }
        c4c c4cVar = this.g2;
        if (c4cVar == null || !c4cVar.a.f) {
            return false;
        }
        if (!fd2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!cec.w(user) || !user.bot_forum_sidebar) {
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
            ot6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.C8, false);
        }
    }

    public final void kb() {
        ec2 ec2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof kf2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                ec2Var = childAt;
                break;
            }
            if (childAt instanceof ec2) {
                ec2 ec2Var2 = (ec2) childAt;
                int min = Math.min(ec2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, ec2Var2.getTop());
                if (min > i2) {
                    ec2Var = ec2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (ec2Var != null) {
            br1 br1Var = this.C0;
            this.A0.getClass();
            br1Var.h1(RecyclerView.S(ec2Var), ec2Var.getTop() - ((int) this.Q9), false);
        }
    }

    public final void kc(y57 y57Var, CharSequence charSequence, int i) {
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
        this.V3 = y57Var;
        this.W3 = i;
    }

    public final void kd(int i, y57 y57Var) {
        y57 y57Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (y57Var == null) {
            y57Var2 = new y57(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            y57Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            y57 y57Var3 = (y57) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (y57Var3 != null) {
                if (y57Var == null) {
                    y57Var3.C = y57Var2;
                } else {
                    y57Var3.C = y57Var;
                }
                lt1 lt1Var = this.D0;
                if (lt1Var != null) {
                    lt1Var.M(y57Var3, true, false);
                }
            }
        }
        if (y57Var == null) {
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
                    bg5 a = bg5.a(this.currentAccount);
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
                    cv1.this.p8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void l6(CharacterStyle characterStyle, boolean z, y57 y57Var, ec2 ec2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        y57 y57Var2;
        y57 y57Var3;
        y57 y57Var4;
        TLRPC.WebPage webPage2;
        y57 y57Var5;
        ec2 ec2Var2;
        y57 messageObject;
        ArrayList arrayList;
        t57 t57Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!Z7() && (y57Var == null || (message = y57Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            ec2 ec2Var3 = null;
            if (characterStyle instanceof wac) {
                if (objArr == null || a() == 489000) {
                    ((wac) characterStyle).a();
                    h6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && ec2Var != null) {
                    ec2Var.i3(-1);
                }
            } else if (characterStyle instanceof abc) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((abc) characterStyle).getURL()));
                if (X1 != null) {
                    ce7.s1(this.currentAccount).I3(X1, null, this, 0);
                }
                if (z && ec2Var != null) {
                    ec2Var.i3(-1);
                }
                Y9(y57Var, false, false);
            } else if (characterStyle instanceof lp4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((lp4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = ec2Var.getMessageObject()) == null) {
                    ec2Var2 = ec2Var;
                } else {
                    if (messageObject.c1() != 0 && (t57Var = (t57) this.P6.f(messageObject.c1())) != null) {
                        arrayList = t57Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = me4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = sc6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    gv5 L = gv5.L(this, ec2Var);
                    ww9 ww9Var = new ww9(getParentActivity(), this.Ca);
                    L.p = new fm1(ww9Var, (byte) 0);
                    L.b(2131232111, sc6.M0(2131746051, null), new om1(this, ww9Var, A, (byte) 0), false);
                    ec2Var2 = ec2Var;
                    L.b(2131232085, sc6.M0(2131746052, null), new zb7(this, L, messageObject, ec2Var, A, tL_messageEntityFormattedDate, ww9Var, (byte) 5), false);
                    L.b(2131232270, sc6.M0(2131746050, null), new pm1(this, L, e, tL_messageEntityFormattedDate, arrayList2, ww9Var, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    ww9Var.e(L);
                    ww9Var.f(ec2Var2, characterStyle, spannableString, false);
                    showDialog(ww9Var);
                }
                if (ec2Var2 != null) {
                    ec2Var2.i3(-1);
                }
            } else if (characterStyle instanceof xac) {
                String url = ((xac) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    m6(ec2Var, characterStyle, url.substring(4));
                    if (z && ec2Var != null) {
                        ec2Var.i3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (y57Var != null) {
                    if (url.startsWith("/")) {
                        if (uac.h) {
                            pr1 pr1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            pr1Var.L1(y57Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                D7(false);
                            }
                        }
                        if (z && ec2Var != null) {
                            ec2Var.i3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (y57Var.d5()) {
                            webPage2 = y57Var.k.media.webpage;
                            y57Var4 = y57Var;
                        } else {
                            y57 y57Var6 = y57Var.C;
                            if (y57Var6 != null && y57Var6.d5()) {
                                y57Var4 = y57Var.C;
                                webPage2 = y57Var4.k.media.webpage;
                            } else {
                                y57Var4 = y57Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            rv3.J0(this, y57Var4, this.eb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, X7());
                            return;
                        }
                        if (!y57.K4(y57Var4.k) && (y57Var5 = y57Var4.C) != null) {
                            if (y57.B0(y57Var5.k) == this.l6) {
                                c = 0;
                            }
                            y57 y57Var7 = (y57) sparseArrayArr[c].get(y57Var4.C.e1());
                            if (y57Var7 == null) {
                                y57Var4 = y57Var4.C;
                            } else {
                                y57Var4 = y57Var7;
                            }
                        } else {
                            ec2Var3 = ec2Var;
                        }
                        y57Var4.c0 = intValue / ((float) y57Var4.L0());
                        wa(ec2Var3, y57Var4);
                        return;
                    }
                }
                if (y57Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!y57Var.I3() && (y57Var3 = y57Var.C) != null) {
                        if (y57.B0(y57Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        y57Var2 = (y57) sparseArrayArr[c2].get(y57Var.C.e1());
                    } else {
                        y57Var2 = y57Var;
                    }
                    if (y57Var2 != null) {
                        float f = intValue2;
                        float L0 = f / ((float) y57Var2.L0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(y57Var2)) {
                            y57Var2.b0 = L0;
                            mediaController.l0(y57Var2, L0);
                            if (mediaController.G()) {
                                mediaController.W(y57Var2);
                            }
                        } else {
                            y57Var2.c0 = f / ((float) y57Var2.L0());
                            mediaController.W(y57Var2);
                        }
                        if (z && ec2Var != null) {
                            ec2Var.i3(-1);
                        }
                        if (!y57.Q4(y57Var2.k)) {
                            showDialog(new i20(getParentActivity(), this.Ca));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c C = c.C(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    k9a k9aVar = new k9a(this, ec2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        eq1 Z9 = Z9(ec2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (Z9 != null) {
                            Z9.b = new qm1(zArr, (byte) 0);
                            Z9.d();
                        }
                        C.j0(new rm1(this, zArr, Z9, userArr, k9aVar, (byte) 0), substring);
                    } else {
                        k9aVar.run();
                    }
                    if (ec2Var != null) {
                        ec2Var.i3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    eq1 Z92 = Z9(ec2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    Z92.b = new wl1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new in0(this, Z92, ec2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().s3, 1, true), (byte) 5);
                    Z92.d();
                    ec2Var.i3(-1);
                } else {
                    oa(characterStyle, url, z, ec2Var, y57Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    m6(ec2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    k6(ec2Var, y57Var, characterStyle, url2);
                    if (ec2Var != null) {
                        ec2Var.i3(-1);
                    }
                } else {
                    Y9(y57Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        n01.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof zac;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || gl.E3(url2)) {
                        if (y57Var != null) {
                            i2 = y57Var.e1();
                        } else {
                            i2 = 0;
                        }
                        if (ta(url2, ec2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (y57Var != null) {
                            TLRPC.MessageMedia messageMedia = y57Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = y57Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || n01.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    ab4.g.G(url2);
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(y57Var) == null) {
                                        createArticleViewer(false).L(y57Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (y57Var != null) {
                            i = y57Var.e1();
                        } else {
                            i = 0;
                        }
                        if (!ta(url2, ec2Var, characterStyle, i, 1)) {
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
                    Oa(2, url2, characterStyle, ec2Var, z2);
                }
            }
        }
    }

    public final float l7(View view) {
        return ((view.getY() + this.actionBar.getMeasuredHeight()) - this.m1.getBackgroundTranslationY()) - ((1.0f - this.V9) * this.Q9);
    }

    public final void l8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        int i4;
        ArrayList arrayList = this.M6;
        if (!arrayList.isEmpty()) {
            y57 y57Var = (y57) b00.g(1, arrayList);
            if ((((y57) arrayList.get(0)).k.date >= i && y57Var.k.date <= i) || (y57Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    y57 y57Var2 = (y57) arrayList.get(size);
                    if (y57Var2.k.date >= i && y57Var2.e1() != 0) {
                        int e1 = y57Var2.e1();
                        if (y57.B0(y57Var2.k) == this.d7) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        I(e1, 0, i4, 0, false, true);
                        return;
                    }
                }
            } else if (!fg3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        lt1 lt1Var = this.D0;
                        int i5 = lt1Var.K;
                        if (K0 >= i5 && K0 < lt1Var.L && (message = ((y57) arrayList.get(K0 - i5)).k) != null) {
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
                this.p9.l(i2);
                hd hdVar = this.fc;
                if (hdVar != null) {
                    hdVar.dismiss();
                }
                ed(false);
                hd hdVar2 = new hd(3, this.Ca, getParentActivity());
                this.fc = hdVar2;
                hdVar2.setOnCancelListener(this.Ka);
                this.fc.q(1000L);
                int i6 = this.n6;
                this.r9 = i6;
                this.t9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.s9 = 0;
                this.u9 = false;
                ce7 messagesController = getMessagesController();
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

    public final void l9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ce7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new mo1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void la(long j, String str, boolean z) {
        ma();
        g41 g41Var = this.Y1;
        if (g41Var != null) {
            g41Var.y1(j, str, z, false);
        }
    }

    public final void lb(defpackage.y57 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.lb(y57):void");
    }

    public final void lc(boolean z) {
        boolean z2;
        yz1 yz1Var = this.y1;
        if (yz1Var != null) {
            if (z && !fd2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            yz1Var.e(2, z2, true);
            if (!z) {
                this.T7 = 0;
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
        E6(((daa) arrayList.get(0)).d, ((daa) arrayList.get(0)).i);
        eaa.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((daa) arrayList.get(0)).t, null, W6(), 0L, false, j, j7(), this.y5, null, false);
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

    public final void m5(y57 y57Var) {
        if (y57Var.D == 4 && !this.H8) {
            boolean z = kha.a;
            if (!ce7.e1().contains("mapPreviewType")) {
                this.H8 = true;
                ij.p0(getParentActivity(), this.currentAccount, new jm1(this, (byte) 8), true, this.Ca);
            }
        }
    }

    public final void m6(ec2 ec2Var, CharacterStyle characterStyle, String str) {
        eq1 Z9 = Z9(ec2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(d98.h(str, false));
        hu0 hu0Var = new hu0(this, ec2Var, str, tL_contact, characterStyle, (byte) 3);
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
        tL_contacts_resolvePhone.phone = d98.h(str, false);
        Z9.b = new wl1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new fn0(this, Z9, hu0Var, (byte) 15)), (byte) 2);
        Z9.d();
    }

    public final float m7() {
        c4c c4cVar = this.g2;
        if (c4cVar != null) {
            return c4cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void m8(m8 m8Var) {
        if (Build.VERSION.SDK_INT >= 30 && m8Var != null && m8Var.isShowing()) {
            View contentView = m8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final tb7 tb7Var = new tb7(this, rootView, zArr, m8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(tb7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new rk1(tb7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void m9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            ce7.s1(this.currentAccount).j4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (h() != null) {
                tLObject2 = h();
            } else {
                tLObject2 = this.e;
            }
            if (!ot6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    mqb.x(null, 2131753089, e31.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    mqb.x(null, 2131753092, e31.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    mqb.x(null, 2131753088, e31.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !fd2.V(chat)) {
                        mqb.x(null, 2131753090, e31.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && fd2.V(chat2)) {
                        mqb.x(null, 2131753091, e31.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                la(user.id, this.C8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                xx xxVar = new xx(getParentActivity());
                xxVar.setColor(pqb.w0(null, pqb.ia, false));
                nrb.h(pqb.L5, null, xxVar);
                xxVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                hd hdVar = alertDialog$Builder.a;
                hdVar.W = xxVar;
                hdVar.U = gl.T2(sc6.a0("BotRequestAttachPermission", null, 2131752969, cec.r(user)));
                alertDialog$Builder.j(sc6.M0(2131753138, null), new ot(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    bh2 bh2Var = new bh2(5, getResourceProvider(), getParentActivity());
                    bh2Var.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                    bh2Var.setBackground(pqb.L0(false));
                    bh2Var.setMultiline(true);
                    bh2Var.e(gl.T2(sc6.a0(null, null, 2131747499, cec.r(user))), "", true, false, false);
                    if (sc6.a0) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(8.0f);
                    }
                    if (sc6.a0) {
                        M2 = gl.M(8.0f);
                    } else {
                        M2 = gl.M(16.0f);
                    }
                    bh2Var.setPadding(M, 0, M2, 0);
                    bh2Var.setOnClickListener(new ub1(bh2Var, atomicBoolean, (byte) 7));
                    hdVar.H = (byte) 6;
                    alertDialog$Builder.n(bh2Var);
                }
                alertDialog$Builder.o();
            } else {
                b0d.a(getParentActivity(), new ft(this, user, tL_attachMenuBot, (byte) 9), null);
            }
        }
    }

    public final void ma() {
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
                g41Var.d2.g0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !fd2.N(chat) && this.e.slowmode_enabled) {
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
                g41Var3.s1 = this.Ca;
                showDialog(g41Var3);
            }
        }
    }

    public final void mb(long j) {
        br1 br1Var;
        y57 messageObject;
        int h7;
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
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof ec2) && (messageObject = ((ec2) childAt).getMessageObject()) != null && messageObject.Y1() == j && (abs = Math.abs((h7 = h7(childAt)))) < i3) {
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

    public final void mc(boolean z) {
        int i;
        if (this.Z3 != null) {
            fm0 fm0Var = this.vd;
            if (fm0Var.f != z) {
                fm0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    a66 a66Var = (a66) this.a4.getLayoutManager();
                    Object E = this.b4.E((a66Var.M0() + a66Var.K0()) / 2);
                    Object E2 = this.b4.E(a66Var.K0());
                    Object E3 = this.b4.E(a66Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((y57) E).k.id;
                        int i3 = ((y57) E2).k.id;
                        int i4 = ((y57) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((y57) G.get(i6)).k.id == i3) {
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
                            if (((y57) G.get(i6)).k.id == i4) {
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
                            if (((y57) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - U6((y57) G.get(i5), true)) / 2);
                        }
                    }
                }
                hn hnVar = this.k3;
                if (hnVar != null) {
                    if (fm0Var.f) {
                        i = 2131745538;
                    } else {
                        i = 2131745537;
                    }
                    hnVar.c(sc6.M0(i, null), !sc6.a0, true);
                }
                jh5 jh5Var = this.M1;
                if (jh5Var != null && jh5Var.W) {
                    jh5Var.f(true);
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
            if (this.ob) {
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
            vy6 vy6Var = yz1Var.e[6];
            if (vy6Var != null) {
                ((fv1) vy6Var.b).b(z, true);
            }
            yz1 yz1Var2 = this.y1;
            if (this.ob) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yz1Var2.b(5).c = z2;
            vy6 vy6Var2 = yz1Var2.e[5];
            if (vy6Var2 != null) {
                ((fv1) vy6Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        nd();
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
    public final boolean n() {
        return this.P9;
    }

    public final void n5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.n5(boolean):void");
    }

    public final void n6(defpackage.jf0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.n6(jf0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final int n7() {
        return (int) (m7() * gl.M(71.0f));
    }

    public final boolean n8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.n8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void n9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = ce7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new pl(this, user, (byte) 14));
                }
            }
        }
    }

    public final void na() {
        ax2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        R5();
        this.Y1.d2.g0();
        this.Y1.u1(1, false);
        g41 g41Var = this.Y1;
        g41Var.R3 = true;
        g41Var.R0(null);
        this.Y1.a1();
        g41 g41Var2 = this.Y1;
        g41Var2.s1 = this.Ca;
        if (this.visibleDialog != null) {
            g41Var2.show();
        } else {
            showDialog(g41Var2);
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
                    if (childAt instanceof ec2) {
                        if (((ec2) childAt).getCurrentMessagesGroup() == null) {
                            i = h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof fl1) {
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

    public final void nc(TLRPC.TL_game tL_game, y57 y57Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
            String M0 = sc6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (X1 != null) {
                str3 = uv2.m(0, X1.first_name, X1.last_name);
            }
            hdVar.U = sc6.a0(null, null, 2131752991, str3);
            alertDialog$Builder.j(sc6.M0(2131747550, null), new qo1(this, tL_game, y57Var, str, j));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar);
            return;
        }
        String p = cec.p(X1);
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
                    presentFragment(new g2d(str, str2, tL_game.title, tL_game.short_name, y57Var));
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
        g2d.Y(str, y57Var, parentActivity, str6, str3);
    }

    public final void nd() {
        hn hnVar = this.j3;
        if (hnVar != null) {
            boolean z = !sc6.a0;
            int i = this.L3;
            if (i < 0) {
                hnVar.c("", z, true);
            } else if (i == 0) {
                hnVar.c(sc6.M0(2131747890, null), z, true);
            } else if (this.G3) {
                hnVar.c(sc6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.vd.f) {
                hnVar.c(sc6.a0(null, null, 2131747548, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                hnVar.c(sc6.G(i, "SearchMessagesResultCount", sc6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof cv1) && ((cv1) eVar).X7()) {
                return false;
            }
        }
        if (this.Z6 && !this.vb) {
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
        this.sb = false;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.tb = false;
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
            getNotificationCenter().k(ep7.Q, Long.valueOf(j));
            getMessagesController().h5(null);
            getNotificationCenter().k(ep7.r, new Object[0]);
            ep7 notificationCenter = getNotificationCenter();
            int i2 = ce7.s5;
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

    public final void o9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.y57 r11, defpackage.ec2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.o9(java.lang.String, android.text.style.CharacterStyle, y57, ec2, int, int):void");
    }

    public final void oa(final CharacterStyle characterStyle, final String str, boolean z, final ec2 ec2Var, final y57 y57Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (ec2Var != null) {
                    ec2Var.i3(-1);
                }
                String substring = str.substring(1);
                eq1 Z9 = Z9(ec2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                rm1 rm1Var = new rm1(this, Z9, ec2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                Z9.b = new wl1(this, getConnectionsManager().sendRequest(checkusername, new in0(this, c2, rm1Var, substring, Z9, (byte) 4)), (byte) 6);
                Z9.d();
                return;
            } else if (characterStyle == null) {
                nx0 nx0Var = new nx0(1, (kqb) this.Ca, (Context) getParentActivity(), false);
                nx0Var.J();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    nx0Var.P = gl.h0(i2, false, false);
                    nx0Var.Q = false;
                } else {
                    nx0Var.P = n01.d(str, true);
                    nx0Var.Q = false;
                    nx0Var.R = true;
                }
                CharSequence[] charSequenceArr = (Z7() || !(y57Var == null || (message = y57Var.k) == null || !message.noforwards)) ? new CharSequence[]{sc6.M0(2131747536, null)} : new CharSequence[]{sc6.M0(2131747536, null), sc6.M0(2131751724, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        cv1.this.o9(str, characterStyle, y57Var, ec2Var, i2, i3);
                    }
                };
                nx0Var.M = charSequenceArr;
                nx0Var.L = onClickListener;
                nx0Var.I0 = new o1(ec2Var, (byte) 12);
                showDialog(nx0Var);
                return;
            } else {
                if (ec2Var != null) {
                    ec2Var.i3(-1);
                }
                k6(ec2Var, y57Var, characterStyle, str);
                return;
            }
        }
        Y9(y57Var, false, false);
        String c = n01.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!fd2.O(lowerCase, this.e) && !cec.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().H3(lowerCase, this, 0, Z9(ec2Var, characterStyle));
                    return;
                } else {
                    Oa(0, str, characterStyle, ec2Var, false);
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
            Oa(0, str, characterStyle, ec2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new sf5(str, this.resourceProvider));
                    return;
                } else {
                    sa(str, false);
                    return;
                }
            }
            this.o9.O(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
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
        my myVar = this.sc;
        if (z) {
            if (myVar == null) {
                my myVar2 = new my(this, (byte) 2);
                this.sc = myVar2;
                gl.e3(myVar2, 100L);
                return;
            }
            return;
        }
        if (myVar != null) {
            gl.r(myVar);
        }
        this.sc = null;
        this.rc = false;
        ed(true);
    }

    public final void od() {
        c6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(sc6.a0(null, null, 2131749100, str));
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
        J7();
        if (!getMessagesController().M3() && getMessagesController().H3 <= 0 && getMessagesController().b4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                y57 y57Var = (y57) arrayList.get(i);
                if (y57Var != null && !y57Var.O3() && ((y57.Q4(y57Var.k) || y57Var.g4()) && !y57Var.E4() && (y57Var.k.media_unread || fd2.V(this.e)))) {
                    l5c.w(y57Var, false);
                }
            }
        }
        this.U3 = false;
        K7();
        ArrayList arrayList2 = l5c.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        m01 m01Var = this.qc;
        if (m01Var != null) {
            m01Var.a(false);
            this.qc = null;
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
        if (this.Qb) {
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
            this.Qb = false;
        }
        if (this.K1 != null) {
            gl.e3(new in1(this, (byte) 29), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            w21 I = e31.b0(this).I(2131623993, sc6.M0(2131743244, null), sc6.M0(2131743246, null));
            I.j = 5000;
            I.w = new bp1(this, (byte) 0);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        fe2 fe2Var = this.wa;
        if (fe2Var != null && fe2Var.d()) {
            this.wa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        y57 y57Var;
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
        if (!gl.P1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.q0().V0()) && (y57Var = MediaController.z().v0) != null && y57.K4(y57Var.k)) {
                    PhotoViewer.q0().T1(null, this, this.Ca);
                    getFileLoader().d0(y57Var.F0(), false);
                    MediaController.z().m(true, true, false, true);
                    PhotoViewer q0 = PhotoViewer.q0();
                    if (y57Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (q0.m1(y57Var, null, null, null, null, null, null, 0, this.eb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.q0().k4 = this;
                    }
                    G7(false);
                    MediaController.z().w0 = null;
                }
            } else if (PhotoViewer.C0() && PhotoViewer.q0().m2) {
                PhotoViewer q02 = PhotoViewer.q0();
                if (q02.G2.c0()) {
                    if (q02.Z2) {
                        q02.G2.r0(false);
                    }
                    MediaController z = MediaController.z();
                    bic bicVar = q02.G2;
                    y57 y57Var2 = q02.S4;
                    if (bicVar != null && y57Var2 != null) {
                        int i = y57Var2.K1;
                        tc4.H(i).d0(y57Var2.F0(), true);
                        z.G0 = false;
                        z.n();
                        z.F0 = bicVar;
                        z.v0 = y57Var2;
                        int i2 = z.n0 + 1;
                        z.n0 = i2;
                        bicVar.K = new wo6(z, i2, y57Var2, (byte) 1);
                        z.Q0 = false;
                        TextureView textureView = z.H0;
                        if (textureView != null) {
                            bicVar.z0(textureView);
                        }
                        z.e(y57Var2);
                        z.q0();
                        z.h0 = false;
                        y57 y57Var3 = z.v0;
                        z.v0 = y57Var2;
                        if (!kha.k(true)) {
                            z.B0(z.s);
                        }
                        z.A0(z.v0);
                        ep7.f(i).k(ep7.h2, y57Var2, y57Var3);
                    }
                    q02.G2 = null;
                }
                PhotoViewer.q0().A(false, true);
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
        xr1 xr1Var = this.ua;
        float f = 0.0f;
        if (z && this.pa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof cv1) {
                this.R4 = true;
                cv1 cv1Var = (cv1) eVar;
                cv1Var.ra = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(gl.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-gl.M(8.0f));
                this.qa = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                pr1 pr1Var = this.a0;
                if (pr1Var != null) {
                    pr1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), -2146483649);
                }
                sr1 sr1Var = this.T;
                if (sr1Var != null) {
                    sr1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), -2146483649);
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
                this.ma = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new kk(this, cv1Var, (byte) 6));
                Qc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ta = animatorSet;
                animatorSet.addListener(new gq1(this, cv1Var, runnable));
                this.ta.setDuration(300L);
                this.ta.setInterpolator(t43.f);
                this.ta.playTogether(ofFloat2);
                gl.e3(xr1Var, 200L);
                return this.ta;
            }
        }
        if (this.Ha && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof k2c) {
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
                this.Ja = f;
                ofFloat.addUpdateListener(new ce0(this, (byte) 2));
                this.Ia = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                qt1 qt1Var = this.m1;
                if (qt1Var != null) {
                    qt1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ta = animatorSet2;
                animatorSet2.addListener(new hq1(this, z, runnable));
                this.ta.setDuration(150L);
                this.ta.playTogether(ofFloat);
                if (z) {
                    gl.e3(xr1Var, 200L);
                } else {
                    this.ta.start();
                }
                return this.ta;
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
            vl5 vl5Var = this.parentLayout;
            if (vl5Var != null && !vl5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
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
        kla klaVar;
        uz uzVar = this.qb;
        if (uzVar != null) {
            uzVar.w = null;
            foa foaVar = (foa) uzVar.d;
            if (foaVar.d(uzVar)) {
                foaVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = l5c.O;
        ArrayList arrayList = new ArrayList(l5c.S.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y57 y57Var = (y57) obj;
            if (y57.B0(y57Var.k) == j) {
                l5c.y(y57Var);
            }
        }
        getMessagesController().C4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        vz1 vz1Var = this.c4;
        if (vz1Var != null) {
            gl.r(vz1Var.f);
            vz1Var.I = false;
            jb4 jb4Var = vz1Var.h;
            jb4Var.e &= jb4Var.d;
            jb4Var.b();
            za4 za4Var = vz1Var.G;
            if (za4Var != null) {
                za4Var.a.b(false);
                za4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = ab4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            pr1Var.g1();
        }
        sq1 sq1Var = this.p1;
        if (sq1Var != null && (klaVar = sq1Var.d0) != null) {
            klaVar.b(sq1Var.H);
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
        ax2 e = ax2.e();
        if (e.l == this.I9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.da);
        ep7.e().j(this.ea);
        getNotificationCenter().j(this.fa);
        getNotificationCenter().j(this.ga);
        K7();
        in1 in1Var = this.d6;
        if (in1Var != null) {
            gl.r(in1Var);
            this.d6 = null;
        }
        ep7 notificationCenter = getNotificationCenter();
        fs1 fs1Var = this.La;
        notificationCenter.getClass();
        boolean z2 = g11.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(fs1Var)) {
                notificationCenter.o();
            }
            ce7 messagesController = getMessagesController();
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
            hba hbaVar = this.Bb;
            if (hbaVar != null) {
                hbaVar.a();
                this.Bb = null;
            }
            getNotificationCenter().n(this, ep7.s);
            if (this.g4 == 0 && gl.P1()) {
                getNotificationCenter().k(ep7.h0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController z3 = MediaController.z();
                if (z3.T1 == null) {
                    z3.T1 = new sv(z3, (byte) 9);
                }
                a.d.postDelayed(z3.T1, 5000L);
            }
            l34 l34Var = this.T3;
            if (l34Var != null) {
                l34Var.g();
            }
            if (this.f != null) {
                getMessagesController().h1.remove(Long.valueOf(this.f.id));
            }
            gl.z2(getParentActivity(), this.classGuid);
            g41 g41Var2 = this.Y1;
            if (g41Var2 != null) {
                g41Var2.f1();
                this.Y1 = null;
            }
            gl.L3(getParentActivity());
            if (fd2.T(this.e)) {
                getMessagesController().j5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.r8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().j5(getMessagesController().M0(Long.valueOf(this.r8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            rt1 rt1Var = this.v9;
            if (rt1Var != null) {
                rt1Var.e(false);
            }
            ar1 ar1Var = this.B0;
            if (ar1Var != null) {
                ar1Var.N();
            }
            yr1 yr1Var = this.Ua;
            if (yr1Var != null) {
                yr1Var.c();
            }
            this.za = null;
            vl5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Id ? 1 : 0);
                vl5 parentLayout2 = getParentLayout();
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
            Id = false;
            m01 m01Var = this.qc;
            if (m01Var != null) {
                m01Var.a(false);
                this.qc = null;
            }
            oc2 oc2Var = this.Ea;
            cv1 cv1Var = oc2Var.a;
            ArrayList arrayList2 = oc2Var.f;
            ArrayList arrayList3 = oc2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                cv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                cv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            qu8 qu8Var = this.u8;
            if (qu8Var != null) {
                qu8Var.b(true);
                this.u8 = null;
            }
            zxa zxaVar = this.md;
            if (zxaVar != null) {
                zxaVar.setMessageCell(null);
                gl.C2(this.md);
                this.md = null;
                return;
            }
            return;
        }
        uj4.l("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.ac = true;
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null && y57.K4(y57Var.k)) {
            MediaController.z().l(true, true);
        } else {
            MediaController.z().t0(this.M8, null, null, false);
        }
        zxa zxaVar = this.md;
        if (zxaVar != null) {
            zxaVar.setMessageCell(null);
            gl.C2(this.md);
            this.md = null;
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
                eaa.B(pr1Var.R).n0(pr1Var.X3, pr1Var.Y3);
            }
            pr1Var.Y3 = null;
            pr1Var.X3 = null;
        }
        hr1 hr1Var = this.X1;
        if (hr1Var != null && hr1Var.getAdapter() != null) {
            v27 adapter = this.X1.getAdapter();
            if (i == 2) {
                TLRPC.User user = adapter.x0;
                if (user != null && user.bot_inline_geo) {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        adapter.J0.m();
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
                g41Var3.d2.Y();
            }
            xe2 xe2Var = this.za;
            if (xe2Var != null && (s12Var = xe2Var.R1) != null) {
                s12Var.d2.Y();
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
            chatAttachAlertPhotoLayout.U(z4);
            this.Y1.d2.Y();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                String M0 = sc6.M0(2131689472, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131747031, null);
                alertDialog$Builder.g(sc6.M0(2131747019, null), new wo1(this, (byte) 2));
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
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
                    pnc.l(this.e, null, this.q8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                TLRPC.User user2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                TLRPC.UserFull userFull = this.s8;
                if (userFull != null && userFull.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pnc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            pnc.h(getParentActivity(), null, i);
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
            o05 o05Var = this.J;
            if (o05Var != null) {
                Iterator it = o05Var.w.iterator();
                while (it.hasNext()) {
                    hl0 hl0Var = ((jl0) it.next()).h0;
                    if (hl0Var != null) {
                        hl0Var.h = true;
                    }
                }
            }
            o05 o05Var2 = this.K;
            if (o05Var2 != null) {
                Iterator it2 = o05Var2.w.iterator();
                while (it2.hasNext()) {
                    hl0 hl0Var2 = ((jl0) it2.next()).h0;
                    if (hl0Var2 != null) {
                        hl0Var2.h = true;
                    }
                }
            }
            Paint paint = this.X8;
            if (paint != null) {
                paint.setColor(getThemedColor(pqb.s8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (T7()) {
                    i2 = pqb.Ka;
                } else {
                    i2 = pqb.Zc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            tr1 tr1Var = this.d1;
            if (tr1Var != null) {
                tr1Var.setAccentColor(getThemedColor(pqb.Fi));
            }
            fx0 fx0Var = this.I0;
            if (fx0Var != null && fx0Var.getBackground() != null && ((themedColor4 = getThemedColor(pqb.Fi)) != this.L0 || this.Pb != pqb.I.o())) {
                this.L0 = themedColor4;
                this.Pb = pqb.I.o();
                Drawable background = this.I0.getBackground();
                pqb.F1(background, themedColor4, false);
                pqb.F1(background, gqb.b(themedColor4), true);
            }
            wb();
        } catch (Exception e) {
            yc4.g(e, true);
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
                numberTextView.setTextColor(getThemedColor(pqb.We));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(pqb.Ve));
            }
            s76 s76Var = this.i2;
            if (s76Var != null && this.S0) {
                s76Var.setEmojiColor(getThemedColor(pqb.Xe));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(pqb.y6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(pqb.Fi)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(pqb.H6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            zi8 zi8Var = this.zd;
            if (zi8Var != null && (i = this.T0) >= 0) {
                zi8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(pqb.p7);
                for (p7 p7Var : set2) {
                    if (p7Var != null) {
                        p7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int w0 = pqb.w0(null, pqb.p7, false);
                for (p7 p7Var2 : set) {
                    if (p7Var2 != null) {
                        p7Var2.a(w0, w0);
                    }
                }
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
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
        int i = ep7.r;
        int i2 = ep7.K2;
        int i3 = ep7.G0;
        int i4 = ep7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                bd();
            }
            iArr = this.da == 0 ? new int[]{i, i4, i3, i2, ep7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = cec.D(this.f) ? new int[]{i, i4, i3, i2, ep7.V} : null;
            pr1 pr1Var = this.a0;
            if (pr1Var != null && (pv1Var = pr1Var.H2) != null) {
                gl.r(pv1Var);
                pr1Var.H2 = null;
            }
        }
        o5();
        this.da = getNotificationCenter().p(iArr, this.da, true);
    }

    @Override
    public final l82 p() {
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

    public final y57 p7() {
        View view = this.w9;
        if (view instanceof ec2) {
            return ((ec2) view).getMessageObject();
        }
        if (view instanceof fl1) {
            return ((fl1) view).getMessageObject();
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
                    ce7 messagesController = getMessagesController();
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
                    ce7 messagesController2 = getMessagesController();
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
                    ce7 messagesController3 = getMessagesController();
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
        if (i3 > 0 && !this.a8 && i2 <= 10) {
            int i23 = (this.d7 > j ? 1 : (this.d7 == j ? 0 : -1));
            int[] iArr3 = this.S6;
            int[] iArr4 = this.R6;
            boolean[] zArr3 = this.W6;
            if (i23 != 0 && !zArr3[1]) {
                arrayList.add(Integer.valueOf(this.n6));
                ce7 messagesController4 = getMessagesController();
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
                this.a8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.n6));
                ce7 messagesController5 = getMessagesController();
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
                this.a8 = true;
            }
        }
    }

    public final void p9(long j, boolean z) {
        if (!this.V4.isEmpty()) {
            SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            fd(0, true);
        }
        if (fd2.p0(this.e) && fd2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                rg7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new gf7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().h4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            rg7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new tf7(messagesStorage2, j2, (byte) 0));
            h1c h1cVar = getMessagesController().h4;
            h1cVar.getClass();
            gl.d3(new mp2((Object) h1cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        c4c c4cVar = this.g2;
        if (c4cVar != null) {
            c4cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            J5(false, null);
            this.D0.J(false);
        }
    }

    public final void pa(long j, final y57 y57Var, int i, final long j2, final int i2, final int i3, final y57 y57Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = ce7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (g11.a) {
            yc4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.ed = 0;
        this.fd = false;
        this.hd = null;
        this.id = null;
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            yq1Var.k1();
        }
        if (this.dd != -1) {
            getConnectionsManager().cancelRequest(this.dd, false);
        }
        if (this.cd != -1) {
            getConnectionsManager().cancelRequest(this.cd, false);
        }
        if (y57Var2 != null) {
            i4 = y57Var2.e1();
        }
        this.ed = i4;
        this.fd = false;
        this.gd = System.currentTimeMillis();
        yq1 yq1Var2 = this.A0;
        if (yq1Var2 != null) {
            yq1Var2.k1();
        }
        final int i5 = this.ad + 1;
        this.ad = i5;
        this.cd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final cv1 cv1Var = cv1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final y57 y57Var3 = y57Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final y57 y57Var4 = y57Var;
                gl.d3(new lj1(cv1Var, new Runnable(i6, i7, j3, tLObject, i8, y57Var3, tL_messages_getDiscussionMessage2, chat, y57Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final y57 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final y57 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = y57Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = y57Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final cv1 cv1Var2 = cv1.this;
                        if (this.b != cv1Var2.ad) {
                            return;
                        }
                        cv1Var2.cd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            cv1Var2.hd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            cv1Var2.getMessagesController().j4(cv1Var2.hd.users, false);
                            cv1Var2.getMessagesController().c4(cv1Var2.hd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = cv1Var2.hd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < cv1Var2.hd.messages.size(); i10++) {
                                TLRPC.Message message = cv1Var2.hd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final y57 y57Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final y57 y57Var6 = this.r;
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
                            final int i13 = cv1Var2.bd + 1;
                            cv1Var2.bd = i13;
                            cv1Var2.dd = cv1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    gl.d3(new uo1(cv1.this, i13, tLObject3, tL_error2, i11, y57Var5, tL_messages_getDiscussionMessage3, chat2, i12, y57Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        cv1Var2.Pa(cv1Var2.hd, cv1Var2.id, i11, y57Var5, tL_messages_getDiscussionMessage3, chat2, i12, y57Var6);
                    }
                }, (byte) 13));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.cd, this.classGuid);
    }

    public final int pb(defpackage.y57 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.pb(y57):int");
    }

    public final void pc(ec2 ec2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.Yb != ec2Var || this.Zb != i3) {
            y57 messageObject = ec2Var.getMessageObject();
            if (messageObject != null && (y57.m1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) y57.m1(messageObject);
                if (y57.V4(tL_messageMediaPoll) && !y57.T4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(sc6.M0(2131746878, null));
                        this.Yb = ec2Var;
                        this.Zb = i3;
                        this.C2.x(v7(ec2Var, i2), w7(ec2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(sc6.M0(2131746877, null));
                this.Yb = ec2Var;
                this.Zb = i3;
                this.C2.x(v7(ec2Var, i2), w7(ec2Var, i3), true);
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
            this.T7 = 0;
        }
        this.m1.invalidate();
    }

    @Override
    public final boolean q(final dk3 dk3Var, final ArrayList arrayList, final CharSequence charSequence, boolean z, final boolean z2, final int i, final int i2, k2c k2cVar) {
        int i3;
        pr1 pr1Var;
        boolean z3;
        pr1 pr1Var2;
        y57 y57Var;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        c67 c67Var = this.x5;
        SparseArray[] sparseArrayArr = this.o6;
        int i8 = 0;
        int i9 = 1;
        if (((c67Var == null && (!dk3Var.P0 || this.F5 == null)) || (dk3Var.P0 && this.F5 == null)) && this.z5 == null && sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
            return false;
        }
        final ArrayList arrayList2 = new ArrayList();
        y57 y57Var2 = this.z5;
        if (y57Var2 != null) {
            t57 t57Var = this.A5;
            if (t57Var != null) {
                arrayList2.addAll(t57Var.d);
            } else {
                arrayList2.add(y57Var2);
            }
        } else {
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList3 = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr[i10].size(); i11++) {
                    arrayList3.add(Integer.valueOf(sparseArrayArr[i10].keyAt(i11)));
                }
                Collections.sort(arrayList3);
                for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                    y57 y57Var3 = (y57) sparseArrayArr[i10].get(((Integer) arrayList3.get(i12)).intValue());
                    if (y57Var3 != null) {
                        arrayList2.add(y57Var3);
                    }
                }
            }
        }
        int i13 = 0;
        while (true) {
            int i14 = 8;
            if (i13 < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((qg7) arrayList.get(i13)).a));
                if (M0 != null) {
                    int i15 = i8;
                    while (i15 < arrayList2.size()) {
                        y57 y57Var4 = (y57) arrayList2.get(i15);
                        dp3 dp3Var = eaa.J;
                        boolean t = fd2.t(M0);
                        boolean p = fd2.p(M0);
                        boolean u = fd2.u(M0);
                        boolean l = fd2.l(M0);
                        fd2.m(M0);
                        boolean r = fd2.r(M0);
                        boolean s = fd2.s(M0);
                        boolean v = fd2.v(M0);
                        boolean o = fd2.o(M0);
                        if (!y57Var4.s4() && !y57Var4.J2() && !y57.t3(y57Var4.k) && !(y57.n1(y57Var4.k) instanceof TLRPC.TL_messageMediaGame)) {
                            i4 = i8;
                        } else {
                            i4 = i9;
                        }
                        if (!t && i4 != 0) {
                            if (fd2.P(i14, M0)) {
                                i6 = 4;
                                z4 = i8;
                            } else {
                                i7 = i8;
                                i6 = i9;
                                z4 = i7;
                            }
                        } else {
                            if (!p) {
                                TLRPC.Message message = y57Var4.k;
                                int i16 = i8;
                                i5 = i16;
                                if (message.media instanceof TLRPC.TL_messageMediaPhoto) {
                                    i5 = i16;
                                    i5 = i16;
                                    if (!y57.K4(message) && i4 == 0) {
                                        if (fd2.P(16, M0)) {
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
                            if (!o && y57Var4.I3()) {
                                if (fd2.P(18, M0)) {
                                    i6 = 19;
                                    z4 = i5;
                                } else {
                                    i6 = 20;
                                    z4 = i5;
                                }
                            } else if (!u && y57.K4(y57Var4.k) && i4 == 0) {
                                if (fd2.P(17, M0)) {
                                    i6 = 9;
                                    z4 = i5;
                                } else {
                                    i6 = 11;
                                    z4 = i5;
                                }
                            } else {
                                i9 = 21;
                                if (!r) {
                                    TLRPC.MessageMedia messageMedia = y57Var4.k.media;
                                    if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                        if (fd2.P(10, M0)) {
                                            i6 = 6;
                                            z4 = i5;
                                        } else {
                                            i6 = 3;
                                            z4 = i5;
                                        }
                                    } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                        i7 = i5;
                                        if (!fd2.P(10, M0)) {
                                            i6 = 22;
                                            z4 = i5;
                                        }
                                        i6 = i9;
                                        z4 = i7;
                                    }
                                }
                                if (!v && y57.Q4(y57Var4.k)) {
                                    if (fd2.P(20, M0)) {
                                        i6 = 13;
                                        z4 = i5;
                                    } else {
                                        i6 = 14;
                                        z4 = i5;
                                    }
                                } else if (!s && y57.i4(y57Var4.k)) {
                                    if (fd2.P(21, M0)) {
                                        i6 = 15;
                                        z4 = i5;
                                    } else {
                                        i6 = 16;
                                        z4 = i5;
                                    }
                                } else if (!l && (y57Var4.k.media instanceof TLRPC.TL_messageMediaDocument) && i4 == 0) {
                                    if (fd2.P(19, M0)) {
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
                            ij.q0(i6, null, dk3Var);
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
                if (!dk3Var.P0 && (arrayList.size() > 1 || ((qg7) arrayList.get(i17)).a == getUserConfig().e() || charSequence != null || i != 0 || !z2)) {
                    int i18 = this.currentAccount;
                    int size = arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0);
                    gfc gfcVar = new gfc() {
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
                            dk3 dk3Var2 = dk3Var;
                            if (dk3Var2.k2) {
                                dk3Var2.E2 = null;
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
                                cv1Var.B7();
                                cv1Var.fd(0, true);
                                cv1Var.Fd(false);
                            }
                            cv1Var.x5 = null;
                            cv1Var.D7(false);
                            int i22 = 0;
                            while (true) {
                                arrayList4 = arrayList;
                                int size2 = arrayList4.size();
                                arrayList5 = arrayList2;
                                if (i22 >= size2) {
                                    break;
                                }
                                long j = ((qg7) arrayList4.get(i22)).a;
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
                                    caa b = caa.b(charSequence2.toString(), j, null, null, null, true, null, null, null, z5, i23, i24, null, false);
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
                                    b.R = cv1Var.j7();
                                    b.T = cv1Var.y5;
                                    cv1Var.getSendMessagesHelper().q0(b);
                                } else {
                                    i19 = i24;
                                    i20 = i23;
                                    z5 = z6;
                                }
                                eaa sendMessagesHelper = cv1Var.getSendMessagesHelper();
                                if (l2 == null) {
                                    longValue = 0;
                                } else {
                                    longValue = l2.longValue();
                                }
                                sendMessagesHelper.p0(arrayList5, j, false, false, z5, i20, i19, null, -1, longValue, cv1Var.j7(), cv1Var.y5);
                                i22++;
                            }
                            dk3Var2.finishFragment();
                            cv1Var.h6();
                            if (cv1Var.N3 != null) {
                                if (arrayList4.size() == 1) {
                                    if (!e31.b0(cv1Var).h0(arrayList5.size(), ((qg7) arrayList4.get(0)).a)) {
                                        cv1Var.N3.m(((qg7) arrayList4.get(0)).a, Integer.valueOf(arrayList5.size()), 53);
                                        return;
                                    }
                                    return;
                                }
                                cv1Var.N3.k(0L, 53, Integer.valueOf(arrayList5.size()), Integer.valueOf(arrayList4.size()), null, null);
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
                        hashSet.add(Long.valueOf(((qg7) obj).a));
                    }
                    return !ij.Z(i18, new ArrayList(hashSet), size, gfcVar);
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
                    fd(0, true);
                    Fd(false);
                }
                qg7 qg7Var = (qg7) arrayList.get(i3);
                long j = qg7Var.a;
                if (j == this.l6 && c() == qg7Var.b && this.g4 != 2) {
                    ArrayList arrayList4 = new ArrayList(getParentLayout().getFragmentStack());
                    if (!arrayList4.isEmpty() && b00.g(1, arrayList4) == dk3Var) {
                        dk3Var.finishFragment();
                    } else {
                        int indexOf = arrayList4.indexOf(dk3Var);
                        if (indexOf > 0) {
                            while (indexOf < arrayList4.size()) {
                                if (indexOf == arrayList4.size() - 1) {
                                    ((e) arrayList4.get(indexOf)).finishFragment();
                                } else {
                                    dk3Var.removeSelfFromStack();
                                }
                                indexOf++;
                            }
                        }
                    }
                    da(false);
                    if (dk3Var.P0 && (y57Var = this.F5) != null) {
                        dc(y57Var, this.D5);
                    } else {
                        bc(arrayList2);
                    }
                    if (gl.P1()) {
                        B7();
                        z3 = false;
                        fd(0, true);
                    } else {
                        z3 = false;
                    }
                    Fd(z3);
                    if (this.Qb && (pr1Var2 = this.a0) != null) {
                        pr1Var2.p1();
                        pr1 pr1Var3 = this.a0;
                        pr1Var3.U0 = z3;
                        py1 py1Var = pr1Var3.V0;
                        if (py1Var != null) {
                            py1Var.s(z3);
                        }
                        this.Qb = z3;
                        return true;
                    }
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", this.i6);
                if (fg3.B(j)) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    if (fg3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    if (!getMessagesController().C(bundle, dk3Var, null, null)) {
                        return true;
                    }
                }
                if (getMessagesController().B2(qg7Var.a)) {
                    bundle.putInt("chatMode", 8);
                    if (!getMessagesController().C2(qg7Var.a)) {
                        bundle.putBoolean("isSubscriberSuggestions", true);
                    }
                }
                bundle.putBoolean("historyPreloaded", false);
                A4();
                cv1 cv1Var = new cv1(bundle);
                if (qg7Var.b != 0 || k2cVar != null) {
                    pp4.a(cv1Var, qg7Var);
                    dk3Var.removeSelfFromStack();
                }
                if (presentFragment(cv1Var, true)) {
                    if (dk3Var.P0 && this.F5 != null) {
                        pr1 pr1Var4 = this.a0;
                        if (pr1Var4 != null && (pr1Var = cv1Var.a0) != null) {
                            pr1Var.setFieldText(pr1Var4.getFieldText());
                        }
                        t57 t57Var2 = this.B5;
                        if (t57Var2 != null) {
                            cv1Var.B5 = t57Var2;
                        } else {
                            y57 y57Var5 = this.F5;
                            if (y57Var5 != null) {
                                cv1Var.B5 = S6(y57Var5.c1());
                            }
                        }
                        y57 y57Var6 = this.C5;
                        if (y57Var6 != null) {
                            cv1Var.C5 = y57Var6;
                        } else {
                            y57 y57Var7 = this.m4;
                            if (y57Var7 != null) {
                                cv1Var.C5 = y57Var7;
                            }
                        }
                        cv1Var.dc = new jm1(this, (byte) 22);
                        cv1Var.dc(this.F5, this.D5);
                    } else {
                        cv1Var.bc(arrayList2);
                    }
                    if (cv1Var.l6 == a() && !gl.P1()) {
                        removeSelfFromStack();
                        return true;
                    }
                    return true;
                }
                dk3Var.finishFragment();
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
        String M0 = sc6.M0(2131745030, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(sc6.a0("SlowModeHint", null, 2131745031, slowModeTimer));
        b00.u(null, 2131747550, alertDialog$Builder, null);
        return false;
    }

    public final void q6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.q6(int, java.lang.Object[]):void");
    }

    public final int q7(int i) {
        SparseIntArray sparseIntArray = this.j5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Dd;
            Dd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void q8(nj njVar, Runnable runnable) {
        if (!this.isFinished) {
            if (nj.n(wza.u(this.currentAccount, njVar.a).m()).b < njVar.b) {
                oj ojVar = njVar.a;
                if (ojVar == oj.a) {
                    new r1b(getParentActivity(), getResourceProvider(), njVar.a(), 13, pp4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (ojVar == oj.b) {
                    new hkb(getParentActivity(), getResourceProvider(), njVar, null).show();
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
        d2d b = d2d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, j7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
            return;
        }
        String E1 = ce7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            ce7.s1(this.currentAccount);
            ce7.f5(E1, this);
            return;
        }
        xw0 xw0Var = new xw0(getParentActivity(), getResourceProvider());
        xw0Var.B(false);
        xw0Var.C0 = true;
        xw0Var.m0 = getParentActivity();
        xw0Var.x(this, b);
        xw0Var.show();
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
                    y57 y57Var = (y57) sparseArrayArr[i2].valueAt(i3);
                    if (y57Var.C4()) {
                        i = 3;
                    } else if (y57Var.S3()) {
                        if (y57Var.Y3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (y57Var.z3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            fe2 fe2Var = this.wa;
            if (fe2Var != null && fe2Var.d()) {
                this.wa.setHiddenByScroll(true);
            }
            Bundle j = me4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            dk3 dk3Var = new dk3(j);
            dk3Var.E2 = this;
            presentFragment(dk3Var);
            return;
        }
        if (Z7()) {
            if (a() > 0) {
                M0 = sc6.M0(2131750486, null);
            } else if (fd2.T(this.e) && !this.e.megagroup) {
                M0 = sc6.M0(2131750488, null);
            } else {
                M0 = sc6.M0(2131750487, null);
            }
        } else {
            M0 = sc6.M0(2131750489, null);
        }
        if (z) {
            jh5 jh5Var = this.z2;
            if (jh5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    jh5Var = w4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = jh5Var;
                } else {
                    return;
                }
            }
            jh5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().j(11), true);
            return;
        }
        jh5 jh5Var2 = this.A2;
        if (jh5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            jh5Var2 = w4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = jh5Var2;
        }
        jh5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final void qb() {
        rb(false, null);
    }

    public final void qc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ce7.s1(this.currentAccount).l4.r2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!pdc.h(this.currentAccount).p() && !ce7.s1(this.currentAccount).M3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = ce7.s1(i3).l4.x3.i;
                } else {
                    d = ce7.s1(i3).l4.y3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new qac(gl.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    e31 b0 = e31.b0(this);
                    if (z) {
                        i = 2131743449;
                    } else {
                        i = 2131751305;
                    }
                    String M0 = sc6.M0(i, null);
                    if (z) {
                        i2 = 2131743448;
                    } else {
                        i2 = 2131751304;
                    }
                    w21 I = b0.I(2131624207, M0, gl.H2(gl.O2(sc6.M0(i2, null), -1, 2, new kl1(this, z, (byte) 1), null), spannableString, "%d"));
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
            bg5.a(this.currentAccount).b(this.d4).a();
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

    public final void r5(Runnable runnable, nj njVar, boolean z) {
        if (njVar != null && z) {
            tu0 tu0Var = new tu0(this, njVar, runnable, (byte) 29);
            wza u = wza.u(this.currentAccount, njVar.a);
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

    public final int r7(int i) {
        SparseIntArray sparseIntArray = this.i5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Dd;
            Dd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void r8(TLRPC.Document document) {
        this.L4.put(document, 0);
        eaa.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, W6(), 0L, j7(), this.y5);
    }

    public final void r9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, y57 y57Var, int i2, int i3, y57 y57Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.fd = true;
            this.A0.k1();
            Bundle bundle = new Bundle();
            final long B0 = y57.B0(((y57) arrayList.get(0)).k);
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
                cv1Var.d8 = i;
            }
            if (y57Var != null && (messageReplies = y57Var.k.replies) != null && (messageReplies2 = cv1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (y57Var != null && (tL_messageReactions = y57Var.k.reactions) != null) {
                cv1Var.m4.k.reactions = tL_messageReactions;
            }
            kq6 kq6Var = new kq6(this, new boolean[]{false}, i2, cv1Var, (byte) 12);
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
                ep7.f(this.currentAccount).a(new dq1(this, classGuid, kq6Var, cv1Var), ep7.C);
                final int i7 = i4;
                Utilities.d.c(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        cv1 cv1Var2 = cv1.this;
                        ce7 messagesController = cv1Var2.getMessagesController();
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
                        messagesController.U3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((y57) b00.g(1, arrayList)).e1(), 1, false, 0, true, cv1Var2.x4, null);
                    }
                });
                return;
            }
            kq6Var.run();
            return;
        }
        this.ed = 0;
        this.fd = false;
        this.A0.k1();
        if (y57Var2 != null) {
            va(y57Var2);
        } else if (getParentActivity() != null) {
            e31.b0(this).t(sc6.M0(2131752292, null), this.Ca).j();
        }
    }

    public final void ra(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        y57 y57Var;
        c67 c67Var = this.x5;
        if (c67Var != null && this.db == null) {
            TLRPC.Peer peer = null;
            if (c67Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                y57 y57Var2 = this.F5;
                if (y57Var2 == this.m4) {
                    y57Var = null;
                } else {
                    y57Var = y57Var2;
                }
                c67Var.e(i2, webPage, fieldText, y57Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.Qb = this.a0.o3;
                Context context = this.m1.getContext();
                ll0 ll0Var = this.R8;
                c67 c67Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                av1 av1Var = this.Ca;
                ru1 ru1Var = this.D5;
                if (ru1Var != null && ru1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                ms1 ms1Var = new ms1(this, context, this, ll0Var, c67Var2, user, chat, i3, av1Var, i, z);
                this.db = ms1Var;
                this.x5.x = ms1Var;
                TLRPC.ChatFull chatFull = this.r8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Fa) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Fa.peers.get(0).peer;
                }
                this.db.setSendAsPeer(peer);
                o5();
                this.m1.addView(this.db);
                if (this.Qb) {
                    pr1 pr1Var = this.a0;
                    pr1Var.U0 = true;
                    py1 py1Var = pr1Var.V0;
                    if (py1Var != null) {
                        py1Var.s(true);
                    }
                    this.a0.h2();
                    this.S3 = true;
                }
                gl.h3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void rb(boolean z, jm1 jm1Var) {
        ArrayList arrayList;
        int i;
        if (this.A0.W1) {
            return;
        }
        this.xb = 0;
        this.yb = Integer.MIN_VALUE;
        this.b5 = 0;
        this.gc = 0;
        this.c5 = false;
        this.p9.l(0);
        if (this.W6[0] && this.Z7 == 0 && this.M7 == 0) {
            this.y1.d(false);
            if (this.C0.H0() == 0) {
                this.E9 = false;
                cd();
                cb();
                Fd(false);
                return;
            }
            this.D0.O();
            nu1 nu1Var = this.kb;
            nu1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.M6;
                if (i2 >= arrayList.size() || !((y57) arrayList.get(i2)).q4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long c1 = ((y57) arrayList.get(i2)).c1();
                while (c1 != 0 && (i = i2 + 1) < arrayList.size() && c1 == ((y57) arrayList.get(i)).c1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            vr1 vr1Var = this.p9;
            nu1Var.b = i2;
            nu1Var.d = 0;
            boolean z2 = !z;
            nu1Var.c = z2;
            vr1Var.k(i2, 0, z2, true);
            this.E9 = false;
            cd();
            return;
        }
        hd hdVar = this.fc;
        if (hdVar != null) {
            hdVar.dismiss();
        }
        ed(false);
        if (jm1Var != null) {
            jm1Var.run();
        } else {
            gb();
            hd hdVar2 = new hd(3, this.Ca, getParentActivity());
            this.fc = hdVar2;
            hdVar2.setOnCancelListener(this.Ka);
            this.fc.q(1000L);
        }
        this.r9 = this.n6;
        this.t9 = false;
        this.s9 = 0;
        this.u9 = false;
        ArrayList arrayList2 = this.z6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.n6));
        gl.e3(new jm1(this, (byte) 28), 0L);
    }

    public final void rc(boolean z) {
        if (this.R != null) {
            if (!gl.P1() && !this.v4 && this.f == null) {
                Boolean bool = this.Ub;
                if (bool == null) {
                    bool = Boolean.valueOf(l96.e(360928));
                    this.Ub = bool;
                }
                if (bool.booleanValue()) {
                    this.Tb = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && kha.c()) {
                if (z == this.Tb) {
                    return;
                }
                this.Tb = z;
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
            this.Tb = z;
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
            if (this.g4 == 3 && e7() == 2666000) {
                this.H0.setText(sc6.M0(2131753867, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                Zc();
                qhb qhbVar = this.s1;
                if (qhbVar != null) {
                    qhbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !fd2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!fd2.p(chat2) && !fd2.u(chat2) && !fd2.s(chat2) && !fd2.v(chat2) && !fd2.l(chat2) && !fd2.o(chat2) && !fd2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!fd2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (fd2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = pqb.Fi;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, gl.M(14.0f), gl.M(14.0f));
                                    in2 in2Var = new in2(null, mutate, gl.M(-6.0f), gl.M(-6.0f));
                                    int M = gl.M(14.0f);
                                    int M2 = gl.M(14.0f);
                                    in2Var.e = M;
                                    in2Var.f = M2;
                                    int M3 = gl.M(14.0f);
                                    int M4 = gl.M(14.0f);
                                    in2Var.h = M3;
                                    in2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(sc6.M0(2131753566, null)));
                                    spannableStringBuilder.setSpan(new fp4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(in2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = pqb.i6;
                                    nrb.R(textView, pqb.g0(0, pqb.w0(null, i2, false)), null, nrb.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new nl1(this, (byte) 1));
                                } else {
                                    this.H0.setText(sc6.M0(2131749297, null));
                                }
                            } else {
                                boolean C1 = gl.C1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (C1) {
                                    textView2.setText(sc6.M0(2131745317, null));
                                } else {
                                    textView2.setText(sc6.a0("SendMessageRestricted", null, 2131745318, sc6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            Zc();
                            qhb qhbVar2 = this.s1;
                            if (qhbVar2 != null) {
                                qhbVar2.f();
                            }
                        }
                    }
                }
                T5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(sc6.M0(2131751086, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        ck9.r("AwaitingEncryption", null, 2131753742, new Object[]{b00.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(sc6.M0(2131751085, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                        this.a0.setFieldText("");
                        getMediaDataController().F(this.l6, this.s4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.T.setVisibility(4);
                            if (!this.inPreviewMode && !this.nb && this.g4 != 3) {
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
                    gl.u1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.n8 = bundle.getString("path");
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    public final void s5() {
        if (this.O3 != null) {
            return;
        }
        ns1 ns1Var = new ns1(this, getParentActivity(), this, this.Ca);
        this.O3 = ns1Var;
        this.m1.addView(ns1Var, 17, que.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void s6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.s6(int, java.lang.Object[]):void");
    }

    public final float s7(float f) {
        cv1 cv1Var = this.Ba;
        if (cv1Var != null) {
            this = cv1Var;
        }
        zz1 zz1Var = this.b1;
        if (zz1Var == null) {
            return 0.0f;
        }
        return zz1Var.c(f);
    }

    public final void s8(TLRPC.Document document) {
        this.L4.put(document, 0);
        eaa.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, W6(), 0L, j7(), this.y5);
    }

    public final void s9(long j, long j2) {
        wp0.b(this.currentAccount).h(j, j2, false);
        this.Dc = null;
    }

    public final void sa(String str, boolean z) {
        boolean z2;
        mr1 mr1Var;
        r7 r7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                c6();
                jh5 jh5Var = this.K1;
                if (jh5Var != null && jh5Var.W) {
                    jh5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                jh5 jh5Var2 = this.L1;
                if (jh5Var2 != null && jh5Var2.W) {
                    jh5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    gl.e3(new jl1(this, str, (byte) 3), 200L);
                    return;
                }
                this.J3 = str;
                this.I3 = str;
                boolean contains = str.contains("@");
                c5(true);
                if (!this.actionBar.o0) {
                    this.wd.a(true, true);
                    r7 r7Var2 = this.j0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    q6 q6Var = this.g0;
                    if (q6Var != null) {
                        q6Var.e(8);
                    }
                    hr2 hr2Var = this.f0;
                    if (hr2Var != null) {
                        hr2Var.b(false);
                    }
                    if ((this.s4 == 0 || (i = this.g4) == 3 || i == 8) && (r7Var = this.k0) != null) {
                        r7Var.setVisibility(0);
                    }
                    r7 r7Var3 = this.p0;
                    if (r7Var3 != null && this.ia) {
                        r7Var3.setVisibility(8);
                    }
                    q6 q6Var2 = this.q0;
                    if (q6Var2 != null && this.ja) {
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
                if (!contains && !z && (!fd2.V(this.e) || !fd2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    bg5.a(i3).b(3).a();
                } else {
                    bg5 a = bg5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                kr1 kr1Var = this.F1;
                if (kr1Var != null) {
                    kr1Var.h.clear();
                }
                r7 r7Var6 = this.k0;
                if (r7Var6 != null) {
                    this.Zc = true;
                    r7Var6.G(false);
                    this.Zc = false;
                }
                r7 r7Var7 = this.k0;
                if (r7Var7 != null) {
                    r7Var7.setSearchFieldCaption(null);
                    this.k0.P(str, false);
                    this.k0.setSearchFieldHint(sc6.M0(2131745483, null));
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
                bg5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof kv1) {
                    ((kv1) currentView).a.qd(this.J3);
                }
            }
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        jm1 jm1Var = this.Oa;
        if (jm1Var != null) {
            gl.r(jm1Var);
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null && this.m1 != null && pr1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
            this.Na = this.m1.getKeyboardHeight();
        } else {
            this.Na = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.n8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb(int r26, int r27, boolean r28, int r29, boolean r30, int r31, java.lang.Integer r32, byte[] r33, java.lang.Runnable r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.sb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void sc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = sc6.M0(2131752630, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752631, null);
        alertDialog$Builder.j(sc6.M0(2131746040, null), new gl1(this, (byte) 6));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        showDialog(hdVar);
    }

    public final void sd() {
        boolean z;
        int i;
        int i2;
        q57 q57Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<y57> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    y57 y57Var = (y57) sparseArrayArr[i4].valueAt(i5);
                    if (y57Var.z2()) {
                        t57 u7 = u7(y57Var);
                        if (u7 != null) {
                            q57Var = u7.d(y57Var);
                        } else {
                            q57Var = null;
                        }
                        if (q57Var != null) {
                            if (!q57Var.h) {
                            }
                        }
                    }
                    arrayList.add(y57Var);
                }
            }
            is1 is1Var = this.Nb;
            if (is1Var != null) {
                is1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Nb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                is1 is1Var2 = this.Nb;
                if (isEmpty) {
                    i2 = 2131745592;
                } else {
                    i2 = 2131745591;
                }
                is1Var2.setHint(sc6.M0(i2, null));
                gl.e3(new my(this, (byte) 3), 120L);
            } else {
                z = !q69.f(arrayList).isEmpty();
            }
            r7 j = this.actionBar.q(null).j(28);
            if (j != null) {
                if (z) {
                    i = 2131231905;
                } else {
                    i = 2131231907;
                }
                m49 m49Var = j.y;
                if (m49Var != null && j.E != i) {
                    j.E = i;
                    gl.M3(m49Var, i);
                }
            }
        }
        if (this.wa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                arrayList2.add((y57) sparseArray.valueAt(i6));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                arrayList2.add((y57) sparseArray2.valueAt(i7));
            }
            this.wa.setSelectedMessages(arrayList2);
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            r6 u = aVar.u();
            if (this.inMenuMode) {
                i = 8;
            } else {
                i = 0;
            }
            u.setVisibility(i);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        boolean z2;
        boolean z3;
        yq1 yq1Var;
        y57 y57Var;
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
                this.ja = !this.inPreviewMode;
                this.q0.e(0);
            } else {
                this.ja = false;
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
            sq1Var2.setLayoutParams(que.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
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
        qhb qhbVar = this.s1;
        if (qhbVar != null) {
            if (this.r5 && !z && ((pr1Var = this.a0) == null || !pr1Var.o4)) {
                i2 = 0;
            }
            qhbVar.setVisibility(i2);
        }
        hr1 hr1Var = this.X1;
        if (hr1Var != null) {
            ViewPropertyAnimator animate = hr1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(t43.f).start();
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
                boolean z5 = childAt instanceof ec2;
                if (z5) {
                    y57Var = ((ec2) childAt).getMessageObject();
                } else if (childAt instanceof fl1) {
                    y57Var = ((fl1) childAt).getMessageObject();
                } else {
                    y57Var = null;
                }
                if (y57Var != null && (message = y57Var.k) != null && message.media_unread && message.mentioned) {
                    if (!y57.Q4(message) && !y57Var.g4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            lc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        ce7 messagesController = getMessagesController();
                        int e1 = y57Var.e1();
                        if (fd2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, e1, this.l6);
                        y57Var.k.media_unread = false;
                    }
                    if (z5) {
                        ec2 ec2Var = (ec2) childAt;
                        ec2Var.setHighlighted(false);
                        ec2Var.r3();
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
            if (!z && !this.nb) {
                z3 = true;
            } else {
                z3 = false;
            }
            jr1Var.setEnabled(z3);
        }
        jr1 jr1Var2 = this.o2;
        if (jr1Var2 != null) {
            if (!z && !this.nb) {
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
            if (this.inBubbleMode || this.nb || this.inPreviewMode) {
                z4 = false;
            }
            qt1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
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
            D5();
            zi8 zi8Var = this.zd;
            if (zi8Var != null) {
                zi8Var.setAnimatedVisibility(this.td.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                fm0 fm0Var = this.ud;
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
                c4c c4cVar = this.g2;
                if (c4cVar != null) {
                    c4cVar.setAlpha(f4);
                    c4c c4cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    c4cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                yc ycVar = this.Z3;
                fm0 fm0Var2 = this.vd;
                if (ycVar != null) {
                    float f5 = fm0Var2.e;
                    ycVar.setAlpha(f5);
                    yc ycVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    ycVar2.setVisibility(i6);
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

    public final void t5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.xc > 1000) {
            z = true;
        }
        jm1 jm1Var = this.yc;
        gl.r(jm1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        gl.e3(jm1Var, j);
    }

    public final void t6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.t6(java.lang.Object[]):void");
    }

    public final float t7(y3c y3cVar) {
        float f;
        c4c c4cVar = this.g2;
        if (c4cVar != null) {
            float M = gl.M(7.0f);
            float h = c4cVar.h(y3cVar);
            if (y3cVar == y3c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (gl.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void t8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            b2b.m1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void t9(y57 y57Var, Long l, Runnable runnable) {
        wza.v(this.currentAccount, false).k0(y57Var, l.longValue(), runnable, false);
    }

    public final boolean ta(String str, ec2 ec2Var, CharacterStyle characterStyle, int i, int i2) {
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
        if (ec2Var != null && (characterStyle != null || i2 != 1)) {
            cv1Var = this;
            tm1Var = new tm1(cv1Var, i, i2, characterStyle, ec2Var);
        } else {
            cv1Var = this;
            tm1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (fd2.K(cv1Var.e, false) != null) {
                try {
                    if (Ed == null) {
                        Ed = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Fd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Ed.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (fd2.O(matcher.group(2), cv1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = kj8.g(parse);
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
                                if (fd2.c0(cv1Var.e) && i3 != cv1Var.c()) {
                                    return false;
                                }
                                cv1Var.L7 = true;
                                if (cv1Var.g4 == 2) {
                                    cv1Var.o9.c0(parseInt);
                                    cv1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                cv1Var.Q7 = U;
                                if (U >= 0) {
                                    cv1Var.R7 = parseInt;
                                }
                                cv1Var.sb(parseInt, i, true, 0, false, 0, num, g, tm1Var);
                                return true;
                            }
                            cv1Var2 = cv1Var;
                        } catch (Exception e) {
                            e = e;
                            yc4.g(e, true);
                            return z;
                        }
                    } else {
                        cv1Var2 = cv1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Fd.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (fd2.O(matcher2.group(2), cv1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        cv1Var2.y8 = queryParameter2;
                                        cv1Var2.Z4(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (fd2.O(lowerCase, cv1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (cv1Var2.g4 == 2) {
                            cv1Var2.o9.c0(intValue3);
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
                    Pattern pattern = Gd;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Gd = pattern;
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
                    byte[] g2 = kj8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (fd2.c0(cv1Var3.e) && (f = cv1Var3.getMessagesController().h4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = cv1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    cv1Var3.L7 = true;
                    if (cv1Var3.g4 == 2) {
                        cv1Var3.o9.c0(parseInt2);
                        cv1Var3.finishFragment();
                        return true;
                    }
                    cv1Var3.sb(parseInt2, i, true, 0, false, 0, num2, g2, tm1Var);
                    return true;
                } catch (Exception e4) {
                    yc4.g(e4, true);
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
                pa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            cv1 cv1Var4 = cv1Var;
            cv1Var4.L7 = true;
            if (cv1Var4.g4 == 2) {
                cv1Var4.o9.c0(intValue9);
                cv1Var4.finishFragment();
                return true;
            }
            cv1Var4.sb(intValue9, i, true, 0, false, 0, null, null, tm1Var);
            return true;
        }
    }

    public final void tb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.tb(java.lang.CharSequence, boolean):void");
    }

    public final void tc() {
        String str;
        if (this.wc != null) {
            return;
        }
        if (this.F5 != null) {
            str = getMessagesController().c1(this.F5.R1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = sc6.M0(2131743458, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(sc6.a0(null, null, 2131743459, str));
        alertDialog$Builder.j(sc6.M0(2131751292, null), new gl1(this, (byte) 15));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new gl1(this, (byte) 16));
        hdVar.setOnDismissListener(new ml1(this, (byte) 7));
        this.wc = alertDialog$Builder.o();
    }

    public final void td() {
        yz1 yz1Var;
        q6 q6Var;
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            if (this.g4 != 1 && !this.v4 && !f8()) {
                yz1Var = null;
            } else {
                yz1Var = this.y1;
            }
            pr1Var.setSideButtonsForAttach(yz1Var);
            boolean f8 = f8();
            if (this.Kb != f8) {
                this.Kb = f8;
                r7 r7Var = this.j0;
                if ((r7Var != null && r7Var.getVisibility() == 0) || ((q6Var = this.g0) != null && q6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.z()) {
                        if (this.a0.L0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !f8()) {
                            q6 q6Var2 = this.g0;
                            if (q6Var2 != null) {
                                q6Var2.e(0);
                            }
                            r7 r7Var2 = this.j0;
                            if (r7Var2 != null) {
                                r7Var2.setVisibility(8);
                            }
                            hr2 hr2Var = this.f0;
                            if (hr2Var != null) {
                                hr2Var.b(true);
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
                            hr2 hr2Var2 = this.f0;
                            if (hr2Var2 != null) {
                                hr2Var2.b(false);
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
        int t7 = (int) (t7(y3c.c) + this.U.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f));
        this.Z.setFadeZoneBottom(t7);
        int b = bwe.b(gl.M(36.0f) + (this.m1.getMeasuredHeight() - t7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Jd;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.Ya, this.A0.getMeasuredWidth(), gl.M(36.0f) + ((this.A0.getMeasuredHeight() - this.Za) - t7));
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
                    daa daaVar = (daa) arrayList3.get(i3);
                    if (daaVar.m == null && daaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((daa) arrayList3.get(0)).d)) {
                    caa b = caa.b(((daa) arrayList3.get(0)).d, cv1Var2.l6, cv1Var2.F5, cv1Var2.m4, null, false, ((daa) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = cv1Var2.W6();
                    eaa.B(cv1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                daa daaVar2 = (daa) arrayList3.get(i4);
                if (daaVar2.m != null && daaVar2.k == null) {
                    k5 accountInstance = cv1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = daaVar2.m;
                    HashMap hashMap = daaVar2.n;
                    int i5 = i4;
                    eaa.R(i, cv1Var2.l6, 0L, cv1Var2.j7(), accountInstance, cv1Var2.D5, cv1Var2.F5, cv1Var2.m4, cv1Var2.W6(), hashMap, botInlineResult, null, cv1Var2, z);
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
                cv1Var3.E6(((daa) arrayList4.get(0)).d, ((daa) arrayList4.get(0)).i);
                eaa.W(cv1Var3.getAccountInstance(), arrayList4, cv1Var3.l6, cv1Var3.F5, cv1Var3.m4, null, cv1Var3.D5, false, true, cv1Var3.H5, null, z, i, 0, ((daa) arrayList4.get(0)).t, null, cv1Var3.W6(), 0L, false, 0L, cv1Var3.j7(), cv1Var3.y5, null, false);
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

    public final t57 u7(y57 y57Var) {
        if (y57Var.c1() != 0) {
            t57 t57Var = (t57) this.P6.f(y57Var.c1());
            if (t57Var == null || (t57Var.d.size() > 1 && t57Var.d(y57Var) != null)) {
                return t57Var;
            }
            return null;
        }
        return null;
    }

    public final void u8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, fo1 fo1Var) {
        String str4;
        z5c z5cVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            in1 in1Var = new in1(this, (byte) 19);
            String[] strArr = i6c.R1;
            if (parentActivity == null) {
                z5cVar = null;
            } else {
                z5c z5cVar2 = new z5c(parentActivity, str, str4, inputPeer, i2, richMessage, in1Var);
                z5cVar2.O0(z);
                z5cVar2.M1 = this;
                z5cVar2.N1 = fo1Var;
                if (getParentActivity() != null) {
                    showDialog(z5cVar2);
                }
                z5cVar = z5cVar2;
            }
            z5cVar.p0 = false;
            L5(false);
            SharedPreferences sharedPreferences = ce7.s1(this.currentAccount).X3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                yd(true);
            }
        }
    }

    public final void u9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        ij.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ua(y57 y57Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = y57Var.k.peer_id;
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
        bundle.putInt("message_id", y57Var.L1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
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
                String M0 = sc6.M0(2131745486, null);
                SpannableString spannableString = new SpannableString(me4.y(M0, " ", str));
                spannableString.setSpan(new fp4(pqb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                ot6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void uc(View view, CharSequence charSequence, boolean z) {
        jh5 jh5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((jh5Var = this.B2) != null && jh5Var.W)) {
                this.B2.u(gl.T2(sc6.a0("SlowModeHint", null, 2131745031, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void ud(boolean z, boolean z2) {
        boolean z3;
        y57 y57Var;
        rrc rrcVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof fl1) {
                        fl1 fl1Var = (fl1) childAt;
                        y57 messageObject = fl1Var.getMessageObject();
                        if (this.d8 != Integer.MAX_VALUE && messageObject != null && messageObject.e1() == this.d8 && fl1Var.U()) {
                            trc trcVar = fl1Var.J0;
                            if (!trcVar.h0 && (trcVar.e0 == 0 || (rrcVar = trcVar.d0) == null || rrcVar.c())) {
                                trcVar.e();
                                rrc rrcVar2 = trcVar.d0;
                                rrcVar2.v = 600L;
                                rrcVar2.b = -1L;
                                rrcVar2.c = -1L;
                                trcVar.e0 = SystemClock.elapsedRealtime();
                                trcVar.f0 = false;
                                trcVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof ec2) {
                        ec2 ec2Var = (ec2) childAt;
                        y57 messageObject2 = ec2Var.getMessageObject();
                        if (this.J8 != null && ((messageObject2.g4() || y57.K4(messageObject2.k)) && !messageObject2.S4() && MediaController.z().H(messageObject2))) {
                            ImageReceiver photoImage = ec2Var.getPhotoImage();
                            this.J8.setTranslationX(ec2Var.getX() + photoImage.L0);
                            this.J8.setTranslationY((this.A0.getY() + ((ec2Var.getY() + ec2Var.getPaddingTop()) + photoImage.M0)) - this.J8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.J8.getLayoutParams();
                            boolean g4 = messageObject2.g4();
                            sr1 sr1Var = this.J8;
                            if (g4) {
                                sr1Var.setTag(2131296593, null);
                                if (layoutParams.width != gl.c3(e8(), T7()) || layoutParams.height != gl.c3(e8(), T7())) {
                                    int c3 = gl.c3(e8(), T7());
                                    layoutParams.height = c3;
                                    layoutParams.width = c3;
                                    this.L8.setResizeMode(0);
                                    this.J8.setLayoutParams(layoutParams);
                                }
                                float c32 = (gl.c3(e8(), T7()) + (gl.x << 1)) / gl.c3(e8(), T7());
                                float c33 = ec2Var.getPhotoImage().N0 / gl.c3(e8(), T7());
                                if (this.J8.getScaleX() != c33) {
                                    this.J8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.J8.setPivotX(0.0f);
                                this.J8.setPivotY(0.0f);
                                this.J8.setScaleX(c33);
                                this.J8.setScaleY(c33);
                                this.M8.setScaleX(c32);
                                this.M8.setScaleY(c32);
                            } else {
                                sr1Var.setTag(2131296593, photoImage);
                                if (layoutParams.width != photoImage.N0 || layoutParams.height != photoImage.O0) {
                                    this.L8.setResizeMode(3);
                                    layoutParams.width = (int) photoImage.N0;
                                    layoutParams.height = (int) photoImage.O0;
                                    this.J8.setLayoutParams(layoutParams);
                                }
                                this.M8.setScaleX(1.0f);
                                this.M8.setScaleY(1.0f);
                            }
                            this.fragmentView.invalidate();
                            this.J8.invalidate();
                            z3 = true;
                        }
                    }
                    i++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (z && this.J8 != null && (y57Var = MediaController.z().v0) != null && y57Var.T == 0) {
                if (!z3) {
                    if (this.B3 && y57.K4(y57Var.k)) {
                        MediaController.z().m(true, true, false, false);
                        return;
                    }
                    this.J8.setTranslationY((-gl.c3(e8(), T7())) - 100);
                    this.fragmentView.invalidate();
                    if (y57Var.g4() || y57.K4(y57Var.k)) {
                        if (!this.B3 && MediaController.z().I0 == null) {
                            if (z2) {
                                I(y57Var.e1(), 0, 0, 0, false, true);
                                return;
                            }
                            return;
                        }
                        MediaController.z().n0(false);
                        return;
                    }
                    return;
                }
                MediaController.z().n0(true);
                if (!y57Var.g4() && !this.N8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    @Override
    public final void v0(float f, int i) {
        if (i == 2 && f == 0.0f) {
            zi8 zi8Var = this.zd;
            if (zi8Var != null) {
                this.m1.removeView(zi8Var);
                this.zd = null;
            }
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.o1();
            }
        }
    }

    public final void v5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.wd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float S1 = gl.S1(0.95f, 1.0f, actionModeFactor);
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

    public final float v7(ec2 ec2Var, float f) {
        int[] iArr = this.Wb;
        ec2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void v8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, fo1 fo1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            i6c.Q0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, fo1Var, new in1(this, (byte) 20)).p0 = false;
            L5(false);
            SharedPreferences sharedPreferences = ce7.s1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                yd(true);
            }
        }
    }

    public final void v9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        ep7 f = ep7.f(this.currentAccount);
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
        f.k(ep7.v, arrayList, valueOf, bool, bool);
    }

    public final void va(y57 y57Var) {
        if (cec.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = y57Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                I(messageFwdHeader.saved_from_msg_id, y57Var.e1(), 0, 0, true, true);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = y57Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", y57Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new cv1(bundle));
        }
    }

    public final void vb(View view, y57 y57Var, q69 q69Var, View view2, float f, float f2, e79 e79Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        e79 e79Var2;
        String str;
        TLRPC.Document e;
        y57 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        jf0 jf0Var;
        zxa zxaVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!W7() && y57Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (e79Var != null && e79Var.a) {
                L5(true);
                if (view == null) {
                    jf0Var = K6(y57Var.e1(), true);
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
                    TLRPC.Message message2 = y57Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -pza.b(y57Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        e31 b0 = e31.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624223, 36, gl.T2(sc6.a0(null, null, 2131744681, str2))).k(true);
                        return;
                    }
                    uza uzaVar = wza.v(this.currentAccount, false).B;
                    if (uzaVar != null) {
                        uzaVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    s2b s2bVar = new s2b(parentActivity, i3, j2, this, y57Var, arrayList, z6, false, 0L, this.Ca);
                    y57Var.e1();
                    s2bVar.P1 = this;
                    s2bVar.Q1 = jf0Var;
                    s2bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -pza.b(y57Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    e31 b02 = e31.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624223, 36, gl.T2(sc6.a0(null, null, 2131744681, str2))).k(true);
                    return;
                }
                uza c0 = wza.v(this.currentAccount, false).c0(y57Var, this, 1L, true, true, null);
                if (c0 != null && (jf0Var instanceof jf0)) {
                    if (this.md == null) {
                        this.md = new zxa(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        zxaVar = null;
                    } else {
                        ViewParent parent = this.md.getParent();
                        zxa zxaVar2 = this.md;
                        if (parent != layoutContainer) {
                            gl.C2(zxaVar2);
                            layoutContainer.addView(this.md, que.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(zxaVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.md.bringToFront();
                        }
                        zxaVar = this.md;
                    }
                    zxaVar.setMessageCell((jf0) jf0Var);
                    c0.o = zxaVar;
                    zxaVar.J = false;
                    zxaVar.b(1.0f, null);
                    jf0Var.getLocationInWindow(new int[2]);
                    zxaVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (jf0Var instanceof ec2) {
                        i = ((ec2) jf0Var).W;
                    } else {
                        i = 0;
                    }
                    zxaVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = y57Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new an8((e) this, 24, true).show();
            } else {
                if (y57Var.w2() && e79Var != null) {
                    for (int i4 = 0; i4 < y57Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = y57Var.k.reactions.results.get(i4);
                        if (e79Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !fd2.V(chat) && !fd2.w(26, this.e)) {
                    ks2.v(null, 2131745311, e31.b0(this), 2131624007, 36);
                    return;
                }
                a79.b(false);
                int size = y57Var.y0().size();
                boolean G5 = y57Var.G5(e79Var, z2);
                int e1 = y57Var.e1();
                long c1 = y57Var.c1();
                ej6 ej6Var = this.P6;
                if (ej6Var.f(c1) != null && (b = ((t57) ej6Var.f(y57Var.c1())).b(9)) != null) {
                    e1 = b.e1();
                }
                int i5 = e1;
                if (G5) {
                    jf0 K6 = K6(i5, true);
                    if (!kha.s1 && K6 != null && e79Var != null && !getUserConfig().p() && size == 1) {
                        kha.B(true);
                        long j4 = e79Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(i7).r.get(e79Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = vl.e(i7, j4);
                        }
                        if (e != null) {
                            w21 q = e31.b0(this).q(e, sc6.M0(2131752175, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (q69Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        a79.d(this, q69Var, K6, view2, f, f2, e79Var, i8, i2);
                    }
                }
                if (G5 && e79Var != null && (str = e79Var.f) != null) {
                    gl.h2(sc6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(y57Var.y0());
                eaa sendMessagesHelper = getSendMessagesHelper();
                if (G5) {
                    e79Var2 = e79Var;
                } else {
                    e79Var2 = null;
                }
                aq1 aq1Var = new aq1(this, z4, z, i5, G5, q69Var, f, f2, e79Var, y57Var);
                this.Yc = aq1Var;
                sendMessagesHelper.r0(y57Var, arrayList2, e79Var2, z2, z3, this, aq1Var);
                if (z || z4) {
                    Xc(y57Var, true);
                    this.Yc.run();
                }
                if (!z4) {
                    gl.e3(this.Yc, 50L);
                }
            }
        }
    }

    public final void vc(i87 i87Var) {
        if (this.H5 == null) {
            return;
        }
        new h87(getParentActivity(), this.currentAccount, this.l6, i87Var, this, getResourceProvider(), 0, new il1(this, (byte) 7)).show();
    }

    public final void vd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.vd(boolean):void");
    }

    public final jh5 w4(float f, int i, int i2, boolean z) {
        long j;
        jh5 jh5Var = new jh5(getParentActivity(), i);
        jh5Var.q(true);
        jh5Var.h = gl.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        jh5Var.d = j;
        jh5Var.U = true;
        jh5Var.e = true;
        jh5Var.j(z);
        jh5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        jh5Var.v0 = gl.M(4.0f);
        jh5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        jh5Var.l(this.L);
        FrameLayout.LayoutParams e = que.e(-1, 150, 55);
        qt1 qt1Var = this.m1;
        if (i2 >= 0) {
            qt1Var.addView(jh5Var, i2, e);
            return jh5Var;
        }
        qt1Var.addView(jh5Var, e);
        return jh5Var;
    }

    public final void w5() {
        boolean z;
        kr1 kr1Var;
        if (this.Ba != null) {
            return;
        }
        int i = 0;
        if (this.vd.e >= 1.0f && ((kr1Var = this.F1) == null || kr1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        vs8 vs8Var = this.m1.M;
        if (!z) {
            i = 4;
        }
        vs8Var.setVisibility(i);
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

    public final float w7(ec2 ec2Var, float f) {
        int[] iArr = this.Wb;
        ec2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void w8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, fo1 fo1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            i6c.Q0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, fo1Var, new in1(this, (byte) 15)).p0 = false;
            L5(false);
            SharedPreferences sharedPreferences = ce7.s1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                yd(true);
            }
        }
    }

    public final void w9() {
        if (!p5(this.a0.getSendButton())) {
            if (getMediaController().H(this.v5)) {
                getMediaController().m(true, true, false, false);
            }
            TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = new TLRPC.TL_messages_sendScheduledMessages();
            tL_messages_sendScheduledMessages.peer = getMessagesController().j1(this.l6);
            if (this.w5 != null) {
                for (int i = 0; i < this.w5.d.size(); i++) {
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((y57) this.w5.d.get(i)).e1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.e1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new pl(this, tL_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean wa(ec2 ec2Var, y57 y57Var) {
        ec2 ec2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        km m;
        Bitmap m2;
        if (ec2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof ec2) {
                    ec2Var2 = (ec2) childAt;
                    if (ec2Var2.getMessageObject().T(y57Var)) {
                        break;
                    }
                }
            }
        }
        ec2Var2 = ec2Var;
        if (y57.K4(y57Var.k)) {
            Db(y57Var, true);
        }
        if (y57.K4(y57Var.k) && !y57Var.D2(true) && kha.x0 && y57Var.B() && !fg3.B(y57.B0(y57Var.k)) && !y57Var.z0 && !y57Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            tc4 fileLoader = getFileLoader();
            TLRPC.Document F0 = y57Var.F0();
            fileLoader.getClass();
            tc4.K.c(new lv2(fileLoader, F0, y57Var, (byte) 27));
        }
        PhotoViewer.q0().T1(null, this, this.Ca);
        y57 y57Var2 = MediaController.z().v0;
        if (ec2Var2 != null && y57Var2 != null && y57.K4(y57Var2.k)) {
            getFileLoader().d0(y57Var2.F0(), false);
            if (y57Var2.T(y57Var) && (m = ec2Var2.getPhotoImage().m()) != null && this.M8 != null && this.J8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.M8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    yc4.g(th, true);
                }
            }
            MediaController.z().m(true, true, false, y57Var2.T(y57Var));
        }
        if (this.g4 == 1 && (y57.K4(y57Var.k) || y57Var.D == 1)) {
            PhotoViewer.q0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                y57 y57Var3 = (y57) this.M6.get(i2);
                if (y57.K4(y57Var3.k) || y57Var3.D == 1) {
                    arrayList.add(0, y57Var3);
                }
            }
            l1 = PhotoViewer.q0().n1(arrayList, arrayList.indexOf(y57Var), this.l6, 0L, c(), this.eb);
        } else {
            PhotoViewer q0 = PhotoViewer.q0();
            if (y57Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = q0.l1(y57Var, this, j, j2, j3, this.eb);
            if (!l1 && z) {
                getFileLoader().g(y57Var.F0());
            }
        }
        G7(false);
        MediaController.z().w0 = null;
        return l1;
    }

    public final void wb() {
        vy6[] vy6VarArr;
        fv1 fv1Var;
        ev1 ev1Var;
        nv1[] nv1VarArr;
        av1 av1Var = this.Ca;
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
                if (childAt instanceof ec2) {
                    ((ec2) childAt).B0(0);
                } else if (childAt instanceof fl1) {
                    ((fl1) childAt).setInvalidateColors(true);
                }
            }
        }
        m8 m8Var = this.h9;
        if (m8Var != null && m8Var.getContentView() != null) {
            View contentView = this.h9.getContentView();
            int themedColor = getThemedColor(pqb.G8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        jg8 jg8Var = this.O2;
        if (jg8Var != null) {
            jg8Var.d();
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
            vs8 vs8Var = this.m1.M;
            if (vs8Var != null) {
                vs8Var.invalidate();
            }
        }
        zz1 zz1Var = this.b1;
        if (zz1Var != null) {
            jl0 jl0Var = zz1Var.s;
            if (jl0Var != null) {
                jl0Var.updateColors();
            }
            pqb.w0(null, pqb.d6, false);
            zz1Var.invalidate();
        }
        qhb qhbVar = this.s1;
        if (qhbVar != null) {
            qhbVar.updateColors();
        }
        sq1 sq1Var2 = this.p1;
        if (sq1Var2 != null && sq1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        ga2 ga2Var = this.U;
        if (ga2Var != null) {
            ga2Var.updateColors();
        }
        yz1 yz1Var = this.y1;
        if (yz1Var != null) {
            for (vy6 vy6Var : yz1Var.e) {
                if (vy6Var != null && (ev1Var = (fv1Var = (fv1) vy6Var.b).b) != null) {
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
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Nb == null) {
            is1 is1Var = new is1(this, this, getParentActivity(), this.currentAccount, this.Ca);
            this.Nb = is1Var;
            is1Var.setPadding(gl.M(4.0f), gl.M(24.0f), gl.M(4.0f), gl.M(0.0f));
            this.Nb.setDelegate(new js1(this));
            this.Nb.setTop(true);
            int i2 = 0;
            this.Nb.setClipChildren(false);
            this.Nb.setClipToPadding(false);
            this.Nb.setVisibility(0);
            is1 is1Var2 = this.Nb;
            if (is1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745592;
            } else {
                i = 2131745591;
            }
            is1Var2.setHint(sc6.M0(i, null));
            this.m1.addView(this.Nb, que.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Nb.m(null, null, true);
            this.Nb.setTranslationY(-gl.M(12.0f));
            this.Nb.setScaleY(0.4f);
            this.Nb.setScaleX(0.4f);
            this.Nb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(t43.h).start();
            sd();
            is1 is1Var3 = this.Nb;
            float f = this.U9;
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

    public final void x4(y57 y57Var, Integer num) {
        y57 y57Var2 = y57Var.C;
        if (y57Var2 != null) {
            int e1 = y57Var2.e1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(e1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(e1, arrayList);
            }
            int e12 = y57Var.e1();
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
        float inputBubbleHeight = this.U.getInputBubbleHeight() + gl.M(15.0f) + t7(y3c.c) + this.w.d();
        pr1 pr1Var = this.a0;
        if (pr1Var != null && (tx1Var = pr1Var.n0) != null) {
            tx1Var.setTranslationY(-inputBubbleHeight);
        }
        hr1 hr1Var = this.X1;
        if (hr1Var != null) {
            if (hr1Var.g()) {
                f = gl.M(5.0f);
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
        ec2 ec2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.a9;
        if (view instanceof ec2) {
            ec2 ec2Var2 = (ec2) view;
            ec2Var2.setInvalidatesParent(z3);
            if (z3) {
                hb(ec2Var2);
            }
        }
        this.m1.invalidate();
        this.A0.invalidate();
        AnimatorSet animatorSet = this.g9;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.g9.cancel();
        }
        this.g9 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float max = Math.max(this.Y8, f);
        float f2 = 1.0f;
        if (z3) {
            this.b9 = 1.0f;
            this.c9 = 0.0f;
            ValueAnimator valueAnimator = this.Xc;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.Z8 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                ww9.d(new rl1(this, (byte) 1));
            }
        } else {
            float f3 = this.Y8;
            this.c9 = f3 / max;
            this.Z8 = false;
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
        this.g9.playTogether(arrayList);
        this.g9.setInterpolator(t43.h);
        this.g9.setDuration(320L);
        View view2 = this.a9;
        if (view2 instanceof ec2) {
            ec2Var = (ec2) view2;
        } else {
            ec2Var = null;
        }
        this.g9.addListener(new qw(this, z3, ec2Var, (byte) 1));
        if (this.a9 != null && this.b9 <= 0.0f) {
            Mb(null);
        }
        this.g9.start();
    }

    public final void x7(boolean z) {
        int i;
        int i2;
        if (this.g4 == 7) {
            bg5 a = bg5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            ag5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                ep7.f(a.a).k(ep7.I0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((y57) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        ot6 mediaDataController = getMediaDataController();
        long j = this.l6;
        long j2 = this.d7;
        int i6 = this.classGuid;
        boolean z2 = this.ob;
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
                if (fd2.j(chat) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (userFull = this.s8) != null) {
                    z = userFull.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                String M0 = sc6.M0(2131743489, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131743490, null);
                alertDialog$Builder.j(sc6.M0(2131743491, null), new gl1(this, (byte) 19));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar);
            } else if (!this.V4.isEmpty()) {
                ce7.s1(this.currentAccount).X3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                fd(0, true);
            }
        }
    }

    public final void x9(t57 t57Var, y57 y57Var, int i, int i2) {
        if (t57Var != null) {
            ArrayList arrayList = t57Var.d;
            if (!arrayList.isEmpty()) {
                eaa.B(this.currentAccount).t((y57) arrayList.get(0), this, i, i2);
                return;
            }
        }
        eaa.B(this.currentAccount).t(y57Var, this, i, i2);
    }

    public final void xa(boolean z) {
        vl5 vl5Var;
        int i;
        if (getParentActivity() != null && (vl5Var = this.parentLayout) != null && vl5Var.getLastFragment() == this && !this.V4.isEmpty()) {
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
                y57 y57Var = (y57) this.X4.get(num);
                y57 y57Var2 = (y57) this.G6[0].get(num.intValue());
                if (y57Var == null) {
                    y57Var = y57Var2;
                } else if (y57Var2 != null) {
                    y57Var.z0 = y57Var2.z0;
                    y57Var.y0 = y57Var2.y0;
                }
                if (y57Var != null) {
                    cv1Var.X4.put(num, y57Var);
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
            cv1Var.s8 = this.s8;
            cv1Var.r8 = this.r8;
            cv1Var.o9 = new ss1(this, cv1Var);
            if (z) {
                presentFragmentAsPreview(cv1Var);
                o5();
                return;
            }
            presentFragment(cv1Var, false);
        }
    }

    public final void xb(TLRPC.Document document) {
        String V;
        if (document == null || (V = y57.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        caa b = caa.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = W6();
        eaa.B(this.currentAccount).q0(b);
        D4();
    }

    public final void xc(y57 y57Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(y57.B0(y57Var.k))) {
            TLRPC.Message message = y57Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = y57Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = y57Var.v;
                    if (y57Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = y57Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && kha.I <= 2 && !this.G9 && this.H9 <= this.a0.getTop() - gl.M(60.0f)) {
                    this.G9 = true;
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    int i = kha.I + 1;
                    kha.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.F9 == null) {
                        us1 us1Var = new us1(this, this.Ca, getParentActivity());
                        this.F9 = us1Var;
                        this.m1.addView(us1Var, que.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.F9.c();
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
                if (!fd2.e0(this.currentAccount, this.e) && !fd2.f0(this.currentAccount, this.f)) {
                    if (!cec.B(this.f) && ((!j8() || this.x4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231949).mutate();
                    int i2 = pqb.H6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(fg3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !cec.D(user)) {
                            drawable = this.p1.c(fg3.c(this.f));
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
                        this.t1.d(sc6.M0(2131743496, null));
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
                            p7Var2.d(sc6.M0(2131748060, null));
                            this.t1.b(2131232420);
                        } else {
                            p7Var2.d(sc6.M0(2131748060, null));
                            this.t1.b(2131232374);
                        }
                    }
                }
                wc2 wc2Var = this.x1;
                if (wc2Var != null) {
                    wc2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    @Override
    public final boolean y() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.y4():void");
    }

    public final void y5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.nb && this.Ba == null) {
                d = gl.n;
            } else {
                d = this.w.d() + t7(y3c.c) + gl.M(16.0f) + this.Za + this.pd;
            }
            int i = (int) this.Q9;
            c4c c4cVar = this.g2;
            if (c4cVar != null) {
                c4cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            kp9 kp9Var = this.z0;
            if (!this.A0.W1 && this.xb == 0) {
                z = true;
            } else {
                z = false;
            }
            yq1 yq1Var = (yq1) kp9Var.b;
            int i2 = (int) d;
            int paddingTop = yq1Var.getPaddingTop();
            int paddingBottom = yq1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = yq1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = yq1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        gl.K(yq1Var, new yd(kp9Var, i3, (byte) 26));
                    }
                }
                yq1Var.setPadding(yq1Var.getPaddingLeft(), i, yq1Var.getPaddingRight(), i2);
            }
            vz1 vz1Var = this.c4;
            if (vz1Var != null) {
                RectF rectF = vz1Var.b;
                rectF.set(t7(y3c.b), i - this.I, 0.0f, d - this.Za);
                vz1Var.c.set(rectF.left, rectF.top, vz1Var.getMeasuredWidth() - rectF.right, vz1Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void y6(Runnable runnable) {
        ep7.f(this.currentAccount).d(runnable);
    }

    public final void y7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.y7():void");
    }

    public final void y8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.Rc) {
                this.Rc = true;
                ce7 messagesController = getMessagesController();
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
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new w97(messagesController, j, rl1Var, (byte) 9));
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
            SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            yd(false);
            dr7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = dr7.p(j2, c, false);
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
            TLRPC.ChatFull chatFull = this.r8;
            if (chatFull != null && chatFull.participants != null) {
                ej6 ej6Var = new ej6();
                while (true) {
                    int size = this.r8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.r8;
                    if (i < size) {
                        ej6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        lu5 lu5Var = new lu5(getParentActivity(), this.currentAccount, ej6Var, this.r8.id, this, this.Ca);
                        lu5Var.f2 = new gl1(this, (byte) 23);
                        lu5Var.show();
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
            lu2 lu2Var = new lu2(bundle);
            lu2Var.P = new gl1(this, (byte) 24);
            presentFragment(lu2Var);
        }
    }

    public final void y9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            ej6 ej6Var = new ej6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new y57(this.currentAccount, tL_message, false, false));
            ej6Var.k(fg3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(ej6Var, new lj1(ej6Var, pVar, (byte) 16), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void ya(long j) {
        int i;
        boolean z;
        vv9 vv9Var;
        if (j != e7()) {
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
                wv9 F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        vv9Var = (vv9) arrayList.get(i2);
                        if (vv9Var.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        vv9Var = null;
                        break;
                    }
                }
                if (vv9Var != null && !vv9Var.i) {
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
            e3c e3cVar = this.n0;
            if (e3cVar != null) {
                e3cVar.setCurrentTopic(j);
                e3c e3cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                e3cVar2.setMenuAvailable(z);
            }
            yd(true);
            Oc(true);
            E7(true);
            D7(true);
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.N0(false);
                this.a0.y2(true);
            }
            G4(true, true);
            tu1 tu1Var = this.kd;
            if (tu1Var != null && this.actionBar.o0) {
                tu1Var.k(null);
            }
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
        y57 y57Var = this.F5;
        y57 y57Var2 = this.m4;
        eaa.R(i, j3, j, j7(), accountInstance, this.D5, y57Var, y57Var2, W6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        D7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void yc(boolean z, boolean z2) {
        pr1 pr1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (pr1Var = this.a0) != null && pr1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                jh5 jh5Var = this.H2;
                if (jh5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        jh5Var = w4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = jh5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    jh5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749036;
                    } else {
                        i = 2131749038;
                    }
                    jh5Var.u(sc6.M0(i, null));
                } else {
                    jh5Var.u(sc6.M0(2131749037, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void yd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.yd(boolean):void");
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void z4(y57 y57Var, y57 y57Var2) {
        long D1 = y57Var.D1();
        if (D1 != 0) {
            ej6 ej6Var = this.O6;
            ArrayList arrayList = (ArrayList) ej6Var.f(D1);
            if (arrayList == null) {
                arrayList = me4.s(ej6Var, D1);
            }
            arrayList.add(y57Var);
            if (y57Var2 != null) {
                arrayList.remove(y57Var2);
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
        r7 o7 = o7();
        if (o7 == null) {
            return;
        }
        View view = (View) o7.getParent();
        float x = this.actionBar.getX();
        e3c e3cVar = this.n0;
        if (e3cVar != null) {
            f = e3cVar.getProgress() * this.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (o7.getX() + (view.getX() + (x - f))) - this.n0.getX();
        float y = (o7.getY() + (view.getY() + this.actionBar.getY())) - this.n0.getY();
        Paint paint = this.Lb;
        if (paint == null) {
            paint = new Paint(1);
            this.Lb = paint;
        }
        paint.setColor(pqb.p1(this.n0.getProgress(), getThemedColor(pqb.d6)));
        canvas.drawCircle((o7.getWidth() / 2.0f) + x2, (o7.getHeight() / 2.0f) + y, gl.M(23.0f), this.Lb);
        canvas.save();
        canvas.translate(x2, y);
        o7.draw(canvas);
        canvas.restore();
    }

    public final boolean z7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    y57 y57Var = (y57) sparseArrayArr[i].valueAt(i2);
                    if (y57Var != null && (message = y57Var.k) != null && message.noforwards) {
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
        cv1 cv1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.jd = false;
            yl1 yl1Var = this.Dc;
            if (yl1Var != null) {
                gl.r(yl1Var);
                this.Dc.run();
                this.Dc = null;
            }
            lv1 lv1Var = this.Gc;
            if (lv1Var != null && num.intValue() == 0) {
                lv1Var.b(0, 0L);
            }
            c4c c4cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = ce7.s1(c4cVar.e).h4.l(-c4cVar.f);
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
                this.Mb = SystemClock.uptimeMillis();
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
                this.Y7 = true;
                this.Z7 = 0;
                this.b8 = null;
                this.z6.clear();
                this.c = false;
                if (message != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new y57(getCurrentAccount(), message, false, false));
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
                cv1Var.E7(true);
                cv1Var.D7(true);
                cv1Var.G4(true, true);
                if (cv1Var.a0 != null) {
                    if (!cec.w(cv1Var.f)) {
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
                tu1 tu1Var = cv1Var.kd;
                if (tu1Var != null && cv1Var.actionBar.o0) {
                    tu1Var.k(null);
                }
                if (cec.w(cv1Var.f)) {
                    cv1Var.getMediaDataController().L0(qg7.a(cv1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void z9() {
        ce7 messagesController = getMessagesController();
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
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && vl5Var.getLastFragment() == this) {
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
                pp4.a(cv1Var, qg7.a(a(), c()));
            }
            cv1Var.o9 = new uq1(this);
            presentFragment(cv1Var, false);
        }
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

    public final boolean zc(y57 y57Var) {
        if (this.g4 == 0 && y57Var != null && y57Var.a5()) {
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
            if (chat != null && fd2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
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

    public void ka(boolean z) {
    }
}
