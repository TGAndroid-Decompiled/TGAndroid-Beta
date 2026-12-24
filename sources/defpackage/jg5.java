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
public final class jg5 extends ry0 implements tw7, VoIPService.StateListener, nb4 {
    public static jg5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final pf5 A1;
    public final cd9 A2;
    public float A3;
    public boolean A4;
    public final jo B1;
    public boolean B2;
    public ig5 B3;
    public boolean B4;
    public final wd5 C1;
    public final pl0 C2;
    public ig5 C3;
    public RenderNode C4;
    public final bf5 D1;
    public final pl0 D2;
    public long D3;
    public float D4;
    public final eg5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final rf5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final we5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final re5 H4;
    public final ue5 I1;
    public final Matrix I2;
    public int I3;
    public xi5 I4;
    public final xxa J1;
    public final Paint J2;
    public float J3;
    public qg5 J4;
    public final qf5 K1;
    public float K2;
    public int K3;
    public jh5 K4;
    public final xxa L1;
    public float L2;
    public boolean L3;
    public og5 L4;
    public final zf5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final ph4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public ze2 P2;
    public final de5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final je5 Q3;
    public mf5 Q4;
    public final dh5 R1;
    public final String R2;
    public final xe5 R3;
    public int R4;
    public final int S1;
    public final fg5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final ud5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final xd5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public vu5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public tf5 X3;
    public int X4;
    public final UndoView[] Y1;
    public final t7 Y2;
    public int Y3;
    public int Y4;
    public final l5 Z1;
    public final t7 Z2;
    public boolean Z3;
    public int Z4;
    public boolean a2;
    public final c8 a3;
    public final zd5 a4;
    public int a5;
    public jn5 b2;
    public final c8 b3;
    public final bi9 b4;
    public int b5;
    public jn5 c2;
    public final c8 c3;
    public final qi5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final pg5 d4;
    public int d5;
    public xf5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final ag6 f3;
    public final qf1 f4;
    public int f5;
    public jf5 g2;
    public final cg6 g3;
    public boolean g4;
    public int g5;
    public final fe5 h1;
    public boolean h2;
    public final zf6 h3;
    public final ArrayList h4;
    public final nf5 h5;
    public final kd5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final wc5 j4;
    public Integer j5;
    public final qd5 k1;
    public boolean k2;
    public final c8 k3;
    public final vd5 k4;
    public final mn0 k5;
    public final f0d l1;
    public final RectF l2;
    public final c8 l3;
    public final fp3 l4;
    public final mn0 l5;
    public final f0d m1;
    public boolean m2;
    public final c8 m3;
    public final wc5 m4;
    public final ob4 m5;
    public final f0d n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final mn0 n5;
    public final f0d o1;
    public float o2;
    public final c8 o3;
    public final he5 o4;
    public final f0d p1;
    public ze5 p2;
    public final c8 p3;
    public final ee5 p4;
    public final f0d q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final f0d r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final rd5 s1;
    public final Paint s2;
    public final jhd s3;
    public final cd9 s4;
    public final Paint t1;
    public final ArrayList t2;
    public wc5 t3;
    public byte t4;
    public final qe5 u1;
    public final ArrayList u2;
    public pk5 u3;
    public boolean u4;
    public final pe5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final ne5 w1;
    public final ArrayList w2;
    public boolean w3;
    public final View w4;
    public final ImageView x1;
    public final ArrayList x2;
    public final Paint x3;
    public GradientDrawable x4;
    public final ImageView y1;
    public int y2;
    public final Paint y3;
    public final int[] y4;
    public hf9 z1;
    public final cd9 z2;
    public final ig5[] z3;
    public final ae5 z4;

    public jg5(final LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((k0c) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        TLRPC.Chat chat2;
        ConferenceCall conferenceCall;
        this.t1 = new Paint(1);
        this.Y1 = new UndoView[2];
        this.f2 = new ArrayList();
        this.l2 = new RectF();
        this.s2 = new Paint(1);
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.s3 = new jhd(new wc5(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new ig5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new qf1();
        this.h4 = new ArrayList();
        this.j4 = new wc5(this, (byte) 0);
        this.k4 = new vd5(this);
        this.l4 = new fp3((byte) 12);
        this.m4 = new wc5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new nf5(this);
        a73 a73Var = a73.f;
        this.k5 = new mn0(2, this, a73Var, 350L);
        this.l5 = new mn0(3, this, a73Var, 220L, true);
        this.m5 = new ob4(4, this, a73Var, 350L);
        final jg5 jg5Var = this;
        jg5Var.n5 = new mn0(5, this, a73Var, 350L);
        bm.T(jg5Var.getWindow());
        jg5Var.Q0 = true;
        jg5Var.j1 = k5Var;
        jg5Var.P2 = ze2Var;
        jg5Var.N2 = inputPeer;
        jg5Var.O2 = chat;
        jg5Var.R2 = str;
        jg5Var.a = k5Var.a;
        jg5Var.Q2 = z;
        jg5Var.H0 = new m83();
        jg5Var.O0 = true;
        jg5Var.P0 = true;
        jg5Var.S1 = pk7.u1(jg5Var.a).n4.K.f();
        jg5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        jg5Var.x0 = new ge5(jg5Var);
        jg5Var.r = true;
        jg5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            jg5Var.getWindow().setNavigationBarColor(-16777216);
        }
        jg5Var.s = true;
        jg5Var.E0 = -1;
        jg5Var.H4 = new re5(jg5Var);
        jg5Var.setOnDismissListener(new cd5(jg5Var, (byte) 0));
        jg5Var.o0 = (byte) 75;
        eg5 eg5Var = new eg5(jg5Var, launchActivity);
        jg5Var.E1 = eg5Var;
        rj2 rj2Var = new rj2(true);
        int i2 = p0c.Zg;
        rj2Var.b(p0c.t0(i2));
        rj2Var.d();
        bf5 bf5Var = new bf5(jg5Var, launchActivity, rj2Var);
        jg5Var.D1 = bf5Var;
        bf5Var.setSubtitle("");
        bf5Var.getSubtitleTextView().setVisibility(0);
        bf5Var.u();
        bf5Var.getAdditionalSubtitleTextView().setPadding(bm.M(24.0f), 0, 0, 0);
        bm.U3(1.0f, bf5Var.getAdditionalSubtitleTextView(), jg5Var.i4, false);
        bf5Var.getAdditionalSubtitleTextView().setTextColor(p0c.t0(i2));
        int i3 = p0c.Ug;
        r1c.l(bf5Var, 6, i3, null);
        bf5Var.setBackButtonImage(2131231248);
        bf5Var.setOccupyStatusBar(false);
        bf5Var.setAllowOverlayTitle(false);
        int i4 = p0c.Qg;
        r1c.l(bf5Var, 1, i4, null);
        r1c.l(bf5Var, 3, p0c.t8, null);
        r1c.c(bf5Var, i4);
        r1c.l(bf5Var, 6, i3, null);
        bf5Var.setActionBarMenuOnItemClick(new kf5(jg5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            jg5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                jg5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                jg5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                jg5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new xc5(jg5Var, (byte) 2);
        k5Var.c().b(jg5Var, xw7.x2);
        k5Var.c().b(jg5Var, xw7.O0);
        k5Var.c().b(jg5Var, xw7.V);
        k5Var.c().b(jg5Var, xw7.w1);
        k5Var.c().b(jg5Var, xw7.C2);
        k5Var.c().b(jg5Var, xw7.G0);
        k5Var.c().b(jg5Var, xw7.l0);
        k5Var.c().b(jg5Var, 2);
        k5Var.c().b(jg5Var, xw7.A2);
        k5Var.c().b(jg5Var, xw7.z2);
        k5Var.c().b(jg5Var, xw7.Y3);
        xw7.e().b(jg5Var, xw7.V4);
        xw7.e().b(jg5Var, xw7.E2);
        jg5Var.U1 = launchActivity.getResources().getDrawable(2131232759).mutate();
        cd9 cd9Var = new cd9(2131624344, bm.M(46.0f), bm.M(46.0f), true, null);
        jg5Var.z2 = cd9Var;
        jg5Var.A2 = new cd9(2131624047, bm.M(46.0f), bm.M(46.0f), true, null);
        pf5 pf5Var = new pf5(jg5Var, launchActivity);
        jg5Var.A1 = pf5Var;
        jg5Var.b = pf5Var;
        pf5Var.setClipToPadding(false);
        jg5Var.b.setFocusable(true);
        jg5Var.b.setFocusableInTouchMode(true);
        jg5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = jg5Var.b;
        int i5 = jg5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        jg5Var.b.setKeepScreenOn(true);
        jg5Var.b.setClipChildren(false);
        jg5Var.O1 = new ImageReceiver(jg5Var.b);
        if (inputPeer != null) {
            xxa xxaVar = new xxa(launchActivity);
            jg5Var.J1 = xxaVar;
            xxaVar.setGravity(17);
            xxaVar.setTextColor(-1);
            xxaVar.setTypeface(bm.o());
            xxaVar.setTextSize(18);
            xxaVar.k(wi6.L0(2131742908));
            jg5Var.b.addView(xxaVar, o6f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            qf5 qf5Var = new qf5(jg5Var, launchActivity);
            jg5Var.K1 = qf5Var;
            qf5Var.setGravity(17);
            qf5Var.setTextColor(-1);
            qf5Var.setTypeface(bm.o());
            qf5Var.setTextSize(60);
            jg5Var.b.addView(qf5Var, o6f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            xxa xxaVar2 = new xxa(launchActivity);
            jg5Var.L1 = xxaVar2;
            xxaVar2.setGravity(17);
            xxaVar2.setTextColor(-1);
            xxaVar2.setTypeface(bm.o());
            xxaVar2.setTextSize(18);
            jg5Var.b.addView(xxaVar2, o6f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        rf5 rf5Var = new rf5(jg5Var, launchActivity);
        jg5Var.F1 = rf5Var;
        rf5Var.setClipToPadding(false);
        rf5Var.setClipChildren(false);
        zf5 zf5Var = new zf5(jg5Var);
        jg5Var.M1 = zf5Var;
        zf5Var.o = a73Var;
        zf5Var.d = (short) 350;
        zf5Var.c = (short) 350;
        zf5Var.e = (short) 350;
        zf5Var.C = false;
        rf5Var.setItemAnimator(zf5Var);
        rf5Var.setOnScrollListener(new sf5(jg5Var));
        rf5Var.setVerticalScrollBarEnabled(false);
        jg5Var.getContext();
        ph4 ph4Var = new ph4(q5 ? 6 : 2, rf5Var);
        jg5Var.N1 = ph4Var;
        rf5Var.setLayoutManager(ph4Var);
        kd5 kd5Var = new kd5(jg5Var);
        jg5Var.i1 = kd5Var;
        ph4Var.O = kd5Var;
        rf5Var.i(new ld5(jg5Var));
        ph4Var.W = false;
        jg5Var.b.addView(rf5Var, o6f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        rf5Var.setAdapter(eg5Var);
        rf5Var.setTopBottomSelectorRadius(13);
        r1c.I(p0c.Ng, rf5Var);
        rf5Var.setOnItemClickListener(new tw2(jg5Var, launchActivity, ze2Var, (byte) 13));
        rf5Var.setOnItemLongClickListener(new xc5(jg5Var, (byte) 3));
        bi9 bi9Var = new bi9(launchActivity);
        jg5Var.b4 = bi9Var;
        jg5Var.b.addView(bi9Var, o6f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        qi5 qi5Var = new qi5(ze2Var, jg5Var.a, jg5Var);
        jg5Var.c4 = qi5Var;
        bi9Var.setAdapter(qi5Var);
        jc5 jc5Var = new jc5(6, false);
        bi9Var.setLayoutManager(jc5Var);
        jc5Var.O = new nd5(jg5Var);
        bi9Var.setOnItemClickListener(new ph9(jg5Var) {
            public final jg5 b;

            {
                this.b = jg5Var;
            }

            @Override
            public final void e(int i6, View view) {
                byte b = r2;
                jg5 jg5Var2 = this.b;
                switch (b) {
                    case 0:
                        og5 og5Var = (og5) view;
                        if (og5Var.getVideoParticipant() == null) {
                            jg5Var2.R0(new af2(og5Var.getParticipant(), false));
                            return;
                        } else {
                            jg5Var2.R0(og5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        qg5 qg5Var = (qg5) view;
                        if (qg5Var.getParticipant() != null) {
                            jg5Var2.R0(qg5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.o = a73Var;
        qe3Var.d = (short) 350;
        qe3Var.c = (short) 350;
        qe3Var.e = (short) 350;
        bi9Var.setItemAnimator(new od5(jg5Var));
        bi9Var.setOnScrollListener(new pd5(jg5Var));
        qi5Var.H(bi9Var, false, false);
        bi9Var.setVisibility(8);
        qd5 qd5Var = new qd5(jg5Var, launchActivity);
        jg5Var.k1 = qd5Var;
        int t0 = p0c.t0(p0c.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        jg5Var.I2 = new Matrix();
        jg5Var.H2 = new RadialGradient(0.0f, 0.0f, bm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        jg5Var.J2 = paint;
        paint.setShader(jg5Var.H2);
        pl0 pl0Var = new pl0(9);
        jg5Var.C2 = pl0Var;
        pl0 pl0Var2 = new pl0(12);
        jg5Var.D2 = pl0Var2;
        pl0Var.a = bm.M(62.0f) * 0.45454547f;
        pl0Var.b = bm.M(72.0f) * 0.45454547f;
        pl0Var.b();
        pl0Var2.a = bm.M(65.0f) * 0.45454547f;
        pl0Var2.b = bm.M(75.0f) * 0.45454547f;
        pl0Var2.b();
        int i6 = p0c.rh;
        pl0Var.d.setColor(fp2.p(p0c.t0(i6), 38));
        pl0Var2.d.setColor(fp2.p(p0c.t0(i6), 76));
        f0d f0dVar = new f0d(launchActivity, 50.0f);
        jg5Var.o1 = f0dVar;
        f0dVar.setCheckable(true);
        f0dVar.setTextSize(12);
        qd5Var.a(f0dVar);
        f0dVar.setOnClickListener(new uc5(jg5Var, (byte) 6));
        f0d f0dVar2 = new f0d(launchActivity, 50.0f);
        jg5Var.n1 = f0dVar2;
        f0dVar2.setCheckable(true);
        f0dVar2.setTextSize(12);
        f0dVar2.d(false, false);
        f0dVar2.setCrossOffset(-bm.O(3.5f));
        f0dVar2.c(2131230929, -1, 0, 1.0f, true, wi6.L0(2131742962), false, false);
        f0d f0dVar3 = new f0d(launchActivity, 50.0f);
        jg5Var.l1 = f0dVar3;
        f0dVar3.setCheckable(true);
        f0dVar3.setTextSize(12);
        f0dVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        f0dVar3.addView((View) imageView, o6f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        cd9 cd9Var2 = new cd9(2131623962, bm.M(24.0f), bm.M(24.0f), true, null);
        jg5Var.s4 = cd9Var2;
        imageView.setAnimation(cd9Var2);
        f0dVar3.setOnClickListener(new uc5(jg5Var, (byte) 9));
        qd5Var.a(f0dVar3);
        f0d f0dVar4 = new f0d(launchActivity, 50.0f);
        jg5Var.m1 = f0dVar4;
        f0dVar4.setCheckable(true);
        f0dVar4.setTextSize(12);
        f0dVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        jg5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jg5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        f0dVar4.addView(imageView2, o6f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        f0dVar4.setOnClickListener(new uc5(jg5Var, (byte) 10));
        qd5Var.a(f0dVar4);
        qd5Var.a(f0dVar2);
        f0d f0dVar5 = new f0d(launchActivity, 50.0f);
        jg5Var.p1 = f0dVar5;
        f0dVar5.setTextSize(12);
        f0dVar5.c(2131230921, -1, p0c.t0(p0c.mh), 0.3f, false, wi6.L0(2131742837), false, false);
        f0dVar5.setOnClickListener(new View.OnClickListener(jg5Var) {
            public final jg5 b;

            {
                this.b = jg5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                jg5 jg5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = jg5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            jg5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                jg5Var2.Y1[0].d(1, false);
                                if (jg5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    ze5 ze5Var = new ze5(jg5Var2, launchActivity3, z2);
                                    jg5Var2.p2 = ze5Var;
                                    ze5Var.setBottomPadding(jg5Var2.b.getPaddingBottom());
                                    jg5Var2.c.addView(jg5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            jg5Var2.H1(true, false);
                            jg5Var2.G1(false);
                            jg5Var2.P2.B();
                            jg5Var2.z0(true);
                            jg5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        de5 de5Var = jg5Var2.P3;
                        gx3 gx3Var = de5Var.i0;
                        if (de5Var.h0) {
                            bm.r(gx3Var);
                        }
                        bm.h3(gx3Var, 3000L);
                        de5Var.h0 = true;
                        ze2 ze2Var2 = jg5Var2.P2;
                        if (ze2Var2 != null && !ze2Var2.k()) {
                            jg5Var2.A1();
                            jg5.h1(launchActivity3, new wc5(jg5Var2, (byte) 5), false, false);
                            return;
                        }
                        jg5Var2.dismiss();
                        return;
                }
            }
        });
        f0d f0dVar6 = new f0d(launchActivity, 50.0f);
        jg5Var.q1 = f0dVar6;
        f0dVar6.setCheckable(true);
        f0dVar6.b(true, false);
        f0dVar6.setTextSize(12);
        f0dVar6.c(2131231192, -1, 0, 1.0f, true, wi6.L0(2131742767), false, false);
        rd5 rd5Var = new rd5(jg5Var, launchActivity);
        jg5Var.s1 = rd5Var;
        rd5Var.setAnimation(cd9Var);
        rd5Var.setScaleType(ImageView.ScaleType.CENTER);
        f0d f0dVar7 = new f0d(launchActivity, 50.0f);
        jg5Var.r1 = f0dVar7;
        f0dVar7.setDrawBackground(false);
        f0dVar7.setTextSize(12);
        f0dVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        f0dVar7.addView(rd5Var, o6f.e(50, 50, 49));
        qd5Var.a(f0dVar7);
        f0dVar7.setOnClickListener(new td5(jg5Var));
        qd5Var.a(f0dVar6);
        qd5Var.a(f0dVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        jg5Var.T1 = radialProgressView;
        radialProgressView.setSize(bm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(p0c.t0(p0c.xh));
        bf5Var.setAlpha(0.0f);
        bf5Var.getBackButton().setScaleX(0.9f);
        bf5Var.getBackButton().setScaleY(0.9f);
        bf5Var.getBackButton().setTranslationX(-bm.M(14.0f));
        bf5Var.getTitleTextView().setTranslationY(bm.M(23.0f));
        bf5Var.getSubtitleTextView().setTranslationY(bm.M(20.0f));
        bf5Var.getAdditionalSubtitleTextView().setTranslationY(bm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, p0c.t0(i));
        jg5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231252);
        t7Var.setContentDescription(wi6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new xc5(jg5Var, (byte) 5));
        int i7 = p0c.Rg;
        r1c.Q(t7Var, p0c.c0(p0c.t0(i7), 6), null, r1c.M(i7));
        t7Var.setOnClickListener(new uc5(jg5Var, (byte) 11));
        t7Var.O(p0c.t0(i), false);
        t7Var.O(p0c.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, p0c.t0(i));
        jg5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232443);
        t7Var2.setContentDescription(wi6.L0(2131754803));
        r1c.Q(t7Var2, p0c.c0(p0c.t0(i7), 6), null, r1c.M(i7));
        t7Var2.setOnClickListener(new uc5(jg5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, p0c.t0(i));
        jg5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232366);
        t7Var3.setContentDescription(wi6.L0(2131754803));
        r1c.Q(t7Var3, p0c.c0(p0c.t0(i7), 6), null, r1c.M(i7));
        t7Var3.setOnClickListener(new uc5(jg5Var, (byte) 0));
        ud5 ud5Var = new ud5(jg5Var, launchActivity, launchActivity);
        jg5Var.T2 = ud5Var;
        ?? view = new View(launchActivity);
        jg5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        jg5Var.V2 = paint2;
        paint2.setColor(-12761513);
        xd5 xd5Var = new xd5(jg5Var, jg5Var.getContext());
        jg5Var.U2 = xd5Var;
        r1c.X(xd5Var, i, jg5Var.H0);
        xd5Var.setTextSize(1, 11.0f);
        xd5Var.setText(wi6.L0(2131742947));
        xd5Var.setMaxLines(1);
        xd5Var.setGravity(17);
        xd5Var.setTypeface(bm.o());
        xd5Var.setPadding(bm.M(8.0f), bm.M(0.0f), bm.M(8.0f), bm.M(0.0f));
        if (!jg5Var.e1()) {
            xd5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(jg5Var.getContext());
        jg5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(ud5Var, o6f.l(1.0f, 0, -2));
        linearLayout.addView(xd5Var, o6f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        jg5Var.b.addView((View) view, o6f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        jg5Var.b.addView(linearLayout, o6f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        jg5Var.b.addView(bf5Var, o6f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        jg5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, o6f.o(48, 48));
        linearLayout2.addView(t7Var2, o6f.o(48, 48));
        linearLayout2.addView(t7Var, o6f.o(48, 48));
        jg5Var.b.addView(linearLayout2, o6f.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        jg5Var.V1 = view2;
        view2.setAlpha(0.0f);
        r1c.h(p0c.P5, null, view2);
        jg5Var.b.addView(view2, o6f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            jg5Var.Y1[i8] = new yd5(jg5Var, launchActivity);
            jg5Var.Y1[i8].setAdditionalTranslationY(bm.M(10.0f));
            jg5Var.Y1[i8].setTranslationZ(bm.M(5.0f));
            jg5Var.b.addView(jg5Var.Y1[i8], o6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        jg5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        jg5Var.X2.h(l5Var, bm.M(48.0f));
        jg5Var.X2.setShowSubmenuByMove(false);
        int i9 = p0c.Ng;
        r1c.Q(l5Var, p0c.W(p0c.t0(i9), 6, 6), null, r1c.M(i9));
        t7 t7Var4 = jg5Var.X2;
        c8 d = t7Var4.d(1, 0, null, wi6.L0(2131742874), true, true, t7Var4.n0);
        jg5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = jg5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, wi6.L0(2131742827), true, true, t7Var5.n0);
        jg5Var.m3 = d2;
        d2.o(false, true);
        int i10 = p0c.fh;
        d.setCheckColor(i10);
        d.d(p0c.t0(i10), p0c.t0(i10));
        d2.setCheckColor(i10);
        d2.d(p0c.t0(i10), p0c.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(p0c.t0(p0c.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = jg5Var.X2.f(null, wi6.L0(2131742872), 10, true, 2131232444);
        jg5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = jg5Var.X2.f(null, wi6.L0(2131742755), 11, true, 2131232275);
        jg5Var.d3 = f2;
        f2.setItemHeight(56);
        ag6 ag6Var = new ag6(zf6.a());
        jg5Var.f3 = ag6Var;
        c8 f3 = jg5Var.X2.f(ag6Var, wi6.L0(2131744793), 14, false, 0);
        jg5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232374);
        f3.setSubtext(wi6.L0(zf6.a() ? 2131744791 : 2131744792));
        f3.getRightIcon().setBackground(p0c.c0(p0c.t0(i9), 1));
        int i11 = (wi6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = wi6.a0;
        rightIcon.setLayoutParams(o6f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(fp2.f(0.3f, p0c.t0(p0c.Pg), -16777216));
        boolean z3 = wi6.a0;
        FrameLayout.LayoutParams d3 = o6f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = wi6.a0 ? bm.M(60.0f) : 0;
                layoutParams.rightMargin = wi6.a0 ? 0 : bm.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        jg5Var.e3.getRightIcon().setContentDescription(wi6.L0(2131744764));
        jg5Var.e3.getRightIcon().setOnClickListener(new uc5(jg5Var, (byte) 1));
        TextView b = jg5Var.X2.b(fp2.f(0.3f, p0c.t0(p0c.Pg), -16777216));
        jg5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = jg5Var.X2.f(jg5Var.S2, wi6.L0(bf2.W(jg5Var.O2) ? 2131742958 : 2131742857), 6, true, 2131232130);
        jg5Var.b3 = f4;
        c8 f5 = jg5Var.X2.f(jg5Var.S2, wi6.L0(2131742858), 7, false, 2131232290);
        jg5Var.i3 = f5;
        c8 e = jg5Var.X2.e(3, 2131232217, wi6.L0(2131742810));
        jg5Var.a3 = e;
        fg5 fg5Var = new fg5();
        jg5Var.S2 = fg5Var;
        c8 e2 = jg5Var.X2.e(9, 2131232366, wi6.L0(2131742909));
        jg5Var.k3 = e2;
        c8 f6 = jg5Var.X2.f(fg5Var, wi6.L0(2131742821), 5, true, 0);
        jg5Var.j3 = f6;
        fg5Var.g = f6.getImageView();
        c8 e3 = jg5Var.X2.e(12, 2131231907, wi6.L0(2131742957));
        jg5Var.o3 = e3;
        c8 e4 = jg5Var.X2.e(13, 2131230781, wi6.L0(2131742959));
        jg5Var.p3 = e4;
        c8 e5 = jg5Var.X2.e(4, 2131232101, wi6.L0(jg5Var.c1() ? 2131742852 : bf2.W(jg5Var.O2) ? 2131742954 : 2131742853));
        jg5Var.n3 = e5;
        jg5Var.X2.setPopupItemsSelectorColor(p0c.t0(p0c.Ng));
        jg5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = p0c.Qg;
        e3.d(p0c.t0(i13), p0c.t0(i13));
        e4.d(p0c.t0(i13), p0c.t0(i13));
        jg5Var.c3.d(p0c.t0(i13), p0c.t0(i13));
        jg5Var.d3.d(p0c.t0(i13), p0c.t0(i13));
        v1(jg5Var.e3, p0c.t0(i13));
        int i14 = p0c.eh;
        e5.d(p0c.t0(i14), p0c.t0(i14));
        e.d(p0c.t0(i13), p0c.t0(i13));
        f4.d(p0c.t0(i13), p0c.t0(i13));
        f5.d(p0c.t0(i13), p0c.t0(i13));
        f6.d(p0c.t0(i13), p0c.t0(i13));
        e2.d(p0c.t0(i13), p0c.t0(i13));
        if (jg5Var.P2 != null) {
            jg5Var.Z0();
        }
        if (jg5Var.c1()) {
            jg5Var.e2 = new xf5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            jg5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        jg5Var.J1(false);
        jg5Var.D1.getTitleTextView().setOnClickListener(new uc5(jg5Var, (byte) 2));
        zd5 zd5Var = new zd5(jg5Var, launchActivity);
        jg5Var.a4 = zd5Var;
        ae5 ae5Var = new ae5(jg5Var);
        jg5Var.z4 = ae5Var;
        zd5Var.setClipToPadding(false);
        ae5Var.C = false;
        ae5Var.o = a73.f;
        ae5Var.d = (short) 350;
        ae5Var.c = (short) 350;
        ae5Var.e = (short) 350;
        zd5Var.setItemAnimator(ae5Var);
        zd5Var.setOnScrollListener(new be5(jg5Var));
        zd5Var.setClipChildren(false);
        cc6 cc6Var = new cc6();
        cc6Var.i1(0);
        zd5Var.setLayoutManager(cc6Var);
        pg5 pg5Var = new pg5(ze2Var, jg5Var.a, jg5Var);
        jg5Var.d4 = pg5Var;
        zd5Var.setAdapter(pg5Var);
        pg5Var.F(zd5Var, false);
        zd5Var.setOnItemClickListener(new ph9(jg5Var) {
            public final jg5 b;

            {
                this.b = jg5Var;
            }

            @Override
            public final void e(int i62, View view5) {
                byte b2 = r2;
                jg5 jg5Var2 = this.b;
                switch (b2) {
                    case 0:
                        og5 og5Var = (og5) view5;
                        if (og5Var.getVideoParticipant() == null) {
                            jg5Var2.R0(new af2(og5Var.getParticipant(), false));
                            return;
                        } else {
                            jg5Var2.R0(og5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        qg5 qg5Var = (qg5) view5;
                        if (qg5Var.getParticipant() != null) {
                            jg5Var2.R0(qg5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        zd5Var.setOnItemLongClickListener(new xc5(jg5Var, (byte) 0));
        zd5Var.setVisibility(8);
        zd5Var.i(new Object());
        de5 de5Var = new de5(jg5Var, launchActivity, jg5Var.F1, zd5Var, jg5Var.N3, jg5Var.P2, this);
        jg5Var.P3 = de5Var;
        de5Var.setClipChildren(false);
        pg5Var.E(jg5Var.N3, de5Var);
        if (jg5Var.b4 != null) {
            jg5Var.c4.G(jg5Var.N3, de5Var);
        }
        ee5 ee5Var = new ee5(jg5Var, launchActivity);
        jg5Var.p4 = ee5Var;
        fe5 fe5Var = new fe5(jg5Var, launchActivity, jg5Var.D1, jg5Var.F1, ee5Var);
        jg5Var.h1 = fe5Var;
        fe5Var.setImagesLayerNum(Integer.MAX_VALUE);
        fe5Var.setInvalidateWithParent(true);
        ee5Var.setProfileGalleryView(fe5Var);
        he5 he5Var = new he5(jg5Var, launchActivity);
        jg5Var.o4 = he5Var;
        he5Var.setVisibility(8);
        fe5Var.setVisibility(0);
        fe5Var.b(new ie5(jg5Var));
        je5 je5Var = new je5(jg5Var, launchActivity);
        jg5Var.Q3 = je5Var;
        jg5Var.b.addView(de5Var);
        de5Var.addView(zd5Var, o6f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        jg5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        jg5Var.v4 = view5;
        int[] iArr = jg5Var.y4;
        iArr[0] = jg5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, jg5Var.y4);
        jg5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        jg5Var.b.addView(view5, o6f.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        jg5Var.w4 = view6;
        view6.setBackgroundColor(jg5Var.y4[0]);
        jg5Var.b.addView(view6, o6f.e(-1, 0, 83));
        dh5 dh5Var = new dh5(launchActivity);
        jg5Var.R1 = dh5Var;
        dh5Var.setDelegate(new ke5(jg5Var));
        dh5Var.setClickCellDelegate(new le5(jg5Var));
        ze2 ze2Var2 = jg5Var.P2;
        if (ze2Var2 != null) {
            dh5Var.J0(jg5Var.j1.a, ze2Var2.h(false));
        }
        jg5Var.b.addView(dh5Var, o6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        cg6 cg6Var = new cg6(launchActivity);
        jg5Var.g3 = cg6Var;
        cg6Var.setOnContentHeightChanged(new wc5(jg5Var, (byte) 1));
        jg5Var.b.addView(cg6Var, o6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jg5Var.h3 = new zf6(new me5(jg5Var));
        jo joVar = new jo(launchActivity, false, true, true);
        jg5Var.B1 = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, a73.h);
        joVar.setTypeface(bm.o());
        jg5Var.b.addView(jg5Var.k1);
        ne5 ne5Var = new ne5(jg5Var, launchActivity, jg5Var.A1, LaunchActivity.R(), jg5Var.H0);
        jg5Var.w1 = ne5Var;
        ne5Var.K = true;
        ne5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(jg5Var.S1)});
        ne5Var.getEditText().setLinkTextColor(-11683585);
        ne5Var.setHint(wi6.L0(2131743405));
        ne5Var.getEditText().addTextChangedListener(new oe5(jg5Var));
        ne5Var.v();
        pe5 pe5Var = new pe5(jg5Var, launchActivity);
        jg5Var.v1 = pe5Var;
        jg5Var.b.addView(pe5Var, o6f.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        jg5Var.u1 = frameLayout;
        frameLayout.addView(ne5Var, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(joVar, o6f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        joVar.setTranslationY(-bm.M(20.0f));
        jg5Var.b.addView((View) frameLayout, o6f.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        jg5Var.y1 = imageView3;
        int i15 = p0c.c6;
        r1c.R(imageView3, p0c.d0(jg5Var.Q(i15), 1, -1), null, r1c.M(i15), jg5Var.H0);
        int i16 = p0c.Z6;
        k0c k0cVar = jg5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView3, i16, k0cVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new uc5(jg5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        jg5Var.x1 = imageView4;
        r1c.R(imageView4, p0c.d0(jg5Var.Q(i15), 1, -1), null, r1c.M(i15), jg5Var.H0);
        r1c.s(imageView4, p0c.p6, jg5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231468);
        imageView4.setOnClickListener(new uc5(jg5Var, (byte) 4));
        frameLayout.addView(imageView3, o6f.e(48, 48, 85));
        frameLayout.addView(imageView4, o6f.e(48, 48, 85));
        jg5Var.b.addView(je5Var);
        he5Var.addView(fe5Var, o6f.c(-1.0f, -1));
        he5Var.addView(ee5Var, o6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jg5Var.b.addView(he5Var, o6f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        jg5Var.z0(false);
        jg5Var.E1.f();
        if (r5) {
            jg5Var.c4.I(jg5Var.b4, false);
        }
        jg5Var.y2 = jg5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            jg5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (bf2.T(jg5Var.O2) && (chat2 = jg5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            jg5Var.b.addView(textView, o6f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            uz7 uz7Var = new uz7(launchActivity);
            uz7Var.setTextColor(-1);
            uz7Var.setSelectorColor(-9598483);
            uz7Var.setTextOffset(bm.M(10.0f));
            uz7Var.setItemCount(5);
            ?? uz7Var2 = new uz7(launchActivity);
            uz7Var2.setItemCount(5);
            uz7Var2.setTextColor(-1);
            uz7Var2.setSelectorColor(-9598483);
            uz7Var2.setTextOffset(-bm.M(10.0f));
            ?? uz7Var3 = new uz7(launchActivity);
            uz7Var3.setItemCount(5);
            uz7Var3.setTextColor(-1);
            uz7Var3.setSelectorColor(-9598483);
            uz7Var3.setTextOffset(-bm.M(34.0f));
            ue5 ue5Var = new ue5(launchActivity);
            jg5Var.I1 = ue5Var;
            ue5Var.setLines(1);
            ue5Var.setSingleLine(true);
            ue5Var.setEllipsize(TextUtils.TruncateAt.END);
            ue5Var.setGravity(17);
            ue5Var.setTextColor(-1);
            ue5Var.setTypeface(bm.o());
            ue5Var.setTextSize(1, 14.0f);
            jg5Var.b.addView(ue5Var, o6f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            ue5Var.setOnClickListener(new yc5(jg5Var, uz7Var, uz7Var2, uz7Var3, chat, k5Var, inputPeer2, (byte) 0));
            we5 we5Var = new we5(launchActivity2, uz7Var, uz7Var2, uz7Var3);
            jg5Var.G1 = we5Var;
            we5Var.setWeightSum(1.0f);
            we5Var.setOrientation(0);
            jg5Var.b.addView(we5Var, o6f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            we5Var.addView(uz7Var, o6f.l(0.5f, 0, 270));
            uz7Var.setMinValue(0);
            uz7Var.setMaxValue(365);
            uz7Var.setWrapSelectorWheel(false);
            uz7Var.setFormatter(new wn0(currentTimeMillis, calendar, i17, (byte) 1));
            mu muVar = new mu(this, uz7Var, (Object) uz7Var2, (Object) uz7Var3, (byte) 12);
            uz7Var.setOnValueChangedListener(muVar);
            uz7Var2.setMinValue(0);
            uz7Var2.setMaxValue(23);
            we5Var.addView((View) uz7Var2, o6f.l(0.2f, 0, 270));
            uz7Var2.setFormatter(new ad5((byte) 0));
            uz7Var2.setOnValueChangedListener(muVar);
            uz7Var3.setMinValue(0);
            uz7Var3.setMaxValue(59);
            uz7Var3.setValue(0);
            uz7Var3.setFormatter(new ad5((byte) 1));
            we5Var.addView((View) uz7Var3, o6f.l(0.3f, 0, 270));
            uz7Var3.setOnValueChangedListener(muVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            uz7Var.setValue(i18 != i19 ? 1 : 0);
            uz7Var3.setValue(i20);
            uz7Var2.setValue(i21);
            jg5Var = this;
            dk.g(ue5Var, textView, 0L, 604800L, 2, uz7Var, uz7Var2, uz7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        xe5 xe5Var = new xe5(jg5Var, (ViewGroup) jg5Var.getWindow().getDecorView(), jg5Var.b);
        jg5Var.R3 = xe5Var;
        xe5Var.E = new ye5(jg5Var);
        fe5Var.setPinchToZoomHelper(xe5Var);
        jg5Var.n1.setOnClickListener(new View.OnClickListener(jg5Var) {
            public final jg5 b;

            {
                this.b = jg5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                jg5 jg5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = jg5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            jg5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                jg5Var2.Y1[0].d(1, false);
                                if (jg5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    ze5 ze5Var = new ze5(jg5Var2, launchActivity3, z22);
                                    jg5Var2.p2 = ze5Var;
                                    ze5Var.setBottomPadding(jg5Var2.b.getPaddingBottom());
                                    jg5Var2.c.addView(jg5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            jg5Var2.H1(true, false);
                            jg5Var2.G1(false);
                            jg5Var2.P2.B();
                            jg5Var2.z0(true);
                            jg5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        de5 de5Var2 = jg5Var2.P3;
                        gx3 gx3Var = de5Var2.i0;
                        if (de5Var2.h0) {
                            bm.r(gx3Var);
                        }
                        bm.h3(gx3Var, 3000L);
                        de5Var2.h0 = true;
                        ze2 ze2Var22 = jg5Var2.P2;
                        if (ze2Var22 != null && !ze2Var22.k()) {
                            jg5Var2.A1();
                            jg5.h1(launchActivity3, new wc5(jg5Var2, (byte) 5), false, false);
                            return;
                        }
                        jg5Var2.dismiss();
                        return;
                }
            }
        });
        jg5Var.F1(false);
        jg5Var.A1();
        jg5Var.G1(false);
        jg5Var.H1(false, false);
        jg5Var.q1(0.0f);
        jg5Var.I1();
        jg5Var.b.addView(new FrameLayout(launchActivity2), o6f.e(-1, 200, 87));
        jg5Var.q1.setOnClickListener(new uc5(jg5Var, (byte) 5));
        jg5Var.F0();
        cdf.a(jg5Var.n1);
        cdf.a(jg5Var.o1);
        cdf.a(jg5Var.l1);
        cdf.a(jg5Var.m1);
        cdf.a(jg5Var.r1);
        cdf.a(jg5Var.p1);
        cdf.a(jg5Var.q1);
        ViewGroup viewGroup2 = jg5Var.b;
        xc5 xc5Var = new xc5(jg5Var, (byte) 1);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(viewGroup2, xc5Var);
    }

    public static void O0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        jg5 jg5Var;
        TLRPC.GroupCall groupCall;
        ze2 ze2Var;
        if (o5 == null && y1a.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (ze2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = ze2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !ze2Var.k()) {
                        if (y1a.Q0 == null && launchActivity != null) {
                            y1a y1aVar = new y1a(launchActivity, k5Var, ze2Var, pk7.u1(k5Var.a).M0(Long.valueOf(ze2Var.c)));
                            y1a.Q0 = y1aVar;
                            y1aVar.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = pk7.u1(k5Var.a).M0(Long.valueOf(ze2Var.c));
                    ze2Var.b(true);
                    jg5Var = new jg5(launchActivity, k5Var, ze2Var, M0, null, z, str);
                    o5 = jg5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                ze2 g1 = pk7.u1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    jg5 jg5Var2 = new jg5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = jg5Var2;
                    jg5Var = jg5Var2;
                } else {
                    return;
                }
            }
            jg5Var.X1 = launchActivity2;
            bm.g3(new fp3((byte) 11));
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
                return wi6.M0(2131742976, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return wi6.M0(2131742974, null);
            } else {
                return wi6.M0(2131742973, null);
            }
        }
        return wi6.M0(2131742972, null);
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return wi6.a0(null, null, 2131742970, str);
            }
            return wi6.M0(2131742971, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return wi6.M0(2131742969, null);
            }
            return wi6.M0(2131742968, null);
        } else {
            return wi6.M0(2131742967, null);
        }
    }

    public static String X0() {
        String[] strArr = l04.h[(int) Math.floor(Math.random() * 8.0d)];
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
            ze2 ze2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && bf2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                de deVar = alertDialog$Builder.a;
                if (isConference) {
                    deVar.S = wi6.M0(2131742941, null);
                    deVar.U = wi6.M0(2131742942, null);
                } else if (bf2.W(chat)) {
                    deVar.S = wi6.M0(2131742944, null);
                    deVar.U = wi6.M0(2131742945, null);
                } else {
                    deVar.S = wi6.M0(2131742834, null);
                    deVar.U = wi6.M0(2131742835, null);
                }
                sharedInstance.getAccount();
                dj2[] dj2VarArr = new dj2[1];
                LinearLayout i = nu9.i(context, 1);
                if (!sharedInstance.isConference() || (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator)) {
                    dj2 dj2Var = new dj2(context, 1);
                    dj2VarArr[0] = dj2Var;
                    dj2Var.setBackground(p0c.L0(false));
                    if (z) {
                        dj2VarArr[0].setTextColor(p0c.v0(null, p0c.d5, false));
                    } else {
                        dj2VarArr[0].setTextColor(p0c.v0(null, p0c.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) dj2VarArr[0].getCheckBoxView();
                        int i2 = p0c.ah;
                        int i3 = p0c.Yg;
                        int i4 = p0c.Wg;
                        checkBoxSquare.s = i2;
                        checkBoxSquare.w = i3;
                        checkBoxSquare.x = i4;
                        checkBoxSquare.invalidate();
                    }
                    dj2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        dj2VarArr[0].e(wi6.M0(2131742943, null), "", false, false, false);
                    } else if (bf2.W(chat)) {
                        dj2VarArr[0].e(wi6.M0(2131742946, null), "", false, false, false);
                    } else {
                        dj2VarArr[0].e(wi6.M0(2131742836, null), "", false, false, false);
                    }
                    dj2 dj2Var2 = dj2VarArr[0];
                    if (wi6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (wi6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var2.setPadding(M, 0, M2, 0);
                    i.addView(dj2VarArr[0], o6f.o(-1, -2));
                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(i);
                deVar.J = p0c.Yg;
                alertDialog$Builder.j(wi6.M0(2131742837, null), new cp1(ze2Var, dj2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                if (z) {
                    deVar.N0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        deVar.getWindow().setType(2038);
                    } else {
                        deVar.getWindow().setType(2003);
                    }
                    deVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    deVar.k(p0c.v0(null, p0c.dh, false));
                }
                deVar.show();
                if (!z) {
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        r1c.X(textView, p0c.eh, null);
                    }
                    deVar.p(p0c.v0(null, p0c.Qg, false));
                    return;
                }
                return;
            }
            m1(ze2Var, false, selfId, runnable);
        }
    }

    public static void m1(ze2 ze2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ze2Var != null) {
            ArrayList arrayList = ze2Var.f;
            ArrayList arrayList2 = ze2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(j);
            if (groupCallParticipant != null) {
                ze2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                ze2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (fc7.F1(((af2) arrayList.get(i)).a.peer) == fc7.F1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = ze2Var.b;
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
        xw7.e().k(xw7.w2, new Object[0]);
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

    public final void A0(qg5 qg5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (qg5Var.getRenderer() == null) {
                    qg5Var.setRenderer(jh5.c(this.N3, this.P3, qg5Var, null, null, qg5Var.getParticipant(), this.P2, this));
                }
            } else if (qg5Var.getRenderer() != null) {
                qg5Var.getRenderer().setPrimaryView(null);
                qg5Var.setRenderer(null);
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
        TLObject M0;
        ze2 ze2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        ze2 ze2Var2 = this.P2;
        t7 t7Var = this.X2;
        t7 t7Var2 = this.Z2;
        if (ze2Var2 == null || ze2Var2.k()) {
            this.Y2.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.P2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.a2) {
            return;
        }
        k5 k5Var = this.j1;
        TLRPC.Chat M02 = pk7.u1(k5Var.a).M0(Long.valueOf(V0()));
        if (M02 != null) {
            this.O2 = M02;
        }
        boolean y = bf2.y(3, this.O2);
        c8 c8Var = this.a3;
        if (!y && (((bf2.T(this.O2) && ((chat2 = this.O2) == null || !chat2.megagroup)) || (!bf2.t0(this.O2) && !bf2.y(3, this.O2))) && (!bf2.T(this.O2) || (chat = this.O2) == null || chat.megagroup || !bf2.t0(chat)))) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
        ze2 ze2Var3 = this.P2;
        c8 c8Var2 = this.p3;
        c8 c8Var3 = this.o3;
        if (ze2Var3 != null && (groupCall2 = ze2Var3.b) != null && groupCall2.can_change_messages_enabled) {
            if (groupCall2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            c8Var3.setVisibility(i5);
            if (this.P2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            c8Var2.setVisibility(i6);
        } else {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(fc7.F1(this.q2));
        ze2 ze2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (ze2Var4 != null && !ze2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (hqa.F0) {
            i = 2131232275;
        } else {
            i = 2131232274;
        }
        c8Var4.setIcon(i);
        if (hqa.F0) {
            i2 = 2131742753;
        } else {
            i2 = 2131742754;
        }
        c8Var4.setSubtext(wi6.M0(i2, null));
        ze2 ze2Var5 = this.P2;
        if (ze2Var5 != null && !ze2Var5.k() && DictationAsr.a0()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i3);
        boolean a = zf6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744791;
        } else {
            i4 = 2131744792;
        }
        c8Var5.setSubtext(wi6.M0(i4, null));
        C1();
        boolean C0 = C0();
        c8 c8Var6 = this.n3;
        c8 c8Var7 = this.b3;
        c8 c8Var8 = this.j3;
        c8 c8Var9 = this.k3;
        if (C0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (e1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (c1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (this.P2.c() && !this.P2.k()) {
                c8Var9.setVisibility(0);
            } else {
                c8Var9.setVisibility(8);
            }
            t7Var2.setVisibility(8);
            boolean z4 = this.P2.w;
            fg5 fg5Var = this.S2;
            fg5Var.f = z4;
            fg5Var.d = 1.0f;
            fg5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            wc5 wc5Var = this.t3;
            if (z5) {
                if (wc5Var == null) {
                    wc5 wc5Var2 = new wc5(this, (byte) 6);
                    this.t3 = wc5Var2;
                    bm.h3(wc5Var2, 1000L);
                }
                c8Var8.setText(wi6.M0(2131742796, null));
            } else {
                if (wc5Var != null) {
                    bm.r(wc5Var);
                    this.t3 = null;
                }
                c8Var8.setText(wi6.M0(2131742821, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(wi6.M0(2131742907, null), 2131232367, null);
            } else {
                c8Var9.k(wi6.M0(2131742909, null), 2131232366, null);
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
            if (!z && ((this.P2.c() || z2) && !this.P2.k())) {
                if (z2) {
                    t7Var2.setVisibility(8);
                    c8Var9.setVisibility(0);
                    c8Var9.k(wi6.M0(2131742907, null), 2131232367, null);
                    c8Var9.setContentDescription(wi6.M0(2131742907, null));
                } else {
                    c8Var9.k(wi6.M0(2131742909, null), 2131232366, null);
                    c8Var9.setContentDescription(wi6.M0(2131742909, null));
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
        c8 c8Var10 = this.i3;
        if (C02 && this.P2.b.can_change_join_muted && !c1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        if (c1() && ((ze2Var = this.P2) == null || (groupCall = ze2Var.b) == null || !groupCall.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        t7Var.Q(4, z3);
        this.c3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.r3;
        if (visibility != 0 && c8Var10.getVisibility() != 0 && c8Var.getVisibility() != 0 && c8Var9.getVisibility() != 0 && c8Var8.getVisibility() != 0 && c8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.Z1;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.Q2) && !e1() && this.q2 != null) {
            l5Var.setVisibility(0);
            long F1 = fc7.F1(this.q2);
            boolean D = qi3.D(F1);
            int i7 = k5Var.a;
            if (D) {
                M0 = pk7.u1(i7).Z1(Long.valueOf(F1));
            } else {
                M0 = pk7.u1(i7).M0(Long.valueOf(-F1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 != null && !bf2.W(chat3) && e1() && c8Var.getVisibility() == 8) {
            t7Var.setVisibility(8);
        } else {
            t7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != bm.M(96.0f)) {
            layoutParams.rightMargin = bm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
    }

    @Override
    public final boolean B() {
        return !this.P3.b;
    }

    public final int B0() {
        rf5 rf5Var = this.F1;
        int childCount = rf5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = rf5Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void B1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.B1():void");
    }

    public final boolean C0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            ze2 ze2Var = this.P2;
            if (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return bf2.w(14, this.O2);
    }

    public final void C1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        ze2 ze2Var;
        if (this.h3 != null) {
            int i = 0;
            if (zf6.a() && (ze2Var = this.P2) != null && !ze2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            zf6 zf6Var = this.h3;
            if (z) {
                if (!zf6Var.d) {
                    final zf6 zf6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!zf6Var2.d) {
                        zf6Var2.d = true;
                        final ue3 w0 = DictationAsr.w0(iq3.f(context, i2, j));
                        boolean M = DictationAsr.M();
                        zf6Var2.c = M;
                        if (M) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                np3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        np3 np3Var = k0[i3];
                                        if (DictationAsr.N(np3Var) && DictationAsr.V(np3Var)) {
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
                        if (zf6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        nu9.s(str, sb);
                        DictationAsr.O0((np3) w0.b, false, new op3() {
                            @Override
                            public final void a(boolean z3) {
                                zf6 zf6Var3 = zf6.this;
                                ue3 ue3Var = w0;
                                if (!zf6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    zf6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new n86(zf6Var3, ue3Var, (byte) 10), "LiveCaptions");
                                zf6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (zf6Var.d) {
                zf6 zf6Var3 = this.h3;
                if (zf6Var3.d) {
                    zf6Var3.d = false;
                    Thread thread = zf6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        zf6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                cg6 cg6Var = this.g3;
                cg6Var.getClass();
                ArrayList arrayList = new ArrayList(cg6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bg6 bg6Var = (bg6) obj;
                    cg6Var.a.remove(bg6Var);
                    cg6Var.removeView(bg6Var);
                }
            }
        }
    }

    public final void D0() {
        if (this.G3) {
            this.G3 = false;
            bm.r(this.m4);
        }
        if (this.H3) {
            this.H3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.r1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void D1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.D1(int, boolean):void");
    }

    @Override
    public final void E() {
        LaunchActivity launchActivity;
        ze2 ze2Var;
        ze2 ze2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        de5 de5Var = this.P3;
        if (de5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((jh5) arrayList2.get(i)).f();
                de5Var.removeView((View) arrayList2.get(i));
                ((jh5) arrayList2.get(i)).e();
                ((jh5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (de5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(de5Var);
            }
        }
        zf6 zf6Var = this.h3;
        if (zf6Var.d) {
            zf6Var.d = false;
            Thread thread = zf6Var.e;
            if (thread != null) {
                thread.interrupt();
                zf6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.E();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (o5 == this) {
            o5 = null;
        }
        p5 = false;
        VoIPService.audioLevelsCallback = null;
        qh5.k(getContext());
        ze2 ze2Var3 = this.P2;
        if (ze2Var3 != null) {
            ArrayList arrayList3 = ze2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            ze2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.k2 && (launchActivity = this.X1) != null && !launchActivity.isFinishing() && (ze2Var = this.P2) != null) {
            LaunchActivity launchActivity2 = this.X1;
            k5 k5Var = this.j1;
            long j = ze2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ze2Var2 = sharedInstance.groupCall) != null && (groupCall = ze2Var2.b) != null && groupCall.id == j) {
                O0(launchActivity2, k5Var, null, null, false, null);
            } else {
                xw7.e().a(new if5(j, launchActivity2, k5Var), xw7.w2);
            }
        }
    }

    public final void E0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.E0():void");
    }

    public final void E1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        ze2 ze2Var = this.P2;
        int i = currentTime - ze2Var.b.record_start_date;
        boolean z = ze2Var.w;
        c8 c8Var = this.j3;
        if (z) {
            c8Var.setSubtext(bm.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void F0() {
        this.u1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom());
        this.v1.invalidate();
        L0();
        K0();
        I0();
        J0();
        M0();
        this.k1.setAlpha(1.0f - this.k5.e);
        G0();
        H0();
    }

    public final void F1(boolean z) {
        float interpolation;
        float f;
        we5 we5Var = this.G1;
        if ((we5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (we5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            vd5 vd5Var = this.k4;
            bm.r(vd5Var);
            vd5Var.run();
            ze2 ze2Var = this.P2;
            rf5 rf5Var = this.F1;
            if (ze2Var != null && !ze2Var.k()) {
                rf5Var.setVisibility(0);
            } else {
                rf5Var.setVisibility(4);
            }
            boolean W = bf2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(wi6.M0(2131742961, null));
            } else {
                c8Var.setText(wi6.M0(2131742868, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (a73.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            a73 a73Var = a73.f;
            this.L2 = a73Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * a73Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        we5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        qf5 qf5Var = this.K1;
        qf5Var.setAlpha(f);
        qf5Var.setScaleX(interpolation);
        qf5Var.setScaleY(interpolation);
        ue5 ue5Var = this.I1;
        ue5Var.setScaleX(f3);
        ue5Var.setScaleY(f3);
        ue5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != we5Var.getVisibility()) {
            we5Var.setVisibility(i);
            ue5Var.setVisibility(i);
        }
    }

    public final void G0() {
        int i;
        float f = this.s3.b.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        qe5 qe5Var = this.u1;
        qe5Var.setAlpha(f);
        pe5 pe5Var = this.v1;
        pe5Var.setAlpha(f);
        if (qe5Var.getVisibility() != i) {
            qe5Var.setVisibility(i);
            pe5Var.setVisibility(i);
            if (i == 8) {
                ne5 ne5Var = this.w1;
                if (ne5Var.isFocused()) {
                    ne5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        f0d f0dVar = this.o1;
        if (f0dVar != null && f0dVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            qd5 qd5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                f0dVar.c(2131232449, -1, 0, 0.3f, true, wi6.M0(2131742910, null), false, z);
                if (!bf2.t0(this.O2) && (!bf2.N(this.O2) || !bf2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                kg5 kg5Var = (kg5) qd5Var.c.get(f0dVar);
                if (kg5Var != null) {
                    kg5Var.d.a(z4, z);
                    f0dVar.setEnabled(z4);
                }
                f0dVar.b(true, false);
                return;
            }
            kg5 kg5Var2 = (kg5) qd5Var.c.get(f0dVar);
            if (kg5Var2 != null) {
                kg5Var2.d.a(true, z);
                f0dVar.setEnabled(true);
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
                f0dVar.c(2131230919, -1, 0, 0.1f, true, wi6.M0(2131742976, null), false, z);
            } else if (z3) {
                f0dVar.c(2131230927, -1, 0, 0.3f, true, wi6.M0(2131742712, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                f0dVar.c(2131230922, -1, 0, 0.1f, true, wi6.M0(2131742974, null), false, z);
            } else {
                f0dVar.c(2131230927, -1, 0, 0.1f, true, wi6.M0(2131742712, null), false, z);
            }
            f0dVar.b(z3, z);
            U0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.P1 != i) {
                this.P1 = i;
                bm.P3(this.Q1, i);
            }
            f0d f0dVar2 = this.m1;
            if (f0dVar2.getVisibility() == 0) {
                f0dVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                if (U0() != 1) {
                    z5 = true;
                }
                f0dVar2.b(z5, z);
            }
        }
    }

    public final void H0() {
        int i;
        hf9 hf9Var = this.z1;
        if (hf9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            hf9Var.setAlpha(f);
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            hf9 hf9Var2 = this.z1;
            if (!hf9Var2.O0 && f == 1.0f) {
                hf9Var2.O0 = true;
            }
        }
    }

    public final void H1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.H1(boolean, boolean):void");
    }

    public final void I0() {
        boolean z = r5;
        qd5 qd5Var = this.k1;
        if (z) {
            qd5Var.setTranslationX(0.0f);
            qd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        mn0 mn0Var = this.k5;
        if (z2) {
            qd5Var.setTranslationX(mn0Var.e * bm.M(94.0f));
            qd5Var.setTranslationY(0.0f);
            return;
        }
        qd5Var.setTranslationX(0.0f);
        qd5Var.setTranslationY(mn0Var.e * bm.M(94.0f));
    }

    public final void I1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        bf5 bf5Var = this.D1;
        if (bf5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    de5 de5Var = this.P3;
                    de5Var.getClass();
                    if (de5Var.x.get(fc7.F1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long F1 = fc7.F1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = pk7.u1(i4).Z1(Long.valueOf(F1));
                                M0 = null;
                            } else {
                                M0 = pk7.u1(i4).M0(Long.valueOf(F1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(moc.k(user, true), new vkc(bm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new vkc(bm.o()), 0);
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
                String J0 = wi6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                bf5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            xxa subtitleTextView = bf5Var.getSubtitleTextView();
            if (e1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(wi6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                bf5Var.invalidate();
                float f3 = 0.0f;
                bf5Var.getSubtitleTextView().setPivotX(0.0f);
                bf5Var.getSubtitleTextView().setPivotY(bf5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = bf5Var.getSubtitleTextView().animate();
                if (this.i4) {
                    f = 0.98f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (this.i4) {
                    f2 = 0.9f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!this.i4) {
                    f3 = 1.0f;
                }
                scaleY.alpha(f3).setDuration(150L);
                bm.V3(bf5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void J0() {
        boolean z = r5;
        zd5 zd5Var = this.a4;
        if (z) {
            zd5Var.setTranslationX(0.0f);
            zd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        mn0 mn0Var = this.k5;
        if (z2) {
            zd5Var.setTranslationX(mn0Var.e * bm.M(94.0f));
            zd5Var.setTranslationY(0.0f);
            return;
        }
        zd5Var.setTranslationX(0.0f);
        zd5Var.setTranslationY(mn0Var.e * bm.M(94.0f));
    }

    public final void J1(boolean z) {
        ze2 ze2Var = this.P2;
        ud5 ud5Var = this.T2;
        if (ze2Var == null) {
            if (bf2.W(this.O2)) {
                ud5Var.b(wi6.M0(2131742935, null), z);
                return;
            } else {
                ud5Var.b(wi6.M0(2131742814, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ze2Var.b.title);
        bf5 bf5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(bf5Var.getTitle())) {
                ze2 ze2Var2 = this.P2;
                bf5 bf5Var2 = this.D1;
                if (z) {
                    bf5Var2.Q(ze2Var2.b.title, true, 180L, null);
                    bf5Var.getTitleTextView().setOnClickListener(new uc5(this, (byte) 7));
                } else {
                    bf5Var2.setTitle(ze2Var2.b.title);
                }
                ud5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(bf5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                bf5 bf5Var3 = this.D1;
                if (z) {
                    bf5Var3.Q(chat2.title, true, 180L, null);
                    bf5Var.getTitleTextView().setOnClickListener(new uc5(this, (byte) 8));
                } else {
                    bf5Var3.setTitle(chat2.title);
                }
                if (bf2.W(this.O2)) {
                    if (e1()) {
                        ud5Var.b(this.O2.title, z);
                    } else {
                        ud5Var.b(wi6.M0(2131742920, null), z);
                    }
                } else {
                    ud5Var.b(wi6.M0(2131742779, null), z);
                }
            } else if (this.O2 == null) {
                bf5Var.setTitle(wi6.M0(2131751779, null));
                ud5Var.b(wi6.M0(2131751779, null), z);
            }
        }
        xxa titleTextView = bf5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new gg5(titleTextView));
                TextView textView = ud5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gg5(textView), (Drawable) null);
                TextView nextTextView = ud5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gg5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            ud5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            ud5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void K0() {
        float M;
        int i;
        float f = this.m5.f;
        jhd jhdVar = this.s3;
        float f2 = -((jhdVar.d() - this.b.getPaddingBottom()) + f + (bm.M(68.0f) * this.l5.e) + bm.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * bm.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * bm.M(94.0f)) - (bm.M(104.0f) * this.P3.c)) - bm.M(91.0f);
        }
        float V1 = bm.V1(M, f2, jhdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + V1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - bm.M(250.0f));
        cg6 cg6Var = this.g3;
        if (cg6Var != null) {
            i = cg6Var.getContentHeight();
            cg6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f3 = i;
        dh5 dh5Var = this.R1;
        dh5Var.setTranslationY(V1 - f3);
        dh5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void K1() {
        float f;
        f31 f31Var;
        boolean z;
        if (this.E != null) {
            int M = bm.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.r0) - bm.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.E;
            bf5 bf5Var = this.D1;
            frameLayout.setTranslationY(bm.V1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + bm.M(10.0f), bf5Var.getY() + (-this.E.getTop()) + bf5Var.getHeight(), f));
            b41 b41Var = b41.x;
            if (b41Var != null && (f31Var = b41Var.e) != null && f31Var.getParent() != null && f31Var.getParent().getParent() == this.E) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                f31Var.setTop(z);
            }
        }
    }

    public final void L0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * bm.M(64.0f)));
        }
    }

    public final void M0() {
        boolean z;
        float f = this.l5.e;
        float V1 = bm.V1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(V1);
        imageView.setScaleY(bm.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float V12 = bm.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(bm.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void N0() {
        jh5 jh5Var = this.K4;
        if (jh5Var != null) {
            jh5Var.a.setRoundCorners(bm.M(8.0f));
            jh5 jh5Var2 = this.K4;
            jh5Var2.h = false;
            jh5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        xi5 xi5Var = this.I4;
        if (xi5Var != null && !this.M4 && xi5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        xi5 xi5Var2 = this.I4;
        if (xi5Var2 != null) {
            xi5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        og5 og5Var = this.L4;
        if (og5Var != null) {
            og5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.I4 = null;
        this.J4 = null;
        this.L4 = null;
        this.K4 = null;
    }

    @Override
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(boolean z) {
        if (!this.N4 && this.U3) {
            if (z) {
                this.N4 = true;
                o1(false, this.I4);
                return;
            }
            N0();
            this.b.removeView(this.T3);
            this.T3 = null;
            this.o4.setVisibility(8);
            this.b.invalidate();
            this.U3 = false;
            this.N1.X = true;
            this.F1.invalidate();
            this.Q3.setVisibility(8);
            if (this.h2) {
                this.h2 = false;
                z0(true);
            }
            E0();
        }
    }

    public final void Q0(int[] iArr, int i) {
        if (e1()) {
            int i2 = p0c.th;
            iArr[0] = p0c.v0(null, i2, false);
            iArr[1] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.uh, false), p0c.v0(null, p0c.ih, false));
            iArr[2] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = p0c.v0(null, p0c.sh, false);
            iArr[1] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.hh, false), p0c.v0(null, p0c.ih, false));
            iArr[2] = p0c.v0(null, p0c.gh, false);
        } else if (i == 1) {
            iArr[0] = p0c.v0(null, p0c.ph, false);
            iArr[1] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.kh, false), p0c.v0(null, p0c.lh, false));
            iArr[2] = p0c.v0(null, p0c.jh, false);
        } else if (d1(i)) {
            iArr[0] = p0c.v0(null, p0c.Th, false);
            iArr[1] = p0c.v0(null, p0c.Uh, false);
            iArr[2] = p0c.v0(null, p0c.Vh, false);
        } else {
            int i3 = p0c.th;
            iArr[0] = p0c.v0(null, i3, false);
            iArr[1] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.vh, false), p0c.v0(null, p0c.wh, false));
            iArr[2] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = fp2.f(0.5f, p0c.v0(null, p0c.Rh, false), p0c.v0(null, p0c.Th, false));
        } else if (i == 1) {
            iArr[3] = fp2.f(0.75f, p0c.v0(null, p0c.kh, false), fp2.f(0.5f, p0c.v0(null, p0c.oh, false), p0c.v0(null, p0c.qh, false)));
        } else {
            iArr[3] = fp2.f(0.5f, p0c.v0(null, p0c.sh, false), p0c.v0(null, p0c.rh, false));
        }
    }

    public final void R0(af2 af2Var) {
        af2 af2Var2;
        if (af2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            de5 de5Var = this.P3;
            if (de5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            rf5 rf5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    rf5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                qi5 qi5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (af2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        jh5 jh5Var = (jh5) arrayList3.get(i2);
                        qg5 qg5Var = jh5Var.c;
                        if (qg5Var != null) {
                            qg5Var.setRenderer(null);
                            og5 og5Var = jh5Var.d;
                            if (og5Var != null) {
                                og5Var.setRenderer(null);
                            }
                            qg5 qg5Var2 = jh5Var.e;
                            if (qg5Var2 != null) {
                                qg5Var2.setRenderer(null);
                            }
                            arrayList.add(jh5Var.x);
                            jh5Var.b(false);
                            jh5Var.animate().alpha(0.0f).setListener(new af5(this, jh5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    qi5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        jh5 jh5Var2 = (jh5) arrayList3.get(i3);
                        if (jh5Var2.e != null && ((af2Var2 = jh5Var2.x) == null || !af2Var2.equals(af2Var))) {
                            arrayList.add(jh5Var2.x);
                            jh5Var2.b(false);
                            og5 og5Var2 = jh5Var2.d;
                            if (og5Var2 != null) {
                                og5Var2.setRenderer(null);
                            }
                            qg5 qg5Var3 = jh5Var2.c;
                            if (qg5Var3 != null) {
                                qg5Var3.setRenderer(null);
                            }
                            jh5Var2.animate().alpha(0.0f).setListener(new af5(this, jh5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    qi5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        bm.g3(new pi4(this, arrayList, (byte) 25));
                    }
                }
                ViewTreeObserver viewTreeObserver = rf5Var.getViewTreeObserver();
                mq1 mq1Var = new mq1(this, af2Var, !de5Var.b);
                this.e4 = mq1Var;
                viewTreeObserver.addOnPreDrawListener(mq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                rf5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (af2Var != null) {
                zd5 zd5Var = this.a4;
                if (zd5Var.getVisibility() != 0) {
                    zd5Var.setVisibility(0);
                    pg5 pg5Var = this.d4;
                    pg5Var.G(zd5Var, false);
                    this.h2 = true;
                    if (!de5Var.b) {
                        ArrayList arrayList4 = pg5Var.e;
                        cc6 cc6Var = (cc6) zd5Var.getLayoutManager();
                        if (cc6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((af2) arrayList4.get(i)).equals(af2Var)) {
                                    cc6Var.g1(i, bm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = rf5Var.getViewTreeObserver();
                    z zVar = new z(this, af2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                de5Var.h(af2Var);
                bm.Z3(zd5Var);
            } else if (rf5Var.getVisibility() != 0) {
                rf5Var.setVisibility(0);
                z0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = rf5Var.getViewTreeObserver();
                gf5 gf5Var = new gf5(this, (byte) 0);
                this.e4 = gf5Var;
                viewTreeObserver3.addOnPreDrawListener(gf5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = rf5Var.getViewTreeObserver();
                gf5 gf5Var2 = new gf5(this, (byte) 1);
                this.e4 = gf5Var2;
                viewTreeObserver4.addOnPreDrawListener(gf5Var2);
            }
        }
    }

    public final int U0() {
        Integer num = this.j5;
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
        TLRPC.Chat chat = this.O2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void W0(boolean z) {
        boolean z2;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(V0()));
        if (M0 != null && !bf2.t0(M0)) {
            TLRPC.ChatFull N0 = pk7.u1(i2).N0(V0());
            String K = bf2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = j47.o(pk7.u1(i2).P2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                tLMethod_messages_exportChatInvite.peer = pk7.n1(this.O2);
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new fk1(this, N0, z, (byte) 4));
                return;
            }
            k1(null, str, true, z);
        } else if (this.P2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                ze2 ze2Var = this.P2;
                tLMethod_phone_exportGroupCallInvite.call = ze2Var.h(ze2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod_phone_exportGroupCallInvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new dd5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView Y0() {
        if (!r5) {
            de5 de5Var = this.P3;
            if (de5Var.b) {
                return de5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.Y1;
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
        if (!this.j2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.j2 = true;
            this.t2.addAll(this.P2.g);
            this.u2.addAll(this.f2);
            this.v2.addAll(this.P2.j);
            this.w2.addAll(this.P2.m);
            this.x2.addAll(this.P2.l);
            this.I3 = sharedInstance.getCallState();
            ze2 ze2Var = this.P2;
            if (ze2Var == null) {
                ze2 ze2Var2 = sharedInstance.groupCall;
                this.P2 = ze2Var2;
                this.d4.c = ze2Var2;
                this.P3.setGroupCall(ze2Var2);
                ze2Var = this.P2;
                this.c4.c = ze2Var;
            }
            dh5 dh5Var = this.R1;
            if (dh5Var != null) {
                dh5Var.J0(this.j1.a, ze2Var.h(false));
            }
            this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            qf5 qf5Var = this.K1;
            if (qf5Var != null && qf5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, p0c.v0(null, p0c.mh, false), 0.3f, false, wi6.M0(2131742837, null), false, true);
                G1(true);
                if (bf2.W(this.O2)) {
                    i = 2131742954;
                } else {
                    i = 2131742853;
                }
                this.n3.setText(wi6.M0(i, null));
                rf5 rf5Var = this.F1;
                rf5Var.setVisibility(0);
                t7 t7Var = this.Y2;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rf5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rf5Var, View.TRANSLATION_Y, bm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qf5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qf5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(qf5Var, property, 0.0f);
                xxa xxaVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(xxaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(xxaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(xxaVar, property, 0.0f);
                xxa xxaVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(xxaVar2, property2, 0.0f), ObjectAnimator.ofFloat(xxaVar2, property3, 0.0f), ObjectAnimator.ofFloat(xxaVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(a73.g);
                animatorSet.addListener(new hf5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void a1(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User Z1 = pk7.u1(k5Var.a).Z1(Long.valueOf(j));
            if (Z1 != null) {
                de[] deVarArr = {new de(3, null, getContext())};
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = new TLMethod_phone_inviteToGroupCall();
                ze2 ze2Var = this.P2;
                tLMethod_phone_inviteToGroupCall.call = ze2Var.h(ze2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = Z1.id;
                tL_inputUser.access_hash = Z1.access_hash;
                tLMethod_phone_inviteToGroupCall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_inviteToGroupCall, new id5(this, j, deVarArr, Z1, z, tLMethod_phone_inviteToGroupCall));
                if (sendRequest != 0) {
                    bm.h3(new ga5(this, deVarArr, sendRequest, (byte) 1), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        float f;
        int M = bm.M(74.0f);
        float f2 = this.o2 - M;
        if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - bm.M(14.0f)));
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
        af2 af2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = xw7.x2;
        rf5 rf5Var = this.F1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            ze2 ze2Var = this.P2;
            if (ze2Var != null && ze2Var.b.id == l.longValue()) {
                ze2 ze2Var2 = this.P2;
                if (ze2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.i2 > 0L ? 1 : (this.i2 == 0L ? 0 : -1));
                k5 k5Var = this.j1;
                if (i9 == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !ze2Var2.k())) {
                    try {
                        Intent intent = new Intent(this.X1, VoIPService.class);
                        intent.putExtra("chat_id", V0());
                        intent.putExtra("createGroupCall", false);
                        intent.putExtra("hasFewPeers", this.Q2);
                        intent.putExtra("peerChannelId", this.N2.channel_id);
                        intent.putExtra("peerChatId", this.N2.chat_id);
                        intent.putExtra("peerUserId", this.N2.user_id);
                        intent.putExtra("hash", this.R2);
                        intent.putExtra("peerAccessHash", this.N2.access_hash);
                        intent.putExtra("is_outgoing", true);
                        intent.putExtra("start_incall_activity", false);
                        intent.putExtra("account", k5Var.a);
                        intent.putExtra("scheduleDate", this.Y3);
                        this.X1.startService(intent);
                    } catch (Throwable th) {
                        zf4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    bm.h3(new wc5(this, (byte) 3), 3000L);
                }
                if (e1() && !this.P2.k()) {
                    if (!this.k2) {
                        this.k2 = true;
                        dismiss();
                        return;
                    }
                    return;
                }
                if (!this.j2 && VoIPService.getSharedInstance() != null) {
                    this.P2.b(false);
                    Z0();
                    VoIPService.getSharedInstance().playConnectedSound();
                }
                A1();
                int childCount = rf5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = rf5Var.getChildAt(i10);
                    if (childAt instanceof xi5) {
                        ((xi5) childAt).a(true, false);
                    }
                }
                if (this.I4 != null) {
                    this.h2 = true;
                } else {
                    z0(true);
                }
                I1();
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.v3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                H1(true, booleanValue);
                J1(true);
                if (z && ((b = this.v3) == 1 || b == 0)) {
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
                                ArrayList arrayList = pk7.u1(k5Var.a).y;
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
                            if (qi3.D(longValue)) {
                                TLRPC.User Z1 = pk7.u1(k5Var.a).Z1(l2);
                                if (Z1 != null) {
                                    if (this.P2.b.participants_count < 250 || moc.y(Z1) || Z1.verified || i8 != 0) {
                                        Y0().k(0L, 44, Z1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = pk7.u1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !bf2.r0(M02) || M02.verified || i8 != 0) {
                                    Y0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == xw7.z2) {
            de5 de5Var = this.P3;
            if (de5Var.b && this.P2 != null) {
                boolean c = de5Var.c();
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && de5Var.b && (af2Var = de5Var.e) != null && ze2Var3.d.f(fc7.F1(af2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    af2 af2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        af2 af2Var3 = (af2) arrayList2.get(i8);
                        if (this.P2.P.g(fc7.F1(af2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = af2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && de5Var.d != fc7.F1(groupCallParticipant3.peer)) {
                                af2Var2 = af2Var3;
                            }
                        }
                        i8++;
                    }
                    if (af2Var2 != null) {
                        R0(af2Var2);
                    }
                }
            }
            de5Var.setVisibleParticipant(true);
            I1();
        } else if (i == xw7.V4) {
            s1(((Float) objArr[0]).floatValue());
        } else if (i == xw7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (bf2.W(this.O2)) {
                        M0 = wi6.M0(2131742925, null);
                    } else {
                        M0 = wi6.M0(2131742792, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = o40.l(new StringBuilder(wi6.M0(2131751061, null)), "\n", str);
                } else if (bf2.W(this.O2)) {
                    M0 = wi6.M0(2131742951, null);
                } else {
                    M0 = wi6.M0(2131742843, null);
                }
                AlertDialog$Builder K = dk.K(getContext(), wi6.M0(2131742779, null), M0);
                K.i(new cd5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        } else if (i == xw7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == xw7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long F1 = fc7.F1(this.q2);
            ze2 ze2Var4 = this.P2;
            if (ze2Var4 != null && chatFull.id == (-F1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ze2Var4.d.f(F1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                z0(true);
                bm.Z3(rf5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt2 = this.q4.getChildAt(i8);
                        if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            c8 c8Var = (c8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131742979;
                            } else {
                                i5 = 2131742889;
                            }
                            String M03 = wi6.M0(i5, null);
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
        } else if (i == xw7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
            }
        } else if (i == xw7.C2) {
            int childCount2 = rf5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                cj9 J = rf5Var.J(rf5Var.getChildAt(i8));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof xi5) {
                        xi5 xi5Var = (xi5) view;
                        if (xi5Var.getParticipant() != null) {
                            xi5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == xw7.G0) {
            Long l3 = (Long) objArr[0];
            long F12 = fc7.F1(this.q2);
            if (this.P2 != null && F12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(F12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                z0(true);
                bm.Z3(rf5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt3 = this.q4.getChildAt(i8);
                        if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            c8 c8Var2 = (c8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131742980;
                            } else {
                                i3 = 2131742890;
                            }
                            String M04 = wi6.M0(i3, null);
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
        } else if (i == xw7.l0) {
            z0(true);
            bm.Z3(rf5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = pk7.w5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            bm.Z3(rf5Var);
        } else if (i == xw7.A2) {
            ze5 ze5Var = this.p2;
            if (ze5Var != null) {
                ze5Var.a(true, true);
            }
            A1();
        } else if (i == xw7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            xf5 xf5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            xf5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        pk5 pk5Var = this.u3;
        if (pk5Var != null) {
            pk5Var.dismiss();
        }
        this.h2 = true;
        xw7.e().k(xw7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        xw7.f(i).n(this, xw7.O0);
        xw7.f(i2).n(this, xw7.x2);
        xw7.f(i2).n(this, xw7.V);
        xw7.f(i2).n(this, xw7.w1);
        xw7.f(i2).n(this, xw7.C2);
        xw7.f(i2).n(this, xw7.G0);
        xw7.f(i2).n(this, xw7.l0);
        xw7.f(i2).n(this, 2);
        xw7.f(i2).n(this, xw7.A2);
        xw7.f(i2).n(this, xw7.z2);
        xw7.f(i2).n(this, xw7.Y3);
        xw7.e().n(this, xw7.V4);
        xw7.e().n(this, xw7.E2);
        super.dismiss();
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (this.X1 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.X1.getSystemService("audio");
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
        ze2 ze2Var = this.P2;
        if (ze2Var != null && ze2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f0() {
        p5 = true;
        xw7.e().k(xw7.G2, new Object[0]);
        qh5.k(getContext());
        return false;
    }

    public final void f1(LaunchActivity launchActivity, ze2 ze2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ye2 ye2Var;
        if (view instanceof qg5) {
            R0(((qg5) view).getParticipant());
        } else if (view instanceof xi5) {
            w1((xi5) view);
        } else {
            boolean z2 = view instanceof rg5;
            Collection collection = null;
            eg5 eg5Var = this.E1;
            if (z2) {
                rg5 rg5Var = (rg5) view;
                if (rg5Var.getUser() != null) {
                    if (c1()) {
                        int i2 = i - eg5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - eg5Var.n);
                        } else {
                            int i3 = i - eg5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - eg5Var.s);
                            } else {
                                int i4 = i - eg5Var.f;
                                if (this.h2) {
                                    if (i4 >= 0) {
                                        ArrayList arrayList = this.v2;
                                        if (i4 < arrayList.size()) {
                                            l = (Long) arrayList.get(i4);
                                            z = false;
                                        }
                                    }
                                    l = null;
                                    z = false;
                                } else {
                                    if (i4 >= 0 && i4 < this.P2.j.size()) {
                                        l = (Long) this.P2.j.get(i4);
                                        z = false;
                                    }
                                    l = null;
                                    z = false;
                                }
                                if (z && (ye2Var = (ye2) this.P2.k.get(l)) != null) {
                                    g16 I = g16.I(this.c, this.H0, rg5Var);
                                    I.l(2131232143, wi6.M0(2131749132, null), new Runnable(this) {
                                        public final jg5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ye2 ye2Var2 = ye2Var;
                                            final jg5 jg5Var = this.b;
                                            jg5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            jg5 jg5Var2 = jg5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jg5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jg5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ze2 ze2Var2 = jg5Var.P2;
                                                    if (ze2Var2 != null) {
                                                        ye2Var2.b = false;
                                                        ze2Var2.k.put(l2, ye2Var2);
                                                        jg5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            jg5 jg5Var2 = jg5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jg5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jg5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                                    pk7.u1(jg5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ze2 ze2Var3 = jg5Var.P2;
                                                    if (ze2Var3 != null) {
                                                        ze2Var3.j.remove(l2);
                                                        jg5Var.P2.n.remove(l2);
                                                        jg5Var.P2.k.remove(l2);
                                                        jg5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ye2Var.a());
                                    I.b(2131232342, wi6.M0(2131749143, null), new Runnable(this) {
                                        public final jg5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ye2 ye2Var2 = ye2Var;
                                            final jg5 jg5Var = this.b;
                                            jg5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            jg5 jg5Var2 = jg5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jg5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jg5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ze2 ze2Var2 = jg5Var.P2;
                                                    if (ze2Var2 != null) {
                                                        ye2Var2.b = false;
                                                        ze2Var2.k.put(l2, ye2Var2);
                                                        jg5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            jg5 jg5Var2 = jg5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jg5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jg5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                                    pk7.u1(jg5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ze2 ze2Var3 = jg5Var.P2;
                                                    if (ze2Var3 != null) {
                                                        ze2Var3.j.remove(l2);
                                                        jg5Var.P2.n.remove(l2);
                                                        jg5Var.P2.k.remove(l2);
                                                        jg5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(p0c.a0(bm.M(8.0f), bm.M(8.0f), this.s2.getColor()));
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
                    this.X1.P0(this.a);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", rg5Var.getUser().id);
                    if (rg5Var.a.getImageReceiver().D()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.u0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == eg5Var.x) {
                if (bf2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && bf2.t0(chat)) {
                    W0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = pk7.u1(k5Var.a).N0(V0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    ze2 ze2Var2 = this.P2;
                    pk5 pk5Var = new pk5(context, i5, chat2, N0, ze2Var2.d, ze2Var2.n);
                    this.u3 = pk5Var;
                    pk5Var.setOnDismissListener(new cd5(this, (byte) 3));
                    pk5 pk5Var2 = this.u3;
                    pk5Var2.W1 = new md5(this);
                    pk5Var2.show();
                }
            } else if (i == eg5Var.y) {
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && ze2Var3.b != null) {
                    toc tocVar = new toc(launchActivity, this.a, new m83());
                    ze2 ze2Var4 = this.P2;
                    if (ze2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(ze2Var4.e).map(new h10((byte) 8)).collect(Collectors.toSet());
                    }
                    tocVar.o2.addAll(collection);
                    tocVar.b1(false, true);
                    tocVar.n2 = new wc5(this, (byte) 9);
                    tocVar.b1(false, true);
                    tocVar.p2 = new xg2(this, ze2Var, (byte) 24);
                    tocVar.show();
                }
            } else if (i == eg5Var.E) {
                l1();
            }
        }
    }

    public final void g1(ry0 ry0Var, de deVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.m2) {
            e eVar = (e) this.X1.O().getFragmentStack().get(this.X1.O().getFragmentStack().size() - 1);
            if (eVar instanceof zv1) {
                boolean da = ((zv1) eVar).da();
                this.m2 = true;
                this.n2 = true;
                fh fhVar = new fh(ry0Var, editTextBoldCursor, z, deVar, (byte) 19);
                if (da) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.h3(fhVar, j);
                return;
            }
            this.m2 = true;
            this.n2 = true;
            if (ry0Var != null) {
                ry0Var.s0(true);
            } else if (deVar != null) {
                deVar.l(true);
            }
            if (z) {
                bm.h3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void i1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((jh5) arrayList.get(i)).j(false);
        }
        pf5 pf5Var = this.A1;
        aad aadVar = pf5Var.w;
        if (aadVar != null) {
            aadVar.b(false);
        }
        pf5Var.G = true;
        this.w1.u();
    }

    public final void j1() {
        s5 = false;
        this.E1.f();
        zd5 zd5Var = this.a4;
        if (zd5Var.getVisibility() == 0) {
            this.d4.G(zd5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((jh5) arrayList.get(i)).j(true);
        }
        pf5 pf5Var = this.A1;
        aad aadVar = pf5Var.w;
        if (aadVar != null) {
            aadVar.b(true);
        }
        pf5Var.G = false;
        this.w1.v();
    }

    public final void k1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.k1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(p0c.v0(null, p0c.xh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = p0c.Qg;
                t7Var.O(p0c.v0(null, i, false), false);
                t7Var.O(p0c.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(p0c.v0(null, p0c.Ng, false));
            }
            int v0 = p0c.v0(null, p0c.Qg, false);
            v1(this.o3, v0);
            v1(this.p3, v0);
            v1(this.c3, v0);
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.n3, p0c.v0(null, p0c.eh, false));
            v1(this.a3, v0);
            v1(this.b3, v0);
            v1(this.i3, v0);
            v1(this.j3, v0);
            v1(this.k3, v0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void l1() {
        ze2 ze2Var = this.P2;
        if (ze2Var != null && ze2Var.b != null) {
            de deVar = new de(3, null, getContext());
            deVar.r(300L);
            TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.P2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_exportGroupCallInvite, new mo0(this, deVar, tLMethod_phone_exportGroupCallInvite, (byte) 29));
        }
    }

    public final void n1(org.telegram.tgnet.TLRPC.GroupCallParticipant r32, final long r33, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.n1(org.telegram.tgnet.TLRPC$GroupCallParticipant, long, int):void");
    }

    public final void o1(boolean r18, defpackage.xi5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.o1(boolean, xi5):void");
    }

    @Override
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        rf5 rf5Var = this.F1;
        if (rf5Var.getVisibility() == 0) {
            bm.Z3(rf5Var);
        }
        zd5 zd5Var = this.a4;
        if (zd5Var.getVisibility() == 0) {
            bm.Z3(zd5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((jh5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        ze5 ze5Var = this.p2;
        if (ze5Var != null) {
            ze5Var.a(false, false);
        } else if (this.U3) {
            P0(true);
        } else if (this.P3.b) {
            R0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((jh5) arrayList.get(i)).j(true);
        }
        ze5 ze5Var = this.p2;
        if (ze5Var != null && VoIPService.getSharedInstance() != null) {
            ze5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.add(this.j4);
    }

    @Override
    public final void onStateChanged(int i) {
        this.I3 = i;
        H1(isShowing(), false);
    }

    public final void p1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.w1.setText("");
        ze2 ze2Var = this.P2;
        if (ze2Var != null && ze2Var.b != null && (h = ze2Var.h(ze2Var.a)) != null) {
            ze2 ze2Var2 = this.P2;
            long j2 = ze2Var2.b.id;
            TLRPC.Peer peer = ze2Var2.J;
            if (peer != null) {
                j = qi3.n(peer);
            } else {
                j = znc.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void q1(float f) {
        float f2;
        int i;
        int i2;
        this.J3 = f;
        de5 de5Var = this.P3;
        if (de5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = de5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = p0c.Sg;
        int v0 = p0c.v0(null, i3, false);
        int i4 = p0c.Pg;
        int U0 = bm.U0(f, 1.0f, v0, p0c.v0(null, i4, false));
        this.K3 = U0;
        this.C1.setBackgroundColor(U0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = bm.U0(max, 1.0f, p0c.v0(null, i3, false), p0c.v0(null, i4, false));
        int U02 = bm.U0(f, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, p0c.ch, false));
        xf5 xf5Var = this.e2;
        if (xf5Var != null) {
            xf5Var.j = U02;
            wb wbVar = xf5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.s2.setColor(U02);
        this.t1.setColor(U02);
        this.u1.invalidate();
        rf5 rf5Var = this.F1;
        rf5Var.setGlowColor(U02);
        byte b = this.v3;
        if (b == 3 || d1(b)) {
            this.r1.invalidate();
        }
        View view = this.v4;
        if (view != null) {
            int i5 = this.K3;
            int[] iArr = this.y4;
            iArr[0] = i5;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.x4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.x4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.w4.setBackgroundColor(iArr[0]);
        }
        int U03 = bm.U0(f, 1.0f, p0c.v0(null, p0c.mh, false), p0c.v0(null, p0c.nh, false));
        this.p1.a(U03, U03);
        int U04 = bm.U0(f, 1.0f, p0c.v0(null, p0c.Ug, false), p0c.v0(null, p0c.Xg, false));
        int U05 = bm.U0(f, 1.0f, p0c.v0(null, p0c.Vg, false), p0c.v0(null, p0c.ah, false));
        int u0 = p0c.u0(p0c.xi, this.H0);
        int childCount = rf5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = rf5Var.getChildAt(i6);
            if (childAt instanceof ri5) {
                ri5 ri5Var = (ri5) childAt;
                if (c1()) {
                    ri5Var.a(u0, u0);
                } else {
                    ri5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof xi5;
                bf5 bf5Var = this.D1;
                if (z) {
                    xi5 xi5Var = (xi5) childAt;
                    if (bf5Var.getTag() != null) {
                        i2 = p0c.ah;
                    } else {
                        i2 = p0c.Vg;
                    }
                    xi5Var.f(i2, U05);
                } else if (childAt instanceof rg5) {
                    rg5 rg5Var = (rg5) childAt;
                    if (bf5Var.getTag() != null) {
                        i = p0c.ah;
                    } else {
                        i = p0c.Vg;
                    }
                    rg5Var.a(i, U05);
                }
            }
        }
        this.b.invalidate();
        rf5Var.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ze2 ze2Var = this.P2;
        togglegroupcallsettings.call = ze2Var.h(ze2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        wr3 wr3Var = Utilities.d;
        Objects.requireNonNull(wr3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(wr3Var, (byte) 0), new ed5(this, (byte) 0));
    }

    public final void s1(float f) {
        rf5 rf5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        cj9 N;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        ze2 ze2Var = this.P2;
        if (ze2Var != null && (rf5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(fc7.F1(this.q2))) != null) {
            de5 de5Var = this.P3;
            if (!de5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (N = rf5Var.N(indexOf + this.E1.d)) != null) {
                    View view = N.a;
                    if (view instanceof xi5) {
                        ((xi5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    zd5 zd5Var = this.a4;
                    if (i >= zd5Var.getChildCount()) {
                        break;
                    }
                    og5 og5Var = (og5) zd5Var.getChildAt(i);
                    if (fc7.F1(og5Var.getParticipant().peer) == fc7.F1(groupCallParticipant.peer)) {
                        og5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            de5Var.i(groupCallParticipant, f * 15.0f);
        }
    }

    @Override
    public final void show() {
        super.show();
        C1();
    }

    public final void t1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.R4 = i;
        this.S4 = i2;
        this.T4 = i3;
        this.U4 = i4;
        this.V4 = i5;
        this.W4 = i6;
        this.X4 = i7;
        this.Y4 = i8;
        this.Z4 = i9;
        this.a5 = i10;
        this.b5 = i11;
        this.c5 = i12;
        this.d5 = i13;
        this.e5 = i14;
        this.f5 = i15;
        this.g5 = i16;
    }

    public final void u1(float f) {
        rf5 rf5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) rf5Var.getLayoutParams()).topMargin));
        float M2 = f - bm.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        de5 de5Var = this.P3;
        xd5 xd5Var = this.U2;
        ud5 ud5Var = this.T2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.r0) / (a.getCurrentActionBarHeight() + ((M - this.r0) - bm.M(14.0f))));
            if (bm.S1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (bm.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float i3 = xr1.i(min, 0.1f, 1.2f, 1.0f);
            ud5Var.setScaleX(Math.max(0.9f, i3));
            ud5Var.setScaleY(Math.max(0.9f, i3));
            float f3 = 1.0f - (min * 1.2f);
            ud5Var.setAlpha((1.0f - de5Var.c) * Math.max(0.0f, f3));
            xd5Var.setScaleX(Math.max(0.9f, i3));
            xd5Var.setScaleY(Math.max(0.9f, i3));
            xd5Var.setAlpha((1.0f - de5Var.c) * Math.max(0.0f, f3));
        } else {
            ud5Var.setScaleX(1.0f);
            ud5Var.setScaleY(1.0f);
            ud5Var.setAlpha(1.0f - de5Var.c);
            xd5Var.setScaleX(1.0f);
            xd5Var.setScaleY(1.0f);
            xd5Var.setAlpha(1.0f - de5Var.c);
            if (this.J3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        we5 we5Var = this.G1;
        if (we5Var != null) {
            we5Var.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        }
        this.b.invalidate();
        K1();
    }

    public final boolean w1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.w1(android.view.View):boolean");
    }

    public final void x1(View view) {
        if (this.b2 == null) {
            jn5 jn5Var = new jn5(8, null, getContext(), true);
            this.b2 = jn5Var;
            jn5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, o6f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = bf2.W(this.O2);
            jn5 jn5Var2 = this.b2;
            if (W) {
                jn5Var2.setText(wi6.M0(2131742938, null));
            } else {
                jn5Var2.setText(wi6.M0(2131742820, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-bm.m);
        this.b2.c(view);
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.k5.e;
            qd5 qd5Var = this.k1;
            qd5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            qd5Var.invalidate();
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
            this.v1.invalidate();
            this.w1.invalidate();
        }
        if (i == 5) {
            K0();
            this.b.invalidate();
        }
    }

    public final void y1() {
        ze2 ze2Var = this.P2;
        if (ze2Var != null && ze2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            ze2 ze2Var2 = this.P2;
            togglegroupcallsettings.call = ze2Var2.h(ze2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
            wr3 wr3Var = Utilities.d;
            Objects.requireNonNull(wr3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(wr3Var, (byte) 0), new ed5(this, (byte) 1));
        }
    }

    public final void z0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg5.z0(boolean):void");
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
        ze2 ze2Var = this.P2;
        f0d f0dVar = this.q1;
        f0d f0dVar2 = this.m1;
        f0d f0dVar3 = this.o1;
        f0d f0dVar4 = this.l1;
        f0d f0dVar5 = this.n1;
        f0d f0dVar6 = this.p1;
        f0d f0dVar7 = this.r1;
        boolean z11 = true;
        qd5 qd5Var = this.k1;
        boolean z12 = false;
        if (ze2Var != null && !ze2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(fc7.F1(this.q2));
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !C0()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Boolean bool = this.i5;
            if (bool != null) {
                z6 = bool.booleanValue();
            } else {
                TLRPC.GroupCall groupCall = this.P2.b;
                if (groupCall != null && groupCall.messages_enabled) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if ((!z5 && this.P2.c()) || z4) {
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
            if (q5) {
                z9 = false;
            } else {
                z12 = z10;
            }
            qd5Var.c(f0dVar7, true, z);
            qd5Var.c(f0dVar6, true, z);
            qd5Var.c(f0dVar5, z8, z);
            qd5Var.c(f0dVar4, z12, z);
            qd5Var.c(f0dVar3, z7, z);
            qd5Var.c(f0dVar2, z9, z);
            qd5Var.c(f0dVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        qd5Var.c(f0dVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        qd5Var.c(f0dVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        qd5Var.c(f0dVar3, z11, z);
        qd5Var.c(f0dVar5, false, z);
        qd5Var.c(f0dVar4, false, z);
        qd5Var.c(f0dVar2, false, z);
        qd5Var.c(f0dVar, false, z);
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
    public final void o0(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
