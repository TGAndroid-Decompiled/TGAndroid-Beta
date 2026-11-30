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
public abstract class t98 extends rqa implements hq7 {
    public static final int U3 = 0;
    public final d98 A0;
    public boolean A1;
    public int A2;
    public long A3;
    public final h88 B0;
    public int B1;
    public boolean B2;
    public long B3;
    public final View C0;
    public int C1;
    public final c30 C2;
    public boolean C3;
    public final ImageView D0;
    public int D1;
    public final pn D2;
    public TLRPC.TL_channels_sendAsPeers D3;
    public final LinearLayout E0;
    public final s98 E1;
    public final mm E2;
    public final a88 E3;
    public final u88 F0;
    public final ep F1;
    public final mm F2;
    public int F3;
    public hn G0;
    public p98 G1;
    public float G2;
    public final a88 G3;
    public hn H0;
    public boolean H1;
    public long H2;
    public final ArrayList H3;
    public mm I0;
    public z9b I1;
    public boolean I2;
    public final ArrayList I3;
    public mm J0;
    public boolean J1;
    public boolean J2;
    public boolean J3;
    public boolean K0;
    public boolean K1;
    public boolean K2;
    public boolean K3;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final wk7 L3;
    public long M0;
    public u88 M1;
    public oi5 M2;
    public final mm M3;
    public long N0;
    public nn2 N1;
    public final nh8 N2;
    public final mm N3;
    public boolean O0;
    public ey7 O1;
    public boolean O2;
    public final mm O3;
    public boolean P0;
    public fy7 P1;
    public s88 P2;
    public float P3;
    public boolean Q0;
    public fm7 Q1;
    public FrameLayout Q2;
    private final Path Q3;
    public boolean R0;
    public m88 R1;
    public xb R2;
    public boolean R3;
    public final z88 S0;
    public yz1 S1;
    public boolean S2;
    public ValueAnimator S3;
    public final FrameLayout T0;
    public ni5 T1;
    public o88 T2;
    public float T3;
    public final nl U0;
    public ValueAnimator U1;
    public float U2;
    public final ImageReceiver V0;
    public w79 V1;
    public boolean V2;
    public final ImageReceiver W0;
    public LinearLayout W1;
    public boolean W2;
    public final ArrayList X0;
    public TextView X1;
    public boolean X2;
    public Runnable Y0;
    public TextView Y1;
    public boolean Y2;
    public final x88 Z0;
    public acb Z1;
    public boolean Z2;
    public final fw3 a1;
    public ViewPropertyAnimator a2;
    public boolean a3;
    public y6a b1;
    public final jl0 b2;
    public final ImageReceiver b3;
    public float c1;
    public final jl0 c2;
    public yl c3;
    public final rb0 d1;
    public final Paint d2;
    public final ImageReceiver d3;
    public final q98 e1;
    public int e2;
    public wl e3;
    public final bcb f1;
    public ValueAnimator f2;
    public boolean f3;
    public npf g1;
    public float g2;
    public boolean g3;
    public int h1;
    public float h2;
    public w79 h3;
    public a8 i1;
    public float i2;
    public boolean i3;
    public o98 j1;
    public int j2;
    public float j3;
    public TL_stories.PeerStories k1;
    public boolean k2;
    public boolean k3;
    public final ArrayList l1;
    public boolean l2;
    public float l3;
    public final ImageView m0;
    public final ArrayList m1;
    public boolean m2;
    public int m3;
    public final ImageView n0;
    public final r98 n1;
    public boolean n2;
    public int n3;
    public final b6 o0;
    public final tq9 o1;
    public int o2;
    public int o3;
    public final s59 p0;
    public ArrayList p1;
    public final int p2;
    public a88 p3;
    public final ImageView q0;
    public int q1;
    public TextView q2;
    public float q3;
    public final j63 r0;
    public long r1;
    public pz1 r2;
    public boolean r3;
    public final vdb s0;
    public boolean s1;
    public int s2;
    public wz6 s3;
    public final u88 t0;
    public boolean t1;
    public int t2;
    public a8 t3;
    public dab u0;
    public boolean u1;
    public boolean u2;
    public a8 u3;
    public ni5 v0;
    public boolean v1;
    public b81 v2;
    public final ll0 v3;
    public ni5 w0;
    public boolean w1;
    public boolean w2;
    public final j15 w3;
    public ni5 x0;
    public long x1;
    public float x2;
    public final cl0 x3;
    public int y0;
    public final float y1;
    public g41 y2;
    public TL_stories.TL_premium_boostsStatus y3;
    public final jgb z0;
    public int z1;
    public r z2;
    public yg1 z3;

    public t98(Context context, final jgb jgbVar, r98 r98Var, j63 j63Var) {
        super(context, null);
        this.R0 = true;
        this.X0 = new ArrayList();
        this.h1 = -5;
        this.y1 = 1.0f;
        s98 s98Var = new s98(this);
        this.E1 = s98Var;
        this.g2 = -1.0f;
        this.h2 = -1.0f;
        this.i2 = -1.0f;
        this.p2 = ConnectionsManager.generateClassGuid();
        this.E2 = new mm(this);
        this.F2 = new mm(this);
        nh8 nh8Var = new nh8();
        this.N2 = nh8Var;
        this.U2 = 1.0f;
        this.E3 = new a88(this, (byte) 0);
        this.G3 = new a88(this, (byte) 1);
        this.H3 = new ArrayList();
        this.I3 = new ArrayList();
        this.L3 = new wk7(this, (byte) 6);
        this.M3 = new mm(this);
        this.N3 = new mm(this);
        this.O3 = new mm(this);
        this.Q3 = new Path();
        nh8Var.E = new zh4(this, (byte) 22);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.C2 = obj;
        this.D2 = new pn((int[]) null);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        nl nlVar = new nl(this, (byte) 5);
        this.U0 = nlVar;
        nlVar.B0 = false;
        nlVar.A1 = true;
        nlVar.y = true;
        nlVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b3 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.d3 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.V0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.W0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        nlVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.d1 = new rb0((trb) null);
        this.z0 = jgbVar;
        this.n1 = r98Var;
        this.F1 = r98Var.g;
        this.I1 = ef7.s1(wec.t0).O1();
        r98Var.l.setColor(-16777216);
        this.d2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.r0 = j63Var;
        setClipChildren(false);
        x88 x88Var = new x88(this, context, this.S0, j63Var, jgbVar);
        this.Z0 = x88Var;
        cl0 cl0Var = new cl0(j63Var, xrb.Je, 0.8f);
        this.x3 = cl0Var;
        g15 g15Var = new g15();
        g15Var.a(fn2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && qia.e()) {
            j15 j15Var = new j15(g15Var);
            this.w3 = j15Var;
            j15Var.l(hl.M(8.0f));
            g15Var = j15Var;
        } else {
            this.w3 = null;
        }
        xmc xmcVar = new xmc(this);
        ll0 ll0Var = new ll0(g15Var, g15Var, g15Var);
        ll0Var.h = xmcVar;
        ll0Var.i = this;
        this.v3 = ll0Var;
        this.b2 = ll0Var.c(this, cl0Var, false);
        jl0 c = ll0Var.c(this, cl0Var, false);
        this.c2 = c;
        c.v(hl.M(32.0f));
        z88 z88Var = new z88(this, context, r98Var, jgbVar);
        this.S0 = z88Var;
        z88Var.setClipChildren(false);
        this.a1 = new fw3(this.s2, z88Var);
        z88Var.addView(x88Var, rwe.c(-1.0f, -1));
        d98 d98Var = new d98(this, getContext(), jgbVar.E, jgbVar, j63Var);
        this.A0 = d98Var;
        d98Var.b0.setOnClickListener(new b88(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setImageDrawable(r98Var.m);
        int M = hl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new b88(this, (byte) 2));
        imageView.setContentDescription(xd6.M0(2131745179, null));
        c3f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(r98Var.n);
        imageView2.setPadding(M, M, M, M);
        u88 u88Var = new u88(this, getContext(), (byte) 1);
        this.F0 = u88Var;
        hn hnVar = this.H0;
        if (hnVar != null) {
            hnVar.setCallback(u88Var);
        }
        u88Var.setWillNotDraw(false);
        u88Var.setOnClickListener(new b88(this, (byte) 3));
        u88 u88Var2 = new u88(this, getContext(), (byte) 2);
        this.t0 = u88Var2;
        hn hnVar2 = this.G0;
        if (hnVar2 != null) {
            hnVar2.setCallback(u88Var2);
        }
        u88Var2.setWillNotDraw(false);
        u88Var2.setOnClickListener(new b88(this, (byte) 4));
        u88Var2.setOnLongClickListener(new v0(this, jgbVar, (byte) 4));
        dab dabVar = new dab(context, r98Var);
        this.u0 = dabVar;
        dabVar.setPadding(M, M, M, M);
        u88Var2.addView(this.u0, rwe.e(40, 40, 3));
        u88Var.addView(imageView2, rwe.e(40, 40, 3));
        c3f.b(u88Var2, 0.3f, 5.0f);
        c3f.b(u88Var, 0.3f, 5.0f);
        nlVar.A1 = true;
        nlVar.p0(z88Var);
        tq9 tq9Var = new tq9(10);
        this.o1 = tq9Var;
        z88Var.setOutlineProvider(tq9Var);
        z88Var.setClipToOutline(true);
        addView(z88Var);
        q98 q98Var = new q98(context, s98Var);
        this.e1 = q98Var;
        q98Var.setOnClickListener(new View.OnClickListener(this) {
            public final t98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                jgb jgbVar2 = jgbVar;
                t98 t98Var = this.b;
                switch (b) {
                    case 0:
                        if (t98Var.E1.h()) {
                            jgbVar2.T();
                            if (!jgb.D1) {
                                ef7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = t98Var.o0;
                            if (!jgb.D1) {
                                i = 2131748060;
                            } else {
                                i = 2131743496;
                            }
                            b6Var.setContentDescription(xd6.M0(i, null));
                            return;
                        }
                        t98Var.X0(true);
                        return;
                    default:
                        long j = wec.h(t98Var.s2).n;
                        long j2 = t98Var.r1;
                        if (j == j2) {
                            Bundle j3 = uv6.j(1, "type");
                            j3.putLong("dialog_id", t98Var.r1);
                            jgbVar2.L(new lo6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            jgbVar2.L(ProfileActivity.P2(j2));
                            return;
                        } else {
                            jgbVar2.L(cv1.fa(j2));
                            return;
                        }
                }
            }
        });
        z88Var.addView(q98Var, rwe.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.E0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, rwe.r(40, 40, 5));
        linearLayout.addView(u88Var, rwe.r(40, 40, 5));
        linearLayout.addView(u88Var2, rwe.r(40, 40, 5));
        addView(linearLayout, rwe.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageDrawable(r98Var.q);
        imageView3.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        imageView3.setBackground(xrb.f0(-1, 1, -1));
        imageView3.setContentDescription(xd6.M0(2131754834, null));
        z88Var.addView(imageView3, rwe.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.n0 = imageView4;
        imageView4.setImageDrawable(r98Var.r);
        imageView4.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        imageView4.setBackground(xrb.f0(-1, 1, -1));
        imageView4.setContentDescription(xd6.M0(2131754803, null));
        z88Var.addView(imageView4, rwe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new tt7(jgbVar, (byte) 8));
        imageView3.setOnClickListener(new nh(this, j63Var, jgbVar, context, r98Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.o0 = b6Var;
        z88Var.addView(b6Var, rwe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.p0 = imageView5;
        imageView5.setPadding(hl.M(6.0f), hl.M(6.0f), hl.M(6.0f), hl.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.q0 = imageView6;
        imageView6.setPadding(hl.M(6.0f), hl.M(6.0f), hl.M(6.0f), hl.M(6.0f));
        imageView6.setImageDrawable(r98Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        vdb vdbVar = new vdb(context);
        this.s0 = vdbVar;
        vdbVar.setOnClickListener(new b88(this, (byte) 0));
        z88Var.addView(vdbVar, rwe.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final t98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                jgb jgbVar2 = jgbVar;
                t98 t98Var = this.b;
                switch (b) {
                    case 0:
                        if (t98Var.E1.h()) {
                            jgbVar2.T();
                            if (!jgb.D1) {
                                ef7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = t98Var.o0;
                            if (!jgb.D1) {
                                i = 2131748060;
                            } else {
                                i = 2131743496;
                            }
                            b6Var2.setContentDescription(xd6.M0(i, null));
                            return;
                        }
                        t98Var.X0(true);
                        return;
                    default:
                        long j = wec.h(t98Var.s2).n;
                        long j2 = t98Var.r1;
                        if (j == j2) {
                            Bundle j3 = uv6.j(1, "type");
                            j3.putLong("dialog_id", t98Var.r1);
                            jgbVar2.L(new lo6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            jgbVar2.L(ProfileActivity.P2(j2));
                            return;
                        } else {
                            jgbVar2.L(cv1.fa(j2));
                            return;
                        }
                }
            }
        });
        this.f1 = new bcb(this, r98Var);
        z88Var.addView(d98Var, rwe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.C0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        h88 h88Var = new h88(this, context, jgbVar, jgbVar.w, view, frameLayout, jgbVar);
        this.B0 = h88Var;
        z88Var.addView(view, rwe.e(-1, 200, 87));
        z88Var.addView(h88Var, rwe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        z88Var.addView(frameLayout, rwe.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = hl.M(20.0f);
        int o = fn2.o(-1, 100);
        b6Var.setBackground(xrb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = hl.M(20.0f);
        int o2 = fn2.o(-1, 100);
        imageView3.setBackground(xrb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = hl.M(20.0f);
        int o3 = fn2.o(-1, 100);
        imageView4.setBackground(xrb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = hl.M(20.0f);
        int o4 = fn2.o(-1, 100);
        imageView.setBackground(xrb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = hl.M(20.0f);
        int o5 = fn2.o(-1, 100);
        u88Var2.setBackground(xrb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = hl.M(20.0f);
        int o6 = fn2.o(-1, 100);
        u88Var.setBackground(xrb.i0(M7, M7, M7, M7, 0, o6, o6));
        hqb hqbVar = d98Var.W;
        View m = hqbVar.m(context);
        hl.C2(m);
        addView(m);
        hqbVar.D = new wr1(this, (byte) 2);
        hqbVar.Q(this);
    }

    public static void Q0(y9b y9bVar, ImageReceiver imageReceiver, String str) {
        if (y9bVar.s) {
            imageReceiver.Y(null, null, mp5.g(y9bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(mp5.g(y9bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.s2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.E2.c;
        y7a y7aVar = this.z0.x;
        if (y7aVar == null) {
            f = 0.0f;
        } else {
            f = y7aVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        jgb jgbVar;
        if (!this.E1.f || (jgbVar = this.z0) == null || jgbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return jgbVar.B0.m();
    }

    public final boolean A0() {
        s9b s9bVar;
        jgb jgbVar = this.z0;
        if (jgbVar != null && (s9bVar = jgbVar.O0) != null && s9bVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean B0() {
        TLRPC.User X1;
        if (A0() && (X1 = ef7.s1(this.s2).X1(Long.valueOf(this.z0.O0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean C0();

    public final void D0(ValueAnimator valueAnimator) {
        float f;
        this.T3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-hl.M(8.0f)) * this.T3;
        q98 q98Var = this.e1;
        q98Var.setTranslationY(f2);
        q98Var.setAlpha(1.0f - this.T3);
        float f3 = (-hl.M(8.0f)) * this.T3;
        ImageView imageView = this.m0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.T3);
        float f4 = (-hl.M(8.0f)) * this.T3;
        ImageView imageView2 = this.n0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.T3);
        float f5 = (-hl.M(8.0f)) * this.T3;
        b6 b6Var = this.o0;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.T3) * this.U2);
        u88 u88Var = this.M1;
        if (u88Var != null) {
            u88Var.setTranslationY(hl.M(8.0f) * this.T3);
            this.M1.setAlpha(1.0f - this.T3);
        }
        vdb vdbVar = this.s0;
        if (vdbVar != null) {
            vdbVar.setTranslationY((-hl.M(8.0f)) * this.T3);
            vdbVar.setAlpha(1.0f - this.T3);
        }
        this.A0.setAlpha(1.0f - this.T3);
        p98 p98Var = this.G1;
        if (p98Var == null) {
            f = 0.0f;
        } else {
            f = ((agb) p98Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        u88 u88Var2 = this.t0;
        if (u88Var2 != null) {
            u88Var2.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.D0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        u88 u88Var3 = this.F0;
        if (u88Var3 != null) {
            u88Var3.setAlpha((1.0f - this.T3) * (1.0f - f) * hideInterfaceAlpha);
        }
        m88 m88Var = this.R1;
        if (m88Var != null) {
            m88Var.setAlpha(1.0f - this.T3);
            invalidate();
        }
        this.S0.invalidate();
    }

    public final void E0(k89 k89Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        s98 s98Var = this.E1;
        TL_stories.StoryItem storyItem = s98Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && k89Var == null) {
            b0();
            this.I1.i0(this.r1, s98Var.a, null);
        } else if (k89Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(this.s2).r.get("❤");
            if (tL_availableReaction != null) {
                this.f3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = g89.a();
                mp5 b = mp5.b(document);
                ImageReceiver imageReceiver = this.b3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.g3 = true;
                this.I1.i0(this.r1, s98Var.a, k89.c(tL_availableReaction));
            }
        } else {
            b0();
            this.I1.i0(this.r1, s98Var.a, k89Var);
        }
        TL_stories.StoryItem storyItem2 = s98Var.a;
        u88 u88Var = this.t0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.u0.setReaction(k89.d(reaction));
            u88Var.setContentDescription(xd6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.u0.setReaction(null);
            u88Var.setContentDescription(xd6.M0(2131754846, null));
            z2 = false;
        }
        if (this.t1 && z) {
            TL_stories.StoryItem storyItem3 = s98Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = s98Var.a.views;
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
        TL_stories.StoryItem storyItem4 = s98Var.a;
        n89.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        fc6 fc6Var;
        boolean z;
        if (this.D3 == null) {
            jgb jgbVar = this.z0;
            if (jgbVar != null && (fc6Var = jgbVar.B0) != null) {
                TLRPC.GroupCall groupCall = fc6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = ef7.s1(this.s2).L1(this.r1, true);
            this.D3 = L1;
            m88 m88Var = this.R1;
            if (m88Var != null && L1 != null) {
                m88Var.I2(true);
            }
        }
    }

    public final boolean G0() {
        m88 m88Var = this.R1;
        if (m88Var == null) {
            return false;
        }
        boolean z = m88Var.o3;
        if (z) {
            m88Var.h2();
        }
        hl.e3(new a88(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        g88 g88Var;
        nx0 nx0Var;
        int i;
        long j2;
        ef7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.R1.getTextWithEntities();
        long e = wec.h(this.s2).e();
        TLRPC.Peer l = this.z0.B0.l();
        if (l != null) {
            e = ig3.n(l);
        }
        Context context = getContext();
        int i2 = this.s2;
        String r = ig3.r(i2, this.r1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.A3;
        g88 g88Var2 = new g88(this, (byte) 0);
        j63 j63Var = new j63();
        nx0 nx0Var2 = new nx0(1, (trb) j63Var, context, false);
        nx0Var2.J();
        nx0Var2.w0 = false;
        LinearLayout i3 = jl9.i(context, 1);
        nx0Var2.O = i3;
        int[] iArr = ef7.s1(i2).U3;
        CharSequence j0 = a77.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            g88Var = g88Var2;
            nx0Var = nx0Var2;
            i = ((hm[]) spannable.getSpans(0, j0.length(), hm.class)).length + ((yv3[]) spannable.getSpans(0, j0.length(), yv3.class)).length;
        } else {
            j = j3;
            g88Var = g88Var2;
            nx0Var = nx0Var2;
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
            if (i <= iArr2[i4 + 3] && j0.length() <= i6) {
                max = Math.max(max, i5);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View d51Var = new d51(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        qb6 qb6Var = new qb6(i2, context, true);
        LinearLayout i7 = jl9.i(context, 0);
        zc zcVar = new zc(context, xd6.M0(2131748560, null), j63Var);
        i7.addView(zcVar, rwe.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        zc zcVar2 = new zc(context, xd6.M0(2131748561, null), j63Var);
        i7.addView(zcVar2, rwe.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        zc zcVar3 = new zc(context, xd6.M0(2131748562, null), j63Var);
        i7.addView(zcVar3, rwe.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        fi5 fi5Var = new fi5(context, j63Var, r6);
        g88 g88Var3 = g88Var;
        ngc[] ngcVarArr = {new ei5(jArr, d51Var, new gn2[1], obj, qb6Var, i2, zcVar, zcVar2, zcVar3, fi5Var, new boolean[]{true}, (byte) 0)};
        qb6Var.set(obj);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ef7.s1(i2).l4.U2.f();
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
        if (arrayList.isEmpty() || ((Integer) b00.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        fi5Var.f0 = iArr5;
        fi5Var.setValue((int) jArr[0]);
        i3.addView(fi5Var, rwe.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        ngcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, rwe.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = xrb.j5;
        TextView b = r4f.b(context, 20.0f, i12, true, j63Var);
        jl9.p(b, 17, null, 2131748557);
        i3.addView(b, rwe.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = r4f.b(context, 14.0f, i12, false, j63Var);
        b2.setGravity(17);
        jl9.q(null, null, 2131748558, new Object[]{r}, b2);
        i3.addView(b2, rwe.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(qb6Var, rwe.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(d51Var, rwe.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        nx0Var.show();
        d51Var.setOnClickListener(new dy4(g88Var3, jArr, nx0Var, (byte) 4));
    }

    public final void I0() {
        s98 s98Var = this.E1;
        if (s98Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = s98Var.a.id;
        tL_stories_exportStoryLink.peer = ef7.s1(this.s2).j1(this.r1);
        ConnectionsManager.getInstance(this.s2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void J0() {
        if (this.R1 == null) {
            return;
        }
        j0();
        this.y2.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        this.y2.u1(-1, true);
        g41 g41Var = this.y2;
        g41Var.T1 = this.r1;
        g41Var.a1();
        this.y2.V0().setText(this.R1.getFieldText());
        ((agb) this.G1).h(this.y2);
    }

    public final void K0() {
        Bundle bundle = new Bundle();
        long j = this.r1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = ef7.s1(this.s2).S0(this.r1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.z0.L(new cv1(bundle));
    }

    public final void L0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t98.L0(long):void");
    }

    public final void M0() {
        s98 s98Var = this.E1;
        TL_stories.StoryItem storyItem = s98Var.a;
        if ((storyItem == null && s98Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = s98Var.f();
        boolean z = s98Var.e;
        if (f != null && f.exists()) {
            MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new sa((byte) 4, this, z));
            return;
        }
        V0();
    }

    public final void N0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t98.N0(android.net.Uri):void");
    }

    public final void O0(long j, boolean z) {
        int i;
        int i2;
        s98 s98Var;
        if (this.A1 != z) {
            this.A1 = z;
            s59 s59Var = this.p0;
            int i3 = 0;
            if (z) {
                if (this.z0.a && Build.VERSION.SDK_INT < 33) {
                    jgb jgbVar = ((agb) this.G1).d;
                    jgbVar.l1 = true;
                    jgbVar.U();
                    wk7 wk7Var = this.L3;
                    hl.r(wk7Var);
                    hl.e3(wk7Var, 100L);
                }
                L0(j);
                d1();
                s59Var.setAnimation(this.n1.u);
                this.A1 = true;
                this.e1.a.getImageReceiver().v0(true, true);
                if (this.E1.a != null) {
                    ed4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + s98Var.a.id + " " + s98Var.d());
                }
            } else {
                f0();
                s59Var.a();
                this.b1 = null;
                this.B2 = false;
                this.E2.e(true, 0.0f);
                this.S0.invalidate();
                invalidate();
                g0();
                jgb jgbVar2 = ((agb) this.G1).d;
                jgbVar2.I0 = false;
                jgbVar2.U();
            }
            if (this.A1) {
                i = 3;
            } else {
                i = 2;
            }
            this.U0.T(i);
            if (this.A1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.V0.T(i2);
            if (this.A1) {
                i3 = 2;
            }
            this.W0.T(i3);
            if (this.s1 || this.t1) {
                z9b z9bVar = this.I1;
                long j2 = this.r1;
                boolean z2 = this.A1;
                ik6 ik6Var = z9bVar.m;
                gnc gncVar = (gnc) ik6Var.f(j2);
                if (gncVar == null) {
                    gncVar = new gnc(z9bVar.a, j2, z9bVar);
                    ik6Var.k(j2, gncVar);
                }
                gncVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.r1 != j) {
            s98 s98Var = this.E1;
            s98Var.b = null;
            s98Var.a = null;
        }
        this.r1 = j;
        this.p1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.z0.Q0;
        z9b z9bVar = this.I1;
        boolean z = true;
        if (peerStories != null) {
            z9bVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = z9bVar.x(j);
        if (x == null) {
            x = z9bVar.y(j);
        } else {
            z = false;
        }
        z9bVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.B3 && this.C3 == z2) {
            return;
        }
        this.B3 = j;
        this.C3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        q98 q98Var = this.e1;
        if (i >= 0) {
            if (this.s1 && !z2) {
                q98Var.b.l(xd6.M0(2131745361, null), false);
                q98Var.b.i(null);
                return;
            }
            TLRPC.User X1 = ef7.s1(this.s2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232820).mutate();
                mutate.setAlpha(255);
                jn2 jn2Var = new jn2(mutate, null);
                jn2Var.x = true;
                int M = hl.M(16.0f);
                int M2 = hl.M(16.0f);
                jn2Var.h = M;
                jn2Var.n = M2;
                q98Var.b.i(jn2Var);
            } else {
                q98Var.b.i(null);
            }
            if (X1 != null) {
                q98Var.b.l(bw3.m(hl.B2(wv2.p(X1)), q98Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            q98Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = ef7.s1(this.s2).M0(Long.valueOf(-j));
        ff0 ff0Var = q98Var.b;
        ff0 ff0Var2 = q98Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        ff0Var.l(hl.B2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232820).mutate();
            mutate2.setAlpha(255);
            jn2 jn2Var2 = new jn2(mutate2, null);
            jn2Var2.x = true;
            int M3 = hl.M(16.0f);
            int M4 = hl.M(16.0f);
            jn2Var2.h = M3;
            jn2Var2.n = M4;
            ff0Var2.i(jn2Var2);
            return;
        }
        ff0Var2.i(null);
    }

    public final void S0(float f, float f2, y6a y6aVar) {
        this.c1 = f;
        this.q3 = 1.0f / f2;
        if (this.b1 != y6aVar) {
            this.b1 = y6aVar;
            if (y6aVar != null) {
                ImageReceiver imageReceiver = y6aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    nl nlVar = this.U0;
                    nlVar.d0 = null;
                    nlVar.a1.setShader(null);
                    nlVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void T0(boolean z) {
        boolean z2;
        s98 s98Var = this.E1;
        if (s98Var.a != null) {
            jgb jgbVar = this.z0;
            if (jgbVar.f != null) {
                String b = s98Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    pu0 pu0Var = new pu0(this.r0, (byte) 5);
                    if (this.t1) {
                        chat = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
                    }
                    if (ef7.s1(this.s2).k5() && ((!this.t1 && !jfc.C(this.r1)) || gd2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s88 s88Var = new s88(this, jgbVar.f.getContext(), b, b, z2, pu0Var);
                    this.P2 = s88Var;
                    s88Var.d2 = true;
                    TL_stories.StoryItem storyItem = s98Var.a;
                    storyItem.dialogId = this.r1;
                    s88Var.A2 = storyItem;
                    s88Var.n2 = new bj4(this, (byte) 24);
                    ((agb) this.G1).h(s88Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
            }
        }
    }

    public final void U0() {
        z88 z88Var = this.S0;
        j63 j63Var = this.r0;
        new e31(z88Var, j63Var).t(xd6.M0(2131743480, null), j63Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = xd6.M0(2131689472, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
        idVar.U = xd6.M0(2131746937, null);
        ((agb) this.G1).h(idVar);
    }

    public final void W0(boolean z) {
        if (this.i3 != z) {
            s98 s98Var = this.E1;
            if (s98Var.a != null) {
                this.i3 = z;
                if (z) {
                    this.h3.setVisibility(0);
                }
                this.h3.setStoryItem(s98Var.a);
                jgb jgbVar = ((agb) this.G1).d;
                jgbVar.p1 = z;
                jgbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.j3;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.h3.setTransitionProgress(this.j3);
                    ofFloat.addUpdateListener(new e88(this, (byte) 1));
                    ofFloat.addListener(new j88(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(v43.g);
                    ofFloat.start();
                    return;
                }
                if (this.h3.getReactionsWindow() != null) {
                    this.h3.getReactionsWindow().e();
                }
                this.h3.animate().alpha(0.0f).setDuration(150L).setListener(new k88(this, (byte) 0)).start();
            }
        }
    }

    public final void X0(boolean z) {
        int i;
        if (this.w0 == null) {
            ni5 ni5Var = new ni5(getContext(), 1);
            ni5Var.o(1.0f, -56.0f);
            this.w0 = ni5Var;
            ni5Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
            this.S0.addView(this.w0, rwe.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        ni5 ni5Var2 = this.w0;
        if (z) {
            i = 2131744253;
        } else {
            i = 2131744103;
        }
        ni5Var2.u(xd6.M0(i, null));
        this.w0.w();
    }

    public final void Y0() {
        String str;
        w21 K;
        if (this.w1) {
            return;
        }
        if (this.u1) {
            if (this.y3 != null && this.z3 != null) {
                s66.o1(new qu0(this, (byte) 9), this.y3, this.z3, this.r1, true);
                return;
            }
            jgb jgbVar = this.z0;
            if (jgbVar != null) {
                jgbVar.k1 = true;
                jgbVar.U();
            }
            ef7.s1(this.s2).G0().a(this.r1, new g88(this, (byte) 1));
            return;
        }
        m88 m88Var = this.R1;
        int i = -this.h1;
        this.h1 = i;
        hl.B3(i, m88Var, null);
        yw0.APP_ERROR.a();
        if (this.r1 >= 0) {
            str = jfc.r(ef7.s1(this.s2).X1(Long.valueOf(this.r1)));
        } else {
            str = "";
        }
        boolean M3 = ef7.s1(this.s2).M3();
        j63 j63Var = this.r0;
        z88 z88Var = this.S0;
        if (M3) {
            K = new e31(z88Var, j63Var).Q(2131624213, 36, hl.T2(xd6.a0(null, null, 2131743405, str)));
        } else {
            K = new e31(z88Var, j63Var).K(2131624213, hl.T2(xd6.a0(null, null, 2131743405, str)), xd6.M0(2131743406, null), new a88(this, (byte) 11));
        }
        K.j();
    }

    public final boolean Z0(boolean z) {
        if (this.z0.R0) {
            z = !z;
        }
        int i = this.z1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.z1++;
                c1(false);
                return true;
            }
        } else if (i > 0) {
            this.z1 = i - 1;
            c1(false);
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        t98 currentPeerView;
        r rVar = this.z2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.r1;
        TL_stories.StoryItem storyItem = this.E1.a;
        jgb jgbVar = this.z0;
        jgbVar.getClass();
        if (j != 0 && storyItem != null) {
            jgb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.Y2 = true;
        zfb zfbVar = jgbVar.o0;
        if (zfbVar != null && (currentPeerView = zfbVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            w21 J = new e31(this.S0, this.r0).J(2131624029, xd6.M0(2131748229, null), xd6.M0(2131743196, null), 5000, false, new a88(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ef7.s1(this.s2).r0(this.r1, 0, null);
    }

    public final void a1(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.s2;
        if (i > 0) {
            TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        hl.e3(new us0(this, ef7.s1(this.s2), j, !z, str, user), 200L);
    }

    public final void b0() {
        dab dabVar = this.u0;
        dabVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new vk(dabVar, (byte) 1)).setDuration(150L).start();
        int M = hl.M(8.0f);
        dab dabVar2 = new dab(getContext(), this.n1);
        this.u0 = dabVar2;
        dabVar2.setPadding(M, M, M, M);
        this.u0.setAlpha(0.0f);
        this.u0.setScaleX(0.8f);
        this.u0.setScaleY(0.8f);
        this.u0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.t0.addView(this.u0, rwe.e(40, 40, 3));
        this.g3 = false;
    }

    public final void b1() {
        if (!ef7.s1(this.s2).k5()) {
            return;
        }
        File f = this.E1.f();
        if (f != null && f.exists()) {
            s88 s88Var = this.P2;
            if (s88Var != null) {
                s88Var.dismiss();
            }
            hl.e3(new a88(this, (byte) 8), 120L);
            return;
        }
        V0();
    }

    public final void c0(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.S3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.T3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.S3 = ofFloat;
        ofFloat.addUpdateListener(new e88(this, (byte) 2));
        this.S3.addListener(new j88(this, z, (byte) 1));
        this.S3.setDuration(420L);
        this.S3.setInterpolator(v43.h);
        this.S3.start();
    }

    public final void c1(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t98.c1(boolean):void");
    }

    public final void d0(Runnable runnable) {
        if (ef7.s1(this.s2).x2()) {
            i5.b(this.s2);
            return;
        }
        int i = qia.b0;
        if (i > 0 && this.a3) {
            int i2 = i - 1;
            qia.b0 = i2;
            qia.Q(i2);
            id idVar = new id(0, this.r0, getContext());
            idVar.setTitle(xd6.M0(2131744534, null));
            idVar.m(xd6.M0(2131744535, null));
            String M0 = xd6.M0(2131746464, null);
            td tdVar = new td(runnable, (byte) 15);
            idVar.m0 = M0;
            idVar.n0 = tdVar;
            String M02 = xd6.M0(2131752562, null);
            xr7 xr7Var = new xr7((byte) 28);
            idVar.o0 = M02;
            idVar.p0 = xr7Var;
            idVar.show();
            return;
        }
        runnable.run();
    }

    public final void d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t98.d1():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        fc6 fc6Var;
        boolean z;
        int i3 = lq7.y5;
        long j = 0;
        jgb jgbVar = this.z0;
        boolean z2 = false;
        if (i != i3 && (i != lq7.A5 || jgbVar.O0 != objArr[0])) {
            if (i == lq7.n3) {
                c1(false);
                return;
            } else if (i == lq7.l4) {
                this.A0.b0.invalidate();
                return;
            } else if (i == lq7.G5) {
                h0(true);
                return;
            } else if (i == lq7.c3) {
                wx n = ef7.s1(this.s2).O1().n();
                if (n != null && n.a(this.s2, 1) && this.G1 != null) {
                    qu0 qu0Var = new qu0(this, (byte) 9);
                    Context X = hl.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    ((agb) this.G1).h(new s66(n.b(), this.s2, null, X, qu0Var));
                    return;
                }
                return;
            } else if (i == lq7.j3) {
                TL_account.RequirementToContact P2 = ef7.s1(this.s2).P2(this.r1);
                if (this.r1 >= 0 && !wec.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.v1 != z || this.x1 != ig3.j(P2)) {
                    this.v1 = z;
                    this.x1 = ig3.j(P2);
                    c1(false);
                    h0(true);
                    return;
                }
                return;
            } else if (i == lq7.T) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.r1 == (-((TLRPC.ChatFull) obj).id)) {
                    c1(false);
                    return;
                }
                return;
            } else if (i == lq7.F2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (jgbVar != null && (fc6Var = jgbVar.B0) != null && fc6Var.j() == longValue) {
                    c1(false);
                    m88 m88Var = this.R1;
                    if (m88Var != null) {
                        m88Var.P(true);
                        this.R1.I2(true);
                        h0(true);
                    }
                    h88 h88Var = this.B0;
                    if (h88Var != null) {
                        fc6 fc6Var2 = h88Var.Q;
                        if (fc6Var2 != null) {
                            j = fc6Var2.m();
                        }
                        if (h88Var.I != j) {
                            h88Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == lq7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            } else {
                return;
            }
        }
        p98 p98Var = this.G1;
        if (p98Var == null || !((agb) p98Var).d.H0) {
            if (this.A1) {
                h1();
                if (this.q1 == 0) {
                    if (!this.u2) {
                        this.u2 = true;
                        ((agb) this.G1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.z1;
                ArrayList arrayList = this.l1;
                int size = arrayList.size();
                ArrayList arrayList2 = this.m1;
                if (i4 >= arrayList2.size() + size) {
                    this.z1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                c1(false);
                if (this.s1 || this.t1) {
                    i1(true);
                }
            }
            TL_stories.PeerStories peerStories = jgbVar.Q0;
            if (peerStories != null) {
                this.I1.U(peerStories, true);
            } else {
                long j2 = this.r1;
                if (j2 != 0) {
                    z9b z9bVar = this.I1;
                    TL_stories.PeerStories x = z9bVar.x(j2);
                    if (x == null) {
                        x = z9bVar.y(j2);
                        z2 = true;
                    }
                    z9bVar.U(x, z2);
                }
            }
            a8 a8Var = this.i1;
            if (a8Var != null) {
                ViewPropertyAnimator animate = a8Var.animate();
                if (this.I1.L(this.r1) && this.E1.e && !qia.b()) {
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
        uw1 uw1Var;
        Canvas canvas2;
        hn hnVar;
        hn hnVar2;
        j1();
        if (this.t1 && (hnVar2 = this.G0) != null) {
            hnVar2.setBounds(0, 0, getMeasuredWidth(), hl.M(40.0f));
        }
        if (this.t1 && (hnVar = this.H0) != null) {
            hnVar.setBounds(0, 0, getMeasuredWidth(), hl.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.k3;
        LinearLayout linearLayout = this.E0;
        u88 u88Var = this.t0;
        if (z) {
            float measuredWidth = (u88Var.getMeasuredWidth() / 2.0f) + u88Var.getX() + linearLayout.getX();
            float measuredHeight = (u88Var.getMeasuredHeight() / 2.0f) + u88Var.getY() + linearLayout.getY();
            int M = hl.M(24.0f);
            float f = M / 2.0f;
            float S1 = hl.S1(this.m3, measuredWidth - f, v43.g.getInterpolation(this.l3));
            float S12 = hl.S1(this.n3, measuredHeight - f, this.l3);
            int V1 = hl.V1(this.l3, this.o3, M);
            if (this.f3) {
                wl wlVar = this.e3;
                if (wlVar != null) {
                    float f2 = V1;
                    wlVar.setBounds((int) S1, (int) S12, (int) (S1 + f2), (int) (S12 + f2));
                    this.e3.draw(canvas);
                }
            } else {
                float f3 = V1;
                ImageReceiver imageReceiver = this.d3;
                imageReceiver.i0(S1, S12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.g3) {
            float measuredWidth2 = (u88Var.getMeasuredWidth() / 2.0f) + u88Var.getX() + linearLayout.getX();
            float measuredHeight2 = (u88Var.getMeasuredHeight() / 2.0f) + u88Var.getY() + linearLayout.getY();
            int M2 = hl.M(120.0f);
            if (!this.f3) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.b3;
                imageReceiver2.i0(f6, f7, f4, f4);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().v()) {
                    this.g3 = false;
                }
            } else {
                yl ylVar = this.c3;
                if (ylVar != null) {
                    float f8 = M2 / 2.0f;
                    ylVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.c3.b(canvas);
                    if (this.c3.c()) {
                        this.c3.d(this);
                        this.c3 = null;
                        this.g3 = false;
                    }
                } else {
                    this.g3 = false;
                }
            }
        }
        m88 m88Var = this.R1;
        if (m88Var != null) {
            uw1 uw1Var2 = m88Var.n2;
            uw1 uw1Var3 = m88Var.o2;
            if (m88Var.getAlpha() != 0.0f && (uw1Var = m88Var.f1) != null && uw1Var.getParent() != null && m88Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(m88Var.f1.getX() + uw1Var2.getX() + uw1Var3.getX() + m88Var.getX(), m88Var.f1.getY() + uw1Var2.getY() + uw1Var3.getY() + m88Var.getY());
                if (m88Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, m88Var.getMeasuredWidth(), m88Var.getMeasuredHeight(), (int) (m88Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                m88Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w79 w79Var;
        w79 w79Var2;
        j15 j15Var;
        float M;
        float f;
        if (view == this.T2) {
            canvas.save();
            canvas.clipRect(0.0f, this.T2.getY(), getMeasuredWidth(), this.T2.getY() + this.T2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        m88 m88Var = this.R1;
        Paint paint = this.d2;
        u88 u88Var = this.t0;
        r98 r98Var = this.n1;
        if (view == m88Var) {
            float f2 = this.g2;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            s98 s98Var = this.E1;
            if (i > 0 && !s98Var.f) {
                r98Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), r98Var.l);
            }
            RectF rectF = r98Var.h;
            RectF rectF2 = r98Var.i;
            RectF rectF3 = r98Var.j;
            rectF.set(this.R1.getX(), this.R1.getY() + this.R1.getAnimatedTop() + hl.M(1.33f), this.R1.getX() + this.R1.getMeasuredWidth(), this.R1.getY() + this.R1.getMeasuredHeight());
            float M2 = hl.M(40.0f);
            if (!s98Var.f) {
                if (this.I2) {
                    M2 += hl.M(46.0f);
                }
                if (this.J2 && this.t1) {
                    M2 += hl.M(46.0f);
                }
                if (u88Var != null && u88Var.getVisibility() == 0) {
                    M2 = (M2 - hl.M(40.0f)) + u88Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = hl.M(46.0f);
                M2 = hl.M(46.0f);
                fm7 fm7Var = this.Q1;
                if (fm7Var != null && fm7Var.getVisibility() == 0) {
                    M2 += hl.M(46.0f);
                }
            }
            rectF2.set(hl.M(10.0f) + M, ((this.R1.getY() + this.R1.getMeasuredHeight()) - hl.M(5.0f)) - hl.M(38.0f), (getMeasuredWidth() - hl.M(10.0f)) - M2, (this.R1.getY() + this.R1.getMeasuredHeight()) - hl.M(5.0f));
            this.R1.setTranslationX((1.0f - this.g2) * M);
            if (this.R1.getMeasuredHeight() > hl.M(50.0f)) {
                f = ((1.0f - this.g2) * (this.R1.getMeasuredHeight() - hl.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.R1.getEditField().setTranslationY(se4.A(1.0f, this.g2, -hl.M(2.0f), f));
            float M3 = hl.M(50.0f) / 2.0f;
            hl.W1(this.g2, rectF2, r98Var.h, rectF3);
            jl0 jl0Var = this.b2;
            if (jl0Var != null) {
                jl0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                jl0Var.s(M3);
                jl0Var.setAlpha((int) ((1.0f - this.T3) * (1.0f - this.h2) * 255.0f * getHideInterfaceAlpha()));
                jl0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.g2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (m88Var != null && m88Var.V0(view)) {
            float M4 = hl.M(30.0f);
            RectF rectF4 = r98Var.k;
            RectF rectF5 = r98Var.k;
            rectF4.set(0.0f, view.getY() + hl.M(1.0f), getWidth(), hl.M(20.0f) + getHeight());
            this.Q3.rewind();
            this.Q3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Q3);
            jl0 jl0Var2 = this.c2;
            if (jl0Var2 != null) {
                jl0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                jl0Var2.t(M4, M4, M4, M4);
                jl0Var2.setAlpha(255);
                jl0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.V1 && this.R1 != null) {
                view.setTranslationY(((this.R1.getY() + this.R1.getAnimatedTop()) + (-w79Var.getMeasuredHeight())) - hl.M(18.0f));
            } else {
                if (view == this.h3) {
                    view.setTranslationY((this.E0.getY() + (u88Var.getY() + (-(w79Var2.getMeasuredHeight() - this.h3.getPaddingBottom())))) - hl.M(18.0f));
                } else {
                    z88 z88Var = this.S0;
                    if (view == z88Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (j15Var = this.w3) != null && !j15Var.r) {
                        RecordingCanvas i2 = j15Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i2.drawColor(fn2.f(0.2f, -16777216, -1));
                        i2.translate(z88Var.getX(), z88Var.getY());
                        view.draw(i2);
                        j15Var.j();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i) {
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.u2 = false;
        this.L2 = true;
        this.r3 = false;
        this.t1 = false;
        this.u1 = false;
        long j = this.r1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        q98 q98Var = this.e1;
        rb0 rb0Var = this.d1;
        if (i4 >= 0) {
            if (j == wec.h(this.s2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.s1 = z5;
            TLRPC.User X1 = ef7.s1(this.s2).X1(Long.valueOf(this.r1));
            TL_account.RequirementToContact P2 = ef7.s1(this.s2).P2(this.r1);
            if (!wec.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.v1 = z6;
            this.x1 = ig3.j(P2);
            rb0Var.q(X1);
            q98Var.a.getImageReceiver().U(X1, rb0Var, null);
            R0(this.r1, true, false);
        } else {
            this.s1 = false;
            this.t1 = true;
            if (!this.I1.g(j)) {
                boolean z7 = g11.a;
            } else {
                this.r3 = true;
            }
            TLRPC.Chat M0 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
            boolean V = gd2.V(M0);
            this.u1 = !V;
            if (!V && ef7.s1(this.s2).N0(-this.r1) == null) {
                uh7.a0(this.s2).F0(-this.r1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.u1 && !gd2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.v1 = z;
            this.x1 = ef7.s1(this.s2).M1(this.r1);
            rb0Var.p(M0);
            q98Var.a.getImageReceiver().U(M0, rb0Var, null);
            R0(this.r1, true, false);
        }
        if (this.A1 && (this.s1 || this.t1)) {
            z9b z9bVar = this.I1;
            long j2 = this.r1;
            ik6 ik6Var = z9bVar.m;
            gnc gncVar = (gnc) ik6Var.f(j2);
            if (gncVar == null) {
                gncVar = new gnc(z9bVar.a, j2, z9bVar);
                ik6Var.k(j2, gncVar);
            }
            gncVar.b(true);
        }
        h1();
        this.z1 = i;
        if (i < 0) {
            this.z1 = 0;
        }
        this.M0 = 0L;
        this.O0 = false;
        this.y3 = null;
        this.z3 = null;
        boolean z8 = this.t1;
        z88 z88Var = this.S0;
        jgb jgbVar = this.z0;
        int i5 = 8;
        s98 s98Var = this.E1;
        if (z8) {
            r0();
            if (this.R1 == null && (this.u1 || s98Var.f)) {
                l0();
            }
            if (this.R1 != null) {
                TLRPC.Chat M02 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
                m88 m88Var = this.R1;
                if (s98Var.f || (!A0() && this.u1 && (gd2.q(M02) || gd2.s0(M02)))) {
                    i5 = 0;
                }
                m88Var.setVisibility(i5);
                m88 m88Var2 = this.R1;
                boolean z9 = s98Var.f;
                v0(true);
                m88Var2.U1(z9);
                m88 m88Var3 = this.R1;
                if (s98Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                m88Var3.b2(z4, true);
                lu3 editField = this.R1.getEditField();
                long j3 = this.r1;
                TL_stories.StoryItem storyItem = s98Var.a;
                jgbVar.getClass();
                editField.setText(jgb.x(j3, storyItem));
                this.R1.M1(this.s2, this.r1);
                this.R1.C2(M02, null);
            }
            hn hnVar = this.G0;
            j63 j63Var = this.r0;
            if (hnVar == null) {
                hn hnVar2 = new hn(false, false, false);
                this.G0 = hnVar2;
                u88 u88Var = this.t0;
                hnVar2.setCallback(u88Var);
                this.G0.u(j63Var.h(xrb.G6));
                this.G0.w(hl.M(14.0f));
                this.I0 = new mm(u88Var);
            }
            u88 u88Var2 = this.F0;
            if (u88Var2 != null && this.H0 == null) {
                hn hnVar3 = new hn(false, false, false);
                this.H0 = hnVar3;
                hnVar3.setCallback(u88Var2);
                this.H0.u(j63Var.h(xrb.G6));
                this.H0.w(hl.M(14.0f));
                this.J0 = new mm(u88Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.q1 = getStoriesCount();
            z88Var.invalidate();
            invalidate();
        } else if (this.s1) {
            r0();
            boolean z10 = s98Var.f;
            u88 u88Var3 = this.M1;
            if (z10) {
                u88Var3.setVisibility(8);
                if (this.R1 == null) {
                    l0();
                }
                this.R1.setVisibility(0);
            } else {
                u88Var3.setVisibility(0);
                m88 m88Var4 = this.R1;
                if (m88Var4 != null) {
                    m88Var4.setVisibility(8);
                }
            }
            m88 m88Var5 = this.R1;
            if (m88Var5 != null) {
                boolean z11 = s98Var.f;
                v0(true);
                m88Var5.U1(z11);
                m88 m88Var6 = this.R1;
                if (s98Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                m88Var6.b2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.p1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(jgbVar.P0));
                    if (indexOf < 0 && !this.p1.isEmpty()) {
                        if (jgbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (jgbVar.P0 < ((Integer) b00.g(1, this.p1)).intValue()) {
                            indexOf = this.p1.size() - 1;
                        }
                    }
                    this.z1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.m1.isEmpty();
                    ArrayList arrayList2 = this.l1;
                    if (!isEmpty) {
                        this.z1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.I1.f.get(this.r1)) {
                                this.z1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            c1(false);
            z88Var.invalidate();
            invalidate();
        } else {
            if (this.R1 == null) {
                l0();
            }
            if (this.v1 && this.W1 == null) {
                p0();
            }
            if (this.W1 != null) {
                if (this.v1 || this.w1) {
                    e1();
                }
                LinearLayout linearLayout = this.W1;
                if ((this.v1 && !s98Var.f) || this.w1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            acb acbVar = this.Z1;
            if (acbVar != null) {
                acbVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            m88 m88Var7 = this.R1;
            if (m88Var7 != null) {
                if (!A0() && !jfc.C(this.r1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                m88Var7.setVisibility(i2);
                m88 m88Var8 = this.R1;
                boolean z12 = s98Var.f;
                v0(true);
                m88Var8.U1(z12);
                m88 m88Var9 = this.R1;
                if (s98Var.f && !v0(true) && (this.l2 || this.R1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m88Var9.b2(z2, true);
                lu3 editField2 = this.R1.getEditField();
                long j4 = this.r1;
                TL_stories.StoryItem storyItem2 = s98Var.a;
                jgbVar.getClass();
                editField2.setText(jgb.x(j4, storyItem2));
                this.R1.M1(this.s2, this.r1);
                TLRPC.UserFull Y1 = ef7.s1(this.s2).Y1(this.r1);
                if (Y1 != null) {
                    this.R1.C2(null, Y1);
                } else {
                    ef7.s1(this.s2).f3(ef7.s1(this.s2).X1(Long.valueOf(this.r1)), this.p2, false, null);
                }
            }
            this.q1 = getStoriesCount();
            u88 u88Var4 = this.M1;
            if (u88Var4 != null) {
                u88Var4.setVisibility(8);
            }
            z88Var.invalidate();
            invalidate();
        }
        h0(false);
    }

    public final void e1() {
        int i;
        boolean z = this.w1;
        TextView textView = this.X1;
        if (z) {
            if (textView != null) {
                textView.setText(xd6.M0(2131748569, null));
            }
            TextView textView2 = this.Y1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.u1) {
                i = 2131744311;
            } else {
                i = 2131744139;
            }
            textView.setText(xd6.M0(i, null));
        }
        TextView textView3 = this.Y1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.Y1.setText(xd6.M0(2131744138, null));
        }
    }

    public final void f0() {
        d98 d98Var = this.A0;
        if (d98Var.W.w()) {
            d98Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.p1;
        jgb jgbVar = this.z0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.m1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((y9b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == jgbVar.P0) {
                        this.z1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.p1.indexOf(Integer.valueOf(jgbVar.P0));
            if (indexOf < 0 && !this.p1.isEmpty()) {
                if (jgbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (jgbVar.P0 < ((Integer) b00.g(1, this.p1)).intValue()) {
                    indexOf = this.p1.size() - 1;
                }
            }
            this.z1 = i + indexOf;
        } else {
            int i3 = jgbVar.e1.get(this.r1, -1);
            this.z1 = i3;
            if (i3 == -1 && !jgbVar.N0 && (peerStories = this.k1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.l1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.k1.max_read_id) {
                        this.z1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.z1 == -1) {
            this.z1 = 0;
        }
    }

    public final void g0() {
        if (this.A1) {
            ((agb) this.G1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.t3;
        if (a8Var != null && this.s3 != null && a8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(jgb.B1 - 0.2f) < 0.05f) {
                    this.t3.setSubtext(xd6.M0(2131743218, null));
                } else if (Math.abs(jgb.B1 - 0.5f) < 0.05f) {
                    this.t3.setSubtext(xd6.M0(2131743220, null));
                } else if (Math.abs(jgb.B1 - 1.0f) < 0.05f) {
                    this.t3.setSubtext(xd6.M0(2131743221, null));
                } else if (Math.abs(jgb.B1 - 1.5f) < 0.05f) {
                    this.t3.setSubtext(xd6.M0(2131743222, null));
                } else {
                    int i = (Math.abs(jgb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(jgb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    a8 a8Var2 = this.t3;
                    if (i < 0) {
                        a8Var2.setSubtext(xd6.M0(2131743219, null));
                    } else {
                        a8Var2.setSubtext(xd6.a0(null, null, 2131743223, tsa.a(jgb.B1).concat("x")));
                    }
                }
            }
            this.s3.A0(z, jgb.B1);
        }
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.p1;
    }

    public long getCurrentPeer() {
        return this.r1;
    }

    public int getListPosition() {
        return this.B1;
    }

    public Bitmap getPlayingBitmap() {
        z88 z88Var = this.S0;
        Bitmap createBitmap = Bitmap.createBitmap(z88Var.getWidth(), z88Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.z1;
    }

    public z9b getStoriesController() {
        return ef7.s1(this.s2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.t2, this.l1.size()) + this.m1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.l1;
    }

    public final void h0(boolean z) {
        int i;
        if (this.R1 != null && this.V2 && this.Q0) {
            a88 a88Var = this.E3;
            hl.r(a88Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.I1.B;
            this.R1.P(true);
            boolean z2 = this.v1;
            s98 s98Var = this.E1;
            if ((z2 && !s98Var.f) || this.w1) {
                this.a3 = false;
                this.R1.setEnabled(false);
                this.R1.W1(" ", z);
            } else if (this.x1 > 0) {
                this.a3 = false;
                this.R1.setEnabled(true);
                this.R1.W1(h3b.S0(xd6.a0(null, null, 2131743573, xd6.E(this.x1, ','))), z);
            } else {
                if (!s98Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.s2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.a3 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.s2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = xd6.a0(null, null, 2131744537, String.format(locale, "%02d:%02d", 99, 99));
                        this.R1.setEnabled(true);
                        int i5 = ((((int) this.R1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.R1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.R1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.R1.getEditField().getMeasuredWidth() ? 0 : -1));
                        m88 m88Var = this.R1;
                        if (i5 >= 0) {
                            String a02 = xd6.a0(null, null, 2131744537, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            m88Var.e = a02;
                            m88Var.f = format;
                            m88Var.y2(z);
                        } else {
                            m88Var.W1(xd6.a0(null, null, 2131744538, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        hl.e3(a88Var, 1000L);
                        return;
                    }
                }
                this.a3 = false;
                this.R1.setEnabled(true);
                boolean z3 = s98Var.f;
                m88 m88Var2 = this.R1;
                if (z3) {
                    long starsPrice = m88Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    m88 m88Var3 = this.R1;
                    if (i6 > 0) {
                        m88Var3.W1(h3b.Y0(false, xd6.a0(null, null, 2131751961, xd6.E((int) starsPrice, ',')), this.R1.j7), z);
                        gn2 gn2Var = this.R1.j7[0];
                        if (gn2Var != null) {
                            gn2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    m88Var3.W1(xd6.M0(2131751962, null), z);
                    return;
                }
                if (this.u1) {
                    i = 2131745969;
                } else {
                    i = 2131745974;
                }
                m88Var2.W1(xd6.M0(i, null), z);
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        s9b s9bVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.l1;
        arrayList.clear();
        jgb jgbVar = this.z0;
        if (jgbVar.N0) {
            if (!jgbVar.S0) {
                arrayList.add(jgbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.p1;
            int i = 0;
            ArrayList arrayList3 = this.m1;
            if (arrayList2 != null && (s9bVar = jgbVar.O0) != null) {
                if (s9bVar instanceof m9b) {
                    arrayList3.clear();
                    ArrayList E = ef7.s1(this.s2).O1().E(this.r1);
                    String str = ((m9b) jgbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            y9b y9bVar = (y9b) E.get(i2);
                            zbb zbbVar = y9bVar.c;
                            if (zbbVar != null && !zbbVar.g && TextUtils.equals(zbbVar.K0, str)) {
                                arrayList3.add(y9bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.p1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    a77 f = jgbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (jgbVar.O0 != null) {
                while (i < jgbVar.O0.i.size()) {
                    arrayList.add(((a77) jgbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = jgbVar.Q0;
                if (peerStories != null && ig3.n(peerStories.peer) == this.r1) {
                    x = jgbVar.Q0;
                    this.k1 = x;
                } else {
                    x = this.I1.x(this.r1);
                    this.k1 = x;
                    if (x == null) {
                        x = this.I1.y(this.r1);
                        this.k1 = x;
                    }
                }
                this.t2 = 0;
                if (x != null) {
                    this.t2 = x.stories.size();
                    arrayList.addAll(this.k1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.I1.E(this.r1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.q1 = getStoriesCount();
    }

    public final boolean i0() {
        if (this.i3) {
            if (this.h3.getReactionsWindow() != null) {
                int i = this.o2;
                w79 w79Var = this.h3;
                if (i > 0) {
                    hl.u1(w79Var.getReactionsWindow().c);
                    return true;
                }
                w79Var.getReactionsWindow().d();
                return true;
            }
            W0(false);
            return true;
        }
        x88 x88Var = this.Z0;
        if (x88Var != null) {
            ni5 ni5Var = x88Var.c;
            if (ni5Var != null) {
                ni5Var.f(true);
                x88Var.c = null;
            }
            x88Var.b = null;
            x88Var.invalidate();
            x88Var.b(false);
        }
        d98 d98Var = this.A0;
        if (d98Var.W.w()) {
            d98Var.W.e(false);
            return true;
        }
        ni5 ni5Var2 = this.v0;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
        ni5 ni5Var3 = this.w0;
        if (ni5Var3 != null) {
            ni5Var3.f(true);
        }
        oi5 oi5Var = this.M2;
        if (oi5Var != null) {
            oi5Var.a();
        }
        o98 o98Var = this.j1;
        if (o98Var != null && o98Var.a) {
            o98Var.a();
            return true;
        }
        m88 m88Var = this.R1;
        if (m88Var != null && m88Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
            boolean z = this.R1.d1;
            id idVar = alertDialog$Builder.a;
            if (z) {
                idVar.S = xd6.M0(2131751352, null);
                idVar.U = xd6.M0(2131751353, null);
            } else {
                idVar.S = xd6.M0(2131751349, null);
                idVar.U = xd6.M0(2131751350, null);
            }
            alertDialog$Builder.j(xd6.M0(2131751351, null), new y78(this, (byte) 1));
            alertDialog$Builder.g(xd6.M0(2131751728, null), null);
            ((agb) this.G1).h(idVar);
            return true;
        }
        w79 w79Var2 = this.V1;
        if (w79Var2 != null && w79Var2.getReactionsWindow() != null && !this.V1.getReactionsWindow().r) {
            this.V1.getReactionsWindow().d();
            return true;
        }
        m88 m88Var2 = this.R1;
        if (m88Var2 != null && m88Var2.U0()) {
            int i2 = this.o2;
            m88 m88Var3 = this.R1;
            if (i2 > 0) {
                hl.u1(m88Var3.getEmojiView());
                return true;
            }
            m88Var3.O0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= hl.M(20.0f)) {
            m88 m88Var4 = this.R1;
            if (m88Var4 != null) {
                long j = this.r1;
                TL_stories.StoryItem storyItem = this.E1.a;
                Editable editText = m88Var4.getEditText();
                this.z0.getClass();
                jgb.N(j, storyItem, editText);
            }
            hl.u1(this.R1);
            return true;
        } else if (d98Var.getVisibility() != 0 || d98Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            d98Var.D();
            this.W2 = false;
            this.S0.invalidate();
            return true;
        }
    }

    public final void i1(boolean z) {
        String M0;
        int i;
        pz1 pz1Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        s98 s98Var = this.E1;
        TL_stories.StoryItem storyItem = s98Var.a;
        if (storyItem == null) {
            storyItem = s98Var.c;
        }
        boolean z5 = this.t1;
        if (z5 || this.s1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                jgb jgbVar = this.z0;
                u88 u88Var = this.t0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    hn hnVar = this.H0;
                    if (hnVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.L0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        hnVar.t(num, z4, true);
                        this.L0 = true;
                    } else {
                        this.L0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        hn hnVar2 = this.G0;
                        String num2 = Integer.toString(i3);
                        if (z && this.K0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        hnVar2.t(num2, z3, true);
                        this.K0 = true;
                        z2 = true;
                    } else {
                        this.K0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        mm mmVar = this.I0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        mmVar.e(true, f2);
                        mm mmVar2 = this.J0;
                        if (mmVar2 != null) {
                            if (this.L0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            mmVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
                    if ((!this.u1 || (!gd2.q(M03) && !gd2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.q2;
                        if (jgbVar.O0 == null) {
                            M02 = xd6.M0(2131747846, null);
                        } else {
                            M02 = xd6.M0(2131747845, null);
                        }
                        textView.setText(M02);
                        this.q2.setTranslationX(hl.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new gn2(2131231190, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) hl.p0(storyItem.views.views_count, 0));
                        this.q2.setText(spannableStringBuilder);
                    } else {
                        this.q2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = u88Var.getLayoutParams();
                    float M = hl.M(40.0f);
                    if (this.K0) {
                        f = this.G0.d + hl.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin = hl.M(40.0f) + u88Var.getLayoutParams().width;
                    u88 u88Var2 = this.F0;
                    if (u88Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = u88Var2.getLayoutParams();
                        float M2 = hl.M(40.0f);
                        if (this.L0) {
                            f4 = this.H0.d + hl.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin += u88Var2.getLayoutParams().width;
                        u88Var2.requestLayout();
                    }
                    this.M1.requestLayout();
                    u88Var.requestLayout();
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = s98Var.a;
                    x88 x88Var = this.Z0;
                    if (storyItem2 == null) {
                        x88Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < x88Var.getChildCount(); i4++) {
                        if (x88Var.getChildAt(i4) instanceof ydb) {
                            ((ydb) x88Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject b2 = ef7.s1(this.s2).b2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (b2 != null) {
                                this.r2.b(i7, this.s2, b2);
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
                        pz1Var = this.r2;
                        if (i8 >= i) {
                            break;
                        }
                        pz1Var.b(i8, this.s2, null);
                        i8++;
                    }
                    pz1Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        gn2 gn2Var = new gn2(2131231987, 0);
                        gn2Var.y = -53704;
                        gn2Var.n = hl.M(0.2f);
                        spannableStringBuilder2.setSpan(gn2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        gn2 gn2Var2 = new gn2(2131231978, 0);
                        gn2Var2.y = -14161823;
                        gn2Var2.n = hl.M(0.2f);
                        spannableStringBuilder2.setSpan(gn2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.q2.setText(spannableStringBuilder2);
                    pz1 pz1Var2 = this.r2;
                    if (i7 == 0) {
                        pz1Var2.setVisibility(8);
                        this.q2.setTranslationX(hl.M(16.0f));
                    } else {
                        pz1Var2.setVisibility(0);
                        this.q2.setTranslationX(hl.M(10.0f) + dp1.h(i7, 1, hl.M(20.0f), hl.M(24.0f) + hl.M(13.0f)));
                    }
                    this.v2.setVisibility(0);
                } else {
                    TextView textView2 = this.q2;
                    if (jgbVar.O0 == null) {
                        M0 = xd6.M0(2131747846, null);
                    } else {
                        M0 = xd6.M0(2131747845, null);
                    }
                    textView2.setText(M0);
                    this.q2.setTranslationX(hl.M(16.0f));
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                }
                u88Var.getLayoutParams().width = hl.M(40.0f);
                this.E0.requestLayout();
                return;
            }
            this.q2.setText("");
            this.v2.setVisibility(8);
            this.r2.setVisibility(8);
        }
    }

    public final void j0() {
        if (this.y2 == null) {
            g41 g41Var = new g41(this, getContext(), this.r0);
            this.y2 = g41Var;
            g41Var.W3 = new q88(this);
            g41Var.d2.getClass();
            ChatAttachAlertPhotoLayout.i0();
            g41 g41Var2 = this.y2;
            g41Var2.Q1 = true;
            g41Var2.a1();
            g41 g41Var3 = this.y2;
            g41Var3.R1 = new r88(this);
            g41Var3.V0().setText(this.R1.getFieldText());
        }
    }

    public final void j1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        m88 m88Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        u88 u88Var;
        ImageView imageView;
        d98 d98Var;
        u88 u88Var2;
        boolean z2;
        float f11;
        w79 w79Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((agb) this.G1).d.W;
        if (this.B2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        mm mmVar = this.E2;
        mmVar.e(false, f);
        int i4 = this.j2;
        if (i4 != 0 && this.k2) {
            f2 = xxe.a(this.x2 / i4, 0.0f, 1.0f);
        } else if (this.l2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        mm mmVar2 = this.M3;
        float f16 = mmVar2.c;
        mm mmVar3 = this.N3;
        float f17 = mmVar3.c;
        mm mmVar4 = this.O3;
        float f18 = mmVar4.c;
        if (this.w2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        mmVar2.e(false, f3);
        if (!this.Y2) {
            m88 m88Var2 = this.R1;
            if (m88Var2 != null && !TextUtils.isEmpty(m88Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            mmVar3.e(false, f14);
        }
        m88 m88Var3 = this.R1;
        if (m88Var3 != null && m88Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        mmVar4.e(false, f4);
        final m88 m88Var4 = this.R1;
        if (m88Var4 != null) {
            t98 t98Var = m88Var4.c8;
            f5 = 1.0f;
            int backgroundTop = m88Var4.getBackgroundTop();
            int i5 = m88Var4.Z7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (m88Var4.I2 + i5) - backgroundTop;
                m88Var4.setAnimatedTop(i6);
                t98Var.L2 = true;
                ValueAnimator valueAnimator = t98Var.U1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    t98Var.U1.cancel();
                }
                View view = m88Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    m88Var4.v2.setTranslationY(((1.0f - m88Var4.getTopViewEnterProgress()) * m88Var4.v2.getLayoutParams().height) + m88Var4.I2);
                }
                t98Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                t98Var.U1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        m88 m88Var5 = m88Var4;
                        switch (b) {
                            case 0:
                                m88Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                t98 t98Var2 = m88Var5.c8;
                                t98Var2.L2 = true;
                                t98Var2.invalidate();
                                m88Var5.invalidate();
                                return;
                            default:
                                m88Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                t98Var.U1.addListener(new cf5(m88Var4, (byte) 27));
                t98Var.U1.setDuration(250L);
                t98Var.U1.setInterpolator(jb2.V);
                t98Var.U1.start();
                m88Var4.Z7 = 0;
            }
            if (m88Var4.c4) {
                float scrollY = (m88Var4.b8 - m88Var4.F0.getScrollY()) + (m88Var4.a8 - m88Var4.F0.getMeasuredHeight());
                wx1 wx1Var = m88Var4.F0;
                wx1Var.setOffsetY(wx1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(m88Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        m88 m88Var5 = m88Var4;
                        switch (b) {
                            case 0:
                                m88Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                t98 t98Var2 = m88Var5.c8;
                                t98Var2.L2 = true;
                                t98Var2.invalidate();
                                m88Var5.invalidate();
                                return;
                            default:
                                m88Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = m88Var4.Y7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                m88Var4.Y7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(jb2.V);
                ofFloat2.start();
                m88Var4.c4 = false;
                t98Var.j1();
            }
            m88Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        m88 m88Var5 = this.R1;
        if (m88Var5 != null && m88Var5.U0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.n2;
        Paint paint = this.d2;
        if (z3) {
            paint.setColor(fn2.f(this.g2, -14933463, xrb.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.T3) * se4.z(f19, this.h2, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(fn2.o(-16777216, (int) ((f5 - this.T3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.L2;
        jgb jgbVar = this.z0;
        if (z4 || this.P3 != jgbVar.e0 || mmVar.c != this.G2 || this.i2 != this.x2 || f2 != this.g2 || f15 != this.h2 || f16 != mmVar2.c || z || f18 != mmVar4.c || f17 != mmVar3.c) {
            this.L2 = false;
            this.i2 = this.x2;
            int i7 = (mmVar.c > this.G2 ? 1 : (mmVar.c == this.G2 ? 0 : -1));
            z88 z88Var = this.S0;
            if (i7 != 0) {
                z88Var.invalidate();
            }
            if (f15 != 0.0f) {
                z88Var.setLayerType(2, null);
            } else {
                z88Var.setLayerType(0, null);
            }
            this.G2 = mmVar.c;
            this.h2 = f15;
            this.g2 = f2;
            this.P3 = jgbVar.e0;
            float height = this.x2 - (getHeight() - z88Var.getBottom());
            if (this.R1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = m88Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.e2 - (getHeight() - z88Var.getBottom());
            m88 m88Var6 = this.R1;
            if (m88Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = m88Var6.getHeightWithTopView();
                if (this.l2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            m88 m88Var7 = this.R1;
            if (m88Var7 != null) {
                if (this.T1 != null) {
                    ImageView suggestButton = m88Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.T1.p(1.0f, -(hl.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.T1.setTranslationY(-((getHeight() - this.R1.getY()) + hl.M(6.0f)));
                }
                lu3 editField = this.R1.getEditField();
                vba senderSelectView = this.R1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float S1 = hl.S1(0.88f, 1.0f, f2);
                    editField.setScaleX(S1);
                    editField.setScaleY(S1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float S12 = hl.S1(0.8f, f13, f2);
                    senderSelectView.setScaleX(S12);
                    senderSelectView.setScaleY(S12);
                    senderSelectView.setTranslationY(hl.V1(f2, -hl.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.n2) {
                M = 0.0f;
            } else {
                M = hl.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.n2 && !this.l2) {
                i = hl.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (hl.M(f8) * f2) + max3;
            h88 h88Var = this.B0;
            fu fuVar = h88Var.c;
            h88Var.L = M2;
            if (Math.abs(h88Var.M - max4) > 0.1f) {
                h88Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                fuVar.setPadding(hl.M(8.0f), Math.max(0, ((int) max4) - fuVar.getTop()) + hl.M(7.5f), hl.M(8.0f), hl.M(7.5f));
                if (!fuVar.canScrollVertically(1)) {
                    h88Var.d.g1(0, hl.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            h88Var.setTranslationY(-h88Var.L);
            h88Var.invalidate();
            gc6 gc6Var = jgbVar.E0;
            if (gc6Var != null) {
                gc6Var.setKeyboardOffset(max);
            }
            w79 w79Var2 = this.V1;
            s98 s98Var = this.E1;
            if (w79Var2 != null) {
                if (this.g2 > 0.0f && (s98Var == null || !s98Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                w79Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                u88Var = this.F0;
                imageView = this.D0;
                d98Var = this.A0;
                u88Var2 = this.t0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.M1 && childAt.getTag(2131296593) == null && childAt != d98Var.W.m(getContext())) {
                    m88 m88Var8 = this.R1;
                    if (m88Var8 != null && childAt == m88Var8.getEmojiView()) {
                        childAt.setTranslationY(this.R1.getEmojiView().getMeasuredHeight() - this.x2);
                    } else if (childAt instanceof oi5) {
                        oi5 oi5Var = (oi5) childAt;
                        View view2 = oi5Var.c;
                        if (view2 != null) {
                            oi5Var.d(view2);
                        }
                    } else if (childAt != this.z2 && childAt != z88Var && childAt != imageView && childAt != this.E0 && childAt != u88Var && childAt != this.M2 && childAt != this.T1 && childAt != u88Var2 && ((w79Var = this.h3) == null || w79Var.getReactionsWindow() == null || childAt != this.h3.getReactionsWindow().c)) {
                        float f20 = this.g2;
                        f20 = (childAt == this.N1 || childAt == this.P1 || childAt == this.Q1 || childAt == this.O1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.A2) * f21) - (hl.M(7.0f) * f20)) - this.x2) - (hl.M(f10) * f21)) - (hl.M(20.0f) * jgbVar.e0);
                        if (childAt == this.N1 || childAt == this.P1 || childAt == this.Q1 || childAt == this.O1) {
                            M3 += this.x2;
                        }
                        if (this.n2) {
                            f12 = (1.0f - this.h2) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.R2) {
                            M3 = jgbVar.e0 * (-hl.M(20.0f));
                        }
                        if (childAt == this.T2) {
                            M3 -= this.R1.getMeasuredHeight() - this.R1.getAnimatedTop();
                            f12 = this.g2;
                            childAt.invalidate();
                        }
                        if (childAt == this.S1) {
                            M3 -= this.R1.getMeasuredHeight() - this.R1.getAnimatedTop();
                            f12 *= this.g2;
                        }
                        if (childAt == this.V1) {
                            float f22 = (1.0f - mmVar3.c) * (1.0f - f18) * (1.0f - mmVar2.c) * this.g2;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.V1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            m88 m88Var9 = this.R1;
                            if (m88Var9 == null || childAt != m88Var9.D2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.M1) {
                    if (this.n2) {
                        childAt.setAlpha((1.0f - this.T3) * (1.0f - this.h2) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.T3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.T3) * f26);
            u88Var2.setAlpha((1.0f - this.T3) * f26);
            if (u88Var != null) {
                u88Var.setAlpha((1.0f - this.T3) * f26);
            }
            for (int i9 = 0; i9 < z88Var.getChildCount(); i9++) {
                View childAt2 = z88Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.C0) {
                    q98 q98Var = this.e1;
                    b6 b6Var = this.o0;
                    if (childAt2 != q98Var && childAt2 != this.m0 && childAt2 != this.n0 && childAt2 != b6Var && childAt2 != this.M1 && childAt2 != d98Var && childAt2 != this.s0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.U2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.T3;
                        if (childAt2 == d98Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.R1 != null) {
                float M4 = hl.M(40.0f);
                if (!s98Var.f) {
                    if (this.I2) {
                        M4 += hl.M(46.0f);
                    }
                    if (this.J2 && this.t1) {
                        M4 += hl.M(46.0f);
                    }
                    if (u88Var2.getVisibility() == 0) {
                        M4 = (M4 - hl.M(40.0f)) + u88Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = hl.M(46.0f);
                    M4 = hl.M(46.0f);
                    fm7 fm7Var = this.Q1;
                    if (fm7Var != null && fm7Var.getVisibility() == 0) {
                        M4 += hl.M(46.0f);
                    }
                    f25 = M5;
                }
                m88 m88Var10 = this.R1;
                float f28 = -hl.M(10.0f);
                float f29 = -(hl.M(10.0f) + M4 + f25);
                float f30 = this.g2;
                if ((this.I2 || this.u1) && !s98Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m88Var10.S1(f28, f29, f30, z2);
                if (this.R1.getEmojiView() != null) {
                    this.R1.getEmojiView().setAlpha(this.g2);
                }
            }
        }
    }

    public final void k0() {
        if (this.N1 == null && getContext() != null) {
            nn2 nn2Var = new nn2(getContext(), this.x3);
            this.N1 = nn2Var;
            nn2Var.setOnClickListener(new b88(this, (byte) 5));
            addView(this.N1, rwe.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void l0() {
        j63 j63Var = this.r0;
        m88 m88Var = new m88(this, hl.X(getContext()), this, new pu0(j63Var, (byte) 4));
        this.R1 = m88Var;
        lu3 editField = m88Var.getEditField();
        editField.getClass();
        du3 du3Var = new du3(editField, (byte) 0);
        editField.u0 = du3Var;
        du3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        du3 du3Var2 = new du3(editField, (byte) 1);
        editField.v0 = du3Var2;
        du3Var2.b = 5;
        du3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.R1.getEditField().setScaleX(0.0f);
        this.R1.setOverrideKeyboardAnimation(true);
        this.R1.setClipChildren(false);
        this.R1.setDelegate(new n88(this));
        setDelegate(this.R1);
        m88 m88Var2 = this.R1;
        m88Var2.i6 = false;
        m88Var2.j6 = true;
        if (this.E1.f) {
            m88Var2.G1(false, false, false);
        } else {
            m88Var2.G1(true, true, false);
        }
        this.R1.updateColors();
        m88 m88Var3 = this.R1;
        m88Var3.k6 = true;
        addView(m88Var3, rwe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.D3 != null) {
            this.R1.I2(false);
        }
        this.R1.v3 = this.p2;
        c30 c30Var = this.C2;
        ((ArrayList) c30Var.g).add(this.S0);
        ((ArrayList) c30Var.g).add(this);
        if (this.Q0) {
            this.R1.j1();
        }
        h0(false);
        if (A0()) {
            this.R1.setVisibility(8);
        }
        yz1 yz1Var = new yz1(getContext(), j63Var, this.x3, this.v3);
        this.S1 = yz1Var;
        yz1Var.setOnClickListener(new y78(this, (byte) 2));
        addView(this.S1, rwe.e(57, 300, 85));
        this.S1.setVisibility(8);
        this.R1.setSideButtonsForAttach(this.S1);
        this.y0 = getChildCount();
    }

    public final void m0() {
        if (this.Z1 != null) {
            return;
        }
        acb acbVar = new acb(getContext(), this.r0);
        this.Z1 = acbVar;
        acbVar.setOnClickListener(new b88(this, (byte) 7));
        this.Z1.setAlpha(0.0f);
        this.Z1.setVisibility(8);
        addView(this.Z1, rwe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        boolean z;
        if (this.Q1 == null && getContext() != null) {
            fm7 fm7Var = new fm7(getContext(), this.x3);
            this.Q1 = fm7Var;
            fm7Var.setOnClickListener(new b88(this, (byte) 9));
            fm7 fm7Var2 = this.Q1;
            fc6 fc6Var = fc6.N;
            boolean z2 = true;
            if (fc6Var != null && fc6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            fm7Var2.b(z, false);
            fm7 fm7Var3 = this.Q1;
            fc6 fc6Var2 = fc6.N;
            if (fc6Var2 != null && !fc6Var2.G) {
                z2 = false;
            }
            fm7Var3.a(z2, false);
            addView(this.Q1, rwe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void o0() {
        if (this.P1 == null && getContext() != null) {
            this.O1 = new ey7(getContext(), this.s2);
            fy7 fy7Var = new fy7(getContext(), this.O1, this.x3);
            this.P1 = fy7Var;
            fy7Var.setOnClickListener(new b88(this, (byte) 10));
            this.P1.setOnLongClickListener(new d88(this, (byte) 1));
            addView(this.P1, rwe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.O1, rwe.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q0 = true;
        this.U0.I();
        this.W0.I();
        this.V0.I();
        this.b3.I();
        this.d3.I();
        m88 m88Var = this.R1;
        if (m88Var != null) {
            m88Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i < arrayList.size()) {
                ((d79) arrayList.get(i)).b(true);
                i++;
            } else {
                lq7.f(this.s2).b(this, lq7.T);
                lq7.f(this.s2).b(this, lq7.F2);
                lq7.f(this.s2).b(this, lq7.y5);
                lq7.f(this.s2).b(this, lq7.n3);
                lq7.f(this.s2).b(this, lq7.A5);
                lq7.f(this.s2).b(this, lq7.G5);
                lq7.f(this.s2).b(this, lq7.c3);
                lq7.f(this.s2).b(this, lq7.j3);
                lq7.f(this.s2).b(this, lq7.E);
                lq7.e().b(this, lq7.l4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q0 = false;
        this.U0.K();
        this.W0.K();
        this.V0.K();
        this.b3.K();
        this.d3.K();
        m88 m88Var = this.R1;
        if (m88Var != null) {
            m88Var.i1();
        }
        wl wlVar = this.e3;
        if (wlVar != null) {
            wlVar.o(this);
            this.e3 = null;
        }
        yl ylVar = this.c3;
        if (ylVar != null) {
            ylVar.d(this);
            this.c3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i < arrayList.size()) {
                ((d79) arrayList.get(i)).b(false);
                i++;
            } else {
                lq7.f(this.s2).n(this, lq7.T);
                lq7.f(this.s2).n(this, lq7.F2);
                lq7.f(this.s2).n(this, lq7.y5);
                lq7.f(this.s2).n(this, lq7.n3);
                lq7.f(this.s2).n(this, lq7.A5);
                lq7.f(this.s2).n(this, lq7.G5);
                lq7.f(this.s2).n(this, lq7.c3);
                lq7.f(this.s2).n(this, lq7.j3);
                lq7.f(this.s2).n(this, lq7.E);
                lq7.e().n(this, lq7.l4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.n1.d.setBounds(0, 0, getMeasuredWidth(), hl.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t98.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.g2 = -1.0f;
        this.L2 = true;
        invalidate();
    }

    public final void p0() {
        int i;
        if (this.W1 != null) {
            return;
        }
        if (this.R1 == null) {
            l0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.W1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231983);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.X1 = textView;
        textView.setTextColor(-8026747);
        this.X1.setTextSize(1, 16.0f);
        TextView textView2 = this.X1;
        if (this.u1) {
            i = 2131744311;
        } else {
            i = 2131744139;
        }
        textView2.setText(xd6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.Y1 = textView3;
        textView3.setTextColor(-1);
        this.Y1.setTextSize(1, 12.0f);
        TextView textView4 = this.Y1;
        int M = hl.M(40.0f);
        textView4.setBackground(xrb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.Y1.setGravity(17);
        c3f.a(this.Y1);
        this.Y1.setText(xd6.M0(2131744138, null));
        this.Y1.setPadding(hl.M(7.0f), 0, hl.M(7.0f), 0);
        this.W1.addView(imageView, rwe.t(22, 22, 16, 12, 1, 4, 0));
        this.W1.addView(this.X1, rwe.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.W1.addView(this.Y1, rwe.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.R1.addView(this.W1, rwe.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void q0() {
        if (this.R2 != null) {
            return;
        }
        xb xbVar = new xb(getContext(), (byte) 29);
        this.R2 = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.R2.setTextColor(fn2.f(0.5f, -16777216, -1));
        this.R2.setGravity(19);
        this.R2.setText(xd6.M0(2131744137, null));
        addView(this.R2, rwe.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void r0() {
        if (this.M1 != null) {
            return;
        }
        u88 u88Var = new u88(this, getContext(), (byte) 0);
        this.M1 = u88Var;
        u88Var.setClickable(true);
        addView(this.M1, rwe.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        b81 b81Var = new b81(this, getContext());
        this.v2 = b81Var;
        b81Var.setOnClickListener(new b88(this, (byte) 8));
        this.M1.addView(this.v2, rwe.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        pz1 pz1Var = new pz1((byte) 1, getContext(), false);
        this.r2 = pz1Var;
        pz1Var.setAvatarsTextSize(hl.M(18.0f));
        this.M1.addView(this.r2, rwe.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.q2 = textView;
        textView.setTextSize(1, 14.0f);
        this.q2.setTextColor(-1);
        this.M1.addView(this.q2, rwe.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.n1.s);
        b81 b81Var2 = this.v2;
        int M = hl.M(15.0f);
        int o = fn2.o(-1, 120);
        b81Var2.setBackground(xrb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(xrb.N(fn2.o(-1, 120), -hl.M(2.0f), -hl.M(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!A0() && !this.E1.f) {
            boolean p = wec.h(this.s2).p();
            j63 j63Var = this.r0;
            if (p) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, xd6.M0(2131744536, null), false, j63Var).setOnClickListener(new b88(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232177);
            drawable.setColorFilter(new PorterDuffColorFilter(fn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            i88 i88Var = new i88(getContext().getDrawable(2131232389), drawable, (byte) 0);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, xd6.M0(2131744536, null), false, j63Var);
            c.setOnClickListener(new b88(this, (byte) 13));
            c.setIcon(i88Var);
        }
    }

    public void setAccount(int i) {
        this.s2 = i;
        this.I1 = ef7.s1(i).e0;
        this.a1.b = i;
        w79 w79Var = this.V1;
        if (w79Var != null) {
            w79Var.setCurrentAccount(i);
            this.V1.m(null, null, true);
        }
        w79 w79Var2 = this.h3;
        if (w79Var2 != null) {
            w79Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(p98 p98Var) {
        this.G1 = p98Var;
    }

    public void setIsVisible(boolean z) {
        if (this.V2 != z) {
            this.V2 = z;
            if (z) {
                this.U0.i1 = 1.0f;
                h0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.A1) {
            this.B2 = z;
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
        if (this.R0 != z) {
            this.R0 = z;
            this.S0.invalidate();
            if (this.A1 && this.z0.a && Build.VERSION.SDK_INT < 33) {
                wk7 wk7Var = this.L3;
                if (z) {
                    hl.r(wk7Var);
                    hl.e3(wk7Var, 250L);
                    return;
                }
                hl.r(wk7Var);
                jgb jgbVar = ((agb) this.G1).d;
                jgbVar.l1 = true;
                jgbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.H1 != z) {
            this.H1 = z;
            nl nlVar = this.U0;
            if (z) {
                nlVar.x0();
                nlVar.u0 = false;
            } else {
                nlVar.w0(false);
                nlVar.u0 = true;
            }
            this.N0 = 0L;
            this.S0.invalidate();
        }
    }

    public final void t0() {
        if (this.Q2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0(2131744099, null));
        int i = xrb.G6;
        j63 j63Var = this.r0;
        vsb.X(textView, i, j63Var);
        TextView textView2 = new TextView(getContext());
        c3f.a(textView2);
        textView2.setText(xd6.M0(2131754215, null));
        int i2 = xrb.Ji;
        vsb.X(textView2, i2, j63Var);
        textView2.setPadding(hl.M(16.0f), hl.M(12.0f), hl.M(16.0f), hl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(hl.o());
        textView2.setTextSize(1, 15.0f);
        int M = hl.M(8.0f);
        int i3 = xrb.Fi;
        int v0 = xrb.v0(i3, j63Var);
        int o = fn2.o(xrb.v0(i2, j63Var), 30);
        hf0 i0 = xrb.i0(M, M, M, M, v0, o, o);
        rsb M2 = vsb.M(i3);
        rsb g = vsb.g(i2, 30);
        textView2.setBackground(i0);
        vsb.j(textView2, i0, M2, g, j63Var);
        textView2.setOnClickListener(new b88(this, (byte) 6));
        linearLayout.addView(textView, rwe.o(-1, -2));
        linearLayout.addView(textView2, rwe.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, rwe.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.S0.addView(frameLayout);
        this.Q2 = frameLayout;
    }

    public final void u0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        if (A0()) {
            i = 2131751521;
        } else {
            i = 2131751444;
        }
        String M0 = xd6.M0(i, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        if (A0()) {
            i2 = 2131751522;
        } else {
            i2 = 2131751445;
        }
        idVar.U = xd6.M0(i2, null);
        alertDialog$Builder.j(xd6.M0(2131751555, null), new y78(this, (byte) 0));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new xr7((byte) 27));
        ((agb) this.G1).h(idVar);
        idVar.h();
    }

    public final boolean v0(boolean z) {
        fc6 fc6Var;
        TLRPC.Peer l;
        long e = wec.h(this.s2).e();
        int i = (this.r1 > 0L ? 1 : (this.r1 == 0L ? 0 : -1));
        jgb jgbVar = this.z0;
        if (i < 0) {
            fc6 fc6Var2 = jgbVar.B0;
            if (fc6Var2 != null && z) {
                TLRPC.Peer l2 = fc6Var2.l();
                TLRPC.Chat M0 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
                if (jgbVar.B0.o() || gd2.w(14, M0)) {
                    if (l2 == null || this.r1 == ig3.n(l2) || ig3.n(l2) == wec.h(this.s2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (jgbVar != null && (fc6Var = jgbVar.B0) != null && fc6Var.o()) {
            if (!z || (l = jgbVar.B0.l()) == null || this.r1 == ig3.n(l) || ig3.n(l) == e || this.r1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void w0(Canvas canvas, int i, int i2) {
        c30 c30Var = this.C2;
        if (((ix) c30Var.e) != null) {
            if (((SurfaceView) c30Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    hl.z0((SurfaceView) c30Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) c30Var.f;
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
        z88 z88Var = this.S0;
        canvas.scale(i / z88Var.getMeasuredWidth(), i2 / z88Var.getMeasuredHeight());
        this.U0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(sdb sdbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        p98 p98Var = this.G1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        udb udbVar = new udb(context, i, this.r0);
        udbVar.S0(sdbVar);
        kr1 kr1Var = udbVar.l1;
        if (kr1Var != null) {
            for (View view : kr1Var.getViewPages()) {
                if (view instanceof pdb) {
                    ((pdb) view).f(false);
                }
            }
        }
        udbVar.M0(true);
        udbVar.N1 = new yo6(this, storyItem, (byte) 27);
        ((agb) p98Var).h(udbVar);
    }

    public final boolean y0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t98.y0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public final boolean z0(View view, MotionEvent motionEvent) {
        float x = getX();
        z88 z88Var = this.S0;
        float x2 = view.getX() + z88Var.getX() + x;
        float y = view.getY() + z88Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }
}
