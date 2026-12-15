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
public abstract class bf8 extends jwa implements kv7 {
    public static final int F3 = 0;
    public boolean A0;
    public k38 A1;
    public ae8 A2;
    public float A3;
    public boolean B0;
    public cq7 B1;
    public FrameLayout B2;
    private final Path B3;
    public boolean C0;
    public ud8 C1;
    public ac C2;
    public boolean C3;
    public final he8 D0;
    public c12 D1;
    public boolean D2;
    public ValueAnimator D3;
    public final FrameLayout E0;
    public sm5 E1;
    public wd8 E2;
    public float E3;
    public final hm F0;
    public ValueAnimator F1;
    public float F2;
    public final ImageReceiver G0;
    public gd9 G1;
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
    public final fe8 K0;
    public xhb K1;
    public boolean K2;
    public final sy3 L0;
    public ViewPropertyAnimator L1;
    public boolean L2;
    public bca M0;
    public final rm0 M1;
    public final ImageReceiver M2;
    public float N0;
    public final rm0 N1;
    public sm N2;
    public final ad0 O0;
    public final Paint O1;
    public final ImageReceiver O2;
    public final ye8 P0;
    public int P1;
    public qm P2;
    public final yhb Q0;
    public ValueAnimator Q1;
    public boolean Q2;
    public ovf R0;
    public float R1;
    public boolean R2;
    public int S0;
    public float S1;
    public gd9 S2;
    public c8 T0;
    public float T1;
    public boolean T2;
    public final ImageView U;
    public we8 U0;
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
    public final ze8 Y0;
    public boolean Y1;
    public int Y2;
    public final xv9 Z0;
    public int Z1;
    public int Z2;
    public final db9 a0;
    public ArrayList a1;
    public final int a2;
    public id8 a3;
    public final ImageView b0;
    public int b1;
    public TextView b2;
    public float b3;
    public final s83 c0;
    public long c1;
    public t02 c2;
    public boolean c3;
    public final sjb d0;
    public boolean d1;
    public int d2;
    public s37 d3;
    public final ce8 e0;
    public boolean e1;
    public int e2;
    public c8 e3;
    public cgb f0;
    public boolean f1;
    public boolean f2;
    public c8 f3;
    public sm5 g0;
    public boolean g1;
    public n91 g2;
    public final tm0 g3;
    public sm5 h0;
    public boolean h1;
    public boolean h2;
    public final k55 h3;
    public sm5 i0;
    public long i1;
    public float i2;
    public final km0 i3;
    public int j0;
    public final float j1;
    public o51 j2;
    public TL_stories.TL_premium_boostsStatus j3;
    public final gmb k0;
    public int k1;
    public r k2;
    public ii1 k3;
    public final le8 l0;
    public boolean l1;
    public int l2;
    public long l3;
    public final pd8 m0;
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
    public final af8 p1;
    public final gn p2;
    public final id8 p3;
    public final ce8 q0;
    public final eq q1;
    public final gn q2;
    public int q3;
    public io r0;
    public xe8 r1;
    public float r2;
    public final id8 r3;
    public io s0;
    public boolean s1;
    public long s2;
    public final ArrayList s3;
    public gn t0;
    public yfb t1;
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
    public final dd7 w3;
    public long x0;
    public ce8 x1;
    public tm5 x2;
    public final gn x3;
    public long y0;
    public op2 y1;
    public final um8 y2;
    public final gn y3;
    public boolean z0;
    public j38 z1;
    public boolean z2;
    public final gn z3;

    public bf8(Context context, final gmb gmbVar, ze8 ze8Var, s83 s83Var) {
        super(context, null);
        this.C0 = true;
        this.I0 = new ArrayList();
        this.S0 = -5;
        this.j1 = 1.0f;
        af8 af8Var = new af8(this);
        this.p1 = af8Var;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.T1 = -1.0f;
        this.a2 = ConnectionsManager.generateClassGuid();
        this.p2 = new gn(this);
        this.q2 = new gn(this);
        um8 um8Var = new um8();
        this.y2 = um8Var;
        this.F2 = 1.0f;
        this.p3 = new id8(this, (byte) 0);
        this.r3 = new id8(this, (byte) 1);
        this.s3 = new ArrayList();
        this.t3 = new ArrayList();
        this.w3 = new dd7(this, (byte) 7);
        this.x3 = new gn(this);
        this.y3 = new gn(this);
        this.z3 = new gn(this);
        this.B3 = new Path();
        um8Var.E = new ul4(this, (byte) 25);
        ?? obj = new Object();
        obj.g = new ArrayList();
        this.n2 = obj;
        this.o2 = new qo((int[]) null);
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        hm hmVar = new hm(this, (byte) 5);
        this.F0 = hmVar;
        hmVar.B0 = false;
        hmVar.A1 = true;
        hmVar.y = true;
        hmVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.M2 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.O2 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.G0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.H0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        hmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.O0 = new ad0((rxb) null);
        this.k0 = gmbVar;
        this.Y0 = ze8Var;
        this.q1 = ze8Var.g;
        this.t1 = ij7.s1(wkc.t0).O1();
        ze8Var.l.setColor(-16777216);
        this.O1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.c0 = s83Var;
        setClipChildren(false);
        fe8 fe8Var = new fe8(this, context, this.D0, s83Var, gmbVar);
        this.K0 = fe8Var;
        km0 km0Var = new km0(s83Var, vxb.De, 0.8f);
        this.i3 = km0Var;
        g55 g55Var = new g55();
        g55Var.a(hp2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT >= 31 && doa.e()) {
            k55 k55Var = new k55(g55Var);
            this.h3 = k55Var;
            k55Var.k(bm.M(8.0f));
            g55Var = k55Var;
        } else {
            this.h3 = null;
        }
        ysc yscVar = new ysc(this);
        tm0 tm0Var = new tm0(g55Var, g55Var, g55Var);
        tm0Var.h = yscVar;
        tm0Var.i = this;
        this.g3 = tm0Var;
        this.M1 = tm0Var.c(this, km0Var, false);
        rm0 c = tm0Var.c(this, km0Var, false);
        this.N1 = c;
        c.v(bm.M(32.0f));
        he8 he8Var = new he8(this, context, ze8Var, gmbVar);
        this.D0 = he8Var;
        he8Var.setClipChildren(false);
        this.L0 = new sy3(this.d2, he8Var);
        he8Var.addView(fe8Var, x2f.c(-1.0f, -1));
        le8 le8Var = new le8(this, getContext(), gmbVar.E, gmbVar, s83Var);
        this.l0 = le8Var;
        le8Var.b0.setOnClickListener(new jd8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.o0 = imageView;
        imageView.setImageDrawable(ze8Var.m);
        int M = bm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new jd8(this, (byte) 2));
        imageView.setContentDescription(fi6.M0(2131745093, null));
        h9f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(ze8Var.n);
        imageView2.setPadding(M, M, M, M);
        ce8 ce8Var = new ce8(this, getContext(), (byte) 1);
        this.q0 = ce8Var;
        io ioVar = this.s0;
        if (ioVar != null) {
            ioVar.setCallback(ce8Var);
        }
        ce8Var.setWillNotDraw(false);
        ce8Var.setOnClickListener(new jd8(this, (byte) 3));
        ce8 ce8Var2 = new ce8(this, getContext(), (byte) 2);
        this.e0 = ce8Var2;
        io ioVar2 = this.r0;
        if (ioVar2 != null) {
            ioVar2.setCallback(ce8Var2);
        }
        ce8Var2.setWillNotDraw(false);
        ce8Var2.setOnClickListener(new jd8(this, (byte) 4));
        ce8Var2.setOnLongClickListener(new v0(this, gmbVar, (byte) 6));
        cgb cgbVar = new cgb(context, ze8Var);
        this.f0 = cgbVar;
        cgbVar.setPadding(M, M, M, M);
        ce8Var2.addView(this.f0, x2f.e(40, 40, 3));
        ce8Var.addView(imageView2, x2f.e(40, 40, 3));
        h9f.b(ce8Var2, 0.3f, 5.0f);
        h9f.b(ce8Var, 0.3f, 5.0f);
        hmVar.A1 = true;
        hmVar.p0(he8Var);
        xv9 xv9Var = new xv9(10);
        this.Z0 = xv9Var;
        he8Var.setOutlineProvider(xv9Var);
        he8Var.setClipToOutline(true);
        addView(he8Var);
        ye8 ye8Var = new ye8(context, af8Var);
        this.P0 = ye8Var;
        ye8Var.setOnClickListener(new View.OnClickListener(this) {
            public final bf8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                gmb gmbVar2 = gmbVar;
                bf8 bf8Var = this.b;
                switch (b) {
                    case 0:
                        if (bf8Var.p1.h()) {
                            gmbVar2.T();
                            if (!gmb.D1) {
                                ij7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var = bf8Var.W;
                            if (!gmb.D1) {
                                i = 2131748025;
                            } else {
                                i = 2131743407;
                            }
                            b6Var.setContentDescription(fi6.M0(i, null));
                            return;
                        }
                        bf8Var.R0(true);
                        return;
                    default:
                        long j = wkc.h(bf8Var.d2).n;
                        long j2 = bf8Var.c1;
                        if (j == j2) {
                            Bundle j3 = a37.j(1, "type");
                            j3.putLong("dialog_id", bf8Var.c1);
                            gmbVar2.L(new us6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            gmbVar2.L(ProfileActivity.b3(j2));
                            return;
                        } else {
                            gmbVar2.L(gw1.da(j2));
                            return;
                        }
                }
            }
        });
        he8Var.addView(ye8Var, x2f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, x2f.r(40, 40, 5));
        linearLayout.addView(ce8Var, x2f.r(40, 40, 5));
        linearLayout.addView(ce8Var2, x2f.r(40, 40, 5));
        addView(linearLayout, x2f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.U = imageView3;
        imageView3.setImageDrawable(ze8Var.q);
        imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView3.setBackground(vxb.c0(-1, 1, -1));
        imageView3.setContentDescription(fi6.M0(2131754834, null));
        he8Var.addView(imageView3, x2f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.V = imageView4;
        imageView4.setImageDrawable(ze8Var.r);
        imageView4.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView4.setBackground(vxb.c0(-1, 1, -1));
        imageView4.setContentDescription(fi6.M0(2131754803, null));
        he8Var.addView(imageView4, x2f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new zb7(gmbVar, (byte) 12));
        imageView3.setOnClickListener(new hi(this, s83Var, gmbVar, context, ze8Var, (byte) 12));
        b6 b6Var = new b6(context, (byte) 23);
        this.W = b6Var;
        he8Var.addView(b6Var, x2f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ?? imageView5 = new ImageView(context);
        this.a0 = imageView5;
        imageView5.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        b6Var.addView(imageView5);
        ImageView imageView6 = new ImageView(context);
        this.b0 = imageView6;
        imageView6.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        imageView6.setImageDrawable(ze8Var.t);
        b6Var.addView(imageView6);
        imageView6.setVisibility(8);
        sjb sjbVar = new sjb(context);
        this.d0 = sjbVar;
        sjbVar.setOnClickListener(new jd8(this, (byte) 0));
        he8Var.addView(sjbVar, x2f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        b6Var.setOnClickListener(new View.OnClickListener(this) {
            public final bf8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i;
                byte b = r3;
                gmb gmbVar2 = gmbVar;
                bf8 bf8Var = this.b;
                switch (b) {
                    case 0:
                        if (bf8Var.p1.h()) {
                            gmbVar2.T();
                            if (!gmb.D1) {
                                ij7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            b6 b6Var2 = bf8Var.W;
                            if (!gmb.D1) {
                                i = 2131748025;
                            } else {
                                i = 2131743407;
                            }
                            b6Var2.setContentDescription(fi6.M0(i, null));
                            return;
                        }
                        bf8Var.R0(true);
                        return;
                    default:
                        long j = wkc.h(bf8Var.d2).n;
                        long j2 = bf8Var.c1;
                        if (j == j2) {
                            Bundle j3 = a37.j(1, "type");
                            j3.putLong("dialog_id", bf8Var.c1);
                            gmbVar2.L(new us6(j3, null));
                            return;
                        } else if (j2 > 0) {
                            gmbVar2.L(ProfileActivity.b3(j2));
                            return;
                        } else {
                            gmbVar2.L(gw1.da(j2));
                            return;
                        }
                }
            }
        });
        this.Q0 = new yhb(this, ze8Var);
        he8Var.addView(le8Var, x2f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.n0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        pd8 pd8Var = new pd8(this, context, gmbVar, gmbVar.w, view, frameLayout, gmbVar);
        this.m0 = pd8Var;
        he8Var.addView(view, x2f.e(-1, 200, 87));
        he8Var.addView(pd8Var, x2f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        he8Var.addView(frameLayout, x2f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = bm.M(20.0f);
        int o = hp2.o(-1, 100);
        b6Var.setBackground(vxb.g0(M2, M2, M2, M2, 0, o, o));
        int M3 = bm.M(20.0f);
        int o2 = hp2.o(-1, 100);
        imageView3.setBackground(vxb.g0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = bm.M(20.0f);
        int o3 = hp2.o(-1, 100);
        imageView4.setBackground(vxb.g0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = bm.M(20.0f);
        int o4 = hp2.o(-1, 100);
        imageView.setBackground(vxb.g0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = bm.M(20.0f);
        int o5 = hp2.o(-1, 100);
        ce8Var2.setBackground(vxb.g0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = bm.M(20.0f);
        int o6 = hp2.o(-1, 100);
        ce8Var.setBackground(vxb.g0(M7, M7, M7, M7, 0, o6, o6));
        hwb hwbVar = le8Var.W;
        View m = hwbVar.m(context);
        bm.E2(m);
        addView(m);
        hwbVar.D = new dt1(this, (byte) 2);
        hwbVar.Q(this);
    }

    public static void K0(xfb xfbVar, ImageReceiver imageReceiver, String str) {
        if (xfbVar.s) {
            imageReceiver.Y(null, null, qt5.g(xfbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(qt5.g(xfbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.d2);
    }

    public float getHideInterfaceAlpha() {
        float f;
        float f2 = 1.0f - this.p2.c;
        bda bdaVar = this.k0.x;
        if (bdaVar == null) {
            f = 0.0f;
        } else {
            f = bdaVar.f;
        }
        return (1.0f - f) * f2;
    }

    public long getMessageMinPrice() {
        gmb gmbVar;
        if (!this.p1.f || (gmbVar = this.k0) == null || gmbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return gmbVar.B0.m();
    }

    public final boolean A0() {
        ud8 ud8Var = this.C1;
        if (ud8Var == null) {
            return false;
        }
        boolean z = ud8Var.o3;
        if (z) {
            ud8Var.g2();
        }
        bm.g3(new id8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        od8 od8Var;
        vy0 vy0Var;
        int i;
        long j2;
        ij7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.C1.getTextWithEntities();
        long e = wkc.h(this.d2).e();
        TLRPC.Peer l = this.k0.B0.l();
        if (l != null) {
            e = ri3.n(l);
        }
        Context context = getContext();
        int i2 = this.d2;
        String r = ri3.r(i2, this.c1);
        long messageMinPrice = getMessageMinPrice();
        long j3 = this.l3;
        od8 od8Var2 = new od8(this, (byte) 0);
        s83 s83Var = new s83();
        vy0 vy0Var2 = new vy0(1, (rxb) s83Var, context, false);
        vy0Var2.G();
        vy0Var2.u0 = false;
        LinearLayout i3 = ms9.i(context, 1);
        vy0Var2.N = i3;
        int[] iArr = ij7.s1(i2).W3;
        CharSequence j0 = xa7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j3;
            od8Var = od8Var2;
            vy0Var = vy0Var2;
            i = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((ly3[]) spannable.getSpans(0, j0.length(), ly3.class)).length;
        } else {
            j = j3;
            od8Var = od8Var2;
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
        View o61Var = new o61(null, context, true);
        ?? obj = new Object();
        obj.c = e;
        obj.f = textWithEntities;
        obj.g = jArr[0];
        yf6 yf6Var = new yf6(i2, context, true);
        LinearLayout i7 = ms9.i(context, 0);
        kd kdVar = new kd(context, fi6.M0(2131748532, null), s83Var);
        i7.addView(kdVar, x2f.q(-1, -1, 1.0f, 112, 0, 0, 5, 0));
        kd kdVar2 = new kd(context, fi6.M0(2131748533, null), s83Var);
        i7.addView(kdVar2, x2f.q(-1, -1, 1.0f, 112, 5, 0, 5, 0));
        kd kdVar3 = new kd(context, fi6.M0(2131748534, null), s83Var);
        i7.addView(kdVar3, x2f.q(-1, -1, 1.0f, 112, 5, 0, 0, 0));
        km5 km5Var = new km5(context, s83Var, r6);
        od8 od8Var3 = od8Var;
        qmc[] qmcVarArr = {new jm5(jArr, o61Var, new ip2[1], obj, yf6Var, i2, kdVar, kdVar2, kdVar3, km5Var, new boolean[]{true}, (byte) 0)};
        yf6Var.set(obj);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ij7.s1(i2).n4.U2.f();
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
        km5Var.f0 = iArr5;
        km5Var.setValue((int) jArr[0]);
        i3.addView(km5Var, x2f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        qmcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, x2f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = vxb.d5;
        TextView b = abf.b(context, 20.0f, i12, true, s83Var);
        ms9.p(b, 17, null, 2131748529);
        i3.addView(b, x2f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = abf.b(context, 14.0f, i12, false, s83Var);
        b2.setGravity(17);
        ms9.q(null, null, 2131748530, new Object[]{r}, b2);
        i3.addView(b2, x2f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(yf6Var, x2f.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(o61Var, x2f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        vy0Var.show();
        o61Var.setOnClickListener(new rx4(od8Var3, jArr, vy0Var, (byte) 5));
    }

    public final void C0() {
        af8 af8Var = this.p1;
        if (af8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = af8Var.a.id;
        tL_stories_exportStoryLink.peer = ij7.s1(this.d2).j1(this.c1);
        ConnectionsManager.getInstance(this.d2).sendRequest(tL_stories_exportStoryLink, new Object());
    }

    public final void D0() {
        if (this.C1 == null) {
            return;
        }
        d0();
        this.j2.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
        this.j2.X0(-1, true);
        o51 o51Var = this.j2;
        o51Var.a1 = this.c1;
        o51Var.v0();
        this.j2.j0().setText(this.C1.getFieldText());
        ((xlb) this.r1).h(this.j2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.c1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = ij7.s1(this.d2).S0(this.c1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.k0.L(new gw1(bundle));
    }

    public final void F0(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.F0(long):void");
    }

    public final void G0() {
        af8 af8Var = this.p1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if ((storyItem == null && af8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = af8Var.f();
        boolean z = af8Var.e;
        if (f != null && f.exists()) {
            MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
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
        if (this.l1 != z) {
            this.l1 = z;
            db9 db9Var = this.a0;
            int i3 = 0;
            if (z) {
                if (this.k0.a && Build.VERSION.SDK_INT < 33) {
                    gmb gmbVar = ((xlb) this.r1).d;
                    gmbVar.l1 = true;
                    gmbVar.U();
                    dd7 dd7Var = this.w3;
                    bm.r(dd7Var);
                    bm.g3(dd7Var, 100L);
                }
                F0(j);
                X0();
                db9Var.setAnimation(this.Y0.u);
                this.l1 = true;
                this.P0.a.getImageReceiver().v0(true, true);
                if (this.p1.a != null) {
                    zf4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + af8Var.a.id + " " + af8Var.d());
                }
            } else {
                Z();
                db9Var.a();
                this.M0 = null;
                this.m2 = false;
                this.p2.e(true, 0.0f);
                this.D0.invalidate();
                invalidate();
                a0();
                gmb gmbVar2 = ((xlb) this.r1).d;
                gmbVar2.I0 = false;
                gmbVar2.U();
            }
            if (this.l1) {
                i = 3;
            } else {
                i = 2;
            }
            this.F0.T(i);
            if (this.l1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.G0.T(i2);
            if (this.l1) {
                i3 = 2;
            }
            this.H0.T(i3);
            if (this.d1 || this.e1) {
                yfb yfbVar = this.t1;
                long j2 = this.c1;
                boolean z2 = this.l1;
                ro6 ro6Var = yfbVar.m;
                htc htcVar = (htc) ro6Var.f(j2);
                if (htcVar == null) {
                    htcVar = new htc(yfbVar.a, j2, yfbVar);
                    ro6Var.k(j2, htcVar);
                }
                htcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.c1 != j) {
            af8 af8Var = this.p1;
            af8Var.b = null;
            af8Var.a = null;
        }
        this.c1 = j;
        this.a1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.k0.Q0;
        yfb yfbVar = this.t1;
        boolean z = true;
        if (peerStories != null) {
            yfbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = yfbVar.x(j);
        if (x == null) {
            x = yfbVar.y(j);
        } else {
            z = false;
        }
        yfbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        String str;
        if (!z && j == this.m3 && this.n3 == z2) {
            return;
        }
        this.m3 = j;
        this.n3 = z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ye8 ye8Var = this.P0;
        if (i >= 0) {
            if (this.d1 && !z2) {
                ye8Var.b.l(fi6.M0(2131745275, null), false);
                ye8Var.b.i(null);
                return;
            }
            TLRPC.User X1 = ij7.s1(this.d2).X1(Long.valueOf(j));
            if (X1 != null && X1.verified) {
                Drawable mutate = getContext().getDrawable(2131232828).mutate();
                mutate.setAlpha(255);
                lp2 lp2Var = new lp2(mutate, null);
                lp2Var.x = true;
                int M = bm.M(16.0f);
                int M2 = bm.M(16.0f);
                lp2Var.h = M;
                lp2Var.n = M2;
                ye8Var.b.i(lp2Var);
            } else {
                ye8Var.b.i(null);
            }
            if (X1 != null) {
                ye8Var.b.l(oy3.m(bm.D2(by2.p(X1)), ye8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
                return;
            }
            ye8Var.b.l(null, false);
            return;
        }
        TLRPC.Chat M0 = ij7.s1(this.d2).M0(Long.valueOf(-j));
        og0 og0Var = ye8Var.b;
        og0 og0Var2 = ye8Var.b;
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        og0Var.l(bm.D2(str), false);
        if (M0 != null && M0.verified) {
            Drawable mutate2 = getContext().getDrawable(2131232828).mutate();
            mutate2.setAlpha(255);
            lp2 lp2Var2 = new lp2(mutate2, null);
            lp2Var2.x = true;
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            lp2Var2.h = M3;
            lp2Var2.n = M4;
            og0Var2.i(lp2Var2);
            return;
        }
        og0Var2.i(null);
    }

    public final void M0(float f, float f2, bca bcaVar) {
        this.N0 = f;
        this.b3 = 1.0f / f2;
        if (this.M0 != bcaVar) {
            this.M0 = bcaVar;
            if (bcaVar != null) {
                ImageReceiver imageReceiver = bcaVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    hm hmVar = this.F0;
                    hmVar.d0 = null;
                    hmVar.a1.setShader(null);
                    hmVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        af8 af8Var = this.p1;
        if (af8Var.a != null) {
            gmb gmbVar = this.k0;
            if (gmbVar.f != null) {
                String b = af8Var.b();
                TLRPC.Chat chat = null;
                if (z) {
                    yv0 yv0Var = new yv0(this.c0, (byte) 5);
                    if (this.e1) {
                        chat = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
                    }
                    if (ij7.s1(this.d2).l5() && ((!this.e1 && !klc.C(this.c1)) || bf2.t0(chat))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ae8 ae8Var = new ae8(this, gmbVar.f.getContext(), b, b, z2, yv0Var);
                    this.A2 = ae8Var;
                    ae8Var.Z1 = true;
                    TL_stories.StoryItem storyItem = af8Var.a;
                    storyItem.dialogId = this.c1;
                    ae8Var.w2 = storyItem;
                    ae8Var.j2 = new vl4(this, (byte) 24);
                    ((xlb) this.r1).h(ae8Var);
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", b);
                LaunchActivity.I1.startActivityForResult(Intent.createChooser(intent, fi6.M0(2131744406, null)), 500);
            }
        }
    }

    public final void O0() {
        he8 he8Var = this.D0;
        s83 s83Var = this.c0;
        new m41(he8Var, s83Var).t(fi6.M0(2131743391, null), s83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = fi6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(fi6.M0(2131747473, null), null);
        deVar.U = fi6.M0(2131746860, null);
        ((xlb) this.r1).h(deVar);
    }

    public final void Q0(boolean z) {
        if (this.T2 != z) {
            af8 af8Var = this.p1;
            if (af8Var.a != null) {
                this.T2 = z;
                if (z) {
                    this.S2.setVisibility(0);
                }
                this.S2.setStoryItem(af8Var.a);
                gmb gmbVar = ((xlb) this.r1).d;
                gmbVar.p1 = z;
                gmbVar.U();
                float f = 0.0f;
                if (z) {
                    float f2 = this.U2;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.S2.setTransitionProgress(this.U2);
                    ofFloat.addUpdateListener(new md8(this, (byte) 1));
                    ofFloat.addListener(new rd8(this, z, (byte) 0));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(f73.g);
                    ofFloat.start();
                    return;
                }
                if (this.S2.getReactionsWindow() != null) {
                    this.S2.getReactionsWindow().e();
                }
                this.S2.animate().alpha(0.0f).setDuration(150L).setListener(new sd8(this, (byte) 0)).start();
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (this.h0 == null) {
            sm5 sm5Var = new sm5(getContext(), 1);
            sm5Var.o(1.0f, -56.0f);
            this.h0 = sm5Var;
            sm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.D0.addView(this.h0, x2f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        sm5 sm5Var2 = this.h0;
        if (z) {
            i = 2131744164;
        } else {
            i = 2131744014;
        }
        sm5Var2.u(fi6.M0(i, null));
        this.h0.w();
    }

    public final void S0() {
        String str;
        e41 K;
        if (this.h1) {
            return;
        }
        if (this.f1) {
            if (this.j3 != null && this.k3 != null) {
                za6.i1(new zv0(this, (byte) 9), this.j3, this.k3, this.c1, true);
                return;
            }
            gmb gmbVar = this.k0;
            if (gmbVar != null) {
                gmbVar.k1 = true;
                gmbVar.U();
            }
            ij7.s1(this.d2).G0().a(this.c1, new od8(this, (byte) 1));
            return;
        }
        ud8 ud8Var = this.C1;
        int i = -this.S0;
        this.S0 = i;
        bm.D3(i, ud8Var, null);
        gy0.APP_ERROR.a();
        if (this.c1 >= 0) {
            str = klc.r(ij7.s1(this.d2).X1(Long.valueOf(this.c1)));
        } else {
            str = "";
        }
        boolean N3 = ij7.s1(this.d2).N3();
        s83 s83Var = this.c0;
        he8 he8Var = this.D0;
        if (N3) {
            K = new m41(he8Var, s83Var).Q(2131624214, 36, bm.V2(fi6.a0(null, null, 2131743316, str)));
        } else {
            K = new m41(he8Var, s83Var).K(2131624214, bm.V2(fi6.a0(null, null, 2131743316, str)), fi6.M0(2131743317, null), new id8(this, (byte) 11));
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
        bf8 currentPeerView;
        r rVar = this.k2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.c1;
        TL_stories.StoryItem storyItem = this.p1.a;
        gmb gmbVar = this.k0;
        gmbVar.getClass();
        if (j != 0 && storyItem != null) {
            gmb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.J2 = true;
        wlb wlbVar = gmbVar.o0;
        if (wlbVar != null && (currentPeerView = wlbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            e41 J = new m41(this.D0, this.c0).J(2131624029, fi6.M0(2131748201, null), fi6.M0(2131743107, null), 5000, false, new id8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ij7.s1(this.d2).r0(this.c1, 0, null);
    }

    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.User user;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.d2;
        if (i > 0) {
            TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            user = X1;
        } else {
            TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            user = M0;
        }
        bm.g3(new du0(this, ij7.s1(this.d2), j, !z, str, user), 200L);
    }

    public final void V() {
        cgb cgbVar = this.f0;
        cgbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(cgbVar, (byte) 1)).setDuration(150L).start();
        int M = bm.M(8.0f);
        cgb cgbVar2 = new cgb(getContext(), this.Y0);
        this.f0 = cgbVar2;
        cgbVar2.setPadding(M, M, M, M);
        this.f0.setAlpha(0.0f);
        this.f0.setScaleX(0.8f);
        this.f0.setScaleY(0.8f);
        this.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.e0.addView(this.f0, x2f.e(40, 40, 3));
        this.R2 = false;
    }

    public final void V0() {
        if (!ij7.s1(this.d2).l5()) {
            return;
        }
        File f = this.p1.f();
        if (f != null && f.exists()) {
            ae8 ae8Var = this.A2;
            if (ae8Var != null) {
                ae8Var.dismiss();
            }
            bm.g3(new id8(this, (byte) 8), 120L);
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
        ofFloat.addUpdateListener(new md8(this, (byte) 2));
        this.D3.addListener(new rd8(this, z, (byte) 1));
        this.D3.setDuration(420L);
        this.D3.setInterpolator(f73.h);
        this.D3.start();
    }

    public final void W0(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.W0(boolean):void");
    }

    public final void X(Runnable runnable) {
        if (ij7.s1(this.d2).x2()) {
            i5.b(this.d2);
            return;
        }
        int i = doa.a0;
        if (i > 0 && this.L2) {
            int i2 = i - 1;
            doa.a0 = i2;
            doa.P(i2);
            de deVar = new de(0, this.c0, getContext());
            deVar.setTitle(fi6.M0(2131744445, null));
            deVar.n(fi6.M0(2131744446, null));
            String M0 = fi6.M0(2131746387, null);
            oe oeVar = new oe(runnable, (byte) 15);
            deVar.m0 = M0;
            deVar.n0 = oeVar;
            String M02 = fi6.M0(2131752564, null);
            fd8 fd8Var = new fd8((byte) 3);
            deVar.o0 = M02;
            deVar.p0 = fd8Var;
            deVar.show();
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
        this.f2 = false;
        this.w2 = true;
        this.c3 = false;
        this.e1 = false;
        this.f1 = false;
        long j = this.c1;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ye8 ye8Var = this.P0;
        ad0 ad0Var = this.O0;
        if (i4 >= 0) {
            if (j == wkc.h(this.d2).e()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.d1 = z5;
            TLRPC.User X1 = ij7.s1(this.d2).X1(Long.valueOf(this.c1));
            TL_account.RequirementToContact P2 = ij7.s1(this.d2).P2(this.c1);
            if (!wkc.h(this.d2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.g1 = z6;
            this.i1 = ri3.j(P2);
            ad0Var.q(X1);
            ye8Var.a.getImageReceiver().U(X1, ad0Var, null);
            L0(this.c1, true, false);
        } else {
            this.d1 = false;
            this.e1 = true;
            if (!this.t1.g(j)) {
                boolean z7 = o21.a;
            } else {
                this.c3 = true;
            }
            TLRPC.Chat M0 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
            boolean V = bf2.V(M0);
            this.f1 = !V;
            if (!V && ij7.s1(this.d2).N0(-this.c1) == null) {
                wl7.a0(this.d2).G0(-this.c1, true, new CountDownLatch(1), false, false, 0);
            }
            if (this.f1 && !bf2.q(M0)) {
                z = true;
            } else {
                z = false;
            }
            this.g1 = z;
            this.i1 = ij7.s1(this.d2).M1(this.c1);
            ad0Var.p(M0);
            ye8Var.a.getImageReceiver().U(M0, ad0Var, null);
            L0(this.c1, true, false);
        }
        if (this.l1 && (this.d1 || this.e1)) {
            yfb yfbVar = this.t1;
            long j2 = this.c1;
            ro6 ro6Var = yfbVar.m;
            htc htcVar = (htc) ro6Var.f(j2);
            if (htcVar == null) {
                htcVar = new htc(yfbVar.a, j2, yfbVar);
                ro6Var.k(j2, htcVar);
            }
            htcVar.b(true);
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
        he8 he8Var = this.D0;
        gmb gmbVar = this.k0;
        int i5 = 8;
        af8 af8Var = this.p1;
        if (z8) {
            l0();
            if (this.C1 == null && (this.f1 || af8Var.f)) {
                f0();
            }
            if (this.C1 != null) {
                TLRPC.Chat M02 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
                ud8 ud8Var = this.C1;
                if (af8Var.f || (!u0() && this.f1 && (bf2.q(M02) || bf2.s0(M02)))) {
                    i5 = 0;
                }
                ud8Var.setVisibility(i5);
                ud8 ud8Var2 = this.C1;
                boolean z9 = af8Var.f;
                p0(true);
                ud8Var2.T1(z9);
                ud8 ud8Var3 = this.C1;
                if (af8Var.f && !p0(true) && (this.W1 || this.C1.X0)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ud8Var3.a2(z4, true);
                vw3 editField = this.C1.getEditField();
                long j3 = this.c1;
                TL_stories.StoryItem storyItem = af8Var.a;
                gmbVar.getClass();
                editField.setText(gmb.y(j3, storyItem));
                this.C1.L1(this.d2, this.c1);
                this.C1.A2(M02, null);
            }
            io ioVar = this.r0;
            s83 s83Var = this.c0;
            if (ioVar == null) {
                io ioVar2 = new io(false, false, false);
                this.r0 = ioVar2;
                ce8 ce8Var = this.e0;
                ioVar2.setCallback(ce8Var);
                this.r0.u(s83Var.i(vxb.A6));
                this.r0.w(bm.M(14.0f));
                this.t0 = new gn(ce8Var);
            }
            ce8 ce8Var2 = this.q0;
            if (ce8Var2 != null && this.s0 == null) {
                io ioVar3 = new io(false, false, false);
                this.s0 = ioVar3;
                ioVar3.setCallback(ce8Var2);
                this.s0.u(s83Var.i(vxb.A6));
                this.s0.w(bm.M(14.0f));
                this.u0 = new gn(ce8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.b1 = getStoriesCount();
            he8Var.invalidate();
            invalidate();
        } else if (this.d1) {
            l0();
            boolean z10 = af8Var.f;
            ce8 ce8Var3 = this.x1;
            if (z10) {
                ce8Var3.setVisibility(8);
                if (this.C1 == null) {
                    f0();
                }
                this.C1.setVisibility(0);
            } else {
                ce8Var3.setVisibility(0);
                ud8 ud8Var4 = this.C1;
                if (ud8Var4 != null) {
                    ud8Var4.setVisibility(8);
                }
            }
            ud8 ud8Var5 = this.C1;
            if (ud8Var5 != null) {
                boolean z11 = af8Var.f;
                p0(true);
                ud8Var5.T1(z11);
                ud8 ud8Var6 = this.C1;
                if (af8Var.f && !p0(true) && (this.W1 || this.C1.X0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ud8Var6.a2(z3, true);
            }
            if (i == -1) {
                ArrayList arrayList = this.a1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(gmbVar.P0));
                    if (indexOf < 0 && !this.a1.isEmpty()) {
                        if (gmbVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (gmbVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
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
            he8Var.invalidate();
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
                if ((this.g1 && !af8Var.f) || this.h1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout.setVisibility(i3);
            }
            xhb xhbVar = this.K1;
            if (xhbVar != null) {
                xhbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            ud8 ud8Var7 = this.C1;
            if (ud8Var7 != null) {
                if (!u0() && !klc.C(this.c1)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ud8Var7.setVisibility(i2);
                ud8 ud8Var8 = this.C1;
                boolean z12 = af8Var.f;
                p0(true);
                ud8Var8.T1(z12);
                ud8 ud8Var9 = this.C1;
                if (af8Var.f && !p0(true) && (this.W1 || this.C1.X0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ud8Var9.a2(z2, true);
                vw3 editField2 = this.C1.getEditField();
                long j4 = this.c1;
                TL_stories.StoryItem storyItem2 = af8Var.a;
                gmbVar.getClass();
                editField2.setText(gmb.y(j4, storyItem2));
                this.C1.L1(this.d2, this.c1);
                TLRPC.UserFull Y1 = ij7.s1(this.d2).Y1(this.c1);
                if (Y1 != null) {
                    this.C1.A2(null, Y1);
                } else {
                    ij7.s1(this.d2).f3(ij7.s1(this.d2).X1(Long.valueOf(this.c1)), this.a2, false, null);
                }
            }
            this.b1 = getStoriesCount();
            ce8 ce8Var4 = this.x1;
            if (ce8Var4 != null) {
                ce8Var4.setVisibility(8);
            }
            he8Var.invalidate();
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
                textView.setText(fi6.M0(2131748541, null));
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
                i = 2131744222;
            } else {
                i = 2131744050;
            }
            textView.setText(fi6.M0(i, null));
        }
        TextView textView3 = this.J1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.J1.setText(fi6.M0(2131744049, null));
        }
    }

    public final void Z() {
        le8 le8Var = this.l0;
        if (le8Var.W.w()) {
            le8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.a1;
        gmb gmbVar = this.k0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.X0;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((xfb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == gmbVar.P0) {
                        this.k1 = i2;
                        return;
                    }
                }
            } else {
                i = 0;
            }
            int indexOf = this.a1.indexOf(Integer.valueOf(gmbVar.P0));
            if (indexOf < 0 && !this.a1.isEmpty()) {
                if (gmbVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (gmbVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                    indexOf = this.a1.size() - 1;
                }
            }
            this.k1 = i + indexOf;
        } else {
            int i3 = gmbVar.e1.get(this.c1, -1);
            this.k1 = i3;
            if (i3 == -1 && !gmbVar.N0 && (peerStories = this.V0) != null && peerStories.max_read_id > 0) {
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
            ((xlb) this.r1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.e3;
        if (c8Var != null && this.d3 != null && c8Var.getVisibility() == 0) {
            if (z) {
                if (Math.abs(gmb.B1 - 0.2f) < 0.05f) {
                    this.e3.setSubtext(fi6.M0(2131743129, null));
                } else if (Math.abs(gmb.B1 - 0.5f) < 0.05f) {
                    this.e3.setSubtext(fi6.M0(2131743131, null));
                } else if (Math.abs(gmb.B1 - 1.0f) < 0.05f) {
                    this.e3.setSubtext(fi6.M0(2131743132, null));
                } else if (Math.abs(gmb.B1 - 1.5f) < 0.05f) {
                    this.e3.setSubtext(fi6.M0(2131743133, null));
                } else {
                    int i = (Math.abs(gmb.B1 - 2.0f) > 0.05f ? 1 : (Math.abs(gmb.B1 - 2.0f) == 0.05f ? 0 : -1));
                    c8 c8Var2 = this.e3;
                    if (i < 0) {
                        c8Var2.setSubtext(fi6.M0(2131743130, null));
                    } else {
                        c8Var2.setSubtext(fi6.a0(null, null, 2131743134, lya.a(gmb.B1).concat("x")));
                    }
                }
            }
            this.d3.x0(z, gmb.B1);
        }
    }

    public final void b0(boolean z) {
        int i;
        if (this.C1 != null && this.G2 && this.B0) {
            id8 id8Var = this.p3;
            bm.r(id8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.t1.B;
            this.C1.Q(true);
            boolean z2 = this.g1;
            af8 af8Var = this.p1;
            if ((z2 && !af8Var.f) || this.h1) {
                this.L2 = false;
                this.C1.setEnabled(false);
                this.C1.V1(" ", z);
            } else if (this.i1 > 0) {
                this.L2 = false;
                this.C1.setEnabled(true);
                this.C1.V1(g9b.U0(fi6.a0(null, null, 2131743484, fi6.E(this.i1, ','))), z);
            } else {
                if (!af8Var.f && tL_storiesStealthMode != null) {
                    int currentTime = ConnectionsManager.getInstance(this.d2).getCurrentTime();
                    int i2 = tL_storiesStealthMode.active_until_date;
                    if (currentTime < i2) {
                        this.L2 = true;
                        int currentTime2 = i2 - ConnectionsManager.getInstance(this.d2).getCurrentTime();
                        int i3 = currentTime2 / 60;
                        int i4 = currentTime2 % 60;
                        Locale locale = Locale.US;
                        String a0 = fi6.a0(null, null, 2131744448, String.format(locale, "%02d:%02d", 99, 99));
                        this.C1.setEnabled(true);
                        int i5 = ((((int) this.C1.getEditField().getPaint().measureText(a0)) * 1.2f) > this.C1.getEditField().getMeasuredWidth() ? 1 : ((((int) this.C1.getEditField().getPaint().measureText(a0)) * 1.2f) == this.C1.getEditField().getMeasuredWidth() ? 0 : -1));
                        ud8 ud8Var = this.C1;
                        if (i5 >= 0) {
                            String a02 = fi6.a0(null, null, 2131744448, "");
                            String format = String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
                            ud8Var.e = a02;
                            ud8Var.f = format;
                            ud8Var.w2(z);
                        } else {
                            ud8Var.V1(fi6.a0(null, null, 2131744449, String.format(locale, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4))), z);
                        }
                        bm.g3(id8Var, 1000L);
                        return;
                    }
                }
                this.L2 = false;
                this.C1.setEnabled(true);
                boolean z3 = af8Var.f;
                ud8 ud8Var2 = this.C1;
                if (z3) {
                    long starsPrice = ud8Var2.getStarsPrice();
                    int i6 = (starsPrice > 0L ? 1 : (starsPrice == 0L ? 0 : -1));
                    ud8 ud8Var3 = this.C1;
                    if (i6 > 0) {
                        ud8Var3.V1(g9b.a1(false, fi6.a0(null, null, 2131751963, fi6.E((int) starsPrice, ',')), this.C1.g7), z);
                        ip2 ip2Var = this.C1.g7[0];
                        if (ip2Var != null) {
                            ip2Var.H = 0.9f;
                            return;
                        }
                        return;
                    }
                    ud8Var3.V1(fi6.M0(2131751964, null), z);
                    return;
                }
                if (this.f1) {
                    i = 2131745890;
                } else {
                    i = 2131745895;
                }
                ud8Var2.V1(fi6.M0(i, null), z);
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        rfb rfbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.W0;
        arrayList.clear();
        gmb gmbVar = this.k0;
        if (gmbVar.N0) {
            if (!gmbVar.S0) {
                arrayList.add(gmbVar.T0);
            }
        } else {
            ArrayList arrayList2 = this.a1;
            int i = 0;
            ArrayList arrayList3 = this.X0;
            if (arrayList2 != null && (rfbVar = gmbVar.O0) != null) {
                if (rfbVar instanceof lfb) {
                    arrayList3.clear();
                    ArrayList E = ij7.s1(this.d2).O1().E(this.c1);
                    String str = ((lfb) gmbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            xfb xfbVar = (xfb) E.get(i2);
                            whb whbVar = xfbVar.c;
                            if (whbVar != null && !whbVar.g && TextUtils.equals(whbVar.K0, str)) {
                                arrayList3.add(xfbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.a1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    xa7 f = gmbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (gmbVar.O0 != null) {
                while (i < gmbVar.O0.i.size()) {
                    arrayList.add(((xa7) gmbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = gmbVar.Q0;
                if (peerStories != null && ri3.n(peerStories.peer) == this.c1) {
                    x = gmbVar.Q0;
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
                gd9 gd9Var = this.S2;
                if (i > 0) {
                    bm.w1(gd9Var.getReactionsWindow().c);
                    return true;
                }
                gd9Var.getReactionsWindow().d();
                return true;
            }
            Q0(false);
            return true;
        }
        fe8 fe8Var = this.K0;
        if (fe8Var != null) {
            sm5 sm5Var = fe8Var.c;
            if (sm5Var != null) {
                sm5Var.f(true);
                fe8Var.c = null;
            }
            fe8Var.b = null;
            fe8Var.invalidate();
            fe8Var.b(false);
        }
        le8 le8Var = this.l0;
        if (le8Var.W.w()) {
            le8Var.W.e(false);
            return true;
        }
        sm5 sm5Var2 = this.g0;
        if (sm5Var2 != null) {
            sm5Var2.f(true);
        }
        sm5 sm5Var3 = this.h0;
        if (sm5Var3 != null) {
            sm5Var3.f(true);
        }
        tm5 tm5Var = this.x2;
        if (tm5Var != null) {
            tm5Var.a();
        }
        we8 we8Var = this.U0;
        if (we8Var != null && we8Var.a) {
            we8Var.a();
            return true;
        }
        ud8 ud8Var = this.C1;
        if (ud8Var != null && ud8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
            boolean z = this.C1.d1;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = fi6.M0(2131751354, null);
                deVar.U = fi6.M0(2131751355, null);
            } else {
                deVar.S = fi6.M0(2131751351, null);
                deVar.U = fi6.M0(2131751352, null);
            }
            alertDialog$Builder.j(fi6.M0(2131751353, null), new gd8(this, (byte) 1));
            alertDialog$Builder.g(fi6.M0(2131751730, null), null);
            ((xlb) this.r1).h(deVar);
            return true;
        }
        gd9 gd9Var2 = this.G1;
        if (gd9Var2 != null && gd9Var2.getReactionsWindow() != null && !this.G1.getReactionsWindow().r) {
            this.G1.getReactionsWindow().d();
            return true;
        }
        ud8 ud8Var2 = this.C1;
        if (ud8Var2 != null && ud8Var2.T0()) {
            int i2 = this.Z1;
            ud8 ud8Var3 = this.C1;
            if (i2 > 0) {
                bm.w1(ud8Var3.getEmojiView());
                return true;
            }
            ud8Var3.N0(true, false, true);
            return true;
        } else if (getKeyboardHeight() >= bm.M(20.0f)) {
            ud8 ud8Var4 = this.C1;
            if (ud8Var4 != null) {
                long j = this.c1;
                TL_stories.StoryItem storyItem = this.p1.a;
                Editable editText = ud8Var4.getEditText();
                this.k0.getClass();
                gmb.N(j, storyItem, editText);
            }
            bm.w1(this.C1);
            return true;
        } else if (le8Var.getVisibility() != 0 || le8Var.getProgressToBlackout() <= 0.0f) {
            return false;
        } else {
            le8Var.D();
            this.H2 = false;
            this.D0.invalidate();
            return true;
        }
    }

    public final void c1(boolean z) {
        String M0;
        int i;
        t02 t02Var;
        boolean z2;
        String M02;
        float f;
        float f2;
        float f3;
        boolean z3;
        int i2;
        boolean z4;
        af8 af8Var = this.p1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem == null) {
            storyItem = af8Var.c;
        }
        boolean z5 = this.e1;
        if (z5 || this.d1) {
            if (storyItem != null) {
                TL_stories.StoryViews storyViews = storyItem.views;
                gmb gmbVar = this.k0;
                ce8 ce8Var = this.e0;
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
                        gnVar.e(true, f2);
                        gn gnVar2 = this.u0;
                        if (gnVar2 != null) {
                            if (this.w0) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            gnVar2.e(true, f3);
                        }
                    }
                    TLRPC.Chat M03 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
                    if ((!this.f1 || (!bf2.q(M03) && !bf2.s0(M03))) && storyItem.views.views_count > 0) {
                        TextView textView = this.b2;
                        if (gmbVar.O0 == null) {
                            M02 = fi6.M0(2131747769, null);
                        } else {
                            M02 = fi6.M0(2131747768, null);
                        }
                        textView.setText(M02);
                        this.b2.setTranslationX(bm.M(16.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "d  ");
                        spannableStringBuilder.setSpan(new ip2(2131231190, 0), spannableStringBuilder.length() - 3, spannableStringBuilder.length() - 2, 0);
                        spannableStringBuilder.append((CharSequence) bm.p0(storyItem.views.views_count, 0));
                        this.b2.setText(spannableStringBuilder);
                    } else {
                        this.b2.setText("");
                    }
                    ViewGroup.LayoutParams layoutParams = ce8Var.getLayoutParams();
                    float M = bm.M(40.0f);
                    if (this.v0) {
                        f = this.r0.d + bm.M(4.0f);
                    } else {
                        f = 0.0f;
                    }
                    layoutParams.width = (int) (M + f);
                    ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin = bm.M(40.0f) + ce8Var.getLayoutParams().width;
                    ce8 ce8Var2 = this.q0;
                    if (ce8Var2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = ce8Var2.getLayoutParams();
                        float M2 = bm.M(40.0f);
                        if (this.w0) {
                            f4 = this.s0.d + bm.M(4.0f);
                        }
                        layoutParams2.width = (int) (M2 + f4);
                        ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin += ce8Var2.getLayoutParams().width;
                        ce8Var2.requestLayout();
                    }
                    this.x1.requestLayout();
                    ce8Var.requestLayout();
                    this.c2.setVisibility(8);
                    this.g2.setVisibility(8);
                    TL_stories.StoryItem storyItem2 = af8Var.a;
                    fe8 fe8Var = this.K0;
                    if (storyItem2 == null) {
                        fe8Var.getClass();
                        return;
                    }
                    for (int i4 = 0; i4 < fe8Var.getChildCount(); i4++) {
                        if (fe8Var.getChildAt(i4) instanceof vjb) {
                            ((vjb) fe8Var.getChildAt(i4)).c(storyItem2.views, z);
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
                            TLObject b2 = ij7.s1(this.d2).b2(storyItem.views.recent_viewers.get(i6).longValue());
                            if (b2 != null) {
                                this.c2.b(i7, this.d2, b2);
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
                        t02Var = this.c2;
                        if (i8 >= i) {
                            break;
                        }
                        t02Var.b(i8, this.d2, null);
                        i8++;
                    }
                    t02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fi6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        ip2 ip2Var = new ip2(2131231989, 0);
                        ip2Var.y = -53704;
                        ip2Var.n = bm.M(0.2f);
                        spannableStringBuilder2.setSpan(ip2Var, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder2.append((CharSequence) "  d ");
                        ip2 ip2Var2 = new ip2(2131231980, 0);
                        ip2Var2.y = -14161823;
                        ip2Var2.n = bm.M(0.2f);
                        spannableStringBuilder2.setSpan(ip2Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                        spannableStringBuilder2.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.b2.setText(spannableStringBuilder2);
                    t02 t02Var2 = this.c2;
                    if (i7 == 0) {
                        t02Var2.setVisibility(8);
                        this.b2.setTranslationX(bm.M(16.0f));
                    } else {
                        t02Var2.setVisibility(0);
                        this.b2.setTranslationX(bm.M(10.0f) + ds1.l(i7, 1, bm.M(20.0f), bm.M(24.0f) + bm.M(13.0f)));
                    }
                    this.g2.setVisibility(0);
                } else {
                    TextView textView2 = this.b2;
                    if (gmbVar.O0 == null) {
                        M0 = fi6.M0(2131747769, null);
                    } else {
                        M0 = fi6.M0(2131747768, null);
                    }
                    textView2.setText(M0);
                    this.b2.setTranslationX(bm.M(16.0f));
                    this.c2.setVisibility(8);
                    this.g2.setVisibility(8);
                }
                ce8Var.getLayoutParams().width = bm.M(40.0f);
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
            o51 o51Var = new o51(this, getContext(), this.c0);
            this.j2 = o51Var;
            o51Var.d3 = new yd8(this);
            o51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.E0();
            o51 o51Var2 = this.j2;
            o51Var2.X0 = true;
            o51Var2.v0();
            o51 o51Var3 = this.j2;
            o51Var3.Y0 = new zd8(this);
            o51Var3.j0().setText(this.C1.getFieldText());
        }
    }

    public final void d1() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        ud8 ud8Var;
        float heightWithTopView;
        float f6;
        float f7;
        float f8;
        float M;
        int i;
        float f9;
        float f10;
        int i2;
        ce8 ce8Var;
        ImageView imageView;
        le8 le8Var;
        ce8 ce8Var2;
        boolean z2;
        float f11;
        gd9 gd9Var;
        float f12;
        int i3;
        float f13;
        float f14;
        float f15 = ((xlb) this.r1).d.W;
        if (this.m2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        gn gnVar = this.p2;
        gnVar.e(false, f);
        int i4 = this.U1;
        if (i4 != 0 && this.V1) {
            f2 = c4f.a(this.i2 / i4, 0.0f, 1.0f);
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
        gnVar2.e(false, f3);
        if (!this.J2) {
            ud8 ud8Var2 = this.C1;
            if (ud8Var2 != null && !TextUtils.isEmpty(ud8Var2.getFieldText())) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            gnVar3.e(false, f14);
        }
        ud8 ud8Var3 = this.C1;
        if (ud8Var3 != null && ud8Var3.o4) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        gnVar4.e(false, f4);
        final ud8 ud8Var4 = this.C1;
        if (ud8Var4 != null) {
            bf8 bf8Var = ud8Var4.Z7;
            f5 = 1.0f;
            int backgroundTop = ud8Var4.getBackgroundTop();
            int i5 = ud8Var4.W7;
            if (i5 != 0 && backgroundTop != i5) {
                int i6 = (ud8Var4.I2 + i5) - backgroundTop;
                ud8Var4.setAnimatedTop(i6);
                bf8Var.w2 = true;
                ValueAnimator valueAnimator = bf8Var.F1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    bf8Var.F1.cancel();
                }
                View view = ud8Var4.v2;
                if (view != null && view.getVisibility() == 0) {
                    ud8Var4.v2.setTranslationY(((1.0f - ud8Var4.getTopViewEnterProgress()) * ud8Var4.v2.getLayoutParams().height) + ud8Var4.I2);
                }
                bf8Var.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i6, 0.0f);
                bf8Var.F1 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        ud8 ud8Var5 = ud8Var4;
                        switch (b) {
                            case 0:
                                ud8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                bf8 bf8Var2 = ud8Var5.Z7;
                                bf8Var2.w2 = true;
                                bf8Var2.invalidate();
                                ud8Var5.invalidate();
                                return;
                            default:
                                ud8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                bf8Var.F1.addListener(new x38(ud8Var4, (byte) 6));
                bf8Var.F1.setDuration(250L);
                bf8Var.F1.setInterpolator(cd2.V);
                bf8Var.F1.start();
                ud8Var4.W7 = 0;
            }
            if (ud8Var4.c4) {
                float scrollY = (ud8Var4.Y7 - ud8Var4.F0.getScrollY()) + (ud8Var4.X7 - ud8Var4.F0.getMeasuredHeight());
                az1 az1Var = ud8Var4.F0;
                az1Var.setOffsetY(az1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ud8Var4.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        ud8 ud8Var5 = ud8Var4;
                        switch (b) {
                            case 0:
                                ud8Var5.setAnimatedTop((int) ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                bf8 bf8Var2 = ud8Var5.Z7;
                                bf8Var2.w2 = true;
                                bf8Var2.invalidate();
                                ud8Var5.invalidate();
                                return;
                            default:
                                ud8Var5.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator2 = ud8Var4.V7;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ud8Var4.V7 = ofFloat2;
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(cd2.V);
                ofFloat2.start();
                ud8Var4.c4 = false;
                bf8Var.d1();
            }
            ud8Var4.getMeasuredHeight();
        } else {
            f5 = 1.0f;
        }
        ud8 ud8Var5 = this.C1;
        if (ud8Var5 != null && ud8Var5.T0()) {
            z = true;
        } else {
            z = false;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        boolean z3 = this.Y1;
        Paint paint = this.O1;
        if (z3) {
            paint.setColor(hp2.f(this.R1, -14933463, vxb.p1(0.44f, -16777216)));
            float f19 = f5;
            paint.setAlpha((int) ((f19 - this.E3) * go4.y(f19, this.S1, paint.getAlpha(), hideInterfaceAlpha)));
        } else {
            paint.setColor(hp2.o(-16777216, (int) ((f5 - this.E3) * 137.70001f * hideInterfaceAlpha)));
        }
        boolean z4 = this.w2;
        gmb gmbVar = this.k0;
        if (z4 || this.A3 != gmbVar.e0 || gnVar.c != this.r2 || this.T1 != this.i2 || f2 != this.R1 || f15 != this.S1 || f16 != gnVar2.c || z || f18 != gnVar4.c || f17 != gnVar3.c) {
            this.w2 = false;
            this.T1 = this.i2;
            int i7 = (gnVar.c > this.r2 ? 1 : (gnVar.c == this.r2 ? 0 : -1));
            he8 he8Var = this.D0;
            if (i7 != 0) {
                he8Var.invalidate();
            }
            if (f15 != 0.0f) {
                he8Var.setLayerType(2, null);
            } else {
                he8Var.setLayerType(0, null);
            }
            this.r2 = gnVar.c;
            this.S1 = f15;
            this.R1 = f2;
            this.A3 = gmbVar.e0;
            float height = this.i2 - (getHeight() - he8Var.getBottom());
            if (this.C1 == null) {
                heightWithTopView = 0.0f;
            } else {
                heightWithTopView = ud8Var.getHeightWithTopView() * f2;
            }
            float max = Math.max(0.0f, height + heightWithTopView);
            float height2 = this.P1 - (getHeight() - he8Var.getBottom());
            ud8 ud8Var6 = this.C1;
            if (ud8Var6 == null) {
                f7 = 0.0f;
            } else {
                float heightWithTopView2 = ud8Var6.getHeightWithTopView();
                if (this.W1) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = heightWithTopView2 * f6;
            }
            float max2 = Math.max(0.0f, height2 + f7);
            ud8 ud8Var7 = this.C1;
            if (ud8Var7 != null) {
                if (this.E1 != null) {
                    ImageView suggestButton = ud8Var7.getSuggestButton();
                    if (suggestButton != null) {
                        this.E1.p(1.0f, -(bm.M(74.0f) - suggestButton.getTranslationX()));
                    }
                    this.E1.setTranslationY(-((getHeight() - this.C1.getY()) + bm.M(6.0f)));
                }
                vw3 editField = this.C1.getEditField();
                zga senderSelectView = this.C1.getSenderSelectView();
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
            pd8 pd8Var = this.m0;
            cv cvVar = pd8Var.c;
            pd8Var.L = M2;
            if (Math.abs(pd8Var.M - max4) > 0.1f) {
                pd8Var.M = max4;
                f9 = 0.8f;
                i2 = 0;
                f10 = 8.0f;
                cvVar.setPadding(bm.M(8.0f), Math.max(0, ((int) max4) - cvVar.getTop()) + bm.M(7.5f), bm.M(8.0f), bm.M(7.5f));
                if (!cvVar.canScrollVertically(1)) {
                    pd8Var.d.g1(0, bm.M(100.0f));
                }
            } else {
                f9 = 0.8f;
                f10 = 8.0f;
                i2 = 0;
            }
            pd8Var.setTranslationY(-pd8Var.L);
            pd8Var.invalidate();
            og6 og6Var = gmbVar.E0;
            if (og6Var != null) {
                og6Var.setKeyboardOffset(max);
            }
            gd9 gd9Var2 = this.G1;
            af8 af8Var = this.p1;
            if (gd9Var2 != null) {
                if (this.R1 > 0.0f && (af8Var == null || !af8Var.f)) {
                    i3 = i2;
                } else {
                    i3 = 8;
                }
                gd9Var2.setVisibility(i3);
            }
            int i8 = i2;
            while (true) {
                int childCount = getChildCount();
                ce8Var = this.q0;
                imageView = this.o0;
                le8Var = this.l0;
                ce8Var2 = this.e0;
                if (i8 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && childAt != this.x1 && childAt.getTag(2131296593) == null && childAt != le8Var.W.m(getContext())) {
                    ud8 ud8Var8 = this.C1;
                    if (ud8Var8 != null && childAt == ud8Var8.getEmojiView()) {
                        childAt.setTranslationY(this.C1.getEmojiView().getMeasuredHeight() - this.i2);
                    } else if (childAt instanceof tm5) {
                        tm5 tm5Var = (tm5) childAt;
                        View view2 = tm5Var.c;
                        if (view2 != null) {
                            tm5Var.d(view2);
                        }
                    } else if (childAt != this.k2 && childAt != he8Var && childAt != imageView && childAt != this.p0 && childAt != ce8Var && childAt != this.x2 && childAt != this.E1 && childAt != ce8Var2 && ((gd9Var = this.S2) == null || gd9Var.getReactionsWindow() == null || childAt != this.S2.getReactionsWindow().c)) {
                        float f20 = this.R1;
                        f20 = (childAt == this.y1 || childAt == this.A1 || childAt == this.B1 || childAt == this.z1) ? 0.0f : 0.0f;
                        float f21 = 1.0f - f20;
                        float M3 = (((((-this.l2) * f21) - (bm.M(7.0f) * f20)) - this.i2) - (bm.M(f10) * f21)) - (bm.M(20.0f) * gmbVar.e0);
                        if (childAt == this.y1 || childAt == this.A1 || childAt == this.B1 || childAt == this.z1) {
                            M3 += this.i2;
                        }
                        if (this.Y1) {
                            f12 = (1.0f - this.S1) * hideInterfaceAlpha;
                        } else {
                            f12 = hideInterfaceAlpha * 1.0f;
                        }
                        if (childAt == this.C2) {
                            M3 = gmbVar.e0 * (-bm.M(20.0f));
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
                            ud8 ud8Var9 = this.C1;
                            if (ud8Var9 == null || childAt != ud8Var9.D2) {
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
            ce8Var2.setAlpha((1.0f - this.E3) * f26);
            if (ce8Var != null) {
                ce8Var.setAlpha((1.0f - this.E3) * f26);
            }
            for (int i9 = 0; i9 < he8Var.getChildCount(); i9++) {
                View childAt2 = he8Var.getChildAt(i9);
                if (childAt2 != null && childAt2 != this.n0) {
                    ye8 ye8Var = this.P0;
                    b6 b6Var = this.W;
                    if (childAt2 != ye8Var && childAt2 != this.U && childAt2 != this.V && childAt2 != b6Var && childAt2 != this.x1 && childAt2 != le8Var && childAt2 != this.d0) {
                        childAt2.setAlpha(hideInterfaceAlpha);
                    } else {
                        if (childAt2 == b6Var) {
                            f11 = this.F2;
                        } else {
                            f11 = 1.0f;
                        }
                        float f27 = this.E3;
                        if (childAt2 == le8Var) {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        } else {
                            childAt2.setAlpha((1.0f - f27) * f11 * hideInterfaceAlpha);
                        }
                    }
                }
            }
            if (this.C1 != null) {
                float M4 = bm.M(40.0f);
                if (!af8Var.f) {
                    if (this.t2) {
                        M4 += bm.M(46.0f);
                    }
                    if (this.u2 && this.e1) {
                        M4 += bm.M(46.0f);
                    }
                    if (ce8Var2.getVisibility() == 0) {
                        M4 = (M4 - bm.M(40.0f)) + ce8Var2.getLayoutParams().width;
                    }
                } else {
                    float M5 = bm.M(46.0f);
                    M4 = bm.M(46.0f);
                    cq7 cq7Var = this.B1;
                    if (cq7Var != null && cq7Var.getVisibility() == 0) {
                        M4 += bm.M(46.0f);
                    }
                    f25 = M5;
                }
                ud8 ud8Var10 = this.C1;
                float f28 = -bm.M(10.0f);
                float f29 = -(bm.M(10.0f) + M4 + f25);
                float f30 = this.R1;
                if ((this.t2 || this.f1) && !af8Var.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ud8Var10.R1(f28, f29, f30, z2);
                if (this.C1.getEmojiView() != null) {
                    this.C1.getEmojiView().setAlpha(this.R1);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        ng6 ng6Var;
        boolean z;
        int i3 = ov7.A5;
        long j = 0;
        gmb gmbVar = this.k0;
        boolean z2 = false;
        if (i != i3 && (i != ov7.C5 || gmbVar.O0 != objArr[0])) {
            if (i == ov7.p3) {
                W0(false);
                return;
            } else if (i == ov7.n4) {
                this.l0.b0.invalidate();
                return;
            } else if (i == ov7.I5) {
                b0(true);
                return;
            } else if (i == ov7.e3) {
                uy n = ij7.s1(this.d2).O1().n();
                if (n != null && n.a(this.d2, 1) && this.r1 != null) {
                    zv0 zv0Var = new zv0(this, (byte) 9);
                    Context X = bm.X(getContext());
                    if (X == null) {
                        X = LaunchActivity.I1;
                    }
                    ((xlb) this.r1).h(new za6(n.b(), this.d2, null, X, zv0Var));
                    return;
                }
                return;
            } else if (i == ov7.l3) {
                TL_account.RequirementToContact P2 = ij7.s1(this.d2).P2(this.c1);
                if (this.c1 >= 0 && !wkc.h(this.d2).p() && (P2 instanceof TL_account.requirementToContactPremium)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.g1 != z || this.i1 != ri3.j(P2)) {
                    this.g1 = z;
                    this.i1 = ri3.j(P2);
                    W0(false);
                    b0(true);
                    return;
                }
                return;
            } else if (i == ov7.V) {
                Object obj = objArr[0];
                if ((obj instanceof TLRPC.ChatFull) && this.c1 == (-((TLRPC.ChatFull) obj).id)) {
                    W0(false);
                    return;
                }
                return;
            } else if (i == ov7.H2) {
                long longValue = ((Long) objArr[0]).longValue();
                if (gmbVar != null && (ng6Var = gmbVar.B0) != null && ng6Var.j() == longValue) {
                    W0(false);
                    ud8 ud8Var = this.C1;
                    if (ud8Var != null) {
                        ud8Var.Q(true);
                        this.C1.F2(true);
                        b0(true);
                    }
                    pd8 pd8Var = this.m0;
                    if (pd8Var != null) {
                        ng6 ng6Var2 = pd8Var.Q;
                        if (ng6Var2 != null) {
                            j = ng6Var2.m();
                        }
                        if (pd8Var.I != j) {
                            pd8Var.e.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == ov7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            } else {
                return;
            }
        }
        xe8 xe8Var = this.r1;
        if (xe8Var == null || !((xlb) xe8Var).d.H0) {
            if (this.l1) {
                b1();
                if (this.b1 == 0) {
                    if (!this.f2) {
                        this.f2 = true;
                        ((xlb) this.r1).j();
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
            TL_stories.PeerStories peerStories = gmbVar.Q0;
            if (peerStories != null) {
                this.t1.U(peerStories, true);
            } else {
                long j2 = this.c1;
                if (j2 != 0) {
                    yfb yfbVar = this.t1;
                    TL_stories.PeerStories x = yfbVar.x(j2);
                    if (x == null) {
                        x = yfbVar.y(j2);
                        z2 = true;
                    }
                    yfbVar.U(x, z2);
                }
            }
            c8 c8Var = this.T0;
            if (c8Var != null) {
                ViewPropertyAnimator animate = c8Var.animate();
                if (this.t1.L(this.c1) && this.p1.e && !doa.b()) {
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
        zx1 zx1Var;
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
        ce8 ce8Var = this.e0;
        if (z) {
            float measuredWidth = (ce8Var.getMeasuredWidth() / 2.0f) + ce8Var.getX() + linearLayout.getX();
            float measuredHeight = (ce8Var.getMeasuredHeight() / 2.0f) + ce8Var.getY() + linearLayout.getY();
            int M = bm.M(24.0f);
            float f = M / 2.0f;
            float U1 = bm.U1(this.X2, measuredWidth - f, f73.g.getInterpolation(this.W2));
            float U12 = bm.U1(this.Y2, measuredHeight - f, this.W2);
            int X1 = bm.X1(this.W2, this.Z2, M);
            if (this.Q2) {
                qm qmVar = this.P2;
                if (qmVar != null) {
                    float f2 = X1;
                    qmVar.setBounds((int) U1, (int) U12, (int) (U1 + f2), (int) (U12 + f2));
                    this.P2.draw(canvas);
                }
            } else {
                float f3 = X1;
                ImageReceiver imageReceiver = this.O2;
                imageReceiver.i0(U1, U12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.R2) {
            float measuredWidth2 = (ce8Var.getMeasuredWidth() / 2.0f) + ce8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (ce8Var.getMeasuredHeight() / 2.0f) + ce8Var.getY() + linearLayout.getY();
            int M2 = bm.M(120.0f);
            if (!this.Q2) {
                float f4 = M2;
                float f5 = f4 / 2.0f;
                float f6 = measuredWidth2 - f5;
                float f7 = measuredHeight2 - f5;
                ImageReceiver imageReceiver2 = this.M2;
                imageReceiver2.i0(f6, f7, f4, f4);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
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
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            zx1 zx1Var2 = ud8Var.n2;
            zx1 zx1Var3 = ud8Var.o2;
            if (ud8Var.getAlpha() != 0.0f && (zx1Var = ud8Var.f1) != null && zx1Var.getParent() != null && ud8Var.f1.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(ud8Var.f1.getX() + zx1Var2.getX() + zx1Var3.getX() + ud8Var.getX(), ud8Var.f1.getY() + zx1Var2.getY() + zx1Var3.getY() + ud8Var.getY());
                if (ud8Var.getAlpha() != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ud8Var.getMeasuredWidth(), ud8Var.getMeasuredHeight(), (int) (ud8Var.getAlpha() * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                ud8Var.f1.draw(canvas2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gd9 gd9Var;
        gd9 gd9Var2;
        k55 k55Var;
        float M;
        float f;
        if (view == this.E2) {
            canvas.save();
            canvas.clipRect(0.0f, this.E2.getY(), getMeasuredWidth(), this.E2.getY() + this.E2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        ud8 ud8Var = this.C1;
        Paint paint = this.O1;
        ce8 ce8Var = this.e0;
        ze8 ze8Var = this.Y0;
        if (view == ud8Var) {
            float f2 = this.R1;
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            af8 af8Var = this.p1;
            if (i > 0 && !af8Var.f) {
                ze8Var.l.setAlpha((int) (f2 * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ze8Var.l);
            }
            RectF rectF = ze8Var.h;
            RectF rectF2 = ze8Var.i;
            RectF rectF3 = ze8Var.j;
            rectF.set(this.C1.getX(), this.C1.getY() + this.C1.getAnimatedTop() + bm.M(1.33f), this.C1.getX() + this.C1.getMeasuredWidth(), this.C1.getY() + this.C1.getMeasuredHeight());
            float M2 = bm.M(40.0f);
            if (!af8Var.f) {
                if (this.t2) {
                    M2 += bm.M(46.0f);
                }
                if (this.u2 && this.e1) {
                    M2 += bm.M(46.0f);
                }
                if (ce8Var != null && ce8Var.getVisibility() == 0) {
                    M2 = (M2 - bm.M(40.0f)) + ce8Var.getLayoutParams().width;
                }
                M = 0.0f;
            } else {
                M = bm.M(46.0f);
                M2 = bm.M(46.0f);
                cq7 cq7Var = this.B1;
                if (cq7Var != null && cq7Var.getVisibility() == 0) {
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
            this.C1.getEditField().setTranslationY(go4.z(1.0f, this.R1, -bm.M(2.0f), f));
            float M3 = bm.M(50.0f) / 2.0f;
            bm.Y1(this.R1, rectF2, ze8Var.h, rectF3);
            rm0 rm0Var = this.M1;
            if (rm0Var != null) {
                rm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                rm0Var.s(M3);
                rm0Var.setAlpha((int) ((1.0f - this.E3) * (1.0f - this.S1) * 255.0f * getHideInterfaceAlpha()));
                rm0Var.draw(canvas);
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
        } else if (ud8Var != null && ud8Var.U0(view)) {
            float M4 = bm.M(30.0f);
            RectF rectF4 = ze8Var.k;
            RectF rectF5 = ze8Var.k;
            rectF4.set(0.0f, view.getY() + bm.M(1.0f), getWidth(), bm.M(20.0f) + getHeight());
            this.B3.rewind();
            this.B3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.B3);
            rm0 rm0Var2 = this.N1;
            if (rm0Var2 != null) {
                rm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                rm0Var2.t(M4, M4, M4, M4);
                rm0Var2.setAlpha(255);
                rm0Var2.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF5, M4, M4, paint);
            }
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            if (view == this.G1 && this.C1 != null) {
                view.setTranslationY(((this.C1.getY() + this.C1.getAnimatedTop()) + (-gd9Var.getMeasuredHeight())) - bm.M(18.0f));
            } else {
                if (view == this.S2) {
                    view.setTranslationY((this.p0.getY() + (ce8Var.getY() + (-(gd9Var2.getMeasuredHeight() - this.S2.getPaddingBottom())))) - bm.M(18.0f));
                } else {
                    he8 he8Var = this.D0;
                    if (view == he8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (k55Var = this.h3) != null && !k55Var.r) {
                        RecordingCanvas h = k55Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(hp2.f(0.2f, -16777216, -1));
                        h.translate(he8Var.getX(), he8Var.getY());
                        view.draw(h);
                        k55Var.i();
                    }
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.y1 == null && getContext() != null) {
            op2 op2Var = new op2(getContext(), this.i3);
            this.y1 = op2Var;
            op2Var.setOnClickListener(new jd8(this, (byte) 5));
            addView(this.y1, x2f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void f0() {
        s83 s83Var = this.c0;
        ud8 ud8Var = new ud8(this, bm.X(getContext()), this, new yv0(s83Var, (byte) 4));
        this.C1 = ud8Var;
        vw3 editField = ud8Var.getEditField();
        editField.getClass();
        nw3 nw3Var = new nw3(editField, (byte) 0);
        editField.u0 = nw3Var;
        nw3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        nw3 nw3Var2 = new nw3(editField, (byte) 1);
        editField.v0 = nw3Var2;
        nw3Var2.b = 5;
        nw3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.C1.getEditField().setScaleX(0.0f);
        this.C1.setOverrideKeyboardAnimation(true);
        this.C1.setClipChildren(false);
        this.C1.setDelegate(new vd8(this));
        setDelegate(this.C1);
        ud8 ud8Var2 = this.C1;
        ud8Var2.i6 = false;
        ud8Var2.j6 = true;
        if (this.p1.f) {
            ud8Var2.F1(false, false, false);
        } else {
            ud8Var2.F1(true, true, false);
        }
        this.C1.updateColors();
        ud8 ud8Var3 = this.C1;
        ud8Var3.k6 = true;
        addView(ud8Var3, x2f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.o3 != null) {
            this.C1.F2(false);
        }
        this.C1.v3 = this.a2;
        k40 k40Var = this.n2;
        ((ArrayList) k40Var.g).add(this.D0);
        ((ArrayList) k40Var.g).add(this);
        if (this.B0) {
            this.C1.i1();
        }
        b0(false);
        if (u0()) {
            this.C1.setVisibility(8);
        }
        c12 c12Var = new c12(getContext(), s83Var, this.i3, this.g3);
        this.D1 = c12Var;
        c12Var.setOnClickListener(new gd8(this, (byte) 2));
        addView(this.D1, x2f.e(57, 300, 85));
        this.D1.setVisibility(8);
        this.C1.setSideButtonsForAttach(this.D1);
        this.j0 = getChildCount();
    }

    public final void g0() {
        if (this.K1 != null) {
            return;
        }
        xhb xhbVar = new xhb(getContext(), this.c0);
        this.K1 = xhbVar;
        xhbVar.setOnClickListener(new jd8(this, (byte) 7));
        this.K1.setAlpha(0.0f);
        this.K1.setVisibility(8);
        addView(this.K1, x2f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        he8 he8Var = this.D0;
        Bitmap createBitmap = Bitmap.createBitmap(he8Var.getWidth(), he8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.k1;
    }

    public yfb getStoriesController() {
        return ij7.s1(this.d2).O1();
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
            cq7 cq7Var = new cq7(getContext(), this.i3);
            this.B1 = cq7Var;
            cq7Var.setOnClickListener(new jd8(this, (byte) 9));
            cq7 cq7Var2 = this.B1;
            ng6 ng6Var = ng6.N;
            boolean z2 = true;
            if (ng6Var != null && ng6Var.r()) {
                z = true;
            } else {
                z = false;
            }
            cq7Var2.b(z, false);
            cq7 cq7Var3 = this.B1;
            ng6 ng6Var2 = ng6.N;
            if (ng6Var2 != null && !ng6Var2.G) {
                z2 = false;
            }
            cq7Var3.a(z2, false);
            addView(this.B1, x2f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        }
    }

    public final void i0() {
        if (this.A1 == null && getContext() != null) {
            this.z1 = new j38(getContext(), this.d2);
            k38 k38Var = new k38(getContext(), this.z1, this.i3);
            this.A1 = k38Var;
            k38Var.setOnClickListener(new jd8(this, (byte) 10));
            this.A1.setOnLongClickListener(new ld8(this, (byte) 1));
            addView(this.A1, x2f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
            addView(this.z1, x2f.d(200, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        imageView.setImageResource(2131231985);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.I1 = textView;
        textView.setTextColor(-8026747);
        this.I1.setTextSize(1, 16.0f);
        TextView textView2 = this.I1;
        if (this.f1) {
            i = 2131744222;
        } else {
            i = 2131744050;
        }
        textView2.setText(fi6.M0(i, null));
        TextView textView3 = new TextView(getContext());
        this.J1 = textView3;
        textView3.setTextColor(-1);
        this.J1.setTextSize(1, 12.0f);
        TextView textView4 = this.J1;
        int M = bm.M(40.0f);
        textView4.setBackground(vxb.g0(M, M, M, M, 452984831, 855638015, 855638015));
        this.J1.setGravity(17);
        h9f.a(this.J1);
        this.J1.setText(fi6.M0(2131744049, null));
        this.J1.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        this.H1.addView(imageView, x2f.t(22, 22, 16, 12, 1, 4, 0));
        this.H1.addView(this.I1, x2f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.H1.addView(this.J1, x2f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.C1.addView(this.H1, x2f.d(-1, -1.0f, 119, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.C2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.C2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.C2.setTextColor(hp2.f(0.5f, -16777216, -1));
        this.C2.setGravity(19);
        this.C2.setText(fi6.M0(2131744048, null));
        addView(this.C2, x2f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void l0() {
        if (this.x1 != null) {
            return;
        }
        ce8 ce8Var = new ce8(this, getContext(), (byte) 0);
        this.x1 = ce8Var;
        ce8Var.setClickable(true);
        addView(this.x1, x2f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        n91 n91Var = new n91(this, getContext());
        this.g2 = n91Var;
        n91Var.setOnClickListener(new jd8(this, (byte) 8));
        this.x1.addView(this.g2, x2f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        t02 t02Var = new t02((byte) 1, getContext(), false);
        this.c2 = t02Var;
        t02Var.setAvatarsTextSize(bm.M(18.0f));
        this.x1.addView(this.c2, x2f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextSize(1, 14.0f);
        this.b2.setTextColor(-1);
        this.x1.addView(this.b2, x2f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.Y0.s);
        n91 n91Var2 = this.g2;
        int M = bm.M(15.0f);
        int o = hp2.o(-1, 120);
        n91Var2.setBackground(vxb.g0(M, M, M, M, 0, o, o));
        imageView.setBackground(vxb.K(hp2.o(-1, 120), -bm.M(2.0f), -bm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (!u0() && !this.p1.f) {
            boolean p = wkc.h(this.d2).p();
            s83 s83Var = this.c0;
            if (p) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232403, fi6.M0(2131744447, null), false, s83Var).setOnClickListener(new jd8(this, (byte) 12));
                return;
            }
            Drawable drawable = getContext().getDrawable(2131232179);
            drawable.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            qd8 qd8Var = new qd8(getContext().getDrawable(2131232391), drawable, (byte) 0);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232403, fi6.M0(2131744447, null), false, s83Var);
            c.setOnClickListener(new jd8(this, (byte) 13));
            c.setIcon(qd8Var);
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
        textView.setText(fi6.M0(2131744010, null));
        int i = vxb.A6;
        s83 s83Var = this.c0;
        xyb.X(textView, i, s83Var);
        TextView textView2 = new TextView(getContext());
        h9f.a(textView2);
        textView2.setText(fi6.M0(2131754215, null));
        int i2 = vxb.Bi;
        xyb.X(textView2, i2, s83Var);
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 15.0f);
        int M = bm.M(8.0f);
        int i3 = vxb.xi;
        int u0 = vxb.u0(i3, s83Var);
        int o = hp2.o(vxb.u0(i2, s83Var), 30);
        tv9 g0 = vxb.g0(M, M, M, M, u0, o, o);
        tyb M2 = xyb.M(i3);
        tyb g = xyb.g(i2, 30);
        textView2.setBackground(g0);
        xyb.j(textView2, g0, M2, g, s83Var);
        textView2.setOnClickListener(new jd8(this, (byte) 6));
        linearLayout.addView(textView, x2f.o(-1, -2));
        linearLayout.addView(textView2, x2f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, x2f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.D0.addView(frameLayout);
        this.B2 = frameLayout;
    }

    public final void o0() {
        int i;
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        if (u0()) {
            i = 2131751523;
        } else {
            i = 2131751446;
        }
        String M0 = fi6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (u0()) {
            i2 = 2131751524;
        } else {
            i2 = 2131751447;
        }
        deVar.U = fi6.M0(i2, null);
        alertDialog$Builder.j(fi6.M0(2131751557, null), new gd8(this, (byte) 0));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new fd8((byte) 2));
        ((xlb) this.r1).h(deVar);
        deVar.i();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0 = true;
        this.F0.I();
        this.H0.I();
        this.G0.I();
        this.M2.I();
        this.O2.I();
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            ud8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i < arrayList.size()) {
                ((oc9) arrayList.get(i)).b(true);
                i++;
            } else {
                ov7.f(this.d2).b(this, ov7.V);
                ov7.f(this.d2).b(this, ov7.H2);
                ov7.f(this.d2).b(this, ov7.A5);
                ov7.f(this.d2).b(this, ov7.p3);
                ov7.f(this.d2).b(this, ov7.C5);
                ov7.f(this.d2).b(this, ov7.I5);
                ov7.f(this.d2).b(this, ov7.e3);
                ov7.f(this.d2).b(this, ov7.l3);
                ov7.f(this.d2).b(this, ov7.E);
                ov7.e().b(this, ov7.n4);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0 = false;
        this.F0.K();
        this.H0.K();
        this.G0.K();
        this.M2.K();
        this.O2.K();
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            ud8Var.h1();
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
                ((oc9) arrayList.get(i)).b(false);
                i++;
            } else {
                ov7.f(this.d2).n(this, ov7.V);
                ov7.f(this.d2).n(this, ov7.H2);
                ov7.f(this.d2).n(this, ov7.A5);
                ov7.f(this.d2).n(this, ov7.p3);
                ov7.f(this.d2).n(this, ov7.C5);
                ov7.f(this.d2).n(this, ov7.I5);
                ov7.f(this.d2).n(this, ov7.e3);
                ov7.f(this.d2).n(this, ov7.l3);
                ov7.f(this.d2).n(this, ov7.E);
                ov7.e().n(this, ov7.n4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.R1 = -1.0f;
        this.w2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        ng6 ng6Var;
        TLRPC.Peer l;
        long e = wkc.h(this.d2).e();
        int i = (this.c1 > 0L ? 1 : (this.c1 == 0L ? 0 : -1));
        gmb gmbVar = this.k0;
        if (i < 0) {
            ng6 ng6Var2 = gmbVar.B0;
            if (ng6Var2 != null && z) {
                TLRPC.Peer l2 = ng6Var2.l();
                TLRPC.Chat M0 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
                if (gmbVar.B0.o() || bf2.w(14, M0)) {
                    if (l2 == null || this.c1 == ri3.n(l2) || ri3.n(l2) == wkc.h(this.d2).e()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } else if (gmbVar != null && (ng6Var = gmbVar.B0) != null && ng6Var.o()) {
            if (!z || (l = gmbVar.B0.l()) == null || this.c1 == ri3.n(l) || ri3.n(l) == e || this.c1 == e) {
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
        he8 he8Var = this.D0;
        canvas.scale(i / he8Var.getMeasuredWidth(), i2 / he8Var.getMeasuredHeight());
        this.F0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(pjb pjbVar, TL_stories.StoryItem storyItem) {
        int i;
        View[] viewPages;
        xe8 xe8Var = this.r1;
        Context context = getContext();
        if (storyItem.pinned) {
            i = Integer.MAX_VALUE;
        } else {
            i = storyItem.expire_date - storyItem.date;
        }
        rjb rjbVar = new rjb(context, i, this.c0);
        rjbVar.M0(pjbVar);
        rs1 rs1Var = rjbVar.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof ljb) {
                    ((ljb) view).f(false);
                }
            }
        }
        rjbVar.G0(true);
        rjbVar.J1 = new et6(this, storyItem, (byte) 29);
        ((xlb) xe8Var).h(rjbVar);
    }

    public final boolean s0(android.view.ViewGroup r11, float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf8.s0(android.view.ViewGroup, float, float, boolean):boolean");
    }

    public void setAccount(int i) {
        this.d2 = i;
        this.t1 = ij7.s1(i).g0;
        this.L0.b = i;
        gd9 gd9Var = this.G1;
        if (gd9Var != null) {
            gd9Var.setCurrentAccount(i);
            this.G1.m(null, null, true);
        }
        gd9 gd9Var2 = this.S2;
        if (gd9Var2 != null) {
            gd9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(xe8 xe8Var) {
        this.r1 = xe8Var;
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
                dd7 dd7Var = this.w3;
                if (z) {
                    bm.r(dd7Var);
                    bm.g3(dd7Var, 250L);
                    return;
                }
                bm.r(dd7Var);
                gmb gmbVar = ((xlb) this.r1).d;
                gmbVar.l1 = true;
                gmbVar.U();
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.s1 != z) {
            this.s1 = z;
            hm hmVar = this.F0;
            if (z) {
                hmVar.x0();
                hmVar.u0 = false;
            } else {
                hmVar.w0(false);
                hmVar.u0 = true;
            }
            this.y0 = 0L;
            this.D0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        he8 he8Var = this.D0;
        float x2 = view.getX() + he8Var.getX() + x;
        float y = view.getY() + he8Var.getY() + getY();
        if (motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + view.getWidth() && motionEvent.getY() >= y && motionEvent.getY() <= y + view.getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        rfb rfbVar;
        gmb gmbVar = this.k0;
        if (gmbVar != null && (rfbVar = gmbVar.O0) != null && rfbVar.e == 4) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        TLRPC.User X1;
        if (u0() && (X1 = ij7.s1(this.d2).X1(Long.valueOf(this.k0.O0.d))) != null && X1.bot && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        float f;
        this.E3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = (-bm.M(8.0f)) * this.E3;
        ye8 ye8Var = this.P0;
        ye8Var.setTranslationY(f2);
        ye8Var.setAlpha(1.0f - this.E3);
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
        ce8 ce8Var = this.x1;
        if (ce8Var != null) {
            ce8Var.setTranslationY(bm.M(8.0f) * this.E3);
            this.x1.setAlpha(1.0f - this.E3);
        }
        sjb sjbVar = this.d0;
        if (sjbVar != null) {
            sjbVar.setTranslationY((-bm.M(8.0f)) * this.E3);
            sjbVar.setAlpha(1.0f - this.E3);
        }
        this.l0.setAlpha(1.0f - this.E3);
        xe8 xe8Var = this.r1;
        if (xe8Var == null) {
            f = 0.0f;
        } else {
            f = ((xlb) xe8Var).d.W;
        }
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        ce8 ce8Var2 = this.e0;
        if (ce8Var2 != null) {
            ce8Var2.setAlpha((1.0f - this.E3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.o0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.E3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ce8 ce8Var3 = this.q0;
        if (ce8Var3 != null) {
            ce8Var3.setAlpha((1.0f - this.E3) * (1.0f - f) * hideInterfaceAlpha);
        }
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            ud8Var.setAlpha(1.0f - this.E3);
            invalidate();
        }
        this.D0.invalidate();
    }

    public final void y0(ud9 ud9Var) {
        boolean z;
        boolean z2;
        int i;
        TLRPC.Reaction reaction;
        af8 af8Var = this.p1;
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
        if (reaction2 != null && ud9Var == null) {
            V();
            this.t1.i0(this.c1, af8Var.a, null);
        } else if (ud9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(this.d2).r.get("❤");
            if (tL_availableReaction != null) {
                this.Q2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = qd9.a();
                qt5 b = qt5.b(document);
                ImageReceiver imageReceiver = this.M2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.R2 = true;
                this.t1.i0(this.c1, af8Var.a, ud9.c(tL_availableReaction));
            }
        } else {
            V();
            this.t1.i0(this.c1, af8Var.a, ud9Var);
        }
        TL_stories.StoryItem storyItem2 = af8Var.a;
        ce8 ce8Var = this.e0;
        if (storyItem2 != null && (reaction = storyItem2.sent_reaction) != null) {
            z = !z;
            this.f0.setReaction(ud9.d(reaction));
            ce8Var.setContentDescription(fi6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z2 = true;
        } else {
            this.f0.setReaction(null);
            ce8Var.setContentDescription(fi6.M0(2131754846, null));
            z2 = false;
        }
        if (this.e1 && z) {
            TL_stories.StoryItem storyItem3 = af8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = af8Var.a.views;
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
        TL_stories.StoryItem storyItem4 = af8Var.a;
        xd9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        ng6 ng6Var;
        boolean z;
        if (this.o3 == null) {
            gmb gmbVar = this.k0;
            if (gmbVar != null && (ng6Var = gmbVar.B0) != null) {
                TLRPC.GroupCall groupCall = ng6Var.s;
                if (groupCall == null) {
                    z = false;
                } else {
                    z = !groupCall.messages_enabled;
                }
                if (z) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = ij7.s1(this.d2).L1(this.c1, true);
            this.o3 = L1;
            ud8 ud8Var = this.C1;
            if (ud8Var != null && L1 != null) {
                ud8Var.F2(true);
            }
        }
    }
}
