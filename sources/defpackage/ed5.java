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
public final class ed5 extends ky0 implements as7, VoIPService.StateListener, ta4 {
    public static ed5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final kc5 A1;
    public final l79 A2;
    public float A3;
    public boolean A4;
    public final un B1;
    public boolean B2;
    public dd5 B3;
    public boolean B4;
    public final sa5 C1;
    public final dl0 C2;
    public dd5 C3;
    public RenderNode C4;
    public final xb5 D1;
    public final dl0 D2;
    public long D3;
    public float D4;
    public final zc5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final mc5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final sb5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final nb5 H4;
    public final qb5 I1;
    public final Matrix I2;
    public int I3;
    public uf5 I4;
    public final ura J1;
    public final Paint J2;
    public float J3;
    public ld5 J4;
    public final lc5 K1;
    public float K2;
    public int K3;
    public fe5 K4;
    public final ura L1;
    public float L2;
    public boolean L3;
    public jd5 L4;
    public final uc5 M1;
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
    public le2 P2;
    public final za5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final fb5 Q3;
    public hc5 Q4;
    public final yd5 R1;
    public final String R2;
    public final tb5 R3;
    public int R4;
    public final int S1;
    public final ad5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final qa5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final ta5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public tr5 W3;
    public int W4;
    public LaunchActivity X1;
    public final r7 X2;
    public oc5 X3;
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
    public final va5 a4;
    public int a5;
    public gk5 b2;
    public final a8 b3;
    public final mc9 b4;
    public int b5;
    public gk5 c2;
    public final a8 c3;
    public final nf5 c4;
    public int c5;
    public int d2;
    public final a8 d3;
    public final kd5 d4;
    public int d5;
    public sc5 e2;
    public final a8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final uc6 f3;
    public final gf1 f4;
    public int f5;
    public ec5 g2;
    public final wc6 g3;
    public boolean g4;
    public int g5;
    public final bb5 h1;
    public boolean h2;
    public final tc6 h3;
    public final ArrayList h4;
    public final ic5 h5;
    public final ga5 i1;
    public long i2;
    public final a8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final a8 j3;
    public final r95 j4;
    public Integer j5;
    public final ma5 k1;
    public boolean k2;
    public final a8 k3;
    public final ra5 k4;
    public final cn0 k5;
    public final nsc l1;
    public final RectF l2;
    public final a8 l3;
    public final go3 l4;
    public final cn0 l5;
    public final nsc m1;
    public boolean m2;
    public final a8 m3;
    public final r95 m4;
    public final ua4 m5;
    public final nsc n1;
    public boolean n2;
    public final a8 n3;
    public final LongSparseIntArray n4;
    public final cn0 n5;
    public final nsc o1;
    public float o2;
    public final a8 o3;
    public final db5 o4;
    public final nsc p1;
    public vb5 p2;
    public final a8 p3;
    public final ab5 p4;
    public final nsc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final nsc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final na5 s1;
    public final Paint s2;
    public final o9d s3;
    public final l79 s4;
    public final Paint t1;
    public final ArrayList t2;
    public r95 t3;
    public byte t4;
    public final mb5 u1;
    public final ArrayList u2;
    public mh5 u3;
    public boolean u4;
    public final lb5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final jb5 w1;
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
    public r99 z1;
    public final l79 z2;
    public final dd5[] z3;
    public final wa5 z4;

    public ed5(final LaunchActivity launchActivity, k5 k5Var, le2 le2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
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
        this.s3 = new o9d(new r95(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new dd5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new gf1();
        this.h4 = new ArrayList();
        this.j4 = new r95(this, (byte) 0);
        this.k4 = new ra5(this);
        this.l4 = new go3((byte) 13);
        this.m4 = new r95(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new ic5(this);
        j63 j63Var = j63.f;
        this.k5 = new cn0(2, this, j63Var, 350L);
        this.l5 = new cn0(3, this, j63Var, 220L, true);
        this.m5 = new ua4(4, this, j63Var, 350L);
        final ed5 ed5Var = this;
        ed5Var.n5 = new cn0(5, this, j63Var, 350L);
        ol.T(ed5Var.getWindow());
        ed5Var.Q0 = true;
        ed5Var.j1 = k5Var;
        ed5Var.P2 = le2Var;
        ed5Var.N2 = inputPeer;
        ed5Var.O2 = chat;
        ed5Var.R2 = str;
        ed5Var.a = k5Var.a;
        ed5Var.Q2 = z;
        ed5Var.H0 = new v73();
        ed5Var.O0 = true;
        ed5Var.P0 = true;
        ed5Var.S1 = zg7.s1(ed5Var.a).l4.D.f();
        ed5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        ed5Var.x0 = new cb5(ed5Var);
        ed5Var.r = true;
        ed5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            ed5Var.getWindow().setNavigationBarColor(-16777216);
        }
        ed5Var.s = true;
        ed5Var.E0 = -1;
        ed5Var.H4 = new nb5(ed5Var);
        ed5Var.setOnDismissListener(new x95(ed5Var, (byte) 0));
        ed5Var.o0 = (byte) 75;
        zc5 zc5Var = new zc5(ed5Var, launchActivity);
        ed5Var.E1 = zc5Var;
        wi2 wi2Var = new wi2(true);
        int i2 = xtb.hh;
        wi2Var.b(xtb.u0(i2));
        wi2Var.d();
        xb5 xb5Var = new xb5(ed5Var, launchActivity, wi2Var);
        ed5Var.D1 = xb5Var;
        xb5Var.setSubtitle("");
        xb5Var.getSubtitleTextView().setVisibility(0);
        xb5Var.u();
        xb5Var.getAdditionalSubtitleTextView().setPadding(ol.M(24.0f), 0, 0, 0);
        ol.R3(1.0f, xb5Var.getAdditionalSubtitleTextView(), ed5Var.i4, false);
        xb5Var.getAdditionalSubtitleTextView().setTextColor(xtb.u0(i2));
        int i3 = xtb.ch;
        vub.l(xb5Var, 6, i3, null);
        xb5Var.setBackButtonImage(2131231246);
        xb5Var.setOccupyStatusBar(false);
        xb5Var.setAllowOverlayTitle(false);
        int i4 = xtb.Yg;
        vub.l(xb5Var, 1, i4, null);
        vub.l(xb5Var, 3, xtb.z8, null);
        vub.c(xb5Var, i4);
        vub.l(xb5Var, 6, i3, null);
        xb5Var.setActionBarMenuOnItemClick(new fc5(ed5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            ed5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                ed5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                ed5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                ed5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new s95(ed5Var, (byte) 2);
        k5Var.c().b(ed5Var, es7.v2);
        k5Var.c().b(ed5Var, es7.M0);
        k5Var.c().b(ed5Var, es7.T);
        k5Var.c().b(ed5Var, es7.u1);
        k5Var.c().b(ed5Var, es7.A2);
        k5Var.c().b(ed5Var, es7.E0);
        k5Var.c().b(ed5Var, es7.j0);
        k5Var.c().b(ed5Var, 2);
        k5Var.c().b(ed5Var, es7.y2);
        k5Var.c().b(ed5Var, es7.x2);
        k5Var.c().b(ed5Var, es7.T3);
        es7.e().b(ed5Var, es7.Q4);
        es7.e().b(ed5Var, es7.C2);
        ed5Var.U1 = launchActivity.getResources().getDrawable(2131232748).mutate();
        l79 l79Var = new l79(2131624342, ol.M(46.0f), ol.M(46.0f), true, null);
        ed5Var.z2 = l79Var;
        ed5Var.A2 = new l79(2131624045, ol.M(46.0f), ol.M(46.0f), true, null);
        kc5 kc5Var = new kc5(ed5Var, launchActivity);
        ed5Var.A1 = kc5Var;
        ed5Var.b = kc5Var;
        kc5Var.setClipToPadding(false);
        ed5Var.b.setFocusable(true);
        ed5Var.b.setFocusableInTouchMode(true);
        ed5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = ed5Var.b;
        int i5 = ed5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        ed5Var.b.setKeepScreenOn(true);
        ed5Var.b.setClipChildren(false);
        ed5Var.O1 = new ImageReceiver(ed5Var.b);
        if (inputPeer != null) {
            ura uraVar = new ura(launchActivity);
            ed5Var.J1 = uraVar;
            uraVar.setGravity(17);
            uraVar.setTextColor(-1);
            uraVar.setTypeface(ol.o());
            uraVar.setTextSize(18);
            uraVar.k(pf6.L0(2131743073));
            ed5Var.b.addView(uraVar, tye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            lc5 lc5Var = new lc5(ed5Var, launchActivity);
            ed5Var.K1 = lc5Var;
            lc5Var.setGravity(17);
            lc5Var.setTextColor(-1);
            lc5Var.setTypeface(ol.o());
            lc5Var.setTextSize(60);
            ed5Var.b.addView(lc5Var, tye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            ura uraVar2 = new ura(launchActivity);
            ed5Var.L1 = uraVar2;
            uraVar2.setGravity(17);
            uraVar2.setTextColor(-1);
            uraVar2.setTypeface(ol.o());
            uraVar2.setTextSize(18);
            ed5Var.b.addView(uraVar2, tye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        mc5 mc5Var = new mc5(ed5Var, launchActivity);
        ed5Var.F1 = mc5Var;
        mc5Var.setClipToPadding(false);
        mc5Var.setClipChildren(false);
        uc5 uc5Var = new uc5(ed5Var);
        ed5Var.M1 = uc5Var;
        uc5Var.o = j63Var;
        uc5Var.d = (short) 350;
        uc5Var.c = (short) 350;
        uc5Var.e = (short) 350;
        uc5Var.C = false;
        mc5Var.setItemAnimator(uc5Var);
        mc5Var.setOnScrollListener(new nc5(ed5Var));
        mc5Var.setVerticalScrollBarEnabled(false);
        ed5Var.getContext();
        lg4 lg4Var = new lg4(q5 ? 6 : 2, mc5Var);
        ed5Var.N1 = lg4Var;
        mc5Var.setLayoutManager(lg4Var);
        ga5 ga5Var = new ga5(ed5Var);
        ed5Var.i1 = ga5Var;
        lg4Var.O = ga5Var;
        mc5Var.i(new ha5(ed5Var));
        lg4Var.W = false;
        ed5Var.b.addView(mc5Var, tye.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        mc5Var.setAdapter(zc5Var);
        mc5Var.setTopBottomSelectorRadius(13);
        vub.I(xtb.Vg, mc5Var);
        mc5Var.setOnItemClickListener(new bw2(ed5Var, launchActivity, le2Var, (byte) 13));
        mc5Var.setOnItemLongClickListener(new s95(ed5Var, (byte) 3));
        mc9 mc9Var = new mc9(launchActivity);
        ed5Var.b4 = mc9Var;
        ed5Var.b.addView(mc9Var, tye.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        nf5 nf5Var = new nf5(le2Var, ed5Var.a, ed5Var);
        ed5Var.c4 = nf5Var;
        mc9Var.setAdapter(nf5Var);
        m95 m95Var = new m95(6, false);
        mc9Var.setLayoutManager(m95Var);
        m95Var.O = new ja5(ed5Var);
        mc9Var.setOnItemClickListener(new ac9(ed5Var) {
            public final ed5 b;

            {
                this.b = ed5Var;
            }

            @Override
            public final void c(int i6, View view) {
                byte b = r2;
                ed5 ed5Var2 = this.b;
                switch (b) {
                    case 0:
                        jd5 jd5Var = (jd5) view;
                        if (jd5Var.getVideoParticipant() == null) {
                            ed5Var2.Q0(new me2(jd5Var.getParticipant(), false));
                            return;
                        } else {
                            ed5Var2.Q0(jd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ld5 ld5Var = (ld5) view;
                        if (ld5Var.getParticipant() != null) {
                            ed5Var2.Q0(ld5Var.getParticipant());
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
        mc9Var.setItemAnimator(new ka5(ed5Var));
        mc9Var.setOnScrollListener(new la5(ed5Var));
        nf5Var.H(mc9Var, false, false);
        mc9Var.setVisibility(8);
        ma5 ma5Var = new ma5(ed5Var, launchActivity);
        ed5Var.k1 = ma5Var;
        int u0 = xtb.u0(xtb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        ed5Var.I2 = new Matrix();
        ed5Var.H2 = new RadialGradient(0.0f, 0.0f, ol.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        ed5Var.J2 = paint;
        paint.setShader(ed5Var.H2);
        dl0 dl0Var = new dl0(9);
        ed5Var.C2 = dl0Var;
        dl0 dl0Var2 = new dl0(12);
        ed5Var.D2 = dl0Var2;
        dl0Var.a = ol.M(62.0f) * 0.45454547f;
        dl0Var.b = ol.M(72.0f) * 0.45454547f;
        dl0Var.b();
        dl0Var2.a = ol.M(65.0f) * 0.45454547f;
        dl0Var2.b = ol.M(75.0f) * 0.45454547f;
        dl0Var2.b();
        int i6 = xtb.zh;
        dl0Var.d.setColor(lo2.o(xtb.u0(i6), 38));
        dl0Var2.d.setColor(lo2.o(xtb.u0(i6), 76));
        nsc nscVar = new nsc(launchActivity, 50.0f);
        ed5Var.o1 = nscVar;
        nscVar.setCheckable(true);
        nscVar.setTextSize(12);
        ma5Var.a(nscVar);
        nscVar.setOnClickListener(new p95(ed5Var, (byte) 6));
        nsc nscVar2 = new nsc(launchActivity, 50.0f);
        ed5Var.n1 = nscVar2;
        nscVar2.setCheckable(true);
        nscVar2.setTextSize(12);
        nscVar2.d(false, false);
        nscVar2.setCrossOffset(-ol.O(3.5f));
        nscVar2.c(2131230929, -1, 0, 1.0f, true, pf6.L0(2131743127), false, false);
        nsc nscVar3 = new nsc(launchActivity, 50.0f);
        ed5Var.l1 = nscVar3;
        nscVar3.setCheckable(true);
        nscVar3.setTextSize(12);
        nscVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        nscVar3.addView((View) imageView, tye.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        l79 l79Var2 = new l79(2131623962, ol.M(24.0f), ol.M(24.0f), true, null);
        ed5Var.s4 = l79Var2;
        imageView.setAnimation(l79Var2);
        nscVar3.setOnClickListener(new p95(ed5Var, (byte) 9));
        ma5Var.a(nscVar3);
        nsc nscVar4 = new nsc(launchActivity, 50.0f);
        ed5Var.m1 = nscVar4;
        nscVar4.setCheckable(true);
        nscVar4.setTextSize(12);
        nscVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        ed5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ed5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        nscVar4.addView(imageView2, tye.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        nscVar4.setOnClickListener(new p95(ed5Var, (byte) 10));
        ma5Var.a(nscVar4);
        ma5Var.a(nscVar2);
        nsc nscVar5 = new nsc(launchActivity, 50.0f);
        ed5Var.p1 = nscVar5;
        nscVar5.setTextSize(12);
        nscVar5.c(2131230921, -1, xtb.u0(xtb.uh), 0.3f, false, pf6.L0(2131743002), false, false);
        nscVar5.setOnClickListener(new View.OnClickListener(ed5Var) {
            public final ed5 b;

            {
                this.b = ed5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                ed5 ed5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = ed5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ed5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                ed5Var2.Y1[0].d(1, false);
                                if (ed5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    vb5 vb5Var = new vb5(ed5Var2, launchActivity3, z2);
                                    ed5Var2.p2 = vb5Var;
                                    vb5Var.setBottomPadding(ed5Var2.b.getPaddingBottom());
                                    ed5Var2.c.addView(ed5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            ed5Var2.G1(true, false);
                            ed5Var2.F1(false);
                            ed5Var2.P2.B();
                            ed5Var2.y0(true);
                            ed5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        za5 za5Var = ed5Var2.P3;
                        fw3 fw3Var = za5Var.i0;
                        if (za5Var.h0) {
                            ol.r(fw3Var);
                        }
                        ol.e3(fw3Var, 3000L);
                        za5Var.h0 = true;
                        le2 le2Var2 = ed5Var2.P2;
                        if (le2Var2 != null && !le2Var2.k()) {
                            ed5Var2.z1();
                            ed5.g1(launchActivity3, new r95(ed5Var2, (byte) 5), false, false);
                            return;
                        }
                        ed5Var2.dismiss();
                        return;
                }
            }
        });
        nsc nscVar6 = new nsc(launchActivity, 50.0f);
        ed5Var.q1 = nscVar6;
        nscVar6.setCheckable(true);
        nscVar6.b(true, false);
        nscVar6.setTextSize(12);
        nscVar6.c(2131231191, -1, 0, 1.0f, true, pf6.L0(2131742932), false, false);
        na5 na5Var = new na5(ed5Var, launchActivity);
        ed5Var.s1 = na5Var;
        na5Var.setAnimation(l79Var);
        na5Var.setScaleType(ImageView.ScaleType.CENTER);
        nsc nscVar7 = new nsc(launchActivity, 50.0f);
        ed5Var.r1 = nscVar7;
        nscVar7.setDrawBackground(false);
        nscVar7.setTextSize(12);
        nscVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        nscVar7.addView(na5Var, tye.e(50, 50, 49));
        ma5Var.a(nscVar7);
        nscVar7.setOnClickListener(new pa5(ed5Var));
        ma5Var.a(nscVar6);
        ma5Var.a(nscVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        ed5Var.T1 = radialProgressView;
        radialProgressView.setSize(ol.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(xtb.u0(xtb.Fh));
        xb5Var.setAlpha(0.0f);
        xb5Var.getBackButton().setScaleX(0.9f);
        xb5Var.getBackButton().setScaleY(0.9f);
        xb5Var.getBackButton().setTranslationX(-ol.M(14.0f));
        xb5Var.getTitleTextView().setTranslationY(ol.M(23.0f));
        xb5Var.getSubtitleTextView().setTranslationY(ol.M(20.0f));
        xb5Var.getAdditionalSubtitleTextView().setTranslationY(ol.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, xtb.u0(i));
        ed5Var.X2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(pf6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new s95(ed5Var, (byte) 5));
        int i7 = xtb.Zg;
        vub.Q(r7Var, xtb.e0(xtb.u0(i7), 6), null, vub.M(i7));
        r7Var.setOnClickListener(new p95(ed5Var, (byte) 11));
        r7Var.O(xtb.u0(i), false);
        r7Var.O(xtb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, xtb.u0(i));
        ed5Var.Y2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131232437);
        r7Var2.setContentDescription(pf6.L0(2131754803));
        vub.Q(r7Var2, xtb.e0(xtb.u0(i7), 6), null, vub.M(i7));
        r7Var2.setOnClickListener(new p95(ed5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, xtb.u0(i));
        ed5Var.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(2131232360);
        r7Var3.setContentDescription(pf6.L0(2131754803));
        vub.Q(r7Var3, xtb.e0(xtb.u0(i7), 6), null, vub.M(i7));
        r7Var3.setOnClickListener(new p95(ed5Var, (byte) 0));
        qa5 qa5Var = new qa5(ed5Var, launchActivity, launchActivity);
        ed5Var.T2 = qa5Var;
        ?? view = new View(launchActivity);
        ed5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        ed5Var.V2 = paint2;
        paint2.setColor(-12761513);
        ta5 ta5Var = new ta5(ed5Var, ed5Var.getContext());
        ed5Var.U2 = ta5Var;
        vub.X(ta5Var, i, ed5Var.H0);
        ta5Var.setTextSize(1, 11.0f);
        ta5Var.setText(pf6.L0(2131743112));
        ta5Var.setMaxLines(1);
        ta5Var.setGravity(17);
        ta5Var.setTypeface(ol.o());
        ta5Var.setPadding(ol.M(8.0f), ol.M(0.0f), ol.M(8.0f), ol.M(0.0f));
        if (!ed5Var.d1()) {
            ta5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(ed5Var.getContext());
        ed5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(qa5Var, tye.l(1.0f, 0, -2));
        linearLayout.addView(ta5Var, tye.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        ed5Var.b.addView((View) view, tye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ed5Var.b.addView(linearLayout, tye.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        ed5Var.b.addView(xb5Var, tye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        ed5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, tye.o(48, 48));
        linearLayout2.addView(r7Var2, tye.o(48, 48));
        linearLayout2.addView(r7Var, tye.o(48, 48));
        ed5Var.b.addView(linearLayout2, tye.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        ed5Var.V1 = view2;
        view2.setAlpha(0.0f);
        vub.h(xtb.V5, null, view2);
        ed5Var.b.addView(view2, tye.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            ed5Var.Y1[i8] = new ua5(ed5Var, launchActivity);
            ed5Var.Y1[i8].setAdditionalTranslationY(ol.M(10.0f));
            ed5Var.Y1[i8].setTranslationZ(ol.M(5.0f));
            ed5Var.b.addView(ed5Var.Y1[i8], tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        ed5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        ed5Var.X2.h(l5Var, ol.M(48.0f));
        ed5Var.X2.setShowSubmenuByMove(false);
        int i9 = xtb.Vg;
        vub.Q(l5Var, xtb.Y(xtb.u0(i9), 6, 6), null, vub.M(i9));
        r7 r7Var4 = ed5Var.X2;
        a8 d = r7Var4.d(1, 0, null, pf6.L0(2131743039), true, true, r7Var4.n0);
        ed5Var.l3 = d;
        d.n(true, false);
        r7 r7Var5 = ed5Var.X2;
        a8 d2 = r7Var5.d(2, 0, null, pf6.L0(2131742992), true, true, r7Var5.n0);
        ed5Var.m3 = d2;
        d2.n(false, true);
        int i10 = xtb.nh;
        d.setCheckColor(i10);
        d.d(xtb.u0(i10), xtb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(xtb.u0(i10), xtb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(xtb.u0(xtb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(ol.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = ed5Var.X2.f(null, pf6.L0(2131743037), 10, true, 2131232438);
        ed5Var.c3 = f;
        f.setItemHeight(56);
        a8 f2 = ed5Var.X2.f(null, pf6.L0(2131742920), 11, true, 2131232269);
        ed5Var.d3 = f2;
        f2.setItemHeight(56);
        uc6 uc6Var = new uc6(tc6.a());
        ed5Var.f3 = uc6Var;
        a8 f3 = ed5Var.X2.f(uc6Var, pf6.L0(2131744953), 14, false, 0);
        ed5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232368);
        f3.setSubtext(pf6.L0(tc6.a() ? 2131744951 : 2131744952));
        f3.getRightIcon().setBackground(xtb.e0(xtb.u0(i9), 1));
        int i11 = (pf6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = pf6.a0;
        rightIcon.setLayoutParams(tye.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(lo2.f(0.3f, xtb.u0(xtb.Xg), -16777216));
        boolean z3 = pf6.a0;
        FrameLayout.LayoutParams d3 = tye.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = pf6.a0 ? ol.M(60.0f) : 0;
                layoutParams.rightMargin = pf6.a0 ? 0 : ol.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        ed5Var.e3.getRightIcon().setContentDescription(pf6.L0(2131744926));
        ed5Var.e3.getRightIcon().setOnClickListener(new p95(ed5Var, (byte) 1));
        TextView b = ed5Var.X2.b(lo2.f(0.3f, xtb.u0(xtb.Xg), -16777216));
        ed5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        a8 f4 = ed5Var.X2.f(ed5Var.S2, pf6.L0(ne2.W(ed5Var.O2) ? 2131743123 : 2131743022), 6, true, 2131232124);
        ed5Var.b3 = f4;
        a8 f5 = ed5Var.X2.f(ed5Var.S2, pf6.L0(2131743023), 7, false, 2131232284);
        ed5Var.i3 = f5;
        a8 e = ed5Var.X2.e(3, 2131232211, pf6.L0(2131742975));
        ed5Var.a3 = e;
        ad5 ad5Var = new ad5();
        ed5Var.S2 = ad5Var;
        a8 e2 = ed5Var.X2.e(9, 2131232360, pf6.L0(2131743074));
        ed5Var.k3 = e2;
        a8 f6 = ed5Var.X2.f(ad5Var, pf6.L0(2131742986), 5, true, 0);
        ed5Var.j3 = f6;
        ad5Var.g = f6.getImageView();
        a8 e3 = ed5Var.X2.e(12, 2131231902, pf6.L0(2131743122));
        ed5Var.o3 = e3;
        a8 e4 = ed5Var.X2.e(13, 2131230781, pf6.L0(2131743124));
        ed5Var.p3 = e4;
        a8 e5 = ed5Var.X2.e(4, 2131232095, pf6.L0(ed5Var.b1() ? 2131743017 : ne2.W(ed5Var.O2) ? 2131743119 : 2131743018));
        ed5Var.n3 = e5;
        ed5Var.X2.setPopupItemsSelectorColor(xtb.u0(xtb.Vg));
        ed5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = xtb.Yg;
        e3.d(xtb.u0(i13), xtb.u0(i13));
        e4.d(xtb.u0(i13), xtb.u0(i13));
        ed5Var.c3.d(xtb.u0(i13), xtb.u0(i13));
        ed5Var.d3.d(xtb.u0(i13), xtb.u0(i13));
        u1(ed5Var.e3, xtb.u0(i13));
        int i14 = xtb.mh;
        e5.d(xtb.u0(i14), xtb.u0(i14));
        e.d(xtb.u0(i13), xtb.u0(i13));
        f4.d(xtb.u0(i13), xtb.u0(i13));
        f5.d(xtb.u0(i13), xtb.u0(i13));
        f6.d(xtb.u0(i13), xtb.u0(i13));
        e2.d(xtb.u0(i13), xtb.u0(i13));
        if (ed5Var.P2 != null) {
            ed5Var.Y0();
        }
        if (ed5Var.b1()) {
            ed5Var.e2 = new sc5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            ed5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        ed5Var.I1(false);
        ed5Var.D1.getTitleTextView().setOnClickListener(new p95(ed5Var, (byte) 2));
        va5 va5Var = new va5(ed5Var, launchActivity);
        ed5Var.a4 = va5Var;
        wa5 wa5Var = new wa5(ed5Var);
        ed5Var.z4 = wa5Var;
        va5Var.setClipToPadding(false);
        wa5Var.C = false;
        wa5Var.o = j63.f;
        wa5Var.d = (short) 350;
        wa5Var.c = (short) 350;
        wa5Var.e = (short) 350;
        va5Var.setItemAnimator(wa5Var);
        va5Var.setOnScrollListener(new xa5(ed5Var));
        va5Var.setClipChildren(false);
        v86 v86Var = new v86();
        v86Var.i1(0);
        va5Var.setLayoutManager(v86Var);
        kd5 kd5Var = new kd5(le2Var, ed5Var.a, ed5Var);
        ed5Var.d4 = kd5Var;
        va5Var.setAdapter(kd5Var);
        kd5Var.F(va5Var, false);
        va5Var.setOnItemClickListener(new ac9(ed5Var) {
            public final ed5 b;

            {
                this.b = ed5Var;
            }

            @Override
            public final void c(int i62, View view5) {
                byte b2 = r2;
                ed5 ed5Var2 = this.b;
                switch (b2) {
                    case 0:
                        jd5 jd5Var = (jd5) view5;
                        if (jd5Var.getVideoParticipant() == null) {
                            ed5Var2.Q0(new me2(jd5Var.getParticipant(), false));
                            return;
                        } else {
                            ed5Var2.Q0(jd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ld5 ld5Var = (ld5) view5;
                        if (ld5Var.getParticipant() != null) {
                            ed5Var2.Q0(ld5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        va5Var.setOnItemLongClickListener(new s95(ed5Var, (byte) 0));
        va5Var.setVisibility(8);
        va5Var.i(new Object());
        za5 za5Var = new za5(ed5Var, launchActivity, ed5Var.F1, va5Var, ed5Var.N3, ed5Var.P2, this);
        ed5Var.P3 = za5Var;
        za5Var.setClipChildren(false);
        kd5Var.E(ed5Var.N3, za5Var);
        if (ed5Var.b4 != null) {
            ed5Var.c4.G(ed5Var.N3, za5Var);
        }
        ab5 ab5Var = new ab5(ed5Var, launchActivity);
        ed5Var.p4 = ab5Var;
        bb5 bb5Var = new bb5(ed5Var, launchActivity, ed5Var.D1, ed5Var.F1, ab5Var);
        ed5Var.h1 = bb5Var;
        bb5Var.setImagesLayerNum(Integer.MAX_VALUE);
        bb5Var.setInvalidateWithParent(true);
        ab5Var.setProfileGalleryView(bb5Var);
        db5 db5Var = new db5(ed5Var, launchActivity);
        ed5Var.o4 = db5Var;
        db5Var.setVisibility(8);
        bb5Var.setVisibility(0);
        bb5Var.b(new eb5(ed5Var));
        fb5 fb5Var = new fb5(ed5Var, launchActivity);
        ed5Var.Q3 = fb5Var;
        ed5Var.b.addView(za5Var);
        za5Var.addView(va5Var, tye.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ed5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        ed5Var.v4 = view5;
        int[] iArr = ed5Var.y4;
        iArr[0] = ed5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, ed5Var.y4);
        ed5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        ed5Var.b.addView(view5, tye.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        ed5Var.w4 = view6;
        view6.setBackgroundColor(ed5Var.y4[0]);
        ed5Var.b.addView(view6, tye.e(-1, 0, 83));
        yd5 yd5Var = new yd5(launchActivity);
        ed5Var.R1 = yd5Var;
        yd5Var.setDelegate(new gb5(ed5Var));
        yd5Var.setClickCellDelegate(new hb5(ed5Var));
        le2 le2Var2 = ed5Var.P2;
        if (le2Var2 != null) {
            yd5Var.H0(ed5Var.j1.a, le2Var2.h(false));
        }
        ed5Var.b.addView(yd5Var, tye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        wc6 wc6Var = new wc6(launchActivity);
        ed5Var.g3 = wc6Var;
        wc6Var.setOnContentHeightChanged(new r95(ed5Var, (byte) 1));
        ed5Var.b.addView(wc6Var, tye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ed5Var.h3 = new tc6(new ib5(ed5Var));
        un unVar = new un(launchActivity, false, true, true);
        ed5Var.B1 = unVar;
        unVar.setGravity(17);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTextColor(-1);
        unVar.b(0.4f, 320L, j63.h);
        unVar.setTypeface(ol.o());
        ed5Var.b.addView(ed5Var.k1);
        jb5 jb5Var = new jb5(ed5Var, launchActivity, ed5Var.A1, LaunchActivity.Q(), ed5Var.H0);
        ed5Var.w1 = jb5Var;
        jb5Var.K = true;
        jb5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ed5Var.S1)});
        jb5Var.getEditText().setLinkTextColor(-11683585);
        jb5Var.setHint(pf6.L0(2131743569));
        jb5Var.getEditText().addTextChangedListener(new kb5(ed5Var));
        jb5Var.v();
        lb5 lb5Var = new lb5(ed5Var, launchActivity);
        ed5Var.v1 = lb5Var;
        ed5Var.b.addView(lb5Var, tye.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        ed5Var.u1 = frameLayout;
        frameLayout.addView(jb5Var, tye.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(unVar, tye.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        unVar.setTranslationY(-ol.M(20.0f));
        ed5Var.b.addView((View) frameLayout, tye.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        ed5Var.y1 = imageView3;
        int i15 = xtb.i6;
        vub.R(imageView3, xtb.f0(ed5Var.Q(i15), 1, -1), null, vub.M(i15), ed5Var.H0);
        int i16 = xtb.f7;
        stb stbVar = ed5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView3, i16, stbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new p95(ed5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        ed5Var.x1 = imageView4;
        vub.R(imageView4, xtb.f0(ed5Var.Q(i15), 1, -1), null, vub.M(i15), ed5Var.H0);
        vub.s(imageView4, xtb.v6, ed5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new p95(ed5Var, (byte) 4));
        frameLayout.addView(imageView3, tye.e(48, 48, 85));
        frameLayout.addView(imageView4, tye.e(48, 48, 85));
        ed5Var.b.addView(fb5Var);
        db5Var.addView(bb5Var, tye.c(-1.0f, -1));
        db5Var.addView(ab5Var, tye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ed5Var.b.addView(db5Var, tye.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        ed5Var.y0(false);
        ed5Var.E1.f();
        if (r5) {
            ed5Var.c4.I(ed5Var.b4, false);
        }
        ed5Var.y2 = ed5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            ed5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (ne2.T(ed5Var.O2) && (chat2 = ed5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            ed5Var.b.addView(textView, tye.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            fv7 fv7Var = new fv7(launchActivity);
            fv7Var.setTextColor(-1);
            fv7Var.setSelectorColor(-9598483);
            fv7Var.setTextOffset(ol.M(10.0f));
            fv7Var.setItemCount(5);
            ?? fv7Var2 = new fv7(launchActivity);
            fv7Var2.setItemCount(5);
            fv7Var2.setTextColor(-1);
            fv7Var2.setSelectorColor(-9598483);
            fv7Var2.setTextOffset(-ol.M(10.0f));
            ?? fv7Var3 = new fv7(launchActivity);
            fv7Var3.setItemCount(5);
            fv7Var3.setTextColor(-1);
            fv7Var3.setSelectorColor(-9598483);
            fv7Var3.setTextOffset(-ol.M(34.0f));
            qb5 qb5Var = new qb5(launchActivity);
            ed5Var.I1 = qb5Var;
            qb5Var.setLines(1);
            qb5Var.setSingleLine(true);
            qb5Var.setEllipsize(TextUtils.TruncateAt.END);
            qb5Var.setGravity(17);
            qb5Var.setTextColor(-1);
            qb5Var.setTypeface(ol.o());
            qb5Var.setTextSize(1, 14.0f);
            ed5Var.b.addView(qb5Var, tye.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            qb5Var.setOnClickListener(new t95(ed5Var, fv7Var, fv7Var2, fv7Var3, chat, k5Var, inputPeer2, (byte) 0));
            sb5 sb5Var = new sb5(launchActivity2, fv7Var, fv7Var2, fv7Var3);
            ed5Var.G1 = sb5Var;
            sb5Var.setWeightSum(1.0f);
            sb5Var.setOrientation(0);
            ed5Var.b.addView(sb5Var, tye.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            sb5Var.addView(fv7Var, tye.l(0.5f, 0, 270));
            fv7Var.setMinValue(0);
            fv7Var.setMaxValue(365);
            fv7Var.setWrapSelectorWheel(false);
            fv7Var.setFormatter(new mn0(currentTimeMillis, calendar, i17, (byte) 1));
            au auVar = new au(this, fv7Var, (Object) fv7Var2, (Object) fv7Var3, (byte) 12);
            fv7Var.setOnValueChangedListener(auVar);
            fv7Var2.setMinValue(0);
            fv7Var2.setMaxValue(23);
            sb5Var.addView((View) fv7Var2, tye.l(0.2f, 0, 270));
            fv7Var2.setFormatter(new v95((byte) 0));
            fv7Var2.setOnValueChangedListener(auVar);
            fv7Var3.setMinValue(0);
            fv7Var3.setMaxValue(59);
            fv7Var3.setValue(0);
            fv7Var3.setFormatter(new v95((byte) 1));
            sb5Var.addView((View) fv7Var3, tye.l(0.3f, 0, 270));
            fv7Var3.setOnValueChangedListener(auVar);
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
            ed5Var = this;
            qj.g(qb5Var, textView, 0L, 604800L, 2, fv7Var, fv7Var2, fv7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        tb5 tb5Var = new tb5(ed5Var, (ViewGroup) ed5Var.getWindow().getDecorView(), ed5Var.b);
        ed5Var.R3 = tb5Var;
        tb5Var.E = new ub5(ed5Var);
        bb5Var.setPinchToZoomHelper(tb5Var);
        ed5Var.n1.setOnClickListener(new View.OnClickListener(ed5Var) {
            public final ed5 b;

            {
                this.b = ed5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                ed5 ed5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = ed5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ed5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                ed5Var2.Y1[0].d(1, false);
                                if (ed5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    vb5 vb5Var = new vb5(ed5Var2, launchActivity3, z22);
                                    ed5Var2.p2 = vb5Var;
                                    vb5Var.setBottomPadding(ed5Var2.b.getPaddingBottom());
                                    ed5Var2.c.addView(ed5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            ed5Var2.G1(true, false);
                            ed5Var2.F1(false);
                            ed5Var2.P2.B();
                            ed5Var2.y0(true);
                            ed5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        za5 za5Var2 = ed5Var2.P3;
                        fw3 fw3Var = za5Var2.i0;
                        if (za5Var2.h0) {
                            ol.r(fw3Var);
                        }
                        ol.e3(fw3Var, 3000L);
                        za5Var2.h0 = true;
                        le2 le2Var22 = ed5Var2.P2;
                        if (le2Var22 != null && !le2Var22.k()) {
                            ed5Var2.z1();
                            ed5.g1(launchActivity3, new r95(ed5Var2, (byte) 5), false, false);
                            return;
                        }
                        ed5Var2.dismiss();
                        return;
                }
            }
        });
        ed5Var.E1(false);
        ed5Var.z1();
        ed5Var.F1(false);
        ed5Var.G1(false, false);
        ed5Var.p1(0.0f);
        ed5Var.H1();
        ed5Var.b.addView(new FrameLayout(launchActivity2), tye.e(-1, 200, 87));
        ed5Var.q1.setOnClickListener(new p95(ed5Var, (byte) 5));
        ed5Var.E0();
        e5f.a(ed5Var.n1);
        e5f.a(ed5Var.o1);
        e5f.a(ed5Var.l1);
        e5f.a(ed5Var.m1);
        e5f.a(ed5Var.r1);
        e5f.a(ed5Var.p1);
        e5f.a(ed5Var.q1);
        ViewGroup viewGroup2 = ed5Var.b;
        s95 s95Var = new s95(ed5Var, (byte) 1);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup2, s95Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        ed5 ed5Var;
        TLRPC.GroupCall groupCall;
        le2 le2Var;
        if (o5 == null && ow9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (le2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = le2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !le2Var.k()) {
                        if (ow9.Q0 == null && launchActivity != null) {
                            ow9 ow9Var = new ow9(launchActivity, k5Var, le2Var, zg7.s1(k5Var.a).M0(Long.valueOf(le2Var.c)));
                            ow9.Q0 = ow9Var;
                            ow9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = zg7.s1(k5Var.a).M0(Long.valueOf(le2Var.c));
                    le2Var.b(true);
                    ed5Var = new ed5(launchActivity, k5Var, le2Var, M0, null, z, str);
                    o5 = ed5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                le2 g1 = zg7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    ed5 ed5Var2 = new ed5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = ed5Var2;
                    ed5Var = ed5Var2;
                } else {
                    return;
                }
            }
            ed5Var.X1 = launchActivity2;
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
                return pf6.M0(2131743141, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return pf6.M0(2131743139, null);
            } else {
                return pf6.M0(2131743138, null);
            }
        }
        return pf6.M0(2131743137, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return pf6.a0(null, null, 2131743135, str);
            }
            return pf6.M0(2131743136, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return pf6.M0(2131743134, null);
            }
            return pf6.M0(2131743133, null);
        } else {
            return pf6.M0(2131743132, null);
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
                    pdVar.S = pf6.M0(2131743106, null);
                    pdVar.U = pf6.M0(2131743107, null);
                } else if (ne2.W(chat)) {
                    pdVar.S = pf6.M0(2131743109, null);
                    pdVar.U = pf6.M0(2131743110, null);
                } else {
                    pdVar.S = pf6.M0(2131742999, null);
                    pdVar.U = pf6.M0(2131743000, null);
                }
                sharedInstance.getAccount();
                ii2[] ii2VarArr = new ii2[1];
                LinearLayout j = dn9.j(context, 1);
                if (!sharedInstance.isConference() || (le2Var != null && (groupCall = le2Var.b) != null && groupCall.creator)) {
                    ii2 ii2Var = new ii2(context, 1);
                    ii2VarArr[0] = ii2Var;
                    ii2Var.setBackground(xtb.L0(false));
                    if (z) {
                        ii2VarArr[0].setTextColor(xtb.w0(null, xtb.j5, false));
                    } else {
                        ii2VarArr[0].setTextColor(xtb.w0(null, xtb.Yg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ii2VarArr[0].getCheckBoxView();
                        int i = xtb.ih;
                        int i2 = xtb.gh;
                        int i3 = xtb.eh;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    ii2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ii2VarArr[0].e(pf6.M0(2131743108, null), "", false, false, false);
                    } else if (ne2.W(chat)) {
                        ii2VarArr[0].e(pf6.M0(2131743111, null), "", false, false, false);
                    } else {
                        ii2VarArr[0].e(pf6.M0(2131743001, null), "", false, false, false);
                    }
                    ii2 ii2Var2 = ii2VarArr[0];
                    if (pf6.a0) {
                        M = ol.M(16.0f);
                    } else {
                        M = ol.M(8.0f);
                    }
                    if (pf6.a0) {
                        M2 = ol.M(8.0f);
                    } else {
                        M2 = ol.M(16.0f);
                    }
                    ii2Var2.setPadding(M, 0, M2, 0);
                    j.addView(ii2VarArr[0], tye.o(-1, -2));
                    ii2VarArr[0].setOnClickListener(new qe(ii2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                pdVar.J = xtb.gh;
                alertDialog$Builder.j(pf6.M0(2131743002, null), new ko1(le2Var, ii2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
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
                    pdVar.j(xtb.w0(null, xtb.lh, false));
                }
                pdVar.show();
                if (!z) {
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        vub.X(textView, xtb.mh, null);
                    }
                    pdVar.o(xtb.w0(null, xtb.Yg, false));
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
                    if (t87.B1(((me2) arrayList.get(i)).a.peer) == t87.B1(groupCallParticipant.peer)) {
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
        mc5 mc5Var = this.F1;
        int childCount = mc5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = mc5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed5.A1():void");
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
            if (tc6.a() && (le2Var = this.P2) != null && !le2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            tc6 tc6Var = this.h3;
            if (z) {
                if (!tc6Var.d) {
                    final tc6 tc6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!tc6Var2.d) {
                        tc6Var2.d = true;
                        final no3 c0 = DictationAsr.c0(ip3.d(context, i2, j));
                        boolean y = DictationAsr.y();
                        tc6Var2.c = y;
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
                        if (tc6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        dn9.s(str, sb);
                        DictationAsr.s0((lo3) c0.b, false, new mo3() {
                            @Override
                            public final void a(boolean z3) {
                                tc6 tc6Var3 = tc6.this;
                                no3 no3Var = c0;
                                if (!tc6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    tc6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new x96(tc6Var3, no3Var, (byte) 4), "LiveCaptions");
                                tc6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (tc6Var.d) {
                tc6 tc6Var3 = this.h3;
                if (tc6Var3.d) {
                    tc6Var3.d = false;
                    Thread thread = tc6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        tc6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                wc6 wc6Var = this.g3;
                wc6Var.getClass();
                ArrayList arrayList = new ArrayList(wc6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    vc6 vc6Var = (vc6) obj;
                    wc6Var.a.remove(vc6Var);
                    wc6Var.removeView(vc6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed5.C1(int, boolean):void");
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            ma5 ma5Var = this.k1;
            ma5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            ma5Var.invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed5.D0():void");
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
        za5 za5Var = this.P3;
        if (za5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((fe5) arrayList2.get(i)).f();
                za5Var.removeView((View) arrayList2.get(i));
                ((fe5) arrayList2.get(i)).e();
                ((fe5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (za5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(za5Var);
            }
        }
        tc6 tc6Var = this.h3;
        if (tc6Var.d) {
            tc6Var.d = false;
            Thread thread = tc6Var.e;
            if (thread != null) {
                thread.interrupt();
                tc6Var.e = null;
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
        me5.k(getContext());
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
                es7.e().a(new dc5(j, launchActivity2, k5Var), es7.u2);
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
        sb5 sb5Var = this.G1;
        if ((sb5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (sb5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            ra5 ra5Var = this.k4;
            ol.r(ra5Var);
            ra5Var.run();
            le2 le2Var = this.P2;
            mc5 mc5Var = this.F1;
            if (le2Var != null && !le2Var.k()) {
                mc5Var.setVisibility(0);
            } else {
                mc5Var.setVisibility(4);
            }
            boolean W = ne2.W(this.O2);
            a8 a8Var = this.n3;
            if (W) {
                a8Var.setText(pf6.M0(2131743126, null));
            } else {
                a8Var.setText(pf6.M0(2131743033, null));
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
        sb5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        lc5 lc5Var = this.K1;
        lc5Var.setAlpha(f);
        lc5Var.setScaleX(interpolation);
        lc5Var.setScaleY(interpolation);
        qb5 qb5Var = this.I1;
        qb5Var.setScaleX(f3);
        qb5Var.setScaleY(f3);
        qb5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != sb5Var.getVisibility()) {
            sb5Var.setVisibility(i);
            qb5Var.setVisibility(i);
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
        mb5 mb5Var = this.u1;
        mb5Var.setAlpha(f);
        lb5 lb5Var = this.v1;
        lb5Var.setAlpha(f);
        if (mb5Var.getVisibility() != i) {
            mb5Var.setVisibility(i);
            lb5Var.setVisibility(i);
            if (i == 8) {
                jb5 jb5Var = this.w1;
                if (jb5Var.isFocused()) {
                    jb5Var.clearFocus();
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
            ma5 ma5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                nscVar.c(2131232443, -1, 0, 0.3f, true, pf6.M0(2131743075, null), false, z);
                if (!ne2.t0(this.O2) && (!ne2.N(this.O2) || !ne2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                fd5 fd5Var = (fd5) ma5Var.c.get(nscVar);
                if (fd5Var != null) {
                    fd5Var.d.a(z4, z);
                    nscVar.setEnabled(z4);
                }
                nscVar.b(true, false);
                return;
            }
            fd5 fd5Var2 = (fd5) ma5Var.c.get(nscVar);
            if (fd5Var2 != null) {
                fd5Var2.d.a(true, z);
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
                nscVar.c(2131230919, -1, 0, 0.1f, true, pf6.M0(2131743141, null), false, z);
            } else if (z3) {
                nscVar.c(2131230927, -1, 0, 0.3f, true, pf6.M0(2131742877, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                nscVar.c(2131230922, -1, 0, 0.1f, true, pf6.M0(2131743139, null), false, z);
            } else {
                nscVar.c(2131230927, -1, 0, 0.1f, true, pf6.M0(2131742877, null), false, z);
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
                ol.M3(this.Q1, i);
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
        r99 r99Var = this.z1;
        if (r99Var != null) {
            float f = this.s3.b.a * this.l5.e;
            r99Var.setAlpha(f);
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
            r99 r99Var2 = this.z1;
            if (!r99Var2.O0 && f == 1.0f) {
                r99Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        ma5 ma5Var = this.k1;
        if (z) {
            ma5Var.setTranslationX(0.0f);
            ma5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        cn0 cn0Var = this.k5;
        if (z2) {
            ma5Var.setTranslationX(cn0Var.e * ol.M(94.0f));
            ma5Var.setTranslationY(0.0f);
            return;
        }
        ma5Var.setTranslationX(0.0f);
        ma5Var.setTranslationY(cn0Var.e * ol.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        xb5 xb5Var = this.D1;
        if (xb5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    za5 za5Var = this.P3;
                    za5Var.getClass();
                    if (za5Var.x.get(t87.B1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long B1 = t87.B1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = zg7.s1(i4).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = zg7.s1(i4).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(mhc.k(user, true), new zdc(ol.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new zdc(ol.o()), 0);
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
                String J0 = pf6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                xb5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            ura subtitleTextView = xb5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(pf6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                xb5Var.invalidate();
                float f3 = 0.0f;
                xb5Var.getSubtitleTextView().setPivotX(0.0f);
                xb5Var.getSubtitleTextView().setPivotY(xb5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = xb5Var.getSubtitleTextView().animate();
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
                ol.S3(xb5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        va5 va5Var = this.a4;
        if (z) {
            va5Var.setTranslationX(0.0f);
            va5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        cn0 cn0Var = this.k5;
        if (z2) {
            va5Var.setTranslationX(cn0Var.e * ol.M(94.0f));
            va5Var.setTranslationY(0.0f);
            return;
        }
        va5Var.setTranslationX(0.0f);
        va5Var.setTranslationY(cn0Var.e * ol.M(94.0f));
    }

    public final void I1(boolean z) {
        le2 le2Var = this.P2;
        qa5 qa5Var = this.T2;
        if (le2Var == null) {
            if (ne2.W(this.O2)) {
                qa5Var.b(pf6.M0(2131743100, null), z);
                return;
            } else {
                qa5Var.b(pf6.M0(2131742979, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(le2Var.b.title);
        xb5 xb5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(xb5Var.getTitle())) {
                le2 le2Var2 = this.P2;
                xb5 xb5Var2 = this.D1;
                if (z) {
                    xb5Var2.R(le2Var2.b.title, true, 180L, null);
                    xb5Var.getTitleTextView().setOnClickListener(new p95(this, (byte) 7));
                } else {
                    xb5Var2.setTitle(le2Var2.b.title);
                }
                qa5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(xb5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                xb5 xb5Var3 = this.D1;
                if (z) {
                    xb5Var3.R(chat2.title, true, 180L, null);
                    xb5Var.getTitleTextView().setOnClickListener(new p95(this, (byte) 8));
                } else {
                    xb5Var3.setTitle(chat2.title);
                }
                if (ne2.W(this.O2)) {
                    if (d1()) {
                        qa5Var.b(this.O2.title, z);
                    } else {
                        qa5Var.b(pf6.M0(2131743085, null), z);
                    }
                } else {
                    qa5Var.b(pf6.M0(2131742944, null), z);
                }
            } else if (this.O2 == null) {
                xb5Var.setTitle(pf6.M0(2131751780, null));
                qa5Var.b(pf6.M0(2131751780, null), z);
            }
        }
        ura titleTextView = xb5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new bd5(titleTextView));
                TextView textView = qa5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new bd5(textView), (Drawable) null);
                TextView nextTextView = qa5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new bd5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            qa5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            qa5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        o9d o9dVar = this.s3;
        float f2 = -((o9dVar.d() - this.b.getPaddingBottom()) + f + (ol.M(68.0f) * this.l5.e) + ol.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * ol.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * ol.M(94.0f)) - (ol.M(104.0f) * this.P3.c)) - ol.M(91.0f);
        }
        float S1 = ol.S1(M, f2, o9dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + S1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - ol.M(250.0f));
        wc6 wc6Var = this.g3;
        if (wc6Var != null) {
            i = wc6Var.getContentHeight();
            wc6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f3 = i;
        yd5 yd5Var = this.R1;
        yd5Var.setTranslationY(S1 - f3);
        yd5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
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
            xb5 xb5Var = this.D1;
            frameLayout.setTranslationY(ol.S1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + ol.M(10.0f), xb5Var.getY() + (-this.E.getTop()) + xb5Var.getHeight(), f));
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
        fe5 fe5Var = this.K4;
        if (fe5Var != null) {
            fe5Var.a.setRoundCorners(ol.M(8.0f));
            fe5 fe5Var2 = this.K4;
            fe5Var2.h = false;
            fe5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        uf5 uf5Var = this.I4;
        if (uf5Var != null && !this.M4 && uf5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        uf5 uf5Var2 = this.I4;
        if (uf5Var2 != null) {
            uf5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        jd5 jd5Var = this.L4;
        if (jd5Var != null) {
            jd5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = xtb.Bh;
            iArr[0] = xtb.w0(null, i2, false);
            iArr[1] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.Ch, false), xtb.w0(null, xtb.qh, false));
            iArr[2] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.bh, false), xtb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = xtb.w0(null, xtb.Ah, false);
            iArr[1] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.ph, false), xtb.w0(null, xtb.qh, false));
            iArr[2] = xtb.w0(null, xtb.oh, false);
        } else if (i == 1) {
            iArr[0] = xtb.w0(null, xtb.xh, false);
            iArr[1] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.sh, false), xtb.w0(null, xtb.th, false));
            iArr[2] = xtb.w0(null, xtb.rh, false);
        } else if (c1(i)) {
            iArr[0] = xtb.w0(null, xtb.bi, false);
            iArr[1] = xtb.w0(null, xtb.ci, false);
            iArr[2] = xtb.w0(null, xtb.di, false);
        } else {
            int i3 = xtb.Bh;
            iArr[0] = xtb.w0(null, i3, false);
            iArr[1] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.Dh, false), xtb.w0(null, xtb.Eh, false));
            iArr[2] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.bh, false), xtb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = lo2.f(0.5f, xtb.w0(null, xtb.Zh, false), xtb.w0(null, xtb.bi, false));
        } else if (i == 1) {
            iArr[3] = lo2.f(0.75f, xtb.w0(null, xtb.sh, false), lo2.f(0.5f, xtb.w0(null, xtb.wh, false), xtb.w0(null, xtb.yh, false)));
        } else {
            iArr[3] = lo2.f(0.5f, xtb.w0(null, xtb.Ah, false), xtb.w0(null, xtb.zh, false));
        }
    }

    public final void Q0(me2 me2Var) {
        me2 me2Var2;
        if (me2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            za5 za5Var = this.P3;
            if (za5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            mc5 mc5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    mc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                nf5 nf5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (me2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        fe5 fe5Var = (fe5) arrayList3.get(i2);
                        ld5 ld5Var = fe5Var.c;
                        if (ld5Var != null) {
                            ld5Var.setRenderer(null);
                            jd5 jd5Var = fe5Var.d;
                            if (jd5Var != null) {
                                jd5Var.setRenderer(null);
                            }
                            ld5 ld5Var2 = fe5Var.e;
                            if (ld5Var2 != null) {
                                ld5Var2.setRenderer(null);
                            }
                            arrayList.add(fe5Var.x);
                            fe5Var.b(false);
                            fe5Var.animate().alpha(0.0f).setListener(new wb5(this, fe5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    nf5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        fe5 fe5Var2 = (fe5) arrayList3.get(i3);
                        if (fe5Var2.e != null && ((me2Var2 = fe5Var2.x) == null || !me2Var2.equals(me2Var))) {
                            arrayList.add(fe5Var2.x);
                            fe5Var2.b(false);
                            jd5 jd5Var2 = fe5Var2.d;
                            if (jd5Var2 != null) {
                                jd5Var2.setRenderer(null);
                            }
                            ld5 ld5Var3 = fe5Var2.c;
                            if (ld5Var3 != null) {
                                ld5Var3.setRenderer(null);
                            }
                            fe5Var2.animate().alpha(0.0f).setListener(new wb5(this, fe5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    nf5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        ol.d3(new ji4(this, arrayList, (byte) 20));
                    }
                }
                ViewTreeObserver viewTreeObserver = mc5Var.getViewTreeObserver();
                hq1 hq1Var = new hq1(this, me2Var, !za5Var.b);
                this.e4 = hq1Var;
                viewTreeObserver.addOnPreDrawListener(hq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                mc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (me2Var != null) {
                va5 va5Var = this.a4;
                if (va5Var.getVisibility() != 0) {
                    va5Var.setVisibility(0);
                    kd5 kd5Var = this.d4;
                    kd5Var.G(va5Var, false);
                    this.h2 = true;
                    if (!za5Var.b) {
                        ArrayList arrayList4 = kd5Var.e;
                        v86 v86Var = (v86) va5Var.getLayoutManager();
                        if (v86Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((me2) arrayList4.get(i)).equals(me2Var)) {
                                    v86Var.g1(i, ol.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = mc5Var.getViewTreeObserver();
                    z zVar = new z(this, me2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                za5Var.h(me2Var);
                ol.W3(va5Var);
            } else if (mc5Var.getVisibility() != 0) {
                mc5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = mc5Var.getViewTreeObserver();
                bc5 bc5Var = new bc5(this, (byte) 0);
                this.e4 = bc5Var;
                viewTreeObserver3.addOnPreDrawListener(bc5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = mc5Var.getViewTreeObserver();
                bc5 bc5Var2 = new bc5(this, (byte) 1);
                this.e4 = bc5Var2;
                viewTreeObserver4.addOnPreDrawListener(bc5Var2);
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
        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !ne2.t0(M0)) {
            TLRPC.ChatFull N0 = zg7.s1(i2).N0(U0());
            String K = ne2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = ny6.o(zg7.s1(i2).N2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = zg7.l1(this.O2);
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
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new y95(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            za5 za5Var = this.P3;
            if (za5Var.b) {
                return za5Var.getUndoView();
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
            yd5 yd5Var = this.R1;
            if (yd5Var != null) {
                yd5Var.H0(this.j1.a, le2Var.h(false));
            }
            this.D1.setTitleRightMargin(ol.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            lc5 lc5Var = this.K1;
            if (lc5Var != null && lc5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, xtb.w0(null, xtb.uh, false), 0.3f, false, pf6.M0(2131743002, null), false, true);
                F1(true);
                if (ne2.W(this.O2)) {
                    i = 2131743119;
                } else {
                    i = 2131743018;
                }
                this.n3.setText(pf6.M0(i, null));
                mc5 mc5Var = this.F1;
                mc5Var.setVisibility(0);
                r7 r7Var = this.Y2;
                r7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mc5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mc5Var, View.TRANSLATION_Y, ol.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(lc5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(lc5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(lc5Var, property, 0.0f);
                ura uraVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(uraVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(uraVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(uraVar, property, 0.0f);
                ura uraVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(uraVar2, property2, 0.0f), ObjectAnimator.ofFloat(uraVar2, property3, 0.0f), ObjectAnimator.ofFloat(uraVar2, property, 0.0f), ObjectAnimator.ofFloat(r7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(j63.g);
                animatorSet.addListener(new cc5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = zg7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                pd[] pdVarArr = {new pd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                le2 le2Var = this.P2;
                invitetogroupcall.call = le2Var.h(le2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new da5(this, j, pdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    ol.e3(new ea5(this, pdVarArr, sendRequest, (byte) 0), 500L);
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
        int i7 = es7.v2;
        mc5 mc5Var = this.F1;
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
                        ve4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    ol.e3(new r95(this, (byte) 3), 3000L);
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
                int childCount = mc5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = mc5Var.getChildAt(i10);
                    if (childAt instanceof uf5) {
                        ((uf5) childAt).a(true, false);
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
                                ArrayList arrayList = zg7.s1(k5Var.a).y;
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
                                TLRPC.User X1 = zg7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || mhc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = zg7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !ne2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == es7.x2) {
            za5 za5Var = this.P3;
            if (za5Var.b && this.P2 != null) {
                boolean c = za5Var.c();
                le2 le2Var3 = this.P2;
                if (le2Var3 != null && za5Var.b && (me2Var = za5Var.e) != null && le2Var3.d.f(t87.B1(me2Var.a.peer)) == null) {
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
                        if (this.P2.P.g(t87.B1(me2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = me2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && za5Var.d != t87.B1(groupCallParticipant3.peer)) {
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
            za5Var.setVisibleParticipant(true);
            H1();
        } else if (i == es7.Q4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == es7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (ne2.W(this.O2)) {
                        M0 = pf6.M0(2131743090, null);
                    } else {
                        M0 = pf6.M0(2131742957, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = z00.k(new StringBuilder(pf6.M0(2131751062, null)), "\n", str);
                } else if (ne2.W(this.O2)) {
                    M0 = pf6.M0(2131743116, null);
                } else {
                    M0 = pf6.M0(2131743008, null);
                }
                AlertDialog$Builder K = qj.K(getContext(), pf6.M0(2131742944, null), M0);
                K.i(new x95(this, (byte) 1));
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
            long B1 = t87.B1(this.q2);
            le2 le2Var4 = this.P2;
            if (le2Var4 != null && chatFull.id == (-B1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) le2Var4.d.f(B1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                ol.W3(mc5Var);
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
                            String M03 = pf6.M0(i5, null);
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
            int childCount2 = mc5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                pd9 H = mc5Var.H(mc5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof uf5) {
                        uf5 uf5Var = (uf5) view;
                        if (uf5Var.getParticipant() != null) {
                            uf5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == es7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = t87.B1(this.q2);
            if (this.P2 != null && B12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(B12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                ol.W3(mc5Var);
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
                            String M04 = pf6.M0(i3, null);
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
            ol.W3(mc5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = zg7.s5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            ol.W3(mc5Var);
        } else if (i == es7.y2) {
            vb5 vb5Var = this.p2;
            if (vb5Var != null) {
                vb5Var.a(true, true);
            }
            z1();
        } else if (i == es7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            sc5 sc5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            sc5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        mh5 mh5Var = this.u3;
        if (mh5Var != null) {
            mh5Var.dismiss();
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

    public final void e1(LaunchActivity launchActivity, le2 le2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ke2 ke2Var;
        if (view instanceof ld5) {
            Q0(((ld5) view).getParticipant());
        } else if (view instanceof uf5) {
            v1((uf5) view);
        } else {
            boolean z2 = view instanceof md5;
            Collection collection = null;
            zc5 zc5Var = this.E1;
            if (z2) {
                md5 md5Var = (md5) view;
                if (md5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - zc5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - zc5Var.n);
                        } else {
                            int i3 = i - zc5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - zc5Var.s);
                            } else {
                                int i4 = i - zc5Var.f;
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
                                    cy5 I = cy5.I(this.c, this.H0, md5Var);
                                    I.l(2131232137, pf6.M0(2131749206, null), new Runnable(this) {
                                        public final ed5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ke2 ke2Var2 = ke2Var;
                                            final ed5 ed5Var = this.b;
                                            ed5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ed5 ed5Var2 = ed5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ed5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ed5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    le2 le2Var2 = ed5Var.P2;
                                                    if (le2Var2 != null) {
                                                        ke2Var2.b = false;
                                                        le2Var2.k.put(l2, ke2Var2);
                                                        ed5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ed5 ed5Var2 = ed5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ed5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ed5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                                    zg7.s1(ed5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    le2 le2Var3 = ed5Var.P2;
                                                    if (le2Var3 != null) {
                                                        le2Var3.j.remove(l2);
                                                        ed5Var.P2.n.remove(l2);
                                                        ed5Var.P2.k.remove(l2);
                                                        ed5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ke2Var.a());
                                    I.b(2131232336, pf6.M0(2131749217, null), new Runnable(this) {
                                        public final ed5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ke2 ke2Var2 = ke2Var;
                                            final ed5 ed5Var = this.b;
                                            ed5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ed5 ed5Var2 = ed5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ed5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ed5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    le2 le2Var2 = ed5Var.P2;
                                                    if (le2Var2 != null) {
                                                        ke2Var2.b = false;
                                                        le2Var2.k.put(l2, ke2Var2);
                                                        ed5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            ed5 ed5Var2 = ed5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ed5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        ed5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                                    zg7.s1(ed5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    le2 le2Var3 = ed5Var.P2;
                                                    if (le2Var3 != null) {
                                                        le2Var3.j.remove(l2);
                                                        ed5Var.P2.n.remove(l2);
                                                        ed5Var.P2.k.remove(l2);
                                                        ed5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(xtb.c0(ol.M(8.0f), ol.M(8.0f), this.s2.getColor()));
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
                    bundle.putLong("user_id", md5Var.getUser().id);
                    if (md5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == zc5Var.x) {
                if (ne2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ne2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = zg7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    le2 le2Var2 = this.P2;
                    mh5 mh5Var = new mh5(context, i5, chat2, N0, le2Var2.d, le2Var2.n);
                    this.u3 = mh5Var;
                    mh5Var.setOnDismissListener(new x95(this, (byte) 3));
                    mh5 mh5Var2 = this.u3;
                    mh5Var2.W1 = new ia5(this);
                    mh5Var2.show();
                }
            } else if (i == zc5Var.y) {
                le2 le2Var3 = this.P2;
                if (le2Var3 != null && le2Var3.b != null) {
                    thc thcVar = new thc(launchActivity, this.a, new v73());
                    le2 le2Var4 = this.P2;
                    if (le2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(le2Var4.e).map(new w00((byte) 8)).collect(Collectors.toSet());
                    }
                    thcVar.o2.addAll(collection);
                    thcVar.a1(false, true);
                    thcVar.n2 = new r95(this, (byte) 9);
                    thcVar.a1(false, true);
                    thcVar.p2 = new gg2(this, le2Var, (byte) 25);
                    thcVar.show();
                }
            } else if (i == zc5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        es7.e().k(es7.E2, new Object[0]);
        me5.k(getContext());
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
            ((fe5) arrayList.get(i)).j(false);
        }
        kc5 kc5Var = this.A1;
        e2d e2dVar = kc5Var.w;
        if (e2dVar != null) {
            e2dVar.b(false);
        }
        kc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        va5 va5Var = this.a4;
        if (va5Var.getVisibility() == 0) {
            this.d4.G(va5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((fe5) arrayList.get(i)).j(true);
        }
        kc5 kc5Var = this.A1;
        e2d e2dVar = kc5Var.w;
        if (e2dVar != null) {
            e2dVar.b(true);
        }
        kc5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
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
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new wrc(this, pdVar, exportgroupcallinvite, (byte) 1));
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(xtb.w0(null, xtb.Fh, false));
            }
            r7 r7Var = this.X2;
            if (r7Var != null) {
                int i = xtb.Yg;
                r7Var.O(xtb.w0(null, i, false), false);
                r7Var.O(xtb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(xtb.w0(null, xtb.Vg, false));
            }
            int w0 = xtb.w0(null, xtb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, xtb.w0(null, xtb.mh, false));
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
                M0 = zg7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = zg7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                    tr5 tr5Var = this.W3;
                    if (tr5Var == null || !tr5Var.g()) {
                        TLRPC.User f = ygc.h(k5Var.a).f();
                        tr5 tr5Var2 = new tr5(0, true, true);
                        this.W3 = tr5Var2;
                        tr5Var2.I = true;
                        tr5Var2.S = true;
                        tr5Var2.H = true;
                        tr5Var2.K = true;
                        tr5Var2.T = true;
                        tr5Var2.a = this.X1.N().getLastFragment();
                        tr5 tr5Var3 = this.W3;
                        oc5 oc5Var = new oc5(this, j);
                        this.X3 = oc5Var;
                        tr5Var3.b = oc5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        tr5Var3.n(z, new r95(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = qj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = pf6.M0(2131743406, null);
                    } else {
                        M02 = pf6.M0(2131751416, null);
                    }
                    String str7 = M02;
                    final pd pdVar = alertDialog$Builder.a;
                    pdVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131743034;
                    } else {
                        i15 = 2131751419;
                    }
                    pdVar.U = pf6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (zg7.s1(i20).N0(j2) == null) {
                            zg7.s1(i20).d3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = xtb.Yg;
                    vub.X(editText2, i21, null);
                    if (i19 > 0) {
                        M03 = pf6.M0(2131743406, null);
                    } else {
                        M03 = pf6.M0(2131751416, null);
                    }
                    editText2.setHint(M03);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(xtb.T(context));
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
                    numberTextView.setTextColor(xtb.w0(null, xtb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (pf6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, tye.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (pf6.a0) {
                        i18 = ol.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = ol.M(8.0f);
                    if (pf6.a0) {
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
                    alertDialog$Builder.j(pf6.M0(2131745661, null), sfVar);
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    pdVar.O = new df(editText2, (byte) 1);
                    frameLayout3.addView(editText2, tye.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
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
                    pdVar.j(xtb.w0(null, xtb.lh, false));
                    pdVar.show();
                    pdVar.o(xtb.w0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = qj.a;
                    if (uh3.D(j)) {
                        TLRPC.User X1 = zg7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = zg7.s1(i22).M0(Long.valueOf(-j)).title;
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
                    String M04 = pf6.M0(i10, r15);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = M04;
                    LinearLayout j3 = dn9.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = xtb.Yg;
                    vub.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (pf6.a0) {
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
                    editText3.setHint(pf6.M0(i13, str5));
                    editText3.setBackground(xtb.T(context2));
                    editText3.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        vub.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (pf6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(pf6.M0(2131748775, null));
                        editText.setBackground(xtb.T(context2));
                        editText.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
                    } else {
                        editText = null;
                    }
                    ol.F3(editText3);
                    j3.addView(editText3, tye.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, tye.t(-1, -2, 0, 23, 12, 23, 21));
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
                    alertDialog$Builder2.j(pf6.M0(2131745661, null), nfVar);
                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                    pdVar2.O = new of(editText3, editText4, (byte) 0);
                    pdVar2.j(xtb.w0(null, xtb.lh, false));
                    pdVar2.show();
                    pdVar2.o(xtb.w0(null, i23, false));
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
                int i24 = xtb.gh;
                pd pdVar3 = alertDialog$Builder3.a;
                pdVar3.J = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = xtb.Yg;
                vub.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (pf6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                oc0 oc0Var = new oc0((stb) null);
                oc0Var.s(ol.M(12.0f));
                af0 af0Var = new af0(getContext());
                af0Var.setRoundRadius(ol.M(20.0f));
                if (pf6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(af0Var, tye.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                oc0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    af0Var.g(user, oc0Var);
                    str = mhc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    af0Var.g(chat, oc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                jg4.w(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (pf6.a0) {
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
                        textView3.setText(pf6.M0(2131743059, null));
                        dn9.r(null, null, 2131743060, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(pf6.M0(2131742983, null));
                        if (ne2.W(this.O2)) {
                            dn9.r(null, null, 2131743102, new Object[]{str, str2}, textView2);
                        } else {
                            dn9.r(null, null, 2131742984, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(pf6.M0(2131743040, null));
                    dn9.r(null, null, 2131743041, new Object[]{str, str2}, textView2);
                }
                boolean z3 = pf6.a0;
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
                frameLayout4.addView(textView3, tye.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (pf6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, tye.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(pf6.M0(2131742949, null), new x54(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(pf6.M0(2131743042, null), new nt0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(pf6.M0(2131752562, r12), r12);
                pdVar3.j(xtb.w0(r12, xtb.lh, false));
                pdVar3.show();
                if (i == 2 && (textView = (TextView) pdVar3.c(-1)) != null) {
                    vub.X(textView, xtb.mh, r12);
                }
            }
        }
    }

    public final void n1(boolean r18, defpackage.uf5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed5.n1(boolean, uf5):void");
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
        mc5 mc5Var = this.F1;
        if (mc5Var.getVisibility() == 0) {
            ol.W3(mc5Var);
        }
        va5 va5Var = this.a4;
        if (va5Var.getVisibility() == 0) {
            ol.W3(va5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((fe5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        vb5 vb5Var = this.p2;
        if (vb5Var != null) {
            vb5Var.a(false, false);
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
            ((fe5) arrayList.get(i)).j(true);
        }
        vb5 vb5Var = this.p2;
        if (vb5Var != null && VoIPService.getSharedInstance() != null) {
            vb5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        za5 za5Var = this.P3;
        if (za5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = za5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = xtb.ah;
        int w0 = xtb.w0(null, i3, false);
        int i4 = xtb.Xg;
        int S0 = ol.S0(f, 1.0f, w0, xtb.w0(null, i4, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = ol.S0(max, 1.0f, xtb.w0(null, i3, false), xtb.w0(null, i4, false));
        int S02 = ol.S0(f, 1.0f, xtb.w0(null, xtb.bh, false), xtb.w0(null, xtb.kh, false));
        sc5 sc5Var = this.e2;
        if (sc5Var != null) {
            sc5Var.j = S02;
            tb tbVar = sc5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        mc5 mc5Var = this.F1;
        mc5Var.setGlowColor(S02);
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
        int S03 = ol.S0(f, 1.0f, xtb.w0(null, xtb.uh, false), xtb.w0(null, xtb.vh, false));
        this.p1.a(S03, S03);
        int S04 = ol.S0(f, 1.0f, xtb.w0(null, xtb.ch, false), xtb.w0(null, xtb.fh, false));
        int S05 = ol.S0(f, 1.0f, xtb.w0(null, xtb.dh, false), xtb.w0(null, xtb.ih, false));
        int v0 = xtb.v0(xtb.Fi, this.H0);
        int childCount = mc5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = mc5Var.getChildAt(i6);
            if (childAt instanceof of5) {
                of5 of5Var = (of5) childAt;
                if (b1()) {
                    of5Var.a(v0, v0);
                } else {
                    of5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof uf5;
                xb5 xb5Var = this.D1;
                if (z) {
                    uf5 uf5Var = (uf5) childAt;
                    if (xb5Var.getTag() != null) {
                        i2 = xtb.ih;
                    } else {
                        i2 = xtb.dh;
                    }
                    uf5Var.f(i2, S05);
                } else if (childAt instanceof md5) {
                    md5 md5Var = (md5) childAt;
                    if (xb5Var.getTag() != null) {
                        i = xtb.ih;
                    } else {
                        i = xtb.dh;
                    }
                    md5Var.a(i, S05);
                }
            }
        }
        this.b.invalidate();
        mc5Var.invalidate();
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
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(uq3Var, (byte) 0), new aa5(this, (byte) 0));
    }

    public final void r1(float f) {
        mc5 mc5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        pd9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        le2 le2Var = this.P2;
        if (le2Var != null && (mc5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(t87.B1(this.q2))) != null) {
            za5 za5Var = this.P3;
            if (!za5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = mc5Var.L(indexOf + this.E1.d)) != null) {
                    View view = L.a;
                    if (view instanceof uf5) {
                        ((uf5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    va5 va5Var = this.a4;
                    if (i >= va5Var.getChildCount()) {
                        break;
                    }
                    jd5 jd5Var = (jd5) va5Var.getChildAt(i);
                    if (t87.B1(jd5Var.getParticipant().peer) == t87.B1(groupCallParticipant.peer)) {
                        jd5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            za5Var.i(groupCallParticipant, f * 15.0f);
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
        mc5 mc5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).topMargin));
        float M2 = f - ol.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        za5 za5Var = this.P3;
        ta5 ta5Var = this.U2;
        qa5 qa5Var = this.T2;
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
            qa5Var.setScaleX(Math.max(0.9f, v));
            qa5Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            qa5Var.setAlpha((1.0f - za5Var.c) * Math.max(0.0f, f3));
            ta5Var.setScaleX(Math.max(0.9f, v));
            ta5Var.setScaleY(Math.max(0.9f, v));
            ta5Var.setAlpha((1.0f - za5Var.c) * Math.max(0.0f, f3));
        } else {
            qa5Var.setScaleX(1.0f);
            qa5Var.setScaleY(1.0f);
            qa5Var.setAlpha(1.0f - za5Var.c);
            ta5Var.setScaleX(1.0f);
            ta5Var.setScaleY(1.0f);
            ta5Var.setAlpha(1.0f - za5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(44.0f)) - f4));
        sb5 sb5Var = this.G1;
        if (sb5Var != null) {
            sb5Var.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            gk5 gk5Var = new gk5(8, null, getContext(), true);
            this.b2 = gk5Var;
            gk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, tye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ne2.W(this.O2);
            gk5 gk5Var2 = this.b2;
            if (W) {
                gk5Var2.setText(pf6.M0(2131743103, null));
            } else {
                gk5Var2.setText(pf6.M0(2131742985, null));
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
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(uq3Var, (byte) 0), new aa5(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed5.y0(boolean):void");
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
        nsc nscVar = this.q1;
        nsc nscVar2 = this.m1;
        nsc nscVar3 = this.o1;
        nsc nscVar4 = this.l1;
        nsc nscVar5 = this.n1;
        nsc nscVar6 = this.p1;
        nsc nscVar7 = this.r1;
        boolean z11 = true;
        ma5 ma5Var = this.k1;
        boolean z12 = false;
        if (le2Var != null && !le2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(t87.B1(this.q2));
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
            ma5Var.c(nscVar7, true, z);
            ma5Var.c(nscVar6, true, z);
            ma5Var.c(nscVar5, z8, z);
            ma5Var.c(nscVar4, z12, z);
            ma5Var.c(nscVar3, z7, z);
            ma5Var.c(nscVar2, z9, z);
            ma5Var.c(nscVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        ma5Var.c(nscVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        ma5Var.c(nscVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        ma5Var.c(nscVar3, z11, z);
        ma5Var.c(nscVar5, false, z);
        ma5Var.c(nscVar4, false, z);
        ma5Var.c(nscVar2, false, z);
        ma5Var.c(nscVar, false, z);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(ld5 ld5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (ld5Var.getRenderer() == null) {
                    ld5Var.setRenderer(fe5.c(this.N3, this.P3, ld5Var, null, null, ld5Var.getParticipant(), this.P2, this));
                }
            } else if (ld5Var.getRenderer() != null) {
                ld5Var.getRenderer().setPrimaryView(null);
                ld5Var.setRenderer(null);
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
        TLRPC.Chat M02 = zg7.s1(k5Var.a).M0(Long.valueOf(U0()));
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(t87.B1(this.q2));
        le2 le2Var4 = this.P2;
        a8 a8Var4 = this.d3;
        if (le2Var4 != null && !le2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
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
            i2 = 2131742918;
        } else {
            i2 = 2131742919;
        }
        a8Var4.setSubtext(pf6.M0(i2, null));
        le2 le2Var5 = this.P2;
        if (le2Var5 != null && !le2Var5.k() && DictationAsr.J()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var5 = this.e3;
        a8Var5.setVisibility(i3);
        boolean a = tc6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744951;
        } else {
            i4 = 2131744952;
        }
        a8Var5.setSubtext(pf6.M0(i4, null));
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
            ad5 ad5Var = this.S2;
            ad5Var.f = z4;
            ad5Var.d = 1.0f;
            ad5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            r95 r95Var = this.t3;
            if (z5) {
                if (r95Var == null) {
                    r95 r95Var2 = new r95(this, (byte) 6);
                    this.t3 = r95Var2;
                    ol.e3(r95Var2, 1000L);
                }
                a8Var8.setText(pf6.M0(2131742961, null));
            } else {
                if (r95Var != null) {
                    ol.r(r95Var);
                    this.t3 = null;
                }
                a8Var8.setText(pf6.M0(2131742986, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                a8Var9.j(pf6.M0(2131743072, null), 2131232361, null);
            } else {
                a8Var9.j(pf6.M0(2131743074, null), 2131232360, null);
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
                    a8Var9.j(pf6.M0(2131743072, null), 2131232361, null);
                    a8Var9.setContentDescription(pf6.M0(2131743072, null));
                } else {
                    a8Var9.j(pf6.M0(2131743074, null), 2131232360, null);
                    a8Var9.setContentDescription(pf6.M0(2131743074, null));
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
            long B1 = t87.B1(this.q2);
            boolean D = uh3.D(B1);
            int i7 = k5Var.a;
            if (D) {
                M0 = zg7.s1(i7).X1(Long.valueOf(B1));
            } else {
                M0 = zg7.s1(i7).M0(Long.valueOf(-B1));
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
