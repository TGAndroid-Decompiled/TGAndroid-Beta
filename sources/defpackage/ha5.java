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
public final class ha5 extends nx0 implements ap7, VoIPService.StateListener, b94 {
    public static ha5 s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public static boolean w5;
    public final n85 A1;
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
    public q69 D1;
    public final j49 D2;
    public final ga5[] D3;
    public final a85 D4;
    public final o95 E1;
    public final j49 E2;
    public float E3;
    public boolean E4;
    public final hn F1;
    public boolean F2;
    public ga5 F3;
    public boolean F4;
    public final w75 G1;
    public final gk0 G2;
    public ga5 G3;
    public RenderNode G4;
    public final b95 H1;
    public final gk0 H2;
    public long H3;
    public float H4;
    public final ca5 I1;
    public float I2;
    public float I3;
    public final String[] I4;
    public final q95 J1;
    public float J2;
    public float J3;
    public ObjectAnimator J4;
    public final w85 K1;
    public float K2;
    public boolean K3;
    public ObjectAnimator K4;
    public final TextView L1;
    public RadialGradient L2;
    public boolean L3;
    public final r85 L4;
    public final u85 M1;
    public final Matrix M2;
    public int M3;
    public xc5 M4;
    public final qoa N1;
    public final Paint N2;
    public float N3;
    public oa5 N4;
    public final p95 O1;
    public float O2;
    public int O3;
    public hb5 O4;
    public final qoa P1;
    public float P2;
    public boolean P3;
    public ma5 P4;
    public final x95 Q1;
    public ValueAnimator Q2;
    public final int[] Q3;
    public boolean Q4;
    public final oe4 R1;
    public TLRPC.InputPeer R2;
    public final ArrayList R3;
    public boolean R4;
    public final ImageReceiver S1;
    public TLRPC.Chat S2;
    public final ArrayList S3;
    public int S4;
    public int T1;
    public dd2 T2;
    public final d85 T3;
    public AnimatorSet T4;
    public final ImageView U1;
    public final boolean U2;
    public final j85 U3;
    public l95 U4;
    public final bb5 V1;
    public final String V2;
    public final x85 V3;
    public int V4;
    public final int W1;
    public final da5 W2;
    public float W3;
    public int W4;
    public final RadialProgressView X1;
    public final u75 X2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout X3;
    public int X4;
    public final Drawable Y1;
    public final x75 Y2;
    public boolean Y3;
    public int Y4;
    public final View Z1;
    public final Paint Z2;
    public boolean Z3;
    public int Z4;
    public AnimatorSet a2;
    public final LinearLayout a3;
    public yo5 a4;
    public int a5;
    public LaunchActivity b2;
    public final r7 b3;
    public s95 b4;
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
    public final z75 e4;
    public int e5;
    public kh5 f2;
    public final a8 f3;
    public final l99 f4;
    public int f5;
    public kh5 g2;
    public final a8 g3;
    public final qc5 g4;
    public int g5;
    public int h2;
    public final a8 h3;
    public final na5 h4;
    public int h5;
    public v95 i2;
    public final a8 i3;
    public ViewTreeObserver.OnPreDrawListener i4;
    public int i5;
    public final ArrayList j2;
    public final y96 j3;
    public final he1 j4;
    public int j5;
    public i95 k2;
    public final aa6 k3;
    public boolean k4;
    public int k5;
    public final f85 l1;
    public boolean l2;
    public final x96 l3;
    public final ArrayList l4;
    public final m95 l5;
    public final k75 m1;
    public long m2;
    public final a8 m3;
    public boolean m4;
    public Boolean m5;
    public final k5 n1;
    public boolean n2;
    public final a8 n3;
    public final w65 n4;
    public Integer n5;
    public final q75 o1;
    public boolean o2;
    public final a8 o3;
    public final v75 o4;
    public final fm0 o5;
    public final dpc p1;
    public final RectF p2;
    public final a8 p3;
    public final tm3 p4;
    public final fm0 p5;
    public final dpc q1;
    public boolean q2;
    public final a8 q3;
    public final w65 q4;
    public final c94 q5;
    public final dpc r1;
    public boolean r2;
    public final a8 r3;
    public final LongSparseIntArray r4;
    public final fm0 r5;
    public final dpc s1;
    public float s2;
    public final a8 s3;
    public final h85 s4;
    public final dpc t1;
    public z85 t2;
    public final a8 t3;
    public final e85 t4;
    public final dpc u1;
    public TLRPC.Peer u2;
    public final LinearLayout u3;
    public LinearLayout u4;
    public final dpc v1;
    public TLObject v2;
    public final TextView v3;
    public boolean v4;
    public final r75 w1;
    public final Paint w2;
    public final s5d w3;
    public final j49 w4;
    public final Paint x1;
    public final ArrayList x2;
    public w65 x3;
    public byte x4;
    public final q85 y1;
    public final ArrayList y2;
    public qe5 y3;
    public boolean y4;
    public final p85 z1;
    public final ArrayList z2;
    public byte z3;
    public final View z4;

    public ha5(final LaunchActivity launchActivity, k5 k5Var, dd2 dd2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((kqb) null, (Context) launchActivity, true, true);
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
        this.w3 = new s5d(new w65(this, (byte) 4));
        this.z3 = (byte) 0;
        this.B3 = new Paint(7);
        this.C3 = new Paint(7);
        this.D3 = new ga5[8];
        this.E3 = 1.0f;
        this.P3 = true;
        this.Q3 = new int[4];
        this.R3 = new ArrayList();
        this.S3 = new ArrayList();
        this.j4 = new he1();
        this.l4 = new ArrayList();
        this.n4 = new w65(this, (byte) 0);
        this.o4 = new v75(this);
        this.p4 = new tm3((byte) 13);
        this.q4 = new w65(this, (byte) 2);
        this.r4 = new LongSparseIntArray();
        this.C4 = new int[2];
        this.F4 = true;
        this.I4 = new String[2];
        this.S4 = -1;
        this.l5 = new m95(this);
        t43 t43Var = t43.f;
        this.o5 = new fm0(2, this, t43Var, 350L);
        this.p5 = new fm0(3, this, t43Var, 220L, true);
        this.q5 = new c94(4, this, t43Var, 350L);
        final ha5 ha5Var = this;
        ha5Var.r5 = new fm0(5, this, t43Var, 350L);
        gl.T(ha5Var.getWindow());
        ha5Var.S0 = true;
        ha5Var.n1 = k5Var;
        ha5Var.T2 = dd2Var;
        ha5Var.R2 = inputPeer;
        ha5Var.S2 = chat;
        ha5Var.V2 = str;
        ha5Var.a = k5Var.a;
        ha5Var.U2 = z;
        ha5Var.J0 = new f63();
        ha5Var.Q0 = true;
        ha5Var.R0 = true;
        ha5Var.W1 = ce7.s1(ha5Var.a).l4.D.f();
        ha5Var.V = true;
        v5 = false;
        u5 = false;
        w5 = false;
        ha5Var.z0 = new g85(ha5Var);
        ha5Var.s = true;
        ha5Var.n = true;
        if (Build.VERSION.SDK_INT >= 30) {
            ha5Var.getWindow().setNavigationBarColor(-16777216);
        }
        ha5Var.w = true;
        ha5Var.G0 = -1;
        ha5Var.L4 = new r85(ha5Var);
        ha5Var.setOnDismissListener(new b75(ha5Var, (byte) 0));
        ha5Var.q0 = (byte) 75;
        ca5 ca5Var = new ca5(ha5Var, launchActivity);
        ha5Var.I1 = ca5Var;
        ph2 ph2Var = new ph2(true);
        int i2 = pqb.hh;
        ph2Var.b(pqb.u0(i2));
        ph2Var.d();
        b95 b95Var = new b95(ha5Var, launchActivity, ph2Var);
        ha5Var.H1 = b95Var;
        b95Var.setSubtitle("");
        b95Var.getSubtitleTextView().setVisibility(0);
        b95Var.r();
        b95Var.getAdditionalSubtitleTextView().setPadding(gl.M(24.0f), 0, 0, 0);
        gl.R3(1.0f, b95Var.getAdditionalSubtitleTextView(), ha5Var.m4, false);
        b95Var.getAdditionalSubtitleTextView().setTextColor(pqb.u0(i2));
        int i3 = pqb.ch;
        nrb.l(b95Var, 6, i3, null);
        b95Var.setBackButtonImage(2131231246);
        b95Var.setOccupyStatusBar(false);
        b95Var.setAllowOverlayTitle(false);
        int i4 = pqb.Yg;
        nrb.l(b95Var, 1, i4, null);
        nrb.l(b95Var, 3, pqb.z8, null);
        nrb.c(b95Var, i4);
        nrb.l(b95Var, 6, i3, null);
        b95Var.setActionBarMenuOnItemClick(new j95(ha5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            ha5Var.u2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                ha5Var.u2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                ha5Var.u2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                ha5Var.u2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new x65(ha5Var, (byte) 2);
        k5Var.c().b(ha5Var, ep7.w2);
        k5Var.c().b(ha5Var, ep7.M0);
        k5Var.c().b(ha5Var, ep7.T);
        k5Var.c().b(ha5Var, ep7.u1);
        k5Var.c().b(ha5Var, ep7.B2);
        k5Var.c().b(ha5Var, ep7.E0);
        k5Var.c().b(ha5Var, ep7.j0);
        k5Var.c().b(ha5Var, 2);
        k5Var.c().b(ha5Var, ep7.z2);
        k5Var.c().b(ha5Var, ep7.y2);
        k5Var.c().b(ha5Var, ep7.U3);
        ep7.e().b(ha5Var, ep7.Q4);
        ep7.e().b(ha5Var, ep7.D2);
        ha5Var.Y1 = launchActivity.getResources().getDrawable(2131232747).mutate();
        j49 j49Var = new j49(2131624342, gl.M(46.0f), gl.M(46.0f), true, null);
        ha5Var.D2 = j49Var;
        ha5Var.E2 = new j49(2131624045, gl.M(46.0f), gl.M(46.0f), true, null);
        o95 o95Var = new o95(ha5Var, launchActivity);
        ha5Var.E1 = o95Var;
        ha5Var.b = o95Var;
        o95Var.setClipToPadding(false);
        ha5Var.b.setFocusable(true);
        ha5Var.b.setFocusableInTouchMode(true);
        ha5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = ha5Var.b;
        int i5 = ha5Var.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        ha5Var.b.setKeepScreenOn(true);
        ha5Var.b.setClipChildren(false);
        ha5Var.S1 = new ImageReceiver(ha5Var.b);
        if (inputPeer != null) {
            qoa qoaVar = new qoa(launchActivity);
            ha5Var.N1 = qoaVar;
            qoaVar.setGravity(17);
            qoaVar.setTextColor(-1);
            qoaVar.setTypeface(gl.o());
            qoaVar.setTextSize(18);
            qoaVar.k(sc6.L0(2131743079));
            ha5Var.b.addView(qoaVar, que.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            p95 p95Var = new p95(ha5Var, launchActivity);
            ha5Var.O1 = p95Var;
            p95Var.setGravity(17);
            p95Var.setTextColor(-1);
            p95Var.setTypeface(gl.o());
            p95Var.setTextSize(60);
            ha5Var.b.addView(p95Var, que.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            qoa qoaVar2 = new qoa(launchActivity);
            ha5Var.P1 = qoaVar2;
            qoaVar2.setGravity(17);
            qoaVar2.setTextColor(-1);
            qoaVar2.setTypeface(gl.o());
            qoaVar2.setTextSize(18);
            ha5Var.b.addView(qoaVar2, que.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        q95 q95Var = new q95(ha5Var, launchActivity);
        ha5Var.J1 = q95Var;
        q95Var.setClipToPadding(false);
        q95Var.setClipChildren(false);
        x95 x95Var = new x95(ha5Var);
        ha5Var.Q1 = x95Var;
        x95Var.o = t43Var;
        x95Var.d = (short) 350;
        x95Var.c = (short) 350;
        x95Var.e = (short) 350;
        x95Var.C = false;
        q95Var.setItemAnimator(x95Var);
        q95Var.setOnScrollListener(new r95(ha5Var));
        q95Var.setVerticalScrollBarEnabled(false);
        ha5Var.getContext();
        oe4 oe4Var = new oe4(u5 ? 6 : 2, q95Var);
        ha5Var.R1 = oe4Var;
        q95Var.setLayoutManager(oe4Var);
        k75 k75Var = new k75(ha5Var);
        ha5Var.m1 = k75Var;
        oe4Var.O = k75Var;
        q95Var.i(new l75(ha5Var));
        oe4Var.W = false;
        ha5Var.b.addView(q95Var, que.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        q95Var.setAdapter(ca5Var);
        q95Var.setTopBottomSelectorRadius(13);
        nrb.I(pqb.Vg, q95Var);
        q95Var.setOnItemClickListener(new ou2(ha5Var, launchActivity, dd2Var, (byte) 13));
        q95Var.setOnItemLongClickListener(new x65(ha5Var, (byte) 3));
        l99 l99Var = new l99(launchActivity);
        ha5Var.f4 = l99Var;
        ha5Var.b.addView(l99Var, que.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        qc5 qc5Var = new qc5(dd2Var, ha5Var.a, ha5Var);
        ha5Var.g4 = qc5Var;
        l99Var.setAdapter(qc5Var);
        r65 r65Var = new r65(6, false);
        l99Var.setLayoutManager(r65Var);
        r65Var.O = new n75(ha5Var);
        l99Var.setOnItemClickListener(new z89(ha5Var) {
            public final ha5 b;

            {
                this.b = ha5Var;
            }

            @Override
            public final void e(int i6, View view) {
                byte b = r2;
                ha5 ha5Var2 = this.b;
                switch (b) {
                    case 0:
                        ma5 ma5Var = (ma5) view;
                        if (ma5Var.getVideoParticipant() == null) {
                            ha5Var2.W0(new ed2(ma5Var.getParticipant(), false));
                            return;
                        } else {
                            ha5Var2.W0(ma5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        oa5 oa5Var = (oa5) view;
                        if (oa5Var.getParticipant() != null) {
                            ha5Var2.W0(oa5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        ic3 ic3Var = new ic3();
        ic3Var.C = false;
        ic3Var.o = t43Var;
        ic3Var.d = (short) 350;
        ic3Var.c = (short) 350;
        ic3Var.e = (short) 350;
        l99Var.setItemAnimator(new o75(ha5Var));
        l99Var.setOnScrollListener(new p75(ha5Var));
        qc5Var.H(l99Var, false, false);
        l99Var.setVisibility(8);
        q75 q75Var = new q75(ha5Var, launchActivity);
        ha5Var.o1 = q75Var;
        int u0 = pqb.u0(pqb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        ha5Var.M2 = new Matrix();
        ha5Var.L2 = new RadialGradient(0.0f, 0.0f, gl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        ha5Var.N2 = paint;
        paint.setShader(ha5Var.L2);
        gk0 gk0Var = new gk0(9);
        ha5Var.G2 = gk0Var;
        gk0 gk0Var2 = new gk0(12);
        ha5Var.H2 = gk0Var2;
        gk0Var.a = gl.M(62.0f) * 0.45454547f;
        gk0Var.b = gl.M(72.0f) * 0.45454547f;
        gk0Var.b();
        gk0Var2.a = gl.M(65.0f) * 0.45454547f;
        gk0Var2.b = gl.M(75.0f) * 0.45454547f;
        gk0Var2.b();
        int i6 = pqb.zh;
        gk0Var.d.setColor(en2.o(pqb.u0(i6), 38));
        gk0Var2.d.setColor(en2.o(pqb.u0(i6), 76));
        dpc dpcVar = new dpc(launchActivity, 50.0f);
        ha5Var.s1 = dpcVar;
        dpcVar.setCheckable(true);
        dpcVar.setTextSize(12);
        q75Var.a(dpcVar);
        dpcVar.setOnClickListener(new u65(ha5Var, (byte) 6));
        dpc dpcVar2 = new dpc(launchActivity, 50.0f);
        ha5Var.r1 = dpcVar2;
        dpcVar2.setCheckable(true);
        dpcVar2.setTextSize(12);
        dpcVar2.d(false, false);
        dpcVar2.setCrossOffset(-gl.O(3.5f));
        dpcVar2.c(2131230929, -1, 0, 1.0f, true, sc6.L0(2131743133), false, false);
        dpc dpcVar3 = new dpc(launchActivity, 50.0f);
        ha5Var.p1 = dpcVar3;
        dpcVar3.setCheckable(true);
        dpcVar3.setTextSize(12);
        dpcVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        dpcVar3.addView((View) imageView, que.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        j49 j49Var2 = new j49(2131623962, gl.M(24.0f), gl.M(24.0f), true, null);
        ha5Var.w4 = j49Var2;
        imageView.setAnimation(j49Var2);
        dpcVar3.setOnClickListener(new u65(ha5Var, (byte) 9));
        q75Var.a(dpcVar3);
        dpc dpcVar4 = new dpc(launchActivity, 50.0f);
        ha5Var.q1 = dpcVar4;
        dpcVar4.setCheckable(true);
        dpcVar4.setTextSize(12);
        dpcVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        ha5Var.U1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ha5Var.T1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        dpcVar4.addView(imageView2, que.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        dpcVar4.setOnClickListener(new u65(ha5Var, (byte) 10));
        q75Var.a(dpcVar4);
        q75Var.a(dpcVar2);
        dpc dpcVar5 = new dpc(launchActivity, 50.0f);
        ha5Var.t1 = dpcVar5;
        dpcVar5.setTextSize(12);
        dpcVar5.c(2131230921, -1, pqb.u0(pqb.uh), 0.3f, false, sc6.L0(2131743008), false, false);
        dpcVar5.setOnClickListener(new View.OnClickListener(ha5Var) {
            public final ha5 b;

            {
                this.b = ha5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                ha5 ha5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = ha5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ha5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                ha5Var2.c2[0].d(1, false);
                                if (ha5Var2.t2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    z85 z85Var = new z85(ha5Var2, launchActivity3, z2);
                                    ha5Var2.t2 = z85Var;
                                    z85Var.setBottomPadding(ha5Var2.b.getPaddingBottom());
                                    ha5Var2.c.addView(ha5Var2.t2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            ha5Var2.M1(true, false);
                            ha5Var2.L1(false);
                            ha5Var2.T2.B();
                            ha5Var2.E0(true);
                            ha5Var2.o1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        d85 d85Var = ha5Var2.T3;
                        i04 i04Var = d85Var.i0;
                        if (d85Var.h0) {
                            gl.r(i04Var);
                        }
                        gl.e3(i04Var, 3000L);
                        d85Var.h0 = true;
                        dd2 dd2Var2 = ha5Var2.T2;
                        if (dd2Var2 != null && !dd2Var2.k()) {
                            ha5Var2.F1();
                            ha5.m1(launchActivity3, new w65(ha5Var2, (byte) 5), false, false);
                            return;
                        }
                        ha5Var2.dismiss();
                        return;
                }
            }
        });
        dpc dpcVar6 = new dpc(launchActivity, 50.0f);
        ha5Var.u1 = dpcVar6;
        dpcVar6.setCheckable(true);
        dpcVar6.b(true, false);
        dpcVar6.setTextSize(12);
        dpcVar6.c(2131231191, -1, 0, 1.0f, true, sc6.L0(2131742938), false, false);
        r75 r75Var = new r75(ha5Var, launchActivity);
        ha5Var.w1 = r75Var;
        r75Var.setAnimation(j49Var);
        r75Var.setScaleType(ImageView.ScaleType.CENTER);
        dpc dpcVar7 = new dpc(launchActivity, 50.0f);
        ha5Var.v1 = dpcVar7;
        dpcVar7.setDrawBackground(false);
        dpcVar7.setTextSize(12);
        dpcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        dpcVar7.addView(r75Var, que.e(50, 50, 49));
        q75Var.a(dpcVar7);
        dpcVar7.setOnClickListener(new t75(ha5Var));
        q75Var.a(dpcVar6);
        q75Var.a(dpcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        ha5Var.X1 = radialProgressView;
        radialProgressView.setSize(gl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(pqb.u0(pqb.Fh));
        b95Var.setAlpha(0.0f);
        b95Var.getBackButton().setScaleX(0.9f);
        b95Var.getBackButton().setScaleY(0.9f);
        b95Var.getBackButton().setTranslationX(-gl.M(14.0f));
        b95Var.getTitleTextView().setTranslationY(gl.M(23.0f));
        b95Var.getSubtitleTextView().setTranslationY(gl.M(20.0f));
        b95Var.getAdditionalSubtitleTextView().setTranslationY(gl.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, pqb.u0(i));
        ha5Var.b3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(sc6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new x65(ha5Var, (byte) 5));
        int i7 = pqb.Zg;
        nrb.Q(r7Var, pqb.e0(pqb.u0(i7), 6), null, nrb.M(i7));
        r7Var.setOnClickListener(new u65(ha5Var, (byte) 11));
        r7Var.O(pqb.u0(i), false);
        r7Var.O(pqb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, pqb.u0(i));
        ha5Var.c3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232437);
        r7Var2.setContentDescription(sc6.L0(2131754803));
        nrb.Q(r7Var2, pqb.e0(pqb.u0(i7), 6), null, nrb.M(i7));
        r7Var2.setOnClickListener(new u65(ha5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, pqb.u0(i));
        ha5Var.d3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232360);
        r7Var3.setContentDescription(sc6.L0(2131754803));
        nrb.Q(r7Var3, pqb.e0(pqb.u0(i7), 6), null, nrb.M(i7));
        r7Var3.setOnClickListener(new u65(ha5Var, (byte) 0));
        u75 u75Var = new u75(ha5Var, launchActivity, launchActivity);
        ha5Var.X2 = u75Var;
        ?? view = new View(launchActivity);
        ha5Var.G1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        ha5Var.Z2 = paint2;
        paint2.setColor(-12761513);
        x75 x75Var = new x75(ha5Var, ha5Var.getContext());
        ha5Var.Y2 = x75Var;
        nrb.X(x75Var, i, ha5Var.J0);
        x75Var.setTextSize(1, 11.0f);
        x75Var.setText(sc6.L0(2131743118));
        x75Var.setMaxLines(1);
        x75Var.setGravity(17);
        x75Var.setTypeface(gl.o());
        x75Var.setPadding(gl.M(8.0f), gl.M(0.0f), gl.M(8.0f), gl.M(0.0f));
        if (!ha5Var.j1()) {
            x75Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(ha5Var.getContext());
        ha5Var.a3 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(u75Var, que.l(1.0f, 0, -2));
        linearLayout.addView(x75Var, que.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        ha5Var.b.addView((View) view, que.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ha5Var.b.addView(linearLayout, que.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        ha5Var.b.addView(b95Var, que.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        ha5Var.u3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, que.o(48, 48));
        linearLayout2.addView(r7Var2, que.o(48, 48));
        linearLayout2.addView(r7Var, que.o(48, 48));
        ha5Var.b.addView(linearLayout2, que.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        ha5Var.Z1 = view2;
        view2.setAlpha(0.0f);
        nrb.h(pqb.V5, null, view2);
        ha5Var.b.addView(view2, que.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            ha5Var.c2[i8] = new y75(ha5Var, launchActivity);
            ha5Var.c2[i8].setAdditionalTranslationY(gl.M(10.0f));
            ha5Var.c2[i8].setTranslationZ(gl.M(5.0f));
            ha5Var.b.addView(ha5Var.c2[i8], que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        ha5Var.d2 = l5Var;
        l5Var.setTag(2131296439, 240);
        ha5Var.b3.h(l5Var, gl.M(48.0f));
        ha5Var.b3.setShowSubmenuByMove(false);
        int i9 = pqb.Vg;
        nrb.Q(l5Var, pqb.Y(pqb.u0(i9), 6, 6), null, nrb.M(i9));
        r7 r7Var4 = ha5Var.b3;
        a8 d = r7Var4.d(1, 0, null, sc6.L0(2131743045), true, true, r7Var4.n0);
        ha5Var.p3 = d;
        d.n(true, false);
        r7 r7Var5 = ha5Var.b3;
        a8 d2 = r7Var5.d(2, 0, null, sc6.L0(2131742998), true, true, r7Var5.n0);
        ha5Var.q3 = d2;
        d2.n(false, true);
        int i10 = pqb.nh;
        d.setCheckColor(i10);
        d.d(pqb.u0(i10), pqb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(pqb.u0(i10), pqb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(pqb.u0(pqb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(gl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = ha5Var.b3.f(null, sc6.L0(2131743043), 10, true, 2131232438);
        ha5Var.g3 = f;
        f.setItemHeight(56);
        a8 f2 = ha5Var.b3.f(null, sc6.L0(2131742926), 11, true, 2131232269);
        ha5Var.h3 = f2;
        f2.setItemHeight(56);
        y96 y96Var = new y96(x96.a());
        ha5Var.j3 = y96Var;
        a8 f3 = ha5Var.b3.f(y96Var, sc6.L0(2131744958), 14, false, 0);
        ha5Var.i3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232368);
        f3.setSubtext(sc6.L0(x96.a() ? 2131744956 : 2131744957));
        f3.getRightIcon().setBackground(pqb.e0(pqb.u0(i9), 1));
        int i11 = (sc6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = sc6.a0;
        rightIcon.setLayoutParams(que.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(en2.f(0.3f, pqb.u0(pqb.Xg), -16777216));
        boolean z3 = sc6.a0;
        FrameLayout.LayoutParams d3 = que.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = sc6.a0 ? gl.M(60.0f) : 0;
                layoutParams.rightMargin = sc6.a0 ? 0 : gl.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        ha5Var.i3.getRightIcon().setContentDescription(sc6.L0(2131744932));
        ha5Var.i3.getRightIcon().setOnClickListener(new u65(ha5Var, (byte) 1));
        TextView b = ha5Var.b3.b(en2.f(0.3f, pqb.u0(pqb.Xg), -16777216));
        ha5Var.v3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = ha5Var.b3.f(ha5Var.W2, sc6.L0(fd2.W(ha5Var.S2) ? 2131743129 : 2131743028), 6, true, 2131232124);
        ha5Var.f3 = f4;
        a8 f5 = ha5Var.b3.f(ha5Var.W2, sc6.L0(2131743029), 7, false, 2131232284);
        ha5Var.m3 = f5;
        a8 e = ha5Var.b3.e(3, 2131232211, sc6.L0(2131742981));
        ha5Var.e3 = e;
        da5 da5Var = new da5();
        ha5Var.W2 = da5Var;
        a8 e2 = ha5Var.b3.e(9, 2131232360, sc6.L0(2131743080));
        ha5Var.o3 = e2;
        a8 f6 = ha5Var.b3.f(da5Var, sc6.L0(2131742992), 5, true, 0);
        ha5Var.n3 = f6;
        da5Var.g = f6.getImageView();
        a8 e3 = ha5Var.b3.e(12, 2131231902, sc6.L0(2131743128));
        ha5Var.s3 = e3;
        a8 e4 = ha5Var.b3.e(13, 2131230781, sc6.L0(2131743130));
        ha5Var.t3 = e4;
        a8 e5 = ha5Var.b3.e(4, 2131232095, sc6.L0(ha5Var.h1() ? 2131743023 : fd2.W(ha5Var.S2) ? 2131743125 : 2131743024));
        ha5Var.r3 = e5;
        ha5Var.b3.setPopupItemsSelectorColor(pqb.u0(pqb.Vg));
        ha5Var.b3.getPopupLayout().setFitItems(true);
        int i13 = pqb.Yg;
        e3.d(pqb.u0(i13), pqb.u0(i13));
        e4.d(pqb.u0(i13), pqb.u0(i13));
        ha5Var.g3.d(pqb.u0(i13), pqb.u0(i13));
        ha5Var.h3.d(pqb.u0(i13), pqb.u0(i13));
        A1(ha5Var.i3, pqb.u0(i13));
        int i14 = pqb.mh;
        e5.d(pqb.u0(i14), pqb.u0(i14));
        e.d(pqb.u0(i13), pqb.u0(i13));
        f4.d(pqb.u0(i13), pqb.u0(i13));
        f5.d(pqb.u0(i13), pqb.u0(i13));
        f6.d(pqb.u0(i13), pqb.u0(i13));
        e2.d(pqb.u0(i13), pqb.u0(i13));
        if (ha5Var.T2 != null) {
            ha5Var.e1();
        }
        if (ha5Var.h1()) {
            ha5Var.i2 = new v95();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            ha5Var.i2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        ha5Var.O1(false);
        ha5Var.H1.getTitleTextView().setOnClickListener(new u65(ha5Var, (byte) 2));
        z75 z75Var = new z75(ha5Var, launchActivity);
        ha5Var.e4 = z75Var;
        a85 a85Var = new a85(ha5Var);
        ha5Var.D4 = a85Var;
        z75Var.setClipToPadding(false);
        a85Var.C = false;
        a85Var.o = t43.f;
        a85Var.d = (short) 350;
        a85Var.c = (short) 350;
        a85Var.e = (short) 350;
        z75Var.setItemAnimator(a85Var);
        z75Var.setOnScrollListener(new b85(ha5Var));
        z75Var.setClipChildren(false);
        a66 a66Var = new a66();
        a66Var.i1(0);
        z75Var.setLayoutManager(a66Var);
        na5 na5Var = new na5(dd2Var, ha5Var.a, ha5Var);
        ha5Var.h4 = na5Var;
        z75Var.setAdapter(na5Var);
        na5Var.F(z75Var, false);
        z75Var.setOnItemClickListener(new z89(ha5Var) {
            public final ha5 b;

            {
                this.b = ha5Var;
            }

            @Override
            public final void e(int i62, View view5) {
                byte b2 = r2;
                ha5 ha5Var2 = this.b;
                switch (b2) {
                    case 0:
                        ma5 ma5Var = (ma5) view5;
                        if (ma5Var.getVideoParticipant() == null) {
                            ha5Var2.W0(new ed2(ma5Var.getParticipant(), false));
                            return;
                        } else {
                            ha5Var2.W0(ma5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        oa5 oa5Var = (oa5) view5;
                        if (oa5Var.getParticipant() != null) {
                            ha5Var2.W0(oa5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        z75Var.setOnItemLongClickListener(new x65(ha5Var, (byte) 0));
        z75Var.setVisibility(8);
        z75Var.i(new Object());
        d85 d85Var = new d85(ha5Var, launchActivity, ha5Var.J1, z75Var, ha5Var.R3, ha5Var.T2, this);
        ha5Var.T3 = d85Var;
        d85Var.setClipChildren(false);
        na5Var.E(ha5Var.R3, d85Var);
        if (ha5Var.f4 != null) {
            ha5Var.g4.G(ha5Var.R3, d85Var);
        }
        e85 e85Var = new e85(ha5Var, launchActivity);
        ha5Var.t4 = e85Var;
        f85 f85Var = new f85(ha5Var, launchActivity, ha5Var.H1, ha5Var.J1, e85Var);
        ha5Var.l1 = f85Var;
        f85Var.setImagesLayerNum(Integer.MAX_VALUE);
        f85Var.setInvalidateWithParent(true);
        e85Var.setProfileGalleryView(f85Var);
        h85 h85Var = new h85(ha5Var, launchActivity);
        ha5Var.s4 = h85Var;
        h85Var.setVisibility(8);
        f85Var.setVisibility(0);
        f85Var.b(new i85(ha5Var));
        j85 j85Var = new j85(ha5Var, launchActivity);
        ha5Var.U3 = j85Var;
        ha5Var.b.addView(d85Var);
        d85Var.addView(z75Var, que.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ha5Var.o1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        ha5Var.z4 = view5;
        int[] iArr = ha5Var.C4;
        iArr[0] = ha5Var.O3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, ha5Var.C4);
        ha5Var.B4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        ha5Var.b.addView(view5, que.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        ha5Var.A4 = view6;
        view6.setBackgroundColor(ha5Var.C4[0]);
        ha5Var.b.addView(view6, que.e(-1, 0, 83));
        bb5 bb5Var = new bb5(launchActivity);
        ha5Var.V1 = bb5Var;
        bb5Var.setDelegate(new k85(ha5Var));
        bb5Var.setClickCellDelegate(new l85(ha5Var));
        dd2 dd2Var2 = ha5Var.T2;
        if (dd2Var2 != null) {
            bb5Var.G0(ha5Var.n1.a, dd2Var2.h(false));
        }
        ha5Var.b.addView(bb5Var, que.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        aa6 aa6Var = new aa6(launchActivity);
        ha5Var.k3 = aa6Var;
        aa6Var.setOnContentHeightChanged(new w65(ha5Var, (byte) 1));
        ha5Var.b.addView(aa6Var, que.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ha5Var.l3 = new x96(new m85(ha5Var));
        hn hnVar = new hn(launchActivity, false, true, true);
        ha5Var.F1 = hnVar;
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTextColor(-1);
        hnVar.b(0.4f, 320L, t43.h);
        hnVar.setTypeface(gl.o());
        ha5Var.b.addView(ha5Var.o1);
        n85 n85Var = new n85(ha5Var, launchActivity, ha5Var.E1, LaunchActivity.Q(), ha5Var.J0);
        ha5Var.A1 = n85Var;
        n85Var.K = true;
        n85Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ha5Var.W1)});
        n85Var.getEditText().setLinkTextColor(-11683585);
        n85Var.setHint(sc6.L0(2131743575));
        n85Var.getEditText().addTextChangedListener(new o85(ha5Var));
        n85Var.s();
        p85 p85Var = new p85(ha5Var, launchActivity);
        ha5Var.z1 = p85Var;
        ha5Var.b.addView(p85Var, que.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        ha5Var.y1 = frameLayout;
        frameLayout.addView(n85Var, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(hnVar, que.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        hnVar.setTranslationY(-gl.M(20.0f));
        ha5Var.b.addView((View) frameLayout, que.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        ha5Var.C1 = imageView3;
        int i15 = pqb.i6;
        nrb.R(imageView3, pqb.f0(ha5Var.T(i15), 1, -1), null, nrb.M(i15), ha5Var.J0);
        int i16 = pqb.f7;
        kqb kqbVar = ha5Var.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView3, i16, kqbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new u65(ha5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        ha5Var.B1 = imageView4;
        nrb.R(imageView4, pqb.f0(ha5Var.T(i15), 1, -1), null, nrb.M(i15), ha5Var.J0);
        nrb.s(imageView4, pqb.v6, ha5Var.J0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new u65(ha5Var, (byte) 4));
        frameLayout.addView(imageView3, que.e(48, 48, 85));
        frameLayout.addView(imageView4, que.e(48, 48, 85));
        ha5Var.b.addView(j85Var);
        h85Var.addView(f85Var, que.c(-1.0f, -1));
        h85Var.addView(e85Var, que.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ha5Var.b.addView(h85Var, que.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        ha5Var.E0(false);
        ha5Var.I1.f();
        if (v5) {
            ha5Var.g4.I(ha5Var.f4, false);
        }
        ha5Var.C2 = ha5Var.I1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            ha5Var.L1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (fd2.T(ha5Var.S2) && (chat2 = ha5Var.S2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            ha5Var.b.addView(textView, que.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            cs7 cs7Var = new cs7(launchActivity);
            cs7Var.setTextColor(-1);
            cs7Var.setSelectorColor(-9598483);
            cs7Var.setTextOffset(gl.M(10.0f));
            cs7Var.setItemCount(5);
            ?? cs7Var2 = new cs7(launchActivity);
            cs7Var2.setItemCount(5);
            cs7Var2.setTextColor(-1);
            cs7Var2.setSelectorColor(-9598483);
            cs7Var2.setTextOffset(-gl.M(10.0f));
            ?? cs7Var3 = new cs7(launchActivity);
            cs7Var3.setItemCount(5);
            cs7Var3.setTextColor(-1);
            cs7Var3.setSelectorColor(-9598483);
            cs7Var3.setTextOffset(-gl.M(34.0f));
            u85 u85Var = new u85(launchActivity);
            ha5Var.M1 = u85Var;
            u85Var.setLines(1);
            u85Var.setSingleLine(true);
            u85Var.setEllipsize(TextUtils.TruncateAt.END);
            u85Var.setGravity(17);
            u85Var.setTextColor(-1);
            u85Var.setTypeface(gl.o());
            u85Var.setTextSize(1, 14.0f);
            ha5Var.b.addView(u85Var, que.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            u85Var.setOnClickListener(new y65(ha5Var, cs7Var, cs7Var2, cs7Var3, chat, k5Var, inputPeer2, (byte) 0));
            w85 w85Var = new w85(launchActivity2, cs7Var, cs7Var2, cs7Var3);
            ha5Var.K1 = w85Var;
            w85Var.setWeightSum(1.0f);
            w85Var.setOrientation(0);
            ha5Var.b.addView(w85Var, que.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            w85Var.addView(cs7Var, que.l(0.5f, 0, 270));
            cs7Var.setMinValue(0);
            cs7Var.setMaxValue(365);
            cs7Var.setWrapSelectorWheel(false);
            cs7Var.setFormatter(new pm0(currentTimeMillis, calendar, i17, (byte) 1));
            ot otVar = new ot(this, cs7Var, (Object) cs7Var2, (Object) cs7Var3, (byte) 12);
            cs7Var.setOnValueChangedListener(otVar);
            cs7Var2.setMinValue(0);
            cs7Var2.setMaxValue(23);
            w85Var.addView((View) cs7Var2, que.l(0.2f, 0, 270));
            cs7Var2.setFormatter(new uj4((byte) 20));
            cs7Var2.setOnValueChangedListener(otVar);
            cs7Var3.setMinValue(0);
            cs7Var3.setMaxValue(59);
            cs7Var3.setValue(0);
            cs7Var3.setFormatter(new uj4((byte) 21));
            w85Var.addView((View) cs7Var3, que.l(0.3f, 0, 270));
            cs7Var3.setOnValueChangedListener(otVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            cs7Var.setValue(i18 != i19 ? 1 : 0);
            cs7Var3.setValue(i20);
            cs7Var2.setValue(i21);
            ha5Var = this;
            ij.g(u85Var, textView, 0L, 604800L, 2, cs7Var, cs7Var2, cs7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        x85 x85Var = new x85(ha5Var, (ViewGroup) ha5Var.getWindow().getDecorView(), ha5Var.b);
        ha5Var.V3 = x85Var;
        x85Var.E = new y85(ha5Var);
        f85Var.setPinchToZoomHelper(x85Var);
        ha5Var.r1.setOnClickListener(new View.OnClickListener(ha5Var) {
            public final ha5 b;

            {
                this.b = ha5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                ha5 ha5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = ha5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ha5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                ha5Var2.c2[0].d(1, false);
                                if (ha5Var2.t2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    z85 z85Var = new z85(ha5Var2, launchActivity3, z22);
                                    ha5Var2.t2 = z85Var;
                                    z85Var.setBottomPadding(ha5Var2.b.getPaddingBottom());
                                    ha5Var2.c.addView(ha5Var2.t2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            ha5Var2.M1(true, false);
                            ha5Var2.L1(false);
                            ha5Var2.T2.B();
                            ha5Var2.E0(true);
                            ha5Var2.o1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        d85 d85Var2 = ha5Var2.T3;
                        i04 i04Var = d85Var2.i0;
                        if (d85Var2.h0) {
                            gl.r(i04Var);
                        }
                        gl.e3(i04Var, 3000L);
                        d85Var2.h0 = true;
                        dd2 dd2Var22 = ha5Var2.T2;
                        if (dd2Var22 != null && !dd2Var22.k()) {
                            ha5Var2.F1();
                            ha5.m1(launchActivity3, new w65(ha5Var2, (byte) 5), false, false);
                            return;
                        }
                        ha5Var2.dismiss();
                        return;
                }
            }
        });
        ha5Var.K1(false);
        ha5Var.F1();
        ha5Var.L1(false);
        ha5Var.M1(false, false);
        ha5Var.v1(0.0f);
        ha5Var.N1();
        ha5Var.b.addView(new FrameLayout(launchActivity2), que.e(-1, 200, 87));
        ha5Var.u1.setOnClickListener(new u65(ha5Var, (byte) 5));
        ha5Var.K0();
        g1f.a(ha5Var.r1);
        g1f.a(ha5Var.s1);
        g1f.a(ha5Var.p1);
        g1f.a(ha5Var.q1);
        g1f.a(ha5Var.v1);
        g1f.a(ha5Var.t1);
        g1f.a(ha5Var.u1);
        ViewGroup viewGroup2 = ha5Var.b;
        x65 x65Var = new x65(ha5Var, (byte) 1);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(viewGroup2, x65Var);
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
        ha5 ha5Var;
        TLRPC.GroupCall groupCall;
        dd2 dd2Var;
        if (s5 == null && ot9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (dd2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = dd2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !dd2Var.k()) {
                        if (ot9.Q0 == null && launchActivity != null) {
                            ot9 ot9Var = new ot9(launchActivity, k5Var, dd2Var, ce7.s1(k5Var.a).M0(Long.valueOf(dd2Var.c)));
                            ot9.Q0 = ot9Var;
                            ot9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = ce7.s1(k5Var.a).M0(Long.valueOf(dd2Var.c));
                    dd2Var.b(true);
                    ha5Var = new ha5(launchActivity, k5Var, dd2Var, M0, null, z, str);
                    s5 = ha5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                dd2 g1 = ce7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    ha5 ha5Var2 = new ha5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    s5 = ha5Var2;
                    ha5Var = ha5Var2;
                } else {
                    return;
                }
            }
            ha5Var.b2 = launchActivity2;
            gl.d3(new tm3((byte) 12));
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
                return sc6.M0(2131743147, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return sc6.M0(2131743145, null);
            } else {
                return sc6.M0(2131743144, null);
            }
        }
        return sc6.M0(2131743143, null);
    }

    public static String Y0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return sc6.a0(null, null, 2131743141, str);
            }
            return sc6.M0(2131743142, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return sc6.M0(2131743140, null);
            }
            return sc6.M0(2131743139, null);
        } else {
            return sc6.M0(2131743138, null);
        }
    }

    public static String c1() {
        String[] strArr = sx3.i[(int) Math.floor(Math.random() * 8.0d)];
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
            dd2 dd2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && fd2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                hd hdVar = alertDialog$Builder.a;
                if (isConference) {
                    hdVar.S = sc6.M0(2131743112, null);
                    hdVar.U = sc6.M0(2131743113, null);
                } else if (fd2.W(chat)) {
                    hdVar.S = sc6.M0(2131743115, null);
                    hdVar.U = sc6.M0(2131743116, null);
                } else {
                    hdVar.S = sc6.M0(2131743005, null);
                    hdVar.U = sc6.M0(2131743006, null);
                }
                sharedInstance.getAccount();
                bh2[] bh2VarArr = new bh2[1];
                LinearLayout j = ck9.j(context, 1);
                if (!sharedInstance.isConference() || (dd2Var != null && (groupCall = dd2Var.b) != null && groupCall.creator)) {
                    bh2 bh2Var = new bh2(context, 1);
                    bh2VarArr[0] = bh2Var;
                    bh2Var.setBackground(pqb.L0(false));
                    if (z) {
                        bh2VarArr[0].setTextColor(pqb.w0(null, pqb.j5, false));
                    } else {
                        bh2VarArr[0].setTextColor(pqb.w0(null, pqb.Yg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) bh2VarArr[0].getCheckBoxView();
                        int i = pqb.ih;
                        int i2 = pqb.gh;
                        int i3 = pqb.eh;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    bh2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        bh2VarArr[0].e(sc6.M0(2131743114, null), "", false, false, false);
                    } else if (fd2.W(chat)) {
                        bh2VarArr[0].e(sc6.M0(2131743117, null), "", false, false, false);
                    } else {
                        bh2VarArr[0].e(sc6.M0(2131743007, null), "", false, false, false);
                    }
                    bh2 bh2Var2 = bh2VarArr[0];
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
                    bh2Var2.setPadding(M, 0, M2, 0);
                    j.addView(bh2VarArr[0], que.o(-1, -2));
                    bh2VarArr[0].setOnClickListener(new ie(bh2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                hdVar.J = pqb.gh;
                alertDialog$Builder.j(sc6.M0(2131743008, null), new ln1(dd2Var, bh2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                if (z) {
                    hdVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        hdVar.getWindow().setType(2038);
                    } else {
                        hdVar.getWindow().setType(2003);
                    }
                    hdVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    hdVar.j(pqb.w0(null, pqb.lh, false));
                }
                hdVar.show();
                if (!z) {
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        nrb.X(textView, pqb.mh, null);
                    }
                    hdVar.o(pqb.w0(null, pqb.Yg, false));
                    return;
                }
                return;
            }
            r1(dd2Var, false, selfId, runnable);
        }
    }

    public static void r1(dd2 dd2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (dd2Var != null) {
            ArrayList arrayList = dd2Var.f;
            ArrayList arrayList2 = dd2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dd2Var.d.f(j);
            if (groupCallParticipant != null) {
                dd2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                dd2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (y57.B1(((ed2) arrayList.get(i)).a.peer) == y57.B1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = dd2Var.b;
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
        ep7.e().k(ep7.v2, new Object[0]);
    }

    public final boolean B1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.B1(android.view.View):boolean");
    }

    public final void C1(View view) {
        if (this.f2 == null) {
            kh5 kh5Var = new kh5(8, null, getContext(), true);
            this.f2 = kh5Var;
            kh5Var.setAlpha(0.0f);
            this.f2.setVisibility(4);
            this.f2.setShowingDuration(3000L);
            this.b.addView(this.f2, que.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = fd2.W(this.S2);
            kh5 kh5Var2 = this.f2;
            if (W) {
                kh5Var2.setText(sc6.M0(2131743109, null));
            } else {
                kh5Var2.setText(sc6.M0(2131742991, null));
            }
            this.f2.b();
        }
        this.f2.setExtraTranslationY(-gl.m);
        this.f2.c(view);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void D1() {
        dd2 dd2Var = this.T2;
        if (dd2Var != null && dd2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            dd2 dd2Var2 = this.T2;
            togglegroupcallsettings.call = dd2Var2.h(dd2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.T2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
            dp3 dp3Var = Utilities.d;
            Objects.requireNonNull(dp3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new ye2(dp3Var, (byte) 0), new e75(this, (byte) 1));
        }
    }

    @Override
    public final boolean E() {
        return !this.T3.b;
    }

    public final void E0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.E0(boolean):void");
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
        dd2 dd2Var = this.T2;
        dpc dpcVar = this.u1;
        dpc dpcVar2 = this.q1;
        dpc dpcVar3 = this.s1;
        dpc dpcVar4 = this.p1;
        dpc dpcVar5 = this.r1;
        dpc dpcVar6 = this.t1;
        dpc dpcVar7 = this.v1;
        boolean z11 = true;
        q75 q75Var = this.o1;
        boolean z12 = false;
        if (dd2Var != null && !dd2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(y57.B1(this.u2));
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
            q75Var.c(dpcVar7, true, z);
            q75Var.c(dpcVar6, true, z);
            q75Var.c(dpcVar5, z8, z);
            q75Var.c(dpcVar4, z12, z);
            q75Var.c(dpcVar3, z7, z);
            q75Var.c(dpcVar2, z9, z);
            q75Var.c(dpcVar, z6, z);
            return;
        }
        if (this.O2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        q75Var.c(dpcVar7, z2, z);
        if (this.O2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        q75Var.c(dpcVar6, z3, z);
        if (this.O2 <= 0.1f) {
            z11 = false;
        }
        q75Var.c(dpcVar3, z11, z);
        q75Var.c(dpcVar5, false, z);
        q75Var.c(dpcVar4, false, z);
        q75Var.c(dpcVar2, false, z);
        q75Var.c(dpcVar, false, z);
    }

    public final void F0(oa5 oa5Var, boolean z) {
        if (!this.J) {
            if (z) {
                if (oa5Var.getRenderer() == null) {
                    oa5Var.setRenderer(hb5.c(this.R3, this.T3, oa5Var, null, null, oa5Var.getParticipant(), this.T2, this));
                }
            } else if (oa5Var.getRenderer() != null) {
                oa5Var.getRenderer().setPrimaryView(null);
                oa5Var.setRenderer(null);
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
        dd2 dd2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        dd2 dd2Var2 = this.T2;
        r7 r7Var = this.b3;
        r7 r7Var2 = this.d3;
        if (dd2Var2 == null || dd2Var2.k()) {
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
        TLRPC.Chat M02 = ce7.s1(k5Var.a).M0(Long.valueOf(a1()));
        if (M02 != null) {
            this.S2 = M02;
        }
        boolean y = fd2.y(3, this.S2);
        a8 a8Var = this.e3;
        if (!y && (((fd2.T(this.S2) && ((chat2 = this.S2) == null || !chat2.megagroup)) || (!fd2.t0(this.S2) && !fd2.y(3, this.S2))) && (!fd2.T(this.S2) || (chat = this.S2) == null || chat.megagroup || !fd2.t0(chat)))) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
        dd2 dd2Var3 = this.T2;
        a8 a8Var2 = this.t3;
        a8 a8Var3 = this.s3;
        if (dd2Var3 != null && (groupCall2 = dd2Var3.b) != null && groupCall2.can_change_messages_enabled) {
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(y57.B1(this.u2));
        dd2 dd2Var4 = this.T2;
        a8 a8Var4 = this.h3;
        if (dd2Var4 != null && !dd2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(0);
        } else {
            a8Var4.setVisibility(8);
        }
        if (kha.E0) {
            i = 2131232269;
        } else {
            i = 2131232268;
        }
        a8Var4.setIcon(i);
        if (kha.E0) {
            i2 = 2131742924;
        } else {
            i2 = 2131742925;
        }
        a8Var4.setSubtext(sc6.M0(i2, null));
        dd2 dd2Var5 = this.T2;
        if (dd2Var5 != null && !dd2Var5.k() && DictationAsr.G()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.i3;
        a8Var5.setVisibility(i3);
        boolean a = x96.a();
        this.j3.a(a, false);
        if (a) {
            i4 = 2131744956;
        } else {
            i4 = 2131744957;
        }
        a8Var5.setSubtext(sc6.M0(i4, null));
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
            da5 da5Var = this.W2;
            da5Var.f = z4;
            da5Var.d = 1.0f;
            da5Var.invalidateSelf();
            boolean z5 = this.T2.w;
            w65 w65Var = this.x3;
            if (z5) {
                if (w65Var == null) {
                    w65 w65Var2 = new w65(this, (byte) 6);
                    this.x3 = w65Var2;
                    gl.e3(w65Var2, 1000L);
                }
                a8Var8.setText(sc6.M0(2131742967, null));
            } else {
                if (w65Var != null) {
                    gl.r(w65Var);
                    this.x3 = null;
                }
                a8Var8.setText(sc6.M0(2131742992, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.j(sc6.M0(2131743078, null), 2131232361, null);
            } else {
                a8Var9.j(sc6.M0(2131743080, null), 2131232360, null);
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
                    a8Var9.j(sc6.M0(2131743078, null), 2131232361, null);
                    a8Var9.setContentDescription(sc6.M0(2131743078, null));
                } else {
                    a8Var9.j(sc6.M0(2131743080, null), 2131232360, null);
                    a8Var9.setContentDescription(sc6.M0(2131743080, null));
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
        if (h1() && ((dd2Var = this.T2) == null || (groupCall = dd2Var.b) == null || !groupCall.creator)) {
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
            long B1 = y57.B1(this.u2);
            boolean D = fg3.D(B1);
            int i7 = k5Var.a;
            if (D) {
                M0 = ce7.s1(i7).X1(Long.valueOf(B1));
            } else {
                M0 = ce7.s1(i7).M0(Long.valueOf(-B1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.S2;
        if (chat3 != null && !fd2.W(chat3) && j1() && a8Var.getVisibility() == 8) {
            r7Var.setVisibility(8);
        } else {
            r7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.a3;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != gl.M(96.0f)) {
            layoutParams.rightMargin = gl.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.u3.getLayoutParams()).rightMargin = 0;
        this.H1.setTitleRightMargin(gl.M(48.0f) << 1);
    }

    public final int G0() {
        q95 q95Var = this.J1;
        int childCount = q95Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = q95Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void G1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.G1():void");
    }

    @Override
    public final void H() {
        LaunchActivity launchActivity;
        dd2 dd2Var;
        dd2 dd2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.R3;
        ArrayList arrayList2 = this.S3;
        d85 d85Var = this.T3;
        if (d85Var != null) {
            if (this.i4 != null) {
                this.J1.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((hb5) arrayList2.get(i)).f();
                d85Var.removeView((View) arrayList2.get(i));
                ((hb5) arrayList2.get(i)).e();
                ((hb5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (d85Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(d85Var);
            }
        }
        x96 x96Var = this.l3;
        if (x96Var.d) {
            x96Var.d = false;
            Thread thread = x96Var.e;
            if (thread != null) {
                thread.interrupt();
                x96Var.e = null;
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
        pb5.k(getContext());
        dd2 dd2Var3 = this.T2;
        if (dd2Var3 != null) {
            ArrayList arrayList3 = dd2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            dd2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.o2 && (launchActivity = this.b2) != null && !launchActivity.isFinishing() && (dd2Var = this.T2) != null) {
            LaunchActivity launchActivity2 = this.b2;
            k5 k5Var = this.n1;
            long j = dd2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (dd2Var2 = sharedInstance.groupCall) != null && (groupCall = dd2Var2.b) != null && groupCall.id == j) {
                T0(launchActivity2, k5Var, null, null, false, null);
            } else {
                ep7.e().a(new h95(j, launchActivity2, k5Var), ep7.v2);
            }
        }
    }

    public final boolean H0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            dd2 dd2Var = this.T2;
            if (dd2Var != null && (groupCall = dd2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return fd2.w(14, this.S2);
    }

    public final void H1() {
        boolean z;
        long j;
        String str;
        dd2 dd2Var;
        if (this.l3 != null) {
            int i = 0;
            if (x96.a() && (dd2Var = this.T2) != null && !dd2Var.k() && s5 == this) {
                z = true;
            } else {
                z = false;
            }
            x96 x96Var = this.l3;
            if (z) {
                if (!x96Var.d) {
                    final x96 x96Var2 = this.l3;
                    Context context = getContext();
                    int i2 = this.n1.a;
                    TLRPC.Chat chat = this.S2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!x96Var2.d) {
                        x96Var2.d = true;
                        final zm3 X = DictationAsr.X(sn3.c(context, j));
                        boolean y = DictationAsr.y();
                        x96Var2.c = y;
                        if (y) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.y()) {
                                DictationLid.a(context);
                            }
                        }
                        StringBuilder sb = new StringBuilder("live captions: ");
                        sb.append(X);
                        if (x96Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        ks2.x(sb, str, "Dictation");
                        DictationAsr.k0((xm3) X.b, false, new ym3() {
                            @Override
                            public final void a(boolean z2) {
                                x96 x96Var3 = x96.this;
                                zm3 zm3Var = X;
                                if (!x96Var3.d) {
                                    return;
                                }
                                if (!z2) {
                                    x96Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new c76(x96Var3, zm3Var, (byte) 4), "LiveCaptions");
                                x96Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (x96Var.d) {
                x96 x96Var3 = this.l3;
                if (x96Var3.d) {
                    x96Var3.d = false;
                    Thread thread = x96Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        x96Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                aa6 aa6Var = this.k3;
                aa6Var.getClass();
                ArrayList arrayList = new ArrayList(aa6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    z96 z96Var = (z96) obj;
                    aa6Var.a.remove(z96Var);
                    aa6Var.removeView(z96Var);
                }
            }
        }
    }

    public final void I0() {
        if (this.K3) {
            this.K3 = false;
            gl.r(this.q4);
        }
        if (this.L3) {
            this.L3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.v1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void I1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.I1(int, boolean):void");
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.J0():void");
    }

    public final void J1() {
        if (this.T2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.n1.a).getCurrentTime();
        dd2 dd2Var = this.T2;
        int i = currentTime - dd2Var.b.record_start_date;
        boolean z = dd2Var.w;
        a8 a8Var = this.n3;
        if (z) {
            a8Var.setSubtext(gl.h0(i, false, false));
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
        w85 w85Var = this.K1;
        if ((w85Var == null || this.T2 != null) && this.Q2 == null) {
            this.P2 = 1.0f;
            this.O2 = 1.0f;
            if (w85Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            v75 v75Var = this.o4;
            gl.r(v75Var);
            v75Var.run();
            dd2 dd2Var = this.T2;
            q95 q95Var = this.J1;
            if (dd2Var != null && !dd2Var.k()) {
                q95Var.setVisibility(0);
            } else {
                q95Var.setVisibility(4);
            }
            boolean W = fd2.W(this.S2);
            a8 a8Var = this.r3;
            if (W) {
                a8Var.setText(sc6.M0(2131743132, null));
            } else {
                a8Var.setText(sc6.M0(2131743039, null));
            }
        }
        float f2 = this.O2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (t43.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.P2 = 1.0f;
            f = 1.0f;
        } else {
            t43 t43Var = t43.f;
            this.P2 = t43Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * t43Var.getInterpolation(this.O2 / 0.6f);
            f = this.O2 / 0.6f;
        }
        E1(true);
        float f3 = 1.0f - f;
        w85Var.setAlpha(f3);
        this.N1.setAlpha(f);
        this.P1.setAlpha(f);
        p95 p95Var = this.O1;
        p95Var.setAlpha(f);
        p95Var.setScaleX(interpolation);
        p95Var.setScaleY(interpolation);
        u85 u85Var = this.M1;
        u85Var.setScaleX(f3);
        u85Var.setScaleY(f3);
        u85Var.setAlpha(f3);
        this.L1.setAlpha(f3);
        this.b3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != w85Var.getVisibility()) {
            w85Var.setVisibility(i);
            u85Var.setVisibility(i);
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
        q85 q85Var = this.y1;
        q85Var.setAlpha(f);
        p85 p85Var = this.z1;
        p85Var.setAlpha(f);
        if (q85Var.getVisibility() != i) {
            q85Var.setVisibility(i);
            p85Var.setVisibility(i);
            if (i == 8) {
                n85 n85Var = this.A1;
                if (n85Var.isFocused()) {
                    n85Var.clearFocus();
                }
            }
        }
    }

    public final void L1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        dpc dpcVar = this.s1;
        if (dpcVar != null && dpcVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            q75 q75Var = this.o1;
            boolean z5 = false;
            if (sharedInstance == null) {
                dpcVar.c(2131232443, -1, 0, 0.3f, true, sc6.M0(2131743081, null), false, z);
                if (!fd2.t0(this.S2) && (!fd2.N(this.S2) || !fd2.w(3, this.S2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                ia5 ia5Var = (ia5) q75Var.c.get(dpcVar);
                if (ia5Var != null) {
                    ia5Var.d.a(z4, z);
                    dpcVar.setEnabled(z4);
                }
                dpcVar.b(true, false);
                return;
            }
            ia5 ia5Var2 = (ia5) q75Var.c.get(dpcVar);
            if (ia5Var2 != null) {
                ia5Var2.d.a(true, z);
                dpcVar.setEnabled(true);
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
                dpcVar.c(2131230919, -1, 0, 0.1f, true, sc6.M0(2131743147, null), false, z);
            } else if (z3) {
                dpcVar.c(2131230927, -1, 0, 0.3f, true, sc6.M0(2131742883, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                dpcVar.c(2131230922, -1, 0, 0.1f, true, sc6.M0(2131743145, null), false, z);
            } else {
                dpcVar.c(2131230927, -1, 0, 0.1f, true, sc6.M0(2131742883, null), false, z);
            }
            dpcVar.b(z3, z);
            Z0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.T1 != i) {
                this.T1 = i;
                gl.M3(this.U1, i);
            }
            dpc dpcVar2 = this.q1;
            if (dpcVar2.getVisibility() == 0) {
                dpcVar2.c(0, -1, 0, 1.0f, true, X0(Z0()), false, z);
                if (Z0() != 1) {
                    z5 = true;
                }
                dpcVar2.b(z5, z);
            }
        }
    }

    public final void M0() {
        int i;
        q69 q69Var = this.D1;
        if (q69Var != null) {
            float f = this.w3.b.a * this.p5.e;
            q69Var.setAlpha(f);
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
            q69 q69Var2 = this.D1;
            if (!q69Var2.O0 && f == 1.0f) {
                q69Var2.O0 = true;
            }
        }
    }

    public final void M1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.M1(boolean, boolean):void");
    }

    public final void N0() {
        boolean z = v5;
        q75 q75Var = this.o1;
        if (z) {
            q75Var.setTranslationX(0.0f);
            q75Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fm0 fm0Var = this.o5;
        if (z2) {
            q75Var.setTranslationX(fm0Var.e * gl.M(94.0f));
            q75Var.setTranslationY(0.0f);
            return;
        }
        q75Var.setTranslationX(0.0f);
        q75Var.setTranslationY(fm0Var.e * gl.M(94.0f));
    }

    public final void N1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        b95 b95Var = this.H1;
        if (b95Var != null && this.T2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.T2.P.m(); i2++) {
                long j = this.T2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.P.f(j);
                if (!groupCallParticipant.self) {
                    d85 d85Var = this.T3;
                    d85Var.getClass();
                    if (d85Var.x.get(y57.B1(groupCallParticipant.peer)) <= 0 && this.r4.get(j, 0) != 1) {
                        long B1 = y57.B1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = ce7.s1(i4).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = ce7.s1(i4).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(cec.k(user, true), new qac(gl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new qac(gl.o()), 0);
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
                String J0 = sc6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                b95Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            qoa subtitleTextView = b95Var.getSubtitleTextView();
            if (j1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(sc6.G(this.T2.b.participants_count + ((!this.I1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.m4) {
                this.m4 = z;
                b95Var.invalidate();
                float f3 = 0.0f;
                b95Var.getSubtitleTextView().setPivotX(0.0f);
                b95Var.getSubtitleTextView().setPivotY(b95Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = b95Var.getSubtitleTextView().animate();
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
                gl.S3(b95Var.getAdditionalSubtitleTextView(), this.m4);
            }
        }
    }

    public final void O0() {
        boolean z = v5;
        z75 z75Var = this.e4;
        if (z) {
            z75Var.setTranslationX(0.0f);
            z75Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fm0 fm0Var = this.o5;
        if (z2) {
            z75Var.setTranslationX(fm0Var.e * gl.M(94.0f));
            z75Var.setTranslationY(0.0f);
            return;
        }
        z75Var.setTranslationX(0.0f);
        z75Var.setTranslationY(fm0Var.e * gl.M(94.0f));
    }

    public final void O1(boolean z) {
        dd2 dd2Var = this.T2;
        u75 u75Var = this.X2;
        if (dd2Var == null) {
            if (fd2.W(this.S2)) {
                u75Var.b(sc6.M0(2131743106, null), z);
                return;
            } else {
                u75Var.b(sc6.M0(2131742985, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(dd2Var.b.title);
        b95 b95Var = this.H1;
        if (!isEmpty) {
            if (!this.T2.b.title.equals(b95Var.getTitle())) {
                dd2 dd2Var2 = this.T2;
                b95 b95Var2 = this.H1;
                if (z) {
                    b95Var2.N(dd2Var2.b.title, true, 180L, null);
                    b95Var.getTitleTextView().setOnClickListener(new u65(this, (byte) 7));
                } else {
                    b95Var2.setTitle(dd2Var2.b.title);
                }
                u75Var.b(this.T2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.S2;
            if (chat != null && !chat.title.equals(b95Var.getTitle())) {
                TLRPC.Chat chat2 = this.S2;
                b95 b95Var3 = this.H1;
                if (z) {
                    b95Var3.N(chat2.title, true, 180L, null);
                    b95Var.getTitleTextView().setOnClickListener(new u65(this, (byte) 8));
                } else {
                    b95Var3.setTitle(chat2.title);
                }
                if (fd2.W(this.S2)) {
                    if (j1()) {
                        u75Var.b(this.S2.title, z);
                    } else {
                        u75Var.b(sc6.M0(2131743091, null), z);
                    }
                } else {
                    u75Var.b(sc6.M0(2131742950, null), z);
                }
            } else if (this.S2 == null) {
                b95Var.setTitle(sc6.M0(2131751780, null));
                u75Var.b(sc6.M0(2131751780, null), z);
            }
        }
        qoa titleTextView = b95Var.getTitleTextView();
        if (this.T2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new ea5(titleTextView));
                TextView textView = u75Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ea5(textView), (Drawable) null);
                TextView nextTextView = u75Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ea5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            u75Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            u75Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void P0() {
        float M;
        int i;
        float f = this.q5.f;
        s5d s5dVar = this.w3;
        float f2 = -((s5dVar.d() - this.b.getPaddingBottom()) + f + (gl.M(68.0f) * this.p5.e) + gl.M(10.0f));
        if (v5) {
            M = (1.0f - this.r5.e) * gl.M(-91.0f);
        } else if (u5) {
            M = 0.0f;
        } else {
            M = ((this.o5.e * gl.M(94.0f)) - (gl.M(104.0f) * this.T3.c)) - gl.M(91.0f);
        }
        float S1 = gl.S1(M, f2, s5dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.s2) + S1) - this.t0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - gl.M(250.0f));
        aa6 aa6Var = this.k3;
        if (aa6Var != null) {
            i = aa6Var.getContentHeight();
            aa6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f3 = i;
        bb5 bb5Var = this.V1;
        bb5Var.setTranslationY(S1 - f3);
        bb5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void P1() {
        float f;
        a21 a21Var;
        boolean z;
        if (this.F != null) {
            int M = gl.M(74.0f);
            float f2 = this.s2 - M;
            if (this.t0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.t0) - gl.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.t0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.F;
            b95 b95Var = this.H1;
            frameLayout.setTranslationY(gl.S1(((-frameLayout.getTop()) - this.F.getHeight()) + paddingTop + gl.M(10.0f), b95Var.getY() + (-this.F.getTop()) + b95Var.getHeight(), f));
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
            this.D1.setTranslationY((-this.w3.d()) + this.b.getPaddingBottom() + ((-this.p5.e) * gl.M(64.0f)));
        }
    }

    public final void R0() {
        boolean z;
        float f = this.p5.e;
        float S1 = gl.S1(0.25f, 1.0f, f);
        ImageView imageView = this.C1;
        imageView.setScaleX(S1);
        imageView.setScaleY(gl.S1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float S12 = gl.S1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.B1;
        imageView2.setScaleX(S12);
        imageView2.setScaleY(gl.S1(0.25f, 1.0f, f2));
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
        hb5 hb5Var = this.O4;
        if (hb5Var != null) {
            hb5Var.a.setRoundCorners(gl.M(8.0f));
            hb5 hb5Var2 = this.O4;
            hb5Var2.h = false;
            hb5Var2.j(false);
            this.O4.invalidate();
            this.T3.invalidate();
        }
        xc5 xc5Var = this.M4;
        if (xc5Var != null && !this.Q4 && xc5Var.getParent() != null) {
            this.b.removeView(this.M4);
        }
        xc5 xc5Var2 = this.M4;
        if (xc5Var2 != null) {
            xc5Var2.setProgressToAvatarPreview(0.0f);
            this.M4.setAboutVisible(false);
            this.M4.getAvatarImageView().setAlpha(1.0f);
        }
        ma5 ma5Var = this.P4;
        if (ma5Var != null) {
            ma5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = pqb.Bh;
            iArr[0] = pqb.w0(null, i2, false);
            iArr[1] = gl.S0(this.N3, 1.0f, pqb.w0(null, pqb.Ch, false), pqb.w0(null, pqb.qh, false));
            iArr[2] = gl.S0(this.N3, 1.0f, pqb.w0(null, pqb.bh, false), pqb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = pqb.w0(null, pqb.Ah, false);
            iArr[1] = gl.S0(this.N3, 1.0f, pqb.w0(null, pqb.ph, false), pqb.w0(null, pqb.qh, false));
            iArr[2] = pqb.w0(null, pqb.oh, false);
        } else if (i == 1) {
            iArr[0] = pqb.w0(null, pqb.xh, false);
            iArr[1] = gl.S0(this.N3, 1.0f, pqb.w0(null, pqb.sh, false), pqb.w0(null, pqb.th, false));
            iArr[2] = pqb.w0(null, pqb.rh, false);
        } else if (i1(i)) {
            iArr[0] = pqb.w0(null, pqb.bi, false);
            iArr[1] = pqb.w0(null, pqb.ci, false);
            iArr[2] = pqb.w0(null, pqb.di, false);
        } else {
            int i3 = pqb.Bh;
            iArr[0] = pqb.w0(null, i3, false);
            iArr[1] = gl.S0(this.N3, 1.0f, pqb.w0(null, pqb.Dh, false), pqb.w0(null, pqb.Eh, false));
            iArr[2] = gl.S0(this.N3, 1.0f, pqb.w0(null, pqb.bh, false), pqb.w0(null, i3, false));
        }
        if (i1(i)) {
            iArr[3] = en2.f(0.5f, pqb.w0(null, pqb.Zh, false), pqb.w0(null, pqb.bi, false));
        } else if (i == 1) {
            iArr[3] = en2.f(0.75f, pqb.w0(null, pqb.sh, false), en2.f(0.5f, pqb.w0(null, pqb.wh, false), pqb.w0(null, pqb.yh, false)));
        } else {
            iArr[3] = en2.f(0.5f, pqb.w0(null, pqb.Ah, false), pqb.w0(null, pqb.zh, false));
        }
    }

    public final void W0(ed2 ed2Var) {
        ed2 ed2Var2;
        if (ed2Var == null) {
            this.b2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            d85 d85Var = this.T3;
            if (d85Var.r != null) {
                return;
            }
            boolean z = v5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.i4;
            q95 q95Var = this.J1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    q95Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                    this.i4 = null;
                }
                ArrayList arrayList = new ArrayList();
                qc5 qc5Var = this.g4;
                ArrayList arrayList2 = this.R3;
                ArrayList arrayList3 = this.S3;
                if (ed2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        hb5 hb5Var = (hb5) arrayList3.get(i2);
                        oa5 oa5Var = hb5Var.c;
                        if (oa5Var != null) {
                            oa5Var.setRenderer(null);
                            ma5 ma5Var = hb5Var.d;
                            if (ma5Var != null) {
                                ma5Var.setRenderer(null);
                            }
                            oa5 oa5Var2 = hb5Var.e;
                            if (oa5Var2 != null) {
                                oa5Var2.setRenderer(null);
                            }
                            arrayList.add(hb5Var.x);
                            hb5Var.b(false);
                            hb5Var.animate().alpha(0.0f).setListener(new a95(this, hb5Var, (byte) 0));
                        }
                    }
                    this.F4 = false;
                    qc5Var.H(this.f4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        hb5 hb5Var2 = (hb5) arrayList3.get(i3);
                        if (hb5Var2.e != null && ((ed2Var2 = hb5Var2.x) == null || !ed2Var2.equals(ed2Var))) {
                            arrayList.add(hb5Var2.x);
                            hb5Var2.b(false);
                            ma5 ma5Var2 = hb5Var2.d;
                            if (ma5Var2 != null) {
                                ma5Var2.setRenderer(null);
                            }
                            oa5 oa5Var3 = hb5Var2.c;
                            if (oa5Var3 != null) {
                                oa5Var3.setRenderer(null);
                            }
                            hb5Var2.animate().alpha(0.0f).setListener(new a95(this, hb5Var2, (byte) 1));
                        }
                    }
                    this.F4 = true;
                    qc5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        gl.d3(new pf4(this, arrayList, (byte) 20));
                    }
                }
                ViewTreeObserver viewTreeObserver = q95Var.getViewTreeObserver();
                ip1 ip1Var = new ip1(this, ed2Var, !d85Var.b);
                this.i4 = ip1Var;
                viewTreeObserver.addOnPreDrawListener(ip1Var);
                return;
            }
            if (onPreDrawListener != null) {
                q95Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            if (ed2Var != null) {
                z75 z75Var = this.e4;
                if (z75Var.getVisibility() != 0) {
                    z75Var.setVisibility(0);
                    na5 na5Var = this.h4;
                    na5Var.G(z75Var, false);
                    this.l2 = true;
                    if (!d85Var.b) {
                        ArrayList arrayList4 = na5Var.e;
                        a66 a66Var = (a66) z75Var.getLayoutManager();
                        if (a66Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((ed2) arrayList4.get(i)).equals(ed2Var)) {
                                    a66Var.g1(i, gl.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = q95Var.getViewTreeObserver();
                    z zVar = new z(this, ed2Var, (byte) 3);
                    this.i4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                d85Var.h(ed2Var);
                gl.W3(z75Var);
            } else if (q95Var.getVisibility() != 0) {
                q95Var.setVisibility(0);
                E0(false);
                this.l2 = true;
                ViewTreeObserver viewTreeObserver3 = q95Var.getViewTreeObserver();
                f95 f95Var = new f95(this, (byte) 0);
                this.i4 = f95Var;
                viewTreeObserver3.addOnPreDrawListener(f95Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = q95Var.getViewTreeObserver();
                f95 f95Var2 = new f95(this, (byte) 1);
                this.i4 = f95Var2;
                viewTreeObserver4.addOnPreDrawListener(f95Var2);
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
        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(a1()));
        if (M0 != null && !fd2.t0(M0)) {
            TLRPC.ChatFull N0 = ce7.s1(i2).N0(a1());
            String K = fd2.K(this.S2, false);
            if (!TextUtils.isEmpty(K)) {
                str = uv6.o(ce7.s1(i2).N2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = ce7.l1(this.S2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new xi1(this, N0, z, (byte) 4));
                return;
            }
            p1(null, str, true, z);
        } else if (this.T2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                dd2 dd2Var = this.T2;
                exportgroupcallinvite.call = dd2Var.h(dd2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new c75(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView d1() {
        if (!v5) {
            d85 d85Var = this.T3;
            if (d85Var.b) {
                return d85Var.getUndoView();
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
        ed2 ed2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = ep7.w2;
        q95 q95Var = this.J1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            dd2 dd2Var = this.T2;
            if (dd2Var != null && dd2Var.b.id == l.longValue()) {
                dd2 dd2Var2 = this.T2;
                if (dd2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.m2 > 0L ? 1 : (this.m2 == 0L ? 0 : -1));
                k5 k5Var = this.n1;
                if (i9 == 0 && (((b2 = this.z3) == 7 || b2 == 5 || b2 == 6) && !dd2Var2.k())) {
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
                        yc4.g(th, true);
                    }
                    this.m2 = SystemClock.elapsedRealtime();
                    gl.e3(new w65(this, (byte) 3), 3000L);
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
                int childCount = q95Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = q95Var.getChildAt(i10);
                    if (childAt instanceof xc5) {
                        ((xc5) childAt).a(true, false);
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
                                ArrayList arrayList = ce7.s1(k5Var.a).y;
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
                            if (fg3.D(longValue)) {
                                TLRPC.User X1 = ce7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.T2.b.participants_count < 250 || cec.y(X1) || X1.verified || i8 != 0) {
                                        d1().k(0L, 44, X1, this.S2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = ce7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.T2.b.participants_count < 250 || !fd2.r0(M02) || M02.verified || i8 != 0) {
                                    d1().k(0L, 44, M02, this.S2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == ep7.y2) {
            d85 d85Var = this.T3;
            if (d85Var.b && this.T2 != null) {
                boolean c = d85Var.c();
                dd2 dd2Var3 = this.T2;
                if (dd2Var3 != null && d85Var.b && (ed2Var = d85Var.e) != null && dd2Var3.d.f(y57.B1(ed2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    ed2 ed2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.j2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        ed2 ed2Var3 = (ed2) arrayList2.get(i8);
                        if (this.T2.P.g(y57.B1(ed2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = ed2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && d85Var.d != y57.B1(groupCallParticipant3.peer)) {
                                ed2Var2 = ed2Var3;
                            }
                        }
                        i8++;
                    }
                    if (ed2Var2 != null) {
                        W0(ed2Var2);
                    }
                }
            }
            d85Var.setVisibleParticipant(true);
            N1();
        } else if (i == ep7.Q4) {
            x1(((Float) objArr[0]).floatValue());
        } else if (i == ep7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (fd2.W(this.S2)) {
                        M0 = sc6.M0(2131743096, null);
                    } else {
                        M0 = sc6.M0(2131742963, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = b00.k(new StringBuilder(sc6.M0(2131751062, null)), "\n", str);
                } else if (fd2.W(this.S2)) {
                    M0 = sc6.M0(2131743122, null);
                } else {
                    M0 = sc6.M0(2131743014, null);
                }
                AlertDialog$Builder K = ij.K(getContext(), sc6.M0(2131742950, null), M0);
                K.i(new b75(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        } else if (i == ep7.D2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == ep7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == a1()) {
                F1();
                M1(isShowing(), false);
            }
            long B1 = y57.B1(this.u2);
            dd2 dd2Var4 = this.T2;
            if (dd2Var4 != null && chatFull.id == (-B1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) dd2Var4.d.f(B1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                E0(true);
                gl.W3(q95Var);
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
                            String M03 = sc6.M0(i5, null);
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
        } else if (i == ep7.u1) {
            if (((Long) objArr[0]).longValue() == a1()) {
                F1();
                M1(isShowing(), false);
            }
        } else if (i == ep7.B2) {
            int childCount2 = q95Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                na9 H = q95Var.H(q95Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof xc5) {
                        xc5 xc5Var = (xc5) view;
                        if (xc5Var.getParticipant() != null) {
                            xc5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == ep7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = y57.B1(this.u2);
            if (this.T2 != null && B12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(B12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                E0(true);
                gl.W3(q95Var);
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
                            String M04 = sc6.M0(i3, null);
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
        } else if (i == ep7.j0) {
            E0(true);
            gl.W3(q95Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = ce7.s5;
            if ((intValue & 16) != 0) {
                E0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            gl.W3(q95Var);
        } else if (i == ep7.z2) {
            z85 z85Var = this.t2;
            if (z85Var != null) {
                z85Var.a(true, true);
            }
            F1();
        } else if (i == ep7.U3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            v95 v95Var = this.i2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            v95Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.b2;
        launchActivity.a1.remove(this.n4);
        this.b2.setRequestedOrientation(-1);
        t5 = false;
        qe5 qe5Var = this.y3;
        if (qe5Var != null) {
            qe5Var.dismiss();
        }
        this.l2 = true;
        ep7.e().k(ep7.F2, new Object[0]);
        k5 k5Var = this.n1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ep7.f(i).n(this, ep7.M0);
        ep7.f(i2).n(this, ep7.w2);
        ep7.f(i2).n(this, ep7.T);
        ep7.f(i2).n(this, ep7.u1);
        ep7.f(i2).n(this, ep7.B2);
        ep7.f(i2).n(this, ep7.E0);
        ep7.f(i2).n(this, ep7.j0);
        ep7.f(i2).n(this, 2);
        ep7.f(i2).n(this, ep7.z2);
        ep7.f(i2).n(this, ep7.y2);
        ep7.f(i2).n(this, ep7.U3);
        ep7.e().n(this, ep7.Q4);
        ep7.e().n(this, ep7.D2);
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
            dd2 dd2Var = this.T2;
            if (dd2Var == null) {
                dd2 dd2Var2 = sharedInstance.groupCall;
                this.T2 = dd2Var2;
                this.h4.c = dd2Var2;
                this.T3.setGroupCall(dd2Var2);
                dd2Var = this.T2;
                this.g4.c = dd2Var;
            }
            bb5 bb5Var = this.V1;
            if (bb5Var != null) {
                bb5Var.G0(this.n1.a, dd2Var.h(false));
            }
            this.H1.setTitleRightMargin(gl.M(48.0f) << 1);
            ArrayList arrayList = this.T2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            p95 p95Var = this.O1;
            if (p95Var != null && p95Var.getVisibility() == 0) {
                this.t1.c(2131230921, -1, pqb.w0(null, pqb.uh, false), 0.3f, false, sc6.M0(2131743008, null), false, true);
                L1(true);
                if (fd2.W(this.S2)) {
                    i = 2131743125;
                } else {
                    i = 2131743024;
                }
                this.r3.setText(sc6.M0(i, null));
                q95 q95Var = this.J1;
                q95Var.setVisibility(0);
                r7 r7Var = this.c3;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(q95Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(q95Var, View.TRANSLATION_Y, gl.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(p95Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(p95Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(p95Var, property, 0.0f);
                qoa qoaVar = this.N1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(qoaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(qoaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(qoaVar, property, 0.0f);
                qoa qoaVar2 = this.P1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(qoaVar2, property2, 0.0f), ObjectAnimator.ofFloat(qoaVar2, property3, 0.0f), ObjectAnimator.ofFloat(qoaVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(t43.g);
                animatorSet.addListener(new g95(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void f1(long j, boolean z) {
        if (this.T2 != null) {
            k5 k5Var = this.n1;
            TLRPC.User X1 = ce7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                hd[] hdVarArr = {new hd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                dd2 dd2Var = this.T2;
                invitetogroupcall.call = dd2Var.h(dd2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new h75(this, j, hdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    gl.e3(new i75(this, hdVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean g1() {
        float f;
        int M = gl.M(74.0f);
        float f2 = this.s2 - M;
        if (this.t0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.t0) / ((M - this.t0) - gl.M(14.0f)));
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

    @Override
    public final boolean j0() {
        t5 = true;
        ep7.e().k(ep7.F2, new Object[0]);
        pb5.k(getContext());
        return false;
    }

    public final boolean j1() {
        dd2 dd2Var = this.T2;
        if (dd2Var != null && dd2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    public final void k1(LaunchActivity launchActivity, dd2 dd2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final cd2 cd2Var;
        if (view instanceof oa5) {
            W0(((oa5) view).getParticipant());
        } else if (view instanceof xc5) {
            B1((xc5) view);
        } else {
            boolean z2 = view instanceof pa5;
            Collection collection = null;
            ca5 ca5Var = this.I1;
            if (z2) {
                pa5 pa5Var = (pa5) view;
                if (pa5Var.getUser() != null) {
                    if (h1()) {
                        int i2 = i - ca5Var.n;
                        if (i2 >= 0 && i2 < this.T2.m.size()) {
                            l = (Long) this.T2.m.get(i - ca5Var.n);
                        } else {
                            int i3 = i - ca5Var.s;
                            if (i3 >= 0 && i3 < this.T2.l.size()) {
                                l = (Long) this.T2.l.get(i - ca5Var.s);
                            } else {
                                int i4 = i - ca5Var.f;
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
                                if (z && (cd2Var = (cd2) this.T2.k.get(l)) != null) {
                                    gv5 I = gv5.I(this.c, this.J0, pa5Var);
                                    I.l(2131232137, sc6.M0(2131749206, null), new Runnable(this) {
                                        public final ha5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            cd2 cd2Var2 = cd2Var;
                                            final ha5 ha5Var = this.b;
                                            ha5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = cd2Var2.a;
                                                    ConnectionsManager.getInstance(ha5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ha5 ha5Var2 = ha5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ce7.s1(ha5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ha5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ce7.s1(ha5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ha5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    dd2 dd2Var2 = ha5Var.T2;
                                                    if (dd2Var2 != null) {
                                                        cd2Var2.b = false;
                                                        dd2Var2.k.put(l2, cd2Var2);
                                                        ha5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = cd2Var2.a;
                                                    ConnectionsManager.getInstance(ha5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ha5 ha5Var2 = ha5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ce7.s1(ha5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ha5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ce7.s1(ha5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ha5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(cd2Var2.a));
                                                    ce7.s1(ha5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    dd2 dd2Var3 = ha5Var.T2;
                                                    if (dd2Var3 != null) {
                                                        dd2Var3.j.remove(l2);
                                                        ha5Var.T2.n.remove(l2);
                                                        ha5Var.T2.k.remove(l2);
                                                        ha5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, cd2Var.a());
                                    I.b(2131232336, sc6.M0(2131749217, null), new Runnable(this) {
                                        public final ha5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            cd2 cd2Var2 = cd2Var;
                                            final ha5 ha5Var = this.b;
                                            ha5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = cd2Var2.a;
                                                    ConnectionsManager.getInstance(ha5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ha5 ha5Var2 = ha5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ce7.s1(ha5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ha5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ce7.s1(ha5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ha5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    dd2 dd2Var2 = ha5Var.T2;
                                                    if (dd2Var2 != null) {
                                                        cd2Var2.b = false;
                                                        dd2Var2.k.put(l2, cd2Var2);
                                                        ha5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = cd2Var2.a;
                                                    ConnectionsManager.getInstance(ha5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ha5 ha5Var2 = ha5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ce7.s1(ha5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ha5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ce7.s1(ha5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ha5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(cd2Var2.a));
                                                    ce7.s1(ha5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    dd2 dd2Var3 = ha5Var.T2;
                                                    if (dd2Var3 != null) {
                                                        dd2Var3.j.remove(l2);
                                                        ha5Var.T2.n.remove(l2);
                                                        ha5Var.T2.k.remove(l2);
                                                        ha5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(pqb.c0(gl.M(8.0f), gl.M(8.0f), this.w2.getColor()));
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
                    bundle.putLong("user_id", pa5Var.getUser().id);
                    if (pa5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.b2.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == ca5Var.x) {
                if (fd2.T(this.S2) && (chat = this.S2) != null && !chat.megagroup && fd2.t0(chat)) {
                    b1(false);
                    return;
                }
                k5 k5Var = this.n1;
                TLRPC.ChatFull N0 = ce7.s1(k5Var.a).N0(a1());
                if (N0 != null) {
                    this.q2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.S2;
                    dd2 dd2Var2 = this.T2;
                    qe5 qe5Var = new qe5(context, i5, chat2, N0, dd2Var2.d, dd2Var2.n);
                    this.y3 = qe5Var;
                    qe5Var.setOnDismissListener(new b75(this, (byte) 3));
                    qe5 qe5Var2 = this.y3;
                    qe5Var2.a2 = new m75(this);
                    qe5Var2.show();
                }
            } else if (i == ca5Var.y) {
                dd2 dd2Var3 = this.T2;
                if (dd2Var3 != null && dd2Var3.b != null) {
                    jec jecVar = new jec(launchActivity, this.a, new f63());
                    dd2 dd2Var4 = this.T2;
                    if (dd2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(dd2Var4.e).map(new xz((byte) 8)).collect(Collectors.toSet());
                    }
                    jecVar.s2.addAll(collection);
                    jecVar.g1(false, true);
                    jecVar.r2 = new w65(this, (byte) 9);
                    jecVar.g1(false, true);
                    jecVar.t2 = new ze2(this, dd2Var, (byte) 25);
                    jecVar.show();
                }
            } else if (i == ca5Var.E) {
                q1();
            }
        }
    }

    public final void l1(nx0 nx0Var, hd hdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.q2) {
            e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
            if (eVar instanceof cv1) {
                boolean ea = ((cv1) eVar).ea();
                this.q2 = true;
                this.r2 = true;
                kg kgVar = new kg(nx0Var, editTextBoldCursor, z, hdVar, (byte) 19);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                gl.e3(kgVar, j);
                return;
            }
            this.q2 = true;
            this.r2 = true;
            if (nx0Var != null) {
                nx0Var.w0(true);
            } else if (hdVar != null) {
                hdVar.k(true);
            }
            if (z) {
                gl.e3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void n1() {
        w5 = true;
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((hb5) arrayList.get(i)).j(false);
        }
        o95 o95Var = this.E1;
        kyc kycVar = o95Var.w;
        if (kycVar != null) {
            kycVar.b(false);
        }
        o95Var.G = true;
        this.A1.r();
    }

    public final void o1() {
        w5 = false;
        this.I1.f();
        z75 z75Var = this.e4;
        if (z75Var.getVisibility() == 0) {
            this.h4.G(z75Var, false);
        }
        if (v5) {
            this.g4.I(this.f4, false);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((hb5) arrayList.get(i)).j(true);
        }
        o95 o95Var = this.E1;
        kyc kycVar = o95Var.w;
        if (kycVar != null) {
            kycVar.b(true);
        }
        o95Var.G = false;
        this.A1.s();
    }

    @Override
    public final void onAudioSettingsChanged() {
        L1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            x1(0.0f);
        }
        q95 q95Var = this.J1;
        if (q95Var.getVisibility() == 0) {
            gl.W3(q95Var);
        }
        z75 z75Var = this.e4;
        if (z75Var.getVisibility() == 0) {
            gl.W3(z75Var);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((hb5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        z85 z85Var = this.t2;
        if (z85Var != null) {
            z85Var.a(false, false);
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
            ((hb5) arrayList.get(i)).j(true);
        }
        z85 z85Var = this.t2;
        if (z85Var != null && VoIPService.getSharedInstance() != null) {
            z85Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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

    @Override
    public final void p0() {
        try {
            super.p0();
            RadialProgressView radialProgressView = this.X1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(pqb.w0(null, pqb.Fh, false));
            }
            r7 r7Var = this.b3;
            if (r7Var != null) {
                int i = pqb.Yg;
                r7Var.O(pqb.w0(null, i, false), false);
                r7Var.O(pqb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(pqb.w0(null, pqb.Vg, false));
            }
            int w0 = pqb.w0(null, pqb.Yg, false);
            A1(this.s3, w0);
            A1(this.t3, w0);
            A1(this.g3, w0);
            A1(this.h3, w0);
            A1(this.i3, w0);
            A1(this.r3, pqb.w0(null, pqb.mh, false));
            A1(this.e3, w0);
            A1(this.f3, w0);
            A1(this.m3, w0);
            A1(this.n3, w0);
            A1(this.o3, w0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.p1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void q1() {
        dd2 dd2Var = this.T2;
        if (dd2Var != null && dd2Var.b != null) {
            hd hdVar = new hd(3, null, getContext());
            hdVar.q(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.T2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new loc(this, hdVar, exportgroupcallinvite, (byte) 1));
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
                M0 = ce7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = ce7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                    yo5 yo5Var = this.a4;
                    if (yo5Var == null || !yo5Var.g()) {
                        TLRPC.User f = pdc.h(k5Var.a).f();
                        yo5 yo5Var2 = new yo5(0, true, true);
                        this.a4 = yo5Var2;
                        yo5Var2.I = true;
                        yo5Var2.S = true;
                        yo5Var2.H = true;
                        yo5Var2.K = true;
                        yo5Var2.T = true;
                        yo5Var2.a = this.b2.N().getLastFragment();
                        yo5 yo5Var3 = this.a4;
                        s95 s95Var = new s95(this, j);
                        this.b4 = s95Var;
                        yo5Var3.b = s95Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        yo5Var3.n(z, new w65(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = ij.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = sc6.M0(2131743412, null);
                    } else {
                        M02 = sc6.M0(2131751416, null);
                    }
                    String str7 = M02;
                    final hd hdVar = alertDialog$Builder.a;
                    hdVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131743040;
                    } else {
                        i15 = 2131751419;
                    }
                    hdVar.U = sc6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (ce7.s1(i20).N0(j2) == null) {
                            ce7.s1(i20).e3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = pqb.Yg;
                    nrb.X(editText2, i21, null);
                    if (i19 > 0) {
                        M03 = sc6.M0(2131743412, null);
                    } else {
                        M03 = sc6.M0(2131751416, null);
                    }
                    editText2.setHint(M03);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(pqb.T(context));
                    editText2.setMaxLines(4);
                    editText2.setRawInputType(147457);
                    editText2.setImeOptions(6);
                    if (i19 > 0) {
                        i16 = 70;
                    } else {
                        i16 = 255;
                    }
                    vh vhVar = new vh(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r23] = vhVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(pqb.w0(null, pqb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (sc6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, que.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (sc6.a0) {
                        i18 = gl.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = gl.M(8.0f);
                    if (sc6.a0) {
                        M = 0;
                    } else {
                        M = gl.M(24.0f);
                    }
                    editText2.setPadding(i18, M2, M, gl.M(8.0f));
                    editText2.addTextChangedListener(new wh(i16, numberTextView));
                    gl.U3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final kf kfVar = new kf(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(sc6.M0(2131745666, null), kfVar);
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    hdVar.O = new ve(editText2, (byte) 1);
                    frameLayout3.addView(editText2, que.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    gl.F3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                hd hdVar2 = hdVar;
                                if (hdVar2.isShowing()) {
                                    kfVar.w(hdVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    hdVar.j(pqb.w0(null, pqb.lh, false));
                    hdVar.show();
                    hdVar.o(pqb.w0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = ij.a;
                    if (fg3.D(j)) {
                        TLRPC.User X1 = ce7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = ce7.s1(i22).M0(Long.valueOf(-j)).title;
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
                    String M04 = sc6.M0(i10, r15);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M04;
                    LinearLayout j3 = ck9.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = pqb.Yg;
                    nrb.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (sc6.a0) {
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
                    editText3.setHint(sc6.M0(i13, str5));
                    editText3.setBackground(pqb.T(context2));
                    editText3.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        nrb.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (sc6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(sc6.M0(2131748778, null));
                        editText.setBackground(pqb.T(context2));
                        editText.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                    } else {
                        editText = null;
                    }
                    gl.F3(editText3);
                    j3.addView(editText3, que.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, que.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(j3);
                    EditText editText4 = editText;
                    ef efVar = new ef(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(sc6.M0(2131745666, null), efVar);
                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                    hdVar2.O = new ff(editText3, editText4, (byte) 0);
                    hdVar2.j(pqb.w0(null, pqb.lh, false));
                    hdVar2.show();
                    hdVar2.o(pqb.w0(null, i23, false));
                    gf gfVar = new gf(hdVar2, efVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(gfVar);
                    } else {
                        editText3.setOnEditorActionListener(gfVar);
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
                    sharedInstance.setParticipantVolume(groupCallParticipant, fd2.H(groupCallParticipant));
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
                int i24 = pqb.gh;
                hd hdVar3 = alertDialog$Builder3.a;
                hdVar3.J = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = pqb.Yg;
                nrb.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (sc6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                rb0 rb0Var = new rb0((kqb) null);
                rb0Var.s(gl.M(12.0f));
                de0 de0Var = new de0(getContext());
                de0Var.setRoundRadius(gl.M(20.0f));
                if (sc6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(de0Var, que.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                rb0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    de0Var.g(user, rb0Var);
                    str = cec.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    de0Var.g(chat, rb0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                me4.w(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (sc6.a0) {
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
                        textView3.setText(sc6.M0(2131743065, null));
                        ck9.r(null, null, 2131743066, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(sc6.M0(2131742989, null));
                        if (fd2.W(this.S2)) {
                            ck9.r(null, null, 2131743108, new Object[]{str, str2}, textView2);
                        } else {
                            ck9.r(null, null, 2131742990, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(sc6.M0(2131743046, null));
                    ck9.r(null, null, 2131743047, new Object[]{str, str2}, textView2);
                }
                boolean z3 = sc6.a0;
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
                frameLayout4.addView(textView3, que.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (sc6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, que.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(sc6.M0(2131742955, null), new d44(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(sc6.M0(2131743048, null), new ps0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(sc6.M0(2131752562, r12), r12);
                hdVar3.j(pqb.w0(r12, pqb.lh, false));
                hdVar3.show();
                if (i == 2 && (textView = (TextView) hdVar3.c(-1)) != null) {
                    nrb.X(textView, pqb.mh, r12);
                }
            }
        }
    }

    @Override
    public final void show() {
        super.show();
        H1();
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 2) {
            P0();
            N0();
            O0();
            float f3 = 1.0f - this.o5.e;
            q75 q75Var = this.o1;
            q75Var.setAlpha(f3);
            this.T3.setProgressToHideUi(f);
            this.e4.invalidate();
            this.b.invalidate();
            q75Var.invalidate();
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

    public final void t1(boolean r18, defpackage.xc5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.t1(boolean, xc5):void");
    }

    public final void u1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.A1.setText("");
        dd2 dd2Var = this.T2;
        if (dd2Var != null && dd2Var.b != null && (h = dd2Var.h(dd2Var.a)) != null) {
            dd2 dd2Var2 = this.T2;
            long j2 = dd2Var2.b.id;
            TLRPC.Peer peer = dd2Var2.J;
            if (peer != null) {
                j = fg3.n(peer);
            } else {
                j = pdc.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void v1(float f) {
        float f2;
        int i;
        int i2;
        this.N3 = f;
        d85 d85Var = this.T3;
        if (d85Var == null) {
            f2 = 0.0f;
        } else {
            f2 = d85Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = pqb.ah;
        int w0 = pqb.w0(null, i3, false);
        int i4 = pqb.Xg;
        int S0 = gl.S0(f, 1.0f, w0, pqb.w0(null, i4, false));
        this.O3 = S0;
        this.G1.setBackgroundColor(S0);
        this.b3.I(-14472653);
        this.Y1.setColorFilter(new PorterDuffColorFilter(this.O3, PorterDuff.Mode.MULTIPLY));
        this.H0 = gl.S0(max, 1.0f, pqb.w0(null, i3, false), pqb.w0(null, i4, false));
        int S02 = gl.S0(f, 1.0f, pqb.w0(null, pqb.bh, false), pqb.w0(null, pqb.kh, false));
        v95 v95Var = this.i2;
        if (v95Var != null) {
            v95Var.j = S02;
            sb sbVar = v95Var.g;
            if (sbVar != null) {
                sbVar.invalidate();
            }
        }
        this.w2.setColor(S02);
        this.x1.setColor(S02);
        this.y1.invalidate();
        q95 q95Var = this.J1;
        q95Var.setGlowColor(S02);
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
        int S03 = gl.S0(f, 1.0f, pqb.w0(null, pqb.uh, false), pqb.w0(null, pqb.vh, false));
        this.t1.a(S03, S03);
        int S04 = gl.S0(f, 1.0f, pqb.w0(null, pqb.ch, false), pqb.w0(null, pqb.fh, false));
        int S05 = gl.S0(f, 1.0f, pqb.w0(null, pqb.dh, false), pqb.w0(null, pqb.ih, false));
        int v0 = pqb.v0(pqb.Fi, this.J0);
        int childCount = q95Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = q95Var.getChildAt(i6);
            if (childAt instanceof rc5) {
                rc5 rc5Var = (rc5) childAt;
                if (h1()) {
                    rc5Var.a(v0, v0);
                } else {
                    rc5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof xc5;
                b95 b95Var = this.H1;
                if (z) {
                    xc5 xc5Var = (xc5) childAt;
                    if (b95Var.getTag() != null) {
                        i2 = pqb.ih;
                    } else {
                        i2 = pqb.dh;
                    }
                    xc5Var.f(i2, S05);
                } else if (childAt instanceof pa5) {
                    pa5 pa5Var = (pa5) childAt;
                    if (b95Var.getTag() != null) {
                        i = pqb.ih;
                    } else {
                        i = pqb.dh;
                    }
                    pa5Var.a(i, S05);
                }
            }
        }
        this.b.invalidate();
        q95Var.invalidate();
        this.c.invalidate();
    }

    public final void w1(boolean z) {
        if (this.T2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        dd2 dd2Var = this.T2;
        togglegroupcallsettings.call = dd2Var.h(dd2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.m5 = Boolean.valueOf(z);
        E1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
        dp3 dp3Var = Utilities.d;
        Objects.requireNonNull(dp3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new ye2(dp3Var, (byte) 0), new e75(this, (byte) 0));
    }

    public final void x1(float f) {
        q95 q95Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        na9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.J2 = min;
        this.K2 = (min - this.I2) / 265.0f;
        dd2 dd2Var = this.T2;
        if (dd2Var != null && (q95Var = this.J1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) dd2Var.d.f(y57.B1(this.u2))) != null) {
            d85 d85Var = this.T3;
            if (!d85Var.b) {
                if (this.l2) {
                    arrayList = this.x2;
                } else {
                    arrayList = this.T2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = q95Var.L(indexOf + this.I1.d)) != null) {
                    View view = L.a;
                    if (view instanceof xc5) {
                        ((xc5) view).setAmplitude(f * 15.0f);
                        if (view == this.M4 && !this.d4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    z75 z75Var = this.e4;
                    if (i >= z75Var.getChildCount()) {
                        break;
                    }
                    ma5 ma5Var = (ma5) z75Var.getChildAt(i);
                    if (y57.B1(ma5Var.getParticipant().peer) == y57.B1(groupCallParticipant.peer)) {
                        ma5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            d85Var.i(groupCallParticipant, f * 15.0f);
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
        q95 q95Var;
        int M;
        int i;
        float f2;
        this.s2 = f;
        this.J1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) q95Var.getLayoutParams()).topMargin));
        float M2 = f - gl.M(74.0f);
        int i2 = ((this.t0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.t0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        d85 d85Var = this.T3;
        x75 x75Var = this.Y2;
        u75 u75Var = this.X2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.t0) / (a.getCurrentActionBarHeight() + ((M - this.t0) - gl.M(14.0f))));
            if (gl.P1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (gl.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.N3) > 1.0E-4f) {
                v1(Math.min(1.0f, min));
            }
            float v = dp1.v(min, 0.1f, 1.2f, 1.0f);
            u75Var.setScaleX(Math.max(0.9f, v));
            u75Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            u75Var.setAlpha((1.0f - d85Var.c) * Math.max(0.0f, f3));
            x75Var.setScaleX(Math.max(0.9f, v));
            x75Var.setScaleY(Math.max(0.9f, v));
            x75Var.setAlpha((1.0f - d85Var.c) * Math.max(0.0f, f3));
        } else {
            u75Var.setScaleX(1.0f);
            u75Var.setScaleY(1.0f);
            u75Var.setAlpha(1.0f - d85Var.c);
            x75Var.setScaleX(1.0f);
            x75Var.setScaleY(1.0f);
            x75Var.setAlpha(1.0f - d85Var.c);
            if (this.N3 > 1.0E-4f) {
                v1(0.0f);
            }
            i = 0;
        }
        P0();
        float f4 = i;
        this.u3.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(53.0f)) - f4));
        this.a3.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(44.0f)) - f4));
        w85 w85Var = this.K1;
        if (w85Var != null) {
            w85Var.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(44.0f)) - f4));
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
    public final void onMediaStateUpdated(int i, int i2) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
