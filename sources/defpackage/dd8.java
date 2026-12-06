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
public abstract class dd8 extends kua implements ut7 {
    public static final int E3 = 0;
    public boolean A0;
    public mo7 A1;
    public FrameLayout A2;
    private final Path A3;
    public boolean B0;
    public wb8 B1;
    public zb B2;
    public boolean B3;
    public final kc8 C0;
    public b12 C1;
    public boolean C2;
    public ValueAnimator C3;
    public final FrameLayout D0;
    public uk5 D1;
    public yb8 D2;
    public float D3;
    public final am E0;
    public ValueAnimator E1;
    public float E2;
    public final ImageReceiver F0;
    public ib9 F1;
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
    public final hc8 J0;
    public vfb J1;
    public boolean J2;
    public final cy3 K0;
    public ViewPropertyAnimator K1;
    public boolean K2;
    public jaa L0;
    public final lm0 L1;
    public final ImageReceiver L2;
    public float M0;
    public final lm0 M1;
    public lm M2;
    public final uc0 N0;
    public final Paint N1;
    public final ImageReceiver N2;
    public final ad8 O0;
    public int O1;
    public jm O2;
    public final wfb P0;
    public ValueAnimator P1;
    public boolean P2;
    public ktf Q0;
    public float Q1;
    public boolean Q2;
    public int R0;
    public float R1;
    public ib9 R2;
    public c8 S0;
    public float S1;
    public boolean S2;
    public final ImageView T;
    public yc8 T0;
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
    public final g99 W;
    public final ArrayList W0;
    public boolean W1;
    public int W2;
    public final bd8 X0;
    public boolean X1;
    public int X2;
    public final du9 Y0;
    public int Y1;
    public int Y2;
    public ArrayList Z0;
    public final int Z1;
    public kb8 Z2;
    public final ImageView a0;
    public int a1;
    public TextView a2;
    public float a3;
    public final b83 b0;
    public long b1;
    public s02 b2;
    public boolean b3;
    public final phb c0;
    public boolean c1;
    public int c2;
    public f27 c3;
    public final ec8 d0;
    public boolean d1;
    public int d2;
    public c8 d3;
    public zdb e0;
    public boolean e1;
    public boolean e2;
    public c8 e3;
    public uk5 f0;
    public boolean f1;
    public e91 f2;
    public final nm0 f3;
    public uk5 g0;
    public boolean g1;
    public boolean g2;
    public final q35 g3;
    public uk5 h0;
    public long h1;
    public float h2;
    public final em0 h3;
    public int i0;
    public final float i1;
    public j51 i2;
    public TL_stories.TL_premium_boostsStatus i3;
    public final dkb j0;
    public int j1;
    public r j2;
    public di1 j3;
    public final oc8 k0;
    public boolean k1;
    public int k2;
    public long k3;
    public final rb8 l0;
    public int l1;
    public boolean l2;
    public long l3;
    public final View m0;
    public int m1;
    public final f40 m2;
    public boolean m3;
    public final ImageView n0;
    public int n1;
    public final io n2;
    public TLRPC.TL_channels_sendAsPeers n3;
    public final LinearLayout o0;
    public final cd8 o1;
    public final zm o2;
    public final kb8 o3;
    public final ec8 p0;
    public final wp p1;
    public final zm p2;
    public int p3;
    public zn q0;
    public zc8 q1;
    public float q2;
    public final kb8 q3;
    public zn r0;
    public boolean r1;
    public long r2;
    public final ArrayList r3;
    public zm s0;
    public vdb s1;
    public boolean s2;
    public final ArrayList s3;
    public zm t0;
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
    public final q97 v3;
    public long w0;
    public ec8 w1;
    public vk5 w2;
    public final zm w3;
    public long x0;
    public xo2 x1;
    public final xk8 x2;
    public final zm x3;
    public boolean y0;
    public n18 y1;
    public boolean y2;
    public final zm y3;
    public boolean z0;
    public o18 z1;
    public cc8 z2;
    public float z3;

    public dd8(Context context, final dkb dkbVar, bd8 bd8Var, b83 b83Var) {
        super(context, null);
        this.B0 = true;
        this.H0 = new ArrayList();
        this.R0 = -5;
        this.i1 = 1.0f;
        cd8 cd8Var = new cd8(this);
        this.o1 = cd8Var;
        this.Q1 = -1.0f;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.Z1 = ConnectionsManager.generateClassGuid();
        this.o2 = new zm(this);
        this.p2 = new zm(this);
        xk8 xk8Var = new xk8();
        this.x2 = xk8Var;
        this.E2 = 1.0f;
        this.o3 = new kb8(this, (byte) 0);
        this.q3 = new kb8(this, (byte) 1);
        this.r3 = new ArrayList();
        this.s3 = new ArrayList();
        this.v3 = new q97(this, (byte) 8);
        this.w3 = new zm(this);
        this.x3 = new zm(this);
        this.y3 = new zm(this);
        this.A3 = new Path();
        xk8Var.E = new kt4(this, (byte) 21);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.m2 = obj;
        this.n2 = new io((int[]) null);
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        am amVar = new am(this, (byte) 5);
        this.E0 = amVar;
        amVar.B0 = false;
        amVar.A1 = true;
        amVar.y = true;
        amVar.T(0);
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
        amVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.N0 = new uc0((nvb) null);
        this.j0 = dkbVar;
        this.X0 = bd8Var;
        this.p1 = bd8Var.g;
        this.s1 = qh7.s1(uic.t0).O1();
        bd8Var.l.setColor(-16777216);
        this.N1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.b0 = b83Var;
        setClipChildren(false);
        hc8 hc8Var = new hc8(this, context, this.C0, b83Var, dkbVar);
        this.J0 = hc8Var;
        em0 em0Var = new em0(b83Var, svb.Je, 0.8f);
        this.h3 = em0Var;
        n35 n35Var = new n35();
        n35Var.a(qo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && fma.e()) {
            q35 q35Var = new q35(n35Var);
            this.g3 = q35Var;
            q35Var.k(ul.M(8.0f));
            n35Var = q35Var;
        } else {
            this.g3 = null;
        }
        wqc wqcVar = new wqc(this);
        nm0 nm0Var = new nm0(n35Var, n35Var, n35Var);
        nm0Var.h = wqcVar;
        nm0Var.i = this;
        this.f3 = nm0Var;
        this.L1 = nm0Var.c(this, em0Var, false);
        lm0 c = nm0Var.c(this, em0Var, false);
        this.M1 = c;
        c.v(ul.M(32.0f));
        kc8 kc8Var = new kc8(this, context, bd8Var, dkbVar);
        this.C0 = kc8Var;
        kc8Var.setClipChildren(false);
        this.K0 = new cy3(this.c2, kc8Var);
        kc8Var.addView(hc8Var, n0f.c(-1.0f, -1));
        oc8 oc8Var = new oc8(this, getContext(), dkbVar.E, dkbVar, b83Var);
        this.k0 = oc8Var;
        oc8Var.b0.setOnClickListener(new lb8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.n0 = imageView;
        imageView.setImageDrawable(bd8Var.m);
        int M = ul.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new lb8(this, (byte) 2));
        imageView.setContentDescription(fg6.M0(2131745132, null));
        b7f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(bd8Var.n);
        imageView2.setPadding(M, M, M, M);
        ec8 ec8Var = new ec8(this, getContext(), (byte) 1);
        this.p0 = ec8Var;
        zn znVar = this.r0;
        if (znVar != null) {
            znVar.setCallback(ec8Var);
        }
        ec8Var.setWillNotDraw(false);
        ec8Var.setOnClickListener(new lb8(this, (byte) 3));
        ec8 ec8Var2 = new ec8(this, getContext(), (byte) 2);
        this.d0 = ec8Var2;
        zn znVar2 = this.q0;
        if (znVar2 != null) {
            znVar2.setCallback(ec8Var2);
        }
        ec8Var2.setWillNotDraw(false);
        ec8Var2.setOnClickListener(new lb8(this, (byte) 4));
        ec8Var2.setOnLongClickListener(new v0(this, dkbVar, (byte) 4));
        zdb zdbVar = new zdb(context, bd8Var);
        this.e0 = zdbVar;
        zdbVar.setPadding(M, M, M, M);
        ec8Var2.addView(this.e0, n0f.e(40, 40, 3));
        ec8Var.addView(imageView2, n0f.e(40, 40, 3));
        b7f.b(ec8Var2, 0.3f, 5.0f);
        b7f.b(ec8Var, 0.3f, 5.0f);
        amVar.A1 = true;
        amVar.p0(kc8Var);
        du9 du9Var = new du9(10);
        this.Y0 = du9Var;
        kc8Var.setOutlineProvider(du9Var);
        kc8Var.setClipToOutline(true);
        addView(kc8Var);
        ad8 ad8Var = new ad8(context, cd8Var);
        this.O0 = ad8Var;
        ad8Var.setOnClickListener(new View.OnClickListener(this) {
            public final dd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                dkb dkbVar2 = dkbVar;
                dd8 dd8Var = this.b;
                switch (b) {
                    case 0:
                        if (dd8Var.o1.h()) {
                            dkbVar2.T();
                            if (!dkb.D1) {
                                qh7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = dd8Var.V;
                            if (!dkb.D1) {
                                i = 2131748058;
                            } else {
                                i = 2131743446;
                            }
                            b6Var.setContentDescription(fg6.M0(i, null));
                            return;
                        }
                        dd8Var.R0(true);
                        return;
                    default:
                        long j = uic.h(dd8Var.c2).n;
                        long j2 = dd8Var.b1;
                        if (j == j2) {
                            Bundle j3 = ez6.j(1, "type");
                            j3.putLong("dialog_id", dd8Var.b1);
                            dkbVar2.L(new vq6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            dkbVar2.L(ProfileActivity.a3(j2));
                            return;
                        } else {
                            dkbVar2.L(gw1.ga(j2));
                            return;
                        }
                }
            }
        });
        kc8Var.addView(ad8Var, n0f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, n0f.r(40, 40, 5));
        linearLayout.addView(ec8Var, n0f.r(40, 40, 5));
        linearLayout.addView(ec8Var2, n0f.r(40, 40, 5));
        addView(linearLayout, n0f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setImageDrawable(bd8Var.q);
        imageView3.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        imageView3.setBackground(svb.f0(-1, 1, -1));
        imageView3.setContentDescription(fg6.M0(2131754834, null));
        kc8Var.addView(imageView3, n0f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.U = imageView4;
        imageView4.setImageDrawable(bd8Var.r);
        imageView4.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        imageView4.setBackground(svb.f0(-1, 1, -1));
        imageView4.setContentDescription(fg6.M0(2131754803, null));
        kc8Var.addView(imageView4, n0f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new os7(dkbVar, (byte) 9));
        imageView3.setOnClickListener(new bi(this, b83Var, dkbVar, context, bd8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.V = b6Var;
        kc8Var.addView(b6Var, n0f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setPadding(ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setPadding(ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f));
        imageView6.setImageDrawable(bd8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        phb phbVar = new phb(context);
        this.c0 = phbVar;
        phbVar.setOnClickListener(new lb8(this, (byte) 0));
        kc8Var.addView(phbVar, n0f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final dd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                dkb dkbVar2 = dkbVar;
                dd8 dd8Var = this.b;
                switch (b) {
                    case 0:
                        if (dd8Var.o1.h()) {
                            dkbVar2.T();
                            if (!dkb.D1) {
                                qh7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = dd8Var.V;
                            if (!dkb.D1) {
                                i = 2131748058;
                            } else {
                                i = 2131743446;
                            }
                            b6Var2.setContentDescription(fg6.M0(i, null));
                            return;
                        }
                        dd8Var.R0(true);
                        return;
                    default:
                        long j = uic.h(dd8Var.c2).n;
                        long j2 = dd8Var.b1;
                        if (j == j2) {
                            Bundle j3 = ez6.j(1, "type");
                            j3.putLong("dialog_id", dd8Var.b1);
                            dkbVar2.L(new vq6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            dkbVar2.L(ProfileActivity.a3(j2));
                            return;
                        } else {
                            dkbVar2.L(gw1.ga(j2));
                            return;
                        }
                }
            }
        });
        this.P0 = new wfb(this, bd8Var);
        kc8Var.addView(oc8Var, n0f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.m0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        rb8 rb8Var = new rb8(this, context, dkbVar, dkbVar.w, view, frameLayout, dkbVar);
        this.l0 = rb8Var;
        kc8Var.addView(view, n0f.e(-1, 200, 87));
        kc8Var.addView(rb8Var, n0f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        kc8Var.addView(frameLayout, n0f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = ul.M(20.0f);
        int o = qo2.o(-1, 100);
        b6Var.setBackground(svb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = ul.M(20.0f);
        int o2 = qo2.o(-1, 100);
        imageView3.setBackground(svb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = ul.M(20.0f);
        int o3 = qo2.o(-1, 100);
        imageView4.setBackground(svb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = ul.M(20.0f);
        int o4 = qo2.o(-1, 100);
        imageView.setBackground(svb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = ul.M(20.0f);
        int o5 = qo2.o(-1, 100);
        ec8Var2.setBackground(svb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = ul.M(20.0f);
        int o6 = qo2.o(-1, 100);
        ec8Var.setBackground(svb.i0(M7, M7, M7, M7, 0, o6, o6));
        cub cubVar = oc8Var.W;
        View m = cubVar.m(context);
        ul.D2(m);
        addView(m);
        cubVar.D = new at1(this, (byte) 2);
        cubVar.Q(this);
    }

    public static void K0(udb udbVar, ImageReceiver imageReceiver, String str) {
        if (udbVar.s) {
            imageReceiver.Y(null, null, sr5.g(udbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(sr5.g(udbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.c2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.o2.c;
        kba kbaVar = this.j0.x;
        if (kbaVar == null) {
            f = 0.0f;
        } else {
            f = kbaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        dkb dkbVar;
        if (!this.o1.f || (dkbVar = this.j0) == null || dkbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return dkbVar.B0.m();
    }

    public final boolean A0() {
        wb8 wb8Var = this.B1;
        if (wb8Var == null) {
            return false;
        }
        boolean z = wb8Var.o3;
        if (z) {
            wb8Var.g2();
        }
        ul.f3(new kb8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        qb8 qb8Var;
        qy0 qy0Var;
        int i;
        long j2;
        qh7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.B1.getTextWithEntities();
        long e = uic.h(this.c2).e();
        TLRPC.Peer l = this.j0.B0.l();
        if (l != null) {
            e = ai3.n(l);
        }
        Context context = getContext();
        int i2 = this.c2;
        String r = ai3.r(i2, this.b1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.k3;
        qb8 qb8Var2 = new qb8(this, (byte) 0);
        b83 b83Var = new b83();
        qy0 qy0Var2 = new qy0(1, (nvb) b83Var, context, false);
        qy0Var2.F();
        qy0Var2.u0 = false;
        LinearLayout j4 = to9.j(context, 1);
        qy0Var2.N = j4;
        int[] iArr = qh7.s1(i2).W3;
        CharSequence j0 = k97.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            qb8Var = qb8Var2;
            qy0Var = qy0Var2;
            i = ((um[]) spannable.getSpans(0, j0.length(), um.class)).length + ((vx3[]) spannable.getSpans(0, j0.length(), vx3.class)).length;
        } else {
            j = j3;
            qb8Var = qb8Var2;
            qy0Var = qy0Var2;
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
        View g61Var = new g61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        yd6 yd6Var = new yd6(i2, context, true);
        LinearLayout j5 = to9.j(context, 0);
        ld ldVar = new ld(context, fg6.M0(2131748558, null), b83Var);
        j5.addView(ldVar, n0f.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        ld ldVar2 = new ld(context, fg6.M0(2131748559, null), b83Var);
        j5.addView(ldVar2, n0f.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        ld ldVar3 = new ld(context, fg6.M0(2131748560, null), b83Var);
        j5.addView(ldVar3, n0f.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        mk5 mk5Var = new mk5(context, b83Var, r6);
        qb8 qb8Var3 = qb8Var;
        mkc[] mkcVarArr = {new lk5(jArr, g61Var, new ro2[1], obj, yd6Var, i2, ldVar, ldVar2, ldVar3, mk5Var, new boolean[]{true}, (byte) 0)};
        yd6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = qh7.s1(i2).n4.W2.f();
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
        if (arrayList.isEmpty() || ((Integer) f10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        mk5Var.f0 = iArr5;
        mk5Var.setValue((int) jArr[0]);
        j4.addView(mk5Var, n0f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        mkcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, n0f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = svb.j5;
        TextView b = s8f.b(context, 20.0f, i10, true, b83Var);
        to9.q(b, 17, null, 2131748555);
        j4.addView(b, n0f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = s8f.b(context, 14.0f, i10, false, b83Var);
        b2.setGravity(17);
        to9.r(null, null, 2131748556, new Object[]{r}, b2);
        j4.addView(b2, n0f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(yd6Var, n0f.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(g61Var, n0f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        qy0Var.show();
        g61Var.setOnClickListener(new j05(qb8Var3, jArr, qy0Var, (byte) 4));
    }

    public final void C0() {
        cd8 cd8Var = this.o1;
        if (cd8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = cd8Var.a.id;
        tL_stories_exportStoryLink.peer = qh7.s1(this.c2).j1(this.b1);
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
        j51 j51Var = this.i2;
        j51Var.a1 = this.b1;
        j51Var.v0();
        this.i2.j0().setText(this.B1.getFieldText());
        ((ujb) this.q1).h(this.i2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.b1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = qh7.s1(this.c2).S0(this.b1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.j0.L(new gw1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.F0(long):void");
    }

    public final void G0() {
        cd8 cd8Var = this.o1;
        TL_stories.StoryItem storyItem = cd8Var.a;
        if ((storyItem == null && cd8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = cd8Var.f();
        boolean z = cd8Var.e;
        if (f != null && f.exists()) {
            MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new ua((byte) 4, this, z));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        cd8 cd8Var;
        if (this.k1 != z) {
            this.k1 = z;
            g99 g99Var = this.W;
            int i3 = 0;
            if (z) {
                if (this.j0.a && Build.VERSION.SDK_INT < 33) {
                    dkb dkbVar = ((ujb) this.q1).d;
                    dkbVar.l1 = true;
                    dkbVar.U();
                    q97 q97Var = this.v3;
                    ul.r(q97Var);
                    ul.f3(q97Var, 100L);
                }
                F0(j);
                X0();
                g99Var.setAnimation(this.X0.u);
                this.k1 = true;
                this.O0.a.getImageReceiver().v0(true, true);
                if (this.o1.a != null) {
                    if4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + cd8Var.a.id + " " + cd8Var.d());
                }
            } else {
                Z();
                g99Var.a();
                this.L0 = null;
                this.l2 = false;
                this.o2.e(true, 0.0f);
                this.C0.invalidate();
                invalidate();
                a0();
                dkb dkbVar2 = ((ujb) this.q1).d;
                dkbVar2.I0 = false;
                dkbVar2.U();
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
                vdb vdbVar = this.s1;
                long j2 = this.b1;
                boolean z2 = this.k1;
                qm6 qm6Var = vdbVar.m;
                frc frcVar = (frc) qm6Var.f(j2);
                if (frcVar == null) {
                    frcVar = new frc(vdbVar.a, j2, vdbVar);
                    qm6Var.k(j2, frcVar);
                }
                frcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.b1 != j) {
            cd8 cd8Var = this.o1;
            cd8Var.b = null;
            cd8Var.a = null;
        }
        this.b1 = j;
        this.Z0 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.j0.Q0;
        vdb vdbVar = this.s1;
        boolean z = true;
        if (peerStories != null) {
            vdbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = vdbVar.x(j);
        if (x == null) {
            x = vdbVar.y(j);
        } else {
            z = false;
        }
        vdbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.l3 && this.m3 == z2) {
            return;
        }
        this.l3 = j;
        this.m3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ad8 ad8Var = this.O0;
        if (i >= 0) {
            if (this.c1 && !z2) {
                ad8Var.b.l(fg6.M0(2131745314, null), false);
                ad8Var.b.i(null);
                return;
            }
            TLRPC.User X1 = qh7.s1(this.c2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232825).mutate();
                mutate.setAlpha(255);
                uo2 uo2Var = new uo2(mutate, null);
                uo2Var.x = true;
                int M = ul.M(16.0f);
                int M2 = ul.M(16.0f);
                uo2Var.h = M;
                uo2Var.n = M2;
                ad8Var.b.i(uo2Var);
            } else {
                ad8Var.b.i(null);
            }
            if (X1 != null) {
                ad8Var.b.l(yx3.m(ul.C2(nx2.p(X1)), ad8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            ad8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = qh7.s1(this.c2).M0(Long.valueOf(-j));
        ig0 ig0Var = ad8Var.b;
        ig0 ig0Var2 = ad8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        ig0Var.l(ul.C2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232825).mutate();
            mutate2.setAlpha(255);
            uo2 uo2Var2 = new uo2(mutate2, null);
            uo2Var2.x = true;
            int M3 = ul.M(16.0f);
            int M4 = ul.M(16.0f);
            uo2Var2.h = M3;
            uo2Var2.n = M4;
            ig0Var2.i(uo2Var2);
            return;
        }
        ig0Var2.i(null);
    }

    public final void M0(float f, float f2, jaa jaaVar) {
        this.M0 = f;
        this.a3 = 1.0f / f2;
        if (this.L0 != jaaVar) {
            this.L0 = jaaVar;
            if (jaaVar != null) {
                ImageReceiver imageReceiver = jaaVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    am amVar = this.E0;
                    amVar.d0 = null;
                    amVar.a1.setShader(null);
                    amVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        cd8 cd8Var = this.o1;
        if (cd8Var.a != null) {
            dkb dkbVar = this.j0;
            if (dkbVar.f != null) {
                String b = cd8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    tv0 tv0Var = new tv0(this.b0, (byte) 5);
                    if (this.d1) {
                        chat = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    }
                    if (qh7.s1(this.c2).l5() && ((!this.d1 && !ijc.C(this.b1)) || se2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cc8 cc8Var = new cc8(this, dkbVar.f.getContext(), b, b, z2, tv0Var);
                    this.z2 = cc8Var;
                    cc8Var.Z1 = true;
                    TL_stories.StoryItem storyItem = cd8Var.a;
                    storyItem.dialogId = this.b1;
                    cc8Var.w2 = storyItem;
                    cc8Var.j2 = new xu4(this, (byte) 20);
                    ((ujb) this.q1).h(cc8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, fg6.M0(2131744445, null)), 500);
            }
        }
    }

    public final void O0() {
        kc8 kc8Var = this.C0;
        b83 b83Var = this.b0;
        new h41(kc8Var, b83Var).t(fg6.M0(2131743430, null), b83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = fg6.M0(2131689472, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        wdVar.U = fg6.M0(2131746893, null);
        ((ujb) this.q1).h(wdVar);
    }

    public final void Q0(boolean z) {
        if (this.S2 != z) {
            cd8 cd8Var = this.o1;
            if (cd8Var.a != null) {
                this.S2 = z;
                if (z) {
                    this.R2.setVisibility(0);
                }
                this.R2.setStoryItem(cd8Var.a);
                dkb dkbVar = ((ujb) this.q1).d;
                dkbVar.p1 = z;
                dkbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.T2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.R2.setTransitionProgress(this.T2);
                    ofFloat.addUpdateListener(new ob8(this, (byte) 1));
                    ofFloat.addListener(new tb8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(n63.g);
                    ofFloat.start();
                    return;
                }
                if (this.R2.getReactionsWindow() != null) {
                    this.R2.getReactionsWindow().e();
                }
                this.R2.animate().alpha(0.0f).setDuration(150L).setListener(new ub8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.g0 == null) {
            uk5 uk5Var = new uk5(getContext(), 1);
            uk5Var.o(1.0f, -56.0f);
            this.g0 = uk5Var;
            uk5Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
            this.C0.addView(this.g0, n0f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        uk5 uk5Var2 = this.g0;
        if (z) {
            i = 2131744203;
        } else {
            i = 2131744053;
        }
        uk5Var2.u(fg6.M0(i, null));
        this.g0.w();
    }

    public final void S0() {
        String str;
        z31 K;
        if (this.g1) {
            return;
        }
        if (this.e1) {
            if (this.i3 != null && this.j3 != null) {
                z86.i1(new uv0(this, (byte) 9), this.i3, this.j3, this.b1, true);
                return;
            }
            dkb dkbVar = this.j0;
            if (dkbVar != null) {
                dkbVar.k1 = true;
                dkbVar.U();
            }
            qh7.s1(this.c2).G0().a(this.b1, new qb8(this, (byte) 1));
            return;
        }
        wb8 wb8Var = this.B1;
        int i = -this.R0;
        this.R0 = i;
        ul.C3(i, wb8Var, null);
        by0.APP_ERROR.a();
        if (this.b1 >= 0) {
            str = ijc.r(qh7.s1(this.c2).X1(Long.valueOf(this.b1)));
        } else {
            str = "";
        }
        boolean N3 = qh7.s1(this.c2).N3();
        b83 b83Var = this.b0;
        kc8 kc8Var = this.C0;
        if (N3) {
            K = new h41(kc8Var, b83Var).Q(2131624214, 36, ul.U2(fg6.a0(null, null, 2131743355, str)));
        } else {
            K = new h41(kc8Var, b83Var).K(2131624214, ul.U2(fg6.a0(null, null, 2131743355, str)), fg6.M0(2131743356, null), new kb8(this, (byte) 11));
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
        dd8 currentPeerView;
        r rVar = this.j2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.b1;
        TL_stories.StoryItem storyItem = this.o1.a;
        dkb dkbVar = this.j0;
        dkbVar.getClass();
        if (j != 0 && storyItem != null) {
            dkb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.I2 = true;
        tjb tjbVar = dkbVar.o0;
        if (tjbVar != null && (currentPeerView = tjbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            z31 J = new h41(this.C0, this.b0).J(2131624029, fg6.M0(2131748227, null), fg6.M0(2131743146, null), 5000, false, new kb8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        qh7.s1(this.c2).r0(this.b1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.c2;
        if (i > 0) {
            TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        ul.f3(new yt0(this, qh7.s1(this.c2), j, !z, str, user), 200L);
    }

    public final void V() {
        zdb zdbVar = this.e0;
        zdbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new il(zdbVar, (byte) 1)).setDuration(150L).start();
        int M = ul.M(8.0f);
        zdb zdbVar2 = new zdb(getContext(), this.X0);
        this.e0 = zdbVar2;
        zdbVar2.setPadding(M, M, M, M);
        this.e0.setAlpha(0.0f);
        this.e0.setScaleX(0.8f);
        this.e0.setScaleY(0.8f);
        this.e0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.d0.addView(this.e0, n0f.e(40, 40, 3));
        this.Q2 = false;
    }

    public final void V0() {
        if (!qh7.s1(this.c2).l5()) {
            return;
        }
        File f = this.o1.f();
        if (f != null && f.exists()) {
            cc8 cc8Var = this.z2;
            if (cc8Var != null) {
                cc8Var.dismiss();
            }
            ul.f3(new kb8(this, (byte) 8), 120L);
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
        ofFloat.addUpdateListener(new ob8(this, (byte) 2));
        this.C3.addListener(new tb8(this, z, (byte) 1));
        this.C3.setDuration(420L);
        this.C3.setInterpolator(n63.h);
        this.C3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (qh7.s1(this.c2).x2()) {
            i5.b(this.c2);
            return;
        }
        int i = fma.a0;
        if (i > 0 && this.K2) {
            int i2 = i - 1;
            fma.a0 = i2;
            fma.P(i2);
            wd wdVar = new wd(0, this.b0, getContext());
            wdVar.setTitle(fg6.M0(2131744484, null));
            wdVar.p(fg6.M0(2131744485, null));
            String M0 = fg6.M0(2131746420, null);
            he heVar = new he(runnable, (byte) 15);
            wdVar.m0 = M0;
            wdVar.n0 = heVar;
            String M02 = fg6.M0(2131752563, null);
            hb8 hb8Var = new hb8((byte) 2);
            wdVar.o0 = M02;
            wdVar.p0 = hb8Var;
            wdVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.X0():void");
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
        ad8 ad8Var = this.O0;
        uc0 uc0Var = this.N0;
        if (i4 >= 0) {
            if (j == uic.h(this.c2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.c1 = z5;
            TLRPC.User X1 = qh7.s1(this.c2).X1(Long.valueOf(this.b1));
            TL_account.RequirementToContact P2 = qh7.s1(this.c2).P2(this.b1);
            if (!uic.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f1 = z6;
            this.h1 = ai3.j(P2);
            uc0Var.q(X1);
            ad8Var.a.getImageReceiver().U(X1, uc0Var, null);
            L0(this.b1, true, false);
        } else {
            this.c1 = false;
            this.d1 = true;
            if (!this.s1.g(j)) {
                boolean z7 = j21.a;
            } else {
                this.b3 = true;
            }
            TLRPC.Chat M0 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
            boolean V = se2.V(M0);
            this.e1 = !V;
            if (!V && qh7.s1(this.c2).N0(-this.b1) == null) {
                gk7.a0(this.c2).F0(-this.b1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.e1 && !se2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.f1 = z;
            this.h1 = qh7.s1(this.c2).M1(this.b1);
            uc0Var.p(M0);
            ad8Var.a.getImageReceiver().U(M0, uc0Var, null);
            L0(this.b1, true, false);
        }
        if (this.k1 && (this.c1 || this.d1)) {
            vdb vdbVar = this.s1;
            long j2 = this.b1;
            qm6 qm6Var = vdbVar.m;
            frc frcVar = (frc) qm6Var.f(j2);
            if (frcVar == null) {
                frcVar = new frc(vdbVar.a, j2, vdbVar);
                qm6Var.k(j2, frcVar);
            }
            frcVar.b(true);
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
        kc8 kc8Var = this.C0;
        dkb dkbVar = this.j0;
        int i5 = 8;
        cd8 cd8Var = this.o1;
        if (z8) {
            l0();
            if (this.B1 == null && (this.e1 || cd8Var.f)) {
                f0();
            }
            if (this.B1 != null) {
                TLRPC.Chat M02 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
                wb8 wb8Var = this.B1;
                if (cd8Var.f || (!u0() && this.e1 && (se2.q(M02) || se2.s0(M02)))) {
                    i5 = 0;
                }
                wb8Var.setVisibility(i5);
                wb8 wb8Var2 = this.B1;
                boolean z9 = cd8Var.f;
                p0(true);
                wb8Var2.T1(z9);
                wb8 wb8Var3 = this.B1;
                if (cd8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                wb8Var3.a2(z4, true);
                fw3 editField = this.B1.getEditField();
                long j3 = this.b1;
                TL_stories.StoryItem storyItem = cd8Var.a;
                dkbVar.getClass();
                editField.setText(dkb.y(j3, storyItem));
                this.B1.L1(this.c2, this.b1);
                this.B1.A2(M02, null);
            }
            zn znVar = this.q0;
            b83 b83Var = this.b0;
            if (znVar == null) {
                zn znVar2 = new zn(false, false, false);
                this.q0 = znVar2;
                ec8 ec8Var = this.d0;
                znVar2.setCallback(ec8Var);
                this.q0.u(b83Var.j(svb.G6));
                this.q0.w(ul.M(14.0f));
                this.s0 = new zm(ec8Var);
            }
            ec8 ec8Var2 = this.p0;
            if (ec8Var2 != null && this.r0 == null) {
                zn znVar3 = new zn(false, false, false);
                this.r0 = znVar3;
                znVar3.setCallback(ec8Var2);
                this.r0.u(b83Var.j(svb.G6));
                this.r0.w(ul.M(14.0f));
                this.t0 = new zm(ec8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.a1 = getStoriesCount();
            kc8Var.invalidate();
            invalidate();
        } else if (this.c1) {
            l0();
            boolean z10 = cd8Var.f;
            ec8 ec8Var3 = this.w1;
            if (z10) {
                ec8Var3.setVisibility(8);
                if (this.B1 == null) {
                    f0();
                }
                this.B1.setVisibility(0);
            } else {
                ec8Var3.setVisibility(0);
                wb8 wb8Var4 = this.B1;
                if (wb8Var4 != null) {
                    wb8Var4.setVisibility(8);
                }
            }
            wb8 wb8Var5 = this.B1;
            if (wb8Var5 != null) {
                boolean z11 = cd8Var.f;
                p0(true);
                wb8Var5.T1(z11);
                wb8 wb8Var6 = this.B1;
                if (cd8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                wb8Var6.a2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(dkbVar.P0));
                    if (indexOf < 0 && !this.Z0.isEmpty()) {
                        if (dkbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (dkbVar.P0 < ((Integer) f10.g(1, this.Z0)).intValue()) {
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
            kc8Var.invalidate();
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
                if ((this.f1 && !cd8Var.f) || this.g1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            vfb vfbVar = this.J1;
            if (vfbVar != null) {
                vfbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            wb8 wb8Var7 = this.B1;
            if (wb8Var7 != null) {
                if (!u0() && !ijc.C(this.b1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                wb8Var7.setVisibility(i2);
                wb8 wb8Var8 = this.B1;
                boolean z12 = cd8Var.f;
                p0(true);
                wb8Var8.T1(z12);
                wb8 wb8Var9 = this.B1;
                if (cd8Var.f && !p0(true) && (this.V1 || this.B1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wb8Var9.a2(z2, true);
                fw3 editField2 = this.B1.getEditField();
                long j4 = this.b1;
                TL_stories.StoryItem storyItem2 = cd8Var.a;
                dkbVar.getClass();
                editField2.setText(dkb.y(j4, storyItem2));
                this.B1.L1(this.c2, this.b1);
                TLRPC.UserFull Y1 = qh7.s1(this.c2).Y1(this.b1);
                if (Y1 != null) {
                    this.B1.A2(null, Y1);
                } else {
                    qh7.s1(this.c2).f3(qh7.s1(this.c2).X1(Long.valueOf(this.b1)), this.Z1, false, null);
                }
            }
            this.a1 = getStoriesCount();
            ec8 ec8Var4 = this.w1;
            if (ec8Var4 != null) {
                ec8Var4.setVisibility(8);
            }
            kc8Var.invalidate();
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
                textView.setText(fg6.M0(2131748567, null));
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
                i = 2131744261;
            } else {
                i = 2131744089;
            }
            textView.setText(fg6.M0(i, null));
        }
        TextView textView3 = this.I1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.I1.setText(fg6.M0(2131744088, null));
        }
    }

    public final void Z() {
        oc8 oc8Var = this.k0;
        if (oc8Var.W.w()) {
            oc8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.Z0;
        dkb dkbVar = this.j0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.W0;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((udb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == dkbVar.P0) {
                        this.j1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.Z0.indexOf(Integer.valueOf(dkbVar.P0));
            if (indexOf < 0 && !this.Z0.isEmpty()) {
                if (dkbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                    indexOf = 0;
                } else if (dkbVar.P0 < ((Integer) f10.g(1, this.Z0)).intValue()) {
                    indexOf = this.Z0.size() - 1;
                }
            }
            this.j1 = i + indexOf;
        } else {
            int i3 = dkbVar.e1.get(this.b1, -1);
            this.j1 = i3;
            if (i3 == -1 && !dkbVar.N0 && (peerStories = this.U0) != null && peerStories.max_read_id > 0) {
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
            ((ujb) this.q1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.d3;
        if (c8Var != null && this.c3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(dkb.B1 - 0.2f) < 0.05f) {
                    this.d3.setSubtext(fg6.M0(2131743168, null));
                } else if (Math.abs(dkb.B1 - 0.5f) < 0.05f) {
                    this.d3.setSubtext(fg6.M0(2131743170, null));
                } else if (Math.abs(dkb.B1 - 1.0f) < 0.05f) {
                    this.d3.setSubtext(fg6.M0(2131743171, null));
                } else if (Math.abs(dkb.B1 - 1.5f) < 0.05f) {
                    this.d3.setSubtext(fg6.M0(2131743172, null));
                } else {
                    int i = (Math.abs(dkb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(dkb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.d3;
                    if (i < 0) {
                        c8Var2.setSubtext(fg6.M0(2131743169, null));
                    } else {
                        c8Var2.setSubtext(fg6.a0(null, null, 2131743173, mwa.a(dkb.B1).concat("x")));
                    }
                }
            }
            this.c3.D0(z, dkb.B1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.B1 != null && this.F2 && this.A0) {
            kb8 kb8Var = this.o3;
            ul.r(kb8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.s1.B;
            this.B1.Q(true);
            boolean z2 = this.f1;
            cd8 cd8Var = this.o1;
            if ((z2 && !cd8Var.f) || this.g1) {
                this.K2 = false;
                this.B1.setEnabled(false);
                this.B1.V1(" ", z);
            } else if (this.h1 > 0) {
                this.K2 = false;
                this.B1.setEnabled(true);
                this.B1.V1(c7b.T0(fg6.a0(null, null, 2131743523, fg6.E(this.h1, ','))), z);
            } else {
                if (!cd8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.c2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.K2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.c2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = fg6.a0(null, null, 2131744487, String.format(locale, "%02d:%02d", 99, 99));
                        this.B1.setEnabled(true);
                        int i5 = ((((int) this.B1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.B1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.B1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.B1.getEditField().getMeasuredWidth() ? 0 : -1));
                        wb8 wb8Var = this.B1;
                        if (i5 >= 0) {
                            String a02 = fg6.a0(null, null, 2131744487, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            wb8Var.e = a02;
                            wb8Var.f = format;
                            wb8Var.w2(z);
                        } else {
                            wb8Var.V1(fg6.a0(null, null, 2131744488, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        ul.f3(kb8Var, 1000L);
                        return;
                    }
                }
                this.K2 = false;
                this.B1.setEnabled(true);
                boolean z3 = cd8Var.f;
                wb8 wb8Var2 = this.B1;
                if (z3) {
                    long starsPrice = wb8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    wb8 wb8Var3 = this.B1;
                    if (i6 > 0) {
                        wb8Var3.V1(c7b.Z0(false, fg6.a0(null, null, 2131751962, fg6.E((int) starsPrice, ',')), this.B1.i7), z);
                        ro2 ro2Var = this.B1.i7[0];
                        if (ro2Var != null) {
                            ro2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    wb8Var3.V1(fg6.M0(2131751963, null), z);
                    return;
                }
                if (this.e1) {
                    i = 2131745923;
                } else {
                    i = 2131745928;
                }
                wb8Var2.V1(fg6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        odb odbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.V0;
        arrayList.clear();
        dkb dkbVar = this.j0;
        if (dkbVar.N0) {
            if (!dkbVar.S0) {
                arrayList.add(dkbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.Z0;
            int i = 0;
            ArrayList arrayList3 = this.W0;
            if (arrayList2 != null && (odbVar = dkbVar.O0) != null) {
                if (odbVar instanceof idb) {
                    arrayList3.clear();
                    ArrayList E = qh7.s1(this.c2).O1().E(this.b1);
                    String str = ((idb) dkbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            udb udbVar = (udb) E.get(i2);
                            ufb ufbVar = udbVar.c;
                            if (ufbVar != null && !ufbVar.g && TextUtils.equals(ufbVar.K0, str)) {
                                arrayList3.add(udbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.Z0;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    k97 f = dkbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (dkbVar.O0 != null) {
                while (i < dkbVar.O0.i.size()) {
                    arrayList.add(((k97) dkbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = dkbVar.Q0;
                if (peerStories != null && ai3.n(peerStories.peer) == this.b1) {
                    x = dkbVar.Q0;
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
                ib9 ib9Var = this.R2;
                if (i > 0) {
                    ul.v1(ib9Var.getReactionsWindow().c);
                    return true;
                }
                ib9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        hc8 hc8Var = this.J0;
        if (hc8Var != null) {
            uk5 uk5Var = hc8Var.c;
            if (uk5Var != null) {
                uk5Var.f(true);
                hc8Var.c = null;
            }
            hc8Var.b = null;
            hc8Var.invalidate();
            hc8Var.b(false);
        }
        oc8 oc8Var = this.k0;
        if (oc8Var.W.w()) {
            oc8Var.W.e(false);
            return true;
        }
        uk5 uk5Var2 = this.f0;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
        uk5 uk5Var3 = this.g0;
        if (uk5Var3 != null) {
            uk5Var3.f(true);
        }
        vk5 vk5Var = this.w2;
        if (vk5Var != null) {
            vk5Var.a();
        }
        yc8 yc8Var = this.T0;
        if (yc8Var != null && yc8Var.a) {
            yc8Var.a();
            return true;
        }
        wb8 wb8Var = this.B1;
        if (wb8Var != null && wb8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
            boolean z = this.B1.d1;
            wd wdVar = alertDialog$Builder.a;
            if (z) {
                wdVar.S = fg6.M0(2131751353, null);
                wdVar.U = fg6.M0(2131751354, null);
            } else {
                wdVar.S = fg6.M0(2131751350, null);
                wdVar.U = fg6.M0(2131751351, null);
            }
            alertDialog$Builder.j(fg6.M0(2131751352, null), new ib8(this, (byte) 1));
            alertDialog$Builder.g(fg6.M0(2131751729, null), null);
            ((ujb) this.q1).h(wdVar);
            return true;
        }
        ib9 ib9Var2 = this.F1;
        if (ib9Var2 != null && ib9Var2.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
            this.F1.getReactionsWindow().d();
            return true;
        }
        wb8 wb8Var2 = this.B1;
        if (wb8Var2 != null && wb8Var2.T0()) {
            int i2 = this.Y1;
            wb8 wb8Var3 = this.B1;
            if (i2 > 0) {
                ul.v1(wb8Var3.getEmojiView());
                return true;
            }
            wb8Var3.N0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= ul.M(20.0f)) {
            wb8 wb8Var4 = this.B1;
            if (wb8Var4 != null) {
                long j = this.b1;
                TL_stories.StoryItem storyItem = this.o1.a;
                Editable editText = wb8Var4.getEditText();
                this.j0.getClass();
                dkb.N(j, storyItem, editText);
            }
            ul.v1(this.B1);
            return true;
        } else if (oc8Var.getVisibility() != 0 || oc8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            oc8Var.D();
            this.G2 = false;
            this.C0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        s02 s02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        cd8 cd8Var = this.o1;
        TL_stories.StoryItem storyItem = cd8Var.a;
        if (storyItem == null) {
            storyItem = cd8Var.c;
        }
        boolean z5 = this.d1;
        if (z5 || this.c1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                dkb dkbVar = this.j0;
                ec8 ec8Var = this.d0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    zn znVar = this.r0;
                    if (znVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.v0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        znVar.t(num, z4, true);
                        this.v0 = true;
                    } else {
                        this.v0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        zn znVar2 = this.q0;
                        String num2 = Integer.toString(i3);
                        if (z && this.u0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        znVar2.t(num2, z3, true);
                        this.u0 = true;
                        z2 = true;
                    } else {
                        this.u0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        zm zmVar = this.s0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        zmVar.e(true, f2);
                        zm zmVar2 = this.t0;
                        if (zmVar2 != null) {
                            if (this.v0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            zmVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    if ((!this.e1 || (!se2.q(M03) && !se2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.a2;
                        if (dkbVar.O0 == null) {
                            M02 = fg6.M0(2131747802, null);
                        } else {
                            M02 = fg6.M0(2131747801, null);
                        }
                        textView.setText(M02);
                        this.a2.setTranslationX(ul.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new ro2(2131231190, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) ul.p0(storyItem.views.views_count, 0));
                        this.a2.setText(spannableStringBuilder);
                    } else {
                        this.a2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = ec8Var.getLayoutParams();
                    float M = ul.M(40.0f);
                    if (this.u0) {
                        f = this.q0.d + ul.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin = ul.M(40.0f) + ec8Var.getLayoutParams().width;
                    ec8 ec8Var2 = this.p0;
                    if (ec8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = ec8Var2.getLayoutParams();
                        float M2 = ul.M(40.0f);
                        if (this.v0) {
                            f4 = this.r0.d + ul.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin += ec8Var2.getLayoutParams().width;
                        ec8Var2.requestLayout();
                    }
                    this.w1.requestLayout();
                    ec8Var.requestLayout();
                    this.b2.setVisibility(8);
                    this.f2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = cd8Var.a;
                    hc8 hc8Var = this.J0;
                    if (storyItem2 == null) {
                        hc8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < hc8Var.getChildCount(); i4++) {
                        if (hc8Var.getChildAt(i4) instanceof shb) {
                            ((shb) hc8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject b2 = qh7.s1(this.c2).b2(storyItem.views.recent_viewers.get(i6).longValue());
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
                        s02Var = this.b2;
                        if (i8 >= i) {
                            break;
                        }
                        s02Var.b(i8, this.c2, null);
                        i8++;
                    }
                    s02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        ro2 ro2Var = new ro2(2131231987, 0);
                        ro2Var.y = -53704;
                        ro2Var.n = ul.M(0.2f);
                        spannableStringBuilder2.setSpan(ro2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        ro2 ro2Var2 = new ro2(2131231978, 0);
                        ro2Var2.y = -14161823;
                        ro2Var2.n = ul.M(0.2f);
                        spannableStringBuilder2.setSpan(ro2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.a2.setText(spannableStringBuilder2);
                    s02 s02Var2 = this.b2;
                    if (i7 == 0) {
                        s02Var2.setVisibility(8);
                        this.a2.setTranslationX(ul.M(16.0f));
                    } else {
                        s02Var2.setVisibility(0);
                        this.a2.setTranslationX(ul.M(10.0f) + iq1.j(i7, 1, ul.M(20.0f), ul.M(24.0f) + ul.M(13.0f)));
                    }
                    this.f2.setVisibility(0);
                } else {
                    TextView textView2 = this.a2;
                    if (dkbVar.O0 == null) {
                        M0 = fg6.M0(2131747802, null);
                    } else {
                        M0 = fg6.M0(2131747801, null);
                    }
                    textView2.setText(M0);
                    this.a2.setTranslationX(ul.M(16.0f));
                    this.b2.setVisibility(8);
                    this.f2.setVisibility(8);
                }
                ec8Var.getLayoutParams().width = ul.M(40.0f);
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
            j51 j51Var = new j51(this, getContext(), this.b0);
            this.i2 = j51Var;
            j51Var.d3 = new ac8(this);
            j51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            j51 j51Var2 = this.i2;
            j51Var2.X0 = true;
            j51Var2.v0();
            j51 j51Var3 = this.i2;
            j51Var3.Y0 = new bc8(this);
            j51Var3.j0().setText(this.B1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        wb8 wb8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        ec8 ec8Var;
        ImageView imageView;
        oc8 oc8Var;
        ec8 ec8Var2;
        boolean z2;
        float f11;
        ib9 ib9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((ujb) this.q1).d.W;
        if (this.l2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zm zmVar = this.o2;
        zmVar.e(false, f);
        int i4 = this.T1;
        if (i4 != 0 && this.U1) {
            f2 = t1f.a(this.h2 / i4, 0.0f, 1.0f);
        } else if (this.V1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        zm zmVar2 = this.w3;
        float f16 = zmVar2.c;
        zm zmVar3 = this.x3;
        float f17 = zmVar3.c;
        zm zmVar4 = this.y3;
        float f18 = zmVar4.c;
        if (this.g2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        zmVar2.e(false, f3);
        if (!this.I2) {
            wb8 wb8Var2 = this.B1;
            if (wb8Var2 != null && !TextUtils.isEmpty(wb8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            zmVar3.e(false, f14);
        }
        wb8 wb8Var3 = this.B1;
        if (wb8Var3 != null && wb8Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        zmVar4.e(false, f4);
        final wb8 wb8Var4 = this.B1;
        if (wb8Var4 != null) {
            dd8 dd8Var = wb8Var4.b8;
            f5 = 1.0f;
            int backgroundTop = wb8Var4.getBackgroundTop();
            int i5 = wb8Var4.Y7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (wb8Var4.I2 + i5) - backgroundTop;
                wb8Var4.setAnimatedTop(i6);
                dd8Var.v2 = true;
                ValueAnimator valueAnimator = dd8Var.E1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    dd8Var.E1.cancel();
                }
                View view = wb8Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    wb8Var4.v2.setTranslationY(((1.0f - wb8Var4.getTopViewEnterProgress()) * wb8Var4.v2.getLayoutParams().height) + wb8Var4.I2);
                }
                dd8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                dd8Var.E1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        wb8 wb8Var5 = wb8Var4;
                        switch (b) {
                            case 0:
                                wb8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                dd8 dd8Var2 = wb8Var5.b8;
                                dd8Var2.v2 = true;
                                dd8Var2.invalidate();
                                wb8Var5.invalidate();
                                return;
                            default:
                                wb8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                dd8Var.E1.addListener(new m58(wb8Var4, (byte) 3));
                dd8Var.E1.setDuration(250L);
                dd8Var.E1.setInterpolator(uc2.V);
                dd8Var.E1.start();
                wb8Var4.Y7 = 0;
            }
            if (wb8Var4.c4) {
                float scrollY = (wb8Var4.a8 - wb8Var4.F0.getScrollY()) + (wb8Var4.Z7 - wb8Var4.F0.getMeasuredHeight());
                az1 az1Var = wb8Var4.F0;
                az1Var.setOffsetY(az1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(wb8Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        wb8 wb8Var5 = wb8Var4;
                        switch (b) {
                            case 0:
                                wb8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                dd8 dd8Var2 = wb8Var5.b8;
                                dd8Var2.v2 = true;
                                dd8Var2.invalidate();
                                wb8Var5.invalidate();
                                return;
                            default:
                                wb8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = wb8Var4.X7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                wb8Var4.X7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(uc2.V);
                ofFloat2.start();
                wb8Var4.c4 = false;
                dd8Var.d1();
            }
            wb8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        wb8 wb8Var5 = this.B1;
        if (wb8Var5 != null && wb8Var5.T0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.X1;
        Paint paint = this.N1;
        if (z3) {
            paint.setColor(qo2.f(this.Q1, -14933463, svb.r1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.D3) * xg4.z(f19, this.R1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(qo2.o(-16777216, (int) ((f5 - this.D3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.v2;
        dkb dkbVar = this.j0;
        if (z4 || this.z3 != dkbVar.e0 || zmVar.c != this.q2 || this.S1 != this.h2 || f2 != this.Q1 || f15 != this.R1 || f16 != zmVar2.c || z || f18 != zmVar4.c || f17 != zmVar3.c) {
            this.v2 = false;
            this.S1 = this.h2;
            int i7 = (zmVar.c > this.q2 ? 1 : (zmVar.c == this.q2 ? 0 : -1));
            kc8 kc8Var = this.C0;
            if (i7 != 0) {
                kc8Var.invalidate();
            }
            if (f15 != 0.0f) {
                kc8Var.setLayerType(2, null);
            } else {
                kc8Var.setLayerType(0, null);
            }
            this.q2 = zmVar.c;
            this.R1 = f15;
            this.Q1 = f2;
            this.z3 = dkbVar.e0;
            float height = this.h2 - (getHeight() - kc8Var.getBottom());
            if (this.B1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = wb8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.O1 - (getHeight() - kc8Var.getBottom());
            wb8 wb8Var6 = this.B1;
            if (wb8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = wb8Var6.getHeightWithTopView();
                if (this.V1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            wb8 wb8Var7 = this.B1;
            if (wb8Var7 != null) {
                if (this.D1 != null) {
                    ImageView suggestButton = wb8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.D1.p(1.0f, -(ul.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.D1.setTranslationY(-((getHeight() - this.B1.getY()) + ul.M(6.0f)));
                }
                fw3 editField = this.B1.getEditField();
                hfa senderSelectView = this.B1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float T1 = ul.T1(0.88f, 1.0f, f2);
                    editField.setScaleX(T1);
                    editField.setScaleY(T1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float T12 = ul.T1(0.8f, f13, f2);
                    senderSelectView.setScaleX(T12);
                    senderSelectView.setScaleY(T12);
                    senderSelectView.setTranslationY(ul.W1(f2, -ul.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.X1) {
                M = 0.0f;
            } else {
                M = ul.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.X1 && !this.V1) {
                i = ul.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (ul.M(f8) * f2) + max3;
            rb8 rb8Var = this.l0;
            xu xuVar = rb8Var.c;
            rb8Var.L = M2;
            if (Math.abs(rb8Var.M - max4) > 0.1f) {
                rb8Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                xuVar.setPadding(ul.M(8.0f), Math.max(0, ((int) max4) - xuVar.getTop()) + ul.M(7.5f), ul.M(8.0f), ul.M(7.5f));
                if (!xuVar.canScrollVertically(1)) {
                    rb8Var.d.g1(0, ul.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            rb8Var.setTranslationY(-rb8Var.L);
            rb8Var.invalidate();
            oe6 oe6Var = dkbVar.E0;
            if (oe6Var != null) {
                oe6Var.setKeyboardOffset(max);
            }
            ib9 ib9Var2 = this.F1;
            cd8 cd8Var = this.o1;
            if (ib9Var2 != null) {
                if (this.Q1 > 0.0f && (cd8Var == null || !cd8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                ib9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                ec8Var = this.p0;
                imageView = this.n0;
                oc8Var = this.k0;
                ec8Var2 = this.d0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.w1 && childAt.getTag(2131296593) == null && childAt != oc8Var.W.m(getContext())) {
                    wb8 wb8Var8 = this.B1;
                    if (wb8Var8 != null && childAt == wb8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.B1.getEmojiView().getMeasuredHeight() - this.h2);
                    } else if (childAt instanceof vk5) {
                        vk5 vk5Var = (vk5) childAt;
                        View view2 = vk5Var.c;
                        if (view2 != null) {
                            vk5Var.d(view2);
                        }
                    } else if (childAt != this.j2 && childAt != kc8Var && childAt != imageView && childAt != this.o0 && childAt != ec8Var && childAt != this.w2 && childAt != this.D1 && childAt != ec8Var2 && ((ib9Var = this.R2) == null || ib9Var.getReactionsWindow() == null || childAt != this.R2.getReactionsWindow().c)) {
                        float f20 = this.Q1;
                        f20 = (childAt == this.x1 || childAt == this.z1 || childAt == this.A1 || childAt == this.y1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.k2) * f21) - (ul.M(7.0f) * f20)) - this.h2) - (ul.M(f10) * f21)) - (ul.M(20.0f) * dkbVar.e0);
                        if (childAt == this.x1 || childAt == this.z1 || childAt == this.A1 || childAt == this.y1) {
                            M3 += this.h2;
                        }
                        if (this.X1) {
                            f12 = (1.0f - this.R1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.B2) {
                            M3 = dkbVar.e0 * (-ul.M(20.0f));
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
                            float f22 = (1.0f - zmVar3.c) * (1.0f - f18) * (1.0f - zmVar2.c) * this.Q1;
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
                            wb8 wb8Var9 = this.B1;
                            if (wb8Var9 == null || childAt != wb8Var9.D2) {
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
            ec8Var2.setAlpha((1.0f - this.D3) * f26);
            if (ec8Var != null) {
                ec8Var.setAlpha((1.0f - this.D3) * f26);
            }
            for (int i9 = 0; i9 < kc8Var.getChildCount(); i9++) {
                View childAt2 = kc8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.m0) {
                    ad8 ad8Var = this.O0;
                    b6 b6Var = this.V;
                    if (childAt2 != ad8Var && childAt2 != this.T && childAt2 != this.U && childAt2 != b6Var && childAt2 != this.w1 && childAt2 != oc8Var && childAt2 != this.c0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.E2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.D3;
                        if (childAt2 == oc8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.B1 != null) {
                float M4 = ul.M(40.0f);
                if (!cd8Var.f) {
                    if (this.s2) {
                        M4 += ul.M(46.0f);
                    }
                    if (this.t2 && this.d1) {
                        M4 += ul.M(46.0f);
                    }
                    if (ec8Var2.getVisibility() == 0) {
                        M4 = (M4 - ul.M(40.0f)) + ec8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = ul.M(46.0f);
                    M4 = ul.M(46.0f);
                    mo7 mo7Var = this.A1;
                    if (mo7Var != null && mo7Var.getVisibility() == 0) {
                        M4 += ul.M(46.0f);
                    }
                    f25 = M5;
                }
                wb8 wb8Var10 = this.B1;
                float f28 = -ul.M(10.0f);
                float f29 = -(ul.M(10.0f) + M4 + f25);
                float f30 = this.Q1;
                if ((this.s2 || this.e1) && !cd8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wb8Var10.R1(f28, f29, f30, z2);
                if (this.B1.getEmojiView() != null) {
                    this.B1.getEmojiView().setAlpha(this.Q1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        ne6 ne6Var;
        boolean z;
        int i3 = yt7.A5;
        long j = 0;
        dkb dkbVar = this.j0;
        boolean z2 = false;
        if (i != i3 && (i != yt7.C5 || dkbVar.O0 != objArr[0])) {
            if (i == yt7.p3) {
                W0(false);
                return;
            } else if (i == yt7.n4) {
                this.k0.b0.invalidate();
                return;
            } else if (i == yt7.I5) {
                b0(true);
                return;
            } else if (i == yt7.e3) {
                py n = qh7.s1(this.c2).O1().n();
                if (n != null && n.a(this.c2, 1) && this.q1 != null) {
                    uv0 uv0Var = new uv0(this, (byte) 9);
                    Context X = ul.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    ((ujb) this.q1).h(new z86(n.b(), this.c2, null, X, uv0Var));
                    return;
                }
                return;
            } else if (i == yt7.l3) {
                TL_account.RequirementToContact P2 = qh7.s1(this.c2).P2(this.b1);
                if (this.b1 >= 0 && !uic.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.f1 != z || this.h1 != ai3.j(P2)) {
                    this.f1 = z;
                    this.h1 = ai3.j(P2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == yt7.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.b1 == (-((TLRPC.ChatFull) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == yt7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (dkbVar != null && (ne6Var = dkbVar.B0) != null && ne6Var.j() == longValue) {
                    W0(false);
                    wb8 wb8Var = this.B1;
                    if (wb8Var != null) {
                        wb8Var.Q(true);
                        this.B1.F2(true);
                        b0(true);
                    }
                    rb8 rb8Var = this.l0;
                    if (rb8Var != null) {
                        ne6 ne6Var2 = rb8Var.Q;
                        if (ne6Var2 != null) {
                            j = ne6Var2.m();
                        }
                        if (rb8Var.I != j) {
                            rb8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == yt7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        zc8 zc8Var = this.q1;
        if (zc8Var == null || !((ujb) zc8Var).d.H0) {
            if (this.k1) {
                b1();
                if (this.a1 == 0) {
                    if (!this.e2) {
                        this.e2 = true;
                        ((ujb) this.q1).j();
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
            TL_stories.PeerStories peerStories = dkbVar.Q0;
            if (peerStories != null) {
                this.s1.U(peerStories, true);
            } else {
                long j2 = this.b1;
                if (j2 != 0) {
                    vdb vdbVar = this.s1;
                    TL_stories.PeerStories x = vdbVar.x(j2);
                    if (x == null) {
                        x = vdbVar.y(j2);
                        z2 = true;
                    }
                    vdbVar.U(x, z2);
                }
            }
            c8 c8Var = this.S0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.s1.L(this.b1) && this.o1.e && !fma.b()) {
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
        yx1 yx1Var;
        Canvas canvas2;
        zn znVar;
        zn znVar2;
        d1();
        if (this.d1 && (znVar2 = this.q0) != null) {
            znVar2.setBounds(0, 0, getMeasuredWidth(), ul.M(40.0f));
        }
        if (this.d1 && (znVar = this.r0) != null) {
            znVar.setBounds(0, 0, getMeasuredWidth(), ul.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.U2;
        LinearLayout linearLayout = this.o0;
        ec8 ec8Var = this.d0;
        if (z) {
            float measuredWidth = (ec8Var.getMeasuredWidth() / 2.0f) + ec8Var.getX() + linearLayout.getX();
            float measuredHeight = (ec8Var.getMeasuredHeight() / 2.0f) + ec8Var.getY() + linearLayout.getY();
            int M = ul.M(24.0f);
            float f = M / 2.0f;
            float T1 = ul.T1(this.W2, measuredWidth - f, n63.g.getInterpolation(this.V2));
            float T12 = ul.T1(this.X2, measuredHeight - f, this.V2);
            int W1 = ul.W1(this.V2, this.Y2, M);
            if (this.P2) {
                jm jmVar = this.O2;
                if (jmVar != null) {
                    float f2 = W1;
                    jmVar.setBounds((int) T1, (int) T12, (int) (T1 + f2), (int) (T12 + f2));
                    this.O2.draw(canvas);
                }
            } else {
                float f3 = W1;
                ImageReceiver imageReceiver = this.N2;
                imageReceiver.i0(T1, T12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.Q2) {
            float measuredWidth2 = (ec8Var.getMeasuredWidth() / 2.0f) + ec8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (ec8Var.getMeasuredHeight() / 2.0f) + ec8Var.getY() + linearLayout.getY();
            int M2 = ul.M(120.0f);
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
                lm lmVar = this.M2;
                if (lmVar != null) {
                    float f8 = M2 / 2.0f;
                    lmVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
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
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            yx1 yx1Var2 = wb8Var.n2;
            yx1 yx1Var3 = wb8Var.o2;
            if (wb8Var.getAlpha() != 0.0f && (yx1Var = wb8Var.f1) != null && yx1Var.getParent() != null && wb8Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(wb8Var.f1.getX() + yx1Var2.getX() + yx1Var3.getX() + wb8Var.getX(), wb8Var.f1.getY() + yx1Var2.getY() + yx1Var3.getY() + wb8Var.getY());
                if (wb8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, wb8Var.getMeasuredWidth(), wb8Var.getMeasuredHeight(), (int) (wb8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                wb8Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ib9 ib9Var;
        ib9 ib9Var2;
        q35 q35Var;
        float M;
        float f;
        if (view == this.D2) {
            canvas.save();
            canvas.clipRect(0.0f, this.D2.getY(), getMeasuredWidth(), this.D2.getY() + this.D2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        wb8 wb8Var = this.B1;
        Paint paint = this.N1;
        ec8 ec8Var = this.d0;
        bd8 bd8Var = this.X0;
        if (view == wb8Var) {
            float f2 = this.Q1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            cd8 cd8Var = this.o1;
            if (i > 0 && !cd8Var.f) {
                bd8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), bd8Var.l);
            }
            RectF rectF = bd8Var.h;
            RectF rectF2 = bd8Var.i;
            RectF rectF3 = bd8Var.j;
            rectF.set(this.B1.getX(), this.B1.getY() + this.B1.getAnimatedTop() + ul.M(1.33f), this.B1.getX() + this.B1.getMeasuredWidth(), this.B1.getY() + this.B1.getMeasuredHeight());
            float M2 = ul.M(40.0f);
            if (!cd8Var.f) {
                if (this.s2) {
                    M2 += ul.M(46.0f);
                }
                if (this.t2 && this.d1) {
                    M2 += ul.M(46.0f);
                }
                if (ec8Var != null && ec8Var.getVisibility() == 0) {
                    M2 = (M2 - ul.M(40.0f)) + ec8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = ul.M(46.0f);
                M2 = ul.M(46.0f);
                mo7 mo7Var = this.A1;
                if (mo7Var != null && mo7Var.getVisibility() == 0) {
                    M2 += ul.M(46.0f);
                }
            }
            rectF2.set(ul.M(10.0f) + M, ((this.B1.getY() + this.B1.getMeasuredHeight()) - ul.M(5.0f)) - ul.M(38.0f), (getMeasuredWidth() - ul.M(10.0f)) - M2, (this.B1.getY() + this.B1.getMeasuredHeight()) - ul.M(5.0f));
            this.B1.setTranslationX((1.0f - this.Q1) * M);
            if (this.B1.getMeasuredHeight() > ul.M(50.0f)) {
                f = ((1.0f - this.Q1) * (this.B1.getMeasuredHeight() - ul.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.B1.getEditField().setTranslationY(xg4.A(1.0f, this.Q1, -ul.M(2.0f), f));
            float M3 = ul.M(50.0f) / 2.0f;
            ul.X1(this.Q1, rectF2, bd8Var.h, rectF3);
            lm0 lm0Var = this.L1;
            if (lm0Var != null) {
                lm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                lm0Var.s(M3);
                lm0Var.setAlpha((int) ((1.0f - this.D3) * (1.0f - this.R1) * 255.0f * getHideInterfaceAlpha()));
                lm0Var.draw(canvas);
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
        } else if (wb8Var != null && wb8Var.U0(view)) {
            float M4 = ul.M(30.0f);
            RectF rectF4 = bd8Var.k;
            RectF rectF5 = bd8Var.k;
            rectF4.set(0.0f, view.getY() + ul.M(1.0f), getWidth(), ul.M(20.0f) + getHeight());
            this.A3.rewind();
            this.A3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.A3);
            lm0 lm0Var2 = this.M1;
            if (lm0Var2 != null) {
                lm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                lm0Var2.t(M4, M4, M4, M4);
                lm0Var2.setAlpha(255);
                lm0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.F1 && this.B1 != null) {
                view.setTranslationY(((this.B1.getY() + this.B1.getAnimatedTop()) + (-ib9Var.getMeasuredHeight())) - ul.M(18.0f));
            } else {
                if (view == this.R2) {
                    view.setTranslationY((this.o0.getY() + (ec8Var.getY() + (-(ib9Var2.getMeasuredHeight() - this.R2.getPaddingBottom())))) - ul.M(18.0f));
                } else {
                    kc8 kc8Var = this.C0;
                    if (view == kc8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (q35Var = this.g3) != null && !q35Var.r) {
                        RecordingCanvas h = q35Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(qo2.f(0.2f, -16777216, -1));
                        h.translate(kc8Var.getX(), kc8Var.getY());
                        view.draw(h);
                        q35Var.i();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.x1 == null && getContext() != null) {
            xo2 xo2Var = new xo2(getContext(), this.h3);
            this.x1 = xo2Var;
            xo2Var.setOnClickListener(new lb8(this, (byte) 5));
            addView(this.x1, n0f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        b83 b83Var = this.b0;
        wb8 wb8Var = new wb8(this, ul.X(getContext()), this, new tv0(b83Var, (byte) 4));
        this.B1 = wb8Var;
        fw3 editField = wb8Var.getEditField();
        editField.getClass();
        xv3 xv3Var = new xv3(editField, (byte) 0);
        editField.u0 = xv3Var;
        xv3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        xv3 xv3Var2 = new xv3(editField, (byte) 1);
        editField.v0 = xv3Var2;
        xv3Var2.b = 5;
        xv3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.B1.getEditField().setScaleX(0.0f);
        this.B1.setOverrideKeyboardAnimation(true);
        this.B1.setClipChildren(false);
        this.B1.setDelegate(new xb8(this));
        setDelegate(this.B1);
        wb8 wb8Var2 = this.B1;
        wb8Var2.i6 = false;
        wb8Var2.j6 = true;
        if (this.o1.f) {
            wb8Var2.F1(false, false, false);
        } else {
            wb8Var2.F1(true, true, false);
        }
        this.B1.updateColors();
        wb8 wb8Var3 = this.B1;
        wb8Var3.k6 = true;
        addView(wb8Var3, n0f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.n3 != null) {
            this.B1.F2(false);
        }
        this.B1.v3 = this.Z1;
        f40 f40Var = this.m2;
        ((ArrayList) f40Var.g).add(this.C0);
        ((ArrayList) f40Var.g).add(this);
        if (this.A0) {
            this.B1.i1();
        }
        b0(false);
        if (u0()) {
            this.B1.setVisibility(8);
        }
        b12 b12Var = new b12(getContext(), b83Var, this.h3, this.f3);
        this.C1 = b12Var;
        b12Var.setOnClickListener(new ib8(this, (byte) 2));
        addView(this.C1, n0f.e(57, 300, 85));
        this.C1.setVisibility(8);
        this.B1.setSideButtonsForAttach(this.C1);
        this.i0 = getChildCount();
    }

    public final void g0() {
        if (this.J1 != null) {
            return;
        }
        vfb vfbVar = new vfb(getContext(), this.b0);
        this.J1 = vfbVar;
        vfbVar.setOnClickListener(new lb8(this, (byte) 7));
        this.J1.setAlpha(0.0f);
        this.J1.setVisibility(8);
        addView(this.J1, n0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        kc8 kc8Var = this.C0;
        Bitmap createBitmap = Bitmap.createBitmap(kc8Var.getWidth(), kc8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.j1;
    }

    public vdb getStoriesController() {
        return qh7.s1(this.c2).O1();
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
            mo7 mo7Var = new mo7(getContext(), this.h3);
            this.A1 = mo7Var;
            mo7Var.setOnClickListener(new lb8(this, (byte) 9));
            mo7 mo7Var2 = this.A1;
            ne6 ne6Var = ne6.N;
            boolean z2 = true;
            if (ne6Var != null && ne6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            mo7Var2.b(z, false);
            mo7 mo7Var3 = this.A1;
            ne6 ne6Var2 = ne6.N;
            if (ne6Var2 != null && !ne6Var2.G) {
                z2 = false;
            }
            mo7Var3.a(z2, false);
            addView(this.A1, n0f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.z1 == null && getContext() != null) {
            this.y1 = new n18(getContext(), this.c2);
            o18 o18Var = new o18(getContext(), this.y1, this.h3);
            this.z1 = o18Var;
            o18Var.setOnClickListener(new lb8(this, (byte) 10));
            this.z1.setOnLongClickListener(new nb8(this, (byte) 1));
            addView(this.z1, n0f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.y1, n0f.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        imageView.setImageResource(2131231983);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.H1 = textView;
        textView.setTextColor(-8026747);
        this.H1.setTextSize(1, 16.0f);
        TextView textView2 = this.H1;
        if (this.e1) {
            i = 2131744261;
        } else {
            i = 2131744089;
        }
        textView2.setText(fg6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.I1 = textView3;
        textView3.setTextColor(-1);
        this.I1.setTextSize(1, 12.0f);
        TextView textView4 = this.I1;
        int M = ul.M(40.0f);
        textView4.setBackground(svb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.I1.setGravity(17);
        b7f.a(this.I1);
        this.I1.setText(fg6.M0(2131744088, null));
        this.I1.setPadding(ul.M(7.0f), 0, ul.M(7.0f), 0);
        this.G1.addView(imageView, n0f.t(22, 22, 16, 12, 1, 4, 0));
        this.G1.addView(this.H1, n0f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.G1.addView(this.I1, n0f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.B1.addView(this.G1, n0f.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.B2 != null) {
            return;
        }
        zb zbVar = new zb(getContext(), (byte) 29);
        this.B2 = zbVar;
        zbVar.setTextSize(1, 14.0f);
        this.B2.setTextColor(qo2.f(0.5f, -16777216, -1));
        this.B2.setGravity(19);
        this.B2.setText(fg6.M0(2131744087, null));
        addView(this.B2, n0f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.w1 != null) {
            return;
        }
        ec8 ec8Var = new ec8(this, getContext(), (byte) 0);
        this.w1 = ec8Var;
        ec8Var.setClickable(true);
        addView(this.w1, n0f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        e91 e91Var = new e91(this, getContext());
        this.f2 = e91Var;
        e91Var.setOnClickListener(new lb8(this, (byte) 8));
        this.w1.addView(this.f2, n0f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        s02 s02Var = new s02((byte) 1, getContext(), false);
        this.b2 = s02Var;
        s02Var.setAvatarsTextSize(ul.M(18.0f));
        this.w1.addView(this.b2, n0f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.a2 = textView;
        textView.setTextSize(1, 14.0f);
        this.a2.setTextColor(-1);
        this.w1.addView(this.a2, n0f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.X0.s);
        e91 e91Var2 = this.f2;
        int M = ul.M(15.0f);
        int o = qo2.o(-1, 120);
        e91Var2.setBackground(svb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(svb.N(qo2.o(-1, 120), -ul.M(2.0f), -ul.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.o1.f) {
            boolean p = uic.h(this.c2).p();
            b83 b83Var = this.b0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, fg6.M0(2131744486, null), false, b83Var).setOnClickListener(new lb8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232177);
            drawable.setColorFilter(new PorterDuffColorFilter(qo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            sb8 sb8Var = new sb8(getContext().getDrawable(2131232389), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, fg6.M0(2131744486, null), false, b83Var);
            c.setOnClickListener(new lb8(this, (byte) 13));
            c.setIcon(sb8Var);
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
        textView.setTypeface(ul.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(fg6.M0(2131744049, null));
        int i = svb.G6;
        b83 b83Var = this.b0;
        qwb.X(textView, i, b83Var);
        TextView textView2 = new TextView(getContext());
        b7f.a(textView2);
        textView2.setText(fg6.M0(2131754215, null));
        int i2 = svb.Hi;
        qwb.X(textView2, i2, b83Var);
        textView2.setPadding(ul.M(16.0f), ul.M(12.0f), ul.M(16.0f), ul.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(ul.o());
        textView2.setTextSize(1, 15.0f);
        int M = ul.M(8.0f);
        int i3 = svb.Di;
        int w0 = svb.w0(i3, b83Var);
        int o = qo2.o(svb.w0(i2, b83Var), 30);
        kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
        mwb M2 = qwb.M(i3);
        mwb g = qwb.g(i2, 30);
        textView2.setBackground(i0);
        qwb.j(textView2, i0, M2, g, b83Var);
        textView2.setOnClickListener(new lb8(this, (byte) 6));
        linearLayout.addView(textView, n0f.o(-1, -2));
        linearLayout.addView(textView2, n0f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, n0f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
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
        String M0 = fg6.M0(i, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        if (u0()) {
            i2 = 2131751523;
        } else {
            i2 = 2131751446;
        }
        wdVar.U = fg6.M0(i2, null);
        alertDialog$Builder.j(fg6.M0(2131751556, null), new ib8(this, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new hb8((byte) 1));
        ((ujb) this.q1).h(wdVar);
        wdVar.k();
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
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            wb8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i < arrayList.size()) {
                ((qa9) arrayList.get(i)).b(true);
                i++;
            } else {
                yt7.f(this.c2).b(this, yt7.V);
                yt7.f(this.c2).b(this, yt7.H2);
                yt7.f(this.c2).b(this, yt7.A5);
                yt7.f(this.c2).b(this, yt7.p3);
                yt7.f(this.c2).b(this, yt7.C5);
                yt7.f(this.c2).b(this, yt7.I5);
                yt7.f(this.c2).b(this, yt7.e3);
                yt7.f(this.c2).b(this, yt7.l3);
                yt7.f(this.c2).b(this, yt7.E);
                yt7.e().b(this, yt7.n4);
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
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            wb8Var.h1();
        }
        jm jmVar = this.O2;
        if (jmVar != null) {
            jmVar.o(this);
            this.O2 = null;
        }
        lm lmVar = this.M2;
        if (lmVar != null) {
            lmVar.d(this);
            this.M2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i < arrayList.size()) {
                ((qa9) arrayList.get(i)).b(false);
                i++;
            } else {
                yt7.f(this.c2).n(this, yt7.V);
                yt7.f(this.c2).n(this, yt7.H2);
                yt7.f(this.c2).n(this, yt7.A5);
                yt7.f(this.c2).n(this, yt7.p3);
                yt7.f(this.c2).n(this, yt7.C5);
                yt7.f(this.c2).n(this, yt7.I5);
                yt7.f(this.c2).n(this, yt7.e3);
                yt7.f(this.c2).n(this, yt7.l3);
                yt7.f(this.c2).n(this, yt7.E);
                yt7.e().n(this, yt7.n4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.X0.d.setBounds(0, 0, getMeasuredWidth(), ul.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Q1 = -1.0f;
        this.v2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        ne6 ne6Var;
        TLRPC.Peer l;
        long e = uic.h(this.c2).e();
        int i = (this.b1 > 0L ? 1 : (this.b1 == 0L ? 0 : -1));
        dkb dkbVar = this.j0;
        if (i < 0) {
            ne6 ne6Var2 = dkbVar.B0;
            if (ne6Var2 != null && z) {
                TLRPC.Peer l2 = ne6Var2.l();
                TLRPC.Chat M0 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
                if (dkbVar.B0.o() || se2.w(14, M0)) {
                    if (l2 == null || this.b1 == ai3.n(l2) || ai3.n(l2) == uic.h(this.c2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (dkbVar != null && (ne6Var = dkbVar.B0) != null && ne6Var.o()) {
            if (!z || (l = dkbVar.B0.l()) == null || this.b1 == ai3.n(l) || ai3.n(l) == e || this.b1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        f40 f40Var = this.m2;
        if (((ay) f40Var.e) != null) {
            if (((SurfaceView) f40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    ul.z0((SurfaceView) f40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) f40Var.f;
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
        kc8 kc8Var = this.C0;
        canvas.scale(i / kc8Var.getMeasuredWidth(), i2 / kc8Var.getMeasuredHeight());
        this.E0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(mhb mhbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        zc8 zc8Var = this.q1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        ohb ohbVar = new ohb(context, i, this.b0);
        ohbVar.M0(mhbVar);
        os1 os1Var = ohbVar.h1;
        if (os1Var != null) {
            for (View view : os1Var.getViewPages()) {
                if (view instanceof jhb) {
                    ((jhb) view).f(false);
                }
            }
        }
        ohbVar.G0(true);
        ohbVar.J1 = new ir6(this, storyItem, (byte) 27);
        ((ujb) zc8Var).h(ohbVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.c2 = i;
        this.s1 = qh7.s1(i).g0;
        this.K0.b = i;
        ib9 ib9Var = this.F1;
        if (ib9Var != null) {
            ib9Var.setCurrentAccount(i);
            this.F1.m(null, null, true);
        }
        ib9 ib9Var2 = this.R2;
        if (ib9Var2 != null) {
            ib9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(zc8 zc8Var) {
        this.q1 = zc8Var;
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
                q97 q97Var = this.v3;
                if (z) {
                    ul.r(q97Var);
                    ul.f3(q97Var, 250L);
                    return;
                }
                ul.r(q97Var);
                dkb dkbVar = ((ujb) this.q1).d;
                dkbVar.l1 = true;
                dkbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            am amVar = this.E0;
            if (z) {
                amVar.x0();
                amVar.u0 = false;
            } else {
                amVar.w0(false);
                amVar.u0 = true;
            }
            this.x0 = 0L;
            this.C0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        kc8 kc8Var = this.C0;
        float x2 = view.getX() + kc8Var.getX() + x;
        float y = view.getY() + kc8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        odb odbVar;
        dkb dkbVar = this.j0;
        if (dkbVar != null && (odbVar = dkbVar.O0) != null && odbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        TLRPC.User X1;
        if (u0() && (X1 = qh7.s1(this.c2).X1(Long.valueOf(this.j0.O0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.D3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-ul.M(8.0f)) * this.D3;
        ad8 ad8Var = this.O0;
        ad8Var.setTranslationY(f2);
        ad8Var.setAlpha(1.0f - this.D3);
        float f3 = (-ul.M(8.0f)) * this.D3;
        ImageView imageView = this.T;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.D3);
        float f4 = (-ul.M(8.0f)) * this.D3;
        ImageView imageView2 = this.U;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.D3);
        float f5 = (-ul.M(8.0f)) * this.D3;
        b6 b6Var = this.V;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.D3) * this.E2);
        ec8 ec8Var = this.w1;
        if (ec8Var != null) {
            ec8Var.setTranslationY(ul.M(8.0f) * this.D3);
            this.w1.setAlpha(1.0f - this.D3);
        }
        phb phbVar = this.c0;
        if (phbVar != null) {
            phbVar.setTranslationY((-ul.M(8.0f)) * this.D3);
            phbVar.setAlpha(1.0f - this.D3);
        }
        this.k0.setAlpha(1.0f - this.D3);
        zc8 zc8Var = this.q1;
        if (zc8Var == null) {
            f = 0.0f;
        } else {
            f = ((ujb) zc8Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        ec8 ec8Var2 = this.d0;
        if (ec8Var2 != null) {
            ec8Var2.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.n0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ec8 ec8Var3 = this.p0;
        if (ec8Var3 != null) {
            ec8Var3.setAlpha((1.0f - this.D3) * (1.0f - f) * hideInterfaceAlpha);
        }
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            wb8Var.setAlpha(1.0f - this.D3);
            invalidate();
        }
        this.C0.invalidate();
    }

    public final void y0(wb9 wb9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        cd8 cd8Var = this.o1;
        TL_stories.StoryItem storyItem = cd8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && wb9Var == null) {
            V();
            this.s1.i0(this.b1, cd8Var.a, null);
        } else if (wb9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(this.c2).r.get("❤");
            if (tL_availableReaction != null) {
                this.P2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = sb9.a();
                sr5 b = sr5.b(document);
                ImageReceiver imageReceiver = this.L2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.Q2 = true;
                this.s1.i0(this.b1, cd8Var.a, wb9.c(tL_availableReaction));
            }
        } else {
            V();
            this.s1.i0(this.b1, cd8Var.a, wb9Var);
        }
        TL_stories.StoryItem storyItem2 = cd8Var.a;
        ec8 ec8Var = this.d0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.e0.setReaction(wb9.d(reaction));
            ec8Var.setContentDescription(fg6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.e0.setReaction(null);
            ec8Var.setContentDescription(fg6.M0(2131754846, null));
            z2 = false;
        }
        if (this.d1 && z) {
            TL_stories.StoryItem storyItem3 = cd8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = cd8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = cd8Var.a;
        zb9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        ne6 ne6Var;
        boolean z;
        if (this.n3 == null) {
            dkb dkbVar = this.j0;
            if (dkbVar != null && (ne6Var = dkbVar.B0) != null) {
                TLRPC.GroupCall groupCall = ne6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = qh7.s1(this.c2).L1(this.b1, true);
            this.n3 = L1;
            wb8 wb8Var = this.B1;
            if (wb8Var != null && L1 != null) {
                wb8Var.F2(true);
            }
        }
    }
}
