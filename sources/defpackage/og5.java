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
public final class og5 extends dz0 implements ax7, VoIPService.StateListener, lc4 {
    public static og5 r5;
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
    public ne9 C1;
    public final ic9 C2;
    public final ng5[] C3;
    public final xe5 C4;
    public final xf5 D1;
    public final ic9 D2;
    public float D3;
    public boolean D4;
    public final vo E1;
    public boolean E2;
    public ng5 E3;
    public boolean E4;
    public final h82 F1;
    public final hm0 F2;
    public ng5 F3;
    public RenderNode F4;
    public final a01 G1;
    public final hm0 G2;
    public long G3;
    public float G4;
    public final jg5 H1;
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
    public final gf5 K4;
    public final u8 L1;
    public final Matrix L2;
    public int L3;
    public ui5 L4;
    public final bwa M1;
    public final Paint M2;
    public float M3;
    public ug5 M4;
    public final yf5 N1;
    public float N2;
    public int N3;
    public nh5 N4;
    public final bwa O1;
    public float O2;
    public boolean O3;
    public sg5 O4;
    public final eg5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final mi4 Q1;
    public g8c Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public bxb R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public oe2 S2;
    public final ye5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final ub T3;
    public vf5 T4;
    public final hh5 U1;
    public final String U2;
    public final kf5 U3;
    public int U4;
    public final int V1;
    public final kg5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final we5 W2;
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
    public qu5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final r7 a3;
    public zf5 a4;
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
    public bn5 e2;
    public final a8 e3;
    public final ch9 e4;
    public int e5;
    public bn5 f2;
    public final a8 f3;
    public final ni5 f4;
    public int f5;
    public int g2;
    public final a8 g3;
    public final tg5 g4;
    public int g5;
    public cg5 h2;
    public final a8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final tf6 i3;
    public final vf1 i4;
    public int i5;
    public sf5 j2;
    public final vf6 j3;
    public boolean j4;
    public int j5;
    public final af5 k1;
    public boolean k2;
    public final sf6 k3;
    public final ArrayList k4;
    public final im4 k5;
    public final pe5 l1;
    public long l2;
    public final a8 l3;
    public boolean l4;
    public Boolean l5;
    public final j5 m1;
    public boolean m2;
    public final a8 m3;
    public final ce5 m4;
    public Integer m5;
    public final te5 n1;
    public boolean n2;
    public final a8 n3;
    public final ru3 n4;
    public final fo0 n5;
    public final hnf o1;
    public final RectF o2;
    public final a8 o3;
    public final xq3 o4;
    public final fo0 o5;
    public final hnf p1;
    public boolean p2;
    public final a8 p3;
    public final ce5 p4;
    public final mc4 p5;
    public final hnf q1;
    public boolean q2;
    public final a8 q3;
    public final LongSparseIntArray q4;
    public final fo0 q5;
    public final hnf r1;
    public float r2;
    public final a8 r3;
    public final cf5 r4;
    public final hnf s1;
    public lf5 s2;
    public final a8 s3;
    public final ze5 s4;
    public final hnf t1;
    public ukc t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final hnf u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final rj1 v1;
    public final Paint v2;
    public final j4g v3;
    public final ic9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ce5 w3;
    public byte w4;
    public final a6 x1;
    public final ArrayList x2;
    public ik5 x3;
    public boolean x4;
    public final ff5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final ef5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public og5(final LaunchActivity launchActivity, j5 j5Var, oe2 oe2Var, bxb bxbVar, g8c g8cVar, boolean z, String str) {
        super((ule) null, (Context) launchActivity, true, true);
        final og5 og5Var;
        bxb bxbVar2;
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
        this.v3 = new j4g(new ce5(this, (byte) 7));
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new ng5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new vf1();
        this.k4 = new ArrayList();
        this.m4 = new ce5(this, (byte) 0);
        this.n4 = new ru3(this, (byte) 15);
        this.o4 = new xq3((byte) 11);
        this.p4 = new ce5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new im4(this, (byte) 1);
        i63 i63Var = i63.f;
        this.n5 = new fo0(2, this, i63Var, 350L);
        this.o5 = new fo0(3, this, i63Var, 220L, true);
        this.p5 = new mc4(4, this, i63Var, 350L);
        this.q5 = new fo0(5, this, i63Var, 350L);
        nm.T(getWindow());
        this.T0 = true;
        this.m1 = j5Var;
        this.S2 = oe2Var;
        this.Q2 = g8cVar;
        this.R2 = bxbVar;
        this.U2 = str;
        this.a = j5Var.a;
        this.T2 = z;
        this.K0 = new x73();
        this.R0 = true;
        this.S0 = true;
        this.V1 = mk7.w1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new bf5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new gf5(this);
        setOnDismissListener(new he5(this, (byte) 0));
        this.r0 = (byte) 75;
        jg5 jg5Var = new jg5(this, launchActivity);
        this.H1 = jg5Var;
        cj2 cj2Var = new cj2(true);
        int i = yle.Zg;
        cj2Var.b(yle.t0(i));
        cj2Var.d();
        a01 a01Var = new a01(this, launchActivity, cj2Var, (byte) 1);
        this.G1 = a01Var;
        a01Var.setSubtitle("");
        a01Var.getSubtitleTextView().setVisibility(0);
        a01Var.w();
        a01Var.getAdditionalSubtitleTextView().setPadding(nm.M(24.0f), 0, 0, 0);
        nm.V3(1.0f, a01Var.getAdditionalSubtitleTextView(), this.l4, false);
        a01Var.getAdditionalSubtitleTextView().setTextColor(yle.t0(i));
        int i2 = yle.Ug;
        ane.l(a01Var, 6, i2, null);
        a01Var.setBackButtonImage(2131231249);
        a01Var.setOccupyStatusBar(false);
        a01Var.setAllowOverlayTitle(false);
        int i3 = yle.Qg;
        ane.l(a01Var, 1, i3, null);
        ane.l(a01Var, 3, yle.t8, null);
        ane.c(a01Var, i3);
        ane.l(a01Var, 6, i2, null);
        a01Var.setActionBarMenuOnItemClick(new tf5(this, launchActivity));
        g8c groupCallPeer = g8cVar != null ? g8cVar : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            ?? tLObject = new TLObject();
            this.t2 = tLObject;
            tLObject.user_id = j5Var.e().e();
        } else if (groupCallPeer instanceof i8c) {
            ?? tLObject2 = new TLObject();
            this.t2 = tLObject2;
            tLObject2.channel_id = groupCallPeer.channel_id;
        } else if (groupCallPeer instanceof q8c) {
            ?? tLObject3 = new TLObject();
            this.t2 = tLObject3;
            tLObject3.user_id = groupCallPeer.user_id;
        } else if (groupCallPeer instanceof m8c) {
            ?? tLObject4 = new TLObject();
            this.t2 = tLObject4;
            tLObject4.chat_id = groupCallPeer.chat_id;
        }
        VoIPService.audioLevelsCallback = new de5(this, (byte) 2);
        j5Var.c().b(this, ex7.x2);
        j5Var.c().b(this, ex7.O0);
        j5Var.c().b(this, ex7.V);
        j5Var.c().b(this, ex7.w1);
        j5Var.c().b(this, ex7.C2);
        j5Var.c().b(this, ex7.G0);
        j5Var.c().b(this, ex7.l0);
        j5Var.c().b(this, 2);
        j5Var.c().b(this, ex7.A2);
        j5Var.c().b(this, ex7.z2);
        j5Var.c().b(this, ex7.Y3);
        ex7.e().b(this, ex7.W4);
        ex7.e().b(this, ex7.E2);
        this.X1 = launchActivity.getResources().getDrawable(2131232760).mutate();
        ic9 ic9Var = new ic9(2131624360, nm.M(46.0f), nm.M(46.0f), true, null);
        this.C2 = ic9Var;
        this.D2 = new ic9(2131624061, nm.M(46.0f), nm.M(46.0f), true, null);
        xf5 xf5Var = new xf5(this, launchActivity);
        this.D1 = xf5Var;
        this.b = xf5Var;
        xf5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.v0;
        viewGroup.setPadding(i4, 0, i4, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (g8cVar != null) {
            bwa bwaVar = new bwa(launchActivity);
            this.M1 = bwaVar;
            bwaVar.setGravity(17);
            bwaVar.setTextColor(-1);
            bwaVar.setTypeface(nm.o());
            bwaVar.setTextSize(18);
            bwaVar.k(fj6.L0(2131742845));
            this.b.addView(bwaVar, euh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            yf5 yf5Var = new yf5(this, launchActivity);
            this.N1 = yf5Var;
            yf5Var.setGravity(17);
            yf5Var.setTextColor(-1);
            yf5Var.setTypeface(nm.o());
            yf5Var.setTextSize(60);
            this.b.addView(yf5Var, euh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            bwa bwaVar2 = new bwa(launchActivity);
            this.O1 = bwaVar2;
            bwaVar2.setGravity(17);
            bwaVar2.setTextColor(-1);
            bwaVar2.setTypeface(nm.o());
            bwaVar2.setTextSize(18);
            this.b.addView(bwaVar2, euh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        qx qxVar = new qx(this, launchActivity);
        this.I1 = qxVar;
        qxVar.setClipToPadding(false);
        qxVar.setClipChildren(false);
        eg5 eg5Var = new eg5(this);
        this.P1 = eg5Var;
        eg5Var.o = i63Var;
        eg5Var.d = (short) 350;
        eg5Var.c = (short) 350;
        eg5Var.e = (short) 350;
        eg5Var.C = false;
        qxVar.setItemAnimator(eg5Var);
        qxVar.setOnScrollListener(new se5(this, (byte) 2));
        qxVar.setVerticalScrollBarEnabled(false);
        getContext();
        mi4 mi4Var = new mi4(t5 ? 6 : 2, qxVar);
        this.Q1 = mi4Var;
        qxVar.setLayoutManager(mi4Var);
        pe5 pe5Var = new pe5(this, (byte) 0);
        this.l1 = pe5Var;
        mi4Var.O = pe5Var;
        qxVar.i(new ws(this, (byte) 8));
        mi4Var.W = false;
        this.b.addView(qxVar, euh.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        qxVar.setAdapter(jg5Var);
        qxVar.setTopBottomSelectorRadius(13);
        ane.I(yle.Ng, qxVar);
        qxVar.setOnItemClickListener(new fw2(this, launchActivity, oe2Var, (byte) 13));
        qxVar.setOnItemLongClickListener(new de5(this, (byte) 3));
        ch9 ch9Var = new ch9(launchActivity);
        this.e4 = ch9Var;
        this.b.addView(ch9Var, euh.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ni5 ni5Var = new ni5(oe2Var, this.a, this);
        this.f4 = ni5Var;
        ch9Var.setAdapter(ni5Var);
        pd5 pd5Var = new pd5(6, false);
        ch9Var.setLayoutManager(pd5Var);
        pd5Var.O = new pe5(this, (byte) 1);
        ch9Var.setOnItemClickListener(new qg9(this) {
            public final og5 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i5, View view) {
                byte b = r2;
                og5 og5Var2 = this.b;
                switch (b) {
                    case 0:
                        sg5 sg5Var = (sg5) view;
                        if (sg5Var.getVideoParticipant() == null) {
                            og5Var2.R0(new pe2(sg5Var.getParticipant(), false));
                            return;
                        } else {
                            og5Var2.R0(sg5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ug5 ug5Var = (ug5) view;
                        if (ug5Var.getParticipant() != null) {
                            og5Var2.R0(ug5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        re3 re3Var = new re3();
        re3Var.C = false;
        re3Var.o = i63Var;
        re3Var.d = (short) 350;
        re3Var.c = (short) 350;
        re3Var.e = (short) 350;
        ch9Var.setItemAnimator(new re5(this));
        ch9Var.setOnScrollListener(new se5(this, (byte) 0));
        ni5Var.H(ch9Var, false, false);
        ch9Var.setVisibility(8);
        te5 te5Var = new te5(this, launchActivity);
        this.n1 = te5Var;
        int t0 = yle.t0(yle.sh);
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
        int i5 = yle.rh;
        hm0Var.d.setColor(so2.p(yle.t0(i5), 38));
        hm0Var2.d.setColor(so2.p(yle.t0(i5), 76));
        hnf hnfVar = new hnf(launchActivity, 50.0f);
        this.r1 = hnfVar;
        hnfVar.setCheckable(true);
        hnfVar.setTextSize(12);
        te5Var.a(hnfVar);
        hnfVar.setOnClickListener(new ae5(this, (byte) 8));
        hnf hnfVar2 = new hnf(launchActivity, 50.0f);
        this.q1 = hnfVar2;
        hnfVar2.setCheckable(true);
        hnfVar2.setTextSize(12);
        hnfVar2.d(false, false);
        hnfVar2.setCrossOffset(-nm.O(3.5f));
        hnfVar2.c(2131230930, -1, 0, 1.0f, true, fj6.L0(2131742899), false, false);
        hnf hnfVar3 = new hnf(launchActivity, 50.0f);
        this.o1 = hnfVar3;
        hnfVar3.setCheckable(true);
        hnfVar3.setTextSize(12);
        hnfVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        hnfVar3.addView((View) imageView, euh.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        ic9 ic9Var2 = new ic9(2131623962, nm.M(24.0f), nm.M(24.0f), true, null);
        this.v4 = ic9Var2;
        imageView.setAnimation(ic9Var2);
        hnfVar3.setOnClickListener(new ae5(this, (byte) 11));
        te5Var.a(hnfVar3);
        hnf hnfVar4 = new hnf(launchActivity, 50.0f);
        this.p1 = hnfVar4;
        hnfVar4.setCheckable(true);
        hnfVar4.setTextSize(12);
        hnfVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        this.T1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = 2131231177;
        imageView2.setImageResource(2131231177);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        hnfVar4.addView(imageView2, euh.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        hnfVar4.setOnClickListener(new ae5(this, (byte) 12));
        te5Var.a(hnfVar4);
        te5Var.a(hnfVar2);
        hnf hnfVar5 = new hnf(launchActivity, 50.0f);
        this.s1 = hnfVar5;
        hnfVar5.setTextSize(12);
        hnfVar5.c(2131230922, -1, yle.t0(yle.mh), 0.3f, false, fj6.L0(2131742774), false, false);
        hnfVar5.setOnClickListener(new View.OnClickListener(this) {
            public final og5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity2 = launchActivity;
                og5 og5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity3 = og5Var2.a2;
                        if (launchActivity3 != null && launchActivity3.checkSelfPermission("android.permission.CAMERA") != 0) {
                            og5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                og5Var2.b2[0].d(1, false);
                                if (og5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    lf5 lf5Var = new lf5(og5Var2, launchActivity2, z2);
                                    og5Var2.s2 = lf5Var;
                                    lf5Var.setBottomPadding(og5Var2.b.getPaddingBottom());
                                    og5Var2.c.addView(og5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            og5Var2.H1(true, false);
                            og5Var2.G1(false);
                            og5Var2.S2.B();
                            og5Var2.z0(true);
                            og5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ye5 ye5Var = og5Var2.S3;
                        ru3 ru3Var = ye5Var.l0;
                        if (ye5Var.k0) {
                            nm.r(ru3Var);
                        }
                        nm.i3(ru3Var, 3000L);
                        ye5Var.k0 = true;
                        oe2 oe2Var2 = og5Var2.S2;
                        if (oe2Var2 != null && !oe2Var2.k()) {
                            og5Var2.A1();
                            og5.h1(launchActivity2, new ce5(og5Var2, (byte) 4), false, false);
                            return;
                        }
                        og5Var2.dismiss();
                        return;
                }
            }
        });
        hnf hnfVar6 = new hnf(launchActivity, 50.0f);
        this.t1 = hnfVar6;
        hnfVar6.setCheckable(true);
        hnfVar6.b(true, false);
        hnfVar6.setTextSize(12);
        hnfVar6.c(2131231193, -1, 0, 1.0f, true, fj6.L0(2131742704), false, false);
        rj1 rj1Var = new rj1((byte) 2, launchActivity, this);
        this.v1 = rj1Var;
        rj1Var.setAnimation(ic9Var);
        rj1Var.setScaleType(ImageView.ScaleType.CENTER);
        hnf hnfVar7 = new hnf(launchActivity, 50.0f);
        this.u1 = hnfVar7;
        hnfVar7.setDrawBackground(false);
        hnfVar7.setTextSize(12);
        hnfVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        hnfVar7.addView(rj1Var, euh.e(50, 50, 49));
        te5Var.a(hnfVar7);
        hnfVar7.setOnClickListener(new ve5(this));
        te5Var.a(hnfVar6);
        te5Var.a(hnfVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(nm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(yle.t0(yle.xh));
        a01Var.setAlpha(0.0f);
        a01Var.getBackButton().setScaleX(0.9f);
        a01Var.getBackButton().setScaleY(0.9f);
        a01Var.getBackButton().setTranslationX(-nm.M(14.0f));
        a01Var.getTitleTextView().setTranslationY(nm.M(23.0f));
        a01Var.getSubtitleTextView().setTranslationY(nm.M(20.0f));
        a01Var.getAdditionalSubtitleTextView().setTranslationY(nm.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, yle.t0(i3));
        this.a3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231253);
        r7Var.setContentDescription(fj6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new de5(this, (byte) 5));
        int i6 = yle.Rg;
        ane.Q(r7Var, yle.c0(yle.t0(i6), 6), null, ane.M(i6));
        r7Var.setOnClickListener(new ae5(this, (byte) 0));
        r7Var.P(yle.t0(i3), false);
        r7Var.P(yle.t0(i3), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, yle.t0(i3));
        this.b3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232444);
        r7Var2.setContentDescription(fj6.L0(2131754803));
        ane.Q(r7Var2, yle.c0(yle.t0(i6), 6), null, ane.M(i6));
        r7Var2.setOnClickListener(new ae5(this, (byte) 1));
        r7 r7Var3 = new r7(launchActivity, (r6) null, yle.t0(i3));
        this.c3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232367);
        r7Var3.setContentDescription(fj6.L0(2131754803));
        ane.Q(r7Var3, yle.c0(yle.t0(i6), 6), null, ane.M(i6));
        r7Var3.setOnClickListener(new ae5(this, (byte) 2));
        we5 we5Var = new we5(this, launchActivity, launchActivity, (byte) 0);
        this.W2 = we5Var;
        h82 h82Var = new h82(launchActivity, (byte) 9);
        this.F1 = h82Var;
        h82Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        u8 u8Var = new u8(this, getContext());
        this.X2 = u8Var;
        ane.X(u8Var, i3, this.K0);
        u8Var.setTextSize(1, 11.0f);
        u8Var.setText(fj6.L0(2131742884));
        u8Var.setMaxLines(1);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        g8c g8cVar2 = groupCallPeer;
        u8Var.setPadding(nm.M(8.0f), nm.M(0.0f), nm.M(8.0f), nm.M(0.0f));
        if (!e1()) {
            u8Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.addView(we5Var, euh.l(1.0f, 0, -2));
        linearLayout.addView(u8Var, euh.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(h82Var, euh.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, euh.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(a01Var, euh.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, euh.o(48, 48));
        linearLayout2.addView(r7Var2, euh.o(48, 48));
        linearLayout2.addView(r7Var, euh.o(48, 48));
        this.b.addView(linearLayout2, euh.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        ane.h(yle.P5, null, view);
        this.b.addView(view, euh.c(1.0f, -1));
        for (int i7 = 0; i7 < 2; i7++) {
            this.b2[i7] = new pt1(this, launchActivity, (byte) 2);
            this.b2[i7].setAdditionalTranslationY(nm.M(10.0f));
            this.b2[i7].setTranslationZ(nm.M(5.0f));
            this.b.addView(this.b2[i7], euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        k5 k5Var = new k5(launchActivity, true);
        this.c2 = k5Var;
        k5Var.setTag(2131296439, 240);
        this.a3.h(k5Var, nm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i8 = yle.Ng;
        ane.Q(k5Var, yle.W(yle.t0(i8), 6, 6), null, ane.M(i8));
        r7 r7Var4 = this.a3;
        a8 d = r7Var4.d(1, 0, null, fj6.L0(2131742811), true, true, r7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        r7 r7Var5 = this.a3;
        a8 d2 = r7Var5.d(2, 0, null, fj6.L0(2131742764), true, true, r7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i9 = yle.fh;
        d.setCheckColor(i9);
        d.d(yle.t0(i9), yle.t0(i9));
        d2.setCheckColor(i9);
        d2.d(yle.t0(i9), yle.t0(i9));
        Paint paint3 = new Paint(1);
        paint3.setColor(yle.t0(yle.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(nm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = this.a3.f(null, fj6.L0(2131742809), 10, true, 2131232445);
        this.f3 = f;
        f.setItemHeight(56);
        a8 f2 = this.a3.f(null, fj6.L0(2131742692), 11, true, 2131232276);
        this.g3 = f2;
        f2.setItemHeight(56);
        tf6 tf6Var = new tf6(sf6.a());
        this.i3 = tf6Var;
        a8 f3 = this.a3.f(tf6Var, fj6.L0(2131744732), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232375);
        f3.setSubtext(fj6.L0(sf6.a() ? 2131744730 : 2131744731));
        f3.getRightIcon().setBackground(yle.c0(yle.t0(i8), 1));
        int i10 = (fj6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = fj6.a0;
        rightIcon.setLayoutParams(euh.d(40, 40.0f, i10, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(so2.f(0.3f, yle.t0(yle.Pg), -16777216));
        boolean z3 = fj6.a0;
        FrameLayout.LayoutParams d3 = euh.d(-1, 28.0f, i10, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i11 = 0; i11 < 2; i11++) {
            View view3 = viewArr[i11];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = fj6.a0 ? nm.M(60.0f) : 0;
                layoutParams.rightMargin = fj6.a0 ? 0 : nm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(fj6.L0(2131744703));
        this.h3.getRightIcon().setOnClickListener(new ae5(this, (byte) 3));
        TextView b = this.a3.b(so2.f(0.3f, yle.t0(yle.Pg), -16777216));
        this.u3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = this.a3.f(this.V2, fj6.L0(qe2.W(this.R2) ? 2131742895 : 2131742794), 6, true, 2131232131);
        this.e3 = f4;
        a8 f5 = this.a3.f(this.V2, fj6.L0(2131742795), 7, false, 2131232291);
        this.l3 = f5;
        a8 e = this.a3.e(3, 2131232218, fj6.L0(2131742747));
        this.d3 = e;
        kg5 kg5Var = new kg5();
        this.V2 = kg5Var;
        a8 e2 = this.a3.e(9, 2131232367, fj6.L0(2131742846));
        this.n3 = e2;
        a8 f6 = this.a3.f(kg5Var, fj6.L0(2131742758), 5, true, 0);
        this.m3 = f6;
        kg5Var.g = f6.getImageView();
        a8 e3 = this.a3.e(12, 2131231908, fj6.L0(2131742894));
        this.r3 = e3;
        a8 e4 = this.a3.e(13, 2131230781, fj6.L0(2131742896));
        this.s3 = e4;
        a8 e5 = this.a3.e(4, 2131232102, fj6.L0(c1() ? 2131742789 : qe2.W(this.R2) ? 2131742891 : 2131742790));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(yle.t0(yle.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i12 = yle.Qg;
        e3.d(yle.t0(i12), yle.t0(i12));
        e4.d(yle.t0(i12), yle.t0(i12));
        this.f3.d(yle.t0(i12), yle.t0(i12));
        this.g3.d(yle.t0(i12), yle.t0(i12));
        v1(this.h3, yle.t0(i12));
        int i13 = yle.eh;
        e5.d(yle.t0(i13), yle.t0(i13));
        e.d(yle.t0(i12), yle.t0(i12));
        f4.d(yle.t0(i12), yle.t0(i12));
        f5.d(yle.t0(i12), yle.t0(i12));
        f6.d(yle.t0(i12), yle.t0(i12));
        e2.d(yle.t0(i12), yle.t0(i12));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new cg5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new ae5(this, (byte) 4));
        ov ovVar = new ov((byte) 24, launchActivity, this);
        this.d4 = ovVar;
        xe5 xe5Var = new xe5(this);
        this.C4 = xe5Var;
        ovVar.setClipToPadding(false);
        xe5Var.C = false;
        xe5Var.o = i63.f;
        xe5Var.d = (short) 350;
        xe5Var.c = (short) 350;
        xe5Var.e = (short) 350;
        ovVar.setItemAnimator(xe5Var);
        ovVar.setOnScrollListener(new se5(this, (byte) 1));
        ovVar.setClipChildren(false);
        xb6 xb6Var = new xb6();
        xb6Var.i1(0);
        ovVar.setLayoutManager(xb6Var);
        tg5 tg5Var = new tg5(oe2Var, this.a, this);
        this.g4 = tg5Var;
        ovVar.setAdapter(tg5Var);
        tg5Var.F(ovVar, false);
        ovVar.setOnItemClickListener(new qg9(this) {
            public final og5 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i52, View view4) {
                byte b2 = r2;
                og5 og5Var2 = this.b;
                switch (b2) {
                    case 0:
                        sg5 sg5Var = (sg5) view4;
                        if (sg5Var.getVideoParticipant() == null) {
                            og5Var2.R0(new pe2(sg5Var.getParticipant(), false));
                            return;
                        } else {
                            og5Var2.R0(sg5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ug5 ug5Var = (ug5) view4;
                        if (ug5Var.getParticipant() != null) {
                            og5Var2.R0(ug5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        ovVar.setOnItemLongClickListener(new de5(this, (byte) 0));
        ovVar.setVisibility(8);
        ovVar.i(new uj3((byte) 6));
        ye5 ye5Var = new ye5(this, launchActivity, this.I1, ovVar, this.Q3, this.S2, this);
        this.S3 = ye5Var;
        ye5Var.setClipChildren(false);
        tg5Var.E(this.Q3, ye5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, ye5Var);
        }
        ze5 ze5Var = new ze5(this, launchActivity);
        this.s4 = ze5Var;
        af5 af5Var = new af5(this, launchActivity, this.G1, this.I1, ze5Var);
        this.k1 = af5Var;
        af5Var.setImagesLayerNum(Integer.MAX_VALUE);
        af5Var.setInvalidateWithParent(true);
        ze5Var.setProfileGalleryView(af5Var);
        cf5 cf5Var = new cf5(this, launchActivity);
        this.r4 = cf5Var;
        cf5Var.setVisibility(8);
        af5Var.setVisibility(0);
        af5Var.b(new uw(this, (byte) 1));
        ub ubVar = new ub((byte) 15, launchActivity, this);
        this.T3 = ubVar;
        this.b.addView(ye5Var);
        ye5Var.addView(ovVar, euh.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, euh.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, euh.e(-1, 0, 83));
        hh5 hh5Var = new hh5(launchActivity);
        this.U1 = hh5Var;
        hh5Var.setDelegate(new df5(this));
        hh5Var.setClickCellDelegate(new zd3(this, (byte) 15));
        oe2 oe2Var2 = this.S2;
        if (oe2Var2 != null) {
            hh5Var.J0(this.m1.a, oe2Var2.h(false));
        }
        this.b.addView(hh5Var, euh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        vf6 vf6Var = new vf6(launchActivity);
        this.j3 = vf6Var;
        vf6Var.setOnContentHeightChanged(new ce5(this, (byte) 1));
        this.b.addView(vf6Var, euh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new sf6(new qe5(this));
        vo voVar = new vo(launchActivity, false, true, true);
        this.E1 = voVar;
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(-1);
        voVar.b(0.4f, 320L, i63.h);
        voVar.setTypeface(nm.o());
        this.b.addView(this.n1);
        ef5 ef5Var = new ef5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = ef5Var;
        ef5Var.N = true;
        ef5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        ef5Var.getEditText().setLinkTextColor(-11683585);
        ef5Var.setHint(fj6.L0(2131743343));
        ef5Var.getEditText().addTextChangedListener(new i25(this, (byte) 1));
        ef5Var.v();
        ff5 ff5Var = new ff5(this, launchActivity);
        this.y1 = ff5Var;
        this.b.addView(ff5Var, euh.c(-1.0f, -1));
        a6 a6Var = new a6(launchActivity, (byte) 19);
        this.x1 = a6Var;
        a6Var.addView(ef5Var, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        a6Var.addView(voVar, euh.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        voVar.setTranslationY(-nm.M(20.0f));
        this.b.addView(a6Var, euh.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        this.B1 = imageView3;
        int i14 = yle.c6;
        ane.R(imageView3, yle.d0(P(i14), 1, -1), null, ane.M(i14), this.K0);
        int i15 = yle.Z6;
        ule uleVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView3, i15, uleVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230875);
        imageView3.setOnClickListener(new ae5(this, (byte) 5));
        ImageView imageView4 = new ImageView(launchActivity);
        this.A1 = imageView4;
        ane.R(imageView4, yle.d0(P(i14), 1, -1), null, ane.M(i14), this.K0);
        ane.s(imageView4, yle.p6, this.K0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231469);
        imageView4.setOnClickListener(new ae5(this, (byte) 6));
        a6Var.addView(imageView3, euh.e(48, 48, 85));
        a6Var.addView(imageView4, euh.e(48, 48, 85));
        this.b.addView(ubVar);
        cf5Var.addView(af5Var, euh.c(-1.0f, -1));
        cf5Var.addView(ze5Var, euh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(cf5Var, euh.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (g8cVar != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (qe2.T(this.R2) && (bxbVar2 = this.R2) != null && !bxbVar2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, euh.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            c08 c08Var = new c08(launchActivity);
            c08Var.setTextColor(-1);
            c08Var.setSelectorColor(-9598483);
            c08Var.setTextOffset(nm.M(10.0f));
            c08Var.setItemCount(5);
            c08 c08Var2 = new c08(launchActivity);
            c08Var2.setItemCount(5);
            c08Var2.setTextColor(-1);
            c08Var2.setSelectorColor(-9598483);
            c08Var2.setTextOffset(-nm.M(10.0f));
            c08 c08Var3 = new c08(launchActivity);
            c08Var3.setItemCount(5);
            c08Var3.setTextColor(-1);
            c08Var3.setSelectorColor(-9598483);
            c08Var3.setTextOffset(-nm.M(34.0f));
            u8 u8Var2 = new u8(launchActivity);
            this.L1 = u8Var2;
            u8Var2.setLines(1);
            u8Var2.setSingleLine(true);
            u8Var2.setEllipsize(TextUtils.TruncateAt.END);
            u8Var2.setGravity(17);
            u8Var2.setTextColor(-1);
            u8Var2.setTypeface(nm.o());
            u8Var2.setTextSize(1, 14.0f);
            this.b.addView(u8Var2, euh.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            u8Var2.setOnClickListener(new fe5(this, c08Var, c08Var2, c08Var3, bxbVar, j5Var, g8cVar2, (byte) 0));
            lj ljVar = new lj(launchActivity, c08Var, c08Var2, c08Var3, (byte) 7);
            this.J1 = ljVar;
            ljVar.setWeightSum(1.0f);
            ljVar.setOrientation(0);
            this.b.addView(ljVar, euh.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i16 = calendar.get(1);
            int i17 = calendar.get(6);
            ljVar.addView(c08Var, euh.l(0.5f, 0, 270));
            c08Var.setMinValue(0);
            c08Var.setMaxValue(365);
            c08Var.setWrapSelectorWheel(false);
            c08Var.setFormatter(new po0(currentTimeMillis, calendar, i16, (byte) 1));
            yu yuVar = new yu(this, c08Var, c08Var2, c08Var3, (byte) 12);
            c08Var.setOnValueChangedListener(yuVar);
            c08Var2.setMinValue(0);
            c08Var2.setMaxValue(23);
            ljVar.addView(c08Var2, euh.l(0.2f, 0, 270));
            c08Var2.setFormatter(new wa5((byte) 4));
            c08Var2.setOnValueChangedListener(yuVar);
            c08Var3.setMinValue(0);
            c08Var3.setMaxValue(59);
            c08Var3.setValue(0);
            c08Var3.setFormatter(new wa5((byte) 5));
            ljVar.addView(c08Var3, euh.l(0.3f, 0, 270));
            c08Var3.setOnValueChangedListener(yuVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i18 = calendar.get(6);
            int i19 = calendar.get(12);
            int i20 = calendar.get(11);
            c08Var.setValue(i17 != i18 ? 1 : 0);
            c08Var3.setValue(i19);
            c08Var2.setValue(i20);
            og5Var = this;
            qk.g(u8Var2, textView, 0L, 604800L, 2, c08Var, c08Var2, c08Var3);
        } else {
            og5Var = this;
        }
        kf5 kf5Var = new kf5(og5Var, (ViewGroup) og5Var.getWindow().getDecorView(), og5Var.b, (byte) 0);
        og5Var.U3 = kf5Var;
        kf5Var.E = new bf5(og5Var);
        af5Var.setPinchToZoomHelper(kf5Var);
        og5Var.q1.setOnClickListener(new View.OnClickListener(og5Var) {
            public final og5 b;

            {
                this.b = og5Var;
            }

            @Override
            public final void onClick(View view6) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity2 = launchActivity;
                og5 og5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity3 = og5Var2.a2;
                        if (launchActivity3 != null && launchActivity3.checkSelfPermission("android.permission.CAMERA") != 0) {
                            og5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                og5Var2.b2[0].d(1, false);
                                if (og5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    lf5 lf5Var = new lf5(og5Var2, launchActivity2, z22);
                                    og5Var2.s2 = lf5Var;
                                    lf5Var.setBottomPadding(og5Var2.b.getPaddingBottom());
                                    og5Var2.c.addView(og5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            og5Var2.H1(true, false);
                            og5Var2.G1(false);
                            og5Var2.S2.B();
                            og5Var2.z0(true);
                            og5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ye5 ye5Var2 = og5Var2.S3;
                        ru3 ru3Var = ye5Var2.l0;
                        if (ye5Var2.k0) {
                            nm.r(ru3Var);
                        }
                        nm.i3(ru3Var, 3000L);
                        ye5Var2.k0 = true;
                        oe2 oe2Var22 = og5Var2.S2;
                        if (oe2Var22 != null && !oe2Var22.k()) {
                            og5Var2.A1();
                            og5.h1(launchActivity2, new ce5(og5Var2, (byte) 4), false, false);
                            return;
                        }
                        og5Var2.dismiss();
                        return;
                }
            }
        });
        og5Var.F1(false);
        og5Var.A1();
        og5Var.G1(false);
        og5Var.H1(false, false);
        og5Var.q1(0.0f);
        og5Var.I1();
        og5Var.b.addView(new FrameLayout(launchActivity), euh.e(-1, 200, 87));
        og5Var.t1.setOnClickListener(new ae5(og5Var, (byte) 7));
        og5Var.F0();
        u0i.a(og5Var.q1);
        u0i.a(og5Var.r1);
        u0i.a(og5Var.o1);
        u0i.a(og5Var.p1);
        u0i.a(og5Var.u1);
        u0i.a(og5Var.s1);
        u0i.a(og5Var.t1);
        ViewGroup viewGroup2 = og5Var.b;
        de5 de5Var = new de5(og5Var, (byte) 1);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(viewGroup2, de5Var);
    }

    public static void O0(LaunchActivity launchActivity, j5 j5Var, bxb bxbVar, g8c g8cVar, boolean z, String str) {
        LaunchActivity launchActivity2;
        og5 og5Var;
        r3c r3cVar;
        oe2 oe2Var;
        if (r5 == null && d1a.T0 == null) {
            if (g8cVar == null) {
                if (VoIPService.getSharedInstance() != null && (oe2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    r3c r3cVar2 = oe2Var.b;
                    if (r3cVar2 != null && r3cVar2.rtmp_stream && !oe2Var.k()) {
                        if (d1a.T0 == null && launchActivity != null) {
                            d1a d1aVar = new d1a(launchActivity, j5Var, oe2Var, mk7.w1(j5Var.a).O0(Long.valueOf(oe2Var.c)));
                            d1a.T0 = d1aVar;
                            d1aVar.show();
                            return;
                        }
                        return;
                    }
                    bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(oe2Var.c));
                    oe2Var.b(true);
                    og5Var = new og5(launchActivity, j5Var, oe2Var, O0, null, z, str);
                    r5 = og5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                oe2 i1 = mk7.w1(j5Var.a).i1(bxbVar.id, false, null);
                if (i1 == null || (r3cVar = i1.b) == null || !r3cVar.rtmp_stream || i1.k()) {
                    launchActivity2 = launchActivity;
                    og5 og5Var2 = new og5(launchActivity2, j5Var, i1, bxbVar, g8cVar, z, str);
                    r5 = og5Var2;
                    og5Var = og5Var2;
                } else {
                    return;
                }
            }
            og5Var.a2 = launchActivity2;
            nm.h3(new xq3((byte) 10));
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
                return fj6.M0(2131742913, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return fj6.M0(2131742911, null);
            } else {
                return fj6.M0(2131742910, null);
            }
        }
        return fj6.M0(2131742909, null);
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return fj6.a0(null, null, 2131742907, str);
            }
            return fj6.M0(2131742908, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return fj6.M0(2131742906, null);
            }
            return fj6.M0(2131742905, null);
        } else {
            return fj6.M0(2131742904, null);
        }
    }

    public static String X0() {
        String[] strArr = g14.h[(int) Math.floor(Math.random() * 8.0d)];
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
        r3c r3cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bxb chat = sharedInstance.getChat();
            oe2 oe2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && qe2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                ze zeVar = alertDialog$Builder.a;
                if (isConference) {
                    zeVar.V = fj6.M0(2131742878, null);
                    zeVar.X = fj6.M0(2131742879, null);
                } else if (qe2.W(chat)) {
                    zeVar.V = fj6.M0(2131742881, null);
                    zeVar.X = fj6.M0(2131742882, null);
                } else {
                    zeVar.V = fj6.M0(2131742771, null);
                    zeVar.X = fj6.M0(2131742772, null);
                }
                sharedInstance.getAccount();
                oi2[] oi2VarArr = new oi2[1];
                LinearLayout j = y69.j(context, 1);
                if (!sharedInstance.isConference() || (oe2Var != null && (r3cVar = oe2Var.b) != null && r3cVar.creator)) {
                    oi2 oi2Var = new oi2(context, 1);
                    oi2VarArr[0] = oi2Var;
                    oi2Var.setBackground(yle.L0(false));
                    if (z) {
                        oi2VarArr[0].setTextColor(yle.v0(null, yle.d5, false));
                    } else {
                        oi2VarArr[0].setTextColor(yle.v0(null, yle.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) oi2VarArr[0].getCheckBoxView();
                        int i = yle.ah;
                        int i2 = yle.Yg;
                        int i3 = yle.Wg;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    oi2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        oi2VarArr[0].e(fj6.M0(2131742880, null), "", false, false, false);
                    } else if (qe2.W(chat)) {
                        oi2VarArr[0].e(fj6.M0(2131742883, null), "", false, false, false);
                    } else {
                        oi2VarArr[0].e(fj6.M0(2131742773, null), "", false, false, false);
                    }
                    oi2 oi2Var2 = oi2VarArr[0];
                    if (fj6.a0) {
                        M = nm.M(16.0f);
                    } else {
                        M = nm.M(8.0f);
                    }
                    if (fj6.a0) {
                        M2 = nm.M(8.0f);
                    } else {
                        M2 = nm.M(16.0f);
                    }
                    oi2Var2.setPadding(M, 0, M2, 0);
                    j.addView(oi2VarArr[0], euh.o(-1, -2));
                    oi2VarArr[0].setOnClickListener(new si(oi2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                zeVar.M = yle.Yg;
                alertDialog$Builder.j(fj6.M0(2131742774, null), new fp1(oe2Var, oi2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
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
                    zeVar.k(yle.v0(null, yle.dh, false));
                }
                zeVar.show();
                if (!z) {
                    TextView textView = (TextView) zeVar.d(-1);
                    if (textView != null) {
                        ane.X(textView, yle.eh, null);
                    }
                    zeVar.p(yle.v0(null, yle.Qg, false));
                    return;
                }
                return;
            }
            m1(oe2Var, false, selfId, runnable);
        }
    }

    public static void m1(oe2 oe2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (oe2Var != null) {
            ArrayList arrayList = oe2Var.f;
            ArrayList arrayList2 = oe2Var.e;
            u3c u3cVar = (u3c) oe2Var.d.f(j);
            if (u3cVar != null) {
                oe2Var.d.e(j);
                arrayList2.remove(u3cVar);
                oe2Var.g.remove(u3cVar);
                int i = 0;
                while (i < arrayList.size()) {
                    if (dc7.G1(((pe2) arrayList.get(i)).a.peer) == dc7.G1(u3cVar.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                r3c r3cVar = oe2Var.b;
                r3cVar.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                u3c u3cVar2 = (u3c) arrayList2.get(i2);
                u3cVar2.lastActiveDate = u3cVar2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        ex7.e().k(ex7.w2, new Object[0]);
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

    public final void A0(ug5 ug5Var, boolean z) {
        if (!this.L) {
            if (z) {
                if (ug5Var.getRenderer() == null) {
                    ug5Var.setRenderer(nh5.c(this.Q3, this.S3, ug5Var, null, null, ug5Var.getParticipant(), this.S2, this));
                }
            } else if (ug5Var.getRenderer() != null) {
                ug5Var.getRenderer().setPrimaryView(null);
                ug5Var.setRenderer(null);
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
        oe2 oe2Var;
        r3c r3cVar;
        r3c r3cVar2;
        int i5;
        int i6;
        bxb bxbVar;
        bxb bxbVar2;
        oe2 oe2Var2 = this.S2;
        r7 r7Var = this.a3;
        r7 r7Var2 = this.c3;
        if (oe2Var2 == null || oe2Var2.k()) {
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
        bxb O02 = mk7.w1(j5Var.a).O0(Long.valueOf(V0()));
        if (O02 != null) {
            this.R2 = O02;
        }
        boolean y = qe2.y(3, this.R2);
        a8 a8Var = this.d3;
        if (!y && (((qe2.T(this.R2) && ((bxbVar2 = this.R2) == null || !bxbVar2.megagroup)) || (!qe2.t0(this.R2) && !qe2.y(3, this.R2))) && (!qe2.T(this.R2) || (bxbVar = this.R2) == null || bxbVar.megagroup || !qe2.t0(bxbVar)))) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
        oe2 oe2Var3 = this.S2;
        a8 a8Var2 = this.s3;
        a8 a8Var3 = this.r3;
        if (oe2Var3 != null && (r3cVar2 = oe2Var3.b) != null && r3cVar2.can_change_messages_enabled) {
            if (r3cVar2.messages_enabled) {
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
        u3c u3cVar = (u3c) this.S2.d.f(dc7.G1(this.t2));
        oe2 oe2Var4 = this.S2;
        a8 a8Var4 = this.g3;
        if (oe2Var4 != null && !oe2Var4.k() && (u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted)) {
            a8Var4.setVisibility(0);
        } else {
            a8Var4.setVisibility(8);
        }
        if (apa.E0) {
            i = 2131232276;
        } else {
            i = 2131232275;
        }
        a8Var4.setIcon(i);
        if (apa.E0) {
            i2 = 2131742690;
        } else {
            i2 = 2131742691;
        }
        a8Var4.setSubtext(fj6.M0(i2, null));
        oe2 oe2Var5 = this.S2;
        if (oe2Var5 != null && !oe2Var5.k() && DictationAsr.a0()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.h3;
        a8Var5.setVisibility(i3);
        boolean a = sf6.a();
        this.i3.a(a, false);
        if (a) {
            i4 = 2131744730;
        } else {
            i4 = 2131744731;
        }
        a8Var5.setSubtext(fj6.M0(i4, null));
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
            kg5 kg5Var = this.V2;
            kg5Var.f = z4;
            kg5Var.d = 1.0f;
            kg5Var.invalidateSelf();
            boolean z5 = this.S2.w;
            ce5 ce5Var = this.w3;
            if (z5) {
                if (ce5Var == null) {
                    ce5 ce5Var2 = new ce5(this, (byte) 5);
                    this.w3 = ce5Var2;
                    nm.i3(ce5Var2, 1000L);
                }
                a8Var8.setText(fj6.M0(2131742733, null));
            } else {
                if (ce5Var != null) {
                    nm.r(ce5Var);
                    this.w3 = null;
                }
                a8Var8.setText(fj6.M0(2131742758, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.k(fj6.M0(2131742844, null), 2131232368, null);
            } else {
                a8Var9.k(fj6.M0(2131742846, null), 2131232367, null);
            }
            E1();
        } else {
            if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !C0()) {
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
                    a8Var9.k(fj6.M0(2131742844, null), 2131232368, null);
                    a8Var9.setContentDescription(fj6.M0(2131742844, null));
                } else {
                    a8Var9.k(fj6.M0(2131742846, null), 2131232367, null);
                    a8Var9.setContentDescription(fj6.M0(2131742846, null));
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
        if (c1() && ((oe2Var = this.S2) == null || (r3cVar = oe2Var.b) == null || !r3cVar.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        r7Var.R(4, z3);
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
            long G1 = dc7.G1(this.t2);
            boolean D = gj3.D(G1);
            int i7 = j5Var.a;
            if (D) {
                O0 = mk7.w1(i7).b2(Long.valueOf(G1));
            } else {
                O0 = mk7.w1(i7).O0(Long.valueOf(-G1));
            }
            k5Var.setObject(O0);
        } else {
            k5Var.setVisibility(8);
        }
        bxb bxbVar3 = this.R2;
        if (bxbVar3 != null && !qe2.W(bxbVar3) && e1() && a8Var.getVisibility() == 8) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.B1():void");
    }

    @Override
    public final void C() {
        LaunchActivity launchActivity;
        oe2 oe2Var;
        oe2 oe2Var2;
        r3c r3cVar;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        ye5 ye5Var = this.S3;
        if (ye5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((nh5) arrayList2.get(i)).f();
                ye5Var.removeView((View) arrayList2.get(i));
                ((nh5) arrayList2.get(i)).e();
                ((nh5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ye5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ye5Var);
            }
        }
        sf6 sf6Var = this.k3;
        if (sf6Var.d) {
            sf6Var.d = false;
            Thread thread = sf6Var.e;
            if (thread != null) {
                thread.interrupt();
                sf6Var.e = null;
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
        th5.k(getContext());
        oe2 oe2Var3 = this.S2;
        if (oe2Var3 != null) {
            ArrayList arrayList3 = oe2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((u3c) arrayList3.get(i2)).hasCameraFrame = 0;
                ((u3c) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((u3c) arrayList3.get(i2)).videoIndex = 0;
            }
            oe2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.n2 && (launchActivity = this.a2) != null && !launchActivity.isFinishing() && (oe2Var = this.S2) != null) {
            LaunchActivity launchActivity2 = this.a2;
            j5 j5Var = this.m1;
            long j = oe2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (oe2Var2 = sharedInstance.groupCall) != null && (r3cVar = oe2Var2.b) != null && r3cVar.id == j) {
                O0(launchActivity2, j5Var, null, null, false, null);
            } else {
                ex7.e().a(new rf5(j, launchActivity2, j5Var), ex7.w2);
            }
        }
    }

    public final boolean C0() {
        r3c r3cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            oe2 oe2Var = this.S2;
            if (oe2Var != null && (r3cVar = oe2Var.b) != null && r3cVar.creator) {
                return true;
            }
            return false;
        }
        return qe2.w(14, this.R2);
    }

    public final void C1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        oe2 oe2Var;
        if (this.k3 != null) {
            int i = 0;
            if (sf6.a() && (oe2Var = this.S2) != null && !oe2Var.k() && r5 == this) {
                z = true;
            } else {
                z = false;
            }
            sf6 sf6Var = this.k3;
            if (z) {
                if (!sf6Var.d) {
                    final sf6 sf6Var2 = this.k3;
                    Context context = getContext();
                    int i2 = this.m1.a;
                    bxb bxbVar = this.R2;
                    if (bxbVar != null) {
                        j = -bxbVar.id;
                    } else {
                        j = 0;
                    }
                    if (!sf6Var2.d) {
                        sf6Var2.d = true;
                        final cl2 w0 = DictationAsr.w0(tq3.f(context, i2, j));
                        boolean M = DictationAsr.M();
                        sf6Var2.c = M;
                        if (M) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                yp3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        yp3 yp3Var = k0[i3];
                                        if (DictationAsr.N(yp3Var) && DictationAsr.V(yp3Var)) {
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
                        if (sf6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        y69.r(str, sb);
                        DictationAsr.O0((yp3) w0.b, false, new zp3() {
                            @Override
                            public final void a(boolean z3) {
                                sf6 sf6Var3 = sf6.this;
                                cl2 cl2Var = w0;
                                if (!sf6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    sf6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new m66(sf6Var3, cl2Var, (byte) 18), "LiveCaptions");
                                sf6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (sf6Var.d) {
                sf6 sf6Var3 = this.k3;
                if (sf6Var3.d) {
                    sf6Var3.d = false;
                    Thread thread = sf6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        sf6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                vf6 vf6Var = this.j3;
                vf6Var.getClass();
                ArrayList arrayList = new ArrayList(vf6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uf6 uf6Var = (uf6) obj;
                    vf6Var.a.remove(uf6Var);
                    vf6Var.removeView(uf6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.D1(int, boolean):void");
    }

    public final void E0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.E0():void");
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        oe2 oe2Var = this.S2;
        int i = currentTime - oe2Var.b.record_start_date;
        boolean z = oe2Var.w;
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
            ru3 ru3Var = this.n4;
            nm.r(ru3Var);
            ru3Var.run();
            oe2 oe2Var = this.S2;
            qx qxVar = this.I1;
            if (oe2Var != null && !oe2Var.k()) {
                qxVar.setVisibility(0);
            } else {
                qxVar.setVisibility(4);
            }
            boolean W = qe2.W(this.R2);
            a8 a8Var = this.q3;
            if (W) {
                a8Var.setText(fj6.M0(2131742898, null));
            } else {
                a8Var.setText(fj6.M0(2131742805, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (i63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            i63 i63Var = i63.f;
            this.O2 = i63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * i63Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        ljVar.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        yf5 yf5Var = this.N1;
        yf5Var.setAlpha(f);
        yf5Var.setScaleX(interpolation);
        yf5Var.setScaleY(interpolation);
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
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            te5 te5Var = this.n1;
            te5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            te5Var.invalidate();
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
        ff5 ff5Var = this.y1;
        ff5Var.setAlpha(f);
        if (a6Var.getVisibility() != i) {
            a6Var.setVisibility(i);
            ff5Var.setVisibility(i);
            if (i == 8) {
                ef5 ef5Var = this.z1;
                if (ef5Var.isFocused()) {
                    ef5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        hnf hnfVar = this.r1;
        if (hnfVar != null && hnfVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            te5 te5Var = this.n1;
            boolean z5 = false;
            if (sharedInstance == null) {
                hnfVar.c(2131232450, -1, 0, 0.3f, true, fj6.M0(2131742847, null), false, z);
                if (!qe2.t0(this.R2) && (!qe2.N(this.R2) || !qe2.w(3, this.R2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                pg5 pg5Var = (pg5) te5Var.c.get(hnfVar);
                if (pg5Var != null) {
                    pg5Var.d.a(z4, z);
                    hnfVar.setEnabled(z4);
                }
                hnfVar.b(true, false);
                return;
            }
            pg5 pg5Var2 = (pg5) te5Var.c.get(hnfVar);
            if (pg5Var2 != null) {
                pg5Var2.d.a(true, z);
                hnfVar.setEnabled(true);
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
                hnfVar.c(2131230920, -1, 0, 0.1f, true, fj6.M0(2131742913, null), false, z);
            } else if (z3) {
                hnfVar.c(2131230928, -1, 0, 0.3f, true, fj6.M0(2131742649, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                hnfVar.c(2131230923, -1, 0, 0.1f, true, fj6.M0(2131742911, null), false, z);
            } else {
                hnfVar.c(2131230928, -1, 0, 0.1f, true, fj6.M0(2131742649, null), false, z);
            }
            hnfVar.b(z3, z);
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
            hnf hnfVar2 = this.p1;
            if (hnfVar2.getVisibility() == 0) {
                hnfVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                if (U0() != 1) {
                    z5 = true;
                }
                hnfVar2.b(z5, z);
            }
        }
    }

    public final void H0() {
        int i;
        ne9 ne9Var = this.C1;
        if (ne9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            ne9Var.setAlpha(f);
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
            ne9 ne9Var2 = this.C1;
            if (!ne9Var2.R0 && f == 1.0f) {
                ne9Var2.R0 = true;
            }
        }
    }

    public final void H1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.H1(boolean, boolean):void");
    }

    public final void I0() {
        boolean z = u5;
        te5 te5Var = this.n1;
        if (z) {
            te5Var.setTranslationX(0.0f);
            te5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            te5Var.setTranslationX(fo0Var.e * nm.M(94.0f));
            te5Var.setTranslationY(0.0f);
            return;
        }
        te5Var.setTranslationX(0.0f);
        te5Var.setTranslationY(fo0Var.e * nm.M(94.0f));
    }

    public final void I1() {
        boolean z;
        String str;
        float f;
        float f2;
        bxb O0;
        k2d k2dVar;
        a01 a01Var = this.G1;
        if (a01Var != null && this.S2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
                long j = this.S2.P.j(i2);
                u3c u3cVar = (u3c) this.S2.P.f(j);
                if (!u3cVar.self) {
                    ye5 ye5Var = this.S3;
                    ye5Var.getClass();
                    if (ye5Var.x.get(dc7.G1(u3cVar.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                        long G1 = dc7.G1(u3cVar.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                k2dVar = mk7.w1(i4).b2(Long.valueOf(G1));
                                O0 = null;
                            } else {
                                O0 = mk7.w1(i4).O0(Long.valueOf(G1));
                                k2dVar = null;
                            }
                            if (k2dVar != null || O0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (k2dVar != null) {
                                    spannableStringBuilder.append(faf.k(k2dVar, true), new s6f(nm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new s6f(nm.o()), 0);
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
                String J0 = fj6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                a01Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            bwa subtitleTextView = a01Var.getSubtitleTextView();
            if (e1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(fj6.G(this.S2.b.participants_count + ((!this.H1.P && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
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
        oe2 oe2Var = this.S2;
        we5 we5Var = this.W2;
        if (oe2Var == null) {
            if (qe2.W(this.R2)) {
                we5Var.b(fj6.M0(2131742872, null), z);
                return;
            } else {
                we5Var.b(fj6.M0(2131742751, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(oe2Var.b.title);
        a01 a01Var = this.G1;
        if (!isEmpty) {
            if (!this.S2.b.title.equals(a01Var.getTitle())) {
                oe2 oe2Var2 = this.S2;
                a01 a01Var2 = this.G1;
                if (z) {
                    a01Var2.S(oe2Var2.b.title, true, 180L, null);
                    a01Var.getTitleTextView().setOnClickListener(new ae5(this, (byte) 9));
                } else {
                    a01Var2.setTitle(oe2Var2.b.title);
                }
                we5Var.b(this.S2.b.title, z);
            }
        } else {
            bxb bxbVar = this.R2;
            if (bxbVar != null && !bxbVar.title.equals(a01Var.getTitle())) {
                bxb bxbVar2 = this.R2;
                a01 a01Var3 = this.G1;
                if (z) {
                    a01Var3.S(bxbVar2.title, true, 180L, null);
                    a01Var.getTitleTextView().setOnClickListener(new ae5(this, (byte) 10));
                } else {
                    a01Var3.setTitle(bxbVar2.title);
                }
                if (qe2.W(this.R2)) {
                    if (e1()) {
                        we5Var.b(this.R2.title, z);
                    } else {
                        we5Var.b(fj6.M0(2131742857, null), z);
                    }
                } else {
                    we5Var.b(fj6.M0(2131742716, null), z);
                }
            } else if (this.R2 == null) {
                a01Var.setTitle(fj6.M0(2131751746, null));
                we5Var.b(fj6.M0(2131751746, null), z);
            }
        }
        bwa titleTextView = a01Var.getTitleTextView();
        if (this.S2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new lg5(titleTextView));
                TextView textView = we5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new lg5(textView), (Drawable) null);
                TextView nextTextView = we5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new lg5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            we5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            we5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void K0() {
        float M;
        int i;
        float f = this.p5.f;
        j4g j4gVar = this.v3;
        float f2 = -((j4gVar.d() - this.b.getPaddingBottom()) + f + (nm.M(68.0f) * this.o5.e) + nm.M(10.0f));
        if (u5) {
            M = (1.0f - this.q5.e) * nm.M(-91.0f);
        } else if (t5) {
            M = 0.0f;
        } else {
            M = ((this.n5.e * nm.M(94.0f)) - (nm.M(104.0f) * this.S3.c)) - nm.M(91.0f);
        }
        float V1 = nm.V1(M, f2, j4gVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - nm.M(250.0f));
        vf6 vf6Var = this.j3;
        if (vf6Var != null) {
            i = vf6Var.getContentHeight();
            vf6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f3 = i;
        hh5 hh5Var = this.U1;
        hh5Var.setTranslationY(V1 - f3);
        hh5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void K1() {
        float f;
        t31 t31Var;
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
            o41 o41Var = o41.x;
            if (o41Var != null && (t31Var = o41Var.e) != null && t31Var.getParent() != null && t31Var.getParent().getParent() == this.H) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                t31Var.setTop(z);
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
        nh5 nh5Var = this.N4;
        if (nh5Var != null) {
            nh5Var.a.setRoundCorners(nm.M(8.0f));
            nh5 nh5Var2 = this.N4;
            nh5Var2.h = false;
            nh5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        ui5 ui5Var = this.L4;
        if (ui5Var != null && !this.P4 && ui5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        ui5 ui5Var2 = this.L4;
        if (ui5Var2 != null) {
            ui5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        sg5 sg5Var = this.O4;
        if (sg5Var != null) {
            sg5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = yle.th;
            iArr[0] = yle.v0(null, i2, false);
            iArr[1] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.uh, false), yle.v0(null, yle.ih, false));
            iArr[2] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.Tg, false), yle.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = yle.v0(null, yle.sh, false);
            iArr[1] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.hh, false), yle.v0(null, yle.ih, false));
            iArr[2] = yle.v0(null, yle.gh, false);
        } else if (i == 1) {
            iArr[0] = yle.v0(null, yle.ph, false);
            iArr[1] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.kh, false), yle.v0(null, yle.lh, false));
            iArr[2] = yle.v0(null, yle.jh, false);
        } else if (d1(i)) {
            iArr[0] = yle.v0(null, yle.Th, false);
            iArr[1] = yle.v0(null, yle.Uh, false);
            iArr[2] = yle.v0(null, yle.Vh, false);
        } else {
            int i3 = yle.th;
            iArr[0] = yle.v0(null, i3, false);
            iArr[1] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.vh, false), yle.v0(null, yle.wh, false));
            iArr[2] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.Tg, false), yle.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = so2.f(0.5f, yle.v0(null, yle.Rh, false), yle.v0(null, yle.Th, false));
        } else if (i == 1) {
            iArr[3] = so2.f(0.75f, yle.v0(null, yle.kh, false), so2.f(0.5f, yle.v0(null, yle.oh, false), yle.v0(null, yle.qh, false)));
        } else {
            iArr[3] = so2.f(0.5f, yle.v0(null, yle.sh, false), yle.v0(null, yle.rh, false));
        }
    }

    public final void R0(pe2 pe2Var) {
        pe2 pe2Var2;
        if (pe2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ye5 ye5Var = this.S3;
            if (ye5Var.r != null) {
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
                ni5 ni5Var = this.f4;
                ArrayList arrayList2 = this.Q3;
                ArrayList arrayList3 = this.R3;
                if (pe2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        nh5 nh5Var = (nh5) arrayList3.get(i2);
                        ug5 ug5Var = nh5Var.c;
                        if (ug5Var != null) {
                            ug5Var.setRenderer(null);
                            sg5 sg5Var = nh5Var.d;
                            if (sg5Var != null) {
                                sg5Var.setRenderer(null);
                            }
                            ug5 ug5Var2 = nh5Var.e;
                            if (ug5Var2 != null) {
                                ug5Var2.setRenderer(null);
                            }
                            arrayList.add(nh5Var.x);
                            nh5Var.b(false);
                            nh5Var.animate().alpha(0.0f).setListener(new mf5(this, nh5Var, (byte) 0));
                        }
                    }
                    this.E4 = false;
                    ni5Var.H(this.e4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        nh5 nh5Var2 = (nh5) arrayList3.get(i3);
                        if (nh5Var2.e != null && ((pe2Var2 = nh5Var2.x) == null || !pe2Var2.equals(pe2Var))) {
                            arrayList.add(nh5Var2.x);
                            nh5Var2.b(false);
                            sg5 sg5Var2 = nh5Var2.d;
                            if (sg5Var2 != null) {
                                sg5Var2.setRenderer(null);
                            }
                            ug5 ug5Var3 = nh5Var2.c;
                            if (ug5Var3 != null) {
                                ug5Var3.setRenderer(null);
                            }
                            nh5Var2.animate().alpha(0.0f).setListener(new mf5(this, nh5Var2, (byte) 1));
                        }
                    }
                    this.E4 = true;
                    ni5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        nm.h3(new va5(this, arrayList, (byte) 3));
                    }
                }
                ViewTreeObserver viewTreeObserver = qxVar.getViewTreeObserver();
                vq1 vq1Var = new vq1(this, pe2Var, !ye5Var.b);
                this.h4 = vq1Var;
                viewTreeObserver.addOnPreDrawListener(vq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                qxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            if (pe2Var != null) {
                ov ovVar = this.d4;
                if (ovVar.getVisibility() != 0) {
                    ovVar.setVisibility(0);
                    tg5 tg5Var = this.g4;
                    tg5Var.G(ovVar, false);
                    this.k2 = true;
                    if (!ye5Var.b) {
                        ArrayList arrayList4 = tg5Var.e;
                        xb6 xb6Var = (xb6) ovVar.getLayoutManager();
                        if (xb6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((pe2) arrayList4.get(i)).equals(pe2Var)) {
                                    xb6Var.g1(i, nm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = qxVar.getViewTreeObserver();
                    y yVar = new y(this, pe2Var, (byte) 3);
                    this.h4 = yVar;
                    viewTreeObserver2.addOnPreDrawListener(yVar);
                    return;
                }
                ye5Var.h(pe2Var);
                nm.a4(ovVar);
            } else if (qxVar.getVisibility() != 0) {
                qxVar.setVisibility(0);
                z0(false);
                this.k2 = true;
                ViewTreeObserver viewTreeObserver3 = qxVar.getViewTreeObserver();
                qf5 qf5Var = new qf5(this, (byte) 0);
                this.h4 = qf5Var;
                viewTreeObserver3.addOnPreDrawListener(qf5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = qxVar.getViewTreeObserver();
                qf5 qf5Var2 = new qf5(this, (byte) 1);
                this.h4 = qf5Var2;
                viewTreeObserver4.addOnPreDrawListener(qf5Var2);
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
        bxb bxbVar = this.R2;
        if (bxbVar == null) {
            return 0L;
        }
        return bxbVar.id;
    }

    public final void W0(boolean z) {
        boolean z2;
        String str;
        o2c o2cVar;
        j5 j5Var = this.m1;
        int i = j5Var.a;
        int i2 = j5Var.a;
        bxb O0 = mk7.w1(i).O0(Long.valueOf(V0()));
        if (O0 != null && !qe2.t0(O0)) {
            dxb P0 = mk7.w1(i2).P0(V0());
            String K = qe2.K(this.R2, false);
            if (!TextUtils.isEmpty(K)) {
                str = zt6.q(mk7.w1(i2).S2, "/", K, new StringBuilder());
            } else if (P0 != null && (o2cVar = P0.exported_invite) != null) {
                str = o2cVar.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.o1(this.R2);
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new mk1(this, P0, z, (byte) 4));
                return;
            }
            k1(null, str, true, z);
        } else if (this.S2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                ?? tLMethod2 = new TLMethod();
                oe2 oe2Var = this.S2;
                tLMethod2.call = oe2Var.h(oe2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod2.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new ie5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            ye5 ye5Var = this.S3;
            if (ye5Var.b) {
                return ye5Var.getUndoView();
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
        u3c u3cVar;
        if (!this.m2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.m2 = true;
            this.w2.addAll(this.S2.g);
            this.x2.addAll(this.i2);
            this.y2.addAll(this.S2.j);
            this.z2.addAll(this.S2.m);
            this.A2.addAll(this.S2.l);
            this.L3 = sharedInstance.getCallState();
            oe2 oe2Var = this.S2;
            if (oe2Var == null) {
                oe2 oe2Var2 = sharedInstance.groupCall;
                this.S2 = oe2Var2;
                this.g4.c = oe2Var2;
                this.S3.setGroupCall(oe2Var2);
                oe2Var = this.S2;
                this.f4.c = oe2Var;
            }
            hh5 hh5Var = this.U1;
            if (hh5Var != null) {
                hh5Var.J0(this.m1.a, oe2Var.h(false));
            }
            this.G1.setTitleRightMargin(nm.M(48.0f) << 1);
            ArrayList arrayList = this.S2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((u3c) arrayList.get(i2)).lastActiveDate = u3cVar.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            yf5 yf5Var = this.N1;
            if (yf5Var != null && yf5Var.getVisibility() == 0) {
                this.s1.c(2131230922, -1, yle.v0(null, yle.mh, false), 0.3f, false, fj6.M0(2131742774, null), false, true);
                G1(true);
                if (qe2.W(this.R2)) {
                    i = 2131742891;
                } else {
                    i = 2131742790;
                }
                this.q3.setText(fj6.M0(i, null));
                qx qxVar = this.I1;
                qxVar.setVisibility(0);
                r7 r7Var = this.b3;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qxVar, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qxVar, View.TRANSLATION_Y, nm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(yf5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(yf5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(yf5Var, property, 0.0f);
                bwa bwaVar = this.M1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(bwaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(bwaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(bwaVar, property, 0.0f);
                bwa bwaVar2 = this.O1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(bwaVar2, property2, 0.0f), ObjectAnimator.ofFloat(bwaVar2, property3, 0.0f), ObjectAnimator.ofFloat(bwaVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(i63.g);
                animatorSet.addListener(new jf5(this, (byte) 1));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            j5 j5Var = this.m1;
            k2d b2 = mk7.w1(j5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                ze[] zeVarArr = {new ze(3, null, getContext())};
                ?? tLMethod = new TLMethod();
                tLMethod.users = new ArrayList<>();
                oe2 oe2Var = this.S2;
                tLMethod.call = oe2Var.h(oe2Var.a);
                ?? tLObject = new TLObject();
                tLObject.user_id = b2.id;
                tLObject.access_hash = b2.access_hash;
                tLMethod.users.add(tLObject);
                int sendRequest = ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod, new ne5(this, j, zeVarArr, b2, z, (dbe) tLMethod));
                if (sendRequest != 0) {
                    nm.i3(new nb5(this, zeVarArr, sendRequest, (byte) 1), 500L);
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
        u3c u3cVar;
        int i3;
        int i4;
        u3c u3cVar2;
        int i5;
        int i6;
        String M0;
        pe2 pe2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = ex7.x2;
        qx qxVar = this.I1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            oe2 oe2Var = this.S2;
            if (oe2Var != null && oe2Var.b.id == l.longValue()) {
                oe2 oe2Var2 = this.S2;
                if (oe2Var2.b instanceof b4c) {
                    dismiss();
                    return;
                }
                int i9 = (this.l2 > 0L ? 1 : (this.l2 == 0L ? 0 : -1));
                j5 j5Var = this.m1;
                if (i9 == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !oe2Var2.k())) {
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
                        ug4.g(th, true);
                    }
                    this.l2 = SystemClock.elapsedRealtime();
                    nm.i3(new ce5(this, (byte) 3), 3000L);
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
                    if (childAt instanceof ui5) {
                        ((ui5) childAt).a(true, false);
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
                                ArrayList arrayList = mk7.w1(j5Var.a).y;
                                if (arrayList != null) {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size) {
                                            break;
                                        }
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        if (((g0c) obj).id == longValue) {
                                            i8 = 1;
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (gj3.D(longValue)) {
                                k2d b22 = mk7.w1(j5Var.a).b2(l2);
                                if (b22 != null) {
                                    if (this.S2.b.participants_count < 250 || faf.y(b22) || b22.verified || i8 != 0) {
                                        Y0().k(0L, 44, b22, this.R2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-longValue));
                            if (O0 != null) {
                                if (this.S2.b.participants_count < 250 || !qe2.r0(O0) || O0.verified || i8 != 0) {
                                    Y0().k(0L, 44, O0, this.R2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == ex7.z2) {
            ye5 ye5Var = this.S3;
            if (ye5Var.b && this.S2 != null) {
                boolean c = ye5Var.c();
                oe2 oe2Var3 = this.S2;
                if (oe2Var3 != null && ye5Var.b && (pe2Var = ye5Var.e) != null && oe2Var3.d.f(dc7.G1(pe2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    pe2 pe2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        pe2 pe2Var3 = (pe2) arrayList2.get(i8);
                        if (this.S2.P.g(dc7.G1(pe2Var3.a.peer), null) != null) {
                            u3c u3cVar3 = pe2Var3.a;
                            if (!u3cVar3.muted_by_you && ye5Var.d != dc7.G1(u3cVar3.peer)) {
                                pe2Var2 = pe2Var3;
                            }
                        }
                        i8++;
                    }
                    if (pe2Var2 != null) {
                        R0(pe2Var2);
                    }
                }
            }
            ye5Var.setVisibleParticipant(true);
            I1();
        } else if (i == ex7.W4) {
            s1(((Float) objArr[0]).floatValue());
        } else if (i == ex7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (qe2.W(this.R2)) {
                        M0 = fj6.M0(2131742862, null);
                    } else {
                        M0 = fj6.M0(2131742729, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = h50.k(new StringBuilder(fj6.M0(2131751028, null)), "\n", str);
                } else if (qe2.W(this.R2)) {
                    M0 = fj6.M0(2131742888, null);
                } else {
                    M0 = fj6.M0(2131742780, null);
                }
                AlertDialog$Builder K = qk.K(getContext(), fj6.M0(2131742716, null), M0);
                K.i(new he5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        } else if (i == ex7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long G1 = dc7.G1(this.t2);
            oe2 oe2Var4 = this.S2;
            if (oe2Var4 != null && dxbVar.id == (-G1) && (u3cVar2 = (u3c) oe2Var4.d.f(G1)) != null) {
                u3cVar2.about = dxbVar.about;
                z0(true);
                nm.a4(qxVar);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt2 = this.t4.getChildAt(i8);
                        if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            a8 a8Var = (a8) childAt2;
                            if (TextUtils.isEmpty(u3cVar2.about)) {
                                i5 = 2131742916;
                            } else {
                                i5 = 2131742826;
                            }
                            String M02 = fj6.M0(i5, null);
                            if (TextUtils.isEmpty(u3cVar2.about)) {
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
        } else if (i == ex7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
            }
        } else if (i == ex7.C2) {
            int childCount2 = qxVar.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                ci9 J = qxVar.J(qxVar.getChildAt(i8));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof ui5) {
                        ui5 ui5Var = (ui5) view;
                        if (ui5Var.getParticipant() != null) {
                            ui5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == ex7.G0) {
            Long l3 = (Long) objArr[0];
            long G12 = dc7.G1(this.t2);
            if (this.S2 != null && G12 == l3.longValue() && (u3cVar = (u3c) this.S2.d.f(G12)) != null) {
                u3cVar.about = ((l2d) objArr[1]).about;
                z0(true);
                nm.a4(qxVar);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt3 = this.t4.getChildAt(i8);
                        if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            a8 a8Var2 = (a8) childAt3;
                            if (TextUtils.isEmpty(u3cVar.about)) {
                                i3 = 2131742917;
                            } else {
                                i3 = 2131742827;
                            }
                            String M03 = fj6.M0(i3, null);
                            if (TextUtils.isEmpty(u3cVar.about)) {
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
        } else if (i == ex7.l0) {
            z0(true);
            nm.a4(qxVar);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = mk7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            nm.a4(qxVar);
        } else if (i == ex7.A2) {
            lf5 lf5Var = this.s2;
            if (lf5Var != null) {
                lf5Var.a(true, true);
            }
            A1();
        } else if (i == ex7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            cg5 cg5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            cg5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        ik5 ik5Var = this.x3;
        if (ik5Var != null) {
            ik5Var.dismiss();
        }
        this.k2 = true;
        ex7.e().k(ex7.G2, new Object[0]);
        j5 j5Var = this.m1;
        int i = j5Var.a;
        int i2 = j5Var.a;
        ex7.f(i).n(this, ex7.O0);
        ex7.f(i2).n(this, ex7.x2);
        ex7.f(i2).n(this, ex7.V);
        ex7.f(i2).n(this, ex7.w1);
        ex7.f(i2).n(this, ex7.C2);
        ex7.f(i2).n(this, ex7.G0);
        ex7.f(i2).n(this, ex7.l0);
        ex7.f(i2).n(this, 2);
        ex7.f(i2).n(this, ex7.A2);
        ex7.f(i2).n(this, ex7.z2);
        ex7.f(i2).n(this, ex7.Y3);
        ex7.e().n(this, ex7.W4);
        ex7.e().n(this, ex7.E2);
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
        oe2 oe2Var = this.S2;
        if (oe2Var != null && oe2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    public final void f1(LaunchActivity launchActivity, oe2 oe2Var, View view, int i) {
        bxb bxbVar;
        final Long l;
        boolean z;
        final ne2 ne2Var;
        if (view instanceof ug5) {
            R0(((ug5) view).getParticipant());
        } else if (view instanceof ui5) {
            w1((ui5) view);
        } else {
            boolean z2 = view instanceof vg5;
            Collection collection = null;
            jg5 jg5Var = this.H1;
            if (z2) {
                vg5 vg5Var = (vg5) view;
                if (vg5Var.getUser() != null) {
                    if (c1()) {
                        int i2 = i - jg5Var.n;
                        if (i2 >= 0 && i2 < this.S2.m.size()) {
                            l = (Long) this.S2.m.get(i - jg5Var.n);
                        } else {
                            int i3 = i - jg5Var.s;
                            if (i3 >= 0 && i3 < this.S2.l.size()) {
                                l = (Long) this.S2.l.get(i - jg5Var.s);
                            } else {
                                int i4 = i - jg5Var.f;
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
                                if (z && (ne2Var = (ne2) this.S2.k.get(l)) != null) {
                                    h16 I = h16.I(this.c, this.K0, vg5Var);
                                    I.l(2131232144, fj6.M0(2131749102, null), new Runnable(this) {
                                        public final og5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ne2 ne2Var2 = ne2Var;
                                            final og5 og5Var = this.b;
                                            og5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.msg_id = ne2Var2.a;
                                                    ConnectionsManager.getInstance(og5Var.a).sendRequest(tLMethod, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            og5 og5Var2 = og5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof y1d) {
                                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        og5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof y1d) {
                                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        og5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    oe2 oe2Var2 = og5Var.S2;
                                                    if (oe2Var2 != null) {
                                                        ne2Var2.b = false;
                                                        oe2Var2.k.put(l2, ne2Var2);
                                                        og5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ?? tLMethod2 = new TLMethod();
                                                    tLMethod2.msg_id = ne2Var2.a;
                                                    ConnectionsManager.getInstance(og5Var.a).sendRequest(tLMethod2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            og5 og5Var2 = og5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof y1d) {
                                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        og5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof y1d) {
                                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        og5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ne2Var2.a));
                                                    mk7.w1(og5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    oe2 oe2Var3 = og5Var.S2;
                                                    if (oe2Var3 != null) {
                                                        oe2Var3.j.remove(l2);
                                                        og5Var.S2.n.remove(l2);
                                                        og5Var.S2.k.remove(l2);
                                                        og5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ne2Var.a());
                                    I.b(2131232343, fj6.M0(2131749113, null), new Runnable(this) {
                                        public final og5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ne2 ne2Var2 = ne2Var;
                                            final og5 og5Var = this.b;
                                            og5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.msg_id = ne2Var2.a;
                                                    ConnectionsManager.getInstance(og5Var.a).sendRequest(tLMethod, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            og5 og5Var2 = og5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof y1d) {
                                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        og5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof y1d) {
                                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        og5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    oe2 oe2Var2 = og5Var.S2;
                                                    if (oe2Var2 != null) {
                                                        ne2Var2.b = false;
                                                        oe2Var2.k.put(l2, ne2Var2);
                                                        og5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ?? tLMethod2 = new TLMethod();
                                                    tLMethod2.msg_id = ne2Var2.a;
                                                    ConnectionsManager.getInstance(og5Var.a).sendRequest(tLMethod2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            og5 og5Var2 = og5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof y1d) {
                                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        og5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof y1d) {
                                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        og5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ne2Var2.a));
                                                    mk7.w1(og5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    oe2 oe2Var3 = og5Var.S2;
                                                    if (oe2Var3 != null) {
                                                        oe2Var3.j.remove(l2);
                                                        og5Var.S2.n.remove(l2);
                                                        og5Var.S2.k.remove(l2);
                                                        og5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(yle.a0(nm.M(8.0f), nm.M(8.0f), this.v2.getColor()));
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
                    bundle.putLong("user_id", vg5Var.getUser().id);
                    if (vg5Var.a.getImageReceiver().D()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.a2.u0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == jg5Var.x) {
                if (qe2.T(this.R2) && (bxbVar = this.R2) != null && !bxbVar.megagroup && qe2.t0(bxbVar)) {
                    W0(false);
                    return;
                }
                j5 j5Var = this.m1;
                dxb P0 = mk7.w1(j5Var.a).P0(V0());
                if (P0 != null) {
                    this.p2 = false;
                    Context context = getContext();
                    int i5 = j5Var.a;
                    bxb bxbVar2 = this.R2;
                    oe2 oe2Var2 = this.S2;
                    ik5 ik5Var = new ik5(context, i5, bxbVar2, P0, oe2Var2.d, oe2Var2.n);
                    this.x3 = ik5Var;
                    ik5Var.setOnDismissListener(new he5(this, (byte) 3));
                    ik5 ik5Var2 = this.x3;
                    ik5Var2.Z1 = new qe5(this);
                    ik5Var2.show();
                }
            } else if (i == jg5Var.y) {
                oe2 oe2Var3 = this.S2;
                if (oe2Var3 != null && oe2Var3.b != null) {
                    naf nafVar = new naf(launchActivity, this.a, new x73());
                    oe2 oe2Var4 = this.S2;
                    if (oe2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(oe2Var4.e).map(new v10((byte) 8)).collect(Collectors.toSet());
                    }
                    nafVar.r2.addAll(collection);
                    nafVar.b1(false, true);
                    nafVar.q2 = new ce5(this, (byte) 9);
                    nafVar.b1(false, true);
                    nafVar.s2 = new kg2(this, oe2Var, (byte) 26);
                    nafVar.show();
                }
            } else if (i == jg5Var.H) {
                l1();
            }
        }
    }

    @Override
    public final boolean g0() {
        s5 = true;
        ex7.e().k(ex7.G2, new Object[0]);
        th5.k(getContext());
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
            ((nh5) arrayList.get(i)).j(false);
        }
        xf5 xf5Var = this.D1;
        dxf dxfVar = xf5Var.w;
        if (dxfVar != null) {
            dxfVar.b(false);
        }
        xf5Var.J = true;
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
            ((nh5) arrayList.get(i)).j(true);
        }
        xf5 xf5Var = this.D1;
        dxf dxfVar = xf5Var.w;
        if (dxfVar != null) {
            dxfVar.b(true);
        }
        xf5Var.J = false;
        this.z1.v();
    }

    public final void k1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.k1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void l1() {
        oe2 oe2Var = this.S2;
        if (oe2Var != null && oe2Var.b != null) {
            ze zeVar = new ze(3, null, getContext());
            zeVar.r(300L);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.call = tLObject;
            r3c r3cVar = this.S2.b;
            tLObject.id = r3cVar.id;
            tLObject.access_hash = r3cVar.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new dp0(this, zeVar, (Object) tLMethod, (byte) 29));
        }
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(yle.v0(null, yle.xh, false));
            }
            r7 r7Var = this.a3;
            if (r7Var != null) {
                int i = yle.Qg;
                r7Var.P(yle.v0(null, i, false), false);
                r7Var.P(yle.v0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(yle.v0(null, yle.Ng, false));
            }
            int v0 = yle.v0(null, yle.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, yle.v0(null, yle.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void n1(u3c u3cVar, final long j, int i) {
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
                O0 = mk7.w1(j5Var.a).b2(Long.valueOf(j));
            } else {
                O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-j));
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
                    qu5 qu5Var = this.Z3;
                    if (qu5Var == null || !qu5Var.g()) {
                        k2d f = t9f.h(j5Var.a).f();
                        qu5 qu5Var2 = new qu5(0, true, true);
                        this.Z3 = qu5Var2;
                        qu5Var2.L = true;
                        qu5Var2.V = true;
                        qu5Var2.K = true;
                        qu5Var2.N = true;
                        qu5Var2.W = true;
                        qu5Var2.a = this.a2.O().getLastFragment();
                        qu5 qu5Var3 = this.Z3;
                        zf5 zf5Var = new zf5(this, j);
                        this.a4 = zf5Var;
                        qu5Var3.b = zf5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        qu5Var3.n(z, new ce5(this, (byte) 8), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = u3cVar.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = qk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M0 = fj6.M0(2131743180, null);
                    } else {
                        M0 = fj6.M0(2131751382, null);
                    }
                    String str7 = M0;
                    final ze zeVar = alertDialog$Builder.a;
                    zeVar.V = str7;
                    if (i19 > 0) {
                        i15 = 2131742806;
                    } else {
                        i15 = 2131751385;
                    }
                    zeVar.X = fj6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r22 = false;
                        if (mk7.w1(i20).P0(j2) == null) {
                            mk7.w1(i20).h3(ConnectionsManager.generateClassGuid(), j2, true);
                            r22 = false;
                        }
                    } else {
                        r22 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = yle.Qg;
                    ane.X(editText2, i21, null);
                    if (i19 > 0) {
                        M02 = fj6.M0(2131743180, null);
                    } else {
                        M02 = fj6.M0(2131751382, null);
                    }
                    editText2.setHint(M02);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(yle.R(context));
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
                    numberTextView.setTextColor(yle.v0(null, yle.v6, r22));
                    numberTextView.setImportantForAccessibility(2);
                    if (fj6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, euh.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (fj6.a0) {
                        i18 = nm.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = nm.M(8.0f);
                    if (fj6.a0) {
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
                    alertDialog$Builder.j(fj6.M0(2131745475, null), chVar);
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    zeVar.R = new mg(editText2, (byte) 1);
                    frameLayout3.addView(editText2, euh.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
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
                    zeVar.k(yle.v0(null, yle.dh, false));
                    zeVar.show();
                    zeVar.p(yle.v0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = qk.a;
                    if (gj3.D(j)) {
                        k2d b2 = mk7.w1(i22).b2(Long.valueOf(j));
                        str3 = b2.first_name;
                        str4 = b2.last_name;
                    } else {
                        str3 = mk7.w1(i22).O0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131742825;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131742824;
                    }
                    String M03 = fj6.M0(i10, r15);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M03;
                    LinearLayout j3 = y69.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = yle.Qg;
                    ane.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (fj6.a0) {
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
                        i13 = 2131742823;
                    }
                    editText3.setHint(fj6.M0(i13, str5));
                    editText3.setBackground(yle.R(context2));
                    editText3.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        ane.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (fj6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(fj6.M0(2131748668, null));
                        editText.setBackground(yle.R(context2));
                        editText.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                    } else {
                        editText = null;
                    }
                    nm.J3(editText3);
                    j3.addView(editText3, euh.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, euh.t(-1, -2, 0, 23, 12, 23, 21));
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
                    alertDialog$Builder2.j(fj6.M0(2131745475, null), xgVar);
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    zeVar2.R = new yg(editText3, editText4, (byte) 0);
                    zeVar2.k(yle.v0(null, yle.dh, false));
                    zeVar2.show();
                    zeVar2.p(yle.v0(null, i23, false));
                    zg zgVar = new zg(zeVar2, xgVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(zgVar);
                    } else {
                        editText3.setOnEditorActionListener(zgVar);
                    }
                } else if (i == 5) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, tLObject, 35);
                    sharedInstance.setParticipantVolume(u3cVar, 0);
                } else {
                    if ((u3cVar.flags & 128) != 0 && u3cVar.volume == 0) {
                        u3cVar.volume = 10000;
                        u3cVar.volume_by_admin = false;
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, 10000, null, null);
                    } else {
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, null, null, null);
                    }
                    sharedInstance.setParticipantVolume(u3cVar, qe2.H(u3cVar));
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
                int i24 = yle.Yg;
                ze zeVar3 = alertDialog$Builder3.a;
                zeVar3.M = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = yle.Qg;
                ane.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (fj6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.s(nm.M(12.0f));
                cg0 cg0Var = new cg0(getContext());
                cg0Var.setRoundRadius(nm.M(20.0f));
                if (fj6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(cg0Var, euh.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                sd0Var.q(tLObject);
                boolean z2 = tLObject instanceof k2d;
                if (z2) {
                    k2d k2dVar = (k2d) tLObject;
                    cg0Var.g(k2dVar, sd0Var);
                    str = faf.k(k2dVar, true);
                } else {
                    bxb bxbVar = (bxb) tLObject;
                    cg0Var.g(bxbVar, sd0Var);
                    str = bxbVar.title;
                }
                TextView textView3 = new TextView(getContext());
                sh4.w(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (fj6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView3.setGravity(i4 | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                bxb bxbVar2 = this.R2;
                if (bxbVar2 != null) {
                    str2 = bxbVar2.title;
                } else {
                    str2 = "";
                }
                if (i == 2) {
                    if (c1()) {
                        textView3.setText(fj6.M0(2131742831, null));
                        y69.q(null, null, 2131742832, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(fj6.M0(2131742755, null));
                        if (qe2.W(this.R2)) {
                            y69.q(null, null, 2131742874, new Object[]{str, str2}, textView2);
                        } else {
                            y69.q(null, null, 2131742756, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(fj6.M0(2131742812, null));
                    y69.q(null, null, 2131742813, new Object[]{str, str2}, textView2);
                }
                boolean z3 = fj6.a0;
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
                frameLayout4.addView(textView3, euh.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (fj6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, euh.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder3.j(fj6.M0(2131742721, null), new jx3(this, tLObject, (byte) 8));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(fj6.M0(2131742814, null), new hu0(this, (k2d) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(fj6.M0(2131752532, r14), r14);
                zeVar3.k(yle.v0(r14, yle.dh, false));
                zeVar3.show();
                if (i == 2 && (textView = (TextView) zeVar3.d(-1)) != null) {
                    ane.X(textView, yle.eh, r14);
                }
            }
        }
    }

    public final void o1(boolean r18, defpackage.ui5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.o1(boolean, ui5):void");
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
            ((nh5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        lf5 lf5Var = this.s2;
        if (lf5Var != null) {
            lf5Var.a(false, false);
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
            ((nh5) arrayList.get(i)).j(true);
        }
        lf5 lf5Var = this.s2;
        if (lf5Var != null && VoIPService.getSharedInstance() != null) {
            lf5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        y6c h;
        long j;
        this.z1.setText("");
        oe2 oe2Var = this.S2;
        if (oe2Var != null && oe2Var.b != null && (h = oe2Var.h(oe2Var.a)) != null) {
            oe2 oe2Var2 = this.S2;
            long j2 = oe2Var2.b.id;
            ukc ukcVar = oe2Var2.J;
            if (ukcVar != null) {
                j = gj3.n(ukcVar);
            } else {
                j = t9f.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void q1(float f) {
        float f2;
        int i;
        int i2;
        this.M3 = f;
        ye5 ye5Var = this.S3;
        if (ye5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = ye5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = yle.Sg;
        int v0 = yle.v0(null, i3, false);
        int i4 = yle.Pg;
        int U0 = nm.U0(f, 1.0f, v0, yle.v0(null, i4, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.J(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = nm.U0(max, 1.0f, yle.v0(null, i3, false), yle.v0(null, i4, false));
        int U02 = nm.U0(f, 1.0f, yle.v0(null, yle.Tg, false), yle.v0(null, yle.ch, false));
        cg5 cg5Var = this.h2;
        if (cg5Var != null) {
            cg5Var.j = U02;
            ub ubVar = cg5Var.g;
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
        int U03 = nm.U0(f, 1.0f, yle.v0(null, yle.mh, false), yle.v0(null, yle.nh, false));
        this.s1.a(U03, U03);
        int U04 = nm.U0(f, 1.0f, yle.v0(null, yle.Ug, false), yle.v0(null, yle.Xg, false));
        int U05 = nm.U0(f, 1.0f, yle.v0(null, yle.Vg, false), yle.v0(null, yle.ah, false));
        int u0 = yle.u0(yle.xi, this.K0);
        int childCount = qxVar.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = qxVar.getChildAt(i6);
            if (childAt instanceof oi5) {
                oi5 oi5Var = (oi5) childAt;
                if (c1()) {
                    oi5Var.a(u0, u0);
                } else {
                    oi5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof ui5;
                a01 a01Var = this.G1;
                if (z) {
                    ui5 ui5Var = (ui5) childAt;
                    if (a01Var.getTag() != null) {
                        i2 = yle.ah;
                    } else {
                        i2 = yle.Vg;
                    }
                    ui5Var.f(i2, U05);
                } else if (childAt instanceof vg5) {
                    vg5 vg5Var = (vg5) childAt;
                    if (a01Var.getTag() != null) {
                        i = yle.ah;
                    } else {
                        i = yle.Vg;
                    }
                    vg5Var.a(i, U05);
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
        oe2 oe2Var = this.S2;
        tLMethod.call = oe2Var.h(oe2Var.a);
        tLMethod.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        js3 js3Var = Utilities.d;
        Objects.requireNonNull(js3Var);
        connectionsManager.sendRequestTyped(tLMethod, new jg2(js3Var, (byte) 0), new je5(this, (byte) 0));
    }

    public final void s1(float f) {
        qx qxVar;
        u3c u3cVar;
        ArrayList arrayList;
        ci9 N;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        oe2 oe2Var = this.S2;
        if (oe2Var != null && (qxVar = this.I1) != null && (u3cVar = (u3c) oe2Var.d.f(dc7.G1(this.t2))) != null) {
            ye5 ye5Var = this.S3;
            if (!ye5Var.b) {
                if (this.k2) {
                    arrayList = this.w2;
                } else {
                    arrayList = this.S2.g;
                }
                int indexOf = arrayList.indexOf(u3cVar);
                if (indexOf >= 0 && (N = qxVar.N(indexOf + this.H1.d)) != null) {
                    View view = N.a;
                    if (view instanceof ui5) {
                        ((ui5) view).setAmplitude(f * 15.0f);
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
                    sg5 sg5Var = (sg5) ovVar.getChildAt(i);
                    if (dc7.G1(sg5Var.getParticipant().peer) == dc7.G1(u3cVar.peer)) {
                        sg5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            ye5Var.i(u3cVar, f * 15.0f);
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
        ye5 ye5Var = this.S3;
        u8 u8Var = this.X2;
        we5 we5Var = this.W2;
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
            float f3 = oq1.f(min, 0.1f, 1.2f, 1.0f);
            we5Var.setScaleX(Math.max(0.9f, f3));
            we5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            we5Var.setAlpha((1.0f - ye5Var.c) * Math.max(0.0f, f4));
            u8Var.setScaleX(Math.max(0.9f, f3));
            u8Var.setScaleY(Math.max(0.9f, f3));
            u8Var.setAlpha((1.0f - ye5Var.c) * Math.max(0.0f, f4));
        } else {
            we5Var.setScaleX(1.0f);
            we5Var.setScaleY(1.0f);
            we5Var.setAlpha(1.0f - ye5Var.c);
            u8Var.setScaleX(1.0f);
            u8Var.setScaleY(1.0f);
            u8Var.setAlpha(1.0f - ye5Var.c);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.w1(android.view.View):boolean");
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            bn5 bn5Var = new bn5(8, null, getContext(), true);
            this.e2 = bn5Var;
            bn5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, euh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = qe2.W(this.R2);
            bn5 bn5Var2 = this.e2;
            if (W) {
                bn5Var2.setText(fj6.M0(2131742875, null));
            } else {
                bn5Var2.setText(fj6.M0(2131742757, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-nm.m);
        this.e2.c(view);
    }

    public final void y1() {
        oe2 oe2Var = this.S2;
        if (oe2Var != null && oe2Var.b != null) {
            ?? tLMethod = new TLMethod();
            oe2 oe2Var2 = this.S2;
            tLMethod.call = oe2Var2.h(oe2Var2.a);
            tLMethod.join_muted = Boolean.valueOf(this.S2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
            js3 js3Var = Utilities.d;
            Objects.requireNonNull(js3Var);
            connectionsManager.sendRequestTyped(tLMethod, new jg2(js3Var, (byte) 0), new je5(this, (byte) 1));
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og5.z0(boolean):void");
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
        oe2 oe2Var = this.S2;
        hnf hnfVar = this.t1;
        hnf hnfVar2 = this.p1;
        hnf hnfVar3 = this.r1;
        hnf hnfVar4 = this.o1;
        hnf hnfVar5 = this.q1;
        hnf hnfVar6 = this.s1;
        hnf hnfVar7 = this.u1;
        boolean z11 = true;
        te5 te5Var = this.n1;
        boolean z12 = false;
        if (oe2Var != null && !oe2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            u3c u3cVar = (u3c) this.S2.d.f(dc7.G1(this.t2));
            if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !C0()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Boolean bool = this.l5;
            if (bool != null) {
                z6 = bool.booleanValue();
            } else {
                r3c r3cVar = this.S2.b;
                if (r3cVar != null && r3cVar.messages_enabled) {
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
            te5Var.c(hnfVar7, true, z);
            te5Var.c(hnfVar6, true, z);
            te5Var.c(hnfVar5, z8, z);
            te5Var.c(hnfVar4, z12, z);
            te5Var.c(hnfVar3, z7, z);
            te5Var.c(hnfVar2, z9, z);
            te5Var.c(hnfVar, z6, z);
            return;
        }
        if (this.N2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        te5Var.c(hnfVar7, z2, z);
        if (this.N2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        te5Var.c(hnfVar6, z3, z);
        if (this.N2 <= 0.1f) {
            z11 = false;
        }
        te5Var.c(hnfVar3, z11, z);
        te5Var.c(hnfVar5, false, z);
        te5Var.c(hnfVar4, false, z);
        te5Var.c(hnfVar2, false, z);
        te5Var.c(hnfVar, false, z);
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
    public final void V(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
