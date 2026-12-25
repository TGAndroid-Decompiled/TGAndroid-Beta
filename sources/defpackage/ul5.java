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
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.tlgen.TLMethod_phone_declineConferenceCallInvite;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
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
public final class ul5 extends h01 implements r28, VoIPService.StateListener, fg4 {
    public static ul5 r5;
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
    public bl9 C1;
    public final vi9 C2;
    public final tl5[] C3;
    public final mj5 C4;
    public final bl5 D1;
    public final vi9 D2;
    public float D3;
    public boolean D4;
    public final kp E1;
    public boolean E2;
    public tl5 E3;
    public boolean E4;
    public final ij5 F1;
    public final gn0 F2;
    public tl5 F3;
    public RenderNode F4;
    public final nk5 G1;
    public final gn0 G2;
    public long G3;
    public float G4;
    public final pl5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final dl5 I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final ik5 J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final dk5 K4;
    public final gk5 L1;
    public final Matrix L2;
    public int L3;
    public io5 L4;
    public final q4b M1;
    public final Paint M2;
    public float M3;
    public bm5 M4;
    public final cl5 N1;
    public float N2;
    public int N3;
    public um5 N4;
    public final q4b O1;
    public float O2;
    public boolean O3;
    public zl5 O4;
    public final kl5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final jm4 Q1;
    public TLRPC.InputPeer Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public TLRPC.Chat R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public dh2 S2;
    public final pj5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final vj5 T3;
    public yk5 T4;
    public final om5 U1;
    public final String U2;
    public final jk5 U3;
    public int U4;
    public final int V1;
    public final ql5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final gj5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final jj5 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public i06 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public fl5 a4;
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
    public final lj5 d4;
    public int d5;
    public ts5 e2;
    public final c8 e3;
    public final un9 e4;
    public int e5;
    public ts5 f2;
    public final c8 f3;
    public final bo5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final am5 g4;
    public int g5;
    public il5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final zl6 i3;
    public final hh1 i4;
    public int i5;
    public vk5 j2;
    public final bm6 j3;
    public boolean j4;
    public int j5;
    public final rj5 k1;
    public boolean k2;
    public final yl6 k3;
    public final ArrayList k4;
    public final zk5 k5;
    public final wi5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final k5 m1;
    public boolean m2;
    public final c8 m3;
    public final ji5 m4;
    public Integer m5;
    public final cj5 n1;
    public boolean n2;
    public final c8 n3;
    public final hj5 n4;
    public final ep0 n5;
    public final i8d o1;
    public final RectF o2;
    public final c8 o3;
    public final vs3 o4;
    public final ep0 o5;
    public final i8d p1;
    public boolean p2;
    public final c8 p3;
    public final ji5 p4;
    public final gg4 p5;
    public final i8d q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final ep0 q5;
    public final i8d r1;
    public float r2;
    public final c8 r3;
    public final tj5 r4;
    public final i8d s1;
    public lk5 s2;
    public final c8 s3;
    public final qj5 s4;
    public final i8d t1;
    public TLRPC.Peer t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final i8d u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final dj5 v1;
    public final Paint v2;
    public final qpd v3;
    public final vi9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ji5 w3;
    public byte w4;
    public final ck5 x1;
    public final ArrayList x2;
    public zp5 x3;
    public boolean x4;
    public final bk5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final zj5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public ul5(final LaunchActivity launchActivity, k5 k5Var, dh2 dh2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((z6c) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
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
        this.v3 = new qpd(new ji5(this, (byte) 4));
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new tl5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new hh1();
        this.k4 = new ArrayList();
        this.m4 = new ji5(this, (byte) 0);
        this.n4 = new hj5(this);
        this.o4 = new vs3((byte) 12);
        this.p4 = new ji5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new zk5(this);
        k93 k93Var = k93.f;
        this.n5 = new ep0(2, this, k93Var, 350L);
        this.o5 = new ep0(3, this, k93Var, 220L, true);
        this.p5 = new gg4(4, this, k93Var, 350L);
        final ul5 ul5Var = this;
        ul5Var.q5 = new ep0(5, this, k93Var, 350L);
        cn.T(ul5Var.getWindow());
        ul5Var.T0 = true;
        ul5Var.m1 = k5Var;
        ul5Var.S2 = dh2Var;
        ul5Var.Q2 = inputPeer;
        ul5Var.R2 = chat;
        ul5Var.U2 = str;
        ul5Var.a = k5Var.a;
        ul5Var.T2 = z;
        ul5Var.K0 = new za3();
        ul5Var.R0 = true;
        ul5Var.S0 = true;
        ul5Var.V1 = cq7.w1(ul5Var.a).r4.K.f();
        ul5Var.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        ul5Var.A0 = new sj5(ul5Var);
        ul5Var.r = true;
        ul5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            ul5Var.getWindow().setNavigationBarColor(-16777216);
        }
        ul5Var.s = true;
        ul5Var.H0 = -1;
        ul5Var.K4 = new dk5(ul5Var);
        ul5Var.setOnDismissListener(new oi5(ul5Var, (byte) 0));
        ul5Var.r0 = (byte) 75;
        pl5 pl5Var = new pl5(ul5Var, launchActivity);
        ul5Var.H1 = pl5Var;
        vl2 vl2Var = new vl2(true);
        int i2 = d7c.Zg;
        vl2Var.b(d7c.t0(i2));
        vl2Var.d();
        nk5 nk5Var = new nk5(ul5Var, launchActivity, vl2Var);
        ul5Var.G1 = nk5Var;
        nk5Var.setSubtitle("");
        nk5Var.getSubtitleTextView().setVisibility(0);
        nk5Var.x();
        nk5Var.getAdditionalSubtitleTextView().setPadding(cn.M(24.0f), 0, 0, 0);
        cn.U3(1.0f, nk5Var.getAdditionalSubtitleTextView(), ul5Var.l4, false);
        nk5Var.getAdditionalSubtitleTextView().setTextColor(d7c.t0(i2));
        int i3 = d7c.Ug;
        f8c.l(nk5Var, 6, i3, null);
        nk5Var.setBackButtonImage(2131231249);
        nk5Var.setOccupyStatusBar(false);
        nk5Var.setAllowOverlayTitle(false);
        int i4 = d7c.Qg;
        f8c.l(nk5Var, 1, i4, null);
        f8c.l(nk5Var, 3, d7c.t8, null);
        f8c.c(nk5Var, i4);
        f8c.l(nk5Var, 6, i3, null);
        nk5Var.setActionBarMenuOnItemClick(new wk5(ul5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            ul5Var.t2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                ul5Var.t2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                ul5Var.t2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                ul5Var.t2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new ki5(ul5Var, (byte) 2);
        k5Var.c().b(ul5Var, v28.x2);
        k5Var.c().b(ul5Var, v28.O0);
        k5Var.c().b(ul5Var, v28.V);
        k5Var.c().b(ul5Var, v28.w1);
        k5Var.c().b(ul5Var, v28.C2);
        k5Var.c().b(ul5Var, v28.G0);
        k5Var.c().b(ul5Var, v28.l0);
        k5Var.c().b(ul5Var, 2);
        k5Var.c().b(ul5Var, v28.A2);
        k5Var.c().b(ul5Var, v28.z2);
        k5Var.c().b(ul5Var, v28.Y3);
        v28.e().b(ul5Var, v28.W4);
        v28.e().b(ul5Var, v28.E2);
        ul5Var.X1 = launchActivity.getResources().getDrawable(2131232760).mutate();
        vi9 vi9Var = new vi9(2131624360, cn.M(46.0f), cn.M(46.0f), true, null);
        ul5Var.C2 = vi9Var;
        ul5Var.D2 = new vi9(2131624061, cn.M(46.0f), cn.M(46.0f), true, null);
        bl5 bl5Var = new bl5(ul5Var, launchActivity);
        ul5Var.D1 = bl5Var;
        ul5Var.b = bl5Var;
        bl5Var.setClipToPadding(false);
        ul5Var.b.setFocusable(true);
        ul5Var.b.setFocusableInTouchMode(true);
        ul5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = ul5Var.b;
        int i5 = ul5Var.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        ul5Var.b.setKeepScreenOn(true);
        ul5Var.b.setClipChildren(false);
        ul5Var.R1 = new ImageReceiver(ul5Var.b);
        if (inputPeer != null) {
            q4b q4bVar = new q4b(launchActivity);
            ul5Var.M1 = q4bVar;
            q4bVar.setGravity(17);
            q4bVar.setTextColor(-1);
            q4bVar.setTypeface(cn.o());
            q4bVar.setTextSize(18);
            q4bVar.k(uo6.L0(2131742880));
            ul5Var.b.addView(q4bVar, eff.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            cl5 cl5Var = new cl5(ul5Var, launchActivity);
            ul5Var.N1 = cl5Var;
            cl5Var.setGravity(17);
            cl5Var.setTextColor(-1);
            cl5Var.setTypeface(cn.o());
            cl5Var.setTextSize(60);
            ul5Var.b.addView(cl5Var, eff.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            q4b q4bVar2 = new q4b(launchActivity);
            ul5Var.O1 = q4bVar2;
            q4bVar2.setGravity(17);
            q4bVar2.setTextColor(-1);
            q4bVar2.setTypeface(cn.o());
            q4bVar2.setTextSize(18);
            ul5Var.b.addView(q4bVar2, eff.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        dl5 dl5Var = new dl5(ul5Var, launchActivity);
        ul5Var.I1 = dl5Var;
        dl5Var.setClipToPadding(false);
        dl5Var.setClipChildren(false);
        kl5 kl5Var = new kl5(ul5Var);
        ul5Var.P1 = kl5Var;
        kl5Var.o = k93Var;
        kl5Var.d = (short) 350;
        kl5Var.c = (short) 350;
        kl5Var.e = (short) 350;
        kl5Var.C = false;
        dl5Var.setItemAnimator(kl5Var);
        dl5Var.setOnScrollListener(new el5(ul5Var));
        dl5Var.setVerticalScrollBarEnabled(false);
        ul5Var.getContext();
        jm4 jm4Var = new jm4(t5 ? 6 : 2, dl5Var);
        ul5Var.Q1 = jm4Var;
        dl5Var.setLayoutManager(jm4Var);
        wi5 wi5Var = new wi5(ul5Var);
        ul5Var.l1 = wi5Var;
        jm4Var.O = wi5Var;
        dl5Var.i(new xi5(ul5Var));
        jm4Var.W = false;
        ul5Var.b.addView(dl5Var, eff.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        dl5Var.setAdapter(pl5Var);
        dl5Var.setTopBottomSelectorRadius(13);
        f8c.I(d7c.Ng, dl5Var);
        dl5Var.setOnItemClickListener(new cz2(ul5Var, launchActivity, dh2Var, (byte) 13));
        dl5Var.setOnItemLongClickListener(new ki5(ul5Var, (byte) 3));
        un9 un9Var = new un9(launchActivity);
        ul5Var.e4 = un9Var;
        ul5Var.b.addView(un9Var, eff.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        bo5 bo5Var = new bo5(dh2Var, ul5Var.a, ul5Var);
        ul5Var.f4 = bo5Var;
        un9Var.setAdapter(bo5Var);
        wh5 wh5Var = new wh5(6, false);
        un9Var.setLayoutManager(wh5Var);
        wh5Var.O = new zi5(ul5Var);
        un9Var.setOnItemClickListener(new in9(ul5Var) {
            public final ul5 b;

            {
                this.b = ul5Var;
            }

            @Override
            public final void d(int i6, View view) {
                byte b = r2;
                ul5 ul5Var2 = this.b;
                switch (b) {
                    case 0:
                        zl5 zl5Var = (zl5) view;
                        if (zl5Var.getVideoParticipant() == null) {
                            ul5Var2.R0(new eh2(zl5Var.getParticipant(), false));
                            return;
                        } else {
                            ul5Var2.R0(zl5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        bm5 bm5Var = (bm5) view;
                        if (bm5Var.getParticipant() != null) {
                            ul5Var2.R0(bm5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        rh3 rh3Var = new rh3();
        rh3Var.C = false;
        rh3Var.o = k93Var;
        rh3Var.d = (short) 350;
        rh3Var.c = (short) 350;
        rh3Var.e = (short) 350;
        un9Var.setItemAnimator(new aj5(ul5Var));
        un9Var.setOnScrollListener(new bj5(ul5Var));
        bo5Var.H(un9Var, false, false);
        un9Var.setVisibility(8);
        cj5 cj5Var = new cj5(ul5Var, launchActivity);
        ul5Var.n1 = cj5Var;
        int t0 = d7c.t0(d7c.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        ul5Var.L2 = new Matrix();
        ul5Var.K2 = new RadialGradient(0.0f, 0.0f, cn.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        ul5Var.M2 = paint;
        paint.setShader(ul5Var.K2);
        gn0 gn0Var = new gn0(9);
        ul5Var.F2 = gn0Var;
        gn0 gn0Var2 = new gn0(12);
        ul5Var.G2 = gn0Var2;
        gn0Var.a = cn.M(62.0f) * 0.45454547f;
        gn0Var.b = cn.M(72.0f) * 0.45454547f;
        gn0Var.b();
        gn0Var2.a = cn.M(65.0f) * 0.45454547f;
        gn0Var2.b = cn.M(75.0f) * 0.45454547f;
        gn0Var2.b();
        int i6 = d7c.rh;
        gn0Var.d.setColor(mr2.p(d7c.t0(i6), 38));
        gn0Var2.d.setColor(mr2.p(d7c.t0(i6), 76));
        i8d i8dVar = new i8d(launchActivity, 50.0f);
        ul5Var.r1 = i8dVar;
        i8dVar.setCheckable(true);
        i8dVar.setTextSize(12);
        cj5Var.a(i8dVar);
        i8dVar.setOnClickListener(new hi5(ul5Var, (byte) 6));
        i8d i8dVar2 = new i8d(launchActivity, 50.0f);
        ul5Var.q1 = i8dVar2;
        i8dVar2.setCheckable(true);
        i8dVar2.setTextSize(12);
        i8dVar2.d(false, false);
        i8dVar2.setCrossOffset(-cn.O(3.5f));
        i8dVar2.c(2131230930, -1, 0, 1.0f, true, uo6.L0(2131742934), false, false);
        i8d i8dVar3 = new i8d(launchActivity, 50.0f);
        ul5Var.o1 = i8dVar3;
        i8dVar3.setCheckable(true);
        i8dVar3.setTextSize(12);
        i8dVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        i8dVar3.addView((View) imageView, eff.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        vi9 vi9Var2 = new vi9(2131623962, cn.M(24.0f), cn.M(24.0f), true, null);
        ul5Var.v4 = vi9Var2;
        imageView.setAnimation(vi9Var2);
        i8dVar3.setOnClickListener(new hi5(ul5Var, (byte) 9));
        cj5Var.a(i8dVar3);
        i8d i8dVar4 = new i8d(launchActivity, 50.0f);
        ul5Var.p1 = i8dVar4;
        i8dVar4.setCheckable(true);
        i8dVar4.setTextSize(12);
        i8dVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        ul5Var.T1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ul5Var.S1 = 2131231177;
        imageView2.setImageResource(2131231177);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        i8dVar4.addView(imageView2, eff.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        i8dVar4.setOnClickListener(new hi5(ul5Var, (byte) 10));
        cj5Var.a(i8dVar4);
        cj5Var.a(i8dVar2);
        i8d i8dVar5 = new i8d(launchActivity, 50.0f);
        ul5Var.s1 = i8dVar5;
        i8dVar5.setTextSize(12);
        i8dVar5.c(2131230922, -1, d7c.t0(d7c.mh), 0.3f, false, uo6.L0(2131742809), false, false);
        i8dVar5.setOnClickListener(new View.OnClickListener(ul5Var) {
            public final ul5 b;

            {
                this.b = ul5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                ul5 ul5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = ul5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ul5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                ul5Var2.b2[0].d(1, false);
                                if (ul5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    lk5 lk5Var = new lk5(ul5Var2, launchActivity3, z2);
                                    ul5Var2.s2 = lk5Var;
                                    lk5Var.setBottomPadding(ul5Var2.b.getPaddingBottom());
                                    ul5Var2.c.addView(ul5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            ul5Var2.H1(true, false);
                            ul5Var2.G1(false);
                            ul5Var2.S2.B();
                            ul5Var2.z0(true);
                            ul5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        pj5 pj5Var = ul5Var2.S3;
                        x04 x04Var = pj5Var.l0;
                        if (pj5Var.k0) {
                            cn.r(x04Var);
                        }
                        cn.h3(x04Var, 3000L);
                        pj5Var.k0 = true;
                        dh2 dh2Var2 = ul5Var2.S2;
                        if (dh2Var2 != null && !dh2Var2.k()) {
                            ul5Var2.A1();
                            ul5.h1(launchActivity3, new ji5(ul5Var2, (byte) 5), false, false);
                            return;
                        }
                        ul5Var2.dismiss();
                        return;
                }
            }
        });
        i8d i8dVar6 = new i8d(launchActivity, 50.0f);
        ul5Var.t1 = i8dVar6;
        i8dVar6.setCheckable(true);
        i8dVar6.b(true, false);
        i8dVar6.setTextSize(12);
        i8dVar6.c(2131231193, -1, 0, 1.0f, true, uo6.L0(2131742739), false, false);
        dj5 dj5Var = new dj5(ul5Var, launchActivity);
        ul5Var.v1 = dj5Var;
        dj5Var.setAnimation(vi9Var);
        dj5Var.setScaleType(ImageView.ScaleType.CENTER);
        i8d i8dVar7 = new i8d(launchActivity, 50.0f);
        ul5Var.u1 = i8dVar7;
        i8dVar7.setDrawBackground(false);
        i8dVar7.setTextSize(12);
        i8dVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        i8dVar7.addView(dj5Var, eff.e(50, 50, 49));
        cj5Var.a(i8dVar7);
        i8dVar7.setOnClickListener(new fj5(ul5Var));
        cj5Var.a(i8dVar6);
        cj5Var.a(i8dVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        ul5Var.W1 = radialProgressView;
        radialProgressView.setSize(cn.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(d7c.t0(d7c.xh));
        nk5Var.setAlpha(0.0f);
        nk5Var.getBackButton().setScaleX(0.9f);
        nk5Var.getBackButton().setScaleY(0.9f);
        nk5Var.getBackButton().setTranslationX(-cn.M(14.0f));
        nk5Var.getTitleTextView().setTranslationY(cn.M(23.0f));
        nk5Var.getSubtitleTextView().setTranslationY(cn.M(20.0f));
        nk5Var.getAdditionalSubtitleTextView().setTranslationY(cn.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, d7c.t0(i));
        ul5Var.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231253);
        t7Var.setContentDescription(uo6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new ki5(ul5Var, (byte) 5));
        int i7 = d7c.Rg;
        f8c.Q(t7Var, d7c.c0(d7c.t0(i7), 6), null, f8c.M(i7));
        t7Var.setOnClickListener(new hi5(ul5Var, (byte) 11));
        t7Var.O(d7c.t0(i), false);
        t7Var.O(d7c.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, d7c.t0(i));
        ul5Var.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232444);
        t7Var2.setContentDescription(uo6.L0(2131754803));
        f8c.Q(t7Var2, d7c.c0(d7c.t0(i7), 6), null, f8c.M(i7));
        t7Var2.setOnClickListener(new hi5(ul5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, d7c.t0(i));
        ul5Var.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232367);
        t7Var3.setContentDescription(uo6.L0(2131754803));
        f8c.Q(t7Var3, d7c.c0(d7c.t0(i7), 6), null, f8c.M(i7));
        t7Var3.setOnClickListener(new hi5(ul5Var, (byte) 0));
        gj5 gj5Var = new gj5(ul5Var, launchActivity, launchActivity);
        ul5Var.W2 = gj5Var;
        ?? view = new View(launchActivity);
        ul5Var.F1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        ul5Var.Y2 = paint2;
        paint2.setColor(-12761513);
        jj5 jj5Var = new jj5(ul5Var, ul5Var.getContext());
        ul5Var.X2 = jj5Var;
        f8c.X(jj5Var, i, ul5Var.K0);
        jj5Var.setTextSize(1, 11.0f);
        jj5Var.setText(uo6.L0(2131742919));
        jj5Var.setMaxLines(1);
        jj5Var.setGravity(17);
        jj5Var.setTypeface(cn.o());
        jj5Var.setPadding(cn.M(8.0f), cn.M(0.0f), cn.M(8.0f), cn.M(0.0f));
        if (!ul5Var.e1()) {
            jj5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(ul5Var.getContext());
        ul5Var.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(gj5Var, eff.l(1.0f, 0, -2));
        linearLayout.addView(jj5Var, eff.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        ul5Var.b.addView((View) view, eff.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ul5Var.b.addView(linearLayout, eff.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        ul5Var.b.addView(nk5Var, eff.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        ul5Var.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, eff.o(48, 48));
        linearLayout2.addView(t7Var2, eff.o(48, 48));
        linearLayout2.addView(t7Var, eff.o(48, 48));
        ul5Var.b.addView(linearLayout2, eff.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        ul5Var.Y1 = view2;
        view2.setAlpha(0.0f);
        f8c.h(d7c.P5, null, view2);
        ul5Var.b.addView(view2, eff.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            ul5Var.b2[i8] = new kj5(ul5Var, launchActivity);
            ul5Var.b2[i8].setAdditionalTranslationY(cn.M(10.0f));
            ul5Var.b2[i8].setTranslationZ(cn.M(5.0f));
            ul5Var.b.addView(ul5Var.b2[i8], eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        ul5Var.c2 = l5Var;
        l5Var.setTag(2131296439, 240);
        ul5Var.a3.h(l5Var, cn.M(48.0f));
        ul5Var.a3.setShowSubmenuByMove(false);
        int i9 = d7c.Ng;
        f8c.Q(l5Var, d7c.W(d7c.t0(i9), 6, 6), null, f8c.M(i9));
        t7 t7Var4 = ul5Var.a3;
        c8 d = t7Var4.d(1, 0, null, uo6.L0(2131742846), true, true, t7Var4.q0);
        ul5Var.o3 = d;
        d.o(true, false);
        t7 t7Var5 = ul5Var.a3;
        c8 d2 = t7Var5.d(2, 0, null, uo6.L0(2131742799), true, true, t7Var5.q0);
        ul5Var.p3 = d2;
        d2.o(false, true);
        int i10 = d7c.fh;
        d.setCheckColor(i10);
        d.d(d7c.t0(i10), d7c.t0(i10));
        d2.setCheckColor(i10);
        d2.d(d7c.t0(i10), d7c.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(d7c.t0(d7c.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cn.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = ul5Var.a3.f(null, uo6.L0(2131742844), 10, true, 2131232445);
        ul5Var.f3 = f;
        f.setItemHeight(56);
        c8 f2 = ul5Var.a3.f(null, uo6.L0(2131742727), 11, true, 2131232276);
        ul5Var.g3 = f2;
        f2.setItemHeight(56);
        zl6 zl6Var = new zl6(yl6.a());
        ul5Var.i3 = zl6Var;
        c8 f3 = ul5Var.a3.f(zl6Var, uo6.L0(2131744765), 14, false, 0);
        ul5Var.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232375);
        f3.setSubtext(uo6.L0(yl6.a() ? 2131744763 : 2131744764));
        f3.getRightIcon().setBackground(d7c.c0(d7c.t0(i9), 1));
        int i11 = (uo6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = uo6.a0;
        rightIcon.setLayoutParams(eff.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(mr2.f(0.3f, d7c.t0(d7c.Pg), -16777216));
        boolean z3 = uo6.a0;
        FrameLayout.LayoutParams d3 = eff.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = uo6.a0 ? cn.M(60.0f) : 0;
                layoutParams.rightMargin = uo6.a0 ? 0 : cn.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        ul5Var.h3.getRightIcon().setContentDescription(uo6.L0(2131744736));
        ul5Var.h3.getRightIcon().setOnClickListener(new hi5(ul5Var, (byte) 1));
        TextView b = ul5Var.a3.b(mr2.f(0.3f, d7c.t0(d7c.Pg), -16777216));
        ul5Var.u3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = ul5Var.a3.f(ul5Var.V2, uo6.L0(fh2.W(ul5Var.R2) ? 2131742930 : 2131742829), 6, true, 2131232131);
        ul5Var.e3 = f4;
        c8 f5 = ul5Var.a3.f(ul5Var.V2, uo6.L0(2131742830), 7, false, 2131232291);
        ul5Var.l3 = f5;
        c8 e = ul5Var.a3.e(3, 2131232218, uo6.L0(2131742782));
        ul5Var.d3 = e;
        ql5 ql5Var = new ql5();
        ul5Var.V2 = ql5Var;
        c8 e2 = ul5Var.a3.e(9, 2131232367, uo6.L0(2131742881));
        ul5Var.n3 = e2;
        c8 f6 = ul5Var.a3.f(ql5Var, uo6.L0(2131742793), 5, true, 0);
        ul5Var.m3 = f6;
        ql5Var.g = f6.getImageView();
        c8 e3 = ul5Var.a3.e(12, 2131231908, uo6.L0(2131742929));
        ul5Var.r3 = e3;
        c8 e4 = ul5Var.a3.e(13, 2131230781, uo6.L0(2131742931));
        ul5Var.s3 = e4;
        c8 e5 = ul5Var.a3.e(4, 2131232102, uo6.L0(ul5Var.c1() ? 2131742824 : fh2.W(ul5Var.R2) ? 2131742926 : 2131742825));
        ul5Var.q3 = e5;
        ul5Var.a3.setPopupItemsSelectorColor(d7c.t0(d7c.Ng));
        ul5Var.a3.getPopupLayout().setFitItems(true);
        int i13 = d7c.Qg;
        e3.d(d7c.t0(i13), d7c.t0(i13));
        e4.d(d7c.t0(i13), d7c.t0(i13));
        ul5Var.f3.d(d7c.t0(i13), d7c.t0(i13));
        ul5Var.g3.d(d7c.t0(i13), d7c.t0(i13));
        v1(ul5Var.h3, d7c.t0(i13));
        int i14 = d7c.eh;
        e5.d(d7c.t0(i14), d7c.t0(i14));
        e.d(d7c.t0(i13), d7c.t0(i13));
        f4.d(d7c.t0(i13), d7c.t0(i13));
        f5.d(d7c.t0(i13), d7c.t0(i13));
        f6.d(d7c.t0(i13), d7c.t0(i13));
        e2.d(d7c.t0(i13), d7c.t0(i13));
        if (ul5Var.S2 != null) {
            ul5Var.Z0();
        }
        if (ul5Var.c1()) {
            ul5Var.h2 = new il5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            ul5Var.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        ul5Var.J1(false);
        ul5Var.G1.getTitleTextView().setOnClickListener(new hi5(ul5Var, (byte) 2));
        lj5 lj5Var = new lj5(ul5Var, launchActivity);
        ul5Var.d4 = lj5Var;
        mj5 mj5Var = new mj5(ul5Var);
        ul5Var.C4 = mj5Var;
        lj5Var.setClipToPadding(false);
        mj5Var.C = false;
        mj5Var.o = k93.f;
        mj5Var.d = (short) 350;
        mj5Var.c = (short) 350;
        mj5Var.e = (short) 350;
        lj5Var.setItemAnimator(mj5Var);
        lj5Var.setOnScrollListener(new nj5(ul5Var));
        lj5Var.setClipChildren(false);
        bi6 bi6Var = new bi6();
        bi6Var.i1(0);
        lj5Var.setLayoutManager(bi6Var);
        am5 am5Var = new am5(dh2Var, ul5Var.a, ul5Var);
        ul5Var.g4 = am5Var;
        lj5Var.setAdapter(am5Var);
        am5Var.F(lj5Var, false);
        lj5Var.setOnItemClickListener(new in9(ul5Var) {
            public final ul5 b;

            {
                this.b = ul5Var;
            }

            @Override
            public final void d(int i62, View view5) {
                byte b2 = r2;
                ul5 ul5Var2 = this.b;
                switch (b2) {
                    case 0:
                        zl5 zl5Var = (zl5) view5;
                        if (zl5Var.getVideoParticipant() == null) {
                            ul5Var2.R0(new eh2(zl5Var.getParticipant(), false));
                            return;
                        } else {
                            ul5Var2.R0(zl5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        bm5 bm5Var = (bm5) view5;
                        if (bm5Var.getParticipant() != null) {
                            ul5Var2.R0(bm5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        lj5Var.setOnItemLongClickListener(new ki5(ul5Var, (byte) 0));
        lj5Var.setVisibility(8);
        lj5Var.i(new Object());
        pj5 pj5Var = new pj5(ul5Var, launchActivity, ul5Var.I1, lj5Var, ul5Var.Q3, ul5Var.S2, this);
        ul5Var.S3 = pj5Var;
        pj5Var.setClipChildren(false);
        am5Var.E(ul5Var.Q3, pj5Var);
        if (ul5Var.e4 != null) {
            ul5Var.f4.G(ul5Var.Q3, pj5Var);
        }
        qj5 qj5Var = new qj5(ul5Var, launchActivity);
        ul5Var.s4 = qj5Var;
        rj5 rj5Var = new rj5(ul5Var, launchActivity, ul5Var.G1, ul5Var.I1, qj5Var);
        ul5Var.k1 = rj5Var;
        rj5Var.setImagesLayerNum(Integer.MAX_VALUE);
        rj5Var.setInvalidateWithParent(true);
        qj5Var.setProfileGalleryView(rj5Var);
        tj5 tj5Var = new tj5(ul5Var, launchActivity);
        ul5Var.r4 = tj5Var;
        tj5Var.setVisibility(8);
        rj5Var.setVisibility(0);
        rj5Var.b(new uj5(ul5Var));
        vj5 vj5Var = new vj5(ul5Var, launchActivity);
        ul5Var.T3 = vj5Var;
        ul5Var.b.addView(pj5Var);
        pj5Var.addView(lj5Var, eff.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ul5Var.n1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        ul5Var.y4 = view5;
        int[] iArr = ul5Var.B4;
        iArr[0] = ul5Var.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, ul5Var.B4);
        ul5Var.A4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        ul5Var.b.addView(view5, eff.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        ul5Var.z4 = view6;
        view6.setBackgroundColor(ul5Var.B4[0]);
        ul5Var.b.addView(view6, eff.e(-1, 0, 83));
        om5 om5Var = new om5(launchActivity);
        ul5Var.U1 = om5Var;
        om5Var.setDelegate(new wj5(ul5Var));
        om5Var.setClickCellDelegate(new xj5(ul5Var));
        dh2 dh2Var2 = ul5Var.S2;
        if (dh2Var2 != null) {
            om5Var.J0(ul5Var.m1.a, dh2Var2.h(false));
        }
        ul5Var.b.addView(om5Var, eff.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        bm6 bm6Var = new bm6(launchActivity);
        ul5Var.j3 = bm6Var;
        bm6Var.setOnContentHeightChanged(new ji5(ul5Var, (byte) 1));
        ul5Var.b.addView(bm6Var, eff.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ul5Var.k3 = new yl6(new yj5(ul5Var));
        kp kpVar = new kp(launchActivity, false, true, true);
        ul5Var.E1 = kpVar;
        kpVar.setGravity(17);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTextColor(-1);
        kpVar.b(0.4f, 320L, k93.h);
        kpVar.setTypeface(cn.o());
        ul5Var.b.addView(ul5Var.n1);
        zj5 zj5Var = new zj5(ul5Var, launchActivity, ul5Var.D1, LaunchActivity.R(), ul5Var.K0);
        ul5Var.z1 = zj5Var;
        zj5Var.N = true;
        zj5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ul5Var.V1)});
        zj5Var.getEditText().setLinkTextColor(-11683585);
        zj5Var.setHint(uo6.L0(2131743377));
        zj5Var.getEditText().addTextChangedListener(new ak5(ul5Var));
        zj5Var.v();
        bk5 bk5Var = new bk5(ul5Var, launchActivity);
        ul5Var.y1 = bk5Var;
        ul5Var.b.addView(bk5Var, eff.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        ul5Var.x1 = frameLayout;
        frameLayout.addView(zj5Var, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(kpVar, eff.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        kpVar.setTranslationY(-cn.M(20.0f));
        ul5Var.b.addView((View) frameLayout, eff.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        ul5Var.B1 = imageView3;
        int i15 = d7c.c6;
        f8c.R(imageView3, d7c.d0(ul5Var.P(i15), 1, -1), null, f8c.M(i15), ul5Var.K0);
        int i16 = d7c.Z6;
        z6c z6cVar = ul5Var.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView3, i16, z6cVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230875);
        imageView3.setOnClickListener(new hi5(ul5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        ul5Var.A1 = imageView4;
        f8c.R(imageView4, d7c.d0(ul5Var.P(i15), 1, -1), null, f8c.M(i15), ul5Var.K0);
        f8c.s(imageView4, d7c.p6, ul5Var.K0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231469);
        imageView4.setOnClickListener(new hi5(ul5Var, (byte) 4));
        frameLayout.addView(imageView3, eff.e(48, 48, 85));
        frameLayout.addView(imageView4, eff.e(48, 48, 85));
        ul5Var.b.addView(vj5Var);
        tj5Var.addView(rj5Var, eff.c(-1.0f, -1));
        tj5Var.addView(qj5Var, eff.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ul5Var.b.addView(tj5Var, eff.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        ul5Var.z0(false);
        ul5Var.H1.f();
        if (u5) {
            ul5Var.f4.I(ul5Var.e4, false);
        }
        ul5Var.B2 = ul5Var.H1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            ul5Var.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (fh2.T(ul5Var.R2) && (chat2 = ul5Var.R2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            ul5Var.b.addView(textView, eff.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            t58 t58Var = new t58(launchActivity);
            t58Var.setTextColor(-1);
            t58Var.setSelectorColor(-9598483);
            t58Var.setTextOffset(cn.M(10.0f));
            t58Var.setItemCount(5);
            ?? t58Var2 = new t58(launchActivity);
            t58Var2.setItemCount(5);
            t58Var2.setTextColor(-1);
            t58Var2.setSelectorColor(-9598483);
            t58Var2.setTextOffset(-cn.M(10.0f));
            ?? t58Var3 = new t58(launchActivity);
            t58Var3.setItemCount(5);
            t58Var3.setTextColor(-1);
            t58Var3.setSelectorColor(-9598483);
            t58Var3.setTextOffset(-cn.M(34.0f));
            gk5 gk5Var = new gk5(launchActivity);
            ul5Var.L1 = gk5Var;
            gk5Var.setLines(1);
            gk5Var.setSingleLine(true);
            gk5Var.setEllipsize(TextUtils.TruncateAt.END);
            gk5Var.setGravity(17);
            gk5Var.setTextColor(-1);
            gk5Var.setTypeface(cn.o());
            gk5Var.setTextSize(1, 14.0f);
            ul5Var.b.addView(gk5Var, eff.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            gk5Var.setOnClickListener(new li5(ul5Var, t58Var, t58Var2, t58Var3, chat, k5Var, inputPeer2, (byte) 0));
            ik5 ik5Var = new ik5(launchActivity2, t58Var, t58Var2, t58Var3);
            ul5Var.J1 = ik5Var;
            ik5Var.setWeightSum(1.0f);
            ik5Var.setOrientation(0);
            ul5Var.b.addView(ik5Var, eff.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            ik5Var.addView(t58Var, eff.l(0.5f, 0, 270));
            t58Var.setMinValue(0);
            t58Var.setMaxValue(365);
            t58Var.setWrapSelectorWheel(false);
            t58Var.setFormatter(new op0(currentTimeMillis, calendar, i17, (byte) 1));
            ov ovVar = new ov(this, t58Var, (Object) t58Var2, (Object) t58Var3, (byte) 12);
            t58Var.setOnValueChangedListener(ovVar);
            t58Var2.setMinValue(0);
            t58Var2.setMaxValue(23);
            ik5Var.addView((View) t58Var2, eff.l(0.2f, 0, 270));
            t58Var2.setFormatter(new bf5((byte) 5));
            t58Var2.setOnValueChangedListener(ovVar);
            t58Var3.setMinValue(0);
            t58Var3.setMaxValue(59);
            t58Var3.setValue(0);
            t58Var3.setFormatter(new bf5((byte) 6));
            ik5Var.addView((View) t58Var3, eff.l(0.3f, 0, 270));
            t58Var3.setOnValueChangedListener(ovVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            t58Var.setValue(i18 != i19 ? 1 : 0);
            t58Var3.setValue(i20);
            t58Var2.setValue(i21);
            ul5Var = this;
            el.g(gk5Var, textView, 0L, 604800L, 2, t58Var, t58Var2, t58Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        jk5 jk5Var = new jk5(ul5Var, (ViewGroup) ul5Var.getWindow().getDecorView(), ul5Var.b);
        ul5Var.U3 = jk5Var;
        jk5Var.E = new kk5(ul5Var);
        rj5Var.setPinchToZoomHelper(jk5Var);
        ul5Var.q1.setOnClickListener(new View.OnClickListener(ul5Var) {
            public final ul5 b;

            {
                this.b = ul5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                ul5 ul5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = ul5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ul5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                ul5Var2.b2[0].d(1, false);
                                if (ul5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    lk5 lk5Var = new lk5(ul5Var2, launchActivity3, z22);
                                    ul5Var2.s2 = lk5Var;
                                    lk5Var.setBottomPadding(ul5Var2.b.getPaddingBottom());
                                    ul5Var2.c.addView(ul5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            ul5Var2.H1(true, false);
                            ul5Var2.G1(false);
                            ul5Var2.S2.B();
                            ul5Var2.z0(true);
                            ul5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        pj5 pj5Var2 = ul5Var2.S3;
                        x04 x04Var = pj5Var2.l0;
                        if (pj5Var2.k0) {
                            cn.r(x04Var);
                        }
                        cn.h3(x04Var, 3000L);
                        pj5Var2.k0 = true;
                        dh2 dh2Var22 = ul5Var2.S2;
                        if (dh2Var22 != null && !dh2Var22.k()) {
                            ul5Var2.A1();
                            ul5.h1(launchActivity3, new ji5(ul5Var2, (byte) 5), false, false);
                            return;
                        }
                        ul5Var2.dismiss();
                        return;
                }
            }
        });
        ul5Var.F1(false);
        ul5Var.A1();
        ul5Var.G1(false);
        ul5Var.H1(false, false);
        ul5Var.q1(0.0f);
        ul5Var.I1();
        ul5Var.b.addView(new FrameLayout(launchActivity2), eff.e(-1, 200, 87));
        ul5Var.t1.setOnClickListener(new hi5(ul5Var, (byte) 5));
        ul5Var.F0();
        slf.a(ul5Var.q1);
        slf.a(ul5Var.r1);
        slf.a(ul5Var.o1);
        slf.a(ul5Var.p1);
        slf.a(ul5Var.u1);
        slf.a(ul5Var.s1);
        slf.a(ul5Var.t1);
        ViewGroup viewGroup2 = ul5Var.b;
        ki5 ki5Var = new ki5(ul5Var, (byte) 1);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(viewGroup2, ki5Var);
    }

    public static void O0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        ul5 ul5Var;
        TLRPC.GroupCall groupCall;
        dh2 dh2Var;
        if (r5 == null && f8a.T0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (dh2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = dh2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !dh2Var.k()) {
                        if (f8a.T0 == null && launchActivity != null) {
                            f8a f8aVar = new f8a(launchActivity, k5Var, dh2Var, cq7.w1(k5Var.a).O0(Long.valueOf(dh2Var.c)));
                            f8a.T0 = f8aVar;
                            f8aVar.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat O0 = cq7.w1(k5Var.a).O0(Long.valueOf(dh2Var.c));
                    dh2Var.b(true);
                    ul5Var = new ul5(launchActivity, k5Var, dh2Var, O0, null, z, str);
                    r5 = ul5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                dh2 i1 = cq7.w1(k5Var.a).i1(chat.id, false, null);
                if (i1 == null || (groupCall = i1.b) == null || !groupCall.rtmp_stream || i1.k()) {
                    launchActivity2 = launchActivity;
                    ul5 ul5Var2 = new ul5(launchActivity2, k5Var, i1, chat, inputPeer, z, str);
                    r5 = ul5Var2;
                    ul5Var = ul5Var2;
                } else {
                    return;
                }
            }
            ul5Var.a2 = launchActivity2;
            cn.g3(new vs3((byte) 11));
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
                return uo6.M0(2131742948, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return uo6.M0(2131742946, null);
            } else {
                return uo6.M0(2131742945, null);
            }
        }
        return uo6.M0(2131742944, null);
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return uo6.a0(null, null, 2131742942, str);
            }
            return uo6.M0(2131742943, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return uo6.M0(2131742941, null);
            }
            return uo6.M0(2131742940, null);
        } else {
            return uo6.M0(2131742939, null);
        }
    }

    public static String X0() {
        String[] strArr = l44.h[(int) Math.floor(Math.random() * 8.0d)];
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
            dh2 dh2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && fh2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                ef efVar = alertDialog$Builder.a;
                if (isConference) {
                    efVar.V = uo6.M0(2131742913, null);
                    efVar.X = uo6.M0(2131742914, null);
                } else if (fh2.W(chat)) {
                    efVar.V = uo6.M0(2131742916, null);
                    efVar.X = uo6.M0(2131742917, null);
                } else {
                    efVar.V = uo6.M0(2131742806, null);
                    efVar.X = uo6.M0(2131742807, null);
                }
                sharedInstance.getAccount();
                hl2[] hl2VarArr = new hl2[1];
                LinearLayout j = hd9.j(context, 1);
                if (!sharedInstance.isConference() || (dh2Var != null && (groupCall = dh2Var.b) != null && groupCall.creator)) {
                    hl2 hl2Var = new hl2(context, 1);
                    hl2VarArr[0] = hl2Var;
                    hl2Var.setBackground(d7c.L0(false));
                    if (z) {
                        hl2VarArr[0].setTextColor(d7c.v0(null, d7c.d5, false));
                    } else {
                        hl2VarArr[0].setTextColor(d7c.v0(null, d7c.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) hl2VarArr[0].getCheckBoxView();
                        int i = d7c.ah;
                        int i2 = d7c.Yg;
                        int i3 = d7c.Wg;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    hl2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        hl2VarArr[0].e(uo6.M0(2131742915, null), "", false, false, false);
                    } else if (fh2.W(chat)) {
                        hl2VarArr[0].e(uo6.M0(2131742918, null), "", false, false, false);
                    } else {
                        hl2VarArr[0].e(uo6.M0(2131742808, null), "", false, false, false);
                    }
                    hl2 hl2Var2 = hl2VarArr[0];
                    if (uo6.a0) {
                        M = cn.M(16.0f);
                    } else {
                        M = cn.M(8.0f);
                    }
                    if (uo6.a0) {
                        M2 = cn.M(8.0f);
                    } else {
                        M2 = cn.M(16.0f);
                    }
                    hl2Var2.setPadding(M, 0, M2, 0);
                    j.addView(hl2VarArr[0], eff.o(-1, -2));
                    hl2VarArr[0].setOnClickListener(new fg(hl2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                efVar.M = d7c.Yg;
                alertDialog$Builder.j(uo6.M0(2131742809, null), new tq1(dh2Var, hl2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                if (z) {
                    efVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        efVar.getWindow().setType(2038);
                    } else {
                        efVar.getWindow().setType(2003);
                    }
                    efVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    efVar.k(d7c.v0(null, d7c.dh, false));
                }
                efVar.show();
                if (!z) {
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        f8c.X(textView, d7c.eh, null);
                    }
                    efVar.p(d7c.v0(null, d7c.Qg, false));
                    return;
                }
                return;
            }
            m1(dh2Var, false, selfId, runnable);
        }
    }

    public static void m1(dh2 dh2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (dh2Var != null) {
            ArrayList arrayList = dh2Var.f;
            ArrayList arrayList2 = dh2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(j);
            if (groupCallParticipant != null) {
                dh2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                dh2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (qh7.F1(((eh2) arrayList.get(i)).a.peer) == qh7.F1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = dh2Var.b;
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
        v28.e().k(v28.w2, new Object[0]);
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
        return false;
    }

    public final void A0(bm5 bm5Var, boolean z) {
        if (!this.L) {
            if (z) {
                if (bm5Var.getRenderer() == null) {
                    bm5Var.setRenderer(um5.c(this.Q3, this.S3, bm5Var, null, null, bm5Var.getParticipant(), this.S2, this));
                }
            } else if (bm5Var.getRenderer() != null) {
                bm5Var.getRenderer().setPrimaryView(null);
                bm5Var.setRenderer(null);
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
        dh2 dh2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        dh2 dh2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (dh2Var2 == null || dh2Var2.k()) {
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
        TLRPC.Chat O02 = cq7.w1(k5Var.a).O0(Long.valueOf(V0()));
        if (O02 != null) {
            this.R2 = O02;
        }
        boolean y = fh2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (!y && (((fh2.T(this.R2) && ((chat2 = this.R2) == null || !chat2.megagroup)) || (!fh2.t0(this.R2) && !fh2.y(3, this.R2))) && (!fh2.T(this.R2) || (chat = this.R2) == null || chat.megagroup || !fh2.t0(chat)))) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
        dh2 dh2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (dh2Var3 != null && (groupCall2 = dh2Var3.b) != null && groupCall2.can_change_messages_enabled) {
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(qh7.F1(this.t2));
        dh2 dh2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (dh2Var4 != null && !dh2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (xwa.E0) {
            i = 2131232276;
        } else {
            i = 2131232275;
        }
        c8Var4.setIcon(i);
        if (xwa.E0) {
            i2 = 2131742725;
        } else {
            i2 = 2131742726;
        }
        c8Var4.setSubtext(uo6.M0(i2, null));
        dh2 dh2Var5 = this.S2;
        if (dh2Var5 != null && !dh2Var5.k() && DictationAsr.a0()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i3);
        boolean a = yl6.a();
        this.i3.a(a, false);
        if (a) {
            i4 = 2131744763;
        } else {
            i4 = 2131744764;
        }
        c8Var5.setSubtext(uo6.M0(i4, null));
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
            ql5 ql5Var = this.V2;
            ql5Var.f = z4;
            ql5Var.d = 1.0f;
            ql5Var.invalidateSelf();
            boolean z5 = this.S2.w;
            ji5 ji5Var = this.w3;
            if (z5) {
                if (ji5Var == null) {
                    ji5 ji5Var2 = new ji5(this, (byte) 6);
                    this.w3 = ji5Var2;
                    cn.h3(ji5Var2, 1000L);
                }
                c8Var8.setText(uo6.M0(2131742768, null));
            } else {
                if (ji5Var != null) {
                    cn.r(ji5Var);
                    this.w3 = null;
                }
                c8Var8.setText(uo6.M0(2131742793, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(uo6.M0(2131742879, null), 2131232368, null);
            } else {
                c8Var9.k(uo6.M0(2131742881, null), 2131232367, null);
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
                    c8Var9.k(uo6.M0(2131742879, null), 2131232368, null);
                    c8Var9.setContentDescription(uo6.M0(2131742879, null));
                } else {
                    c8Var9.k(uo6.M0(2131742881, null), 2131232367, null);
                    c8Var9.setContentDescription(uo6.M0(2131742881, null));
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
        if (c1() && ((dh2Var = this.S2) == null || (groupCall = dh2Var.b) == null || !groupCall.creator)) {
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
            long F1 = qh7.F1(this.t2);
            boolean D = im3.D(F1);
            int i7 = k5Var.a;
            if (D) {
                O0 = cq7.w1(i7).b2(Long.valueOf(F1));
            } else {
                O0 = cq7.w1(i7).O0(Long.valueOf(-F1));
            }
            l5Var.setObject(O0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.R2;
        if (chat3 != null && !fh2.W(chat3) && e1() && c8Var.getVisibility() == 8) {
            t7Var.setVisibility(8);
        } else {
            t7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != cn.M(96.0f)) {
            layoutParams.rightMargin = cn.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(cn.M(48.0f) << 1);
    }

    @Override
    public final boolean B() {
        return !this.S3.b;
    }

    public final int B0() {
        dl5 dl5Var = this.I1;
        int childCount = dl5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = dl5Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void B1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.B1():void");
    }

    public final boolean C0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            dh2 dh2Var = this.S2;
            if (dh2Var != null && (groupCall = dh2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return fh2.w(14, this.R2);
    }

    public final void C1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        dh2 dh2Var;
        if (this.k3 != null) {
            int i = 0;
            if (yl6.a() && (dh2Var = this.S2) != null && !dh2Var.k() && r5 == this) {
                z = true;
            } else {
                z = false;
            }
            yl6 yl6Var = this.k3;
            if (z) {
                if (!yl6Var.d) {
                    final yl6 yl6Var2 = this.k3;
                    Context context = getContext();
                    int i2 = this.m1.a;
                    TLRPC.Chat chat = this.R2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!yl6Var2.d) {
                        yl6Var2.d = true;
                        final z63 w0 = DictationAsr.w0(yt3.f(context, i2, j));
                        boolean M = DictationAsr.M();
                        yl6Var2.c = M;
                        if (M) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                dt3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        dt3 dt3Var = k0[i3];
                                        if (DictationAsr.N(dt3Var) && DictationAsr.V(dt3Var)) {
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
                        if (yl6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        hd9.r(str, sb);
                        DictationAsr.O0((dt3) w0.b, false, new et3() {
                            @Override
                            public final void a(boolean z3) {
                                yl6 yl6Var3 = yl6.this;
                                z63 z63Var = w0;
                                if (!yl6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    yl6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new mc6(yl6Var3, z63Var, (byte) 18), "LiveCaptions");
                                yl6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (yl6Var.d) {
                yl6 yl6Var3 = this.k3;
                if (yl6Var3.d) {
                    yl6Var3.d = false;
                    Thread thread = yl6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        yl6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                bm6 bm6Var = this.j3;
                bm6Var.getClass();
                ArrayList arrayList = new ArrayList(bm6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    am6 am6Var = (am6) obj;
                    bm6Var.a.remove(am6Var);
                    bm6Var.removeView(am6Var);
                }
            }
        }
    }

    @Override
    public final void D() {
        LaunchActivity launchActivity;
        dh2 dh2Var;
        dh2 dh2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        pj5 pj5Var = this.S3;
        if (pj5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((um5) arrayList2.get(i)).f();
                pj5Var.removeView((View) arrayList2.get(i));
                ((um5) arrayList2.get(i)).e();
                ((um5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (pj5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(pj5Var);
            }
        }
        yl6 yl6Var = this.k3;
        if (yl6Var.d) {
            yl6Var.d = false;
            Thread thread = yl6Var.e;
            if (thread != null) {
                thread.interrupt();
                yl6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.D();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        bn5.k(getContext());
        dh2 dh2Var3 = this.S2;
        if (dh2Var3 != null) {
            ArrayList arrayList3 = dh2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            dh2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.n2 && (launchActivity = this.a2) != null && !launchActivity.isFinishing() && (dh2Var = this.S2) != null) {
            LaunchActivity launchActivity2 = this.a2;
            k5 k5Var = this.m1;
            long j = dh2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (dh2Var2 = sharedInstance.groupCall) != null && (groupCall = dh2Var2.b) != null && groupCall.id == j) {
                O0(launchActivity2, k5Var, null, null, false, null);
            } else {
                v28.e().a(new uk5(j, launchActivity2, k5Var), v28.w2);
            }
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            cn.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void D1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.D1(int, boolean):void");
    }

    public final void E0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.E0():void");
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        dh2 dh2Var = this.S2;
        int i = currentTime - dh2Var.b.record_start_date;
        boolean z = dh2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(cn.h0(i, false, false));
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
        ik5 ik5Var = this.J1;
        if ((ik5Var == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (ik5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            hj5 hj5Var = this.n4;
            cn.r(hj5Var);
            hj5Var.run();
            dh2 dh2Var = this.S2;
            dl5 dl5Var = this.I1;
            if (dh2Var != null && !dh2Var.k()) {
                dl5Var.setVisibility(0);
            } else {
                dl5Var.setVisibility(4);
            }
            boolean W = fh2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(uo6.M0(2131742933, null));
            } else {
                c8Var.setText(uo6.M0(2131742840, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (k93.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            k93 k93Var = k93.f;
            this.O2 = k93Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * k93Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        ik5Var.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        cl5 cl5Var = this.N1;
        cl5Var.setAlpha(f);
        cl5Var.setScaleX(interpolation);
        cl5Var.setScaleY(interpolation);
        gk5 gk5Var = this.L1;
        gk5Var.setScaleX(f3);
        gk5Var.setScaleY(f3);
        gk5Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != ik5Var.getVisibility()) {
            ik5Var.setVisibility(i);
            gk5Var.setVisibility(i);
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
        ck5 ck5Var = this.x1;
        ck5Var.setAlpha(f);
        bk5 bk5Var = this.y1;
        bk5Var.setAlpha(f);
        if (ck5Var.getVisibility() != i) {
            ck5Var.setVisibility(i);
            bk5Var.setVisibility(i);
            if (i == 8) {
                zj5 zj5Var = this.z1;
                if (zj5Var.isFocused()) {
                    zj5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        i8d i8dVar = this.r1;
        if (i8dVar != null && i8dVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            cj5 cj5Var = this.n1;
            boolean z5 = false;
            if (sharedInstance == null) {
                i8dVar.c(2131232450, -1, 0, 0.3f, true, uo6.M0(2131742882, null), false, z);
                if (!fh2.t0(this.R2) && (!fh2.N(this.R2) || !fh2.w(3, this.R2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                vl5 vl5Var = (vl5) cj5Var.c.get(i8dVar);
                if (vl5Var != null) {
                    vl5Var.d.a(z4, z);
                    i8dVar.setEnabled(z4);
                }
                i8dVar.b(true, false);
                return;
            }
            vl5 vl5Var2 = (vl5) cj5Var.c.get(i8dVar);
            if (vl5Var2 != null) {
                vl5Var2.d.a(true, z);
                i8dVar.setEnabled(true);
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
                i8dVar.c(2131230920, -1, 0, 0.1f, true, uo6.M0(2131742948, null), false, z);
            } else if (z3) {
                i8dVar.c(2131230928, -1, 0, 0.3f, true, uo6.M0(2131742684, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                i8dVar.c(2131230923, -1, 0, 0.1f, true, uo6.M0(2131742946, null), false, z);
            } else {
                i8dVar.c(2131230928, -1, 0, 0.1f, true, uo6.M0(2131742684, null), false, z);
            }
            i8dVar.b(z3, z);
            U0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231095;
            } else {
                i = 2131231177;
            }
            if (this.S1 != i) {
                this.S1 = i;
                cn.P3(this.T1, i);
            }
            i8d i8dVar2 = this.p1;
            if (i8dVar2.getVisibility() == 0) {
                i8dVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                if (U0() != 1) {
                    z5 = true;
                }
                i8dVar2.b(z5, z);
            }
        }
    }

    public final void H0() {
        int i;
        bl9 bl9Var = this.C1;
        if (bl9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            bl9Var.setAlpha(f);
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
            bl9 bl9Var2 = this.C1;
            if (!bl9Var2.R0 && f == 1.0f) {
                bl9Var2.R0 = true;
            }
        }
    }

    public final void H1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.H1(boolean, boolean):void");
    }

    public final void I0() {
        boolean z = u5;
        cj5 cj5Var = this.n1;
        if (z) {
            cj5Var.setTranslationX(0.0f);
            cj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        ep0 ep0Var = this.n5;
        if (z2) {
            cj5Var.setTranslationX(ep0Var.e * cn.M(94.0f));
            cj5Var.setTranslationY(0.0f);
            return;
        }
        cj5Var.setTranslationX(0.0f);
        cj5Var.setTranslationY(ep0Var.e * cn.M(94.0f));
    }

    public final void I1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat O0;
        TLRPC.User user;
        nk5 nk5Var = this.G1;
        if (nk5Var != null && this.S2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
                long j = this.S2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.P.f(j);
                if (!groupCallParticipant.self) {
                    pj5 pj5Var = this.S3;
                    pj5Var.getClass();
                    if (pj5Var.x.get(qh7.F1(groupCallParticipant.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                        long F1 = qh7.F1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = cq7.w1(i4).b2(Long.valueOf(F1));
                                O0 = null;
                            } else {
                                O0 = cq7.w1(i4).O0(Long.valueOf(F1));
                                user = null;
                            }
                            if (user != null || O0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(lvc.k(user, true), new vrc(cn.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new vrc(cn.o()), 0);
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
                String J0 = uo6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                nk5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            q4b subtitleTextView = nk5Var.getSubtitleTextView();
            if (e1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(uo6.G(this.S2.b.participants_count + ((!this.H1.P && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.l4) {
                this.l4 = z;
                nk5Var.invalidate();
                float f3 = 0.0f;
                nk5Var.getSubtitleTextView().setPivotX(0.0f);
                nk5Var.getSubtitleTextView().setPivotY(nk5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = nk5Var.getSubtitleTextView().animate();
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
                cn.V3(nk5Var.getAdditionalSubtitleTextView(), this.l4);
            }
        }
    }

    public final void J0() {
        boolean z = u5;
        lj5 lj5Var = this.d4;
        if (z) {
            lj5Var.setTranslationX(0.0f);
            lj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        ep0 ep0Var = this.n5;
        if (z2) {
            lj5Var.setTranslationX(ep0Var.e * cn.M(94.0f));
            lj5Var.setTranslationY(0.0f);
            return;
        }
        lj5Var.setTranslationX(0.0f);
        lj5Var.setTranslationY(ep0Var.e * cn.M(94.0f));
    }

    public final void J1(boolean z) {
        dh2 dh2Var = this.S2;
        gj5 gj5Var = this.W2;
        if (dh2Var == null) {
            if (fh2.W(this.R2)) {
                gj5Var.b(uo6.M0(2131742907, null), z);
                return;
            } else {
                gj5Var.b(uo6.M0(2131742786, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(dh2Var.b.title);
        nk5 nk5Var = this.G1;
        if (!isEmpty) {
            if (!this.S2.b.title.equals(nk5Var.getTitle())) {
                dh2 dh2Var2 = this.S2;
                nk5 nk5Var2 = this.G1;
                if (z) {
                    nk5Var2.S(dh2Var2.b.title, true, 180L, null);
                    nk5Var.getTitleTextView().setOnClickListener(new hi5(this, (byte) 7));
                } else {
                    nk5Var2.setTitle(dh2Var2.b.title);
                }
                gj5Var.b(this.S2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.R2;
            if (chat != null && !chat.title.equals(nk5Var.getTitle())) {
                TLRPC.Chat chat2 = this.R2;
                nk5 nk5Var3 = this.G1;
                if (z) {
                    nk5Var3.S(chat2.title, true, 180L, null);
                    nk5Var.getTitleTextView().setOnClickListener(new hi5(this, (byte) 8));
                } else {
                    nk5Var3.setTitle(chat2.title);
                }
                if (fh2.W(this.R2)) {
                    if (e1()) {
                        gj5Var.b(this.R2.title, z);
                    } else {
                        gj5Var.b(uo6.M0(2131742892, null), z);
                    }
                } else {
                    gj5Var.b(uo6.M0(2131742751, null), z);
                }
            } else if (this.R2 == null) {
                nk5Var.setTitle(uo6.M0(2131751746, null));
                gj5Var.b(uo6.M0(2131751746, null), z);
            }
        }
        q4b titleTextView = nk5Var.getTitleTextView();
        if (this.S2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new rl5(titleTextView));
                TextView textView = gj5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new rl5(textView), (Drawable) null);
                TextView nextTextView = gj5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new rl5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            gj5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            gj5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void K0() {
        float M;
        int i;
        float f = this.p5.f;
        qpd qpdVar = this.v3;
        float f2 = -((qpdVar.d() - this.b.getPaddingBottom()) + f + (cn.M(68.0f) * this.o5.e) + cn.M(10.0f));
        if (u5) {
            M = (1.0f - this.q5.e) * cn.M(-91.0f);
        } else if (t5) {
            M = 0.0f;
        } else {
            M = ((this.n5.e * cn.M(94.0f)) - (cn.M(104.0f) * this.S3.c)) - cn.M(91.0f);
        }
        float V1 = cn.V1(M, f2, qpdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - cn.M(250.0f));
        bm6 bm6Var = this.j3;
        if (bm6Var != null) {
            i = bm6Var.getContentHeight();
            bm6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f3 = i;
        om5 om5Var = this.U1;
        om5Var.setTranslationY(V1 - f3);
        om5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void K1() {
        float f;
        y41 y41Var;
        boolean z;
        if (this.H != null) {
            int M = cn.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.u0) - cn.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.H;
            nk5 nk5Var = this.G1;
            frameLayout.setTranslationY(cn.V1(((-frameLayout.getTop()) - this.H.getHeight()) + paddingTop + cn.M(10.0f), nk5Var.getY() + (-this.H.getTop()) + nk5Var.getHeight(), f));
            u51 u51Var = u51.x;
            if (u51Var != null && (y41Var = u51Var.e) != null && y41Var.getParent() != null && y41Var.getParent().getParent() == this.H) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                y41Var.setTop(z);
            }
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * cn.M(64.0f)));
        }
    }

    public final void M0() {
        boolean z;
        float f = this.o5.e;
        float V1 = cn.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(cn.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float V12 = cn.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(cn.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void N0() {
        um5 um5Var = this.N4;
        if (um5Var != null) {
            um5Var.a.setRoundCorners(cn.M(8.0f));
            um5 um5Var2 = this.N4;
            um5Var2.h = false;
            um5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        io5 io5Var = this.L4;
        if (io5Var != null && !this.P4 && io5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        io5 io5Var2 = this.L4;
        if (io5Var2 != null) {
            io5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        zl5 zl5Var = this.O4;
        if (zl5Var != null) {
            zl5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = d7c.th;
            iArr[0] = d7c.v0(null, i2, false);
            iArr[1] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.uh, false), d7c.v0(null, d7c.ih, false));
            iArr[2] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = d7c.v0(null, d7c.sh, false);
            iArr[1] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.hh, false), d7c.v0(null, d7c.ih, false));
            iArr[2] = d7c.v0(null, d7c.gh, false);
        } else if (i == 1) {
            iArr[0] = d7c.v0(null, d7c.ph, false);
            iArr[1] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.kh, false), d7c.v0(null, d7c.lh, false));
            iArr[2] = d7c.v0(null, d7c.jh, false);
        } else if (d1(i)) {
            iArr[0] = d7c.v0(null, d7c.Th, false);
            iArr[1] = d7c.v0(null, d7c.Uh, false);
            iArr[2] = d7c.v0(null, d7c.Vh, false);
        } else {
            int i3 = d7c.th;
            iArr[0] = d7c.v0(null, i3, false);
            iArr[1] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.vh, false), d7c.v0(null, d7c.wh, false));
            iArr[2] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = mr2.f(0.5f, d7c.v0(null, d7c.Rh, false), d7c.v0(null, d7c.Th, false));
        } else if (i == 1) {
            iArr[3] = mr2.f(0.75f, d7c.v0(null, d7c.kh, false), mr2.f(0.5f, d7c.v0(null, d7c.oh, false), d7c.v0(null, d7c.qh, false)));
        } else {
            iArr[3] = mr2.f(0.5f, d7c.v0(null, d7c.sh, false), d7c.v0(null, d7c.rh, false));
        }
    }

    public final void R0(eh2 eh2Var) {
        eh2 eh2Var2;
        if (eh2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            pj5 pj5Var = this.S3;
            if (pj5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            dl5 dl5Var = this.I1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    dl5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                ArrayList arrayList = new ArrayList();
                bo5 bo5Var = this.f4;
                ArrayList arrayList2 = this.Q3;
                ArrayList arrayList3 = this.R3;
                if (eh2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        um5 um5Var = (um5) arrayList3.get(i2);
                        bm5 bm5Var = um5Var.c;
                        if (bm5Var != null) {
                            bm5Var.setRenderer(null);
                            zl5 zl5Var = um5Var.d;
                            if (zl5Var != null) {
                                zl5Var.setRenderer(null);
                            }
                            bm5 bm5Var2 = um5Var.e;
                            if (bm5Var2 != null) {
                                bm5Var2.setRenderer(null);
                            }
                            arrayList.add(um5Var.x);
                            um5Var.b(false);
                            um5Var.animate().alpha(0.0f).setListener(new mk5(this, um5Var, (byte) 0));
                        }
                    }
                    this.E4 = false;
                    bo5Var.H(this.e4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        um5 um5Var2 = (um5) arrayList3.get(i3);
                        if (um5Var2.e != null && ((eh2Var2 = um5Var2.x) == null || !eh2Var2.equals(eh2Var))) {
                            arrayList.add(um5Var2.x);
                            um5Var2.b(false);
                            zl5 zl5Var2 = um5Var2.d;
                            if (zl5Var2 != null) {
                                zl5Var2.setRenderer(null);
                            }
                            bm5 bm5Var3 = um5Var2.c;
                            if (bm5Var3 != null) {
                                bm5Var3.setRenderer(null);
                            }
                            um5Var2.animate().alpha(0.0f).setListener(new mk5(this, um5Var2, (byte) 1));
                        }
                    }
                    this.E4 = true;
                    bo5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        cn.g3(new af5(this, arrayList, (byte) 3));
                    }
                }
                ViewTreeObserver viewTreeObserver = dl5Var.getViewTreeObserver();
                is1 is1Var = new is1(this, eh2Var, !pj5Var.b);
                this.h4 = is1Var;
                viewTreeObserver.addOnPreDrawListener(is1Var);
                return;
            }
            if (onPreDrawListener != null) {
                dl5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            if (eh2Var != null) {
                lj5 lj5Var = this.d4;
                if (lj5Var.getVisibility() != 0) {
                    lj5Var.setVisibility(0);
                    am5 am5Var = this.g4;
                    am5Var.G(lj5Var, false);
                    this.k2 = true;
                    if (!pj5Var.b) {
                        ArrayList arrayList4 = am5Var.e;
                        bi6 bi6Var = (bi6) lj5Var.getLayoutManager();
                        if (bi6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((eh2) arrayList4.get(i)).equals(eh2Var)) {
                                    bi6Var.g1(i, cn.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = dl5Var.getViewTreeObserver();
                    y yVar = new y(this, eh2Var, (byte) 3);
                    this.h4 = yVar;
                    viewTreeObserver2.addOnPreDrawListener(yVar);
                    return;
                }
                pj5Var.h(eh2Var);
                cn.Z3(lj5Var);
            } else if (dl5Var.getVisibility() != 0) {
                dl5Var.setVisibility(0);
                z0(false);
                this.k2 = true;
                ViewTreeObserver viewTreeObserver3 = dl5Var.getViewTreeObserver();
                sk5 sk5Var = new sk5(this, (byte) 0);
                this.h4 = sk5Var;
                viewTreeObserver3.addOnPreDrawListener(sk5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = dl5Var.getViewTreeObserver();
                sk5 sk5Var2 = new sk5(this, (byte) 1);
                this.h4 = sk5Var2;
                viewTreeObserver4.addOnPreDrawListener(sk5Var2);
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
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(V0()));
        if (O0 != null && !fh2.t0(O0)) {
            TLRPC.ChatFull P0 = cq7.w1(i2).P0(V0());
            String K = fh2.K(this.R2, false);
            if (!TextUtils.isEmpty(K)) {
                str = jz6.p(cq7.w1(i2).S2, "/", K, new StringBuilder());
            } else if (P0 != null && (tL_chatInviteExported = P0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                tLMethod_messages_exportChatInvite.peer = cq7.p1(this.R2);
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new am1(this, P0, z, (byte) 4));
                return;
            }
            k1(null, str, true, z);
        } else if (this.S2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                dh2 dh2Var = this.S2;
                tLMethod_phone_exportGroupCallInvite.call = dh2Var.h(dh2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod_phone_exportGroupCallInvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new pi5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            pj5 pj5Var = this.S3;
            if (pj5Var.b) {
                return pj5Var.getUndoView();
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
            dh2 dh2Var = this.S2;
            if (dh2Var == null) {
                dh2 dh2Var2 = sharedInstance.groupCall;
                this.S2 = dh2Var2;
                this.g4.c = dh2Var2;
                this.S3.setGroupCall(dh2Var2);
                dh2Var = this.S2;
                this.f4.c = dh2Var;
            }
            om5 om5Var = this.U1;
            if (om5Var != null) {
                om5Var.J0(this.m1.a, dh2Var.h(false));
            }
            this.G1.setTitleRightMargin(cn.M(48.0f) << 1);
            ArrayList arrayList = this.S2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            cl5 cl5Var = this.N1;
            if (cl5Var != null && cl5Var.getVisibility() == 0) {
                this.s1.c(2131230922, -1, d7c.v0(null, d7c.mh, false), 0.3f, false, uo6.M0(2131742809, null), false, true);
                G1(true);
                if (fh2.W(this.R2)) {
                    i = 2131742926;
                } else {
                    i = 2131742825;
                }
                this.q3.setText(uo6.M0(i, null));
                dl5 dl5Var = this.I1;
                dl5Var.setVisibility(0);
                t7 t7Var = this.b3;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dl5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dl5Var, View.TRANSLATION_Y, cn.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cl5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cl5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(cl5Var, property, 0.0f);
                q4b q4bVar = this.M1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(q4bVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(q4bVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(q4bVar, property, 0.0f);
                q4b q4bVar2 = this.O1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(q4bVar2, property2, 0.0f), ObjectAnimator.ofFloat(q4bVar2, property3, 0.0f), ObjectAnimator.ofFloat(q4bVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(k93.g);
                animatorSet.addListener(new tk5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            k5 k5Var = this.m1;
            TLRPC.User b2 = cq7.w1(k5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                ef[] efVarArr = {new ef(3, null, getContext())};
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = new TLMethod_phone_inviteToGroupCall();
                dh2 dh2Var = this.S2;
                tLMethod_phone_inviteToGroupCall.call = dh2Var.h(dh2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = b2.id;
                tL_inputUser.access_hash = b2.access_hash;
                tLMethod_phone_inviteToGroupCall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_inviteToGroupCall, new ui5(this, j, efVarArr, b2, z, tLMethod_phone_inviteToGroupCall));
                if (sendRequest != 0) {
                    cn.h3(new tf5(this, efVarArr, sendRequest, (byte) 1), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        float f;
        int M = cn.M(74.0f);
        float f2 = this.r2 - M;
        if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - cn.M(14.0f)));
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
        eh2 eh2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = v28.x2;
        dl5 dl5Var = this.I1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            dh2 dh2Var = this.S2;
            if (dh2Var != null && dh2Var.b.id == l.longValue()) {
                dh2 dh2Var2 = this.S2;
                if (dh2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.l2 > 0L ? 1 : (this.l2 == 0L ? 0 : -1));
                k5 k5Var = this.m1;
                if (i9 == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !dh2Var2.k())) {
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
                        rk4.g(th, true);
                    }
                    this.l2 = SystemClock.elapsedRealtime();
                    cn.h3(new ji5(this, (byte) 3), 3000L);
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
                int childCount = dl5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = dl5Var.getChildAt(i10);
                    if (childAt instanceof io5) {
                        ((io5) childAt).a(true, false);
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
                                ArrayList arrayList = cq7.w1(k5Var.a).y;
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
                            if (im3.D(longValue)) {
                                TLRPC.User b22 = cq7.w1(k5Var.a).b2(l2);
                                if (b22 != null) {
                                    if (this.S2.b.participants_count < 250 || lvc.y(b22) || b22.verified || i8 != 0) {
                                        Y0().k(0L, 44, b22, this.R2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat O0 = cq7.w1(k5Var.a).O0(Long.valueOf(-longValue));
                            if (O0 != null) {
                                if (this.S2.b.participants_count < 250 || !fh2.r0(O0) || O0.verified || i8 != 0) {
                                    Y0().k(0L, 44, O0, this.R2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == v28.z2) {
            pj5 pj5Var = this.S3;
            if (pj5Var.b && this.S2 != null) {
                boolean c = pj5Var.c();
                dh2 dh2Var3 = this.S2;
                if (dh2Var3 != null && pj5Var.b && (eh2Var = pj5Var.e) != null && dh2Var3.d.f(qh7.F1(eh2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    eh2 eh2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        eh2 eh2Var3 = (eh2) arrayList2.get(i8);
                        if (this.S2.P.g(qh7.F1(eh2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = eh2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && pj5Var.d != qh7.F1(groupCallParticipant3.peer)) {
                                eh2Var2 = eh2Var3;
                            }
                        }
                        i8++;
                    }
                    if (eh2Var2 != null) {
                        R0(eh2Var2);
                    }
                }
            }
            pj5Var.setVisibleParticipant(true);
            I1();
        } else if (i == v28.W4) {
            s1(((Float) objArr[0]).floatValue());
        } else if (i == v28.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (fh2.W(this.R2)) {
                        M0 = uo6.M0(2131742897, null);
                    } else {
                        M0 = uo6.M0(2131742764, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = y50.k(new StringBuilder(uo6.M0(2131751028, null)), "\n", str);
                } else if (fh2.W(this.R2)) {
                    M0 = uo6.M0(2131742923, null);
                } else {
                    M0 = uo6.M0(2131742815, null);
                }
                AlertDialog$Builder K = el.K(getContext(), uo6.M0(2131742751, null), M0);
                K.i(new oi5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        } else if (i == v28.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long F1 = qh7.F1(this.t2);
            dh2 dh2Var4 = this.S2;
            if (dh2Var4 != null && chatFull.id == (-F1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) dh2Var4.d.f(F1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                z0(true);
                cn.Z3(dl5Var);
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
                            String M02 = uo6.M0(i5, null);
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
        } else if (i == v28.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
            }
        } else if (i == v28.C2) {
            int childCount2 = dl5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                vo9 J = dl5Var.J(dl5Var.getChildAt(i8));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof io5) {
                        io5 io5Var = (io5) view;
                        if (io5Var.getParticipant() != null) {
                            io5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == v28.G0) {
            Long l3 = (Long) objArr[0];
            long F12 = qh7.F1(this.t2);
            if (this.S2 != null && F12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(F12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                z0(true);
                cn.Z3(dl5Var);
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
                            String M03 = uo6.M0(i3, null);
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
        } else if (i == v28.l0) {
            z0(true);
            cn.Z3(dl5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = cq7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            cn.Z3(dl5Var);
        } else if (i == v28.A2) {
            lk5 lk5Var = this.s2;
            if (lk5Var != null) {
                lk5Var.a(true, true);
            }
            A1();
        } else if (i == v28.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            il5 il5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            il5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        zp5 zp5Var = this.x3;
        if (zp5Var != null) {
            zp5Var.dismiss();
        }
        this.k2 = true;
        v28.e().k(v28.G2, new Object[0]);
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        v28.f(i).n(this, v28.O0);
        v28.f(i2).n(this, v28.x2);
        v28.f(i2).n(this, v28.V);
        v28.f(i2).n(this, v28.w1);
        v28.f(i2).n(this, v28.C2);
        v28.f(i2).n(this, v28.G0);
        v28.f(i2).n(this, v28.l0);
        v28.f(i2).n(this, 2);
        v28.f(i2).n(this, v28.A2);
        v28.f(i2).n(this, v28.z2);
        v28.f(i2).n(this, v28.Y3);
        v28.e().n(this, v28.W4);
        v28.e().n(this, v28.E2);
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
        dh2 dh2Var = this.S2;
        if (dh2Var != null && dh2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f0() {
        s5 = true;
        v28.e().k(v28.G2, new Object[0]);
        bn5.k(getContext());
        return false;
    }

    public final void f1(LaunchActivity launchActivity, dh2 dh2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ch2 ch2Var;
        if (view instanceof bm5) {
            R0(((bm5) view).getParticipant());
        } else if (view instanceof io5) {
            w1((io5) view);
        } else {
            boolean z2 = view instanceof cm5;
            Collection collection = null;
            pl5 pl5Var = this.H1;
            if (z2) {
                cm5 cm5Var = (cm5) view;
                if (cm5Var.getUser() != null) {
                    if (c1()) {
                        int i2 = i - pl5Var.n;
                        if (i2 >= 0 && i2 < this.S2.m.size()) {
                            l = (Long) this.S2.m.get(i - pl5Var.n);
                        } else {
                            int i3 = i - pl5Var.s;
                            if (i3 >= 0 && i3 < this.S2.l.size()) {
                                l = (Long) this.S2.l.get(i - pl5Var.s);
                            } else {
                                int i4 = i - pl5Var.f;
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
                                if (z && (ch2Var = (ch2) this.S2.k.get(l)) != null) {
                                    d76 I = d76.I(this.c, this.K0, cm5Var);
                                    I.l(2131232144, uo6.M0(2131749102, null), new Runnable(this) {
                                        public final ul5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ch2 ch2Var2 = ch2Var;
                                            final ul5 ul5Var = this.b;
                                            ul5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite.msg_id = ch2Var2.a;
                                                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ul5 ul5Var2 = ul5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ul5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ul5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    dh2 dh2Var2 = ul5Var.S2;
                                                    if (dh2Var2 != null) {
                                                        ch2Var2.b = false;
                                                        dh2Var2.k.put(l2, ch2Var2);
                                                        ul5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = ch2Var2.a;
                                                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ul5 ul5Var2 = ul5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ul5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ul5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ch2Var2.a));
                                                    cq7.w1(ul5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    dh2 dh2Var3 = ul5Var.S2;
                                                    if (dh2Var3 != null) {
                                                        dh2Var3.j.remove(l2);
                                                        ul5Var.S2.n.remove(l2);
                                                        ul5Var.S2.k.remove(l2);
                                                        ul5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ch2Var.a());
                                    I.b(2131232343, uo6.M0(2131749113, null), new Runnable(this) {
                                        public final ul5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ch2 ch2Var2 = ch2Var;
                                            final ul5 ul5Var = this.b;
                                            ul5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite.msg_id = ch2Var2.a;
                                                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ul5 ul5Var2 = ul5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ul5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ul5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    dh2 dh2Var2 = ul5Var.S2;
                                                    if (dh2Var2 != null) {
                                                        ch2Var2.b = false;
                                                        dh2Var2.k.put(l2, ch2Var2);
                                                        ul5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = ch2Var2.a;
                                                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ul5 ul5Var2 = ul5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ul5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ul5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ch2Var2.a));
                                                    cq7.w1(ul5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    dh2 dh2Var3 = ul5Var.S2;
                                                    if (dh2Var3 != null) {
                                                        dh2Var3.j.remove(l2);
                                                        ul5Var.S2.n.remove(l2);
                                                        ul5Var.S2.k.remove(l2);
                                                        ul5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(d7c.a0(cn.M(8.0f), cn.M(8.0f), this.v2.getColor()));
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
                    bundle.putLong("user_id", cm5Var.getUser().id);
                    if (cm5Var.a.getImageReceiver().D()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.a2.u0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == pl5Var.x) {
                if (fh2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && fh2.t0(chat)) {
                    W0(false);
                    return;
                }
                k5 k5Var = this.m1;
                TLRPC.ChatFull P0 = cq7.w1(k5Var.a).P0(V0());
                if (P0 != null) {
                    this.p2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.R2;
                    dh2 dh2Var2 = this.S2;
                    zp5 zp5Var = new zp5(context, i5, chat2, P0, dh2Var2.d, dh2Var2.n);
                    this.x3 = zp5Var;
                    zp5Var.setOnDismissListener(new oi5(this, (byte) 3));
                    zp5 zp5Var2 = this.x3;
                    zp5Var2.Z1 = new yi5(this);
                    zp5Var2.show();
                }
            } else if (i == pl5Var.y) {
                dh2 dh2Var3 = this.S2;
                if (dh2Var3 != null && dh2Var3.b != null) {
                    svc svcVar = new svc(launchActivity, this.a, new za3());
                    dh2 dh2Var4 = this.S2;
                    if (dh2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(dh2Var4.e).map(new m20((byte) 8)).collect(Collectors.toSet());
                    }
                    svcVar.r2.addAll(collection);
                    svcVar.b1(false, true);
                    svcVar.q2 = new ji5(this, (byte) 9);
                    svcVar.b1(false, true);
                    svcVar.s2 = new cj2(this, dh2Var, (byte) 26);
                    svcVar.show();
                }
            } else if (i == pl5Var.H) {
                l1();
            }
        }
    }

    public final void g1(h01 h01Var, ef efVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.p2) {
            e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof wx1) {
                boolean ma = ((wx1) eVar).ma();
                this.p2 = true;
                this.q2 = true;
                gi giVar = new gi(h01Var, editTextBoldCursor, z, efVar, (byte) 19);
                if (ma) {
                    j = 200;
                } else {
                    j = 0;
                }
                cn.h3(giVar, j);
                return;
            }
            this.p2 = true;
            this.q2 = true;
            if (h01Var != null) {
                h01Var.r0(true);
            } else if (efVar != null) {
                efVar.l(true);
            }
            if (z) {
                cn.h3(new k(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((um5) arrayList.get(i)).j(false);
        }
        bl5 bl5Var = this.D1;
        hid hidVar = bl5Var.w;
        if (hidVar != null) {
            hidVar.b(false);
        }
        bl5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        lj5 lj5Var = this.d4;
        if (lj5Var.getVisibility() == 0) {
            this.g4.G(lj5Var, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((um5) arrayList.get(i)).j(true);
        }
        bl5 bl5Var = this.D1;
        hid hidVar = bl5Var.w;
        if (hidVar != null) {
            hidVar.b(true);
        }
        bl5Var.J = false;
        this.z1.v();
    }

    public final void k1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.k1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(d7c.v0(null, d7c.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = d7c.Qg;
                t7Var.O(d7c.v0(null, i, false), false);
                t7Var.O(d7c.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(d7c.v0(null, d7c.Ng, false));
            }
            int v0 = d7c.v0(null, d7c.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, d7c.v0(null, d7c.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void l1() {
        dh2 dh2Var = this.S2;
        if (dh2Var != null && dh2Var.b != null) {
            ef efVar = new ef(3, null, getContext());
            efVar.r(300L);
            TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.S2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_exportGroupCallInvite, new dq0(this, efVar, tLMethod_phone_exportGroupCallInvite, (byte) 29));
        }
    }

    public final void n1(org.telegram.tgnet.TLRPC.GroupCallParticipant r34, final long r35, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.n1(org.telegram.tgnet.TLRPC$GroupCallParticipant, long, int):void");
    }

    public final void o1(boolean r18, defpackage.io5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.o1(boolean, io5):void");
    }

    @Override
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        dl5 dl5Var = this.I1;
        if (dl5Var.getVisibility() == 0) {
            cn.Z3(dl5Var);
        }
        lj5 lj5Var = this.d4;
        if (lj5Var.getVisibility() == 0) {
            cn.Z3(lj5Var);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((um5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        lk5 lk5Var = this.s2;
        if (lk5Var != null) {
            lk5Var.a(false, false);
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
            ((um5) arrayList.get(i)).j(true);
        }
        lk5 lk5Var = this.s2;
        if (lk5Var != null && VoIPService.getSharedInstance() != null) {
            lk5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        dh2 dh2Var = this.S2;
        if (dh2Var != null && dh2Var.b != null && (h = dh2Var.h(dh2Var.a)) != null) {
            dh2 dh2Var2 = this.S2;
            long j2 = dh2Var2.b.id;
            TLRPC.Peer peer = dh2Var2.J;
            if (peer != null) {
                j = im3.n(peer);
            } else {
                j = yuc.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void q1(float f) {
        float f2;
        int i;
        int i2;
        this.M3 = f;
        pj5 pj5Var = this.S3;
        if (pj5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = pj5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = d7c.Sg;
        int v0 = d7c.v0(null, i3, false);
        int i4 = d7c.Pg;
        int U0 = cn.U0(f, 1.0f, v0, d7c.v0(null, i4, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = cn.U0(max, 1.0f, d7c.v0(null, i3, false), d7c.v0(null, i4, false));
        int U02 = cn.U0(f, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, d7c.ch, false));
        il5 il5Var = this.h2;
        if (il5Var != null) {
            il5Var.j = U02;
            wb wbVar = il5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        dl5 dl5Var = this.I1;
        dl5Var.setGlowColor(U02);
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
        int U03 = cn.U0(f, 1.0f, d7c.v0(null, d7c.mh, false), d7c.v0(null, d7c.nh, false));
        this.s1.a(U03, U03);
        int U04 = cn.U0(f, 1.0f, d7c.v0(null, d7c.Ug, false), d7c.v0(null, d7c.Xg, false));
        int U05 = cn.U0(f, 1.0f, d7c.v0(null, d7c.Vg, false), d7c.v0(null, d7c.ah, false));
        int u0 = d7c.u0(d7c.xi, this.K0);
        int childCount = dl5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = dl5Var.getChildAt(i6);
            if (childAt instanceof co5) {
                co5 co5Var = (co5) childAt;
                if (c1()) {
                    co5Var.a(u0, u0);
                } else {
                    co5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof io5;
                nk5 nk5Var = this.G1;
                if (z) {
                    io5 io5Var = (io5) childAt;
                    if (nk5Var.getTag() != null) {
                        i2 = d7c.ah;
                    } else {
                        i2 = d7c.Vg;
                    }
                    io5Var.f(i2, U05);
                } else if (childAt instanceof cm5) {
                    cm5 cm5Var = (cm5) childAt;
                    if (nk5Var.getTag() != null) {
                        i = d7c.ah;
                    } else {
                        i = d7c.Vg;
                    }
                    cm5Var.a(i, U05);
                }
            }
        }
        this.b.invalidate();
        dl5Var.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        dh2 dh2Var = this.S2;
        togglegroupcallsettings.call = dh2Var.h(dh2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        nv3 nv3Var = Utilities.d;
        Objects.requireNonNull(nv3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new bj2(nv3Var, (byte) 0), new qi5(this, (byte) 0));
    }

    public final void s1(float f) {
        dl5 dl5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        vo9 N;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        dh2 dh2Var = this.S2;
        if (dh2Var != null && (dl5Var = this.I1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(qh7.F1(this.t2))) != null) {
            pj5 pj5Var = this.S3;
            if (!pj5Var.b) {
                if (this.k2) {
                    arrayList = this.w2;
                } else {
                    arrayList = this.S2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (N = dl5Var.N(indexOf + this.H1.d)) != null) {
                    View view = N.a;
                    if (view instanceof io5) {
                        ((io5) view).setAmplitude(f * 15.0f);
                        if (view == this.L4 && !this.c4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    lj5 lj5Var = this.d4;
                    if (i >= lj5Var.getChildCount()) {
                        break;
                    }
                    zl5 zl5Var = (zl5) lj5Var.getChildAt(i);
                    if (qh7.F1(zl5Var.getParticipant().peer) == qh7.F1(groupCallParticipant.peer)) {
                        zl5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            pj5Var.i(groupCallParticipant, f * 15.0f);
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
        dl5 dl5Var;
        int M;
        int i;
        float f2;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) dl5Var.getLayoutParams()).topMargin));
        float M2 = f - cn.M(74.0f);
        int i2 = ((this.u0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.u0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        pj5 pj5Var = this.S3;
        jj5 jj5Var = this.X2;
        gj5 gj5Var = this.W2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.u0) / (a.getCurrentActionBarHeight() + ((M - this.u0) - cn.M(14.0f))));
            if (cn.S1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (cn.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = bs1.f(min, 0.1f, 1.2f, 1.0f);
            gj5Var.setScaleX(Math.max(0.9f, f3));
            gj5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            gj5Var.setAlpha((1.0f - pj5Var.c) * Math.max(0.0f, f4));
            jj5Var.setScaleX(Math.max(0.9f, f3));
            jj5Var.setScaleY(Math.max(0.9f, f3));
            jj5Var.setAlpha((1.0f - pj5Var.c) * Math.max(0.0f, f4));
        } else {
            gj5Var.setScaleX(1.0f);
            gj5Var.setScaleY(1.0f);
            gj5Var.setAlpha(1.0f - pj5Var.c);
            jj5Var.setScaleX(1.0f);
            jj5Var.setScaleY(1.0f);
            jj5Var.setAlpha(1.0f - pj5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(44.0f)) - f5));
        ik5 ik5Var = this.J1;
        if (ik5Var != null) {
            ik5Var.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            cj5 cj5Var = this.n1;
            cj5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            cj5Var.invalidate();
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

    public final boolean w1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.w1(android.view.View):boolean");
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            ts5 ts5Var = new ts5(8, null, getContext(), true);
            this.e2 = ts5Var;
            ts5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, eff.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = fh2.W(this.R2);
            ts5 ts5Var2 = this.e2;
            if (W) {
                ts5Var2.setText(uo6.M0(2131742910, null));
            } else {
                ts5Var2.setText(uo6.M0(2131742792, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-cn.m);
        this.e2.c(view);
    }

    public final void y1() {
        dh2 dh2Var = this.S2;
        if (dh2Var != null && dh2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            dh2 dh2Var2 = this.S2;
            togglegroupcallsettings.call = dh2Var2.h(dh2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.S2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
            nv3 nv3Var = Utilities.d;
            Objects.requireNonNull(nv3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new bj2(nv3Var, (byte) 0), new qi5(this, (byte) 1));
        }
    }

    public final void z0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul5.z0(boolean):void");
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
        dh2 dh2Var = this.S2;
        i8d i8dVar = this.t1;
        i8d i8dVar2 = this.p1;
        i8d i8dVar3 = this.r1;
        i8d i8dVar4 = this.o1;
        i8d i8dVar5 = this.q1;
        i8d i8dVar6 = this.s1;
        i8d i8dVar7 = this.u1;
        boolean z11 = true;
        cj5 cj5Var = this.n1;
        boolean z12 = false;
        if (dh2Var != null && !dh2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(qh7.F1(this.t2));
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
            cj5Var.c(i8dVar7, true, z);
            cj5Var.c(i8dVar6, true, z);
            cj5Var.c(i8dVar5, z8, z);
            cj5Var.c(i8dVar4, z12, z);
            cj5Var.c(i8dVar3, z7, z);
            cj5Var.c(i8dVar2, z9, z);
            cj5Var.c(i8dVar, z6, z);
            return;
        }
        if (this.N2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        cj5Var.c(i8dVar7, z2, z);
        if (this.N2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        cj5Var.c(i8dVar6, z3, z);
        if (this.N2 <= 0.1f) {
            z11 = false;
        }
        cj5Var.c(i8dVar3, z11, z);
        cj5Var.c(i8dVar5, false, z);
        cj5Var.c(i8dVar4, false, z);
        cj5Var.c(i8dVar2, false, z);
        cj5Var.c(i8dVar, false, z);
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
    public final void u0(float f, int i) {
    }
}
