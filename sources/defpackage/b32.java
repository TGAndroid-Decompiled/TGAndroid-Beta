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
public class b32 extends hz implements qv7, qy0, qb4 {
    public final jo A0;
    public i52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final jo B0;
    public q92 B1;
    public final v12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public u52 C1;
    public final w12 C2;
    public int C3;
    public p1 C4;
    public final sc D0;
    public boolean D1;
    public final qb6 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final u22 E2;
    public RecyclerView E3;
    public de E4;
    public final sc F0;
    public final p22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public zc1 G4;
    public boolean H0;
    public p22 H1;
    public boolean H2;
    public int H3;
    public final d45 H4;
    public boolean I0;
    public p22 I1;
    public final jo I2;
    public int I3;
    public final g55 I4;
    public int J0;
    public final rm0 J1;
    public float J2;
    public RecyclerView J3;
    public final l55 J4;
    public c K0;
    public final rm0 K1;
    public int K2;
    public final y K3;
    public final tm0 K4;
    public int L0;
    public final x12 L1;
    public db7 L2;
    public boolean L3;
    public final jc0 L4;
    public int M0;
    public final v12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final y12 N1;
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
    public final v12 Q1;
    public boolean Q2;
    public final h22 Q3;
    public ju5 R0;
    public final d22 R1;
    public boolean R2;
    public pza R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final w78 T0;
    public final RectF T1;
    public boolean T2;
    public ip1 T3;
    public r92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public lu5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final u12 X1;
    public boolean X2;
    public boolean X3;
    public x42 Y0;
    public final b22 Y1;
    public boolean Y2;
    public int Y3;
    public i32 Z0;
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
    public final u45 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final u45 d1;
    public boolean d2;
    public v22 d3;
    public final Paint d4;
    public final t12 e1;
    public final float e2;
    public i82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final iz f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final eva h2;
    public final boolean h3;
    public final on0 h4;
    public float i1;
    public final v52 i2;
    public boolean i3;
    public boolean i4;
    public final h22 j1;
    public boolean j2;
    public final ArrayList j3;
    public p22 j4;
    public final e k1;
    public nva k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final lva l2;
    public boolean l3;
    public Runnable l4;
    public wy1 m1;
    public final lva m2;
    public int m3;
    public byte m4;
    public vy0 n1;
    public final lva n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final lva o2;
    public final x22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public o42 q1;
    public final t7 q2;
    public boolean q3;
    public boolean q4;
    public l32 r1;
    public final co7 r2;
    public boolean r3;
    public float r4;
    public final on0 s0;
    public v82 s1;
    public final t7 s2;
    public boolean s3;
    public boolean s4;
    public final on0 t0;
    public v82 t1;
    public xm5 t2;
    public final es0 t3;
    public boolean t4;
    public final on0 u0;
    public i62 u1;
    public final t7 u2;
    public p22 u3;
    public boolean u4;
    public final on0 v0;
    public h52 v1;
    public final ny0 v2;
    public boolean v3;
    public g62 v4;
    public final on0 w0;
    public v72 w1;
    public final t7 w2;
    public int w3;
    public boolean w4;
    public final on0 x0;
    public z32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final zj9 y0;
    public a92 y1;
    public final k22 y2;
    public boolean y3;
    public File y4;
    public ew1 z0;
    public i52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public b32(Context context, e eVar, boolean z, boolean z2, boolean z3, final cyb cybVar) {
        super(context, cybVar);
        g55 g55Var;
        tm0 tm0Var;
        tm0 tm0Var2;
        p55 p55Var;
        p55 p55Var2;
        d45 d45Var;
        boolean z4;
        int i;
        int i2;
        ir irVar;
        int M;
        f73 f73Var = f73.h;
        this.s0 = new on0(0, this, f73Var, 380L, false);
        this.t0 = new on0(1, this, f73Var, 380L, false);
        this.u0 = new on0(2, this, f73Var, 380L, false);
        this.v0 = new on0(3, this, f73Var, 380L, false);
        this.w0 = new on0(4, this, f73Var, 380L, true);
        this.x0 = new on0(5, this, f73Var, 320L, false);
        zj9 zj9Var = new zj9(new e12(this, (byte) 1), f73Var, 380L);
        this.y0 = zj9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new h22(this, (byte) 0);
        this.o1 = false;
        p22[] p22VarArr = new p22[14];
        this.F1 = p22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        bw9 bw9Var = new bw9(this, (byte) 21);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = ilc.t0;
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
        this.f3 = new iz();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new Object();
        this.t3 = new es0(this, (byte) 4);
        this.z3 = 1.0f;
        ekd ekdVar = new ekd(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new bm1(this, (byte) 3);
        this.Q3 = new h22(this, (byte) 1);
        this.Y3 = Integer.MAX_VALUE;
        this.Z3 = Integer.MIN_VALUE;
        this.a4 = new nd(this, (byte) 3);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new on0(6, this, f73.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        l55 l55Var = new l55();
        this.J4 = l55Var;
        l55Var.a(gyb.u0(gyb.X5, this.a));
        this.e.G.add(new m45(l55Var, new e12(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && joa.f()) {
            d45 d45Var2 = new d45();
            this.H4 = d45Var2;
            p55 p55Var3 = new p55(l55Var);
            p55Var3.f = l55Var;
            p55Var3.h = d45Var2.d(2);
            p55Var = new p55(null);
            p55Var.f = l55Var;
            p55Var.h = d45Var2.d(3);
            g55Var = d45Var2.d(1);
            this.I4 = g55Var;
            tm0Var = new tm0(p55Var3, p55Var, l55Var);
            this.K4 = tm0Var;
            tm0Var.k = true;
            if (bf6.e(262144)) {
                M = bm.M(8.0f);
            } else {
                M = bm.M(48.0f);
            }
            int i4 = M;
            tm0Var.d = i4;
            tm0Var.e = i4;
            tm0 tm0Var3 = new tm0(p55Var, p55Var, l55Var);
            d45Var = d45Var2;
            tm0Var3.k = true;
            int M2 = bm.M(48.0f);
            tm0Var3.d = M2;
            tm0Var3.e = M2;
            tm0Var2 = tm0Var3;
            p55Var2 = p55Var3;
        } else {
            this.H4 = null;
            g55Var = n55.a;
            this.I4 = g55Var;
            tm0Var = new tm0(l55Var, l55Var, l55Var);
            this.K4 = tm0Var;
            tm0Var2 = new tm0(l55Var, l55Var, l55Var);
            p55Var = null;
            p55Var2 = null;
            d45Var = null;
        }
        g55 g55Var2 = g55Var;
        this.L4 = new jc0(this, (byte) 4);
        this.b4 = new wy(this.s, this.r);
        this.f4 = gyb.u0(gyb.b5, this.a);
        this.h3 = z;
        if ((eVar instanceof gw1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.l1 = z4;
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        uv7.f(i3).b(this, uv7.V0);
        uv7.f(i3).b(this, uv7.b5);
        uv7.f(i3).b(this, uv7.k5);
        uv7.f(i3).b(this, uv7.H1);
        arrayList.add(rect);
        k22 k22Var = new k22(this, context);
        this.y2 = k22Var;
        k22Var.setDelegate(new l22(this));
        this.d = k22Var;
        k22Var.addOnAttachStateChangeListener(new id(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        k22 k22Var2 = this.d;
        int i5 = this.w;
        k22Var2.setPadding(i5, 0, i5, 0);
        a aVar = new a(context, cybVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(bm.M(46.0f));
        aVar.setBackButtonDrawable(new pe0(false));
        int i6 = gyb.d5;
        izb.l(aVar, 1, i6, cybVar);
        tm0 tm0Var4 = tm0Var2;
        int i7 = gyb.C5;
        izb.l(aVar, 3, i7, cybVar);
        izb.l(aVar, 5, i6, cybVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new m22(this, (byte) 0));
        eva evaVar = new eva(context, cybVar);
        this.h2 = evaVar;
        tm0 tm0Var5 = tm0Var;
        evaVar.setBackButtonDrawable(new pe0(false));
        evaVar.setTitleGlass(true);
        evaVar.setAlpha(0.0f);
        evaVar.setVisibility(4);
        evaVar.setMenuOverlayProvider(new gh0(this, (byte) 1));
        this.i2 = new v52(aVar, evaVar, bw9Var);
        evaVar.setActionBarMenuOnItemClick(new m22(this, (byte) 1));
        lva a = evaVar.D().a(-100, 2131231250);
        this.l2 = a;
        a.setContentDescription(ki6.M0(2131754834, null));
        a.Y(false, false);
        kva menu = evaVar.getMenu();
        co7 co7Var = new co7();
        this.r2 = co7Var;
        menu.getClass();
        lva b = menu.b(-101, 0, null, co7Var, bm.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(ki6.M0(2131754834, null));
        b.Y(false, false);
        lva a2 = evaVar.getMenu().a(-102, 2131232512);
        this.n2 = a2;
        a2.setContentDescription(ki6.M0(2131745476, null));
        a2.Y(false, false);
        lva a3 = evaVar.getMenu().a(-103, 2131231250);
        this.o2 = a3;
        a3.setContentDescription(ki6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        p55 p55Var4 = p55Var;
        t7 t7Var = new t7(context, null, 0, gyb.u0(i6, this.a), false, cybVar);
        this.q2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(ki6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new e12(this, (byte) 11));
        t7Var.setAdditionalYOffset(bm.M(72.0f));
        t7Var.setTranslationX(bm.M(1.0f));
        zv9 c0 = gyb.c0(gyb.u0(i7, this.a), 6, -1);
        ezb M3 = izb.M(i7);
        t7Var.setBackground(c0);
        izb.j(t7Var, c0, null, M3, cybVar);
        t7 t7Var2 = new t7(context, null, 0, gyb.u0(i6, this.a), false, cybVar);
        this.s2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new co7());
        t7Var2.setContentDescription(ki6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(bm.M(72.0f));
        t7Var2.setTranslationX(-bm.M(3.0f));
        zv9 c02 = gyb.c0(gyb.u0(i7, this.a), 6, -1);
        ezb M4 = izb.M(i7);
        t7Var2.setBackground(c02);
        izb.j(t7Var2, c02, null, M4, cybVar);
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                w32 w32Var;
                int i8;
                byte b2 = r2;
                b32 b32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = b32Var.h1;
                        if (!z5) {
                            b32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = b32Var.h1;
                        if (z6) {
                            b32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        b32Var.H0();
                        return;
                    default:
                        if (b32Var.p1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof wu6) {
                                        wu6 wu6Var = (wu6) entry.getValue();
                                        if (wu6Var.d()) {
                                            wu6Var.O = Boolean.valueOf(j0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i9);
                                                if (childAt instanceof wg8) {
                                                    wg8 wg8Var = (wg8) childAt;
                                                    if (wg8Var.getPhotoEntry() == wu6Var) {
                                                        wg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                joa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.Y0();
                            }
                            b32Var.r1(true);
                            lva lvaVar = b32Var.m2;
                            eva evaVar2 = b32Var.h2;
                            xm5 xm5Var = b32Var.t2;
                            if (xm5Var != null) {
                                xm5Var.f(true);
                            }
                            xm5 xm5Var2 = new xm5(b32Var.getContext(), 1);
                            b32Var.t2 = xm5Var2;
                            if (!j0) {
                                i8 = 2131748550;
                            } else {
                                i8 = 2131748551;
                            }
                            xm5Var2.u(bm.V2(ki6.M0(i8, null)));
                            b32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((lvaVar.getWidth() / 2.0f) + (lvaVar.getX() + (evaVar2.getMenu().getTranslationX() + evaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            b32Var.t2.setTranslationY(((evaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - bm.M(54.0f));
                            xm5 xm5Var3 = b32Var.t2;
                            xm5Var3.r0 = new kz1(b32Var, xm5Var2, (byte) 3);
                            b32Var.d.addView(xm5Var3, l3f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i6;
            t7 t7Var3 = new t7(context, null, 0, gyb.u0(i6, this.a), false, cybVar);
            this.u2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(2131232512);
            t7Var3.setContentDescription(ki6.M0(2131745476, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-bm.M(42.0f));
            zv9 c03 = gyb.c0(gyb.u0(i7, this.a), 6, -1);
            ezb M5 = izb.M(i7);
            t7Var3.setBackground(c03);
            izb.j(t7Var3, c03, null, M5, cybVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        } else {
            i = i6;
        }
        t7 t7Var4 = new t7(context, null, 0, gyb.u0(i, this.a), false, cybVar);
        this.w2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(2131231250);
        t7Var4.setContentDescription(ki6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        zv9 c04 = gyb.c0(gyb.u0(i7, this.a), 3, -1);
        ezb M6 = izb.M(i7);
        t7Var4.setBackground(c04);
        izb.j(t7Var4, c04, null, M6, cybVar);
        t7Var4.e(1, 2131232054, ki6.M0(2131744437, null)).setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                gw1 gw1Var;
                byte b2 = r3;
                cyb cybVar2 = cybVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, cybVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i8 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i8;
                        r02.n = z7;
                        if (!b32Var.d3.V()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = iib.w(b32Var.N2, "webp");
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
                            cg4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        wu6 wu6Var = new wu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(wu6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, wu6Var);
                        if (eVar2 instanceof gw1) {
                            gw1Var = (gw1) eVar2;
                        } else {
                            gw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, s12Var, gw1Var);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        y12 y12Var = b32Var.N1;
                        if (y12Var != null) {
                            oj7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), cybVar2);
                            b1Var.k1(y12Var.getText());
                            b1Var.a2 = new cnc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            b22 b22Var = b32Var2.Y1;
                                            b22Var.setText(charSequence);
                                            b22Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            y12 y12Var2 = b32Var2.N1;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = b32Var.a1;
                            if (b32Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new k12(b32Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        b22 b22Var = b32Var.Y1;
                        if (b22Var != null) {
                            oj7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), cybVar2);
                            b1Var2.k1(b22Var.getText());
                            b1Var2.a2 = new cnc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            b22 b22Var2 = b32Var2.Y1;
                                            b22Var2.setText(charSequence);
                                            b22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            y12 y12Var2 = b32Var2.N1;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = b32Var.a1;
                            if (b32Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new k12(b32Var, (byte) 0));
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
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, cybVar);
        this.p1 = chatAttachAlertPhotoLayout;
        p22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, l3f.c(-1.0f, -1));
        t12 t12Var = new t12(this, context, (byte) 0);
        this.e1 = t12Var;
        this.d.addView(t12Var, l3f.g());
        u12 u12Var = new u12(context);
        this.X1 = u12Var;
        this.d.addView(u12Var, l3f.e(-1, -2, 55));
        this.d.addView(aVar, l3f.c(-2.0f, -1));
        this.d.addView(evaVar, l3f.c(-2.0f, -1));
        v12 v12Var = new v12(this, context, (byte) 0);
        this.B2 = v12Var;
        w12 w12Var = new w12(this, context);
        this.C2 = w12Var;
        w12Var.setClipChildren(true);
        w12Var.setClipToPadding(false);
        u22 u22Var = new u22(this, context);
        this.E2 = u22Var;
        w12Var.setAdapter(u22Var);
        qb6 qb6Var = new qb6(0, false);
        this.D2 = qb6Var;
        w12Var.setLayoutManager(qb6Var);
        w12Var.setVerticalScrollBarEnabled(false);
        w12Var.setHorizontalScrollBarEnabled(false);
        w12Var.setItemAnimator(null);
        w12Var.setLayoutAnimation(null);
        izb.l(w12Var, 21, gyb.u5, cybVar);
        w12Var.z2 = true;
        w12Var.setOverScrollMode(2);
        o45 o45Var = this.e;
        tm0Var5.j = o45Var;
        tm0Var4.j = o45Var;
        p55 p55Var5 = p55Var2;
        u45 a4 = oh0.a(o45Var, g55Var2, l55Var, t12Var);
        this.c1 = a4;
        u45 c = oh0.c(this.e, g55Var2, l55Var, t12Var, bm.M(72.0f), bm.M(96.0f), bm.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        rm0 c2 = tm0Var5.c(v12Var, u4e.g(cybVar), false);
        c2.s(bm.M(28.0f));
        c2.r(bm.M(7.0f));
        v12Var.setBackground(c2);
        w12Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        w12Var.setClipToOutline(true);
        sj sjVar = lsc.a;
        w12Var.setOutlineProvider(new jsc(bm.M(11.0f), bm.M(28.0f)));
        w12Var.setImportantForAccessibility(1);
        v12Var.addView(w12Var, l3f.g());
        this.d.addView(v12Var, l3f.e(-1, 70, 81));
        w12Var.setOnItemClickListener(new l0(this, cybVar, (byte) 8));
        w12Var.setOnItemLongClickListener(new e12(this, (byte) 2));
        jo joVar = new jo(context, true, false, true);
        this.I2 = joVar;
        joVar.setVisibility(8);
        joVar.setAlpha(0.0f);
        joVar.setGravity(17);
        joVar.setTypeface(bm.o());
        int M7 = bm.M(16.0f);
        joVar.setPadding(M7, 0, M7, 0);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                w32 w32Var;
                int i8;
                byte b2 = r2;
                b32 b32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = b32Var.h1;
                        if (!z5) {
                            b32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = b32Var.h1;
                        if (z6) {
                            b32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        b32Var.H0();
                        return;
                    default:
                        if (b32Var.p1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof wu6) {
                                        wu6 wu6Var = (wu6) entry.getValue();
                                        if (wu6Var.d()) {
                                            wu6Var.O = Boolean.valueOf(j0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof wg8) {
                                                    wg8 wg8Var = (wg8) childAt;
                                                    if (wg8Var.getPhotoEntry() == wu6Var) {
                                                        wg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                joa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.Y0();
                            }
                            b32Var.r1(true);
                            lva lvaVar = b32Var.m2;
                            eva evaVar2 = b32Var.h2;
                            xm5 xm5Var = b32Var.t2;
                            if (xm5Var != null) {
                                xm5Var.f(true);
                            }
                            xm5 xm5Var2 = new xm5(b32Var.getContext(), 1);
                            b32Var.t2 = xm5Var2;
                            if (!j0) {
                                i8 = 2131748550;
                            } else {
                                i8 = 2131748551;
                            }
                            xm5Var2.u(bm.V2(ki6.M0(i8, null)));
                            b32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((lvaVar.getWidth() / 2.0f) + (lvaVar.getX() + (evaVar2.getMenu().getTranslationX() + evaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            b32Var.t2.setTranslationY(((evaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - bm.M(54.0f));
                            xm5 xm5Var3 = b32Var.t2;
                            xm5Var3.r0 = new kz1(b32Var, xm5Var2, (byte) 3);
                            b32Var.d.addView(xm5Var3, l3f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(joVar, l3f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, l3f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i8 = gyb.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        izb.s(imageView, i8, cybVar, mode);
        imageView.setImageResource(2131231846);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                w32 w32Var;
                int i82;
                byte b2 = r2;
                b32 b32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = b32Var.h1;
                        if (!z5) {
                            b32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = b32Var.h1;
                        if (z6) {
                            b32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        b32Var.H0();
                        return;
                    default:
                        if (b32Var.p1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof wu6) {
                                        wu6 wu6Var = (wu6) entry.getValue();
                                        if (wu6Var.d()) {
                                            wu6Var.O = Boolean.valueOf(j0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof wg8) {
                                                    wg8 wg8Var = (wg8) childAt;
                                                    if (wg8Var.getPhotoEntry() == wu6Var) {
                                                        wg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                joa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.Y0();
                            }
                            b32Var.r1(true);
                            lva lvaVar = b32Var.m2;
                            eva evaVar2 = b32Var.h2;
                            xm5 xm5Var = b32Var.t2;
                            if (xm5Var != null) {
                                xm5Var.f(true);
                            }
                            xm5 xm5Var2 = new xm5(b32Var.getContext(), 1);
                            b32Var.t2 = xm5Var2;
                            if (!j0) {
                                i82 = 2131748550;
                            } else {
                                i82 = 2131748551;
                            }
                            xm5Var2.u(bm.V2(ki6.M0(i82, null)));
                            b32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((lvaVar.getWidth() / 2.0f) + (lvaVar.getX() + (evaVar2.getMenu().getTranslationX() + evaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            b32Var.t2.setTranslationY(((evaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - bm.M(54.0f));
                            xm5 xm5Var3 = b32Var.t2;
                            xm5Var3.r0 = new kz1(b32Var, xm5Var2, (byte) 3);
                            b32Var.d.addView(xm5Var3, l3f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        v12 v12Var2 = new v12(this, context, (byte) 1);
        this.M1 = v12Var2;
        x12 x12Var = new x12(this, context);
        this.L1 = x12Var;
        v12Var2.addView(x12Var, l3f.e(-1, -1, 119));
        rm0 c3 = tm0Var4.c(k22Var, u4e.n(cybVar), false);
        this.J1 = c3;
        c3.V = true;
        c3.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        c3.v(bm.M(32.0f));
        c3.T.g = 0.4f;
        c3.o();
        rm0 c4 = tm0Var5.c(x12Var, u4e.n(cybVar), false);
        this.K1 = c4;
        c4.s(bm.M(22.0f));
        c4.r(bm.M(7.0f));
        x12Var.setPadding(bm.M(7.0f), bm.M(5.0f), bm.M(7.0f), bm.M(5.0f));
        v12Var2.setWillNotDraw(false);
        v12Var2.setVisibility(4);
        v12Var2.setAlpha(0.0f);
        this.d.addView(v12Var2, l3f.e(-1, -2, 83));
        v12Var2.setOnTouchListener(new s8((byte) 28));
        jo joVar2 = new jo(context, false, false, false);
        this.A0 = joVar2;
        joVar2.setAllowCancel(true);
        joVar2.setScaleProperty(0.6f);
        joVar2.setVisibility(8);
        joVar2.setTextSize(bm.M(15.0f));
        int i9 = gyb.s6;
        izb.U(joVar2, i9, cybVar);
        joVar2.setTypeface(bm.o());
        joVar2.setGravity(17);
        x12Var.addView(joVar2, l3f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        sc scVar = new sc(context);
        this.D0 = scVar;
        imageView2.setImageDrawable(scVar);
        imageView2.setScaleType(scaleType);
        int i10 = gyb.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        izb.s(imageView2, i10, cybVar, mode2);
        int i11 = gyb.c6;
        zv9 c05 = gyb.c0(gyb.u0(i11, this.a), 1, bm.M(16.0f));
        ezb M8 = izb.M(i11);
        imageView2.setBackground(c05);
        izb.j(imageView2, c05, null, M8, cybVar);
        x12Var.addView(imageView2, l3f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(ki6.M0(2131755003, null));
        v9f.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                gw1 gw1Var;
                byte b2 = r3;
                cyb cybVar2 = cybVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, cybVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!b32Var.d3.V()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = iib.w(b32Var.N2, "webp");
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
                            cg4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        wu6 wu6Var = new wu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(wu6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, wu6Var);
                        if (eVar2 instanceof gw1) {
                            gw1Var = (gw1) eVar2;
                        } else {
                            gw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, s12Var, gw1Var);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        y12 y12Var = b32Var.N1;
                        if (y12Var != null) {
                            oj7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), cybVar2);
                            b1Var.k1(y12Var.getText());
                            b1Var.a2 = new cnc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            b22 b22Var2 = b32Var2.Y1;
                                            b22Var2.setText(charSequence);
                                            b22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            y12 y12Var2 = b32Var2.N1;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = b32Var.a1;
                            if (b32Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new k12(b32Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        b22 b22Var = b32Var.Y1;
                        if (b22Var != null) {
                            oj7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), cybVar2);
                            b1Var2.k1(b22Var.getText());
                            b1Var2.a2 = new cnc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            b22 b22Var2 = b32Var2.Y1;
                                            b22Var2.setText(charSequence);
                                            b22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            y12 y12Var2 = b32Var2.N1;
                                            y12Var2.setText(charSequence);
                                            y12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = b32Var.a1;
                            if (b32Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new k12(b32Var, (byte) 0));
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
        this.L0 = oj7.s1(ilc.t0).H0();
        y12 y12Var = new y12(this, context, k22Var, cybVar);
        this.N1 = y12Var;
        y12Var.K = true;
        y12Var.setKeyboardHost(ekdVar);
        y12Var.setHint(ki6.M0(2131754447, "AddCaption"));
        y12Var.v();
        y12Var.getEditText().setLayoutParams(l3f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        y12Var.getEditText().addTextChangedListener(new z12(this, (byte) 0));
        x12Var.addView(y12Var, l3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        x12Var.setClipChildren(false);
        v12Var2.setClipChildren(false);
        y12Var.setClipChildren(false);
        u12Var.setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(10.0f), bm.M(10.0f));
        u12Var.setWillNotDraw(false);
        b22 b22Var = new b22(this, context, k22Var, cybVar);
        this.Y1 = b22Var;
        b22Var.K = true;
        b22Var.setKeyboardHost(ekdVar);
        b22Var.getEditText().addTextChangedListener(new c22(this, eVar));
        b22Var.getEditText().setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        b22Var.getEditText().setLayoutParams(l3f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        b22Var.getEditText().setTextSize(1, 17.0f);
        b22Var.getEmojiButton().setLayoutParams(l3f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        b22Var.setHint(ki6.M0(2131754447, "AddCaption"));
        u12Var.addView(b22Var, l3f.e(-1, -2, 119));
        u12Var.setAlpha(0.0f);
        u12Var.setVisibility(8);
        y12Var.addView(imageView, l3f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        rm0 c5 = tm0Var5.c(u12Var, u4e.n(cybVar), false);
        c5.s(bm.M(22.0f));
        c5.r(bm.M(7.0f));
        u12Var.setBackground(c5);
        u12Var.setPadding(bm.M(11.0f), bm.M(9.0f), bm.M(11.0f), bm.M(9.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.B0 = joVar3;
        joVar3.setScaleProperty(0.6f);
        joVar3.setVisibility(8);
        joVar3.setTextSize(bm.M(15.0f));
        izb.U(joVar3, i9, cybVar);
        joVar3.setTypeface(bm.o());
        joVar3.setGravity(17);
        joVar3.setAllowCancel(true);
        u12Var.addView(joVar3, l3f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231847);
        izb.s(imageView3, gyb.Ie, cybVar, mode);
        b22Var.addView(imageView3, l3f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                w32 w32Var;
                int i82;
                byte b2 = r2;
                b32 b32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = b32Var.h1;
                        if (!z5) {
                            b32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = b32Var.h1;
                        if (z6) {
                            b32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        b32Var.H0();
                        return;
                    default:
                        if (b32Var.p1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof wu6) {
                                        wu6 wu6Var = (wu6) entry.getValue();
                                        if (wu6Var.d()) {
                                            wu6Var.O = Boolean.valueOf(j0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof wg8) {
                                                    wg8 wg8Var = (wg8) childAt;
                                                    if (wg8Var.getPhotoEntry() == wu6Var) {
                                                        wg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                joa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.Y0();
                            }
                            b32Var.r1(true);
                            lva lvaVar = b32Var.m2;
                            eva evaVar2 = b32Var.h2;
                            xm5 xm5Var = b32Var.t2;
                            if (xm5Var != null) {
                                xm5Var.f(true);
                            }
                            xm5 xm5Var2 = new xm5(b32Var.getContext(), 1);
                            b32Var.t2 = xm5Var2;
                            if (!j0) {
                                i82 = 2131748550;
                            } else {
                                i82 = 2131748551;
                            }
                            xm5Var2.u(bm.V2(ki6.M0(i82, null)));
                            b32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((lvaVar.getWidth() / 2.0f) + (lvaVar.getX() + (evaVar2.getMenu().getTranslationX() + evaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            b32Var.t2.setTranslationY(((evaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - bm.M(54.0f));
                            xm5 xm5Var3 = b32Var.t2;
                            xm5Var3.r0 = new kz1(b32Var, xm5Var2, (byte) 3);
                            b32Var.d.addView(xm5Var3, l3f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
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
        izb.s(imageView4, i10, cybVar, mode2);
        zv9 c06 = gyb.c0(gyb.u0(i11, this.a), 1, bm.M(16.0f));
        ezb M9 = izb.M(i11);
        imageView4.setBackground(c06);
        izb.j(imageView4, c06, null, M9, cybVar);
        u12Var.addView(imageView4, l3f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ki6.M0(2131755003, null));
        v9f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                gw1 gw1Var;
                byte b2 = r3;
                cyb cybVar2 = cybVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, cybVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!b32Var.d3.V()) {
                            bm.w1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = iib.w(b32Var.N2, "webp");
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
                            cg4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        wu6 wu6Var = new wu6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(wu6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, wu6Var);
                        if (eVar2 instanceof gw1) {
                            gw1Var = (gw1) eVar2;
                        } else {
                            gw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, s12Var, gw1Var);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        y12 y12Var2 = b32Var.N1;
                        if (y12Var2 != null) {
                            oj7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), cybVar2);
                            b1Var.k1(y12Var2.getText());
                            b1Var.a2 = new cnc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            b22 b22Var2 = b32Var2.Y1;
                                            b22Var2.setText(charSequence);
                                            b22Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            y12 y12Var22 = b32Var2.N1;
                                            y12Var22.setText(charSequence);
                                            y12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = b32Var.a1;
                            if (b32Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new k12(b32Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        b22 b22Var2 = b32Var.Y1;
                        if (b22Var2 != null) {
                            oj7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), cybVar2);
                            b1Var2.k1(b22Var2.getText());
                            b1Var2.a2 = new cnc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    b32 b32Var2 = b32Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            b22 b22Var22 = b32Var2.Y1;
                                            b22Var22.setText(charSequence);
                                            b22Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            y12 y12Var22 = b32Var2.N1;
                                            y12Var22.setText(charSequence);
                                            y12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = b32Var.a1;
                            if (b32Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new k12(b32Var, (byte) 0));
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
        v12 v12Var3 = new v12(this, context, (byte) 2);
        this.Q1 = v12Var3;
        v12Var3.setFocusable(true);
        v12Var3.setFocusableInTouchMode(true);
        v12Var3.setVisibility(4);
        v12Var3.setScaleX(0.2f);
        v12Var3.setScaleY(0.2f);
        v12Var3.setAlpha(0.0f);
        v12Var3.setClipChildren(false);
        v12Var3.setClipToPadding(false);
        this.d.addView(v12Var3, l3f.e(110, 50, 85));
        d22 d22Var = new d22(this, cybVar, context);
        this.R1 = d22Var;
        d22Var.setImportantForAccessibility(2);
        v12Var3.addView(d22Var, l3f.e(-1, -1, 119));
        d22Var.setTranslationX(this.w);
        int M10 = bm.M(52.0f);
        int M11 = bm.M(38.0f);
        d22Var.L = M10;
        d22Var.M = M11;
        d22Var.P = bm.M(7.0f);
        d22Var.Q = bm.M(6.0f);
        d22Var.t0 = true;
        d22Var.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                w32 w32Var;
                int i82;
                byte b2 = r2;
                b32 b32Var = this.b;
                switch (b2) {
                    case 0:
                        long j = b32Var.f2;
                        if (j < 0 && (w32Var = (w32) b32Var.G1.get(-j)) != null) {
                            zw0 webViewContainer = w32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = b32Var.h1;
                        if (!z5) {
                            b32Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = b32Var.h1;
                        if (z6) {
                            b32Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        b32Var.H0();
                        return;
                    default:
                        if (b32Var.p1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof wu6) {
                                        wu6 wu6Var = (wu6) entry.getValue();
                                        if (wu6Var.d()) {
                                            wu6Var.O = Boolean.valueOf(j0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof wg8) {
                                                    wg8 wg8Var = (wg8) childAt;
                                                    if (wg8Var.getPhotoEntry() == wu6Var) {
                                                        wg8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                joa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.Y0();
                            }
                            b32Var.r1(true);
                            lva lvaVar = b32Var.m2;
                            eva evaVar2 = b32Var.h2;
                            xm5 xm5Var = b32Var.t2;
                            if (xm5Var != null) {
                                xm5Var.f(true);
                            }
                            xm5 xm5Var2 = new xm5(b32Var.getContext(), 1);
                            b32Var.t2 = xm5Var2;
                            if (!j0) {
                                i82 = 2131748550;
                            } else {
                                i82 = 2131748551;
                            }
                            xm5Var2.u(bm.V2(ki6.M0(i82, null)));
                            b32Var.t2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((lvaVar.getWidth() / 2.0f) + (lvaVar.getX() + (evaVar2.getMenu().getTranslationX() + evaVar2.getMenu().getX())))) - bm.M(14.0f)));
                            b32Var.t2.setTranslationY(((evaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - bm.M(54.0f));
                            xm5 xm5Var3 = b32Var.t2;
                            xm5Var3.r0 = new kz1(b32Var, xm5Var2, (byte) 3);
                            b32Var.d.addView(xm5Var3, l3f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        d22Var.setOnLongClickListener(new in1(this, context, cybVar, eVar, (byte) 1));
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        t12 t12Var2 = new t12(this, context, (byte) 1);
        t12Var2.setAlpha(0.0f);
        t12Var2.setScaleX(0.2f);
        t12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        w78 w78Var = new w78(context);
        this.T0 = w78Var;
        this.d.addView(w78Var, l3f.c(-1.0f, -1));
        xm0 xm0Var = new xm0(cybVar);
        xm0Var.e = new e12(this, (byte) 4);
        xm0Var.c = new e12(this, (byte) 5);
        xm0Var.d = new e12(this, (byte) 6);
        xm0Var.b = new e12(this, (byte) 7);
        float O = bm.O(3.3333333f);
        float O2 = bm.O(0.6666667f);
        xm0Var.n = O;
        xm0Var.r = O2;
        float O3 = bm.O(1.0f);
        float O4 = bm.O(0.6666667f);
        xm0Var.f = O3;
        xm0Var.h = O4;
        aVar.T(tm0Var5, xm0Var, false);
        evaVar.a0 = tm0Var5;
        evaVar.b0 = xm0Var;
        evaVar.B();
        evaVar.setMenuGlassColorProvider(u4e.l(cybVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(tm0Var5, xm0Var);
        if (p55Var5 != null && p55Var4 != null) {
            m55 m55Var = new m55(p55Var5, p55Var4);
            tm0 tm0Var6 = new tm0(m55Var, p55Var4, l55Var);
            tm0Var6.k = true;
            int M12 = bm.M(48.0f);
            tm0Var6.d = M12;
            tm0Var6.e = M12;
            tm0Var6.j = this.e;
            evaVar.B0 = tm0Var6;
            evaVar.C0 = m55Var;
        }
        zj9Var.h(1L, false);
        this.e.i(this.d);
        o45 o45Var2 = this.e;
        o45Var2.a = new e12(this, (byte) 8);
        if (d45Var != null) {
            o45Var2.p = new e12(this, (byte) 9);
            ir irVar2 = o45Var2.q;
            if (irVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i2 = -1;
                obj.b = -1;
                o45Var2.q = obj;
                irVar = obj;
            } else {
                i2 = -1;
                irVar = irVar2;
            }
            irVar.b = i2;
        }
    }

    public static void A(iz izVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = izVar.A.isEmpty();
            RectF rectF = izVar.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            izVar.B = Math.max(izVar.B, f2);
        }
    }

    public static boolean J(p22 p22Var) {
        if (p22Var != null && p22Var.getImeMode() == 0 && p22Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(p22 p22Var) {
        if (p22Var != null) {
            int i = izb.b;
            Object tag = p22Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            p22Var.setTag(2131296712, Integer.valueOf(i));
            try {
                izb.c0(p22Var, true);
                p22Var.i();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public static float j1(p22 p22Var) {
        if (p22Var != null && !p22Var.a0()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !wlc.D(user) && !wlc.v(user) && !wlc.z(user) && !wlc.C(user.id) && !wlc.B(user) && !wlc.u(user) && user.id != 489000 && !oj7.K2(user)) {
            return true;
        }
        return false;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        v22 v22Var = this.d3;
        if (v22Var != null && !this.A2) {
            boolean V = v22Var.V();
            this.A2 = true;
            sg7 sg7Var = new sg7(this, editTextBoldCursor, z, (byte) 11);
            if (V) {
                j = 200;
            } else {
                j = 0;
            }
            bm.g3(sg7Var, j);
        }
    }

    public final void B(p22 p22Var) {
        float j1 = j1(p22Var);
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
        ofFloat.addUpdateListener(new f12(this, (byte) 2));
        ofFloat.addListener(new bz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(f73.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int p0 = p0();
            gyb.A1(p0, drawable);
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
            p22[] p22VarArr = this.F1;
            if (i >= p22VarArr.length) {
                break;
            }
            p22 p22Var = p22VarArr[i];
            if (p22Var != null) {
                p22Var.x();
            }
            i++;
        }
        int i2 = this.N2;
        uv7.f(i2).n(this, uv7.V0);
        uv7.f(i2).n(this, uv7.b5);
        uv7.f(i2).n(this, uv7.k5);
        uv7.f(i2).n(this, uv7.H1);
        this.W0 = true;
        y12 y12Var = this.N1;
        if (y12Var != null) {
            y12Var.q();
        }
        b22 b22Var = this.Y1;
        if (b22Var != null) {
            b22Var.q();
        }
    }

    public final void D(iz izVar) {
        int i;
        eva evaVar = this.h2;
        if (evaVar != null) {
            evaVar.setTranslationY(izVar.D - izVar.f);
            View backButton = evaVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = izVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (izVar.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (izVar.l < 0.5f) {
                z = true;
            }
            evaVar.setForceSkipTouches(z);
            if (evaVar.getDoneButton() != null) {
                evaVar.a0(1.0f - izVar.l, m0() - bm.M(7.0f), bm.M(7.0f));
            }
        }
    }

    public final void D0() {
        if (!this.N && this.d != null && this.H1 != null) {
            M0();
        }
    }

    @Override
    public final void E(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            F(true);
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = wlc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = sy6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = ki6.a0("BotRemoveFromMenu", null, 2131752977, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = ki6.M0(2131752976, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = ki6.a0("BotRemoveInlineFromMenu", null, 2131752975, r);
        }
        deVar.U = bm.V2(a0);
        alertDialog$Builder.j(ki6.M0(2131747473, "OK"), new cf(this, tL_attachMenuBot, user, (byte) 20));
        ft8.z("Cancel", 2131752564, alertDialog$Builder, null);
    }

    public final void F(boolean z) {
        p22 p22Var;
        p22 p22Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        v72 v72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        eva evaVar = this.h2;
        if (evaVar != null) {
            dva dvaVar = evaVar.c;
            v52 v52Var = this.i2;
            if (v52Var != null && (p22Var = this.H1) != null) {
                p22 p22Var3 = this.I1;
                if (p22Var3 != null && v52Var.d == 0.0f) {
                    p22Var2 = p22Var3;
                } else {
                    p22Var2 = p22Var;
                }
                w22 headerSpec = p22Var2.getHeaderSpec();
                p22 p22Var4 = this.j4;
                boolean z5 = true;
                if (p22Var2 != p22Var4 && (p22Var4 == null || (v72Var = this.w1) == null || ((p22Var2 != (chatAttachAlertPhotoLayout = this.p1) || p22Var4 != v72Var) && (p22Var2 != v72Var || p22Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (v52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !p22Var2.b0())) {
                    W0(false, z);
                    if (this.g4 > 0.0f) {
                        return;
                    }
                }
                p22 p22Var5 = this.j4;
                if (p22Var5 != p22Var2) {
                    this.j4 = p22Var2;
                    if (p22Var5 != null) {
                        p22Var5.B(false);
                    }
                    p22Var2.B(true);
                }
                if (v52Var.d >= 0.5f) {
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
                    if (z && evaVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!evaVar.N()) {
                            evaVar.setTitle(charSequence);
                            evaVar.e0(b, dvaVar.h);
                        } else {
                            dvaVar.n = b;
                            dvaVar.f(charSequence, z6, 150L, f73.h);
                            dvaVar.a(0);
                        }
                        this.m4 = b;
                    } else {
                        evaVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.l4 || b != this.m4) {
                    this.l4 = runnable2;
                    this.m4 = b;
                    evaVar.e0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231246;
                }
                int i2 = this.n4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        evaVar.setBackButtonImageAnimated(i);
                    } else {
                        evaVar.setBackButtonImage(i);
                    }
                    this.n4 = i;
                }
                this.l2.Y(headerSpec.g, z);
                this.m2.Y(headerSpec.h, z);
                this.n2.Y(false, z);
                this.o2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (evaVar.getDoneButton() == null) {
                        evaVar.C(40, ki6.M0(2131751712, null), gva.b, fva.b);
                        evaVar.a0(1.0f - this.f3.l, m0() - bm.M(7.0f), bm.M(7.0f));
                    }
                    evaVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    hva hvaVar = evaVar.n;
                    if (hvaVar != null) {
                        evaVar.removeView(hvaVar);
                        evaVar.n = null;
                        evaVar.r();
                        evaVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !p22Var2.b0()) {
                    z5 = false;
                }
                W0(z5, z);
            }
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i < p22VarArr.length) {
                p22 p22Var = p22VarArr[i];
                if (p22Var != null) {
                    p22Var.N();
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
            x22 x22Var = this.o3;
            if (i == x22Var.a && round == x22Var.b) {
                return;
            }
            for (View view : g0) {
                v12 v12Var = this.B2;
                if (view == v12Var) {
                    i2 = x22Var.b;
                } else {
                    i2 = x22Var.a;
                }
                if (view == v12Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            x22Var.a = i;
            x22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i >= p22VarArr.length) {
                break;
            }
            p22 p22Var = p22VarArr[i];
            if (p22Var != null) {
                p22Var.P();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.V();
        }
        u22 u22Var = this.E2;
        if (u22Var != null) {
            u22Var.f();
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
        db7 db7Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (db7Var != null && db7Var.t5() && !bf2.z(i, 24, db7.B0(this.L2.k)) && (eVar instanceof gw1)) {
            gw1 gw1Var = (gw1) eVar;
            sd7 sd7Var = gw1Var.y5;
            if (sd7Var == null) {
                sd7Var = sd7.b(this.L2.k.suggested_post);
            }
            if (!g7b.R(i, sd7Var.a)) {
                gw1Var.vc(sd7Var);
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
            if (!oj7.s1(i).N3() && oj7.s1(i).n4.q1.f() > this.M0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.L2 == null && (eVar instanceof gw1)) {
            gw1 gw1Var2 = (gw1) eVar;
            if (gw1Var2.T7()) {
                ekd I = dk.I(getContext(), gw1Var2.a(), new e12(this, (byte) 13), this.a);
                if (I != null) {
                    vy0Var = (vy0) I.a;
                } else {
                    vy0Var = null;
                }
                this.n1 = vy0Var;
                return;
            }
        }
        p22 p22Var = this.H1;
        if (p22Var != this.p1 && p22Var != this.w1) {
            if (!p22Var.X(true, 0, 0, this.W1, w0())) {
                this.F4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.W1, w0());
    }

    public final void I() {
        p22 p22Var;
        u45 u45Var;
        x20 x20Var;
        int i;
        iz izVar = this.f3;
        eva evaVar = this.h2;
        if (evaVar != null) {
            evaVar.setRowHeight(izVar.C);
        }
        t12 t12Var = this.e1;
        if (t12Var != null && (u45Var = this.c1) != null) {
            int left = t12Var.getLeft();
            int top = t12Var.getTop();
            Rect rect = this.f1;
            rect.set(izVar.h, (int) Math.max(izVar.u, 0.0f), izVar.i, (int) Math.ceil(izVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            u45Var.setBounds(rect);
            u45Var.setAlpha((int) (izVar.F * 255.0f));
            rect.set(izVar.h, (int) Math.floor(izVar.G), izVar.i, izVar.e);
            rect.offset(i2, i3);
            u45 u45Var2 = this.d1;
            u45Var2.setBounds(rect);
            u45Var2.setAlpha((int) (izVar.H * 255.0f));
            t12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (x20Var = chatAttachAlertPhotoLayout.Q) != null && x20Var.getFastScroll() != null && x20Var.getFastScroll().i0 != (i = ((int) (izVar.E - izVar.f)) + chatAttachAlertPhotoLayout.V1)) {
                x20Var.getFastScroll().i0 = i;
                if (x20Var.e1 != null && x20Var.getMeasuredHeight() != 0) {
                    x20Var.q1();
                    x20Var.p1(x20Var.getTop());
                    x20Var.e1.invalidate();
                }
            }
        }
        D(izVar);
        u12 u12Var = this.X1;
        if (u12Var != null && u12Var.getVisibility() == 0) {
            u1();
        }
        if (izVar.m && this.I1 != null) {
            p22 p22Var2 = this.H1;
            float f = izVar.u - izVar.q;
            if (p22Var2.getTranslationY() != f) {
                p22Var2.setTranslationY(f);
                p22Var2.v();
            }
            p22 p22Var3 = this.I1;
            float f2 = izVar.u - izVar.k[1];
            if (p22Var3.getTranslationY() != f2) {
                p22Var3.setTranslationY(f2);
                p22Var3.v();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                p22Var = this.H1;
            } else {
                p22Var = this.I1;
            }
            if (p22Var != null) {
                p22Var.S(izVar);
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
                i62 i62Var = new i62(this, getContext(), this.a, (this.I0 || this.V2) ? false : false);
                this.u1 = i62Var;
                this.F1[5] = i62Var;
                g62 g62Var = this.v4;
                if (g62Var != null) {
                    i62Var.setDelegate(g62Var);
                } else if (eVar instanceof gw1) {
                    i62Var.setDelegate(new e12(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        cyb cybVar = this.a;
        if (!z2 && z) {
            r92 r92Var = new r92(3, this, cybVar, getContext());
            this.U0 = r92Var;
            d1(r92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            l32 l32Var = new l32(this, cybVar, getContext());
            this.r1 = l32Var;
            this.F1[3] = l32Var;
            l32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new e12(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            TLRPC.Chat chat = ((gw1) eVar).e;
            l32 l32Var2 = this.r1;
            if ((chat == null || bf2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            l32Var2.setMaxSelectedFiles(i);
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
            recyclerView.v0(this.K3);
        }
        this.J3 = null;
    }

    public final void K0() {
        boolean z;
        boolean z2 = this.U2;
        cyb cybVar = this.a;
        if (!z2) {
            r92 r92Var = new r92(5, this, cybVar, getContext());
            this.U0 = r92Var;
            d1(r92Var);
        }
        if (this.q1 == null) {
            o42 o42Var = new o42(this, cybVar, getContext());
            this.q1 = o42Var;
            this.F1[2] = o42Var;
            o42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new i22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            TLRPC.Chat chat = ((gw1) eVar).e;
            o42 o42Var2 = this.q1;
            if (chat != null && !bf2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            o42Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        if ((eVar instanceof gw1) && ((gw1) eVar).U4()) {
            return true;
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.O2;
        cyb cybVar = this.a;
        if (!z2 && z) {
            r92 r92Var = new r92(4, this, cybVar, getContext());
            this.U0 = r92Var;
            d1(r92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            if (this.O0) {
                i = 2;
            } else {
                i = 0;
            }
            h52 h52Var = new h52(i, this, cybVar, getContext());
            this.v1 = h52Var;
            this.F1[4] = h52Var;
            h52Var.setDelegate(new j22(this));
        }
        int i2 = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof gw1) {
                TLRPC.Chat chat = ((gw1) eVar).e;
                h52 h52Var2 = this.v1;
                if ((chat == null || bf2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i2 = -1;
                }
                h52Var2.setMaxSelectedFiles(i2);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                h52 h52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                h52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        h52 h52Var4 = this.v1;
        h52Var4.r0 = this.O0;
        if (z) {
            d1(h52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            return ChatActivityEnterView.O(this.N2, ((gw1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                this.H1.getKeyboardList().C0(currentItemTop - o0, 250, f73.h);
            }
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            p22 p22Var = this.I1;
            if (p22Var == null) {
                p22Var = this.H1;
            }
            if ((p22Var instanceof w32) && (customActionBarColorKey = ((w32) p22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = gyb.u0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        l55 l55Var = this.J4;
        if (l55Var.b != i) {
            l55Var.a(i);
            o1();
            t12 t12Var = this.e1;
            if (t12Var != null) {
                t12Var.invalidate();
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
        w12 w12Var = this.C2;
        if (w12Var == null) {
            return;
        }
        int childCount = w12Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            w12Var.getChildAt(i9);
        }
        boolean z2 = this.h3;
        if (z2) {
            i = gyb.Qg;
        } else {
            i = gyb.d5;
        }
        ny0 ny0Var = this.v2;
        cyb cybVar = this.a;
        izb.X(ny0Var, i, cybVar);
        if (z2) {
            i2 = gyb.Qg;
        } else {
            i2 = gyb.d5;
        }
        int u0 = gyb.u0(i2, cybVar);
        if (this.X3 && u0 == this.W3) {
            z = false;
        } else {
            z = true;
        }
        this.X3 = true;
        this.W3 = u0;
        t7 t7Var = this.q2;
        if (z) {
            t7Var.setIconColor(u0);
        }
        Drawable background = t7Var.getBackground();
        if (z2) {
            i3 = gyb.Rg;
        } else {
            i3 = gyb.C5;
        }
        gyb.A1(gyb.u0(i3, cybVar), background);
        int i10 = gyb.y8;
        t7Var.O(gyb.u0(i10, cybVar), false);
        t7Var.O(gyb.u0(i10, cybVar), true);
        t7Var.I(gyb.u0(gyb.A8, cybVar));
        t7 t7Var2 = this.s2;
        if (t7Var2 != null && z) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.u2;
        if (t7Var3 != null) {
            if (z) {
                t7Var3.setIconColor(u0);
            }
            Drawable background2 = t7Var3.getBackground();
            if (z2) {
                i7 = gyb.Rg;
            } else {
                i7 = gyb.C5;
            }
            gyb.A1(gyb.u0(i7, cybVar), background2);
        }
        y12 y12Var = this.N1;
        cyb cybVar2 = y12Var.M;
        fx3 fx3Var = y12Var.a;
        int i11 = y12Var.L;
        if (i11 == 0) {
            fx3Var.setHintTextColor(gyb.u0(gyb.B6, cybVar2));
            int i12 = gyb.A6;
            fx3Var.setCursorColor(gyb.u0(i12, cybVar2));
            fx3Var.setTextColor(gyb.u0(i12, cybVar2));
        } else if (i11 != 2 && i11 != 3) {
            fx3Var.setHintTextColor(gyb.u0(gyb.n5, cybVar2));
            fx3Var.setTextColor(gyb.u0(gyb.d5, cybVar2));
        } else {
            fx3Var.setHintTextColor(-1929379841);
            fx3Var.setTextColor(-1);
            fx3Var.setCursorColor(-1);
            fx3Var.setHandlesColor(-1);
            fx3Var.setHighlightColor(822083583);
            fx3Var.E = -1;
        }
        y12Var.c.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.Ie, cybVar2), PorterDuff.Mode.MULTIPLY));
        gx3 gx3Var = y12Var.d;
        if (gx3Var != null) {
            gx3Var.updateColors();
        }
        izb.l(w12Var, 21, gyb.u5, cybVar);
        if (z2) {
            i4 = gyb.Qg;
        } else {
            i4 = gyb.d5;
        }
        a aVar = this.g2;
        izb.l(aVar, 1, i4, cybVar);
        if (z2) {
            i5 = gyb.Rg;
        } else {
            i5 = gyb.C5;
        }
        izb.l(aVar, 3, i5, cybVar);
        if (z2) {
            i6 = gyb.Qg;
        } else {
            i6 = gyb.d5;
        }
        izb.l(aVar, 5, i6, cybVar);
        v1();
        int p0 = p0();
        gyb.A1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i8 < p22VarArr.length) {
                p22 p22Var = p22VarArr[i8];
                if (p22Var != null) {
                    p22Var.i();
                }
                i8++;
            } else {
                H();
                return;
            }
        }
    }

    public final void P(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.P(boolean):void");
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        k22 k22Var = this.d;
        if (k22Var != null) {
            k22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof pza) {
                ((pza) obj).d();
            }
        }
        K();
        p22 p22Var = this.j4;
        this.j4 = null;
        if (p22Var != null) {
            p22Var.B(false);
        }
        S();
        eva evaVar = this.h2;
        if (evaVar != null) {
            evaVar.w(false);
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
            w32 w32Var = (w32) longSparseArray.valueAt(i);
            if (w32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(w32Var)) {
                    arrayList.add(w32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i2 >= p22VarArr.length) {
                break;
            }
            p22 p22Var2 = p22VarArr[i2];
            if (p22Var2 != null) {
                p22Var2.x();
                this.d.removeView(p22VarArr[i2]);
                p22VarArr[i2] = null;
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
                WeakHashMap weakHashMap = vrc.a;
                lrc.c(fragmentView);
            }
        }
    }

    public final void Q() {
        float f;
        float f2 = this.v0.e;
        float f3 = this.w0.e;
        float a = kwe.a(this.x0.e);
        if (this.V2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        wt4.d(this.O1, n4c.B(f2, f3, a, f));
    }

    public final void Q0() {
        k22 k22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            G(0);
        }
        x22 x22Var = this.o3;
        x22Var.a = 0;
        x22Var.b = 0;
        x22Var.c = 0;
        x22Var.d = 0;
        x22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        p22 p22Var = this.u3;
        if (p22Var != null) {
            this.u3 = null;
            p22Var.I();
        }
        this.v3 = false;
        p22 p22Var2 = this.H1;
        if (p22Var2 != null) {
            p22Var2.G();
        }
        p22 p22Var3 = this.I1;
        if (p22Var3 != null && p22Var3 != this.H1) {
            p22Var3.G();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (k22Var = this.d) != null) {
            k22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        y12 y12Var = this.N1;
        if (y12Var != null && this.G4 != null) {
            l1();
        }
        if (y12Var != null) {
            y12Var.s(false);
            y12Var.e();
        }
        b22 b22Var = this.Y1;
        if (b22Var != null) {
            b22Var.s(false);
            b22Var.e();
        }
    }

    public final void R() {
        d22 d22Var = this.R1;
        v12 v12Var = this.Q1;
        u12 u12Var = this.X1;
        if (u12Var != null && u12Var.getVisibility() == 0 && u12Var.getAlpha() != 0.0f) {
            float f = this.s0.e;
            float abs = Math.abs(bm.U1(-1.0f, 1.0f, f));
            d22Var.setAlpha(abs * abs * abs * abs);
            v12Var.setTranslationY(bm.U1(0.0f, ((u12Var.getTranslationY() + u12Var.getTop()) - v12Var.getTop()) + bm.M(8.0f), f73.j.getInterpolation(f)));
            return;
        }
        v12Var.setTranslationY(0.0f);
        d22Var.setAlpha(1.0f);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            gw1 gw1Var = (gw1) eVar;
            TLRPC.Chat chat = gw1Var.e;
            if (gw1Var.h() != null || ((bf2.T(chat) && chat.megagroup) || !bf2.T(chat))) {
                SharedPreferences.Editor edit = oj7.s1(this.N2).Z3.edit();
                edit.putBoolean("silent_" + gw1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.C1(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        p22 p22Var = this.H1;
        if (p22Var != null) {
            i3 = p22Var.getSelectedItemsCount();
        }
        return dk.Y(this.N2, k0, f0() + i3, new cnc() {
            @Override
            public final void a(Object obj) {
                b32 b32Var = b32.this;
                b32Var.M2 = true;
                b32Var.d3.C1(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        eva evaVar = this.h2;
        if (evaVar != null && evaVar.N) {
            evaVar.x(true);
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
        u12 u12Var;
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
        x12 x12Var;
        if (this.d != null && this.H1 != null && !this.c4) {
            iz izVar = this.f3;
            izVar.K = 0;
            RectF rectF = izVar.A;
            RectF rectF2 = izVar.y;
            int[] iArr = izVar.b;
            float[] fArr = izVar.k;
            izVar.C = N0();
            ez ezVar = this.b;
            izVar.a(ezVar.getWidth());
            izVar.c = ezVar.getHeight();
            izVar.d = this.d.getWidth();
            izVar.e = this.d.getHeight();
            boolean z4 = this.l1;
            if (z4) {
                i = 0;
            } else {
                i = this.T.c;
            }
            izVar.f = i;
            izVar.g = this.T.e;
            int i3 = this.w;
            izVar.h = i3;
            izVar.i = this.d.getWidth() - i3;
            izVar.j = q0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (izVar.f + iArr[i4]) - izVar.j;
            }
            p22 p22Var = this.I1;
            if (p22Var != null && ((this.H1 instanceof v72) || (p22Var instanceof v72))) {
                z = true;
            } else {
                z = false;
            }
            izVar.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.i1;
            } else {
                f = 0.0f;
            }
            izVar.s = f;
            v52 v52Var = this.i2;
            if (v52Var != null) {
                f2 = v52Var.d;
            } else {
                f2 = 0.0f;
            }
            izVar.l = f2;
            izVar.a(this.g4);
            if (izVar.m) {
                float f13 = izVar.p;
                f3 = (bm.M(78.0f) * izVar.o) + jo4.z(fArr[1], f13, izVar.n, f13);
            } else if (izVar.r) {
                float f14 = fArr[0];
                f3 = jo4.z(fArr[1], f14, izVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = izVar.l;
            izVar.u = jo4.z(0.0f, max, f15, max) - izVar.t;
            izVar.v = 1.0f - f15;
            int i5 = this.f4;
            izVar.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            izVar.x = z2;
            int M2 = bm.M(7.0f);
            rectF2.setEmpty();
            izVar.z = 0.0f;
            u12 u12Var2 = this.X1;
            if (u12Var2 != null && u12Var2.getVisibility() == 0 && u12Var2.getAlpha() > 0.0f) {
                float s0 = s0(izVar) + u12Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(u12Var2.getX() + f16, s0 + f16, (u12Var2.getX() + u12Var2.getWidth()) - f16, (s0 + u12Var2.getHeight()) - f16);
                izVar.z = u12Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            izVar.B = 0.0f;
            v12 v12Var = this.B2;
            if (v12Var != null) {
                u12Var = u12Var2;
                A(izVar, v12Var, v12Var.getY(), M2, M2, v12Var.getAlpha());
            } else {
                u12Var = u12Var2;
            }
            v12 v12Var2 = this.M1;
            if (v12Var2 != null && (x12Var = this.L1) != null && x12Var.getAlpha() > 0.0f) {
                A(izVar, v12Var2, v12Var2.getY(), M2 + x12Var.getTop() + ((int) this.Z2), 0, v12Var2.getAlpha() * x12Var.getAlpha());
            }
            v12 v12Var3 = this.Q1;
            if (v12Var3 != null) {
                if (u12Var != null && u12Var.getVisibility() == 0 && u12Var.getAlpha() != 0.0f) {
                    f11 = this.s0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    A(izVar, v12Var3, v12Var3.getTop(), 0, 0, (f4 - f11) * v12Var3.getAlpha());
                }
            }
            jo joVar = this.I2;
            if (joVar != null) {
                int i6 = i2;
                A(izVar, joVar, joVar.getY(), i6 == 1 ? 1 : 0, i2, joVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            izVar.a((int) this.a0);
            izVar.D = Math.max(izVar.f, izVar.u - bm.M(f4));
            p22 p22Var2 = this.I1;
            if (p22Var2 == null || v52Var == null || v52Var.d != 0.0f) {
                p22Var2 = this.H1;
            }
            if (this.H1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            p22 p22Var3 = this.I1;
            if (p22Var3 != null) {
                if (izVar.m) {
                    f9 = izVar.n;
                } else if (izVar.r) {
                    f9 = izVar.s;
                } else {
                    f9 = f4;
                }
                if (p22Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = jo4.z(f10, f5, f9, f5);
            }
            float M3 = bm.M(6.0f) + N0() + izVar.f;
            if (!rectF2.isEmpty()) {
                M3 = jo4.z(rectF2.bottom + bm.M(5.33f), M3, izVar.z, M3);
            }
            izVar.E = M3;
            if (!p22Var2.l() && v52Var != null && v52Var.h && v52Var.g) {
                f6 = v52Var.d;
            } else {
                f6 = 0.0f;
            }
            izVar.F = f6;
            if (rectF.isEmpty()) {
                M = izVar.e;
            } else {
                M = rectF.top - bm.M(9.0f);
            }
            izVar.G = M;
            izVar.H = izVar.B * f5;
            p22 p22Var4 = this.H1;
            p22 p22Var5 = this.I1;
            izVar.a(iArr[r5]);
            izVar.a(iArr[r17]);
            izVar.a(izVar.c);
            izVar.a(izVar.d);
            izVar.a(izVar.e);
            izVar.a(izVar.f);
            izVar.a(izVar.g);
            izVar.a(izVar.h);
            izVar.a(izVar.i);
            izVar.a(izVar.j);
            izVar.a(fArr[r5]);
            izVar.a(fArr[r17]);
            izVar.a(izVar.l);
            if (izVar.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            izVar.a(f7);
            izVar.a(izVar.n);
            izVar.a(izVar.o);
            izVar.a(izVar.p);
            izVar.a(izVar.q);
            if (izVar.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            izVar.a(f8);
            izVar.a(izVar.s);
            izVar.a(izVar.t);
            izVar.a(izVar.u);
            izVar.a(izVar.v);
            izVar.a(izVar.w >>> 16);
            izVar.a(izVar.w & 65535);
            if (izVar.x) {
                f12 = f4;
            }
            izVar.a(f12);
            izVar.a(rectF2.left);
            izVar.a(rectF2.top);
            izVar.a(rectF2.right);
            izVar.a(rectF2.bottom);
            izVar.a(izVar.z);
            izVar.a(rectF.left);
            izVar.a(rectF.top);
            izVar.a(rectF.right);
            izVar.a(rectF.bottom);
            izVar.a(izVar.B);
            izVar.a(izVar.C);
            izVar.a(izVar.D);
            izVar.a(izVar.E);
            izVar.a(izVar.F);
            izVar.a(izVar.G);
            izVar.a(izVar.H);
            if (p22Var4 == izVar.M && p22Var5 == izVar.N && izVar.K == izVar.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= izVar.K) {
                        break;
                    } else if (Float.compare(izVar.I[i7], izVar.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = izVar.J;
            izVar.J = izVar.I;
            izVar.I = fArr2;
            izVar.L = izVar.K;
            izVar.M = p22Var4;
            izVar.N = p22Var5;
            if (z3) {
                izVar.a++;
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
        mx3 j0 = j0();
        this.h1 = z;
        mx3 j02 = j0();
        int i2 = 0;
        if (this.M1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        p22 p22Var = this.H1;
        if (p22Var != this.p1 && p22Var != this.w1) {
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
        u12 u12Var = this.X1;
        float f3 = 1.0f;
        x12 x12Var = this.L1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            u12Var.setVisibility(i3);
            ViewPropertyAnimator animate = u12Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).setUpdateListener(new f12(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final b32 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    b32 b32Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                b32Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                b32Var.X1.setVisibility(8);
                            }
                            b32Var.w1();
                            return;
                    }
                }
            }).start();
            x12Var.setVisibility(0);
            ViewPropertyAnimator animate2 = x12Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = x12Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(f73Var).setUpdateListener(new f12(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final b32 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    b32 b32Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                b32Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                b32Var.X1.setVisibility(8);
                            }
                            b32Var.w1();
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
            u12Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            u12Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            x12Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = x12Var.getMeasuredHeight();
            }
            x12Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            x12Var.setVisibility(i2);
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
        bm.f3(new es0(this, (byte) 1));
    }

    public final void U() {
        zc1 zc1Var = new zc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = zc1Var;
        zc1Var.p(new pv2(this));
        k22 k22Var = this.d;
        k22Var.addView(this.G4, k22Var.indexOfChild(this.M1), l3f.e(-1, -1, 83));
        zc1 zc1Var2 = this.G4;
        zc1Var2.getAdapter().c = false;
        zc1Var2.getAdapter().d = false;
        zc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        boolean z = true;
        if (eVar instanceof gw1) {
            zc1Var2.getAdapter().n0 = false;
            gw1 gw1Var = (gw1) eVar;
            z77 adapter = zc1Var2.getAdapter();
            gw1Var.h();
            TLRPC.Chat chat = gw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            zc1Var2.getAdapter().V(gw1Var.s8);
            z77 adapter2 = zc1Var2.getAdapter();
            if (gw1Var.e == null) {
                z = false;
            }
            adapter2.f0 = z;
        } else {
            zc1Var2.getAdapter().n0 = true;
            zc1Var2.getAdapter().V(null);
            zc1Var2.getAdapter().f0 = false;
        }
        zc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, db7 db7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (db7Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.q0();
        }
        if (this.L2 == db7Var && this.K2 == i) {
            return;
        }
        this.L2 = db7Var;
        if (db7Var != null && db7Var.B2()) {
            if (this.L2.K3()) {
                i = 2;
            } else if (this.L2.W2()) {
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
            w32 w32Var = (w32) arrayList.get(size);
            if ((w32Var != this.H1 || this.N) && w32Var != this.I1) {
                arrayList.remove(size);
                w32Var.x();
                ViewParent parent = w32Var.getParent();
                k22 k22Var = this.d;
                if (parent == k22Var) {
                    k22Var.removeView(w32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        u52 u52Var = this.C1;
        if (u52Var != null) {
            u52Var.setSendTransitionProgress(f);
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
        k22 k22Var;
        float f;
        on0 on0Var = this.h4;
        if (on0Var.f == z) {
            rb4 rb4Var = on0Var.h;
            if (rb4Var != null && rb4Var.h) {
                return;
            }
            float f2 = on0Var.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f2 == f) {
                return;
            }
        }
        if (z2 && (k22Var = this.d) != null && k22Var.isAttachedToWindow()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.i4 = !z3;
        try {
            on0Var.a(z, z3);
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
        v82 v82Var = this.s1;
        if (v82Var != null) {
            de deVar2 = v82Var.x1;
            if (deVar2 != null) {
                v82Var.x1 = null;
                deVar2.dismiss();
            }
            o51 o51Var = v82Var.w1;
            if (o51Var != null && o51Var.isShowing()) {
                o51Var.X();
                o51Var.C0();
            }
        }
        v82 v82Var2 = this.t1;
        if (v82Var2 != null) {
            de deVar3 = v82Var2.x1;
            if (deVar3 != null) {
                v82Var2.x1 = null;
                deVar3.dismiss();
            }
            o51 o51Var2 = v82Var2.w1;
            if (o51Var2 != null && o51Var2.isShowing()) {
                o51Var2.X();
                o51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().A(false, true);
        }
        wy1 wy1Var = this.m1;
        if (wy1Var != null) {
            this.m1 = null;
            wy1Var.f(false);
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
            chatAttachAlertPhotoLayout.r0(false);
        }
        y12 y12Var = this.N1;
        if (y12Var != null) {
            bm.w1(y12Var.getEditText());
        }
        b22 b22Var = this.Y1;
        if (b22Var != null) {
            bm.w1(b22Var.getEditText());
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
            chatAttachAlertPhotoLayout.B0(true);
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
            k22 k22Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (k22Var != null) {
                i2 = k22Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(k22Var, property, bm.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, to.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(f73.g);
            this.y.addListener(new bz(this, (byte) 0));
            uv7.e().k(uv7.l1, 512);
            this.y.start();
        }
        this.H1.z(i);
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
            b32 b32Var = chatAttachAlertPhotoLayout.d;
            if (b32Var.Z1 == 0 || b32Var.G0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.H1 = z;
        }
    }

    public final void Z(p22 p22Var) {
        v72 v72Var = this.w1;
        if (p22Var == v72Var) {
            v72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = v72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v72Var.d0 = null;
            }
            v72Var.O.setAlpha(0.0f);
            v72Var.V = null;
            u72 u72Var = v72Var.M;
            ArrayList arrayList = u72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((t72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    s72 s72Var = (s72) arrayList2.get(i2);
                    eza ezaVar = s72Var.s;
                    if (ezaVar != null) {
                        ezaVar.b(s72Var.O.z);
                        s72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            u72Var.c.clear();
            u72Var.h = new ArrayList();
            u72Var.d = new HashMap();
            u72Var.requestLayout();
            v72Var.g0();
        }
        p22Var.setVisibility(8);
        if (p22Var != this.p1) {
            ViewParent parent = p22Var.getParent();
            k22 k22Var = this.d;
            if (parent == k22Var) {
                k22Var.removeView(p22Var);
            }
        }
        p22Var.C();
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.H1.L();
        if (this.h2 != null) {
            n0();
        }
        bm.j2(ki6.M0(2131754917, "AccDescrAttachButton"));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = ki6.M0(2131752081, null);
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
        if ((eVar instanceof gw1) && bf2.V(((gw1) eVar).e)) {
            new m41(this.y2, this.a).f(oj7.s1(this.N2).n4.q1.f(), new kz1(this, eVar, (byte) 4)).j();
        }
    }

    @Override
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            pza pzaVar = this.R3;
            if (pzaVar != null) {
                pzaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(w22 w22Var, boolean z) {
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
            w22Var.c = ki6.M0(2131753943, null);
            w22Var.d = new es0(this, (byte) 2);
            w22Var.e = (byte) 3;
        } else if (this.x2 || z2) {
            ny0 ny0Var = this.v2;
            if (ny0Var != null) {
                charSequence = ny0Var.getText();
            }
            w22Var.c = charSequence;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z2) {
                w22Var.d = new es0(this, (byte) 3);
                w22Var.e = (byte) 2;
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
        w22Var.g = z4;
        if (z3 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.A0()) {
                z5 = true;
                w22Var.h = z5;
                if (z3 || !this.H0 || this.w2 == null) {
                    z6 = false;
                }
                w22Var.i = z6;
            }
        }
        z5 = false;
        w22Var.h = z5;
        if (z3) {
        }
        z6 = false;
        w22Var.i = z6;
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        y12 y12Var;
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
        p22 p22Var;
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
        v12 v12Var = this.M1;
        if (v12Var.getTag() != null) {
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
        v12Var.setTag(num);
        y12 y12Var2 = this.N1;
        if (y12Var2.getEditText().isFocused()) {
            j(y12Var2.getEditText());
        }
        y12Var2.m(true);
        this.Y1.m(true);
        v52 v52Var = this.i2;
        v12 v12Var2 = this.B2;
        v12 v12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                v12Var.setVisibility(0);
            }
            v12Var3.setVisibility(0);
        } else if (this.b2 && !v52Var.f) {
            v12Var2.setVisibility(0);
        }
        p22 p22Var2 = this.H1;
        if ((p22Var2 == this.p1 || p22Var2 == this.w1) && this.h1) {
            z4 = true;
        } else {
            z4 = false;
        }
        u12 u12Var = this.X1;
        x12 x12Var = this.L1;
        d22 d22Var = this.R1;
        float f20 = 1.0f;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z4) {
                u12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v12Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(x12Var, property, f12));
            if (z && !z4) {
                x12Var.setVisibility(0);
                y12Var = y12Var2;
                arrayList.add(ObjectAnimator.ofFloat(x12Var, View.TRANSLATION_Y, 0.0f));
            } else {
                y12Var = y12Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(u12Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v12Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v12Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v12Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(d22Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(d22Var, property3, f18));
            if (v52Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = bm.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(v12Var, property4, M2));
            } else if (this.b2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = bm.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(v12Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(v12Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f12(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z4, (byte) 3));
            this.V1.start();
            i = 0;
        } else {
            y12Var = y12Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            v12Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            x12Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                x12Var.setVisibility(0);
                f3 = 0.0f;
                x12Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            v12Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            v12Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            v12Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            u12Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            u12Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            d22Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            d22Var.setScaleY(f9);
            if (v52Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = bm.M(48.0f);
                }
                v12Var.setTranslationY(M);
            } else if (this.b2 && ((p22Var = this.H1) == null || p22Var.Y())) {
                if (z) {
                    f10 = bm.M(84.0f);
                } else {
                    f10 = f3;
                }
                v12Var2.setTranslationY(f10);
            }
            if (!z) {
                v12Var.setVisibility(4);
                v12Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        d22Var.g(i, z2);
        if (this.L2 != null) {
            M1 = 0;
        } else {
            M1 = oj7.s1(this.N2).M1(k0());
        }
        d22Var.i(f0() + this.H1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y12Var.getLayoutParams();
        int max = Math.max(bm.M(48.0f), d22Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            y12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        v22 v22Var = this.d3;
        if (v22Var != null && !this.B4) {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            v22Var.A(p1Var);
            return;
        }
        this.C4 = null;
        P0();
    }

    public final void d0() {
        p22 p22Var;
        if (this.E == 1) {
            iz izVar = this.f3;
            float f = izVar.t;
            pza pzaVar = this.R3;
            if (pzaVar != null) {
                this.R3 = null;
                pzaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            h22 h22Var = this.Q3;
            h22Var.getClass();
            h22Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            ip1 ip1Var = this.T3;
            this.T3 = null;
            if (ip1Var != null) {
                ip1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (p22Var = this.H1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new fl(this, p22Var, (byte) 7));
                ofFloat.addListener(new v5(this, p22Var, (byte) 15));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(f73.f);
                this.U3 = ofFloat;
                ofFloat.start();
                return;
            }
            izVar.t = 0.0f;
            p22 p22Var2 = this.H1;
            if (p22Var2 != null) {
                p22Var2.setTranslationY(0.0f);
            }
        }
    }

    public final void d1(p22 p22Var) {
        long j = this.f2;
        r92 r92Var = this.U0;
        if (p22Var == r92Var) {
            j = r92Var.L;
        } else if (p22Var == this.p1) {
            j = 1;
        } else if (p22Var == this.r1) {
            j = 3;
        } else if (p22Var == this.v1) {
            j = 4;
        } else if (p22Var == this.q1) {
            j = 5;
        } else if (p22Var == this.u1) {
            j = 6;
        } else if (p22Var == this.s1) {
            j = 9;
        } else if (p22Var == this.x1) {
            j = 10;
        } else if (p22Var == this.y1) {
            j = 11;
        } else if (p22Var == this.t1) {
            j = 12;
        } else if (p22Var == this.z1) {
            j = 14;
        } else if (p22Var == this.A1) {
            j = 13;
        } else if (p22Var == this.B1) {
            j = 16;
        } else if (p22Var == this.C1) {
            j = 17;
        }
        e1(p22Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != uv7.V0 && i != uv7.b5 && i != uv7.H1) {
            if (i == uv7.k5) {
                this.L0 = oj7.s1(ilc.t0).H0();
                return;
            }
            return;
        }
        u22 u22Var = this.E2;
        if (u22Var != null) {
            u22Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        b22 b22Var;
        y12 y12Var;
        if (!this.H1.y() && !this.N) {
            p22 p22Var = this.H1;
            u52 u52Var = this.C1;
            if (p22Var == u52Var && u52Var != null && !u52Var.W && u52Var.a1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.D1 = z;
            if (!z && (y12Var = this.N1) != null) {
                j(y12Var.getEditText());
            }
            if (!this.D1 && (b22Var = this.Y1) != null) {
                j(b22Var.getEditText());
            }
            e eVar = this.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            boolean z2 = this.F4;
            cyb cybVar = this.a;
            if (!z2 && eVar != null && this.H1.getSelectedItemsCount() > 0 && !this.G0) {
                if (!this.D4) {
                    this.D4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, eVar.getParentActivity());
                    String M0 = ki6.M0(2131751358, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ki6.M0(2131751359, null);
                    alertDialog$Builder.j(ki6.M0(2131751365, null), new e12(this, (byte) 0));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), new e12(this, (byte) 3));
                    deVar.setOnCancelListener(new lt0(this, (byte) 3));
                    deVar.O = new o1(this, (byte) 14);
                    this.E4 = deVar;
                    deVar.show();
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        izb.X(textView, gyb.k7, cybVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                p22[] p22VarArr = this.F1;
                if (i >= p22VarArr.length) {
                    break;
                }
                p22 p22Var2 = p22VarArr[i];
                if (p22Var2 != null && this.H1 != p22Var2) {
                    p22Var2.y();
                }
                i++;
            }
            bm.r3(this, hp2.o(gyb.u0(gyb.U6, cybVar), 0), true, new e12(this, (byte) 14));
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
                    bm.f3(new kz1(this, editTextBoldCursor, (byte) 5));
                }
            } else if (i > 0) {
                bm.g3(new wt1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.A2 = false;
            }
        }
    }

    public final void e1(p22 p22Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        i72 i72Var;
        i72 i72Var2;
        w32 w32Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        b32 b32Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (b32Var.z2 == null && b32Var.I1 == null && b32Var.V1 == null) {
            p22 p22Var2 = b32Var.H1;
            if (p22Var2 == p22Var) {
                p22Var2.W();
                return;
            }
            v82 v82Var = b32Var.t1;
            e eVar = b32Var.k1;
            if (p22Var == v82Var && !ilc.h(b32Var.N2).p()) {
                new ut8(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            b32Var.w0.a(z2, z);
            b32Var.y0.h(Long.valueOf(j), z);
            b32Var.H2 = false;
            b32Var.F2 = false;
            b32Var.J2 = 0.0f;
            b32Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = b32Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            v12 v12Var = b32Var.B2;
            v12Var.setAlpha(1.0f);
            v12Var.setTranslationY(b32Var.J2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = b32Var.G1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((w32) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            b32Var.f2 = j;
            w12 w12Var = b32Var.C2;
            int childCount = w12Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = w12Var.getChildAt(i6);
                float f2 = f;
                if (childAt instanceof r22) {
                    ((r22) childAt).b(true);
                } else if (childAt instanceof q22) {
                    ((q22) childAt).a(true);
                }
                i6++;
                f = f2;
            }
            float f3 = f;
            b32Var.I1 = p22Var;
            eva evaVar = b32Var.h2;
            if (evaVar != null) {
                evaVar.w(false);
            }
            v52 v52Var = b32Var.i2;
            if (v52Var.d == f3) {
                b32Var.p1(b32Var.I1);
            }
            if (b32Var.I1.r() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (v52Var.g != z3) {
                v52Var.g = z3;
                v52Var.a();
            }
            b32Var.S();
            b32Var.H1.D();
            p22 p22Var3 = b32Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
            if (p22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            b32Var.I1.U(b32Var.H1);
            b32Var.I1.setVisibility(0);
            b32Var.B(b32Var.I1);
            b32Var.K();
            if (p22Var.getParent() != null) {
                b32Var.d.removeView(b32Var.I1);
            }
            int indexOfChild = b32Var.d.indexOfChild(b32Var.H1);
            if (b32Var.I1.getParent() != b32Var.d) {
                O0(b32Var.I1);
                k22 k22Var = b32Var.d;
                p22 p22Var4 = b32Var.I1;
                if (p22Var4 != b32Var.u1) {
                    indexOfChild++;
                }
                k22Var.addView(p22Var4, indexOfChild, l3f.c(-1.0f, -1));
            }
            es0 es0Var = new es0(b32Var, (byte) 7);
            p22 p22Var5 = b32Var.H1;
            boolean z4 = p22Var5 instanceof v72;
            h22 h22Var = b32Var.j1;
            if (!z4 && !(b32Var.I1 instanceof v72)) {
                if (z) {
                    AnimatorSet animatorSet = b32Var.p2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        b32Var.p2 = null;
                    }
                    b32Var.S0 = false;
                    if (v52Var.f) {
                        v52Var.f = false;
                        b32Var.u0.a(false, true);
                        if (b32Var.b2 && b32Var.M1.getTag() == null) {
                            v12Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            bm.o3(b32Var, eVar.isLightStatusBar());
                        }
                    }
                    b32Var.T();
                    iz izVar = b32Var.f3;
                    izVar.p = Math.max(izVar.k[0], f3);
                    izVar.q = izVar.u;
                    izVar.n = f3;
                    izVar.o = f3;
                    izVar.m = true;
                    b32Var.I1.setAlpha(f3);
                    p22 p22Var6 = b32Var.H1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(b32Var.H1, h22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(v52Var, v52.i, v52Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(f73.f);
                    b32Var = this;
                    animatorSet2.addListener(new g22(b32Var, izVar, es0Var, p22Var6, (byte) 0));
                    b32Var.z2 = animatorSet2;
                    p22 p22Var7 = b32Var.H1;
                    h22Var.getClass();
                    h22Var.a(p22Var7, valueOf);
                    animatorSet2.start();
                } else {
                    p22Var5.setAlpha(f3);
                    es0Var.run();
                    b32Var.u1();
                    b32Var.d.invalidate();
                }
            } else {
                int max = Math.max(b32Var.I1.getWidth(), b32Var.H1.getWidth());
                p22 p22Var8 = b32Var.I1;
                if (p22Var8 instanceof v72) {
                    p22Var8.setTranslationX(max);
                    p22 p22Var9 = b32Var.H1;
                    if ((p22Var9 instanceof ChatAttachAlertPhotoLayout) && (i72Var2 = ((ChatAttachAlertPhotoLayout) p22Var9).e0) != null) {
                        i72Var2.setVisibility(4);
                    }
                } else {
                    b32Var.H1.setTranslationX(-max);
                    p22 p22Var10 = b32Var.I1;
                    if (p22Var10 == chatAttachAlertPhotoLayout && (i72Var = ((ChatAttachAlertPhotoLayout) p22Var10).e0) != null) {
                        i72Var.setVisibility(0);
                    }
                }
                b32Var.I1.setAlpha(1.0f);
                b32Var.H1.setAlpha(1.0f);
                p22 p22Var11 = b32Var.H1;
                if (z) {
                    h22Var.getClass();
                    h22Var.a(p22Var11, valueOf);
                    b32Var.d.getViewTreeObserver().addOnPreDrawListener(new eh1(b32Var, p22Var, es0Var, (byte) 1));
                } else {
                    p22Var11.F(1.0f);
                    b32Var.I1.F(1.0f);
                    b32Var.H1.v();
                    b32Var.I1.v();
                    b32Var.d.invalidate();
                    p22 p22Var12 = b32Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    h22Var.getClass();
                    h22Var.a(p22Var12, valueOf2);
                    es0Var.run();
                }
            }
            a aVar = b32Var.g2;
            if (aVar != null) {
                boolean z5 = p22Var instanceof w32;
                if (z5) {
                    w32Var = (w32) p22Var;
                } else {
                    w32Var = null;
                }
                if (w32Var != null && w32Var.i0) {
                    int customActionBarColorKey = w32Var.getCustomActionBarColorKey();
                    cyb cybVar = b32Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = gyb.u0(customActionBarColorKey, cybVar);
                    } else {
                        customActionBarBackground = w32Var.getCustomActionBarBackground();
                    }
                    int i7 = customActionBarBackground;
                    boolean z6 = w32Var.l0;
                    b32Var.b1 = z6;
                    b32Var.m3 = i7;
                    b32Var.l3 = true;
                    ax0 ax0Var = new ax0();
                    if (z6) {
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    ax0Var.c(ax0Var.a, i2, cybVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    ax0Var.c(ax0Var.b, i3, cybVar);
                    aVar.updateColors();
                    ax0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (evaVar != null) {
                        int a = ax0Var.a(gyb.A6);
                        evaVar.setTitleColor(a);
                        i = 0;
                        evaVar.c0(a, false);
                        evaVar.b0(ax0Var.a(gyb.o8), false);
                        evaVar.g0();
                    } else {
                        i = 0;
                    }
                    b32Var.N(i7);
                } else {
                    i = 0;
                    if (b32Var.l3) {
                        b32Var.l3 = false;
                        b32Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        b32Var.v1();
                        b32Var.B0();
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
        hb7 hb7Var;
        fb7 fb7Var;
        e eVar = this.k1;
        if (!(eVar instanceof gw1) || (hb7Var = ((gw1) eVar).x5) == null || (fb7Var = hb7Var.b) == null) {
            return 0;
        }
        return fb7Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        b32 b32Var;
        if (this.s1 == null) {
            b32Var = this;
            v82 v82Var = new v82(b32Var, getContext(), false, this.a, bool);
            b32Var.s1 = v82Var;
            b32Var.F1[1] = v82Var;
            v82Var.setDelegate(new e12(b32Var, (byte) 18));
        } else {
            b32Var = this;
        }
        b32Var.e1(b32Var.s1, 9L, z);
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
        v12 v12Var;
        v12 v12Var2;
        v12 v12Var3;
        jo joVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr == null && (v12Var = this.M1) != null && (v12Var2 = this.Q1) != null && (v12Var3 = this.B2) != null && (joVar = this.I2) != null && (radialProgressView = this.G2) != null) {
            View[] viewArr2 = {v12Var, v12Var2, v12Var3, joVar, radialProgressView};
            this.p3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        x22 x22Var = this.o3;
        int i3 = x22Var.c - i;
        if (i3 > 0) {
            p22 p22Var = this.H1;
            if (p22Var != null) {
                recyclerView = p22Var.getKeyboardList();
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
                x22Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<kzb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i < p22VarArr.length) {
                p22 p22Var = p22VarArr[i];
                if (p22Var != null && (themeDescriptions = p22Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new kzb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.c5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).e;
        }
        return oj7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.v3 = false;
        p22 p22Var = this.u3;
        if (p22Var != null) {
            this.u3 = null;
            p22Var.I();
        }
        p22 p22Var2 = this.H1;
        if (p22Var2 == null) {
            return;
        }
        this.u3 = p22Var2;
        x22 x22Var = this.o3;
        int i2 = x22Var.a;
        int i3 = this.b0;
        if (i3 < 0) {
            i3 = this.T.g;
        }
        this.w3 = Math.max(i2, Math.max(0, i3 - this.T.e));
        this.x3 = x22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof w32) && !this.H2) {
            if (z) {
                i = 8;
            }
            this.B2.setVisibility(i);
        }
        this.u3.J(z);
    }

    public final float i0() {
        v12 v12Var = this.M1;
        float alpha = 1.0f - v12Var.getAlpha();
        return v12Var.getMeasuredHeight() - (alpha * (v12Var.getMeasuredHeight() - bm.M(84.0f)));
    }

    public final void i1() {
        p22 p22Var;
        int i;
        int i2;
        if (this.N1 != null && this.Y1 != null && (p22Var = this.H1) != null) {
            boolean z = true;
            if (p22Var.getOwnEmojiPanelView() != null) {
                if (this.H1.q()) {
                    i2 = this.H1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                mx3 j0 = j0();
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

    public final mx3 j0() {
        p22 p22Var;
        if (this.h1 && ((p22Var = this.H1) == this.p1 || p22Var == this.w1)) {
            return this.Y1;
        }
        return this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).a();
        }
        return this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        p22 p22Var;
        float f;
        int i;
        boolean z3;
        this.u0.a(z, z2);
        v52 v52Var = this.i2;
        if (z != v52Var.f) {
            v52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            v12 v12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                v12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    if (this.h3) {
                        i = gyb.ch;
                    } else {
                        i = gyb.b5;
                    }
                    if (hp2.h(gyb.u0(i, this.a)) > 0.699999988079071d) {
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
                animatorSet2.setDuration(Math.abs(f - v52Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                pn pnVar = v52.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(v52Var, pnVar, f2));
                this.p2.playTogether(arrayList);
                this.p2.addListener(new a8((byte) 15, this, z));
                this.p2.setInterpolator(f73.g);
                this.p2.setDuration(220L);
                this.p2.start();
                return;
            }
            if (z && this.b2 && ((p22Var = this.H1) == null || p22Var.Y())) {
                v12Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            v52Var.b(f2);
        }
    }

    public final int l0() {
        u12 u12Var;
        int N0 = N0() + bm.M(7.0f);
        if (this.h1 && (u12Var = this.X1) != null && u12Var.getVisibility() == 0 && u12Var.getAlpha() > 0.0f) {
            return bm.X1(u12Var.getAlpha(), N0, u12Var.getMeasuredHeight() + bm.M(11.0f) + bm.M(1.0f) + m0());
        }
        return N0;
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        y12 y12Var = this.N1;
        y12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            p22 p22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((p22Var == chatAttachAlertPhotoLayout || p22Var == this.w1) && this.h1) {
                u12 u12Var = this.X1;
                alpha = (u12Var.getAlpha() * u12Var.getMeasuredHeight()) + (u12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-y12Var.getHeight()) - this.o3.a;
            }
            if (Math.abs(this.G4.getTranslationY() - alpha) > 0.5f) {
                this.G4.setTranslationY(alpha);
                this.G4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                }
            }
        }
        R();
    }

    public final int m0() {
        return (bm.M(6.0f) + (bm.M(23.0f) + ((N0() / 2) - bm.M(1.0f)))) - bm.M(11.0f);
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.m1(int):void");
    }

    public final nva n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            nva nvaVar = new nva(getContext());
            this.k2 = nvaVar;
            this.d.addView(nvaVar, l3f.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        mx3 mx3Var;
        p54 p54Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                mx3Var = this.N1;
            } else {
                mx3Var = this.Y1;
            }
            if (mx3Var != null) {
                p54Var = mx3Var.getEmojiView();
            } else {
                p54Var = null;
            }
            if (p54Var != null && p54Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.T.e) {
                    max = height - p54Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - p54Var.getTop());
                }
                if (p54Var.getTranslationY() != max) {
                    p54Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0(p22 p22Var) {
        int q0 = (q0() + p22Var.getButtonsHideOffset()) - bm.M(13.0f);
        if (p22Var == this.p1) {
            return Math.min(q0, l0());
        }
        return q0;
    }

    public final void o1() {
        u45 u45Var = this.d1;
        if (u45Var != null) {
            u45Var.updateColors();
            u45Var.invalidateSelf();
        }
        u45 u45Var2 = this.c1;
        if (u45Var2 != null) {
            u45Var2.updateColors();
            u45Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i < arrayList.size()) {
                ((u45) arrayList.get(i)).updateColors();
                ((u45) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        eva evaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.j2 || (evaVar = this.h2) == null || !evaVar.R()) {
            a aVar = this.g2;
            if (aVar.o0) {
                aVar.r(true);
            } else if (this.H1.s()) {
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
        if (this.H1.R(i)) {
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
        cyb cybVar = this.a;
        if (z) {
            return gyb.u0(gyb.ch, cybVar);
        }
        if (cybVar != null) {
            o = cybVar.a();
        } else {
            o = gyb.I.o();
        }
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            rd6 rd6Var = (rd6) it.next();
            long longValue = ((Long) rd6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += rd6Var.c();
            }
        }
        float a = q4f.a(f, 0.0f, 1.0f);
        int u0 = gyb.u0(gyb.b5, cybVar);
        if (o) {
            i = gyb.U6;
        } else {
            i = gyb.c5;
        }
        return hp2.f(a, u0, gyb.u0(i, cybVar));
    }

    public final void p1(p22 p22Var) {
        boolean z;
        eva evaVar;
        if (p22Var != null && !p22Var.b0()) {
            z = false;
        } else {
            z = true;
        }
        v52 v52Var = this.i2;
        if (v52Var != null && v52Var.h != z) {
            v52Var.h = z;
            v52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (evaVar = this.h2) != null) {
                evaVar.w(false);
            }
            this.g2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.q():void");
    }

    public final int q0() {
        int i;
        u12 u12Var = this.X1;
        if (u12Var != null) {
            i = (int) (u12Var.getAlpha() * u12Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void q1(p22 p22Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        p22 p22Var2;
        if (p22Var != null && (currentItemTop = p22Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (p22Var == this.H1) {
                this.Y3 = currentItemTop;
                RecyclerView recyclerView2 = this.E3;
                if (recyclerView2 != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView2.getScrollState() == 0))) {
                    this.E3 = null;
                    this.D3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p22Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int k = ds1.k(11.0f, i2, currentItemTop);
            p22 p22Var3 = this.H1;
            if (p22Var3 == p22Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((p22Var3 instanceof v72) || (this.I1 instanceof v72)) {
                Object obj = this.z2;
                if ((obj instanceof pza) && ((pza) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.f3.b;
            if (iArr[c] != k || z) {
                iArr[c] = k;
                this.d.invalidate();
            }
            if (i != 0 && p22Var == (p22Var2 = this.H1)) {
                if (p22Var2 != null) {
                    recyclerView = p22Var2.getKeyboardList();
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
        co7 co7Var;
        if (this.p1 != null && (co7Var = this.r2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.j0();
            co7Var.e = z2;
            if (!z) {
                co7Var.f.a(z2);
            }
            co7Var.invalidateSelf();
            F(true);
        }
    }

    public final float s0(iz izVar) {
        int N0 = N0();
        float M = N0 - ((N0 - bm.M(46.0f)) / 2.0f);
        return Math.max(M, (izVar.u - this.X1.getTop()) + bm.U1(bm.X1(this.g4, bm.M(13.0f), m0()) + bm.M(9.0f), M - bm.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        p22 p22Var = this.p1;
        if (z) {
            if (!this.N0) {
                return;
            }
            if (this.w1 == null) {
                Context context = getContext();
                cyb cybVar = this.z0;
                if (cybVar == null) {
                    cybVar = this.a;
                }
                ?? p22Var2 = new p22(this, cybVar, context);
                p22Var2.P = 0.0f;
                p22Var2.Q = 0.0f;
                p22Var2.R = 0.0f;
                p22Var2.S = 0.0f;
                p22Var2.T = 0.0f;
                p22Var2.U = 0.0f;
                p22Var2.V = null;
                p22Var2.W = false;
                p22Var2.b0 = 0.0f;
                p22Var2.f0 = false;
                p22Var2.h0 = Integer.MIN_VALUE;
                p22Var2.i0 = false;
                b32 b32Var = p22Var2.d;
                p22Var2.j0 = !b32Var.o();
                p22Var2.J = cybVar;
                p22Var2.n = true;
                p22Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                p22Var2.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = gyb.d5;
                cyb cybVar2 = p22Var2.c;
                izb.X(textView, i, cybVar2);
                textView.setText(ki6.M0(2131753943, null));
                textView.setTypeface(bm.o());
                textView.setCompoundDrawablePadding(bm.M(4.0f));
                textView.setPadding(0, 0, bm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                cv cvVar = new cv(p22Var2, context, cybVar2, (byte) 11);
                p22Var2.K = cvVar;
                cvVar.setAdapter(new js(p22Var2, (byte) 3));
                qb6 qb6Var = new qb6(1, false);
                p22Var2.L = qb6Var;
                cvVar.setLayoutManager(qb6Var);
                cvVar.setClipChildren(false);
                cvVar.setClipToPadding(false);
                cvVar.setOverScrollMode(2);
                cvVar.setVerticalScrollBarEnabled(false);
                u72 u72Var = new u72(p22Var2, context);
                p22Var2.M = u72Var;
                u72Var.setClipToPadding(true);
                u72Var.setClipChildren(true);
                p22Var2.addView(cvVar, l3f.c(-1.0f, -1));
                p22Var2.setBlur3Capture(cvVar);
                p22Var2.e0 = b32Var.p1;
                u72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p22Var2.e0;
                u72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                u72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                u72Var.c();
                UndoView undoView = new UndoView(context, null, false, b32Var.z0);
                p22Var2.N = undoView;
                undoView.setEnterOffsetMargin(bm.M(32.0f));
                p22Var2.addView(undoView, l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                p22Var2.c0 = context.getResources().getDrawable(2131232575);
                this.w1 = p22Var2;
                p22Var2.bringToFront();
            }
            p22 p22Var3 = this.H1;
            v72 v72Var = this.w1;
            if (p22Var3 != v72Var) {
                p22Var = v72Var;
            }
            d1(p22Var);
            return;
        }
        d1(p22Var);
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

    public final void t0(int i) {
        x22 x22Var = this.o3;
        if (i > x22Var.c) {
            x22Var.c = i;
            k22 k22Var = this.d;
            if (k22Var != null) {
                k22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        p22 p22Var = this.H1;
        if (p22Var != null && this.i2 != null && this.Y3 != Integer.MAX_VALUE && !this.f3.m) {
            p22 p22Var2 = this.I1;
            if (p22Var2 == null || (!(p22Var instanceof v72) && !(p22Var2 instanceof v72))) {
                this.Z3 = q0();
                if (this.E3 == null) {
                    if (ss9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            R();
        } else if (i == 3) {
            Q();
        } else if (i == 4) {
            Q();
        } else if (i == 5) {
            Q();
            d22 d22Var = this.R1;
            if (d22Var != null) {
                d22Var.setEphemeralFactor(f);
                d22Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.g4 = f;
            v52 v52Var = this.i2;
            if (v52Var != null && v52Var.e != f) {
                v52Var.e = f;
                v52Var.a();
            }
            k22 k22Var = this.d;
            if (k22Var != null) {
                k22Var.invalidate();
            }
        }
    }

    public final void u0() {
        View view;
        mx3 j0;
        this.L3 = true;
        K();
        k22 k22Var = this.d;
        if (k22Var != null) {
            view = k22Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.G) {
            j(view);
        }
        p22 p22Var = this.H1;
        if ((p22Var == null || !p22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        u12 u12Var = this.X1;
        if (u12Var == null) {
            return;
        }
        u12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    public final void v0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.v0():void");
    }

    public final void v1() {
        int i;
        int i2;
        eva evaVar = this.h2;
        if (evaVar == null) {
            return;
        }
        boolean z = this.h3;
        if (z) {
            i = gyb.Qg;
        } else {
            i = gyb.d5;
        }
        cyb cybVar = this.a;
        int u0 = gyb.u0(i, cybVar);
        evaVar.setTitleColor(u0);
        evaVar.c0(u0, false);
        if (z) {
            i2 = gyb.Rg;
        } else {
            i2 = gyb.C5;
        }
        evaVar.b0(gyb.u0(i2, cybVar), false);
        evaVar.updateColors();
    }

    public final boolean w0() {
        if (this.h1) {
            p22 p22Var = this.H1;
            if (p22Var == this.p1 || p22Var == this.w1) {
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
            chatAttachAlertPhotoLayout.m0();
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
        p22 p22Var = this.H1;
        if (r0() > this.T.e && this.I1 == null && J(p22Var) && p22Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public b32(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
