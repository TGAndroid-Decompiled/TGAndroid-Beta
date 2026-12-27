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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class fn8 extends b6b implements a38 {
    public static final int I3 = 0;
    public long A0;
    public hm8 A1;
    public os5 A2;
    public final go A3;
    public long B0;
    public nr2 B1;
    public final yu8 B2;
    public final go B3;
    public boolean C0;
    public ob8 C1;
    public boolean C2;
    public final go C3;
    public boolean D0;
    public pb8 D1;
    public fm8 D2;
    public float D3;
    public boolean E0;
    public ox7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public yl8 F1;
    public ac F2;
    public boolean F3;
    public final mm8 G0;
    public u22 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public ns5 H1;
    public bm8 H2;
    public float H3;
    public final gn I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public vl9 J1;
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
    public final km8 N0;
    public vrb N1;
    public boolean N2;
    public final t24 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public lla P0;
    public final eo0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final eo0 Q1;
    public rn Q2;
    public final je0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final cn8 S0;
    public int S1;
    public pn S2;
    public final wrb T0;
    public ValueAnimator T1;
    public boolean T2;
    public bsh U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public vl9 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public an8 X0;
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
    public final dn8 b1;
    public boolean b2;
    public int b3;
    public final b6 c0;
    public final i4a c1;
    public int c2;
    public int c3;
    public final tj9 d0;
    public ArrayList d1;
    public final int d2;
    public ml8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final ua3 f0;
    public long f1;
    public l22 f2;
    public boolean f3;
    public final qtb g0;
    public boolean g1;
    public int g2;
    public ta7 g3;
    public final hm8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public rpb i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public ns5 j0;
    public boolean j1;
    public ya1 j2;
    public final go0 j3;
    public ns5 k0;
    public boolean k1;
    public boolean k2;
    public final fb5 k3;
    public ns5 l0;
    public long l1;
    public float l2;
    public final xn0 l3;
    public int m0;
    public final float m1;
    public z61 m2;
    public opc m3;
    public final ewb n0;
    public int n1;
    public s n2;
    public uj1 n3;
    public final qm8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final tl8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final s50 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final pp r2;
    public TLRPC.TL_channels_sendAsPeers r3;
    public final LinearLayout s0;
    public final en8 s1;
    public final go s2;
    public final ml8 s3;
    public final hm8 t0;
    public final dr t1;
    public final go t2;
    public int t3;
    public hp u0;
    public bn8 u1;
    public float u2;
    public final ml8 u3;
    public hp v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public go w0;
    public npb w1;
    public boolean w2;
    public final ArrayList w3;
    public go x0;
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
    public final ak7 z3;

    public fn8(Context context, final ewb ewbVar, dn8 dn8Var, ua3 ua3Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        en8 en8Var = new en8(this);
        this.s1 = en8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new go(this);
        this.t2 = new go(this);
        yu8 yu8Var = new yu8();
        this.B2 = yu8Var;
        this.I2 = 1.0f;
        this.s3 = new ml8(this, (byte) 0);
        this.u3 = new ml8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new ak7(this, (byte) 7);
        this.A3 = new go(this);
        this.B3 = new go(this);
        this.C3 = new go(this);
        this.E3 = new Path();
        yu8Var.E = new zl8(this, (byte) 0);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.q2 = obj;
        this.r2 = new pp((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        gn gnVar = new gn(this, (byte) 4);
        this.I0 = gnVar;
        gnVar.E0 = false;
        gnVar.C1 = true;
        gnVar.y = true;
        gnVar.R(0);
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
        gnVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new je0((krd) null);
        this.n0 = ewbVar;
        this.b1 = dn8Var;
        this.t1 = dn8Var.g;
        this.w1 = kq7.w1(mfe.w0).S1();
        dn8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = ua3Var;
        setClipChildren(false);
        km8 km8Var = new km8(this, context, this.G0, ua3Var, ewbVar);
        this.N0 = km8Var;
        xn0 xn0Var = new xn0(0.8f, ord.De, ua3Var);
        this.l3 = xn0Var;
        bb5 bb5Var = new bb5();
        bb5Var.a(gr2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && pxa.e()) {
            fb5 fb5Var = new fb5(bb5Var);
            this.k3 = fb5Var;
            fb5Var.m(an.M(8.0f));
            bb5Var = fb5Var;
        } else {
            this.k3 = null;
        }
        ipe ipeVar = new ipe(this);
        go0 go0Var = new go0(bb5Var, bb5Var, bb5Var);
        go0Var.h = ipeVar;
        go0Var.i = this;
        this.j3 = go0Var;
        this.P1 = go0Var.c(this, xn0Var, false);
        eo0 c = go0Var.c(this, xn0Var, false);
        this.Q1 = c;
        c.v(an.M(32.0f));
        mm8 mm8Var = new mm8(this, context, dn8Var, ewbVar);
        this.G0 = mm8Var;
        mm8Var.setClipChildren(false);
        this.O0 = new t24(this.g2, mm8Var);
        mm8Var.addView(km8Var, tzg.c(-1.0f, -1));
        qm8 qm8Var = new qm8(this, getContext(), ewbVar.H, ewbVar, ua3Var);
        this.o0 = qm8Var;
        qm8Var.e0.setOnClickListener(new nl8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(dn8Var.m);
        int M = an.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new nl8(this, (byte) 2));
        imageView.setContentDescription(qo6.M0(2131745015, null));
        m6h.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(dn8Var.n);
        imageView2.setPadding(M, M, M, M);
        hm8 hm8Var = new hm8(this, getContext(), (byte) 1);
        this.t0 = hm8Var;
        hp hpVar = this.v0;
        if (hpVar != null) {
            hpVar.setCallback(hm8Var);
        }
        hm8Var.setWillNotDraw(false);
        hm8Var.setOnClickListener(new nl8(this, (byte) 3));
        hm8 hm8Var2 = new hm8(this, getContext(), (byte) 2);
        this.h0 = hm8Var2;
        hp hpVar2 = this.u0;
        if (hpVar2 != null) {
            hpVar2.setCallback(hm8Var2);
        }
        hm8Var2.setWillNotDraw(false);
        hm8Var2.setOnClickListener(new nl8(this, (byte) 4));
        hm8Var2.setOnLongClickListener(new u0(this, ewbVar, (byte) 6));
        rpb rpbVar = new rpb(context, dn8Var);
        this.i0 = rpbVar;
        rpbVar.setPadding(M, M, M, M);
        hm8Var2.addView(this.i0, tzg.e(40, 40, 3));
        hm8Var.addView(imageView2, tzg.e(40, 40, 3));
        m6h.b(hm8Var2, 0.3f, 5.0f);
        m6h.b(hm8Var, 0.3f, 5.0f);
        gnVar.C1 = true;
        gnVar.o0(mm8Var);
        i4a i4aVar = new i4a(10);
        this.c1 = i4aVar;
        mm8Var.setOutlineProvider(i4aVar);
        mm8Var.setClipToOutline(true);
        addView(mm8Var);
        cn8 cn8Var = new cn8(context, en8Var);
        this.S0 = cn8Var;
        cn8Var.setOnClickListener(new View.OnClickListener(this) {
            public final fn8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                ewb ewbVar2 = ewbVar;
                fn8 fn8Var = this.b;
                switch (b) {
                    case 0:
                        if (fn8Var.s1.h()) {
                            ewbVar2.T();
                            if (!ewb.G1) {
                                kq7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = fn8Var.c0;
                            if (!ewb.G1) {
                                i = 2131747948;
                            } else {
                                i = 2131743298;
                            }
                            b6Var.setContentDescription(qo6.M0(i, null));
                            return;
                        }
                        fn8Var.R0(true);
                        return;
                    default:
                        long j = mfe.h(fn8Var.g2).n;
                        long j2 = fn8Var.f1;
                        if (j == j2) {
                            Bundle i2 = de9.i(1, "type");
                            i2.putLong("dialog_id", fn8Var.f1);
                            ewbVar2.L(new xz6(i2, null));
                            return;
                        } else if (j2 > 0) {
                            ewbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            ewbVar2.L(rx1.ra(j2));
                            return;
                        }
                }
            }
        });
        mm8Var.addView(cn8Var, tzg.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, tzg.r(40, 40, 5));
        linearLayout.addView(hm8Var, tzg.r(40, 40, 5));
        linearLayout.addView(hm8Var2, tzg.r(40, 40, 5));
        addView(linearLayout, tzg.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(dn8Var.q);
        imageView3.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        imageView3.setBackground(ord.d0(-1, 1, -1));
        imageView3.setContentDescription(qo6.M0(2131754834, null));
        mm8Var.addView(imageView3, tzg.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(dn8Var.r);
        imageView4.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        imageView4.setBackground(ord.d0(-1, 1, -1));
        imageView4.setContentDescription(qo6.M0(2131754803, null));
        mm8Var.addView(imageView4, tzg.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new pw6(ewbVar, (byte) 15));
        imageView3.setOnClickListener(new hj(this, ua3Var, ewbVar, context, dn8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 24);
        this.c0 = b6Var;
        mm8Var.addView(b6Var, tzg.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.d0 = imageView5;
        imageView5.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.e0 = imageView6;
        imageView6.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
        imageView6.setImageDrawable(dn8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        qtb qtbVar = new qtb(context);
        this.g0 = qtbVar;
        qtbVar.setOnClickListener(new nl8(this, (byte) 0));
        mm8Var.addView(qtbVar, tzg.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final fn8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                ewb ewbVar2 = ewbVar;
                fn8 fn8Var = this.b;
                switch (b) {
                    case 0:
                        if (fn8Var.s1.h()) {
                            ewbVar2.T();
                            if (!ewb.G1) {
                                kq7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = fn8Var.c0;
                            if (!ewb.G1) {
                                i = 2131747948;
                            } else {
                                i = 2131743298;
                            }
                            b6Var2.setContentDescription(qo6.M0(i, null));
                            return;
                        }
                        fn8Var.R0(true);
                        return;
                    default:
                        long j = mfe.h(fn8Var.g2).n;
                        long j2 = fn8Var.f1;
                        if (j == j2) {
                            Bundle i2 = de9.i(1, "type");
                            i2.putLong("dialog_id", fn8Var.f1);
                            ewbVar2.L(new xz6(i2, null));
                            return;
                        } else if (j2 > 0) {
                            ewbVar2.L(ProfileActivity.m3(j2));
                            return;
                        } else {
                            ewbVar2.L(rx1.ra(j2));
                            return;
                        }
                }
            }
        });
        this.T0 = new wrb(this, dn8Var);
        mm8Var.addView(qm8Var, tzg.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        tl8 tl8Var = new tl8(this, context, ewbVar, ewbVar.w, view, frameLayout, ewbVar);
        this.p0 = tl8Var;
        mm8Var.addView(view, tzg.e(-1, 200, 87));
        mm8Var.addView(tl8Var, tzg.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        mm8Var.addView(frameLayout, tzg.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = an.M(20.0f);
        int p = gr2.p(-1, 100);
        b6Var.setBackground(ord.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = an.M(20.0f);
        int p2 = gr2.p(-1, 100);
        imageView3.setBackground(ord.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = an.M(20.0f);
        int p3 = gr2.p(-1, 100);
        imageView4.setBackground(ord.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = an.M(20.0f);
        int p4 = gr2.p(-1, 100);
        imageView.setBackground(ord.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = an.M(20.0f);
        int p5 = gr2.p(-1, 100);
        hm8Var2.setBackground(ord.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = an.M(20.0f);
        int p6 = gr2.p(-1, 100);
        hm8Var.setBackground(ord.h0(M7, M7, M7, M7, 0, p6, p6));
        zpd zpdVar = qm8Var.c0;
        View m = zpdVar.m(context);
        an.F2(m);
        addView(m);
        zpdVar.D = new lu1(this, (byte) 2);
        zpdVar.Q(this);
    }

    public static void K0(mpb mpbVar, ImageReceiver imageReceiver, String str) {
        if (mpbVar.s) {
            imageReceiver.X(null, null, oz5.g(mpbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Y(oz5.g(mpbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.g2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.s2.c;
        lma lmaVar = this.n0.x;
        if (lmaVar == null) {
            f = 0.0f;
        } else {
            f = lmaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        ewb ewbVar;
        if (!this.s1.f || (ewbVar = this.n0) == null || ewbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return ewbVar.E0.m();
    }

    public final boolean A0() {
        yl8 yl8Var = this.F1;
        if (yl8Var == null) {
            return false;
        }
        boolean z = yl8Var.r3;
        if (z) {
            yl8Var.n2();
        }
        an.i3(new ml8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        sl8 sl8Var;
        d01 d01Var;
        int i;
        long j2;
        kq7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = mfe.h(this.g2).e();
        TLRPC.Peer l = this.n0.E0.l();
        if (l != null) {
            e = dm3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = dm3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.o3;
        sl8 sl8Var2 = new sl8(this, (byte) 0);
        ua3 ua3Var = new ua3();
        d01 d01Var2 = new d01(1, (krd) ua3Var, context, false);
        d01Var2.D();
        d01Var2.x0 = false;
        LinearLayout j4 = de9.j(context, 1);
        d01Var2.Q = j4;
        int[] iArr = kq7.w1(i2).Z3;
        CharSequence k0 = vh7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j3;
            sl8Var = sl8Var2;
            d01Var = d01Var2;
            i = ((ao[]) spannable.getSpans(0, k0.length(), ao.class)).length + ((m24[]) spannable.getSpans(0, k0.length(), m24.class)).length;
        } else {
            j = j3;
            sl8Var = sl8Var2;
            d01Var = d01Var2;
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
        View z71Var = new z71(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        jm6 jm6Var = new jm6(i2, context, true);
        LinearLayout j5 = de9.j(context, 0);
        me meVar = new me(context, qo6.M0(2131748453, null), ua3Var);
        j5.addView(meVar, tzg.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        me meVar2 = new me(context, qo6.M0(2131748454, null), ua3Var);
        j5.addView(meVar2, tzg.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        me meVar3 = new me(context, qo6.M0(2131748455, null), ua3Var);
        j5.addView(meVar3, tzg.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        fs5 fs5Var = new fs5(context, ua3Var, r6);
        sl8 sl8Var3 = sl8Var;
        qhe[] qheVarArr = {new es5(jArr, z71Var, new hr2[1], obj, jm6Var, i2, meVar, meVar2, meVar3, fs5Var, new boolean[]{true}, (byte) 0)};
        jm6Var.set(obj);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = kq7.w1(i2).r4.c3.f();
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
        if (arrayList.isEmpty() || ((Integer) w50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        fs5Var.i0 = iArr5;
        fs5Var.setValue((int) jArr[0]);
        j4.addView(fs5Var, tzg.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        qheVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j4.addView(j5, tzg.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = ord.d5;
        TextView b = c9h.b(context, 20.0f, i10, true, ua3Var);
        de9.p(b, 17, null, 2131748450);
        j4.addView(b, tzg.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = c9h.b(context, 14.0f, i10, false, ua3Var);
        b2.setGravity(17);
        de9.q(null, null, 2131748451, new Object[]{r}, b2);
        j4.addView(b2, tzg.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j4.addView(jm6Var, tzg.t(-2, -2, 17, 42, 22, 42, 20));
        j4.addView(z71Var, tzg.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        d01Var.show();
        z71Var.setOnClickListener(new l75(sl8Var3, jArr, d01Var, (byte) 4));
    }

    public final void C0() {
        en8 en8Var = this.s1;
        if (en8Var.a == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.id = en8Var.a.id;
        tLMethod.peer = kq7.w1(this.g2).n1(this.f1);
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
        z61 z61Var = this.m2;
        z61Var.d1 = this.f1;
        z61Var.v0();
        this.m2.j0().setText(this.F1.getFieldText());
        ((vvb) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog U0 = kq7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new rx1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn8.F0(long):void");
    }

    public final void G0() {
        en8 en8Var = this.s1;
        TL_stories.StoryItem storyItem = en8Var.a;
        if ((storyItem == null && en8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = en8Var.f();
        boolean z = en8Var.e;
        if (f != null && f.exists()) {
            MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
            return;
        }
        P0();
    }

    public final void H0(android.net.Uri r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn8.H0(android.net.Uri):void");
    }

    public final void I0(long j, boolean z) {
        int i;
        int i2;
        en8 en8Var;
        if (this.o1 != z) {
            this.o1 = z;
            tj9 tj9Var = this.d0;
            int i3 = 0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    ewb ewbVar = ((vvb) this.u1).d;
                    ewbVar.o1 = true;
                    ewbVar.U();
                    ak7 ak7Var = this.z3;
                    an.r(ak7Var);
                    an.i3(ak7Var, 100L);
                }
                F0(j);
                X0();
                tj9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().u0(true, true);
                if (this.s1.a != null) {
                    mk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + en8Var.a.id + " " + en8Var.d());
                }
            } else {
                Z();
                tj9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                ewb ewbVar2 = ((vvb) this.u1).d;
                ewbVar2.L0 = false;
                ewbVar2.U();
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
                npb npbVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                fv6 fv6Var = npbVar.m;
                rpe rpeVar = (rpe) fv6Var.f(j2);
                if (rpeVar == null) {
                    rpeVar = new rpe(npbVar.a, j2, npbVar);
                    fv6Var.k(j2, rpeVar);
                }
                rpeVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            en8 en8Var = this.s1;
            en8Var.b = null;
            en8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.n0.T0;
        npb npbVar = this.w1;
        boolean z = true;
        if (peerStories != null) {
            npbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = npbVar.x(j);
        if (x == null) {
            x = npbVar.y(j);
        } else {
            z = false;
        }
        npbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cn8 cn8Var = this.S0;
        if (i >= 0) {
            if (this.g1 && !z2) {
                cn8Var.b.l(qo6.M0(2131745197, null), false);
                cn8Var.b.i(null);
                return;
            }
            TLRPC.User b2 = kq7.w1(this.g2).b2(Long.valueOf(j));
            if (b2 != null && b2.verified) {
                Drawable mutate = getContext().getDrawable(2131232833).mutate();
                mutate.setAlpha(255);
                kr2 kr2Var = new kr2(mutate, null);
                kr2Var.x = true;
                int M = an.M(16.0f);
                int M2 = an.M(16.0f);
                kr2Var.h = M;
                kr2Var.n = M2;
                cn8Var.b.i(kr2Var);
            } else {
                cn8Var.b.i(null);
            }
            if (b2 != null) {
                cn8Var.b.l(p24.m(an.E2(b03.p(b2)), cn8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            cn8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat O0 = kq7.w1(this.g2).O0(Long.valueOf(-j));
        xh0 xh0Var = cn8Var.b;
        xh0 xh0Var2 = cn8Var.b;
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        xh0Var.l(an.E2(str), false);
        if (O0 != null && O0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232833).mutate();
            mutate2.setAlpha(255);
            kr2 kr2Var2 = new kr2(mutate2, null);
            kr2Var2.x = true;
            int M3 = an.M(16.0f);
            int M4 = an.M(16.0f);
            kr2Var2.h = M3;
            kr2Var2.n = M4;
            xh0Var2.i(kr2Var2);
            return;
        }
        xh0Var2.i(null);
    }

    public final void M0(float f, float f2, lla llaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != llaVar) {
            this.P0 = llaVar;
            if (llaVar != null) {
                ImageReceiver imageReceiver = llaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    gn gnVar = this.I0;
                    gnVar.g0 = null;
                    gnVar.d1.setShader(null);
                    gnVar.t0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        en8 en8Var = this.s1;
        if (en8Var.a != null) {
            ewb ewbVar = this.n0;
            if (ewbVar.f != null) {
                String b = en8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    gx0 gx0Var = new gx0(this.f0, (byte) 5);
                    if (this.h1) {
                        chat = kq7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    }
                    if (kq7.w1(this.g2).r5() && ((!this.h1 && !zfe.C(this.f1)) || yg2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fm8 fm8Var = new fm8(this, ewbVar.f.getContext(), b, b, z2, gx0Var);
                    this.D2 = fm8Var;
                    fm8Var.c2 = true;
                    TL_stories.StoryItem storyItem = en8Var.a;
                    storyItem.dialogId = this.f1;
                    fm8Var.z2 = storyItem;
                    fm8Var.m2 = new bl3(this, (byte) 27);
                    ((vvb) this.u1).h(fm8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, qo6.M0(2131744299, null)), 500);
            }
        }
    }

    public final void O0() {
        mm8 mm8Var = this.G0;
        ua3 ua3Var = this.f0;
        new x51(mm8Var, ua3Var).t(qo6.M0(2131743282, null), ua3Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = qo6.M0(2131689472, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        dfVar.X = qo6.M0(2131746782, null);
        ((vvb) this.u1).h(dfVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            en8 en8Var = this.s1;
            if (en8Var.a != null) {
                this.W2 = z;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(en8Var.a);
                ewb ewbVar = ((vvb) this.u1).d;
                ewbVar.s1 = z;
                ewbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.X2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.V2.setTransitionProgress(this.X2);
                    ofFloat.addUpdateListener(new ql8(this, (byte) 1));
                    ofFloat.addListener(new vl8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(d93.g);
                    ofFloat.start();
                    return;
                }
                if (this.V2.getReactionsWindow() != null) {
                    this.V2.getReactionsWindow().e();
                }
                this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new wl8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.k0 == null) {
            ns5 ns5Var = new ns5(getContext(), 1);
            ns5Var.p(1.0f, -56.0f);
            this.k0 = ns5Var;
            ns5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
            this.G0.addView(this.k0, tzg.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        ns5 ns5Var2 = this.k0;
        if (z) {
            i = 2131744057;
        } else {
            i = 2131743907;
        }
        ns5Var2.v(qo6.M0(i, null));
        this.k0.y();
    }

    public final void S0() {
        String str;
        q51 K;
        if (this.k1) {
            return;
        }
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                kh6.j1(new hx0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            ewb ewbVar = this.n0;
            if (ewbVar != null) {
                ewbVar.n1 = true;
                ewbVar.U();
            }
            kq7.w1(this.g2).I0().a(this.f1, new sl8(this, (byte) 1));
            return;
        }
        yl8 yl8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        an.F3(i, yl8Var, null);
        oz0.APP_ERROR.a();
        if (this.f1 >= 0) {
            str = zfe.r(kq7.w1(this.g2).b2(Long.valueOf(this.f1)));
        } else {
            str = "";
        }
        boolean T3 = kq7.w1(this.g2).T3();
        ua3 ua3Var = this.f0;
        mm8 mm8Var = this.G0;
        if (T3) {
            K = new x51(mm8Var, ua3Var).Q(2131624228, 36, an.X2(qo6.a0(null, null, 2131743207, str)));
        } else {
            K = new x51(mm8Var, ua3Var).K(2131624228, an.X2(qo6.a0(null, null, 2131743207, str)), qo6.M0(2131743208, null), new ml8(this, (byte) 11));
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
        fn8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        ewb ewbVar = this.n0;
        ewbVar.getClass();
        if (j != 0 && storyItem != null) {
            ewb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        uvb uvbVar = ewbVar.r0;
        if (uvbVar != null && (currentPeerView = uvbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            q51 J = new x51(this.G0, this.f0).J(2131624029, qo6.M0(2131748122, null), qo6.M0(2131742998, null), 5000, false, new ml8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        kq7.w1(this.g2).s0(this.f1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g2;
        if (i > 0) {
            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            user = b2;
        } else {
            TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            user = O0;
        }
        an.i3(new mv0(this, kq7.w1(this.g2), j, !z, str, user), 200L);
    }

    public final void V() {
        rpb rpbVar = this.i0;
        rpbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new om(rpbVar, (byte) 1)).setDuration(150L).start();
        int M = an.M(8.0f);
        rpb rpbVar2 = new rpb(getContext(), this.b1);
        this.i0 = rpbVar2;
        rpbVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, tzg.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (!kq7.w1(this.g2).r5()) {
            return;
        }
        File f = this.s1.f();
        if (f != null && f.exists()) {
            fm8 fm8Var = this.D2;
            if (fm8Var != null) {
                fm8Var.dismiss();
            }
            an.i3(new ml8(this, (byte) 8), 120L);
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
        ofFloat.addUpdateListener(new ql8(this, (byte) 2));
        this.G3.addListener(new vl8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(d93.h);
        this.G3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (kq7.w1(this.g2).B2()) {
            i5.b(this.g2);
            return;
        }
        int i = pxa.Z;
        if (i > 0 && this.O2) {
            int i2 = i - 1;
            pxa.Z = i2;
            pxa.R(i2);
            df dfVar = new df(0, this.f0, getContext());
            dfVar.setTitle(qo6.M0(2131744338, null));
            dfVar.n(qo6.M0(2131744339, null));
            String M0 = qo6.M0(2131746309, null);
            pf pfVar = new pf(runnable, (byte) 15);
            dfVar.p0 = M0;
            dfVar.q0 = pfVar;
            String M02 = qo6.M0(2131752532, null);
            lf8 lf8Var = new lf8((byte) 8);
            dfVar.r0 = M02;
            dfVar.s0 = lf8Var;
            dfVar.show();
            return;
        }
        runnable.run();
    }

    public final void X0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn8.X0():void");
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
        cn8 cn8Var = this.S0;
        je0 je0Var = this.R0;
        if (i4 >= 0) {
            if (j == mfe.h(this.g2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.g1 = z5;
            TLRPC.User b2 = kq7.w1(this.g2).b2(Long.valueOf(this.f1));
            TL_account.RequirementToContact T2 = kq7.w1(this.g2).T2(this.f1);
            if (!mfe.h(this.g2).p() && (T2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.j1 = z6;
            this.l1 = dm3.j(T2);
            je0Var.q(b2);
            cn8Var.a.getImageReceiver().T(b2, je0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (!this.w1.g(j)) {
                boolean z7 = a41.a;
            } else {
                this.f3 = true;
            }
            TLRPC.Chat O0 = kq7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = yg2.V(O0);
            this.i1 = !V;
            if (!V && kq7.w1(this.g2).P0(-this.f1) == null) {
                at7.b0(this.g2).I0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.i1 && !yg2.q(O0)) {
                z = true;
            } else {
                z = false;
            }
            this.j1 = z;
            this.l1 = kq7.w1(this.g2).Q1(this.f1);
            je0Var.p(O0);
            cn8Var.a.getImageReceiver().T(O0, je0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            npb npbVar = this.w1;
            long j2 = this.f1;
            fv6 fv6Var = npbVar.m;
            rpe rpeVar = (rpe) fv6Var.f(j2);
            if (rpeVar == null) {
                rpeVar = new rpe(npbVar.a, j2, npbVar);
                fv6Var.k(j2, rpeVar);
            }
            rpeVar.b(true);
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
        mm8 mm8Var = this.G0;
        ewb ewbVar = this.n0;
        int i5 = 8;
        en8 en8Var = this.s1;
        if (z8) {
            l0();
            if (this.F1 == null && (this.i1 || en8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                TLRPC.Chat O02 = kq7.w1(this.g2).O0(Long.valueOf(-this.f1));
                yl8 yl8Var = this.F1;
                if (en8Var.f || (!u0() && this.i1 && (yg2.q(O02) || yg2.s0(O02)))) {
                    i5 = 0;
                }
                yl8Var.setVisibility(i5);
                yl8 yl8Var2 = this.F1;
                boolean z9 = en8Var.f;
                p0(true);
                yl8Var2.a2(z9);
                yl8 yl8Var3 = this.F1;
                if (en8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                yl8Var3.h2(z4, true);
                o04 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = en8Var.a;
                ewbVar.getClass();
                editField.setText(ewb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(O02, null);
            }
            hp hpVar = this.u0;
            ua3 ua3Var = this.f0;
            if (hpVar == null) {
                hp hpVar2 = new hp(false, false, false);
                this.u0 = hpVar2;
                hm8 hm8Var = this.h0;
                hpVar2.setCallback(hm8Var);
                this.u0.u(ua3Var.h(ord.A6));
                this.u0.w(an.M(14.0f));
                this.w0 = new go(hm8Var);
            }
            hm8 hm8Var2 = this.t0;
            if (hm8Var2 != null && this.v0 == null) {
                hp hpVar3 = new hp(false, false, false);
                this.v0 = hpVar3;
                hpVar3.setCallback(hm8Var2);
                this.v0.u(ua3Var.h(ord.A6));
                this.v0.w(an.M(14.0f));
                this.x0 = new go(hm8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            mm8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z10 = en8Var.f;
            hm8 hm8Var3 = this.A1;
            if (z10) {
                hm8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                hm8Var3.setVisibility(0);
                yl8 yl8Var4 = this.F1;
                if (yl8Var4 != null) {
                    yl8Var4.setVisibility(8);
                }
            }
            yl8 yl8Var5 = this.F1;
            if (yl8Var5 != null) {
                boolean z11 = en8Var.f;
                p0(true);
                yl8Var5.a2(z11);
                yl8 yl8Var6 = this.F1;
                if (en8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yl8Var6.h2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(ewbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (ewbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (ewbVar.S0 < ((Integer) w50.g(1, this.d1)).intValue()) {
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
            mm8Var.invalidate();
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
                if ((this.j1 && !en8Var.f) || this.k1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            vrb vrbVar = this.N1;
            if (vrbVar != null) {
                vrbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            yl8 yl8Var7 = this.F1;
            if (yl8Var7 != null) {
                if (!u0() && !zfe.C(this.f1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                yl8Var7.setVisibility(i2);
                yl8 yl8Var8 = this.F1;
                boolean z12 = en8Var.f;
                p0(true);
                yl8Var8.a2(z12);
                yl8 yl8Var9 = this.F1;
                if (en8Var.f && !p0(true) && (this.Z1 || this.F1.a1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yl8Var9.h2(z2, true);
                o04 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = en8Var.a;
                ewbVar.getClass();
                editField2.setText(ewb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                TLRPC.UserFull c2 = kq7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.J2(null, c2);
                } else {
                    kq7.w1(this.g2).k3(kq7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            hm8 hm8Var4 = this.A1;
            if (hm8Var4 != null) {
                hm8Var4.setVisibility(8);
            }
            mm8Var.invalidate();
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
                textView.setText(qo6.M0(2131748462, null));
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
            textView.setText(qo6.M0(i, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(qo6.M0(2131743942, null));
        }
    }

    public final void Z() {
        qm8 qm8Var = this.o0;
        if (qm8Var.c0.w()) {
            qm8Var.c0.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.d1;
        ewb ewbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((mpb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == ewbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(ewbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (ewbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (ewbVar.S0 < ((Integer) w50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = ewbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !ewbVar.Q0 && (peerStories = this.Y0) != null && peerStories.max_read_id > 0) {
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
            ((vvb) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var != null && this.g3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(ewb.E1 - 0.2f) < 0.05f) {
                    this.h3.setSubtext(qo6.M0(2131743020, null));
                } else if (Math.abs(ewb.E1 - 0.5f) < 0.05f) {
                    this.h3.setSubtext(qo6.M0(2131743022, null));
                } else if (Math.abs(ewb.E1 - 1.0f) < 0.05f) {
                    this.h3.setSubtext(qo6.M0(2131743023, null));
                } else if (Math.abs(ewb.E1 - 1.5f) < 0.05f) {
                    this.h3.setSubtext(qo6.M0(2131743024, null));
                } else {
                    int i = (Math.abs(ewb.E1 - 2.0f) > 0.05f ? 1 : (Math.abs(ewb.E1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.h3;
                    if (i < 0) {
                        c8Var2.setSubtext(qo6.M0(2131743021, null));
                    } else {
                        c8Var2.setSubtext(qo6.a0(null, null, 2131743025, c8b.a(ewb.E1).concat("x")));
                    }
                }
            }
            this.g3.I0(z, ewb.E1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.F1 != null && this.J2 && this.E0) {
            ml8 ml8Var = this.s3;
            an.r(ml8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.w1.B;
            this.F1.R(true);
            boolean z2 = this.j1;
            en8 en8Var = this.s1;
            if ((z2 && !en8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
            } else if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(wib.b1(qo6.a0(null, null, 2131743375, qo6.E(this.l1, ','))), z);
            } else {
                if (!en8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.O2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = qo6.a0(null, null, 2131744341, String.format(locale, "%02d:%02d", 99, 99));
                        this.F1.setEnabled(true);
                        int i5 = ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.F1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.F1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.F1.getEditField().getMeasuredWidth() ? 0 : -1));
                        yl8 yl8Var = this.F1;
                        if (i5 >= 0) {
                            String a02 = qo6.a0(null, null, 2131744341, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            yl8Var.e = a02;
                            yl8Var.f = format;
                            yl8Var.F2(z);
                        } else {
                            yl8Var.c2(qo6.a0(null, null, 2131744342, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        an.i3(ml8Var, 1000L);
                        return;
                    }
                }
                this.O2 = false;
                this.F1.setEnabled(true);
                boolean z3 = en8Var.f;
                yl8 yl8Var2 = this.F1;
                if (z3) {
                    long starsPrice = yl8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    yl8 yl8Var3 = this.F1;
                    if (i6 > 0) {
                        yl8Var3.c2(wib.h1(false, qo6.a0(null, null, 2131751927, qo6.E((int) starsPrice, ',')), this.F1.r7), z);
                        hr2 hr2Var = this.F1.r7[0];
                        if (hr2Var != null) {
                            hr2Var.K = 0.9f;
                            return;
                        }
                        return;
                    }
                    yl8Var3.c2(qo6.M0(2131751928, null), z);
                    return;
                }
                if (this.i1) {
                    i = 2131745812;
                } else {
                    i = 2131745817;
                }
                yl8Var2.c2(qo6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        fpb fpbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        ewb ewbVar = this.n0;
        if (ewbVar.Q0) {
            if (!ewbVar.V0) {
                arrayList.add(ewbVar.W0);
            }
        } else {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (fpbVar = ewbVar.R0) != null) {
                if (fpbVar instanceof zob) {
                    arrayList3.clear();
                    ArrayList E = kq7.w1(this.g2).S1().E(this.f1);
                    String str = ((zob) ewbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            mpb mpbVar = (mpb) E.get(i2);
                            urb urbVar = mpbVar.c;
                            if (urbVar != null && !urbVar.g && TextUtils.equals(urbVar.K0, str)) {
                                arrayList3.add(mpbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    vh7 f = ewbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (ewbVar.R0 != null) {
                while (i < ewbVar.R0.i.size()) {
                    arrayList.add(((vh7) ewbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = ewbVar.T0;
                if (peerStories != null && dm3.n(peerStories.peer) == this.f1) {
                    x = ewbVar.T0;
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
                vl9 vl9Var = this.V2;
                if (i > 0) {
                    an.x1(vl9Var.getReactionsWindow().c);
                    return true;
                }
                vl9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        km8 km8Var = this.N0;
        if (km8Var != null) {
            ns5 ns5Var = km8Var.c;
            if (ns5Var != null) {
                ns5Var.f(true);
                km8Var.c = null;
            }
            km8Var.b = null;
            km8Var.invalidate();
            km8Var.b(false);
        }
        qm8 qm8Var = this.o0;
        if (qm8Var.c0.w()) {
            qm8Var.c0.e(false);
            return true;
        }
        ns5 ns5Var2 = this.j0;
        if (ns5Var2 != null) {
            ns5Var2.f(true);
        }
        ns5 ns5Var3 = this.k0;
        if (ns5Var3 != null) {
            ns5Var3.f(true);
        }
        os5 os5Var = this.A2;
        if (os5Var != null) {
            os5Var.a();
        }
        an8 an8Var = this.X0;
        if (an8Var != null && an8Var.a) {
            an8Var.a();
            return true;
        }
        yl8 yl8Var = this.F1;
        if (yl8Var != null && yl8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            df dfVar = alertDialog$Builder.a;
            if (z) {
                dfVar.V = qo6.M0(2131751318, null);
                dfVar.X = qo6.M0(2131751319, null);
            } else {
                dfVar.V = qo6.M0(2131751315, null);
                dfVar.X = qo6.M0(2131751316, null);
            }
            alertDialog$Builder.j(qo6.M0(2131751317, null), new kl8(this, (byte) 1));
            alertDialog$Builder.g(qo6.M0(2131751694, null), null);
            ((vvb) this.u1).h(dfVar);
            return true;
        }
        vl9 vl9Var2 = this.J1;
        if (vl9Var2 != null && vl9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        yl8 yl8Var2 = this.F1;
        if (yl8Var2 != null && yl8Var2.Z0()) {
            int i2 = this.c2;
            yl8 yl8Var3 = this.F1;
            if (i2 > 0) {
                an.x1(yl8Var3.getEmojiView());
                return true;
            }
            yl8Var3.R0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= an.M(20.0f)) {
            yl8 yl8Var4 = this.F1;
            if (yl8Var4 != null) {
                long j = this.f1;
                TL_stories.StoryItem storyItem = this.s1.a;
                Editable editText = yl8Var4.getEditText();
                this.n0.getClass();
                ewb.N(j, storyItem, editText);
            }
            an.x1(this.F1);
            return true;
        } else if (qm8Var.getVisibility() != 0 || qm8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            qm8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        l22 l22Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        en8 en8Var = this.s1;
        TL_stories.StoryItem storyItem = en8Var.a;
        if (storyItem == null) {
            storyItem = en8Var.c;
        }
        boolean z5 = this.h1;
        if (z5 || this.g1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                ewb ewbVar = this.n0;
                hm8 hm8Var = this.h0;
                if (z5) {
                    if (storyViews == null) {
                        storyViews = new TL_stories.TL_storyViews();
                        storyItem.views = storyViews;
                    }
                    if (storyViews.views_count <= 0) {
                        storyViews.views_count = 1;
                    }
                    hp hpVar = this.v0;
                    if (hpVar != null && (i2 = storyViews.forwards_count) > 0) {
                        String num = Integer.toString(i2);
                        if (z && this.z0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        hpVar.t(num, z4, true);
                        this.z0 = true;
                    } else {
                        this.z0 = false;
                    }
                    int i3 = storyItem.views.reactions_count;
                    if (i3 > 0) {
                        hp hpVar2 = this.u0;
                        String num2 = Integer.toString(i3);
                        if (z && this.y0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        hpVar2.t(num2, z3, true);
                        this.y0 = true;
                        z2 = true;
                    } else {
                        this.y0 = false;
                        z2 = false;
                    }
                    float f4 = 0.0f;
                    if (!z) {
                        go goVar = this.w0;
                        if (z2) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        goVar.f(true, f2);
                        go goVar2 = this.x0;
                        if (goVar2 != null) {
                            if (this.z0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            goVar2.f(true, f3);
                        }
                    }
                    TLRPC.Chat O0 = kq7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    if ((!this.i1 || (!yg2.q(O0) && !yg2.s0(O0))) && storyItem.views.views_count > 0) {
                        TextView textView = this.e2;
                        if (ewbVar.R0 == null) {
                            M02 = qo6.M0(2131747692, null);
                        } else {
                            M02 = qo6.M0(2131747691, null);
                        }
                        textView.setText(M02);
                        this.e2.setTranslationX(an.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new hr2(2131231192, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) an.p0(storyItem.views.views_count, 0));
                        this.e2.setText(spannableStringBuilder);
                    } else {
                        this.e2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = hm8Var.getLayoutParams();
                    float M = an.M(40.0f);
                    if (this.y0) {
                        f = this.u0.d + an.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = an.M(40.0f) + hm8Var.getLayoutParams().width;
                    hm8 hm8Var2 = this.t0;
                    if (hm8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = hm8Var2.getLayoutParams();
                        float M2 = an.M(40.0f);
                        if (this.z0) {
                            f4 = this.v0.d + an.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += hm8Var2.getLayoutParams().width;
                        hm8Var2.requestLayout();
                    }
                    this.A1.requestLayout();
                    hm8Var.requestLayout();
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = en8Var.a;
                    km8 km8Var = this.N0;
                    if (storyItem2 == null) {
                        km8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < km8Var.getChildCount(); i4++) {
                        if (km8Var.getChildAt(i4) instanceof ttb) {
                            ((ttb) km8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject f22 = kq7.w1(this.g2).f2(storyItem.views.recent_viewers.get(i6).longValue());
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
                        l22Var = this.f2;
                        if (i8 >= i) {
                            break;
                        }
                        l22Var.b(i8, this.g2, null);
                        i8++;
                    }
                    l22Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        hr2 hr2Var = new hr2(2131231994, 0);
                        hr2Var.y = -53704;
                        hr2Var.n = an.M(0.2f);
                        spannableStringBuilder2.setSpan(hr2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        hr2 hr2Var2 = new hr2(2131231985, 0);
                        hr2Var2.y = -14161823;
                        hr2Var2.n = an.M(0.2f);
                        spannableStringBuilder2.setSpan(hr2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder2);
                    l22 l22Var2 = this.f2;
                    if (i7 == 0) {
                        l22Var2.setVisibility(8);
                        this.e2.setTranslationX(an.M(16.0f));
                    } else {
                        l22Var2.setVisibility(0);
                        this.e2.setTranslationX(an.M(10.0f) + xr1.i(i7, 1, an.M(20.0f), an.M(24.0f) + an.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                } else {
                    TextView textView2 = this.e2;
                    if (ewbVar.R0 == null) {
                        M0 = qo6.M0(2131747692, null);
                    } else {
                        M0 = qo6.M0(2131747691, null);
                    }
                    textView2.setText(M0);
                    this.e2.setTranslationX(an.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                }
                hm8Var.getLayoutParams().width = an.M(40.0f);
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
            z61 z61Var = new z61(this, getContext(), this.f0);
            this.m2 = z61Var;
            z61Var.g3 = new dm8(this);
            z61Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            z61 z61Var2 = this.m2;
            z61Var2.a1 = true;
            z61Var2.v0();
            z61 z61Var3 = this.m2;
            z61Var3.b1 = new em8(this);
            z61Var3.j0().setText(this.F1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        yl8 yl8Var;
        float heightWithTopView;
        float f5;
        float f6;
        float f7;
        float M;
        int i;
        float f8;
        float f9;
        int i2;
        hm8 hm8Var;
        ImageView imageView;
        qm8 qm8Var;
        hm8 hm8Var2;
        boolean z2;
        float f10;
        vl9 vl9Var;
        float f11;
        int i3;
        float f12;
        fn8 fn8Var;
        float f13;
        float f14 = ((vvb) this.u1).d.Z;
        if (this.p2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        go goVar = this.s2;
        goVar.f(false, f);
        int i4 = this.X1;
        if (i4 != 0 && this.Y1) {
            f2 = x0h.a(this.l2 / i4, 0.0f, 1.0f);
        } else if (this.Z1) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        go goVar2 = this.A3;
        float f15 = goVar2.c;
        go goVar3 = this.B3;
        float f16 = goVar3.c;
        go goVar4 = this.C3;
        float f17 = goVar4.c;
        if (this.k2) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        goVar2.f(false, f3);
        if (!this.M2) {
            yl8 yl8Var2 = this.F1;
            if (yl8Var2 != null && !TextUtils.isEmpty(yl8Var2.getFieldText())) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            goVar3.f(false, f13);
        }
        yl8 yl8Var3 = this.F1;
        if (yl8Var3 != null && yl8Var3.r4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        goVar4.f(false, f4);
        final yl8 yl8Var4 = this.F1;
        if (yl8Var4 != null) {
            fn8 fn8Var2 = yl8Var4.E9;
            int backgroundTop = yl8Var4.getBackgroundTop();
            int i5 = yl8Var4.B9;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (yl8Var4.L2 + i5) - backgroundTop;
                yl8Var4.setAnimatedTop(i6);
                fn8Var = fn8Var2;
                fn8Var.z2 = true;
                ValueAnimator valueAnimator = fn8Var.I1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    fn8Var.I1.cancel();
                }
                View view = yl8Var4.y2;
                if (view != null && view.getVisibility() == 0) {
                    yl8Var4.y2.setTranslationY(((1.0f - yl8Var4.getTopViewEnterProgress()) * yl8Var4.y2.getLayoutParams().height) + yl8Var4.L2);
                }
                fn8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                fn8Var.I1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        yl8 yl8Var5 = yl8Var4;
                        switch (b) {
                            case 0:
                                yl8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                fn8 fn8Var3 = yl8Var5.E9;
                                fn8Var3.z2 = true;
                                fn8Var3.invalidate();
                                yl8Var5.invalidate();
                                return;
                            default:
                                yl8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                fn8Var.I1.addListener(new j58(yl8Var4, (byte) 8));
                fn8Var.I1.setDuration(250L);
                fn8Var.I1.setInterpolator(ye2.V);
                fn8Var.I1.start();
                yl8Var4.B9 = 0;
            } else {
                fn8Var = fn8Var2;
            }
            if (yl8Var4.f4) {
                float scrollY = (yl8Var4.D9 - yl8Var4.I0.getScrollY()) + (yl8Var4.C9 - yl8Var4.I0.getMeasuredHeight());
                p02 p02Var = yl8Var4.I0;
                p02Var.setOffsetY(p02Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yl8Var4.I0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        yl8 yl8Var5 = yl8Var4;
                        switch (b) {
                            case 0:
                                yl8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                fn8 fn8Var3 = yl8Var5.E9;
                                fn8Var3.z2 = true;
                                fn8Var3.invalidate();
                                yl8Var5.invalidate();
                                return;
                            default:
                                yl8Var5.I0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = yl8Var4.A9;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                yl8Var4.A9 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(ye2.V);
                ofFloat2.start();
                yl8Var4.f4 = false;
                fn8Var.d1();
            }
            yl8Var4.getMeasuredHeight();
        }
        yl8 yl8Var5 = this.F1;
        if (yl8Var5 != null && yl8Var5.Z0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.b2;
        Paint paint = this.R1;
        if (z3) {
            paint.setColor(gr2.f(this.U1, -14933463, ord.q1(0.44f, -16777216)));
            paint.setAlpha((int) ((1.0f - this.H3) * kl4.h(1.0f, this.V1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(gr2.p(-16777216, (int) ((1.0f - this.H3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.z2;
        ewb ewbVar = this.n0;
        if (z4 || this.D3 != ewbVar.h0 || goVar.c != this.u2 || this.W1 != this.l2 || f2 != this.U1 || f14 != this.V1 || f15 != goVar2.c || z || f17 != goVar4.c || f16 != goVar3.c) {
            this.z2 = false;
            this.W1 = this.l2;
            int i7 = (goVar.c > this.u2 ? 1 : (goVar.c == this.u2 ? 0 : -1));
            mm8 mm8Var = this.G0;
            if (i7 != 0) {
                mm8Var.invalidate();
            }
            if (f14 != 0.0f) {
                mm8Var.setLayerType(2, null);
            } else {
                mm8Var.setLayerType(0, null);
            }
            this.u2 = goVar.c;
            this.V1 = f14;
            this.U1 = f2;
            this.D3 = ewbVar.h0;
            float height = this.l2 - (getHeight() - mm8Var.getBottom());
            if (this.F1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = yl8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.S1 - (getHeight() - mm8Var.getBottom());
            yl8 yl8Var6 = this.F1;
            if (yl8Var6 == null) {
                f6 = 0.0f;
            } else {
                float heightWithTopView2 = yl8Var6.getHeightWithTopView();
                if (this.Z1) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                f6 = heightWithTopView2 * f5;
            }
            float max2 = Math.max(0.0f, height2 + f6);
            yl8 yl8Var7 = this.F1;
            if (yl8Var7 != null) {
                if (this.H1 != null) {
                    ImageView suggestButton = yl8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.H1.q(1.0f, -(an.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.H1.setTranslationY(-((getHeight() - this.F1.getY()) + an.M(6.0f)));
                }
                o04 editField = this.F1.getEditField();
                iqa senderSelectView = this.F1.getSenderSelectView();
                if (editField != null) {
                    f7 = 6.0f;
                    f12 = 1.0f;
                    float V1 = an.V1(0.88f, 1.0f, f2);
                    editField.setScaleX(V1);
                    editField.setScaleY(V1);
                } else {
                    f7 = 6.0f;
                    f12 = 1.0f;
                }
                if (senderSelectView != null) {
                    float V12 = an.V1(0.8f, f12, f2);
                    senderSelectView.setScaleX(V12);
                    senderSelectView.setScaleY(V12);
                    senderSelectView.setTranslationY(an.Y1(f2, -an.M(2.0f), 0));
                }
            } else {
                f7 = 6.0f;
            }
            if (this.b2) {
                M = 0.0f;
            } else {
                M = an.M(58.0f) * (1.0f - f2);
            }
            float max3 = Math.max(0.0f, M + max);
            if (!this.b2 && !this.Z1) {
                i = an.M(58.0f);
            } else {
                i = 0;
            }
            float max4 = Math.max(0.0f, max2 + i);
            float M2 = (an.M(f7) * f2) + max3;
            tl8 tl8Var = this.p0;
            cw cwVar = tl8Var.c;
            tl8Var.O = M2;
            if (Math.abs(tl8Var.P - max4) > 0.1f) {
                tl8Var.P = max4;
                f8 = 0.8f;
                i2 = 0;
                f9 = 8.0f;
                cwVar.setPadding(an.M(8.0f), Math.max(0, ((int) max4) - cwVar.getTop()) + an.M(7.5f), an.M(8.0f), an.M(7.5f));
                if (!cwVar.canScrollVertically(1)) {
                    tl8Var.d.g1(0, an.M(100.0f));
                }
            } else {
                f8 = 0.8f;
                f9 = 8.0f;
                i2 = 0;
            }
            tl8Var.setTranslationY(-tl8Var.O);
            tl8Var.invalidate();
            zm6 zm6Var = ewbVar.H0;
            if (zm6Var != null) {
                zm6Var.setKeyboardOffset(max);
            }
            vl9 vl9Var2 = this.J1;
            en8 en8Var = this.s1;
            if (vl9Var2 != null) {
                if (this.U1 > 0.0f && (en8Var == null || !en8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                vl9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                hm8Var = this.t0;
                imageView = this.r0;
                qm8Var = this.o0;
                hm8Var2 = this.h0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.A1 && childAt.getTag(2131296593) == null && childAt != qm8Var.c0.m(getContext())) {
                    yl8 yl8Var8 = this.F1;
                    if (yl8Var8 != null && childAt == yl8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.F1.getEmojiView().getMeasuredHeight() - this.l2);
                    } else if (childAt instanceof os5) {
                        os5 os5Var = (os5) childAt;
                        View view2 = os5Var.c;
                        if (view2 != null) {
                            os5Var.d(view2);
                        }
                    } else if (childAt != this.n2 && childAt != mm8Var && childAt != imageView && childAt != this.s0 && childAt != hm8Var && childAt != this.A2 && childAt != this.H1 && childAt != hm8Var2 && ((vl9Var = this.V2) == null || vl9Var.getReactionsWindow() == null || childAt != this.V2.getReactionsWindow().c)) {
                        float f18 = this.U1;
                        f18 = (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) ? 0.0f : 0.0f;
                        float f19 = 1.0f - f18;
                        float M3 = (((((-this.o2) * f19) - (an.M(7.0f) * f18)) - this.l2) - (an.M(f9) * f19)) - (an.M(20.0f) * ewbVar.h0);
                        if (childAt == this.B1 || childAt == this.D1 || childAt == this.E1 || childAt == this.C1) {
                            M3 += this.l2;
                        }
                        if (this.b2) {
                            f11 = (1.0f - this.V1) * hideInterfaceAlpha;
                        } else {
                            f11 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.F2) {
                            M3 = ewbVar.h0 * (-an.M(20.0f));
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
                            float f20 = (1.0f - goVar3.c) * (1.0f - f17) * (1.0f - goVar2.c) * this.U1;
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
                            yl8 yl8Var9 = this.F1;
                            if (yl8Var9 == null || childAt != yl8Var9.G2) {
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
            hm8Var2.setAlpha((1.0f - this.H3) * f24);
            if (hm8Var != null) {
                hm8Var.setAlpha((1.0f - this.H3) * f24);
            }
            for (int i9 = 0; i9 < mm8Var.getChildCount(); i9++) {
                View childAt2 = mm8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.q0) {
                    cn8 cn8Var = this.S0;
                    b6 b6Var = this.c0;
                    if (childAt2 != cn8Var && childAt2 != this.a0 && childAt2 != this.b0 && childAt2 != b6Var && childAt2 != this.A1 && childAt2 != qm8Var && childAt2 != this.g0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f10 = this.I2;
                        } else {
                            f10 = 1.0f;
                        }
                        float f25 = this.H3;
                        if (childAt2 == qm8Var) {
                            childAt2.setAlpha((1.0f - f25) * f10 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f25) * f10 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.F1 != null) {
                float M4 = an.M(40.0f);
                if (!en8Var.f) {
                    if (this.w2) {
                        M4 += an.M(46.0f);
                    }
                    if (this.x2 && this.h1) {
                        M4 += an.M(46.0f);
                    }
                    if (hm8Var2.getVisibility() == 0) {
                        M4 = (M4 - an.M(40.0f)) + hm8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = an.M(46.0f);
                    M4 = an.M(46.0f);
                    ox7 ox7Var = this.E1;
                    if (ox7Var != null && ox7Var.getVisibility() == 0) {
                        M4 += an.M(46.0f);
                    }
                    f23 = M5;
                }
                yl8 yl8Var10 = this.F1;
                float f26 = -an.M(10.0f);
                float f27 = -(an.M(10.0f) + M4 + f23);
                float f28 = this.U1;
                if ((this.w2 || this.i1) && !en8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yl8Var10.Y1(f26, f27, f28, z2);
                if (this.F1.getEmojiView() != null) {
                    this.F1.getEmojiView().setAlpha(this.U1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        ym6 ym6Var;
        boolean z;
        int i3 = e38.E5;
        long j = 0;
        ewb ewbVar = this.n0;
        boolean z2 = false;
        if (i != i3 && (i != e38.G5 || ewbVar.R0 != objArr[0])) {
            if (i == e38.s3) {
                W0(false);
                return;
            } else if (i == e38.r4) {
                this.o0.e0.invalidate();
                return;
            } else if (i == e38.M5) {
                b0(true);
                return;
            } else if (i == e38.e3) {
                xz n = kq7.w1(this.g2).S1().n();
                if (n != null && n.a(this.g2, 1) && this.u1 != null) {
                    hx0 hx0Var = new hx0(this, (byte) 9);
                    Context X = an.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    ((vvb) this.u1).h(new kh6(n.b(), this.g2, null, X, hx0Var));
                    return;
                }
                return;
            } else if (i == e38.o3) {
                TL_account.RequirementToContact T2 = kq7.w1(this.g2).T2(this.f1);
                if (this.f1 >= 0 && !mfe.h(this.g2).p() && (T2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.j1 != z || this.l1 != dm3.j(T2)) {
                    this.j1 = z;
                    this.l1 = dm3.j(T2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == e38.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.f1 == (-((TLRPC.ChatFull) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == e38.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (ewbVar != null && (ym6Var = ewbVar.E0) != null && ym6Var.j() == longValue) {
                    W0(false);
                    yl8 yl8Var = this.F1;
                    if (yl8Var != null) {
                        yl8Var.R(true);
                        this.F1.O2(true);
                        b0(true);
                    }
                    tl8 tl8Var = this.p0;
                    if (tl8Var != null) {
                        ym6 ym6Var2 = tl8Var.T;
                        if (ym6Var2 != null) {
                            j = ym6Var2.m();
                        }
                        if (tl8Var.L != j) {
                            tl8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == e38.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        bn8 bn8Var = this.u1;
        if (bn8Var == null || !((vvb) bn8Var).d.K0) {
            if (this.o1) {
                b1();
                if (this.e1 == 0) {
                    if (!this.i2) {
                        this.i2 = true;
                        ((vvb) this.u1).j();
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
            TL_stories.PeerStories peerStories = ewbVar.T0;
            if (peerStories != null) {
                this.w1.U(peerStories, true);
            } else {
                long j2 = this.f1;
                if (j2 != 0) {
                    npb npbVar = this.w1;
                    TL_stories.PeerStories x = npbVar.x(j2);
                    if (x == null) {
                        x = npbVar.y(j2);
                        z2 = true;
                    }
                    npbVar.U(x, z2);
                }
            }
            c8 c8Var = this.W0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.w1.L(this.f1) && this.s1.e && !pxa.b()) {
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
        mz1 mz1Var;
        Canvas canvas2;
        hp hpVar;
        hp hpVar2;
        d1();
        if (this.h1 && (hpVar2 = this.u0) != null) {
            hpVar2.setBounds(0, 0, getMeasuredWidth(), an.M(40.0f));
        }
        if (this.h1 && (hpVar = this.v0) != null) {
            hpVar.setBounds(0, 0, getMeasuredWidth(), an.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        hm8 hm8Var = this.h0;
        if (z) {
            float measuredWidth = (hm8Var.getMeasuredWidth() / 2.0f) + hm8Var.getX() + linearLayout.getX();
            float measuredHeight = (hm8Var.getMeasuredHeight() / 2.0f) + hm8Var.getY() + linearLayout.getY();
            int M = an.M(24.0f);
            float f = M / 2.0f;
            float V1 = an.V1(this.a3, measuredWidth - f, d93.g.getInterpolation(this.Z2));
            float V12 = an.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = an.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                pn pnVar = this.S2;
                if (pnVar != null) {
                    float f2 = Y1;
                    pnVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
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
            float measuredWidth2 = (hm8Var.getMeasuredWidth() / 2.0f) + hm8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (hm8Var.getMeasuredHeight() / 2.0f) + hm8Var.getY() + linearLayout.getY();
            int M2 = an.M(120.0f);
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
                rn rnVar = this.Q2;
                if (rnVar != null) {
                    float f8 = M2 / 2.0f;
                    rnVar.e((int) (measuredWidth2 - f8), (int) (measuredHeight2 - f8), (int) (measuredWidth2 + f8), (int) (measuredHeight2 + f8));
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
        yl8 yl8Var = this.F1;
        if (yl8Var != null) {
            mz1 mz1Var2 = yl8Var.q2;
            mz1 mz1Var3 = yl8Var.r2;
            if (yl8Var.getAlpha() != 0.0f && (mz1Var = yl8Var.i1) != null && mz1Var.getParent() != null && yl8Var.i1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(yl8Var.i1.getX() + mz1Var2.getX() + mz1Var3.getX() + yl8Var.getX(), yl8Var.i1.getY() + mz1Var2.getY() + mz1Var3.getY() + yl8Var.getY());
                if (yl8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, yl8Var.getMeasuredWidth(), yl8Var.getMeasuredHeight(), (int) (yl8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                yl8Var.i1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vl9 vl9Var;
        vl9 vl9Var2;
        fb5 fb5Var;
        float M;
        float f;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        yl8 yl8Var = this.F1;
        Paint paint = this.R1;
        hm8 hm8Var = this.h0;
        dn8 dn8Var = this.b1;
        if (view == yl8Var) {
            float f2 = this.U1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            en8 en8Var = this.s1;
            if (i > 0 && !en8Var.f) {
                dn8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), dn8Var.l);
            }
            RectF rectF = dn8Var.h;
            RectF rectF2 = dn8Var.i;
            RectF rectF3 = dn8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + an.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = an.M(40.0f);
            if (!en8Var.f) {
                if (this.w2) {
                    M2 += an.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += an.M(46.0f);
                }
                if (hm8Var != null && hm8Var.getVisibility() == 0) {
                    M2 = (M2 - an.M(40.0f)) + hm8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = an.M(46.0f);
                M2 = an.M(46.0f);
                ox7 ox7Var = this.E1;
                if (ox7Var != null && ox7Var.getVisibility() == 0) {
                    M2 += an.M(46.0f);
                }
            }
            rectF2.set(an.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - an.M(5.0f)) - an.M(38.0f), (getMeasuredWidth() - an.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - an.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            if (this.F1.getMeasuredHeight() > an.M(50.0f)) {
                f = ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - an.M(50.0f))) + 0.0f;
            } else {
                f = 0.0f;
            }
            this.F1.getEditField().setTranslationY(kl4.z(1.0f, this.U1, -an.M(2.0f), f));
            float M3 = an.M(50.0f) / 2.0f;
            an.Z1(this.U1, rectF2, dn8Var.h, rectF3);
            eo0 eo0Var = this.P1;
            if (eo0Var != null) {
                eo0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                eo0Var.s(M3);
                eo0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                eo0Var.draw(canvas);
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
        } else if (yl8Var != null && yl8Var.a1(view)) {
            float M4 = an.M(30.0f);
            RectF rectF4 = dn8Var.k;
            RectF rectF5 = dn8Var.k;
            rectF4.set(0.0f, view.getY() + an.M(1.0f), getWidth(), an.M(20.0f) + getHeight());
            this.E3.rewind();
            this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.E3);
            eo0 eo0Var2 = this.Q1;
            if (eo0Var2 != null) {
                eo0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                eo0Var2.t(M4, M4, M4, M4);
                eo0Var2.setAlpha(255);
                eo0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.J1 && this.F1 != null) {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-vl9Var.getMeasuredHeight())) - an.M(18.0f));
            } else {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (hm8Var.getY() + (-(vl9Var2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - an.M(18.0f));
                } else {
                    mm8 mm8Var = this.G0;
                    if (view == mm8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (fb5Var = this.k3) != null && !fb5Var.r) {
                        RecordingCanvas j2 = fb5Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(gr2.f(0.2f, -16777216, -1));
                        j2.translate(mm8Var.getX(), mm8Var.getY());
                        view.draw(j2);
                        fb5Var.k();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 == null && getContext() != null) {
            nr2 nr2Var = new nr2(getContext(), this.l3);
            this.B1 = nr2Var;
            nr2Var.setOnClickListener(new nl8(this, (byte) 5));
            addView(this.B1, tzg.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        ua3 ua3Var = this.f0;
        yl8 yl8Var = new yl8(this, an.X(getContext()), this, new gx0(ua3Var, (byte) 4));
        this.F1 = yl8Var;
        o04 editField = yl8Var.getEditField();
        editField.getClass();
        f04 f04Var = new f04(editField, (byte) 0);
        editField.x0 = f04Var;
        f04Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        f04 f04Var2 = new f04(editField, (byte) 1);
        editField.y0 = f04Var2;
        f04Var2.b = 5;
        f04Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new am8(this));
        setDelegate(this.F1);
        yl8 yl8Var2 = this.F1;
        yl8Var2.l6 = false;
        yl8Var2.m6 = true;
        if (this.s1.f) {
            yl8Var2.M1(false, false, false);
        } else {
            yl8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        yl8 yl8Var3 = this.F1;
        yl8Var3.n6 = true;
        addView(yl8Var3, tzg.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.O2(false);
        }
        this.F1.y3 = this.d2;
        s50 s50Var = this.q2;
        ((ArrayList) s50Var.g).add(this.G0);
        ((ArrayList) s50Var.g).add(this);
        if (this.E0) {
            this.F1.p1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        u22 u22Var = new u22(getContext(), ua3Var, this.l3, this.j3);
        this.G1 = u22Var;
        u22Var.setOnClickListener(new kl8(this, (byte) 2));
        addView(this.G1, tzg.e(57, 300, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        vrb vrbVar = new vrb(getContext(), this.f0);
        this.N1 = vrbVar;
        vrbVar.setOnClickListener(new nl8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, tzg.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        mm8 mm8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(mm8Var.getWidth(), mm8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public npb getStoriesController() {
        return kq7.w1(this.g2).S1();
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
            ox7 ox7Var = new ox7(getContext(), this.l3);
            this.E1 = ox7Var;
            ox7Var.setOnClickListener(new nl8(this, (byte) 9));
            ox7 ox7Var2 = this.E1;
            ym6 ym6Var = ym6.Q;
            boolean z2 = true;
            if (ym6Var != null && ym6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            ox7Var2.b(z, false);
            ox7 ox7Var3 = this.E1;
            ym6 ym6Var2 = ym6.Q;
            if (ym6Var2 != null && !ym6Var2.J) {
                z2 = false;
            }
            ox7Var3.a(z2, false);
            addView(this.E1, tzg.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.D1 == null && getContext() != null) {
            this.C1 = new ob8(getContext(), this.g2);
            pb8 pb8Var = new pb8(getContext(), this.C1, this.l3);
            this.D1 = pb8Var;
            pb8Var.setOnClickListener(new nl8(this, (byte) 10));
            this.D1.setOnLongClickListener(new pl8(this, (byte) 1));
            addView(this.D1, tzg.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.C1, tzg.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        textView2.setText(qo6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.M1 = textView3;
        textView3.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView4 = this.M1;
        int M = an.M(40.0f);
        textView4.setBackground(ord.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        m6h.a(this.M1);
        this.M1.setText(qo6.M0(2131743942, null));
        this.M1.setPadding(an.M(7.0f), 0, an.M(7.0f), 0);
        this.K1.addView(imageView, tzg.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, tzg.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, tzg.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, tzg.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.F2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.F2.setTextColor(gr2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(qo6.M0(2131743941, null));
        addView(this.F2, tzg.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        hm8 hm8Var = new hm8(this, getContext(), (byte) 0);
        this.A1 = hm8Var;
        hm8Var.setClickable(true);
        addView(this.A1, tzg.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        ya1 ya1Var = new ya1(this, getContext());
        this.j2 = ya1Var;
        ya1Var.setOnClickListener(new nl8(this, (byte) 8));
        this.A1.addView(this.j2, tzg.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        l22 l22Var = new l22((byte) 1, getContext(), false);
        this.f2 = l22Var;
        l22Var.setAvatarsTextSize(an.M(18.0f));
        this.A1.addView(this.f2, tzg.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, tzg.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        ya1 ya1Var2 = this.j2;
        int M = an.M(15.0f);
        int p = gr2.p(-1, 120);
        ya1Var2.setBackground(ord.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(ord.L(gr2.p(-1, 120), -an.M(2.0f), -an.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.s1.f) {
            boolean p = mfe.h(this.g2).p();
            ua3 ua3Var = this.f0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, qo6.M0(2131744340, null), false, ua3Var).setOnClickListener(new nl8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232184);
            drawable.setColorFilter(new PorterDuffColorFilter(gr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            ul8 ul8Var = new ul8(getContext().getDrawable(2131232396), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232408, qo6.M0(2131744340, null), false, ua3Var);
            c.setOnClickListener(new nl8(this, (byte) 13));
            c.setIcon(ul8Var);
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
        textView.setTypeface(an.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131743903, null));
        int i = ord.A6;
        ua3 ua3Var = this.f0;
        qsd.X(textView, i, ua3Var);
        TextView textView2 = new TextView(getContext());
        m6h.a(textView2);
        textView2.setText(qo6.M0(2131754183, null));
        int i2 = ord.Bi;
        qsd.X(textView2, i2, ua3Var);
        textView2.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 15.0f);
        int M = an.M(8.0f);
        int i3 = ord.xi;
        int u0 = ord.u0(i3, ua3Var);
        int p = gr2.p(ord.u0(i2, ua3Var), 30);
        e4a h0 = ord.h0(M, M, M, M, u0, p, p);
        msd M2 = qsd.M(i3);
        msd g = qsd.g(i2, 30);
        textView2.setBackground(h0);
        qsd.j(textView2, h0, M2, g, ua3Var);
        textView2.setOnClickListener(new nl8(this, (byte) 6));
        linearLayout.addView(textView, tzg.o(-1, -2));
        linearLayout.addView(textView2, tzg.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, tzg.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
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
        String M0 = qo6.M0(i, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        if (u0()) {
            i2 = 2131751488;
        } else {
            i2 = 2131751411;
        }
        dfVar.X = qo6.M0(i2, null);
        alertDialog$Builder.j(qo6.M0(2131751521, null), new kl8(this, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new lf8((byte) 7));
        ((vvb) this.u1).h(dfVar);
        dfVar.i();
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
        yl8 yl8Var = this.F1;
        if (yl8Var != null) {
            yl8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((el9) arrayList.get(i)).b(true);
                i++;
            } else {
                e38.f(this.g2).b(this, e38.V);
                e38.f(this.g2).b(this, e38.H2);
                e38.f(this.g2).b(this, e38.E5);
                e38.f(this.g2).b(this, e38.s3);
                e38.f(this.g2).b(this, e38.G5);
                e38.f(this.g2).b(this, e38.M5);
                e38.f(this.g2).b(this, e38.e3);
                e38.f(this.g2).b(this, e38.o3);
                e38.f(this.g2).b(this, e38.E);
                e38.e().b(this, e38.r4);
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
        yl8 yl8Var = this.F1;
        if (yl8Var != null) {
            yl8Var.o1();
        }
        pn pnVar = this.S2;
        if (pnVar != null) {
            pnVar.o(this);
            this.S2 = null;
        }
        rn rnVar = this.Q2;
        if (rnVar != null) {
            rnVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                ((el9) arrayList.get(i)).b(false);
                i++;
            } else {
                e38.f(this.g2).n(this, e38.V);
                e38.f(this.g2).n(this, e38.H2);
                e38.f(this.g2).n(this, e38.E5);
                e38.f(this.g2).n(this, e38.s3);
                e38.f(this.g2).n(this, e38.G5);
                e38.f(this.g2).n(this, e38.M5);
                e38.f(this.g2).n(this, e38.e3);
                e38.f(this.g2).n(this, e38.o3);
                e38.f(this.g2).n(this, e38.E);
                e38.e().n(this, e38.r4);
                return;
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), an.M(72.0f));
    }

    @Override
    public final void onMeasure(int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U1 = -1.0f;
        this.z2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        ym6 ym6Var;
        TLRPC.Peer l;
        long e = mfe.h(this.g2).e();
        int i = (this.f1 > 0L ? 1 : (this.f1 == 0L ? 0 : -1));
        ewb ewbVar = this.n0;
        if (i < 0) {
            ym6 ym6Var2 = ewbVar.E0;
            if (ym6Var2 != null && z) {
                TLRPC.Peer l2 = ym6Var2.l();
                TLRPC.Chat O0 = kq7.w1(this.g2).O0(Long.valueOf(-this.f1));
                if (ewbVar.E0.o() || yg2.w(14, O0)) {
                    if (l2 == null || this.f1 == dm3.n(l2) || dm3.n(l2) == mfe.h(this.g2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (ewbVar != null && (ym6Var = ewbVar.E0) != null && ym6Var.o()) {
            if (!z || (l = ewbVar.E0.l()) == null || this.f1 == dm3.n(l) || dm3.n(l) == e || this.f1 == e) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final void q0(Canvas canvas, int i, int i2) {
        s50 s50Var = this.q2;
        if (((gz) s50Var.e) != null) {
            if (((SurfaceView) s50Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    an.A0((SurfaceView) s50Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) s50Var.f;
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
        mm8 mm8Var = this.G0;
        canvas.scale(i / mm8Var.getMeasuredWidth(), i2 / mm8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(ntb ntbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        bn8 bn8Var = this.u1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        ptb ptbVar = new ptb(context, i, this.f0);
        ptbVar.N0(ntbVar);
        zt1 zt1Var = ptbVar.k1;
        if (zt1Var != null) {
            for (View view : zt1Var.getViewPages()) {
                if (view instanceof ktb) {
                    ((ktb) view).f(false);
                }
            }
        }
        ptbVar.H0(true);
        ptbVar.M1 = new il8(this, storyItem, (byte) 2);
        ((vvb) bn8Var).h(ptbVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.g2 = i;
        this.w1 = kq7.w1(i).j0;
        this.O0.b = i;
        vl9 vl9Var = this.J1;
        if (vl9Var != null) {
            vl9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        vl9 vl9Var2 = this.V2;
        if (vl9Var2 != null) {
            vl9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(bn8 bn8Var) {
        this.u1 = bn8Var;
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
                ak7 ak7Var = this.z3;
                if (z) {
                    an.r(ak7Var);
                    an.i3(ak7Var, 250L);
                    return;
                }
                an.r(ak7Var);
                ewb ewbVar = ((vvb) this.u1).d;
                ewbVar.o1 = true;
                ewbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            gn gnVar = this.I0;
            if (z) {
                gnVar.w0();
                gnVar.x0 = false;
            } else {
                gnVar.v0(false);
                gnVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        mm8 mm8Var = this.G0;
        float x2 = view.getX() + mm8Var.getX() + x;
        float y = view.getY() + mm8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        fpb fpbVar;
        ewb ewbVar = this.n0;
        if (ewbVar != null && (fpbVar = ewbVar.R0) != null && fpbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        TLRPC.User b2;
        if (u0() && (b2 = kq7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-an.M(8.0f)) * this.H3;
        cn8 cn8Var = this.S0;
        cn8Var.setTranslationY(f2);
        cn8Var.setAlpha(1.0f - this.H3);
        float f3 = (-an.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f3);
        imageView.setAlpha(1.0f - this.H3);
        float f4 = (-an.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f4);
        imageView2.setAlpha(1.0f - this.H3);
        float f5 = (-an.M(8.0f)) * this.H3;
        b6 b6Var = this.c0;
        b6Var.setTranslationY(f5);
        b6Var.setAlpha((1.0f - this.H3) * this.I2);
        hm8 hm8Var = this.A1;
        if (hm8Var != null) {
            hm8Var.setTranslationY(an.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        qtb qtbVar = this.g0;
        if (qtbVar != null) {
            qtbVar.setTranslationY((-an.M(8.0f)) * this.H3);
            qtbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        bn8 bn8Var = this.u1;
        if (bn8Var == null) {
            f = 0.0f;
        } else {
            f = ((vvb) bn8Var).d.Z;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        hm8 hm8Var2 = this.h0;
        if (hm8Var2 != null) {
            hm8Var2.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        hm8 hm8Var3 = this.t0;
        if (hm8Var3 != null) {
            hm8Var3.setAlpha((1.0f - this.H3) * (1.0f - f) * hideInterfaceAlpha);
        }
        yl8 yl8Var = this.F1;
        if (yl8Var != null) {
            yl8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(jm9 jm9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        en8 en8Var = this.s1;
        TL_stories.StoryItem storyItem = en8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        if (reaction2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (reaction2 != null && jm9Var == null) {
            V();
            this.w1.i0(this.f1, en8Var.a, null);
        } else if (jm9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(this.g2).r.get("❤");
            if (tL_availableReaction != null) {
                this.T2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = fm9.a();
                oz5 b = oz5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.c0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, en8Var.a, jm9.c(tL_availableReaction));
            }
        } else {
            V();
            this.w1.i0(this.f1, en8Var.a, jm9Var);
        }
        TL_stories.StoryItem storyItem2 = en8Var.a;
        hm8 hm8Var = this.h0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.i0.setReaction(jm9.d(reaction));
            hm8Var.setContentDescription(qo6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.i0.setReaction(null);
            hm8Var.setContentDescription(qo6.M0(2131754846, null));
            z2 = false;
        }
        if (this.h1 && z) {
            TL_stories.StoryItem storyItem3 = en8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = en8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = en8Var.a;
        mm9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        ym6 ym6Var;
        boolean z;
        if (this.r3 == null) {
            ewb ewbVar = this.n0;
            if (ewbVar != null && (ym6Var = ewbVar.E0) != null) {
                TLRPC.GroupCall groupCall = ym6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers P1 = kq7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            yl8 yl8Var = this.F1;
            if (yl8Var != null && P1 != null) {
                yl8Var.O2(true);
            }
        }
    }
}
