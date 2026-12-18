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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class rk5 extends jz0 implements r18, VoIPService.StateListener, df4 {
    public static rk5 r5;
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
    public hk9 C1;
    public final bi9 C2;
    public final qk5[] C3;
    public final ji5 C4;
    public final xj5 D1;
    public final bi9 D2;
    public float D3;
    public boolean D4;
    public final ko E1;
    public boolean E2;
    public qk5 E3;
    public boolean E4;
    public final fi5 F1;
    public final gm0 F2;
    public qk5 F3;
    public RenderNode F4;
    public final kj5 G1;
    public final gm0 G2;
    public long G3;
    public float G4;
    public final mk5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final zj5 I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final fj5 J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final aj5 K4;
    public final dj5 L1;
    public final Matrix L2;
    public int L3;
    public fn5 L4;
    public final t3b M1;
    public final Paint M2;
    public float M3;
    public yk5 M4;
    public final yj5 N1;
    public float N2;
    public int N3;
    public rl5 N4;
    public final t3b O1;
    public float O2;
    public boolean O3;
    public wk5 O4;
    public final hk5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final hl4 Q1;
    public TLRPC.InputPeer Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public TLRPC.Chat R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public bg2 S2;
    public final mi5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final si5 T3;
    public uj5 T4;
    public final ll5 U1;
    public final String U2;
    public final gj5 U3;
    public int U4;
    public final int V1;
    public final nk5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final di5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final gi5 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public fz5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public bk5 a4;
    public int a5;
    public final UndoView[] b2;
    public final t7 b3;
    public int b4;
    public int b5;
    public final l5 c2;
    public final t7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final c8 d3;
    public final ii5 d4;
    public int d5;
    public qr5 e2;
    public final c8 e3;
    public final bn9 e4;
    public int e5;
    public qr5 f2;
    public final c8 f3;
    public final ym5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final xk5 g4;
    public int g5;
    public fk5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final sk6 i3;
    public final lg1 i4;
    public int i5;
    public rj5 j2;
    public final uk6 j3;
    public boolean j4;
    public int j5;
    public final oi5 k1;
    public boolean k2;
    public final rk6 k3;
    public final ArrayList k4;
    public final vj5 k5;
    public final th5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final k5 m1;
    public boolean m2;
    public final c8 m3;
    public final gh5 m4;
    public Integer m5;
    public final zh5 n1;
    public boolean n2;
    public final c8 n3;
    public final ei5 n4;
    public final fo0 n5;
    public final h7d o1;
    public final RectF o2;
    public final c8 o3;
    public final ur3 o4;
    public final fo0 o5;
    public final h7d p1;
    public boolean p2;
    public final c8 p3;
    public final gh5 p4;
    public final ef4 p5;
    public final h7d q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final fo0 q5;
    public final h7d r1;
    public float r2;
    public final c8 r3;
    public final qi5 r4;
    public final h7d s1;
    public ij5 s2;
    public final c8 s3;
    public final ni5 s4;
    public final h7d t1;
    public TLRPC.Peer t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final h7d u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final ai5 v1;
    public final Paint v2;
    public final kod v3;
    public final bi9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public gh5 w3;
    public byte w4;
    public final zi5 x1;
    public final ArrayList x2;
    public wo5 x3;
    public boolean x4;
    public final yi5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final wi5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public rk5(final LaunchActivity launchActivity, k5 k5Var, bg2 bg2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((f6c) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        final rk5 rk5Var;
        TLRPC.Chat chat2;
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
        this.v3 = new kod(new gh5(this, (byte) 4));
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new qk5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new lg1();
        this.k4 = new ArrayList();
        this.m4 = new gh5(this, (byte) 0);
        this.n4 = new ei5(this);
        this.o4 = new ur3((byte) 12);
        this.p4 = new gh5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new vj5(this);
        i83 i83Var = i83.f;
        this.n5 = new fo0(2, this, i83Var, 350L);
        this.o5 = new fo0(3, this, i83Var, 220L, true);
        this.p5 = new ef4(4, this, i83Var, 350L);
        this.q5 = new fo0(5, this, i83Var, 350L);
        cm.T(getWindow());
        this.T0 = true;
        this.m1 = k5Var;
        this.S2 = bg2Var;
        this.Q2 = inputPeer;
        this.R2 = chat;
        this.U2 = str;
        this.a = k5Var.a;
        this.T2 = z;
        this.K0 = new x93();
        this.R0 = true;
        this.S0 = true;
        this.V1 = ep7.s1(this.a).q4.G.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new pi5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new aj5(this);
        setOnDismissListener(new lh5(this, (byte) 0));
        this.r0 = (byte) 75;
        mk5 mk5Var = new mk5(this, launchActivity);
        this.H1 = mk5Var;
        uk2 uk2Var = new uk2(true);
        int i2 = j6c.Zg;
        uk2Var.b(j6c.t0(i2));
        uk2Var.d();
        kj5 kj5Var = new kj5(this, launchActivity, uk2Var);
        this.G1 = kj5Var;
        kj5Var.setSubtitle("");
        kj5Var.getSubtitleTextView().setVisibility(0);
        kj5Var.u();
        kj5Var.getAdditionalSubtitleTextView().setPadding(cm.M(24.0f), 0, 0, 0);
        cm.T3(1.0f, kj5Var.getAdditionalSubtitleTextView(), this.l4, false);
        kj5Var.getAdditionalSubtitleTextView().setTextColor(j6c.t0(i2));
        int i3 = j6c.Ug;
        m7c.l(kj5Var, 6, i3, null);
        kj5Var.setBackButtonImage(2131231248);
        kj5Var.setOccupyStatusBar(false);
        kj5Var.setAllowOverlayTitle(false);
        int i4 = j6c.Qg;
        m7c.l(kj5Var, 1, i4, null);
        m7c.l(kj5Var, 3, j6c.t8, null);
        m7c.c(kj5Var, i4);
        m7c.l(kj5Var, 6, i3, null);
        kj5Var.setActionBarMenuOnItemClick(new sj5(this, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            this.t2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                this.t2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                this.t2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                this.t2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new hh5(this, (byte) 2);
        k5Var.c().b(this, v18.x2);
        k5Var.c().b(this, v18.O0);
        k5Var.c().b(this, v18.V);
        k5Var.c().b(this, v18.w1);
        k5Var.c().b(this, v18.C2);
        k5Var.c().b(this, v18.G0);
        k5Var.c().b(this, v18.l0);
        k5Var.c().b(this, 2);
        k5Var.c().b(this, v18.A2);
        k5Var.c().b(this, v18.z2);
        k5Var.c().b(this, v18.V3);
        v18.e().b(this, v18.S4);
        v18.e().b(this, v18.E2);
        this.X1 = launchActivity.getResources().getDrawable(2131232759).mutate();
        bi9 bi9Var = new bi9(2131624359, cm.M(46.0f), cm.M(46.0f), true, null);
        this.C2 = bi9Var;
        this.D2 = new bi9(2131624060, cm.M(46.0f), cm.M(46.0f), true, null);
        xj5 xj5Var = new xj5(this, launchActivity);
        this.D1 = xj5Var;
        this.b = xj5Var;
        xj5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (inputPeer != null) {
            t3b t3bVar = new t3b(launchActivity);
            this.M1 = t3bVar;
            t3bVar.setGravity(17);
            t3bVar.setTextColor(-1);
            t3bVar.setTypeface(cm.o());
            t3bVar.setTextSize(18);
            t3bVar.k(on6.L0(2131742953));
            this.b.addView(t3bVar, zdf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            yj5 yj5Var = new yj5(this, launchActivity);
            this.N1 = yj5Var;
            yj5Var.setGravity(17);
            yj5Var.setTextColor(-1);
            yj5Var.setTypeface(cm.o());
            yj5Var.setTextSize(60);
            this.b.addView(yj5Var, zdf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            t3b t3bVar2 = new t3b(launchActivity);
            this.O1 = t3bVar2;
            t3bVar2.setGravity(17);
            t3bVar2.setTextColor(-1);
            t3bVar2.setTypeface(cm.o());
            t3bVar2.setTextSize(18);
            this.b.addView(t3bVar2, zdf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        zj5 zj5Var = new zj5(this, launchActivity);
        this.I1 = zj5Var;
        zj5Var.setClipToPadding(false);
        zj5Var.setClipChildren(false);
        hk5 hk5Var = new hk5(this);
        this.P1 = hk5Var;
        hk5Var.o = i83Var;
        hk5Var.d = (short) 350;
        hk5Var.c = (short) 350;
        hk5Var.e = (short) 350;
        hk5Var.C = false;
        zj5Var.setItemAnimator(hk5Var);
        zj5Var.setOnScrollListener(new ak5(this));
        zj5Var.setVerticalScrollBarEnabled(false);
        getContext();
        hl4 hl4Var = new hl4(t5 ? 6 : 2, zj5Var);
        this.Q1 = hl4Var;
        zj5Var.setLayoutManager(hl4Var);
        th5 th5Var = new th5(this);
        this.l1 = th5Var;
        hl4Var.O = th5Var;
        zj5Var.i(new uh5(this));
        hl4Var.W = false;
        this.b.addView(zj5Var, zdf.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        zj5Var.setAdapter(mk5Var);
        zj5Var.setTopBottomSelectorRadius(13);
        m7c.I(j6c.Ng, zj5Var);
        zj5Var.setOnItemClickListener(new by2(this, launchActivity, bg2Var, (byte) 13));
        zj5Var.setOnItemLongClickListener(new hh5(this, (byte) 3));
        bn9 bn9Var = new bn9(launchActivity);
        this.e4 = bn9Var;
        this.b.addView(bn9Var, zdf.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ym5 ym5Var = new ym5(bg2Var, this.a, this);
        this.f4 = ym5Var;
        bn9Var.setAdapter(ym5Var);
        tg5 tg5Var = new tg5(6, false);
        bn9Var.setLayoutManager(tg5Var);
        tg5Var.O = new wh5(this);
        bn9Var.setOnItemClickListener(new pm9(this) {
            public final rk5 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i6, View view) {
                byte b = r2;
                rk5 rk5Var2 = this.b;
                switch (b) {
                    case 0:
                        wk5 wk5Var = (wk5) view;
                        if (wk5Var.getVideoParticipant() == null) {
                            rk5Var2.Q0(new cg2(wk5Var.getParticipant(), false));
                            return;
                        } else {
                            rk5Var2.Q0(wk5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        yk5 yk5Var = (yk5) view;
                        if (yk5Var.getParticipant() != null) {
                            rk5Var2.Q0(yk5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        pg3 pg3Var = new pg3();
        pg3Var.C = false;
        pg3Var.o = i83Var;
        pg3Var.d = (short) 350;
        pg3Var.c = (short) 350;
        pg3Var.e = (short) 350;
        bn9Var.setItemAnimator(new xh5(this));
        bn9Var.setOnScrollListener(new yh5(this));
        ym5Var.H(bn9Var, false, false);
        bn9Var.setVisibility(8);
        zh5 zh5Var = new zh5(this, launchActivity);
        this.n1 = zh5Var;
        int t0 = j6c.t0(j6c.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, cm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        gm0 gm0Var = new gm0(9);
        this.F2 = gm0Var;
        gm0 gm0Var2 = new gm0(12);
        this.G2 = gm0Var2;
        gm0Var.a = cm.M(62.0f) * 0.45454547f;
        gm0Var.b = cm.M(72.0f) * 0.45454547f;
        gm0Var.b();
        gm0Var2.a = cm.M(65.0f) * 0.45454547f;
        gm0Var2.b = cm.M(75.0f) * 0.45454547f;
        gm0Var2.b();
        int i6 = j6c.rh;
        gm0Var.d.setColor(lq2.o(j6c.t0(i6), 38));
        gm0Var2.d.setColor(lq2.o(j6c.t0(i6), 76));
        h7d h7dVar = new h7d(launchActivity, 50.0f);
        this.r1 = h7dVar;
        h7dVar.setCheckable(true);
        h7dVar.setTextSize(12);
        zh5Var.a(h7dVar);
        h7dVar.setOnClickListener(new eh5(this, (byte) 6));
        h7d h7dVar2 = new h7d(launchActivity, 50.0f);
        this.q1 = h7dVar2;
        h7dVar2.setCheckable(true);
        h7dVar2.setTextSize(12);
        h7dVar2.d(false, false);
        h7dVar2.setCrossOffset(-cm.O(3.5f));
        h7dVar2.c(2131230929, -1, 0, 1.0f, true, on6.L0(2131743007), false, false);
        h7d h7dVar3 = new h7d(launchActivity, 50.0f);
        this.o1 = h7dVar3;
        h7dVar3.setCheckable(true);
        h7dVar3.setTextSize(12);
        h7dVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        h7dVar3.addView((View) imageView, zdf.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        bi9 bi9Var2 = new bi9(2131623962, cm.M(24.0f), cm.M(24.0f), true, null);
        this.v4 = bi9Var2;
        imageView.setAnimation(bi9Var2);
        h7dVar3.setOnClickListener(new eh5(this, (byte) 9));
        zh5Var.a(h7dVar3);
        h7d h7dVar4 = new h7d(launchActivity, 50.0f);
        this.p1 = h7dVar4;
        h7dVar4.setCheckable(true);
        h7dVar4.setTextSize(12);
        h7dVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        this.T1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        h7dVar4.addView(imageView2, zdf.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        h7dVar4.setOnClickListener(new eh5(this, (byte) 10));
        zh5Var.a(h7dVar4);
        zh5Var.a(h7dVar2);
        h7d h7dVar5 = new h7d(launchActivity, 50.0f);
        this.s1 = h7dVar5;
        h7dVar5.setTextSize(12);
        h7dVar5.c(2131230921, -1, j6c.t0(j6c.mh), 0.3f, false, on6.L0(2131742882), false, false);
        h7dVar5.setOnClickListener(new View.OnClickListener(this) {
            public final rk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                rk5 rk5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = rk5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            rk5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                rk5Var2.b2[0].d(1, false);
                                if (rk5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    ij5 ij5Var = new ij5(rk5Var2, launchActivity3, z2);
                                    rk5Var2.s2 = ij5Var;
                                    ij5Var.setBottomPadding(rk5Var2.b.getPaddingBottom());
                                    rk5Var2.c.addView(rk5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            rk5Var2.G1(true, false);
                            rk5Var2.F1(false);
                            rk5Var2.S2.B();
                            rk5Var2.x0(true);
                            rk5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        mi5 mi5Var = rk5Var2.S3;
                        rz3 rz3Var = mi5Var.l0;
                        if (mi5Var.k0) {
                            cm.r(rz3Var);
                        }
                        cm.g3(rz3Var, 3000L);
                        mi5Var.k0 = true;
                        bg2 bg2Var2 = rk5Var2.S2;
                        if (bg2Var2 != null && !bg2Var2.k()) {
                            rk5Var2.z1();
                            rk5.g1(launchActivity3, new gh5(rk5Var2, (byte) 5), false, false);
                            return;
                        }
                        rk5Var2.dismiss();
                        return;
                }
            }
        });
        h7d h7dVar6 = new h7d(launchActivity, 50.0f);
        this.t1 = h7dVar6;
        h7dVar6.setCheckable(true);
        h7dVar6.b(true, false);
        h7dVar6.setTextSize(12);
        h7dVar6.c(2131231192, -1, 0, 1.0f, true, on6.L0(2131742812), false, false);
        ai5 ai5Var = new ai5(this, launchActivity);
        this.v1 = ai5Var;
        ai5Var.setAnimation(bi9Var);
        ai5Var.setScaleType(ImageView.ScaleType.CENTER);
        h7d h7dVar7 = new h7d(launchActivity, 50.0f);
        this.u1 = h7dVar7;
        h7dVar7.setDrawBackground(false);
        h7dVar7.setTextSize(12);
        h7dVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        h7dVar7.addView(ai5Var, zdf.e(50, 50, 49));
        zh5Var.a(h7dVar7);
        h7dVar7.setOnClickListener(new ci5(this));
        zh5Var.a(h7dVar6);
        zh5Var.a(h7dVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(cm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(j6c.t0(j6c.xh));
        kj5Var.setAlpha(0.0f);
        kj5Var.getBackButton().setScaleX(0.9f);
        kj5Var.getBackButton().setScaleY(0.9f);
        kj5Var.getBackButton().setTranslationX(-cm.M(14.0f));
        kj5Var.getTitleTextView().setTranslationY(cm.M(23.0f));
        kj5Var.getSubtitleTextView().setTranslationY(cm.M(20.0f));
        kj5Var.getAdditionalSubtitleTextView().setTranslationY(cm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, j6c.t0(i));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231252);
        t7Var.setContentDescription(on6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new hh5(this, (byte) 5));
        int i7 = j6c.Rg;
        m7c.Q(t7Var, j6c.b0(j6c.t0(i7), 6), null, m7c.M(i7));
        t7Var.setOnClickListener(new eh5(this, (byte) 11));
        t7Var.O(j6c.t0(i), false);
        t7Var.O(j6c.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, j6c.t0(i));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232443);
        t7Var2.setContentDescription(on6.L0(2131754803));
        m7c.Q(t7Var2, j6c.b0(j6c.t0(i7), 6), null, m7c.M(i7));
        t7Var2.setOnClickListener(new eh5(this, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, j6c.t0(i));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232366);
        t7Var3.setContentDescription(on6.L0(2131754803));
        m7c.Q(t7Var3, j6c.b0(j6c.t0(i7), 6), null, m7c.M(i7));
        t7Var3.setOnClickListener(new eh5(this, (byte) 0));
        di5 di5Var = new di5(this, launchActivity, launchActivity);
        this.W2 = di5Var;
        ?? view = new View(launchActivity);
        this.F1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        gi5 gi5Var = new gi5(this, getContext());
        this.X2 = gi5Var;
        m7c.X(gi5Var, i, this.K0);
        gi5Var.setTextSize(1, 11.0f);
        gi5Var.setText(on6.L0(2131742992));
        gi5Var.setMaxLines(1);
        gi5Var.setGravity(17);
        gi5Var.setTypeface(cm.o());
        gi5Var.setPadding(cm.M(8.0f), cm.M(0.0f), cm.M(8.0f), cm.M(0.0f));
        if (!d1()) {
            gi5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(di5Var, zdf.l(1.0f, 0, -2));
        linearLayout.addView(gi5Var, zdf.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView((View) view, zdf.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, zdf.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(kj5Var, zdf.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, zdf.o(48, 48));
        linearLayout2.addView(t7Var2, zdf.o(48, 48));
        linearLayout2.addView(t7Var, zdf.o(48, 48));
        this.b.addView(linearLayout2, zdf.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        this.Y1 = view2;
        view2.setAlpha(0.0f);
        m7c.h(j6c.P5, null, view2);
        this.b.addView(view2, zdf.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            this.b2[i8] = new hi5(this, launchActivity);
            this.b2[i8].setAdditionalTranslationY(cm.M(10.0f));
            this.b2[i8].setTranslationZ(cm.M(5.0f));
            this.b.addView(this.b2[i8], zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        this.c2 = l5Var;
        l5Var.setTag(2131296439, 240);
        this.a3.h(l5Var, cm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i9 = j6c.Ng;
        m7c.Q(l5Var, j6c.V(j6c.t0(i9), 6, 6), null, m7c.M(i9));
        t7 t7Var4 = this.a3;
        c8 d = t7Var4.d(1, 0, null, on6.L0(2131742919), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, on6.L0(2131742872), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i10 = j6c.fh;
        d.setCheckColor(i10);
        d.d(j6c.t0(i10), j6c.t0(i10));
        d2.setCheckColor(i10);
        d2.d(j6c.t0(i10), j6c.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(j6c.t0(j6c.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, on6.L0(2131742917), 10, true, 2131232444);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, on6.L0(2131742800), 11, true, 2131232275);
        this.g3 = f2;
        f2.setItemHeight(56);
        sk6 sk6Var = new sk6(rk6.a());
        this.i3 = sk6Var;
        c8 f3 = this.a3.f(sk6Var, on6.L0(2131744836), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232374);
        f3.setSubtext(on6.L0(rk6.a() ? 2131744834 : 2131744835));
        f3.getRightIcon().setBackground(j6c.b0(j6c.t0(i9), 1));
        int i11 = (on6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = on6.a0;
        rightIcon.setLayoutParams(zdf.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(lq2.f(0.3f, j6c.t0(j6c.Pg), -16777216));
        boolean z3 = on6.a0;
        FrameLayout.LayoutParams d3 = zdf.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = on6.a0 ? cm.M(60.0f) : 0;
                layoutParams.rightMargin = on6.a0 ? 0 : cm.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(on6.L0(2131744807));
        this.h3.getRightIcon().setOnClickListener(new eh5(this, (byte) 1));
        TextView b = this.a3.b(lq2.f(0.3f, j6c.t0(j6c.Pg), -16777216));
        this.u3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, on6.L0(dg2.W(this.R2) ? 2131743003 : 2131742902), 6, true, 2131232130);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, on6.L0(2131742903), 7, false, 2131232290);
        this.l3 = f5;
        c8 e = this.a3.e(3, 2131232217, on6.L0(2131742855));
        this.d3 = e;
        nk5 nk5Var = new nk5();
        this.V2 = nk5Var;
        c8 e2 = this.a3.e(9, 2131232366, on6.L0(2131742954));
        this.n3 = e2;
        c8 f6 = this.a3.f(nk5Var, on6.L0(2131742866), 5, true, 0);
        this.m3 = f6;
        nk5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, 2131231907, on6.L0(2131743002));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, 2131230781, on6.L0(2131743004));
        this.s3 = e4;
        c8 e5 = this.a3.e(4, 2131232101, on6.L0(b1() ? 2131742897 : dg2.W(this.R2) ? 2131742999 : 2131742898));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(j6c.t0(j6c.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i13 = j6c.Qg;
        e3.d(j6c.t0(i13), j6c.t0(i13));
        e4.d(j6c.t0(i13), j6c.t0(i13));
        this.f3.d(j6c.t0(i13), j6c.t0(i13));
        this.g3.d(j6c.t0(i13), j6c.t0(i13));
        u1(this.h3, j6c.t0(i13));
        int i14 = j6c.eh;
        e5.d(j6c.t0(i14), j6c.t0(i14));
        e.d(j6c.t0(i13), j6c.t0(i13));
        f4.d(j6c.t0(i13), j6c.t0(i13));
        f5.d(j6c.t0(i13), j6c.t0(i13));
        f6.d(j6c.t0(i13), j6c.t0(i13));
        e2.d(j6c.t0(i13), j6c.t0(i13));
        if (this.S2 != null) {
            Y0();
        }
        if (b1()) {
            this.h2 = new fk5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        I1(false);
        this.G1.getTitleTextView().setOnClickListener(new eh5(this, (byte) 2));
        ii5 ii5Var = new ii5(this, launchActivity);
        this.d4 = ii5Var;
        ji5 ji5Var = new ji5(this);
        this.C4 = ji5Var;
        ii5Var.setClipToPadding(false);
        ji5Var.C = false;
        ji5Var.o = i83.f;
        ji5Var.d = (short) 350;
        ji5Var.c = (short) 350;
        ji5Var.e = (short) 350;
        ii5Var.setItemAnimator(ji5Var);
        ii5Var.setOnScrollListener(new ki5(this));
        ii5Var.setClipChildren(false);
        ug6 ug6Var = new ug6();
        ug6Var.i1(0);
        ii5Var.setLayoutManager(ug6Var);
        xk5 xk5Var = new xk5(bg2Var, this.a, this);
        this.g4 = xk5Var;
        ii5Var.setAdapter(xk5Var);
        xk5Var.F(ii5Var, false);
        ii5Var.setOnItemClickListener(new pm9(this) {
            public final rk5 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i62, View view5) {
                byte b2 = r2;
                rk5 rk5Var2 = this.b;
                switch (b2) {
                    case 0:
                        wk5 wk5Var = (wk5) view5;
                        if (wk5Var.getVideoParticipant() == null) {
                            rk5Var2.Q0(new cg2(wk5Var.getParticipant(), false));
                            return;
                        } else {
                            rk5Var2.Q0(wk5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        yk5 yk5Var = (yk5) view5;
                        if (yk5Var.getParticipant() != null) {
                            rk5Var2.Q0(yk5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        ii5Var.setOnItemLongClickListener(new hh5(this, (byte) 0));
        ii5Var.setVisibility(8);
        ii5Var.i(new Object());
        mi5 mi5Var = new mi5(this, launchActivity, this.I1, ii5Var, this.Q3, this.S2, this);
        this.S3 = mi5Var;
        mi5Var.setClipChildren(false);
        xk5Var.E(this.Q3, mi5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, mi5Var);
        }
        ni5 ni5Var = new ni5(this, launchActivity);
        this.s4 = ni5Var;
        oi5 oi5Var = new oi5(this, launchActivity, this.G1, this.I1, ni5Var);
        this.k1 = oi5Var;
        oi5Var.setImagesLayerNum(Integer.MAX_VALUE);
        oi5Var.setInvalidateWithParent(true);
        ni5Var.setProfileGalleryView(oi5Var);
        qi5 qi5Var = new qi5(this, launchActivity);
        this.r4 = qi5Var;
        qi5Var.setVisibility(8);
        oi5Var.setVisibility(0);
        oi5Var.b(new ri5(this));
        si5 si5Var = new si5(this, launchActivity);
        this.T3 = si5Var;
        this.b.addView(mi5Var);
        mi5Var.addView(ii5Var, zdf.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        this.y4 = view5;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        this.b.addView(view5, zdf.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        this.z4 = view6;
        view6.setBackgroundColor(this.B4[0]);
        this.b.addView(view6, zdf.e(-1, 0, 83));
        ll5 ll5Var = new ll5(launchActivity);
        this.U1 = ll5Var;
        ll5Var.setDelegate(new ti5(this));
        ll5Var.setClickCellDelegate(new ui5(this));
        bg2 bg2Var2 = this.S2;
        if (bg2Var2 != null) {
            ll5Var.J0(this.m1.a, bg2Var2.h(false));
        }
        this.b.addView(ll5Var, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        uk6 uk6Var = new uk6(launchActivity);
        this.j3 = uk6Var;
        uk6Var.setOnContentHeightChanged(new gh5(this, (byte) 1));
        this.b.addView(uk6Var, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new rk6(new vi5(this));
        ko koVar = new ko(launchActivity, false, true, true);
        this.E1 = koVar;
        koVar.setGravity(17);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setTextColor(-1);
        koVar.b(0.4f, 320L, i83.h);
        koVar.setTypeface(cm.o());
        this.b.addView(this.n1);
        wi5 wi5Var = new wi5(this, launchActivity, this.D1, LaunchActivity.Q(), this.K0);
        this.z1 = wi5Var;
        wi5Var.N = true;
        wi5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        wi5Var.getEditText().setLinkTextColor(-11683585);
        wi5Var.setHint(on6.L0(2131743450));
        wi5Var.getEditText().addTextChangedListener(new xi5(this));
        wi5Var.v();
        yi5 yi5Var = new yi5(this, launchActivity);
        this.y1 = yi5Var;
        this.b.addView(yi5Var, zdf.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        this.x1 = frameLayout;
        frameLayout.addView(wi5Var, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(koVar, zdf.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        koVar.setTranslationY(-cm.M(20.0f));
        this.b.addView((View) frameLayout, zdf.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        this.B1 = imageView3;
        int i15 = j6c.c6;
        m7c.R(imageView3, j6c.c0(O(i15), 1, -1), null, m7c.M(i15), this.K0);
        int i16 = j6c.Z6;
        f6c f6cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView3, i16, f6cVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new eh5(this, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        this.A1 = imageView4;
        m7c.R(imageView4, j6c.c0(O(i15), 1, -1), null, m7c.M(i15), this.K0);
        m7c.s(imageView4, j6c.p6, this.K0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231468);
        imageView4.setOnClickListener(new eh5(this, (byte) 4));
        frameLayout.addView(imageView3, zdf.e(48, 48, 85));
        frameLayout.addView(imageView4, zdf.e(48, 48, 85));
        this.b.addView(si5Var);
        qi5Var.addView(oi5Var, zdf.c(-1.0f, -1));
        qi5Var.addView(ni5Var, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(qi5Var, zdf.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        x0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (dg2.T(this.R2) && (chat2 = this.R2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, zdf.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            s48 s48Var = new s48(launchActivity);
            s48Var.setTextColor(-1);
            s48Var.setSelectorColor(-9598483);
            s48Var.setTextOffset(cm.M(10.0f));
            s48Var.setItemCount(5);
            ?? s48Var2 = new s48(launchActivity);
            s48Var2.setItemCount(5);
            s48Var2.setTextColor(-1);
            s48Var2.setSelectorColor(-9598483);
            s48Var2.setTextOffset(-cm.M(10.0f));
            ?? s48Var3 = new s48(launchActivity);
            s48Var3.setItemCount(5);
            s48Var3.setTextColor(-1);
            s48Var3.setSelectorColor(-9598483);
            s48Var3.setTextOffset(-cm.M(34.0f));
            dj5 dj5Var = new dj5(launchActivity);
            this.L1 = dj5Var;
            dj5Var.setLines(1);
            dj5Var.setSingleLine(true);
            dj5Var.setEllipsize(TextUtils.TruncateAt.END);
            dj5Var.setGravity(17);
            dj5Var.setTextColor(-1);
            dj5Var.setTypeface(cm.o());
            dj5Var.setTextSize(1, 14.0f);
            this.b.addView(dj5Var, zdf.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            dj5Var.setOnClickListener(new ih5(this, s48Var, s48Var2, s48Var3, chat, k5Var, inputPeer2, (byte) 0));
            fj5 fj5Var = new fj5(launchActivity2, s48Var, s48Var2, s48Var3);
            this.J1 = fj5Var;
            fj5Var.setWeightSum(1.0f);
            fj5Var.setOrientation(0);
            this.b.addView(fj5Var, zdf.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            fj5Var.addView(s48Var, zdf.l(0.5f, 0, 270));
            s48Var.setMinValue(0);
            s48Var.setMaxValue(365);
            s48Var.setWrapSelectorWheel(false);
            s48Var.setFormatter(new po0(currentTimeMillis, calendar, i17, (byte) 1));
            ou ouVar = new ou(this, s48Var, (Object) s48Var2, (Object) s48Var3, (byte) 12);
            rk5Var = this;
            s48Var.setOnValueChangedListener(ouVar);
            s48Var2.setMinValue(0);
            s48Var2.setMaxValue(23);
            fj5Var.addView((View) s48Var2, zdf.l(0.2f, 0, 270));
            s48Var2.setFormatter(new wd5((byte) 4));
            s48Var2.setOnValueChangedListener(ouVar);
            s48Var3.setMinValue(0);
            s48Var3.setMaxValue(59);
            s48Var3.setValue(0);
            s48Var3.setFormatter(new wd5((byte) 5));
            fj5Var.addView((View) s48Var3, zdf.l(0.3f, 0, 270));
            s48Var3.setOnValueChangedListener(ouVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            s48Var.setValue(i18 != i19 ? 1 : 0);
            s48Var3.setValue(i20);
            s48Var2.setValue(i21);
            ek.g(dj5Var, textView, 0L, 604800L, 2, s48Var, s48Var2, s48Var3);
        } else {
            launchActivity2 = launchActivity;
            rk5Var = this;
        }
        gj5 gj5Var = new gj5(rk5Var, (ViewGroup) rk5Var.getWindow().getDecorView(), rk5Var.b);
        rk5Var.U3 = gj5Var;
        gj5Var.E = new hj5(rk5Var);
        oi5Var.setPinchToZoomHelper(gj5Var);
        rk5Var.q1.setOnClickListener(new View.OnClickListener(rk5Var) {
            public final rk5 b;

            {
                this.b = rk5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                rk5 rk5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = rk5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            rk5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                rk5Var2.b2[0].d(1, false);
                                if (rk5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    ij5 ij5Var = new ij5(rk5Var2, launchActivity3, z22);
                                    rk5Var2.s2 = ij5Var;
                                    ij5Var.setBottomPadding(rk5Var2.b.getPaddingBottom());
                                    rk5Var2.c.addView(rk5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            rk5Var2.G1(true, false);
                            rk5Var2.F1(false);
                            rk5Var2.S2.B();
                            rk5Var2.x0(true);
                            rk5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        mi5 mi5Var2 = rk5Var2.S3;
                        rz3 rz3Var = mi5Var2.l0;
                        if (mi5Var2.k0) {
                            cm.r(rz3Var);
                        }
                        cm.g3(rz3Var, 3000L);
                        mi5Var2.k0 = true;
                        bg2 bg2Var22 = rk5Var2.S2;
                        if (bg2Var22 != null && !bg2Var22.k()) {
                            rk5Var2.z1();
                            rk5.g1(launchActivity3, new gh5(rk5Var2, (byte) 5), false, false);
                            return;
                        }
                        rk5Var2.dismiss();
                        return;
                }
            }
        });
        rk5Var.E1(false);
        rk5Var.z1();
        rk5Var.F1(false);
        rk5Var.G1(false, false);
        rk5Var.p1(0.0f);
        rk5Var.H1();
        rk5Var.b.addView(new FrameLayout(launchActivity2), zdf.e(-1, 200, 87));
        rk5Var.t1.setOnClickListener(new eh5(rk5Var, (byte) 5));
        rk5Var.E0();
        nkf.a(rk5Var.q1);
        nkf.a(rk5Var.r1);
        nkf.a(rk5Var.o1);
        nkf.a(rk5Var.p1);
        nkf.a(rk5Var.u1);
        nkf.a(rk5Var.s1);
        nkf.a(rk5Var.t1);
        ViewGroup viewGroup2 = rk5Var.b;
        hh5 hh5Var = new hh5(rk5Var, (byte) 1);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(viewGroup2, hh5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        rk5 rk5Var;
        TLRPC.GroupCall groupCall;
        bg2 bg2Var;
        if (r5 == null && r7a.T0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (bg2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = bg2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !bg2Var.k()) {
                        if (r7a.T0 == null && launchActivity != null) {
                            r7a r7aVar = new r7a(launchActivity, k5Var, bg2Var, ep7.s1(k5Var.a).M0(Long.valueOf(bg2Var.c)));
                            r7a.T0 = r7aVar;
                            r7aVar.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = ep7.s1(k5Var.a).M0(Long.valueOf(bg2Var.c));
                    bg2Var.b(true);
                    rk5Var = new rk5(launchActivity, k5Var, bg2Var, M0, null, z, str);
                    r5 = rk5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                bg2 g1 = ep7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    rk5 rk5Var2 = new rk5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    r5 = rk5Var2;
                    rk5Var = rk5Var2;
                } else {
                    return;
                }
            }
            rk5Var.a2 = launchActivity2;
            cm.f3(new ur3((byte) 11));
        }
    }

    public static String R0(int i) {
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
                return on6.M0(2131743021, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return on6.M0(2131743019, null);
            } else {
                return on6.M0(2131743018, null);
            }
        }
        return on6.M0(2131743017, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return on6.a0(null, null, 2131743015, str);
            }
            return on6.M0(2131743016, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return on6.M0(2131743014, null);
            }
            return on6.M0(2131743013, null);
        } else {
            return on6.M0(2131743012, null);
        }
    }

    public static String W0() {
        String[] strArr = f34.h[(int) Math.floor(Math.random() * 8.0d)];
        return strArr[(int) Math.floor(Math.random() * strArr.length)];
    }

    public static boolean c1(int i) {
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
            return false;
        }
        return true;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        int M;
        int M2;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            bg2 bg2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && dg2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                ee eeVar = alertDialog$Builder.a;
                if (isConference) {
                    eeVar.V = on6.M0(2131742986, null);
                    eeVar.X = on6.M0(2131742987, null);
                } else if (dg2.W(chat)) {
                    eeVar.V = on6.M0(2131742989, null);
                    eeVar.X = on6.M0(2131742990, null);
                } else {
                    eeVar.V = on6.M0(2131742879, null);
                    eeVar.X = on6.M0(2131742880, null);
                }
                sharedInstance.getAccount();
                gk2[] gk2VarArr = new gk2[1];
                LinearLayout k = le9.k(context, 1);
                if (!sharedInstance.isConference() || (bg2Var != null && (groupCall = bg2Var.b) != null && groupCall.creator)) {
                    gk2 gk2Var = new gk2(context, 1);
                    gk2VarArr[0] = gk2Var;
                    gk2Var.setBackground(j6c.K0(false));
                    if (z) {
                        gk2VarArr[0].setTextColor(j6c.v0(null, j6c.d5, false));
                    } else {
                        gk2VarArr[0].setTextColor(j6c.v0(null, j6c.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) gk2VarArr[0].getCheckBoxView();
                        int i = j6c.ah;
                        int i2 = j6c.Yg;
                        int i3 = j6c.Wg;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    gk2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        gk2VarArr[0].e(on6.M0(2131742988, null), "", false, false, false);
                    } else if (dg2.W(chat)) {
                        gk2VarArr[0].e(on6.M0(2131742991, null), "", false, false, false);
                    } else {
                        gk2VarArr[0].e(on6.M0(2131742881, null), "", false, false, false);
                    }
                    gk2 gk2Var2 = gk2VarArr[0];
                    if (on6.a0) {
                        M = cm.M(16.0f);
                    } else {
                        M = cm.M(8.0f);
                    }
                    if (on6.a0) {
                        M2 = cm.M(8.0f);
                    } else {
                        M2 = cm.M(16.0f);
                    }
                    gk2Var2.setPadding(M, 0, M2, 0);
                    k.addView(gk2VarArr[0], zdf.o(-1, -2));
                    gk2VarArr[0].setOnClickListener(new ef(gk2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(k);
                eeVar.M = j6c.Yg;
                alertDialog$Builder.j(on6.M0(2131742882, null), new yp1(bg2Var, gk2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                if (z) {
                    eeVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        eeVar.getWindow().setType(2038);
                    } else {
                        eeVar.getWindow().setType(2003);
                    }
                    eeVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    eeVar.k(j6c.v0(null, j6c.dh, false));
                }
                eeVar.show();
                if (!z) {
                    TextView textView = (TextView) eeVar.d(-1);
                    if (textView != null) {
                        m7c.X(textView, j6c.eh, null);
                    }
                    eeVar.p(j6c.v0(null, j6c.Qg, false));
                    return;
                }
                return;
            }
            l1(bg2Var, false, selfId, runnable);
        }
    }

    public static void l1(bg2 bg2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (bg2Var != null) {
            ArrayList arrayList = bg2Var.f;
            ArrayList arrayList2 = bg2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(j);
            if (groupCallParticipant != null) {
                bg2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                bg2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (ug7.C1(((cg2) arrayList.get(i)).a.peer) == ug7.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = bg2Var.b;
                groupCall.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList2.get(i2);
                groupCallParticipant2.lastActiveDate = groupCallParticipant2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        v18.e().k(v18.w2, new Object[0]);
    }

    public static void u1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override
    public final boolean A() {
        return !this.S3.b;
    }

    public final int A0() {
        zj5 zj5Var = this.I1;
        int childCount = zj5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zj5Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.A1():void");
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            bg2 bg2Var = this.S2;
            if (bg2Var != null && (groupCall = bg2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return dg2.w(14, this.R2);
    }

    public final void B1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        bg2 bg2Var;
        if (this.k3 != null) {
            int i = 0;
            if (rk6.a() && (bg2Var = this.S2) != null && !bg2Var.k() && r5 == this) {
                z = true;
            } else {
                z = false;
            }
            rk6 rk6Var = this.k3;
            if (z) {
                if (!rk6Var.d) {
                    final rk6 rk6Var2 = this.k3;
                    Context context = getContext();
                    int i2 = this.m1.a;
                    TLRPC.Chat chat = this.R2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!rk6Var2.d) {
                        rk6Var2.d = true;
                        final re3 l0 = DictationAsr.l0(ts3.f(context, i2, j));
                        boolean C = DictationAsr.C();
                        rk6Var2.c = C;
                        if (C) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.H()) {
                                yr3[] a0 = DictationAsr.a0();
                                int length = a0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        yr3 yr3Var = a0[i3];
                                        if (DictationAsr.D(yr3Var) && DictationAsr.L(yr3Var)) {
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
                        sb.append(l0);
                        if (rk6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        le9.s(str, sb);
                        DictationAsr.C0((yr3) l0.b, false, new zr3() {
                            @Override
                            public final void a(boolean z3) {
                                rk6 rk6Var3 = rk6.this;
                                re3 re3Var = l0;
                                if (!rk6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    rk6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new xb6(rk6Var3, re3Var, (byte) 16), "LiveCaptions");
                                rk6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (rk6Var.d) {
                rk6 rk6Var3 = this.k3;
                if (rk6Var3.d) {
                    rk6Var3.d = false;
                    Thread thread = rk6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        rk6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                uk6 uk6Var = this.j3;
                uk6Var.getClass();
                ArrayList arrayList = new ArrayList(uk6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tk6 tk6Var = (tk6) obj;
                    uk6Var.a.remove(tk6Var);
                    uk6Var.removeView(tk6Var);
                }
            }
        }
    }

    @Override
    public final void C() {
        LaunchActivity launchActivity;
        bg2 bg2Var;
        bg2 bg2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        mi5 mi5Var = this.S3;
        if (mi5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((rl5) arrayList2.get(i)).f();
                mi5Var.removeView((View) arrayList2.get(i));
                ((rl5) arrayList2.get(i)).e();
                ((rl5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (mi5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(mi5Var);
            }
        }
        rk6 rk6Var = this.k3;
        if (rk6Var.d) {
            rk6Var.d = false;
            Thread thread = rk6Var.e;
            if (thread != null) {
                thread.interrupt();
                rk6Var.e = null;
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
        yl5.k(getContext());
        bg2 bg2Var3 = this.S2;
        if (bg2Var3 != null) {
            ArrayList arrayList3 = bg2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            bg2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.n2 && (launchActivity = this.a2) != null && !launchActivity.isFinishing() && (bg2Var = this.S2) != null) {
            LaunchActivity launchActivity2 = this.a2;
            k5 k5Var = this.m1;
            long j = bg2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (bg2Var2 = sharedInstance.groupCall) != null && (groupCall = bg2Var2.b) != null && groupCall.id == j) {
                N0(launchActivity2, k5Var, null, null, false, null);
            } else {
                v18.e().a(new qj5(j, launchActivity2, k5Var), v18.w2);
            }
        }
    }

    public final void C0() {
        if (this.J3) {
            this.J3 = false;
            cm.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void C1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.C1(int, boolean):void");
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.D0():void");
    }

    public final void D1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        bg2 bg2Var = this.S2;
        int i = currentTime - bg2Var.b.record_start_date;
        boolean z = bg2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(cm.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void E0() {
        this.x1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom());
        this.y1.invalidate();
        K0();
        J0();
        H0();
        I0();
        L0();
        this.n1.setAlpha(1.0f - this.n5.e);
        F0();
        G0();
    }

    public final void E1(boolean z) {
        float interpolation;
        float f;
        fj5 fj5Var = this.J1;
        if ((fj5Var == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (fj5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            ei5 ei5Var = this.n4;
            cm.r(ei5Var);
            ei5Var.run();
            bg2 bg2Var = this.S2;
            zj5 zj5Var = this.I1;
            if (bg2Var != null && !bg2Var.k()) {
                zj5Var.setVisibility(0);
            } else {
                zj5Var.setVisibility(4);
            }
            boolean W = dg2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(on6.M0(2131743006, null));
            } else {
                c8Var.setText(on6.M0(2131742913, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (i83.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            i83 i83Var = i83.f;
            this.O2 = i83Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * i83Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        fj5Var.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        yj5 yj5Var = this.N1;
        yj5Var.setAlpha(f);
        yj5Var.setScaleX(interpolation);
        yj5Var.setScaleY(interpolation);
        dj5 dj5Var = this.L1;
        dj5Var.setScaleX(f3);
        dj5Var.setScaleY(f3);
        dj5Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != fj5Var.getVisibility()) {
            fj5Var.setVisibility(i);
            dj5Var.setVisibility(i);
        }
    }

    public final void F0() {
        int i;
        float f = this.v3.b.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        zi5 zi5Var = this.x1;
        zi5Var.setAlpha(f);
        yi5 yi5Var = this.y1;
        yi5Var.setAlpha(f);
        if (zi5Var.getVisibility() != i) {
            zi5Var.setVisibility(i);
            yi5Var.setVisibility(i);
            if (i == 8) {
                wi5 wi5Var = this.z1;
                if (wi5Var.isFocused()) {
                    wi5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        h7d h7dVar = this.r1;
        if (h7dVar != null && h7dVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            zh5 zh5Var = this.n1;
            boolean z5 = false;
            if (sharedInstance == null) {
                h7dVar.c(2131232449, -1, 0, 0.3f, true, on6.M0(2131742955, null), false, z);
                if (!dg2.t0(this.R2) && (!dg2.N(this.R2) || !dg2.w(3, this.R2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                sk5 sk5Var = (sk5) zh5Var.c.get(h7dVar);
                if (sk5Var != null) {
                    sk5Var.d.a(z4, z);
                    h7dVar.setEnabled(z4);
                }
                h7dVar.b(true, false);
                return;
            }
            sk5 sk5Var2 = (sk5) zh5Var.c.get(h7dVar);
            if (sk5Var2 != null) {
                sk5Var2.d.a(true, z);
                h7dVar.setEnabled(true);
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
                h7dVar.c(2131230919, -1, 0, 0.1f, true, on6.M0(2131743021, null), false, z);
            } else if (z3) {
                h7dVar.c(2131230927, -1, 0, 0.3f, true, on6.M0(2131742757, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                h7dVar.c(2131230922, -1, 0, 0.1f, true, on6.M0(2131743019, null), false, z);
            } else {
                h7dVar.c(2131230927, -1, 0, 0.1f, true, on6.M0(2131742757, null), false, z);
            }
            h7dVar.b(z3, z);
            T0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.S1 != i) {
                this.S1 = i;
                cm.O3(this.T1, i);
            }
            h7d h7dVar2 = this.p1;
            if (h7dVar2.getVisibility() == 0) {
                h7dVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                h7dVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        hk9 hk9Var = this.C1;
        if (hk9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            hk9Var.setAlpha(f);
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
            hk9 hk9Var2 = this.C1;
            if (!hk9Var2.R0 && f == 1.0f) {
                hk9Var2.R0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = u5;
        zh5 zh5Var = this.n1;
        if (z) {
            zh5Var.setTranslationX(0.0f);
            zh5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            zh5Var.setTranslationX(fo0Var.e * cm.M(94.0f));
            zh5Var.setTranslationY(0.0f);
            return;
        }
        zh5Var.setTranslationX(0.0f);
        zh5Var.setTranslationY(fo0Var.e * cm.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        kj5 kj5Var = this.G1;
        if (kj5Var != null && this.S2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
                long j = this.S2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.P.f(j);
                if (!groupCallParticipant.self) {
                    mi5 mi5Var = this.S3;
                    mi5Var.getClass();
                    if (mi5Var.x.get(ug7.C1(groupCallParticipant.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                        long C1 = ug7.C1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = ep7.s1(i4).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = ep7.s1(i4).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(muc.k(user, true), new wqc(cm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new wqc(cm.o()), 0);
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
                String J0 = on6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                kj5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            t3b subtitleTextView = kj5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(on6.G(this.S2.b.participants_count + ((!this.H1.P && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.l4) {
                this.l4 = z;
                kj5Var.invalidate();
                float f3 = 0.0f;
                kj5Var.getSubtitleTextView().setPivotX(0.0f);
                kj5Var.getSubtitleTextView().setPivotY(kj5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = kj5Var.getSubtitleTextView().animate();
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
                cm.U3(kj5Var.getAdditionalSubtitleTextView(), this.l4);
            }
        }
    }

    public final void I0() {
        boolean z = u5;
        ii5 ii5Var = this.d4;
        if (z) {
            ii5Var.setTranslationX(0.0f);
            ii5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            ii5Var.setTranslationX(fo0Var.e * cm.M(94.0f));
            ii5Var.setTranslationY(0.0f);
            return;
        }
        ii5Var.setTranslationX(0.0f);
        ii5Var.setTranslationY(fo0Var.e * cm.M(94.0f));
    }

    public final void I1(boolean z) {
        bg2 bg2Var = this.S2;
        di5 di5Var = this.W2;
        if (bg2Var == null) {
            if (dg2.W(this.R2)) {
                di5Var.b(on6.M0(2131742980, null), z);
                return;
            } else {
                di5Var.b(on6.M0(2131742859, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(bg2Var.b.title);
        kj5 kj5Var = this.G1;
        if (!isEmpty) {
            if (!this.S2.b.title.equals(kj5Var.getTitle())) {
                bg2 bg2Var2 = this.S2;
                kj5 kj5Var2 = this.G1;
                if (z) {
                    kj5Var2.Q(bg2Var2.b.title, true, 180L, null);
                    kj5Var.getTitleTextView().setOnClickListener(new eh5(this, (byte) 7));
                } else {
                    kj5Var2.setTitle(bg2Var2.b.title);
                }
                di5Var.b(this.S2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.R2;
            if (chat != null && !chat.title.equals(kj5Var.getTitle())) {
                TLRPC.Chat chat2 = this.R2;
                kj5 kj5Var3 = this.G1;
                if (z) {
                    kj5Var3.Q(chat2.title, true, 180L, null);
                    kj5Var.getTitleTextView().setOnClickListener(new eh5(this, (byte) 8));
                } else {
                    kj5Var3.setTitle(chat2.title);
                }
                if (dg2.W(this.R2)) {
                    if (d1()) {
                        di5Var.b(this.R2.title, z);
                    } else {
                        di5Var.b(on6.M0(2131742965, null), z);
                    }
                } else {
                    di5Var.b(on6.M0(2131742824, null), z);
                }
            } else if (this.R2 == null) {
                kj5Var.setTitle(on6.M0(2131751782, null));
                di5Var.b(on6.M0(2131751782, null), z);
            }
        }
        t3b titleTextView = kj5Var.getTitleTextView();
        if (this.S2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new ok5(titleTextView));
                TextView textView = di5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ok5(textView), (Drawable) null);
                TextView nextTextView = di5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ok5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            di5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            di5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.p5.f;
        kod kodVar = this.v3;
        float f2 = -((kodVar.d() - this.b.getPaddingBottom()) + f + (cm.M(68.0f) * this.o5.e) + cm.M(10.0f));
        if (u5) {
            M = (1.0f - this.q5.e) * cm.M(-91.0f);
        } else if (t5) {
            M = 0.0f;
        } else {
            M = ((this.n5.e * cm.M(94.0f)) - (cm.M(104.0f) * this.S3.c)) - cm.M(91.0f);
        }
        float U1 = cm.U1(M, f2, kodVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + U1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - cm.M(250.0f));
        uk6 uk6Var = this.j3;
        if (uk6Var != null) {
            i = uk6Var.getContentHeight();
            uk6Var.setTranslationY(U1);
        } else {
            i = 0;
        }
        float f3 = i;
        ll5 ll5Var = this.U1;
        ll5Var.setTranslationY(U1 - f3);
        ll5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void J1() {
        float f;
        a41 a41Var;
        boolean z;
        if (this.H != null) {
            int M = cm.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.u0) - cm.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.H;
            kj5 kj5Var = this.G1;
            frameLayout.setTranslationY(cm.U1(((-frameLayout.getTop()) - this.H.getHeight()) + paddingTop + cm.M(10.0f), kj5Var.getY() + (-this.H.getTop()) + kj5Var.getHeight(), f));
            w41 w41Var = w41.x;
            if (w41Var != null && (a41Var = w41Var.e) != null && a41Var.getParent() != null && a41Var.getParent().getParent() == this.H) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                a41Var.setTop(z);
            }
        }
    }

    public final void K0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * cm.M(64.0f)));
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.n5.e;
            zh5 zh5Var = this.n1;
            zh5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            zh5Var.invalidate();
        }
        if (i == 3) {
            K0();
            J0();
            L0();
            G0();
            this.b.invalidate();
        }
        if (i == 4) {
            J0();
            this.y1.invalidate();
            this.z1.invalidate();
        }
        if (i == 5) {
            J0();
            this.b.invalidate();
        }
    }

    public final void L0() {
        boolean z;
        float f = this.o5.e;
        float U1 = cm.U1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(U1);
        imageView.setScaleY(cm.U1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float U12 = cm.U1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(U12);
        imageView2.setScaleY(cm.U1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void M0() {
        rl5 rl5Var = this.N4;
        if (rl5Var != null) {
            rl5Var.a.setRoundCorners(cm.M(8.0f));
            rl5 rl5Var2 = this.N4;
            rl5Var2.h = false;
            rl5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        fn5 fn5Var = this.L4;
        if (fn5Var != null && !this.P4 && fn5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        fn5 fn5Var2 = this.L4;
        if (fn5Var2 != null) {
            fn5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        wk5 wk5Var = this.O4;
        if (wk5Var != null) {
            wk5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override
    public final ArrayList N() {
        return new ArrayList();
    }

    public final void O0(boolean z) {
        if (!this.Q4 && this.X3) {
            if (z) {
                this.Q4 = true;
                n1(false, this.L4);
                return;
            }
            M0();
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
                x0(true);
            }
            D0();
        }
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = j6c.th;
            iArr[0] = j6c.v0(null, i2, false);
            iArr[1] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.uh, false), j6c.v0(null, j6c.ih, false));
            iArr[2] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.Tg, false), j6c.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = j6c.v0(null, j6c.sh, false);
            iArr[1] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.hh, false), j6c.v0(null, j6c.ih, false));
            iArr[2] = j6c.v0(null, j6c.gh, false);
        } else if (i == 1) {
            iArr[0] = j6c.v0(null, j6c.ph, false);
            iArr[1] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.kh, false), j6c.v0(null, j6c.lh, false));
            iArr[2] = j6c.v0(null, j6c.jh, false);
        } else if (c1(i)) {
            iArr[0] = j6c.v0(null, j6c.Th, false);
            iArr[1] = j6c.v0(null, j6c.Uh, false);
            iArr[2] = j6c.v0(null, j6c.Vh, false);
        } else {
            int i3 = j6c.th;
            iArr[0] = j6c.v0(null, i3, false);
            iArr[1] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.vh, false), j6c.v0(null, j6c.wh, false));
            iArr[2] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.Tg, false), j6c.v0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = lq2.f(0.5f, j6c.v0(null, j6c.Rh, false), j6c.v0(null, j6c.Th, false));
        } else if (i == 1) {
            iArr[3] = lq2.f(0.75f, j6c.v0(null, j6c.kh, false), lq2.f(0.5f, j6c.v0(null, j6c.oh, false), j6c.v0(null, j6c.qh, false)));
        } else {
            iArr[3] = lq2.f(0.5f, j6c.v0(null, j6c.sh, false), j6c.v0(null, j6c.rh, false));
        }
    }

    public final void Q0(cg2 cg2Var) {
        cg2 cg2Var2;
        if (cg2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            mi5 mi5Var = this.S3;
            if (mi5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            zj5 zj5Var = this.I1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    zj5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                ArrayList arrayList = new ArrayList();
                ym5 ym5Var = this.f4;
                ArrayList arrayList2 = this.Q3;
                ArrayList arrayList3 = this.R3;
                if (cg2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        rl5 rl5Var = (rl5) arrayList3.get(i2);
                        yk5 yk5Var = rl5Var.c;
                        if (yk5Var != null) {
                            yk5Var.setRenderer(null);
                            wk5 wk5Var = rl5Var.d;
                            if (wk5Var != null) {
                                wk5Var.setRenderer(null);
                            }
                            yk5 yk5Var2 = rl5Var.e;
                            if (yk5Var2 != null) {
                                yk5Var2.setRenderer(null);
                            }
                            arrayList.add(rl5Var.x);
                            rl5Var.b(false);
                            rl5Var.animate().alpha(0.0f).setListener(new jj5(this, rl5Var, (byte) 0));
                        }
                    }
                    this.E4 = false;
                    ym5Var.H(this.e4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        rl5 rl5Var2 = (rl5) arrayList3.get(i3);
                        if (rl5Var2.e != null && ((cg2Var2 = rl5Var2.x) == null || !cg2Var2.equals(cg2Var))) {
                            arrayList.add(rl5Var2.x);
                            rl5Var2.b(false);
                            wk5 wk5Var2 = rl5Var2.d;
                            if (wk5Var2 != null) {
                                wk5Var2.setRenderer(null);
                            }
                            yk5 yk5Var3 = rl5Var2.c;
                            if (yk5Var3 != null) {
                                yk5Var3.setRenderer(null);
                            }
                            rl5Var2.animate().alpha(0.0f).setListener(new jj5(this, rl5Var2, (byte) 1));
                        }
                    }
                    this.E4 = true;
                    ym5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        cm.f3(new dg5(this, arrayList, (byte) 1));
                    }
                }
                ViewTreeObserver viewTreeObserver = zj5Var.getViewTreeObserver();
                lr1 lr1Var = new lr1(this, cg2Var, !mi5Var.b);
                this.h4 = lr1Var;
                viewTreeObserver.addOnPreDrawListener(lr1Var);
                return;
            }
            if (onPreDrawListener != null) {
                zj5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            if (cg2Var != null) {
                ii5 ii5Var = this.d4;
                if (ii5Var.getVisibility() != 0) {
                    ii5Var.setVisibility(0);
                    xk5 xk5Var = this.g4;
                    xk5Var.G(ii5Var, false);
                    this.k2 = true;
                    if (!mi5Var.b) {
                        ArrayList arrayList4 = xk5Var.e;
                        ug6 ug6Var = (ug6) ii5Var.getLayoutManager();
                        if (ug6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((cg2) arrayList4.get(i)).equals(cg2Var)) {
                                    ug6Var.g1(i, cm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = zj5Var.getViewTreeObserver();
                    y yVar = new y(this, cg2Var, (byte) 3);
                    this.h4 = yVar;
                    viewTreeObserver2.addOnPreDrawListener(yVar);
                    return;
                }
                mi5Var.h(cg2Var);
                cm.Y3(ii5Var);
            } else if (zj5Var.getVisibility() != 0) {
                zj5Var.setVisibility(0);
                x0(false);
                this.k2 = true;
                ViewTreeObserver viewTreeObserver3 = zj5Var.getViewTreeObserver();
                oj5 oj5Var = new oj5(this, (byte) 0);
                this.h4 = oj5Var;
                viewTreeObserver3.addOnPreDrawListener(oj5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = zj5Var.getViewTreeObserver();
                oj5 oj5Var2 = new oj5(this, (byte) 1);
                this.h4 = oj5Var2;
                viewTreeObserver4.addOnPreDrawListener(oj5Var2);
            }
        }
    }

    public final int T0() {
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

    public final long U0() {
        TLRPC.Chat chat = this.R2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void V0(boolean z) {
        boolean z2;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !dg2.t0(M0)) {
            TLRPC.ChatFull N0 = ep7.s1(i2).N0(U0());
            String K = dg2.K(this.R2, false);
            if (!TextUtils.isEmpty(K)) {
                str = ny6.o(ep7.s1(i2).S2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = ep7.l1(this.R2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new el1(this, N0, z, (byte) 4));
                return;
            }
            j1(null, str, true, z);
        } else if (this.S2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                bg2 bg2Var = this.S2;
                exportgroupcallinvite.call = bg2Var.h(bg2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new mh5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!u5) {
            mi5 mi5Var = this.S3;
            if (mi5Var.b) {
                return mi5Var.getUndoView();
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

    public final void Y0() {
        VoIPService sharedInstance;
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (!this.m2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.m2 = true;
            this.w2.addAll(this.S2.g);
            this.x2.addAll(this.i2);
            this.y2.addAll(this.S2.j);
            this.z2.addAll(this.S2.m);
            this.A2.addAll(this.S2.l);
            this.L3 = sharedInstance.getCallState();
            bg2 bg2Var = this.S2;
            if (bg2Var == null) {
                bg2 bg2Var2 = sharedInstance.groupCall;
                this.S2 = bg2Var2;
                this.g4.c = bg2Var2;
                this.S3.setGroupCall(bg2Var2);
                bg2Var = this.S2;
                this.f4.c = bg2Var;
            }
            ll5 ll5Var = this.U1;
            if (ll5Var != null) {
                ll5Var.J0(this.m1.a, bg2Var.h(false));
            }
            this.G1.setTitleRightMargin(cm.M(48.0f) << 1);
            ArrayList arrayList = this.S2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            yj5 yj5Var = this.N1;
            if (yj5Var != null && yj5Var.getVisibility() == 0) {
                this.s1.c(2131230921, -1, j6c.v0(null, j6c.mh, false), 0.3f, false, on6.M0(2131742882, null), false, true);
                F1(true);
                if (dg2.W(this.R2)) {
                    i = 2131742999;
                } else {
                    i = 2131742898;
                }
                this.q3.setText(on6.M0(i, null));
                zj5 zj5Var = this.I1;
                zj5Var.setVisibility(0);
                t7 t7Var = this.b3;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(zj5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(zj5Var, View.TRANSLATION_Y, cm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(yj5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(yj5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(yj5Var, property, 0.0f);
                t3b t3bVar = this.M1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(t3bVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(t3bVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(t3bVar, property, 0.0f);
                t3b t3bVar2 = this.O1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(t3bVar2, property2, 0.0f), ObjectAnimator.ofFloat(t3bVar2, property3, 0.0f), ObjectAnimator.ofFloat(t3bVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(i83.g);
                animatorSet.addListener(new pj5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.S2 != null) {
            k5 k5Var = this.m1;
            TLRPC.User X1 = ep7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                ee[] eeVarArr = {new ee(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                bg2 bg2Var = this.S2;
                invitetogroupcall.call = bg2Var.h(bg2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new qh5(this, j, eeVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    cm.g3(new rh5(this, eeVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        float f;
        int M = cm.M(74.0f);
        float f2 = this.r2 - M;
        if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - cm.M(14.0f)));
        } else {
            f = 0.0f;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            return true;
        }
        return false;
    }

    public final boolean d1() {
        bg2 bg2Var = this.S2;
        if (bg2Var != null && bg2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        int i3;
        int i4;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        int i5;
        int i6;
        String M0;
        cg2 cg2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = v18.x2;
        zj5 zj5Var = this.I1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            bg2 bg2Var = this.S2;
            if (bg2Var != null && bg2Var.b.id == l.longValue()) {
                bg2 bg2Var2 = this.S2;
                if (bg2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.l2 > 0L ? 1 : (this.l2 == 0L ? 0 : -1));
                k5 k5Var = this.m1;
                if (i9 == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !bg2Var2.k())) {
                    try {
                        Intent intent = new Intent(this.a2, VoIPService.class);
                        intent.putExtra("chat_id", U0());
                        intent.putExtra("createGroupCall", false);
                        intent.putExtra("hasFewPeers", this.T2);
                        intent.putExtra("peerChannelId", this.Q2.channel_id);
                        intent.putExtra("peerChatId", this.Q2.chat_id);
                        intent.putExtra("peerUserId", this.Q2.user_id);
                        intent.putExtra("hash", this.U2);
                        intent.putExtra("peerAccessHash", this.Q2.access_hash);
                        intent.putExtra("is_outgoing", true);
                        intent.putExtra("start_incall_activity", false);
                        intent.putExtra("account", k5Var.a);
                        intent.putExtra("scheduleDate", this.b4);
                        this.a2.startService(intent);
                    } catch (Throwable th) {
                        pj4.g(th, true);
                    }
                    this.l2 = SystemClock.elapsedRealtime();
                    cm.g3(new gh5(this, (byte) 3), 3000L);
                }
                if (d1() && !this.S2.k()) {
                    if (!this.n2) {
                        this.n2 = true;
                        dismiss();
                        return;
                    }
                    return;
                }
                if (!this.m2 && VoIPService.getSharedInstance() != null) {
                    this.S2.b(false);
                    Y0();
                    VoIPService.getSharedInstance().playConnectedSound();
                }
                z1();
                int childCount = zj5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = zj5Var.getChildAt(i10);
                    if (childAt instanceof fn5) {
                        ((fn5) childAt).a(true, false);
                    }
                }
                if (this.L4 != null) {
                    this.k2 = true;
                } else {
                    x0(true);
                }
                H1();
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.y3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                G1(true, booleanValue);
                I1(true);
                if (z && ((b = this.y3) == 1 || b == 0)) {
                    X0().j(38, 0L, null);
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().playAllowTalkSound();
                    }
                }
                if (objArr.length >= 4) {
                    Long l2 = (Long) objArr[3];
                    long longValue = l2.longValue();
                    if (longValue != 0) {
                        if (!b1() || (sharedInstance = VoIPService.getSharedInstance()) == null || longValue != sharedInstance.convertingFromCallWithUserId) {
                            try {
                                ArrayList arrayList = ep7.s1(k5Var.a).y;
                                if (arrayList != null) {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size) {
                                            break;
                                        }
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        if (((TLRPC.Dialog) obj).id == longValue) {
                                            i8 = 1;
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (gl3.D(longValue)) {
                                TLRPC.User X1 = ep7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.S2.b.participants_count < 250 || muc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.R2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = ep7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.S2.b.participants_count < 250 || !dg2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.R2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == v18.z2) {
            mi5 mi5Var = this.S3;
            if (mi5Var.b && this.S2 != null) {
                boolean c = mi5Var.c();
                bg2 bg2Var3 = this.S2;
                if (bg2Var3 != null && mi5Var.b && (cg2Var = mi5Var.e) != null && bg2Var3.d.f(ug7.C1(cg2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    cg2 cg2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        cg2 cg2Var3 = (cg2) arrayList2.get(i8);
                        if (this.S2.P.g(ug7.C1(cg2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = cg2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && mi5Var.d != ug7.C1(groupCallParticipant3.peer)) {
                                cg2Var2 = cg2Var3;
                            }
                        }
                        i8++;
                    }
                    if (cg2Var2 != null) {
                        Q0(cg2Var2);
                    }
                }
            }
            mi5Var.setVisibleParticipant(true);
            H1();
        } else if (i == v18.S4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == v18.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (dg2.W(this.R2)) {
                        M0 = on6.M0(2131742970, null);
                    } else {
                        M0 = on6.M0(2131742837, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = y40.k(new StringBuilder(on6.M0(2131751064, null)), "\n", str);
                } else if (dg2.W(this.R2)) {
                    M0 = on6.M0(2131742996, null);
                } else {
                    M0 = on6.M0(2131742888, null);
                }
                AlertDialog$Builder K = ek.K(getContext(), on6.M0(2131742824, null), M0);
                K.i(new lh5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        } else if (i == v18.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = ug7.C1(this.t2);
            bg2 bg2Var4 = this.S2;
            if (bg2Var4 != null && chatFull.id == (-C1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) bg2Var4.d.f(C1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                x0(true);
                cm.Y3(zj5Var);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt2 = this.t4.getChildAt(i8);
                        if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            c8 c8Var = (c8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743024;
                            } else {
                                i5 = 2131742934;
                            }
                            String M03 = on6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232057;
                            } else {
                                i6 = 2131232199;
                            }
                            c8Var.k(M03, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == v18.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == v18.C2) {
            int childCount2 = zj5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                co9 J = zj5Var.J(zj5Var.getChildAt(i8));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof fn5) {
                        fn5 fn5Var = (fn5) view;
                        if (fn5Var.getParticipant() != null) {
                            fn5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == v18.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = ug7.C1(this.t2);
            if (this.S2 != null && C12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(C12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                x0(true);
                cm.Y3(zj5Var);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt3 = this.t4.getChildAt(i8);
                        if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            c8 c8Var2 = (c8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743025;
                            } else {
                                i3 = 2131742935;
                            }
                            String M04 = on6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232057;
                            } else {
                                i4 = 2131232199;
                            }
                            c8Var2.k(M04, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == v18.l0) {
            x0(true);
            cm.Y3(zj5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = ep7.z5;
            if ((intValue & 16) != 0) {
                x0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            cm.Y3(zj5Var);
        } else if (i == v18.A2) {
            ij5 ij5Var = this.s2;
            if (ij5Var != null) {
                ij5Var.a(true, true);
            }
            z1();
        } else if (i == v18.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            fk5 fk5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            fk5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        wo5 wo5Var = this.x3;
        if (wo5Var != null) {
            wo5Var.dismiss();
        }
        this.k2 = true;
        v18.e().k(v18.G2, new Object[0]);
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        v18.f(i).n(this, v18.O0);
        v18.f(i2).n(this, v18.x2);
        v18.f(i2).n(this, v18.V);
        v18.f(i2).n(this, v18.w1);
        v18.f(i2).n(this, v18.C2);
        v18.f(i2).n(this, v18.G0);
        v18.f(i2).n(this, v18.l0);
        v18.f(i2).n(this, 2);
        v18.f(i2).n(this, v18.A2);
        v18.f(i2).n(this, v18.z2);
        v18.f(i2).n(this, v18.V3);
        v18.e().n(this, v18.S4);
        v18.e().n(this, v18.E2);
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
                UndoView X0 = X0();
                if (z) {
                    i = 42;
                } else {
                    i = 43;
                }
                X0.j(i, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean e0() {
        s5 = true;
        v18.e().k(v18.G2, new Object[0]);
        yl5.k(getContext());
        return false;
    }

    public final void e1(LaunchActivity launchActivity, bg2 bg2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ag2 ag2Var;
        if (view instanceof yk5) {
            Q0(((yk5) view).getParticipant());
        } else if (view instanceof fn5) {
            v1((fn5) view);
        } else {
            boolean z2 = view instanceof zk5;
            Collection collection = null;
            mk5 mk5Var = this.H1;
            if (z2) {
                zk5 zk5Var = (zk5) view;
                if (zk5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - mk5Var.n;
                        if (i2 >= 0 && i2 < this.S2.m.size()) {
                            l = (Long) this.S2.m.get(i - mk5Var.n);
                        } else {
                            int i3 = i - mk5Var.s;
                            if (i3 >= 0 && i3 < this.S2.l.size()) {
                                l = (Long) this.S2.l.get(i - mk5Var.s);
                            } else {
                                int i4 = i - mk5Var.f;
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
                                if (z && (ag2Var = (ag2) this.S2.k.get(l)) != null) {
                                    y56 I = y56.I(this.c, this.K0, zk5Var);
                                    I.l(2131232143, on6.M0(2131749145, null), new Runnable(this) {
                                        public final rk5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ag2 ag2Var2 = ag2Var;
                                            final rk5 rk5Var = this.b;
                                            rk5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ag2Var2.a;
                                                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            rk5 rk5Var2 = rk5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rk5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rk5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    bg2 bg2Var2 = rk5Var.S2;
                                                    if (bg2Var2 != null) {
                                                        ag2Var2.b = false;
                                                        bg2Var2.k.put(l2, ag2Var2);
                                                        rk5Var.x0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ag2Var2.a;
                                                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            rk5 rk5Var2 = rk5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rk5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rk5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ag2Var2.a));
                                                    ep7.s1(rk5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    bg2 bg2Var3 = rk5Var.S2;
                                                    if (bg2Var3 != null) {
                                                        bg2Var3.j.remove(l2);
                                                        rk5Var.S2.n.remove(l2);
                                                        rk5Var.S2.k.remove(l2);
                                                        rk5Var.x0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ag2Var.a());
                                    I.b(2131232342, on6.M0(2131749156, null), new Runnable(this) {
                                        public final rk5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ag2 ag2Var2 = ag2Var;
                                            final rk5 rk5Var = this.b;
                                            rk5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ag2Var2.a;
                                                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            rk5 rk5Var2 = rk5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rk5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rk5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    bg2 bg2Var2 = rk5Var.S2;
                                                    if (bg2Var2 != null) {
                                                        ag2Var2.b = false;
                                                        bg2Var2.k.put(l2, ag2Var2);
                                                        rk5Var.x0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ag2Var2.a;
                                                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            rk5 rk5Var2 = rk5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rk5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rk5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ag2Var2.a));
                                                    ep7.s1(rk5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    bg2 bg2Var3 = rk5Var.S2;
                                                    if (bg2Var3 != null) {
                                                        bg2Var3.j.remove(l2);
                                                        rk5Var.S2.n.remove(l2);
                                                        rk5Var.S2.k.remove(l2);
                                                        rk5Var.x0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(j6c.Z(cm.M(8.0f), cm.M(8.0f), this.v2.getColor()));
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
                    this.a2.N0(this.a);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", zk5Var.getUser().id);
                    if (zk5Var.a.getImageReceiver().D()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.a2.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == mk5Var.x) {
                if (dg2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && dg2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.m1;
                TLRPC.ChatFull N0 = ep7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.p2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.R2;
                    bg2 bg2Var2 = this.S2;
                    wo5 wo5Var = new wo5(context, i5, chat2, N0, bg2Var2.d, bg2Var2.n);
                    this.x3 = wo5Var;
                    wo5Var.setOnDismissListener(new lh5(this, (byte) 3));
                    wo5 wo5Var2 = this.x3;
                    wo5Var2.Z1 = new vh5(this);
                    wo5Var2.show();
                }
            } else if (i == mk5Var.y) {
                bg2 bg2Var3 = this.S2;
                if (bg2Var3 != null && bg2Var3.b != null) {
                    tuc tucVar = new tuc(launchActivity, this.a, new x93());
                    bg2 bg2Var4 = this.S2;
                    if (bg2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(bg2Var4.e).map(new m10((byte) 8)).collect(Collectors.toSet());
                    }
                    tucVar.r2.addAll(collection);
                    tucVar.a1(false, true);
                    tucVar.q2 = new gh5(this, (byte) 9);
                    tucVar.a1(false, true);
                    tucVar.s2 = new ai2(this, bg2Var, (byte) 24);
                    tucVar.show();
                }
            } else if (i == mk5Var.H) {
                k1();
            }
        }
    }

    public final void f1(jz0 jz0Var, ee eeVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.p2) {
            e eVar = (e) this.a2.N().getFragmentStack().get(this.a2.N().getFragmentStack().size() - 1);
            if (eVar instanceof zw1) {
                boolean ia = ((zw1) eVar).ia();
                this.p2 = true;
                this.q2 = true;
                gh ghVar = new gh(jz0Var, editTextBoldCursor, z, eeVar, (byte) 19);
                if (ia) {
                    j = 200;
                } else {
                    j = 0;
                }
                cm.g3(ghVar, j);
                return;
            }
            this.p2 = true;
            this.q2 = true;
            if (jz0Var != null) {
                jz0Var.q0(true);
            } else if (eeVar != null) {
                eeVar.l(true);
            }
            if (z) {
                cm.g3(new k(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void h1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((rl5) arrayList.get(i)).j(false);
        }
        xj5 xj5Var = this.D1;
        bhd bhdVar = xj5Var.w;
        if (bhdVar != null) {
            bhdVar.b(false);
        }
        xj5Var.J = true;
        this.z1.u();
    }

    public final void i1() {
        v5 = false;
        this.H1.f();
        ii5 ii5Var = this.d4;
        if (ii5Var.getVisibility() == 0) {
            this.g4.G(ii5Var, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((rl5) arrayList.get(i)).j(true);
        }
        xj5 xj5Var = this.D1;
        bhd bhdVar = xj5Var.w;
        if (bhdVar != null) {
            bhdVar.b(true);
        }
        xj5Var.J = false;
        this.z1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(j6c.v0(null, j6c.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = j6c.Qg;
                t7Var.O(j6c.v0(null, i, false), false);
                t7Var.O(j6c.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(j6c.v0(null, j6c.Ng, false));
            }
            int v0 = j6c.v0(null, j6c.Qg, false);
            u1(this.r3, v0);
            u1(this.s3, v0);
            u1(this.f3, v0);
            u1(this.g3, v0);
            u1(this.h3, v0);
            u1(this.q3, j6c.v0(null, j6c.eh, false));
            u1(this.d3, v0);
            u1(this.e3, v0);
            u1(this.l3, v0);
            u1(this.m3, v0);
            u1(this.n3, v0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void k1() {
        bg2 bg2Var = this.S2;
        if (bg2Var != null && bg2Var.b != null) {
            ee eeVar = new ee(3, null, getContext());
            eeVar.r(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.S2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new ep0(this, eeVar, exportgroupcallinvite, (byte) 29));
        }
    }

    public final void m1(org.telegram.tgnet.TLRPC.GroupCallParticipant r34, final long r35, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.m1(org.telegram.tgnet.TLRPC$GroupCallParticipant, long, int):void");
    }

    public final void n1(boolean r18, defpackage.fn5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.n1(boolean, fn5):void");
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.z1.setText("");
        bg2 bg2Var = this.S2;
        if (bg2Var != null && bg2Var.b != null && (h = bg2Var.h(bg2Var.a)) != null) {
            bg2 bg2Var2 = this.S2;
            long j2 = bg2Var2.b.id;
            TLRPC.Peer peer = bg2Var2.J;
            if (peer != null) {
                j = gl3.n(peer);
            } else {
                j = ztc.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    @Override
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        zj5 zj5Var = this.I1;
        if (zj5Var.getVisibility() == 0) {
            cm.Y3(zj5Var);
        }
        ii5 ii5Var = this.d4;
        if (ii5Var.getVisibility() == 0) {
            cm.Y3(ii5Var);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((rl5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        ij5 ij5Var = this.s2;
        if (ij5Var != null) {
            ij5Var.a(false, false);
        } else if (this.X3) {
            O0(true);
        } else if (this.S3.b) {
            Q0(null);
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
            ((rl5) arrayList.get(i)).j(true);
        }
        ij5 ij5Var = this.s2;
        if (ij5Var != null && VoIPService.getSharedInstance() != null) {
            ij5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        G1(isShowing(), false);
    }

    public final void p1(float f) {
        float f2;
        int i;
        int i2;
        this.M3 = f;
        mi5 mi5Var = this.S3;
        if (mi5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = mi5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = j6c.Sg;
        int v0 = j6c.v0(null, i3, false);
        int i4 = j6c.Pg;
        int T0 = cm.T0(f, 1.0f, v0, j6c.v0(null, i4, false));
        this.N3 = T0;
        this.F1.setBackgroundColor(T0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = cm.T0(max, 1.0f, j6c.v0(null, i3, false), j6c.v0(null, i4, false));
        int T02 = cm.T0(f, 1.0f, j6c.v0(null, j6c.Tg, false), j6c.v0(null, j6c.ch, false));
        fk5 fk5Var = this.h2;
        if (fk5Var != null) {
            fk5Var.j = T02;
            wb wbVar = fk5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(T02);
        this.w1.setColor(T02);
        this.x1.invalidate();
        zj5 zj5Var = this.I1;
        zj5Var.setGlowColor(T02);
        byte b = this.y3;
        if (b == 3 || c1(b)) {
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
        int T03 = cm.T0(f, 1.0f, j6c.v0(null, j6c.mh, false), j6c.v0(null, j6c.nh, false));
        this.s1.a(T03, T03);
        int T04 = cm.T0(f, 1.0f, j6c.v0(null, j6c.Ug, false), j6c.v0(null, j6c.Xg, false));
        int T05 = cm.T0(f, 1.0f, j6c.v0(null, j6c.Vg, false), j6c.v0(null, j6c.ah, false));
        int u0 = j6c.u0(j6c.xi, this.K0);
        int childCount = zj5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = zj5Var.getChildAt(i6);
            if (childAt instanceof zm5) {
                zm5 zm5Var = (zm5) childAt;
                if (b1()) {
                    zm5Var.a(u0, u0);
                } else {
                    zm5Var.a(T05, T04);
                }
            } else {
                boolean z = childAt instanceof fn5;
                kj5 kj5Var = this.G1;
                if (z) {
                    fn5 fn5Var = (fn5) childAt;
                    if (kj5Var.getTag() != null) {
                        i2 = j6c.ah;
                    } else {
                        i2 = j6c.Vg;
                    }
                    fn5Var.f(i2, T05);
                } else if (childAt instanceof zk5) {
                    zk5 zk5Var = (zk5) childAt;
                    if (kj5Var.getTag() != null) {
                        i = j6c.ah;
                    } else {
                        i = j6c.Vg;
                    }
                    zk5Var.a(i, T05);
                }
            }
        }
        this.b.invalidate();
        zj5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        bg2 bg2Var = this.S2;
        togglegroupcallsettings.call = bg2Var.h(bg2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        iu3 iu3Var = Utilities.d;
        Objects.requireNonNull(iu3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new zh2(iu3Var, (byte) 0), new nh5(this, (byte) 0));
    }

    public final void r1(float f) {
        zj5 zj5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        co9 N;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        bg2 bg2Var = this.S2;
        if (bg2Var != null && (zj5Var = this.I1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(ug7.C1(this.t2))) != null) {
            mi5 mi5Var = this.S3;
            if (!mi5Var.b) {
                if (this.k2) {
                    arrayList = this.w2;
                } else {
                    arrayList = this.S2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (N = zj5Var.N(indexOf + this.H1.d)) != null) {
                    View view = N.a;
                    if (view instanceof fn5) {
                        ((fn5) view).setAmplitude(f * 15.0f);
                        if (view == this.L4 && !this.c4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    ii5 ii5Var = this.d4;
                    if (i >= ii5Var.getChildCount()) {
                        break;
                    }
                    wk5 wk5Var = (wk5) ii5Var.getChildAt(i);
                    if (ug7.C1(wk5Var.getParticipant().peer) == ug7.C1(groupCallParticipant.peer)) {
                        wk5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            mi5Var.i(groupCallParticipant, f * 15.0f);
        }
    }

    public final void s1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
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

    @Override
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        zj5 zj5Var;
        int M;
        int i;
        float f2;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) zj5Var.getLayoutParams()).topMargin));
        float M2 = f - cm.M(74.0f);
        int i2 = ((this.u0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.u0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        mi5 mi5Var = this.S3;
        gi5 gi5Var = this.X2;
        di5 di5Var = this.W2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.u0) / (a.getCurrentActionBarHeight() + ((M - this.u0) - cm.M(14.0f))));
            if (cm.R1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (cm.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float f3 = fr1.f(min, 0.1f, 1.2f, 1.0f);
            di5Var.setScaleX(Math.max(0.9f, f3));
            di5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            di5Var.setAlpha((1.0f - mi5Var.c) * Math.max(0.0f, f4));
            gi5Var.setScaleX(Math.max(0.9f, f3));
            gi5Var.setScaleY(Math.max(0.9f, f3));
            gi5Var.setAlpha((1.0f - mi5Var.c) * Math.max(0.0f, f4));
        } else {
            di5Var.setScaleX(1.0f);
            di5Var.setScaleY(1.0f);
            di5Var.setAlpha(1.0f - mi5Var.c);
            gi5Var.setScaleX(1.0f);
            gi5Var.setScaleY(1.0f);
            gi5Var.setAlpha(1.0f - mi5Var.c);
            if (this.M3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(cm.M(4.0f), (f - cm.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(cm.M(4.0f), (f - cm.M(44.0f)) - f5));
        fj5 fj5Var = this.J1;
        if (fj5Var != null) {
            fj5Var.setTranslationY(Math.max(cm.M(4.0f), (f - cm.M(44.0f)) - f5));
        }
        this.b.invalidate();
        J1();
    }

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.e2 == null) {
            qr5 qr5Var = new qr5(8, null, getContext(), true);
            this.e2 = qr5Var;
            qr5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, zdf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = dg2.W(this.R2);
            qr5 qr5Var2 = this.e2;
            if (W) {
                qr5Var2.setText(on6.M0(2131742983, null));
            } else {
                qr5Var2.setText(on6.M0(2131742865, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-cm.m);
        this.e2.c(view);
    }

    public final void x0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.x0(boolean):void");
    }

    public final void x1() {
        bg2 bg2Var = this.S2;
        if (bg2Var != null && bg2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            bg2 bg2Var2 = this.S2;
            togglegroupcallsettings.call = bg2Var2.h(bg2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.S2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
            iu3 iu3Var = Utilities.d;
            Objects.requireNonNull(iu3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new zh2(iu3Var, (byte) 0), new nh5(this, (byte) 1));
        }
    }

    public final void y0(yk5 yk5Var, boolean z) {
        if (!this.L) {
            if (z) {
                if (yk5Var.getRenderer() == null) {
                    yk5Var.setRenderer(rl5.c(this.Q3, this.S3, yk5Var, null, null, yk5Var.getParticipant(), this.S2, this));
                }
            } else if (yk5Var.getRenderer() != null) {
                yk5Var.getRenderer().setPrimaryView(null);
                yk5Var.setRenderer(null);
            }
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        bg2 bg2Var = this.S2;
        h7d h7dVar = this.t1;
        h7d h7dVar2 = this.p1;
        h7d h7dVar3 = this.r1;
        h7d h7dVar4 = this.o1;
        h7d h7dVar5 = this.q1;
        h7d h7dVar6 = this.s1;
        h7d h7dVar7 = this.u1;
        boolean z11 = true;
        zh5 zh5Var = this.n1;
        boolean z12 = false;
        if (bg2Var != null && !bg2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(ug7.C1(this.t2));
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !B0()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Boolean bool = this.l5;
            if (bool != null) {
                z6 = bool.booleanValue();
            } else {
                TLRPC.GroupCall groupCall = this.S2.b;
                if (groupCall != null && groupCall.messages_enabled) {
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
            zh5Var.c(h7dVar7, true, z);
            zh5Var.c(h7dVar6, true, z);
            zh5Var.c(h7dVar5, z8, z);
            zh5Var.c(h7dVar4, z12, z);
            zh5Var.c(h7dVar3, z7, z);
            zh5Var.c(h7dVar2, z9, z);
            zh5Var.c(h7dVar, z6, z);
            return;
        }
        if (this.N2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        zh5Var.c(h7dVar7, z2, z);
        if (this.N2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        zh5Var.c(h7dVar6, z3, z);
        if (this.N2 <= 0.1f) {
            z11 = false;
        }
        zh5Var.c(h7dVar3, z11, z);
        zh5Var.c(h7dVar5, false, z);
        zh5Var.c(h7dVar4, false, z);
        zh5Var.c(h7dVar2, false, z);
        zh5Var.c(h7dVar, false, z);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z1() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        TLObject M0;
        bg2 bg2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        bg2 bg2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (bg2Var2 == null || bg2Var2.k()) {
            this.b3.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.S2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.d2) {
            return;
        }
        k5 k5Var = this.m1;
        TLRPC.Chat M02 = ep7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M02 != null) {
            this.R2 = M02;
        }
        boolean y = dg2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (!y && (((dg2.T(this.R2) && ((chat2 = this.R2) == null || !chat2.megagroup)) || (!dg2.t0(this.R2) && !dg2.y(3, this.R2))) && (!dg2.T(this.R2) || (chat = this.R2) == null || chat.megagroup || !dg2.t0(chat)))) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
        bg2 bg2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (bg2Var3 != null && (groupCall2 = bg2Var3.b) != null && groupCall2.can_change_messages_enabled) {
            if (groupCall2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            c8Var3.setVisibility(i5);
            if (this.S2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            c8Var2.setVisibility(i6);
        } else {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(ug7.C1(this.t2));
        bg2 bg2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (bg2Var4 != null && !bg2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (hwa.E0) {
            i = 2131232275;
        } else {
            i = 2131232274;
        }
        c8Var4.setIcon(i);
        if (hwa.E0) {
            i2 = 2131742798;
        } else {
            i2 = 2131742799;
        }
        c8Var4.setSubtext(on6.M0(i2, null));
        bg2 bg2Var5 = this.S2;
        if (bg2Var5 != null && !bg2Var5.k() && DictationAsr.Q()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i3);
        boolean a = rk6.a();
        this.i3.a(a, false);
        if (a) {
            i4 = 2131744834;
        } else {
            i4 = 2131744835;
        }
        c8Var5.setSubtext(on6.M0(i4, null));
        B1();
        boolean B0 = B0();
        c8 c8Var6 = this.q3;
        c8 c8Var7 = this.e3;
        c8 c8Var8 = this.m3;
        c8 c8Var9 = this.n3;
        if (B0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (d1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (b1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (this.S2.c() && !this.S2.k()) {
                c8Var9.setVisibility(0);
            } else {
                c8Var9.setVisibility(8);
            }
            t7Var2.setVisibility(8);
            boolean z4 = this.S2.w;
            nk5 nk5Var = this.V2;
            nk5Var.f = z4;
            nk5Var.d = 1.0f;
            nk5Var.invalidateSelf();
            boolean z5 = this.S2.w;
            gh5 gh5Var = this.w3;
            if (z5) {
                if (gh5Var == null) {
                    gh5 gh5Var2 = new gh5(this, (byte) 6);
                    this.w3 = gh5Var2;
                    cm.g3(gh5Var2, 1000L);
                }
                c8Var8.setText(on6.M0(2131742841, null));
            } else {
                if (gh5Var != null) {
                    cm.r(gh5Var);
                    this.w3 = null;
                }
                c8Var8.setText(on6.M0(2131742866, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(on6.M0(2131742952, null), 2131232367, null);
            } else {
                c8Var9.k(on6.M0(2131742954, null), 2131232366, null);
            }
            D1();
        } else {
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !B0()) {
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
                    t7Var2.setVisibility(8);
                    c8Var9.setVisibility(0);
                    c8Var9.k(on6.M0(2131742952, null), 2131232367, null);
                    c8Var9.setContentDescription(on6.M0(2131742952, null));
                } else {
                    c8Var9.k(on6.M0(2131742954, null), 2131232366, null);
                    c8Var9.setContentDescription(on6.M0(2131742954, null));
                    t7Var2.setVisibility(8);
                    c8Var9.setVisibility(0);
                }
            } else {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        c8 c8Var10 = this.l3;
        if (B02 && this.S2.b.can_change_join_muted && !b1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        if (b1() && ((bg2Var = this.S2) == null || (groupCall = bg2Var.b) == null || !groupCall.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        t7Var.Q(4, z3);
        this.f3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility != 0 && c8Var10.getVisibility() != 0 && c8Var.getVisibility() != 0 && c8Var9.getVisibility() != 0 && c8Var8.getVisibility() != 0 && c8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.c2;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.T2) && !d1() && this.t2 != null) {
            l5Var.setVisibility(0);
            long C1 = ug7.C1(this.t2);
            boolean D = gl3.D(C1);
            int i7 = k5Var.a;
            if (D) {
                M0 = ep7.s1(i7).X1(Long.valueOf(C1));
            } else {
                M0 = ep7.s1(i7).M0(Long.valueOf(-C1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.R2;
        if (chat3 != null && !dg2.W(chat3) && d1() && c8Var.getVisibility() == 8) {
            t7Var.setVisibility(8);
        } else {
            t7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != cm.M(96.0f)) {
            layoutParams.rightMargin = cm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(cm.M(48.0f) << 1);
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
    public final void onMediaStateUpdated(int i, int i2) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
