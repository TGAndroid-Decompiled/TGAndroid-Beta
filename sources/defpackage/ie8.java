package defpackage;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class ie8 extends hva implements zu7 {
    public static final int E3 = 0;
    public boolean A0;
    public tp7 A1;
    public FrameLayout A2;
    private final Path A3;
    public boolean B0;
    public bd8 B1;
    public ac B2;
    public boolean B3;
    public final od8 C0;
    public f12 C1;
    public boolean C2;
    public ValueAnimator C3;
    public final FrameLayout D0;
    public yl5 D1;
    public dd8 D2;
    public float D3;
    public final hm E0;
    public ValueAnimator E1;
    public float E2;
    public final ImageReceiver F0;
    public nc9 F1;
    public boolean F2;
    public final ImageReceiver G0;
    public LinearLayout G1;
    public boolean G2;
    public final ArrayList H0;
    public TextView H1;
    public boolean H2;
    public Runnable I0;
    public TextView I1;
    public boolean I2;
    public final md8 J0;
    public qgb J1;
    public boolean J2;
    public final hy3 K0;
    public ViewPropertyAnimator K1;
    public boolean K2;
    public eba L0;
    public final qm0 L1;
    public final ImageReceiver L2;
    public float M0;
    public final qm0 M1;
    public sm M2;
    public final zc0 N0;
    public final Paint N1;
    public final ImageReceiver N2;
    public final fe8 O0;
    public int O1;
    public qm O2;
    public final rgb P0;
    public ValueAnimator P1;
    public boolean P2;
    public duf Q0;
    public float Q1;
    public boolean Q2;
    public int R0;
    public float R1;
    public nc9 R2;
    public c8 S0;
    public float S1;
    public boolean S2;
    public final ImageView T;
    public de8 T0;
    public int T1;
    public float T2;
    public final ImageView U;
    public TL_stories.PeerStories U0;
    public boolean U1;
    public boolean U2;
    public final b6 V;
    public final ArrayList V0;
    public boolean V1;
    public float V2;
    public final la9 W;
    public final ArrayList W0;
    public boolean W1;
    public int W2;
    public final ge8 X0;
    public boolean X1;
    public int X2;
    public final zu9 Y0;
    public int Y1;
    public int Y2;
    public ArrayList Z0;
    public final int Z1;
    public pc8 Z2;
    public final ImageView a0;
    public int a1;
    public TextView a2;
    public float a3;
    public final g83 b0;
    public long b1;
    public w02 b2;
    public boolean b3;
    public final lib c0;
    public boolean c1;
    public int c2;
    public j37 c3;
    public final jd8 d0;
    public boolean d1;
    public int d2;
    public c8 d3;
    public veb e0;
    public boolean e1;
    public boolean e2;
    public c8 e3;
    public yl5 f0;
    public boolean f1;
    public k91 f2;
    public final sm0 f3;
    public yl5 g0;
    public boolean g1;
    public boolean g2;
    public final v45 g3;
    public yl5 h0;
    public long h1;
    public float h2;
    public final jm0 h3;
    public int i0;
    public final float i1;
    public o51 i2;
    public TL_stories.TL_premium_boostsStatus i3;
    public final zkb j0;
    public int j1;
    public r j2;
    public hi1 j3;
    public final sd8 k0;
    public boolean k1;
    public int k2;
    public long k3;
    public final wc8 l0;
    public int l1;
    public boolean l2;
    public long l3;
    public final View m0;
    public int m1;
    public final k40 m2;
    public boolean m3;
    public final ImageView n0;
    public int n1;
    public final po n2;
    public TLRPC.TL_channels_sendAsPeers n3;
    public final LinearLayout o0;
    public final he8 o1;
    public final gn o2;
    public final pc8 o3;
    public final jd8 p0;
    public final dq p1;
    public final gn p2;
    public int p3;
    public ho q0;
    public ee8 q1;
    public float q2;
    public final pc8 q3;
    public ho r0;
    public boolean r1;
    public long r2;
    public final ArrayList r3;
    public gn s0;
    public reb s1;
    public boolean s2;
    public final ArrayList s3;
    public gn t0;
    public boolean t1;
    public boolean t2;
    public boolean t3;
    public boolean u0;
    public boolean u1;
    public boolean u2;
    public boolean u3;
    public boolean v0;
    public boolean v1;
    public boolean v2;
    public final va7 v3;
    public long w0;
    public jd8 w1;
    public zl5 w2;
    public final gn w3;
    public long x0;
    public cp2 x1;
    public final em8 x2;
    public final gn x3;
    public boolean y0;
    public t28 y1;
    public boolean y2;
    public final gn y3;
    public boolean z0;
    public u28 z1;
    public hd8 z2;
    public float z3;

    public ie8(Context context, final zkb zkbVar, ge8 ge8Var, g83 g83Var) {
        super(context, null);
        this.B0 = true;
        this.H0 = new ArrayList();
        this.R0 = -5;
        this.i1 = 1.0f;
        he8 he8Var = new he8(this);
        this.o1 = he8Var;
        this.Q1 = -1.0f;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.Z1 = ConnectionsManager.generateClassGuid();
        this.o2 = new gn(this);
        this.p2 = new gn(this);
        em8 em8Var = new em8();
        this.x2 = em8Var;
        this.E2 = 1.0f;
        this.o3 = new pc8(this, (byte) 0);
        this.q3 = new pc8(this, (byte) 1);
        this.r3 = new ArrayList();
        this.s3 = new ArrayList();
        this.v3 = new va7(this, (byte) 8);
        this.w3 = new gn(this);
        this.x3 = new gn(this);
        this.y3 = new gn(this);
        this.A3 = new Path();
        em8Var.E = new wr3(this, (byte) 26);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.m2 = obj;
        this.n2 = new po((int[]) null);
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        hm hmVar = new hm(this, (byte) 5);
        this.E0 = hmVar;
        hmVar.B0 = false;
        hmVar.A1 = true;
        hmVar.y = true;
        hmVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.L2 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N2 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.F0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.G0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        hmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.N0 = new zc0((iwb) null);
        this.j0 = zkbVar;
        this.X0 = ge8Var;
        this.p1 = ge8Var.g;
        this.s1 = xi7.s1(njc.t0).O1();
        ge8Var.l.setColor(-16777216);
        this.N1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.b0 = g83Var;
        setClipChildren(false);
        md8 md8Var = new md8(this, context, this.C0, g83Var, zkbVar);
        this.J0 = md8Var;
        jm0 jm0Var = new jm0(g83Var, nwb.Je, 0.8f);
        this.h3 = jm0Var;
        s45 s45Var = new s45();
        s45Var.a(vo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && bna.e()) {
            v45 v45Var = new v45(s45Var);
            this.g3 = v45Var;
            v45Var.k(bm.M(8.0f));
            s45Var = v45Var;
        } else {
            this.g3 = null;
        }
        prc prcVar = new prc(this);
        sm0 sm0Var = new sm0(s45Var, s45Var, s45Var);
        sm0Var.h = prcVar;
        sm0Var.i = this;
        this.f3 = sm0Var;
        this.L1 = sm0Var.c(this, jm0Var, false);
        qm0 c = sm0Var.c(this, jm0Var, false);
        this.M1 = c;
        c.v(bm.M(32.0f));
        od8 od8Var = new od8(this, context, ge8Var, zkbVar);
        this.C0 = od8Var;
        od8Var.setClipChildren(false);
        this.K0 = new hy3(this.c2, od8Var);
        od8Var.addView(md8Var, k1f.c(-1.0f, -1));
        sd8 sd8Var = new sd8(this, getContext(), zkbVar.E, zkbVar, g83Var);
        this.k0 = sd8Var;
        sd8Var.b0.setOnClickListener(new qc8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.n0 = imageView;
        imageView.setImageDrawable(ge8Var.m);
        int M = bm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new qc8(this, (byte) 2));
        imageView.setContentDescription(kh6.M0(2131745123, null));
        w7f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(ge8Var.n);
        imageView2.setPadding(M, M, M, M);
        jd8 jd8Var = new jd8(this, getContext(), (byte) 1);
        this.p0 = jd8Var;
        ho hoVar = this.r0;
        if (hoVar != null) {
            hoVar.setCallback(jd8Var);
        }
        jd8Var.setWillNotDraw(false);
        jd8Var.setOnClickListener(new qc8(this, (byte) 3));
        jd8 jd8Var2 = new jd8(this, getContext(), (byte) 2);
        this.d0 = jd8Var2;
        ho hoVar2 = this.q0;
        if (hoVar2 != null) {
            hoVar2.setCallback(jd8Var2);
        }
        jd8Var2.setWillNotDraw(false);
        jd8Var2.setOnClickListener(new qc8(this, (byte) 4));
        jd8Var2.setOnLongClickListener(new v0(this, zkbVar, (byte) 6));
        veb vebVar = new veb(context, ge8Var);
        this.e0 = vebVar;
        vebVar.setPadding(M, M, M, M);
        jd8Var2.addView(this.e0, k1f.e(40, 40, 3));
        jd8Var.addView(imageView2, k1f.e(40, 40, 3));
        w7f.b(jd8Var2, 0.3f, 5.0f);
        w7f.b(jd8Var, 0.3f, 5.0f);
        hmVar.A1 = true;
        hmVar.p0(od8Var);
        zu9 zu9Var = new zu9(10);
        this.Y0 = zu9Var;
        od8Var.setOutlineProvider(zu9Var);
        od8Var.setClipToOutline(true);
        addView(od8Var);
        fe8 fe8Var = new fe8(context, he8Var);
        this.O0 = fe8Var;
        fe8Var.setOnClickListener(new View.OnClickListener(this) {
            public final ie8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                zkb zkbVar2 = zkbVar;
                ie8 ie8Var = this.b;
                switch (b) {
                    case 0:
                        if (ie8Var.o1.h()) {
                            zkbVar2.T();
                            if (!zkb.D1) {
                                xi7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = ie8Var.V;
                            if (!zkb.D1) {
                                i = 2131748049;
                            } else {
                                i = 2131743437;
                            }
                            b6Var.setContentDescription(kh6.M0(i, null));
                            return;
                        }
                        ie8Var.R0(true);
                        return;
                    default:
                        long j = njc.h(ie8Var.c2).n;
                        long j2 = ie8Var.b1;
                        if (j == j2) {
                            Bundle j3 = j07.j(1, "type");
                            j3.putLong("dialog_id", ie8Var.b1);
                            zkbVar2.L(new as6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            zkbVar2.L(ProfileActivity.a3(j2));
                            return;
                        } else {
                            zkbVar2.L(kw1.ga(j2));
                            return;
                        }
                }
            }
        });
        od8Var.addView(fe8Var, k1f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.D0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.o0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, k1f.r(40, 40, 5));
        linearLayout.addView(jd8Var, k1f.r(40, 40, 5));
        linearLayout.addView(jd8Var2, k1f.r(40, 40, 5));
        addView(linearLayout, k1f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setImageDrawable(ge8Var.q);
        imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView3.setBackground(nwb.f0(-1, 1, -1));
        imageView3.setContentDescription(kh6.M0(2131754834, null));
        od8Var.addView(imageView3, k1f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.U = imageView4;
        imageView4.setImageDrawable(ge8Var.r);
        imageView4.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView4.setBackground(nwb.f0(-1, 1, -1));
        imageView4.setContentDescription(kh6.M0(2131754803, null));
        od8Var.addView(imageView4, k1f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new sc7(zkbVar, (byte) 11));
        imageView3.setOnClickListener(new hi(this, g83Var, zkbVar, context, ge8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.V = b6Var;
        od8Var.addView(b6Var, k1f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        imageView6.setImageDrawable(ge8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        lib libVar = new lib(context);
        this.c0 = libVar;
        libVar.setOnClickListener(new qc8(this, (byte) 0));
        od8Var.addView(libVar, k1f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final ie8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                zkb zkbVar2 = zkbVar;
                ie8 ie8Var = this.b;
                switch (b) {
                    case 0:
                        if (ie8Var.o1.h()) {
                            zkbVar2.T();
                            if (!zkb.D1) {
                                xi7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = ie8Var.V;
                            if (!zkb.D1) {
                                i = 2131748049;
                            } else {
                                i = 2131743437;
                            }
                            b6Var2.setContentDescription(kh6.M0(i, null));
                            return;
                        }
                        ie8Var.R0(true);
                        return;
                    default:
                        long j = njc.h(ie8Var.c2).n;
                        long j2 = ie8Var.b1;
                        if (j == j2) {
                            Bundle j3 = j07.j(1, "type");
                            j3.putLong("dialog_id", ie8Var.b1);
                            zkbVar2.L(new as6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            zkbVar2.L(ProfileActivity.a3(j2));
                            return;
                        } else {
                            zkbVar2.L(kw1.ga(j2));
                            return;
                        }
                }
            }
        });
        this.P0 = new rgb(this, ge8Var);
        od8Var.addView(sd8Var, k1f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.m0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        wc8 wc8Var = new wc8(this, context, zkbVar, zkbVar.w, view, frameLayout, zkbVar);
        this.l0 = wc8Var;
        od8Var.addView(view, k1f.e(-1, 200, 87));
        od8Var.addView(wc8Var, k1f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        od8Var.addView(frameLayout, k1f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = bm.M(20.0f);
        int o = vo2.o(-1, 100);
        b6Var.setBackground(nwb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = bm.M(20.0f);
        int o2 = vo2.o(-1, 100);
        imageView3.setBackground(nwb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = bm.M(20.0f);
        int o3 = vo2.o(-1, 100);
        imageView4.setBackground(nwb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = bm.M(20.0f);
        int o4 = vo2.o(-1, 100);
        imageView.setBackground(nwb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = bm.M(20.0f);
        int o5 = vo2.o(-1, 100);
        jd8Var2.setBackground(nwb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = bm.M(20.0f);
        int o6 = vo2.o(-1, 100);
        jd8Var.setBackground(nwb.i0(M7, M7, M7, M7, 0, o6, o6));
        yub yubVar = sd8Var.W;
        View m = yubVar.m(context);
        bm.E2(m);
        addView(m);
        yubVar.D = new ft1(this, (byte) 2);
        yubVar.Q(this);
    }

    public static void K0(qeb qebVar, ImageReceiver imageReceiver, String str) {
        if (qebVar.s) {
            imageReceiver.Y(null, null, ws5.g(qebVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(ws5.g(qebVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.c2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.o2.c;
        eca ecaVar = this.j0.x;
        if (ecaVar == null) {
            f = 0.0f;
        } else {
            f = ecaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        zkb zkbVar;
        if (!this.o1.f || (zkbVar = this.j0) == null || zkbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return zkbVar.B0.m();
    }

    public final boolean A0() {
        bd8 bd8Var = this.B1;
        if (bd8Var == null) {
            return false;
        }
        boolean z = bd8Var.o3;
        if (z) {
            bd8Var.g2();
        }
        bm.g3(new pc8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        vc8 vc8Var;
        vy0 vy0Var;
        int i;
        long j2;
        xi7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.B1.getTextWithEntities();
        long e = njc.h(this.c2).e();
        TLRPC.Peer l = this.j0.B0.l();
        if (l != null) {
            e = gi3.n(l);
        }
        Context context = getContext();
        int i2 = this.c2;
        String r = gi3.r(i2, this.b1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.k3;
        vc8 vc8Var2 = new vc8(this, (byte) 0);
        g83 g83Var = new g83();
        vy0 vy0Var2 = new vy0(1, (iwb) g83Var, context, false);
        vy0Var2.G();
        vy0Var2.u0 = false;
        LinearLayout j4 = op9.j(context, 1);
        vy0Var2.N = j4;
        int[] iArr = xi7.s1(i2).W3;
        CharSequence j0 = pa7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            vc8Var = vc8Var2;
            vy0Var = vy0Var2;
            i = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((ay3[]) spannable.getSpans(0, j0.length(), ay3.class)).length;
        } else {
            j = j3;
            vc8Var = vc8Var2;
            vy0Var = vy0Var2;
            i = 0;
        }
        if (j <= 0) {
            j2 = 100;
        } else {
            j2 = j;
        }
        int max = (int) Math.max(messageMinPrice, j2);
        int length = (iArr.length / 7) - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            int i3 = length * 7;
            int i4 = iArr[i3];
            int[] iArr2 = iArr;
            int i5 = iArr2[i3 + 2];
            if (i <= iArr2[i3 + 3] && j0.length() <= i5) {
                max = Math.max(max, i4);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View l61Var = new l61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        df6 df6Var = new df6(i2, context, true);
        LinearLayout j5 = op9.j(context, 0);
        kd kdVar = new kd(context, kh6.M0(2131748549, null), g83Var);
        j5.addView(kdVar, k1f.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        kd kdVar2 = new kd(context, kh6.M0(2131748550, null), g83Var);
        j5.addView(kdVar2, k1f.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        kd kdVar3 = new kd(context, kh6.M0(2131748551, null), g83Var);
        j5.addView(kdVar3, k1f.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        ql5 ql5Var = new ql5(context, g83Var, r6);
        vc8 vc8Var3 = vc8Var;
        glc[] glcVarArr = {new pl5(jArr, l61Var, new wo2[1], obj, df6Var, i2, kdVar, kdVar2, kdVar3, ql5Var, new boolean[]{true}, (byte) 0)};
        df6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = xi7.s1(i2).n4.W2.f();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i7] >= messageMinPrice) {
                if (i7 > 0 && arrayList.isEmpty() && iArr4[i7] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i8 = iArr4[i7];
                if (i8 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                }
                arrayList.add(Integer.valueOf(i8));
                if (iArr4[i7] == f) {
                    break;
                }
            }
            i7++;
            iArr3 = iArr4;
            i6 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) k10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        ql5Var.f0 = iArr5;
        ql5Var.setValue((int) jArr[0]);
        j4.addView(ql5Var, k1f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        glcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, k1f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = nwb.j5;
        TextView b = n9f.b(context, 20.0f, i10, true, g83Var);
        op9.q(b, 17, null, 2131748546);
        j4.addView(b, k1f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = n9f.b(context, 14.0f, i10, false, g83Var);
        b2.setGravity(17);
        op9.r(null, null, 2131748547, new Object[]{r}, b2);
        j4.addView(b2, k1f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(df6Var, k1f.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(l61Var, k1f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        vy0Var.show();
        l61Var.setOnClickListener(new n15(vc8Var3, jArr, vy0Var, (byte) 4));
    }

    public final void C0() {
        he8 he8Var = this.o1;
        if (he8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = he8Var.a.id;
        tL_stories_exportStoryLink.peer = xi7.s1(this.c2).j1(this.b1);
        ConnectionsManager.getInstance(this.c2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void D0() {
        if (this.B1 == null) {
            return;
        }
        d0();
        this.i2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.i2.X0(-1, true);
        o51 o51Var = this.i2;
        o51Var.a1 = this.b1;
        o51Var.v0();
        this.i2.j0().setText(this.B1.getFieldText());
        ((qkb) this.q1).h(this.i2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.b1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = xi7.s1(this.c2).S0(this.b1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.j0.L(new kw1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.F0(long):void");
    }

    public final void G0() {
        he8 he8Var = this.o1;
        TL_stories.StoryItem storyItem = he8Var.a;
        if ((storyItem == null && he8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = he8Var.f();
        boolean z = he8Var.e;
        if (f != null && f.exists()) {
            MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        he8 he8Var;
        if (this.k1 != z) {
            this.k1 = z;
            la9 la9Var = this.W;
            int i3 = 0;
            if (z) {
                if (this.j0.a && Build.VERSION.SDK_INT < 33) {
                    zkb zkbVar = ((qkb) this.q1).d;
                    zkbVar.l1 = true;
                    zkbVar.U();
                    va7 va7Var = this.v3;
                    bm.r(va7Var);
                    bm.g3(va7Var, 100L);
                }
                F0(j);
                X0();
                la9Var.setAnimation(this.X0.u);
                this.k1 = true;
                this.O0.a.getImageReceiver().v0(true, true);
                if (this.o1.a != null) {
                    mf4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + he8Var.a.id + " " + he8Var.d());
                }
            } else {
                Z();
                la9Var.a();
                this.L0 = null;
                this.l2 = false;
                this.o2.e(true, 0.0f);
                this.C0.invalidate();
                invalidate();
                a0();
                zkb zkbVar2 = ((qkb) this.q1).d;
                zkbVar2.I0 = false;
                zkbVar2.U();
            }
            if (this.k1) {
                i = 3;
            } else {
                i = 2;
            }
            this.E0.T(i);
            if (this.k1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.F0.T(i2);
            if (this.k1) {
                i3 = 2;
            }
            this.G0.T(i3);
            if (this.c1 || this.d1) {
                reb rebVar = this.s1;
                long j2 = this.b1;
                boolean z2 = this.k1;
                wn6 wn6Var = rebVar.m;
                yrc yrcVar = (yrc) wn6Var.f(j2);
                if (yrcVar == null) {
                    yrcVar = new yrc(rebVar.a, j2, rebVar);
                    wn6Var.k(j2, yrcVar);
                }
                yrcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.b1 != j) {
            he8 he8Var = this.o1;
            he8Var.b = null;
            he8Var.a = null;
        }
        this.b1 = j;
        this.Z0 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.j0.Q0;
        reb rebVar = this.s1;
        boolean z = true;
        if (peerStories != null) {
            rebVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = rebVar.x(j);
        if (x == null) {
            x = rebVar.y(j);
        } else {
            z = false;
        }
        rebVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.l3 && this.m3 == z2) {
            return;
        }
        this.l3 = j;
        this.m3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        fe8 fe8Var = this.O0;
        if (i >= 0) {
            if (this.c1 && !z2) {
                fe8Var.b.l(kh6.M0(2131745305, null), false);
                fe8Var.b.i(null);
                return;
            }
            TLRPC.User X1 = xi7.s1(this.c2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232828).mutate();
                mutate.setAlpha(255);
                zo2 zo2Var = new zo2(mutate, null);
                zo2Var.x = true;
                int M = bm.M(16.0f);
                int M2 = bm.M(16.0f);
                zo2Var.h = M;
                zo2Var.n = M2;
                fe8Var.b.i(zo2Var);
            } else {
                fe8Var.b.i(null);
            }
            if (X1 != null) {
                fe8Var.b.l(dy3.m(bm.D2(sx2.p(X1)), fe8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            fe8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = xi7.s1(this.c2).M0(Long.valueOf(-j));
        ng0 ng0Var = fe8Var.b;
        ng0 ng0Var2 = fe8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        ng0Var.l(bm.D2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232828).mutate();
            mutate2.setAlpha(255);
            zo2 zo2Var2 = new zo2(mutate2, null);
            zo2Var2.x = true;
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            zo2Var2.h = M3;
            zo2Var2.n = M4;
            ng0Var2.i(zo2Var2);
            return;
        }
        ng0Var2.i(null);
    }

    public final void M0(float f, float f2, eba ebaVar) {
        this.M0 = f;
        this.a3 = 1.0f / f2;
        if (this.L0 != ebaVar) {
            this.L0 = ebaVar;
            if (ebaVar != null) {
                ImageReceiver imageReceiver = ebaVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    hm hmVar = this.E0;
                    hmVar.d0 = null;
                    hmVar.a1.setShader(null);
                    hmVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        he8 he8Var = this.o1;
        if (he8Var.a != null) {
            zkb zkbVar = this.j0;
            if (zkbVar.f != null) {
                String b = he8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    yv0 yv0Var = new yv0(this.b0, (byte) 5);
                    if (this.d1) {
                        chat = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    }
                    if (xi7.s1(this.c2).l5() && ((!this.d1 && !bkc.C(this.b1)) || we2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hd8 hd8Var = new hd8(this, zkbVar.f.getContext(), b, b, z2, yv0Var);
                    this.z2 = hd8Var;
                    hd8Var.Z1 = true;
                    TL_stories.StoryItem storyItem = he8Var.a;
                    storyItem.dialogId = this.b1;
                    hd8Var.w2 = storyItem;
                    hd8Var.j2 = new so4(this, (byte) 23);
                    ((qkb) this.q1).h(hd8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, kh6.M0(2131744436, null)), 500);
            }
        }
    }

    public final void O0() {
        od8 od8Var = this.C0;
        g83 g83Var = this.b0;
        new m41(od8Var, g83Var).t(kh6.M0(2131743421, null), g83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = kh6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        deVar.U = kh6.M0(2131746884, null);
        ((qkb) this.q1).h(deVar);
    }

    public final void Q0(boolean z) {
        if (this.S2 != z) {
            he8 he8Var = this.o1;
            if (he8Var.a != null) {
                this.S2 = z;
                if (z) {
                    this.R2.setVisibility(0);
                }
                this.R2.setStoryItem(he8Var.a);
                zkb zkbVar = ((qkb) this.q1).d;
                zkbVar.p1 = z;
                zkbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.T2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.R2.setTransitionProgress(this.T2);
                    ofFloat.addUpdateListener(new tc8(this, (byte) 1));
                    ofFloat.addListener(new yc8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t63.g);
                    ofFloat.start();
                    return;
                }
                if (this.R2.getReactionsWindow() != null) {
                    this.R2.getReactionsWindow().e();
                }
                this.R2.animate().alpha(0.0f).setDuration(150L).setListener(new zc8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.g0 == null) {
            yl5 yl5Var = new yl5(getContext(), 1);
            yl5Var.o(1.0f, -56.0f);
            this.g0 = yl5Var;
            yl5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.C0.addView(this.g0, k1f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        yl5 yl5Var2 = this.g0;
        if (z) {
            i = 2131744194;
        } else {
            i = 2131744044;
        }
        yl5Var2.u(kh6.M0(i, null));
        this.g0.w();
    }

    public final void S0() {
        String str;
        e41 K;
        if (this.g1) {
            return;
        }
        if (this.e1) {
            if (this.i3 != null && this.j3 != null) {
                fa6.i1(new zv0(this, (byte) 9), this.i3, this.j3, this.b1, true);
                return;
            }
            zkb zkbVar = this.j0;
            if (zkbVar != null) {
                zkbVar.k1 = true;
                zkbVar.U();
            }
            xi7.s1(this.c2).G0().a(this.b1, new vc8(this, (byte) 1));
            return;
        }
        bd8 bd8Var = this.B1;
        int i = -this.R0;
        this.R0 = i;
        bm.D3(i, bd8Var, null);
        gy0.APP_ERROR.a();
        if (this.b1 >= 0) {
            str = bkc.r(xi7.s1(this.c2).X1(Long.valueOf(this.b1)));
        } else {
            str = "";
        }
        boolean N3 = xi7.s1(this.c2).N3();
        g83 g83Var = this.b0;
        od8 od8Var = this.C0;
        if (N3) {
            K = new m41(od8Var, g83Var).Q(2131624214, 36, bm.V2(kh6.a0(null, null, 2131743346, str)));
        } else {
            K = new m41(od8Var, g83Var).K(2131624214, bm.V2(kh6.a0(null, null, 2131743346, str)), kh6.M0(2131743347, null), new pc8(this, (byte) 11));
        }
        K.j();
    }

    public final boolean T0(boolean z) {
        if (this.j0.R0) {
            z = !z;
        }
        int i = this.j1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.j1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.j1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        ie8 currentPeerView;
        r rVar = this.j2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.b1;
        TL_stories.StoryItem storyItem = this.o1.a;
        zkb zkbVar = this.j0;
        zkbVar.getClass();
        if (j != 0 && storyItem != null) {
            zkb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.I2 = true;
        pkb pkbVar = zkbVar.o0;
        if (pkbVar != null && (currentPeerView = pkbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            e41 J = new m41(this.C0, this.b0).J(2131624029, kh6.M0(2131748218, null), kh6.M0(2131743137, null), 5000, false, new pc8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        xi7.s1(this.c2).r0(this.b1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.c2;
        if (i > 0) {
            TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        bm.g3(new du0(this, xi7.s1(this.c2), j, !z, str, user), 200L);
    }

    public final void V() {
        veb vebVar = this.e0;
        vebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(vebVar, (byte) 1)).setDuration(150L).start();
        int M = bm.M(8.0f);
        veb vebVar2 = new veb(getContext(), this.X0);
        this.e0 = vebVar2;
        vebVar2.setPadding(M, M, M, M);
        this.e0.setAlpha(0.0f);
        this.e0.setScaleX(0.8f);
        this.e0.setScaleY(0.8f);
        this.e0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.d0.addView(this.e0, k1f.e(40, 40, 3));
        this.Q2 = false;
    }

    public final void V0() {
        if (!xi7.s1(this.c2).l5()) {
            return;
        }
        File f = this.o1.f();
        if (f != null && f.exists()) {
            hd8 hd8Var = this.z2;
            if (hd8Var != null) {
                hd8Var.dismiss();
            }
            bm.g3(new pc8(this, (byte) 8), 120L);
            return;
        }
        P0();
    }

    public final void W(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.C3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.D3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.C3 = ofFloat;
        ofFloat.addUpdateListener(new tc8(this, (byte) 2));
        this.C3.addListener(new yc8(this, z, (byte) 1));
        this.C3.setDuration(420L);
        this.C3.setInterpolator(t63.h);
        this.C3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (xi7.s1(this.c2).x2()) {
            i5.b(this.c2);
            return;
        }
        int i = bna.a0;
        if (i > 0 && this.K2) {
            int i2 = i - 1;
            bna.a0 = i2;
            bna.P(i2);
            de deVar = new de(0, this.b0, getContext());
            deVar.setTitle(kh6.M0(2131744475, null));
            deVar.n(kh6.M0(2131744476, null));
            String M0 = kh6.M0(2131746411, null);
            oe oeVar = new oe(runnable, (byte) 15);
            deVar.m0 = M0;
            deVar.n0 = oeVar;
            String M02 = kh6.M0(2131752563, null);
            mc8 mc8Var = new mc8((byte) 2);
            deVar.o0 = M02;
            deVar.p0 = mc8Var;
            deVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.X0():void");
    }

    public final void Y(int i) {
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.e2 = false;
        this.v2 = true;
        this.b3 = false;
        this.d1 = false;
        this.e1 = false;
        long j = this.b1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        fe8 fe8Var = this.O0;
        zc0 zc0Var = this.N0;
        if (i4 >= 0) {
            if (j == njc.h(this.c2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.c1 = z5;
            TLRPC.User X1 = xi7.s1(this.c2).X1(Long.valueOf(this.b1));
            TL_account.RequirementToContact P2 = xi7.s1(this.c2).P2(this.b1);
            if (!njc.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f1 = z6;
            this.h1 = gi3.j(P2);
            zc0Var.q(X1);
            fe8Var.a.getImageReceiver().U(X1, zc0Var, null);
            L0(this.b1, true, false);
        } else {
            this.c1 = false;
            this.d1 = true;
            if (!this.s1.g(j)) {
                boolean z7 = o21.a;
            } else {
                this.b3 = true;
            }
            TLRPC.Chat M0 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
            boolean V = we2.V(M0);
            this.e1 = !V;
            if (!V && xi7.s1(this.c2).N0(-this.b1) == null) {
                ml7.a0(this.c2).F0(-this.b1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.e1 && !we2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.f1 = z;
            this.h1 = xi7.s1(this.c2).M1(this.b1);
            zc0Var.p(M0);
            fe8Var.a.getImageReceiver().U(M0, zc0Var, null);
            L0(this.b1, true, false);
        }
        if (this.k1 && (this.c1 || this.d1)) {
            reb rebVar = this.s1;
            long j2 = this.b1;
            wn6 wn6Var = rebVar.m;
            yrc yrcVar = (yrc) wn6Var.f(j2);
            if (yrcVar == null) {
                yrcVar = new yrc(rebVar.a, j2, rebVar);
                wn6Var.k(j2, yrcVar);
            }
            yrcVar.b(true);
        }
        b1();
        this.j1 = i;
        if (i < 0) {
            this.j1 = 0;
        }
        this.w0 = 0L;
        this.y0 = false;
        this.i3 = null;
        this.j3 = null;
        boolean z8 = this.d1;
        od8 od8Var = this.C0;
        zkb zkbVar = this.j0;
        int i5 = 8;
        he8 he8Var = this.o1;
        if (z8) {
            l0();
            if (this.B1 == null && (this.e1 || he8Var.f)) {
                f0();
            }
            if (this.B1 != null) {
                TLRPC.Chat M02 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
                bd8 bd8Var = this.B1;
                if (he8Var.f || (!u0() && this.e1 && (we2.q(M02) || we2.s0(M02)))) {
                    i5 = 0;
                }
                bd8Var.setVisibility(i5);
                bd8 bd8Var2 = this.B1;
                boolean z9 = he8Var.f;
                p0(true);
                bd8Var2.T1(z9);
                bd8 bd8Var3 = this.B1;
                if (he8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                bd8Var3.a2(z4, true);
                jw3 editField = this.B1.getEditField();
                long j3 = this.b1;
                TL_stories.StoryItem storyItem = he8Var.a;
                zkbVar.getClass();
                editField.setText(zkb.y(j3, storyItem));
                this.B1.L1(this.c2, this.b1);
                this.B1.A2(M02, null);
            }
            ho hoVar = this.q0;
            g83 g83Var = this.b0;
            if (hoVar == null) {
                ho hoVar2 = new ho(false, false, false);
                this.q0 = hoVar2;
                jd8 jd8Var = this.d0;
                hoVar2.setCallback(jd8Var);
                this.q0.u(g83Var.j(nwb.G6));
                this.q0.w(bm.M(14.0f));
                this.s0 = new gn(jd8Var);
            }
            jd8 jd8Var2 = this.p0;
            if (jd8Var2 != null && this.r0 == null) {
                ho hoVar3 = new ho(false, false, false);
                this.r0 = hoVar3;
                hoVar3.setCallback(jd8Var2);
                this.r0.u(g83Var.j(nwb.G6));
                this.r0.w(bm.M(14.0f));
                this.t0 = new gn(jd8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.a1 = getStoriesCount();
            od8Var.invalidate();
            invalidate();
        } else if (this.c1) {
            l0();
            boolean z10 = he8Var.f;
            jd8 jd8Var3 = this.w1;
            if (z10) {
                jd8Var3.setVisibility(8);
                if (this.B1 == null) {
                    f0();
                }
                this.B1.setVisibility(0);
            } else {
                jd8Var3.setVisibility(0);
                bd8 bd8Var4 = this.B1;
                if (bd8Var4 != null) {
                    bd8Var4.setVisibility(8);
                }
            }
            bd8 bd8Var5 = this.B1;
            if (bd8Var5 != null) {
                boolean z11 = he8Var.f;
                p0(true);
                bd8Var5.T1(z11);
                bd8 bd8Var6 = this.B1;
                if (he8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bd8Var6.a2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(zkbVar.P0));
                    if (indexOf < 0 && !this.Z0.isEmpty()) {
                        if (zkbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (zkbVar.P0 < ((Integer) k10.g(1, this.Z0)).intValue()) {
                            indexOf = this.Z0.size() - 1;
                        }
                    }
                    this.j1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.W0.isEmpty();
                    ArrayList arrayList2 = this.V0;
                    if (!isEmpty) {
                        this.j1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.s1.f.get(this.b1)) {
                                this.j1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            W0(false);
            od8Var.invalidate();
            invalidate();
        } else {
            if (this.B1 == null) {
                f0();
            }
            if (this.f1 && this.G1 == null) {
                j0();
            }
            if (this.G1 != null) {
                if (this.f1 || this.g1) {
                    Y0();
                }
                LinearLayout linearLayout = this.G1;
                if ((this.f1 && !he8Var.f) || this.g1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            qgb qgbVar = this.J1;
            if (qgbVar != null) {
                qgbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            bd8 bd8Var7 = this.B1;
            if (bd8Var7 != null) {
                if (!u0() && !bkc.C(this.b1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                bd8Var7.setVisibility(i2);
                bd8 bd8Var8 = this.B1;
                boolean z12 = he8Var.f;
                p0(true);
                bd8Var8.T1(z12);
                bd8 bd8Var9 = this.B1;
                if (he8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bd8Var9.a2(z2, true);
                jw3 editField2 = this.B1.getEditField();
                long j4 = this.b1;
                TL_stories.StoryItem storyItem2 = he8Var.a;
                zkbVar.getClass();
                editField2.setText(zkb.y(j4, storyItem2));
                this.B1.L1(this.c2, this.b1);
                TLRPC.UserFull Y1 = xi7.s1(this.c2).Y1(this.b1);
                if (Y1 != null) {
                    this.B1.A2(null, Y1);
                } else {
                    xi7.s1(this.c2).f3(xi7.s1(this.c2).X1(Long.valueOf(this.b1)), this.Z1, false, null);
                }
            }
            this.a1 = getStoriesCount();
            jd8 jd8Var4 = this.w1;
            if (jd8Var4 != null) {
                jd8Var4.setVisibility(8);
            }
            od8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        int i;
        boolean z = this.g1;
        TextView textView = this.H1;
        if (z) {
            if (textView != null) {
                textView.setText(kh6.M0(2131748558, null));
            }
            TextView textView2 = this.I1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.e1) {
                i = 2131744252;
            } else {
                i = 2131744080;
            }
            textView.setText(kh6.M0(i, null));
        }
        TextView textView3 = this.I1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.I1.setText(kh6.M0(2131744079, null));
        }
    }

    public final void Z() {
        sd8 sd8Var = this.k0;
        if (sd8Var.W.w()) {
            sd8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.Z0;
        zkb zkbVar = this.j0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.W0;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((qeb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == zkbVar.P0) {
                        this.j1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.Z0.indexOf(Integer.valueOf(zkbVar.P0));
            if (indexOf < 0 && !this.Z0.isEmpty()) {
                if (zkbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                    indexOf = 0;
                } else if (zkbVar.P0 < ((Integer) k10.g(1, this.Z0)).intValue()) {
                    indexOf = this.Z0.size() - 1;
                }
            }
            this.j1 = i + indexOf;
        } else {
            int i3 = zkbVar.e1.get(this.b1, -1);
            this.j1 = i3;
            if (i3 == -1 && !zkbVar.N0 && (peerStories = this.U0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.V0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.U0.max_read_id) {
                        this.j1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.j1 == -1) {
            this.j1 = 0;
        }
    }

    public final void a0() {
        if (this.k1) {
            ((qkb) this.q1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.d3;
        if (c8Var != null && this.c3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(zkb.B1 - 0.2f) < 0.05f) {
                    this.d3.setSubtext(kh6.M0(2131743159, null));
                } else if (Math.abs(zkb.B1 - 0.5f) < 0.05f) {
                    this.d3.setSubtext(kh6.M0(2131743161, null));
                } else if (Math.abs(zkb.B1 - 1.0f) < 0.05f) {
                    this.d3.setSubtext(kh6.M0(2131743162, null));
                } else if (Math.abs(zkb.B1 - 1.5f) < 0.05f) {
                    this.d3.setSubtext(kh6.M0(2131743163, null));
                } else {
                    int i = (Math.abs(zkb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(zkb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.d3;
                    if (i < 0) {
                        c8Var2.setSubtext(kh6.M0(2131743160, null));
                    } else {
                        c8Var2.setSubtext(kh6.a0(null, null, 2131743164, ixa.a(zkb.B1).concat("x")));
                    }
                }
            }
            this.c3.E0(z, zkb.B1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.B1 != null && this.F2 && this.A0) {
            pc8 pc8Var = this.o3;
            bm.r(pc8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.s1.B;
            this.B1.Q(true);
            boolean z2 = this.f1;
            he8 he8Var = this.o1;
            if ((z2 && !he8Var.f) || this.g1) {
                this.K2 = false;
                this.B1.setEnabled(false);
                this.B1.V1(" ", z);
            } else if (this.h1 > 0) {
                this.K2 = false;
                this.B1.setEnabled(true);
                this.B1.V1(y7b.T0(kh6.a0(null, null, 2131743514, kh6.E(this.h1, ','))), z);
            } else {
                if (!he8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.c2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.K2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.c2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = kh6.a0(null, null, 2131744478, String.format(locale, "%02d:%02d", 99, 99));
                        this.B1.setEnabled(true);
                        int i5 = ((((int) this.B1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.B1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.B1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.B1.getEditField().getMeasuredWidth() ? 0 : -1));
                        bd8 bd8Var = this.B1;
                        if (i5 >= 0) {
                            String a02 = kh6.a0(null, null, 2131744478, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            bd8Var.e = a02;
                            bd8Var.f = format;
                            bd8Var.w2(z);
                        } else {
                            bd8Var.V1(kh6.a0(null, null, 2131744479, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        bm.g3(pc8Var, 1000L);
                        return;
                    }
                }
                this.K2 = false;
                this.B1.setEnabled(true);
                boolean z3 = he8Var.f;
                bd8 bd8Var2 = this.B1;
                if (z3) {
                    long starsPrice = bd8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    bd8 bd8Var3 = this.B1;
                    if (i6 > 0) {
                        bd8Var3.V1(y7b.Z0(false, kh6.a0(null, null, 2131751962, kh6.E((int) starsPrice, ',')), this.B1.i7), z);
                        wo2 wo2Var = this.B1.i7[0];
                        if (wo2Var != null) {
                            wo2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    bd8Var3.V1(kh6.M0(2131751963, null), z);
                    return;
                }
                if (this.e1) {
                    i = 2131745914;
                } else {
                    i = 2131745919;
                }
                bd8Var2.V1(kh6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        keb kebVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.V0;
        arrayList.clear();
        zkb zkbVar = this.j0;
        if (zkbVar.N0) {
            if (!zkbVar.S0) {
                arrayList.add(zkbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.Z0;
            int i = 0;
            ArrayList arrayList3 = this.W0;
            if (arrayList2 != null && (kebVar = zkbVar.O0) != null) {
                if (kebVar instanceof eeb) {
                    arrayList3.clear();
                    ArrayList E = xi7.s1(this.c2).O1().E(this.b1);
                    String str = ((eeb) zkbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            qeb qebVar = (qeb) E.get(i2);
                            pgb pgbVar = qebVar.c;
                            if (pgbVar != null && !pgbVar.g && TextUtils.equals(pgbVar.K0, str)) {
                                arrayList3.add(qebVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.Z0;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    pa7 f = zkbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (zkbVar.O0 != null) {
                while (i < zkbVar.O0.i.size()) {
                    arrayList.add(((pa7) zkbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = zkbVar.Q0;
                if (peerStories != null && gi3.n(peerStories.peer) == this.b1) {
                    x = zkbVar.Q0;
                    this.U0 = x;
                } else {
                    x = this.s1.x(this.b1);
                    this.U0 = x;
                    if (x == null) {
                        x = this.s1.y(this.b1);
                        this.U0 = x;
                    }
                }
                this.d2 = 0;
                if (x != null) {
                    this.d2 = x.stories.size();
                    arrayList.addAll(this.U0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.s1.E(this.b1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.a1 = getStoriesCount();
    }

    public final boolean c0() {
        if (this.S2) {
            if (this.R2.getReactionsWindow() != null) {
                int i = this.Y1;
                nc9 nc9Var = this.R2;
                if (i > 0) {
                    bm.w1(nc9Var.getReactionsWindow().c);
                    return true;
                }
                nc9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        md8 md8Var = this.J0;
        if (md8Var != null) {
            yl5 yl5Var = md8Var.c;
            if (yl5Var != null) {
                yl5Var.f(true);
                md8Var.c = null;
            }
            md8Var.b = null;
            md8Var.invalidate();
            md8Var.b(false);
        }
        sd8 sd8Var = this.k0;
        if (sd8Var.W.w()) {
            sd8Var.W.e(false);
            return true;
        }
        yl5 yl5Var2 = this.f0;
        if (yl5Var2 != null) {
            yl5Var2.f(true);
        }
        yl5 yl5Var3 = this.g0;
        if (yl5Var3 != null) {
            yl5Var3.f(true);
        }
        zl5 zl5Var = this.w2;
        if (zl5Var != null) {
            zl5Var.a();
        }
        de8 de8Var = this.T0;
        if (de8Var != null && de8Var.a) {
            de8Var.a();
            return true;
        }
        bd8 bd8Var = this.B1;
        if (bd8Var != null && bd8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
            boolean z = this.B1.d1;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = kh6.M0(2131751353, null);
                deVar.U = kh6.M0(2131751354, null);
            } else {
                deVar.S = kh6.M0(2131751350, null);
                deVar.U = kh6.M0(2131751351, null);
            }
            alertDialog$Builder.j(kh6.M0(2131751352, null), new nc8(this, (byte) 1));
            alertDialog$Builder.g(kh6.M0(2131751729, null), null);
            ((qkb) this.q1).h(deVar);
            return true;
        }
        nc9 nc9Var2 = this.F1;
        if (nc9Var2 != null && nc9Var2.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
            this.F1.getReactionsWindow().d();
            return true;
        }
        bd8 bd8Var2 = this.B1;
        if (bd8Var2 != null && bd8Var2.T0()) {
            int i2 = this.Y1;
            bd8 bd8Var3 = this.B1;
            if (i2 > 0) {
                bm.w1(bd8Var3.getEmojiView());
                return true;
            }
            bd8Var3.N0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= bm.M(20.0f)) {
            bd8 bd8Var4 = this.B1;
            if (bd8Var4 != null) {
                long j = this.b1;
                TL_stories.StoryItem storyItem = this.o1.a;
                Editable editText = bd8Var4.getEditText();
                this.j0.getClass();
                zkb.N(j, storyItem, editText);
            }
            bm.w1(this.B1);
            return true;
        } else if (sd8Var.getVisibility() != 0 || sd8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            sd8Var.D();
            this.G2 = false;
            this.C0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        w02 w02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        he8 he8Var = this.o1;
        TL_stories.StoryItem storyItem = he8Var.a;
        if (storyItem == null) {
            storyItem = he8Var.c;
        }
        boolean z5 = this.d1;
        if (z5 || this.c1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                zkb zkbVar = this.j0;
                jd8 jd8Var = this.d0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    ho hoVar = this.r0;
                    if (hoVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.v0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        hoVar.t(num, z4, true);
                        this.v0 = true;
                    } else {
                        this.v0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        ho hoVar2 = this.q0;
                        String num2 = Integer.toString(i3);
                        if (z && this.u0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        hoVar2.t(num2, z3, true);
                        this.u0 = true;
                        z2 = true;
                    } else {
                        this.u0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        gn gnVar = this.s0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        gnVar.e(true, f2);
                        gn gnVar2 = this.t0;
                        if (gnVar2 != null) {
                            if (this.v0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            gnVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    if ((!this.e1 || (!we2.q(M03) && !we2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.a2;
                        if (zkbVar.O0 == null) {
                            M02 = kh6.M0(2131747793, null);
                        } else {
                            M02 = kh6.M0(2131747792, null);
                        }
                        textView.setText(M02);
                        this.a2.setTranslationX(bm.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new wo2(2131231190, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) bm.p0(storyItem.views.views_count, 0));
                        this.a2.setText(spannableStringBuilder);
                    } else {
                        this.a2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = jd8Var.getLayoutParams();
                    float M = bm.M(40.0f);
                    if (this.u0) {
                        f = this.q0.d + bm.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin = bm.M(40.0f) + jd8Var.getLayoutParams().width;
                    jd8 jd8Var2 = this.p0;
                    if (jd8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = jd8Var2.getLayoutParams();
                        float M2 = bm.M(40.0f);
                        if (this.v0) {
                            f4 = this.r0.d + bm.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin += jd8Var2.getLayoutParams().width;
                        jd8Var2.requestLayout();
                    }
                    this.w1.requestLayout();
                    jd8Var.requestLayout();
                    this.b2.setVisibility(8);
                    this.f2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = he8Var.a;
                    md8 md8Var = this.J0;
                    if (storyItem2 == null) {
                        md8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < md8Var.getChildCount(); i4++) {
                        if (md8Var.getChildAt(i4) instanceof oib) {
                            ((oib) md8Var.getChildAt(i4)).c(storyItem2.views, z);
                        }
                    }
                    return;
                }
                int i5 = 3;
                if (storyViews != null && storyViews.views_count > 0) {
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i6 < storyItem.views.recent_viewers.size()) {
                            TLObject b2 = xi7.s1(this.c2).b2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (b2 != null) {
                                this.b2.b(i7, this.c2, b2);
                                i7++;
                            }
                            i = i5;
                            if (i7 >= i) {
                                break;
                            }
                            i6++;
                            i5 = i;
                        } else {
                            i = i5;
                            break;
                        }
                    }
                    int i8 = i7;
                    while (true) {
                        w02Var = this.b2;
                        if (i8 >= i) {
                            break;
                        }
                        w02Var.b(i8, this.c2, null);
                        i8++;
                    }
                    w02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        wo2 wo2Var = new wo2(2131231989, 0);
                        wo2Var.y = -53704;
                        wo2Var.n = bm.M(0.2f);
                        spannableStringBuilder2.setSpan(wo2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        wo2 wo2Var2 = new wo2(2131231980, 0);
                        wo2Var2.y = -14161823;
                        wo2Var2.n = bm.M(0.2f);
                        spannableStringBuilder2.setSpan(wo2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.a2.setText(spannableStringBuilder2);
                    w02 w02Var2 = this.b2;
                    if (i7 == 0) {
                        w02Var2.setVisibility(8);
                        this.a2.setTranslationX(bm.M(16.0f));
                    } else {
                        w02Var2.setVisibility(0);
                        this.a2.setTranslationX(bm.M(10.0f) + nq1.j(i7, 1, bm.M(20.0f), bm.M(24.0f) + bm.M(13.0f)));
                    }
                    this.f2.setVisibility(0);
                } else {
                    TextView textView2 = this.a2;
                    if (zkbVar.O0 == null) {
                        M0 = kh6.M0(2131747793, null);
                    } else {
                        M0 = kh6.M0(2131747792, null);
                    }
                    textView2.setText(M0);
                    this.a2.setTranslationX(bm.M(16.0f));
                    this.b2.setVisibility(8);
                    this.f2.setVisibility(8);
                }
                jd8Var.getLayoutParams().width = bm.M(40.0f);
                this.o0.requestLayout();
                return;
            }
            this.a2.setText("");
            this.f2.setVisibility(8);
            this.b2.setVisibility(8);
        }
    }

    public final void d0() {
        if (this.i2 == null) {
            o51 o51Var = new o51(this, getContext(), this.b0);
            this.i2 = o51Var;
            o51Var.d3 = new fd8(this);
            o51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            o51 o51Var2 = this.i2;
            o51Var2.X0 = true;
            o51Var2.v0();
            o51 o51Var3 = this.i2;
            o51Var3.Y0 = new gd8(this);
            o51Var3.j0().setText(this.B1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        bd8 bd8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        jd8 jd8Var;
        ImageView imageView;
        sd8 sd8Var;
        jd8 jd8Var2;
        boolean z2;
        float f11;
        nc9 nc9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((qkb) this.q1).d.W;
        if (this.l2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        gn gnVar = this.o2;
        gnVar.e(false, f);
        int i4 = this.T1;
        if (i4 != 0 && this.U1) {
            f2 = r2f.a(this.h2 / i4, 0.0f, 1.0f);
        } else if (this.V1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        gn gnVar2 = this.w3;
        float f16 = gnVar2.c;
        gn gnVar3 = this.x3;
        float f17 = gnVar3.c;
        gn gnVar4 = this.y3;
        float f18 = gnVar4.c;
        if (this.g2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        gnVar2.e(false, f3);
        if (!this.I2) {
            bd8 bd8Var2 = this.B1;
            if (bd8Var2 != null && !TextUtils.isEmpty(bd8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            gnVar3.e(false, f14);
        }
        bd8 bd8Var3 = this.B1;
        if (bd8Var3 != null && bd8Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        gnVar4.e(false, f4);
        final bd8 bd8Var4 = this.B1;
        if (bd8Var4 != null) {
            ie8 ie8Var = bd8Var4.b8;
            f5 = 1.0f;
            int backgroundTop = bd8Var4.getBackgroundTop();
            int i5 = bd8Var4.Y7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (bd8Var4.I2 + i5) - backgroundTop;
                bd8Var4.setAnimatedTop(i6);
                ie8Var.v2 = true;
                ValueAnimator valueAnimator = ie8Var.E1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ie8Var.E1.cancel();
                }
                View view = bd8Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    bd8Var4.v2.setTranslationY(((1.0f - bd8Var4.getTopViewEnterProgress()) * bd8Var4.v2.getLayoutParams().height) + bd8Var4.I2);
                }
                ie8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                ie8Var.E1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        bd8 bd8Var5 = bd8Var4;
                        switch (b) {
                            case 0:
                                bd8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                ie8 ie8Var2 = bd8Var5.b8;
                                ie8Var2.v2 = true;
                                ie8Var2.invalidate();
                                bd8Var5.invalidate();
                                return;
                            default:
                                bd8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ie8Var.E1.addListener(new v48(bd8Var4, (byte) 5));
                ie8Var.E1.setDuration(250L);
                ie8Var.E1.setInterpolator(zc2.V);
                ie8Var.E1.start();
                bd8Var4.Y7 = 0;
            }
            if (bd8Var4.c4) {
                float scrollY = (bd8Var4.a8 - bd8Var4.F0.getScrollY()) + (bd8Var4.Z7 - bd8Var4.F0.getMeasuredHeight());
                ez1 ez1Var = bd8Var4.F0;
                ez1Var.setOffsetY(ez1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(bd8Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        bd8 bd8Var5 = bd8Var4;
                        switch (b) {
                            case 0:
                                bd8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                ie8 ie8Var2 = bd8Var5.b8;
                                ie8Var2.v2 = true;
                                ie8Var2.invalidate();
                                bd8Var5.invalidate();
                                return;
                            default:
                                bd8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = bd8Var4.X7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                bd8Var4.X7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(zc2.V);
                ofFloat2.start();
                bd8Var4.c4 = false;
                ie8Var.d1();
            }
            bd8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        bd8 bd8Var5 = this.B1;
        if (bd8Var5 != null && bd8Var5.T0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.X1;
        Paint paint = this.N1;
        if (z3) {
            paint.setColor(vo2.f(this.Q1, -14933463, nwb.r1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.D3) * bh4.z(f19, this.R1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(vo2.o(-16777216, (int) ((f5 - this.D3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.v2;
        zkb zkbVar = this.j0;
        if (z4 || this.z3 != zkbVar.e0 || gnVar.c != this.q2 || this.S1 != this.h2 || f2 != this.Q1 || f15 != this.R1 || f16 != gnVar2.c || z || f18 != gnVar4.c || f17 != gnVar3.c) {
            this.v2 = false;
            this.S1 = this.h2;
            int i7 = (gnVar.c > this.q2 ? 1 : (gnVar.c == this.q2 ? 0 : -1));
            od8 od8Var = this.C0;
            if (i7 != 0) {
                od8Var.invalidate();
            }
            if (f15 != 0.0f) {
                od8Var.setLayerType(2, null);
            } else {
                od8Var.setLayerType(0, null);
            }
            this.q2 = gnVar.c;
            this.R1 = f15;
            this.Q1 = f2;
            this.z3 = zkbVar.e0;
            float height = this.h2 - (getHeight() - od8Var.getBottom());
            if (this.B1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = bd8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.O1 - (getHeight() - od8Var.getBottom());
            bd8 bd8Var6 = this.B1;
            if (bd8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = bd8Var6.getHeightWithTopView();
                if (this.V1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            bd8 bd8Var7 = this.B1;
            if (bd8Var7 != null) {
                if (this.D1 != null) {
                    ImageView suggestButton = bd8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.D1.p(1.0f, -(bm.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.D1.setTranslationY(-((getHeight() - this.B1.getY()) + bm.M(6.0f)));
                }
                jw3 editField = this.B1.getEditField();
                cga senderSelectView = this.B1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float U1 = bm.U1(0.88f, 1.0f, f2);
                    editField.setScaleX(U1);
                    editField.setScaleY(U1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float U12 = bm.U1(0.8f, f13, f2);
                    senderSelectView.setScaleX(U12);
                    senderSelectView.setScaleY(U12);
                    senderSelectView.setTranslationY(bm.X1(f2, -bm.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.X1) {
                M = 0.0f;
            } else {
                M = bm.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.X1 && !this.V1) {
                i = bm.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (bm.M(f8) * f2) + max3;
            wc8 wc8Var = this.l0;
            cv cvVar = wc8Var.c;
            wc8Var.L = M2;
            if (Math.abs(wc8Var.M - max4) > 0.1f) {
                wc8Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                cvVar.setPadding(bm.M(8.0f), Math.max(0, ((int) max4) - cvVar.getTop()) + bm.M(7.5f), bm.M(8.0f), bm.M(7.5f));
                if (!cvVar.canScrollVertically(1)) {
                    wc8Var.d.g1(0, bm.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            wc8Var.setTranslationY(-wc8Var.L);
            wc8Var.invalidate();
            tf6 tf6Var = zkbVar.E0;
            if (tf6Var != null) {
                tf6Var.setKeyboardOffset(max);
            }
            nc9 nc9Var2 = this.F1;
            he8 he8Var = this.o1;
            if (nc9Var2 != null) {
                if (this.Q1 > 0.0f && (he8Var == null || !he8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                nc9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                jd8Var = this.p0;
                imageView = this.n0;
                sd8Var = this.k0;
                jd8Var2 = this.d0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.w1 && childAt.getTag(2131296593) == null && childAt != sd8Var.W.m(getContext())) {
                    bd8 bd8Var8 = this.B1;
                    if (bd8Var8 != null && childAt == bd8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.B1.getEmojiView().getMeasuredHeight() - this.h2);
                    } else if (childAt instanceof zl5) {
                        zl5 zl5Var = (zl5) childAt;
                        View view2 = zl5Var.c;
                        if (view2 != null) {
                            zl5Var.d(view2);
                        }
                    } else if (childAt != this.j2 && childAt != od8Var && childAt != imageView && childAt != this.o0 && childAt != jd8Var && childAt != this.w2 && childAt != this.D1 && childAt != jd8Var2 && ((nc9Var = this.R2) == null || nc9Var.getReactionsWindow() == null || childAt != this.R2.getReactionsWindow().c)) {
                        float f20 = this.Q1;
                        f20 = (childAt == this.x1 || childAt == this.z1 || childAt == this.A1 || childAt == this.y1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.k2) * f21) - (bm.M(7.0f) * f20)) - this.h2) - (bm.M(f10) * f21)) - (bm.M(20.0f) * zkbVar.e0);
                        if (childAt == this.x1 || childAt == this.z1 || childAt == this.A1 || childAt == this.y1) {
                            M3 += this.h2;
                        }
                        if (this.X1) {
                            f12 = (1.0f - this.R1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.B2) {
                            M3 = zkbVar.e0 * (-bm.M(20.0f));
                        }
                        if (childAt == this.D2) {
                            M3 -= this.B1.getMeasuredHeight() - this.B1.getAnimatedTop();
                            f12 = this.Q1;
                            childAt.invalidate();
                        }
                        if (childAt == this.C1) {
                            M3 -= this.B1.getMeasuredHeight() - this.B1.getAnimatedTop();
                            f12 *= this.Q1;
                        }
                        if (childAt == this.F1) {
                            float f22 = (1.0f - gnVar3.c) * (1.0f - f18) * (1.0f - gnVar2.c) * this.Q1;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.F1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            bd8 bd8Var9 = this.B1;
                            if (bd8Var9 == null || childAt != bd8Var9.D2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.w1) {
                    if (this.X1) {
                        childAt.setAlpha((1.0f - this.D3) * (1.0f - this.R1) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.D3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.D3) * f26);
            jd8Var2.setAlpha((1.0f - this.D3) * f26);
            if (jd8Var != null) {
                jd8Var.setAlpha((1.0f - this.D3) * f26);
            }
            for (int i9 = 0; i9 < od8Var.getChildCount(); i9++) {
                View childAt2 = od8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.m0) {
                    fe8 fe8Var = this.O0;
                    b6 b6Var = this.V;
                    if (childAt2 != fe8Var && childAt2 != this.T && childAt2 != this.U && childAt2 != b6Var && childAt2 != this.w1 && childAt2 != sd8Var && childAt2 != this.c0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.E2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.D3;
                        if (childAt2 == sd8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.B1 != null) {
                float M4 = bm.M(40.0f);
                if (!he8Var.f) {
                    if (this.s2) {
                        M4 += bm.M(46.0f);
                    }
                    if (this.t2 && this.d1) {
                        M4 += bm.M(46.0f);
                    }
                    if (jd8Var2.getVisibility() == 0) {
                        M4 = (M4 - bm.M(40.0f)) + jd8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = bm.M(46.0f);
                    M4 = bm.M(46.0f);
                    tp7 tp7Var = this.A1;
                    if (tp7Var != null && tp7Var.getVisibility() == 0) {
                        M4 += bm.M(46.0f);
                    }
                    f25 = M5;
                }
                bd8 bd8Var10 = this.B1;
                float f28 = -bm.M(10.0f);
                float f29 = -(bm.M(10.0f) + M4 + f25);
                float f30 = this.Q1;
                if ((this.s2 || this.e1) && !he8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bd8Var10.R1(f28, f29, f30, z2);
                if (this.B1.getEmojiView() != null) {
                    this.B1.getEmojiView().setAlpha(this.Q1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        sf6 sf6Var;
        boolean z;
        int i3 = dv7.A5;
        long j = 0;
        zkb zkbVar = this.j0;
        boolean z2 = false;
        if (i != i3 && (i != dv7.C5 || zkbVar.O0 != objArr[0])) {
            if (i == dv7.p3) {
                W0(false);
                return;
            } else if (i == dv7.n4) {
                this.k0.b0.invalidate();
                return;
            } else if (i == dv7.I5) {
                b0(true);
                return;
            } else if (i == dv7.e3) {
                uy n = xi7.s1(this.c2).O1().n();
                if (n != null && n.a(this.c2, 1) && this.q1 != null) {
                    zv0 zv0Var = new zv0(this, (byte) 9);
                    Context X = bm.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    ((qkb) this.q1).h(new fa6(n.b(), this.c2, null, X, zv0Var));
                    return;
                }
                return;
            } else if (i == dv7.l3) {
                TL_account.RequirementToContact P2 = xi7.s1(this.c2).P2(this.b1);
                if (this.b1 >= 0 && !njc.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.f1 != z || this.h1 != gi3.j(P2)) {
                    this.f1 = z;
                    this.h1 = gi3.j(P2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == dv7.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.b1 == (-((TLRPC.ChatFull) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == dv7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (zkbVar != null && (sf6Var = zkbVar.B0) != null && sf6Var.j() == longValue) {
                    W0(false);
                    bd8 bd8Var = this.B1;
                    if (bd8Var != null) {
                        bd8Var.Q(true);
                        this.B1.F2(true);
                        b0(true);
                    }
                    wc8 wc8Var = this.l0;
                    if (wc8Var != null) {
                        sf6 sf6Var2 = wc8Var.Q;
                        if (sf6Var2 != null) {
                            j = sf6Var2.m();
                        }
                        if (wc8Var.I != j) {
                            wc8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == dv7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        ee8 ee8Var = this.q1;
        if (ee8Var == null || !((qkb) ee8Var).d.H0) {
            if (this.k1) {
                b1();
                if (this.a1 == 0) {
                    if (!this.e2) {
                        this.e2 = true;
                        ((qkb) this.q1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.j1;
                ArrayList arrayList = this.V0;
                int size = arrayList.size();
                ArrayList arrayList2 = this.W0;
                if (i4 >= arrayList2.size() + size) {
                    this.j1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                W0(false);
                if (this.c1 || this.d1) {
                    c1(true);
                }
            }
            TL_stories.PeerStories peerStories = zkbVar.Q0;
            if (peerStories != null) {
                this.s1.U(peerStories, true);
            } else {
                long j2 = this.b1;
                if (j2 != 0) {
                    reb rebVar = this.s1;
                    TL_stories.PeerStories x = rebVar.x(j2);
                    if (x == null) {
                        x = rebVar.y(j2);
                        z2 = true;
                    }
                    rebVar.U(x, z2);
                }
            }
            c8 c8Var = this.S0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.s1.L(this.b1) && this.o1.e && !bna.b()) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                animate.alpha(f).start();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dy1 dy1Var;
        Canvas canvas2;
        ho hoVar;
        ho hoVar2;
        d1();
        if (this.d1 && (hoVar2 = this.q0) != null) {
            hoVar2.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        if (this.d1 && (hoVar = this.r0) != null) {
            hoVar.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.U2;
        LinearLayout linearLayout = this.o0;
        jd8 jd8Var = this.d0;
        if (z) {
            float measuredWidth = (jd8Var.getMeasuredWidth() / 2.0f) + jd8Var.getX() + linearLayout.getX();
            float measuredHeight = (jd8Var.getMeasuredHeight() / 2.0f) + jd8Var.getY() + linearLayout.getY();
            int M = bm.M(24.0f);
            float f = M / 2.0f;
            float U1 = bm.U1(this.W2, measuredWidth - f, t63.g.getInterpolation(this.V2));
            float U12 = bm.U1(this.X2, measuredHeight - f, this.V2);
            int X1 = bm.X1(this.V2, this.Y2, M);
            if (this.P2) {
                qm qmVar = this.O2;
                if (qmVar != null) {
                    float f2 = X1;
                    qmVar.setBounds((int) U1, (int) U12, (int) (U1 + f2), (int) (U12 + f2));
                    this.O2.draw(canvas);
                }
            } else {
                float f3 = X1;
                ImageReceiver imageReceiver = this.N2;
                imageReceiver.i0(U1, U12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.Q2) {
            float measuredWidth2 = (jd8Var.getMeasuredWidth() / 2.0f) + jd8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (jd8Var.getMeasuredHeight() / 2.0f) + jd8Var.getY() + linearLayout.getY();
            int M2 = bm.M(120.0f);
            if (!this.P2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.L2;
                imageReceiver2.i0(f6, f7, f4, f4);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
                    this.Q2 = false;
                }
            } else {
                sm smVar = this.M2;
                if (smVar != null) {
                    float f8 = M2 / 2.0f;
                    smVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.M2.b(canvas);
                    if (this.M2.c()) {
                        this.M2.d(this);
                        this.M2 = null;
                        this.Q2 = false;
                    }
                } else {
                    this.Q2 = false;
                }
            }
        }
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            dy1 dy1Var2 = bd8Var.n2;
            dy1 dy1Var3 = bd8Var.o2;
            if (bd8Var.getAlpha() != 0.0f && (dy1Var = bd8Var.f1) != null && dy1Var.getParent() != null && bd8Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(bd8Var.f1.getX() + dy1Var2.getX() + dy1Var3.getX() + bd8Var.getX(), bd8Var.f1.getY() + dy1Var2.getY() + dy1Var3.getY() + bd8Var.getY());
                if (bd8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, bd8Var.getMeasuredWidth(), bd8Var.getMeasuredHeight(), (int) (bd8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                bd8Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nc9 nc9Var;
        nc9 nc9Var2;
        v45 v45Var;
        float M;
        float f;
        if (view == this.D2) {
            canvas.save();
            canvas.clipRect(0.0f, this.D2.getY(), getMeasuredWidth(), this.D2.getY() + this.D2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        bd8 bd8Var = this.B1;
        Paint paint = this.N1;
        jd8 jd8Var = this.d0;
        ge8 ge8Var = this.X0;
        if (view == bd8Var) {
            float f2 = this.Q1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            he8 he8Var = this.o1;
            if (i > 0 && !he8Var.f) {
                ge8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ge8Var.l);
            }
            RectF rectF = ge8Var.h;
            RectF rectF2 = ge8Var.i;
            RectF rectF3 = ge8Var.j;
            rectF.set(this.B1.getX(), this.B1.getY() + this.B1.getAnimatedTop() + bm.M(1.33f), this.B1.getX() + this.B1.getMeasuredWidth(), this.B1.getY() + this.B1.getMeasuredHeight());
            float M2 = bm.M(40.0f);
            if (!he8Var.f) {
                if (this.s2) {
                    M2 += bm.M(46.0f);
                }
                if (this.t2 && this.d1) {
                    M2 += bm.M(46.0f);
                }
                if (jd8Var != null && jd8Var.getVisibility() == 0) {
                    M2 = (M2 - bm.M(40.0f)) + jd8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = bm.M(46.0f);
                M2 = bm.M(46.0f);
                tp7 tp7Var = this.A1;
                if (tp7Var != null && tp7Var.getVisibility() == 0) {
                    M2 += bm.M(46.0f);
                }
            }
            rectF2.set(bm.M(10.0f) + M, ((this.B1.getY() + this.B1.getMeasuredHeight()) - bm.M(5.0f)) - bm.M(38.0f), (getMeasuredWidth() - bm.M(10.0f)) - M2, (this.B1.getY() + this.B1.getMeasuredHeight()) - bm.M(5.0f));
            this.B1.setTranslationX((1.0f - this.Q1) * M);
            if (this.B1.getMeasuredHeight() > bm.M(50.0f)) {
                f = ((1.0f - this.Q1) * (this.B1.getMeasuredHeight() - bm.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.B1.getEditField().setTranslationY(bh4.A(1.0f, this.Q1, -bm.M(2.0f), f));
            float M3 = bm.M(50.0f) / 2.0f;
            bm.Y1(this.Q1, rectF2, ge8Var.h, rectF3);
            qm0 qm0Var = this.L1;
            if (qm0Var != null) {
                qm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                qm0Var.s(M3);
                qm0Var.setAlpha((int) ((1.0f - this.D3) * (1.0f - this.R1) * 255.0f * getHideInterfaceAlpha()));
                qm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.Q1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (bd8Var != null && bd8Var.U0(view)) {
            float M4 = bm.M(30.0f);
            RectF rectF4 = ge8Var.k;
            RectF rectF5 = ge8Var.k;
            rectF4.set(0.0f, view.getY() + bm.M(1.0f), getWidth(), bm.M(20.0f) + getHeight());
            this.A3.rewind();
            this.A3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.A3);
            qm0 qm0Var2 = this.M1;
            if (qm0Var2 != null) {
                qm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                qm0Var2.t(M4, M4, M4, M4);
                qm0Var2.setAlpha(255);
                qm0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.F1 && this.B1 != null) {
                view.setTranslationY(((this.B1.getY() + this.B1.getAnimatedTop()) + (-nc9Var.getMeasuredHeight())) - bm.M(18.0f));
            } else {
                if (view == this.R2) {
                    view.setTranslationY((this.o0.getY() + (jd8Var.getY() + (-(nc9Var2.getMeasuredHeight() - this.R2.getPaddingBottom())))) - bm.M(18.0f));
                } else {
                    od8 od8Var = this.C0;
                    if (view == od8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (v45Var = this.g3) != null && !v45Var.r) {
                        RecordingCanvas h = v45Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(vo2.f(0.2f, -16777216, -1));
                        h.translate(od8Var.getX(), od8Var.getY());
                        view.draw(h);
                        v45Var.i();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.x1 == null && getContext() != null) {
            cp2 cp2Var = new cp2(getContext(), this.h3);
            this.x1 = cp2Var;
            cp2Var.setOnClickListener(new qc8(this, (byte) 5));
            addView(this.x1, k1f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        g83 g83Var = this.b0;
        bd8 bd8Var = new bd8(this, bm.X(getContext()), this, new yv0(g83Var, (byte) 4));
        this.B1 = bd8Var;
        jw3 editField = bd8Var.getEditField();
        editField.getClass();
        bw3 bw3Var = new bw3(editField, (byte) 0);
        editField.u0 = bw3Var;
        bw3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        bw3 bw3Var2 = new bw3(editField, (byte) 1);
        editField.v0 = bw3Var2;
        bw3Var2.b = 5;
        bw3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.B1.getEditField().setScaleX(0.0f);
        this.B1.setOverrideKeyboardAnimation(true);
        this.B1.setClipChildren(false);
        this.B1.setDelegate(new cd8(this));
        setDelegate(this.B1);
        bd8 bd8Var2 = this.B1;
        bd8Var2.i6 = false;
        bd8Var2.j6 = true;
        if (this.o1.f) {
            bd8Var2.F1(false, false, false);
        } else {
            bd8Var2.F1(true, true, false);
        }
        this.B1.updateColors();
        bd8 bd8Var3 = this.B1;
        bd8Var3.k6 = true;
        addView(bd8Var3, k1f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.n3 != null) {
            this.B1.F2(false);
        }
        this.B1.v3 = this.Z1;
        k40 k40Var = this.m2;
        ((ArrayList) k40Var.g).add(this.C0);
        ((ArrayList) k40Var.g).add(this);
        if (this.A0) {
            this.B1.i1();
        }
        b0(false);
        if (u0()) {
            this.B1.setVisibility(8);
        }
        f12 f12Var = new f12(getContext(), g83Var, this.h3, this.f3);
        this.C1 = f12Var;
        f12Var.setOnClickListener(new nc8(this, (byte) 2));
        addView(this.C1, k1f.e(57, 300, 85));
        this.C1.setVisibility(8);
        this.B1.setSideButtonsForAttach(this.C1);
        this.i0 = getChildCount();
    }

    public final void g0() {
        if (this.J1 != null) {
            return;
        }
        qgb qgbVar = new qgb(getContext(), this.b0);
        this.J1 = qgbVar;
        qgbVar.setOnClickListener(new qc8(this, (byte) 7));
        this.J1.setAlpha(0.0f);
        this.J1.setVisibility(8);
        addView(this.J1, k1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.Z0;
    }

    public long getCurrentPeer() {
        return this.b1;
    }

    public int getListPosition() {
        return this.l1;
    }

    public Bitmap getPlayingBitmap() {
        od8 od8Var = this.C0;
        Bitmap createBitmap = Bitmap.createBitmap(od8Var.getWidth(), od8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.j1;
    }

    public reb getStoriesController() {
        return xi7.s1(this.c2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.d2, this.V0.size()) + this.W0.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.V0;
    }

    public final void h0() {
        boolean z;
        if (this.A1 == null && getContext() != null) {
            tp7 tp7Var = new tp7(getContext(), this.h3);
            this.A1 = tp7Var;
            tp7Var.setOnClickListener(new qc8(this, (byte) 9));
            tp7 tp7Var2 = this.A1;
            sf6 sf6Var = sf6.N;
            boolean z2 = true;
            if (sf6Var != null && sf6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            tp7Var2.b(z, false);
            tp7 tp7Var3 = this.A1;
            sf6 sf6Var2 = sf6.N;
            if (sf6Var2 != null && !sf6Var2.G) {
                z2 = false;
            }
            tp7Var3.a(z2, false);
            addView(this.A1, k1f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.z1 == null && getContext() != null) {
            this.y1 = new t28(getContext(), this.c2);
            u28 u28Var = new u28(getContext(), this.y1, this.h3);
            this.z1 = u28Var;
            u28Var.setOnClickListener(new qc8(this, (byte) 10));
            this.z1.setOnLongClickListener(new sc8(this, (byte) 1));
            addView(this.z1, k1f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.y1, k1f.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void j0() {
        int i;
        if (this.G1 != null) {
            return;
        }
        if (this.B1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.G1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231985);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.H1 = textView;
        textView.setTextColor(-8026747);
        this.H1.setTextSize(1, 16.0f);
        TextView textView2 = this.H1;
        if (this.e1) {
            i = 2131744252;
        } else {
            i = 2131744080;
        }
        textView2.setText(kh6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.I1 = textView3;
        textView3.setTextColor(-1);
        this.I1.setTextSize(1, 12.0f);
        TextView textView4 = this.I1;
        int M = bm.M(40.0f);
        textView4.setBackground(nwb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.I1.setGravity(17);
        w7f.a(this.I1);
        this.I1.setText(kh6.M0(2131744079, null));
        this.I1.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        this.G1.addView(imageView, k1f.t(22, 22, 16, 12, 1, 4, 0));
        this.G1.addView(this.H1, k1f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.G1.addView(this.I1, k1f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.B1.addView(this.G1, k1f.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.B2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.B2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.B2.setTextColor(vo2.f(0.5f, -16777216, -1));
        this.B2.setGravity(19);
        this.B2.setText(kh6.M0(2131744078, null));
        addView(this.B2, k1f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.w1 != null) {
            return;
        }
        jd8 jd8Var = new jd8(this, getContext(), (byte) 0);
        this.w1 = jd8Var;
        jd8Var.setClickable(true);
        addView(this.w1, k1f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        k91 k91Var = new k91(this, getContext());
        this.f2 = k91Var;
        k91Var.setOnClickListener(new qc8(this, (byte) 8));
        this.w1.addView(this.f2, k1f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        w02 w02Var = new w02((byte) 1, getContext(), false);
        this.b2 = w02Var;
        w02Var.setAvatarsTextSize(bm.M(18.0f));
        this.w1.addView(this.b2, k1f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.a2 = textView;
        textView.setTextSize(1, 14.0f);
        this.a2.setTextColor(-1);
        this.w1.addView(this.a2, k1f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.X0.s);
        k91 k91Var2 = this.f2;
        int M = bm.M(15.0f);
        int o = vo2.o(-1, 120);
        k91Var2.setBackground(nwb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(nwb.N(vo2.o(-1, 120), -bm.M(2.0f), -bm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.o1.f) {
            boolean p = njc.h(this.c2).p();
            g83 g83Var = this.b0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232403, kh6.M0(2131744477, null), false, g83Var).setOnClickListener(new qc8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232179);
            drawable.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            xc8 xc8Var = new xc8(getContext().getDrawable(2131232391), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232403, kh6.M0(2131744477, null), false, g83Var);
            c.setOnClickListener(new qc8(this, (byte) 13));
            c.setIcon(xc8Var);
        }
    }

    public final void n0() {
        if (this.A2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0(2131744040, null));
        int i = nwb.G6;
        g83 g83Var = this.b0;
        lxb.X(textView, i, g83Var);
        TextView textView2 = new TextView(getContext());
        w7f.a(textView2);
        textView2.setText(kh6.M0(2131754215, null));
        int i2 = nwb.Hi;
        lxb.X(textView2, i2, g83Var);
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 15.0f);
        int M = bm.M(8.0f);
        int i3 = nwb.Di;
        int w0 = nwb.w0(i3, g83Var);
        int o = vo2.o(nwb.w0(i2, g83Var), 30);
        pg0 i0 = nwb.i0(M, M, M, M, w0, o, o);
        hxb M2 = lxb.M(i3);
        hxb g = lxb.g(i2, 30);
        textView2.setBackground(i0);
        lxb.j(textView2, i0, M2, g, g83Var);
        textView2.setOnClickListener(new qc8(this, (byte) 6));
        linearLayout.addView(textView, k1f.o(-1, -2));
        linearLayout.addView(textView2, k1f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, k1f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.C0.addView(frameLayout);
        this.A2 = frameLayout;
    }

    public final void o0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        if (u0()) {
            i = 2131751522;
        } else {
            i = 2131751445;
        }
        String M0 = kh6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (u0()) {
            i2 = 2131751523;
        } else {
            i2 = 2131751446;
        }
        deVar.U = kh6.M0(i2, null);
        alertDialog$Builder.j(kh6.M0(2131751556, null), new nc8(this, (byte) 0));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new mc8((byte) 1));
        ((qkb) this.q1).h(deVar);
        deVar.i();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0 = true;
        this.E0.I();
        this.G0.I();
        this.F0.I();
        this.L2.I();
        this.N2.I();
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            bd8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i < arrayList.size()) {
                ((wb9) arrayList.get(i)).b(true);
                i++;
            } else {
                dv7.f(this.c2).b(this, dv7.V);
                dv7.f(this.c2).b(this, dv7.H2);
                dv7.f(this.c2).b(this, dv7.A5);
                dv7.f(this.c2).b(this, dv7.p3);
                dv7.f(this.c2).b(this, dv7.C5);
                dv7.f(this.c2).b(this, dv7.I5);
                dv7.f(this.c2).b(this, dv7.e3);
                dv7.f(this.c2).b(this, dv7.l3);
                dv7.f(this.c2).b(this, dv7.E);
                dv7.e().b(this, dv7.n4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A0 = false;
        this.E0.K();
        this.G0.K();
        this.F0.K();
        this.L2.K();
        this.N2.K();
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            bd8Var.h1();
        }
        qm qmVar = this.O2;
        if (qmVar != null) {
            qmVar.o(this);
            this.O2 = null;
        }
        sm smVar = this.M2;
        if (smVar != null) {
            smVar.d(this);
            this.M2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i < arrayList.size()) {
                ((wb9) arrayList.get(i)).b(false);
                i++;
            } else {
                dv7.f(this.c2).n(this, dv7.V);
                dv7.f(this.c2).n(this, dv7.H2);
                dv7.f(this.c2).n(this, dv7.A5);
                dv7.f(this.c2).n(this, dv7.p3);
                dv7.f(this.c2).n(this, dv7.C5);
                dv7.f(this.c2).n(this, dv7.I5);
                dv7.f(this.c2).n(this, dv7.e3);
                dv7.f(this.c2).n(this, dv7.l3);
                dv7.f(this.c2).n(this, dv7.E);
                dv7.e().n(this, dv7.n4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.X0.d.setBounds(0, 0, getMeasuredWidth(), bm.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Q1 = -1.0f;
        this.v2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        sf6 sf6Var;
        TLRPC.Peer l;
        long e = njc.h(this.c2).e();
        int i = (this.b1 > 0L ? 1 : (this.b1 == 0L ? 0 : -1));
        zkb zkbVar = this.j0;
        if (i < 0) {
            sf6 sf6Var2 = zkbVar.B0;
            if (sf6Var2 != null && z) {
                TLRPC.Peer l2 = sf6Var2.l();
                TLRPC.Chat M0 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
                if (zkbVar.B0.o() || we2.w(14, M0)) {
                    if (l2 == null || this.b1 == gi3.n(l2) || gi3.n(l2) == njc.h(this.c2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (zkbVar != null && (sf6Var = zkbVar.B0) != null && sf6Var.o()) {
            if (!z || (l = zkbVar.B0.l()) == null || this.b1 == gi3.n(l) || gi3.n(l) == e || this.b1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        k40 k40Var = this.m2;
        if (((gy) k40Var.e) != null) {
            if (((SurfaceView) k40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    bm.z0((SurfaceView) k40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) k40Var.f;
            if (textureView != null) {
                Bitmap bitmap = textureView.getBitmap(i, i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
        }
        canvas.save();
        od8 od8Var = this.C0;
        canvas.scale(i / od8Var.getMeasuredWidth(), i2 / od8Var.getMeasuredHeight());
        this.E0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(iib iibVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        ee8 ee8Var = this.q1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        kib kibVar = new kib(context, i, this.b0);
        kibVar.M0(iibVar);
        ts1 ts1Var = kibVar.h1;
        if (ts1Var != null) {
            for (View view : ts1Var.getViewPages()) {
                if (view instanceof fib) {
                    ((fib) view).f(false);
                }
            }
        }
        kibVar.G0(true);
        kibVar.J1 = new ns6(this, storyItem, (byte) 27);
        ((qkb) ee8Var).h(kibVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.c2 = i;
        this.s1 = xi7.s1(i).g0;
        this.K0.b = i;
        nc9 nc9Var = this.F1;
        if (nc9Var != null) {
            nc9Var.setCurrentAccount(i);
            this.F1.m(null, null, true);
        }
        nc9 nc9Var2 = this.R2;
        if (nc9Var2 != null) {
            nc9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(ee8 ee8Var) {
        this.q1 = ee8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.F2 != z) {
            this.F2 = z;
            if (z) {
                this.E0.i1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.k1) {
            this.l2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.B0 != z) {
            this.B0 = z;
            this.C0.invalidate();
            if (this.k1 && this.j0.a && Build.VERSION.SDK_INT < 33) {
                va7 va7Var = this.v3;
                if (z) {
                    bm.r(va7Var);
                    bm.g3(va7Var, 250L);
                    return;
                }
                bm.r(va7Var);
                zkb zkbVar = ((qkb) this.q1).d;
                zkbVar.l1 = true;
                zkbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            hm hmVar = this.E0;
            if (z) {
                hmVar.x0();
                hmVar.u0 = false;
            } else {
                hmVar.w0(false);
                hmVar.u0 = true;
            }
            this.x0 = 0L;
            this.C0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        od8 od8Var = this.C0;
        float x2 = view.getX() + od8Var.getX() + x;
        float y = view.getY() + od8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        keb kebVar;
        zkb zkbVar = this.j0;
        if (zkbVar != null && (kebVar = zkbVar.O0) != null && kebVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        TLRPC.User X1;
        if (u0() && (X1 = xi7.s1(this.c2).X1(Long.valueOf(this.j0.O0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.D3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-bm.M(8.0f)) * this.D3;
        fe8 fe8Var = this.O0;
        fe8Var.setTranslationY(f2);
        fe8Var.setAlpha(1.0f - this.D3);
        float f3 = (-bm.M(8.0f)) * this.D3;
        ImageView imageView = this.T;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.D3);
        float f4 = (-bm.M(8.0f)) * this.D3;
        ImageView imageView2 = this.U;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.D3);
        float f5 = (-bm.M(8.0f)) * this.D3;
        b6 b6Var = this.V;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.D3) * this.E2);
        jd8 jd8Var = this.w1;
        if (jd8Var != null) {
            jd8Var.setTranslationY(bm.M(8.0f) * this.D3);
            this.w1.setAlpha(1.0f - this.D3);
        }
        lib libVar = this.c0;
        if (libVar != null) {
            libVar.setTranslationY((-bm.M(8.0f)) * this.D3);
            libVar.setAlpha(1.0f - this.D3);
        }
        this.k0.setAlpha(1.0f - this.D3);
        ee8 ee8Var = this.q1;
        if (ee8Var == null) {
            f = 0.0f;
        } else {
            f = ((qkb) ee8Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        jd8 jd8Var2 = this.d0;
        if (jd8Var2 != null) {
            jd8Var2.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.n0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        jd8 jd8Var3 = this.p0;
        if (jd8Var3 != null) {
            jd8Var3.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            bd8Var.setAlpha(1.0f - this.D3);
            invalidate();
        }
        this.C0.invalidate();
    }

    public final void y0(bd9 bd9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        he8 he8Var = this.o1;
        TL_stories.StoryItem storyItem = he8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && bd9Var == null) {
            V();
            this.s1.i0(this.b1, he8Var.a, null);
        } else if (bd9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(this.c2).r.get("❤");
            if (tL_availableReaction != null) {
                this.P2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = xc9.a();
                ws5 b = ws5.b(document);
                ImageReceiver imageReceiver = this.L2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.Q2 = true;
                this.s1.i0(this.b1, he8Var.a, bd9.c(tL_availableReaction));
            }
        } else {
            V();
            this.s1.i0(this.b1, he8Var.a, bd9Var);
        }
        TL_stories.StoryItem storyItem2 = he8Var.a;
        jd8 jd8Var = this.d0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.e0.setReaction(bd9.d(reaction));
            jd8Var.setContentDescription(kh6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.e0.setReaction(null);
            jd8Var.setContentDescription(kh6.M0(2131754846, null));
            z2 = false;
        }
        if (this.d1 && z) {
            TL_stories.StoryItem storyItem3 = he8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = he8Var.a.views;
            int i2 = storyViews.reactions_count;
            if (z2) {
                i = 1;
            } else {
                i = -1;
            }
            int i3 = i2 + i;
            storyViews.reactions_count = i3;
            if (i3 < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = he8Var.a;
        ed9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        sf6 sf6Var;
        boolean z;
        if (this.n3 == null) {
            zkb zkbVar = this.j0;
            if (zkbVar != null && (sf6Var = zkbVar.B0) != null) {
                TLRPC.GroupCall groupCall = sf6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = xi7.s1(this.c2).L1(this.b1, true);
            this.n3 = L1;
            bd8 bd8Var = this.B1;
            if (bd8Var != null && L1 != null) {
                bd8Var.F2(true);
            }
        }
    }
}
