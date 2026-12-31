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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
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
public final class rd5 extends sy0 implements ss7, VoIPService.StateListener, ka4 {
    public static rd5 r5;
    public static boolean s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public final ImageView A1;
    public final ArrayList A2;
    public final Paint A3;
    public GradientDrawable A4;
    public final ImageView B1;
    public int B2;
    public final Paint B3;
    public final int[] B4;
    public c99 C1;
    public final a79 C2;
    public final qd5[] C3;
    public final cc5 C4;
    public final ad5 D1;
    public final a79 D2;
    public float D3;
    public boolean D4;
    public final xo E1;
    public boolean E2;
    public qd5 E3;
    public boolean E4;
    public final b72 F1;
    public final bm0 F2;
    public qd5 F3;
    public RenderNode F4;
    public final pz0 G1;
    public final bm0 G2;
    public long G3;
    public float G4;
    public final md5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final mx I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final nj J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final lc5 K4;
    public final w8 L1;
    public final Matrix L2;
    public int L3;
    public vf5 L4;
    public final kpa M1;
    public final Paint M2;
    public float M3;
    public xd5 M4;
    public final bd5 N1;
    public float N2;
    public int N3;
    public qe5 N4;
    public final kpa O1;
    public float O2;
    public boolean O3;
    public vd5 O4;
    public final hd5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final ig4 Q1;
    public h4c Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public iqb R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public ed2 S2;
    public final dc5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final wb T3;
    public yc5 T4;
    public final ke5 U1;
    public final String U2;
    public final pc5 U3;
    public int U4;
    public final int V1;
    public final nd5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final bc5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final w8 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public hr5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public cd5 a4;
    public int a5;
    public final UndoView[] b2;
    public final t7 b3;
    public int b4;
    public int b5;
    public final m5 c2;
    public final t7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final c8 d3;
    public final pv d4;
    public int d5;
    public xj5 e2;
    public final c8 e3;
    public final rb9 e4;
    public int e5;
    public xj5 f2;
    public final c8 f3;
    public final of5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final wd5 g4;
    public int g5;
    public fd5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final fc6 i3;
    public final gf1 i4;
    public int i5;
    public v j2;
    public final hc6 j3;
    public boolean j4;
    public int j5;
    public final fc5 k1;
    public boolean k2;
    public final ec6 k3;
    public final ArrayList k4;
    public final vj4 k5;
    public final vb5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final l5 m1;
    public boolean m2;
    public final c8 m3;
    public final ib5 m4;
    public Integer m5;
    public final zb5 n1;
    public boolean n2;
    public final c8 n3;
    public final bt3 n4;
    public final zn0 n5;
    public final kvf o1;
    public final RectF o2;
    public final c8 o3;
    public final hp3 o4;
    public final zn0 o5;
    public final kvf p1;
    public boolean p2;
    public final c8 p3;
    public final ib5 p4;
    public final la4 p5;
    public final kvf q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final zn0 q5;
    public final kvf r1;
    public float r2;
    public final c8 r3;
    public final hc5 r4;
    public final kvf s1;
    public qc5 s2;
    public final c8 s3;
    public final ec5 s4;
    public final kvf t1;
    public bnc t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final kvf u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final aj1 v1;
    public final Paint v2;
    public final ybg v3;
    public final a79 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ib5 w3;
    public byte w4;
    public final c6 x1;
    public final ArrayList x2;
    public gh5 x3;
    public boolean x4;
    public final kc5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final jc5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public rd5(final LaunchActivity launchActivity, l5 l5Var, ed2 ed2Var, iqb iqbVar, h4c h4cVar, boolean z, String str) {
        super((wue) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        iqb iqbVar2;
        ConferenceCall conferenceCall;
        this.w1 = new Paint(1);
        this.b2 = new UndoView[2];
        this.i2 = new ArrayList();
        this.o2 = new RectF();
        this.v2 = new Paint(1);
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.z2 = new ArrayList();
        this.A2 = new ArrayList();
        this.v3 = new ybg(new ib5(this, (byte) 7));
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new qd5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new gf1();
        this.k4 = new ArrayList();
        this.m4 = new ib5(this, (byte) 0);
        this.n4 = new bt3(this, (byte) 15);
        this.o4 = new hp3((byte) 11);
        this.p4 = new ib5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new vj4(this, (byte) 1);
        t43 t43Var = t43.f;
        this.n5 = new zn0(2, this, t43Var, 350L);
        this.o5 = new zn0(3, this, t43Var, 220L, true);
        this.p5 = new la4(4, this, t43Var, 350L);
        this.q5 = new zn0(5, this, t43Var, 350L);
        pm.T(getWindow());
        this.T0 = true;
        this.m1 = l5Var;
        this.S2 = ed2Var;
        this.Q2 = h4cVar;
        this.R2 = iqbVar;
        this.U2 = str;
        this.a = l5Var.a;
        this.T2 = z;
        this.K0 = new i63();
        this.R0 = true;
        this.S0 = true;
        this.V1 = gg7.w1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new gc5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new lc5(this);
        setOnDismissListener(new nb5(this, (byte) 0));
        this.r0 = (byte) 75;
        md5 md5Var = new md5(this, launchActivity);
        this.H1 = md5Var;
        qh2 qh2Var = new qh2(true);
        int i2 = ave.Zg;
        qh2Var.b(ave.t0(i2));
        qh2Var.d();
        pz0 pz0Var = new pz0(this, launchActivity, qh2Var, (byte) 1);
        this.G1 = pz0Var;
        pz0Var.setSubtitle("");
        pz0Var.getSubtitleTextView().setVisibility(0);
        pz0Var.w();
        pz0Var.getAdditionalSubtitleTextView().setPadding(pm.M(24.0f), 0, 0, 0);
        pm.V3(1.0f, pz0Var.getAdditionalSubtitleTextView(), this.l4, false);
        pz0Var.getAdditionalSubtitleTextView().setTextColor(ave.t0(i2));
        int i3 = ave.Ug;
        bwe.l(pz0Var, 6, i3, null);
        pz0Var.setBackButtonImage(2131231249);
        pz0Var.setOccupyStatusBar(false);
        pz0Var.setAllowOverlayTitle(false);
        int i4 = ave.Qg;
        bwe.l(pz0Var, 1, i4, null);
        bwe.l(pz0Var, 3, ave.t8, null);
        bwe.c(pz0Var, i4);
        bwe.l(pz0Var, 6, i3, null);
        pz0Var.setActionBarMenuOnItemClick(new aa2(this, launchActivity, (byte) 1));
        h4c groupCallPeer = h4cVar != null ? h4cVar : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            ?? tLObject = new TLObject();
            this.t2 = tLObject;
            i = i4;
            tLObject.user_id = l5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof j4c) {
                ?? tLObject2 = new TLObject();
                this.t2 = tLObject2;
                tLObject2.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof r4c) {
                ?? tLObject3 = new TLObject();
                this.t2 = tLObject3;
                tLObject3.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof n4c) {
                ?? tLObject4 = new TLObject();
                this.t2 = tLObject4;
                tLObject4.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new jb5(this, (byte) 2);
        l5Var.c().b(this, ws7.x2);
        l5Var.c().b(this, ws7.O0);
        l5Var.c().b(this, ws7.V);
        l5Var.c().b(this, ws7.w1);
        l5Var.c().b(this, ws7.C2);
        l5Var.c().b(this, ws7.G0);
        l5Var.c().b(this, ws7.l0);
        l5Var.c().b(this, 2);
        l5Var.c().b(this, ws7.A2);
        l5Var.c().b(this, ws7.z2);
        l5Var.c().b(this, ws7.Y3);
        ws7.e().b(this, ws7.W4);
        ws7.e().b(this, ws7.E2);
        this.X1 = launchActivity.getResources().getDrawable(2131232760).mutate();
        a79 a79Var = new a79(2131624360, pm.M(46.0f), pm.M(46.0f), true, null);
        this.C2 = a79Var;
        this.D2 = new a79(2131624061, pm.M(46.0f), pm.M(46.0f), true, null);
        ad5 ad5Var = new ad5(this, launchActivity);
        this.D1 = ad5Var;
        this.b = ad5Var;
        ad5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (h4cVar != null) {
            kpa kpaVar = new kpa(launchActivity);
            this.M1 = kpaVar;
            kpaVar.setGravity(17);
            kpaVar.setTextColor(-1);
            kpaVar.setTypeface(pm.o());
            kpaVar.setTextSize(18);
            kpaVar.k(rf6.L0(2131742843));
            this.b.addView(kpaVar, g2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            bd5 bd5Var = new bd5(this, launchActivity);
            this.N1 = bd5Var;
            bd5Var.setGravity(17);
            bd5Var.setTextColor(-1);
            bd5Var.setTypeface(pm.o());
            bd5Var.setTextSize(60);
            this.b.addView(bd5Var, g2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            kpa kpaVar2 = new kpa(launchActivity);
            this.O1 = kpaVar2;
            kpaVar2.setGravity(17);
            kpaVar2.setTextColor(-1);
            kpaVar2.setTypeface(pm.o());
            kpaVar2.setTextSize(18);
            this.b.addView(kpaVar2, g2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        mx mxVar = new mx(this, launchActivity);
        this.I1 = mxVar;
        mxVar.setClipToPadding(false);
        mxVar.setClipChildren(false);
        hd5 hd5Var = new hd5(this);
        this.P1 = hd5Var;
        hd5Var.o = t43Var;
        hd5Var.d = (short) 350;
        hd5Var.c = (short) 350;
        hd5Var.e = (short) 350;
        hd5Var.C = false;
        mxVar.setItemAnimator(hd5Var);
        mxVar.setOnScrollListener(new yb5(this, (byte) 2));
        mxVar.setVerticalScrollBarEnabled(false);
        getContext();
        ig4 ig4Var = new ig4(t5 ? 6 : 2, mxVar);
        this.Q1 = ig4Var;
        mxVar.setLayoutManager(ig4Var);
        vb5 vb5Var = new vb5(this, (byte) 0);
        this.l1 = vb5Var;
        ig4Var.O = vb5Var;
        mxVar.i(new ys(this, (byte) 9));
        ig4Var.W = false;
        this.b.addView(mxVar, g2i.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        mxVar.setAdapter(md5Var);
        mxVar.setTopBottomSelectorRadius(13);
        bwe.I(ave.Ng, mxVar);
        mxVar.setOnItemClickListener(new qu2(this, launchActivity, ed2Var, (byte) 13));
        mxVar.setOnItemLongClickListener(new jb5(this, (byte) 3));
        rb9 rb9Var = new rb9(launchActivity);
        this.e4 = rb9Var;
        this.b.addView(rb9Var, g2i.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        of5 of5Var = new of5(ed2Var, this.a, this);
        this.f4 = of5Var;
        rb9Var.setAdapter(of5Var);
        va5 va5Var = new va5(6, false);
        rb9Var.setLayoutManager(va5Var);
        va5Var.O = new vb5(this, (byte) 1);
        rb9Var.setOnItemClickListener(new fb9(this) {
            public final rd5 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i6, View view) {
                byte b = r2;
                rd5 rd5Var = this.b;
                switch (b) {
                    case 0:
                        vd5 vd5Var = (vd5) view;
                        if (vd5Var.getVideoParticipant() == null) {
                            rd5Var.R0(new fd2(vd5Var.getParticipant(), false));
                            return;
                        } else {
                            rd5Var.R0(vd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        xd5 xd5Var = (xd5) view;
                        if (xd5Var.getParticipant() != null) {
                            rd5Var.R0(xd5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        ad3 ad3Var = new ad3();
        ad3Var.C = false;
        ad3Var.o = t43Var;
        ad3Var.d = (short) 350;
        ad3Var.c = (short) 350;
        ad3Var.e = (short) 350;
        rb9Var.setItemAnimator(new xb5(this));
        rb9Var.setOnScrollListener(new yb5(this, (byte) 0));
        of5Var.H(rb9Var, false, false);
        rb9Var.setVisibility(8);
        zb5 zb5Var = new zb5(this, launchActivity);
        this.n1 = zb5Var;
        int t0 = ave.t0(ave.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, pm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        bm0 bm0Var = new bm0(9);
        this.F2 = bm0Var;
        bm0 bm0Var2 = new bm0(12);
        this.G2 = bm0Var2;
        bm0Var.a = pm.M(62.0f) * 0.45454547f;
        bm0Var.b = pm.M(72.0f) * 0.45454547f;
        bm0Var.b();
        bm0Var2.a = pm.M(65.0f) * 0.45454547f;
        bm0Var2.b = pm.M(75.0f) * 0.45454547f;
        bm0Var2.b();
        int i6 = ave.rh;
        bm0Var.d.setColor(en2.p(ave.t0(i6), 38));
        bm0Var2.d.setColor(en2.p(ave.t0(i6), 76));
        kvf kvfVar = new kvf(launchActivity, 50.0f);
        this.r1 = kvfVar;
        kvfVar.setCheckable(true);
        kvfVar.setTextSize(12);
        zb5Var.a(kvfVar);
        kvfVar.setOnClickListener(new gb5(this, (byte) 8));
        kvf kvfVar2 = new kvf(launchActivity, 50.0f);
        this.q1 = kvfVar2;
        kvfVar2.setCheckable(true);
        kvfVar2.setTextSize(12);
        kvfVar2.d(false, false);
        kvfVar2.setCrossOffset(-pm.O(3.5f));
        kvfVar2.c(2131230930, -1, 0, 1.0f, true, rf6.L0(2131742897), false, false);
        kvf kvfVar3 = new kvf(launchActivity, 50.0f);
        this.o1 = kvfVar3;
        kvfVar3.setCheckable(true);
        kvfVar3.setTextSize(12);
        kvfVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        kvfVar3.addView((View) imageView, g2i.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        a79 a79Var2 = new a79(2131623962, pm.M(24.0f), pm.M(24.0f), true, null);
        this.v4 = a79Var2;
        imageView.setAnimation(a79Var2);
        kvfVar3.setOnClickListener(new gb5(this, (byte) 11));
        zb5Var.a(kvfVar3);
        kvf kvfVar4 = new kvf(launchActivity, 50.0f);
        this.p1 = kvfVar4;
        kvfVar4.setCheckable(true);
        kvfVar4.setTextSize(12);
        kvfVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        this.T1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = 2131231177;
        imageView2.setImageResource(2131231177);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        kvfVar4.addView(imageView2, g2i.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        kvfVar4.setOnClickListener(new gb5(this, (byte) 12));
        zb5Var.a(kvfVar4);
        zb5Var.a(kvfVar2);
        kvf kvfVar5 = new kvf(launchActivity, 50.0f);
        this.s1 = kvfVar5;
        kvfVar5.setTextSize(12);
        kvfVar5.c(2131230922, -1, ave.t0(ave.mh), 0.3f, false, rf6.L0(2131742772), false, false);
        kvfVar5.setOnClickListener(new View.OnClickListener(this) {
            public final rd5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                rd5 rd5Var = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = rd5Var.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            rd5Var.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                rd5Var.b2[0].d(false, 1);
                                if (rd5Var.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    qc5 qc5Var = new qc5(rd5Var, launchActivity3, z2);
                                    rd5Var.s2 = qc5Var;
                                    qc5Var.setBottomPadding(rd5Var.b.getPaddingBottom());
                                    rd5Var.c.addView(rd5Var.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            rd5Var.H1(true, false);
                            rd5Var.G1(false);
                            rd5Var.S2.B();
                            rd5Var.y0(true);
                            rd5Var.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        dc5 dc5Var = rd5Var.S3;
                        bt3 bt3Var = dc5Var.l0;
                        if (dc5Var.k0) {
                            pm.r(bt3Var);
                        }
                        pm.i3(bt3Var, 3000L);
                        dc5Var.k0 = true;
                        ed2 ed2Var2 = rd5Var.S2;
                        if (ed2Var2 != null && !ed2Var2.k()) {
                            rd5Var.A1();
                            rd5.h1(launchActivity3, new ib5(rd5Var, (byte) 4), false, false);
                            return;
                        }
                        rd5Var.dismiss();
                        return;
                }
            }
        });
        kvf kvfVar6 = new kvf(launchActivity, 50.0f);
        this.t1 = kvfVar6;
        kvfVar6.setCheckable(true);
        kvfVar6.b(true, false);
        kvfVar6.setTextSize(12);
        kvfVar6.c(2131231193, -1, 0, 1.0f, true, rf6.L0(2131742702), false, false);
        aj1 aj1Var = new aj1((byte) 2, launchActivity, this);
        this.v1 = aj1Var;
        aj1Var.setAnimation(a79Var);
        aj1Var.setScaleType(ImageView.ScaleType.CENTER);
        kvf kvfVar7 = new kvf(launchActivity, 50.0f);
        this.u1 = kvfVar7;
        kvfVar7.setDrawBackground(false);
        kvfVar7.setTextSize(12);
        kvfVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        kvfVar7.addView(aj1Var, g2i.e(50, 50, 49));
        zb5Var.a(kvfVar7);
        kvfVar7.setOnClickListener(new ce3(this));
        zb5Var.a(kvfVar6);
        zb5Var.a(kvfVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(pm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(ave.t0(ave.xh));
        pz0Var.setAlpha(0.0f);
        pz0Var.getBackButton().setScaleX(0.9f);
        pz0Var.getBackButton().setScaleY(0.9f);
        pz0Var.getBackButton().setTranslationX(-pm.M(14.0f));
        pz0Var.getTitleTextView().setTranslationY(pm.M(23.0f));
        pz0Var.getSubtitleTextView().setTranslationY(pm.M(20.0f));
        pz0Var.getAdditionalSubtitleTextView().setTranslationY(pm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (t6) null, ave.t0(i));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231253);
        t7Var.setContentDescription(rf6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new jb5(this, (byte) 5));
        int i7 = ave.Rg;
        bwe.Q(t7Var, ave.c0(ave.t0(i7), 6), null, bwe.M(i7));
        t7Var.setOnClickListener(new gb5(this, (byte) 0));
        t7Var.P(ave.t0(i), false);
        t7Var.P(ave.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (t6) null, ave.t0(i));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232444);
        t7Var2.setContentDescription(rf6.L0(2131754803));
        bwe.Q(t7Var2, ave.c0(ave.t0(i7), 6), null, bwe.M(i7));
        t7Var2.setOnClickListener(new gb5(this, (byte) 1));
        t7 t7Var3 = new t7(launchActivity, (t6) null, ave.t0(i));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232367);
        t7Var3.setContentDescription(rf6.L0(2131754803));
        bwe.Q(t7Var3, ave.c0(ave.t0(i7), 6), null, bwe.M(i7));
        t7Var3.setOnClickListener(new gb5(this, (byte) 2));
        bc5 bc5Var = new bc5(this, launchActivity, launchActivity, (byte) 0);
        this.W2 = bc5Var;
        b72 b72Var = new b72(launchActivity, (byte) 9);
        this.F1 = b72Var;
        b72Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        w8 w8Var = new w8(this, getContext());
        this.X2 = w8Var;
        bwe.X(w8Var, i, this.K0);
        w8Var.setTextSize(1, 11.0f);
        w8Var.setText(rf6.L0(2131742882));
        w8Var.setMaxLines(1);
        w8Var.setGravity(17);
        w8Var.setTypeface(pm.o());
        h4c h4cVar2 = groupCallPeer;
        w8Var.setPadding(pm.M(8.0f), pm.M(0.0f), pm.M(8.0f), pm.M(0.0f));
        if (!e1()) {
            w8Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.addView(bc5Var, g2i.l(1.0f, 0, -2));
        linearLayout.addView(w8Var, g2i.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(b72Var, g2i.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, g2i.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(pz0Var, g2i.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, g2i.o(48, 48));
        linearLayout2.addView(t7Var2, g2i.o(48, 48));
        linearLayout2.addView(t7Var, g2i.o(48, 48));
        this.b.addView(linearLayout2, g2i.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        bwe.h(ave.P5, null, view);
        this.b.addView(view, g2i.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            this.b2[i8] = new rs1((byte) 2, launchActivity, this);
            this.b2[i8].setAdditionalTranslationY(pm.M(10.0f));
            this.b2[i8].setTranslationZ(pm.M(5.0f));
            this.b.addView(this.b2[i8], g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        m5 m5Var = new m5(launchActivity, true);
        this.c2 = m5Var;
        m5Var.setTag(2131296439, 240);
        this.a3.h(m5Var, pm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i9 = ave.Ng;
        bwe.Q(m5Var, ave.W(ave.t0(i9), 6, 6), null, bwe.M(i9));
        t7 t7Var4 = this.a3;
        c8 d = t7Var4.d(1, 0, null, rf6.L0(2131742809), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, rf6.L0(2131742762), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i10 = ave.fh;
        d.setCheckColor(i10);
        d.d(ave.t0(i10), ave.t0(i10));
        d2.setCheckColor(i10);
        d2.d(ave.t0(i10), ave.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(ave.t0(ave.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, rf6.L0(2131742807), 10, true, 2131232445);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, rf6.L0(2131742690), 11, true, 2131232276);
        this.g3 = f2;
        f2.setItemHeight(56);
        fc6 fc6Var = new fc6(ec6.a());
        this.i3 = fc6Var;
        c8 f3 = this.a3.f(fc6Var, rf6.L0(2131744730), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232375);
        f3.setSubtext(rf6.L0(ec6.a() ? 2131744728 : 2131744729));
        f3.getRightIcon().setBackground(ave.c0(ave.t0(i9), 1));
        int i11 = (rf6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = rf6.a0;
        rightIcon.setLayoutParams(g2i.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(en2.f(0.3f, ave.t0(ave.Pg), -16777216));
        boolean z3 = rf6.a0;
        FrameLayout.LayoutParams d3 = g2i.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        int i12 = 0;
        for (int i13 = 2; i12 < i13; i13 = 2) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = rf6.a0 ? pm.M(60.0f) : 0;
                layoutParams.rightMargin = rf6.a0 ? 0 : pm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
            i12++;
        }
        this.h3.getRightIcon().setContentDescription(rf6.L0(2131744701));
        this.h3.getRightIcon().setOnClickListener(new gb5(this, (byte) 3));
        TextView b = this.a3.b(en2.f(0.3f, ave.t0(ave.Pg), -16777216));
        this.u3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, rf6.L0(gd2.W(this.R2) ? 2131742893 : 2131742792), 6, true, 2131232131);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, rf6.L0(2131742793), 7, false, 2131232291);
        this.l3 = f5;
        c8 e = this.a3.e(3, 2131232218, rf6.L0(2131742745));
        this.d3 = e;
        nd5 nd5Var = new nd5();
        this.V2 = nd5Var;
        c8 e2 = this.a3.e(9, 2131232367, rf6.L0(2131742844));
        this.n3 = e2;
        c8 f6 = this.a3.f(nd5Var, rf6.L0(2131742756), 5, true, 0);
        this.m3 = f6;
        nd5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, 2131231908, rf6.L0(2131742892));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, 2131230781, rf6.L0(2131742894));
        this.s3 = e4;
        c8 e5 = this.a3.e(4, 2131232102, rf6.L0(c1() ? 2131742787 : gd2.W(this.R2) ? 2131742889 : 2131742788));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(ave.t0(ave.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i14 = ave.Qg;
        e3.d(ave.t0(i14), ave.t0(i14));
        e4.d(ave.t0(i14), ave.t0(i14));
        this.f3.d(ave.t0(i14), ave.t0(i14));
        this.g3.d(ave.t0(i14), ave.t0(i14));
        v1(this.h3, ave.t0(i14));
        int i15 = ave.eh;
        e5.d(ave.t0(i15), ave.t0(i15));
        e.d(ave.t0(i14), ave.t0(i14));
        f4.d(ave.t0(i14), ave.t0(i14));
        f5.d(ave.t0(i14), ave.t0(i14));
        f6.d(ave.t0(i14), ave.t0(i14));
        e2.d(ave.t0(i14), ave.t0(i14));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new fd5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new gb5(this, (byte) 4));
        pv pvVar = new pv((byte) 24, launchActivity, this);
        this.d4 = pvVar;
        cc5 cc5Var = new cc5(this);
        this.C4 = cc5Var;
        pvVar.setClipToPadding(false);
        cc5Var.C = false;
        cc5Var.o = t43.f;
        cc5Var.d = (short) 350;
        cc5Var.c = (short) 350;
        cc5Var.e = (short) 350;
        pvVar.setItemAnimator(cc5Var);
        pvVar.setOnScrollListener(new yb5(this, (byte) 1));
        pvVar.setClipChildren(false);
        l86 l86Var = new l86();
        l86Var.i1(0);
        pvVar.setLayoutManager(l86Var);
        wd5 wd5Var = new wd5(ed2Var, this.a, this);
        this.g4 = wd5Var;
        pvVar.setAdapter(wd5Var);
        wd5Var.F(pvVar, false);
        pvVar.setOnItemClickListener(new fb9(this) {
            public final rd5 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i62, View view4) {
                byte b2 = r2;
                rd5 rd5Var = this.b;
                switch (b2) {
                    case 0:
                        vd5 vd5Var = (vd5) view4;
                        if (vd5Var.getVideoParticipant() == null) {
                            rd5Var.R0(new fd2(vd5Var.getParticipant(), false));
                            return;
                        } else {
                            rd5Var.R0(vd5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        xd5 xd5Var = (xd5) view4;
                        if (xd5Var.getParticipant() != null) {
                            rd5Var.R0(xd5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        pvVar.setOnItemLongClickListener(new jb5(this, (byte) 0));
        pvVar.setVisibility(8);
        pvVar.i(new di3((byte) 6));
        dc5 dc5Var = new dc5(this, launchActivity, this.I1, pvVar, this.Q3, this.S2, this);
        this.S3 = dc5Var;
        dc5Var.setClipChildren(false);
        wd5Var.E(this.Q3, dc5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, dc5Var);
        }
        ec5 ec5Var = new ec5(this, launchActivity);
        this.s4 = ec5Var;
        fc5 fc5Var = new fc5(this, launchActivity, this.G1, this.I1, ec5Var);
        this.k1 = fc5Var;
        fc5Var.setImagesLayerNum(Integer.MAX_VALUE);
        fc5Var.setInvalidateWithParent(true);
        ec5Var.setProfileGalleryView(fc5Var);
        hc5 hc5Var = new hc5(this, launchActivity);
        this.r4 = hc5Var;
        hc5Var.setVisibility(8);
        fc5Var.setVisibility(0);
        fc5Var.b(new sw(this, (byte) 1));
        wb wbVar = new wb((byte) 16, launchActivity, this);
        this.T3 = wbVar;
        this.b.addView(dc5Var);
        dc5Var.addView(pvVar, g2i.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, g2i.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, g2i.e(-1, 0, 83));
        ke5 ke5Var = new ke5(launchActivity);
        this.U1 = ke5Var;
        ke5Var.setDelegate(new ic5(this));
        ke5Var.setClickCellDelegate(new b93(this));
        ed2 ed2Var2 = this.S2;
        if (ed2Var2 != null) {
            ke5Var.J0(this.m1.a, ed2Var2.h(false));
        }
        this.b.addView(ke5Var, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        hc6 hc6Var = new hc6(launchActivity);
        this.j3 = hc6Var;
        hc6Var.setOnContentHeightChanged(new ib5(this, (byte) 1));
        this.b.addView(hc6Var, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new ec6(new wb5(this));
        xo xoVar = new xo(launchActivity, false, true, true);
        this.E1 = xoVar;
        xoVar.setGravity(17);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTextColor(-1);
        xoVar.b(0.4f, 320L, t43.h);
        xoVar.setTypeface(pm.o());
        this.b.addView(this.n1);
        jc5 jc5Var = new jc5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = jc5Var;
        jc5Var.N = true;
        jc5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        jc5Var.getEditText().setLinkTextColor(-11683585);
        jc5Var.setHint(rf6.L0(2131743341));
        jc5Var.getEditText().addTextChangedListener(new ez4(this, (byte) 3));
        jc5Var.v();
        kc5 kc5Var = new kc5(this, launchActivity);
        this.y1 = kc5Var;
        this.b.addView(kc5Var, g2i.c(-1.0f, -1));
        c6 c6Var = new c6(launchActivity, (byte) 19);
        this.x1 = c6Var;
        c6Var.addView(jc5Var, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        c6Var.addView(xoVar, g2i.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        xoVar.setTranslationY(-pm.M(20.0f));
        this.b.addView(c6Var, g2i.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        this.B1 = imageView3;
        int i16 = ave.c6;
        bwe.R(imageView3, ave.d0(O(i16), 1, -1), null, bwe.M(i16), this.K0);
        int i17 = ave.Z6;
        wue wueVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView3, i17, wueVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230875);
        imageView3.setOnClickListener(new gb5(this, (byte) 5));
        ImageView imageView4 = new ImageView(launchActivity);
        this.A1 = imageView4;
        bwe.R(imageView4, ave.d0(O(i16), 1, -1), null, bwe.M(i16), this.K0);
        bwe.s(imageView4, ave.p6, this.K0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231469);
        imageView4.setOnClickListener(new gb5(this, (byte) 6));
        c6Var.addView(imageView3, g2i.e(48, 48, 85));
        c6Var.addView(imageView4, g2i.e(48, 48, 85));
        this.b.addView(wbVar);
        hc5Var.addView(fc5Var, g2i.c(-1.0f, -1));
        hc5Var.addView(ec5Var, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(hc5Var, g2i.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        y0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (h4cVar != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (gd2.T(this.R2) && (iqbVar2 = this.R2) != null && !iqbVar2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, g2i.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            vv7 vv7Var = new vv7(launchActivity);
            vv7Var.setTextColor(-1);
            vv7Var.setSelectorColor(-9598483);
            vv7Var.setTextOffset(pm.M(10.0f));
            vv7Var.setItemCount(5);
            vv7 vv7Var2 = new vv7(launchActivity);
            vv7Var2.setItemCount(5);
            vv7Var2.setTextColor(-1);
            vv7Var2.setSelectorColor(-9598483);
            vv7Var2.setTextOffset(-pm.M(10.0f));
            vv7 vv7Var3 = new vv7(launchActivity);
            vv7Var3.setItemCount(5);
            vv7Var3.setTextColor(-1);
            vv7Var3.setSelectorColor(-9598483);
            vv7Var3.setTextOffset(-pm.M(34.0f));
            w8 w8Var2 = new w8(launchActivity);
            this.L1 = w8Var2;
            w8Var2.setLines(1);
            w8Var2.setSingleLine(true);
            w8Var2.setEllipsize(TextUtils.TruncateAt.END);
            w8Var2.setGravity(17);
            w8Var2.setTextColor(-1);
            w8Var2.setTypeface(pm.o());
            w8Var2.setTextSize(1, 14.0f);
            this.b.addView(w8Var2, g2i.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            w8Var2.setOnClickListener(new lb5(this, vv7Var, vv7Var2, vv7Var3, iqbVar, l5Var, h4cVar2, (byte) 0));
            nj njVar = new nj(launchActivity, vv7Var, vv7Var2, vv7Var3, (byte) 7);
            launchActivity2 = launchActivity;
            this.J1 = njVar;
            njVar.setWeightSum(1.0f);
            njVar.setOrientation(0);
            this.b.addView(njVar, g2i.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i18 = calendar.get(1);
            int i19 = calendar.get(6);
            njVar.addView(vv7Var, g2i.l(0.5f, 0, 270));
            vv7Var.setMinValue(0);
            vv7Var.setMaxValue(365);
            vv7Var.setWrapSelectorWheel(false);
            vv7Var.setFormatter(new jo0(currentTimeMillis, calendar, i18, (byte) 1));
            zu zuVar = new zu(this, vv7Var, vv7Var2, vv7Var3, (byte) 12);
            vv7Var.setOnValueChangedListener(zuVar);
            vv7Var2.setMinValue(0);
            vv7Var2.setMaxValue(23);
            njVar.addView(vv7Var2, g2i.l(0.2f, 0, 270));
            vv7Var2.setFormatter(new c85((byte) 4));
            vv7Var2.setOnValueChangedListener(zuVar);
            vv7Var3.setMinValue(0);
            vv7Var3.setMaxValue(59);
            vv7Var3.setValue(0);
            vv7Var3.setFormatter(new c85((byte) 5));
            njVar.addView(vv7Var3, g2i.l(0.3f, 0, 270));
            vv7Var3.setOnValueChangedListener(zuVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i20 = calendar.get(6);
            int i21 = calendar.get(12);
            int i22 = calendar.get(11);
            vv7Var.setValue(i19 != i20 ? 1 : 0);
            vv7Var3.setValue(i21);
            vv7Var2.setValue(i22);
            sk.g(w8Var2, textView, 0L, 604800L, 2, vv7Var, vv7Var2, vv7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        pc5 pc5Var = new pc5(this, (ViewGroup) getWindow().getDecorView(), this.b, (byte) 0);
        this.U3 = pc5Var;
        pc5Var.E = new gc5(this);
        fc5Var.setPinchToZoomHelper(pc5Var);
        this.q1.setOnClickListener(new View.OnClickListener(this) {
            public final rd5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view6) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                rd5 rd5Var = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = rd5Var.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            rd5Var.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                rd5Var.b2[0].d(false, 1);
                                if (rd5Var.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    qc5 qc5Var = new qc5(rd5Var, launchActivity3, z22);
                                    rd5Var.s2 = qc5Var;
                                    qc5Var.setBottomPadding(rd5Var.b.getPaddingBottom());
                                    rd5Var.c.addView(rd5Var.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            rd5Var.H1(true, false);
                            rd5Var.G1(false);
                            rd5Var.S2.B();
                            rd5Var.y0(true);
                            rd5Var.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        dc5 dc5Var2 = rd5Var.S3;
                        bt3 bt3Var = dc5Var2.l0;
                        if (dc5Var2.k0) {
                            pm.r(bt3Var);
                        }
                        pm.i3(bt3Var, 3000L);
                        dc5Var2.k0 = true;
                        ed2 ed2Var22 = rd5Var.S2;
                        if (ed2Var22 != null && !ed2Var22.k()) {
                            rd5Var.A1();
                            rd5.h1(launchActivity3, new ib5(rd5Var, (byte) 4), false, false);
                            return;
                        }
                        rd5Var.dismiss();
                        return;
                }
            }
        });
        F1(false);
        A1();
        G1(false);
        H1(false, false);
        q1(0.0f);
        I1();
        this.b.addView(new FrameLayout(launchActivity2), g2i.e(-1, 200, 87));
        this.t1.setOnClickListener(new gb5(this, (byte) 7));
        E0();
        u8i.a(this.q1);
        u8i.a(this.r1);
        u8i.a(this.o1);
        u8i.a(this.p1);
        u8i.a(this.u1);
        u8i.a(this.s1);
        u8i.a(this.t1);
        ViewGroup viewGroup2 = this.b;
        jb5 jb5Var = new jb5(this, (byte) 1);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(viewGroup2, jb5Var);
    }

    public static void O0(LaunchActivity launchActivity, l5 l5Var, iqb iqbVar, h4c h4cVar, boolean z, String str) {
        LaunchActivity launchActivity2;
        rd5 rd5Var;
        tyb tybVar;
        ed2 ed2Var;
        if (r5 == null && ev9.T0 == null) {
            if (h4cVar == null) {
                if (VoIPService.getSharedInstance() != null && (ed2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    tyb tybVar2 = ed2Var.b;
                    if (tybVar2 != null && tybVar2.rtmp_stream && !ed2Var.k()) {
                        if (ev9.T0 == null && launchActivity != null) {
                            ev9 ev9Var = new ev9(launchActivity, l5Var, ed2Var, gg7.w1(l5Var.a).O0(Long.valueOf(ed2Var.c)));
                            ev9.T0 = ev9Var;
                            ev9Var.show();
                            return;
                        }
                        return;
                    }
                    iqb O0 = gg7.w1(l5Var.a).O0(Long.valueOf(ed2Var.c));
                    ed2Var.b(true);
                    rd5Var = new rd5(launchActivity, l5Var, ed2Var, O0, null, z, str);
                    r5 = rd5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                ed2 i1 = gg7.w1(l5Var.a).i1(iqbVar.id, false, null);
                if (i1 == null || (tybVar = i1.b) == null || !tybVar.rtmp_stream || i1.k()) {
                    launchActivity2 = launchActivity;
                    rd5 rd5Var2 = new rd5(launchActivity2, l5Var, i1, iqbVar, h4cVar, z, str);
                    r5 = rd5Var2;
                    rd5Var = rd5Var2;
                } else {
                    return;
                }
            }
            rd5Var.a2 = launchActivity2;
            pm.h3(new hp3((byte) 10));
        }
    }

    public static String S0(int i) {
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
                return rf6.M0(2131742911, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return rf6.M0(2131742909, null);
            } else {
                return rf6.M0(2131742908, null);
            }
        }
        return rf6.M0(2131742907, null);
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return rf6.a0(null, null, 2131742905, str);
            }
            return rf6.M0(2131742906, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return rf6.M0(2131742904, null);
            }
            return rf6.M0(2131742903, null);
        } else {
            return rf6.M0(2131742902, null);
        }
    }

    public static String X0() {
        String[] strArr = pz3.h[(int) Math.floor(Math.random() * 8.0d)];
        return strArr[(int) Math.floor(Math.random() * strArr.length)];
    }

    public static boolean d1(int i) {
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
            return false;
        }
        return true;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        int M;
        int M2;
        tyb tybVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            iqb chat = sharedInstance.getChat();
            ed2 ed2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && gd2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                bf bfVar = alertDialog$Builder.a;
                if (isConference) {
                    bfVar.V = rf6.M0(2131742876, null);
                    bfVar.X = rf6.M0(2131742877, null);
                } else if (gd2.W(chat)) {
                    bfVar.V = rf6.M0(2131742879, null);
                    bfVar.X = rf6.M0(2131742880, null);
                } else {
                    bfVar.V = rf6.M0(2131742769, null);
                    bfVar.X = rf6.M0(2131742770, null);
                }
                sharedInstance.getAccount();
                bh2[] bh2VarArr = new bh2[1];
                LinearLayout j = dd8.j(context, 1);
                if (!sharedInstance.isConference() || (ed2Var != null && (tybVar = ed2Var.b) != null && tybVar.creator)) {
                    bh2 bh2Var = new bh2(context, 1);
                    bh2VarArr[0] = bh2Var;
                    bh2Var.setBackground(ave.L0(false));
                    if (z) {
                        bh2VarArr[0].setTextColor(ave.v0(null, ave.d5, false));
                    } else {
                        bh2VarArr[0].setTextColor(ave.v0(null, ave.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) bh2VarArr[0].getCheckBoxView();
                        int i = ave.ah;
                        int i2 = ave.Yg;
                        int i3 = ave.Wg;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    bh2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        bh2VarArr[0].e(rf6.M0(2131742878, null), "", false, false, false);
                    } else if (gd2.W(chat)) {
                        bh2VarArr[0].e(rf6.M0(2131742881, null), "", false, false, false);
                    } else {
                        bh2VarArr[0].e(rf6.M0(2131742771, null), "", false, false, false);
                    }
                    bh2 bh2Var2 = bh2VarArr[0];
                    if (rf6.a0) {
                        M = pm.M(16.0f);
                    } else {
                        M = pm.M(8.0f);
                    }
                    if (rf6.a0) {
                        M2 = pm.M(8.0f);
                    } else {
                        M2 = pm.M(16.0f);
                    }
                    bh2Var2.setPadding(M, 0, M2, 0);
                    j.addView(bh2VarArr[0], g2i.o(-1, -2));
                    bh2VarArr[0].setOnClickListener(new ui(bh2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                bfVar.M = ave.Yg;
                alertDialog$Builder.j(rf6.M0(2131742772, null), new bo1(ed2Var, bh2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                if (z) {
                    bfVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        bfVar.getWindow().setType(2038);
                    } else {
                        bfVar.getWindow().setType(2003);
                    }
                    bfVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    bfVar.k(ave.v0(null, ave.dh, false));
                }
                bfVar.show();
                if (!z) {
                    TextView textView = (TextView) bfVar.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.eh, null);
                    }
                    bfVar.p(ave.v0(null, ave.Qg, false));
                    return;
                }
                return;
            }
            m1(ed2Var, false, selfId, runnable);
        }
    }

    public static void m1(ed2 ed2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ed2Var != null) {
            ArrayList arrayList = ed2Var.f;
            ArrayList arrayList2 = ed2Var.e;
            xyb xybVar = (xyb) ed2Var.d.f(j);
            if (xybVar != null) {
                ed2Var.d.e(j);
                arrayList2.remove(xybVar);
                ed2Var.g.remove(xybVar);
                int i = 0;
                while (i < arrayList.size()) {
                    if (z77.G1(((fd2) arrayList.get(i)).a.peer) == z77.G1(xybVar.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                tyb tybVar = ed2Var.b;
                tybVar.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                xyb xybVar2 = (xyb) arrayList2.get(i2);
                xybVar2.lastActiveDate = xybVar2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        ws7.e().k(ws7.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override
    public final boolean A() {
        return !this.S3.b;
    }

    public final int A0() {
        mx mxVar = this.I1;
        int childCount = mxVar.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = mxVar.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        TLObject O0;
        ed2 ed2Var;
        tyb tybVar;
        tyb tybVar2;
        int i5;
        int i6;
        iqb iqbVar;
        iqb iqbVar2;
        ed2 ed2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (ed2Var2 == null || ed2Var2.k()) {
            this.b3.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.S2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.d2) {
            return;
        }
        l5 l5Var = this.m1;
        iqb O02 = gg7.w1(l5Var.a).O0(Long.valueOf(V0()));
        if (O02 != null) {
            this.R2 = O02;
        }
        boolean y = gd2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (!y && (((gd2.T(this.R2) && ((iqbVar2 = this.R2) == null || !iqbVar2.megagroup)) || (!gd2.t0(this.R2) && !gd2.y(3, this.R2))) && (!gd2.T(this.R2) || (iqbVar = this.R2) == null || iqbVar.megagroup || !gd2.t0(iqbVar)))) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
        ed2 ed2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (ed2Var3 != null && (tybVar2 = ed2Var3.b) != null && tybVar2.can_change_messages_enabled) {
            if (tybVar2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            c8Var3.setVisibility(i5);
            if (this.S2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            c8Var2.setVisibility(i6);
        } else {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        }
        xyb xybVar = (xyb) this.S2.d.f(z77.G1(this.t2));
        ed2 ed2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (ed2Var4 != null && !ed2Var4.k() && (xybVar == null || xybVar.can_self_unmute || !xybVar.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (oia.E0) {
            i = 2131232276;
        } else {
            i = 2131232275;
        }
        c8Var4.setIcon(i);
        if (oia.E0) {
            i2 = 2131742688;
        } else {
            i2 = 2131742689;
        }
        c8Var4.setSubtext(rf6.M0(i2, null));
        ed2 ed2Var5 = this.S2;
        if (ed2Var5 != null && !ed2Var5.k() && DictationAsr.a0()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i3);
        boolean a = ec6.a();
        this.i3.a(a, false);
        if (a) {
            i4 = 2131744728;
        } else {
            i4 = 2131744729;
        }
        c8Var5.setSubtext(rf6.M0(i4, null));
        C1();
        boolean B0 = B0();
        c8 c8Var6 = this.q3;
        c8 c8Var7 = this.e3;
        c8 c8Var8 = this.m3;
        c8 c8Var9 = this.n3;
        if (B0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (e1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (c1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (this.S2.c() && !this.S2.k()) {
                c8Var9.setVisibility(0);
            } else {
                c8Var9.setVisibility(8);
            }
            t7Var2.setVisibility(8);
            boolean z4 = this.S2.w;
            nd5 nd5Var = this.V2;
            nd5Var.f = z4;
            nd5Var.d = 1.0f;
            nd5Var.invalidateSelf();
            boolean z5 = this.S2.w;
            ib5 ib5Var = this.w3;
            if (z5) {
                if (ib5Var == null) {
                    ib5 ib5Var2 = new ib5(this, (byte) 5);
                    this.w3 = ib5Var2;
                    pm.i3(ib5Var2, 1000L);
                }
                c8Var8.setText(rf6.M0(2131742731, null));
            } else {
                if (ib5Var != null) {
                    pm.r(ib5Var);
                    this.w3 = null;
                }
                c8Var8.setText(rf6.M0(2131742756, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(rf6.M0(2131742842, null), 2131232368, null);
            } else {
                c8Var9.k(rf6.M0(2131742844, null), 2131232367, null);
            }
            E1();
        } else {
            if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !B0()) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && ((this.S2.c() || z2) && !this.S2.k())) {
                if (z2) {
                    t7Var2.setVisibility(8);
                    c8Var9.setVisibility(0);
                    c8Var9.k(rf6.M0(2131742842, null), 2131232368, null);
                    c8Var9.setContentDescription(rf6.M0(2131742842, null));
                } else {
                    c8Var9.k(rf6.M0(2131742844, null), 2131232367, null);
                    c8Var9.setContentDescription(rf6.M0(2131742844, null));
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
        c8 c8Var10 = this.l3;
        if (B02 && this.S2.b.can_change_join_muted && !c1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        if (c1() && ((ed2Var = this.S2) == null || (tybVar = ed2Var.b) == null || !tybVar.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        t7Var.R(4, z3);
        this.f3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility != 0 && c8Var10.getVisibility() != 0 && c8Var.getVisibility() != 0 && c8Var9.getVisibility() != 0 && c8Var8.getVisibility() != 0 && c8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        m5 m5Var = this.c2;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.T2) && !e1() && this.t2 != null) {
            m5Var.setVisibility(0);
            long G1 = z77.G1(this.t2);
            boolean D = nth.D(G1);
            int i7 = l5Var.a;
            if (D) {
                O0 = gg7.w1(i7).b2(Long.valueOf(G1));
            } else {
                O0 = gg7.w1(i7).O0(Long.valueOf(-G1));
            }
            m5Var.setObject(O0);
        } else {
            m5Var.setVisibility(8);
        }
        iqb iqbVar3 = this.R2;
        if (iqbVar3 != null && !gd2.W(iqbVar3) && e1() && c8Var.getVisibility() == 8) {
            t7Var.setVisibility(8);
        } else {
            t7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != pm.M(96.0f)) {
            layoutParams.rightMargin = pm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(pm.M(48.0f) << 1);
    }

    public final boolean B0() {
        tyb tybVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            ed2 ed2Var = this.S2;
            if (ed2Var != null && (tybVar = ed2Var.b) != null && tybVar.creator) {
                return true;
            }
            return false;
        }
        return gd2.w(14, this.R2);
    }

    public final void B1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd5.B1():void");
    }

    @Override
    public final void C() {
        LaunchActivity launchActivity;
        ed2 ed2Var;
        ed2 ed2Var2;
        tyb tybVar;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        dc5 dc5Var = this.S3;
        if (dc5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((qe5) arrayList2.get(i)).f();
                dc5Var.removeView((View) arrayList2.get(i));
                ((qe5) arrayList2.get(i)).e();
                ((qe5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (dc5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(dc5Var);
            }
        }
        ec6 ec6Var = this.k3;
        if (ec6Var.d) {
            ec6Var.d = false;
            Thread thread = ec6Var.e;
            if (thread != null) {
                thread.interrupt();
                ec6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.C();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        we5.k(getContext());
        ed2 ed2Var3 = this.S2;
        if (ed2Var3 != null) {
            ArrayList arrayList3 = ed2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((xyb) arrayList3.get(i2)).hasCameraFrame = 0;
                ((xyb) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((xyb) arrayList3.get(i2)).videoIndex = 0;
            }
            ed2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.n2 && (launchActivity = this.a2) != null && !launchActivity.isFinishing() && (ed2Var = this.S2) != null) {
            LaunchActivity launchActivity2 = this.a2;
            l5 l5Var = this.m1;
            long j = ed2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ed2Var2 = sharedInstance.groupCall) != null && (tybVar = ed2Var2.b) != null && tybVar.id == j) {
                O0(launchActivity2, l5Var, null, null, false, null);
            } else {
                ws7.e().a(new wc5(j, launchActivity2, l5Var), ws7.w2);
            }
        }
    }

    public final void C0() {
        if (this.J3) {
            this.J3 = false;
            pm.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void C1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        ed2 ed2Var;
        if (this.k3 != null) {
            int i = 0;
            if (ec6.a() && (ed2Var = this.S2) != null && !ed2Var.k() && r5 == this) {
                z = true;
            } else {
                z = false;
            }
            ec6 ec6Var = this.k3;
            if (z) {
                if (!ec6Var.d) {
                    final ec6 ec6Var2 = this.k3;
                    Context context = getContext();
                    int i2 = this.m1.a;
                    iqb iqbVar = this.R2;
                    if (iqbVar != null) {
                        j = -iqbVar.id;
                    } else {
                        j = 0;
                    }
                    if (!ec6Var2.d) {
                        ec6Var2.d = true;
                        final oh2 w0 = DictationAsr.w0(dp3.f(context, i2, j));
                        boolean M = DictationAsr.M();
                        ec6Var2.c = M;
                        if (M) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                io3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        io3 io3Var = k0[i3];
                                        if (DictationAsr.N(io3Var) && DictationAsr.V(io3Var)) {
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
                        sb.append(w0);
                        if (ec6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        dd8.q(str, sb);
                        DictationAsr.O0((io3) w0.b, false, new jo3() {
                            @Override
                            public final void a(boolean z3) {
                                ec6 ec6Var3 = ec6.this;
                                oh2 oh2Var = w0;
                                if (!ec6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    ec6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new b36(ec6Var3, oh2Var, (byte) 18), "LiveCaptions");
                                ec6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (ec6Var.d) {
                ec6 ec6Var3 = this.k3;
                if (ec6Var3.d) {
                    ec6Var3.d = false;
                    Thread thread = ec6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        ec6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                hc6 hc6Var = this.j3;
                hc6Var.getClass();
                ArrayList arrayList = new ArrayList(hc6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gc6 gc6Var = (gc6) obj;
                    hc6Var.a.remove(gc6Var);
                    hc6Var.removeView(gc6Var);
                }
            }
        }
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd5.D0():void");
    }

    public final void D1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd5.D1(int, boolean):void");
    }

    public final void E0() {
        this.x1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom());
        this.y1.invalidate();
        L0();
        K0();
        I0();
        J0();
        M0();
        this.n1.setAlpha(1.0f - this.n5.e);
        F0();
        H0();
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        ed2 ed2Var = this.S2;
        int i = currentTime - ed2Var.b.record_start_date;
        boolean z = ed2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(pm.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void F0() {
        int i;
        float f = this.v3.b.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        c6 c6Var = this.x1;
        c6Var.setAlpha(f);
        kc5 kc5Var = this.y1;
        kc5Var.setAlpha(f);
        if (c6Var.getVisibility() != i) {
            c6Var.setVisibility(i);
            kc5Var.setVisibility(i);
            if (i == 8) {
                jc5 jc5Var = this.z1;
                if (jc5Var.isFocused()) {
                    jc5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        float interpolation;
        float f;
        nj njVar = this.J1;
        if ((njVar == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (njVar == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            bt3 bt3Var = this.n4;
            pm.r(bt3Var);
            bt3Var.run();
            ed2 ed2Var = this.S2;
            mx mxVar = this.I1;
            if (ed2Var != null && !ed2Var.k()) {
                mxVar.setVisibility(0);
            } else {
                mxVar.setVisibility(4);
            }
            boolean W = gd2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(rf6.M0(2131742896, null));
            } else {
                c8Var.setText(rf6.M0(2131742803, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (t43.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            t43 t43Var = t43.f;
            this.O2 = t43Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * t43Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        njVar.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        bd5 bd5Var = this.N1;
        bd5Var.setAlpha(f);
        bd5Var.setScaleX(interpolation);
        bd5Var.setScaleY(interpolation);
        w8 w8Var = this.L1;
        w8Var.setScaleX(f3);
        w8Var.setScaleY(f3);
        w8Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != njVar.getVisibility()) {
            njVar.setVisibility(i);
            w8Var.setVisibility(i);
        }
    }

    public final void G1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        kvf kvfVar = this.r1;
        if (kvfVar != null && kvfVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            zb5 zb5Var = this.n1;
            boolean z5 = false;
            if (sharedInstance == null) {
                kvfVar.c(2131232450, -1, 0, 0.3f, true, rf6.M0(2131742845, null), false, z);
                if (!gd2.t0(this.R2) && (!gd2.N(this.R2) || !gd2.w(3, this.R2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                sd5 sd5Var = (sd5) zb5Var.c.get(kvfVar);
                if (sd5Var != null) {
                    sd5Var.d.a(z4, z);
                    kvfVar.setEnabled(z4);
                }
                kvfVar.b(true, false);
                return;
            }
            sd5 sd5Var2 = (sd5) zb5Var.c.get(kvfVar);
            if (sd5Var2 != null) {
                sd5Var2.d.a(true, z);
                kvfVar.setEnabled(true);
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
                kvfVar.c(2131230920, -1, 0, 0.1f, true, rf6.M0(2131742911, null), false, z);
            } else if (z3) {
                kvfVar.c(2131230928, -1, 0, 0.3f, true, rf6.M0(2131742647, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                kvfVar.c(2131230923, -1, 0, 0.1f, true, rf6.M0(2131742909, null), false, z);
            } else {
                kvfVar.c(2131230928, -1, 0, 0.1f, true, rf6.M0(2131742647, null), false, z);
            }
            kvfVar.b(z3, z);
            U0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231095;
            } else {
                i = 2131231177;
            }
            if (this.S1 != i) {
                this.S1 = i;
                pm.Q3(this.T1, i);
            }
            kvf kvfVar2 = this.p1;
            if (kvfVar2.getVisibility() == 0) {
                kvfVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                if (U0() != 1) {
                    z5 = true;
                }
                kvfVar2.b(z5, z);
            }
        }
    }

    public final void H0() {
        int i;
        c99 c99Var = this.C1;
        if (c99Var != null) {
            float f = this.v3.b.a * this.o5.e;
            c99Var.setAlpha(f);
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            c99 c99Var2 = this.C1;
            if (!c99Var2.R0 && f == 1.0f) {
                c99Var2.R0 = true;
            }
        }
    }

    public final void H1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd5.H1(boolean, boolean):void");
    }

    public final void I0() {
        boolean z = u5;
        zb5 zb5Var = this.n1;
        if (z) {
            zb5Var.setTranslationX(0.0f);
            zb5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        zn0 zn0Var = this.n5;
        if (z2) {
            zb5Var.setTranslationX(zn0Var.e * pm.M(94.0f));
            zb5Var.setTranslationY(0.0f);
            return;
        }
        zb5Var.setTranslationX(0.0f);
        zb5Var.setTranslationY(zn0Var.e * pm.M(94.0f));
    }

    public final void I1() {
        boolean z;
        String str;
        float f;
        float f2;
        iqb O0;
        s8d s8dVar;
        pz0 pz0Var = this.G1;
        if (pz0Var != null && this.S2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
                long j = this.S2.P.j(i2);
                xyb xybVar = (xyb) this.S2.P.f(j);
                if (!xybVar.self) {
                    dc5 dc5Var = this.S3;
                    dc5Var.getClass();
                    if (dc5Var.x.get(z77.G1(xybVar.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                        long G1 = z77.G1(xybVar.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                s8dVar = gg7.w1(i4).b2(Long.valueOf(G1));
                                O0 = null;
                            } else {
                                O0 = gg7.w1(i4).O0(Long.valueOf(G1));
                                s8dVar = null;
                            }
                            if (s8dVar != null || O0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (s8dVar != null) {
                                    spannableStringBuilder.append(iif.k(s8dVar, true), new xef(pm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new xef(pm.o()), 0);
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
                String J0 = rf6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                pz0Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            kpa subtitleTextView = pz0Var.getSubtitleTextView();
            if (e1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(rf6.G(this.S2.b.participants_count + ((!this.H1.P && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.l4) {
                this.l4 = z;
                pz0Var.invalidate();
                float f3 = 0.0f;
                pz0Var.getSubtitleTextView().setPivotX(0.0f);
                pz0Var.getSubtitleTextView().setPivotY(pz0Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = pz0Var.getSubtitleTextView().animate();
                if (this.l4) {
                    f = 0.98f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (this.l4) {
                    f2 = 0.9f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!this.l4) {
                    f3 = 1.0f;
                }
                scaleY.alpha(f3).setDuration(150L);
                pm.W3(pz0Var.getAdditionalSubtitleTextView(), this.l4);
            }
        }
    }

    public final void J0() {
        boolean z = u5;
        pv pvVar = this.d4;
        if (z) {
            pvVar.setTranslationX(0.0f);
            pvVar.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        zn0 zn0Var = this.n5;
        if (z2) {
            pvVar.setTranslationX(zn0Var.e * pm.M(94.0f));
            pvVar.setTranslationY(0.0f);
            return;
        }
        pvVar.setTranslationX(0.0f);
        pvVar.setTranslationY(zn0Var.e * pm.M(94.0f));
    }

    public final void J1(boolean z) {
        ed2 ed2Var = this.S2;
        bc5 bc5Var = this.W2;
        if (ed2Var == null) {
            if (gd2.W(this.R2)) {
                bc5Var.b(rf6.M0(2131742870, null), z);
                return;
            } else {
                bc5Var.b(rf6.M0(2131742749, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ed2Var.b.title);
        pz0 pz0Var = this.G1;
        if (!isEmpty) {
            if (!this.S2.b.title.equals(pz0Var.getTitle())) {
                ed2 ed2Var2 = this.S2;
                pz0 pz0Var2 = this.G1;
                if (z) {
                    pz0Var2.S(ed2Var2.b.title, true, 180L, null);
                    pz0Var.getTitleTextView().setOnClickListener(new gb5(this, (byte) 9));
                } else {
                    pz0Var2.setTitle(ed2Var2.b.title);
                }
                bc5Var.b(this.S2.b.title, z);
            }
        } else {
            iqb iqbVar = this.R2;
            if (iqbVar != null && !iqbVar.title.equals(pz0Var.getTitle())) {
                iqb iqbVar2 = this.R2;
                pz0 pz0Var3 = this.G1;
                if (z) {
                    pz0Var3.S(iqbVar2.title, true, 180L, null);
                    pz0Var.getTitleTextView().setOnClickListener(new gb5(this, (byte) 10));
                } else {
                    pz0Var3.setTitle(iqbVar2.title);
                }
                if (gd2.W(this.R2)) {
                    if (e1()) {
                        bc5Var.b(this.R2.title, z);
                    } else {
                        bc5Var.b(rf6.M0(2131742855, null), z);
                    }
                } else {
                    bc5Var.b(rf6.M0(2131742714, null), z);
                }
            } else if (this.R2 == null) {
                pz0Var.setTitle(rf6.M0(2131751746, null));
                bc5Var.b(rf6.M0(2131751746, null), z);
            }
        }
        kpa titleTextView = pz0Var.getTitleTextView();
        if (this.S2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new od5(titleTextView));
                TextView textView = bc5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new od5(textView), (Drawable) null);
                TextView nextTextView = bc5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new od5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            bc5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            bc5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void K0() {
        float M;
        int i;
        float f = this.p5.f;
        ybg ybgVar = this.v3;
        float f2 = -((ybgVar.d() - this.b.getPaddingBottom()) + f + (pm.M(68.0f) * this.o5.e) + pm.M(10.0f));
        if (u5) {
            M = (1.0f - this.q5.e) * pm.M(-91.0f);
        } else if (t5) {
            M = 0.0f;
        } else {
            M = ((this.n5.e * pm.M(94.0f)) - (pm.M(104.0f) * this.S3.c)) - pm.M(91.0f);
        }
        float V1 = pm.V1(M, f2, ybgVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - pm.M(250.0f));
        hc6 hc6Var = this.j3;
        if (hc6Var != null) {
            i = hc6Var.getContentHeight();
            hc6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f3 = i;
        ke5 ke5Var = this.U1;
        ke5Var.setTranslationY(V1 - f3);
        ke5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void K1() {
        float f;
        h31 h31Var;
        boolean z;
        if (this.H != null) {
            int M = pm.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.u0) - pm.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.H;
            pz0 pz0Var = this.G1;
            frameLayout.setTranslationY(pm.V1(((-frameLayout.getTop()) - this.H.getHeight()) + paddingTop + pm.M(10.0f), pz0Var.getY() + (-this.H.getTop()) + pz0Var.getHeight(), f));
            c41 c41Var = c41.x;
            if (c41Var != null && (h31Var = c41Var.e) != null && h31Var.getParent() != null && h31Var.getParent().getParent() == this.H) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                h31Var.setTop(z);
            }
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * pm.M(64.0f)));
        }
    }

    public final void M0() {
        boolean z;
        float f = this.o5.e;
        float V1 = pm.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(pm.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float V12 = pm.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(pm.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    @Override
    public final ArrayList N() {
        return new ArrayList();
    }

    public final void N0() {
        qe5 qe5Var = this.N4;
        if (qe5Var != null) {
            qe5Var.a.setRoundCorners(pm.M(8.0f));
            qe5 qe5Var2 = this.N4;
            qe5Var2.h = false;
            qe5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        vf5 vf5Var = this.L4;
        if (vf5Var != null && !this.P4 && vf5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        vf5 vf5Var2 = this.L4;
        if (vf5Var2 != null) {
            vf5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        vd5 vd5Var = this.O4;
        if (vd5Var != null) {
            vd5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    public final void P0(boolean z) {
        if (!this.Q4 && this.X3) {
            if (z) {
                this.Q4 = true;
                o1(false, this.L4);
                return;
            }
            N0();
            this.b.removeView(this.W3);
            this.W3 = null;
            this.r4.setVisibility(8);
            this.b.invalidate();
            this.X3 = false;
            this.Q1.X = true;
            this.I1.invalidate();
            this.T3.setVisibility(8);
            if (this.k2) {
                this.k2 = false;
                y0(true);
            }
            D0();
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            zb5 zb5Var = this.n1;
            zb5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            zb5Var.invalidate();
        }
        if (i == 3) {
            L0();
            K0();
            M0();
            H0();
            this.b.invalidate();
        }
        if (i == 4) {
            K0();
            this.y1.invalidate();
            this.z1.invalidate();
        }
        if (i == 5) {
            K0();
            this.b.invalidate();
        }
    }

    public final void Q0(int[] iArr, int i) {
        if (e1()) {
            int i2 = ave.th;
            iArr[0] = ave.v0(null, i2, false);
            iArr[1] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.uh, false), ave.v0(null, ave.ih, false));
            iArr[2] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.Tg, false), ave.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = ave.v0(null, ave.sh, false);
            iArr[1] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.hh, false), ave.v0(null, ave.ih, false));
            iArr[2] = ave.v0(null, ave.gh, false);
        } else if (i == 1) {
            iArr[0] = ave.v0(null, ave.ph, false);
            iArr[1] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.kh, false), ave.v0(null, ave.lh, false));
            iArr[2] = ave.v0(null, ave.jh, false);
        } else if (d1(i)) {
            iArr[0] = ave.v0(null, ave.Th, false);
            iArr[1] = ave.v0(null, ave.Uh, false);
            iArr[2] = ave.v0(null, ave.Vh, false);
        } else {
            int i3 = ave.th;
            iArr[0] = ave.v0(null, i3, false);
            iArr[1] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.vh, false), ave.v0(null, ave.wh, false));
            iArr[2] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.Tg, false), ave.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = en2.f(0.5f, ave.v0(null, ave.Rh, false), ave.v0(null, ave.Th, false));
        } else if (i == 1) {
            iArr[3] = en2.f(0.75f, ave.v0(null, ave.kh, false), en2.f(0.5f, ave.v0(null, ave.oh, false), ave.v0(null, ave.qh, false)));
        } else {
            iArr[3] = en2.f(0.5f, ave.v0(null, ave.sh, false), ave.v0(null, ave.rh, false));
        }
    }

    public final void R0(fd2 fd2Var) {
        fd2 fd2Var2;
        if (fd2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            dc5 dc5Var = this.S3;
            if (dc5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            mx mxVar = this.I1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    mxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                ArrayList arrayList = new ArrayList();
                of5 of5Var = this.f4;
                ArrayList arrayList2 = this.Q3;
                ArrayList arrayList3 = this.R3;
                if (fd2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        qe5 qe5Var = (qe5) arrayList3.get(i2);
                        xd5 xd5Var = qe5Var.c;
                        if (xd5Var != null) {
                            xd5Var.setRenderer(null);
                            vd5 vd5Var = qe5Var.d;
                            if (vd5Var != null) {
                                vd5Var.setRenderer(null);
                            }
                            xd5 xd5Var2 = qe5Var.e;
                            if (xd5Var2 != null) {
                                xd5Var2.setRenderer(null);
                            }
                            arrayList.add(qe5Var.x);
                            qe5Var.b(false);
                            qe5Var.animate().alpha(0.0f).setListener(new rc5(this, qe5Var, (byte) 0));
                        }
                    }
                    this.E4 = false;
                    of5Var.H(this.e4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        qe5 qe5Var2 = (qe5) arrayList3.get(i3);
                        if (qe5Var2.e != null && ((fd2Var2 = qe5Var2.x) == null || !fd2Var2.equals(fd2Var))) {
                            arrayList.add(qe5Var2.x);
                            qe5Var2.b(false);
                            vd5 vd5Var2 = qe5Var2.d;
                            if (vd5Var2 != null) {
                                vd5Var2.setRenderer(null);
                            }
                            xd5 xd5Var3 = qe5Var2.c;
                            if (xd5Var3 != null) {
                                xd5Var3.setRenderer(null);
                            }
                            qe5Var2.animate().alpha(0.0f).setListener(new rc5(this, qe5Var2, (byte) 1));
                        }
                    }
                    this.E4 = true;
                    of5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        pm.h3(new b85(this, arrayList, (byte) 3));
                    }
                }
                ViewTreeObserver viewTreeObserver = mxVar.getViewTreeObserver();
                cq1 cq1Var = new cq1(this, fd2Var, !dc5Var.b);
                this.h4 = cq1Var;
                viewTreeObserver.addOnPreDrawListener(cq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                mxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            if (fd2Var != null) {
                pv pvVar = this.d4;
                if (pvVar.getVisibility() != 0) {
                    pvVar.setVisibility(0);
                    wd5 wd5Var = this.g4;
                    wd5Var.G(pvVar, false);
                    this.k2 = true;
                    if (!dc5Var.b) {
                        ArrayList arrayList4 = wd5Var.e;
                        l86 l86Var = (l86) pvVar.getLayoutManager();
                        if (l86Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((fd2) arrayList4.get(i)).equals(fd2Var)) {
                                    l86Var.g1(i, pm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = mxVar.getViewTreeObserver();
                    y yVar = new y(this, fd2Var, (byte) 3);
                    this.h4 = yVar;
                    viewTreeObserver2.addOnPreDrawListener(yVar);
                    return;
                }
                dc5Var.h(fd2Var);
                pm.a4(pvVar);
            } else if (mxVar.getVisibility() != 0) {
                mxVar.setVisibility(0);
                y0(false);
                this.k2 = true;
                ViewTreeObserver viewTreeObserver3 = mxVar.getViewTreeObserver();
                vc5 vc5Var = new vc5(this, (byte) 0);
                this.h4 = vc5Var;
                viewTreeObserver3.addOnPreDrawListener(vc5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = mxVar.getViewTreeObserver();
                vc5 vc5Var2 = new vc5(this, (byte) 1);
                this.h4 = vc5Var2;
                viewTreeObserver4.addOnPreDrawListener(vc5Var2);
            }
        }
    }

    public final int U0() {
        Integer num = this.m5;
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

    public final long V0() {
        iqb iqbVar = this.R2;
        if (iqbVar == null) {
            return 0L;
        }
        return iqbVar.id;
    }

    public final void W0(boolean z) {
        boolean z2;
        String str;
        kxb kxbVar;
        l5 l5Var = this.m1;
        int i = l5Var.a;
        int i2 = l5Var.a;
        iqb O0 = gg7.w1(i).O0(Long.valueOf(V0()));
        if (O0 != null && !gd2.t0(O0)) {
            lqb P0 = gg7.w1(i2).P0(V0());
            String K = gd2.K(false, this.R2);
            if (!TextUtils.isEmpty(K)) {
                str = zo6.q(gg7.w1(i2).S2, "/", K, new StringBuilder());
            } else if (P0 != null && (kxbVar = P0.exported_invite) != null) {
                str = kxbVar.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.o1(this.R2);
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new vj1(this, P0, z, (byte) 4));
                return;
            }
            k1(null, str, true, z);
        } else if (this.S2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                ?? tLMethod2 = new TLMethod();
                ed2 ed2Var = this.S2;
                tLMethod2.call = ed2Var.h(ed2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod2.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new ob5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            dc5 dc5Var = this.S3;
            if (dc5Var.b) {
                return dc5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.b2;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(true, 2);
            this.b.removeView(undoViewArr[0]);
            this.b.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void Z0() {
        VoIPService sharedInstance;
        int i;
        xyb xybVar;
        if (!this.m2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.m2 = true;
            this.w2.addAll(this.S2.g);
            this.x2.addAll(this.i2);
            this.y2.addAll(this.S2.j);
            this.z2.addAll(this.S2.m);
            this.A2.addAll(this.S2.l);
            this.L3 = sharedInstance.getCallState();
            ed2 ed2Var = this.S2;
            if (ed2Var == null) {
                ed2 ed2Var2 = sharedInstance.groupCall;
                this.S2 = ed2Var2;
                this.g4.c = ed2Var2;
                this.S3.setGroupCall(ed2Var2);
                ed2Var = this.S2;
                this.f4.c = ed2Var;
            }
            ke5 ke5Var = this.U1;
            if (ke5Var != null) {
                ke5Var.J0(this.m1.a, ed2Var.h(false));
            }
            this.G1.setTitleRightMargin(pm.M(48.0f) << 1);
            ArrayList arrayList = this.S2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((xyb) arrayList.get(i2)).lastActiveDate = xybVar.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            bd5 bd5Var = this.N1;
            if (bd5Var != null && bd5Var.getVisibility() == 0) {
                this.s1.c(2131230922, -1, ave.v0(null, ave.mh, false), 0.3f, false, rf6.M0(2131742772, null), false, true);
                G1(true);
                if (gd2.W(this.R2)) {
                    i = 2131742889;
                } else {
                    i = 2131742788;
                }
                this.q3.setText(rf6.M0(i, null));
                mx mxVar = this.I1;
                mxVar.setVisibility(0);
                t7 t7Var = this.b3;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mxVar, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mxVar, View.TRANSLATION_Y, pm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(bd5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(bd5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(bd5Var, property, 0.0f);
                kpa kpaVar = this.M1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(kpaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(kpaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(kpaVar, property, 0.0f);
                kpa kpaVar2 = this.O1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(kpaVar2, property2, 0.0f), ObjectAnimator.ofFloat(kpaVar2, property3, 0.0f), ObjectAnimator.ofFloat(kpaVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(t43.g);
                animatorSet.addListener(new oc5(this, (byte) 1));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            l5 l5Var = this.m1;
            s8d b2 = gg7.w1(l5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                bf[] bfVarArr = {new bf(3, null, getContext())};
                ?? tLMethod = new TLMethod();
                tLMethod.users = new ArrayList<>();
                ed2 ed2Var = this.S2;
                tLMethod.call = ed2Var.h(ed2Var.a);
                ?? tLObject = new TLObject();
                tLObject.user_id = b2.id;
                tLObject.access_hash = b2.access_hash;
                tLMethod.users.add(tLObject);
                int sendRequest = ConnectionsManager.getInstance(l5Var.a).sendRequest(tLMethod, new sb5(this, j, bfVarArr, b2, z, (eke) tLMethod));
                if (sendRequest != 0) {
                    pm.i3(new t85(this, bfVarArr, sendRequest, (byte) 1), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        float f;
        int M = pm.M(74.0f);
        float f2 = this.r2 - M;
        if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - pm.M(14.0f)));
        } else {
            f = 0.0f;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        xyb xybVar;
        int i3;
        int i4;
        xyb xybVar2;
        int i5;
        int i6;
        String M0;
        fd2 fd2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = ws7.x2;
        mx mxVar = this.I1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            ed2 ed2Var = this.S2;
            if (ed2Var != null && ed2Var.b.id == l.longValue()) {
                ed2 ed2Var2 = this.S2;
                if (ed2Var2.b instanceof ezb) {
                    dismiss();
                    return;
                }
                int i9 = (this.l2 > 0L ? 1 : (this.l2 == 0L ? 0 : -1));
                l5 l5Var = this.m1;
                if (i9 == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !ed2Var2.k())) {
                    try {
                        Intent intent = new Intent(this.a2, VoIPService.class);
                        intent.putExtra("chat_id", V0());
                        intent.putExtra("createGroupCall", false);
                        intent.putExtra("hasFewPeers", this.T2);
                        intent.putExtra("peerChannelId", this.Q2.channel_id);
                        intent.putExtra("peerChatId", this.Q2.chat_id);
                        intent.putExtra("peerUserId", this.Q2.user_id);
                        intent.putExtra("hash", this.U2);
                        intent.putExtra("peerAccessHash", this.Q2.access_hash);
                        intent.putExtra("is_outgoing", true);
                        intent.putExtra("start_incall_activity", false);
                        intent.putExtra("account", l5Var.a);
                        intent.putExtra("scheduleDate", this.b4);
                        this.a2.startService(intent);
                    } catch (Throwable th) {
                        qe4.g(th, true);
                    }
                    this.l2 = SystemClock.elapsedRealtime();
                    pm.i3(new ib5(this, (byte) 3), 3000L);
                }
                if (e1() && !this.S2.k()) {
                    if (!this.n2) {
                        this.n2 = true;
                        dismiss();
                        return;
                    }
                    return;
                }
                if (!this.m2 && VoIPService.getSharedInstance() != null) {
                    this.S2.b(false);
                    Z0();
                    VoIPService.getSharedInstance().playConnectedSound();
                }
                A1();
                int childCount = mxVar.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = mxVar.getChildAt(i10);
                    if (childAt instanceof vf5) {
                        ((vf5) childAt).a(true, false);
                    }
                }
                if (this.L4 != null) {
                    this.k2 = true;
                } else {
                    y0(true);
                }
                I1();
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.y3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                H1(true, booleanValue);
                J1(true);
                if (z && ((b = this.y3) == 1 || b == 0)) {
                    Y0().j(38, 0L, null);
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().playAllowTalkSound();
                    }
                }
                if (objArr.length >= 4) {
                    Long l2 = (Long) objArr[3];
                    long longValue = l2.longValue();
                    if (longValue != 0) {
                        if (!c1() || (sharedInstance = VoIPService.getSharedInstance()) == null || longValue != sharedInstance.convertingFromCallWithUserId) {
                            try {
                                ArrayList arrayList = gg7.w1(l5Var.a).y;
                                if (arrayList != null) {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size) {
                                            break;
                                        }
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        if (((qub) obj).id == longValue) {
                                            i8 = 1;
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (nth.D(longValue)) {
                                s8d b22 = gg7.w1(l5Var.a).b2(l2);
                                if (b22 != null) {
                                    if (this.S2.b.participants_count < 250 || iif.y(b22) || b22.verified || i8 != 0) {
                                        Y0().k(0L, 44, b22, this.R2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            iqb O0 = gg7.w1(l5Var.a).O0(Long.valueOf(-longValue));
                            if (O0 != null) {
                                if (this.S2.b.participants_count < 250 || !gd2.r0(O0) || O0.verified || i8 != 0) {
                                    Y0().k(0L, 44, O0, this.R2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == ws7.z2) {
            dc5 dc5Var = this.S3;
            if (dc5Var.b && this.S2 != null) {
                boolean c = dc5Var.c();
                ed2 ed2Var3 = this.S2;
                if (ed2Var3 != null && dc5Var.b && (fd2Var = dc5Var.e) != null && ed2Var3.d.f(z77.G1(fd2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    fd2 fd2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        fd2 fd2Var3 = (fd2) arrayList2.get(i8);
                        if (this.S2.P.g(z77.G1(fd2Var3.a.peer), null) != null) {
                            xyb xybVar3 = fd2Var3.a;
                            if (!xybVar3.muted_by_you && dc5Var.d != z77.G1(xybVar3.peer)) {
                                fd2Var2 = fd2Var3;
                            }
                        }
                        i8++;
                    }
                    if (fd2Var2 != null) {
                        R0(fd2Var2);
                    }
                }
            }
            dc5Var.setVisibleParticipant(true);
            I1();
        } else if (i == ws7.W4) {
            s1(((Float) objArr[0]).floatValue());
        } else if (i == ws7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (gd2.W(this.R2)) {
                        M0 = rf6.M0(2131742860, null);
                    } else {
                        M0 = rf6.M0(2131742727, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = c50.k(new StringBuilder(rf6.M0(2131751028, null)), "\n", str);
                } else if (gd2.W(this.R2)) {
                    M0 = rf6.M0(2131742886, null);
                } else {
                    M0 = rf6.M0(2131742778, null);
                }
                AlertDialog$Builder K = sk.K(getContext(), rf6.M0(2131742714, null), M0);
                K.i(new nb5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        } else if (i == ws7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long G1 = z77.G1(this.t2);
            ed2 ed2Var4 = this.S2;
            if (ed2Var4 != null && lqbVar.id == (-G1) && (xybVar2 = (xyb) ed2Var4.d.f(G1)) != null) {
                xybVar2.about = lqbVar.about;
                y0(true);
                pm.a4(mxVar);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt2 = this.t4.getChildAt(i8);
                        if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            c8 c8Var = (c8) childAt2;
                            if (TextUtils.isEmpty(xybVar2.about)) {
                                i5 = 2131742914;
                            } else {
                                i5 = 2131742824;
                            }
                            String M02 = rf6.M0(i5, null);
                            if (TextUtils.isEmpty(xybVar2.about)) {
                                i6 = 2131232058;
                            } else {
                                i6 = 2131232200;
                            }
                            c8Var.k(M02, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == ws7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
            }
        } else if (i == ws7.C2) {
            int childCount2 = mxVar.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                rc9 J = mxVar.J(mxVar.getChildAt(i8));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof vf5) {
                        vf5 vf5Var = (vf5) view;
                        if (vf5Var.getParticipant() != null) {
                            vf5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == ws7.G0) {
            Long l3 = (Long) objArr[0];
            long G12 = z77.G1(this.t2);
            if (this.S2 != null && G12 == l3.longValue() && (xybVar = (xyb) this.S2.d.f(G12)) != null) {
                xybVar.about = ((t8d) objArr[1]).about;
                y0(true);
                pm.a4(mxVar);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt3 = this.t4.getChildAt(i8);
                        if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            c8 c8Var2 = (c8) childAt3;
                            if (TextUtils.isEmpty(xybVar.about)) {
                                i3 = 2131742915;
                            } else {
                                i3 = 2131742825;
                            }
                            String M03 = rf6.M0(i3, null);
                            if (TextUtils.isEmpty(xybVar.about)) {
                                i4 = 2131232058;
                            } else {
                                i4 = 2131232200;
                            }
                            c8Var2.k(M03, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == ws7.l0) {
            y0(true);
            pm.a4(mxVar);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = gg7.A5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            pm.a4(mxVar);
        } else if (i == ws7.A2) {
            qc5 qc5Var = this.s2;
            if (qc5Var != null) {
                qc5Var.a(true, true);
            }
            A1();
        } else if (i == ws7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            fd5 fd5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            fd5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        gh5 gh5Var = this.x3;
        if (gh5Var != null) {
            gh5Var.dismiss();
        }
        this.k2 = true;
        ws7.e().k(ws7.G2, new Object[0]);
        l5 l5Var = this.m1;
        int i = l5Var.a;
        int i2 = l5Var.a;
        ws7.f(i).n(this, ws7.O0);
        ws7.f(i2).n(this, ws7.x2);
        ws7.f(i2).n(this, ws7.V);
        ws7.f(i2).n(this, ws7.w1);
        ws7.f(i2).n(this, ws7.C2);
        ws7.f(i2).n(this, ws7.G0);
        ws7.f(i2).n(this, ws7.l0);
        ws7.f(i2).n(this, 2);
        ws7.f(i2).n(this, ws7.A2);
        ws7.f(i2).n(this, ws7.z2);
        ws7.f(i2).n(this, ws7.Y3);
        ws7.e().n(this, ws7.W4);
        ws7.e().n(this, ws7.E2);
        super.dismiss();
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (this.a2 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.a2.getSystemService("audio");
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                UndoView Y0 = Y0();
                if (z) {
                    i = 42;
                } else {
                    i = 43;
                }
                Y0.j(i, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean e1() {
        ed2 ed2Var = this.S2;
        if (ed2Var != null && ed2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f0() {
        s5 = true;
        ws7.e().k(ws7.G2, new Object[0]);
        we5.k(getContext());
        return false;
    }

    public final void f1(LaunchActivity launchActivity, ed2 ed2Var, View view, int i) {
        iqb iqbVar;
        final Long l;
        boolean z;
        final dd2 dd2Var;
        if (view instanceof xd5) {
            R0(((xd5) view).getParticipant());
        } else if (view instanceof vf5) {
            w1((vf5) view);
        } else {
            boolean z2 = view instanceof yd5;
            Collection collection = null;
            md5 md5Var = this.H1;
            if (z2) {
                yd5 yd5Var = (yd5) view;
                if (yd5Var.getUser() != null) {
                    if (c1()) {
                        int i2 = i - md5Var.n;
                        if (i2 >= 0 && i2 < this.S2.m.size()) {
                            l = (Long) this.S2.m.get(i - md5Var.n);
                        } else {
                            int i3 = i - md5Var.s;
                            if (i3 >= 0 && i3 < this.S2.l.size()) {
                                l = (Long) this.S2.l.get(i - md5Var.s);
                            } else {
                                int i4 = i - md5Var.f;
                                if (this.k2) {
                                    if (i4 >= 0) {
                                        ArrayList arrayList = this.y2;
                                        if (i4 < arrayList.size()) {
                                            l = (Long) arrayList.get(i4);
                                            z = false;
                                        }
                                    }
                                    l = null;
                                    z = false;
                                } else {
                                    if (i4 >= 0 && i4 < this.S2.j.size()) {
                                        l = (Long) this.S2.j.get(i4);
                                        z = false;
                                    }
                                    l = null;
                                    z = false;
                                }
                                if (z && (dd2Var = (dd2) this.S2.k.get(l)) != null) {
                                    wx5 I = wx5.I(this.c, this.K0, yd5Var);
                                    I.l(2131232144, rf6.M0(2131749102, null), new Runnable(this) {
                                        public final rd5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            dd2 dd2Var2 = dd2Var;
                                            final rd5 rd5Var = this.b;
                                            rd5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.msg_id = dd2Var2.a;
                                                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(tLMethod, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                                            byte b2 = r2;
                                                            rd5 rd5Var2 = rd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof g8d) {
                                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof g8d) {
                                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ed2 ed2Var2 = rd5Var.S2;
                                                    if (ed2Var2 != null) {
                                                        dd2Var2.b = false;
                                                        ed2Var2.k.put(l2, dd2Var2);
                                                        rd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ?? tLMethod2 = new TLMethod();
                                                    tLMethod2.msg_id = dd2Var2.a;
                                                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(tLMethod2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                                            byte b2 = r2;
                                                            rd5 rd5Var2 = rd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof g8d) {
                                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof g8d) {
                                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(dd2Var2.a));
                                                    gg7.w1(rd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ed2 ed2Var3 = rd5Var.S2;
                                                    if (ed2Var3 != null) {
                                                        ed2Var3.j.remove(l2);
                                                        rd5Var.S2.n.remove(l2);
                                                        rd5Var.S2.k.remove(l2);
                                                        rd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, dd2Var.a());
                                    I.b(2131232343, rf6.M0(2131749113, null), new Runnable(this) {
                                        public final rd5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            dd2 dd2Var2 = dd2Var;
                                            final rd5 rd5Var = this.b;
                                            rd5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.msg_id = dd2Var2.a;
                                                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(tLMethod, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                                            byte b2 = r2;
                                                            rd5 rd5Var2 = rd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof g8d) {
                                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof g8d) {
                                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ed2 ed2Var2 = rd5Var.S2;
                                                    if (ed2Var2 != null) {
                                                        dd2Var2.b = false;
                                                        ed2Var2.k.put(l2, dd2Var2);
                                                        rd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ?? tLMethod2 = new TLMethod();
                                                    tLMethod2.msg_id = dd2Var2.a;
                                                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(tLMethod2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                                            byte b2 = r2;
                                                            rd5 rd5Var2 = rd5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof g8d) {
                                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rd5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof g8d) {
                                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        rd5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(dd2Var2.a));
                                                    gg7.w1(rd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ed2 ed2Var3 = rd5Var.S2;
                                                    if (ed2Var3 != null) {
                                                        ed2Var3.j.remove(l2);
                                                        rd5Var.S2.n.remove(l2);
                                                        rd5Var.S2.k.remove(l2);
                                                        rd5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(ave.a0(pm.M(8.0f), pm.M(8.0f), this.v2.getColor()));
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
                    this.a2.P0(this.a);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", yd5Var.getUser().id);
                    if (yd5Var.a.getImageReceiver().D()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.a2.u0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == md5Var.x) {
                if (gd2.T(this.R2) && (iqbVar = this.R2) != null && !iqbVar.megagroup && gd2.t0(iqbVar)) {
                    W0(false);
                    return;
                }
                l5 l5Var = this.m1;
                lqb P0 = gg7.w1(l5Var.a).P0(V0());
                if (P0 != null) {
                    this.p2 = false;
                    Context context = getContext();
                    int i5 = l5Var.a;
                    iqb iqbVar2 = this.R2;
                    ed2 ed2Var2 = this.S2;
                    gh5 gh5Var = new gh5(context, i5, iqbVar2, P0, ed2Var2.d, ed2Var2.n);
                    this.x3 = gh5Var;
                    gh5Var.setOnDismissListener(new nb5(this, (byte) 3));
                    gh5 gh5Var2 = this.x3;
                    gh5Var2.Z1 = new wb5(this);
                    gh5Var2.show();
                }
            } else if (i == md5Var.y) {
                ed2 ed2Var3 = this.S2;
                if (ed2Var3 != null && ed2Var3.b != null) {
                    qif qifVar = new qif(launchActivity, this.a, new i63());
                    ed2 ed2Var4 = this.S2;
                    if (ed2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(ed2Var4.e).map(new q10((byte) 8)).collect(Collectors.toSet());
                    }
                    qifVar.r2.addAll(collection);
                    qifVar.b1(false, true);
                    qifVar.q2 = new ib5(this, (byte) 9);
                    qifVar.b1(false, true);
                    qifVar.s2 = new ye2(this, ed2Var, (byte) 26);
                    qifVar.show();
                }
            } else if (i == md5Var.H) {
                l1();
            }
        }
    }

    public final void g1(sy0 sy0Var, bf bfVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.p2) {
            e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof wu1) {
                boolean pa = ((wu1) eVar).pa();
                this.p2 = true;
                this.q2 = true;
                gi giVar = new gi(sy0Var, editTextBoldCursor, z, bfVar, (byte) 20);
                if (pa) {
                    j = 200;
                } else {
                    j = 0;
                }
                pm.i3(giVar, j);
                return;
            }
            this.p2 = true;
            this.q2 = true;
            if (sy0Var != null) {
                sy0Var.r0(true);
            } else if (bfVar != null) {
                bfVar.l(true);
            }
            if (z) {
                pm.i3(new k(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((qe5) arrayList.get(i)).j(false);
        }
        ad5 ad5Var = this.D1;
        w4g w4gVar = ad5Var.w;
        if (w4gVar != null) {
            w4gVar.b(false);
        }
        ad5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        pv pvVar = this.d4;
        if (pvVar.getVisibility() == 0) {
            this.g4.G(pvVar, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((qe5) arrayList.get(i)).j(true);
        }
        ad5 ad5Var = this.D1;
        w4g w4gVar = ad5Var.w;
        if (w4gVar != null) {
            w4gVar.b(true);
        }
        ad5Var.J = false;
        this.z1.v();
    }

    public final void k1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd5.k1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(ave.v0(null, ave.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = ave.Qg;
                t7Var.P(ave.v0(null, i, false), false);
                t7Var.P(ave.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(ave.v0(null, ave.Ng, false));
            }
            int v0 = ave.v0(null, ave.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, ave.v0(null, ave.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void l1() {
        ed2 ed2Var = this.S2;
        if (ed2Var != null && ed2Var.b != null) {
            bf bfVar = new bf(3, null, getContext());
            bfVar.r(300L);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.call = tLObject;
            tyb tybVar = this.S2.b;
            tLObject.id = tybVar.id;
            tLObject.access_hash = tybVar.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new wo0(this, bfVar, (Object) tLMethod, (byte) 29));
        }
    }

    public final void n1(xyb xybVar, final long j, int i) {
        TLObject O0;
        int i2;
        int i3;
        String str;
        int i4;
        String str2;
        int i5;
        int i6;
        int i7;
        ?? r14;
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
        ?? r22;
        FrameLayout frameLayout;
        String M02;
        int i16;
        int i17;
        int i18;
        int M;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i19 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            l5 l5Var = this.m1;
            if (i19 > 0) {
                O0 = gg7.w1(l5Var.a).b2(Long.valueOf(j));
            } else {
                O0 = gg7.w1(l5Var.a).O0(Long.valueOf(-j));
            }
            TLObject tLObject = O0;
            boolean z = true;
            if (i != 0 && i != 2 && i != 3) {
                if (i == 6) {
                    this.a2.P0(this.a);
                    Bundle bundle = new Bundle();
                    if (i19 > 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    this.a2.u0(new wu1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.a2.P0(this.a);
                    e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
                    if ((eVar instanceof wu1) && ((wu1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.a2.u0(new wu1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    D1(2, true);
                } else if (i == 9) {
                    hr5 hr5Var = this.Z3;
                    if (hr5Var == null || !hr5Var.g()) {
                        s8d f = zhf.h(l5Var.a).f();
                        hr5 hr5Var2 = new hr5(0, true, true);
                        this.Z3 = hr5Var2;
                        hr5Var2.L = true;
                        hr5Var2.V = true;
                        hr5Var2.K = true;
                        hr5Var2.N = true;
                        hr5Var2.W = true;
                        hr5Var2.a = this.a2.O().getLastFragment();
                        hr5 hr5Var3 = this.Z3;
                        cd5 cd5Var = new cd5(this, j);
                        this.a4 = cd5Var;
                        hr5Var3.b = cd5Var;
                        q9d q9dVar = f.photo;
                        if (q9dVar == null || q9dVar.photo_big == null || (q9dVar instanceof s9d)) {
                            z = false;
                        }
                        hr5Var3.n(z, new ib5(this, (byte) 8), new j5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = xybVar.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = sk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M0 = rf6.M0(2131743178, null);
                    } else {
                        M0 = rf6.M0(2131751382, null);
                    }
                    String str7 = M0;
                    final bf bfVar = alertDialog$Builder.a;
                    bfVar.V = str7;
                    if (i19 > 0) {
                        i15 = 2131742804;
                    } else {
                        i15 = 2131751385;
                    }
                    bfVar.X = rf6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r22 = false;
                        if (gg7.w1(i20).P0(j2) == null) {
                            gg7.w1(i20).h3(ConnectionsManager.generateClassGuid(), j2, true);
                            r22 = false;
                        }
                    } else {
                        r22 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = ave.Qg;
                    bwe.X(editText2, i21, null);
                    if (i19 > 0) {
                        M02 = rf6.M0(2131743178, null);
                    } else {
                        M02 = rf6.M0(2131751382, null);
                    }
                    editText2.setHint(M02);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(ave.R(context));
                    editText2.setMaxLines(4);
                    editText2.setRawInputType(147457);
                    editText2.setImeOptions(6);
                    if (i19 > 0) {
                        i16 = 70;
                    } else {
                        i16 = 255;
                    }
                    jj jjVar = new jj(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r22] = jjVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(ave.v0(null, ave.v6, r22));
                    numberTextView.setImportantForAccessibility(2);
                    if (rf6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, g2i.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (rf6.a0) {
                        i18 = pm.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = pm.M(8.0f);
                    if (rf6.a0) {
                        M = 0;
                    } else {
                        M = pm.M(24.0f);
                    }
                    editText2.setPadding(i18, M2, M, pm.M(8.0f));
                    editText2.addTextChangedListener(new kj(i16, numberTextView));
                    pm.Y3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final eh ehVar = new eh(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(rf6.M0(2131745475, null), ehVar);
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    bfVar.R = new ng(editText2, (byte) 1);
                    frameLayout3.addView(editText2, g2i.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    pm.J3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                bf bfVar2 = bfVar;
                                if (bfVar2.isShowing()) {
                                    ehVar.q(bfVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    bfVar.k(ave.v0(null, ave.dh, false));
                    bfVar.show();
                    bfVar.p(ave.v0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = sk.a;
                    if (nth.D(j)) {
                        s8d b2 = gg7.w1(i22).b2(Long.valueOf(j));
                        str3 = b2.first_name;
                        str4 = b2.last_name;
                    } else {
                        str3 = gg7.w1(i22).O0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131742823;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131742822;
                    }
                    String M03 = rf6.M0(i10, r15);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M03;
                    LinearLayout j3 = dd8.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = ave.Qg;
                    bwe.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (rf6.a0) {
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
                        i13 = 2131750612;
                        str5 = null;
                    } else {
                        str5 = null;
                        i13 = 2131742821;
                    }
                    editText3.setHint(rf6.M0(i13, str5));
                    editText3.setBackground(ave.R(context2));
                    editText3.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        bwe.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (rf6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(rf6.M0(2131748668, null));
                        editText.setBackground(ave.R(context2));
                        editText.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
                    } else {
                        editText = null;
                    }
                    pm.J3(editText3);
                    j3.addView(editText3, g2i.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, g2i.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(j3);
                    EditText editText4 = editText;
                    zg zgVar = new zg(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(rf6.M0(2131745475, null), zgVar);
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                    bfVar2.R = new ah(editText3, editText4, (byte) 0);
                    bfVar2.k(ave.v0(null, ave.dh, false));
                    bfVar2.show();
                    bfVar2.p(ave.v0(null, i23, false));
                    bh bhVar = new bh(bfVar2, zgVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(bhVar);
                    } else {
                        editText3.setOnEditorActionListener(bhVar);
                    }
                } else if (i == 5) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, tLObject, 35);
                    sharedInstance.setParticipantVolume(xybVar, 0);
                } else {
                    if ((xybVar.flags & 128) != 0 && xybVar.volume == 0) {
                        xybVar.volume = 10000;
                        xybVar.volume_by_admin = false;
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, 10000, null, null);
                    } else {
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, null, null, null);
                    }
                    sharedInstance.setParticipantVolume(xybVar, gd2.H(xybVar));
                    UndoView Y0 = Y0();
                    if (i == i8) {
                        i9 = 31;
                    } else {
                        i9 = 36;
                    }
                    Y0.k(0L, i9, tLObject, null, null, null);
                }
            } else if (i == 0) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    Y0().k(0L, 30, tLObject, null, null, null);
                }
            } else {
                ?? alertDialog$Builder3 = new AlertDialog$Builder(getContext());
                int i24 = ave.Yg;
                bf bfVar3 = alertDialog$Builder3.a;
                bfVar3.M = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = ave.Qg;
                bwe.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (rf6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.s(pm.M(12.0f));
                wf0 wf0Var = new wf0(getContext());
                wf0Var.setRoundRadius(pm.M(20.0f));
                if (rf6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(wf0Var, g2i.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                nd0Var.q(tLObject);
                boolean z2 = tLObject instanceof s8d;
                if (z2) {
                    s8d s8dVar = (s8d) tLObject;
                    wf0Var.g(s8dVar, nd0Var);
                    str = iif.k(s8dVar, true);
                } else {
                    iqb iqbVar = (iqb) tLObject;
                    wf0Var.g(iqbVar, nd0Var);
                    str = iqbVar.title;
                }
                TextView textView3 = new TextView(getContext());
                of4.x(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (rf6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView3.setGravity(i4 | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                iqb iqbVar2 = this.R2;
                if (iqbVar2 != null) {
                    str2 = iqbVar2.title;
                } else {
                    str2 = "";
                }
                if (i == 2) {
                    if (c1()) {
                        textView3.setText(rf6.M0(2131742829, null));
                        dd8.p(null, null, 2131742830, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(rf6.M0(2131742753, null));
                        if (gd2.W(this.R2)) {
                            dd8.p(null, null, 2131742872, new Object[]{str, str2}, textView2);
                        } else {
                            dd8.p(null, null, 2131742754, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(rf6.M0(2131742810, null));
                    dd8.p(null, null, 2131742811, new Object[]{str, str2}, textView2);
                }
                boolean z3 = rf6.a0;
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
                frameLayout4.addView(textView3, g2i.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (rf6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, g2i.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder3.j(rf6.M0(2131742719, null), new sv3(this, tLObject, (byte) 8));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(rf6.M0(2131742812, null), new wt0(this, (s8d) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(rf6.M0(2131752532, r14), r14);
                bfVar3.k(ave.v0(r14, ave.dh, false));
                bfVar3.show();
                if (i == 2 && (textView = (TextView) bfVar3.d(-1)) != null) {
                    bwe.X(textView, ave.eh, r14);
                }
            }
        }
    }

    public final void o1(boolean r18, defpackage.vf5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd5.o1(boolean, vf5):void");
    }

    @Override
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        mx mxVar = this.I1;
        if (mxVar.getVisibility() == 0) {
            pm.a4(mxVar);
        }
        pv pvVar = this.d4;
        if (pvVar.getVisibility() == 0) {
            pm.a4(pvVar);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((qe5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        qc5 qc5Var = this.s2;
        if (qc5Var != null) {
            qc5Var.a(false, false);
        } else if (this.X3) {
            P0(true);
        } else if (this.S3.b) {
            R0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((qe5) arrayList.get(i)).j(true);
        }
        qc5 qc5Var = this.s2;
        if (qc5Var != null && VoIPService.getSharedInstance() != null) {
            qc5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.add(this.m4);
    }

    @Override
    public final void onStateChanged(int i) {
        this.L3 = i;
        H1(isShowing(), false);
    }

    public final void p1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        c2c h;
        long j;
        this.z1.setText("");
        ed2 ed2Var = this.S2;
        if (ed2Var != null && ed2Var.b != null && (h = ed2Var.h(ed2Var.a)) != null) {
            ed2 ed2Var2 = this.S2;
            long j2 = ed2Var2.b.id;
            bnc bncVar = ed2Var2.J;
            if (bncVar != null) {
                j = nth.n(bncVar);
            } else {
                j = zhf.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void q1(float f) {
        float f2;
        int i;
        int i2;
        this.M3 = f;
        dc5 dc5Var = this.S3;
        if (dc5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = dc5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = ave.Sg;
        int v0 = ave.v0(null, i3, false);
        int i4 = ave.Pg;
        int U0 = pm.U0(f, 1.0f, v0, ave.v0(null, i4, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.J(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = pm.U0(max, 1.0f, ave.v0(null, i3, false), ave.v0(null, i4, false));
        int U02 = pm.U0(f, 1.0f, ave.v0(null, ave.Tg, false), ave.v0(null, ave.ch, false));
        fd5 fd5Var = this.h2;
        if (fd5Var != null) {
            fd5Var.j = U02;
            wb wbVar = fd5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        mx mxVar = this.I1;
        mxVar.setGlowColor(U02);
        byte b = this.y3;
        if (b == 3 || d1(b)) {
            this.u1.invalidate();
        }
        View view = this.y4;
        if (view != null) {
            int i5 = this.N3;
            int[] iArr = this.B4;
            iArr[0] = i5;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.A4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.A4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.z4.setBackgroundColor(iArr[0]);
        }
        int U03 = pm.U0(f, 1.0f, ave.v0(null, ave.mh, false), ave.v0(null, ave.nh, false));
        this.s1.a(U03, U03);
        int U04 = pm.U0(f, 1.0f, ave.v0(null, ave.Ug, false), ave.v0(null, ave.Xg, false));
        int U05 = pm.U0(f, 1.0f, ave.v0(null, ave.Vg, false), ave.v0(null, ave.ah, false));
        int u0 = ave.u0(ave.xi, this.K0);
        int childCount = mxVar.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = mxVar.getChildAt(i6);
            if (childAt instanceof pf5) {
                pf5 pf5Var = (pf5) childAt;
                if (c1()) {
                    pf5Var.a(u0, u0);
                } else {
                    pf5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof vf5;
                pz0 pz0Var = this.G1;
                if (z) {
                    vf5 vf5Var = (vf5) childAt;
                    if (pz0Var.getTag() != null) {
                        i2 = ave.ah;
                    } else {
                        i2 = ave.Vg;
                    }
                    vf5Var.f(i2, U05);
                } else if (childAt instanceof yd5) {
                    yd5 yd5Var = (yd5) childAt;
                    if (pz0Var.getTag() != null) {
                        i = ave.ah;
                    } else {
                        i = ave.Vg;
                    }
                    yd5Var.a(i, U05);
                }
            }
        }
        this.b.invalidate();
        mxVar.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        ed2 ed2Var = this.S2;
        tLMethod.call = ed2Var.h(ed2Var.a);
        tLMethod.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        tq3 tq3Var = Utilities.d;
        Objects.requireNonNull(tq3Var);
        connectionsManager.sendRequestTyped(tLMethod, new xe2(tq3Var, (byte) 0), new pb5(this, (byte) 0));
    }

    public final void s1(float f) {
        mx mxVar;
        xyb xybVar;
        ArrayList arrayList;
        rc9 N;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        ed2 ed2Var = this.S2;
        if (ed2Var != null && (mxVar = this.I1) != null && (xybVar = (xyb) ed2Var.d.f(z77.G1(this.t2))) != null) {
            dc5 dc5Var = this.S3;
            if (!dc5Var.b) {
                if (this.k2) {
                    arrayList = this.w2;
                } else {
                    arrayList = this.S2.g;
                }
                int indexOf = arrayList.indexOf(xybVar);
                if (indexOf >= 0 && (N = mxVar.N(indexOf + this.H1.d)) != null) {
                    View view = N.a;
                    if (view instanceof vf5) {
                        ((vf5) view).setAmplitude(f * 15.0f);
                        if (view == this.L4 && !this.c4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    pv pvVar = this.d4;
                    if (i >= pvVar.getChildCount()) {
                        break;
                    }
                    vd5 vd5Var = (vd5) pvVar.getChildAt(i);
                    if (z77.G1(vd5Var.getParticipant().peer) == z77.G1(xybVar.peer)) {
                        vd5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            dc5Var.i(xybVar, f * 15.0f);
        }
    }

    @Override
    public final void show() {
        super.show();
        C1();
    }

    public final void t1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.U4 = i;
        this.V4 = i2;
        this.W4 = i3;
        this.X4 = i4;
        this.Y4 = i5;
        this.Z4 = i6;
        this.a5 = i7;
        this.b5 = i8;
        this.c5 = i9;
        this.d5 = i10;
        this.e5 = i11;
        this.f5 = i12;
        this.g5 = i13;
        this.h5 = i14;
        this.i5 = i15;
        this.j5 = i16;
    }

    public final void u1(float f) {
        mx mxVar;
        int M;
        int i;
        float f2;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) mxVar.getLayoutParams()).topMargin));
        float M2 = f - pm.M(74.0f);
        int i2 = ((this.u0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.u0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        dc5 dc5Var = this.S3;
        w8 w8Var = this.X2;
        bc5 bc5Var = this.W2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.u0) / (a.getCurrentActionBarHeight() + ((M - this.u0) - pm.M(14.0f))));
            if (pm.S1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (pm.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = vp1.f(min, 0.1f, 1.2f, 1.0f);
            bc5Var.setScaleX(Math.max(0.9f, f3));
            bc5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            bc5Var.setAlpha((1.0f - dc5Var.c) * Math.max(0.0f, f4));
            w8Var.setScaleX(Math.max(0.9f, f3));
            w8Var.setScaleY(Math.max(0.9f, f3));
            w8Var.setAlpha((1.0f - dc5Var.c) * Math.max(0.0f, f4));
        } else {
            bc5Var.setScaleX(1.0f);
            bc5Var.setScaleY(1.0f);
            bc5Var.setAlpha(1.0f - dc5Var.c);
            w8Var.setScaleX(1.0f);
            w8Var.setScaleY(1.0f);
            w8Var.setAlpha(1.0f - dc5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(44.0f)) - f5));
        nj njVar = this.J1;
        if (njVar != null) {
            njVar.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    public final boolean w1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd5.w1(android.view.View):boolean");
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            xj5 xj5Var = new xj5(8, null, getContext(), true);
            this.e2 = xj5Var;
            xj5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, g2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = gd2.W(this.R2);
            xj5 xj5Var2 = this.e2;
            if (W) {
                xj5Var2.setText(rf6.M0(2131742873, null));
            } else {
                xj5Var2.setText(rf6.M0(2131742755, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-pm.m);
        this.e2.c(view);
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd5.y0(boolean):void");
    }

    public final void y1() {
        ed2 ed2Var = this.S2;
        if (ed2Var != null && ed2Var.b != null) {
            ?? tLMethod = new TLMethod();
            ed2 ed2Var2 = this.S2;
            tLMethod.call = ed2Var2.h(ed2Var2.a);
            tLMethod.join_muted = Boolean.valueOf(this.S2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
            tq3 tq3Var = Utilities.d;
            Objects.requireNonNull(tq3Var);
            connectionsManager.sendRequestTyped(tLMethod, new xe2(tq3Var, (byte) 0), new pb5(this, (byte) 1));
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(xd5 xd5Var, boolean z) {
        if (!this.L) {
            if (z) {
                if (xd5Var.getRenderer() == null) {
                    xd5Var.setRenderer(qe5.c(this.Q3, this.S3, xd5Var, null, null, xd5Var.getParticipant(), this.S2, this));
                }
            } else if (xd5Var.getRenderer() != null) {
                xd5Var.getRenderer().setPrimaryView(null);
                xd5Var.setRenderer(null);
            }
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        ed2 ed2Var = this.S2;
        kvf kvfVar = this.t1;
        kvf kvfVar2 = this.p1;
        kvf kvfVar3 = this.r1;
        kvf kvfVar4 = this.o1;
        kvf kvfVar5 = this.q1;
        kvf kvfVar6 = this.s1;
        kvf kvfVar7 = this.u1;
        boolean z11 = true;
        zb5 zb5Var = this.n1;
        boolean z12 = false;
        if (ed2Var != null && !ed2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            xyb xybVar = (xyb) this.S2.d.f(z77.G1(this.t2));
            if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !B0()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Boolean bool = this.l5;
            if (bool != null) {
                z6 = bool.booleanValue();
            } else {
                tyb tybVar = this.S2.b;
                if (tybVar != null && tybVar.messages_enabled) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if ((!z5 && this.S2.c()) || z4) {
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
            if (t5) {
                z9 = false;
            } else {
                z12 = z10;
            }
            zb5Var.c(kvfVar7, true, z);
            zb5Var.c(kvfVar6, true, z);
            zb5Var.c(kvfVar5, z8, z);
            zb5Var.c(kvfVar4, z12, z);
            zb5Var.c(kvfVar3, z7, z);
            zb5Var.c(kvfVar2, z9, z);
            zb5Var.c(kvfVar, z6, z);
            return;
        }
        if (this.N2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        zb5Var.c(kvfVar7, z2, z);
        if (this.N2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        zb5Var.c(kvfVar6, z3, z);
        if (this.N2 <= 0.1f) {
            z11 = false;
        }
        zb5Var.c(kvfVar3, z11, z);
        zb5Var.c(kvfVar5, false, z);
        zb5Var.c(kvfVar4, false, z);
        zb5Var.c(kvfVar2, false, z);
        zb5Var.c(kvfVar, false, z);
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
    public final void G0(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
