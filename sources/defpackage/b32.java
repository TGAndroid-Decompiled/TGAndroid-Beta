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
public class b32 extends cz implements ut7, ly0, wa4 {
    public final ao A0;
    public i52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final ao B0;
    public o92 B1;
    public final v12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public u52 C1;
    public final w12 C2;
    public int C3;
    public p1 C4;
    public final rc D0;
    public boolean D1;
    public final l96 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final u22 E2;
    public RecyclerView E3;
    public wd E4;
    public final rc F0;
    public final p22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public rc1 G4;
    public boolean H0;
    public p22 H1;
    public boolean H2;
    public int H3;
    public final h25 H4;
    public boolean I0;
    public p22 I1;
    public final ao I2;
    public int I3;
    public final l35 I4;
    public int J0;
    public final lm0 J1;
    public float J2;
    public RecyclerView J3;
    public final n35 J4;
    public c K0;
    public final lm0 K1;
    public int K2;
    public final y K3;
    public final nm0 K4;
    public int L0;
    public final x12 L1;
    public k97 L2;
    public boolean L3;
    public final ps0 L4;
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
    public final wl1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final v12 Q1;
    public boolean Q2;
    public final h22 Q3;
    public gs5 R0;
    public final d22 R1;
    public boolean R2;
    public jxa R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final v58 T0;
    public final RectF T1;
    public boolean T2;
    public to1 T3;
    public p92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public is5 V0;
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
    public bh0 a2;
    public float a3;
    public final od a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final ry b4;
    public final z25 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final z25 d1;
    public boolean d2;
    public v22 d3;
    public final Paint d4;
    public final t12 e1;
    public final float e2;
    public h82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final dz f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final ata h2;
    public final boolean h3;
    public final in0 h4;
    public float i1;
    public final v52 i2;
    public boolean i3;
    public boolean i4;
    public final h22 j1;
    public boolean j2;
    public final ArrayList j3;
    public p22 j4;
    public final e k1;
    public jta k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final hta l2;
    public boolean l3;
    public Runnable l4;
    public vy1 m1;
    public final hta m2;
    public int m3;
    public byte m4;
    public qy0 n1;
    public final hta n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final hta o2;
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
    public final gm7 r2;
    public boolean r3;
    public float r4;
    public final in0 s0;
    public t82 s1;
    public final t7 s2;
    public boolean s3;
    public boolean s4;
    public final in0 t0;
    public t82 t1;
    public uk5 t2;
    public final yr0 t3;
    public boolean t4;
    public final in0 u0;
    public h62 u1;
    public final t7 u2;
    public p22 u3;
    public boolean u4;
    public final in0 v0;
    public h52 v1;
    public final iy0 v2;
    public boolean v3;
    public f62 v4;
    public final in0 w0;
    public u72 w1;
    public final t7 w2;
    public int w3;
    public boolean w4;
    public final in0 x0;
    public z32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final xh9 y0;
    public y82 y1;
    public final k22 y2;
    public boolean y3;
    public File y4;
    public ew1 z0;
    public i52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public b32(Context context, e eVar, boolean z, boolean z2, boolean z3, final nvb nvbVar) {
        super(context, nvbVar);
        l35 l35Var;
        nm0 nm0Var;
        nm0 nm0Var2;
        q35 q35Var;
        q35 q35Var2;
        h25 h25Var;
        boolean z4;
        int i;
        int i2;
        ar arVar;
        int M;
        n63 n63Var = n63.h;
        this.s0 = new in0(0, this, n63Var, 380L, false);
        this.t0 = new in0(1, this, n63Var, 380L, false);
        this.u0 = new in0(2, this, n63Var, 380L, false);
        this.v0 = new in0(3, this, n63Var, 380L, false);
        this.w0 = new in0(4, this, n63Var, 380L, true);
        this.x0 = new in0(5, this, n63Var, 320L, false);
        xh9 xh9Var = new xh9(new d12(this, (byte) 1), n63Var, 380L);
        this.y0 = xh9Var;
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
        mhd mhdVar = new mhd(this);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = uic.t0;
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
        this.c3 = ul.M(85.0f);
        this.f3 = new dz();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new Object();
        this.t3 = new yr0(this, (byte) 4);
        this.z3 = 1.0f;
        in6 in6Var = new in6(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new wl1(this, (byte) 3);
        this.Q3 = new h22(this, (byte) 1);
        this.Y3 = Integer.MAX_VALUE;
        this.Z3 = Integer.MIN_VALUE;
        this.a4 = new od(this, (byte) 2);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new in0(6, this, n63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        n35 n35Var = new n35();
        this.J4 = n35Var;
        n35Var.a(svb.w0(svb.d6, this.a));
        this.e.G.add(new r25(n35Var, new d12(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && fma.f()) {
            h25 h25Var2 = new h25();
            this.H4 = h25Var2;
            q35 q35Var3 = new q35(n35Var);
            q35Var3.f = n35Var;
            q35Var3.h = h25Var2.d(2);
            q35Var = new q35(null);
            q35Var.f = n35Var;
            q35Var.h = h25Var2.d(3);
            l35Var = h25Var2.d(1);
            this.I4 = l35Var;
            nm0Var = new nm0(q35Var3, q35Var, n35Var);
            this.K4 = nm0Var;
            nm0Var.k = true;
            if (wc6.e(262144)) {
                M = ul.M(8.0f);
            } else {
                M = ul.M(48.0f);
            }
            int i4 = M;
            nm0Var.d = i4;
            nm0Var.e = i4;
            nm0 nm0Var3 = new nm0(q35Var, q35Var, n35Var);
            h25Var = h25Var2;
            nm0Var3.k = true;
            int M2 = ul.M(48.0f);
            nm0Var3.d = M2;
            nm0Var3.e = M2;
            nm0Var2 = nm0Var3;
            q35Var2 = q35Var3;
        } else {
            this.H4 = null;
            l35Var = p35.a;
            this.I4 = l35Var;
            nm0Var = new nm0(n35Var, n35Var, n35Var);
            this.K4 = nm0Var;
            nm0Var2 = new nm0(n35Var, n35Var, n35Var);
            q35Var = null;
            q35Var2 = null;
            h25Var = null;
        }
        l35 l35Var2 = l35Var;
        this.L4 = new ps0(this, (byte) 3);
        this.b4 = new ry(this.s, this.r);
        this.f4 = svb.w0(svb.h5, this.a);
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
        yt7.f(i3).b(this, yt7.V0);
        yt7.f(i3).b(this, yt7.b5);
        yt7.f(i3).b(this, yt7.k5);
        yt7.f(i3).b(this, yt7.H1);
        arrayList.add(rect);
        k22 k22Var = new k22(this, context);
        this.y2 = k22Var;
        k22Var.setDelegate(new l22(this));
        this.d = k22Var;
        k22Var.addOnAttachStateChangeListener(new jd(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        k22 k22Var2 = this.d;
        int i5 = this.w;
        k22Var2.setPadding(i5, 0, i5, 0);
        a aVar = new a(context, nvbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(ul.M(46.0f));
        aVar.setBackButtonDrawable(new je0(false));
        int i6 = svb.j5;
        qwb.l(aVar, 1, i6, nvbVar);
        nm0 nm0Var4 = nm0Var2;
        int i7 = svb.I5;
        qwb.l(aVar, 3, i7, nvbVar);
        qwb.l(aVar, 5, i6, nvbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new m22(this, (byte) 0));
        ata ataVar = new ata(context, nvbVar);
        this.h2 = ataVar;
        nm0 nm0Var5 = nm0Var;
        ataVar.setBackButtonDrawable(new je0(false));
        ataVar.setTitleGlass(true);
        ataVar.setAlpha(0.0f);
        ataVar.setVisibility(4);
        ataVar.setMenuOverlayProvider(new bh0(this, (byte) 1));
        this.i2 = new v52(aVar, ataVar, mhdVar);
        ataVar.setActionBarMenuOnItemClick(new m22(this, (byte) 1));
        hta a = ataVar.D().a(-100, 2131231250);
        this.l2 = a;
        a.setContentDescription(fg6.M0(2131754834, null));
        a.Y(false, false);
        gta menu = ataVar.getMenu();
        gm7 gm7Var = new gm7();
        this.r2 = gm7Var;
        menu.getClass();
        hta b = menu.b(-101, 0, null, gm7Var, ul.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(fg6.M0(2131754834, null));
        b.Y(false, false);
        hta a2 = ataVar.getMenu().a(-102, 2131232510);
        this.n2 = a2;
        a2.setContentDescription(fg6.M0(2131745509, null));
        a2.Y(false, false);
        hta a3 = ataVar.getMenu().a(-103, 2131231250);
        this.o2 = a3;
        a3.setContentDescription(fg6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        q35 q35Var4 = q35Var;
        t7 t7Var = new t7(context, null, 0, svb.w0(i6, this.a), false, nvbVar);
        this.q2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(fg6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new d12(this, (byte) 11));
        t7Var.setAdditionalYOffset(ul.M(72.0f));
        t7Var.setTranslationX(ul.M(1.0f));
        kg0 f0 = svb.f0(svb.w0(i7, this.a), 6, -1);
        mwb M3 = qwb.M(i7);
        t7Var.setBackground(f0);
        qwb.j(t7Var, f0, null, M3, nvbVar);
        t7 t7Var2 = new t7(context, null, 0, svb.w0(i6, this.a), false, nvbVar);
        this.s2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new gm7());
        t7Var2.setContentDescription(fg6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(ul.M(72.0f));
        t7Var2.setTranslationX(-ul.M(3.0f));
        kg0 f02 = svb.f0(svb.w0(i7, this.a), 6, -1);
        mwb M4 = qwb.M(i7);
        t7Var2.setBackground(f02);
        qwb.j(t7Var2, f02, null, M4, nvbVar);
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
                            uw0 webViewContainer = w32Var.getWebViewContainer();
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i9);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            if (!h0) {
                                i8 = 2131748576;
                            } else {
                                i8 = 2131748577;
                            }
                            uk5Var2.u(ul.U2(fg6.M0(i8, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i6;
            t7 t7Var3 = new t7(context, null, 0, svb.w0(i6, this.a), false, nvbVar);
            this.u2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(2131232510);
            t7Var3.setContentDescription(fg6.M0(2131745509, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-ul.M(42.0f));
            kg0 f03 = svb.f0(svb.w0(i7, this.a), 6, -1);
            mwb M5 = qwb.M(i7);
            t7Var3.setBackground(f03);
            qwb.j(t7Var3, f03, null, M5, nvbVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        } else {
            i = i6;
        }
        t7 t7Var4 = new t7(context, null, 0, svb.w0(i, this.a), false, nvbVar);
        this.w2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(2131231250);
        t7Var4.setContentDescription(fg6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        kg0 f04 = svb.f0(svb.w0(i7, this.a), 3, -1);
        mwb M6 = qwb.M(i7);
        t7Var4.setBackground(f04);
        qwb.j(t7Var4, f04, null, M6, nvbVar);
        t7Var4.e(1, 2131232052, fg6.M0(2131744476, null)).setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                gw1 gw1Var;
                byte b2 = r3;
                nvb nvbVar2 = nvbVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, nvbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i8 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i8;
                        r02.n = z7;
                        if (!b32Var.d3.x()) {
                            ul.v1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = ufb.w(b32Var.N2, "webp");
                        Point point = ul.q;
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
                            if4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ct6 ct6Var = new ct6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ct6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, ct6Var);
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
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), nvbVar2);
                            b1Var.k1(y12Var.getText());
                            b1Var.a2 = new mkc() {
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
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), nvbVar2);
                            b1Var2.k1(b22Var.getText());
                            b1Var2.a2 = new mkc() {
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
        t7Var4.setMenuYOffset(ul.M(-12.0f));
        t7Var4.setAdditionalXOffset(ul.M(12.0f));
        iy0 iy0Var = new iy0((byte) 2, context, this);
        this.v2 = iy0Var;
        iy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, nvbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        p22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, n0f.c(-1.0f, -1));
        t12 t12Var = new t12(this, context, (byte) 0);
        this.e1 = t12Var;
        this.d.addView(t12Var, n0f.g());
        u12 u12Var = new u12(context);
        this.X1 = u12Var;
        this.d.addView(u12Var, n0f.e(-1, -2, 55));
        this.d.addView(aVar, n0f.c(-2.0f, -1));
        this.d.addView(ataVar, n0f.c(-2.0f, -1));
        v12 v12Var = new v12(this, context, (byte) 0);
        this.B2 = v12Var;
        w12 w12Var = new w12(this, context);
        this.C2 = w12Var;
        w12Var.setClipChildren(true);
        w12Var.setClipToPadding(false);
        u22 u22Var = new u22(this, context);
        this.E2 = u22Var;
        w12Var.setAdapter(u22Var);
        l96 l96Var = new l96(0, false);
        this.D2 = l96Var;
        w12Var.setLayoutManager(l96Var);
        w12Var.setVerticalScrollBarEnabled(false);
        w12Var.setHorizontalScrollBarEnabled(false);
        w12Var.setItemAnimator(null);
        w12Var.setLayoutAnimation(null);
        qwb.l(w12Var, 21, svb.A5, nvbVar);
        w12Var.z2 = true;
        w12Var.setOverScrollMode(2);
        t25 t25Var = this.e;
        nm0Var5.j = t25Var;
        nm0Var4.j = t25Var;
        q35 q35Var5 = q35Var2;
        z25 a4 = hh0.a(t25Var, l35Var2, n35Var, t12Var);
        this.c1 = a4;
        z25 c = hh0.c(this.e, l35Var2, n35Var, t12Var, ul.M(72.0f), ul.M(96.0f), ul.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        lm0 c2 = nm0Var5.c(v12Var, c2e.g(nvbVar), false);
        c2.s(ul.M(28.0f));
        c2.r(ul.M(7.0f));
        v12Var.setBackground(c2);
        w12Var.setPadding(ul.M(11.0f), ul.M(11.0f), ul.M(11.0f), ul.M(11.0f));
        w12Var.setClipToOutline(true);
        mj mjVar = wpc.a;
        w12Var.setOutlineProvider(new upc(ul.M(11.0f), ul.M(28.0f)));
        w12Var.setImportantForAccessibility(1);
        v12Var.addView(w12Var, n0f.g());
        this.d.addView(v12Var, n0f.e(-1, 70, 81));
        w12Var.setOnItemClickListener(new l0(this, nvbVar, (byte) 8));
        w12Var.setOnItemLongClickListener(new d12(this, (byte) 2));
        ao aoVar = new ao(context, true, false, true);
        this.I2 = aoVar;
        aoVar.setVisibility(8);
        aoVar.setAlpha(0.0f);
        aoVar.setGravity(17);
        aoVar.setTypeface(ul.o());
        int M7 = ul.M(16.0f);
        aoVar.setPadding(M7, 0, M7, 0);
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setOnClickListener(new View.OnClickListener(this) {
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
                            uw0 webViewContainer = w32Var.getWebViewContainer();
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            if (!h0) {
                                i8 = 2131748576;
                            } else {
                                i8 = 2131748577;
                            }
                            uk5Var2.u(ul.U2(fg6.M0(i8, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(aoVar, n0f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(ul.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, n0f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i8 = svb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView, i8, nvbVar, mode);
        imageView.setImageResource(2131231845);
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
                            uw0 webViewContainer = w32Var.getWebViewContainer();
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            if (!h0) {
                                i82 = 2131748576;
                            } else {
                                i82 = 2131748577;
                            }
                            uk5Var2.u(ul.U2(fg6.M0(i82, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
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
        v12Var2.addView(x12Var, n0f.e(-1, -1, 119));
        lm0 c3 = nm0Var4.c(k22Var, c2e.n(nvbVar), false);
        this.J1 = c3;
        c3.V = true;
        c3.t(ul.M(29.0f), ul.M(29.0f), 0.0f, 0.0f);
        c3.v(ul.M(32.0f));
        c3.T.g = 0.4f;
        c3.o();
        lm0 c4 = nm0Var5.c(x12Var, c2e.n(nvbVar), false);
        this.K1 = c4;
        c4.s(ul.M(22.0f));
        c4.r(ul.M(7.0f));
        x12Var.setPadding(ul.M(7.0f), ul.M(5.0f), ul.M(7.0f), ul.M(5.0f));
        v12Var2.setWillNotDraw(false);
        v12Var2.setVisibility(4);
        v12Var2.setAlpha(0.0f);
        this.d.addView(v12Var2, n0f.e(-1, -2, 83));
        v12Var2.setOnTouchListener(new i12((byte) 0));
        ao aoVar2 = new ao(context, false, false, false);
        this.A0 = aoVar2;
        aoVar2.setAllowCancel(true);
        aoVar2.setScaleProperty(0.6f);
        aoVar2.setVisibility(8);
        aoVar2.setTextSize(ul.M(15.0f));
        int i9 = svb.y6;
        qwb.U(aoVar2, i9, nvbVar);
        aoVar2.setTypeface(ul.o());
        aoVar2.setGravity(17);
        x12Var.addView(aoVar2, n0f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        rc rcVar = new rc(context);
        this.D0 = rcVar;
        imageView2.setImageDrawable(rcVar);
        imageView2.setScaleType(scaleType);
        int i10 = svb.Ll;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView2, i10, nvbVar, mode2);
        int i11 = svb.i6;
        kg0 f05 = svb.f0(svb.w0(i11, this.a), 1, ul.M(16.0f));
        mwb M8 = qwb.M(i11);
        imageView2.setBackground(f05);
        qwb.j(imageView2, f05, null, M8, nvbVar);
        x12Var.addView(imageView2, n0f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(fg6.M0(2131755003, null));
        b7f.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                gw1 gw1Var;
                byte b2 = r3;
                nvb nvbVar2 = nvbVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, nvbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!b32Var.d3.x()) {
                            ul.v1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = ufb.w(b32Var.N2, "webp");
                        Point point = ul.q;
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
                            if4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ct6 ct6Var = new ct6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ct6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, ct6Var);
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
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), nvbVar2);
                            b1Var.k1(y12Var.getText());
                            b1Var.a2 = new mkc() {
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
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), nvbVar2);
                            b1Var2.k1(b22Var.getText());
                            b1Var2.a2 = new mkc() {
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
        this.L0 = qh7.s1(uic.t0).H0();
        y12 y12Var = new y12(this, context, k22Var, nvbVar);
        this.N1 = y12Var;
        y12Var.K = true;
        y12Var.setKeyboardHost(in6Var);
        y12Var.setHint(fg6.M0(2131754447, "AddCaption"));
        y12Var.v();
        y12Var.getEditText().setLayoutParams(n0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        y12Var.getEditText().addTextChangedListener(new z12(this, (byte) 0));
        x12Var.addView(y12Var, n0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        x12Var.setClipChildren(false);
        v12Var2.setClipChildren(false);
        y12Var.setClipChildren(false);
        u12Var.setPadding(ul.M(10.0f), ul.M(2.0f), ul.M(10.0f), ul.M(10.0f));
        u12Var.setWillNotDraw(false);
        b22 b22Var = new b22(this, context, k22Var, nvbVar);
        this.Y1 = b22Var;
        b22Var.K = true;
        b22Var.setKeyboardHost(in6Var);
        b22Var.getEditText().addTextChangedListener(new c22(this, eVar));
        b22Var.getEditText().setPadding(0, ul.M(9.0f), 0, ul.M(9.0f));
        b22Var.getEditText().setLayoutParams(n0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        b22Var.getEditText().setTextSize(1, 17.0f);
        b22Var.getEmojiButton().setLayoutParams(n0f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        b22Var.setHint(fg6.M0(2131754447, "AddCaption"));
        u12Var.addView(b22Var, n0f.e(-1, -2, 119));
        u12Var.setAlpha(0.0f);
        u12Var.setVisibility(8);
        y12Var.addView(imageView, n0f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        lm0 c5 = nm0Var5.c(u12Var, c2e.n(nvbVar), false);
        c5.s(ul.M(22.0f));
        c5.r(ul.M(7.0f));
        u12Var.setBackground(c5);
        u12Var.setPadding(ul.M(11.0f), ul.M(9.0f), ul.M(11.0f), ul.M(9.0f));
        ao aoVar3 = new ao(context, false, false, false);
        this.B0 = aoVar3;
        aoVar3.setScaleProperty(0.6f);
        aoVar3.setVisibility(8);
        aoVar3.setTextSize(ul.M(15.0f));
        qwb.U(aoVar3, i9, nvbVar);
        aoVar3.setTypeface(ul.o());
        aoVar3.setGravity(17);
        aoVar3.setAllowCancel(true);
        u12Var.addView(aoVar3, n0f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231846);
        qwb.s(imageView3, svb.Oe, nvbVar, mode);
        b22Var.addView(imageView3, n0f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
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
                            uw0 webViewContainer = w32Var.getWebViewContainer();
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            if (!h0) {
                                i82 = 2131748576;
                            } else {
                                i82 = 2131748577;
                            }
                            uk5Var2.u(ul.U2(fg6.M0(i82, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        rc rcVar2 = new rc(context);
        this.F0 = rcVar2;
        imageView4.setImageDrawable(rcVar2);
        imageView4.setScaleType(scaleType);
        qwb.s(imageView4, i10, nvbVar, mode2);
        kg0 f06 = svb.f0(svb.w0(i11, this.a), 1, ul.M(16.0f));
        mwb M9 = qwb.M(i11);
        imageView4.setBackground(f06);
        qwb.j(imageView4, f06, null, M9, nvbVar);
        u12Var.addView(imageView4, n0f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(fg6.M0(2131755003, null));
        b7f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                gw1 gw1Var;
                byte b2 = r3;
                nvb nvbVar2 = nvbVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, nvbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!b32Var.d3.x()) {
                            ul.v1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = ufb.w(b32Var.N2, "webp");
                        Point point = ul.q;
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
                            if4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ct6 ct6Var = new ct6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ct6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, ct6Var);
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
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), nvbVar2);
                            b1Var.k1(y12Var2.getText());
                            b1Var.a2 = new mkc() {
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
                            qh7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), nvbVar2);
                            b1Var2.k1(b22Var2.getText());
                            b1Var2.a2 = new mkc() {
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
        this.d.addView(v12Var3, n0f.e(110, 50, 85));
        d22 d22Var = new d22(this, nvbVar, context);
        this.R1 = d22Var;
        d22Var.setImportantForAccessibility(2);
        v12Var3.addView(d22Var, n0f.e(-1, -1, 119));
        d22Var.setTranslationX(this.w);
        int M10 = ul.M(52.0f);
        int M11 = ul.M(38.0f);
        d22Var.L = M10;
        d22Var.M = M11;
        d22Var.P = ul.M(7.0f);
        d22Var.Q = ul.M(6.0f);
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
                            uw0 webViewContainer = w32Var.getWebViewContainer();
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ct6) {
                                        ct6 ct6Var = (ct6) entry.getValue();
                                        if (ct6Var.d()) {
                                            ct6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof se8) {
                                                    se8 se8Var = (se8) childAt;
                                                    if (se8Var.getPhotoEntry() == ct6Var) {
                                                        se8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                fma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            hta htaVar = b32Var.m2;
                            ata ataVar2 = b32Var.h2;
                            uk5 uk5Var = b32Var.t2;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            uk5 uk5Var2 = new uk5(b32Var.getContext(), 1);
                            b32Var.t2 = uk5Var2;
                            if (!h0) {
                                i82 = 2131748576;
                            } else {
                                i82 = 2131748577;
                            }
                            uk5Var2.u(ul.U2(fg6.M0(i82, null)));
                            b32Var.t2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((htaVar.getWidth() / 2.0f) + (htaVar.getX() + (ataVar2.getMenu().getTranslationX() + ataVar2.getMenu().getX())))) - ul.M(14.0f)));
                            b32Var.t2.setTranslationY(((ataVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - ul.M(54.0f));
                            uk5 uk5Var3 = b32Var.t2;
                            uk5Var3.r0 = new kz1(b32Var, uk5Var2, (byte) 4);
                            b32Var.d.addView(uk5Var3, n0f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        d22Var.setOnLongClickListener(new hn1(this, context, nvbVar, eVar, (byte) 1));
        textPaint.setTextSize(ul.M(12.0f));
        textPaint.setTypeface(ul.o());
        t12 t12Var2 = new t12(this, context, (byte) 1);
        t12Var2.setAlpha(0.0f);
        t12Var2.setScaleX(0.2f);
        t12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        v58 v58Var = new v58(context);
        this.T0 = v58Var;
        this.d.addView(v58Var, n0f.c(-1.0f, -1));
        rm0 rm0Var = new rm0(nvbVar);
        rm0Var.e = new d12(this, (byte) 4);
        rm0Var.c = new d12(this, (byte) 5);
        rm0Var.d = new d12(this, (byte) 6);
        rm0Var.b = new d12(this, (byte) 7);
        float O = ul.O(3.3333333f);
        float O2 = ul.O(0.6666667f);
        rm0Var.n = O;
        rm0Var.r = O2;
        float O3 = ul.O(1.0f);
        float O4 = ul.O(0.6666667f);
        rm0Var.f = O3;
        rm0Var.h = O4;
        aVar.T(nm0Var5, rm0Var, false);
        ataVar.a0 = nm0Var5;
        ataVar.b0 = rm0Var;
        ataVar.B();
        ataVar.setMenuGlassColorProvider(c2e.l(nvbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(nm0Var5, rm0Var);
        if (q35Var5 != null && q35Var4 != null) {
            o35 o35Var = new o35(q35Var5, q35Var4);
            nm0 nm0Var6 = new nm0(o35Var, q35Var4, n35Var);
            nm0Var6.k = true;
            int M12 = ul.M(48.0f);
            nm0Var6.d = M12;
            nm0Var6.e = M12;
            nm0Var6.j = this.e;
            ataVar.B0 = nm0Var6;
            ataVar.C0 = o35Var;
        }
        xh9Var.h(1L, false);
        this.e.i(this.d);
        t25 t25Var2 = this.e;
        t25Var2.a = new d12(this, (byte) 8);
        if (h25Var != null) {
            t25Var2.p = new d12(this, (byte) 9);
            ar arVar2 = t25Var2.q;
            if (arVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i2 = -1;
                obj.b = -1;
                t25Var2.q = obj;
                arVar = obj;
            } else {
                i2 = -1;
                arVar = arVar2;
            }
            arVar.b = i2;
        }
    }

    public static void A(dz dzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = dzVar.A.isEmpty();
            RectF rectF = dzVar.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            dzVar.B = Math.max(dzVar.B, f2);
        }
    }

    public static boolean I(p22 p22Var) {
        if (p22Var != null && p22Var.getImeMode() == 0 && p22Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(p22 p22Var) {
        if (p22Var != null) {
            int i = qwb.b;
            Object tag = p22Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            p22Var.setTag(2131296712, Integer.valueOf(i));
            try {
                qwb.c0(p22Var, true);
                p22Var.i();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public static float j1(p22 p22Var) {
        if (p22Var != null && !p22Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !ijc.D(user) && !ijc.v(user) && !ijc.z(user) && !ijc.C(user.id) && !ijc.B(user) && !ijc.u(user) && user.id != 489000 && !qh7.K2(user)) {
            return true;
        }
        return false;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        v22 v22Var = this.d3;
        if (v22Var != null && !this.A2) {
            boolean x = v22Var.x();
            this.A2 = true;
            we7 we7Var = new we7(this, editTextBoldCursor, z, (byte) 11);
            if (x) {
                j = 200;
            } else {
                j = 0;
            }
            ul.f3(we7Var, j);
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
        ofFloat.addUpdateListener(new e12(this, (byte) 2));
        ofFloat.addListener(new wy(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(n63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int p0 = p0();
            svb.C1(p0, drawable);
            this.f4 = p0;
            N(p0);
            E(true);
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
                p22Var.w();
            }
            i++;
        }
        int i2 = this.N2;
        yt7.f(i2).n(this, yt7.V0);
        yt7.f(i2).n(this, yt7.b5);
        yt7.f(i2).n(this, yt7.k5);
        yt7.f(i2).n(this, yt7.H1);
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

    public final void D(dz dzVar) {
        int i;
        ata ataVar = this.h2;
        if (ataVar != null) {
            ataVar.setTranslationY(dzVar.D - dzVar.f);
            View backButton = ataVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = dzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (dzVar.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (dzVar.l < 0.5f) {
                z = true;
            }
            ataVar.setForceSkipTouches(z);
            if (ataVar.getDoneButton() != null) {
                ataVar.b0(1.0f - dzVar.l, m0() - ul.M(7.0f), ul.M(7.0f));
            }
        }
    }

    public final void D0() {
        if (!this.N && this.d != null && this.H1 != null) {
            M0();
        }
    }

    public final void E(boolean z) {
        p22 p22Var;
        p22 p22Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        u72 u72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        ata ataVar = this.h2;
        if (ataVar != null) {
            zsa zsaVar = ataVar.c;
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
                if (p22Var2 != p22Var4 && (p22Var4 == null || (u72Var = this.w1) == null || ((p22Var2 != (chatAttachAlertPhotoLayout = this.p1) || p22Var4 != u72Var) && (p22Var2 != u72Var || p22Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (v52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !p22Var2.a0())) {
                    W0(false, z);
                    if (this.g4 > 0.0f) {
                        return;
                    }
                }
                p22 p22Var5 = this.j4;
                if (p22Var5 != p22Var2) {
                    this.j4 = p22Var2;
                    if (p22Var5 != null) {
                        p22Var5.A(false);
                    }
                    p22Var2.A(true);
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
                    if (z && ataVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!ataVar.N()) {
                            ataVar.setTitle(charSequence);
                            ataVar.f0(b, zsaVar.f);
                        } else {
                            zsaVar.h = b;
                            zsaVar.e(charSequence, z6, 150L, n63.h);
                            zsaVar.a(0);
                        }
                        this.m4 = b;
                    } else {
                        ataVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.l4 || b != this.m4) {
                    this.l4 = runnable2;
                    this.m4 = b;
                    ataVar.f0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231246;
                }
                int i2 = this.n4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        ataVar.setBackButtonImageAnimated(i);
                    } else {
                        ataVar.setBackButtonImage(i);
                    }
                    this.n4 = i;
                }
                this.l2.Y(headerSpec.g, z);
                this.m2.Y(headerSpec.h, z);
                this.n2.Y(false, z);
                this.o2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (ataVar.getDoneButton() == null) {
                        ataVar.C(40, fg6.M0(2131751711, null), cta.b, bta.b);
                        ataVar.b0(1.0f - this.f3.l, m0() - ul.M(7.0f), ul.M(7.0f));
                    }
                    ataVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    dta dtaVar = ataVar.n;
                    if (dtaVar != null) {
                        ataVar.removeView(dtaVar);
                        ataVar.n = null;
                        ataVar.s();
                        ataVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !p22Var2.a0()) {
                    z5 = false;
                }
                W0(z5, z);
            }
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = ijc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = fg6.a0("BotRemoveFromMenu", null, 2131752976, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = fg6.M0(2131752975, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = fg6.a0("BotRemoveInlineFromMenu", null, 2131752974, r);
        }
        wdVar.U = ul.U2(a0);
        alertDialog$Builder.j(fg6.M0(2131747506, "OK"), new we(this, tL_attachMenuBot, user, (byte) 20));
        er8.y("Cancel", 2131752563, alertDialog$Builder, null);
    }

    public final void F(int i) {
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

    public final void F0() {
        int i = 0;
        while (true) {
            p22[] p22VarArr = this.F1;
            if (i < p22VarArr.length) {
                p22 p22Var = p22VarArr[i];
                if (p22Var != null) {
                    p22Var.L();
                }
                i++;
            } else {
                this.g3 = true;
                return;
            }
        }
    }

    public final void G() {
        boolean z = false;
        ul.q3(this, 0, false, null);
        if (ul.B(p0()) > 0.721d) {
            z = true;
        }
        ul.k3(this, z);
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
                p22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        u22 u22Var = this.E2;
        if (u22Var != null) {
            u22Var.f();
        }
    }

    public final void H() {
        p22 p22Var;
        z25 z25Var;
        x62 x62Var;
        int i;
        dz dzVar = this.f3;
        ata ataVar = this.h2;
        if (ataVar != null) {
            ataVar.setRowHeight(dzVar.C);
        }
        t12 t12Var = this.e1;
        if (t12Var != null && (z25Var = this.c1) != null) {
            int left = t12Var.getLeft();
            int top = t12Var.getTop();
            Rect rect = this.f1;
            rect.set(dzVar.h, (int) Math.max(dzVar.u, 0.0f), dzVar.i, (int) Math.ceil(dzVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            z25Var.setBounds(rect);
            z25Var.setAlpha((int) (dzVar.F * 255.0f));
            rect.set(dzVar.h, (int) Math.floor(dzVar.G), dzVar.i, dzVar.e);
            rect.offset(i2, i3);
            z25 z25Var2 = this.d1;
            z25Var2.setBounds(rect);
            z25Var2.setAlpha((int) (dzVar.H * 255.0f));
            t12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (x62Var = chatAttachAlertPhotoLayout.Q) != null && x62Var.getFastScroll() != null && x62Var.getFastScroll().i0 != (i = ((int) (dzVar.E - dzVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                x62Var.getFastScroll().i0 = i;
                if (x62Var.e1 != null && x62Var.getMeasuredHeight() != 0) {
                    x62Var.q1();
                    x62Var.p1(x62Var.getTop());
                    x62Var.e1.invalidate();
                }
            }
        }
        D(dzVar);
        u12 u12Var = this.X1;
        if (u12Var != null && u12Var.getVisibility() == 0) {
            u1();
        }
        if (dzVar.m && this.I1 != null) {
            p22 p22Var2 = this.H1;
            float f = dzVar.u - dzVar.q;
            if (p22Var2.getTranslationY() != f) {
                p22Var2.setTranslationY(f);
                p22Var2.u();
            }
            p22 p22Var3 = this.I1;
            float f2 = dzVar.u - dzVar.k[1];
            if (p22Var3.getTranslationY() != f2) {
                p22Var3.setTranslationY(f2);
                p22Var3.u();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                p22Var = this.H1;
            } else {
                p22Var = this.I1;
            }
            if (p22Var != null) {
                p22Var.R(dzVar);
            }
        }
        this.d.invalidate();
    }

    public final void H0() {
        qy0 qy0Var;
        k97 k97Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (k97Var != null && k97Var.q5() && !se2.z(i, 24, k97.B0(this.L2.k)) && (eVar instanceof gw1)) {
            gw1 gw1Var = (gw1) eVar;
            wb7 wb7Var = gw1Var.y5;
            if (wb7Var == null) {
                wb7Var = wb7.b(this.L2.k.suggested_post);
            }
            if (!x4b.R(i, wb7Var.a)) {
                gw1Var.xc(wb7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            ul.B3(this.A0);
            ul.B3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!qh7.s1(i).N3() && qh7.s1(i).n4.s1.f() > this.M0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.L2 == null && (eVar instanceof gw1)) {
            gw1 gw1Var2 = (gw1) eVar;
            if (gw1Var2.W7()) {
                in6 I = xj.I(getContext(), gw1Var2.a(), new d12(this, (byte) 13), this.a);
                if (I != null) {
                    qy0Var = (qy0) I.a;
                } else {
                    qy0Var = null;
                }
                this.n1 = qy0Var;
                return;
            }
        }
        p22 p22Var = this.H1;
        if (p22Var != this.p1 && p22Var != this.w1) {
            if (!p22Var.W(true, 0, 0, this.W1, w0())) {
                this.F4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.W1, w0());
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
        } else if (i == 6 && ul.J1(eVar)) {
            if (this.u1 == null) {
                h62 h62Var = new h62(this, getContext(), this.a, (this.I0 || this.V2) ? false : false);
                this.u1 = h62Var;
                this.F1[5] = h62Var;
                f62 f62Var = this.v4;
                if (f62Var != null) {
                    h62Var.setDelegate(f62Var);
                } else if (eVar instanceof gw1) {
                    h62Var.setDelegate(new d12(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    @Override
    public final void J(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            E(true);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        nvb nvbVar = this.a;
        if (!z2 && z) {
            p92 p92Var = new p92(3, this, nvbVar, getContext());
            this.U0 = p92Var;
            d1(p92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            l32 l32Var = new l32(this, nvbVar, getContext());
            this.r1 = l32Var;
            this.F1[3] = l32Var;
            l32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new d12(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            TLRPC.Chat chat = ((gw1) eVar).e;
            l32 l32Var2 = this.r1;
            if ((chat == null || se2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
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
            recyclerView.u0(this.K3);
        }
        this.J3 = null;
    }

    public final void K0() {
        boolean z;
        boolean z2 = this.U2;
        nvb nvbVar = this.a;
        if (!z2) {
            p92 p92Var = new p92(5, this, nvbVar, getContext());
            this.U0 = p92Var;
            d1(p92Var);
        }
        if (this.q1 == null) {
            o42 o42Var = new o42(this, nvbVar, getContext());
            this.q1 = o42Var;
            this.F1[2] = o42Var;
            o42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new i22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            TLRPC.Chat chat = ((gw1) eVar).e;
            o42 o42Var2 = this.q1;
            if (chat != null && !se2.N(chat) && chat.slowmode_enabled) {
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
        if ((eVar instanceof gw1) && ((gw1) eVar).V4()) {
            return true;
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.O2;
        nvb nvbVar = this.a;
        if (!z2 && z) {
            p92 p92Var = new p92(4, this, nvbVar, getContext());
            this.U0 = p92Var;
            d1(p92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            if (this.O0) {
                i = 2;
            } else {
                i = 0;
            }
            h52 h52Var = new h52(i, this, nvbVar, getContext());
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
                if ((chat == null || se2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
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
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && I(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                this.H1.getKeyboardList().B0(currentItemTop - o0, 250, n63.h);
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
                this.m3 = svb.w0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        n35 n35Var = this.J4;
        if (n35Var.b != i) {
            n35Var.a(i);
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
            i = ul.M(configuration.screenWidthDp);
            i2 = ul.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= ul.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return ul.M(f);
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
            i = svb.Wg;
        } else {
            i = svb.j5;
        }
        iy0 iy0Var = this.v2;
        nvb nvbVar = this.a;
        qwb.X(iy0Var, i, nvbVar);
        if (z2) {
            i2 = svb.Wg;
        } else {
            i2 = svb.j5;
        }
        int w0 = svb.w0(i2, nvbVar);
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
            i3 = svb.Xg;
        } else {
            i3 = svb.I5;
        }
        svb.C1(svb.w0(i3, nvbVar), background);
        int i10 = svb.E8;
        t7Var.O(svb.w0(i10, nvbVar), false);
        t7Var.O(svb.w0(i10, nvbVar), true);
        t7Var.I(svb.w0(svb.G8, nvbVar));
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
                i7 = svb.Xg;
            } else {
                i7 = svb.I5;
            }
            svb.C1(svb.w0(i7, nvbVar), background2);
        }
        y12 y12Var = this.N1;
        nvb nvbVar2 = y12Var.M;
        mw3 mw3Var = y12Var.a;
        int i11 = y12Var.L;
        if (i11 == 0) {
            mw3Var.setHintTextColor(svb.w0(svb.H6, nvbVar2));
            int i12 = svb.G6;
            mw3Var.setCursorColor(svb.w0(i12, nvbVar2));
            mw3Var.setTextColor(svb.w0(i12, nvbVar2));
        } else if (i11 != 2 && i11 != 3) {
            mw3Var.setHintTextColor(svb.w0(svb.t5, nvbVar2));
            mw3Var.setTextColor(svb.w0(svb.j5, nvbVar2));
        } else {
            mw3Var.setHintTextColor(-1929379841);
            mw3Var.setTextColor(-1);
            mw3Var.setCursorColor(-1);
            mw3Var.setHandlesColor(-1);
            mw3Var.setHighlightColor(822083583);
            mw3Var.E = -1;
        }
        y12Var.c.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.Oe, nvbVar2), PorterDuff.Mode.MULTIPLY));
        nw3 nw3Var = y12Var.d;
        if (nw3Var != null) {
            nw3Var.updateColors();
        }
        qwb.l(w12Var, 21, svb.A5, nvbVar);
        if (z2) {
            i4 = svb.Wg;
        } else {
            i4 = svb.j5;
        }
        a aVar = this.g2;
        qwb.l(aVar, 1, i4, nvbVar);
        if (z2) {
            i5 = svb.Xg;
        } else {
            i5 = svb.I5;
        }
        qwb.l(aVar, 3, i5, nvbVar);
        if (z2) {
            i6 = svb.Wg;
        } else {
            i6 = svb.j5;
        }
        qwb.l(aVar, 5, i6, nvbVar);
        v1();
        int p0 = p0();
        svb.C1(p0, this.r);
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
                G();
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
            } else if (obj instanceof jxa) {
                ((jxa) obj).d();
            }
        }
        K();
        p22 p22Var = this.j4;
        this.j4 = null;
        if (p22Var != null) {
            p22Var.A(false);
        }
        S();
        ata ataVar = this.h2;
        if (ataVar != null) {
            ataVar.w(false);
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
                p22Var2.w();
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
                WeakHashMap weakHashMap = gpc.a;
                woc.c(fragmentView);
            }
        }
    }

    public final void Q() {
        float f;
        float f2 = this.v0.e;
        float f3 = this.w0.e;
        float a = pte.a(this.x0.e);
        if (this.V2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ct4.d(this.O1, pvb.C(f2, f3, a, f));
    }

    public final void Q0() {
        k22 k22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            F(0);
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
            p22Var.G();
        }
        this.v3 = false;
        p22 p22Var2 = this.H1;
        if (p22Var2 != null) {
            p22Var2.E();
        }
        p22 p22Var3 = this.I1;
        if (p22Var3 != null && p22Var3 != this.H1) {
            p22Var3.E();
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
            float abs = Math.abs(ul.T1(-1.0f, 1.0f, f));
            d22Var.setAlpha(abs * abs * abs * abs);
            v12Var.setTranslationY(ul.T1(0.0f, ((u12Var.getTranslationY() + u12Var.getTop()) - v12Var.getTop()) + ul.M(8.0f), n63.j.getInterpolation(f)));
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
            if (gw1Var.i() != null || ((se2.T(chat) && chat.megagroup) || !se2.T(chat))) {
                SharedPreferences.Editor edit = qh7.s1(this.N2).Z3.edit();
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
            this.d3.C0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        p22 p22Var = this.H1;
        if (p22Var != null) {
            i3 = p22Var.getSelectedItemsCount();
        }
        return xj.Y(this.N2, k0, f0() + i3, new mkc() {
            @Override
            public final void a(Object obj) {
                b32 b32Var = b32.this;
                b32Var.M2 = true;
                b32Var.d3.C0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.s(true);
        }
        ata ataVar = this.h2;
        if (ataVar != null && ataVar.N) {
            ataVar.x(true);
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        wl1 wl1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(wl1Var);
            this.P3 = null;
        }
        if (z && (eVar = this.k1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.P3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(wl1Var);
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
            dz dzVar = this.f3;
            dzVar.K = 0;
            RectF rectF = dzVar.A;
            RectF rectF2 = dzVar.y;
            int[] iArr = dzVar.b;
            float[] fArr = dzVar.k;
            dzVar.C = N0();
            zy zyVar = this.b;
            dzVar.a(zyVar.getWidth());
            dzVar.c = zyVar.getHeight();
            dzVar.d = this.d.getWidth();
            dzVar.e = this.d.getHeight();
            boolean z4 = this.l1;
            if (z4) {
                i = 0;
            } else {
                i = this.T.c;
            }
            dzVar.f = i;
            dzVar.g = this.T.e;
            int i3 = this.w;
            dzVar.h = i3;
            dzVar.i = this.d.getWidth() - i3;
            dzVar.j = q0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (dzVar.f + iArr[i4]) - dzVar.j;
            }
            p22 p22Var = this.I1;
            if (p22Var != null && ((this.H1 instanceof u72) || (p22Var instanceof u72))) {
                z = true;
            } else {
                z = false;
            }
            dzVar.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.i1;
            } else {
                f = 0.0f;
            }
            dzVar.s = f;
            v52 v52Var = this.i2;
            if (v52Var != null) {
                f2 = v52Var.d;
            } else {
                f2 = 0.0f;
            }
            dzVar.l = f2;
            dzVar.a(this.g4);
            if (dzVar.m) {
                float f13 = dzVar.p;
                f3 = (ul.M(78.0f) * dzVar.o) + xg4.A(fArr[1], f13, dzVar.n, f13);
            } else if (dzVar.r) {
                float f14 = fArr[0];
                f3 = xg4.A(fArr[1], f14, dzVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = dzVar.l;
            dzVar.u = xg4.A(0.0f, max, f15, max) - dzVar.t;
            dzVar.v = 1.0f - f15;
            int i5 = this.f4;
            dzVar.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            dzVar.x = z2;
            int M2 = ul.M(7.0f);
            rectF2.setEmpty();
            dzVar.z = 0.0f;
            u12 u12Var2 = this.X1;
            if (u12Var2 != null && u12Var2.getVisibility() == 0 && u12Var2.getAlpha() > 0.0f) {
                float s0 = s0(dzVar) + u12Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(u12Var2.getX() + f16, s0 + f16, (u12Var2.getX() + u12Var2.getWidth()) - f16, (s0 + u12Var2.getHeight()) - f16);
                dzVar.z = u12Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            dzVar.B = 0.0f;
            v12 v12Var = this.B2;
            if (v12Var != null) {
                u12Var = u12Var2;
                A(dzVar, v12Var, v12Var.getY(), M2, M2, v12Var.getAlpha());
            } else {
                u12Var = u12Var2;
            }
            v12 v12Var2 = this.M1;
            if (v12Var2 != null && (x12Var = this.L1) != null && x12Var.getAlpha() > 0.0f) {
                A(dzVar, v12Var2, v12Var2.getY(), M2 + x12Var.getTop() + ((int) this.Z2), 0, v12Var2.getAlpha() * x12Var.getAlpha());
            }
            v12 v12Var3 = this.Q1;
            if (v12Var3 != null) {
                if (u12Var != null && u12Var.getVisibility() == 0 && u12Var.getAlpha() != 0.0f) {
                    f11 = this.s0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    A(dzVar, v12Var3, v12Var3.getTop(), 0, 0, (f4 - f11) * v12Var3.getAlpha());
                }
            }
            ao aoVar = this.I2;
            if (aoVar != null) {
                int i6 = i2;
                A(dzVar, aoVar, aoVar.getY(), i6 == 1 ? 1 : 0, i2, aoVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            dzVar.a((int) this.a0);
            dzVar.D = Math.max(dzVar.f, dzVar.u - ul.M(f4));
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
                if (dzVar.m) {
                    f9 = dzVar.n;
                } else if (dzVar.r) {
                    f9 = dzVar.s;
                } else {
                    f9 = f4;
                }
                if (p22Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = xg4.A(f10, f5, f9, f5);
            }
            float M3 = ul.M(6.0f) + N0() + dzVar.f;
            if (!rectF2.isEmpty()) {
                M3 = xg4.A(rectF2.bottom + ul.M(5.33f), M3, dzVar.z, M3);
            }
            dzVar.E = M3;
            if (!p22Var2.l() && v52Var != null && v52Var.h && v52Var.g) {
                f6 = v52Var.d;
            } else {
                f6 = 0.0f;
            }
            dzVar.F = f6;
            if (rectF.isEmpty()) {
                M = dzVar.e;
            } else {
                M = rectF.top - ul.M(9.0f);
            }
            dzVar.G = M;
            dzVar.H = dzVar.B * f5;
            p22 p22Var4 = this.H1;
            p22 p22Var5 = this.I1;
            dzVar.a(iArr[r5]);
            dzVar.a(iArr[r17]);
            dzVar.a(dzVar.c);
            dzVar.a(dzVar.d);
            dzVar.a(dzVar.e);
            dzVar.a(dzVar.f);
            dzVar.a(dzVar.g);
            dzVar.a(dzVar.h);
            dzVar.a(dzVar.i);
            dzVar.a(dzVar.j);
            dzVar.a(fArr[r5]);
            dzVar.a(fArr[r17]);
            dzVar.a(dzVar.l);
            if (dzVar.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            dzVar.a(f7);
            dzVar.a(dzVar.n);
            dzVar.a(dzVar.o);
            dzVar.a(dzVar.p);
            dzVar.a(dzVar.q);
            if (dzVar.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            dzVar.a(f8);
            dzVar.a(dzVar.s);
            dzVar.a(dzVar.t);
            dzVar.a(dzVar.u);
            dzVar.a(dzVar.v);
            dzVar.a(dzVar.w >>> 16);
            dzVar.a(dzVar.w & 65535);
            if (dzVar.x) {
                f12 = f4;
            }
            dzVar.a(f12);
            dzVar.a(rectF2.left);
            dzVar.a(rectF2.top);
            dzVar.a(rectF2.right);
            dzVar.a(rectF2.bottom);
            dzVar.a(dzVar.z);
            dzVar.a(rectF.left);
            dzVar.a(rectF.top);
            dzVar.a(rectF.right);
            dzVar.a(rectF.bottom);
            dzVar.a(dzVar.B);
            dzVar.a(dzVar.C);
            dzVar.a(dzVar.D);
            dzVar.a(dzVar.E);
            dzVar.a(dzVar.F);
            dzVar.a(dzVar.G);
            dzVar.a(dzVar.H);
            if (p22Var4 == dzVar.M && p22Var5 == dzVar.N && dzVar.K == dzVar.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= dzVar.K) {
                        break;
                    } else if (Float.compare(dzVar.I[i7], dzVar.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = dzVar.J;
            dzVar.J = dzVar.I;
            dzVar.I = fArr2;
            dzVar.L = dzVar.K;
            dzVar.M = p22Var4;
            dzVar.N = p22Var5;
            if (z3) {
                dzVar.a++;
                this.c4 = r17;
                try {
                    H();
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
        tw3 j0 = j0();
        this.h1 = z;
        tw3 j02 = j0();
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
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).setUpdateListener(new e12(this, (byte) 4)).withEndAction(new Runnable(this) {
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
            translationY.alpha(f3).setDuration(320L).setInterpolator(n63Var).setUpdateListener(new e12(this, (byte) 0)).withEndAction(new Runnable(this) {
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
            j02.setText(um.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        ul.e3(new yr0(this, (byte) 1));
    }

    public final void U() {
        rc1 rc1Var = new rc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = rc1Var;
        rc1Var.p(new bu9(this, (byte) 14));
        k22 k22Var = this.d;
        k22Var.addView(this.G4, k22Var.indexOfChild(this.M1), n0f.e(-1, -1, 83));
        rc1 rc1Var2 = this.G4;
        rc1Var2.getAdapter().c = false;
        rc1Var2.getAdapter().d = false;
        rc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        boolean z = true;
        if (eVar instanceof gw1) {
            rc1Var2.getAdapter().n0 = false;
            gw1 gw1Var = (gw1) eVar;
            g67 adapter = rc1Var2.getAdapter();
            gw1Var.i();
            TLRPC.Chat chat = gw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            rc1Var2.getAdapter().V(gw1Var.s8);
            g67 adapter2 = rc1Var2.getAdapter();
            if (gw1Var.e == null) {
                z = false;
            }
            adapter2.f0 = z;
        } else {
            rc1Var2.getAdapter().n0 = true;
            rc1Var2.getAdapter().V(null);
            rc1Var2.getAdapter().f0 = false;
        }
        rc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, k97 k97Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (k97Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == k97Var && this.K2 == i) {
            return;
        }
        this.L2 = k97Var;
        if (k97Var != null && k97Var.A2()) {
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
            w32 w32Var = (w32) arrayList.get(size);
            if ((w32Var != this.H1 || this.N) && w32Var != this.I1) {
                arrayList.remove(size);
                w32Var.w();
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
        in0 in0Var = this.h4;
        if (in0Var.f == z) {
            xa4 xa4Var = in0Var.h;
            if (xa4Var != null && xa4Var.h) {
                return;
            }
            float f2 = in0Var.e;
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
            in0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        wd wdVar = this.E4;
        if (wdVar != null) {
            this.E4 = null;
            wdVar.dismiss();
        }
        t82 t82Var = this.s1;
        if (t82Var != null) {
            wd wdVar2 = t82Var.x1;
            if (wdVar2 != null) {
                t82Var.x1 = null;
                wdVar2.dismiss();
            }
            j51 j51Var = t82Var.w1;
            if (j51Var != null && j51Var.isShowing()) {
                j51Var.X();
                j51Var.C0();
            }
        }
        t82 t82Var2 = this.t1;
        if (t82Var2 != null) {
            wd wdVar3 = t82Var2.x1;
            if (wdVar3 != null) {
                t82Var2.x1 = null;
                wdVar3.dismiss();
            }
            j51 j51Var2 = t82Var2.w1;
            if (j51Var2 != null && j51Var2.isShowing()) {
                j51Var2.X();
                j51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().B(false, true);
        }
        vy1 vy1Var = this.m1;
        if (vy1Var != null) {
            this.m1 = null;
            vy1Var.f(false);
        }
        qy0 qy0Var = this.n1;
        if (qy0Var != null) {
            this.n1 = null;
            if (qy0Var.isShowing()) {
                qy0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        y12 y12Var = this.N1;
        if (y12Var != null) {
            ul.v1(y12Var.getEditText());
        }
        b22 b22Var = this.Y1;
        if (b22Var != null) {
            ul.v1(b22Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                ul.r(p1Var);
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
            k22 k22Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (k22Var != null) {
                i2 = k22Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(k22Var, property, ul.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, lo.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(n63.g);
            this.y.addListener(new wy(this, (byte) 0));
            yt7.e().k(yt7.l1, 512);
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
            b32 b32Var = chatAttachAlertPhotoLayout.d;
            if (b32Var.Z1 == 0 || b32Var.G0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.v1 = z;
        }
    }

    public final void Z(p22 p22Var) {
        u72 u72Var = this.w1;
        if (p22Var == u72Var) {
            u72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = u72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                u72Var.d0 = null;
            }
            u72Var.O.setAlpha(0.0f);
            u72Var.V = null;
            t72 t72Var = u72Var.M;
            ArrayList arrayList = t72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((s72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    r72 r72Var = (r72) arrayList2.get(i2);
                    zwa zwaVar = r72Var.s;
                    if (zwaVar != null) {
                        zwaVar.b(r72Var.O.z);
                        r72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            t72Var.c.clear();
            t72Var.h = new ArrayList();
            t72Var.d = new HashMap();
            t72Var.requestLayout();
            u72Var.f0();
        }
        p22Var.setVisibility(8);
        if (p22Var != this.p1) {
            ViewParent parent = p22Var.getParent();
            k22 k22Var = this.d;
            if (parent == k22Var) {
                k22Var.removeView(p22Var);
            }
        }
        p22Var.B();
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        ul.i2(fg6.M0(2131754917, "AccDescrAttachButton"));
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
        String M0 = fg6.M0(2131752080, null);
        iy0 iy0Var = this.v2;
        iy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        t7 t7Var = this.w2;
        if (t7Var != null) {
            iy0Var.setTranslationY(-ul.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof gw1) && se2.V(((gw1) eVar).e)) {
            new h41(this.y2, this.a).f(qh7.s1(this.N2).n4.s1.f(), new kz1(this, eVar, (byte) 5)).j();
        }
    }

    @Override
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            jxa jxaVar = this.R3;
            if (jxaVar != null) {
                jxaVar.d();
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
            w22Var.c = fg6.M0(2131753943, null);
            w22Var.d = new yr0(this, (byte) 2);
            w22Var.e = (byte) 3;
        } else if (this.x2 || z2) {
            iy0 iy0Var = this.v2;
            if (iy0Var != null) {
                charSequence = iy0Var.getText();
            }
            w22Var.c = charSequence;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z2) {
                w22Var.d = new yr0(this, (byte) 3);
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
            if (ChatAttachAlertPhotoLayout.u0()) {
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
                    M2 = ul.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(v12Var, property4, M2));
            } else if (this.b2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = ul.M(36.0f);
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
                ofFloat.addUpdateListener(new e12(this, (byte) 3));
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
                    M = ul.M(48.0f);
                }
                v12Var.setTranslationY(M);
            } else if (this.b2 && ((p22Var = this.H1) == null || p22Var.X())) {
                if (z) {
                    f10 = ul.M(84.0f);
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
            M1 = qh7.s1(this.N2).M1(k0());
        }
        d22Var.i(f0() + this.H1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y12Var.getLayoutParams();
        int max = Math.max(ul.M(48.0f), d22Var.l());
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
            v22Var.n(p1Var);
            return;
        }
        this.C4 = null;
        P0();
    }

    public final void d0() {
        p22 p22Var;
        if (this.E == 1) {
            dz dzVar = this.f3;
            float f = dzVar.t;
            jxa jxaVar = this.R3;
            if (jxaVar != null) {
                this.R3 = null;
                jxaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            h22 h22Var = this.Q3;
            h22Var.getClass();
            h22Var.b(this, valueOf.floatValue());
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            to1 to1Var = this.T3;
            this.T3 = null;
            if (to1Var != null) {
                to1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (p22Var = this.H1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new zk(this, p22Var, (byte) 7));
                ofFloat.addListener(new v5(this, p22Var, (byte) 15));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(n63.f);
                this.U3 = ofFloat;
                ofFloat.start();
                return;
            }
            dzVar.t = 0.0f;
            p22 p22Var2 = this.H1;
            if (p22Var2 != null) {
                p22Var2.setTranslationY(0.0f);
            }
        }
    }

    public final void d1(p22 p22Var) {
        long j = this.f2;
        p92 p92Var = this.U0;
        if (p22Var == p92Var) {
            j = p92Var.L;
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
        if (i != yt7.V0 && i != yt7.b5 && i != yt7.H1) {
            if (i == yt7.k5) {
                this.L0 = qh7.s1(uic.t0).H0();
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
        if (!this.H1.x() && !this.N) {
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
            nvb nvbVar = this.a;
            if (!z2 && eVar != null && this.H1.getSelectedItemsCount() > 0 && !this.G0) {
                if (!this.D4) {
                    this.D4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, eVar.getParentActivity());
                    String M0 = fg6.M0(2131751357, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131751358, null);
                    alertDialog$Builder.j(fg6.M0(2131751364, null), new d12(this, (byte) 0));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), new d12(this, (byte) 3));
                    wdVar.setOnCancelListener(new gt0(this, (byte) 3));
                    wdVar.O = new o1(this, (byte) 14);
                    this.E4 = wdVar;
                    wdVar.show();
                    TextView textView = (TextView) wdVar.f(-1);
                    if (textView != null) {
                        qwb.X(textView, svb.q7, nvbVar);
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
                    p22Var2.x();
                }
                i++;
            }
            ul.q3(this, qo2.o(svb.w0(svb.a7, nvbVar), 0), true, new d12(this, (byte) 14));
            if (eVar != null) {
                ul.n3(this, eVar.isLightStatusBar());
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
                    ul.e3(new kz1(this, editTextBoldCursor, (byte) 6));
                }
            } else if (i > 0) {
                ul.f3(new vt1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.A2 = false;
            }
        }
    }

    public final void e1(p22 p22Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        h72 h72Var;
        h72 h72Var2;
        w32 w32Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        if (this.z2 == null && this.I1 == null && this.V1 == null) {
            p22 p22Var2 = this.H1;
            if (p22Var2 == p22Var) {
                p22Var2.V();
                return;
            }
            t82 t82Var = this.t1;
            e eVar = this.k1;
            if (p22Var == t82Var && !uic.h(this.N2).p()) {
                new tr8(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.w0.a(z2, z);
            this.y0.h(Long.valueOf(j), z);
            this.H2 = false;
            this.F2 = false;
            this.J2 = 0.0f;
            this.I2.setVisibility(8);
            RadialProgressView radialProgressView = this.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            v12 v12Var = this.B2;
            v12Var.setAlpha(1.0f);
            v12Var.setTranslationY(this.J2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.G1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((w32) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            this.f2 = j;
            w12 w12Var = this.C2;
            int childCount = w12Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = w12Var.getChildAt(i6);
                if (childAt instanceof r22) {
                    ((r22) childAt).b(true);
                } else if (childAt instanceof q22) {
                    ((q22) childAt).a(true);
                }
            }
            this.I1 = p22Var;
            ata ataVar = this.h2;
            if (ataVar != null) {
                ataVar.w(false);
            }
            v52 v52Var = this.i2;
            if (v52Var.d == 0.0f) {
                p1(this.I1);
            }
            if (this.I1.r() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (v52Var.g != z3) {
                v52Var.g = z3;
                v52Var.a();
            }
            S();
            this.H1.C();
            p22 p22Var3 = this.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (p22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            this.I1.T(this.H1);
            this.I1.setVisibility(0);
            B(this.I1);
            K();
            if (p22Var.getParent() != null) {
                this.d.removeView(this.I1);
            }
            int indexOfChild = this.d.indexOfChild(this.H1);
            if (this.I1.getParent() != this.d) {
                O0(this.I1);
                k22 k22Var = this.d;
                p22 p22Var4 = this.I1;
                if (p22Var4 != this.u1) {
                    indexOfChild++;
                }
                k22Var.addView(p22Var4, indexOfChild, n0f.c(-1.0f, -1));
            }
            yr0 yr0Var = new yr0(this, (byte) 7);
            p22 p22Var5 = this.H1;
            boolean z4 = p22Var5 instanceof u72;
            h22 h22Var = this.j1;
            if (!z4 && !(this.I1 instanceof u72)) {
                if (z) {
                    AnimatorSet animatorSet = this.p2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.p2 = null;
                    }
                    this.S0 = false;
                    if (v52Var.f) {
                        v52Var.f = false;
                        this.u0.a(false, true);
                        if (this.b2 && this.M1.getTag() == null) {
                            v12Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            ul.n3(this, eVar.isLightStatusBar());
                        }
                    }
                    T();
                    dz dzVar = this.f3;
                    dzVar.p = Math.max(dzVar.k[0], 0.0f);
                    dzVar.q = dzVar.u;
                    dzVar.n = 0.0f;
                    dzVar.o = 0.0f;
                    dzVar.m = true;
                    this.I1.setAlpha(0.0f);
                    p22 p22Var6 = this.H1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(this.H1, h22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(v52Var, v52.i, v52Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(n63.f);
                    animatorSet2.addListener(new g22(this, dzVar, yr0Var, p22Var6, (byte) 0));
                    this.z2 = animatorSet2;
                    p22 p22Var7 = this.H1;
                    h22Var.getClass();
                    h22Var.b(p22Var7, 0.0f);
                    animatorSet2.start();
                } else {
                    p22Var5.setAlpha(0.0f);
                    yr0Var.run();
                    u1();
                    this.d.invalidate();
                }
            } else {
                int max = Math.max(this.I1.getWidth(), this.H1.getWidth());
                p22 p22Var8 = this.I1;
                if (p22Var8 instanceof u72) {
                    p22Var8.setTranslationX(max);
                    p22 p22Var9 = this.H1;
                    if ((p22Var9 instanceof ChatAttachAlertPhotoLayout) && (h72Var2 = ((ChatAttachAlertPhotoLayout) p22Var9).e0) != null) {
                        h72Var2.setVisibility(4);
                    }
                } else {
                    this.H1.setTranslationX(-max);
                    p22 p22Var10 = this.I1;
                    if (p22Var10 == chatAttachAlertPhotoLayout && (h72Var = ((ChatAttachAlertPhotoLayout) p22Var10).e0) != null) {
                        h72Var.setVisibility(0);
                    }
                }
                this.I1.setAlpha(1.0f);
                this.H1.setAlpha(1.0f);
                p22 p22Var11 = this.H1;
                if (z) {
                    h22Var.getClass();
                    h22Var.b(p22Var11, 0.0f);
                    this.d.getViewTreeObserver().addOnPreDrawListener(new zg1(this, p22Var, yr0Var, (byte) 1));
                } else {
                    p22Var11.D(1.0f);
                    this.I1.D(1.0f);
                    this.H1.u();
                    this.I1.u();
                    this.d.invalidate();
                    p22 p22Var12 = this.H1;
                    h22Var.getClass();
                    h22Var.b(p22Var12, 1.0f);
                    yr0Var.run();
                }
            }
            a aVar = this.g2;
            if (aVar != null) {
                boolean z5 = p22Var instanceof w32;
                if (z5) {
                    w32Var = (w32) p22Var;
                } else {
                    w32Var = null;
                }
                if (w32Var != null && w32Var.i0) {
                    int customActionBarColorKey = w32Var.getCustomActionBarColorKey();
                    nvb nvbVar = this.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = svb.w0(customActionBarColorKey, nvbVar);
                    } else {
                        customActionBarBackground = w32Var.getCustomActionBarBackground();
                    }
                    boolean z6 = w32Var.l0;
                    this.b1 = z6;
                    this.m3 = customActionBarBackground;
                    this.l3 = true;
                    vw0 vw0Var = new vw0();
                    if (z6) {
                        i2 = customActionBarBackground;
                    } else {
                        i2 = 0;
                    }
                    vw0Var.c(vw0Var.a, i2, nvbVar);
                    if (z6) {
                        i3 = customActionBarBackground;
                    } else {
                        i3 = 0;
                    }
                    vw0Var.c(vw0Var.b, i3, nvbVar);
                    aVar.updateColors();
                    vw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (ataVar != null) {
                        int a = vw0Var.a(svb.G6);
                        ataVar.setTitleColor(a);
                        i = 0;
                        ataVar.d0(a, false);
                        ataVar.c0(vw0Var.a(svb.u8), false);
                        ataVar.h0();
                    } else {
                        i = 0;
                    }
                    N(customActionBarBackground);
                } else {
                    i = 0;
                    if (this.l3) {
                        this.l3 = false;
                        this.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        v1();
                        B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = ul.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = ul.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final int f0() {
        o97 o97Var;
        m97 m97Var;
        e eVar = this.k1;
        if (!(eVar instanceof gw1) || (o97Var = ((gw1) eVar).x5) == null || (m97Var = o97Var.b) == null) {
            return 0;
        }
        return m97Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        b32 b32Var;
        if (this.s1 == null) {
            b32Var = this;
            t82 t82Var = new t82(b32Var, getContext(), false, this.a, bool);
            b32Var.s1 = t82Var;
            b32Var.F1[1] = t82Var;
            t82Var.setDelegate(new d12(b32Var, (byte) 18));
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
        ao aoVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr == null && (v12Var = this.M1) != null && (v12Var2 = this.Q1) != null && (v12Var3 = this.B2) != null && (aoVar = this.I2) != null && (radialProgressView = this.G2) != null) {
            View[] viewArr2 = {v12Var, v12Var2, v12Var3, aoVar, radialProgressView};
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
        ArrayList<swb> themeDescriptions;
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
                arrayList.add(new swb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.i5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).e;
        }
        return qh7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.v3 = false;
        p22 p22Var = this.u3;
        if (p22Var != null) {
            this.u3 = null;
            p22Var.G();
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
        this.u3.H(z);
    }

    public final float i0() {
        v12 v12Var = this.M1;
        float alpha = 1.0f - v12Var.getAlpha();
        return v12Var.getMeasuredHeight() - (alpha * (v12Var.getMeasuredHeight() - ul.M(84.0f)));
    }

    public final void i1() {
        p22 p22Var;
        int i;
        int i2;
        if (this.N1 != null && this.Y1 != null && (p22Var = this.H1) != null) {
            boolean z = true;
            if (p22Var.getOwnEmojiPanelView() != null) {
                if (this.H1.p()) {
                    i2 = this.H1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                tw3 j0 = j0();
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
            uy uyVar = this.H;
            if (i2 > 0) {
                this.q3 = false;
                if (uyVar.w != i2 || uyVar.s == 1 || this.r3) {
                    this.r3 = false;
                    uyVar.g(i2);
                    t0(r0());
                }
            } else if (uyVar.w != 0 && !this.r3) {
                this.r3 = true;
                if (!this.q3 || this.G) {
                    z = false;
                }
                uyVar.i(z);
            }
        }
    }

    public final tw3 j0() {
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
                        i = svb.ih;
                    } else {
                        i = svb.h5;
                    }
                    if (qo2.h(svb.w0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ul.n3(this, z3);
                } else {
                    ul.n3(this, eVar.isLightStatusBar());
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
                in inVar = v52.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(v52Var, inVar, f2));
                this.p2.playTogether(arrayList);
                this.p2.addListener(new a8((byte) 15, this, z));
                this.p2.setInterpolator(n63.g);
                this.p2.setDuration(220L);
                this.p2.start();
                return;
            }
            if (z && this.b2 && ((p22Var = this.H1) == null || p22Var.X())) {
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
        int N0 = N0() + ul.M(7.0f);
        if (this.h1 && (u12Var = this.X1) != null && u12Var.getVisibility() == 0 && u12Var.getAlpha() > 0.0f) {
            return ul.W1(u12Var.getAlpha(), N0, u12Var.getMeasuredHeight() + ul.M(11.0f) + ul.M(1.0f) + m0());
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
                    chatAttachAlertPhotoLayout.k0();
                }
            }
        }
        R();
    }

    public final int m0() {
        return (ul.M(6.0f) + (ul.M(23.0f) + ((N0() / 2) - ul.M(1.0f)))) - ul.M(11.0f);
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.m1(int):void");
    }

    public final jta n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            jta jtaVar = new jta(getContext());
            this.k2 = jtaVar;
            this.d.addView(jtaVar, n0f.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        tw3 tw3Var;
        w44 w44Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                tw3Var = this.N1;
            } else {
                tw3Var = this.Y1;
            }
            if (tw3Var != null) {
                w44Var = tw3Var.getEmojiView();
            } else {
                w44Var = null;
            }
            if (w44Var != null && w44Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.T.e) {
                    max = height - w44Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - w44Var.getTop());
                }
                if (w44Var.getTranslationY() != max) {
                    w44Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0(p22 p22Var) {
        int q0 = (q0() + p22Var.getButtonsHideOffset()) - ul.M(13.0f);
        if (p22Var == this.p1) {
            return Math.min(q0, l0());
        }
        return q0;
    }

    public final void o1() {
        z25 z25Var = this.d1;
        if (z25Var != null) {
            z25Var.updateColors();
            z25Var.invalidateSelf();
        }
        z25 z25Var2 = this.c1;
        if (z25Var2 != null) {
            z25Var2.updateColors();
            z25Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i < arrayList.size()) {
                ((z25) arrayList.get(i)).updateColors();
                ((z25) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        ata ataVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.j2 || (ataVar = this.h2) == null || !ataVar.R()) {
            a aVar = this.g2;
            if (aVar.o0) {
                aVar.s(true);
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
            ul.n3(this, eVar.isLightStatusBar());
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
        nvb nvbVar = this.a;
        if (z) {
            return svb.w0(svb.ih, nvbVar);
        }
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            mb6 mb6Var = (mb6) it.next();
            long longValue = ((Long) mb6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += mb6Var.c();
            }
        }
        float a = t1f.a(f, 0.0f, 1.0f);
        int w0 = svb.w0(svb.h5, nvbVar);
        if (o) {
            i = svb.a7;
        } else {
            i = svb.i5;
        }
        return qo2.f(a, w0, svb.w0(i, nvbVar));
    }

    public final void p1(p22 p22Var) {
        boolean z;
        ata ataVar;
        if (p22Var != null && !p22Var.a0()) {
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
            if (!z && (ataVar = this.h2) != null) {
                ataVar.w(false);
            }
            this.g2.invalidate();
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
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
            int A = f10.A(11.0f, i2, currentItemTop);
            p22 p22Var3 = this.H1;
            if (p22Var3 == p22Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((p22Var3 instanceof u72) || (this.I1 instanceof u72)) {
                Object obj = this.z2;
                if ((obj instanceof jxa) && ((jxa) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.f3.b;
            if (iArr[c] != A || z) {
                iArr[c] = A;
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

    @Override
    public final void r() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.r():void");
    }

    public final int r0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return Math.max(i, this.H.w);
    }

    public final void r1(boolean z) {
        gm7 gm7Var;
        if (this.p1 != null && (gm7Var = this.r2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.h0();
            gm7Var.e = z2;
            if (!z) {
                gm7Var.f.a(z2);
            }
            gm7Var.invalidateSelf();
            E(true);
        }
    }

    public final float s0(dz dzVar) {
        int N0 = N0();
        float M = N0 - ((N0 - ul.M(46.0f)) / 2.0f);
        return Math.max(M, (dzVar.u - this.X1.getTop()) + ul.T1(ul.W1(this.g4, ul.M(13.0f), m0()) + ul.M(9.0f), M - ul.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        p22 p22Var = this.p1;
        if (z) {
            if (!this.N0) {
                return;
            }
            if (this.w1 == null) {
                Context context = getContext();
                nvb nvbVar = this.z0;
                if (nvbVar == null) {
                    nvbVar = this.a;
                }
                ?? p22Var2 = new p22(this, nvbVar, context);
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
                p22Var2.J = nvbVar;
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
                int i = svb.j5;
                nvb nvbVar2 = p22Var2.c;
                qwb.X(textView, i, nvbVar2);
                textView.setText(fg6.M0(2131753943, null));
                textView.setTypeface(ul.o());
                textView.setCompoundDrawablePadding(ul.M(4.0f));
                textView.setPadding(0, 0, ul.M(10.0f), 0);
                textView.setAlpha(0.0f);
                xu xuVar = new xu(p22Var2, context, nvbVar2, (byte) 10);
                p22Var2.K = xuVar;
                xuVar.setAdapter(new bs(p22Var2, (byte) 3));
                l96 l96Var = new l96(1, false);
                p22Var2.L = l96Var;
                xuVar.setLayoutManager(l96Var);
                xuVar.setClipChildren(false);
                xuVar.setClipToPadding(false);
                xuVar.setOverScrollMode(2);
                xuVar.setVerticalScrollBarEnabled(false);
                t72 t72Var = new t72(p22Var2, context);
                p22Var2.M = t72Var;
                t72Var.setClipToPadding(true);
                t72Var.setClipChildren(true);
                p22Var2.addView(xuVar, n0f.c(-1.0f, -1));
                p22Var2.setBlur3Capture(xuVar);
                p22Var2.e0 = b32Var.p1;
                t72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p22Var2.e0;
                t72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                t72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                t72Var.c();
                UndoView undoView = new UndoView(context, null, false, b32Var.z0);
                p22Var2.N = undoView;
                undoView.setEnterOffsetMargin(ul.M(32.0f));
                p22Var2.addView(undoView, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                p22Var2.c0 = context.getResources().getDrawable(2131232573);
                this.w1 = p22Var2;
                p22Var2.bringToFront();
            }
            p22 p22Var3 = this.H1;
            u72 u72Var = this.w1;
            if (p22Var3 != u72Var) {
                p22Var = u72Var;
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
        E(true);
        G();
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
            if (p22Var2 == null || (!(p22Var instanceof u72) && !(p22Var2 instanceof u72))) {
                this.Z3 = q0();
                if (this.E3 == null) {
                    if (to9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        tw3 j0;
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
        ata ataVar = this.h2;
        if (ataVar == null) {
            return;
        }
        boolean z = this.h3;
        if (z) {
            i = svb.Wg;
        } else {
            i = svb.j5;
        }
        nvb nvbVar = this.a;
        int w0 = svb.w0(i, nvbVar);
        ataVar.setTitleColor(w0);
        ataVar.d0(w0, false);
        if (z) {
            i2 = svb.Xg;
        } else {
            i2 = svb.I5;
        }
        ataVar.c0(svb.w0(i2, nvbVar), false);
        ataVar.updateColors();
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
        if (i > ul.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final boolean y0(View view) {
        p22 p22Var = this.H1;
        if (r0() > this.T.e && this.I1 == null && I(p22Var) && p22Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public b32(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
