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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class tg8 extends uwa implements ax7 {
    public static final int I3 = 0;
    public long A0;
    public vf8 A1;
    public bn5 A2;
    public final sn A3;
    public long B0;
    public zo2 B1;
    public final go8 B2;
    public final sn B3;
    public boolean C0;
    public o58 C1;
    public boolean C2;
    public final sn C3;
    public boolean D0;
    public p58 D1;
    public tf8 D2;
    public float D3;
    public boolean E0;
    public pr7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public nf8 F1;
    public r87 F2;
    public boolean F3;
    public final ag8 G0;
    public a12 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public an5 H1;
    public pf8 H2;
    public float H3;
    public final tm I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public ne9 J1;
    public boolean J2;
    public final ImageReceiver K0;
    public LinearLayout K1;
    public boolean K2;
    public final ArrayList L0;
    public TextView L1;
    public boolean L2;
    public Runnable M0;
    public TextView M1;
    public boolean M2;
    public final yf8 N0;
    public gib N1;
    public boolean N2;
    public final sz3 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public dda P0;
    public final in0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final in0 Q1;
    public en Q2;
    public final sd0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final qg8 S0;
    public int S1;
    public cn S2;
    public final hib T0;
    public ValueAnimator T1;
    public boolean T2;
    public cmi U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public ne9 V2;
    public a8 W0;
    public float W1;
    public boolean W2;
    public og8 X0;
    public int X1;
    public float X2;
    public flc Y0;
    public boolean Y1;
    public boolean Y2;
    public final ArrayList Z0;
    public boolean Z1;
    public float Z2;
    public final ImageView a0;
    public final ArrayList a1;
    public boolean a2;
    public int a3;
    public final ImageView b0;
    public final rg8 b1;
    public boolean b2;
    public int b3;
    public final a6 c0;
    public final uw9 c1;
    public int c2;
    public int c3;
    public final lc9 d0;
    public ArrayList d1;
    public final int d2;
    public bf8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final y73 f0;
    public long f1;
    public r02 f2;
    public boolean f3;
    public final yjb g0;
    public boolean g1;
    public int g2;
    public d57 g3;
    public final vf8 h0;
    public boolean h1;
    public int h2;
    public a8 h3;
    public bgb i0;
    public boolean i1;
    public boolean i2;
    public a8 i3;
    public an5 j0;
    public boolean j1;
    public u91 j2;
    public final kn0 j3;
    public an5 k0;
    public boolean k1;
    public boolean k2;
    public final e75 k3;
    public an5 l0;
    public long l1;
    public float l2;
    public final bn0 l3;
    public int m0;
    public final float m1;
    public x51 m2;
    public ujd m3;
    public final lmb n0;
    public int n1;
    public s n2;
    public ki1 n3;
    public final eg8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final if8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final d50 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final cp r2;
    public i9d r3;
    public final LinearLayout s0;
    public final sg8 s1;
    public final sn s2;
    public final bf8 s3;
    public final vf8 t0;
    public final qq t1;
    public final sn t2;
    public int t3;
    public uo u0;
    public pg8 u1;
    public float u2;
    public final bf8 u3;
    public uo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public sn w0;
    public xfb w1;
    public boolean w2;
    public final ArrayList w3;
    public sn x0;
    public boolean x1;
    public boolean x2;
    public boolean x3;
    public boolean y0;
    public boolean y1;
    public boolean y2;
    public boolean y3;
    public boolean z0;
    public boolean z1;
    public boolean z2;
    public final hw6 z3;

    public tg8(Context context, final lmb lmbVar, rg8 rg8Var, y73 y73Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        sg8 sg8Var = new sg8(this);
        this.s1 = sg8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new sn(this);
        this.t2 = new sn(this);
        go8 go8Var = new go8();
        this.B2 = go8Var;
        this.I2 = 1.0f;
        this.s3 = new bf8(this, (byte) 0);
        this.u3 = new bf8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new hw6(this, (byte) 11);
        this.A3 = new sn(this);
        this.B3 = new sn(this);
        this.C3 = new sn(this);
        this.E3 = new Path();
        go8Var.E = new v87(this, (byte) 7);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.q2 = obj;
        this.r2 = new cp((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        tm tmVar = new tm(this, (byte) 4);
        this.I0 = tmVar;
        tmVar.E0 = false;
        tmVar.C1 = true;
        tmVar.y = true;
        tmVar.R(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.P2 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
        imageReceiver.R(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.R2 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.y = true;
        imageReceiver2.R(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.J0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.y = true;
        imageReceiver3.R(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.K0 = imageReceiver4;
        imageReceiver4.C1 = true;
        imageReceiver4.y = true;
        imageReceiver4.R(0);
        tmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new sd0((ule) null);
        this.n0 = lmbVar;
        this.b1 = rg8Var;
        this.t1 = rg8Var.g;
        this.w1 = mk7.w1(t9f.w0).S1();
        rg8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = y73Var;
        setClipChildren(false);
        yf8 yf8Var = new yf8(this, context, this.G0, y73Var, lmbVar);
        this.N0 = yf8Var;
        bn0 bn0Var = new bn0(0.8f, yle.De, y73Var);
        this.l3 = bn0Var;
        a75 a75Var = new a75();
        a75Var.a(so2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && apa.e()) {
            e75 e75Var = new e75(a75Var);
            this.k3 = e75Var;
            e75Var.l(nm.M(8.0f));
            a75Var = e75Var;
        } else {
            this.k3 = null;
        }
        tjf tjfVar = new tjf(this);
        kn0 kn0Var = new kn0(a75Var, a75Var, a75Var);
        kn0Var.h = tjfVar;
        kn0Var.i = this;
        this.j3 = kn0Var;
        this.P1 = kn0Var.c(this, bn0Var, false);
        in0 c = kn0Var.c(this, bn0Var, false);
        this.Q1 = c;
        c.v(nm.M(32.0f));
        ag8 ag8Var = new ag8(this, context, rg8Var, lmbVar);
        this.G0 = ag8Var;
        ag8Var.setClipChildren(false);
        this.O0 = new sz3(this.g2, ag8Var);
        ag8Var.addView(yf8Var, euh.c(-1.0f, -1));
        eg8 eg8Var = new eg8(this, getContext(), lmbVar.H, lmbVar, y73Var);
        this.o0 = eg8Var;
        eg8Var.e0.setOnClickListener(new cf8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(rg8Var.m);
        int M = nm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new cf8(this, (byte) 2));
        imageView.setContentDescription(fj6.M0(2131744982, null));
        u0i.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(rg8Var.n);
        imageView2.setPadding(M, M, M, M);
        vf8 vf8Var = new vf8(this, getContext(), (byte) 1);
        this.t0 = vf8Var;
        uo uoVar = this.v0;
        if (uoVar != null) {
            uoVar.setCallback(vf8Var);
        }
        vf8Var.setWillNotDraw(false);
        vf8Var.setOnClickListener(new cf8(this, (byte) 3));
        vf8 vf8Var2 = new vf8(this, getContext(), (byte) 2);
        this.h0 = vf8Var2;
        uo uoVar2 = this.u0;
        if (uoVar2 != null) {
            uoVar2.setCallback(vf8Var2);
        }
        vf8Var2.setWillNotDraw(false);
        vf8Var2.setOnClickListener(new cf8(this, (byte) 4));
        vf8Var2.setOnLongClickListener(new u0(this, lmbVar, (byte) 6));
        bgb bgbVar = new bgb(context, rg8Var);
        this.i0 = bgbVar;
        bgbVar.setPadding(M, M, M, M);
        vf8Var2.addView(this.i0, euh.e(40, 40, 3));
        vf8Var.addView(imageView2, euh.e(40, 40, 3));
        u0i.b(vf8Var2, 0.3f, 5.0f);
        u0i.b(vf8Var, 0.3f, 5.0f);
        tmVar.C1 = true;
        tmVar.n0(ag8Var);
        uw9 uw9Var = new uw9(10);
        this.c1 = uw9Var;
        ag8Var.setOutlineProvider(uw9Var);
        ag8Var.setClipToOutline(true);
        addView(ag8Var);
        qg8 qg8Var = new qg8(context, sg8Var);
        this.S0 = qg8Var;
        qg8Var.setOnClickListener(new View.OnClickListener(this) {
            public final tg8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                lmb lmbVar2 = lmbVar;
                tg8 tg8Var = this.b;
                switch (b) {
                    case 0:
                        if (tg8Var.s1.h()) {
                            lmbVar2.T();
                            if (!lmb.G1) {
                                mk7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            a6 a6Var = tg8Var.c0;
                            if (!lmb.G1) {
                                i = 2131747915;
                            } else {
                                i = 2131743264;
                            }
                            a6Var.setContentDescription(fj6.M0(i, null));
                            return;
                        }
                        tg8Var.R0(true);
                        return;
                    default:
                        long j = t9f.h(tg8Var.g2).n;
                        long j2 = tg8Var.f1;
                        if (j == j2) {
                            Bundle i2 = y69.i(1, "type");
                            i2.putLong("dialog_id", tg8Var.f1);
                            lmbVar2.L(new gu6(i2, null));
                            return;
                        } else if (j2 > 0) {
                            lmbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            lmbVar2.L(yv1.ra(j2));
                            return;
                        }
                }
            }
        });
        ag8Var.addView(qg8Var, euh.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.H0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.s0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, euh.r(40, 40, 5));
        linearLayout.addView(vf8Var, euh.r(40, 40, 5));
        linearLayout.addView(vf8Var2, euh.r(40, 40, 5));
        addView(linearLayout, euh.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(rg8Var.q);
        imageView3.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        imageView3.setBackground(yle.d0(-1, 1, -1));
        imageView3.setContentDescription(fj6.M0(2131754834, null));
        ag8Var.addView(imageView3, euh.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(rg8Var.r);
        imageView4.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        imageView4.setBackground(yle.d0(-1, 1, -1));
        imageView4.setContentDescription(fj6.M0(2131754803, null));
        ag8Var.addView(imageView4, euh.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new cr6(lmbVar, (byte) 15));
        imageView3.setOnClickListener(new yi(this, y73Var, lmbVar, context, rg8Var, (byte) 11));
        a6 a6Var = new a6(context, (byte) 27);
        this.c0 = a6Var;
        ag8Var.addView(a6Var, euh.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.d0 = imageView5;
        imageView5.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        a6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.e0 = imageView6;
        imageView6.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        imageView6.setImageDrawable(rg8Var.t);
        a6Var.addView(imageView6);
        imageView6.setVisibility(8);
        yjb yjbVar = new yjb(context);
        this.g0 = yjbVar;
        yjbVar.setOnClickListener(new cf8(this, (byte) 0));
        ag8Var.addView(yjbVar, euh.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        a6Var.setOnClickListener(new View.OnClickListener(this) {
            public final tg8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                lmb lmbVar2 = lmbVar;
                tg8 tg8Var = this.b;
                switch (b) {
                    case 0:
                        if (tg8Var.s1.h()) {
                            lmbVar2.T();
                            if (!lmb.G1) {
                                mk7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            a6 a6Var2 = tg8Var.c0;
                            if (!lmb.G1) {
                                i = 2131747915;
                            } else {
                                i = 2131743264;
                            }
                            a6Var2.setContentDescription(fj6.M0(i, null));
                            return;
                        }
                        tg8Var.R0(true);
                        return;
                    default:
                        long j = t9f.h(tg8Var.g2).n;
                        long j2 = tg8Var.f1;
                        if (j == j2) {
                            Bundle i2 = y69.i(1, "type");
                            i2.putLong("dialog_id", tg8Var.f1);
                            lmbVar2.L(new gu6(i2, null));
                            return;
                        } else if (j2 > 0) {
                            lmbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            lmbVar2.L(yv1.ra(j2));
                            return;
                        }
                }
            }
        });
        this.T0 = new hib(this, rg8Var);
        ag8Var.addView(eg8Var, euh.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        if8 if8Var = new if8(this, context, lmbVar, lmbVar.w, view, frameLayout, lmbVar);
        this.p0 = if8Var;
        ag8Var.addView(view, euh.e(-1, 200, 87));
        ag8Var.addView(if8Var, euh.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ag8Var.addView(frameLayout, euh.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = nm.M(20.0f);
        int p = so2.p(-1, 100);
        a6Var.setBackground(yle.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = nm.M(20.0f);
        int p2 = so2.p(-1, 100);
        imageView3.setBackground(yle.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = nm.M(20.0f);
        int p3 = so2.p(-1, 100);
        imageView4.setBackground(yle.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = nm.M(20.0f);
        int p4 = so2.p(-1, 100);
        imageView.setBackground(yle.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = nm.M(20.0f);
        int p5 = so2.p(-1, 100);
        vf8Var2.setBackground(yle.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = nm.M(20.0f);
        int p6 = so2.p(-1, 100);
        vf8Var.setBackground(yle.h0(M7, M7, M7, M7, 0, p6, p6));
        hke hkeVar = eg8Var.c0;
        View m = hkeVar.m(context);
        nm.F2(m);
        addView(m);
        hkeVar.D = new at1(this, (byte) 2);
        hkeVar.Q(this);
    }

    public static void K0(wfb wfbVar, ImageReceiver imageReceiver, String str) {
        if (wfbVar.s) {
            imageReceiver.W(null, null, au5.g(wfbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(au5.g(wfbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public j5 getAccountInstance() {
        return j5.a(this.g2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.s2.c;
        dea deaVar = this.n0.x;
        if (deaVar == null) {
            f = 0.0f;
        } else {
            f = deaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        lmb lmbVar;
        if (!this.s1.f || (lmbVar = this.n0) == null || lmbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return lmbVar.E0.m();
    }

    public final boolean A0() {
        nf8 nf8Var = this.F1;
        if (nf8Var == null) {
            return false;
        }
        boolean z = nf8Var.r3;
        if (z) {
            nf8Var.n2();
        }
        nm.i3(new bf8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        hf8 hf8Var;
        dz0 dz0Var;
        int i;
        long j2;
        mk7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = t9f.h(this.g2).e();
        ukc l = this.n0.E0.l();
        if (l != null) {
            e = gj3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = gj3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.o3;
        hf8 hf8Var2 = new hf8(this, (byte) 0);
        y73 y73Var = new y73();
        dz0 dz0Var2 = new dz0(1, (ule) y73Var, context, false);
        dz0Var2.D();
        dz0Var2.x0 = false;
        LinearLayout j4 = y69.j(context, 1);
        dz0Var2.Q = j4;
        int[] iArr = mk7.w1(i2).Z3;
        CharSequence k0 = dc7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j3;
            hf8Var = hf8Var2;
            dz0Var = dz0Var2;
            i = ((nn[]) spannable.getSpans(0, k0.length(), nn.class)).length + ((lz3[]) spannable.getSpans(0, k0.length(), lz3.class)).length;
        } else {
            j = j3;
            hf8Var = hf8Var2;
            dz0Var = dz0Var2;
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
            if (i <= iArr2[i3 + 3] && k0.length() <= i5) {
                max = Math.max(max, i4);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View w61Var = new w61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        hg6 hg6Var = new hg6(i2, context, true);
        LinearLayout j5 = y69.j(context, 0);
        ie ieVar = new ie(context, fj6.M0(2131748450, null), y73Var);
        j5.addView(ieVar, euh.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        ie ieVar2 = new ie(context, fj6.M0(2131748451, null), y73Var);
        j5.addView(ieVar2, euh.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        ie ieVar3 = new ie(context, fj6.M0(2131748452, null), y73Var);
        j5.addView(ieVar3, euh.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        sm5 sm5Var = new sm5(context, y73Var, r6);
        hf8 hf8Var3 = hf8Var;
        ubf[] ubfVarArr = {new rm5(jArr, w61Var, new to2[1], obj, hg6Var, i2, ieVar, ieVar2, ieVar3, sm5Var, new boolean[]{true}, (byte) 0)};
        hg6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = mk7.w1(i2).r4.d3.f();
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
        if (arrayList.isEmpty() || ((Integer) h50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        sm5Var.i0 = iArr5;
        sm5Var.setValue((int) jArr[0]);
        j4.addView(sm5Var, euh.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        ubfVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, euh.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = yle.d5;
        TextView b = s3i.b(context, 20.0f, i10, true, y73Var);
        y69.p(b, 17, null, 2131748447);
        j4.addView(b, euh.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = s3i.b(context, 14.0f, i10, false, y73Var);
        b2.setGravity(17);
        y69.q(null, null, 2131748448, new Object[]{r}, b2);
        j4.addView(b2, euh.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(hg6Var, euh.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(w61Var, euh.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        dz0Var.show();
        w61Var.setOnClickListener(new l35(hf8Var3, jArr, dz0Var, (byte) 4));
    }

    public final void C0() {
        sg8 sg8Var = this.s1;
        if (sg8Var.a == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.id = sg8Var.a.id;
        tLMethod.peer = mk7.w1(this.g2).n1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(tLMethod, new Object());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        x51 x51Var = this.m2;
        x51Var.d1 = this.f1;
        x51Var.v0();
        this.m2.j0().setText(this.F1.getFieldText());
        ((cmb) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        g0c U0 = mk7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new yv1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg8.F0(long):void");
    }

    public final void G0() {
        sg8 sg8Var = this.s1;
        TL_stories.StoryItem storyItem = sg8Var.a;
        if ((storyItem == null && sg8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = sg8Var.f();
        boolean z = sg8Var.e;
        if (f != null && f.exists()) {
            MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new ta(this, z, (byte) 4));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        sg8 sg8Var;
        if (this.o1 != z) {
            this.o1 = z;
            lc9 lc9Var = this.d0;
            int i3 = 0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    lmb lmbVar = ((cmb) this.u1).d;
                    lmbVar.o1 = true;
                    lmbVar.U();
                    hw6 hw6Var = this.z3;
                    nm.r(hw6Var);
                    nm.i3(hw6Var, 100L);
                }
                F0(j);
                X0();
                lc9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().t0(true, true);
                if (this.s1.a != null) {
                    ug4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + sg8Var.a.id + " " + sg8Var.d());
                }
            } else {
                Z();
                lc9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                lmb lmbVar2 = ((cmb) this.u1).d;
                lmbVar2.L0 = false;
                lmbVar2.U();
            }
            if (this.o1) {
                i = 3;
            } else {
                i = 2;
            }
            this.I0.R(i);
            if (this.o1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.J0.R(i2);
            if (this.o1) {
                i3 = 2;
            }
            this.K0.R(i3);
            if (this.g1 || this.h1) {
                xfb xfbVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                sp6 sp6Var = xfbVar.m;
                ckf ckfVar = (ckf) sp6Var.f(j2);
                if (ckfVar == null) {
                    ckfVar = new ckf(xfbVar.a, j2, xfbVar);
                    sp6Var.k(j2, ckfVar);
                }
                ckfVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            sg8 sg8Var = this.s1;
            sg8Var.b = null;
            sg8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        flc flcVar = this.n0.T0;
        xfb xfbVar = this.w1;
        boolean z = true;
        if (flcVar != null) {
            xfbVar.U(flcVar, true);
            return;
        }
        flc x = xfbVar.x(j);
        if (x == null) {
            x = xfbVar.y(j);
        } else {
            z = false;
        }
        xfbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        qg8 qg8Var = this.S0;
        if (i >= 0) {
            if (this.g1 && !z2) {
                qg8Var.b.l(fj6.M0(2131745164, null), false);
                qg8Var.b.i(null);
                return;
            }
            k2d b2 = mk7.w1(this.g2).b2(Long.valueOf(j));
            if (b2 != null && b2.verified) {
                Drawable mutate = getContext().getDrawable(2131232833).mutate();
                mutate.setAlpha(255);
                wo2 wo2Var = new wo2(mutate, null);
                wo2Var.x = true;
                int M = nm.M(16.0f);
                int M2 = nm.M(16.0f);
                wo2Var.h = M;
                wo2Var.n = M2;
                qg8Var.b.i(wo2Var);
            } else {
                qg8Var.b.i(null);
            }
            if (b2 != null) {
                qg8Var.b.l(oz3.m(nm.E2(jx2.n(b2)), qg8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            qg8Var.b.l(null, false);
            return;
        }
        bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-j));
        eh0 eh0Var = qg8Var.b;
        eh0 eh0Var2 = qg8Var.b;
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        eh0Var.l(nm.E2(str), false);
        if (O0 != null && O0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232833).mutate();
            mutate2.setAlpha(255);
            wo2 wo2Var2 = new wo2(mutate2, null);
            wo2Var2.x = true;
            int M3 = nm.M(16.0f);
            int M4 = nm.M(16.0f);
            wo2Var2.h = M3;
            wo2Var2.n = M4;
            eh0Var2.i(wo2Var2);
            return;
        }
        eh0Var2.i(null);
    }

    public final void M0(float f, float f2, dda ddaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != ddaVar) {
            this.P0 = ddaVar;
            if (ddaVar != null) {
                ImageReceiver imageReceiver = ddaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    tm tmVar = this.I0;
                    tmVar.g0 = null;
                    tmVar.d1.setShader(null);
                    tmVar.s0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        sg8 sg8Var = this.s1;
        if (sg8Var.a != null) {
            lmb lmbVar = this.n0;
            if (lmbVar.f != null) {
                String b = sg8Var.b();
                bxb bxbVar = null;
                if (z) {
                    gw0 gw0Var = new gw0(this.f0, (byte) 5);
                    if (this.h1) {
                        bxbVar = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    }
                    if (mk7.w1(this.g2).p5() && ((!this.h1 && !faf.C(this.f1)) || qe2.t0(bxbVar))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tf8 tf8Var = new tf8(this, lmbVar.f.getContext(), b, b, z2, gw0Var);
                    this.D2 = tf8Var;
                    tf8Var.c2 = true;
                    TL_stories.StoryItem storyItem = sg8Var.a;
                    storyItem.dialogId = this.f1;
                    tf8Var.z2 = storyItem;
                    tf8Var.m2 = new xa8(this, (byte) 2);
                    ((cmb) this.u1).h(tf8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
            }
        }
    }

    public final void O0() {
        ag8 ag8Var = this.G0;
        y73 y73Var = this.f0;
        new v41(ag8Var, y73Var).t(fj6.M0(2131743248, null), y73Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = fj6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        zeVar.X = fj6.M0(2131746749, null);
        ((cmb) this.u1).h(zeVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            sg8 sg8Var = this.s1;
            if (sg8Var.a != null) {
                this.W2 = z;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(sg8Var.a);
                lmb lmbVar = ((cmb) this.u1).d;
                lmbVar.s1 = z;
                lmbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.X2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.V2.setTransitionProgress(this.X2);
                    ofFloat.addUpdateListener(new ff8(this, (byte) 1));
                    ofFloat.addListener(new kf8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(i63.g);
                    ofFloat.start();
                    return;
                }
                if (this.V2.getReactionsWindow() != null) {
                    this.V2.getReactionsWindow().e();
                }
                this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new lf8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.k0 == null) {
            an5 an5Var = new an5(getContext(), 1);
            an5Var.p(1.0f, -56.0f);
            this.k0 = an5Var;
            an5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
            this.G0.addView(this.k0, euh.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        an5 an5Var2 = this.k0;
        if (z) {
            i = 2131744023;
        } else {
            i = 2131743873;
        }
        an5Var2.v(fj6.M0(i, null));
        this.k0.y();
    }

    public final void S0() {
        String str;
        o41 K;
        if (this.k1) {
            return;
        }
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                kb6.j1(new hw0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            lmb lmbVar = this.n0;
            if (lmbVar != null) {
                lmbVar.n1 = true;
                lmbVar.U();
            }
            mk7.w1(this.g2).I0().a(this.f1, new hf8(this, (byte) 1));
            return;
        }
        nf8 nf8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        nm.F3(i, nf8Var, null);
        oy0.APP_ERROR.a();
        if (this.f1 >= 0) {
            str = faf.r(mk7.w1(this.g2).b2(Long.valueOf(this.f1)));
        } else {
            str = "";
        }
        boolean R3 = mk7.w1(this.g2).R3();
        y73 y73Var = this.f0;
        ag8 ag8Var = this.G0;
        if (R3) {
            K = new v41(ag8Var, y73Var).Q(2131624228, 36, nm.X2(fj6.a0(null, null, 2131743173, str)));
        } else {
            K = new v41(ag8Var, y73Var).K(2131624228, nm.X2(fj6.a0(null, null, 2131743173, str)), fj6.M0(2131743174, null), new bf8(this, (byte) 11));
        }
        K.j();
    }

    public final boolean T0(boolean z) {
        if (this.n0.U0) {
            z = !z;
        }
        int i = this.n1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.n1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.n1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        tg8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        lmb lmbVar = this.n0;
        lmbVar.getClass();
        if (j != 0 && storyItem != null) {
            lmb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        bmb bmbVar = lmbVar.r0;
        if (bmbVar != null && (currentPeerView = bmbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            o41 J = new v41(this.G0, this.f0).J(2131624029, fj6.M0(2131748089, null), fj6.M0(2131742963, null), 5000, false, new bf8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        mk7.w1(this.g2).s0(this.f1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        k2d k2dVar;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g2;
        if (i > 0) {
            k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            k2dVar = b2;
        } else {
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            k2dVar = O0;
        }
        nm.i3(new mu0(this, mk7.w1(this.g2), j, !z, str, k2dVar), 200L);
    }

    public final void V() {
        bgb bgbVar = this.i0;
        bgbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new bm(bgbVar, (byte) 1)).setDuration(150L).start();
        int M = nm.M(8.0f);
        bgb bgbVar2 = new bgb(getContext(), this.b1);
        this.i0 = bgbVar2;
        bgbVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, euh.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (!mk7.w1(this.g2).p5()) {
            return;
        }
        File f = this.s1.f();
        if (f != null && f.exists()) {
            tf8 tf8Var = this.D2;
            if (tf8Var != null) {
                tf8Var.dismiss();
            }
            nm.i3(new bf8(this, (byte) 8), 120L);
            return;
        }
        P0();
    }

    public final void W(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.H3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new ff8(this, (byte) 2));
        this.G3.addListener(new kf8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(i63.h);
        this.G3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (mk7.w1(this.g2).B2()) {
            csg.b(this.g2);
            return;
        }
        int i = apa.Z;
        if (i > 0 && this.O2) {
            int i2 = i - 1;
            apa.Z = i2;
            apa.R(i2);
            ze zeVar = new ze(0, this.f0, getContext());
            zeVar.setTitle(fj6.M0(2131744305, null));
            zeVar.n(fj6.M0(2131744306, null));
            String M0 = fj6.M0(2131746276, null);
            cg cgVar = new cg(runnable, (byte) 15);
            zeVar.p0 = M0;
            zeVar.q0 = cgVar;
            String M02 = fj6.M0(2131752532, null);
            s98 s98Var = new s98((byte) 7);
            zeVar.r0 = M02;
            zeVar.s0 = s98Var;
            zeVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg8.X0():void");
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
        this.i2 = false;
        this.z2 = true;
        this.f3 = false;
        this.h1 = false;
        this.i1 = false;
        long j = this.f1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        qg8 qg8Var = this.S0;
        sd0 sd0Var = this.R0;
        if (i4 >= 0) {
            if (j == t9f.h(this.g2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.g1 = z5;
            k2d b2 = mk7.w1(this.g2).b2(Long.valueOf(this.f1));
            koc R2 = mk7.w1(this.g2).R2(this.f1);
            if (!t9f.h(this.g2).p() && (R2 instanceof noc)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.j1 = z6;
            this.l1 = gj3.j(R2);
            sd0Var.p(b2);
            qg8Var.a.getImageReceiver().S(b2, sd0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (!this.w1.g(j)) {
                boolean z7 = z21.a;
            } else {
                this.f3 = true;
            }
            bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = qe2.V(O0);
            this.i1 = !V;
            if (!V && mk7.w1(this.g2).P0(-this.f1) == null) {
                cn7.c0(this.g2).J0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.i1 && !qe2.q(O0)) {
                z = true;
            } else {
                z = false;
            }
            this.j1 = z;
            this.l1 = mk7.w1(this.g2).Q1(this.f1);
            sd0Var.o(O0);
            qg8Var.a.getImageReceiver().S(O0, sd0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            xfb xfbVar = this.w1;
            long j2 = this.f1;
            sp6 sp6Var = xfbVar.m;
            ckf ckfVar = (ckf) sp6Var.f(j2);
            if (ckfVar == null) {
                ckfVar = new ckf(xfbVar.a, j2, xfbVar);
                sp6Var.k(j2, ckfVar);
            }
            ckfVar.b(true);
        }
        b1();
        this.n1 = i;
        if (i < 0) {
            this.n1 = 0;
        }
        this.A0 = 0L;
        this.C0 = false;
        this.m3 = null;
        this.n3 = null;
        boolean z8 = this.h1;
        ag8 ag8Var = this.G0;
        lmb lmbVar = this.n0;
        int i5 = 8;
        sg8 sg8Var = this.s1;
        if (z8) {
            l0();
            if (this.F1 == null && (this.i1 || sg8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                bxb O02 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
                nf8 nf8Var = this.F1;
                if (sg8Var.f || (!u0() && this.i1 && (qe2.q(O02) || qe2.s0(O02)))) {
                    i5 = 0;
                }
                nf8Var.setVisibility(i5);
                nf8 nf8Var2 = this.F1;
                boolean z9 = sg8Var.f;
                p0(true);
                nf8Var2.a2(z9);
                nf8 nf8Var3 = this.F1;
                if (sg8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                nf8Var3.h2(z4, true);
                ox3 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = sg8Var.a;
                lmbVar.getClass();
                editField.setText(lmb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(O02, null);
            }
            uo uoVar = this.u0;
            y73 y73Var = this.f0;
            if (uoVar == null) {
                uo uoVar2 = new uo(false, false, false);
                this.u0 = uoVar2;
                vf8 vf8Var = this.h0;
                uoVar2.setCallback(vf8Var);
                this.u0.u(y73Var.h(yle.A6));
                this.u0.w(nm.M(14.0f));
                this.w0 = new sn(vf8Var);
            }
            vf8 vf8Var2 = this.t0;
            if (vf8Var2 != null && this.v0 == null) {
                uo uoVar3 = new uo(false, false, false);
                this.v0 = uoVar3;
                uoVar3.setCallback(vf8Var2);
                this.v0.u(y73Var.h(yle.A6));
                this.v0.w(nm.M(14.0f));
                this.x0 = new sn(vf8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            ag8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z10 = sg8Var.f;
            vf8 vf8Var3 = this.A1;
            if (z10) {
                vf8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                vf8Var3.setVisibility(0);
                nf8 nf8Var4 = this.F1;
                if (nf8Var4 != null) {
                    nf8Var4.setVisibility(8);
                }
            }
            nf8 nf8Var5 = this.F1;
            if (nf8Var5 != null) {
                boolean z11 = sg8Var.f;
                p0(true);
                nf8Var5.a2(z11);
                nf8 nf8Var6 = this.F1;
                if (sg8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                nf8Var6.h2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(lmbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (lmbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (lmbVar.S0 < ((Integer) h50.g(1, this.d1)).intValue()) {
                            indexOf = this.d1.size() - 1;
                        }
                    }
                    this.n1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.a1.isEmpty();
                    ArrayList arrayList2 = this.Z0;
                    if (!isEmpty) {
                        this.n1 = arrayList2.size();
                    } else {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i6)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i6)).id > this.w1.f.get(this.f1)) {
                                this.n1 = i6;
                                break;
                            }
                        }
                    }
                }
            }
            W0(false);
            ag8Var.invalidate();
            invalidate();
        } else {
            if (this.F1 == null) {
                f0();
            }
            if (this.j1 && this.K1 == null) {
                j0();
            }
            if (this.K1 != null) {
                if (this.j1 || this.k1) {
                    Y0();
                }
                LinearLayout linearLayout = this.K1;
                if ((this.j1 && !sg8Var.f) || this.k1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            gib gibVar = this.N1;
            if (gibVar != null) {
                gibVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            nf8 nf8Var7 = this.F1;
            if (nf8Var7 != null) {
                if (!u0() && !faf.C(this.f1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                nf8Var7.setVisibility(i2);
                nf8 nf8Var8 = this.F1;
                boolean z12 = sg8Var.f;
                p0(true);
                nf8Var8.a2(z12);
                nf8 nf8Var9 = this.F1;
                if (sg8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nf8Var9.h2(z2, true);
                ox3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = sg8Var.a;
                lmbVar.getClass();
                editField2.setText(lmb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                l2d c2 = mk7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.J2(null, c2);
                } else {
                    mk7.w1(this.g2).i3(mk7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            vf8 vf8Var4 = this.A1;
            if (vf8Var4 != null) {
                vf8Var4.setVisibility(8);
            }
            ag8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        int i;
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(fj6.M0(2131748459, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            if (this.i1) {
                i = 2131744081;
            } else {
                i = 2131743909;
            }
            textView.setText(fj6.M0(i, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(fj6.M0(2131743908, null));
        }
    }

    public final void Z() {
        eg8 eg8Var = this.o0;
        if (eg8Var.c0.w()) {
            eg8Var.c0.e(false);
        }
    }

    public final void Z0() {
        flc flcVar;
        int i;
        ArrayList arrayList = this.d1;
        lmb lmbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((wfb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == lmbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(lmbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (lmbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (lmbVar.S0 < ((Integer) h50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = lmbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !lmbVar.Q0 && (flcVar = this.Y0) != null && flcVar.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.Z0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    } else if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.Y0.max_read_id) {
                        this.n1 = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (this.n1 == -1) {
            this.n1 = 0;
        }
    }

    public final void a0() {
        if (this.o1) {
            ((cmb) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        a8 a8Var = this.h3;
        if (a8Var != null && this.g3 != null && a8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(lmb.E1 - 0.2f) < 0.05f) {
                    this.h3.setSubtext(fj6.M0(2131742985, null));
                } else if (Math.abs(lmb.E1 - 0.5f) < 0.05f) {
                    this.h3.setSubtext(fj6.M0(2131742987, null));
                } else if (Math.abs(lmb.E1 - 1.0f) < 0.05f) {
                    this.h3.setSubtext(fj6.M0(2131742988, null));
                } else if (Math.abs(lmb.E1 - 1.5f) < 0.05f) {
                    this.h3.setSubtext(fj6.M0(2131742989, null));
                } else {
                    int i = (Math.abs(lmb.E1 - 2.0f) > 0.05f ? 1 : (Math.abs(lmb.E1 - 2.0f) == 0.05f ? 0 : -1));
                    a8 a8Var2 = this.h3;
                    if (i < 0) {
                        a8Var2.setSubtext(fj6.M0(2131742986, null));
                    } else {
                        a8Var2.setSubtext(fj6.a0(null, null, 2131742990, vya.a(lmb.E1).concat("x")));
                    }
                }
            }
            this.g3.u0(z, lmb.E1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.F1 != null && this.J2 && this.E0) {
            bf8 bf8Var = this.s3;
            nm.r(bf8Var);
            ouc oucVar = this.w1.B;
            this.F1.Q(true);
            boolean z2 = this.j1;
            sg8 sg8Var = this.s1;
            if ((z2 && !sg8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
            } else if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(l9b.b1(fj6.a0(null, null, 2131743341, fj6.E(this.l1, ','))), z);
            } else {
                if (!sg8Var.f && oucVar != null) {
                    int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = oucVar.active_until_date;
                    if (currentTime < i2) {
                        this.O2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = fj6.a0(null, null, 2131744308, String.format(locale, "%02d:%02d", 99, 99));
                        this.F1.setEnabled(true);
                        int i5 = ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.F1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.F1.getEditField().getMeasuredWidth() ? 0 : -1));
                        nf8 nf8Var = this.F1;
                        if (i5 >= 0) {
                            String a02 = fj6.a0(null, null, 2131744308, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            nf8Var.e = a02;
                            nf8Var.f = format;
                            nf8Var.F2(z);
                        } else {
                            nf8Var.c2(fj6.a0(null, null, 2131744309, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        nm.i3(bf8Var, 1000L);
                        return;
                    }
                }
                this.O2 = false;
                this.F1.setEnabled(true);
                boolean z3 = sg8Var.f;
                nf8 nf8Var2 = this.F1;
                if (z3) {
                    long starsPrice = nf8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    nf8 nf8Var3 = this.F1;
                    if (i6 > 0) {
                        nf8Var3.c2(l9b.h1(false, fj6.a0(null, null, 2131751927, fj6.E((int) starsPrice, ',')), this.F1.r7), z);
                        to2 to2Var = this.F1.r7[0];
                        if (to2Var != null) {
                            to2Var.K = 0.9f;
                            return;
                        }
                        return;
                    }
                    nf8Var3.c2(fj6.M0(2131751928, null), z);
                    return;
                }
                if (this.i1) {
                    i = 2131745779;
                } else {
                    i = 2131745784;
                }
                nf8Var2.c2(fj6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        flc x;
        pfb pfbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        lmb lmbVar = this.n0;
        if (lmbVar.Q0) {
            if (!lmbVar.V0) {
                arrayList.add(lmbVar.W0);
            }
        } else {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (pfbVar = lmbVar.R0) != null) {
                if (pfbVar instanceof jfb) {
                    arrayList3.clear();
                    ArrayList E = mk7.w1(this.g2).S1().E(this.f1);
                    String str = ((jfb) lmbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            wfb wfbVar = (wfb) E.get(i2);
                            fib fibVar = wfbVar.c;
                            if (fibVar != null && !fibVar.g && TextUtils.equals(fibVar.K0, str)) {
                                arrayList3.add(wfbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    dc7 f = lmbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (lmbVar.R0 != null) {
                while (i < lmbVar.R0.i.size()) {
                    arrayList.add(((dc7) lmbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                flc flcVar = lmbVar.T0;
                if (flcVar != null && gj3.n(flcVar.peer) == this.f1) {
                    x = lmbVar.T0;
                    this.Y0 = x;
                } else {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                }
                this.h2 = 0;
                if (x != null) {
                    this.h2 = x.stories.size();
                    arrayList.addAll(this.Y0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.w1.E(this.f1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        }
        this.e1 = getStoriesCount();
    }

    public final boolean c0() {
        if (this.W2) {
            if (this.V2.getReactionsWindow() != null) {
                int i = this.c2;
                ne9 ne9Var = this.V2;
                if (i > 0) {
                    nm.x1(ne9Var.getReactionsWindow().c);
                    return true;
                }
                ne9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        yf8 yf8Var = this.N0;
        if (yf8Var != null) {
            an5 an5Var = yf8Var.c;
            if (an5Var != null) {
                an5Var.f(true);
                yf8Var.c = null;
            }
            yf8Var.b = null;
            yf8Var.invalidate();
            yf8Var.b(false);
        }
        eg8 eg8Var = this.o0;
        if (eg8Var.c0.w()) {
            eg8Var.c0.e(false);
            return true;
        }
        an5 an5Var2 = this.j0;
        if (an5Var2 != null) {
            an5Var2.f(true);
        }
        an5 an5Var3 = this.k0;
        if (an5Var3 != null) {
            an5Var3.f(true);
        }
        bn5 bn5Var = this.A2;
        if (bn5Var != null) {
            bn5Var.a();
        }
        og8 og8Var = this.X0;
        if (og8Var != null && og8Var.a) {
            og8Var.a();
            return true;
        }
        nf8 nf8Var = this.F1;
        if (nf8Var != null && nf8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.V = fj6.M0(2131751318, null);
                zeVar.X = fj6.M0(2131751319, null);
            } else {
                zeVar.V = fj6.M0(2131751315, null);
                zeVar.X = fj6.M0(2131751316, null);
            }
            alertDialog$Builder.j(fj6.M0(2131751317, null), new ze8(this, (byte) 1));
            alertDialog$Builder.g(fj6.M0(2131751694, null), null);
            ((cmb) this.u1).h(zeVar);
            return true;
        }
        ne9 ne9Var2 = this.J1;
        if (ne9Var2 != null && ne9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        nf8 nf8Var2 = this.F1;
        if (nf8Var2 != null && nf8Var2.Z0()) {
            int i2 = this.c2;
            nf8 nf8Var3 = this.F1;
            if (i2 > 0) {
                nm.x1(nf8Var3.getEmojiView());
                return true;
            }
            nf8Var3.R0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= nm.M(20.0f)) {
            nf8 nf8Var4 = this.F1;
            if (nf8Var4 != null) {
                long j = this.f1;
                TL_stories.StoryItem storyItem = this.s1.a;
                Editable editText = nf8Var4.getEditText();
                this.n0.getClass();
                lmb.N(j, storyItem, editText);
            }
            nm.x1(this.F1);
            return true;
        } else if (eg8Var.getVisibility() != 0 || eg8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            eg8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        r02 r02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        sg8 sg8Var = this.s1;
        TL_stories.StoryItem storyItem = sg8Var.a;
        if (storyItem == null) {
            storyItem = sg8Var.c;
        }
        boolean z5 = this.h1;
        if (z5 || this.g1) {
            if (storyItem != null) {
                vuc vucVar = storyItem.views;
                lmb lmbVar = this.n0;
                vf8 vf8Var = this.h0;
                if (z5) {
                    if (vucVar == null) {
                        vucVar = new vuc();
                        storyItem.views = vucVar;
                    }
                    if (vucVar.views_count <= 0) {
                        vucVar.views_count = 1;
                    }
                    uo uoVar = this.v0;
                    if (uoVar != null && (i2 = vucVar.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.z0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        uoVar.t(num, z4, true);
                        this.z0 = true;
                    } else {
                        this.z0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        uo uoVar2 = this.u0;
                        String num2 = Integer.toString(i3);
                        if (z && this.y0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        uoVar2.t(num2, z3, true);
                        this.y0 = true;
                        z2 = true;
                    } else {
                        this.y0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        sn snVar = this.w0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        snVar.f(true, f2);
                        sn snVar2 = this.x0;
                        if (snVar2 != null) {
                            if (this.z0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            snVar2.f(true, f3);
                        }
                    }
                    bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    if ((!this.i1 || (!qe2.q(O0) && !qe2.s0(O0))) && storyItem.views.views_count > 0) {
                        TextView textView = this.e2;
                        if (lmbVar.R0 == null) {
                            M02 = fj6.M0(2131747659, null);
                        } else {
                            M02 = fj6.M0(2131747658, null);
                        }
                        textView.setText(M02);
                        this.e2.setTranslationX(nm.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new to2(2131231192, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) nm.p0(storyItem.views.views_count, 0));
                        this.e2.setText(spannableStringBuilder);
                    } else {
                        this.e2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = vf8Var.getLayoutParams();
                    float M = nm.M(40.0f);
                    if (this.y0) {
                        f = this.u0.d + nm.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = nm.M(40.0f) + vf8Var.getLayoutParams().width;
                    vf8 vf8Var2 = this.t0;
                    if (vf8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = vf8Var2.getLayoutParams();
                        float M2 = nm.M(40.0f);
                        if (this.z0) {
                            f4 = this.v0.d + nm.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += vf8Var2.getLayoutParams().width;
                        vf8Var2.requestLayout();
                    }
                    this.A1.requestLayout();
                    vf8Var.requestLayout();
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = sg8Var.a;
                    yf8 yf8Var = this.N0;
                    if (storyItem2 == null) {
                        yf8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < yf8Var.getChildCount(); i4++) {
                        if (yf8Var.getChildAt(i4) instanceof akb) {
                            ((akb) yf8Var.getChildAt(i4)).c(storyItem2.views, z);
                        }
                    }
                    return;
                }
                int i5 = 3;
                if (vucVar != null && vucVar.views_count > 0) {
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i6 < storyItem.views.recent_viewers.size()) {
                            TLObject f22 = mk7.w1(this.g2).f2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (f22 != null) {
                                this.f2.b(i7, this.g2, f22);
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
                        r02Var = this.f2;
                        if (i8 >= i) {
                            break;
                        }
                        r02Var.b(i8, this.g2, null);
                        i8++;
                    }
                    r02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        to2 to2Var = new to2(2131231994, 0);
                        to2Var.y = -53704;
                        to2Var.n = nm.M(0.2f);
                        spannableStringBuilder2.setSpan(to2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        to2 to2Var2 = new to2(2131231985, 0);
                        to2Var2.y = -14161823;
                        to2Var2.n = nm.M(0.2f);
                        spannableStringBuilder2.setSpan(to2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder2);
                    r02 r02Var2 = this.f2;
                    if (i7 == 0) {
                        r02Var2.setVisibility(8);
                        this.e2.setTranslationX(nm.M(16.0f));
                    } else {
                        r02Var2.setVisibility(0);
                        this.e2.setTranslationX(nm.M(10.0f) + oq1.i(i7, 1, nm.M(20.0f), nm.M(24.0f) + nm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                } else {
                    TextView textView2 = this.e2;
                    if (lmbVar.R0 == null) {
                        M0 = fj6.M0(2131747659, null);
                    } else {
                        M0 = fj6.M0(2131747658, null);
                    }
                    textView2.setText(M0);
                    this.e2.setTranslationX(nm.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                }
                vf8Var.getLayoutParams().width = nm.M(40.0f);
                this.s0.requestLayout();
                return;
            }
            this.e2.setText("");
            this.j2.setVisibility(8);
            this.f2.setVisibility(8);
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            x51 x51Var = new x51(this, getContext(), this.f0);
            this.m2 = x51Var;
            x51Var.g3 = new rf8(this);
            x51Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            x51 x51Var2 = this.m2;
            x51Var2.a1 = true;
            x51Var2.v0();
            x51 x51Var3 = this.m2;
            x51Var3.b1 = new sf8(this);
            x51Var3.j0().setText(this.F1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        nf8 nf8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        vf8 vf8Var;
        ImageView imageView;
        eg8 eg8Var;
        vf8 vf8Var2;
        boolean z2;
        float f11;
        ne9 ne9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((cmb) this.u1).d.Z;
        if (this.p2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sn snVar = this.s2;
        snVar.f(false, f);
        int i4 = this.X1;
        if (i4 != 0 && this.Y1) {
            f2 = mvh.a(this.l2 / i4, 0.0f, 1.0f);
        } else if (this.Z1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        sn snVar2 = this.A3;
        float f16 = snVar2.c;
        sn snVar3 = this.B3;
        float f17 = snVar3.c;
        sn snVar4 = this.C3;
        float f18 = snVar4.c;
        if (this.k2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        snVar2.f(false, f3);
        if (!this.M2) {
            nf8 nf8Var2 = this.F1;
            if (nf8Var2 != null && !TextUtils.isEmpty(nf8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            snVar3.f(false, f14);
        }
        nf8 nf8Var3 = this.F1;
        if (nf8Var3 != null && nf8Var3.r4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        snVar4.f(false, f4);
        final nf8 nf8Var4 = this.F1;
        if (nf8Var4 != null) {
            tg8 tg8Var = nf8Var4.E9;
            f5 = 1.0f;
            int backgroundTop = nf8Var4.getBackgroundTop();
            int i5 = nf8Var4.B9;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (nf8Var4.L2 + i5) - backgroundTop;
                nf8Var4.setAnimatedTop(i6);
                tg8Var.z2 = true;
                ValueAnimator valueAnimator = tg8Var.I1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    tg8Var.I1.cancel();
                }
                View view = nf8Var4.y2;
                if (view != null && view.getVisibility() == 0) {
                    nf8Var4.y2.setTranslationY(((1.0f - nf8Var4.getTopViewEnterProgress()) * nf8Var4.y2.getLayoutParams().height) + nf8Var4.L2);
                }
                tg8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                tg8Var.I1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        nf8 nf8Var5 = nf8Var4;
                        switch (b) {
                            case 0:
                                nf8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                tg8 tg8Var2 = nf8Var5.E9;
                                tg8Var2.z2 = true;
                                tg8Var2.invalidate();
                                nf8Var5.invalidate();
                                return;
                            default:
                                nf8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                tg8Var.I1.addListener(new my7(nf8Var4, (byte) 9));
                tg8Var.I1.setDuration(250L);
                tg8Var.I1.setInterpolator(rc2.V);
                tg8Var.I1.start();
                nf8Var4.B9 = 0;
            }
            if (nf8Var4.f4) {
                float scrollY = (nf8Var4.D9 - nf8Var4.I0.getScrollY()) + (nf8Var4.C9 - nf8Var4.I0.getMeasuredHeight());
                vy1 vy1Var = nf8Var4.I0;
                vy1Var.setOffsetY(vy1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(nf8Var4.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        nf8 nf8Var5 = nf8Var4;
                        switch (b) {
                            case 0:
                                nf8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                tg8 tg8Var2 = nf8Var5.E9;
                                tg8Var2.z2 = true;
                                tg8Var2.invalidate();
                                nf8Var5.invalidate();
                                return;
                            default:
                                nf8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = nf8Var4.A9;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                nf8Var4.A9 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(rc2.V);
                ofFloat2.start();
                nf8Var4.f4 = false;
                tg8Var.d1();
            }
            nf8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        nf8 nf8Var5 = this.F1;
        if (nf8Var5 != null && nf8Var5.Z0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.b2;
        Paint paint = this.R1;
        if (z3) {
            paint.setColor(so2.f(this.U1, -14933463, yle.q1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.H3) * sh4.h(f19, this.V1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(so2.p(-16777216, (int) ((f5 - this.H3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.z2;
        lmb lmbVar = this.n0;
        if (z4 || this.D3 != lmbVar.h0 || snVar.c != this.u2 || this.W1 != this.l2 || f2 != this.U1 || f15 != this.V1 || f16 != snVar2.c || z || f18 != snVar4.c || f17 != snVar3.c) {
            this.z2 = false;
            this.W1 = this.l2;
            int i7 = (snVar.c > this.u2 ? 1 : (snVar.c == this.u2 ? 0 : -1));
            ag8 ag8Var = this.G0;
            if (i7 != 0) {
                ag8Var.invalidate();
            }
            if (f15 != 0.0f) {
                ag8Var.setLayerType(2, null);
            } else {
                ag8Var.setLayerType(0, null);
            }
            this.u2 = snVar.c;
            this.V1 = f15;
            this.U1 = f2;
            this.D3 = lmbVar.h0;
            float height = this.l2 - (getHeight() - ag8Var.getBottom());
            if (this.F1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = nf8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.S1 - (getHeight() - ag8Var.getBottom());
            nf8 nf8Var6 = this.F1;
            if (nf8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = nf8Var6.getHeightWithTopView();
                if (this.Z1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            nf8 nf8Var7 = this.F1;
            if (nf8Var7 != null) {
                if (this.H1 != null) {
                    ImageView suggestButton = nf8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.H1.q(1.0f, -(nm.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.H1.setTranslationY(-((getHeight() - this.F1.getY()) + nm.M(6.0f)));
                }
                ox3 editField = this.F1.getEditField();
                zha senderSelectView = this.F1.getSenderSelectView();
                if (editField != null) {
                    f8 = 6.0f;
                    f13 = 1.0f;
                    float V1 = nm.V1(0.88f, 1.0f, f2);
                    editField.setScaleX(V1);
                    editField.setScaleY(V1);
                } else {
                    f8 = 6.0f;
                    f13 = 1.0f;
                }
                if (senderSelectView != null) {
                    float V12 = nm.V1(0.8f, f13, f2);
                    senderSelectView.setScaleX(V12);
                    senderSelectView.setScaleY(V12);
                    senderSelectView.setTranslationY(nm.Y1(f2, -nm.M(2.0f), 0));
                }
            } else {
                f8 = 6.0f;
            }
            if (this.b2) {
                M = 0.0f;
            } else {
                M = nm.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.b2 && !this.Z1) {
                i = nm.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (nm.M(f8) * f2) + max3;
            if8 if8Var = this.p0;
            ov ovVar = if8Var.c;
            if8Var.O = M2;
            if (Math.abs(if8Var.P - max4) > 0.1f) {
                if8Var.P = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                ovVar.setPadding(nm.M(8.0f), Math.max(0, ((int) max4) - ovVar.getTop()) + nm.M(7.5f), nm.M(8.0f), nm.M(7.5f));
                if (!ovVar.canScrollVertically(1)) {
                    if8Var.d.g1(0, nm.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            if8Var.setTranslationY(-if8Var.O);
            if8Var.invalidate();
            xg6 xg6Var = lmbVar.H0;
            if (xg6Var != null) {
                xg6Var.setKeyboardOffset(max);
            }
            ne9 ne9Var2 = this.J1;
            sg8 sg8Var = this.s1;
            if (ne9Var2 != null) {
                if (this.U1 > 0.0f && (sg8Var == null || !sg8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                ne9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                vf8Var = this.t0;
                imageView = this.r0;
                eg8Var = this.o0;
                vf8Var2 = this.h0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.A1 && childAt.getTag(2131296593) == null && childAt != eg8Var.c0.m(getContext())) {
                    nf8 nf8Var8 = this.F1;
                    if (nf8Var8 != null && childAt == nf8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.F1.getEmojiView().getMeasuredHeight() - this.l2);
                    } else if (childAt instanceof bn5) {
                        bn5 bn5Var = (bn5) childAt;
                        View view2 = bn5Var.c;
                        if (view2 != null) {
                            bn5Var.d(view2);
                        }
                    } else if (childAt != this.n2 && childAt != ag8Var && childAt != imageView && childAt != this.s0 && childAt != vf8Var && childAt != this.A2 && childAt != this.H1 && childAt != vf8Var2 && ((ne9Var = this.V2) == null || ne9Var.getReactionsWindow() == null || childAt != this.V2.getReactionsWindow().c)) {
                        float f20 = this.U1;
                        f20 = (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.o2) * f21) - (nm.M(7.0f) * f20)) - this.l2) - (nm.M(f10) * f21)) - (nm.M(20.0f) * lmbVar.h0);
                        if (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) {
                            M3 += this.l2;
                        }
                        if (this.b2) {
                            f12 = (1.0f - this.V1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.F2) {
                            M3 = lmbVar.h0 * (-nm.M(20.0f));
                        }
                        if (childAt == this.H2) {
                            M3 -= this.F1.getMeasuredHeight() - this.F1.getAnimatedTop();
                            f12 = this.U1;
                            childAt.invalidate();
                        }
                        if (childAt == this.G1) {
                            M3 -= this.F1.getMeasuredHeight() - this.F1.getAnimatedTop();
                            f12 *= this.U1;
                        }
                        if (childAt == this.J1) {
                            float f22 = (1.0f - snVar3.c) * (1.0f - f18) * (1.0f - snVar2.c) * this.U1;
                            float f23 = f12 * f22 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f23 == 0.0f) {
                                this.J1.k();
                            }
                            childAt.setAlpha(f23);
                            float f24 = (f22 * 0.2f) + f9;
                            childAt.setScaleX(f24);
                            childAt.setScaleY(f24);
                        } else {
                            childAt.setTranslationY(M3);
                            nf8 nf8Var9 = this.F1;
                            if (nf8Var9 == null || childAt != nf8Var9.G2) {
                                childAt.setAlpha(f12);
                            }
                        }
                    }
                } else if (childAt == this.A1) {
                    if (this.b2) {
                        childAt.setAlpha((1.0f - this.H3) * (1.0f - this.V1) * hideInterfaceAlpha);
                    } else {
                        childAt.setAlpha((1.0f - this.H3) * hideInterfaceAlpha);
                    }
                }
                i8++;
            }
            float f25 = 0.0f;
            float f26 = (1.0f - f15) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.H3) * f26);
            vf8Var2.setAlpha((1.0f - this.H3) * f26);
            if (vf8Var != null) {
                vf8Var.setAlpha((1.0f - this.H3) * f26);
            }
            for (int i9 = 0; i9 < ag8Var.getChildCount(); i9++) {
                View childAt2 = ag8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.q0) {
                    qg8 qg8Var = this.S0;
                    a6 a6Var = this.c0;
                    if (childAt2 != qg8Var && childAt2 != this.a0 && childAt2 != this.b0 && childAt2 != a6Var && childAt2 != this.A1 && childAt2 != eg8Var && childAt2 != this.g0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == a6Var) {
                            f11 = this.I2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.H3;
                        if (childAt2 == eg8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.F1 != null) {
                float M4 = nm.M(40.0f);
                if (!sg8Var.f) {
                    if (this.w2) {
                        M4 += nm.M(46.0f);
                    }
                    if (this.x2 && this.h1) {
                        M4 += nm.M(46.0f);
                    }
                    if (vf8Var2.getVisibility() == 0) {
                        M4 = (M4 - nm.M(40.0f)) + vf8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = nm.M(46.0f);
                    M4 = nm.M(46.0f);
                    pr7 pr7Var = this.E1;
                    if (pr7Var != null && pr7Var.getVisibility() == 0) {
                        M4 += nm.M(46.0f);
                    }
                    f25 = M5;
                }
                nf8 nf8Var10 = this.F1;
                float f28 = -nm.M(10.0f);
                float f29 = -(nm.M(10.0f) + M4 + f25);
                float f30 = this.U1;
                if ((this.w2 || this.i1) && !sg8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nf8Var10.Y1(f28, f29, f30, z2);
                if (this.F1.getEmojiView() != null) {
                    this.F1.getEmojiView().setAlpha(this.U1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        wg6 wg6Var;
        boolean z;
        int i3 = ex7.E5;
        long j = 0;
        lmb lmbVar = this.n0;
        boolean z2 = false;
        if (i != i3 && (i != ex7.G5 || lmbVar.R0 != objArr[0])) {
            if (i == ex7.s3) {
                W0(false);
                return;
            } else if (i == ex7.r4) {
                this.o0.e0.invalidate();
                return;
            } else if (i == ex7.M5) {
                b0(true);
                return;
            } else if (i == ex7.e3) {
                iz n = mk7.w1(this.g2).S1().n();
                if (n != null && n.a(this.g2, 1) && this.u1 != null) {
                    hw0 hw0Var = new hw0(this, (byte) 9);
                    Context X = nm.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    ((cmb) this.u1).h(new kb6(n.b(), this.g2, null, X, hw0Var));
                    return;
                }
                return;
            } else if (i == ex7.o3) {
                koc R2 = mk7.w1(this.g2).R2(this.f1);
                if (this.f1 >= 0 && !t9f.h(this.g2).p() && (R2 instanceof noc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.j1 != z || this.l1 != gj3.j(R2)) {
                    this.j1 = z;
                    this.l1 = gj3.j(R2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == ex7.V) {
                Object obj = objArr[0];
                if ((obj instanceof dxb) && this.f1 == (-((dxb) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == ex7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (lmbVar != null && (wg6Var = lmbVar.E0) != null && wg6Var.j() == longValue) {
                    W0(false);
                    nf8 nf8Var = this.F1;
                    if (nf8Var != null) {
                        nf8Var.Q(true);
                        this.F1.O2(true);
                        b0(true);
                    }
                    if8 if8Var = this.p0;
                    if (if8Var != null) {
                        wg6 wg6Var2 = if8Var.T;
                        if (wg6Var2 != null) {
                            j = wg6Var2.m();
                        }
                        if (if8Var.L != j) {
                            if8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == ex7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        pg8 pg8Var = this.u1;
        if (pg8Var == null || !((cmb) pg8Var).d.K0) {
            if (this.o1) {
                b1();
                if (this.e1 == 0) {
                    if (!this.i2) {
                        this.i2 = true;
                        ((cmb) this.u1).j();
                        return;
                    }
                    return;
                }
                int i4 = this.n1;
                ArrayList arrayList = this.Z0;
                int size = arrayList.size();
                ArrayList arrayList2 = this.a1;
                if (i4 >= arrayList2.size() + size) {
                    this.n1 = (arrayList2.size() + arrayList.size()) - 1;
                }
                W0(false);
                if (this.g1 || this.h1) {
                    c1(true);
                }
            }
            flc flcVar = lmbVar.T0;
            if (flcVar != null) {
                this.w1.U(flcVar, true);
            } else {
                long j2 = this.f1;
                if (j2 != 0) {
                    xfb xfbVar = this.w1;
                    flc x = xfbVar.x(j2);
                    if (x == null) {
                        x = xfbVar.y(j2);
                        z2 = true;
                    }
                    xfbVar.U(x, z2);
                }
            }
            a8 a8Var = this.W0;
            if (a8Var != null) {
                ViewPropertyAnimator animate = a8Var.animate();
                if (this.w1.L(this.f1) && this.s1.e && !apa.b()) {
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
        tx1 tx1Var;
        Canvas canvas2;
        uo uoVar;
        uo uoVar2;
        d1();
        if (this.h1 && (uoVar2 = this.u0) != null) {
            uoVar2.setBounds(0, 0, getMeasuredWidth(), nm.M(40.0f));
        }
        if (this.h1 && (uoVar = this.v0) != null) {
            uoVar.setBounds(0, 0, getMeasuredWidth(), nm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        vf8 vf8Var = this.h0;
        if (z) {
            float measuredWidth = (vf8Var.getMeasuredWidth() / 2.0f) + vf8Var.getX() + linearLayout.getX();
            float measuredHeight = (vf8Var.getMeasuredHeight() / 2.0f) + vf8Var.getY() + linearLayout.getY();
            int M = nm.M(24.0f);
            float f = M / 2.0f;
            float V1 = nm.V1(this.a3, measuredWidth - f, i63.g.getInterpolation(this.Z2));
            float V12 = nm.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = nm.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                cn cnVar = this.S2;
                if (cnVar != null) {
                    float f2 = Y1;
                    cnVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
                    this.S2.draw(canvas);
                }
            } else {
                float f3 = Y1;
                ImageReceiver imageReceiver = this.R2;
                imageReceiver.g0(V1, V12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.U2) {
            float measuredWidth2 = (vf8Var.getMeasuredWidth() / 2.0f) + vf8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (vf8Var.getMeasuredHeight() / 2.0f) + vf8Var.getY() + linearLayout.getY();
            int M2 = nm.M(120.0f);
            if (!this.T2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.P2;
                imageReceiver2.g0(f6, f7, f4, f4);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.U2 = false;
                }
            } else {
                en enVar = this.Q2;
                if (enVar != null) {
                    float f8 = M2 / 2.0f;
                    enVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
                    this.Q2.b(canvas);
                    if (this.Q2.c()) {
                        this.Q2.d(this);
                        this.Q2 = null;
                        this.U2 = false;
                    }
                } else {
                    this.U2 = false;
                }
            }
        }
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            tx1 tx1Var2 = nf8Var.q2;
            tx1 tx1Var3 = nf8Var.r2;
            if (nf8Var.getAlpha() != 0.0f && (tx1Var = nf8Var.i1) != null && tx1Var.getParent() != null && nf8Var.i1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(nf8Var.i1.getX() + tx1Var2.getX() + tx1Var3.getX() + nf8Var.getX(), nf8Var.i1.getY() + tx1Var2.getY() + tx1Var3.getY() + nf8Var.getY());
                if (nf8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, nf8Var.getMeasuredWidth(), nf8Var.getMeasuredHeight(), (int) (nf8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                nf8Var.i1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ne9 ne9Var;
        ne9 ne9Var2;
        e75 e75Var;
        float M;
        float f;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        nf8 nf8Var = this.F1;
        Paint paint = this.R1;
        vf8 vf8Var = this.h0;
        rg8 rg8Var = this.b1;
        if (view == nf8Var) {
            float f2 = this.U1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            sg8 sg8Var = this.s1;
            if (i > 0 && !sg8Var.f) {
                rg8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rg8Var.l);
            }
            RectF rectF = rg8Var.h;
            RectF rectF2 = rg8Var.i;
            RectF rectF3 = rg8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + nm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = nm.M(40.0f);
            if (!sg8Var.f) {
                if (this.w2) {
                    M2 += nm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += nm.M(46.0f);
                }
                if (vf8Var != null && vf8Var.getVisibility() == 0) {
                    M2 = (M2 - nm.M(40.0f)) + vf8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = nm.M(46.0f);
                M2 = nm.M(46.0f);
                pr7 pr7Var = this.E1;
                if (pr7Var != null && pr7Var.getVisibility() == 0) {
                    M2 += nm.M(46.0f);
                }
            }
            rectF2.set(nm.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - nm.M(5.0f)) - nm.M(38.0f), (getMeasuredWidth() - nm.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - nm.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            if (this.F1.getMeasuredHeight() > nm.M(50.0f)) {
                f = ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - nm.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.F1.getEditField().setTranslationY(sh4.z(1.0f, this.U1, -nm.M(2.0f), f));
            float M3 = nm.M(50.0f) / 2.0f;
            nm.Z1(this.U1, rectF2, rg8Var.h, rectF3);
            in0 in0Var = this.P1;
            if (in0Var != null) {
                in0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                in0Var.s(M3);
                in0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                in0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.U1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else if (nf8Var != null && nf8Var.a1(view)) {
            float M4 = nm.M(30.0f);
            RectF rectF4 = rg8Var.k;
            RectF rectF5 = rg8Var.k;
            rectF4.set(0.0f, view.getY() + nm.M(1.0f), getWidth(), nm.M(20.0f) + getHeight());
            this.E3.rewind();
            this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.E3);
            in0 in0Var2 = this.Q1;
            if (in0Var2 != null) {
                in0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                in0Var2.t(M4, M4, M4, M4);
                in0Var2.setAlpha(255);
                in0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.J1 && this.F1 != null) {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-ne9Var.getMeasuredHeight())) - nm.M(18.0f));
            } else {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (vf8Var.getY() + (-(ne9Var2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - nm.M(18.0f));
                } else {
                    ag8 ag8Var = this.G0;
                    if (view == ag8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (e75Var = this.k3) != null && !e75Var.r) {
                        RecordingCanvas i2 = e75Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i2.drawColor(so2.f(0.2f, -16777216, -1));
                        i2.translate(ag8Var.getX(), ag8Var.getY());
                        view.draw(i2);
                        e75Var.j();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 == null && getContext() != null) {
            zo2 zo2Var = new zo2(getContext(), this.l3);
            this.B1 = zo2Var;
            zo2Var.setOnClickListener(new cf8(this, (byte) 5));
            addView(this.B1, euh.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        y73 y73Var = this.f0;
        nf8 nf8Var = new nf8(this, nm.X(getContext()), this, new gw0(y73Var, (byte) 4));
        this.F1 = nf8Var;
        ox3 editField = nf8Var.getEditField();
        editField.getClass();
        fx3 fx3Var = new fx3(editField, (byte) 0);
        editField.x0 = fx3Var;
        fx3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        fx3 fx3Var2 = new fx3(editField, (byte) 1);
        editField.y0 = fx3Var2;
        fx3Var2.b = 5;
        fx3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new of8(this));
        setDelegate(this.F1);
        nf8 nf8Var2 = this.F1;
        nf8Var2.l6 = false;
        nf8Var2.m6 = true;
        if (this.s1.f) {
            nf8Var2.M1(false, false, false);
        } else {
            nf8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        nf8 nf8Var3 = this.F1;
        nf8Var3.n6 = true;
        addView(nf8Var3, euh.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.O2(false);
        }
        this.F1.y3 = this.d2;
        d50 d50Var = this.q2;
        ((ArrayList) d50Var.g).add(this.G0);
        ((ArrayList) d50Var.g).add(this);
        if (this.E0) {
            this.F1.p1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        a12 a12Var = new a12(getContext(), y73Var, this.l3, this.j3);
        this.G1 = a12Var;
        a12Var.setOnClickListener(new ze8(this, (byte) 2));
        addView(this.G1, euh.e(57, 300, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        gib gibVar = new gib(getContext(), this.f0);
        this.N1 = gibVar;
        gibVar.setOnClickListener(new cf8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, euh.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.d1;
    }

    public long getCurrentPeer() {
        return this.f1;
    }

    public int getListPosition() {
        return this.p1;
    }

    public Bitmap getPlayingBitmap() {
        ag8 ag8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(ag8Var.getWidth(), ag8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public xfb getStoriesController() {
        return mk7.w1(this.g2).S1();
    }

    public int getStoriesCount() {
        return Math.max(this.h2, this.Z0.size()) + this.a1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.Z0;
    }

    public final void h0() {
        boolean z;
        if (this.E1 == null && getContext() != null) {
            pr7 pr7Var = new pr7(getContext(), this.l3);
            this.E1 = pr7Var;
            pr7Var.setOnClickListener(new cf8(this, (byte) 9));
            pr7 pr7Var2 = this.E1;
            wg6 wg6Var = wg6.Q;
            boolean z2 = true;
            if (wg6Var != null && wg6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            pr7Var2.b(z, false);
            pr7 pr7Var3 = this.E1;
            wg6 wg6Var2 = wg6.Q;
            if (wg6Var2 != null && !wg6Var2.J) {
                z2 = false;
            }
            pr7Var3.a(z2, false);
            addView(this.E1, euh.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.D1 == null && getContext() != null) {
            this.C1 = new o58(getContext(), this.g2);
            p58 p58Var = new p58(getContext(), this.C1, this.l3);
            this.D1 = p58Var;
            p58Var.setOnClickListener(new cf8(this, (byte) 10));
            this.D1.setOnLongClickListener(new ef8(this, (byte) 1));
            addView(this.D1, euh.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.C1, euh.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void j0() {
        int i;
        if (this.K1 != null) {
            return;
        }
        if (this.F1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.K1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(2131231990);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.L1 = textView;
        textView.setTextColor(-8026747);
        this.L1.setTextSize(1, 16.0f);
        TextView textView2 = this.L1;
        if (this.i1) {
            i = 2131744081;
        } else {
            i = 2131743909;
        }
        textView2.setText(fj6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.M1 = textView3;
        textView3.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView4 = this.M1;
        int M = nm.M(40.0f);
        textView4.setBackground(yle.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        u0i.a(this.M1);
        this.M1.setText(fj6.M0(2131743908, null));
        this.M1.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
        this.K1.addView(imageView, euh.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, euh.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, euh.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, euh.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        r87 r87Var = new r87(getContext(), (byte) 3);
        this.F2 = r87Var;
        r87Var.setTextSize(1, 14.0f);
        this.F2.setTextColor(so2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(fj6.M0(2131743907, null));
        addView(this.F2, euh.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        vf8 vf8Var = new vf8(this, getContext(), (byte) 0);
        this.A1 = vf8Var;
        vf8Var.setClickable(true);
        addView(this.A1, euh.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        u91 u91Var = new u91(this, getContext());
        this.j2 = u91Var;
        u91Var.setOnClickListener(new cf8(this, (byte) 8));
        this.A1.addView(this.j2, euh.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        r02 r02Var = new r02((byte) 1, getContext(), false);
        this.f2 = r02Var;
        r02Var.setAvatarsTextSize(nm.M(18.0f));
        this.A1.addView(this.f2, euh.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, euh.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        u91 u91Var2 = this.j2;
        int M = nm.M(15.0f);
        int p = so2.p(-1, 120);
        u91Var2.setBackground(yle.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(yle.L(so2.p(-1, 120), -nm.M(2.0f), -nm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.s1.f) {
            boolean p = t9f.h(this.g2).p();
            y73 y73Var = this.f0;
            if (p) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, fj6.M0(2131744307, null), false, y73Var).setOnClickListener(new cf8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232184);
            drawable.setColorFilter(new PorterDuffColorFilter(so2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            jf8 jf8Var = new jf8(getContext().getDrawable(2131232396), drawable, (byte) 0);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, fj6.M0(2131744307, null), false, y73Var);
            c.setOnClickListener(new cf8(this, (byte) 13));
            c.setIcon(jf8Var);
        }
    }

    public final void n0() {
        if (this.E2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0(2131743869, null));
        int i = yle.A6;
        y73 y73Var = this.f0;
        ane.X(textView, i, y73Var);
        TextView textView2 = new TextView(getContext());
        u0i.a(textView2);
        textView2.setText(fj6.M0(2131754183, null));
        int i2 = yle.Bi;
        ane.X(textView2, i2, y73Var);
        textView2.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 15.0f);
        int M = nm.M(8.0f);
        int i3 = yle.xi;
        int u0 = yle.u0(i3, y73Var);
        int p = so2.p(yle.u0(i2, y73Var), 30);
        qw9 h0 = yle.h0(M, M, M, M, u0, p, p);
        wme M2 = ane.M(i3);
        wme g = ane.g(i2, 30);
        textView2.setBackground(h0);
        ane.j(textView2, h0, M2, g, y73Var);
        textView2.setOnClickListener(new cf8(this, (byte) 6));
        linearLayout.addView(textView, euh.o(-1, -2));
        linearLayout.addView(textView2, euh.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, euh.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        if (u0()) {
            i = 2131751487;
        } else {
            i = 2131751410;
        }
        String M0 = fj6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        if (u0()) {
            i2 = 2131751488;
        } else {
            i2 = 2131751411;
        }
        zeVar.X = fj6.M0(i2, null);
        alertDialog$Builder.j(fj6.M0(2131751521, null), new ze8(this, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new s98((byte) 6));
        ((cmb) this.u1).h(zeVar);
        zeVar.i();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            nf8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((wd9) arrayList.get(i)).b(true);
                i++;
            } else {
                ex7.f(this.g2).b(this, ex7.V);
                ex7.f(this.g2).b(this, ex7.H2);
                ex7.f(this.g2).b(this, ex7.E5);
                ex7.f(this.g2).b(this, ex7.s3);
                ex7.f(this.g2).b(this, ex7.G5);
                ex7.f(this.g2).b(this, ex7.M5);
                ex7.f(this.g2).b(this, ex7.e3);
                ex7.f(this.g2).b(this, ex7.o3);
                ex7.f(this.g2).b(this, ex7.E);
                ex7.e().b(this, ex7.r4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            nf8Var.o1();
        }
        cn cnVar = this.S2;
        if (cnVar != null) {
            cnVar.o(this);
            this.S2 = null;
        }
        en enVar = this.Q2;
        if (enVar != null) {
            enVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((wd9) arrayList.get(i)).b(false);
                i++;
            } else {
                ex7.f(this.g2).n(this, ex7.V);
                ex7.f(this.g2).n(this, ex7.H2);
                ex7.f(this.g2).n(this, ex7.E5);
                ex7.f(this.g2).n(this, ex7.s3);
                ex7.f(this.g2).n(this, ex7.G5);
                ex7.f(this.g2).n(this, ex7.M5);
                ex7.f(this.g2).n(this, ex7.e3);
                ex7.f(this.g2).n(this, ex7.o3);
                ex7.f(this.g2).n(this, ex7.E);
                ex7.e().n(this, ex7.r4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), nm.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U1 = -1.0f;
        this.z2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        wg6 wg6Var;
        ukc l;
        long e = t9f.h(this.g2).e();
        int i = (this.f1 > 0L ? 1 : (this.f1 == 0L ? 0 : -1));
        lmb lmbVar = this.n0;
        if (i < 0) {
            wg6 wg6Var2 = lmbVar.E0;
            if (wg6Var2 != null && z) {
                ukc l2 = wg6Var2.l();
                bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
                if (lmbVar.E0.o() || qe2.w(14, O0)) {
                    if (l2 == null || this.f1 == gj3.n(l2) || gj3.n(l2) == t9f.h(this.g2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (lmbVar != null && (wg6Var = lmbVar.E0) != null && wg6Var.o()) {
            if (!z || (l = lmbVar.E0.l()) == null || this.f1 == gj3.n(l) || gj3.n(l) == e || this.f1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        d50 d50Var = this.q2;
        if (((ry) d50Var.e) != null) {
            if (((SurfaceView) d50Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    nm.A0((SurfaceView) d50Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) d50Var.f;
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
        ag8 ag8Var = this.G0;
        canvas.scale(i / ag8Var.getMeasuredWidth(), i2 / ag8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(vjb vjbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        pg8 pg8Var = this.u1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        xjb xjbVar = new xjb(context, i, this.f0);
        xjbVar.N0(vjbVar);
        os1 os1Var = xjbVar.k1;
        if (os1Var != null) {
            for (View view : os1Var.getViewPages()) {
                if (view instanceof sjb) {
                    ((sjb) view).f(false);
                }
            }
        }
        xjbVar.H0(true);
        xjbVar.M1 = new ve8(this, storyItem, (byte) 3);
        ((cmb) pg8Var).h(xjbVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.g2 = i;
        this.w1 = mk7.w1(i).j0;
        this.O0.b = i;
        ne9 ne9Var = this.J1;
        if (ne9Var != null) {
            ne9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        ne9 ne9Var2 = this.V2;
        if (ne9Var2 != null) {
            ne9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(pg8 pg8Var) {
        this.u1 = pg8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.J2 != z) {
            this.J2 = z;
            if (z) {
                this.I0.l1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.o1) {
            this.p2 = z;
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
        if (this.F0 != z) {
            this.F0 = z;
            this.G0.invalidate();
            if (this.o1 && this.n0.a && Build.VERSION.SDK_INT < 33) {
                hw6 hw6Var = this.z3;
                if (z) {
                    nm.r(hw6Var);
                    nm.i3(hw6Var, 250L);
                    return;
                }
                nm.r(hw6Var);
                lmb lmbVar = ((cmb) this.u1).d;
                lmbVar.o1 = true;
                lmbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            tm tmVar = this.I0;
            if (z) {
                tmVar.v0();
                tmVar.x0 = false;
            } else {
                tmVar.u0(false);
                tmVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        ag8 ag8Var = this.G0;
        float x2 = view.getX() + ag8Var.getX() + x;
        float y = view.getY() + ag8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        pfb pfbVar;
        lmb lmbVar = this.n0;
        if (lmbVar != null && (pfbVar = lmbVar.R0) != null && pfbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        k2d b2;
        if (u0() && (b2 = mk7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-nm.M(8.0f)) * this.H3;
        qg8 qg8Var = this.S0;
        qg8Var.setTranslationY(f2);
        qg8Var.setAlpha(1.0f - this.H3);
        float f3 = (-nm.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.H3);
        float f4 = (-nm.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.H3);
        float f5 = (-nm.M(8.0f)) * this.H3;
        a6 a6Var = this.c0;
        a6Var.setTranslationY(f5);
        a6Var.setAlpha((1.0f - this.H3) * this.I2);
        vf8 vf8Var = this.A1;
        if (vf8Var != null) {
            vf8Var.setTranslationY(nm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        yjb yjbVar = this.g0;
        if (yjbVar != null) {
            yjbVar.setTranslationY((-nm.M(8.0f)) * this.H3);
            yjbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        pg8 pg8Var = this.u1;
        if (pg8Var == null) {
            f = 0.0f;
        } else {
            f = ((cmb) pg8Var).d.Z;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        vf8 vf8Var2 = this.h0;
        if (vf8Var2 != null) {
            vf8Var2.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        vf8 vf8Var3 = this.t0;
        if (vf8Var3 != null) {
            vf8Var3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            nf8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(af9 af9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        sg8 sg8Var = this.s1;
        TL_stories.StoryItem storyItem = sg8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && af9Var == null) {
            V();
            this.w1.i0(this.f1, sg8Var.a, null);
        } else if (af9Var == null) {
            lsb lsbVar = (lsb) zz6.e0(this.g2).r.get("❤");
            if (lsbVar != null) {
                this.T2 = false;
                TLRPC.Document document = lsbVar.around_animation;
                String a = we9.a();
                au5 b = au5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.b0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, sg8Var.a, af9.b(lsbVar));
            }
        } else {
            V();
            this.w1.i0(this.f1, sg8Var.a, af9Var);
        }
        TL_stories.StoryItem storyItem2 = sg8Var.a;
        vf8 vf8Var = this.h0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.i0.setReaction(af9.e(reaction));
            vf8Var.setContentDescription(fj6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.i0.setReaction(null);
            vf8Var.setContentDescription(fj6.M0(2131754846, null));
            z2 = false;
        }
        if (this.h1 && z) {
            TL_stories.StoryItem storyItem3 = sg8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new vuc();
            }
            vuc vucVar = sg8Var.a.views;
            int i2 = vucVar.reactions_count;
            if (z2) {
                i = 1;
            } else {
                i = -1;
            }
            int i3 = i2 + i;
            vucVar.reactions_count = i3;
            if (i3 < 0) {
                vucVar.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = sg8Var.a;
        df9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        wg6 wg6Var;
        boolean z;
        if (this.r3 == null) {
            lmb lmbVar = this.n0;
            if (lmbVar != null && (wg6Var = lmbVar.E0) != null) {
                r3c r3cVar = wg6Var.s;
                if (r3cVar == null) {
                    z = false;
                } else {
                    z = !r3cVar.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            i9d P1 = mk7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            nf8 nf8Var = this.F1;
            if (nf8Var != null && P1 != null) {
                nf8Var.O2(true);
            }
        }
    }
}
