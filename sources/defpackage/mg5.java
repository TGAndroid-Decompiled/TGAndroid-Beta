package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class mg5 extends dz0 implements uv7, VoIPService.StateListener, kc4 {
    public static mg5 r5;
    public static boolean s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public final ImageView A1;
    public final ArrayList A2;
    public final Paint A3;
    public GradientDrawable A4;
    public final ImageView B1;
    public int B2;
    public final Paint B3;
    public final int[] B4;
    public vc9 C1;
    public final pa9 C2;
    public final lg5[] C3;
    public final ve5 C4;
    public final vf5 D1;
    public final pa9 D2;
    public float D3;
    public boolean D4;
    public final vo E1;
    public boolean E2;
    public lg5 E3;
    public boolean E4;
    public final g82 F1;
    public final hm0 F2;
    public lg5 F3;
    public RenderNode F4;
    public final a01 G1;
    public final hm0 G2;
    public long G3;
    public float G4;
    public final hg5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final qx I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final lj J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final ef5 K4;
    public final u8 L1;
    public final Matrix L2;
    public int L3;
    public si5 L4;
    public final hua M1;
    public final Paint M2;
    public float M3;
    public sg5 M4;
    public final wf5 N1;
    public float N2;
    public int N3;
    public lh5 N4;
    public final hua O1;
    public float O2;
    public boolean O3;
    public qg5 O4;
    public final cg5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final li4 Q1;
    public p5c Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public tub R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public ne2 S2;
    public final we5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final ub T3;
    public tf5 T4;
    public final fh5 U1;
    public final String U2;
    public final if5 U3;
    public int U4;
    public final int V1;
    public final ig5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final ue5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final u8 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public ou5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final r7 a3;
    public xf5 a4;
    public int a5;
    public final UndoView[] b2;
    public final r7 b3;
    public int b4;
    public int b5;
    public final k5 c2;
    public final r7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final a8 d3;
    public final ov d4;
    public int d5;
    public zm5 e2;
    public final a8 e3;
    public final kf9 e4;
    public int e5;
    public zm5 f2;
    public final a8 f3;
    public final li5 f4;
    public int f5;
    public int g2;
    public final a8 g3;
    public final rg5 g4;
    public int g5;
    public ag5 h2;
    public final a8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final pf6 i3;
    public final uf1 i4;
    public int i5;
    public qf5 j2;
    public final rf6 j3;
    public boolean j4;
    public int j5;
    public final ye5 k1;
    public boolean k2;
    public final of6 k3;
    public final ArrayList k4;
    public final hm4 k5;
    public final ne5 l1;
    public long l2;
    public final a8 l3;
    public boolean l4;
    public Boolean l5;
    public final j5 m1;
    public boolean m2;
    public final a8 m3;
    public final ae5 m4;
    public Integer m5;
    public final re5 n1;
    public boolean n2;
    public final a8 n3;
    public final qu3 n4;
    public final fo0 n5;
    public final mjf o1;
    public final RectF o2;
    public final a8 o3;
    public final wq3 o4;
    public final fo0 o5;
    public final mjf p1;
    public boolean p2;
    public final a8 p3;
    public final ae5 p4;
    public final lc4 p5;
    public final mjf q1;
    public boolean q2;
    public final a8 q3;
    public final LongSparseIntArray q4;
    public final fo0 q5;
    public final mjf r1;
    public float r2;
    public final a8 r3;
    public final af5 r4;
    public final mjf s1;
    public jf5 s2;
    public final a8 s3;
    public final xe5 s4;
    public final mjf t1;
    public cic t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final mjf u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final qj1 v1;
    public final Paint v2;
    public final o0g v3;
    public final pa9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ae5 w3;
    public byte w4;
    public final a6 x1;
    public final ArrayList x2;
    public gk5 x3;
    public boolean x4;
    public final df5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final cf5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public mg5(final LaunchActivity launchActivity, j5 j5Var, ne2 ne2Var, tub tubVar, p5c p5cVar, boolean z, String str) {
        super((wie) null, (Context) launchActivity, true, true);
        final mg5 mg5Var;
        tub tubVar2;
        ConferenceCall conferenceCall;
        this.w1 = new Paint(1);
        this.b2 = new UndoView[2];
        this.i2 = new ArrayList();
        this.o2 = new RectF();
        this.v2 = new Paint(1);
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.z2 = new ArrayList();
        this.A2 = new ArrayList();
        this.v3 = new o0g(new ae5(this, (byte) 7));
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new lg5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new uf1();
        this.k4 = new ArrayList();
        this.m4 = new ae5(this, (byte) 0);
        this.n4 = new qu3(this, (byte) 15);
        this.o4 = new wq3((byte) 11);
        this.p4 = new ae5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new hm4(this, (byte) 1);
        h63 h63Var = h63.f;
        this.n5 = new fo0(2, this, h63Var, 350L);
        this.o5 = new fo0(3, this, h63Var, 220L, true);
        this.p5 = new lc4(4, this, h63Var, 350L);
        this.q5 = new fo0(5, this, h63Var, 350L);
        nm.T(getWindow());
        this.T0 = true;
        this.m1 = j5Var;
        this.S2 = ne2Var;
        this.Q2 = p5cVar;
        this.R2 = tubVar;
        this.U2 = str;
        this.a = j5Var.a;
        this.T2 = z;
        this.K0 = new w73();
        this.R0 = true;
        this.S0 = true;
        this.V1 = gj7.w1(this.a).r4.J.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new ze5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new ef5(this);
        setOnDismissListener(new fe5(this, (byte) 0));
        this.r0 = (byte) 75;
        hg5 hg5Var = new hg5(this, launchActivity);
        this.H1 = hg5Var;
        bj2 bj2Var = new bj2(true);
        int i = aje.Zg;
        bj2Var.b(aje.t0(i));
        bj2Var.d();
        a01 a01Var = new a01(this, launchActivity, bj2Var, (byte) 1);
        this.G1 = a01Var;
        a01Var.setSubtitle("");
        a01Var.getSubtitleTextView().setVisibility(0);
        a01Var.w();
        a01Var.getAdditionalSubtitleTextView().setPadding(nm.M(24.0f), 0, 0, 0);
        nm.V3(1.0f, a01Var.getAdditionalSubtitleTextView(), this.l4, false);
        a01Var.getAdditionalSubtitleTextView().setTextColor(aje.t0(i));
        int i2 = aje.Ug;
        cke.l(a01Var, 6, i2, null);
        a01Var.setBackButtonImage(2131231249);
        a01Var.setOccupyStatusBar(false);
        a01Var.setAllowOverlayTitle(false);
        int i3 = aje.Qg;
        cke.l(a01Var, 1, i3, null);
        cke.l(a01Var, 3, aje.t8, null);
        cke.c(a01Var, i3);
        cke.l(a01Var, 6, i2, null);
        a01Var.setActionBarMenuOnItemClick(new rf5(this, launchActivity));
        p5c groupCallPeer = p5cVar != null ? p5cVar : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            ?? tLObject = new TLObject();
            this.t2 = tLObject;
            tLObject.user_id = j5Var.e().e();
        } else if (groupCallPeer instanceof r5c) {
            ?? tLObject2 = new TLObject();
            this.t2 = tLObject2;
            tLObject2.channel_id = groupCallPeer.channel_id;
        } else if (groupCallPeer instanceof z5c) {
            ?? tLObject3 = new TLObject();
            this.t2 = tLObject3;
            tLObject3.user_id = groupCallPeer.user_id;
        } else if (groupCallPeer instanceof v5c) {
            ?? tLObject4 = new TLObject();
            this.t2 = tLObject4;
            tLObject4.chat_id = groupCallPeer.chat_id;
        }
        VoIPService.audioLevelsCallback = new be5(this, (byte) 2);
        j5Var.c().b(this, yv7.x2);
        j5Var.c().b(this, yv7.O0);
        j5Var.c().b(this, yv7.V);
        j5Var.c().b(this, yv7.w1);
        j5Var.c().b(this, yv7.C2);
        j5Var.c().b(this, yv7.G0);
        j5Var.c().b(this, yv7.l0);
        j5Var.c().b(this, 2);
        j5Var.c().b(this, yv7.A2);
        j5Var.c().b(this, yv7.z2);
        j5Var.c().b(this, yv7.Y3);
        yv7.e().b(this, yv7.W4);
        yv7.e().b(this, yv7.E2);
        this.X1 = launchActivity.getResources().getDrawable(2131232760).mutate();
        pa9 pa9Var = new pa9(2131624360, nm.M(46.0f), nm.M(46.0f), true, null);
        this.C2 = pa9Var;
        this.D2 = new pa9(2131624061, nm.M(46.0f), nm.M(46.0f), true, null);
        vf5 vf5Var = new vf5(this, launchActivity);
        this.D1 = vf5Var;
        this.b = vf5Var;
        vf5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.v0;
        viewGroup.setPadding(i4, 0, i4, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (p5cVar != null) {
            hua huaVar = new hua(launchActivity);
            this.M1 = huaVar;
            huaVar.setGravity(17);
            huaVar.setTextColor(-1);
            huaVar.setTypeface(nm.o());
            huaVar.setTextSize(18);
            huaVar.k(ki6.L0(2131742880));
            this.b.addView(huaVar, nqh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            wf5 wf5Var = new wf5(this, launchActivity);
            this.N1 = wf5Var;
            wf5Var.setGravity(17);
            wf5Var.setTextColor(-1);
            wf5Var.setTypeface(nm.o());
            wf5Var.setTextSize(60);
            this.b.addView(wf5Var, nqh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            hua huaVar2 = new hua(launchActivity);
            this.O1 = huaVar2;
            huaVar2.setGravity(17);
            huaVar2.setTextColor(-1);
            huaVar2.setTypeface(nm.o());
            huaVar2.setTextSize(18);
            this.b.addView(huaVar2, nqh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        qx qxVar = new qx(this, launchActivity);
        this.I1 = qxVar;
        qxVar.setClipToPadding(false);
        qxVar.setClipChildren(false);
        cg5 cg5Var = new cg5(this);
        this.P1 = cg5Var;
        cg5Var.o = h63Var;
        cg5Var.d = (short) 350;
        cg5Var.c = (short) 350;
        cg5Var.e = (short) 350;
        cg5Var.C = false;
        qxVar.setItemAnimator(cg5Var);
        qxVar.setOnScrollListener(new qe5(this, (byte) 2));
        qxVar.setVerticalScrollBarEnabled(false);
        getContext();
        li4 li4Var = new li4(t5 ? 6 : 2, qxVar);
        this.Q1 = li4Var;
        qxVar.setLayoutManager(li4Var);
        ne5 ne5Var = new ne5(this, (byte) 0);
        this.l1 = ne5Var;
        li4Var.O = ne5Var;
        qxVar.i(new ws(this, (byte) 8));
        li4Var.W = false;
        this.b.addView(qxVar, nqh.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        qxVar.setAdapter(hg5Var);
        qxVar.setTopBottomSelectorRadius(13);
        cke.I(aje.Ng, qxVar);
        qxVar.setOnItemClickListener(new ew2(this, launchActivity, ne2Var, (byte) 13));
        qxVar.setOnItemLongClickListener(new be5(this, (byte) 3));
        kf9 kf9Var = new kf9(launchActivity);
        this.e4 = kf9Var;
        this.b.addView(kf9Var, nqh.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        li5 li5Var = new li5(ne2Var, this.a, this);
        this.f4 = li5Var;
        kf9Var.setAdapter(li5Var);
        nd5 nd5Var = new nd5(6, false);
        kf9Var.setLayoutManager(nd5Var);
        nd5Var.O = new ne5(this, (byte) 1);
        kf9Var.setOnItemClickListener(new ye9(this) {
            public final mg5 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i5, View view) {
                byte b = r2;
                mg5 mg5Var2 = this.b;
                switch (b) {
                    case 0:
                        qg5 qg5Var = (qg5) view;
                        if (qg5Var.getVideoParticipant() == null) {
                            mg5Var2.R0(new oe2(qg5Var.getParticipant(), false));
                            return;
                        } else {
                            mg5Var2.R0(qg5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        sg5 sg5Var = (sg5) view;
                        if (sg5Var.getParticipant() != null) {
                            mg5Var2.R0(sg5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.o = h63Var;
        qe3Var.d = (short) 350;
        qe3Var.c = (short) 350;
        qe3Var.e = (short) 350;
        kf9Var.setItemAnimator(new pe5(this));
        kf9Var.setOnScrollListener(new qe5(this, (byte) 0));
        li5Var.H(kf9Var, false, false);
        kf9Var.setVisibility(8);
        re5 re5Var = new re5(this, launchActivity);
        this.n1 = re5Var;
        int t0 = aje.t0(aje.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, nm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        hm0 hm0Var = new hm0(9);
        this.F2 = hm0Var;
        hm0 hm0Var2 = new hm0(12);
        this.G2 = hm0Var2;
        hm0Var.a = nm.M(62.0f) * 0.45454547f;
        hm0Var.b = nm.M(72.0f) * 0.45454547f;
        hm0Var.b();
        hm0Var2.a = nm.M(65.0f) * 0.45454547f;
        hm0Var2.b = nm.M(75.0f) * 0.45454547f;
        hm0Var2.b();
        int i5 = aje.rh;
        hm0Var.d.setColor(ro2.p(aje.t0(i5), 38));
        hm0Var2.d.setColor(ro2.p(aje.t0(i5), 76));
        mjf mjfVar = new mjf(launchActivity, 50.0f);
        this.r1 = mjfVar;
        mjfVar.setCheckable(true);
        mjfVar.setTextSize(12);
        re5Var.a(mjfVar);
        mjfVar.setOnClickListener(new yd5(this, (byte) 8));
        mjf mjfVar2 = new mjf(launchActivity, 50.0f);
        this.q1 = mjfVar2;
        mjfVar2.setCheckable(true);
        mjfVar2.setTextSize(12);
        mjfVar2.d(false, false);
        mjfVar2.setCrossOffset(-nm.O(3.5f));
        mjfVar2.c(2131230930, -1, 0, 1.0f, true, ki6.L0(2131742934), false, false);
        mjf mjfVar3 = new mjf(launchActivity, 50.0f);
        this.o1 = mjfVar3;
        mjfVar3.setCheckable(true);
        mjfVar3.setTextSize(12);
        mjfVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        mjfVar3.addView((View) imageView, nqh.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        pa9 pa9Var2 = new pa9(2131623962, nm.M(24.0f), nm.M(24.0f), true, null);
        this.v4 = pa9Var2;
        imageView.setAnimation(pa9Var2);
        mjfVar3.setOnClickListener(new yd5(this, (byte) 11));
        re5Var.a(mjfVar3);
        mjf mjfVar4 = new mjf(launchActivity, 50.0f);
        this.p1 = mjfVar4;
        mjfVar4.setCheckable(true);
        mjfVar4.setTextSize(12);
        mjfVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        this.T1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = 2131231177;
        imageView2.setImageResource(2131231177);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        mjfVar4.addView(imageView2, nqh.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        mjfVar4.setOnClickListener(new yd5(this, (byte) 12));
        re5Var.a(mjfVar4);
        re5Var.a(mjfVar2);
        mjf mjfVar5 = new mjf(launchActivity, 50.0f);
        this.s1 = mjfVar5;
        mjfVar5.setTextSize(12);
        mjfVar5.c(2131230922, -1, aje.t0(aje.mh), 0.3f, false, ki6.L0(2131742809), false, false);
        mjfVar5.setOnClickListener(new View.OnClickListener(this) {
            public final mg5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity2 = launchActivity;
                mg5 mg5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity3 = mg5Var2.a2;
                        if (launchActivity3 != null && launchActivity3.checkSelfPermission("android.permission.CAMERA") != 0) {
                            mg5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                mg5Var2.b2[0].d(1, false);
                                if (mg5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    jf5 jf5Var = new jf5(mg5Var2, launchActivity2, z2);
                                    mg5Var2.s2 = jf5Var;
                                    jf5Var.setBottomPadding(mg5Var2.b.getPaddingBottom());
                                    mg5Var2.c.addView(mg5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            mg5Var2.H1(true, false);
                            mg5Var2.G1(false);
                            mg5Var2.S2.B();
                            mg5Var2.z0(true);
                            mg5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        we5 we5Var = mg5Var2.S3;
                        qu3 qu3Var = we5Var.l0;
                        if (we5Var.k0) {
                            nm.r(qu3Var);
                        }
                        nm.i3(qu3Var, 3000L);
                        we5Var.k0 = true;
                        ne2 ne2Var2 = mg5Var2.S2;
                        if (ne2Var2 != null && !ne2Var2.k()) {
                            mg5Var2.A1();
                            mg5.h1(launchActivity2, new ae5(mg5Var2, (byte) 4), false, false);
                            return;
                        }
                        mg5Var2.dismiss();
                        return;
                }
            }
        });
        mjf mjfVar6 = new mjf(launchActivity, 50.0f);
        this.t1 = mjfVar6;
        mjfVar6.setCheckable(true);
        mjfVar6.b(true, false);
        mjfVar6.setTextSize(12);
        mjfVar6.c(2131231193, -1, 0, 1.0f, true, ki6.L0(2131742739), false, false);
        qj1 qj1Var = new qj1((byte) 2, launchActivity, this);
        this.v1 = qj1Var;
        qj1Var.setAnimation(pa9Var);
        qj1Var.setScaleType(ImageView.ScaleType.CENTER);
        mjf mjfVar7 = new mjf(launchActivity, 50.0f);
        this.u1 = mjfVar7;
        mjfVar7.setDrawBackground(false);
        mjfVar7.setTextSize(12);
        mjfVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        mjfVar7.addView(qj1Var, nqh.e(50, 50, 49));
        re5Var.a(mjfVar7);
        mjfVar7.setOnClickListener(new te5(this));
        re5Var.a(mjfVar6);
        re5Var.a(mjfVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(nm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(aje.t0(aje.xh));
        a01Var.setAlpha(0.0f);
        a01Var.getBackButton().setScaleX(0.9f);
        a01Var.getBackButton().setScaleY(0.9f);
        a01Var.getBackButton().setTranslationX(-nm.M(14.0f));
        a01Var.getTitleTextView().setTranslationY(nm.M(23.0f));
        a01Var.getSubtitleTextView().setTranslationY(nm.M(20.0f));
        a01Var.getAdditionalSubtitleTextView().setTranslationY(nm.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, aje.t0(i3));
        this.a3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231253);
        r7Var.setContentDescription(ki6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new be5(this, (byte) 5));
        int i6 = aje.Rg;
        cke.Q(r7Var, aje.c0(aje.t0(i6), 6), null, cke.M(i6));
        r7Var.setOnClickListener(new yd5(this, (byte) 0));
        r7Var.O(aje.t0(i3), false);
        r7Var.O(aje.t0(i3), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, aje.t0(i3));
        this.b3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232444);
        r7Var2.setContentDescription(ki6.L0(2131754803));
        cke.Q(r7Var2, aje.c0(aje.t0(i6), 6), null, cke.M(i6));
        r7Var2.setOnClickListener(new yd5(this, (byte) 1));
        r7 r7Var3 = new r7(launchActivity, (r6) null, aje.t0(i3));
        this.c3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232367);
        r7Var3.setContentDescription(ki6.L0(2131754803));
        cke.Q(r7Var3, aje.c0(aje.t0(i6), 6), null, cke.M(i6));
        r7Var3.setOnClickListener(new yd5(this, (byte) 2));
        ue5 ue5Var = new ue5(this, launchActivity, launchActivity, (byte) 0);
        this.W2 = ue5Var;
        g82 g82Var = new g82(launchActivity, (byte) 9);
        this.F1 = g82Var;
        g82Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        u8 u8Var = new u8(this, getContext());
        this.X2 = u8Var;
        cke.X(u8Var, i3, this.K0);
        u8Var.setTextSize(1, 11.0f);
        u8Var.setText(ki6.L0(2131742919));
        u8Var.setMaxLines(1);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        p5c p5cVar2 = groupCallPeer;
        u8Var.setPadding(nm.M(8.0f), nm.M(0.0f), nm.M(8.0f), nm.M(0.0f));
        if (!e1()) {
            u8Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.addView(ue5Var, nqh.l(1.0f, 0, -2));
        linearLayout.addView(u8Var, nqh.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(g82Var, nqh.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, nqh.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(a01Var, nqh.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, nqh.o(48, 48));
        linearLayout2.addView(r7Var2, nqh.o(48, 48));
        linearLayout2.addView(r7Var, nqh.o(48, 48));
        this.b.addView(linearLayout2, nqh.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        cke.h(aje.P5, null, view);
        this.b.addView(view, nqh.c(1.0f, -1));
        for (int i7 = 0; i7 < 2; i7++) {
            this.b2[i7] = new nt1(this, launchActivity, (byte) 2);
            this.b2[i7].setAdditionalTranslationY(nm.M(10.0f));
            this.b2[i7].setTranslationZ(nm.M(5.0f));
            this.b.addView(this.b2[i7], nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        k5 k5Var = new k5(launchActivity, true);
        this.c2 = k5Var;
        k5Var.setTag(2131296439, 240);
        this.a3.h(k5Var, nm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i8 = aje.Ng;
        cke.Q(k5Var, aje.W(aje.t0(i8), 6, 6), null, cke.M(i8));
        r7 r7Var4 = this.a3;
        a8 d = r7Var4.d(1, 0, null, ki6.L0(2131742846), true, true, r7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        r7 r7Var5 = this.a3;
        a8 d2 = r7Var5.d(2, 0, null, ki6.L0(2131742799), true, true, r7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i9 = aje.fh;
        d.setCheckColor(i9);
        d.d(aje.t0(i9), aje.t0(i9));
        d2.setCheckColor(i9);
        d2.d(aje.t0(i9), aje.t0(i9));
        Paint paint3 = new Paint(1);
        paint3.setColor(aje.t0(aje.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(nm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = this.a3.f(null, ki6.L0(2131742844), 10, true, 2131232445);
        this.f3 = f;
        f.setItemHeight(56);
        a8 f2 = this.a3.f(null, ki6.L0(2131742727), 11, true, 2131232276);
        this.g3 = f2;
        f2.setItemHeight(56);
        pf6 pf6Var = new pf6(of6.a());
        this.i3 = pf6Var;
        a8 f3 = this.a3.f(pf6Var, ki6.L0(2131744765), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232375);
        f3.setSubtext(ki6.L0(of6.a() ? 2131744763 : 2131744764));
        f3.getRightIcon().setBackground(aje.c0(aje.t0(i8), 1));
        int i10 = (ki6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = ki6.a0;
        rightIcon.setLayoutParams(nqh.d(40, 40.0f, i10, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(ro2.f(0.3f, aje.t0(aje.Pg), -16777216));
        boolean z3 = ki6.a0;
        FrameLayout.LayoutParams d3 = nqh.d(-1, 28.0f, i10, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i11 = 0; i11 < 2; i11++) {
            View view3 = viewArr[i11];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = ki6.a0 ? nm.M(60.0f) : 0;
                layoutParams.rightMargin = ki6.a0 ? 0 : nm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(ki6.L0(2131744736));
        this.h3.getRightIcon().setOnClickListener(new yd5(this, (byte) 3));
        TextView b = this.a3.b(ro2.f(0.3f, aje.t0(aje.Pg), -16777216));
        this.u3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = this.a3.f(this.V2, ki6.L0(pe2.W(this.R2) ? 2131742930 : 2131742829), 6, true, 2131232131);
        this.e3 = f4;
        a8 f5 = this.a3.f(this.V2, ki6.L0(2131742830), 7, false, 2131232291);
        this.l3 = f5;
        a8 e = this.a3.e(3, 2131232218, ki6.L0(2131742782));
        this.d3 = e;
        ig5 ig5Var = new ig5();
        this.V2 = ig5Var;
        a8 e2 = this.a3.e(9, 2131232367, ki6.L0(2131742881));
        this.n3 = e2;
        a8 f6 = this.a3.f(ig5Var, ki6.L0(2131742793), 5, true, 0);
        this.m3 = f6;
        ig5Var.g = f6.getImageView();
        a8 e3 = this.a3.e(12, 2131231908, ki6.L0(2131742929));
        this.r3 = e3;
        a8 e4 = this.a3.e(13, 2131230781, ki6.L0(2131742931));
        this.s3 = e4;
        a8 e5 = this.a3.e(4, 2131232102, ki6.L0(c1() ? 2131742824 : pe2.W(this.R2) ? 2131742926 : 2131742825));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(aje.t0(aje.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i12 = aje.Qg;
        e3.d(aje.t0(i12), aje.t0(i12));
        e4.d(aje.t0(i12), aje.t0(i12));
        this.f3.d(aje.t0(i12), aje.t0(i12));
        this.g3.d(aje.t0(i12), aje.t0(i12));
        v1(this.h3, aje.t0(i12));
        int i13 = aje.eh;
        e5.d(aje.t0(i13), aje.t0(i13));
        e.d(aje.t0(i12), aje.t0(i12));
        f4.d(aje.t0(i12), aje.t0(i12));
        f5.d(aje.t0(i12), aje.t0(i12));
        f6.d(aje.t0(i12), aje.t0(i12));
        e2.d(aje.t0(i12), aje.t0(i12));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new ag5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new yd5(this, (byte) 4));
        ov ovVar = new ov((byte) 24, launchActivity, this);
        this.d4 = ovVar;
        ve5 ve5Var = new ve5(this);
        this.C4 = ve5Var;
        ovVar.setClipToPadding(false);
        ve5Var.C = false;
        ve5Var.o = h63.f;
        ve5Var.d = (short) 350;
        ve5Var.c = (short) 350;
        ve5Var.e = (short) 350;
        ovVar.setItemAnimator(ve5Var);
        ovVar.setOnScrollListener(new qe5(this, (byte) 1));
        ovVar.setClipChildren(false);
        tb6 tb6Var = new tb6();
        tb6Var.i1(0);
        ovVar.setLayoutManager(tb6Var);
        rg5 rg5Var = new rg5(ne2Var, this.a, this);
        this.g4 = rg5Var;
        ovVar.setAdapter(rg5Var);
        rg5Var.F(ovVar, false);
        ovVar.setOnItemClickListener(new ye9(this) {
            public final mg5 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i52, View view4) {
                byte b2 = r2;
                mg5 mg5Var2 = this.b;
                switch (b2) {
                    case 0:
                        qg5 qg5Var = (qg5) view4;
                        if (qg5Var.getVideoParticipant() == null) {
                            mg5Var2.R0(new oe2(qg5Var.getParticipant(), false));
                            return;
                        } else {
                            mg5Var2.R0(qg5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        sg5 sg5Var = (sg5) view4;
                        if (sg5Var.getParticipant() != null) {
                            mg5Var2.R0(sg5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        ovVar.setOnItemLongClickListener(new be5(this, (byte) 0));
        ovVar.setVisibility(8);
        ovVar.i(new tj3((byte) 6));
        we5 we5Var = new we5(this, launchActivity, this.I1, ovVar, this.Q3, this.S2, this);
        this.S3 = we5Var;
        we5Var.setClipChildren(false);
        rg5Var.E(this.Q3, we5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, we5Var);
        }
        xe5 xe5Var = new xe5(this, launchActivity);
        this.s4 = xe5Var;
        ye5 ye5Var = new ye5(this, launchActivity, this.G1, this.I1, xe5Var);
        this.k1 = ye5Var;
        ye5Var.setImagesLayerNum(Integer.MAX_VALUE);
        ye5Var.setInvalidateWithParent(true);
        xe5Var.setProfileGalleryView(ye5Var);
        af5 af5Var = new af5(this, launchActivity);
        this.r4 = af5Var;
        af5Var.setVisibility(8);
        ye5Var.setVisibility(0);
        ye5Var.b(new uw(this, (byte) 1));
        ub ubVar = new ub((byte) 15, launchActivity, this);
        this.T3 = ubVar;
        this.b.addView(we5Var);
        we5Var.addView(ovVar, nqh.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, nqh.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, nqh.e(-1, 0, 83));
        fh5 fh5Var = new fh5(launchActivity);
        this.U1 = fh5Var;
        fh5Var.setDelegate(new bf5(this));
        fh5Var.setClickCellDelegate(new yd3(this, (byte) 15));
        ne2 ne2Var2 = this.S2;
        if (ne2Var2 != null) {
            fh5Var.J0(this.m1.a, ne2Var2.h(false));
        }
        this.b.addView(fh5Var, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        rf6 rf6Var = new rf6(launchActivity);
        this.j3 = rf6Var;
        rf6Var.setOnContentHeightChanged(new ae5(this, (byte) 1));
        this.b.addView(rf6Var, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new of6(new oe5(this));
        vo voVar = new vo(launchActivity, false, true, true);
        this.E1 = voVar;
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(-1);
        voVar.b(0.4f, 320L, h63.h);
        voVar.setTypeface(nm.o());
        this.b.addView(this.n1);
        cf5 cf5Var = new cf5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = cf5Var;
        cf5Var.N = true;
        cf5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        cf5Var.getEditText().setLinkTextColor(-11683585);
        cf5Var.setHint(ki6.L0(2131743377));
        cf5Var.getEditText().addTextChangedListener(new h25(this, (byte) 1));
        cf5Var.v();
        df5 df5Var = new df5(this, launchActivity);
        this.y1 = df5Var;
        this.b.addView(df5Var, nqh.c(-1.0f, -1));
        a6 a6Var = new a6(launchActivity, (byte) 19);
        this.x1 = a6Var;
        a6Var.addView(cf5Var, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        a6Var.addView(voVar, nqh.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        voVar.setTranslationY(-nm.M(20.0f));
        this.b.addView(a6Var, nqh.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        this.B1 = imageView3;
        int i14 = aje.c6;
        cke.R(imageView3, aje.d0(P(i14), 1, -1), null, cke.M(i14), this.K0);
        int i15 = aje.Z6;
        wie wieVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView3, i15, wieVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230875);
        imageView3.setOnClickListener(new yd5(this, (byte) 5));
        ImageView imageView4 = new ImageView(launchActivity);
        this.A1 = imageView4;
        cke.R(imageView4, aje.d0(P(i14), 1, -1), null, cke.M(i14), this.K0);
        cke.s(imageView4, aje.p6, this.K0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231469);
        imageView4.setOnClickListener(new yd5(this, (byte) 6));
        a6Var.addView(imageView3, nqh.e(48, 48, 85));
        a6Var.addView(imageView4, nqh.e(48, 48, 85));
        this.b.addView(ubVar);
        af5Var.addView(ye5Var, nqh.c(-1.0f, -1));
        af5Var.addView(xe5Var, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(af5Var, nqh.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (p5cVar != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (pe2.T(this.R2) && (tubVar2 = this.R2) != null && !tubVar2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, nqh.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            wy7 wy7Var = new wy7(launchActivity);
            wy7Var.setTextColor(-1);
            wy7Var.setSelectorColor(-9598483);
            wy7Var.setTextOffset(nm.M(10.0f));
            wy7Var.setItemCount(5);
            wy7 wy7Var2 = new wy7(launchActivity);
            wy7Var2.setItemCount(5);
            wy7Var2.setTextColor(-1);
            wy7Var2.setSelectorColor(-9598483);
            wy7Var2.setTextOffset(-nm.M(10.0f));
            wy7 wy7Var3 = new wy7(launchActivity);
            wy7Var3.setItemCount(5);
            wy7Var3.setTextColor(-1);
            wy7Var3.setSelectorColor(-9598483);
            wy7Var3.setTextOffset(-nm.M(34.0f));
            u8 u8Var2 = new u8(launchActivity);
            this.L1 = u8Var2;
            u8Var2.setLines(1);
            u8Var2.setSingleLine(true);
            u8Var2.setEllipsize(TextUtils.TruncateAt.END);
            u8Var2.setGravity(17);
            u8Var2.setTextColor(-1);
            u8Var2.setTypeface(nm.o());
            u8Var2.setTextSize(1, 14.0f);
            this.b.addView(u8Var2, nqh.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            u8Var2.setOnClickListener(new de5(this, wy7Var, wy7Var2, wy7Var3, tubVar, j5Var, p5cVar2, (byte) 0));
            lj ljVar = new lj(launchActivity, wy7Var, wy7Var2, wy7Var3, (byte) 7);
            this.J1 = ljVar;
            ljVar.setWeightSum(1.0f);
            ljVar.setOrientation(0);
            this.b.addView(ljVar, nqh.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i16 = calendar.get(1);
            int i17 = calendar.get(6);
            ljVar.addView(wy7Var, nqh.l(0.5f, 0, 270));
            wy7Var.setMinValue(0);
            wy7Var.setMaxValue(365);
            wy7Var.setWrapSelectorWheel(false);
            wy7Var.setFormatter(new po0(currentTimeMillis, calendar, i16, (byte) 1));
            yu yuVar = new yu(this, wy7Var, wy7Var2, wy7Var3, (byte) 12);
            wy7Var.setOnValueChangedListener(yuVar);
            wy7Var2.setMinValue(0);
            wy7Var2.setMaxValue(23);
            ljVar.addView(wy7Var2, nqh.l(0.2f, 0, 270));
            wy7Var2.setFormatter(new ua5((byte) 5));
            wy7Var2.setOnValueChangedListener(yuVar);
            wy7Var3.setMinValue(0);
            wy7Var3.setMaxValue(59);
            wy7Var3.setValue(0);
            wy7Var3.setFormatter(new ua5((byte) 6));
            ljVar.addView(wy7Var3, nqh.l(0.3f, 0, 270));
            wy7Var3.setOnValueChangedListener(yuVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i18 = calendar.get(6);
            int i19 = calendar.get(12);
            int i20 = calendar.get(11);
            wy7Var.setValue(i17 != i18 ? 1 : 0);
            wy7Var3.setValue(i19);
            wy7Var2.setValue(i20);
            mg5Var = this;
            qk.g(u8Var2, textView, 0L, 604800L, 2, wy7Var, wy7Var2, wy7Var3);
        } else {
            mg5Var = this;
        }
        if5 if5Var = new if5(mg5Var, (ViewGroup) mg5Var.getWindow().getDecorView(), mg5Var.b, (byte) 0);
        mg5Var.U3 = if5Var;
        if5Var.E = new ze5(mg5Var);
        ye5Var.setPinchToZoomHelper(if5Var);
        mg5Var.q1.setOnClickListener(new View.OnClickListener(mg5Var) {
            public final mg5 b;

            {
                this.b = mg5Var;
            }

            @Override
            public final void onClick(View view6) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity2 = launchActivity;
                mg5 mg5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity3 = mg5Var2.a2;
                        if (launchActivity3 != null && launchActivity3.checkSelfPermission("android.permission.CAMERA") != 0) {
                            mg5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                mg5Var2.b2[0].d(1, false);
                                if (mg5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    jf5 jf5Var = new jf5(mg5Var2, launchActivity2, z22);
                                    mg5Var2.s2 = jf5Var;
                                    jf5Var.setBottomPadding(mg5Var2.b.getPaddingBottom());
                                    mg5Var2.c.addView(mg5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            mg5Var2.H1(true, false);
                            mg5Var2.G1(false);
                            mg5Var2.S2.B();
                            mg5Var2.z0(true);
                            mg5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        we5 we5Var2 = mg5Var2.S3;
                        qu3 qu3Var = we5Var2.l0;
                        if (we5Var2.k0) {
                            nm.r(qu3Var);
                        }
                        nm.i3(qu3Var, 3000L);
                        we5Var2.k0 = true;
                        ne2 ne2Var22 = mg5Var2.S2;
                        if (ne2Var22 != null && !ne2Var22.k()) {
                            mg5Var2.A1();
                            mg5.h1(launchActivity2, new ae5(mg5Var2, (byte) 4), false, false);
                            return;
                        }
                        mg5Var2.dismiss();
                        return;
                }
            }
        });
        mg5Var.F1(false);
        mg5Var.A1();
        mg5Var.G1(false);
        mg5Var.H1(false, false);
        mg5Var.q1(0.0f);
        mg5Var.I1();
        mg5Var.b.addView(new FrameLayout(launchActivity), nqh.e(-1, 200, 87));
        mg5Var.t1.setOnClickListener(new yd5(mg5Var, (byte) 7));
        mg5Var.F0();
        cxh.a(mg5Var.q1);
        cxh.a(mg5Var.r1);
        cxh.a(mg5Var.o1);
        cxh.a(mg5Var.p1);
        cxh.a(mg5Var.u1);
        cxh.a(mg5Var.s1);
        cxh.a(mg5Var.t1);
        ViewGroup viewGroup2 = mg5Var.b;
        be5 be5Var = new be5(mg5Var, (byte) 1);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(viewGroup2, be5Var);
    }

    public static void O0(LaunchActivity launchActivity, j5 j5Var, tub tubVar, p5c p5cVar, boolean z, String str) {
        LaunchActivity launchActivity2;
        mg5 mg5Var;
        a1c a1cVar;
        ne2 ne2Var;
        if (r5 == null && kz9.T0 == null) {
            if (p5cVar == null) {
                if (VoIPService.getSharedInstance() != null && (ne2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    a1c a1cVar2 = ne2Var.b;
                    if (a1cVar2 != null && a1cVar2.rtmp_stream && !ne2Var.k()) {
                        if (kz9.T0 == null && launchActivity != null) {
                            kz9 kz9Var = new kz9(launchActivity, j5Var, ne2Var, gj7.w1(j5Var.a).O0(Long.valueOf(ne2Var.c)));
                            kz9.T0 = kz9Var;
                            kz9Var.show();
                            return;
                        }
                        return;
                    }
                    tub O0 = gj7.w1(j5Var.a).O0(Long.valueOf(ne2Var.c));
                    ne2Var.b(true);
                    mg5Var = new mg5(launchActivity, j5Var, ne2Var, O0, null, z, str);
                    r5 = mg5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                ne2 i1 = gj7.w1(j5Var.a).i1(tubVar.id, false, null);
                if (i1 == null || (a1cVar = i1.b) == null || !a1cVar.rtmp_stream || i1.k()) {
                    launchActivity2 = launchActivity;
                    mg5 mg5Var2 = new mg5(launchActivity2, j5Var, i1, tubVar, p5cVar, z, str);
                    r5 = mg5Var2;
                    mg5Var = mg5Var2;
                } else {
                    return;
                }
            }
            mg5Var.a2 = launchActivity2;
            nm.h3(new wq3((byte) 10));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                    return str;
                }
                return ki6.M0(2131742948, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return ki6.M0(2131742946, null);
            } else {
                return ki6.M0(2131742945, null);
            }
        }
        return ki6.M0(2131742944, null);
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return ki6.a0(null, null, 2131742942, str);
            }
            return ki6.M0(2131742943, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return ki6.M0(2131742941, null);
            }
            return ki6.M0(2131742940, null);
        } else {
            return ki6.M0(2131742939, null);
        }
    }

    public static String X0() {
        String[] strArr = f14.h[(int) Math.floor(Math.random() * 8.0d)];
        return strArr[(int) Math.floor(Math.random() * strArr.length)];
    }

    public static boolean d1(int i) {
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
            return false;
        }
        return true;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        int M;
        int M2;
        a1c a1cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            tub chat = sharedInstance.getChat();
            ne2 ne2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && pe2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                ze zeVar = alertDialog$Builder.a;
                if (isConference) {
                    zeVar.V = ki6.M0(2131742913, null);
                    zeVar.X = ki6.M0(2131742914, null);
                } else if (pe2.W(chat)) {
                    zeVar.V = ki6.M0(2131742916, null);
                    zeVar.X = ki6.M0(2131742917, null);
                } else {
                    zeVar.V = ki6.M0(2131742806, null);
                    zeVar.X = ki6.M0(2131742807, null);
                }
                sharedInstance.getAccount();
                ni2[] ni2VarArr = new ni2[1];
                LinearLayout j = g59.j(context, 1);
                if (!sharedInstance.isConference() || (ne2Var != null && (a1cVar = ne2Var.b) != null && a1cVar.creator)) {
                    ni2 ni2Var = new ni2(context, 1);
                    ni2VarArr[0] = ni2Var;
                    ni2Var.setBackground(aje.L0(false));
                    if (z) {
                        ni2VarArr[0].setTextColor(aje.v0(null, aje.d5, false));
                    } else {
                        ni2VarArr[0].setTextColor(aje.v0(null, aje.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ni2VarArr[0].getCheckBoxView();
                        int i = aje.ah;
                        int i2 = aje.Yg;
                        int i3 = aje.Wg;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    ni2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ni2VarArr[0].e(ki6.M0(2131742915, null), "", false, false, false);
                    } else if (pe2.W(chat)) {
                        ni2VarArr[0].e(ki6.M0(2131742918, null), "", false, false, false);
                    } else {
                        ni2VarArr[0].e(ki6.M0(2131742808, null), "", false, false, false);
                    }
                    ni2 ni2Var2 = ni2VarArr[0];
                    if (ki6.a0) {
                        M = nm.M(16.0f);
                    } else {
                        M = nm.M(8.0f);
                    }
                    if (ki6.a0) {
                        M2 = nm.M(8.0f);
                    } else {
                        M2 = nm.M(16.0f);
                    }
                    ni2Var2.setPadding(M, 0, M2, 0);
                    j.addView(ni2VarArr[0], nqh.o(-1, -2));
                    ni2VarArr[0].setOnClickListener(new si(ni2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                zeVar.M = aje.Yg;
                alertDialog$Builder.j(ki6.M0(2131742809, null), new ip1(ne2Var, ni2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                if (z) {
                    zeVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        zeVar.getWindow().setType(2038);
                    } else {
                        zeVar.getWindow().setType(2003);
                    }
                    zeVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    zeVar.k(aje.v0(null, aje.dh, false));
                }
                zeVar.show();
                if (!z) {
                    TextView textView = (TextView) zeVar.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.eh, null);
                    }
                    zeVar.p(aje.v0(null, aje.Qg, false));
                    return;
                }
                return;
            }
            m1(ne2Var, false, selfId, runnable);
        }
    }

    public static void m1(ne2 ne2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ne2Var != null) {
            ArrayList arrayList = ne2Var.f;
            ArrayList arrayList2 = ne2Var.e;
            d1c d1cVar = (d1c) ne2Var.d.f(j);
            if (d1cVar != null) {
                ne2Var.d.e(j);
                arrayList2.remove(d1cVar);
                ne2Var.g.remove(d1cVar);
                int i = 0;
                while (i < arrayList.size()) {
                    if (xa7.G1(((oe2) arrayList.get(i)).a.peer) == xa7.G1(d1cVar.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                a1c a1cVar = ne2Var.b;
                a1cVar.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                d1c d1cVar2 = (d1c) arrayList2.get(i2);
                d1cVar2.lastActiveDate = d1cVar2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        yv7.e().k(yv7.w2, new Object[0]);
    }

    public static void v1(a8 a8Var, int i) {
        if (a8Var != null) {
            a8Var.d(i, i);
            if (a8Var.getRightIcon() != null) {
                a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override
    public final boolean A() {
        return !this.S3.b;
    }

    public final void A0(sg5 sg5Var, boolean z) {
        if (!this.L) {
            if (z) {
                if (sg5Var.getRenderer() == null) {
                    sg5Var.setRenderer(lh5.c(this.Q3, this.S3, sg5Var, null, null, sg5Var.getParticipant(), this.S2, this));
                }
            } else if (sg5Var.getRenderer() != null) {
                sg5Var.getRenderer().setPrimaryView(null);
                sg5Var.setRenderer(null);
            }
        }
    }

    public final void A1() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        TLObject O0;
        ne2 ne2Var;
        a1c a1cVar;
        a1c a1cVar2;
        int i5;
        int i6;
        tub tubVar;
        tub tubVar2;
        ne2 ne2Var2 = this.S2;
        r7 r7Var = this.a3;
        r7 r7Var2 = this.c3;
        if (ne2Var2 == null || ne2Var2.k()) {
            this.b3.setVisibility(4);
            r7Var2.setVisibility(8);
            if (this.S2 == null) {
                r7Var.setVisibility(8);
                return;
            }
        }
        if (this.d2) {
            return;
        }
        j5 j5Var = this.m1;
        tub O02 = gj7.w1(j5Var.a).O0(Long.valueOf(V0()));
        if (O02 != null) {
            this.R2 = O02;
        }
        boolean y = pe2.y(3, this.R2);
        a8 a8Var = this.d3;
        if (!y && (((pe2.T(this.R2) && ((tubVar2 = this.R2) == null || !tubVar2.megagroup)) || (!pe2.t0(this.R2) && !pe2.y(3, this.R2))) && (!pe2.T(this.R2) || (tubVar = this.R2) == null || tubVar.megagroup || !pe2.t0(tubVar)))) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
        ne2 ne2Var3 = this.S2;
        a8 a8Var2 = this.s3;
        a8 a8Var3 = this.r3;
        if (ne2Var3 != null && (a1cVar2 = ne2Var3.b) != null && a1cVar2.can_change_messages_enabled) {
            if (a1cVar2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            a8Var3.setVisibility(i5);
            if (this.S2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            a8Var2.setVisibility(i6);
        } else {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        }
        d1c d1cVar = (d1c) this.S2.d.f(xa7.G1(this.t2));
        ne2 ne2Var4 = this.S2;
        a8 a8Var4 = this.g3;
        if (ne2Var4 != null && !ne2Var4.k() && (d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted)) {
            a8Var4.setVisibility(0);
        } else {
            a8Var4.setVisibility(8);
        }
        if (fna.E0) {
            i = 2131232276;
        } else {
            i = 2131232275;
        }
        a8Var4.setIcon(i);
        if (fna.E0) {
            i2 = 2131742725;
        } else {
            i2 = 2131742726;
        }
        a8Var4.setSubtext(ki6.M0(i2, null));
        ne2 ne2Var5 = this.S2;
        if (ne2Var5 != null && !ne2Var5.k() && DictationAsr.a0()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.h3;
        a8Var5.setVisibility(i3);
        boolean a = of6.a();
        this.i3.a(a, false);
        if (a) {
            i4 = 2131744763;
        } else {
            i4 = 2131744764;
        }
        a8Var5.setSubtext(ki6.M0(i4, null));
        C1();
        boolean C0 = C0();
        a8 a8Var6 = this.q3;
        a8 a8Var7 = this.e3;
        a8 a8Var8 = this.m3;
        a8 a8Var9 = this.n3;
        if (C0) {
            a8Var6.setVisibility(0);
            a8Var7.setVisibility(0);
            if (e1()) {
                a8Var8.setVisibility(0);
                a8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                a8Var8.setVisibility(8);
                a8Var9.setVisibility(8);
            } else {
                a8Var8.setVisibility(0);
            }
            if (c1()) {
                a8Var8.setVisibility(8);
                a8Var7.setVisibility(8);
            }
            if (this.S2.c() && !this.S2.k()) {
                a8Var9.setVisibility(0);
            } else {
                a8Var9.setVisibility(8);
            }
            r7Var2.setVisibility(8);
            boolean z4 = this.S2.w;
            ig5 ig5Var = this.V2;
            ig5Var.f = z4;
            ig5Var.d = 1.0f;
            ig5Var.invalidateSelf();
            boolean z5 = this.S2.w;
            ae5 ae5Var = this.w3;
            if (z5) {
                if (ae5Var == null) {
                    ae5 ae5Var2 = new ae5(this, (byte) 5);
                    this.w3 = ae5Var2;
                    nm.i3(ae5Var2, 1000L);
                }
                a8Var8.setText(ki6.M0(2131742768, null));
            } else {
                if (ae5Var != null) {
                    nm.r(ae5Var);
                    this.w3 = null;
                }
                a8Var8.setText(ki6.M0(2131742793, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.k(ki6.M0(2131742879, null), 2131232368, null);
            } else {
                a8Var9.k(ki6.M0(2131742881, null), 2131232367, null);
            }
            E1();
        } else {
            if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !C0()) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && ((this.S2.c() || z2) && !this.S2.k())) {
                if (z2) {
                    r7Var2.setVisibility(8);
                    a8Var9.setVisibility(0);
                    a8Var9.k(ki6.M0(2131742879, null), 2131232368, null);
                    a8Var9.setContentDescription(ki6.M0(2131742879, null));
                } else {
                    a8Var9.k(ki6.M0(2131742881, null), 2131232367, null);
                    a8Var9.setContentDescription(ki6.M0(2131742881, null));
                    r7Var2.setVisibility(8);
                    a8Var9.setVisibility(0);
                }
            } else {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(8);
            }
            a8Var6.setVisibility(8);
            a8Var7.setVisibility(8);
            a8Var8.setVisibility(8);
        }
        boolean C02 = C0();
        a8 a8Var10 = this.l3;
        if (C02 && this.S2.b.can_change_join_muted && !c1()) {
            a8Var10.setVisibility(0);
        } else {
            a8Var10.setVisibility(8);
        }
        if (c1() && ((ne2Var = this.S2) == null || (a1cVar = ne2Var.b) == null || !a1cVar.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        r7Var.Q(4, z3);
        this.f3.setVisibility(0);
        int visibility = a8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility != 0 && a8Var10.getVisibility() != 0 && a8Var.getVisibility() != 0 && a8Var9.getVisibility() != 0 && a8Var8.getVisibility() != 0 && a8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        k5 k5Var = this.c2;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.T2) && !e1() && this.t2 != null) {
            k5Var.setVisibility(0);
            long G1 = xa7.G1(this.t2);
            boolean D = fj3.D(G1);
            int i7 = j5Var.a;
            if (D) {
                O0 = gj7.w1(i7).b2(Long.valueOf(G1));
            } else {
                O0 = gj7.w1(i7).O0(Long.valueOf(-G1));
            }
            k5Var.setObject(O0);
        } else {
            k5Var.setVisibility(8);
        }
        tub tubVar3 = this.R2;
        if (tubVar3 != null && !pe2.W(tubVar3) && e1() && a8Var.getVisibility() == 8) {
            r7Var.setVisibility(8);
        } else {
            r7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != nm.M(96.0f)) {
            layoutParams.rightMargin = nm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(nm.M(48.0f) << 1);
    }

    public final int B0() {
        qx qxVar = this.I1;
        int childCount = qxVar.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = qxVar.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void B1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.B1():void");
    }

    @Override
    public final void C() {
        LaunchActivity launchActivity;
        ne2 ne2Var;
        ne2 ne2Var2;
        a1c a1cVar;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        we5 we5Var = this.S3;
        if (we5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((lh5) arrayList2.get(i)).f();
                we5Var.removeView((View) arrayList2.get(i));
                ((lh5) arrayList2.get(i)).e();
                ((lh5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (we5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(we5Var);
            }
        }
        of6 of6Var = this.k3;
        if (of6Var.d) {
            of6Var.d = false;
            Thread thread = of6Var.e;
            if (thread != null) {
                thread.interrupt();
                of6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.C();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        rh5.k(getContext());
        ne2 ne2Var3 = this.S2;
        if (ne2Var3 != null) {
            ArrayList arrayList3 = ne2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((d1c) arrayList3.get(i2)).hasCameraFrame = 0;
                ((d1c) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((d1c) arrayList3.get(i2)).videoIndex = 0;
            }
            ne2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.n2 && (launchActivity = this.a2) != null && !launchActivity.isFinishing() && (ne2Var = this.S2) != null) {
            LaunchActivity launchActivity2 = this.a2;
            j5 j5Var = this.m1;
            long j = ne2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ne2Var2 = sharedInstance.groupCall) != null && (a1cVar = ne2Var2.b) != null && a1cVar.id == j) {
                O0(launchActivity2, j5Var, null, null, false, null);
            } else {
                yv7.e().a(new pf5(j, launchActivity2, j5Var), yv7.w2);
            }
        }
    }

    public final boolean C0() {
        a1c a1cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            ne2 ne2Var = this.S2;
            if (ne2Var != null && (a1cVar = ne2Var.b) != null && a1cVar.creator) {
                return true;
            }
            return false;
        }
        return pe2.w(14, this.R2);
    }

    public final void C1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        ne2 ne2Var;
        if (this.k3 != null) {
            int i = 0;
            if (of6.a() && (ne2Var = this.S2) != null && !ne2Var.k() && r5 == this) {
                z = true;
            } else {
                z = false;
            }
            of6 of6Var = this.k3;
            if (z) {
                if (!of6Var.d) {
                    final of6 of6Var2 = this.k3;
                    Context context = getContext();
                    int i2 = this.m1.a;
                    tub tubVar = this.R2;
                    if (tubVar != null) {
                        j = -tubVar.id;
                    } else {
                        j = 0;
                    }
                    if (!of6Var2.d) {
                        of6Var2.d = true;
                        final bl2 w0 = DictationAsr.w0(sq3.f(context, i2, j));
                        boolean M = DictationAsr.M();
                        of6Var2.c = M;
                        if (M) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                xp3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        xp3 xp3Var = k0[i3];
                                        if (DictationAsr.N(xp3Var) && DictationAsr.V(xp3Var)) {
                                            z2 = true;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                }
                                DictationLid.a(context, z2, true);
                            }
                        }
                        StringBuilder sb = new StringBuilder("Dictation: live captions: ");
                        sb.append(w0);
                        if (of6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        g59.r(str, sb);
                        DictationAsr.O0((xp3) w0.b, false, new yp3() {
                            @Override
                            public final void a(boolean z3) {
                                of6 of6Var3 = of6.this;
                                bl2 bl2Var = w0;
                                if (!of6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    of6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new j66(of6Var3, bl2Var, (byte) 18), "LiveCaptions");
                                of6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (of6Var.d) {
                of6 of6Var3 = this.k3;
                if (of6Var3.d) {
                    of6Var3.d = false;
                    Thread thread = of6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        of6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                rf6 rf6Var = this.j3;
                rf6Var.getClass();
                ArrayList arrayList = new ArrayList(rf6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qf6 qf6Var = (qf6) obj;
                    rf6Var.a.remove(qf6Var);
                    rf6Var.removeView(qf6Var);
                }
            }
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            nm.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void D1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.D1(int, boolean):void");
    }

    public final void E0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.E0():void");
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        ne2 ne2Var = this.S2;
        int i = currentTime - ne2Var.b.record_start_date;
        boolean z = ne2Var.w;
        a8 a8Var = this.m3;
        if (z) {
            a8Var.setSubtext(nm.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
        }
    }

    public final void F0() {
        this.x1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom());
        this.y1.invalidate();
        L0();
        K0();
        I0();
        J0();
        M0();
        this.n1.setAlpha(1.0f - this.n5.e);
        G0();
        H0();
    }

    public final void F1(boolean z) {
        float interpolation;
        float f;
        lj ljVar = this.J1;
        if ((ljVar == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (ljVar == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            qu3 qu3Var = this.n4;
            nm.r(qu3Var);
            qu3Var.run();
            ne2 ne2Var = this.S2;
            qx qxVar = this.I1;
            if (ne2Var != null && !ne2Var.k()) {
                qxVar.setVisibility(0);
            } else {
                qxVar.setVisibility(4);
            }
            boolean W = pe2.W(this.R2);
            a8 a8Var = this.q3;
            if (W) {
                a8Var.setText(ki6.M0(2131742933, null));
            } else {
                a8Var.setText(ki6.M0(2131742840, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (h63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            h63 h63Var = h63.f;
            this.O2 = h63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * h63Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        ljVar.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        wf5 wf5Var = this.N1;
        wf5Var.setAlpha(f);
        wf5Var.setScaleX(interpolation);
        wf5Var.setScaleY(interpolation);
        u8 u8Var = this.L1;
        u8Var.setScaleX(f3);
        u8Var.setScaleY(f3);
        u8Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != ljVar.getVisibility()) {
            ljVar.setVisibility(i);
            u8Var.setVisibility(i);
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            re5 re5Var = this.n1;
            re5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            re5Var.invalidate();
        }
        if (i == 3) {
            L0();
            K0();
            M0();
            H0();
            this.b.invalidate();
        }
        if (i == 4) {
            K0();
            this.y1.invalidate();
            this.z1.invalidate();
        }
        if (i == 5) {
            K0();
            this.b.invalidate();
        }
    }

    public final void G0() {
        int i;
        float f = this.v3.b.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        a6 a6Var = this.x1;
        a6Var.setAlpha(f);
        df5 df5Var = this.y1;
        df5Var.setAlpha(f);
        if (a6Var.getVisibility() != i) {
            a6Var.setVisibility(i);
            df5Var.setVisibility(i);
            if (i == 8) {
                cf5 cf5Var = this.z1;
                if (cf5Var.isFocused()) {
                    cf5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        mjf mjfVar = this.r1;
        if (mjfVar != null && mjfVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            re5 re5Var = this.n1;
            boolean z5 = false;
            if (sharedInstance == null) {
                mjfVar.c(2131232450, -1, 0, 0.3f, true, ki6.M0(2131742882, null), false, z);
                if (!pe2.t0(this.R2) && (!pe2.N(this.R2) || !pe2.w(3, this.R2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                ng5 ng5Var = (ng5) re5Var.c.get(mjfVar);
                if (ng5Var != null) {
                    ng5Var.d.a(z4, z);
                    mjfVar.setEnabled(z4);
                }
                mjfVar.b(true, false);
                return;
            }
            ng5 ng5Var2 = (ng5) re5Var.c.get(mjfVar);
            if (ng5Var2 != null) {
                ng5Var2.d.a(true, z);
                mjfVar.setEnabled(true);
            }
            if (!sharedInstance.isBluetoothOn() && !sharedInstance.isBluetoothWillOn()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && sharedInstance.isSpeakerphoneOn()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2) {
                mjfVar.c(2131230920, -1, 0, 0.1f, true, ki6.M0(2131742948, null), false, z);
            } else if (z3) {
                mjfVar.c(2131230928, -1, 0, 0.3f, true, ki6.M0(2131742684, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                mjfVar.c(2131230923, -1, 0, 0.1f, true, ki6.M0(2131742946, null), false, z);
            } else {
                mjfVar.c(2131230928, -1, 0, 0.1f, true, ki6.M0(2131742684, null), false, z);
            }
            mjfVar.b(z3, z);
            U0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231095;
            } else {
                i = 2131231177;
            }
            if (this.S1 != i) {
                this.S1 = i;
                nm.Q3(this.T1, i);
            }
            mjf mjfVar2 = this.p1;
            if (mjfVar2.getVisibility() == 0) {
                mjfVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                if (U0() != 1) {
                    z5 = true;
                }
                mjfVar2.b(z5, z);
            }
        }
    }

    public final void H0() {
        int i;
        vc9 vc9Var = this.C1;
        if (vc9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            vc9Var.setAlpha(f);
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            vc9 vc9Var2 = this.C1;
            if (!vc9Var2.R0 && f == 1.0f) {
                vc9Var2.R0 = true;
            }
        }
    }

    public final void H1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.H1(boolean, boolean):void");
    }

    public final void I0() {
        boolean z = u5;
        re5 re5Var = this.n1;
        if (z) {
            re5Var.setTranslationX(0.0f);
            re5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            re5Var.setTranslationX(fo0Var.e * nm.M(94.0f));
            re5Var.setTranslationY(0.0f);
            return;
        }
        re5Var.setTranslationX(0.0f);
        re5Var.setTranslationY(fo0Var.e * nm.M(94.0f));
    }

    public final void I1() {
        boolean z;
        String str;
        float f;
        float f2;
        tub O0;
        qzc qzcVar;
        a01 a01Var = this.G1;
        if (a01Var != null && this.S2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
                long j = this.S2.P.j(i2);
                d1c d1cVar = (d1c) this.S2.P.f(j);
                if (!d1cVar.self) {
                    we5 we5Var = this.S3;
                    we5Var.getClass();
                    if (we5Var.x.get(xa7.G1(d1cVar.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                        long G1 = xa7.G1(d1cVar.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                qzcVar = gj7.w1(i4).b2(Long.valueOf(G1));
                                O0 = null;
                            } else {
                                O0 = gj7.w1(i4).O0(Long.valueOf(G1));
                                qzcVar = null;
                            }
                            if (qzcVar != null || O0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (qzcVar != null) {
                                    spannableStringBuilder.append(n6f.k(qzcVar, true), new a3f(nm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new a3f(nm.o()), 0);
                                }
                            }
                        }
                        i++;
                        if (i == 2) {
                            break;
                        }
                    }
                }
            }
            if (i > 0) {
                String J0 = ki6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                a01Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            hua subtitleTextView = a01Var.getSubtitleTextView();
            if (e1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(ki6.G(this.S2.b.participants_count + ((!this.H1.P && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.l4) {
                this.l4 = z;
                a01Var.invalidate();
                float f3 = 0.0f;
                a01Var.getSubtitleTextView().setPivotX(0.0f);
                a01Var.getSubtitleTextView().setPivotY(a01Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = a01Var.getSubtitleTextView().animate();
                if (this.l4) {
                    f = 0.98f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (this.l4) {
                    f2 = 0.9f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!this.l4) {
                    f3 = 1.0f;
                }
                scaleY.alpha(f3).setDuration(150L);
                nm.W3(a01Var.getAdditionalSubtitleTextView(), this.l4);
            }
        }
    }

    public final void J0() {
        boolean z = u5;
        ov ovVar = this.d4;
        if (z) {
            ovVar.setTranslationX(0.0f);
            ovVar.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            ovVar.setTranslationX(fo0Var.e * nm.M(94.0f));
            ovVar.setTranslationY(0.0f);
            return;
        }
        ovVar.setTranslationX(0.0f);
        ovVar.setTranslationY(fo0Var.e * nm.M(94.0f));
    }

    public final void J1(boolean z) {
        ne2 ne2Var = this.S2;
        ue5 ue5Var = this.W2;
        if (ne2Var == null) {
            if (pe2.W(this.R2)) {
                ue5Var.b(ki6.M0(2131742907, null), z);
                return;
            } else {
                ue5Var.b(ki6.M0(2131742786, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ne2Var.b.title);
        a01 a01Var = this.G1;
        if (!isEmpty) {
            if (!this.S2.b.title.equals(a01Var.getTitle())) {
                ne2 ne2Var2 = this.S2;
                a01 a01Var2 = this.G1;
                if (z) {
                    a01Var2.S(ne2Var2.b.title, true, 180L, null);
                    a01Var.getTitleTextView().setOnClickListener(new yd5(this, (byte) 9));
                } else {
                    a01Var2.setTitle(ne2Var2.b.title);
                }
                ue5Var.b(this.S2.b.title, z);
            }
        } else {
            tub tubVar = this.R2;
            if (tubVar != null && !tubVar.title.equals(a01Var.getTitle())) {
                tub tubVar2 = this.R2;
                a01 a01Var3 = this.G1;
                if (z) {
                    a01Var3.S(tubVar2.title, true, 180L, null);
                    a01Var.getTitleTextView().setOnClickListener(new yd5(this, (byte) 10));
                } else {
                    a01Var3.setTitle(tubVar2.title);
                }
                if (pe2.W(this.R2)) {
                    if (e1()) {
                        ue5Var.b(this.R2.title, z);
                    } else {
                        ue5Var.b(ki6.M0(2131742892, null), z);
                    }
                } else {
                    ue5Var.b(ki6.M0(2131742751, null), z);
                }
            } else if (this.R2 == null) {
                a01Var.setTitle(ki6.M0(2131751746, null));
                ue5Var.b(ki6.M0(2131751746, null), z);
            }
        }
        hua titleTextView = a01Var.getTitleTextView();
        if (this.S2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new jg5(titleTextView));
                TextView textView = ue5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new jg5(textView), (Drawable) null);
                TextView nextTextView = ue5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new jg5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            ue5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            ue5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void K0() {
        float M;
        int i;
        float f = this.p5.f;
        o0g o0gVar = this.v3;
        float f2 = -((o0gVar.d() - this.b.getPaddingBottom()) + f + (nm.M(68.0f) * this.o5.e) + nm.M(10.0f));
        if (u5) {
            M = (1.0f - this.q5.e) * nm.M(-91.0f);
        } else if (t5) {
            M = 0.0f;
        } else {
            M = ((this.n5.e * nm.M(94.0f)) - (nm.M(104.0f) * this.S3.c)) - nm.M(91.0f);
        }
        float V1 = nm.V1(M, f2, o0gVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - nm.M(250.0f));
        rf6 rf6Var = this.j3;
        if (rf6Var != null) {
            i = rf6Var.getContentHeight();
            rf6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f3 = i;
        fh5 fh5Var = this.U1;
        fh5Var.setTranslationY(V1 - f3);
        fh5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void K1() {
        float f;
        s31 s31Var;
        boolean z;
        if (this.H != null) {
            int M = nm.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.u0) - nm.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.H;
            a01 a01Var = this.G1;
            frameLayout.setTranslationY(nm.V1(((-frameLayout.getTop()) - this.H.getHeight()) + paddingTop + nm.M(10.0f), a01Var.getY() + (-this.H.getTop()) + a01Var.getHeight(), f));
            n41 n41Var = n41.x;
            if (n41Var != null && (s31Var = n41Var.e) != null && s31Var.getParent() != null && s31Var.getParent().getParent() == this.H) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                s31Var.setTop(z);
            }
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * nm.M(64.0f)));
        }
    }

    public final void M0() {
        boolean z;
        float f = this.o5.e;
        float V1 = nm.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(nm.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float V12 = nm.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(nm.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void N0() {
        lh5 lh5Var = this.N4;
        if (lh5Var != null) {
            lh5Var.a.setRoundCorners(nm.M(8.0f));
            lh5 lh5Var2 = this.N4;
            lh5Var2.h = false;
            lh5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        si5 si5Var = this.L4;
        if (si5Var != null && !this.P4 && si5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        si5 si5Var2 = this.L4;
        if (si5Var2 != null) {
            si5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        qg5 qg5Var = this.O4;
        if (qg5Var != null) {
            qg5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override
    public final ArrayList O() {
        return new ArrayList();
    }

    public final void P0(boolean z) {
        if (!this.Q4 && this.X3) {
            if (z) {
                this.Q4 = true;
                o1(false, this.L4);
                return;
            }
            N0();
            this.b.removeView(this.W3);
            this.W3 = null;
            this.r4.setVisibility(8);
            this.b.invalidate();
            this.X3 = false;
            this.Q1.X = true;
            this.I1.invalidate();
            this.T3.setVisibility(8);
            if (this.k2) {
                this.k2 = false;
                z0(true);
            }
            E0();
        }
    }

    public final void Q0(int[] iArr, int i) {
        if (e1()) {
            int i2 = aje.th;
            iArr[0] = aje.v0(null, i2, false);
            iArr[1] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.uh, false), aje.v0(null, aje.ih, false));
            iArr[2] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.Tg, false), aje.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = aje.v0(null, aje.sh, false);
            iArr[1] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.hh, false), aje.v0(null, aje.ih, false));
            iArr[2] = aje.v0(null, aje.gh, false);
        } else if (i == 1) {
            iArr[0] = aje.v0(null, aje.ph, false);
            iArr[1] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.kh, false), aje.v0(null, aje.lh, false));
            iArr[2] = aje.v0(null, aje.jh, false);
        } else if (d1(i)) {
            iArr[0] = aje.v0(null, aje.Th, false);
            iArr[1] = aje.v0(null, aje.Uh, false);
            iArr[2] = aje.v0(null, aje.Vh, false);
        } else {
            int i3 = aje.th;
            iArr[0] = aje.v0(null, i3, false);
            iArr[1] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.vh, false), aje.v0(null, aje.wh, false));
            iArr[2] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.Tg, false), aje.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = ro2.f(0.5f, aje.v0(null, aje.Rh, false), aje.v0(null, aje.Th, false));
        } else if (i == 1) {
            iArr[3] = ro2.f(0.75f, aje.v0(null, aje.kh, false), ro2.f(0.5f, aje.v0(null, aje.oh, false), aje.v0(null, aje.qh, false)));
        } else {
            iArr[3] = ro2.f(0.5f, aje.v0(null, aje.sh, false), aje.v0(null, aje.rh, false));
        }
    }

    public final void R0(oe2 oe2Var) {
        oe2 oe2Var2;
        if (oe2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            we5 we5Var = this.S3;
            if (we5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            qx qxVar = this.I1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    qxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                ArrayList arrayList = new ArrayList();
                li5 li5Var = this.f4;
                ArrayList arrayList2 = this.Q3;
                ArrayList arrayList3 = this.R3;
                if (oe2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        lh5 lh5Var = (lh5) arrayList3.get(i2);
                        sg5 sg5Var = lh5Var.c;
                        if (sg5Var != null) {
                            sg5Var.setRenderer(null);
                            qg5 qg5Var = lh5Var.d;
                            if (qg5Var != null) {
                                qg5Var.setRenderer(null);
                            }
                            sg5 sg5Var2 = lh5Var.e;
                            if (sg5Var2 != null) {
                                sg5Var2.setRenderer(null);
                            }
                            arrayList.add(lh5Var.x);
                            lh5Var.b(false);
                            lh5Var.animate().alpha(0.0f).setListener(new kf5(this, lh5Var, (byte) 0));
                        }
                    }
                    this.E4 = false;
                    li5Var.H(this.e4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        lh5 lh5Var2 = (lh5) arrayList3.get(i3);
                        if (lh5Var2.e != null && ((oe2Var2 = lh5Var2.x) == null || !oe2Var2.equals(oe2Var))) {
                            arrayList.add(lh5Var2.x);
                            lh5Var2.b(false);
                            qg5 qg5Var2 = lh5Var2.d;
                            if (qg5Var2 != null) {
                                qg5Var2.setRenderer(null);
                            }
                            sg5 sg5Var3 = lh5Var2.c;
                            if (sg5Var3 != null) {
                                sg5Var3.setRenderer(null);
                            }
                            lh5Var2.animate().alpha(0.0f).setListener(new kf5(this, lh5Var2, (byte) 1));
                        }
                    }
                    this.E4 = true;
                    li5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        nm.h3(new va5(this, arrayList, (byte) 3));
                    }
                }
                ViewTreeObserver viewTreeObserver = qxVar.getViewTreeObserver();
                tq1 tq1Var = new tq1(this, oe2Var, !we5Var.b);
                this.h4 = tq1Var;
                viewTreeObserver.addOnPreDrawListener(tq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                qxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            if (oe2Var != null) {
                ov ovVar = this.d4;
                if (ovVar.getVisibility() != 0) {
                    ovVar.setVisibility(0);
                    rg5 rg5Var = this.g4;
                    rg5Var.G(ovVar, false);
                    this.k2 = true;
                    if (!we5Var.b) {
                        ArrayList arrayList4 = rg5Var.e;
                        tb6 tb6Var = (tb6) ovVar.getLayoutManager();
                        if (tb6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((oe2) arrayList4.get(i)).equals(oe2Var)) {
                                    tb6Var.g1(i, nm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = qxVar.getViewTreeObserver();
                    y yVar = new y(this, oe2Var, (byte) 3);
                    this.h4 = yVar;
                    viewTreeObserver2.addOnPreDrawListener(yVar);
                    return;
                }
                we5Var.h(oe2Var);
                nm.a4(ovVar);
            } else if (qxVar.getVisibility() != 0) {
                qxVar.setVisibility(0);
                z0(false);
                this.k2 = true;
                ViewTreeObserver viewTreeObserver3 = qxVar.getViewTreeObserver();
                of5 of5Var = new of5(this, (byte) 0);
                this.h4 = of5Var;
                viewTreeObserver3.addOnPreDrawListener(of5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = qxVar.getViewTreeObserver();
                of5 of5Var2 = new of5(this, (byte) 1);
                this.h4 = of5Var2;
                viewTreeObserver4.addOnPreDrawListener(of5Var2);
            }
        }
    }

    public final int U0() {
        Integer num = this.m5;
        if (num != null) {
            return num.intValue();
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return 0;
        }
        int currentAudioRoute = sharedInstance.getCurrentAudioRoute();
        if (currentAudioRoute == 0) {
            return 1;
        }
        if (currentAudioRoute == 1) {
            return 0;
        }
        return 2;
    }

    public final long V0() {
        tub tubVar = this.R2;
        if (tubVar == null) {
            return 0L;
        }
        return tubVar.id;
    }

    public final void W0(boolean z) {
        boolean z2;
        String str;
        xzb xzbVar;
        j5 j5Var = this.m1;
        int i = j5Var.a;
        int i2 = j5Var.a;
        tub O0 = gj7.w1(i).O0(Long.valueOf(V0()));
        if (O0 != null && !pe2.t0(O0)) {
            vub P0 = gj7.w1(i2).P0(V0());
            String K = pe2.K(this.R2, false);
            if (!TextUtils.isEmpty(K)) {
                str = ss6.q(gj7.w1(i2).S2, "/", K, new StringBuilder());
            } else if (P0 != null && (xzbVar = P0.exported_invite) != null) {
                str = xzbVar.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.o1(this.R2);
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new lk1(this, P0, z, (byte) 4));
                return;
            }
            k1(null, str, true, z);
        } else if (this.S2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                ?? tLMethod2 = new TLMethod();
                ne2 ne2Var = this.S2;
                tLMethod2.call = ne2Var.h(ne2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod2.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new ge5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            we5 we5Var = this.S3;
            if (we5Var.b) {
                return we5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.b2;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.b.removeView(undoViewArr[0]);
            this.b.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void Z0() {
        VoIPService sharedInstance;
        int i;
        d1c d1cVar;
        if (!this.m2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.m2 = true;
            this.w2.addAll(this.S2.g);
            this.x2.addAll(this.i2);
            this.y2.addAll(this.S2.j);
            this.z2.addAll(this.S2.m);
            this.A2.addAll(this.S2.l);
            this.L3 = sharedInstance.getCallState();
            ne2 ne2Var = this.S2;
            if (ne2Var == null) {
                ne2 ne2Var2 = sharedInstance.groupCall;
                this.S2 = ne2Var2;
                this.g4.c = ne2Var2;
                this.S3.setGroupCall(ne2Var2);
                ne2Var = this.S2;
                this.f4.c = ne2Var;
            }
            fh5 fh5Var = this.U1;
            if (fh5Var != null) {
                fh5Var.J0(this.m1.a, ne2Var.h(false));
            }
            this.G1.setTitleRightMargin(nm.M(48.0f) << 1);
            ArrayList arrayList = this.S2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((d1c) arrayList.get(i2)).lastActiveDate = d1cVar.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            wf5 wf5Var = this.N1;
            if (wf5Var != null && wf5Var.getVisibility() == 0) {
                this.s1.c(2131230922, -1, aje.v0(null, aje.mh, false), 0.3f, false, ki6.M0(2131742809, null), false, true);
                G1(true);
                if (pe2.W(this.R2)) {
                    i = 2131742926;
                } else {
                    i = 2131742825;
                }
                this.q3.setText(ki6.M0(i, null));
                qx qxVar = this.I1;
                qxVar.setVisibility(0);
                r7 r7Var = this.b3;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qxVar, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qxVar, View.TRANSLATION_Y, nm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wf5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(wf5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(wf5Var, property, 0.0f);
                hua huaVar = this.M1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(huaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(huaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(huaVar, property, 0.0f);
                hua huaVar2 = this.O1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(huaVar2, property2, 0.0f), ObjectAnimator.ofFloat(huaVar2, property3, 0.0f), ObjectAnimator.ofFloat(huaVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(h63.g);
                animatorSet.addListener(new hf5(this, (byte) 1));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            j5 j5Var = this.m1;
            qzc b2 = gj7.w1(j5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                ze[] zeVarArr = {new ze(3, null, getContext())};
                ?? tLMethod = new TLMethod();
                tLMethod.users = new ArrayList<>();
                ne2 ne2Var = this.S2;
                tLMethod.call = ne2Var.h(ne2Var.a);
                ?? tLObject = new TLObject();
                tLObject.user_id = b2.id;
                tLObject.access_hash = b2.access_hash;
                tLMethod.users.add(tLObject);
                int sendRequest = ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod, new le5(this, j, zeVarArr, b2, z, (g8e) tLMethod));
                if (sendRequest != 0) {
                    nm.i3(new lb5(this, zeVarArr, sendRequest, (byte) 1), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        float f;
        int M = nm.M(74.0f);
        float f2 = this.r2 - M;
        if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - nm.M(14.0f)));
        } else {
            f = 0.0f;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        d1c d1cVar;
        int i3;
        int i4;
        d1c d1cVar2;
        int i5;
        int i6;
        String M0;
        oe2 oe2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = yv7.x2;
        qx qxVar = this.I1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            ne2 ne2Var = this.S2;
            if (ne2Var != null && ne2Var.b.id == l.longValue()) {
                ne2 ne2Var2 = this.S2;
                if (ne2Var2.b instanceof k1c) {
                    dismiss();
                    return;
                }
                int i9 = (this.l2 > 0L ? 1 : (this.l2 == 0L ? 0 : -1));
                j5 j5Var = this.m1;
                if (i9 == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !ne2Var2.k())) {
                    try {
                        Intent intent = new Intent(this.a2, VoIPService.class);
                        intent.putExtra("chat_id", V0());
                        intent.putExtra("createGroupCall", false);
                        intent.putExtra("hasFewPeers", this.T2);
                        intent.putExtra("peerChannelId", this.Q2.channel_id);
                        intent.putExtra("peerChatId", this.Q2.chat_id);
                        intent.putExtra("peerUserId", this.Q2.user_id);
                        intent.putExtra("hash", this.U2);
                        intent.putExtra("peerAccessHash", this.Q2.access_hash);
                        intent.putExtra("is_outgoing", true);
                        intent.putExtra("start_incall_activity", false);
                        intent.putExtra("account", j5Var.a);
                        intent.putExtra("scheduleDate", this.b4);
                        this.a2.startService(intent);
                    } catch (Throwable th) {
                        tg4.g(th, true);
                    }
                    this.l2 = SystemClock.elapsedRealtime();
                    nm.i3(new ae5(this, (byte) 3), 3000L);
                }
                if (e1() && !this.S2.k()) {
                    if (!this.n2) {
                        this.n2 = true;
                        dismiss();
                        return;
                    }
                    return;
                }
                if (!this.m2 && VoIPService.getSharedInstance() != null) {
                    this.S2.b(false);
                    Z0();
                    VoIPService.getSharedInstance().playConnectedSound();
                }
                A1();
                int childCount = qxVar.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = qxVar.getChildAt(i10);
                    if (childAt instanceof si5) {
                        ((si5) childAt).a(true, false);
                    }
                }
                if (this.L4 != null) {
                    this.k2 = true;
                } else {
                    z0(true);
                }
                I1();
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.y3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                H1(true, booleanValue);
                J1(true);
                if (z && ((b = this.y3) == 1 || b == 0)) {
                    Y0().j(38, 0L, null);
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().playAllowTalkSound();
                    }
                }
                if (objArr.length >= 4) {
                    Long l2 = (Long) objArr[3];
                    long longValue = l2.longValue();
                    if (longValue != 0) {
                        if (!c1() || (sharedInstance = VoIPService.getSharedInstance()) == null || longValue != sharedInstance.convertingFromCallWithUserId) {
                            try {
                                ArrayList arrayList = gj7.w1(j5Var.a).y;
                                if (arrayList != null) {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size) {
                                            break;
                                        }
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        if (((yxb) obj).id == longValue) {
                                            i8 = 1;
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (fj3.D(longValue)) {
                                qzc b22 = gj7.w1(j5Var.a).b2(l2);
                                if (b22 != null) {
                                    if (this.S2.b.participants_count < 250 || n6f.y(b22) || b22.verified || i8 != 0) {
                                        Y0().k(0L, 44, b22, this.R2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            tub O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-longValue));
                            if (O0 != null) {
                                if (this.S2.b.participants_count < 250 || !pe2.r0(O0) || O0.verified || i8 != 0) {
                                    Y0().k(0L, 44, O0, this.R2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == yv7.z2) {
            we5 we5Var = this.S3;
            if (we5Var.b && this.S2 != null) {
                boolean c = we5Var.c();
                ne2 ne2Var3 = this.S2;
                if (ne2Var3 != null && we5Var.b && (oe2Var = we5Var.e) != null && ne2Var3.d.f(xa7.G1(oe2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    oe2 oe2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        oe2 oe2Var3 = (oe2) arrayList2.get(i8);
                        if (this.S2.P.g(xa7.G1(oe2Var3.a.peer), null) != null) {
                            d1c d1cVar3 = oe2Var3.a;
                            if (!d1cVar3.muted_by_you && we5Var.d != xa7.G1(d1cVar3.peer)) {
                                oe2Var2 = oe2Var3;
                            }
                        }
                        i8++;
                    }
                    if (oe2Var2 != null) {
                        R0(oe2Var2);
                    }
                }
            }
            we5Var.setVisibleParticipant(true);
            I1();
        } else if (i == yv7.W4) {
            s1(((Float) objArr[0]).floatValue());
        } else if (i == yv7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (pe2.W(this.R2)) {
                        M0 = ki6.M0(2131742897, null);
                    } else {
                        M0 = ki6.M0(2131742764, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = h50.k(new StringBuilder(ki6.M0(2131751028, null)), "\n", str);
                } else if (pe2.W(this.R2)) {
                    M0 = ki6.M0(2131742923, null);
                } else {
                    M0 = ki6.M0(2131742815, null);
                }
                AlertDialog$Builder K = qk.K(getContext(), ki6.M0(2131742751, null), M0);
                K.i(new fe5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        } else if (i == yv7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long G1 = xa7.G1(this.t2);
            ne2 ne2Var4 = this.S2;
            if (ne2Var4 != null && vubVar.id == (-G1) && (d1cVar2 = (d1c) ne2Var4.d.f(G1)) != null) {
                d1cVar2.about = vubVar.about;
                z0(true);
                nm.a4(qxVar);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt2 = this.t4.getChildAt(i8);
                        if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            a8 a8Var = (a8) childAt2;
                            if (TextUtils.isEmpty(d1cVar2.about)) {
                                i5 = 2131742951;
                            } else {
                                i5 = 2131742861;
                            }
                            String M02 = ki6.M0(i5, null);
                            if (TextUtils.isEmpty(d1cVar2.about)) {
                                i6 = 2131232058;
                            } else {
                                i6 = 2131232200;
                            }
                            a8Var.k(M02, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == yv7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
            }
        } else if (i == yv7.C2) {
            int childCount2 = qxVar.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                kg9 J = qxVar.J(qxVar.getChildAt(i8));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof si5) {
                        si5 si5Var = (si5) view;
                        if (si5Var.getParticipant() != null) {
                            si5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == yv7.G0) {
            Long l3 = (Long) objArr[0];
            long G12 = xa7.G1(this.t2);
            if (this.S2 != null && G12 == l3.longValue() && (d1cVar = (d1c) this.S2.d.f(G12)) != null) {
                d1cVar.about = ((rzc) objArr[1]).about;
                z0(true);
                nm.a4(qxVar);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt3 = this.t4.getChildAt(i8);
                        if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            a8 a8Var2 = (a8) childAt3;
                            if (TextUtils.isEmpty(d1cVar.about)) {
                                i3 = 2131742952;
                            } else {
                                i3 = 2131742862;
                            }
                            String M03 = ki6.M0(i3, null);
                            if (TextUtils.isEmpty(d1cVar.about)) {
                                i4 = 2131232058;
                            } else {
                                i4 = 2131232200;
                            }
                            a8Var2.k(M03, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == yv7.l0) {
            z0(true);
            nm.a4(qxVar);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = gj7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            nm.a4(qxVar);
        } else if (i == yv7.A2) {
            jf5 jf5Var = this.s2;
            if (jf5Var != null) {
                jf5Var.a(true, true);
            }
            A1();
        } else if (i == yv7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            ag5 ag5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            ag5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        gk5 gk5Var = this.x3;
        if (gk5Var != null) {
            gk5Var.dismiss();
        }
        this.k2 = true;
        yv7.e().k(yv7.G2, new Object[0]);
        j5 j5Var = this.m1;
        int i = j5Var.a;
        int i2 = j5Var.a;
        yv7.f(i).n(this, yv7.O0);
        yv7.f(i2).n(this, yv7.x2);
        yv7.f(i2).n(this, yv7.V);
        yv7.f(i2).n(this, yv7.w1);
        yv7.f(i2).n(this, yv7.C2);
        yv7.f(i2).n(this, yv7.G0);
        yv7.f(i2).n(this, yv7.l0);
        yv7.f(i2).n(this, 2);
        yv7.f(i2).n(this, yv7.A2);
        yv7.f(i2).n(this, yv7.z2);
        yv7.f(i2).n(this, yv7.Y3);
        yv7.e().n(this, yv7.W4);
        yv7.e().n(this, yv7.E2);
        super.dismiss();
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (this.a2 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.a2.getSystemService("audio");
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                UndoView Y0 = Y0();
                if (z) {
                    i = 42;
                } else {
                    i = 43;
                }
                Y0.j(i, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean e1() {
        ne2 ne2Var = this.S2;
        if (ne2Var != null && ne2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    public final void f1(LaunchActivity launchActivity, ne2 ne2Var, View view, int i) {
        tub tubVar;
        final Long l;
        boolean z;
        final me2 me2Var;
        if (view instanceof sg5) {
            R0(((sg5) view).getParticipant());
        } else if (view instanceof si5) {
            w1((si5) view);
        } else {
            boolean z2 = view instanceof tg5;
            Collection collection = null;
            hg5 hg5Var = this.H1;
            if (z2) {
                tg5 tg5Var = (tg5) view;
                if (tg5Var.getUser() != null) {
                    if (c1()) {
                        int i2 = i - hg5Var.n;
                        if (i2 >= 0 && i2 < this.S2.m.size()) {
                            l = (Long) this.S2.m.get(i - hg5Var.n);
                        } else {
                            int i3 = i - hg5Var.s;
                            if (i3 >= 0 && i3 < this.S2.l.size()) {
                                l = (Long) this.S2.l.get(i - hg5Var.s);
                            } else {
                                int i4 = i - hg5Var.f;
                                if (this.k2) {
                                    if (i4 >= 0) {
                                        ArrayList arrayList = this.y2;
                                        if (i4 < arrayList.size()) {
                                            l = (Long) arrayList.get(i4);
                                            z = false;
                                        }
                                    }
                                    l = null;
                                    z = false;
                                } else {
                                    if (i4 >= 0 && i4 < this.S2.j.size()) {
                                        l = (Long) this.S2.j.get(i4);
                                        z = false;
                                    }
                                    l = null;
                                    z = false;
                                }
                                if (z && (me2Var = (me2) this.S2.k.get(l)) != null) {
                                    g16 I = g16.I(this.c, this.K0, tg5Var);
                                    I.l(2131232144, ki6.M0(2131749102, null), new Runnable(this) {
                                        public final mg5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            me2 me2Var2 = me2Var;
                                            final mg5 mg5Var = this.b;
                                            mg5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.msg_id = me2Var2.a;
                                                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(tLMethod, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            mg5 mg5Var2 = mg5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof ezc) {
                                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        mg5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof ezc) {
                                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        mg5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ne2 ne2Var2 = mg5Var.S2;
                                                    if (ne2Var2 != null) {
                                                        me2Var2.b = false;
                                                        ne2Var2.k.put(l2, me2Var2);
                                                        mg5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ?? tLMethod2 = new TLMethod();
                                                    tLMethod2.msg_id = me2Var2.a;
                                                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(tLMethod2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            mg5 mg5Var2 = mg5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof ezc) {
                                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        mg5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof ezc) {
                                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        mg5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(me2Var2.a));
                                                    gj7.w1(mg5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ne2 ne2Var3 = mg5Var.S2;
                                                    if (ne2Var3 != null) {
                                                        ne2Var3.j.remove(l2);
                                                        mg5Var.S2.n.remove(l2);
                                                        mg5Var.S2.k.remove(l2);
                                                        mg5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, me2Var.a());
                                    I.b(2131232343, ki6.M0(2131749113, null), new Runnable(this) {
                                        public final mg5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            me2 me2Var2 = me2Var;
                                            final mg5 mg5Var = this.b;
                                            mg5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.msg_id = me2Var2.a;
                                                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(tLMethod, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            mg5 mg5Var2 = mg5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof ezc) {
                                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        mg5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof ezc) {
                                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        mg5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ne2 ne2Var2 = mg5Var.S2;
                                                    if (ne2Var2 != null) {
                                                        me2Var2.b = false;
                                                        ne2Var2.k.put(l2, me2Var2);
                                                        mg5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ?? tLMethod2 = new TLMethod();
                                                    tLMethod2.msg_id = me2Var2.a;
                                                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(tLMethod2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            mg5 mg5Var2 = mg5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof ezc) {
                                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        mg5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof ezc) {
                                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        mg5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(me2Var2.a));
                                                    gj7.w1(mg5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ne2 ne2Var3 = mg5Var.S2;
                                                    if (ne2Var3 != null) {
                                                        ne2Var3.j.remove(l2);
                                                        mg5Var.S2.n.remove(l2);
                                                        mg5Var.S2.k.remove(l2);
                                                        mg5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(aje.a0(nm.M(8.0f), nm.M(8.0f), this.v2.getColor()));
                                    I.s = (short) 96;
                                    I.c0();
                                    return;
                                }
                                return;
                            }
                        }
                        z = true;
                        if (z) {
                            return;
                        }
                        return;
                    }
                    this.a2.P0(this.a);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", tg5Var.getUser().id);
                    if (tg5Var.a.getImageReceiver().D()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.a2.u0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == hg5Var.x) {
                if (pe2.T(this.R2) && (tubVar = this.R2) != null && !tubVar.megagroup && pe2.t0(tubVar)) {
                    W0(false);
                    return;
                }
                j5 j5Var = this.m1;
                vub P0 = gj7.w1(j5Var.a).P0(V0());
                if (P0 != null) {
                    this.p2 = false;
                    Context context = getContext();
                    int i5 = j5Var.a;
                    tub tubVar2 = this.R2;
                    ne2 ne2Var2 = this.S2;
                    gk5 gk5Var = new gk5(context, i5, tubVar2, P0, ne2Var2.d, ne2Var2.n);
                    this.x3 = gk5Var;
                    gk5Var.setOnDismissListener(new fe5(this, (byte) 3));
                    gk5 gk5Var2 = this.x3;
                    gk5Var2.Z1 = new oe5(this);
                    gk5Var2.show();
                }
            } else if (i == hg5Var.y) {
                ne2 ne2Var3 = this.S2;
                if (ne2Var3 != null && ne2Var3.b != null) {
                    u6f u6fVar = new u6f(launchActivity, this.a, new w73());
                    ne2 ne2Var4 = this.S2;
                    if (ne2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(ne2Var4.e).map(new v10((byte) 8)).collect(Collectors.toSet());
                    }
                    u6fVar.r2.addAll(collection);
                    u6fVar.b1(false, true);
                    u6fVar.q2 = new ae5(this, (byte) 9);
                    u6fVar.b1(false, true);
                    u6fVar.s2 = new jg2(this, ne2Var, (byte) 26);
                    u6fVar.show();
                }
            } else if (i == hg5Var.H) {
                l1();
            }
        }
    }

    @Override
    public final boolean g0() {
        s5 = true;
        yv7.e().k(yv7.G2, new Object[0]);
        rh5.k(getContext());
        return false;
    }

    public final void g1(dz0 dz0Var, ze zeVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.p2) {
            e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof yv1) {
                boolean pa = ((yv1) eVar).pa();
                this.p2 = true;
                this.q2 = true;
                di diVar = new di(dz0Var, editTextBoldCursor, z, zeVar, (byte) 20);
                if (pa) {
                    j = 200;
                } else {
                    j = 0;
                }
                nm.i3(diVar, j);
                return;
            }
            this.p2 = true;
            this.q2 = true;
            if (dz0Var != null) {
                dz0Var.s0(true);
            } else if (zeVar != null) {
                zeVar.l(true);
            }
            if (z) {
                nm.i3(new k(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((lh5) arrayList.get(i)).j(false);
        }
        vf5 vf5Var = this.D1;
        itf itfVar = vf5Var.w;
        if (itfVar != null) {
            itfVar.b(false);
        }
        vf5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        ov ovVar = this.d4;
        if (ovVar.getVisibility() == 0) {
            this.g4.G(ovVar, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((lh5) arrayList.get(i)).j(true);
        }
        vf5 vf5Var = this.D1;
        itf itfVar = vf5Var.w;
        if (itfVar != null) {
            itfVar.b(true);
        }
        vf5Var.J = false;
        this.z1.v();
    }

    public final void k1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.k1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void l1() {
        ne2 ne2Var = this.S2;
        if (ne2Var != null && ne2Var.b != null) {
            ze zeVar = new ze(3, null, getContext());
            zeVar.r(300L);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.call = tLObject;
            a1c a1cVar = this.S2.b;
            tLObject.id = a1cVar.id;
            tLObject.access_hash = a1cVar.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new dp0(this, zeVar, (Object) tLMethod, (byte) 29));
        }
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(aje.v0(null, aje.xh, false));
            }
            r7 r7Var = this.a3;
            if (r7Var != null) {
                int i = aje.Qg;
                r7Var.O(aje.v0(null, i, false), false);
                r7Var.O(aje.v0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(aje.v0(null, aje.Ng, false));
            }
            int v0 = aje.v0(null, aje.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, aje.v0(null, aje.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void n1(d1c d1cVar, final long j, int i) {
        TLObject O0;
        int i2;
        int i3;
        String str;
        int i4;
        String str2;
        int i5;
        int i6;
        int i7;
        ?? r14;
        TextView textView;
        int i8;
        int i9;
        String str3;
        String str4;
        ?? r15;
        int i10;
        int i11;
        int i12;
        String str5;
        int i13;
        EditText editText;
        int i14;
        String M0;
        int i15;
        ?? r22;
        FrameLayout frameLayout;
        String M02;
        int i16;
        int i17;
        int i18;
        int M;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i19 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            j5 j5Var = this.m1;
            if (i19 > 0) {
                O0 = gj7.w1(j5Var.a).b2(Long.valueOf(j));
            } else {
                O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-j));
            }
            TLObject tLObject = O0;
            boolean z = true;
            if (i != 0 && i != 2 && i != 3) {
                if (i == 6) {
                    this.a2.P0(this.a);
                    Bundle bundle = new Bundle();
                    if (i19 > 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    this.a2.u0(new yv1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.a2.P0(this.a);
                    e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
                    if ((eVar instanceof yv1) && ((yv1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.a2.u0(new yv1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    D1(2, true);
                } else if (i == 9) {
                    ou5 ou5Var = this.Z3;
                    if (ou5Var == null || !ou5Var.g()) {
                        qzc f = b6f.h(j5Var.a).f();
                        ou5 ou5Var2 = new ou5(0, true, true);
                        this.Z3 = ou5Var2;
                        ou5Var2.L = true;
                        ou5Var2.V = true;
                        ou5Var2.K = true;
                        ou5Var2.N = true;
                        ou5Var2.W = true;
                        ou5Var2.a = this.a2.O().getLastFragment();
                        ou5 ou5Var3 = this.Z3;
                        xf5 xf5Var = new xf5(this, j);
                        this.a4 = xf5Var;
                        ou5Var3.b = xf5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        ou5Var3.n(z, new ae5(this, (byte) 8), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = d1cVar.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = qk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M0 = ki6.M0(2131743214, null);
                    } else {
                        M0 = ki6.M0(2131751382, null);
                    }
                    String str7 = M0;
                    final ze zeVar = alertDialog$Builder.a;
                    zeVar.V = str7;
                    if (i19 > 0) {
                        i15 = 2131742841;
                    } else {
                        i15 = 2131751385;
                    }
                    zeVar.X = ki6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r22 = false;
                        if (gj7.w1(i20).P0(j2) == null) {
                            gj7.w1(i20).j3(ConnectionsManager.generateClassGuid(), j2, true);
                            r22 = false;
                        }
                    } else {
                        r22 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = aje.Qg;
                    cke.X(editText2, i21, null);
                    if (i19 > 0) {
                        M02 = ki6.M0(2131743214, null);
                    } else {
                        M02 = ki6.M0(2131751382, null);
                    }
                    editText2.setHint(M02);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(aje.R(context));
                    editText2.setMaxLines(4);
                    editText2.setRawInputType(147457);
                    editText2.setImeOptions(6);
                    if (i19 > 0) {
                        i16 = 70;
                    } else {
                        i16 = 255;
                    }
                    hj hjVar = new hj(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r22] = hjVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(aje.v0(null, aje.v6, r22));
                    numberTextView.setImportantForAccessibility(2);
                    if (ki6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, nqh.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (ki6.a0) {
                        i18 = nm.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = nm.M(8.0f);
                    if (ki6.a0) {
                        M = 0;
                    } else {
                        M = nm.M(24.0f);
                    }
                    editText2.setPadding(i18, M2, M, nm.M(8.0f));
                    editText2.addTextChangedListener(new ij(i16, numberTextView));
                    nm.Y3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final ch chVar = new ch(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(ki6.M0(2131745508, null), chVar);
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    zeVar.R = new mg(editText2, (byte) 1);
                    frameLayout3.addView(editText2, nqh.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    nm.J3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                ze zeVar2 = zeVar;
                                if (zeVar2.isShowing()) {
                                    chVar.u(zeVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    zeVar.k(aje.v0(null, aje.dh, false));
                    zeVar.show();
                    zeVar.p(aje.v0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = qk.a;
                    if (fj3.D(j)) {
                        qzc b2 = gj7.w1(i22).b2(Long.valueOf(j));
                        str3 = b2.first_name;
                        str4 = b2.last_name;
                    } else {
                        str3 = gj7.w1(i22).O0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131742860;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131742859;
                    }
                    String M03 = ki6.M0(i10, r15);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M03;
                    LinearLayout j3 = g59.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = aje.Qg;
                    cke.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (ki6.a0) {
                        i11 = 5;
                    } else {
                        i11 = 3;
                    }
                    editText3.setGravity(i11);
                    editText3.setInputType(49152);
                    if (i19 > 0) {
                        i12 = 5;
                    } else {
                        i12 = 6;
                    }
                    editText3.setImeOptions(i12);
                    if (i19 > 0) {
                        i13 = 2131750612;
                        str5 = null;
                    } else {
                        str5 = null;
                        i13 = 2131742858;
                    }
                    editText3.setHint(ki6.M0(i13, str5));
                    editText3.setBackground(aje.R(context2));
                    editText3.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        cke.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (ki6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(ki6.M0(2131748671, null));
                        editText.setBackground(aje.R(context2));
                        editText.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                    } else {
                        editText = null;
                    }
                    nm.J3(editText3);
                    j3.addView(editText3, nqh.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, nqh.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(j3);
                    EditText editText4 = editText;
                    xg xgVar = new xg(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(ki6.M0(2131745508, null), xgVar);
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    zeVar2.R = new yg(editText3, editText4, (byte) 0);
                    zeVar2.k(aje.v0(null, aje.dh, false));
                    zeVar2.show();
                    zeVar2.p(aje.v0(null, i23, false));
                    zg zgVar = new zg(zeVar2, xgVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(zgVar);
                    } else {
                        editText3.setOnEditorActionListener(zgVar);
                    }
                } else if (i == 5) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, tLObject, 35);
                    sharedInstance.setParticipantVolume(d1cVar, 0);
                } else {
                    if ((d1cVar.flags & 128) != 0 && d1cVar.volume == 0) {
                        d1cVar.volume = 10000;
                        d1cVar.volume_by_admin = false;
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, 10000, null, null);
                    } else {
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, null, null, null);
                    }
                    sharedInstance.setParticipantVolume(d1cVar, pe2.H(d1cVar));
                    UndoView Y0 = Y0();
                    if (i == i8) {
                        i9 = 31;
                    } else {
                        i9 = 36;
                    }
                    Y0.k(0L, i9, tLObject, null, null, null);
                }
            } else if (i == 0) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    Y0().k(0L, 30, tLObject, null, null, null);
                }
            } else {
                ?? alertDialog$Builder3 = new AlertDialog$Builder(getContext());
                int i24 = aje.Yg;
                ze zeVar3 = alertDialog$Builder3.a;
                zeVar3.M = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = aje.Qg;
                cke.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (ki6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.s(nm.M(12.0f));
                cg0 cg0Var = new cg0(getContext());
                cg0Var.setRoundRadius(nm.M(20.0f));
                if (ki6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(cg0Var, nqh.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                sd0Var.q(tLObject);
                boolean z2 = tLObject instanceof qzc;
                if (z2) {
                    qzc qzcVar = (qzc) tLObject;
                    cg0Var.g(qzcVar, sd0Var);
                    str = n6f.k(qzcVar, true);
                } else {
                    tub tubVar = (tub) tLObject;
                    cg0Var.g(tubVar, sd0Var);
                    str = tubVar.title;
                }
                TextView textView3 = new TextView(getContext());
                rh4.w(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (ki6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView3.setGravity(i4 | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                tub tubVar2 = this.R2;
                if (tubVar2 != null) {
                    str2 = tubVar2.title;
                } else {
                    str2 = "";
                }
                if (i == 2) {
                    if (c1()) {
                        textView3.setText(ki6.M0(2131742866, null));
                        g59.q(null, null, 2131742867, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(ki6.M0(2131742790, null));
                        if (pe2.W(this.R2)) {
                            g59.q(null, null, 2131742909, new Object[]{str, str2}, textView2);
                        } else {
                            g59.q(null, null, 2131742791, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(ki6.M0(2131742847, null));
                    g59.q(null, null, 2131742848, new Object[]{str, str2}, textView2);
                }
                boolean z3 = ki6.a0;
                if (z3) {
                    i5 = 5;
                } else {
                    i5 = 3;
                }
                int i26 = i5 | 48;
                int i27 = 76;
                if (z3) {
                    i6 = 21;
                } else {
                    i6 = 76;
                }
                float f2 = i6;
                if (!z3) {
                    i27 = 21;
                }
                frameLayout4.addView(textView3, nqh.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (ki6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, nqh.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder3.j(ki6.M0(2131742756, null), new ix3(this, tLObject, (byte) 8));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(ki6.M0(2131742849, null), new hu0(this, (qzc) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(ki6.M0(2131752532, r14), r14);
                zeVar3.k(aje.v0(r14, aje.dh, false));
                zeVar3.show();
                if (i == 2 && (textView = (TextView) zeVar3.d(-1)) != null) {
                    cke.X(textView, aje.eh, r14);
                }
            }
        }
    }

    public final void o1(boolean r18, defpackage.si5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.o1(boolean, si5):void");
    }

    @Override
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        qx qxVar = this.I1;
        if (qxVar.getVisibility() == 0) {
            nm.a4(qxVar);
        }
        ov ovVar = this.d4;
        if (ovVar.getVisibility() == 0) {
            nm.a4(ovVar);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((lh5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        jf5 jf5Var = this.s2;
        if (jf5Var != null) {
            jf5Var.a(false, false);
        } else if (this.X3) {
            P0(true);
        } else if (this.S3.b) {
            R0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((lh5) arrayList.get(i)).j(true);
        }
        jf5 jf5Var = this.s2;
        if (jf5Var != null && VoIPService.getSharedInstance() != null) {
            jf5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.add(this.m4);
    }

    @Override
    public final void onStateChanged(int i) {
        this.L3 = i;
        H1(isShowing(), false);
    }

    public final void p1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        h4c h;
        long j;
        this.z1.setText("");
        ne2 ne2Var = this.S2;
        if (ne2Var != null && ne2Var.b != null && (h = ne2Var.h(ne2Var.a)) != null) {
            ne2 ne2Var2 = this.S2;
            long j2 = ne2Var2.b.id;
            cic cicVar = ne2Var2.J;
            if (cicVar != null) {
                j = fj3.n(cicVar);
            } else {
                j = b6f.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void q1(float f) {
        float f2;
        int i;
        int i2;
        this.M3 = f;
        we5 we5Var = this.S3;
        if (we5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = we5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = aje.Sg;
        int v0 = aje.v0(null, i3, false);
        int i4 = aje.Pg;
        int U0 = nm.U0(f, 1.0f, v0, aje.v0(null, i4, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = nm.U0(max, 1.0f, aje.v0(null, i3, false), aje.v0(null, i4, false));
        int U02 = nm.U0(f, 1.0f, aje.v0(null, aje.Tg, false), aje.v0(null, aje.ch, false));
        ag5 ag5Var = this.h2;
        if (ag5Var != null) {
            ag5Var.j = U02;
            ub ubVar = ag5Var.g;
            if (ubVar != null) {
                ubVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        qx qxVar = this.I1;
        qxVar.setGlowColor(U02);
        byte b = this.y3;
        if (b == 3 || d1(b)) {
            this.u1.invalidate();
        }
        View view = this.y4;
        if (view != null) {
            int i5 = this.N3;
            int[] iArr = this.B4;
            iArr[0] = i5;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.A4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.A4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.z4.setBackgroundColor(iArr[0]);
        }
        int U03 = nm.U0(f, 1.0f, aje.v0(null, aje.mh, false), aje.v0(null, aje.nh, false));
        this.s1.a(U03, U03);
        int U04 = nm.U0(f, 1.0f, aje.v0(null, aje.Ug, false), aje.v0(null, aje.Xg, false));
        int U05 = nm.U0(f, 1.0f, aje.v0(null, aje.Vg, false), aje.v0(null, aje.ah, false));
        int u0 = aje.u0(aje.xi, this.K0);
        int childCount = qxVar.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = qxVar.getChildAt(i6);
            if (childAt instanceof mi5) {
                mi5 mi5Var = (mi5) childAt;
                if (c1()) {
                    mi5Var.a(u0, u0);
                } else {
                    mi5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof si5;
                a01 a01Var = this.G1;
                if (z) {
                    si5 si5Var = (si5) childAt;
                    if (a01Var.getTag() != null) {
                        i2 = aje.ah;
                    } else {
                        i2 = aje.Vg;
                    }
                    si5Var.f(i2, U05);
                } else if (childAt instanceof tg5) {
                    tg5 tg5Var = (tg5) childAt;
                    if (a01Var.getTag() != null) {
                        i = aje.ah;
                    } else {
                        i = aje.Vg;
                    }
                    tg5Var.a(i, U05);
                }
            }
        }
        this.b.invalidate();
        qxVar.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        ne2 ne2Var = this.S2;
        tLMethod.call = ne2Var.h(ne2Var.a);
        tLMethod.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        is3 is3Var = Utilities.d;
        Objects.requireNonNull(is3Var);
        connectionsManager.sendRequestTyped(tLMethod, new ig2(is3Var, (byte) 0), new he5(this, (byte) 0));
    }

    public final void s1(float f) {
        qx qxVar;
        d1c d1cVar;
        ArrayList arrayList;
        kg9 N;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        ne2 ne2Var = this.S2;
        if (ne2Var != null && (qxVar = this.I1) != null && (d1cVar = (d1c) ne2Var.d.f(xa7.G1(this.t2))) != null) {
            we5 we5Var = this.S3;
            if (!we5Var.b) {
                if (this.k2) {
                    arrayList = this.w2;
                } else {
                    arrayList = this.S2.g;
                }
                int indexOf = arrayList.indexOf(d1cVar);
                if (indexOf >= 0 && (N = qxVar.N(indexOf + this.H1.d)) != null) {
                    View view = N.a;
                    if (view instanceof si5) {
                        ((si5) view).setAmplitude(f * 15.0f);
                        if (view == this.L4 && !this.c4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    ov ovVar = this.d4;
                    if (i >= ovVar.getChildCount()) {
                        break;
                    }
                    qg5 qg5Var = (qg5) ovVar.getChildAt(i);
                    if (xa7.G1(qg5Var.getParticipant().peer) == xa7.G1(d1cVar.peer)) {
                        qg5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            we5Var.i(d1cVar, f * 15.0f);
        }
    }

    @Override
    public final void show() {
        super.show();
        C1();
    }

    public final void t1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.U4 = i;
        this.V4 = i2;
        this.W4 = i3;
        this.X4 = i4;
        this.Y4 = i5;
        this.Z4 = i6;
        this.a5 = i7;
        this.b5 = i8;
        this.c5 = i9;
        this.d5 = i10;
        this.e5 = i11;
        this.f5 = i12;
        this.g5 = i13;
        this.h5 = i14;
        this.i5 = i15;
        this.j5 = i16;
    }

    public final void u1(float f) {
        qx qxVar;
        int M;
        int i;
        float f2;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) qxVar.getLayoutParams()).topMargin));
        float M2 = f - nm.M(74.0f);
        int i2 = ((this.u0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.u0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        we5 we5Var = this.S3;
        u8 u8Var = this.X2;
        ue5 ue5Var = this.W2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.u0) / (a.getCurrentActionBarHeight() + ((M - this.u0) - nm.M(14.0f))));
            if (nm.S1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (nm.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = mq1.f(min, 0.1f, 1.2f, 1.0f);
            ue5Var.setScaleX(Math.max(0.9f, f3));
            ue5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            ue5Var.setAlpha((1.0f - we5Var.c) * Math.max(0.0f, f4));
            u8Var.setScaleX(Math.max(0.9f, f3));
            u8Var.setScaleY(Math.max(0.9f, f3));
            u8Var.setAlpha((1.0f - we5Var.c) * Math.max(0.0f, f4));
        } else {
            ue5Var.setScaleX(1.0f);
            ue5Var.setScaleY(1.0f);
            ue5Var.setAlpha(1.0f - we5Var.c);
            u8Var.setScaleX(1.0f);
            u8Var.setScaleY(1.0f);
            u8Var.setAlpha(1.0f - we5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(nm.M(4.0f), (f - nm.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(nm.M(4.0f), (f - nm.M(44.0f)) - f5));
        lj ljVar = this.J1;
        if (ljVar != null) {
            ljVar.setTranslationY(Math.max(nm.M(4.0f), (f - nm.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    public final boolean w1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.w1(android.view.View):boolean");
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            zm5 zm5Var = new zm5(8, null, getContext(), true);
            this.e2 = zm5Var;
            zm5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, nqh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = pe2.W(this.R2);
            zm5 zm5Var2 = this.e2;
            if (W) {
                zm5Var2.setText(ki6.M0(2131742910, null));
            } else {
                zm5Var2.setText(ki6.M0(2131742792, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-nm.m);
        this.e2.c(view);
    }

    public final void y1() {
        ne2 ne2Var = this.S2;
        if (ne2Var != null && ne2Var.b != null) {
            ?? tLMethod = new TLMethod();
            ne2 ne2Var2 = this.S2;
            tLMethod.call = ne2Var2.h(ne2Var2.a);
            tLMethod.join_muted = Boolean.valueOf(this.S2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
            is3 is3Var = Utilities.d;
            Objects.requireNonNull(is3Var);
            connectionsManager.sendRequestTyped(tLMethod, new ig2(is3Var, (byte) 0), new he5(this, (byte) 1));
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.z0(boolean):void");
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        ne2 ne2Var = this.S2;
        mjf mjfVar = this.t1;
        mjf mjfVar2 = this.p1;
        mjf mjfVar3 = this.r1;
        mjf mjfVar4 = this.o1;
        mjf mjfVar5 = this.q1;
        mjf mjfVar6 = this.s1;
        mjf mjfVar7 = this.u1;
        boolean z11 = true;
        re5 re5Var = this.n1;
        boolean z12 = false;
        if (ne2Var != null && !ne2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            d1c d1cVar = (d1c) this.S2.d.f(xa7.G1(this.t2));
            if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !C0()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Boolean bool = this.l5;
            if (bool != null) {
                z6 = bool.booleanValue();
            } else {
                a1c a1cVar = this.S2.b;
                if (a1cVar != null && a1cVar.messages_enabled) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if ((!z5 && this.S2.c()) || z4) {
                z8 = true;
                z7 = false;
            } else {
                z7 = true;
                z8 = false;
            }
            if (z4) {
                z10 = true;
                z9 = false;
            } else {
                z9 = !z5;
                z10 = false;
            }
            if (t5) {
                z9 = false;
            } else {
                z12 = z10;
            }
            re5Var.c(mjfVar7, true, z);
            re5Var.c(mjfVar6, true, z);
            re5Var.c(mjfVar5, z8, z);
            re5Var.c(mjfVar4, z12, z);
            re5Var.c(mjfVar3, z7, z);
            re5Var.c(mjfVar2, z9, z);
            re5Var.c(mjfVar, z6, z);
            return;
        }
        if (this.N2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        re5Var.c(mjfVar7, z2, z);
        if (this.N2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        re5Var.c(mjfVar6, z3, z);
        if (this.N2 <= 0.1f) {
            z11 = false;
        }
        re5Var.c(mjfVar3, z11, z);
        re5Var.c(mjfVar5, false, z);
        re5Var.c(mjfVar4, false, z);
        re5Var.c(mjfVar2, false, z);
        re5Var.c(mjfVar, false, z);
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void a0(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
