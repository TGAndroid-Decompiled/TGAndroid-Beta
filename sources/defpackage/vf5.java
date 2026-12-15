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
public final class vf5 extends vy0 implements ov7, VoIPService.StateListener, qb4 {
    public static vf5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final cf5 A1;
    public final eb9 A2;
    public float A3;
    public boolean A4;
    public final jo B1;
    public boolean B2;
    public uf5 B3;
    public boolean B4;
    public final kd5 C1;
    public final ql0 C2;
    public uf5 C3;
    public RenderNode C4;
    public final pe5 D1;
    public final ql0 D2;
    public long D3;
    public float D4;
    public final qf5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final ef5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final ke5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final fe5 H4;
    public final ie5 I1;
    public final Matrix I2;
    public int I3;
    public ki5 I4;
    public final wva J1;
    public final Paint J2;
    public float J3;
    public cg5 J4;
    public final df5 K1;
    public float K2;
    public int K3;
    public wg5 K4;
    public final wva L1;
    public float L2;
    public boolean L3;
    public ag5 L4;
    public final lf5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final sh4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public ze2 P2;
    public final rd5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final xd5 Q3;
    public ze5 Q4;
    public final pg5 R1;
    public final String R2;
    public final le5 R3;
    public int R4;
    public final int S1;
    public final rf5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final id5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final ld5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public ju5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public gf5 X3;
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
    public final nd5 a4;
    public int a5;
    public wm5 b2;
    public final c8 b3;
    public final eg9 b4;
    public int b5;
    public wm5 c2;
    public final c8 c3;
    public final di5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final bg5 d4;
    public int d5;
    public jf5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final mf6 f3;
    public final tf1 f4;
    public int f5;
    public we5 g2;
    public final of6 g3;
    public boolean g4;
    public int g5;
    public final td5 h1;
    public boolean h2;
    public final lf6 h3;
    public final ArrayList h4;
    public final af5 h5;
    public final yc5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final lc5 j4;
    public Integer j5;
    public final ed5 k1;
    public boolean k2;
    public final c8 k3;
    public final jd5 k4;
    public final on0 k5;
    public final wwc l1;
    public final RectF l2;
    public final c8 l3;
    public final fp3 l4;
    public final on0 l5;
    public final wwc m1;
    public boolean m2;
    public final c8 m3;
    public final lc5 m4;
    public final rb4 m5;
    public final wwc n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final on0 n5;
    public final wwc o1;
    public float o2;
    public final c8 o3;
    public final vd5 o4;
    public final wwc p1;
    public ne5 p2;
    public final c8 p3;
    public final sd5 p4;
    public final wwc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final wwc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final fd5 s1;
    public final Paint s2;
    public final xdd s3;
    public final eb9 s4;
    public final Paint t1;
    public final ArrayList t2;
    public lc5 t3;
    public byte t4;
    public final ee5 u1;
    public final ArrayList u2;
    public ck5 u3;
    public boolean u4;
    public final de5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final be5 w1;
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
    public kd9 z1;
    public final eb9 z2;
    public final uf5[] z3;
    public final od5 z4;

    public vf5(final LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((ayb) null, (Context) launchActivity, true, true);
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
        this.s3 = new xdd(new lc5(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new uf5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new tf1();
        this.h4 = new ArrayList();
        this.j4 = new lc5(this, (byte) 0);
        this.k4 = new jd5(this);
        this.l4 = new fp3((byte) 12);
        this.m4 = new lc5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new af5(this);
        f73 f73Var = f73.f;
        this.k5 = new on0(2, this, f73Var, 350L);
        this.l5 = new on0(3, this, f73Var, 220L, true);
        this.m5 = new rb4(4, this, f73Var, 350L);
        final vf5 vf5Var = this;
        vf5Var.n5 = new on0(5, this, f73Var, 350L);
        bm.T(vf5Var.getWindow());
        vf5Var.Q0 = true;
        vf5Var.j1 = k5Var;
        vf5Var.P2 = ze2Var;
        vf5Var.N2 = inputPeer;
        vf5Var.O2 = chat;
        vf5Var.R2 = str;
        vf5Var.a = k5Var.a;
        vf5Var.Q2 = z;
        vf5Var.H0 = new r83();
        vf5Var.O0 = true;
        vf5Var.P0 = true;
        vf5Var.S1 = mj7.s1(vf5Var.a).n4.F.f();
        vf5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        vf5Var.x0 = new ud5(vf5Var);
        vf5Var.r = true;
        vf5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            vf5Var.getWindow().setNavigationBarColor(-16777216);
        }
        vf5Var.s = true;
        vf5Var.E0 = -1;
        vf5Var.H4 = new fe5(vf5Var);
        vf5Var.setOnDismissListener(new qc5(vf5Var, (byte) 0));
        vf5Var.o0 = (byte) 75;
        qf5 qf5Var = new qf5(vf5Var, launchActivity);
        vf5Var.E1 = qf5Var;
        rj2 rj2Var = new rj2(true);
        int i2 = eyb.Zg;
        rj2Var.b(eyb.t0(i2));
        rj2Var.d();
        pe5 pe5Var = new pe5(vf5Var, launchActivity, rj2Var);
        vf5Var.D1 = pe5Var;
        pe5Var.setSubtitle("");
        pe5Var.getSubtitleTextView().setVisibility(0);
        pe5Var.v();
        pe5Var.getAdditionalSubtitleTextView().setPadding(bm.M(24.0f), 0, 0, 0);
        bm.T3(1.0f, pe5Var.getAdditionalSubtitleTextView(), vf5Var.i4, false);
        pe5Var.getAdditionalSubtitleTextView().setTextColor(eyb.t0(i2));
        int i3 = eyb.Ug;
        gzb.l(pe5Var, 6, i3, null);
        pe5Var.setBackButtonImage(2131231246);
        pe5Var.setOccupyStatusBar(false);
        pe5Var.setAllowOverlayTitle(false);
        int i4 = eyb.Qg;
        gzb.l(pe5Var, 1, i4, null);
        gzb.l(pe5Var, 3, eyb.t8, null);
        gzb.c(pe5Var, i4);
        gzb.l(pe5Var, 6, i3, null);
        pe5Var.setActionBarMenuOnItemClick(new xe5(vf5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            vf5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                vf5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                vf5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                vf5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new mc5(vf5Var, (byte) 2);
        k5Var.c().b(vf5Var, sv7.x2);
        k5Var.c().b(vf5Var, sv7.O0);
        k5Var.c().b(vf5Var, sv7.V);
        k5Var.c().b(vf5Var, sv7.w1);
        k5Var.c().b(vf5Var, sv7.C2);
        k5Var.c().b(vf5Var, sv7.G0);
        k5Var.c().b(vf5Var, sv7.l0);
        k5Var.c().b(vf5Var, 2);
        k5Var.c().b(vf5Var, sv7.A2);
        k5Var.c().b(vf5Var, sv7.z2);
        k5Var.c().b(vf5Var, sv7.V3);
        sv7.e().b(vf5Var, sv7.S4);
        sv7.e().b(vf5Var, sv7.E2);
        vf5Var.U1 = launchActivity.getResources().getDrawable(2131232755).mutate();
        eb9 eb9Var = new eb9(2131624343, bm.M(46.0f), bm.M(46.0f), true, null);
        vf5Var.z2 = eb9Var;
        vf5Var.A2 = new eb9(2131624046, bm.M(46.0f), bm.M(46.0f), true, null);
        cf5 cf5Var = new cf5(vf5Var, launchActivity);
        vf5Var.A1 = cf5Var;
        vf5Var.b = cf5Var;
        cf5Var.setClipToPadding(false);
        vf5Var.b.setFocusable(true);
        vf5Var.b.setFocusableInTouchMode(true);
        vf5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = vf5Var.b;
        int i5 = vf5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        vf5Var.b.setKeepScreenOn(true);
        vf5Var.b.setClipChildren(false);
        vf5Var.O1 = new ImageReceiver(vf5Var.b);
        if (inputPeer != null) {
            wva wvaVar = new wva(launchActivity);
            vf5Var.J1 = wvaVar;
            wvaVar.setGravity(17);
            wvaVar.setTextColor(-1);
            wvaVar.setTypeface(bm.o());
            wvaVar.setTextSize(18);
            wvaVar.k(ii6.L0(2131742989));
            vf5Var.b.addView(wvaVar, j3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            df5 df5Var = new df5(vf5Var, launchActivity);
            vf5Var.K1 = df5Var;
            df5Var.setGravity(17);
            df5Var.setTextColor(-1);
            df5Var.setTypeface(bm.o());
            df5Var.setTextSize(60);
            vf5Var.b.addView(df5Var, j3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            wva wvaVar2 = new wva(launchActivity);
            vf5Var.L1 = wvaVar2;
            wvaVar2.setGravity(17);
            wvaVar2.setTextColor(-1);
            wvaVar2.setTypeface(bm.o());
            wvaVar2.setTextSize(18);
            vf5Var.b.addView(wvaVar2, j3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        ef5 ef5Var = new ef5(vf5Var, launchActivity);
        vf5Var.F1 = ef5Var;
        ef5Var.setClipToPadding(false);
        ef5Var.setClipChildren(false);
        lf5 lf5Var = new lf5(vf5Var);
        vf5Var.M1 = lf5Var;
        lf5Var.o = f73Var;
        lf5Var.d = (short) 350;
        lf5Var.c = (short) 350;
        lf5Var.e = (short) 350;
        lf5Var.C = false;
        ef5Var.setItemAnimator(lf5Var);
        ef5Var.setOnScrollListener(new ff5(vf5Var));
        ef5Var.setVerticalScrollBarEnabled(false);
        vf5Var.getContext();
        sh4 sh4Var = new sh4(q5 ? 6 : 2, ef5Var);
        vf5Var.N1 = sh4Var;
        ef5Var.setLayoutManager(sh4Var);
        yc5 yc5Var = new yc5(vf5Var);
        vf5Var.i1 = yc5Var;
        sh4Var.O = yc5Var;
        ef5Var.i(new zc5(vf5Var));
        sh4Var.W = false;
        vf5Var.b.addView(ef5Var, j3f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        ef5Var.setAdapter(qf5Var);
        ef5Var.setTopBottomSelectorRadius(13);
        gzb.I(eyb.Ng, ef5Var);
        ef5Var.setOnItemClickListener(new ww2(vf5Var, launchActivity, ze2Var, (byte) 13));
        ef5Var.setOnItemLongClickListener(new mc5(vf5Var, (byte) 3));
        eg9 eg9Var = new eg9(launchActivity);
        vf5Var.b4 = eg9Var;
        vf5Var.b.addView(eg9Var, j3f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        di5 di5Var = new di5(ze2Var, vf5Var.a, vf5Var);
        vf5Var.c4 = di5Var;
        eg9Var.setAdapter(di5Var);
        bc5 bc5Var = new bc5(6, false);
        eg9Var.setLayoutManager(bc5Var);
        bc5Var.O = new bd5(vf5Var);
        eg9Var.setOnItemClickListener(new sf9(vf5Var) {
            public final vf5 b;

            {
                this.b = vf5Var;
            }

            @Override
            public final void c(int i6, View view) {
                byte b = r2;
                vf5 vf5Var2 = this.b;
                switch (b) {
                    case 0:
                        ag5 ag5Var = (ag5) view;
                        if (ag5Var.getVideoParticipant() == null) {
                            vf5Var2.Q0(new af2(ag5Var.getParticipant(), false));
                            return;
                        } else {
                            vf5Var2.Q0(ag5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        cg5 cg5Var = (cg5) view;
                        if (cg5Var.getParticipant() != null) {
                            vf5Var2.Q0(cg5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        ve3 ve3Var = new ve3();
        ve3Var.C = false;
        ve3Var.o = f73Var;
        ve3Var.d = (short) 350;
        ve3Var.c = (short) 350;
        ve3Var.e = (short) 350;
        eg9Var.setItemAnimator(new cd5(vf5Var));
        eg9Var.setOnScrollListener(new dd5(vf5Var));
        di5Var.H(eg9Var, false, false);
        eg9Var.setVisibility(8);
        ed5 ed5Var = new ed5(vf5Var, launchActivity);
        vf5Var.k1 = ed5Var;
        int t0 = eyb.t0(eyb.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        vf5Var.I2 = new Matrix();
        vf5Var.H2 = new RadialGradient(0.0f, 0.0f, bm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        vf5Var.J2 = paint;
        paint.setShader(vf5Var.H2);
        ql0 ql0Var = new ql0(9);
        vf5Var.C2 = ql0Var;
        ql0 ql0Var2 = new ql0(12);
        vf5Var.D2 = ql0Var2;
        ql0Var.a = bm.M(62.0f) * 0.45454547f;
        ql0Var.b = bm.M(72.0f) * 0.45454547f;
        ql0Var.b();
        ql0Var2.a = bm.M(65.0f) * 0.45454547f;
        ql0Var2.b = bm.M(75.0f) * 0.45454547f;
        ql0Var2.b();
        int i6 = eyb.rh;
        ql0Var.d.setColor(hp2.o(eyb.t0(i6), 38));
        ql0Var2.d.setColor(hp2.o(eyb.t0(i6), 76));
        wwc wwcVar = new wwc(launchActivity, 50.0f);
        vf5Var.o1 = wwcVar;
        wwcVar.setCheckable(true);
        wwcVar.setTextSize(12);
        ed5Var.a(wwcVar);
        wwcVar.setOnClickListener(new jc5(vf5Var, (byte) 6));
        wwc wwcVar2 = new wwc(launchActivity, 50.0f);
        vf5Var.n1 = wwcVar2;
        wwcVar2.setCheckable(true);
        wwcVar2.setTextSize(12);
        wwcVar2.d(false, false);
        wwcVar2.setCrossOffset(-bm.O(3.5f));
        wwcVar2.c(2131230929, -1, 0, 1.0f, true, ii6.L0(2131743043), false, false);
        wwc wwcVar3 = new wwc(launchActivity, 50.0f);
        vf5Var.l1 = wwcVar3;
        wwcVar3.setCheckable(true);
        wwcVar3.setTextSize(12);
        wwcVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        wwcVar3.addView((View) imageView, j3f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        eb9 eb9Var2 = new eb9(2131623962, bm.M(24.0f), bm.M(24.0f), true, null);
        vf5Var.s4 = eb9Var2;
        imageView.setAnimation(eb9Var2);
        wwcVar3.setOnClickListener(new jc5(vf5Var, (byte) 9));
        ed5Var.a(wwcVar3);
        wwc wwcVar4 = new wwc(launchActivity, 50.0f);
        vf5Var.m1 = wwcVar4;
        wwcVar4.setCheckable(true);
        wwcVar4.setTextSize(12);
        wwcVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        vf5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        vf5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        wwcVar4.addView(imageView2, j3f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        wwcVar4.setOnClickListener(new jc5(vf5Var, (byte) 10));
        ed5Var.a(wwcVar4);
        ed5Var.a(wwcVar2);
        wwc wwcVar5 = new wwc(launchActivity, 50.0f);
        vf5Var.p1 = wwcVar5;
        wwcVar5.setTextSize(12);
        wwcVar5.c(2131230921, -1, eyb.t0(eyb.mh), 0.3f, false, ii6.L0(2131742918), false, false);
        wwcVar5.setOnClickListener(new View.OnClickListener(vf5Var) {
            public final vf5 b;

            {
                this.b = vf5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                vf5 vf5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = vf5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            vf5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                vf5Var2.Y1[0].d(1, false);
                                if (vf5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    ne5 ne5Var = new ne5(vf5Var2, launchActivity3, z2);
                                    vf5Var2.p2 = ne5Var;
                                    ne5Var.setBottomPadding(vf5Var2.b.getPaddingBottom());
                                    vf5Var2.c.addView(vf5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            vf5Var2.G1(true, false);
                            vf5Var2.F1(false);
                            vf5Var2.P2.B();
                            vf5Var2.y0(true);
                            vf5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        rd5 rd5Var = vf5Var2.P3;
                        ex3 ex3Var = rd5Var.i0;
                        if (rd5Var.h0) {
                            bm.r(ex3Var);
                        }
                        bm.g3(ex3Var, 3000L);
                        rd5Var.h0 = true;
                        ze2 ze2Var2 = vf5Var2.P2;
                        if (ze2Var2 != null && !ze2Var2.k()) {
                            vf5Var2.z1();
                            vf5.g1(launchActivity3, new lc5(vf5Var2, (byte) 5), false, false);
                            return;
                        }
                        vf5Var2.dismiss();
                        return;
                }
            }
        });
        wwc wwcVar6 = new wwc(launchActivity, 50.0f);
        vf5Var.q1 = wwcVar6;
        wwcVar6.setCheckable(true);
        wwcVar6.b(true, false);
        wwcVar6.setTextSize(12);
        wwcVar6.c(2131231191, -1, 0, 1.0f, true, ii6.L0(2131742848), false, false);
        fd5 fd5Var = new fd5(vf5Var, launchActivity);
        vf5Var.s1 = fd5Var;
        fd5Var.setAnimation(eb9Var);
        fd5Var.setScaleType(ImageView.ScaleType.CENTER);
        wwc wwcVar7 = new wwc(launchActivity, 50.0f);
        vf5Var.r1 = wwcVar7;
        wwcVar7.setDrawBackground(false);
        wwcVar7.setTextSize(12);
        wwcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        wwcVar7.addView(fd5Var, j3f.e(50, 50, 49));
        ed5Var.a(wwcVar7);
        wwcVar7.setOnClickListener(new hd5(vf5Var));
        ed5Var.a(wwcVar6);
        ed5Var.a(wwcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        vf5Var.T1 = radialProgressView;
        radialProgressView.setSize(bm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(eyb.t0(eyb.xh));
        pe5Var.setAlpha(0.0f);
        pe5Var.getBackButton().setScaleX(0.9f);
        pe5Var.getBackButton().setScaleY(0.9f);
        pe5Var.getBackButton().setTranslationX(-bm.M(14.0f));
        pe5Var.getTitleTextView().setTranslationY(bm.M(23.0f));
        pe5Var.getSubtitleTextView().setTranslationY(bm.M(20.0f));
        pe5Var.getAdditionalSubtitleTextView().setTranslationY(bm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, eyb.t0(i));
        vf5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(ii6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new mc5(vf5Var, (byte) 5));
        int i7 = eyb.Rg;
        gzb.Q(t7Var, eyb.b0(eyb.t0(i7), 6), null, gzb.M(i7));
        t7Var.setOnClickListener(new jc5(vf5Var, (byte) 11));
        t7Var.O(eyb.t0(i), false);
        t7Var.O(eyb.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, eyb.t0(i));
        vf5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232439);
        t7Var2.setContentDescription(ii6.L0(2131754803));
        gzb.Q(t7Var2, eyb.b0(eyb.t0(i7), 6), null, gzb.M(i7));
        t7Var2.setOnClickListener(new jc5(vf5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, eyb.t0(i));
        vf5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232362);
        t7Var3.setContentDescription(ii6.L0(2131754803));
        gzb.Q(t7Var3, eyb.b0(eyb.t0(i7), 6), null, gzb.M(i7));
        t7Var3.setOnClickListener(new jc5(vf5Var, (byte) 0));
        id5 id5Var = new id5(vf5Var, launchActivity, launchActivity);
        vf5Var.T2 = id5Var;
        ?? view = new View(launchActivity);
        vf5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        vf5Var.V2 = paint2;
        paint2.setColor(-12761513);
        ld5 ld5Var = new ld5(vf5Var, vf5Var.getContext());
        vf5Var.U2 = ld5Var;
        gzb.X(ld5Var, i, vf5Var.H0);
        ld5Var.setTextSize(1, 11.0f);
        ld5Var.setText(ii6.L0(2131743028));
        ld5Var.setMaxLines(1);
        ld5Var.setGravity(17);
        ld5Var.setTypeface(bm.o());
        ld5Var.setPadding(bm.M(8.0f), bm.M(0.0f), bm.M(8.0f), bm.M(0.0f));
        if (!vf5Var.d1()) {
            ld5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(vf5Var.getContext());
        vf5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(id5Var, j3f.l(1.0f, 0, -2));
        linearLayout.addView(ld5Var, j3f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        vf5Var.b.addView((View) view, j3f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        vf5Var.b.addView(linearLayout, j3f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        vf5Var.b.addView(pe5Var, j3f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        vf5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, j3f.o(48, 48));
        linearLayout2.addView(t7Var2, j3f.o(48, 48));
        linearLayout2.addView(t7Var, j3f.o(48, 48));
        vf5Var.b.addView(linearLayout2, j3f.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        vf5Var.V1 = view2;
        view2.setAlpha(0.0f);
        gzb.h(eyb.P5, null, view2);
        vf5Var.b.addView(view2, j3f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            vf5Var.Y1[i8] = new md5(vf5Var, launchActivity);
            vf5Var.Y1[i8].setAdditionalTranslationY(bm.M(10.0f));
            vf5Var.Y1[i8].setTranslationZ(bm.M(5.0f));
            vf5Var.b.addView(vf5Var.Y1[i8], j3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        vf5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        vf5Var.X2.h(l5Var, bm.M(48.0f));
        vf5Var.X2.setShowSubmenuByMove(false);
        int i9 = eyb.Ng;
        gzb.Q(l5Var, eyb.V(eyb.t0(i9), 6, 6), null, gzb.M(i9));
        t7 t7Var4 = vf5Var.X2;
        c8 d = t7Var4.d(1, 0, null, ii6.L0(2131742955), true, true, t7Var4.n0);
        vf5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = vf5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, ii6.L0(2131742908), true, true, t7Var5.n0);
        vf5Var.m3 = d2;
        d2.o(false, true);
        int i10 = eyb.fh;
        d.setCheckColor(i10);
        d.d(eyb.t0(i10), eyb.t0(i10));
        d2.setCheckColor(i10);
        d2.d(eyb.t0(i10), eyb.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(eyb.t0(eyb.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = vf5Var.X2.f(null, ii6.L0(2131742953), 10, true, 2131232440);
        vf5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = vf5Var.X2.f(null, ii6.L0(2131742836), 11, true, 2131232271);
        vf5Var.d3 = f2;
        f2.setItemHeight(56);
        mf6 mf6Var = new mf6(lf6.a());
        vf5Var.f3 = mf6Var;
        c8 f3 = vf5Var.X2.f(mf6Var, ii6.L0(2131744872), 14, false, 0);
        vf5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232370);
        f3.setSubtext(ii6.L0(lf6.a() ? 2131744870 : 2131744871));
        f3.getRightIcon().setBackground(eyb.b0(eyb.t0(i9), 1));
        int i11 = (ii6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = ii6.a0;
        rightIcon.setLayoutParams(j3f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(hp2.f(0.3f, eyb.t0(eyb.Pg), -16777216));
        boolean z3 = ii6.a0;
        FrameLayout.LayoutParams d3 = j3f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = ii6.a0 ? bm.M(60.0f) : 0;
                layoutParams.rightMargin = ii6.a0 ? 0 : bm.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        vf5Var.e3.getRightIcon().setContentDescription(ii6.L0(2131744843));
        vf5Var.e3.getRightIcon().setOnClickListener(new jc5(vf5Var, (byte) 1));
        TextView b = vf5Var.X2.b(hp2.f(0.3f, eyb.t0(eyb.Pg), -16777216));
        vf5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = vf5Var.X2.f(vf5Var.S2, ii6.L0(bf2.W(vf5Var.O2) ? 2131743039 : 2131742938), 6, true, 2131232126);
        vf5Var.b3 = f4;
        c8 f5 = vf5Var.X2.f(vf5Var.S2, ii6.L0(2131742939), 7, false, 2131232286);
        vf5Var.i3 = f5;
        c8 e = vf5Var.X2.e(3, 2131232213, ii6.L0(2131742891));
        vf5Var.a3 = e;
        rf5 rf5Var = new rf5();
        vf5Var.S2 = rf5Var;
        c8 e2 = vf5Var.X2.e(9, 2131232362, ii6.L0(2131742990));
        vf5Var.k3 = e2;
        c8 f6 = vf5Var.X2.f(rf5Var, ii6.L0(2131742902), 5, true, 0);
        vf5Var.j3 = f6;
        rf5Var.g = f6.getImageView();
        c8 e3 = vf5Var.X2.e(12, 2131231903, ii6.L0(2131743038));
        vf5Var.o3 = e3;
        c8 e4 = vf5Var.X2.e(13, 2131230781, ii6.L0(2131743040));
        vf5Var.p3 = e4;
        c8 e5 = vf5Var.X2.e(4, 2131232097, ii6.L0(vf5Var.b1() ? 2131742933 : bf2.W(vf5Var.O2) ? 2131743035 : 2131742934));
        vf5Var.n3 = e5;
        vf5Var.X2.setPopupItemsSelectorColor(eyb.t0(eyb.Ng));
        vf5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = eyb.Qg;
        e3.d(eyb.t0(i13), eyb.t0(i13));
        e4.d(eyb.t0(i13), eyb.t0(i13));
        vf5Var.c3.d(eyb.t0(i13), eyb.t0(i13));
        vf5Var.d3.d(eyb.t0(i13), eyb.t0(i13));
        u1(vf5Var.e3, eyb.t0(i13));
        int i14 = eyb.eh;
        e5.d(eyb.t0(i14), eyb.t0(i14));
        e.d(eyb.t0(i13), eyb.t0(i13));
        f4.d(eyb.t0(i13), eyb.t0(i13));
        f5.d(eyb.t0(i13), eyb.t0(i13));
        f6.d(eyb.t0(i13), eyb.t0(i13));
        e2.d(eyb.t0(i13), eyb.t0(i13));
        if (vf5Var.P2 != null) {
            vf5Var.Y0();
        }
        if (vf5Var.b1()) {
            vf5Var.e2 = new jf5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            vf5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        vf5Var.I1(false);
        vf5Var.D1.getTitleTextView().setOnClickListener(new jc5(vf5Var, (byte) 2));
        nd5 nd5Var = new nd5(vf5Var, launchActivity);
        vf5Var.a4 = nd5Var;
        od5 od5Var = new od5(vf5Var);
        vf5Var.z4 = od5Var;
        nd5Var.setClipToPadding(false);
        od5Var.C = false;
        od5Var.o = f73.f;
        od5Var.d = (short) 350;
        od5Var.c = (short) 350;
        od5Var.e = (short) 350;
        nd5Var.setItemAnimator(od5Var);
        nd5Var.setOnScrollListener(new pd5(vf5Var));
        nd5Var.setClipChildren(false);
        ob6 ob6Var = new ob6();
        ob6Var.i1(0);
        nd5Var.setLayoutManager(ob6Var);
        bg5 bg5Var = new bg5(ze2Var, vf5Var.a, vf5Var);
        vf5Var.d4 = bg5Var;
        nd5Var.setAdapter(bg5Var);
        bg5Var.F(nd5Var, false);
        nd5Var.setOnItemClickListener(new sf9(vf5Var) {
            public final vf5 b;

            {
                this.b = vf5Var;
            }

            @Override
            public final void c(int i62, View view5) {
                byte b2 = r2;
                vf5 vf5Var2 = this.b;
                switch (b2) {
                    case 0:
                        ag5 ag5Var = (ag5) view5;
                        if (ag5Var.getVideoParticipant() == null) {
                            vf5Var2.Q0(new af2(ag5Var.getParticipant(), false));
                            return;
                        } else {
                            vf5Var2.Q0(ag5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        cg5 cg5Var = (cg5) view5;
                        if (cg5Var.getParticipant() != null) {
                            vf5Var2.Q0(cg5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        nd5Var.setOnItemLongClickListener(new mc5(vf5Var, (byte) 0));
        nd5Var.setVisibility(8);
        nd5Var.i(new Object());
        rd5 rd5Var = new rd5(vf5Var, launchActivity, vf5Var.F1, nd5Var, vf5Var.N3, vf5Var.P2, this);
        vf5Var.P3 = rd5Var;
        rd5Var.setClipChildren(false);
        bg5Var.E(vf5Var.N3, rd5Var);
        if (vf5Var.b4 != null) {
            vf5Var.c4.G(vf5Var.N3, rd5Var);
        }
        sd5 sd5Var = new sd5(vf5Var, launchActivity);
        vf5Var.p4 = sd5Var;
        td5 td5Var = new td5(vf5Var, launchActivity, vf5Var.D1, vf5Var.F1, sd5Var);
        vf5Var.h1 = td5Var;
        td5Var.setImagesLayerNum(Integer.MAX_VALUE);
        td5Var.setInvalidateWithParent(true);
        sd5Var.setProfileGalleryView(td5Var);
        vd5 vd5Var = new vd5(vf5Var, launchActivity);
        vf5Var.o4 = vd5Var;
        vd5Var.setVisibility(8);
        td5Var.setVisibility(0);
        td5Var.b(new wd5(vf5Var));
        xd5 xd5Var = new xd5(vf5Var, launchActivity);
        vf5Var.Q3 = xd5Var;
        vf5Var.b.addView(rd5Var);
        rd5Var.addView(nd5Var, j3f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        vf5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        vf5Var.v4 = view5;
        int[] iArr = vf5Var.y4;
        iArr[0] = vf5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, vf5Var.y4);
        vf5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        vf5Var.b.addView(view5, j3f.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        vf5Var.w4 = view6;
        view6.setBackgroundColor(vf5Var.y4[0]);
        vf5Var.b.addView(view6, j3f.e(-1, 0, 83));
        pg5 pg5Var = new pg5(launchActivity);
        vf5Var.R1 = pg5Var;
        pg5Var.setDelegate(new yd5(vf5Var));
        pg5Var.setClickCellDelegate(new zd5(vf5Var));
        ze2 ze2Var2 = vf5Var.P2;
        if (ze2Var2 != null) {
            pg5Var.I0(vf5Var.j1.a, ze2Var2.h(false));
        }
        vf5Var.b.addView(pg5Var, j3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        of6 of6Var = new of6(launchActivity);
        vf5Var.g3 = of6Var;
        of6Var.setOnContentHeightChanged(new lc5(vf5Var, (byte) 1));
        vf5Var.b.addView(of6Var, j3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        vf5Var.h3 = new lf6(new ae5(vf5Var));
        jo joVar = new jo(launchActivity, false, true, true);
        vf5Var.B1 = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, f73.h);
        joVar.setTypeface(bm.o());
        vf5Var.b.addView(vf5Var.k1);
        be5 be5Var = new be5(vf5Var, launchActivity, vf5Var.A1, LaunchActivity.Q(), vf5Var.H0);
        vf5Var.w1 = be5Var;
        be5Var.K = true;
        be5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(vf5Var.S1)});
        be5Var.getEditText().setLinkTextColor(-11683585);
        be5Var.setHint(ii6.L0(2131743486));
        be5Var.getEditText().addTextChangedListener(new ce5(vf5Var));
        be5Var.v();
        de5 de5Var = new de5(vf5Var, launchActivity);
        vf5Var.v1 = de5Var;
        vf5Var.b.addView(de5Var, j3f.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        vf5Var.u1 = frameLayout;
        frameLayout.addView(be5Var, j3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(joVar, j3f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        joVar.setTranslationY(-bm.M(20.0f));
        vf5Var.b.addView((View) frameLayout, j3f.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        vf5Var.y1 = imageView3;
        int i15 = eyb.c6;
        gzb.R(imageView3, eyb.c0(vf5Var.Q(i15), 1, -1), null, gzb.M(i15), vf5Var.H0);
        int i16 = eyb.Z6;
        ayb aybVar = vf5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.s(imageView3, i16, aybVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new jc5(vf5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        vf5Var.x1 = imageView4;
        gzb.R(imageView4, eyb.c0(vf5Var.Q(i15), 1, -1), null, gzb.M(i15), vf5Var.H0);
        gzb.s(imageView4, eyb.p6, vf5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new jc5(vf5Var, (byte) 4));
        frameLayout.addView(imageView3, j3f.e(48, 48, 85));
        frameLayout.addView(imageView4, j3f.e(48, 48, 85));
        vf5Var.b.addView(xd5Var);
        vd5Var.addView(td5Var, j3f.c(-1.0f, -1));
        vd5Var.addView(sd5Var, j3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        vf5Var.b.addView(vd5Var, j3f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        vf5Var.y0(false);
        vf5Var.E1.f();
        if (r5) {
            vf5Var.c4.I(vf5Var.b4, false);
        }
        vf5Var.y2 = vf5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            vf5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (bf2.T(vf5Var.O2) && (chat2 = vf5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            vf5Var.b.addView(textView, j3f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            py7 py7Var = new py7(launchActivity);
            py7Var.setTextColor(-1);
            py7Var.setSelectorColor(-9598483);
            py7Var.setTextOffset(bm.M(10.0f));
            py7Var.setItemCount(5);
            ?? py7Var2 = new py7(launchActivity);
            py7Var2.setItemCount(5);
            py7Var2.setTextColor(-1);
            py7Var2.setSelectorColor(-9598483);
            py7Var2.setTextOffset(-bm.M(10.0f));
            ?? py7Var3 = new py7(launchActivity);
            py7Var3.setItemCount(5);
            py7Var3.setTextColor(-1);
            py7Var3.setSelectorColor(-9598483);
            py7Var3.setTextOffset(-bm.M(34.0f));
            ie5 ie5Var = new ie5(launchActivity);
            vf5Var.I1 = ie5Var;
            ie5Var.setLines(1);
            ie5Var.setSingleLine(true);
            ie5Var.setEllipsize(TextUtils.TruncateAt.END);
            ie5Var.setGravity(17);
            ie5Var.setTextColor(-1);
            ie5Var.setTypeface(bm.o());
            ie5Var.setTextSize(1, 14.0f);
            vf5Var.b.addView(ie5Var, j3f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            ie5Var.setOnClickListener(new nc5(vf5Var, py7Var, py7Var2, py7Var3, chat, k5Var, inputPeer2, (byte) 0));
            ke5 ke5Var = new ke5(launchActivity2, py7Var, py7Var2, py7Var3);
            vf5Var.G1 = ke5Var;
            ke5Var.setWeightSum(1.0f);
            ke5Var.setOrientation(0);
            vf5Var.b.addView(ke5Var, j3f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            ke5Var.addView(py7Var, j3f.l(0.5f, 0, 270));
            py7Var.setMinValue(0);
            py7Var.setMaxValue(365);
            py7Var.setWrapSelectorWheel(false);
            py7Var.setFormatter(new yn0(currentTimeMillis, calendar, i17, (byte) 1));
            mu muVar = new mu(this, py7Var, (Object) py7Var2, (Object) py7Var3, (byte) 12);
            py7Var.setOnValueChangedListener(muVar);
            py7Var2.setMinValue(0);
            py7Var2.setMaxValue(23);
            ke5Var.addView((View) py7Var2, j3f.l(0.2f, 0, 270));
            py7Var2.setFormatter(new h95((byte) 1));
            py7Var2.setOnValueChangedListener(muVar);
            py7Var3.setMinValue(0);
            py7Var3.setMaxValue(59);
            py7Var3.setValue(0);
            py7Var3.setFormatter(new h95((byte) 2));
            ke5Var.addView((View) py7Var3, j3f.l(0.3f, 0, 270));
            py7Var3.setOnValueChangedListener(muVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            py7Var.setValue(i18 != i19 ? 1 : 0);
            py7Var3.setValue(i20);
            py7Var2.setValue(i21);
            vf5Var = this;
            dk.g(ie5Var, textView, 0L, 604800L, 2, py7Var, py7Var2, py7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        le5 le5Var = new le5(vf5Var, (ViewGroup) vf5Var.getWindow().getDecorView(), vf5Var.b);
        vf5Var.R3 = le5Var;
        le5Var.E = new me5(vf5Var);
        td5Var.setPinchToZoomHelper(le5Var);
        vf5Var.n1.setOnClickListener(new View.OnClickListener(vf5Var) {
            public final vf5 b;

            {
                this.b = vf5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                vf5 vf5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = vf5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            vf5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                vf5Var2.Y1[0].d(1, false);
                                if (vf5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    ne5 ne5Var = new ne5(vf5Var2, launchActivity3, z22);
                                    vf5Var2.p2 = ne5Var;
                                    ne5Var.setBottomPadding(vf5Var2.b.getPaddingBottom());
                                    vf5Var2.c.addView(vf5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            vf5Var2.G1(true, false);
                            vf5Var2.F1(false);
                            vf5Var2.P2.B();
                            vf5Var2.y0(true);
                            vf5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        rd5 rd5Var2 = vf5Var2.P3;
                        ex3 ex3Var = rd5Var2.i0;
                        if (rd5Var2.h0) {
                            bm.r(ex3Var);
                        }
                        bm.g3(ex3Var, 3000L);
                        rd5Var2.h0 = true;
                        ze2 ze2Var22 = vf5Var2.P2;
                        if (ze2Var22 != null && !ze2Var22.k()) {
                            vf5Var2.z1();
                            vf5.g1(launchActivity3, new lc5(vf5Var2, (byte) 5), false, false);
                            return;
                        }
                        vf5Var2.dismiss();
                        return;
                }
            }
        });
        vf5Var.E1(false);
        vf5Var.z1();
        vf5Var.F1(false);
        vf5Var.G1(false, false);
        vf5Var.p1(0.0f);
        vf5Var.H1();
        vf5Var.b.addView(new FrameLayout(launchActivity2), j3f.e(-1, 200, 87));
        vf5Var.q1.setOnClickListener(new jc5(vf5Var, (byte) 5));
        vf5Var.E0();
        t9f.a(vf5Var.n1);
        t9f.a(vf5Var.o1);
        t9f.a(vf5Var.l1);
        t9f.a(vf5Var.m1);
        t9f.a(vf5Var.r1);
        t9f.a(vf5Var.p1);
        t9f.a(vf5Var.q1);
        ViewGroup viewGroup2 = vf5Var.b;
        mc5 mc5Var = new mc5(vf5Var, (byte) 1);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(viewGroup2, mc5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        vf5 vf5Var;
        TLRPC.GroupCall groupCall;
        ze2 ze2Var;
        if (o5 == null && d0a.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (ze2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = ze2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !ze2Var.k()) {
                        if (d0a.Q0 == null && launchActivity != null) {
                            d0a d0aVar = new d0a(launchActivity, k5Var, ze2Var, mj7.s1(k5Var.a).M0(Long.valueOf(ze2Var.c)));
                            d0a.Q0 = d0aVar;
                            d0aVar.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = mj7.s1(k5Var.a).M0(Long.valueOf(ze2Var.c));
                    ze2Var.b(true);
                    vf5Var = new vf5(launchActivity, k5Var, ze2Var, M0, null, z, str);
                    o5 = vf5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                ze2 g1 = mj7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    vf5 vf5Var2 = new vf5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = vf5Var2;
                    vf5Var = vf5Var2;
                } else {
                    return;
                }
            }
            vf5Var.X1 = launchActivity2;
            bm.f3(new fp3((byte) 11));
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
                return ii6.M0(2131743057, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return ii6.M0(2131743055, null);
            } else {
                return ii6.M0(2131743054, null);
            }
        }
        return ii6.M0(2131743053, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return ii6.a0(null, null, 2131743051, str);
            }
            return ii6.M0(2131743052, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return ii6.M0(2131743050, null);
            }
            return ii6.M0(2131743049, null);
        } else {
            return ii6.M0(2131743048, null);
        }
    }

    public static String W0() {
        String[] strArr = l04.h[(int) Math.floor(Math.random() * 8.0d)];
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
            ze2 ze2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && bf2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                de deVar = alertDialog$Builder.a;
                if (isConference) {
                    deVar.S = ii6.M0(2131743022, null);
                    deVar.U = ii6.M0(2131743023, null);
                } else if (bf2.W(chat)) {
                    deVar.S = ii6.M0(2131743025, null);
                    deVar.U = ii6.M0(2131743026, null);
                } else {
                    deVar.S = ii6.M0(2131742915, null);
                    deVar.U = ii6.M0(2131742916, null);
                }
                sharedInstance.getAccount();
                dj2[] dj2VarArr = new dj2[1];
                LinearLayout i = qs9.i(context, 1);
                if (!sharedInstance.isConference() || (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator)) {
                    dj2 dj2Var = new dj2(context, 1);
                    dj2VarArr[0] = dj2Var;
                    dj2Var.setBackground(eyb.K0(false));
                    if (z) {
                        dj2VarArr[0].setTextColor(eyb.v0(null, eyb.d5, false));
                    } else {
                        dj2VarArr[0].setTextColor(eyb.v0(null, eyb.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) dj2VarArr[0].getCheckBoxView();
                        int i2 = eyb.ah;
                        int i3 = eyb.Yg;
                        int i4 = eyb.Wg;
                        checkBoxSquare.s = i2;
                        checkBoxSquare.w = i3;
                        checkBoxSquare.x = i4;
                        checkBoxSquare.invalidate();
                    }
                    dj2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        dj2VarArr[0].e(ii6.M0(2131743024, null), "", false, false, false);
                    } else if (bf2.W(chat)) {
                        dj2VarArr[0].e(ii6.M0(2131743027, null), "", false, false, false);
                    } else {
                        dj2VarArr[0].e(ii6.M0(2131742917, null), "", false, false, false);
                    }
                    dj2 dj2Var2 = dj2VarArr[0];
                    if (ii6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (ii6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var2.setPadding(M, 0, M2, 0);
                    i.addView(dj2VarArr[0], j3f.o(-1, -2));
                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(i);
                deVar.J = eyb.Yg;
                alertDialog$Builder.j(ii6.M0(2131742918, null), new fp1(ze2Var, dj2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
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
                    deVar.k(eyb.v0(null, eyb.dh, false));
                }
                deVar.show();
                if (!z) {
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        gzb.X(textView, eyb.eh, null);
                    }
                    deVar.p(eyb.v0(null, eyb.Qg, false));
                    return;
                }
                return;
            }
            l1(ze2Var, false, selfId, runnable);
        }
    }

    public static void l1(ze2 ze2Var, boolean z, long j, Runnable runnable) {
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
                    if (bb7.C1(((af2) arrayList.get(i)).a.peer) == bb7.C1(groupCallParticipant.peer)) {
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
        sv7.e().k(sv7.w2, new Object[0]);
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
        ef5 ef5Var = this.F1;
        int childCount = ef5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ef5Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.A1():void");
    }

    @Override
    public final boolean B() {
        return !this.P3.b;
    }

    public final boolean B0() {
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

    public final void B1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        ze2 ze2Var;
        if (this.h3 != null) {
            int i = 0;
            if (lf6.a() && (ze2Var = this.P2) != null && !ze2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            lf6 lf6Var = this.h3;
            if (z) {
                if (!lf6Var.d) {
                    final lf6 lf6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!lf6Var2.d) {
                        lf6Var2.d = true;
                        final lp3 l0 = DictationAsr.l0(fq3.f(context, i2, j));
                        boolean C = DictationAsr.C();
                        lf6Var2.c = C;
                        if (C) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.H()) {
                                jp3[] a0 = DictationAsr.a0();
                                int length = a0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        jp3 jp3Var = a0[i3];
                                        if (DictationAsr.D(jp3Var) && DictationAsr.L(jp3Var)) {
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
                        if (lf6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        qs9.r(str, sb);
                        DictationAsr.C0((jp3) l0.b, false, new kp3() {
                            @Override
                            public final void a(boolean z3) {
                                lf6 lf6Var3 = lf6.this;
                                lp3 lp3Var = l0;
                                if (!lf6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    lf6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new a86(lf6Var3, lp3Var, (byte) 9), "LiveCaptions");
                                lf6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (lf6Var.d) {
                lf6 lf6Var3 = this.h3;
                if (lf6Var3.d) {
                    lf6Var3.d = false;
                    Thread thread = lf6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        lf6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                of6 of6Var = this.g3;
                of6Var.getClass();
                ArrayList arrayList = new ArrayList(of6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    nf6 nf6Var = (nf6) obj;
                    of6Var.a.remove(nf6Var);
                    of6Var.removeView(nf6Var);
                }
            }
        }
    }

    public final void C0() {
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

    public final void C1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.C1(int, boolean):void");
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.D0():void");
    }

    public final void D1() {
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
        ke5 ke5Var = this.G1;
        if ((ke5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (ke5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            jd5 jd5Var = this.k4;
            bm.r(jd5Var);
            jd5Var.run();
            ze2 ze2Var = this.P2;
            ef5 ef5Var = this.F1;
            if (ze2Var != null && !ze2Var.k()) {
                ef5Var.setVisibility(0);
            } else {
                ef5Var.setVisibility(4);
            }
            boolean W = bf2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(ii6.M0(2131743042, null));
            } else {
                c8Var.setText(ii6.M0(2131742949, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (f73.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            f73 f73Var = f73.f;
            this.L2 = f73Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * f73Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        ke5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        df5 df5Var = this.K1;
        df5Var.setAlpha(f);
        df5Var.setScaleX(interpolation);
        df5Var.setScaleY(interpolation);
        ie5 ie5Var = this.I1;
        ie5Var.setScaleX(f3);
        ie5Var.setScaleY(f3);
        ie5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != ke5Var.getVisibility()) {
            ke5Var.setVisibility(i);
            ie5Var.setVisibility(i);
        }
    }

    @Override
    public final void F() {
        LaunchActivity launchActivity;
        ze2 ze2Var;
        ze2 ze2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        rd5 rd5Var = this.P3;
        if (rd5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((wg5) arrayList2.get(i)).f();
                rd5Var.removeView((View) arrayList2.get(i));
                ((wg5) arrayList2.get(i)).e();
                ((wg5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (rd5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(rd5Var);
            }
        }
        lf6 lf6Var = this.h3;
        if (lf6Var.d) {
            lf6Var.d = false;
            Thread thread = lf6Var.e;
            if (thread != null) {
                thread.interrupt();
                lf6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.F();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (o5 == this) {
            o5 = null;
        }
        p5 = false;
        VoIPService.audioLevelsCallback = null;
        dh5.k(getContext());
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
                N0(launchActivity2, k5Var, null, null, false, null);
            } else {
                sv7.e().a(new ve5(j, launchActivity2, k5Var), sv7.w2);
            }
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
        ee5 ee5Var = this.u1;
        ee5Var.setAlpha(f);
        de5 de5Var = this.v1;
        de5Var.setAlpha(f);
        if (ee5Var.getVisibility() != i) {
            ee5Var.setVisibility(i);
            de5Var.setVisibility(i);
            if (i == 8) {
                be5 be5Var = this.w1;
                if (be5Var.isFocused()) {
                    be5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        wwc wwcVar = this.o1;
        if (wwcVar != null && wwcVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            ed5 ed5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                wwcVar.c(2131232445, -1, 0, 0.3f, true, ii6.M0(2131742991, null), false, z);
                if (!bf2.t0(this.O2) && (!bf2.N(this.O2) || !bf2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                wf5 wf5Var = (wf5) ed5Var.c.get(wwcVar);
                if (wf5Var != null) {
                    wf5Var.d.a(z4, z);
                    wwcVar.setEnabled(z4);
                }
                wwcVar.b(true, false);
                return;
            }
            wf5 wf5Var2 = (wf5) ed5Var.c.get(wwcVar);
            if (wf5Var2 != null) {
                wf5Var2.d.a(true, z);
                wwcVar.setEnabled(true);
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
                wwcVar.c(2131230919, -1, 0, 0.1f, true, ii6.M0(2131743057, null), false, z);
            } else if (z3) {
                wwcVar.c(2131230927, -1, 0, 0.3f, true, ii6.M0(2131742793, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                wwcVar.c(2131230922, -1, 0, 0.1f, true, ii6.M0(2131743055, null), false, z);
            } else {
                wwcVar.c(2131230927, -1, 0, 0.1f, true, ii6.M0(2131742793, null), false, z);
            }
            wwcVar.b(z3, z);
            T0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.P1 != i) {
                this.P1 = i;
                bm.O3(this.Q1, i);
            }
            wwc wwcVar2 = this.m1;
            if (wwcVar2.getVisibility() == 0) {
                wwcVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                wwcVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        kd9 kd9Var = this.z1;
        if (kd9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            kd9Var.setAlpha(f);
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
            kd9 kd9Var2 = this.z1;
            if (!kd9Var2.O0 && f == 1.0f) {
                kd9Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        ed5 ed5Var = this.k1;
        if (z) {
            ed5Var.setTranslationX(0.0f);
            ed5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            ed5Var.setTranslationX(on0Var.e * bm.M(94.0f));
            ed5Var.setTranslationY(0.0f);
            return;
        }
        ed5Var.setTranslationX(0.0f);
        ed5Var.setTranslationY(on0Var.e * bm.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        pe5 pe5Var = this.D1;
        if (pe5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    rd5 rd5Var = this.P3;
                    rd5Var.getClass();
                    if (rd5Var.x.get(bb7.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long C1 = bb7.C1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = mj7.s1(i4).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = mj7.s1(i4).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(tlc.k(user, true), new fic(bm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new fic(bm.o()), 0);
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
                String J0 = ii6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                pe5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            wva subtitleTextView = pe5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(ii6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                pe5Var.invalidate();
                float f3 = 0.0f;
                pe5Var.getSubtitleTextView().setPivotX(0.0f);
                pe5Var.getSubtitleTextView().setPivotY(pe5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = pe5Var.getSubtitleTextView().animate();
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
                bm.U3(pe5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        nd5 nd5Var = this.a4;
        if (z) {
            nd5Var.setTranslationX(0.0f);
            nd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            nd5Var.setTranslationX(on0Var.e * bm.M(94.0f));
            nd5Var.setTranslationY(0.0f);
            return;
        }
        nd5Var.setTranslationX(0.0f);
        nd5Var.setTranslationY(on0Var.e * bm.M(94.0f));
    }

    public final void I1(boolean z) {
        ze2 ze2Var = this.P2;
        id5 id5Var = this.T2;
        if (ze2Var == null) {
            if (bf2.W(this.O2)) {
                id5Var.b(ii6.M0(2131743016, null), z);
                return;
            } else {
                id5Var.b(ii6.M0(2131742895, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ze2Var.b.title);
        pe5 pe5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(pe5Var.getTitle())) {
                ze2 ze2Var2 = this.P2;
                pe5 pe5Var2 = this.D1;
                if (z) {
                    pe5Var2.R(ze2Var2.b.title, true, 180L, null);
                    pe5Var.getTitleTextView().setOnClickListener(new jc5(this, (byte) 7));
                } else {
                    pe5Var2.setTitle(ze2Var2.b.title);
                }
                id5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(pe5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                pe5 pe5Var3 = this.D1;
                if (z) {
                    pe5Var3.R(chat2.title, true, 180L, null);
                    pe5Var.getTitleTextView().setOnClickListener(new jc5(this, (byte) 8));
                } else {
                    pe5Var3.setTitle(chat2.title);
                }
                if (bf2.W(this.O2)) {
                    if (d1()) {
                        id5Var.b(this.O2.title, z);
                    } else {
                        id5Var.b(ii6.M0(2131743001, null), z);
                    }
                } else {
                    id5Var.b(ii6.M0(2131742860, null), z);
                }
            } else if (this.O2 == null) {
                pe5Var.setTitle(ii6.M0(2131751782, null));
                id5Var.b(ii6.M0(2131751782, null), z);
            }
        }
        wva titleTextView = pe5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new sf5(titleTextView));
                TextView textView = id5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new sf5(textView), (Drawable) null);
                TextView nextTextView = id5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new sf5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            id5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            id5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        xdd xddVar = this.s3;
        float f2 = -((xddVar.d() - this.b.getPaddingBottom()) + f + (bm.M(68.0f) * this.l5.e) + bm.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * bm.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * bm.M(94.0f)) - (bm.M(104.0f) * this.P3.c)) - bm.M(91.0f);
        }
        float U1 = bm.U1(M, f2, xddVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + U1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - bm.M(250.0f));
        of6 of6Var = this.g3;
        if (of6Var != null) {
            i = of6Var.getContentHeight();
            of6Var.setTranslationY(U1);
        } else {
            i = 0;
        }
        float f3 = i;
        pg5 pg5Var = this.R1;
        pg5Var.setTranslationY(U1 - f3);
        pg5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void J1() {
        float f;
        i31 i31Var;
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
            pe5 pe5Var = this.D1;
            frameLayout.setTranslationY(bm.U1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + bm.M(10.0f), pe5Var.getY() + (-this.E.getTop()) + pe5Var.getHeight(), f));
            e41 e41Var = e41.x;
            if (e41Var != null && (i31Var = e41Var.e) != null && i31Var.getParent() != null && i31Var.getParent().getParent() == this.E) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                i31Var.setTop(z);
            }
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * bm.M(64.0f)));
        }
    }

    public final void L0() {
        boolean z;
        float f = this.l5.e;
        float U1 = bm.U1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(U1);
        imageView.setScaleY(bm.U1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float U12 = bm.U1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(U12);
        imageView2.setScaleY(bm.U1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void M0() {
        wg5 wg5Var = this.K4;
        if (wg5Var != null) {
            wg5Var.a.setRoundCorners(bm.M(8.0f));
            wg5 wg5Var2 = this.K4;
            wg5Var2.h = false;
            wg5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        ki5 ki5Var = this.I4;
        if (ki5Var != null && !this.M4 && ki5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        ki5 ki5Var2 = this.I4;
        if (ki5Var2 != null) {
            ki5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        ag5 ag5Var = this.L4;
        if (ag5Var != null) {
            ag5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = eyb.th;
            iArr[0] = eyb.v0(null, i2, false);
            iArr[1] = bm.T0(this.J3, 1.0f, eyb.v0(null, eyb.uh, false), eyb.v0(null, eyb.ih, false));
            iArr[2] = bm.T0(this.J3, 1.0f, eyb.v0(null, eyb.Tg, false), eyb.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = eyb.v0(null, eyb.sh, false);
            iArr[1] = bm.T0(this.J3, 1.0f, eyb.v0(null, eyb.hh, false), eyb.v0(null, eyb.ih, false));
            iArr[2] = eyb.v0(null, eyb.gh, false);
        } else if (i == 1) {
            iArr[0] = eyb.v0(null, eyb.ph, false);
            iArr[1] = bm.T0(this.J3, 1.0f, eyb.v0(null, eyb.kh, false), eyb.v0(null, eyb.lh, false));
            iArr[2] = eyb.v0(null, eyb.jh, false);
        } else if (c1(i)) {
            iArr[0] = eyb.v0(null, eyb.Th, false);
            iArr[1] = eyb.v0(null, eyb.Uh, false);
            iArr[2] = eyb.v0(null, eyb.Vh, false);
        } else {
            int i3 = eyb.th;
            iArr[0] = eyb.v0(null, i3, false);
            iArr[1] = bm.T0(this.J3, 1.0f, eyb.v0(null, eyb.vh, false), eyb.v0(null, eyb.wh, false));
            iArr[2] = bm.T0(this.J3, 1.0f, eyb.v0(null, eyb.Tg, false), eyb.v0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = hp2.f(0.5f, eyb.v0(null, eyb.Rh, false), eyb.v0(null, eyb.Th, false));
        } else if (i == 1) {
            iArr[3] = hp2.f(0.75f, eyb.v0(null, eyb.kh, false), hp2.f(0.5f, eyb.v0(null, eyb.oh, false), eyb.v0(null, eyb.qh, false)));
        } else {
            iArr[3] = hp2.f(0.5f, eyb.v0(null, eyb.sh, false), eyb.v0(null, eyb.rh, false));
        }
    }

    public final void Q0(af2 af2Var) {
        af2 af2Var2;
        if (af2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            rd5 rd5Var = this.P3;
            if (rd5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            ef5 ef5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    ef5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                di5 di5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (af2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        wg5 wg5Var = (wg5) arrayList3.get(i2);
                        cg5 cg5Var = wg5Var.c;
                        if (cg5Var != null) {
                            cg5Var.setRenderer(null);
                            ag5 ag5Var = wg5Var.d;
                            if (ag5Var != null) {
                                ag5Var.setRenderer(null);
                            }
                            cg5 cg5Var2 = wg5Var.e;
                            if (cg5Var2 != null) {
                                cg5Var2.setRenderer(null);
                            }
                            arrayList.add(wg5Var.x);
                            wg5Var.b(false);
                            wg5Var.animate().alpha(0.0f).setListener(new oe5(this, wg5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    di5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        wg5 wg5Var2 = (wg5) arrayList3.get(i3);
                        if (wg5Var2.e != null && ((af2Var2 = wg5Var2.x) == null || !af2Var2.equals(af2Var))) {
                            arrayList.add(wg5Var2.x);
                            wg5Var2.b(false);
                            ag5 ag5Var2 = wg5Var2.d;
                            if (ag5Var2 != null) {
                                ag5Var2.setRenderer(null);
                            }
                            cg5 cg5Var3 = wg5Var2.c;
                            if (cg5Var3 != null) {
                                cg5Var3.setRenderer(null);
                            }
                            wg5Var2.animate().alpha(0.0f).setListener(new oe5(this, wg5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    di5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        bm.f3(new si4(this, arrayList, (byte) 24));
                    }
                }
                ViewTreeObserver viewTreeObserver = ef5Var.getViewTreeObserver();
                oq1 oq1Var = new oq1(this, af2Var, !rd5Var.b);
                this.e4 = oq1Var;
                viewTreeObserver.addOnPreDrawListener(oq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                ef5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (af2Var != null) {
                nd5 nd5Var = this.a4;
                if (nd5Var.getVisibility() != 0) {
                    nd5Var.setVisibility(0);
                    bg5 bg5Var = this.d4;
                    bg5Var.G(nd5Var, false);
                    this.h2 = true;
                    if (!rd5Var.b) {
                        ArrayList arrayList4 = bg5Var.e;
                        ob6 ob6Var = (ob6) nd5Var.getLayoutManager();
                        if (ob6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((af2) arrayList4.get(i)).equals(af2Var)) {
                                    ob6Var.g1(i, bm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = ef5Var.getViewTreeObserver();
                    z zVar = new z(this, af2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                rd5Var.h(af2Var);
                bm.Y3(nd5Var);
            } else if (ef5Var.getVisibility() != 0) {
                ef5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = ef5Var.getViewTreeObserver();
                te5 te5Var = new te5(this, (byte) 0);
                this.e4 = te5Var;
                viewTreeObserver3.addOnPreDrawListener(te5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = ef5Var.getViewTreeObserver();
                te5 te5Var2 = new te5(this, (byte) 1);
                this.e4 = te5Var2;
                viewTreeObserver4.addOnPreDrawListener(te5Var2);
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
        TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !bf2.t0(M0)) {
            TLRPC.ChatFull N0 = mj7.s1(i2).N0(U0());
            String K = bf2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = e37.o(mj7.s1(i2).P2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = mj7.l1(this.O2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ik1(this, N0, z, (byte) 4));
                return;
            }
            j1(null, str, true, z);
        } else if (this.P2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                ze2 ze2Var = this.P2;
                exportgroupcallinvite.call = ze2Var.h(ze2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new rc5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            rd5 rd5Var = this.P3;
            if (rd5Var.b) {
                return rd5Var.getUndoView();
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
            ze2 ze2Var = this.P2;
            if (ze2Var == null) {
                ze2 ze2Var2 = sharedInstance.groupCall;
                this.P2 = ze2Var2;
                this.d4.c = ze2Var2;
                this.P3.setGroupCall(ze2Var2);
                ze2Var = this.P2;
                this.c4.c = ze2Var;
            }
            pg5 pg5Var = this.R1;
            if (pg5Var != null) {
                pg5Var.I0(this.j1.a, ze2Var.h(false));
            }
            this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            df5 df5Var = this.K1;
            if (df5Var != null && df5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, eyb.v0(null, eyb.mh, false), 0.3f, false, ii6.M0(2131742918, null), false, true);
                F1(true);
                if (bf2.W(this.O2)) {
                    i = 2131743035;
                } else {
                    i = 2131742934;
                }
                this.n3.setText(ii6.M0(i, null));
                ef5 ef5Var = this.F1;
                ef5Var.setVisibility(0);
                t7 t7Var = this.Y2;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ef5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ef5Var, View.TRANSLATION_Y, bm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(df5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(df5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(df5Var, property, 0.0f);
                wva wvaVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(wvaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(wvaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(wvaVar, property, 0.0f);
                wva wvaVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(wvaVar2, property2, 0.0f), ObjectAnimator.ofFloat(wvaVar2, property3, 0.0f), ObjectAnimator.ofFloat(wvaVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(f73.g);
                animatorSet.addListener(new ue5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = mj7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                de[] deVarArr = {new de(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                ze2 ze2Var = this.P2;
                invitetogroupcall.call = ze2Var.h(ze2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new vc5(this, j, deVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    bm.g3(new wc5(this, deVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean a1() {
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

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            return true;
        }
        return false;
    }

    public final boolean d1() {
        ze2 ze2Var = this.P2;
        if (ze2Var != null && ze2Var.b.rtmp_stream) {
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
        int i7 = sv7.x2;
        ef5 ef5Var = this.F1;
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
                        cg4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    bm.g3(new lc5(this, (byte) 3), 3000L);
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
                int childCount = ef5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = ef5Var.getChildAt(i10);
                    if (childAt instanceof ki5) {
                        ((ki5) childAt).a(true, false);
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
                                ArrayList arrayList = mj7.s1(k5Var.a).y;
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
                            if (si3.D(longValue)) {
                                TLRPC.User X1 = mj7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || tlc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = mj7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !bf2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == sv7.z2) {
            rd5 rd5Var = this.P3;
            if (rd5Var.b && this.P2 != null) {
                boolean c = rd5Var.c();
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && rd5Var.b && (af2Var = rd5Var.e) != null && ze2Var3.d.f(bb7.C1(af2Var.a.peer)) == null) {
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
                        if (this.P2.P.g(bb7.C1(af2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = af2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && rd5Var.d != bb7.C1(groupCallParticipant3.peer)) {
                                af2Var2 = af2Var3;
                            }
                        }
                        i8++;
                    }
                    if (af2Var2 != null) {
                        Q0(af2Var2);
                    }
                }
            }
            rd5Var.setVisibleParticipant(true);
            H1();
        } else if (i == sv7.S4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == sv7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (bf2.W(this.O2)) {
                        M0 = ii6.M0(2131743006, null);
                    } else {
                        M0 = ii6.M0(2131742873, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = o40.l(new StringBuilder(ii6.M0(2131751064, null)), "\n", str);
                } else if (bf2.W(this.O2)) {
                    M0 = ii6.M0(2131743032, null);
                } else {
                    M0 = ii6.M0(2131742924, null);
                }
                AlertDialog$Builder K = dk.K(getContext(), ii6.M0(2131742860, null), M0);
                K.i(new qc5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        } else if (i == sv7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == sv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = bb7.C1(this.q2);
            ze2 ze2Var4 = this.P2;
            if (ze2Var4 != null && chatFull.id == (-C1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ze2Var4.d.f(C1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                bm.Y3(ef5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt2 = this.q4.getChildAt(i8);
                        if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            c8 c8Var = (c8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743060;
                            } else {
                                i5 = 2131742970;
                            }
                            String M03 = ii6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232053;
                            } else {
                                i6 = 2131232195;
                            }
                            c8Var.k(M03, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == sv7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == sv7.C2) {
            int childCount2 = ef5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                fh9 I = ef5Var.I(ef5Var.getChildAt(i8));
                if (I != null) {
                    View view = I.a;
                    if (view instanceof ki5) {
                        ki5 ki5Var = (ki5) view;
                        if (ki5Var.getParticipant() != null) {
                            ki5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == sv7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = bb7.C1(this.q2);
            if (this.P2 != null && C12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                bm.Y3(ef5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt3 = this.q4.getChildAt(i8);
                        if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            c8 c8Var2 = (c8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743061;
                            } else {
                                i3 = 2131742971;
                            }
                            String M04 = ii6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232053;
                            } else {
                                i4 = 2131232195;
                            }
                            c8Var2.k(M04, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == sv7.l0) {
            y0(true);
            bm.Y3(ef5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = mj7.w5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            bm.Y3(ef5Var);
        } else if (i == sv7.A2) {
            ne5 ne5Var = this.p2;
            if (ne5Var != null) {
                ne5Var.a(true, true);
            }
            z1();
        } else if (i == sv7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            jf5 jf5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            jf5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        ck5 ck5Var = this.u3;
        if (ck5Var != null) {
            ck5Var.dismiss();
        }
        this.h2 = true;
        sv7.e().k(sv7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        sv7.f(i).n(this, sv7.O0);
        sv7.f(i2).n(this, sv7.x2);
        sv7.f(i2).n(this, sv7.V);
        sv7.f(i2).n(this, sv7.w1);
        sv7.f(i2).n(this, sv7.C2);
        sv7.f(i2).n(this, sv7.G0);
        sv7.f(i2).n(this, sv7.l0);
        sv7.f(i2).n(this, 2);
        sv7.f(i2).n(this, sv7.A2);
        sv7.f(i2).n(this, sv7.z2);
        sv7.f(i2).n(this, sv7.V3);
        sv7.e().n(this, sv7.S4);
        sv7.e().n(this, sv7.E2);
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

    public final void e1(LaunchActivity launchActivity, ze2 ze2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ye2 ye2Var;
        if (view instanceof cg5) {
            Q0(((cg5) view).getParticipant());
        } else if (view instanceof ki5) {
            v1((ki5) view);
        } else {
            boolean z2 = view instanceof dg5;
            Collection collection = null;
            qf5 qf5Var = this.E1;
            if (z2) {
                dg5 dg5Var = (dg5) view;
                if (dg5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - qf5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - qf5Var.n);
                        } else {
                            int i3 = i - qf5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - qf5Var.s);
                            } else {
                                int i4 = i - qf5Var.f;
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
                                    t06 I = t06.I(this.c, this.H0, dg5Var);
                                    I.l(2131232139, ii6.M0(2131749181, null), new Runnable(this) {
                                        public final vf5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ye2 ye2Var2 = ye2Var;
                                            final vf5 vf5Var = this.b;
                                            vf5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(vf5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            vf5 vf5Var2 = vf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        mj7.s1(vf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        vf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        mj7.s1(vf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        vf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ze2 ze2Var2 = vf5Var.P2;
                                                    if (ze2Var2 != null) {
                                                        ye2Var2.b = false;
                                                        ze2Var2.k.put(l2, ye2Var2);
                                                        vf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(vf5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            vf5 vf5Var2 = vf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        mj7.s1(vf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        vf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        mj7.s1(vf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        vf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                                    mj7.s1(vf5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ze2 ze2Var3 = vf5Var.P2;
                                                    if (ze2Var3 != null) {
                                                        ze2Var3.j.remove(l2);
                                                        vf5Var.P2.n.remove(l2);
                                                        vf5Var.P2.k.remove(l2);
                                                        vf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ye2Var.a());
                                    I.b(2131232338, ii6.M0(2131749192, null), new Runnable(this) {
                                        public final vf5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ye2 ye2Var2 = ye2Var;
                                            final vf5 vf5Var = this.b;
                                            vf5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(vf5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            vf5 vf5Var2 = vf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        mj7.s1(vf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        vf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        mj7.s1(vf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        vf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ze2 ze2Var2 = vf5Var.P2;
                                                    if (ze2Var2 != null) {
                                                        ye2Var2.b = false;
                                                        ze2Var2.k.put(l2, ye2Var2);
                                                        vf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(vf5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            vf5 vf5Var2 = vf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        mj7.s1(vf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        vf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        mj7.s1(vf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        vf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                                    mj7.s1(vf5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ze2 ze2Var3 = vf5Var.P2;
                                                    if (ze2Var3 != null) {
                                                        ze2Var3.j.remove(l2);
                                                        vf5Var.P2.n.remove(l2);
                                                        vf5Var.P2.k.remove(l2);
                                                        vf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(eyb.Z(bm.M(8.0f), bm.M(8.0f), this.s2.getColor()));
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
                    bundle.putLong("user_id", dg5Var.getUser().id);
                    if (dg5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == qf5Var.x) {
                if (bf2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && bf2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = mj7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    ze2 ze2Var2 = this.P2;
                    ck5 ck5Var = new ck5(context, i5, chat2, N0, ze2Var2.d, ze2Var2.n);
                    this.u3 = ck5Var;
                    ck5Var.setOnDismissListener(new qc5(this, (byte) 3));
                    ck5 ck5Var2 = this.u3;
                    ck5Var2.W1 = new ad5(this);
                    ck5Var2.show();
                }
            } else if (i == qf5Var.y) {
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && ze2Var3.b != null) {
                    amc amcVar = new amc(launchActivity, this.a, new r83());
                    ze2 ze2Var4 = this.P2;
                    if (ze2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(ze2Var4.e).map(new h10((byte) 8)).collect(Collectors.toSet());
                    }
                    amcVar.o2.addAll(collection);
                    amcVar.a1(false, true);
                    amcVar.n2 = new lc5(this, (byte) 9);
                    amcVar.a1(false, true);
                    amcVar.p2 = new xg2(this, ze2Var, (byte) 24);
                    amcVar.show();
                }
            } else if (i == qf5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        sv7.e().k(sv7.G2, new Object[0]);
        dh5.k(getContext());
        return false;
    }

    public final void f1(vy0 vy0Var, de deVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.m2) {
            e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof gw1) {
                boolean ba = ((gw1) eVar).ba();
                this.m2 = true;
                this.n2 = true;
                fh fhVar = new fh(vy0Var, editTextBoldCursor, z, deVar, (byte) 19);
                if (ba) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.g3(fhVar, j);
                return;
            }
            this.m2 = true;
            this.n2 = true;
            if (vy0Var != null) {
                vy0Var.r0(true);
            } else if (deVar != null) {
                deVar.l(true);
            }
            if (z) {
                bm.g3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((wg5) arrayList.get(i)).j(false);
        }
        cf5 cf5Var = this.A1;
        r6d r6dVar = cf5Var.w;
        if (r6dVar != null) {
            r6dVar.b(false);
        }
        cf5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        nd5 nd5Var = this.a4;
        if (nd5Var.getVisibility() == 0) {
            this.d4.G(nd5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((wg5) arrayList.get(i)).j(true);
        }
        cf5 cf5Var = this.A1;
        r6d r6dVar = cf5Var.w;
        if (r6dVar != null) {
            r6dVar.b(true);
        }
        cf5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void k1() {
        ze2 ze2Var = this.P2;
        if (ze2Var != null && ze2Var.b != null) {
            de deVar = new de(3, null, getContext());
            deVar.r(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.P2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new oo0(this, deVar, exportgroupcallinvite, (byte) 29));
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(eyb.v0(null, eyb.xh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = eyb.Qg;
                t7Var.O(eyb.v0(null, i, false), false);
                t7Var.O(eyb.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(eyb.v0(null, eyb.Ng, false));
            }
            int v0 = eyb.v0(null, eyb.Qg, false);
            u1(this.o3, v0);
            u1(this.p3, v0);
            u1(this.c3, v0);
            u1(this.d3, v0);
            u1(this.e3, v0);
            u1(this.n3, eyb.v0(null, eyb.eh, false));
            u1(this.a3, v0);
            u1(this.b3, v0);
            u1(this.i3, v0);
            u1(this.j3, v0);
            u1(this.k3, v0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void m1(org.telegram.tgnet.TLRPC.GroupCallParticipant r32, final long r33, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.m1(org.telegram.tgnet.TLRPC$GroupCallParticipant, long, int):void");
    }

    public final void n1(boolean r18, defpackage.ki5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.n1(boolean, ki5):void");
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.w1.setText("");
        ze2 ze2Var = this.P2;
        if (ze2Var != null && ze2Var.b != null && (h = ze2Var.h(ze2Var.a)) != null) {
            ze2 ze2Var2 = this.P2;
            long j2 = ze2Var2.b.id;
            TLRPC.Peer peer = ze2Var2.J;
            if (peer != null) {
                j = si3.n(peer);
            } else {
                j = glc.h(this.a).n;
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
        ef5 ef5Var = this.F1;
        if (ef5Var.getVisibility() == 0) {
            bm.Y3(ef5Var);
        }
        nd5 nd5Var = this.a4;
        if (nd5Var.getVisibility() == 0) {
            bm.Y3(nd5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((wg5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        ne5 ne5Var = this.p2;
        if (ne5Var != null) {
            ne5Var.a(false, false);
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
            ((wg5) arrayList.get(i)).j(true);
        }
        ne5 ne5Var = this.p2;
        if (ne5Var != null && VoIPService.getSharedInstance() != null) {
            ne5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        rd5 rd5Var = this.P3;
        if (rd5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = rd5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = eyb.Sg;
        int v0 = eyb.v0(null, i3, false);
        int i4 = eyb.Pg;
        int T0 = bm.T0(f, 1.0f, v0, eyb.v0(null, i4, false));
        this.K3 = T0;
        this.C1.setBackgroundColor(T0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = bm.T0(max, 1.0f, eyb.v0(null, i3, false), eyb.v0(null, i4, false));
        int T02 = bm.T0(f, 1.0f, eyb.v0(null, eyb.Tg, false), eyb.v0(null, eyb.ch, false));
        jf5 jf5Var = this.e2;
        if (jf5Var != null) {
            jf5Var.j = T02;
            wb wbVar = jf5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.s2.setColor(T02);
        this.t1.setColor(T02);
        this.u1.invalidate();
        ef5 ef5Var = this.F1;
        ef5Var.setGlowColor(T02);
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
        int T03 = bm.T0(f, 1.0f, eyb.v0(null, eyb.mh, false), eyb.v0(null, eyb.nh, false));
        this.p1.a(T03, T03);
        int T04 = bm.T0(f, 1.0f, eyb.v0(null, eyb.Ug, false), eyb.v0(null, eyb.Xg, false));
        int T05 = bm.T0(f, 1.0f, eyb.v0(null, eyb.Vg, false), eyb.v0(null, eyb.ah, false));
        int u0 = eyb.u0(eyb.xi, this.H0);
        int childCount = ef5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = ef5Var.getChildAt(i6);
            if (childAt instanceof ei5) {
                ei5 ei5Var = (ei5) childAt;
                if (b1()) {
                    ei5Var.a(u0, u0);
                } else {
                    ei5Var.a(T05, T04);
                }
            } else {
                boolean z = childAt instanceof ki5;
                pe5 pe5Var = this.D1;
                if (z) {
                    ki5 ki5Var = (ki5) childAt;
                    if (pe5Var.getTag() != null) {
                        i2 = eyb.ah;
                    } else {
                        i2 = eyb.Vg;
                    }
                    ki5Var.f(i2, T05);
                } else if (childAt instanceof dg5) {
                    dg5 dg5Var = (dg5) childAt;
                    if (pe5Var.getTag() != null) {
                        i = eyb.ah;
                    } else {
                        i = eyb.Vg;
                    }
                    dg5Var.a(i, T05);
                }
            }
        }
        this.b.invalidate();
        ef5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ze2 ze2Var = this.P2;
        togglegroupcallsettings.call = ze2Var.h(ze2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        tr3 tr3Var = Utilities.d;
        Objects.requireNonNull(tr3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(tr3Var, (byte) 0), new sc5(this, (byte) 0));
    }

    public final void r1(float f) {
        ef5 ef5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        fh9 M;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        ze2 ze2Var = this.P2;
        if (ze2Var != null && (ef5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(bb7.C1(this.q2))) != null) {
            rd5 rd5Var = this.P3;
            if (!rd5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (M = ef5Var.M(indexOf + this.E1.d)) != null) {
                    View view = M.a;
                    if (view instanceof ki5) {
                        ((ki5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    nd5 nd5Var = this.a4;
                    if (i >= nd5Var.getChildCount()) {
                        break;
                    }
                    ag5 ag5Var = (ag5) nd5Var.getChildAt(i);
                    if (bb7.C1(ag5Var.getParticipant().peer) == bb7.C1(groupCallParticipant.peer)) {
                        ag5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            rd5Var.i(groupCallParticipant, f * 15.0f);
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
        ef5 ef5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) ef5Var.getLayoutParams()).topMargin));
        float M2 = f - bm.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        rd5 rd5Var = this.P3;
        ld5 ld5Var = this.U2;
        id5 id5Var = this.T2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.r0) / (a.getCurrentActionBarHeight() + ((M - this.r0) - bm.M(14.0f))));
            if (bm.R1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (bm.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float i3 = ds1.i(min, 0.1f, 1.2f, 1.0f);
            id5Var.setScaleX(Math.max(0.9f, i3));
            id5Var.setScaleY(Math.max(0.9f, i3));
            float f3 = 1.0f - (min * 1.2f);
            id5Var.setAlpha((1.0f - rd5Var.c) * Math.max(0.0f, f3));
            ld5Var.setScaleX(Math.max(0.9f, i3));
            ld5Var.setScaleY(Math.max(0.9f, i3));
            ld5Var.setAlpha((1.0f - rd5Var.c) * Math.max(0.0f, f3));
        } else {
            id5Var.setScaleX(1.0f);
            id5Var.setScaleY(1.0f);
            id5Var.setAlpha(1.0f - rd5Var.c);
            ld5Var.setScaleX(1.0f);
            ld5Var.setScaleY(1.0f);
            ld5Var.setAlpha(1.0f - rd5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        ke5 ke5Var = this.G1;
        if (ke5Var != null) {
            ke5Var.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            ed5 ed5Var = this.k1;
            ed5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            ed5Var.invalidate();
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

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            wm5 wm5Var = new wm5(8, null, getContext(), true);
            this.b2 = wm5Var;
            wm5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, j3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = bf2.W(this.O2);
            wm5 wm5Var2 = this.b2;
            if (W) {
                wm5Var2.setText(ii6.M0(2131743019, null));
            } else {
                wm5Var2.setText(ii6.M0(2131742901, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-bm.m);
        this.b2.c(view);
    }

    public final void x1() {
        ze2 ze2Var = this.P2;
        if (ze2Var != null && ze2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            ze2 ze2Var2 = this.P2;
            togglegroupcallsettings.call = ze2Var2.h(ze2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
            tr3 tr3Var = Utilities.d;
            Objects.requireNonNull(tr3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(tr3Var, (byte) 0), new sc5(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.y0(boolean):void");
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
        ze2 ze2Var = this.P2;
        wwc wwcVar = this.q1;
        wwc wwcVar2 = this.m1;
        wwc wwcVar3 = this.o1;
        wwc wwcVar4 = this.l1;
        wwc wwcVar5 = this.n1;
        wwc wwcVar6 = this.p1;
        wwc wwcVar7 = this.r1;
        boolean z11 = true;
        ed5 ed5Var = this.k1;
        boolean z12 = false;
        if (ze2Var != null && !ze2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(bb7.C1(this.q2));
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
            ed5Var.c(wwcVar7, true, z);
            ed5Var.c(wwcVar6, true, z);
            ed5Var.c(wwcVar5, z8, z);
            ed5Var.c(wwcVar4, z12, z);
            ed5Var.c(wwcVar3, z7, z);
            ed5Var.c(wwcVar2, z9, z);
            ed5Var.c(wwcVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        ed5Var.c(wwcVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        ed5Var.c(wwcVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        ed5Var.c(wwcVar3, z11, z);
        ed5Var.c(wwcVar5, false, z);
        ed5Var.c(wwcVar4, false, z);
        ed5Var.c(wwcVar2, false, z);
        ed5Var.c(wwcVar, false, z);
    }

    public final void z0(cg5 cg5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (cg5Var.getRenderer() == null) {
                    cg5Var.setRenderer(wg5.c(this.N3, this.P3, cg5Var, null, null, cg5Var.getParticipant(), this.P2, this));
                }
            } else if (cg5Var.getRenderer() != null) {
                cg5Var.getRenderer().setPrimaryView(null);
                cg5Var.setRenderer(null);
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
        TLRPC.Chat M02 = mj7.s1(k5Var.a).M0(Long.valueOf(U0()));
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(bb7.C1(this.q2));
        ze2 ze2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (ze2Var4 != null && !ze2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (hoa.E0) {
            i = 2131232271;
        } else {
            i = 2131232270;
        }
        c8Var4.setIcon(i);
        if (hoa.E0) {
            i2 = 2131742834;
        } else {
            i2 = 2131742835;
        }
        c8Var4.setSubtext(ii6.M0(i2, null));
        ze2 ze2Var5 = this.P2;
        if (ze2Var5 != null && !ze2Var5.k() && DictationAsr.Q()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i3);
        boolean a = lf6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744870;
        } else {
            i4 = 2131744871;
        }
        c8Var5.setSubtext(ii6.M0(i4, null));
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
            rf5 rf5Var = this.S2;
            rf5Var.f = z4;
            rf5Var.d = 1.0f;
            rf5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            lc5 lc5Var = this.t3;
            if (z5) {
                if (lc5Var == null) {
                    lc5 lc5Var2 = new lc5(this, (byte) 6);
                    this.t3 = lc5Var2;
                    bm.g3(lc5Var2, 1000L);
                }
                c8Var8.setText(ii6.M0(2131742877, null));
            } else {
                if (lc5Var != null) {
                    bm.r(lc5Var);
                    this.t3 = null;
                }
                c8Var8.setText(ii6.M0(2131742902, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(ii6.M0(2131742988, null), 2131232363, null);
            } else {
                c8Var9.k(ii6.M0(2131742990, null), 2131232362, null);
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
                    c8Var9.k(ii6.M0(2131742988, null), 2131232363, null);
                    c8Var9.setContentDescription(ii6.M0(2131742988, null));
                } else {
                    c8Var9.k(ii6.M0(2131742990, null), 2131232362, null);
                    c8Var9.setContentDescription(ii6.M0(2131742990, null));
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
        if (b1() && ((ze2Var = this.P2) == null || (groupCall = ze2Var.b) == null || !groupCall.creator)) {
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
            long C1 = bb7.C1(this.q2);
            boolean D = si3.D(C1);
            int i7 = k5Var.a;
            if (D) {
                M0 = mj7.s1(i7).X1(Long.valueOf(C1));
            } else {
                M0 = mj7.s1(i7).M0(Long.valueOf(-C1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 != null && !bf2.W(chat3) && d1() && c8Var.getVisibility() == 8) {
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
    public final void E(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
