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
public abstract class bf8 extends zua implements uv7 {
    public static final int I3 = 0;
    public long A0;
    public de8 A1;
    public zm5 A2;
    public final sn A3;
    public long B0;
    public yo2 B1;
    public final om8 B2;
    public final sn B3;
    public boolean C0;
    public v38 C1;
    public boolean C2;
    public final sn C3;
    public boolean D0;
    public w38 D1;
    public be8 D2;
    public float D3;
    public boolean E0;
    public kq7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public vd8 F1;
    public l77 F2;
    public boolean F3;
    public final ie8 G0;
    public z02 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public ym5 H1;
    public xd8 H2;
    public float H3;
    public final tm I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public vc9 J1;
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
    public final ge8 N0;
    public lgb N1;
    public boolean N2;
    public final rz3 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public jba P0;
    public final in0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final in0 Q1;
    public en Q2;
    public final sd0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final ye8 S0;
    public int S1;
    public cn S2;
    public final mgb T0;
    public ValueAnimator T1;
    public boolean T2;
    public iii U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public vc9 V2;
    public a8 W0;
    public float W1;
    public boolean W2;
    public we8 X0;
    public int X1;
    public float X2;
    public nic Y0;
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
    public final ze8 b1;
    public boolean b2;
    public int b3;
    public final a6 c0;
    public final av9 c1;
    public int c2;
    public int c3;
    public final sa9 d0;
    public ArrayList d1;
    public final int d2;
    public id8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final x73 f0;
    public long f1;
    public q02 f2;
    public boolean f3;
    public final dib g0;
    public boolean g1;
    public int g2;
    public w37 g3;
    public final de8 h0;
    public boolean h1;
    public int h2;
    public a8 h3;
    public heb i0;
    public boolean i1;
    public boolean i2;
    public a8 i3;
    public ym5 j0;
    public boolean j1;
    public t91 j2;
    public final kn0 j3;
    public ym5 k0;
    public boolean k1;
    public boolean k2;
    public final d75 k3;
    public ym5 l0;
    public long l1;
    public float l2;
    public final bn0 l3;
    public int m0;
    public final float m1;
    public w51 m2;
    public ahd m3;
    public final qkb n0;
    public int n1;
    public s n2;
    public ji1 n3;
    public final me8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final qd8 p0;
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
    public o6d r3;
    public final LinearLayout s0;
    public final af8 s1;
    public final sn s2;
    public final id8 s3;
    public final de8 t0;
    public final qq t1;
    public final sn t2;
    public int t3;
    public uo u0;
    public xe8 u1;
    public float u2;
    public final id8 u3;
    public uo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public sn w0;
    public deb w1;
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
    public final bv6 z3;

    public bf8(Context context, final qkb qkbVar, ze8 ze8Var, x73 x73Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        af8 af8Var = new af8(this);
        this.s1 = af8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new sn(this);
        this.t2 = new sn(this);
        om8 om8Var = new om8();
        this.B2 = om8Var;
        this.I2 = 1.0f;
        this.s3 = new id8(this, (byte) 0);
        this.u3 = new id8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new bv6(this, (byte) 11);
        this.A3 = new sn(this);
        this.B3 = new sn(this);
        this.C3 = new sn(this);
        this.E3 = new Path();
        om8Var.E = new p77(this, (byte) 7);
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
        this.R0 = new sd0((wie) null);
        this.n0 = qkbVar;
        this.b1 = ze8Var;
        this.t1 = ze8Var.g;
        this.w1 = gj7.w1(b6f.w0).S1();
        ze8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = x73Var;
        setClipChildren(false);
        ge8 ge8Var = new ge8(this, context, this.G0, x73Var, qkbVar);
        this.N0 = ge8Var;
        bn0 bn0Var = new bn0(0.8f, aje.De, x73Var);
        this.l3 = bn0Var;
        z65 z65Var = new z65();
        z65Var.a(ro2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && fna.e()) {
            d75 d75Var = new d75(z65Var);
            this.k3 = d75Var;
            d75Var.l(nm.M(8.0f));
            z65Var = d75Var;
        } else {
            this.k3 = null;
        }
        wff wffVar = new wff(this);
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        kn0Var.h = wffVar;
        kn0Var.i = this;
        this.j3 = kn0Var;
        this.P1 = kn0Var.c(this, bn0Var, false);
        in0 c = kn0Var.c(this, bn0Var, false);
        this.Q1 = c;
        c.v(nm.M(32.0f));
        ie8 ie8Var = new ie8(this, context, ze8Var, qkbVar);
        this.G0 = ie8Var;
        ie8Var.setClipChildren(false);
        this.O0 = new rz3(this.g2, ie8Var);
        ie8Var.addView(ge8Var, nqh.c(-1.0f, -1));
        me8 me8Var = new me8(this, getContext(), qkbVar.H, qkbVar, x73Var);
        this.o0 = me8Var;
        me8Var.e0.setOnClickListener(new jd8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(ze8Var.m);
        int M = nm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new jd8(this, (byte) 2));
        imageView.setContentDescription(ki6.M0(2131745015, null));
        cxh.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(ze8Var.n);
        imageView2.setPadding(M, M, M, M);
        de8 de8Var = new de8(this, getContext(), (byte) 1);
        this.t0 = de8Var;
        uo uoVar = this.v0;
        if (uoVar != null) {
            uoVar.setCallback(de8Var);
        }
        de8Var.setWillNotDraw(false);
        de8Var.setOnClickListener(new jd8(this, (byte) 3));
        de8 de8Var2 = new de8(this, getContext(), (byte) 2);
        this.h0 = de8Var2;
        uo uoVar2 = this.u0;
        if (uoVar2 != null) {
            uoVar2.setCallback(de8Var2);
        }
        de8Var2.setWillNotDraw(false);
        de8Var2.setOnClickListener(new jd8(this, (byte) 4));
        de8Var2.setOnLongClickListener(new u0(this, qkbVar, (byte) 6));
        heb hebVar = new heb(context, ze8Var);
        this.i0 = hebVar;
        hebVar.setPadding(M, M, M, M);
        de8Var2.addView(this.i0, nqh.e(40, 40, 3));
        de8Var.addView(imageView2, nqh.e(40, 40, 3));
        cxh.b(de8Var2, 0.3f, 5.0f);
        cxh.b(de8Var, 0.3f, 5.0f);
        tmVar.C1 = true;
        tmVar.n0(ie8Var);
        av9 av9Var = new av9(10);
        this.c1 = av9Var;
        ie8Var.setOutlineProvider(av9Var);
        ie8Var.setClipToOutline(true);
        addView(ie8Var);
        ye8 ye8Var = new ye8(context, af8Var);
        this.S0 = ye8Var;
        ye8Var.setOnClickListener(new View.OnClickListener(this) {
            public final bf8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                qkb qkbVar2 = qkbVar;
                bf8 bf8Var = this.b;
                switch (b) {
                    case 0:
                        if (bf8Var.s1.h()) {
                            qkbVar2.T();
                            if (!qkb.G1) {
                                gj7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            a6 a6Var = bf8Var.c0;
                            if (!qkb.G1) {
                                i = 2131747948;
                            } else {
                                i = 2131743298;
                            }
                            a6Var.setContentDescription(ki6.M0(i, null));
                            return;
                        }
                        bf8Var.R0(true);
                        return;
                    default:
                        long j = b6f.h(bf8Var.g2).n;
                        long j2 = bf8Var.f1;
                        if (j == j2) {
                            Bundle i2 = g59.i(1, "type");
                            i2.putLong("dialog_id", bf8Var.f1);
                            qkbVar2.L(new zs6(i2, null));
                            return;
                        } else if (j2 > 0) {
                            qkbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            qkbVar2.L(yv1.ra(j2));
                            return;
                        }
                }
            }
        });
        ie8Var.addView(ye8Var, nqh.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, nqh.r(40, 40, 5));
        linearLayout.addView(de8Var, nqh.r(40, 40, 5));
        linearLayout.addView(de8Var2, nqh.r(40, 40, 5));
        addView(linearLayout, nqh.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(ze8Var.q);
        imageView3.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        imageView3.setBackground(aje.d0(-1, 1, -1));
        imageView3.setContentDescription(ki6.M0(2131754834, null));
        ie8Var.addView(imageView3, nqh.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(ze8Var.r);
        imageView4.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        imageView4.setBackground(aje.d0(-1, 1, -1));
        imageView4.setContentDescription(ki6.M0(2131754803, null));
        ie8Var.addView(imageView4, nqh.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new hq6(qkbVar, (byte) 15));
        imageView3.setOnClickListener(new yi(this, x73Var, qkbVar, context, ze8Var, (byte) 11));
        a6 a6Var = new a6(context, (byte) 27);
        this.c0 = a6Var;
        ie8Var.addView(a6Var, nqh.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.d0 = imageView5;
        imageView5.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        a6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.e0 = imageView6;
        imageView6.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        imageView6.setImageDrawable(ze8Var.t);
        a6Var.addView(imageView6);
        imageView6.setVisibility(8);
        dib dibVar = new dib(context);
        this.g0 = dibVar;
        dibVar.setOnClickListener(new jd8(this, (byte) 0));
        ie8Var.addView(dibVar, nqh.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        a6Var.setOnClickListener(new View.OnClickListener(this) {
            public final bf8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                qkb qkbVar2 = qkbVar;
                bf8 bf8Var = this.b;
                switch (b) {
                    case 0:
                        if (bf8Var.s1.h()) {
                            qkbVar2.T();
                            if (!qkb.G1) {
                                gj7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            a6 a6Var2 = bf8Var.c0;
                            if (!qkb.G1) {
                                i = 2131747948;
                            } else {
                                i = 2131743298;
                            }
                            a6Var2.setContentDescription(ki6.M0(i, null));
                            return;
                        }
                        bf8Var.R0(true);
                        return;
                    default:
                        long j = b6f.h(bf8Var.g2).n;
                        long j2 = bf8Var.f1;
                        if (j == j2) {
                            Bundle i2 = g59.i(1, "type");
                            i2.putLong("dialog_id", bf8Var.f1);
                            qkbVar2.L(new zs6(i2, null));
                            return;
                        } else if (j2 > 0) {
                            qkbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            qkbVar2.L(yv1.ra(j2));
                            return;
                        }
                }
            }
        });
        this.T0 = new mgb(this, ze8Var);
        ie8Var.addView(me8Var, nqh.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        qd8 qd8Var = new qd8(this, context, qkbVar, qkbVar.w, view, frameLayout, qkbVar);
        this.p0 = qd8Var;
        ie8Var.addView(view, nqh.e(-1, 200, 87));
        ie8Var.addView(qd8Var, nqh.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ie8Var.addView(frameLayout, nqh.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = nm.M(20.0f);
        int p = ro2.p(-1, 100);
        a6Var.setBackground(aje.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = nm.M(20.0f);
        int p2 = ro2.p(-1, 100);
        imageView3.setBackground(aje.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = nm.M(20.0f);
        int p3 = ro2.p(-1, 100);
        imageView4.setBackground(aje.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = nm.M(20.0f);
        int p4 = ro2.p(-1, 100);
        imageView.setBackground(aje.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = nm.M(20.0f);
        int p5 = ro2.p(-1, 100);
        de8Var2.setBackground(aje.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = nm.M(20.0f);
        int p6 = ro2.p(-1, 100);
        de8Var.setBackground(aje.h0(M7, M7, M7, M7, 0, p6, p6));
        lhe lheVar = me8Var.c0;
        View m = lheVar.m(context);
        nm.F2(m);
        addView(m);
        lheVar.D = new ys1(this, (byte) 2);
        lheVar.Q(this);
    }

    public static void K0(ceb cebVar, ImageReceiver imageReceiver, String str) {
        if (cebVar.s) {
            imageReceiver.W(null, null, yt5.g(cebVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(yt5.g(cebVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public j5 getAccountInstance() {
        return j5.a(this.g2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.s2.c;
        jca jcaVar = this.n0.x;
        if (jcaVar == null) {
            f = 0.0f;
        } else {
            f = jcaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        qkb qkbVar;
        if (!this.s1.f || (qkbVar = this.n0) == null || qkbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return qkbVar.E0.m();
    }

    public final boolean A0() {
        vd8 vd8Var = this.F1;
        if (vd8Var == null) {
            return false;
        }
        boolean z = vd8Var.r3;
        if (z) {
            vd8Var.n2();
        }
        nm.i3(new id8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        pd8 pd8Var;
        dz0 dz0Var;
        int i;
        long j2;
        gj7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = b6f.h(this.g2).e();
        cic l = this.n0.E0.l();
        if (l != null) {
            e = fj3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = fj3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.o3;
        pd8 pd8Var2 = new pd8(this, (byte) 0);
        x73 x73Var = new x73();
        dz0 dz0Var2 = new dz0(1, (wie) x73Var, context, false);
        dz0Var2.D();
        dz0Var2.x0 = false;
        LinearLayout j4 = g59.j(context, 1);
        dz0Var2.Q = j4;
        int[] iArr = gj7.w1(i2).Z3;
        CharSequence k0 = xa7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j3;
            pd8Var = pd8Var2;
            dz0Var = dz0Var2;
            i = ((nn[]) spannable.getSpans(0, k0.length(), nn.class)).length + ((kz3[]) spannable.getSpans(0, k0.length(), kz3.class)).length;
        } else {
            j = j3;
            pd8Var = pd8Var2;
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
        View v61Var = new v61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        dg6 dg6Var = new dg6(i2, context, true);
        LinearLayout j5 = g59.j(context, 0);
        ie ieVar = new ie(context, ki6.M0(2131748453, null), x73Var);
        j5.addView(ieVar, nqh.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        ie ieVar2 = new ie(context, ki6.M0(2131748454, null), x73Var);
        j5.addView(ieVar2, nqh.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        ie ieVar3 = new ie(context, ki6.M0(2131748455, null), x73Var);
        j5.addView(ieVar3, nqh.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        qm5 qm5Var = new qm5(context, x73Var, r6);
        pd8 pd8Var3 = pd8Var;
        d8f[] d8fVarArr = {new pm5(jArr, v61Var, new so2[1], obj, dg6Var, i2, ieVar, ieVar2, ieVar3, qm5Var, new boolean[]{true}, (byte) 0)};
        dg6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = gj7.w1(i2).r4.b3.f();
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
        qm5Var.i0 = iArr5;
        qm5Var.setValue((int) jArr[0]);
        j4.addView(qm5Var, nqh.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        d8fVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, nqh.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = aje.d5;
        TextView b = c0i.b(context, 20.0f, i10, true, x73Var);
        g59.p(b, 17, null, 2131748450);
        j4.addView(b, nqh.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = c0i.b(context, 14.0f, i10, false, x73Var);
        b2.setGravity(17);
        g59.q(null, null, 2131748451, new Object[]{r}, b2);
        j4.addView(b2, nqh.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(dg6Var, nqh.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(v61Var, nqh.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        dz0Var.show();
        v61Var.setOnClickListener(new k35(pd8Var3, jArr, dz0Var, (byte) 4));
    }

    public final void C0() {
        af8 af8Var = this.s1;
        if (af8Var.a == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.id = af8Var.a.id;
        tLMethod.peer = gj7.w1(this.g2).n1(this.f1);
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
        w51 w51Var = this.m2;
        w51Var.d1 = this.f1;
        w51Var.v0();
        this.m2.j0().setText(this.F1.getFieldText());
        ((hkb) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        yxb U0 = gj7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new yv1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.F0(long):void");
    }

    public final void G0() {
        af8 af8Var = this.s1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if ((storyItem == null && af8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = af8Var.f();
        boolean z = af8Var.e;
        if (f != null && f.exists()) {
            MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new ta(this, z, (byte) 4));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        af8 af8Var;
        if (this.o1 != z) {
            this.o1 = z;
            sa9 sa9Var = this.d0;
            int i3 = 0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    qkb qkbVar = ((hkb) this.u1).d;
                    qkbVar.o1 = true;
                    qkbVar.U();
                    bv6 bv6Var = this.z3;
                    nm.r(bv6Var);
                    nm.i3(bv6Var, 100L);
                }
                F0(j);
                X0();
                sa9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().t0(true, true);
                if (this.s1.a != null) {
                    tg4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + af8Var.a.id + " " + af8Var.d());
                }
            } else {
                Z();
                sa9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                qkb qkbVar2 = ((hkb) this.u1).d;
                qkbVar2.L0 = false;
                qkbVar2.U();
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
                deb debVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                xo6 xo6Var = debVar.m;
                fgf fgfVar = (fgf) xo6Var.f(j2);
                if (fgfVar == null) {
                    fgfVar = new fgf(debVar.a, j2, debVar);
                    xo6Var.k(j2, fgfVar);
                }
                fgfVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            af8 af8Var = this.s1;
            af8Var.b = null;
            af8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        nic nicVar = this.n0.T0;
        deb debVar = this.w1;
        boolean z = true;
        if (nicVar != null) {
            debVar.U(nicVar, true);
            return;
        }
        nic x = debVar.x(j);
        if (x == null) {
            x = debVar.y(j);
        } else {
            z = false;
        }
        debVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ye8 ye8Var = this.S0;
        if (i >= 0) {
            if (this.g1 && !z2) {
                ye8Var.b.l(ki6.M0(2131745197, null), false);
                ye8Var.b.i(null);
                return;
            }
            qzc b2 = gj7.w1(this.g2).b2(Long.valueOf(j));
            if (b2 != null && b2.verified) {
                Drawable mutate = getContext().getDrawable(2131232833).mutate();
                mutate.setAlpha(255);
                vo2 vo2Var = new vo2(mutate, null);
                vo2Var.x = true;
                int M = nm.M(16.0f);
                int M2 = nm.M(16.0f);
                vo2Var.h = M;
                vo2Var.n = M2;
                ye8Var.b.i(vo2Var);
            } else {
                ye8Var.b.i(null);
            }
            if (b2 != null) {
                ye8Var.b.l(nz3.m(nm.E2(hx2.n(b2)), ye8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            ye8Var.b.l(null, false);
            return;
        }
        tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-j));
        eh0 eh0Var = ye8Var.b;
        eh0 eh0Var2 = ye8Var.b;
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        eh0Var.l(nm.E2(str), false);
        if (O0 != null && O0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232833).mutate();
            mutate2.setAlpha(255);
            vo2 vo2Var2 = new vo2(mutate2, null);
            vo2Var2.x = true;
            int M3 = nm.M(16.0f);
            int M4 = nm.M(16.0f);
            vo2Var2.h = M3;
            vo2Var2.n = M4;
            eh0Var2.i(vo2Var2);
            return;
        }
        eh0Var2.i(null);
    }

    public final void M0(float f, float f2, jba jbaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != jbaVar) {
            this.P0 = jbaVar;
            if (jbaVar != null) {
                ImageReceiver imageReceiver = jbaVar.a;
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
        af8 af8Var = this.s1;
        if (af8Var.a != null) {
            qkb qkbVar = this.n0;
            if (qkbVar.f != null) {
                String b = af8Var.b();
                tub tubVar = null;
                if (z) {
                    gw0 gw0Var = new gw0(this.f0, (byte) 5);
                    if (this.h1) {
                        tubVar = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    }
                    if (gj7.w1(this.g2).r5() && ((!this.h1 && !n6f.C(this.f1)) || pe2.t0(tubVar))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    be8 be8Var = new be8(this, qkbVar.f.getContext(), b, b, z2, gw0Var);
                    this.D2 = be8Var;
                    be8Var.c2 = true;
                    TL_stories.StoryItem storyItem = af8Var.a;
                    storyItem.dialogId = this.f1;
                    be8Var.z2 = storyItem;
                    be8Var.m2 = new f98(this, (byte) 2);
                    ((hkb) this.u1).h(be8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744299, null)), 500);
            }
        }
    }

    public final void O0() {
        ie8 ie8Var = this.G0;
        x73 x73Var = this.f0;
        new u41(ie8Var, x73Var).t(ki6.M0(2131743282, null), x73Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = ki6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        zeVar.X = ki6.M0(2131746782, null);
        ((hkb) this.u1).h(zeVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            af8 af8Var = this.s1;
            if (af8Var.a != null) {
                this.W2 = z;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(af8Var.a);
                qkb qkbVar = ((hkb) this.u1).d;
                qkbVar.s1 = z;
                qkbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.X2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.V2.setTransitionProgress(this.X2);
                    ofFloat.addUpdateListener(new md8(this, (byte) 1));
                    ofFloat.addListener(new sd8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(h63.g);
                    ofFloat.start();
                    return;
                }
                if (this.V2.getReactionsWindow() != null) {
                    this.V2.getReactionsWindow().e();
                }
                this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new td8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.k0 == null) {
            ym5 ym5Var = new ym5(getContext(), 1);
            ym5Var.p(1.0f, -56.0f);
            this.k0 = ym5Var;
            ym5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
            this.G0.addView(this.k0, nqh.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        ym5 ym5Var2 = this.k0;
        if (z) {
            i = 2131744057;
        } else {
            i = 2131743907;
        }
        ym5Var2.v(ki6.M0(i, null));
        this.k0.y();
    }

    public final void S0() {
        String str;
        n41 K;
        if (this.k1) {
            return;
        }
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                gb6.j1(new hw0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            qkb qkbVar = this.n0;
            if (qkbVar != null) {
                qkbVar.n1 = true;
                qkbVar.U();
            }
            gj7.w1(this.g2).I0().a(this.f1, new pd8(this, (byte) 1));
            return;
        }
        vd8 vd8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        nm.F3(i, vd8Var, null);
        oy0.APP_ERROR.a();
        if (this.f1 >= 0) {
            str = n6f.r(gj7.w1(this.g2).b2(Long.valueOf(this.f1)));
        } else {
            str = "";
        }
        boolean T3 = gj7.w1(this.g2).T3();
        x73 x73Var = this.f0;
        ie8 ie8Var = this.G0;
        if (T3) {
            K = new u41(ie8Var, x73Var).Q(2131624228, 36, nm.X2(ki6.a0(null, null, 2131743207, str)));
        } else {
            K = new u41(ie8Var, x73Var).K(2131624228, nm.X2(ki6.a0(null, null, 2131743207, str)), ki6.M0(2131743208, null), new id8(this, (byte) 11));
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
        bf8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        qkb qkbVar = this.n0;
        qkbVar.getClass();
        if (j != 0 && storyItem != null) {
            qkb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        gkb gkbVar = qkbVar.r0;
        if (gkbVar != null && (currentPeerView = gkbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            n41 J = new u41(this.G0, this.f0).J(2131624029, ki6.M0(2131748122, null), ki6.M0(2131742998, null), 5000, false, new id8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        gj7.w1(this.g2).s0(this.f1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        qzc qzcVar;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g2;
        if (i > 0) {
            qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            qzcVar = b2;
        } else {
            tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            qzcVar = O0;
        }
        nm.i3(new mu0(this, gj7.w1(this.g2), j, !z, str, qzcVar), 200L);
    }

    public final void V() {
        heb hebVar = this.i0;
        hebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new bm(hebVar, (byte) 1)).setDuration(150L).start();
        int M = nm.M(8.0f);
        heb hebVar2 = new heb(getContext(), this.b1);
        this.i0 = hebVar2;
        hebVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, nqh.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (!gj7.w1(this.g2).r5()) {
            return;
        }
        File f = this.s1.f();
        if (f != null && f.exists()) {
            be8 be8Var = this.D2;
            if (be8Var != null) {
                be8Var.dismiss();
            }
            nm.i3(new id8(this, (byte) 8), 120L);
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
        ofFloat.addUpdateListener(new md8(this, (byte) 2));
        this.G3.addListener(new sd8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(h63.h);
        this.G3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (gj7.w1(this.g2).B2()) {
            jog.b(this.g2);
            return;
        }
        int i = fna.Z;
        if (i > 0 && this.O2) {
            int i2 = i - 1;
            fna.Z = i2;
            fna.R(i2);
            ze zeVar = new ze(0, this.f0, getContext());
            zeVar.setTitle(ki6.M0(2131744338, null));
            zeVar.n(ki6.M0(2131744339, null));
            String M0 = ki6.M0(2131746309, null);
            cg cgVar = new cg(runnable, (byte) 15);
            zeVar.p0 = M0;
            zeVar.q0 = cgVar;
            String M02 = ki6.M0(2131752532, null);
            q78 q78Var = new q78((byte) 8);
            zeVar.r0 = M02;
            zeVar.s0 = q78Var;
            zeVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.X0():void");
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
        ye8 ye8Var = this.S0;
        sd0 sd0Var = this.R0;
        if (i4 >= 0) {
            if (j == b6f.h(this.g2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.g1 = z5;
            qzc b2 = gj7.w1(this.g2).b2(Long.valueOf(this.f1));
            slc T2 = gj7.w1(this.g2).T2(this.f1);
            if (!b6f.h(this.g2).p() && (T2 instanceof vlc)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.j1 = z6;
            this.l1 = fj3.j(T2);
            sd0Var.p(b2);
            ye8Var.a.getImageReceiver().S(b2, sd0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (!this.w1.g(j)) {
                boolean z7 = y21.a;
            } else {
                this.f3 = true;
            }
            tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = pe2.V(O0);
            this.i1 = !V;
            if (!V && gj7.w1(this.g2).P0(-this.f1) == null) {
                xl7.b0(this.g2).I0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.i1 && !pe2.q(O0)) {
                z = true;
            } else {
                z = false;
            }
            this.j1 = z;
            this.l1 = gj7.w1(this.g2).Q1(this.f1);
            sd0Var.o(O0);
            ye8Var.a.getImageReceiver().S(O0, sd0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            deb debVar = this.w1;
            long j2 = this.f1;
            xo6 xo6Var = debVar.m;
            fgf fgfVar = (fgf) xo6Var.f(j2);
            if (fgfVar == null) {
                fgfVar = new fgf(debVar.a, j2, debVar);
                xo6Var.k(j2, fgfVar);
            }
            fgfVar.b(true);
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
        ie8 ie8Var = this.G0;
        qkb qkbVar = this.n0;
        int i5 = 8;
        af8 af8Var = this.s1;
        if (z8) {
            l0();
            if (this.F1 == null && (this.i1 || af8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                tub O02 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
                vd8 vd8Var = this.F1;
                if (af8Var.f || (!u0() && this.i1 && (pe2.q(O02) || pe2.s0(O02)))) {
                    i5 = 0;
                }
                vd8Var.setVisibility(i5);
                vd8 vd8Var2 = this.F1;
                boolean z9 = af8Var.f;
                p0(true);
                vd8Var2.a2(z9);
                vd8 vd8Var3 = this.F1;
                if (af8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                vd8Var3.h2(z4, true);
                nx3 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = af8Var.a;
                qkbVar.getClass();
                editField.setText(qkb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(O02, null);
            }
            uo uoVar = this.u0;
            x73 x73Var = this.f0;
            if (uoVar == null) {
                uo uoVar2 = new uo(false, false, false);
                this.u0 = uoVar2;
                de8 de8Var = this.h0;
                uoVar2.setCallback(de8Var);
                this.u0.u(x73Var.h(aje.A6));
                this.u0.w(nm.M(14.0f));
                this.w0 = new sn(de8Var);
            }
            de8 de8Var2 = this.t0;
            if (de8Var2 != null && this.v0 == null) {
                uo uoVar3 = new uo(false, false, false);
                this.v0 = uoVar3;
                uoVar3.setCallback(de8Var2);
                this.v0.u(x73Var.h(aje.A6));
                this.v0.w(nm.M(14.0f));
                this.x0 = new sn(de8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            ie8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z10 = af8Var.f;
            de8 de8Var3 = this.A1;
            if (z10) {
                de8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                de8Var3.setVisibility(0);
                vd8 vd8Var4 = this.F1;
                if (vd8Var4 != null) {
                    vd8Var4.setVisibility(8);
                }
            }
            vd8 vd8Var5 = this.F1;
            if (vd8Var5 != null) {
                boolean z11 = af8Var.f;
                p0(true);
                vd8Var5.a2(z11);
                vd8 vd8Var6 = this.F1;
                if (af8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                vd8Var6.h2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(qkbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (qkbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (qkbVar.S0 < ((Integer) h50.g(1, this.d1)).intValue()) {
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
            ie8Var.invalidate();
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
                if ((this.j1 && !af8Var.f) || this.k1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            lgb lgbVar = this.N1;
            if (lgbVar != null) {
                lgbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            vd8 vd8Var7 = this.F1;
            if (vd8Var7 != null) {
                if (!u0() && !n6f.C(this.f1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                vd8Var7.setVisibility(i2);
                vd8 vd8Var8 = this.F1;
                boolean z12 = af8Var.f;
                p0(true);
                vd8Var8.a2(z12);
                vd8 vd8Var9 = this.F1;
                if (af8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vd8Var9.h2(z2, true);
                nx3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = af8Var.a;
                qkbVar.getClass();
                editField2.setText(qkb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                rzc c2 = gj7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.J2(null, c2);
                } else {
                    gj7.w1(this.g2).k3(gj7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            de8 de8Var4 = this.A1;
            if (de8Var4 != null) {
                de8Var4.setVisibility(8);
            }
            ie8Var.invalidate();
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
                textView.setText(ki6.M0(2131748462, null));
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
                i = 2131744115;
            } else {
                i = 2131743943;
            }
            textView.setText(ki6.M0(i, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(ki6.M0(2131743942, null));
        }
    }

    public final void Z() {
        me8 me8Var = this.o0;
        if (me8Var.c0.w()) {
            me8Var.c0.e(false);
        }
    }

    public final void Z0() {
        nic nicVar;
        int i;
        ArrayList arrayList = this.d1;
        qkb qkbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((ceb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == qkbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(qkbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (qkbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (qkbVar.S0 < ((Integer) h50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = qkbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !qkbVar.Q0 && (nicVar = this.Y0) != null && nicVar.max_read_id > 0) {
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
            ((hkb) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        a8 a8Var = this.h3;
        if (a8Var != null && this.g3 != null && a8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(qkb.E1 - 0.2f) < 0.05f) {
                    this.h3.setSubtext(ki6.M0(2131743020, null));
                } else if (Math.abs(qkb.E1 - 0.5f) < 0.05f) {
                    this.h3.setSubtext(ki6.M0(2131743022, null));
                } else if (Math.abs(qkb.E1 - 1.0f) < 0.05f) {
                    this.h3.setSubtext(ki6.M0(2131743023, null));
                } else if (Math.abs(qkb.E1 - 1.5f) < 0.05f) {
                    this.h3.setSubtext(ki6.M0(2131743024, null));
                } else {
                    int i = (Math.abs(qkb.E1 - 2.0f) > 0.05f ? 1 : (Math.abs(qkb.E1 - 2.0f) == 0.05f ? 0 : -1));
                    a8 a8Var2 = this.h3;
                    if (i < 0) {
                        a8Var2.setSubtext(ki6.M0(2131743021, null));
                    } else {
                        a8Var2.setSubtext(ki6.a0(null, null, 2131743025, axa.a(qkb.E1).concat("x")));
                    }
                }
            }
            this.g3.u0(z, qkb.E1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.F1 != null && this.J2 && this.E0) {
            id8 id8Var = this.s3;
            nm.r(id8Var);
            wrc wrcVar = this.w1.B;
            this.F1.Q(true);
            boolean z2 = this.j1;
            af8 af8Var = this.s1;
            if ((z2 && !af8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
            } else if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(s7b.b1(ki6.a0(null, null, 2131743375, ki6.E(this.l1, ','))), z);
            } else {
                if (!af8Var.f && wrcVar != null) {
                    int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = wrcVar.active_until_date;
                    if (currentTime < i2) {
                        this.O2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = ki6.a0(null, null, 2131744341, String.format(locale, "%02d:%02d", 99, 99));
                        this.F1.setEnabled(true);
                        int i5 = ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.F1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.F1.getEditField().getMeasuredWidth() ? 0 : -1));
                        vd8 vd8Var = this.F1;
                        if (i5 >= 0) {
                            String a02 = ki6.a0(null, null, 2131744341, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            vd8Var.e = a02;
                            vd8Var.f = format;
                            vd8Var.F2(z);
                        } else {
                            vd8Var.c2(ki6.a0(null, null, 2131744342, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        nm.i3(id8Var, 1000L);
                        return;
                    }
                }
                this.O2 = false;
                this.F1.setEnabled(true);
                boolean z3 = af8Var.f;
                vd8 vd8Var2 = this.F1;
                if (z3) {
                    long starsPrice = vd8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    vd8 vd8Var3 = this.F1;
                    if (i6 > 0) {
                        vd8Var3.c2(s7b.h1(false, ki6.a0(null, null, 2131751927, ki6.E((int) starsPrice, ',')), this.F1.r7), z);
                        so2 so2Var = this.F1.r7[0];
                        if (so2Var != null) {
                            so2Var.K = 0.9f;
                            return;
                        }
                        return;
                    }
                    vd8Var3.c2(ki6.M0(2131751928, null), z);
                    return;
                }
                if (this.i1) {
                    i = 2131745812;
                } else {
                    i = 2131745817;
                }
                vd8Var2.c2(ki6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        nic x;
        wdb wdbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        qkb qkbVar = this.n0;
        if (qkbVar.Q0) {
            if (!qkbVar.V0) {
                arrayList.add(qkbVar.W0);
            }
        } else {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (wdbVar = qkbVar.R0) != null) {
                if (wdbVar instanceof qdb) {
                    arrayList3.clear();
                    ArrayList E = gj7.w1(this.g2).S1().E(this.f1);
                    String str = ((qdb) qkbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            ceb cebVar = (ceb) E.get(i2);
                            kgb kgbVar = cebVar.c;
                            if (kgbVar != null && !kgbVar.g && TextUtils.equals(kgbVar.K0, str)) {
                                arrayList3.add(cebVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    xa7 f = qkbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (qkbVar.R0 != null) {
                while (i < qkbVar.R0.i.size()) {
                    arrayList.add(((xa7) qkbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                nic nicVar = qkbVar.T0;
                if (nicVar != null && fj3.n(nicVar.peer) == this.f1) {
                    x = qkbVar.T0;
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
                vc9 vc9Var = this.V2;
                if (i > 0) {
                    nm.x1(vc9Var.getReactionsWindow().c);
                    return true;
                }
                vc9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        ge8 ge8Var = this.N0;
        if (ge8Var != null) {
            ym5 ym5Var = ge8Var.c;
            if (ym5Var != null) {
                ym5Var.f(true);
                ge8Var.c = null;
            }
            ge8Var.b = null;
            ge8Var.invalidate();
            ge8Var.b(false);
        }
        me8 me8Var = this.o0;
        if (me8Var.c0.w()) {
            me8Var.c0.e(false);
            return true;
        }
        ym5 ym5Var2 = this.j0;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
        ym5 ym5Var3 = this.k0;
        if (ym5Var3 != null) {
            ym5Var3.f(true);
        }
        zm5 zm5Var = this.A2;
        if (zm5Var != null) {
            zm5Var.a();
        }
        we8 we8Var = this.X0;
        if (we8Var != null && we8Var.a) {
            we8Var.a();
            return true;
        }
        vd8 vd8Var = this.F1;
        if (vd8Var != null && vd8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.V = ki6.M0(2131751318, null);
                zeVar.X = ki6.M0(2131751319, null);
            } else {
                zeVar.V = ki6.M0(2131751315, null);
                zeVar.X = ki6.M0(2131751316, null);
            }
            alertDialog$Builder.j(ki6.M0(2131751317, null), new gd8(this, (byte) 1));
            alertDialog$Builder.g(ki6.M0(2131751694, null), null);
            ((hkb) this.u1).h(zeVar);
            return true;
        }
        vc9 vc9Var2 = this.J1;
        if (vc9Var2 != null && vc9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        vd8 vd8Var2 = this.F1;
        if (vd8Var2 != null && vd8Var2.Z0()) {
            int i2 = this.c2;
            vd8 vd8Var3 = this.F1;
            if (i2 > 0) {
                nm.x1(vd8Var3.getEmojiView());
                return true;
            }
            vd8Var3.R0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= nm.M(20.0f)) {
            vd8 vd8Var4 = this.F1;
            if (vd8Var4 != null) {
                long j = this.f1;
                TL_stories.StoryItem storyItem = this.s1.a;
                Editable editText = vd8Var4.getEditText();
                this.n0.getClass();
                qkb.N(j, storyItem, editText);
            }
            nm.x1(this.F1);
            return true;
        } else if (me8Var.getVisibility() != 0 || me8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            me8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        q02 q02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        af8 af8Var = this.s1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem == null) {
            storyItem = af8Var.c;
        }
        boolean z5 = this.h1;
        if (z5 || this.g1) {
            if (storyItem != null) {
                dsc dscVar = storyItem.views;
                qkb qkbVar = this.n0;
                de8 de8Var = this.h0;
                if (z5) {
                    if (dscVar == null) {
                        dscVar = new dsc();
                        storyItem.views = dscVar;
                    }
                    if (dscVar.views_count <= 0) {
                        dscVar.views_count = 1;
                    }
                    uo uoVar = this.v0;
                    if (uoVar != null && (i2 = dscVar.forwards_count) > 0) {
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
                    tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    if ((!this.i1 || (!pe2.q(O0) && !pe2.s0(O0))) && storyItem.views.views_count > 0) {
                        TextView textView = this.e2;
                        if (qkbVar.R0 == null) {
                            M02 = ki6.M0(2131747692, null);
                        } else {
                            M02 = ki6.M0(2131747691, null);
                        }
                        textView.setText(M02);
                        this.e2.setTranslationX(nm.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new so2(2131231192, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) nm.p0(storyItem.views.views_count, 0));
                        this.e2.setText(spannableStringBuilder);
                    } else {
                        this.e2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = de8Var.getLayoutParams();
                    float M = nm.M(40.0f);
                    if (this.y0) {
                        f = this.u0.d + nm.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = nm.M(40.0f) + de8Var.getLayoutParams().width;
                    de8 de8Var2 = this.t0;
                    if (de8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = de8Var2.getLayoutParams();
                        float M2 = nm.M(40.0f);
                        if (this.z0) {
                            f4 = this.v0.d + nm.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += de8Var2.getLayoutParams().width;
                        de8Var2.requestLayout();
                    }
                    this.A1.requestLayout();
                    de8Var.requestLayout();
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = af8Var.a;
                    ge8 ge8Var = this.N0;
                    if (storyItem2 == null) {
                        ge8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < ge8Var.getChildCount(); i4++) {
                        if (ge8Var.getChildAt(i4) instanceof fib) {
                            ((fib) ge8Var.getChildAt(i4)).c(storyItem2.views, z);
                        }
                    }
                    return;
                }
                int i5 = 3;
                if (dscVar != null && dscVar.views_count > 0) {
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i6 < storyItem.views.recent_viewers.size()) {
                            TLObject f22 = gj7.w1(this.g2).f2(storyItem.views.recent_viewers.get(i6).longValue());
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
                        q02Var = this.f2;
                        if (i8 >= i) {
                            break;
                        }
                        q02Var.b(i8, this.g2, null);
                        i8++;
                    }
                    q02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        so2 so2Var = new so2(2131231994, 0);
                        so2Var.y = -53704;
                        so2Var.n = nm.M(0.2f);
                        spannableStringBuilder2.setSpan(so2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        so2 so2Var2 = new so2(2131231985, 0);
                        so2Var2.y = -14161823;
                        so2Var2.n = nm.M(0.2f);
                        spannableStringBuilder2.setSpan(so2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder2);
                    q02 q02Var2 = this.f2;
                    if (i7 == 0) {
                        q02Var2.setVisibility(8);
                        this.e2.setTranslationX(nm.M(16.0f));
                    } else {
                        q02Var2.setVisibility(0);
                        this.e2.setTranslationX(nm.M(10.0f) + mq1.i(i7, 1, nm.M(20.0f), nm.M(24.0f) + nm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                } else {
                    TextView textView2 = this.e2;
                    if (qkbVar.R0 == null) {
                        M0 = ki6.M0(2131747692, null);
                    } else {
                        M0 = ki6.M0(2131747691, null);
                    }
                    textView2.setText(M0);
                    this.e2.setTranslationX(nm.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                }
                de8Var.getLayoutParams().width = nm.M(40.0f);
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
            w51 w51Var = new w51(this, getContext(), this.f0);
            this.m2 = w51Var;
            w51Var.g3 = new zd8(this);
            w51Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            w51 w51Var2 = this.m2;
            w51Var2.a1 = true;
            w51Var2.v0();
            w51 w51Var3 = this.m2;
            w51Var3.b1 = new ae8(this);
            w51Var3.j0().setText(this.F1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        vd8 vd8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        de8 de8Var;
        ImageView imageView;
        me8 me8Var;
        de8 de8Var2;
        boolean z2;
        float f11;
        vc9 vc9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((hkb) this.u1).d.Z;
        if (this.p2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sn snVar = this.s2;
        snVar.f(false, f);
        int i4 = this.X1;
        if (i4 != 0 && this.Y1) {
            f2 = trh.a(this.l2 / i4, 0.0f, 1.0f);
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
            vd8 vd8Var2 = this.F1;
            if (vd8Var2 != null && !TextUtils.isEmpty(vd8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            snVar3.f(false, f14);
        }
        vd8 vd8Var3 = this.F1;
        if (vd8Var3 != null && vd8Var3.r4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        snVar4.f(false, f4);
        final vd8 vd8Var4 = this.F1;
        if (vd8Var4 != null) {
            bf8 bf8Var = vd8Var4.E9;
            f5 = 1.0f;
            int backgroundTop = vd8Var4.getBackgroundTop();
            int i5 = vd8Var4.B9;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (vd8Var4.L2 + i5) - backgroundTop;
                vd8Var4.setAnimatedTop(i6);
                bf8Var.z2 = true;
                ValueAnimator valueAnimator = bf8Var.I1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    bf8Var.I1.cancel();
                }
                View view = vd8Var4.y2;
                if (view != null && view.getVisibility() == 0) {
                    vd8Var4.y2.setTranslationY(((1.0f - vd8Var4.getTopViewEnterProgress()) * vd8Var4.y2.getLayoutParams().height) + vd8Var4.L2);
                }
                bf8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                bf8Var.I1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        vd8 vd8Var5 = vd8Var4;
                        switch (b) {
                            case 0:
                                vd8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                bf8 bf8Var2 = vd8Var5.E9;
                                bf8Var2.z2 = true;
                                bf8Var2.invalidate();
                                vd8Var5.invalidate();
                                return;
                            default:
                                vd8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                bf8Var.I1.addListener(new gx7(vd8Var4, (byte) 9));
                bf8Var.I1.setDuration(250L);
                bf8Var.I1.setInterpolator(qc2.V);
                bf8Var.I1.start();
                vd8Var4.B9 = 0;
            }
            if (vd8Var4.f4) {
                float scrollY = (vd8Var4.D9 - vd8Var4.I0.getScrollY()) + (vd8Var4.C9 - vd8Var4.I0.getMeasuredHeight());
                uy1 uy1Var = vd8Var4.I0;
                uy1Var.setOffsetY(uy1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(vd8Var4.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        vd8 vd8Var5 = vd8Var4;
                        switch (b) {
                            case 0:
                                vd8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                bf8 bf8Var2 = vd8Var5.E9;
                                bf8Var2.z2 = true;
                                bf8Var2.invalidate();
                                vd8Var5.invalidate();
                                return;
                            default:
                                vd8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = vd8Var4.A9;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                vd8Var4.A9 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(qc2.V);
                ofFloat2.start();
                vd8Var4.f4 = false;
                bf8Var.d1();
            }
            vd8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        vd8 vd8Var5 = this.F1;
        if (vd8Var5 != null && vd8Var5.Z0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.b2;
        Paint paint = this.R1;
        if (z3) {
            paint.setColor(ro2.f(this.U1, -14933463, aje.q1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.H3) * rh4.h(f19, this.V1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(ro2.p(-16777216, (int) ((f5 - this.H3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.z2;
        qkb qkbVar = this.n0;
        if (z4 || this.D3 != qkbVar.h0 || snVar.c != this.u2 || this.W1 != this.l2 || f2 != this.U1 || f15 != this.V1 || f16 != snVar2.c || z || f18 != snVar4.c || f17 != snVar3.c) {
            this.z2 = false;
            this.W1 = this.l2;
            int i7 = (snVar.c > this.u2 ? 1 : (snVar.c == this.u2 ? 0 : -1));
            ie8 ie8Var = this.G0;
            if (i7 != 0) {
                ie8Var.invalidate();
            }
            if (f15 != 0.0f) {
                ie8Var.setLayerType(2, null);
            } else {
                ie8Var.setLayerType(0, null);
            }
            this.u2 = snVar.c;
            this.V1 = f15;
            this.U1 = f2;
            this.D3 = qkbVar.h0;
            float height = this.l2 - (getHeight() - ie8Var.getBottom());
            if (this.F1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = vd8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.S1 - (getHeight() - ie8Var.getBottom());
            vd8 vd8Var6 = this.F1;
            if (vd8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = vd8Var6.getHeightWithTopView();
                if (this.Z1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            vd8 vd8Var7 = this.F1;
            if (vd8Var7 != null) {
                if (this.H1 != null) {
                    ImageView suggestButton = vd8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.H1.q(1.0f, -(nm.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.H1.setTranslationY(-((getHeight() - this.F1.getY()) + nm.M(6.0f)));
                }
                nx3 editField = this.F1.getEditField();
                fga senderSelectView = this.F1.getSenderSelectView();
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
            qd8 qd8Var = this.p0;
            ov ovVar = qd8Var.c;
            qd8Var.O = M2;
            if (Math.abs(qd8Var.P - max4) > 0.1f) {
                qd8Var.P = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                ovVar.setPadding(nm.M(8.0f), Math.max(0, ((int) max4) - ovVar.getTop()) + nm.M(7.5f), nm.M(8.0f), nm.M(7.5f));
                if (!ovVar.canScrollVertically(1)) {
                    qd8Var.d.g1(0, nm.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            qd8Var.setTranslationY(-qd8Var.O);
            qd8Var.invalidate();
            tg6 tg6Var = qkbVar.H0;
            if (tg6Var != null) {
                tg6Var.setKeyboardOffset(max);
            }
            vc9 vc9Var2 = this.J1;
            af8 af8Var = this.s1;
            if (vc9Var2 != null) {
                if (this.U1 > 0.0f && (af8Var == null || !af8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                vc9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                de8Var = this.t0;
                imageView = this.r0;
                me8Var = this.o0;
                de8Var2 = this.h0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.A1 && childAt.getTag(2131296593) == null && childAt != me8Var.c0.m(getContext())) {
                    vd8 vd8Var8 = this.F1;
                    if (vd8Var8 != null && childAt == vd8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.F1.getEmojiView().getMeasuredHeight() - this.l2);
                    } else if (childAt instanceof zm5) {
                        zm5 zm5Var = (zm5) childAt;
                        View view2 = zm5Var.c;
                        if (view2 != null) {
                            zm5Var.d(view2);
                        }
                    } else if (childAt != this.n2 && childAt != ie8Var && childAt != imageView && childAt != this.s0 && childAt != de8Var && childAt != this.A2 && childAt != this.H1 && childAt != de8Var2 && ((vc9Var = this.V2) == null || vc9Var.getReactionsWindow() == null || childAt != this.V2.getReactionsWindow().c)) {
                        float f20 = this.U1;
                        f20 = (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.o2) * f21) - (nm.M(7.0f) * f20)) - this.l2) - (nm.M(f10) * f21)) - (nm.M(20.0f) * qkbVar.h0);
                        if (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) {
                            M3 += this.l2;
                        }
                        if (this.b2) {
                            f12 = (1.0f - this.V1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.F2) {
                            M3 = qkbVar.h0 * (-nm.M(20.0f));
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
                            vd8 vd8Var9 = this.F1;
                            if (vd8Var9 == null || childAt != vd8Var9.G2) {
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
            de8Var2.setAlpha((1.0f - this.H3) * f26);
            if (de8Var != null) {
                de8Var.setAlpha((1.0f - this.H3) * f26);
            }
            for (int i9 = 0; i9 < ie8Var.getChildCount(); i9++) {
                View childAt2 = ie8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.q0) {
                    ye8 ye8Var = this.S0;
                    a6 a6Var = this.c0;
                    if (childAt2 != ye8Var && childAt2 != this.a0 && childAt2 != this.b0 && childAt2 != a6Var && childAt2 != this.A1 && childAt2 != me8Var && childAt2 != this.g0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == a6Var) {
                            f11 = this.I2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.H3;
                        if (childAt2 == me8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.F1 != null) {
                float M4 = nm.M(40.0f);
                if (!af8Var.f) {
                    if (this.w2) {
                        M4 += nm.M(46.0f);
                    }
                    if (this.x2 && this.h1) {
                        M4 += nm.M(46.0f);
                    }
                    if (de8Var2.getVisibility() == 0) {
                        M4 = (M4 - nm.M(40.0f)) + de8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = nm.M(46.0f);
                    M4 = nm.M(46.0f);
                    kq7 kq7Var = this.E1;
                    if (kq7Var != null && kq7Var.getVisibility() == 0) {
                        M4 += nm.M(46.0f);
                    }
                    f25 = M5;
                }
                vd8 vd8Var10 = this.F1;
                float f28 = -nm.M(10.0f);
                float f29 = -(nm.M(10.0f) + M4 + f25);
                float f30 = this.U1;
                if ((this.w2 || this.i1) && !af8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vd8Var10.Y1(f28, f29, f30, z2);
                if (this.F1.getEmojiView() != null) {
                    this.F1.getEmojiView().setAlpha(this.U1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        sg6 sg6Var;
        boolean z;
        int i3 = yv7.E5;
        long j = 0;
        qkb qkbVar = this.n0;
        boolean z2 = false;
        if (i != i3 && (i != yv7.G5 || qkbVar.R0 != objArr[0])) {
            if (i == yv7.s3) {
                W0(false);
                return;
            } else if (i == yv7.r4) {
                this.o0.e0.invalidate();
                return;
            } else if (i == yv7.M5) {
                b0(true);
                return;
            } else if (i == yv7.e3) {
                iz n = gj7.w1(this.g2).S1().n();
                if (n != null && n.a(this.g2, 1) && this.u1 != null) {
                    hw0 hw0Var = new hw0(this, (byte) 9);
                    Context X = nm.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    ((hkb) this.u1).h(new gb6(n.b(), this.g2, null, X, hw0Var));
                    return;
                }
                return;
            } else if (i == yv7.o3) {
                slc T2 = gj7.w1(this.g2).T2(this.f1);
                if (this.f1 >= 0 && !b6f.h(this.g2).p() && (T2 instanceof vlc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.j1 != z || this.l1 != fj3.j(T2)) {
                    this.j1 = z;
                    this.l1 = fj3.j(T2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == yv7.V) {
                Object obj = objArr[0];
                if ((obj instanceof vub) && this.f1 == (-((vub) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == yv7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (qkbVar != null && (sg6Var = qkbVar.E0) != null && sg6Var.j() == longValue) {
                    W0(false);
                    vd8 vd8Var = this.F1;
                    if (vd8Var != null) {
                        vd8Var.Q(true);
                        this.F1.O2(true);
                        b0(true);
                    }
                    qd8 qd8Var = this.p0;
                    if (qd8Var != null) {
                        sg6 sg6Var2 = qd8Var.T;
                        if (sg6Var2 != null) {
                            j = sg6Var2.m();
                        }
                        if (qd8Var.L != j) {
                            qd8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == yv7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        xe8 xe8Var = this.u1;
        if (xe8Var == null || !((hkb) xe8Var).d.K0) {
            if (this.o1) {
                b1();
                if (this.e1 == 0) {
                    if (!this.i2) {
                        this.i2 = true;
                        ((hkb) this.u1).j();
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
            nic nicVar = qkbVar.T0;
            if (nicVar != null) {
                this.w1.U(nicVar, true);
            } else {
                long j2 = this.f1;
                if (j2 != 0) {
                    deb debVar = this.w1;
                    nic x = debVar.x(j2);
                    if (x == null) {
                        x = debVar.y(j2);
                        z2 = true;
                    }
                    debVar.U(x, z2);
                }
            }
            a8 a8Var = this.W0;
            if (a8Var != null) {
                ViewPropertyAnimator animate = a8Var.animate();
                if (this.w1.L(this.f1) && this.s1.e && !fna.b()) {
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
        de8 de8Var = this.h0;
        if (z) {
            float measuredWidth = (de8Var.getMeasuredWidth() / 2.0f) + de8Var.getX() + linearLayout.getX();
            float measuredHeight = (de8Var.getMeasuredHeight() / 2.0f) + de8Var.getY() + linearLayout.getY();
            int M = nm.M(24.0f);
            float f = M / 2.0f;
            float V1 = nm.V1(this.a3, measuredWidth - f, h63.g.getInterpolation(this.Z2));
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
            float measuredWidth2 = (de8Var.getMeasuredWidth() / 2.0f) + de8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (de8Var.getMeasuredHeight() / 2.0f) + de8Var.getY() + linearLayout.getY();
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
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            sx1 sx1Var2 = vd8Var.q2;
            sx1 sx1Var3 = vd8Var.r2;
            if (vd8Var.getAlpha() != 0.0f && (sx1Var = vd8Var.i1) != null && sx1Var.getParent() != null && vd8Var.i1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(vd8Var.i1.getX() + sx1Var2.getX() + sx1Var3.getX() + vd8Var.getX(), vd8Var.i1.getY() + sx1Var2.getY() + sx1Var3.getY() + vd8Var.getY());
                if (vd8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, vd8Var.getMeasuredWidth(), vd8Var.getMeasuredHeight(), (int) (vd8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                vd8Var.i1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vc9 vc9Var;
        vc9 vc9Var2;
        d75 d75Var;
        float M;
        float f;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        vd8 vd8Var = this.F1;
        Paint paint = this.R1;
        de8 de8Var = this.h0;
        ze8 ze8Var = this.b1;
        if (view == vd8Var) {
            float f2 = this.U1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            af8 af8Var = this.s1;
            if (i > 0 && !af8Var.f) {
                ze8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ze8Var.l);
            }
            RectF rectF = ze8Var.h;
            RectF rectF2 = ze8Var.i;
            RectF rectF3 = ze8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + nm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = nm.M(40.0f);
            if (!af8Var.f) {
                if (this.w2) {
                    M2 += nm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += nm.M(46.0f);
                }
                if (de8Var != null && de8Var.getVisibility() == 0) {
                    M2 = (M2 - nm.M(40.0f)) + de8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = nm.M(46.0f);
                M2 = nm.M(46.0f);
                kq7 kq7Var = this.E1;
                if (kq7Var != null && kq7Var.getVisibility() == 0) {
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
            this.F1.getEditField().setTranslationY(rh4.z(1.0f, this.U1, -nm.M(2.0f), f));
            float M3 = nm.M(50.0f) / 2.0f;
            nm.Z1(this.U1, rectF2, ze8Var.h, rectF3);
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
        } else if (vd8Var != null && vd8Var.a1(view)) {
            float M4 = nm.M(30.0f);
            RectF rectF4 = ze8Var.k;
            RectF rectF5 = ze8Var.k;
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
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-vc9Var.getMeasuredHeight())) - nm.M(18.0f));
            } else {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (de8Var.getY() + (-(vc9Var2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - nm.M(18.0f));
                } else {
                    ie8 ie8Var = this.G0;
                    if (view == ie8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (d75Var = this.k3) != null && !d75Var.r) {
                        RecordingCanvas i2 = d75Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i2.drawColor(ro2.f(0.2f, -16777216, -1));
                        i2.translate(ie8Var.getX(), ie8Var.getY());
                        view.draw(i2);
                        d75Var.j();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 == null && getContext() != null) {
            yo2 yo2Var = new yo2(getContext(), this.l3);
            this.B1 = yo2Var;
            yo2Var.setOnClickListener(new jd8(this, (byte) 5));
            addView(this.B1, nqh.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        x73 x73Var = this.f0;
        vd8 vd8Var = new vd8(this, nm.X(getContext()), this, new gw0(x73Var, (byte) 4));
        this.F1 = vd8Var;
        nx3 editField = vd8Var.getEditField();
        editField.getClass();
        ex3 ex3Var = new ex3(editField, (byte) 0);
        editField.x0 = ex3Var;
        ex3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        ex3 ex3Var2 = new ex3(editField, (byte) 1);
        editField.y0 = ex3Var2;
        ex3Var2.b = 5;
        ex3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new wd8(this));
        setDelegate(this.F1);
        vd8 vd8Var2 = this.F1;
        vd8Var2.l6 = false;
        vd8Var2.m6 = true;
        if (this.s1.f) {
            vd8Var2.M1(false, false, false);
        } else {
            vd8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        vd8 vd8Var3 = this.F1;
        vd8Var3.n6 = true;
        addView(vd8Var3, nqh.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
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
        z02 z02Var = new z02(getContext(), x73Var, this.l3, this.j3);
        this.G1 = z02Var;
        z02Var.setOnClickListener(new gd8(this, (byte) 2));
        addView(this.G1, nqh.e(57, 300, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        lgb lgbVar = new lgb(getContext(), this.f0);
        this.N1 = lgbVar;
        lgbVar.setOnClickListener(new jd8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, nqh.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ie8 ie8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(ie8Var.getWidth(), ie8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public deb getStoriesController() {
        return gj7.w1(this.g2).S1();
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
            kq7 kq7Var = new kq7(getContext(), this.l3);
            this.E1 = kq7Var;
            kq7Var.setOnClickListener(new jd8(this, (byte) 9));
            kq7 kq7Var2 = this.E1;
            sg6 sg6Var = sg6.Q;
            boolean z2 = true;
            if (sg6Var != null && sg6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            kq7Var2.b(z, false);
            kq7 kq7Var3 = this.E1;
            sg6 sg6Var2 = sg6.Q;
            if (sg6Var2 != null && !sg6Var2.J) {
                z2 = false;
            }
            kq7Var3.a(z2, false);
            addView(this.E1, nqh.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.D1 == null && getContext() != null) {
            this.C1 = new v38(getContext(), this.g2);
            w38 w38Var = new w38(getContext(), this.C1, this.l3);
            this.D1 = w38Var;
            w38Var.setOnClickListener(new jd8(this, (byte) 10));
            this.D1.setOnLongClickListener(new ld8(this, (byte) 1));
            addView(this.D1, nqh.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.C1, nqh.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
            i = 2131744115;
        } else {
            i = 2131743943;
        }
        textView2.setText(ki6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.M1 = textView3;
        textView3.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView4 = this.M1;
        int M = nm.M(40.0f);
        textView4.setBackground(aje.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        cxh.a(this.M1);
        this.M1.setText(ki6.M0(2131743942, null));
        this.M1.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
        this.K1.addView(imageView, nqh.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, nqh.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, nqh.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, nqh.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        l77 l77Var = new l77(getContext(), (byte) 3);
        this.F2 = l77Var;
        l77Var.setTextSize(1, 14.0f);
        this.F2.setTextColor(ro2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(ki6.M0(2131743941, null));
        addView(this.F2, nqh.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        de8 de8Var = new de8(this, getContext(), (byte) 0);
        this.A1 = de8Var;
        de8Var.setClickable(true);
        addView(this.A1, nqh.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        t91 t91Var = new t91(this, getContext());
        this.j2 = t91Var;
        t91Var.setOnClickListener(new jd8(this, (byte) 8));
        this.A1.addView(this.j2, nqh.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        q02 q02Var = new q02((byte) 1, getContext(), false);
        this.f2 = q02Var;
        q02Var.setAvatarsTextSize(nm.M(18.0f));
        this.A1.addView(this.f2, nqh.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, nqh.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        t91 t91Var2 = this.j2;
        int M = nm.M(15.0f);
        int p = ro2.p(-1, 120);
        t91Var2.setBackground(aje.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(aje.L(ro2.p(-1, 120), -nm.M(2.0f), -nm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.s1.f) {
            boolean p = b6f.h(this.g2).p();
            x73 x73Var = this.f0;
            if (p) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, ki6.M0(2131744340, null), false, x73Var).setOnClickListener(new jd8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232184);
            drawable.setColorFilter(new PorterDuffColorFilter(ro2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            rd8 rd8Var = new rd8(getContext().getDrawable(2131232396), drawable, (byte) 0);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, ki6.M0(2131744340, null), false, x73Var);
            c.setOnClickListener(new jd8(this, (byte) 13));
            c.setIcon(rd8Var);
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
        textView.setText(ki6.M0(2131743903, null));
        int i = aje.A6;
        x73 x73Var = this.f0;
        cke.X(textView, i, x73Var);
        TextView textView2 = new TextView(getContext());
        cxh.a(textView2);
        textView2.setText(ki6.M0(2131754183, null));
        int i2 = aje.Bi;
        cke.X(textView2, i2, x73Var);
        textView2.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 15.0f);
        int M = nm.M(8.0f);
        int i3 = aje.xi;
        int u0 = aje.u0(i3, x73Var);
        int p = ro2.p(aje.u0(i2, x73Var), 30);
        wu9 h0 = aje.h0(M, M, M, M, u0, p, p);
        yje M2 = cke.M(i3);
        yje g = cke.g(i2, 30);
        textView2.setBackground(h0);
        cke.j(textView2, h0, M2, g, x73Var);
        textView2.setOnClickListener(new jd8(this, (byte) 6));
        linearLayout.addView(textView, nqh.o(-1, -2));
        linearLayout.addView(textView2, nqh.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, nqh.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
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
        String M0 = ki6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        if (u0()) {
            i2 = 2131751488;
        } else {
            i2 = 2131751411;
        }
        zeVar.X = ki6.M0(i2, null);
        alertDialog$Builder.j(ki6.M0(2131751521, null), new gd8(this, (byte) 0));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new q78((byte) 7));
        ((hkb) this.u1).h(zeVar);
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
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            vd8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((ec9) arrayList.get(i)).b(true);
                i++;
            } else {
                yv7.f(this.g2).b(this, yv7.V);
                yv7.f(this.g2).b(this, yv7.H2);
                yv7.f(this.g2).b(this, yv7.E5);
                yv7.f(this.g2).b(this, yv7.s3);
                yv7.f(this.g2).b(this, yv7.G5);
                yv7.f(this.g2).b(this, yv7.M5);
                yv7.f(this.g2).b(this, yv7.e3);
                yv7.f(this.g2).b(this, yv7.o3);
                yv7.f(this.g2).b(this, yv7.E);
                yv7.e().b(this, yv7.r4);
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
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            vd8Var.o1();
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
                ((ec9) arrayList.get(i)).b(false);
                i++;
            } else {
                yv7.f(this.g2).n(this, yv7.V);
                yv7.f(this.g2).n(this, yv7.H2);
                yv7.f(this.g2).n(this, yv7.E5);
                yv7.f(this.g2).n(this, yv7.s3);
                yv7.f(this.g2).n(this, yv7.G5);
                yv7.f(this.g2).n(this, yv7.M5);
                yv7.f(this.g2).n(this, yv7.e3);
                yv7.f(this.g2).n(this, yv7.o3);
                yv7.f(this.g2).n(this, yv7.E);
                yv7.e().n(this, yv7.r4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U1 = -1.0f;
        this.z2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        sg6 sg6Var;
        cic l;
        long e = b6f.h(this.g2).e();
        int i = (this.f1 > 0L ? 1 : (this.f1 == 0L ? 0 : -1));
        qkb qkbVar = this.n0;
        if (i < 0) {
            sg6 sg6Var2 = qkbVar.E0;
            if (sg6Var2 != null && z) {
                cic l2 = sg6Var2.l();
                tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
                if (qkbVar.E0.o() || pe2.w(14, O0)) {
                    if (l2 == null || this.f1 == fj3.n(l2) || fj3.n(l2) == b6f.h(this.g2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (qkbVar != null && (sg6Var = qkbVar.E0) != null && sg6Var.o()) {
            if (!z || (l = qkbVar.E0.l()) == null || this.f1 == fj3.n(l) || fj3.n(l) == e || this.f1 == e) {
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
        ie8 ie8Var = this.G0;
        canvas.scale(i / ie8Var.getMeasuredWidth(), i2 / ie8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(aib aibVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        xe8 xe8Var = this.u1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        cib cibVar = new cib(context, i, this.f0);
        cibVar.N0(aibVar);
        ms1 ms1Var = cibVar.k1;
        if (ms1Var != null) {
            for (View view : ms1Var.getViewPages()) {
                if (view instanceof xhb) {
                    ((xhb) view).f(false);
                }
            }
        }
        cibVar.H0(true);
        cibVar.M1 = new ed8(this, storyItem, (byte) 2);
        ((hkb) xe8Var).h(cibVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.g2 = i;
        this.w1 = gj7.w1(i).j0;
        this.O0.b = i;
        vc9 vc9Var = this.J1;
        if (vc9Var != null) {
            vc9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        vc9 vc9Var2 = this.V2;
        if (vc9Var2 != null) {
            vc9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(xe8 xe8Var) {
        this.u1 = xe8Var;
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
                bv6 bv6Var = this.z3;
                if (z) {
                    nm.r(bv6Var);
                    nm.i3(bv6Var, 250L);
                    return;
                }
                nm.r(bv6Var);
                qkb qkbVar = ((hkb) this.u1).d;
                qkbVar.o1 = true;
                qkbVar.U();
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
        ie8 ie8Var = this.G0;
        float x2 = view.getX() + ie8Var.getX() + x;
        float y = view.getY() + ie8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        wdb wdbVar;
        qkb qkbVar = this.n0;
        if (qkbVar != null && (wdbVar = qkbVar.R0) != null && wdbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        qzc b2;
        if (u0() && (b2 = gj7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-nm.M(8.0f)) * this.H3;
        ye8 ye8Var = this.S0;
        ye8Var.setTranslationY(f2);
        ye8Var.setAlpha(1.0f - this.H3);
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
        de8 de8Var = this.A1;
        if (de8Var != null) {
            de8Var.setTranslationY(nm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        dib dibVar = this.g0;
        if (dibVar != null) {
            dibVar.setTranslationY((-nm.M(8.0f)) * this.H3);
            dibVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        xe8 xe8Var = this.u1;
        if (xe8Var == null) {
            f = 0.0f;
        } else {
            f = ((hkb) xe8Var).d.Z;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        de8 de8Var2 = this.h0;
        if (de8Var2 != null) {
            de8Var2.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        de8 de8Var3 = this.t0;
        if (de8Var3 != null) {
            de8Var3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            vd8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(id9 id9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        af8 af8Var = this.s1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && id9Var == null) {
            V();
            this.w1.i0(this.f1, af8Var.a, null);
        } else if (id9Var == null) {
            dqb dqbVar = (dqb) sy6.e0(this.g2).r.get("❤");
            if (dqbVar != null) {
                this.T2 = false;
                TLRPC.Document document = dqbVar.around_animation;
                String a = ed9.a();
                yt5 b = yt5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.b0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, af8Var.a, id9.b(dqbVar));
            }
        } else {
            V();
            this.w1.i0(this.f1, af8Var.a, id9Var);
        }
        TL_stories.StoryItem storyItem2 = af8Var.a;
        de8 de8Var = this.h0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.i0.setReaction(id9.e(reaction));
            de8Var.setContentDescription(ki6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.i0.setReaction(null);
            de8Var.setContentDescription(ki6.M0(2131754846, null));
            z2 = false;
        }
        if (this.h1 && z) {
            TL_stories.StoryItem storyItem3 = af8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new dsc();
            }
            dsc dscVar = af8Var.a.views;
            int i2 = dscVar.reactions_count;
            if (z2) {
                i = 1;
            } else {
                i = -1;
            }
            int i3 = i2 + i;
            dscVar.reactions_count = i3;
            if (i3 < 0) {
                dscVar.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = af8Var.a;
        ld9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        sg6 sg6Var;
        boolean z;
        if (this.r3 == null) {
            qkb qkbVar = this.n0;
            if (qkbVar != null && (sg6Var = qkbVar.E0) != null) {
                a1c a1cVar = sg6Var.s;
                if (a1cVar == null) {
                    z = false;
                } else {
                    z = !a1cVar.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            o6d P1 = gj7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            vd8 vd8Var = this.F1;
            if (vd8Var != null && P1 != null) {
                vd8Var.O2(true);
            }
        }
    }
}
