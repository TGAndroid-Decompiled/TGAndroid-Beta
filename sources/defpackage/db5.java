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
public final class db5 extends my0 implements kp7, VoIPService.StateListener, v94 {
    public static db5 s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public static boolean w5;
    public final i95 A1;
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
    public x69 D1;
    public final q49 D2;
    public final cb5[] D3;
    public final v85 D4;
    public final ja5 E1;
    public final q49 E2;
    public float E3;
    public boolean E4;
    public final jo F1;
    public boolean F2;
    public cb5 F3;
    public boolean F4;
    public final r85 G1;
    public final gl0 G2;
    public cb5 G3;
    public RenderNode G4;
    public final w95 H1;
    public final gl0 H2;
    public long H3;
    public float H4;
    public final ya5 I1;
    public float I2;
    public float I3;
    public final String[] I4;
    public final la5 J1;
    public float J2;
    public float J3;
    public ObjectAnimator J4;
    public final r95 K1;
    public float K2;
    public boolean K3;
    public ObjectAnimator K4;
    public final TextView L1;
    public RadialGradient L2;
    public boolean L3;
    public final m95 L4;
    public final p95 M1;
    public final Matrix M2;
    public int M3;
    public td5 M4;
    public final yoa N1;
    public final Paint N2;
    public float N3;
    public kb5 N4;
    public final ka5 O1;
    public float O2;
    public int O3;
    public ec5 O4;
    public final yoa P1;
    public float P2;
    public boolean P3;
    public ib5 P4;
    public final ta5 Q1;
    public ValueAnimator Q2;
    public final int[] Q3;
    public boolean Q4;
    public final ve4 R1;
    public TLRPC.InputPeer R2;
    public final ArrayList R3;
    public boolean R4;
    public final ImageReceiver S1;
    public TLRPC.Chat S2;
    public final ArrayList S3;
    public int S4;
    public int T1;
    public be2 T2;
    public final y85 T3;
    public AnimatorSet T4;
    public final ImageView U1;
    public final boolean U2;
    public final e95 U3;
    public ga5 U4;
    public final xb5 V1;
    public final String V2;
    public final s95 V3;
    public int V4;
    public final int W1;
    public final za5 W2;
    public float W3;
    public int W4;
    public final RadialProgressView X1;
    public final p85 X2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout X3;
    public int X4;
    public final Drawable Y1;
    public final s85 Y2;
    public boolean Y3;
    public int Y4;
    public final View Z1;
    public final Paint Z2;
    public boolean Z3;
    public int Z4;
    public AnimatorSet a2;
    public final LinearLayout a3;
    public up5 a4;
    public int a5;
    public LaunchActivity b2;
    public final r7 b3;
    public oa5 b4;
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
    public final u85 e4;
    public int e5;
    public fi5 f2;
    public final a8 f3;
    public final u99 f4;
    public int f5;
    public fi5 g2;
    public final a8 g3;
    public final md5 g4;
    public int g5;
    public int h2;
    public final a8 h3;
    public final jb5 h4;
    public int h5;
    public ra5 i2;
    public final a8 i3;
    public ViewTreeObserver.OnPreDrawListener i4;
    public int i5;
    public final ArrayList j2;
    public final ta6 j3;
    public final ff1 j4;
    public int j5;
    public da5 k2;
    public final va6 k3;
    public boolean k4;
    public int k5;
    public final a95 l1;
    public boolean l2;
    public final sa6 l3;
    public final ArrayList l4;
    public final ha5 l5;
    public final f85 m1;
    public long m2;
    public final a8 m3;
    public boolean m4;
    public Boolean m5;
    public final k5 n1;
    public boolean n2;
    public final a8 n3;
    public final r75 n4;
    public Integer n5;
    public final l85 o1;
    public boolean o2;
    public final a8 o3;
    public final q85 o4;
    public final fn0 o5;
    public final npc p1;
    public final RectF p2;
    public final a8 p3;
    public final qn3 p4;
    public final fn0 p5;
    public final npc q1;
    public boolean q2;
    public final a8 q3;
    public final r75 q4;
    public final w94 q5;
    public final npc r1;
    public boolean r2;
    public final a8 r3;
    public final LongSparseIntArray r4;
    public final fn0 r5;
    public final npc s1;
    public float s2;
    public final a8 s3;
    public final c95 s4;
    public final npc t1;
    public u95 t2;
    public final a8 t3;
    public final z85 t4;
    public final npc u1;
    public TLRPC.Peer u2;
    public final LinearLayout u3;
    public LinearLayout u4;
    public final npc v1;
    public TLObject v2;
    public final TextView v3;
    public boolean v4;
    public final m85 w1;
    public final Paint w2;
    public final d6d w3;
    public final q49 w4;
    public final Paint x1;
    public final ArrayList x2;
    public r75 x3;
    public byte x4;
    public final l95 y1;
    public final ArrayList y2;
    public lf5 y3;
    public boolean y4;
    public final k95 z1;
    public final ArrayList z2;
    public byte z3;
    public final View z4;

    public db5(final LaunchActivity launchActivity, k5 k5Var, be2 be2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((wqb) null, (Context) launchActivity, true, true);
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
        this.w3 = new d6d(new r75(this, (byte) 4));
        this.z3 = (byte) 0;
        this.B3 = new Paint(7);
        this.C3 = new Paint(7);
        this.D3 = new cb5[8];
        this.E3 = 1.0f;
        this.P3 = true;
        this.Q3 = new int[4];
        this.R3 = new ArrayList();
        this.S3 = new ArrayList();
        this.j4 = new ff1();
        this.l4 = new ArrayList();
        this.n4 = new r75(this, (byte) 0);
        this.o4 = new q85(this);
        this.p4 = new qn3((byte) 13);
        this.q4 = new r75(this, (byte) 2);
        this.r4 = new LongSparseIntArray();
        this.C4 = new int[2];
        this.F4 = true;
        this.I4 = new String[2];
        this.S4 = -1;
        this.l5 = new ha5(this);
        r53 r53Var = r53.f;
        this.o5 = new fn0(2, this, r53Var, 350L);
        this.p5 = new fn0(3, this, r53Var, 220L, true);
        this.q5 = new w94(4, this, r53Var, 350L);
        final db5 db5Var = this;
        db5Var.r5 = new fn0(5, this, r53Var, 350L);
        hm.S(db5Var.getWindow());
        db5Var.S0 = true;
        db5Var.n1 = k5Var;
        db5Var.T2 = be2Var;
        db5Var.R2 = inputPeer;
        db5Var.S2 = chat;
        db5Var.V2 = str;
        db5Var.a = k5Var.a;
        db5Var.U2 = z;
        db5Var.J0 = new e73();
        db5Var.Q0 = true;
        db5Var.R0 = true;
        db5Var.W1 = ye7.t1(db5Var.a).m4.D.f();
        db5Var.V = true;
        v5 = false;
        u5 = false;
        w5 = false;
        db5Var.z0 = new b95(db5Var);
        db5Var.s = true;
        db5Var.n = true;
        if (Build.VERSION.SDK_INT >= 30) {
            db5Var.getWindow().setNavigationBarColor(-16777216);
        }
        db5Var.w = true;
        db5Var.G0 = -1;
        db5Var.L4 = new m95(db5Var);
        db5Var.setOnDismissListener(new w75(db5Var, (byte) 0));
        db5Var.q0 = (byte) 75;
        ya5 ya5Var = new ya5(db5Var, launchActivity);
        db5Var.I1 = ya5Var;
        oi2 oi2Var = new oi2(true);
        int i2 = brb.hh;
        oi2Var.b(brb.u0(i2));
        oi2Var.d();
        w95 w95Var = new w95(db5Var, launchActivity, oi2Var);
        db5Var.H1 = w95Var;
        w95Var.setSubtitle("");
        w95Var.getSubtitleTextView().setVisibility(0);
        w95Var.s();
        w95Var.getAdditionalSubtitleTextView().setPadding(hm.L(24.0f), 0, 0, 0);
        hm.Q3(1.0f, w95Var.getAdditionalSubtitleTextView(), db5Var.m4, false);
        w95Var.getAdditionalSubtitleTextView().setTextColor(brb.u0(i2));
        int i3 = brb.ch;
        asb.l(w95Var, 6, i3, null);
        w95Var.setBackButtonImage(2131231244);
        w95Var.setOccupyStatusBar(false);
        w95Var.setAllowOverlayTitle(false);
        int i4 = brb.Yg;
        asb.l(w95Var, 1, i4, null);
        asb.l(w95Var, 3, brb.z8, null);
        asb.c(w95Var, i4);
        asb.l(w95Var, 6, i3, null);
        w95Var.setActionBarMenuOnItemClick(new ea5(db5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            db5Var.u2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                db5Var.u2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                db5Var.u2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                db5Var.u2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new s75(db5Var, (byte) 2);
        k5Var.c().b(db5Var, op7.v2);
        k5Var.c().b(db5Var, op7.M0);
        k5Var.c().b(db5Var, op7.T);
        k5Var.c().b(db5Var, op7.u1);
        k5Var.c().b(db5Var, op7.A2);
        k5Var.c().b(db5Var, op7.E0);
        k5Var.c().b(db5Var, op7.j0);
        k5Var.c().b(db5Var, 2);
        k5Var.c().b(db5Var, op7.y2);
        k5Var.c().b(db5Var, op7.x2);
        k5Var.c().b(db5Var, op7.T3);
        op7.e().b(db5Var, op7.Q4);
        op7.e().b(db5Var, op7.C2);
        db5Var.Y1 = launchActivity.getResources().getDrawable(2131232745).mutate();
        q49 q49Var = new q49(2131624340, hm.L(46.0f), hm.L(46.0f), true, null);
        db5Var.D2 = q49Var;
        db5Var.E2 = new q49(2131624045, hm.L(46.0f), hm.L(46.0f), true, null);
        ja5 ja5Var = new ja5(db5Var, launchActivity);
        db5Var.E1 = ja5Var;
        db5Var.b = ja5Var;
        ja5Var.setClipToPadding(false);
        db5Var.b.setFocusable(true);
        db5Var.b.setFocusableInTouchMode(true);
        db5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = db5Var.b;
        int i5 = db5Var.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        db5Var.b.setKeepScreenOn(true);
        db5Var.b.setClipChildren(false);
        db5Var.S1 = new ImageReceiver(db5Var.b);
        if (inputPeer != null) {
            yoa yoaVar = new yoa(launchActivity);
            db5Var.N1 = yoaVar;
            yoaVar.setGravity(17);
            yoaVar.setTextColor(-1);
            yoaVar.setTypeface(hm.o());
            yoaVar.setTextSize(18);
            yoaVar.k(nd6.L0(2131743055));
            db5Var.b.addView(yoaVar, dve.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            ka5 ka5Var = new ka5(db5Var, launchActivity);
            db5Var.O1 = ka5Var;
            ka5Var.setGravity(17);
            ka5Var.setTextColor(-1);
            ka5Var.setTypeface(hm.o());
            ka5Var.setTextSize(60);
            db5Var.b.addView(ka5Var, dve.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            yoa yoaVar2 = new yoa(launchActivity);
            db5Var.P1 = yoaVar2;
            yoaVar2.setGravity(17);
            yoaVar2.setTextColor(-1);
            yoaVar2.setTypeface(hm.o());
            yoaVar2.setTextSize(18);
            db5Var.b.addView(yoaVar2, dve.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        la5 la5Var = new la5(db5Var, launchActivity);
        db5Var.J1 = la5Var;
        la5Var.setClipToPadding(false);
        la5Var.setClipChildren(false);
        ta5 ta5Var = new ta5(db5Var);
        db5Var.Q1 = ta5Var;
        ta5Var.o = r53Var;
        ta5Var.d = (short) 350;
        ta5Var.c = (short) 350;
        ta5Var.e = (short) 350;
        ta5Var.C = false;
        la5Var.setItemAnimator(ta5Var);
        la5Var.setOnScrollListener(new ma5(db5Var));
        la5Var.setVerticalScrollBarEnabled(false);
        db5Var.getContext();
        ve4 ve4Var = new ve4(u5 ? 6 : 2, la5Var);
        db5Var.R1 = ve4Var;
        la5Var.setLayoutManager(ve4Var);
        f85 f85Var = new f85(db5Var);
        db5Var.m1 = f85Var;
        ve4Var.O = f85Var;
        la5Var.i(new g85(db5Var));
        ve4Var.W = false;
        db5Var.b.addView(la5Var, dve.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        la5Var.setAdapter(ya5Var);
        la5Var.setTopBottomSelectorRadius(13);
        asb.I(brb.Vg, la5Var);
        la5Var.setOnItemClickListener(new kv2(db5Var, launchActivity, be2Var, (byte) 13));
        la5Var.setOnItemLongClickListener(new s75(db5Var, (byte) 3));
        u99 u99Var = new u99(launchActivity);
        db5Var.f4 = u99Var;
        db5Var.b.addView(u99Var, dve.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        md5 md5Var = new md5(be2Var, db5Var.a, db5Var);
        db5Var.g4 = md5Var;
        u99Var.setAdapter(md5Var);
        m75 m75Var = new m75(6, false);
        u99Var.setLayoutManager(m75Var);
        m75Var.O = new i85(db5Var);
        u99Var.setOnItemClickListener(new i99(db5Var) {
            public final db5 b;

            {
                this.b = db5Var;
            }

            @Override
            public final void d(int i6, View view) {
                byte b = r2;
                db5 db5Var2 = this.b;
                switch (b) {
                    case 0:
                        ib5 ib5Var = (ib5) view;
                        if (ib5Var.getVideoParticipant() == null) {
                            db5Var2.W0(new ce2(ib5Var.getParticipant(), false));
                            return;
                        } else {
                            db5Var2.W0(ib5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        kb5 kb5Var = (kb5) view;
                        if (kb5Var.getParticipant() != null) {
                            db5Var2.W0(kb5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        hd3 hd3Var = new hd3();
        hd3Var.C = false;
        hd3Var.o = r53Var;
        hd3Var.d = (short) 350;
        hd3Var.c = (short) 350;
        hd3Var.e = (short) 350;
        u99Var.setItemAnimator(new j85(db5Var));
        u99Var.setOnScrollListener(new k85(db5Var));
        md5Var.H(u99Var, false, false);
        u99Var.setVisibility(8);
        l85 l85Var = new l85(db5Var, launchActivity);
        db5Var.o1 = l85Var;
        int u0 = brb.u0(brb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        db5Var.M2 = new Matrix();
        db5Var.L2 = new RadialGradient(0.0f, 0.0f, hm.L(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        db5Var.N2 = paint;
        paint.setShader(db5Var.L2);
        gl0 gl0Var = new gl0(9);
        db5Var.G2 = gl0Var;
        gl0 gl0Var2 = new gl0(12);
        db5Var.H2 = gl0Var2;
        gl0Var.a = hm.L(62.0f) * 0.45454547f;
        gl0Var.b = hm.L(72.0f) * 0.45454547f;
        gl0Var.b();
        gl0Var2.a = hm.L(65.0f) * 0.45454547f;
        gl0Var2.b = hm.L(75.0f) * 0.45454547f;
        gl0Var2.b();
        int i6 = brb.zh;
        gl0Var.d.setColor(co2.p(brb.u0(i6), 38));
        gl0Var2.d.setColor(co2.p(brb.u0(i6), 76));
        npc npcVar = new npc(launchActivity, 50.0f);
        db5Var.s1 = npcVar;
        npcVar.setCheckable(true);
        npcVar.setTextSize(12);
        l85Var.a(npcVar);
        npcVar.setOnClickListener(new p75(db5Var, (byte) 6));
        npc npcVar2 = new npc(launchActivity, 50.0f);
        db5Var.r1 = npcVar2;
        npcVar2.setCheckable(true);
        npcVar2.setTextSize(12);
        npcVar2.d(false, false);
        npcVar2.setCrossOffset(-hm.N(3.5f));
        npcVar2.c(2131230927, -1, 0, 1.0f, true, nd6.L0(2131743109), false, false);
        npc npcVar3 = new npc(launchActivity, 50.0f);
        db5Var.p1 = npcVar3;
        npcVar3.setCheckable(true);
        npcVar3.setTextSize(12);
        npcVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        npcVar3.addView((View) imageView, dve.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        q49 q49Var2 = new q49(2131623962, hm.L(24.0f), hm.L(24.0f), true, null);
        db5Var.w4 = q49Var2;
        imageView.setAnimation(q49Var2);
        npcVar3.setOnClickListener(new p75(db5Var, (byte) 9));
        l85Var.a(npcVar3);
        npc npcVar4 = new npc(launchActivity, 50.0f);
        db5Var.q1 = npcVar4;
        npcVar4.setCheckable(true);
        npcVar4.setTextSize(12);
        npcVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        db5Var.U1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        db5Var.T1 = 2131231174;
        imageView2.setImageResource(2131231174);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        npcVar4.addView(imageView2, dve.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        npcVar4.setOnClickListener(new p75(db5Var, (byte) 10));
        l85Var.a(npcVar4);
        l85Var.a(npcVar2);
        npc npcVar5 = new npc(launchActivity, 50.0f);
        db5Var.t1 = npcVar5;
        npcVar5.setTextSize(12);
        npcVar5.c(2131230919, -1, brb.u0(brb.uh), 0.3f, false, nd6.L0(2131742984), false, false);
        npcVar5.setOnClickListener(new View.OnClickListener(db5Var) {
            public final db5 b;

            {
                this.b = db5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                db5 db5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = db5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            db5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                db5Var2.c2[0].d(1, false);
                                if (db5Var2.t2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    u95 u95Var = new u95(db5Var2, launchActivity3, z2);
                                    db5Var2.t2 = u95Var;
                                    u95Var.setBottomPadding(db5Var2.b.getPaddingBottom());
                                    db5Var2.c.addView(db5Var2.t2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            db5Var2.M1(true, false);
                            db5Var2.L1(false);
                            db5Var2.T2.B();
                            db5Var2.E0(true);
                            db5Var2.o1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        y85 y85Var = db5Var2.T3;
                        e14 e14Var = y85Var.i0;
                        if (y85Var.h0) {
                            hm.r(e14Var);
                        }
                        hm.d3(e14Var, 3000L);
                        y85Var.h0 = true;
                        be2 be2Var2 = db5Var2.T2;
                        if (be2Var2 != null && !be2Var2.k()) {
                            db5Var2.F1();
                            db5.m1(launchActivity3, new r75(db5Var2, (byte) 5), false, false);
                            return;
                        }
                        db5Var2.dismiss();
                        return;
                }
            }
        });
        npc npcVar6 = new npc(launchActivity, 50.0f);
        db5Var.u1 = npcVar6;
        npcVar6.setCheckable(true);
        npcVar6.b(true, false);
        npcVar6.setTextSize(12);
        npcVar6.c(2131231189, -1, 0, 1.0f, true, nd6.L0(2131742914), false, false);
        m85 m85Var = new m85(db5Var, launchActivity);
        db5Var.w1 = m85Var;
        m85Var.setAnimation(q49Var);
        m85Var.setScaleType(ImageView.ScaleType.CENTER);
        npc npcVar7 = new npc(launchActivity, 50.0f);
        db5Var.v1 = npcVar7;
        npcVar7.setDrawBackground(false);
        npcVar7.setTextSize(12);
        npcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        npcVar7.addView(m85Var, dve.e(50, 50, 49));
        l85Var.a(npcVar7);
        npcVar7.setOnClickListener(new o85(db5Var));
        l85Var.a(npcVar6);
        l85Var.a(npcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        db5Var.X1 = radialProgressView;
        radialProgressView.setSize(hm.L(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(brb.u0(brb.Fh));
        w95Var.setAlpha(0.0f);
        w95Var.getBackButton().setScaleX(0.9f);
        w95Var.getBackButton().setScaleY(0.9f);
        w95Var.getBackButton().setTranslationX(-hm.L(14.0f));
        w95Var.getTitleTextView().setTranslationY(hm.L(23.0f));
        w95Var.getSubtitleTextView().setTranslationY(hm.L(20.0f));
        w95Var.getAdditionalSubtitleTextView().setTranslationY(hm.L(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, brb.u0(i));
        db5Var.b3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231248);
        r7Var.setContentDescription(nd6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new s75(db5Var, (byte) 5));
        int i7 = brb.Zg;
        asb.Q(r7Var, brb.e0(brb.u0(i7), 6), null, asb.M(i7));
        r7Var.setOnClickListener(new p75(db5Var, (byte) 11));
        r7Var.O(brb.u0(i), false);
        r7Var.O(brb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, brb.u0(i));
        db5Var.c3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232435);
        r7Var2.setContentDescription(nd6.L0(2131754803));
        asb.Q(r7Var2, brb.e0(brb.u0(i7), 6), null, asb.M(i7));
        r7Var2.setOnClickListener(new p75(db5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, brb.u0(i));
        db5Var.d3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232358);
        r7Var3.setContentDescription(nd6.L0(2131754803));
        asb.Q(r7Var3, brb.e0(brb.u0(i7), 6), null, asb.M(i7));
        r7Var3.setOnClickListener(new p75(db5Var, (byte) 0));
        p85 p85Var = new p85(db5Var, launchActivity, launchActivity);
        db5Var.X2 = p85Var;
        ?? view = new View(launchActivity);
        db5Var.G1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        db5Var.Z2 = paint2;
        paint2.setColor(-12761513);
        s85 s85Var = new s85(db5Var, db5Var.getContext());
        db5Var.Y2 = s85Var;
        asb.X(s85Var, i, db5Var.J0);
        s85Var.setTextSize(1, 11.0f);
        s85Var.setText(nd6.L0(2131743094));
        s85Var.setMaxLines(1);
        s85Var.setGravity(17);
        s85Var.setTypeface(hm.o());
        s85Var.setPadding(hm.L(8.0f), hm.L(0.0f), hm.L(8.0f), hm.L(0.0f));
        if (!db5Var.j1()) {
            s85Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(db5Var.getContext());
        db5Var.a3 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(p85Var, dve.l(1.0f, 0, -2));
        linearLayout.addView(s85Var, dve.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        db5Var.b.addView((View) view, dve.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        db5Var.b.addView(linearLayout, dve.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        db5Var.b.addView(w95Var, dve.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        db5Var.u3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, dve.o(48, 48));
        linearLayout2.addView(r7Var2, dve.o(48, 48));
        linearLayout2.addView(r7Var, dve.o(48, 48));
        db5Var.b.addView(linearLayout2, dve.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        db5Var.Z1 = view2;
        view2.setAlpha(0.0f);
        asb.h(brb.V5, null, view2);
        db5Var.b.addView(view2, dve.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            db5Var.c2[i8] = new t85(db5Var, launchActivity);
            db5Var.c2[i8].setAdditionalTranslationY(hm.L(10.0f));
            db5Var.c2[i8].setTranslationZ(hm.L(5.0f));
            db5Var.b.addView(db5Var.c2[i8], dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        db5Var.d2 = l5Var;
        l5Var.setTag(2131296439, 240);
        db5Var.b3.h(l5Var, hm.L(48.0f));
        db5Var.b3.setShowSubmenuByMove(false);
        int i9 = brb.Vg;
        asb.Q(l5Var, brb.Y(brb.u0(i9), 6, 6), null, asb.M(i9));
        r7 r7Var4 = db5Var.b3;
        a8 d = r7Var4.d(1, 0, null, nd6.L0(2131743021), true, true, r7Var4.n0);
        db5Var.p3 = d;
        d.m(true, false);
        r7 r7Var5 = db5Var.b3;
        a8 d2 = r7Var5.d(2, 0, null, nd6.L0(2131742974), true, true, r7Var5.n0);
        db5Var.q3 = d2;
        d2.m(false, true);
        int i10 = brb.nh;
        d.setCheckColor(i10);
        d.d(brb.u0(i10), brb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(brb.u0(i10), brb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(brb.u0(brb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(hm.L(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = db5Var.b3.f(null, nd6.L0(2131743019), 10, true, 2131232436);
        db5Var.g3 = f;
        f.setItemHeight(56);
        a8 f2 = db5Var.b3.f(null, nd6.L0(2131742902), 11, true, 2131232267);
        db5Var.h3 = f2;
        f2.setItemHeight(56);
        ta6 ta6Var = new ta6(sa6.a());
        db5Var.j3 = ta6Var;
        a8 f3 = db5Var.b3.f(ta6Var, nd6.L0(2131744934), 14, false, 0);
        db5Var.i3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232366);
        f3.setSubtext(nd6.L0(sa6.a() ? 2131744932 : 2131744933));
        f3.getRightIcon().setBackground(brb.e0(brb.u0(i9), 1));
        int i11 = (nd6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = nd6.a0;
        rightIcon.setLayoutParams(dve.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(co2.f(0.3f, brb.u0(brb.Xg), -16777216));
        boolean z3 = nd6.a0;
        FrameLayout.LayoutParams d3 = dve.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = nd6.a0 ? hm.L(60.0f) : 0;
                layoutParams.rightMargin = nd6.a0 ? 0 : hm.L(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        db5Var.i3.getRightIcon().setContentDescription(nd6.L0(2131744908));
        db5Var.i3.getRightIcon().setOnClickListener(new p75(db5Var, (byte) 1));
        TextView b = db5Var.b3.b(co2.f(0.3f, brb.u0(brb.Xg), -16777216));
        db5Var.v3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = db5Var.b3.f(db5Var.W2, nd6.L0(de2.W(db5Var.S2) ? 2131743105 : 2131743004), 6, true, 2131232122);
        db5Var.f3 = f4;
        a8 f5 = db5Var.b3.f(db5Var.W2, nd6.L0(2131743005), 7, false, 2131232282);
        db5Var.m3 = f5;
        a8 e = db5Var.b3.e(3, 2131232209, nd6.L0(2131742957));
        db5Var.e3 = e;
        za5 za5Var = new za5();
        db5Var.W2 = za5Var;
        a8 e2 = db5Var.b3.e(9, 2131232358, nd6.L0(2131743056));
        db5Var.o3 = e2;
        a8 f6 = db5Var.b3.f(za5Var, nd6.L0(2131742968), 5, true, 0);
        db5Var.n3 = f6;
        za5Var.g = f6.getImageView();
        a8 e3 = db5Var.b3.e(12, 2131231900, nd6.L0(2131743104));
        db5Var.s3 = e3;
        a8 e4 = db5Var.b3.e(13, 2131230781, nd6.L0(2131743106));
        db5Var.t3 = e4;
        a8 e5 = db5Var.b3.e(4, 2131232093, nd6.L0(db5Var.h1() ? 2131742999 : de2.W(db5Var.S2) ? 2131743101 : 2131743000));
        db5Var.r3 = e5;
        db5Var.b3.setPopupItemsSelectorColor(brb.u0(brb.Vg));
        db5Var.b3.getPopupLayout().setFitItems(true);
        int i13 = brb.Yg;
        e3.d(brb.u0(i13), brb.u0(i13));
        e4.d(brb.u0(i13), brb.u0(i13));
        db5Var.g3.d(brb.u0(i13), brb.u0(i13));
        db5Var.h3.d(brb.u0(i13), brb.u0(i13));
        A1(db5Var.i3, brb.u0(i13));
        int i14 = brb.mh;
        e5.d(brb.u0(i14), brb.u0(i14));
        e.d(brb.u0(i13), brb.u0(i13));
        f4.d(brb.u0(i13), brb.u0(i13));
        f5.d(brb.u0(i13), brb.u0(i13));
        f6.d(brb.u0(i13), brb.u0(i13));
        e2.d(brb.u0(i13), brb.u0(i13));
        if (db5Var.T2 != null) {
            db5Var.e1();
        }
        if (db5Var.h1()) {
            db5Var.i2 = new ra5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            db5Var.i2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        db5Var.O1(false);
        db5Var.H1.getTitleTextView().setOnClickListener(new p75(db5Var, (byte) 2));
        u85 u85Var = new u85(db5Var, launchActivity);
        db5Var.e4 = u85Var;
        v85 v85Var = new v85(db5Var);
        db5Var.D4 = v85Var;
        u85Var.setClipToPadding(false);
        v85Var.C = false;
        v85Var.o = r53.f;
        v85Var.d = (short) 350;
        v85Var.c = (short) 350;
        v85Var.e = (short) 350;
        u85Var.setItemAnimator(v85Var);
        u85Var.setOnScrollListener(new w85(db5Var));
        u85Var.setClipChildren(false);
        v66 v66Var = new v66();
        v66Var.i1(0);
        u85Var.setLayoutManager(v66Var);
        jb5 jb5Var = new jb5(be2Var, db5Var.a, db5Var);
        db5Var.h4 = jb5Var;
        u85Var.setAdapter(jb5Var);
        jb5Var.F(u85Var, false);
        u85Var.setOnItemClickListener(new i99(db5Var) {
            public final db5 b;

            {
                this.b = db5Var;
            }

            @Override
            public final void d(int i62, View view5) {
                byte b2 = r2;
                db5 db5Var2 = this.b;
                switch (b2) {
                    case 0:
                        ib5 ib5Var = (ib5) view5;
                        if (ib5Var.getVideoParticipant() == null) {
                            db5Var2.W0(new ce2(ib5Var.getParticipant(), false));
                            return;
                        } else {
                            db5Var2.W0(ib5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        kb5 kb5Var = (kb5) view5;
                        if (kb5Var.getParticipant() != null) {
                            db5Var2.W0(kb5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        u85Var.setOnItemLongClickListener(new s75(db5Var, (byte) 0));
        u85Var.setVisibility(8);
        u85Var.i(new Object());
        y85 y85Var = new y85(db5Var, launchActivity, db5Var.J1, u85Var, db5Var.R3, db5Var.T2, this);
        db5Var.T3 = y85Var;
        y85Var.setClipChildren(false);
        jb5Var.E(db5Var.R3, y85Var);
        if (db5Var.f4 != null) {
            db5Var.g4.G(db5Var.R3, y85Var);
        }
        z85 z85Var = new z85(db5Var, launchActivity);
        db5Var.t4 = z85Var;
        a95 a95Var = new a95(db5Var, launchActivity, db5Var.H1, db5Var.J1, z85Var);
        db5Var.l1 = a95Var;
        a95Var.setImagesLayerNum(Integer.MAX_VALUE);
        a95Var.setInvalidateWithParent(true);
        z85Var.setProfileGalleryView(a95Var);
        c95 c95Var = new c95(db5Var, launchActivity);
        db5Var.s4 = c95Var;
        c95Var.setVisibility(8);
        a95Var.setVisibility(0);
        a95Var.b(new d95(db5Var));
        e95 e95Var = new e95(db5Var, launchActivity);
        db5Var.U3 = e95Var;
        db5Var.b.addView(y85Var);
        y85Var.addView(u85Var, dve.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        db5Var.o1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        db5Var.z4 = view5;
        int[] iArr = db5Var.C4;
        iArr[0] = db5Var.O3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, db5Var.C4);
        db5Var.B4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        db5Var.b.addView(view5, dve.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        db5Var.A4 = view6;
        view6.setBackgroundColor(db5Var.C4[0]);
        db5Var.b.addView(view6, dve.e(-1, 0, 83));
        xb5 xb5Var = new xb5(launchActivity);
        db5Var.V1 = xb5Var;
        xb5Var.setDelegate(new f95(db5Var));
        xb5Var.setClickCellDelegate(new g95(db5Var));
        be2 be2Var2 = db5Var.T2;
        if (be2Var2 != null) {
            xb5Var.F0(db5Var.n1.a, be2Var2.h(false));
        }
        db5Var.b.addView(xb5Var, dve.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        va6 va6Var = new va6(launchActivity);
        db5Var.k3 = va6Var;
        va6Var.setOnContentHeightChanged(new r75(db5Var, (byte) 1));
        db5Var.b.addView(va6Var, dve.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        db5Var.l3 = new sa6(new h95(db5Var));
        jo joVar = new jo(launchActivity, false, true, true);
        db5Var.F1 = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, r53.h);
        joVar.setTypeface(hm.o());
        db5Var.b.addView(db5Var.o1);
        i95 i95Var = new i95(db5Var, launchActivity, db5Var.E1, LaunchActivity.Q(), db5Var.J0);
        db5Var.A1 = i95Var;
        i95Var.K = true;
        i95Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(db5Var.W1)});
        i95Var.getEditText().setLinkTextColor(-11683585);
        i95Var.setHint(nd6.L0(2131743551));
        i95Var.getEditText().addTextChangedListener(new j95(db5Var));
        i95Var.s();
        k95 k95Var = new k95(db5Var, launchActivity);
        db5Var.z1 = k95Var;
        db5Var.b.addView(k95Var, dve.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        db5Var.y1 = frameLayout;
        frameLayout.addView(i95Var, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(joVar, dve.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        joVar.setTranslationY(-hm.L(20.0f));
        db5Var.b.addView((View) frameLayout, dve.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        db5Var.C1 = imageView3;
        int i15 = brb.i6;
        asb.R(imageView3, brb.f0(db5Var.T(i15), 1, -1), null, asb.M(i15), db5Var.J0);
        int i16 = brb.f7;
        wqb wqbVar = db5Var.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView3, i16, wqbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230872);
        imageView3.setOnClickListener(new p75(db5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        db5Var.B1 = imageView4;
        asb.R(imageView4, brb.f0(db5Var.T(i15), 1, -1), null, asb.M(i15), db5Var.J0);
        asb.s(imageView4, brb.v6, db5Var.J0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231464);
        imageView4.setOnClickListener(new p75(db5Var, (byte) 4));
        frameLayout.addView(imageView3, dve.e(48, 48, 85));
        frameLayout.addView(imageView4, dve.e(48, 48, 85));
        db5Var.b.addView(e95Var);
        c95Var.addView(a95Var, dve.c(-1.0f, -1));
        c95Var.addView(z85Var, dve.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        db5Var.b.addView(c95Var, dve.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        db5Var.E0(false);
        db5Var.I1.f();
        if (v5) {
            db5Var.g4.I(db5Var.f4, false);
        }
        db5Var.C2 = db5Var.I1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            db5Var.L1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (de2.T(db5Var.S2) && (chat2 = db5Var.S2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            db5Var.b.addView(textView, dve.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            ns7 ns7Var = new ns7(launchActivity);
            ns7Var.setTextColor(-1);
            ns7Var.setSelectorColor(-9598483);
            ns7Var.setTextOffset(hm.L(10.0f));
            ns7Var.setItemCount(5);
            ?? ns7Var2 = new ns7(launchActivity);
            ns7Var2.setItemCount(5);
            ns7Var2.setTextColor(-1);
            ns7Var2.setSelectorColor(-9598483);
            ns7Var2.setTextOffset(-hm.L(10.0f));
            ?? ns7Var3 = new ns7(launchActivity);
            ns7Var3.setItemCount(5);
            ns7Var3.setTextColor(-1);
            ns7Var3.setSelectorColor(-9598483);
            ns7Var3.setTextOffset(-hm.L(34.0f));
            p95 p95Var = new p95(launchActivity);
            db5Var.M1 = p95Var;
            p95Var.setLines(1);
            p95Var.setSingleLine(true);
            p95Var.setEllipsize(TextUtils.TruncateAt.END);
            p95Var.setGravity(17);
            p95Var.setTextColor(-1);
            p95Var.setTypeface(hm.o());
            p95Var.setTextSize(1, 14.0f);
            db5Var.b.addView(p95Var, dve.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            p95Var.setOnClickListener(new t75(db5Var, ns7Var, ns7Var2, ns7Var3, chat, k5Var, inputPeer2, (byte) 0));
            r95 r95Var = new r95(launchActivity2, ns7Var, ns7Var2, ns7Var3);
            db5Var.K1 = r95Var;
            r95Var.setWeightSum(1.0f);
            r95Var.setOrientation(0);
            db5Var.b.addView(r95Var, dve.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            r95Var.addView(ns7Var, dve.l(0.5f, 0, 270));
            ns7Var.setMinValue(0);
            ns7Var.setMaxValue(365);
            ns7Var.setWrapSelectorWheel(false);
            ns7Var.setFormatter(new pn0(currentTimeMillis, calendar, i17, (byte) 1));
            ou ouVar = new ou(this, ns7Var, (Object) ns7Var2, (Object) ns7Var3, (byte) 12);
            ns7Var.setOnValueChangedListener(ouVar);
            ns7Var2.setMinValue(0);
            ns7Var2.setMaxValue(23);
            r95Var.addView((View) ns7Var2, dve.l(0.2f, 0, 270));
            ns7Var2.setFormatter(new qj4((byte) 25));
            ns7Var2.setOnValueChangedListener(ouVar);
            ns7Var3.setMinValue(0);
            ns7Var3.setMaxValue(59);
            ns7Var3.setValue(0);
            ns7Var3.setFormatter(new qj4((byte) 26));
            r95Var.addView((View) ns7Var3, dve.l(0.3f, 0, 270));
            ns7Var3.setOnValueChangedListener(ouVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            ns7Var.setValue(i18 != i19 ? 1 : 0);
            ns7Var3.setValue(i20);
            ns7Var2.setValue(i21);
            db5Var = this;
            jk.g(p95Var, textView, 0L, 604800L, 2, ns7Var, ns7Var2, ns7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        s95 s95Var = new s95(db5Var, (ViewGroup) db5Var.getWindow().getDecorView(), db5Var.b);
        db5Var.V3 = s95Var;
        s95Var.E = new t95(db5Var);
        a95Var.setPinchToZoomHelper(s95Var);
        db5Var.r1.setOnClickListener(new View.OnClickListener(db5Var) {
            public final db5 b;

            {
                this.b = db5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                db5 db5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = db5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            db5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                db5Var2.c2[0].d(1, false);
                                if (db5Var2.t2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    u95 u95Var = new u95(db5Var2, launchActivity3, z22);
                                    db5Var2.t2 = u95Var;
                                    u95Var.setBottomPadding(db5Var2.b.getPaddingBottom());
                                    db5Var2.c.addView(db5Var2.t2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            db5Var2.M1(true, false);
                            db5Var2.L1(false);
                            db5Var2.T2.B();
                            db5Var2.E0(true);
                            db5Var2.o1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        y85 y85Var2 = db5Var2.T3;
                        e14 e14Var = y85Var2.i0;
                        if (y85Var2.h0) {
                            hm.r(e14Var);
                        }
                        hm.d3(e14Var, 3000L);
                        y85Var2.h0 = true;
                        be2 be2Var22 = db5Var2.T2;
                        if (be2Var22 != null && !be2Var22.k()) {
                            db5Var2.F1();
                            db5.m1(launchActivity3, new r75(db5Var2, (byte) 5), false, false);
                            return;
                        }
                        db5Var2.dismiss();
                        return;
                }
            }
        });
        db5Var.K1(false);
        db5Var.F1();
        db5Var.L1(false);
        db5Var.M1(false, false);
        db5Var.v1(0.0f);
        db5Var.N1();
        db5Var.b.addView(new FrameLayout(launchActivity2), dve.e(-1, 200, 87));
        db5Var.u1.setOnClickListener(new p75(db5Var, (byte) 5));
        db5Var.K0();
        s1f.a(db5Var.r1);
        s1f.a(db5Var.s1);
        s1f.a(db5Var.p1);
        s1f.a(db5Var.q1);
        s1f.a(db5Var.v1);
        s1f.a(db5Var.t1);
        s1f.a(db5Var.u1);
        ViewGroup viewGroup2 = db5Var.b;
        s75 s75Var = new s75(db5Var, (byte) 1);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(viewGroup2, s75Var);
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
        db5 db5Var;
        TLRPC.GroupCall groupCall;
        be2 be2Var;
        if (s5 == null && wt9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (be2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = be2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !be2Var.k()) {
                        if (wt9.Q0 == null && launchActivity != null) {
                            wt9 wt9Var = new wt9(launchActivity, k5Var, be2Var, ye7.t1(k5Var.a).N0(Long.valueOf(be2Var.c)));
                            wt9.Q0 = wt9Var;
                            wt9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat N0 = ye7.t1(k5Var.a).N0(Long.valueOf(be2Var.c));
                    be2Var.b(true);
                    db5Var = new db5(launchActivity, k5Var, be2Var, N0, null, z, str);
                    s5 = db5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                be2 h1 = ye7.t1(k5Var.a).h1(chat.id, false, null);
                if (h1 == null || (groupCall = h1.b) == null || !groupCall.rtmp_stream || h1.k()) {
                    launchActivity2 = launchActivity;
                    db5 db5Var2 = new db5(launchActivity2, k5Var, h1, chat, inputPeer, z, str);
                    s5 = db5Var2;
                    db5Var = db5Var2;
                } else {
                    return;
                }
            }
            db5Var.b2 = launchActivity2;
            hm.c3(new qn3((byte) 12));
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
                return nd6.M0(2131743123, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return nd6.M0(2131743121, null);
            } else {
                return nd6.M0(2131743120, null);
            }
        }
        return nd6.M0(2131743119, null);
    }

    public static String Y0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return nd6.a0(null, null, 2131743117, str);
            }
            return nd6.M0(2131743118, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return nd6.M0(2131743116, null);
            }
            return nd6.M0(2131743115, null);
        } else {
            return nd6.M0(2131743114, null);
        }
    }

    public static String c1() {
        String[] strArr = py3.i[(int) Math.floor(Math.random() * 8.0d)];
        return strArr[(int) Math.floor(Math.random() * strArr.length)];
    }

    public static boolean i1(int i) {
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
            return false;
        }
        return true;
    }

    public static void m1(Context context, Runnable runnable, boolean z, boolean z2) {
        int L;
        int L2;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            be2 be2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && de2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                ie ieVar = alertDialog$Builder.a;
                if (isConference) {
                    ieVar.S = nd6.M0(2131743088, null);
                    ieVar.U = nd6.M0(2131743089, null);
                } else if (de2.W(chat)) {
                    ieVar.S = nd6.M0(2131743091, null);
                    ieVar.U = nd6.M0(2131743092, null);
                } else {
                    ieVar.S = nd6.M0(2131742981, null);
                    ieVar.U = nd6.M0(2131742982, null);
                }
                sharedInstance.getAccount();
                ai2[] ai2VarArr = new ai2[1];
                LinearLayout j = mk9.j(context, 1);
                if (!sharedInstance.isConference() || (be2Var != null && (groupCall = be2Var.b) != null && groupCall.creator)) {
                    ai2 ai2Var = new ai2(context, 1);
                    ai2VarArr[0] = ai2Var;
                    ai2Var.setBackground(brb.L0(false));
                    if (z) {
                        ai2VarArr[0].setTextColor(brb.w0(null, brb.j5, false));
                    } else {
                        ai2VarArr[0].setTextColor(brb.w0(null, brb.Yg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ai2VarArr[0].getCheckBoxView();
                        int i = brb.ih;
                        int i2 = brb.gh;
                        int i3 = brb.eh;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    ai2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ai2VarArr[0].e(nd6.M0(2131743090, null), "", false, false, false);
                    } else if (de2.W(chat)) {
                        ai2VarArr[0].e(nd6.M0(2131743093, null), "", false, false, false);
                    } else {
                        ai2VarArr[0].e(nd6.M0(2131742983, null), "", false, false, false);
                    }
                    ai2 ai2Var2 = ai2VarArr[0];
                    if (nd6.a0) {
                        L = hm.L(16.0f);
                    } else {
                        L = hm.L(8.0f);
                    }
                    if (nd6.a0) {
                        L2 = hm.L(8.0f);
                    } else {
                        L2 = hm.L(16.0f);
                    }
                    ai2Var2.setPadding(L, 0, L2, 0);
                    j.addView(ai2VarArr[0], dve.o(-1, -2));
                    ai2VarArr[0].setOnClickListener(new kf(ai2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                ieVar.J = brb.gh;
                alertDialog$Builder.j(nd6.M0(2131742984, null), new jo1(be2Var, ai2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                if (z) {
                    ieVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        ieVar.getWindow().setType(2038);
                    } else {
                        ieVar.getWindow().setType(2003);
                    }
                    ieVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    ieVar.j(brb.w0(null, brb.lh, false));
                }
                ieVar.show();
                if (!z) {
                    TextView textView = (TextView) ieVar.c(-1);
                    if (textView != null) {
                        asb.X(textView, brb.mh, null);
                    }
                    ieVar.o(brb.w0(null, brb.Yg, false));
                    return;
                }
                return;
            }
            r1(be2Var, false, selfId, runnable);
        }
    }

    public static void r1(be2 be2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (be2Var != null) {
            ArrayList arrayList = be2Var.f;
            ArrayList arrayList2 = be2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(j);
            if (groupCallParticipant != null) {
                be2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                be2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (s67.B1(((ce2) arrayList.get(i)).a.peer) == s67.B1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = be2Var.b;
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
        op7.e().k(op7.u2, new Object[0]);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 2) {
            P0();
            N0();
            O0();
            float f3 = 1.0f - this.o5.e;
            l85 l85Var = this.o1;
            l85Var.setAlpha(f3);
            this.T3.setProgressToHideUi(f);
            this.e4.invalidate();
            this.b.invalidate();
            l85Var.invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db5.B1(android.view.View):boolean");
    }

    public final void C1(View view) {
        if (this.f2 == null) {
            fi5 fi5Var = new fi5(8, null, getContext(), true);
            this.f2 = fi5Var;
            fi5Var.setAlpha(0.0f);
            this.f2.setVisibility(4);
            this.f2.setShowingDuration(3000L);
            this.b.addView(this.f2, dve.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = de2.W(this.S2);
            fi5 fi5Var2 = this.f2;
            if (W) {
                fi5Var2.setText(nd6.M0(2131743085, null));
            } else {
                fi5Var2.setText(nd6.M0(2131742967, null));
            }
            this.f2.b();
        }
        this.f2.setExtraTranslationY(-hm.m);
        this.f2.c(view);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void D1() {
        be2 be2Var = this.T2;
        if (be2Var != null && be2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            be2 be2Var2 = this.T2;
            togglegroupcallsettings.call = be2Var2.h(be2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.T2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
            aq3 aq3Var = Utilities.d;
            Objects.requireNonNull(aq3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new vf2(aq3Var, (byte) 0), new z75(this, (byte) 1));
        }
    }

    @Override
    public final boolean E() {
        return !this.T3.b;
    }

    public final void E0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db5.E0(boolean):void");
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
        be2 be2Var = this.T2;
        npc npcVar = this.u1;
        npc npcVar2 = this.q1;
        npc npcVar3 = this.s1;
        npc npcVar4 = this.p1;
        npc npcVar5 = this.r1;
        npc npcVar6 = this.t1;
        npc npcVar7 = this.v1;
        boolean z11 = true;
        l85 l85Var = this.o1;
        boolean z12 = false;
        if (be2Var != null && !be2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(s67.B1(this.u2));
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
            l85Var.c(npcVar7, true, z);
            l85Var.c(npcVar6, true, z);
            l85Var.c(npcVar5, z8, z);
            l85Var.c(npcVar4, z12, z);
            l85Var.c(npcVar3, z7, z);
            l85Var.c(npcVar2, z9, z);
            l85Var.c(npcVar, z6, z);
            return;
        }
        if (this.O2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        l85Var.c(npcVar7, z2, z);
        if (this.O2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        l85Var.c(npcVar6, z3, z);
        if (this.O2 <= 0.1f) {
            z11 = false;
        }
        l85Var.c(npcVar3, z11, z);
        l85Var.c(npcVar5, false, z);
        l85Var.c(npcVar4, false, z);
        l85Var.c(npcVar2, false, z);
        l85Var.c(npcVar, false, z);
    }

    public final void F0(kb5 kb5Var, boolean z) {
        if (!this.J) {
            if (z) {
                if (kb5Var.getRenderer() == null) {
                    kb5Var.setRenderer(ec5.c(this.R3, this.T3, kb5Var, null, null, kb5Var.getParticipant(), this.T2, this));
                }
            } else if (kb5Var.getRenderer() != null) {
                kb5Var.getRenderer().setPrimaryView(null);
                kb5Var.setRenderer(null);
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
        TLObject N0;
        be2 be2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        be2 be2Var2 = this.T2;
        r7 r7Var = this.b3;
        r7 r7Var2 = this.d3;
        if (be2Var2 == null || be2Var2.k()) {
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
        TLRPC.Chat N02 = ye7.t1(k5Var.a).N0(Long.valueOf(a1()));
        if (N02 != null) {
            this.S2 = N02;
        }
        boolean y = de2.y(3, this.S2);
        a8 a8Var = this.e3;
        if (!y && (((de2.T(this.S2) && ((chat2 = this.S2) == null || !chat2.megagroup)) || (!de2.t0(this.S2) && !de2.y(3, this.S2))) && (!de2.T(this.S2) || (chat = this.S2) == null || chat.megagroup || !de2.t0(chat)))) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
        be2 be2Var3 = this.T2;
        a8 a8Var2 = this.t3;
        a8 a8Var3 = this.s3;
        if (be2Var3 != null && (groupCall2 = be2Var3.b) != null && groupCall2.can_change_messages_enabled) {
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(s67.B1(this.u2));
        be2 be2Var4 = this.T2;
        a8 a8Var4 = this.h3;
        if (be2Var4 != null && !be2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(0);
        } else {
            a8Var4.setVisibility(8);
        }
        if (rha.E0) {
            i = 2131232267;
        } else {
            i = 2131232266;
        }
        a8Var4.setIcon(i);
        if (rha.E0) {
            i2 = 2131742900;
        } else {
            i2 = 2131742901;
        }
        a8Var4.setSubtext(nd6.M0(i2, null));
        be2 be2Var5 = this.T2;
        if (be2Var5 != null && !be2Var5.k() && DictationAsr.G()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.i3;
        a8Var5.setVisibility(i3);
        boolean a = sa6.a();
        this.j3.a(a, false);
        if (a) {
            i4 = 2131744932;
        } else {
            i4 = 2131744933;
        }
        a8Var5.setSubtext(nd6.M0(i4, null));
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
            za5 za5Var = this.W2;
            za5Var.f = z4;
            za5Var.d = 1.0f;
            za5Var.invalidateSelf();
            boolean z5 = this.T2.w;
            r75 r75Var = this.x3;
            if (z5) {
                if (r75Var == null) {
                    r75 r75Var2 = new r75(this, (byte) 6);
                    this.x3 = r75Var2;
                    hm.d3(r75Var2, 1000L);
                }
                a8Var8.setText(nd6.M0(2131742943, null));
            } else {
                if (r75Var != null) {
                    hm.r(r75Var);
                    this.x3 = null;
                }
                a8Var8.setText(nd6.M0(2131742968, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.j(nd6.M0(2131743054, null), 2131232359, null);
            } else {
                a8Var9.j(nd6.M0(2131743056, null), 2131232358, null);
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
                    a8Var9.j(nd6.M0(2131743054, null), 2131232359, null);
                    a8Var9.setContentDescription(nd6.M0(2131743054, null));
                } else {
                    a8Var9.j(nd6.M0(2131743056, null), 2131232358, null);
                    a8Var9.setContentDescription(nd6.M0(2131743056, null));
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
        if (h1() && ((be2Var = this.T2) == null || (groupCall = be2Var.b) == null || !groupCall.creator)) {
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
            long B1 = s67.B1(this.u2);
            boolean D = fh3.D(B1);
            int i7 = k5Var.a;
            if (D) {
                N0 = ye7.t1(i7).Y1(Long.valueOf(B1));
            } else {
                N0 = ye7.t1(i7).N0(Long.valueOf(-B1));
            }
            l5Var.setObject(N0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.S2;
        if (chat3 != null && !de2.W(chat3) && j1() && a8Var.getVisibility() == 8) {
            r7Var.setVisibility(8);
        } else {
            r7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.a3;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != hm.L(96.0f)) {
            layoutParams.rightMargin = hm.L(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.u3.getLayoutParams()).rightMargin = 0;
        this.H1.setTitleRightMargin(hm.L(48.0f) << 1);
    }

    public final int G0() {
        la5 la5Var = this.J1;
        int childCount = la5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = la5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void G1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db5.G1():void");
    }

    @Override
    public final void H() {
        LaunchActivity launchActivity;
        be2 be2Var;
        be2 be2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.R3;
        ArrayList arrayList2 = this.S3;
        y85 y85Var = this.T3;
        if (y85Var != null) {
            if (this.i4 != null) {
                this.J1.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ec5) arrayList2.get(i)).f();
                y85Var.removeView((View) arrayList2.get(i));
                ((ec5) arrayList2.get(i)).e();
                ((ec5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (y85Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(y85Var);
            }
        }
        sa6 sa6Var = this.l3;
        if (sa6Var.d) {
            sa6Var.d = false;
            Thread thread = sa6Var.e;
            if (thread != null) {
                thread.interrupt();
                sa6Var.e = null;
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
        mc5.k(getContext());
        be2 be2Var3 = this.T2;
        if (be2Var3 != null) {
            ArrayList arrayList3 = be2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            be2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.o2 && (launchActivity = this.b2) != null && !launchActivity.isFinishing() && (be2Var = this.T2) != null) {
            LaunchActivity launchActivity2 = this.b2;
            k5 k5Var = this.n1;
            long j = be2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (be2Var2 = sharedInstance.groupCall) != null && (groupCall = be2Var2.b) != null && groupCall.id == j) {
                T0(launchActivity2, k5Var, null, null, false, null);
            } else {
                op7.e().a(new ca5(j, launchActivity2, k5Var), op7.u2);
            }
        }
    }

    public final boolean H0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            be2 be2Var = this.T2;
            if (be2Var != null && (groupCall = be2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return de2.w(14, this.S2);
    }

    public final void H1() {
        boolean z;
        long j;
        String str;
        be2 be2Var;
        if (this.l3 != null) {
            int i = 0;
            if (sa6.a() && (be2Var = this.T2) != null && !be2Var.k() && s5 == this) {
                z = true;
            } else {
                z = false;
            }
            sa6 sa6Var = this.l3;
            if (z) {
                if (!sa6Var.d) {
                    final sa6 sa6Var2 = this.l3;
                    Context context = getContext();
                    int i2 = this.n1.a;
                    TLRPC.Chat chat = this.S2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!sa6Var2.d) {
                        sa6Var2.d = true;
                        final wn3 X = DictationAsr.X(po3.c(context, j));
                        boolean y = DictationAsr.y();
                        sa6Var2.c = y;
                        if (y) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.y()) {
                                DictationLid.a(context);
                            }
                        }
                        StringBuilder sb = new StringBuilder("live captions: ");
                        sb.append(X);
                        if (sa6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        ht2.x(sb, str, "Dictation");
                        DictationAsr.k0((un3) X.b, false, new vn3() {
                            @Override
                            public final void a(boolean z2) {
                                sa6 sa6Var3 = sa6.this;
                                wn3 wn3Var = X;
                                if (!sa6Var3.d) {
                                    return;
                                }
                                if (!z2) {
                                    sa6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new x56(sa6Var3, wn3Var, (byte) 5), "LiveCaptions");
                                sa6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (sa6Var.d) {
                sa6 sa6Var3 = this.l3;
                if (sa6Var3.d) {
                    sa6Var3.d = false;
                    Thread thread = sa6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        sa6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                va6 va6Var = this.k3;
                va6Var.getClass();
                ArrayList arrayList = new ArrayList(va6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ua6 ua6Var = (ua6) obj;
                    va6Var.a.remove(ua6Var);
                    va6Var.removeView(ua6Var);
                }
            }
        }
    }

    public final void I0() {
        if (this.K3) {
            this.K3 = false;
            hm.r(this.q4);
        }
        if (this.L3) {
            this.L3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.v1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void I1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db5.I1(int, boolean):void");
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db5.J0():void");
    }

    public final void J1() {
        if (this.T2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.n1.a).getCurrentTime();
        be2 be2Var = this.T2;
        int i = currentTime - be2Var.b.record_start_date;
        boolean z = be2Var.w;
        a8 a8Var = this.n3;
        if (z) {
            a8Var.setSubtext(hm.g0(i, false, false));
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
        r95 r95Var = this.K1;
        if ((r95Var == null || this.T2 != null) && this.Q2 == null) {
            this.P2 = 1.0f;
            this.O2 = 1.0f;
            if (r95Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            q85 q85Var = this.o4;
            hm.r(q85Var);
            q85Var.run();
            be2 be2Var = this.T2;
            la5 la5Var = this.J1;
            if (be2Var != null && !be2Var.k()) {
                la5Var.setVisibility(0);
            } else {
                la5Var.setVisibility(4);
            }
            boolean W = de2.W(this.S2);
            a8 a8Var = this.r3;
            if (W) {
                a8Var.setText(nd6.M0(2131743108, null));
            } else {
                a8Var.setText(nd6.M0(2131743015, null));
            }
        }
        float f2 = this.O2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (r53.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.P2 = 1.0f;
            f = 1.0f;
        } else {
            r53 r53Var = r53.f;
            this.P2 = r53Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * r53Var.getInterpolation(this.O2 / 0.6f);
            f = this.O2 / 0.6f;
        }
        E1(true);
        float f3 = 1.0f - f;
        r95Var.setAlpha(f3);
        this.N1.setAlpha(f);
        this.P1.setAlpha(f);
        ka5 ka5Var = this.O1;
        ka5Var.setAlpha(f);
        ka5Var.setScaleX(interpolation);
        ka5Var.setScaleY(interpolation);
        p95 p95Var = this.M1;
        p95Var.setScaleX(f3);
        p95Var.setScaleY(f3);
        p95Var.setAlpha(f3);
        this.L1.setAlpha(f3);
        this.b3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != r95Var.getVisibility()) {
            r95Var.setVisibility(i);
            p95Var.setVisibility(i);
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
        l95 l95Var = this.y1;
        l95Var.setAlpha(f);
        k95 k95Var = this.z1;
        k95Var.setAlpha(f);
        if (l95Var.getVisibility() != i) {
            l95Var.setVisibility(i);
            k95Var.setVisibility(i);
            if (i == 8) {
                i95 i95Var = this.A1;
                if (i95Var.isFocused()) {
                    i95Var.clearFocus();
                }
            }
        }
    }

    public final void L1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        npc npcVar = this.s1;
        if (npcVar != null && npcVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            l85 l85Var = this.o1;
            boolean z5 = false;
            if (sharedInstance == null) {
                npcVar.c(2131232441, -1, 0, 0.3f, true, nd6.M0(2131743057, null), false, z);
                if (!de2.t0(this.S2) && (!de2.N(this.S2) || !de2.w(3, this.S2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                eb5 eb5Var = (eb5) l85Var.c.get(npcVar);
                if (eb5Var != null) {
                    eb5Var.d.a(z4, z);
                    npcVar.setEnabled(z4);
                }
                npcVar.b(true, false);
                return;
            }
            eb5 eb5Var2 = (eb5) l85Var.c.get(npcVar);
            if (eb5Var2 != null) {
                eb5Var2.d.a(true, z);
                npcVar.setEnabled(true);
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
                npcVar.c(2131230917, -1, 0, 0.1f, true, nd6.M0(2131743123, null), false, z);
            } else if (z3) {
                npcVar.c(2131230925, -1, 0, 0.3f, true, nd6.M0(2131742859, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                npcVar.c(2131230920, -1, 0, 0.1f, true, nd6.M0(2131743121, null), false, z);
            } else {
                npcVar.c(2131230925, -1, 0, 0.1f, true, nd6.M0(2131742859, null), false, z);
            }
            npcVar.b(z3, z);
            Z0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231092;
            } else {
                i = 2131231174;
            }
            if (this.T1 != i) {
                this.T1 = i;
                hm.L3(this.U1, i);
            }
            npc npcVar2 = this.q1;
            if (npcVar2.getVisibility() == 0) {
                npcVar2.c(0, -1, 0, 1.0f, true, X0(Z0()), false, z);
                if (Z0() != 1) {
                    z5 = true;
                }
                npcVar2.b(z5, z);
            }
        }
    }

    public final void M0() {
        int i;
        x69 x69Var = this.D1;
        if (x69Var != null) {
            float f = this.w3.b.a * this.p5.e;
            x69Var.setAlpha(f);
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
            x69 x69Var2 = this.D1;
            if (!x69Var2.O0 && f == 1.0f) {
                x69Var2.O0 = true;
            }
        }
    }

    public final void M1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db5.M1(boolean, boolean):void");
    }

    public final void N0() {
        boolean z = v5;
        l85 l85Var = this.o1;
        if (z) {
            l85Var.setTranslationX(0.0f);
            l85Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fn0 fn0Var = this.o5;
        if (z2) {
            l85Var.setTranslationX(fn0Var.e * hm.L(94.0f));
            l85Var.setTranslationY(0.0f);
            return;
        }
        l85Var.setTranslationX(0.0f);
        l85Var.setTranslationY(fn0Var.e * hm.L(94.0f));
    }

    public final void N1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat N0;
        TLRPC.User user;
        w95 w95Var = this.H1;
        if (w95Var != null && this.T2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.T2.P.m(); i2++) {
                long j = this.T2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.P.f(j);
                if (!groupCallParticipant.self) {
                    y85 y85Var = this.T3;
                    y85Var.getClass();
                    if (y85Var.x.get(s67.B1(groupCallParticipant.peer)) <= 0 && this.r4.get(j, 0) != 1) {
                        long B1 = s67.B1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = ye7.t1(i4).Y1(Long.valueOf(B1));
                                N0 = null;
                            } else {
                                N0 = ye7.t1(i4).N0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || N0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(nec.k(user, true), new bbc(hm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(N0.title, new bbc(hm.o()), 0);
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
                String J0 = nd6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                w95Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            yoa subtitleTextView = w95Var.getSubtitleTextView();
            if (j1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(nd6.G(this.T2.b.participants_count + ((!this.I1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.m4) {
                this.m4 = z;
                w95Var.invalidate();
                float f3 = 0.0f;
                w95Var.getSubtitleTextView().setPivotX(0.0f);
                w95Var.getSubtitleTextView().setPivotY(w95Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = w95Var.getSubtitleTextView().animate();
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
                hm.R3(w95Var.getAdditionalSubtitleTextView(), this.m4);
            }
        }
    }

    public final void O0() {
        boolean z = v5;
        u85 u85Var = this.e4;
        if (z) {
            u85Var.setTranslationX(0.0f);
            u85Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fn0 fn0Var = this.o5;
        if (z2) {
            u85Var.setTranslationX(fn0Var.e * hm.L(94.0f));
            u85Var.setTranslationY(0.0f);
            return;
        }
        u85Var.setTranslationX(0.0f);
        u85Var.setTranslationY(fn0Var.e * hm.L(94.0f));
    }

    public final void O1(boolean z) {
        be2 be2Var = this.T2;
        p85 p85Var = this.X2;
        if (be2Var == null) {
            if (de2.W(this.S2)) {
                p85Var.b(nd6.M0(2131743082, null), z);
                return;
            } else {
                p85Var.b(nd6.M0(2131742961, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(be2Var.b.title);
        w95 w95Var = this.H1;
        if (!isEmpty) {
            if (!this.T2.b.title.equals(w95Var.getTitle())) {
                be2 be2Var2 = this.T2;
                w95 w95Var2 = this.H1;
                if (z) {
                    w95Var2.O(be2Var2.b.title, true, 180L, null);
                    w95Var.getTitleTextView().setOnClickListener(new p75(this, (byte) 7));
                } else {
                    w95Var2.setTitle(be2Var2.b.title);
                }
                p85Var.b(this.T2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.S2;
            if (chat != null && !chat.title.equals(w95Var.getTitle())) {
                TLRPC.Chat chat2 = this.S2;
                w95 w95Var3 = this.H1;
                if (z) {
                    w95Var3.O(chat2.title, true, 180L, null);
                    w95Var.getTitleTextView().setOnClickListener(new p75(this, (byte) 8));
                } else {
                    w95Var3.setTitle(chat2.title);
                }
                if (de2.W(this.S2)) {
                    if (j1()) {
                        p85Var.b(this.S2.title, z);
                    } else {
                        p85Var.b(nd6.M0(2131743067, null), z);
                    }
                } else {
                    p85Var.b(nd6.M0(2131742926, null), z);
                }
            } else if (this.S2 == null) {
                w95Var.setTitle(nd6.M0(2131751756, null));
                p85Var.b(nd6.M0(2131751756, null), z);
            }
        }
        yoa titleTextView = w95Var.getTitleTextView();
        if (this.T2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new ab5(titleTextView));
                TextView textView = p85Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ab5(textView), (Drawable) null);
                TextView nextTextView = p85Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ab5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            p85Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            p85Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void P0() {
        float L;
        int i;
        float f = this.q5.f;
        d6d d6dVar = this.w3;
        float f2 = -((d6dVar.d() - this.b.getPaddingBottom()) + f + (hm.L(68.0f) * this.p5.e) + hm.L(10.0f));
        if (v5) {
            L = (1.0f - this.r5.e) * hm.L(-91.0f);
        } else if (u5) {
            L = 0.0f;
        } else {
            L = ((this.o5.e * hm.L(94.0f)) - (hm.L(104.0f) * this.T3.c)) - hm.L(91.0f);
        }
        float R1 = hm.R1(L, f2, d6dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.s2) + R1) - this.t0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - hm.L(250.0f));
        va6 va6Var = this.k3;
        if (va6Var != null) {
            i = va6Var.getContentHeight();
            va6Var.setTranslationY(R1);
        } else {
            i = 0;
        }
        float f3 = i;
        xb5 xb5Var = this.V1;
        xb5Var.setTranslationY(R1 - f3);
        xb5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void P1() {
        float f;
        z21 z21Var;
        boolean z;
        if (this.F != null) {
            int L = hm.L(74.0f);
            float f2 = this.s2 - L;
            if (this.t0 + f2 < a.getCurrentActionBarHeight()) {
                int L2 = (L - this.t0) - hm.L(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.t0) / L2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - L2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.F;
            w95 w95Var = this.H1;
            frameLayout.setTranslationY(hm.R1(((-frameLayout.getTop()) - this.F.getHeight()) + paddingTop + hm.L(10.0f), w95Var.getY() + (-this.F.getTop()) + w95Var.getHeight(), f));
            v31 v31Var = v31.x;
            if (v31Var != null && (z21Var = v31Var.e) != null && z21Var.getParent() != null && z21Var.getParent().getParent() == this.F) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                z21Var.setTop(z);
            }
        }
    }

    public final void Q0() {
        if (this.D1 != null) {
            this.D1.setTranslationY((-this.w3.d()) + this.b.getPaddingBottom() + ((-this.p5.e) * hm.L(64.0f)));
        }
    }

    public final void R0() {
        boolean z;
        float f = this.p5.e;
        float R1 = hm.R1(0.25f, 1.0f, f);
        ImageView imageView = this.C1;
        imageView.setScaleX(R1);
        imageView.setScaleY(hm.R1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float R12 = hm.R1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.B1;
        imageView2.setScaleX(R12);
        imageView2.setScaleY(hm.R1(0.25f, 1.0f, f2));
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
        ec5 ec5Var = this.O4;
        if (ec5Var != null) {
            ec5Var.a.setRoundCorners(hm.L(8.0f));
            ec5 ec5Var2 = this.O4;
            ec5Var2.h = false;
            ec5Var2.j(false);
            this.O4.invalidate();
            this.T3.invalidate();
        }
        td5 td5Var = this.M4;
        if (td5Var != null && !this.Q4 && td5Var.getParent() != null) {
            this.b.removeView(this.M4);
        }
        td5 td5Var2 = this.M4;
        if (td5Var2 != null) {
            td5Var2.setProgressToAvatarPreview(0.0f);
            this.M4.setAboutVisible(false);
            this.M4.getAvatarImageView().setAlpha(1.0f);
        }
        ib5 ib5Var = this.P4;
        if (ib5Var != null) {
            ib5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = brb.Bh;
            iArr[0] = brb.w0(null, i2, false);
            iArr[1] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.Ch, false), brb.w0(null, brb.qh, false));
            iArr[2] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = brb.w0(null, brb.Ah, false);
            iArr[1] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.ph, false), brb.w0(null, brb.qh, false));
            iArr[2] = brb.w0(null, brb.oh, false);
        } else if (i == 1) {
            iArr[0] = brb.w0(null, brb.xh, false);
            iArr[1] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.sh, false), brb.w0(null, brb.th, false));
            iArr[2] = brb.w0(null, brb.rh, false);
        } else if (i1(i)) {
            iArr[0] = brb.w0(null, brb.bi, false);
            iArr[1] = brb.w0(null, brb.ci, false);
            iArr[2] = brb.w0(null, brb.di, false);
        } else {
            int i3 = brb.Bh;
            iArr[0] = brb.w0(null, i3, false);
            iArr[1] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.Dh, false), brb.w0(null, brb.Eh, false));
            iArr[2] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, i3, false));
        }
        if (i1(i)) {
            iArr[3] = co2.f(0.5f, brb.w0(null, brb.Zh, false), brb.w0(null, brb.bi, false));
        } else if (i == 1) {
            iArr[3] = co2.f(0.75f, brb.w0(null, brb.sh, false), co2.f(0.5f, brb.w0(null, brb.wh, false), brb.w0(null, brb.yh, false)));
        } else {
            iArr[3] = co2.f(0.5f, brb.w0(null, brb.Ah, false), brb.w0(null, brb.zh, false));
        }
    }

    public final void W0(ce2 ce2Var) {
        ce2 ce2Var2;
        if (ce2Var == null) {
            this.b2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            y85 y85Var = this.T3;
            if (y85Var.r != null) {
                return;
            }
            boolean z = v5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.i4;
            la5 la5Var = this.J1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    la5Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                    this.i4 = null;
                }
                ArrayList arrayList = new ArrayList();
                md5 md5Var = this.g4;
                ArrayList arrayList2 = this.R3;
                ArrayList arrayList3 = this.S3;
                if (ce2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        ec5 ec5Var = (ec5) arrayList3.get(i2);
                        kb5 kb5Var = ec5Var.c;
                        if (kb5Var != null) {
                            kb5Var.setRenderer(null);
                            ib5 ib5Var = ec5Var.d;
                            if (ib5Var != null) {
                                ib5Var.setRenderer(null);
                            }
                            kb5 kb5Var2 = ec5Var.e;
                            if (kb5Var2 != null) {
                                kb5Var2.setRenderer(null);
                            }
                            arrayList.add(ec5Var.x);
                            ec5Var.b(false);
                            ec5Var.animate().alpha(0.0f).setListener(new v95(this, ec5Var, (byte) 0));
                        }
                    }
                    this.F4 = false;
                    md5Var.H(this.f4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        ec5 ec5Var2 = (ec5) arrayList3.get(i3);
                        if (ec5Var2.e != null && ((ce2Var2 = ec5Var2.x) == null || !ce2Var2.equals(ce2Var))) {
                            arrayList.add(ec5Var2.x);
                            ec5Var2.b(false);
                            ib5 ib5Var2 = ec5Var2.d;
                            if (ib5Var2 != null) {
                                ib5Var2.setRenderer(null);
                            }
                            kb5 kb5Var3 = ec5Var2.c;
                            if (kb5Var3 != null) {
                                kb5Var3.setRenderer(null);
                            }
                            ec5Var2.animate().alpha(0.0f).setListener(new v95(this, ec5Var2, (byte) 1));
                        }
                    }
                    this.F4 = true;
                    md5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        hm.c3(new vf4(this, arrayList, (byte) 21));
                    }
                }
                ViewTreeObserver viewTreeObserver = la5Var.getViewTreeObserver();
                gq1 gq1Var = new gq1(this, ce2Var, !y85Var.b);
                this.i4 = gq1Var;
                viewTreeObserver.addOnPreDrawListener(gq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                la5Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            if (ce2Var != null) {
                u85 u85Var = this.e4;
                if (u85Var.getVisibility() != 0) {
                    u85Var.setVisibility(0);
                    jb5 jb5Var = this.h4;
                    jb5Var.G(u85Var, false);
                    this.l2 = true;
                    if (!y85Var.b) {
                        ArrayList arrayList4 = jb5Var.e;
                        v66 v66Var = (v66) u85Var.getLayoutManager();
                        if (v66Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((ce2) arrayList4.get(i)).equals(ce2Var)) {
                                    v66Var.g1(i, hm.L(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = la5Var.getViewTreeObserver();
                    z zVar = new z(this, ce2Var, (byte) 3);
                    this.i4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                y85Var.h(ce2Var);
                hm.V3(u85Var);
            } else if (la5Var.getVisibility() != 0) {
                la5Var.setVisibility(0);
                E0(false);
                this.l2 = true;
                ViewTreeObserver viewTreeObserver3 = la5Var.getViewTreeObserver();
                aa5 aa5Var = new aa5(this, (byte) 0);
                this.i4 = aa5Var;
                viewTreeObserver3.addOnPreDrawListener(aa5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = la5Var.getViewTreeObserver();
                aa5 aa5Var2 = new aa5(this, (byte) 1);
                this.i4 = aa5Var2;
                viewTreeObserver4.addOnPreDrawListener(aa5Var2);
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
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(a1()));
        if (N0 != null && !de2.t0(N0)) {
            TLRPC.ChatFull O0 = ye7.t1(i2).O0(a1());
            String K = de2.K(this.S2, false);
            if (!TextUtils.isEmpty(K)) {
                str = ow6.o(ye7.t1(i2).N2, "/", K, new StringBuilder());
            } else if (O0 != null && (tL_chatInviteExported = O0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = ye7.m1(this.S2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new wj1(this, O0, z, (byte) 4));
                return;
            }
            p1(null, str, true, z);
        } else if (this.T2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                be2 be2Var = this.T2;
                exportgroupcallinvite.call = be2Var.h(be2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new x75(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView d1() {
        if (!v5) {
            y85 y85Var = this.T3;
            if (y85Var.b) {
                return y85Var.getUndoView();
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
        ce2 ce2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = op7.v2;
        la5 la5Var = this.J1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            be2 be2Var = this.T2;
            if (be2Var != null && be2Var.b.id == l.longValue()) {
                be2 be2Var2 = this.T2;
                if (be2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.m2 > 0L ? 1 : (this.m2 == 0L ? 0 : -1));
                k5 k5Var = this.n1;
                if (i9 == 0 && (((b2 = this.z3) == 7 || b2 == 5 || b2 == 6) && !be2Var2.k())) {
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
                        fd4.g(th, true);
                    }
                    this.m2 = SystemClock.elapsedRealtime();
                    hm.d3(new r75(this, (byte) 3), 3000L);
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
                int childCount = la5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = la5Var.getChildAt(i10);
                    if (childAt instanceof td5) {
                        ((td5) childAt).a(true, false);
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
                                ArrayList arrayList = ye7.t1(k5Var.a).y;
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
                            if (fh3.D(longValue)) {
                                TLRPC.User Y1 = ye7.t1(k5Var.a).Y1(l2);
                                if (Y1 != null) {
                                    if (this.T2.b.participants_count < 250 || nec.y(Y1) || Y1.verified || i8 != 0) {
                                        d1().k(0L, 44, Y1, this.S2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat N0 = ye7.t1(k5Var.a).N0(Long.valueOf(-longValue));
                            if (N0 != null) {
                                if (this.T2.b.participants_count < 250 || !de2.r0(N0) || N0.verified || i8 != 0) {
                                    d1().k(0L, 44, N0, this.S2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == op7.x2) {
            y85 y85Var = this.T3;
            if (y85Var.b && this.T2 != null) {
                boolean c = y85Var.c();
                be2 be2Var3 = this.T2;
                if (be2Var3 != null && y85Var.b && (ce2Var = y85Var.e) != null && be2Var3.d.f(s67.B1(ce2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    ce2 ce2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.j2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        ce2 ce2Var3 = (ce2) arrayList2.get(i8);
                        if (this.T2.P.g(s67.B1(ce2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = ce2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && y85Var.d != s67.B1(groupCallParticipant3.peer)) {
                                ce2Var2 = ce2Var3;
                            }
                        }
                        i8++;
                    }
                    if (ce2Var2 != null) {
                        W0(ce2Var2);
                    }
                }
            }
            y85Var.setVisibleParticipant(true);
            N1();
        } else if (i == op7.Q4) {
            x1(((Float) objArr[0]).floatValue());
        } else if (i == op7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (de2.W(this.S2)) {
                        M0 = nd6.M0(2131743072, null);
                    } else {
                        M0 = nd6.M0(2131742939, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = b10.k(new StringBuilder(nd6.M0(2131751038, null)), "\n", str);
                } else if (de2.W(this.S2)) {
                    M0 = nd6.M0(2131743098, null);
                } else {
                    M0 = nd6.M0(2131742990, null);
                }
                AlertDialog$Builder K = jk.K(getContext(), nd6.M0(2131742926, null), M0);
                K.i(new w75(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        } else if (i == op7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == a1()) {
                F1();
                M1(isShowing(), false);
            }
            long B1 = s67.B1(this.u2);
            be2 be2Var4 = this.T2;
            if (be2Var4 != null && chatFull.id == (-B1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) be2Var4.d.f(B1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                E0(true);
                hm.V3(la5Var);
                if (this.u4 != null) {
                    while (i8 < this.u4.getChildCount()) {
                        View childAt2 = this.u4.getChildAt(i8);
                        if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            a8 a8Var = (a8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743126;
                            } else {
                                i5 = 2131743036;
                            }
                            String M02 = nd6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232049;
                            } else {
                                i6 = 2131232191;
                            }
                            a8Var.j(M02, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == op7.u1) {
            if (((Long) objArr[0]).longValue() == a1()) {
                F1();
                M1(isShowing(), false);
            }
        } else if (i == op7.A2) {
            int childCount2 = la5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                xa9 H = la5Var.H(la5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof td5) {
                        td5 td5Var = (td5) view;
                        if (td5Var.getParticipant() != null) {
                            td5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == op7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = s67.B1(this.u2);
            if (this.T2 != null && B12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(B12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                E0(true);
                hm.V3(la5Var);
                if (this.u4 != null) {
                    while (i8 < this.u4.getChildCount()) {
                        View childAt3 = this.u4.getChildAt(i8);
                        if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            a8 a8Var2 = (a8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743127;
                            } else {
                                i3 = 2131743037;
                            }
                            String M03 = nd6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232049;
                            } else {
                                i4 = 2131232191;
                            }
                            a8Var2.j(M03, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == op7.j0) {
            E0(true);
            hm.V3(la5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = ye7.t5;
            if ((intValue & 16) != 0) {
                E0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            hm.V3(la5Var);
        } else if (i == op7.y2) {
            u95 u95Var = this.t2;
            if (u95Var != null) {
                u95Var.a(true, true);
            }
            F1();
        } else if (i == op7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            ra5 ra5Var = this.i2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            ra5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.b2;
        launchActivity.a1.remove(this.n4);
        this.b2.setRequestedOrientation(-1);
        t5 = false;
        lf5 lf5Var = this.y3;
        if (lf5Var != null) {
            lf5Var.dismiss();
        }
        this.l2 = true;
        op7.e().k(op7.E2, new Object[0]);
        k5 k5Var = this.n1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        op7.f(i).n(this, op7.M0);
        op7.f(i2).n(this, op7.v2);
        op7.f(i2).n(this, op7.T);
        op7.f(i2).n(this, op7.u1);
        op7.f(i2).n(this, op7.A2);
        op7.f(i2).n(this, op7.E0);
        op7.f(i2).n(this, op7.j0);
        op7.f(i2).n(this, 2);
        op7.f(i2).n(this, op7.y2);
        op7.f(i2).n(this, op7.x2);
        op7.f(i2).n(this, op7.T3);
        op7.e().n(this, op7.Q4);
        op7.e().n(this, op7.C2);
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
            be2 be2Var = this.T2;
            if (be2Var == null) {
                be2 be2Var2 = sharedInstance.groupCall;
                this.T2 = be2Var2;
                this.h4.c = be2Var2;
                this.T3.setGroupCall(be2Var2);
                be2Var = this.T2;
                this.g4.c = be2Var;
            }
            xb5 xb5Var = this.V1;
            if (xb5Var != null) {
                xb5Var.F0(this.n1.a, be2Var.h(false));
            }
            this.H1.setTitleRightMargin(hm.L(48.0f) << 1);
            ArrayList arrayList = this.T2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            ka5 ka5Var = this.O1;
            if (ka5Var != null && ka5Var.getVisibility() == 0) {
                this.t1.c(2131230919, -1, brb.w0(null, brb.uh, false), 0.3f, false, nd6.M0(2131742984, null), false, true);
                L1(true);
                if (de2.W(this.S2)) {
                    i = 2131743101;
                } else {
                    i = 2131743000;
                }
                this.r3.setText(nd6.M0(i, null));
                la5 la5Var = this.J1;
                la5Var.setVisibility(0);
                r7 r7Var = this.c3;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(la5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(la5Var, View.TRANSLATION_Y, hm.L(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ka5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ka5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ka5Var, property, 0.0f);
                yoa yoaVar = this.N1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(yoaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(yoaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(yoaVar, property, 0.0f);
                yoa yoaVar2 = this.P1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(yoaVar2, property2, 0.0f), ObjectAnimator.ofFloat(yoaVar2, property3, 0.0f), ObjectAnimator.ofFloat(yoaVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(r53.g);
                animatorSet.addListener(new ba5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void f1(long j, boolean z) {
        if (this.T2 != null) {
            k5 k5Var = this.n1;
            TLRPC.User Y1 = ye7.t1(k5Var.a).Y1(Long.valueOf(j));
            if (Y1 != null) {
                ie[] ieVarArr = {new ie(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                be2 be2Var = this.T2;
                invitetogroupcall.call = be2Var.h(be2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = Y1.id;
                tL_inputUser.access_hash = Y1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new c85(this, j, ieVarArr, Y1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    hm.d3(new d85(this, ieVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean g1() {
        float f;
        int L = hm.L(74.0f);
        float f2 = this.s2 - L;
        if (this.t0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.t0) / ((L - this.t0) - hm.L(14.0f)));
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
        be2 be2Var = this.T2;
        if (be2Var != null && be2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean k0() {
        t5 = true;
        op7.e().k(op7.E2, new Object[0]);
        mc5.k(getContext());
        return false;
    }

    public final void k1(LaunchActivity launchActivity, be2 be2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ae2 ae2Var;
        if (view instanceof kb5) {
            W0(((kb5) view).getParticipant());
        } else if (view instanceof td5) {
            B1((td5) view);
        } else {
            boolean z2 = view instanceof lb5;
            Collection collection = null;
            ya5 ya5Var = this.I1;
            if (z2) {
                lb5 lb5Var = (lb5) view;
                if (lb5Var.getUser() != null) {
                    if (h1()) {
                        int i2 = i - ya5Var.n;
                        if (i2 >= 0 && i2 < this.T2.m.size()) {
                            l = (Long) this.T2.m.get(i - ya5Var.n);
                        } else {
                            int i3 = i - ya5Var.s;
                            if (i3 >= 0 && i3 < this.T2.l.size()) {
                                l = (Long) this.T2.l.get(i - ya5Var.s);
                            } else {
                                int i4 = i - ya5Var.f;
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
                                if (z && (ae2Var = (ae2) this.T2.k.get(l)) != null) {
                                    bw5 G = bw5.G(this.c, this.J0, lb5Var);
                                    G.k(2131232135, nd6.M0(2131749182, null), new Runnable(this) {
                                        public final db5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ae2 ae2Var2 = ae2Var;
                                            final db5 db5Var = this.b;
                                            db5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ae2Var2.a;
                                                    ConnectionsManager.getInstance(db5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            db5 db5Var2 = db5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        db5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        db5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    be2 be2Var2 = db5Var.T2;
                                                    if (be2Var2 != null) {
                                                        ae2Var2.b = false;
                                                        be2Var2.k.put(l2, ae2Var2);
                                                        db5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ae2Var2.a;
                                                    ConnectionsManager.getInstance(db5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            db5 db5Var2 = db5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        db5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        db5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ae2Var2.a));
                                                    ye7.t1(db5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    be2 be2Var3 = db5Var.T2;
                                                    if (be2Var3 != null) {
                                                        be2Var3.j.remove(l2);
                                                        db5Var.T2.n.remove(l2);
                                                        db5Var.T2.k.remove(l2);
                                                        db5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ae2Var.a());
                                    G.b(2131232334, nd6.M0(2131749193, null), new Runnable(this) {
                                        public final db5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ae2 ae2Var2 = ae2Var;
                                            final db5 db5Var = this.b;
                                            db5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ae2Var2.a;
                                                    ConnectionsManager.getInstance(db5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            db5 db5Var2 = db5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        db5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        db5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    be2 be2Var2 = db5Var.T2;
                                                    if (be2Var2 != null) {
                                                        ae2Var2.b = false;
                                                        be2Var2.k.put(l2, ae2Var2);
                                                        db5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ae2Var2.a;
                                                    ConnectionsManager.getInstance(db5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            db5 db5Var2 = db5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        db5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        db5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ae2Var2.a));
                                                    ye7.t1(db5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    be2 be2Var3 = db5Var.T2;
                                                    if (be2Var3 != null) {
                                                        be2Var3.j.remove(l2);
                                                        db5Var.T2.n.remove(l2);
                                                        db5Var.T2.k.remove(l2);
                                                        db5Var.E0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    G.X(brb.c0(hm.L(8.0f), hm.L(8.0f), this.w2.getColor()));
                                    G.s = (short) 96;
                                    G.a0();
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
                    bundle.putLong("user_id", lb5Var.getUser().id);
                    if (lb5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.b2.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == ya5Var.x) {
                if (de2.T(this.S2) && (chat = this.S2) != null && !chat.megagroup && de2.t0(chat)) {
                    b1(false);
                    return;
                }
                k5 k5Var = this.n1;
                TLRPC.ChatFull O0 = ye7.t1(k5Var.a).O0(a1());
                if (O0 != null) {
                    this.q2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.S2;
                    be2 be2Var2 = this.T2;
                    lf5 lf5Var = new lf5(context, i5, chat2, O0, be2Var2.d, be2Var2.n);
                    this.y3 = lf5Var;
                    lf5Var.setOnDismissListener(new w75(this, (byte) 3));
                    lf5 lf5Var2 = this.y3;
                    lf5Var2.a2 = new h85(this);
                    lf5Var2.show();
                }
            } else if (i == ya5Var.y) {
                be2 be2Var3 = this.T2;
                if (be2Var3 != null && be2Var3.b != null) {
                    uec uecVar = new uec(launchActivity, this.a, new e73());
                    be2 be2Var4 = this.T2;
                    if (be2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(be2Var4.e).map(new x00((byte) 8)).collect(Collectors.toSet());
                    }
                    uecVar.s2.addAll(collection);
                    uecVar.g1(false, true);
                    uecVar.r2 = new r75(this, (byte) 9);
                    uecVar.g1(false, true);
                    uecVar.t2 = new wf2(this, be2Var, (byte) 27);
                    uecVar.show();
                }
            } else if (i == ya5Var.E) {
                q1();
            }
        }
    }

    public final void l1(my0 my0Var, ie ieVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.q2) {
            e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
            if (eVar instanceof zv1) {
                boolean fa = ((zv1) eVar).fa();
                this.q2 = true;
                this.r2 = true;
                lh lhVar = new lh(my0Var, editTextBoldCursor, z, ieVar, (byte) 19);
                if (fa) {
                    j = 200;
                } else {
                    j = 0;
                }
                hm.d3(lhVar, j);
                return;
            }
            this.q2 = true;
            this.r2 = true;
            if (my0Var != null) {
                my0Var.w0(true);
            } else if (ieVar != null) {
                ieVar.k(true);
            }
            if (z) {
                hm.d3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void n1() {
        w5 = true;
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ec5) arrayList.get(i)).j(false);
        }
        ja5 ja5Var = this.E1;
        uyc uycVar = ja5Var.w;
        if (uycVar != null) {
            uycVar.b(false);
        }
        ja5Var.G = true;
        this.A1.r();
    }

    public final void o1() {
        w5 = false;
        this.I1.f();
        u85 u85Var = this.e4;
        if (u85Var.getVisibility() == 0) {
            this.h4.G(u85Var, false);
        }
        if (v5) {
            this.g4.I(this.f4, false);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ec5) arrayList.get(i)).j(true);
        }
        ja5 ja5Var = this.E1;
        uyc uycVar = ja5Var.w;
        if (uycVar != null) {
            uycVar.b(true);
        }
        ja5Var.G = false;
        this.A1.s();
    }

    @Override
    public final void onAudioSettingsChanged() {
        L1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            x1(0.0f);
        }
        la5 la5Var = this.J1;
        if (la5Var.getVisibility() == 0) {
            hm.V3(la5Var);
        }
        u85 u85Var = this.e4;
        if (u85Var.getVisibility() == 0) {
            hm.V3(u85Var);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ec5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        u95 u95Var = this.t2;
        if (u95Var != null) {
            u95Var.a(false, false);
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
            ((ec5) arrayList.get(i)).j(true);
        }
        u95 u95Var = this.t2;
        if (u95Var != null && VoIPService.getSharedInstance() != null) {
            u95Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db5.p1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            RadialProgressView radialProgressView = this.X1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(brb.w0(null, brb.Fh, false));
            }
            r7 r7Var = this.b3;
            if (r7Var != null) {
                int i = brb.Yg;
                r7Var.O(brb.w0(null, i, false), false);
                r7Var.O(brb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(brb.w0(null, brb.Vg, false));
            }
            int w0 = brb.w0(null, brb.Yg, false);
            A1(this.s3, w0);
            A1(this.t3, w0);
            A1(this.g3, w0);
            A1(this.h3, w0);
            A1(this.i3, w0);
            A1(this.r3, brb.w0(null, brb.mh, false));
            A1(this.e3, w0);
            A1(this.f3, w0);
            A1(this.m3, w0);
            A1(this.n3, w0);
            A1(this.o3, w0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void q1() {
        be2 be2Var = this.T2;
        if (be2Var != null && be2Var.b != null) {
            ie ieVar = new ie(3, null, getContext());
            ieVar.q(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.T2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new fo0(this, ieVar, exportgroupcallinvite, (byte) 29));
        }
    }

    public final void s1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
        TLObject N0;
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
        String M0;
        int i15;
        ?? r23;
        FrameLayout frameLayout;
        String M02;
        int i16;
        int i17;
        int i18;
        int L;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i19 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            k5 k5Var = this.n1;
            if (i19 > 0) {
                N0 = ye7.t1(k5Var.a).Y1(Long.valueOf(j));
            } else {
                N0 = ye7.t1(k5Var.a).N0(Long.valueOf(-j));
            }
            TLObject tLObject = N0;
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
                    this.b2.t0(new zv1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.b2.N0(this.a);
                    e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
                    if ((eVar instanceof zv1) && ((zv1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.b2.t0(new zv1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    I1(2, true);
                } else if (i == 9) {
                    up5 up5Var = this.a4;
                    if (up5Var == null || !up5Var.g()) {
                        TLRPC.User f = aec.h(k5Var.a).f();
                        up5 up5Var2 = new up5(0, true, true);
                        this.a4 = up5Var2;
                        up5Var2.I = true;
                        up5Var2.S = true;
                        up5Var2.H = true;
                        up5Var2.K = true;
                        up5Var2.T = true;
                        up5Var2.a = this.b2.N().getLastFragment();
                        up5 up5Var3 = this.a4;
                        oa5 oa5Var = new oa5(this, j);
                        this.b4 = oa5Var;
                        up5Var3.b = oa5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        up5Var3.n(z, new r75(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = jk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M0 = nd6.M0(2131743388, null);
                    } else {
                        M0 = nd6.M0(2131751392, null);
                    }
                    String str7 = M0;
                    final ie ieVar = alertDialog$Builder.a;
                    ieVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131743016;
                    } else {
                        i15 = 2131751395;
                    }
                    ieVar.U = nd6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (ye7.t1(i20).O0(j2) == null) {
                            ye7.t1(i20).f3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = brb.Yg;
                    asb.X(editText2, i21, null);
                    if (i19 > 0) {
                        M02 = nd6.M0(2131743388, null);
                    } else {
                        M02 = nd6.M0(2131751392, null);
                    }
                    editText2.setHint(M02);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(brb.T(context));
                    editText2.setMaxLines(4);
                    editText2.setRawInputType(147457);
                    editText2.setImeOptions(6);
                    if (i19 > 0) {
                        i16 = 70;
                    } else {
                        i16 = 255;
                    }
                    wi wiVar = new wi(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r23] = wiVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(brb.w0(null, brb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (nd6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, dve.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (nd6.a0) {
                        i18 = hm.L(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int L2 = hm.L(8.0f);
                    if (nd6.a0) {
                        L = 0;
                    } else {
                        L = hm.L(24.0f);
                    }
                    editText2.setPadding(i18, L2, L, hm.L(8.0f));
                    editText2.addTextChangedListener(new xi(i16, numberTextView));
                    hm.T3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final lg lgVar = new lg(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(nd6.M0(2131745642, null), lgVar);
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    ieVar.O = new xf(editText2, (byte) 1);
                    frameLayout3.addView(editText2, dve.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    hm.E3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                ie ieVar2 = ieVar;
                                if (ieVar2.isShowing()) {
                                    lgVar.v(ieVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    ieVar.j(brb.w0(null, brb.lh, false));
                    ieVar.show();
                    ieVar.o(brb.w0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = jk.a;
                    if (fh3.D(j)) {
                        TLRPC.User Y1 = ye7.t1(i22).Y1(Long.valueOf(j));
                        str3 = Y1.first_name;
                        str4 = Y1.last_name;
                    } else {
                        str3 = ye7.t1(i22).N0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131743035;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131743034;
                    }
                    String M03 = nd6.M0(i10, r15);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = M03;
                    LinearLayout j3 = mk9.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = brb.Yg;
                    asb.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (nd6.a0) {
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
                        i13 = 2131750622;
                        str5 = null;
                    } else {
                        str5 = null;
                        i13 = 2131743033;
                    }
                    editText3.setHint(nd6.M0(i13, str5));
                    editText3.setBackground(brb.T(context2));
                    editText3.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        asb.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (nd6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(nd6.M0(2131748754, null));
                        editText.setBackground(brb.T(context2));
                        editText.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
                    } else {
                        editText = null;
                    }
                    hm.E3(editText3);
                    j3.addView(editText3, dve.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, dve.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(j3);
                    EditText editText4 = editText;
                    gg ggVar = new gg(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(nd6.M0(2131745642, null), ggVar);
                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                    ieVar2.O = new hg(editText3, editText4, (byte) 0);
                    ieVar2.j(brb.w0(null, brb.lh, false));
                    ieVar2.show();
                    ieVar2.o(brb.w0(null, i23, false));
                    ig igVar = new ig(ieVar2, ggVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(igVar);
                    } else {
                        editText3.setOnEditorActionListener(igVar);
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
                    sharedInstance.setParticipantVolume(groupCallParticipant, de2.H(groupCallParticipant));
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
                int i24 = brb.gh;
                ie ieVar3 = alertDialog$Builder3.a;
                ieVar3.J = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = brb.Yg;
                asb.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (nd6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                rc0 rc0Var = new rc0((wqb) null);
                rc0Var.s(hm.L(12.0f));
                df0 df0Var = new df0(getContext());
                df0Var.setRoundRadius(hm.L(20.0f));
                if (nd6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(df0Var, dve.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                rc0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    df0Var.g(user, rc0Var);
                    str = nec.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    df0Var.g(chat, rc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                te4.w(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (nd6.a0) {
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
                        textView3.setText(nd6.M0(2131743041, null));
                        mk9.r(null, null, 2131743042, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(nd6.M0(2131742965, null));
                        if (de2.W(this.S2)) {
                            mk9.r(null, null, 2131743084, new Object[]{str, str2}, textView2);
                        } else {
                            mk9.r(null, null, 2131742966, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(nd6.M0(2131743022, null));
                    mk9.r(null, null, 2131743023, new Object[]{str, str2}, textView2);
                }
                boolean z3 = nd6.a0;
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
                frameLayout4.addView(textView3, dve.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (nd6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, dve.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(nd6.M0(2131742931, null), new z44(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(nd6.M0(2131743024, null), new qt0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(nd6.M0(2131752538, r12), r12);
                ieVar3.j(brb.w0(r12, brb.lh, false));
                ieVar3.show();
                if (i == 2 && (textView = (TextView) ieVar3.c(-1)) != null) {
                    asb.X(textView, brb.mh, r12);
                }
            }
        }
    }

    @Override
    public final void show() {
        super.show();
        H1();
    }

    public final void t1(boolean r18, defpackage.td5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db5.t1(boolean, td5):void");
    }

    public final void u1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.A1.setText("");
        be2 be2Var = this.T2;
        if (be2Var != null && be2Var.b != null && (h = be2Var.h(be2Var.a)) != null) {
            be2 be2Var2 = this.T2;
            long j2 = be2Var2.b.id;
            TLRPC.Peer peer = be2Var2.J;
            if (peer != null) {
                j = fh3.n(peer);
            } else {
                j = aec.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void v1(float f) {
        float f2;
        int i;
        int i2;
        this.N3 = f;
        y85 y85Var = this.T3;
        if (y85Var == null) {
            f2 = 0.0f;
        } else {
            f2 = y85Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = brb.ah;
        int w0 = brb.w0(null, i3, false);
        int i4 = brb.Xg;
        int R0 = hm.R0(f, 1.0f, w0, brb.w0(null, i4, false));
        this.O3 = R0;
        this.G1.setBackgroundColor(R0);
        this.b3.I(-14472653);
        this.Y1.setColorFilter(new PorterDuffColorFilter(this.O3, PorterDuff.Mode.MULTIPLY));
        this.H0 = hm.R0(max, 1.0f, brb.w0(null, i3, false), brb.w0(null, i4, false));
        int R02 = hm.R0(f, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, brb.kh, false));
        ra5 ra5Var = this.i2;
        if (ra5Var != null) {
            ra5Var.j = R02;
            tb tbVar = ra5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.w2.setColor(R02);
        this.x1.setColor(R02);
        this.y1.invalidate();
        la5 la5Var = this.J1;
        la5Var.setGlowColor(R02);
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
        int R03 = hm.R0(f, 1.0f, brb.w0(null, brb.uh, false), brb.w0(null, brb.vh, false));
        this.t1.a(R03, R03);
        int R04 = hm.R0(f, 1.0f, brb.w0(null, brb.ch, false), brb.w0(null, brb.fh, false));
        int R05 = hm.R0(f, 1.0f, brb.w0(null, brb.dh, false), brb.w0(null, brb.ih, false));
        int v0 = brb.v0(brb.Fi, this.J0);
        int childCount = la5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = la5Var.getChildAt(i6);
            if (childAt instanceof nd5) {
                nd5 nd5Var = (nd5) childAt;
                if (h1()) {
                    nd5Var.a(v0, v0);
                } else {
                    nd5Var.a(R05, R04);
                }
            } else {
                boolean z = childAt instanceof td5;
                w95 w95Var = this.H1;
                if (z) {
                    td5 td5Var = (td5) childAt;
                    if (w95Var.getTag() != null) {
                        i2 = brb.ih;
                    } else {
                        i2 = brb.dh;
                    }
                    td5Var.f(i2, R05);
                } else if (childAt instanceof lb5) {
                    lb5 lb5Var = (lb5) childAt;
                    if (w95Var.getTag() != null) {
                        i = brb.ih;
                    } else {
                        i = brb.dh;
                    }
                    lb5Var.a(i, R05);
                }
            }
        }
        this.b.invalidate();
        la5Var.invalidate();
        this.c.invalidate();
    }

    public final void w1(boolean z) {
        if (this.T2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        be2 be2Var = this.T2;
        togglegroupcallsettings.call = be2Var.h(be2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.m5 = Boolean.valueOf(z);
        E1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
        aq3 aq3Var = Utilities.d;
        Objects.requireNonNull(aq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new vf2(aq3Var, (byte) 0), new z75(this, (byte) 0));
    }

    public final void x1(float f) {
        la5 la5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        xa9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.J2 = min;
        this.K2 = (min - this.I2) / 265.0f;
        be2 be2Var = this.T2;
        if (be2Var != null && (la5Var = this.J1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(s67.B1(this.u2))) != null) {
            y85 y85Var = this.T3;
            if (!y85Var.b) {
                if (this.l2) {
                    arrayList = this.x2;
                } else {
                    arrayList = this.T2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = la5Var.L(indexOf + this.I1.d)) != null) {
                    View view = L.a;
                    if (view instanceof td5) {
                        ((td5) view).setAmplitude(f * 15.0f);
                        if (view == this.M4 && !this.d4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    u85 u85Var = this.e4;
                    if (i >= u85Var.getChildCount()) {
                        break;
                    }
                    ib5 ib5Var = (ib5) u85Var.getChildAt(i);
                    if (s67.B1(ib5Var.getParticipant().peer) == s67.B1(groupCallParticipant.peer)) {
                        ib5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            y85Var.i(groupCallParticipant, f * 15.0f);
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
        la5 la5Var;
        int L;
        int i;
        float f2;
        this.s2 = f;
        this.J1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) la5Var.getLayoutParams()).topMargin));
        float L2 = f - hm.L(74.0f);
        int i2 = ((this.t0 + L2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.t0 + L2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        y85 y85Var = this.T3;
        s85 s85Var = this.Y2;
        p85 p85Var = this.X2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - L2) - this.t0) / (a.getCurrentActionBarHeight() + ((L - this.t0) - hm.L(14.0f))));
            if (hm.O1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (hm.L(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.N3) > 1.0E-4f) {
                v1(Math.min(1.0f, min));
            }
            float v = bq1.v(min, 0.1f, 1.2f, 1.0f);
            p85Var.setScaleX(Math.max(0.9f, v));
            p85Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            p85Var.setAlpha((1.0f - y85Var.c) * Math.max(0.0f, f3));
            s85Var.setScaleX(Math.max(0.9f, v));
            s85Var.setScaleY(Math.max(0.9f, v));
            s85Var.setAlpha((1.0f - y85Var.c) * Math.max(0.0f, f3));
        } else {
            p85Var.setScaleX(1.0f);
            p85Var.setScaleY(1.0f);
            p85Var.setAlpha(1.0f - y85Var.c);
            s85Var.setScaleX(1.0f);
            s85Var.setScaleY(1.0f);
            s85Var.setAlpha(1.0f - y85Var.c);
            if (this.N3 > 1.0E-4f) {
                v1(0.0f);
            }
            i = 0;
        }
        P0();
        float f4 = i;
        this.u3.setTranslationY(Math.max(hm.L(4.0f), (f - hm.L(53.0f)) - f4));
        this.a3.setTranslationY(Math.max(hm.L(4.0f), (f - hm.L(44.0f)) - f4));
        r95 r95Var = this.K1;
        if (r95Var != null) {
            r95Var.setTranslationY(Math.max(hm.L(4.0f), (f - hm.L(44.0f)) - f4));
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
