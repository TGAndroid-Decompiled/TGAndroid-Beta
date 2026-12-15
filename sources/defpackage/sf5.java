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
public final class sf5 extends vy0 implements kv7, VoIPService.StateListener, nb4 {
    public static sf5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final ze5 A1;
    public final ab9 A2;
    public float A3;
    public boolean A4;
    public final jo B1;
    public boolean B2;
    public rf5 B3;
    public boolean B4;
    public final hd5 C1;
    public final ql0 C2;
    public rf5 C3;
    public RenderNode C4;
    public final me5 D1;
    public final ql0 D2;
    public long D3;
    public float D4;
    public final nf5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final bf5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final he5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final ce5 H4;
    public final fe5 I1;
    public final Matrix I2;
    public int I3;
    public hi5 I4;
    public final sva J1;
    public final Paint J2;
    public float J3;
    public zf5 J4;
    public final af5 K1;
    public float K2;
    public int K3;
    public tg5 K4;
    public final sva L1;
    public float L2;
    public boolean L3;
    public xf5 L4;
    public final if5 M1;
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
    public final od5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final ud5 Q3;
    public we5 Q4;
    public final mg5 R1;
    public final String R2;
    public final ie5 R3;
    public int R4;
    public final int S1;
    public final of5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final fd5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final id5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public gu5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public df5 X3;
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
    public final kd5 a4;
    public int a5;
    public tm5 b2;
    public final c8 b3;
    public final ag9 b4;
    public int b5;
    public tm5 c2;
    public final c8 c3;
    public final ai5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final yf5 d4;
    public int d5;
    public gf5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final jf6 f3;
    public final tf1 f4;
    public int f5;
    public te5 g2;
    public final lf6 g3;
    public boolean g4;
    public int g5;
    public final qd5 h1;
    public boolean h2;
    public final if6 h3;
    public final ArrayList h4;
    public final xe5 h5;
    public final vc5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final ic5 j4;
    public Integer j5;
    public final bd5 k1;
    public boolean k2;
    public final c8 k3;
    public final gd5 k4;
    public final on0 k5;
    public final lwc l1;
    public final RectF l2;
    public final c8 l3;
    public final cp3 l4;
    public final on0 l5;
    public final lwc m1;
    public boolean m2;
    public final c8 m3;
    public final ic5 m4;
    public final ob4 m5;
    public final lwc n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final on0 n5;
    public final lwc o1;
    public float o2;
    public final c8 o3;
    public final sd5 o4;
    public final lwc p1;
    public ke5 p2;
    public final c8 p3;
    public final pd5 p4;
    public final lwc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final lwc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final cd5 s1;
    public final Paint s2;
    public final mdd s3;
    public final ab9 s4;
    public final Paint t1;
    public final ArrayList t2;
    public ic5 t3;
    public byte t4;
    public final be5 u1;
    public final ArrayList u2;
    public zj5 u3;
    public boolean u4;
    public final ae5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final yd5 w1;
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
    public gd9 z1;
    public final ab9 z2;
    public final rf5[] z3;
    public final ld5 z4;

    public sf5(final LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((rxb) null, (Context) launchActivity, true, true);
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
        this.s3 = new mdd(new ic5(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new rf5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new tf1();
        this.h4 = new ArrayList();
        this.j4 = new ic5(this, (byte) 0);
        this.k4 = new gd5(this);
        this.l4 = new cp3((byte) 12);
        this.m4 = new ic5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new xe5(this);
        f73 f73Var = f73.f;
        this.k5 = new on0(2, this, f73Var, 350L);
        this.l5 = new on0(3, this, f73Var, 220L, true);
        this.m5 = new ob4(4, this, f73Var, 350L);
        final sf5 sf5Var = this;
        sf5Var.n5 = new on0(5, this, f73Var, 350L);
        bm.T(sf5Var.getWindow());
        sf5Var.Q0 = true;
        sf5Var.j1 = k5Var;
        sf5Var.P2 = ze2Var;
        sf5Var.N2 = inputPeer;
        sf5Var.O2 = chat;
        sf5Var.R2 = str;
        sf5Var.a = k5Var.a;
        sf5Var.Q2 = z;
        sf5Var.H0 = new r83();
        sf5Var.O0 = true;
        sf5Var.P0 = true;
        sf5Var.S1 = ij7.s1(sf5Var.a).n4.F.f();
        sf5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        sf5Var.x0 = new rd5(sf5Var);
        sf5Var.r = true;
        sf5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            sf5Var.getWindow().setNavigationBarColor(-16777216);
        }
        sf5Var.s = true;
        sf5Var.E0 = -1;
        sf5Var.H4 = new ce5(sf5Var);
        sf5Var.setOnDismissListener(new nc5(sf5Var, (byte) 0));
        sf5Var.o0 = (byte) 75;
        nf5 nf5Var = new nf5(sf5Var, launchActivity);
        sf5Var.E1 = nf5Var;
        rj2 rj2Var = new rj2(true);
        int i2 = vxb.Zg;
        rj2Var.b(vxb.t0(i2));
        rj2Var.d();
        me5 me5Var = new me5(sf5Var, launchActivity, rj2Var);
        sf5Var.D1 = me5Var;
        me5Var.setSubtitle("");
        me5Var.getSubtitleTextView().setVisibility(0);
        me5Var.u();
        me5Var.getAdditionalSubtitleTextView().setPadding(bm.M(24.0f), 0, 0, 0);
        bm.T3(1.0f, me5Var.getAdditionalSubtitleTextView(), sf5Var.i4, false);
        me5Var.getAdditionalSubtitleTextView().setTextColor(vxb.t0(i2));
        int i3 = vxb.Ug;
        xyb.l(me5Var, 6, i3, null);
        me5Var.setBackButtonImage(2131231246);
        me5Var.setOccupyStatusBar(false);
        me5Var.setAllowOverlayTitle(false);
        int i4 = vxb.Qg;
        xyb.l(me5Var, 1, i4, null);
        xyb.l(me5Var, 3, vxb.t8, null);
        xyb.c(me5Var, i4);
        xyb.l(me5Var, 6, i3, null);
        me5Var.setActionBarMenuOnItemClick(new ue5(sf5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            sf5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                sf5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                sf5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                sf5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new jc5(sf5Var, (byte) 2);
        k5Var.c().b(sf5Var, ov7.x2);
        k5Var.c().b(sf5Var, ov7.O0);
        k5Var.c().b(sf5Var, ov7.V);
        k5Var.c().b(sf5Var, ov7.w1);
        k5Var.c().b(sf5Var, ov7.C2);
        k5Var.c().b(sf5Var, ov7.G0);
        k5Var.c().b(sf5Var, ov7.l0);
        k5Var.c().b(sf5Var, 2);
        k5Var.c().b(sf5Var, ov7.A2);
        k5Var.c().b(sf5Var, ov7.z2);
        k5Var.c().b(sf5Var, ov7.V3);
        ov7.e().b(sf5Var, ov7.S4);
        ov7.e().b(sf5Var, ov7.E2);
        sf5Var.U1 = launchActivity.getResources().getDrawable(2131232755).mutate();
        ab9 ab9Var = new ab9(2131624343, bm.M(46.0f), bm.M(46.0f), true, null);
        sf5Var.z2 = ab9Var;
        sf5Var.A2 = new ab9(2131624046, bm.M(46.0f), bm.M(46.0f), true, null);
        ze5 ze5Var = new ze5(sf5Var, launchActivity);
        sf5Var.A1 = ze5Var;
        sf5Var.b = ze5Var;
        ze5Var.setClipToPadding(false);
        sf5Var.b.setFocusable(true);
        sf5Var.b.setFocusableInTouchMode(true);
        sf5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = sf5Var.b;
        int i5 = sf5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        sf5Var.b.setKeepScreenOn(true);
        sf5Var.b.setClipChildren(false);
        sf5Var.O1 = new ImageReceiver(sf5Var.b);
        if (inputPeer != null) {
            sva svaVar = new sva(launchActivity);
            sf5Var.J1 = svaVar;
            svaVar.setGravity(17);
            svaVar.setTextColor(-1);
            svaVar.setTypeface(bm.o());
            svaVar.setTextSize(18);
            svaVar.k(fi6.L0(2131742989));
            sf5Var.b.addView(svaVar, x2f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            af5 af5Var = new af5(sf5Var, launchActivity);
            sf5Var.K1 = af5Var;
            af5Var.setGravity(17);
            af5Var.setTextColor(-1);
            af5Var.setTypeface(bm.o());
            af5Var.setTextSize(60);
            sf5Var.b.addView(af5Var, x2f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            sva svaVar2 = new sva(launchActivity);
            sf5Var.L1 = svaVar2;
            svaVar2.setGravity(17);
            svaVar2.setTextColor(-1);
            svaVar2.setTypeface(bm.o());
            svaVar2.setTextSize(18);
            sf5Var.b.addView(svaVar2, x2f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        bf5 bf5Var = new bf5(sf5Var, launchActivity);
        sf5Var.F1 = bf5Var;
        bf5Var.setClipToPadding(false);
        bf5Var.setClipChildren(false);
        if5 if5Var = new if5(sf5Var);
        sf5Var.M1 = if5Var;
        if5Var.o = f73Var;
        if5Var.d = (short) 350;
        if5Var.c = (short) 350;
        if5Var.e = (short) 350;
        if5Var.C = false;
        bf5Var.setItemAnimator(if5Var);
        bf5Var.setOnScrollListener(new cf5(sf5Var));
        bf5Var.setVerticalScrollBarEnabled(false);
        sf5Var.getContext();
        ph4 ph4Var = new ph4(q5 ? 6 : 2, bf5Var);
        sf5Var.N1 = ph4Var;
        bf5Var.setLayoutManager(ph4Var);
        vc5 vc5Var = new vc5(sf5Var);
        sf5Var.i1 = vc5Var;
        ph4Var.O = vc5Var;
        bf5Var.i(new wc5(sf5Var));
        ph4Var.W = false;
        sf5Var.b.addView(bf5Var, x2f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        bf5Var.setAdapter(nf5Var);
        bf5Var.setTopBottomSelectorRadius(13);
        xyb.I(vxb.Ng, bf5Var);
        bf5Var.setOnItemClickListener(new ww2(sf5Var, launchActivity, ze2Var, (byte) 13));
        bf5Var.setOnItemLongClickListener(new jc5(sf5Var, (byte) 3));
        ag9 ag9Var = new ag9(launchActivity);
        sf5Var.b4 = ag9Var;
        sf5Var.b.addView(ag9Var, x2f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ai5 ai5Var = new ai5(ze2Var, sf5Var.a, sf5Var);
        sf5Var.c4 = ai5Var;
        ag9Var.setAdapter(ai5Var);
        yb5 yb5Var = new yb5(6, false);
        ag9Var.setLayoutManager(yb5Var);
        yb5Var.O = new yc5(sf5Var);
        ag9Var.setOnItemClickListener(new of9(sf5Var) {
            public final sf5 b;

            {
                this.b = sf5Var;
            }

            @Override
            public final void c(int i6, View view) {
                byte b = r2;
                sf5 sf5Var2 = this.b;
                switch (b) {
                    case 0:
                        xf5 xf5Var = (xf5) view;
                        if (xf5Var.getVideoParticipant() == null) {
                            sf5Var2.Q0(new af2(xf5Var.getParticipant(), false));
                            return;
                        } else {
                            sf5Var2.Q0(xf5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        zf5 zf5Var = (zf5) view;
                        if (zf5Var.getParticipant() != null) {
                            sf5Var2.Q0(zf5Var.getParticipant());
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
        ag9Var.setItemAnimator(new zc5(sf5Var));
        ag9Var.setOnScrollListener(new ad5(sf5Var));
        ai5Var.H(ag9Var, false, false);
        ag9Var.setVisibility(8);
        bd5 bd5Var = new bd5(sf5Var, launchActivity);
        sf5Var.k1 = bd5Var;
        int t0 = vxb.t0(vxb.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        sf5Var.I2 = new Matrix();
        sf5Var.H2 = new RadialGradient(0.0f, 0.0f, bm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        sf5Var.J2 = paint;
        paint.setShader(sf5Var.H2);
        ql0 ql0Var = new ql0(9);
        sf5Var.C2 = ql0Var;
        ql0 ql0Var2 = new ql0(12);
        sf5Var.D2 = ql0Var2;
        ql0Var.a = bm.M(62.0f) * 0.45454547f;
        ql0Var.b = bm.M(72.0f) * 0.45454547f;
        ql0Var.b();
        ql0Var2.a = bm.M(65.0f) * 0.45454547f;
        ql0Var2.b = bm.M(75.0f) * 0.45454547f;
        ql0Var2.b();
        int i6 = vxb.rh;
        ql0Var.d.setColor(hp2.o(vxb.t0(i6), 38));
        ql0Var2.d.setColor(hp2.o(vxb.t0(i6), 76));
        lwc lwcVar = new lwc(launchActivity, 50.0f);
        sf5Var.o1 = lwcVar;
        lwcVar.setCheckable(true);
        lwcVar.setTextSize(12);
        bd5Var.a(lwcVar);
        lwcVar.setOnClickListener(new gc5(sf5Var, (byte) 6));
        lwc lwcVar2 = new lwc(launchActivity, 50.0f);
        sf5Var.n1 = lwcVar2;
        lwcVar2.setCheckable(true);
        lwcVar2.setTextSize(12);
        lwcVar2.d(false, false);
        lwcVar2.setCrossOffset(-bm.O(3.5f));
        lwcVar2.c(2131230929, -1, 0, 1.0f, true, fi6.L0(2131743043), false, false);
        lwc lwcVar3 = new lwc(launchActivity, 50.0f);
        sf5Var.l1 = lwcVar3;
        lwcVar3.setCheckable(true);
        lwcVar3.setTextSize(12);
        lwcVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        lwcVar3.addView((View) imageView, x2f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        ab9 ab9Var2 = new ab9(2131623962, bm.M(24.0f), bm.M(24.0f), true, null);
        sf5Var.s4 = ab9Var2;
        imageView.setAnimation(ab9Var2);
        lwcVar3.setOnClickListener(new gc5(sf5Var, (byte) 9));
        bd5Var.a(lwcVar3);
        lwc lwcVar4 = new lwc(launchActivity, 50.0f);
        sf5Var.m1 = lwcVar4;
        lwcVar4.setCheckable(true);
        lwcVar4.setTextSize(12);
        lwcVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        sf5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        sf5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        lwcVar4.addView(imageView2, x2f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        lwcVar4.setOnClickListener(new gc5(sf5Var, (byte) 10));
        bd5Var.a(lwcVar4);
        bd5Var.a(lwcVar2);
        lwc lwcVar5 = new lwc(launchActivity, 50.0f);
        sf5Var.p1 = lwcVar5;
        lwcVar5.setTextSize(12);
        lwcVar5.c(2131230921, -1, vxb.t0(vxb.mh), 0.3f, false, fi6.L0(2131742918), false, false);
        lwcVar5.setOnClickListener(new View.OnClickListener(sf5Var) {
            public final sf5 b;

            {
                this.b = sf5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                sf5 sf5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = sf5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            sf5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                sf5Var2.Y1[0].d(1, false);
                                if (sf5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    ke5 ke5Var = new ke5(sf5Var2, launchActivity3, z2);
                                    sf5Var2.p2 = ke5Var;
                                    ke5Var.setBottomPadding(sf5Var2.b.getPaddingBottom());
                                    sf5Var2.c.addView(sf5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            sf5Var2.G1(true, false);
                            sf5Var2.F1(false);
                            sf5Var2.P2.B();
                            sf5Var2.y0(true);
                            sf5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        od5 od5Var = sf5Var2.P3;
                        bx3 bx3Var = od5Var.i0;
                        if (od5Var.h0) {
                            bm.r(bx3Var);
                        }
                        bm.g3(bx3Var, 3000L);
                        od5Var.h0 = true;
                        ze2 ze2Var2 = sf5Var2.P2;
                        if (ze2Var2 != null && !ze2Var2.k()) {
                            sf5Var2.z1();
                            sf5.g1(launchActivity3, new ic5(sf5Var2, (byte) 5), false, false);
                            return;
                        }
                        sf5Var2.dismiss();
                        return;
                }
            }
        });
        lwc lwcVar6 = new lwc(launchActivity, 50.0f);
        sf5Var.q1 = lwcVar6;
        lwcVar6.setCheckable(true);
        lwcVar6.b(true, false);
        lwcVar6.setTextSize(12);
        lwcVar6.c(2131231191, -1, 0, 1.0f, true, fi6.L0(2131742848), false, false);
        cd5 cd5Var = new cd5(sf5Var, launchActivity);
        sf5Var.s1 = cd5Var;
        cd5Var.setAnimation(ab9Var);
        cd5Var.setScaleType(ImageView.ScaleType.CENTER);
        lwc lwcVar7 = new lwc(launchActivity, 50.0f);
        sf5Var.r1 = lwcVar7;
        lwcVar7.setDrawBackground(false);
        lwcVar7.setTextSize(12);
        lwcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        lwcVar7.addView(cd5Var, x2f.e(50, 50, 49));
        bd5Var.a(lwcVar7);
        lwcVar7.setOnClickListener(new ed5(sf5Var));
        bd5Var.a(lwcVar6);
        bd5Var.a(lwcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        sf5Var.T1 = radialProgressView;
        radialProgressView.setSize(bm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(vxb.t0(vxb.xh));
        me5Var.setAlpha(0.0f);
        me5Var.getBackButton().setScaleX(0.9f);
        me5Var.getBackButton().setScaleY(0.9f);
        me5Var.getBackButton().setTranslationX(-bm.M(14.0f));
        me5Var.getTitleTextView().setTranslationY(bm.M(23.0f));
        me5Var.getSubtitleTextView().setTranslationY(bm.M(20.0f));
        me5Var.getAdditionalSubtitleTextView().setTranslationY(bm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, vxb.t0(i));
        sf5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(fi6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new jc5(sf5Var, (byte) 5));
        int i7 = vxb.Rg;
        xyb.Q(t7Var, vxb.b0(vxb.t0(i7), 6), null, xyb.M(i7));
        t7Var.setOnClickListener(new gc5(sf5Var, (byte) 11));
        t7Var.O(vxb.t0(i), false);
        t7Var.O(vxb.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, vxb.t0(i));
        sf5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232439);
        t7Var2.setContentDescription(fi6.L0(2131754803));
        xyb.Q(t7Var2, vxb.b0(vxb.t0(i7), 6), null, xyb.M(i7));
        t7Var2.setOnClickListener(new gc5(sf5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, vxb.t0(i));
        sf5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232362);
        t7Var3.setContentDescription(fi6.L0(2131754803));
        xyb.Q(t7Var3, vxb.b0(vxb.t0(i7), 6), null, xyb.M(i7));
        t7Var3.setOnClickListener(new gc5(sf5Var, (byte) 0));
        fd5 fd5Var = new fd5(sf5Var, launchActivity, launchActivity);
        sf5Var.T2 = fd5Var;
        ?? view = new View(launchActivity);
        sf5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        sf5Var.V2 = paint2;
        paint2.setColor(-12761513);
        id5 id5Var = new id5(sf5Var, sf5Var.getContext());
        sf5Var.U2 = id5Var;
        xyb.X(id5Var, i, sf5Var.H0);
        id5Var.setTextSize(1, 11.0f);
        id5Var.setText(fi6.L0(2131743028));
        id5Var.setMaxLines(1);
        id5Var.setGravity(17);
        id5Var.setTypeface(bm.o());
        id5Var.setPadding(bm.M(8.0f), bm.M(0.0f), bm.M(8.0f), bm.M(0.0f));
        if (!sf5Var.d1()) {
            id5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(sf5Var.getContext());
        sf5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(fd5Var, x2f.l(1.0f, 0, -2));
        linearLayout.addView(id5Var, x2f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        sf5Var.b.addView((View) view, x2f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        sf5Var.b.addView(linearLayout, x2f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        sf5Var.b.addView(me5Var, x2f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        sf5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, x2f.o(48, 48));
        linearLayout2.addView(t7Var2, x2f.o(48, 48));
        linearLayout2.addView(t7Var, x2f.o(48, 48));
        sf5Var.b.addView(linearLayout2, x2f.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        sf5Var.V1 = view2;
        view2.setAlpha(0.0f);
        xyb.h(vxb.P5, null, view2);
        sf5Var.b.addView(view2, x2f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            sf5Var.Y1[i8] = new jd5(sf5Var, launchActivity);
            sf5Var.Y1[i8].setAdditionalTranslationY(bm.M(10.0f));
            sf5Var.Y1[i8].setTranslationZ(bm.M(5.0f));
            sf5Var.b.addView(sf5Var.Y1[i8], x2f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        sf5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        sf5Var.X2.h(l5Var, bm.M(48.0f));
        sf5Var.X2.setShowSubmenuByMove(false);
        int i9 = vxb.Ng;
        xyb.Q(l5Var, vxb.V(vxb.t0(i9), 6, 6), null, xyb.M(i9));
        t7 t7Var4 = sf5Var.X2;
        c8 d = t7Var4.d(1, 0, null, fi6.L0(2131742955), true, true, t7Var4.n0);
        sf5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = sf5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, fi6.L0(2131742908), true, true, t7Var5.n0);
        sf5Var.m3 = d2;
        d2.o(false, true);
        int i10 = vxb.fh;
        d.setCheckColor(i10);
        d.d(vxb.t0(i10), vxb.t0(i10));
        d2.setCheckColor(i10);
        d2.d(vxb.t0(i10), vxb.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(vxb.t0(vxb.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = sf5Var.X2.f(null, fi6.L0(2131742953), 10, true, 2131232440);
        sf5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = sf5Var.X2.f(null, fi6.L0(2131742836), 11, true, 2131232271);
        sf5Var.d3 = f2;
        f2.setItemHeight(56);
        jf6 jf6Var = new jf6(if6.a());
        sf5Var.f3 = jf6Var;
        c8 f3 = sf5Var.X2.f(jf6Var, fi6.L0(2131744872), 14, false, 0);
        sf5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232370);
        f3.setSubtext(fi6.L0(if6.a() ? 2131744870 : 2131744871));
        f3.getRightIcon().setBackground(vxb.b0(vxb.t0(i9), 1));
        int i11 = (fi6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = fi6.a0;
        rightIcon.setLayoutParams(x2f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(hp2.f(0.3f, vxb.t0(vxb.Pg), -16777216));
        boolean z3 = fi6.a0;
        FrameLayout.LayoutParams d3 = x2f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = fi6.a0 ? bm.M(60.0f) : 0;
                layoutParams.rightMargin = fi6.a0 ? 0 : bm.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        sf5Var.e3.getRightIcon().setContentDescription(fi6.L0(2131744843));
        sf5Var.e3.getRightIcon().setOnClickListener(new gc5(sf5Var, (byte) 1));
        TextView b = sf5Var.X2.b(hp2.f(0.3f, vxb.t0(vxb.Pg), -16777216));
        sf5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = sf5Var.X2.f(sf5Var.S2, fi6.L0(bf2.W(sf5Var.O2) ? 2131743039 : 2131742938), 6, true, 2131232126);
        sf5Var.b3 = f4;
        c8 f5 = sf5Var.X2.f(sf5Var.S2, fi6.L0(2131742939), 7, false, 2131232286);
        sf5Var.i3 = f5;
        c8 e = sf5Var.X2.e(3, 2131232213, fi6.L0(2131742891));
        sf5Var.a3 = e;
        of5 of5Var = new of5();
        sf5Var.S2 = of5Var;
        c8 e2 = sf5Var.X2.e(9, 2131232362, fi6.L0(2131742990));
        sf5Var.k3 = e2;
        c8 f6 = sf5Var.X2.f(of5Var, fi6.L0(2131742902), 5, true, 0);
        sf5Var.j3 = f6;
        of5Var.g = f6.getImageView();
        c8 e3 = sf5Var.X2.e(12, 2131231903, fi6.L0(2131743038));
        sf5Var.o3 = e3;
        c8 e4 = sf5Var.X2.e(13, 2131230781, fi6.L0(2131743040));
        sf5Var.p3 = e4;
        c8 e5 = sf5Var.X2.e(4, 2131232097, fi6.L0(sf5Var.b1() ? 2131742933 : bf2.W(sf5Var.O2) ? 2131743035 : 2131742934));
        sf5Var.n3 = e5;
        sf5Var.X2.setPopupItemsSelectorColor(vxb.t0(vxb.Ng));
        sf5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = vxb.Qg;
        e3.d(vxb.t0(i13), vxb.t0(i13));
        e4.d(vxb.t0(i13), vxb.t0(i13));
        sf5Var.c3.d(vxb.t0(i13), vxb.t0(i13));
        sf5Var.d3.d(vxb.t0(i13), vxb.t0(i13));
        u1(sf5Var.e3, vxb.t0(i13));
        int i14 = vxb.eh;
        e5.d(vxb.t0(i14), vxb.t0(i14));
        e.d(vxb.t0(i13), vxb.t0(i13));
        f4.d(vxb.t0(i13), vxb.t0(i13));
        f5.d(vxb.t0(i13), vxb.t0(i13));
        f6.d(vxb.t0(i13), vxb.t0(i13));
        e2.d(vxb.t0(i13), vxb.t0(i13));
        if (sf5Var.P2 != null) {
            sf5Var.Y0();
        }
        if (sf5Var.b1()) {
            sf5Var.e2 = new gf5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            sf5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        sf5Var.I1(false);
        sf5Var.D1.getTitleTextView().setOnClickListener(new gc5(sf5Var, (byte) 2));
        kd5 kd5Var = new kd5(sf5Var, launchActivity);
        sf5Var.a4 = kd5Var;
        ld5 ld5Var = new ld5(sf5Var);
        sf5Var.z4 = ld5Var;
        kd5Var.setClipToPadding(false);
        ld5Var.C = false;
        ld5Var.o = f73.f;
        ld5Var.d = (short) 350;
        ld5Var.c = (short) 350;
        ld5Var.e = (short) 350;
        kd5Var.setItemAnimator(ld5Var);
        kd5Var.setOnScrollListener(new md5(sf5Var));
        kd5Var.setClipChildren(false);
        lb6 lb6Var = new lb6();
        lb6Var.i1(0);
        kd5Var.setLayoutManager(lb6Var);
        yf5 yf5Var = new yf5(ze2Var, sf5Var.a, sf5Var);
        sf5Var.d4 = yf5Var;
        kd5Var.setAdapter(yf5Var);
        yf5Var.F(kd5Var, false);
        kd5Var.setOnItemClickListener(new of9(sf5Var) {
            public final sf5 b;

            {
                this.b = sf5Var;
            }

            @Override
            public final void c(int i62, View view5) {
                byte b2 = r2;
                sf5 sf5Var2 = this.b;
                switch (b2) {
                    case 0:
                        xf5 xf5Var = (xf5) view5;
                        if (xf5Var.getVideoParticipant() == null) {
                            sf5Var2.Q0(new af2(xf5Var.getParticipant(), false));
                            return;
                        } else {
                            sf5Var2.Q0(xf5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        zf5 zf5Var = (zf5) view5;
                        if (zf5Var.getParticipant() != null) {
                            sf5Var2.Q0(zf5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        kd5Var.setOnItemLongClickListener(new jc5(sf5Var, (byte) 0));
        kd5Var.setVisibility(8);
        kd5Var.i(new Object());
        od5 od5Var = new od5(sf5Var, launchActivity, sf5Var.F1, kd5Var, sf5Var.N3, sf5Var.P2, this);
        sf5Var.P3 = od5Var;
        od5Var.setClipChildren(false);
        yf5Var.E(sf5Var.N3, od5Var);
        if (sf5Var.b4 != null) {
            sf5Var.c4.G(sf5Var.N3, od5Var);
        }
        pd5 pd5Var = new pd5(sf5Var, launchActivity);
        sf5Var.p4 = pd5Var;
        qd5 qd5Var = new qd5(sf5Var, launchActivity, sf5Var.D1, sf5Var.F1, pd5Var);
        sf5Var.h1 = qd5Var;
        qd5Var.setImagesLayerNum(Integer.MAX_VALUE);
        qd5Var.setInvalidateWithParent(true);
        pd5Var.setProfileGalleryView(qd5Var);
        sd5 sd5Var = new sd5(sf5Var, launchActivity);
        sf5Var.o4 = sd5Var;
        sd5Var.setVisibility(8);
        qd5Var.setVisibility(0);
        qd5Var.b(new td5(sf5Var));
        ud5 ud5Var = new ud5(sf5Var, launchActivity);
        sf5Var.Q3 = ud5Var;
        sf5Var.b.addView(od5Var);
        od5Var.addView(kd5Var, x2f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        sf5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        sf5Var.v4 = view5;
        int[] iArr = sf5Var.y4;
        iArr[0] = sf5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, sf5Var.y4);
        sf5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        sf5Var.b.addView(view5, x2f.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        sf5Var.w4 = view6;
        view6.setBackgroundColor(sf5Var.y4[0]);
        sf5Var.b.addView(view6, x2f.e(-1, 0, 83));
        mg5 mg5Var = new mg5(launchActivity);
        sf5Var.R1 = mg5Var;
        mg5Var.setDelegate(new vd5(sf5Var));
        mg5Var.setClickCellDelegate(new wd5(sf5Var));
        ze2 ze2Var2 = sf5Var.P2;
        if (ze2Var2 != null) {
            mg5Var.I0(sf5Var.j1.a, ze2Var2.h(false));
        }
        sf5Var.b.addView(mg5Var, x2f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        lf6 lf6Var = new lf6(launchActivity);
        sf5Var.g3 = lf6Var;
        lf6Var.setOnContentHeightChanged(new ic5(sf5Var, (byte) 1));
        sf5Var.b.addView(lf6Var, x2f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        sf5Var.h3 = new if6(new xd5(sf5Var));
        jo joVar = new jo(launchActivity, false, true, true);
        sf5Var.B1 = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, f73.h);
        joVar.setTypeface(bm.o());
        sf5Var.b.addView(sf5Var.k1);
        yd5 yd5Var = new yd5(sf5Var, launchActivity, sf5Var.A1, LaunchActivity.Q(), sf5Var.H0);
        sf5Var.w1 = yd5Var;
        yd5Var.K = true;
        yd5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(sf5Var.S1)});
        yd5Var.getEditText().setLinkTextColor(-11683585);
        yd5Var.setHint(fi6.L0(2131743486));
        yd5Var.getEditText().addTextChangedListener(new zd5(sf5Var));
        yd5Var.v();
        ae5 ae5Var = new ae5(sf5Var, launchActivity);
        sf5Var.v1 = ae5Var;
        sf5Var.b.addView(ae5Var, x2f.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        sf5Var.u1 = frameLayout;
        frameLayout.addView(yd5Var, x2f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(joVar, x2f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        joVar.setTranslationY(-bm.M(20.0f));
        sf5Var.b.addView((View) frameLayout, x2f.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        sf5Var.y1 = imageView3;
        int i15 = vxb.c6;
        xyb.R(imageView3, vxb.c0(sf5Var.Q(i15), 1, -1), null, xyb.M(i15), sf5Var.H0);
        int i16 = vxb.Z6;
        rxb rxbVar = sf5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.s(imageView3, i16, rxbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new gc5(sf5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        sf5Var.x1 = imageView4;
        xyb.R(imageView4, vxb.c0(sf5Var.Q(i15), 1, -1), null, xyb.M(i15), sf5Var.H0);
        xyb.s(imageView4, vxb.p6, sf5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new gc5(sf5Var, (byte) 4));
        frameLayout.addView(imageView3, x2f.e(48, 48, 85));
        frameLayout.addView(imageView4, x2f.e(48, 48, 85));
        sf5Var.b.addView(ud5Var);
        sd5Var.addView(qd5Var, x2f.c(-1.0f, -1));
        sd5Var.addView(pd5Var, x2f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        sf5Var.b.addView(sd5Var, x2f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        sf5Var.y0(false);
        sf5Var.E1.f();
        if (r5) {
            sf5Var.c4.I(sf5Var.b4, false);
        }
        sf5Var.y2 = sf5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            sf5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (bf2.T(sf5Var.O2) && (chat2 = sf5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            sf5Var.b.addView(textView, x2f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            ly7 ly7Var = new ly7(launchActivity);
            ly7Var.setTextColor(-1);
            ly7Var.setSelectorColor(-9598483);
            ly7Var.setTextOffset(bm.M(10.0f));
            ly7Var.setItemCount(5);
            ?? ly7Var2 = new ly7(launchActivity);
            ly7Var2.setItemCount(5);
            ly7Var2.setTextColor(-1);
            ly7Var2.setSelectorColor(-9598483);
            ly7Var2.setTextOffset(-bm.M(10.0f));
            ?? ly7Var3 = new ly7(launchActivity);
            ly7Var3.setItemCount(5);
            ly7Var3.setTextColor(-1);
            ly7Var3.setSelectorColor(-9598483);
            ly7Var3.setTextOffset(-bm.M(34.0f));
            fe5 fe5Var = new fe5(launchActivity);
            sf5Var.I1 = fe5Var;
            fe5Var.setLines(1);
            fe5Var.setSingleLine(true);
            fe5Var.setEllipsize(TextUtils.TruncateAt.END);
            fe5Var.setGravity(17);
            fe5Var.setTextColor(-1);
            fe5Var.setTypeface(bm.o());
            fe5Var.setTextSize(1, 14.0f);
            sf5Var.b.addView(fe5Var, x2f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            fe5Var.setOnClickListener(new kc5(sf5Var, ly7Var, ly7Var2, ly7Var3, chat, k5Var, inputPeer2, (byte) 0));
            he5 he5Var = new he5(launchActivity2, ly7Var, ly7Var2, ly7Var3);
            sf5Var.G1 = he5Var;
            he5Var.setWeightSum(1.0f);
            he5Var.setOrientation(0);
            sf5Var.b.addView(he5Var, x2f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            he5Var.addView(ly7Var, x2f.l(0.5f, 0, 270));
            ly7Var.setMinValue(0);
            ly7Var.setMaxValue(365);
            ly7Var.setWrapSelectorWheel(false);
            ly7Var.setFormatter(new yn0(currentTimeMillis, calendar, i17, (byte) 1));
            mu muVar = new mu(this, ly7Var, (Object) ly7Var2, (Object) ly7Var3, (byte) 12);
            ly7Var.setOnValueChangedListener(muVar);
            ly7Var2.setMinValue(0);
            ly7Var2.setMaxValue(23);
            he5Var.addView((View) ly7Var2, x2f.l(0.2f, 0, 270));
            ly7Var2.setFormatter(new e95((byte) 1));
            ly7Var2.setOnValueChangedListener(muVar);
            ly7Var3.setMinValue(0);
            ly7Var3.setMaxValue(59);
            ly7Var3.setValue(0);
            ly7Var3.setFormatter(new e95((byte) 2));
            he5Var.addView((View) ly7Var3, x2f.l(0.3f, 0, 270));
            ly7Var3.setOnValueChangedListener(muVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            ly7Var.setValue(i18 != i19 ? 1 : 0);
            ly7Var3.setValue(i20);
            ly7Var2.setValue(i21);
            sf5Var = this;
            dk.g(fe5Var, textView, 0L, 604800L, 2, ly7Var, ly7Var2, ly7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        ie5 ie5Var = new ie5(sf5Var, (ViewGroup) sf5Var.getWindow().getDecorView(), sf5Var.b);
        sf5Var.R3 = ie5Var;
        ie5Var.E = new je5(sf5Var);
        qd5Var.setPinchToZoomHelper(ie5Var);
        sf5Var.n1.setOnClickListener(new View.OnClickListener(sf5Var) {
            public final sf5 b;

            {
                this.b = sf5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                sf5 sf5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = sf5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            sf5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                sf5Var2.Y1[0].d(1, false);
                                if (sf5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    ke5 ke5Var = new ke5(sf5Var2, launchActivity3, z22);
                                    sf5Var2.p2 = ke5Var;
                                    ke5Var.setBottomPadding(sf5Var2.b.getPaddingBottom());
                                    sf5Var2.c.addView(sf5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            sf5Var2.G1(true, false);
                            sf5Var2.F1(false);
                            sf5Var2.P2.B();
                            sf5Var2.y0(true);
                            sf5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        od5 od5Var2 = sf5Var2.P3;
                        bx3 bx3Var = od5Var2.i0;
                        if (od5Var2.h0) {
                            bm.r(bx3Var);
                        }
                        bm.g3(bx3Var, 3000L);
                        od5Var2.h0 = true;
                        ze2 ze2Var22 = sf5Var2.P2;
                        if (ze2Var22 != null && !ze2Var22.k()) {
                            sf5Var2.z1();
                            sf5.g1(launchActivity3, new ic5(sf5Var2, (byte) 5), false, false);
                            return;
                        }
                        sf5Var2.dismiss();
                        return;
                }
            }
        });
        sf5Var.E1(false);
        sf5Var.z1();
        sf5Var.F1(false);
        sf5Var.G1(false, false);
        sf5Var.p1(0.0f);
        sf5Var.H1();
        sf5Var.b.addView(new FrameLayout(launchActivity2), x2f.e(-1, 200, 87));
        sf5Var.q1.setOnClickListener(new gc5(sf5Var, (byte) 5));
        sf5Var.E0();
        h9f.a(sf5Var.n1);
        h9f.a(sf5Var.o1);
        h9f.a(sf5Var.l1);
        h9f.a(sf5Var.m1);
        h9f.a(sf5Var.r1);
        h9f.a(sf5Var.p1);
        h9f.a(sf5Var.q1);
        ViewGroup viewGroup2 = sf5Var.b;
        jc5 jc5Var = new jc5(sf5Var, (byte) 1);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(viewGroup2, jc5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        sf5 sf5Var;
        TLRPC.GroupCall groupCall;
        ze2 ze2Var;
        if (o5 == null && zz9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (ze2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = ze2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !ze2Var.k()) {
                        if (zz9.Q0 == null && launchActivity != null) {
                            zz9 zz9Var = new zz9(launchActivity, k5Var, ze2Var, ij7.s1(k5Var.a).M0(Long.valueOf(ze2Var.c)));
                            zz9.Q0 = zz9Var;
                            zz9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = ij7.s1(k5Var.a).M0(Long.valueOf(ze2Var.c));
                    ze2Var.b(true);
                    sf5Var = new sf5(launchActivity, k5Var, ze2Var, M0, null, z, str);
                    o5 = sf5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                ze2 g1 = ij7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    sf5 sf5Var2 = new sf5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = sf5Var2;
                    sf5Var = sf5Var2;
                } else {
                    return;
                }
            }
            sf5Var.X1 = launchActivity2;
            bm.f3(new cp3((byte) 11));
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
                return fi6.M0(2131743057, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return fi6.M0(2131743055, null);
            } else {
                return fi6.M0(2131743054, null);
            }
        }
        return fi6.M0(2131743053, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return fi6.a0(null, null, 2131743051, str);
            }
            return fi6.M0(2131743052, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return fi6.M0(2131743050, null);
            }
            return fi6.M0(2131743049, null);
        } else {
            return fi6.M0(2131743048, null);
        }
    }

    public static String W0() {
        String[] strArr = i04.h[(int) Math.floor(Math.random() * 8.0d)];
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
                    deVar.S = fi6.M0(2131743022, null);
                    deVar.U = fi6.M0(2131743023, null);
                } else if (bf2.W(chat)) {
                    deVar.S = fi6.M0(2131743025, null);
                    deVar.U = fi6.M0(2131743026, null);
                } else {
                    deVar.S = fi6.M0(2131742915, null);
                    deVar.U = fi6.M0(2131742916, null);
                }
                sharedInstance.getAccount();
                dj2[] dj2VarArr = new dj2[1];
                LinearLayout i = ms9.i(context, 1);
                if (!sharedInstance.isConference() || (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator)) {
                    dj2 dj2Var = new dj2(context, 1);
                    dj2VarArr[0] = dj2Var;
                    dj2Var.setBackground(vxb.K0(false));
                    if (z) {
                        dj2VarArr[0].setTextColor(vxb.v0(null, vxb.d5, false));
                    } else {
                        dj2VarArr[0].setTextColor(vxb.v0(null, vxb.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) dj2VarArr[0].getCheckBoxView();
                        int i2 = vxb.ah;
                        int i3 = vxb.Yg;
                        int i4 = vxb.Wg;
                        checkBoxSquare.s = i2;
                        checkBoxSquare.w = i3;
                        checkBoxSquare.x = i4;
                        checkBoxSquare.invalidate();
                    }
                    dj2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        dj2VarArr[0].e(fi6.M0(2131743024, null), "", false, false, false);
                    } else if (bf2.W(chat)) {
                        dj2VarArr[0].e(fi6.M0(2131743027, null), "", false, false, false);
                    } else {
                        dj2VarArr[0].e(fi6.M0(2131742917, null), "", false, false, false);
                    }
                    dj2 dj2Var2 = dj2VarArr[0];
                    if (fi6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (fi6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var2.setPadding(M, 0, M2, 0);
                    i.addView(dj2VarArr[0], x2f.o(-1, -2));
                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(i);
                deVar.J = vxb.Yg;
                alertDialog$Builder.j(fi6.M0(2131742918, null), new fp1(ze2Var, dj2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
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
                    deVar.k(vxb.v0(null, vxb.dh, false));
                }
                deVar.show();
                if (!z) {
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        xyb.X(textView, vxb.eh, null);
                    }
                    deVar.p(vxb.v0(null, vxb.Qg, false));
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
                    if (xa7.C1(((af2) arrayList.get(i)).a.peer) == xa7.C1(groupCallParticipant.peer)) {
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
        ov7.e().k(ov7.w2, new Object[0]);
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
        bf5 bf5Var = this.F1;
        int childCount = bf5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bf5Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.A1():void");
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
            if (if6.a() && (ze2Var = this.P2) != null && !ze2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            if6 if6Var = this.h3;
            if (z) {
                if (!if6Var.d) {
                    final if6 if6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!if6Var2.d) {
                        if6Var2.d = true;
                        final jp3 i0 = DictationAsr.i0(dq3.d(context, i2, j));
                        boolean A = DictationAsr.A();
                        if6Var2.c = A;
                        if (A) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.F()) {
                                hp3[] X = DictationAsr.X();
                                int length = X.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        hp3 hp3Var = X[i3];
                                        if (DictationAsr.B(hp3Var) && DictationAsr.J(hp3Var)) {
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
                        sb.append(i0);
                        if (if6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        ms9.r(str, sb);
                        DictationAsr.z0((hp3) i0.b, false, new ip3() {
                            @Override
                            public final void a(boolean z3) {
                                if6 if6Var3 = if6.this;
                                jp3 jp3Var = i0;
                                if (!if6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    if6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new x76(if6Var3, jp3Var, (byte) 9), "LiveCaptions");
                                if6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (if6Var.d) {
                if6 if6Var3 = this.h3;
                if (if6Var3.d) {
                    if6Var3.d = false;
                    Thread thread = if6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        if6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                lf6 lf6Var = this.g3;
                lf6Var.getClass();
                ArrayList arrayList = new ArrayList(lf6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kf6 kf6Var = (kf6) obj;
                    lf6Var.a.remove(kf6Var);
                    lf6Var.removeView(kf6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.C1(int, boolean):void");
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.D0():void");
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

    @Override
    public final void E() {
        LaunchActivity launchActivity;
        ze2 ze2Var;
        ze2 ze2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        od5 od5Var = this.P3;
        if (od5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((tg5) arrayList2.get(i)).f();
                od5Var.removeView((View) arrayList2.get(i));
                ((tg5) arrayList2.get(i)).e();
                ((tg5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (od5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(od5Var);
            }
        }
        if6 if6Var = this.h3;
        if (if6Var.d) {
            if6Var.d = false;
            Thread thread = if6Var.e;
            if (thread != null) {
                thread.interrupt();
                if6Var.e = null;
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
        ah5.k(getContext());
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
                ov7.e().a(new se5(j, launchActivity2, k5Var), ov7.w2);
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
        he5 he5Var = this.G1;
        if ((he5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (he5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            gd5 gd5Var = this.k4;
            bm.r(gd5Var);
            gd5Var.run();
            ze2 ze2Var = this.P2;
            bf5 bf5Var = this.F1;
            if (ze2Var != null && !ze2Var.k()) {
                bf5Var.setVisibility(0);
            } else {
                bf5Var.setVisibility(4);
            }
            boolean W = bf2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(fi6.M0(2131743042, null));
            } else {
                c8Var.setText(fi6.M0(2131742949, null));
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
        he5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        af5 af5Var = this.K1;
        af5Var.setAlpha(f);
        af5Var.setScaleX(interpolation);
        af5Var.setScaleY(interpolation);
        fe5 fe5Var = this.I1;
        fe5Var.setScaleX(f3);
        fe5Var.setScaleY(f3);
        fe5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != he5Var.getVisibility()) {
            he5Var.setVisibility(i);
            fe5Var.setVisibility(i);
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
        be5 be5Var = this.u1;
        be5Var.setAlpha(f);
        ae5 ae5Var = this.v1;
        ae5Var.setAlpha(f);
        if (be5Var.getVisibility() != i) {
            be5Var.setVisibility(i);
            ae5Var.setVisibility(i);
            if (i == 8) {
                yd5 yd5Var = this.w1;
                if (yd5Var.isFocused()) {
                    yd5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        lwc lwcVar = this.o1;
        if (lwcVar != null && lwcVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            bd5 bd5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                lwcVar.c(2131232445, -1, 0, 0.3f, true, fi6.M0(2131742991, null), false, z);
                if (!bf2.t0(this.O2) && (!bf2.N(this.O2) || !bf2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                tf5 tf5Var = (tf5) bd5Var.c.get(lwcVar);
                if (tf5Var != null) {
                    tf5Var.d.a(z4, z);
                    lwcVar.setEnabled(z4);
                }
                lwcVar.b(true, false);
                return;
            }
            tf5 tf5Var2 = (tf5) bd5Var.c.get(lwcVar);
            if (tf5Var2 != null) {
                tf5Var2.d.a(true, z);
                lwcVar.setEnabled(true);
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
                lwcVar.c(2131230919, -1, 0, 0.1f, true, fi6.M0(2131743057, null), false, z);
            } else if (z3) {
                lwcVar.c(2131230927, -1, 0, 0.3f, true, fi6.M0(2131742793, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                lwcVar.c(2131230922, -1, 0, 0.1f, true, fi6.M0(2131743055, null), false, z);
            } else {
                lwcVar.c(2131230927, -1, 0, 0.1f, true, fi6.M0(2131742793, null), false, z);
            }
            lwcVar.b(z3, z);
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
            lwc lwcVar2 = this.m1;
            if (lwcVar2.getVisibility() == 0) {
                lwcVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                lwcVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        gd9 gd9Var = this.z1;
        if (gd9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            gd9Var.setAlpha(f);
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
            gd9 gd9Var2 = this.z1;
            if (!gd9Var2.O0 && f == 1.0f) {
                gd9Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        bd5 bd5Var = this.k1;
        if (z) {
            bd5Var.setTranslationX(0.0f);
            bd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            bd5Var.setTranslationX(on0Var.e * bm.M(94.0f));
            bd5Var.setTranslationY(0.0f);
            return;
        }
        bd5Var.setTranslationX(0.0f);
        bd5Var.setTranslationY(on0Var.e * bm.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        me5 me5Var = this.D1;
        if (me5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    od5 od5Var = this.P3;
                    od5Var.getClass();
                    if (od5Var.x.get(xa7.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long C1 = xa7.C1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = ij7.s1(i4).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = ij7.s1(i4).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(klc.k(user, true), new whc(bm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new whc(bm.o()), 0);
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
                String J0 = fi6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                me5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            sva subtitleTextView = me5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(fi6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                me5Var.invalidate();
                float f3 = 0.0f;
                me5Var.getSubtitleTextView().setPivotX(0.0f);
                me5Var.getSubtitleTextView().setPivotY(me5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = me5Var.getSubtitleTextView().animate();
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
                bm.U3(me5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        kd5 kd5Var = this.a4;
        if (z) {
            kd5Var.setTranslationX(0.0f);
            kd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            kd5Var.setTranslationX(on0Var.e * bm.M(94.0f));
            kd5Var.setTranslationY(0.0f);
            return;
        }
        kd5Var.setTranslationX(0.0f);
        kd5Var.setTranslationY(on0Var.e * bm.M(94.0f));
    }

    public final void I1(boolean z) {
        ze2 ze2Var = this.P2;
        fd5 fd5Var = this.T2;
        if (ze2Var == null) {
            if (bf2.W(this.O2)) {
                fd5Var.b(fi6.M0(2131743016, null), z);
                return;
            } else {
                fd5Var.b(fi6.M0(2131742895, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ze2Var.b.title);
        me5 me5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(me5Var.getTitle())) {
                ze2 ze2Var2 = this.P2;
                me5 me5Var2 = this.D1;
                if (z) {
                    me5Var2.R(ze2Var2.b.title, true, 180L, null);
                    me5Var.getTitleTextView().setOnClickListener(new gc5(this, (byte) 7));
                } else {
                    me5Var2.setTitle(ze2Var2.b.title);
                }
                fd5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(me5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                me5 me5Var3 = this.D1;
                if (z) {
                    me5Var3.R(chat2.title, true, 180L, null);
                    me5Var.getTitleTextView().setOnClickListener(new gc5(this, (byte) 8));
                } else {
                    me5Var3.setTitle(chat2.title);
                }
                if (bf2.W(this.O2)) {
                    if (d1()) {
                        fd5Var.b(this.O2.title, z);
                    } else {
                        fd5Var.b(fi6.M0(2131743001, null), z);
                    }
                } else {
                    fd5Var.b(fi6.M0(2131742860, null), z);
                }
            } else if (this.O2 == null) {
                me5Var.setTitle(fi6.M0(2131751782, null));
                fd5Var.b(fi6.M0(2131751782, null), z);
            }
        }
        sva titleTextView = me5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new pf5(titleTextView));
                TextView textView = fd5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new pf5(textView), (Drawable) null);
                TextView nextTextView = fd5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new pf5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            fd5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            fd5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        mdd mddVar = this.s3;
        float f2 = -((mddVar.d() - this.b.getPaddingBottom()) + f + (bm.M(68.0f) * this.l5.e) + bm.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * bm.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * bm.M(94.0f)) - (bm.M(104.0f) * this.P3.c)) - bm.M(91.0f);
        }
        float U1 = bm.U1(M, f2, mddVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + U1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - bm.M(250.0f));
        lf6 lf6Var = this.g3;
        if (lf6Var != null) {
            i = lf6Var.getContentHeight();
            lf6Var.setTranslationY(U1);
        } else {
            i = 0;
        }
        float f3 = i;
        mg5 mg5Var = this.R1;
        mg5Var.setTranslationY(U1 - f3);
        mg5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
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
            me5 me5Var = this.D1;
            frameLayout.setTranslationY(bm.U1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + bm.M(10.0f), me5Var.getY() + (-this.E.getTop()) + me5Var.getHeight(), f));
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
        tg5 tg5Var = this.K4;
        if (tg5Var != null) {
            tg5Var.a.setRoundCorners(bm.M(8.0f));
            tg5 tg5Var2 = this.K4;
            tg5Var2.h = false;
            tg5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        hi5 hi5Var = this.I4;
        if (hi5Var != null && !this.M4 && hi5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        hi5 hi5Var2 = this.I4;
        if (hi5Var2 != null) {
            hi5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        xf5 xf5Var = this.L4;
        if (xf5Var != null) {
            xf5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = vxb.th;
            iArr[0] = vxb.v0(null, i2, false);
            iArr[1] = bm.T0(this.J3, 1.0f, vxb.v0(null, vxb.uh, false), vxb.v0(null, vxb.ih, false));
            iArr[2] = bm.T0(this.J3, 1.0f, vxb.v0(null, vxb.Tg, false), vxb.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = vxb.v0(null, vxb.sh, false);
            iArr[1] = bm.T0(this.J3, 1.0f, vxb.v0(null, vxb.hh, false), vxb.v0(null, vxb.ih, false));
            iArr[2] = vxb.v0(null, vxb.gh, false);
        } else if (i == 1) {
            iArr[0] = vxb.v0(null, vxb.ph, false);
            iArr[1] = bm.T0(this.J3, 1.0f, vxb.v0(null, vxb.kh, false), vxb.v0(null, vxb.lh, false));
            iArr[2] = vxb.v0(null, vxb.jh, false);
        } else if (c1(i)) {
            iArr[0] = vxb.v0(null, vxb.Th, false);
            iArr[1] = vxb.v0(null, vxb.Uh, false);
            iArr[2] = vxb.v0(null, vxb.Vh, false);
        } else {
            int i3 = vxb.th;
            iArr[0] = vxb.v0(null, i3, false);
            iArr[1] = bm.T0(this.J3, 1.0f, vxb.v0(null, vxb.vh, false), vxb.v0(null, vxb.wh, false));
            iArr[2] = bm.T0(this.J3, 1.0f, vxb.v0(null, vxb.Tg, false), vxb.v0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = hp2.f(0.5f, vxb.v0(null, vxb.Rh, false), vxb.v0(null, vxb.Th, false));
        } else if (i == 1) {
            iArr[3] = hp2.f(0.75f, vxb.v0(null, vxb.kh, false), hp2.f(0.5f, vxb.v0(null, vxb.oh, false), vxb.v0(null, vxb.qh, false)));
        } else {
            iArr[3] = hp2.f(0.5f, vxb.v0(null, vxb.sh, false), vxb.v0(null, vxb.rh, false));
        }
    }

    public final void Q0(af2 af2Var) {
        af2 af2Var2;
        if (af2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            od5 od5Var = this.P3;
            if (od5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            bf5 bf5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    bf5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                ai5 ai5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (af2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        tg5 tg5Var = (tg5) arrayList3.get(i2);
                        zf5 zf5Var = tg5Var.c;
                        if (zf5Var != null) {
                            zf5Var.setRenderer(null);
                            xf5 xf5Var = tg5Var.d;
                            if (xf5Var != null) {
                                xf5Var.setRenderer(null);
                            }
                            zf5 zf5Var2 = tg5Var.e;
                            if (zf5Var2 != null) {
                                zf5Var2.setRenderer(null);
                            }
                            arrayList.add(tg5Var.x);
                            tg5Var.b(false);
                            tg5Var.animate().alpha(0.0f).setListener(new le5(this, tg5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    ai5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        tg5 tg5Var2 = (tg5) arrayList3.get(i3);
                        if (tg5Var2.e != null && ((af2Var2 = tg5Var2.x) == null || !af2Var2.equals(af2Var))) {
                            arrayList.add(tg5Var2.x);
                            tg5Var2.b(false);
                            xf5 xf5Var2 = tg5Var2.d;
                            if (xf5Var2 != null) {
                                xf5Var2.setRenderer(null);
                            }
                            zf5 zf5Var3 = tg5Var2.c;
                            if (zf5Var3 != null) {
                                zf5Var3.setRenderer(null);
                            }
                            tg5Var2.animate().alpha(0.0f).setListener(new le5(this, tg5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    ai5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        bm.f3(new pi4(this, arrayList, (byte) 24));
                    }
                }
                ViewTreeObserver viewTreeObserver = bf5Var.getViewTreeObserver();
                oq1 oq1Var = new oq1(this, af2Var, !od5Var.b);
                this.e4 = oq1Var;
                viewTreeObserver.addOnPreDrawListener(oq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                bf5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (af2Var != null) {
                kd5 kd5Var = this.a4;
                if (kd5Var.getVisibility() != 0) {
                    kd5Var.setVisibility(0);
                    yf5 yf5Var = this.d4;
                    yf5Var.G(kd5Var, false);
                    this.h2 = true;
                    if (!od5Var.b) {
                        ArrayList arrayList4 = yf5Var.e;
                        lb6 lb6Var = (lb6) kd5Var.getLayoutManager();
                        if (lb6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((af2) arrayList4.get(i)).equals(af2Var)) {
                                    lb6Var.g1(i, bm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = bf5Var.getViewTreeObserver();
                    z zVar = new z(this, af2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                od5Var.h(af2Var);
                bm.Y3(kd5Var);
            } else if (bf5Var.getVisibility() != 0) {
                bf5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = bf5Var.getViewTreeObserver();
                qe5 qe5Var = new qe5(this, (byte) 0);
                this.e4 = qe5Var;
                viewTreeObserver3.addOnPreDrawListener(qe5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = bf5Var.getViewTreeObserver();
                qe5 qe5Var2 = new qe5(this, (byte) 1);
                this.e4 = qe5Var2;
                viewTreeObserver4.addOnPreDrawListener(qe5Var2);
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
        TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !bf2.t0(M0)) {
            TLRPC.ChatFull N0 = ij7.s1(i2).N0(U0());
            String K = bf2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = a37.o(ij7.s1(i2).P2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = ij7.l1(this.O2);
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
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new oc5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            od5 od5Var = this.P3;
            if (od5Var.b) {
                return od5Var.getUndoView();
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
            mg5 mg5Var = this.R1;
            if (mg5Var != null) {
                mg5Var.I0(this.j1.a, ze2Var.h(false));
            }
            this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            af5 af5Var = this.K1;
            if (af5Var != null && af5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, vxb.v0(null, vxb.mh, false), 0.3f, false, fi6.M0(2131742918, null), false, true);
                F1(true);
                if (bf2.W(this.O2)) {
                    i = 2131743035;
                } else {
                    i = 2131742934;
                }
                this.n3.setText(fi6.M0(i, null));
                bf5 bf5Var = this.F1;
                bf5Var.setVisibility(0);
                t7 t7Var = this.Y2;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bf5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bf5Var, View.TRANSLATION_Y, bm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(af5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(af5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(af5Var, property, 0.0f);
                sva svaVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(svaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(svaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(svaVar, property, 0.0f);
                sva svaVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(svaVar2, property2, 0.0f), ObjectAnimator.ofFloat(svaVar2, property3, 0.0f), ObjectAnimator.ofFloat(svaVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(f73.g);
                animatorSet.addListener(new re5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = ij7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                de[] deVarArr = {new de(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                ze2 ze2Var = this.P2;
                invitetogroupcall.call = ze2Var.h(ze2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new sc5(this, j, deVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    bm.g3(new tc5(this, deVarArr, sendRequest, (byte) 0), 500L);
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
        int i7 = ov7.x2;
        bf5 bf5Var = this.F1;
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
                        zf4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    bm.g3(new ic5(this, (byte) 3), 3000L);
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
                int childCount = bf5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = bf5Var.getChildAt(i10);
                    if (childAt instanceof hi5) {
                        ((hi5) childAt).a(true, false);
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
                                ArrayList arrayList = ij7.s1(k5Var.a).y;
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
                            if (ri3.D(longValue)) {
                                TLRPC.User X1 = ij7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || klc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = ij7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !bf2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == ov7.z2) {
            od5 od5Var = this.P3;
            if (od5Var.b && this.P2 != null) {
                boolean c = od5Var.c();
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && od5Var.b && (af2Var = od5Var.e) != null && ze2Var3.d.f(xa7.C1(af2Var.a.peer)) == null) {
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
                        if (this.P2.P.g(xa7.C1(af2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = af2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && od5Var.d != xa7.C1(groupCallParticipant3.peer)) {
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
            od5Var.setVisibleParticipant(true);
            H1();
        } else if (i == ov7.S4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == ov7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (bf2.W(this.O2)) {
                        M0 = fi6.M0(2131743006, null);
                    } else {
                        M0 = fi6.M0(2131742873, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = o40.l(new StringBuilder(fi6.M0(2131751064, null)), "\n", str);
                } else if (bf2.W(this.O2)) {
                    M0 = fi6.M0(2131743032, null);
                } else {
                    M0 = fi6.M0(2131742924, null);
                }
                AlertDialog$Builder K = dk.K(getContext(), fi6.M0(2131742860, null), M0);
                K.i(new nc5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        } else if (i == ov7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == ov7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = xa7.C1(this.q2);
            ze2 ze2Var4 = this.P2;
            if (ze2Var4 != null && chatFull.id == (-C1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ze2Var4.d.f(C1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                bm.Y3(bf5Var);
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
                            String M03 = fi6.M0(i5, null);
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
        } else if (i == ov7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == ov7.C2) {
            int childCount2 = bf5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                bh9 I = bf5Var.I(bf5Var.getChildAt(i8));
                if (I != null) {
                    View view = I.a;
                    if (view instanceof hi5) {
                        hi5 hi5Var = (hi5) view;
                        if (hi5Var.getParticipant() != null) {
                            hi5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == ov7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = xa7.C1(this.q2);
            if (this.P2 != null && C12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                bm.Y3(bf5Var);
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
                            String M04 = fi6.M0(i3, null);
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
        } else if (i == ov7.l0) {
            y0(true);
            bm.Y3(bf5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = ij7.w5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            bm.Y3(bf5Var);
        } else if (i == ov7.A2) {
            ke5 ke5Var = this.p2;
            if (ke5Var != null) {
                ke5Var.a(true, true);
            }
            z1();
        } else if (i == ov7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            gf5 gf5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            gf5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        zj5 zj5Var = this.u3;
        if (zj5Var != null) {
            zj5Var.dismiss();
        }
        this.h2 = true;
        ov7.e().k(ov7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ov7.f(i).n(this, ov7.O0);
        ov7.f(i2).n(this, ov7.x2);
        ov7.f(i2).n(this, ov7.V);
        ov7.f(i2).n(this, ov7.w1);
        ov7.f(i2).n(this, ov7.C2);
        ov7.f(i2).n(this, ov7.G0);
        ov7.f(i2).n(this, ov7.l0);
        ov7.f(i2).n(this, 2);
        ov7.f(i2).n(this, ov7.A2);
        ov7.f(i2).n(this, ov7.z2);
        ov7.f(i2).n(this, ov7.V3);
        ov7.e().n(this, ov7.S4);
        ov7.e().n(this, ov7.E2);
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
        if (view instanceof zf5) {
            Q0(((zf5) view).getParticipant());
        } else if (view instanceof hi5) {
            v1((hi5) view);
        } else {
            boolean z2 = view instanceof ag5;
            Collection collection = null;
            nf5 nf5Var = this.E1;
            if (z2) {
                ag5 ag5Var = (ag5) view;
                if (ag5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - nf5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - nf5Var.n);
                        } else {
                            int i3 = i - nf5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - nf5Var.s);
                            } else {
                                int i4 = i - nf5Var.f;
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
                                    q06 I = q06.I(this.c, this.H0, ag5Var);
                                    I.l(2131232139, fi6.M0(2131749181, null), new Runnable(this) {
                                        public final sf5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ye2 ye2Var2 = ye2Var;
                                            final sf5 sf5Var = this.b;
                                            sf5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(sf5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            sf5 sf5Var2 = sf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ij7.s1(sf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        sf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ij7.s1(sf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        sf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ze2 ze2Var2 = sf5Var.P2;
                                                    if (ze2Var2 != null) {
                                                        ye2Var2.b = false;
                                                        ze2Var2.k.put(l2, ye2Var2);
                                                        sf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(sf5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            sf5 sf5Var2 = sf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ij7.s1(sf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        sf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ij7.s1(sf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        sf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                                    ij7.s1(sf5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ze2 ze2Var3 = sf5Var.P2;
                                                    if (ze2Var3 != null) {
                                                        ze2Var3.j.remove(l2);
                                                        sf5Var.P2.n.remove(l2);
                                                        sf5Var.P2.k.remove(l2);
                                                        sf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ye2Var.a());
                                    I.b(2131232338, fi6.M0(2131749192, null), new Runnable(this) {
                                        public final sf5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ye2 ye2Var2 = ye2Var;
                                            final sf5 sf5Var = this.b;
                                            sf5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(sf5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            sf5 sf5Var2 = sf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ij7.s1(sf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        sf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ij7.s1(sf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        sf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ze2 ze2Var2 = sf5Var.P2;
                                                    if (ze2Var2 != null) {
                                                        ye2Var2.b = false;
                                                        ze2Var2.k.put(l2, ye2Var2);
                                                        sf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(sf5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            sf5 sf5Var2 = sf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ij7.s1(sf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        sf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ij7.s1(sf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        sf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                                    ij7.s1(sf5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ze2 ze2Var3 = sf5Var.P2;
                                                    if (ze2Var3 != null) {
                                                        ze2Var3.j.remove(l2);
                                                        sf5Var.P2.n.remove(l2);
                                                        sf5Var.P2.k.remove(l2);
                                                        sf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(vxb.Z(bm.M(8.0f), bm.M(8.0f), this.s2.getColor()));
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
                    bundle.putLong("user_id", ag5Var.getUser().id);
                    if (ag5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == nf5Var.x) {
                if (bf2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && bf2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = ij7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    ze2 ze2Var2 = this.P2;
                    zj5 zj5Var = new zj5(context, i5, chat2, N0, ze2Var2.d, ze2Var2.n);
                    this.u3 = zj5Var;
                    zj5Var.setOnDismissListener(new nc5(this, (byte) 3));
                    zj5 zj5Var2 = this.u3;
                    zj5Var2.W1 = new xc5(this);
                    zj5Var2.show();
                }
            } else if (i == nf5Var.y) {
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && ze2Var3.b != null) {
                    rlc rlcVar = new rlc(launchActivity, this.a, new r83());
                    ze2 ze2Var4 = this.P2;
                    if (ze2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(ze2Var4.e).map(new h10((byte) 8)).collect(Collectors.toSet());
                    }
                    rlcVar.o2.addAll(collection);
                    rlcVar.a1(false, true);
                    rlcVar.n2 = new ic5(this, (byte) 9);
                    rlcVar.a1(false, true);
                    rlcVar.p2 = new xg2(this, ze2Var, (byte) 24);
                    rlcVar.show();
                }
            } else if (i == nf5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        ov7.e().k(ov7.G2, new Object[0]);
        ah5.k(getContext());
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
            ((tg5) arrayList.get(i)).j(false);
        }
        ze5 ze5Var = this.A1;
        f6d f6dVar = ze5Var.w;
        if (f6dVar != null) {
            f6dVar.b(false);
        }
        ze5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        kd5 kd5Var = this.a4;
        if (kd5Var.getVisibility() == 0) {
            this.d4.G(kd5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((tg5) arrayList.get(i)).j(true);
        }
        ze5 ze5Var = this.A1;
        f6d f6dVar = ze5Var.w;
        if (f6dVar != null) {
            f6dVar.b(true);
        }
        ze5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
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
                radialProgressView.setProgressColor(vxb.v0(null, vxb.xh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = vxb.Qg;
                t7Var.O(vxb.v0(null, i, false), false);
                t7Var.O(vxb.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(vxb.v0(null, vxb.Ng, false));
            }
            int v0 = vxb.v0(null, vxb.Qg, false);
            u1(this.o3, v0);
            u1(this.p3, v0);
            u1(this.c3, v0);
            u1(this.d3, v0);
            u1(this.e3, v0);
            u1(this.n3, vxb.v0(null, vxb.eh, false));
            u1(this.a3, v0);
            u1(this.b3, v0);
            u1(this.i3, v0);
            u1(this.j3, v0);
            u1(this.k3, v0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void m1(org.telegram.tgnet.TLRPC.GroupCallParticipant r32, final long r33, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.m1(org.telegram.tgnet.TLRPC$GroupCallParticipant, long, int):void");
    }

    public final void n1(boolean r18, defpackage.hi5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.n1(boolean, hi5):void");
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
                j = ri3.n(peer);
            } else {
                j = wkc.h(this.a).n;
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
        bf5 bf5Var = this.F1;
        if (bf5Var.getVisibility() == 0) {
            bm.Y3(bf5Var);
        }
        kd5 kd5Var = this.a4;
        if (kd5Var.getVisibility() == 0) {
            bm.Y3(kd5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((tg5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        ke5 ke5Var = this.p2;
        if (ke5Var != null) {
            ke5Var.a(false, false);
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
            ((tg5) arrayList.get(i)).j(true);
        }
        ke5 ke5Var = this.p2;
        if (ke5Var != null && VoIPService.getSharedInstance() != null) {
            ke5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        od5 od5Var = this.P3;
        if (od5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = od5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = vxb.Sg;
        int v0 = vxb.v0(null, i3, false);
        int i4 = vxb.Pg;
        int T0 = bm.T0(f, 1.0f, v0, vxb.v0(null, i4, false));
        this.K3 = T0;
        this.C1.setBackgroundColor(T0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = bm.T0(max, 1.0f, vxb.v0(null, i3, false), vxb.v0(null, i4, false));
        int T02 = bm.T0(f, 1.0f, vxb.v0(null, vxb.Tg, false), vxb.v0(null, vxb.ch, false));
        gf5 gf5Var = this.e2;
        if (gf5Var != null) {
            gf5Var.j = T02;
            wb wbVar = gf5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.s2.setColor(T02);
        this.t1.setColor(T02);
        this.u1.invalidate();
        bf5 bf5Var = this.F1;
        bf5Var.setGlowColor(T02);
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
        int T03 = bm.T0(f, 1.0f, vxb.v0(null, vxb.mh, false), vxb.v0(null, vxb.nh, false));
        this.p1.a(T03, T03);
        int T04 = bm.T0(f, 1.0f, vxb.v0(null, vxb.Ug, false), vxb.v0(null, vxb.Xg, false));
        int T05 = bm.T0(f, 1.0f, vxb.v0(null, vxb.Vg, false), vxb.v0(null, vxb.ah, false));
        int u0 = vxb.u0(vxb.xi, this.H0);
        int childCount = bf5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = bf5Var.getChildAt(i6);
            if (childAt instanceof bi5) {
                bi5 bi5Var = (bi5) childAt;
                if (b1()) {
                    bi5Var.a(u0, u0);
                } else {
                    bi5Var.a(T05, T04);
                }
            } else {
                boolean z = childAt instanceof hi5;
                me5 me5Var = this.D1;
                if (z) {
                    hi5 hi5Var = (hi5) childAt;
                    if (me5Var.getTag() != null) {
                        i2 = vxb.ah;
                    } else {
                        i2 = vxb.Vg;
                    }
                    hi5Var.f(i2, T05);
                } else if (childAt instanceof ag5) {
                    ag5 ag5Var = (ag5) childAt;
                    if (me5Var.getTag() != null) {
                        i = vxb.ah;
                    } else {
                        i = vxb.Vg;
                    }
                    ag5Var.a(i, T05);
                }
            }
        }
        this.b.invalidate();
        bf5Var.invalidate();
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
        qr3 qr3Var = Utilities.d;
        Objects.requireNonNull(qr3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(qr3Var, (byte) 0), new pc5(this, (byte) 0));
    }

    public final void r1(float f) {
        bf5 bf5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        bh9 M;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        ze2 ze2Var = this.P2;
        if (ze2Var != null && (bf5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(xa7.C1(this.q2))) != null) {
            od5 od5Var = this.P3;
            if (!od5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (M = bf5Var.M(indexOf + this.E1.d)) != null) {
                    View view = M.a;
                    if (view instanceof hi5) {
                        ((hi5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    kd5 kd5Var = this.a4;
                    if (i >= kd5Var.getChildCount()) {
                        break;
                    }
                    xf5 xf5Var = (xf5) kd5Var.getChildAt(i);
                    if (xa7.C1(xf5Var.getParticipant().peer) == xa7.C1(groupCallParticipant.peer)) {
                        xf5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            od5Var.i(groupCallParticipant, f * 15.0f);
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
        bf5 bf5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) bf5Var.getLayoutParams()).topMargin));
        float M2 = f - bm.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        od5 od5Var = this.P3;
        id5 id5Var = this.U2;
        fd5 fd5Var = this.T2;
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
            fd5Var.setScaleX(Math.max(0.9f, i3));
            fd5Var.setScaleY(Math.max(0.9f, i3));
            float f3 = 1.0f - (min * 1.2f);
            fd5Var.setAlpha((1.0f - od5Var.c) * Math.max(0.0f, f3));
            id5Var.setScaleX(Math.max(0.9f, i3));
            id5Var.setScaleY(Math.max(0.9f, i3));
            id5Var.setAlpha((1.0f - od5Var.c) * Math.max(0.0f, f3));
        } else {
            fd5Var.setScaleX(1.0f);
            fd5Var.setScaleY(1.0f);
            fd5Var.setAlpha(1.0f - od5Var.c);
            id5Var.setScaleX(1.0f);
            id5Var.setScaleY(1.0f);
            id5Var.setAlpha(1.0f - od5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        he5 he5Var = this.G1;
        if (he5Var != null) {
            he5Var.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.v1(android.view.View):boolean");
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            bd5 bd5Var = this.k1;
            bd5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            bd5Var.invalidate();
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

    public final void w1(View view) {
        if (this.b2 == null) {
            tm5 tm5Var = new tm5(8, null, getContext(), true);
            this.b2 = tm5Var;
            tm5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, x2f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = bf2.W(this.O2);
            tm5 tm5Var2 = this.b2;
            if (W) {
                tm5Var2.setText(fi6.M0(2131743019, null));
            } else {
                tm5Var2.setText(fi6.M0(2131742901, null));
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
            qr3 qr3Var = Utilities.d;
            Objects.requireNonNull(qr3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(qr3Var, (byte) 0), new pc5(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf5.y0(boolean):void");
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
        lwc lwcVar = this.q1;
        lwc lwcVar2 = this.m1;
        lwc lwcVar3 = this.o1;
        lwc lwcVar4 = this.l1;
        lwc lwcVar5 = this.n1;
        lwc lwcVar6 = this.p1;
        lwc lwcVar7 = this.r1;
        boolean z11 = true;
        bd5 bd5Var = this.k1;
        boolean z12 = false;
        if (ze2Var != null && !ze2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(xa7.C1(this.q2));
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
            bd5Var.c(lwcVar7, true, z);
            bd5Var.c(lwcVar6, true, z);
            bd5Var.c(lwcVar5, z8, z);
            bd5Var.c(lwcVar4, z12, z);
            bd5Var.c(lwcVar3, z7, z);
            bd5Var.c(lwcVar2, z9, z);
            bd5Var.c(lwcVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        bd5Var.c(lwcVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        bd5Var.c(lwcVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        bd5Var.c(lwcVar3, z11, z);
        bd5Var.c(lwcVar5, false, z);
        bd5Var.c(lwcVar4, false, z);
        bd5Var.c(lwcVar2, false, z);
        bd5Var.c(lwcVar, false, z);
    }

    public final void z0(zf5 zf5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (zf5Var.getRenderer() == null) {
                    zf5Var.setRenderer(tg5.c(this.N3, this.P3, zf5Var, null, null, zf5Var.getParticipant(), this.P2, this));
                }
            } else if (zf5Var.getRenderer() != null) {
                zf5Var.getRenderer().setPrimaryView(null);
                zf5Var.setRenderer(null);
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
        TLRPC.Chat M02 = ij7.s1(k5Var.a).M0(Long.valueOf(U0()));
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(xa7.C1(this.q2));
        ze2 ze2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (ze2Var4 != null && !ze2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (doa.E0) {
            i = 2131232271;
        } else {
            i = 2131232270;
        }
        c8Var4.setIcon(i);
        if (doa.E0) {
            i2 = 2131742834;
        } else {
            i2 = 2131742835;
        }
        c8Var4.setSubtext(fi6.M0(i2, null));
        ze2 ze2Var5 = this.P2;
        if (ze2Var5 != null && !ze2Var5.k() && DictationAsr.O()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i3);
        boolean a = if6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744870;
        } else {
            i4 = 2131744871;
        }
        c8Var5.setSubtext(fi6.M0(i4, null));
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
            of5 of5Var = this.S2;
            of5Var.f = z4;
            of5Var.d = 1.0f;
            of5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            ic5 ic5Var = this.t3;
            if (z5) {
                if (ic5Var == null) {
                    ic5 ic5Var2 = new ic5(this, (byte) 6);
                    this.t3 = ic5Var2;
                    bm.g3(ic5Var2, 1000L);
                }
                c8Var8.setText(fi6.M0(2131742877, null));
            } else {
                if (ic5Var != null) {
                    bm.r(ic5Var);
                    this.t3 = null;
                }
                c8Var8.setText(fi6.M0(2131742902, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(fi6.M0(2131742988, null), 2131232363, null);
            } else {
                c8Var9.k(fi6.M0(2131742990, null), 2131232362, null);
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
                    c8Var9.k(fi6.M0(2131742988, null), 2131232363, null);
                    c8Var9.setContentDescription(fi6.M0(2131742988, null));
                } else {
                    c8Var9.k(fi6.M0(2131742990, null), 2131232362, null);
                    c8Var9.setContentDescription(fi6.M0(2131742990, null));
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
            long C1 = xa7.C1(this.q2);
            boolean D = ri3.D(C1);
            int i7 = k5Var.a;
            if (D) {
                M0 = ij7.s1(i7).X1(Long.valueOf(C1));
            } else {
                M0 = ij7.s1(i7).M0(Long.valueOf(-C1));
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
    public final void F(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
