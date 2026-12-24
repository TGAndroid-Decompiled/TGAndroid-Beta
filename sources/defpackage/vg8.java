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
import org.telegram.tlgen.TLMethod_stories_exportStoryLink;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class vg8 extends oya implements tw7 {
    public static final int F3 = 0;
    public boolean A0;
    public g58 A1;
    public vf8 A2;
    public float A3;
    public boolean B0;
    public kr7 B1;
    public FrameLayout B2;
    private final Path B3;
    public boolean C0;
    public pf8 C1;
    public ac C2;
    public boolean C3;
    public final cg8 D0;
    public v02 D1;
    public boolean D2;
    public ValueAnimator D3;
    public final FrameLayout E0;
    public in5 E1;
    public rf8 E2;
    public float E3;
    public final hm F0;
    public ValueAnimator F1;
    public float F2;
    public final ImageReceiver G0;
    public hf9 G1;
    public boolean G2;
    public final ImageReceiver H0;
    public LinearLayout H1;
    public boolean H2;
    public final ArrayList I0;
    public TextView I1;
    public boolean I2;
    public Runnable J0;
    public TextView J1;
    public boolean J2;
    public final ag8 K0;
    public ikb K1;
    public boolean K2;
    public final wy3 L0;
    public ViewPropertyAnimator L1;
    public boolean L2;
    public cea M0;
    public final qm0 M1;
    public final ImageReceiver M2;
    public float N0;
    public final qm0 N1;
    public sm N2;
    public final ad0 O0;
    public final Paint O1;
    public final ImageReceiver O2;
    public final sg8 P0;
    public int P1;
    public qm P2;
    public final jkb Q0;
    public ValueAnimator Q1;
    public boolean Q2;
    public kzf R0;
    public float R1;
    public boolean R2;
    public int S0;
    public float S1;
    public hf9 S2;
    public c8 T0;
    public float T1;
    public boolean T2;
    public final ImageView U;
    public qg8 U0;
    public int U1;
    public float U2;
    public final ImageView V;
    public TL_stories.PeerStories V0;
    public boolean V1;
    public boolean V2;
    public final b6 W;
    public final ArrayList W0;
    public boolean W1;
    public float W2;
    public final ArrayList X0;
    public boolean X1;
    public int X2;
    public final tg8 Y0;
    public boolean Y1;
    public int Y2;
    public final xx9 Z0;
    public int Z1;
    public int Z2;
    public final fd9 a0;
    public ArrayList a1;
    public final int a2;
    public cf8 a3;
    public final ImageView b0;
    public int b1;
    public TextView b2;
    public float b3;
    public final n83 c0;
    public long c1;
    public m02 c2;
    public boolean c3;
    public final cmb d0;
    public boolean d1;
    public int d2;
    public b57 d3;
    public final xf8 e0;
    public boolean e1;
    public int e2;
    public c8 e3;
    public cib f0;
    public boolean f1;
    public boolean f2;
    public c8 f3;
    public in5 g0;
    public boolean g1;
    public k91 g2;
    public final sm0 g3;
    public in5 h0;
    public boolean h1;
    public boolean h2;
    public final y55 h3;
    public in5 i0;
    public long i1;
    public float i2;
    public final jm0 i3;
    public int j0;
    public final float j1;
    public l51 j2;
    public TL_stories.TL_premium_boostsStatus j3;
    public final qob k0;
    public int k1;
    public r k2;
    public fi1 k3;
    public final gg8 l0;
    public boolean l1;
    public int l2;
    public long l3;
    public final kf8 m0;
    public int m1;
    public boolean m2;
    public long m3;
    public final View n0;
    public int n1;
    public final k40 n2;
    public boolean n3;
    public final ImageView o0;
    public int o1;
    public final qo o2;
    public TLRPC.TL_channels_sendAsPeers o3;
    public final LinearLayout p0;
    public final ug8 p1;
    public final gn p2;
    public final cf8 p3;
    public final xf8 q0;
    public final eq q1;
    public final gn q2;
    public int q3;
    public io r0;
    public rg8 r1;
    public float r2;
    public final cf8 r3;
    public io s0;
    public boolean s1;
    public long s2;
    public final ArrayList s3;
    public gn t0;
    public yhb t1;
    public boolean t2;
    public final ArrayList t3;
    public gn u0;
    public boolean u1;
    public boolean u2;
    public boolean u3;
    public boolean v0;
    public boolean v1;
    public boolean v2;
    public boolean v3;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final ke7 w3;
    public long x0;
    public xf8 x1;
    public jn5 x2;
    public final gn x3;
    public long y0;
    public mp2 y1;
    public final qo8 y2;
    public final gn y3;
    public boolean z0;
    public f58 z1;
    public boolean z2;
    public final gn z3;

    public vg8(Context context, final qob qobVar, tg8 tg8Var, n83 n83Var) {
        super(context, null);
        this.C0 = true;
        this.I0 = new ArrayList();
        this.S0 = -5;
        this.j1 = 1.0f;
        ug8 ug8Var = new ug8(this);
        this.p1 = ug8Var;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.T1 = -1.0f;
        this.a2 = ConnectionsManager.generateClassGuid();
        this.p2 = new gn(this);
        this.q2 = new gn(this);
        qo8 qo8Var = new qo8();
        this.y2 = qo8Var;
        this.F2 = 1.0f;
        this.p3 = new cf8(this, (byte) 0);
        this.r3 = new cf8(this, (byte) 1);
        this.s3 = new ArrayList();
        this.t3 = new ArrayList();
        this.w3 = new ke7(this, (byte) 7);
        this.x3 = new gn(this);
        this.y3 = new gn(this);
        this.z3 = new gn(this);
        this.B3 = new Path();
        qo8Var.E = new pr4(this, (byte) 23);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.n2 = obj;
        this.o2 = new qo((int[]) null);
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        hm hmVar = new hm(this, (byte) 5);
        this.F0 = hmVar;
        hmVar.B0 = false;
        hmVar.z1 = true;
        hmVar.y = true;
        hmVar.R(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.M2 = imageReceiver;
        imageReceiver.z1 = true;
        imageReceiver.y = true;
        imageReceiver.R(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.O2 = imageReceiver2;
        imageReceiver2.z1 = true;
        imageReceiver2.y = true;
        imageReceiver2.R(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.G0 = imageReceiver3;
        imageReceiver3.z1 = true;
        imageReceiver3.y = true;
        imageReceiver3.R(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.H0 = imageReceiver4;
        imageReceiver4.z1 = true;
        imageReceiver4.y = true;
        imageReceiver4.R(0);
        hmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.O0 = new ad0((k0c) null);
        this.k0 = qobVar;
        this.Y0 = tg8Var;
        this.q1 = tg8Var.g;
        this.t1 = pk7.u1(znc.t0).Q1();
        tg8Var.l.setColor(-16777216);
        this.O1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.c0 = n83Var;
        setClipChildren(false);
        ag8 ag8Var = new ag8(this, context, this.D0, n83Var, qobVar);
        this.K0 = ag8Var;
        jm0 jm0Var = new jm0(0.8f, p0c.De, n83Var);
        this.i3 = jm0Var;
        u55 u55Var = new u55();
        u55Var.a(fp2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && hqa.e()) {
            y55 y55Var = new y55(u55Var);
            this.h3 = y55Var;
            y55Var.m(bm.M(8.0f));
            u55Var = y55Var;
        } else {
            this.h3 = null;
        }
        rwc rwcVar = new rwc(this);
        sm0 sm0Var = new sm0(u55Var, u55Var, u55Var);
        sm0Var.h = rwcVar;
        sm0Var.i = this;
        this.g3 = sm0Var;
        this.M1 = sm0Var.c(this, jm0Var, false);
        qm0 c = sm0Var.c(this, jm0Var, false);
        this.N1 = c;
        c.v(bm.M(32.0f));
        cg8 cg8Var = new cg8(this, context, tg8Var, qobVar);
        this.D0 = cg8Var;
        cg8Var.setClipChildren(false);
        this.L0 = new wy3(this.d2, cg8Var);
        cg8Var.addView(ag8Var, o6f.c(-1.0f, -1));
        gg8 gg8Var = new gg8(this, getContext(), qobVar.E, qobVar, n83Var);
        this.l0 = gg8Var;
        gg8Var.b0.setOnClickListener(new df8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.o0 = imageView;
        imageView.setImageDrawable(tg8Var.m);
        int M = bm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new df8(this, (byte) 2));
        imageView.setContentDescription(wi6.M0(2131745043, null));
        cdf.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(tg8Var.n);
        imageView2.setPadding(M, M, M, M);
        xf8 xf8Var = new xf8(this, getContext(), (byte) 1);
        this.q0 = xf8Var;
        io ioVar = this.s0;
        if (ioVar != null) {
            ioVar.setCallback(xf8Var);
        }
        xf8Var.setWillNotDraw(false);
        xf8Var.setOnClickListener(new df8(this, (byte) 3));
        xf8 xf8Var2 = new xf8(this, getContext(), (byte) 2);
        this.e0 = xf8Var2;
        io ioVar2 = this.r0;
        if (ioVar2 != null) {
            ioVar2.setCallback(xf8Var2);
        }
        xf8Var2.setWillNotDraw(false);
        xf8Var2.setOnClickListener(new df8(this, (byte) 4));
        xf8Var2.setOnLongClickListener(new v0(this, qobVar, (byte) 6));
        cib cibVar = new cib(context, tg8Var);
        this.f0 = cibVar;
        cibVar.setPadding(M, M, M, M);
        xf8Var2.addView(this.f0, o6f.e(40, 40, 3));
        xf8Var.addView(imageView2, o6f.e(40, 40, 3));
        cdf.b(xf8Var2, 0.3f, 5.0f);
        cdf.b(xf8Var, 0.3f, 5.0f);
        hmVar.z1 = true;
        hmVar.n0(cg8Var);
        xx9 xx9Var = new xx9(10);
        this.Z0 = xx9Var;
        cg8Var.setOutlineProvider(xx9Var);
        cg8Var.setClipToOutline(true);
        addView(cg8Var);
        sg8 sg8Var = new sg8(context, ug8Var);
        this.P0 = sg8Var;
        sg8Var.setOnClickListener(new View.OnClickListener(this) {
            public final vg8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                qob qobVar2 = qobVar;
                vg8 vg8Var = this.b;
                switch (b) {
                    case 0:
                        if (vg8Var.p1.h()) {
                            qobVar2.T();
                            if (!qob.D1) {
                                pk7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = vg8Var.W;
                            if (!qob.D1) {
                                i = 2131747976;
                            } else {
                                i = 2131743326;
                            }
                            b6Var.setContentDescription(wi6.M0(i, null));
                            return;
                        }
                        vg8Var.R0(true);
                        return;
                    default:
                        long j = znc.h(vg8Var.d2).n;
                        long j2 = vg8Var.c1;
                        if (j == j2) {
                            Bundle j3 = j47.j(1, "type");
                            j3.putLong("dialog_id", vg8Var.c1);
                            qobVar2.L(new bu6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            qobVar2.L(ProfileActivity.d3(j2));
                            return;
                        } else {
                            qobVar2.L(zv1.fa(j2));
                            return;
                        }
                }
            }
        });
        cg8Var.addView(sg8Var, o6f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.E0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.p0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, o6f.r(40, 40, 5));
        linearLayout.addView(xf8Var, o6f.r(40, 40, 5));
        linearLayout.addView(xf8Var2, o6f.r(40, 40, 5));
        addView(linearLayout, o6f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.U = imageView3;
        imageView3.setImageDrawable(tg8Var.q);
        imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView3.setBackground(p0c.d0(-1, 1, -1));
        imageView3.setContentDescription(wi6.M0(2131754834, null));
        cg8Var.addView(imageView3, o6f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.V = imageView4;
        imageView4.setImageDrawable(tg8Var.r);
        imageView4.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView4.setBackground(p0c.d0(-1, 1, -1));
        imageView4.setContentDescription(wi6.M0(2131754803, null));
        cg8Var.addView(imageView4, o6f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new v17(qobVar, (byte) 13));
        imageView3.setOnClickListener(new hi(this, n83Var, qobVar, context, tg8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.W = b6Var;
        cg8Var.addView(b6Var, o6f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.a0 = imageView5;
        imageView5.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.b0 = imageView6;
        imageView6.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        imageView6.setImageDrawable(tg8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        cmb cmbVar = new cmb(context);
        this.d0 = cmbVar;
        cmbVar.setOnClickListener(new df8(this, (byte) 0));
        cg8Var.addView(cmbVar, o6f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final vg8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                qob qobVar2 = qobVar;
                vg8 vg8Var = this.b;
                switch (b) {
                    case 0:
                        if (vg8Var.p1.h()) {
                            qobVar2.T();
                            if (!qob.D1) {
                                pk7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = vg8Var.W;
                            if (!qob.D1) {
                                i = 2131747976;
                            } else {
                                i = 2131743326;
                            }
                            b6Var2.setContentDescription(wi6.M0(i, null));
                            return;
                        }
                        vg8Var.R0(true);
                        return;
                    default:
                        long j = znc.h(vg8Var.d2).n;
                        long j2 = vg8Var.c1;
                        if (j == j2) {
                            Bundle j3 = j47.j(1, "type");
                            j3.putLong("dialog_id", vg8Var.c1);
                            qobVar2.L(new bu6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            qobVar2.L(ProfileActivity.d3(j2));
                            return;
                        } else {
                            qobVar2.L(zv1.fa(j2));
                            return;
                        }
                }
            }
        });
        this.Q0 = new jkb(this, tg8Var);
        cg8Var.addView(gg8Var, o6f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.n0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        kf8 kf8Var = new kf8(this, context, qobVar, qobVar.w, view, frameLayout, qobVar);
        this.m0 = kf8Var;
        cg8Var.addView(view, o6f.e(-1, 200, 87));
        cg8Var.addView(kf8Var, o6f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        cg8Var.addView(frameLayout, o6f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = bm.M(20.0f);
        int p = fp2.p(-1, 100);
        b6Var.setBackground(p0c.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = bm.M(20.0f);
        int p2 = fp2.p(-1, 100);
        imageView3.setBackground(p0c.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = bm.M(20.0f);
        int p3 = fp2.p(-1, 100);
        imageView4.setBackground(p0c.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = bm.M(20.0f);
        int p4 = fp2.p(-1, 100);
        imageView.setBackground(p0c.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = bm.M(20.0f);
        int p5 = fp2.p(-1, 100);
        xf8Var2.setBackground(p0c.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = bm.M(20.0f);
        int p6 = fp2.p(-1, 100);
        xf8Var.setBackground(p0c.h0(M7, M7, M7, M7, 0, p6, p6));
        zyb zybVar = gg8Var.W;
        View m = zybVar.m(context);
        bm.F2(m);
        addView(m);
        zybVar.D = new ws1(this, (byte) 2);
        zybVar.Q(this);
    }

    public static void K0(xhb xhbVar, ImageReceiver imageReceiver, String str) {
        if (xhbVar.s) {
            imageReceiver.W(null, null, gu5.g(xhbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(gu5.g(xhbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.d2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.p2.c;
        dfa dfaVar = this.k0.x;
        if (dfaVar == null) {
            f = 0.0f;
        } else {
            f = dfaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        qob qobVar;
        if (!this.p1.f || (qobVar = this.k0) == null || qobVar.B0 == null || p0(true)) {
            return 0L;
        }
        return qobVar.B0.m();
    }

    public final boolean A0() {
        pf8 pf8Var = this.C1;
        if (pf8Var == null) {
            return false;
        }
        boolean z = pf8Var.o3;
        if (z) {
            pf8Var.h2();
        }
        bm.h3(new cf8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        jf8 jf8Var;
        ry0 ry0Var;
        int i;
        long j2;
        pk7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.C1.getTextWithEntities();
        long e = znc.h(this.d2).e();
        TLRPC.Peer l = this.k0.B0.l();
        if (l != null) {
            e = qi3.n(l);
        }
        Context context = getContext();
        int i2 = this.d2;
        String r = qi3.r(i2, this.c1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.l3;
        jf8 jf8Var2 = new jf8(this, (byte) 0);
        n83 n83Var = new n83();
        ry0 ry0Var2 = new ry0(1, (k0c) n83Var, context, false);
        ry0Var2.F();
        ry0Var2.u0 = false;
        LinearLayout i3 = nu9.i(context, 1);
        ry0Var2.N = i3;
        int[] iArr = pk7.u1(i2).W3;
        CharSequence k0 = fc7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j3;
            jf8Var = jf8Var2;
            ry0Var = ry0Var2;
            i = ((bn[]) spannable.getSpans(0, k0.length(), bn.class)).length + ((py3[]) spannable.getSpans(0, k0.length(), py3.class)).length;
        } else {
            j = j3;
            jf8Var = jf8Var2;
            ry0Var = ry0Var2;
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
            int i4 = length * 7;
            int i5 = iArr[i4];
            int[] iArr2 = iArr;
            int i6 = iArr2[i4 + 2];
            if (i <= iArr2[i4 + 3] && k0.length() <= i6) {
                max = Math.max(max, i5);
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
        pg6 pg6Var = new pg6(i2, context, true);
        LinearLayout i7 = nu9.i(context, 0);
        kd kdVar = new kd(context, wi6.M0(2131748483, null), n83Var);
        i7.addView(kdVar, o6f.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        kd kdVar2 = new kd(context, wi6.M0(2131748484, null), n83Var);
        i7.addView(kdVar2, o6f.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        kd kdVar3 = new kd(context, wi6.M0(2131748485, null), n83Var);
        i7.addView(kdVar3, o6f.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        an5 an5Var = new an5(context, n83Var, r6);
        jf8 jf8Var3 = jf8Var;
        cqc[] cqcVarArr = {new zm5(jArr, l61Var, new gp2[1], obj, pg6Var, i2, kdVar, kdVar2, kdVar3, an5Var, new boolean[]{true}, (byte) 0)};
        pg6Var.set(obj);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = pk7.u1(i2).n4.a3.f();
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i9] >= messageMinPrice) {
                if (i9 > 0 && arrayList.isEmpty() && iArr4[i9] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i10 = iArr4[i9];
                if (i10 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                }
                arrayList.add(Integer.valueOf(i10));
                if (iArr4[i9] == f) {
                    break;
                }
            }
            i9++;
            iArr3 = iArr4;
            i8 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) o40.h(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        an5Var.f0 = iArr5;
        an5Var.setValue((int) jArr[0]);
        i3.addView(an5Var, o6f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        cqcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, o6f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = p0c.d5;
        TextView b = tef.b(context, 20.0f, i12, true, n83Var);
        nu9.q(b, 17, null, 2131748480);
        i3.addView(b, o6f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = tef.b(context, 14.0f, i12, false, n83Var);
        b2.setGravity(17);
        nu9.r(null, null, 2131748481, new Object[]{r}, b2);
        i3.addView(b2, o6f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(pg6Var, o6f.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(l61Var, o6f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        ry0Var.show();
        l61Var.setOnClickListener(new p25(jf8Var3, jArr, ry0Var, (byte) 4));
    }

    public final void C0() {
        ug8 ug8Var = this.p1;
        if (ug8Var.a == null) {
            return;
        }
        TLMethod_stories_exportStoryLink tLMethod_stories_exportStoryLink = new TLMethod_stories_exportStoryLink();
        tLMethod_stories_exportStoryLink.id = ug8Var.a.id;
        tLMethod_stories_exportStoryLink.peer = pk7.u1(this.d2).l1(this.c1);
        ConnectionsManager.getInstance(this.d2).sendRequest(tLMethod_stories_exportStoryLink, new Object());
    }

    public final void D0() {
        if (this.C1 == null) {
            return;
        }
        d0();
        this.j2.p1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.j2.X0(-1, true);
        l51 l51Var = this.j2;
        l51Var.a1 = this.c1;
        l51Var.v0();
        this.j2.i0().setText(this.C1.getFieldText());
        ((hob) this.r1).h(this.j2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.c1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = pk7.u1(this.d2).S0(this.c1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.k0.L(new zv1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg8.F0(long):void");
    }

    public final void G0() {
        ug8 ug8Var = this.p1;
        TL_stories.StoryItem storyItem = ug8Var.a;
        if ((storyItem == null && ug8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = ug8Var.f();
        boolean z = ug8Var.e;
        if (f != null && f.exists()) {
            MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        ug8 ug8Var;
        if (this.l1 != z) {
            this.l1 = z;
            fd9 fd9Var = this.a0;
            int i3 = 0;
            if (z) {
                if (this.k0.a && Build.VERSION.SDK_INT < 33) {
                    qob qobVar = ((hob) this.r1).d;
                    qobVar.l1 = true;
                    qobVar.U();
                    ke7 ke7Var = this.w3;
                    bm.r(ke7Var);
                    bm.h3(ke7Var, 100L);
                }
                F0(j);
                X0();
                fd9Var.setAnimation(this.Y0.u);
                this.l1 = true;
                this.P0.a.getImageReceiver().t0(true, true);
                if (this.p1.a != null) {
                    zf4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + ug8Var.a.id + " " + ug8Var.d());
                }
            } else {
                Z();
                fd9Var.a();
                this.M0 = null;
                this.m2 = false;
                this.p2.f(true, 0.0f);
                this.D0.invalidate();
                invalidate();
                a0();
                qob qobVar2 = ((hob) this.r1).d;
                qobVar2.I0 = false;
                qobVar2.U();
            }
            if (this.l1) {
                i = 3;
            } else {
                i = 2;
            }
            this.F0.R(i);
            if (this.l1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.G0.R(i2);
            if (this.l1) {
                i3 = 2;
            }
            this.H0.R(i3);
            if (this.d1 || this.e1) {
                yhb yhbVar = this.t1;
                long j2 = this.c1;
                boolean z2 = this.l1;
                kp6 kp6Var = yhbVar.m;
                axc axcVar = (axc) kp6Var.f(j2);
                if (axcVar == null) {
                    axcVar = new axc(yhbVar.a, j2, yhbVar);
                    kp6Var.k(j2, axcVar);
                }
                axcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.c1 != j) {
            ug8 ug8Var = this.p1;
            ug8Var.b = null;
            ug8Var.a = null;
        }
        this.c1 = j;
        this.a1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.k0.Q0;
        yhb yhbVar = this.t1;
        boolean z = true;
        if (peerStories != null) {
            yhbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = yhbVar.x(j);
        if (x == null) {
            x = yhbVar.y(j);
        } else {
            z = false;
        }
        yhbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.m3 && this.n3 == z2) {
            return;
        }
        this.m3 = j;
        this.n3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        sg8 sg8Var = this.P0;
        if (i >= 0) {
            if (this.d1 && !z2) {
                sg8Var.b.l(wi6.M0(2131745225, null), false);
                sg8Var.b.i(null);
                return;
            }
            TLRPC.User Z1 = pk7.u1(this.d2).Z1(Long.valueOf(j));
            if (Z1 != null && Z1.verified) {
                Drawable mutate = getContext().getDrawable(2131232832).mutate();
                mutate.setAlpha(255);
                jp2 jp2Var = new jp2(mutate, null);
                jp2Var.x = true;
                int M = bm.M(16.0f);
                int M2 = bm.M(16.0f);
                jp2Var.h = M;
                jp2Var.n = M2;
                sg8Var.b.i(jp2Var);
            } else {
                sg8Var.b.i(null);
            }
            if (Z1 != null) {
                sg8Var.b.l(sy3.m(bm.E2(yx2.p(Z1)), sg8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            sg8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = pk7.u1(this.d2).M0(Long.valueOf(-j));
        og0 og0Var = sg8Var.b;
        og0 og0Var2 = sg8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        og0Var.l(bm.E2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232832).mutate();
            mutate2.setAlpha(255);
            jp2 jp2Var2 = new jp2(mutate2, null);
            jp2Var2.x = true;
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            jp2Var2.h = M3;
            jp2Var2.n = M4;
            og0Var2.i(jp2Var2);
            return;
        }
        og0Var2.i(null);
    }

    public final void M0(float f, float f2, cea ceaVar) {
        this.N0 = f;
        this.b3 = 1.0f / f2;
        if (this.M0 != ceaVar) {
            this.M0 = ceaVar;
            if (ceaVar != null) {
                ImageReceiver imageReceiver = ceaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    hm hmVar = this.F0;
                    hmVar.d0 = null;
                    hmVar.a1.setShader(null);
                    hmVar.s0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        ug8 ug8Var = this.p1;
        if (ug8Var.a != null) {
            qob qobVar = this.k0;
            if (qobVar.f != null) {
                String b = ug8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    uv0 uv0Var = new uv0(this.c0, (byte) 5);
                    if (this.e1) {
                        chat = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
                    }
                    if (pk7.u1(this.d2).n5() && ((!this.e1 && !moc.C(this.c1)) || bf2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vf8 vf8Var = new vf8(this, qobVar.f.getContext(), b, b, z2, uv0Var);
                    this.A2 = vf8Var;
                    vf8Var.Z1 = true;
                    TL_stories.StoryItem storyItem = ug8Var.a;
                    storyItem.dialogId = this.c1;
                    vf8Var.w2 = storyItem;
                    vf8Var.j2 = new gm3(this, (byte) 27);
                    ((hob) this.r1).h(vf8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.L1.startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
            }
        }
    }

    public final void O0() {
        cg8 cg8Var = this.D0;
        n83 n83Var = this.c0;
        new j41(cg8Var, n83Var).t(wi6.M0(2131743310, null), n83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = wi6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        deVar.U = wi6.M0(2131746810, null);
        ((hob) this.r1).h(deVar);
    }

    public final void Q0(boolean z) {
        if (this.T2 != z) {
            ug8 ug8Var = this.p1;
            if (ug8Var.a != null) {
                this.T2 = z;
                if (z) {
                    this.S2.setVisibility(0);
                }
                this.S2.setStoryItem(ug8Var.a);
                qob qobVar = ((hob) this.r1).d;
                qobVar.p1 = z;
                qobVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.U2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.S2.setTransitionProgress(this.U2);
                    ofFloat.addUpdateListener(new gf8(this, (byte) 1));
                    ofFloat.addListener(new mf8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(a73.g);
                    ofFloat.start();
                    return;
                }
                if (this.S2.getReactionsWindow() != null) {
                    this.S2.getReactionsWindow().e();
                }
                this.S2.animate().alpha(0.0f).setDuration(150L).setListener(new nf8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.h0 == null) {
            in5 in5Var = new in5(getContext(), 1);
            in5Var.o(1.0f, -56.0f);
            this.h0 = in5Var;
            in5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.D0.addView(this.h0, o6f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        in5 in5Var2 = this.h0;
        if (z) {
            i = 2131744085;
        } else {
            i = 2131743935;
        }
        in5Var2.u(wi6.M0(i, null));
        this.h0.x();
    }

    public final void S0() {
        String str;
        b41 K;
        if (this.h1) {
            return;
        }
        if (this.f1) {
            if (this.j3 != null && this.k3 != null) {
                qb6.j1(new vv0(this, (byte) 9), this.j3, this.k3, this.c1, true);
                return;
            }
            qob qobVar = this.k0;
            if (qobVar != null) {
                qobVar.k1 = true;
                qobVar.U();
            }
            pk7.u1(this.d2).G0().a(this.c1, new jf8(this, (byte) 1));
            return;
        }
        pf8 pf8Var = this.C1;
        int i = -this.S0;
        this.S0 = i;
        bm.E3(i, pf8Var, null);
        cy0.APP_ERROR.a();
        if (this.c1 >= 0) {
            str = moc.r(pk7.u1(this.d2).Z1(Long.valueOf(this.c1)));
        } else {
            str = "";
        }
        boolean P3 = pk7.u1(this.d2).P3();
        n83 n83Var = this.c0;
        cg8 cg8Var = this.D0;
        if (P3) {
            K = new j41(cg8Var, n83Var).Q(2131624215, 36, bm.W2(wi6.a0(null, null, 2131743235, str)));
        } else {
            K = new j41(cg8Var, n83Var).K(2131624215, bm.W2(wi6.a0(null, null, 2131743235, str)), wi6.M0(2131743236, null), new cf8(this, (byte) 11));
        }
        K.j();
    }

    public final boolean T0(boolean z) {
        if (this.k0.R0) {
            z = !z;
        }
        int i = this.k1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.k1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.k1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        vg8 currentPeerView;
        r rVar = this.k2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.c1;
        TL_stories.StoryItem storyItem = this.p1.a;
        qob qobVar = this.k0;
        qobVar.getClass();
        if (j != 0 && storyItem != null) {
            qob.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.J2 = true;
        gob gobVar = qobVar.o0;
        if (gobVar != null && (currentPeerView = gobVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            b41 J = new j41(this.D0, this.c0).J(2131624029, wi6.M0(2131748152, null), wi6.M0(2131743026, null), 5000, false, new cf8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        pk7.u1(this.d2).r0(this.c1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.d2;
        if (i > 0) {
            TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
            str = Z1.first_name;
            z = Z1.stories_hidden;
            user = Z1;
        } else {
            TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        bm.h3(new zt0(this, pk7.u1(this.d2), j, !z, str, user), 200L);
    }

    public final void V() {
        cib cibVar = this.f0;
        cibVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(cibVar, (byte) 1)).setDuration(150L).start();
        int M = bm.M(8.0f);
        cib cibVar2 = new cib(getContext(), this.Y0);
        this.f0 = cibVar2;
        cibVar2.setPadding(M, M, M, M);
        this.f0.setAlpha(0.0f);
        this.f0.setScaleX(0.8f);
        this.f0.setScaleY(0.8f);
        this.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.e0.addView(this.f0, o6f.e(40, 40, 3));
        this.R2 = false;
    }

    public final void V0() {
        if (!pk7.u1(this.d2).n5()) {
            return;
        }
        File f = this.p1.f();
        if (f != null && f.exists()) {
            vf8 vf8Var = this.A2;
            if (vf8Var != null) {
                vf8Var.dismiss();
            }
            bm.h3(new cf8(this, (byte) 8), 120L);
            return;
        }
        P0();
    }

    public final void W(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.E3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.D3 = ofFloat;
        ofFloat.addUpdateListener(new gf8(this, (byte) 2));
        this.D3.addListener(new mf8(this, z, (byte) 1));
        this.D3.setDuration(420L);
        this.D3.setInterpolator(a73.h);
        this.D3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (pk7.u1(this.d2).y2()) {
            i5.b(this.d2);
            return;
        }
        int i = hqa.Z;
        if (i > 0 && this.L2) {
            int i2 = i - 1;
            hqa.Z = i2;
            hqa.R(i2);
            de deVar = new de(0, this.c0, getContext());
            deVar.setTitle(wi6.M0(2131744366, null));
            deVar.n(wi6.M0(2131744367, null));
            String M0 = wi6.M0(2131746337, null);
            oe oeVar = new oe(runnable, (byte) 15);
            deVar.m0 = M0;
            deVar.n0 = oeVar;
            String M02 = wi6.M0(2131752564, null);
            ze8 ze8Var = new ze8((byte) 3);
            deVar.o0 = M02;
            deVar.p0 = ze8Var;
            deVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg8.X0():void");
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
        this.f2 = false;
        this.w2 = true;
        this.c3 = false;
        this.e1 = false;
        this.f1 = false;
        long j = this.c1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        sg8 sg8Var = this.P0;
        ad0 ad0Var = this.O0;
        if (i4 >= 0) {
            if (j == znc.h(this.d2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.d1 = z5;
            TLRPC.User Z1 = pk7.u1(this.d2).Z1(Long.valueOf(this.c1));
            TL_account.RequirementToContact Q2 = pk7.u1(this.d2).Q2(this.c1);
            if (!znc.h(this.d2).p() && (Q2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.g1 = z6;
            this.i1 = qi3.j(Q2);
            ad0Var.q(Z1);
            sg8Var.a.getImageReceiver().S(Z1, ad0Var, null);
            L0(this.c1, true, false);
        } else {
            this.d1 = false;
            this.e1 = true;
            if (!this.t1.g(j)) {
                boolean z7 = l21.a;
            } else {
                this.c3 = true;
            }
            TLRPC.Chat M0 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
            boolean V = bf2.V(M0);
            this.f1 = !V;
            if (!V && pk7.u1(this.d2).N0(-this.c1) == null) {
                en7.a0(this.d2).H0(-this.c1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.f1 && !bf2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.g1 = z;
            this.i1 = pk7.u1(this.d2).O1(this.c1);
            ad0Var.p(M0);
            sg8Var.a.getImageReceiver().S(M0, ad0Var, null);
            L0(this.c1, true, false);
        }
        if (this.l1 && (this.d1 || this.e1)) {
            yhb yhbVar = this.t1;
            long j2 = this.c1;
            kp6 kp6Var = yhbVar.m;
            axc axcVar = (axc) kp6Var.f(j2);
            if (axcVar == null) {
                axcVar = new axc(yhbVar.a, j2, yhbVar);
                kp6Var.k(j2, axcVar);
            }
            axcVar.b(true);
        }
        b1();
        this.k1 = i;
        if (i < 0) {
            this.k1 = 0;
        }
        this.x0 = 0L;
        this.z0 = false;
        this.j3 = null;
        this.k3 = null;
        boolean z8 = this.e1;
        cg8 cg8Var = this.D0;
        qob qobVar = this.k0;
        int i5 = 8;
        ug8 ug8Var = this.p1;
        if (z8) {
            l0();
            if (this.C1 == null && (this.f1 || ug8Var.f)) {
                f0();
            }
            if (this.C1 != null) {
                TLRPC.Chat M02 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
                pf8 pf8Var = this.C1;
                if (ug8Var.f || (!u0() && this.f1 && (bf2.q(M02) || bf2.s0(M02)))) {
                    i5 = 0;
                }
                pf8Var.setVisibility(i5);
                pf8 pf8Var2 = this.C1;
                boolean z9 = ug8Var.f;
                p0(true);
                pf8Var2.U1(z9);
                pf8 pf8Var3 = this.C1;
                if (ug8Var.f && !p0(true) && (this.W1 || this.C1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pf8Var3.b2(z4, true);
                zw3 editField = this.C1.getEditField();
                long j3 = this.c1;
                TL_stories.StoryItem storyItem = ug8Var.a;
                qobVar.getClass();
                editField.setText(qob.y(j3, storyItem));
                this.C1.M1(this.d2, this.c1);
                this.C1.B2(M02, null);
            }
            io ioVar = this.r0;
            n83 n83Var = this.c0;
            if (ioVar == null) {
                io ioVar2 = new io(false, false, false);
                this.r0 = ioVar2;
                xf8 xf8Var = this.e0;
                ioVar2.setCallback(xf8Var);
                this.r0.u(n83Var.h(p0c.A6));
                this.r0.w(bm.M(14.0f));
                this.t0 = new gn(xf8Var);
            }
            xf8 xf8Var2 = this.q0;
            if (xf8Var2 != null && this.s0 == null) {
                io ioVar3 = new io(false, false, false);
                this.s0 = ioVar3;
                ioVar3.setCallback(xf8Var2);
                this.s0.u(n83Var.h(p0c.A6));
                this.s0.w(bm.M(14.0f));
                this.u0 = new gn(xf8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.b1 = getStoriesCount();
            cg8Var.invalidate();
            invalidate();
        } else if (this.d1) {
            l0();
            boolean z10 = ug8Var.f;
            xf8 xf8Var3 = this.x1;
            if (z10) {
                xf8Var3.setVisibility(8);
                if (this.C1 == null) {
                    f0();
                }
                this.C1.setVisibility(0);
            } else {
                xf8Var3.setVisibility(0);
                pf8 pf8Var4 = this.C1;
                if (pf8Var4 != null) {
                    pf8Var4.setVisibility(8);
                }
            }
            pf8 pf8Var5 = this.C1;
            if (pf8Var5 != null) {
                boolean z11 = ug8Var.f;
                p0(true);
                pf8Var5.U1(z11);
                pf8 pf8Var6 = this.C1;
                if (ug8Var.f && !p0(true) && (this.W1 || this.C1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pf8Var6.b2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.a1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(qobVar.P0));
                    if (indexOf < 0 && !this.a1.isEmpty()) {
                        if (qobVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (qobVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                            indexOf = this.a1.size() - 1;
                        }
                    }
                    this.k1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.X0.isEmpty();
                    ArrayList arrayList2 = this.W0;
                    if (!isEmpty) {
                        this.k1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.t1.f.get(this.c1)) {
                                this.k1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            W0(false);
            cg8Var.invalidate();
            invalidate();
        } else {
            if (this.C1 == null) {
                f0();
            }
            if (this.g1 && this.H1 == null) {
                j0();
            }
            if (this.H1 != null) {
                if (this.g1 || this.h1) {
                    Y0();
                }
                LinearLayout linearLayout = this.H1;
                if ((this.g1 && !ug8Var.f) || this.h1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            ikb ikbVar = this.K1;
            if (ikbVar != null) {
                ikbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            pf8 pf8Var7 = this.C1;
            if (pf8Var7 != null) {
                if (!u0() && !moc.C(this.c1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                pf8Var7.setVisibility(i2);
                pf8 pf8Var8 = this.C1;
                boolean z12 = ug8Var.f;
                p0(true);
                pf8Var8.U1(z12);
                pf8 pf8Var9 = this.C1;
                if (ug8Var.f && !p0(true) && (this.W1 || this.C1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pf8Var9.b2(z2, true);
                zw3 editField2 = this.C1.getEditField();
                long j4 = this.c1;
                TL_stories.StoryItem storyItem2 = ug8Var.a;
                qobVar.getClass();
                editField2.setText(qob.y(j4, storyItem2));
                this.C1.M1(this.d2, this.c1);
                TLRPC.UserFull a2 = pk7.u1(this.d2).a2(this.c1);
                if (a2 != null) {
                    this.C1.B2(null, a2);
                } else {
                    pk7.u1(this.d2).h3(pk7.u1(this.d2).Z1(Long.valueOf(this.c1)), this.a2, false, null);
                }
            }
            this.b1 = getStoriesCount();
            xf8 xf8Var4 = this.x1;
            if (xf8Var4 != null) {
                xf8Var4.setVisibility(8);
            }
            cg8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        int i;
        boolean z = this.h1;
        TextView textView = this.I1;
        if (z) {
            if (textView != null) {
                textView.setText(wi6.M0(2131748492, null));
            }
            TextView textView2 = this.J1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.f1) {
                i = 2131744143;
            } else {
                i = 2131743971;
            }
            textView.setText(wi6.M0(i, null));
        }
        TextView textView3 = this.J1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.J1.setText(wi6.M0(2131743970, null));
        }
    }

    public final void Z() {
        gg8 gg8Var = this.l0;
        if (gg8Var.W.w()) {
            gg8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.a1;
        qob qobVar = this.k0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.X0;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((xhb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == qobVar.P0) {
                        this.k1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.a1.indexOf(Integer.valueOf(qobVar.P0));
            if (indexOf < 0 && !this.a1.isEmpty()) {
                if (qobVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (qobVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                    indexOf = this.a1.size() - 1;
                }
            }
            this.k1 = i + indexOf;
        } else {
            int i3 = qobVar.e1.get(this.c1, -1);
            this.k1 = i3;
            if (i3 == -1 && !qobVar.N0 && (peerStories = this.V0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.W0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.V0.max_read_id) {
                        this.k1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.k1 == -1) {
            this.k1 = 0;
        }
    }

    public final void a0() {
        if (this.l1) {
            ((hob) this.r1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.e3;
        if (c8Var != null && this.d3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(qob.B1 - 0.2f) < 0.05f) {
                    this.e3.setSubtext(wi6.M0(2131743048, null));
                } else if (Math.abs(qob.B1 - 0.5f) < 0.05f) {
                    this.e3.setSubtext(wi6.M0(2131743050, null));
                } else if (Math.abs(qob.B1 - 1.0f) < 0.05f) {
                    this.e3.setSubtext(wi6.M0(2131743051, null));
                } else if (Math.abs(qob.B1 - 1.5f) < 0.05f) {
                    this.e3.setSubtext(wi6.M0(2131743052, null));
                } else {
                    int i = (Math.abs(qob.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(qob.B1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.e3;
                    if (i < 0) {
                        c8Var2.setSubtext(wi6.M0(2131743049, null));
                    } else {
                        c8Var2.setSubtext(wi6.a0(null, null, 2131743053, p0b.a(qob.B1).concat("x")));
                    }
                }
            }
            this.d3.B0(z, qob.B1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.C1 != null && this.G2 && this.B0) {
            cf8 cf8Var = this.p3;
            bm.r(cf8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.t1.B;
            this.C1.Q(true);
            boolean z2 = this.g1;
            ug8 ug8Var = this.p1;
            if ((z2 && !ug8Var.f) || this.h1) {
                this.L2 = false;
                this.C1.setEnabled(false);
                this.C1.W1(" ", z);
            } else if (this.i1 > 0) {
                this.L2 = false;
                this.C1.setEnabled(true);
                this.C1.W1(fbb.U0(wi6.a0(null, null, 2131743403, wi6.E(this.i1, ','))), z);
            } else {
                if (!ug8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.d2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.L2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.d2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = wi6.a0(null, null, 2131744369, String.format(locale, "%02d:%02d", 99, 99));
                        this.C1.setEnabled(true);
                        int i5 = ((((int) this.C1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.C1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.C1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.C1.getEditField().getMeasuredWidth() ? 0 : -1));
                        pf8 pf8Var = this.C1;
                        if (i5 >= 0) {
                            String a02 = wi6.a0(null, null, 2131744369, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            pf8Var.e = a02;
                            pf8Var.f = format;
                            pf8Var.x2(z);
                        } else {
                            pf8Var.W1(wi6.a0(null, null, 2131744370, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        bm.h3(cf8Var, 1000L);
                        return;
                    }
                }
                this.L2 = false;
                this.C1.setEnabled(true);
                boolean z3 = ug8Var.f;
                pf8 pf8Var2 = this.C1;
                if (z3) {
                    long starsPrice = pf8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    pf8 pf8Var3 = this.C1;
                    if (i6 > 0) {
                        pf8Var3.W1(fbb.a1(false, wi6.a0(null, null, 2131751960, wi6.E((int) starsPrice, ',')), this.C1.g7), z);
                        gp2 gp2Var = this.C1.g7[0];
                        if (gp2Var != null) {
                            gp2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    pf8Var3.W1(wi6.M0(2131751961, null), z);
                    return;
                }
                if (this.f1) {
                    i = 2131745840;
                } else {
                    i = 2131745845;
                }
                pf8Var2.W1(wi6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        rhb rhbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.W0;
        arrayList.clear();
        qob qobVar = this.k0;
        if (qobVar.N0) {
            if (!qobVar.S0) {
                arrayList.add(qobVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.a1;
            int i = 0;
            ArrayList arrayList3 = this.X0;
            if (arrayList2 != null && (rhbVar = qobVar.O0) != null) {
                if (rhbVar instanceof lhb) {
                    arrayList3.clear();
                    ArrayList E = pk7.u1(this.d2).Q1().E(this.c1);
                    String str = ((lhb) qobVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            xhb xhbVar = (xhb) E.get(i2);
                            hkb hkbVar = xhbVar.c;
                            if (hkbVar != null && !hkbVar.g && TextUtils.equals(hkbVar.K0, str)) {
                                arrayList3.add(xhbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.a1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    fc7 f = qobVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (qobVar.O0 != null) {
                while (i < qobVar.O0.i.size()) {
                    arrayList.add(((fc7) qobVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = qobVar.Q0;
                if (peerStories != null && qi3.n(peerStories.peer) == this.c1) {
                    x = qobVar.Q0;
                    this.V0 = x;
                } else {
                    x = this.t1.x(this.c1);
                    this.V0 = x;
                    if (x == null) {
                        x = this.t1.y(this.c1);
                        this.V0 = x;
                    }
                }
                this.e2 = 0;
                if (x != null) {
                    this.e2 = x.stories.size();
                    arrayList.addAll(this.V0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.t1.E(this.c1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.b1 = getStoriesCount();
    }

    public final boolean c0() {
        if (this.T2) {
            if (this.S2.getReactionsWindow() != null) {
                int i = this.Z1;
                hf9 hf9Var = this.S2;
                if (i > 0) {
                    bm.x1(hf9Var.getReactionsWindow().c);
                    return true;
                }
                hf9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        ag8 ag8Var = this.K0;
        if (ag8Var != null) {
            in5 in5Var = ag8Var.c;
            if (in5Var != null) {
                in5Var.f(true);
                ag8Var.c = null;
            }
            ag8Var.b = null;
            ag8Var.invalidate();
            ag8Var.b(false);
        }
        gg8 gg8Var = this.l0;
        if (gg8Var.W.w()) {
            gg8Var.W.e(false);
            return true;
        }
        in5 in5Var2 = this.g0;
        if (in5Var2 != null) {
            in5Var2.f(true);
        }
        in5 in5Var3 = this.h0;
        if (in5Var3 != null) {
            in5Var3.f(true);
        }
        jn5 jn5Var = this.x2;
        if (jn5Var != null) {
            jn5Var.a();
        }
        qg8 qg8Var = this.U0;
        if (qg8Var != null && qg8Var.a) {
            qg8Var.a();
            return true;
        }
        pf8 pf8Var = this.C1;
        if (pf8Var != null && pf8Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
            boolean z = this.C1.d1;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = wi6.M0(2131751351, null);
                deVar.U = wi6.M0(2131751352, null);
            } else {
                deVar.S = wi6.M0(2131751348, null);
                deVar.U = wi6.M0(2131751349, null);
            }
            alertDialog$Builder.j(wi6.M0(2131751350, null), new af8(this, (byte) 1));
            alertDialog$Builder.g(wi6.M0(2131751727, null), null);
            ((hob) this.r1).h(deVar);
            return true;
        }
        hf9 hf9Var2 = this.G1;
        if (hf9Var2 != null && hf9Var2.getReactionsWindow() != null && !this.G1.getReactionsWindow().r) {
            this.G1.getReactionsWindow().d();
            return true;
        }
        pf8 pf8Var2 = this.C1;
        if (pf8Var2 != null && pf8Var2.U0()) {
            int i2 = this.Z1;
            pf8 pf8Var3 = this.C1;
            if (i2 > 0) {
                bm.x1(pf8Var3.getEmojiView());
                return true;
            }
            pf8Var3.O0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= bm.M(20.0f)) {
            pf8 pf8Var4 = this.C1;
            if (pf8Var4 != null) {
                long j = this.c1;
                TL_stories.StoryItem storyItem = this.p1.a;
                Editable editText = pf8Var4.getEditText();
                this.k0.getClass();
                qob.N(j, storyItem, editText);
            }
            bm.x1(this.C1);
            return true;
        } else if (gg8Var.getVisibility() != 0 || gg8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            gg8Var.D();
            this.H2 = false;
            this.D0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        m02 m02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        ug8 ug8Var = this.p1;
        TL_stories.StoryItem storyItem = ug8Var.a;
        if (storyItem == null) {
            storyItem = ug8Var.c;
        }
        boolean z5 = this.e1;
        if (z5 || this.d1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                qob qobVar = this.k0;
                xf8 xf8Var = this.e0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    io ioVar = this.s0;
                    if (ioVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.w0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ioVar.t(num, z4, true);
                        this.w0 = true;
                    } else {
                        this.w0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        io ioVar2 = this.r0;
                        String num2 = Integer.toString(i3);
                        if (z && this.v0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ioVar2.t(num2, z3, true);
                        this.v0 = true;
                        z2 = true;
                    } else {
                        this.v0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        gn gnVar = this.t0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        gnVar.f(true, f2);
                        gn gnVar2 = this.u0;
                        if (gnVar2 != null) {
                            if (this.w0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            gnVar2.f(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
                    if ((!this.f1 || (!bf2.q(M03) && !bf2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.b2;
                        if (qobVar.O0 == null) {
                            M02 = wi6.M0(2131747720, null);
                        } else {
                            M02 = wi6.M0(2131747719, null);
                        }
                        textView.setText(M02);
                        this.b2.setTranslationX(bm.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new gp2(2131231191, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) bm.p0(storyItem.views.views_count, 0));
                        this.b2.setText(spannableStringBuilder);
                    } else {
                        this.b2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = xf8Var.getLayoutParams();
                    float M = bm.M(40.0f);
                    if (this.v0) {
                        f = this.r0.d + bm.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin = bm.M(40.0f) + xf8Var.getLayoutParams().width;
                    xf8 xf8Var2 = this.q0;
                    if (xf8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = xf8Var2.getLayoutParams();
                        float M2 = bm.M(40.0f);
                        if (this.w0) {
                            f4 = this.s0.d + bm.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin += xf8Var2.getLayoutParams().width;
                        xf8Var2.requestLayout();
                    }
                    this.x1.requestLayout();
                    xf8Var.requestLayout();
                    this.c2.setVisibility(8);
                    this.g2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = ug8Var.a;
                    ag8 ag8Var = this.K0;
                    if (storyItem2 == null) {
                        ag8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < ag8Var.getChildCount(); i4++) {
                        if (ag8Var.getChildAt(i4) instanceof fmb) {
                            ((fmb) ag8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject d2 = pk7.u1(this.d2).d2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (d2 != null) {
                                this.c2.b(i7, this.d2, d2);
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
                        m02Var = this.c2;
                        if (i8 >= i) {
                            break;
                        }
                        m02Var.b(i8, this.d2, null);
                        i8++;
                    }
                    m02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        gp2 gp2Var = new gp2(2131231993, 0);
                        gp2Var.y = -53704;
                        gp2Var.n = bm.M(0.2f);
                        spannableStringBuilder2.setSpan(gp2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        gp2 gp2Var2 = new gp2(2131231984, 0);
                        gp2Var2.y = -14161823;
                        gp2Var2.n = bm.M(0.2f);
                        spannableStringBuilder2.setSpan(gp2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.b2.setText(spannableStringBuilder2);
                    m02 m02Var2 = this.c2;
                    if (i7 == 0) {
                        m02Var2.setVisibility(8);
                        this.b2.setTranslationX(bm.M(16.0f));
                    } else {
                        m02Var2.setVisibility(0);
                        this.b2.setTranslationX(bm.M(10.0f) + xr1.l(i7, 1, bm.M(20.0f), bm.M(24.0f) + bm.M(13.0f)));
                    }
                    this.g2.setVisibility(0);
                } else {
                    TextView textView2 = this.b2;
                    if (qobVar.O0 == null) {
                        M0 = wi6.M0(2131747720, null);
                    } else {
                        M0 = wi6.M0(2131747719, null);
                    }
                    textView2.setText(M0);
                    this.b2.setTranslationX(bm.M(16.0f));
                    this.c2.setVisibility(8);
                    this.g2.setVisibility(8);
                }
                xf8Var.getLayoutParams().width = bm.M(40.0f);
                this.p0.requestLayout();
                return;
            }
            this.b2.setText("");
            this.g2.setVisibility(8);
            this.c2.setVisibility(8);
        }
    }

    public final void d0() {
        if (this.j2 == null) {
            l51 l51Var = new l51(this, getContext(), this.c0);
            this.j2 = l51Var;
            l51Var.d3 = new tf8(this);
            l51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            l51 l51Var2 = this.j2;
            l51Var2.X0 = true;
            l51Var2.v0();
            l51 l51Var3 = this.j2;
            l51Var3.Y0 = new uf8(this);
            l51Var3.i0().setText(this.C1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        pf8 pf8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        xf8 xf8Var;
        ImageView imageView;
        gg8 gg8Var;
        xf8 xf8Var2;
        boolean z2;
        float f11;
        hf9 hf9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((hob) this.r1).d.W;
        if (this.m2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        gn gnVar = this.p2;
        gnVar.f(false, f);
        int i4 = this.U1;
        if (i4 != 0 && this.V1) {
            f2 = u7f.a(this.i2 / i4, 0.0f, 1.0f);
        } else if (this.W1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        gn gnVar2 = this.x3;
        float f16 = gnVar2.c;
        gn gnVar3 = this.y3;
        float f17 = gnVar3.c;
        gn gnVar4 = this.z3;
        float f18 = gnVar4.c;
        if (this.h2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        gnVar2.f(false, f3);
        if (!this.J2) {
            pf8 pf8Var2 = this.C1;
            if (pf8Var2 != null && !TextUtils.isEmpty(pf8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            gnVar3.f(false, f14);
        }
        pf8 pf8Var3 = this.C1;
        if (pf8Var3 != null && pf8Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        gnVar4.f(false, f4);
        final pf8 pf8Var4 = this.C1;
        if (pf8Var4 != null) {
            vg8 vg8Var = pf8Var4.a8;
            f5 = 1.0f;
            int backgroundTop = pf8Var4.getBackgroundTop();
            int i5 = pf8Var4.X7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (pf8Var4.I2 + i5) - backgroundTop;
                pf8Var4.setAnimatedTop(i6);
                vg8Var.w2 = true;
                ValueAnimator valueAnimator = vg8Var.F1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    vg8Var.F1.cancel();
                }
                View view = pf8Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    pf8Var4.v2.setTranslationY(((1.0f - pf8Var4.getTopViewEnterProgress()) * pf8Var4.v2.getLayoutParams().height) + pf8Var4.I2);
                }
                vg8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                vg8Var.F1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        pf8 pf8Var5 = pf8Var4;
                        switch (b) {
                            case 0:
                                pf8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                vg8 vg8Var2 = pf8Var5.a8;
                                vg8Var2.w2 = true;
                                vg8Var2.invalidate();
                                pf8Var5.invalidate();
                                return;
                            default:
                                pf8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                vg8Var.F1.addListener(new t58(pf8Var4, (byte) 6));
                vg8Var.F1.setDuration(250L);
                vg8Var.F1.setInterpolator(bd2.V);
                vg8Var.F1.start();
                pf8Var4.X7 = 0;
            }
            if (pf8Var4.c4) {
                float scrollY = (pf8Var4.Z7 - pf8Var4.F0.getScrollY()) + (pf8Var4.Y7 - pf8Var4.F0.getMeasuredHeight());
                ty1 ty1Var = pf8Var4.F0;
                ty1Var.setOffsetY(ty1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(pf8Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        pf8 pf8Var5 = pf8Var4;
                        switch (b) {
                            case 0:
                                pf8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                vg8 vg8Var2 = pf8Var5.a8;
                                vg8Var2.w2 = true;
                                vg8Var2.invalidate();
                                pf8Var5.invalidate();
                                return;
                            default:
                                pf8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = pf8Var4.W7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                pf8Var4.W7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(bd2.V);
                ofFloat2.start();
                pf8Var4.c4 = false;
                vg8Var.d1();
            }
            pf8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        pf8 pf8Var5 = this.C1;
        if (pf8Var5 != null && pf8Var5.U0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.Y1;
        Paint paint = this.O1;
        if (z3) {
            paint.setColor(fp2.f(this.R1, -14933463, p0c.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.E3) * ho4.f(f19, this.S1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(fp2.p(-16777216, (int) ((f5 - this.E3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.w2;
        qob qobVar = this.k0;
        if (z4 || this.A3 != qobVar.e0 || gnVar.c != this.r2 || this.T1 != this.i2 || f2 != this.R1 || f15 != this.S1 || f16 != gnVar2.c || z || f18 != gnVar4.c || f17 != gnVar3.c) {
            this.w2 = false;
            this.T1 = this.i2;
            int i7 = (gnVar.c > this.r2 ? 1 : (gnVar.c == this.r2 ? 0 : -1));
            cg8 cg8Var = this.D0;
            if (i7 != 0) {
                cg8Var.invalidate();
            }
            if (f15 != 0.0f) {
                cg8Var.setLayerType(2, null);
            } else {
                cg8Var.setLayerType(0, null);
            }
            this.r2 = gnVar.c;
            this.S1 = f15;
            this.R1 = f2;
            this.A3 = qobVar.e0;
            float height = this.i2 - (getHeight() - cg8Var.getBottom());
            if (this.C1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = pf8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.P1 - (getHeight() - cg8Var.getBottom());
            pf8 pf8Var6 = this.C1;
            if (pf8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = pf8Var6.getHeightWithTopView();
                if (this.W1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            pf8 pf8Var7 = this.C1;
            if (pf8Var7 != null) {
                if (this.E1 != null) {
                    ImageView suggestButton = pf8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.E1.p(1.0f, -(bm.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.E1.setTranslationY(-((getHeight() - this.C1.getY()) + bm.M(6.0f)));
                }
                zw3 editField = this.C1.getEditField();
                bja senderSelectView = this.C1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float V1 = bm.V1(0.88f, 1.0f, f2);
                    editField.setScaleX(V1);
                    editField.setScaleY(V1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float V12 = bm.V1(0.8f, f13, f2);
                    senderSelectView.setScaleX(V12);
                    senderSelectView.setScaleY(V12);
                    senderSelectView.setTranslationY(bm.Y1(f2, -bm.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.Y1) {
                M = 0.0f;
            } else {
                M = bm.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.Y1 && !this.W1) {
                i = bm.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (bm.M(f8) * f2) + max3;
            kf8 kf8Var = this.m0;
            cv cvVar = kf8Var.c;
            kf8Var.L = M2;
            if (Math.abs(kf8Var.M - max4) > 0.1f) {
                kf8Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                cvVar.setPadding(bm.M(8.0f), Math.max(0, ((int) max4) - cvVar.getTop()) + bm.M(7.5f), bm.M(8.0f), bm.M(7.5f));
                if (!cvVar.canScrollVertically(1)) {
                    kf8Var.d.g1(0, bm.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            kf8Var.setTranslationY(-kf8Var.L);
            kf8Var.invalidate();
            fh6 fh6Var = qobVar.E0;
            if (fh6Var != null) {
                fh6Var.setKeyboardOffset(max);
            }
            hf9 hf9Var2 = this.G1;
            ug8 ug8Var = this.p1;
            if (hf9Var2 != null) {
                if (this.R1 > 0.0f && (ug8Var == null || !ug8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                hf9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                xf8Var = this.q0;
                imageView = this.o0;
                gg8Var = this.l0;
                xf8Var2 = this.e0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.x1 && childAt.getTag(2131296593) == null && childAt != gg8Var.W.m(getContext())) {
                    pf8 pf8Var8 = this.C1;
                    if (pf8Var8 != null && childAt == pf8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.C1.getEmojiView().getMeasuredHeight() - this.i2);
                    } else if (childAt instanceof jn5) {
                        jn5 jn5Var = (jn5) childAt;
                        View view2 = jn5Var.c;
                        if (view2 != null) {
                            jn5Var.d(view2);
                        }
                    } else if (childAt != this.k2 && childAt != cg8Var && childAt != imageView && childAt != this.p0 && childAt != xf8Var && childAt != this.x2 && childAt != this.E1 && childAt != xf8Var2 && ((hf9Var = this.S2) == null || hf9Var.getReactionsWindow() == null || childAt != this.S2.getReactionsWindow().c)) {
                        float f20 = this.R1;
                        f20 = (childAt == this.y1 || childAt == this.A1 || childAt == this.B1 || childAt == this.z1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.l2) * f21) - (bm.M(7.0f) * f20)) - this.i2) - (bm.M(f10) * f21)) - (bm.M(20.0f) * qobVar.e0);
                        if (childAt == this.y1 || childAt == this.A1 || childAt == this.B1 || childAt == this.z1) {
                            M3 += this.i2;
                        }
                        if (this.Y1) {
                            f12 = (1.0f - this.S1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.C2) {
                            M3 = qobVar.e0 * (-bm.M(20.0f));
                        }
                        if (childAt == this.E2) {
                            M3 -= this.C1.getMeasuredHeight() - this.C1.getAnimatedTop();
                            f12 = this.R1;
                            childAt.invalidate();
                        }
                        if (childAt == this.D1) {
                            M3 -= this.C1.getMeasuredHeight() - this.C1.getAnimatedTop();
                            f12 *= this.R1;
                        }
                        if (childAt == this.G1) {
                            float f22 = (1.0f - gnVar3.c) * (1.0f - f18) * (1.0f - gnVar2.c) * this.R1;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.G1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            pf8 pf8Var9 = this.C1;
                            if (pf8Var9 == null || childAt != pf8Var9.D2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.x1) {
                    if (this.Y1) {
                        childAt.setAlpha((1.0f - this.E3) * (1.0f - this.S1) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.E3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.E3) * f26);
            xf8Var2.setAlpha((1.0f - this.E3) * f26);
            if (xf8Var != null) {
                xf8Var.setAlpha((1.0f - this.E3) * f26);
            }
            for (int i9 = 0; i9 < cg8Var.getChildCount(); i9++) {
                View childAt2 = cg8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.n0) {
                    sg8 sg8Var = this.P0;
                    b6 b6Var = this.W;
                    if (childAt2 != sg8Var && childAt2 != this.U && childAt2 != this.V && childAt2 != b6Var && childAt2 != this.x1 && childAt2 != gg8Var && childAt2 != this.d0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.F2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.E3;
                        if (childAt2 == gg8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.C1 != null) {
                float M4 = bm.M(40.0f);
                if (!ug8Var.f) {
                    if (this.t2) {
                        M4 += bm.M(46.0f);
                    }
                    if (this.u2 && this.e1) {
                        M4 += bm.M(46.0f);
                    }
                    if (xf8Var2.getVisibility() == 0) {
                        M4 = (M4 - bm.M(40.0f)) + xf8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = bm.M(46.0f);
                    M4 = bm.M(46.0f);
                    kr7 kr7Var = this.B1;
                    if (kr7Var != null && kr7Var.getVisibility() == 0) {
                        M4 += bm.M(46.0f);
                    }
                    f25 = M5;
                }
                pf8 pf8Var10 = this.C1;
                float f28 = -bm.M(10.0f);
                float f29 = -(bm.M(10.0f) + M4 + f25);
                float f30 = this.R1;
                if ((this.t2 || this.f1) && !ug8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pf8Var10.S1(f28, f29, f30, z2);
                if (this.C1.getEmojiView() != null) {
                    this.C1.getEmojiView().setAlpha(this.R1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        eh6 eh6Var;
        boolean z;
        int i3 = xw7.D5;
        long j = 0;
        qob qobVar = this.k0;
        boolean z2 = false;
        if (i != i3 && (i != xw7.F5 || qobVar.O0 != objArr[0])) {
            if (i == xw7.s3) {
                W0(false);
                return;
            } else if (i == xw7.q4) {
                this.l0.b0.invalidate();
                return;
            } else if (i == xw7.L5) {
                b0(true);
                return;
            } else if (i == xw7.e3) {
                uy n = pk7.u1(this.d2).Q1().n();
                if (n != null && n.a(this.d2, 1) && this.r1 != null) {
                    vv0 vv0Var = new vv0(this, (byte) 9);
                    Context X = bm.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.L1;
                    }
                    ((hob) this.r1).h(new qb6(n.b(), this.d2, null, X, vv0Var));
                    return;
                }
                return;
            } else if (i == xw7.o3) {
                TL_account.RequirementToContact Q2 = pk7.u1(this.d2).Q2(this.c1);
                if (this.c1 >= 0 && !znc.h(this.d2).p() && (Q2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.g1 != z || this.i1 != qi3.j(Q2)) {
                    this.g1 = z;
                    this.i1 = qi3.j(Q2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == xw7.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.c1 == (-((TLRPC.ChatFull) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == xw7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (qobVar != null && (eh6Var = qobVar.B0) != null && eh6Var.j() == longValue) {
                    W0(false);
                    pf8 pf8Var = this.C1;
                    if (pf8Var != null) {
                        pf8Var.Q(true);
                        this.C1.G2(true);
                        b0(true);
                    }
                    kf8 kf8Var = this.m0;
                    if (kf8Var != null) {
                        eh6 eh6Var2 = kf8Var.Q;
                        if (eh6Var2 != null) {
                            j = eh6Var2.m();
                        }
                        if (kf8Var.I != j) {
                            kf8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == xw7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        rg8 rg8Var = this.r1;
        if (rg8Var == null || !((hob) rg8Var).d.H0) {
            if (this.l1) {
                b1();
                if (this.b1 == 0) {
                    if (!this.f2) {
                        this.f2 = true;
                        ((hob) this.r1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.k1;
                ArrayList arrayList = this.W0;
                int size = arrayList.size();
                ArrayList arrayList2 = this.X0;
                if (i4 >= arrayList2.size() + size) {
                    this.k1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                W0(false);
                if (this.d1 || this.e1) {
                    c1(true);
                }
            }
            TL_stories.PeerStories peerStories = qobVar.Q0;
            if (peerStories != null) {
                this.t1.U(peerStories, true);
            } else {
                long j2 = this.c1;
                if (j2 != 0) {
                    yhb yhbVar = this.t1;
                    TL_stories.PeerStories x = yhbVar.x(j2);
                    if (x == null) {
                        x = yhbVar.y(j2);
                        z2 = true;
                    }
                    yhbVar.U(x, z2);
                }
            }
            c8 c8Var = this.T0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.t1.L(this.c1) && this.p1.e && !hqa.b()) {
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
        sx1 sx1Var;
        Canvas canvas2;
        io ioVar;
        io ioVar2;
        d1();
        if (this.e1 && (ioVar2 = this.r0) != null) {
            ioVar2.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        if (this.e1 && (ioVar = this.s0) != null) {
            ioVar.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.V2;
        LinearLayout linearLayout = this.p0;
        xf8 xf8Var = this.e0;
        if (z) {
            float measuredWidth = (xf8Var.getMeasuredWidth() / 2.0f) + xf8Var.getX() + linearLayout.getX();
            float measuredHeight = (xf8Var.getMeasuredHeight() / 2.0f) + xf8Var.getY() + linearLayout.getY();
            int M = bm.M(24.0f);
            float f = M / 2.0f;
            float V1 = bm.V1(this.X2, measuredWidth - f, a73.g.getInterpolation(this.W2));
            float V12 = bm.V1(this.Y2, measuredHeight - f, this.W2);
            int Y1 = bm.Y1(this.W2, this.Z2, M);
            if (this.Q2) {
                qm qmVar = this.P2;
                if (qmVar != null) {
                    float f2 = Y1;
                    qmVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
                    this.P2.draw(canvas);
                }
            } else {
                float f3 = Y1;
                ImageReceiver imageReceiver = this.O2;
                imageReceiver.g0(V1, V12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.R2) {
            float measuredWidth2 = (xf8Var.getMeasuredWidth() / 2.0f) + xf8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (xf8Var.getMeasuredHeight() / 2.0f) + xf8Var.getY() + linearLayout.getY();
            int M2 = bm.M(120.0f);
            if (!this.Q2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.M2;
                imageReceiver2.g0(f6, f7, f4, f4);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.R2 = false;
                }
            } else {
                sm smVar = this.N2;
                if (smVar != null) {
                    float f8 = M2 / 2.0f;
                    smVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.N2.b(canvas);
                    if (this.N2.c()) {
                        this.N2.d(this);
                        this.N2 = null;
                        this.R2 = false;
                    }
                } else {
                    this.R2 = false;
                }
            }
        }
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            sx1 sx1Var2 = pf8Var.n2;
            sx1 sx1Var3 = pf8Var.o2;
            if (pf8Var.getAlpha() != 0.0f && (sx1Var = pf8Var.f1) != null && sx1Var.getParent() != null && pf8Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(pf8Var.f1.getX() + sx1Var2.getX() + sx1Var3.getX() + pf8Var.getX(), pf8Var.f1.getY() + sx1Var2.getY() + sx1Var3.getY() + pf8Var.getY());
                if (pf8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, pf8Var.getMeasuredWidth(), pf8Var.getMeasuredHeight(), (int) (pf8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                pf8Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hf9 hf9Var;
        hf9 hf9Var2;
        y55 y55Var;
        float M;
        float f;
        if (view == this.E2) {
            canvas.save();
            canvas.clipRect(0.0f, this.E2.getY(), getMeasuredWidth(), this.E2.getY() + this.E2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        pf8 pf8Var = this.C1;
        Paint paint = this.O1;
        xf8 xf8Var = this.e0;
        tg8 tg8Var = this.Y0;
        if (view == pf8Var) {
            float f2 = this.R1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            ug8 ug8Var = this.p1;
            if (i > 0 && !ug8Var.f) {
                tg8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), tg8Var.l);
            }
            RectF rectF = tg8Var.h;
            RectF rectF2 = tg8Var.i;
            RectF rectF3 = tg8Var.j;
            rectF.set(this.C1.getX(), this.C1.getY() + this.C1.getAnimatedTop() + bm.M(1.33f), this.C1.getX() + this.C1.getMeasuredWidth(), this.C1.getY() + this.C1.getMeasuredHeight());
            float M2 = bm.M(40.0f);
            if (!ug8Var.f) {
                if (this.t2) {
                    M2 += bm.M(46.0f);
                }
                if (this.u2 && this.e1) {
                    M2 += bm.M(46.0f);
                }
                if (xf8Var != null && xf8Var.getVisibility() == 0) {
                    M2 = (M2 - bm.M(40.0f)) + xf8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = bm.M(46.0f);
                M2 = bm.M(46.0f);
                kr7 kr7Var = this.B1;
                if (kr7Var != null && kr7Var.getVisibility() == 0) {
                    M2 += bm.M(46.0f);
                }
            }
            rectF2.set(bm.M(10.0f) + M, ((this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f)) - bm.M(38.0f), (getMeasuredWidth() - bm.M(10.0f)) - M2, (this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f));
            this.C1.setTranslationX((1.0f - this.R1) * M);
            if (this.C1.getMeasuredHeight() > bm.M(50.0f)) {
                f = ((1.0f - this.R1) * (this.C1.getMeasuredHeight() - bm.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.C1.getEditField().setTranslationY(ho4.z(1.0f, this.R1, -bm.M(2.0f), f));
            float M3 = bm.M(50.0f) / 2.0f;
            bm.Z1(this.R1, rectF2, tg8Var.h, rectF3);
            qm0 qm0Var = this.M1;
            if (qm0Var != null) {
                qm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                qm0Var.s(M3);
                qm0Var.setAlpha((int) ((1.0f - this.E3) * (1.0f - this.S1) * 255.0f * getHideInterfaceAlpha()));
                qm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.R1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (pf8Var != null && pf8Var.V0(view)) {
            float M4 = bm.M(30.0f);
            RectF rectF4 = tg8Var.k;
            RectF rectF5 = tg8Var.k;
            rectF4.set(0.0f, view.getY() + bm.M(1.0f), getWidth(), bm.M(20.0f) + getHeight());
            this.B3.rewind();
            this.B3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.B3);
            qm0 qm0Var2 = this.N1;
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
            if (view == this.G1 && this.C1 != null) {
                view.setTranslationY(((this.C1.getY() + this.C1.getAnimatedTop()) + (-hf9Var.getMeasuredHeight())) - bm.M(18.0f));
            } else {
                if (view == this.S2) {
                    view.setTranslationY((this.p0.getY() + (xf8Var.getY() + (-(hf9Var2.getMeasuredHeight() - this.S2.getPaddingBottom())))) - bm.M(18.0f));
                } else {
                    cg8 cg8Var = this.D0;
                    if (view == cg8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (y55Var = this.h3) != null && !y55Var.r) {
                        RecordingCanvas j2 = y55Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(fp2.f(0.2f, -16777216, -1));
                        j2.translate(cg8Var.getX(), cg8Var.getY());
                        view.draw(j2);
                        y55Var.k();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.y1 == null && getContext() != null) {
            mp2 mp2Var = new mp2(getContext(), this.i3);
            this.y1 = mp2Var;
            mp2Var.setOnClickListener(new df8(this, (byte) 5));
            addView(this.y1, o6f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        n83 n83Var = this.c0;
        pf8 pf8Var = new pf8(this, bm.X(getContext()), this, new uv0(n83Var, (byte) 4));
        this.C1 = pf8Var;
        zw3 editField = pf8Var.getEditField();
        editField.getClass();
        rw3 rw3Var = new rw3(editField, (byte) 0);
        editField.u0 = rw3Var;
        rw3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        rw3 rw3Var2 = new rw3(editField, (byte) 1);
        editField.v0 = rw3Var2;
        rw3Var2.b = 5;
        rw3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.C1.getEditField().setScaleX(0.0f);
        this.C1.setOverrideKeyboardAnimation(true);
        this.C1.setClipChildren(false);
        this.C1.setDelegate(new qf8(this));
        setDelegate(this.C1);
        pf8 pf8Var2 = this.C1;
        pf8Var2.i6 = false;
        pf8Var2.j6 = true;
        if (this.p1.f) {
            pf8Var2.G1(false, false, false);
        } else {
            pf8Var2.G1(true, true, false);
        }
        this.C1.updateColors();
        pf8 pf8Var3 = this.C1;
        pf8Var3.k6 = true;
        addView(pf8Var3, o6f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.o3 != null) {
            this.C1.G2(false);
        }
        this.C1.v3 = this.a2;
        k40 k40Var = this.n2;
        ((ArrayList) k40Var.g).add(this.D0);
        ((ArrayList) k40Var.g).add(this);
        if (this.B0) {
            this.C1.j1();
        }
        b0(false);
        if (u0()) {
            this.C1.setVisibility(8);
        }
        v02 v02Var = new v02(getContext(), n83Var, this.i3, this.g3);
        this.D1 = v02Var;
        v02Var.setOnClickListener(new af8(this, (byte) 2));
        addView(this.D1, o6f.e(57, 300, 85));
        this.D1.setVisibility(8);
        this.C1.setSideButtonsForAttach(this.D1);
        this.j0 = getChildCount();
    }

    public final void g0() {
        if (this.K1 != null) {
            return;
        }
        ikb ikbVar = new ikb(getContext(), this.c0);
        this.K1 = ikbVar;
        ikbVar.setOnClickListener(new df8(this, (byte) 7));
        this.K1.setAlpha(0.0f);
        this.K1.setVisibility(8);
        addView(this.K1, o6f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.a1;
    }

    public long getCurrentPeer() {
        return this.c1;
    }

    public int getListPosition() {
        return this.m1;
    }

    public Bitmap getPlayingBitmap() {
        cg8 cg8Var = this.D0;
        Bitmap createBitmap = Bitmap.createBitmap(cg8Var.getWidth(), cg8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.k1;
    }

    public yhb getStoriesController() {
        return pk7.u1(this.d2).Q1();
    }

    public int getStoriesCount() {
        return Math.max(this.e2, this.W0.size()) + this.X0.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.W0;
    }

    public final void h0() {
        boolean z;
        if (this.B1 == null && getContext() != null) {
            kr7 kr7Var = new kr7(getContext(), this.i3);
            this.B1 = kr7Var;
            kr7Var.setOnClickListener(new df8(this, (byte) 9));
            kr7 kr7Var2 = this.B1;
            eh6 eh6Var = eh6.N;
            boolean z2 = true;
            if (eh6Var != null && eh6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            kr7Var2.b(z, false);
            kr7 kr7Var3 = this.B1;
            eh6 eh6Var2 = eh6.N;
            if (eh6Var2 != null && !eh6Var2.G) {
                z2 = false;
            }
            kr7Var3.a(z2, false);
            addView(this.B1, o6f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.A1 == null && getContext() != null) {
            this.z1 = new f58(getContext(), this.d2);
            g58 g58Var = new g58(getContext(), this.z1, this.i3);
            this.A1 = g58Var;
            g58Var.setOnClickListener(new df8(this, (byte) 10));
            this.A1.setOnLongClickListener(new ff8(this, (byte) 1));
            addView(this.A1, o6f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.z1, o6f.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void j0() {
        int i;
        if (this.H1 != null) {
            return;
        }
        if (this.C1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.H1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231989);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.I1 = textView;
        textView.setTextColor(-8026747);
        this.I1.setTextSize(1, 16.0f);
        TextView textView2 = this.I1;
        if (this.f1) {
            i = 2131744143;
        } else {
            i = 2131743971;
        }
        textView2.setText(wi6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.J1 = textView3;
        textView3.setTextColor(-1);
        this.J1.setTextSize(1, 12.0f);
        TextView textView4 = this.J1;
        int M = bm.M(40.0f);
        textView4.setBackground(p0c.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.J1.setGravity(17);
        cdf.a(this.J1);
        this.J1.setText(wi6.M0(2131743970, null));
        this.J1.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        this.H1.addView(imageView, o6f.t(22, 22, 16, 12, 1, 4, 0));
        this.H1.addView(this.I1, o6f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.H1.addView(this.J1, o6f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.C1.addView(this.H1, o6f.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.C2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.C2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.C2.setTextColor(fp2.f(0.5f, -16777216, -1));
        this.C2.setGravity(19);
        this.C2.setText(wi6.M0(2131743969, null));
        addView(this.C2, o6f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.x1 != null) {
            return;
        }
        xf8 xf8Var = new xf8(this, getContext(), (byte) 0);
        this.x1 = xf8Var;
        xf8Var.setClickable(true);
        addView(this.x1, o6f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        k91 k91Var = new k91(this, getContext());
        this.g2 = k91Var;
        k91Var.setOnClickListener(new df8(this, (byte) 8));
        this.x1.addView(this.g2, o6f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        m02 m02Var = new m02((byte) 1, getContext(), false);
        this.c2 = m02Var;
        m02Var.setAvatarsTextSize(bm.M(18.0f));
        this.x1.addView(this.c2, o6f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextSize(1, 14.0f);
        this.b2.setTextColor(-1);
        this.x1.addView(this.b2, o6f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.Y0.s);
        k91 k91Var2 = this.g2;
        int M = bm.M(15.0f);
        int p = fp2.p(-1, 120);
        k91Var2.setBackground(p0c.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(p0c.L(fp2.p(-1, 120), -bm.M(2.0f), -bm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.p1.f) {
            boolean p = znc.h(this.d2).p();
            n83 n83Var = this.c0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232407, wi6.M0(2131744368, null), false, n83Var).setOnClickListener(new df8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232183);
            drawable.setColorFilter(new PorterDuffColorFilter(fp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            lf8 lf8Var = new lf8(getContext().getDrawable(2131232395), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232407, wi6.M0(2131744368, null), false, n83Var);
            c.setOnClickListener(new df8(this, (byte) 13));
            c.setIcon(lf8Var);
        }
    }

    public final void n0() {
        if (this.B2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131743931, null));
        int i = p0c.A6;
        n83 n83Var = this.c0;
        r1c.X(textView, i, n83Var);
        TextView textView2 = new TextView(getContext());
        cdf.a(textView2);
        textView2.setText(wi6.M0(2131754215, null));
        int i2 = p0c.Bi;
        r1c.X(textView2, i2, n83Var);
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 15.0f);
        int M = bm.M(8.0f);
        int i3 = p0c.xi;
        int u0 = p0c.u0(i3, n83Var);
        int p = fp2.p(p0c.u0(i2, n83Var), 30);
        tx9 h0 = p0c.h0(M, M, M, M, u0, p, p);
        n1c M2 = r1c.M(i3);
        n1c g = r1c.g(i2, 30);
        textView2.setBackground(h0);
        r1c.j(textView2, h0, M2, g, n83Var);
        textView2.setOnClickListener(new df8(this, (byte) 6));
        linearLayout.addView(textView, o6f.o(-1, -2));
        linearLayout.addView(textView2, o6f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, o6f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.D0.addView(frameLayout);
        this.B2 = frameLayout;
    }

    public final void o0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        if (u0()) {
            i = 2131751520;
        } else {
            i = 2131751443;
        }
        String M0 = wi6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (u0()) {
            i2 = 2131751521;
        } else {
            i2 = 2131751444;
        }
        deVar.U = wi6.M0(i2, null);
        alertDialog$Builder.j(wi6.M0(2131751554, null), new af8(this, (byte) 0));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new ze8((byte) 2));
        ((hob) this.r1).h(deVar);
        deVar.i();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0 = true;
        this.F0.H();
        this.H0.H();
        this.G0.H();
        this.M2.H();
        this.O2.H();
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            pf8Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i < arrayList.size()) {
                ((qe9) arrayList.get(i)).b(true);
                i++;
            } else {
                xw7.f(this.d2).b(this, xw7.V);
                xw7.f(this.d2).b(this, xw7.H2);
                xw7.f(this.d2).b(this, xw7.D5);
                xw7.f(this.d2).b(this, xw7.s3);
                xw7.f(this.d2).b(this, xw7.F5);
                xw7.f(this.d2).b(this, xw7.L5);
                xw7.f(this.d2).b(this, xw7.e3);
                xw7.f(this.d2).b(this, xw7.o3);
                xw7.f(this.d2).b(this, xw7.E);
                xw7.e().b(this, xw7.q4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0 = false;
        this.F0.J();
        this.H0.J();
        this.G0.J();
        this.M2.J();
        this.O2.J();
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            pf8Var.i1();
        }
        qm qmVar = this.P2;
        if (qmVar != null) {
            qmVar.o(this);
            this.P2 = null;
        }
        sm smVar = this.N2;
        if (smVar != null) {
            smVar.d(this);
            this.N2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i < arrayList.size()) {
                ((qe9) arrayList.get(i)).b(false);
                i++;
            } else {
                xw7.f(this.d2).n(this, xw7.V);
                xw7.f(this.d2).n(this, xw7.H2);
                xw7.f(this.d2).n(this, xw7.D5);
                xw7.f(this.d2).n(this, xw7.s3);
                xw7.f(this.d2).n(this, xw7.F5);
                xw7.f(this.d2).n(this, xw7.L5);
                xw7.f(this.d2).n(this, xw7.e3);
                xw7.f(this.d2).n(this, xw7.o3);
                xw7.f(this.d2).n(this, xw7.E);
                xw7.e().n(this, xw7.q4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.Y0.d.setBounds(0, 0, getMeasuredWidth(), bm.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.R1 = -1.0f;
        this.w2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        eh6 eh6Var;
        TLRPC.Peer l;
        long e = znc.h(this.d2).e();
        int i = (this.c1 > 0L ? 1 : (this.c1 == 0L ? 0 : -1));
        qob qobVar = this.k0;
        if (i < 0) {
            eh6 eh6Var2 = qobVar.B0;
            if (eh6Var2 != null && z) {
                TLRPC.Peer l2 = eh6Var2.l();
                TLRPC.Chat M0 = pk7.u1(this.d2).M0(Long.valueOf(-this.c1));
                if (qobVar.B0.o() || bf2.w(14, M0)) {
                    if (l2 == null || this.c1 == qi3.n(l2) || qi3.n(l2) == znc.h(this.d2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (qobVar != null && (eh6Var = qobVar.B0) != null && eh6Var.o()) {
            if (!z || (l = qobVar.B0.l()) == null || this.c1 == qi3.n(l) || qi3.n(l) == e || this.c1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        k40 k40Var = this.n2;
        if (((gy) k40Var.e) != null) {
            if (((SurfaceView) k40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    bm.A0((SurfaceView) k40Var.d, createBitmap);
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
        cg8 cg8Var = this.D0;
        canvas.scale(i / cg8Var.getMeasuredWidth(), i2 / cg8Var.getMeasuredHeight());
        this.F0.g(canvas);
        canvas.restore();
    }

    public final void r0(zlb zlbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        rg8 rg8Var = this.r1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        bmb bmbVar = new bmb(context, i, this.c0);
        bmbVar.N0(zlbVar);
        ks1 ks1Var = bmbVar.h1;
        if (ks1Var != null) {
            for (View view : ks1Var.getViewPages()) {
                if (view instanceof vlb) {
                    ((vlb) view).f(false);
                }
            }
        }
        bmbVar.H0(true);
        bmbVar.J1 = new if8(this, storyItem, (byte) 0);
        ((hob) rg8Var).h(bmbVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.d2 = i;
        this.t1 = pk7.u1(i).g0;
        this.L0.b = i;
        hf9 hf9Var = this.G1;
        if (hf9Var != null) {
            hf9Var.setCurrentAccount(i);
            this.G1.m(null, null, true);
        }
        hf9 hf9Var2 = this.S2;
        if (hf9Var2 != null) {
            hf9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(rg8 rg8Var) {
        this.r1 = rg8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.G2 != z) {
            this.G2 = z;
            if (z) {
                this.F0.i1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.l1) {
            this.m2 = z;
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
        if (this.C0 != z) {
            this.C0 = z;
            this.D0.invalidate();
            if (this.l1 && this.k0.a && Build.VERSION.SDK_INT < 33) {
                ke7 ke7Var = this.w3;
                if (z) {
                    bm.r(ke7Var);
                    bm.h3(ke7Var, 250L);
                    return;
                }
                bm.r(ke7Var);
                qob qobVar = ((hob) this.r1).d;
                qobVar.l1 = true;
                qobVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.s1 != z) {
            this.s1 = z;
            hm hmVar = this.F0;
            if (z) {
                hmVar.v0();
                hmVar.u0 = false;
            } else {
                hmVar.u0(false);
                hmVar.u0 = true;
            }
            this.y0 = 0L;
            this.D0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        cg8 cg8Var = this.D0;
        float x2 = view.getX() + cg8Var.getX() + x;
        float y = view.getY() + cg8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        rhb rhbVar;
        qob qobVar = this.k0;
        if (qobVar != null && (rhbVar = qobVar.O0) != null && rhbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        TLRPC.User Z1;
        if (u0() && (Z1 = pk7.u1(this.d2).Z1(Long.valueOf(this.k0.O0.d))) != null && Z1.bot && Z1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.E3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-bm.M(8.0f)) * this.E3;
        sg8 sg8Var = this.P0;
        sg8Var.setTranslationY(f2);
        sg8Var.setAlpha(1.0f - this.E3);
        float f3 = (-bm.M(8.0f)) * this.E3;
        ImageView imageView = this.U;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.E3);
        float f4 = (-bm.M(8.0f)) * this.E3;
        ImageView imageView2 = this.V;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.E3);
        float f5 = (-bm.M(8.0f)) * this.E3;
        b6 b6Var = this.W;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.E3) * this.F2);
        xf8 xf8Var = this.x1;
        if (xf8Var != null) {
            xf8Var.setTranslationY(bm.M(8.0f) * this.E3);
            this.x1.setAlpha(1.0f - this.E3);
        }
        cmb cmbVar = this.d0;
        if (cmbVar != null) {
            cmbVar.setTranslationY((-bm.M(8.0f)) * this.E3);
            cmbVar.setAlpha(1.0f - this.E3);
        }
        this.l0.setAlpha(1.0f - this.E3);
        rg8 rg8Var = this.r1;
        if (rg8Var == null) {
            f = 0.0f;
        } else {
            f = ((hob) rg8Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        xf8 xf8Var2 = this.e0;
        if (xf8Var2 != null) {
            xf8Var2.setAlpha((1.0f - this.E3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.o0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.E3) * (1.0f - f) * hideInterfaceAlpha);
        }
        xf8 xf8Var3 = this.q0;
        if (xf8Var3 != null) {
            xf8Var3.setAlpha((1.0f - this.E3) * (1.0f - f) * hideInterfaceAlpha);
        }
        pf8 pf8Var = this.C1;
        if (pf8Var != null) {
            pf8Var.setAlpha(1.0f - this.E3);
            invalidate();
        }
        this.D0.invalidate();
    }

    public final void y0(vf9 vf9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        ug8 ug8Var = this.p1;
        TL_stories.StoryItem storyItem = ug8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && vf9Var == null) {
            V();
            this.t1.i0(this.c1, ug8Var.a, null);
        } else if (vf9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(this.d2).r.get("❤");
            if (tL_availableReaction != null) {
                this.Q2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = rf9.a();
                gu5 b = gu5.b(document);
                ImageReceiver imageReceiver = this.M2;
                imageReceiver.b0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.R2 = true;
                this.t1.i0(this.c1, ug8Var.a, vf9.c(tL_availableReaction));
            }
        } else {
            V();
            this.t1.i0(this.c1, ug8Var.a, vf9Var);
        }
        TL_stories.StoryItem storyItem2 = ug8Var.a;
        xf8 xf8Var = this.e0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.f0.setReaction(vf9.d(reaction));
            xf8Var.setContentDescription(wi6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.f0.setReaction(null);
            xf8Var.setContentDescription(wi6.M0(2131754846, null));
            z2 = false;
        }
        if (this.e1 && z) {
            TL_stories.StoryItem storyItem3 = ug8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = ug8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = ug8Var.a;
        yf9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        eh6 eh6Var;
        boolean z;
        if (this.o3 == null) {
            qob qobVar = this.k0;
            if (qobVar != null && (eh6Var = qobVar.B0) != null) {
                TLRPC.GroupCall groupCall = eh6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers N1 = pk7.u1(this.d2).N1(this.c1, true);
            this.o3 = N1;
            pf8 pf8Var = this.C1;
            if (pf8Var != null && N1 != null) {
                pf8Var.G2(true);
            }
        }
    }
}
