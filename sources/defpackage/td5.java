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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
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
public final class td5 extends qy0 implements ut7, VoIPService.StateListener, wa4 {
    public static td5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final zc5 A1;
    public final d99 A2;
    public float A3;
    public boolean A4;
    public final ao B1;
    public boolean B2;
    public sd5 B3;
    public boolean B4;
    public final hb5 C1;
    public final kl0 C2;
    public sd5 C3;
    public RenderNode C4;
    public final mc5 D1;
    public final kl0 D2;
    public long D3;
    public float D4;
    public final od5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final bd5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final hc5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final cc5 H4;
    public final fc5 I1;
    public final Matrix I2;
    public int I3;
    public ig5 I4;
    public final tta J1;
    public final Paint J2;
    public float J3;
    public ae5 J4;
    public final ad5 K1;
    public float K2;
    public int K3;
    public te5 K4;
    public final tta L1;
    public float L2;
    public boolean L3;
    public yd5 L4;
    public final jd5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final zg4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public qe2 P2;
    public final ob5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final ub5 Q3;
    public wc5 Q4;
    public final ne5 R1;
    public final String R2;
    public final ic5 R3;
    public int R4;
    public final int S1;
    public final pd5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final fb5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final ib5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public is5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public ed5 X3;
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
    public final kb5 a4;
    public int a5;
    public vk5 b2;
    public final c8 b3;
    public final ce9 b4;
    public int b5;
    public vk5 c2;
    public final c8 c3;
    public final bg5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final zd5 d4;
    public int d5;
    public hd5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final jd6 f3;
    public final mf1 f4;
    public int f5;
    public tc5 g2;
    public final ld6 g3;
    public boolean g4;
    public int g5;
    public final qb5 h1;
    public boolean h2;
    public final id6 h3;
    public final ArrayList h4;
    public final xc5 h5;
    public final va5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final ga5 j4;
    public Integer j5;
    public final bb5 k1;
    public boolean k2;
    public final c8 k3;
    public final gb5 k4;
    public final in0 k5;
    public final juc l1;
    public final RectF l2;
    public final c8 l3;
    public final no3 l4;
    public final in0 l5;
    public final juc m1;
    public boolean m2;
    public final c8 m3;
    public final ga5 m4;
    public final xa4 m5;
    public final juc n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final in0 n5;
    public final juc o1;
    public float o2;
    public final c8 o3;
    public final sb5 o4;
    public final juc p1;
    public kc5 p2;
    public final c8 p3;
    public final pb5 p4;
    public final juc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final juc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final cb5 s1;
    public final Paint s2;
    public final ibd s3;
    public final d99 s4;
    public final Paint t1;
    public final ArrayList t2;
    public ga5 t3;
    public byte t4;
    public final bc5 u1;
    public final ArrayList u2;
    public bi5 u3;
    public boolean u4;
    public final ac5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final yb5 w1;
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
    public ib9 z1;
    public final d99 z2;
    public final sd5[] z3;
    public final lb5 z4;

    public td5(final LaunchActivity launchActivity, k5 k5Var, qe2 qe2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((nvb) null, (Context) launchActivity, true, true);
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
        this.s3 = new ibd(new ga5(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new sd5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new mf1();
        this.h4 = new ArrayList();
        this.j4 = new ga5(this, (byte) 0);
        this.k4 = new gb5(this);
        this.l4 = new no3((byte) 13);
        this.m4 = new ga5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new xc5(this);
        n63 n63Var = n63.f;
        this.k5 = new in0(2, this, n63Var, 350L);
        this.l5 = new in0(3, this, n63Var, 220L, true);
        this.m5 = new xa4(4, this, n63Var, 350L);
        final td5 td5Var = this;
        td5Var.n5 = new in0(5, this, n63Var, 350L);
        ul.T(td5Var.getWindow());
        td5Var.Q0 = true;
        td5Var.j1 = k5Var;
        td5Var.P2 = qe2Var;
        td5Var.N2 = inputPeer;
        td5Var.O2 = chat;
        td5Var.R2 = str;
        td5Var.a = k5Var.a;
        td5Var.Q2 = z;
        td5Var.H0 = new a83();
        td5Var.O0 = true;
        td5Var.P0 = true;
        td5Var.S1 = qh7.s1(td5Var.a).n4.F.f();
        td5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        td5Var.x0 = new rb5(td5Var);
        td5Var.r = true;
        td5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            td5Var.getWindow().setNavigationBarColor(-16777216);
        }
        td5Var.s = true;
        td5Var.E0 = -1;
        td5Var.H4 = new cc5(td5Var);
        td5Var.setOnDismissListener(new ma5(td5Var, (byte) 0));
        td5Var.o0 = (byte) 75;
        od5 od5Var = new od5(td5Var, launchActivity);
        td5Var.E1 = od5Var;
        bj2 bj2Var = new bj2(true);
        int i2 = svb.fh;
        bj2Var.b(svb.v0(i2));
        bj2Var.d();
        mc5 mc5Var = new mc5(td5Var, launchActivity, bj2Var);
        td5Var.D1 = mc5Var;
        mc5Var.setSubtitle("");
        mc5Var.getSubtitleTextView().setVisibility(0);
        mc5Var.v();
        mc5Var.getAdditionalSubtitleTextView().setPadding(ul.M(24.0f), 0, 0, 0);
        ul.S3(1.0f, mc5Var.getAdditionalSubtitleTextView(), td5Var.i4, false);
        mc5Var.getAdditionalSubtitleTextView().setTextColor(svb.v0(i2));
        int i3 = svb.ah;
        qwb.l(mc5Var, 6, i3, null);
        mc5Var.setBackButtonImage(2131231246);
        mc5Var.setOccupyStatusBar(false);
        mc5Var.setAllowOverlayTitle(false);
        int i4 = svb.Wg;
        qwb.l(mc5Var, 1, i4, null);
        qwb.l(mc5Var, 3, svb.z8, null);
        qwb.c(mc5Var, i4);
        qwb.l(mc5Var, 6, i3, null);
        mc5Var.setActionBarMenuOnItemClick(new uc5(td5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            td5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                td5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                td5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                td5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new ha5(td5Var, (byte) 2);
        k5Var.c().b(td5Var, yt7.x2);
        k5Var.c().b(td5Var, yt7.O0);
        k5Var.c().b(td5Var, yt7.V);
        k5Var.c().b(td5Var, yt7.w1);
        k5Var.c().b(td5Var, yt7.C2);
        k5Var.c().b(td5Var, yt7.G0);
        k5Var.c().b(td5Var, yt7.l0);
        k5Var.c().b(td5Var, 2);
        k5Var.c().b(td5Var, yt7.A2);
        k5Var.c().b(td5Var, yt7.z2);
        k5Var.c().b(td5Var, yt7.V3);
        yt7.e().b(td5Var, yt7.S4);
        yt7.e().b(td5Var, yt7.E2);
        td5Var.U1 = launchActivity.getResources().getDrawable(2131232752).mutate();
        d99 d99Var = new d99(2131624343, ul.M(46.0f), ul.M(46.0f), true, null);
        td5Var.z2 = d99Var;
        td5Var.A2 = new d99(2131624046, ul.M(46.0f), ul.M(46.0f), true, null);
        zc5 zc5Var = new zc5(td5Var, launchActivity);
        td5Var.A1 = zc5Var;
        td5Var.b = zc5Var;
        zc5Var.setClipToPadding(false);
        td5Var.b.setFocusable(true);
        td5Var.b.setFocusableInTouchMode(true);
        td5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = td5Var.b;
        int i5 = td5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        td5Var.b.setKeepScreenOn(true);
        td5Var.b.setClipChildren(false);
        td5Var.O1 = new ImageReceiver(td5Var.b);
        if (inputPeer != null) {
            tta ttaVar = new tta(launchActivity);
            td5Var.J1 = ttaVar;
            ttaVar.setGravity(17);
            ttaVar.setTextColor(-1);
            ttaVar.setTypeface(ul.o());
            ttaVar.setTextSize(18);
            ttaVar.k(fg6.L0(2131743029));
            td5Var.b.addView(ttaVar, n0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            ad5 ad5Var = new ad5(td5Var, launchActivity);
            td5Var.K1 = ad5Var;
            ad5Var.setGravity(17);
            ad5Var.setTextColor(-1);
            ad5Var.setTypeface(ul.o());
            ad5Var.setTextSize(60);
            td5Var.b.addView(ad5Var, n0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            tta ttaVar2 = new tta(launchActivity);
            td5Var.L1 = ttaVar2;
            ttaVar2.setGravity(17);
            ttaVar2.setTextColor(-1);
            ttaVar2.setTypeface(ul.o());
            ttaVar2.setTextSize(18);
            td5Var.b.addView(ttaVar2, n0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        bd5 bd5Var = new bd5(td5Var, launchActivity);
        td5Var.F1 = bd5Var;
        bd5Var.setClipToPadding(false);
        bd5Var.setClipChildren(false);
        jd5 jd5Var = new jd5(td5Var);
        td5Var.M1 = jd5Var;
        jd5Var.o = n63Var;
        jd5Var.d = (short) 350;
        jd5Var.c = (short) 350;
        jd5Var.e = (short) 350;
        jd5Var.C = false;
        bd5Var.setItemAnimator(jd5Var);
        bd5Var.setOnScrollListener(new cd5(td5Var));
        bd5Var.setVerticalScrollBarEnabled(false);
        td5Var.getContext();
        zg4 zg4Var = new zg4(q5 ? 6 : 2, bd5Var);
        td5Var.N1 = zg4Var;
        bd5Var.setLayoutManager(zg4Var);
        va5 va5Var = new va5(td5Var);
        td5Var.i1 = va5Var;
        zg4Var.O = va5Var;
        bd5Var.i(new wa5(td5Var));
        zg4Var.W = false;
        td5Var.b.addView(bd5Var, n0f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        bd5Var.setAdapter(od5Var);
        bd5Var.setTopBottomSelectorRadius(13);
        qwb.I(svb.Tg, bd5Var);
        bd5Var.setOnItemClickListener(new gw2(td5Var, launchActivity, qe2Var, (byte) 13));
        bd5Var.setOnItemLongClickListener(new ha5(td5Var, (byte) 3));
        ce9 ce9Var = new ce9(launchActivity);
        td5Var.b4 = ce9Var;
        td5Var.b.addView(ce9Var, n0f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        bg5 bg5Var = new bg5(qe2Var, td5Var.a, td5Var);
        td5Var.c4 = bg5Var;
        ce9Var.setAdapter(bg5Var);
        ba5 ba5Var = new ba5(6, false);
        ce9Var.setLayoutManager(ba5Var);
        ba5Var.O = new ya5(td5Var);
        ce9Var.setOnItemClickListener(new qd9(td5Var) {
            public final td5 b;

            {
                this.b = td5Var;
            }

            @Override
            public final void d(int i6, View view) {
                byte b = r2;
                td5 td5Var2 = this.b;
                switch (b) {
                    case 0:
                        yd5 yd5Var = (yd5) view;
                        if (yd5Var.getVideoParticipant() == null) {
                            td5Var2.Q0(new re2(yd5Var.getParticipant(), false));
                            return;
                        } else {
                            td5Var2.Q0(yd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ae5 ae5Var = (ae5) view;
                        if (ae5Var.getParticipant() != null) {
                            td5Var2.Q0(ae5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        ee3 ee3Var = new ee3();
        ee3Var.C = false;
        ee3Var.o = n63Var;
        ee3Var.d = (short) 350;
        ee3Var.c = (short) 350;
        ee3Var.e = (short) 350;
        ce9Var.setItemAnimator(new za5(td5Var));
        ce9Var.setOnScrollListener(new ab5(td5Var));
        bg5Var.H(ce9Var, false, false);
        ce9Var.setVisibility(8);
        bb5 bb5Var = new bb5(td5Var, launchActivity);
        td5Var.k1 = bb5Var;
        int v0 = svb.v0(svb.yh);
        int red = Color.red(v0);
        int green = Color.green(v0);
        int blue = Color.blue(v0);
        td5Var.I2 = new Matrix();
        td5Var.H2 = new RadialGradient(0.0f, 0.0f, ul.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        td5Var.J2 = paint;
        paint.setShader(td5Var.H2);
        kl0 kl0Var = new kl0(9);
        td5Var.C2 = kl0Var;
        kl0 kl0Var2 = new kl0(12);
        td5Var.D2 = kl0Var2;
        kl0Var.a = ul.M(62.0f) * 0.45454547f;
        kl0Var.b = ul.M(72.0f) * 0.45454547f;
        kl0Var.b();
        kl0Var2.a = ul.M(65.0f) * 0.45454547f;
        kl0Var2.b = ul.M(75.0f) * 0.45454547f;
        kl0Var2.b();
        int i6 = svb.xh;
        kl0Var.d.setColor(qo2.o(svb.v0(i6), 38));
        kl0Var2.d.setColor(qo2.o(svb.v0(i6), 76));
        juc jucVar = new juc(launchActivity, 50.0f);
        td5Var.o1 = jucVar;
        jucVar.setCheckable(true);
        jucVar.setTextSize(12);
        bb5Var.a(jucVar);
        jucVar.setOnClickListener(new ea5(td5Var, (byte) 6));
        juc jucVar2 = new juc(launchActivity, 50.0f);
        td5Var.n1 = jucVar2;
        jucVar2.setCheckable(true);
        jucVar2.setTextSize(12);
        jucVar2.d(false, false);
        jucVar2.setCrossOffset(-ul.O(3.5f));
        jucVar2.c(2131230929, -1, 0, 1.0f, true, fg6.L0(2131743083), false, false);
        juc jucVar3 = new juc(launchActivity, 50.0f);
        td5Var.l1 = jucVar3;
        jucVar3.setCheckable(true);
        jucVar3.setTextSize(12);
        jucVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        jucVar3.addView((View) imageView, n0f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        d99 d99Var2 = new d99(2131623962, ul.M(24.0f), ul.M(24.0f), true, null);
        td5Var.s4 = d99Var2;
        imageView.setAnimation(d99Var2);
        jucVar3.setOnClickListener(new ea5(td5Var, (byte) 9));
        bb5Var.a(jucVar3);
        juc jucVar4 = new juc(launchActivity, 50.0f);
        td5Var.m1 = jucVar4;
        jucVar4.setCheckable(true);
        jucVar4.setTextSize(12);
        jucVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        td5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        td5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        jucVar4.addView(imageView2, n0f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        jucVar4.setOnClickListener(new ea5(td5Var, (byte) 10));
        bb5Var.a(jucVar4);
        bb5Var.a(jucVar2);
        juc jucVar5 = new juc(launchActivity, 50.0f);
        td5Var.p1 = jucVar5;
        jucVar5.setTextSize(12);
        jucVar5.c(2131230921, -1, svb.v0(svb.sh), 0.3f, false, fg6.L0(2131742958), false, false);
        jucVar5.setOnClickListener(new View.OnClickListener(td5Var) {
            public final td5 b;

            {
                this.b = td5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                td5 td5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = td5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            td5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                td5Var2.Y1[0].d(1, false);
                                if (td5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    kc5 kc5Var = new kc5(td5Var2, launchActivity3, z2);
                                    td5Var2.p2 = kc5Var;
                                    kc5Var.setBottomPadding(td5Var2.b.getPaddingBottom());
                                    td5Var2.c.addView(td5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            td5Var2.G1(true, false);
                            td5Var2.F1(false);
                            td5Var2.P2.B();
                            td5Var2.y0(true);
                            td5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ob5 ob5Var = td5Var2.P3;
                        lw3 lw3Var = ob5Var.i0;
                        if (ob5Var.h0) {
                            ul.r(lw3Var);
                        }
                        ul.f3(lw3Var, 3000L);
                        ob5Var.h0 = true;
                        qe2 qe2Var2 = td5Var2.P2;
                        if (qe2Var2 != null && !qe2Var2.k()) {
                            td5Var2.z1();
                            td5.g1(launchActivity3, new ga5(td5Var2, (byte) 5), false, false);
                            return;
                        }
                        td5Var2.dismiss();
                        return;
                }
            }
        });
        juc jucVar6 = new juc(launchActivity, 50.0f);
        td5Var.q1 = jucVar6;
        jucVar6.setCheckable(true);
        jucVar6.b(true, false);
        jucVar6.setTextSize(12);
        jucVar6.c(2131231191, -1, 0, 1.0f, true, fg6.L0(2131742888), false, false);
        cb5 cb5Var = new cb5(td5Var, launchActivity);
        td5Var.s1 = cb5Var;
        cb5Var.setAnimation(d99Var);
        cb5Var.setScaleType(ImageView.ScaleType.CENTER);
        juc jucVar7 = new juc(launchActivity, 50.0f);
        td5Var.r1 = jucVar7;
        jucVar7.setDrawBackground(false);
        jucVar7.setTextSize(12);
        jucVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        jucVar7.addView(cb5Var, n0f.e(50, 50, 49));
        bb5Var.a(jucVar7);
        jucVar7.setOnClickListener(new eb5(td5Var));
        bb5Var.a(jucVar6);
        bb5Var.a(jucVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        td5Var.T1 = radialProgressView;
        radialProgressView.setSize(ul.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(svb.v0(svb.Dh));
        mc5Var.setAlpha(0.0f);
        mc5Var.getBackButton().setScaleX(0.9f);
        mc5Var.getBackButton().setScaleY(0.9f);
        mc5Var.getBackButton().setTranslationX(-ul.M(14.0f));
        mc5Var.getTitleTextView().setTranslationY(ul.M(23.0f));
        mc5Var.getSubtitleTextView().setTranslationY(ul.M(20.0f));
        mc5Var.getAdditionalSubtitleTextView().setTranslationY(ul.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, svb.v0(i));
        td5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(fg6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new ha5(td5Var, (byte) 5));
        int i7 = svb.Xg;
        qwb.Q(t7Var, svb.e0(svb.v0(i7), 6), null, qwb.M(i7));
        t7Var.setOnClickListener(new ea5(td5Var, (byte) 11));
        t7Var.O(svb.v0(i), false);
        t7Var.O(svb.v0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, svb.v0(i));
        td5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232437);
        t7Var2.setContentDescription(fg6.L0(2131754803));
        qwb.Q(t7Var2, svb.e0(svb.v0(i7), 6), null, qwb.M(i7));
        t7Var2.setOnClickListener(new ea5(td5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, svb.v0(i));
        td5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232360);
        t7Var3.setContentDescription(fg6.L0(2131754803));
        qwb.Q(t7Var3, svb.e0(svb.v0(i7), 6), null, qwb.M(i7));
        t7Var3.setOnClickListener(new ea5(td5Var, (byte) 0));
        fb5 fb5Var = new fb5(td5Var, launchActivity, launchActivity);
        td5Var.T2 = fb5Var;
        ?? view = new View(launchActivity);
        td5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        td5Var.V2 = paint2;
        paint2.setColor(-12761513);
        ib5 ib5Var = new ib5(td5Var, td5Var.getContext());
        td5Var.U2 = ib5Var;
        qwb.X(ib5Var, i, td5Var.H0);
        ib5Var.setTextSize(1, 11.0f);
        ib5Var.setText(fg6.L0(2131743068));
        ib5Var.setMaxLines(1);
        ib5Var.setGravity(17);
        ib5Var.setTypeface(ul.o());
        ib5Var.setPadding(ul.M(8.0f), ul.M(0.0f), ul.M(8.0f), ul.M(0.0f));
        if (!td5Var.d1()) {
            ib5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(td5Var.getContext());
        td5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(fb5Var, n0f.l(1.0f, 0, -2));
        linearLayout.addView(ib5Var, n0f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        td5Var.b.addView((View) view, n0f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        td5Var.b.addView(linearLayout, n0f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        td5Var.b.addView(mc5Var, n0f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        td5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, n0f.o(48, 48));
        linearLayout2.addView(t7Var2, n0f.o(48, 48));
        linearLayout2.addView(t7Var, n0f.o(48, 48));
        td5Var.b.addView(linearLayout2, n0f.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        td5Var.V1 = view2;
        view2.setAlpha(0.0f);
        qwb.h(svb.V5, null, view2);
        td5Var.b.addView(view2, n0f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            td5Var.Y1[i8] = new jb5(td5Var, launchActivity);
            td5Var.Y1[i8].setAdditionalTranslationY(ul.M(10.0f));
            td5Var.Y1[i8].setTranslationZ(ul.M(5.0f));
            td5Var.b.addView(td5Var.Y1[i8], n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        td5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        td5Var.X2.h(l5Var, ul.M(48.0f));
        td5Var.X2.setShowSubmenuByMove(false);
        int i9 = svb.Tg;
        qwb.Q(l5Var, svb.Y(svb.v0(i9), 6, 6), null, qwb.M(i9));
        t7 t7Var4 = td5Var.X2;
        c8 d = t7Var4.d(1, 0, null, fg6.L0(2131742995), true, true, t7Var4.n0);
        td5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = td5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, fg6.L0(2131742948), true, true, t7Var5.n0);
        td5Var.m3 = d2;
        d2.o(false, true);
        int i10 = svb.lh;
        d.setCheckColor(i10);
        d.d(svb.v0(i10), svb.v0(i10));
        d2.setCheckColor(i10);
        d2.d(svb.v0(i10), svb.v0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(svb.v0(svb.Wg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(ul.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = td5Var.X2.f(null, fg6.L0(2131742993), 10, true, 2131232438);
        td5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = td5Var.X2.f(null, fg6.L0(2131742876), 11, true, 2131232269);
        td5Var.d3 = f2;
        f2.setItemHeight(56);
        jd6 jd6Var = new jd6(id6.a());
        td5Var.f3 = jd6Var;
        c8 f3 = td5Var.X2.f(jd6Var, fg6.L0(2131744911), 14, false, 0);
        td5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232368);
        f3.setSubtext(fg6.L0(id6.a() ? 2131744909 : 2131744910));
        f3.getRightIcon().setBackground(svb.e0(svb.v0(i9), 1));
        int i11 = (fg6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = fg6.a0;
        rightIcon.setLayoutParams(n0f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(qo2.f(0.3f, svb.v0(svb.Vg), -16777216));
        boolean z3 = fg6.a0;
        FrameLayout.LayoutParams d3 = n0f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = fg6.a0 ? ul.M(60.0f) : 0;
                layoutParams.rightMargin = fg6.a0 ? 0 : ul.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        td5Var.e3.getRightIcon().setContentDescription(fg6.L0(2131744882));
        td5Var.e3.getRightIcon().setOnClickListener(new ea5(td5Var, (byte) 1));
        TextView b = td5Var.X2.b(qo2.f(0.3f, svb.v0(svb.Vg), -16777216));
        td5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = td5Var.X2.f(td5Var.S2, fg6.L0(se2.W(td5Var.O2) ? 2131743079 : 2131742978), 6, true, 2131232124);
        td5Var.b3 = f4;
        c8 f5 = td5Var.X2.f(td5Var.S2, fg6.L0(2131742979), 7, false, 2131232284);
        td5Var.i3 = f5;
        c8 e = td5Var.X2.e(3, 2131232211, fg6.L0(2131742931));
        td5Var.a3 = e;
        pd5 pd5Var = new pd5();
        td5Var.S2 = pd5Var;
        c8 e2 = td5Var.X2.e(9, 2131232360, fg6.L0(2131743030));
        td5Var.k3 = e2;
        c8 f6 = td5Var.X2.f(pd5Var, fg6.L0(2131742942), 5, true, 0);
        td5Var.j3 = f6;
        pd5Var.g = f6.getImageView();
        c8 e3 = td5Var.X2.e(12, 2131231902, fg6.L0(2131743078));
        td5Var.o3 = e3;
        c8 e4 = td5Var.X2.e(13, 2131230781, fg6.L0(2131743080));
        td5Var.p3 = e4;
        c8 e5 = td5Var.X2.e(4, 2131232095, fg6.L0(td5Var.b1() ? 2131742973 : se2.W(td5Var.O2) ? 2131743075 : 2131742974));
        td5Var.n3 = e5;
        td5Var.X2.setPopupItemsSelectorColor(svb.v0(svb.Tg));
        td5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = svb.Wg;
        e3.d(svb.v0(i13), svb.v0(i13));
        e4.d(svb.v0(i13), svb.v0(i13));
        td5Var.c3.d(svb.v0(i13), svb.v0(i13));
        td5Var.d3.d(svb.v0(i13), svb.v0(i13));
        u1(td5Var.e3, svb.v0(i13));
        int i14 = svb.kh;
        e5.d(svb.v0(i14), svb.v0(i14));
        e.d(svb.v0(i13), svb.v0(i13));
        f4.d(svb.v0(i13), svb.v0(i13));
        f5.d(svb.v0(i13), svb.v0(i13));
        f6.d(svb.v0(i13), svb.v0(i13));
        e2.d(svb.v0(i13), svb.v0(i13));
        if (td5Var.P2 != null) {
            td5Var.Y0();
        }
        if (td5Var.b1()) {
            td5Var.e2 = new hd5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            td5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        td5Var.I1(false);
        td5Var.D1.getTitleTextView().setOnClickListener(new ea5(td5Var, (byte) 2));
        kb5 kb5Var = new kb5(td5Var, launchActivity);
        td5Var.a4 = kb5Var;
        lb5 lb5Var = new lb5(td5Var);
        td5Var.z4 = lb5Var;
        kb5Var.setClipToPadding(false);
        lb5Var.C = false;
        lb5Var.o = n63.f;
        lb5Var.d = (short) 350;
        lb5Var.c = (short) 350;
        lb5Var.e = (short) 350;
        kb5Var.setItemAnimator(lb5Var);
        kb5Var.setOnScrollListener(new mb5(td5Var));
        kb5Var.setClipChildren(false);
        l96 l96Var = new l96();
        l96Var.i1(0);
        kb5Var.setLayoutManager(l96Var);
        zd5 zd5Var = new zd5(qe2Var, td5Var.a, td5Var);
        td5Var.d4 = zd5Var;
        kb5Var.setAdapter(zd5Var);
        zd5Var.F(kb5Var, false);
        kb5Var.setOnItemClickListener(new qd9(td5Var) {
            public final td5 b;

            {
                this.b = td5Var;
            }

            @Override
            public final void d(int i62, View view5) {
                byte b2 = r2;
                td5 td5Var2 = this.b;
                switch (b2) {
                    case 0:
                        yd5 yd5Var = (yd5) view5;
                        if (yd5Var.getVideoParticipant() == null) {
                            td5Var2.Q0(new re2(yd5Var.getParticipant(), false));
                            return;
                        } else {
                            td5Var2.Q0(yd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ae5 ae5Var = (ae5) view5;
                        if (ae5Var.getParticipant() != null) {
                            td5Var2.Q0(ae5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        kb5Var.setOnItemLongClickListener(new ha5(td5Var, (byte) 0));
        kb5Var.setVisibility(8);
        kb5Var.i(new Object());
        ob5 ob5Var = new ob5(td5Var, launchActivity, td5Var.F1, kb5Var, td5Var.N3, td5Var.P2, this);
        td5Var.P3 = ob5Var;
        ob5Var.setClipChildren(false);
        zd5Var.E(td5Var.N3, ob5Var);
        if (td5Var.b4 != null) {
            td5Var.c4.G(td5Var.N3, ob5Var);
        }
        pb5 pb5Var = new pb5(td5Var, launchActivity);
        td5Var.p4 = pb5Var;
        qb5 qb5Var = new qb5(td5Var, launchActivity, td5Var.D1, td5Var.F1, pb5Var);
        td5Var.h1 = qb5Var;
        qb5Var.setImagesLayerNum(Integer.MAX_VALUE);
        qb5Var.setInvalidateWithParent(true);
        pb5Var.setProfileGalleryView(qb5Var);
        sb5 sb5Var = new sb5(td5Var, launchActivity);
        td5Var.o4 = sb5Var;
        sb5Var.setVisibility(8);
        qb5Var.setVisibility(0);
        qb5Var.b(new tb5(td5Var));
        ub5 ub5Var = new ub5(td5Var, launchActivity);
        td5Var.Q3 = ub5Var;
        td5Var.b.addView(ob5Var);
        ob5Var.addView(kb5Var, n0f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        td5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        td5Var.v4 = view5;
        int[] iArr = td5Var.y4;
        iArr[0] = td5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, td5Var.y4);
        td5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        td5Var.b.addView(view5, n0f.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        td5Var.w4 = view6;
        view6.setBackgroundColor(td5Var.y4[0]);
        td5Var.b.addView(view6, n0f.e(-1, 0, 83));
        ne5 ne5Var = new ne5(launchActivity);
        td5Var.R1 = ne5Var;
        ne5Var.setDelegate(new vb5(td5Var));
        ne5Var.setClickCellDelegate(new wb5(td5Var));
        qe2 qe2Var2 = td5Var.P2;
        if (qe2Var2 != null) {
            ne5Var.H0(td5Var.j1.a, qe2Var2.h(false));
        }
        td5Var.b.addView(ne5Var, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ld6 ld6Var = new ld6(launchActivity);
        td5Var.g3 = ld6Var;
        ld6Var.setOnContentHeightChanged(new ga5(td5Var, (byte) 1));
        td5Var.b.addView(ld6Var, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        td5Var.h3 = new id6(new xb5(td5Var));
        ao aoVar = new ao(launchActivity, false, true, true);
        td5Var.B1 = aoVar;
        aoVar.setGravity(17);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTextColor(-1);
        aoVar.b(0.4f, 320L, n63.h);
        aoVar.setTypeface(ul.o());
        td5Var.b.addView(td5Var.k1);
        yb5 yb5Var = new yb5(td5Var, launchActivity, td5Var.A1, LaunchActivity.Q(), td5Var.H0);
        td5Var.w1 = yb5Var;
        yb5Var.K = true;
        yb5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(td5Var.S1)});
        yb5Var.getEditText().setLinkTextColor(-11683585);
        yb5Var.setHint(fg6.L0(2131743525));
        yb5Var.getEditText().addTextChangedListener(new zb5(td5Var));
        yb5Var.v();
        ac5 ac5Var = new ac5(td5Var, launchActivity);
        td5Var.v1 = ac5Var;
        td5Var.b.addView(ac5Var, n0f.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        td5Var.u1 = frameLayout;
        frameLayout.addView(yb5Var, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(aoVar, n0f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        aoVar.setTranslationY(-ul.M(20.0f));
        td5Var.b.addView((View) frameLayout, n0f.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        td5Var.y1 = imageView3;
        int i15 = svb.i6;
        qwb.R(imageView3, svb.f0(td5Var.Q(i15), 1, -1), null, qwb.M(i15), td5Var.H0);
        int i16 = svb.f7;
        nvb nvbVar = td5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView3, i16, nvbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new ea5(td5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        td5Var.x1 = imageView4;
        qwb.R(imageView4, svb.f0(td5Var.Q(i15), 1, -1), null, qwb.M(i15), td5Var.H0);
        qwb.s(imageView4, svb.v6, td5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new ea5(td5Var, (byte) 4));
        frameLayout.addView(imageView3, n0f.e(48, 48, 85));
        frameLayout.addView(imageView4, n0f.e(48, 48, 85));
        td5Var.b.addView(ub5Var);
        sb5Var.addView(qb5Var, n0f.c(-1.0f, -1));
        sb5Var.addView(pb5Var, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        td5Var.b.addView(sb5Var, n0f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        td5Var.y0(false);
        td5Var.E1.f();
        if (r5) {
            td5Var.c4.I(td5Var.b4, false);
        }
        td5Var.y2 = td5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            td5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (se2.T(td5Var.O2) && (chat2 = td5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            td5Var.b.addView(textView, n0f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            ww7 ww7Var = new ww7(launchActivity);
            ww7Var.setTextColor(-1);
            ww7Var.setSelectorColor(-9598483);
            ww7Var.setTextOffset(ul.M(10.0f));
            ww7Var.setItemCount(5);
            ?? ww7Var2 = new ww7(launchActivity);
            ww7Var2.setItemCount(5);
            ww7Var2.setTextColor(-1);
            ww7Var2.setSelectorColor(-9598483);
            ww7Var2.setTextOffset(-ul.M(10.0f));
            ?? ww7Var3 = new ww7(launchActivity);
            ww7Var3.setItemCount(5);
            ww7Var3.setTextColor(-1);
            ww7Var3.setSelectorColor(-9598483);
            ww7Var3.setTextOffset(-ul.M(34.0f));
            fc5 fc5Var = new fc5(launchActivity);
            td5Var.I1 = fc5Var;
            fc5Var.setLines(1);
            fc5Var.setSingleLine(true);
            fc5Var.setEllipsize(TextUtils.TruncateAt.END);
            fc5Var.setGravity(17);
            fc5Var.setTextColor(-1);
            fc5Var.setTypeface(ul.o());
            fc5Var.setTextSize(1, 14.0f);
            td5Var.b.addView(fc5Var, n0f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            fc5Var.setOnClickListener(new ia5(td5Var, ww7Var, ww7Var2, ww7Var3, chat, k5Var, inputPeer2, (byte) 0));
            hc5 hc5Var = new hc5(launchActivity2, ww7Var, ww7Var2, ww7Var3);
            td5Var.G1 = hc5Var;
            hc5Var.setWeightSum(1.0f);
            hc5Var.setOrientation(0);
            td5Var.b.addView(hc5Var, n0f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            hc5Var.addView(ww7Var, n0f.l(0.5f, 0, 270));
            ww7Var.setMinValue(0);
            ww7Var.setMaxValue(365);
            ww7Var.setWrapSelectorWheel(false);
            ww7Var.setFormatter(new sn0(currentTimeMillis, calendar, i17, (byte) 1));
            gu guVar = new gu(this, ww7Var, (Object) ww7Var2, (Object) ww7Var3, (byte) 12);
            ww7Var.setOnValueChangedListener(guVar);
            ww7Var2.setMinValue(0);
            ww7Var2.setMaxValue(23);
            hc5Var.addView((View) ww7Var2, n0f.l(0.2f, 0, 270));
            ww7Var2.setFormatter(new ka5((byte) 0));
            ww7Var2.setOnValueChangedListener(guVar);
            ww7Var3.setMinValue(0);
            ww7Var3.setMaxValue(59);
            ww7Var3.setValue(0);
            ww7Var3.setFormatter(new ka5((byte) 1));
            hc5Var.addView((View) ww7Var3, n0f.l(0.3f, 0, 270));
            ww7Var3.setOnValueChangedListener(guVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            ww7Var.setValue(i18 != i19 ? 1 : 0);
            ww7Var3.setValue(i20);
            ww7Var2.setValue(i21);
            td5Var = this;
            xj.g(fc5Var, textView, 0L, 604800L, 2, ww7Var, ww7Var2, ww7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        ic5 ic5Var = new ic5(td5Var, (ViewGroup) td5Var.getWindow().getDecorView(), td5Var.b);
        td5Var.R3 = ic5Var;
        ic5Var.E = new jc5(td5Var);
        qb5Var.setPinchToZoomHelper(ic5Var);
        td5Var.n1.setOnClickListener(new View.OnClickListener(td5Var) {
            public final td5 b;

            {
                this.b = td5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                td5 td5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = td5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            td5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                td5Var2.Y1[0].d(1, false);
                                if (td5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    kc5 kc5Var = new kc5(td5Var2, launchActivity3, z22);
                                    td5Var2.p2 = kc5Var;
                                    kc5Var.setBottomPadding(td5Var2.b.getPaddingBottom());
                                    td5Var2.c.addView(td5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            td5Var2.G1(true, false);
                            td5Var2.F1(false);
                            td5Var2.P2.B();
                            td5Var2.y0(true);
                            td5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ob5 ob5Var2 = td5Var2.P3;
                        lw3 lw3Var = ob5Var2.i0;
                        if (ob5Var2.h0) {
                            ul.r(lw3Var);
                        }
                        ul.f3(lw3Var, 3000L);
                        ob5Var2.h0 = true;
                        qe2 qe2Var22 = td5Var2.P2;
                        if (qe2Var22 != null && !qe2Var22.k()) {
                            td5Var2.z1();
                            td5.g1(launchActivity3, new ga5(td5Var2, (byte) 5), false, false);
                            return;
                        }
                        td5Var2.dismiss();
                        return;
                }
            }
        });
        td5Var.E1(false);
        td5Var.z1();
        td5Var.F1(false);
        td5Var.G1(false, false);
        td5Var.p1(0.0f);
        td5Var.H1();
        td5Var.b.addView(new FrameLayout(launchActivity2), n0f.e(-1, 200, 87));
        td5Var.q1.setOnClickListener(new ea5(td5Var, (byte) 5));
        td5Var.E0();
        b7f.a(td5Var.n1);
        b7f.a(td5Var.o1);
        b7f.a(td5Var.l1);
        b7f.a(td5Var.m1);
        b7f.a(td5Var.r1);
        b7f.a(td5Var.p1);
        b7f.a(td5Var.q1);
        ViewGroup viewGroup2 = td5Var.b;
        ha5 ha5Var = new ha5(td5Var, (byte) 1);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(viewGroup2, ha5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        td5 td5Var;
        TLRPC.GroupCall groupCall;
        qe2 qe2Var;
        if (o5 == null && hy9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (qe2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = qe2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !qe2Var.k()) {
                        if (hy9.Q0 == null && launchActivity != null) {
                            hy9 hy9Var = new hy9(launchActivity, k5Var, qe2Var, qh7.s1(k5Var.a).M0(Long.valueOf(qe2Var.c)));
                            hy9.Q0 = hy9Var;
                            hy9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = qh7.s1(k5Var.a).M0(Long.valueOf(qe2Var.c));
                    qe2Var.b(true);
                    td5Var = new td5(launchActivity, k5Var, qe2Var, M0, null, z, str);
                    o5 = td5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                qe2 g1 = qh7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    td5 td5Var2 = new td5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = td5Var2;
                    td5Var = td5Var2;
                } else {
                    return;
                }
            }
            td5Var.X1 = launchActivity2;
            ul.e3(new no3((byte) 12));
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
                return fg6.M0(2131743097, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return fg6.M0(2131743095, null);
            } else {
                return fg6.M0(2131743094, null);
            }
        }
        return fg6.M0(2131743093, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return fg6.a0(null, null, 2131743091, str);
            }
            return fg6.M0(2131743092, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return fg6.M0(2131743090, null);
            }
            return fg6.M0(2131743089, null);
        } else {
            return fg6.M0(2131743088, null);
        }
    }

    public static String W0() {
        String[] strArr = sz3.i[(int) Math.floor(Math.random() * 8.0d)];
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
            qe2 qe2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && se2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                wd wdVar = alertDialog$Builder.a;
                if (isConference) {
                    wdVar.S = fg6.M0(2131743062, null);
                    wdVar.U = fg6.M0(2131743063, null);
                } else if (se2.W(chat)) {
                    wdVar.S = fg6.M0(2131743065, null);
                    wdVar.U = fg6.M0(2131743066, null);
                } else {
                    wdVar.S = fg6.M0(2131742955, null);
                    wdVar.U = fg6.M0(2131742956, null);
                }
                sharedInstance.getAccount();
                ni2[] ni2VarArr = new ni2[1];
                LinearLayout j = to9.j(context, 1);
                if (!sharedInstance.isConference() || (qe2Var != null && (groupCall = qe2Var.b) != null && groupCall.creator)) {
                    ni2 ni2Var = new ni2(context, 1);
                    ni2VarArr[0] = ni2Var;
                    ni2Var.setBackground(svb.M0(false));
                    if (z) {
                        ni2VarArr[0].setTextColor(svb.x0(null, svb.j5, false));
                    } else {
                        ni2VarArr[0].setTextColor(svb.x0(null, svb.Wg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ni2VarArr[0].getCheckBoxView();
                        int i = svb.gh;
                        int i2 = svb.eh;
                        int i3 = svb.ch;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    ni2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ni2VarArr[0].e(fg6.M0(2131743064, null), "", false, false, false);
                    } else if (se2.W(chat)) {
                        ni2VarArr[0].e(fg6.M0(2131743067, null), "", false, false, false);
                    } else {
                        ni2VarArr[0].e(fg6.M0(2131742957, null), "", false, false, false);
                    }
                    ni2 ni2Var2 = ni2VarArr[0];
                    if (fg6.a0) {
                        M = ul.M(16.0f);
                    } else {
                        M = ul.M(8.0f);
                    }
                    if (fg6.a0) {
                        M2 = ul.M(8.0f);
                    } else {
                        M2 = ul.M(16.0f);
                    }
                    ni2Var2.setPadding(M, 0, M2, 0);
                    j.addView(ni2VarArr[0], n0f.o(-1, -2));
                    ni2VarArr[0].setOnClickListener(new xe(ni2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                wdVar.J = svb.eh;
                alertDialog$Builder.j(fg6.M0(2131742958, null), new fp1(qe2Var, ni2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                if (z) {
                    wdVar.N0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        wdVar.getWindow().setType(2038);
                    } else {
                        wdVar.getWindow().setType(2003);
                    }
                    wdVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    wdVar.m(svb.x0(null, svb.jh, false));
                }
                wdVar.show();
                if (!z) {
                    TextView textView = (TextView) wdVar.f(-1);
                    if (textView != null) {
                        qwb.X(textView, svb.kh, null);
                    }
                    wdVar.r(svb.x0(null, svb.Wg, false));
                    return;
                }
                return;
            }
            l1(qe2Var, false, selfId, runnable);
        }
    }

    public static void l1(qe2 qe2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (qe2Var != null) {
            ArrayList arrayList = qe2Var.f;
            ArrayList arrayList2 = qe2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(j);
            if (groupCallParticipant != null) {
                qe2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                qe2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (k97.C1(((re2) arrayList.get(i)).a.peer) == k97.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = qe2Var.b;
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
        yt7.e().k(yt7.w2, new Object[0]);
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
        return false;
    }

    public final int A0() {
        bd5 bd5Var = this.F1;
        int childCount = bd5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bd5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.A1():void");
    }

    @Override
    public final boolean B() {
        return !this.P3.b;
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            qe2 qe2Var = this.P2;
            if (qe2Var != null && (groupCall = qe2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return se2.w(14, this.O2);
    }

    public final void B1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        qe2 qe2Var;
        if (this.h3 != null) {
            int i = 0;
            if (id6.a() && (qe2Var = this.P2) != null && !qe2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            id6 id6Var = this.h3;
            if (z) {
                if (!id6Var.d) {
                    final id6 id6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!id6Var2.d) {
                        id6Var2.d = true;
                        final uo3 h0 = DictationAsr.h0(op3.d(context, i2, j));
                        boolean A = DictationAsr.A();
                        id6Var2.c = A;
                        if (A) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.A()) {
                                so3[] W = DictationAsr.W();
                                int length = W.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        so3 so3Var = W[i3];
                                        if (DictationAsr.B(so3Var) && DictationAsr.I(so3Var)) {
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
                        sb.append(h0);
                        if (id6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        to9.s(str, sb);
                        DictationAsr.x0((so3) h0.b, false, new to3() {
                            @Override
                            public final void a(boolean z3) {
                                id6 id6Var3 = id6.this;
                                uo3 uo3Var = h0;
                                if (!id6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    id6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new j86(id6Var3, uo3Var, (byte) 6), "LiveCaptions");
                                id6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (id6Var.d) {
                id6 id6Var3 = this.h3;
                if (id6Var3.d) {
                    id6Var3.d = false;
                    Thread thread = id6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        id6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                ld6 ld6Var = this.g3;
                ld6Var.getClass();
                ArrayList arrayList = new ArrayList(ld6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kd6 kd6Var = (kd6) obj;
                    ld6Var.a.remove(kd6Var);
                    ld6Var.removeView(kd6Var);
                }
            }
        }
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            ul.r(this.m4);
        }
        if (this.H3) {
            this.H3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.r1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void C1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.C1(int, boolean):void");
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.D0():void");
    }

    public final void D1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        qe2 qe2Var = this.P2;
        int i = currentTime - qe2Var.b.record_start_date;
        boolean z = qe2Var.w;
        c8 c8Var = this.j3;
        if (z) {
            c8Var.setSubtext(ul.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    @Override
    public final void E() {
        LaunchActivity launchActivity;
        qe2 qe2Var;
        qe2 qe2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        ob5 ob5Var = this.P3;
        if (ob5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((te5) arrayList2.get(i)).f();
                ob5Var.removeView((View) arrayList2.get(i));
                ((te5) arrayList2.get(i)).e();
                ((te5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ob5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ob5Var);
            }
        }
        id6 id6Var = this.h3;
        if (id6Var.d) {
            id6Var.d = false;
            Thread thread = id6Var.e;
            if (thread != null) {
                thread.interrupt();
                id6Var.e = null;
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
        af5.k(getContext());
        qe2 qe2Var3 = this.P2;
        if (qe2Var3 != null) {
            ArrayList arrayList3 = qe2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            qe2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.k2 && (launchActivity = this.X1) != null && !launchActivity.isFinishing() && (qe2Var = this.P2) != null) {
            LaunchActivity launchActivity2 = this.X1;
            k5 k5Var = this.j1;
            long j = qe2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (qe2Var2 = sharedInstance.groupCall) != null && (groupCall = qe2Var2.b) != null && groupCall.id == j) {
                N0(launchActivity2, k5Var, null, null, false, null);
            } else {
                yt7.e().a(new sc5(j, launchActivity2, k5Var), yt7.w2);
            }
        }
    }

    public final void E0() {
        this.u1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom());
        this.v1.invalidate();
        K0();
        J0();
        H0();
        I0();
        L0();
        this.k1.setAlpha(1.0f - this.k5.e);
        F0();
        G0();
    }

    public final void E1(boolean z) {
        float interpolation;
        float f;
        hc5 hc5Var = this.G1;
        if ((hc5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (hc5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            gb5 gb5Var = this.k4;
            ul.r(gb5Var);
            gb5Var.run();
            qe2 qe2Var = this.P2;
            bd5 bd5Var = this.F1;
            if (qe2Var != null && !qe2Var.k()) {
                bd5Var.setVisibility(0);
            } else {
                bd5Var.setVisibility(4);
            }
            boolean W = se2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(fg6.M0(2131743082, null));
            } else {
                c8Var.setText(fg6.M0(2131742989, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (n63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            n63 n63Var = n63.f;
            this.L2 = n63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * n63Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        hc5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        ad5 ad5Var = this.K1;
        ad5Var.setAlpha(f);
        ad5Var.setScaleX(interpolation);
        ad5Var.setScaleY(interpolation);
        fc5 fc5Var = this.I1;
        fc5Var.setScaleX(f3);
        fc5Var.setScaleY(f3);
        fc5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != hc5Var.getVisibility()) {
            hc5Var.setVisibility(i);
            fc5Var.setVisibility(i);
        }
    }

    public final void F0() {
        int i;
        float f = this.s3.b.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        bc5 bc5Var = this.u1;
        bc5Var.setAlpha(f);
        ac5 ac5Var = this.v1;
        ac5Var.setAlpha(f);
        if (bc5Var.getVisibility() != i) {
            bc5Var.setVisibility(i);
            ac5Var.setVisibility(i);
            if (i == 8) {
                yb5 yb5Var = this.w1;
                if (yb5Var.isFocused()) {
                    yb5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        juc jucVar = this.o1;
        if (jucVar != null && jucVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            bb5 bb5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                jucVar.c(2131232443, -1, 0, 0.3f, true, fg6.M0(2131743031, null), false, z);
                if (!se2.t0(this.O2) && (!se2.N(this.O2) || !se2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                ud5 ud5Var = (ud5) bb5Var.c.get(jucVar);
                if (ud5Var != null) {
                    ud5Var.d.a(z4, z);
                    jucVar.setEnabled(z4);
                }
                jucVar.b(true, false);
                return;
            }
            ud5 ud5Var2 = (ud5) bb5Var.c.get(jucVar);
            if (ud5Var2 != null) {
                ud5Var2.d.a(true, z);
                jucVar.setEnabled(true);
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
                jucVar.c(2131230919, -1, 0, 0.1f, true, fg6.M0(2131743097, null), false, z);
            } else if (z3) {
                jucVar.c(2131230927, -1, 0, 0.3f, true, fg6.M0(2131742833, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                jucVar.c(2131230922, -1, 0, 0.1f, true, fg6.M0(2131743095, null), false, z);
            } else {
                jucVar.c(2131230927, -1, 0, 0.1f, true, fg6.M0(2131742833, null), false, z);
            }
            jucVar.b(z3, z);
            T0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.P1 != i) {
                this.P1 = i;
                ul.N3(this.Q1, i);
            }
            juc jucVar2 = this.m1;
            if (jucVar2.getVisibility() == 0) {
                jucVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                jucVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        ib9 ib9Var = this.z1;
        if (ib9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            ib9Var.setAlpha(f);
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
            ib9 ib9Var2 = this.z1;
            if (!ib9Var2.O0 && f == 1.0f) {
                ib9Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        bb5 bb5Var = this.k1;
        if (z) {
            bb5Var.setTranslationX(0.0f);
            bb5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        in0 in0Var = this.k5;
        if (z2) {
            bb5Var.setTranslationX(in0Var.e * ul.M(94.0f));
            bb5Var.setTranslationY(0.0f);
            return;
        }
        bb5Var.setTranslationX(0.0f);
        bb5Var.setTranslationY(in0Var.e * ul.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        mc5 mc5Var = this.D1;
        if (mc5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    ob5 ob5Var = this.P3;
                    ob5Var.getClass();
                    if (ob5Var.x.get(k97.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long C1 = k97.C1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = qh7.s1(i4).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = qh7.s1(i4).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(ijc.k(user, true), new vfc(ul.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new vfc(ul.o()), 0);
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
                String J0 = fg6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                mc5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            tta subtitleTextView = mc5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(fg6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                mc5Var.invalidate();
                float f3 = 0.0f;
                mc5Var.getSubtitleTextView().setPivotX(0.0f);
                mc5Var.getSubtitleTextView().setPivotY(mc5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = mc5Var.getSubtitleTextView().animate();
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
                ul.T3(mc5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        kb5 kb5Var = this.a4;
        if (z) {
            kb5Var.setTranslationX(0.0f);
            kb5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        in0 in0Var = this.k5;
        if (z2) {
            kb5Var.setTranslationX(in0Var.e * ul.M(94.0f));
            kb5Var.setTranslationY(0.0f);
            return;
        }
        kb5Var.setTranslationX(0.0f);
        kb5Var.setTranslationY(in0Var.e * ul.M(94.0f));
    }

    public final void I1(boolean z) {
        qe2 qe2Var = this.P2;
        fb5 fb5Var = this.T2;
        if (qe2Var == null) {
            if (se2.W(this.O2)) {
                fb5Var.b(fg6.M0(2131743056, null), z);
                return;
            } else {
                fb5Var.b(fg6.M0(2131742935, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(qe2Var.b.title);
        mc5 mc5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(mc5Var.getTitle())) {
                qe2 qe2Var2 = this.P2;
                mc5 mc5Var2 = this.D1;
                if (z) {
                    mc5Var2.R(qe2Var2.b.title, true, 180L, null);
                    mc5Var.getTitleTextView().setOnClickListener(new ea5(this, (byte) 7));
                } else {
                    mc5Var2.setTitle(qe2Var2.b.title);
                }
                fb5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(mc5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                mc5 mc5Var3 = this.D1;
                if (z) {
                    mc5Var3.R(chat2.title, true, 180L, null);
                    mc5Var.getTitleTextView().setOnClickListener(new ea5(this, (byte) 8));
                } else {
                    mc5Var3.setTitle(chat2.title);
                }
                if (se2.W(this.O2)) {
                    if (d1()) {
                        fb5Var.b(this.O2.title, z);
                    } else {
                        fb5Var.b(fg6.M0(2131743041, null), z);
                    }
                } else {
                    fb5Var.b(fg6.M0(2131742900, null), z);
                }
            } else if (this.O2 == null) {
                mc5Var.setTitle(fg6.M0(2131751781, null));
                fb5Var.b(fg6.M0(2131751781, null), z);
            }
        }
        tta titleTextView = mc5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new qd5(titleTextView));
                TextView textView = fb5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new qd5(textView), (Drawable) null);
                TextView nextTextView = fb5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new qd5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            fb5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            fb5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        ibd ibdVar = this.s3;
        float f2 = -((ibdVar.d() - this.b.getPaddingBottom()) + f + (ul.M(68.0f) * this.l5.e) + ul.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * ul.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * ul.M(94.0f)) - (ul.M(104.0f) * this.P3.c)) - ul.M(91.0f);
        }
        float T1 = ul.T1(M, f2, ibdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + T1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - ul.M(250.0f));
        ld6 ld6Var = this.g3;
        if (ld6Var != null) {
            i = ld6Var.getContentHeight();
            ld6Var.setTranslationY(T1);
        } else {
            i = 0;
        }
        float f3 = i;
        ne5 ne5Var = this.R1;
        ne5Var.setTranslationY(T1 - f3);
        ne5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void J1() {
        float f;
        d31 d31Var;
        boolean z;
        if (this.E != null) {
            int M = ul.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.r0) - ul.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.E;
            mc5 mc5Var = this.D1;
            frameLayout.setTranslationY(ul.T1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + ul.M(10.0f), mc5Var.getY() + (-this.E.getTop()) + mc5Var.getHeight(), f));
            z31 z31Var = z31.x;
            if (z31Var != null && (d31Var = z31Var.e) != null && d31Var.getParent() != null && d31Var.getParent().getParent() == this.E) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                d31Var.setTop(z);
            }
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * ul.M(64.0f)));
        }
    }

    public final void L0() {
        boolean z;
        float f = this.l5.e;
        float T1 = ul.T1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(T1);
        imageView.setScaleY(ul.T1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float T12 = ul.T1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(T12);
        imageView2.setScaleY(ul.T1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void M0() {
        te5 te5Var = this.K4;
        if (te5Var != null) {
            te5Var.a.setRoundCorners(ul.M(8.0f));
            te5 te5Var2 = this.K4;
            te5Var2.h = false;
            te5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        ig5 ig5Var = this.I4;
        if (ig5Var != null && !this.M4 && ig5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        ig5 ig5Var2 = this.I4;
        if (ig5Var2 != null) {
            ig5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        yd5 yd5Var = this.L4;
        if (yd5Var != null) {
            yd5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.I4 = null;
        this.J4 = null;
        this.L4 = null;
        this.K4 = null;
    }

    public final void O0(boolean z) {
        if (!this.N4 && this.U3) {
            if (z) {
                this.N4 = true;
                n1(false, this.I4);
                return;
            }
            M0();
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
                y0(true);
            }
            D0();
        }
    }

    @Override
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = svb.zh;
            iArr[0] = svb.x0(null, i2, false);
            iArr[1] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Ah, false), svb.x0(null, svb.oh, false));
            iArr[2] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Zg, false), svb.x0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = svb.x0(null, svb.yh, false);
            iArr[1] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.nh, false), svb.x0(null, svb.oh, false));
            iArr[2] = svb.x0(null, svb.mh, false);
        } else if (i == 1) {
            iArr[0] = svb.x0(null, svb.vh, false);
            iArr[1] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.qh, false), svb.x0(null, svb.rh, false));
            iArr[2] = svb.x0(null, svb.ph, false);
        } else if (c1(i)) {
            iArr[0] = svb.x0(null, svb.Zh, false);
            iArr[1] = svb.x0(null, svb.ai, false);
            iArr[2] = svb.x0(null, svb.bi, false);
        } else {
            int i3 = svb.zh;
            iArr[0] = svb.x0(null, i3, false);
            iArr[1] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Bh, false), svb.x0(null, svb.Ch, false));
            iArr[2] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Zg, false), svb.x0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = qo2.f(0.5f, svb.x0(null, svb.Xh, false), svb.x0(null, svb.Zh, false));
        } else if (i == 1) {
            iArr[3] = qo2.f(0.75f, svb.x0(null, svb.qh, false), qo2.f(0.5f, svb.x0(null, svb.uh, false), svb.x0(null, svb.wh, false)));
        } else {
            iArr[3] = qo2.f(0.5f, svb.x0(null, svb.yh, false), svb.x0(null, svb.xh, false));
        }
    }

    public final void Q0(re2 re2Var) {
        re2 re2Var2;
        if (re2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ob5 ob5Var = this.P3;
            if (ob5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            bd5 bd5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    bd5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                bg5 bg5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (re2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        te5 te5Var = (te5) arrayList3.get(i2);
                        ae5 ae5Var = te5Var.c;
                        if (ae5Var != null) {
                            ae5Var.setRenderer(null);
                            yd5 yd5Var = te5Var.d;
                            if (yd5Var != null) {
                                yd5Var.setRenderer(null);
                            }
                            ae5 ae5Var2 = te5Var.e;
                            if (ae5Var2 != null) {
                                ae5Var2.setRenderer(null);
                            }
                            arrayList.add(te5Var.x);
                            te5Var.b(false);
                            te5Var.animate().alpha(0.0f).setListener(new lc5(this, te5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    bg5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        te5 te5Var2 = (te5) arrayList3.get(i3);
                        if (te5Var2.e != null && ((re2Var2 = te5Var2.x) == null || !re2Var2.equals(re2Var))) {
                            arrayList.add(te5Var2.x);
                            te5Var2.b(false);
                            yd5 yd5Var2 = te5Var2.d;
                            if (yd5Var2 != null) {
                                yd5Var2.setRenderer(null);
                            }
                            ae5 ae5Var3 = te5Var2.c;
                            if (ae5Var3 != null) {
                                ae5Var3.setRenderer(null);
                            }
                            te5Var2.animate().alpha(0.0f).setListener(new lc5(this, te5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    bg5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        ul.e3(new zh4(this, arrayList, (byte) 22));
                    }
                }
                ViewTreeObserver viewTreeObserver = bd5Var.getViewTreeObserver();
                nq1 nq1Var = new nq1(this, re2Var, !ob5Var.b);
                this.e4 = nq1Var;
                viewTreeObserver.addOnPreDrawListener(nq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                bd5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (re2Var != null) {
                kb5 kb5Var = this.a4;
                if (kb5Var.getVisibility() != 0) {
                    kb5Var.setVisibility(0);
                    zd5 zd5Var = this.d4;
                    zd5Var.G(kb5Var, false);
                    this.h2 = true;
                    if (!ob5Var.b) {
                        ArrayList arrayList4 = zd5Var.e;
                        l96 l96Var = (l96) kb5Var.getLayoutManager();
                        if (l96Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((re2) arrayList4.get(i)).equals(re2Var)) {
                                    l96Var.g1(i, ul.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = bd5Var.getViewTreeObserver();
                    z zVar = new z(this, re2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                ob5Var.h(re2Var);
                ul.X3(kb5Var);
            } else if (bd5Var.getVisibility() != 0) {
                bd5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = bd5Var.getViewTreeObserver();
                qc5 qc5Var = new qc5(this, (byte) 0);
                this.e4 = qc5Var;
                viewTreeObserver3.addOnPreDrawListener(qc5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = bd5Var.getViewTreeObserver();
                qc5 qc5Var2 = new qc5(this, (byte) 1);
                this.e4 = qc5Var2;
                viewTreeObserver4.addOnPreDrawListener(qc5Var2);
            }
        }
    }

    public final int T0() {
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

    public final long U0() {
        TLRPC.Chat chat = this.O2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void V0(boolean z) {
        boolean z2;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !se2.t0(M0)) {
            TLRPC.ChatFull N0 = qh7.s1(i2).N0(U0());
            String K = se2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = ez6.o(qh7.s1(i2).P2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = qh7.l1(this.O2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ck1(this, N0, z, (byte) 4));
                return;
            }
            j1(null, str, true, z);
        } else if (this.P2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                qe2 qe2Var = this.P2;
                exportgroupcallinvite.call = qe2Var.h(qe2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new na5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ob5 ob5Var = this.P3;
            if (ob5Var.b) {
                return ob5Var.getUndoView();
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

    public final void Y0() {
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
            qe2 qe2Var = this.P2;
            if (qe2Var == null) {
                qe2 qe2Var2 = sharedInstance.groupCall;
                this.P2 = qe2Var2;
                this.d4.c = qe2Var2;
                this.P3.setGroupCall(qe2Var2);
                qe2Var = this.P2;
                this.c4.c = qe2Var;
            }
            ne5 ne5Var = this.R1;
            if (ne5Var != null) {
                ne5Var.H0(this.j1.a, qe2Var.h(false));
            }
            this.D1.setTitleRightMargin(ul.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            ad5 ad5Var = this.K1;
            if (ad5Var != null && ad5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, svb.x0(null, svb.sh, false), 0.3f, false, fg6.M0(2131742958, null), false, true);
                F1(true);
                if (se2.W(this.O2)) {
                    i = 2131743075;
                } else {
                    i = 2131742974;
                }
                this.n3.setText(fg6.M0(i, null));
                bd5 bd5Var = this.F1;
                bd5Var.setVisibility(0);
                t7 t7Var = this.Y2;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bd5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bd5Var, View.TRANSLATION_Y, ul.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ad5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ad5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ad5Var, property, 0.0f);
                tta ttaVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ttaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ttaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ttaVar, property, 0.0f);
                tta ttaVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ttaVar2, property2, 0.0f), ObjectAnimator.ofFloat(ttaVar2, property3, 0.0f), ObjectAnimator.ofFloat(ttaVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(n63.g);
                animatorSet.addListener(new rc5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = qh7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                wd[] wdVarArr = {new wd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                qe2 qe2Var = this.P2;
                invitetogroupcall.call = qe2Var.h(qe2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new sa5(this, j, wdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    ul.f3(new ta5(this, wdVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        float f;
        int M = ul.M(74.0f);
        float f2 = this.o2 - M;
        if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - ul.M(14.0f)));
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
        qe2 qe2Var = this.P2;
        if (qe2Var != null && qe2Var.b.rtmp_stream) {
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
        re2 re2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = yt7.x2;
        bd5 bd5Var = this.F1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            qe2 qe2Var = this.P2;
            if (qe2Var != null && qe2Var.b.id == l.longValue()) {
                qe2 qe2Var2 = this.P2;
                if (qe2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.i2 > 0L ? 1 : (this.i2 == 0L ? 0 : -1));
                k5 k5Var = this.j1;
                if (i9 == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !qe2Var2.k())) {
                    try {
                        Intent intent = new Intent(this.X1, VoIPService.class);
                        intent.putExtra("chat_id", U0());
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
                        if4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    ul.f3(new ga5(this, (byte) 3), 3000L);
                }
                if (d1() && !this.P2.k()) {
                    if (!this.k2) {
                        this.k2 = true;
                        dismiss();
                        return;
                    }
                    return;
                }
                if (!this.j2 && VoIPService.getSharedInstance() != null) {
                    this.P2.b(false);
                    Y0();
                    VoIPService.getSharedInstance().playConnectedSound();
                }
                z1();
                int childCount = bd5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = bd5Var.getChildAt(i10);
                    if (childAt instanceof ig5) {
                        ((ig5) childAt).a(true, false);
                    }
                }
                if (this.I4 != null) {
                    this.h2 = true;
                } else {
                    y0(true);
                }
                H1();
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.v3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                G1(true, booleanValue);
                I1(true);
                if (z && ((b = this.v3) == 1 || b == 0)) {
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
                                ArrayList arrayList = qh7.s1(k5Var.a).y;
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
                            if (ai3.D(longValue)) {
                                TLRPC.User X1 = qh7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || ijc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = qh7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !se2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == yt7.z2) {
            ob5 ob5Var = this.P3;
            if (ob5Var.b && this.P2 != null) {
                boolean c = ob5Var.c();
                qe2 qe2Var3 = this.P2;
                if (qe2Var3 != null && ob5Var.b && (re2Var = ob5Var.e) != null && qe2Var3.d.f(k97.C1(re2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    re2 re2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        re2 re2Var3 = (re2) arrayList2.get(i8);
                        if (this.P2.P.g(k97.C1(re2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = re2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ob5Var.d != k97.C1(groupCallParticipant3.peer)) {
                                re2Var2 = re2Var3;
                            }
                        }
                        i8++;
                    }
                    if (re2Var2 != null) {
                        Q0(re2Var2);
                    }
                }
            }
            ob5Var.setVisibleParticipant(true);
            H1();
        } else if (i == yt7.S4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == yt7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (se2.W(this.O2)) {
                        M0 = fg6.M0(2131743046, null);
                    } else {
                        M0 = fg6.M0(2131742913, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = f10.k(new StringBuilder(fg6.M0(2131751063, null)), "\n", str);
                } else if (se2.W(this.O2)) {
                    M0 = fg6.M0(2131743072, null);
                } else {
                    M0 = fg6.M0(2131742964, null);
                }
                AlertDialog$Builder K = xj.K(getContext(), fg6.M0(2131742900, null), M0);
                K.i(new ma5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        } else if (i == yt7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = k97.C1(this.q2);
            qe2 qe2Var4 = this.P2;
            if (qe2Var4 != null && chatFull.id == (-C1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) qe2Var4.d.f(C1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                ul.X3(bd5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt2 = this.q4.getChildAt(i8);
                        if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            c8 c8Var = (c8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743100;
                            } else {
                                i5 = 2131743010;
                            }
                            String M03 = fg6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232051;
                            } else {
                                i6 = 2131232193;
                            }
                            c8Var.k(M03, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == yt7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == yt7.C2) {
            int childCount2 = bd5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                ef9 H = bd5Var.H(bd5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof ig5) {
                        ig5 ig5Var = (ig5) view;
                        if (ig5Var.getParticipant() != null) {
                            ig5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == yt7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = k97.C1(this.q2);
            if (this.P2 != null && C12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                ul.X3(bd5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt3 = this.q4.getChildAt(i8);
                        if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            c8 c8Var2 = (c8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743101;
                            } else {
                                i3 = 2131743011;
                            }
                            String M04 = fg6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232051;
                            } else {
                                i4 = 2131232193;
                            }
                            c8Var2.k(M04, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == yt7.l0) {
            y0(true);
            ul.X3(bd5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = qh7.w5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            ul.X3(bd5Var);
        } else if (i == yt7.A2) {
            kc5 kc5Var = this.p2;
            if (kc5Var != null) {
                kc5Var.a(true, true);
            }
            z1();
        } else if (i == yt7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            hd5 hd5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            hd5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        bi5 bi5Var = this.u3;
        if (bi5Var != null) {
            bi5Var.dismiss();
        }
        this.h2 = true;
        yt7.e().k(yt7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        yt7.f(i).n(this, yt7.O0);
        yt7.f(i2).n(this, yt7.x2);
        yt7.f(i2).n(this, yt7.V);
        yt7.f(i2).n(this, yt7.w1);
        yt7.f(i2).n(this, yt7.C2);
        yt7.f(i2).n(this, yt7.G0);
        yt7.f(i2).n(this, yt7.l0);
        yt7.f(i2).n(this, 2);
        yt7.f(i2).n(this, yt7.A2);
        yt7.f(i2).n(this, yt7.z2);
        yt7.f(i2).n(this, yt7.V3);
        yt7.e().n(this, yt7.S4);
        yt7.e().n(this, yt7.E2);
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

    public final void e1(LaunchActivity launchActivity, qe2 qe2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final pe2 pe2Var;
        if (view instanceof ae5) {
            Q0(((ae5) view).getParticipant());
        } else if (view instanceof ig5) {
            v1((ig5) view);
        } else {
            boolean z2 = view instanceof be5;
            Collection collection = null;
            od5 od5Var = this.E1;
            if (z2) {
                be5 be5Var = (be5) view;
                if (be5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - od5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - od5Var.n);
                        } else {
                            int i3 = i - od5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - od5Var.s);
                            } else {
                                int i4 = i - od5Var.f;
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
                                if (z && (pe2Var = (pe2) this.P2.k.get(l)) != null) {
                                    sy5 I = sy5.I(this.c, this.H0, be5Var);
                                    I.l(2131232137, fg6.M0(2131749207, null), new Runnable(this) {
                                        public final td5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            pe2 pe2Var2 = pe2Var;
                                            final td5 td5Var = this.b;
                                            td5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = pe2Var2.a;
                                                    ConnectionsManager.getInstance(td5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            td5 td5Var2 = td5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        td5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        td5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    qe2 qe2Var2 = td5Var.P2;
                                                    if (qe2Var2 != null) {
                                                        pe2Var2.b = false;
                                                        qe2Var2.k.put(l2, pe2Var2);
                                                        td5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = pe2Var2.a;
                                                    ConnectionsManager.getInstance(td5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            td5 td5Var2 = td5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        td5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        td5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(pe2Var2.a));
                                                    qh7.s1(td5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    qe2 qe2Var3 = td5Var.P2;
                                                    if (qe2Var3 != null) {
                                                        qe2Var3.j.remove(l2);
                                                        td5Var.P2.n.remove(l2);
                                                        td5Var.P2.k.remove(l2);
                                                        td5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, pe2Var.a());
                                    I.b(2131232336, fg6.M0(2131749218, null), new Runnable(this) {
                                        public final td5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            pe2 pe2Var2 = pe2Var;
                                            final td5 td5Var = this.b;
                                            td5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = pe2Var2.a;
                                                    ConnectionsManager.getInstance(td5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            td5 td5Var2 = td5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        td5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        td5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    qe2 qe2Var2 = td5Var.P2;
                                                    if (qe2Var2 != null) {
                                                        pe2Var2.b = false;
                                                        qe2Var2.k.put(l2, pe2Var2);
                                                        td5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = pe2Var2.a;
                                                    ConnectionsManager.getInstance(td5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            td5 td5Var2 = td5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        td5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        td5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(pe2Var2.a));
                                                    qh7.s1(td5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    qe2 qe2Var3 = td5Var.P2;
                                                    if (qe2Var3 != null) {
                                                        qe2Var3.j.remove(l2);
                                                        td5Var.P2.n.remove(l2);
                                                        td5Var.P2.k.remove(l2);
                                                        td5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(svb.c0(ul.M(8.0f), ul.M(8.0f), this.s2.getColor()));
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
                    this.X1.N0(this.a);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", be5Var.getUser().id);
                    if (be5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == od5Var.x) {
                if (se2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && se2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = qh7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    qe2 qe2Var2 = this.P2;
                    bi5 bi5Var = new bi5(context, i5, chat2, N0, qe2Var2.d, qe2Var2.n);
                    this.u3 = bi5Var;
                    bi5Var.setOnDismissListener(new ma5(this, (byte) 3));
                    bi5 bi5Var2 = this.u3;
                    bi5Var2.W1 = new xa5(this);
                    bi5Var2.show();
                }
            } else if (i == od5Var.y) {
                qe2 qe2Var3 = this.P2;
                if (qe2Var3 != null && qe2Var3.b != null) {
                    pjc pjcVar = new pjc(launchActivity, this.a, new a83());
                    qe2 qe2Var4 = this.P2;
                    if (qe2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(qe2Var4.e).map(new c10((byte) 8)).collect(Collectors.toSet());
                    }
                    pjcVar.o2.addAll(collection);
                    pjcVar.a1(false, true);
                    pjcVar.n2 = new ga5(this, (byte) 9);
                    pjcVar.a1(false, true);
                    pjcVar.p2 = new lg2(this, qe2Var, (byte) 25);
                    pjcVar.show();
                }
            } else if (i == od5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        yt7.e().k(yt7.G2, new Object[0]);
        af5.k(getContext());
        return false;
    }

    public final void f1(qy0 qy0Var, wd wdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.m2) {
            e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof gw1) {
                boolean ea = ((gw1) eVar).ea();
                this.m2 = true;
                this.n2 = true;
                zg zgVar = new zg(qy0Var, editTextBoldCursor, z, wdVar, (byte) 19);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                ul.f3(zgVar, j);
                return;
            }
            this.m2 = true;
            this.n2 = true;
            if (qy0Var != null) {
                qy0Var.r0(true);
            } else if (wdVar != null) {
                wdVar.n(true);
            }
            if (z) {
                ul.f3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((te5) arrayList.get(i)).j(false);
        }
        zc5 zc5Var = this.A1;
        b4d b4dVar = zc5Var.w;
        if (b4dVar != null) {
            b4dVar.b(false);
        }
        zc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        kb5 kb5Var = this.a4;
        if (kb5Var.getVisibility() == 0) {
            this.d4.G(kb5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((te5) arrayList.get(i)).j(true);
        }
        zc5 zc5Var = this.A1;
        b4d b4dVar = zc5Var.w;
        if (b4dVar != null) {
            b4dVar.b(true);
        }
        zc5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void k1() {
        qe2 qe2Var = this.P2;
        if (qe2Var != null && qe2Var.b != null) {
            wd wdVar = new wd(3, null, getContext());
            wdVar.t(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.P2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new io0(this, wdVar, exportgroupcallinvite, (byte) 29));
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(svb.x0(null, svb.Dh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = svb.Wg;
                t7Var.O(svb.x0(null, i, false), false);
                t7Var.O(svb.x0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(svb.x0(null, svb.Tg, false));
            }
            int x0 = svb.x0(null, svb.Wg, false);
            u1(this.o3, x0);
            u1(this.p3, x0);
            u1(this.c3, x0);
            u1(this.d3, x0);
            u1(this.e3, x0);
            u1(this.n3, svb.x0(null, svb.kh, false));
            u1(this.a3, x0);
            u1(this.b3, x0);
            u1(this.i3, x0);
            u1(this.j3, x0);
            u1(this.k3, x0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void m1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
        TLObject M0;
        int i2;
        int i3;
        String str;
        int i4;
        String str2;
        int i5;
        int i6;
        int i7;
        ?? r12;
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
        String M02;
        int i15;
        ?? r23;
        FrameLayout frameLayout;
        String M03;
        int i16;
        int i17;
        int i18;
        int M;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i19 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            k5 k5Var = this.j1;
            if (i19 > 0) {
                M0 = qh7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = qh7.s1(k5Var.a).M0(Long.valueOf(-j));
            }
            TLObject tLObject = M0;
            boolean z = true;
            if (i != 0 && i != 2 && i != 3) {
                if (i == 6) {
                    this.X1.N0(this.a);
                    Bundle bundle = new Bundle();
                    if (i19 > 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    this.X1.t0(new gw1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.X1.N0(this.a);
                    e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                    if ((eVar instanceof gw1) && ((gw1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.X1.t0(new gw1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    C1(2, true);
                } else if (i == 9) {
                    is5 is5Var = this.W3;
                    if (is5Var == null || !is5Var.g()) {
                        TLRPC.User f = uic.h(k5Var.a).f();
                        is5 is5Var2 = new is5(0, true, true);
                        this.W3 = is5Var2;
                        is5Var2.I = true;
                        is5Var2.S = true;
                        is5Var2.H = true;
                        is5Var2.K = true;
                        is5Var2.T = true;
                        is5Var2.a = this.X1.N().getLastFragment();
                        is5 is5Var3 = this.W3;
                        ed5 ed5Var = new ed5(this, j);
                        this.X3 = ed5Var;
                        is5Var3.b = ed5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        is5Var3.n(z, new ga5(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = xj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = fg6.M0(2131743362, null);
                    } else {
                        M02 = fg6.M0(2131751417, null);
                    }
                    String str7 = M02;
                    final wd wdVar = alertDialog$Builder.a;
                    wdVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131742990;
                    } else {
                        i15 = 2131751420;
                    }
                    wdVar.U = fg6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (qh7.s1(i20).N0(j2) == null) {
                            qh7.s1(i20).e3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = svb.Wg;
                    qwb.X(editText2, i21, null);
                    if (i19 > 0) {
                        M03 = fg6.M0(2131743362, null);
                    } else {
                        M03 = fg6.M0(2131751417, null);
                    }
                    editText2.setHint(M03);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(svb.T(context));
                    editText2.setMaxLines(4);
                    editText2.setRawInputType(147457);
                    editText2.setImeOptions(6);
                    if (i19 > 0) {
                        i16 = 70;
                    } else {
                        i16 = 255;
                    }
                    ki kiVar = new ki(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r23] = kiVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(svb.x0(null, svb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (fg6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, n0f.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (fg6.a0) {
                        i18 = ul.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = ul.M(8.0f);
                    if (fg6.a0) {
                        M = 0;
                    } else {
                        M = ul.M(24.0f);
                    }
                    editText2.setPadding(i18, M2, M, ul.M(8.0f));
                    editText2.addTextChangedListener(new li(i16, numberTextView));
                    ul.V3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final zf zfVar = new zf(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(fg6.M0(2131745619, null), zfVar);
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    wdVar.O = new lf(editText2, (byte) 1);
                    frameLayout3.addView(editText2, n0f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    ul.G3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                wd wdVar2 = wdVar;
                                if (wdVar2.isShowing()) {
                                    zfVar.r(wdVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    wdVar.m(svb.x0(null, svb.jh, false));
                    wdVar.show();
                    wdVar.r(svb.x0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = xj.a;
                    if (ai3.D(j)) {
                        TLRPC.User X1 = qh7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = qh7.s1(i22).M0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131743009;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131743008;
                    }
                    String M04 = fg6.M0(i10, r15);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = M04;
                    LinearLayout j3 = to9.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = svb.Wg;
                    qwb.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (fg6.a0) {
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
                        i13 = 2131750647;
                        str5 = null;
                    } else {
                        str5 = null;
                        i13 = 2131743007;
                    }
                    editText3.setHint(fg6.M0(i13, str5));
                    editText3.setBackground(svb.T(context2));
                    editText3.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        qwb.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (fg6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(fg6.M0(2131748776, null));
                        editText.setBackground(svb.T(context2));
                        editText.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
                    } else {
                        editText = null;
                    }
                    ul.G3(editText3);
                    j3.addView(editText3, n0f.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, n0f.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(j3);
                    EditText editText4 = editText;
                    uf ufVar = new uf(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(fg6.M0(2131745619, null), ufVar);
                    alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                    wdVar2.O = new vf(editText3, editText4, (byte) 0);
                    wdVar2.m(svb.x0(null, svb.jh, false));
                    wdVar2.show();
                    wdVar2.r(svb.x0(null, i23, false));
                    wf wfVar = new wf(wdVar2, ufVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(wfVar);
                    } else {
                        editText3.setOnEditorActionListener(wfVar);
                    }
                } else if (i == 5) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    X0().m(0L, tLObject, 35);
                    sharedInstance.setParticipantVolume(groupCallParticipant, 0);
                } else {
                    if ((groupCallParticipant.flags & 128) != 0 && groupCallParticipant.volume == 0) {
                        groupCallParticipant.volume = 10000;
                        groupCallParticipant.volume_by_admin = false;
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, 10000, null, null);
                    } else {
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, null, null, null);
                    }
                    sharedInstance.setParticipantVolume(groupCallParticipant, se2.H(groupCallParticipant));
                    UndoView X0 = X0();
                    if (i == i8) {
                        i9 = 31;
                    } else {
                        i9 = 36;
                    }
                    X0.k(0L, i9, tLObject, null, null, null);
                }
            } else if (i == 0) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    X0().k(0L, 30, tLObject, null, null, null);
                }
            } else {
                ?? alertDialog$Builder3 = new AlertDialog$Builder(getContext());
                int i24 = svb.eh;
                wd wdVar3 = alertDialog$Builder3.a;
                wdVar3.J = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = svb.Wg;
                qwb.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (fg6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                uc0 uc0Var = new uc0((nvb) null);
                uc0Var.s(ul.M(12.0f));
                gf0 gf0Var = new gf0(getContext());
                gf0Var.setRoundRadius(ul.M(20.0f));
                if (fg6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(gf0Var, n0f.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                uc0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    gf0Var.g(user, uc0Var);
                    str = ijc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    gf0Var.g(chat, uc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                xg4.w(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (fg6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView3.setGravity(i4 | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                if (chat2 != null) {
                    str2 = chat2.title;
                } else {
                    str2 = "";
                }
                if (i == 2) {
                    if (b1()) {
                        textView3.setText(fg6.M0(2131743015, null));
                        to9.r(null, null, 2131743016, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(fg6.M0(2131742939, null));
                        if (se2.W(this.O2)) {
                            to9.r(null, null, 2131743058, new Object[]{str, str2}, textView2);
                        } else {
                            to9.r(null, null, 2131742940, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(fg6.M0(2131742996, null));
                    to9.r(null, null, 2131742997, new Object[]{str, str2}, textView2);
                }
                boolean z3 = fg6.a0;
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
                frameLayout4.addView(textView3, n0f.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (fg6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, n0f.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(fg6.M0(2131742905, null), new c64(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(fg6.M0(2131742998, null), new tt0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(fg6.M0(2131752563, r12), r12);
                wdVar3.m(svb.x0(r12, svb.jh, false));
                wdVar3.show();
                if (i == 2 && (textView = (TextView) wdVar3.f(-1)) != null) {
                    qwb.X(textView, svb.kh, r12);
                }
            }
        }
    }

    public final void n1(boolean r18, defpackage.ig5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.n1(boolean, ig5):void");
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.w1.setText("");
        qe2 qe2Var = this.P2;
        if (qe2Var != null && qe2Var.b != null && (h = qe2Var.h(qe2Var.a)) != null) {
            qe2 qe2Var2 = this.P2;
            long j2 = qe2Var2.b.id;
            TLRPC.Peer peer = qe2Var2.J;
            if (peer != null) {
                j = ai3.n(peer);
            } else {
                j = uic.h(this.a).n;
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
        bd5 bd5Var = this.F1;
        if (bd5Var.getVisibility() == 0) {
            ul.X3(bd5Var);
        }
        kb5 kb5Var = this.a4;
        if (kb5Var.getVisibility() == 0) {
            ul.X3(kb5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((te5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        kc5 kc5Var = this.p2;
        if (kc5Var != null) {
            kc5Var.a(false, false);
        } else if (this.U3) {
            O0(true);
        } else if (this.P3.b) {
            Q0(null);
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
            ((te5) arrayList.get(i)).j(true);
        }
        kc5 kc5Var = this.p2;
        if (kc5Var != null && VoIPService.getSharedInstance() != null) {
            kc5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        G1(isShowing(), false);
    }

    public final void p1(float f) {
        float f2;
        int i;
        int i2;
        this.J3 = f;
        ob5 ob5Var = this.P3;
        if (ob5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = ob5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = svb.Yg;
        int x0 = svb.x0(null, i3, false);
        int i4 = svb.Vg;
        int S0 = ul.S0(f, 1.0f, x0, svb.x0(null, i4, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = ul.S0(max, 1.0f, svb.x0(null, i3, false), svb.x0(null, i4, false));
        int S02 = ul.S0(f, 1.0f, svb.x0(null, svb.Zg, false), svb.x0(null, svb.ih, false));
        hd5 hd5Var = this.e2;
        if (hd5Var != null) {
            hd5Var.j = S02;
            vb vbVar = hd5Var.g;
            if (vbVar != null) {
                vbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        bd5 bd5Var = this.F1;
        bd5Var.setGlowColor(S02);
        byte b = this.v3;
        if (b == 3 || c1(b)) {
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
        int S03 = ul.S0(f, 1.0f, svb.x0(null, svb.sh, false), svb.x0(null, svb.th, false));
        this.p1.a(S03, S03);
        int S04 = ul.S0(f, 1.0f, svb.x0(null, svb.ah, false), svb.x0(null, svb.dh, false));
        int S05 = ul.S0(f, 1.0f, svb.x0(null, svb.bh, false), svb.x0(null, svb.gh, false));
        int w0 = svb.w0(svb.Di, this.H0);
        int childCount = bd5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = bd5Var.getChildAt(i6);
            if (childAt instanceof cg5) {
                cg5 cg5Var = (cg5) childAt;
                if (b1()) {
                    cg5Var.a(w0, w0);
                } else {
                    cg5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof ig5;
                mc5 mc5Var = this.D1;
                if (z) {
                    ig5 ig5Var = (ig5) childAt;
                    if (mc5Var.getTag() != null) {
                        i2 = svb.gh;
                    } else {
                        i2 = svb.bh;
                    }
                    ig5Var.f(i2, S05);
                } else if (childAt instanceof be5) {
                    be5 be5Var = (be5) childAt;
                    if (mc5Var.getTag() != null) {
                        i = svb.gh;
                    } else {
                        i = svb.bh;
                    }
                    be5Var.a(i, S05);
                }
            }
        }
        this.b.invalidate();
        bd5Var.invalidate();
        this.c.invalidate();
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            bb5 bb5Var = this.k1;
            bb5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            bb5Var.invalidate();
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
            this.v1.invalidate();
            this.w1.invalidate();
        }
        if (i == 5) {
            J0();
            this.b.invalidate();
        }
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        qe2 qe2Var = this.P2;
        togglegroupcallsettings.call = qe2Var.h(qe2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        ar3 ar3Var = Utilities.d;
        Objects.requireNonNull(ar3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new kg2(ar3Var, (byte) 0), new pa5(this, (byte) 0));
    }

    public final void r1(float f) {
        bd5 bd5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        ef9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        qe2 qe2Var = this.P2;
        if (qe2Var != null && (bd5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(k97.C1(this.q2))) != null) {
            ob5 ob5Var = this.P3;
            if (!ob5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = bd5Var.L(indexOf + this.E1.d)) != null) {
                    View view = L.a;
                    if (view instanceof ig5) {
                        ((ig5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    kb5 kb5Var = this.a4;
                    if (i >= kb5Var.getChildCount()) {
                        break;
                    }
                    yd5 yd5Var = (yd5) kb5Var.getChildAt(i);
                    if (k97.C1(yd5Var.getParticipant().peer) == k97.C1(groupCallParticipant.peer)) {
                        yd5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            ob5Var.i(groupCallParticipant, f * 15.0f);
        }
    }

    public final void s1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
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

    @Override
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        bd5 bd5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) bd5Var.getLayoutParams()).topMargin));
        float M2 = f - ul.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        ob5 ob5Var = this.P3;
        ib5 ib5Var = this.U2;
        fb5 fb5Var = this.T2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.r0) / (a.getCurrentActionBarHeight() + ((M - this.r0) - ul.M(14.0f))));
            if (ul.Q1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (ul.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float h = iq1.h(min, 0.1f, 1.2f, 1.0f);
            fb5Var.setScaleX(Math.max(0.9f, h));
            fb5Var.setScaleY(Math.max(0.9f, h));
            float f3 = 1.0f - (min * 1.2f);
            fb5Var.setAlpha((1.0f - ob5Var.c) * Math.max(0.0f, f3));
            ib5Var.setScaleX(Math.max(0.9f, h));
            ib5Var.setScaleY(Math.max(0.9f, h));
            ib5Var.setAlpha((1.0f - ob5Var.c) * Math.max(0.0f, f3));
        } else {
            fb5Var.setScaleX(1.0f);
            fb5Var.setScaleY(1.0f);
            fb5Var.setAlpha(1.0f - ob5Var.c);
            ib5Var.setScaleX(1.0f);
            ib5Var.setScaleY(1.0f);
            ib5Var.setAlpha(1.0f - ob5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(ul.M(4.0f), (f - ul.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(ul.M(4.0f), (f - ul.M(44.0f)) - f4));
        hc5 hc5Var = this.G1;
        if (hc5Var != null) {
            hc5Var.setTranslationY(Math.max(ul.M(4.0f), (f - ul.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            vk5 vk5Var = new vk5(8, null, getContext(), true);
            this.b2 = vk5Var;
            vk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, n0f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = se2.W(this.O2);
            vk5 vk5Var2 = this.b2;
            if (W) {
                vk5Var2.setText(fg6.M0(2131743059, null));
            } else {
                vk5Var2.setText(fg6.M0(2131742941, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-ul.m);
        this.b2.c(view);
    }

    public final void x1() {
        qe2 qe2Var = this.P2;
        if (qe2Var != null && qe2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            qe2 qe2Var2 = this.P2;
            togglegroupcallsettings.call = qe2Var2.h(qe2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
            ar3 ar3Var = Utilities.d;
            Objects.requireNonNull(ar3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new kg2(ar3Var, (byte) 0), new pa5(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.y0(boolean):void");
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
        qe2 qe2Var = this.P2;
        juc jucVar = this.q1;
        juc jucVar2 = this.m1;
        juc jucVar3 = this.o1;
        juc jucVar4 = this.l1;
        juc jucVar5 = this.n1;
        juc jucVar6 = this.p1;
        juc jucVar7 = this.r1;
        boolean z11 = true;
        bb5 bb5Var = this.k1;
        boolean z12 = false;
        if (qe2Var != null && !qe2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(k97.C1(this.q2));
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !B0()) {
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
            bb5Var.c(jucVar7, true, z);
            bb5Var.c(jucVar6, true, z);
            bb5Var.c(jucVar5, z8, z);
            bb5Var.c(jucVar4, z12, z);
            bb5Var.c(jucVar3, z7, z);
            bb5Var.c(jucVar2, z9, z);
            bb5Var.c(jucVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        bb5Var.c(jucVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        bb5Var.c(jucVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        bb5Var.c(jucVar3, z11, z);
        bb5Var.c(jucVar5, false, z);
        bb5Var.c(jucVar4, false, z);
        bb5Var.c(jucVar2, false, z);
        bb5Var.c(jucVar, false, z);
    }

    public final void z0(ae5 ae5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (ae5Var.getRenderer() == null) {
                    ae5Var.setRenderer(te5.c(this.N3, this.P3, ae5Var, null, null, ae5Var.getParticipant(), this.P2, this));
                }
            } else if (ae5Var.getRenderer() != null) {
                ae5Var.getRenderer().setPrimaryView(null);
                ae5Var.setRenderer(null);
            }
        }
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
        qe2 qe2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        qe2 qe2Var2 = this.P2;
        t7 t7Var = this.X2;
        t7 t7Var2 = this.Z2;
        if (qe2Var2 == null || qe2Var2.k()) {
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
        TLRPC.Chat M02 = qh7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M02 != null) {
            this.O2 = M02;
        }
        boolean y = se2.y(3, this.O2);
        c8 c8Var = this.a3;
        if (!y && (((se2.T(this.O2) && ((chat2 = this.O2) == null || !chat2.megagroup)) || (!se2.t0(this.O2) && !se2.y(3, this.O2))) && (!se2.T(this.O2) || (chat = this.O2) == null || chat.megagroup || !se2.t0(chat)))) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
        qe2 qe2Var3 = this.P2;
        c8 c8Var2 = this.p3;
        c8 c8Var3 = this.o3;
        if (qe2Var3 != null && (groupCall2 = qe2Var3.b) != null && groupCall2.can_change_messages_enabled) {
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(k97.C1(this.q2));
        qe2 qe2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (qe2Var4 != null && !qe2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (fma.D0) {
            i = 2131232269;
        } else {
            i = 2131232268;
        }
        c8Var4.setIcon(i);
        if (fma.D0) {
            i2 = 2131742874;
        } else {
            i2 = 2131742875;
        }
        c8Var4.setSubtext(fg6.M0(i2, null));
        qe2 qe2Var5 = this.P2;
        if (qe2Var5 != null && !qe2Var5.k() && DictationAsr.N()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i3);
        boolean a = id6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744909;
        } else {
            i4 = 2131744910;
        }
        c8Var5.setSubtext(fg6.M0(i4, null));
        B1();
        boolean B0 = B0();
        c8 c8Var6 = this.n3;
        c8 c8Var7 = this.b3;
        c8 c8Var8 = this.j3;
        c8 c8Var9 = this.k3;
        if (B0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (d1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (b1()) {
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
            pd5 pd5Var = this.S2;
            pd5Var.f = z4;
            pd5Var.d = 1.0f;
            pd5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            ga5 ga5Var = this.t3;
            if (z5) {
                if (ga5Var == null) {
                    ga5 ga5Var2 = new ga5(this, (byte) 6);
                    this.t3 = ga5Var2;
                    ul.f3(ga5Var2, 1000L);
                }
                c8Var8.setText(fg6.M0(2131742917, null));
            } else {
                if (ga5Var != null) {
                    ul.r(ga5Var);
                    this.t3 = null;
                }
                c8Var8.setText(fg6.M0(2131742942, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(fg6.M0(2131743028, null), 2131232361, null);
            } else {
                c8Var9.k(fg6.M0(2131743030, null), 2131232360, null);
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
            if (!z && ((this.P2.c() || z2) && !this.P2.k())) {
                if (z2) {
                    t7Var2.setVisibility(8);
                    c8Var9.setVisibility(0);
                    c8Var9.k(fg6.M0(2131743028, null), 2131232361, null);
                    c8Var9.setContentDescription(fg6.M0(2131743028, null));
                } else {
                    c8Var9.k(fg6.M0(2131743030, null), 2131232360, null);
                    c8Var9.setContentDescription(fg6.M0(2131743030, null));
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
        c8 c8Var10 = this.i3;
        if (B02 && this.P2.b.can_change_join_muted && !b1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        if (b1() && ((qe2Var = this.P2) == null || (groupCall = qe2Var.b) == null || !groupCall.creator)) {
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
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.Q2) && !d1() && this.q2 != null) {
            l5Var.setVisibility(0);
            long C1 = k97.C1(this.q2);
            boolean D = ai3.D(C1);
            int i7 = k5Var.a;
            if (D) {
                M0 = qh7.s1(i7).X1(Long.valueOf(C1));
            } else {
                M0 = qh7.s1(i7).M0(Long.valueOf(-C1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 != null && !se2.W(chat3) && d1() && c8Var.getVisibility() == 8) {
            t7Var.setVisibility(8);
        } else {
            t7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != ul.M(96.0f)) {
            layoutParams.rightMargin = ul.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(ul.M(48.0f) << 1);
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
    public final void J(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
