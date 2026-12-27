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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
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
public final class pl5 extends d01 implements a38, VoIPService.StateListener, ag4 {
    public static pl5 r5;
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
    public vl9 C1;
    public final qj9 C2;
    public final ol5[] C3;
    public final hj5 C4;
    public final wk5 D1;
    public final qj9 D2;
    public float D3;
    public boolean D4;
    public final ip E1;
    public boolean E2;
    public ol5 E3;
    public boolean E4;
    public final dj5 F1;
    public final dn0 F2;
    public ol5 F3;
    public RenderNode F4;
    public final ik5 G1;
    public final dn0 G2;
    public long G3;
    public float G4;
    public final kl5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final yk5 I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final dk5 J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final yj5 K4;
    public final bk5 L1;
    public final Matrix L2;
    public int L3;
    public do5 L4;
    public final i5b M1;
    public final Paint M2;
    public float M3;
    public wl5 M4;
    public final xk5 N1;
    public float N2;
    public int N3;
    public pm5 N4;
    public final i5b O1;
    public float O2;
    public boolean O3;
    public ul5 O4;
    public final fl5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final em4 Q1;
    public TLRPC.InputPeer Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public TLRPC.Chat R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public wg2 S2;
    public final kj5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final qj5 T3;
    public tk5 T4;
    public final jm5 U1;
    public final String U2;
    public final ek5 U3;
    public int U4;
    public final int V1;
    public final ll5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final bj5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final ej5 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public e06 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public al5 a4;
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
    public final gj5 d4;
    public int d5;
    public os5 e2;
    public final c8 e3;
    public final oo9 e4;
    public int e5;
    public os5 f2;
    public final c8 f3;
    public final wn5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final vl5 g4;
    public int g5;
    public dl5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final vl6 i3;
    public final dh1 i4;
    public int i5;
    public qk5 j2;
    public final xl6 j3;
    public boolean j4;
    public int j5;
    public final mj5 k1;
    public boolean k2;
    public final ul6 k3;
    public final ArrayList k4;
    public final uk5 k5;
    public final ri5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final k5 m1;
    public boolean m2;
    public final c8 m3;
    public final ei5 m4;
    public Integer m5;
    public final xi5 n1;
    public boolean n2;
    public final c8 n3;
    public final cj5 n4;
    public final bp0 n5;
    public final ate o1;
    public final RectF o2;
    public final c8 o3;
    public final xt3 o4;
    public final bp0 o5;
    public final ate p1;
    public boolean p2;
    public final c8 p3;
    public final ei5 p4;
    public final bg4 p5;
    public final ate q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final bp0 q5;
    public final ate r1;
    public float r2;
    public final c8 r3;
    public final oj5 r4;
    public final ate s1;
    public gk5 s2;
    public final c8 s3;
    public final lj5 s4;
    public final ate t1;
    public TLRPC.Peer t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final ate u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final yi5 v1;
    public final Paint v2;
    public final eaf v3;
    public final qj9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ei5 w3;
    public byte w4;
    public final xj5 x1;
    public final ArrayList x2;
    public up5 x3;
    public boolean x4;
    public final wj5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final uj5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public pl5(final LaunchActivity launchActivity, k5 k5Var, wg2 wg2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((krd) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        final pl5 pl5Var;
        int i2;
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
        this.v3 = new eaf(new ei5(this, (byte) 4));
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new ol5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new dh1();
        this.k4 = new ArrayList();
        this.m4 = new ei5(this, (byte) 0);
        this.n4 = new cj5(this);
        this.o4 = new xt3((byte) 11);
        this.p4 = new ei5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new uk5(this);
        d93 d93Var = d93.f;
        this.n5 = new bp0(2, this, d93Var, 350L);
        this.o5 = new bp0(3, this, d93Var, 220L, true);
        this.p5 = new bg4(4, this, d93Var, 350L);
        this.q5 = new bp0(5, this, d93Var, 350L);
        an.T(getWindow());
        this.T0 = true;
        this.m1 = k5Var;
        this.S2 = wg2Var;
        this.Q2 = inputPeer;
        this.R2 = chat;
        this.U2 = str;
        this.a = k5Var.a;
        this.T2 = z;
        this.K0 = new ta3();
        this.R0 = true;
        this.S0 = true;
        this.V1 = kq7.w1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new nj5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new yj5(this);
        setOnDismissListener(new ji5(this, (byte) 0));
        this.r0 = (byte) 75;
        kl5 kl5Var = new kl5(this, launchActivity);
        this.H1 = kl5Var;
        ol2 ol2Var = new ol2(true);
        int i3 = ord.Zg;
        ol2Var.b(ord.t0(i3));
        ol2Var.d();
        ik5 ik5Var = new ik5(this, launchActivity, ol2Var);
        this.G1 = ik5Var;
        ik5Var.setSubtitle("");
        ik5Var.getSubtitleTextView().setVisibility(0);
        ik5Var.w();
        ik5Var.getAdditionalSubtitleTextView().setPadding(an.M(24.0f), 0, 0, 0);
        an.V3(1.0f, ik5Var.getAdditionalSubtitleTextView(), this.l4, false);
        ik5Var.getAdditionalSubtitleTextView().setTextColor(ord.t0(i3));
        int i4 = ord.Ug;
        qsd.l(ik5Var, 6, i4, null);
        ik5Var.setBackButtonImage(2131231249);
        ik5Var.setOccupyStatusBar(false);
        ik5Var.setAllowOverlayTitle(false);
        int i5 = ord.Qg;
        qsd.l(ik5Var, 1, i5, null);
        qsd.l(ik5Var, 3, ord.t8, null);
        qsd.c(ik5Var, i5);
        qsd.l(ik5Var, 6, i4, null);
        ik5Var.setActionBarMenuOnItemClick(new rk5(this, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            this.t2 = tL_peerUser;
            i = i5;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i5;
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
        VoIPService.audioLevelsCallback = new fi5(this, (byte) 2);
        k5Var.c().b(this, e38.x2);
        k5Var.c().b(this, e38.O0);
        k5Var.c().b(this, e38.V);
        k5Var.c().b(this, e38.w1);
        k5Var.c().b(this, e38.C2);
        k5Var.c().b(this, e38.G0);
        k5Var.c().b(this, e38.l0);
        k5Var.c().b(this, 2);
        k5Var.c().b(this, e38.A2);
        k5Var.c().b(this, e38.z2);
        k5Var.c().b(this, e38.Y3);
        e38.e().b(this, e38.W4);
        e38.e().b(this, e38.E2);
        this.X1 = launchActivity.getResources().getDrawable(2131232760).mutate();
        qj9 qj9Var = new qj9(2131624360, an.M(46.0f), an.M(46.0f), true, null);
        this.C2 = qj9Var;
        this.D2 = new qj9(2131624061, an.M(46.0f), an.M(46.0f), true, null);
        wk5 wk5Var = new wk5(this, launchActivity);
        this.D1 = wk5Var;
        this.b = wk5Var;
        wk5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i6 = this.v0;
        viewGroup.setPadding(i6, 0, i6, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (inputPeer != null) {
            i5b i5bVar = new i5b(launchActivity);
            this.M1 = i5bVar;
            i5bVar.setGravity(17);
            i5bVar.setTextColor(-1);
            i5bVar.setTypeface(an.o());
            i5bVar.setTextSize(18);
            i5bVar.k(qo6.L0(2131742880));
            this.b.addView(i5bVar, tzg.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            xk5 xk5Var = new xk5(this, launchActivity);
            this.N1 = xk5Var;
            xk5Var.setGravity(17);
            xk5Var.setTextColor(-1);
            xk5Var.setTypeface(an.o());
            xk5Var.setTextSize(60);
            this.b.addView(xk5Var, tzg.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            i5b i5bVar2 = new i5b(launchActivity);
            this.O1 = i5bVar2;
            i5bVar2.setGravity(17);
            i5bVar2.setTextColor(-1);
            i5bVar2.setTypeface(an.o());
            i5bVar2.setTextSize(18);
            this.b.addView(i5bVar2, tzg.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        yk5 yk5Var = new yk5(this, launchActivity);
        this.I1 = yk5Var;
        yk5Var.setClipToPadding(false);
        yk5Var.setClipChildren(false);
        fl5 fl5Var = new fl5(this);
        this.P1 = fl5Var;
        fl5Var.o = d93Var;
        fl5Var.d = (short) 350;
        fl5Var.c = (short) 350;
        fl5Var.e = (short) 350;
        fl5Var.C = false;
        yk5Var.setItemAnimator(fl5Var);
        yk5Var.setOnScrollListener(new zk5(this));
        yk5Var.setVerticalScrollBarEnabled(false);
        getContext();
        em4 em4Var = new em4(t5 ? 6 : 2, yk5Var);
        this.Q1 = em4Var;
        yk5Var.setLayoutManager(em4Var);
        ri5 ri5Var = new ri5(this);
        this.l1 = ri5Var;
        em4Var.O = ri5Var;
        yk5Var.i(new si5(this));
        em4Var.W = false;
        this.b.addView(yk5Var, tzg.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        yk5Var.setAdapter(kl5Var);
        yk5Var.setTopBottomSelectorRadius(13);
        qsd.I(ord.Ng, yk5Var);
        yk5Var.setOnItemClickListener(new wy2(this, launchActivity, wg2Var, (byte) 13));
        yk5Var.setOnItemLongClickListener(new fi5(this, (byte) 3));
        oo9 oo9Var = new oo9(launchActivity);
        this.e4 = oo9Var;
        this.b.addView(oo9Var, tzg.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        wn5 wn5Var = new wn5(wg2Var, this.a, this);
        this.f4 = wn5Var;
        oo9Var.setAdapter(wn5Var);
        rh5 rh5Var = new rh5(6, false);
        oo9Var.setLayoutManager(rh5Var);
        rh5Var.O = new ui5(this);
        oo9Var.setOnItemClickListener(new co9(this) {
            public final pl5 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i7, View view) {
                byte b = r2;
                pl5 pl5Var2 = this.b;
                switch (b) {
                    case 0:
                        ul5 ul5Var = (ul5) view;
                        if (ul5Var.getVideoParticipant() == null) {
                            pl5Var2.R0(new xg2(ul5Var.getParticipant(), false));
                            return;
                        } else {
                            pl5Var2.R0(ul5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        wl5 wl5Var = (wl5) view;
                        if (wl5Var.getParticipant() != null) {
                            pl5Var2.R0(wl5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        lh3 lh3Var = new lh3();
        lh3Var.C = false;
        lh3Var.o = d93Var;
        lh3Var.d = (short) 350;
        lh3Var.c = (short) 350;
        lh3Var.e = (short) 350;
        oo9Var.setItemAnimator(new vi5(this));
        oo9Var.setOnScrollListener(new wi5(this));
        wn5Var.H(oo9Var, false, false);
        oo9Var.setVisibility(8);
        xi5 xi5Var = new xi5(this, launchActivity);
        this.n1 = xi5Var;
        int t0 = ord.t0(ord.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, an.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        dn0 dn0Var = new dn0(9);
        this.F2 = dn0Var;
        dn0 dn0Var2 = new dn0(12);
        this.G2 = dn0Var2;
        dn0Var.a = an.M(62.0f) * 0.45454547f;
        dn0Var.b = an.M(72.0f) * 0.45454547f;
        dn0Var.b();
        dn0Var2.a = an.M(65.0f) * 0.45454547f;
        dn0Var2.b = an.M(75.0f) * 0.45454547f;
        dn0Var2.b();
        int i7 = ord.rh;
        dn0Var.d.setColor(gr2.p(ord.t0(i7), 38));
        dn0Var2.d.setColor(gr2.p(ord.t0(i7), 76));
        ate ateVar = new ate(launchActivity, 50.0f);
        this.r1 = ateVar;
        ateVar.setCheckable(true);
        ateVar.setTextSize(12);
        xi5Var.a(ateVar);
        ateVar.setOnClickListener(new ci5(this, (byte) 6));
        ate ateVar2 = new ate(launchActivity, 50.0f);
        this.q1 = ateVar2;
        ateVar2.setCheckable(true);
        ateVar2.setTextSize(12);
        ateVar2.d(false, false);
        ateVar2.setCrossOffset(-an.O(3.5f));
        ateVar2.c(2131230930, -1, 0, 1.0f, true, qo6.L0(2131742934), false, false);
        ate ateVar3 = new ate(launchActivity, 50.0f);
        this.o1 = ateVar3;
        ateVar3.setCheckable(true);
        ateVar3.setTextSize(12);
        ateVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        ateVar3.addView((View) imageView, tzg.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        qj9 qj9Var2 = new qj9(2131623962, an.M(24.0f), an.M(24.0f), true, null);
        this.v4 = qj9Var2;
        imageView.setAnimation(qj9Var2);
        ateVar3.setOnClickListener(new ci5(this, (byte) 9));
        xi5Var.a(ateVar3);
        ate ateVar4 = new ate(launchActivity, 50.0f);
        this.p1 = ateVar4;
        ateVar4.setCheckable(true);
        ateVar4.setTextSize(12);
        ateVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        this.T1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = 2131231177;
        imageView2.setImageResource(2131231177);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        ateVar4.addView(imageView2, tzg.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        ateVar4.setOnClickListener(new ci5(this, (byte) 10));
        xi5Var.a(ateVar4);
        xi5Var.a(ateVar2);
        ate ateVar5 = new ate(launchActivity, 50.0f);
        this.s1 = ateVar5;
        ateVar5.setTextSize(12);
        ateVar5.c(2131230922, -1, ord.t0(ord.mh), 0.3f, false, qo6.L0(2131742809), false, false);
        ateVar5.setOnClickListener(new View.OnClickListener(this) {
            public final pl5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                pl5 pl5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = pl5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            pl5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                pl5Var2.b2[0].d(1, false);
                                if (pl5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    gk5 gk5Var = new gk5(pl5Var2, launchActivity3, z2);
                                    pl5Var2.s2 = gk5Var;
                                    gk5Var.setBottomPadding(pl5Var2.b.getPaddingBottom());
                                    pl5Var2.c.addView(pl5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            pl5Var2.H1(true, false);
                            pl5Var2.G1(false);
                            pl5Var2.S2.B();
                            pl5Var2.z0(true);
                            pl5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        kj5 kj5Var = pl5Var2.S3;
                        u04 u04Var = kj5Var.l0;
                        if (kj5Var.k0) {
                            an.r(u04Var);
                        }
                        an.i3(u04Var, 3000L);
                        kj5Var.k0 = true;
                        wg2 wg2Var2 = pl5Var2.S2;
                        if (wg2Var2 != null && !wg2Var2.k()) {
                            pl5Var2.A1();
                            pl5.h1(launchActivity3, new ei5(pl5Var2, (byte) 5), false, false);
                            return;
                        }
                        pl5Var2.dismiss();
                        return;
                }
            }
        });
        ate ateVar6 = new ate(launchActivity, 50.0f);
        this.t1 = ateVar6;
        ateVar6.setCheckable(true);
        ateVar6.b(true, false);
        ateVar6.setTextSize(12);
        ateVar6.c(2131231193, -1, 0, 1.0f, true, qo6.L0(2131742739), false, false);
        yi5 yi5Var = new yi5(this, launchActivity);
        this.v1 = yi5Var;
        yi5Var.setAnimation(qj9Var);
        yi5Var.setScaleType(ImageView.ScaleType.CENTER);
        ate ateVar7 = new ate(launchActivity, 50.0f);
        this.u1 = ateVar7;
        ateVar7.setDrawBackground(false);
        ateVar7.setTextSize(12);
        ateVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        ateVar7.addView(yi5Var, tzg.e(50, 50, 49));
        xi5Var.a(ateVar7);
        ateVar7.setOnClickListener(new aj5(this));
        xi5Var.a(ateVar6);
        xi5Var.a(ateVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(an.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(ord.t0(ord.xh));
        ik5Var.setAlpha(0.0f);
        ik5Var.getBackButton().setScaleX(0.9f);
        ik5Var.getBackButton().setScaleY(0.9f);
        ik5Var.getBackButton().setTranslationX(-an.M(14.0f));
        ik5Var.getTitleTextView().setTranslationY(an.M(23.0f));
        ik5Var.getSubtitleTextView().setTranslationY(an.M(20.0f));
        ik5Var.getAdditionalSubtitleTextView().setTranslationY(an.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, ord.t0(i));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231253);
        t7Var.setContentDescription(qo6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new fi5(this, (byte) 5));
        int i8 = ord.Rg;
        qsd.Q(t7Var, ord.c0(ord.t0(i8), 6), null, qsd.M(i8));
        t7Var.setOnClickListener(new ci5(this, (byte) 11));
        t7Var.O(ord.t0(i), false);
        t7Var.O(ord.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, ord.t0(i));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232444);
        t7Var2.setContentDescription(qo6.L0(2131754803));
        qsd.Q(t7Var2, ord.c0(ord.t0(i8), 6), null, qsd.M(i8));
        t7Var2.setOnClickListener(new ci5(this, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, ord.t0(i));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232367);
        t7Var3.setContentDescription(qo6.L0(2131754803));
        qsd.Q(t7Var3, ord.c0(ord.t0(i8), 6), null, qsd.M(i8));
        t7Var3.setOnClickListener(new ci5(this, (byte) 0));
        bj5 bj5Var = new bj5(this, launchActivity, launchActivity);
        this.W2 = bj5Var;
        ?? view = new View(launchActivity);
        this.F1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        ej5 ej5Var = new ej5(this, getContext());
        this.X2 = ej5Var;
        qsd.X(ej5Var, i, this.K0);
        ej5Var.setTextSize(1, 11.0f);
        ej5Var.setText(qo6.L0(2131742919));
        ej5Var.setMaxLines(1);
        ej5Var.setGravity(17);
        ej5Var.setTypeface(an.o());
        ej5Var.setPadding(an.M(8.0f), an.M(0.0f), an.M(8.0f), an.M(0.0f));
        if (!e1()) {
            ej5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(bj5Var, tzg.l(1.0f, 0, -2));
        linearLayout.addView(ej5Var, tzg.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView((View) view, tzg.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, tzg.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(ik5Var, tzg.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, tzg.o(48, 48));
        linearLayout2.addView(t7Var2, tzg.o(48, 48));
        linearLayout2.addView(t7Var, tzg.o(48, 48));
        this.b.addView(linearLayout2, tzg.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        this.Y1 = view2;
        view2.setAlpha(0.0f);
        qsd.h(ord.P5, null, view2);
        this.b.addView(view2, tzg.c(1.0f, -1));
        for (int i9 = 0; i9 < 2; i9++) {
            this.b2[i9] = new fj5(this, launchActivity);
            this.b2[i9].setAdditionalTranslationY(an.M(10.0f));
            this.b2[i9].setTranslationZ(an.M(5.0f));
            this.b.addView(this.b2[i9], tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        this.c2 = l5Var;
        l5Var.setTag(2131296439, 240);
        this.a3.h(l5Var, an.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i10 = ord.Ng;
        qsd.Q(l5Var, ord.W(ord.t0(i10), 6, 6), null, qsd.M(i10));
        t7 t7Var4 = this.a3;
        c8 d = t7Var4.d(1, 0, null, qo6.L0(2131742846), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, qo6.L0(2131742799), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i11 = ord.fh;
        d.setCheckColor(i11);
        d.d(ord.t0(i11), ord.t0(i11));
        d2.setCheckColor(i11);
        d2.d(ord.t0(i11), ord.t0(i11));
        Paint paint3 = new Paint(1);
        paint3.setColor(ord.t0(ord.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(an.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, qo6.L0(2131742844), 10, true, 2131232445);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, qo6.L0(2131742727), 11, true, 2131232276);
        this.g3 = f2;
        f2.setItemHeight(56);
        vl6 vl6Var = new vl6(ul6.a());
        this.i3 = vl6Var;
        c8 f3 = this.a3.f(vl6Var, qo6.L0(2131744765), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232375);
        f3.setSubtext(qo6.L0(ul6.a() ? 2131744763 : 2131744764));
        f3.getRightIcon().setBackground(ord.c0(ord.t0(i10), 1));
        int i12 = (qo6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = qo6.a0;
        rightIcon.setLayoutParams(tzg.d(40, 40.0f, i12, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(gr2.f(0.3f, ord.t0(ord.Pg), -16777216));
        boolean z3 = qo6.a0;
        FrameLayout.LayoutParams d3 = tzg.d(-1, 28.0f, i12, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i13 = 0; i13 < 2; i13++) {
            View view4 = viewArr[i13];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = qo6.a0 ? an.M(60.0f) : 0;
                layoutParams.rightMargin = qo6.a0 ? 0 : an.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(qo6.L0(2131744736));
        this.h3.getRightIcon().setOnClickListener(new ci5(this, (byte) 1));
        TextView b = this.a3.b(gr2.f(0.3f, ord.t0(ord.Pg), -16777216));
        this.u3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, qo6.L0(yg2.W(this.R2) ? 2131742930 : 2131742829), 6, true, 2131232131);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, qo6.L0(2131742830), 7, false, 2131232291);
        this.l3 = f5;
        c8 e = this.a3.e(3, 2131232218, qo6.L0(2131742782));
        this.d3 = e;
        ll5 ll5Var = new ll5();
        this.V2 = ll5Var;
        c8 e2 = this.a3.e(9, 2131232367, qo6.L0(2131742881));
        this.n3 = e2;
        c8 f6 = this.a3.f(ll5Var, qo6.L0(2131742793), 5, true, 0);
        this.m3 = f6;
        ll5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, 2131231908, qo6.L0(2131742929));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, 2131230781, qo6.L0(2131742931));
        this.s3 = e4;
        c8 e5 = this.a3.e(4, 2131232102, qo6.L0(c1() ? 2131742824 : yg2.W(this.R2) ? 2131742926 : 2131742825));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(ord.t0(ord.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i14 = ord.Qg;
        e3.d(ord.t0(i14), ord.t0(i14));
        e4.d(ord.t0(i14), ord.t0(i14));
        this.f3.d(ord.t0(i14), ord.t0(i14));
        this.g3.d(ord.t0(i14), ord.t0(i14));
        v1(this.h3, ord.t0(i14));
        int i15 = ord.eh;
        e5.d(ord.t0(i15), ord.t0(i15));
        e.d(ord.t0(i14), ord.t0(i14));
        f4.d(ord.t0(i14), ord.t0(i14));
        f5.d(ord.t0(i14), ord.t0(i14));
        f6.d(ord.t0(i14), ord.t0(i14));
        e2.d(ord.t0(i14), ord.t0(i14));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new dl5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new ci5(this, (byte) 2));
        gj5 gj5Var = new gj5(this, launchActivity);
        this.d4 = gj5Var;
        hj5 hj5Var = new hj5(this);
        this.C4 = hj5Var;
        gj5Var.setClipToPadding(false);
        hj5Var.C = false;
        hj5Var.o = d93.f;
        hj5Var.d = (short) 350;
        hj5Var.c = (short) 350;
        hj5Var.e = (short) 350;
        gj5Var.setItemAnimator(hj5Var);
        gj5Var.setOnScrollListener(new ij5(this));
        gj5Var.setClipChildren(false);
        xh6 xh6Var = new xh6();
        xh6Var.i1(0);
        gj5Var.setLayoutManager(xh6Var);
        vl5 vl5Var = new vl5(wg2Var, this.a, this);
        this.g4 = vl5Var;
        gj5Var.setAdapter(vl5Var);
        vl5Var.F(gj5Var, false);
        gj5Var.setOnItemClickListener(new co9(this) {
            public final pl5 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i72, View view5) {
                byte b2 = r2;
                pl5 pl5Var2 = this.b;
                switch (b2) {
                    case 0:
                        ul5 ul5Var = (ul5) view5;
                        if (ul5Var.getVideoParticipant() == null) {
                            pl5Var2.R0(new xg2(ul5Var.getParticipant(), false));
                            return;
                        } else {
                            pl5Var2.R0(ul5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        wl5 wl5Var = (wl5) view5;
                        if (wl5Var.getParticipant() != null) {
                            pl5Var2.R0(wl5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        gj5Var.setOnItemLongClickListener(new fi5(this, (byte) 0));
        gj5Var.setVisibility(8);
        gj5Var.i(new Object());
        kj5 kj5Var = new kj5(this, launchActivity, this.I1, gj5Var, this.Q3, this.S2, this);
        this.S3 = kj5Var;
        kj5Var.setClipChildren(false);
        vl5Var.E(this.Q3, kj5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, kj5Var);
        }
        lj5 lj5Var = new lj5(this, launchActivity);
        this.s4 = lj5Var;
        mj5 mj5Var = new mj5(this, launchActivity, this.G1, this.I1, lj5Var);
        this.k1 = mj5Var;
        mj5Var.setImagesLayerNum(Integer.MAX_VALUE);
        mj5Var.setInvalidateWithParent(true);
        lj5Var.setProfileGalleryView(mj5Var);
        oj5 oj5Var = new oj5(this, launchActivity);
        this.r4 = oj5Var;
        oj5Var.setVisibility(8);
        mj5Var.setVisibility(0);
        mj5Var.b(new pj5(this));
        qj5 qj5Var = new qj5(this, launchActivity);
        this.T3 = qj5Var;
        this.b.addView(kj5Var);
        kj5Var.addView(gj5Var, tzg.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        this.y4 = view5;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        this.b.addView(view5, tzg.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        this.z4 = view6;
        view6.setBackgroundColor(this.B4[0]);
        this.b.addView(view6, tzg.e(-1, 0, 83));
        jm5 jm5Var = new jm5(launchActivity);
        this.U1 = jm5Var;
        jm5Var.setDelegate(new rj5(this));
        jm5Var.setClickCellDelegate(new sj5(this));
        wg2 wg2Var2 = this.S2;
        if (wg2Var2 != null) {
            jm5Var.J0(this.m1.a, wg2Var2.h(false));
        }
        this.b.addView(jm5Var, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xl6 xl6Var = new xl6(launchActivity);
        this.j3 = xl6Var;
        xl6Var.setOnContentHeightChanged(new ei5(this, (byte) 1));
        this.b.addView(xl6Var, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new ul6(new tj5(this));
        ip ipVar = new ip(launchActivity, false, true, true);
        this.E1 = ipVar;
        ipVar.setGravity(17);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTextColor(-1);
        ipVar.b(0.4f, 320L, d93.h);
        ipVar.setTypeface(an.o());
        this.b.addView(this.n1);
        uj5 uj5Var = new uj5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = uj5Var;
        uj5Var.N = true;
        uj5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        uj5Var.getEditText().setLinkTextColor(-11683585);
        uj5Var.setHint(qo6.L0(2131743377));
        uj5Var.getEditText().addTextChangedListener(new vj5(this));
        uj5Var.v();
        wj5 wj5Var = new wj5(this, launchActivity);
        this.y1 = wj5Var;
        this.b.addView(wj5Var, tzg.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        this.x1 = frameLayout;
        frameLayout.addView(uj5Var, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(ipVar, tzg.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        ipVar.setTranslationY(-an.M(20.0f));
        this.b.addView((View) frameLayout, tzg.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        this.B1 = imageView3;
        int i16 = ord.c6;
        qsd.R(imageView3, ord.d0(O(i16), 1, -1), null, qsd.M(i16), this.K0);
        int i17 = ord.Z6;
        krd krdVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView3, i17, krdVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230875);
        imageView3.setOnClickListener(new ci5(this, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        this.A1 = imageView4;
        qsd.R(imageView4, ord.d0(O(i16), 1, -1), null, qsd.M(i16), this.K0);
        qsd.s(imageView4, ord.p6, this.K0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231469);
        imageView4.setOnClickListener(new ci5(this, (byte) 4));
        frameLayout.addView(imageView3, tzg.e(48, 48, 85));
        frameLayout.addView(imageView4, tzg.e(48, 48, 85));
        this.b.addView(qj5Var);
        oj5Var.addView(mj5Var, tzg.c(-1.0f, -1));
        oj5Var.addView(lj5Var, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(oj5Var, tzg.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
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
            if (yg2.T(this.R2) && (chat2 = this.R2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, tzg.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            c68 c68Var = new c68(launchActivity);
            c68Var.setTextColor(-1);
            c68Var.setSelectorColor(-9598483);
            c68Var.setTextOffset(an.M(10.0f));
            c68Var.setItemCount(5);
            ?? c68Var2 = new c68(launchActivity);
            c68Var2.setItemCount(5);
            c68Var2.setTextColor(-1);
            c68Var2.setSelectorColor(-9598483);
            c68Var2.setTextOffset(-an.M(10.0f));
            ?? c68Var3 = new c68(launchActivity);
            c68Var3.setItemCount(5);
            c68Var3.setTextColor(-1);
            c68Var3.setSelectorColor(-9598483);
            c68Var3.setTextOffset(-an.M(34.0f));
            bk5 bk5Var = new bk5(launchActivity);
            this.L1 = bk5Var;
            bk5Var.setLines(1);
            bk5Var.setSingleLine(true);
            bk5Var.setEllipsize(TextUtils.TruncateAt.END);
            bk5Var.setGravity(17);
            bk5Var.setTextColor(-1);
            bk5Var.setTypeface(an.o());
            bk5Var.setTextSize(1, 14.0f);
            this.b.addView(bk5Var, tzg.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            bk5Var.setOnClickListener(new gi5(this, c68Var, c68Var2, c68Var3, chat, k5Var, inputPeer2, (byte) 0));
            dk5 dk5Var = new dk5(launchActivity2, c68Var, c68Var2, c68Var3);
            this.J1 = dk5Var;
            dk5Var.setWeightSum(1.0f);
            dk5Var.setOrientation(0);
            this.b.addView(dk5Var, tzg.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i18 = calendar.get(1);
            int i19 = calendar.get(6);
            dk5Var.addView(c68Var, tzg.l(0.5f, 0, 270));
            c68Var.setMinValue(0);
            c68Var.setMaxValue(365);
            c68Var.setWrapSelectorWheel(false);
            c68Var.setFormatter(new lp0(currentTimeMillis, calendar, i18, (byte) 1));
            mv mvVar = new mv(this, c68Var, (Object) c68Var2, (Object) c68Var3, (byte) 12);
            pl5Var = this;
            c68Var.setOnValueChangedListener(mvVar);
            c68Var2.setMinValue(0);
            c68Var2.setMaxValue(23);
            dk5Var.addView((View) c68Var2, tzg.l(0.2f, 0, 270));
            c68Var2.setFormatter(new ye5((byte) 4));
            c68Var2.setOnValueChangedListener(mvVar);
            c68Var3.setMinValue(0);
            c68Var3.setMaxValue(59);
            c68Var3.setValue(0);
            c68Var3.setFormatter(new ye5((byte) 5));
            dk5Var.addView((View) c68Var3, tzg.l(0.3f, 0, 270));
            c68Var3.setOnValueChangedListener(mvVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i20 = calendar.get(6);
            int i21 = calendar.get(12);
            int i22 = calendar.get(11);
            c68Var.setValue(i19 != i20 ? 1 : 0);
            c68Var3.setValue(i21);
            c68Var2.setValue(i22);
            i2 = -1;
            dl.g(bk5Var, textView, 0L, 604800L, 2, c68Var, c68Var2, c68Var3);
        } else {
            launchActivity2 = launchActivity;
            pl5Var = this;
            i2 = -1;
        }
        ek5 ek5Var = new ek5(pl5Var, (ViewGroup) pl5Var.getWindow().getDecorView(), pl5Var.b);
        pl5Var.U3 = ek5Var;
        ek5Var.E = new fk5(pl5Var);
        mj5Var.setPinchToZoomHelper(ek5Var);
        pl5Var.q1.setOnClickListener(new View.OnClickListener(pl5Var) {
            public final pl5 b;

            {
                this.b = pl5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                pl5 pl5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = pl5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            pl5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                pl5Var2.b2[0].d(1, false);
                                if (pl5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    gk5 gk5Var = new gk5(pl5Var2, launchActivity3, z22);
                                    pl5Var2.s2 = gk5Var;
                                    gk5Var.setBottomPadding(pl5Var2.b.getPaddingBottom());
                                    pl5Var2.c.addView(pl5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            pl5Var2.H1(true, false);
                            pl5Var2.G1(false);
                            pl5Var2.S2.B();
                            pl5Var2.z0(true);
                            pl5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        kj5 kj5Var2 = pl5Var2.S3;
                        u04 u04Var = kj5Var2.l0;
                        if (kj5Var2.k0) {
                            an.r(u04Var);
                        }
                        an.i3(u04Var, 3000L);
                        kj5Var2.k0 = true;
                        wg2 wg2Var22 = pl5Var2.S2;
                        if (wg2Var22 != null && !wg2Var22.k()) {
                            pl5Var2.A1();
                            pl5.h1(launchActivity3, new ei5(pl5Var2, (byte) 5), false, false);
                            return;
                        }
                        pl5Var2.dismiss();
                        return;
                }
            }
        });
        pl5Var.F1(false);
        pl5Var.A1();
        pl5Var.G1(false);
        pl5Var.H1(false, false);
        pl5Var.q1(0.0f);
        pl5Var.I1();
        pl5Var.b.addView(new FrameLayout(launchActivity2), tzg.e(i2, 200, 87));
        pl5Var.t1.setOnClickListener(new ci5(pl5Var, (byte) 5));
        pl5Var.F0();
        m6h.a(pl5Var.q1);
        m6h.a(pl5Var.r1);
        m6h.a(pl5Var.o1);
        m6h.a(pl5Var.p1);
        m6h.a(pl5Var.u1);
        m6h.a(pl5Var.s1);
        m6h.a(pl5Var.t1);
        ViewGroup viewGroup2 = pl5Var.b;
        fi5 fi5Var = new fi5(pl5Var, (byte) 1);
        WeakHashMap weakHashMap = sne.a;
        kne.i(viewGroup2, fi5Var);
    }

    public static void O0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        pl5 pl5Var;
        TLRPC.GroupCall groupCall;
        wg2 wg2Var;
        if (r5 == null && y8a.T0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (wg2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = wg2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !wg2Var.k()) {
                        if (y8a.T0 == null && launchActivity != null) {
                            y8a y8aVar = new y8a(launchActivity, k5Var, wg2Var, kq7.w1(k5Var.a).O0(Long.valueOf(wg2Var.c)));
                            y8a.T0 = y8aVar;
                            y8aVar.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat O0 = kq7.w1(k5Var.a).O0(Long.valueOf(wg2Var.c));
                    wg2Var.b(true);
                    pl5Var = new pl5(launchActivity, k5Var, wg2Var, O0, null, z, str);
                    r5 = pl5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                wg2 i1 = kq7.w1(k5Var.a).i1(chat.id, false, null);
                if (i1 == null || (groupCall = i1.b) == null || !groupCall.rtmp_stream || i1.k()) {
                    launchActivity2 = launchActivity;
                    pl5 pl5Var2 = new pl5(launchActivity2, k5Var, i1, chat, inputPeer, z, str);
                    r5 = pl5Var2;
                    pl5Var = pl5Var2;
                } else {
                    return;
                }
            }
            pl5Var.a2 = launchActivity2;
            an.h3(new xt3((byte) 10));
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
                return qo6.M0(2131742948, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return qo6.M0(2131742946, null);
            } else {
                return qo6.M0(2131742945, null);
            }
        }
        return qo6.M0(2131742944, null);
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return qo6.a0(null, null, 2131742942, str);
            }
            return qo6.M0(2131742943, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return qo6.M0(2131742941, null);
            }
            return qo6.M0(2131742940, null);
        } else {
            return qo6.M0(2131742939, null);
        }
    }

    public static String X0() {
        String[] strArr = i44.h[(int) Math.floor(Math.random() * 8.0d)];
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
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            wg2 wg2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && yg2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                df dfVar = alertDialog$Builder.a;
                if (isConference) {
                    dfVar.V = qo6.M0(2131742913, null);
                    dfVar.X = qo6.M0(2131742914, null);
                } else if (yg2.W(chat)) {
                    dfVar.V = qo6.M0(2131742916, null);
                    dfVar.X = qo6.M0(2131742917, null);
                } else {
                    dfVar.V = qo6.M0(2131742806, null);
                    dfVar.X = qo6.M0(2131742807, null);
                }
                sharedInstance.getAccount();
                al2[] al2VarArr = new al2[1];
                LinearLayout j = de9.j(context, 1);
                if (!sharedInstance.isConference() || (wg2Var != null && (groupCall = wg2Var.b) != null && groupCall.creator)) {
                    al2 al2Var = new al2(context, 1);
                    al2VarArr[0] = al2Var;
                    al2Var.setBackground(ord.L0(false));
                    if (z) {
                        al2VarArr[0].setTextColor(ord.v0(null, ord.d5, false));
                    } else {
                        al2VarArr[0].setTextColor(ord.v0(null, ord.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) al2VarArr[0].getCheckBoxView();
                        int i = ord.ah;
                        int i2 = ord.Yg;
                        int i3 = ord.Wg;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    al2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        al2VarArr[0].e(qo6.M0(2131742915, null), "", false, false, false);
                    } else if (yg2.W(chat)) {
                        al2VarArr[0].e(qo6.M0(2131742918, null), "", false, false, false);
                    } else {
                        al2VarArr[0].e(qo6.M0(2131742808, null), "", false, false, false);
                    }
                    al2 al2Var2 = al2VarArr[0];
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
                    al2Var2.setPadding(M, 0, M2, 0);
                    j.addView(al2VarArr[0], tzg.o(-1, -2));
                    al2VarArr[0].setOnClickListener(new eg(al2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                dfVar.M = ord.Yg;
                alertDialog$Builder.j(qo6.M0(2131742809, null), new pq1(wg2Var, al2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                if (z) {
                    dfVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        dfVar.getWindow().setType(2038);
                    } else {
                        dfVar.getWindow().setType(2003);
                    }
                    dfVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    dfVar.k(ord.v0(null, ord.dh, false));
                }
                dfVar.show();
                if (!z) {
                    TextView textView = (TextView) dfVar.d(-1);
                    if (textView != null) {
                        qsd.X(textView, ord.eh, null);
                    }
                    dfVar.p(ord.v0(null, ord.Qg, false));
                    return;
                }
                return;
            }
            m1(wg2Var, false, selfId, runnable);
        }
    }

    public static void m1(wg2 wg2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (wg2Var != null) {
            ArrayList arrayList = wg2Var.f;
            ArrayList arrayList2 = wg2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(j);
            if (groupCallParticipant != null) {
                wg2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                wg2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (vh7.F1(((xg2) arrayList.get(i)).a.peer) == vh7.F1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = wg2Var.b;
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
        e38.e().k(e38.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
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

    public final void A0(wl5 wl5Var, boolean z) {
        if (!this.L) {
            if (z) {
                if (wl5Var.getRenderer() == null) {
                    wl5Var.setRenderer(pm5.c(this.Q3, this.S3, wl5Var, null, null, wl5Var.getParticipant(), this.S2, this));
                }
            } else if (wl5Var.getRenderer() != null) {
                wl5Var.getRenderer().setPrimaryView(null);
                wl5Var.setRenderer(null);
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
        wg2 wg2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        wg2 wg2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (wg2Var2 == null || wg2Var2.k()) {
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
        TLRPC.Chat O02 = kq7.w1(k5Var.a).O0(Long.valueOf(V0()));
        if (O02 != null) {
            this.R2 = O02;
        }
        boolean y = yg2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (!y && (((yg2.T(this.R2) && ((chat2 = this.R2) == null || !chat2.megagroup)) || (!yg2.t0(this.R2) && !yg2.y(3, this.R2))) && (!yg2.T(this.R2) || (chat = this.R2) == null || chat.megagroup || !yg2.t0(chat)))) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
        wg2 wg2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (wg2Var3 != null && (groupCall2 = wg2Var3.b) != null && groupCall2.can_change_messages_enabled) {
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(vh7.F1(this.t2));
        wg2 wg2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (wg2Var4 != null && !wg2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (pxa.E0) {
            i = 2131232276;
        } else {
            i = 2131232275;
        }
        c8Var4.setIcon(i);
        if (pxa.E0) {
            i2 = 2131742725;
        } else {
            i2 = 2131742726;
        }
        c8Var4.setSubtext(qo6.M0(i2, null));
        wg2 wg2Var5 = this.S2;
        if (wg2Var5 != null && !wg2Var5.k() && DictationAsr.a0()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i3);
        boolean a = ul6.a();
        this.i3.a(a, false);
        if (a) {
            i4 = 2131744763;
        } else {
            i4 = 2131744764;
        }
        c8Var5.setSubtext(qo6.M0(i4, null));
        C1();
        boolean C0 = C0();
        c8 c8Var6 = this.q3;
        c8 c8Var7 = this.e3;
        c8 c8Var8 = this.m3;
        c8 c8Var9 = this.n3;
        if (C0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (e1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (c1()) {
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
            ll5 ll5Var = this.V2;
            ll5Var.f = z4;
            ll5Var.d = 1.0f;
            ll5Var.invalidateSelf();
            boolean z5 = this.S2.w;
            ei5 ei5Var = this.w3;
            if (z5) {
                if (ei5Var == null) {
                    ei5 ei5Var2 = new ei5(this, (byte) 6);
                    this.w3 = ei5Var2;
                    an.i3(ei5Var2, 1000L);
                }
                c8Var8.setText(qo6.M0(2131742768, null));
            } else {
                if (ei5Var != null) {
                    an.r(ei5Var);
                    this.w3 = null;
                }
                c8Var8.setText(qo6.M0(2131742793, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(qo6.M0(2131742879, null), 2131232368, null);
            } else {
                c8Var9.k(qo6.M0(2131742881, null), 2131232367, null);
            }
            E1();
        } else {
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !C0()) {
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
                    c8Var9.k(qo6.M0(2131742879, null), 2131232368, null);
                    c8Var9.setContentDescription(qo6.M0(2131742879, null));
                } else {
                    c8Var9.k(qo6.M0(2131742881, null), 2131232367, null);
                    c8Var9.setContentDescription(qo6.M0(2131742881, null));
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
        boolean C02 = C0();
        c8 c8Var10 = this.l3;
        if (C02 && this.S2.b.can_change_join_muted && !c1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        if (c1() && ((wg2Var = this.S2) == null || (groupCall = wg2Var.b) == null || !groupCall.creator)) {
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
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.T2) && !e1() && this.t2 != null) {
            l5Var.setVisibility(0);
            long F1 = vh7.F1(this.t2);
            boolean D = dm3.D(F1);
            int i7 = k5Var.a;
            if (D) {
                O0 = kq7.w1(i7).b2(Long.valueOf(F1));
            } else {
                O0 = kq7.w1(i7).O0(Long.valueOf(-F1));
            }
            l5Var.setObject(O0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.R2;
        if (chat3 != null && !yg2.W(chat3) && e1() && c8Var.getVisibility() == 8) {
            t7Var.setVisibility(8);
        } else {
            t7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != an.M(96.0f)) {
            layoutParams.rightMargin = an.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(an.M(48.0f) << 1);
    }

    public final int B0() {
        yk5 yk5Var = this.I1;
        int childCount = yk5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = yk5Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void B1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.B1():void");
    }

    @Override
    public final void C() {
        LaunchActivity launchActivity;
        wg2 wg2Var;
        wg2 wg2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        kj5 kj5Var = this.S3;
        if (kj5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((pm5) arrayList2.get(i)).f();
                kj5Var.removeView((View) arrayList2.get(i));
                ((pm5) arrayList2.get(i)).e();
                ((pm5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (kj5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(kj5Var);
            }
        }
        ul6 ul6Var = this.k3;
        if (ul6Var.d) {
            ul6Var.d = false;
            Thread thread = ul6Var.e;
            if (thread != null) {
                thread.interrupt();
                ul6Var.e = null;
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
        wm5.k(getContext());
        wg2 wg2Var3 = this.S2;
        if (wg2Var3 != null) {
            ArrayList arrayList3 = wg2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            wg2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.n2 && (launchActivity = this.a2) != null && !launchActivity.isFinishing() && (wg2Var = this.S2) != null) {
            LaunchActivity launchActivity2 = this.a2;
            k5 k5Var = this.m1;
            long j = wg2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (wg2Var2 = sharedInstance.groupCall) != null && (groupCall = wg2Var2.b) != null && groupCall.id == j) {
                O0(launchActivity2, k5Var, null, null, false, null);
            } else {
                e38.e().a(new pk5(j, launchActivity2, k5Var), e38.w2);
            }
        }
    }

    public final boolean C0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            wg2 wg2Var = this.S2;
            if (wg2Var != null && (groupCall = wg2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return yg2.w(14, this.R2);
    }

    public final void C1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        wg2 wg2Var;
        if (this.k3 != null) {
            int i = 0;
            if (ul6.a() && (wg2Var = this.S2) != null && !wg2Var.k() && r5 == this) {
                z = true;
            } else {
                z = false;
            }
            ul6 ul6Var = this.k3;
            if (z) {
                if (!ul6Var.d) {
                    final ul6 ul6Var2 = this.k3;
                    Context context = getContext();
                    int i2 = this.m1.a;
                    TLRPC.Chat chat = this.R2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!ul6Var2.d) {
                        ul6Var2.d = true;
                        final t63 w0 = DictationAsr.w0(tt3.f(context, i2, j));
                        boolean M = DictationAsr.M();
                        ul6Var2.c = M;
                        if (M) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                ys3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        ys3 ys3Var = k0[i3];
                                        if (DictationAsr.N(ys3Var) && DictationAsr.V(ys3Var)) {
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
                        if (ul6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        de9.r(str, sb);
                        DictationAsr.O0((ys3) w0.b, false, new zs3() {
                            @Override
                            public final void a(boolean z3) {
                                ul6 ul6Var3 = ul6.this;
                                t63 t63Var = w0;
                                if (!ul6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    ul6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new hc6(ul6Var3, t63Var, (byte) 18), "LiveCaptions");
                                ul6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (ul6Var.d) {
                ul6 ul6Var3 = this.k3;
                if (ul6Var3.d) {
                    ul6Var3.d = false;
                    Thread thread = ul6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        ul6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                xl6 xl6Var = this.j3;
                xl6Var.getClass();
                ArrayList arrayList = new ArrayList(xl6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    wl6 wl6Var = (wl6) obj;
                    xl6Var.a.remove(wl6Var);
                    xl6Var.removeView(wl6Var);
                }
            }
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            an.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void D1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.D1(int, boolean):void");
    }

    public final void E0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.E0():void");
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        wg2 wg2Var = this.S2;
        int i = currentTime - wg2Var.b.record_start_date;
        boolean z = wg2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(an.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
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
        dk5 dk5Var = this.J1;
        if ((dk5Var == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (dk5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            cj5 cj5Var = this.n4;
            an.r(cj5Var);
            cj5Var.run();
            wg2 wg2Var = this.S2;
            yk5 yk5Var = this.I1;
            if (wg2Var != null && !wg2Var.k()) {
                yk5Var.setVisibility(0);
            } else {
                yk5Var.setVisibility(4);
            }
            boolean W = yg2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(qo6.M0(2131742933, null));
            } else {
                c8Var.setText(qo6.M0(2131742840, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (d93.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            d93 d93Var = d93.f;
            this.O2 = d93Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * d93Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        dk5Var.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        xk5 xk5Var = this.N1;
        xk5Var.setAlpha(f);
        xk5Var.setScaleX(interpolation);
        xk5Var.setScaleY(interpolation);
        bk5 bk5Var = this.L1;
        bk5Var.setScaleX(f3);
        bk5Var.setScaleY(f3);
        bk5Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != dk5Var.getVisibility()) {
            dk5Var.setVisibility(i);
            bk5Var.setVisibility(i);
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
        xj5 xj5Var = this.x1;
        xj5Var.setAlpha(f);
        wj5 wj5Var = this.y1;
        wj5Var.setAlpha(f);
        if (xj5Var.getVisibility() != i) {
            xj5Var.setVisibility(i);
            wj5Var.setVisibility(i);
            if (i == 8) {
                uj5 uj5Var = this.z1;
                if (uj5Var.isFocused()) {
                    uj5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ate ateVar = this.r1;
        if (ateVar != null && ateVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            xi5 xi5Var = this.n1;
            boolean z5 = false;
            if (sharedInstance == null) {
                ateVar.c(2131232450, -1, 0, 0.3f, true, qo6.M0(2131742882, null), false, z);
                if (!yg2.t0(this.R2) && (!yg2.N(this.R2) || !yg2.w(3, this.R2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                ql5 ql5Var = (ql5) xi5Var.c.get(ateVar);
                if (ql5Var != null) {
                    ql5Var.d.a(z4, z);
                    ateVar.setEnabled(z4);
                }
                ateVar.b(true, false);
                return;
            }
            ql5 ql5Var2 = (ql5) xi5Var.c.get(ateVar);
            if (ql5Var2 != null) {
                ql5Var2.d.a(true, z);
                ateVar.setEnabled(true);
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
                ateVar.c(2131230920, -1, 0, 0.1f, true, qo6.M0(2131742948, null), false, z);
            } else if (z3) {
                ateVar.c(2131230928, -1, 0, 0.3f, true, qo6.M0(2131742684, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                ateVar.c(2131230923, -1, 0, 0.1f, true, qo6.M0(2131742946, null), false, z);
            } else {
                ateVar.c(2131230928, -1, 0, 0.1f, true, qo6.M0(2131742684, null), false, z);
            }
            ateVar.b(z3, z);
            U0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231095;
            } else {
                i = 2131231177;
            }
            if (this.S1 != i) {
                this.S1 = i;
                an.Q3(this.T1, i);
            }
            ate ateVar2 = this.p1;
            if (ateVar2.getVisibility() == 0) {
                ateVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                if (U0() != 1) {
                    z5 = true;
                }
                ateVar2.b(z5, z);
            }
        }
    }

    public final void H0() {
        int i;
        vl9 vl9Var = this.C1;
        if (vl9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            vl9Var.setAlpha(f);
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
            vl9 vl9Var2 = this.C1;
            if (!vl9Var2.R0 && f == 1.0f) {
                vl9Var2.R0 = true;
            }
        }
    }

    public final void H1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.H1(boolean, boolean):void");
    }

    public final void I0() {
        boolean z = u5;
        xi5 xi5Var = this.n1;
        if (z) {
            xi5Var.setTranslationX(0.0f);
            xi5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        bp0 bp0Var = this.n5;
        if (z2) {
            xi5Var.setTranslationX(bp0Var.e * an.M(94.0f));
            xi5Var.setTranslationY(0.0f);
            return;
        }
        xi5Var.setTranslationX(0.0f);
        xi5Var.setTranslationY(bp0Var.e * an.M(94.0f));
    }

    public final void I1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat O0;
        TLRPC.User user;
        ik5 ik5Var = this.G1;
        if (ik5Var != null && this.S2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
                long j = this.S2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.P.f(j);
                if (!groupCallParticipant.self) {
                    kj5 kj5Var = this.S3;
                    kj5Var.getClass();
                    if (kj5Var.x.get(vh7.F1(groupCallParticipant.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                        long F1 = vh7.F1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = kq7.w1(i4).b2(Long.valueOf(F1));
                                O0 = null;
                            } else {
                                O0 = kq7.w1(i4).O0(Long.valueOf(F1));
                                user = null;
                            }
                            if (user != null || O0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(zfe.k(user, true), new ice(an.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new ice(an.o()), 0);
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
                String J0 = qo6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                ik5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            i5b subtitleTextView = ik5Var.getSubtitleTextView();
            if (e1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(qo6.G(this.S2.b.participants_count + ((!this.H1.P && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.l4) {
                this.l4 = z;
                ik5Var.invalidate();
                float f3 = 0.0f;
                ik5Var.getSubtitleTextView().setPivotX(0.0f);
                ik5Var.getSubtitleTextView().setPivotY(ik5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = ik5Var.getSubtitleTextView().animate();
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
                an.W3(ik5Var.getAdditionalSubtitleTextView(), this.l4);
            }
        }
    }

    public final void J0() {
        boolean z = u5;
        gj5 gj5Var = this.d4;
        if (z) {
            gj5Var.setTranslationX(0.0f);
            gj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        bp0 bp0Var = this.n5;
        if (z2) {
            gj5Var.setTranslationX(bp0Var.e * an.M(94.0f));
            gj5Var.setTranslationY(0.0f);
            return;
        }
        gj5Var.setTranslationX(0.0f);
        gj5Var.setTranslationY(bp0Var.e * an.M(94.0f));
    }

    public final void J1(boolean z) {
        wg2 wg2Var = this.S2;
        bj5 bj5Var = this.W2;
        if (wg2Var == null) {
            if (yg2.W(this.R2)) {
                bj5Var.b(qo6.M0(2131742907, null), z);
                return;
            } else {
                bj5Var.b(qo6.M0(2131742786, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(wg2Var.b.title);
        ik5 ik5Var = this.G1;
        if (!isEmpty) {
            if (!this.S2.b.title.equals(ik5Var.getTitle())) {
                wg2 wg2Var2 = this.S2;
                ik5 ik5Var2 = this.G1;
                if (z) {
                    ik5Var2.S(wg2Var2.b.title, true, 180L, null);
                    ik5Var.getTitleTextView().setOnClickListener(new ci5(this, (byte) 7));
                } else {
                    ik5Var2.setTitle(wg2Var2.b.title);
                }
                bj5Var.b(this.S2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.R2;
            if (chat != null && !chat.title.equals(ik5Var.getTitle())) {
                TLRPC.Chat chat2 = this.R2;
                ik5 ik5Var3 = this.G1;
                if (z) {
                    ik5Var3.S(chat2.title, true, 180L, null);
                    ik5Var.getTitleTextView().setOnClickListener(new ci5(this, (byte) 8));
                } else {
                    ik5Var3.setTitle(chat2.title);
                }
                if (yg2.W(this.R2)) {
                    if (e1()) {
                        bj5Var.b(this.R2.title, z);
                    } else {
                        bj5Var.b(qo6.M0(2131742892, null), z);
                    }
                } else {
                    bj5Var.b(qo6.M0(2131742751, null), z);
                }
            } else if (this.R2 == null) {
                ik5Var.setTitle(qo6.M0(2131751746, null));
                bj5Var.b(qo6.M0(2131751746, null), z);
            }
        }
        i5b titleTextView = ik5Var.getTitleTextView();
        if (this.S2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new ml5(titleTextView));
                TextView textView = bj5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ml5(textView), (Drawable) null);
                TextView nextTextView = bj5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ml5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            bj5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            bj5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void K0() {
        float M;
        int i;
        float f = this.p5.f;
        eaf eafVar = this.v3;
        float f2 = -((eafVar.d() - this.b.getPaddingBottom()) + f + (an.M(68.0f) * this.o5.e) + an.M(10.0f));
        if (u5) {
            M = (1.0f - this.q5.e) * an.M(-91.0f);
        } else if (t5) {
            M = 0.0f;
        } else {
            M = ((this.n5.e * an.M(94.0f)) - (an.M(104.0f) * this.S3.c)) - an.M(91.0f);
        }
        float V1 = an.V1(M, f2, eafVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - an.M(250.0f));
        xl6 xl6Var = this.j3;
        if (xl6Var != null) {
            i = xl6Var.getContentHeight();
            xl6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f3 = i;
        jm5 jm5Var = this.U1;
        jm5Var.setTranslationY(V1 - f3);
        jm5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void K1() {
        float f;
        u41 u41Var;
        boolean z;
        if (this.H != null) {
            int M = an.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.u0) - an.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.H;
            ik5 ik5Var = this.G1;
            frameLayout.setTranslationY(an.V1(((-frameLayout.getTop()) - this.H.getHeight()) + paddingTop + an.M(10.0f), ik5Var.getY() + (-this.H.getTop()) + ik5Var.getHeight(), f));
            q51 q51Var = q51.x;
            if (q51Var != null && (u41Var = q51Var.e) != null && u41Var.getParent() != null && u41Var.getParent().getParent() == this.H) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                u41Var.setTop(z);
            }
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * an.M(64.0f)));
        }
    }

    public final void M0() {
        boolean z;
        float f = this.o5.e;
        float V1 = an.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(an.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float V12 = an.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(an.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    @Override
    public final ArrayList N() {
        return new ArrayList();
    }

    public final void N0() {
        pm5 pm5Var = this.N4;
        if (pm5Var != null) {
            pm5Var.a.setRoundCorners(an.M(8.0f));
            pm5 pm5Var2 = this.N4;
            pm5Var2.h = false;
            pm5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        do5 do5Var = this.L4;
        if (do5Var != null && !this.P4 && do5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        do5 do5Var2 = this.L4;
        if (do5Var2 != null) {
            do5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        ul5 ul5Var = this.O4;
        if (ul5Var != null) {
            ul5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            xi5 xi5Var = this.n1;
            xi5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            xi5Var.invalidate();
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
            int i2 = ord.th;
            iArr[0] = ord.v0(null, i2, false);
            iArr[1] = an.U0(this.M3, 1.0f, ord.v0(null, ord.uh, false), ord.v0(null, ord.ih, false));
            iArr[2] = an.U0(this.M3, 1.0f, ord.v0(null, ord.Tg, false), ord.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = ord.v0(null, ord.sh, false);
            iArr[1] = an.U0(this.M3, 1.0f, ord.v0(null, ord.hh, false), ord.v0(null, ord.ih, false));
            iArr[2] = ord.v0(null, ord.gh, false);
        } else if (i == 1) {
            iArr[0] = ord.v0(null, ord.ph, false);
            iArr[1] = an.U0(this.M3, 1.0f, ord.v0(null, ord.kh, false), ord.v0(null, ord.lh, false));
            iArr[2] = ord.v0(null, ord.jh, false);
        } else if (d1(i)) {
            iArr[0] = ord.v0(null, ord.Th, false);
            iArr[1] = ord.v0(null, ord.Uh, false);
            iArr[2] = ord.v0(null, ord.Vh, false);
        } else {
            int i3 = ord.th;
            iArr[0] = ord.v0(null, i3, false);
            iArr[1] = an.U0(this.M3, 1.0f, ord.v0(null, ord.vh, false), ord.v0(null, ord.wh, false));
            iArr[2] = an.U0(this.M3, 1.0f, ord.v0(null, ord.Tg, false), ord.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = gr2.f(0.5f, ord.v0(null, ord.Rh, false), ord.v0(null, ord.Th, false));
        } else if (i == 1) {
            iArr[3] = gr2.f(0.75f, ord.v0(null, ord.kh, false), gr2.f(0.5f, ord.v0(null, ord.oh, false), ord.v0(null, ord.qh, false)));
        } else {
            iArr[3] = gr2.f(0.5f, ord.v0(null, ord.sh, false), ord.v0(null, ord.rh, false));
        }
    }

    public final void R0(xg2 xg2Var) {
        xg2 xg2Var2;
        if (xg2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            kj5 kj5Var = this.S3;
            if (kj5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            yk5 yk5Var = this.I1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    yk5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                ArrayList arrayList = new ArrayList();
                wn5 wn5Var = this.f4;
                ArrayList arrayList2 = this.Q3;
                ArrayList arrayList3 = this.R3;
                if (xg2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        pm5 pm5Var = (pm5) arrayList3.get(i2);
                        wl5 wl5Var = pm5Var.c;
                        if (wl5Var != null) {
                            wl5Var.setRenderer(null);
                            ul5 ul5Var = pm5Var.d;
                            if (ul5Var != null) {
                                ul5Var.setRenderer(null);
                            }
                            wl5 wl5Var2 = pm5Var.e;
                            if (wl5Var2 != null) {
                                wl5Var2.setRenderer(null);
                            }
                            arrayList.add(pm5Var.x);
                            pm5Var.b(false);
                            pm5Var.animate().alpha(0.0f).setListener(new hk5(this, pm5Var, (byte) 0));
                        }
                    }
                    this.E4 = false;
                    wn5Var.H(this.e4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        pm5 pm5Var2 = (pm5) arrayList3.get(i3);
                        if (pm5Var2.e != null && ((xg2Var2 = pm5Var2.x) == null || !xg2Var2.equals(xg2Var))) {
                            arrayList.add(pm5Var2.x);
                            pm5Var2.b(false);
                            ul5 ul5Var2 = pm5Var2.d;
                            if (ul5Var2 != null) {
                                ul5Var2.setRenderer(null);
                            }
                            wl5 wl5Var3 = pm5Var2.c;
                            if (wl5Var3 != null) {
                                wl5Var3.setRenderer(null);
                            }
                            pm5Var2.animate().alpha(0.0f).setListener(new hk5(this, pm5Var2, (byte) 1));
                        }
                    }
                    this.E4 = true;
                    wn5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        an.h3(new xe5(this, arrayList, (byte) 3));
                    }
                }
                ViewTreeObserver viewTreeObserver = yk5Var.getViewTreeObserver();
                es1 es1Var = new es1(this, xg2Var, !kj5Var.b);
                this.h4 = es1Var;
                viewTreeObserver.addOnPreDrawListener(es1Var);
                return;
            }
            if (onPreDrawListener != null) {
                yk5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            if (xg2Var != null) {
                gj5 gj5Var = this.d4;
                if (gj5Var.getVisibility() != 0) {
                    gj5Var.setVisibility(0);
                    vl5 vl5Var = this.g4;
                    vl5Var.G(gj5Var, false);
                    this.k2 = true;
                    if (!kj5Var.b) {
                        ArrayList arrayList4 = vl5Var.e;
                        xh6 xh6Var = (xh6) gj5Var.getLayoutManager();
                        if (xh6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((xg2) arrayList4.get(i)).equals(xg2Var)) {
                                    xh6Var.g1(i, an.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = yk5Var.getViewTreeObserver();
                    y yVar = new y(this, xg2Var, (byte) 3);
                    this.h4 = yVar;
                    viewTreeObserver2.addOnPreDrawListener(yVar);
                    return;
                }
                kj5Var.h(xg2Var);
                an.a4(gj5Var);
            } else if (yk5Var.getVisibility() != 0) {
                yk5Var.setVisibility(0);
                z0(false);
                this.k2 = true;
                ViewTreeObserver viewTreeObserver3 = yk5Var.getViewTreeObserver();
                nk5 nk5Var = new nk5(this, (byte) 0);
                this.h4 = nk5Var;
                viewTreeObserver3.addOnPreDrawListener(nk5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = yk5Var.getViewTreeObserver();
                nk5 nk5Var2 = new nk5(this, (byte) 1);
                this.h4 = nk5Var2;
                viewTreeObserver4.addOnPreDrawListener(nk5Var2);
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
        TLRPC.Chat chat = this.R2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void W0(boolean z) {
        boolean z2;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(V0()));
        if (O0 != null && !yg2.t0(O0)) {
            TLRPC.ChatFull P0 = kq7.w1(i2).P0(V0());
            String K = yg2.K(this.R2, false);
            if (!TextUtils.isEmpty(K)) {
                str = qz6.p(kq7.w1(i2).S2, "/", K, new StringBuilder());
            } else if (P0 != null && (tL_chatInviteExported = P0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7.p1(this.R2);
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wl1(this, P0, z, (byte) 4));
                return;
            }
            k1(null, str, true, z);
        } else if (this.S2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                ?? tLMethod2 = new TLMethod();
                wg2 wg2Var = this.S2;
                tLMethod2.call = wg2Var.h(wg2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod2.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new ki5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            kj5 kj5Var = this.S3;
            if (kj5Var.b) {
                return kj5Var.getUndoView();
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
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (!this.m2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.m2 = true;
            this.w2.addAll(this.S2.g);
            this.x2.addAll(this.i2);
            this.y2.addAll(this.S2.j);
            this.z2.addAll(this.S2.m);
            this.A2.addAll(this.S2.l);
            this.L3 = sharedInstance.getCallState();
            wg2 wg2Var = this.S2;
            if (wg2Var == null) {
                wg2 wg2Var2 = sharedInstance.groupCall;
                this.S2 = wg2Var2;
                this.g4.c = wg2Var2;
                this.S3.setGroupCall(wg2Var2);
                wg2Var = this.S2;
                this.f4.c = wg2Var;
            }
            jm5 jm5Var = this.U1;
            if (jm5Var != null) {
                jm5Var.J0(this.m1.a, wg2Var.h(false));
            }
            this.G1.setTitleRightMargin(an.M(48.0f) << 1);
            ArrayList arrayList = this.S2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            xk5 xk5Var = this.N1;
            if (xk5Var != null && xk5Var.getVisibility() == 0) {
                this.s1.c(2131230922, -1, ord.v0(null, ord.mh, false), 0.3f, false, qo6.M0(2131742809, null), false, true);
                G1(true);
                if (yg2.W(this.R2)) {
                    i = 2131742926;
                } else {
                    i = 2131742825;
                }
                this.q3.setText(qo6.M0(i, null));
                yk5 yk5Var = this.I1;
                yk5Var.setVisibility(0);
                t7 t7Var = this.b3;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yk5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(yk5Var, View.TRANSLATION_Y, an.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(xk5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(xk5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(xk5Var, property, 0.0f);
                i5b i5bVar = this.M1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(i5bVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(i5bVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(i5bVar, property, 0.0f);
                i5b i5bVar2 = this.O1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(i5bVar2, property2, 0.0f), ObjectAnimator.ofFloat(i5bVar2, property3, 0.0f), ObjectAnimator.ofFloat(i5bVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(d93.g);
                animatorSet.addListener(new ok5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            k5 k5Var = this.m1;
            TLRPC.User b2 = kq7.w1(k5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                df[] dfVarArr = {new df(3, null, getContext())};
                ?? tLMethod = new TLMethod();
                tLMethod.users = new ArrayList<>();
                wg2 wg2Var = this.S2;
                tLMethod.call = wg2Var.h(wg2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = b2.id;
                tL_inputUser.access_hash = b2.access_hash;
                tLMethod.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod, new pi5(this, j, dfVarArr, b2, z, (igd) tLMethod));
                if (sendRequest != 0) {
                    an.i3(new pf5(this, dfVarArr, sendRequest, (byte) 1), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        float f;
        int M = an.M(74.0f);
        float f2 = this.r2 - M;
        if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - an.M(14.0f)));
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
        TLRPC.GroupCallParticipant groupCallParticipant;
        int i3;
        int i4;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        int i5;
        int i6;
        String M0;
        xg2 xg2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = e38.x2;
        yk5 yk5Var = this.I1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            wg2 wg2Var = this.S2;
            if (wg2Var != null && wg2Var.b.id == l.longValue()) {
                wg2 wg2Var2 = this.S2;
                if (wg2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.l2 > 0L ? 1 : (this.l2 == 0L ? 0 : -1));
                k5 k5Var = this.m1;
                if (i9 == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !wg2Var2.k())) {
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
                        intent.putExtra("account", k5Var.a);
                        intent.putExtra("scheduleDate", this.b4);
                        this.a2.startService(intent);
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                    this.l2 = SystemClock.elapsedRealtime();
                    an.i3(new ei5(this, (byte) 3), 3000L);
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
                int childCount = yk5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = yk5Var.getChildAt(i10);
                    if (childAt instanceof do5) {
                        ((do5) childAt).a(true, false);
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
                                ArrayList arrayList = kq7.w1(k5Var.a).y;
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
                            if (dm3.D(longValue)) {
                                TLRPC.User b22 = kq7.w1(k5Var.a).b2(l2);
                                if (b22 != null) {
                                    if (this.S2.b.participants_count < 250 || zfe.y(b22) || b22.verified || i8 != 0) {
                                        Y0().k(0L, 44, b22, this.R2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat O0 = kq7.w1(k5Var.a).O0(Long.valueOf(-longValue));
                            if (O0 != null) {
                                if (this.S2.b.participants_count < 250 || !yg2.r0(O0) || O0.verified || i8 != 0) {
                                    Y0().k(0L, 44, O0, this.R2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == e38.z2) {
            kj5 kj5Var = this.S3;
            if (kj5Var.b && this.S2 != null) {
                boolean c = kj5Var.c();
                wg2 wg2Var3 = this.S2;
                if (wg2Var3 != null && kj5Var.b && (xg2Var = kj5Var.e) != null && wg2Var3.d.f(vh7.F1(xg2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    xg2 xg2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        xg2 xg2Var3 = (xg2) arrayList2.get(i8);
                        if (this.S2.P.g(vh7.F1(xg2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = xg2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && kj5Var.d != vh7.F1(groupCallParticipant3.peer)) {
                                xg2Var2 = xg2Var3;
                            }
                        }
                        i8++;
                    }
                    if (xg2Var2 != null) {
                        R0(xg2Var2);
                    }
                }
            }
            kj5Var.setVisibleParticipant(true);
            I1();
        } else if (i == e38.W4) {
            s1(((Float) objArr[0]).floatValue());
        } else if (i == e38.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (yg2.W(this.R2)) {
                        M0 = qo6.M0(2131742897, null);
                    } else {
                        M0 = qo6.M0(2131742764, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = w50.k(new StringBuilder(qo6.M0(2131751028, null)), "\n", str);
                } else if (yg2.W(this.R2)) {
                    M0 = qo6.M0(2131742923, null);
                } else {
                    M0 = qo6.M0(2131742815, null);
                }
                AlertDialog$Builder K = dl.K(getContext(), qo6.M0(2131742751, null), M0);
                K.i(new ji5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        } else if (i == e38.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long F1 = vh7.F1(this.t2);
            wg2 wg2Var4 = this.S2;
            if (wg2Var4 != null && chatFull.id == (-F1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) wg2Var4.d.f(F1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                z0(true);
                an.a4(yk5Var);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt2 = this.t4.getChildAt(i8);
                        if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            c8 c8Var = (c8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131742951;
                            } else {
                                i5 = 2131742861;
                            }
                            String M02 = qo6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232058;
                            } else {
                                i6 = 2131232200;
                            }
                            c8Var.k(M02, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == e38.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
            }
        } else if (i == e38.C2) {
            int childCount2 = yk5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                pp9 J = yk5Var.J(yk5Var.getChildAt(i8));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof do5) {
                        do5 do5Var = (do5) view;
                        if (do5Var.getParticipant() != null) {
                            do5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == e38.G0) {
            Long l3 = (Long) objArr[0];
            long F12 = vh7.F1(this.t2);
            if (this.S2 != null && F12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(F12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                z0(true);
                an.a4(yk5Var);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt3 = this.t4.getChildAt(i8);
                        if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            c8 c8Var2 = (c8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131742952;
                            } else {
                                i3 = 2131742862;
                            }
                            String M03 = qo6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232058;
                            } else {
                                i4 = 2131232200;
                            }
                            c8Var2.k(M03, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == e38.l0) {
            z0(true);
            an.a4(yk5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = kq7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            an.a4(yk5Var);
        } else if (i == e38.A2) {
            gk5 gk5Var = this.s2;
            if (gk5Var != null) {
                gk5Var.a(true, true);
            }
            A1();
        } else if (i == e38.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            dl5 dl5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            dl5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        up5 up5Var = this.x3;
        if (up5Var != null) {
            up5Var.dismiss();
        }
        this.k2 = true;
        e38.e().k(e38.G2, new Object[0]);
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        e38.f(i).n(this, e38.O0);
        e38.f(i2).n(this, e38.x2);
        e38.f(i2).n(this, e38.V);
        e38.f(i2).n(this, e38.w1);
        e38.f(i2).n(this, e38.C2);
        e38.f(i2).n(this, e38.G0);
        e38.f(i2).n(this, e38.l0);
        e38.f(i2).n(this, 2);
        e38.f(i2).n(this, e38.A2);
        e38.f(i2).n(this, e38.z2);
        e38.f(i2).n(this, e38.Y3);
        e38.e().n(this, e38.W4);
        e38.e().n(this, e38.E2);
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
        wg2 wg2Var = this.S2;
        if (wg2Var != null && wg2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    public final void f1(LaunchActivity launchActivity, wg2 wg2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final vg2 vg2Var;
        if (view instanceof wl5) {
            R0(((wl5) view).getParticipant());
        } else if (view instanceof do5) {
            w1((do5) view);
        } else {
            boolean z2 = view instanceof xl5;
            Collection collection = null;
            kl5 kl5Var = this.H1;
            if (z2) {
                xl5 xl5Var = (xl5) view;
                if (xl5Var.getUser() != null) {
                    if (c1()) {
                        int i2 = i - kl5Var.n;
                        if (i2 >= 0 && i2 < this.S2.m.size()) {
                            l = (Long) this.S2.m.get(i - kl5Var.n);
                        } else {
                            int i3 = i - kl5Var.s;
                            if (i3 >= 0 && i3 < this.S2.l.size()) {
                                l = (Long) this.S2.l.get(i - kl5Var.s);
                            } else {
                                int i4 = i - kl5Var.f;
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
                                if (z && (vg2Var = (vg2) this.S2.k.get(l)) != null) {
                                    y66 I = y66.I(this.c, this.K0, xl5Var);
                                    I.l(2131232144, qo6.M0(2131749102, null), new Runnable(this) {
                                        public final pl5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            vg2 vg2Var2 = vg2Var;
                                            final pl5 pl5Var = this.b;
                                            pl5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.msg_id = vg2Var2.a;
                                                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(tLMethod, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            pl5 pl5Var2 = pl5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        pl5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        pl5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    wg2 wg2Var2 = pl5Var.S2;
                                                    if (wg2Var2 != null) {
                                                        vg2Var2.b = false;
                                                        wg2Var2.k.put(l2, vg2Var2);
                                                        pl5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ?? tLMethod2 = new TLMethod();
                                                    tLMethod2.msg_id = vg2Var2.a;
                                                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(tLMethod2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            pl5 pl5Var2 = pl5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        pl5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        pl5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(vg2Var2.a));
                                                    kq7.w1(pl5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    wg2 wg2Var3 = pl5Var.S2;
                                                    if (wg2Var3 != null) {
                                                        wg2Var3.j.remove(l2);
                                                        pl5Var.S2.n.remove(l2);
                                                        pl5Var.S2.k.remove(l2);
                                                        pl5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, vg2Var.a());
                                    I.b(2131232343, qo6.M0(2131749113, null), new Runnable(this) {
                                        public final pl5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            vg2 vg2Var2 = vg2Var;
                                            final pl5 pl5Var = this.b;
                                            pl5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.msg_id = vg2Var2.a;
                                                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(tLMethod, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            pl5 pl5Var2 = pl5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        pl5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        pl5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    wg2 wg2Var2 = pl5Var.S2;
                                                    if (wg2Var2 != null) {
                                                        vg2Var2.b = false;
                                                        wg2Var2.k.put(l2, vg2Var2);
                                                        pl5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ?? tLMethod2 = new TLMethod();
                                                    tLMethod2.msg_id = vg2Var2.a;
                                                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(tLMethod2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            pl5 pl5Var2 = pl5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        pl5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        pl5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(vg2Var2.a));
                                                    kq7.w1(pl5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    wg2 wg2Var3 = pl5Var.S2;
                                                    if (wg2Var3 != null) {
                                                        wg2Var3.j.remove(l2);
                                                        pl5Var.S2.n.remove(l2);
                                                        pl5Var.S2.k.remove(l2);
                                                        pl5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(ord.a0(an.M(8.0f), an.M(8.0f), this.v2.getColor()));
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
                    bundle.putLong("user_id", xl5Var.getUser().id);
                    if (xl5Var.a.getImageReceiver().D()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.a2.u0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == kl5Var.x) {
                if (yg2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && yg2.t0(chat)) {
                    W0(false);
                    return;
                }
                k5 k5Var = this.m1;
                TLRPC.ChatFull P0 = kq7.w1(k5Var.a).P0(V0());
                if (P0 != null) {
                    this.p2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.R2;
                    wg2 wg2Var2 = this.S2;
                    up5 up5Var = new up5(context, i5, chat2, P0, wg2Var2.d, wg2Var2.n);
                    this.x3 = up5Var;
                    up5Var.setOnDismissListener(new ji5(this, (byte) 3));
                    up5 up5Var2 = this.x3;
                    up5Var2.Z1 = new ti5(this);
                    up5Var2.show();
                }
            } else if (i == kl5Var.y) {
                wg2 wg2Var3 = this.S2;
                if (wg2Var3 != null && wg2Var3.b != null) {
                    gge ggeVar = new gge(launchActivity, this.a, new ta3());
                    wg2 wg2Var4 = this.S2;
                    if (wg2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(wg2Var4.e).map(new k20((byte) 8)).collect(Collectors.toSet());
                    }
                    ggeVar.r2.addAll(collection);
                    ggeVar.b1(false, true);
                    ggeVar.q2 = new ei5(this, (byte) 9);
                    ggeVar.b1(false, true);
                    ggeVar.s2 = new vi2(this, wg2Var, (byte) 26);
                    ggeVar.show();
                }
            } else if (i == kl5Var.H) {
                l1();
            }
        }
    }

    @Override
    public final boolean g0() {
        s5 = true;
        e38.e().k(e38.G2, new Object[0]);
        wm5.k(getContext());
        return false;
    }

    public final void g1(d01 d01Var, df dfVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.p2) {
            e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof rx1) {
                boolean pa = ((rx1) eVar).pa();
                this.p2 = true;
                this.q2 = true;
                fi fiVar = new fi(d01Var, editTextBoldCursor, z, dfVar, (byte) 19);
                if (pa) {
                    j = 200;
                } else {
                    j = 0;
                }
                an.i3(fiVar, j);
                return;
            }
            this.p2 = true;
            this.q2 = true;
            if (d01Var != null) {
                d01Var.s0(true);
            } else if (dfVar != null) {
                dfVar.l(true);
            }
            if (z) {
                an.i3(new k(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((pm5) arrayList.get(i)).j(false);
        }
        wk5 wk5Var = this.D1;
        x2f x2fVar = wk5Var.w;
        if (x2fVar != null) {
            x2fVar.b(false);
        }
        wk5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        gj5 gj5Var = this.d4;
        if (gj5Var.getVisibility() == 0) {
            this.g4.G(gj5Var, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((pm5) arrayList.get(i)).j(true);
        }
        wk5 wk5Var = this.D1;
        x2f x2fVar = wk5Var.w;
        if (x2fVar != null) {
            x2fVar.b(true);
        }
        wk5Var.J = false;
        this.z1.v();
    }

    public final void k1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.k1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void l1() {
        wg2 wg2Var = this.S2;
        if (wg2Var != null && wg2Var.b != null) {
            df dfVar = new df(3, null, getContext());
            dfVar.r(300L);
            ?? tLMethod = new TLMethod();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            tLMethod.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.S2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new aq0(this, dfVar, (Object) tLMethod, (byte) 29));
        }
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(ord.v0(null, ord.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = ord.Qg;
                t7Var.O(ord.v0(null, i, false), false);
                t7Var.O(ord.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(ord.v0(null, ord.Ng, false));
            }
            int v0 = ord.v0(null, ord.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, ord.v0(null, ord.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void n1(org.telegram.tgnet.TLRPC.GroupCallParticipant r31, final long r32, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.n1(org.telegram.tgnet.TLRPC$GroupCallParticipant, long, int):void");
    }

    public final void o1(boolean r18, defpackage.do5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.o1(boolean, do5):void");
    }

    @Override
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        yk5 yk5Var = this.I1;
        if (yk5Var.getVisibility() == 0) {
            an.a4(yk5Var);
        }
        gj5 gj5Var = this.d4;
        if (gj5Var.getVisibility() == 0) {
            an.a4(gj5Var);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((pm5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        gk5 gk5Var = this.s2;
        if (gk5Var != null) {
            gk5Var.a(false, false);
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
            ((pm5) arrayList.get(i)).j(true);
        }
        gk5 gk5Var = this.s2;
        if (gk5Var != null && VoIPService.getSharedInstance() != null) {
            gk5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        TLRPC.InputGroupCall h;
        long j;
        this.z1.setText("");
        wg2 wg2Var = this.S2;
        if (wg2Var != null && wg2Var.b != null && (h = wg2Var.h(wg2Var.a)) != null) {
            wg2 wg2Var2 = this.S2;
            long j2 = wg2Var2.b.id;
            TLRPC.Peer peer = wg2Var2.J;
            if (peer != null) {
                j = dm3.n(peer);
            } else {
                j = mfe.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void q1(float f) {
        float f2;
        int i;
        int i2;
        this.M3 = f;
        kj5 kj5Var = this.S3;
        if (kj5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = kj5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = ord.Sg;
        int v0 = ord.v0(null, i3, false);
        int i4 = ord.Pg;
        int U0 = an.U0(f, 1.0f, v0, ord.v0(null, i4, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = an.U0(max, 1.0f, ord.v0(null, i3, false), ord.v0(null, i4, false));
        int U02 = an.U0(f, 1.0f, ord.v0(null, ord.Tg, false), ord.v0(null, ord.ch, false));
        dl5 dl5Var = this.h2;
        if (dl5Var != null) {
            dl5Var.j = U02;
            wb wbVar = dl5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        yk5 yk5Var = this.I1;
        yk5Var.setGlowColor(U02);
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
        int U03 = an.U0(f, 1.0f, ord.v0(null, ord.mh, false), ord.v0(null, ord.nh, false));
        this.s1.a(U03, U03);
        int U04 = an.U0(f, 1.0f, ord.v0(null, ord.Ug, false), ord.v0(null, ord.Xg, false));
        int U05 = an.U0(f, 1.0f, ord.v0(null, ord.Vg, false), ord.v0(null, ord.ah, false));
        int u0 = ord.u0(ord.xi, this.K0);
        int childCount = yk5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = yk5Var.getChildAt(i6);
            if (childAt instanceof xn5) {
                xn5 xn5Var = (xn5) childAt;
                if (c1()) {
                    xn5Var.a(u0, u0);
                } else {
                    xn5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof do5;
                ik5 ik5Var = this.G1;
                if (z) {
                    do5 do5Var = (do5) childAt;
                    if (ik5Var.getTag() != null) {
                        i2 = ord.ah;
                    } else {
                        i2 = ord.Vg;
                    }
                    do5Var.f(i2, U05);
                } else if (childAt instanceof xl5) {
                    xl5 xl5Var = (xl5) childAt;
                    if (ik5Var.getTag() != null) {
                        i = ord.ah;
                    } else {
                        i = ord.Vg;
                    }
                    xl5Var.a(i, U05);
                }
            }
        }
        this.b.invalidate();
        yk5Var.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        wg2 wg2Var = this.S2;
        tLMethod.call = wg2Var.h(wg2Var.a);
        tLMethod.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        jv3 jv3Var = Utilities.d;
        Objects.requireNonNull(jv3Var);
        connectionsManager.sendRequestTyped(tLMethod, new ui2(jv3Var, (byte) 0), new li5(this, (byte) 0));
    }

    public final void s1(float f) {
        yk5 yk5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        pp9 N;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        wg2 wg2Var = this.S2;
        if (wg2Var != null && (yk5Var = this.I1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(vh7.F1(this.t2))) != null) {
            kj5 kj5Var = this.S3;
            if (!kj5Var.b) {
                if (this.k2) {
                    arrayList = this.w2;
                } else {
                    arrayList = this.S2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (N = yk5Var.N(indexOf + this.H1.d)) != null) {
                    View view = N.a;
                    if (view instanceof do5) {
                        ((do5) view).setAmplitude(f * 15.0f);
                        if (view == this.L4 && !this.c4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    gj5 gj5Var = this.d4;
                    if (i >= gj5Var.getChildCount()) {
                        break;
                    }
                    ul5 ul5Var = (ul5) gj5Var.getChildAt(i);
                    if (vh7.F1(ul5Var.getParticipant().peer) == vh7.F1(groupCallParticipant.peer)) {
                        ul5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            kj5Var.i(groupCallParticipant, f * 15.0f);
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
        yk5 yk5Var;
        int M;
        int i;
        float f2;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) yk5Var.getLayoutParams()).topMargin));
        float M2 = f - an.M(74.0f);
        int i2 = ((this.u0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.u0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        kj5 kj5Var = this.S3;
        ej5 ej5Var = this.X2;
        bj5 bj5Var = this.W2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.u0) / (a.getCurrentActionBarHeight() + ((M - this.u0) - an.M(14.0f))));
            if (an.S1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (an.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = xr1.f(min, 0.1f, 1.2f, 1.0f);
            bj5Var.setScaleX(Math.max(0.9f, f3));
            bj5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            bj5Var.setAlpha((1.0f - kj5Var.c) * Math.max(0.0f, f4));
            ej5Var.setScaleX(Math.max(0.9f, f3));
            ej5Var.setScaleY(Math.max(0.9f, f3));
            ej5Var.setAlpha((1.0f - kj5Var.c) * Math.max(0.0f, f4));
        } else {
            bj5Var.setScaleX(1.0f);
            bj5Var.setScaleY(1.0f);
            bj5Var.setAlpha(1.0f - kj5Var.c);
            ej5Var.setScaleX(1.0f);
            ej5Var.setScaleY(1.0f);
            ej5Var.setAlpha(1.0f - kj5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(an.M(4.0f), (f - an.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(an.M(4.0f), (f - an.M(44.0f)) - f5));
        dk5 dk5Var = this.J1;
        if (dk5Var != null) {
            dk5Var.setTranslationY(Math.max(an.M(4.0f), (f - an.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    public final boolean w1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.w1(android.view.View):boolean");
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            os5 os5Var = new os5(8, null, getContext(), true);
            this.e2 = os5Var;
            os5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, tzg.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = yg2.W(this.R2);
            os5 os5Var2 = this.e2;
            if (W) {
                os5Var2.setText(qo6.M0(2131742910, null));
            } else {
                os5Var2.setText(qo6.M0(2131742792, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-an.m);
        this.e2.c(view);
    }

    public final void y1() {
        wg2 wg2Var = this.S2;
        if (wg2Var != null && wg2Var.b != null) {
            ?? tLMethod = new TLMethod();
            wg2 wg2Var2 = this.S2;
            tLMethod.call = wg2Var2.h(wg2Var2.a);
            tLMethod.join_muted = Boolean.valueOf(this.S2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
            jv3 jv3Var = Utilities.d;
            Objects.requireNonNull(jv3Var);
            connectionsManager.sendRequestTyped(tLMethod, new ui2(jv3Var, (byte) 0), new li5(this, (byte) 1));
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl5.z0(boolean):void");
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
        wg2 wg2Var = this.S2;
        ate ateVar = this.t1;
        ate ateVar2 = this.p1;
        ate ateVar3 = this.r1;
        ate ateVar4 = this.o1;
        ate ateVar5 = this.q1;
        ate ateVar6 = this.s1;
        ate ateVar7 = this.u1;
        boolean z11 = true;
        xi5 xi5Var = this.n1;
        boolean z12 = false;
        if (wg2Var != null && !wg2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(vh7.F1(this.t2));
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !C0()) {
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
            xi5Var.c(ateVar7, true, z);
            xi5Var.c(ateVar6, true, z);
            xi5Var.c(ateVar5, z8, z);
            xi5Var.c(ateVar4, z12, z);
            xi5Var.c(ateVar3, z7, z);
            xi5Var.c(ateVar2, z9, z);
            xi5Var.c(ateVar, z6, z);
            return;
        }
        if (this.N2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        xi5Var.c(ateVar7, z2, z);
        if (this.N2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        xi5Var.c(ateVar6, z3, z);
        if (this.N2 <= 0.1f) {
            z11 = false;
        }
        xi5Var.c(ateVar3, z11, z);
        xi5Var.c(ateVar5, false, z);
        xi5Var.c(ateVar4, false, z);
        xi5Var.c(ateVar2, false, z);
        xi5Var.c(ateVar, false, z);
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
    public final void e0(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
