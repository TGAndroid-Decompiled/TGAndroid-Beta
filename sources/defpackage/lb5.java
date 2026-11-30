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
public final class lb5 extends nx0 implements hq7, VoIPService.StateListener, d94 {
    public static lb5 s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public static boolean w5;
    public final r95 A1;
    public final ArrayList A2;
    public boolean A3;
    public final View A4;
    public final ImageView B1;
    public final ArrayList B2;
    public final Paint B3;
    public GradientDrawable B4;
    public final ImageView C1;
    public int C2;
    public final Paint C3;
    public final int[] C4;
    public w79 D1;
    public final p59 D2;
    public final kb5[] D3;
    public final e95 D4;
    public final sa5 E1;
    public final p59 E2;
    public float E3;
    public boolean E4;
    public final in F1;
    public boolean F2;
    public kb5 F3;
    public boolean F4;
    public final a95 G1;
    public final gk0 G2;
    public kb5 G3;
    public RenderNode G4;
    public final fa5 H1;
    public final gk0 H2;
    public long H3;
    public float H4;
    public final gb5 I1;
    public float I2;
    public float I3;
    public final String[] I4;
    public final ua5 J1;
    public float J2;
    public float J3;
    public ObjectAnimator J4;
    public final aa5 K1;
    public float K2;
    public boolean K3;
    public ObjectAnimator K4;
    public final TextView L1;
    public RadialGradient L2;
    public boolean L3;
    public final v95 L4;
    public final y95 M1;
    public final Matrix M2;
    public int M3;
    public be5 M4;
    public final xpa N1;
    public final Paint N2;
    public float N3;
    public sb5 N4;
    public final ta5 O1;
    public float O2;
    public int O3;
    public mc5 O4;
    public final xpa P1;
    public float P2;
    public boolean P3;
    public qb5 P4;
    public final bb5 Q1;
    public ValueAnimator Q2;
    public final int[] Q3;
    public boolean Q4;
    public final ue4 R1;
    public TLRPC.InputPeer R2;
    public final ArrayList R3;
    public boolean R4;
    public final ImageReceiver S1;
    public TLRPC.Chat S2;
    public final ArrayList S3;
    public int S4;
    public int T1;
    public ed2 T2;
    public final h95 T3;
    public AnimatorSet T4;
    public final ImageView U1;
    public final boolean U2;
    public final n95 U3;
    public pa5 U4;
    public final gc5 V1;
    public final String V2;
    public final ba5 V3;
    public int V4;
    public final int W1;
    public final hb5 W2;
    public float W3;
    public int W4;
    public final RadialProgressView X1;
    public final y85 X2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout X3;
    public int X4;
    public final Drawable Y1;
    public final b95 Y2;
    public boolean Y3;
    public int Y4;
    public final View Z1;
    public final Paint Z2;
    public boolean Z3;
    public int Z4;
    public AnimatorSet a2;
    public final LinearLayout a3;
    public cq5 a4;
    public int a5;
    public LaunchActivity b2;
    public final r7 b3;
    public wa5 b4;
    public int b5;
    public final UndoView[] c2;
    public final r7 c3;
    public int c4;
    public int c5;
    public final l5 d2;
    public final r7 d3;
    public boolean d4;
    public int d5;
    public boolean e2;
    public final a8 e3;
    public final d95 e4;
    public int e5;
    public oi5 f2;
    public final a8 f3;
    public final ra9 f4;
    public int f5;
    public oi5 g2;
    public final a8 g3;
    public final ud5 g4;
    public int g5;
    public int h2;
    public final a8 h3;
    public final rb5 h4;
    public int h5;
    public za5 i2;
    public final a8 i3;
    public ViewTreeObserver.OnPreDrawListener i4;
    public int i5;
    public final ArrayList j2;
    public final bb6 j3;
    public final he1 j4;
    public int j5;
    public ma5 k2;
    public final db6 k3;
    public boolean k4;
    public int k5;
    public final j95 l1;
    public boolean l2;
    public final ab6 l3;
    public final ArrayList l4;
    public final qa5 l5;
    public final o85 m1;
    public long m2;
    public final a8 m3;
    public boolean m4;
    public Boolean m5;
    public final k5 n1;
    public boolean n2;
    public final a8 n3;
    public final z75 n4;
    public Integer n5;
    public final u85 o1;
    public boolean o2;
    public final a8 o3;
    public final z85 o4;
    public final fm0 o5;
    public final nqc p1;
    public final RectF p2;
    public final a8 p3;
    public final wm3 p4;
    public final fm0 p5;
    public final nqc q1;
    public boolean q2;
    public final a8 q3;
    public final z75 q4;
    public final e94 q5;
    public final nqc r1;
    public boolean r2;
    public final a8 r3;
    public final LongSparseIntArray r4;
    public final fm0 r5;
    public final nqc s1;
    public float s2;
    public final a8 s3;
    public final l95 s4;
    public final nqc t1;
    public da5 t2;
    public final a8 t3;
    public final i95 t4;
    public final nqc u1;
    public TLRPC.Peer u2;
    public final LinearLayout u3;
    public LinearLayout u4;
    public final nqc v1;
    public TLObject v2;
    public final TextView v3;
    public boolean v4;
    public final v85 w1;
    public final Paint w2;
    public final k7d w3;
    public final p59 w4;
    public final Paint x1;
    public final ArrayList x2;
    public z75 x3;
    public byte x4;
    public final u95 y1;
    public final ArrayList y2;
    public uf5 y3;
    public boolean y4;
    public final t95 z1;
    public final ArrayList z2;
    public byte z3;
    public final View z4;

    public lb5(final LaunchActivity launchActivity, k5 k5Var, ed2 ed2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((trb) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        TLRPC.Chat chat2;
        ConferenceCall conferenceCall;
        this.x1 = new Paint(1);
        this.c2 = new UndoView[2];
        this.j2 = new ArrayList();
        this.p2 = new RectF();
        this.w2 = new Paint(1);
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.z2 = new ArrayList();
        this.A2 = new ArrayList();
        this.B2 = new ArrayList();
        this.w3 = new k7d(new z75(this, (byte) 4));
        this.z3 = (byte) 0;
        this.B3 = new Paint(7);
        this.C3 = new Paint(7);
        this.D3 = new kb5[8];
        this.E3 = 1.0f;
        this.P3 = true;
        this.Q3 = new int[4];
        this.R3 = new ArrayList();
        this.S3 = new ArrayList();
        this.j4 = new he1();
        this.l4 = new ArrayList();
        this.n4 = new z75(this, (byte) 0);
        this.o4 = new z85(this);
        this.p4 = new wm3((byte) 13);
        this.q4 = new z75(this, (byte) 2);
        this.r4 = new LongSparseIntArray();
        this.C4 = new int[2];
        this.F4 = true;
        this.I4 = new String[2];
        this.S4 = -1;
        this.l5 = new qa5(this);
        v43 v43Var = v43.f;
        this.o5 = new fm0(2, this, v43Var, 350L);
        this.p5 = new fm0(3, this, v43Var, 220L, true);
        this.q5 = new e94(4, this, v43Var, 350L);
        final lb5 lb5Var = this;
        lb5Var.r5 = new fm0(5, this, v43Var, 350L);
        hl.T(lb5Var.getWindow());
        lb5Var.S0 = true;
        lb5Var.n1 = k5Var;
        lb5Var.T2 = ed2Var;
        lb5Var.R2 = inputPeer;
        lb5Var.S2 = chat;
        lb5Var.V2 = str;
        lb5Var.a = k5Var.a;
        lb5Var.U2 = z;
        lb5Var.J0 = new i63();
        lb5Var.Q0 = true;
        lb5Var.R0 = true;
        lb5Var.W1 = ef7.s1(lb5Var.a).l4.D.f();
        lb5Var.V = true;
        v5 = false;
        u5 = false;
        w5 = false;
        lb5Var.z0 = new k95(lb5Var);
        lb5Var.s = true;
        lb5Var.n = true;
        if (Build.VERSION.SDK_INT >= 30) {
            lb5Var.getWindow().setNavigationBarColor(-16777216);
        }
        lb5Var.w = true;
        lb5Var.G0 = -1;
        lb5Var.L4 = new v95(lb5Var);
        lb5Var.setOnDismissListener(new f85(lb5Var, (byte) 0));
        lb5Var.q0 = (byte) 75;
        gb5 gb5Var = new gb5(lb5Var, launchActivity);
        lb5Var.I1 = gb5Var;
        qh2 qh2Var = new qh2(true);
        int i2 = xrb.hh;
        qh2Var.b(xrb.u0(i2));
        qh2Var.d();
        fa5 fa5Var = new fa5(lb5Var, launchActivity, qh2Var);
        lb5Var.H1 = fa5Var;
        fa5Var.setSubtitle("");
        fa5Var.getSubtitleTextView().setVisibility(0);
        fa5Var.r();
        fa5Var.getAdditionalSubtitleTextView().setPadding(hl.M(24.0f), 0, 0, 0);
        hl.R3(1.0f, fa5Var.getAdditionalSubtitleTextView(), lb5Var.m4, false);
        fa5Var.getAdditionalSubtitleTextView().setTextColor(xrb.u0(i2));
        int i3 = xrb.ch;
        vsb.l(fa5Var, 6, i3, null);
        fa5Var.setBackButtonImage(2131231246);
        fa5Var.setOccupyStatusBar(false);
        fa5Var.setAllowOverlayTitle(false);
        int i4 = xrb.Yg;
        vsb.l(fa5Var, 1, i4, null);
        vsb.l(fa5Var, 3, xrb.z8, null);
        vsb.c(fa5Var, i4);
        vsb.l(fa5Var, 6, i3, null);
        fa5Var.setActionBarMenuOnItemClick(new na5(lb5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            lb5Var.u2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                lb5Var.u2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                lb5Var.u2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                lb5Var.u2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new a85(lb5Var, (byte) 2);
        k5Var.c().b(lb5Var, lq7.v2);
        k5Var.c().b(lb5Var, lq7.M0);
        k5Var.c().b(lb5Var, lq7.T);
        k5Var.c().b(lb5Var, lq7.u1);
        k5Var.c().b(lb5Var, lq7.A2);
        k5Var.c().b(lb5Var, lq7.E0);
        k5Var.c().b(lb5Var, lq7.j0);
        k5Var.c().b(lb5Var, 2);
        k5Var.c().b(lb5Var, lq7.y2);
        k5Var.c().b(lb5Var, lq7.x2);
        k5Var.c().b(lb5Var, lq7.T3);
        lq7.e().b(lb5Var, lq7.Q4);
        lq7.e().b(lb5Var, lq7.C2);
        lb5Var.Y1 = launchActivity.getResources().getDrawable(2131232747).mutate();
        p59 p59Var = new p59(2131624342, hl.M(46.0f), hl.M(46.0f), true, null);
        lb5Var.D2 = p59Var;
        lb5Var.E2 = new p59(2131624045, hl.M(46.0f), hl.M(46.0f), true, null);
        sa5 sa5Var = new sa5(lb5Var, launchActivity);
        lb5Var.E1 = sa5Var;
        lb5Var.b = sa5Var;
        sa5Var.setClipToPadding(false);
        lb5Var.b.setFocusable(true);
        lb5Var.b.setFocusableInTouchMode(true);
        lb5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = lb5Var.b;
        int i5 = lb5Var.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        lb5Var.b.setKeepScreenOn(true);
        lb5Var.b.setClipChildren(false);
        lb5Var.S1 = new ImageReceiver(lb5Var.b);
        if (inputPeer != null) {
            xpa xpaVar = new xpa(launchActivity);
            lb5Var.N1 = xpaVar;
            xpaVar.setGravity(17);
            xpaVar.setTextColor(-1);
            xpaVar.setTypeface(hl.o());
            xpaVar.setTextSize(18);
            xpaVar.k(xd6.L0(2131743079));
            lb5Var.b.addView(xpaVar, rwe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            ta5 ta5Var = new ta5(lb5Var, launchActivity);
            lb5Var.O1 = ta5Var;
            ta5Var.setGravity(17);
            ta5Var.setTextColor(-1);
            ta5Var.setTypeface(hl.o());
            ta5Var.setTextSize(60);
            lb5Var.b.addView(ta5Var, rwe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            xpa xpaVar2 = new xpa(launchActivity);
            lb5Var.P1 = xpaVar2;
            xpaVar2.setGravity(17);
            xpaVar2.setTextColor(-1);
            xpaVar2.setTypeface(hl.o());
            xpaVar2.setTextSize(18);
            lb5Var.b.addView(xpaVar2, rwe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        ua5 ua5Var = new ua5(lb5Var, launchActivity);
        lb5Var.J1 = ua5Var;
        ua5Var.setClipToPadding(false);
        ua5Var.setClipChildren(false);
        bb5 bb5Var = new bb5(lb5Var);
        lb5Var.Q1 = bb5Var;
        bb5Var.o = v43Var;
        bb5Var.d = (short) 350;
        bb5Var.c = (short) 350;
        bb5Var.e = (short) 350;
        bb5Var.C = false;
        ua5Var.setItemAnimator(bb5Var);
        ua5Var.setOnScrollListener(new va5(lb5Var));
        ua5Var.setVerticalScrollBarEnabled(false);
        lb5Var.getContext();
        ue4 ue4Var = new ue4(u5 ? 6 : 2, ua5Var);
        lb5Var.R1 = ue4Var;
        ua5Var.setLayoutManager(ue4Var);
        o85 o85Var = new o85(lb5Var);
        lb5Var.m1 = o85Var;
        ue4Var.O = o85Var;
        ua5Var.i(new p85(lb5Var));
        ue4Var.W = false;
        lb5Var.b.addView(ua5Var, rwe.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        ua5Var.setAdapter(gb5Var);
        ua5Var.setTopBottomSelectorRadius(13);
        vsb.I(xrb.Vg, ua5Var);
        ua5Var.setOnItemClickListener(new pu2(lb5Var, launchActivity, ed2Var, (byte) 13));
        ua5Var.setOnItemLongClickListener(new a85(lb5Var, (byte) 3));
        ra9 ra9Var = new ra9(launchActivity);
        lb5Var.f4 = ra9Var;
        lb5Var.b.addView(ra9Var, rwe.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ud5 ud5Var = new ud5(ed2Var, lb5Var.a, lb5Var);
        lb5Var.g4 = ud5Var;
        ra9Var.setAdapter(ud5Var);
        u75 u75Var = new u75(6, false);
        ra9Var.setLayoutManager(u75Var);
        u75Var.O = new r85(lb5Var);
        ra9Var.setOnItemClickListener(new fa9(lb5Var) {
            public final lb5 b;

            {
                this.b = lb5Var;
            }

            @Override
            public final void d(int i6, View view) {
                byte b = r2;
                lb5 lb5Var2 = this.b;
                switch (b) {
                    case 0:
                        qb5 qb5Var = (qb5) view;
                        if (qb5Var.getVideoParticipant() == null) {
                            lb5Var2.W0(new fd2(qb5Var.getParticipant(), false));
                            return;
                        } else {
                            lb5Var2.W0(qb5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        sb5 sb5Var = (sb5) view;
                        if (sb5Var.getParticipant() != null) {
                            lb5Var2.W0(sb5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        lc3 lc3Var = new lc3();
        lc3Var.C = false;
        lc3Var.o = v43Var;
        lc3Var.d = (short) 350;
        lc3Var.c = (short) 350;
        lc3Var.e = (short) 350;
        ra9Var.setItemAnimator(new s85(lb5Var));
        ra9Var.setOnScrollListener(new t85(lb5Var));
        ud5Var.H(ra9Var, false, false);
        ra9Var.setVisibility(8);
        u85 u85Var = new u85(lb5Var, launchActivity);
        lb5Var.o1 = u85Var;
        int u0 = xrb.u0(xrb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        lb5Var.M2 = new Matrix();
        lb5Var.L2 = new RadialGradient(0.0f, 0.0f, hl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        lb5Var.N2 = paint;
        paint.setShader(lb5Var.L2);
        gk0 gk0Var = new gk0(9);
        lb5Var.G2 = gk0Var;
        gk0 gk0Var2 = new gk0(12);
        lb5Var.H2 = gk0Var2;
        gk0Var.a = hl.M(62.0f) * 0.45454547f;
        gk0Var.b = hl.M(72.0f) * 0.45454547f;
        gk0Var.b();
        gk0Var2.a = hl.M(65.0f) * 0.45454547f;
        gk0Var2.b = hl.M(75.0f) * 0.45454547f;
        gk0Var2.b();
        int i6 = xrb.zh;
        gk0Var.d.setColor(fn2.o(xrb.u0(i6), 38));
        gk0Var2.d.setColor(fn2.o(xrb.u0(i6), 76));
        nqc nqcVar = new nqc(launchActivity, 50.0f);
        lb5Var.s1 = nqcVar;
        nqcVar.setCheckable(true);
        nqcVar.setTextSize(12);
        u85Var.a(nqcVar);
        nqcVar.setOnClickListener(new x75(lb5Var, (byte) 6));
        nqc nqcVar2 = new nqc(launchActivity, 50.0f);
        lb5Var.r1 = nqcVar2;
        nqcVar2.setCheckable(true);
        nqcVar2.setTextSize(12);
        nqcVar2.d(false, false);
        nqcVar2.setCrossOffset(-hl.O(3.5f));
        nqcVar2.c(2131230929, -1, 0, 1.0f, true, xd6.L0(2131743133), false, false);
        nqc nqcVar3 = new nqc(launchActivity, 50.0f);
        lb5Var.p1 = nqcVar3;
        nqcVar3.setCheckable(true);
        nqcVar3.setTextSize(12);
        nqcVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        nqcVar3.addView((View) imageView, rwe.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        p59 p59Var2 = new p59(2131623962, hl.M(24.0f), hl.M(24.0f), true, null);
        lb5Var.w4 = p59Var2;
        imageView.setAnimation(p59Var2);
        nqcVar3.setOnClickListener(new x75(lb5Var, (byte) 9));
        u85Var.a(nqcVar3);
        nqc nqcVar4 = new nqc(launchActivity, 50.0f);
        lb5Var.q1 = nqcVar4;
        nqcVar4.setCheckable(true);
        nqcVar4.setTextSize(12);
        nqcVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        lb5Var.U1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lb5Var.T1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        nqcVar4.addView(imageView2, rwe.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        nqcVar4.setOnClickListener(new x75(lb5Var, (byte) 10));
        u85Var.a(nqcVar4);
        u85Var.a(nqcVar2);
        nqc nqcVar5 = new nqc(launchActivity, 50.0f);
        lb5Var.t1 = nqcVar5;
        nqcVar5.setTextSize(12);
        nqcVar5.c(2131230921, -1, xrb.u0(xrb.uh), 0.3f, false, xd6.L0(2131743008), false, false);
        nqcVar5.setOnClickListener(new View.OnClickListener(lb5Var) {
            public final lb5 b;

            {
                this.b = lb5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                lb5 lb5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = lb5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            lb5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                lb5Var2.c2[0].d(1, false);
                                if (lb5Var2.t2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    da5 da5Var = new da5(lb5Var2, launchActivity3, z2);
                                    lb5Var2.t2 = da5Var;
                                    da5Var.setBottomPadding(lb5Var2.b.getPaddingBottom());
                                    lb5Var2.c.addView(lb5Var2.t2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            lb5Var2.M1(true, false);
                            lb5Var2.L1(false);
                            lb5Var2.T2.B();
                            lb5Var2.E0(true);
                            lb5Var2.o1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        h95 h95Var = lb5Var2.T3;
                        l04 l04Var = h95Var.i0;
                        if (h95Var.h0) {
                            hl.r(l04Var);
                        }
                        hl.e3(l04Var, 3000L);
                        h95Var.h0 = true;
                        ed2 ed2Var2 = lb5Var2.T2;
                        if (ed2Var2 != null && !ed2Var2.k()) {
                            lb5Var2.F1();
                            lb5.m1(launchActivity3, new z75(lb5Var2, (byte) 5), false, false);
                            return;
                        }
                        lb5Var2.dismiss();
                        return;
                }
            }
        });
        nqc nqcVar6 = new nqc(launchActivity, 50.0f);
        lb5Var.u1 = nqcVar6;
        nqcVar6.setCheckable(true);
        nqcVar6.b(true, false);
        nqcVar6.setTextSize(12);
        nqcVar6.c(2131231191, -1, 0, 1.0f, true, xd6.L0(2131742938), false, false);
        v85 v85Var = new v85(lb5Var, launchActivity);
        lb5Var.w1 = v85Var;
        v85Var.setAnimation(p59Var);
        v85Var.setScaleType(ImageView.ScaleType.CENTER);
        nqc nqcVar7 = new nqc(launchActivity, 50.0f);
        lb5Var.v1 = nqcVar7;
        nqcVar7.setDrawBackground(false);
        nqcVar7.setTextSize(12);
        nqcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        nqcVar7.addView(v85Var, rwe.e(50, 50, 49));
        u85Var.a(nqcVar7);
        nqcVar7.setOnClickListener(new x85(lb5Var));
        u85Var.a(nqcVar6);
        u85Var.a(nqcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        lb5Var.X1 = radialProgressView;
        radialProgressView.setSize(hl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(xrb.u0(xrb.Fh));
        fa5Var.setAlpha(0.0f);
        fa5Var.getBackButton().setScaleX(0.9f);
        fa5Var.getBackButton().setScaleY(0.9f);
        fa5Var.getBackButton().setTranslationX(-hl.M(14.0f));
        fa5Var.getTitleTextView().setTranslationY(hl.M(23.0f));
        fa5Var.getSubtitleTextView().setTranslationY(hl.M(20.0f));
        fa5Var.getAdditionalSubtitleTextView().setTranslationY(hl.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, xrb.u0(i));
        lb5Var.b3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(xd6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new a85(lb5Var, (byte) 5));
        int i7 = xrb.Zg;
        vsb.Q(r7Var, xrb.e0(xrb.u0(i7), 6), null, vsb.M(i7));
        r7Var.setOnClickListener(new x75(lb5Var, (byte) 11));
        r7Var.O(xrb.u0(i), false);
        r7Var.O(xrb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, xrb.u0(i));
        lb5Var.c3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232437);
        r7Var2.setContentDescription(xd6.L0(2131754803));
        vsb.Q(r7Var2, xrb.e0(xrb.u0(i7), 6), null, vsb.M(i7));
        r7Var2.setOnClickListener(new x75(lb5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, xrb.u0(i));
        lb5Var.d3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232360);
        r7Var3.setContentDescription(xd6.L0(2131754803));
        vsb.Q(r7Var3, xrb.e0(xrb.u0(i7), 6), null, vsb.M(i7));
        r7Var3.setOnClickListener(new x75(lb5Var, (byte) 0));
        y85 y85Var = new y85(lb5Var, launchActivity, launchActivity);
        lb5Var.X2 = y85Var;
        ?? view = new View(launchActivity);
        lb5Var.G1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        lb5Var.Z2 = paint2;
        paint2.setColor(-12761513);
        b95 b95Var = new b95(lb5Var, lb5Var.getContext());
        lb5Var.Y2 = b95Var;
        vsb.X(b95Var, i, lb5Var.J0);
        b95Var.setTextSize(1, 11.0f);
        b95Var.setText(xd6.L0(2131743118));
        b95Var.setMaxLines(1);
        b95Var.setGravity(17);
        b95Var.setTypeface(hl.o());
        b95Var.setPadding(hl.M(8.0f), hl.M(0.0f), hl.M(8.0f), hl.M(0.0f));
        if (!lb5Var.j1()) {
            b95Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(lb5Var.getContext());
        lb5Var.a3 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(y85Var, rwe.l(1.0f, 0, -2));
        linearLayout.addView(b95Var, rwe.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        lb5Var.b.addView((View) view, rwe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        lb5Var.b.addView(linearLayout, rwe.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        lb5Var.b.addView(fa5Var, rwe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        lb5Var.u3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, rwe.o(48, 48));
        linearLayout2.addView(r7Var2, rwe.o(48, 48));
        linearLayout2.addView(r7Var, rwe.o(48, 48));
        lb5Var.b.addView(linearLayout2, rwe.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        lb5Var.Z1 = view2;
        view2.setAlpha(0.0f);
        vsb.h(xrb.V5, null, view2);
        lb5Var.b.addView(view2, rwe.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            lb5Var.c2[i8] = new c95(lb5Var, launchActivity);
            lb5Var.c2[i8].setAdditionalTranslationY(hl.M(10.0f));
            lb5Var.c2[i8].setTranslationZ(hl.M(5.0f));
            lb5Var.b.addView(lb5Var.c2[i8], rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        lb5Var.d2 = l5Var;
        l5Var.setTag(2131296439, 240);
        lb5Var.b3.h(l5Var, hl.M(48.0f));
        lb5Var.b3.setShowSubmenuByMove(false);
        int i9 = xrb.Vg;
        vsb.Q(l5Var, xrb.Y(xrb.u0(i9), 6, 6), null, vsb.M(i9));
        r7 r7Var4 = lb5Var.b3;
        a8 d = r7Var4.d(1, 0, null, xd6.L0(2131743045), true, true, r7Var4.n0);
        lb5Var.p3 = d;
        d.n(true, false);
        r7 r7Var5 = lb5Var.b3;
        a8 d2 = r7Var5.d(2, 0, null, xd6.L0(2131742998), true, true, r7Var5.n0);
        lb5Var.q3 = d2;
        d2.n(false, true);
        int i10 = xrb.nh;
        d.setCheckColor(i10);
        d.d(xrb.u0(i10), xrb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(xrb.u0(i10), xrb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(xrb.u0(xrb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(hl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = lb5Var.b3.f(null, xd6.L0(2131743043), 10, true, 2131232438);
        lb5Var.g3 = f;
        f.setItemHeight(56);
        a8 f2 = lb5Var.b3.f(null, xd6.L0(2131742926), 11, true, 2131232269);
        lb5Var.h3 = f2;
        f2.setItemHeight(56);
        bb6 bb6Var = new bb6(ab6.a());
        lb5Var.j3 = bb6Var;
        a8 f3 = lb5Var.b3.f(bb6Var, xd6.L0(2131744958), 14, false, 0);
        lb5Var.i3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232368);
        f3.setSubtext(xd6.L0(ab6.a() ? 2131744956 : 2131744957));
        f3.getRightIcon().setBackground(xrb.e0(xrb.u0(i9), 1));
        int i11 = (xd6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = xd6.a0;
        rightIcon.setLayoutParams(rwe.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(fn2.f(0.3f, xrb.u0(xrb.Xg), -16777216));
        boolean z3 = xd6.a0;
        FrameLayout.LayoutParams d3 = rwe.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = xd6.a0 ? hl.M(60.0f) : 0;
                layoutParams.rightMargin = xd6.a0 ? 0 : hl.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        lb5Var.i3.getRightIcon().setContentDescription(xd6.L0(2131744932));
        lb5Var.i3.getRightIcon().setOnClickListener(new x75(lb5Var, (byte) 1));
        TextView b = lb5Var.b3.b(fn2.f(0.3f, xrb.u0(xrb.Xg), -16777216));
        lb5Var.v3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = lb5Var.b3.f(lb5Var.W2, xd6.L0(gd2.W(lb5Var.S2) ? 2131743129 : 2131743028), 6, true, 2131232124);
        lb5Var.f3 = f4;
        a8 f5 = lb5Var.b3.f(lb5Var.W2, xd6.L0(2131743029), 7, false, 2131232284);
        lb5Var.m3 = f5;
        a8 e = lb5Var.b3.e(3, 2131232211, xd6.L0(2131742981));
        lb5Var.e3 = e;
        hb5 hb5Var = new hb5();
        lb5Var.W2 = hb5Var;
        a8 e2 = lb5Var.b3.e(9, 2131232360, xd6.L0(2131743080));
        lb5Var.o3 = e2;
        a8 f6 = lb5Var.b3.f(hb5Var, xd6.L0(2131742992), 5, true, 0);
        lb5Var.n3 = f6;
        hb5Var.g = f6.getImageView();
        a8 e3 = lb5Var.b3.e(12, 2131231902, xd6.L0(2131743128));
        lb5Var.s3 = e3;
        a8 e4 = lb5Var.b3.e(13, 2131230781, xd6.L0(2131743130));
        lb5Var.t3 = e4;
        a8 e5 = lb5Var.b3.e(4, 2131232095, xd6.L0(lb5Var.h1() ? 2131743023 : gd2.W(lb5Var.S2) ? 2131743125 : 2131743024));
        lb5Var.r3 = e5;
        lb5Var.b3.setPopupItemsSelectorColor(xrb.u0(xrb.Vg));
        lb5Var.b3.getPopupLayout().setFitItems(true);
        int i13 = xrb.Yg;
        e3.d(xrb.u0(i13), xrb.u0(i13));
        e4.d(xrb.u0(i13), xrb.u0(i13));
        lb5Var.g3.d(xrb.u0(i13), xrb.u0(i13));
        lb5Var.h3.d(xrb.u0(i13), xrb.u0(i13));
        A1(lb5Var.i3, xrb.u0(i13));
        int i14 = xrb.mh;
        e5.d(xrb.u0(i14), xrb.u0(i14));
        e.d(xrb.u0(i13), xrb.u0(i13));
        f4.d(xrb.u0(i13), xrb.u0(i13));
        f5.d(xrb.u0(i13), xrb.u0(i13));
        f6.d(xrb.u0(i13), xrb.u0(i13));
        e2.d(xrb.u0(i13), xrb.u0(i13));
        if (lb5Var.T2 != null) {
            lb5Var.e1();
        }
        if (lb5Var.h1()) {
            lb5Var.i2 = new za5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            lb5Var.i2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        lb5Var.O1(false);
        lb5Var.H1.getTitleTextView().setOnClickListener(new x75(lb5Var, (byte) 2));
        d95 d95Var = new d95(lb5Var, launchActivity);
        lb5Var.e4 = d95Var;
        e95 e95Var = new e95(lb5Var);
        lb5Var.D4 = e95Var;
        d95Var.setClipToPadding(false);
        e95Var.C = false;
        e95Var.o = v43.f;
        e95Var.d = (short) 350;
        e95Var.c = (short) 350;
        e95Var.e = (short) 350;
        d95Var.setItemAnimator(e95Var);
        d95Var.setOnScrollListener(new f95(lb5Var));
        d95Var.setClipChildren(false);
        e76 e76Var = new e76();
        e76Var.i1(0);
        d95Var.setLayoutManager(e76Var);
        rb5 rb5Var = new rb5(ed2Var, lb5Var.a, lb5Var);
        lb5Var.h4 = rb5Var;
        d95Var.setAdapter(rb5Var);
        rb5Var.F(d95Var, false);
        d95Var.setOnItemClickListener(new fa9(lb5Var) {
            public final lb5 b;

            {
                this.b = lb5Var;
            }

            @Override
            public final void d(int i62, View view5) {
                byte b2 = r2;
                lb5 lb5Var2 = this.b;
                switch (b2) {
                    case 0:
                        qb5 qb5Var = (qb5) view5;
                        if (qb5Var.getVideoParticipant() == null) {
                            lb5Var2.W0(new fd2(qb5Var.getParticipant(), false));
                            return;
                        } else {
                            lb5Var2.W0(qb5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        sb5 sb5Var = (sb5) view5;
                        if (sb5Var.getParticipant() != null) {
                            lb5Var2.W0(sb5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        d95Var.setOnItemLongClickListener(new a85(lb5Var, (byte) 0));
        d95Var.setVisibility(8);
        d95Var.i(new Object());
        h95 h95Var = new h95(lb5Var, launchActivity, lb5Var.J1, d95Var, lb5Var.R3, lb5Var.T2, this);
        lb5Var.T3 = h95Var;
        h95Var.setClipChildren(false);
        rb5Var.E(lb5Var.R3, h95Var);
        if (lb5Var.f4 != null) {
            lb5Var.g4.G(lb5Var.R3, h95Var);
        }
        i95 i95Var = new i95(lb5Var, launchActivity);
        lb5Var.t4 = i95Var;
        j95 j95Var = new j95(lb5Var, launchActivity, lb5Var.H1, lb5Var.J1, i95Var);
        lb5Var.l1 = j95Var;
        j95Var.setImagesLayerNum(Integer.MAX_VALUE);
        j95Var.setInvalidateWithParent(true);
        i95Var.setProfileGalleryView(j95Var);
        l95 l95Var = new l95(lb5Var, launchActivity);
        lb5Var.s4 = l95Var;
        l95Var.setVisibility(8);
        j95Var.setVisibility(0);
        j95Var.b(new m95(lb5Var));
        n95 n95Var = new n95(lb5Var, launchActivity);
        lb5Var.U3 = n95Var;
        lb5Var.b.addView(h95Var);
        h95Var.addView(d95Var, rwe.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        lb5Var.o1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        lb5Var.z4 = view5;
        int[] iArr = lb5Var.C4;
        iArr[0] = lb5Var.O3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, lb5Var.C4);
        lb5Var.B4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        lb5Var.b.addView(view5, rwe.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        lb5Var.A4 = view6;
        view6.setBackgroundColor(lb5Var.C4[0]);
        lb5Var.b.addView(view6, rwe.e(-1, 0, 83));
        gc5 gc5Var = new gc5(launchActivity);
        lb5Var.V1 = gc5Var;
        gc5Var.setDelegate(new o95(lb5Var));
        gc5Var.setClickCellDelegate(new p95(lb5Var));
        ed2 ed2Var2 = lb5Var.T2;
        if (ed2Var2 != null) {
            gc5Var.G0(lb5Var.n1.a, ed2Var2.h(false));
        }
        lb5Var.b.addView(gc5Var, rwe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        db6 db6Var = new db6(launchActivity);
        lb5Var.k3 = db6Var;
        db6Var.setOnContentHeightChanged(new z75(lb5Var, (byte) 1));
        lb5Var.b.addView(db6Var, rwe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        lb5Var.l3 = new ab6(new q95(lb5Var));
        in inVar = new in(launchActivity, false, true, true);
        lb5Var.F1 = inVar;
        inVar.setGravity(17);
        inVar.setTextSize(hl.M(15.0f));
        inVar.setTextColor(-1);
        inVar.b(0.4f, 320L, v43.h);
        inVar.setTypeface(hl.o());
        lb5Var.b.addView(lb5Var.o1);
        r95 r95Var = new r95(lb5Var, launchActivity, lb5Var.E1, LaunchActivity.Q(), lb5Var.J0);
        lb5Var.A1 = r95Var;
        r95Var.K = true;
        r95Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(lb5Var.W1)});
        r95Var.getEditText().setLinkTextColor(-11683585);
        r95Var.setHint(xd6.L0(2131743575));
        r95Var.getEditText().addTextChangedListener(new s95(lb5Var));
        r95Var.s();
        t95 t95Var = new t95(lb5Var, launchActivity);
        lb5Var.z1 = t95Var;
        lb5Var.b.addView(t95Var, rwe.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        lb5Var.y1 = frameLayout;
        frameLayout.addView(r95Var, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(inVar, rwe.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        inVar.setTranslationY(-hl.M(20.0f));
        lb5Var.b.addView((View) frameLayout, rwe.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        lb5Var.C1 = imageView3;
        int i15 = xrb.i6;
        vsb.R(imageView3, xrb.f0(lb5Var.T(i15), 1, -1), null, vsb.M(i15), lb5Var.J0);
        int i16 = xrb.f7;
        trb trbVar = lb5Var.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView3, i16, trbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new x75(lb5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        lb5Var.B1 = imageView4;
        vsb.R(imageView4, xrb.f0(lb5Var.T(i15), 1, -1), null, vsb.M(i15), lb5Var.J0);
        vsb.s(imageView4, xrb.v6, lb5Var.J0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new x75(lb5Var, (byte) 4));
        frameLayout.addView(imageView3, rwe.e(48, 48, 85));
        frameLayout.addView(imageView4, rwe.e(48, 48, 85));
        lb5Var.b.addView(n95Var);
        l95Var.addView(j95Var, rwe.c(-1.0f, -1));
        l95Var.addView(i95Var, rwe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        lb5Var.b.addView(l95Var, rwe.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        lb5Var.E0(false);
        lb5Var.I1.f();
        if (v5) {
            lb5Var.g4.I(lb5Var.f4, false);
        }
        lb5Var.C2 = lb5Var.I1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            lb5Var.L1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (gd2.T(lb5Var.S2) && (chat2 = lb5Var.S2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            lb5Var.b.addView(textView, rwe.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            kt7 kt7Var = new kt7(launchActivity);
            kt7Var.setTextColor(-1);
            kt7Var.setSelectorColor(-9598483);
            kt7Var.setTextOffset(hl.M(10.0f));
            kt7Var.setItemCount(5);
            ?? kt7Var2 = new kt7(launchActivity);
            kt7Var2.setItemCount(5);
            kt7Var2.setTextColor(-1);
            kt7Var2.setSelectorColor(-9598483);
            kt7Var2.setTextOffset(-hl.M(10.0f));
            ?? kt7Var3 = new kt7(launchActivity);
            kt7Var3.setItemCount(5);
            kt7Var3.setTextColor(-1);
            kt7Var3.setSelectorColor(-9598483);
            kt7Var3.setTextOffset(-hl.M(34.0f));
            y95 y95Var = new y95(launchActivity);
            lb5Var.M1 = y95Var;
            y95Var.setLines(1);
            y95Var.setSingleLine(true);
            y95Var.setEllipsize(TextUtils.TruncateAt.END);
            y95Var.setGravity(17);
            y95Var.setTextColor(-1);
            y95Var.setTypeface(hl.o());
            y95Var.setTextSize(1, 14.0f);
            lb5Var.b.addView(y95Var, rwe.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            y95Var.setOnClickListener(new b85(lb5Var, kt7Var, kt7Var2, kt7Var3, chat, k5Var, inputPeer2, (byte) 0));
            aa5 aa5Var = new aa5(launchActivity2, kt7Var, kt7Var2, kt7Var3);
            lb5Var.K1 = aa5Var;
            aa5Var.setWeightSum(1.0f);
            aa5Var.setOrientation(0);
            lb5Var.b.addView(aa5Var, rwe.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            aa5Var.addView(kt7Var, rwe.l(0.5f, 0, 270));
            kt7Var.setMinValue(0);
            kt7Var.setMaxValue(365);
            kt7Var.setWrapSelectorWheel(false);
            kt7Var.setFormatter(new pm0(currentTimeMillis, calendar, i17, (byte) 1));
            ot otVar = new ot(this, kt7Var, (Object) kt7Var2, (Object) kt7Var3, (byte) 12);
            kt7Var.setOnValueChangedListener(otVar);
            kt7Var2.setMinValue(0);
            kt7Var2.setMaxValue(23);
            aa5Var.addView((View) kt7Var2, rwe.l(0.2f, 0, 270));
            kt7Var2.setFormatter(new d85((byte) 0));
            kt7Var2.setOnValueChangedListener(otVar);
            kt7Var3.setMinValue(0);
            kt7Var3.setMaxValue(59);
            kt7Var3.setValue(0);
            kt7Var3.setFormatter(new d85((byte) 1));
            aa5Var.addView((View) kt7Var3, rwe.l(0.3f, 0, 270));
            kt7Var3.setOnValueChangedListener(otVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            kt7Var.setValue(i18 != i19 ? 1 : 0);
            kt7Var3.setValue(i20);
            kt7Var2.setValue(i21);
            lb5Var = this;
            jj.g(y95Var, textView, 0L, 604800L, 2, kt7Var, kt7Var2, kt7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        ba5 ba5Var = new ba5(lb5Var, (ViewGroup) lb5Var.getWindow().getDecorView(), lb5Var.b);
        lb5Var.V3 = ba5Var;
        ba5Var.E = new ca5(lb5Var);
        j95Var.setPinchToZoomHelper(ba5Var);
        lb5Var.r1.setOnClickListener(new View.OnClickListener(lb5Var) {
            public final lb5 b;

            {
                this.b = lb5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                lb5 lb5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = lb5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            lb5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                lb5Var2.c2[0].d(1, false);
                                if (lb5Var2.t2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    da5 da5Var = new da5(lb5Var2, launchActivity3, z22);
                                    lb5Var2.t2 = da5Var;
                                    da5Var.setBottomPadding(lb5Var2.b.getPaddingBottom());
                                    lb5Var2.c.addView(lb5Var2.t2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            lb5Var2.M1(true, false);
                            lb5Var2.L1(false);
                            lb5Var2.T2.B();
                            lb5Var2.E0(true);
                            lb5Var2.o1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        h95 h95Var2 = lb5Var2.T3;
                        l04 l04Var = h95Var2.i0;
                        if (h95Var2.h0) {
                            hl.r(l04Var);
                        }
                        hl.e3(l04Var, 3000L);
                        h95Var2.h0 = true;
                        ed2 ed2Var22 = lb5Var2.T2;
                        if (ed2Var22 != null && !ed2Var22.k()) {
                            lb5Var2.F1();
                            lb5.m1(launchActivity3, new z75(lb5Var2, (byte) 5), false, false);
                            return;
                        }
                        lb5Var2.dismiss();
                        return;
                }
            }
        });
        lb5Var.K1(false);
        lb5Var.F1();
        lb5Var.L1(false);
        lb5Var.M1(false, false);
        lb5Var.v1(0.0f);
        lb5Var.N1();
        lb5Var.b.addView(new FrameLayout(launchActivity2), rwe.e(-1, 200, 87));
        lb5Var.u1.setOnClickListener(new x75(lb5Var, (byte) 5));
        lb5Var.K0();
        c3f.a(lb5Var.r1);
        c3f.a(lb5Var.s1);
        c3f.a(lb5Var.p1);
        c3f.a(lb5Var.q1);
        c3f.a(lb5Var.v1);
        c3f.a(lb5Var.t1);
        c3f.a(lb5Var.u1);
        ViewGroup viewGroup2 = lb5Var.b;
        a85 a85Var = new a85(lb5Var, (byte) 1);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(viewGroup2, a85Var);
    }

    public static void A1(a8 a8Var, int i) {
        if (a8Var != null) {
            a8Var.d(i, i);
            if (a8Var.getRightIcon() != null) {
                a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public static void T0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        lb5 lb5Var;
        TLRPC.GroupCall groupCall;
        ed2 ed2Var;
        if (s5 == null && vu9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (ed2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = ed2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !ed2Var.k()) {
                        if (vu9.Q0 == null && launchActivity != null) {
                            vu9 vu9Var = new vu9(launchActivity, k5Var, ed2Var, ef7.s1(k5Var.a).M0(Long.valueOf(ed2Var.c)));
                            vu9.Q0 = vu9Var;
                            vu9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = ef7.s1(k5Var.a).M0(Long.valueOf(ed2Var.c));
                    ed2Var.b(true);
                    lb5Var = new lb5(launchActivity, k5Var, ed2Var, M0, null, z, str);
                    s5 = lb5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                ed2 g1 = ef7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    lb5 lb5Var2 = new lb5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    s5 = lb5Var2;
                    lb5Var = lb5Var2;
                } else {
                    return;
                }
            }
            lb5Var.b2 = launchActivity2;
            hl.d3(new wm3((byte) 12));
        }
    }

    public static String X0(int i) {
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
                return xd6.M0(2131743147, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return xd6.M0(2131743145, null);
            } else {
                return xd6.M0(2131743144, null);
            }
        }
        return xd6.M0(2131743143, null);
    }

    public static String Y0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return xd6.a0(null, null, 2131743141, str);
            }
            return xd6.M0(2131743142, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return xd6.M0(2131743140, null);
            }
            return xd6.M0(2131743139, null);
        } else {
            return xd6.M0(2131743138, null);
        }
    }

    public static String c1() {
        String[] strArr = vx3.i[(int) Math.floor(Math.random() * 8.0d)];
        return strArr[(int) Math.floor(Math.random() * strArr.length)];
    }

    public static boolean i1(int i) {
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
            return false;
        }
        return true;
    }

    public static void m1(Context context, Runnable runnable, boolean z, boolean z2) {
        int M;
        int M2;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            ed2 ed2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && gd2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                id idVar = alertDialog$Builder.a;
                if (isConference) {
                    idVar.S = xd6.M0(2131743112, null);
                    idVar.U = xd6.M0(2131743113, null);
                } else if (gd2.W(chat)) {
                    idVar.S = xd6.M0(2131743115, null);
                    idVar.U = xd6.M0(2131743116, null);
                } else {
                    idVar.S = xd6.M0(2131743005, null);
                    idVar.U = xd6.M0(2131743006, null);
                }
                sharedInstance.getAccount();
                ch2[] ch2VarArr = new ch2[1];
                LinearLayout i = jl9.i(context, 1);
                if (!sharedInstance.isConference() || (ed2Var != null && (groupCall = ed2Var.b) != null && groupCall.creator)) {
                    ch2 ch2Var = new ch2(context, 1);
                    ch2VarArr[0] = ch2Var;
                    ch2Var.setBackground(xrb.L0(false));
                    if (z) {
                        ch2VarArr[0].setTextColor(xrb.w0(null, xrb.j5, false));
                    } else {
                        ch2VarArr[0].setTextColor(xrb.w0(null, xrb.Yg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ch2VarArr[0].getCheckBoxView();
                        int i2 = xrb.ih;
                        int i3 = xrb.gh;
                        int i4 = xrb.eh;
                        checkBoxSquare.s = i2;
                        checkBoxSquare.w = i3;
                        checkBoxSquare.x = i4;
                        checkBoxSquare.invalidate();
                    }
                    ch2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ch2VarArr[0].e(xd6.M0(2131743114, null), "", false, false, false);
                    } else if (gd2.W(chat)) {
                        ch2VarArr[0].e(xd6.M0(2131743117, null), "", false, false, false);
                    } else {
                        ch2VarArr[0].e(xd6.M0(2131743007, null), "", false, false, false);
                    }
                    ch2 ch2Var2 = ch2VarArr[0];
                    if (xd6.a0) {
                        M = hl.M(16.0f);
                    } else {
                        M = hl.M(8.0f);
                    }
                    if (xd6.a0) {
                        M2 = hl.M(8.0f);
                    } else {
                        M2 = hl.M(16.0f);
                    }
                    ch2Var2.setPadding(M, 0, M2, 0);
                    i.addView(ch2VarArr[0], rwe.o(-1, -2));
                    ch2VarArr[0].setOnClickListener(new je(ch2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(i);
                idVar.J = xrb.gh;
                alertDialog$Builder.j(xd6.M0(2131743008, null), new ln1(ed2Var, ch2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                if (z) {
                    idVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        idVar.getWindow().setType(2038);
                    } else {
                        idVar.getWindow().setType(2003);
                    }
                    idVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    idVar.j(xrb.w0(null, xrb.lh, false));
                }
                idVar.show();
                if (!z) {
                    TextView textView = (TextView) idVar.c(-1);
                    if (textView != null) {
                        vsb.X(textView, xrb.mh, null);
                    }
                    idVar.o(xrb.w0(null, xrb.Yg, false));
                    return;
                }
                return;
            }
            r1(ed2Var, false, selfId, runnable);
        }
    }

    public static void r1(ed2 ed2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ed2Var != null) {
            ArrayList arrayList = ed2Var.f;
            ArrayList arrayList2 = ed2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(j);
            if (groupCallParticipant != null) {
                ed2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                ed2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (a77.B1(((fd2) arrayList.get(i)).a.peer) == a77.B1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = ed2Var.b;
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
        lq7.e().k(lq7.u2, new Object[0]);
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 2) {
            P0();
            N0();
            O0();
            float f3 = 1.0f - this.o5.e;
            u85 u85Var = this.o1;
            u85Var.setAlpha(f3);
            this.T3.setProgressToHideUi(f);
            this.e4.invalidate();
            this.b.invalidate();
            u85Var.invalidate();
        }
        if (i == 3) {
            Q0();
            P0();
            R0();
            M0();
            this.b.invalidate();
        }
        if (i == 4) {
            P0();
            this.z1.invalidate();
            this.A1.invalidate();
        }
        if (i == 5) {
            P0();
            this.b.invalidate();
        }
    }

    public final boolean B1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.B1(android.view.View):boolean");
    }

    public final void C1(View view) {
        if (this.f2 == null) {
            oi5 oi5Var = new oi5(8, null, getContext(), true);
            this.f2 = oi5Var;
            oi5Var.setAlpha(0.0f);
            this.f2.setVisibility(4);
            this.f2.setShowingDuration(3000L);
            this.b.addView(this.f2, rwe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = gd2.W(this.S2);
            oi5 oi5Var2 = this.f2;
            if (W) {
                oi5Var2.setText(xd6.M0(2131743109, null));
            } else {
                oi5Var2.setText(xd6.M0(2131742991, null));
            }
            this.f2.b();
        }
        this.f2.setExtraTranslationY(-hl.m);
        this.f2.c(view);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void D1() {
        ed2 ed2Var = this.T2;
        if (ed2Var != null && ed2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            ed2 ed2Var2 = this.T2;
            togglegroupcallsettings.call = ed2Var2.h(ed2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.T2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
            gp3 gp3Var = Utilities.d;
            Objects.requireNonNull(gp3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new ze2(gp3Var, (byte) 0), new i85(this, (byte) 1));
        }
    }

    @Override
    public final boolean E() {
        return !this.T3.b;
    }

    public final void E0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.E0(boolean):void");
    }

    public final void E1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        ed2 ed2Var = this.T2;
        nqc nqcVar = this.u1;
        nqc nqcVar2 = this.q1;
        nqc nqcVar3 = this.s1;
        nqc nqcVar4 = this.p1;
        nqc nqcVar5 = this.r1;
        nqc nqcVar6 = this.t1;
        nqc nqcVar7 = this.v1;
        boolean z11 = true;
        u85 u85Var = this.o1;
        boolean z12 = false;
        if (ed2Var != null && !ed2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(a77.B1(this.u2));
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !H0()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Boolean bool = this.m5;
            if (bool != null) {
                z6 = bool.booleanValue();
            } else {
                TLRPC.GroupCall groupCall = this.T2.b;
                if (groupCall != null && groupCall.messages_enabled) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if ((!z5 && this.T2.c()) || z4) {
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
            if (u5) {
                z9 = false;
            } else {
                z12 = z10;
            }
            u85Var.c(nqcVar7, true, z);
            u85Var.c(nqcVar6, true, z);
            u85Var.c(nqcVar5, z8, z);
            u85Var.c(nqcVar4, z12, z);
            u85Var.c(nqcVar3, z7, z);
            u85Var.c(nqcVar2, z9, z);
            u85Var.c(nqcVar, z6, z);
            return;
        }
        if (this.O2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        u85Var.c(nqcVar7, z2, z);
        if (this.O2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        u85Var.c(nqcVar6, z3, z);
        if (this.O2 <= 0.1f) {
            z11 = false;
        }
        u85Var.c(nqcVar3, z11, z);
        u85Var.c(nqcVar5, false, z);
        u85Var.c(nqcVar4, false, z);
        u85Var.c(nqcVar2, false, z);
        u85Var.c(nqcVar, false, z);
    }

    public final void F0(sb5 sb5Var, boolean z) {
        if (!this.J) {
            if (z) {
                if (sb5Var.getRenderer() == null) {
                    sb5Var.setRenderer(mc5.c(this.R3, this.T3, sb5Var, null, null, sb5Var.getParticipant(), this.T2, this));
                }
            } else if (sb5Var.getRenderer() != null) {
                sb5Var.getRenderer().setPrimaryView(null);
                sb5Var.setRenderer(null);
            }
        }
    }

    public final void F1() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        TLObject M0;
        ed2 ed2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        ed2 ed2Var2 = this.T2;
        r7 r7Var = this.b3;
        r7 r7Var2 = this.d3;
        if (ed2Var2 == null || ed2Var2.k()) {
            this.c3.setVisibility(4);
            r7Var2.setVisibility(8);
            if (this.T2 == null) {
                r7Var.setVisibility(8);
                return;
            }
        }
        if (this.e2) {
            return;
        }
        k5 k5Var = this.n1;
        TLRPC.Chat M02 = ef7.s1(k5Var.a).M0(Long.valueOf(a1()));
        if (M02 != null) {
            this.S2 = M02;
        }
        boolean y = gd2.y(3, this.S2);
        a8 a8Var = this.e3;
        if (!y && (((gd2.T(this.S2) && ((chat2 = this.S2) == null || !chat2.megagroup)) || (!gd2.t0(this.S2) && !gd2.y(3, this.S2))) && (!gd2.T(this.S2) || (chat = this.S2) == null || chat.megagroup || !gd2.t0(chat)))) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
        ed2 ed2Var3 = this.T2;
        a8 a8Var2 = this.t3;
        a8 a8Var3 = this.s3;
        if (ed2Var3 != null && (groupCall2 = ed2Var3.b) != null && groupCall2.can_change_messages_enabled) {
            if (groupCall2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            a8Var3.setVisibility(i5);
            if (this.T2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            a8Var2.setVisibility(i6);
        } else {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(a77.B1(this.u2));
        ed2 ed2Var4 = this.T2;
        a8 a8Var4 = this.h3;
        if (ed2Var4 != null && !ed2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(0);
        } else {
            a8Var4.setVisibility(8);
        }
        if (qia.E0) {
            i = 2131232269;
        } else {
            i = 2131232268;
        }
        a8Var4.setIcon(i);
        if (qia.E0) {
            i2 = 2131742924;
        } else {
            i2 = 2131742925;
        }
        a8Var4.setSubtext(xd6.M0(i2, null));
        ed2 ed2Var5 = this.T2;
        if (ed2Var5 != null && !ed2Var5.k() && DictationAsr.G()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.i3;
        a8Var5.setVisibility(i3);
        boolean a = ab6.a();
        this.j3.a(a, false);
        if (a) {
            i4 = 2131744956;
        } else {
            i4 = 2131744957;
        }
        a8Var5.setSubtext(xd6.M0(i4, null));
        H1();
        boolean H0 = H0();
        a8 a8Var6 = this.r3;
        a8 a8Var7 = this.f3;
        a8 a8Var8 = this.n3;
        a8 a8Var9 = this.o3;
        if (H0) {
            a8Var6.setVisibility(0);
            a8Var7.setVisibility(0);
            if (j1()) {
                a8Var8.setVisibility(0);
                a8Var9.setVisibility(8);
            } else if (this.T2.k()) {
                a8Var8.setVisibility(8);
                a8Var9.setVisibility(8);
            } else {
                a8Var8.setVisibility(0);
            }
            if (h1()) {
                a8Var8.setVisibility(8);
                a8Var7.setVisibility(8);
            }
            if (this.T2.c() && !this.T2.k()) {
                a8Var9.setVisibility(0);
            } else {
                a8Var9.setVisibility(8);
            }
            r7Var2.setVisibility(8);
            boolean z4 = this.T2.w;
            hb5 hb5Var = this.W2;
            hb5Var.f = z4;
            hb5Var.d = 1.0f;
            hb5Var.invalidateSelf();
            boolean z5 = this.T2.w;
            z75 z75Var = this.x3;
            if (z5) {
                if (z75Var == null) {
                    z75 z75Var2 = new z75(this, (byte) 6);
                    this.x3 = z75Var2;
                    hl.e3(z75Var2, 1000L);
                }
                a8Var8.setText(xd6.M0(2131742967, null));
            } else {
                if (z75Var != null) {
                    hl.r(z75Var);
                    this.x3 = null;
                }
                a8Var8.setText(xd6.M0(2131742992, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.j(xd6.M0(2131743078, null), 2131232361, null);
            } else {
                a8Var9.j(xd6.M0(2131743080, null), 2131232360, null);
            }
            J1();
        } else {
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !H0()) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && ((this.T2.c() || z2) && !this.T2.k())) {
                if (z2) {
                    r7Var2.setVisibility(8);
                    a8Var9.setVisibility(0);
                    a8Var9.j(xd6.M0(2131743078, null), 2131232361, null);
                    a8Var9.setContentDescription(xd6.M0(2131743078, null));
                } else {
                    a8Var9.j(xd6.M0(2131743080, null), 2131232360, null);
                    a8Var9.setContentDescription(xd6.M0(2131743080, null));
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
        boolean H02 = H0();
        a8 a8Var10 = this.m3;
        if (H02 && this.T2.b.can_change_join_muted && !h1()) {
            a8Var10.setVisibility(0);
        } else {
            a8Var10.setVisibility(8);
        }
        if (h1() && ((ed2Var = this.T2) == null || (groupCall = ed2Var.b) == null || !groupCall.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        r7Var.Q(4, z3);
        this.g3.setVisibility(0);
        int visibility = a8Var7.getVisibility();
        TextView textView = this.v3;
        if (visibility != 0 && a8Var10.getVisibility() != 0 && a8Var.getVisibility() != 0 && a8Var9.getVisibility() != 0 && a8Var8.getVisibility() != 0 && a8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.d2;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.U2) && !j1() && this.u2 != null) {
            l5Var.setVisibility(0);
            long B1 = a77.B1(this.u2);
            boolean D = ig3.D(B1);
            int i7 = k5Var.a;
            if (D) {
                M0 = ef7.s1(i7).X1(Long.valueOf(B1));
            } else {
                M0 = ef7.s1(i7).M0(Long.valueOf(-B1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.S2;
        if (chat3 != null && !gd2.W(chat3) && j1() && a8Var.getVisibility() == 8) {
            r7Var.setVisibility(8);
        } else {
            r7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.a3;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != hl.M(96.0f)) {
            layoutParams.rightMargin = hl.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.u3.getLayoutParams()).rightMargin = 0;
        this.H1.setTitleRightMargin(hl.M(48.0f) << 1);
    }

    public final int G0() {
        ua5 ua5Var = this.J1;
        int childCount = ua5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ua5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void G1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.G1():void");
    }

    @Override
    public final void H() {
        LaunchActivity launchActivity;
        ed2 ed2Var;
        ed2 ed2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.R3;
        ArrayList arrayList2 = this.S3;
        h95 h95Var = this.T3;
        if (h95Var != null) {
            if (this.i4 != null) {
                this.J1.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((mc5) arrayList2.get(i)).f();
                h95Var.removeView((View) arrayList2.get(i));
                ((mc5) arrayList2.get(i)).e();
                ((mc5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (h95Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(h95Var);
            }
        }
        ab6 ab6Var = this.l3;
        if (ab6Var.d) {
            ab6Var.d = false;
            Thread thread = ab6Var.e;
            if (thread != null) {
                thread.interrupt();
                ab6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.H();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (s5 == this) {
            s5 = null;
        }
        t5 = false;
        VoIPService.audioLevelsCallback = null;
        tc5.k(getContext());
        ed2 ed2Var3 = this.T2;
        if (ed2Var3 != null) {
            ArrayList arrayList3 = ed2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            ed2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.o2 && (launchActivity = this.b2) != null && !launchActivity.isFinishing() && (ed2Var = this.T2) != null) {
            LaunchActivity launchActivity2 = this.b2;
            k5 k5Var = this.n1;
            long j = ed2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ed2Var2 = sharedInstance.groupCall) != null && (groupCall = ed2Var2.b) != null && groupCall.id == j) {
                T0(launchActivity2, k5Var, null, null, false, null);
            } else {
                lq7.e().a(new la5(j, launchActivity2, k5Var), lq7.u2);
            }
        }
    }

    public final boolean H0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            ed2 ed2Var = this.T2;
            if (ed2Var != null && (groupCall = ed2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return gd2.w(14, this.S2);
    }

    public final void H1() {
        boolean z;
        long j;
        String str;
        ed2 ed2Var;
        if (this.l3 != null) {
            int i = 0;
            if (ab6.a() && (ed2Var = this.T2) != null && !ed2Var.k() && s5 == this) {
                z = true;
            } else {
                z = false;
            }
            ab6 ab6Var = this.l3;
            if (z) {
                if (!ab6Var.d) {
                    final ab6 ab6Var2 = this.l3;
                    Context context = getContext();
                    int i2 = this.n1.a;
                    TLRPC.Chat chat = this.S2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!ab6Var2.d) {
                        ab6Var2.d = true;
                        final cn3 Y = DictationAsr.Y(vn3.c(context, j));
                        boolean y = DictationAsr.y();
                        ab6Var2.c = y;
                        if (y) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.y()) {
                                DictationLid.a(context);
                            }
                        }
                        StringBuilder sb = new StringBuilder("live captions: ");
                        sb.append(Y);
                        if (ab6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        ls2.w(sb, str, "Dictation");
                        DictationAsr.l0((an3) Y.b, false, new bn3() {
                            @Override
                            public final void a(boolean z2) {
                                ab6 ab6Var3 = ab6.this;
                                cn3 cn3Var = Y;
                                if (!ab6Var3.d) {
                                    return;
                                }
                                if (!z2) {
                                    ab6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new f66(ab6Var3, cn3Var, (byte) 5), "LiveCaptions");
                                ab6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (ab6Var.d) {
                ab6 ab6Var3 = this.l3;
                if (ab6Var3.d) {
                    ab6Var3.d = false;
                    Thread thread = ab6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        ab6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                db6 db6Var = this.k3;
                db6Var.getClass();
                ArrayList arrayList = new ArrayList(db6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cb6 cb6Var = (cb6) obj;
                    db6Var.a.remove(cb6Var);
                    db6Var.removeView(cb6Var);
                }
            }
        }
    }

    public final void I0() {
        if (this.K3) {
            this.K3 = false;
            hl.r(this.q4);
        }
        if (this.L3) {
            this.L3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.v1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void I1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.I1(int, boolean):void");
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.J0():void");
    }

    public final void J1() {
        if (this.T2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.n1.a).getCurrentTime();
        ed2 ed2Var = this.T2;
        int i = currentTime - ed2Var.b.record_start_date;
        boolean z = ed2Var.w;
        a8 a8Var = this.n3;
        if (z) {
            a8Var.setSubtext(hl.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
        }
    }

    public final void K0() {
        this.y1.setTranslationY((-this.w3.d()) + this.b.getPaddingBottom());
        this.z1.invalidate();
        Q0();
        P0();
        N0();
        O0();
        R0();
        this.o1.setAlpha(1.0f - this.o5.e);
        L0();
        M0();
    }

    public final void K1(boolean z) {
        float interpolation;
        float f;
        aa5 aa5Var = this.K1;
        if ((aa5Var == null || this.T2 != null) && this.Q2 == null) {
            this.P2 = 1.0f;
            this.O2 = 1.0f;
            if (aa5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            z85 z85Var = this.o4;
            hl.r(z85Var);
            z85Var.run();
            ed2 ed2Var = this.T2;
            ua5 ua5Var = this.J1;
            if (ed2Var != null && !ed2Var.k()) {
                ua5Var.setVisibility(0);
            } else {
                ua5Var.setVisibility(4);
            }
            boolean W = gd2.W(this.S2);
            a8 a8Var = this.r3;
            if (W) {
                a8Var.setText(xd6.M0(2131743132, null));
            } else {
                a8Var.setText(xd6.M0(2131743039, null));
            }
        }
        float f2 = this.O2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (v43.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.P2 = 1.0f;
            f = 1.0f;
        } else {
            v43 v43Var = v43.f;
            this.P2 = v43Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * v43Var.getInterpolation(this.O2 / 0.6f);
            f = this.O2 / 0.6f;
        }
        E1(true);
        float f3 = 1.0f - f;
        aa5Var.setAlpha(f3);
        this.N1.setAlpha(f);
        this.P1.setAlpha(f);
        ta5 ta5Var = this.O1;
        ta5Var.setAlpha(f);
        ta5Var.setScaleX(interpolation);
        ta5Var.setScaleY(interpolation);
        y95 y95Var = this.M1;
        y95Var.setScaleX(f3);
        y95Var.setScaleY(f3);
        y95Var.setAlpha(f3);
        this.L1.setAlpha(f3);
        this.b3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != aa5Var.getVisibility()) {
            aa5Var.setVisibility(i);
            y95Var.setVisibility(i);
        }
    }

    public final void L0() {
        int i;
        float f = this.w3.b.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        u95 u95Var = this.y1;
        u95Var.setAlpha(f);
        t95 t95Var = this.z1;
        t95Var.setAlpha(f);
        if (u95Var.getVisibility() != i) {
            u95Var.setVisibility(i);
            t95Var.setVisibility(i);
            if (i == 8) {
                r95 r95Var = this.A1;
                if (r95Var.isFocused()) {
                    r95Var.clearFocus();
                }
            }
        }
    }

    public final void L1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        nqc nqcVar = this.s1;
        if (nqcVar != null && nqcVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            u85 u85Var = this.o1;
            boolean z5 = false;
            if (sharedInstance == null) {
                nqcVar.c(2131232443, -1, 0, 0.3f, true, xd6.M0(2131743081, null), false, z);
                if (!gd2.t0(this.S2) && (!gd2.N(this.S2) || !gd2.w(3, this.S2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                mb5 mb5Var = (mb5) u85Var.c.get(nqcVar);
                if (mb5Var != null) {
                    mb5Var.d.a(z4, z);
                    nqcVar.setEnabled(z4);
                }
                nqcVar.b(true, false);
                return;
            }
            mb5 mb5Var2 = (mb5) u85Var.c.get(nqcVar);
            if (mb5Var2 != null) {
                mb5Var2.d.a(true, z);
                nqcVar.setEnabled(true);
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
                nqcVar.c(2131230919, -1, 0, 0.1f, true, xd6.M0(2131743147, null), false, z);
            } else if (z3) {
                nqcVar.c(2131230927, -1, 0, 0.3f, true, xd6.M0(2131742883, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                nqcVar.c(2131230922, -1, 0, 0.1f, true, xd6.M0(2131743145, null), false, z);
            } else {
                nqcVar.c(2131230927, -1, 0, 0.1f, true, xd6.M0(2131742883, null), false, z);
            }
            nqcVar.b(z3, z);
            Z0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.T1 != i) {
                this.T1 = i;
                hl.M3(this.U1, i);
            }
            nqc nqcVar2 = this.q1;
            if (nqcVar2.getVisibility() == 0) {
                nqcVar2.c(0, -1, 0, 1.0f, true, X0(Z0()), false, z);
                if (Z0() != 1) {
                    z5 = true;
                }
                nqcVar2.b(z5, z);
            }
        }
    }

    public final void M0() {
        int i;
        w79 w79Var = this.D1;
        if (w79Var != null) {
            float f = this.w3.b.a * this.p5.e;
            w79Var.setAlpha(f);
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            if (this.D1.getVisibility() != i) {
                this.D1.setVisibility(i);
                if (i == 8) {
                    this.D1.k();
                }
            }
            w79 w79Var2 = this.D1;
            if (!w79Var2.O0 && f == 1.0f) {
                w79Var2.O0 = true;
            }
        }
    }

    public final void M1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.M1(boolean, boolean):void");
    }

    public final void N0() {
        boolean z = v5;
        u85 u85Var = this.o1;
        if (z) {
            u85Var.setTranslationX(0.0f);
            u85Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fm0 fm0Var = this.o5;
        if (z2) {
            u85Var.setTranslationX(fm0Var.e * hl.M(94.0f));
            u85Var.setTranslationY(0.0f);
            return;
        }
        u85Var.setTranslationX(0.0f);
        u85Var.setTranslationY(fm0Var.e * hl.M(94.0f));
    }

    public final void N1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        fa5 fa5Var = this.H1;
        if (fa5Var != null && this.T2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.T2.P.m(); i2++) {
                long j = this.T2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.P.f(j);
                if (!groupCallParticipant.self) {
                    h95 h95Var = this.T3;
                    h95Var.getClass();
                    if (h95Var.x.get(a77.B1(groupCallParticipant.peer)) <= 0 && this.r4.get(j, 0) != 1) {
                        long B1 = a77.B1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = ef7.s1(i4).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = ef7.s1(i4).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(jfc.k(user, true), new xbc(hl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new xbc(hl.o()), 0);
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
                String J0 = xd6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                fa5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            xpa subtitleTextView = fa5Var.getSubtitleTextView();
            if (j1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(xd6.G(this.T2.b.participants_count + ((!this.I1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.m4) {
                this.m4 = z;
                fa5Var.invalidate();
                float f3 = 0.0f;
                fa5Var.getSubtitleTextView().setPivotX(0.0f);
                fa5Var.getSubtitleTextView().setPivotY(fa5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = fa5Var.getSubtitleTextView().animate();
                if (this.m4) {
                    f = 0.98f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (this.m4) {
                    f2 = 0.9f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!this.m4) {
                    f3 = 1.0f;
                }
                scaleY.alpha(f3).setDuration(150L);
                hl.S3(fa5Var.getAdditionalSubtitleTextView(), this.m4);
            }
        }
    }

    public final void O0() {
        boolean z = v5;
        d95 d95Var = this.e4;
        if (z) {
            d95Var.setTranslationX(0.0f);
            d95Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fm0 fm0Var = this.o5;
        if (z2) {
            d95Var.setTranslationX(fm0Var.e * hl.M(94.0f));
            d95Var.setTranslationY(0.0f);
            return;
        }
        d95Var.setTranslationX(0.0f);
        d95Var.setTranslationY(fm0Var.e * hl.M(94.0f));
    }

    public final void O1(boolean z) {
        ed2 ed2Var = this.T2;
        y85 y85Var = this.X2;
        if (ed2Var == null) {
            if (gd2.W(this.S2)) {
                y85Var.b(xd6.M0(2131743106, null), z);
                return;
            } else {
                y85Var.b(xd6.M0(2131742985, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ed2Var.b.title);
        fa5 fa5Var = this.H1;
        if (!isEmpty) {
            if (!this.T2.b.title.equals(fa5Var.getTitle())) {
                ed2 ed2Var2 = this.T2;
                fa5 fa5Var2 = this.H1;
                if (z) {
                    fa5Var2.N(ed2Var2.b.title, true, 180L, null);
                    fa5Var.getTitleTextView().setOnClickListener(new x75(this, (byte) 7));
                } else {
                    fa5Var2.setTitle(ed2Var2.b.title);
                }
                y85Var.b(this.T2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.S2;
            if (chat != null && !chat.title.equals(fa5Var.getTitle())) {
                TLRPC.Chat chat2 = this.S2;
                fa5 fa5Var3 = this.H1;
                if (z) {
                    fa5Var3.N(chat2.title, true, 180L, null);
                    fa5Var.getTitleTextView().setOnClickListener(new x75(this, (byte) 8));
                } else {
                    fa5Var3.setTitle(chat2.title);
                }
                if (gd2.W(this.S2)) {
                    if (j1()) {
                        y85Var.b(this.S2.title, z);
                    } else {
                        y85Var.b(xd6.M0(2131743091, null), z);
                    }
                } else {
                    y85Var.b(xd6.M0(2131742950, null), z);
                }
            } else if (this.S2 == null) {
                fa5Var.setTitle(xd6.M0(2131751780, null));
                y85Var.b(xd6.M0(2131751780, null), z);
            }
        }
        xpa titleTextView = fa5Var.getTitleTextView();
        if (this.T2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new ib5(titleTextView));
                TextView textView = y85Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ib5(textView), (Drawable) null);
                TextView nextTextView = y85Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ib5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            y85Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            y85Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void P0() {
        float M;
        int i;
        float f = this.q5.f;
        k7d k7dVar = this.w3;
        float f2 = -((k7dVar.d() - this.b.getPaddingBottom()) + f + (hl.M(68.0f) * this.p5.e) + hl.M(10.0f));
        if (v5) {
            M = (1.0f - this.r5.e) * hl.M(-91.0f);
        } else if (u5) {
            M = 0.0f;
        } else {
            M = ((this.o5.e * hl.M(94.0f)) - (hl.M(104.0f) * this.T3.c)) - hl.M(91.0f);
        }
        float S1 = hl.S1(M, f2, k7dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.s2) + S1) - this.t0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - hl.M(250.0f));
        db6 db6Var = this.k3;
        if (db6Var != null) {
            i = db6Var.getContentHeight();
            db6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f3 = i;
        gc5 gc5Var = this.V1;
        gc5Var.setTranslationY(S1 - f3);
        gc5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void P1() {
        float f;
        a21 a21Var;
        boolean z;
        if (this.F != null) {
            int M = hl.M(74.0f);
            float f2 = this.s2 - M;
            if (this.t0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.t0) - hl.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.t0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.F;
            fa5 fa5Var = this.H1;
            frameLayout.setTranslationY(hl.S1(((-frameLayout.getTop()) - this.F.getHeight()) + paddingTop + hl.M(10.0f), fa5Var.getY() + (-this.F.getTop()) + fa5Var.getHeight(), f));
            w21 w21Var = w21.x;
            if (w21Var != null && (a21Var = w21Var.e) != null && a21Var.getParent() != null && a21Var.getParent().getParent() == this.F) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                a21Var.setTop(z);
            }
        }
    }

    public final void Q0() {
        if (this.D1 != null) {
            this.D1.setTranslationY((-this.w3.d()) + this.b.getPaddingBottom() + ((-this.p5.e) * hl.M(64.0f)));
        }
    }

    public final void R0() {
        boolean z;
        float f = this.p5.e;
        float S1 = hl.S1(0.25f, 1.0f, f);
        ImageView imageView = this.C1;
        imageView.setScaleX(S1);
        imageView.setScaleY(hl.S1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float S12 = hl.S1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.B1;
        imageView2.setScaleX(S12);
        imageView2.setScaleY(hl.S1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    @Override
    public final ArrayList S() {
        return new ArrayList();
    }

    public final void S0() {
        mc5 mc5Var = this.O4;
        if (mc5Var != null) {
            mc5Var.a.setRoundCorners(hl.M(8.0f));
            mc5 mc5Var2 = this.O4;
            mc5Var2.h = false;
            mc5Var2.j(false);
            this.O4.invalidate();
            this.T3.invalidate();
        }
        be5 be5Var = this.M4;
        if (be5Var != null && !this.Q4 && be5Var.getParent() != null) {
            this.b.removeView(this.M4);
        }
        be5 be5Var2 = this.M4;
        if (be5Var2 != null) {
            be5Var2.setProgressToAvatarPreview(0.0f);
            this.M4.setAboutVisible(false);
            this.M4.getAvatarImageView().setAlpha(1.0f);
        }
        qb5 qb5Var = this.P4;
        if (qb5Var != null) {
            qb5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.M4 = null;
        this.N4 = null;
        this.P4 = null;
        this.O4 = null;
    }

    public final void U0(boolean z) {
        if (!this.R4 && this.Y3) {
            if (z) {
                this.R4 = true;
                t1(false, this.M4);
                return;
            }
            S0();
            this.b.removeView(this.X3);
            this.X3 = null;
            this.s4.setVisibility(8);
            this.b.invalidate();
            this.Y3 = false;
            this.R1.X = true;
            this.J1.invalidate();
            this.U3.setVisibility(8);
            if (this.l2) {
                this.l2 = false;
                E0(true);
            }
            J0();
        }
    }

    public final void V0(int[] iArr, int i) {
        if (j1()) {
            int i2 = xrb.Bh;
            iArr[0] = xrb.w0(null, i2, false);
            iArr[1] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.Ch, false), xrb.w0(null, xrb.qh, false));
            iArr[2] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.bh, false), xrb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = xrb.w0(null, xrb.Ah, false);
            iArr[1] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.ph, false), xrb.w0(null, xrb.qh, false));
            iArr[2] = xrb.w0(null, xrb.oh, false);
        } else if (i == 1) {
            iArr[0] = xrb.w0(null, xrb.xh, false);
            iArr[1] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.sh, false), xrb.w0(null, xrb.th, false));
            iArr[2] = xrb.w0(null, xrb.rh, false);
        } else if (i1(i)) {
            iArr[0] = xrb.w0(null, xrb.bi, false);
            iArr[1] = xrb.w0(null, xrb.ci, false);
            iArr[2] = xrb.w0(null, xrb.di, false);
        } else {
            int i3 = xrb.Bh;
            iArr[0] = xrb.w0(null, i3, false);
            iArr[1] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.Dh, false), xrb.w0(null, xrb.Eh, false));
            iArr[2] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.bh, false), xrb.w0(null, i3, false));
        }
        if (i1(i)) {
            iArr[3] = fn2.f(0.5f, xrb.w0(null, xrb.Zh, false), xrb.w0(null, xrb.bi, false));
        } else if (i == 1) {
            iArr[3] = fn2.f(0.75f, xrb.w0(null, xrb.sh, false), fn2.f(0.5f, xrb.w0(null, xrb.wh, false), xrb.w0(null, xrb.yh, false)));
        } else {
            iArr[3] = fn2.f(0.5f, xrb.w0(null, xrb.Ah, false), xrb.w0(null, xrb.zh, false));
        }
    }

    public final void W0(fd2 fd2Var) {
        fd2 fd2Var2;
        if (fd2Var == null) {
            this.b2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            h95 h95Var = this.T3;
            if (h95Var.r != null) {
                return;
            }
            boolean z = v5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.i4;
            ua5 ua5Var = this.J1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    ua5Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                    this.i4 = null;
                }
                ArrayList arrayList = new ArrayList();
                ud5 ud5Var = this.g4;
                ArrayList arrayList2 = this.R3;
                ArrayList arrayList3 = this.S3;
                if (fd2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        mc5 mc5Var = (mc5) arrayList3.get(i2);
                        sb5 sb5Var = mc5Var.c;
                        if (sb5Var != null) {
                            sb5Var.setRenderer(null);
                            qb5 qb5Var = mc5Var.d;
                            if (qb5Var != null) {
                                qb5Var.setRenderer(null);
                            }
                            sb5 sb5Var2 = mc5Var.e;
                            if (sb5Var2 != null) {
                                sb5Var2.setRenderer(null);
                            }
                            arrayList.add(mc5Var.x);
                            mc5Var.b(false);
                            mc5Var.animate().alpha(0.0f).setListener(new ea5(this, mc5Var, (byte) 0));
                        }
                    }
                    this.F4 = false;
                    ud5Var.H(this.f4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        mc5 mc5Var2 = (mc5) arrayList3.get(i3);
                        if (mc5Var2.e != null && ((fd2Var2 = mc5Var2.x) == null || !fd2Var2.equals(fd2Var))) {
                            arrayList.add(mc5Var2.x);
                            mc5Var2.b(false);
                            qb5 qb5Var2 = mc5Var2.d;
                            if (qb5Var2 != null) {
                                qb5Var2.setRenderer(null);
                            }
                            sb5 sb5Var3 = mc5Var2.c;
                            if (sb5Var3 != null) {
                                sb5Var3.setRenderer(null);
                            }
                            mc5Var2.animate().alpha(0.0f).setListener(new ea5(this, mc5Var2, (byte) 1));
                        }
                    }
                    this.F4 = true;
                    ud5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        hl.d3(new vf4(this, arrayList, (byte) 21));
                    }
                }
                ViewTreeObserver viewTreeObserver = ua5Var.getViewTreeObserver();
                ip1 ip1Var = new ip1(this, fd2Var, !h95Var.b);
                this.i4 = ip1Var;
                viewTreeObserver.addOnPreDrawListener(ip1Var);
                return;
            }
            if (onPreDrawListener != null) {
                ua5Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            if (fd2Var != null) {
                d95 d95Var = this.e4;
                if (d95Var.getVisibility() != 0) {
                    d95Var.setVisibility(0);
                    rb5 rb5Var = this.h4;
                    rb5Var.G(d95Var, false);
                    this.l2 = true;
                    if (!h95Var.b) {
                        ArrayList arrayList4 = rb5Var.e;
                        e76 e76Var = (e76) d95Var.getLayoutManager();
                        if (e76Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((fd2) arrayList4.get(i)).equals(fd2Var)) {
                                    e76Var.g1(i, hl.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = ua5Var.getViewTreeObserver();
                    z zVar = new z(this, fd2Var, (byte) 3);
                    this.i4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                h95Var.h(fd2Var);
                hl.W3(d95Var);
            } else if (ua5Var.getVisibility() != 0) {
                ua5Var.setVisibility(0);
                E0(false);
                this.l2 = true;
                ViewTreeObserver viewTreeObserver3 = ua5Var.getViewTreeObserver();
                ja5 ja5Var = new ja5(this, (byte) 0);
                this.i4 = ja5Var;
                viewTreeObserver3.addOnPreDrawListener(ja5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = ua5Var.getViewTreeObserver();
                ja5 ja5Var2 = new ja5(this, (byte) 1);
                this.i4 = ja5Var2;
                viewTreeObserver4.addOnPreDrawListener(ja5Var2);
            }
        }
    }

    public final int Z0() {
        Integer num = this.n5;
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

    public final long a1() {
        TLRPC.Chat chat = this.S2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void b1(boolean z) {
        boolean z2;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.n1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(a1()));
        if (M0 != null && !gd2.t0(M0)) {
            TLRPC.ChatFull N0 = ef7.s1(i2).N0(a1());
            String K = gd2.K(this.S2, false);
            if (!TextUtils.isEmpty(K)) {
                str = uv6.p(ef7.s1(i2).N2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = ef7.l1(this.S2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new xi1(this, N0, z, (byte) 4));
                return;
            }
            p1(null, str, true, z);
        } else if (this.T2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                ed2 ed2Var = this.T2;
                exportgroupcallinvite.call = ed2Var.h(ed2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new g85(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView d1() {
        if (!v5) {
            h95 h95Var = this.T3;
            if (h95Var.b) {
                return h95Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.c2;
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
        fd2 fd2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = lq7.v2;
        ua5 ua5Var = this.J1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            ed2 ed2Var = this.T2;
            if (ed2Var != null && ed2Var.b.id == l.longValue()) {
                ed2 ed2Var2 = this.T2;
                if (ed2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.m2 > 0L ? 1 : (this.m2 == 0L ? 0 : -1));
                k5 k5Var = this.n1;
                if (i9 == 0 && (((b2 = this.z3) == 7 || b2 == 5 || b2 == 6) && !ed2Var2.k())) {
                    try {
                        Intent intent = new Intent(this.b2, VoIPService.class);
                        intent.putExtra("chat_id", a1());
                        intent.putExtra("createGroupCall", false);
                        intent.putExtra("hasFewPeers", this.U2);
                        intent.putExtra("peerChannelId", this.R2.channel_id);
                        intent.putExtra("peerChatId", this.R2.chat_id);
                        intent.putExtra("peerUserId", this.R2.user_id);
                        intent.putExtra("hash", this.V2);
                        intent.putExtra("peerAccessHash", this.R2.access_hash);
                        intent.putExtra("is_outgoing", true);
                        intent.putExtra("start_incall_activity", false);
                        intent.putExtra("account", k5Var.a);
                        intent.putExtra("scheduleDate", this.c4);
                        this.b2.startService(intent);
                    } catch (Throwable th) {
                        ed4.g(th, true);
                    }
                    this.m2 = SystemClock.elapsedRealtime();
                    hl.e3(new z75(this, (byte) 3), 3000L);
                }
                if (j1() && !this.T2.k()) {
                    if (!this.o2) {
                        this.o2 = true;
                        dismiss();
                        return;
                    }
                    return;
                }
                if (!this.n2 && VoIPService.getSharedInstance() != null) {
                    this.T2.b(false);
                    e1();
                    VoIPService.getSharedInstance().playConnectedSound();
                }
                F1();
                int childCount = ua5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = ua5Var.getChildAt(i10);
                    if (childAt instanceof be5) {
                        ((be5) childAt).a(true, false);
                    }
                }
                if (this.M4 != null) {
                    this.l2 = true;
                } else {
                    E0(true);
                }
                N1();
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.z3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                M1(true, booleanValue);
                O1(true);
                if (z && ((b = this.z3) == 1 || b == 0)) {
                    d1().j(38, 0L, null);
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().playAllowTalkSound();
                    }
                }
                if (objArr.length >= 4) {
                    Long l2 = (Long) objArr[3];
                    long longValue = l2.longValue();
                    if (longValue != 0) {
                        if (!h1() || (sharedInstance = VoIPService.getSharedInstance()) == null || longValue != sharedInstance.convertingFromCallWithUserId) {
                            try {
                                ArrayList arrayList = ef7.s1(k5Var.a).y;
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
                            if (ig3.D(longValue)) {
                                TLRPC.User X1 = ef7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.T2.b.participants_count < 250 || jfc.y(X1) || X1.verified || i8 != 0) {
                                        d1().k(0L, 44, X1, this.S2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = ef7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.T2.b.participants_count < 250 || !gd2.r0(M02) || M02.verified || i8 != 0) {
                                    d1().k(0L, 44, M02, this.S2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == lq7.x2) {
            h95 h95Var = this.T3;
            if (h95Var.b && this.T2 != null) {
                boolean c = h95Var.c();
                ed2 ed2Var3 = this.T2;
                if (ed2Var3 != null && h95Var.b && (fd2Var = h95Var.e) != null && ed2Var3.d.f(a77.B1(fd2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    fd2 fd2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.j2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        fd2 fd2Var3 = (fd2) arrayList2.get(i8);
                        if (this.T2.P.g(a77.B1(fd2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = fd2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && h95Var.d != a77.B1(groupCallParticipant3.peer)) {
                                fd2Var2 = fd2Var3;
                            }
                        }
                        i8++;
                    }
                    if (fd2Var2 != null) {
                        W0(fd2Var2);
                    }
                }
            }
            h95Var.setVisibleParticipant(true);
            N1();
        } else if (i == lq7.Q4) {
            x1(((Float) objArr[0]).floatValue());
        } else if (i == lq7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (gd2.W(this.S2)) {
                        M0 = xd6.M0(2131743096, null);
                    } else {
                        M0 = xd6.M0(2131742963, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = b00.k(new StringBuilder(xd6.M0(2131751062, null)), "\n", str);
                } else if (gd2.W(this.S2)) {
                    M0 = xd6.M0(2131743122, null);
                } else {
                    M0 = xd6.M0(2131743014, null);
                }
                AlertDialog$Builder K = jj.K(getContext(), xd6.M0(2131742950, null), M0);
                K.i(new f85(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        } else if (i == lq7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == a1()) {
                F1();
                M1(isShowing(), false);
            }
            long B1 = a77.B1(this.u2);
            ed2 ed2Var4 = this.T2;
            if (ed2Var4 != null && chatFull.id == (-B1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ed2Var4.d.f(B1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                E0(true);
                hl.W3(ua5Var);
                if (this.u4 != null) {
                    while (i8 < this.u4.getChildCount()) {
                        View childAt2 = this.u4.getChildAt(i8);
                        if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            a8 a8Var = (a8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743150;
                            } else {
                                i5 = 2131743060;
                            }
                            String M03 = xd6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232051;
                            } else {
                                i6 = 2131232193;
                            }
                            a8Var.j(M03, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == lq7.u1) {
            if (((Long) objArr[0]).longValue() == a1()) {
                F1();
                M1(isShowing(), false);
            }
        } else if (i == lq7.A2) {
            int childCount2 = ua5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                ub9 H = ua5Var.H(ua5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof be5) {
                        be5 be5Var = (be5) view;
                        if (be5Var.getParticipant() != null) {
                            be5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == lq7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = a77.B1(this.u2);
            if (this.T2 != null && B12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(B12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                E0(true);
                hl.W3(ua5Var);
                if (this.u4 != null) {
                    while (i8 < this.u4.getChildCount()) {
                        View childAt3 = this.u4.getChildAt(i8);
                        if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            a8 a8Var2 = (a8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743151;
                            } else {
                                i3 = 2131743061;
                            }
                            String M04 = xd6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232051;
                            } else {
                                i4 = 2131232193;
                            }
                            a8Var2.j(M04, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == lq7.j0) {
            E0(true);
            hl.W3(ua5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = ef7.s5;
            if ((intValue & 16) != 0) {
                E0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            hl.W3(ua5Var);
        } else if (i == lq7.y2) {
            da5 da5Var = this.t2;
            if (da5Var != null) {
                da5Var.a(true, true);
            }
            F1();
        } else if (i == lq7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            za5 za5Var = this.i2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            za5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.b2;
        launchActivity.a1.remove(this.n4);
        this.b2.setRequestedOrientation(-1);
        t5 = false;
        uf5 uf5Var = this.y3;
        if (uf5Var != null) {
            uf5Var.dismiss();
        }
        this.l2 = true;
        lq7.e().k(lq7.E2, new Object[0]);
        k5 k5Var = this.n1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        lq7.f(i).n(this, lq7.M0);
        lq7.f(i2).n(this, lq7.v2);
        lq7.f(i2).n(this, lq7.T);
        lq7.f(i2).n(this, lq7.u1);
        lq7.f(i2).n(this, lq7.A2);
        lq7.f(i2).n(this, lq7.E0);
        lq7.f(i2).n(this, lq7.j0);
        lq7.f(i2).n(this, 2);
        lq7.f(i2).n(this, lq7.y2);
        lq7.f(i2).n(this, lq7.x2);
        lq7.f(i2).n(this, lq7.T3);
        lq7.e().n(this, lq7.Q4);
        lq7.e().n(this, lq7.C2);
        super.dismiss();
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (this.b2 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.b2.getSystemService("audio");
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                UndoView d1 = d1();
                if (z) {
                    i = 42;
                } else {
                    i = 43;
                }
                d1.j(i, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e1() {
        VoIPService sharedInstance;
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (!this.n2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.n2 = true;
            this.x2.addAll(this.T2.g);
            this.y2.addAll(this.j2);
            this.z2.addAll(this.T2.j);
            this.A2.addAll(this.T2.m);
            this.B2.addAll(this.T2.l);
            this.M3 = sharedInstance.getCallState();
            ed2 ed2Var = this.T2;
            if (ed2Var == null) {
                ed2 ed2Var2 = sharedInstance.groupCall;
                this.T2 = ed2Var2;
                this.h4.c = ed2Var2;
                this.T3.setGroupCall(ed2Var2);
                ed2Var = this.T2;
                this.g4.c = ed2Var;
            }
            gc5 gc5Var = this.V1;
            if (gc5Var != null) {
                gc5Var.G0(this.n1.a, ed2Var.h(false));
            }
            this.H1.setTitleRightMargin(hl.M(48.0f) << 1);
            ArrayList arrayList = this.T2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            ta5 ta5Var = this.O1;
            if (ta5Var != null && ta5Var.getVisibility() == 0) {
                this.t1.c(2131230921, -1, xrb.w0(null, xrb.uh, false), 0.3f, false, xd6.M0(2131743008, null), false, true);
                L1(true);
                if (gd2.W(this.S2)) {
                    i = 2131743125;
                } else {
                    i = 2131743024;
                }
                this.r3.setText(xd6.M0(i, null));
                ua5 ua5Var = this.J1;
                ua5Var.setVisibility(0);
                r7 r7Var = this.c3;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ua5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ua5Var, View.TRANSLATION_Y, hl.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ta5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ta5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ta5Var, property, 0.0f);
                xpa xpaVar = this.N1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(xpaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(xpaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(xpaVar, property, 0.0f);
                xpa xpaVar2 = this.P1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(xpaVar2, property2, 0.0f), ObjectAnimator.ofFloat(xpaVar2, property3, 0.0f), ObjectAnimator.ofFloat(xpaVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(v43.g);
                animatorSet.addListener(new ka5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void f1(long j, boolean z) {
        if (this.T2 != null) {
            k5 k5Var = this.n1;
            TLRPC.User X1 = ef7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                id[] idVarArr = {new id(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                ed2 ed2Var = this.T2;
                invitetogroupcall.call = ed2Var.h(ed2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new l85(this, j, idVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    hl.e3(new m85(this, idVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean g1() {
        float f;
        int M = hl.M(74.0f);
        float f2 = this.s2 - M;
        if (this.t0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.t0) / ((M - this.t0) - hl.M(14.0f)));
        } else {
            f = 0.0f;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean h1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            return true;
        }
        return false;
    }

    public final boolean j1() {
        ed2 ed2Var = this.T2;
        if (ed2Var != null && ed2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean k0() {
        t5 = true;
        lq7.e().k(lq7.E2, new Object[0]);
        tc5.k(getContext());
        return false;
    }

    public final void k1(LaunchActivity launchActivity, ed2 ed2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final dd2 dd2Var;
        if (view instanceof sb5) {
            W0(((sb5) view).getParticipant());
        } else if (view instanceof be5) {
            B1((be5) view);
        } else {
            boolean z2 = view instanceof tb5;
            Collection collection = null;
            gb5 gb5Var = this.I1;
            if (z2) {
                tb5 tb5Var = (tb5) view;
                if (tb5Var.getUser() != null) {
                    if (h1()) {
                        int i2 = i - gb5Var.n;
                        if (i2 >= 0 && i2 < this.T2.m.size()) {
                            l = (Long) this.T2.m.get(i - gb5Var.n);
                        } else {
                            int i3 = i - gb5Var.s;
                            if (i3 >= 0 && i3 < this.T2.l.size()) {
                                l = (Long) this.T2.l.get(i - gb5Var.s);
                            } else {
                                int i4 = i - gb5Var.f;
                                if (this.l2) {
                                    if (i4 >= 0) {
                                        ArrayList arrayList = this.z2;
                                        if (i4 < arrayList.size()) {
                                            l = (Long) arrayList.get(i4);
                                            z = false;
                                        }
                                    }
                                    l = null;
                                    z = false;
                                } else {
                                    if (i4 >= 0 && i4 < this.T2.j.size()) {
                                        l = (Long) this.T2.j.get(i4);
                                        z = false;
                                    }
                                    l = null;
                                    z = false;
                                }
                                if (z && (dd2Var = (dd2) this.T2.k.get(l)) != null) {
                                    jw5 I = jw5.I(this.c, this.J0, tb5Var);
                                    I.l(2131232137, xd6.M0(2131749206, null), new Runnable(this) {
                                        public final lb5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            dd2 dd2Var2 = dd2Var;
                                            final lb5 lb5Var = this.b;
                                            lb5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = dd2Var2.a;
                                                    ConnectionsManager.getInstance(lb5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            lb5 lb5Var2 = lb5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        lb5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        lb5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ed2 ed2Var2 = lb5Var.T2;
                                                    if (ed2Var2 != null) {
                                                        dd2Var2.b = false;
                                                        ed2Var2.k.put(l2, dd2Var2);
                                                        lb5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = dd2Var2.a;
                                                    ConnectionsManager.getInstance(lb5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            lb5 lb5Var2 = lb5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        lb5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        lb5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(dd2Var2.a));
                                                    ef7.s1(lb5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ed2 ed2Var3 = lb5Var.T2;
                                                    if (ed2Var3 != null) {
                                                        ed2Var3.j.remove(l2);
                                                        lb5Var.T2.n.remove(l2);
                                                        lb5Var.T2.k.remove(l2);
                                                        lb5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, dd2Var.a());
                                    I.b(2131232336, xd6.M0(2131749217, null), new Runnable(this) {
                                        public final lb5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            dd2 dd2Var2 = dd2Var;
                                            final lb5 lb5Var = this.b;
                                            lb5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = dd2Var2.a;
                                                    ConnectionsManager.getInstance(lb5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            lb5 lb5Var2 = lb5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        lb5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        lb5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ed2 ed2Var2 = lb5Var.T2;
                                                    if (ed2Var2 != null) {
                                                        dd2Var2.b = false;
                                                        ed2Var2.k.put(l2, dd2Var2);
                                                        lb5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = dd2Var2.a;
                                                    ConnectionsManager.getInstance(lb5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            lb5 lb5Var2 = lb5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        lb5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        lb5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(dd2Var2.a));
                                                    ef7.s1(lb5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ed2 ed2Var3 = lb5Var.T2;
                                                    if (ed2Var3 != null) {
                                                        ed2Var3.j.remove(l2);
                                                        lb5Var.T2.n.remove(l2);
                                                        lb5Var.T2.k.remove(l2);
                                                        lb5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(xrb.c0(hl.M(8.0f), hl.M(8.0f), this.w2.getColor()));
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
                    this.b2.N0(this.a);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", tb5Var.getUser().id);
                    if (tb5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.b2.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == gb5Var.x) {
                if (gd2.T(this.S2) && (chat = this.S2) != null && !chat.megagroup && gd2.t0(chat)) {
                    b1(false);
                    return;
                }
                k5 k5Var = this.n1;
                TLRPC.ChatFull N0 = ef7.s1(k5Var.a).N0(a1());
                if (N0 != null) {
                    this.q2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.S2;
                    ed2 ed2Var2 = this.T2;
                    uf5 uf5Var = new uf5(context, i5, chat2, N0, ed2Var2.d, ed2Var2.n);
                    this.y3 = uf5Var;
                    uf5Var.setOnDismissListener(new f85(this, (byte) 3));
                    uf5 uf5Var2 = this.y3;
                    uf5Var2.a2 = new q85(this);
                    uf5Var2.show();
                }
            } else if (i == gb5Var.y) {
                ed2 ed2Var3 = this.T2;
                if (ed2Var3 != null && ed2Var3.b != null) {
                    qfc qfcVar = new qfc(launchActivity, this.a, new i63());
                    ed2 ed2Var4 = this.T2;
                    if (ed2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(ed2Var4.e).map(new xz((byte) 8)).collect(Collectors.toSet());
                    }
                    qfcVar.s2.addAll(collection);
                    qfcVar.g1(false, true);
                    qfcVar.r2 = new z75(this, (byte) 9);
                    qfcVar.g1(false, true);
                    qfcVar.t2 = new af2(this, ed2Var, (byte) 25);
                    qfcVar.show();
                }
            } else if (i == gb5Var.E) {
                q1();
            }
        }
    }

    public final void l1(nx0 nx0Var, id idVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.q2) {
            e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
            if (eVar instanceof cv1) {
                boolean da = ((cv1) eVar).da();
                this.q2 = true;
                this.r2 = true;
                lg lgVar = new lg(nx0Var, editTextBoldCursor, z, idVar, (byte) 19);
                if (da) {
                    j = 200;
                } else {
                    j = 0;
                }
                hl.e3(lgVar, j);
                return;
            }
            this.q2 = true;
            this.r2 = true;
            if (nx0Var != null) {
                nx0Var.w0(true);
            } else if (idVar != null) {
                idVar.k(true);
            }
            if (z) {
                hl.e3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void n1() {
        w5 = true;
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((mc5) arrayList.get(i)).j(false);
        }
        sa5 sa5Var = this.E1;
        c0d c0dVar = sa5Var.w;
        if (c0dVar != null) {
            c0dVar.b(false);
        }
        sa5Var.G = true;
        this.A1.r();
    }

    public final void o1() {
        w5 = false;
        this.I1.f();
        d95 d95Var = this.e4;
        if (d95Var.getVisibility() == 0) {
            this.h4.G(d95Var, false);
        }
        if (v5) {
            this.g4.I(this.f4, false);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((mc5) arrayList.get(i)).j(true);
        }
        sa5 sa5Var = this.E1;
        c0d c0dVar = sa5Var.w;
        if (c0dVar != null) {
            c0dVar.b(true);
        }
        sa5Var.G = false;
        this.A1.s();
    }

    @Override
    public final void onAudioSettingsChanged() {
        L1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            x1(0.0f);
        }
        ua5 ua5Var = this.J1;
        if (ua5Var.getVisibility() == 0) {
            hl.W3(ua5Var);
        }
        d95 d95Var = this.e4;
        if (d95Var.getVisibility() == 0) {
            hl.W3(d95Var);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((mc5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        da5 da5Var = this.t2;
        if (da5Var != null) {
            da5Var.a(false, false);
        } else if (this.Y3) {
            U0(true);
        } else if (this.T3.b) {
            W0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((mc5) arrayList.get(i)).j(true);
        }
        da5 da5Var = this.t2;
        if (da5Var != null && VoIPService.getSharedInstance() != null) {
            da5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.b2;
        launchActivity.a1.add(this.n4);
    }

    @Override
    public final void onStateChanged(int i) {
        this.M3 = i;
        M1(isShowing(), false);
    }

    public final void p1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.p1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            RadialProgressView radialProgressView = this.X1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(xrb.w0(null, xrb.Fh, false));
            }
            r7 r7Var = this.b3;
            if (r7Var != null) {
                int i = xrb.Yg;
                r7Var.O(xrb.w0(null, i, false), false);
                r7Var.O(xrb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(xrb.w0(null, xrb.Vg, false));
            }
            int w0 = xrb.w0(null, xrb.Yg, false);
            A1(this.s3, w0);
            A1(this.t3, w0);
            A1(this.g3, w0);
            A1(this.h3, w0);
            A1(this.i3, w0);
            A1(this.r3, xrb.w0(null, xrb.mh, false));
            A1(this.e3, w0);
            A1(this.f3, w0);
            A1(this.m3, w0);
            A1(this.n3, w0);
            A1(this.o3, w0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void q1() {
        ed2 ed2Var = this.T2;
        if (ed2Var != null && ed2Var.b != null) {
            id idVar = new id(3, null, getContext());
            idVar.q(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.T2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new upc(this, idVar, exportgroupcallinvite, (byte) 1));
        }
    }

    public final void s1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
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
            k5 k5Var = this.n1;
            if (i19 > 0) {
                M0 = ef7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = ef7.s1(k5Var.a).M0(Long.valueOf(-j));
            }
            TLObject tLObject = M0;
            boolean z = true;
            if (i != 0 && i != 2 && i != 3) {
                if (i == 6) {
                    this.b2.N0(this.a);
                    Bundle bundle = new Bundle();
                    if (i19 > 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    this.b2.t0(new cv1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.b2.N0(this.a);
                    e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
                    if ((eVar instanceof cv1) && ((cv1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.b2.t0(new cv1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    I1(2, true);
                } else if (i == 9) {
                    cq5 cq5Var = this.a4;
                    if (cq5Var == null || !cq5Var.g()) {
                        TLRPC.User f = wec.h(k5Var.a).f();
                        cq5 cq5Var2 = new cq5(0, true, true);
                        this.a4 = cq5Var2;
                        cq5Var2.I = true;
                        cq5Var2.S = true;
                        cq5Var2.H = true;
                        cq5Var2.K = true;
                        cq5Var2.T = true;
                        cq5Var2.a = this.b2.N().getLastFragment();
                        cq5 cq5Var3 = this.a4;
                        wa5 wa5Var = new wa5(this, j);
                        this.b4 = wa5Var;
                        cq5Var3.b = wa5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        cq5Var3.n(z, new z75(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = jj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = xd6.M0(2131743412, null);
                    } else {
                        M02 = xd6.M0(2131751416, null);
                    }
                    String str7 = M02;
                    final id idVar = alertDialog$Builder.a;
                    idVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131743040;
                    } else {
                        i15 = 2131751419;
                    }
                    idVar.U = xd6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (ef7.s1(i20).N0(j2) == null) {
                            ef7.s1(i20).e3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = xrb.Yg;
                    vsb.X(editText2, i21, null);
                    if (i19 > 0) {
                        M03 = xd6.M0(2131743412, null);
                    } else {
                        M03 = xd6.M0(2131751416, null);
                    }
                    editText2.setHint(M03);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(xrb.T(context));
                    editText2.setMaxLines(4);
                    editText2.setRawInputType(147457);
                    editText2.setImeOptions(6);
                    if (i19 > 0) {
                        i16 = 70;
                    } else {
                        i16 = 255;
                    }
                    wh whVar = new wh(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r23] = whVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(xrb.w0(null, xrb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (xd6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, rwe.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (xd6.a0) {
                        i18 = hl.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = hl.M(8.0f);
                    if (xd6.a0) {
                        M = 0;
                    } else {
                        M = hl.M(24.0f);
                    }
                    editText2.setPadding(i18, M2, M, hl.M(8.0f));
                    editText2.addTextChangedListener(new xh(i16, numberTextView));
                    hl.U3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final lf lfVar = new lf(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(xd6.M0(2131745666, null), lfVar);
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    idVar.O = new we(editText2, (byte) 1);
                    frameLayout3.addView(editText2, rwe.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    hl.F3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                id idVar2 = idVar;
                                if (idVar2.isShowing()) {
                                    lfVar.u(idVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    idVar.j(xrb.w0(null, xrb.lh, false));
                    idVar.show();
                    idVar.o(xrb.w0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = jj.a;
                    if (ig3.D(j)) {
                        TLRPC.User X1 = ef7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = ef7.s1(i22).M0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131743059;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131743058;
                    }
                    String M04 = xd6.M0(i10, r15);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.S = M04;
                    LinearLayout i23 = jl9.i(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i24 = xrb.Yg;
                    vsb.X(editText3, i24, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (xd6.a0) {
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
                        i13 = 2131750646;
                        str5 = null;
                    } else {
                        str5 = null;
                        i13 = 2131743057;
                    }
                    editText3.setHint(xd6.M0(i13, str5));
                    editText3.setBackground(xrb.T(context2));
                    editText3.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        vsb.X(editText, i24, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (xd6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(xd6.M0(2131748778, null));
                        editText.setBackground(xrb.T(context2));
                        editText.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
                    } else {
                        editText = null;
                    }
                    hl.F3(editText3);
                    i23.addView(editText3, rwe.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        i23.addView(editText, rwe.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(i23);
                    EditText editText4 = editText;
                    ff ffVar = new ff(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(xd6.M0(2131745666, null), ffVar);
                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                    idVar2.O = new gf(editText3, editText4, (byte) 0);
                    idVar2.j(xrb.w0(null, xrb.lh, false));
                    idVar2.show();
                    idVar2.o(xrb.w0(null, i24, false));
                    hf hfVar = new hf(idVar2, ffVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(hfVar);
                    } else {
                        editText3.setOnEditorActionListener(hfVar);
                    }
                } else if (i == 5) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    d1().m(0L, tLObject, 35);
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
                    sharedInstance.setParticipantVolume(groupCallParticipant, gd2.H(groupCallParticipant));
                    UndoView d1 = d1();
                    if (i == i8) {
                        i9 = 31;
                    } else {
                        i9 = 36;
                    }
                    d1.k(0L, i9, tLObject, null, null, null);
                }
            } else if (i == 0) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    d1().k(0L, 30, tLObject, null, null, null);
                }
            } else {
                ?? alertDialog$Builder3 = new AlertDialog$Builder(getContext());
                int i25 = xrb.gh;
                id idVar3 = alertDialog$Builder3.a;
                idVar3.J = i25;
                TextView textView2 = new TextView(getContext());
                int i26 = xrb.Yg;
                vsb.X(textView2, i26, null);
                textView2.setTextSize(1, 16.0f);
                if (xd6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                rb0 rb0Var = new rb0((trb) null);
                rb0Var.s(hl.M(12.0f));
                de0 de0Var = new de0(getContext());
                de0Var.setRoundRadius(hl.M(20.0f));
                if (xd6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(de0Var, rwe.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                rb0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    de0Var.g(user, rb0Var);
                    str = jfc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    de0Var.g(chat, rb0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                se4.x(textView3, i26, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (xd6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView3.setGravity(i4 | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.S2;
                if (chat2 != null) {
                    str2 = chat2.title;
                } else {
                    str2 = "";
                }
                if (i == 2) {
                    if (h1()) {
                        textView3.setText(xd6.M0(2131743065, null));
                        jl9.q(null, null, 2131743066, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(xd6.M0(2131742989, null));
                        if (gd2.W(this.S2)) {
                            jl9.q(null, null, 2131743108, new Object[]{str, str2}, textView2);
                        } else {
                            jl9.q(null, null, 2131742990, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(xd6.M0(2131743046, null));
                    jl9.q(null, null, 2131743047, new Object[]{str, str2}, textView2);
                }
                boolean z3 = xd6.a0;
                if (z3) {
                    i5 = 5;
                } else {
                    i5 = 3;
                }
                int i27 = i5 | 48;
                int i28 = 76;
                if (z3) {
                    i6 = 21;
                } else {
                    i6 = 76;
                }
                float f2 = i6;
                if (!z3) {
                    i28 = 21;
                }
                frameLayout4.addView(textView3, rwe.d(-1, -2.0f, i27, f2, 11.0f, i28, 0.0f));
                if (xd6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, rwe.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(xd6.M0(2131742955, null), new g44(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(xd6.M0(2131743048, null), new ps0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(xd6.M0(2131752562, r12), r12);
                idVar3.j(xrb.w0(r12, xrb.lh, false));
                idVar3.show();
                if (i == 2 && (textView = (TextView) idVar3.c(-1)) != null) {
                    vsb.X(textView, xrb.mh, r12);
                }
            }
        }
    }

    @Override
    public final void show() {
        super.show();
        H1();
    }

    public final void t1(boolean r18, defpackage.be5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.t1(boolean, be5):void");
    }

    public final void u1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.A1.setText("");
        ed2 ed2Var = this.T2;
        if (ed2Var != null && ed2Var.b != null && (h = ed2Var.h(ed2Var.a)) != null) {
            ed2 ed2Var2 = this.T2;
            long j2 = ed2Var2.b.id;
            TLRPC.Peer peer = ed2Var2.J;
            if (peer != null) {
                j = ig3.n(peer);
            } else {
                j = wec.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void v1(float f) {
        float f2;
        int i;
        int i2;
        this.N3 = f;
        h95 h95Var = this.T3;
        if (h95Var == null) {
            f2 = 0.0f;
        } else {
            f2 = h95Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = xrb.ah;
        int w0 = xrb.w0(null, i3, false);
        int i4 = xrb.Xg;
        int S0 = hl.S0(f, 1.0f, w0, xrb.w0(null, i4, false));
        this.O3 = S0;
        this.G1.setBackgroundColor(S0);
        this.b3.I(-14472653);
        this.Y1.setColorFilter(new PorterDuffColorFilter(this.O3, PorterDuff.Mode.MULTIPLY));
        this.H0 = hl.S0(max, 1.0f, xrb.w0(null, i3, false), xrb.w0(null, i4, false));
        int S02 = hl.S0(f, 1.0f, xrb.w0(null, xrb.bh, false), xrb.w0(null, xrb.kh, false));
        za5 za5Var = this.i2;
        if (za5Var != null) {
            za5Var.j = S02;
            tb tbVar = za5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.w2.setColor(S02);
        this.x1.setColor(S02);
        this.y1.invalidate();
        ua5 ua5Var = this.J1;
        ua5Var.setGlowColor(S02);
        byte b = this.z3;
        if (b == 3 || i1(b)) {
            this.v1.invalidate();
        }
        View view = this.z4;
        if (view != null) {
            int i5 = this.O3;
            int[] iArr = this.C4;
            iArr[0] = i5;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.B4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.B4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.A4.setBackgroundColor(iArr[0]);
        }
        int S03 = hl.S0(f, 1.0f, xrb.w0(null, xrb.uh, false), xrb.w0(null, xrb.vh, false));
        this.t1.a(S03, S03);
        int S04 = hl.S0(f, 1.0f, xrb.w0(null, xrb.ch, false), xrb.w0(null, xrb.fh, false));
        int S05 = hl.S0(f, 1.0f, xrb.w0(null, xrb.dh, false), xrb.w0(null, xrb.ih, false));
        int v0 = xrb.v0(xrb.Fi, this.J0);
        int childCount = ua5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = ua5Var.getChildAt(i6);
            if (childAt instanceof vd5) {
                vd5 vd5Var = (vd5) childAt;
                if (h1()) {
                    vd5Var.a(v0, v0);
                } else {
                    vd5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof be5;
                fa5 fa5Var = this.H1;
                if (z) {
                    be5 be5Var = (be5) childAt;
                    if (fa5Var.getTag() != null) {
                        i2 = xrb.ih;
                    } else {
                        i2 = xrb.dh;
                    }
                    be5Var.f(i2, S05);
                } else if (childAt instanceof tb5) {
                    tb5 tb5Var = (tb5) childAt;
                    if (fa5Var.getTag() != null) {
                        i = xrb.ih;
                    } else {
                        i = xrb.dh;
                    }
                    tb5Var.a(i, S05);
                }
            }
        }
        this.b.invalidate();
        ua5Var.invalidate();
        this.c.invalidate();
    }

    public final void w1(boolean z) {
        if (this.T2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ed2 ed2Var = this.T2;
        togglegroupcallsettings.call = ed2Var.h(ed2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.m5 = Boolean.valueOf(z);
        E1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
        gp3 gp3Var = Utilities.d;
        Objects.requireNonNull(gp3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new ze2(gp3Var, (byte) 0), new i85(this, (byte) 0));
    }

    public final void x1(float f) {
        ua5 ua5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        ub9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.J2 = min;
        this.K2 = (min - this.I2) / 265.0f;
        ed2 ed2Var = this.T2;
        if (ed2Var != null && (ua5Var = this.J1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(a77.B1(this.u2))) != null) {
            h95 h95Var = this.T3;
            if (!h95Var.b) {
                if (this.l2) {
                    arrayList = this.x2;
                } else {
                    arrayList = this.T2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = ua5Var.L(indexOf + this.I1.d)) != null) {
                    View view = L.a;
                    if (view instanceof be5) {
                        ((be5) view).setAmplitude(f * 15.0f);
                        if (view == this.M4 && !this.d4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    d95 d95Var = this.e4;
                    if (i >= d95Var.getChildCount()) {
                        break;
                    }
                    qb5 qb5Var = (qb5) d95Var.getChildAt(i);
                    if (a77.B1(qb5Var.getParticipant().peer) == a77.B1(groupCallParticipant.peer)) {
                        qb5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            h95Var.i(groupCallParticipant, f * 15.0f);
        }
    }

    public final void y1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.V4 = i;
        this.W4 = i2;
        this.X4 = i3;
        this.Y4 = i4;
        this.Z4 = i5;
        this.a5 = i6;
        this.b5 = i7;
        this.c5 = i8;
        this.d5 = i9;
        this.e5 = i10;
        this.f5 = i11;
        this.g5 = i12;
        this.h5 = i13;
        this.i5 = i14;
        this.j5 = i15;
        this.k5 = i16;
    }

    public final void z1(float f) {
        ua5 ua5Var;
        int M;
        int i;
        float f2;
        this.s2 = f;
        this.J1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) ua5Var.getLayoutParams()).topMargin));
        float M2 = f - hl.M(74.0f);
        int i2 = ((this.t0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.t0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        h95 h95Var = this.T3;
        b95 b95Var = this.Y2;
        y85 y85Var = this.X2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.t0) / (a.getCurrentActionBarHeight() + ((M - this.t0) - hl.M(14.0f))));
            if (hl.P1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (hl.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.N3) > 1.0E-4f) {
                v1(Math.min(1.0f, min));
            }
            float v = dp1.v(min, 0.1f, 1.2f, 1.0f);
            y85Var.setScaleX(Math.max(0.9f, v));
            y85Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            y85Var.setAlpha((1.0f - h95Var.c) * Math.max(0.0f, f3));
            b95Var.setScaleX(Math.max(0.9f, v));
            b95Var.setScaleY(Math.max(0.9f, v));
            b95Var.setAlpha((1.0f - h95Var.c) * Math.max(0.0f, f3));
        } else {
            y85Var.setScaleX(1.0f);
            y85Var.setScaleY(1.0f);
            y85Var.setAlpha(1.0f - h95Var.c);
            b95Var.setScaleX(1.0f);
            b95Var.setScaleY(1.0f);
            b95Var.setAlpha(1.0f - h95Var.c);
            if (this.N3 > 1.0E-4f) {
                v1(0.0f);
            }
            i = 0;
        }
        P0();
        float f4 = i;
        this.u3.setTranslationY(Math.max(hl.M(4.0f), (f - hl.M(53.0f)) - f4));
        this.a3.setTranslationY(Math.max(hl.M(4.0f), (f - hl.M(44.0f)) - f4));
        aa5 aa5Var = this.K1;
        if (aa5Var != null) {
            aa5Var.setTranslationY(Math.max(hl.M(4.0f), (f - hl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        P1();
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
    public final void X(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
