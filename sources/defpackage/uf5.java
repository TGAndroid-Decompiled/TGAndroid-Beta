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
public final class uf5 extends vy0 implements nv7, VoIPService.StateListener, pb4 {
    public static uf5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final bf5 A1;
    public final db9 A2;
    public float A3;
    public boolean A4;
    public final jo B1;
    public boolean B2;
    public tf5 B3;
    public boolean B4;
    public final jd5 C1;
    public final ql0 C2;
    public tf5 C3;
    public RenderNode C4;
    public final oe5 D1;
    public final ql0 D2;
    public long D3;
    public float D4;
    public final pf5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final df5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final je5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final ee5 H4;
    public final he5 I1;
    public final Matrix I2;
    public int I3;
    public ji5 I4;
    public final vva J1;
    public final Paint J2;
    public float J3;
    public bg5 J4;
    public final cf5 K1;
    public float K2;
    public int K3;
    public vg5 K4;
    public final vva L1;
    public float L2;
    public boolean L3;
    public zf5 L4;
    public final kf5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final rh4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public ze2 P2;
    public final qd5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final wd5 Q3;
    public ye5 Q4;
    public final og5 R1;
    public final String R2;
    public final ke5 R3;
    public int R4;
    public final int S1;
    public final qf5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final hd5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final kd5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public iu5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public ff5 X3;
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
    public final md5 a4;
    public int a5;
    public vm5 b2;
    public final c8 b3;
    public final dg9 b4;
    public int b5;
    public vm5 c2;
    public final c8 c3;
    public final ci5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final ag5 d4;
    public int d5;
    public if5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final lf6 f3;
    public final tf1 f4;
    public int f5;
    public ve5 g2;
    public final nf6 g3;
    public boolean g4;
    public int g5;
    public final sd5 h1;
    public boolean h2;
    public final kf6 h3;
    public final ArrayList h4;
    public final ze5 h5;
    public final xc5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final kc5 j4;
    public Integer j5;
    public final dd5 k1;
    public boolean k2;
    public final c8 k3;
    public final id5 k4;
    public final on0 k5;
    public final twc l1;
    public final RectF l2;
    public final c8 l3;
    public final fp3 l4;
    public final on0 l5;
    public final twc m1;
    public boolean m2;
    public final c8 m3;
    public final kc5 m4;
    public final qb4 m5;
    public final twc n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final on0 n5;
    public final twc o1;
    public float o2;
    public final c8 o3;
    public final ud5 o4;
    public final twc p1;
    public me5 p2;
    public final c8 p3;
    public final rd5 p4;
    public final twc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final twc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final ed5 s1;
    public final Paint s2;
    public final vdd s3;
    public final db9 s4;
    public final Paint t1;
    public final ArrayList t2;
    public kc5 t3;
    public byte t4;
    public final de5 u1;
    public final ArrayList u2;
    public bk5 u3;
    public boolean u4;
    public final ce5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final ae5 w1;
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
    public jd9 z1;
    public final db9 z2;
    public final tf5[] z3;
    public final nd5 z4;

    public uf5(final LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((yxb) null, (Context) launchActivity, true, true);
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
        this.s3 = new vdd(new kc5(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new tf5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new tf1();
        this.h4 = new ArrayList();
        this.j4 = new kc5(this, (byte) 0);
        this.k4 = new id5(this);
        this.l4 = new fp3((byte) 12);
        this.m4 = new kc5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new ze5(this);
        f73 f73Var = f73.f;
        this.k5 = new on0(2, this, f73Var, 350L);
        this.l5 = new on0(3, this, f73Var, 220L, true);
        this.m5 = new qb4(4, this, f73Var, 350L);
        final uf5 uf5Var = this;
        uf5Var.n5 = new on0(5, this, f73Var, 350L);
        bm.T(uf5Var.getWindow());
        uf5Var.Q0 = true;
        uf5Var.j1 = k5Var;
        uf5Var.P2 = ze2Var;
        uf5Var.N2 = inputPeer;
        uf5Var.O2 = chat;
        uf5Var.R2 = str;
        uf5Var.a = k5Var.a;
        uf5Var.Q2 = z;
        uf5Var.H0 = new r83();
        uf5Var.O0 = true;
        uf5Var.P0 = true;
        uf5Var.S1 = lj7.s1(uf5Var.a).n4.F.f();
        uf5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        uf5Var.x0 = new td5(uf5Var);
        uf5Var.r = true;
        uf5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            uf5Var.getWindow().setNavigationBarColor(-16777216);
        }
        uf5Var.s = true;
        uf5Var.E0 = -1;
        uf5Var.H4 = new ee5(uf5Var);
        uf5Var.setOnDismissListener(new pc5(uf5Var, (byte) 0));
        uf5Var.o0 = (byte) 75;
        pf5 pf5Var = new pf5(uf5Var, launchActivity);
        uf5Var.E1 = pf5Var;
        rj2 rj2Var = new rj2(true);
        int i2 = cyb.Zg;
        rj2Var.b(cyb.t0(i2));
        rj2Var.d();
        oe5 oe5Var = new oe5(uf5Var, launchActivity, rj2Var);
        uf5Var.D1 = oe5Var;
        oe5Var.setSubtitle("");
        oe5Var.getSubtitleTextView().setVisibility(0);
        oe5Var.v();
        oe5Var.getAdditionalSubtitleTextView().setPadding(bm.M(24.0f), 0, 0, 0);
        bm.T3(1.0f, oe5Var.getAdditionalSubtitleTextView(), uf5Var.i4, false);
        oe5Var.getAdditionalSubtitleTextView().setTextColor(cyb.t0(i2));
        int i3 = cyb.Ug;
        ezb.l(oe5Var, 6, i3, null);
        oe5Var.setBackButtonImage(2131231246);
        oe5Var.setOccupyStatusBar(false);
        oe5Var.setAllowOverlayTitle(false);
        int i4 = cyb.Qg;
        ezb.l(oe5Var, 1, i4, null);
        ezb.l(oe5Var, 3, cyb.t8, null);
        ezb.c(oe5Var, i4);
        ezb.l(oe5Var, 6, i3, null);
        oe5Var.setActionBarMenuOnItemClick(new we5(uf5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            uf5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                uf5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                uf5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                uf5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new lc5(uf5Var, (byte) 2);
        k5Var.c().b(uf5Var, rv7.x2);
        k5Var.c().b(uf5Var, rv7.O0);
        k5Var.c().b(uf5Var, rv7.V);
        k5Var.c().b(uf5Var, rv7.w1);
        k5Var.c().b(uf5Var, rv7.C2);
        k5Var.c().b(uf5Var, rv7.G0);
        k5Var.c().b(uf5Var, rv7.l0);
        k5Var.c().b(uf5Var, 2);
        k5Var.c().b(uf5Var, rv7.A2);
        k5Var.c().b(uf5Var, rv7.z2);
        k5Var.c().b(uf5Var, rv7.V3);
        rv7.e().b(uf5Var, rv7.S4);
        rv7.e().b(uf5Var, rv7.E2);
        uf5Var.U1 = launchActivity.getResources().getDrawable(2131232755).mutate();
        db9 db9Var = new db9(2131624343, bm.M(46.0f), bm.M(46.0f), true, null);
        uf5Var.z2 = db9Var;
        uf5Var.A2 = new db9(2131624046, bm.M(46.0f), bm.M(46.0f), true, null);
        bf5 bf5Var = new bf5(uf5Var, launchActivity);
        uf5Var.A1 = bf5Var;
        uf5Var.b = bf5Var;
        bf5Var.setClipToPadding(false);
        uf5Var.b.setFocusable(true);
        uf5Var.b.setFocusableInTouchMode(true);
        uf5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = uf5Var.b;
        int i5 = uf5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        uf5Var.b.setKeepScreenOn(true);
        uf5Var.b.setClipChildren(false);
        uf5Var.O1 = new ImageReceiver(uf5Var.b);
        if (inputPeer != null) {
            vva vvaVar = new vva(launchActivity);
            uf5Var.J1 = vvaVar;
            vvaVar.setGravity(17);
            vvaVar.setTextColor(-1);
            vvaVar.setTypeface(bm.o());
            vvaVar.setTextSize(18);
            vvaVar.k(hi6.L0(2131742989));
            uf5Var.b.addView(vvaVar, h3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            cf5 cf5Var = new cf5(uf5Var, launchActivity);
            uf5Var.K1 = cf5Var;
            cf5Var.setGravity(17);
            cf5Var.setTextColor(-1);
            cf5Var.setTypeface(bm.o());
            cf5Var.setTextSize(60);
            uf5Var.b.addView(cf5Var, h3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            vva vvaVar2 = new vva(launchActivity);
            uf5Var.L1 = vvaVar2;
            vvaVar2.setGravity(17);
            vvaVar2.setTextColor(-1);
            vvaVar2.setTypeface(bm.o());
            vvaVar2.setTextSize(18);
            uf5Var.b.addView(vvaVar2, h3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        df5 df5Var = new df5(uf5Var, launchActivity);
        uf5Var.F1 = df5Var;
        df5Var.setClipToPadding(false);
        df5Var.setClipChildren(false);
        kf5 kf5Var = new kf5(uf5Var);
        uf5Var.M1 = kf5Var;
        kf5Var.o = f73Var;
        kf5Var.d = (short) 350;
        kf5Var.c = (short) 350;
        kf5Var.e = (short) 350;
        kf5Var.C = false;
        df5Var.setItemAnimator(kf5Var);
        df5Var.setOnScrollListener(new ef5(uf5Var));
        df5Var.setVerticalScrollBarEnabled(false);
        uf5Var.getContext();
        rh4 rh4Var = new rh4(q5 ? 6 : 2, df5Var);
        uf5Var.N1 = rh4Var;
        df5Var.setLayoutManager(rh4Var);
        xc5 xc5Var = new xc5(uf5Var);
        uf5Var.i1 = xc5Var;
        rh4Var.O = xc5Var;
        df5Var.i(new yc5(uf5Var));
        rh4Var.W = false;
        uf5Var.b.addView(df5Var, h3f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        df5Var.setAdapter(pf5Var);
        df5Var.setTopBottomSelectorRadius(13);
        ezb.I(cyb.Ng, df5Var);
        df5Var.setOnItemClickListener(new ww2(uf5Var, launchActivity, ze2Var, (byte) 13));
        df5Var.setOnItemLongClickListener(new lc5(uf5Var, (byte) 3));
        dg9 dg9Var = new dg9(launchActivity);
        uf5Var.b4 = dg9Var;
        uf5Var.b.addView(dg9Var, h3f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ci5 ci5Var = new ci5(ze2Var, uf5Var.a, uf5Var);
        uf5Var.c4 = ci5Var;
        dg9Var.setAdapter(ci5Var);
        ac5 ac5Var = new ac5(6, false);
        dg9Var.setLayoutManager(ac5Var);
        ac5Var.O = new ad5(uf5Var);
        dg9Var.setOnItemClickListener(new rf9(uf5Var) {
            public final uf5 b;

            {
                this.b = uf5Var;
            }

            @Override
            public final void c(int i6, View view) {
                byte b = r2;
                uf5 uf5Var2 = this.b;
                switch (b) {
                    case 0:
                        zf5 zf5Var = (zf5) view;
                        if (zf5Var.getVideoParticipant() == null) {
                            uf5Var2.Q0(new af2(zf5Var.getParticipant(), false));
                            return;
                        } else {
                            uf5Var2.Q0(zf5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        bg5 bg5Var = (bg5) view;
                        if (bg5Var.getParticipant() != null) {
                            uf5Var2.Q0(bg5Var.getParticipant());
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
        dg9Var.setItemAnimator(new bd5(uf5Var));
        dg9Var.setOnScrollListener(new cd5(uf5Var));
        ci5Var.H(dg9Var, false, false);
        dg9Var.setVisibility(8);
        dd5 dd5Var = new dd5(uf5Var, launchActivity);
        uf5Var.k1 = dd5Var;
        int t0 = cyb.t0(cyb.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        uf5Var.I2 = new Matrix();
        uf5Var.H2 = new RadialGradient(0.0f, 0.0f, bm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        uf5Var.J2 = paint;
        paint.setShader(uf5Var.H2);
        ql0 ql0Var = new ql0(9);
        uf5Var.C2 = ql0Var;
        ql0 ql0Var2 = new ql0(12);
        uf5Var.D2 = ql0Var2;
        ql0Var.a = bm.M(62.0f) * 0.45454547f;
        ql0Var.b = bm.M(72.0f) * 0.45454547f;
        ql0Var.b();
        ql0Var2.a = bm.M(65.0f) * 0.45454547f;
        ql0Var2.b = bm.M(75.0f) * 0.45454547f;
        ql0Var2.b();
        int i6 = cyb.rh;
        ql0Var.d.setColor(hp2.o(cyb.t0(i6), 38));
        ql0Var2.d.setColor(hp2.o(cyb.t0(i6), 76));
        twc twcVar = new twc(launchActivity, 50.0f);
        uf5Var.o1 = twcVar;
        twcVar.setCheckable(true);
        twcVar.setTextSize(12);
        dd5Var.a(twcVar);
        twcVar.setOnClickListener(new ic5(uf5Var, (byte) 6));
        twc twcVar2 = new twc(launchActivity, 50.0f);
        uf5Var.n1 = twcVar2;
        twcVar2.setCheckable(true);
        twcVar2.setTextSize(12);
        twcVar2.d(false, false);
        twcVar2.setCrossOffset(-bm.O(3.5f));
        twcVar2.c(2131230929, -1, 0, 1.0f, true, hi6.L0(2131743043), false, false);
        twc twcVar3 = new twc(launchActivity, 50.0f);
        uf5Var.l1 = twcVar3;
        twcVar3.setCheckable(true);
        twcVar3.setTextSize(12);
        twcVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        twcVar3.addView((View) imageView, h3f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        db9 db9Var2 = new db9(2131623962, bm.M(24.0f), bm.M(24.0f), true, null);
        uf5Var.s4 = db9Var2;
        imageView.setAnimation(db9Var2);
        twcVar3.setOnClickListener(new ic5(uf5Var, (byte) 9));
        dd5Var.a(twcVar3);
        twc twcVar4 = new twc(launchActivity, 50.0f);
        uf5Var.m1 = twcVar4;
        twcVar4.setCheckable(true);
        twcVar4.setTextSize(12);
        twcVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        uf5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        uf5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        twcVar4.addView(imageView2, h3f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        twcVar4.setOnClickListener(new ic5(uf5Var, (byte) 10));
        dd5Var.a(twcVar4);
        dd5Var.a(twcVar2);
        twc twcVar5 = new twc(launchActivity, 50.0f);
        uf5Var.p1 = twcVar5;
        twcVar5.setTextSize(12);
        twcVar5.c(2131230921, -1, cyb.t0(cyb.mh), 0.3f, false, hi6.L0(2131742918), false, false);
        twcVar5.setOnClickListener(new View.OnClickListener(uf5Var) {
            public final uf5 b;

            {
                this.b = uf5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                uf5 uf5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = uf5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            uf5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                uf5Var2.Y1[0].d(1, false);
                                if (uf5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    me5 me5Var = new me5(uf5Var2, launchActivity3, z2);
                                    uf5Var2.p2 = me5Var;
                                    me5Var.setBottomPadding(uf5Var2.b.getPaddingBottom());
                                    uf5Var2.c.addView(uf5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            uf5Var2.G1(true, false);
                            uf5Var2.F1(false);
                            uf5Var2.P2.B();
                            uf5Var2.y0(true);
                            uf5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        qd5 qd5Var = uf5Var2.P3;
                        dx3 dx3Var = qd5Var.i0;
                        if (qd5Var.h0) {
                            bm.r(dx3Var);
                        }
                        bm.g3(dx3Var, 3000L);
                        qd5Var.h0 = true;
                        ze2 ze2Var2 = uf5Var2.P2;
                        if (ze2Var2 != null && !ze2Var2.k()) {
                            uf5Var2.z1();
                            uf5.g1(launchActivity3, new kc5(uf5Var2, (byte) 5), false, false);
                            return;
                        }
                        uf5Var2.dismiss();
                        return;
                }
            }
        });
        twc twcVar6 = new twc(launchActivity, 50.0f);
        uf5Var.q1 = twcVar6;
        twcVar6.setCheckable(true);
        twcVar6.b(true, false);
        twcVar6.setTextSize(12);
        twcVar6.c(2131231191, -1, 0, 1.0f, true, hi6.L0(2131742848), false, false);
        ed5 ed5Var = new ed5(uf5Var, launchActivity);
        uf5Var.s1 = ed5Var;
        ed5Var.setAnimation(db9Var);
        ed5Var.setScaleType(ImageView.ScaleType.CENTER);
        twc twcVar7 = new twc(launchActivity, 50.0f);
        uf5Var.r1 = twcVar7;
        twcVar7.setDrawBackground(false);
        twcVar7.setTextSize(12);
        twcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        twcVar7.addView(ed5Var, h3f.e(50, 50, 49));
        dd5Var.a(twcVar7);
        twcVar7.setOnClickListener(new gd5(uf5Var));
        dd5Var.a(twcVar6);
        dd5Var.a(twcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        uf5Var.T1 = radialProgressView;
        radialProgressView.setSize(bm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(cyb.t0(cyb.xh));
        oe5Var.setAlpha(0.0f);
        oe5Var.getBackButton().setScaleX(0.9f);
        oe5Var.getBackButton().setScaleY(0.9f);
        oe5Var.getBackButton().setTranslationX(-bm.M(14.0f));
        oe5Var.getTitleTextView().setTranslationY(bm.M(23.0f));
        oe5Var.getSubtitleTextView().setTranslationY(bm.M(20.0f));
        oe5Var.getAdditionalSubtitleTextView().setTranslationY(bm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, cyb.t0(i));
        uf5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(hi6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new lc5(uf5Var, (byte) 5));
        int i7 = cyb.Rg;
        ezb.Q(t7Var, cyb.b0(cyb.t0(i7), 6), null, ezb.M(i7));
        t7Var.setOnClickListener(new ic5(uf5Var, (byte) 11));
        t7Var.O(cyb.t0(i), false);
        t7Var.O(cyb.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, cyb.t0(i));
        uf5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232439);
        t7Var2.setContentDescription(hi6.L0(2131754803));
        ezb.Q(t7Var2, cyb.b0(cyb.t0(i7), 6), null, ezb.M(i7));
        t7Var2.setOnClickListener(new ic5(uf5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, cyb.t0(i));
        uf5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232362);
        t7Var3.setContentDescription(hi6.L0(2131754803));
        ezb.Q(t7Var3, cyb.b0(cyb.t0(i7), 6), null, ezb.M(i7));
        t7Var3.setOnClickListener(new ic5(uf5Var, (byte) 0));
        hd5 hd5Var = new hd5(uf5Var, launchActivity, launchActivity);
        uf5Var.T2 = hd5Var;
        ?? view = new View(launchActivity);
        uf5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        uf5Var.V2 = paint2;
        paint2.setColor(-12761513);
        kd5 kd5Var = new kd5(uf5Var, uf5Var.getContext());
        uf5Var.U2 = kd5Var;
        ezb.X(kd5Var, i, uf5Var.H0);
        kd5Var.setTextSize(1, 11.0f);
        kd5Var.setText(hi6.L0(2131743028));
        kd5Var.setMaxLines(1);
        kd5Var.setGravity(17);
        kd5Var.setTypeface(bm.o());
        kd5Var.setPadding(bm.M(8.0f), bm.M(0.0f), bm.M(8.0f), bm.M(0.0f));
        if (!uf5Var.d1()) {
            kd5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(uf5Var.getContext());
        uf5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(hd5Var, h3f.l(1.0f, 0, -2));
        linearLayout.addView(kd5Var, h3f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        uf5Var.b.addView((View) view, h3f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        uf5Var.b.addView(linearLayout, h3f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        uf5Var.b.addView(oe5Var, h3f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        uf5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, h3f.o(48, 48));
        linearLayout2.addView(t7Var2, h3f.o(48, 48));
        linearLayout2.addView(t7Var, h3f.o(48, 48));
        uf5Var.b.addView(linearLayout2, h3f.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        uf5Var.V1 = view2;
        view2.setAlpha(0.0f);
        ezb.h(cyb.P5, null, view2);
        uf5Var.b.addView(view2, h3f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            uf5Var.Y1[i8] = new ld5(uf5Var, launchActivity);
            uf5Var.Y1[i8].setAdditionalTranslationY(bm.M(10.0f));
            uf5Var.Y1[i8].setTranslationZ(bm.M(5.0f));
            uf5Var.b.addView(uf5Var.Y1[i8], h3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        uf5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        uf5Var.X2.h(l5Var, bm.M(48.0f));
        uf5Var.X2.setShowSubmenuByMove(false);
        int i9 = cyb.Ng;
        ezb.Q(l5Var, cyb.V(cyb.t0(i9), 6, 6), null, ezb.M(i9));
        t7 t7Var4 = uf5Var.X2;
        c8 d = t7Var4.d(1, 0, null, hi6.L0(2131742955), true, true, t7Var4.n0);
        uf5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = uf5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, hi6.L0(2131742908), true, true, t7Var5.n0);
        uf5Var.m3 = d2;
        d2.o(false, true);
        int i10 = cyb.fh;
        d.setCheckColor(i10);
        d.d(cyb.t0(i10), cyb.t0(i10));
        d2.setCheckColor(i10);
        d2.d(cyb.t0(i10), cyb.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(cyb.t0(cyb.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = uf5Var.X2.f(null, hi6.L0(2131742953), 10, true, 2131232440);
        uf5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = uf5Var.X2.f(null, hi6.L0(2131742836), 11, true, 2131232271);
        uf5Var.d3 = f2;
        f2.setItemHeight(56);
        lf6 lf6Var = new lf6(kf6.a());
        uf5Var.f3 = lf6Var;
        c8 f3 = uf5Var.X2.f(lf6Var, hi6.L0(2131744872), 14, false, 0);
        uf5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232370);
        f3.setSubtext(hi6.L0(kf6.a() ? 2131744870 : 2131744871));
        f3.getRightIcon().setBackground(cyb.b0(cyb.t0(i9), 1));
        int i11 = (hi6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = hi6.a0;
        rightIcon.setLayoutParams(h3f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(hp2.f(0.3f, cyb.t0(cyb.Pg), -16777216));
        boolean z3 = hi6.a0;
        FrameLayout.LayoutParams d3 = h3f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = hi6.a0 ? bm.M(60.0f) : 0;
                layoutParams.rightMargin = hi6.a0 ? 0 : bm.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        uf5Var.e3.getRightIcon().setContentDescription(hi6.L0(2131744843));
        uf5Var.e3.getRightIcon().setOnClickListener(new ic5(uf5Var, (byte) 1));
        TextView b = uf5Var.X2.b(hp2.f(0.3f, cyb.t0(cyb.Pg), -16777216));
        uf5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = uf5Var.X2.f(uf5Var.S2, hi6.L0(bf2.W(uf5Var.O2) ? 2131743039 : 2131742938), 6, true, 2131232126);
        uf5Var.b3 = f4;
        c8 f5 = uf5Var.X2.f(uf5Var.S2, hi6.L0(2131742939), 7, false, 2131232286);
        uf5Var.i3 = f5;
        c8 e = uf5Var.X2.e(3, 2131232213, hi6.L0(2131742891));
        uf5Var.a3 = e;
        qf5 qf5Var = new qf5();
        uf5Var.S2 = qf5Var;
        c8 e2 = uf5Var.X2.e(9, 2131232362, hi6.L0(2131742990));
        uf5Var.k3 = e2;
        c8 f6 = uf5Var.X2.f(qf5Var, hi6.L0(2131742902), 5, true, 0);
        uf5Var.j3 = f6;
        qf5Var.g = f6.getImageView();
        c8 e3 = uf5Var.X2.e(12, 2131231903, hi6.L0(2131743038));
        uf5Var.o3 = e3;
        c8 e4 = uf5Var.X2.e(13, 2131230781, hi6.L0(2131743040));
        uf5Var.p3 = e4;
        c8 e5 = uf5Var.X2.e(4, 2131232097, hi6.L0(uf5Var.b1() ? 2131742933 : bf2.W(uf5Var.O2) ? 2131743035 : 2131742934));
        uf5Var.n3 = e5;
        uf5Var.X2.setPopupItemsSelectorColor(cyb.t0(cyb.Ng));
        uf5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = cyb.Qg;
        e3.d(cyb.t0(i13), cyb.t0(i13));
        e4.d(cyb.t0(i13), cyb.t0(i13));
        uf5Var.c3.d(cyb.t0(i13), cyb.t0(i13));
        uf5Var.d3.d(cyb.t0(i13), cyb.t0(i13));
        u1(uf5Var.e3, cyb.t0(i13));
        int i14 = cyb.eh;
        e5.d(cyb.t0(i14), cyb.t0(i14));
        e.d(cyb.t0(i13), cyb.t0(i13));
        f4.d(cyb.t0(i13), cyb.t0(i13));
        f5.d(cyb.t0(i13), cyb.t0(i13));
        f6.d(cyb.t0(i13), cyb.t0(i13));
        e2.d(cyb.t0(i13), cyb.t0(i13));
        if (uf5Var.P2 != null) {
            uf5Var.Y0();
        }
        if (uf5Var.b1()) {
            uf5Var.e2 = new if5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            uf5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        uf5Var.I1(false);
        uf5Var.D1.getTitleTextView().setOnClickListener(new ic5(uf5Var, (byte) 2));
        md5 md5Var = new md5(uf5Var, launchActivity);
        uf5Var.a4 = md5Var;
        nd5 nd5Var = new nd5(uf5Var);
        uf5Var.z4 = nd5Var;
        md5Var.setClipToPadding(false);
        nd5Var.C = false;
        nd5Var.o = f73.f;
        nd5Var.d = (short) 350;
        nd5Var.c = (short) 350;
        nd5Var.e = (short) 350;
        md5Var.setItemAnimator(nd5Var);
        md5Var.setOnScrollListener(new od5(uf5Var));
        md5Var.setClipChildren(false);
        nb6 nb6Var = new nb6();
        nb6Var.i1(0);
        md5Var.setLayoutManager(nb6Var);
        ag5 ag5Var = new ag5(ze2Var, uf5Var.a, uf5Var);
        uf5Var.d4 = ag5Var;
        md5Var.setAdapter(ag5Var);
        ag5Var.F(md5Var, false);
        md5Var.setOnItemClickListener(new rf9(uf5Var) {
            public final uf5 b;

            {
                this.b = uf5Var;
            }

            @Override
            public final void c(int i62, View view5) {
                byte b2 = r2;
                uf5 uf5Var2 = this.b;
                switch (b2) {
                    case 0:
                        zf5 zf5Var = (zf5) view5;
                        if (zf5Var.getVideoParticipant() == null) {
                            uf5Var2.Q0(new af2(zf5Var.getParticipant(), false));
                            return;
                        } else {
                            uf5Var2.Q0(zf5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        bg5 bg5Var = (bg5) view5;
                        if (bg5Var.getParticipant() != null) {
                            uf5Var2.Q0(bg5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        md5Var.setOnItemLongClickListener(new lc5(uf5Var, (byte) 0));
        md5Var.setVisibility(8);
        md5Var.i(new Object());
        qd5 qd5Var = new qd5(uf5Var, launchActivity, uf5Var.F1, md5Var, uf5Var.N3, uf5Var.P2, this);
        uf5Var.P3 = qd5Var;
        qd5Var.setClipChildren(false);
        ag5Var.E(uf5Var.N3, qd5Var);
        if (uf5Var.b4 != null) {
            uf5Var.c4.G(uf5Var.N3, qd5Var);
        }
        rd5 rd5Var = new rd5(uf5Var, launchActivity);
        uf5Var.p4 = rd5Var;
        sd5 sd5Var = new sd5(uf5Var, launchActivity, uf5Var.D1, uf5Var.F1, rd5Var);
        uf5Var.h1 = sd5Var;
        sd5Var.setImagesLayerNum(Integer.MAX_VALUE);
        sd5Var.setInvalidateWithParent(true);
        rd5Var.setProfileGalleryView(sd5Var);
        ud5 ud5Var = new ud5(uf5Var, launchActivity);
        uf5Var.o4 = ud5Var;
        ud5Var.setVisibility(8);
        sd5Var.setVisibility(0);
        sd5Var.b(new vd5(uf5Var));
        wd5 wd5Var = new wd5(uf5Var, launchActivity);
        uf5Var.Q3 = wd5Var;
        uf5Var.b.addView(qd5Var);
        qd5Var.addView(md5Var, h3f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        uf5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        uf5Var.v4 = view5;
        int[] iArr = uf5Var.y4;
        iArr[0] = uf5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, uf5Var.y4);
        uf5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        uf5Var.b.addView(view5, h3f.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        uf5Var.w4 = view6;
        view6.setBackgroundColor(uf5Var.y4[0]);
        uf5Var.b.addView(view6, h3f.e(-1, 0, 83));
        og5 og5Var = new og5(launchActivity);
        uf5Var.R1 = og5Var;
        og5Var.setDelegate(new xd5(uf5Var));
        og5Var.setClickCellDelegate(new yd5(uf5Var));
        ze2 ze2Var2 = uf5Var.P2;
        if (ze2Var2 != null) {
            og5Var.I0(uf5Var.j1.a, ze2Var2.h(false));
        }
        uf5Var.b.addView(og5Var, h3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        nf6 nf6Var = new nf6(launchActivity);
        uf5Var.g3 = nf6Var;
        nf6Var.setOnContentHeightChanged(new kc5(uf5Var, (byte) 1));
        uf5Var.b.addView(nf6Var, h3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        uf5Var.h3 = new kf6(new zd5(uf5Var));
        jo joVar = new jo(launchActivity, false, true, true);
        uf5Var.B1 = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, f73.h);
        joVar.setTypeface(bm.o());
        uf5Var.b.addView(uf5Var.k1);
        ae5 ae5Var = new ae5(uf5Var, launchActivity, uf5Var.A1, LaunchActivity.Q(), uf5Var.H0);
        uf5Var.w1 = ae5Var;
        ae5Var.K = true;
        ae5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(uf5Var.S1)});
        ae5Var.getEditText().setLinkTextColor(-11683585);
        ae5Var.setHint(hi6.L0(2131743486));
        ae5Var.getEditText().addTextChangedListener(new be5(uf5Var));
        ae5Var.v();
        ce5 ce5Var = new ce5(uf5Var, launchActivity);
        uf5Var.v1 = ce5Var;
        uf5Var.b.addView(ce5Var, h3f.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        uf5Var.u1 = frameLayout;
        frameLayout.addView(ae5Var, h3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(joVar, h3f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        joVar.setTranslationY(-bm.M(20.0f));
        uf5Var.b.addView((View) frameLayout, h3f.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        uf5Var.y1 = imageView3;
        int i15 = cyb.c6;
        ezb.R(imageView3, cyb.c0(uf5Var.Q(i15), 1, -1), null, ezb.M(i15), uf5Var.H0);
        int i16 = cyb.Z6;
        yxb yxbVar = uf5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.s(imageView3, i16, yxbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new ic5(uf5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        uf5Var.x1 = imageView4;
        ezb.R(imageView4, cyb.c0(uf5Var.Q(i15), 1, -1), null, ezb.M(i15), uf5Var.H0);
        ezb.s(imageView4, cyb.p6, uf5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new ic5(uf5Var, (byte) 4));
        frameLayout.addView(imageView3, h3f.e(48, 48, 85));
        frameLayout.addView(imageView4, h3f.e(48, 48, 85));
        uf5Var.b.addView(wd5Var);
        ud5Var.addView(sd5Var, h3f.c(-1.0f, -1));
        ud5Var.addView(rd5Var, h3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        uf5Var.b.addView(ud5Var, h3f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        uf5Var.y0(false);
        uf5Var.E1.f();
        if (r5) {
            uf5Var.c4.I(uf5Var.b4, false);
        }
        uf5Var.y2 = uf5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            uf5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (bf2.T(uf5Var.O2) && (chat2 = uf5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            uf5Var.b.addView(textView, h3f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            oy7 oy7Var = new oy7(launchActivity);
            oy7Var.setTextColor(-1);
            oy7Var.setSelectorColor(-9598483);
            oy7Var.setTextOffset(bm.M(10.0f));
            oy7Var.setItemCount(5);
            ?? oy7Var2 = new oy7(launchActivity);
            oy7Var2.setItemCount(5);
            oy7Var2.setTextColor(-1);
            oy7Var2.setSelectorColor(-9598483);
            oy7Var2.setTextOffset(-bm.M(10.0f));
            ?? oy7Var3 = new oy7(launchActivity);
            oy7Var3.setItemCount(5);
            oy7Var3.setTextColor(-1);
            oy7Var3.setSelectorColor(-9598483);
            oy7Var3.setTextOffset(-bm.M(34.0f));
            he5 he5Var = new he5(launchActivity);
            uf5Var.I1 = he5Var;
            he5Var.setLines(1);
            he5Var.setSingleLine(true);
            he5Var.setEllipsize(TextUtils.TruncateAt.END);
            he5Var.setGravity(17);
            he5Var.setTextColor(-1);
            he5Var.setTypeface(bm.o());
            he5Var.setTextSize(1, 14.0f);
            uf5Var.b.addView(he5Var, h3f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            he5Var.setOnClickListener(new mc5(uf5Var, oy7Var, oy7Var2, oy7Var3, chat, k5Var, inputPeer2, (byte) 0));
            je5 je5Var = new je5(launchActivity2, oy7Var, oy7Var2, oy7Var3);
            uf5Var.G1 = je5Var;
            je5Var.setWeightSum(1.0f);
            je5Var.setOrientation(0);
            uf5Var.b.addView(je5Var, h3f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            je5Var.addView(oy7Var, h3f.l(0.5f, 0, 270));
            oy7Var.setMinValue(0);
            oy7Var.setMaxValue(365);
            oy7Var.setWrapSelectorWheel(false);
            oy7Var.setFormatter(new yn0(currentTimeMillis, calendar, i17, (byte) 1));
            mu muVar = new mu(this, oy7Var, (Object) oy7Var2, (Object) oy7Var3, (byte) 12);
            oy7Var.setOnValueChangedListener(muVar);
            oy7Var2.setMinValue(0);
            oy7Var2.setMaxValue(23);
            je5Var.addView((View) oy7Var2, h3f.l(0.2f, 0, 270));
            oy7Var2.setFormatter(new g95((byte) 1));
            oy7Var2.setOnValueChangedListener(muVar);
            oy7Var3.setMinValue(0);
            oy7Var3.setMaxValue(59);
            oy7Var3.setValue(0);
            oy7Var3.setFormatter(new g95((byte) 2));
            je5Var.addView((View) oy7Var3, h3f.l(0.3f, 0, 270));
            oy7Var3.setOnValueChangedListener(muVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            oy7Var.setValue(i18 != i19 ? 1 : 0);
            oy7Var3.setValue(i20);
            oy7Var2.setValue(i21);
            uf5Var = this;
            dk.g(he5Var, textView, 0L, 604800L, 2, oy7Var, oy7Var2, oy7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        ke5 ke5Var = new ke5(uf5Var, (ViewGroup) uf5Var.getWindow().getDecorView(), uf5Var.b);
        uf5Var.R3 = ke5Var;
        ke5Var.E = new le5(uf5Var);
        sd5Var.setPinchToZoomHelper(ke5Var);
        uf5Var.n1.setOnClickListener(new View.OnClickListener(uf5Var) {
            public final uf5 b;

            {
                this.b = uf5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                uf5 uf5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = uf5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            uf5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                uf5Var2.Y1[0].d(1, false);
                                if (uf5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    me5 me5Var = new me5(uf5Var2, launchActivity3, z22);
                                    uf5Var2.p2 = me5Var;
                                    me5Var.setBottomPadding(uf5Var2.b.getPaddingBottom());
                                    uf5Var2.c.addView(uf5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            uf5Var2.G1(true, false);
                            uf5Var2.F1(false);
                            uf5Var2.P2.B();
                            uf5Var2.y0(true);
                            uf5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        qd5 qd5Var2 = uf5Var2.P3;
                        dx3 dx3Var = qd5Var2.i0;
                        if (qd5Var2.h0) {
                            bm.r(dx3Var);
                        }
                        bm.g3(dx3Var, 3000L);
                        qd5Var2.h0 = true;
                        ze2 ze2Var22 = uf5Var2.P2;
                        if (ze2Var22 != null && !ze2Var22.k()) {
                            uf5Var2.z1();
                            uf5.g1(launchActivity3, new kc5(uf5Var2, (byte) 5), false, false);
                            return;
                        }
                        uf5Var2.dismiss();
                        return;
                }
            }
        });
        uf5Var.E1(false);
        uf5Var.z1();
        uf5Var.F1(false);
        uf5Var.G1(false, false);
        uf5Var.p1(0.0f);
        uf5Var.H1();
        uf5Var.b.addView(new FrameLayout(launchActivity2), h3f.e(-1, 200, 87));
        uf5Var.q1.setOnClickListener(new ic5(uf5Var, (byte) 5));
        uf5Var.E0();
        r9f.a(uf5Var.n1);
        r9f.a(uf5Var.o1);
        r9f.a(uf5Var.l1);
        r9f.a(uf5Var.m1);
        r9f.a(uf5Var.r1);
        r9f.a(uf5Var.p1);
        r9f.a(uf5Var.q1);
        ViewGroup viewGroup2 = uf5Var.b;
        lc5 lc5Var = new lc5(uf5Var, (byte) 1);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(viewGroup2, lc5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        uf5 uf5Var;
        TLRPC.GroupCall groupCall;
        ze2 ze2Var;
        if (o5 == null && c0a.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (ze2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = ze2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !ze2Var.k()) {
                        if (c0a.Q0 == null && launchActivity != null) {
                            c0a c0aVar = new c0a(launchActivity, k5Var, ze2Var, lj7.s1(k5Var.a).M0(Long.valueOf(ze2Var.c)));
                            c0a.Q0 = c0aVar;
                            c0aVar.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = lj7.s1(k5Var.a).M0(Long.valueOf(ze2Var.c));
                    ze2Var.b(true);
                    uf5Var = new uf5(launchActivity, k5Var, ze2Var, M0, null, z, str);
                    o5 = uf5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                ze2 g1 = lj7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    uf5 uf5Var2 = new uf5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = uf5Var2;
                    uf5Var = uf5Var2;
                } else {
                    return;
                }
            }
            uf5Var.X1 = launchActivity2;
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
                return hi6.M0(2131743057, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return hi6.M0(2131743055, null);
            } else {
                return hi6.M0(2131743054, null);
            }
        }
        return hi6.M0(2131743053, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return hi6.a0(null, null, 2131743051, str);
            }
            return hi6.M0(2131743052, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return hi6.M0(2131743050, null);
            }
            return hi6.M0(2131743049, null);
        } else {
            return hi6.M0(2131743048, null);
        }
    }

    public static String W0() {
        String[] strArr = k04.h[(int) Math.floor(Math.random() * 8.0d)];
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
                    deVar.S = hi6.M0(2131743022, null);
                    deVar.U = hi6.M0(2131743023, null);
                } else if (bf2.W(chat)) {
                    deVar.S = hi6.M0(2131743025, null);
                    deVar.U = hi6.M0(2131743026, null);
                } else {
                    deVar.S = hi6.M0(2131742915, null);
                    deVar.U = hi6.M0(2131742916, null);
                }
                sharedInstance.getAccount();
                dj2[] dj2VarArr = new dj2[1];
                LinearLayout i = ps9.i(context, 1);
                if (!sharedInstance.isConference() || (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator)) {
                    dj2 dj2Var = new dj2(context, 1);
                    dj2VarArr[0] = dj2Var;
                    dj2Var.setBackground(cyb.K0(false));
                    if (z) {
                        dj2VarArr[0].setTextColor(cyb.v0(null, cyb.d5, false));
                    } else {
                        dj2VarArr[0].setTextColor(cyb.v0(null, cyb.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) dj2VarArr[0].getCheckBoxView();
                        int i2 = cyb.ah;
                        int i3 = cyb.Yg;
                        int i4 = cyb.Wg;
                        checkBoxSquare.s = i2;
                        checkBoxSquare.w = i3;
                        checkBoxSquare.x = i4;
                        checkBoxSquare.invalidate();
                    }
                    dj2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        dj2VarArr[0].e(hi6.M0(2131743024, null), "", false, false, false);
                    } else if (bf2.W(chat)) {
                        dj2VarArr[0].e(hi6.M0(2131743027, null), "", false, false, false);
                    } else {
                        dj2VarArr[0].e(hi6.M0(2131742917, null), "", false, false, false);
                    }
                    dj2 dj2Var2 = dj2VarArr[0];
                    if (hi6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (hi6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var2.setPadding(M, 0, M2, 0);
                    i.addView(dj2VarArr[0], h3f.o(-1, -2));
                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(i);
                deVar.J = cyb.Yg;
                alertDialog$Builder.j(hi6.M0(2131742918, null), new fp1(ze2Var, dj2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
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
                    deVar.k(cyb.v0(null, cyb.dh, false));
                }
                deVar.show();
                if (!z) {
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        ezb.X(textView, cyb.eh, null);
                    }
                    deVar.p(cyb.v0(null, cyb.Qg, false));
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
                    if (ab7.C1(((af2) arrayList.get(i)).a.peer) == ab7.C1(groupCallParticipant.peer)) {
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
        rv7.e().k(rv7.w2, new Object[0]);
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
        df5 df5Var = this.F1;
        int childCount = df5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = df5Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.A1():void");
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
            if (kf6.a() && (ze2Var = this.P2) != null && !ze2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            kf6 kf6Var = this.h3;
            if (z) {
                if (!kf6Var.d) {
                    final kf6 kf6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!kf6Var2.d) {
                        kf6Var2.d = true;
                        final lp3 k0 = DictationAsr.k0(fq3.f(context, i2, j));
                        boolean B = DictationAsr.B();
                        kf6Var2.c = B;
                        if (B) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.G()) {
                                jp3[] Z = DictationAsr.Z();
                                int length = Z.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        jp3 jp3Var = Z[i3];
                                        if (DictationAsr.C(jp3Var) && DictationAsr.K(jp3Var)) {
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
                        sb.append(k0);
                        if (kf6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        ps9.r(str, sb);
                        DictationAsr.B0((jp3) k0.b, false, new kp3() {
                            @Override
                            public final void a(boolean z3) {
                                kf6 kf6Var3 = kf6.this;
                                lp3 lp3Var = k0;
                                if (!kf6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    kf6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new z76(kf6Var3, lp3Var, (byte) 9), "LiveCaptions");
                                kf6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (kf6Var.d) {
                kf6 kf6Var3 = this.h3;
                if (kf6Var3.d) {
                    kf6Var3.d = false;
                    Thread thread = kf6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        kf6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                nf6 nf6Var = this.g3;
                nf6Var.getClass();
                ArrayList arrayList = new ArrayList(nf6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mf6 mf6Var = (mf6) obj;
                    nf6Var.a.remove(mf6Var);
                    nf6Var.removeView(mf6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.C1(int, boolean):void");
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.D0():void");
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
        je5 je5Var = this.G1;
        if ((je5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (je5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            id5 id5Var = this.k4;
            bm.r(id5Var);
            id5Var.run();
            ze2 ze2Var = this.P2;
            df5 df5Var = this.F1;
            if (ze2Var != null && !ze2Var.k()) {
                df5Var.setVisibility(0);
            } else {
                df5Var.setVisibility(4);
            }
            boolean W = bf2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(hi6.M0(2131743042, null));
            } else {
                c8Var.setText(hi6.M0(2131742949, null));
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
        je5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        cf5 cf5Var = this.K1;
        cf5Var.setAlpha(f);
        cf5Var.setScaleX(interpolation);
        cf5Var.setScaleY(interpolation);
        he5 he5Var = this.I1;
        he5Var.setScaleX(f3);
        he5Var.setScaleY(f3);
        he5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != je5Var.getVisibility()) {
            je5Var.setVisibility(i);
            he5Var.setVisibility(i);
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
        qd5 qd5Var = this.P3;
        if (qd5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((vg5) arrayList2.get(i)).f();
                qd5Var.removeView((View) arrayList2.get(i));
                ((vg5) arrayList2.get(i)).e();
                ((vg5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (qd5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(qd5Var);
            }
        }
        kf6 kf6Var = this.h3;
        if (kf6Var.d) {
            kf6Var.d = false;
            Thread thread = kf6Var.e;
            if (thread != null) {
                thread.interrupt();
                kf6Var.e = null;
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
        ch5.k(getContext());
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
                rv7.e().a(new ue5(j, launchActivity2, k5Var), rv7.w2);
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
        de5 de5Var = this.u1;
        de5Var.setAlpha(f);
        ce5 ce5Var = this.v1;
        ce5Var.setAlpha(f);
        if (de5Var.getVisibility() != i) {
            de5Var.setVisibility(i);
            ce5Var.setVisibility(i);
            if (i == 8) {
                ae5 ae5Var = this.w1;
                if (ae5Var.isFocused()) {
                    ae5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        twc twcVar = this.o1;
        if (twcVar != null && twcVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            dd5 dd5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                twcVar.c(2131232445, -1, 0, 0.3f, true, hi6.M0(2131742991, null), false, z);
                if (!bf2.t0(this.O2) && (!bf2.N(this.O2) || !bf2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                vf5 vf5Var = (vf5) dd5Var.c.get(twcVar);
                if (vf5Var != null) {
                    vf5Var.d.a(z4, z);
                    twcVar.setEnabled(z4);
                }
                twcVar.b(true, false);
                return;
            }
            vf5 vf5Var2 = (vf5) dd5Var.c.get(twcVar);
            if (vf5Var2 != null) {
                vf5Var2.d.a(true, z);
                twcVar.setEnabled(true);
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
                twcVar.c(2131230919, -1, 0, 0.1f, true, hi6.M0(2131743057, null), false, z);
            } else if (z3) {
                twcVar.c(2131230927, -1, 0, 0.3f, true, hi6.M0(2131742793, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                twcVar.c(2131230922, -1, 0, 0.1f, true, hi6.M0(2131743055, null), false, z);
            } else {
                twcVar.c(2131230927, -1, 0, 0.1f, true, hi6.M0(2131742793, null), false, z);
            }
            twcVar.b(z3, z);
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
            twc twcVar2 = this.m1;
            if (twcVar2.getVisibility() == 0) {
                twcVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                twcVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        jd9 jd9Var = this.z1;
        if (jd9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            jd9Var.setAlpha(f);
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
            jd9 jd9Var2 = this.z1;
            if (!jd9Var2.O0 && f == 1.0f) {
                jd9Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        dd5 dd5Var = this.k1;
        if (z) {
            dd5Var.setTranslationX(0.0f);
            dd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            dd5Var.setTranslationX(on0Var.e * bm.M(94.0f));
            dd5Var.setTranslationY(0.0f);
            return;
        }
        dd5Var.setTranslationX(0.0f);
        dd5Var.setTranslationY(on0Var.e * bm.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        oe5 oe5Var = this.D1;
        if (oe5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    qd5 qd5Var = this.P3;
                    qd5Var.getClass();
                    if (qd5Var.x.get(ab7.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long C1 = ab7.C1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = lj7.s1(i4).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = lj7.s1(i4).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(rlc.k(user, true), new dic(bm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new dic(bm.o()), 0);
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
                String J0 = hi6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                oe5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            vva subtitleTextView = oe5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(hi6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                oe5Var.invalidate();
                float f3 = 0.0f;
                oe5Var.getSubtitleTextView().setPivotX(0.0f);
                oe5Var.getSubtitleTextView().setPivotY(oe5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = oe5Var.getSubtitleTextView().animate();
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
                bm.U3(oe5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        md5 md5Var = this.a4;
        if (z) {
            md5Var.setTranslationX(0.0f);
            md5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            md5Var.setTranslationX(on0Var.e * bm.M(94.0f));
            md5Var.setTranslationY(0.0f);
            return;
        }
        md5Var.setTranslationX(0.0f);
        md5Var.setTranslationY(on0Var.e * bm.M(94.0f));
    }

    public final void I1(boolean z) {
        ze2 ze2Var = this.P2;
        hd5 hd5Var = this.T2;
        if (ze2Var == null) {
            if (bf2.W(this.O2)) {
                hd5Var.b(hi6.M0(2131743016, null), z);
                return;
            } else {
                hd5Var.b(hi6.M0(2131742895, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ze2Var.b.title);
        oe5 oe5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(oe5Var.getTitle())) {
                ze2 ze2Var2 = this.P2;
                oe5 oe5Var2 = this.D1;
                if (z) {
                    oe5Var2.R(ze2Var2.b.title, true, 180L, null);
                    oe5Var.getTitleTextView().setOnClickListener(new ic5(this, (byte) 7));
                } else {
                    oe5Var2.setTitle(ze2Var2.b.title);
                }
                hd5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(oe5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                oe5 oe5Var3 = this.D1;
                if (z) {
                    oe5Var3.R(chat2.title, true, 180L, null);
                    oe5Var.getTitleTextView().setOnClickListener(new ic5(this, (byte) 8));
                } else {
                    oe5Var3.setTitle(chat2.title);
                }
                if (bf2.W(this.O2)) {
                    if (d1()) {
                        hd5Var.b(this.O2.title, z);
                    } else {
                        hd5Var.b(hi6.M0(2131743001, null), z);
                    }
                } else {
                    hd5Var.b(hi6.M0(2131742860, null), z);
                }
            } else if (this.O2 == null) {
                oe5Var.setTitle(hi6.M0(2131751782, null));
                hd5Var.b(hi6.M0(2131751782, null), z);
            }
        }
        vva titleTextView = oe5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new rf5(titleTextView));
                TextView textView = hd5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new rf5(textView), (Drawable) null);
                TextView nextTextView = hd5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new rf5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            hd5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            hd5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        vdd vddVar = this.s3;
        float f2 = -((vddVar.d() - this.b.getPaddingBottom()) + f + (bm.M(68.0f) * this.l5.e) + bm.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * bm.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * bm.M(94.0f)) - (bm.M(104.0f) * this.P3.c)) - bm.M(91.0f);
        }
        float U1 = bm.U1(M, f2, vddVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + U1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - bm.M(250.0f));
        nf6 nf6Var = this.g3;
        if (nf6Var != null) {
            i = nf6Var.getContentHeight();
            nf6Var.setTranslationY(U1);
        } else {
            i = 0;
        }
        float f3 = i;
        og5 og5Var = this.R1;
        og5Var.setTranslationY(U1 - f3);
        og5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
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
            oe5 oe5Var = this.D1;
            frameLayout.setTranslationY(bm.U1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + bm.M(10.0f), oe5Var.getY() + (-this.E.getTop()) + oe5Var.getHeight(), f));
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
        vg5 vg5Var = this.K4;
        if (vg5Var != null) {
            vg5Var.a.setRoundCorners(bm.M(8.0f));
            vg5 vg5Var2 = this.K4;
            vg5Var2.h = false;
            vg5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        ji5 ji5Var = this.I4;
        if (ji5Var != null && !this.M4 && ji5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        ji5 ji5Var2 = this.I4;
        if (ji5Var2 != null) {
            ji5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        zf5 zf5Var = this.L4;
        if (zf5Var != null) {
            zf5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = cyb.th;
            iArr[0] = cyb.v0(null, i2, false);
            iArr[1] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.uh, false), cyb.v0(null, cyb.ih, false));
            iArr[2] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.Tg, false), cyb.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = cyb.v0(null, cyb.sh, false);
            iArr[1] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.hh, false), cyb.v0(null, cyb.ih, false));
            iArr[2] = cyb.v0(null, cyb.gh, false);
        } else if (i == 1) {
            iArr[0] = cyb.v0(null, cyb.ph, false);
            iArr[1] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.kh, false), cyb.v0(null, cyb.lh, false));
            iArr[2] = cyb.v0(null, cyb.jh, false);
        } else if (c1(i)) {
            iArr[0] = cyb.v0(null, cyb.Th, false);
            iArr[1] = cyb.v0(null, cyb.Uh, false);
            iArr[2] = cyb.v0(null, cyb.Vh, false);
        } else {
            int i3 = cyb.th;
            iArr[0] = cyb.v0(null, i3, false);
            iArr[1] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.vh, false), cyb.v0(null, cyb.wh, false));
            iArr[2] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.Tg, false), cyb.v0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = hp2.f(0.5f, cyb.v0(null, cyb.Rh, false), cyb.v0(null, cyb.Th, false));
        } else if (i == 1) {
            iArr[3] = hp2.f(0.75f, cyb.v0(null, cyb.kh, false), hp2.f(0.5f, cyb.v0(null, cyb.oh, false), cyb.v0(null, cyb.qh, false)));
        } else {
            iArr[3] = hp2.f(0.5f, cyb.v0(null, cyb.sh, false), cyb.v0(null, cyb.rh, false));
        }
    }

    public final void Q0(af2 af2Var) {
        af2 af2Var2;
        if (af2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            qd5 qd5Var = this.P3;
            if (qd5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            df5 df5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    df5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                ci5 ci5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (af2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        vg5 vg5Var = (vg5) arrayList3.get(i2);
                        bg5 bg5Var = vg5Var.c;
                        if (bg5Var != null) {
                            bg5Var.setRenderer(null);
                            zf5 zf5Var = vg5Var.d;
                            if (zf5Var != null) {
                                zf5Var.setRenderer(null);
                            }
                            bg5 bg5Var2 = vg5Var.e;
                            if (bg5Var2 != null) {
                                bg5Var2.setRenderer(null);
                            }
                            arrayList.add(vg5Var.x);
                            vg5Var.b(false);
                            vg5Var.animate().alpha(0.0f).setListener(new ne5(this, vg5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    ci5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        vg5 vg5Var2 = (vg5) arrayList3.get(i3);
                        if (vg5Var2.e != null && ((af2Var2 = vg5Var2.x) == null || !af2Var2.equals(af2Var))) {
                            arrayList.add(vg5Var2.x);
                            vg5Var2.b(false);
                            zf5 zf5Var2 = vg5Var2.d;
                            if (zf5Var2 != null) {
                                zf5Var2.setRenderer(null);
                            }
                            bg5 bg5Var3 = vg5Var2.c;
                            if (bg5Var3 != null) {
                                bg5Var3.setRenderer(null);
                            }
                            vg5Var2.animate().alpha(0.0f).setListener(new ne5(this, vg5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    ci5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        bm.f3(new ri4(this, arrayList, (byte) 24));
                    }
                }
                ViewTreeObserver viewTreeObserver = df5Var.getViewTreeObserver();
                oq1 oq1Var = new oq1(this, af2Var, !qd5Var.b);
                this.e4 = oq1Var;
                viewTreeObserver.addOnPreDrawListener(oq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                df5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (af2Var != null) {
                md5 md5Var = this.a4;
                if (md5Var.getVisibility() != 0) {
                    md5Var.setVisibility(0);
                    ag5 ag5Var = this.d4;
                    ag5Var.G(md5Var, false);
                    this.h2 = true;
                    if (!qd5Var.b) {
                        ArrayList arrayList4 = ag5Var.e;
                        nb6 nb6Var = (nb6) md5Var.getLayoutManager();
                        if (nb6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((af2) arrayList4.get(i)).equals(af2Var)) {
                                    nb6Var.g1(i, bm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = df5Var.getViewTreeObserver();
                    z zVar = new z(this, af2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                qd5Var.h(af2Var);
                bm.Y3(md5Var);
            } else if (df5Var.getVisibility() != 0) {
                df5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = df5Var.getViewTreeObserver();
                se5 se5Var = new se5(this, (byte) 0);
                this.e4 = se5Var;
                viewTreeObserver3.addOnPreDrawListener(se5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = df5Var.getViewTreeObserver();
                se5 se5Var2 = new se5(this, (byte) 1);
                this.e4 = se5Var2;
                viewTreeObserver4.addOnPreDrawListener(se5Var2);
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
        TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !bf2.t0(M0)) {
            TLRPC.ChatFull N0 = lj7.s1(i2).N0(U0());
            String K = bf2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = d37.o(lj7.s1(i2).P2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = lj7.l1(this.O2);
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
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new qc5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            qd5 qd5Var = this.P3;
            if (qd5Var.b) {
                return qd5Var.getUndoView();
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
            og5 og5Var = this.R1;
            if (og5Var != null) {
                og5Var.I0(this.j1.a, ze2Var.h(false));
            }
            this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            cf5 cf5Var = this.K1;
            if (cf5Var != null && cf5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, cyb.v0(null, cyb.mh, false), 0.3f, false, hi6.M0(2131742918, null), false, true);
                F1(true);
                if (bf2.W(this.O2)) {
                    i = 2131743035;
                } else {
                    i = 2131742934;
                }
                this.n3.setText(hi6.M0(i, null));
                df5 df5Var = this.F1;
                df5Var.setVisibility(0);
                t7 t7Var = this.Y2;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(df5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(df5Var, View.TRANSLATION_Y, bm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cf5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cf5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(cf5Var, property, 0.0f);
                vva vvaVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(vvaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(vvaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(vvaVar, property, 0.0f);
                vva vvaVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(vvaVar2, property2, 0.0f), ObjectAnimator.ofFloat(vvaVar2, property3, 0.0f), ObjectAnimator.ofFloat(vvaVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(f73.g);
                animatorSet.addListener(new te5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = lj7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                de[] deVarArr = {new de(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                ze2 ze2Var = this.P2;
                invitetogroupcall.call = ze2Var.h(ze2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new uc5(this, j, deVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    bm.g3(new vc5(this, deVarArr, sendRequest, (byte) 0), 500L);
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
        int i7 = rv7.x2;
        df5 df5Var = this.F1;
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
                        bg4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    bm.g3(new kc5(this, (byte) 3), 3000L);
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
                int childCount = df5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = df5Var.getChildAt(i10);
                    if (childAt instanceof ji5) {
                        ((ji5) childAt).a(true, false);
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
                                ArrayList arrayList = lj7.s1(k5Var.a).y;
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
                                TLRPC.User X1 = lj7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || rlc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = lj7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !bf2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == rv7.z2) {
            qd5 qd5Var = this.P3;
            if (qd5Var.b && this.P2 != null) {
                boolean c = qd5Var.c();
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && qd5Var.b && (af2Var = qd5Var.e) != null && ze2Var3.d.f(ab7.C1(af2Var.a.peer)) == null) {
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
                        if (this.P2.P.g(ab7.C1(af2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = af2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && qd5Var.d != ab7.C1(groupCallParticipant3.peer)) {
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
            qd5Var.setVisibleParticipant(true);
            H1();
        } else if (i == rv7.S4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == rv7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (bf2.W(this.O2)) {
                        M0 = hi6.M0(2131743006, null);
                    } else {
                        M0 = hi6.M0(2131742873, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = o40.l(new StringBuilder(hi6.M0(2131751064, null)), "\n", str);
                } else if (bf2.W(this.O2)) {
                    M0 = hi6.M0(2131743032, null);
                } else {
                    M0 = hi6.M0(2131742924, null);
                }
                AlertDialog$Builder K = dk.K(getContext(), hi6.M0(2131742860, null), M0);
                K.i(new pc5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
        } else if (i == rv7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == rv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = ab7.C1(this.q2);
            ze2 ze2Var4 = this.P2;
            if (ze2Var4 != null && chatFull.id == (-C1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ze2Var4.d.f(C1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                bm.Y3(df5Var);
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
                            String M03 = hi6.M0(i5, null);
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
        } else if (i == rv7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == rv7.C2) {
            int childCount2 = df5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                eh9 I = df5Var.I(df5Var.getChildAt(i8));
                if (I != null) {
                    View view = I.a;
                    if (view instanceof ji5) {
                        ji5 ji5Var = (ji5) view;
                        if (ji5Var.getParticipant() != null) {
                            ji5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == rv7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = ab7.C1(this.q2);
            if (this.P2 != null && C12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                bm.Y3(df5Var);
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
                            String M04 = hi6.M0(i3, null);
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
        } else if (i == rv7.l0) {
            y0(true);
            bm.Y3(df5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = lj7.w5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            bm.Y3(df5Var);
        } else if (i == rv7.A2) {
            me5 me5Var = this.p2;
            if (me5Var != null) {
                me5Var.a(true, true);
            }
            z1();
        } else if (i == rv7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if5 if5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            if5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        bk5 bk5Var = this.u3;
        if (bk5Var != null) {
            bk5Var.dismiss();
        }
        this.h2 = true;
        rv7.e().k(rv7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        rv7.f(i).n(this, rv7.O0);
        rv7.f(i2).n(this, rv7.x2);
        rv7.f(i2).n(this, rv7.V);
        rv7.f(i2).n(this, rv7.w1);
        rv7.f(i2).n(this, rv7.C2);
        rv7.f(i2).n(this, rv7.G0);
        rv7.f(i2).n(this, rv7.l0);
        rv7.f(i2).n(this, 2);
        rv7.f(i2).n(this, rv7.A2);
        rv7.f(i2).n(this, rv7.z2);
        rv7.f(i2).n(this, rv7.V3);
        rv7.e().n(this, rv7.S4);
        rv7.e().n(this, rv7.E2);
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
        if (view instanceof bg5) {
            Q0(((bg5) view).getParticipant());
        } else if (view instanceof ji5) {
            v1((ji5) view);
        } else {
            boolean z2 = view instanceof cg5;
            Collection collection = null;
            pf5 pf5Var = this.E1;
            if (z2) {
                cg5 cg5Var = (cg5) view;
                if (cg5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - pf5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - pf5Var.n);
                        } else {
                            int i3 = i - pf5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - pf5Var.s);
                            } else {
                                int i4 = i - pf5Var.f;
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
                                    s06 I = s06.I(this.c, this.H0, cg5Var);
                                    I.l(2131232139, hi6.M0(2131749181, null), new Runnable(this) {
                                        public final uf5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ye2 ye2Var2 = ye2Var;
                                            final uf5 uf5Var = this.b;
                                            uf5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(uf5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            uf5 uf5Var2 = uf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        uf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        uf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ze2 ze2Var2 = uf5Var.P2;
                                                    if (ze2Var2 != null) {
                                                        ye2Var2.b = false;
                                                        ze2Var2.k.put(l2, ye2Var2);
                                                        uf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(uf5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            uf5 uf5Var2 = uf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        uf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        uf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                                    lj7.s1(uf5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ze2 ze2Var3 = uf5Var.P2;
                                                    if (ze2Var3 != null) {
                                                        ze2Var3.j.remove(l2);
                                                        uf5Var.P2.n.remove(l2);
                                                        uf5Var.P2.k.remove(l2);
                                                        uf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ye2Var.a());
                                    I.b(2131232338, hi6.M0(2131749192, null), new Runnable(this) {
                                        public final uf5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ye2 ye2Var2 = ye2Var;
                                            final uf5 uf5Var = this.b;
                                            uf5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(uf5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            uf5 uf5Var2 = uf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        uf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        uf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ze2 ze2Var2 = uf5Var.P2;
                                                    if (ze2Var2 != null) {
                                                        ye2Var2.b = false;
                                                        ze2Var2.k.put(l2, ye2Var2);
                                                        uf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ye2Var2.a;
                                                    ConnectionsManager.getInstance(uf5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            uf5 uf5Var2 = uf5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        uf5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        uf5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                                    lj7.s1(uf5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ze2 ze2Var3 = uf5Var.P2;
                                                    if (ze2Var3 != null) {
                                                        ze2Var3.j.remove(l2);
                                                        uf5Var.P2.n.remove(l2);
                                                        uf5Var.P2.k.remove(l2);
                                                        uf5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(cyb.Z(bm.M(8.0f), bm.M(8.0f), this.s2.getColor()));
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
                    bundle.putLong("user_id", cg5Var.getUser().id);
                    if (cg5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == pf5Var.x) {
                if (bf2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && bf2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = lj7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    ze2 ze2Var2 = this.P2;
                    bk5 bk5Var = new bk5(context, i5, chat2, N0, ze2Var2.d, ze2Var2.n);
                    this.u3 = bk5Var;
                    bk5Var.setOnDismissListener(new pc5(this, (byte) 3));
                    bk5 bk5Var2 = this.u3;
                    bk5Var2.W1 = new zc5(this);
                    bk5Var2.show();
                }
            } else if (i == pf5Var.y) {
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && ze2Var3.b != null) {
                    ylc ylcVar = new ylc(launchActivity, this.a, new r83());
                    ze2 ze2Var4 = this.P2;
                    if (ze2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(ze2Var4.e).map(new h10((byte) 8)).collect(Collectors.toSet());
                    }
                    ylcVar.o2.addAll(collection);
                    ylcVar.a1(false, true);
                    ylcVar.n2 = new kc5(this, (byte) 9);
                    ylcVar.a1(false, true);
                    ylcVar.p2 = new xg2(this, ze2Var, (byte) 24);
                    ylcVar.show();
                }
            } else if (i == pf5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        rv7.e().k(rv7.G2, new Object[0]);
        ch5.k(getContext());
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
            ((vg5) arrayList.get(i)).j(false);
        }
        bf5 bf5Var = this.A1;
        p6d p6dVar = bf5Var.w;
        if (p6dVar != null) {
            p6dVar.b(false);
        }
        bf5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        md5 md5Var = this.a4;
        if (md5Var.getVisibility() == 0) {
            this.d4.G(md5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((vg5) arrayList.get(i)).j(true);
        }
        bf5 bf5Var = this.A1;
        p6d p6dVar = bf5Var.w;
        if (p6dVar != null) {
            p6dVar.b(true);
        }
        bf5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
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
                radialProgressView.setProgressColor(cyb.v0(null, cyb.xh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = cyb.Qg;
                t7Var.O(cyb.v0(null, i, false), false);
                t7Var.O(cyb.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(cyb.v0(null, cyb.Ng, false));
            }
            int v0 = cyb.v0(null, cyb.Qg, false);
            u1(this.o3, v0);
            u1(this.p3, v0);
            u1(this.c3, v0);
            u1(this.d3, v0);
            u1(this.e3, v0);
            u1(this.n3, cyb.v0(null, cyb.eh, false));
            u1(this.a3, v0);
            u1(this.b3, v0);
            u1(this.i3, v0);
            u1(this.j3, v0);
            u1(this.k3, v0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void m1(org.telegram.tgnet.TLRPC.GroupCallParticipant r32, final long r33, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.m1(org.telegram.tgnet.TLRPC$GroupCallParticipant, long, int):void");
    }

    public final void n1(boolean r18, defpackage.ji5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.n1(boolean, ji5):void");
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
                j = dlc.h(this.a).n;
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
        df5 df5Var = this.F1;
        if (df5Var.getVisibility() == 0) {
            bm.Y3(df5Var);
        }
        md5 md5Var = this.a4;
        if (md5Var.getVisibility() == 0) {
            bm.Y3(md5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((vg5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        me5 me5Var = this.p2;
        if (me5Var != null) {
            me5Var.a(false, false);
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
            ((vg5) arrayList.get(i)).j(true);
        }
        me5 me5Var = this.p2;
        if (me5Var != null && VoIPService.getSharedInstance() != null) {
            me5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        qd5 qd5Var = this.P3;
        if (qd5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = qd5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = cyb.Sg;
        int v0 = cyb.v0(null, i3, false);
        int i4 = cyb.Pg;
        int T0 = bm.T0(f, 1.0f, v0, cyb.v0(null, i4, false));
        this.K3 = T0;
        this.C1.setBackgroundColor(T0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = bm.T0(max, 1.0f, cyb.v0(null, i3, false), cyb.v0(null, i4, false));
        int T02 = bm.T0(f, 1.0f, cyb.v0(null, cyb.Tg, false), cyb.v0(null, cyb.ch, false));
        if5 if5Var = this.e2;
        if (if5Var != null) {
            if5Var.j = T02;
            wb wbVar = if5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.s2.setColor(T02);
        this.t1.setColor(T02);
        this.u1.invalidate();
        df5 df5Var = this.F1;
        df5Var.setGlowColor(T02);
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
        int T03 = bm.T0(f, 1.0f, cyb.v0(null, cyb.mh, false), cyb.v0(null, cyb.nh, false));
        this.p1.a(T03, T03);
        int T04 = bm.T0(f, 1.0f, cyb.v0(null, cyb.Ug, false), cyb.v0(null, cyb.Xg, false));
        int T05 = bm.T0(f, 1.0f, cyb.v0(null, cyb.Vg, false), cyb.v0(null, cyb.ah, false));
        int u0 = cyb.u0(cyb.xi, this.H0);
        int childCount = df5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = df5Var.getChildAt(i6);
            if (childAt instanceof di5) {
                di5 di5Var = (di5) childAt;
                if (b1()) {
                    di5Var.a(u0, u0);
                } else {
                    di5Var.a(T05, T04);
                }
            } else {
                boolean z = childAt instanceof ji5;
                oe5 oe5Var = this.D1;
                if (z) {
                    ji5 ji5Var = (ji5) childAt;
                    if (oe5Var.getTag() != null) {
                        i2 = cyb.ah;
                    } else {
                        i2 = cyb.Vg;
                    }
                    ji5Var.f(i2, T05);
                } else if (childAt instanceof cg5) {
                    cg5 cg5Var = (cg5) childAt;
                    if (oe5Var.getTag() != null) {
                        i = cyb.ah;
                    } else {
                        i = cyb.Vg;
                    }
                    cg5Var.a(i, T05);
                }
            }
        }
        this.b.invalidate();
        df5Var.invalidate();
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
        sr3 sr3Var = Utilities.d;
        Objects.requireNonNull(sr3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(sr3Var, (byte) 0), new rc5(this, (byte) 0));
    }

    public final void r1(float f) {
        df5 df5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        eh9 M;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        ze2 ze2Var = this.P2;
        if (ze2Var != null && (df5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(ab7.C1(this.q2))) != null) {
            qd5 qd5Var = this.P3;
            if (!qd5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (M = df5Var.M(indexOf + this.E1.d)) != null) {
                    View view = M.a;
                    if (view instanceof ji5) {
                        ((ji5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    md5 md5Var = this.a4;
                    if (i >= md5Var.getChildCount()) {
                        break;
                    }
                    zf5 zf5Var = (zf5) md5Var.getChildAt(i);
                    if (ab7.C1(zf5Var.getParticipant().peer) == ab7.C1(groupCallParticipant.peer)) {
                        zf5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            qd5Var.i(groupCallParticipant, f * 15.0f);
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
        df5 df5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) df5Var.getLayoutParams()).topMargin));
        float M2 = f - bm.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        qd5 qd5Var = this.P3;
        kd5 kd5Var = this.U2;
        hd5 hd5Var = this.T2;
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
            hd5Var.setScaleX(Math.max(0.9f, i3));
            hd5Var.setScaleY(Math.max(0.9f, i3));
            float f3 = 1.0f - (min * 1.2f);
            hd5Var.setAlpha((1.0f - qd5Var.c) * Math.max(0.0f, f3));
            kd5Var.setScaleX(Math.max(0.9f, i3));
            kd5Var.setScaleY(Math.max(0.9f, i3));
            kd5Var.setAlpha((1.0f - qd5Var.c) * Math.max(0.0f, f3));
        } else {
            hd5Var.setScaleX(1.0f);
            hd5Var.setScaleY(1.0f);
            hd5Var.setAlpha(1.0f - qd5Var.c);
            kd5Var.setScaleX(1.0f);
            kd5Var.setScaleY(1.0f);
            kd5Var.setAlpha(1.0f - qd5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        je5 je5Var = this.G1;
        if (je5Var != null) {
            je5Var.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            dd5 dd5Var = this.k1;
            dd5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            dd5Var.invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            vm5 vm5Var = new vm5(8, null, getContext(), true);
            this.b2 = vm5Var;
            vm5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, h3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = bf2.W(this.O2);
            vm5 vm5Var2 = this.b2;
            if (W) {
                vm5Var2.setText(hi6.M0(2131743019, null));
            } else {
                vm5Var2.setText(hi6.M0(2131742901, null));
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
            sr3 sr3Var = Utilities.d;
            Objects.requireNonNull(sr3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(sr3Var, (byte) 0), new rc5(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf5.y0(boolean):void");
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
        twc twcVar = this.q1;
        twc twcVar2 = this.m1;
        twc twcVar3 = this.o1;
        twc twcVar4 = this.l1;
        twc twcVar5 = this.n1;
        twc twcVar6 = this.p1;
        twc twcVar7 = this.r1;
        boolean z11 = true;
        dd5 dd5Var = this.k1;
        boolean z12 = false;
        if (ze2Var != null && !ze2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ab7.C1(this.q2));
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
            dd5Var.c(twcVar7, true, z);
            dd5Var.c(twcVar6, true, z);
            dd5Var.c(twcVar5, z8, z);
            dd5Var.c(twcVar4, z12, z);
            dd5Var.c(twcVar3, z7, z);
            dd5Var.c(twcVar2, z9, z);
            dd5Var.c(twcVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        dd5Var.c(twcVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        dd5Var.c(twcVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        dd5Var.c(twcVar3, z11, z);
        dd5Var.c(twcVar5, false, z);
        dd5Var.c(twcVar4, false, z);
        dd5Var.c(twcVar2, false, z);
        dd5Var.c(twcVar, false, z);
    }

    public final void z0(bg5 bg5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (bg5Var.getRenderer() == null) {
                    bg5Var.setRenderer(vg5.c(this.N3, this.P3, bg5Var, null, null, bg5Var.getParticipant(), this.P2, this));
                }
            } else if (bg5Var.getRenderer() != null) {
                bg5Var.getRenderer().setPrimaryView(null);
                bg5Var.setRenderer(null);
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
        TLRPC.Chat M02 = lj7.s1(k5Var.a).M0(Long.valueOf(U0()));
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ab7.C1(this.q2));
        ze2 ze2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (ze2Var4 != null && !ze2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (goa.E0) {
            i = 2131232271;
        } else {
            i = 2131232270;
        }
        c8Var4.setIcon(i);
        if (goa.E0) {
            i2 = 2131742834;
        } else {
            i2 = 2131742835;
        }
        c8Var4.setSubtext(hi6.M0(i2, null));
        ze2 ze2Var5 = this.P2;
        if (ze2Var5 != null && !ze2Var5.k() && DictationAsr.P()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i3);
        boolean a = kf6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744870;
        } else {
            i4 = 2131744871;
        }
        c8Var5.setSubtext(hi6.M0(i4, null));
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
            qf5 qf5Var = this.S2;
            qf5Var.f = z4;
            qf5Var.d = 1.0f;
            qf5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            kc5 kc5Var = this.t3;
            if (z5) {
                if (kc5Var == null) {
                    kc5 kc5Var2 = new kc5(this, (byte) 6);
                    this.t3 = kc5Var2;
                    bm.g3(kc5Var2, 1000L);
                }
                c8Var8.setText(hi6.M0(2131742877, null));
            } else {
                if (kc5Var != null) {
                    bm.r(kc5Var);
                    this.t3 = null;
                }
                c8Var8.setText(hi6.M0(2131742902, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(hi6.M0(2131742988, null), 2131232363, null);
            } else {
                c8Var9.k(hi6.M0(2131742990, null), 2131232362, null);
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
                    c8Var9.k(hi6.M0(2131742988, null), 2131232363, null);
                    c8Var9.setContentDescription(hi6.M0(2131742988, null));
                } else {
                    c8Var9.k(hi6.M0(2131742990, null), 2131232362, null);
                    c8Var9.setContentDescription(hi6.M0(2131742990, null));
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
            long C1 = ab7.C1(this.q2);
            boolean D = si3.D(C1);
            int i7 = k5Var.a;
            if (D) {
                M0 = lj7.s1(i7).X1(Long.valueOf(C1));
            } else {
                M0 = lj7.s1(i7).M0(Long.valueOf(-C1));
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
