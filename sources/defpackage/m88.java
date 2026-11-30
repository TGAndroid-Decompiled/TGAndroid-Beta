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
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class m88 extends jpa implements ap7 {
    public static final int O3 = 0;
    public gn A0;
    public i88 A1;
    public float A2;
    public final t68 A3;
    public gn B0;
    public boolean B1;
    public long B2;
    public final ArrayList B3;
    public lm C0;
    public s8b C1;
    public boolean C2;
    public final ArrayList C3;
    public lm D0;
    public boolean D1;
    public boolean D2;
    public boolean D3;
    public boolean E0;
    public boolean E1;
    public boolean E2;
    public boolean E3;
    public boolean F0;
    public boolean F1;
    public boolean F2;
    public final uj7 F3;
    public long G0;
    public n78 G1;
    public kh5 G2;
    public final lm G3;
    public long H0;
    public mn2 H1;
    public final fg8 H2;
    public final lm H3;
    public boolean I0;
    public xw7 I1;
    public boolean I2;
    public final lm I3;
    public boolean J0;
    public yw7 J1;
    public l78 J2;
    public float J3;
    public boolean K0;
    public dl7 K1;
    public FrameLayout K2;
    private final Path K3;
    public boolean L0;
    public f78 L1;
    public wb L2;
    public boolean L3;
    public final s78 M0;
    public yz1 M1;
    public boolean M2;
    public ValueAnimator M3;
    public final FrameLayout N0;
    public jh5 N1;
    public h78 N2;
    public float N3;
    public final ml O0;
    public ValueAnimator O1;
    public float O2;
    public final ImageReceiver P0;
    public q69 P1;
    public boolean P2;
    public final ImageReceiver Q0;
    public LinearLayout Q1;
    public boolean Q2;
    public final ArrayList R0;
    public TextView R1;
    public boolean R2;
    public Runnable S0;
    public TextView S1;
    public boolean S2;
    public final q78 T0;
    public sab T1;
    public boolean T2;
    public final cw3 U0;
    public ViewPropertyAnimator U1;
    public boolean U2;
    public r5a V0;
    public final jl0 V1;
    public final ImageReceiver V2;
    public float W0;
    public final jl0 W1;
    public xl W2;
    public final rb0 X0;
    public final Paint X1;
    public final ImageReceiver X2;
    public final j88 Y0;
    public int Y1;
    public vl Y2;
    public final tab Z0;
    public ValueAnimator Z1;
    public boolean Z2;
    public vnf a1;
    public float a2;
    public boolean a3;
    public int b1;
    public float b2;
    public q69 b3;
    public a8 c1;
    public float c2;
    public boolean c3;
    public h88 d1;
    public int d2;
    public float d3;
    public TL_stories.PeerStories e1;
    public boolean e2;
    public boolean e3;
    public final ArrayList f1;
    public boolean f2;
    public float f3;
    public final ImageView g0;
    public final ArrayList g1;
    public boolean g2;
    public int g3;
    public final ImageView h0;
    public final k88 h1;
    public boolean h2;
    public int h3;
    public final b6 i0;
    public final mp9 i1;
    public int i2;
    public int i3;
    public final m49 j0;
    public ArrayList j1;
    public final int j2;
    public t68 j3;
    public final ImageView k0;
    public int k1;
    public TextView k2;
    public float k3;
    public final g63 l0;
    public long l1;
    public pz1 l2;
    public boolean l3;
    public final pcb m0;
    public boolean m1;
    public int m2;
    public vy6 m3;
    public final n78 n0;
    public boolean n1;
    public int n2;
    public a8 n3;
    public w8b o0;
    public boolean o1;
    public boolean o2;
    public a8 o3;
    public jh5 p0;
    public boolean p1;
    public b81 p2;
    public final ll0 p3;
    public jh5 q0;
    public boolean q1;
    public boolean q2;
    public final o05 q3;
    public jh5 r0;
    public long r1;
    public float r2;
    public final cl0 r3;
    public int s0;
    public final float s1;
    public g41 s2;
    public TL_stories.TL_premium_boostsStatus s3;
    public final cfb t0;
    public int t1;
    public r t2;
    public yg1 t3;
    public final w78 u0;
    public boolean u1;
    public int u2;
    public long u3;
    public final a78 v0;
    public int v1;
    public boolean v2;
    public long v3;
    public final View w0;
    public int w1;
    public final c30 w2;
    public boolean w3;
    public final ImageView x0;
    public int x1;
    public final on x2;
    public TLRPC.TL_channels_sendAsPeers x3;
    public final LinearLayout y0;
    public final l88 y1;
    public final lm y2;
    public final t68 y3;
    public final n78 z0;
    public final ep z1;
    public final lm z2;
    public int z3;

    public m88(Context context, final cfb cfbVar, k88 k88Var, g63 g63Var) {
        super(context, null);
        this.L0 = true;
        this.R0 = new ArrayList();
        this.b1 = -5;
        this.s1 = 1.0f;
        l88 l88Var = new l88(this);
        this.y1 = l88Var;
        this.a2 = -1.0f;
        this.b2 = -1.0f;
        this.c2 = -1.0f;
        this.j2 = ConnectionsManager.generateClassGuid();
        this.y2 = new lm(this);
        this.z2 = new lm(this);
        fg8 fg8Var = new fg8();
        this.H2 = fg8Var;
        this.O2 = 1.0f;
        this.y3 = new t68(this, (byte) 0);
        this.A3 = new t68(this, (byte) 1);
        this.B3 = new ArrayList();
        this.C3 = new ArrayList();
        this.F3 = new uj7(this, (byte) 6);
        this.G3 = new lm(this);
        this.H3 = new lm(this);
        this.I3 = new lm(this);
        this.K3 = new Path();
        fg8Var.E = new e44(this, (byte) 21);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.w2 = obj;
        this.x2 = new on(null);
        this.f1 = new ArrayList();
        this.g1 = new ArrayList();
        ml mlVar = new ml(this, (byte) 5);
        this.O0 = mlVar;
        mlVar.B0 = false;
        mlVar.A1 = true;
        mlVar.y = true;
        mlVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.V2 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.X2 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.P0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.Q0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        mlVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.X0 = new rb0((kqb) null);
        this.t0 = cfbVar;
        this.h1 = k88Var;
        this.z1 = k88Var.g;
        this.C1 = ce7.s1(pdc.t0).O1();
        k88Var.l.setColor(-16777216);
        this.X1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.l0 = g63Var;
        setClipChildren(false);
        q78 q78Var = new q78(this, context, this.M0, g63Var, cfbVar);
        this.T0 = q78Var;
        cl0 cl0Var = new cl0(g63Var, pqb.Je, 0.8f);
        this.r3 = cl0Var;
        l05 l05Var = new l05();
        l05Var.a(en2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && kha.e()) {
            o05 o05Var = new o05(l05Var);
            this.q3 = o05Var;
            o05Var.l(gl.M(8.0f));
            l05Var = o05Var;
        } else {
            this.q3 = null;
        }
        plc plcVar = new plc(this);
        ll0 ll0Var = new ll0(l05Var, l05Var, l05Var);
        ll0Var.h = plcVar;
        ll0Var.i = this;
        this.p3 = ll0Var;
        this.V1 = ll0Var.c(this, cl0Var, false);
        jl0 c = ll0Var.c(this, cl0Var, false);
        this.W1 = c;
        c.v(gl.M(32.0f));
        s78 s78Var = new s78(this, context, k88Var, cfbVar);
        this.M0 = s78Var;
        s78Var.setClipChildren(false);
        this.U0 = new cw3(this.m2, s78Var);
        s78Var.addView(q78Var, que.c(-1.0f, -1));
        w78 w78Var = new w78(this, getContext(), cfbVar.E, cfbVar, g63Var);
        this.u0 = w78Var;
        w78Var.b0.setOnClickListener(new u68(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.x0 = imageView;
        imageView.setImageDrawable(k88Var.m);
        int M = gl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new u68(this, (byte) 2));
        imageView.setContentDescription(sc6.M0(2131745179, null));
        g1f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(k88Var.n);
        imageView2.setPadding(M, M, M, M);
        n78 n78Var = new n78(this, getContext(), (byte) 1);
        this.z0 = n78Var;
        gn gnVar = this.B0;
        if (gnVar != null) {
            gnVar.setCallback(n78Var);
        }
        n78Var.setWillNotDraw(false);
        n78Var.setOnClickListener(new u68(this, (byte) 3));
        n78 n78Var2 = new n78(this, getContext(), (byte) 2);
        this.n0 = n78Var2;
        gn gnVar2 = this.A0;
        if (gnVar2 != null) {
            gnVar2.setCallback(n78Var2);
        }
        n78Var2.setWillNotDraw(false);
        n78Var2.setOnClickListener(new u68(this, (byte) 4));
        n78Var2.setOnLongClickListener(new v0(this, cfbVar, (byte) 3));
        w8b w8bVar = new w8b(context, k88Var);
        this.o0 = w8bVar;
        w8bVar.setPadding(M, M, M, M);
        n78Var2.addView(this.o0, que.e(40, 40, 3));
        n78Var.addView(imageView2, que.e(40, 40, 3));
        g1f.b(n78Var2, 0.3f, 5.0f);
        g1f.b(n78Var, 0.3f, 5.0f);
        mlVar.A1 = true;
        mlVar.p0(s78Var);
        mp9 mp9Var = new mp9(10);
        this.i1 = mp9Var;
        s78Var.setOutlineProvider(mp9Var);
        s78Var.setClipToOutline(true);
        addView(s78Var);
        j88 j88Var = new j88(context, l88Var);
        this.Y0 = j88Var;
        j88Var.setOnClickListener(new View.OnClickListener(this) {
            public final m88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                cfb cfbVar2 = cfbVar;
                m88 m88Var = this.b;
                switch (b) {
                    case 0:
                        if (m88Var.y1.h()) {
                            cfbVar2.T();
                            if (!cfb.D1) {
                                ce7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = m88Var.i0;
                            if (!cfb.D1) {
                                i = 2131748060;
                            } else {
                                i = 2131743496;
                            }
                            b6Var.setContentDescription(sc6.M0(i, null));
                            return;
                        }
                        m88Var.X0(true);
                        return;
                    default:
                        long j = pdc.h(m88Var.m2).n;
                        long j2 = m88Var.l1;
                        if (j == j2) {
                            Bundle j3 = uv6.j(1, "type");
                            j3.putLong("dialog_id", m88Var.l1);
                            cfbVar2.L(new jn6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            cfbVar2.L(ProfileActivity.P2(j2));
                            return;
                        } else {
                            cfbVar2.L(cv1.ga(j2));
                            return;
                        }
                }
            }
        });
        s78Var.addView(j88Var, que.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.N0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.y0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, que.r(40, 40, 5));
        linearLayout.addView(n78Var, que.r(40, 40, 5));
        linearLayout.addView(n78Var2, que.r(40, 40, 5));
        addView(linearLayout, que.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.g0 = imageView3;
        imageView3.setImageDrawable(k88Var.q);
        imageView3.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView3.setBackground(pqb.f0(-1, 1, -1));
        imageView3.setContentDescription(sc6.M0(2131754834, null));
        s78Var.addView(imageView3, que.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.h0 = imageView4;
        imageView4.setImageDrawable(k88Var.r);
        imageView4.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView4.setBackground(pqb.f0(-1, 1, -1));
        imageView4.setContentDescription(sc6.M0(2131754803, null));
        s78Var.addView(imageView4, que.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new ls7(cfbVar, (byte) 8));
        imageView3.setOnClickListener(new mh(this, g63Var, cfbVar, context, k88Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.i0 = b6Var;
        s78Var.addView(b6Var, que.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.j0 = imageView5;
        imageView5.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.k0 = imageView6;
        imageView6.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        imageView6.setImageDrawable(k88Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        pcb pcbVar = new pcb(context);
        this.m0 = pcbVar;
        pcbVar.setOnClickListener(new u68(this, (byte) 0));
        s78Var.addView(pcbVar, que.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final m88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                cfb cfbVar2 = cfbVar;
                m88 m88Var = this.b;
                switch (b) {
                    case 0:
                        if (m88Var.y1.h()) {
                            cfbVar2.T();
                            if (!cfb.D1) {
                                ce7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = m88Var.i0;
                            if (!cfb.D1) {
                                i = 2131748060;
                            } else {
                                i = 2131743496;
                            }
                            b6Var2.setContentDescription(sc6.M0(i, null));
                            return;
                        }
                        m88Var.X0(true);
                        return;
                    default:
                        long j = pdc.h(m88Var.m2).n;
                        long j2 = m88Var.l1;
                        if (j == j2) {
                            Bundle j3 = uv6.j(1, "type");
                            j3.putLong("dialog_id", m88Var.l1);
                            cfbVar2.L(new jn6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            cfbVar2.L(ProfileActivity.P2(j2));
                            return;
                        } else {
                            cfbVar2.L(cv1.ga(j2));
                            return;
                        }
                }
            }
        });
        this.Z0 = new tab(this, k88Var);
        s78Var.addView(w78Var, que.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        a78 a78Var = new a78(this, context, cfbVar, cfbVar.w, view, frameLayout, cfbVar);
        this.v0 = a78Var;
        s78Var.addView(view, que.e(-1, 200, 87));
        s78Var.addView(a78Var, que.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        s78Var.addView(frameLayout, que.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = gl.M(20.0f);
        int o = en2.o(-1, 100);
        b6Var.setBackground(pqb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = gl.M(20.0f);
        int o2 = en2.o(-1, 100);
        imageView3.setBackground(pqb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = gl.M(20.0f);
        int o3 = en2.o(-1, 100);
        imageView4.setBackground(pqb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = gl.M(20.0f);
        int o4 = en2.o(-1, 100);
        imageView.setBackground(pqb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = gl.M(20.0f);
        int o5 = en2.o(-1, 100);
        n78Var2.setBackground(pqb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = gl.M(20.0f);
        int o6 = en2.o(-1, 100);
        n78Var.setBackground(pqb.i0(M7, M7, M7, M7, 0, o6, o6));
        zob zobVar = w78Var.W;
        View m = zobVar.m(context);
        gl.C2(m);
        addView(m);
        zobVar.D = new wr1(this, (byte) 2);
        zobVar.Q(this);
    }

    public static void Q0(r8b r8bVar, ImageReceiver imageReceiver, String str) {
        if (r8bVar.s) {
            imageReceiver.Y(null, null, io5.g(r8bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(io5.g(r8bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.m2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.y2.c;
        r6a r6aVar = this.t0.x;
        if (r6aVar == null) {
            f = 0.0f;
        } else {
            f = r6aVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        cfb cfbVar;
        if (!this.y1.f || (cfbVar = this.t0) == null || cfbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return cfbVar.B0.m();
    }

    public final boolean A0() {
        l8b l8bVar;
        cfb cfbVar = this.t0;
        if (cfbVar != null && (l8bVar = cfbVar.O0) != null && l8bVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean B0() {
        TLRPC.User X1;
        if (A0() && (X1 = ce7.s1(this.m2).X1(Long.valueOf(this.t0.O0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean C0();

    public final void D0(ValueAnimator valueAnimator) {
        float f;
        this.N3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-gl.M(8.0f)) * this.N3;
        j88 j88Var = this.Y0;
        j88Var.setTranslationY(f2);
        j88Var.setAlpha(1.0f - this.N3);
        float f3 = (-gl.M(8.0f)) * this.N3;
        ImageView imageView = this.g0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.N3);
        float f4 = (-gl.M(8.0f)) * this.N3;
        ImageView imageView2 = this.h0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.N3);
        float f5 = (-gl.M(8.0f)) * this.N3;
        b6 b6Var = this.i0;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.N3) * this.O2);
        n78 n78Var = this.G1;
        if (n78Var != null) {
            n78Var.setTranslationY(gl.M(8.0f) * this.N3);
            this.G1.setAlpha(1.0f - this.N3);
        }
        pcb pcbVar = this.m0;
        if (pcbVar != null) {
            pcbVar.setTranslationY((-gl.M(8.0f)) * this.N3);
            pcbVar.setAlpha(1.0f - this.N3);
        }
        this.u0.setAlpha(1.0f - this.N3);
        i88 i88Var = this.A1;
        if (i88Var == null) {
            f = 0.0f;
        } else {
            f = ((teb) i88Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        n78 n78Var2 = this.n0;
        if (n78Var2 != null) {
            n78Var2.setAlpha((1.0f - this.N3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.x0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.N3) * (1.0f - f) * hideInterfaceAlpha);
        }
        n78 n78Var3 = this.z0;
        if (n78Var3 != null) {
            n78Var3.setAlpha((1.0f - this.N3) * (1.0f - f) * hideInterfaceAlpha);
        }
        f78 f78Var = this.L1;
        if (f78Var != null) {
            f78Var.setAlpha(1.0f - this.N3);
            invalidate();
        }
        this.M0.invalidate();
    }

    public final void E0(e79 e79Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        l88 l88Var = this.y1;
        TL_stories.StoryItem storyItem = l88Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && e79Var == null) {
            b0();
            this.C1.i0(this.l1, l88Var.a, null);
        } else if (e79Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(this.m2).r.get("❤");
            if (tL_availableReaction != null) {
                this.Z2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = a79.a();
                io5 b = io5.b(document);
                ImageReceiver imageReceiver = this.V2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.a3 = true;
                this.C1.i0(this.l1, l88Var.a, e79.c(tL_availableReaction));
            }
        } else {
            b0();
            this.C1.i0(this.l1, l88Var.a, e79Var);
        }
        TL_stories.StoryItem storyItem2 = l88Var.a;
        n78 n78Var = this.n0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.o0.setReaction(e79.d(reaction));
            n78Var.setContentDescription(sc6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.o0.setReaction(null);
            n78Var.setContentDescription(sc6.M0(2131754846, null));
            z2 = false;
        }
        if (this.n1 && z) {
            TL_stories.StoryItem storyItem3 = l88Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = l88Var.a.views;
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
        TL_stories.StoryItem storyItem4 = l88Var.a;
        h79.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        ab6 ab6Var;
        boolean z;
        if (this.x3 == null) {
            cfb cfbVar = this.t0;
            if (cfbVar != null && (ab6Var = cfbVar.B0) != null) {
                TLRPC.GroupCall groupCall = ab6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = ce7.s1(this.m2).L1(this.l1, true);
            this.x3 = L1;
            f78 f78Var = this.L1;
            if (f78Var != null && L1 != null) {
                f78Var.I2(true);
            }
        }
    }

    public final boolean G0() {
        f78 f78Var = this.L1;
        if (f78Var == null) {
            return false;
        }
        boolean z = f78Var.o3;
        if (z) {
            f78Var.h2();
        }
        gl.e3(new t68(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        z68 z68Var;
        nx0 nx0Var;
        int i;
        long j2;
        ce7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.L1.getTextWithEntities();
        long e = pdc.h(this.m2).e();
        TLRPC.Peer l = this.t0.B0.l();
        if (l != null) {
            e = fg3.n(l);
        }
        Context context = getContext();
        int i2 = this.m2;
        String r = fg3.r(i2, this.l1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.u3;
        z68 z68Var2 = new z68(this, (byte) 0);
        g63 g63Var = new g63();
        nx0 nx0Var2 = new nx0(1, (kqb) g63Var, context, false);
        nx0Var2.J();
        nx0Var2.w0 = false;
        LinearLayout j4 = ck9.j(context, 1);
        nx0Var2.O = j4;
        int[] iArr = ce7.s1(i2).U3;
        CharSequence j0 = y57.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            z68Var = z68Var2;
            nx0Var = nx0Var2;
            i = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((vv3[]) spannable.getSpans(0, j0.length(), vv3.class)).length;
        } else {
            j = j3;
            z68Var = z68Var2;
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
        d51 d51Var = new d51(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        la6 la6Var = new la6(i2, context, true);
        LinearLayout j5 = ck9.j(context, 0);
        yc ycVar = new yc(context, sc6.M0(2131748560, null), g63Var);
        j5.addView(ycVar, que.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        yc ycVar2 = new yc(context, sc6.M0(2131748561, null), g63Var);
        j5.addView(ycVar2, que.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        yc ycVar3 = new yc(context, sc6.M0(2131748562, null), g63Var);
        j5.addView(ycVar3, que.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        bh5 bh5Var = new bh5(context, g63Var, r6);
        z68 z68Var3 = z68Var;
        gfc[] gfcVarArr = {new ah5(jArr, d51Var, new fn2[1], (qa6) obj, la6Var, i2, ycVar, ycVar2, ycVar3, bh5Var, new boolean[]{true})};
        la6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ce7.s1(i2).l4.T2.f();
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
        if (arrayList.isEmpty() || ((Integer) b00.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        bh5Var.f0 = iArr5;
        bh5Var.setValue((int) jArr[0]);
        j4.addView(bh5Var, que.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        gfcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, que.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = pqb.j5;
        TextView b = y2f.b(context, 20.0f, i10, true, g63Var);
        ck9.q(b, 17, null, 2131748557);
        j4.addView(b, que.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = y2f.b(context, 14.0f, i10, false, g63Var);
        b2.setGravity(17);
        ck9.r(null, null, 2131748558, new Object[]{r}, b2);
        j4.addView(b2, que.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(la6Var, que.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(d51Var, que.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        nx0Var.show();
        d51Var.setOnClickListener(new ix4(z68Var3, jArr, nx0Var, (byte) 4));
    }

    public final void I0() {
        l88 l88Var = this.y1;
        if (l88Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = l88Var.a.id;
        tL_stories_exportStoryLink.peer = ce7.s1(this.m2).j1(this.l1);
        ConnectionsManager.getInstance(this.m2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void J0() {
        if (this.L1 == null) {
            return;
        }
        j0();
        this.s2.d2.g0();
        this.s2.u1(-1, true);
        g41 g41Var = this.s2;
        g41Var.T1 = this.l1;
        g41Var.a1();
        this.s2.V0().setText(this.L1.getFieldText());
        ((teb) this.A1).h(this.s2);
    }

    public final void K0() {
        Bundle bundle = new Bundle();
        long j = this.l1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = ce7.s1(this.m2).S0(this.l1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.t0.L(new cv1(bundle));
    }

    public final void L0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m88.L0(long):void");
    }

    public final void M0() {
        l88 l88Var = this.y1;
        TL_stories.StoryItem storyItem = l88Var.a;
        if ((storyItem == null && l88Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = l88Var.f();
        boolean z = l88Var.e;
        if (f != null && f.exists()) {
            MediaController.h0(f.toString(), getContext(), z ? 1 : 0, null, null, new ra((byte) 4, this, z));
            return;
        }
        V0();
    }

    public final void N0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m88.N0(android.net.Uri):void");
    }

    public final void O0(long j, boolean z) {
        int i;
        int i2;
        l88 l88Var;
        if (this.u1 != z) {
            this.u1 = z;
            m49 m49Var = this.j0;
            int i3 = 0;
            if (z) {
                if (this.t0.a && Build.VERSION.SDK_INT < 33) {
                    cfb cfbVar = ((teb) this.A1).d;
                    cfbVar.l1 = true;
                    cfbVar.U();
                    uj7 uj7Var = this.F3;
                    gl.r(uj7Var);
                    gl.e3(uj7Var, 100L);
                }
                L0(j);
                d1();
                m49Var.setAnimation(this.h1.u);
                this.u1 = true;
                this.Y0.a.getImageReceiver().v0(true, true);
                if (this.y1.a != null) {
                    yc4.b("StoryViewer displayed story dialogId=" + this.l1 + " storyId=" + l88Var.a.id + " " + l88Var.d());
                }
            } else {
                f0();
                m49Var.a();
                this.V0 = null;
                this.v2 = false;
                this.y2.e(true, 0.0f);
                this.M0.invalidate();
                invalidate();
                g0();
                cfb cfbVar2 = ((teb) this.A1).d;
                cfbVar2.I0 = false;
                cfbVar2.U();
            }
            if (this.u1) {
                i = 3;
            } else {
                i = 2;
            }
            this.O0.T(i);
            if (this.u1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.P0.T(i2);
            if (this.u1) {
                i3 = 2;
            }
            this.Q0.T(i3);
            if (this.m1 || this.n1) {
                s8b s8bVar = this.C1;
                long j2 = this.l1;
                boolean z2 = this.u1;
                ej6 ej6Var = s8bVar.m;
                ylc ylcVar = (ylc) ej6Var.f(j2);
                if (ylcVar == null) {
                    ylcVar = new ylc(s8bVar.a, j2, s8bVar);
                    ej6Var.k(j2, ylcVar);
                }
                ylcVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.l1 != j) {
            l88 l88Var = this.y1;
            l88Var.b = null;
            l88Var.a = null;
        }
        this.l1 = j;
        this.j1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.t0.Q0;
        s8b s8bVar = this.C1;
        boolean z = true;
        if (peerStories != null) {
            s8bVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = s8bVar.x(j);
        if (x == null) {
            x = s8bVar.y(j);
        } else {
            z = false;
        }
        s8bVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.v3 && this.w3 == z2) {
            return;
        }
        this.v3 = j;
        this.w3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        j88 j88Var = this.Y0;
        if (i >= 0) {
            if (this.m1 && !z2) {
                j88Var.b.l(sc6.M0(2131745361, null), false);
                j88Var.b.i(null);
                return;
            }
            TLRPC.User X1 = ce7.s1(this.m2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232820).mutate();
                mutate.setAlpha(255);
                in2 in2Var = new in2(mutate, null);
                in2Var.x = true;
                int M = gl.M(16.0f);
                int M2 = gl.M(16.0f);
                in2Var.h = M;
                in2Var.n = M2;
                j88Var.b.i(in2Var);
            } else {
                j88Var.b.i(null);
            }
            if (X1 != null) {
                j88Var.b.l(yv3.m(gl.B2(uv2.p(X1)), j88Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            j88Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = ce7.s1(this.m2).M0(Long.valueOf(-j));
        ff0 ff0Var = j88Var.b;
        ff0 ff0Var2 = j88Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        ff0Var.l(gl.B2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232820).mutate();
            mutate2.setAlpha(255);
            in2 in2Var2 = new in2(mutate2, null);
            in2Var2.x = true;
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            in2Var2.h = M3;
            in2Var2.n = M4;
            ff0Var2.i(in2Var2);
            return;
        }
        ff0Var2.i(null);
    }

    public final void S0(float f, float f2, r5a r5aVar) {
        this.W0 = f;
        this.k3 = 1.0f / f2;
        if (this.V0 != r5aVar) {
            this.V0 = r5aVar;
            if (r5aVar != null) {
                ImageReceiver imageReceiver = r5aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    ml mlVar = this.O0;
                    mlVar.d0 = null;
                    mlVar.a1.setShader(null);
                    mlVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void T0(boolean z) {
        boolean z2;
        l88 l88Var = this.y1;
        if (l88Var.a != null) {
            cfb cfbVar = this.t0;
            if (cfbVar.f != null) {
                String b = l88Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    pu0 pu0Var = new pu0(this.l0, (byte) 5);
                    if (this.n1) {
                        chat = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
                    }
                    if (ce7.s1(this.m2).k5() && ((!this.n1 && !cec.C(this.l1)) || fd2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    l78 l78Var = new l78(this, cfbVar.f.getContext(), b, b, z2, pu0Var);
                    this.J2 = l78Var;
                    l78Var.d2 = true;
                    TL_stories.StoryItem storyItem = l88Var.a;
                    storyItem.dialogId = this.l1;
                    l78Var.A2 = storyItem;
                    l78Var.n2 = new hk4(this, (byte) 24);
                    ((teb) this.A1).h(l78Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
            }
        }
    }

    public final void U0() {
        s78 s78Var = this.M0;
        g63 g63Var = this.l0;
        new e31(s78Var, g63Var).t(sc6.M0(2131743480, null), g63Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.l0, getContext());
        String M0 = sc6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        hdVar.U = sc6.M0(2131746937, null);
        ((teb) this.A1).h(hdVar);
    }

    public final void W0(boolean z) {
        if (this.c3 != z) {
            l88 l88Var = this.y1;
            if (l88Var.a != null) {
                this.c3 = z;
                if (z) {
                    this.b3.setVisibility(0);
                }
                this.b3.setStoryItem(l88Var.a);
                cfb cfbVar = ((teb) this.A1).d;
                cfbVar.p1 = z;
                cfbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.d3;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.b3.setTransitionProgress(this.d3);
                    ofFloat.addUpdateListener(new x68(this, (byte) 1));
                    ofFloat.addListener(new c78(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t43.g);
                    ofFloat.start();
                    return;
                }
                if (this.b3.getReactionsWindow() != null) {
                    this.b3.getReactionsWindow().e();
                }
                this.b3.animate().alpha(0.0f).setDuration(150L).setListener(new d78(this, (byte) 0)).start();
            }
        }
    }

    public final void X0(boolean z) {
        int i;
        if (this.q0 == null) {
            jh5 jh5Var = new jh5(getContext(), 1);
            jh5Var.o(1.0f, -56.0f);
            this.q0 = jh5Var;
            jh5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
            this.M0.addView(this.q0, que.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        jh5 jh5Var2 = this.q0;
        if (z) {
            i = 2131744253;
        } else {
            i = 2131744103;
        }
        jh5Var2.u(sc6.M0(i, null));
        this.q0.w();
    }

    public final void Y0() {
        String str;
        w21 K;
        if (this.q1) {
            return;
        }
        if (this.o1) {
            if (this.s3 != null && this.t3 != null) {
                o56.o1(new qu0(this, (byte) 9), this.s3, this.t3, this.l1, true);
                return;
            }
            cfb cfbVar = this.t0;
            if (cfbVar != null) {
                cfbVar.k1 = true;
                cfbVar.U();
            }
            ce7.s1(this.m2).G0().a(this.l1, new z68(this, (byte) 1));
            return;
        }
        f78 f78Var = this.L1;
        int i = -this.b1;
        this.b1 = i;
        gl.B3(i, f78Var, null);
        yw0.APP_ERROR.a();
        if (this.l1 >= 0) {
            str = cec.r(ce7.s1(this.m2).X1(Long.valueOf(this.l1)));
        } else {
            str = "";
        }
        boolean M3 = ce7.s1(this.m2).M3();
        g63 g63Var = this.l0;
        s78 s78Var = this.M0;
        if (M3) {
            K = new e31(s78Var, g63Var).Q(2131624213, 36, gl.T2(sc6.a0(null, null, 2131743405, str)));
        } else {
            K = new e31(s78Var, g63Var).K(2131624213, gl.T2(sc6.a0(null, null, 2131743405, str)), sc6.M0(2131743406, null), new t68(this, (byte) 11));
        }
        K.j();
    }

    public final boolean Z0(boolean z) {
        if (this.t0.R0) {
            z = !z;
        }
        int i = this.t1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.t1++;
                c1(false);
                return true;
            }
        } else if (i > 0) {
            this.t1 = i - 1;
            c1(false);
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        m88 currentPeerView;
        r rVar = this.t2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.l1;
        TL_stories.StoryItem storyItem = this.y1.a;
        cfb cfbVar = this.t0;
        cfbVar.getClass();
        if (j != 0 && storyItem != null) {
            cfb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.S2 = true;
        seb sebVar = cfbVar.o0;
        if (sebVar != null && (currentPeerView = sebVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            w21 J = new e31(this.M0, this.l0).J(2131624029, sc6.M0(2131748229, null), sc6.M0(2131743196, null), 5000, false, new t68(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ce7.s1(this.m2).r0(this.l1, 0, null);
    }

    public final void a1(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.m2;
        if (i > 0) {
            TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        gl.e3(new us0(this, ce7.s1(this.m2), j, !z, str, user), 200L);
    }

    public final void b0() {
        w8b w8bVar = this.o0;
        w8bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new uk(w8bVar, (byte) 1)).setDuration(150L).start();
        int M = gl.M(8.0f);
        w8b w8bVar2 = new w8b(getContext(), this.h1);
        this.o0 = w8bVar2;
        w8bVar2.setPadding(M, M, M, M);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleX(0.8f);
        this.o0.setScaleY(0.8f);
        this.o0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.n0.addView(this.o0, que.e(40, 40, 3));
        this.a3 = false;
    }

    public final void b1() {
        if (!ce7.s1(this.m2).k5()) {
            return;
        }
        File f = this.y1.f();
        if (f != null && f.exists()) {
            l78 l78Var = this.J2;
            if (l78Var != null) {
                l78Var.dismiss();
            }
            gl.e3(new t68(this, (byte) 8), 120L);
            return;
        }
        V0();
    }

    public final void c0(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.M3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.N3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.M3 = ofFloat;
        ofFloat.addUpdateListener(new x68(this, (byte) 2));
        this.M3.addListener(new c78(this, z, (byte) 1));
        this.M3.setDuration(420L);
        this.M3.setInterpolator(t43.h);
        this.M3.start();
    }

    public final void c1(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m88.c1(boolean):void");
    }

    public final void d0(Runnable runnable) {
        if (ce7.s1(this.m2).x2()) {
            i5.b(this.m2);
            return;
        }
        int i = kha.b0;
        if (i > 0 && this.U2) {
            int i2 = i - 1;
            kha.b0 = i2;
            kha.Q(i2);
            hd hdVar = new hd(0, this.l0, getContext());
            hdVar.setTitle(sc6.M0(2131744534, null));
            hdVar.m(sc6.M0(2131744535, null));
            String M0 = sc6.M0(2131746464, null);
            sd sdVar = new sd(runnable, (byte) 15);
            hdVar.m0 = M0;
            hdVar.n0 = sdVar;
            String M02 = sc6.M0(2131752562, null);
            gw7 gw7Var = new gw7((byte) 18);
            hdVar.o0 = M02;
            hdVar.p0 = gw7Var;
            hdVar.show();
            return;
        }
        runnable.run();
    }

    public final void d1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m88.d1():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        ab6 ab6Var;
        boolean z;
        int i3 = ep7.y5;
        long j = 0;
        cfb cfbVar = this.t0;
        boolean z2 = false;
        if (i != i3 && (i != ep7.A5 || cfbVar.O0 != objArr[0])) {
            if (i == ep7.o3) {
                c1(false);
                return;
            } else if (i == ep7.l4) {
                this.u0.b0.invalidate();
                return;
            } else if (i == ep7.G5) {
                h0(true);
                return;
            } else if (i == ep7.d3) {
                wx n = ce7.s1(this.m2).O1().n();
                if (n != null && n.a(this.m2, 1) && this.A1 != null) {
                    qu0 qu0Var = new qu0(this, (byte) 9);
                    Context X = gl.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    ((teb) this.A1).h(new o56(n.b(), this.m2, null, X, qu0Var));
                    return;
                }
                return;
            } else if (i == ep7.k3) {
                TL_account.RequirementToContact P2 = ce7.s1(this.m2).P2(this.l1);
                if (this.l1 >= 0 && !pdc.h(this.m2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.p1 != z || this.r1 != fg3.j(P2)) {
                    this.p1 = z;
                    this.r1 = fg3.j(P2);
                    c1(false);
                    h0(true);
                    return;
                }
                return;
            } else if (i == ep7.T) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.l1 == (-((TLRPC.ChatFull) obj).id)) {
                    c1(false);
                    return;
                }
                return;
            } else if (i == ep7.G2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (cfbVar != null && (ab6Var = cfbVar.B0) != null && ab6Var.j() == longValue) {
                    c1(false);
                    f78 f78Var = this.L1;
                    if (f78Var != null) {
                        f78Var.P(true);
                        this.L1.I2(true);
                        h0(true);
                    }
                    a78 a78Var = this.v0;
                    if (a78Var != null) {
                        ab6 ab6Var2 = a78Var.Q;
                        if (ab6Var2 != null) {
                            j = ab6Var2.m();
                        }
                        if (a78Var.I != j) {
                            a78Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == ep7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            } else {
                return;
            }
        }
        i88 i88Var = this.A1;
        if (i88Var == null || !((teb) i88Var).d.H0) {
            if (this.u1) {
                h1();
                if (this.k1 == 0) {
                    if (!this.o2) {
                        this.o2 = true;
                        ((teb) this.A1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.t1;
                ArrayList arrayList = this.f1;
                int size = arrayList.size();
                ArrayList arrayList2 = this.g1;
                if (i4 >= arrayList2.size() + size) {
                    this.t1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                c1(false);
                if (this.m1 || this.n1) {
                    i1(true);
                }
            }
            TL_stories.PeerStories peerStories = cfbVar.Q0;
            if (peerStories != null) {
                this.C1.U(peerStories, true);
            } else {
                long j2 = this.l1;
                if (j2 != 0) {
                    s8b s8bVar = this.C1;
                    TL_stories.PeerStories x = s8bVar.x(j2);
                    if (x == null) {
                        x = s8bVar.y(j2);
                        z2 = true;
                    }
                    s8bVar.U(x, z2);
                }
            }
            a8 a8Var = this.c1;
            if (a8Var != null) {
                ViewPropertyAnimator animate = a8Var.animate();
                if (this.C1.L(this.l1) && this.y1.e && !kha.b()) {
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
        gn gnVar;
        gn gnVar2;
        j1();
        if (this.n1 && (gnVar2 = this.A0) != null) {
            gnVar2.setBounds(0, 0, getMeasuredWidth(), gl.M(40.0f));
        }
        if (this.n1 && (gnVar = this.B0) != null) {
            gnVar.setBounds(0, 0, getMeasuredWidth(), gl.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.e3;
        LinearLayout linearLayout = this.y0;
        n78 n78Var = this.n0;
        if (z) {
            float measuredWidth = (n78Var.getMeasuredWidth() / 2.0f) + n78Var.getX() + linearLayout.getX();
            float measuredHeight = (n78Var.getMeasuredHeight() / 2.0f) + n78Var.getY() + linearLayout.getY();
            int M = gl.M(24.0f);
            float f = M / 2.0f;
            float S1 = gl.S1(this.g3, measuredWidth - f, t43.g.getInterpolation(this.f3));
            float S12 = gl.S1(this.h3, measuredHeight - f, this.f3);
            int V1 = gl.V1(this.f3, this.i3, M);
            if (this.Z2) {
                vl vlVar = this.Y2;
                if (vlVar != null) {
                    float f2 = V1;
                    vlVar.setBounds((int) S1, (int) S12, (int) (S1 + f2), (int) (S12 + f2));
                    this.Y2.draw(canvas);
                }
            } else {
                float f3 = V1;
                ImageReceiver imageReceiver = this.X2;
                imageReceiver.i0(S1, S12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.a3) {
            float measuredWidth2 = (n78Var.getMeasuredWidth() / 2.0f) + n78Var.getX() + linearLayout.getX();
            float measuredHeight2 = (n78Var.getMeasuredHeight() / 2.0f) + n78Var.getY() + linearLayout.getY();
            int M2 = gl.M(120.0f);
            if (!this.Z2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.V2;
                imageReceiver2.i0(f6, f7, f4, f4);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().v()) {
                    this.a3 = false;
                }
            } else {
                xl xlVar = this.W2;
                if (xlVar != null) {
                    float f8 = M2 / 2.0f;
                    xlVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.W2.b(canvas);
                    if (this.W2.c()) {
                        this.W2.d(this);
                        this.W2 = null;
                        this.a3 = false;
                    }
                } else {
                    this.a3 = false;
                }
            }
        }
        f78 f78Var = this.L1;
        if (f78Var != null) {
            uw1 uw1Var2 = f78Var.n2;
            uw1 uw1Var3 = f78Var.o2;
            if (f78Var.getAlpha() != 0.0f && (uw1Var = f78Var.f1) != null && uw1Var.getParent() != null && f78Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(f78Var.f1.getX() + uw1Var2.getX() + uw1Var3.getX() + f78Var.getX(), f78Var.f1.getY() + uw1Var2.getY() + uw1Var3.getY() + f78Var.getY());
                if (f78Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f78Var.getMeasuredWidth(), f78Var.getMeasuredHeight(), (int) (f78Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                f78Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        q69 q69Var;
        q69 q69Var2;
        o05 o05Var;
        float M;
        float f;
        if (view == this.N2) {
            canvas.save();
            canvas.clipRect(0.0f, this.N2.getY(), getMeasuredWidth(), this.N2.getY() + this.N2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        f78 f78Var = this.L1;
        Paint paint = this.X1;
        n78 n78Var = this.n0;
        k88 k88Var = this.h1;
        if (view == f78Var) {
            float f2 = this.a2;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            l88 l88Var = this.y1;
            if (i > 0 && !l88Var.f) {
                k88Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), k88Var.l);
            }
            RectF rectF = k88Var.h;
            RectF rectF2 = k88Var.i;
            RectF rectF3 = k88Var.j;
            rectF.set(this.L1.getX(), this.L1.getY() + this.L1.getAnimatedTop() + gl.M(1.33f), this.L1.getX() + this.L1.getMeasuredWidth(), this.L1.getY() + this.L1.getMeasuredHeight());
            float M2 = gl.M(40.0f);
            if (!l88Var.f) {
                if (this.C2) {
                    M2 += gl.M(46.0f);
                }
                if (this.D2 && this.n1) {
                    M2 += gl.M(46.0f);
                }
                if (n78Var != null && n78Var.getVisibility() == 0) {
                    M2 = (M2 - gl.M(40.0f)) + n78Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = gl.M(46.0f);
                M2 = gl.M(46.0f);
                dl7 dl7Var = this.K1;
                if (dl7Var != null && dl7Var.getVisibility() == 0) {
                    M2 += gl.M(46.0f);
                }
            }
            rectF2.set(gl.M(10.0f) + M, ((this.L1.getY() + this.L1.getMeasuredHeight()) - gl.M(5.0f)) - gl.M(38.0f), (getMeasuredWidth() - gl.M(10.0f)) - M2, (this.L1.getY() + this.L1.getMeasuredHeight()) - gl.M(5.0f));
            this.L1.setTranslationX((1.0f - this.a2) * M);
            if (this.L1.getMeasuredHeight() > gl.M(50.0f)) {
                f = ((1.0f - this.a2) * (this.L1.getMeasuredHeight() - gl.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.L1.getEditField().setTranslationY(me4.A(1.0f, this.a2, -gl.M(2.0f), f));
            float M3 = gl.M(50.0f) / 2.0f;
            gl.W1(this.a2, rectF2, k88Var.h, rectF3);
            jl0 jl0Var = this.V1;
            if (jl0Var != null) {
                jl0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                jl0Var.s(M3);
                jl0Var.setAlpha((int) ((1.0f - this.N3) * (1.0f - this.b2) * 255.0f * getHideInterfaceAlpha()));
                jl0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.a2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (f78Var != null && f78Var.V0(view)) {
            float M4 = gl.M(30.0f);
            RectF rectF4 = k88Var.k;
            RectF rectF5 = k88Var.k;
            rectF4.set(0.0f, view.getY() + gl.M(1.0f), getWidth(), gl.M(20.0f) + getHeight());
            this.K3.rewind();
            this.K3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K3);
            jl0 jl0Var2 = this.W1;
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
            if (view == this.P1 && this.L1 != null) {
                view.setTranslationY(((this.L1.getY() + this.L1.getAnimatedTop()) + (-q69Var.getMeasuredHeight())) - gl.M(18.0f));
            } else {
                if (view == this.b3) {
                    view.setTranslationY((this.y0.getY() + (n78Var.getY() + (-(q69Var2.getMeasuredHeight() - this.b3.getPaddingBottom())))) - gl.M(18.0f));
                } else {
                    s78 s78Var = this.M0;
                    if (view == s78Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (o05Var = this.q3) != null && !o05Var.r) {
                        RecordingCanvas i2 = o05Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i2.drawColor(en2.f(0.2f, -16777216, -1));
                        i2.translate(s78Var.getX(), s78Var.getY());
                        view.draw(i2);
                        o05Var.j();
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
        this.o2 = false;
        this.F2 = true;
        this.l3 = false;
        this.n1 = false;
        this.o1 = false;
        long j = this.l1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        j88 j88Var = this.Y0;
        rb0 rb0Var = this.X0;
        if (i4 >= 0) {
            if (j == pdc.h(this.m2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.m1 = z5;
            TLRPC.User X1 = ce7.s1(this.m2).X1(Long.valueOf(this.l1));
            TL_account.RequirementToContact P2 = ce7.s1(this.m2).P2(this.l1);
            if (!pdc.h(this.m2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.p1 = z6;
            this.r1 = fg3.j(P2);
            rb0Var.q(X1);
            j88Var.a.getImageReceiver().U(X1, rb0Var, null);
            R0(this.l1, true, false);
        } else {
            this.m1 = false;
            this.n1 = true;
            if (!this.C1.g(j)) {
                boolean z7 = g11.a;
            } else {
                this.l3 = true;
            }
            TLRPC.Chat M0 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
            boolean V = fd2.V(M0);
            this.o1 = !V;
            if (!V && ce7.s1(this.m2).N0(-this.l1) == null) {
                rg7.a0(this.m2).F0(-this.l1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.o1 && !fd2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.p1 = z;
            this.r1 = ce7.s1(this.m2).M1(this.l1);
            rb0Var.p(M0);
            j88Var.a.getImageReceiver().U(M0, rb0Var, null);
            R0(this.l1, true, false);
        }
        if (this.u1 && (this.m1 || this.n1)) {
            s8b s8bVar = this.C1;
            long j2 = this.l1;
            ej6 ej6Var = s8bVar.m;
            ylc ylcVar = (ylc) ej6Var.f(j2);
            if (ylcVar == null) {
                ylcVar = new ylc(s8bVar.a, j2, s8bVar);
                ej6Var.k(j2, ylcVar);
            }
            ylcVar.b(true);
        }
        h1();
        this.t1 = i;
        if (i < 0) {
            this.t1 = 0;
        }
        this.G0 = 0L;
        this.I0 = false;
        this.s3 = null;
        this.t3 = null;
        boolean z8 = this.n1;
        s78 s78Var = this.M0;
        cfb cfbVar = this.t0;
        int i5 = 8;
        l88 l88Var = this.y1;
        if (z8) {
            r0();
            if (this.L1 == null && (this.o1 || l88Var.f)) {
                l0();
            }
            if (this.L1 != null) {
                TLRPC.Chat M02 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
                f78 f78Var = this.L1;
                if (l88Var.f || (!A0() && this.o1 && (fd2.q(M02) || fd2.s0(M02)))) {
                    i5 = 0;
                }
                f78Var.setVisibility(i5);
                f78 f78Var2 = this.L1;
                boolean z9 = l88Var.f;
                v0(true);
                f78Var2.U1(z9);
                f78 f78Var3 = this.L1;
                if (l88Var.f && !v0(true) && (this.f2 || this.L1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                f78Var3.b2(z4, true);
                hu3 editField = this.L1.getEditField();
                long j3 = this.l1;
                TL_stories.StoryItem storyItem = l88Var.a;
                cfbVar.getClass();
                editField.setText(cfb.x(j3, storyItem));
                this.L1.M1(this.m2, this.l1);
                this.L1.C2(M02, null);
            }
            gn gnVar = this.A0;
            g63 g63Var = this.l0;
            if (gnVar == null) {
                gn gnVar2 = new gn(false, false, false);
                this.A0 = gnVar2;
                n78 n78Var = this.n0;
                gnVar2.setCallback(n78Var);
                this.A0.u(g63Var.h(pqb.G6));
                this.A0.w(gl.M(14.0f));
                this.C0 = new lm(n78Var);
            }
            n78 n78Var2 = this.z0;
            if (n78Var2 != null && this.B0 == null) {
                gn gnVar3 = new gn(false, false, false);
                this.B0 = gnVar3;
                gnVar3.setCallback(n78Var2);
                this.B0.u(g63Var.h(pqb.G6));
                this.B0.w(gl.M(14.0f));
                this.D0 = new lm(n78Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.k1 = getStoriesCount();
            s78Var.invalidate();
            invalidate();
        } else if (this.m1) {
            r0();
            boolean z10 = l88Var.f;
            n78 n78Var3 = this.G1;
            if (z10) {
                n78Var3.setVisibility(8);
                if (this.L1 == null) {
                    l0();
                }
                this.L1.setVisibility(0);
            } else {
                n78Var3.setVisibility(0);
                f78 f78Var4 = this.L1;
                if (f78Var4 != null) {
                    f78Var4.setVisibility(8);
                }
            }
            f78 f78Var5 = this.L1;
            if (f78Var5 != null) {
                boolean z11 = l88Var.f;
                v0(true);
                f78Var5.U1(z11);
                f78 f78Var6 = this.L1;
                if (l88Var.f && !v0(true) && (this.f2 || this.L1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f78Var6.b2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.j1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(cfbVar.P0));
                    if (indexOf < 0 && !this.j1.isEmpty()) {
                        if (cfbVar.P0 > ((Integer) this.j1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (cfbVar.P0 < ((Integer) b00.g(1, this.j1)).intValue()) {
                            indexOf = this.j1.size() - 1;
                        }
                    }
                    this.t1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.g1.isEmpty();
                    ArrayList arrayList2 = this.f1;
                    if (!isEmpty) {
                        this.t1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.C1.f.get(this.l1)) {
                                this.t1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            c1(false);
            s78Var.invalidate();
            invalidate();
        } else {
            if (this.L1 == null) {
                l0();
            }
            if (this.p1 && this.Q1 == null) {
                p0();
            }
            if (this.Q1 != null) {
                if (this.p1 || this.q1) {
                    e1();
                }
                LinearLayout linearLayout = this.Q1;
                if ((this.p1 && !l88Var.f) || this.q1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            sab sabVar = this.T1;
            if (sabVar != null) {
                sabVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            f78 f78Var7 = this.L1;
            if (f78Var7 != null) {
                if (!A0() && !cec.C(this.l1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                f78Var7.setVisibility(i2);
                f78 f78Var8 = this.L1;
                boolean z12 = l88Var.f;
                v0(true);
                f78Var8.U1(z12);
                f78 f78Var9 = this.L1;
                if (l88Var.f && !v0(true) && (this.f2 || this.L1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f78Var9.b2(z2, true);
                hu3 editField2 = this.L1.getEditField();
                long j4 = this.l1;
                TL_stories.StoryItem storyItem2 = l88Var.a;
                cfbVar.getClass();
                editField2.setText(cfb.x(j4, storyItem2));
                this.L1.M1(this.m2, this.l1);
                TLRPC.UserFull Y1 = ce7.s1(this.m2).Y1(this.l1);
                if (Y1 != null) {
                    this.L1.C2(null, Y1);
                } else {
                    ce7.s1(this.m2).f3(ce7.s1(this.m2).X1(Long.valueOf(this.l1)), this.j2, false, null);
                }
            }
            this.k1 = getStoriesCount();
            n78 n78Var4 = this.G1;
            if (n78Var4 != null) {
                n78Var4.setVisibility(8);
            }
            s78Var.invalidate();
            invalidate();
        }
        h0(false);
    }

    public final void e1() {
        int i;
        boolean z = this.q1;
        TextView textView = this.R1;
        if (z) {
            if (textView != null) {
                textView.setText(sc6.M0(2131748569, null));
            }
            TextView textView2 = this.S1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.o1) {
                i = 2131744311;
            } else {
                i = 2131744139;
            }
            textView.setText(sc6.M0(i, null));
        }
        TextView textView3 = this.S1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.S1.setText(sc6.M0(2131744138, null));
        }
    }

    public final void f0() {
        w78 w78Var = this.u0;
        if (w78Var.W.w()) {
            w78Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.j1;
        cfb cfbVar = this.t0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.g1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((r8b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == cfbVar.P0) {
                        this.t1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.j1.indexOf(Integer.valueOf(cfbVar.P0));
            if (indexOf < 0 && !this.j1.isEmpty()) {
                if (cfbVar.P0 > ((Integer) this.j1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (cfbVar.P0 < ((Integer) b00.g(1, this.j1)).intValue()) {
                    indexOf = this.j1.size() - 1;
                }
            }
            this.t1 = i + indexOf;
        } else {
            int i3 = cfbVar.e1.get(this.l1, -1);
            this.t1 = i3;
            if (i3 == -1 && !cfbVar.N0 && (peerStories = this.e1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.f1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.e1.max_read_id) {
                        this.t1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.t1 == -1) {
            this.t1 = 0;
        }
    }

    public final void g0() {
        if (this.u1) {
            ((teb) this.A1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.n3;
        if (a8Var != null && this.m3 != null && a8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(cfb.B1 - 0.2f) < 0.05f) {
                    this.n3.setSubtext(sc6.M0(2131743218, null));
                } else if (Math.abs(cfb.B1 - 0.5f) < 0.05f) {
                    this.n3.setSubtext(sc6.M0(2131743220, null));
                } else if (Math.abs(cfb.B1 - 1.0f) < 0.05f) {
                    this.n3.setSubtext(sc6.M0(2131743221, null));
                } else if (Math.abs(cfb.B1 - 1.5f) < 0.05f) {
                    this.n3.setSubtext(sc6.M0(2131743222, null));
                } else {
                    int i = (Math.abs(cfb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(cfb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    a8 a8Var2 = this.n3;
                    if (i < 0) {
                        a8Var2.setSubtext(sc6.M0(2131743219, null));
                    } else {
                        a8Var2.setSubtext(sc6.a0(null, null, 2131743223, lra.a(cfb.B1).concat("x")));
                    }
                }
            }
            this.m3.C0(z, cfb.B1);
        }
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.j1;
    }

    public long getCurrentPeer() {
        return this.l1;
    }

    public int getListPosition() {
        return this.v1;
    }

    public Bitmap getPlayingBitmap() {
        s78 s78Var = this.M0;
        Bitmap createBitmap = Bitmap.createBitmap(s78Var.getWidth(), s78Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.t1;
    }

    public s8b getStoriesController() {
        return ce7.s1(this.m2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.n2, this.f1.size()) + this.g1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.f1;
    }

    public final void h0(boolean z) {
        int i;
        if (this.L1 != null && this.P2 && this.K0) {
            t68 t68Var = this.y3;
            gl.r(t68Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.C1.B;
            this.L1.P(true);
            boolean z2 = this.p1;
            l88 l88Var = this.y1;
            if ((z2 && !l88Var.f) || this.q1) {
                this.U2 = false;
                this.L1.setEnabled(false);
                this.L1.W1(" ", z);
            } else if (this.r1 > 0) {
                this.U2 = false;
                this.L1.setEnabled(true);
                this.L1.W1(b2b.S0(sc6.a0(null, null, 2131743573, sc6.E(this.r1, ','))), z);
            } else {
                if (!l88Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.m2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.U2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.m2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = sc6.a0(null, null, 2131744537, String.format(locale, "%02d:%02d", 99, 99));
                        this.L1.setEnabled(true);
                        int i5 = ((((int) this.L1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.L1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.L1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.L1.getEditField().getMeasuredWidth() ? 0 : -1));
                        f78 f78Var = this.L1;
                        if (i5 >= 0) {
                            String a02 = sc6.a0(null, null, 2131744537, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            f78Var.e = a02;
                            f78Var.f = format;
                            f78Var.y2(z);
                        } else {
                            f78Var.W1(sc6.a0(null, null, 2131744538, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        gl.e3(t68Var, 1000L);
                        return;
                    }
                }
                this.U2 = false;
                this.L1.setEnabled(true);
                boolean z3 = l88Var.f;
                f78 f78Var2 = this.L1;
                if (z3) {
                    long starsPrice = f78Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    f78 f78Var3 = this.L1;
                    if (i6 > 0) {
                        f78Var3.W1(b2b.Y0(false, sc6.a0(null, null, 2131751961, sc6.E((int) starsPrice, ',')), this.L1.j7), z);
                        fn2 fn2Var = this.L1.j7[0];
                        if (fn2Var != null) {
                            fn2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    f78Var3.W1(sc6.M0(2131751962, null), z);
                    return;
                }
                if (this.o1) {
                    i = 2131745969;
                } else {
                    i = 2131745974;
                }
                f78Var2.W1(sc6.M0(i, null), z);
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        l8b l8bVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.f1;
        arrayList.clear();
        cfb cfbVar = this.t0;
        if (cfbVar.N0) {
            if (!cfbVar.S0) {
                arrayList.add(cfbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.j1;
            int i = 0;
            ArrayList arrayList3 = this.g1;
            if (arrayList2 != null && (l8bVar = cfbVar.O0) != null) {
                if (l8bVar instanceof f8b) {
                    arrayList3.clear();
                    ArrayList E = ce7.s1(this.m2).O1().E(this.l1);
                    String str = ((f8b) cfbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            r8b r8bVar = (r8b) E.get(i2);
                            rab rabVar = r8bVar.c;
                            if (rabVar != null && !rabVar.g && TextUtils.equals(rabVar.K0, str)) {
                                arrayList3.add(r8bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.j1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    y57 f = cfbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (cfbVar.O0 != null) {
                while (i < cfbVar.O0.i.size()) {
                    arrayList.add(((y57) cfbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = cfbVar.Q0;
                if (peerStories != null && fg3.n(peerStories.peer) == this.l1) {
                    x = cfbVar.Q0;
                    this.e1 = x;
                } else {
                    x = this.C1.x(this.l1);
                    this.e1 = x;
                    if (x == null) {
                        x = this.C1.y(this.l1);
                        this.e1 = x;
                    }
                }
                this.n2 = 0;
                if (x != null) {
                    this.n2 = x.stories.size();
                    arrayList.addAll(this.e1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.C1.E(this.l1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.k1 = getStoriesCount();
    }

    public final boolean i0() {
        if (this.c3) {
            if (this.b3.getReactionsWindow() != null) {
                int i = this.i2;
                q69 q69Var = this.b3;
                if (i > 0) {
                    gl.u1(q69Var.getReactionsWindow().c);
                    return true;
                }
                q69Var.getReactionsWindow().d();
                return true;
            }
            W0(false);
            return true;
        }
        q78 q78Var = this.T0;
        if (q78Var != null) {
            jh5 jh5Var = q78Var.c;
            if (jh5Var != null) {
                jh5Var.f(true);
                q78Var.c = null;
            }
            q78Var.b = null;
            q78Var.invalidate();
            q78Var.b(false);
        }
        w78 w78Var = this.u0;
        if (w78Var.W.w()) {
            w78Var.W.e(false);
            return true;
        }
        jh5 jh5Var2 = this.p0;
        if (jh5Var2 != null) {
            jh5Var2.f(true);
        }
        jh5 jh5Var3 = this.q0;
        if (jh5Var3 != null) {
            jh5Var3.f(true);
        }
        kh5 kh5Var = this.G2;
        if (kh5Var != null) {
            kh5Var.a();
        }
        h88 h88Var = this.d1;
        if (h88Var != null && h88Var.a) {
            h88Var.a();
            return true;
        }
        f78 f78Var = this.L1;
        if (f78Var != null && f78Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.l0, getContext());
            boolean z = this.L1.d1;
            hd hdVar = alertDialog$Builder.a;
            if (z) {
                hdVar.S = sc6.M0(2131751352, null);
                hdVar.U = sc6.M0(2131751353, null);
            } else {
                hdVar.S = sc6.M0(2131751349, null);
                hdVar.U = sc6.M0(2131751350, null);
            }
            alertDialog$Builder.j(sc6.M0(2131751351, null), new r68(this, (byte) 1));
            alertDialog$Builder.g(sc6.M0(2131751728, null), null);
            ((teb) this.A1).h(hdVar);
            return true;
        }
        q69 q69Var2 = this.P1;
        if (q69Var2 != null && q69Var2.getReactionsWindow() != null && !this.P1.getReactionsWindow().r) {
            this.P1.getReactionsWindow().d();
            return true;
        }
        f78 f78Var2 = this.L1;
        if (f78Var2 != null && f78Var2.U0()) {
            int i2 = this.i2;
            f78 f78Var3 = this.L1;
            if (i2 > 0) {
                gl.u1(f78Var3.getEmojiView());
                return true;
            }
            f78Var3.O0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= gl.M(20.0f)) {
            f78 f78Var4 = this.L1;
            if (f78Var4 != null) {
                long j = this.l1;
                TL_stories.StoryItem storyItem = this.y1.a;
                Editable editText = f78Var4.getEditText();
                this.t0.getClass();
                cfb.N(j, storyItem, editText);
            }
            gl.u1(this.L1);
            return true;
        } else if (w78Var.getVisibility() != 0 || w78Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            w78Var.D();
            this.Q2 = false;
            this.M0.invalidate();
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
        l88 l88Var = this.y1;
        TL_stories.StoryItem storyItem = l88Var.a;
        if (storyItem == null) {
            storyItem = l88Var.c;
        }
        boolean z5 = this.n1;
        if (z5 || this.m1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                cfb cfbVar = this.t0;
                n78 n78Var = this.n0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    gn gnVar = this.B0;
                    if (gnVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.F0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        gnVar.t(num, z4, true);
                        this.F0 = true;
                    } else {
                        this.F0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        gn gnVar2 = this.A0;
                        String num2 = Integer.toString(i3);
                        if (z && this.E0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        gnVar2.t(num2, z3, true);
                        this.E0 = true;
                        z2 = true;
                    } else {
                        this.E0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        lm lmVar = this.C0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        lmVar.e(true, f2);
                        lm lmVar2 = this.D0;
                        if (lmVar2 != null) {
                            if (this.F0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            lmVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
                    if ((!this.o1 || (!fd2.q(M03) && !fd2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.k2;
                        if (cfbVar.O0 == null) {
                            M02 = sc6.M0(2131747846, null);
                        } else {
                            M02 = sc6.M0(2131747845, null);
                        }
                        textView.setText(M02);
                        this.k2.setTranslationX(gl.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new fn2(2131231190, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) gl.p0(storyItem.views.views_count, 0));
                        this.k2.setText(spannableStringBuilder);
                    } else {
                        this.k2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = n78Var.getLayoutParams();
                    float M = gl.M(40.0f);
                    if (this.E0) {
                        f = this.A0.d + gl.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.G1.getLayoutParams()).rightMargin = gl.M(40.0f) + n78Var.getLayoutParams().width;
                    n78 n78Var2 = this.z0;
                    if (n78Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = n78Var2.getLayoutParams();
                        float M2 = gl.M(40.0f);
                        if (this.F0) {
                            f4 = this.B0.d + gl.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.G1.getLayoutParams()).rightMargin += n78Var2.getLayoutParams().width;
                        n78Var2.requestLayout();
                    }
                    this.G1.requestLayout();
                    n78Var.requestLayout();
                    this.l2.setVisibility(8);
                    this.p2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = l88Var.a;
                    q78 q78Var = this.T0;
                    if (storyItem2 == null) {
                        q78Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < q78Var.getChildCount(); i4++) {
                        if (q78Var.getChildAt(i4) instanceof scb) {
                            ((scb) q78Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject b2 = ce7.s1(this.m2).b2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (b2 != null) {
                                this.l2.b(i7, this.m2, b2);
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
                        pz1Var = this.l2;
                        if (i8 >= i) {
                            break;
                        }
                        pz1Var.b(i8, this.m2, null);
                        i8++;
                    }
                    pz1Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        fn2 fn2Var = new fn2(2131231987, 0);
                        fn2Var.y = -53704;
                        fn2Var.n = gl.M(0.2f);
                        spannableStringBuilder2.setSpan(fn2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        fn2 fn2Var2 = new fn2(2131231978, 0);
                        fn2Var2.y = -14161823;
                        fn2Var2.n = gl.M(0.2f);
                        spannableStringBuilder2.setSpan(fn2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.k2.setText(spannableStringBuilder2);
                    pz1 pz1Var2 = this.l2;
                    if (i7 == 0) {
                        pz1Var2.setVisibility(8);
                        this.k2.setTranslationX(gl.M(16.0f));
                    } else {
                        pz1Var2.setVisibility(0);
                        this.k2.setTranslationX(gl.M(10.0f) + dp1.h(i7, 1, gl.M(20.0f), gl.M(24.0f) + gl.M(13.0f)));
                    }
                    this.p2.setVisibility(0);
                } else {
                    TextView textView2 = this.k2;
                    if (cfbVar.O0 == null) {
                        M0 = sc6.M0(2131747846, null);
                    } else {
                        M0 = sc6.M0(2131747845, null);
                    }
                    textView2.setText(M0);
                    this.k2.setTranslationX(gl.M(16.0f));
                    this.l2.setVisibility(8);
                    this.p2.setVisibility(8);
                }
                n78Var.getLayoutParams().width = gl.M(40.0f);
                this.y0.requestLayout();
                return;
            }
            this.k2.setText("");
            this.p2.setVisibility(8);
            this.l2.setVisibility(8);
        }
    }

    public final void j0() {
        if (this.s2 == null) {
            g41 g41Var = new g41(this, getContext(), this.l0);
            this.s2 = g41Var;
            g41Var.W3 = new j78(this);
            g41Var.d2.g0();
            g41 g41Var2 = this.s2;
            g41Var2.Q1 = true;
            g41Var2.a1();
            g41 g41Var3 = this.s2;
            g41Var3.R1 = new k78(this);
            g41Var3.V0().setText(this.L1.getFieldText());
        }
    }

    public final void j1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        f78 f78Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        n78 n78Var;
        ImageView imageView;
        w78 w78Var;
        n78 n78Var2;
        boolean z2;
        float f11;
        q69 q69Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((teb) this.A1).d.W;
        if (this.v2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        lm lmVar = this.y2;
        lmVar.e(false, f);
        int i4 = this.d2;
        if (i4 != 0 && this.e2) {
            f2 = bwe.a(this.r2 / i4, 0.0f, 1.0f);
        } else if (this.f2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        lm lmVar2 = this.G3;
        float f16 = lmVar2.c;
        lm lmVar3 = this.H3;
        float f17 = lmVar3.c;
        lm lmVar4 = this.I3;
        float f18 = lmVar4.c;
        if (this.q2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        lmVar2.e(false, f3);
        if (!this.S2) {
            f78 f78Var2 = this.L1;
            if (f78Var2 != null && !TextUtils.isEmpty(f78Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            lmVar3.e(false, f14);
        }
        f78 f78Var3 = this.L1;
        if (f78Var3 != null && f78Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        lmVar4.e(false, f4);
        final f78 f78Var4 = this.L1;
        if (f78Var4 != null) {
            m88 m88Var = f78Var4.c8;
            f5 = 1.0f;
            int backgroundTop = f78Var4.getBackgroundTop();
            int i5 = f78Var4.Z7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (f78Var4.I2 + i5) - backgroundTop;
                f78Var4.setAnimatedTop(i6);
                m88Var.F2 = true;
                ValueAnimator valueAnimator = m88Var.O1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    m88Var.O1.cancel();
                }
                View view = f78Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    f78Var4.v2.setTranslationY(((1.0f - f78Var4.getTopViewEnterProgress()) * f78Var4.v2.getLayoutParams().height) + f78Var4.I2);
                }
                m88Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                m88Var.O1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        f78 f78Var5 = f78Var4;
                        switch (b) {
                            case 0:
                                f78Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                m88 m88Var2 = f78Var5.c8;
                                m88Var2.F2 = true;
                                m88Var2.invalidate();
                                f78Var5.invalidate();
                                return;
                            default:
                                f78Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                m88Var.O1.addListener(new yd5(f78Var4, (byte) 27));
                m88Var.O1.setDuration(250L);
                m88Var.O1.setInterpolator(ib2.V);
                m88Var.O1.start();
                f78Var4.Z7 = 0;
            }
            if (f78Var4.c4) {
                float scrollY = (f78Var4.b8 - f78Var4.F0.getScrollY()) + (f78Var4.a8 - f78Var4.F0.getMeasuredHeight());
                wx1 wx1Var = f78Var4.F0;
                wx1Var.setOffsetY(wx1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f78Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        f78 f78Var5 = f78Var4;
                        switch (b) {
                            case 0:
                                f78Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                m88 m88Var2 = f78Var5.c8;
                                m88Var2.F2 = true;
                                m88Var2.invalidate();
                                f78Var5.invalidate();
                                return;
                            default:
                                f78Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = f78Var4.Y7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                f78Var4.Y7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(ib2.V);
                ofFloat2.start();
                f78Var4.c4 = false;
                m88Var.j1();
            }
            f78Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        f78 f78Var5 = this.L1;
        if (f78Var5 != null && f78Var5.U0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.h2;
        Paint paint = this.X1;
        if (z3) {
            paint.setColor(en2.f(this.a2, -14933463, pqb.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.N3) * me4.z(f19, this.b2, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(en2.o(-16777216, (int) ((f5 - this.N3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.F2;
        cfb cfbVar = this.t0;
        if (z4 || this.J3 != cfbVar.e0 || lmVar.c != this.A2 || this.c2 != this.r2 || f2 != this.a2 || f15 != this.b2 || f16 != lmVar2.c || z || f18 != lmVar4.c || f17 != lmVar3.c) {
            this.F2 = false;
            this.c2 = this.r2;
            int i7 = (lmVar.c > this.A2 ? 1 : (lmVar.c == this.A2 ? 0 : -1));
            s78 s78Var = this.M0;
            if (i7 != 0) {
                s78Var.invalidate();
            }
            if (f15 != 0.0f) {
                s78Var.setLayerType(2, null);
            } else {
                s78Var.setLayerType(0, null);
            }
            this.A2 = lmVar.c;
            this.b2 = f15;
            this.a2 = f2;
            this.J3 = cfbVar.e0;
            float height = this.r2 - (getHeight() - s78Var.getBottom());
            if (this.L1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = f78Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.Y1 - (getHeight() - s78Var.getBottom());
            f78 f78Var6 = this.L1;
            if (f78Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = f78Var6.getHeightWithTopView();
                if (this.f2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            f78 f78Var7 = this.L1;
            if (f78Var7 != null) {
                if (this.N1 != null) {
                    ImageView suggestButton = f78Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.N1.p(1.0f, -(gl.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.N1.setTranslationY(-((getHeight() - this.L1.getY()) + gl.M(6.0f)));
                }
                hu3 editField = this.L1.getEditField();
                paa senderSelectView = this.L1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float S1 = gl.S1(0.88f, 1.0f, f2);
                    editField.setScaleX(S1);
                    editField.setScaleY(S1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float S12 = gl.S1(0.8f, f13, f2);
                    senderSelectView.setScaleX(S12);
                    senderSelectView.setScaleY(S12);
                    senderSelectView.setTranslationY(gl.V1(f2, -gl.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.h2) {
                M = 0.0f;
            } else {
                M = gl.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.h2 && !this.f2) {
                i = gl.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (gl.M(f8) * f2) + max3;
            a78 a78Var = this.v0;
            fu fuVar = a78Var.c;
            a78Var.L = M2;
            if (Math.abs(a78Var.M - max4) > 0.1f) {
                a78Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                fuVar.setPadding(gl.M(8.0f), Math.max(0, ((int) max4) - fuVar.getTop()) + gl.M(7.5f), gl.M(8.0f), gl.M(7.5f));
                if (!fuVar.canScrollVertically(1)) {
                    a78Var.d.g1(0, gl.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            a78Var.setTranslationY(-a78Var.L);
            a78Var.invalidate();
            bb6 bb6Var = cfbVar.E0;
            if (bb6Var != null) {
                bb6Var.setKeyboardOffset(max);
            }
            q69 q69Var2 = this.P1;
            l88 l88Var = this.y1;
            if (q69Var2 != null) {
                if (this.a2 > 0.0f && (l88Var == null || !l88Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                q69Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                n78Var = this.z0;
                imageView = this.x0;
                w78Var = this.u0;
                n78Var2 = this.n0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.G1 && childAt.getTag(2131296593) == null && childAt != w78Var.W.m(getContext())) {
                    f78 f78Var8 = this.L1;
                    if (f78Var8 != null && childAt == f78Var8.getEmojiView()) {
                        childAt.setTranslationY(this.L1.getEmojiView().getMeasuredHeight() - this.r2);
                    } else if (childAt instanceof kh5) {
                        kh5 kh5Var = (kh5) childAt;
                        View view2 = kh5Var.c;
                        if (view2 != null) {
                            kh5Var.d(view2);
                        }
                    } else if (childAt != this.t2 && childAt != s78Var && childAt != imageView && childAt != this.y0 && childAt != n78Var && childAt != this.G2 && childAt != this.N1 && childAt != n78Var2 && ((q69Var = this.b3) == null || q69Var.getReactionsWindow() == null || childAt != this.b3.getReactionsWindow().c)) {
                        float f20 = this.a2;
                        f20 = (childAt == this.H1 || childAt == this.J1 || childAt == this.K1 || childAt == this.I1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.u2) * f21) - (gl.M(7.0f) * f20)) - this.r2) - (gl.M(f10) * f21)) - (gl.M(20.0f) * cfbVar.e0);
                        if (childAt == this.H1 || childAt == this.J1 || childAt == this.K1 || childAt == this.I1) {
                            M3 += this.r2;
                        }
                        if (this.h2) {
                            f12 = (1.0f - this.b2) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.L2) {
                            M3 = cfbVar.e0 * (-gl.M(20.0f));
                        }
                        if (childAt == this.N2) {
                            M3 -= this.L1.getMeasuredHeight() - this.L1.getAnimatedTop();
                            f12 = this.a2;
                            childAt.invalidate();
                        }
                        if (childAt == this.M1) {
                            M3 -= this.L1.getMeasuredHeight() - this.L1.getAnimatedTop();
                            f12 *= this.a2;
                        }
                        if (childAt == this.P1) {
                            float f22 = (1.0f - lmVar3.c) * (1.0f - f18) * (1.0f - lmVar2.c) * this.a2;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.P1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            f78 f78Var9 = this.L1;
                            if (f78Var9 == null || childAt != f78Var9.D2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.G1) {
                    if (this.h2) {
                        childAt.setAlpha((1.0f - this.N3) * (1.0f - this.b2) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.N3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.N3) * f26);
            n78Var2.setAlpha((1.0f - this.N3) * f26);
            if (n78Var != null) {
                n78Var.setAlpha((1.0f - this.N3) * f26);
            }
            for (int i9 = 0; i9 < s78Var.getChildCount(); i9++) {
                View childAt2 = s78Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.w0) {
                    j88 j88Var = this.Y0;
                    b6 b6Var = this.i0;
                    if (childAt2 != j88Var && childAt2 != this.g0 && childAt2 != this.h0 && childAt2 != b6Var && childAt2 != this.G1 && childAt2 != w78Var && childAt2 != this.m0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.O2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.N3;
                        if (childAt2 == w78Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.L1 != null) {
                float M4 = gl.M(40.0f);
                if (!l88Var.f) {
                    if (this.C2) {
                        M4 += gl.M(46.0f);
                    }
                    if (this.D2 && this.n1) {
                        M4 += gl.M(46.0f);
                    }
                    if (n78Var2.getVisibility() == 0) {
                        M4 = (M4 - gl.M(40.0f)) + n78Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = gl.M(46.0f);
                    M4 = gl.M(46.0f);
                    dl7 dl7Var = this.K1;
                    if (dl7Var != null && dl7Var.getVisibility() == 0) {
                        M4 += gl.M(46.0f);
                    }
                    f25 = M5;
                }
                f78 f78Var10 = this.L1;
                float f28 = -gl.M(10.0f);
                float f29 = -(gl.M(10.0f) + M4 + f25);
                float f30 = this.a2;
                if ((this.C2 || this.o1) && !l88Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f78Var10.S1(f28, f29, f30, z2);
                if (this.L1.getEmojiView() != null) {
                    this.L1.getEmojiView().setAlpha(this.a2);
                }
            }
        }
    }

    public final void k0() {
        if (this.H1 == null && getContext() != null) {
            mn2 mn2Var = new mn2(getContext(), this.r3);
            this.H1 = mn2Var;
            mn2Var.setOnClickListener(new u68(this, (byte) 5));
            addView(this.H1, que.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void l0() {
        g63 g63Var = this.l0;
        f78 f78Var = new f78(this, gl.X(getContext()), this, new pu0(g63Var, (byte) 4));
        this.L1 = f78Var;
        hu3 editField = f78Var.getEditField();
        editField.getClass();
        zt3 zt3Var = new zt3(editField, (byte) 0);
        editField.u0 = zt3Var;
        zt3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        zt3 zt3Var2 = new zt3(editField, (byte) 1);
        editField.v0 = zt3Var2;
        zt3Var2.b = 5;
        zt3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.L1.getEditField().setScaleX(0.0f);
        this.L1.setOverrideKeyboardAnimation(true);
        this.L1.setClipChildren(false);
        this.L1.setDelegate(new g78(this));
        setDelegate(this.L1);
        f78 f78Var2 = this.L1;
        f78Var2.i6 = false;
        f78Var2.j6 = true;
        if (this.y1.f) {
            f78Var2.G1(false, false, false);
        } else {
            f78Var2.G1(true, true, false);
        }
        this.L1.updateColors();
        f78 f78Var3 = this.L1;
        f78Var3.k6 = true;
        addView(f78Var3, que.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.x3 != null) {
            this.L1.I2(false);
        }
        this.L1.v3 = this.j2;
        c30 c30Var = this.w2;
        ((ArrayList) c30Var.g).add(this.M0);
        ((ArrayList) c30Var.g).add(this);
        if (this.K0) {
            this.L1.j1();
        }
        h0(false);
        if (A0()) {
            this.L1.setVisibility(8);
        }
        yz1 yz1Var = new yz1(getContext(), g63Var, this.r3, this.p3);
        this.M1 = yz1Var;
        yz1Var.setOnClickListener(new r68(this, (byte) 2));
        addView(this.M1, que.e(57, 300, 85));
        this.M1.setVisibility(8);
        this.L1.setSideButtonsForAttach(this.M1);
        this.s0 = getChildCount();
    }

    public final void m0() {
        if (this.T1 != null) {
            return;
        }
        sab sabVar = new sab(getContext(), this.l0);
        this.T1 = sabVar;
        sabVar.setOnClickListener(new u68(this, (byte) 7));
        this.T1.setAlpha(0.0f);
        this.T1.setVisibility(8);
        addView(this.T1, que.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        boolean z;
        if (this.K1 == null && getContext() != null) {
            dl7 dl7Var = new dl7(getContext(), this.r3);
            this.K1 = dl7Var;
            dl7Var.setOnClickListener(new u68(this, (byte) 9));
            dl7 dl7Var2 = this.K1;
            ab6 ab6Var = ab6.N;
            boolean z2 = true;
            if (ab6Var != null && ab6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            dl7Var2.b(z, false);
            dl7 dl7Var3 = this.K1;
            ab6 ab6Var2 = ab6.N;
            if (ab6Var2 != null && !ab6Var2.G) {
                z2 = false;
            }
            dl7Var3.a(z2, false);
            addView(this.K1, que.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void o0() {
        if (this.J1 == null && getContext() != null) {
            this.I1 = new xw7(getContext(), this.m2);
            yw7 yw7Var = new yw7(getContext(), this.I1, this.r3);
            this.J1 = yw7Var;
            yw7Var.setOnClickListener(new u68(this, (byte) 10));
            this.J1.setOnLongClickListener(new w68(this, (byte) 1));
            addView(this.J1, que.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.I1, que.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K0 = true;
        this.O0.I();
        this.Q0.I();
        this.P0.I();
        this.V2.I();
        this.X2.I();
        f78 f78Var = this.L1;
        if (f78Var != null) {
            f78Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.R0;
            if (i < arrayList.size()) {
                ((x59) arrayList.get(i)).b(true);
                i++;
            } else {
                ep7.f(this.m2).b(this, ep7.T);
                ep7.f(this.m2).b(this, ep7.G2);
                ep7.f(this.m2).b(this, ep7.y5);
                ep7.f(this.m2).b(this, ep7.o3);
                ep7.f(this.m2).b(this, ep7.A5);
                ep7.f(this.m2).b(this, ep7.G5);
                ep7.f(this.m2).b(this, ep7.d3);
                ep7.f(this.m2).b(this, ep7.k3);
                ep7.f(this.m2).b(this, ep7.E);
                ep7.e().b(this, ep7.l4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K0 = false;
        this.O0.K();
        this.Q0.K();
        this.P0.K();
        this.V2.K();
        this.X2.K();
        f78 f78Var = this.L1;
        if (f78Var != null) {
            f78Var.i1();
        }
        vl vlVar = this.Y2;
        if (vlVar != null) {
            vlVar.o(this);
            this.Y2 = null;
        }
        xl xlVar = this.W2;
        if (xlVar != null) {
            xlVar.d(this);
            this.W2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.R0;
            if (i < arrayList.size()) {
                ((x59) arrayList.get(i)).b(false);
                i++;
            } else {
                ep7.f(this.m2).n(this, ep7.T);
                ep7.f(this.m2).n(this, ep7.G2);
                ep7.f(this.m2).n(this, ep7.y5);
                ep7.f(this.m2).n(this, ep7.o3);
                ep7.f(this.m2).n(this, ep7.A5);
                ep7.f(this.m2).n(this, ep7.G5);
                ep7.f(this.m2).n(this, ep7.d3);
                ep7.f(this.m2).n(this, ep7.k3);
                ep7.f(this.m2).n(this, ep7.E);
                ep7.e().n(this, ep7.l4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h1.d.setBounds(0, 0, getMeasuredWidth(), gl.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m88.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a2 = -1.0f;
        this.F2 = true;
        invalidate();
    }

    public final void p0() {
        int i;
        if (this.Q1 != null) {
            return;
        }
        if (this.L1 == null) {
            l0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Q1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231983);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.R1 = textView;
        textView.setTextColor(-8026747);
        this.R1.setTextSize(1, 16.0f);
        TextView textView2 = this.R1;
        if (this.o1) {
            i = 2131744311;
        } else {
            i = 2131744139;
        }
        textView2.setText(sc6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.S1 = textView3;
        textView3.setTextColor(-1);
        this.S1.setTextSize(1, 12.0f);
        TextView textView4 = this.S1;
        int M = gl.M(40.0f);
        textView4.setBackground(pqb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.S1.setGravity(17);
        g1f.a(this.S1);
        this.S1.setText(sc6.M0(2131744138, null));
        this.S1.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
        this.Q1.addView(imageView, que.t(22, 22, 16, 12, 1, 4, 0));
        this.Q1.addView(this.R1, que.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.Q1.addView(this.S1, que.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.L1.addView(this.Q1, que.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void q0() {
        if (this.L2 != null) {
            return;
        }
        wb wbVar = new wb(getContext(), (byte) 29);
        this.L2 = wbVar;
        wbVar.setTextSize(1, 14.0f);
        this.L2.setTextColor(en2.f(0.5f, -16777216, -1));
        this.L2.setGravity(19);
        this.L2.setText(sc6.M0(2131744137, null));
        addView(this.L2, que.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void r0() {
        if (this.G1 != null) {
            return;
        }
        n78 n78Var = new n78(this, getContext(), (byte) 0);
        this.G1 = n78Var;
        n78Var.setClickable(true);
        addView(this.G1, que.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        b81 b81Var = new b81(this, getContext());
        this.p2 = b81Var;
        b81Var.setOnClickListener(new u68(this, (byte) 8));
        this.G1.addView(this.p2, que.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        pz1 pz1Var = new pz1((byte) 1, getContext(), false);
        this.l2 = pz1Var;
        pz1Var.setAvatarsTextSize(gl.M(18.0f));
        this.G1.addView(this.l2, que.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.k2 = textView;
        textView.setTextSize(1, 14.0f);
        this.k2.setTextColor(-1);
        this.G1.addView(this.k2, que.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.h1.s);
        b81 b81Var2 = this.p2;
        int M = gl.M(15.0f);
        int o = en2.o(-1, 120);
        b81Var2.setBackground(pqb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(pqb.N(en2.o(-1, 120), -gl.M(2.0f), -gl.M(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!A0() && !this.y1.f) {
            boolean p = pdc.h(this.m2).p();
            g63 g63Var = this.l0;
            if (p) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, sc6.M0(2131744536, null), false, g63Var).setOnClickListener(new u68(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232177);
            drawable.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            b78 b78Var = new b78(getContext().getDrawable(2131232389), drawable, (byte) 0);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232401, sc6.M0(2131744536, null), false, g63Var);
            c.setOnClickListener(new u68(this, (byte) 13));
            c.setIcon(b78Var);
        }
    }

    public void setAccount(int i) {
        this.m2 = i;
        this.C1 = ce7.s1(i).e0;
        this.U0.b = i;
        q69 q69Var = this.P1;
        if (q69Var != null) {
            q69Var.setCurrentAccount(i);
            this.P1.m(null, null, true);
        }
        q69 q69Var2 = this.b3;
        if (q69Var2 != null) {
            q69Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(i88 i88Var) {
        this.A1 = i88Var;
    }

    public void setIsVisible(boolean z) {
        if (this.P2 != z) {
            this.P2 = z;
            if (z) {
                this.O0.i1 = 1.0f;
                h0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.u1) {
            this.v2 = z;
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
        if (this.L0 != z) {
            this.L0 = z;
            this.M0.invalidate();
            if (this.u1 && this.t0.a && Build.VERSION.SDK_INT < 33) {
                uj7 uj7Var = this.F3;
                if (z) {
                    gl.r(uj7Var);
                    gl.e3(uj7Var, 250L);
                    return;
                }
                gl.r(uj7Var);
                cfb cfbVar = ((teb) this.A1).d;
                cfbVar.l1 = true;
                cfbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            ml mlVar = this.O0;
            if (z) {
                mlVar.x0();
                mlVar.u0 = false;
            } else {
                mlVar.w0(false);
                mlVar.u0 = true;
            }
            this.H0 = 0L;
            this.M0.invalidate();
        }
    }

    public final void t0() {
        if (this.K2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131744099, null));
        int i = pqb.G6;
        g63 g63Var = this.l0;
        nrb.X(textView, i, g63Var);
        TextView textView2 = new TextView(getContext());
        g1f.a(textView2);
        textView2.setText(sc6.M0(2131754215, null));
        int i2 = pqb.Ji;
        nrb.X(textView2, i2, g63Var);
        textView2.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 15.0f);
        int M = gl.M(8.0f);
        int i3 = pqb.Fi;
        int v0 = pqb.v0(i3, g63Var);
        int o = en2.o(pqb.v0(i2, g63Var), 30);
        hf0 i0 = pqb.i0(M, M, M, M, v0, o, o);
        jrb M2 = nrb.M(i3);
        jrb g = nrb.g(i2, 30);
        textView2.setBackground(i0);
        nrb.j(textView2, i0, M2, g, g63Var);
        textView2.setOnClickListener(new u68(this, (byte) 6));
        linearLayout.addView(textView, que.o(-1, -2));
        linearLayout.addView(textView2, que.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, que.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.M0.addView(frameLayout);
        this.K2 = frameLayout;
    }

    public final void u0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.l0, getContext());
        if (A0()) {
            i = 2131751521;
        } else {
            i = 2131751444;
        }
        String M0 = sc6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (A0()) {
            i2 = 2131751522;
        } else {
            i2 = 2131751445;
        }
        hdVar.U = sc6.M0(i2, null);
        alertDialog$Builder.j(sc6.M0(2131751555, null), new r68(this, (byte) 0));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new gw7((byte) 17));
        ((teb) this.A1).h(hdVar);
        hdVar.h();
    }

    public final boolean v0(boolean z) {
        ab6 ab6Var;
        TLRPC.Peer l;
        long e = pdc.h(this.m2).e();
        int i = (this.l1 > 0L ? 1 : (this.l1 == 0L ? 0 : -1));
        cfb cfbVar = this.t0;
        if (i < 0) {
            ab6 ab6Var2 = cfbVar.B0;
            if (ab6Var2 != null && z) {
                TLRPC.Peer l2 = ab6Var2.l();
                TLRPC.Chat M0 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
                if (cfbVar.B0.o() || fd2.w(14, M0)) {
                    if (l2 == null || this.l1 == fg3.n(l2) || fg3.n(l2) == pdc.h(this.m2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (cfbVar != null && (ab6Var = cfbVar.B0) != null && ab6Var.o()) {
            if (!z || (l = cfbVar.B0.l()) == null || this.l1 == fg3.n(l) || fg3.n(l) == e || this.l1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void w0(Canvas canvas, int i, int i2) {
        c30 c30Var = this.w2;
        if (((ix) c30Var.e) != null) {
            if (((SurfaceView) c30Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    gl.z0((SurfaceView) c30Var.d, createBitmap);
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
        s78 s78Var = this.M0;
        canvas.scale(i / s78Var.getMeasuredWidth(), i2 / s78Var.getMeasuredHeight());
        this.O0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(mcb mcbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        i88 i88Var = this.A1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        ocb ocbVar = new ocb(context, i, this.l0);
        ocbVar.S0(mcbVar);
        kr1 kr1Var = ocbVar.l1;
        if (kr1Var != null) {
            for (View view : kr1Var.getViewPages()) {
                if (view instanceof jcb) {
                    ((jcb) view).f(false);
                }
            }
        }
        ocbVar.M0(true);
        ocbVar.N1 = new wn6(this, storyItem, (byte) 27);
        ((teb) i88Var).h(ocbVar);
    }

    public final boolean y0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m88.y0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public final boolean z0(View view, MotionEvent motionEvent) {
        float x = getX();
        s78 s78Var = this.M0;
        float x2 = view.getX() + s78Var.getX() + x;
        float y = view.getY() + s78Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }
}
