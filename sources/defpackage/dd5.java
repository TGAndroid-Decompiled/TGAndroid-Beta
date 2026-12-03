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
public final class dd5 extends ky0 implements zr7, VoIPService.StateListener, sa4 {
    public static dd5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final jc5 A1;
    public final k79 A2;
    public float A3;
    public boolean A4;
    public final un B1;
    public boolean B2;
    public cd5 B3;
    public boolean B4;
    public final ra5 C1;
    public final dl0 C2;
    public cd5 C3;
    public RenderNode C4;
    public final wb5 D1;
    public final dl0 D2;
    public long D3;
    public float D4;
    public final yc5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final lc5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final rb5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final mb5 H4;
    public final pb5 I1;
    public final Matrix I2;
    public int I3;
    public tf5 I4;
    public final tra J1;
    public final Paint J2;
    public float J3;
    public kd5 J4;
    public final kc5 K1;
    public float K2;
    public int K3;
    public ee5 K4;
    public final tra L1;
    public float L2;
    public boolean L3;
    public id5 L4;
    public final tc5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final kg4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public le2 P2;
    public final ya5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final eb5 Q3;
    public gc5 Q4;
    public final xd5 R1;
    public final String R2;
    public final sb5 R3;
    public int R4;
    public final int S1;
    public final zc5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final pa5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final sa5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public sr5 W3;
    public int W4;
    public LaunchActivity X1;
    public final r7 X2;
    public nc5 X3;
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
    public final ua5 a4;
    public int a5;
    public fk5 b2;
    public final a8 b3;
    public final lc9 b4;
    public int b5;
    public fk5 c2;
    public final a8 c3;
    public final mf5 c4;
    public int c5;
    public int d2;
    public final a8 d3;
    public final jd5 d4;
    public int d5;
    public rc5 e2;
    public final a8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final tc6 f3;
    public final gf1 f4;
    public int f5;
    public dc5 g2;
    public final vc6 g3;
    public boolean g4;
    public int g5;
    public final ab5 h1;
    public boolean h2;
    public final sc6 h3;
    public final ArrayList h4;
    public final hc5 h5;
    public final fa5 i1;
    public long i2;
    public final a8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final a8 j3;
    public final q95 j4;
    public Integer j5;
    public final la5 k1;
    public boolean k2;
    public final a8 k3;
    public final qa5 k4;
    public final cn0 k5;
    public final msc l1;
    public final RectF l2;
    public final a8 l3;
    public final go3 l4;
    public final cn0 l5;
    public final msc m1;
    public boolean m2;
    public final a8 m3;
    public final q95 m4;
    public final ta4 m5;
    public final msc n1;
    public boolean n2;
    public final a8 n3;
    public final LongSparseIntArray n4;
    public final cn0 n5;
    public final msc o1;
    public float o2;
    public final a8 o3;
    public final cb5 o4;
    public final msc p1;
    public ub5 p2;
    public final a8 p3;
    public final za5 p4;
    public final msc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final msc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final ma5 s1;
    public final Paint s2;
    public final n9d s3;
    public final k79 s4;
    public final Paint t1;
    public final ArrayList t2;
    public q95 t3;
    public byte t4;
    public final lb5 u1;
    public final ArrayList u2;
    public lh5 u3;
    public boolean u4;
    public final kb5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final ib5 w1;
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
    public q99 z1;
    public final k79 z2;
    public final cd5[] z3;
    public final va5 z4;

    public dd5(final LaunchActivity launchActivity, k5 k5Var, le2 le2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((rtb) null, (Context) launchActivity, true, true);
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
        this.s3 = new n9d(new q95(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new cd5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new gf1();
        this.h4 = new ArrayList();
        this.j4 = new q95(this, (byte) 0);
        this.k4 = new qa5(this);
        this.l4 = new go3((byte) 13);
        this.m4 = new q95(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new hc5(this);
        j63 j63Var = j63.f;
        this.k5 = new cn0(2, this, j63Var, 350L);
        this.l5 = new cn0(3, this, j63Var, 220L, true);
        this.m5 = new ta4(4, this, j63Var, 350L);
        final dd5 dd5Var = this;
        dd5Var.n5 = new cn0(5, this, j63Var, 350L);
        ol.T(dd5Var.getWindow());
        dd5Var.Q0 = true;
        dd5Var.j1 = k5Var;
        dd5Var.P2 = le2Var;
        dd5Var.N2 = inputPeer;
        dd5Var.O2 = chat;
        dd5Var.R2 = str;
        dd5Var.a = k5Var.a;
        dd5Var.Q2 = z;
        dd5Var.H0 = new v73();
        dd5Var.O0 = true;
        dd5Var.P0 = true;
        dd5Var.S1 = yg7.s1(dd5Var.a).l4.E.f();
        dd5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        dd5Var.x0 = new bb5(dd5Var);
        dd5Var.r = true;
        dd5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            dd5Var.getWindow().setNavigationBarColor(-16777216);
        }
        dd5Var.s = true;
        dd5Var.E0 = -1;
        dd5Var.H4 = new mb5(dd5Var);
        dd5Var.setOnDismissListener(new w95(dd5Var, (byte) 0));
        dd5Var.o0 = (byte) 75;
        yc5 yc5Var = new yc5(dd5Var, launchActivity);
        dd5Var.E1 = yc5Var;
        wi2 wi2Var = new wi2(true);
        int i2 = wtb.hh;
        wi2Var.b(wtb.u0(i2));
        wi2Var.d();
        wb5 wb5Var = new wb5(dd5Var, launchActivity, wi2Var);
        dd5Var.D1 = wb5Var;
        wb5Var.setSubtitle("");
        wb5Var.getSubtitleTextView().setVisibility(0);
        wb5Var.u();
        wb5Var.getAdditionalSubtitleTextView().setPadding(ol.M(24.0f), 0, 0, 0);
        ol.R3(1.0f, wb5Var.getAdditionalSubtitleTextView(), dd5Var.i4, false);
        wb5Var.getAdditionalSubtitleTextView().setTextColor(wtb.u0(i2));
        int i3 = wtb.ch;
        uub.l(wb5Var, 6, i3, null);
        wb5Var.setBackButtonImage(2131231246);
        wb5Var.setOccupyStatusBar(false);
        wb5Var.setAllowOverlayTitle(false);
        int i4 = wtb.Yg;
        uub.l(wb5Var, 1, i4, null);
        uub.l(wb5Var, 3, wtb.z8, null);
        uub.c(wb5Var, i4);
        uub.l(wb5Var, 6, i3, null);
        wb5Var.setActionBarMenuOnItemClick(new ec5(dd5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            dd5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                dd5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                dd5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                dd5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new r95(dd5Var, (byte) 2);
        k5Var.c().b(dd5Var, ds7.v2);
        k5Var.c().b(dd5Var, ds7.M0);
        k5Var.c().b(dd5Var, ds7.T);
        k5Var.c().b(dd5Var, ds7.u1);
        k5Var.c().b(dd5Var, ds7.A2);
        k5Var.c().b(dd5Var, ds7.E0);
        k5Var.c().b(dd5Var, ds7.j0);
        k5Var.c().b(dd5Var, 2);
        k5Var.c().b(dd5Var, ds7.y2);
        k5Var.c().b(dd5Var, ds7.x2);
        k5Var.c().b(dd5Var, ds7.T3);
        ds7.e().b(dd5Var, ds7.Q4);
        ds7.e().b(dd5Var, ds7.C2);
        dd5Var.U1 = launchActivity.getResources().getDrawable(2131232748).mutate();
        k79 k79Var = new k79(2131624342, ol.M(46.0f), ol.M(46.0f), true, null);
        dd5Var.z2 = k79Var;
        dd5Var.A2 = new k79(2131624045, ol.M(46.0f), ol.M(46.0f), true, null);
        jc5 jc5Var = new jc5(dd5Var, launchActivity);
        dd5Var.A1 = jc5Var;
        dd5Var.b = jc5Var;
        jc5Var.setClipToPadding(false);
        dd5Var.b.setFocusable(true);
        dd5Var.b.setFocusableInTouchMode(true);
        dd5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = dd5Var.b;
        int i5 = dd5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        dd5Var.b.setKeepScreenOn(true);
        dd5Var.b.setClipChildren(false);
        dd5Var.O1 = new ImageReceiver(dd5Var.b);
        if (inputPeer != null) {
            tra traVar = new tra(launchActivity);
            dd5Var.J1 = traVar;
            traVar.setGravity(17);
            traVar.setTextColor(-1);
            traVar.setTypeface(ol.o());
            traVar.setTextSize(18);
            traVar.k(of6.L0(2131743073));
            dd5Var.b.addView(traVar, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            kc5 kc5Var = new kc5(dd5Var, launchActivity);
            dd5Var.K1 = kc5Var;
            kc5Var.setGravity(17);
            kc5Var.setTextColor(-1);
            kc5Var.setTypeface(ol.o());
            kc5Var.setTextSize(60);
            dd5Var.b.addView(kc5Var, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            tra traVar2 = new tra(launchActivity);
            dd5Var.L1 = traVar2;
            traVar2.setGravity(17);
            traVar2.setTextColor(-1);
            traVar2.setTypeface(ol.o());
            traVar2.setTextSize(18);
            dd5Var.b.addView(traVar2, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        lc5 lc5Var = new lc5(dd5Var, launchActivity);
        dd5Var.F1 = lc5Var;
        lc5Var.setClipToPadding(false);
        lc5Var.setClipChildren(false);
        tc5 tc5Var = new tc5(dd5Var);
        dd5Var.M1 = tc5Var;
        tc5Var.o = j63Var;
        tc5Var.d = (short) 350;
        tc5Var.c = (short) 350;
        tc5Var.e = (short) 350;
        tc5Var.C = false;
        lc5Var.setItemAnimator(tc5Var);
        lc5Var.setOnScrollListener(new mc5(dd5Var));
        lc5Var.setVerticalScrollBarEnabled(false);
        dd5Var.getContext();
        kg4 kg4Var = new kg4(q5 ? 6 : 2, lc5Var);
        dd5Var.N1 = kg4Var;
        lc5Var.setLayoutManager(kg4Var);
        fa5 fa5Var = new fa5(dd5Var);
        dd5Var.i1 = fa5Var;
        kg4Var.O = fa5Var;
        lc5Var.i(new ga5(dd5Var));
        kg4Var.W = false;
        dd5Var.b.addView(lc5Var, sye.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        lc5Var.setAdapter(yc5Var);
        lc5Var.setTopBottomSelectorRadius(13);
        uub.I(wtb.Vg, lc5Var);
        lc5Var.setOnItemClickListener(new bw2(dd5Var, launchActivity, le2Var, (byte) 13));
        lc5Var.setOnItemLongClickListener(new r95(dd5Var, (byte) 3));
        lc9 lc9Var = new lc9(launchActivity);
        dd5Var.b4 = lc9Var;
        dd5Var.b.addView(lc9Var, sye.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        mf5 mf5Var = new mf5(le2Var, dd5Var.a, dd5Var);
        dd5Var.c4 = mf5Var;
        lc9Var.setAdapter(mf5Var);
        l95 l95Var = new l95(6, false);
        lc9Var.setLayoutManager(l95Var);
        l95Var.O = new ia5(dd5Var);
        lc9Var.setOnItemClickListener(new zb9(dd5Var) {
            public final dd5 b;

            {
                this.b = dd5Var;
            }

            @Override
            public final void c(int i6, View view) {
                byte b = r2;
                dd5 dd5Var2 = this.b;
                switch (b) {
                    case 0:
                        id5 id5Var = (id5) view;
                        if (id5Var.getVideoParticipant() == null) {
                            dd5Var2.Q0(new me2(id5Var.getParticipant(), false));
                            return;
                        } else {
                            dd5Var2.Q0(id5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        kd5 kd5Var = (kd5) view;
                        if (kd5Var.getParticipant() != null) {
                            dd5Var2.Q0(kd5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        yd3 yd3Var = new yd3();
        yd3Var.C = false;
        yd3Var.o = j63Var;
        yd3Var.d = (short) 350;
        yd3Var.c = (short) 350;
        yd3Var.e = (short) 350;
        lc9Var.setItemAnimator(new ja5(dd5Var));
        lc9Var.setOnScrollListener(new ka5(dd5Var));
        mf5Var.H(lc9Var, false, false);
        lc9Var.setVisibility(8);
        la5 la5Var = new la5(dd5Var, launchActivity);
        dd5Var.k1 = la5Var;
        int u0 = wtb.u0(wtb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        dd5Var.I2 = new Matrix();
        dd5Var.H2 = new RadialGradient(0.0f, 0.0f, ol.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        dd5Var.J2 = paint;
        paint.setShader(dd5Var.H2);
        dl0 dl0Var = new dl0(9);
        dd5Var.C2 = dl0Var;
        dl0 dl0Var2 = new dl0(12);
        dd5Var.D2 = dl0Var2;
        dl0Var.a = ol.M(62.0f) * 0.45454547f;
        dl0Var.b = ol.M(72.0f) * 0.45454547f;
        dl0Var.b();
        dl0Var2.a = ol.M(65.0f) * 0.45454547f;
        dl0Var2.b = ol.M(75.0f) * 0.45454547f;
        dl0Var2.b();
        int i6 = wtb.zh;
        dl0Var.d.setColor(lo2.o(wtb.u0(i6), 38));
        dl0Var2.d.setColor(lo2.o(wtb.u0(i6), 76));
        msc mscVar = new msc(launchActivity, 50.0f);
        dd5Var.o1 = mscVar;
        mscVar.setCheckable(true);
        mscVar.setTextSize(12);
        la5Var.a(mscVar);
        mscVar.setOnClickListener(new o95(dd5Var, (byte) 6));
        msc mscVar2 = new msc(launchActivity, 50.0f);
        dd5Var.n1 = mscVar2;
        mscVar2.setCheckable(true);
        mscVar2.setTextSize(12);
        mscVar2.d(false, false);
        mscVar2.setCrossOffset(-ol.O(3.5f));
        mscVar2.c(2131230929, -1, 0, 1.0f, true, of6.L0(2131743127), false, false);
        msc mscVar3 = new msc(launchActivity, 50.0f);
        dd5Var.l1 = mscVar3;
        mscVar3.setCheckable(true);
        mscVar3.setTextSize(12);
        mscVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        mscVar3.addView((View) imageView, sye.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        k79 k79Var2 = new k79(2131623962, ol.M(24.0f), ol.M(24.0f), true, null);
        dd5Var.s4 = k79Var2;
        imageView.setAnimation(k79Var2);
        mscVar3.setOnClickListener(new o95(dd5Var, (byte) 9));
        la5Var.a(mscVar3);
        msc mscVar4 = new msc(launchActivity, 50.0f);
        dd5Var.m1 = mscVar4;
        mscVar4.setCheckable(true);
        mscVar4.setTextSize(12);
        mscVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        dd5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        dd5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        mscVar4.addView(imageView2, sye.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        mscVar4.setOnClickListener(new o95(dd5Var, (byte) 10));
        la5Var.a(mscVar4);
        la5Var.a(mscVar2);
        msc mscVar5 = new msc(launchActivity, 50.0f);
        dd5Var.p1 = mscVar5;
        mscVar5.setTextSize(12);
        mscVar5.c(2131230921, -1, wtb.u0(wtb.uh), 0.3f, false, of6.L0(2131743002), false, false);
        mscVar5.setOnClickListener(new View.OnClickListener(dd5Var) {
            public final dd5 b;

            {
                this.b = dd5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                dd5 dd5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = dd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            dd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                dd5Var2.Y1[0].d(1, false);
                                if (dd5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    ub5 ub5Var = new ub5(dd5Var2, launchActivity3, z2);
                                    dd5Var2.p2 = ub5Var;
                                    ub5Var.setBottomPadding(dd5Var2.b.getPaddingBottom());
                                    dd5Var2.c.addView(dd5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            dd5Var2.G1(true, false);
                            dd5Var2.F1(false);
                            dd5Var2.P2.B();
                            dd5Var2.y0(true);
                            dd5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ya5 ya5Var = dd5Var2.P3;
                        fw3 fw3Var = ya5Var.i0;
                        if (ya5Var.h0) {
                            ol.r(fw3Var);
                        }
                        ol.e3(fw3Var, 3000L);
                        ya5Var.h0 = true;
                        le2 le2Var2 = dd5Var2.P2;
                        if (le2Var2 != null && !le2Var2.k()) {
                            dd5Var2.z1();
                            dd5.g1(launchActivity3, new q95(dd5Var2, (byte) 5), false, false);
                            return;
                        }
                        dd5Var2.dismiss();
                        return;
                }
            }
        });
        msc mscVar6 = new msc(launchActivity, 50.0f);
        dd5Var.q1 = mscVar6;
        mscVar6.setCheckable(true);
        mscVar6.b(true, false);
        mscVar6.setTextSize(12);
        mscVar6.c(2131231191, -1, 0, 1.0f, true, of6.L0(2131742932), false, false);
        ma5 ma5Var = new ma5(dd5Var, launchActivity);
        dd5Var.s1 = ma5Var;
        ma5Var.setAnimation(k79Var);
        ma5Var.setScaleType(ImageView.ScaleType.CENTER);
        msc mscVar7 = new msc(launchActivity, 50.0f);
        dd5Var.r1 = mscVar7;
        mscVar7.setDrawBackground(false);
        mscVar7.setTextSize(12);
        mscVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        mscVar7.addView(ma5Var, sye.e(50, 50, 49));
        la5Var.a(mscVar7);
        mscVar7.setOnClickListener(new oa5(dd5Var));
        la5Var.a(mscVar6);
        la5Var.a(mscVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        dd5Var.T1 = radialProgressView;
        radialProgressView.setSize(ol.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(wtb.u0(wtb.Fh));
        wb5Var.setAlpha(0.0f);
        wb5Var.getBackButton().setScaleX(0.9f);
        wb5Var.getBackButton().setScaleY(0.9f);
        wb5Var.getBackButton().setTranslationX(-ol.M(14.0f));
        wb5Var.getTitleTextView().setTranslationY(ol.M(23.0f));
        wb5Var.getSubtitleTextView().setTranslationY(ol.M(20.0f));
        wb5Var.getAdditionalSubtitleTextView().setTranslationY(ol.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, wtb.u0(i));
        dd5Var.X2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(of6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new r95(dd5Var, (byte) 5));
        int i7 = wtb.Zg;
        uub.Q(r7Var, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var.setOnClickListener(new o95(dd5Var, (byte) 11));
        r7Var.O(wtb.u0(i), false);
        r7Var.O(wtb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, wtb.u0(i));
        dd5Var.Y2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232437);
        r7Var2.setContentDescription(of6.L0(2131754803));
        uub.Q(r7Var2, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var2.setOnClickListener(new o95(dd5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, wtb.u0(i));
        dd5Var.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232360);
        r7Var3.setContentDescription(of6.L0(2131754803));
        uub.Q(r7Var3, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var3.setOnClickListener(new o95(dd5Var, (byte) 0));
        pa5 pa5Var = new pa5(dd5Var, launchActivity, launchActivity);
        dd5Var.T2 = pa5Var;
        ?? view = new View(launchActivity);
        dd5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        dd5Var.V2 = paint2;
        paint2.setColor(-12761513);
        sa5 sa5Var = new sa5(dd5Var, dd5Var.getContext());
        dd5Var.U2 = sa5Var;
        uub.X(sa5Var, i, dd5Var.H0);
        sa5Var.setTextSize(1, 11.0f);
        sa5Var.setText(of6.L0(2131743112));
        sa5Var.setMaxLines(1);
        sa5Var.setGravity(17);
        sa5Var.setTypeface(ol.o());
        sa5Var.setPadding(ol.M(8.0f), ol.M(0.0f), ol.M(8.0f), ol.M(0.0f));
        if (!dd5Var.d1()) {
            sa5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(dd5Var.getContext());
        dd5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(pa5Var, sye.l(1.0f, 0, -2));
        linearLayout.addView(sa5Var, sye.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        dd5Var.b.addView((View) view, sye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        dd5Var.b.addView(linearLayout, sye.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        dd5Var.b.addView(wb5Var, sye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        dd5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, sye.o(48, 48));
        linearLayout2.addView(r7Var2, sye.o(48, 48));
        linearLayout2.addView(r7Var, sye.o(48, 48));
        dd5Var.b.addView(linearLayout2, sye.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        dd5Var.V1 = view2;
        view2.setAlpha(0.0f);
        uub.h(wtb.V5, null, view2);
        dd5Var.b.addView(view2, sye.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            dd5Var.Y1[i8] = new ta5(dd5Var, launchActivity);
            dd5Var.Y1[i8].setAdditionalTranslationY(ol.M(10.0f));
            dd5Var.Y1[i8].setTranslationZ(ol.M(5.0f));
            dd5Var.b.addView(dd5Var.Y1[i8], sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        dd5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        dd5Var.X2.h(l5Var, ol.M(48.0f));
        dd5Var.X2.setShowSubmenuByMove(false);
        int i9 = wtb.Vg;
        uub.Q(l5Var, wtb.Y(wtb.u0(i9), 6, 6), null, uub.M(i9));
        r7 r7Var4 = dd5Var.X2;
        a8 d = r7Var4.d(1, 0, null, of6.L0(2131743039), true, true, r7Var4.n0);
        dd5Var.l3 = d;
        d.n(true, false);
        r7 r7Var5 = dd5Var.X2;
        a8 d2 = r7Var5.d(2, 0, null, of6.L0(2131742992), true, true, r7Var5.n0);
        dd5Var.m3 = d2;
        d2.n(false, true);
        int i10 = wtb.nh;
        d.setCheckColor(i10);
        d.d(wtb.u0(i10), wtb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(wtb.u0(i10), wtb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(wtb.u0(wtb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(ol.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = dd5Var.X2.f(null, of6.L0(2131743037), 10, true, 2131232438);
        dd5Var.c3 = f;
        f.setItemHeight(56);
        a8 f2 = dd5Var.X2.f(null, of6.L0(2131742920), 11, true, 2131232269);
        dd5Var.d3 = f2;
        f2.setItemHeight(56);
        tc6 tc6Var = new tc6(sc6.a());
        dd5Var.f3 = tc6Var;
        a8 f3 = dd5Var.X2.f(tc6Var, of6.L0(2131744953), 14, false, 0);
        dd5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232368);
        f3.setSubtext(of6.L0(sc6.a() ? 2131744951 : 2131744952));
        f3.getRightIcon().setBackground(wtb.e0(wtb.u0(i9), 1));
        int i11 = (of6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = of6.a0;
        rightIcon.setLayoutParams(sye.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(lo2.f(0.3f, wtb.u0(wtb.Xg), -16777216));
        boolean z3 = of6.a0;
        FrameLayout.LayoutParams d3 = sye.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = of6.a0 ? ol.M(60.0f) : 0;
                layoutParams.rightMargin = of6.a0 ? 0 : ol.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        dd5Var.e3.getRightIcon().setContentDescription(of6.L0(2131744926));
        dd5Var.e3.getRightIcon().setOnClickListener(new o95(dd5Var, (byte) 1));
        TextView b = dd5Var.X2.b(lo2.f(0.3f, wtb.u0(wtb.Xg), -16777216));
        dd5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = dd5Var.X2.f(dd5Var.S2, of6.L0(ne2.W(dd5Var.O2) ? 2131743123 : 2131743022), 6, true, 2131232124);
        dd5Var.b3 = f4;
        a8 f5 = dd5Var.X2.f(dd5Var.S2, of6.L0(2131743023), 7, false, 2131232284);
        dd5Var.i3 = f5;
        a8 e = dd5Var.X2.e(3, 2131232211, of6.L0(2131742975));
        dd5Var.a3 = e;
        zc5 zc5Var = new zc5();
        dd5Var.S2 = zc5Var;
        a8 e2 = dd5Var.X2.e(9, 2131232360, of6.L0(2131743074));
        dd5Var.k3 = e2;
        a8 f6 = dd5Var.X2.f(zc5Var, of6.L0(2131742986), 5, true, 0);
        dd5Var.j3 = f6;
        zc5Var.g = f6.getImageView();
        a8 e3 = dd5Var.X2.e(12, 2131231902, of6.L0(2131743122));
        dd5Var.o3 = e3;
        a8 e4 = dd5Var.X2.e(13, 2131230781, of6.L0(2131743124));
        dd5Var.p3 = e4;
        a8 e5 = dd5Var.X2.e(4, 2131232095, of6.L0(dd5Var.b1() ? 2131743017 : ne2.W(dd5Var.O2) ? 2131743119 : 2131743018));
        dd5Var.n3 = e5;
        dd5Var.X2.setPopupItemsSelectorColor(wtb.u0(wtb.Vg));
        dd5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = wtb.Yg;
        e3.d(wtb.u0(i13), wtb.u0(i13));
        e4.d(wtb.u0(i13), wtb.u0(i13));
        dd5Var.c3.d(wtb.u0(i13), wtb.u0(i13));
        dd5Var.d3.d(wtb.u0(i13), wtb.u0(i13));
        u1(dd5Var.e3, wtb.u0(i13));
        int i14 = wtb.mh;
        e5.d(wtb.u0(i14), wtb.u0(i14));
        e.d(wtb.u0(i13), wtb.u0(i13));
        f4.d(wtb.u0(i13), wtb.u0(i13));
        f5.d(wtb.u0(i13), wtb.u0(i13));
        f6.d(wtb.u0(i13), wtb.u0(i13));
        e2.d(wtb.u0(i13), wtb.u0(i13));
        if (dd5Var.P2 != null) {
            dd5Var.Y0();
        }
        if (dd5Var.b1()) {
            dd5Var.e2 = new rc5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            dd5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        dd5Var.I1(false);
        dd5Var.D1.getTitleTextView().setOnClickListener(new o95(dd5Var, (byte) 2));
        ua5 ua5Var = new ua5(dd5Var, launchActivity);
        dd5Var.a4 = ua5Var;
        va5 va5Var = new va5(dd5Var);
        dd5Var.z4 = va5Var;
        ua5Var.setClipToPadding(false);
        va5Var.C = false;
        va5Var.o = j63.f;
        va5Var.d = (short) 350;
        va5Var.c = (short) 350;
        va5Var.e = (short) 350;
        ua5Var.setItemAnimator(va5Var);
        ua5Var.setOnScrollListener(new wa5(dd5Var));
        ua5Var.setClipChildren(false);
        u86 u86Var = new u86();
        u86Var.i1(0);
        ua5Var.setLayoutManager(u86Var);
        jd5 jd5Var = new jd5(le2Var, dd5Var.a, dd5Var);
        dd5Var.d4 = jd5Var;
        ua5Var.setAdapter(jd5Var);
        jd5Var.F(ua5Var, false);
        ua5Var.setOnItemClickListener(new zb9(dd5Var) {
            public final dd5 b;

            {
                this.b = dd5Var;
            }

            @Override
            public final void c(int i62, View view5) {
                byte b2 = r2;
                dd5 dd5Var2 = this.b;
                switch (b2) {
                    case 0:
                        id5 id5Var = (id5) view5;
                        if (id5Var.getVideoParticipant() == null) {
                            dd5Var2.Q0(new me2(id5Var.getParticipant(), false));
                            return;
                        } else {
                            dd5Var2.Q0(id5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        kd5 kd5Var = (kd5) view5;
                        if (kd5Var.getParticipant() != null) {
                            dd5Var2.Q0(kd5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        ua5Var.setOnItemLongClickListener(new r95(dd5Var, (byte) 0));
        ua5Var.setVisibility(8);
        ua5Var.i(new Object());
        ya5 ya5Var = new ya5(dd5Var, launchActivity, dd5Var.F1, ua5Var, dd5Var.N3, dd5Var.P2, this);
        dd5Var.P3 = ya5Var;
        ya5Var.setClipChildren(false);
        jd5Var.E(dd5Var.N3, ya5Var);
        if (dd5Var.b4 != null) {
            dd5Var.c4.G(dd5Var.N3, ya5Var);
        }
        za5 za5Var = new za5(dd5Var, launchActivity);
        dd5Var.p4 = za5Var;
        ab5 ab5Var = new ab5(dd5Var, launchActivity, dd5Var.D1, dd5Var.F1, za5Var);
        dd5Var.h1 = ab5Var;
        ab5Var.setImagesLayerNum(Integer.MAX_VALUE);
        ab5Var.setInvalidateWithParent(true);
        za5Var.setProfileGalleryView(ab5Var);
        cb5 cb5Var = new cb5(dd5Var, launchActivity);
        dd5Var.o4 = cb5Var;
        cb5Var.setVisibility(8);
        ab5Var.setVisibility(0);
        ab5Var.b(new db5(dd5Var));
        eb5 eb5Var = new eb5(dd5Var, launchActivity);
        dd5Var.Q3 = eb5Var;
        dd5Var.b.addView(ya5Var);
        ya5Var.addView(ua5Var, sye.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        dd5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        dd5Var.v4 = view5;
        int[] iArr = dd5Var.y4;
        iArr[0] = dd5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, dd5Var.y4);
        dd5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        dd5Var.b.addView(view5, sye.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        dd5Var.w4 = view6;
        view6.setBackgroundColor(dd5Var.y4[0]);
        dd5Var.b.addView(view6, sye.e(-1, 0, 83));
        xd5 xd5Var = new xd5(launchActivity);
        dd5Var.R1 = xd5Var;
        xd5Var.setDelegate(new fb5(dd5Var));
        xd5Var.setClickCellDelegate(new gb5(dd5Var));
        le2 le2Var2 = dd5Var.P2;
        if (le2Var2 != null) {
            xd5Var.H0(dd5Var.j1.a, le2Var2.h(false));
        }
        dd5Var.b.addView(xd5Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        vc6 vc6Var = new vc6(launchActivity);
        dd5Var.g3 = vc6Var;
        vc6Var.setOnContentHeightChanged(new q95(dd5Var, (byte) 1));
        dd5Var.b.addView(vc6Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        dd5Var.h3 = new sc6(new hb5(dd5Var));
        un unVar = new un(launchActivity, false, true, true);
        dd5Var.B1 = unVar;
        unVar.setGravity(17);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTextColor(-1);
        unVar.b(0.4f, 320L, j63.h);
        unVar.setTypeface(ol.o());
        dd5Var.b.addView(dd5Var.k1);
        ib5 ib5Var = new ib5(dd5Var, launchActivity, dd5Var.A1, LaunchActivity.Q(), dd5Var.H0);
        dd5Var.w1 = ib5Var;
        ib5Var.K = true;
        ib5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(dd5Var.S1)});
        ib5Var.getEditText().setLinkTextColor(-11683585);
        ib5Var.setHint(of6.L0(2131743569));
        ib5Var.getEditText().addTextChangedListener(new jb5(dd5Var));
        ib5Var.v();
        kb5 kb5Var = new kb5(dd5Var, launchActivity);
        dd5Var.v1 = kb5Var;
        dd5Var.b.addView(kb5Var, sye.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        dd5Var.u1 = frameLayout;
        frameLayout.addView(ib5Var, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(unVar, sye.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        unVar.setTranslationY(-ol.M(20.0f));
        dd5Var.b.addView((View) frameLayout, sye.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        dd5Var.y1 = imageView3;
        int i15 = wtb.i6;
        uub.R(imageView3, wtb.f0(dd5Var.Q(i15), 1, -1), null, uub.M(i15), dd5Var.H0);
        int i16 = wtb.f7;
        rtb rtbVar = dd5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView3, i16, rtbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new o95(dd5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        dd5Var.x1 = imageView4;
        uub.R(imageView4, wtb.f0(dd5Var.Q(i15), 1, -1), null, uub.M(i15), dd5Var.H0);
        uub.s(imageView4, wtb.v6, dd5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new o95(dd5Var, (byte) 4));
        frameLayout.addView(imageView3, sye.e(48, 48, 85));
        frameLayout.addView(imageView4, sye.e(48, 48, 85));
        dd5Var.b.addView(eb5Var);
        cb5Var.addView(ab5Var, sye.c(-1.0f, -1));
        cb5Var.addView(za5Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        dd5Var.b.addView(cb5Var, sye.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        dd5Var.y0(false);
        dd5Var.E1.f();
        if (r5) {
            dd5Var.c4.I(dd5Var.b4, false);
        }
        dd5Var.y2 = dd5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            dd5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (ne2.T(dd5Var.O2) && (chat2 = dd5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            dd5Var.b.addView(textView, sye.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            ev7 ev7Var = new ev7(launchActivity);
            ev7Var.setTextColor(-1);
            ev7Var.setSelectorColor(-9598483);
            ev7Var.setTextOffset(ol.M(10.0f));
            ev7Var.setItemCount(5);
            ?? ev7Var2 = new ev7(launchActivity);
            ev7Var2.setItemCount(5);
            ev7Var2.setTextColor(-1);
            ev7Var2.setSelectorColor(-9598483);
            ev7Var2.setTextOffset(-ol.M(10.0f));
            ?? ev7Var3 = new ev7(launchActivity);
            ev7Var3.setItemCount(5);
            ev7Var3.setTextColor(-1);
            ev7Var3.setSelectorColor(-9598483);
            ev7Var3.setTextOffset(-ol.M(34.0f));
            pb5 pb5Var = new pb5(launchActivity);
            dd5Var.I1 = pb5Var;
            pb5Var.setLines(1);
            pb5Var.setSingleLine(true);
            pb5Var.setEllipsize(TextUtils.TruncateAt.END);
            pb5Var.setGravity(17);
            pb5Var.setTextColor(-1);
            pb5Var.setTypeface(ol.o());
            pb5Var.setTextSize(1, 14.0f);
            dd5Var.b.addView(pb5Var, sye.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            pb5Var.setOnClickListener(new s95(dd5Var, ev7Var, ev7Var2, ev7Var3, chat, k5Var, inputPeer2, (byte) 0));
            rb5 rb5Var = new rb5(launchActivity2, ev7Var, ev7Var2, ev7Var3);
            dd5Var.G1 = rb5Var;
            rb5Var.setWeightSum(1.0f);
            rb5Var.setOrientation(0);
            dd5Var.b.addView(rb5Var, sye.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            rb5Var.addView(ev7Var, sye.l(0.5f, 0, 270));
            ev7Var.setMinValue(0);
            ev7Var.setMaxValue(365);
            ev7Var.setWrapSelectorWheel(false);
            ev7Var.setFormatter(new mn0(currentTimeMillis, calendar, i17, (byte) 1));
            au auVar = new au(this, ev7Var, (Object) ev7Var2, (Object) ev7Var3, (byte) 12);
            ev7Var.setOnValueChangedListener(auVar);
            ev7Var2.setMinValue(0);
            ev7Var2.setMaxValue(23);
            rb5Var.addView((View) ev7Var2, sye.l(0.2f, 0, 270));
            ev7Var2.setFormatter(new u95((byte) 0));
            ev7Var2.setOnValueChangedListener(auVar);
            ev7Var3.setMinValue(0);
            ev7Var3.setMaxValue(59);
            ev7Var3.setValue(0);
            ev7Var3.setFormatter(new u95((byte) 1));
            rb5Var.addView((View) ev7Var3, sye.l(0.3f, 0, 270));
            ev7Var3.setOnValueChangedListener(auVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            ev7Var.setValue(i18 != i19 ? 1 : 0);
            ev7Var3.setValue(i20);
            ev7Var2.setValue(i21);
            dd5Var = this;
            qj.g(pb5Var, textView, 0L, 604800L, 2, ev7Var, ev7Var2, ev7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        sb5 sb5Var = new sb5(dd5Var, (ViewGroup) dd5Var.getWindow().getDecorView(), dd5Var.b);
        dd5Var.R3 = sb5Var;
        sb5Var.E = new tb5(dd5Var);
        ab5Var.setPinchToZoomHelper(sb5Var);
        dd5Var.n1.setOnClickListener(new View.OnClickListener(dd5Var) {
            public final dd5 b;

            {
                this.b = dd5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                dd5 dd5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = dd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            dd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                dd5Var2.Y1[0].d(1, false);
                                if (dd5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    ub5 ub5Var = new ub5(dd5Var2, launchActivity3, z22);
                                    dd5Var2.p2 = ub5Var;
                                    ub5Var.setBottomPadding(dd5Var2.b.getPaddingBottom());
                                    dd5Var2.c.addView(dd5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            dd5Var2.G1(true, false);
                            dd5Var2.F1(false);
                            dd5Var2.P2.B();
                            dd5Var2.y0(true);
                            dd5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ya5 ya5Var2 = dd5Var2.P3;
                        fw3 fw3Var = ya5Var2.i0;
                        if (ya5Var2.h0) {
                            ol.r(fw3Var);
                        }
                        ol.e3(fw3Var, 3000L);
                        ya5Var2.h0 = true;
                        le2 le2Var22 = dd5Var2.P2;
                        if (le2Var22 != null && !le2Var22.k()) {
                            dd5Var2.z1();
                            dd5.g1(launchActivity3, new q95(dd5Var2, (byte) 5), false, false);
                            return;
                        }
                        dd5Var2.dismiss();
                        return;
                }
            }
        });
        dd5Var.E1(false);
        dd5Var.z1();
        dd5Var.F1(false);
        dd5Var.G1(false, false);
        dd5Var.p1(0.0f);
        dd5Var.H1();
        dd5Var.b.addView(new FrameLayout(launchActivity2), sye.e(-1, 200, 87));
        dd5Var.q1.setOnClickListener(new o95(dd5Var, (byte) 5));
        dd5Var.E0();
        d5f.a(dd5Var.n1);
        d5f.a(dd5Var.o1);
        d5f.a(dd5Var.l1);
        d5f.a(dd5Var.m1);
        d5f.a(dd5Var.r1);
        d5f.a(dd5Var.p1);
        d5f.a(dd5Var.q1);
        ViewGroup viewGroup2 = dd5Var.b;
        r95 r95Var = new r95(dd5Var, (byte) 1);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(viewGroup2, r95Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        dd5 dd5Var;
        TLRPC.GroupCall groupCall;
        le2 le2Var;
        if (o5 == null && nw9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (le2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = le2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !le2Var.k()) {
                        if (nw9.Q0 == null && launchActivity != null) {
                            nw9 nw9Var = new nw9(launchActivity, k5Var, le2Var, yg7.s1(k5Var.a).M0(Long.valueOf(le2Var.c)));
                            nw9.Q0 = nw9Var;
                            nw9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = yg7.s1(k5Var.a).M0(Long.valueOf(le2Var.c));
                    le2Var.b(true);
                    dd5Var = new dd5(launchActivity, k5Var, le2Var, M0, null, z, str);
                    o5 = dd5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                le2 g1 = yg7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    dd5 dd5Var2 = new dd5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = dd5Var2;
                    dd5Var = dd5Var2;
                } else {
                    return;
                }
            }
            dd5Var.X1 = launchActivity2;
            ol.d3(new go3((byte) 12));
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
                return of6.M0(2131743141, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return of6.M0(2131743139, null);
            } else {
                return of6.M0(2131743138, null);
            }
        }
        return of6.M0(2131743137, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return of6.a0(null, null, 2131743135, str);
            }
            return of6.M0(2131743136, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return of6.M0(2131743134, null);
            }
            return of6.M0(2131743133, null);
        } else {
            return of6.M0(2131743132, null);
        }
    }

    public static String W0() {
        String[] strArr = mz3.i[(int) Math.floor(Math.random() * 8.0d)];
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
            le2 le2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && ne2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                pd pdVar = alertDialog$Builder.a;
                if (isConference) {
                    pdVar.S = of6.M0(2131743106, null);
                    pdVar.U = of6.M0(2131743107, null);
                } else if (ne2.W(chat)) {
                    pdVar.S = of6.M0(2131743109, null);
                    pdVar.U = of6.M0(2131743110, null);
                } else {
                    pdVar.S = of6.M0(2131742999, null);
                    pdVar.U = of6.M0(2131743000, null);
                }
                sharedInstance.getAccount();
                ii2[] ii2VarArr = new ii2[1];
                LinearLayout j = cn9.j(context, 1);
                if (!sharedInstance.isConference() || (le2Var != null && (groupCall = le2Var.b) != null && groupCall.creator)) {
                    ii2 ii2Var = new ii2(context, 1);
                    ii2VarArr[0] = ii2Var;
                    ii2Var.setBackground(wtb.L0(false));
                    if (z) {
                        ii2VarArr[0].setTextColor(wtb.w0(null, wtb.j5, false));
                    } else {
                        ii2VarArr[0].setTextColor(wtb.w0(null, wtb.Yg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ii2VarArr[0].getCheckBoxView();
                        int i = wtb.ih;
                        int i2 = wtb.gh;
                        int i3 = wtb.eh;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    ii2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ii2VarArr[0].e(of6.M0(2131743108, null), "", false, false, false);
                    } else if (ne2.W(chat)) {
                        ii2VarArr[0].e(of6.M0(2131743111, null), "", false, false, false);
                    } else {
                        ii2VarArr[0].e(of6.M0(2131743001, null), "", false, false, false);
                    }
                    ii2 ii2Var2 = ii2VarArr[0];
                    if (of6.a0) {
                        M = ol.M(16.0f);
                    } else {
                        M = ol.M(8.0f);
                    }
                    if (of6.a0) {
                        M2 = ol.M(8.0f);
                    } else {
                        M2 = ol.M(16.0f);
                    }
                    ii2Var2.setPadding(M, 0, M2, 0);
                    j.addView(ii2VarArr[0], sye.o(-1, -2));
                    ii2VarArr[0].setOnClickListener(new qe(ii2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                pdVar.J = wtb.gh;
                alertDialog$Builder.j(of6.M0(2131743002, null), new ko1(le2Var, ii2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                if (z) {
                    pdVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        pdVar.getWindow().setType(2038);
                    } else {
                        pdVar.getWindow().setType(2003);
                    }
                    pdVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    pdVar.j(wtb.w0(null, wtb.lh, false));
                }
                pdVar.show();
                if (!z) {
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.mh, null);
                    }
                    pdVar.o(wtb.w0(null, wtb.Yg, false));
                    return;
                }
                return;
            }
            l1(le2Var, false, selfId, runnable);
        }
    }

    public static void l1(le2 le2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (le2Var != null) {
            ArrayList arrayList = le2Var.f;
            ArrayList arrayList2 = le2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(j);
            if (groupCallParticipant != null) {
                le2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                le2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (s87.B1(((me2) arrayList.get(i)).a.peer) == s87.B1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = le2Var.b;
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
        ds7.e().k(ds7.u2, new Object[0]);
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
        return !this.P3.b;
    }

    public final int A0() {
        lc5 lc5Var = this.F1;
        int childCount = lc5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = lc5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.A1():void");
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            le2 le2Var = this.P2;
            if (le2Var != null && (groupCall = le2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return ne2.w(14, this.O2);
    }

    public final void B1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        le2 le2Var;
        if (this.h3 != null) {
            int i = 0;
            if (sc6.a() && (le2Var = this.P2) != null && !le2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            sc6 sc6Var = this.h3;
            if (z) {
                if (!sc6Var.d) {
                    final sc6 sc6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!sc6Var2.d) {
                        sc6Var2.d = true;
                        final no3 c0 = DictationAsr.c0(ip3.d(context, i2, j));
                        boolean y = DictationAsr.y();
                        sc6Var2.c = y;
                        if (y) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.y()) {
                                lo3[] S = DictationAsr.S();
                                int length = S.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        lo3 lo3Var = S[i3];
                                        if (DictationAsr.z(lo3Var) && DictationAsr.F(lo3Var)) {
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
                        sb.append(c0);
                        if (sc6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        cn9.s(str, sb);
                        DictationAsr.s0((lo3) c0.b, false, new mo3() {
                            @Override
                            public final void a(boolean z3) {
                                sc6 sc6Var3 = sc6.this;
                                no3 no3Var = c0;
                                if (!sc6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    sc6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new w96(sc6Var3, no3Var, (byte) 4), "LiveCaptions");
                                sc6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (sc6Var.d) {
                sc6 sc6Var3 = this.h3;
                if (sc6Var3.d) {
                    sc6Var3.d = false;
                    Thread thread = sc6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        sc6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                vc6 vc6Var = this.g3;
                vc6Var.getClass();
                ArrayList arrayList = new ArrayList(vc6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uc6 uc6Var = (uc6) obj;
                    vc6Var.a.remove(uc6Var);
                    vc6Var.removeView(uc6Var);
                }
            }
        }
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            ol.r(this.m4);
        }
        if (this.H3) {
            this.H3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.r1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void C1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.C1(int, boolean):void");
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            la5 la5Var = this.k1;
            la5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            la5Var.invalidate();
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

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.D0():void");
    }

    public final void D1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        le2 le2Var = this.P2;
        int i = currentTime - le2Var.b.record_start_date;
        boolean z = le2Var.w;
        a8 a8Var = this.j3;
        if (z) {
            a8Var.setSubtext(ol.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
        }
    }

    @Override
    public final void E() {
        LaunchActivity launchActivity;
        le2 le2Var;
        le2 le2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        ya5 ya5Var = this.P3;
        if (ya5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ee5) arrayList2.get(i)).f();
                ya5Var.removeView((View) arrayList2.get(i));
                ((ee5) arrayList2.get(i)).e();
                ((ee5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ya5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ya5Var);
            }
        }
        sc6 sc6Var = this.h3;
        if (sc6Var.d) {
            sc6Var.d = false;
            Thread thread = sc6Var.e;
            if (thread != null) {
                thread.interrupt();
                sc6Var.e = null;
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
        le5.k(getContext());
        le2 le2Var3 = this.P2;
        if (le2Var3 != null) {
            ArrayList arrayList3 = le2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            le2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.k2 && (launchActivity = this.X1) != null && !launchActivity.isFinishing() && (le2Var = this.P2) != null) {
            LaunchActivity launchActivity2 = this.X1;
            k5 k5Var = this.j1;
            long j = le2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (le2Var2 = sharedInstance.groupCall) != null && (groupCall = le2Var2.b) != null && groupCall.id == j) {
                N0(launchActivity2, k5Var, null, null, false, null);
            } else {
                ds7.e().a(new cc5(j, launchActivity2, k5Var), ds7.u2);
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
        rb5 rb5Var = this.G1;
        if ((rb5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (rb5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            qa5 qa5Var = this.k4;
            ol.r(qa5Var);
            qa5Var.run();
            le2 le2Var = this.P2;
            lc5 lc5Var = this.F1;
            if (le2Var != null && !le2Var.k()) {
                lc5Var.setVisibility(0);
            } else {
                lc5Var.setVisibility(4);
            }
            boolean W = ne2.W(this.O2);
            a8 a8Var = this.n3;
            if (W) {
                a8Var.setText(of6.M0(2131743126, null));
            } else {
                a8Var.setText(of6.M0(2131743033, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (j63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            j63 j63Var = j63.f;
            this.L2 = j63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * j63Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        rb5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        kc5 kc5Var = this.K1;
        kc5Var.setAlpha(f);
        kc5Var.setScaleX(interpolation);
        kc5Var.setScaleY(interpolation);
        pb5 pb5Var = this.I1;
        pb5Var.setScaleX(f3);
        pb5Var.setScaleY(f3);
        pb5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != rb5Var.getVisibility()) {
            rb5Var.setVisibility(i);
            pb5Var.setVisibility(i);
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
        lb5 lb5Var = this.u1;
        lb5Var.setAlpha(f);
        kb5 kb5Var = this.v1;
        kb5Var.setAlpha(f);
        if (lb5Var.getVisibility() != i) {
            lb5Var.setVisibility(i);
            kb5Var.setVisibility(i);
            if (i == 8) {
                ib5 ib5Var = this.w1;
                if (ib5Var.isFocused()) {
                    ib5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        msc mscVar = this.o1;
        if (mscVar != null && mscVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            la5 la5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                mscVar.c(2131232443, -1, 0, 0.3f, true, of6.M0(2131743075, null), false, z);
                if (!ne2.t0(this.O2) && (!ne2.N(this.O2) || !ne2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                ed5 ed5Var = (ed5) la5Var.c.get(mscVar);
                if (ed5Var != null) {
                    ed5Var.d.a(z4, z);
                    mscVar.setEnabled(z4);
                }
                mscVar.b(true, false);
                return;
            }
            ed5 ed5Var2 = (ed5) la5Var.c.get(mscVar);
            if (ed5Var2 != null) {
                ed5Var2.d.a(true, z);
                mscVar.setEnabled(true);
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
                mscVar.c(2131230919, -1, 0, 0.1f, true, of6.M0(2131743141, null), false, z);
            } else if (z3) {
                mscVar.c(2131230927, -1, 0, 0.3f, true, of6.M0(2131742877, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                mscVar.c(2131230922, -1, 0, 0.1f, true, of6.M0(2131743139, null), false, z);
            } else {
                mscVar.c(2131230927, -1, 0, 0.1f, true, of6.M0(2131742877, null), false, z);
            }
            mscVar.b(z3, z);
            T0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.P1 != i) {
                this.P1 = i;
                ol.M3(this.Q1, i);
            }
            msc mscVar2 = this.m1;
            if (mscVar2.getVisibility() == 0) {
                mscVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                mscVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        q99 q99Var = this.z1;
        if (q99Var != null) {
            float f = this.s3.b.a * this.l5.e;
            q99Var.setAlpha(f);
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
            q99 q99Var2 = this.z1;
            if (!q99Var2.O0 && f == 1.0f) {
                q99Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        la5 la5Var = this.k1;
        if (z) {
            la5Var.setTranslationX(0.0f);
            la5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        cn0 cn0Var = this.k5;
        if (z2) {
            la5Var.setTranslationX(cn0Var.e * ol.M(94.0f));
            la5Var.setTranslationY(0.0f);
            return;
        }
        la5Var.setTranslationX(0.0f);
        la5Var.setTranslationY(cn0Var.e * ol.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        wb5 wb5Var = this.D1;
        if (wb5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    ya5 ya5Var = this.P3;
                    ya5Var.getClass();
                    if (ya5Var.x.get(s87.B1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long B1 = s87.B1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = yg7.s1(i4).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = yg7.s1(i4).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(lhc.k(user, true), new ydc(ol.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new ydc(ol.o()), 0);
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
                String J0 = of6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                wb5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            tra subtitleTextView = wb5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(of6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                wb5Var.invalidate();
                float f3 = 0.0f;
                wb5Var.getSubtitleTextView().setPivotX(0.0f);
                wb5Var.getSubtitleTextView().setPivotY(wb5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = wb5Var.getSubtitleTextView().animate();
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
                ol.S3(wb5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        ua5 ua5Var = this.a4;
        if (z) {
            ua5Var.setTranslationX(0.0f);
            ua5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        cn0 cn0Var = this.k5;
        if (z2) {
            ua5Var.setTranslationX(cn0Var.e * ol.M(94.0f));
            ua5Var.setTranslationY(0.0f);
            return;
        }
        ua5Var.setTranslationX(0.0f);
        ua5Var.setTranslationY(cn0Var.e * ol.M(94.0f));
    }

    public final void I1(boolean z) {
        le2 le2Var = this.P2;
        pa5 pa5Var = this.T2;
        if (le2Var == null) {
            if (ne2.W(this.O2)) {
                pa5Var.b(of6.M0(2131743100, null), z);
                return;
            } else {
                pa5Var.b(of6.M0(2131742979, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(le2Var.b.title);
        wb5 wb5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(wb5Var.getTitle())) {
                le2 le2Var2 = this.P2;
                wb5 wb5Var2 = this.D1;
                if (z) {
                    wb5Var2.R(le2Var2.b.title, true, 180L, null);
                    wb5Var.getTitleTextView().setOnClickListener(new o95(this, (byte) 7));
                } else {
                    wb5Var2.setTitle(le2Var2.b.title);
                }
                pa5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(wb5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                wb5 wb5Var3 = this.D1;
                if (z) {
                    wb5Var3.R(chat2.title, true, 180L, null);
                    wb5Var.getTitleTextView().setOnClickListener(new o95(this, (byte) 8));
                } else {
                    wb5Var3.setTitle(chat2.title);
                }
                if (ne2.W(this.O2)) {
                    if (d1()) {
                        pa5Var.b(this.O2.title, z);
                    } else {
                        pa5Var.b(of6.M0(2131743085, null), z);
                    }
                } else {
                    pa5Var.b(of6.M0(2131742944, null), z);
                }
            } else if (this.O2 == null) {
                wb5Var.setTitle(of6.M0(2131751780, null));
                pa5Var.b(of6.M0(2131751780, null), z);
            }
        }
        tra titleTextView = wb5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new ad5(titleTextView));
                TextView textView = pa5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ad5(textView), (Drawable) null);
                TextView nextTextView = pa5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ad5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            pa5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            pa5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        n9d n9dVar = this.s3;
        float f2 = -((n9dVar.d() - this.b.getPaddingBottom()) + f + (ol.M(68.0f) * this.l5.e) + ol.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * ol.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * ol.M(94.0f)) - (ol.M(104.0f) * this.P3.c)) - ol.M(91.0f);
        }
        float S1 = ol.S1(M, f2, n9dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + S1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - ol.M(250.0f));
        vc6 vc6Var = this.g3;
        if (vc6Var != null) {
            i = vc6Var.getContentHeight();
            vc6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f3 = i;
        xd5 xd5Var = this.R1;
        xd5Var.setTranslationY(S1 - f3);
        xd5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void J1() {
        float f;
        x21 x21Var;
        boolean z;
        if (this.E != null) {
            int M = ol.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.r0) - ol.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.E;
            wb5 wb5Var = this.D1;
            frameLayout.setTranslationY(ol.S1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + ol.M(10.0f), wb5Var.getY() + (-this.E.getTop()) + wb5Var.getHeight(), f));
            t31 t31Var = t31.x;
            if (t31Var != null && (x21Var = t31Var.e) != null && x21Var.getParent() != null && x21Var.getParent().getParent() == this.E) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                x21Var.setTop(z);
            }
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * ol.M(64.0f)));
        }
    }

    public final void L0() {
        boolean z;
        float f = this.l5.e;
        float S1 = ol.S1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(S1);
        imageView.setScaleY(ol.S1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float S12 = ol.S1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(S12);
        imageView2.setScaleY(ol.S1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void M0() {
        ee5 ee5Var = this.K4;
        if (ee5Var != null) {
            ee5Var.a.setRoundCorners(ol.M(8.0f));
            ee5 ee5Var2 = this.K4;
            ee5Var2.h = false;
            ee5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        tf5 tf5Var = this.I4;
        if (tf5Var != null && !this.M4 && tf5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        tf5 tf5Var2 = this.I4;
        if (tf5Var2 != null) {
            tf5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        id5 id5Var = this.L4;
        if (id5Var != null) {
            id5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = wtb.Bh;
            iArr[0] = wtb.w0(null, i2, false);
            iArr[1] = ol.S0(this.J3, 1.0f, wtb.w0(null, wtb.Ch, false), wtb.w0(null, wtb.qh, false));
            iArr[2] = ol.S0(this.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = wtb.w0(null, wtb.Ah, false);
            iArr[1] = ol.S0(this.J3, 1.0f, wtb.w0(null, wtb.ph, false), wtb.w0(null, wtb.qh, false));
            iArr[2] = wtb.w0(null, wtb.oh, false);
        } else if (i == 1) {
            iArr[0] = wtb.w0(null, wtb.xh, false);
            iArr[1] = ol.S0(this.J3, 1.0f, wtb.w0(null, wtb.sh, false), wtb.w0(null, wtb.th, false));
            iArr[2] = wtb.w0(null, wtb.rh, false);
        } else if (c1(i)) {
            iArr[0] = wtb.w0(null, wtb.bi, false);
            iArr[1] = wtb.w0(null, wtb.ci, false);
            iArr[2] = wtb.w0(null, wtb.di, false);
        } else {
            int i3 = wtb.Bh;
            iArr[0] = wtb.w0(null, i3, false);
            iArr[1] = ol.S0(this.J3, 1.0f, wtb.w0(null, wtb.Dh, false), wtb.w0(null, wtb.Eh, false));
            iArr[2] = ol.S0(this.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = lo2.f(0.5f, wtb.w0(null, wtb.Zh, false), wtb.w0(null, wtb.bi, false));
        } else if (i == 1) {
            iArr[3] = lo2.f(0.75f, wtb.w0(null, wtb.sh, false), lo2.f(0.5f, wtb.w0(null, wtb.wh, false), wtb.w0(null, wtb.yh, false)));
        } else {
            iArr[3] = lo2.f(0.5f, wtb.w0(null, wtb.Ah, false), wtb.w0(null, wtb.zh, false));
        }
    }

    public final void Q0(me2 me2Var) {
        me2 me2Var2;
        if (me2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ya5 ya5Var = this.P3;
            if (ya5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            lc5 lc5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    lc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                mf5 mf5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (me2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        ee5 ee5Var = (ee5) arrayList3.get(i2);
                        kd5 kd5Var = ee5Var.c;
                        if (kd5Var != null) {
                            kd5Var.setRenderer(null);
                            id5 id5Var = ee5Var.d;
                            if (id5Var != null) {
                                id5Var.setRenderer(null);
                            }
                            kd5 kd5Var2 = ee5Var.e;
                            if (kd5Var2 != null) {
                                kd5Var2.setRenderer(null);
                            }
                            arrayList.add(ee5Var.x);
                            ee5Var.b(false);
                            ee5Var.animate().alpha(0.0f).setListener(new vb5(this, ee5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    mf5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        ee5 ee5Var2 = (ee5) arrayList3.get(i3);
                        if (ee5Var2.e != null && ((me2Var2 = ee5Var2.x) == null || !me2Var2.equals(me2Var))) {
                            arrayList.add(ee5Var2.x);
                            ee5Var2.b(false);
                            id5 id5Var2 = ee5Var2.d;
                            if (id5Var2 != null) {
                                id5Var2.setRenderer(null);
                            }
                            kd5 kd5Var3 = ee5Var2.c;
                            if (kd5Var3 != null) {
                                kd5Var3.setRenderer(null);
                            }
                            ee5Var2.animate().alpha(0.0f).setListener(new vb5(this, ee5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    mf5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        ol.d3(new ii4(this, arrayList, (byte) 20));
                    }
                }
                ViewTreeObserver viewTreeObserver = lc5Var.getViewTreeObserver();
                hq1 hq1Var = new hq1(this, me2Var, !ya5Var.b);
                this.e4 = hq1Var;
                viewTreeObserver.addOnPreDrawListener(hq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                lc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (me2Var != null) {
                ua5 ua5Var = this.a4;
                if (ua5Var.getVisibility() != 0) {
                    ua5Var.setVisibility(0);
                    jd5 jd5Var = this.d4;
                    jd5Var.G(ua5Var, false);
                    this.h2 = true;
                    if (!ya5Var.b) {
                        ArrayList arrayList4 = jd5Var.e;
                        u86 u86Var = (u86) ua5Var.getLayoutManager();
                        if (u86Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((me2) arrayList4.get(i)).equals(me2Var)) {
                                    u86Var.g1(i, ol.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = lc5Var.getViewTreeObserver();
                    z zVar = new z(this, me2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                ya5Var.h(me2Var);
                ol.W3(ua5Var);
            } else if (lc5Var.getVisibility() != 0) {
                lc5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = lc5Var.getViewTreeObserver();
                ac5 ac5Var = new ac5(this, (byte) 0);
                this.e4 = ac5Var;
                viewTreeObserver3.addOnPreDrawListener(ac5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = lc5Var.getViewTreeObserver();
                ac5 ac5Var2 = new ac5(this, (byte) 1);
                this.e4 = ac5Var2;
                viewTreeObserver4.addOnPreDrawListener(ac5Var2);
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
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !ne2.t0(M0)) {
            TLRPC.ChatFull N0 = yg7.s1(i2).N0(U0());
            String K = ne2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = my6.o(yg7.s1(i2).N2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = yg7.l1(this.O2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new wj1(this, N0, z, (byte) 4));
                return;
            }
            j1(null, str, true, z);
        } else if (this.P2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                le2 le2Var = this.P2;
                exportgroupcallinvite.call = le2Var.h(le2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new x95(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ya5 ya5Var = this.P3;
            if (ya5Var.b) {
                return ya5Var.getUndoView();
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
            le2 le2Var = this.P2;
            if (le2Var == null) {
                le2 le2Var2 = sharedInstance.groupCall;
                this.P2 = le2Var2;
                this.d4.c = le2Var2;
                this.P3.setGroupCall(le2Var2);
                le2Var = this.P2;
                this.c4.c = le2Var;
            }
            xd5 xd5Var = this.R1;
            if (xd5Var != null) {
                xd5Var.H0(this.j1.a, le2Var.h(false));
            }
            this.D1.setTitleRightMargin(ol.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            kc5 kc5Var = this.K1;
            if (kc5Var != null && kc5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, wtb.w0(null, wtb.uh, false), 0.3f, false, of6.M0(2131743002, null), false, true);
                F1(true);
                if (ne2.W(this.O2)) {
                    i = 2131743119;
                } else {
                    i = 2131743018;
                }
                this.n3.setText(of6.M0(i, null));
                lc5 lc5Var = this.F1;
                lc5Var.setVisibility(0);
                r7 r7Var = this.Y2;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(lc5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(lc5Var, View.TRANSLATION_Y, ol.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(kc5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(kc5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(kc5Var, property, 0.0f);
                tra traVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(traVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(traVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(traVar, property, 0.0f);
                tra traVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(traVar2, property2, 0.0f), ObjectAnimator.ofFloat(traVar2, property3, 0.0f), ObjectAnimator.ofFloat(traVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(j63.g);
                animatorSet.addListener(new bc5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = yg7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                pd[] pdVarArr = {new pd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                le2 le2Var = this.P2;
                invitetogroupcall.call = le2Var.h(le2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new ca5(this, j, pdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    ol.e3(new da5(this, pdVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        float f;
        int M = ol.M(74.0f);
        float f2 = this.o2 - M;
        if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - ol.M(14.0f)));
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
        le2 le2Var = this.P2;
        if (le2Var != null && le2Var.b.rtmp_stream) {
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
        me2 me2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = ds7.v2;
        lc5 lc5Var = this.F1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            le2 le2Var = this.P2;
            if (le2Var != null && le2Var.b.id == l.longValue()) {
                le2 le2Var2 = this.P2;
                if (le2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.i2 > 0L ? 1 : (this.i2 == 0L ? 0 : -1));
                k5 k5Var = this.j1;
                if (i9 == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !le2Var2.k())) {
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
                        ue4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    ol.e3(new q95(this, (byte) 3), 3000L);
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
                int childCount = lc5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = lc5Var.getChildAt(i10);
                    if (childAt instanceof tf5) {
                        ((tf5) childAt).a(true, false);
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
                                ArrayList arrayList = yg7.s1(k5Var.a).y;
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
                            if (uh3.D(longValue)) {
                                TLRPC.User X1 = yg7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || lhc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = yg7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !ne2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == ds7.x2) {
            ya5 ya5Var = this.P3;
            if (ya5Var.b && this.P2 != null) {
                boolean c = ya5Var.c();
                le2 le2Var3 = this.P2;
                if (le2Var3 != null && ya5Var.b && (me2Var = ya5Var.e) != null && le2Var3.d.f(s87.B1(me2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    me2 me2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        me2 me2Var3 = (me2) arrayList2.get(i8);
                        if (this.P2.P.g(s87.B1(me2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = me2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ya5Var.d != s87.B1(groupCallParticipant3.peer)) {
                                me2Var2 = me2Var3;
                            }
                        }
                        i8++;
                    }
                    if (me2Var2 != null) {
                        Q0(me2Var2);
                    }
                }
            }
            ya5Var.setVisibleParticipant(true);
            H1();
        } else if (i == ds7.Q4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == ds7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (ne2.W(this.O2)) {
                        M0 = of6.M0(2131743090, null);
                    } else {
                        M0 = of6.M0(2131742957, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = z00.k(new StringBuilder(of6.M0(2131751062, null)), "\n", str);
                } else if (ne2.W(this.O2)) {
                    M0 = of6.M0(2131743116, null);
                } else {
                    M0 = of6.M0(2131743008, null);
                }
                AlertDialog$Builder K = qj.K(getContext(), of6.M0(2131742944, null), M0);
                K.i(new w95(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        } else if (i == ds7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == ds7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long B1 = s87.B1(this.q2);
            le2 le2Var4 = this.P2;
            if (le2Var4 != null && chatFull.id == (-B1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) le2Var4.d.f(B1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                ol.W3(lc5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt2 = this.q4.getChildAt(i8);
                        if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            a8 a8Var = (a8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743144;
                            } else {
                                i5 = 2131743054;
                            }
                            String M03 = of6.M0(i5, null);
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
        } else if (i == ds7.u1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == ds7.A2) {
            int childCount2 = lc5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                od9 H = lc5Var.H(lc5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof tf5) {
                        tf5 tf5Var = (tf5) view;
                        if (tf5Var.getParticipant() != null) {
                            tf5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == ds7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = s87.B1(this.q2);
            if (this.P2 != null && B12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(B12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                ol.W3(lc5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt3 = this.q4.getChildAt(i8);
                        if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            a8 a8Var2 = (a8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743145;
                            } else {
                                i3 = 2131743055;
                            }
                            String M04 = of6.M0(i3, null);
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
        } else if (i == ds7.j0) {
            y0(true);
            ol.W3(lc5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = yg7.s5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            ol.W3(lc5Var);
        } else if (i == ds7.y2) {
            ub5 ub5Var = this.p2;
            if (ub5Var != null) {
                ub5Var.a(true, true);
            }
            z1();
        } else if (i == ds7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            rc5 rc5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            rc5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        lh5 lh5Var = this.u3;
        if (lh5Var != null) {
            lh5Var.dismiss();
        }
        this.h2 = true;
        ds7.e().k(ds7.E2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ds7.f(i).n(this, ds7.M0);
        ds7.f(i2).n(this, ds7.v2);
        ds7.f(i2).n(this, ds7.T);
        ds7.f(i2).n(this, ds7.u1);
        ds7.f(i2).n(this, ds7.A2);
        ds7.f(i2).n(this, ds7.E0);
        ds7.f(i2).n(this, ds7.j0);
        ds7.f(i2).n(this, 2);
        ds7.f(i2).n(this, ds7.y2);
        ds7.f(i2).n(this, ds7.x2);
        ds7.f(i2).n(this, ds7.T3);
        ds7.e().n(this, ds7.Q4);
        ds7.e().n(this, ds7.C2);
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

    public final void e1(LaunchActivity launchActivity, le2 le2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ke2 ke2Var;
        if (view instanceof kd5) {
            Q0(((kd5) view).getParticipant());
        } else if (view instanceof tf5) {
            v1((tf5) view);
        } else {
            boolean z2 = view instanceof ld5;
            Collection collection = null;
            yc5 yc5Var = this.E1;
            if (z2) {
                ld5 ld5Var = (ld5) view;
                if (ld5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - yc5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - yc5Var.n);
                        } else {
                            int i3 = i - yc5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - yc5Var.s);
                            } else {
                                int i4 = i - yc5Var.f;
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
                                if (z && (ke2Var = (ke2) this.P2.k.get(l)) != null) {
                                    by5 I = by5.I(this.c, this.H0, ld5Var);
                                    I.l(2131232137, of6.M0(2131749206, null), new Runnable(this) {
                                        public final dd5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ke2 ke2Var2 = ke2Var;
                                            final dd5 dd5Var = this.b;
                                            dd5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(dd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            dd5 dd5Var2 = dd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        yg7.s1(dd5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        dd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        yg7.s1(dd5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        dd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    le2 le2Var2 = dd5Var.P2;
                                                    if (le2Var2 != null) {
                                                        ke2Var2.b = false;
                                                        le2Var2.k.put(l2, ke2Var2);
                                                        dd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(dd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            dd5 dd5Var2 = dd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        yg7.s1(dd5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        dd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        yg7.s1(dd5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        dd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                                    yg7.s1(dd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    le2 le2Var3 = dd5Var.P2;
                                                    if (le2Var3 != null) {
                                                        le2Var3.j.remove(l2);
                                                        dd5Var.P2.n.remove(l2);
                                                        dd5Var.P2.k.remove(l2);
                                                        dd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ke2Var.a());
                                    I.b(2131232336, of6.M0(2131749217, null), new Runnable(this) {
                                        public final dd5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ke2 ke2Var2 = ke2Var;
                                            final dd5 dd5Var = this.b;
                                            dd5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(dd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            dd5 dd5Var2 = dd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        yg7.s1(dd5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        dd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        yg7.s1(dd5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        dd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    le2 le2Var2 = dd5Var.P2;
                                                    if (le2Var2 != null) {
                                                        ke2Var2.b = false;
                                                        le2Var2.k.put(l2, ke2Var2);
                                                        dd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(dd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            dd5 dd5Var2 = dd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        yg7.s1(dd5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        dd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        yg7.s1(dd5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        dd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                                    yg7.s1(dd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    le2 le2Var3 = dd5Var.P2;
                                                    if (le2Var3 != null) {
                                                        le2Var3.j.remove(l2);
                                                        dd5Var.P2.n.remove(l2);
                                                        dd5Var.P2.k.remove(l2);
                                                        dd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(wtb.c0(ol.M(8.0f), ol.M(8.0f), this.s2.getColor()));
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
                    bundle.putLong("user_id", ld5Var.getUser().id);
                    if (ld5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == yc5Var.x) {
                if (ne2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ne2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = yg7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    le2 le2Var2 = this.P2;
                    lh5 lh5Var = new lh5(context, i5, chat2, N0, le2Var2.d, le2Var2.n);
                    this.u3 = lh5Var;
                    lh5Var.setOnDismissListener(new w95(this, (byte) 3));
                    lh5 lh5Var2 = this.u3;
                    lh5Var2.W1 = new ha5(this);
                    lh5Var2.show();
                }
            } else if (i == yc5Var.y) {
                le2 le2Var3 = this.P2;
                if (le2Var3 != null && le2Var3.b != null) {
                    shc shcVar = new shc(launchActivity, this.a, new v73());
                    le2 le2Var4 = this.P2;
                    if (le2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(le2Var4.e).map(new w00((byte) 8)).collect(Collectors.toSet());
                    }
                    shcVar.o2.addAll(collection);
                    shcVar.a1(false, true);
                    shcVar.n2 = new q95(this, (byte) 9);
                    shcVar.a1(false, true);
                    shcVar.p2 = new gg2(this, le2Var, (byte) 25);
                    shcVar.show();
                }
            } else if (i == yc5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        ds7.e().k(ds7.E2, new Object[0]);
        le5.k(getContext());
        return false;
    }

    public final void f1(ky0 ky0Var, pd pdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.m2) {
            e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof bw1) {
                boolean ea = ((bw1) eVar).ea();
                this.m2 = true;
                this.n2 = true;
                sg sgVar = new sg(ky0Var, editTextBoldCursor, z, pdVar, (byte) 19);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                ol.e3(sgVar, j);
                return;
            }
            this.m2 = true;
            this.n2 = true;
            if (ky0Var != null) {
                ky0Var.r0(true);
            } else if (pdVar != null) {
                pdVar.k(true);
            }
            if (z) {
                ol.e3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ee5) arrayList.get(i)).j(false);
        }
        jc5 jc5Var = this.A1;
        d2d d2dVar = jc5Var.w;
        if (d2dVar != null) {
            d2dVar.b(false);
        }
        jc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        ua5 ua5Var = this.a4;
        if (ua5Var.getVisibility() == 0) {
            this.d4.G(ua5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ee5) arrayList.get(i)).j(true);
        }
        jc5 jc5Var = this.A1;
        d2d d2dVar = jc5Var.w;
        if (d2dVar != null) {
            d2dVar.b(true);
        }
        jc5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void k1() {
        le2 le2Var = this.P2;
        if (le2Var != null && le2Var.b != null) {
            pd pdVar = new pd(3, null, getContext());
            pdVar.q(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.P2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new vrc(this, pdVar, exportgroupcallinvite, (byte) 1));
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(wtb.w0(null, wtb.Fh, false));
            }
            r7 r7Var = this.X2;
            if (r7Var != null) {
                int i = wtb.Yg;
                r7Var.O(wtb.w0(null, i, false), false);
                r7Var.O(wtb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(wtb.w0(null, wtb.Vg, false));
            }
            int w0 = wtb.w0(null, wtb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, wtb.w0(null, wtb.mh, false));
            u1(this.a3, w0);
            u1(this.b3, w0);
            u1(this.i3, w0);
            u1(this.j3, w0);
            u1(this.k3, w0);
        } catch (Exception e) {
            ue4.g(e, true);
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
                M0 = yg7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = yg7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                    this.X1.t0(new bw1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.X1.N0(this.a);
                    e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                    if ((eVar instanceof bw1) && ((bw1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.X1.t0(new bw1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    C1(2, true);
                } else if (i == 9) {
                    sr5 sr5Var = this.W3;
                    if (sr5Var == null || !sr5Var.g()) {
                        TLRPC.User f = xgc.h(k5Var.a).f();
                        sr5 sr5Var2 = new sr5(0, true, true);
                        this.W3 = sr5Var2;
                        sr5Var2.I = true;
                        sr5Var2.S = true;
                        sr5Var2.H = true;
                        sr5Var2.K = true;
                        sr5Var2.T = true;
                        sr5Var2.a = this.X1.N().getLastFragment();
                        sr5 sr5Var3 = this.W3;
                        nc5 nc5Var = new nc5(this, j);
                        this.X3 = nc5Var;
                        sr5Var3.b = nc5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        sr5Var3.n(z, new q95(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = qj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = of6.M0(2131743406, null);
                    } else {
                        M02 = of6.M0(2131751416, null);
                    }
                    String str7 = M02;
                    final pd pdVar = alertDialog$Builder.a;
                    pdVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131743034;
                    } else {
                        i15 = 2131751419;
                    }
                    pdVar.U = of6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (yg7.s1(i20).N0(j2) == null) {
                            yg7.s1(i20).d3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = wtb.Yg;
                    uub.X(editText2, i21, null);
                    if (i19 > 0) {
                        M03 = of6.M0(2131743406, null);
                    } else {
                        M03 = of6.M0(2131751416, null);
                    }
                    editText2.setHint(M03);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(wtb.T(context));
                    editText2.setMaxLines(4);
                    editText2.setRawInputType(147457);
                    editText2.setImeOptions(6);
                    if (i19 > 0) {
                        i16 = 70;
                    } else {
                        i16 = 255;
                    }
                    di diVar = new di(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r23] = diVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(wtb.w0(null, wtb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (of6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, sye.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (of6.a0) {
                        i18 = ol.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = ol.M(8.0f);
                    if (of6.a0) {
                        M = 0;
                    } else {
                        M = ol.M(24.0f);
                    }
                    editText2.setPadding(i18, M2, M, ol.M(8.0f));
                    editText2.addTextChangedListener(new ei(i16, numberTextView));
                    ol.U3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final sf sfVar = new sf(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(of6.M0(2131745661, null), sfVar);
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    pdVar.O = new df(editText2, (byte) 1);
                    frameLayout3.addView(editText2, sye.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    ol.F3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                pd pdVar2 = pdVar;
                                if (pdVar2.isShowing()) {
                                    sfVar.n(pdVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    pdVar.j(wtb.w0(null, wtb.lh, false));
                    pdVar.show();
                    pdVar.o(wtb.w0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = qj.a;
                    if (uh3.D(j)) {
                        TLRPC.User X1 = yg7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = yg7.s1(i22).M0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131743053;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131743052;
                    }
                    String M04 = of6.M0(i10, r15);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = M04;
                    LinearLayout j3 = cn9.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = wtb.Yg;
                    uub.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (of6.a0) {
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
                        i13 = 2131743051;
                    }
                    editText3.setHint(of6.M0(i13, str5));
                    editText3.setBackground(wtb.T(context2));
                    editText3.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        uub.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (of6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(of6.M0(2131748775, null));
                        editText.setBackground(wtb.T(context2));
                        editText.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
                    } else {
                        editText = null;
                    }
                    ol.F3(editText3);
                    j3.addView(editText3, sye.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, sye.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(j3);
                    EditText editText4 = editText;
                    nf nfVar = new nf(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(of6.M0(2131745661, null), nfVar);
                    alertDialog$Builder2.g(of6.M0(2131752562, null), null);
                    pdVar2.O = new of(editText3, editText4, (byte) 0);
                    pdVar2.j(wtb.w0(null, wtb.lh, false));
                    pdVar2.show();
                    pdVar2.o(wtb.w0(null, i23, false));
                    pf pfVar = new pf(pdVar2, nfVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(pfVar);
                    } else {
                        editText3.setOnEditorActionListener(pfVar);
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
                    sharedInstance.setParticipantVolume(groupCallParticipant, ne2.H(groupCallParticipant));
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
                int i24 = wtb.gh;
                pd pdVar3 = alertDialog$Builder3.a;
                pdVar3.J = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = wtb.Yg;
                uub.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (of6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                oc0 oc0Var = new oc0((rtb) null);
                oc0Var.s(ol.M(12.0f));
                af0 af0Var = new af0(getContext());
                af0Var.setRoundRadius(ol.M(20.0f));
                if (of6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(af0Var, sye.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                oc0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    af0Var.g(user, oc0Var);
                    str = lhc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    af0Var.g(chat, oc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                ig4.w(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (of6.a0) {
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
                        textView3.setText(of6.M0(2131743059, null));
                        cn9.r(null, null, 2131743060, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(of6.M0(2131742983, null));
                        if (ne2.W(this.O2)) {
                            cn9.r(null, null, 2131743102, new Object[]{str, str2}, textView2);
                        } else {
                            cn9.r(null, null, 2131742984, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(of6.M0(2131743040, null));
                    cn9.r(null, null, 2131743041, new Object[]{str, str2}, textView2);
                }
                boolean z3 = of6.a0;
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
                frameLayout4.addView(textView3, sye.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (of6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, sye.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(of6.M0(2131742949, null), new x54(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(of6.M0(2131743042, null), new nt0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(of6.M0(2131752562, r12), r12);
                pdVar3.j(wtb.w0(r12, wtb.lh, false));
                pdVar3.show();
                if (i == 2 && (textView = (TextView) pdVar3.c(-1)) != null) {
                    uub.X(textView, wtb.mh, r12);
                }
            }
        }
    }

    public final void n1(boolean r18, defpackage.tf5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.n1(boolean, tf5):void");
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.w1.setText("");
        le2 le2Var = this.P2;
        if (le2Var != null && le2Var.b != null && (h = le2Var.h(le2Var.a)) != null) {
            le2 le2Var2 = this.P2;
            long j2 = le2Var2.b.id;
            TLRPC.Peer peer = le2Var2.J;
            if (peer != null) {
                j = uh3.n(peer);
            } else {
                j = xgc.h(this.a).n;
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
        lc5 lc5Var = this.F1;
        if (lc5Var.getVisibility() == 0) {
            ol.W3(lc5Var);
        }
        ua5 ua5Var = this.a4;
        if (ua5Var.getVisibility() == 0) {
            ol.W3(ua5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ee5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        ub5 ub5Var = this.p2;
        if (ub5Var != null) {
            ub5Var.a(false, false);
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
            ((ee5) arrayList.get(i)).j(true);
        }
        ub5 ub5Var = this.p2;
        if (ub5Var != null && VoIPService.getSharedInstance() != null) {
            ub5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        ya5 ya5Var = this.P3;
        if (ya5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = ya5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = wtb.ah;
        int w0 = wtb.w0(null, i3, false);
        int i4 = wtb.Xg;
        int S0 = ol.S0(f, 1.0f, w0, wtb.w0(null, i4, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = ol.S0(max, 1.0f, wtb.w0(null, i3, false), wtb.w0(null, i4, false));
        int S02 = ol.S0(f, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, wtb.kh, false));
        rc5 rc5Var = this.e2;
        if (rc5Var != null) {
            rc5Var.j = S02;
            tb tbVar = rc5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        lc5 lc5Var = this.F1;
        lc5Var.setGlowColor(S02);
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
        int S03 = ol.S0(f, 1.0f, wtb.w0(null, wtb.uh, false), wtb.w0(null, wtb.vh, false));
        this.p1.a(S03, S03);
        int S04 = ol.S0(f, 1.0f, wtb.w0(null, wtb.ch, false), wtb.w0(null, wtb.fh, false));
        int S05 = ol.S0(f, 1.0f, wtb.w0(null, wtb.dh, false), wtb.w0(null, wtb.ih, false));
        int v0 = wtb.v0(wtb.Fi, this.H0);
        int childCount = lc5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = lc5Var.getChildAt(i6);
            if (childAt instanceof nf5) {
                nf5 nf5Var = (nf5) childAt;
                if (b1()) {
                    nf5Var.a(v0, v0);
                } else {
                    nf5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof tf5;
                wb5 wb5Var = this.D1;
                if (z) {
                    tf5 tf5Var = (tf5) childAt;
                    if (wb5Var.getTag() != null) {
                        i2 = wtb.ih;
                    } else {
                        i2 = wtb.dh;
                    }
                    tf5Var.f(i2, S05);
                } else if (childAt instanceof ld5) {
                    ld5 ld5Var = (ld5) childAt;
                    if (wb5Var.getTag() != null) {
                        i = wtb.ih;
                    } else {
                        i = wtb.dh;
                    }
                    ld5Var.a(i, S05);
                }
            }
        }
        this.b.invalidate();
        lc5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        le2 le2Var = this.P2;
        togglegroupcallsettings.call = le2Var.h(le2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        uq3 uq3Var = Utilities.d;
        Objects.requireNonNull(uq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(uq3Var, (byte) 0), new z95(this, (byte) 0));
    }

    public final void r1(float f) {
        lc5 lc5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        od9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        le2 le2Var = this.P2;
        if (le2Var != null && (lc5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(s87.B1(this.q2))) != null) {
            ya5 ya5Var = this.P3;
            if (!ya5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = lc5Var.L(indexOf + this.E1.d)) != null) {
                    View view = L.a;
                    if (view instanceof tf5) {
                        ((tf5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    ua5 ua5Var = this.a4;
                    if (i >= ua5Var.getChildCount()) {
                        break;
                    }
                    id5 id5Var = (id5) ua5Var.getChildAt(i);
                    if (s87.B1(id5Var.getParticipant().peer) == s87.B1(groupCallParticipant.peer)) {
                        id5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            ya5Var.i(groupCallParticipant, f * 15.0f);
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
        lc5 lc5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) lc5Var.getLayoutParams()).topMargin));
        float M2 = f - ol.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        ya5 ya5Var = this.P3;
        sa5 sa5Var = this.U2;
        pa5 pa5Var = this.T2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.r0) / (a.getCurrentActionBarHeight() + ((M - this.r0) - ol.M(14.0f))));
            if (ol.P1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (ol.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float v = cq1.v(min, 0.1f, 1.2f, 1.0f);
            pa5Var.setScaleX(Math.max(0.9f, v));
            pa5Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            pa5Var.setAlpha((1.0f - ya5Var.c) * Math.max(0.0f, f3));
            sa5Var.setScaleX(Math.max(0.9f, v));
            sa5Var.setScaleY(Math.max(0.9f, v));
            sa5Var.setAlpha((1.0f - ya5Var.c) * Math.max(0.0f, f3));
        } else {
            pa5Var.setScaleX(1.0f);
            pa5Var.setScaleY(1.0f);
            pa5Var.setAlpha(1.0f - ya5Var.c);
            sa5Var.setScaleX(1.0f);
            sa5Var.setScaleY(1.0f);
            sa5Var.setAlpha(1.0f - ya5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(44.0f)) - f4));
        rb5 rb5Var = this.G1;
        if (rb5Var != null) {
            rb5Var.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            fk5 fk5Var = new fk5(8, null, getContext(), true);
            this.b2 = fk5Var;
            fk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, sye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ne2.W(this.O2);
            fk5 fk5Var2 = this.b2;
            if (W) {
                fk5Var2.setText(of6.M0(2131743103, null));
            } else {
                fk5Var2.setText(of6.M0(2131742985, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-ol.m);
        this.b2.c(view);
    }

    public final void x1() {
        le2 le2Var = this.P2;
        if (le2Var != null && le2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            le2 le2Var2 = this.P2;
            togglegroupcallsettings.call = le2Var2.h(le2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
            uq3 uq3Var = Utilities.d;
            Objects.requireNonNull(uq3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(uq3Var, (byte) 0), new z95(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.y0(boolean):void");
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
        le2 le2Var = this.P2;
        msc mscVar = this.q1;
        msc mscVar2 = this.m1;
        msc mscVar3 = this.o1;
        msc mscVar4 = this.l1;
        msc mscVar5 = this.n1;
        msc mscVar6 = this.p1;
        msc mscVar7 = this.r1;
        boolean z11 = true;
        la5 la5Var = this.k1;
        boolean z12 = false;
        if (le2Var != null && !le2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(s87.B1(this.q2));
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
            la5Var.c(mscVar7, true, z);
            la5Var.c(mscVar6, true, z);
            la5Var.c(mscVar5, z8, z);
            la5Var.c(mscVar4, z12, z);
            la5Var.c(mscVar3, z7, z);
            la5Var.c(mscVar2, z9, z);
            la5Var.c(mscVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        la5Var.c(mscVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        la5Var.c(mscVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        la5Var.c(mscVar3, z11, z);
        la5Var.c(mscVar5, false, z);
        la5Var.c(mscVar4, false, z);
        la5Var.c(mscVar2, false, z);
        la5Var.c(mscVar, false, z);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(kd5 kd5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (kd5Var.getRenderer() == null) {
                    kd5Var.setRenderer(ee5.c(this.N3, this.P3, kd5Var, null, null, kd5Var.getParticipant(), this.P2, this));
                }
            } else if (kd5Var.getRenderer() != null) {
                kd5Var.getRenderer().setPrimaryView(null);
                kd5Var.setRenderer(null);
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
        le2 le2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        le2 le2Var2 = this.P2;
        r7 r7Var = this.X2;
        r7 r7Var2 = this.Z2;
        if (le2Var2 == null || le2Var2.k()) {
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
        TLRPC.Chat M02 = yg7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M02 != null) {
            this.O2 = M02;
        }
        boolean y = ne2.y(3, this.O2);
        a8 a8Var = this.a3;
        if (!y && (((ne2.T(this.O2) && ((chat2 = this.O2) == null || !chat2.megagroup)) || (!ne2.t0(this.O2) && !ne2.y(3, this.O2))) && (!ne2.T(this.O2) || (chat = this.O2) == null || chat.megagroup || !ne2.t0(chat)))) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
        le2 le2Var3 = this.P2;
        a8 a8Var2 = this.p3;
        a8 a8Var3 = this.o3;
        if (le2Var3 != null && (groupCall2 = le2Var3.b) != null && groupCall2.can_change_messages_enabled) {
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(s87.B1(this.q2));
        le2 le2Var4 = this.P2;
        a8 a8Var4 = this.d3;
        if (le2Var4 != null && !le2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(0);
        } else {
            a8Var4.setVisibility(8);
        }
        if (lka.D0) {
            i = 2131232269;
        } else {
            i = 2131232268;
        }
        a8Var4.setIcon(i);
        if (lka.D0) {
            i2 = 2131742918;
        } else {
            i2 = 2131742919;
        }
        a8Var4.setSubtext(of6.M0(i2, null));
        le2 le2Var5 = this.P2;
        if (le2Var5 != null && !le2Var5.k() && DictationAsr.J()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.e3;
        a8Var5.setVisibility(i3);
        boolean a = sc6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744951;
        } else {
            i4 = 2131744952;
        }
        a8Var5.setSubtext(of6.M0(i4, null));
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
            zc5 zc5Var = this.S2;
            zc5Var.f = z4;
            zc5Var.d = 1.0f;
            zc5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            q95 q95Var = this.t3;
            if (z5) {
                if (q95Var == null) {
                    q95 q95Var2 = new q95(this, (byte) 6);
                    this.t3 = q95Var2;
                    ol.e3(q95Var2, 1000L);
                }
                a8Var8.setText(of6.M0(2131742961, null));
            } else {
                if (q95Var != null) {
                    ol.r(q95Var);
                    this.t3 = null;
                }
                a8Var8.setText(of6.M0(2131742986, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.j(of6.M0(2131743072, null), 2131232361, null);
            } else {
                a8Var9.j(of6.M0(2131743074, null), 2131232360, null);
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
                    a8Var9.j(of6.M0(2131743072, null), 2131232361, null);
                    a8Var9.setContentDescription(of6.M0(2131743072, null));
                } else {
                    a8Var9.j(of6.M0(2131743074, null), 2131232360, null);
                    a8Var9.setContentDescription(of6.M0(2131743074, null));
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
        if (b1() && ((le2Var = this.P2) == null || (groupCall = le2Var.b) == null || !groupCall.creator)) {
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
            long B1 = s87.B1(this.q2);
            boolean D = uh3.D(B1);
            int i7 = k5Var.a;
            if (D) {
                M0 = yg7.s1(i7).X1(Long.valueOf(B1));
            } else {
                M0 = yg7.s1(i7).M0(Long.valueOf(-B1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 != null && !ne2.W(chat3) && d1() && a8Var.getVisibility() == 8) {
            r7Var.setVisibility(8);
        } else {
            r7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != ol.M(96.0f)) {
            layoutParams.rightMargin = ol.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(ol.M(48.0f) << 1);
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
    public final void G(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
