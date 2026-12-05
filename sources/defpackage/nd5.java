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
public final class nd5 extends ly0 implements nt7, VoIPService.StateListener, sa4 {
    public static nd5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final tc5 A1;
    public final u89 A2;
    public float A3;
    public boolean A4;
    public final vn B1;
    public boolean B2;
    public md5 B3;
    public boolean B4;
    public final bb5 C1;
    public final el0 C2;
    public md5 C3;
    public RenderNode C4;
    public final gc5 D1;
    public final el0 D2;
    public long D3;
    public float D4;
    public final id5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final vc5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final bc5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final wb5 H4;
    public final zb5 I1;
    public final Matrix I2;
    public int I3;
    public cg5 I4;
    public final gta J1;
    public final Paint J2;
    public float J3;
    public ud5 J4;
    public final uc5 K1;
    public float K2;
    public int K3;
    public ne5 K4;
    public final gta L1;
    public float L2;
    public boolean L3;
    public sd5 L4;
    public final dd5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final vg4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public le2 P2;
    public final ib5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final ob5 Q3;
    public qc5 Q4;
    public final he5 R1;
    public final String R2;
    public final cc5 R3;
    public int R4;
    public final int S1;
    public final jd5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final za5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final cb5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public bs5 W3;
    public int W4;
    public LaunchActivity X1;
    public final s7 X2;
    public yc5 X3;
    public int X4;
    public final UndoView[] Y1;
    public final s7 Y2;
    public int Y3;
    public int Y4;
    public final l5 Z1;
    public final s7 Z2;
    public boolean Z3;
    public int Z4;
    public boolean a2;
    public final b8 a3;
    public final eb5 a4;
    public int a5;
    public pk5 b2;
    public final b8 b3;
    public final td9 b4;
    public int b5;
    public pk5 c2;
    public final b8 c3;
    public final vf5 c4;
    public int c5;
    public int d2;
    public final b8 d3;
    public final td5 d4;
    public int d5;
    public bd5 e2;
    public final b8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final ed6 f3;
    public final gf1 f4;
    public int f5;
    public nc5 g2;
    public final gd6 g3;
    public boolean g4;
    public int g5;
    public final kb5 h1;
    public boolean h2;
    public final dd6 h3;
    public final ArrayList h4;
    public final rc5 h5;
    public final pa5 i1;
    public long i2;
    public final b8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final b8 j3;
    public final aa5 j4;
    public Integer j5;
    public final va5 k1;
    public boolean k2;
    public final b8 k3;
    public final ab5 k4;
    public final dn0 k5;
    public final cuc l1;
    public final RectF l2;
    public final b8 l3;
    public final ho3 l4;
    public final dn0 l5;
    public final cuc m1;
    public boolean m2;
    public final b8 m3;
    public final aa5 m4;
    public final ta4 m5;
    public final cuc n1;
    public boolean n2;
    public final b8 n3;
    public final LongSparseIntArray n4;
    public final dn0 n5;
    public final cuc o1;
    public float o2;
    public final b8 o3;
    public final mb5 o4;
    public final cuc p1;
    public ec5 p2;
    public final b8 p3;
    public final jb5 p4;
    public final cuc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final cuc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final wa5 s1;
    public final Paint s2;
    public final cbd s3;
    public final u89 s4;
    public final Paint t1;
    public final ArrayList t2;
    public aa5 t3;
    public byte t4;
    public final vb5 u1;
    public final ArrayList u2;
    public vh5 u3;
    public boolean u4;
    public final ub5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final sb5 w1;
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
    public za9 z1;
    public final u89 z2;
    public final md5[] z3;
    public final fb5 z4;

    public nd5(final LaunchActivity launchActivity, k5 k5Var, le2 le2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((hvb) null, (Context) launchActivity, true, true);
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
        this.s3 = new cbd(new aa5(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new md5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new gf1();
        this.h4 = new ArrayList();
        this.j4 = new aa5(this, (byte) 0);
        this.k4 = new ab5(this);
        this.l4 = new ho3((byte) 13);
        this.m4 = new aa5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new rc5(this);
        j63 j63Var = j63.f;
        this.k5 = new dn0(2, this, j63Var, 350L);
        this.l5 = new dn0(3, this, j63Var, 220L, true);
        this.m5 = new ta4(4, this, j63Var, 350L);
        final nd5 nd5Var = this;
        nd5Var.n5 = new dn0(5, this, j63Var, 350L);
        pl.T(nd5Var.getWindow());
        nd5Var.Q0 = true;
        nd5Var.j1 = k5Var;
        nd5Var.P2 = le2Var;
        nd5Var.N2 = inputPeer;
        nd5Var.O2 = chat;
        nd5Var.R2 = str;
        nd5Var.a = k5Var.a;
        nd5Var.Q2 = z;
        nd5Var.H0 = new v73();
        nd5Var.O0 = true;
        nd5Var.P0 = true;
        nd5Var.S1 = kh7.s1(nd5Var.a).n4.F.f();
        nd5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        nd5Var.x0 = new lb5(nd5Var);
        nd5Var.r = true;
        nd5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            nd5Var.getWindow().setNavigationBarColor(-16777216);
        }
        nd5Var.s = true;
        nd5Var.E0 = -1;
        nd5Var.H4 = new wb5(nd5Var);
        nd5Var.setOnDismissListener(new ga5(nd5Var, (byte) 0));
        nd5Var.o0 = (byte) 75;
        id5 id5Var = new id5(nd5Var, launchActivity);
        nd5Var.E1 = id5Var;
        wi2 wi2Var = new wi2(true);
        int i2 = lvb.hh;
        wi2Var.b(lvb.u0(i2));
        wi2Var.d();
        gc5 gc5Var = new gc5(nd5Var, launchActivity, wi2Var);
        nd5Var.D1 = gc5Var;
        gc5Var.setSubtitle("");
        gc5Var.getSubtitleTextView().setVisibility(0);
        gc5Var.u();
        gc5Var.getAdditionalSubtitleTextView().setPadding(pl.M(24.0f), 0, 0, 0);
        pl.S3(1.0f, gc5Var.getAdditionalSubtitleTextView(), nd5Var.i4, false);
        gc5Var.getAdditionalSubtitleTextView().setTextColor(lvb.u0(i2));
        int i3 = lvb.ch;
        jwb.l(gc5Var, 6, i3, null);
        gc5Var.setBackButtonImage(2131231246);
        gc5Var.setOccupyStatusBar(false);
        gc5Var.setAllowOverlayTitle(false);
        int i4 = lvb.Yg;
        jwb.l(gc5Var, 1, i4, null);
        jwb.l(gc5Var, 3, lvb.z8, null);
        jwb.c(gc5Var, i4);
        jwb.l(gc5Var, 6, i3, null);
        gc5Var.setActionBarMenuOnItemClick(new oc5(nd5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            nd5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                nd5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                nd5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                nd5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new ba5(nd5Var, (byte) 2);
        k5Var.c().b(nd5Var, rt7.x2);
        k5Var.c().b(nd5Var, rt7.O0);
        k5Var.c().b(nd5Var, rt7.V);
        k5Var.c().b(nd5Var, rt7.w1);
        k5Var.c().b(nd5Var, rt7.C2);
        k5Var.c().b(nd5Var, rt7.G0);
        k5Var.c().b(nd5Var, rt7.l0);
        k5Var.c().b(nd5Var, 2);
        k5Var.c().b(nd5Var, rt7.A2);
        k5Var.c().b(nd5Var, rt7.z2);
        k5Var.c().b(nd5Var, rt7.V3);
        rt7.e().b(nd5Var, rt7.S4);
        rt7.e().b(nd5Var, rt7.E2);
        nd5Var.U1 = launchActivity.getResources().getDrawable(2131232752).mutate();
        u89 u89Var = new u89(2131624342, pl.M(46.0f), pl.M(46.0f), true, null);
        nd5Var.z2 = u89Var;
        nd5Var.A2 = new u89(2131624045, pl.M(46.0f), pl.M(46.0f), true, null);
        tc5 tc5Var = new tc5(nd5Var, launchActivity);
        nd5Var.A1 = tc5Var;
        nd5Var.b = tc5Var;
        tc5Var.setClipToPadding(false);
        nd5Var.b.setFocusable(true);
        nd5Var.b.setFocusableInTouchMode(true);
        nd5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = nd5Var.b;
        int i5 = nd5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        nd5Var.b.setKeepScreenOn(true);
        nd5Var.b.setClipChildren(false);
        nd5Var.O1 = new ImageReceiver(nd5Var.b);
        if (inputPeer != null) {
            gta gtaVar = new gta(launchActivity);
            nd5Var.J1 = gtaVar;
            gtaVar.setGravity(17);
            gtaVar.setTextColor(-1);
            gtaVar.setTypeface(pl.o());
            gtaVar.setTextSize(18);
            gtaVar.k(ag6.L0(2131743028));
            nd5Var.b.addView(gtaVar, j0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            uc5 uc5Var = new uc5(nd5Var, launchActivity);
            nd5Var.K1 = uc5Var;
            uc5Var.setGravity(17);
            uc5Var.setTextColor(-1);
            uc5Var.setTypeface(pl.o());
            uc5Var.setTextSize(60);
            nd5Var.b.addView(uc5Var, j0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            gta gtaVar2 = new gta(launchActivity);
            nd5Var.L1 = gtaVar2;
            gtaVar2.setGravity(17);
            gtaVar2.setTextColor(-1);
            gtaVar2.setTypeface(pl.o());
            gtaVar2.setTextSize(18);
            nd5Var.b.addView(gtaVar2, j0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        vc5 vc5Var = new vc5(nd5Var, launchActivity);
        nd5Var.F1 = vc5Var;
        vc5Var.setClipToPadding(false);
        vc5Var.setClipChildren(false);
        dd5 dd5Var = new dd5(nd5Var);
        nd5Var.M1 = dd5Var;
        dd5Var.o = j63Var;
        dd5Var.d = (short) 350;
        dd5Var.c = (short) 350;
        dd5Var.e = (short) 350;
        dd5Var.C = false;
        vc5Var.setItemAnimator(dd5Var);
        vc5Var.setOnScrollListener(new wc5(nd5Var));
        vc5Var.setVerticalScrollBarEnabled(false);
        nd5Var.getContext();
        vg4 vg4Var = new vg4(q5 ? 6 : 2, vc5Var);
        nd5Var.N1 = vg4Var;
        vc5Var.setLayoutManager(vg4Var);
        pa5 pa5Var = new pa5(nd5Var);
        nd5Var.i1 = pa5Var;
        vg4Var.O = pa5Var;
        vc5Var.i(new qa5(nd5Var));
        vg4Var.W = false;
        nd5Var.b.addView(vc5Var, j0f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        vc5Var.setAdapter(id5Var);
        vc5Var.setTopBottomSelectorRadius(13);
        jwb.I(lvb.Vg, vc5Var);
        vc5Var.setOnItemClickListener(new bw2(nd5Var, launchActivity, le2Var, (byte) 13));
        vc5Var.setOnItemLongClickListener(new ba5(nd5Var, (byte) 3));
        td9 td9Var = new td9(launchActivity);
        nd5Var.b4 = td9Var;
        nd5Var.b.addView(td9Var, j0f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        vf5 vf5Var = new vf5(le2Var, nd5Var.a, nd5Var);
        nd5Var.c4 = vf5Var;
        td9Var.setAdapter(vf5Var);
        v95 v95Var = new v95(6, false);
        td9Var.setLayoutManager(v95Var);
        v95Var.O = new sa5(nd5Var);
        td9Var.setOnItemClickListener(new hd9(nd5Var) {
            public final nd5 b;

            {
                this.b = nd5Var;
            }

            @Override
            public final void c(int i6, View view) {
                byte b = r2;
                nd5 nd5Var2 = this.b;
                switch (b) {
                    case 0:
                        sd5 sd5Var = (sd5) view;
                        if (sd5Var.getVideoParticipant() == null) {
                            nd5Var2.Q0(new me2(sd5Var.getParticipant(), false));
                            return;
                        } else {
                            nd5Var2.Q0(sd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ud5 ud5Var = (ud5) view;
                        if (ud5Var.getParticipant() != null) {
                            nd5Var2.Q0(ud5Var.getParticipant());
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
        td9Var.setItemAnimator(new ta5(nd5Var));
        td9Var.setOnScrollListener(new ua5(nd5Var));
        vf5Var.H(td9Var, false, false);
        td9Var.setVisibility(8);
        va5 va5Var = new va5(nd5Var, launchActivity);
        nd5Var.k1 = va5Var;
        int u0 = lvb.u0(lvb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        nd5Var.I2 = new Matrix();
        nd5Var.H2 = new RadialGradient(0.0f, 0.0f, pl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        nd5Var.J2 = paint;
        paint.setShader(nd5Var.H2);
        el0 el0Var = new el0(9);
        nd5Var.C2 = el0Var;
        el0 el0Var2 = new el0(12);
        nd5Var.D2 = el0Var2;
        el0Var.a = pl.M(62.0f) * 0.45454547f;
        el0Var.b = pl.M(72.0f) * 0.45454547f;
        el0Var.b();
        el0Var2.a = pl.M(65.0f) * 0.45454547f;
        el0Var2.b = pl.M(75.0f) * 0.45454547f;
        el0Var2.b();
        int i6 = lvb.zh;
        el0Var.d.setColor(mo2.o(lvb.u0(i6), 38));
        el0Var2.d.setColor(mo2.o(lvb.u0(i6), 76));
        cuc cucVar = new cuc(launchActivity, 50.0f);
        nd5Var.o1 = cucVar;
        cucVar.setCheckable(true);
        cucVar.setTextSize(12);
        va5Var.a(cucVar);
        cucVar.setOnClickListener(new y95(nd5Var, (byte) 6));
        cuc cucVar2 = new cuc(launchActivity, 50.0f);
        nd5Var.n1 = cucVar2;
        cucVar2.setCheckable(true);
        cucVar2.setTextSize(12);
        cucVar2.d(false, false);
        cucVar2.setCrossOffset(-pl.O(3.5f));
        cucVar2.c(2131230929, -1, 0, 1.0f, true, ag6.L0(2131743082), false, false);
        cuc cucVar3 = new cuc(launchActivity, 50.0f);
        nd5Var.l1 = cucVar3;
        cucVar3.setCheckable(true);
        cucVar3.setTextSize(12);
        cucVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        cucVar3.addView((View) imageView, j0f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        u89 u89Var2 = new u89(2131623962, pl.M(24.0f), pl.M(24.0f), true, null);
        nd5Var.s4 = u89Var2;
        imageView.setAnimation(u89Var2);
        cucVar3.setOnClickListener(new y95(nd5Var, (byte) 9));
        va5Var.a(cucVar3);
        cuc cucVar4 = new cuc(launchActivity, 50.0f);
        nd5Var.m1 = cucVar4;
        cucVar4.setCheckable(true);
        cucVar4.setTextSize(12);
        cucVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        nd5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        nd5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        cucVar4.addView(imageView2, j0f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        cucVar4.setOnClickListener(new y95(nd5Var, (byte) 10));
        va5Var.a(cucVar4);
        va5Var.a(cucVar2);
        cuc cucVar5 = new cuc(launchActivity, 50.0f);
        nd5Var.p1 = cucVar5;
        cucVar5.setTextSize(12);
        cucVar5.c(2131230921, -1, lvb.u0(lvb.uh), 0.3f, false, ag6.L0(2131742957), false, false);
        cucVar5.setOnClickListener(new View.OnClickListener(nd5Var) {
            public final nd5 b;

            {
                this.b = nd5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                nd5 nd5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = nd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            nd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                nd5Var2.Y1[0].d(1, false);
                                if (nd5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    ec5 ec5Var = new ec5(nd5Var2, launchActivity3, z2);
                                    nd5Var2.p2 = ec5Var;
                                    ec5Var.setBottomPadding(nd5Var2.b.getPaddingBottom());
                                    nd5Var2.c.addView(nd5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            nd5Var2.G1(true, false);
                            nd5Var2.F1(false);
                            nd5Var2.P2.B();
                            nd5Var2.y0(true);
                            nd5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ib5 ib5Var = nd5Var2.P3;
                        hw3 hw3Var = ib5Var.i0;
                        if (ib5Var.h0) {
                            pl.r(hw3Var);
                        }
                        pl.f3(hw3Var, 3000L);
                        ib5Var.h0 = true;
                        le2 le2Var2 = nd5Var2.P2;
                        if (le2Var2 != null && !le2Var2.k()) {
                            nd5Var2.z1();
                            nd5.g1(launchActivity3, new aa5(nd5Var2, (byte) 5), false, false);
                            return;
                        }
                        nd5Var2.dismiss();
                        return;
                }
            }
        });
        cuc cucVar6 = new cuc(launchActivity, 50.0f);
        nd5Var.q1 = cucVar6;
        cucVar6.setCheckable(true);
        cucVar6.b(true, false);
        cucVar6.setTextSize(12);
        cucVar6.c(2131231191, -1, 0, 1.0f, true, ag6.L0(2131742887), false, false);
        wa5 wa5Var = new wa5(nd5Var, launchActivity);
        nd5Var.s1 = wa5Var;
        wa5Var.setAnimation(u89Var);
        wa5Var.setScaleType(ImageView.ScaleType.CENTER);
        cuc cucVar7 = new cuc(launchActivity, 50.0f);
        nd5Var.r1 = cucVar7;
        cucVar7.setDrawBackground(false);
        cucVar7.setTextSize(12);
        cucVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        cucVar7.addView(wa5Var, j0f.e(50, 50, 49));
        va5Var.a(cucVar7);
        cucVar7.setOnClickListener(new ya5(nd5Var));
        va5Var.a(cucVar6);
        va5Var.a(cucVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        nd5Var.T1 = radialProgressView;
        radialProgressView.setSize(pl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(lvb.u0(lvb.Fh));
        gc5Var.setAlpha(0.0f);
        gc5Var.getBackButton().setScaleX(0.9f);
        gc5Var.getBackButton().setScaleY(0.9f);
        gc5Var.getBackButton().setTranslationX(-pl.M(14.0f));
        gc5Var.getTitleTextView().setTranslationY(pl.M(23.0f));
        gc5Var.getSubtitleTextView().setTranslationY(pl.M(20.0f));
        gc5Var.getAdditionalSubtitleTextView().setTranslationY(pl.M(20.0f));
        s7 s7Var = new s7(launchActivity, (r6) null, lvb.u0(i));
        nd5Var.X2 = s7Var;
        s7Var.setLongClickEnabled(false);
        s7Var.setIcon(2131231250);
        s7Var.setContentDescription(ag6.L0(2131754834));
        s7Var.setSubMenuOpenSide(2);
        s7Var.setDelegate(new ba5(nd5Var, (byte) 5));
        int i7 = lvb.Zg;
        jwb.Q(s7Var, lvb.e0(lvb.u0(i7), 6), null, jwb.M(i7));
        s7Var.setOnClickListener(new y95(nd5Var, (byte) 11));
        s7Var.O(lvb.u0(i), false);
        s7Var.O(lvb.u0(i), true);
        s7 s7Var2 = new s7(launchActivity, (r6) null, lvb.u0(i));
        nd5Var.Y2 = s7Var2;
        s7Var2.setLongClickEnabled(false);
        s7Var2.setIcon(2131232437);
        s7Var2.setContentDescription(ag6.L0(2131754803));
        jwb.Q(s7Var2, lvb.e0(lvb.u0(i7), 6), null, jwb.M(i7));
        s7Var2.setOnClickListener(new y95(nd5Var, (byte) 12));
        s7 s7Var3 = new s7(launchActivity, (r6) null, lvb.u0(i));
        nd5Var.Z2 = s7Var3;
        s7Var3.setLongClickEnabled(false);
        s7Var3.setIcon(2131232360);
        s7Var3.setContentDescription(ag6.L0(2131754803));
        jwb.Q(s7Var3, lvb.e0(lvb.u0(i7), 6), null, jwb.M(i7));
        s7Var3.setOnClickListener(new y95(nd5Var, (byte) 0));
        za5 za5Var = new za5(nd5Var, launchActivity, launchActivity);
        nd5Var.T2 = za5Var;
        ?? view = new View(launchActivity);
        nd5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        nd5Var.V2 = paint2;
        paint2.setColor(-12761513);
        cb5 cb5Var = new cb5(nd5Var, nd5Var.getContext());
        nd5Var.U2 = cb5Var;
        jwb.X(cb5Var, i, nd5Var.H0);
        cb5Var.setTextSize(1, 11.0f);
        cb5Var.setText(ag6.L0(2131743067));
        cb5Var.setMaxLines(1);
        cb5Var.setGravity(17);
        cb5Var.setTypeface(pl.o());
        cb5Var.setPadding(pl.M(8.0f), pl.M(0.0f), pl.M(8.0f), pl.M(0.0f));
        if (!nd5Var.d1()) {
            cb5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(nd5Var.getContext());
        nd5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(za5Var, j0f.l(1.0f, 0, -2));
        linearLayout.addView(cb5Var, j0f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        nd5Var.b.addView((View) view, j0f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        nd5Var.b.addView(linearLayout, j0f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        nd5Var.b.addView(gc5Var, j0f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        nd5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(s7Var3, j0f.o(48, 48));
        linearLayout2.addView(s7Var2, j0f.o(48, 48));
        linearLayout2.addView(s7Var, j0f.o(48, 48));
        nd5Var.b.addView(linearLayout2, j0f.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        nd5Var.V1 = view2;
        view2.setAlpha(0.0f);
        jwb.h(lvb.V5, null, view2);
        nd5Var.b.addView(view2, j0f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            nd5Var.Y1[i8] = new db5(nd5Var, launchActivity);
            nd5Var.Y1[i8].setAdditionalTranslationY(pl.M(10.0f));
            nd5Var.Y1[i8].setTranslationZ(pl.M(5.0f));
            nd5Var.b.addView(nd5Var.Y1[i8], j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        nd5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        nd5Var.X2.h(l5Var, pl.M(48.0f));
        nd5Var.X2.setShowSubmenuByMove(false);
        int i9 = lvb.Vg;
        jwb.Q(l5Var, lvb.Y(lvb.u0(i9), 6, 6), null, jwb.M(i9));
        s7 s7Var4 = nd5Var.X2;
        b8 d = s7Var4.d(1, 0, null, ag6.L0(2131742994), true, true, s7Var4.n0);
        nd5Var.l3 = d;
        d.n(true, false);
        s7 s7Var5 = nd5Var.X2;
        b8 d2 = s7Var5.d(2, 0, null, ag6.L0(2131742947), true, true, s7Var5.n0);
        nd5Var.m3 = d2;
        d2.n(false, true);
        int i10 = lvb.nh;
        d.setCheckColor(i10);
        d.d(lvb.u0(i10), lvb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(lvb.u0(i10), lvb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(lvb.u0(lvb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        b8 f = nd5Var.X2.f(null, ag6.L0(2131742992), 10, true, 2131232438);
        nd5Var.c3 = f;
        f.setItemHeight(56);
        b8 f2 = nd5Var.X2.f(null, ag6.L0(2131742875), 11, true, 2131232269);
        nd5Var.d3 = f2;
        f2.setItemHeight(56);
        ed6 ed6Var = new ed6(dd6.a());
        nd5Var.f3 = ed6Var;
        b8 f3 = nd5Var.X2.f(ed6Var, ag6.L0(2131744910), 14, false, 0);
        nd5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232368);
        f3.setSubtext(ag6.L0(dd6.a() ? 2131744908 : 2131744909));
        f3.getRightIcon().setBackground(lvb.e0(lvb.u0(i9), 1));
        int i11 = (ag6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = ag6.a0;
        rightIcon.setLayoutParams(j0f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(mo2.f(0.3f, lvb.u0(lvb.Xg), -16777216));
        boolean z3 = ag6.a0;
        FrameLayout.LayoutParams d3 = j0f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = ag6.a0 ? pl.M(60.0f) : 0;
                layoutParams.rightMargin = ag6.a0 ? 0 : pl.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        nd5Var.e3.getRightIcon().setContentDescription(ag6.L0(2131744881));
        nd5Var.e3.getRightIcon().setOnClickListener(new y95(nd5Var, (byte) 1));
        TextView b = nd5Var.X2.b(mo2.f(0.3f, lvb.u0(lvb.Xg), -16777216));
        nd5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        b8 f4 = nd5Var.X2.f(nd5Var.S2, ag6.L0(ne2.W(nd5Var.O2) ? 2131743078 : 2131742977), 6, true, 2131232124);
        nd5Var.b3 = f4;
        b8 f5 = nd5Var.X2.f(nd5Var.S2, ag6.L0(2131742978), 7, false, 2131232284);
        nd5Var.i3 = f5;
        b8 e = nd5Var.X2.e(3, 2131232211, ag6.L0(2131742930));
        nd5Var.a3 = e;
        jd5 jd5Var = new jd5();
        nd5Var.S2 = jd5Var;
        b8 e2 = nd5Var.X2.e(9, 2131232360, ag6.L0(2131743029));
        nd5Var.k3 = e2;
        b8 f6 = nd5Var.X2.f(jd5Var, ag6.L0(2131742941), 5, true, 0);
        nd5Var.j3 = f6;
        jd5Var.g = f6.getImageView();
        b8 e3 = nd5Var.X2.e(12, 2131231902, ag6.L0(2131743077));
        nd5Var.o3 = e3;
        b8 e4 = nd5Var.X2.e(13, 2131230781, ag6.L0(2131743079));
        nd5Var.p3 = e4;
        b8 e5 = nd5Var.X2.e(4, 2131232095, ag6.L0(nd5Var.b1() ? 2131742972 : ne2.W(nd5Var.O2) ? 2131743074 : 2131742973));
        nd5Var.n3 = e5;
        nd5Var.X2.setPopupItemsSelectorColor(lvb.u0(lvb.Vg));
        nd5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = lvb.Yg;
        e3.d(lvb.u0(i13), lvb.u0(i13));
        e4.d(lvb.u0(i13), lvb.u0(i13));
        nd5Var.c3.d(lvb.u0(i13), lvb.u0(i13));
        nd5Var.d3.d(lvb.u0(i13), lvb.u0(i13));
        u1(nd5Var.e3, lvb.u0(i13));
        int i14 = lvb.mh;
        e5.d(lvb.u0(i14), lvb.u0(i14));
        e.d(lvb.u0(i13), lvb.u0(i13));
        f4.d(lvb.u0(i13), lvb.u0(i13));
        f5.d(lvb.u0(i13), lvb.u0(i13));
        f6.d(lvb.u0(i13), lvb.u0(i13));
        e2.d(lvb.u0(i13), lvb.u0(i13));
        if (nd5Var.P2 != null) {
            nd5Var.Y0();
        }
        if (nd5Var.b1()) {
            nd5Var.e2 = new bd5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            nd5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        nd5Var.I1(false);
        nd5Var.D1.getTitleTextView().setOnClickListener(new y95(nd5Var, (byte) 2));
        eb5 eb5Var = new eb5(nd5Var, launchActivity);
        nd5Var.a4 = eb5Var;
        fb5 fb5Var = new fb5(nd5Var);
        nd5Var.z4 = fb5Var;
        eb5Var.setClipToPadding(false);
        fb5Var.C = false;
        fb5Var.o = j63.f;
        fb5Var.d = (short) 350;
        fb5Var.c = (short) 350;
        fb5Var.e = (short) 350;
        eb5Var.setItemAnimator(fb5Var);
        eb5Var.setOnScrollListener(new gb5(nd5Var));
        eb5Var.setClipChildren(false);
        g96 g96Var = new g96();
        g96Var.i1(0);
        eb5Var.setLayoutManager(g96Var);
        td5 td5Var = new td5(le2Var, nd5Var.a, nd5Var);
        nd5Var.d4 = td5Var;
        eb5Var.setAdapter(td5Var);
        td5Var.F(eb5Var, false);
        eb5Var.setOnItemClickListener(new hd9(nd5Var) {
            public final nd5 b;

            {
                this.b = nd5Var;
            }

            @Override
            public final void c(int i62, View view5) {
                byte b2 = r2;
                nd5 nd5Var2 = this.b;
                switch (b2) {
                    case 0:
                        sd5 sd5Var = (sd5) view5;
                        if (sd5Var.getVideoParticipant() == null) {
                            nd5Var2.Q0(new me2(sd5Var.getParticipant(), false));
                            return;
                        } else {
                            nd5Var2.Q0(sd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ud5 ud5Var = (ud5) view5;
                        if (ud5Var.getParticipant() != null) {
                            nd5Var2.Q0(ud5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        eb5Var.setOnItemLongClickListener(new ba5(nd5Var, (byte) 0));
        eb5Var.setVisibility(8);
        eb5Var.i(new Object());
        ib5 ib5Var = new ib5(nd5Var, launchActivity, nd5Var.F1, eb5Var, nd5Var.N3, nd5Var.P2, this);
        nd5Var.P3 = ib5Var;
        ib5Var.setClipChildren(false);
        td5Var.E(nd5Var.N3, ib5Var);
        if (nd5Var.b4 != null) {
            nd5Var.c4.G(nd5Var.N3, ib5Var);
        }
        jb5 jb5Var = new jb5(nd5Var, launchActivity);
        nd5Var.p4 = jb5Var;
        kb5 kb5Var = new kb5(nd5Var, launchActivity, nd5Var.D1, nd5Var.F1, jb5Var);
        nd5Var.h1 = kb5Var;
        kb5Var.setImagesLayerNum(Integer.MAX_VALUE);
        kb5Var.setInvalidateWithParent(true);
        jb5Var.setProfileGalleryView(kb5Var);
        mb5 mb5Var = new mb5(nd5Var, launchActivity);
        nd5Var.o4 = mb5Var;
        mb5Var.setVisibility(8);
        kb5Var.setVisibility(0);
        kb5Var.b(new nb5(nd5Var));
        ob5 ob5Var = new ob5(nd5Var, launchActivity);
        nd5Var.Q3 = ob5Var;
        nd5Var.b.addView(ib5Var);
        ib5Var.addView(eb5Var, j0f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        nd5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        nd5Var.v4 = view5;
        int[] iArr = nd5Var.y4;
        iArr[0] = nd5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, nd5Var.y4);
        nd5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        nd5Var.b.addView(view5, j0f.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        nd5Var.w4 = view6;
        view6.setBackgroundColor(nd5Var.y4[0]);
        nd5Var.b.addView(view6, j0f.e(-1, 0, 83));
        he5 he5Var = new he5(launchActivity);
        nd5Var.R1 = he5Var;
        he5Var.setDelegate(new pb5(nd5Var));
        he5Var.setClickCellDelegate(new qb5(nd5Var));
        le2 le2Var2 = nd5Var.P2;
        if (le2Var2 != null) {
            he5Var.H0(nd5Var.j1.a, le2Var2.h(false));
        }
        nd5Var.b.addView(he5Var, j0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        gd6 gd6Var = new gd6(launchActivity);
        nd5Var.g3 = gd6Var;
        gd6Var.setOnContentHeightChanged(new aa5(nd5Var, (byte) 1));
        nd5Var.b.addView(gd6Var, j0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        nd5Var.h3 = new dd6(new rb5(nd5Var));
        vn vnVar = new vn(launchActivity, false, true, true);
        nd5Var.B1 = vnVar;
        vnVar.setGravity(17);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTextColor(-1);
        vnVar.b(0.4f, 320L, j63.h);
        vnVar.setTypeface(pl.o());
        nd5Var.b.addView(nd5Var.k1);
        sb5 sb5Var = new sb5(nd5Var, launchActivity, nd5Var.A1, LaunchActivity.Q(), nd5Var.H0);
        nd5Var.w1 = sb5Var;
        sb5Var.K = true;
        sb5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(nd5Var.S1)});
        sb5Var.getEditText().setLinkTextColor(-11683585);
        sb5Var.setHint(ag6.L0(2131743524));
        sb5Var.getEditText().addTextChangedListener(new tb5(nd5Var));
        sb5Var.v();
        ub5 ub5Var = new ub5(nd5Var, launchActivity);
        nd5Var.v1 = ub5Var;
        nd5Var.b.addView(ub5Var, j0f.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        nd5Var.u1 = frameLayout;
        frameLayout.addView(sb5Var, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(vnVar, j0f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        vnVar.setTranslationY(-pl.M(20.0f));
        nd5Var.b.addView((View) frameLayout, j0f.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        nd5Var.y1 = imageView3;
        int i15 = lvb.i6;
        jwb.R(imageView3, lvb.f0(nd5Var.Q(i15), 1, -1), null, jwb.M(i15), nd5Var.H0);
        int i16 = lvb.f7;
        hvb hvbVar = nd5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView3, i16, hvbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new y95(nd5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        nd5Var.x1 = imageView4;
        jwb.R(imageView4, lvb.f0(nd5Var.Q(i15), 1, -1), null, jwb.M(i15), nd5Var.H0);
        jwb.s(imageView4, lvb.v6, nd5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new y95(nd5Var, (byte) 4));
        frameLayout.addView(imageView3, j0f.e(48, 48, 85));
        frameLayout.addView(imageView4, j0f.e(48, 48, 85));
        nd5Var.b.addView(ob5Var);
        mb5Var.addView(kb5Var, j0f.c(-1.0f, -1));
        mb5Var.addView(jb5Var, j0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        nd5Var.b.addView(mb5Var, j0f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        nd5Var.y0(false);
        nd5Var.E1.f();
        if (r5) {
            nd5Var.c4.I(nd5Var.b4, false);
        }
        nd5Var.y2 = nd5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            nd5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (ne2.T(nd5Var.O2) && (chat2 = nd5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            nd5Var.b.addView(textView, j0f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            pw7 pw7Var = new pw7(launchActivity);
            pw7Var.setTextColor(-1);
            pw7Var.setSelectorColor(-9598483);
            pw7Var.setTextOffset(pl.M(10.0f));
            pw7Var.setItemCount(5);
            ?? pw7Var2 = new pw7(launchActivity);
            pw7Var2.setItemCount(5);
            pw7Var2.setTextColor(-1);
            pw7Var2.setSelectorColor(-9598483);
            pw7Var2.setTextOffset(-pl.M(10.0f));
            ?? pw7Var3 = new pw7(launchActivity);
            pw7Var3.setItemCount(5);
            pw7Var3.setTextColor(-1);
            pw7Var3.setSelectorColor(-9598483);
            pw7Var3.setTextOffset(-pl.M(34.0f));
            zb5 zb5Var = new zb5(launchActivity);
            nd5Var.I1 = zb5Var;
            zb5Var.setLines(1);
            zb5Var.setSingleLine(true);
            zb5Var.setEllipsize(TextUtils.TruncateAt.END);
            zb5Var.setGravity(17);
            zb5Var.setTextColor(-1);
            zb5Var.setTypeface(pl.o());
            zb5Var.setTextSize(1, 14.0f);
            nd5Var.b.addView(zb5Var, j0f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            zb5Var.setOnClickListener(new ca5(nd5Var, pw7Var, pw7Var2, pw7Var3, chat, k5Var, inputPeer2, (byte) 0));
            bc5 bc5Var = new bc5(launchActivity2, pw7Var, pw7Var2, pw7Var3);
            nd5Var.G1 = bc5Var;
            bc5Var.setWeightSum(1.0f);
            bc5Var.setOrientation(0);
            nd5Var.b.addView(bc5Var, j0f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            bc5Var.addView(pw7Var, j0f.l(0.5f, 0, 270));
            pw7Var.setMinValue(0);
            pw7Var.setMaxValue(365);
            pw7Var.setWrapSelectorWheel(false);
            pw7Var.setFormatter(new nn0(currentTimeMillis, calendar, i17, (byte) 1));
            bu buVar = new bu(this, pw7Var, (Object) pw7Var2, (Object) pw7Var3, (byte) 12);
            pw7Var.setOnValueChangedListener(buVar);
            pw7Var2.setMinValue(0);
            pw7Var2.setMaxValue(23);
            bc5Var.addView((View) pw7Var2, j0f.l(0.2f, 0, 270));
            pw7Var2.setFormatter(new ea5((byte) 0));
            pw7Var2.setOnValueChangedListener(buVar);
            pw7Var3.setMinValue(0);
            pw7Var3.setMaxValue(59);
            pw7Var3.setValue(0);
            pw7Var3.setFormatter(new ea5((byte) 1));
            bc5Var.addView((View) pw7Var3, j0f.l(0.3f, 0, 270));
            pw7Var3.setOnValueChangedListener(buVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            pw7Var.setValue(i18 != i19 ? 1 : 0);
            pw7Var3.setValue(i20);
            pw7Var2.setValue(i21);
            nd5Var = this;
            rj.g(zb5Var, textView, 0L, 604800L, 2, pw7Var, pw7Var2, pw7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        cc5 cc5Var = new cc5(nd5Var, (ViewGroup) nd5Var.getWindow().getDecorView(), nd5Var.b);
        nd5Var.R3 = cc5Var;
        cc5Var.E = new dc5(nd5Var);
        kb5Var.setPinchToZoomHelper(cc5Var);
        nd5Var.n1.setOnClickListener(new View.OnClickListener(nd5Var) {
            public final nd5 b;

            {
                this.b = nd5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                nd5 nd5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = nd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            nd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                nd5Var2.Y1[0].d(1, false);
                                if (nd5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    ec5 ec5Var = new ec5(nd5Var2, launchActivity3, z22);
                                    nd5Var2.p2 = ec5Var;
                                    ec5Var.setBottomPadding(nd5Var2.b.getPaddingBottom());
                                    nd5Var2.c.addView(nd5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            nd5Var2.G1(true, false);
                            nd5Var2.F1(false);
                            nd5Var2.P2.B();
                            nd5Var2.y0(true);
                            nd5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        ib5 ib5Var2 = nd5Var2.P3;
                        hw3 hw3Var = ib5Var2.i0;
                        if (ib5Var2.h0) {
                            pl.r(hw3Var);
                        }
                        pl.f3(hw3Var, 3000L);
                        ib5Var2.h0 = true;
                        le2 le2Var22 = nd5Var2.P2;
                        if (le2Var22 != null && !le2Var22.k()) {
                            nd5Var2.z1();
                            nd5.g1(launchActivity3, new aa5(nd5Var2, (byte) 5), false, false);
                            return;
                        }
                        nd5Var2.dismiss();
                        return;
                }
            }
        });
        nd5Var.E1(false);
        nd5Var.z1();
        nd5Var.F1(false);
        nd5Var.G1(false, false);
        nd5Var.p1(0.0f);
        nd5Var.H1();
        nd5Var.b.addView(new FrameLayout(launchActivity2), j0f.e(-1, 200, 87));
        nd5Var.q1.setOnClickListener(new y95(nd5Var, (byte) 5));
        nd5Var.E0();
        x6f.a(nd5Var.n1);
        x6f.a(nd5Var.o1);
        x6f.a(nd5Var.l1);
        x6f.a(nd5Var.m1);
        x6f.a(nd5Var.r1);
        x6f.a(nd5Var.p1);
        x6f.a(nd5Var.q1);
        ViewGroup viewGroup2 = nd5Var.b;
        ba5 ba5Var = new ba5(nd5Var, (byte) 1);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(viewGroup2, ba5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        nd5 nd5Var;
        TLRPC.GroupCall groupCall;
        le2 le2Var;
        if (o5 == null && wx9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (le2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = le2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !le2Var.k()) {
                        if (wx9.Q0 == null && launchActivity != null) {
                            wx9 wx9Var = new wx9(launchActivity, k5Var, le2Var, kh7.s1(k5Var.a).M0(Long.valueOf(le2Var.c)));
                            wx9.Q0 = wx9Var;
                            wx9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = kh7.s1(k5Var.a).M0(Long.valueOf(le2Var.c));
                    le2Var.b(true);
                    nd5Var = new nd5(launchActivity, k5Var, le2Var, M0, null, z, str);
                    o5 = nd5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                le2 g1 = kh7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    nd5 nd5Var2 = new nd5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = nd5Var2;
                    nd5Var = nd5Var2;
                } else {
                    return;
                }
            }
            nd5Var.X1 = launchActivity2;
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
                return ag6.M0(2131743096, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return ag6.M0(2131743094, null);
            } else {
                return ag6.M0(2131743093, null);
            }
        }
        return ag6.M0(2131743092, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return ag6.a0(null, null, 2131743090, str);
            }
            return ag6.M0(2131743091, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return ag6.M0(2131743089, null);
            }
            return ag6.M0(2131743088, null);
        } else {
            return ag6.M0(2131743087, null);
        }
    }

    public static String W0() {
        String[] strArr = oz3.i[(int) Math.floor(Math.random() * 8.0d)];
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
                qd qdVar = alertDialog$Builder.a;
                if (isConference) {
                    qdVar.S = ag6.M0(2131743061, null);
                    qdVar.U = ag6.M0(2131743062, null);
                } else if (ne2.W(chat)) {
                    qdVar.S = ag6.M0(2131743064, null);
                    qdVar.U = ag6.M0(2131743065, null);
                } else {
                    qdVar.S = ag6.M0(2131742954, null);
                    qdVar.U = ag6.M0(2131742955, null);
                }
                sharedInstance.getAccount();
                ii2[] ii2VarArr = new ii2[1];
                LinearLayout i = io9.i(context, 1);
                if (!sharedInstance.isConference() || (le2Var != null && (groupCall = le2Var.b) != null && groupCall.creator)) {
                    ii2 ii2Var = new ii2(context, 1);
                    ii2VarArr[0] = ii2Var;
                    ii2Var.setBackground(lvb.L0(false));
                    if (z) {
                        ii2VarArr[0].setTextColor(lvb.w0(null, lvb.j5, false));
                    } else {
                        ii2VarArr[0].setTextColor(lvb.w0(null, lvb.Yg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ii2VarArr[0].getCheckBoxView();
                        int i2 = lvb.ih;
                        int i3 = lvb.gh;
                        int i4 = lvb.eh;
                        checkBoxSquare.s = i2;
                        checkBoxSquare.w = i3;
                        checkBoxSquare.x = i4;
                        checkBoxSquare.invalidate();
                    }
                    ii2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ii2VarArr[0].e(ag6.M0(2131743063, null), "", false, false, false);
                    } else if (ne2.W(chat)) {
                        ii2VarArr[0].e(ag6.M0(2131743066, null), "", false, false, false);
                    } else {
                        ii2VarArr[0].e(ag6.M0(2131742956, null), "", false, false, false);
                    }
                    ii2 ii2Var2 = ii2VarArr[0];
                    if (ag6.a0) {
                        M = pl.M(16.0f);
                    } else {
                        M = pl.M(8.0f);
                    }
                    if (ag6.a0) {
                        M2 = pl.M(8.0f);
                    } else {
                        M2 = pl.M(16.0f);
                    }
                    ii2Var2.setPadding(M, 0, M2, 0);
                    i.addView(ii2VarArr[0], j0f.o(-1, -2));
                    ii2VarArr[0].setOnClickListener(new re(ii2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(i);
                qdVar.J = lvb.gh;
                alertDialog$Builder.j(ag6.M0(2131742957, null), new zo1(le2Var, ii2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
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
                    qdVar.j(lvb.w0(null, lvb.lh, false));
                }
                qdVar.show();
                if (!z) {
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        jwb.X(textView, lvb.mh, null);
                    }
                    qdVar.o(lvb.w0(null, lvb.Yg, false));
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
                    if (e97.C1(((me2) arrayList.get(i)).a.peer) == e97.C1(groupCallParticipant.peer)) {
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
        rt7.e().k(rt7.w2, new Object[0]);
    }

    public static void u1(b8 b8Var, int i) {
        if (b8Var != null) {
            b8Var.d(i, i);
            if (b8Var.getRightIcon() != null) {
                b8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            va5 va5Var = this.k1;
            va5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            va5Var.invalidate();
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

    public final int A0() {
        vc5 vc5Var = this.F1;
        int childCount = vc5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = vc5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd5.A1():void");
    }

    @Override
    public final boolean B() {
        return !this.P3.b;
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
            if (dd6.a() && (le2Var = this.P2) != null && !le2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            dd6 dd6Var = this.h3;
            if (z) {
                if (!dd6Var.d) {
                    final dd6 dd6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!dd6Var2.d) {
                        dd6Var2.d = true;
                        final oo3 h0 = DictationAsr.h0(jp3.d(context, i2, j));
                        boolean A = DictationAsr.A();
                        dd6Var2.c = A;
                        if (A) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.A()) {
                                mo3[] W = DictationAsr.W();
                                int length = W.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        mo3 mo3Var = W[i3];
                                        if (DictationAsr.B(mo3Var) && DictationAsr.I(mo3Var)) {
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
                        sb.append(h0);
                        if (dd6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        io9.r(str, sb);
                        DictationAsr.x0((mo3) h0.b, false, new no3() {
                            @Override
                            public final void a(boolean z3) {
                                dd6 dd6Var3 = dd6.this;
                                oo3 oo3Var = h0;
                                if (!dd6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    dd6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new e86(dd6Var3, oo3Var, (byte) 6), "LiveCaptions");
                                dd6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (dd6Var.d) {
                dd6 dd6Var3 = this.h3;
                if (dd6Var3.d) {
                    dd6Var3.d = false;
                    Thread thread = dd6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        dd6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                gd6 gd6Var = this.g3;
                gd6Var.getClass();
                ArrayList arrayList = new ArrayList(gd6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fd6 fd6Var = (fd6) obj;
                    gd6Var.a.remove(fd6Var);
                    gd6Var.removeView(fd6Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd5.C1(int, boolean):void");
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd5.D0():void");
    }

    public final void D1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        le2 le2Var = this.P2;
        int i = currentTime - le2Var.b.record_start_date;
        boolean z = le2Var.w;
        b8 b8Var = this.j3;
        if (z) {
            b8Var.setSubtext(pl.h0(i, false, false));
        } else {
            b8Var.setSubtext(null);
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
        ib5 ib5Var = this.P3;
        if (ib5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ne5) arrayList2.get(i)).f();
                ib5Var.removeView((View) arrayList2.get(i));
                ((ne5) arrayList2.get(i)).e();
                ((ne5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ib5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ib5Var);
            }
        }
        dd6 dd6Var = this.h3;
        if (dd6Var.d) {
            dd6Var.d = false;
            Thread thread = dd6Var.e;
            if (thread != null) {
                thread.interrupt();
                dd6Var.e = null;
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
        ue5.k(getContext());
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
                rt7.e().a(new mc5(j, launchActivity2, k5Var), rt7.w2);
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
        bc5 bc5Var = this.G1;
        if ((bc5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (bc5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            ab5 ab5Var = this.k4;
            pl.r(ab5Var);
            ab5Var.run();
            le2 le2Var = this.P2;
            vc5 vc5Var = this.F1;
            if (le2Var != null && !le2Var.k()) {
                vc5Var.setVisibility(0);
            } else {
                vc5Var.setVisibility(4);
            }
            boolean W = ne2.W(this.O2);
            b8 b8Var = this.n3;
            if (W) {
                b8Var.setText(ag6.M0(2131743081, null));
            } else {
                b8Var.setText(ag6.M0(2131742988, null));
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
        bc5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        uc5 uc5Var = this.K1;
        uc5Var.setAlpha(f);
        uc5Var.setScaleX(interpolation);
        uc5Var.setScaleY(interpolation);
        zb5 zb5Var = this.I1;
        zb5Var.setScaleX(f3);
        zb5Var.setScaleY(f3);
        zb5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != bc5Var.getVisibility()) {
            bc5Var.setVisibility(i);
            zb5Var.setVisibility(i);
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
        vb5 vb5Var = this.u1;
        vb5Var.setAlpha(f);
        ub5 ub5Var = this.v1;
        ub5Var.setAlpha(f);
        if (vb5Var.getVisibility() != i) {
            vb5Var.setVisibility(i);
            ub5Var.setVisibility(i);
            if (i == 8) {
                sb5 sb5Var = this.w1;
                if (sb5Var.isFocused()) {
                    sb5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        cuc cucVar = this.o1;
        if (cucVar != null && cucVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            va5 va5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                cucVar.c(2131232443, -1, 0, 0.3f, true, ag6.M0(2131743030, null), false, z);
                if (!ne2.t0(this.O2) && (!ne2.N(this.O2) || !ne2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                od5 od5Var = (od5) va5Var.c.get(cucVar);
                if (od5Var != null) {
                    od5Var.d.a(z4, z);
                    cucVar.setEnabled(z4);
                }
                cucVar.b(true, false);
                return;
            }
            od5 od5Var2 = (od5) va5Var.c.get(cucVar);
            if (od5Var2 != null) {
                od5Var2.d.a(true, z);
                cucVar.setEnabled(true);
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
                cucVar.c(2131230919, -1, 0, 0.1f, true, ag6.M0(2131743096, null), false, z);
            } else if (z3) {
                cucVar.c(2131230927, -1, 0, 0.3f, true, ag6.M0(2131742832, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                cucVar.c(2131230922, -1, 0, 0.1f, true, ag6.M0(2131743094, null), false, z);
            } else {
                cucVar.c(2131230927, -1, 0, 0.1f, true, ag6.M0(2131742832, null), false, z);
            }
            cucVar.b(z3, z);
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
            cuc cucVar2 = this.m1;
            if (cucVar2.getVisibility() == 0) {
                cucVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                cucVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        za9 za9Var = this.z1;
        if (za9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            za9Var.setAlpha(f);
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
            za9 za9Var2 = this.z1;
            if (!za9Var2.O0 && f == 1.0f) {
                za9Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        va5 va5Var = this.k1;
        if (z) {
            va5Var.setTranslationX(0.0f);
            va5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        dn0 dn0Var = this.k5;
        if (z2) {
            va5Var.setTranslationX(dn0Var.e * pl.M(94.0f));
            va5Var.setTranslationY(0.0f);
            return;
        }
        va5Var.setTranslationX(0.0f);
        va5Var.setTranslationY(dn0Var.e * pl.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        gc5 gc5Var = this.D1;
        if (gc5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    ib5 ib5Var = this.P3;
                    ib5Var.getClass();
                    if (ib5Var.x.get(e97.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long C1 = e97.C1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = kh7.s1(i4).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = kh7.s1(i4).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(bjc.k(user, true), new ofc(pl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new ofc(pl.o()), 0);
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
                String J0 = ag6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                gc5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            gta subtitleTextView = gc5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(ag6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                gc5Var.invalidate();
                float f3 = 0.0f;
                gc5Var.getSubtitleTextView().setPivotX(0.0f);
                gc5Var.getSubtitleTextView().setPivotY(gc5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = gc5Var.getSubtitleTextView().animate();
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
                pl.T3(gc5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        eb5 eb5Var = this.a4;
        if (z) {
            eb5Var.setTranslationX(0.0f);
            eb5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        dn0 dn0Var = this.k5;
        if (z2) {
            eb5Var.setTranslationX(dn0Var.e * pl.M(94.0f));
            eb5Var.setTranslationY(0.0f);
            return;
        }
        eb5Var.setTranslationX(0.0f);
        eb5Var.setTranslationY(dn0Var.e * pl.M(94.0f));
    }

    public final void I1(boolean z) {
        le2 le2Var = this.P2;
        za5 za5Var = this.T2;
        if (le2Var == null) {
            if (ne2.W(this.O2)) {
                za5Var.b(ag6.M0(2131743055, null), z);
                return;
            } else {
                za5Var.b(ag6.M0(2131742934, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(le2Var.b.title);
        gc5 gc5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(gc5Var.getTitle())) {
                le2 le2Var2 = this.P2;
                gc5 gc5Var2 = this.D1;
                if (z) {
                    gc5Var2.R(le2Var2.b.title, true, 180L, null);
                    gc5Var.getTitleTextView().setOnClickListener(new y95(this, (byte) 7));
                } else {
                    gc5Var2.setTitle(le2Var2.b.title);
                }
                za5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(gc5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                gc5 gc5Var3 = this.D1;
                if (z) {
                    gc5Var3.R(chat2.title, true, 180L, null);
                    gc5Var.getTitleTextView().setOnClickListener(new y95(this, (byte) 8));
                } else {
                    gc5Var3.setTitle(chat2.title);
                }
                if (ne2.W(this.O2)) {
                    if (d1()) {
                        za5Var.b(this.O2.title, z);
                    } else {
                        za5Var.b(ag6.M0(2131743040, null), z);
                    }
                } else {
                    za5Var.b(ag6.M0(2131742899, null), z);
                }
            } else if (this.O2 == null) {
                gc5Var.setTitle(ag6.M0(2131751780, null));
                za5Var.b(ag6.M0(2131751780, null), z);
            }
        }
        gta titleTextView = gc5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new kd5(titleTextView));
                TextView textView = za5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new kd5(textView), (Drawable) null);
                TextView nextTextView = za5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new kd5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            za5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            za5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        cbd cbdVar = this.s3;
        float f2 = -((cbdVar.d() - this.b.getPaddingBottom()) + f + (pl.M(68.0f) * this.l5.e) + pl.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * pl.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * pl.M(94.0f)) - (pl.M(104.0f) * this.P3.c)) - pl.M(91.0f);
        }
        float T1 = pl.T1(M, f2, cbdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + T1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - pl.M(250.0f));
        gd6 gd6Var = this.g3;
        if (gd6Var != null) {
            i = gd6Var.getContentHeight();
            gd6Var.setTranslationY(T1);
        } else {
            i = 0;
        }
        float f3 = i;
        he5 he5Var = this.R1;
        he5Var.setTranslationY(T1 - f3);
        he5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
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
            gc5 gc5Var = this.D1;
            frameLayout.setTranslationY(pl.T1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + pl.M(10.0f), gc5Var.getY() + (-this.E.getTop()) + gc5Var.getHeight(), f));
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
        ne5 ne5Var = this.K4;
        if (ne5Var != null) {
            ne5Var.a.setRoundCorners(pl.M(8.0f));
            ne5 ne5Var2 = this.K4;
            ne5Var2.h = false;
            ne5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        cg5 cg5Var = this.I4;
        if (cg5Var != null && !this.M4 && cg5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        cg5 cg5Var2 = this.I4;
        if (cg5Var2 != null) {
            cg5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        sd5 sd5Var = this.L4;
        if (sd5Var != null) {
            sd5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = lvb.Bh;
            iArr[0] = lvb.w0(null, i2, false);
            iArr[1] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.Ch, false), lvb.w0(null, lvb.qh, false));
            iArr[2] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = lvb.w0(null, lvb.Ah, false);
            iArr[1] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.ph, false), lvb.w0(null, lvb.qh, false));
            iArr[2] = lvb.w0(null, lvb.oh, false);
        } else if (i == 1) {
            iArr[0] = lvb.w0(null, lvb.xh, false);
            iArr[1] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.sh, false), lvb.w0(null, lvb.th, false));
            iArr[2] = lvb.w0(null, lvb.rh, false);
        } else if (c1(i)) {
            iArr[0] = lvb.w0(null, lvb.bi, false);
            iArr[1] = lvb.w0(null, lvb.ci, false);
            iArr[2] = lvb.w0(null, lvb.di, false);
        } else {
            int i3 = lvb.Bh;
            iArr[0] = lvb.w0(null, i3, false);
            iArr[1] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.Dh, false), lvb.w0(null, lvb.Eh, false));
            iArr[2] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = mo2.f(0.5f, lvb.w0(null, lvb.Zh, false), lvb.w0(null, lvb.bi, false));
        } else if (i == 1) {
            iArr[3] = mo2.f(0.75f, lvb.w0(null, lvb.sh, false), mo2.f(0.5f, lvb.w0(null, lvb.wh, false), lvb.w0(null, lvb.yh, false)));
        } else {
            iArr[3] = mo2.f(0.5f, lvb.w0(null, lvb.Ah, false), lvb.w0(null, lvb.zh, false));
        }
    }

    public final void Q0(me2 me2Var) {
        me2 me2Var2;
        if (me2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ib5 ib5Var = this.P3;
            if (ib5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            vc5 vc5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    vc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                vf5 vf5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (me2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        ne5 ne5Var = (ne5) arrayList3.get(i2);
                        ud5 ud5Var = ne5Var.c;
                        if (ud5Var != null) {
                            ud5Var.setRenderer(null);
                            sd5 sd5Var = ne5Var.d;
                            if (sd5Var != null) {
                                sd5Var.setRenderer(null);
                            }
                            ud5 ud5Var2 = ne5Var.e;
                            if (ud5Var2 != null) {
                                ud5Var2.setRenderer(null);
                            }
                            arrayList.add(ne5Var.x);
                            ne5Var.b(false);
                            ne5Var.animate().alpha(0.0f).setListener(new fc5(this, ne5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    vf5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        ne5 ne5Var2 = (ne5) arrayList3.get(i3);
                        if (ne5Var2.e != null && ((me2Var2 = ne5Var2.x) == null || !me2Var2.equals(me2Var))) {
                            arrayList.add(ne5Var2.x);
                            ne5Var2.b(false);
                            sd5 sd5Var2 = ne5Var2.d;
                            if (sd5Var2 != null) {
                                sd5Var2.setRenderer(null);
                            }
                            ud5 ud5Var3 = ne5Var2.c;
                            if (ud5Var3 != null) {
                                ud5Var3.setRenderer(null);
                            }
                            ne5Var2.animate().alpha(0.0f).setListener(new fc5(this, ne5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    vf5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        pl.e3(new vh4(this, arrayList, (byte) 22));
                    }
                }
                ViewTreeObserver viewTreeObserver = vc5Var.getViewTreeObserver();
                hq1 hq1Var = new hq1(this, me2Var, !ib5Var.b);
                this.e4 = hq1Var;
                viewTreeObserver.addOnPreDrawListener(hq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                vc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (me2Var != null) {
                eb5 eb5Var = this.a4;
                if (eb5Var.getVisibility() != 0) {
                    eb5Var.setVisibility(0);
                    td5 td5Var = this.d4;
                    td5Var.G(eb5Var, false);
                    this.h2 = true;
                    if (!ib5Var.b) {
                        ArrayList arrayList4 = td5Var.e;
                        g96 g96Var = (g96) eb5Var.getLayoutManager();
                        if (g96Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((me2) arrayList4.get(i)).equals(me2Var)) {
                                    g96Var.g1(i, pl.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = vc5Var.getViewTreeObserver();
                    z zVar = new z(this, me2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                ib5Var.h(me2Var);
                pl.X3(eb5Var);
            } else if (vc5Var.getVisibility() != 0) {
                vc5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = vc5Var.getViewTreeObserver();
                kc5 kc5Var = new kc5(this, (byte) 0);
                this.e4 = kc5Var;
                viewTreeObserver3.addOnPreDrawListener(kc5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = vc5Var.getViewTreeObserver();
                kc5 kc5Var2 = new kc5(this, (byte) 1);
                this.e4 = kc5Var2;
                viewTreeObserver4.addOnPreDrawListener(kc5Var2);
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
        TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !ne2.t0(M0)) {
            TLRPC.ChatFull N0 = kh7.s1(i2).N0(U0());
            String K = ne2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = wx6.p(kh7.s1(i2).P2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = kh7.l1(this.O2);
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
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new ha5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ib5 ib5Var = this.P3;
            if (ib5Var.b) {
                return ib5Var.getUndoView();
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
            he5 he5Var = this.R1;
            if (he5Var != null) {
                he5Var.H0(this.j1.a, le2Var.h(false));
            }
            this.D1.setTitleRightMargin(pl.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            uc5 uc5Var = this.K1;
            if (uc5Var != null && uc5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, lvb.w0(null, lvb.uh, false), 0.3f, false, ag6.M0(2131742957, null), false, true);
                F1(true);
                if (ne2.W(this.O2)) {
                    i = 2131743074;
                } else {
                    i = 2131742973;
                }
                this.n3.setText(ag6.M0(i, null));
                vc5 vc5Var = this.F1;
                vc5Var.setVisibility(0);
                s7 s7Var = this.Y2;
                s7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vc5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vc5Var, View.TRANSLATION_Y, pl.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(uc5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(uc5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(uc5Var, property, 0.0f);
                gta gtaVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(gtaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(gtaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(gtaVar, property, 0.0f);
                gta gtaVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(gtaVar2, property2, 0.0f), ObjectAnimator.ofFloat(gtaVar2, property3, 0.0f), ObjectAnimator.ofFloat(gtaVar2, property, 0.0f), ObjectAnimator.ofFloat(s7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(s7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(s7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(j63.g);
                animatorSet.addListener(new lc5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = kh7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                qd[] qdVarArr = {new qd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                le2 le2Var = this.P2;
                invitetogroupcall.call = le2Var.h(le2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new ma5(this, j, qdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    pl.f3(new na5(this, qdVarArr, sendRequest, (byte) 0), 500L);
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
        int i7 = rt7.x2;
        vc5 vc5Var = this.F1;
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
                        ef4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    pl.f3(new aa5(this, (byte) 3), 3000L);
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
                int childCount = vc5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = vc5Var.getChildAt(i10);
                    if (childAt instanceof cg5) {
                        ((cg5) childAt).a(true, false);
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
                                ArrayList arrayList = kh7.s1(k5Var.a).y;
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
                                TLRPC.User X1 = kh7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || bjc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = kh7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !ne2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == rt7.z2) {
            ib5 ib5Var = this.P3;
            if (ib5Var.b && this.P2 != null) {
                boolean c = ib5Var.c();
                le2 le2Var3 = this.P2;
                if (le2Var3 != null && ib5Var.b && (me2Var = ib5Var.e) != null && le2Var3.d.f(e97.C1(me2Var.a.peer)) == null) {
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
                        if (this.P2.P.g(e97.C1(me2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = me2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ib5Var.d != e97.C1(groupCallParticipant3.peer)) {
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
            ib5Var.setVisibleParticipant(true);
            H1();
        } else if (i == rt7.S4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == rt7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (ne2.W(this.O2)) {
                        M0 = ag6.M0(2131743045, null);
                    } else {
                        M0 = ag6.M0(2131742912, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = a10.k(new StringBuilder(ag6.M0(2131751062, null)), "\n", str);
                } else if (ne2.W(this.O2)) {
                    M0 = ag6.M0(2131743071, null);
                } else {
                    M0 = ag6.M0(2131742963, null);
                }
                AlertDialog$Builder K = rj.K(getContext(), ag6.M0(2131742899, null), M0);
                K.i(new ga5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        } else if (i == rt7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == rt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = e97.C1(this.q2);
            le2 le2Var4 = this.P2;
            if (le2Var4 != null && chatFull.id == (-C1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) le2Var4.d.f(C1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                pl.X3(vc5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt2 = this.q4.getChildAt(i8);
                        if ((childAt2 instanceof b8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            b8 b8Var = (b8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743099;
                            } else {
                                i5 = 2131743009;
                            }
                            String M03 = ag6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232051;
                            } else {
                                i6 = 2131232193;
                            }
                            b8Var.j(M03, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == rt7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == rt7.C2) {
            int childCount2 = vc5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                ue9 H = vc5Var.H(vc5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof cg5) {
                        cg5 cg5Var = (cg5) view;
                        if (cg5Var.getParticipant() != null) {
                            cg5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == rt7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = e97.C1(this.q2);
            if (this.P2 != null && C12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                pl.X3(vc5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt3 = this.q4.getChildAt(i8);
                        if ((childAt3 instanceof b8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            b8 b8Var2 = (b8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743100;
                            } else {
                                i3 = 2131743010;
                            }
                            String M04 = ag6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232051;
                            } else {
                                i4 = 2131232193;
                            }
                            b8Var2.j(M04, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == rt7.l0) {
            y0(true);
            pl.X3(vc5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = kh7.u5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            pl.X3(vc5Var);
        } else if (i == rt7.A2) {
            ec5 ec5Var = this.p2;
            if (ec5Var != null) {
                ec5Var.a(true, true);
            }
            z1();
        } else if (i == rt7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            bd5 bd5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            bd5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        vh5 vh5Var = this.u3;
        if (vh5Var != null) {
            vh5Var.dismiss();
        }
        this.h2 = true;
        rt7.e().k(rt7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        rt7.f(i).n(this, rt7.O0);
        rt7.f(i2).n(this, rt7.x2);
        rt7.f(i2).n(this, rt7.V);
        rt7.f(i2).n(this, rt7.w1);
        rt7.f(i2).n(this, rt7.C2);
        rt7.f(i2).n(this, rt7.G0);
        rt7.f(i2).n(this, rt7.l0);
        rt7.f(i2).n(this, 2);
        rt7.f(i2).n(this, rt7.A2);
        rt7.f(i2).n(this, rt7.z2);
        rt7.f(i2).n(this, rt7.V3);
        rt7.e().n(this, rt7.S4);
        rt7.e().n(this, rt7.E2);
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
        if (view instanceof ud5) {
            Q0(((ud5) view).getParticipant());
        } else if (view instanceof cg5) {
            v1((cg5) view);
        } else {
            boolean z2 = view instanceof vd5;
            Collection collection = null;
            id5 id5Var = this.E1;
            if (z2) {
                vd5 vd5Var = (vd5) view;
                if (vd5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - id5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - id5Var.n);
                        } else {
                            int i3 = i - id5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - id5Var.s);
                            } else {
                                int i4 = i - id5Var.f;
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
                                    ny5 I = ny5.I(this.c, this.H0, vd5Var);
                                    I.l(2131232137, ag6.M0(2131749206, null), new Runnable(this) {
                                        public final nd5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ke2 ke2Var2 = ke2Var;
                                            final nd5 nd5Var = this.b;
                                            nd5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(nd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            nd5 nd5Var2 = nd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        nd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        nd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    le2 le2Var2 = nd5Var.P2;
                                                    if (le2Var2 != null) {
                                                        ke2Var2.b = false;
                                                        le2Var2.k.put(l2, ke2Var2);
                                                        nd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(nd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            nd5 nd5Var2 = nd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        nd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        nd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                                    kh7.s1(nd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    le2 le2Var3 = nd5Var.P2;
                                                    if (le2Var3 != null) {
                                                        le2Var3.j.remove(l2);
                                                        nd5Var.P2.n.remove(l2);
                                                        nd5Var.P2.k.remove(l2);
                                                        nd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, ke2Var.a());
                                    I.b(2131232336, ag6.M0(2131749217, null), new Runnable(this) {
                                        public final nd5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            ke2 ke2Var2 = ke2Var;
                                            final nd5 nd5Var = this.b;
                                            nd5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(nd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            nd5 nd5Var2 = nd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        nd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        nd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    le2 le2Var2 = nd5Var.P2;
                                                    if (le2Var2 != null) {
                                                        ke2Var2.b = false;
                                                        le2Var2.k.put(l2, ke2Var2);
                                                        nd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                                    ConnectionsManager.getInstance(nd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            nd5 nd5Var2 = nd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        nd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        nd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                                    kh7.s1(nd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    le2 le2Var3 = nd5Var.P2;
                                                    if (le2Var3 != null) {
                                                        le2Var3.j.remove(l2);
                                                        nd5Var.P2.n.remove(l2);
                                                        nd5Var.P2.k.remove(l2);
                                                        nd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(lvb.c0(pl.M(8.0f), pl.M(8.0f), this.s2.getColor()));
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
                    bundle.putLong("user_id", vd5Var.getUser().id);
                    if (vd5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == id5Var.x) {
                if (ne2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ne2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = kh7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    le2 le2Var2 = this.P2;
                    vh5 vh5Var = new vh5(context, i5, chat2, N0, le2Var2.d, le2Var2.n);
                    this.u3 = vh5Var;
                    vh5Var.setOnDismissListener(new ga5(this, (byte) 3));
                    vh5 vh5Var2 = this.u3;
                    vh5Var2.W1 = new ra5(this);
                    vh5Var2.show();
                }
            } else if (i == id5Var.y) {
                le2 le2Var3 = this.P2;
                if (le2Var3 != null && le2Var3.b != null) {
                    ijc ijcVar = new ijc(launchActivity, this.a, new v73());
                    le2 le2Var4 = this.P2;
                    if (le2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(le2Var4.e).map(new x00((byte) 8)).collect(Collectors.toSet());
                    }
                    ijcVar.o2.addAll(collection);
                    ijcVar.a1(false, true);
                    ijcVar.n2 = new aa5(this, (byte) 9);
                    ijcVar.a1(false, true);
                    ijcVar.p2 = new gg2(this, le2Var, (byte) 25);
                    ijcVar.show();
                }
            } else if (i == id5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        rt7.e().k(rt7.G2, new Object[0]);
        ue5.k(getContext());
        return false;
    }

    public final void f1(ly0 ly0Var, qd qdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.m2) {
            e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof bw1) {
                boolean ea = ((bw1) eVar).ea();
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
            ((ne5) arrayList.get(i)).j(false);
        }
        tc5 tc5Var = this.A1;
        u3d u3dVar = tc5Var.w;
        if (u3dVar != null) {
            u3dVar.b(false);
        }
        tc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        eb5 eb5Var = this.a4;
        if (eb5Var.getVisibility() == 0) {
            this.d4.G(eb5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ne5) arrayList.get(i)).j(true);
        }
        tc5 tc5Var = this.A1;
        u3d u3dVar = tc5Var.w;
        if (u3dVar != null) {
            u3dVar.b(true);
        }
        tc5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void k1() {
        le2 le2Var = this.P2;
        if (le2Var != null && le2Var.b != null) {
            qd qdVar = new qd(3, null, getContext());
            qdVar.q(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.P2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new do0(this, qdVar, exportgroupcallinvite, (byte) 29));
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(lvb.w0(null, lvb.Fh, false));
            }
            s7 s7Var = this.X2;
            if (s7Var != null) {
                int i = lvb.Yg;
                s7Var.O(lvb.w0(null, i, false), false);
                s7Var.O(lvb.w0(null, i, false), true);
                s7Var.setPopupItemsSelectorColor(lvb.w0(null, lvb.Vg, false));
            }
            int w0 = lvb.w0(null, lvb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, lvb.w0(null, lvb.mh, false));
            u1(this.a3, w0);
            u1(this.b3, w0);
            u1(this.i3, w0);
            u1(this.j3, w0);
            u1(this.k3, w0);
        } catch (Exception e) {
            ef4.g(e, true);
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
                M0 = kh7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = kh7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                    bs5 bs5Var = this.W3;
                    if (bs5Var == null || !bs5Var.g()) {
                        TLRPC.User f = nic.h(k5Var.a).f();
                        bs5 bs5Var2 = new bs5(0, true, true);
                        this.W3 = bs5Var2;
                        bs5Var2.I = true;
                        bs5Var2.S = true;
                        bs5Var2.H = true;
                        bs5Var2.K = true;
                        bs5Var2.T = true;
                        bs5Var2.a = this.X1.N().getLastFragment();
                        bs5 bs5Var3 = this.W3;
                        yc5 yc5Var = new yc5(this, j);
                        this.X3 = yc5Var;
                        bs5Var3.b = yc5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        bs5Var3.n(z, new aa5(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = rj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = ag6.M0(2131743361, null);
                    } else {
                        M02 = ag6.M0(2131751416, null);
                    }
                    String str7 = M02;
                    final qd qdVar = alertDialog$Builder.a;
                    qdVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131742989;
                    } else {
                        i15 = 2131751419;
                    }
                    qdVar.U = ag6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (kh7.s1(i20).N0(j2) == null) {
                            kh7.s1(i20).e3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = lvb.Yg;
                    jwb.X(editText2, i21, null);
                    if (i19 > 0) {
                        M03 = ag6.M0(2131743361, null);
                    } else {
                        M03 = ag6.M0(2131751416, null);
                    }
                    editText2.setHint(M03);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(lvb.T(context));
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
                    numberTextView.setTextColor(lvb.w0(null, lvb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (ag6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, j0f.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (ag6.a0) {
                        i18 = pl.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = pl.M(8.0f);
                    if (ag6.a0) {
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
                    alertDialog$Builder.j(ag6.M0(2131745618, null), tfVar);
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    qdVar.O = new ef(editText2, (byte) 1);
                    frameLayout3.addView(editText2, j0f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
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
                    qdVar.j(lvb.w0(null, lvb.lh, false));
                    qdVar.show();
                    qdVar.o(lvb.w0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = rj.a;
                    if (uh3.D(j)) {
                        TLRPC.User X1 = kh7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = kh7.s1(i22).M0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131743008;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131743007;
                    }
                    String M04 = ag6.M0(i10, r15);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M04;
                    LinearLayout i23 = io9.i(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i24 = lvb.Yg;
                    jwb.X(editText3, i24, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (ag6.a0) {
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
                        i13 = 2131743006;
                    }
                    editText3.setHint(ag6.M0(i13, str5));
                    editText3.setBackground(lvb.T(context2));
                    editText3.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        jwb.X(editText, i24, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (ag6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(ag6.M0(2131748775, null));
                        editText.setBackground(lvb.T(context2));
                        editText.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                    } else {
                        editText = null;
                    }
                    pl.G3(editText3);
                    i23.addView(editText3, j0f.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        i23.addView(editText, j0f.t(-1, -2, 0, 23, 12, 23, 21));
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
                    alertDialog$Builder2.j(ag6.M0(2131745618, null), ofVar);
                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                    qdVar2.O = new pf(editText3, editText4, (byte) 0);
                    qdVar2.j(lvb.w0(null, lvb.lh, false));
                    qdVar2.show();
                    qdVar2.o(lvb.w0(null, i24, false));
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
                int i25 = lvb.gh;
                qd qdVar3 = alertDialog$Builder3.a;
                qdVar3.J = i25;
                TextView textView2 = new TextView(getContext());
                int i26 = lvb.Yg;
                jwb.X(textView2, i26, null);
                textView2.setTextSize(1, 16.0f);
                if (ag6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                pc0 pc0Var = new pc0((hvb) null);
                pc0Var.s(pl.M(12.0f));
                bf0 bf0Var = new bf0(getContext());
                bf0Var.setRoundRadius(pl.M(20.0f));
                if (ag6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(bf0Var, j0f.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                pc0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    bf0Var.g(user, pc0Var);
                    str = bjc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    bf0Var.g(chat, pc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                tg4.x(textView3, i26, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (ag6.a0) {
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
                        textView3.setText(ag6.M0(2131743014, null));
                        io9.q(null, null, 2131743015, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(ag6.M0(2131742938, null));
                        if (ne2.W(this.O2)) {
                            io9.q(null, null, 2131743057, new Object[]{str, str2}, textView2);
                        } else {
                            io9.q(null, null, 2131742939, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(ag6.M0(2131742995, null));
                    io9.q(null, null, 2131742996, new Object[]{str, str2}, textView2);
                }
                boolean z3 = ag6.a0;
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
                frameLayout4.addView(textView3, j0f.d(-1, -2.0f, i27, f2, 11.0f, i28, 0.0f));
                if (ag6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, j0f.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(ag6.M0(2131742904, null), new y54(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(ag6.M0(2131742997, null), new ot0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(ag6.M0(2131752562, r12), r12);
                qdVar3.j(lvb.w0(r12, lvb.lh, false));
                qdVar3.show();
                if (i == 2 && (textView = (TextView) qdVar3.c(-1)) != null) {
                    jwb.X(textView, lvb.mh, r12);
                }
            }
        }
    }

    public final void n1(boolean r18, defpackage.cg5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd5.n1(boolean, cg5):void");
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
                j = nic.h(this.a).n;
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
        vc5 vc5Var = this.F1;
        if (vc5Var.getVisibility() == 0) {
            pl.X3(vc5Var);
        }
        eb5 eb5Var = this.a4;
        if (eb5Var.getVisibility() == 0) {
            pl.X3(eb5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ne5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        ec5 ec5Var = this.p2;
        if (ec5Var != null) {
            ec5Var.a(false, false);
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
            ((ne5) arrayList.get(i)).j(true);
        }
        ec5 ec5Var = this.p2;
        if (ec5Var != null && VoIPService.getSharedInstance() != null) {
            ec5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        ib5 ib5Var = this.P3;
        if (ib5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = ib5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = lvb.ah;
        int w0 = lvb.w0(null, i3, false);
        int i4 = lvb.Xg;
        int S0 = pl.S0(f, 1.0f, w0, lvb.w0(null, i4, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = pl.S0(max, 1.0f, lvb.w0(null, i3, false), lvb.w0(null, i4, false));
        int S02 = pl.S0(f, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, lvb.kh, false));
        bd5 bd5Var = this.e2;
        if (bd5Var != null) {
            bd5Var.j = S02;
            tb tbVar = bd5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        vc5 vc5Var = this.F1;
        vc5Var.setGlowColor(S02);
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
        int S03 = pl.S0(f, 1.0f, lvb.w0(null, lvb.uh, false), lvb.w0(null, lvb.vh, false));
        this.p1.a(S03, S03);
        int S04 = pl.S0(f, 1.0f, lvb.w0(null, lvb.ch, false), lvb.w0(null, lvb.fh, false));
        int S05 = pl.S0(f, 1.0f, lvb.w0(null, lvb.dh, false), lvb.w0(null, lvb.ih, false));
        int v0 = lvb.v0(lvb.Fi, this.H0);
        int childCount = vc5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = vc5Var.getChildAt(i6);
            if (childAt instanceof wf5) {
                wf5 wf5Var = (wf5) childAt;
                if (b1()) {
                    wf5Var.a(v0, v0);
                } else {
                    wf5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof cg5;
                gc5 gc5Var = this.D1;
                if (z) {
                    cg5 cg5Var = (cg5) childAt;
                    if (gc5Var.getTag() != null) {
                        i2 = lvb.ih;
                    } else {
                        i2 = lvb.dh;
                    }
                    cg5Var.f(i2, S05);
                } else if (childAt instanceof vd5) {
                    vd5 vd5Var = (vd5) childAt;
                    if (gc5Var.getTag() != null) {
                        i = lvb.ih;
                    } else {
                        i = lvb.dh;
                    }
                    vd5Var.a(i, S05);
                }
            }
        }
        this.b.invalidate();
        vc5Var.invalidate();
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
        vq3 vq3Var = Utilities.d;
        Objects.requireNonNull(vq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(vq3Var, (byte) 0), new ja5(this, (byte) 0));
    }

    public final void r1(float f) {
        vc5 vc5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        ue9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        le2 le2Var = this.P2;
        if (le2Var != null && (vc5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(e97.C1(this.q2))) != null) {
            ib5 ib5Var = this.P3;
            if (!ib5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = vc5Var.L(indexOf + this.E1.d)) != null) {
                    View view = L.a;
                    if (view instanceof cg5) {
                        ((cg5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    eb5 eb5Var = this.a4;
                    if (i >= eb5Var.getChildCount()) {
                        break;
                    }
                    sd5 sd5Var = (sd5) eb5Var.getChildAt(i);
                    if (e97.C1(sd5Var.getParticipant().peer) == e97.C1(groupCallParticipant.peer)) {
                        sd5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            ib5Var.i(groupCallParticipant, f * 15.0f);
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
        vc5 vc5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) vc5Var.getLayoutParams()).topMargin));
        float M2 = f - pl.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        ib5 ib5Var = this.P3;
        cb5 cb5Var = this.U2;
        za5 za5Var = this.T2;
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
            float g = cq1.g(min, 0.1f, 1.2f, 1.0f);
            za5Var.setScaleX(Math.max(0.9f, g));
            za5Var.setScaleY(Math.max(0.9f, g));
            float f3 = 1.0f - (min * 1.2f);
            za5Var.setAlpha((1.0f - ib5Var.c) * Math.max(0.0f, f3));
            cb5Var.setScaleX(Math.max(0.9f, g));
            cb5Var.setScaleY(Math.max(0.9f, g));
            cb5Var.setAlpha((1.0f - ib5Var.c) * Math.max(0.0f, f3));
        } else {
            za5Var.setScaleX(1.0f);
            za5Var.setScaleY(1.0f);
            za5Var.setAlpha(1.0f - ib5Var.c);
            cb5Var.setScaleX(1.0f);
            cb5Var.setScaleY(1.0f);
            cb5Var.setAlpha(1.0f - ib5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(44.0f)) - f4));
        bc5 bc5Var = this.G1;
        if (bc5Var != null) {
            bc5Var.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            pk5 pk5Var = new pk5(8, null, getContext(), true);
            this.b2 = pk5Var;
            pk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, j0f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ne2.W(this.O2);
            pk5 pk5Var2 = this.b2;
            if (W) {
                pk5Var2.setText(ag6.M0(2131743058, null));
            } else {
                pk5Var2.setText(ag6.M0(2131742940, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-pl.m);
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
            vq3 vq3Var = Utilities.d;
            Objects.requireNonNull(vq3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(vq3Var, (byte) 0), new ja5(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd5.y0(boolean):void");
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
        cuc cucVar = this.q1;
        cuc cucVar2 = this.m1;
        cuc cucVar3 = this.o1;
        cuc cucVar4 = this.l1;
        cuc cucVar5 = this.n1;
        cuc cucVar6 = this.p1;
        cuc cucVar7 = this.r1;
        boolean z11 = true;
        va5 va5Var = this.k1;
        boolean z12 = false;
        if (le2Var != null && !le2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(e97.C1(this.q2));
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
            va5Var.c(cucVar7, true, z);
            va5Var.c(cucVar6, true, z);
            va5Var.c(cucVar5, z8, z);
            va5Var.c(cucVar4, z12, z);
            va5Var.c(cucVar3, z7, z);
            va5Var.c(cucVar2, z9, z);
            va5Var.c(cucVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        va5Var.c(cucVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        va5Var.c(cucVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        va5Var.c(cucVar3, z11, z);
        va5Var.c(cucVar5, false, z);
        va5Var.c(cucVar4, false, z);
        va5Var.c(cucVar2, false, z);
        va5Var.c(cucVar, false, z);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(ud5 ud5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (ud5Var.getRenderer() == null) {
                    ud5Var.setRenderer(ne5.c(this.N3, this.P3, ud5Var, null, null, ud5Var.getParticipant(), this.P2, this));
                }
            } else if (ud5Var.getRenderer() != null) {
                ud5Var.getRenderer().setPrimaryView(null);
                ud5Var.setRenderer(null);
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
        s7 s7Var = this.X2;
        s7 s7Var2 = this.Z2;
        if (le2Var2 == null || le2Var2.k()) {
            this.Y2.setVisibility(4);
            s7Var2.setVisibility(8);
            if (this.P2 == null) {
                s7Var.setVisibility(8);
                return;
            }
        }
        if (this.a2) {
            return;
        }
        k5 k5Var = this.j1;
        TLRPC.Chat M02 = kh7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M02 != null) {
            this.O2 = M02;
        }
        boolean y = ne2.y(3, this.O2);
        b8 b8Var = this.a3;
        if (!y && (((ne2.T(this.O2) && ((chat2 = this.O2) == null || !chat2.megagroup)) || (!ne2.t0(this.O2) && !ne2.y(3, this.O2))) && (!ne2.T(this.O2) || (chat = this.O2) == null || chat.megagroup || !ne2.t0(chat)))) {
            b8Var.setVisibility(8);
        } else {
            b8Var.setVisibility(0);
        }
        le2 le2Var3 = this.P2;
        b8 b8Var2 = this.p3;
        b8 b8Var3 = this.o3;
        if (le2Var3 != null && (groupCall2 = le2Var3.b) != null && groupCall2.can_change_messages_enabled) {
            if (groupCall2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            b8Var3.setVisibility(i5);
            if (this.P2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            b8Var2.setVisibility(i6);
        } else {
            b8Var3.setVisibility(8);
            b8Var2.setVisibility(8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(e97.C1(this.q2));
        le2 le2Var4 = this.P2;
        b8 b8Var4 = this.d3;
        if (le2Var4 != null && !le2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            b8Var4.setVisibility(0);
        } else {
            b8Var4.setVisibility(8);
        }
        if (tla.D0) {
            i = 2131232269;
        } else {
            i = 2131232268;
        }
        b8Var4.setIcon(i);
        if (tla.D0) {
            i2 = 2131742873;
        } else {
            i2 = 2131742874;
        }
        b8Var4.setSubtext(ag6.M0(i2, null));
        le2 le2Var5 = this.P2;
        if (le2Var5 != null && !le2Var5.k() && DictationAsr.N()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        b8 b8Var5 = this.e3;
        b8Var5.setVisibility(i3);
        boolean a = dd6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744908;
        } else {
            i4 = 2131744909;
        }
        b8Var5.setSubtext(ag6.M0(i4, null));
        B1();
        boolean B0 = B0();
        b8 b8Var6 = this.n3;
        b8 b8Var7 = this.b3;
        b8 b8Var8 = this.j3;
        b8 b8Var9 = this.k3;
        if (B0) {
            b8Var6.setVisibility(0);
            b8Var7.setVisibility(0);
            if (d1()) {
                b8Var8.setVisibility(0);
                b8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                b8Var8.setVisibility(8);
                b8Var9.setVisibility(8);
            } else {
                b8Var8.setVisibility(0);
            }
            if (b1()) {
                b8Var8.setVisibility(8);
                b8Var7.setVisibility(8);
            }
            if (this.P2.c() && !this.P2.k()) {
                b8Var9.setVisibility(0);
            } else {
                b8Var9.setVisibility(8);
            }
            s7Var2.setVisibility(8);
            boolean z4 = this.P2.w;
            jd5 jd5Var = this.S2;
            jd5Var.f = z4;
            jd5Var.d = 1.0f;
            jd5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            aa5 aa5Var = this.t3;
            if (z5) {
                if (aa5Var == null) {
                    aa5 aa5Var2 = new aa5(this, (byte) 6);
                    this.t3 = aa5Var2;
                    pl.f3(aa5Var2, 1000L);
                }
                b8Var8.setText(ag6.M0(2131742916, null));
            } else {
                if (aa5Var != null) {
                    pl.r(aa5Var);
                    this.t3 = null;
                }
                b8Var8.setText(ag6.M0(2131742941, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                b8Var9.j(ag6.M0(2131743027, null), 2131232361, null);
            } else {
                b8Var9.j(ag6.M0(2131743029, null), 2131232360, null);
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
                    s7Var2.setVisibility(8);
                    b8Var9.setVisibility(0);
                    b8Var9.j(ag6.M0(2131743027, null), 2131232361, null);
                    b8Var9.setContentDescription(ag6.M0(2131743027, null));
                } else {
                    b8Var9.j(ag6.M0(2131743029, null), 2131232360, null);
                    b8Var9.setContentDescription(ag6.M0(2131743029, null));
                    s7Var2.setVisibility(8);
                    b8Var9.setVisibility(0);
                }
            } else {
                s7Var2.setVisibility(8);
                b8Var9.setVisibility(8);
            }
            b8Var6.setVisibility(8);
            b8Var7.setVisibility(8);
            b8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        b8 b8Var10 = this.i3;
        if (B02 && this.P2.b.can_change_join_muted && !b1()) {
            b8Var10.setVisibility(0);
        } else {
            b8Var10.setVisibility(8);
        }
        if (b1() && ((le2Var = this.P2) == null || (groupCall = le2Var.b) == null || !groupCall.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        s7Var.Q(4, z3);
        this.c3.setVisibility(0);
        int visibility = b8Var7.getVisibility();
        TextView textView = this.r3;
        if (visibility != 0 && b8Var10.getVisibility() != 0 && b8Var.getVisibility() != 0 && b8Var9.getVisibility() != 0 && b8Var8.getVisibility() != 0 && b8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.Z1;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.Q2) && !d1() && this.q2 != null) {
            l5Var.setVisibility(0);
            long C1 = e97.C1(this.q2);
            boolean D = uh3.D(C1);
            int i7 = k5Var.a;
            if (D) {
                M0 = kh7.s1(i7).X1(Long.valueOf(C1));
            } else {
                M0 = kh7.s1(i7).M0(Long.valueOf(-C1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 != null && !ne2.W(chat3) && d1() && b8Var.getVisibility() == 8) {
            s7Var.setVisibility(8);
        } else {
            s7Var.setVisibility(0);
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
    public final void J(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
