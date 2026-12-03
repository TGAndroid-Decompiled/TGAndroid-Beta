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
public final class fd5 extends ly0 implements as7, VoIPService.StateListener, ta4 {
    public static fd5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final lc5 A1;
    public final l79 A2;
    public float A3;
    public boolean A4;
    public final vn B1;
    public boolean B2;
    public ed5 B3;
    public boolean B4;
    public final ta5 C1;
    public final el0 C2;
    public ed5 C3;
    public RenderNode C4;
    public final yb5 D1;
    public final el0 D2;
    public long D3;
    public float D4;
    public final ad5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final nc5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final tb5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final ob5 H4;
    public final rb5 I1;
    public final Matrix I2;
    public int I3;
    public vf5 I4;
    public final ura J1;
    public final Paint J2;
    public float J3;
    public md5 J4;
    public final mc5 K1;
    public float K2;
    public int K3;
    public ge5 K4;
    public final ura L1;
    public float L2;
    public boolean L3;
    public kd5 L4;
    public final vc5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final lg4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public me2 P2;
    public final ab5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final gb5 Q3;
    public ic5 Q4;
    public final zd5 R1;
    public final String R2;
    public final ub5 R3;
    public int R4;
    public final int S1;
    public final bd5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final ra5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final ua5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public ur5 W3;
    public int W4;
    public LaunchActivity X1;
    public final r7 X2;
    public pc5 X3;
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
    public final wa5 a4;
    public int a5;
    public hk5 b2;
    public final a8 b3;
    public final mc9 b4;
    public int b5;
    public hk5 c2;
    public final a8 c3;
    public final of5 c4;
    public int c5;
    public int d2;
    public final a8 d3;
    public final ld5 d4;
    public int d5;
    public tc5 e2;
    public final a8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final vc6 f3;
    public final hf1 f4;
    public int f5;
    public fc5 g2;
    public final xc6 g3;
    public boolean g4;
    public int g5;
    public final cb5 h1;
    public boolean h2;
    public final uc6 h3;
    public final ArrayList h4;
    public final jc5 h5;
    public final ha5 i1;
    public long i2;
    public final a8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final a8 j3;
    public final s95 j4;
    public Integer j5;
    public final na5 k1;
    public boolean k2;
    public final a8 k3;
    public final sa5 k4;
    public final dn0 k5;
    public final nsc l1;
    public final RectF l2;
    public final a8 l3;
    public final ho3 l4;
    public final dn0 l5;
    public final nsc m1;
    public boolean m2;
    public final a8 m3;
    public final s95 m4;
    public final ua4 m5;
    public final nsc n1;
    public boolean n2;
    public final a8 n3;
    public final LongSparseIntArray n4;
    public final dn0 n5;
    public final nsc o1;
    public float o2;
    public final a8 o3;
    public final eb5 o4;
    public final nsc p1;
    public wb5 p2;
    public final a8 p3;
    public final bb5 p4;
    public final nsc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final nsc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final oa5 s1;
    public final Paint s2;
    public final n9d s3;
    public final l79 s4;
    public final Paint t1;
    public final ArrayList t2;
    public s95 t3;
    public byte t4;
    public final nb5 u1;
    public final ArrayList u2;
    public nh5 u3;
    public boolean u4;
    public final mb5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final kb5 w1;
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
    public s99 z1;
    public final l79 z2;
    public final ed5[] z3;
    public final xa5 z4;

    public fd5(final LaunchActivity launchActivity, k5 k5Var, me2 me2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((stb) null, (Context) launchActivity, true, true);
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
        this.s3 = new n9d(new s95(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new ed5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new hf1();
        this.h4 = new ArrayList();
        this.j4 = new s95(this, (byte) 0);
        this.k4 = new sa5(this);
        this.l4 = new ho3((byte) 13);
        this.m4 = new s95(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new jc5(this);
        k63 k63Var = k63.f;
        this.k5 = new dn0(2, this, k63Var, 350L);
        this.l5 = new dn0(3, this, k63Var, 220L, true);
        this.m5 = new ua4(4, this, k63Var, 350L);
        final fd5 fd5Var = this;
        fd5Var.n5 = new dn0(5, this, k63Var, 350L);
        pl.T(fd5Var.getWindow());
        fd5Var.Q0 = true;
        fd5Var.j1 = k5Var;
        fd5Var.P2 = me2Var;
        fd5Var.N2 = inputPeer;
        fd5Var.O2 = chat;
        fd5Var.R2 = str;
        fd5Var.a = k5Var.a;
        fd5Var.Q2 = z;
        fd5Var.H0 = new w73();
        fd5Var.O0 = true;
        fd5Var.P0 = true;
        fd5Var.S1 = ah7.s1(fd5Var.a).n4.E.f();
        fd5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        fd5Var.x0 = new db5(fd5Var);
        fd5Var.r = true;
        fd5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            fd5Var.getWindow().setNavigationBarColor(-16777216);
        }
        fd5Var.s = true;
        fd5Var.E0 = -1;
        fd5Var.H4 = new ob5(fd5Var);
        fd5Var.setOnDismissListener(new y95(fd5Var, (byte) 0));
        fd5Var.o0 = (byte) 75;
        ad5 ad5Var = new ad5(fd5Var, launchActivity);
        fd5Var.E1 = ad5Var;
        xi2 xi2Var = new xi2(true);
        int i2 = wtb.hh;
        xi2Var.b(wtb.u0(i2));
        xi2Var.d();
        yb5 yb5Var = new yb5(fd5Var, launchActivity, xi2Var);
        fd5Var.D1 = yb5Var;
        yb5Var.setSubtitle("");
        yb5Var.getSubtitleTextView().setVisibility(0);
        yb5Var.u();
        yb5Var.getAdditionalSubtitleTextView().setPadding(pl.M(24.0f), 0, 0, 0);
        pl.S3(1.0f, yb5Var.getAdditionalSubtitleTextView(), fd5Var.i4, false);
        yb5Var.getAdditionalSubtitleTextView().setTextColor(wtb.u0(i2));
        int i3 = wtb.ch;
        uub.l(yb5Var, 6, i3, null);
        yb5Var.setBackButtonImage(2131231246);
        yb5Var.setOccupyStatusBar(false);
        yb5Var.setAllowOverlayTitle(false);
        int i4 = wtb.Yg;
        uub.l(yb5Var, 1, i4, null);
        uub.l(yb5Var, 3, wtb.z8, null);
        uub.c(yb5Var, i4);
        uub.l(yb5Var, 6, i3, null);
        yb5Var.setActionBarMenuOnItemClick(new gc5(fd5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            fd5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                fd5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                fd5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                fd5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new t95(fd5Var, (byte) 2);
        k5Var.c().b(fd5Var, es7.v2);
        k5Var.c().b(fd5Var, es7.M0);
        k5Var.c().b(fd5Var, es7.T);
        k5Var.c().b(fd5Var, es7.u1);
        k5Var.c().b(fd5Var, es7.A2);
        k5Var.c().b(fd5Var, es7.E0);
        k5Var.c().b(fd5Var, es7.j0);
        k5Var.c().b(fd5Var, 2);
        k5Var.c().b(fd5Var, es7.y2);
        k5Var.c().b(fd5Var, es7.x2);
        k5Var.c().b(fd5Var, es7.T3);
        es7.e().b(fd5Var, es7.Q4);
        es7.e().b(fd5Var, es7.C2);
        fd5Var.U1 = launchActivity.getResources().getDrawable(2131232748).mutate();
        l79 l79Var = new l79(2131624342, pl.M(46.0f), pl.M(46.0f), true, null);
        fd5Var.z2 = l79Var;
        fd5Var.A2 = new l79(2131624045, pl.M(46.0f), pl.M(46.0f), true, null);
        lc5 lc5Var = new lc5(fd5Var, launchActivity);
        fd5Var.A1 = lc5Var;
        fd5Var.b = lc5Var;
        lc5Var.setClipToPadding(false);
        fd5Var.b.setFocusable(true);
        fd5Var.b.setFocusableInTouchMode(true);
        fd5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = fd5Var.b;
        int i5 = fd5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        fd5Var.b.setKeepScreenOn(true);
        fd5Var.b.setClipChildren(false);
        fd5Var.O1 = new ImageReceiver(fd5Var.b);
        if (inputPeer != null) {
            ura uraVar = new ura(launchActivity);
            fd5Var.J1 = uraVar;
            uraVar.setGravity(17);
            uraVar.setTextColor(-1);
            uraVar.setTypeface(pl.o());
            uraVar.setTextSize(18);
            uraVar.k(qf6.L0(2131743070));
            fd5Var.b.addView(uraVar, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            mc5 mc5Var = new mc5(fd5Var, launchActivity);
            fd5Var.K1 = mc5Var;
            mc5Var.setGravity(17);
            mc5Var.setTextColor(-1);
            mc5Var.setTypeface(pl.o());
            mc5Var.setTextSize(60);
            fd5Var.b.addView(mc5Var, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            ura uraVar2 = new ura(launchActivity);
            fd5Var.L1 = uraVar2;
            uraVar2.setGravity(17);
            uraVar2.setTextColor(-1);
            uraVar2.setTypeface(pl.o());
            uraVar2.setTextSize(18);
            fd5Var.b.addView(uraVar2, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        nc5 nc5Var = new nc5(fd5Var, launchActivity);
        fd5Var.F1 = nc5Var;
        nc5Var.setClipToPadding(false);
        nc5Var.setClipChildren(false);
        vc5 vc5Var = new vc5(fd5Var);
        fd5Var.M1 = vc5Var;
        vc5Var.o = k63Var;
        vc5Var.d = (short) 350;
        vc5Var.c = (short) 350;
        vc5Var.e = (short) 350;
        vc5Var.C = false;
        nc5Var.setItemAnimator(vc5Var);
        nc5Var.setOnScrollListener(new oc5(fd5Var));
        nc5Var.setVerticalScrollBarEnabled(false);
        fd5Var.getContext();
        lg4 lg4Var = new lg4(q5 ? 6 : 2, nc5Var);
        fd5Var.N1 = lg4Var;
        nc5Var.setLayoutManager(lg4Var);
        ha5 ha5Var = new ha5(fd5Var);
        fd5Var.i1 = ha5Var;
        lg4Var.O = ha5Var;
        nc5Var.i(new ia5(fd5Var));
        lg4Var.W = false;
        fd5Var.b.addView(nc5Var, sye.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        nc5Var.setAdapter(ad5Var);
        nc5Var.setTopBottomSelectorRadius(13);
        uub.I(wtb.Vg, nc5Var);
        nc5Var.setOnItemClickListener(new cw2(fd5Var, launchActivity, me2Var, (byte) 13));
        nc5Var.setOnItemLongClickListener(new t95(fd5Var, (byte) 3));
        mc9 mc9Var = new mc9(launchActivity);
        fd5Var.b4 = mc9Var;
        fd5Var.b.addView(mc9Var, sye.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        of5 of5Var = new of5(me2Var, fd5Var.a, fd5Var);
        fd5Var.c4 = of5Var;
        mc9Var.setAdapter(of5Var);
        n95 n95Var = new n95(6, false);
        mc9Var.setLayoutManager(n95Var);
        n95Var.O = new ka5(fd5Var);
        mc9Var.setOnItemClickListener(new ac9(fd5Var) {
            public final fd5 b;

            {
                this.b = fd5Var;
            }

            @Override
            public final void c(int i6, View view) {
                byte b = r2;
                fd5 fd5Var2 = this.b;
                switch (b) {
                    case 0:
                        kd5 kd5Var = (kd5) view;
                        if (kd5Var.getVideoParticipant() == null) {
                            fd5Var2.Q0(new ne2(kd5Var.getParticipant(), false));
                            return;
                        } else {
                            fd5Var2.Q0(kd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        md5 md5Var = (md5) view;
                        if (md5Var.getParticipant() != null) {
                            fd5Var2.Q0(md5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        zd3 zd3Var = new zd3();
        zd3Var.C = false;
        zd3Var.o = k63Var;
        zd3Var.d = (short) 350;
        zd3Var.c = (short) 350;
        zd3Var.e = (short) 350;
        mc9Var.setItemAnimator(new la5(fd5Var));
        mc9Var.setOnScrollListener(new ma5(fd5Var));
        of5Var.H(mc9Var, false, false);
        mc9Var.setVisibility(8);
        na5 na5Var = new na5(fd5Var, launchActivity);
        fd5Var.k1 = na5Var;
        int u0 = wtb.u0(wtb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        fd5Var.I2 = new Matrix();
        fd5Var.H2 = new RadialGradient(0.0f, 0.0f, pl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        fd5Var.J2 = paint;
        paint.setShader(fd5Var.H2);
        el0 el0Var = new el0(9);
        fd5Var.C2 = el0Var;
        el0 el0Var2 = new el0(12);
        fd5Var.D2 = el0Var2;
        el0Var.a = pl.M(62.0f) * 0.45454547f;
        el0Var.b = pl.M(72.0f) * 0.45454547f;
        el0Var.b();
        el0Var2.a = pl.M(65.0f) * 0.45454547f;
        el0Var2.b = pl.M(75.0f) * 0.45454547f;
        el0Var2.b();
        int i6 = wtb.zh;
        el0Var.d.setColor(mo2.o(wtb.u0(i6), 38));
        el0Var2.d.setColor(mo2.o(wtb.u0(i6), 76));
        nsc nscVar = new nsc(launchActivity, 50.0f);
        fd5Var.o1 = nscVar;
        nscVar.setCheckable(true);
        nscVar.setTextSize(12);
        na5Var.a(nscVar);
        nscVar.setOnClickListener(new q95(fd5Var, (byte) 6));
        nsc nscVar2 = new nsc(launchActivity, 50.0f);
        fd5Var.n1 = nscVar2;
        nscVar2.setCheckable(true);
        nscVar2.setTextSize(12);
        nscVar2.d(false, false);
        nscVar2.setCrossOffset(-pl.O(3.5f));
        nscVar2.c(2131230929, -1, 0, 1.0f, true, qf6.L0(2131743124), false, false);
        nsc nscVar3 = new nsc(launchActivity, 50.0f);
        fd5Var.l1 = nscVar3;
        nscVar3.setCheckable(true);
        nscVar3.setTextSize(12);
        nscVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        nscVar3.addView((View) imageView, sye.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        l79 l79Var2 = new l79(2131623962, pl.M(24.0f), pl.M(24.0f), true, null);
        fd5Var.s4 = l79Var2;
        imageView.setAnimation(l79Var2);
        nscVar3.setOnClickListener(new q95(fd5Var, (byte) 9));
        na5Var.a(nscVar3);
        nsc nscVar4 = new nsc(launchActivity, 50.0f);
        fd5Var.m1 = nscVar4;
        nscVar4.setCheckable(true);
        nscVar4.setTextSize(12);
        nscVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        fd5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        fd5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        nscVar4.addView(imageView2, sye.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        nscVar4.setOnClickListener(new q95(fd5Var, (byte) 10));
        na5Var.a(nscVar4);
        na5Var.a(nscVar2);
        nsc nscVar5 = new nsc(launchActivity, 50.0f);
        fd5Var.p1 = nscVar5;
        nscVar5.setTextSize(12);
        nscVar5.c(2131230921, -1, wtb.u0(wtb.uh), 0.3f, false, qf6.L0(2131742999), false, false);
        nscVar5.setOnClickListener(new View.OnClickListener(fd5Var) {
            public final fd5 b;

            {
                this.b = fd5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                fd5 fd5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = fd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            fd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                fd5Var2.Y1[0].d(1, false);
                                if (fd5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    wb5 wb5Var = new wb5(fd5Var2, launchActivity3, z2);
                                    fd5Var2.p2 = wb5Var;
                                    wb5Var.setBottomPadding(fd5Var2.b.getPaddingBottom());
                                    fd5Var2.c.addView(fd5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            fd5Var2.G1(true, false);
                            fd5Var2.F1(false);
                            fd5Var2.P2.B();
                            fd5Var2.y0(true);
                            fd5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ab5 ab5Var = fd5Var2.P3;
                        gw3 gw3Var = ab5Var.i0;
                        if (ab5Var.h0) {
                            pl.r(gw3Var);
                        }
                        pl.f3(gw3Var, 3000L);
                        ab5Var.h0 = true;
                        me2 me2Var2 = fd5Var2.P2;
                        if (me2Var2 != null && !me2Var2.k()) {
                            fd5Var2.z1();
                            fd5.g1(launchActivity3, new s95(fd5Var2, (byte) 5), false, false);
                            return;
                        }
                        fd5Var2.dismiss();
                        return;
                }
            }
        });
        nsc nscVar6 = new nsc(launchActivity, 50.0f);
        fd5Var.q1 = nscVar6;
        nscVar6.setCheckable(true);
        nscVar6.b(true, false);
        nscVar6.setTextSize(12);
        nscVar6.c(2131231191, -1, 0, 1.0f, true, qf6.L0(2131742929), false, false);
        oa5 oa5Var = new oa5(fd5Var, launchActivity);
        fd5Var.s1 = oa5Var;
        oa5Var.setAnimation(l79Var);
        oa5Var.setScaleType(ImageView.ScaleType.CENTER);
        nsc nscVar7 = new nsc(launchActivity, 50.0f);
        fd5Var.r1 = nscVar7;
        nscVar7.setDrawBackground(false);
        nscVar7.setTextSize(12);
        nscVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        nscVar7.addView(oa5Var, sye.e(50, 50, 49));
        na5Var.a(nscVar7);
        nscVar7.setOnClickListener(new qa5(fd5Var));
        na5Var.a(nscVar6);
        na5Var.a(nscVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        fd5Var.T1 = radialProgressView;
        radialProgressView.setSize(pl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(wtb.u0(wtb.Fh));
        yb5Var.setAlpha(0.0f);
        yb5Var.getBackButton().setScaleX(0.9f);
        yb5Var.getBackButton().setScaleY(0.9f);
        yb5Var.getBackButton().setTranslationX(-pl.M(14.0f));
        yb5Var.getTitleTextView().setTranslationY(pl.M(23.0f));
        yb5Var.getSubtitleTextView().setTranslationY(pl.M(20.0f));
        yb5Var.getAdditionalSubtitleTextView().setTranslationY(pl.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, wtb.u0(i));
        fd5Var.X2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(qf6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new t95(fd5Var, (byte) 5));
        int i7 = wtb.Zg;
        uub.Q(r7Var, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var.setOnClickListener(new q95(fd5Var, (byte) 11));
        r7Var.O(wtb.u0(i), false);
        r7Var.O(wtb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, wtb.u0(i));
        fd5Var.Y2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232437);
        r7Var2.setContentDescription(qf6.L0(2131754803));
        uub.Q(r7Var2, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var2.setOnClickListener(new q95(fd5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, wtb.u0(i));
        fd5Var.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232360);
        r7Var3.setContentDescription(qf6.L0(2131754803));
        uub.Q(r7Var3, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var3.setOnClickListener(new q95(fd5Var, (byte) 0));
        ra5 ra5Var = new ra5(fd5Var, launchActivity, launchActivity);
        fd5Var.T2 = ra5Var;
        ?? view = new View(launchActivity);
        fd5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        fd5Var.V2 = paint2;
        paint2.setColor(-12761513);
        ua5 ua5Var = new ua5(fd5Var, fd5Var.getContext());
        fd5Var.U2 = ua5Var;
        uub.X(ua5Var, i, fd5Var.H0);
        ua5Var.setTextSize(1, 11.0f);
        ua5Var.setText(qf6.L0(2131743109));
        ua5Var.setMaxLines(1);
        ua5Var.setGravity(17);
        ua5Var.setTypeface(pl.o());
        ua5Var.setPadding(pl.M(8.0f), pl.M(0.0f), pl.M(8.0f), pl.M(0.0f));
        if (!fd5Var.d1()) {
            ua5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(fd5Var.getContext());
        fd5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(ra5Var, sye.l(1.0f, 0, -2));
        linearLayout.addView(ua5Var, sye.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        fd5Var.b.addView((View) view, sye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        fd5Var.b.addView(linearLayout, sye.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        fd5Var.b.addView(yb5Var, sye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        fd5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, sye.o(48, 48));
        linearLayout2.addView(r7Var2, sye.o(48, 48));
        linearLayout2.addView(r7Var, sye.o(48, 48));
        fd5Var.b.addView(linearLayout2, sye.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        fd5Var.V1 = view2;
        view2.setAlpha(0.0f);
        uub.h(wtb.V5, null, view2);
        fd5Var.b.addView(view2, sye.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            fd5Var.Y1[i8] = new va5(fd5Var, launchActivity);
            fd5Var.Y1[i8].setAdditionalTranslationY(pl.M(10.0f));
            fd5Var.Y1[i8].setTranslationZ(pl.M(5.0f));
            fd5Var.b.addView(fd5Var.Y1[i8], sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        fd5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        fd5Var.X2.h(l5Var, pl.M(48.0f));
        fd5Var.X2.setShowSubmenuByMove(false);
        int i9 = wtb.Vg;
        uub.Q(l5Var, wtb.Y(wtb.u0(i9), 6, 6), null, uub.M(i9));
        r7 r7Var4 = fd5Var.X2;
        a8 d = r7Var4.d(1, 0, null, qf6.L0(2131743036), true, true, r7Var4.n0);
        fd5Var.l3 = d;
        d.n(true, false);
        r7 r7Var5 = fd5Var.X2;
        a8 d2 = r7Var5.d(2, 0, null, qf6.L0(2131742989), true, true, r7Var5.n0);
        fd5Var.m3 = d2;
        d2.n(false, true);
        int i10 = wtb.nh;
        d.setCheckColor(i10);
        d.d(wtb.u0(i10), wtb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(wtb.u0(i10), wtb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(wtb.u0(wtb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = fd5Var.X2.f(null, qf6.L0(2131743034), 10, true, 2131232438);
        fd5Var.c3 = f;
        f.setItemHeight(56);
        a8 f2 = fd5Var.X2.f(null, qf6.L0(2131742917), 11, true, 2131232269);
        fd5Var.d3 = f2;
        f2.setItemHeight(56);
        vc6 vc6Var = new vc6(uc6.a());
        fd5Var.f3 = vc6Var;
        a8 f3 = fd5Var.X2.f(vc6Var, qf6.L0(2131744950), 14, false, 0);
        fd5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232368);
        f3.setSubtext(qf6.L0(uc6.a() ? 2131744948 : 2131744949));
        f3.getRightIcon().setBackground(wtb.e0(wtb.u0(i9), 1));
        int i11 = (qf6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = qf6.a0;
        rightIcon.setLayoutParams(sye.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(mo2.f(0.3f, wtb.u0(wtb.Xg), -16777216));
        boolean z3 = qf6.a0;
        FrameLayout.LayoutParams d3 = sye.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = qf6.a0 ? pl.M(60.0f) : 0;
                layoutParams.rightMargin = qf6.a0 ? 0 : pl.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        fd5Var.e3.getRightIcon().setContentDescription(qf6.L0(2131744923));
        fd5Var.e3.getRightIcon().setOnClickListener(new q95(fd5Var, (byte) 1));
        TextView b = fd5Var.X2.b(mo2.f(0.3f, wtb.u0(wtb.Xg), -16777216));
        fd5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = fd5Var.X2.f(fd5Var.S2, qf6.L0(oe2.W(fd5Var.O2) ? 2131743120 : 2131743019), 6, true, 2131232124);
        fd5Var.b3 = f4;
        a8 f5 = fd5Var.X2.f(fd5Var.S2, qf6.L0(2131743020), 7, false, 2131232284);
        fd5Var.i3 = f5;
        a8 e = fd5Var.X2.e(3, 2131232211, qf6.L0(2131742972));
        fd5Var.a3 = e;
        bd5 bd5Var = new bd5();
        fd5Var.S2 = bd5Var;
        a8 e2 = fd5Var.X2.e(9, 2131232360, qf6.L0(2131743071));
        fd5Var.k3 = e2;
        a8 f6 = fd5Var.X2.f(bd5Var, qf6.L0(2131742983), 5, true, 0);
        fd5Var.j3 = f6;
        bd5Var.g = f6.getImageView();
        a8 e3 = fd5Var.X2.e(12, 2131231902, qf6.L0(2131743119));
        fd5Var.o3 = e3;
        a8 e4 = fd5Var.X2.e(13, 2131230781, qf6.L0(2131743121));
        fd5Var.p3 = e4;
        a8 e5 = fd5Var.X2.e(4, 2131232095, qf6.L0(fd5Var.b1() ? 2131743014 : oe2.W(fd5Var.O2) ? 2131743116 : 2131743015));
        fd5Var.n3 = e5;
        fd5Var.X2.setPopupItemsSelectorColor(wtb.u0(wtb.Vg));
        fd5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = wtb.Yg;
        e3.d(wtb.u0(i13), wtb.u0(i13));
        e4.d(wtb.u0(i13), wtb.u0(i13));
        fd5Var.c3.d(wtb.u0(i13), wtb.u0(i13));
        fd5Var.d3.d(wtb.u0(i13), wtb.u0(i13));
        u1(fd5Var.e3, wtb.u0(i13));
        int i14 = wtb.mh;
        e5.d(wtb.u0(i14), wtb.u0(i14));
        e.d(wtb.u0(i13), wtb.u0(i13));
        f4.d(wtb.u0(i13), wtb.u0(i13));
        f5.d(wtb.u0(i13), wtb.u0(i13));
        f6.d(wtb.u0(i13), wtb.u0(i13));
        e2.d(wtb.u0(i13), wtb.u0(i13));
        if (fd5Var.P2 != null) {
            fd5Var.Y0();
        }
        if (fd5Var.b1()) {
            fd5Var.e2 = new tc5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            fd5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        fd5Var.I1(false);
        fd5Var.D1.getTitleTextView().setOnClickListener(new q95(fd5Var, (byte) 2));
        wa5 wa5Var = new wa5(fd5Var, launchActivity);
        fd5Var.a4 = wa5Var;
        xa5 xa5Var = new xa5(fd5Var);
        fd5Var.z4 = xa5Var;
        wa5Var.setClipToPadding(false);
        xa5Var.C = false;
        xa5Var.o = k63.f;
        xa5Var.d = (short) 350;
        xa5Var.c = (short) 350;
        xa5Var.e = (short) 350;
        wa5Var.setItemAnimator(xa5Var);
        wa5Var.setOnScrollListener(new ya5(fd5Var));
        wa5Var.setClipChildren(false);
        w86 w86Var = new w86();
        w86Var.i1(0);
        wa5Var.setLayoutManager(w86Var);
        ld5 ld5Var = new ld5(me2Var, fd5Var.a, fd5Var);
        fd5Var.d4 = ld5Var;
        wa5Var.setAdapter(ld5Var);
        ld5Var.F(wa5Var, false);
        wa5Var.setOnItemClickListener(new ac9(fd5Var) {
            public final fd5 b;

            {
                this.b = fd5Var;
            }

            @Override
            public final void c(int i62, View view5) {
                byte b2 = r2;
                fd5 fd5Var2 = this.b;
                switch (b2) {
                    case 0:
                        kd5 kd5Var = (kd5) view5;
                        if (kd5Var.getVideoParticipant() == null) {
                            fd5Var2.Q0(new ne2(kd5Var.getParticipant(), false));
                            return;
                        } else {
                            fd5Var2.Q0(kd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        md5 md5Var = (md5) view5;
                        if (md5Var.getParticipant() != null) {
                            fd5Var2.Q0(md5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        wa5Var.setOnItemLongClickListener(new t95(fd5Var, (byte) 0));
        wa5Var.setVisibility(8);
        wa5Var.i(new Object());
        ab5 ab5Var = new ab5(fd5Var, launchActivity, fd5Var.F1, wa5Var, fd5Var.N3, fd5Var.P2, this);
        fd5Var.P3 = ab5Var;
        ab5Var.setClipChildren(false);
        ld5Var.E(fd5Var.N3, ab5Var);
        if (fd5Var.b4 != null) {
            fd5Var.c4.G(fd5Var.N3, ab5Var);
        }
        bb5 bb5Var = new bb5(fd5Var, launchActivity);
        fd5Var.p4 = bb5Var;
        cb5 cb5Var = new cb5(fd5Var, launchActivity, fd5Var.D1, fd5Var.F1, bb5Var);
        fd5Var.h1 = cb5Var;
        cb5Var.setImagesLayerNum(Integer.MAX_VALUE);
        cb5Var.setInvalidateWithParent(true);
        bb5Var.setProfileGalleryView(cb5Var);
        eb5 eb5Var = new eb5(fd5Var, launchActivity);
        fd5Var.o4 = eb5Var;
        eb5Var.setVisibility(8);
        cb5Var.setVisibility(0);
        cb5Var.b(new fb5(fd5Var));
        gb5 gb5Var = new gb5(fd5Var, launchActivity);
        fd5Var.Q3 = gb5Var;
        fd5Var.b.addView(ab5Var);
        ab5Var.addView(wa5Var, sye.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        fd5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        fd5Var.v4 = view5;
        int[] iArr = fd5Var.y4;
        iArr[0] = fd5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, fd5Var.y4);
        fd5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        fd5Var.b.addView(view5, sye.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        fd5Var.w4 = view6;
        view6.setBackgroundColor(fd5Var.y4[0]);
        fd5Var.b.addView(view6, sye.e(-1, 0, 83));
        zd5 zd5Var = new zd5(launchActivity);
        fd5Var.R1 = zd5Var;
        zd5Var.setDelegate(new hb5(fd5Var));
        zd5Var.setClickCellDelegate(new ib5(fd5Var));
        me2 me2Var2 = fd5Var.P2;
        if (me2Var2 != null) {
            zd5Var.H0(fd5Var.j1.a, me2Var2.h(false));
        }
        fd5Var.b.addView(zd5Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xc6 xc6Var = new xc6(launchActivity);
        fd5Var.g3 = xc6Var;
        xc6Var.setOnContentHeightChanged(new s95(fd5Var, (byte) 1));
        fd5Var.b.addView(xc6Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        fd5Var.h3 = new uc6(new jb5(fd5Var));
        vn vnVar = new vn(launchActivity, false, true, true);
        fd5Var.B1 = vnVar;
        vnVar.setGravity(17);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTextColor(-1);
        vnVar.b(0.4f, 320L, k63.h);
        vnVar.setTypeface(pl.o());
        fd5Var.b.addView(fd5Var.k1);
        kb5 kb5Var = new kb5(fd5Var, launchActivity, fd5Var.A1, LaunchActivity.Q(), fd5Var.H0);
        fd5Var.w1 = kb5Var;
        kb5Var.K = true;
        kb5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(fd5Var.S1)});
        kb5Var.getEditText().setLinkTextColor(-11683585);
        kb5Var.setHint(qf6.L0(2131743566));
        kb5Var.getEditText().addTextChangedListener(new lb5(fd5Var));
        kb5Var.v();
        mb5 mb5Var = new mb5(fd5Var, launchActivity);
        fd5Var.v1 = mb5Var;
        fd5Var.b.addView(mb5Var, sye.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        fd5Var.u1 = frameLayout;
        frameLayout.addView(kb5Var, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(vnVar, sye.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        vnVar.setTranslationY(-pl.M(20.0f));
        fd5Var.b.addView((View) frameLayout, sye.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        fd5Var.y1 = imageView3;
        int i15 = wtb.i6;
        uub.R(imageView3, wtb.f0(fd5Var.Q(i15), 1, -1), null, uub.M(i15), fd5Var.H0);
        int i16 = wtb.f7;
        stb stbVar = fd5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView3, i16, stbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new q95(fd5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        fd5Var.x1 = imageView4;
        uub.R(imageView4, wtb.f0(fd5Var.Q(i15), 1, -1), null, uub.M(i15), fd5Var.H0);
        uub.s(imageView4, wtb.v6, fd5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new q95(fd5Var, (byte) 4));
        frameLayout.addView(imageView3, sye.e(48, 48, 85));
        frameLayout.addView(imageView4, sye.e(48, 48, 85));
        fd5Var.b.addView(gb5Var);
        eb5Var.addView(cb5Var, sye.c(-1.0f, -1));
        eb5Var.addView(bb5Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        fd5Var.b.addView(eb5Var, sye.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        fd5Var.y0(false);
        fd5Var.E1.f();
        if (r5) {
            fd5Var.c4.I(fd5Var.b4, false);
        }
        fd5Var.y2 = fd5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            fd5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (oe2.T(fd5Var.O2) && (chat2 = fd5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            fd5Var.b.addView(textView, sye.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            fv7 fv7Var = new fv7(launchActivity);
            fv7Var.setTextColor(-1);
            fv7Var.setSelectorColor(-9598483);
            fv7Var.setTextOffset(pl.M(10.0f));
            fv7Var.setItemCount(5);
            ?? fv7Var2 = new fv7(launchActivity);
            fv7Var2.setItemCount(5);
            fv7Var2.setTextColor(-1);
            fv7Var2.setSelectorColor(-9598483);
            fv7Var2.setTextOffset(-pl.M(10.0f));
            ?? fv7Var3 = new fv7(launchActivity);
            fv7Var3.setItemCount(5);
            fv7Var3.setTextColor(-1);
            fv7Var3.setSelectorColor(-9598483);
            fv7Var3.setTextOffset(-pl.M(34.0f));
            rb5 rb5Var = new rb5(launchActivity);
            fd5Var.I1 = rb5Var;
            rb5Var.setLines(1);
            rb5Var.setSingleLine(true);
            rb5Var.setEllipsize(TextUtils.TruncateAt.END);
            rb5Var.setGravity(17);
            rb5Var.setTextColor(-1);
            rb5Var.setTypeface(pl.o());
            rb5Var.setTextSize(1, 14.0f);
            fd5Var.b.addView(rb5Var, sye.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            rb5Var.setOnClickListener(new u95(fd5Var, fv7Var, fv7Var2, fv7Var3, chat, k5Var, inputPeer2, (byte) 0));
            tb5 tb5Var = new tb5(launchActivity2, fv7Var, fv7Var2, fv7Var3);
            fd5Var.G1 = tb5Var;
            tb5Var.setWeightSum(1.0f);
            tb5Var.setOrientation(0);
            fd5Var.b.addView(tb5Var, sye.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            tb5Var.addView(fv7Var, sye.l(0.5f, 0, 270));
            fv7Var.setMinValue(0);
            fv7Var.setMaxValue(365);
            fv7Var.setWrapSelectorWheel(false);
            fv7Var.setFormatter(new nn0(currentTimeMillis, calendar, i17, (byte) 1));
            bu buVar = new bu(this, fv7Var, (Object) fv7Var2, (Object) fv7Var3, (byte) 12);
            fv7Var.setOnValueChangedListener(buVar);
            fv7Var2.setMinValue(0);
            fv7Var2.setMaxValue(23);
            tb5Var.addView((View) fv7Var2, sye.l(0.2f, 0, 270));
            fv7Var2.setFormatter(new w95((byte) 0));
            fv7Var2.setOnValueChangedListener(buVar);
            fv7Var3.setMinValue(0);
            fv7Var3.setMaxValue(59);
            fv7Var3.setValue(0);
            fv7Var3.setFormatter(new w95((byte) 1));
            tb5Var.addView((View) fv7Var3, sye.l(0.3f, 0, 270));
            fv7Var3.setOnValueChangedListener(buVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            fv7Var.setValue(i18 != i19 ? 1 : 0);
            fv7Var3.setValue(i20);
            fv7Var2.setValue(i21);
            fd5Var = this;
            rj.g(rb5Var, textView, 0L, 604800L, 2, fv7Var, fv7Var2, fv7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        ub5 ub5Var = new ub5(fd5Var, (ViewGroup) fd5Var.getWindow().getDecorView(), fd5Var.b);
        fd5Var.R3 = ub5Var;
        ub5Var.E = new vb5(fd5Var);
        cb5Var.setPinchToZoomHelper(ub5Var);
        fd5Var.n1.setOnClickListener(new View.OnClickListener(fd5Var) {
            public final fd5 b;

            {
                this.b = fd5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                fd5 fd5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = fd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            fd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                fd5Var2.Y1[0].d(1, false);
                                if (fd5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    wb5 wb5Var = new wb5(fd5Var2, launchActivity3, z22);
                                    fd5Var2.p2 = wb5Var;
                                    wb5Var.setBottomPadding(fd5Var2.b.getPaddingBottom());
                                    fd5Var2.c.addView(fd5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            fd5Var2.G1(true, false);
                            fd5Var2.F1(false);
                            fd5Var2.P2.B();
                            fd5Var2.y0(true);
                            fd5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ab5 ab5Var2 = fd5Var2.P3;
                        gw3 gw3Var = ab5Var2.i0;
                        if (ab5Var2.h0) {
                            pl.r(gw3Var);
                        }
                        pl.f3(gw3Var, 3000L);
                        ab5Var2.h0 = true;
                        me2 me2Var22 = fd5Var2.P2;
                        if (me2Var22 != null && !me2Var22.k()) {
                            fd5Var2.z1();
                            fd5.g1(launchActivity3, new s95(fd5Var2, (byte) 5), false, false);
                            return;
                        }
                        fd5Var2.dismiss();
                        return;
                }
            }
        });
        fd5Var.E1(false);
        fd5Var.z1();
        fd5Var.F1(false);
        fd5Var.G1(false, false);
        fd5Var.p1(0.0f);
        fd5Var.H1();
        fd5Var.b.addView(new FrameLayout(launchActivity2), sye.e(-1, 200, 87));
        fd5Var.q1.setOnClickListener(new q95(fd5Var, (byte) 5));
        fd5Var.E0();
        d5f.a(fd5Var.n1);
        d5f.a(fd5Var.o1);
        d5f.a(fd5Var.l1);
        d5f.a(fd5Var.m1);
        d5f.a(fd5Var.r1);
        d5f.a(fd5Var.p1);
        d5f.a(fd5Var.q1);
        ViewGroup viewGroup2 = fd5Var.b;
        t95 t95Var = new t95(fd5Var, (byte) 1);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup2, t95Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        fd5 fd5Var;
        TLRPC.GroupCall groupCall;
        me2 me2Var;
        if (o5 == null && ow9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (me2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = me2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !me2Var.k()) {
                        if (ow9.Q0 == null && launchActivity != null) {
                            ow9 ow9Var = new ow9(launchActivity, k5Var, me2Var, ah7.s1(k5Var.a).M0(Long.valueOf(me2Var.c)));
                            ow9.Q0 = ow9Var;
                            ow9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = ah7.s1(k5Var.a).M0(Long.valueOf(me2Var.c));
                    me2Var.b(true);
                    fd5Var = new fd5(launchActivity, k5Var, me2Var, M0, null, z, str);
                    o5 = fd5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                me2 g1 = ah7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    fd5 fd5Var2 = new fd5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = fd5Var2;
                    fd5Var = fd5Var2;
                } else {
                    return;
                }
            }
            fd5Var.X1 = launchActivity2;
            pl.e3(new ho3((byte) 12));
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
                return qf6.M0(2131743138, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return qf6.M0(2131743136, null);
            } else {
                return qf6.M0(2131743135, null);
            }
        }
        return qf6.M0(2131743134, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return qf6.a0(null, null, 2131743132, str);
            }
            return qf6.M0(2131743133, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return qf6.M0(2131743131, null);
            }
            return qf6.M0(2131743130, null);
        } else {
            return qf6.M0(2131743129, null);
        }
    }

    public static String W0() {
        String[] strArr = nz3.i[(int) Math.floor(Math.random() * 8.0d)];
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
            me2 me2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && oe2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                qd qdVar = alertDialog$Builder.a;
                if (isConference) {
                    qdVar.S = qf6.M0(2131743103, null);
                    qdVar.U = qf6.M0(2131743104, null);
                } else if (oe2.W(chat)) {
                    qdVar.S = qf6.M0(2131743106, null);
                    qdVar.U = qf6.M0(2131743107, null);
                } else {
                    qdVar.S = qf6.M0(2131742996, null);
                    qdVar.U = qf6.M0(2131742997, null);
                }
                sharedInstance.getAccount();
                ji2[] ji2VarArr = new ji2[1];
                LinearLayout i = ep9.i(context, 1);
                if (!sharedInstance.isConference() || (me2Var != null && (groupCall = me2Var.b) != null && groupCall.creator)) {
                    ji2 ji2Var = new ji2(context, 1);
                    ji2VarArr[0] = ji2Var;
                    ji2Var.setBackground(wtb.L0(false));
                    if (z) {
                        ji2VarArr[0].setTextColor(wtb.w0(null, wtb.j5, false));
                    } else {
                        ji2VarArr[0].setTextColor(wtb.w0(null, wtb.Yg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ji2VarArr[0].getCheckBoxView();
                        int i2 = wtb.ih;
                        int i3 = wtb.gh;
                        int i4 = wtb.eh;
                        checkBoxSquare.s = i2;
                        checkBoxSquare.w = i3;
                        checkBoxSquare.x = i4;
                        checkBoxSquare.invalidate();
                    }
                    ji2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ji2VarArr[0].e(qf6.M0(2131743105, null), "", false, false, false);
                    } else if (oe2.W(chat)) {
                        ji2VarArr[0].e(qf6.M0(2131743108, null), "", false, false, false);
                    } else {
                        ji2VarArr[0].e(qf6.M0(2131742998, null), "", false, false, false);
                    }
                    ji2 ji2Var2 = ji2VarArr[0];
                    if (qf6.a0) {
                        M = pl.M(16.0f);
                    } else {
                        M = pl.M(8.0f);
                    }
                    if (qf6.a0) {
                        M2 = pl.M(8.0f);
                    } else {
                        M2 = pl.M(16.0f);
                    }
                    ji2Var2.setPadding(M, 0, M2, 0);
                    i.addView(ji2VarArr[0], sye.o(-1, -2));
                    ji2VarArr[0].setOnClickListener(new re(ji2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(i);
                qdVar.J = wtb.gh;
                alertDialog$Builder.j(qf6.M0(2131742999, null), new qo1(me2Var, ji2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                if (z) {
                    qdVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        qdVar.getWindow().setType(2038);
                    } else {
                        qdVar.getWindow().setType(2003);
                    }
                    qdVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    qdVar.j(wtb.w0(null, wtb.lh, false));
                }
                qdVar.show();
                if (!z) {
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.mh, null);
                    }
                    qdVar.o(wtb.w0(null, wtb.Yg, false));
                    return;
                }
                return;
            }
            l1(me2Var, false, selfId, runnable);
        }
    }

    public static void l1(me2 me2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (me2Var != null) {
            ArrayList arrayList = me2Var.f;
            ArrayList arrayList2 = me2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(j);
            if (groupCallParticipant != null) {
                me2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                me2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (u87.C1(((ne2) arrayList.get(i)).a.peer) == u87.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = me2Var.b;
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
        es7.e().k(es7.u2, new Object[0]);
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
        nc5 nc5Var = this.F1;
        int childCount = nc5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = nc5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd5.A1():void");
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            me2 me2Var = this.P2;
            if (me2Var != null && (groupCall = me2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return oe2.w(14, this.O2);
    }

    public final void B1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        me2 me2Var;
        if (this.h3 != null) {
            int i = 0;
            if (uc6.a() && (me2Var = this.P2) != null && !me2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            uc6 uc6Var = this.h3;
            if (z) {
                if (!uc6Var.d) {
                    final uc6 uc6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!uc6Var2.d) {
                        uc6Var2.d = true;
                        final oo3 d0 = DictationAsr.d0(jp3.d(context, i2, j));
                        boolean y = DictationAsr.y();
                        uc6Var2.c = y;
                        if (y) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.y()) {
                                mo3[] T = DictationAsr.T();
                                int length = T.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        mo3 mo3Var = T[i3];
                                        if (DictationAsr.z(mo3Var) && DictationAsr.G(mo3Var)) {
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
                        sb.append(d0);
                        if (uc6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        ep9.r(str, sb);
                        DictationAsr.t0((mo3) d0.b, false, new no3() {
                            @Override
                            public final void a(boolean z3) {
                                uc6 uc6Var3 = uc6.this;
                                oo3 oo3Var = d0;
                                if (!uc6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    uc6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new y96(uc6Var3, oo3Var, (byte) 4), "LiveCaptions");
                                uc6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (uc6Var.d) {
                uc6 uc6Var3 = this.h3;
                if (uc6Var3.d) {
                    uc6Var3.d = false;
                    Thread thread = uc6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        uc6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                xc6 xc6Var = this.g3;
                xc6Var.getClass();
                ArrayList arrayList = new ArrayList(xc6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    wc6 wc6Var = (wc6) obj;
                    xc6Var.a.remove(wc6Var);
                    xc6Var.removeView(wc6Var);
                }
            }
        }
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            pl.r(this.m4);
        }
        if (this.H3) {
            this.H3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.r1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void C1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd5.C1(int, boolean):void");
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            na5 na5Var = this.k1;
            na5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            na5Var.invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd5.D0():void");
    }

    public final void D1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        me2 me2Var = this.P2;
        int i = currentTime - me2Var.b.record_start_date;
        boolean z = me2Var.w;
        a8 a8Var = this.j3;
        if (z) {
            a8Var.setSubtext(pl.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
        }
    }

    @Override
    public final void E() {
        LaunchActivity launchActivity;
        me2 me2Var;
        me2 me2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        ab5 ab5Var = this.P3;
        if (ab5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ge5) arrayList2.get(i)).f();
                ab5Var.removeView((View) arrayList2.get(i));
                ((ge5) arrayList2.get(i)).e();
                ((ge5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ab5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ab5Var);
            }
        }
        uc6 uc6Var = this.h3;
        if (uc6Var.d) {
            uc6Var.d = false;
            Thread thread = uc6Var.e;
            if (thread != null) {
                thread.interrupt();
                uc6Var.e = null;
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
        ne5.k(getContext());
        me2 me2Var3 = this.P2;
        if (me2Var3 != null) {
            ArrayList arrayList3 = me2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            me2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.k2 && (launchActivity = this.X1) != null && !launchActivity.isFinishing() && (me2Var = this.P2) != null) {
            LaunchActivity launchActivity2 = this.X1;
            k5 k5Var = this.j1;
            long j = me2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (me2Var2 = sharedInstance.groupCall) != null && (groupCall = me2Var2.b) != null && groupCall.id == j) {
                N0(launchActivity2, k5Var, null, null, false, null);
            } else {
                es7.e().a(new ec5(j, launchActivity2, k5Var), es7.u2);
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
        tb5 tb5Var = this.G1;
        if ((tb5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (tb5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            sa5 sa5Var = this.k4;
            pl.r(sa5Var);
            sa5Var.run();
            me2 me2Var = this.P2;
            nc5 nc5Var = this.F1;
            if (me2Var != null && !me2Var.k()) {
                nc5Var.setVisibility(0);
            } else {
                nc5Var.setVisibility(4);
            }
            boolean W = oe2.W(this.O2);
            a8 a8Var = this.n3;
            if (W) {
                a8Var.setText(qf6.M0(2131743123, null));
            } else {
                a8Var.setText(qf6.M0(2131743030, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (k63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            k63 k63Var = k63.f;
            this.L2 = k63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * k63Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        tb5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        mc5 mc5Var = this.K1;
        mc5Var.setAlpha(f);
        mc5Var.setScaleX(interpolation);
        mc5Var.setScaleY(interpolation);
        rb5 rb5Var = this.I1;
        rb5Var.setScaleX(f3);
        rb5Var.setScaleY(f3);
        rb5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != tb5Var.getVisibility()) {
            tb5Var.setVisibility(i);
            rb5Var.setVisibility(i);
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
        nb5 nb5Var = this.u1;
        nb5Var.setAlpha(f);
        mb5 mb5Var = this.v1;
        mb5Var.setAlpha(f);
        if (nb5Var.getVisibility() != i) {
            nb5Var.setVisibility(i);
            mb5Var.setVisibility(i);
            if (i == 8) {
                kb5 kb5Var = this.w1;
                if (kb5Var.isFocused()) {
                    kb5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        nsc nscVar = this.o1;
        if (nscVar != null && nscVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            na5 na5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                nscVar.c(2131232443, -1, 0, 0.3f, true, qf6.M0(2131743072, null), false, z);
                if (!oe2.t0(this.O2) && (!oe2.N(this.O2) || !oe2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                gd5 gd5Var = (gd5) na5Var.c.get(nscVar);
                if (gd5Var != null) {
                    gd5Var.d.a(z4, z);
                    nscVar.setEnabled(z4);
                }
                nscVar.b(true, false);
                return;
            }
            gd5 gd5Var2 = (gd5) na5Var.c.get(nscVar);
            if (gd5Var2 != null) {
                gd5Var2.d.a(true, z);
                nscVar.setEnabled(true);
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
                nscVar.c(2131230919, -1, 0, 0.1f, true, qf6.M0(2131743138, null), false, z);
            } else if (z3) {
                nscVar.c(2131230927, -1, 0, 0.3f, true, qf6.M0(2131742874, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                nscVar.c(2131230922, -1, 0, 0.1f, true, qf6.M0(2131743136, null), false, z);
            } else {
                nscVar.c(2131230927, -1, 0, 0.1f, true, qf6.M0(2131742874, null), false, z);
            }
            nscVar.b(z3, z);
            T0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.P1 != i) {
                this.P1 = i;
                pl.N3(this.Q1, i);
            }
            nsc nscVar2 = this.m1;
            if (nscVar2.getVisibility() == 0) {
                nscVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                nscVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        s99 s99Var = this.z1;
        if (s99Var != null) {
            float f = this.s3.b.a * this.l5.e;
            s99Var.setAlpha(f);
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
            s99 s99Var2 = this.z1;
            if (!s99Var2.O0 && f == 1.0f) {
                s99Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        na5 na5Var = this.k1;
        if (z) {
            na5Var.setTranslationX(0.0f);
            na5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        dn0 dn0Var = this.k5;
        if (z2) {
            na5Var.setTranslationX(dn0Var.e * pl.M(94.0f));
            na5Var.setTranslationY(0.0f);
            return;
        }
        na5Var.setTranslationX(0.0f);
        na5Var.setTranslationY(dn0Var.e * pl.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        yb5 yb5Var = this.D1;
        if (yb5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    ab5 ab5Var = this.P3;
                    ab5Var.getClass();
                    if (ab5Var.x.get(u87.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long C1 = u87.C1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = ah7.s1(i4).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = ah7.s1(i4).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(mhc.k(user, true), new zdc(pl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new zdc(pl.o()), 0);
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
                String J0 = qf6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                yb5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            ura subtitleTextView = yb5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(qf6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                yb5Var.invalidate();
                float f3 = 0.0f;
                yb5Var.getSubtitleTextView().setPivotX(0.0f);
                yb5Var.getSubtitleTextView().setPivotY(yb5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = yb5Var.getSubtitleTextView().animate();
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
                pl.T3(yb5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        wa5 wa5Var = this.a4;
        if (z) {
            wa5Var.setTranslationX(0.0f);
            wa5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        dn0 dn0Var = this.k5;
        if (z2) {
            wa5Var.setTranslationX(dn0Var.e * pl.M(94.0f));
            wa5Var.setTranslationY(0.0f);
            return;
        }
        wa5Var.setTranslationX(0.0f);
        wa5Var.setTranslationY(dn0Var.e * pl.M(94.0f));
    }

    public final void I1(boolean z) {
        me2 me2Var = this.P2;
        ra5 ra5Var = this.T2;
        if (me2Var == null) {
            if (oe2.W(this.O2)) {
                ra5Var.b(qf6.M0(2131743097, null), z);
                return;
            } else {
                ra5Var.b(qf6.M0(2131742976, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(me2Var.b.title);
        yb5 yb5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(yb5Var.getTitle())) {
                me2 me2Var2 = this.P2;
                yb5 yb5Var2 = this.D1;
                if (z) {
                    yb5Var2.R(me2Var2.b.title, true, 180L, null);
                    yb5Var.getTitleTextView().setOnClickListener(new q95(this, (byte) 7));
                } else {
                    yb5Var2.setTitle(me2Var2.b.title);
                }
                ra5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(yb5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                yb5 yb5Var3 = this.D1;
                if (z) {
                    yb5Var3.R(chat2.title, true, 180L, null);
                    yb5Var.getTitleTextView().setOnClickListener(new q95(this, (byte) 8));
                } else {
                    yb5Var3.setTitle(chat2.title);
                }
                if (oe2.W(this.O2)) {
                    if (d1()) {
                        ra5Var.b(this.O2.title, z);
                    } else {
                        ra5Var.b(qf6.M0(2131743082, null), z);
                    }
                } else {
                    ra5Var.b(qf6.M0(2131742941, null), z);
                }
            } else if (this.O2 == null) {
                yb5Var.setTitle(qf6.M0(2131751780, null));
                ra5Var.b(qf6.M0(2131751780, null), z);
            }
        }
        ura titleTextView = yb5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new cd5(titleTextView));
                TextView textView = ra5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new cd5(textView), (Drawable) null);
                TextView nextTextView = ra5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new cd5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            ra5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            ra5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        n9d n9dVar = this.s3;
        float f2 = -((n9dVar.d() - this.b.getPaddingBottom()) + f + (pl.M(68.0f) * this.l5.e) + pl.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * pl.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * pl.M(94.0f)) - (pl.M(104.0f) * this.P3.c)) - pl.M(91.0f);
        }
        float T1 = pl.T1(M, f2, n9dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + T1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - pl.M(250.0f));
        xc6 xc6Var = this.g3;
        if (xc6Var != null) {
            i = xc6Var.getContentHeight();
            xc6Var.setTranslationY(T1);
        } else {
            i = 0;
        }
        float f3 = i;
        zd5 zd5Var = this.R1;
        zd5Var.setTranslationY(T1 - f3);
        zd5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void J1() {
        float f;
        y21 y21Var;
        boolean z;
        if (this.E != null) {
            int M = pl.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.r0) - pl.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.E;
            yb5 yb5Var = this.D1;
            frameLayout.setTranslationY(pl.T1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + pl.M(10.0f), yb5Var.getY() + (-this.E.getTop()) + yb5Var.getHeight(), f));
            u31 u31Var = u31.x;
            if (u31Var != null && (y21Var = u31Var.e) != null && y21Var.getParent() != null && y21Var.getParent().getParent() == this.E) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                y21Var.setTop(z);
            }
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * pl.M(64.0f)));
        }
    }

    public final void L0() {
        boolean z;
        float f = this.l5.e;
        float T1 = pl.T1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(T1);
        imageView.setScaleY(pl.T1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float T12 = pl.T1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(T12);
        imageView2.setScaleY(pl.T1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void M0() {
        ge5 ge5Var = this.K4;
        if (ge5Var != null) {
            ge5Var.a.setRoundCorners(pl.M(8.0f));
            ge5 ge5Var2 = this.K4;
            ge5Var2.h = false;
            ge5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        vf5 vf5Var = this.I4;
        if (vf5Var != null && !this.M4 && vf5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        vf5 vf5Var2 = this.I4;
        if (vf5Var2 != null) {
            vf5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        kd5 kd5Var = this.L4;
        if (kd5Var != null) {
            kd5Var.getAvatarImageView().setAlpha(1.0f);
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
            iArr[1] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.Ch, false), wtb.w0(null, wtb.qh, false));
            iArr[2] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = wtb.w0(null, wtb.Ah, false);
            iArr[1] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.ph, false), wtb.w0(null, wtb.qh, false));
            iArr[2] = wtb.w0(null, wtb.oh, false);
        } else if (i == 1) {
            iArr[0] = wtb.w0(null, wtb.xh, false);
            iArr[1] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.sh, false), wtb.w0(null, wtb.th, false));
            iArr[2] = wtb.w0(null, wtb.rh, false);
        } else if (c1(i)) {
            iArr[0] = wtb.w0(null, wtb.bi, false);
            iArr[1] = wtb.w0(null, wtb.ci, false);
            iArr[2] = wtb.w0(null, wtb.di, false);
        } else {
            int i3 = wtb.Bh;
            iArr[0] = wtb.w0(null, i3, false);
            iArr[1] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.Dh, false), wtb.w0(null, wtb.Eh, false));
            iArr[2] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = mo2.f(0.5f, wtb.w0(null, wtb.Zh, false), wtb.w0(null, wtb.bi, false));
        } else if (i == 1) {
            iArr[3] = mo2.f(0.75f, wtb.w0(null, wtb.sh, false), mo2.f(0.5f, wtb.w0(null, wtb.wh, false), wtb.w0(null, wtb.yh, false)));
        } else {
            iArr[3] = mo2.f(0.5f, wtb.w0(null, wtb.Ah, false), wtb.w0(null, wtb.zh, false));
        }
    }

    public final void Q0(ne2 ne2Var) {
        ne2 ne2Var2;
        if (ne2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ab5 ab5Var = this.P3;
            if (ab5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            nc5 nc5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    nc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                of5 of5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (ne2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        ge5 ge5Var = (ge5) arrayList3.get(i2);
                        md5 md5Var = ge5Var.c;
                        if (md5Var != null) {
                            md5Var.setRenderer(null);
                            kd5 kd5Var = ge5Var.d;
                            if (kd5Var != null) {
                                kd5Var.setRenderer(null);
                            }
                            md5 md5Var2 = ge5Var.e;
                            if (md5Var2 != null) {
                                md5Var2.setRenderer(null);
                            }
                            arrayList.add(ge5Var.x);
                            ge5Var.b(false);
                            ge5Var.animate().alpha(0.0f).setListener(new xb5(this, ge5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    of5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        ge5 ge5Var2 = (ge5) arrayList3.get(i3);
                        if (ge5Var2.e != null && ((ne2Var2 = ge5Var2.x) == null || !ne2Var2.equals(ne2Var))) {
                            arrayList.add(ge5Var2.x);
                            ge5Var2.b(false);
                            kd5 kd5Var2 = ge5Var2.d;
                            if (kd5Var2 != null) {
                                kd5Var2.setRenderer(null);
                            }
                            md5 md5Var3 = ge5Var2.c;
                            if (md5Var3 != null) {
                                md5Var3.setRenderer(null);
                            }
                            ge5Var2.animate().alpha(0.0f).setListener(new xb5(this, ge5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    of5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        pl.e3(new ji4(this, arrayList, (byte) 20));
                    }
                }
                ViewTreeObserver viewTreeObserver = nc5Var.getViewTreeObserver();
                iq1 iq1Var = new iq1(this, ne2Var, !ab5Var.b);
                this.e4 = iq1Var;
                viewTreeObserver.addOnPreDrawListener(iq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                nc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (ne2Var != null) {
                wa5 wa5Var = this.a4;
                if (wa5Var.getVisibility() != 0) {
                    wa5Var.setVisibility(0);
                    ld5 ld5Var = this.d4;
                    ld5Var.G(wa5Var, false);
                    this.h2 = true;
                    if (!ab5Var.b) {
                        ArrayList arrayList4 = ld5Var.e;
                        w86 w86Var = (w86) wa5Var.getLayoutManager();
                        if (w86Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((ne2) arrayList4.get(i)).equals(ne2Var)) {
                                    w86Var.g1(i, pl.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = nc5Var.getViewTreeObserver();
                    z zVar = new z(this, ne2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                ab5Var.h(ne2Var);
                pl.X3(wa5Var);
            } else if (nc5Var.getVisibility() != 0) {
                nc5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = nc5Var.getViewTreeObserver();
                cc5 cc5Var = new cc5(this, (byte) 0);
                this.e4 = cc5Var;
                viewTreeObserver3.addOnPreDrawListener(cc5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = nc5Var.getViewTreeObserver();
                cc5 cc5Var2 = new cc5(this, (byte) 1);
                this.e4 = cc5Var2;
                viewTreeObserver4.addOnPreDrawListener(cc5Var2);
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
        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !oe2.t0(M0)) {
            TLRPC.ChatFull N0 = ah7.s1(i2).N0(U0());
            String K = oe2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = x07.o(ah7.s1(i2).P2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = ah7.l1(this.O2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new xj1(this, N0, z, (byte) 4));
                return;
            }
            j1(null, str, true, z);
        } else if (this.P2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                me2 me2Var = this.P2;
                exportgroupcallinvite.call = me2Var.h(me2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new z95(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ab5 ab5Var = this.P3;
            if (ab5Var.b) {
                return ab5Var.getUndoView();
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
            me2 me2Var = this.P2;
            if (me2Var == null) {
                me2 me2Var2 = sharedInstance.groupCall;
                this.P2 = me2Var2;
                this.d4.c = me2Var2;
                this.P3.setGroupCall(me2Var2);
                me2Var = this.P2;
                this.c4.c = me2Var;
            }
            zd5 zd5Var = this.R1;
            if (zd5Var != null) {
                zd5Var.H0(this.j1.a, me2Var.h(false));
            }
            this.D1.setTitleRightMargin(pl.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            mc5 mc5Var = this.K1;
            if (mc5Var != null && mc5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, wtb.w0(null, wtb.uh, false), 0.3f, false, qf6.M0(2131742999, null), false, true);
                F1(true);
                if (oe2.W(this.O2)) {
                    i = 2131743116;
                } else {
                    i = 2131743015;
                }
                this.n3.setText(qf6.M0(i, null));
                nc5 nc5Var = this.F1;
                nc5Var.setVisibility(0);
                r7 r7Var = this.Y2;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nc5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nc5Var, View.TRANSLATION_Y, pl.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(mc5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mc5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(mc5Var, property, 0.0f);
                ura uraVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(uraVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(uraVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(uraVar, property, 0.0f);
                ura uraVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(uraVar2, property2, 0.0f), ObjectAnimator.ofFloat(uraVar2, property3, 0.0f), ObjectAnimator.ofFloat(uraVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(k63.g);
                animatorSet.addListener(new dc5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = ah7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                qd[] qdVarArr = {new qd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                me2 me2Var = this.P2;
                invitetogroupcall.call = me2Var.h(me2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new ea5(this, j, qdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    pl.f3(new fa5(this, qdVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        float f;
        int M = pl.M(74.0f);
        float f2 = this.o2 - M;
        if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - pl.M(14.0f)));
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
        me2 me2Var = this.P2;
        if (me2Var != null && me2Var.b.rtmp_stream) {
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
        ne2 ne2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = es7.v2;
        nc5 nc5Var = this.F1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            me2 me2Var = this.P2;
            if (me2Var != null && me2Var.b.id == l.longValue()) {
                me2 me2Var2 = this.P2;
                if (me2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.i2 > 0L ? 1 : (this.i2 == 0L ? 0 : -1));
                k5 k5Var = this.j1;
                if (i9 == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !me2Var2.k())) {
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
                        ve4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    pl.f3(new s95(this, (byte) 3), 3000L);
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
                int childCount = nc5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = nc5Var.getChildAt(i10);
                    if (childAt instanceof vf5) {
                        ((vf5) childAt).a(true, false);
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
                                ArrayList arrayList = ah7.s1(k5Var.a).y;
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
                            if (vh3.D(longValue)) {
                                TLRPC.User X1 = ah7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || mhc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = ah7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !oe2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == es7.x2) {
            ab5 ab5Var = this.P3;
            if (ab5Var.b && this.P2 != null) {
                boolean c = ab5Var.c();
                me2 me2Var3 = this.P2;
                if (me2Var3 != null && ab5Var.b && (ne2Var = ab5Var.e) != null && me2Var3.d.f(u87.C1(ne2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    ne2 ne2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        ne2 ne2Var3 = (ne2) arrayList2.get(i8);
                        if (this.P2.P.g(u87.C1(ne2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = ne2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ab5Var.d != u87.C1(groupCallParticipant3.peer)) {
                                ne2Var2 = ne2Var3;
                            }
                        }
                        i8++;
                    }
                    if (ne2Var2 != null) {
                        Q0(ne2Var2);
                    }
                }
            }
            ab5Var.setVisibleParticipant(true);
            H1();
        } else if (i == es7.Q4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == es7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (oe2.W(this.O2)) {
                        M0 = qf6.M0(2131743087, null);
                    } else {
                        M0 = qf6.M0(2131742954, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = a10.k(new StringBuilder(qf6.M0(2131751062, null)), "\n", str);
                } else if (oe2.W(this.O2)) {
                    M0 = qf6.M0(2131743113, null);
                } else {
                    M0 = qf6.M0(2131743005, null);
                }
                AlertDialog$Builder K = rj.K(getContext(), qf6.M0(2131742941, null), M0);
                K.i(new y95(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        } else if (i == es7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == es7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = u87.C1(this.q2);
            me2 me2Var4 = this.P2;
            if (me2Var4 != null && chatFull.id == (-C1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) me2Var4.d.f(C1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                pl.X3(nc5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt2 = this.q4.getChildAt(i8);
                        if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            a8 a8Var = (a8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743141;
                            } else {
                                i5 = 2131743051;
                            }
                            String M03 = qf6.M0(i5, null);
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
        } else if (i == es7.u1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == es7.A2) {
            int childCount2 = nc5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                pd9 H = nc5Var.H(nc5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof vf5) {
                        vf5 vf5Var = (vf5) view;
                        if (vf5Var.getParticipant() != null) {
                            vf5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == es7.E0) {
            Long l3 = (Long) objArr[0];
            long C12 = u87.C1(this.q2);
            if (this.P2 != null && C12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                pl.X3(nc5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt3 = this.q4.getChildAt(i8);
                        if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            a8 a8Var2 = (a8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743142;
                            } else {
                                i3 = 2131743052;
                            }
                            String M04 = qf6.M0(i3, null);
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
        } else if (i == es7.j0) {
            y0(true);
            pl.X3(nc5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = ah7.u5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            pl.X3(nc5Var);
        } else if (i == es7.y2) {
            wb5 wb5Var = this.p2;
            if (wb5Var != null) {
                wb5Var.a(true, true);
            }
            z1();
        } else if (i == es7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            tc5 tc5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            tc5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        nh5 nh5Var = this.u3;
        if (nh5Var != null) {
            nh5Var.dismiss();
        }
        this.h2 = true;
        es7.e().k(es7.E2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        es7.f(i).n(this, es7.M0);
        es7.f(i2).n(this, es7.v2);
        es7.f(i2).n(this, es7.T);
        es7.f(i2).n(this, es7.u1);
        es7.f(i2).n(this, es7.A2);
        es7.f(i2).n(this, es7.E0);
        es7.f(i2).n(this, es7.j0);
        es7.f(i2).n(this, 2);
        es7.f(i2).n(this, es7.y2);
        es7.f(i2).n(this, es7.x2);
        es7.f(i2).n(this, es7.T3);
        es7.e().n(this, es7.Q4);
        es7.e().n(this, es7.C2);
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

    public final void e1(LaunchActivity launchActivity, me2 me2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final le2 le2Var;
        if (view instanceof md5) {
            Q0(((md5) view).getParticipant());
        } else if (view instanceof vf5) {
            v1((vf5) view);
        } else {
            boolean z2 = view instanceof nd5;
            Collection collection = null;
            ad5 ad5Var = this.E1;
            if (z2) {
                nd5 nd5Var = (nd5) view;
                if (nd5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - ad5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - ad5Var.n);
                        } else {
                            int i3 = i - ad5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - ad5Var.s);
                            } else {
                                int i4 = i - ad5Var.f;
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
                                if (z && (le2Var = (le2) this.P2.k.get(l)) != null) {
                                    dy5 I = dy5.I(this.c, this.H0, nd5Var);
                                    I.l(2131232137, qf6.M0(2131749206, null), new Runnable(this) {
                                        public final fd5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            le2 le2Var2 = le2Var;
                                            final fd5 fd5Var = this.b;
                                            fd5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = le2Var2.a;
                                                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            fd5 fd5Var2 = fd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        fd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        fd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    me2 me2Var2 = fd5Var.P2;
                                                    if (me2Var2 != null) {
                                                        le2Var2.b = false;
                                                        me2Var2.k.put(l2, le2Var2);
                                                        fd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = le2Var2.a;
                                                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            fd5 fd5Var2 = fd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        fd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        fd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(le2Var2.a));
                                                    ah7.s1(fd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    me2 me2Var3 = fd5Var.P2;
                                                    if (me2Var3 != null) {
                                                        me2Var3.j.remove(l2);
                                                        fd5Var.P2.n.remove(l2);
                                                        fd5Var.P2.k.remove(l2);
                                                        fd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, le2Var.a());
                                    I.b(2131232336, qf6.M0(2131749217, null), new Runnable(this) {
                                        public final fd5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            le2 le2Var2 = le2Var;
                                            final fd5 fd5Var = this.b;
                                            fd5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = le2Var2.a;
                                                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            fd5 fd5Var2 = fd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        fd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        fd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    me2 me2Var2 = fd5Var.P2;
                                                    if (me2Var2 != null) {
                                                        le2Var2.b = false;
                                                        me2Var2.k.put(l2, le2Var2);
                                                        fd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = le2Var2.a;
                                                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            fd5 fd5Var2 = fd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        fd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        fd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(le2Var2.a));
                                                    ah7.s1(fd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    me2 me2Var3 = fd5Var.P2;
                                                    if (me2Var3 != null) {
                                                        me2Var3.j.remove(l2);
                                                        fd5Var.P2.n.remove(l2);
                                                        fd5Var.P2.k.remove(l2);
                                                        fd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(wtb.c0(pl.M(8.0f), pl.M(8.0f), this.s2.getColor()));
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
                    bundle.putLong("user_id", nd5Var.getUser().id);
                    if (nd5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == ad5Var.x) {
                if (oe2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && oe2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = ah7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    me2 me2Var2 = this.P2;
                    nh5 nh5Var = new nh5(context, i5, chat2, N0, me2Var2.d, me2Var2.n);
                    this.u3 = nh5Var;
                    nh5Var.setOnDismissListener(new y95(this, (byte) 3));
                    nh5 nh5Var2 = this.u3;
                    nh5Var2.W1 = new ja5(this);
                    nh5Var2.show();
                }
            } else if (i == ad5Var.y) {
                me2 me2Var3 = this.P2;
                if (me2Var3 != null && me2Var3.b != null) {
                    thc thcVar = new thc(launchActivity, this.a, new w73());
                    me2 me2Var4 = this.P2;
                    if (me2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(me2Var4.e).map(new x00((byte) 8)).collect(Collectors.toSet());
                    }
                    thcVar.o2.addAll(collection);
                    thcVar.a1(false, true);
                    thcVar.n2 = new s95(this, (byte) 9);
                    thcVar.a1(false, true);
                    thcVar.p2 = new hg2(this, me2Var, (byte) 25);
                    thcVar.show();
                }
            } else if (i == ad5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        es7.e().k(es7.E2, new Object[0]);
        ne5.k(getContext());
        return false;
    }

    public final void f1(ly0 ly0Var, qd qdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.m2) {
            e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof cw1) {
                boolean ea = ((cw1) eVar).ea();
                this.m2 = true;
                this.n2 = true;
                tg tgVar = new tg(ly0Var, editTextBoldCursor, z, qdVar, (byte) 19);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                pl.f3(tgVar, j);
                return;
            }
            this.m2 = true;
            this.n2 = true;
            if (ly0Var != null) {
                ly0Var.r0(true);
            } else if (qdVar != null) {
                qdVar.k(true);
            }
            if (z) {
                pl.f3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ge5) arrayList.get(i)).j(false);
        }
        lc5 lc5Var = this.A1;
        e2d e2dVar = lc5Var.w;
        if (e2dVar != null) {
            e2dVar.b(false);
        }
        lc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        wa5 wa5Var = this.a4;
        if (wa5Var.getVisibility() == 0) {
            this.d4.G(wa5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ge5) arrayList.get(i)).j(true);
        }
        lc5 lc5Var = this.A1;
        e2d e2dVar = lc5Var.w;
        if (e2dVar != null) {
            e2dVar.b(true);
        }
        lc5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void k1() {
        me2 me2Var = this.P2;
        if (me2Var != null && me2Var.b != null) {
            qd qdVar = new qd(3, null, getContext());
            qdVar.q(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.P2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new wrc(this, qdVar, exportgroupcallinvite, (byte) 1));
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
            ve4.g(e, true);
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
                M0 = ah7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = ah7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                    this.X1.t0(new cw1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.X1.N0(this.a);
                    e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                    if ((eVar instanceof cw1) && ((cw1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.X1.t0(new cw1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    C1(2, true);
                } else if (i == 9) {
                    ur5 ur5Var = this.W3;
                    if (ur5Var == null || !ur5Var.g()) {
                        TLRPC.User f = ygc.h(k5Var.a).f();
                        ur5 ur5Var2 = new ur5(0, true, true);
                        this.W3 = ur5Var2;
                        ur5Var2.I = true;
                        ur5Var2.S = true;
                        ur5Var2.H = true;
                        ur5Var2.K = true;
                        ur5Var2.T = true;
                        ur5Var2.a = this.X1.N().getLastFragment();
                        ur5 ur5Var3 = this.W3;
                        pc5 pc5Var = new pc5(this, j);
                        this.X3 = pc5Var;
                        ur5Var3.b = pc5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        ur5Var3.n(z, new s95(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = rj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = qf6.M0(2131743403, null);
                    } else {
                        M02 = qf6.M0(2131751416, null);
                    }
                    String str7 = M02;
                    final qd qdVar = alertDialog$Builder.a;
                    qdVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131743031;
                    } else {
                        i15 = 2131751419;
                    }
                    qdVar.U = qf6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (ah7.s1(i20).N0(j2) == null) {
                            ah7.s1(i20).e3(ConnectionsManager.generateClassGuid(), j2, true);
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
                        M03 = qf6.M0(2131743403, null);
                    } else {
                        M03 = qf6.M0(2131751416, null);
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
                    ei eiVar = new ei(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r23] = eiVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(wtb.w0(null, wtb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (qf6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, sye.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (qf6.a0) {
                        i18 = pl.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = pl.M(8.0f);
                    if (qf6.a0) {
                        M = 0;
                    } else {
                        M = pl.M(24.0f);
                    }
                    editText2.setPadding(i18, M2, M, pl.M(8.0f));
                    editText2.addTextChangedListener(new fi(i16, numberTextView));
                    pl.V3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final tf tfVar = new tf(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(qf6.M0(2131745658, null), tfVar);
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    qdVar.O = new ef(editText2, (byte) 1);
                    frameLayout3.addView(editText2, sye.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    pl.G3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                qd qdVar2 = qdVar;
                                if (qdVar2.isShowing()) {
                                    tfVar.n(qdVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    qdVar.j(wtb.w0(null, wtb.lh, false));
                    qdVar.show();
                    qdVar.o(wtb.w0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = rj.a;
                    if (vh3.D(j)) {
                        TLRPC.User X1 = ah7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = ah7.s1(i22).M0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131743050;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131743049;
                    }
                    String M04 = qf6.M0(i10, r15);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M04;
                    LinearLayout i23 = ep9.i(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i24 = wtb.Yg;
                    uub.X(editText3, i24, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (qf6.a0) {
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
                        i13 = 2131743048;
                    }
                    editText3.setHint(qf6.M0(i13, str5));
                    editText3.setBackground(wtb.T(context2));
                    editText3.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        uub.X(editText, i24, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (qf6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(qf6.M0(2131748775, null));
                        editText.setBackground(wtb.T(context2));
                        editText.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                    } else {
                        editText = null;
                    }
                    pl.G3(editText3);
                    i23.addView(editText3, sye.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        i23.addView(editText, sye.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(i23);
                    EditText editText4 = editText;
                    of ofVar = new of(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(qf6.M0(2131745658, null), ofVar);
                    alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                    qdVar2.O = new pf(editText3, editText4, (byte) 0);
                    qdVar2.j(wtb.w0(null, wtb.lh, false));
                    qdVar2.show();
                    qdVar2.o(wtb.w0(null, i24, false));
                    qf qfVar = new qf(qdVar2, ofVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(qfVar);
                    } else {
                        editText3.setOnEditorActionListener(qfVar);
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
                    sharedInstance.setParticipantVolume(groupCallParticipant, oe2.H(groupCallParticipant));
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
                int i25 = wtb.gh;
                qd qdVar3 = alertDialog$Builder3.a;
                qdVar3.J = i25;
                TextView textView2 = new TextView(getContext());
                int i26 = wtb.Yg;
                uub.X(textView2, i26, null);
                textView2.setTextSize(1, 16.0f);
                if (qf6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                pc0 pc0Var = new pc0((stb) null);
                pc0Var.s(pl.M(12.0f));
                bf0 bf0Var = new bf0(getContext());
                bf0Var.setRoundRadius(pl.M(20.0f));
                if (qf6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(bf0Var, sye.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                pc0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    bf0Var.g(user, pc0Var);
                    str = mhc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    bf0Var.g(chat, pc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                zt2.t(textView3, i26, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (qf6.a0) {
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
                        textView3.setText(qf6.M0(2131743056, null));
                        ep9.q(null, null, 2131743057, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(qf6.M0(2131742980, null));
                        if (oe2.W(this.O2)) {
                            ep9.q(null, null, 2131743099, new Object[]{str, str2}, textView2);
                        } else {
                            ep9.q(null, null, 2131742981, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(qf6.M0(2131743037, null));
                    ep9.q(null, null, 2131743038, new Object[]{str, str2}, textView2);
                }
                boolean z3 = qf6.a0;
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
                frameLayout4.addView(textView3, sye.d(-1, -2.0f, i27, f2, 11.0f, i28, 0.0f));
                if (qf6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, sye.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(qf6.M0(2131742946, null), new y54(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(qf6.M0(2131743039, null), new ot0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(qf6.M0(2131752562, r12), r12);
                qdVar3.j(wtb.w0(r12, wtb.lh, false));
                qdVar3.show();
                if (i == 2 && (textView = (TextView) qdVar3.c(-1)) != null) {
                    uub.X(textView, wtb.mh, r12);
                }
            }
        }
    }

    public final void n1(boolean r18, defpackage.vf5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd5.n1(boolean, vf5):void");
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.w1.setText("");
        me2 me2Var = this.P2;
        if (me2Var != null && me2Var.b != null && (h = me2Var.h(me2Var.a)) != null) {
            me2 me2Var2 = this.P2;
            long j2 = me2Var2.b.id;
            TLRPC.Peer peer = me2Var2.J;
            if (peer != null) {
                j = vh3.n(peer);
            } else {
                j = ygc.h(this.a).n;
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
        nc5 nc5Var = this.F1;
        if (nc5Var.getVisibility() == 0) {
            pl.X3(nc5Var);
        }
        wa5 wa5Var = this.a4;
        if (wa5Var.getVisibility() == 0) {
            pl.X3(wa5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ge5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        wb5 wb5Var = this.p2;
        if (wb5Var != null) {
            wb5Var.a(false, false);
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
            ((ge5) arrayList.get(i)).j(true);
        }
        wb5 wb5Var = this.p2;
        if (wb5Var != null && VoIPService.getSharedInstance() != null) {
            wb5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        ab5 ab5Var = this.P3;
        if (ab5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = ab5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = wtb.ah;
        int w0 = wtb.w0(null, i3, false);
        int i4 = wtb.Xg;
        int S0 = pl.S0(f, 1.0f, w0, wtb.w0(null, i4, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = pl.S0(max, 1.0f, wtb.w0(null, i3, false), wtb.w0(null, i4, false));
        int S02 = pl.S0(f, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, wtb.kh, false));
        tc5 tc5Var = this.e2;
        if (tc5Var != null) {
            tc5Var.j = S02;
            tb tbVar = tc5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        nc5 nc5Var = this.F1;
        nc5Var.setGlowColor(S02);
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
        int S03 = pl.S0(f, 1.0f, wtb.w0(null, wtb.uh, false), wtb.w0(null, wtb.vh, false));
        this.p1.a(S03, S03);
        int S04 = pl.S0(f, 1.0f, wtb.w0(null, wtb.ch, false), wtb.w0(null, wtb.fh, false));
        int S05 = pl.S0(f, 1.0f, wtb.w0(null, wtb.dh, false), wtb.w0(null, wtb.ih, false));
        int v0 = wtb.v0(wtb.Fi, this.H0);
        int childCount = nc5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = nc5Var.getChildAt(i6);
            if (childAt instanceof pf5) {
                pf5 pf5Var = (pf5) childAt;
                if (b1()) {
                    pf5Var.a(v0, v0);
                } else {
                    pf5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof vf5;
                yb5 yb5Var = this.D1;
                if (z) {
                    vf5 vf5Var = (vf5) childAt;
                    if (yb5Var.getTag() != null) {
                        i2 = wtb.ih;
                    } else {
                        i2 = wtb.dh;
                    }
                    vf5Var.f(i2, S05);
                } else if (childAt instanceof nd5) {
                    nd5 nd5Var = (nd5) childAt;
                    if (yb5Var.getTag() != null) {
                        i = wtb.ih;
                    } else {
                        i = wtb.dh;
                    }
                    nd5Var.a(i, S05);
                }
            }
        }
        this.b.invalidate();
        nc5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        me2 me2Var = this.P2;
        togglegroupcallsettings.call = me2Var.h(me2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        vq3 vq3Var = Utilities.d;
        Objects.requireNonNull(vq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new gg2(vq3Var, (byte) 0), new ba5(this, (byte) 0));
    }

    public final void r1(float f) {
        nc5 nc5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        pd9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        me2 me2Var = this.P2;
        if (me2Var != null && (nc5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(u87.C1(this.q2))) != null) {
            ab5 ab5Var = this.P3;
            if (!ab5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = nc5Var.L(indexOf + this.E1.d)) != null) {
                    View view = L.a;
                    if (view instanceof vf5) {
                        ((vf5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    wa5 wa5Var = this.a4;
                    if (i >= wa5Var.getChildCount()) {
                        break;
                    }
                    kd5 kd5Var = (kd5) wa5Var.getChildAt(i);
                    if (u87.C1(kd5Var.getParticipant().peer) == u87.C1(groupCallParticipant.peer)) {
                        kd5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            ab5Var.i(groupCallParticipant, f * 15.0f);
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
        nc5 nc5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) nc5Var.getLayoutParams()).topMargin));
        float M2 = f - pl.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        ab5 ab5Var = this.P3;
        ua5 ua5Var = this.U2;
        ra5 ra5Var = this.T2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.r0) / (a.getCurrentActionBarHeight() + ((M - this.r0) - pl.M(14.0f))));
            if (pl.Q1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (pl.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float v = dq1.v(min, 0.1f, 1.2f, 1.0f);
            ra5Var.setScaleX(Math.max(0.9f, v));
            ra5Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            ra5Var.setAlpha((1.0f - ab5Var.c) * Math.max(0.0f, f3));
            ua5Var.setScaleX(Math.max(0.9f, v));
            ua5Var.setScaleY(Math.max(0.9f, v));
            ua5Var.setAlpha((1.0f - ab5Var.c) * Math.max(0.0f, f3));
        } else {
            ra5Var.setScaleX(1.0f);
            ra5Var.setScaleY(1.0f);
            ra5Var.setAlpha(1.0f - ab5Var.c);
            ua5Var.setScaleX(1.0f);
            ua5Var.setScaleY(1.0f);
            ua5Var.setAlpha(1.0f - ab5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(44.0f)) - f4));
        tb5 tb5Var = this.G1;
        if (tb5Var != null) {
            tb5Var.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            hk5 hk5Var = new hk5(8, null, getContext(), true);
            this.b2 = hk5Var;
            hk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, sye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = oe2.W(this.O2);
            hk5 hk5Var2 = this.b2;
            if (W) {
                hk5Var2.setText(qf6.M0(2131743100, null));
            } else {
                hk5Var2.setText(qf6.M0(2131742982, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-pl.m);
        this.b2.c(view);
    }

    public final void x1() {
        me2 me2Var = this.P2;
        if (me2Var != null && me2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            me2 me2Var2 = this.P2;
            togglegroupcallsettings.call = me2Var2.h(me2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
            vq3 vq3Var = Utilities.d;
            Objects.requireNonNull(vq3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new gg2(vq3Var, (byte) 0), new ba5(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd5.y0(boolean):void");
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
        me2 me2Var = this.P2;
        nsc nscVar = this.q1;
        nsc nscVar2 = this.m1;
        nsc nscVar3 = this.o1;
        nsc nscVar4 = this.l1;
        nsc nscVar5 = this.n1;
        nsc nscVar6 = this.p1;
        nsc nscVar7 = this.r1;
        boolean z11 = true;
        na5 na5Var = this.k1;
        boolean z12 = false;
        if (me2Var != null && !me2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(u87.C1(this.q2));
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
            na5Var.c(nscVar7, true, z);
            na5Var.c(nscVar6, true, z);
            na5Var.c(nscVar5, z8, z);
            na5Var.c(nscVar4, z12, z);
            na5Var.c(nscVar3, z7, z);
            na5Var.c(nscVar2, z9, z);
            na5Var.c(nscVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        na5Var.c(nscVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        na5Var.c(nscVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        na5Var.c(nscVar3, z11, z);
        na5Var.c(nscVar5, false, z);
        na5Var.c(nscVar4, false, z);
        na5Var.c(nscVar2, false, z);
        na5Var.c(nscVar, false, z);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(md5 md5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (md5Var.getRenderer() == null) {
                    md5Var.setRenderer(ge5.c(this.N3, this.P3, md5Var, null, null, md5Var.getParticipant(), this.P2, this));
                }
            } else if (md5Var.getRenderer() != null) {
                md5Var.getRenderer().setPrimaryView(null);
                md5Var.setRenderer(null);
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
        me2 me2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        me2 me2Var2 = this.P2;
        r7 r7Var = this.X2;
        r7 r7Var2 = this.Z2;
        if (me2Var2 == null || me2Var2.k()) {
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
        TLRPC.Chat M02 = ah7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M02 != null) {
            this.O2 = M02;
        }
        boolean y = oe2.y(3, this.O2);
        a8 a8Var = this.a3;
        if (!y && (((oe2.T(this.O2) && ((chat2 = this.O2) == null || !chat2.megagroup)) || (!oe2.t0(this.O2) && !oe2.y(3, this.O2))) && (!oe2.T(this.O2) || (chat = this.O2) == null || chat.megagroup || !oe2.t0(chat)))) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
        me2 me2Var3 = this.P2;
        a8 a8Var2 = this.p3;
        a8 a8Var3 = this.o3;
        if (me2Var3 != null && (groupCall2 = me2Var3.b) != null && groupCall2.can_change_messages_enabled) {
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(u87.C1(this.q2));
        me2 me2Var4 = this.P2;
        a8 a8Var4 = this.d3;
        if (me2Var4 != null && !me2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(0);
        } else {
            a8Var4.setVisibility(8);
        }
        if (mka.D0) {
            i = 2131232269;
        } else {
            i = 2131232268;
        }
        a8Var4.setIcon(i);
        if (mka.D0) {
            i2 = 2131742915;
        } else {
            i2 = 2131742916;
        }
        a8Var4.setSubtext(qf6.M0(i2, null));
        me2 me2Var5 = this.P2;
        if (me2Var5 != null && !me2Var5.k() && DictationAsr.K()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.e3;
        a8Var5.setVisibility(i3);
        boolean a = uc6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744948;
        } else {
            i4 = 2131744949;
        }
        a8Var5.setSubtext(qf6.M0(i4, null));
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
            bd5 bd5Var = this.S2;
            bd5Var.f = z4;
            bd5Var.d = 1.0f;
            bd5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            s95 s95Var = this.t3;
            if (z5) {
                if (s95Var == null) {
                    s95 s95Var2 = new s95(this, (byte) 6);
                    this.t3 = s95Var2;
                    pl.f3(s95Var2, 1000L);
                }
                a8Var8.setText(qf6.M0(2131742958, null));
            } else {
                if (s95Var != null) {
                    pl.r(s95Var);
                    this.t3 = null;
                }
                a8Var8.setText(qf6.M0(2131742983, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.j(qf6.M0(2131743069, null), 2131232361, null);
            } else {
                a8Var9.j(qf6.M0(2131743071, null), 2131232360, null);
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
                    a8Var9.j(qf6.M0(2131743069, null), 2131232361, null);
                    a8Var9.setContentDescription(qf6.M0(2131743069, null));
                } else {
                    a8Var9.j(qf6.M0(2131743071, null), 2131232360, null);
                    a8Var9.setContentDescription(qf6.M0(2131743071, null));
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
        if (b1() && ((me2Var = this.P2) == null || (groupCall = me2Var.b) == null || !groupCall.creator)) {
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
            long C1 = u87.C1(this.q2);
            boolean D = vh3.D(C1);
            int i7 = k5Var.a;
            if (D) {
                M0 = ah7.s1(i7).X1(Long.valueOf(C1));
            } else {
                M0 = ah7.s1(i7).M0(Long.valueOf(-C1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 != null && !oe2.W(chat3) && d1() && a8Var.getVisibility() == 8) {
            r7Var.setVisibility(8);
        } else {
            r7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != pl.M(96.0f)) {
            layoutParams.rightMargin = pl.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(pl.M(48.0f) << 1);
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
