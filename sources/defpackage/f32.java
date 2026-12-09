package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public class f32 extends iz implements zu7, qy0, ab4 {
    public final io A0;
    public m52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final io B0;
    public s92 B1;
    public final z12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public y52 C1;
    public final a22 C2;
    public int C3;
    public p1 C4;
    public final sc D0;
    public boolean D1;
    public final ra6 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final y22 E2;
    public RecyclerView E3;
    public de E4;
    public final sc F0;
    public final t22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public wc1 G4;
    public boolean H0;
    public t22 H1;
    public boolean H2;
    public int H3;
    public final m35 H4;
    public boolean I0;
    public t22 I1;
    public final io I2;
    public int I3;
    public final q45 I4;
    public int J0;
    public final qm0 J1;
    public float J2;
    public RecyclerView J3;
    public final s45 J4;
    public c K0;
    public final qm0 K1;
    public int K2;
    public final y K3;
    public final sm0 K4;
    public int L0;
    public final b22 L1;
    public pa7 L2;
    public boolean L3;
    public final us0 L4;
    public int M0;
    public final z12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final c22 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final bm1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final z12 Q1;
    public boolean Q2;
    public final l22 Q3;
    public kt5 R0;
    public final h22 R1;
    public boolean R2;
    public fya R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final b78 T0;
    public final RectF T1;
    public boolean T2;
    public yo1 T3;
    public t92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public mt5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final y12 X1;
    public boolean X2;
    public boolean X3;
    public b52 Y0;
    public final f22 Y1;
    public boolean Y2;
    public int Y3;
    public m32 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public gh0 a2;
    public float a3;
    public final nd a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final wy b4;
    public final e45 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final e45 d1;
    public boolean d2;
    public z22 d3;
    public final Paint d4;
    public final x12 e1;
    public final float e2;
    public l82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final jz f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final xta h2;
    public final boolean h3;
    public final nn0 h4;
    public float i1;
    public final z52 i2;
    public boolean i3;
    public boolean i4;
    public final l22 j1;
    public boolean j2;
    public final ArrayList j3;
    public t22 j4;
    public final e k1;
    public gua k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final eua l2;
    public boolean l3;
    public Runnable l4;
    public az1 m1;
    public final eua m2;
    public int m3;
    public byte m4;
    public vy0 n1;
    public final eua n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final eua o2;
    public final b32 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public s42 q1;
    public final t7 q2;
    public boolean q3;
    public boolean q4;
    public p32 r1;
    public final mn7 r2;
    public boolean r3;
    public float r4;
    public final nn0 s0;
    public x82 s1;
    public final t7 s2;
    public boolean s3;
    public boolean s4;
    public final nn0 t0;
    public x82 t1;
    public yl5 t2;
    public final ds0 t3;
    public boolean t4;
    public final nn0 u0;
    public l62 u1;
    public final t7 u2;
    public t22 u3;
    public boolean u4;
    public final nn0 v0;
    public l52 v1;
    public final ny0 v2;
    public boolean v3;
    public j62 v4;
    public final nn0 w0;
    public y72 w1;
    public final t7 w2;
    public int w3;
    public boolean w4;
    public final nn0 x0;
    public d42 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final aj9 y0;
    public c92 y1;
    public final o22 y2;
    public boolean y3;
    public File y4;
    public iw1 z0;
    public m52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public f32(Context context, e eVar, boolean z, boolean z2, boolean z3, final iwb iwbVar) {
        super(context, iwbVar);
        q45 q45Var;
        sm0 sm0Var;
        sm0 sm0Var2;
        v45 v45Var;
        v45 v45Var2;
        m35 m35Var;
        boolean z4;
        int i;
        int i2;
        hr hrVar;
        int M;
        t63 t63Var = t63.h;
        this.s0 = new nn0(0, this, t63Var, 380L, false);
        this.t0 = new nn0(1, this, t63Var, 380L, false);
        this.u0 = new nn0(2, this, t63Var, 380L, false);
        this.v0 = new nn0(3, this, t63Var, 380L, false);
        this.w0 = new nn0(4, this, t63Var, 380L, true);
        this.x0 = new nn0(5, this, t63Var, 320L, false);
        aj9 aj9Var = new aj9(new h12(this, (byte) 1), t63Var, 380L);
        this.y0 = aj9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new l22(this, (byte) 0);
        this.o1 = false;
        t22[] t22VarArr = new t22[14];
        this.F1 = t22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        fid fidVar = new fid(this, (byte) 20);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = njc.t0;
        this.N2 = i3;
        this.O2 = true;
        this.P2 = true;
        this.Q2 = true;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.W2 = -1;
        this.X2 = true;
        this.c3 = bm.M(85.0f);
        this.f3 = new jz();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new Object();
        this.t3 = new ds0(this, (byte) 4);
        this.z3 = 1.0f;
        oo6 oo6Var = new oo6(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new bm1(this, (byte) 3);
        this.Q3 = new l22(this, (byte) 1);
        this.Y3 = Integer.MAX_VALUE;
        this.Z3 = Integer.MIN_VALUE;
        this.a4 = new nd(this, (byte) 3);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new nn0(6, this, t63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        s45 s45Var = new s45();
        this.J4 = s45Var;
        s45Var.a(nwb.w0(nwb.d6, this.a));
        this.e.G.add(new w35(s45Var, new h12(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && bna.f()) {
            m35 m35Var2 = new m35();
            this.H4 = m35Var2;
            v45 v45Var3 = new v45(s45Var);
            v45Var3.f = s45Var;
            v45Var3.h = m35Var2.d(2);
            v45Var = new v45(null);
            v45Var.f = s45Var;
            v45Var.h = m35Var2.d(3);
            q45Var = m35Var2.d(1);
            this.I4 = q45Var;
            sm0Var = new sm0(v45Var3, v45Var, s45Var);
            this.K4 = sm0Var;
            sm0Var.k = true;
            if (be6.e(262144)) {
                M = bm.M(8.0f);
            } else {
                M = bm.M(48.0f);
            }
            int i4 = M;
            sm0Var.d = i4;
            sm0Var.e = i4;
            sm0 sm0Var3 = new sm0(v45Var, v45Var, s45Var);
            m35Var = m35Var2;
            sm0Var3.k = true;
            int M2 = bm.M(48.0f);
            sm0Var3.d = M2;
            sm0Var3.e = M2;
            sm0Var2 = sm0Var3;
            v45Var2 = v45Var3;
        } else {
            this.H4 = null;
            q45Var = u45.a;
            this.I4 = q45Var;
            sm0Var = new sm0(s45Var, s45Var, s45Var);
            this.K4 = sm0Var;
            sm0Var2 = new sm0(s45Var, s45Var, s45Var);
            v45Var = null;
            v45Var2 = null;
            m35Var = null;
        }
        q45 q45Var2 = q45Var;
        this.L4 = new us0(this, (byte) 3);
        this.b4 = new wy(this.s, this.r);
        this.f4 = nwb.w0(nwb.h5, this.a);
        this.h3 = z;
        if ((eVar instanceof kw1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.l1 = z4;
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        dv7.f(i3).b(this, dv7.V0);
        dv7.f(i3).b(this, dv7.b5);
        dv7.f(i3).b(this, dv7.k5);
        dv7.f(i3).b(this, dv7.H1);
        arrayList.add(rect);
        o22 o22Var = new o22(this, context);
        this.y2 = o22Var;
        o22Var.setDelegate(new p22(this));
        this.d = o22Var;
        o22Var.addOnAttachStateChangeListener(new id(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        o22 o22Var2 = this.d;
        int i5 = this.w;
        o22Var2.setPadding(i5, 0, i5, 0);
        a aVar = new a(context, iwbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(bm.M(46.0f));
        aVar.setBackButtonDrawable(new oe0(false));
        int i6 = nwb.j5;
        lxb.l(aVar, 1, i6, iwbVar);
        sm0 sm0Var4 = sm0Var2;
        int i7 = nwb.I5;
        lxb.l(aVar, 3, i7, iwbVar);
        lxb.l(aVar, 5, i6, iwbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new q22(this, (byte) 0));
        xta xtaVar = new xta(context, iwbVar);
        this.h2 = xtaVar;
        sm0 sm0Var5 = sm0Var;
        xtaVar.setBackButtonDrawable(new oe0(false));
        xtaVar.setTitleGlass(true);
        xtaVar.setAlpha(0.0f);
        xtaVar.setVisibility(4);
        xtaVar.setMenuOverlayProvider(new gh0(this, (byte) 1));
        this.i2 = new z52(aVar, xtaVar, fidVar);
        xtaVar.setActionBarMenuOnItemClick(new q22(this, (byte) 1));
        eua a = xtaVar.E().a(-100, 2131231250);
        this.l2 = a;
        a.setContentDescription(kh6.M0(2131754834, null));
        a.Y(false, false);
        dua menu = xtaVar.getMenu();
        mn7 mn7Var = new mn7();
        this.r2 = mn7Var;
        menu.getClass();
        eua b = menu.b(-101, 0, null, mn7Var, bm.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(kh6.M0(2131754834, null));
        b.Y(false, false);
        eua a2 = xtaVar.getMenu().a(-102, 2131232512);
        this.n2 = a2;
        a2.setContentDescription(kh6.M0(2131745500, null));
        a2.Y(false, false);
        eua a3 = xtaVar.getMenu().a(-103, 2131231250);
        this.o2 = a3;
        a3.setContentDescription(kh6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        v45 v45Var4 = v45Var;
        t7 t7Var = new t7(context, null, 0, nwb.w0(i6, this.a), false, iwbVar);
        this.q2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(kh6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new h12(this, (byte) 11));
        t7Var.setAdditionalYOffset(bm.M(72.0f));
        t7Var.setTranslationX(bm.M(1.0f));
        pg0 f0 = nwb.f0(nwb.w0(i7, this.a), 6, -1);
        hxb M3 = lxb.M(i7);
        t7Var.setBackground(f0);
        lxb.j(t7Var, f0, null, M3, iwbVar);
        t7 t7Var2 = new t7(context, null, 0, nwb.w0(i6, this.a), false, iwbVar);
        this.s2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new mn7());
        t7Var2.setContentDescription(kh6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(bm.M(72.0f));
        t7Var2.setTranslationX(-bm.M(3.0f));
        pg0 f02 = nwb.f0(nwb.w0(i7, this.a), 6, -1);
        hxb M4 = lxb.M(i7);
        t7Var2.setBackground(f02);
        lxb.j(t7Var2, f02, null, M4, iwbVar);
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                a42 a42Var;
                int i8;
                byte b2 = r2;
                f32 f32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = f32Var.h1;
                        if (!z5) {
                            f32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = f32Var.h1;
                        if (z6) {
                            f32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        f32Var.H0();
                        return;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i9);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            if (!h0) {
                                i8 = 2131748567;
                            } else {
                                i8 = 2131748568;
                            }
                            yl5Var2.u(bm.V2(kh6.M0(i8, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i6;
            t7 t7Var3 = new t7(context, null, 0, nwb.w0(i6, this.a), false, iwbVar);
            this.u2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(2131232512);
            t7Var3.setContentDescription(kh6.M0(2131745500, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-bm.M(42.0f));
            pg0 f03 = nwb.f0(nwb.w0(i7, this.a), 6, -1);
            hxb M5 = lxb.M(i7);
            t7Var3.setBackground(f03);
            lxb.j(t7Var3, f03, null, M5, iwbVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        } else {
            i = i6;
        }
        t7 t7Var4 = new t7(context, null, 0, nwb.w0(i, this.a), false, iwbVar);
        this.w2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(2131231250);
        t7Var4.setContentDescription(kh6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        pg0 f04 = nwb.f0(nwb.w0(i7, this.a), 3, -1);
        hxb M6 = lxb.M(i7);
        t7Var4.setBackground(f04);
        lxb.j(t7Var4, f04, null, M6, iwbVar);
        t7Var4.e(1, 2131232054, kh6.M0(2131744467, null)).setOnClickListener(new View.OnClickListener(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                kw1 kw1Var;
                byte b2 = r3;
                iwb iwbVar2 = iwbVar;
                final f32 f32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        f32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = f32Var.k1;
                        r0.T1(null, eVar2, iwbVar2);
                        PhotoViewer.r0().U1(f32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i8 = f32Var.W2;
                        boolean z7 = f32Var.X2;
                        r02.h = i8;
                        r02.n = z7;
                        if (!f32Var.d3.w()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            f32Var.j(f32Var.b.findFocus());
                        }
                        File w = pgb.w(f32Var.N2, "webp");
                        Point point = bm.q;
                        int i9 = point.x;
                        int i10 = point.y;
                        if (i9 > 1080 || i10 > 1080) {
                            float min = Math.min(i9, i10) / 1080.0f;
                            i9 = (int) (i9 * min);
                            i10 = (int) (i10 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i9, i10, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            mf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        hu6 hu6Var = new hu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(hu6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        w12 w12Var = new w12(f32Var, hu6Var);
                        if (eVar2 instanceof kw1) {
                            kw1Var = (kw1) eVar2;
                        } else {
                            kw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, w12Var, kw1Var);
                        if (f32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, f32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        c22 c22Var = f32Var.N1;
                        if (c22Var != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(f32Var.getContext(), iwbVar2);
                            b1Var.k1(c22Var.getText());
                            b1Var.a2 = new glc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            f22 f22Var = f32Var2.Y1;
                                            f22Var.setText(charSequence);
                                            f22Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            c22 c22Var2 = f32Var2.N1;
                                            c22Var2.setText(charSequence);
                                            c22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = f32Var.a1;
                            if (f32Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new o12(f32Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        f22 f22Var = f32Var.Y1;
                        if (f22Var != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(f32Var.getContext(), iwbVar2);
                            b1Var2.k1(f22Var.getText());
                            b1Var2.a2 = new glc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            f22 f22Var2 = f32Var2.Y1;
                                            f22Var2.setText(charSequence);
                                            f22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            c22 c22Var2 = f32Var2.N1;
                                            c22Var2.setText(charSequence);
                                            c22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = f32Var.a1;
                            if (f32Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new o12(f32Var, (byte) 0));
                            b1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        t7Var4.setMenuYOffset(bm.M(-12.0f));
        t7Var4.setAdditionalXOffset(bm.M(12.0f));
        ny0 ny0Var = new ny0((byte) 2, context, this);
        this.v2 = ny0Var;
        ny0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, iwbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        t22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, k1f.c(-1.0f, -1));
        x12 x12Var = new x12(this, context, (byte) 0);
        this.e1 = x12Var;
        this.d.addView(x12Var, k1f.g());
        y12 y12Var = new y12(context);
        this.X1 = y12Var;
        this.d.addView(y12Var, k1f.e(-1, -2, 55));
        this.d.addView(aVar, k1f.c(-2.0f, -1));
        this.d.addView(xtaVar, k1f.c(-2.0f, -1));
        z12 z12Var = new z12(this, context, (byte) 0);
        this.B2 = z12Var;
        a22 a22Var = new a22(this, context);
        this.C2 = a22Var;
        a22Var.setClipChildren(true);
        a22Var.setClipToPadding(false);
        y22 y22Var = new y22(this, context);
        this.E2 = y22Var;
        a22Var.setAdapter(y22Var);
        ra6 ra6Var = new ra6(0, false);
        this.D2 = ra6Var;
        a22Var.setLayoutManager(ra6Var);
        a22Var.setVerticalScrollBarEnabled(false);
        a22Var.setHorizontalScrollBarEnabled(false);
        a22Var.setItemAnimator(null);
        a22Var.setLayoutAnimation(null);
        lxb.l(a22Var, 21, nwb.A5, iwbVar);
        a22Var.z2 = true;
        a22Var.setOverScrollMode(2);
        y35 y35Var = this.e;
        sm0Var5.j = y35Var;
        sm0Var4.j = y35Var;
        v45 v45Var5 = v45Var2;
        e45 a4 = nh0.a(y35Var, q45Var2, s45Var, x12Var);
        this.c1 = a4;
        e45 c = nh0.c(this.e, q45Var2, s45Var, x12Var, bm.M(72.0f), bm.M(96.0f), bm.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        qm0 c2 = sm0Var5.c(z12Var, v2e.g(iwbVar), false);
        c2.s(bm.M(28.0f));
        c2.r(bm.M(7.0f));
        z12Var.setBackground(c2);
        a22Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        a22Var.setClipToOutline(true);
        sj sjVar = qqc.a;
        a22Var.setOutlineProvider(new oqc(bm.M(11.0f), bm.M(28.0f)));
        a22Var.setImportantForAccessibility(1);
        z12Var.addView(a22Var, k1f.g());
        this.d.addView(z12Var, k1f.e(-1, 70, 81));
        a22Var.setOnItemClickListener(new l0(this, iwbVar, (byte) 8));
        a22Var.setOnItemLongClickListener(new h12(this, (byte) 2));
        io ioVar = new io(context, true, false, true);
        this.I2 = ioVar;
        ioVar.setVisibility(8);
        ioVar.setAlpha(0.0f);
        ioVar.setGravity(17);
        ioVar.setTypeface(bm.o());
        int M7 = bm.M(16.0f);
        ioVar.setPadding(M7, 0, M7, 0);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setOnClickListener(new View.OnClickListener(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                a42 a42Var;
                int i8;
                byte b2 = r2;
                f32 f32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = f32Var.h1;
                        if (!z5) {
                            f32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = f32Var.h1;
                        if (z6) {
                            f32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        f32Var.H0();
                        return;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            if (!h0) {
                                i8 = 2131748567;
                            } else {
                                i8 = 2131748568;
                            }
                            yl5Var2.u(bm.V2(kh6.M0(i8, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(ioVar, k1f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, k1f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i8 = nwb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView, i8, iwbVar, mode);
        imageView.setImageResource(2131231846);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                a42 a42Var;
                int i82;
                byte b2 = r2;
                f32 f32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = f32Var.h1;
                        if (!z5) {
                            f32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = f32Var.h1;
                        if (z6) {
                            f32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        f32Var.H0();
                        return;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            if (!h0) {
                                i82 = 2131748567;
                            } else {
                                i82 = 2131748568;
                            }
                            yl5Var2.u(bm.V2(kh6.M0(i82, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        z12 z12Var2 = new z12(this, context, (byte) 1);
        this.M1 = z12Var2;
        b22 b22Var = new b22(this, context);
        this.L1 = b22Var;
        z12Var2.addView(b22Var, k1f.e(-1, -1, 119));
        qm0 c3 = sm0Var4.c(o22Var, v2e.n(iwbVar), false);
        this.J1 = c3;
        c3.V = true;
        c3.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        c3.v(bm.M(32.0f));
        c3.T.g = 0.4f;
        c3.o();
        qm0 c4 = sm0Var5.c(b22Var, v2e.n(iwbVar), false);
        this.K1 = c4;
        c4.s(bm.M(22.0f));
        c4.r(bm.M(7.0f));
        b22Var.setPadding(bm.M(7.0f), bm.M(5.0f), bm.M(7.0f), bm.M(5.0f));
        z12Var2.setWillNotDraw(false);
        z12Var2.setVisibility(4);
        z12Var2.setAlpha(0.0f);
        this.d.addView(z12Var2, k1f.e(-1, -2, 83));
        z12Var2.setOnTouchListener(new m12((byte) 0));
        io ioVar2 = new io(context, false, false, false);
        this.A0 = ioVar2;
        ioVar2.setAllowCancel(true);
        ioVar2.setScaleProperty(0.6f);
        ioVar2.setVisibility(8);
        ioVar2.setTextSize(bm.M(15.0f));
        int i9 = nwb.y6;
        lxb.U(ioVar2, i9, iwbVar);
        ioVar2.setTypeface(bm.o());
        ioVar2.setGravity(17);
        b22Var.addView(ioVar2, k1f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        sc scVar = new sc(context);
        this.D0 = scVar;
        imageView2.setImageDrawable(scVar);
        imageView2.setScaleType(scaleType);
        int i10 = nwb.Ll;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView2, i10, iwbVar, mode2);
        int i11 = nwb.i6;
        pg0 f05 = nwb.f0(nwb.w0(i11, this.a), 1, bm.M(16.0f));
        hxb M8 = lxb.M(i11);
        imageView2.setBackground(f05);
        lxb.j(imageView2, f05, null, M8, iwbVar);
        b22Var.addView(imageView2, k1f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(kh6.M0(2131755003, null));
        w7f.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                kw1 kw1Var;
                byte b2 = r3;
                iwb iwbVar2 = iwbVar;
                final f32 f32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        f32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = f32Var.k1;
                        r0.T1(null, eVar2, iwbVar2);
                        PhotoViewer.r0().U1(f32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = f32Var.W2;
                        boolean z7 = f32Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!f32Var.d3.w()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            f32Var.j(f32Var.b.findFocus());
                        }
                        File w = pgb.w(f32Var.N2, "webp");
                        Point point = bm.q;
                        int i92 = point.x;
                        int i102 = point.y;
                        if (i92 > 1080 || i102 > 1080) {
                            float min = Math.min(i92, i102) / 1080.0f;
                            i92 = (int) (i92 * min);
                            i102 = (int) (i102 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i92, i102, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            mf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        hu6 hu6Var = new hu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(hu6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        w12 w12Var = new w12(f32Var, hu6Var);
                        if (eVar2 instanceof kw1) {
                            kw1Var = (kw1) eVar2;
                        } else {
                            kw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, w12Var, kw1Var);
                        if (f32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, f32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        c22 c22Var = f32Var.N1;
                        if (c22Var != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(f32Var.getContext(), iwbVar2);
                            b1Var.k1(c22Var.getText());
                            b1Var.a2 = new glc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            f22 f22Var2 = f32Var2.Y1;
                                            f22Var2.setText(charSequence);
                                            f22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            c22 c22Var2 = f32Var2.N1;
                                            c22Var2.setText(charSequence);
                                            c22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = f32Var.a1;
                            if (f32Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new o12(f32Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        f22 f22Var = f32Var.Y1;
                        if (f22Var != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(f32Var.getContext(), iwbVar2);
                            b1Var2.k1(f22Var.getText());
                            b1Var2.a2 = new glc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            f22 f22Var2 = f32Var2.Y1;
                                            f22Var2.setText(charSequence);
                                            f22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            c22 c22Var2 = f32Var2.N1;
                                            c22Var2.setText(charSequence);
                                            c22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = f32Var.a1;
                            if (f32Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new o12(f32Var, (byte) 0));
                            b1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.6f);
        imageView2.setScaleY(0.6f);
        this.L0 = xi7.s1(njc.t0).H0();
        c22 c22Var = new c22(this, context, o22Var, iwbVar);
        this.N1 = c22Var;
        c22Var.K = true;
        c22Var.setKeyboardHost(oo6Var);
        c22Var.setHint(kh6.M0(2131754447, "AddCaption"));
        c22Var.v();
        c22Var.getEditText().setLayoutParams(k1f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        c22Var.getEditText().addTextChangedListener(new d22(this, (byte) 0));
        b22Var.addView(c22Var, k1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        b22Var.setClipChildren(false);
        z12Var2.setClipChildren(false);
        c22Var.setClipChildren(false);
        y12Var.setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(10.0f), bm.M(10.0f));
        y12Var.setWillNotDraw(false);
        f22 f22Var = new f22(this, context, o22Var, iwbVar);
        this.Y1 = f22Var;
        f22Var.K = true;
        f22Var.setKeyboardHost(oo6Var);
        f22Var.getEditText().addTextChangedListener(new g22(this, eVar));
        f22Var.getEditText().setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        f22Var.getEditText().setLayoutParams(k1f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        f22Var.getEditText().setTextSize(1, 17.0f);
        f22Var.getEmojiButton().setLayoutParams(k1f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        f22Var.setHint(kh6.M0(2131754447, "AddCaption"));
        y12Var.addView(f22Var, k1f.e(-1, -2, 119));
        y12Var.setAlpha(0.0f);
        y12Var.setVisibility(8);
        c22Var.addView(imageView, k1f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        qm0 c5 = sm0Var5.c(y12Var, v2e.n(iwbVar), false);
        c5.s(bm.M(22.0f));
        c5.r(bm.M(7.0f));
        y12Var.setBackground(c5);
        y12Var.setPadding(bm.M(11.0f), bm.M(9.0f), bm.M(11.0f), bm.M(9.0f));
        io ioVar3 = new io(context, false, false, false);
        this.B0 = ioVar3;
        ioVar3.setScaleProperty(0.6f);
        ioVar3.setVisibility(8);
        ioVar3.setTextSize(bm.M(15.0f));
        lxb.U(ioVar3, i9, iwbVar);
        ioVar3.setTypeface(bm.o());
        ioVar3.setGravity(17);
        ioVar3.setAllowCancel(true);
        y12Var.addView(ioVar3, k1f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231847);
        lxb.s(imageView3, nwb.Oe, iwbVar, mode);
        f22Var.addView(imageView3, k1f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                a42 a42Var;
                int i82;
                byte b2 = r2;
                f32 f32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = f32Var.h1;
                        if (!z5) {
                            f32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = f32Var.h1;
                        if (z6) {
                            f32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        f32Var.H0();
                        return;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            if (!h0) {
                                i82 = 2131748567;
                            } else {
                                i82 = 2131748568;
                            }
                            yl5Var2.u(bm.V2(kh6.M0(i82, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        sc scVar2 = new sc(context);
        this.F0 = scVar2;
        imageView4.setImageDrawable(scVar2);
        imageView4.setScaleType(scaleType);
        lxb.s(imageView4, i10, iwbVar, mode2);
        pg0 f06 = nwb.f0(nwb.w0(i11, this.a), 1, bm.M(16.0f));
        hxb M9 = lxb.M(i11);
        imageView4.setBackground(f06);
        lxb.j(imageView4, f06, null, M9, iwbVar);
        y12Var.addView(imageView4, k1f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(kh6.M0(2131755003, null));
        w7f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                kw1 kw1Var;
                byte b2 = r3;
                iwb iwbVar2 = iwbVar;
                final f32 f32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        f32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = f32Var.k1;
                        r0.T1(null, eVar2, iwbVar2);
                        PhotoViewer.r0().U1(f32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = f32Var.W2;
                        boolean z7 = f32Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!f32Var.d3.w()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            f32Var.j(f32Var.b.findFocus());
                        }
                        File w = pgb.w(f32Var.N2, "webp");
                        Point point = bm.q;
                        int i92 = point.x;
                        int i102 = point.y;
                        if (i92 > 1080 || i102 > 1080) {
                            float min = Math.min(i92, i102) / 1080.0f;
                            i92 = (int) (i92 * min);
                            i102 = (int) (i102 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i92, i102, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            mf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        hu6 hu6Var = new hu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(hu6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        w12 w12Var = new w12(f32Var, hu6Var);
                        if (eVar2 instanceof kw1) {
                            kw1Var = (kw1) eVar2;
                        } else {
                            kw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, w12Var, kw1Var);
                        if (f32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, f32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        c22 c22Var2 = f32Var.N1;
                        if (c22Var2 != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(f32Var.getContext(), iwbVar2);
                            b1Var.k1(c22Var2.getText());
                            b1Var.a2 = new glc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            f22 f22Var2 = f32Var2.Y1;
                                            f22Var2.setText(charSequence);
                                            f22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            c22 c22Var22 = f32Var2.N1;
                                            c22Var22.setText(charSequence);
                                            c22Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = f32Var.a1;
                            if (f32Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new o12(f32Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        f22 f22Var2 = f32Var.Y1;
                        if (f22Var2 != null) {
                            xi7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(f32Var.getContext(), iwbVar2);
                            b1Var2.k1(f22Var2.getText());
                            b1Var2.a2 = new glc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    f32 f32Var2 = f32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            f22 f22Var22 = f32Var2.Y1;
                                            f22Var22.setText(charSequence);
                                            f22Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            c22 c22Var22 = f32Var2.N1;
                                            c22Var22.setText(charSequence);
                                            c22Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = f32Var.a1;
                            if (f32Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new o12(f32Var, (byte) 0));
                            b1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        z12 z12Var3 = new z12(this, context, (byte) 2);
        this.Q1 = z12Var3;
        z12Var3.setFocusable(true);
        z12Var3.setFocusableInTouchMode(true);
        z12Var3.setVisibility(4);
        z12Var3.setScaleX(0.2f);
        z12Var3.setScaleY(0.2f);
        z12Var3.setAlpha(0.0f);
        z12Var3.setClipChildren(false);
        z12Var3.setClipToPadding(false);
        this.d.addView(z12Var3, k1f.e(110, 50, 85));
        h22 h22Var = new h22(this, iwbVar, context);
        this.R1 = h22Var;
        h22Var.setImportantForAccessibility(2);
        z12Var3.addView(h22Var, k1f.e(-1, -1, 119));
        h22Var.setTranslationX(this.w);
        int M10 = bm.M(52.0f);
        int M11 = bm.M(38.0f);
        h22Var.L = M10;
        h22Var.M = M11;
        h22Var.P = bm.M(7.0f);
        h22Var.Q = bm.M(6.0f);
        h22Var.t0 = true;
        h22Var.setOnClickListener(new View.OnClickListener(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                a42 a42Var;
                int i82;
                byte b2 = r2;
                f32 f32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = f32Var.f2;
                        if (j < 0 && (a42Var = (a42) f32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = a42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = f32Var.h1;
                        if (!z5) {
                            f32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = f32Var.h1;
                        if (z6) {
                            f32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        f32Var.H0();
                        return;
                    default:
                        if (f32Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof hu6) {
                                        hu6 hu6Var = (hu6) entry.getValue();
                                        if (hu6Var.d()) {
                                            hu6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof xf8) {
                                                    xf8 xf8Var = (xf8) childAt;
                                                    if (xf8Var.getPhotoEntry() == hu6Var) {
                                                        xf8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                bna.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            f32Var.r1(true);
                            eua euaVar = f32Var.m2;
                            xta xtaVar2 = f32Var.h2;
                            yl5 yl5Var = f32Var.t2;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            yl5 yl5Var2 = new yl5(f32Var.getContext(), 1);
                            f32Var.t2 = yl5Var2;
                            if (!h0) {
                                i82 = 2131748567;
                            } else {
                                i82 = 2131748568;
                            }
                            yl5Var2.u(bm.V2(kh6.M0(i82, null)));
                            f32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            f32Var.t2.p(1.0f, -((f32Var.d.getWidth() - ((euaVar.getWidth() / 2.0f) + (euaVar.getX() + (xtaVar2.getMenu().getTranslationX() + xtaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            f32Var.t2.setTranslationY(((xtaVar2.getTranslationY() + f32Var.f3.f) + f32Var.N0()) - bm.M(54.0f));
                            yl5 yl5Var3 = f32Var.t2;
                            yl5Var3.r0 = new kz1(f32Var, yl5Var2, (byte) 5);
                            f32Var.d.addView(yl5Var3, k1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            f32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        h22Var.setOnLongClickListener(new mn1(this, context, iwbVar, eVar, (byte) 1));
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        x12 x12Var2 = new x12(this, context, (byte) 1);
        x12Var2.setAlpha(0.0f);
        x12Var2.setScaleX(0.2f);
        x12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        b78 b78Var = new b78(context);
        this.T0 = b78Var;
        this.d.addView(b78Var, k1f.c(-1.0f, -1));
        wm0 wm0Var = new wm0(iwbVar);
        wm0Var.e = new h12(this, (byte) 4);
        wm0Var.c = new h12(this, (byte) 5);
        wm0Var.d = new h12(this, (byte) 6);
        wm0Var.b = new h12(this, (byte) 7);
        float O = bm.O(3.3333333f);
        float O2 = bm.O(0.6666667f);
        wm0Var.n = O;
        wm0Var.r = O2;
        float O3 = bm.O(1.0f);
        float O4 = bm.O(0.6666667f);
        wm0Var.f = O3;
        wm0Var.h = O4;
        aVar.T(sm0Var5, wm0Var, false);
        xtaVar.a0 = sm0Var5;
        xtaVar.b0 = wm0Var;
        xtaVar.B();
        xtaVar.setMenuGlassColorProvider(v2e.l(iwbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(sm0Var5, wm0Var);
        if (v45Var5 != null && v45Var4 != null) {
            t45 t45Var = new t45(v45Var5, v45Var4);
            sm0 sm0Var6 = new sm0(t45Var, v45Var4, s45Var);
            sm0Var6.k = true;
            int M12 = bm.M(48.0f);
            sm0Var6.d = M12;
            sm0Var6.e = M12;
            sm0Var6.j = this.e;
            xtaVar.B0 = sm0Var6;
            xtaVar.C0 = t45Var;
        }
        aj9Var.h(1L, false);
        this.e.i(this.d);
        y35 y35Var2 = this.e;
        y35Var2.a = new h12(this, (byte) 8);
        if (m35Var != null) {
            y35Var2.p = new h12(this, (byte) 9);
            hr hrVar2 = y35Var2.q;
            if (hrVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i2 = -1;
                obj.b = -1;
                y35Var2.q = obj;
                hrVar = obj;
            } else {
                i2 = -1;
                hrVar = hrVar2;
            }
            hrVar.b = i2;
        }
    }

    public static void A(jz jzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = jzVar.A.isEmpty();
            RectF rectF = jzVar.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            jzVar.B = Math.max(jzVar.B, f2);
        }
    }

    public static boolean J(t22 t22Var) {
        if (t22Var != null && t22Var.getImeMode() == 0 && t22Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(t22 t22Var) {
        if (t22Var != null) {
            int i = lxb.b;
            Object tag = t22Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            t22Var.setTag(2131296712, Integer.valueOf(i));
            try {
                lxb.c0(t22Var, true);
                t22Var.i();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public static float j1(t22 t22Var) {
        if (t22Var != null && !t22Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !bkc.D(user) && !bkc.v(user) && !bkc.z(user) && !bkc.C(user.id) && !bkc.B(user) && !bkc.u(user) && user.id != 489000 && !xi7.K2(user)) {
            return true;
        }
        return false;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        z22 z22Var = this.d3;
        if (z22Var != null && !this.A2) {
            boolean w = z22Var.w();
            this.A2 = true;
            bg7 bg7Var = new bg7(this, editTextBoldCursor, z, (byte) 11);
            if (w) {
                j = 200;
            } else {
                j = 0;
            }
            bm.g3(bg7Var, j);
        }
    }

    public final void B(t22 t22Var) {
        float j1 = j1(t22Var);
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        float f = this.z3;
        if (f == j1) {
            return;
        }
        if (this.o3.a == 0) {
            this.z3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new i12(this, (byte) 2));
        ofFloat.addListener(new cz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(t63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int p0 = p0();
            nwb.C1(p0, drawable);
            this.f4 = p0;
            N(p0);
            F(true);
            this.d.invalidate();
        }
    }

    public final void C() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.H1.c(j0().getText());
    }

    public final void C0() {
        int i = 0;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i >= t22VarArr.length) {
                break;
            }
            t22 t22Var = t22VarArr[i];
            if (t22Var != null) {
                t22Var.w();
            }
            i++;
        }
        int i2 = this.N2;
        dv7.f(i2).n(this, dv7.V0);
        dv7.f(i2).n(this, dv7.b5);
        dv7.f(i2).n(this, dv7.k5);
        dv7.f(i2).n(this, dv7.H1);
        this.W0 = true;
        c22 c22Var = this.N1;
        if (c22Var != null) {
            c22Var.q();
        }
        f22 f22Var = this.Y1;
        if (f22Var != null) {
            f22Var.q();
        }
    }

    @Override
    public final void D(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            F(true);
        }
    }

    public final void D0() {
        if (!this.N && this.d != null && this.H1 != null) {
            M0();
        }
    }

    public final void E(jz jzVar) {
        int i;
        xta xtaVar = this.h2;
        if (xtaVar != null) {
            xtaVar.setTranslationY(jzVar.D - jzVar.f);
            View backButton = xtaVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = jzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (jzVar.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (jzVar.l < 0.5f) {
                z = true;
            }
            xtaVar.setForceSkipTouches(z);
            if (xtaVar.getDoneButton() != null) {
                xtaVar.b0(1.0f - jzVar.l, m0() - bm.M(7.0f), bm.M(7.0f));
            }
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = bkc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = dy6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = kh6.a0("BotRemoveFromMenu", null, 2131752976, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = kh6.M0(2131752975, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = kh6.a0("BotRemoveInlineFromMenu", null, 2131752974, r);
        }
        deVar.U = bm.V2(a0);
        alertDialog$Builder.j(kh6.M0(2131747497, "OK"), new cf(this, tL_attachMenuBot, user, (byte) 20));
        js8.y("Cancel", 2131752563, alertDialog$Builder, null);
    }

    public final void F(boolean z) {
        t22 t22Var;
        t22 t22Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        y72 y72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        xta xtaVar = this.h2;
        if (xtaVar != null) {
            wta wtaVar = xtaVar.c;
            z52 z52Var = this.i2;
            if (z52Var != null && (t22Var = this.H1) != null) {
                t22 t22Var3 = this.I1;
                if (t22Var3 != null && z52Var.d == 0.0f) {
                    t22Var2 = t22Var3;
                } else {
                    t22Var2 = t22Var;
                }
                a32 headerSpec = t22Var2.getHeaderSpec();
                t22 t22Var4 = this.j4;
                boolean z5 = true;
                if (t22Var2 != t22Var4 && (t22Var4 == null || (y72Var = this.w1) == null || ((t22Var2 != (chatAttachAlertPhotoLayout = this.p1) || t22Var4 != y72Var) && (t22Var2 != y72Var || t22Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !t22Var2.a0())) {
                    W0(false, z);
                    if (this.g4 > 0.0f) {
                        return;
                    }
                }
                t22 t22Var5 = this.j4;
                if (t22Var5 != t22Var2) {
                    this.j4 = t22Var2;
                    if (t22Var5 != null) {
                        t22Var5.A(false);
                    }
                    t22Var2.A(true);
                }
                if (z52Var.d >= 0.5f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 || (charSequence = headerSpec.c) == null) {
                    charSequence = headerSpec.a;
                }
                if (!z3 && headerSpec.c != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    runnable = headerSpec.d;
                } else {
                    runnable = headerSpec.b;
                }
                Runnable runnable2 = runnable;
                if (runnable2 == null) {
                    b = 0;
                } else if (z4) {
                    b = headerSpec.e;
                } else {
                    b = 1;
                }
                if (!TextUtils.equals(charSequence, this.k4)) {
                    this.k4 = charSequence;
                    if (z && xtaVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!xtaVar.N()) {
                            xtaVar.setTitle(charSequence);
                            xtaVar.f0(b, wtaVar.f);
                        } else {
                            wtaVar.h = b;
                            wtaVar.e(charSequence, z6, 150L, t63.h);
                            wtaVar.a(0);
                        }
                        this.m4 = b;
                    } else {
                        xtaVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.l4 || b != this.m4) {
                    this.l4 = runnable2;
                    this.m4 = b;
                    xtaVar.f0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231246;
                }
                int i2 = this.n4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        xtaVar.setBackButtonImageAnimated(i);
                    } else {
                        xtaVar.setBackButtonImage(i);
                    }
                    this.n4 = i;
                }
                this.l2.Y(headerSpec.g, z);
                this.m2.Y(headerSpec.h, z);
                this.n2.Y(false, z);
                this.o2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (xtaVar.getDoneButton() == null) {
                        xtaVar.C(40, kh6.M0(2131751711, null), zta.b, yta.b);
                        xtaVar.b0(1.0f - this.f3.l, m0() - bm.M(7.0f), bm.M(7.0f));
                    }
                    xtaVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    aua auaVar = xtaVar.n;
                    if (auaVar != null) {
                        xtaVar.removeView(auaVar);
                        xtaVar.n = null;
                        xtaVar.r();
                        xtaVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !t22Var2.a0()) {
                    z5 = false;
                }
                W0(z5, z);
            }
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i < t22VarArr.length) {
                t22 t22Var = t22VarArr[i];
                if (t22Var != null) {
                    t22Var.L();
                }
                i++;
            } else {
                this.g3 = true;
                return;
            }
        }
    }

    public final void G(int i) {
        int i2;
        int i3;
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.A3 == null) {
                this.z3 = j1(this.H1);
            }
            int round = Math.round(i * this.z3);
            b32 b32Var = this.o3;
            if (i == b32Var.a && round == b32Var.b) {
                return;
            }
            for (View view : g0) {
                z12 z12Var = this.B2;
                if (view == z12Var) {
                    i2 = b32Var.b;
                } else {
                    i2 = b32Var.a;
                }
                if (view == z12Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            b32Var.a = i;
            b32Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i >= t22VarArr.length) {
                break;
            }
            t22 t22Var = t22VarArr[i];
            if (t22Var != null) {
                t22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.w();
        }
        y22 y22Var = this.E2;
        if (y22Var != null) {
            y22Var.f();
        }
    }

    public final void H() {
        boolean z = false;
        bm.r3(this, 0, false, null);
        if (bm.B(p0()) > 0.721d) {
            z = true;
        }
        bm.l3(this, z);
    }

    public final void H0() {
        vy0 vy0Var;
        pa7 pa7Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (pa7Var != null && pa7Var.q5() && !we2.z(i, 24, pa7.B0(this.L2.k)) && (eVar instanceof kw1)) {
            kw1 kw1Var = (kw1) eVar;
            bd7 bd7Var = kw1Var.y5;
            if (bd7Var == null) {
                bd7Var = bd7.b(this.L2.k.suggested_post);
            }
            if (!s5b.R(i, bd7Var.a)) {
                kw1Var.xc(bd7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            bm.C3(this.A0);
            bm.C3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!xi7.s1(i).N3() && xi7.s1(i).n4.s1.f() > this.M0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.L2 == null && (eVar instanceof kw1)) {
            kw1 kw1Var2 = (kw1) eVar;
            if (kw1Var2.W7()) {
                oo6 I = dk.I(getContext(), kw1Var2.a(), new h12(this, (byte) 13), this.a);
                if (I != null) {
                    vy0Var = (vy0) I.a;
                } else {
                    vy0Var = null;
                }
                this.n1 = vy0Var;
                return;
            }
        }
        t22 t22Var = this.H1;
        if (t22Var != this.p1 && t22Var != this.w1) {
            if (!t22Var.W(true, 0, 0, this.W1, w0())) {
                this.F4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.W1, w0());
    }

    public final void I() {
        t22 t22Var;
        e45 e45Var;
        b72 b72Var;
        int i;
        jz jzVar = this.f3;
        xta xtaVar = this.h2;
        if (xtaVar != null) {
            xtaVar.setRowHeight(jzVar.C);
        }
        x12 x12Var = this.e1;
        if (x12Var != null && (e45Var = this.c1) != null) {
            int left = x12Var.getLeft();
            int top = x12Var.getTop();
            Rect rect = this.f1;
            rect.set(jzVar.h, (int) Math.max(jzVar.u, 0.0f), jzVar.i, (int) Math.ceil(jzVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            e45Var.setBounds(rect);
            e45Var.setAlpha((int) (jzVar.F * 255.0f));
            rect.set(jzVar.h, (int) Math.floor(jzVar.G), jzVar.i, jzVar.e);
            rect.offset(i2, i3);
            e45 e45Var2 = this.d1;
            e45Var2.setBounds(rect);
            e45Var2.setAlpha((int) (jzVar.H * 255.0f));
            x12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (b72Var = chatAttachAlertPhotoLayout.Q) != null && b72Var.getFastScroll() != null && b72Var.getFastScroll().i0 != (i = ((int) (jzVar.E - jzVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                b72Var.getFastScroll().i0 = i;
                if (b72Var.e1 != null && b72Var.getMeasuredHeight() != 0) {
                    b72Var.q1();
                    b72Var.p1(b72Var.getTop());
                    b72Var.e1.invalidate();
                }
            }
        }
        E(jzVar);
        y12 y12Var = this.X1;
        if (y12Var != null && y12Var.getVisibility() == 0) {
            u1();
        }
        if (jzVar.m && this.I1 != null) {
            t22 t22Var2 = this.H1;
            float f = jzVar.u - jzVar.q;
            if (t22Var2.getTranslationY() != f) {
                t22Var2.setTranslationY(f);
                t22Var2.u();
            }
            t22 t22Var3 = this.I1;
            float f2 = jzVar.u - jzVar.k[1];
            if (t22Var3.getTranslationY() != f2) {
                t22Var3.setTranslationY(f2);
                t22Var3.u();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                t22Var = this.H1;
            } else {
                t22Var = this.I1;
            }
            if (t22Var != null) {
                t22Var.R(jzVar);
            }
        }
        this.d.invalidate();
    }

    public final void I0(int i) {
        Activity activity;
        boolean z = true;
        e eVar = this.k1;
        if (i == 3) {
            if (this.R2 || !L()) {
                if (eVar != null) {
                    activity = eVar.getParentActivity();
                } else {
                    activity = null;
                }
                if (activity != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                            return;
                        }
                    } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                J0(true);
            }
        } else if (i == 6 && bm.K1(eVar)) {
            if (this.u1 == null) {
                l62 l62Var = new l62(this, getContext(), this.a, (this.I0 || this.V2) ? false : false);
                this.u1 = l62Var;
                this.F1[5] = l62Var;
                j62 j62Var = this.v4;
                if (j62Var != null) {
                    l62Var.setDelegate(j62Var);
                } else if (eVar instanceof kw1) {
                    l62Var.setDelegate(new h12(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        iwb iwbVar = this.a;
        if (!z2 && z) {
            t92 t92Var = new t92(3, this, iwbVar, getContext());
            this.U0 = t92Var;
            d1(t92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            p32 p32Var = new p32(this, iwbVar, getContext());
            this.r1 = p32Var;
            this.F1[3] = p32Var;
            p32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new h12(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            TLRPC.Chat chat = ((kw1) eVar).e;
            p32 p32Var2 = this.r1;
            if ((chat == null || we2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            p32Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.r1);
        }
    }

    public final void K() {
        this.E3 = null;
        this.D3 = false;
        RecyclerView recyclerView = this.J3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.u0(this.K3);
        }
        this.J3 = null;
    }

    public final void K0() {
        boolean z;
        boolean z2 = this.U2;
        iwb iwbVar = this.a;
        if (!z2) {
            t92 t92Var = new t92(5, this, iwbVar, getContext());
            this.U0 = t92Var;
            d1(t92Var);
        }
        if (this.q1 == null) {
            s42 s42Var = new s42(this, iwbVar, getContext());
            this.q1 = s42Var;
            this.F1[2] = s42Var;
            s42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new m22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            TLRPC.Chat chat = ((kw1) eVar).e;
            s42 s42Var2 = this.q1;
            if (chat != null && !we2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            s42Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        if ((eVar instanceof kw1) && ((kw1) eVar).V4()) {
            return true;
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.O2;
        iwb iwbVar = this.a;
        if (!z2 && z) {
            t92 t92Var = new t92(4, this, iwbVar, getContext());
            this.U0 = t92Var;
            d1(t92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            if (this.O0) {
                i = 2;
            } else {
                i = 0;
            }
            l52 l52Var = new l52(i, this, iwbVar, getContext());
            this.v1 = l52Var;
            this.F1[4] = l52Var;
            l52Var.setDelegate(new n22(this));
        }
        int i2 = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof kw1) {
                TLRPC.Chat chat = ((kw1) eVar).e;
                l52 l52Var2 = this.v1;
                if ((chat == null || we2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i2 = -1;
                }
                l52Var2.setMaxSelectedFiles(i2);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                l52 l52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                l52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        l52 l52Var4 = this.v1;
        l52Var4.r0 = this.O0;
        if (z) {
            d1(l52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            return ChatActivityEnterView.O(this.N2, ((kw1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                this.H1.getKeyboardList().B0(currentItemTop - o0, 250, t63.h);
            }
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            t22 t22Var = this.I1;
            if (t22Var == null) {
                t22Var = this.H1;
            }
            if ((t22Var instanceof a42) && (customActionBarColorKey = ((a42) t22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = nwb.w0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        s45 s45Var = this.J4;
        if (s45Var.b != i) {
            s45Var.a(i);
            o1();
            x12 x12Var = this.e1;
            if (x12Var != null) {
                x12Var.invalidate();
            }
        }
    }

    public final int N0() {
        float f;
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = bm.M(configuration.screenWidthDp);
            i2 = bm.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= bm.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return bm.M(f);
    }

    public final void O() {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        a22 a22Var = this.C2;
        if (a22Var == null) {
            return;
        }
        int childCount = a22Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            a22Var.getChildAt(i9);
        }
        boolean z2 = this.h3;
        if (z2) {
            i = nwb.Wg;
        } else {
            i = nwb.j5;
        }
        ny0 ny0Var = this.v2;
        iwb iwbVar = this.a;
        lxb.X(ny0Var, i, iwbVar);
        if (z2) {
            i2 = nwb.Wg;
        } else {
            i2 = nwb.j5;
        }
        int w0 = nwb.w0(i2, iwbVar);
        if (this.X3 && w0 == this.W3) {
            z = false;
        } else {
            z = true;
        }
        this.X3 = true;
        this.W3 = w0;
        t7 t7Var = this.q2;
        if (z) {
            t7Var.setIconColor(w0);
        }
        Drawable background = t7Var.getBackground();
        if (z2) {
            i3 = nwb.Xg;
        } else {
            i3 = nwb.I5;
        }
        nwb.C1(nwb.w0(i3, iwbVar), background);
        int i10 = nwb.E8;
        t7Var.O(nwb.w0(i10, iwbVar), false);
        t7Var.O(nwb.w0(i10, iwbVar), true);
        t7Var.I(nwb.w0(nwb.G8, iwbVar));
        t7 t7Var2 = this.s2;
        if (t7Var2 != null && z) {
            t7Var2.setIconColor(w0);
        }
        t7 t7Var3 = this.u2;
        if (t7Var3 != null) {
            if (z) {
                t7Var3.setIconColor(w0);
            }
            Drawable background2 = t7Var3.getBackground();
            if (z2) {
                i7 = nwb.Xg;
            } else {
                i7 = nwb.I5;
            }
            nwb.C1(nwb.w0(i7, iwbVar), background2);
        }
        c22 c22Var = this.N1;
        iwb iwbVar2 = c22Var.M;
        rw3 rw3Var = c22Var.a;
        int i11 = c22Var.L;
        if (i11 == 0) {
            rw3Var.setHintTextColor(nwb.w0(nwb.H6, iwbVar2));
            int i12 = nwb.G6;
            rw3Var.setCursorColor(nwb.w0(i12, iwbVar2));
            rw3Var.setTextColor(nwb.w0(i12, iwbVar2));
        } else if (i11 != 2 && i11 != 3) {
            rw3Var.setHintTextColor(nwb.w0(nwb.t5, iwbVar2));
            rw3Var.setTextColor(nwb.w0(nwb.j5, iwbVar2));
        } else {
            rw3Var.setHintTextColor(-1929379841);
            rw3Var.setTextColor(-1);
            rw3Var.setCursorColor(-1);
            rw3Var.setHandlesColor(-1);
            rw3Var.setHighlightColor(822083583);
            rw3Var.E = -1;
        }
        c22Var.c.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.Oe, iwbVar2), PorterDuff.Mode.MULTIPLY));
        sw3 sw3Var = c22Var.d;
        if (sw3Var != null) {
            sw3Var.updateColors();
        }
        lxb.l(a22Var, 21, nwb.A5, iwbVar);
        if (z2) {
            i4 = nwb.Wg;
        } else {
            i4 = nwb.j5;
        }
        a aVar = this.g2;
        lxb.l(aVar, 1, i4, iwbVar);
        if (z2) {
            i5 = nwb.Xg;
        } else {
            i5 = nwb.I5;
        }
        lxb.l(aVar, 3, i5, iwbVar);
        if (z2) {
            i6 = nwb.Wg;
        } else {
            i6 = nwb.j5;
        }
        lxb.l(aVar, 5, i6, iwbVar);
        v1();
        int p0 = p0();
        nwb.C1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i8 < t22VarArr.length) {
                t22 t22Var = t22VarArr[i8];
                if (t22Var != null) {
                    t22Var.i();
                }
                i8++;
            } else {
                H();
                return;
            }
        }
    }

    public final void P(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f32.P(boolean):void");
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        o22 o22Var = this.d;
        if (o22Var != null) {
            o22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof fya) {
                ((fya) obj).d();
            }
        }
        K();
        t22 t22Var = this.j4;
        this.j4 = null;
        if (t22Var != null) {
            t22Var.A(false);
        }
        S();
        xta xtaVar = this.h2;
        if (xtaVar != null) {
            xtaVar.w(false);
        }
        this.q1 = null;
        this.y1 = null;
        this.r1 = null;
        this.s1 = null;
        this.t1 = null;
        this.u1 = null;
        this.v1 = null;
        this.C1 = null;
        this.A1 = null;
        this.z1 = null;
        this.B1 = null;
        this.x1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.G1;
            if (i >= longSparseArray.size()) {
                break;
            }
            a42 a42Var = (a42) longSparseArray.valueAt(i);
            if (a42Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(a42Var)) {
                    arrayList.add(a42Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i2 >= t22VarArr.length) {
                break;
            }
            t22 t22Var2 = t22VarArr[i2];
            if (t22Var2 != null) {
                t22Var2.w();
                this.d.removeView(t22VarArr[i2]);
                t22VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.D1) {
            this.D1 = false;
            this.E1 = 0.0f;
            e eVar = this.k1;
            if (eVar != null && eVar.getFragmentView() != null) {
                View fragmentView = eVar.getFragmentView();
                WeakHashMap weakHashMap = aqc.a;
                qpc.c(fragmentView);
            }
        }
    }

    public final void Q() {
        float f;
        float f2 = this.v0.e;
        float f3 = this.w0.e;
        float a = iue.a(this.x0.e);
        if (this.V2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        it4.d(this.O1, kwb.C(f2, f3, a, f));
    }

    public final void Q0() {
        o22 o22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            G(0);
        }
        b32 b32Var = this.o3;
        b32Var.a = 0;
        b32Var.b = 0;
        b32Var.c = 0;
        b32Var.d = 0;
        b32Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        t22 t22Var = this.u3;
        if (t22Var != null) {
            this.u3 = null;
            t22Var.H();
        }
        this.v3 = false;
        t22 t22Var2 = this.H1;
        if (t22Var2 != null) {
            t22Var2.F();
        }
        t22 t22Var3 = this.I1;
        if (t22Var3 != null && t22Var3 != this.H1) {
            t22Var3.F();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (o22Var = this.d) != null) {
            o22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        c22 c22Var = this.N1;
        if (c22Var != null && this.G4 != null) {
            l1();
        }
        if (c22Var != null) {
            c22Var.s(false);
            c22Var.e();
        }
        f22 f22Var = this.Y1;
        if (f22Var != null) {
            f22Var.s(false);
            f22Var.e();
        }
    }

    public final void R() {
        h22 h22Var = this.R1;
        z12 z12Var = this.Q1;
        y12 y12Var = this.X1;
        if (y12Var != null && y12Var.getVisibility() == 0 && y12Var.getAlpha() != 0.0f) {
            float f = this.s0.e;
            float abs = Math.abs(bm.U1(-1.0f, 1.0f, f));
            h22Var.setAlpha(abs * abs * abs * abs);
            z12Var.setTranslationY(bm.U1(0.0f, ((y12Var.getTranslationY() + y12Var.getTop()) - z12Var.getTop()) + bm.M(8.0f), t63.j.getInterpolation(f)));
            return;
        }
        z12Var.setTranslationY(0.0f);
        h22Var.setAlpha(1.0f);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            kw1 kw1Var = (kw1) eVar;
            TLRPC.Chat chat = kw1Var.e;
            if (kw1Var.i() != null || ((we2.T(chat) && chat.megagroup) || !we2.T(chat))) {
                SharedPreferences.Editor edit = xi7.s1(this.N2).Z3.edit();
                edit.putBoolean("silent_" + kw1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.x0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        t22 t22Var = this.H1;
        if (t22Var != null) {
            i3 = t22Var.getSelectedItemsCount();
        }
        return dk.Y(this.N2, k0, f0() + i3, new glc() {
            @Override
            public final void a(Object obj) {
                f32 f32Var = f32.this;
                f32Var.M2 = true;
                f32Var.d3.x0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        xta xtaVar = this.h2;
        if (xtaVar != null && xtaVar.N) {
            xtaVar.x(true);
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        bm1 bm1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(bm1Var);
            this.P3 = null;
        }
        if (z && (eVar = this.k1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.P3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(bm1Var);
        }
    }

    public final void T() {
        int i;
        boolean z;
        float f;
        float f2;
        float f3;
        boolean z2;
        int i2;
        ?? r17;
        float f4;
        y12 y12Var;
        ?? r5;
        float f5;
        float f6;
        float M;
        float f7;
        float f8;
        boolean z3;
        float f9;
        float f10;
        float f11;
        b22 b22Var;
        if (this.d != null && this.H1 != null && !this.c4) {
            jz jzVar = this.f3;
            jzVar.K = 0;
            RectF rectF = jzVar.A;
            RectF rectF2 = jzVar.y;
            int[] iArr = jzVar.b;
            float[] fArr = jzVar.k;
            jzVar.C = N0();
            fz fzVar = this.b;
            jzVar.a(fzVar.getWidth());
            jzVar.c = fzVar.getHeight();
            jzVar.d = this.d.getWidth();
            jzVar.e = this.d.getHeight();
            boolean z4 = this.l1;
            if (z4) {
                i = 0;
            } else {
                i = this.T.c;
            }
            jzVar.f = i;
            jzVar.g = this.T.e;
            int i3 = this.w;
            jzVar.h = i3;
            jzVar.i = this.d.getWidth() - i3;
            jzVar.j = q0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (jzVar.f + iArr[i4]) - jzVar.j;
            }
            t22 t22Var = this.I1;
            if (t22Var != null && ((this.H1 instanceof y72) || (t22Var instanceof y72))) {
                z = true;
            } else {
                z = false;
            }
            jzVar.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.i1;
            } else {
                f = 0.0f;
            }
            jzVar.s = f;
            z52 z52Var = this.i2;
            if (z52Var != null) {
                f2 = z52Var.d;
            } else {
                f2 = 0.0f;
            }
            jzVar.l = f2;
            jzVar.a(this.g4);
            if (jzVar.m) {
                float f13 = jzVar.p;
                f3 = (bm.M(78.0f) * jzVar.o) + bh4.A(fArr[1], f13, jzVar.n, f13);
            } else if (jzVar.r) {
                float f14 = fArr[0];
                f3 = bh4.A(fArr[1], f14, jzVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = jzVar.l;
            jzVar.u = bh4.A(0.0f, max, f15, max) - jzVar.t;
            jzVar.v = 1.0f - f15;
            int i5 = this.f4;
            jzVar.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            jzVar.x = z2;
            int M2 = bm.M(7.0f);
            rectF2.setEmpty();
            jzVar.z = 0.0f;
            y12 y12Var2 = this.X1;
            if (y12Var2 != null && y12Var2.getVisibility() == 0 && y12Var2.getAlpha() > 0.0f) {
                float s0 = s0(jzVar) + y12Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(y12Var2.getX() + f16, s0 + f16, (y12Var2.getX() + y12Var2.getWidth()) - f16, (s0 + y12Var2.getHeight()) - f16);
                jzVar.z = y12Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            jzVar.B = 0.0f;
            z12 z12Var = this.B2;
            if (z12Var != null) {
                y12Var = y12Var2;
                A(jzVar, z12Var, z12Var.getY(), M2, M2, z12Var.getAlpha());
            } else {
                y12Var = y12Var2;
            }
            z12 z12Var2 = this.M1;
            if (z12Var2 != null && (b22Var = this.L1) != null && b22Var.getAlpha() > 0.0f) {
                A(jzVar, z12Var2, z12Var2.getY(), M2 + b22Var.getTop() + ((int) this.Z2), 0, z12Var2.getAlpha() * b22Var.getAlpha());
            }
            z12 z12Var3 = this.Q1;
            if (z12Var3 != null) {
                if (y12Var != null && y12Var.getVisibility() == 0 && y12Var.getAlpha() != 0.0f) {
                    f11 = this.s0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    A(jzVar, z12Var3, z12Var3.getTop(), 0, 0, (f4 - f11) * z12Var3.getAlpha());
                }
            }
            io ioVar = this.I2;
            if (ioVar != null) {
                int i6 = i2;
                A(jzVar, ioVar, ioVar.getY(), i6 == 1 ? 1 : 0, i2, ioVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            jzVar.a((int) this.a0);
            jzVar.D = Math.max(jzVar.f, jzVar.u - bm.M(f4));
            t22 t22Var2 = this.I1;
            if (t22Var2 == null || z52Var == null || z52Var.d != 0.0f) {
                t22Var2 = this.H1;
            }
            if (this.H1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            t22 t22Var3 = this.I1;
            if (t22Var3 != null) {
                if (jzVar.m) {
                    f9 = jzVar.n;
                } else if (jzVar.r) {
                    f9 = jzVar.s;
                } else {
                    f9 = f4;
                }
                if (t22Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = bh4.A(f10, f5, f9, f5);
            }
            float M3 = bm.M(6.0f) + N0() + jzVar.f;
            if (!rectF2.isEmpty()) {
                M3 = bh4.A(rectF2.bottom + bm.M(5.33f), M3, jzVar.z, M3);
            }
            jzVar.E = M3;
            if (!t22Var2.l() && z52Var != null && z52Var.h && z52Var.g) {
                f6 = z52Var.d;
            } else {
                f6 = 0.0f;
            }
            jzVar.F = f6;
            if (rectF.isEmpty()) {
                M = jzVar.e;
            } else {
                M = rectF.top - bm.M(9.0f);
            }
            jzVar.G = M;
            jzVar.H = jzVar.B * f5;
            t22 t22Var4 = this.H1;
            t22 t22Var5 = this.I1;
            jzVar.a(iArr[r5]);
            jzVar.a(iArr[r17]);
            jzVar.a(jzVar.c);
            jzVar.a(jzVar.d);
            jzVar.a(jzVar.e);
            jzVar.a(jzVar.f);
            jzVar.a(jzVar.g);
            jzVar.a(jzVar.h);
            jzVar.a(jzVar.i);
            jzVar.a(jzVar.j);
            jzVar.a(fArr[r5]);
            jzVar.a(fArr[r17]);
            jzVar.a(jzVar.l);
            if (jzVar.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            jzVar.a(f7);
            jzVar.a(jzVar.n);
            jzVar.a(jzVar.o);
            jzVar.a(jzVar.p);
            jzVar.a(jzVar.q);
            if (jzVar.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            jzVar.a(f8);
            jzVar.a(jzVar.s);
            jzVar.a(jzVar.t);
            jzVar.a(jzVar.u);
            jzVar.a(jzVar.v);
            jzVar.a(jzVar.w >>> 16);
            jzVar.a(jzVar.w & 65535);
            if (jzVar.x) {
                f12 = f4;
            }
            jzVar.a(f12);
            jzVar.a(rectF2.left);
            jzVar.a(rectF2.top);
            jzVar.a(rectF2.right);
            jzVar.a(rectF2.bottom);
            jzVar.a(jzVar.z);
            jzVar.a(rectF.left);
            jzVar.a(rectF.top);
            jzVar.a(rectF.right);
            jzVar.a(rectF.bottom);
            jzVar.a(jzVar.B);
            jzVar.a(jzVar.C);
            jzVar.a(jzVar.D);
            jzVar.a(jzVar.E);
            jzVar.a(jzVar.F);
            jzVar.a(jzVar.G);
            jzVar.a(jzVar.H);
            if (t22Var4 == jzVar.M && t22Var5 == jzVar.N && jzVar.K == jzVar.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= jzVar.K) {
                        break;
                    } else if (Float.compare(jzVar.I[i7], jzVar.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = jzVar.J;
            jzVar.J = jzVar.I;
            jzVar.I = fArr2;
            jzVar.L = jzVar.K;
            jzVar.M = t22Var4;
            jzVar.N = t22Var5;
            if (z3) {
                jzVar.a++;
                this.c4 = r17;
                try {
                    I();
                } finally {
                    this.c4 = r5;
                }
            }
        }
    }

    public final void T0(boolean z, boolean z2) {
        final boolean z3;
        boolean z4;
        final boolean z5;
        int i;
        float f;
        float f2;
        float measuredHeight;
        this.s0.a(z, z2);
        xw3 j0 = j0();
        this.h1 = z;
        xw3 j02 = j0();
        int i2 = 0;
        if (this.M1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        t22 t22Var = this.H1;
        if (t22Var != this.p1 && t22Var != this.w1) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (this.h1 && z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i3 = 8;
        y12 y12Var = this.X1;
        float f3 = 1.0f;
        b22 b22Var = this.L1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            y12Var.setVisibility(i3);
            ViewPropertyAnimator animate = y12Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).setUpdateListener(new i12(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final f32 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    f32 f32Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                f32Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                f32Var.X1.setVisibility(8);
                            }
                            f32Var.w1();
                            return;
                    }
                }
            }).start();
            b22Var.setVisibility(0);
            ViewPropertyAnimator animate2 = b22Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = b22Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(t63Var).setUpdateListener(new i12(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final f32 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    f32 f32Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                f32Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                f32Var.X1.setVisibility(8);
                            }
                            f32Var.w1();
                            return;
                    }
                }
            }).start();
        } else {
            if (z5 && z3) {
                i = 0;
            } else {
                i = 8;
            }
            y12Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            y12Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            b22Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = b22Var.getMeasuredHeight();
            }
            b22Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            b22Var.setVisibility(i2);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(bn.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        bm.f3(new ds0(this, (byte) 1));
    }

    public final void U() {
        wc1 wc1Var = new wc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = wc1Var;
        wc1Var.p(new xu9(this, (byte) 15));
        o22 o22Var = this.d;
        o22Var.addView(this.G4, o22Var.indexOfChild(this.M1), k1f.e(-1, -1, 83));
        wc1 wc1Var2 = this.G4;
        wc1Var2.getAdapter().c = false;
        wc1Var2.getAdapter().d = false;
        wc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        boolean z = true;
        if (eVar instanceof kw1) {
            wc1Var2.getAdapter().n0 = false;
            kw1 kw1Var = (kw1) eVar;
            k77 adapter = wc1Var2.getAdapter();
            kw1Var.i();
            TLRPC.Chat chat = kw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            wc1Var2.getAdapter().V(kw1Var.s8);
            k77 adapter2 = wc1Var2.getAdapter();
            if (kw1Var.e == null) {
                z = false;
            }
            adapter2.f0 = z;
        } else {
            wc1Var2.getAdapter().n0 = true;
            wc1Var2.getAdapter().V(null);
            wc1Var2.getAdapter().f0 = false;
        }
        wc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, pa7 pa7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (pa7Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == pa7Var && this.K2 == i) {
            return;
        }
        this.L2 = pa7Var;
        if (pa7Var != null && pa7Var.A2()) {
            if (this.L2.J3()) {
                i = 2;
            } else if (this.L2.V2()) {
                i = 1;
            } else {
                i = 0;
            }
        }
        this.K2 = i;
        if (this.L2 != null) {
            this.W2 = 1;
            this.X2 = false;
        } else {
            this.W2 = -1;
            this.X2 = true;
        }
        this.E2.f();
        m1(0);
    }

    public final void V() {
        ArrayList arrayList = this.n3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a42 a42Var = (a42) arrayList.get(size);
            if ((a42Var != this.H1 || this.N) && a42Var != this.I1) {
                arrayList.remove(size);
                a42Var.w();
                ViewParent parent = a42Var.getParent();
                o22 o22Var = this.d;
                if (parent == o22Var) {
                    o22Var.removeView(a42Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        y52 y52Var = this.C1;
        if (y52Var != null) {
            y52Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W(boolean z) {
        this.F4 = true;
        dismiss();
    }

    public final void W0(boolean z, boolean z2) {
        boolean z3;
        o22 o22Var;
        float f;
        nn0 nn0Var = this.h4;
        if (nn0Var.f == z) {
            bb4 bb4Var = nn0Var.h;
            if (bb4Var != null && bb4Var.h) {
                return;
            }
            float f2 = nn0Var.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f2 == f) {
                return;
            }
        }
        if (z2 && (o22Var = this.d) != null && o22Var.isAttachedToWindow()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.i4 = !z3;
        try {
            nn0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        de deVar = this.E4;
        if (deVar != null) {
            this.E4 = null;
            deVar.dismiss();
        }
        x82 x82Var = this.s1;
        if (x82Var != null) {
            de deVar2 = x82Var.x1;
            if (deVar2 != null) {
                x82Var.x1 = null;
                deVar2.dismiss();
            }
            o51 o51Var = x82Var.w1;
            if (o51Var != null && o51Var.isShowing()) {
                o51Var.X();
                o51Var.C0();
            }
        }
        x82 x82Var2 = this.t1;
        if (x82Var2 != null) {
            de deVar3 = x82Var2.x1;
            if (deVar3 != null) {
                x82Var2.x1 = null;
                deVar3.dismiss();
            }
            o51 o51Var2 = x82Var2.w1;
            if (o51Var2 != null && o51Var2.isShowing()) {
                o51Var2.X();
                o51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().B(false, true);
        }
        az1 az1Var = this.m1;
        if (az1Var != null) {
            this.m1 = null;
            az1Var.f(false);
        }
        vy0 vy0Var = this.n1;
        if (vy0Var != null) {
            this.n1 = null;
            if (vy0Var.isShowing()) {
                vy0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        c22 c22Var = this.N1;
        if (c22Var != null) {
            bm.w1(c22Var.getEditText());
        }
        f22 f22Var = this.Y1;
        if (f22Var != null) {
            bm.w1(f22Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                bm.r(p1Var);
                this.O = null;
            }
            this.P = false;
            c();
            if (!this.N) {
                this.N = true;
                DialogInterface.OnDismissListener onDismissListener = this.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.B4 = true;
            try {
                d();
            } finally {
                this.B4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.v0(true);
        }
    }

    public final void X0(int i, boolean z) {
        if (this.L2 != null) {
            return;
        }
        this.W2 = i;
        this.X2 = z;
    }

    public final void Y(int i) {
        int i2;
        if (!this.N) {
            this.N = true;
            c();
            this.E = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            o22 o22Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (o22Var != null) {
                i2 = o22Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(o22Var, property, bm.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, so.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(t63.g);
            this.y.addListener(new cz(this, (byte) 0));
            dv7.e().k(dv7.l1, 512);
            this.y.start();
        }
        this.H1.y(i);
    }

    public final void Y0(String str) {
        boolean z = true;
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.b2 = false;
        this.Q2 = false;
        this.B2.setVisibility(8);
        this.v2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            f32 f32Var = chatAttachAlertPhotoLayout.d;
            if (f32Var.Z1 == 0 || f32Var.G0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.v1 = z;
        }
    }

    public final void Z(t22 t22Var) {
        y72 y72Var = this.w1;
        if (t22Var == y72Var) {
            y72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = y72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                y72Var.d0 = null;
            }
            y72Var.O.setAlpha(0.0f);
            y72Var.V = null;
            x72 x72Var = y72Var.M;
            ArrayList arrayList = x72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((w72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    v72 v72Var = (v72) arrayList2.get(i2);
                    vxa vxaVar = v72Var.s;
                    if (vxaVar != null) {
                        vxaVar.b(v72Var.O.z);
                        v72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            x72Var.c.clear();
            x72Var.h = new ArrayList();
            x72Var.d = new HashMap();
            x72Var.requestLayout();
            y72Var.f0();
        }
        t22Var.setVisibility(8);
        if (t22Var != this.p1) {
            ViewParent parent = t22Var.getParent();
            o22 o22Var = this.d;
            if (parent == o22Var) {
                o22Var.removeView(t22Var);
            }
        }
        t22Var.B();
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f32.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        bm.j2(kh6.M0(2131754917, "AccDescrAttachButton"));
        if (!this.Q2 && !this.P2) {
            L();
        }
    }

    public final void a0(int i) {
        this.b2 = true;
        this.B2.setVisibility(0);
        this.I0 = true;
        this.J0 = i;
        this.Z1 = (byte) 0;
        this.G0 = false;
        this.H0 = false;
        this.K0 = null;
        t7 t7Var = this.w2;
        if (t7Var != null) {
            this.v2.setTranslationY(0.0f);
            t7Var.setVisibility(8);
        }
    }

    public final void a1(long r20, java.lang.String r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f32.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = kh6.M0(2131752080, null);
        ny0 ny0Var = this.v2;
        ny0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        t7 t7Var = this.w2;
        if (t7Var != null) {
            ny0Var.setTranslationY(-bm.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof kw1) && we2.V(((kw1) eVar).e)) {
            new m41(this.y2, this.a).f(xi7.s1(this.N2).n4.s1.f(), new kz1(this, eVar, (byte) 6)).j();
        }
    }

    @Override
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            fya fyaVar = this.R3;
            if (fyaVar != null) {
                fyaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(a32 a32Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        if (this.Z1 == 0 && !this.c2 && !this.G0 && !this.O0) {
            z2 = false;
        } else {
            z2 = true;
        }
        CharSequence charSequence = null;
        if (z) {
            a32Var.c = kh6.M0(2131753943, null);
            a32Var.d = new ds0(this, (byte) 2);
            a32Var.e = (byte) 3;
        } else if (this.x2 || z2) {
            ny0 ny0Var = this.v2;
            if (ny0Var != null) {
                charSequence = ny0Var.getText();
            }
            a32Var.c = charSequence;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z2) {
                a32Var.d = new ds0(this, (byte) 3);
                a32Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (!z && chatAttachAlertPhotoLayout != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((z3 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z3 && !this.G0 && !this.c2 && ((this.Z1 != 0 || !this.x2) && (this.P2 || this.Q2)))) {
            z4 = true;
        } else {
            z4 = false;
        }
        a32Var.g = z4;
        if (z3 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z5 = true;
                a32Var.h = z5;
                if (z3 || !this.H0 || this.w2 == null) {
                    z6 = false;
                }
                a32Var.i = z6;
            }
        }
        z5 = false;
        a32Var.h = z5;
        if (z3) {
        }
        z6 = false;
        a32Var.i = z6;
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        c22 c22Var;
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        int i2;
        float f7;
        float f8;
        float f9;
        t22 t22Var;
        float f10;
        float M;
        long M1;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float M2;
        this.t0.a(z, true);
        z12 z12Var = this.M1;
        if (z12Var.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z == z3) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        z12Var.setTag(num);
        c22 c22Var2 = this.N1;
        if (c22Var2.getEditText().isFocused()) {
            j(c22Var2.getEditText());
        }
        c22Var2.m(true);
        this.Y1.m(true);
        z52 z52Var = this.i2;
        z12 z12Var2 = this.B2;
        z12 z12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                z12Var.setVisibility(0);
            }
            z12Var3.setVisibility(0);
        } else if (this.b2 && !z52Var.f) {
            z12Var2.setVisibility(0);
        }
        t22 t22Var2 = this.H1;
        if ((t22Var2 == this.p1 || t22Var2 == this.w1) && this.h1) {
            z4 = true;
        } else {
            z4 = false;
        }
        y12 y12Var = this.X1;
        b22 b22Var = this.L1;
        h22 h22Var = this.R1;
        float f20 = 1.0f;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z4) {
                y12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z12Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(b22Var, property, f12));
            if (z && !z4) {
                b22Var.setVisibility(0);
                c22Var = c22Var2;
                arrayList.add(ObjectAnimator.ofFloat(b22Var, View.TRANSLATION_Y, 0.0f));
            } else {
                c22Var = c22Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(y12Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z12Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z12Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z12Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(h22Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(h22Var, property3, f18));
            if (z52Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = bm.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(z12Var, property4, M2));
            } else if (this.b2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = bm.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(z12Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(z12Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new i12(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z4, (byte) 3));
            this.V1.start();
            i = 0;
        } else {
            c22Var = c22Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            z12Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            b22Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                b22Var.setVisibility(0);
                f3 = 0.0f;
                b22Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            z12Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            z12Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            z12Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            y12Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            y12Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            h22Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            h22Var.setScaleY(f9);
            if (z52Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = bm.M(48.0f);
                }
                z12Var.setTranslationY(M);
            } else if (this.b2 && ((t22Var = this.H1) == null || t22Var.X())) {
                if (z) {
                    f10 = bm.M(84.0f);
                } else {
                    f10 = f3;
                }
                z12Var2.setTranslationY(f10);
            }
            if (!z) {
                z12Var.setVisibility(4);
                z12Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        h22Var.g(i, z2);
        if (this.L2 != null) {
            M1 = 0;
        } else {
            M1 = xi7.s1(this.N2).M1(k0());
        }
        h22Var.i(f0() + this.H1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c22Var.getLayoutParams();
        int max = Math.max(bm.M(48.0f), h22Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            c22Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        z22 z22Var = this.d3;
        if (z22Var != null && !this.B4) {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            z22Var.l(p1Var);
            return;
        }
        this.C4 = null;
        P0();
    }

    public final void d0() {
        t22 t22Var;
        if (this.E == 1) {
            jz jzVar = this.f3;
            float f = jzVar.t;
            fya fyaVar = this.R3;
            if (fyaVar != null) {
                this.R3 = null;
                fyaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            l22 l22Var = this.Q3;
            l22Var.getClass();
            l22Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            yo1 yo1Var = this.T3;
            this.T3 = null;
            if (yo1Var != null) {
                yo1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (t22Var = this.H1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new fl(this, t22Var, (byte) 7));
                ofFloat.addListener(new v5(this, t22Var, (byte) 15));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(t63.f);
                this.U3 = ofFloat;
                ofFloat.start();
                return;
            }
            jzVar.t = 0.0f;
            t22 t22Var2 = this.H1;
            if (t22Var2 != null) {
                t22Var2.setTranslationY(0.0f);
            }
        }
    }

    public final void d1(t22 t22Var) {
        long j = this.f2;
        t92 t92Var = this.U0;
        if (t22Var == t92Var) {
            j = t92Var.L;
        } else if (t22Var == this.p1) {
            j = 1;
        } else if (t22Var == this.r1) {
            j = 3;
        } else if (t22Var == this.v1) {
            j = 4;
        } else if (t22Var == this.q1) {
            j = 5;
        } else if (t22Var == this.u1) {
            j = 6;
        } else if (t22Var == this.s1) {
            j = 9;
        } else if (t22Var == this.x1) {
            j = 10;
        } else if (t22Var == this.y1) {
            j = 11;
        } else if (t22Var == this.t1) {
            j = 12;
        } else if (t22Var == this.z1) {
            j = 14;
        } else if (t22Var == this.A1) {
            j = 13;
        } else if (t22Var == this.B1) {
            j = 16;
        } else if (t22Var == this.C1) {
            j = 17;
        }
        e1(t22Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != dv7.V0 && i != dv7.b5 && i != dv7.H1) {
            if (i == dv7.k5) {
                this.L0 = xi7.s1(njc.t0).H0();
                return;
            }
            return;
        }
        y22 y22Var = this.E2;
        if (y22Var != null) {
            y22Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        f22 f22Var;
        c22 c22Var;
        if (!this.H1.x() && !this.N) {
            t22 t22Var = this.H1;
            y52 y52Var = this.C1;
            if (t22Var == y52Var && y52Var != null && !y52Var.W && y52Var.a1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.D1 = z;
            if (!z && (c22Var = this.N1) != null) {
                j(c22Var.getEditText());
            }
            if (!this.D1 && (f22Var = this.Y1) != null) {
                j(f22Var.getEditText());
            }
            e eVar = this.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            boolean z2 = this.F4;
            iwb iwbVar = this.a;
            if (!z2 && eVar != null && this.H1.getSelectedItemsCount() > 0 && !this.G0) {
                if (!this.D4) {
                    this.D4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, eVar.getParentActivity());
                    String M0 = kh6.M0(2131751357, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131751358, null);
                    alertDialog$Builder.j(kh6.M0(2131751364, null), new h12(this, (byte) 0));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), new h12(this, (byte) 3));
                    deVar.setOnCancelListener(new lt0(this, (byte) 3));
                    deVar.O = new o1(this, (byte) 14);
                    this.E4 = deVar;
                    deVar.show();
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        lxb.X(textView, nwb.q7, iwbVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                t22[] t22VarArr = this.F1;
                if (i >= t22VarArr.length) {
                    break;
                }
                t22 t22Var2 = t22VarArr[i];
                if (t22Var2 != null && this.H1 != t22Var2) {
                    t22Var2.x();
                }
                i++;
            }
            bm.r3(this, vo2.o(nwb.w0(nwb.a7, iwbVar), 0), true, new h12(this, (byte) 14));
            if (eVar != null) {
                bm.o3(this, eVar.isLightStatusBar());
            }
            this.i3 = false;
            super.dismiss();
            this.F4 = false;
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (!this.N) {
            if (editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                v(true, false);
                editTextBoldCursor.requestFocus();
                if (z) {
                    bm.f3(new kz1(this, editTextBoldCursor, (byte) 7));
                }
            } else if (i > 0) {
                bm.g3(new zt1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.A2 = false;
            }
        }
    }

    public final void e1(t22 t22Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        l72 l72Var;
        l72 l72Var2;
        a42 a42Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        f32 f32Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (f32Var.z2 == null && f32Var.I1 == null && f32Var.V1 == null) {
            t22 t22Var2 = f32Var.H1;
            if (t22Var2 == t22Var) {
                t22Var2.V();
                return;
            }
            x82 x82Var = f32Var.t1;
            e eVar = f32Var.k1;
            if (t22Var == x82Var && !njc.h(f32Var.N2).p()) {
                new ys8(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            f32Var.w0.a(z2, z);
            f32Var.y0.h(Long.valueOf(j), z);
            f32Var.H2 = false;
            f32Var.F2 = false;
            f32Var.J2 = 0.0f;
            f32Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = f32Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            z12 z12Var = f32Var.B2;
            z12Var.setAlpha(1.0f);
            z12Var.setTranslationY(f32Var.J2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = f32Var.G1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((a42) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            f32Var.f2 = j;
            a22 a22Var = f32Var.C2;
            int childCount = a22Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = a22Var.getChildAt(i6);
                float f2 = f;
                if (childAt instanceof v22) {
                    ((v22) childAt).b(true);
                } else if (childAt instanceof u22) {
                    ((u22) childAt).a(true);
                }
                i6++;
                f = f2;
            }
            float f3 = f;
            f32Var.I1 = t22Var;
            xta xtaVar = f32Var.h2;
            if (xtaVar != null) {
                xtaVar.w(false);
            }
            z52 z52Var = f32Var.i2;
            if (z52Var.d == f3) {
                f32Var.p1(f32Var.I1);
            }
            if (f32Var.I1.q() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z52Var.g != z3) {
                z52Var.g = z3;
                z52Var.a();
            }
            f32Var.S();
            f32Var.H1.C();
            t22 t22Var3 = f32Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
            if (t22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            f32Var.I1.T(f32Var.H1);
            f32Var.I1.setVisibility(0);
            f32Var.B(f32Var.I1);
            f32Var.K();
            if (t22Var.getParent() != null) {
                f32Var.d.removeView(f32Var.I1);
            }
            int indexOfChild = f32Var.d.indexOfChild(f32Var.H1);
            if (f32Var.I1.getParent() != f32Var.d) {
                O0(f32Var.I1);
                o22 o22Var = f32Var.d;
                t22 t22Var4 = f32Var.I1;
                if (t22Var4 != f32Var.u1) {
                    indexOfChild++;
                }
                o22Var.addView(t22Var4, indexOfChild, k1f.c(-1.0f, -1));
            }
            ds0 ds0Var = new ds0(f32Var, (byte) 7);
            t22 t22Var5 = f32Var.H1;
            boolean z4 = t22Var5 instanceof y72;
            l22 l22Var = f32Var.j1;
            if (!z4 && !(f32Var.I1 instanceof y72)) {
                if (z) {
                    AnimatorSet animatorSet = f32Var.p2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        f32Var.p2 = null;
                    }
                    f32Var.S0 = false;
                    if (z52Var.f) {
                        z52Var.f = false;
                        f32Var.u0.a(false, true);
                        if (f32Var.b2 && f32Var.M1.getTag() == null) {
                            z12Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            bm.o3(f32Var, eVar.isLightStatusBar());
                        }
                    }
                    f32Var.T();
                    jz jzVar = f32Var.f3;
                    jzVar.p = Math.max(jzVar.k[0], f3);
                    jzVar.q = jzVar.u;
                    jzVar.n = f3;
                    jzVar.o = f3;
                    jzVar.m = true;
                    f32Var.I1.setAlpha(f3);
                    t22 t22Var6 = f32Var.H1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(f32Var.H1, l22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(z52Var, z52.i, z52Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(t63.f);
                    f32Var = this;
                    animatorSet2.addListener(new k22(f32Var, jzVar, ds0Var, t22Var6, (byte) 0));
                    f32Var.z2 = animatorSet2;
                    t22 t22Var7 = f32Var.H1;
                    l22Var.getClass();
                    l22Var.a(t22Var7, valueOf);
                    animatorSet2.start();
                } else {
                    t22Var5.setAlpha(f3);
                    ds0Var.run();
                    f32Var.u1();
                    f32Var.d.invalidate();
                }
            } else {
                int max = Math.max(f32Var.I1.getWidth(), f32Var.H1.getWidth());
                t22 t22Var8 = f32Var.I1;
                if (t22Var8 instanceof y72) {
                    t22Var8.setTranslationX(max);
                    t22 t22Var9 = f32Var.H1;
                    if ((t22Var9 instanceof ChatAttachAlertPhotoLayout) && (l72Var2 = ((ChatAttachAlertPhotoLayout) t22Var9).e0) != null) {
                        l72Var2.setVisibility(4);
                    }
                } else {
                    f32Var.H1.setTranslationX(-max);
                    t22 t22Var10 = f32Var.I1;
                    if (t22Var10 == chatAttachAlertPhotoLayout && (l72Var = ((ChatAttachAlertPhotoLayout) t22Var10).e0) != null) {
                        l72Var.setVisibility(0);
                    }
                }
                f32Var.I1.setAlpha(1.0f);
                f32Var.H1.setAlpha(1.0f);
                t22 t22Var11 = f32Var.H1;
                if (z) {
                    l22Var.getClass();
                    l22Var.a(t22Var11, valueOf);
                    f32Var.d.getViewTreeObserver().addOnPreDrawListener(new dh1(f32Var, t22Var, ds0Var, (byte) 1));
                } else {
                    t22Var11.E(1.0f);
                    f32Var.I1.E(1.0f);
                    f32Var.H1.u();
                    f32Var.I1.u();
                    f32Var.d.invalidate();
                    t22 t22Var12 = f32Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    l22Var.getClass();
                    l22Var.a(t22Var12, valueOf2);
                    ds0Var.run();
                }
            }
            a aVar = f32Var.g2;
            if (aVar != null) {
                boolean z5 = t22Var instanceof a42;
                if (z5) {
                    a42Var = (a42) t22Var;
                } else {
                    a42Var = null;
                }
                if (a42Var != null && a42Var.i0) {
                    int customActionBarColorKey = a42Var.getCustomActionBarColorKey();
                    iwb iwbVar = f32Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = nwb.w0(customActionBarColorKey, iwbVar);
                    } else {
                        customActionBarBackground = a42Var.getCustomActionBarBackground();
                    }
                    int i7 = customActionBarBackground;
                    boolean z6 = a42Var.l0;
                    f32Var.b1 = z6;
                    f32Var.m3 = i7;
                    f32Var.l3 = true;
                    ax0 ax0Var = new ax0();
                    if (z6) {
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    ax0Var.c(ax0Var.a, i2, iwbVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    ax0Var.c(ax0Var.b, i3, iwbVar);
                    aVar.updateColors();
                    ax0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (xtaVar != null) {
                        int a = ax0Var.a(nwb.G6);
                        xtaVar.setTitleColor(a);
                        i = 0;
                        xtaVar.d0(a, false);
                        xtaVar.c0(ax0Var.a(nwb.u8), false);
                        xtaVar.h0();
                    } else {
                        i = 0;
                    }
                    f32Var.N(i7);
                } else {
                    i = 0;
                    if (f32Var.l3) {
                        f32Var.l3 = false;
                        f32Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        f32Var.v1();
                        f32Var.B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = bm.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = bm.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final int f0() {
        ta7 ta7Var;
        ra7 ra7Var;
        e eVar = this.k1;
        if (!(eVar instanceof kw1) || (ta7Var = ((kw1) eVar).x5) == null || (ra7Var = ta7Var.b) == null) {
            return 0;
        }
        return ra7Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        f32 f32Var;
        if (this.s1 == null) {
            f32Var = this;
            x82 x82Var = new x82(f32Var, getContext(), false, this.a, bool);
            f32Var.s1 = x82Var;
            f32Var.F1[1] = x82Var;
            x82Var.setDelegate(new h12(f32Var, (byte) 18));
        } else {
            f32Var = this;
        }
        f32Var.e1(f32Var.s1, 9L, z);
    }

    @Override
    public final boolean g(Rect rect) {
        View view;
        e eVar = this.k1;
        if (eVar != null) {
            view = eVar.getFragmentView();
        } else {
            view = null;
        }
        if (view == null || !view.isAttachedToWindow() || view.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.M3;
        view.getLocationOnScreen(iArr);
        View view2 = this.b;
        if (view2.getWidth() <= 0) {
            view2 = view.getRootView();
        }
        int[] iArr2 = this.N3;
        view2.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, view.getWidth() + i, view2.getHeight());
        return true;
    }

    public final View[] g0() {
        z12 z12Var;
        z12 z12Var2;
        z12 z12Var3;
        io ioVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr == null && (z12Var = this.M1) != null && (z12Var2 = this.Q1) != null && (z12Var3 = this.B2) != null && (ioVar = this.I2) != null && (radialProgressView = this.G2) != null) {
            View[] viewArr2 = {z12Var, z12Var2, z12Var3, ioVar, radialProgressView};
            this.p3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        b32 b32Var = this.o3;
        int i3 = b32Var.c - i;
        if (i3 > 0) {
            t22 t22Var = this.H1;
            if (t22Var != null) {
                recyclerView = t22Var.getKeyboardList();
            } else {
                recyclerView = null;
            }
            if (recyclerView != null && recyclerView.isShown() && recyclerView.getLayoutManager() != null) {
                if (recyclerView.canScrollVertically(1)) {
                    i2 = (recyclerView.computeVerticalScrollRange() - recyclerView.computeVerticalScrollOffset()) - recyclerView.computeVerticalScrollExtent();
                } else {
                    i2 = 0;
                }
                i3 = Math.min(i3, Math.max(0, i2));
            }
            if (i3 > 0) {
                b32Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<nxb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            t22[] t22VarArr = this.F1;
            if (i < t22VarArr.length) {
                t22 t22Var = t22VarArr[i];
                if (t22Var != null && (themeDescriptions = t22Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new nxb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            return ((kw1) eVar).e;
        }
        return xi7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.v3 = false;
        t22 t22Var = this.u3;
        if (t22Var != null) {
            this.u3 = null;
            t22Var.H();
        }
        t22 t22Var2 = this.H1;
        if (t22Var2 == null) {
            return;
        }
        this.u3 = t22Var2;
        b32 b32Var = this.o3;
        int i2 = b32Var.a;
        int i3 = this.b0;
        if (i3 < 0) {
            i3 = this.T.g;
        }
        this.w3 = Math.max(i2, Math.max(0, i3 - this.T.e));
        this.x3 = b32Var.a;
        this.y3 = z;
        if ((this.H1 instanceof a42) && !this.H2) {
            if (z) {
                i = 8;
            }
            this.B2.setVisibility(i);
        }
        this.u3.I(z);
    }

    public final float i0() {
        z12 z12Var = this.M1;
        float alpha = 1.0f - z12Var.getAlpha();
        return z12Var.getMeasuredHeight() - (alpha * (z12Var.getMeasuredHeight() - bm.M(84.0f)));
    }

    public final void i1() {
        t22 t22Var;
        int i;
        int i2;
        if (this.N1 != null && this.Y1 != null && (t22Var = this.H1) != null) {
            boolean z = true;
            if (t22Var.getOwnEmojiPanelView() != null) {
                if (this.H1.p()) {
                    i2 = this.H1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                xw3 j0 = j0();
                if (j0.e) {
                    i = j0.getEmojiPadding();
                } else {
                    i = 0;
                }
                if (j0.N) {
                    this.q3 = true;
                }
                i2 = i;
            }
            zy zyVar = this.H;
            if (i2 > 0) {
                this.q3 = false;
                if (zyVar.w != i2 || zyVar.s == 1 || this.r3) {
                    this.r3 = false;
                    zyVar.g(i2);
                    t0(r0());
                }
            } else if (zyVar.w != 0 && !this.r3) {
                this.r3 = true;
                if (!this.q3 || this.G) {
                    z = false;
                }
                zyVar.i(z);
            }
        }
    }

    public final xw3 j0() {
        t22 t22Var;
        if (this.h1 && ((t22Var = this.H1) == this.p1 || t22Var == this.w1)) {
            return this.Y1;
        }
        return this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        if (eVar instanceof kw1) {
            return ((kw1) eVar).a();
        }
        return this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        t22 t22Var;
        float f;
        int i;
        boolean z3;
        this.u0.a(z, z2);
        z52 z52Var = this.i2;
        if (z != z52Var.f) {
            z52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            z12 z12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                z12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    if (this.h3) {
                        i = nwb.ih;
                    } else {
                        i = nwb.h5;
                    }
                    if (vo2.h(nwb.w0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    bm.o3(this, z3);
                } else {
                    bm.o3(this, eVar.isLightStatusBar());
                }
            }
            float f2 = 0.0f;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.p2 = animatorSet2;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                animatorSet2.setDuration(Math.abs(f - z52Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                pn pnVar = z52.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(z52Var, pnVar, f2));
                this.p2.playTogether(arrayList);
                this.p2.addListener(new a8((byte) 15, this, z));
                this.p2.setInterpolator(t63.g);
                this.p2.setDuration(220L);
                this.p2.start();
                return;
            }
            if (z && this.b2 && ((t22Var = this.H1) == null || t22Var.X())) {
                z12Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            z52Var.b(f2);
        }
    }

    public final int l0() {
        y12 y12Var;
        int N0 = N0() + bm.M(7.0f);
        if (this.h1 && (y12Var = this.X1) != null && y12Var.getVisibility() == 0 && y12Var.getAlpha() > 0.0f) {
            return bm.X1(y12Var.getAlpha(), N0, y12Var.getMeasuredHeight() + bm.M(11.0f) + bm.M(1.0f) + m0());
        }
        return N0;
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        c22 c22Var = this.N1;
        c22Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            t22 t22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((t22Var == chatAttachAlertPhotoLayout || t22Var == this.w1) && this.h1) {
                y12 y12Var = this.X1;
                alpha = (y12Var.getAlpha() * y12Var.getMeasuredHeight()) + (y12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-c22Var.getHeight()) - this.o3.a;
            }
            if (Math.abs(this.G4.getTranslationY() - alpha) > 0.5f) {
                this.G4.setTranslationY(alpha);
                this.G4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                }
            }
        }
        R();
    }

    public final int m0() {
        return (bm.M(6.0f) + (bm.M(23.0f) + ((N0() / 2) - bm.M(1.0f)))) - bm.M(11.0f);
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f32.m1(int):void");
    }

    public final gua n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            gua guaVar = new gua(getContext());
            this.k2 = guaVar;
            this.d.addView(guaVar, k1f.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        xw3 xw3Var;
        a54 a54Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                xw3Var = this.N1;
            } else {
                xw3Var = this.Y1;
            }
            if (xw3Var != null) {
                a54Var = xw3Var.getEmojiView();
            } else {
                a54Var = null;
            }
            if (a54Var != null && a54Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.T.e) {
                    max = height - a54Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - a54Var.getTop());
                }
                if (a54Var.getTranslationY() != max) {
                    a54Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0(t22 t22Var) {
        int q0 = (q0() + t22Var.getButtonsHideOffset()) - bm.M(13.0f);
        if (t22Var == this.p1) {
            return Math.min(q0, l0());
        }
        return q0;
    }

    public final void o1() {
        e45 e45Var = this.d1;
        if (e45Var != null) {
            e45Var.updateColors();
            e45Var.invalidateSelf();
        }
        e45 e45Var2 = this.c1;
        if (e45Var2 != null) {
            e45Var2.updateColors();
            e45Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i < arrayList.size()) {
                ((e45) arrayList.get(i)).updateColors();
                ((e45) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        xta xtaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.j2 || (xtaVar = this.h2) == null || !xtaVar.R()) {
            a aVar = this.g2;
            if (aVar.o0) {
                aVar.r(true);
            } else if (this.H1.r()) {
            } else {
                if (j0() != null && j0().e) {
                    j0().m(true);
                } else {
                    super.onBackPressed();
                }
            }
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            bm.o3(this, eVar.isLightStatusBar());
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.H1.Q(i)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.T0);
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.remove(this.T0);
        }
    }

    public final int p0() {
        boolean o;
        int i;
        boolean z = this.h3;
        iwb iwbVar = this.a;
        if (z) {
            return nwb.w0(nwb.ih, iwbVar);
        }
        if (iwbVar != null) {
            o = iwbVar.b();
        } else {
            o = nwb.I.o();
        }
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            long longValue = ((Long) rc6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += rc6Var.c();
            }
        }
        float a = r2f.a(f, 0.0f, 1.0f);
        int w0 = nwb.w0(nwb.h5, iwbVar);
        if (o) {
            i = nwb.a7;
        } else {
            i = nwb.i5;
        }
        return vo2.f(a, w0, nwb.w0(i, iwbVar));
    }

    public final void p1(t22 t22Var) {
        boolean z;
        xta xtaVar;
        if (t22Var != null && !t22Var.a0()) {
            z = false;
        } else {
            z = true;
        }
        z52 z52Var = this.i2;
        if (z52Var != null && z52Var.h != z) {
            z52Var.h = z;
            z52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (xtaVar = this.h2) != null) {
                xtaVar.w(false);
            }
            this.g2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f32.q():void");
    }

    public final int q0() {
        int i;
        y12 y12Var = this.X1;
        if (y12Var != null) {
            i = (int) (y12Var.getAlpha() * y12Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void q1(t22 t22Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        t22 t22Var2;
        if (t22Var != null && (currentItemTop = t22Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (t22Var == this.H1) {
                this.Y3 = currentItemTop;
                RecyclerView recyclerView2 = this.E3;
                if (recyclerView2 != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView2.getScrollState() == 0))) {
                    this.E3 = null;
                    this.D3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t22Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int A = k10.A(11.0f, i2, currentItemTop);
            t22 t22Var3 = this.H1;
            if (t22Var3 == t22Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((t22Var3 instanceof y72) || (this.I1 instanceof y72)) {
                Object obj = this.z2;
                if ((obj instanceof fya) && ((fya) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.f3.b;
            if (iArr[c] != A || z) {
                iArr[c] = A;
                this.d.invalidate();
            }
            if (i != 0 && t22Var == (t22Var2 = this.H1)) {
                if (t22Var2 != null) {
                    recyclerView = t22Var2.getKeyboardList();
                }
                if (recyclerView != null && recyclerView.getScrollState() != 0 && !k() && this.o3.c > r0()) {
                    g1(r0());
                }
            }
        }
    }

    public final int r0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return Math.max(i, this.H.w);
    }

    public final void r1(boolean z) {
        mn7 mn7Var;
        if (this.p1 != null && (mn7Var = this.r2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.h0();
            mn7Var.e = z2;
            if (!z) {
                mn7Var.f.a(z2);
            }
            mn7Var.invalidateSelf();
            F(true);
        }
    }

    public final float s0(jz jzVar) {
        int N0 = N0();
        float M = N0 - ((N0 - bm.M(46.0f)) / 2.0f);
        return Math.max(M, (jzVar.u - this.X1.getTop()) + bm.U1(bm.X1(this.g4, bm.M(13.0f), m0()) + bm.M(9.0f), M - bm.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        t22 t22Var = this.p1;
        if (z) {
            if (!this.N0) {
                return;
            }
            if (this.w1 == null) {
                Context context = getContext();
                iwb iwbVar = this.z0;
                if (iwbVar == null) {
                    iwbVar = this.a;
                }
                ?? t22Var2 = new t22(this, iwbVar, context);
                t22Var2.P = 0.0f;
                t22Var2.Q = 0.0f;
                t22Var2.R = 0.0f;
                t22Var2.S = 0.0f;
                t22Var2.T = 0.0f;
                t22Var2.U = 0.0f;
                t22Var2.V = null;
                t22Var2.W = false;
                t22Var2.b0 = 0.0f;
                t22Var2.f0 = false;
                t22Var2.h0 = Integer.MIN_VALUE;
                t22Var2.i0 = false;
                f32 f32Var = t22Var2.d;
                t22Var2.j0 = !f32Var.o();
                t22Var2.J = iwbVar;
                t22Var2.n = true;
                t22Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                t22Var2.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = nwb.j5;
                iwb iwbVar2 = t22Var2.c;
                lxb.X(textView, i, iwbVar2);
                textView.setText(kh6.M0(2131753943, null));
                textView.setTypeface(bm.o());
                textView.setCompoundDrawablePadding(bm.M(4.0f));
                textView.setPadding(0, 0, bm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                cv cvVar = new cv(t22Var2, context, iwbVar2, (byte) 10);
                t22Var2.K = cvVar;
                cvVar.setAdapter(new is(t22Var2, (byte) 3));
                ra6 ra6Var = new ra6(1, false);
                t22Var2.L = ra6Var;
                cvVar.setLayoutManager(ra6Var);
                cvVar.setClipChildren(false);
                cvVar.setClipToPadding(false);
                cvVar.setOverScrollMode(2);
                cvVar.setVerticalScrollBarEnabled(false);
                x72 x72Var = new x72(t22Var2, context);
                t22Var2.M = x72Var;
                x72Var.setClipToPadding(true);
                x72Var.setClipChildren(true);
                t22Var2.addView(cvVar, k1f.c(-1.0f, -1));
                t22Var2.setBlur3Capture(cvVar);
                t22Var2.e0 = f32Var.p1;
                x72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t22Var2.e0;
                x72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                x72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                x72Var.c();
                UndoView undoView = new UndoView(context, null, false, f32Var.z0);
                t22Var2.N = undoView;
                undoView.setEnterOffsetMargin(bm.M(32.0f));
                t22Var2.addView(undoView, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                t22Var2.c0 = context.getResources().getDrawable(2131232575);
                this.w1 = t22Var2;
                t22Var2.bringToFront();
            }
            t22 t22Var3 = this.H1;
            y72 y72Var = this.w1;
            if (t22Var3 != y72Var) {
                t22Var = y72Var;
            }
            d1(t22Var);
            return;
        }
        d1(t22Var);
    }

    @Override
    public final void show() {
        super.show();
        this.M2 = false;
        F(true);
        H();
        if (this.l3) {
            this.l3 = false;
            this.b1 = false;
            a aVar = this.g2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            R();
        } else if (i == 3) {
            Q();
        } else if (i == 4) {
            Q();
        } else if (i == 5) {
            Q();
            h22 h22Var = this.R1;
            if (h22Var != null) {
                h22Var.setEphemeralFactor(f);
                h22Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.g4 = f;
            z52 z52Var = this.i2;
            if (z52Var != null && z52Var.e != f) {
                z52Var.e = f;
                z52Var.a();
            }
            o22 o22Var = this.d;
            if (o22Var != null) {
                o22Var.invalidate();
            }
        }
    }

    public final void t0(int i) {
        b32 b32Var = this.o3;
        if (i > b32Var.c) {
            b32Var.c = i;
            o22 o22Var = this.d;
            if (o22Var != null) {
                o22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        t22 t22Var = this.H1;
        if (t22Var != null && this.i2 != null && this.Y3 != Integer.MAX_VALUE && !this.f3.m) {
            t22 t22Var2 = this.I1;
            if (t22Var2 == null || (!(t22Var instanceof y72) && !(t22Var2 instanceof y72))) {
                this.Z3 = q0();
                if (this.E3 == null) {
                    if (op9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
                        z = false;
                        this.S0 = z;
                        k1(z, true);
                    }
                }
                z = true;
                this.S0 = z;
                k1(z, true);
            }
        }
    }

    public final void u0() {
        View view;
        xw3 j0;
        this.L3 = true;
        K();
        o22 o22Var = this.d;
        if (o22Var != null) {
            view = o22Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.G) {
            j(view);
        }
        t22 t22Var = this.H1;
        if ((t22Var == null || !t22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        y12 y12Var = this.X1;
        if (y12Var == null) {
            return;
        }
        y12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    public final void v0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f32.v0():void");
    }

    public final void v1() {
        int i;
        int i2;
        xta xtaVar = this.h2;
        if (xtaVar == null) {
            return;
        }
        boolean z = this.h3;
        if (z) {
            i = nwb.Wg;
        } else {
            i = nwb.j5;
        }
        iwb iwbVar = this.a;
        int w0 = nwb.w0(i, iwbVar);
        xtaVar.setTitleColor(w0);
        xtaVar.d0(w0, false);
        if (z) {
            i2 = nwb.Xg;
        } else {
            i2 = nwb.I5;
        }
        xtaVar.c0(nwb.w0(i2, iwbVar), false);
        xtaVar.updateColors();
    }

    public final boolean w0() {
        if (this.h1) {
            t22 t22Var = this.H1;
            if (t22Var == this.p1 || t22Var == this.w1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void w1() {
        u1();
        this.y2.invalidate();
        this.X1.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.k0();
        }
        l1();
        R();
    }

    public final boolean x0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        if (i > bm.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final boolean y0(View view) {
        t22 t22Var = this.H1;
        if (r0() > this.T.e && this.I1 == null && J(t22Var) && t22Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public f32(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
