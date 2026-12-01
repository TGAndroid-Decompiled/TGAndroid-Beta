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
public final class jc5 extends yx0 implements kr7, VoIPService.StateListener, y94 {
    public static jc5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final pb5 A1;
    public final t69 A2;
    public float A3;
    public boolean A4;
    public final hn B1;
    public boolean B2;
    public ic5 B3;
    public boolean B4;
    public final x95 C1;
    public final rk0 C2;
    public ic5 C3;
    public RenderNode C4;
    public final cb5 D1;
    public final rk0 D2;
    public long D3;
    public float D4;
    public final ec5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final rb5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final xa5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final sa5 H4;
    public final va5 I1;
    public final Matrix I2;
    public int I3;
    public ze5 I4;
    public final era J1;
    public final Paint J2;
    public float J3;
    public qc5 J4;
    public final qb5 K1;
    public float K2;
    public int K3;
    public kd5 K4;
    public final era L1;
    public float L2;
    public boolean L3;
    public oc5 L4;
    public final zb5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final pf4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public yd2 P2;
    public final ea5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final ka5 Q3;
    public mb5 Q4;
    public final dd5 R1;
    public final String R2;
    public final ya5 R3;
    public int R4;
    public final int S1;
    public final fc5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final v95 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final y95 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public yq5 W3;
    public int W4;
    public LaunchActivity X1;
    public final r7 X2;
    public ub5 X3;
    public int X4;
    public final UndoView[] Y1;
    public final r7 Y2;
    public int Y3;
    public int Y4;
    public final l5 Z1;
    public final r7 Z2;
    public boolean Z3;
    public int Z4;
    public boolean a2;
    public final a8 a3;
    public final aa5 a4;
    public int a5;
    public lj5 b2;
    public final a8 b3;
    public final ub9 b4;
    public int b5;
    public lj5 c2;
    public final a8 c3;
    public final se5 c4;
    public int c5;
    public int d2;
    public final a8 d3;
    public final pc5 d4;
    public int d5;
    public xb5 e2;
    public final a8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final zb6 f3;
    public final te1 f4;
    public int f5;
    public jb5 g2;
    public final bc6 g3;
    public boolean g4;
    public int g5;
    public final ga5 h1;
    public boolean h2;
    public final yb6 h3;
    public final ArrayList h4;
    public final nb5 h5;
    public final l95 i1;
    public long i2;
    public final a8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final a8 j3;
    public final w85 j4;
    public Integer j5;
    public final r95 k1;
    public boolean k2;
    public final a8 k3;
    public final w95 k4;
    public final qm0 k5;
    public final src l1;
    public final RectF l2;
    public final a8 l3;
    public final on3 l4;
    public final qm0 l5;
    public final src m1;
    public boolean m2;
    public final a8 m3;
    public final w85 m4;
    public final z94 m5;
    public final src n1;
    public boolean n2;
    public final a8 n3;
    public final LongSparseIntArray n4;
    public final qm0 n5;
    public final src o1;
    public float o2;
    public final a8 o3;
    public final ia5 o4;
    public final src p1;
    public ab5 p2;
    public final a8 p3;
    public final fa5 p4;
    public final src q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final src r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final s95 s1;
    public final Paint s2;
    public final p8d s3;
    public final t69 s4;
    public final Paint t1;
    public final ArrayList t2;
    public w85 t3;
    public byte t4;
    public final ra5 u1;
    public final ArrayList u2;
    public rg5 u3;
    public boolean u4;
    public final qa5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final oa5 w1;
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
    public a99 z1;
    public final t69 z2;
    public final ic5[] z3;
    public final ba5 z4;

    public jc5(final LaunchActivity launchActivity, k5 k5Var, yd2 yd2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((atb) null, (Context) launchActivity, true, true);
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
        this.s3 = new p8d(new w85(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new ic5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new te1();
        this.h4 = new ArrayList();
        this.j4 = new w85(this, (byte) 0);
        this.k4 = new w95(this);
        this.l4 = new on3((byte) 13);
        this.m4 = new w85(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new nb5(this);
        q53 q53Var = q53.f;
        this.k5 = new qm0(2, this, q53Var, 350L);
        this.l5 = new qm0(3, this, q53Var, 220L, true);
        this.m5 = new z94(4, this, q53Var, 350L);
        final jc5 jc5Var = this;
        jc5Var.n5 = new qm0(5, this, q53Var, 350L);
        gl.T(jc5Var.getWindow());
        jc5Var.Q0 = true;
        jc5Var.j1 = k5Var;
        jc5Var.P2 = yd2Var;
        jc5Var.N2 = inputPeer;
        jc5Var.O2 = chat;
        jc5Var.R2 = str;
        jc5Var.a = k5Var.a;
        jc5Var.Q2 = z;
        jc5Var.H0 = new c73();
        jc5Var.O0 = true;
        jc5Var.P0 = true;
        jc5Var.S1 = fg7.s1(jc5Var.a).l4.D.f();
        jc5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        jc5Var.x0 = new ha5(jc5Var);
        jc5Var.r = true;
        jc5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            jc5Var.getWindow().setNavigationBarColor(-16777216);
        }
        jc5Var.s = true;
        jc5Var.E0 = -1;
        jc5Var.H4 = new sa5(jc5Var);
        jc5Var.setOnDismissListener(new c95(jc5Var, (byte) 0));
        jc5Var.o0 = (byte) 75;
        ec5 ec5Var = new ec5(jc5Var, launchActivity);
        jc5Var.E1 = ec5Var;
        ji2 ji2Var = new ji2(true);
        int i2 = etb.hh;
        ji2Var.b(etb.u0(i2));
        ji2Var.d();
        cb5 cb5Var = new cb5(jc5Var, launchActivity, ji2Var);
        jc5Var.D1 = cb5Var;
        cb5Var.setSubtitle("");
        cb5Var.getSubtitleTextView().setVisibility(0);
        cb5Var.u();
        cb5Var.getAdditionalSubtitleTextView().setPadding(gl.M(24.0f), 0, 0, 0);
        gl.R3(1.0f, cb5Var.getAdditionalSubtitleTextView(), jc5Var.i4, false);
        cb5Var.getAdditionalSubtitleTextView().setTextColor(etb.u0(i2));
        int i3 = etb.ch;
        cub.l(cb5Var, 6, i3, null);
        cb5Var.setBackButtonImage(2131231246);
        cb5Var.setOccupyStatusBar(false);
        cb5Var.setAllowOverlayTitle(false);
        int i4 = etb.Yg;
        cub.l(cb5Var, 1, i4, null);
        cub.l(cb5Var, 3, etb.z8, null);
        cub.c(cb5Var, i4);
        cub.l(cb5Var, 6, i3, null);
        cb5Var.setActionBarMenuOnItemClick(new kb5(jc5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            jc5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                jc5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                jc5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                jc5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new x85(jc5Var, (byte) 2);
        k5Var.c().b(jc5Var, or7.v2);
        k5Var.c().b(jc5Var, or7.M0);
        k5Var.c().b(jc5Var, or7.T);
        k5Var.c().b(jc5Var, or7.u1);
        k5Var.c().b(jc5Var, or7.A2);
        k5Var.c().b(jc5Var, or7.E0);
        k5Var.c().b(jc5Var, or7.j0);
        k5Var.c().b(jc5Var, 2);
        k5Var.c().b(jc5Var, or7.y2);
        k5Var.c().b(jc5Var, or7.x2);
        k5Var.c().b(jc5Var, or7.T3);
        or7.e().b(jc5Var, or7.Q4);
        or7.e().b(jc5Var, or7.C2);
        jc5Var.U1 = launchActivity.getResources().getDrawable(2131232748).mutate();
        t69 t69Var = new t69(2131624342, gl.M(46.0f), gl.M(46.0f), true, null);
        jc5Var.z2 = t69Var;
        jc5Var.A2 = new t69(2131624045, gl.M(46.0f), gl.M(46.0f), true, null);
        pb5 pb5Var = new pb5(jc5Var, launchActivity);
        jc5Var.A1 = pb5Var;
        jc5Var.b = pb5Var;
        pb5Var.setClipToPadding(false);
        jc5Var.b.setFocusable(true);
        jc5Var.b.setFocusableInTouchMode(true);
        jc5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = jc5Var.b;
        int i5 = jc5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        jc5Var.b.setKeepScreenOn(true);
        jc5Var.b.setClipChildren(false);
        jc5Var.O1 = new ImageReceiver(jc5Var.b);
        if (inputPeer != null) {
            era eraVar = new era(launchActivity);
            jc5Var.J1 = eraVar;
            eraVar.setGravity(17);
            eraVar.setTextColor(-1);
            eraVar.setTypeface(gl.o());
            eraVar.setTextSize(18);
            eraVar.k(ue6.L0(2131743077));
            jc5Var.b.addView(eraVar, vxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            qb5 qb5Var = new qb5(jc5Var, launchActivity);
            jc5Var.K1 = qb5Var;
            qb5Var.setGravity(17);
            qb5Var.setTextColor(-1);
            qb5Var.setTypeface(gl.o());
            qb5Var.setTextSize(60);
            jc5Var.b.addView(qb5Var, vxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            era eraVar2 = new era(launchActivity);
            jc5Var.L1 = eraVar2;
            eraVar2.setGravity(17);
            eraVar2.setTextColor(-1);
            eraVar2.setTypeface(gl.o());
            eraVar2.setTextSize(18);
            jc5Var.b.addView(eraVar2, vxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        rb5 rb5Var = new rb5(jc5Var, launchActivity);
        jc5Var.F1 = rb5Var;
        rb5Var.setClipToPadding(false);
        rb5Var.setClipChildren(false);
        zb5 zb5Var = new zb5(jc5Var);
        jc5Var.M1 = zb5Var;
        zb5Var.o = q53Var;
        zb5Var.d = (short) 350;
        zb5Var.c = (short) 350;
        zb5Var.e = (short) 350;
        zb5Var.C = false;
        rb5Var.setItemAnimator(zb5Var);
        rb5Var.setOnScrollListener(new sb5(jc5Var));
        rb5Var.setVerticalScrollBarEnabled(false);
        jc5Var.getContext();
        pf4 pf4Var = new pf4(q5 ? 6 : 2, rb5Var);
        jc5Var.N1 = pf4Var;
        rb5Var.setLayoutManager(pf4Var);
        l95 l95Var = new l95(jc5Var);
        jc5Var.i1 = l95Var;
        pf4Var.O = l95Var;
        rb5Var.i(new m95(jc5Var));
        pf4Var.W = false;
        jc5Var.b.addView(rb5Var, vxe.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        rb5Var.setAdapter(ec5Var);
        rb5Var.setTopBottomSelectorRadius(13);
        cub.I(etb.Vg, rb5Var);
        rb5Var.setOnItemClickListener(new iv2(jc5Var, launchActivity, yd2Var, (byte) 13));
        rb5Var.setOnItemLongClickListener(new x85(jc5Var, (byte) 3));
        ub9 ub9Var = new ub9(launchActivity);
        jc5Var.b4 = ub9Var;
        jc5Var.b.addView(ub9Var, vxe.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        se5 se5Var = new se5(yd2Var, jc5Var.a, jc5Var);
        jc5Var.c4 = se5Var;
        ub9Var.setAdapter(se5Var);
        r85 r85Var = new r85(6, false);
        ub9Var.setLayoutManager(r85Var);
        r85Var.O = new o95(jc5Var);
        ub9Var.setOnItemClickListener(new ib9(jc5Var) {
            public final jc5 b;

            {
                this.b = jc5Var;
            }

            @Override
            public final void c(int i6, View view) {
                byte b = r2;
                jc5 jc5Var2 = this.b;
                switch (b) {
                    case 0:
                        oc5 oc5Var = (oc5) view;
                        if (oc5Var.getVideoParticipant() == null) {
                            jc5Var2.Q0(new zd2(oc5Var.getParticipant(), false));
                            return;
                        } else {
                            jc5Var2.Q0(oc5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        qc5 qc5Var = (qc5) view;
                        if (qc5Var.getParticipant() != null) {
                            jc5Var2.Q0(qc5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        fd3 fd3Var = new fd3();
        fd3Var.C = false;
        fd3Var.o = q53Var;
        fd3Var.d = (short) 350;
        fd3Var.c = (short) 350;
        fd3Var.e = (short) 350;
        ub9Var.setItemAnimator(new p95(jc5Var));
        ub9Var.setOnScrollListener(new q95(jc5Var));
        se5Var.H(ub9Var, false, false);
        ub9Var.setVisibility(8);
        r95 r95Var = new r95(jc5Var, launchActivity);
        jc5Var.k1 = r95Var;
        int u0 = etb.u0(etb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        jc5Var.I2 = new Matrix();
        jc5Var.H2 = new RadialGradient(0.0f, 0.0f, gl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        jc5Var.J2 = paint;
        paint.setShader(jc5Var.H2);
        rk0 rk0Var = new rk0(9);
        jc5Var.C2 = rk0Var;
        rk0 rk0Var2 = new rk0(12);
        jc5Var.D2 = rk0Var2;
        rk0Var.a = gl.M(62.0f) * 0.45454547f;
        rk0Var.b = gl.M(72.0f) * 0.45454547f;
        rk0Var.b();
        rk0Var2.a = gl.M(65.0f) * 0.45454547f;
        rk0Var2.b = gl.M(75.0f) * 0.45454547f;
        rk0Var2.b();
        int i6 = etb.zh;
        rk0Var.d.setColor(yn2.o(etb.u0(i6), 38));
        rk0Var2.d.setColor(yn2.o(etb.u0(i6), 76));
        src srcVar = new src(launchActivity, 50.0f);
        jc5Var.o1 = srcVar;
        srcVar.setCheckable(true);
        srcVar.setTextSize(12);
        r95Var.a(srcVar);
        srcVar.setOnClickListener(new u85(jc5Var, (byte) 6));
        src srcVar2 = new src(launchActivity, 50.0f);
        jc5Var.n1 = srcVar2;
        srcVar2.setCheckable(true);
        srcVar2.setTextSize(12);
        srcVar2.d(false, false);
        srcVar2.setCrossOffset(-gl.O(3.5f));
        srcVar2.c(2131230929, -1, 0, 1.0f, true, ue6.L0(2131743131), false, false);
        src srcVar3 = new src(launchActivity, 50.0f);
        jc5Var.l1 = srcVar3;
        srcVar3.setCheckable(true);
        srcVar3.setTextSize(12);
        srcVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        srcVar3.addView((View) imageView, vxe.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        t69 t69Var2 = new t69(2131623962, gl.M(24.0f), gl.M(24.0f), true, null);
        jc5Var.s4 = t69Var2;
        imageView.setAnimation(t69Var2);
        srcVar3.setOnClickListener(new u85(jc5Var, (byte) 9));
        r95Var.a(srcVar3);
        src srcVar4 = new src(launchActivity, 50.0f);
        jc5Var.m1 = srcVar4;
        srcVar4.setCheckable(true);
        srcVar4.setTextSize(12);
        srcVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        jc5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jc5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        srcVar4.addView(imageView2, vxe.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        srcVar4.setOnClickListener(new u85(jc5Var, (byte) 10));
        r95Var.a(srcVar4);
        r95Var.a(srcVar2);
        src srcVar5 = new src(launchActivity, 50.0f);
        jc5Var.p1 = srcVar5;
        srcVar5.setTextSize(12);
        srcVar5.c(2131230921, -1, etb.u0(etb.uh), 0.3f, false, ue6.L0(2131743006), false, false);
        srcVar5.setOnClickListener(new View.OnClickListener(jc5Var) {
            public final jc5 b;

            {
                this.b = jc5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                jc5 jc5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = jc5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            jc5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                jc5Var2.Y1[0].d(1, false);
                                if (jc5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    ab5 ab5Var = new ab5(jc5Var2, launchActivity3, z2);
                                    jc5Var2.p2 = ab5Var;
                                    ab5Var.setBottomPadding(jc5Var2.b.getPaddingBottom());
                                    jc5Var2.c.addView(jc5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            jc5Var2.G1(true, false);
                            jc5Var2.F1(false);
                            jc5Var2.P2.B();
                            jc5Var2.y0(true);
                            jc5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ea5 ea5Var = jc5Var2.P3;
                        lv3 lv3Var = ea5Var.i0;
                        if (ea5Var.h0) {
                            gl.r(lv3Var);
                        }
                        gl.e3(lv3Var, 3000L);
                        ea5Var.h0 = true;
                        yd2 yd2Var2 = jc5Var2.P2;
                        if (yd2Var2 != null && !yd2Var2.k()) {
                            jc5Var2.z1();
                            jc5.g1(launchActivity3, new w85(jc5Var2, (byte) 5), false, false);
                            return;
                        }
                        jc5Var2.dismiss();
                        return;
                }
            }
        });
        src srcVar6 = new src(launchActivity, 50.0f);
        jc5Var.q1 = srcVar6;
        srcVar6.setCheckable(true);
        srcVar6.b(true, false);
        srcVar6.setTextSize(12);
        srcVar6.c(2131231191, -1, 0, 1.0f, true, ue6.L0(2131742936), false, false);
        s95 s95Var = new s95(jc5Var, launchActivity);
        jc5Var.s1 = s95Var;
        s95Var.setAnimation(t69Var);
        s95Var.setScaleType(ImageView.ScaleType.CENTER);
        src srcVar7 = new src(launchActivity, 50.0f);
        jc5Var.r1 = srcVar7;
        srcVar7.setDrawBackground(false);
        srcVar7.setTextSize(12);
        srcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        srcVar7.addView(s95Var, vxe.e(50, 50, 49));
        r95Var.a(srcVar7);
        srcVar7.setOnClickListener(new u95(jc5Var));
        r95Var.a(srcVar6);
        r95Var.a(srcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        jc5Var.T1 = radialProgressView;
        radialProgressView.setSize(gl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(etb.u0(etb.Fh));
        cb5Var.setAlpha(0.0f);
        cb5Var.getBackButton().setScaleX(0.9f);
        cb5Var.getBackButton().setScaleY(0.9f);
        cb5Var.getBackButton().setTranslationX(-gl.M(14.0f));
        cb5Var.getTitleTextView().setTranslationY(gl.M(23.0f));
        cb5Var.getSubtitleTextView().setTranslationY(gl.M(20.0f));
        cb5Var.getAdditionalSubtitleTextView().setTranslationY(gl.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, etb.u0(i));
        jc5Var.X2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(ue6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new x85(jc5Var, (byte) 5));
        int i7 = etb.Zg;
        cub.Q(r7Var, etb.e0(etb.u0(i7), 6), null, cub.M(i7));
        r7Var.setOnClickListener(new u85(jc5Var, (byte) 11));
        r7Var.O(etb.u0(i), false);
        r7Var.O(etb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, etb.u0(i));
        jc5Var.Y2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232437);
        r7Var2.setContentDescription(ue6.L0(2131754803));
        cub.Q(r7Var2, etb.e0(etb.u0(i7), 6), null, cub.M(i7));
        r7Var2.setOnClickListener(new u85(jc5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, etb.u0(i));
        jc5Var.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232360);
        r7Var3.setContentDescription(ue6.L0(2131754803));
        cub.Q(r7Var3, etb.e0(etb.u0(i7), 6), null, cub.M(i7));
        r7Var3.setOnClickListener(new u85(jc5Var, (byte) 0));
        v95 v95Var = new v95(jc5Var, launchActivity, launchActivity);
        jc5Var.T2 = v95Var;
        ?? view = new View(launchActivity);
        jc5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        jc5Var.V2 = paint2;
        paint2.setColor(-12761513);
        y95 y95Var = new y95(jc5Var, jc5Var.getContext());
        jc5Var.U2 = y95Var;
        cub.X(y95Var, i, jc5Var.H0);
        y95Var.setTextSize(1, 11.0f);
        y95Var.setText(ue6.L0(2131743116));
        y95Var.setMaxLines(1);
        y95Var.setGravity(17);
        y95Var.setTypeface(gl.o());
        y95Var.setPadding(gl.M(8.0f), gl.M(0.0f), gl.M(8.0f), gl.M(0.0f));
        if (!jc5Var.d1()) {
            y95Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(jc5Var.getContext());
        jc5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(v95Var, vxe.l(1.0f, 0, -2));
        linearLayout.addView(y95Var, vxe.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        jc5Var.b.addView((View) view, vxe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.b.addView(linearLayout, vxe.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        jc5Var.b.addView(cb5Var, vxe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        jc5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, vxe.o(48, 48));
        linearLayout2.addView(r7Var2, vxe.o(48, 48));
        linearLayout2.addView(r7Var, vxe.o(48, 48));
        jc5Var.b.addView(linearLayout2, vxe.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        jc5Var.V1 = view2;
        view2.setAlpha(0.0f);
        cub.h(etb.V5, null, view2);
        jc5Var.b.addView(view2, vxe.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            jc5Var.Y1[i8] = new z95(jc5Var, launchActivity);
            jc5Var.Y1[i8].setAdditionalTranslationY(gl.M(10.0f));
            jc5Var.Y1[i8].setTranslationZ(gl.M(5.0f));
            jc5Var.b.addView(jc5Var.Y1[i8], vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        jc5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        jc5Var.X2.h(l5Var, gl.M(48.0f));
        jc5Var.X2.setShowSubmenuByMove(false);
        int i9 = etb.Vg;
        cub.Q(l5Var, etb.Y(etb.u0(i9), 6, 6), null, cub.M(i9));
        r7 r7Var4 = jc5Var.X2;
        a8 d = r7Var4.d(1, 0, null, ue6.L0(2131743043), true, true, r7Var4.n0);
        jc5Var.l3 = d;
        d.n(true, false);
        r7 r7Var5 = jc5Var.X2;
        a8 d2 = r7Var5.d(2, 0, null, ue6.L0(2131742996), true, true, r7Var5.n0);
        jc5Var.m3 = d2;
        d2.n(false, true);
        int i10 = etb.nh;
        d.setCheckColor(i10);
        d.d(etb.u0(i10), etb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(etb.u0(i10), etb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(etb.u0(etb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(gl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = jc5Var.X2.f(null, ue6.L0(2131743041), 10, true, 2131232438);
        jc5Var.c3 = f;
        f.setItemHeight(56);
        a8 f2 = jc5Var.X2.f(null, ue6.L0(2131742924), 11, true, 2131232269);
        jc5Var.d3 = f2;
        f2.setItemHeight(56);
        zb6 zb6Var = new zb6(yb6.a());
        jc5Var.f3 = zb6Var;
        a8 f3 = jc5Var.X2.f(zb6Var, ue6.L0(2131744956), 14, false, 0);
        jc5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232368);
        f3.setSubtext(ue6.L0(yb6.a() ? 2131744954 : 2131744955));
        f3.getRightIcon().setBackground(etb.e0(etb.u0(i9), 1));
        int i11 = (ue6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = ue6.a0;
        rightIcon.setLayoutParams(vxe.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(yn2.f(0.3f, etb.u0(etb.Xg), -16777216));
        boolean z3 = ue6.a0;
        FrameLayout.LayoutParams d3 = vxe.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = ue6.a0 ? gl.M(60.0f) : 0;
                layoutParams.rightMargin = ue6.a0 ? 0 : gl.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        jc5Var.e3.getRightIcon().setContentDescription(ue6.L0(2131744930));
        jc5Var.e3.getRightIcon().setOnClickListener(new u85(jc5Var, (byte) 1));
        TextView b = jc5Var.X2.b(yn2.f(0.3f, etb.u0(etb.Xg), -16777216));
        jc5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = jc5Var.X2.f(jc5Var.S2, ue6.L0(ae2.W(jc5Var.O2) ? 2131743127 : 2131743026), 6, true, 2131232124);
        jc5Var.b3 = f4;
        a8 f5 = jc5Var.X2.f(jc5Var.S2, ue6.L0(2131743027), 7, false, 2131232284);
        jc5Var.i3 = f5;
        a8 e = jc5Var.X2.e(3, 2131232211, ue6.L0(2131742979));
        jc5Var.a3 = e;
        fc5 fc5Var = new fc5();
        jc5Var.S2 = fc5Var;
        a8 e2 = jc5Var.X2.e(9, 2131232360, ue6.L0(2131743078));
        jc5Var.k3 = e2;
        a8 f6 = jc5Var.X2.f(fc5Var, ue6.L0(2131742990), 5, true, 0);
        jc5Var.j3 = f6;
        fc5Var.g = f6.getImageView();
        a8 e3 = jc5Var.X2.e(12, 2131231902, ue6.L0(2131743126));
        jc5Var.o3 = e3;
        a8 e4 = jc5Var.X2.e(13, 2131230781, ue6.L0(2131743128));
        jc5Var.p3 = e4;
        a8 e5 = jc5Var.X2.e(4, 2131232095, ue6.L0(jc5Var.b1() ? 2131743021 : ae2.W(jc5Var.O2) ? 2131743123 : 2131743022));
        jc5Var.n3 = e5;
        jc5Var.X2.setPopupItemsSelectorColor(etb.u0(etb.Vg));
        jc5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = etb.Yg;
        e3.d(etb.u0(i13), etb.u0(i13));
        e4.d(etb.u0(i13), etb.u0(i13));
        jc5Var.c3.d(etb.u0(i13), etb.u0(i13));
        jc5Var.d3.d(etb.u0(i13), etb.u0(i13));
        u1(jc5Var.e3, etb.u0(i13));
        int i14 = etb.mh;
        e5.d(etb.u0(i14), etb.u0(i14));
        e.d(etb.u0(i13), etb.u0(i13));
        f4.d(etb.u0(i13), etb.u0(i13));
        f5.d(etb.u0(i13), etb.u0(i13));
        f6.d(etb.u0(i13), etb.u0(i13));
        e2.d(etb.u0(i13), etb.u0(i13));
        if (jc5Var.P2 != null) {
            jc5Var.Y0();
        }
        if (jc5Var.b1()) {
            jc5Var.e2 = new xb5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            jc5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        jc5Var.I1(false);
        jc5Var.D1.getTitleTextView().setOnClickListener(new u85(jc5Var, (byte) 2));
        aa5 aa5Var = new aa5(jc5Var, launchActivity);
        jc5Var.a4 = aa5Var;
        ba5 ba5Var = new ba5(jc5Var);
        jc5Var.z4 = ba5Var;
        aa5Var.setClipToPadding(false);
        ba5Var.C = false;
        ba5Var.o = q53.f;
        ba5Var.d = (short) 350;
        ba5Var.c = (short) 350;
        ba5Var.e = (short) 350;
        aa5Var.setItemAnimator(ba5Var);
        aa5Var.setOnScrollListener(new ca5(jc5Var));
        aa5Var.setClipChildren(false);
        a86 a86Var = new a86();
        a86Var.i1(0);
        aa5Var.setLayoutManager(a86Var);
        pc5 pc5Var = new pc5(yd2Var, jc5Var.a, jc5Var);
        jc5Var.d4 = pc5Var;
        aa5Var.setAdapter(pc5Var);
        pc5Var.F(aa5Var, false);
        aa5Var.setOnItemClickListener(new ib9(jc5Var) {
            public final jc5 b;

            {
                this.b = jc5Var;
            }

            @Override
            public final void c(int i62, View view5) {
                byte b2 = r2;
                jc5 jc5Var2 = this.b;
                switch (b2) {
                    case 0:
                        oc5 oc5Var = (oc5) view5;
                        if (oc5Var.getVideoParticipant() == null) {
                            jc5Var2.Q0(new zd2(oc5Var.getParticipant(), false));
                            return;
                        } else {
                            jc5Var2.Q0(oc5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        qc5 qc5Var = (qc5) view5;
                        if (qc5Var.getParticipant() != null) {
                            jc5Var2.Q0(qc5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        aa5Var.setOnItemLongClickListener(new x85(jc5Var, (byte) 0));
        aa5Var.setVisibility(8);
        aa5Var.i(new Object());
        ea5 ea5Var = new ea5(jc5Var, launchActivity, jc5Var.F1, aa5Var, jc5Var.N3, jc5Var.P2, this);
        jc5Var.P3 = ea5Var;
        ea5Var.setClipChildren(false);
        pc5Var.E(jc5Var.N3, ea5Var);
        if (jc5Var.b4 != null) {
            jc5Var.c4.G(jc5Var.N3, ea5Var);
        }
        fa5 fa5Var = new fa5(jc5Var, launchActivity);
        jc5Var.p4 = fa5Var;
        ga5 ga5Var = new ga5(jc5Var, launchActivity, jc5Var.D1, jc5Var.F1, fa5Var);
        jc5Var.h1 = ga5Var;
        ga5Var.setImagesLayerNum(Integer.MAX_VALUE);
        ga5Var.setInvalidateWithParent(true);
        fa5Var.setProfileGalleryView(ga5Var);
        ia5 ia5Var = new ia5(jc5Var, launchActivity);
        jc5Var.o4 = ia5Var;
        ia5Var.setVisibility(8);
        ga5Var.setVisibility(0);
        ga5Var.b(new ja5(jc5Var));
        ka5 ka5Var = new ka5(jc5Var, launchActivity);
        jc5Var.Q3 = ka5Var;
        jc5Var.b.addView(ea5Var);
        ea5Var.addView(aa5Var, vxe.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        jc5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        jc5Var.v4 = view5;
        int[] iArr = jc5Var.y4;
        iArr[0] = jc5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, jc5Var.y4);
        jc5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        jc5Var.b.addView(view5, vxe.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        jc5Var.w4 = view6;
        view6.setBackgroundColor(jc5Var.y4[0]);
        jc5Var.b.addView(view6, vxe.e(-1, 0, 83));
        dd5 dd5Var = new dd5(launchActivity);
        jc5Var.R1 = dd5Var;
        dd5Var.setDelegate(new la5(jc5Var));
        dd5Var.setClickCellDelegate(new ma5(jc5Var));
        yd2 yd2Var2 = jc5Var.P2;
        if (yd2Var2 != null) {
            dd5Var.H0(jc5Var.j1.a, yd2Var2.h(false));
        }
        jc5Var.b.addView(dd5Var, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        bc6 bc6Var = new bc6(launchActivity);
        jc5Var.g3 = bc6Var;
        bc6Var.setOnContentHeightChanged(new w85(jc5Var, (byte) 1));
        jc5Var.b.addView(bc6Var, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.h3 = new yb6(new na5(jc5Var));
        hn hnVar = new hn(launchActivity, false, true, true);
        jc5Var.B1 = hnVar;
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTextColor(-1);
        hnVar.b(0.4f, 320L, q53.h);
        hnVar.setTypeface(gl.o());
        jc5Var.b.addView(jc5Var.k1);
        oa5 oa5Var = new oa5(jc5Var, launchActivity, jc5Var.A1, LaunchActivity.Q(), jc5Var.H0);
        jc5Var.w1 = oa5Var;
        oa5Var.K = true;
        oa5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(jc5Var.S1)});
        oa5Var.getEditText().setLinkTextColor(-11683585);
        oa5Var.setHint(ue6.L0(2131743573));
        oa5Var.getEditText().addTextChangedListener(new pa5(jc5Var));
        oa5Var.v();
        qa5 qa5Var = new qa5(jc5Var, launchActivity);
        jc5Var.v1 = qa5Var;
        jc5Var.b.addView(qa5Var, vxe.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        jc5Var.u1 = frameLayout;
        frameLayout.addView(oa5Var, vxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(hnVar, vxe.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        hnVar.setTranslationY(-gl.M(20.0f));
        jc5Var.b.addView((View) frameLayout, vxe.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        jc5Var.y1 = imageView3;
        int i15 = etb.i6;
        cub.R(imageView3, etb.f0(jc5Var.Q(i15), 1, -1), null, cub.M(i15), jc5Var.H0);
        int i16 = etb.f7;
        atb atbVar = jc5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView3, i16, atbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new u85(jc5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        jc5Var.x1 = imageView4;
        cub.R(imageView4, etb.f0(jc5Var.Q(i15), 1, -1), null, cub.M(i15), jc5Var.H0);
        cub.s(imageView4, etb.v6, jc5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new u85(jc5Var, (byte) 4));
        frameLayout.addView(imageView3, vxe.e(48, 48, 85));
        frameLayout.addView(imageView4, vxe.e(48, 48, 85));
        jc5Var.b.addView(ka5Var);
        ia5Var.addView(ga5Var, vxe.c(-1.0f, -1));
        ia5Var.addView(fa5Var, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.b.addView(ia5Var, vxe.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        jc5Var.y0(false);
        jc5Var.E1.f();
        if (r5) {
            jc5Var.c4.I(jc5Var.b4, false);
        }
        jc5Var.y2 = jc5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            jc5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (ae2.T(jc5Var.O2) && (chat2 = jc5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            jc5Var.b.addView(textView, vxe.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            pu7 pu7Var = new pu7(launchActivity);
            pu7Var.setTextColor(-1);
            pu7Var.setSelectorColor(-9598483);
            pu7Var.setTextOffset(gl.M(10.0f));
            pu7Var.setItemCount(5);
            ?? pu7Var2 = new pu7(launchActivity);
            pu7Var2.setItemCount(5);
            pu7Var2.setTextColor(-1);
            pu7Var2.setSelectorColor(-9598483);
            pu7Var2.setTextOffset(-gl.M(10.0f));
            ?? pu7Var3 = new pu7(launchActivity);
            pu7Var3.setItemCount(5);
            pu7Var3.setTextColor(-1);
            pu7Var3.setSelectorColor(-9598483);
            pu7Var3.setTextOffset(-gl.M(34.0f));
            va5 va5Var = new va5(launchActivity);
            jc5Var.I1 = va5Var;
            va5Var.setLines(1);
            va5Var.setSingleLine(true);
            va5Var.setEllipsize(TextUtils.TruncateAt.END);
            va5Var.setGravity(17);
            va5Var.setTextColor(-1);
            va5Var.setTypeface(gl.o());
            va5Var.setTextSize(1, 14.0f);
            jc5Var.b.addView(va5Var, vxe.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            va5Var.setOnClickListener(new y85(jc5Var, pu7Var, pu7Var2, pu7Var3, chat, k5Var, inputPeer2, (byte) 0));
            xa5 xa5Var = new xa5(launchActivity2, pu7Var, pu7Var2, pu7Var3);
            jc5Var.G1 = xa5Var;
            xa5Var.setWeightSum(1.0f);
            xa5Var.setOrientation(0);
            jc5Var.b.addView(xa5Var, vxe.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            xa5Var.addView(pu7Var, vxe.l(0.5f, 0, 270));
            pu7Var.setMinValue(0);
            pu7Var.setMaxValue(365);
            pu7Var.setWrapSelectorWheel(false);
            pu7Var.setFormatter(new an0(currentTimeMillis, calendar, i17, (byte) 1));
            nt ntVar = new nt(this, pu7Var, (Object) pu7Var2, (Object) pu7Var3, (byte) 12);
            pu7Var.setOnValueChangedListener(ntVar);
            pu7Var2.setMinValue(0);
            pu7Var2.setMaxValue(23);
            xa5Var.addView((View) pu7Var2, vxe.l(0.2f, 0, 270));
            pu7Var2.setFormatter(new a95((byte) 0));
            pu7Var2.setOnValueChangedListener(ntVar);
            pu7Var3.setMinValue(0);
            pu7Var3.setMaxValue(59);
            pu7Var3.setValue(0);
            pu7Var3.setFormatter(new a95((byte) 1));
            xa5Var.addView((View) pu7Var3, vxe.l(0.3f, 0, 270));
            pu7Var3.setOnValueChangedListener(ntVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            pu7Var.setValue(i18 != i19 ? 1 : 0);
            pu7Var3.setValue(i20);
            pu7Var2.setValue(i21);
            jc5Var = this;
            ij.g(va5Var, textView, 0L, 604800L, 2, pu7Var, pu7Var2, pu7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        ya5 ya5Var = new ya5(jc5Var, (ViewGroup) jc5Var.getWindow().getDecorView(), jc5Var.b);
        jc5Var.R3 = ya5Var;
        ya5Var.E = new za5(jc5Var);
        ga5Var.setPinchToZoomHelper(ya5Var);
        jc5Var.n1.setOnClickListener(new View.OnClickListener(jc5Var) {
            public final jc5 b;

            {
                this.b = jc5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                jc5 jc5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = jc5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            jc5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                jc5Var2.Y1[0].d(1, false);
                                if (jc5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    ab5 ab5Var = new ab5(jc5Var2, launchActivity3, z22);
                                    jc5Var2.p2 = ab5Var;
                                    ab5Var.setBottomPadding(jc5Var2.b.getPaddingBottom());
                                    jc5Var2.c.addView(jc5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            jc5Var2.G1(true, false);
                            jc5Var2.F1(false);
                            jc5Var2.P2.B();
                            jc5Var2.y0(true);
                            jc5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ea5 ea5Var2 = jc5Var2.P3;
                        lv3 lv3Var = ea5Var2.i0;
                        if (ea5Var2.h0) {
                            gl.r(lv3Var);
                        }
                        gl.e3(lv3Var, 3000L);
                        ea5Var2.h0 = true;
                        yd2 yd2Var22 = jc5Var2.P2;
                        if (yd2Var22 != null && !yd2Var22.k()) {
                            jc5Var2.z1();
                            jc5.g1(launchActivity3, new w85(jc5Var2, (byte) 5), false, false);
                            return;
                        }
                        jc5Var2.dismiss();
                        return;
                }
            }
        });
        jc5Var.E1(false);
        jc5Var.z1();
        jc5Var.F1(false);
        jc5Var.G1(false, false);
        jc5Var.p1(0.0f);
        jc5Var.H1();
        jc5Var.b.addView(new FrameLayout(launchActivity2), vxe.e(-1, 200, 87));
        jc5Var.q1.setOnClickListener(new u85(jc5Var, (byte) 5));
        jc5Var.E0();
        g4f.a(jc5Var.n1);
        g4f.a(jc5Var.o1);
        g4f.a(jc5Var.l1);
        g4f.a(jc5Var.m1);
        g4f.a(jc5Var.r1);
        g4f.a(jc5Var.p1);
        g4f.a(jc5Var.q1);
        ViewGroup viewGroup2 = jc5Var.b;
        x85 x85Var = new x85(jc5Var, (byte) 1);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(viewGroup2, x85Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        jc5 jc5Var;
        TLRPC.GroupCall groupCall;
        yd2 yd2Var;
        if (o5 == null && yv9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (yd2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = yd2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !yd2Var.k()) {
                        if (yv9.Q0 == null && launchActivity != null) {
                            yv9 yv9Var = new yv9(launchActivity, k5Var, yd2Var, fg7.s1(k5Var.a).M0(Long.valueOf(yd2Var.c)));
                            yv9.Q0 = yv9Var;
                            yv9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = fg7.s1(k5Var.a).M0(Long.valueOf(yd2Var.c));
                    yd2Var.b(true);
                    jc5Var = new jc5(launchActivity, k5Var, yd2Var, M0, null, z, str);
                    o5 = jc5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                yd2 g1 = fg7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    jc5 jc5Var2 = new jc5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = jc5Var2;
                    jc5Var = jc5Var2;
                } else {
                    return;
                }
            }
            jc5Var.X1 = launchActivity2;
            gl.d3(new on3((byte) 12));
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
                return ue6.M0(2131743145, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return ue6.M0(2131743143, null);
            } else {
                return ue6.M0(2131743142, null);
            }
        }
        return ue6.M0(2131743141, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return ue6.a0(null, null, 2131743139, str);
            }
            return ue6.M0(2131743140, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return ue6.M0(2131743138, null);
            }
            return ue6.M0(2131743137, null);
        } else {
            return ue6.M0(2131743136, null);
        }
    }

    public static String W0() {
        String[] strArr = sy3.i[(int) Math.floor(Math.random() * 8.0d)];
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
            yd2 yd2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && ae2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                hd hdVar = alertDialog$Builder.a;
                if (isConference) {
                    hdVar.S = ue6.M0(2131743110, null);
                    hdVar.U = ue6.M0(2131743111, null);
                } else if (ae2.W(chat)) {
                    hdVar.S = ue6.M0(2131743113, null);
                    hdVar.U = ue6.M0(2131743114, null);
                } else {
                    hdVar.S = ue6.M0(2131743003, null);
                    hdVar.U = ue6.M0(2131743004, null);
                }
                sharedInstance.getAccount();
                vh2[] vh2VarArr = new vh2[1];
                LinearLayout i = nm9.i(context, 1);
                if (!sharedInstance.isConference() || (yd2Var != null && (groupCall = yd2Var.b) != null && groupCall.creator)) {
                    vh2 vh2Var = new vh2(context, 1);
                    vh2VarArr[0] = vh2Var;
                    vh2Var.setBackground(etb.L0(false));
                    if (z) {
                        vh2VarArr[0].setTextColor(etb.w0(null, etb.j5, false));
                    } else {
                        vh2VarArr[0].setTextColor(etb.w0(null, etb.Yg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) vh2VarArr[0].getCheckBoxView();
                        int i2 = etb.ih;
                        int i3 = etb.gh;
                        int i4 = etb.eh;
                        checkBoxSquare.s = i2;
                        checkBoxSquare.w = i3;
                        checkBoxSquare.x = i4;
                        checkBoxSquare.invalidate();
                    }
                    vh2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        vh2VarArr[0].e(ue6.M0(2131743112, null), "", false, false, false);
                    } else if (ae2.W(chat)) {
                        vh2VarArr[0].e(ue6.M0(2131743115, null), "", false, false, false);
                    } else {
                        vh2VarArr[0].e(ue6.M0(2131743005, null), "", false, false, false);
                    }
                    vh2 vh2Var2 = vh2VarArr[0];
                    if (ue6.a0) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(8.0f);
                    }
                    if (ue6.a0) {
                        M2 = gl.M(8.0f);
                    } else {
                        M2 = gl.M(16.0f);
                    }
                    vh2Var2.setPadding(M, 0, M2, 0);
                    i.addView(vh2VarArr[0], vxe.o(-1, -2));
                    vh2VarArr[0].setOnClickListener(new ie(vh2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(i);
                hdVar.J = etb.gh;
                alertDialog$Builder.j(ue6.M0(2131743006, null), new xn1(yd2Var, vh2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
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
                    hdVar.j(etb.w0(null, etb.lh, false));
                }
                hdVar.show();
                if (!z) {
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        cub.X(textView, etb.mh, null);
                    }
                    hdVar.o(etb.w0(null, etb.Yg, false));
                    return;
                }
                return;
            }
            l1(yd2Var, false, selfId, runnable);
        }
    }

    public static void l1(yd2 yd2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (yd2Var != null) {
            ArrayList arrayList = yd2Var.f;
            ArrayList arrayList2 = yd2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(j);
            if (groupCallParticipant != null) {
                yd2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                yd2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (z77.B1(((zd2) arrayList.get(i)).a.peer) == z77.B1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = yd2Var.b;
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
        or7.e().k(or7.u2, new Object[0]);
    }

    public static void u1(a8 a8Var, int i) {
        if (a8Var != null) {
            a8Var.d(i, i);
            if (a8Var.getRightIcon() != null) {
                a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final int A0() {
        rb5 rb5Var = this.F1;
        int childCount = rb5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = rb5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.A1():void");
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            yd2 yd2Var = this.P2;
            if (yd2Var != null && (groupCall = yd2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return ae2.w(14, this.O2);
    }

    public final void B1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        yd2 yd2Var;
        if (this.h3 != null) {
            int i = 0;
            if (yb6.a() && (yd2Var = this.P2) != null && !yd2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            yb6 yb6Var = this.h3;
            if (z) {
                if (!yb6Var.d) {
                    final yb6 yb6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!yb6Var2.d) {
                        yb6Var2.d = true;
                        final un3 Y = DictationAsr.Y(oo3.c(context, j));
                        boolean y = DictationAsr.y();
                        yb6Var2.c = y;
                        if (y) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.y()) {
                                sn3[] O = DictationAsr.O();
                                int length = O.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        sn3 sn3Var = O[i3];
                                        if (DictationAsr.z(sn3Var) && DictationAsr.D(sn3Var)) {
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
                        StringBuilder sb = new StringBuilder("live captions: ");
                        sb.append(Y);
                        if (yb6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        et2.w(sb, str, "Dictation");
                        DictationAsr.l0((sn3) Y.b, false, new tn3() {
                            @Override
                            public final void a(boolean z3) {
                                yb6 yb6Var3 = yb6.this;
                                un3 un3Var = Y;
                                if (!yb6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    yb6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new c96(yb6Var3, un3Var, (byte) 4), "LiveCaptions");
                                yb6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (yb6Var.d) {
                yb6 yb6Var3 = this.h3;
                if (yb6Var3.d) {
                    yb6Var3.d = false;
                    Thread thread = yb6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        yb6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                bc6 bc6Var = this.g3;
                bc6Var.getClass();
                ArrayList arrayList = new ArrayList(bc6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ac6 ac6Var = (ac6) obj;
                    bc6Var.a.remove(ac6Var);
                    bc6Var.removeView(ac6Var);
                }
            }
        }
    }

    @Override
    public final boolean C() {
        return !this.P3.b;
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            gl.r(this.m4);
        }
        if (this.H3) {
            this.H3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.r1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void C1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.C1(int, boolean):void");
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.D0():void");
    }

    public final void D1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        yd2 yd2Var = this.P2;
        int i = currentTime - yd2Var.b.record_start_date;
        boolean z = yd2Var.w;
        a8 a8Var = this.j3;
        if (z) {
            a8Var.setSubtext(gl.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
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
        xa5 xa5Var = this.G1;
        if ((xa5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (xa5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            w95 w95Var = this.k4;
            gl.r(w95Var);
            w95Var.run();
            yd2 yd2Var = this.P2;
            rb5 rb5Var = this.F1;
            if (yd2Var != null && !yd2Var.k()) {
                rb5Var.setVisibility(0);
            } else {
                rb5Var.setVisibility(4);
            }
            boolean W = ae2.W(this.O2);
            a8 a8Var = this.n3;
            if (W) {
                a8Var.setText(ue6.M0(2131743130, null));
            } else {
                a8Var.setText(ue6.M0(2131743037, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (q53.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            q53 q53Var = q53.f;
            this.L2 = q53Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * q53Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        xa5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        qb5 qb5Var = this.K1;
        qb5Var.setAlpha(f);
        qb5Var.setScaleX(interpolation);
        qb5Var.setScaleY(interpolation);
        va5 va5Var = this.I1;
        va5Var.setScaleX(f3);
        va5Var.setScaleY(f3);
        va5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != xa5Var.getVisibility()) {
            xa5Var.setVisibility(i);
            va5Var.setVisibility(i);
        }
    }

    @Override
    public final void F() {
        LaunchActivity launchActivity;
        yd2 yd2Var;
        yd2 yd2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        ea5 ea5Var = this.P3;
        if (ea5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((kd5) arrayList2.get(i)).f();
                ea5Var.removeView((View) arrayList2.get(i));
                ((kd5) arrayList2.get(i)).e();
                ((kd5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ea5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ea5Var);
            }
        }
        yb6 yb6Var = this.h3;
        if (yb6Var.d) {
            yb6Var.d = false;
            Thread thread = yb6Var.e;
            if (thread != null) {
                thread.interrupt();
                yb6Var.e = null;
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
        rd5.k(getContext());
        yd2 yd2Var3 = this.P2;
        if (yd2Var3 != null) {
            ArrayList arrayList3 = yd2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            yd2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.k2 && (launchActivity = this.X1) != null && !launchActivity.isFinishing() && (yd2Var = this.P2) != null) {
            LaunchActivity launchActivity2 = this.X1;
            k5 k5Var = this.j1;
            long j = yd2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (yd2Var2 = sharedInstance.groupCall) != null && (groupCall = yd2Var2.b) != null && groupCall.id == j) {
                N0(launchActivity2, k5Var, null, null, false, null);
            } else {
                or7.e().a(new ib5(j, launchActivity2, k5Var), or7.u2);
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
        ra5 ra5Var = this.u1;
        ra5Var.setAlpha(f);
        qa5 qa5Var = this.v1;
        qa5Var.setAlpha(f);
        if (ra5Var.getVisibility() != i) {
            ra5Var.setVisibility(i);
            qa5Var.setVisibility(i);
            if (i == 8) {
                oa5 oa5Var = this.w1;
                if (oa5Var.isFocused()) {
                    oa5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        src srcVar = this.o1;
        if (srcVar != null && srcVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            r95 r95Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                srcVar.c(2131232443, -1, 0, 0.3f, true, ue6.M0(2131743079, null), false, z);
                if (!ae2.t0(this.O2) && (!ae2.N(this.O2) || !ae2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                kc5 kc5Var = (kc5) r95Var.c.get(srcVar);
                if (kc5Var != null) {
                    kc5Var.d.a(z4, z);
                    srcVar.setEnabled(z4);
                }
                srcVar.b(true, false);
                return;
            }
            kc5 kc5Var2 = (kc5) r95Var.c.get(srcVar);
            if (kc5Var2 != null) {
                kc5Var2.d.a(true, z);
                srcVar.setEnabled(true);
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
                srcVar.c(2131230919, -1, 0, 0.1f, true, ue6.M0(2131743145, null), false, z);
            } else if (z3) {
                srcVar.c(2131230927, -1, 0, 0.3f, true, ue6.M0(2131742881, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                srcVar.c(2131230922, -1, 0, 0.1f, true, ue6.M0(2131743143, null), false, z);
            } else {
                srcVar.c(2131230927, -1, 0, 0.1f, true, ue6.M0(2131742881, null), false, z);
            }
            srcVar.b(z3, z);
            T0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.P1 != i) {
                this.P1 = i;
                gl.M3(this.Q1, i);
            }
            src srcVar2 = this.m1;
            if (srcVar2.getVisibility() == 0) {
                srcVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                srcVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        a99 a99Var = this.z1;
        if (a99Var != null) {
            float f = this.s3.b.a * this.l5.e;
            a99Var.setAlpha(f);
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
            a99 a99Var2 = this.z1;
            if (!a99Var2.O0 && f == 1.0f) {
                a99Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        r95 r95Var = this.k1;
        if (z) {
            r95Var.setTranslationX(0.0f);
            r95Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        qm0 qm0Var = this.k5;
        if (z2) {
            r95Var.setTranslationX(qm0Var.e * gl.M(94.0f));
            r95Var.setTranslationY(0.0f);
            return;
        }
        r95Var.setTranslationX(0.0f);
        r95Var.setTranslationY(qm0Var.e * gl.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        cb5 cb5Var = this.D1;
        if (cb5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    ea5 ea5Var = this.P3;
                    ea5Var.getClass();
                    if (ea5Var.x.get(z77.B1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long B1 = z77.B1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = fg7.s1(i4).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = fg7.s1(i4).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(rgc.k(user, true), new edc(gl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new edc(gl.o()), 0);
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
                String J0 = ue6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                cb5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            era subtitleTextView = cb5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(ue6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                cb5Var.invalidate();
                float f3 = 0.0f;
                cb5Var.getSubtitleTextView().setPivotX(0.0f);
                cb5Var.getSubtitleTextView().setPivotY(cb5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = cb5Var.getSubtitleTextView().animate();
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
                gl.S3(cb5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        aa5 aa5Var = this.a4;
        if (z) {
            aa5Var.setTranslationX(0.0f);
            aa5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        qm0 qm0Var = this.k5;
        if (z2) {
            aa5Var.setTranslationX(qm0Var.e * gl.M(94.0f));
            aa5Var.setTranslationY(0.0f);
            return;
        }
        aa5Var.setTranslationX(0.0f);
        aa5Var.setTranslationY(qm0Var.e * gl.M(94.0f));
    }

    public final void I1(boolean z) {
        yd2 yd2Var = this.P2;
        v95 v95Var = this.T2;
        if (yd2Var == null) {
            if (ae2.W(this.O2)) {
                v95Var.b(ue6.M0(2131743104, null), z);
                return;
            } else {
                v95Var.b(ue6.M0(2131742983, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(yd2Var.b.title);
        cb5 cb5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(cb5Var.getTitle())) {
                yd2 yd2Var2 = this.P2;
                cb5 cb5Var2 = this.D1;
                if (z) {
                    cb5Var2.R(yd2Var2.b.title, true, 180L, null);
                    cb5Var.getTitleTextView().setOnClickListener(new u85(this, (byte) 7));
                } else {
                    cb5Var2.setTitle(yd2Var2.b.title);
                }
                v95Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(cb5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                cb5 cb5Var3 = this.D1;
                if (z) {
                    cb5Var3.R(chat2.title, true, 180L, null);
                    cb5Var.getTitleTextView().setOnClickListener(new u85(this, (byte) 8));
                } else {
                    cb5Var3.setTitle(chat2.title);
                }
                if (ae2.W(this.O2)) {
                    if (d1()) {
                        v95Var.b(this.O2.title, z);
                    } else {
                        v95Var.b(ue6.M0(2131743089, null), z);
                    }
                } else {
                    v95Var.b(ue6.M0(2131742948, null), z);
                }
            } else if (this.O2 == null) {
                cb5Var.setTitle(ue6.M0(2131751780, null));
                v95Var.b(ue6.M0(2131751780, null), z);
            }
        }
        era titleTextView = cb5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new gc5(titleTextView));
                TextView textView = v95Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gc5(textView), (Drawable) null);
                TextView nextTextView = v95Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gc5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            v95Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            v95Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        p8d p8dVar = this.s3;
        float f2 = -((p8dVar.d() - this.b.getPaddingBottom()) + f + (gl.M(68.0f) * this.l5.e) + gl.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * gl.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * gl.M(94.0f)) - (gl.M(104.0f) * this.P3.c)) - gl.M(91.0f);
        }
        float S1 = gl.S1(M, f2, p8dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + S1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - gl.M(250.0f));
        bc6 bc6Var = this.g3;
        if (bc6Var != null) {
            i = bc6Var.getContentHeight();
            bc6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f3 = i;
        dd5 dd5Var = this.R1;
        dd5Var.setTranslationY(S1 - f3);
        dd5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void J1() {
        float f;
        l21 l21Var;
        boolean z;
        if (this.E != null) {
            int M = gl.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.r0) - gl.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.E;
            cb5 cb5Var = this.D1;
            frameLayout.setTranslationY(gl.S1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + gl.M(10.0f), cb5Var.getY() + (-this.E.getTop()) + cb5Var.getHeight(), f));
            h31 h31Var = h31.x;
            if (h31Var != null && (l21Var = h31Var.e) != null && l21Var.getParent() != null && l21Var.getParent().getParent() == this.E) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                l21Var.setTop(z);
            }
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * gl.M(64.0f)));
        }
    }

    public final void L0() {
        boolean z;
        float f = this.l5.e;
        float S1 = gl.S1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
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
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(S12);
        imageView2.setScaleY(gl.S1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void M0() {
        kd5 kd5Var = this.K4;
        if (kd5Var != null) {
            kd5Var.a.setRoundCorners(gl.M(8.0f));
            kd5 kd5Var2 = this.K4;
            kd5Var2.h = false;
            kd5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        ze5 ze5Var = this.I4;
        if (ze5Var != null && !this.M4 && ze5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        ze5 ze5Var2 = this.I4;
        if (ze5Var2 != null) {
            ze5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        oc5 oc5Var = this.L4;
        if (oc5Var != null) {
            oc5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = etb.Bh;
            iArr[0] = etb.w0(null, i2, false);
            iArr[1] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.Ch, false), etb.w0(null, etb.qh, false));
            iArr[2] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.bh, false), etb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = etb.w0(null, etb.Ah, false);
            iArr[1] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.ph, false), etb.w0(null, etb.qh, false));
            iArr[2] = etb.w0(null, etb.oh, false);
        } else if (i == 1) {
            iArr[0] = etb.w0(null, etb.xh, false);
            iArr[1] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.sh, false), etb.w0(null, etb.th, false));
            iArr[2] = etb.w0(null, etb.rh, false);
        } else if (c1(i)) {
            iArr[0] = etb.w0(null, etb.bi, false);
            iArr[1] = etb.w0(null, etb.ci, false);
            iArr[2] = etb.w0(null, etb.di, false);
        } else {
            int i3 = etb.Bh;
            iArr[0] = etb.w0(null, i3, false);
            iArr[1] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.Dh, false), etb.w0(null, etb.Eh, false));
            iArr[2] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.bh, false), etb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = yn2.f(0.5f, etb.w0(null, etb.Zh, false), etb.w0(null, etb.bi, false));
        } else if (i == 1) {
            iArr[3] = yn2.f(0.75f, etb.w0(null, etb.sh, false), yn2.f(0.5f, etb.w0(null, etb.wh, false), etb.w0(null, etb.yh, false)));
        } else {
            iArr[3] = yn2.f(0.5f, etb.w0(null, etb.Ah, false), etb.w0(null, etb.zh, false));
        }
    }

    public final void Q0(zd2 zd2Var) {
        zd2 zd2Var2;
        if (zd2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ea5 ea5Var = this.P3;
            if (ea5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            rb5 rb5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    rb5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                se5 se5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (zd2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        kd5 kd5Var = (kd5) arrayList3.get(i2);
                        qc5 qc5Var = kd5Var.c;
                        if (qc5Var != null) {
                            qc5Var.setRenderer(null);
                            oc5 oc5Var = kd5Var.d;
                            if (oc5Var != null) {
                                oc5Var.setRenderer(null);
                            }
                            qc5 qc5Var2 = kd5Var.e;
                            if (qc5Var2 != null) {
                                qc5Var2.setRenderer(null);
                            }
                            arrayList.add(kd5Var.x);
                            kd5Var.b(false);
                            kd5Var.animate().alpha(0.0f).setListener(new bb5(this, kd5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    se5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        kd5 kd5Var2 = (kd5) arrayList3.get(i3);
                        if (kd5Var2.e != null && ((zd2Var2 = kd5Var2.x) == null || !zd2Var2.equals(zd2Var))) {
                            arrayList.add(kd5Var2.x);
                            kd5Var2.b(false);
                            oc5 oc5Var2 = kd5Var2.d;
                            if (oc5Var2 != null) {
                                oc5Var2.setRenderer(null);
                            }
                            qc5 qc5Var3 = kd5Var2.c;
                            if (qc5Var3 != null) {
                                qc5Var3.setRenderer(null);
                            }
                            kd5Var2.animate().alpha(0.0f).setListener(new bb5(this, kd5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    se5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        gl.d3(new nh4(this, arrayList, (byte) 20));
                    }
                }
                ViewTreeObserver viewTreeObserver = rb5Var.getViewTreeObserver();
                up1 up1Var = new up1(this, zd2Var, !ea5Var.b);
                this.e4 = up1Var;
                viewTreeObserver.addOnPreDrawListener(up1Var);
                return;
            }
            if (onPreDrawListener != null) {
                rb5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (zd2Var != null) {
                aa5 aa5Var = this.a4;
                if (aa5Var.getVisibility() != 0) {
                    aa5Var.setVisibility(0);
                    pc5 pc5Var = this.d4;
                    pc5Var.G(aa5Var, false);
                    this.h2 = true;
                    if (!ea5Var.b) {
                        ArrayList arrayList4 = pc5Var.e;
                        a86 a86Var = (a86) aa5Var.getLayoutManager();
                        if (a86Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((zd2) arrayList4.get(i)).equals(zd2Var)) {
                                    a86Var.g1(i, gl.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = rb5Var.getViewTreeObserver();
                    z zVar = new z(this, zd2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                ea5Var.h(zd2Var);
                gl.W3(aa5Var);
            } else if (rb5Var.getVisibility() != 0) {
                rb5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = rb5Var.getViewTreeObserver();
                gb5 gb5Var = new gb5(this, (byte) 0);
                this.e4 = gb5Var;
                viewTreeObserver3.addOnPreDrawListener(gb5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = rb5Var.getViewTreeObserver();
                gb5 gb5Var2 = new gb5(this, (byte) 1);
                this.e4 = gb5Var2;
                viewTreeObserver4.addOnPreDrawListener(gb5Var2);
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
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !ae2.t0(M0)) {
            TLRPC.ChatFull N0 = fg7.s1(i2).N0(U0());
            String K = ae2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = rw6.p(fg7.s1(i2).N2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = fg7.l1(this.O2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new jj1(this, N0, z, (byte) 4));
                return;
            }
            j1(null, str, true, z);
        } else if (this.P2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                yd2 yd2Var = this.P2;
                exportgroupcallinvite.call = yd2Var.h(yd2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new d95(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ea5 ea5Var = this.P3;
            if (ea5Var.b) {
                return ea5Var.getUndoView();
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
            yd2 yd2Var = this.P2;
            if (yd2Var == null) {
                yd2 yd2Var2 = sharedInstance.groupCall;
                this.P2 = yd2Var2;
                this.d4.c = yd2Var2;
                this.P3.setGroupCall(yd2Var2);
                yd2Var = this.P2;
                this.c4.c = yd2Var;
            }
            dd5 dd5Var = this.R1;
            if (dd5Var != null) {
                dd5Var.H0(this.j1.a, yd2Var.h(false));
            }
            this.D1.setTitleRightMargin(gl.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            qb5 qb5Var = this.K1;
            if (qb5Var != null && qb5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, etb.w0(null, etb.uh, false), 0.3f, false, ue6.M0(2131743006, null), false, true);
                F1(true);
                if (ae2.W(this.O2)) {
                    i = 2131743123;
                } else {
                    i = 2131743022;
                }
                this.n3.setText(ue6.M0(i, null));
                rb5 rb5Var = this.F1;
                rb5Var.setVisibility(0);
                r7 r7Var = this.Y2;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rb5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rb5Var, View.TRANSLATION_Y, gl.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qb5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qb5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(qb5Var, property, 0.0f);
                era eraVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(eraVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(eraVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(eraVar, property, 0.0f);
                era eraVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(eraVar2, property2, 0.0f), ObjectAnimator.ofFloat(eraVar2, property3, 0.0f), ObjectAnimator.ofFloat(eraVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(q53.g);
                animatorSet.addListener(new hb5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = fg7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                hd[] hdVarArr = {new hd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                yd2 yd2Var = this.P2;
                invitetogroupcall.call = yd2Var.h(yd2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new i95(this, j, hdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    gl.e3(new j95(this, hdVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        float f;
        int M = gl.M(74.0f);
        float f2 = this.o2 - M;
        if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - gl.M(14.0f)));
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
        yd2 yd2Var = this.P2;
        if (yd2Var != null && yd2Var.b.rtmp_stream) {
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
        zd2 zd2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = or7.v2;
        rb5 rb5Var = this.F1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            yd2 yd2Var = this.P2;
            if (yd2Var != null && yd2Var.b.id == l.longValue()) {
                yd2 yd2Var2 = this.P2;
                if (yd2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.i2 > 0L ? 1 : (this.i2 == 0L ? 0 : -1));
                k5 k5Var = this.j1;
                if (i9 == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !yd2Var2.k())) {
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
                        zd4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    gl.e3(new w85(this, (byte) 3), 3000L);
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
                int childCount = rb5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = rb5Var.getChildAt(i10);
                    if (childAt instanceof ze5) {
                        ((ze5) childAt).a(true, false);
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
                                ArrayList arrayList = fg7.s1(k5Var.a).y;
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
                            if (bh3.D(longValue)) {
                                TLRPC.User X1 = fg7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || rgc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = fg7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !ae2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == or7.x2) {
            ea5 ea5Var = this.P3;
            if (ea5Var.b && this.P2 != null) {
                boolean c = ea5Var.c();
                yd2 yd2Var3 = this.P2;
                if (yd2Var3 != null && ea5Var.b && (zd2Var = ea5Var.e) != null && yd2Var3.d.f(z77.B1(zd2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    zd2 zd2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        zd2 zd2Var3 = (zd2) arrayList2.get(i8);
                        if (this.P2.P.g(z77.B1(zd2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = zd2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ea5Var.d != z77.B1(groupCallParticipant3.peer)) {
                                zd2Var2 = zd2Var3;
                            }
                        }
                        i8++;
                    }
                    if (zd2Var2 != null) {
                        Q0(zd2Var2);
                    }
                }
            }
            ea5Var.setVisibleParticipant(true);
            H1();
        } else if (i == or7.Q4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == or7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (ae2.W(this.O2)) {
                        M0 = ue6.M0(2131743094, null);
                    } else {
                        M0 = ue6.M0(2131742961, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = m00.k(new StringBuilder(ue6.M0(2131751062, null)), "\n", str);
                } else if (ae2.W(this.O2)) {
                    M0 = ue6.M0(2131743120, null);
                } else {
                    M0 = ue6.M0(2131743012, null);
                }
                AlertDialog$Builder K = ij.K(getContext(), ue6.M0(2131742948, null), M0);
                K.i(new c95(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        } else if (i == or7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == or7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long B1 = z77.B1(this.q2);
            yd2 yd2Var4 = this.P2;
            if (yd2Var4 != null && chatFull.id == (-B1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) yd2Var4.d.f(B1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                gl.W3(rb5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt2 = this.q4.getChildAt(i8);
                        if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            a8 a8Var = (a8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743148;
                            } else {
                                i5 = 2131743058;
                            }
                            String M03 = ue6.M0(i5, null);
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
        } else if (i == or7.u1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == or7.A2) {
            int childCount2 = rb5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                zc9 H = rb5Var.H(rb5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof ze5) {
                        ze5 ze5Var = (ze5) view;
                        if (ze5Var.getParticipant() != null) {
                            ze5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == or7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = z77.B1(this.q2);
            if (this.P2 != null && B12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(B12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                gl.W3(rb5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt3 = this.q4.getChildAt(i8);
                        if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            a8 a8Var2 = (a8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743149;
                            } else {
                                i3 = 2131743059;
                            }
                            String M04 = ue6.M0(i3, null);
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
        } else if (i == or7.j0) {
            y0(true);
            gl.W3(rb5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = fg7.s5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            gl.W3(rb5Var);
        } else if (i == or7.y2) {
            ab5 ab5Var = this.p2;
            if (ab5Var != null) {
                ab5Var.a(true, true);
            }
            z1();
        } else if (i == or7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            xb5 xb5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            xb5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        rg5 rg5Var = this.u3;
        if (rg5Var != null) {
            rg5Var.dismiss();
        }
        this.h2 = true;
        or7.e().k(or7.E2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        or7.f(i).n(this, or7.M0);
        or7.f(i2).n(this, or7.v2);
        or7.f(i2).n(this, or7.T);
        or7.f(i2).n(this, or7.u1);
        or7.f(i2).n(this, or7.A2);
        or7.f(i2).n(this, or7.E0);
        or7.f(i2).n(this, or7.j0);
        or7.f(i2).n(this, 2);
        or7.f(i2).n(this, or7.y2);
        or7.f(i2).n(this, or7.x2);
        or7.f(i2).n(this, or7.T3);
        or7.e().n(this, or7.Q4);
        or7.e().n(this, or7.C2);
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

    public final void e1(LaunchActivity launchActivity, yd2 yd2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final xd2 xd2Var;
        if (view instanceof qc5) {
            Q0(((qc5) view).getParticipant());
        } else if (view instanceof ze5) {
            v1((ze5) view);
        } else {
            boolean z2 = view instanceof rc5;
            Collection collection = null;
            ec5 ec5Var = this.E1;
            if (z2) {
                rc5 rc5Var = (rc5) view;
                if (rc5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - ec5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - ec5Var.n);
                        } else {
                            int i3 = i - ec5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - ec5Var.s);
                            } else {
                                int i4 = i - ec5Var.f;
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
                                if (z && (xd2Var = (xd2) this.P2.k.get(l)) != null) {
                                    hx5 I = hx5.I(this.c, this.H0, rc5Var);
                                    I.l(2131232137, ue6.M0(2131749206, null), new Runnable(this) {
                                        public final jc5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            xd2 xd2Var2 = xd2Var;
                                            final jc5 jc5Var = this.b;
                                            jc5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = xd2Var2.a;
                                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            jc5 jc5Var2 = jc5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jc5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jc5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    yd2 yd2Var2 = jc5Var.P2;
                                                    if (yd2Var2 != null) {
                                                        xd2Var2.b = false;
                                                        yd2Var2.k.put(l2, xd2Var2);
                                                        jc5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = xd2Var2.a;
                                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            jc5 jc5Var2 = jc5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jc5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jc5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(xd2Var2.a));
                                                    fg7.s1(jc5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    yd2 yd2Var3 = jc5Var.P2;
                                                    if (yd2Var3 != null) {
                                                        yd2Var3.j.remove(l2);
                                                        jc5Var.P2.n.remove(l2);
                                                        jc5Var.P2.k.remove(l2);
                                                        jc5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, xd2Var.a());
                                    I.b(2131232336, ue6.M0(2131749217, null), new Runnable(this) {
                                        public final jc5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            xd2 xd2Var2 = xd2Var;
                                            final jc5 jc5Var = this.b;
                                            jc5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = xd2Var2.a;
                                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            jc5 jc5Var2 = jc5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jc5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jc5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    yd2 yd2Var2 = jc5Var.P2;
                                                    if (yd2Var2 != null) {
                                                        xd2Var2.b = false;
                                                        yd2Var2.k.put(l2, xd2Var2);
                                                        jc5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = xd2Var2.a;
                                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            jc5 jc5Var2 = jc5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jc5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        jc5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(xd2Var2.a));
                                                    fg7.s1(jc5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    yd2 yd2Var3 = jc5Var.P2;
                                                    if (yd2Var3 != null) {
                                                        yd2Var3.j.remove(l2);
                                                        jc5Var.P2.n.remove(l2);
                                                        jc5Var.P2.k.remove(l2);
                                                        jc5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(etb.c0(gl.M(8.0f), gl.M(8.0f), this.s2.getColor()));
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
                    bundle.putLong("user_id", rc5Var.getUser().id);
                    if (rc5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == ec5Var.x) {
                if (ae2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ae2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = fg7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    yd2 yd2Var2 = this.P2;
                    rg5 rg5Var = new rg5(context, i5, chat2, N0, yd2Var2.d, yd2Var2.n);
                    this.u3 = rg5Var;
                    rg5Var.setOnDismissListener(new c95(this, (byte) 3));
                    rg5 rg5Var2 = this.u3;
                    rg5Var2.W1 = new n95(this);
                    rg5Var2.show();
                }
            } else if (i == ec5Var.y) {
                yd2 yd2Var3 = this.P2;
                if (yd2Var3 != null && yd2Var3.b != null) {
                    ygc ygcVar = new ygc(launchActivity, this.a, new c73());
                    yd2 yd2Var4 = this.P2;
                    if (yd2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(yd2Var4.e).map(new j00((byte) 8)).collect(Collectors.toSet());
                    }
                    ygcVar.o2.addAll(collection);
                    ygcVar.a1(false, true);
                    ygcVar.n2 = new w85(this, (byte) 9);
                    ygcVar.a1(false, true);
                    ygcVar.p2 = new tf2(this, yd2Var, (byte) 25);
                    ygcVar.show();
                }
            } else if (i == ec5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        or7.e().k(or7.E2, new Object[0]);
        rd5.k(getContext());
        return false;
    }

    public final void f1(yx0 yx0Var, hd hdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.m2) {
            e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof ov1) {
                boolean ea = ((ov1) eVar).ea();
                this.m2 = true;
                this.n2 = true;
                kg kgVar = new kg(yx0Var, editTextBoldCursor, z, hdVar, (byte) 19);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                gl.e3(kgVar, j);
                return;
            }
            this.m2 = true;
            this.n2 = true;
            if (yx0Var != null) {
                yx0Var.r0(true);
            } else if (hdVar != null) {
                hdVar.k(true);
            }
            if (z) {
                gl.e3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((kd5) arrayList.get(i)).j(false);
        }
        pb5 pb5Var = this.A1;
        g1d g1dVar = pb5Var.w;
        if (g1dVar != null) {
            g1dVar.b(false);
        }
        pb5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        aa5 aa5Var = this.a4;
        if (aa5Var.getVisibility() == 0) {
            this.d4.G(aa5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((kd5) arrayList.get(i)).j(true);
        }
        pb5 pb5Var = this.A1;
        g1d g1dVar = pb5Var.w;
        if (g1dVar != null) {
            g1dVar.b(true);
        }
        pb5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void k1() {
        yd2 yd2Var = this.P2;
        if (yd2Var != null && yd2Var.b != null) {
            hd hdVar = new hd(3, null, getContext());
            hdVar.q(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.P2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new brc(this, hdVar, exportgroupcallinvite, (byte) 1));
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(etb.w0(null, etb.Fh, false));
            }
            r7 r7Var = this.X2;
            if (r7Var != null) {
                int i = etb.Yg;
                r7Var.O(etb.w0(null, i, false), false);
                r7Var.O(etb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(etb.w0(null, etb.Vg, false));
            }
            int w0 = etb.w0(null, etb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, etb.w0(null, etb.mh, false));
            u1(this.a3, w0);
            u1(this.b3, w0);
            u1(this.i3, w0);
            u1(this.j3, w0);
            u1(this.k3, w0);
        } catch (Exception e) {
            zd4.g(e, true);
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
                M0 = fg7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = fg7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                    this.X1.t0(new ov1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.X1.N0(this.a);
                    e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                    if ((eVar instanceof ov1) && ((ov1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.X1.t0(new ov1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    C1(2, true);
                } else if (i == 9) {
                    yq5 yq5Var = this.W3;
                    if (yq5Var == null || !yq5Var.g()) {
                        TLRPC.User f = dgc.h(k5Var.a).f();
                        yq5 yq5Var2 = new yq5(0, true, true);
                        this.W3 = yq5Var2;
                        yq5Var2.I = true;
                        yq5Var2.S = true;
                        yq5Var2.H = true;
                        yq5Var2.K = true;
                        yq5Var2.T = true;
                        yq5Var2.a = this.X1.N().getLastFragment();
                        yq5 yq5Var3 = this.W3;
                        ub5 ub5Var = new ub5(this, j);
                        this.X3 = ub5Var;
                        yq5Var3.b = ub5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        yq5Var3.n(z, new w85(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = ij.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = ue6.M0(2131743410, null);
                    } else {
                        M02 = ue6.M0(2131751416, null);
                    }
                    String str7 = M02;
                    final hd hdVar = alertDialog$Builder.a;
                    hdVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131743038;
                    } else {
                        i15 = 2131751419;
                    }
                    hdVar.U = ue6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (fg7.s1(i20).N0(j2) == null) {
                            fg7.s1(i20).e3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = etb.Yg;
                    cub.X(editText2, i21, null);
                    if (i19 > 0) {
                        M03 = ue6.M0(2131743410, null);
                    } else {
                        M03 = ue6.M0(2131751416, null);
                    }
                    editText2.setHint(M03);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(etb.T(context));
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
                    numberTextView.setTextColor(etb.w0(null, etb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (ue6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, vxe.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (ue6.a0) {
                        i18 = gl.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = gl.M(8.0f);
                    if (ue6.a0) {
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
                    alertDialog$Builder.j(ue6.M0(2131745664, null), kfVar);
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    hdVar.O = new ve(editText2, (byte) 1);
                    frameLayout3.addView(editText2, vxe.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    gl.F3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                hd hdVar2 = hdVar;
                                if (hdVar2.isShowing()) {
                                    kfVar.r(hdVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    hdVar.j(etb.w0(null, etb.lh, false));
                    hdVar.show();
                    hdVar.o(etb.w0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = ij.a;
                    if (bh3.D(j)) {
                        TLRPC.User X1 = fg7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = fg7.s1(i22).M0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131743057;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131743056;
                    }
                    String M04 = ue6.M0(i10, r15);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M04;
                    LinearLayout i23 = nm9.i(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i24 = etb.Yg;
                    cub.X(editText3, i24, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (ue6.a0) {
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
                        i13 = 2131743055;
                    }
                    editText3.setHint(ue6.M0(i13, str5));
                    editText3.setBackground(etb.T(context2));
                    editText3.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        cub.X(editText, i24, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (ue6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(ue6.M0(2131748778, null));
                        editText.setBackground(etb.T(context2));
                        editText.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                    } else {
                        editText = null;
                    }
                    gl.F3(editText3);
                    i23.addView(editText3, vxe.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        i23.addView(editText, vxe.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(i23);
                    EditText editText4 = editText;
                    ef efVar = new ef(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(ue6.M0(2131745664, null), efVar);
                    alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                    hdVar2.O = new ff(editText3, editText4, (byte) 0);
                    hdVar2.j(etb.w0(null, etb.lh, false));
                    hdVar2.show();
                    hdVar2.o(etb.w0(null, i24, false));
                    gf gfVar = new gf(hdVar2, efVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(gfVar);
                    } else {
                        editText3.setOnEditorActionListener(gfVar);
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
                    sharedInstance.setParticipantVolume(groupCallParticipant, ae2.H(groupCallParticipant));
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
                int i25 = etb.gh;
                hd hdVar3 = alertDialog$Builder3.a;
                hdVar3.J = i25;
                TextView textView2 = new TextView(getContext());
                int i26 = etb.Yg;
                cub.X(textView2, i26, null);
                textView2.setTextSize(1, 16.0f);
                if (ue6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                bc0 bc0Var = new bc0((atb) null);
                bc0Var.s(gl.M(12.0f));
                ne0 ne0Var = new ne0(getContext());
                ne0Var.setRoundRadius(gl.M(20.0f));
                if (ue6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(ne0Var, vxe.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                bc0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    ne0Var.g(user, bc0Var);
                    str = rgc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    ne0Var.g(chat, bc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                nf4.x(textView3, i26, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (ue6.a0) {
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
                        textView3.setText(ue6.M0(2131743063, null));
                        nm9.q(null, null, 2131743064, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(ue6.M0(2131742987, null));
                        if (ae2.W(this.O2)) {
                            nm9.q(null, null, 2131743106, new Object[]{str, str2}, textView2);
                        } else {
                            nm9.q(null, null, 2131742988, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(ue6.M0(2131743044, null));
                    nm9.q(null, null, 2131743045, new Object[]{str, str2}, textView2);
                }
                boolean z3 = ue6.a0;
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
                frameLayout4.addView(textView3, vxe.d(-1, -2.0f, i27, f2, 11.0f, i28, 0.0f));
                if (ue6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, vxe.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(ue6.M0(2131742953, null), new c54(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(ue6.M0(2131743046, null), new bt0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(ue6.M0(2131752562, r12), r12);
                hdVar3.j(etb.w0(r12, etb.lh, false));
                hdVar3.show();
                if (i == 2 && (textView = (TextView) hdVar3.c(-1)) != null) {
                    cub.X(textView, etb.mh, r12);
                }
            }
        }
    }

    public final void n1(boolean r18, defpackage.ze5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.n1(boolean, ze5):void");
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.w1.setText("");
        yd2 yd2Var = this.P2;
        if (yd2Var != null && yd2Var.b != null && (h = yd2Var.h(yd2Var.a)) != null) {
            yd2 yd2Var2 = this.P2;
            long j2 = yd2Var2.b.id;
            TLRPC.Peer peer = yd2Var2.J;
            if (peer != null) {
                j = bh3.n(peer);
            } else {
                j = dgc.h(this.a).n;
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
        rb5 rb5Var = this.F1;
        if (rb5Var.getVisibility() == 0) {
            gl.W3(rb5Var);
        }
        aa5 aa5Var = this.a4;
        if (aa5Var.getVisibility() == 0) {
            gl.W3(aa5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((kd5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        ab5 ab5Var = this.p2;
        if (ab5Var != null) {
            ab5Var.a(false, false);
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
            ((kd5) arrayList.get(i)).j(true);
        }
        ab5 ab5Var = this.p2;
        if (ab5Var != null && VoIPService.getSharedInstance() != null) {
            ab5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        ea5 ea5Var = this.P3;
        if (ea5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = ea5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = etb.ah;
        int w0 = etb.w0(null, i3, false);
        int i4 = etb.Xg;
        int S0 = gl.S0(f, 1.0f, w0, etb.w0(null, i4, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = gl.S0(max, 1.0f, etb.w0(null, i3, false), etb.w0(null, i4, false));
        int S02 = gl.S0(f, 1.0f, etb.w0(null, etb.bh, false), etb.w0(null, etb.kh, false));
        xb5 xb5Var = this.e2;
        if (xb5Var != null) {
            xb5Var.j = S02;
            sb sbVar = xb5Var.g;
            if (sbVar != null) {
                sbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        rb5 rb5Var = this.F1;
        rb5Var.setGlowColor(S02);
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
        int S03 = gl.S0(f, 1.0f, etb.w0(null, etb.uh, false), etb.w0(null, etb.vh, false));
        this.p1.a(S03, S03);
        int S04 = gl.S0(f, 1.0f, etb.w0(null, etb.ch, false), etb.w0(null, etb.fh, false));
        int S05 = gl.S0(f, 1.0f, etb.w0(null, etb.dh, false), etb.w0(null, etb.ih, false));
        int v0 = etb.v0(etb.Fi, this.H0);
        int childCount = rb5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = rb5Var.getChildAt(i6);
            if (childAt instanceof te5) {
                te5 te5Var = (te5) childAt;
                if (b1()) {
                    te5Var.a(v0, v0);
                } else {
                    te5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof ze5;
                cb5 cb5Var = this.D1;
                if (z) {
                    ze5 ze5Var = (ze5) childAt;
                    if (cb5Var.getTag() != null) {
                        i2 = etb.ih;
                    } else {
                        i2 = etb.dh;
                    }
                    ze5Var.f(i2, S05);
                } else if (childAt instanceof rc5) {
                    rc5 rc5Var = (rc5) childAt;
                    if (cb5Var.getTag() != null) {
                        i = etb.ih;
                    } else {
                        i = etb.dh;
                    }
                    rc5Var.a(i, S05);
                }
            }
        }
        this.b.invalidate();
        rb5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        yd2 yd2Var = this.P2;
        togglegroupcallsettings.call = yd2Var.h(yd2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        zp3 zp3Var = Utilities.d;
        Objects.requireNonNull(zp3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new sf2(zp3Var, (byte) 0), new f95(this, (byte) 0));
    }

    public final void r1(float f) {
        rb5 rb5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        zc9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        yd2 yd2Var = this.P2;
        if (yd2Var != null && (rb5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(z77.B1(this.q2))) != null) {
            ea5 ea5Var = this.P3;
            if (!ea5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = rb5Var.L(indexOf + this.E1.d)) != null) {
                    View view = L.a;
                    if (view instanceof ze5) {
                        ((ze5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    aa5 aa5Var = this.a4;
                    if (i >= aa5Var.getChildCount()) {
                        break;
                    }
                    oc5 oc5Var = (oc5) aa5Var.getChildAt(i);
                    if (z77.B1(oc5Var.getParticipant().peer) == z77.B1(groupCallParticipant.peer)) {
                        oc5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            ea5Var.i(groupCallParticipant, f * 15.0f);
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
        rb5 rb5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) rb5Var.getLayoutParams()).topMargin));
        float M2 = f - gl.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        ea5 ea5Var = this.P3;
        y95 y95Var = this.U2;
        v95 v95Var = this.T2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.r0) / (a.getCurrentActionBarHeight() + ((M - this.r0) - gl.M(14.0f))));
            if (gl.P1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (gl.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float v = pp1.v(min, 0.1f, 1.2f, 1.0f);
            v95Var.setScaleX(Math.max(0.9f, v));
            v95Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            v95Var.setAlpha((1.0f - ea5Var.c) * Math.max(0.0f, f3));
            y95Var.setScaleX(Math.max(0.9f, v));
            y95Var.setScaleY(Math.max(0.9f, v));
            y95Var.setAlpha((1.0f - ea5Var.c) * Math.max(0.0f, f3));
        } else {
            v95Var.setScaleX(1.0f);
            v95Var.setScaleY(1.0f);
            v95Var.setAlpha(1.0f - ea5Var.c);
            y95Var.setScaleX(1.0f);
            y95Var.setScaleY(1.0f);
            y95Var.setAlpha(1.0f - ea5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(44.0f)) - f4));
        xa5 xa5Var = this.G1;
        if (xa5Var != null) {
            xa5Var.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            r95 r95Var = this.k1;
            r95Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            r95Var.invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            lj5 lj5Var = new lj5(8, null, getContext(), true);
            this.b2 = lj5Var;
            lj5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, vxe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ae2.W(this.O2);
            lj5 lj5Var2 = this.b2;
            if (W) {
                lj5Var2.setText(ue6.M0(2131743107, null));
            } else {
                lj5Var2.setText(ue6.M0(2131742989, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-gl.m);
        this.b2.c(view);
    }

    public final void x1() {
        yd2 yd2Var = this.P2;
        if (yd2Var != null && yd2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            yd2 yd2Var2 = this.P2;
            togglegroupcallsettings.call = yd2Var2.h(yd2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
            zp3 zp3Var = Utilities.d;
            Objects.requireNonNull(zp3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new sf2(zp3Var, (byte) 0), new f95(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.y0(boolean):void");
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
        yd2 yd2Var = this.P2;
        src srcVar = this.q1;
        src srcVar2 = this.m1;
        src srcVar3 = this.o1;
        src srcVar4 = this.l1;
        src srcVar5 = this.n1;
        src srcVar6 = this.p1;
        src srcVar7 = this.r1;
        boolean z11 = true;
        r95 r95Var = this.k1;
        boolean z12 = false;
        if (yd2Var != null && !yd2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(z77.B1(this.q2));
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
            r95Var.c(srcVar7, true, z);
            r95Var.c(srcVar6, true, z);
            r95Var.c(srcVar5, z8, z);
            r95Var.c(srcVar4, z12, z);
            r95Var.c(srcVar3, z7, z);
            r95Var.c(srcVar2, z9, z);
            r95Var.c(srcVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        r95Var.c(srcVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        r95Var.c(srcVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        r95Var.c(srcVar3, z11, z);
        r95Var.c(srcVar5, false, z);
        r95Var.c(srcVar4, false, z);
        r95Var.c(srcVar2, false, z);
        r95Var.c(srcVar, false, z);
    }

    public final void z0(qc5 qc5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (qc5Var.getRenderer() == null) {
                    qc5Var.setRenderer(kd5.c(this.N3, this.P3, qc5Var, null, null, qc5Var.getParticipant(), this.P2, this));
                }
            } else if (qc5Var.getRenderer() != null) {
                qc5Var.getRenderer().setPrimaryView(null);
                qc5Var.setRenderer(null);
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
        yd2 yd2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        yd2 yd2Var2 = this.P2;
        r7 r7Var = this.X2;
        r7 r7Var2 = this.Z2;
        if (yd2Var2 == null || yd2Var2.k()) {
            this.Y2.setVisibility(4);
            r7Var2.setVisibility(8);
            if (this.P2 == null) {
                r7Var.setVisibility(8);
                return;
            }
        }
        if (this.a2) {
            return;
        }
        k5 k5Var = this.j1;
        TLRPC.Chat M02 = fg7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M02 != null) {
            this.O2 = M02;
        }
        boolean y = ae2.y(3, this.O2);
        a8 a8Var = this.a3;
        if (!y && (((ae2.T(this.O2) && ((chat2 = this.O2) == null || !chat2.megagroup)) || (!ae2.t0(this.O2) && !ae2.y(3, this.O2))) && (!ae2.T(this.O2) || (chat = this.O2) == null || chat.megagroup || !ae2.t0(chat)))) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
        yd2 yd2Var3 = this.P2;
        a8 a8Var2 = this.p3;
        a8 a8Var3 = this.o3;
        if (yd2Var3 != null && (groupCall2 = yd2Var3.b) != null && groupCall2.can_change_messages_enabled) {
            if (groupCall2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            a8Var3.setVisibility(i5);
            if (this.P2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            a8Var2.setVisibility(i6);
        } else {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(z77.B1(this.q2));
        yd2 yd2Var4 = this.P2;
        a8 a8Var4 = this.d3;
        if (yd2Var4 != null && !yd2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(0);
        } else {
            a8Var4.setVisibility(8);
        }
        if (wja.E0) {
            i = 2131232269;
        } else {
            i = 2131232268;
        }
        a8Var4.setIcon(i);
        if (wja.E0) {
            i2 = 2131742922;
        } else {
            i2 = 2131742923;
        }
        a8Var4.setSubtext(ue6.M0(i2, null));
        yd2 yd2Var5 = this.P2;
        if (yd2Var5 != null && !yd2Var5.k() && DictationAsr.G()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.e3;
        a8Var5.setVisibility(i3);
        boolean a = yb6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744954;
        } else {
            i4 = 2131744955;
        }
        a8Var5.setSubtext(ue6.M0(i4, null));
        B1();
        boolean B0 = B0();
        a8 a8Var6 = this.n3;
        a8 a8Var7 = this.b3;
        a8 a8Var8 = this.j3;
        a8 a8Var9 = this.k3;
        if (B0) {
            a8Var6.setVisibility(0);
            a8Var7.setVisibility(0);
            if (d1()) {
                a8Var8.setVisibility(0);
                a8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                a8Var8.setVisibility(8);
                a8Var9.setVisibility(8);
            } else {
                a8Var8.setVisibility(0);
            }
            if (b1()) {
                a8Var8.setVisibility(8);
                a8Var7.setVisibility(8);
            }
            if (this.P2.c() && !this.P2.k()) {
                a8Var9.setVisibility(0);
            } else {
                a8Var9.setVisibility(8);
            }
            r7Var2.setVisibility(8);
            boolean z4 = this.P2.w;
            fc5 fc5Var = this.S2;
            fc5Var.f = z4;
            fc5Var.d = 1.0f;
            fc5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            w85 w85Var = this.t3;
            if (z5) {
                if (w85Var == null) {
                    w85 w85Var2 = new w85(this, (byte) 6);
                    this.t3 = w85Var2;
                    gl.e3(w85Var2, 1000L);
                }
                a8Var8.setText(ue6.M0(2131742965, null));
            } else {
                if (w85Var != null) {
                    gl.r(w85Var);
                    this.t3 = null;
                }
                a8Var8.setText(ue6.M0(2131742990, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.j(ue6.M0(2131743076, null), 2131232361, null);
            } else {
                a8Var9.j(ue6.M0(2131743078, null), 2131232360, null);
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
                    r7Var2.setVisibility(8);
                    a8Var9.setVisibility(0);
                    a8Var9.j(ue6.M0(2131743076, null), 2131232361, null);
                    a8Var9.setContentDescription(ue6.M0(2131743076, null));
                } else {
                    a8Var9.j(ue6.M0(2131743078, null), 2131232360, null);
                    a8Var9.setContentDescription(ue6.M0(2131743078, null));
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
        boolean B02 = B0();
        a8 a8Var10 = this.i3;
        if (B02 && this.P2.b.can_change_join_muted && !b1()) {
            a8Var10.setVisibility(0);
        } else {
            a8Var10.setVisibility(8);
        }
        if (b1() && ((yd2Var = this.P2) == null || (groupCall = yd2Var.b) == null || !groupCall.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        r7Var.Q(4, z3);
        this.c3.setVisibility(0);
        int visibility = a8Var7.getVisibility();
        TextView textView = this.r3;
        if (visibility != 0 && a8Var10.getVisibility() != 0 && a8Var.getVisibility() != 0 && a8Var9.getVisibility() != 0 && a8Var8.getVisibility() != 0 && a8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.Z1;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.Q2) && !d1() && this.q2 != null) {
            l5Var.setVisibility(0);
            long B1 = z77.B1(this.q2);
            boolean D = bh3.D(B1);
            int i7 = k5Var.a;
            if (D) {
                M0 = fg7.s1(i7).X1(Long.valueOf(B1));
            } else {
                M0 = fg7.s1(i7).M0(Long.valueOf(-B1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 != null && !ae2.W(chat3) && d1() && a8Var.getVisibility() == 8) {
            r7Var.setVisibility(8);
        } else {
            r7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != gl.M(96.0f)) {
            layoutParams.rightMargin = gl.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(gl.M(48.0f) << 1);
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
    public final void D(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
