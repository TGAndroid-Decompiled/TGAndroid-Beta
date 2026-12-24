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
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class jn8 extends i6b implements f38 {
    public static final int I3 = 0;
    public long A0;
    public lm8 A1;
    public xs5 A2;
    public final io A3;
    public long B0;
    public vr2 B1;
    public final cv8 B2;
    public final io B3;
    public boolean C0;
    public sb8 C1;
    public boolean C2;
    public final io C3;
    public boolean D0;
    public tb8 D1;
    public jm8 D2;
    public float D3;
    public boolean E0;
    public sx7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public dm8 F1;
    public ac F2;
    public boolean F3;
    public final qm8 G0;
    public b32 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public ws5 H1;
    public fm8 H2;
    public float H3;
    public final in I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public bm9 J1;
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
    public final om8 N0;
    public csb N1;
    public boolean N2;
    public final y24 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public tla P0;
    public final io0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final io0 Q1;
    public tn Q2;
    public final le0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final gn8 S0;
    public int S1;
    public rn S2;
    public final dsb T0;
    public ValueAnimator T1;
    public boolean T2;
    public u8g U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public bm9 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public en8 X0;
    public int X1;
    public float X2;
    public TL_stories.PeerStories Y0;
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
    public final hn8 b1;
    public boolean b2;
    public int b3;
    public final b6 c0;
    public final p4a c1;
    public int c2;
    public int c3;
    public final yj9 d0;
    public ArrayList d1;
    public final int d2;
    public rl8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final cb3 f0;
    public long f1;
    public s22 f2;
    public boolean f3;
    public final xtb g0;
    public boolean g1;
    public int g2;
    public bb7 g3;
    public final lm8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public ypb i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public ws5 j0;
    public boolean j1;
    public eb1 j2;
    public final ko0 j3;
    public ws5 k0;
    public boolean k1;
    public boolean k2;
    public final lb5 k3;
    public ws5 l0;
    public long l1;
    public float l2;
    public final bo0 l3;
    public int m0;
    public final float m1;
    public f71 m2;
    public TL_stories.TL_premium_boostsStatus m3;
    public final lwb n0;
    public int n1;
    public s n2;
    public ak1 n3;
    public final um8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final yl8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final u50 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final rp r2;
    public TLRPC.TL_channels_sendAsPeers r3;
    public final LinearLayout s0;
    public final in8 s1;
    public final io s2;
    public final rl8 s3;
    public final lm8 t0;
    public final fr t1;
    public final io t2;
    public int t3;
    public jp u0;
    public fn8 u1;
    public float u2;
    public final rl8 u3;
    public jp v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public io w0;
    public upb w1;
    public boolean w2;
    public final ArrayList w3;
    public io x0;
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
    public final kk7 z3;

    public jn8(Context context, final lwb lwbVar, hn8 hn8Var, cb3 cb3Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        in8 in8Var = new in8(this);
        this.s1 = in8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new io(this);
        this.t2 = new io(this);
        cv8 cv8Var = new cv8();
        this.B2 = cv8Var;
        this.I2 = 1.0f;
        this.s3 = new rl8(this, (byte) 0);
        this.u3 = new rl8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new kk7(this, (byte) 7);
        this.A3 = new io(this);
        this.B3 = new io(this);
        this.C3 = new io(this);
        this.E3 = new Path();
        cv8Var.E = new oo4(this, (byte) 24);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.q2 = obj;
        this.r2 = new rp((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        in inVar = new in(this, (byte) 4);
        this.I0 = inVar;
        inVar.E0 = false;
        inVar.C1 = true;
        inVar.y = true;
        inVar.R(0);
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
        inVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new le0((h8c) null);
        this.n0 = lwbVar;
        this.b1 = hn8Var;
        this.t1 = hn8Var.g;
        this.w1 = pq7.v1(hwc.w0).R1();
        hn8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = cb3Var;
        setClipChildren(false);
        om8 om8Var = new om8(this, context, this.G0, cb3Var, lwbVar);
        this.N0 = om8Var;
        bo0 bo0Var = new bo0(0.8f, l8c.De, cb3Var);
        this.l3 = bo0Var;
        hb5 hb5Var = new hb5();
        hb5Var.a(or2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && yxa.e()) {
            lb5 lb5Var = new lb5(hb5Var);
            this.k3 = lb5Var;
            lb5Var.m(cn.M(8.0f));
            hb5Var = lb5Var;
        } else {
            this.k3 = null;
        }
        c6d c6dVar = new c6d(this);
        ko0 ko0Var = new ko0(hb5Var, hb5Var, hb5Var);
        ko0Var.h = c6dVar;
        ko0Var.i = this;
        this.j3 = ko0Var;
        this.P1 = ko0Var.c(this, bo0Var, false);
        io0 c = ko0Var.c(this, bo0Var, false);
        this.Q1 = c;
        c.v(cn.M(32.0f));
        qm8 qm8Var = new qm8(this, context, hn8Var, lwbVar);
        this.G0 = qm8Var;
        qm8Var.setClipChildren(false);
        this.O0 = new y24(this.g2, qm8Var);
        qm8Var.addView(om8Var, mgf.c(-1.0f, -1));
        um8 um8Var = new um8(this, getContext(), lwbVar.H, lwbVar, cb3Var);
        this.o0 = um8Var;
        um8Var.e0.setOnClickListener(new sl8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(hn8Var.m);
        int M = cn.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new sl8(this, (byte) 2));
        imageView.setContentDescription(xo6.M0(2131745012, null));
        anf.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(hn8Var.n);
        imageView2.setPadding(M, M, M, M);
        lm8 lm8Var = new lm8(this, getContext(), (byte) 1);
        this.t0 = lm8Var;
        jp jpVar = this.v0;
        if (jpVar != null) {
            jpVar.setCallback(lm8Var);
        }
        lm8Var.setWillNotDraw(false);
        lm8Var.setOnClickListener(new sl8(this, (byte) 3));
        lm8 lm8Var2 = new lm8(this, getContext(), (byte) 2);
        this.h0 = lm8Var2;
        jp jpVar2 = this.u0;
        if (jpVar2 != null) {
            jpVar2.setCallback(lm8Var2);
        }
        lm8Var2.setWillNotDraw(false);
        lm8Var2.setOnClickListener(new sl8(this, (byte) 4));
        lm8Var2.setOnLongClickListener(new u0(this, lwbVar, (byte) 6));
        ypb ypbVar = new ypb(context, hn8Var);
        this.i0 = ypbVar;
        ypbVar.setPadding(M, M, M, M);
        lm8Var2.addView(this.i0, mgf.e(40, 40, 3));
        lm8Var.addView(imageView2, mgf.e(40, 40, 3));
        anf.b(lm8Var2, 0.3f, 5.0f);
        anf.b(lm8Var, 0.3f, 5.0f);
        inVar.C1 = true;
        inVar.o0(qm8Var);
        p4a p4aVar = new p4a(10);
        this.c1 = p4aVar;
        qm8Var.setOutlineProvider(p4aVar);
        qm8Var.setClipToOutline(true);
        addView(qm8Var);
        gn8 gn8Var = new gn8(context, in8Var);
        this.S0 = gn8Var;
        gn8Var.setOnClickListener(new View.OnClickListener(this) {
            public final jn8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                lwb lwbVar2 = lwbVar;
                jn8 jn8Var = this.b;
                switch (b) {
                    case 0:
                        if (jn8Var.s1.h()) {
                            lwbVar2.T();
                            if (!lwb.G1) {
                                pq7.f1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = jn8Var.c0;
                            if (!lwb.G1) {
                                i = 2131747945;
                            } else {
                                i = 2131743295;
                            }
                            b6Var.setContentDescription(xo6.M0(i, null));
                            return;
                        }
                        jn8Var.R0(true);
                        return;
                    default:
                        long j = hwc.h(jn8Var.g2).n;
                        long j2 = jn8Var.f1;
                        if (j == j2) {
                            Bundle i2 = dg9.i(1, "type");
                            i2.putLong("dialog_id", jn8Var.f1);
                            lwbVar2.L(new f07(i2, null));
                            return;
                        } else if (j2 > 0) {
                            lwbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            lwbVar2.L(yx1.na(j2));
                            return;
                        }
                }
            }
        });
        qm8Var.addView(gn8Var, mgf.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, mgf.r(40, 40, 5));
        linearLayout.addView(lm8Var, mgf.r(40, 40, 5));
        linearLayout.addView(lm8Var2, mgf.r(40, 40, 5));
        addView(linearLayout, mgf.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(hn8Var.q);
        imageView3.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        imageView3.setBackground(l8c.d0(-1, 1, -1));
        imageView3.setContentDescription(xo6.M0(2131754834, null));
        qm8Var.addView(imageView3, mgf.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(hn8Var.r);
        imageView4.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        imageView4.setBackground(l8c.d0(-1, 1, -1));
        imageView4.setContentDescription(xo6.M0(2131754803, null));
        qm8Var.addView(imageView4, mgf.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new jx6(lwbVar, (byte) 14));
        imageView3.setOnClickListener(new ij(this, cb3Var, lwbVar, context, hn8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.c0 = b6Var;
        qm8Var.addView(b6Var, mgf.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.d0 = imageView5;
        imageView5.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.e0 = imageView6;
        imageView6.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        imageView6.setImageDrawable(hn8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        xtb xtbVar = new xtb(context);
        this.g0 = xtbVar;
        xtbVar.setOnClickListener(new sl8(this, (byte) 0));
        qm8Var.addView(xtbVar, mgf.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final jn8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                lwb lwbVar2 = lwbVar;
                jn8 jn8Var = this.b;
                switch (b) {
                    case 0:
                        if (jn8Var.s1.h()) {
                            lwbVar2.T();
                            if (!lwb.G1) {
                                pq7.f1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = jn8Var.c0;
                            if (!lwb.G1) {
                                i = 2131747945;
                            } else {
                                i = 2131743295;
                            }
                            b6Var2.setContentDescription(xo6.M0(i, null));
                            return;
                        }
                        jn8Var.R0(true);
                        return;
                    default:
                        long j = hwc.h(jn8Var.g2).n;
                        long j2 = jn8Var.f1;
                        if (j == j2) {
                            Bundle i2 = dg9.i(1, "type");
                            i2.putLong("dialog_id", jn8Var.f1);
                            lwbVar2.L(new f07(i2, null));
                            return;
                        } else if (j2 > 0) {
                            lwbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            lwbVar2.L(yx1.na(j2));
                            return;
                        }
                }
            }
        });
        this.T0 = new dsb(this, hn8Var);
        qm8Var.addView(um8Var, mgf.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        yl8 yl8Var = new yl8(this, context, lwbVar, lwbVar.w, view, frameLayout, lwbVar);
        this.p0 = yl8Var;
        qm8Var.addView(view, mgf.e(-1, 200, 87));
        qm8Var.addView(yl8Var, mgf.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        qm8Var.addView(frameLayout, mgf.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = cn.M(20.0f);
        int p = or2.p(-1, 100);
        b6Var.setBackground(l8c.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = cn.M(20.0f);
        int p2 = or2.p(-1, 100);
        imageView3.setBackground(l8c.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = cn.M(20.0f);
        int p3 = or2.p(-1, 100);
        imageView4.setBackground(l8c.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = cn.M(20.0f);
        int p4 = or2.p(-1, 100);
        imageView.setBackground(l8c.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = cn.M(20.0f);
        int p5 = or2.p(-1, 100);
        lm8Var2.setBackground(l8c.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = cn.M(20.0f);
        int p6 = or2.p(-1, 100);
        lm8Var.setBackground(l8c.h0(M7, M7, M7, M7, 0, p6, p6));
        v6c v6cVar = um8Var.c0;
        View m = v6cVar.m(context);
        cn.F2(m);
        addView(m);
        v6cVar.D = new su1(this, (byte) 2);
        v6cVar.Q(this);
    }

    public static void K0(tpb tpbVar, ImageReceiver imageReceiver, String str) {
        if (tpbVar.s) {
            imageReceiver.X(null, null, xz5.g(tpbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Y(xz5.g(tpbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.g2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.s2.c;
        tma tmaVar = this.n0.x;
        if (tmaVar == null) {
            f = 0.0f;
        } else {
            f = tmaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        lwb lwbVar;
        if (!this.s1.f || (lwbVar = this.n0) == null || lwbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return lwbVar.E0.m();
    }

    public final boolean A0() {
        dm8 dm8Var = this.F1;
        if (dm8Var == null) {
            return false;
        }
        boolean z = dm8Var.r3;
        if (z) {
            dm8Var.n2();
        }
        cn.h3(new rl8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        xl8 xl8Var;
        i01 i01Var;
        int i;
        long j2;
        pq7.f1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = hwc.h(this.g2).e();
        TLRPC.Peer l = this.n0.E0.l();
        if (l != null) {
            e = km3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = km3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.o3;
        xl8 xl8Var2 = new xl8(this, (byte) 0);
        cb3 cb3Var = new cb3();
        i01 i01Var2 = new i01(1, (h8c) cb3Var, context, false);
        i01Var2.E();
        i01Var2.x0 = false;
        LinearLayout j4 = dg9.j(context, 1);
        i01Var2.Q = j4;
        int[] iArr = pq7.v1(i2).Z3;
        CharSequence k0 = fi7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j3;
            xl8Var = xl8Var2;
            i01Var = i01Var2;
            i = ((co[]) spannable.getSpans(0, k0.length(), co.class)).length + ((r24[]) spannable.getSpans(0, k0.length(), r24.class)).length;
        } else {
            j = j3;
            xl8Var = xl8Var2;
            i01Var = i01Var2;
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
        View f81Var = new f81(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        qm6 qm6Var = new qm6(i2, context, true);
        LinearLayout j5 = dg9.j(context, 0);
        me meVar = new me(context, xo6.M0(2131748450, null), cb3Var);
        j5.addView(meVar, mgf.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        me meVar2 = new me(context, xo6.M0(2131748451, null), cb3Var);
        j5.addView(meVar2, mgf.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        me meVar3 = new me(context, xo6.M0(2131748452, null), cb3Var);
        j5.addView(meVar3, mgf.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        os5 os5Var = new os5(context, cb3Var, r6);
        xl8 xl8Var3 = xl8Var;
        kyc[] kycVarArr = {new ns5(jArr, f81Var, new pr2[1], obj, qm6Var, i2, meVar, meVar2, meVar3, os5Var, new boolean[]{true}, (byte) 0)};
        qm6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = pq7.v1(i2).r4.a3.f();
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
        if (arrayList.isEmpty() || ((Integer) y50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        os5Var.i0 = iArr5;
        os5Var.setValue((int) jArr[0]);
        j4.addView(os5Var, mgf.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        kycVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, mgf.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = l8c.d5;
        TextView b = lpf.b(context, 20.0f, i10, true, cb3Var);
        dg9.q(b, 17, null, 2131748447);
        j4.addView(b, mgf.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = lpf.b(context, 14.0f, i10, false, cb3Var);
        b2.setGravity(17);
        dg9.r(null, null, 2131748448, new Object[]{r}, b2);
        j4.addView(b2, mgf.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(qm6Var, mgf.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(f81Var, mgf.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        i01Var.show();
        f81Var.setOnClickListener(new r75(xl8Var3, jArr, i01Var, (byte) 4));
    }

    public final void C0() {
        in8 in8Var = this.s1;
        if (in8Var.a == null) {
            return;
        }
        TLMethod_stories_exportStoryLink tLMethod_stories_exportStoryLink = new TLMethod_stories_exportStoryLink();
        tLMethod_stories_exportStoryLink.id = in8Var.a.id;
        tLMethod_stories_exportStoryLink.peer = pq7.v1(this.g2).m1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(tLMethod_stories_exportStoryLink, new Object());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        f71 f71Var = this.m2;
        f71Var.d1 = this.f1;
        f71Var.u0();
        this.m2.i0().setText(this.F1.getFieldText());
        ((cwb) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog T0 = pq7.v1(this.g2).T0(this.f1);
        if (T0 != null) {
            bundle.putInt("message_id", T0.top_message);
        }
        this.n0.L(new yx1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn8.F0(long):void");
    }

    public final void G0() {
        in8 in8Var = this.s1;
        TL_stories.StoryItem storyItem = in8Var.a;
        if ((storyItem == null && in8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = in8Var.f();
        boolean z = in8Var.e;
        if (f != null && f.exists()) {
            MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        in8 in8Var;
        if (this.o1 != z) {
            this.o1 = z;
            yj9 yj9Var = this.d0;
            int i3 = 0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    lwb lwbVar = ((cwb) this.u1).d;
                    lwbVar.o1 = true;
                    lwbVar.U();
                    kk7 kk7Var = this.z3;
                    cn.r(kk7Var);
                    cn.h3(kk7Var, 100L);
                }
                F0(j);
                X0();
                yj9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().u0(true, true);
                if (this.s1.a != null) {
                    tk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + in8Var.a.id + " " + in8Var.d());
                }
            } else {
                Z();
                yj9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                lwb lwbVar2 = ((cwb) this.u1).d;
                lwbVar2.L0 = false;
                lwbVar2.U();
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
                upb upbVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                mv6 mv6Var = upbVar.m;
                l6d l6dVar = (l6d) mv6Var.f(j2);
                if (l6dVar == null) {
                    l6dVar = new l6d(upbVar.a, j2, upbVar);
                    mv6Var.k(j2, l6dVar);
                }
                l6dVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            in8 in8Var = this.s1;
            in8Var.b = null;
            in8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.n0.T0;
        upb upbVar = this.w1;
        boolean z = true;
        if (peerStories != null) {
            upbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = upbVar.x(j);
        if (x == null) {
            x = upbVar.y(j);
        } else {
            z = false;
        }
        upbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        gn8 gn8Var = this.S0;
        if (i >= 0) {
            if (this.g1 && !z2) {
                gn8Var.b.l(xo6.M0(2131745194, null), false);
                gn8Var.b.i(null);
                return;
            }
            TLRPC.User a2 = pq7.v1(this.g2).a2(Long.valueOf(j));
            if (a2 != null && a2.verified) {
                Drawable mutate = getContext().getDrawable(2131232833).mutate();
                mutate.setAlpha(255);
                sr2 sr2Var = new sr2(mutate, null);
                sr2Var.x = true;
                int M = cn.M(16.0f);
                int M2 = cn.M(16.0f);
                sr2Var.h = M;
                sr2Var.n = M2;
                gn8Var.b.i(sr2Var);
            } else {
                gn8Var.b.i(null);
            }
            if (a2 != null) {
                gn8Var.b.l(u24.m(cn.E2(j03.p(a2)), gn8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            gn8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-j));
        ai0 ai0Var = gn8Var.b;
        ai0 ai0Var2 = gn8Var.b;
        if (N0 == null) {
            str = "";
        } else {
            str = N0.title;
        }
        ai0Var.l(cn.E2(str), false);
        if (N0 != null && N0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232833).mutate();
            mutate2.setAlpha(255);
            sr2 sr2Var2 = new sr2(mutate2, null);
            sr2Var2.x = true;
            int M3 = cn.M(16.0f);
            int M4 = cn.M(16.0f);
            sr2Var2.h = M3;
            sr2Var2.n = M4;
            ai0Var2.i(sr2Var2);
            return;
        }
        ai0Var2.i(null);
    }

    public final void M0(float f, float f2, tla tlaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != tlaVar) {
            this.P0 = tlaVar;
            if (tlaVar != null) {
                ImageReceiver imageReceiver = tlaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    in inVar = this.I0;
                    inVar.g0 = null;
                    inVar.d1.setShader(null);
                    inVar.t0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        in8 in8Var = this.s1;
        if (in8Var.a != null) {
            lwb lwbVar = this.n0;
            if (lwbVar.f != null) {
                String b = in8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    lx0 lx0Var = new lx0(this.f0, (byte) 5);
                    if (this.h1) {
                        chat = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
                    }
                    if (pq7.v1(this.g2).p5() && ((!this.h1 && !uwc.C(this.f1)) || hh2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jm8 jm8Var = new jm8(this, lwbVar.f.getContext(), b, b, z2, lx0Var);
                    this.D2 = jm8Var;
                    jm8Var.c2 = true;
                    TL_stories.StoryItem storyItem = in8Var.a;
                    storyItem.dialogId = this.f1;
                    jm8Var.z2 = storyItem;
                    jm8Var.m2 = new ei3(this);
                    ((cwb) this.u1).h(jm8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.O1.startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
            }
        }
    }

    public final void O0() {
        qm8 qm8Var = this.G0;
        cb3 cb3Var = this.f0;
        new d61(qm8Var, cb3Var).t(xo6.M0(2131743279, null), cb3Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = xo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        efVar.X = xo6.M0(2131746779, null);
        ((cwb) this.u1).h(efVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            in8 in8Var = this.s1;
            if (in8Var.a != null) {
                this.W2 = z;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(in8Var.a);
                lwb lwbVar = ((cwb) this.u1).d;
                lwbVar.s1 = z;
                lwbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.X2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.V2.setTransitionProgress(this.X2);
                    ofFloat.addUpdateListener(new vl8(this, (byte) 1));
                    ofFloat.addListener(new am8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(m93.g);
                    ofFloat.start();
                    return;
                }
                if (this.V2.getReactionsWindow() != null) {
                    this.V2.getReactionsWindow().e();
                }
                this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new bm8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.k0 == null) {
            ws5 ws5Var = new ws5(getContext(), 1);
            ws5Var.p(1.0f, -56.0f);
            this.k0 = ws5Var;
            ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            this.G0.addView(this.k0, mgf.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        ws5 ws5Var2 = this.k0;
        if (z) {
            i = 2131744054;
        } else {
            i = 2131743904;
        }
        ws5Var2.v(xo6.M0(i, null));
        this.k0.y();
    }

    public final void S0() {
        String str;
        w51 K;
        if (this.k1) {
            return;
        }
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                rh6.j1(new mx0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            lwb lwbVar = this.n0;
            if (lwbVar != null) {
                lwbVar.n1 = true;
                lwbVar.U();
            }
            pq7.v1(this.g2).H0().a(this.f1, new xl8(this, (byte) 1));
            return;
        }
        dm8 dm8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        cn.E3(i, dm8Var, null);
        tz0.APP_ERROR.a();
        if (this.f1 >= 0) {
            str = uwc.r(pq7.v1(this.g2).a2(Long.valueOf(this.f1)));
        } else {
            str = "";
        }
        boolean R3 = pq7.v1(this.g2).R3();
        cb3 cb3Var = this.f0;
        qm8 qm8Var = this.G0;
        if (R3) {
            K = new d61(qm8Var, cb3Var).Q(2131624228, 36, cn.W2(xo6.a0(null, null, 2131743204, str)));
        } else {
            K = new d61(qm8Var, cb3Var).K(2131624228, cn.W2(xo6.a0(null, null, 2131743204, str)), xo6.M0(2131743205, null), new rl8(this, (byte) 11));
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
        jn8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        lwb lwbVar = this.n0;
        lwbVar.getClass();
        if (j != 0 && storyItem != null) {
            lwb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        bwb bwbVar = lwbVar.r0;
        if (bwbVar != null && (currentPeerView = bwbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            w51 J = new d61(this.G0, this.f0).J(2131624029, xo6.M0(2131748119, null), xo6.M0(2131742995, null), 5000, false, new rl8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        pq7.v1(this.g2).r0(this.f1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g2;
        if (i > 0) {
            TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(j));
            str = a2.first_name;
            z = a2.stories_hidden;
            user = a2;
        } else {
            TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j));
            str = N0.title;
            z = N0.stories_hidden;
            user = N0;
        }
        cn.h3(new rv0(this, pq7.v1(this.g2), j, !z, str, user), 200L);
    }

    public final void V() {
        ypb ypbVar = this.i0;
        ypbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new qm(ypbVar, (byte) 1)).setDuration(150L).start();
        int M = cn.M(8.0f);
        ypb ypbVar2 = new ypb(getContext(), this.b1);
        this.i0 = ypbVar2;
        ypbVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, mgf.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (!pq7.v1(this.g2).p5()) {
            return;
        }
        File f = this.s1.f();
        if (f != null && f.exists()) {
            jm8 jm8Var = this.D2;
            if (jm8Var != null) {
                jm8Var.dismiss();
            }
            cn.h3(new rl8(this, (byte) 8), 120L);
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
        ofFloat.addUpdateListener(new vl8(this, (byte) 2));
        this.G3.addListener(new am8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(m93.h);
        this.G3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (pq7.v1(this.g2).A2()) {
            i5.b(this.g2);
            return;
        }
        int i = yxa.Z;
        if (i > 0 && this.O2) {
            int i2 = i - 1;
            yxa.Z = i2;
            yxa.R(i2);
            ef efVar = new ef(0, this.f0, getContext());
            efVar.setTitle(xo6.M0(2131744335, null));
            efVar.n(xo6.M0(2131744336, null));
            String M0 = xo6.M0(2131746306, null);
            qf qfVar = new qf(runnable, (byte) 15);
            efVar.p0 = M0;
            efVar.q0 = qfVar;
            String M02 = xo6.M0(2131752532, null);
            qf8 qf8Var = new qf8((byte) 8);
            efVar.r0 = M02;
            efVar.s0 = qf8Var;
            efVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn8.X0():void");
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
        gn8 gn8Var = this.S0;
        le0 le0Var = this.R0;
        if (i4 >= 0) {
            if (j == hwc.h(this.g2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.g1 = z5;
            TLRPC.User a2 = pq7.v1(this.g2).a2(Long.valueOf(this.f1));
            TL_account.RequirementToContact S2 = pq7.v1(this.g2).S2(this.f1);
            if (!hwc.h(this.g2).p() && (S2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.j1 = z6;
            this.l1 = km3.j(S2);
            le0Var.q(a2);
            gn8Var.a.getImageReceiver().T(a2, le0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (!this.w1.g(j)) {
                boolean z7 = g41.a;
            } else {
                this.f3 = true;
            }
            TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
            boolean V = hh2.V(N0);
            this.i1 = !V;
            if (!V && pq7.v1(this.g2).O0(-this.f1) == null) {
                et7.a0(this.g2).H0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.i1 && !hh2.q(N0)) {
                z = true;
            } else {
                z = false;
            }
            this.j1 = z;
            this.l1 = pq7.v1(this.g2).P1(this.f1);
            le0Var.p(N0);
            gn8Var.a.getImageReceiver().T(N0, le0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            upb upbVar = this.w1;
            long j2 = this.f1;
            mv6 mv6Var = upbVar.m;
            l6d l6dVar = (l6d) mv6Var.f(j2);
            if (l6dVar == null) {
                l6dVar = new l6d(upbVar.a, j2, upbVar);
                mv6Var.k(j2, l6dVar);
            }
            l6dVar.b(true);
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
        qm8 qm8Var = this.G0;
        lwb lwbVar = this.n0;
        int i5 = 8;
        in8 in8Var = this.s1;
        if (z8) {
            l0();
            if (this.F1 == null && (this.i1 || in8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                TLRPC.Chat N02 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
                dm8 dm8Var = this.F1;
                if (in8Var.f || (!u0() && this.i1 && (hh2.q(N02) || hh2.s0(N02)))) {
                    i5 = 0;
                }
                dm8Var.setVisibility(i5);
                dm8 dm8Var2 = this.F1;
                boolean z9 = in8Var.f;
                p0(true);
                dm8Var2.a2(z9);
                dm8 dm8Var3 = this.F1;
                if (in8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                dm8Var3.h2(z4, true);
                t04 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = in8Var.a;
                lwbVar.getClass();
                editField.setText(lwb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(N02, null);
            }
            jp jpVar = this.u0;
            cb3 cb3Var = this.f0;
            if (jpVar == null) {
                jp jpVar2 = new jp(false, false, false);
                this.u0 = jpVar2;
                lm8 lm8Var = this.h0;
                jpVar2.setCallback(lm8Var);
                this.u0.u(cb3Var.h(l8c.A6));
                this.u0.w(cn.M(14.0f));
                this.w0 = new io(lm8Var);
            }
            lm8 lm8Var2 = this.t0;
            if (lm8Var2 != null && this.v0 == null) {
                jp jpVar3 = new jp(false, false, false);
                this.v0 = jpVar3;
                jpVar3.setCallback(lm8Var2);
                this.v0.u(cb3Var.h(l8c.A6));
                this.v0.w(cn.M(14.0f));
                this.x0 = new io(lm8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            qm8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z10 = in8Var.f;
            lm8 lm8Var3 = this.A1;
            if (z10) {
                lm8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                lm8Var3.setVisibility(0);
                dm8 dm8Var4 = this.F1;
                if (dm8Var4 != null) {
                    dm8Var4.setVisibility(8);
                }
            }
            dm8 dm8Var5 = this.F1;
            if (dm8Var5 != null) {
                boolean z11 = in8Var.f;
                p0(true);
                dm8Var5.a2(z11);
                dm8 dm8Var6 = this.F1;
                if (in8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                dm8Var6.h2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(lwbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (lwbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (lwbVar.S0 < ((Integer) y50.g(1, this.d1)).intValue()) {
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
            qm8Var.invalidate();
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
                if ((this.j1 && !in8Var.f) || this.k1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            csb csbVar = this.N1;
            if (csbVar != null) {
                csbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            dm8 dm8Var7 = this.F1;
            if (dm8Var7 != null) {
                if (!u0() && !uwc.C(this.f1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                dm8Var7.setVisibility(i2);
                dm8 dm8Var8 = this.F1;
                boolean z12 = in8Var.f;
                p0(true);
                dm8Var8.a2(z12);
                dm8 dm8Var9 = this.F1;
                if (in8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dm8Var9.h2(z2, true);
                t04 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = in8Var.a;
                lwbVar.getClass();
                editField2.setText(lwb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                TLRPC.UserFull b2 = pq7.v1(this.g2).b2(this.f1);
                if (b2 != null) {
                    this.F1.J2(null, b2);
                } else {
                    pq7.v1(this.g2).j3(pq7.v1(this.g2).a2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            lm8 lm8Var4 = this.A1;
            if (lm8Var4 != null) {
                lm8Var4.setVisibility(8);
            }
            qm8Var.invalidate();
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
                textView.setText(xo6.M0(2131748459, null));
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
                i = 2131744112;
            } else {
                i = 2131743940;
            }
            textView.setText(xo6.M0(i, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(xo6.M0(2131743939, null));
        }
    }

    public final void Z() {
        um8 um8Var = this.o0;
        if (um8Var.c0.w()) {
            um8Var.c0.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.d1;
        lwb lwbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((tpb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == lwbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(lwbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (lwbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (lwbVar.S0 < ((Integer) y50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = lwbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !lwbVar.Q0 && (peerStories = this.Y0) != null && peerStories.max_read_id > 0) {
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
            ((cwb) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var != null && this.g3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(lwb.E1 - 0.2f) < 0.05f) {
                    this.h3.setSubtext(xo6.M0(2131743017, null));
                } else if (Math.abs(lwb.E1 - 0.5f) < 0.05f) {
                    this.h3.setSubtext(xo6.M0(2131743019, null));
                } else if (Math.abs(lwb.E1 - 1.0f) < 0.05f) {
                    this.h3.setSubtext(xo6.M0(2131743020, null));
                } else if (Math.abs(lwb.E1 - 1.5f) < 0.05f) {
                    this.h3.setSubtext(xo6.M0(2131743021, null));
                } else {
                    int i = (Math.abs(lwb.E1 - 2.0f) > 0.05f ? 1 : (Math.abs(lwb.E1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.h3;
                    if (i < 0) {
                        c8Var2.setSubtext(xo6.M0(2131743018, null));
                    } else {
                        c8Var2.setSubtext(xo6.a0(null, null, 2131743022, j8b.a(lwb.E1).concat("x")));
                    }
                }
            }
            this.g3.G0(z, lwb.E1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.F1 != null && this.J2 && this.E0) {
            rl8 rl8Var = this.s3;
            cn.r(rl8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.w1.B;
            this.F1.R(true);
            boolean z2 = this.j1;
            in8 in8Var = this.s1;
            if ((z2 && !in8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
            } else if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(djb.b1(xo6.a0(null, null, 2131743372, xo6.E(this.l1, ','))), z);
            } else {
                if (!in8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.O2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = xo6.a0(null, null, 2131744338, String.format(locale, "%02d:%02d", 99, 99));
                        this.F1.setEnabled(true);
                        int i5 = ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.F1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.F1.getEditField().getMeasuredWidth() ? 0 : -1));
                        dm8 dm8Var = this.F1;
                        if (i5 >= 0) {
                            String a02 = xo6.a0(null, null, 2131744338, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            dm8Var.e = a02;
                            dm8Var.f = format;
                            dm8Var.F2(z);
                        } else {
                            dm8Var.c2(xo6.a0(null, null, 2131744339, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        cn.h3(rl8Var, 1000L);
                        return;
                    }
                }
                this.O2 = false;
                this.F1.setEnabled(true);
                boolean z3 = in8Var.f;
                dm8 dm8Var2 = this.F1;
                if (z3) {
                    long starsPrice = dm8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    dm8 dm8Var3 = this.F1;
                    if (i6 > 0) {
                        dm8Var3.c2(djb.h1(false, xo6.a0(null, null, 2131751927, xo6.E((int) starsPrice, ',')), this.F1.r7), z);
                        pr2 pr2Var = this.F1.r7[0];
                        if (pr2Var != null) {
                            pr2Var.K = 0.9f;
                            return;
                        }
                        return;
                    }
                    dm8Var3.c2(xo6.M0(2131751928, null), z);
                    return;
                }
                if (this.i1) {
                    i = 2131745809;
                } else {
                    i = 2131745814;
                }
                dm8Var2.c2(xo6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        mpb mpbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        lwb lwbVar = this.n0;
        if (lwbVar.Q0) {
            if (!lwbVar.V0) {
                arrayList.add(lwbVar.W0);
            }
        } else {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (mpbVar = lwbVar.R0) != null) {
                if (mpbVar instanceof gpb) {
                    arrayList3.clear();
                    ArrayList E = pq7.v1(this.g2).R1().E(this.f1);
                    String str = ((gpb) lwbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            tpb tpbVar = (tpb) E.get(i2);
                            bsb bsbVar = tpbVar.c;
                            if (bsbVar != null && !bsbVar.g && TextUtils.equals(bsbVar.K0, str)) {
                                arrayList3.add(tpbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    fi7 f = lwbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (lwbVar.R0 != null) {
                while (i < lwbVar.R0.i.size()) {
                    arrayList.add(((fi7) lwbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = lwbVar.T0;
                if (peerStories != null && km3.n(peerStories.peer) == this.f1) {
                    x = lwbVar.T0;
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
                bm9 bm9Var = this.V2;
                if (i > 0) {
                    cn.x1(bm9Var.getReactionsWindow().c);
                    return true;
                }
                bm9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        om8 om8Var = this.N0;
        if (om8Var != null) {
            ws5 ws5Var = om8Var.c;
            if (ws5Var != null) {
                ws5Var.f(true);
                om8Var.c = null;
            }
            om8Var.b = null;
            om8Var.invalidate();
            om8Var.b(false);
        }
        um8 um8Var = this.o0;
        if (um8Var.c0.w()) {
            um8Var.c0.e(false);
            return true;
        }
        ws5 ws5Var2 = this.j0;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
        }
        ws5 ws5Var3 = this.k0;
        if (ws5Var3 != null) {
            ws5Var3.f(true);
        }
        xs5 xs5Var = this.A2;
        if (xs5Var != null) {
            xs5Var.a();
        }
        en8 en8Var = this.X0;
        if (en8Var != null && en8Var.a) {
            en8Var.a();
            return true;
        }
        dm8 dm8Var = this.F1;
        if (dm8Var != null && dm8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ef efVar = alertDialog$Builder.a;
            if (z) {
                efVar.V = xo6.M0(2131751318, null);
                efVar.X = xo6.M0(2131751319, null);
            } else {
                efVar.V = xo6.M0(2131751315, null);
                efVar.X = xo6.M0(2131751316, null);
            }
            alertDialog$Builder.j(xo6.M0(2131751317, null), new pl8(this, (byte) 1));
            alertDialog$Builder.g(xo6.M0(2131751694, null), null);
            ((cwb) this.u1).h(efVar);
            return true;
        }
        bm9 bm9Var2 = this.J1;
        if (bm9Var2 != null && bm9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        dm8 dm8Var2 = this.F1;
        if (dm8Var2 != null && dm8Var2.Z0()) {
            int i2 = this.c2;
            dm8 dm8Var3 = this.F1;
            if (i2 > 0) {
                cn.x1(dm8Var3.getEmojiView());
                return true;
            }
            dm8Var3.R0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= cn.M(20.0f)) {
            dm8 dm8Var4 = this.F1;
            if (dm8Var4 != null) {
                long j = this.f1;
                TL_stories.StoryItem storyItem = this.s1.a;
                Editable editText = dm8Var4.getEditText();
                this.n0.getClass();
                lwb.N(j, storyItem, editText);
            }
            cn.x1(this.F1);
            return true;
        } else if (um8Var.getVisibility() != 0 || um8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            um8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        s22 s22Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        in8 in8Var = this.s1;
        TL_stories.StoryItem storyItem = in8Var.a;
        if (storyItem == null) {
            storyItem = in8Var.c;
        }
        boolean z5 = this.h1;
        if (z5 || this.g1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                lwb lwbVar = this.n0;
                lm8 lm8Var = this.h0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    jp jpVar = this.v0;
                    if (jpVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.z0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        jpVar.t(num, z4, true);
                        this.z0 = true;
                    } else {
                        this.z0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        jp jpVar2 = this.u0;
                        String num2 = Integer.toString(i3);
                        if (z && this.y0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        jpVar2.t(num2, z3, true);
                        this.y0 = true;
                        z2 = true;
                    } else {
                        this.y0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        io ioVar = this.w0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        ioVar.f(true, f2);
                        io ioVar2 = this.x0;
                        if (ioVar2 != null) {
                            if (this.z0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ioVar2.f(true, f3);
                        }
                    }
                    TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
                    if ((!this.i1 || (!hh2.q(N0) && !hh2.s0(N0))) && storyItem.views.views_count > 0) {
                        TextView textView = this.e2;
                        if (lwbVar.R0 == null) {
                            M02 = xo6.M0(2131747689, null);
                        } else {
                            M02 = xo6.M0(2131747688, null);
                        }
                        textView.setText(M02);
                        this.e2.setTranslationX(cn.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new pr2(2131231192, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) cn.p0(storyItem.views.views_count, 0));
                        this.e2.setText(spannableStringBuilder);
                    } else {
                        this.e2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = lm8Var.getLayoutParams();
                    float M = cn.M(40.0f);
                    if (this.y0) {
                        f = this.u0.d + cn.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = cn.M(40.0f) + lm8Var.getLayoutParams().width;
                    lm8 lm8Var2 = this.t0;
                    if (lm8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = lm8Var2.getLayoutParams();
                        float M2 = cn.M(40.0f);
                        if (this.z0) {
                            f4 = this.v0.d + cn.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += lm8Var2.getLayoutParams().width;
                        lm8Var2.requestLayout();
                    }
                    this.A1.requestLayout();
                    lm8Var.requestLayout();
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = in8Var.a;
                    om8 om8Var = this.N0;
                    if (storyItem2 == null) {
                        om8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < om8Var.getChildCount(); i4++) {
                        if (om8Var.getChildAt(i4) instanceof aub) {
                            ((aub) om8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject e2 = pq7.v1(this.g2).e2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (e2 != null) {
                                this.f2.b(i7, this.g2, e2);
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
                        s22Var = this.f2;
                        if (i8 >= i) {
                            break;
                        }
                        s22Var.b(i8, this.g2, null);
                        i8++;
                    }
                    s22Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        pr2 pr2Var = new pr2(2131231994, 0);
                        pr2Var.y = -53704;
                        pr2Var.n = cn.M(0.2f);
                        spannableStringBuilder2.setSpan(pr2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        pr2 pr2Var2 = new pr2(2131231985, 0);
                        pr2Var2.y = -14161823;
                        pr2Var2.n = cn.M(0.2f);
                        spannableStringBuilder2.setSpan(pr2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder2);
                    s22 s22Var2 = this.f2;
                    if (i7 == 0) {
                        s22Var2.setVisibility(8);
                        this.e2.setTranslationX(cn.M(16.0f));
                    } else {
                        s22Var2.setVisibility(0);
                        this.e2.setTranslationX(cn.M(10.0f) + ds1.i(i7, 1, cn.M(20.0f), cn.M(24.0f) + cn.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                } else {
                    TextView textView2 = this.e2;
                    if (lwbVar.R0 == null) {
                        M0 = xo6.M0(2131747689, null);
                    } else {
                        M0 = xo6.M0(2131747688, null);
                    }
                    textView2.setText(M0);
                    this.e2.setTranslationX(cn.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                }
                lm8Var.getLayoutParams().width = cn.M(40.0f);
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
            f71 f71Var = new f71(this, getContext(), this.f0);
            this.m2 = f71Var;
            f71Var.g3 = new hm8(this);
            f71Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            f71 f71Var2 = this.m2;
            f71Var2.a1 = true;
            f71Var2.u0();
            f71 f71Var3 = this.m2;
            f71Var3.b1 = new im8(this);
            f71Var3.i0().setText(this.F1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        dm8 dm8Var;
        float heightWithTopView;
        float f5;
        float f6;
        float f7;
        float M;
        int i;
        float f8;
        float f9;
        int i2;
        lm8 lm8Var;
        ImageView imageView;
        um8 um8Var;
        lm8 lm8Var2;
        boolean z2;
        float f10;
        bm9 bm9Var;
        float f11;
        int i3;
        float f12;
        jn8 jn8Var;
        float f13;
        float f14 = ((cwb) this.u1).d.Z;
        if (this.p2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        io ioVar = this.s2;
        ioVar.f(false, f);
        int i4 = this.X1;
        if (i4 != 0 && this.Y1) {
            f2 = qhf.a(this.l2 / i4, 0.0f, 1.0f);
        } else if (this.Z1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        io ioVar2 = this.A3;
        float f15 = ioVar2.c;
        io ioVar3 = this.B3;
        float f16 = ioVar3.c;
        io ioVar4 = this.C3;
        float f17 = ioVar4.c;
        if (this.k2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        ioVar2.f(false, f3);
        if (!this.M2) {
            dm8 dm8Var2 = this.F1;
            if (dm8Var2 != null && !TextUtils.isEmpty(dm8Var2.getFieldText())) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            ioVar3.f(false, f13);
        }
        dm8 dm8Var3 = this.F1;
        if (dm8Var3 != null && dm8Var3.r4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        ioVar4.f(false, f4);
        final dm8 dm8Var4 = this.F1;
        if (dm8Var4 != null) {
            jn8 jn8Var2 = dm8Var4.E9;
            int backgroundTop = dm8Var4.getBackgroundTop();
            int i5 = dm8Var4.B9;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (dm8Var4.L2 + i5) - backgroundTop;
                dm8Var4.setAnimatedTop(i6);
                jn8Var = jn8Var2;
                jn8Var.z2 = true;
                ValueAnimator valueAnimator = jn8Var.I1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    jn8Var.I1.cancel();
                }
                View view = dm8Var4.y2;
                if (view != null && view.getVisibility() == 0) {
                    dm8Var4.y2.setTranslationY(((1.0f - dm8Var4.getTopViewEnterProgress()) * dm8Var4.y2.getLayoutParams().height) + dm8Var4.L2);
                }
                jn8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                jn8Var.I1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        dm8 dm8Var5 = dm8Var4;
                        switch (b) {
                            case 0:
                                dm8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                jn8 jn8Var3 = dm8Var5.E9;
                                jn8Var3.z2 = true;
                                jn8Var3.invalidate();
                                dm8Var5.invalidate();
                                return;
                            default:
                                dm8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                jn8Var.I1.addListener(new o58(dm8Var4, (byte) 8));
                jn8Var.I1.setDuration(250L);
                jn8Var.I1.setInterpolator(gf2.V);
                jn8Var.I1.start();
                dm8Var4.B9 = 0;
            } else {
                jn8Var = jn8Var2;
            }
            if (dm8Var4.f4) {
                float scrollY = (dm8Var4.D9 - dm8Var4.I0.getScrollY()) + (dm8Var4.C9 - dm8Var4.I0.getMeasuredHeight());
                w02 w02Var = dm8Var4.I0;
                w02Var.setOffsetY(w02Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(dm8Var4.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        dm8 dm8Var5 = dm8Var4;
                        switch (b) {
                            case 0:
                                dm8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                jn8 jn8Var3 = dm8Var5.E9;
                                jn8Var3.z2 = true;
                                jn8Var3.invalidate();
                                dm8Var5.invalidate();
                                return;
                            default:
                                dm8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = dm8Var4.A9;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                dm8Var4.A9 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(gf2.V);
                ofFloat2.start();
                dm8Var4.f4 = false;
                jn8Var.d1();
            }
            dm8Var4.getMeasuredHeight();
        }
        dm8 dm8Var5 = this.F1;
        if (dm8Var5 != null && dm8Var5.Z0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.b2;
        Paint paint = this.R1;
        if (z3) {
            paint.setColor(or2.f(this.U1, -14933463, l8c.q1(0.44f, -16777216)));
            paint.setAlpha((int) ((1.0f - this.H3) * rl4.h(1.0f, this.V1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(or2.p(-16777216, (int) ((1.0f - this.H3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.z2;
        lwb lwbVar = this.n0;
        if (z4 || this.D3 != lwbVar.h0 || ioVar.c != this.u2 || this.W1 != this.l2 || f2 != this.U1 || f14 != this.V1 || f15 != ioVar2.c || z || f17 != ioVar4.c || f16 != ioVar3.c) {
            this.z2 = false;
            this.W1 = this.l2;
            int i7 = (ioVar.c > this.u2 ? 1 : (ioVar.c == this.u2 ? 0 : -1));
            qm8 qm8Var = this.G0;
            if (i7 != 0) {
                qm8Var.invalidate();
            }
            if (f14 != 0.0f) {
                qm8Var.setLayerType(2, null);
            } else {
                qm8Var.setLayerType(0, null);
            }
            this.u2 = ioVar.c;
            this.V1 = f14;
            this.U1 = f2;
            this.D3 = lwbVar.h0;
            float height = this.l2 - (getHeight() - qm8Var.getBottom());
            if (this.F1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = dm8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.S1 - (getHeight() - qm8Var.getBottom());
            dm8 dm8Var6 = this.F1;
            if (dm8Var6 == null) {
                f6 = 0.0f;
            } else {
                float heightWithTopView2 = dm8Var6.getHeightWithTopView();
                if (this.Z1) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                f6 = heightWithTopView2 * f5;
            }
            float max2 = Math.max(0.0f, height2 + f6);
            dm8 dm8Var7 = this.F1;
            if (dm8Var7 != null) {
                if (this.H1 != null) {
                    ImageView suggestButton = dm8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.H1.q(1.0f, -(cn.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.H1.setTranslationY(-((getHeight() - this.F1.getY()) + cn.M(6.0f)));
                }
                t04 editField = this.F1.getEditField();
                qqa senderSelectView = this.F1.getSenderSelectView();
                if (editField != null) {
                    f7 = 6.0f;
                    f12 = 1.0f;
                    float V1 = cn.V1(0.88f, 1.0f, f2);
                    editField.setScaleX(V1);
                    editField.setScaleY(V1);
                } else {
                    f7 = 6.0f;
                    f12 = 1.0f;
                }
                if (senderSelectView != null) {
                    float V12 = cn.V1(0.8f, f12, f2);
                    senderSelectView.setScaleX(V12);
                    senderSelectView.setScaleY(V12);
                    senderSelectView.setTranslationY(cn.Y1(f2, -cn.M(2.0f), 0));
                }
            } else {
                f7 = 6.0f;
            }
            if (this.b2) {
                M = 0.0f;
            } else {
                M = cn.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.b2 && !this.Z1) {
                i = cn.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (cn.M(f7) * f2) + max3;
            yl8 yl8Var = this.p0;
            ew ewVar = yl8Var.c;
            yl8Var.O = M2;
            if (Math.abs(yl8Var.P - max4) > 0.1f) {
                yl8Var.P = max4;
                f8 = 0.8f;
                i2 = 0;
                f9 = 8.0f;
                ewVar.setPadding(cn.M(8.0f), Math.max(0, ((int) max4) - ewVar.getTop()) + cn.M(7.5f), cn.M(8.0f), cn.M(7.5f));
                if (!ewVar.canScrollVertically(1)) {
                    yl8Var.d.g1(0, cn.M(100.0f));
                }
            } else {
                f8 = 0.8f;
                f9 = 8.0f;
                i2 = 0;
            }
            yl8Var.setTranslationY(-yl8Var.O);
            yl8Var.invalidate();
            gn6 gn6Var = lwbVar.H0;
            if (gn6Var != null) {
                gn6Var.setKeyboardOffset(max);
            }
            bm9 bm9Var2 = this.J1;
            in8 in8Var = this.s1;
            if (bm9Var2 != null) {
                if (this.U1 > 0.0f && (in8Var == null || !in8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                bm9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                lm8Var = this.t0;
                imageView = this.r0;
                um8Var = this.o0;
                lm8Var2 = this.h0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.A1 && childAt.getTag(2131296593) == null && childAt != um8Var.c0.m(getContext())) {
                    dm8 dm8Var8 = this.F1;
                    if (dm8Var8 != null && childAt == dm8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.F1.getEmojiView().getMeasuredHeight() - this.l2);
                    } else if (childAt instanceof xs5) {
                        xs5 xs5Var = (xs5) childAt;
                        View view2 = xs5Var.c;
                        if (view2 != null) {
                            xs5Var.d(view2);
                        }
                    } else if (childAt != this.n2 && childAt != qm8Var && childAt != imageView && childAt != this.s0 && childAt != lm8Var && childAt != this.A2 && childAt != this.H1 && childAt != lm8Var2 && ((bm9Var = this.V2) == null || bm9Var.getReactionsWindow() == null || childAt != this.V2.getReactionsWindow().c)) {
                        float f18 = this.U1;
                        f18 = (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) ? 0.0f : 0.0f;
                        float f19 = 1.0f - f18;
                        float M3 = (((((-this.o2) * f19) - (cn.M(7.0f) * f18)) - this.l2) - (cn.M(f9) * f19)) - (cn.M(20.0f) * lwbVar.h0);
                        if (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) {
                            M3 += this.l2;
                        }
                        if (this.b2) {
                            f11 = (1.0f - this.V1) * hideInterfaceAlpha;
                        } else {
                            f11 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.F2) {
                            M3 = lwbVar.h0 * (-cn.M(20.0f));
                        }
                        if (childAt == this.H2) {
                            M3 -= this.F1.getMeasuredHeight() - this.F1.getAnimatedTop();
                            f11 = this.U1;
                            childAt.invalidate();
                        }
                        if (childAt == this.G1) {
                            M3 -= this.F1.getMeasuredHeight() - this.F1.getAnimatedTop();
                            f11 *= this.U1;
                        }
                        if (childAt == this.J1) {
                            float f20 = (1.0f - ioVar3.c) * (1.0f - f17) * (1.0f - ioVar2.c) * this.U1;
                            float f21 = f11 * f20 * 1.0f;
                            if (childAt.getAlpha() != 0.0f && f21 == 0.0f) {
                                this.J1.k();
                            }
                            childAt.setAlpha(f21);
                            float f22 = (f20 * 0.2f) + f8;
                            childAt.setScaleX(f22);
                            childAt.setScaleY(f22);
                        } else {
                            childAt.setTranslationY(M3);
                            dm8 dm8Var9 = this.F1;
                            if (dm8Var9 == null || childAt != dm8Var9.G2) {
                                childAt.setAlpha(f11);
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
            float f23 = 0.0f;
            float f24 = (1.0f - f14) * hideInterfaceAlpha;
            imageView.setAlpha((1.0f - this.H3) * f24);
            lm8Var2.setAlpha((1.0f - this.H3) * f24);
            if (lm8Var != null) {
                lm8Var.setAlpha((1.0f - this.H3) * f24);
            }
            for (int i9 = 0; i9 < qm8Var.getChildCount(); i9++) {
                View childAt2 = qm8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.q0) {
                    gn8 gn8Var = this.S0;
                    b6 b6Var = this.c0;
                    if (childAt2 != gn8Var && childAt2 != this.a0 && childAt2 != this.b0 && childAt2 != b6Var && childAt2 != this.A1 && childAt2 != um8Var && childAt2 != this.g0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f10 = this.I2;
                        } else {
                            f10 = 1.0f;
                        }
                        float f25 = this.H3;
                        if (childAt2 == um8Var) {
                            childAt2.setAlpha((1.0f - f25) * f10 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f25) * f10 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.F1 != null) {
                float M4 = cn.M(40.0f);
                if (!in8Var.f) {
                    if (this.w2) {
                        M4 += cn.M(46.0f);
                    }
                    if (this.x2 && this.h1) {
                        M4 += cn.M(46.0f);
                    }
                    if (lm8Var2.getVisibility() == 0) {
                        M4 = (M4 - cn.M(40.0f)) + lm8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = cn.M(46.0f);
                    M4 = cn.M(46.0f);
                    sx7 sx7Var = this.E1;
                    if (sx7Var != null && sx7Var.getVisibility() == 0) {
                        M4 += cn.M(46.0f);
                    }
                    f23 = M5;
                }
                dm8 dm8Var10 = this.F1;
                float f26 = -cn.M(10.0f);
                float f27 = -(cn.M(10.0f) + M4 + f23);
                float f28 = this.U1;
                if ((this.w2 || this.i1) && !in8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dm8Var10.Y1(f26, f27, f28, z2);
                if (this.F1.getEmojiView() != null) {
                    this.F1.getEmojiView().setAlpha(this.U1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        fn6 fn6Var;
        boolean z;
        int i3 = j38.E5;
        long j = 0;
        lwb lwbVar = this.n0;
        boolean z2 = false;
        if (i != i3 && (i != j38.G5 || lwbVar.R0 != objArr[0])) {
            if (i == j38.s3) {
                W0(false);
                return;
            } else if (i == j38.r4) {
                this.o0.e0.invalidate();
                return;
            } else if (i == j38.M5) {
                b0(true);
                return;
            } else if (i == j38.e3) {
                zz n = pq7.v1(this.g2).R1().n();
                if (n != null && n.a(this.g2, 1) && this.u1 != null) {
                    mx0 mx0Var = new mx0(this, (byte) 9);
                    Context X = cn.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.O1;
                    }
                    ((cwb) this.u1).h(new rh6(n.b(), this.g2, null, X, mx0Var));
                    return;
                }
                return;
            } else if (i == j38.o3) {
                TL_account.RequirementToContact S2 = pq7.v1(this.g2).S2(this.f1);
                if (this.f1 >= 0 && !hwc.h(this.g2).p() && (S2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.j1 != z || this.l1 != km3.j(S2)) {
                    this.j1 = z;
                    this.l1 = km3.j(S2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == j38.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.f1 == (-((TLRPC.ChatFull) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == j38.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (lwbVar != null && (fn6Var = lwbVar.E0) != null && fn6Var.j() == longValue) {
                    W0(false);
                    dm8 dm8Var = this.F1;
                    if (dm8Var != null) {
                        dm8Var.R(true);
                        this.F1.O2(true);
                        b0(true);
                    }
                    yl8 yl8Var = this.p0;
                    if (yl8Var != null) {
                        fn6 fn6Var2 = yl8Var.T;
                        if (fn6Var2 != null) {
                            j = fn6Var2.m();
                        }
                        if (yl8Var.L != j) {
                            yl8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == j38.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        fn8 fn8Var = this.u1;
        if (fn8Var == null || !((cwb) fn8Var).d.K0) {
            if (this.o1) {
                b1();
                if (this.e1 == 0) {
                    if (!this.i2) {
                        this.i2 = true;
                        ((cwb) this.u1).j();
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
            TL_stories.PeerStories peerStories = lwbVar.T0;
            if (peerStories != null) {
                this.w1.U(peerStories, true);
            } else {
                long j2 = this.f1;
                if (j2 != 0) {
                    upb upbVar = this.w1;
                    TL_stories.PeerStories x = upbVar.x(j2);
                    if (x == null) {
                        x = upbVar.y(j2);
                        z2 = true;
                    }
                    upbVar.U(x, z2);
                }
            }
            c8 c8Var = this.W0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.w1.L(this.f1) && this.s1.e && !yxa.b()) {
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
        tz1 tz1Var;
        Canvas canvas2;
        jp jpVar;
        jp jpVar2;
        d1();
        if (this.h1 && (jpVar2 = this.u0) != null) {
            jpVar2.setBounds(0, 0, getMeasuredWidth(), cn.M(40.0f));
        }
        if (this.h1 && (jpVar = this.v0) != null) {
            jpVar.setBounds(0, 0, getMeasuredWidth(), cn.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        lm8 lm8Var = this.h0;
        if (z) {
            float measuredWidth = (lm8Var.getMeasuredWidth() / 2.0f) + lm8Var.getX() + linearLayout.getX();
            float measuredHeight = (lm8Var.getMeasuredHeight() / 2.0f) + lm8Var.getY() + linearLayout.getY();
            int M = cn.M(24.0f);
            float f = M / 2.0f;
            float V1 = cn.V1(this.a3, measuredWidth - f, m93.g.getInterpolation(this.Z2));
            float V12 = cn.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = cn.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                rn rnVar = this.S2;
                if (rnVar != null) {
                    float f2 = Y1;
                    rnVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
                    this.S2.draw(canvas);
                }
            } else {
                float f3 = Y1;
                ImageReceiver imageReceiver = this.R2;
                imageReceiver.h0(V1, V12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.U2) {
            float measuredWidth2 = (lm8Var.getMeasuredWidth() / 2.0f) + lm8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (lm8Var.getMeasuredHeight() / 2.0f) + lm8Var.getY() + linearLayout.getY();
            int M2 = cn.M(120.0f);
            if (!this.T2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.P2;
                imageReceiver2.h0(f6, f7, f4, f4);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.U2 = false;
                }
            } else {
                tn tnVar = this.Q2;
                if (tnVar != null) {
                    float f8 = M2 / 2.0f;
                    tnVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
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
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            tz1 tz1Var2 = dm8Var.q2;
            tz1 tz1Var3 = dm8Var.r2;
            if (dm8Var.getAlpha() != 0.0f && (tz1Var = dm8Var.i1) != null && tz1Var.getParent() != null && dm8Var.i1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(dm8Var.i1.getX() + tz1Var2.getX() + tz1Var3.getX() + dm8Var.getX(), dm8Var.i1.getY() + tz1Var2.getY() + tz1Var3.getY() + dm8Var.getY());
                if (dm8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, dm8Var.getMeasuredWidth(), dm8Var.getMeasuredHeight(), (int) (dm8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                dm8Var.i1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bm9 bm9Var;
        bm9 bm9Var2;
        lb5 lb5Var;
        float M;
        float f;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        dm8 dm8Var = this.F1;
        Paint paint = this.R1;
        lm8 lm8Var = this.h0;
        hn8 hn8Var = this.b1;
        if (view == dm8Var) {
            float f2 = this.U1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            in8 in8Var = this.s1;
            if (i > 0 && !in8Var.f) {
                hn8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), hn8Var.l);
            }
            RectF rectF = hn8Var.h;
            RectF rectF2 = hn8Var.i;
            RectF rectF3 = hn8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + cn.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = cn.M(40.0f);
            if (!in8Var.f) {
                if (this.w2) {
                    M2 += cn.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += cn.M(46.0f);
                }
                if (lm8Var != null && lm8Var.getVisibility() == 0) {
                    M2 = (M2 - cn.M(40.0f)) + lm8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = cn.M(46.0f);
                M2 = cn.M(46.0f);
                sx7 sx7Var = this.E1;
                if (sx7Var != null && sx7Var.getVisibility() == 0) {
                    M2 += cn.M(46.0f);
                }
            }
            rectF2.set(cn.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - cn.M(5.0f)) - cn.M(38.0f), (getMeasuredWidth() - cn.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - cn.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            if (this.F1.getMeasuredHeight() > cn.M(50.0f)) {
                f = ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - cn.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.F1.getEditField().setTranslationY(rl4.z(1.0f, this.U1, -cn.M(2.0f), f));
            float M3 = cn.M(50.0f) / 2.0f;
            cn.Z1(this.U1, rectF2, hn8Var.h, rectF3);
            io0 io0Var = this.P1;
            if (io0Var != null) {
                io0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                io0Var.s(M3);
                io0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                io0Var.draw(canvas);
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
        } else if (dm8Var != null && dm8Var.a1(view)) {
            float M4 = cn.M(30.0f);
            RectF rectF4 = hn8Var.k;
            RectF rectF5 = hn8Var.k;
            rectF4.set(0.0f, view.getY() + cn.M(1.0f), getWidth(), cn.M(20.0f) + getHeight());
            this.E3.rewind();
            this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.E3);
            io0 io0Var2 = this.Q1;
            if (io0Var2 != null) {
                io0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                io0Var2.t(M4, M4, M4, M4);
                io0Var2.setAlpha(255);
                io0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.J1 && this.F1 != null) {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-bm9Var.getMeasuredHeight())) - cn.M(18.0f));
            } else {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (lm8Var.getY() + (-(bm9Var2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - cn.M(18.0f));
                } else {
                    qm8 qm8Var = this.G0;
                    if (view == qm8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (lb5Var = this.k3) != null && !lb5Var.r) {
                        RecordingCanvas j2 = lb5Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(or2.f(0.2f, -16777216, -1));
                        j2.translate(qm8Var.getX(), qm8Var.getY());
                        view.draw(j2);
                        lb5Var.k();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 == null && getContext() != null) {
            vr2 vr2Var = new vr2(getContext(), this.l3);
            this.B1 = vr2Var;
            vr2Var.setOnClickListener(new sl8(this, (byte) 5));
            addView(this.B1, mgf.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        cb3 cb3Var = this.f0;
        dm8 dm8Var = new dm8(this, cn.X(getContext()), this, new lx0(cb3Var, (byte) 4));
        this.F1 = dm8Var;
        t04 editField = dm8Var.getEditField();
        editField.getClass();
        l04 l04Var = new l04(editField, (byte) 0);
        editField.x0 = l04Var;
        l04Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        l04 l04Var2 = new l04(editField, (byte) 1);
        editField.y0 = l04Var2;
        l04Var2.b = 5;
        l04Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new em8(this));
        setDelegate(this.F1);
        dm8 dm8Var2 = this.F1;
        dm8Var2.l6 = false;
        dm8Var2.m6 = true;
        if (this.s1.f) {
            dm8Var2.M1(false, false, false);
        } else {
            dm8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        dm8 dm8Var3 = this.F1;
        dm8Var3.n6 = true;
        addView(dm8Var3, mgf.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.O2(false);
        }
        this.F1.y3 = this.d2;
        u50 u50Var = this.q2;
        ((ArrayList) u50Var.g).add(this.G0);
        ((ArrayList) u50Var.g).add(this);
        if (this.E0) {
            this.F1.p1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        b32 b32Var = new b32(getContext(), cb3Var, this.l3, this.j3);
        this.G1 = b32Var;
        b32Var.setOnClickListener(new pl8(this, (byte) 2));
        addView(this.G1, mgf.e(57, 300, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        csb csbVar = new csb(getContext(), this.f0);
        this.N1 = csbVar;
        csbVar.setOnClickListener(new sl8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, mgf.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        qm8 qm8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(qm8Var.getWidth(), qm8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public upb getStoriesController() {
        return pq7.v1(this.g2).R1();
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
            sx7 sx7Var = new sx7(getContext(), this.l3);
            this.E1 = sx7Var;
            sx7Var.setOnClickListener(new sl8(this, (byte) 9));
            sx7 sx7Var2 = this.E1;
            fn6 fn6Var = fn6.Q;
            boolean z2 = true;
            if (fn6Var != null && fn6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            sx7Var2.b(z, false);
            sx7 sx7Var3 = this.E1;
            fn6 fn6Var2 = fn6.Q;
            if (fn6Var2 != null && !fn6Var2.J) {
                z2 = false;
            }
            sx7Var3.a(z2, false);
            addView(this.E1, mgf.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.D1 == null && getContext() != null) {
            this.C1 = new sb8(getContext(), this.g2);
            tb8 tb8Var = new tb8(getContext(), this.C1, this.l3);
            this.D1 = tb8Var;
            tb8Var.setOnClickListener(new sl8(this, (byte) 10));
            this.D1.setOnLongClickListener(new ul8(this, (byte) 1));
            addView(this.D1, mgf.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.C1, mgf.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
            i = 2131744112;
        } else {
            i = 2131743940;
        }
        textView2.setText(xo6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.M1 = textView3;
        textView3.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView4 = this.M1;
        int M = cn.M(40.0f);
        textView4.setBackground(l8c.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        anf.a(this.M1);
        this.M1.setText(xo6.M0(2131743939, null));
        this.M1.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
        this.K1.addView(imageView, mgf.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, mgf.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, mgf.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, mgf.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.F2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.F2.setTextColor(or2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(xo6.M0(2131743938, null));
        addView(this.F2, mgf.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        lm8 lm8Var = new lm8(this, getContext(), (byte) 0);
        this.A1 = lm8Var;
        lm8Var.setClickable(true);
        addView(this.A1, mgf.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        eb1 eb1Var = new eb1(this, getContext());
        this.j2 = eb1Var;
        eb1Var.setOnClickListener(new sl8(this, (byte) 8));
        this.A1.addView(this.j2, mgf.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        s22 s22Var = new s22((byte) 1, getContext(), false);
        this.f2 = s22Var;
        s22Var.setAvatarsTextSize(cn.M(18.0f));
        this.A1.addView(this.f2, mgf.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, mgf.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        eb1 eb1Var2 = this.j2;
        int M = cn.M(15.0f);
        int p = or2.p(-1, 120);
        eb1Var2.setBackground(l8c.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(l8c.L(or2.p(-1, 120), -cn.M(2.0f), -cn.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.s1.f) {
            boolean p = hwc.h(this.g2).p();
            cb3 cb3Var = this.f0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, xo6.M0(2131744337, null), false, cb3Var).setOnClickListener(new sl8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232184);
            drawable.setColorFilter(new PorterDuffColorFilter(or2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            zl8 zl8Var = new zl8(getContext().getDrawable(2131232396), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, xo6.M0(2131744337, null), false, cb3Var);
            c.setOnClickListener(new sl8(this, (byte) 13));
            c.setIcon(zl8Var);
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
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131743900, null));
        int i = l8c.A6;
        cb3 cb3Var = this.f0;
        n9c.X(textView, i, cb3Var);
        TextView textView2 = new TextView(getContext());
        anf.a(textView2);
        textView2.setText(xo6.M0(2131754183, null));
        int i2 = l8c.Bi;
        n9c.X(textView2, i2, cb3Var);
        textView2.setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), cn.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 15.0f);
        int M = cn.M(8.0f);
        int i3 = l8c.xi;
        int u0 = l8c.u0(i3, cb3Var);
        int p = or2.p(l8c.u0(i2, cb3Var), 30);
        l4a h0 = l8c.h0(M, M, M, M, u0, p, p);
        j9c M2 = n9c.M(i3);
        j9c g = n9c.g(i2, 30);
        textView2.setBackground(h0);
        n9c.j(textView2, h0, M2, g, cb3Var);
        textView2.setOnClickListener(new sl8(this, (byte) 6));
        linearLayout.addView(textView, mgf.o(-1, -2));
        linearLayout.addView(textView2, mgf.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, mgf.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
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
        String M0 = xo6.M0(i, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        if (u0()) {
            i2 = 2131751488;
        } else {
            i2 = 2131751411;
        }
        efVar.X = xo6.M0(i2, null);
        alertDialog$Builder.j(xo6.M0(2131751521, null), new pl8(this, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new qf8((byte) 7));
        ((cwb) this.u1).h(efVar);
        efVar.i();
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
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            dm8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((kl9) arrayList.get(i)).b(true);
                i++;
            } else {
                j38.f(this.g2).b(this, j38.V);
                j38.f(this.g2).b(this, j38.H2);
                j38.f(this.g2).b(this, j38.E5);
                j38.f(this.g2).b(this, j38.s3);
                j38.f(this.g2).b(this, j38.G5);
                j38.f(this.g2).b(this, j38.M5);
                j38.f(this.g2).b(this, j38.e3);
                j38.f(this.g2).b(this, j38.o3);
                j38.f(this.g2).b(this, j38.E);
                j38.e().b(this, j38.r4);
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
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            dm8Var.o1();
        }
        rn rnVar = this.S2;
        if (rnVar != null) {
            rnVar.o(this);
            this.S2 = null;
        }
        tn tnVar = this.Q2;
        if (tnVar != null) {
            tnVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((kl9) arrayList.get(i)).b(false);
                i++;
            } else {
                j38.f(this.g2).n(this, j38.V);
                j38.f(this.g2).n(this, j38.H2);
                j38.f(this.g2).n(this, j38.E5);
                j38.f(this.g2).n(this, j38.s3);
                j38.f(this.g2).n(this, j38.G5);
                j38.f(this.g2).n(this, j38.M5);
                j38.f(this.g2).n(this, j38.e3);
                j38.f(this.g2).n(this, j38.o3);
                j38.f(this.g2).n(this, j38.E);
                j38.e().n(this, j38.r4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), cn.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U1 = -1.0f;
        this.z2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        fn6 fn6Var;
        TLRPC.Peer l;
        long e = hwc.h(this.g2).e();
        int i = (this.f1 > 0L ? 1 : (this.f1 == 0L ? 0 : -1));
        lwb lwbVar = this.n0;
        if (i < 0) {
            fn6 fn6Var2 = lwbVar.E0;
            if (fn6Var2 != null && z) {
                TLRPC.Peer l2 = fn6Var2.l();
                TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
                if (lwbVar.E0.o() || hh2.w(14, N0)) {
                    if (l2 == null || this.f1 == km3.n(l2) || km3.n(l2) == hwc.h(this.g2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (lwbVar != null && (fn6Var = lwbVar.E0) != null && fn6Var.o()) {
            if (!z || (l = lwbVar.E0.l()) == null || this.f1 == km3.n(l) || km3.n(l) == e || this.f1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        u50 u50Var = this.q2;
        if (((iz) u50Var.e) != null) {
            if (((SurfaceView) u50Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    cn.A0((SurfaceView) u50Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) u50Var.f;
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
        qm8 qm8Var = this.G0;
        canvas.scale(i / qm8Var.getMeasuredWidth(), i2 / qm8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(utb utbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        fn8 fn8Var = this.u1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        wtb wtbVar = new wtb(context, i, this.f0);
        wtbVar.N0(utbVar);
        gu1 gu1Var = wtbVar.k1;
        if (gu1Var != null) {
            for (View view : gu1Var.getViewPages()) {
                if (view instanceof rtb) {
                    ((rtb) view).f(false);
                }
            }
        }
        wtbVar.H0(true);
        wtbVar.M1 = new ol8(this, storyItem, (byte) 1);
        ((cwb) fn8Var).h(wtbVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.g2 = i;
        this.w1 = pq7.v1(i).j0;
        this.O0.b = i;
        bm9 bm9Var = this.J1;
        if (bm9Var != null) {
            bm9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        bm9 bm9Var2 = this.V2;
        if (bm9Var2 != null) {
            bm9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(fn8 fn8Var) {
        this.u1 = fn8Var;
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
                kk7 kk7Var = this.z3;
                if (z) {
                    cn.r(kk7Var);
                    cn.h3(kk7Var, 250L);
                    return;
                }
                cn.r(kk7Var);
                lwb lwbVar = ((cwb) this.u1).d;
                lwbVar.o1 = true;
                lwbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            in inVar = this.I0;
            if (z) {
                inVar.w0();
                inVar.x0 = false;
            } else {
                inVar.v0(false);
                inVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        qm8 qm8Var = this.G0;
        float x2 = view.getX() + qm8Var.getX() + x;
        float y = view.getY() + qm8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        mpb mpbVar;
        lwb lwbVar = this.n0;
        if (lwbVar != null && (mpbVar = lwbVar.R0) != null && mpbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        TLRPC.User a2;
        if (u0() && (a2 = pq7.v1(this.g2).a2(Long.valueOf(this.n0.R0.d))) != null && a2.bot && a2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-cn.M(8.0f)) * this.H3;
        gn8 gn8Var = this.S0;
        gn8Var.setTranslationY(f2);
        gn8Var.setAlpha(1.0f - this.H3);
        float f3 = (-cn.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.H3);
        float f4 = (-cn.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.H3);
        float f5 = (-cn.M(8.0f)) * this.H3;
        b6 b6Var = this.c0;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.H3) * this.I2);
        lm8 lm8Var = this.A1;
        if (lm8Var != null) {
            lm8Var.setTranslationY(cn.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        xtb xtbVar = this.g0;
        if (xtbVar != null) {
            xtbVar.setTranslationY((-cn.M(8.0f)) * this.H3);
            xtbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        fn8 fn8Var = this.u1;
        if (fn8Var == null) {
            f = 0.0f;
        } else {
            f = ((cwb) fn8Var).d.Z;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        lm8 lm8Var2 = this.h0;
        if (lm8Var2 != null) {
            lm8Var2.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        lm8 lm8Var3 = this.t0;
        if (lm8Var3 != null) {
            lm8Var3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            dm8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(pm9 pm9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        in8 in8Var = this.s1;
        TL_stories.StoryItem storyItem = in8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && pm9Var == null) {
            V();
            this.w1.i0(this.f1, in8Var.a, null);
        } else if (pm9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(this.g2).r.get("❤");
            if (tL_availableReaction != null) {
                this.T2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = lm9.a();
                xz5 b = xz5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.c0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, in8Var.a, pm9.c(tL_availableReaction));
            }
        } else {
            V();
            this.w1.i0(this.f1, in8Var.a, pm9Var);
        }
        TL_stories.StoryItem storyItem2 = in8Var.a;
        lm8 lm8Var = this.h0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.i0.setReaction(pm9.d(reaction));
            lm8Var.setContentDescription(xo6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.i0.setReaction(null);
            lm8Var.setContentDescription(xo6.M0(2131754846, null));
            z2 = false;
        }
        if (this.h1 && z) {
            TL_stories.StoryItem storyItem3 = in8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = in8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = in8Var.a;
        sm9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        fn6 fn6Var;
        boolean z;
        if (this.r3 == null) {
            lwb lwbVar = this.n0;
            if (lwbVar != null && (fn6Var = lwbVar.E0) != null) {
                TLRPC.GroupCall groupCall = fn6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers O1 = pq7.v1(this.g2).O1(this.f1, true);
            this.r3 = O1;
            dm8 dm8Var = this.F1;
            if (dm8Var != null && O1 != null) {
                dm8Var.O2(true);
            }
        }
    }
}
