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
public class j22 extends jy implements jr7, tx0, z94 {
    public final hn A0;
    public q42 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final hn B0;
    public w82 B1;
    public final d12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public c52 C1;
    public final e12 C2;
    public int C3;
    public p1 C4;
    public final gc D0;
    public boolean D1;
    public final b86 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final c22 E2;
    public RecyclerView E3;
    public hd E4;
    public final gc F0;
    public final x12[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public zb1 G4;
    public boolean H0;
    public x12 H1;
    public boolean H2;
    public int H3;
    public final y05 H4;
    public boolean I0;
    public x12 I1;
    public final hn I2;
    public int I3;
    public final c25 I4;
    public int J0;
    public final ul0 J1;
    public float J2;
    public RecyclerView J3;
    public final e25 J4;
    public c K0;
    public final ul0 K1;
    public int K2;
    public final y K3;
    public final wl0 K4;
    public int L0;
    public final f12 L1;
    public a87 L2;
    public boolean L3;
    public final xr0 L4;
    public int M0;
    public final d12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final g12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final dl1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final d12 Q1;
    public boolean Q2;
    public final p12 Q3;
    public xq5 R0;
    public final l12 R1;
    public boolean R2;
    public tua R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final o38 T0;
    public final RectF T1;
    public boolean T2;
    public co1 T3;
    public x82 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public zq5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final c12 X1;
    public boolean X2;
    public boolean X3;
    public f42 Y0;
    public final j12 Y1;
    public boolean Y2;
    public int Y3;
    public q22 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public ig0 a2;
    public float a3;
    public final rs1 a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final xx b4;
    public final q15 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final q15 d1;
    public boolean d2;
    public d22 d3;
    public final Paint d4;
    public final b12 e1;
    public final float e2;
    public p72 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final ky f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final kqa h2;
    public final boolean h3;
    public final qm0 h4;
    public float i1;
    public final d52 i2;
    public boolean i3;
    public boolean i4;
    public final p12 j1;
    public boolean j2;
    public final ArrayList j3;
    public x12 j4;
    public final e k1;
    public tqa k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final rqa l2;
    public boolean l3;
    public Runnable l4;
    public dy1 m1;
    public final rqa m2;
    public int m3;
    public byte m4;
    public yx0 n1;
    public final rqa n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final rqa o2;
    public final f22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public w32 q1;
    public final r7 q2;
    public boolean q3;
    public boolean q4;
    public t22 r1;
    public final zk7 r2;
    public boolean r3;
    public float r4;
    public final qm0 s0;
    public b82 s1;
    public final r7 s2;
    public boolean s3;
    public boolean s4;
    public final qm0 t0;
    public b82 t1;
    public lj5 t2;
    public final gr0 t3;
    public boolean t4;
    public final qm0 u0;
    public p52 u1;
    public final r7 u2;
    public x12 u3;
    public boolean u4;
    public final qm0 v0;
    public p42 v1;
    public final qx0 v2;
    public boolean v3;
    public n52 v4;
    public final qm0 w0;
    public c72 w1;
    public final r7 w2;
    public int w3;
    public boolean w4;
    public final qm0 x0;
    public h32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final qf9 y0;
    public g82 y1;
    public final s12 y2;
    public boolean y3;
    public File y4;
    public mv1 z0;
    public q42 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public j22(Context context, e eVar, boolean z, boolean z2, boolean z3, final ysb ysbVar) {
        super(context, ysbVar);
        c25 c25Var;
        wl0 wl0Var;
        wl0 wl0Var2;
        h25 h25Var;
        h25 h25Var2;
        y05 y05Var;
        boolean z4;
        int i;
        int i2;
        hq hqVar;
        int M;
        q53 q53Var = q53.h;
        this.s0 = new qm0(0, this, q53Var, 380L, false);
        this.t0 = new qm0(1, this, q53Var, 380L, false);
        this.u0 = new qm0(2, this, q53Var, 380L, false);
        this.v0 = new qm0(3, this, q53Var, 380L, false);
        this.w0 = new qm0(4, this, q53Var, 380L, true);
        this.x0 = new qm0(5, this, q53Var, 320L, false);
        qf9 qf9Var = new qf9(new l02(this, (byte) 1), q53Var, 380L);
        this.y0 = qf9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new p12(this, (byte) 0);
        this.o1 = false;
        x12[] x12VarArr = new x12[14];
        this.F1 = x12VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        tr9 tr9Var = new tr9(this, (byte) 19);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = bgc.t0;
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
        this.c3 = gl.M(85.0f);
        this.f3 = new ky();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new Object();
        this.t3 = new gr0(this, (byte) 4);
        this.z3 = 1.0f;
        red redVar = new red(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new dl1(this, (byte) 2);
        this.Q3 = new p12(this, (byte) 1);
        this.Y3 = Integer.MAX_VALUE;
        this.Z3 = Integer.MIN_VALUE;
        this.a4 = new rs1(this, (byte) 1);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new qm0(6, this, q53.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        e25 e25Var = new e25();
        this.J4 = e25Var;
        e25Var.a(ctb.v0(ctb.d6, this.a));
        this.e.G.add(new i15(e25Var, new l02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && vja.f()) {
            y05 y05Var2 = new y05();
            this.H4 = y05Var2;
            h25 h25Var3 = new h25(e25Var);
            h25Var3.f = e25Var;
            h25Var3.h = y05Var2.d(2);
            h25 h25Var4 = new h25(null);
            h25Var4.f = e25Var;
            h25Var4.h = y05Var2.d(3);
            c25Var = y05Var2.d(1);
            this.I4 = c25Var;
            wl0Var = new wl0(h25Var3, h25Var4, e25Var);
            this.K4 = wl0Var;
            wl0Var.k = true;
            if (mb6.e(262144)) {
                M = gl.M(8.0f);
            } else {
                M = gl.M(48.0f);
            }
            wl0Var.d = M;
            wl0Var.e = M;
            wl0Var2 = new wl0(h25Var4, h25Var4, e25Var);
            y05Var = y05Var2;
            wl0Var2.k = true;
            int M2 = gl.M(48.0f);
            wl0Var2.d = M2;
            wl0Var2.e = M2;
            h25Var = h25Var4;
            h25Var2 = h25Var3;
        } else {
            this.H4 = null;
            c25Var = g25.a;
            this.I4 = c25Var;
            wl0Var = new wl0(e25Var, e25Var, e25Var);
            this.K4 = wl0Var;
            wl0Var2 = new wl0(e25Var, e25Var, e25Var);
            h25Var = null;
            h25Var2 = null;
            y05Var = null;
        }
        c25 c25Var2 = c25Var;
        this.L4 = new xr0(this, (byte) 3);
        this.b4 = new xx(this.s, this.r);
        this.f4 = ctb.v0(ctb.h5, this.a);
        this.h3 = z;
        if ((eVar instanceof ov1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.l1 = z4;
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        nr7.f(i3).b(this, nr7.T0);
        nr7.f(i3).b(this, nr7.Z4);
        nr7.f(i3).b(this, nr7.i5);
        nr7.f(i3).b(this, nr7.F1);
        arrayList.add(rect);
        s12 s12Var = new s12(this, context);
        this.y2 = s12Var;
        s12Var.setDelegate(new t12(this));
        this.d = s12Var;
        s12Var.addOnAttachStateChangeListener(new wc(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        s12 s12Var2 = this.d;
        int i4 = this.w;
        s12Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, ysbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(gl.M(46.0f));
        aVar.setBackButtonDrawable(new qd0(false));
        int i5 = ctb.j5;
        aub.l(aVar, 1, i5, ysbVar);
        h25 h25Var5 = h25Var;
        int i6 = ctb.I5;
        aub.l(aVar, 3, i6, ysbVar);
        aub.l(aVar, 5, i5, ysbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new u12(this, (byte) 0));
        kqa kqaVar = new kqa(context, ysbVar);
        this.h2 = kqaVar;
        wl0 wl0Var3 = wl0Var;
        kqaVar.setBackButtonDrawable(new qd0(false));
        kqaVar.setTitleGlass(true);
        kqaVar.setAlpha(0.0f);
        kqaVar.setVisibility(4);
        kqaVar.setMenuOverlayProvider(new ig0(this, (byte) 1));
        this.i2 = new d52(aVar, kqaVar, tr9Var);
        kqaVar.setActionBarMenuOnItemClick(new u12(this, (byte) 1));
        rqa a = kqaVar.F().a(-100, 2131231250);
        this.l2 = a;
        a.setContentDescription(ve6.M0(2131754834, null));
        a.Y(false, false);
        qqa menu = kqaVar.getMenu();
        zk7 zk7Var = new zk7();
        this.r2 = zk7Var;
        menu.getClass();
        rqa b = menu.b(-101, 0, null, zk7Var, gl.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(ve6.M0(2131754834, null));
        b.Y(false, false);
        rqa a2 = kqaVar.getMenu().a(-102, 2131232505);
        this.n2 = a2;
        a2.setContentDescription(ve6.M0(2131745556, null));
        a2.Y(false, false);
        rqa a3 = kqaVar.getMenu().a(-103, 2131231250);
        this.o2 = a3;
        a3.setContentDescription(ve6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        wl0 wl0Var4 = wl0Var2;
        r7 r7Var = new r7(context, null, 0, ctb.v0(i5, this.a), false, ysbVar);
        this.q2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(2131231250);
        r7Var.setContentDescription(ve6.M0(2131754834, null));
        r7Var.setVisibility(4);
        r7Var.setAlpha(0.0f);
        r7Var.setScaleX(0.6f);
        r7Var.setScaleY(0.6f);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new l02(this, (byte) 11));
        r7Var.setAdditionalYOffset(gl.M(72.0f));
        r7Var.setTranslationX(gl.M(1.0f));
        rf0 f0 = ctb.f0(ctb.v0(i6, this.a), 6, -1);
        wtb M3 = aub.M(i6);
        r7Var.setBackground(f0);
        aub.j(r7Var, f0, null, M3, ysbVar);
        r7 r7Var2 = new r7(context, null, 0, ctb.v0(i5, this.a), false, ysbVar);
        this.s2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(new zk7());
        r7Var2.setContentDescription(ve6.M0(2131754834, null));
        r7Var2.setVisibility(8);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setAdditionalYOffset(gl.M(72.0f));
        r7Var2.setTranslationX(-gl.M(3.0f));
        rf0 f02 = ctb.f0(ctb.v0(i6, this.a), 6, -1);
        wtb M4 = aub.M(i6);
        r7Var2.setBackground(f02);
        aub.j(r7Var2, f02, null, M4, ysbVar);
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final j22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e32 e32Var;
                int i7;
                byte b2 = r2;
                j22 j22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = j22Var.h1;
                        if (!z5) {
                            j22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = j22Var.h1;
                        if (z6) {
                            j22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        j22Var.H0();
                        return;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof sr6) {
                                        sr6 sr6Var = (sr6) entry.getValue();
                                        if (sr6Var.d()) {
                                            sr6Var.O = Boolean.valueOf(h0);
                                            for (int i8 = 0; i8 < chatAttachAlertPhotoLayout.Q.getChildCount(); i8++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i8);
                                                if (childAt instanceof mc8) {
                                                    mc8 mc8Var = (mc8) childAt;
                                                    if (mc8Var.getPhotoEntry() == sr6Var) {
                                                        mc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                vja.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            j22Var.r1(true);
                            rqa rqaVar = j22Var.m2;
                            kqa kqaVar2 = j22Var.h2;
                            lj5 lj5Var = j22Var.t2;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                            }
                            lj5 lj5Var2 = new lj5(j22Var.getContext(), 1);
                            j22Var.t2 = lj5Var2;
                            if (!h0) {
                                i7 = 2131748578;
                            } else {
                                i7 = 2131748579;
                            }
                            lj5Var2.u(gl.T2(ve6.M0(i7, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((rqaVar.getWidth() / 2.0f) + (rqaVar.getX() + (kqaVar2.getMenu().getTranslationX() + kqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((kqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            lj5 lj5Var3 = j22Var.t2;
                            lj5Var3.r0 = new sy1(j22Var, lj5Var2, (byte) 4);
                            j22Var.d.addView(lj5Var3, uxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            r7 r7Var3 = new r7(context, null, 0, ctb.v0(i5, this.a), false, ysbVar);
            this.u2 = r7Var3;
            r7Var3.setLongClickEnabled(false);
            r7Var3.setIcon(2131232505);
            r7Var3.setContentDescription(ve6.M0(2131745556, null));
            r7Var3.setVisibility(4);
            r7Var3.setAlpha(0.0f);
            r7Var3.setTranslationX(-gl.M(42.0f));
            rf0 f03 = ctb.f0(ctb.v0(i6, this.a), 6, -1);
            wtb M5 = aub.M(i6);
            r7Var3.setBackground(f03);
            aub.j(r7Var3, f03, null, M5, ysbVar);
            r7Var3.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        r7 r7Var4 = new r7(context, null, 0, ctb.v0(i, this.a), false, ysbVar);
        this.w2 = r7Var4;
        r7Var4.setLongClickEnabled(false);
        r7Var4.setIcon(2131231250);
        r7Var4.setContentDescription(ve6.M0(2131754834, null));
        r7Var4.setVisibility(8);
        rf0 f04 = ctb.f0(ctb.v0(i6, this.a), 3, -1);
        wtb M6 = aub.M(i6);
        r7Var4.setBackground(f04);
        aub.j(r7Var4, f04, null, M6, ysbVar);
        r7Var4.e(1, 2131232052, ve6.M0(2131744526, null)).setOnClickListener(new View.OnClickListener(this) {
            public final j22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ov1 ov1Var;
                byte b2 = r3;
                ysb ysbVar2 = ysbVar;
                final j22 j22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        j22Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = j22Var.k1;
                        r0.T1(null, eVar2, ysbVar2);
                        PhotoViewer.r0().U1(j22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i7 = j22Var.W2;
                        boolean z7 = j22Var.X2;
                        r02.h = i7;
                        r02.n = z7;
                        if (!j22Var.d3.x()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            j22Var.j(j22Var.b.findFocus());
                        }
                        File w = cdb.w(j22Var.N2, "webp");
                        Point point = gl.q;
                        int i8 = point.x;
                        int i9 = point.y;
                        if (i8 > 1080 || i9 > 1080) {
                            float min = Math.min(i8, i9) / 1080.0f;
                            i8 = (int) (i8 * min);
                            i9 = (int) (i9 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ae4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        sr6 sr6Var = new sr6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(sr6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        a12 a12Var = new a12(j22Var, sr6Var);
                        if (eVar2 instanceof ov1) {
                            ov1Var = (ov1) eVar2;
                        } else {
                            ov1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, a12Var, ov1Var);
                        if (j22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, j22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        g12 g12Var = j22Var.N1;
                        if (g12Var != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(j22Var.getContext(), ysbVar2);
                            b1Var.k1(g12Var.getText());
                            b1Var.a2 = new shc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            j12 j12Var = j22Var2.Y1;
                                            j12Var.setText(charSequence);
                                            j12Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            g12 g12Var2 = j22Var2.N1;
                                            g12Var2.setText(charSequence);
                                            g12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = j22Var.a1;
                            if (j22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new s02(j22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        j12 j12Var = j22Var.Y1;
                        if (j12Var != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(j22Var.getContext(), ysbVar2);
                            b1Var2.k1(j12Var.getText());
                            b1Var2.a2 = new shc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            j12 j12Var2 = j22Var2.Y1;
                                            j12Var2.setText(charSequence);
                                            j12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            g12 g12Var2 = j22Var2.N1;
                                            g12Var2.setText(charSequence);
                                            g12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = j22Var.a1;
                            if (j22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new s02(j22Var, (byte) 0));
                            b1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        r7Var4.setMenuYOffset(gl.M(-12.0f));
        r7Var4.setAdditionalXOffset(gl.M(12.0f));
        qx0 qx0Var = new qx0((byte) 2, context, this);
        this.v2 = qx0Var;
        qx0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, ysbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        x12VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, uxe.c(-1.0f, -1));
        b12 b12Var = new b12(this, context, (byte) 0);
        this.e1 = b12Var;
        this.d.addView(b12Var, uxe.g());
        c12 c12Var = new c12(context);
        this.X1 = c12Var;
        this.d.addView(c12Var, uxe.e(-1, -2, 55));
        this.d.addView(aVar, uxe.c(-2.0f, -1));
        this.d.addView(kqaVar, uxe.c(-2.0f, -1));
        d12 d12Var = new d12(this, context, (byte) 0);
        this.B2 = d12Var;
        e12 e12Var = new e12(this, context);
        this.C2 = e12Var;
        e12Var.setClipChildren(true);
        e12Var.setClipToPadding(false);
        c22 c22Var = new c22(this, context);
        this.E2 = c22Var;
        e12Var.setAdapter(c22Var);
        b86 b86Var = new b86(0, false);
        this.D2 = b86Var;
        e12Var.setLayoutManager(b86Var);
        e12Var.setVerticalScrollBarEnabled(false);
        e12Var.setHorizontalScrollBarEnabled(false);
        e12Var.setItemAnimator(null);
        e12Var.setLayoutAnimation(null);
        aub.l(e12Var, 21, ctb.A5, ysbVar);
        e12Var.z2 = true;
        e12Var.setOverScrollMode(2);
        k15 k15Var = this.e;
        wl0Var3.j = k15Var;
        wl0Var4.j = k15Var;
        h25 h25Var6 = h25Var2;
        q15 a4 = pg0.a(k15Var, c25Var2, e25Var, b12Var);
        this.c1 = a4;
        q15 c = pg0.c(this.e, c25Var2, e25Var, b12Var, gl.M(72.0f), gl.M(96.0f), gl.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        ul0 c2 = wl0Var3.c(d12Var, hzd.g(ysbVar), false);
        c2.s(gl.M(28.0f));
        c2.r(gl.M(7.0f));
        d12Var.setBackground(c2);
        e12Var.setPadding(gl.M(11.0f), gl.M(11.0f), gl.M(11.0f), gl.M(11.0f));
        e12Var.setClipToOutline(true);
        xi xiVar = bnc.a;
        e12Var.setOutlineProvider(new zmc(gl.M(11.0f), gl.M(28.0f)));
        e12Var.setImportantForAccessibility(1);
        d12Var.addView(e12Var, uxe.g());
        this.d.addView(d12Var, uxe.e(-1, 70, 81));
        e12Var.setOnItemClickListener(new l0(this, ysbVar, (byte) 8));
        e12Var.setOnItemLongClickListener(new l02(this, (byte) 2));
        hn hnVar = new hn(context, true, false, true);
        this.I2 = hnVar;
        hnVar.setVisibility(8);
        hnVar.setAlpha(0.0f);
        hnVar.setGravity(17);
        hnVar.setTypeface(gl.o());
        int M7 = gl.M(16.0f);
        hnVar.setPadding(M7, 0, M7, 0);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setOnClickListener(new View.OnClickListener(this) {
            public final j22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e32 e32Var;
                int i7;
                byte b2 = r2;
                j22 j22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = j22Var.h1;
                        if (!z5) {
                            j22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = j22Var.h1;
                        if (z6) {
                            j22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        j22Var.H0();
                        return;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof sr6) {
                                        sr6 sr6Var = (sr6) entry.getValue();
                                        if (sr6Var.d()) {
                                            sr6Var.O = Boolean.valueOf(h0);
                                            for (int i8 = 0; i8 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i8++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i8);
                                                if (childAt instanceof mc8) {
                                                    mc8 mc8Var = (mc8) childAt;
                                                    if (mc8Var.getPhotoEntry() == sr6Var) {
                                                        mc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                vja.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            j22Var.r1(true);
                            rqa rqaVar = j22Var.m2;
                            kqa kqaVar2 = j22Var.h2;
                            lj5 lj5Var = j22Var.t2;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                            }
                            lj5 lj5Var2 = new lj5(j22Var.getContext(), 1);
                            j22Var.t2 = lj5Var2;
                            if (!h0) {
                                i7 = 2131748578;
                            } else {
                                i7 = 2131748579;
                            }
                            lj5Var2.u(gl.T2(ve6.M0(i7, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((rqaVar.getWidth() / 2.0f) + (rqaVar.getX() + (kqaVar2.getMenu().getTranslationX() + kqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((kqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            lj5 lj5Var3 = j22Var.t2;
                            lj5Var3.r0 = new sy1(j22Var, lj5Var2, (byte) 4);
                            j22Var.d.addView(lj5Var3, uxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(hnVar, uxe.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(gl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, uxe.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = ctb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView, i7, ysbVar, mode);
        imageView.setImageResource(2131231845);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final j22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e32 e32Var;
                int i72;
                byte b2 = r2;
                j22 j22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = j22Var.h1;
                        if (!z5) {
                            j22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = j22Var.h1;
                        if (z6) {
                            j22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        j22Var.H0();
                        return;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof sr6) {
                                        sr6 sr6Var = (sr6) entry.getValue();
                                        if (sr6Var.d()) {
                                            sr6Var.O = Boolean.valueOf(h0);
                                            for (int i8 = 0; i8 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i8++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i8);
                                                if (childAt instanceof mc8) {
                                                    mc8 mc8Var = (mc8) childAt;
                                                    if (mc8Var.getPhotoEntry() == sr6Var) {
                                                        mc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                vja.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            j22Var.r1(true);
                            rqa rqaVar = j22Var.m2;
                            kqa kqaVar2 = j22Var.h2;
                            lj5 lj5Var = j22Var.t2;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                            }
                            lj5 lj5Var2 = new lj5(j22Var.getContext(), 1);
                            j22Var.t2 = lj5Var2;
                            if (!h0) {
                                i72 = 2131748578;
                            } else {
                                i72 = 2131748579;
                            }
                            lj5Var2.u(gl.T2(ve6.M0(i72, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((rqaVar.getWidth() / 2.0f) + (rqaVar.getX() + (kqaVar2.getMenu().getTranslationX() + kqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((kqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            lj5 lj5Var3 = j22Var.t2;
                            lj5Var3.r0 = new sy1(j22Var, lj5Var2, (byte) 4);
                            j22Var.d.addView(lj5Var3, uxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        d12 d12Var2 = new d12(this, context, (byte) 1);
        this.M1 = d12Var2;
        f12 f12Var = new f12(this, context);
        this.L1 = f12Var;
        d12Var2.addView(f12Var, uxe.e(-1, -1, 119));
        ul0 c3 = wl0Var4.c(s12Var, hzd.n(ysbVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
        c3.v(gl.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        ul0 c4 = wl0Var3.c(f12Var, hzd.n(ysbVar), false);
        this.K1 = c4;
        c4.s(gl.M(22.0f));
        c4.r(gl.M(7.0f));
        f12Var.setPadding(gl.M(7.0f), gl.M(5.0f), gl.M(7.0f), gl.M(5.0f));
        d12Var2.setWillNotDraw(false);
        d12Var2.setVisibility(4);
        d12Var2.setAlpha(0.0f);
        this.d.addView(d12Var2, uxe.e(-1, -2, 83));
        d12Var2.setOnTouchListener(new q02((byte) 0));
        hn hnVar2 = new hn(context, false, false, false);
        this.A0 = hnVar2;
        hnVar2.setAllowCancel(true);
        hnVar2.setScaleProperty(0.6f);
        hnVar2.setVisibility(8);
        hnVar2.setTextSize(gl.M(15.0f));
        int i8 = ctb.y6;
        aub.U(hnVar2, i8, ysbVar);
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        f12Var.addView(hnVar2, uxe.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        gc gcVar = new gc(context);
        this.D0 = gcVar;
        imageView2.setImageDrawable(gcVar);
        imageView2.setScaleType(scaleType);
        int i9 = ctb.Nl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        aub.s(imageView2, i9, ysbVar, mode2);
        int i10 = ctb.i6;
        rf0 f05 = ctb.f0(ctb.v0(i10, this.a), 1, gl.M(16.0f));
        wtb M8 = aub.M(i10);
        imageView2.setBackground(f05);
        aub.j(imageView2, f05, null, M8, ysbVar);
        f12Var.addView(imageView2, uxe.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(ve6.M0(2131755003, null));
        f4f.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final j22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ov1 ov1Var;
                byte b2 = r3;
                ysb ysbVar2 = ysbVar;
                final j22 j22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        j22Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = j22Var.k1;
                        r0.T1(null, eVar2, ysbVar2);
                        PhotoViewer.r0().U1(j22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = j22Var.W2;
                        boolean z7 = j22Var.X2;
                        r02.h = i72;
                        r02.n = z7;
                        if (!j22Var.d3.x()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            j22Var.j(j22Var.b.findFocus());
                        }
                        File w = cdb.w(j22Var.N2, "webp");
                        Point point = gl.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ae4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        sr6 sr6Var = new sr6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(sr6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        a12 a12Var = new a12(j22Var, sr6Var);
                        if (eVar2 instanceof ov1) {
                            ov1Var = (ov1) eVar2;
                        } else {
                            ov1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, a12Var, ov1Var);
                        if (j22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, j22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        g12 g12Var = j22Var.N1;
                        if (g12Var != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(j22Var.getContext(), ysbVar2);
                            b1Var.k1(g12Var.getText());
                            b1Var.a2 = new shc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            j12 j12Var2 = j22Var2.Y1;
                                            j12Var2.setText(charSequence);
                                            j12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            g12 g12Var2 = j22Var2.N1;
                                            g12Var2.setText(charSequence);
                                            g12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = j22Var.a1;
                            if (j22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new s02(j22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        j12 j12Var = j22Var.Y1;
                        if (j12Var != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(j22Var.getContext(), ysbVar2);
                            b1Var2.k1(j12Var.getText());
                            b1Var2.a2 = new shc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            j12 j12Var2 = j22Var2.Y1;
                                            j12Var2.setText(charSequence);
                                            j12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            g12 g12Var2 = j22Var2.N1;
                                            g12Var2.setText(charSequence);
                                            g12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = j22Var.a1;
                            if (j22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new s02(j22Var, (byte) 0));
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
        this.L0 = fg7.s1(bgc.t0).H0();
        g12 g12Var = new g12(this, context, s12Var, ysbVar);
        this.N1 = g12Var;
        g12Var.K = true;
        g12Var.setKeyboardHost(redVar);
        g12Var.setHint(ve6.M0(2131754447, "AddCaption"));
        g12Var.v();
        g12Var.getEditText().setLayoutParams(uxe.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        g12Var.getEditText().addTextChangedListener(new h12(this, (byte) 0));
        f12Var.addView(g12Var, uxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        f12Var.setClipChildren(false);
        d12Var2.setClipChildren(false);
        g12Var.setClipChildren(false);
        c12Var.setPadding(gl.M(10.0f), gl.M(2.0f), gl.M(10.0f), gl.M(10.0f));
        c12Var.setWillNotDraw(false);
        j12 j12Var = new j12(this, context, s12Var, ysbVar);
        this.Y1 = j12Var;
        j12Var.K = true;
        j12Var.setKeyboardHost(redVar);
        j12Var.getEditText().addTextChangedListener(new k12(this, eVar));
        j12Var.getEditText().setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
        j12Var.getEditText().setLayoutParams(uxe.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        j12Var.getEditText().setTextSize(1, 17.0f);
        j12Var.getEmojiButton().setLayoutParams(uxe.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        j12Var.setHint(ve6.M0(2131754447, "AddCaption"));
        c12Var.addView(j12Var, uxe.e(-1, -2, 119));
        c12Var.setAlpha(0.0f);
        c12Var.setVisibility(8);
        g12Var.addView(imageView, uxe.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        ul0 c5 = wl0Var3.c(c12Var, hzd.n(ysbVar), false);
        c5.s(gl.M(22.0f));
        c5.r(gl.M(7.0f));
        c12Var.setBackground(c5);
        c12Var.setPadding(gl.M(11.0f), gl.M(9.0f), gl.M(11.0f), gl.M(9.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.B0 = hnVar3;
        hnVar3.setScaleProperty(0.6f);
        hnVar3.setVisibility(8);
        hnVar3.setTextSize(gl.M(15.0f));
        aub.U(hnVar3, i8, ysbVar);
        hnVar3.setTypeface(gl.o());
        hnVar3.setGravity(17);
        hnVar3.setAllowCancel(true);
        c12Var.addView(hnVar3, uxe.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231846);
        aub.s(imageView3, ctb.Oe, ysbVar, mode);
        j12Var.addView(imageView3, uxe.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final j22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e32 e32Var;
                int i72;
                byte b2 = r2;
                j22 j22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = j22Var.h1;
                        if (!z5) {
                            j22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = j22Var.h1;
                        if (z6) {
                            j22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        j22Var.H0();
                        return;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof sr6) {
                                        sr6 sr6Var = (sr6) entry.getValue();
                                        if (sr6Var.d()) {
                                            sr6Var.O = Boolean.valueOf(h0);
                                            for (int i82 = 0; i82 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i82++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i82);
                                                if (childAt instanceof mc8) {
                                                    mc8 mc8Var = (mc8) childAt;
                                                    if (mc8Var.getPhotoEntry() == sr6Var) {
                                                        mc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                vja.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            j22Var.r1(true);
                            rqa rqaVar = j22Var.m2;
                            kqa kqaVar2 = j22Var.h2;
                            lj5 lj5Var = j22Var.t2;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                            }
                            lj5 lj5Var2 = new lj5(j22Var.getContext(), 1);
                            j22Var.t2 = lj5Var2;
                            if (!h0) {
                                i72 = 2131748578;
                            } else {
                                i72 = 2131748579;
                            }
                            lj5Var2.u(gl.T2(ve6.M0(i72, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((rqaVar.getWidth() / 2.0f) + (rqaVar.getX() + (kqaVar2.getMenu().getTranslationX() + kqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((kqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            lj5 lj5Var3 = j22Var.t2;
                            lj5Var3.r0 = new sy1(j22Var, lj5Var2, (byte) 4);
                            j22Var.d.addView(lj5Var3, uxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        gc gcVar2 = new gc(context);
        this.F0 = gcVar2;
        imageView4.setImageDrawable(gcVar2);
        imageView4.setScaleType(scaleType);
        aub.s(imageView4, i9, ysbVar, mode2);
        rf0 f06 = ctb.f0(ctb.v0(i10, this.a), 1, gl.M(16.0f));
        wtb M9 = aub.M(i10);
        imageView4.setBackground(f06);
        aub.j(imageView4, f06, null, M9, ysbVar);
        c12Var.addView(imageView4, uxe.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ve6.M0(2131755003, null));
        f4f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final j22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ov1 ov1Var;
                byte b2 = r3;
                ysb ysbVar2 = ysbVar;
                final j22 j22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        j22Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = j22Var.k1;
                        r0.T1(null, eVar2, ysbVar2);
                        PhotoViewer.r0().U1(j22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = j22Var.W2;
                        boolean z7 = j22Var.X2;
                        r02.h = i72;
                        r02.n = z7;
                        if (!j22Var.d3.x()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            j22Var.j(j22Var.b.findFocus());
                        }
                        File w = cdb.w(j22Var.N2, "webp");
                        Point point = gl.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ae4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        sr6 sr6Var = new sr6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(sr6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        a12 a12Var = new a12(j22Var, sr6Var);
                        if (eVar2 instanceof ov1) {
                            ov1Var = (ov1) eVar2;
                        } else {
                            ov1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, a12Var, ov1Var);
                        if (j22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, j22Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        g12 g12Var2 = j22Var.N1;
                        if (g12Var2 != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(j22Var.getContext(), ysbVar2);
                            b1Var.k1(g12Var2.getText());
                            b1Var.a2 = new shc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            j12 j12Var2 = j22Var2.Y1;
                                            j12Var2.setText(charSequence);
                                            j12Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            g12 g12Var22 = j22Var2.N1;
                                            g12Var22.setText(charSequence);
                                            g12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = j22Var.a1;
                            if (j22Var.L2 != null) {
                                z5 = true;
                            }
                            b1Var.i1(j, z5, new s02(j22Var, (byte) 1));
                            b1Var.show();
                            return;
                        }
                        return;
                    default:
                        j12 j12Var2 = j22Var.Y1;
                        if (j12Var2 != null) {
                            fg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(j22Var.getContext(), ysbVar2);
                            b1Var2.k1(j12Var2.getText());
                            b1Var2.a2 = new shc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    j22 j22Var2 = j22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            j12 j12Var22 = j22Var2.Y1;
                                            j12Var22.setText(charSequence);
                                            j12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            g12 g12Var22 = j22Var2.N1;
                                            g12Var22.setText(charSequence);
                                            g12Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = j22Var.a1;
                            if (j22Var.L2 == null) {
                                z6 = false;
                            }
                            b1Var2.i1(j2, z6, new s02(j22Var, (byte) 0));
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
        d12 d12Var3 = new d12(this, context, (byte) 2);
        this.Q1 = d12Var3;
        d12Var3.setFocusable(true);
        d12Var3.setFocusableInTouchMode(true);
        d12Var3.setVisibility(4);
        d12Var3.setScaleX(0.2f);
        d12Var3.setScaleY(0.2f);
        d12Var3.setAlpha(0.0f);
        d12Var3.setClipChildren(false);
        d12Var3.setClipToPadding(false);
        this.d.addView(d12Var3, uxe.e(110, 50, 85));
        l12 l12Var = new l12(this, ysbVar, context);
        this.R1 = l12Var;
        l12Var.setImportantForAccessibility(2);
        d12Var3.addView(l12Var, uxe.e(-1, -1, 119));
        l12Var.setTranslationX(this.w);
        int M10 = gl.M(52.0f);
        int M11 = gl.M(38.0f);
        l12Var.L = M10;
        l12Var.M = M11;
        l12Var.P = gl.M(7.0f);
        l12Var.Q = gl.M(6.0f);
        l12Var.t0 = true;
        l12Var.setOnClickListener(new View.OnClickListener(this) {
            public final j22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e32 e32Var;
                int i72;
                byte b2 = r2;
                j22 j22Var = this.b;
                switch (b2) {
                    case 0:
                        long j = j22Var.f2;
                        if (j < 0 && (e32Var = (e32) j22Var.G1.get(-j)) != null) {
                            cw0 webViewContainer = e32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = j22Var.h1;
                        if (!z5) {
                            j22Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = j22Var.h1;
                        if (z6) {
                            j22Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        j22Var.H0();
                        return;
                    default:
                        if (j22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof sr6) {
                                        sr6 sr6Var = (sr6) entry.getValue();
                                        if (sr6Var.d()) {
                                            sr6Var.O = Boolean.valueOf(h0);
                                            for (int i82 = 0; i82 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i82++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i82);
                                                if (childAt instanceof mc8) {
                                                    mc8 mc8Var = (mc8) childAt;
                                                    if (mc8Var.getPhotoEntry() == sr6Var) {
                                                        mc8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                vja.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            j22Var.r1(true);
                            rqa rqaVar = j22Var.m2;
                            kqa kqaVar2 = j22Var.h2;
                            lj5 lj5Var = j22Var.t2;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                            }
                            lj5 lj5Var2 = new lj5(j22Var.getContext(), 1);
                            j22Var.t2 = lj5Var2;
                            if (!h0) {
                                i72 = 2131748578;
                            } else {
                                i72 = 2131748579;
                            }
                            lj5Var2.u(gl.T2(ve6.M0(i72, null)));
                            j22Var.t2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            j22Var.t2.p(1.0f, -((j22Var.d.getWidth() - ((rqaVar.getWidth() / 2.0f) + (rqaVar.getX() + (kqaVar2.getMenu().getTranslationX() + kqaVar2.getMenu().getX())))) - gl.M(14.0f)));
                            j22Var.t2.setTranslationY(((kqaVar2.getTranslationY() + j22Var.f3.f) + j22Var.N0()) - gl.M(54.0f));
                            lj5 lj5Var3 = j22Var.t2;
                            lj5Var3.r0 = new sy1(j22Var, lj5Var2, (byte) 4);
                            j22Var.d.addView(lj5Var3, uxe.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            j22Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        l12Var.setOnLongClickListener(new om1(this, context, ysbVar, eVar, (byte) 1));
        textPaint.setTextSize(gl.M(12.0f));
        textPaint.setTypeface(gl.o());
        b12 b12Var2 = new b12(this, context, (byte) 1);
        b12Var2.setAlpha(0.0f);
        b12Var2.setScaleX(0.2f);
        b12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        o38 o38Var = new o38(context);
        this.T0 = o38Var;
        this.d.addView(o38Var, uxe.c(-1.0f, -1));
        zl0 zl0Var = new zl0(ysbVar);
        zl0Var.e = new l02(this, (byte) 4);
        zl0Var.c = new l02(this, (byte) 5);
        zl0Var.d = new l02(this, (byte) 6);
        zl0Var.b = new l02(this, (byte) 7);
        float O = gl.O(3.3333333f);
        float O2 = gl.O(0.6666667f);
        zl0Var.n = O;
        zl0Var.r = O2;
        float O3 = gl.O(1.0f);
        float O4 = gl.O(0.6666667f);
        zl0Var.f = O3;
        zl0Var.h = O4;
        aVar.T(wl0Var3, zl0Var, false);
        kqaVar.a0 = wl0Var3;
        kqaVar.b0 = zl0Var;
        kqaVar.B();
        kqaVar.setMenuGlassColorProvider(hzd.l(ysbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(wl0Var3, zl0Var);
        if (h25Var6 != null && h25Var5 != null) {
            f25 f25Var = new f25(h25Var6, h25Var5);
            wl0 wl0Var5 = new wl0(f25Var, h25Var5, e25Var);
            wl0Var5.k = true;
            int M12 = gl.M(48.0f);
            wl0Var5.d = M12;
            wl0Var5.e = M12;
            wl0Var5.j = this.e;
            kqaVar.B0 = wl0Var5;
            kqaVar.C0 = f25Var;
        }
        qf9Var.h(1L, false);
        this.e.i(this.d);
        k15 k15Var2 = this.e;
        k15Var2.a = new l02(this, (byte) 8);
        if (y05Var != null) {
            k15Var2.p = new l02(this, (byte) 9);
            hq hqVar2 = k15Var2.q;
            if (hqVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i2 = -1;
                obj.b = -1;
                k15Var2.q = obj;
                hqVar = obj;
            } else {
                i2 = -1;
                hqVar = hqVar2;
            }
            hqVar.b = i2;
        }
    }

    public static void A(ky kyVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = kyVar.A.isEmpty();
            RectF rectF = kyVar.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            kyVar.B = Math.max(kyVar.B, f2);
        }
    }

    public static boolean J(x12 x12Var) {
        if (x12Var != null && x12Var.getImeMode() == 0 && x12Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(x12 x12Var) {
        if (x12Var != null) {
            int i = aub.b;
            Object tag = x12Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            x12Var.setTag(2131296712, Integer.valueOf(i));
            try {
                aub.c0(x12Var, true);
                x12Var.i();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    public static float j1(x12 x12Var) {
        if (x12Var != null && !x12Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !ogc.D(user) && !ogc.v(user) && !ogc.z(user) && !ogc.C(user.id) && !ogc.B(user) && !ogc.u(user) && user.id != 489000 && !fg7.K2(user)) {
            return true;
        }
        return false;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        d22 d22Var = this.d3;
        if (d22Var != null && !this.A2) {
            boolean x = d22Var.x();
            this.A2 = true;
            kd7 kd7Var = new kd7(this, editTextBoldCursor, z, (byte) 11);
            if (x) {
                j = 200;
            } else {
                j = 0;
            }
            gl.e3(kd7Var, j);
        }
    }

    public final void B(x12 x12Var) {
        float j1 = j1(x12Var);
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
        ofFloat.addUpdateListener(new m02(this, (byte) 2));
        ofFloat.addListener(new dy(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(q53.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int p0 = p0();
            ctb.A1(p0, drawable);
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
            x12[] x12VarArr = this.F1;
            if (i >= x12VarArr.length) {
                break;
            }
            x12 x12Var = x12VarArr[i];
            if (x12Var != null) {
                x12Var.w();
            }
            i++;
        }
        int i2 = this.N2;
        nr7.f(i2).n(this, nr7.T0);
        nr7.f(i2).n(this, nr7.Z4);
        nr7.f(i2).n(this, nr7.i5);
        nr7.f(i2).n(this, nr7.F1);
        this.W0 = true;
        g12 g12Var = this.N1;
        if (g12Var != null) {
            g12Var.q();
        }
        j12 j12Var = this.Y1;
        if (j12Var != null) {
            j12Var.q();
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

    public final void E(ky kyVar) {
        int i;
        kqa kqaVar = this.h2;
        if (kqaVar != null) {
            kqaVar.setTranslationY(kyVar.D - kyVar.f);
            View backButton = kqaVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = kyVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (kyVar.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (kyVar.l < 0.5f) {
                z = true;
            }
            kqaVar.setForceSkipTouches(z);
            if (kqaVar.getDoneButton() != null) {
                kqaVar.b0(1.0f - kyVar.l, m0() - gl.M(7.0f), gl.M(7.0f));
            }
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = ogc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = ov6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = ve6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = ve6.M0(2131752974, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = ve6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        hdVar.U = gl.T2(a0);
        alertDialog$Builder.j(ve6.M0(2131747550, "OK"), new he(this, tL_attachMenuBot, user, (byte) 20));
        yo8.y("Cancel", 2131752562, alertDialog$Builder, null);
    }

    public final void F(boolean z) {
        x12 x12Var;
        x12 x12Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        c72 c72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        kqa kqaVar = this.h2;
        if (kqaVar != null) {
            jqa jqaVar = kqaVar.c;
            d52 d52Var = this.i2;
            if (d52Var != null && (x12Var = this.H1) != null) {
                x12 x12Var3 = this.I1;
                if (x12Var3 != null && d52Var.d == 0.0f) {
                    x12Var2 = x12Var3;
                } else {
                    x12Var2 = x12Var;
                }
                e22 headerSpec = x12Var2.getHeaderSpec();
                x12 x12Var4 = this.j4;
                boolean z5 = true;
                if (x12Var2 != x12Var4 && (x12Var4 == null || (c72Var = this.w1) == null || ((x12Var2 != (chatAttachAlertPhotoLayout = this.p1) || x12Var4 != c72Var) && (x12Var2 != c72Var || x12Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (d52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !x12Var2.a0())) {
                    W0(false, z);
                    if (this.g4 > 0.0f) {
                        return;
                    }
                }
                x12 x12Var5 = this.j4;
                if (x12Var5 != x12Var2) {
                    this.j4 = x12Var2;
                    if (x12Var5 != null) {
                        x12Var5.A(false);
                    }
                    x12Var2.A(true);
                }
                if (d52Var.d >= 0.5f) {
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
                    if (z && kqaVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!kqaVar.O()) {
                            kqaVar.setTitle(charSequence);
                            kqaVar.f0(b, jqaVar.f);
                        } else {
                            jqaVar.h = b;
                            jqaVar.e(charSequence, z6, 150L, q53.h);
                            jqaVar.a(0);
                        }
                        this.m4 = b;
                    } else {
                        kqaVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.l4 || b != this.m4) {
                    this.l4 = runnable2;
                    this.m4 = b;
                    kqaVar.f0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231246;
                }
                int i2 = this.n4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        kqaVar.setBackButtonImageAnimated(i);
                    } else {
                        kqaVar.setBackButtonImage(i);
                    }
                    this.n4 = i;
                }
                this.l2.Y(headerSpec.g, z);
                this.m2.Y(headerSpec.h, z);
                this.n2.Y(false, z);
                this.o2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (kqaVar.getDoneButton() == null) {
                        kqaVar.C(40, ve6.M0(2131751710, null), mqa.b, lqa.b);
                        kqaVar.b0(1.0f - this.f3.l, m0() - gl.M(7.0f), gl.M(7.0f));
                    }
                    kqaVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    nqa nqaVar = kqaVar.n;
                    if (nqaVar != null) {
                        kqaVar.removeView(nqaVar);
                        kqaVar.n = null;
                        kqaVar.r();
                        kqaVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !x12Var2.a0()) {
                    z5 = false;
                }
                W0(z5, z);
            }
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i < x12VarArr.length) {
                x12 x12Var = x12VarArr[i];
                if (x12Var != null) {
                    x12Var.M();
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
            f22 f22Var = this.o3;
            if (i == f22Var.a && round == f22Var.b) {
                return;
            }
            for (View view : g0) {
                d12 d12Var = this.B2;
                if (view == d12Var) {
                    i2 = f22Var.b;
                } else {
                    i2 = f22Var.a;
                }
                if (view == d12Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            f22Var.a = i;
            f22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i >= x12VarArr.length) {
                break;
            }
            x12 x12Var = x12VarArr[i];
            if (x12Var != null) {
                x12Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        c22 c22Var = this.E2;
        if (c22Var != null) {
            c22Var.f();
        }
    }

    public final void H() {
        boolean z = false;
        gl.p3(this, 0, false, null);
        if (gl.B(p0()) > 0.721d) {
            z = true;
        }
        gl.j3(this, z);
    }

    public final void H0() {
        yx0 yx0Var;
        a87 a87Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (a87Var != null && a87Var.o5() && !ae2.z(i, 24, a87.B0(this.L2.k)) && (eVar instanceof ov1)) {
            ov1 ov1Var = (ov1) eVar;
            la7 la7Var = ov1Var.y5;
            if (la7Var == null) {
                la7Var = la7.b(this.L2.k.suggested_post);
            }
            if (!i2b.R(i, la7Var.a)) {
                ov1Var.uc(la7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            gl.A3(this.A0);
            gl.A3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!fg7.s1(i).M3() && fg7.s1(i).l4.q1.f() > this.M0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.L2 == null && (eVar instanceof ov1)) {
            ov1 ov1Var2 = (ov1) eVar;
            if (ov1Var2.V7()) {
                red I = ij.I(getContext(), ov1Var2.a(), new l02(this, (byte) 13), this.a);
                if (I != null) {
                    yx0Var = (yx0) I.a;
                } else {
                    yx0Var = null;
                }
                this.n1 = yx0Var;
                return;
            }
        }
        x12 x12Var = this.H1;
        if (x12Var != this.p1 && x12Var != this.w1) {
            if (!x12Var.W(true, 0, 0, this.W1, w0())) {
                this.F4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.W1, w0());
    }

    public final void I() {
        x12 x12Var;
        q15 q15Var;
        f62 f62Var;
        int i;
        ky kyVar = this.f3;
        kqa kqaVar = this.h2;
        if (kqaVar != null) {
            kqaVar.setRowHeight(kyVar.C);
        }
        b12 b12Var = this.e1;
        if (b12Var != null && (q15Var = this.c1) != null) {
            int left = b12Var.getLeft();
            int top = b12Var.getTop();
            Rect rect = this.f1;
            rect.set(kyVar.h, (int) Math.max(kyVar.u, 0.0f), kyVar.i, (int) Math.ceil(kyVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            q15Var.setBounds(rect);
            q15Var.setAlpha((int) (kyVar.F * 255.0f));
            rect.set(kyVar.h, (int) Math.floor(kyVar.G), kyVar.i, kyVar.e);
            rect.offset(i2, i3);
            q15 q15Var2 = this.d1;
            q15Var2.setBounds(rect);
            q15Var2.setAlpha((int) (kyVar.H * 255.0f));
            b12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (f62Var = chatAttachAlertPhotoLayout.Q) != null && f62Var.getFastScroll() != null && f62Var.getFastScroll().i0 != (i = ((int) (kyVar.E - kyVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                f62Var.getFastScroll().i0 = i;
                if (f62Var.e1 != null && f62Var.getMeasuredHeight() != 0) {
                    f62Var.p1();
                    f62Var.o1(f62Var.getTop());
                    f62Var.e1.invalidate();
                }
            }
        }
        E(kyVar);
        c12 c12Var = this.X1;
        if (c12Var != null && c12Var.getVisibility() == 0) {
            u1();
        }
        if (kyVar.m && this.I1 != null) {
            x12 x12Var2 = this.H1;
            float f = kyVar.u - kyVar.q;
            if (x12Var2.getTranslationY() != f) {
                x12Var2.setTranslationY(f);
                x12Var2.t();
            }
            x12 x12Var3 = this.I1;
            float f2 = kyVar.u - kyVar.k[1];
            if (x12Var3.getTranslationY() != f2) {
                x12Var3.setTranslationY(f2);
                x12Var3.t();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                x12Var = this.H1;
            } else {
                x12Var = this.I1;
            }
            if (x12Var != null) {
                x12Var.R(kyVar);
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
        } else if (i == 6 && gl.I1(eVar)) {
            if (this.u1 == null) {
                p52 p52Var = new p52(this, getContext(), this.a, (this.I0 || this.V2) ? false : false);
                this.u1 = p52Var;
                this.F1[5] = p52Var;
                n52 n52Var = this.v4;
                if (n52Var != null) {
                    p52Var.setDelegate(n52Var);
                } else if (eVar instanceof ov1) {
                    p52Var.setDelegate(new l02(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        ysb ysbVar = this.a;
        if (!z2 && z) {
            x82 x82Var = new x82(3, this, ysbVar, getContext());
            this.U0 = x82Var;
            d1(x82Var);
        }
        int i = 1;
        if (this.r1 == null) {
            t22 t22Var = new t22(this, ysbVar, getContext());
            this.r1 = t22Var;
            this.F1[3] = t22Var;
            t22Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new l02(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            TLRPC.Chat chat = ((ov1) eVar).e;
            t22 t22Var2 = this.r1;
            if ((chat == null || ae2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            t22Var2.setMaxSelectedFiles(i);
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
        ysb ysbVar = this.a;
        if (!z2) {
            x82 x82Var = new x82(5, this, ysbVar, getContext());
            this.U0 = x82Var;
            d1(x82Var);
        }
        if (this.q1 == null) {
            w32 w32Var = new w32(this, ysbVar, getContext());
            this.q1 = w32Var;
            this.F1[2] = w32Var;
            w32Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new q12(this));
        }
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            TLRPC.Chat chat = ((ov1) eVar).e;
            w32 w32Var2 = this.q1;
            if (chat != null && !ae2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            w32Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        if ((eVar instanceof ov1) && ((ov1) eVar).U4()) {
            return true;
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.O2;
        ysb ysbVar = this.a;
        if (!z2 && z) {
            x82 x82Var = new x82(4, this, ysbVar, getContext());
            this.U0 = x82Var;
            d1(x82Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            if (this.O0) {
                i = 2;
            } else {
                i = 0;
            }
            p42 p42Var = new p42(i, this, ysbVar, getContext());
            this.v1 = p42Var;
            this.F1[4] = p42Var;
            p42Var.setDelegate(new r12(this));
        }
        int i2 = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof ov1) {
                TLRPC.Chat chat = ((ov1) eVar).e;
                p42 p42Var2 = this.v1;
                if ((chat == null || ae2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i2 = -1;
                }
                p42Var2.setMaxSelectedFiles(i2);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                p42 p42Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                p42Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        p42 p42Var4 = this.v1;
        p42Var4.r0 = this.O0;
        if (z) {
            d1(p42Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            return ChatActivityEnterView.O(this.N2, ((ov1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                this.H1.getKeyboardList().B0(currentItemTop - o0, 250, q53.h);
            }
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            x12 x12Var = this.I1;
            if (x12Var == null) {
                x12Var = this.H1;
            }
            if ((x12Var instanceof e32) && (customActionBarColorKey = ((e32) x12Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = ctb.v0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        e25 e25Var = this.J4;
        if (e25Var.b != i) {
            e25Var.a(i);
            o1();
            b12 b12Var = this.e1;
            if (b12Var != null) {
                b12Var.invalidate();
            }
        }
    }

    public final int N0() {
        float f;
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = gl.M(configuration.screenWidthDp);
            i2 = gl.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= gl.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return gl.M(f);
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
        e12 e12Var = this.C2;
        if (e12Var == null) {
            return;
        }
        int childCount = e12Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            e12Var.getChildAt(i9);
        }
        boolean z2 = this.h3;
        if (z2) {
            i = ctb.Yg;
        } else {
            i = ctb.j5;
        }
        qx0 qx0Var = this.v2;
        ysb ysbVar = this.a;
        aub.X(qx0Var, i, ysbVar);
        if (z2) {
            i2 = ctb.Yg;
        } else {
            i2 = ctb.j5;
        }
        int v0 = ctb.v0(i2, ysbVar);
        if (this.X3 && v0 == this.W3) {
            z = false;
        } else {
            z = true;
        }
        this.X3 = true;
        this.W3 = v0;
        r7 r7Var = this.q2;
        if (z) {
            r7Var.setIconColor(v0);
        }
        Drawable background = r7Var.getBackground();
        if (z2) {
            i3 = ctb.Zg;
        } else {
            i3 = ctb.I5;
        }
        ctb.A1(ctb.v0(i3, ysbVar), background);
        int i10 = ctb.E8;
        r7Var.O(ctb.v0(i10, ysbVar), false);
        r7Var.O(ctb.v0(i10, ysbVar), true);
        r7Var.I(ctb.v0(ctb.G8, ysbVar));
        r7 r7Var2 = this.s2;
        if (r7Var2 != null && z) {
            r7Var2.setIconColor(v0);
        }
        r7 r7Var3 = this.u2;
        if (r7Var3 != null) {
            if (z) {
                r7Var3.setIconColor(v0);
            }
            Drawable background2 = r7Var3.getBackground();
            if (z2) {
                i7 = ctb.Zg;
            } else {
                i7 = ctb.I5;
            }
            ctb.A1(ctb.v0(i7, ysbVar), background2);
        }
        g12 g12Var = this.N1;
        ysb ysbVar2 = g12Var.M;
        nv3 nv3Var = g12Var.a;
        int i11 = g12Var.L;
        if (i11 == 0) {
            nv3Var.setHintTextColor(ctb.v0(ctb.H6, ysbVar2));
            int i12 = ctb.G6;
            nv3Var.setCursorColor(ctb.v0(i12, ysbVar2));
            nv3Var.setTextColor(ctb.v0(i12, ysbVar2));
        } else if (i11 != 2 && i11 != 3) {
            nv3Var.setHintTextColor(ctb.v0(ctb.t5, ysbVar2));
            nv3Var.setTextColor(ctb.v0(ctb.j5, ysbVar2));
        } else {
            nv3Var.setHintTextColor(-1929379841);
            nv3Var.setTextColor(-1);
            nv3Var.setCursorColor(-1);
            nv3Var.setHandlesColor(-1);
            nv3Var.setHighlightColor(822083583);
            nv3Var.E = -1;
        }
        g12Var.c.setColorFilter(new PorterDuffColorFilter(ctb.v0(ctb.Oe, ysbVar2), PorterDuff.Mode.MULTIPLY));
        ov3 ov3Var = g12Var.d;
        if (ov3Var != null) {
            ov3Var.updateColors();
        }
        aub.l(e12Var, 21, ctb.A5, ysbVar);
        if (z2) {
            i4 = ctb.Yg;
        } else {
            i4 = ctb.j5;
        }
        a aVar = this.g2;
        aub.l(aVar, 1, i4, ysbVar);
        if (z2) {
            i5 = ctb.Zg;
        } else {
            i5 = ctb.I5;
        }
        aub.l(aVar, 3, i5, ysbVar);
        if (z2) {
            i6 = ctb.Yg;
        } else {
            i6 = ctb.j5;
        }
        aub.l(aVar, 5, i6, ysbVar);
        v1();
        int p0 = p0();
        ctb.A1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i8 < x12VarArr.length) {
                x12 x12Var = x12VarArr[i8];
                if (x12Var != null) {
                    x12Var.i();
                }
                i8++;
            } else {
                H();
                return;
            }
        }
    }

    public final void P(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j22.P(boolean):void");
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        s12 s12Var = this.d;
        if (s12Var != null) {
            s12Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof tua) {
                ((tua) obj).d();
            }
        }
        K();
        x12 x12Var = this.j4;
        this.j4 = null;
        if (x12Var != null) {
            x12Var.A(false);
        }
        S();
        kqa kqaVar = this.h2;
        if (kqaVar != null) {
            kqaVar.w(false);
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
            e32 e32Var = (e32) longSparseArray.valueAt(i);
            if (e32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(e32Var)) {
                    arrayList.add(e32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i2 >= x12VarArr.length) {
                break;
            }
            x12 x12Var2 = x12VarArr[i2];
            if (x12Var2 != null) {
                x12Var2.w();
                this.d.removeView(x12VarArr[i2]);
                x12VarArr[i2] = null;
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
                WeakHashMap weakHashMap = lmc.a;
                bmc.c(fragmentView);
            }
        }
    }

    public final void Q() {
        float f;
        float f2 = this.v0.e;
        float f3 = this.w0.e;
        float a = vqe.a(this.x0.e);
        if (this.V2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        yr4.d(this.O1, nsb.C(f2, f3, a, f));
    }

    public final void Q0() {
        s12 s12Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            G(0);
        }
        f22 f22Var = this.o3;
        f22Var.a = 0;
        f22Var.b = 0;
        f22Var.c = 0;
        f22Var.d = 0;
        f22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        x12 x12Var = this.u3;
        if (x12Var != null) {
            this.u3 = null;
            x12Var.H();
        }
        this.v3 = false;
        x12 x12Var2 = this.H1;
        if (x12Var2 != null) {
            x12Var2.F();
        }
        x12 x12Var3 = this.I1;
        if (x12Var3 != null && x12Var3 != this.H1) {
            x12Var3.F();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (s12Var = this.d) != null) {
            s12Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        g12 g12Var = this.N1;
        if (g12Var != null && this.G4 != null) {
            l1();
        }
        if (g12Var != null) {
            g12Var.s(false);
            g12Var.e();
        }
        j12 j12Var = this.Y1;
        if (j12Var != null) {
            j12Var.s(false);
            j12Var.e();
        }
    }

    public final void R() {
        l12 l12Var = this.R1;
        d12 d12Var = this.Q1;
        c12 c12Var = this.X1;
        if (c12Var != null && c12Var.getVisibility() == 0 && c12Var.getAlpha() != 0.0f) {
            float f = this.s0.e;
            float abs = Math.abs(gl.S1(-1.0f, 1.0f, f));
            l12Var.setAlpha(abs * abs * abs * abs);
            d12Var.setTranslationY(gl.S1(0.0f, ((c12Var.getTranslationY() + c12Var.getTop()) - d12Var.getTop()) + gl.M(8.0f), q53.j.getInterpolation(f)));
            return;
        }
        d12Var.setTranslationY(0.0f);
        l12Var.setAlpha(1.0f);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            ov1 ov1Var = (ov1) eVar;
            TLRPC.Chat chat = ov1Var.e;
            if (ov1Var.i() != null || ((ae2.T(chat) && chat.megagroup) || !ae2.T(chat))) {
                SharedPreferences.Editor edit = fg7.s1(this.N2).X3.edit();
                edit.putBoolean("silent_" + ov1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.z0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        x12 x12Var = this.H1;
        if (x12Var != null) {
            i3 = x12Var.getSelectedItemsCount();
        }
        return ij.Y(this.N2, k0, f0() + i3, new shc() {
            @Override
            public final void a(Object obj) {
                j22 j22Var = j22.this;
                j22Var.M2 = true;
                j22Var.d3.z0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        kqa kqaVar = this.h2;
        if (kqaVar != null && kqaVar.N) {
            kqaVar.x(true);
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        dl1 dl1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(dl1Var);
            this.P3 = null;
        }
        if (z && (eVar = this.k1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.P3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(dl1Var);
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
        c12 c12Var;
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
        f12 f12Var;
        if (this.d != null && this.H1 != null && !this.c4) {
            ky kyVar = this.f3;
            kyVar.K = 0;
            RectF rectF = kyVar.A;
            RectF rectF2 = kyVar.y;
            int[] iArr = kyVar.b;
            float[] fArr = kyVar.k;
            kyVar.C = N0();
            gy gyVar = this.b;
            kyVar.a(gyVar.getWidth());
            kyVar.c = gyVar.getHeight();
            kyVar.d = this.d.getWidth();
            kyVar.e = this.d.getHeight();
            boolean z4 = this.l1;
            if (z4) {
                i = 0;
            } else {
                i = this.T.c;
            }
            kyVar.f = i;
            kyVar.g = this.T.e;
            int i3 = this.w;
            kyVar.h = i3;
            kyVar.i = this.d.getWidth() - i3;
            kyVar.j = q0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (kyVar.f + iArr[i4]) - kyVar.j;
            }
            x12 x12Var = this.I1;
            if (x12Var != null && ((this.H1 instanceof c72) || (x12Var instanceof c72))) {
                z = true;
            } else {
                z = false;
            }
            kyVar.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.i1;
            } else {
                f = 0.0f;
            }
            kyVar.s = f;
            d52 d52Var = this.i2;
            if (d52Var != null) {
                f2 = d52Var.d;
            } else {
                f2 = 0.0f;
            }
            kyVar.l = f2;
            kyVar.a(this.g4);
            if (kyVar.m) {
                float f13 = kyVar.p;
                f3 = (gl.M(78.0f) * kyVar.o) + of4.A(fArr[1], f13, kyVar.n, f13);
            } else if (kyVar.r) {
                float f14 = fArr[0];
                f3 = of4.A(fArr[1], f14, kyVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = kyVar.l;
            kyVar.u = of4.A(0.0f, max, f15, max) - kyVar.t;
            kyVar.v = 1.0f - f15;
            int i5 = this.f4;
            kyVar.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            kyVar.x = z2;
            int M2 = gl.M(7.0f);
            rectF2.setEmpty();
            kyVar.z = 0.0f;
            c12 c12Var2 = this.X1;
            if (c12Var2 != null && c12Var2.getVisibility() == 0 && c12Var2.getAlpha() > 0.0f) {
                float s0 = s0(kyVar) + c12Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(c12Var2.getX() + f16, s0 + f16, (c12Var2.getX() + c12Var2.getWidth()) - f16, (s0 + c12Var2.getHeight()) - f16);
                kyVar.z = c12Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            kyVar.B = 0.0f;
            d12 d12Var = this.B2;
            if (d12Var != null) {
                c12Var = c12Var2;
                A(kyVar, d12Var, d12Var.getY(), M2, M2, d12Var.getAlpha());
            } else {
                c12Var = c12Var2;
            }
            d12 d12Var2 = this.M1;
            if (d12Var2 != null && (f12Var = this.L1) != null && f12Var.getAlpha() > 0.0f) {
                A(kyVar, d12Var2, d12Var2.getY(), M2 + f12Var.getTop() + ((int) this.Z2), 0, d12Var2.getAlpha() * f12Var.getAlpha());
            }
            d12 d12Var3 = this.Q1;
            if (d12Var3 != null) {
                if (c12Var != null && c12Var.getVisibility() == 0 && c12Var.getAlpha() != 0.0f) {
                    f11 = this.s0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    A(kyVar, d12Var3, d12Var3.getTop(), 0, 0, (f4 - f11) * d12Var3.getAlpha());
                }
            }
            hn hnVar = this.I2;
            if (hnVar != null) {
                int i6 = i2;
                A(kyVar, hnVar, hnVar.getY(), i6 == 1 ? 1 : 0, i2, hnVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            kyVar.a((int) this.a0);
            kyVar.D = Math.max(kyVar.f, kyVar.u - gl.M(f4));
            x12 x12Var2 = this.I1;
            if (x12Var2 == null || d52Var == null || d52Var.d != 0.0f) {
                x12Var2 = this.H1;
            }
            if (this.H1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            x12 x12Var3 = this.I1;
            if (x12Var3 != null) {
                if (kyVar.m) {
                    f9 = kyVar.n;
                } else if (kyVar.r) {
                    f9 = kyVar.s;
                } else {
                    f9 = f4;
                }
                if (x12Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = of4.A(f10, f5, f9, f5);
            }
            float M3 = gl.M(6.0f) + N0() + kyVar.f;
            if (!rectF2.isEmpty()) {
                M3 = of4.A(rectF2.bottom + gl.M(5.33f), M3, kyVar.z, M3);
            }
            kyVar.E = M3;
            if (!x12Var2.l() && d52Var != null && d52Var.h && d52Var.g) {
                f6 = d52Var.d;
            } else {
                f6 = 0.0f;
            }
            kyVar.F = f6;
            if (rectF.isEmpty()) {
                M = kyVar.e;
            } else {
                M = rectF.top - gl.M(9.0f);
            }
            kyVar.G = M;
            kyVar.H = kyVar.B * f5;
            x12 x12Var4 = this.H1;
            x12 x12Var5 = this.I1;
            kyVar.a(iArr[r5]);
            kyVar.a(iArr[r17]);
            kyVar.a(kyVar.c);
            kyVar.a(kyVar.d);
            kyVar.a(kyVar.e);
            kyVar.a(kyVar.f);
            kyVar.a(kyVar.g);
            kyVar.a(kyVar.h);
            kyVar.a(kyVar.i);
            kyVar.a(kyVar.j);
            kyVar.a(fArr[r5]);
            kyVar.a(fArr[r17]);
            kyVar.a(kyVar.l);
            if (kyVar.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            kyVar.a(f7);
            kyVar.a(kyVar.n);
            kyVar.a(kyVar.o);
            kyVar.a(kyVar.p);
            kyVar.a(kyVar.q);
            if (kyVar.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            kyVar.a(f8);
            kyVar.a(kyVar.s);
            kyVar.a(kyVar.t);
            kyVar.a(kyVar.u);
            kyVar.a(kyVar.v);
            kyVar.a(kyVar.w >>> 16);
            kyVar.a(kyVar.w & 65535);
            if (kyVar.x) {
                f12 = f4;
            }
            kyVar.a(f12);
            kyVar.a(rectF2.left);
            kyVar.a(rectF2.top);
            kyVar.a(rectF2.right);
            kyVar.a(rectF2.bottom);
            kyVar.a(kyVar.z);
            kyVar.a(rectF.left);
            kyVar.a(rectF.top);
            kyVar.a(rectF.right);
            kyVar.a(rectF.bottom);
            kyVar.a(kyVar.B);
            kyVar.a(kyVar.C);
            kyVar.a(kyVar.D);
            kyVar.a(kyVar.E);
            kyVar.a(kyVar.F);
            kyVar.a(kyVar.G);
            kyVar.a(kyVar.H);
            if (x12Var4 == kyVar.M && x12Var5 == kyVar.N && kyVar.K == kyVar.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= kyVar.K) {
                        break;
                    } else if (Float.compare(kyVar.I[i7], kyVar.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = kyVar.J;
            kyVar.J = kyVar.I;
            kyVar.I = fArr2;
            kyVar.L = kyVar.K;
            kyVar.M = x12Var4;
            kyVar.N = x12Var5;
            if (z3) {
                kyVar.a++;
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
        uv3 j0 = j0();
        this.h1 = z;
        uv3 j02 = j0();
        int i2 = 0;
        if (this.M1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        x12 x12Var = this.H1;
        if (x12Var != this.p1 && x12Var != this.w1) {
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
        c12 c12Var = this.X1;
        float f3 = 1.0f;
        f12 f12Var = this.L1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            c12Var.setVisibility(i3);
            ViewPropertyAnimator animate = c12Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).setUpdateListener(new m02(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final j22 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    j22 j22Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                j22Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                j22Var.X1.setVisibility(8);
                            }
                            j22Var.w1();
                            return;
                    }
                }
            }).start();
            f12Var.setVisibility(0);
            ViewPropertyAnimator animate2 = f12Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = f12Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(q53Var).setUpdateListener(new m02(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final j22 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    j22 j22Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                j22Var.L1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                j22Var.X1.setVisibility(8);
                            }
                            j22Var.w1();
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
            c12Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            c12Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            f12Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = f12Var.getMeasuredHeight();
            }
            f12Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            f12Var.setVisibility(i2);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(gm.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        gl.d3(new gr0(this, (byte) 1));
    }

    public final void U() {
        zb1 zb1Var = new zb1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = zb1Var;
        zb1Var.p(new m25(this));
        s12 s12Var = this.d;
        s12Var.addView(this.G4, s12Var.indexOfChild(this.M1), uxe.e(-1, -1, 83));
        zb1 zb1Var2 = this.G4;
        zb1Var2.getAdapter().c = false;
        zb1Var2.getAdapter().d = false;
        zb1Var2.getAdapter().e = false;
        e eVar = this.k1;
        boolean z = true;
        if (eVar instanceof ov1) {
            zb1Var2.getAdapter().n0 = false;
            ov1 ov1Var = (ov1) eVar;
            w47 adapter = zb1Var2.getAdapter();
            ov1Var.i();
            TLRPC.Chat chat = ov1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            zb1Var2.getAdapter().V(ov1Var.s8);
            w47 adapter2 = zb1Var2.getAdapter();
            if (ov1Var.e == null) {
                z = false;
            }
            adapter2.f0 = z;
        } else {
            zb1Var2.getAdapter().n0 = true;
            zb1Var2.getAdapter().V(null);
            zb1Var2.getAdapter().f0 = false;
        }
        zb1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, a87 a87Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (a87Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == a87Var && this.K2 == i) {
            return;
        }
        this.L2 = a87Var;
        if (a87Var != null && a87Var.z2()) {
            if (this.L2.I3()) {
                i = 2;
            } else if (this.L2.U2()) {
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
            e32 e32Var = (e32) arrayList.get(size);
            if ((e32Var != this.H1 || this.N) && e32Var != this.I1) {
                arrayList.remove(size);
                e32Var.w();
                ViewParent parent = e32Var.getParent();
                s12 s12Var = this.d;
                if (parent == s12Var) {
                    s12Var.removeView(e32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        c52 c52Var = this.C1;
        if (c52Var != null) {
            c52Var.setSendTransitionProgress(f);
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
        s12 s12Var;
        float f;
        qm0 qm0Var = this.h4;
        if (qm0Var.f == z) {
            aa4 aa4Var = qm0Var.h;
            if (aa4Var != null && aa4Var.h) {
                return;
            }
            float f2 = qm0Var.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f2 == f) {
                return;
            }
        }
        if (z2 && (s12Var = this.d) != null && s12Var.isAttachedToWindow()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.i4 = !z3;
        try {
            qm0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        hd hdVar = this.E4;
        if (hdVar != null) {
            this.E4 = null;
            hdVar.dismiss();
        }
        b82 b82Var = this.s1;
        if (b82Var != null) {
            hd hdVar2 = b82Var.x1;
            if (hdVar2 != null) {
                b82Var.x1 = null;
                hdVar2.dismiss();
            }
            r41 r41Var = b82Var.w1;
            if (r41Var != null && r41Var.isShowing()) {
                r41Var.X();
                r41Var.C0();
            }
        }
        b82 b82Var2 = this.t1;
        if (b82Var2 != null) {
            hd hdVar3 = b82Var2.x1;
            if (hdVar3 != null) {
                b82Var2.x1 = null;
                hdVar3.dismiss();
            }
            r41 r41Var2 = b82Var2.w1;
            if (r41Var2 != null && r41Var2.isShowing()) {
                r41Var2.X();
                r41Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().A(false, true);
        }
        dy1 dy1Var = this.m1;
        if (dy1Var != null) {
            this.m1 = null;
            dy1Var.f(false);
        }
        yx0 yx0Var = this.n1;
        if (yx0Var != null) {
            this.n1 = null;
            if (yx0Var.isShowing()) {
                yx0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        g12 g12Var = this.N1;
        if (g12Var != null) {
            gl.u1(g12Var.getEditText());
        }
        j12 j12Var = this.Y1;
        if (j12Var != null) {
            gl.u1(j12Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                gl.r(p1Var);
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
            s12 s12Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (s12Var != null) {
                i2 = s12Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(s12Var, property, gl.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, rn.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(q53.g);
            this.y.addListener(new dy(this, (byte) 0));
            nr7.e().k(nr7.j1, 512);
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
            j22 j22Var = chatAttachAlertPhotoLayout.d;
            if (j22Var.Z1 == 0 || j22Var.G0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.v1 = z;
        }
    }

    public final void Z(x12 x12Var) {
        c72 c72Var = this.w1;
        if (x12Var == c72Var) {
            c72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = c72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                c72Var.d0 = null;
            }
            c72Var.O.setAlpha(0.0f);
            c72Var.V = null;
            b72 b72Var = c72Var.M;
            ArrayList arrayList = b72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((a72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    z62 z62Var = (z62) arrayList2.get(i2);
                    kua kuaVar = z62Var.s;
                    if (kuaVar != null) {
                        kuaVar.b(z62Var.O.z);
                        z62Var.s = null;
                    }
                }
            }
            arrayList.clear();
            b72Var.c.clear();
            b72Var.h = new ArrayList();
            b72Var.d = new HashMap();
            b72Var.requestLayout();
            c72Var.f0();
        }
        x12Var.setVisibility(8);
        if (x12Var != this.p1) {
            ViewParent parent = x12Var.getParent();
            s12 s12Var = this.d;
            if (parent == s12Var) {
                s12Var.removeView(x12Var);
            }
        }
        x12Var.B();
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j22.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        gl.h2(ve6.M0(2131754917, "AccDescrAttachButton"));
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
        r7 r7Var = this.w2;
        if (r7Var != null) {
            this.v2.setTranslationY(0.0f);
            r7Var.setVisibility(8);
        }
    }

    public final void a1(long r20, java.lang.String r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j22.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = ve6.M0(2131752079, null);
        qx0 qx0Var = this.v2;
        qx0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        r7 r7Var = this.w2;
        if (r7Var != null) {
            qx0Var.setTranslationY(-gl.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof ov1) && ae2.V(((ov1) eVar).e)) {
            new p31(this.y2, this.a).f(fg7.s1(this.N2).l4.q1.f(), new sy1(this, eVar, (byte) 5)).j();
        }
    }

    @Override
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            tua tuaVar = this.R3;
            if (tuaVar != null) {
                tuaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(e22 e22Var, boolean z) {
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
            e22Var.c = ve6.M0(2131753943, null);
            e22Var.d = new gr0(this, (byte) 2);
            e22Var.e = (byte) 3;
        } else if (this.x2 || z2) {
            qx0 qx0Var = this.v2;
            if (qx0Var != null) {
                charSequence = qx0Var.getText();
            }
            e22Var.c = charSequence;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z2) {
                e22Var.d = new gr0(this, (byte) 3);
                e22Var.e = (byte) 2;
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
        e22Var.g = z4;
        if (z3 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z5 = true;
                e22Var.h = z5;
                if (z3 || !this.H0 || this.w2 == null) {
                    z6 = false;
                }
                e22Var.i = z6;
            }
        }
        z5 = false;
        e22Var.h = z5;
        if (z3) {
        }
        z6 = false;
        e22Var.i = z6;
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        g12 g12Var;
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
        x12 x12Var;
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
        d12 d12Var = this.M1;
        if (d12Var.getTag() != null) {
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
        d12Var.setTag(num);
        g12 g12Var2 = this.N1;
        if (g12Var2.getEditText().isFocused()) {
            j(g12Var2.getEditText());
        }
        g12Var2.m(true);
        this.Y1.m(true);
        d52 d52Var = this.i2;
        d12 d12Var2 = this.B2;
        d12 d12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                d12Var.setVisibility(0);
            }
            d12Var3.setVisibility(0);
        } else if (this.b2 && !d52Var.f) {
            d12Var2.setVisibility(0);
        }
        x12 x12Var2 = this.H1;
        if ((x12Var2 == this.p1 || x12Var2 == this.w1) && this.h1) {
            z4 = true;
        } else {
            z4 = false;
        }
        c12 c12Var = this.X1;
        f12 f12Var = this.L1;
        l12 l12Var = this.R1;
        float f20 = 1.0f;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z4) {
                c12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(d12Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(f12Var, property, f12));
            if (z && !z4) {
                f12Var.setVisibility(0);
                g12Var = g12Var2;
                arrayList.add(ObjectAnimator.ofFloat(f12Var, View.TRANSLATION_Y, 0.0f));
            } else {
                g12Var = g12Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(c12Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(d12Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(d12Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(d12Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(l12Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(l12Var, property3, f18));
            if (d52Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = gl.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(d12Var, property4, M2));
            } else if (this.b2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = gl.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(d12Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(d12Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new m02(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z4, (byte) 3));
            this.V1.start();
            i = 0;
        } else {
            g12Var = g12Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            d12Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            f12Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                f12Var.setVisibility(0);
                f3 = 0.0f;
                f12Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            d12Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            d12Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            d12Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            c12Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            c12Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            l12Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            l12Var.setScaleY(f9);
            if (d52Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = gl.M(48.0f);
                }
                d12Var.setTranslationY(M);
            } else if (this.b2 && ((x12Var = this.H1) == null || x12Var.X())) {
                if (z) {
                    f10 = gl.M(84.0f);
                } else {
                    f10 = f3;
                }
                d12Var2.setTranslationY(f10);
            }
            if (!z) {
                d12Var.setVisibility(4);
                d12Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        l12Var.g(i, z2);
        if (this.L2 != null) {
            M1 = 0;
        } else {
            M1 = fg7.s1(this.N2).M1(k0());
        }
        l12Var.i(f0() + this.H1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) g12Var.getLayoutParams();
        int max = Math.max(gl.M(48.0f), l12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            g12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        d22 d22Var = this.d3;
        if (d22Var != null && !this.B4) {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            d22Var.p(p1Var);
            return;
        }
        this.C4 = null;
        P0();
    }

    public final void d0() {
        x12 x12Var;
        if (this.E == 1) {
            ky kyVar = this.f3;
            float f = kyVar.t;
            tua tuaVar = this.R3;
            if (tuaVar != null) {
                this.R3 = null;
                tuaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            p12 p12Var = this.Q3;
            p12Var.getClass();
            p12Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            co1 co1Var = this.T3;
            this.T3 = null;
            if (co1Var != null) {
                co1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (x12Var = this.H1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new kk(this, x12Var, (byte) 7));
                ofFloat.addListener(new v5(this, x12Var, (byte) 14));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(q53.f);
                this.U3 = ofFloat;
                ofFloat.start();
                return;
            }
            kyVar.t = 0.0f;
            x12 x12Var2 = this.H1;
            if (x12Var2 != null) {
                x12Var2.setTranslationY(0.0f);
            }
        }
    }

    public final void d1(x12 x12Var) {
        long j = this.f2;
        x82 x82Var = this.U0;
        if (x12Var == x82Var) {
            j = x82Var.L;
        } else if (x12Var == this.p1) {
            j = 1;
        } else if (x12Var == this.r1) {
            j = 3;
        } else if (x12Var == this.v1) {
            j = 4;
        } else if (x12Var == this.q1) {
            j = 5;
        } else if (x12Var == this.u1) {
            j = 6;
        } else if (x12Var == this.s1) {
            j = 9;
        } else if (x12Var == this.x1) {
            j = 10;
        } else if (x12Var == this.y1) {
            j = 11;
        } else if (x12Var == this.t1) {
            j = 12;
        } else if (x12Var == this.z1) {
            j = 14;
        } else if (x12Var == this.A1) {
            j = 13;
        } else if (x12Var == this.B1) {
            j = 16;
        } else if (x12Var == this.C1) {
            j = 17;
        }
        e1(x12Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != nr7.T0 && i != nr7.Z4 && i != nr7.F1) {
            if (i == nr7.i5) {
                this.L0 = fg7.s1(bgc.t0).H0();
                return;
            }
            return;
        }
        c22 c22Var = this.E2;
        if (c22Var != null) {
            c22Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        j12 j12Var;
        g12 g12Var;
        if (!this.H1.x() && !this.N) {
            x12 x12Var = this.H1;
            c52 c52Var = this.C1;
            if (x12Var == c52Var && c52Var != null && !c52Var.W && c52Var.a1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.D1 = z;
            if (!z && (g12Var = this.N1) != null) {
                j(g12Var.getEditText());
            }
            if (!this.D1 && (j12Var = this.Y1) != null) {
                j(j12Var.getEditText());
            }
            e eVar = this.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            boolean z2 = this.F4;
            ysb ysbVar = this.a;
            if (!z2 && eVar != null && this.H1.getSelectedItemsCount() > 0 && !this.G0) {
                if (!this.D4) {
                    this.D4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, eVar.getParentActivity());
                    String M0 = ve6.M0(2131751356, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ve6.M0(2131751357, null);
                    alertDialog$Builder.j(ve6.M0(2131751363, null), new l02(this, (byte) 0));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), new l02(this, (byte) 3));
                    hdVar.setOnCancelListener(new os0(this, (byte) 3));
                    hdVar.O = new o1(this, (byte) 14);
                    this.E4 = hdVar;
                    hdVar.show();
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        aub.X(textView, ctb.q7, ysbVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                x12[] x12VarArr = this.F1;
                if (i >= x12VarArr.length) {
                    break;
                }
                x12 x12Var2 = x12VarArr[i];
                if (x12Var2 != null && this.H1 != x12Var2) {
                    x12Var2.x();
                }
                i++;
            }
            gl.p3(this, yn2.o(ctb.v0(ctb.a7, ysbVar), 0), true, new l02(this, (byte) 14));
            if (eVar != null) {
                gl.m3(this, eVar.isLightStatusBar());
            }
            this.i3 = false;
            super.dismiss();
            this.F4 = false;
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (!this.N) {
            if (editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                u(true, false);
                editTextBoldCursor.requestFocus();
                if (z) {
                    gl.d3(new sy1(this, editTextBoldCursor, (byte) 6));
                }
            } else if (i > 0) {
                gl.e3(new dt1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.A2 = false;
            }
        }
    }

    public final void e1(x12 x12Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        p62 p62Var;
        p62 p62Var2;
        e32 e32Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        j22 j22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (j22Var.z2 == null && j22Var.I1 == null && j22Var.V1 == null) {
            x12 x12Var2 = j22Var.H1;
            if (x12Var2 == x12Var) {
                x12Var2.V();
                return;
            }
            b82 b82Var = j22Var.t1;
            e eVar = j22Var.k1;
            if (x12Var == b82Var && !bgc.h(j22Var.N2).p()) {
                new np8(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            j22Var.w0.a(z2, z);
            j22Var.y0.h(Long.valueOf(j), z);
            j22Var.H2 = false;
            j22Var.F2 = false;
            j22Var.J2 = 0.0f;
            j22Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = j22Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            d12 d12Var = j22Var.B2;
            d12Var.setAlpha(1.0f);
            d12Var.setTranslationY(j22Var.J2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = j22Var.G1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((e32) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            j22Var.f2 = j;
            e12 e12Var = j22Var.C2;
            int childCount = e12Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = e12Var.getChildAt(i6);
                float f2 = f;
                if (childAt instanceof z12) {
                    ((z12) childAt).b(true);
                } else if (childAt instanceof y12) {
                    ((y12) childAt).a(true);
                }
                i6++;
                f = f2;
            }
            float f3 = f;
            j22Var.I1 = x12Var;
            kqa kqaVar = j22Var.h2;
            if (kqaVar != null) {
                kqaVar.w(false);
            }
            d52 d52Var = j22Var.i2;
            if (d52Var.d == f3) {
                j22Var.p1(j22Var.I1);
            }
            if (j22Var.I1.q() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (d52Var.g != z3) {
                d52Var.g = z3;
                d52Var.a();
            }
            j22Var.S();
            j22Var.H1.C();
            x12 x12Var3 = j22Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
            if (x12Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            j22Var.I1.T(j22Var.H1);
            j22Var.I1.setVisibility(0);
            j22Var.B(j22Var.I1);
            j22Var.K();
            if (x12Var.getParent() != null) {
                j22Var.d.removeView(j22Var.I1);
            }
            int indexOfChild = j22Var.d.indexOfChild(j22Var.H1);
            if (j22Var.I1.getParent() != j22Var.d) {
                O0(j22Var.I1);
                s12 s12Var = j22Var.d;
                x12 x12Var4 = j22Var.I1;
                if (x12Var4 != j22Var.u1) {
                    indexOfChild++;
                }
                s12Var.addView(x12Var4, indexOfChild, uxe.c(-1.0f, -1));
            }
            gr0 gr0Var = new gr0(j22Var, (byte) 7);
            x12 x12Var5 = j22Var.H1;
            boolean z4 = x12Var5 instanceof c72;
            p12 p12Var = j22Var.j1;
            if (!z4 && !(j22Var.I1 instanceof c72)) {
                if (z) {
                    AnimatorSet animatorSet = j22Var.p2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        j22Var.p2 = null;
                    }
                    j22Var.S0 = false;
                    if (d52Var.f) {
                        d52Var.f = false;
                        j22Var.u0.a(false, true);
                        if (j22Var.b2 && j22Var.M1.getTag() == null) {
                            d12Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            gl.m3(j22Var, eVar.isLightStatusBar());
                        }
                    }
                    j22Var.T();
                    ky kyVar = j22Var.f3;
                    kyVar.p = Math.max(kyVar.k[0], f3);
                    kyVar.q = kyVar.u;
                    kyVar.n = f3;
                    kyVar.o = f3;
                    kyVar.m = true;
                    j22Var.I1.setAlpha(f3);
                    x12 x12Var6 = j22Var.H1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(j22Var.H1, p12Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(d52Var, d52.i, d52Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(q53.f);
                    j22Var = this;
                    animatorSet2.addListener(new o12(j22Var, kyVar, gr0Var, x12Var6, (byte) 0));
                    j22Var.z2 = animatorSet2;
                    x12 x12Var7 = j22Var.H1;
                    p12Var.getClass();
                    p12Var.a(x12Var7, valueOf);
                    animatorSet2.start();
                } else {
                    x12Var5.setAlpha(f3);
                    gr0Var.run();
                    j22Var.u1();
                    j22Var.d.invalidate();
                }
            } else {
                int max = Math.max(j22Var.I1.getWidth(), j22Var.H1.getWidth());
                x12 x12Var8 = j22Var.I1;
                if (x12Var8 instanceof c72) {
                    x12Var8.setTranslationX(max);
                    x12 x12Var9 = j22Var.H1;
                    if ((x12Var9 instanceof ChatAttachAlertPhotoLayout) && (p62Var2 = ((ChatAttachAlertPhotoLayout) x12Var9).e0) != null) {
                        p62Var2.setVisibility(4);
                    }
                } else {
                    j22Var.H1.setTranslationX(-max);
                    x12 x12Var10 = j22Var.I1;
                    if (x12Var10 == chatAttachAlertPhotoLayout && (p62Var = ((ChatAttachAlertPhotoLayout) x12Var10).e0) != null) {
                        p62Var.setVisibility(0);
                    }
                }
                j22Var.I1.setAlpha(1.0f);
                j22Var.H1.setAlpha(1.0f);
                x12 x12Var11 = j22Var.H1;
                if (z) {
                    p12Var.getClass();
                    p12Var.a(x12Var11, valueOf);
                    j22Var.d.getViewTreeObserver().addOnPreDrawListener(new gg1(j22Var, x12Var, gr0Var, (byte) 1));
                } else {
                    x12Var11.E(1.0f);
                    j22Var.I1.E(1.0f);
                    j22Var.H1.t();
                    j22Var.I1.t();
                    j22Var.d.invalidate();
                    x12 x12Var12 = j22Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    p12Var.getClass();
                    p12Var.a(x12Var12, valueOf2);
                    gr0Var.run();
                }
            }
            a aVar = j22Var.g2;
            if (aVar != null) {
                boolean z5 = x12Var instanceof e32;
                if (z5) {
                    e32Var = (e32) x12Var;
                } else {
                    e32Var = null;
                }
                if (e32Var != null && e32Var.i0) {
                    int customActionBarColorKey = e32Var.getCustomActionBarColorKey();
                    ysb ysbVar = j22Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = ctb.v0(customActionBarColorKey, ysbVar);
                    } else {
                        customActionBarBackground = e32Var.getCustomActionBarBackground();
                    }
                    int i7 = customActionBarBackground;
                    boolean z6 = e32Var.l0;
                    j22Var.b1 = z6;
                    j22Var.m3 = i7;
                    j22Var.l3 = true;
                    dw0 dw0Var = new dw0();
                    if (z6) {
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    dw0Var.c(dw0Var.a, i2, ysbVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    dw0Var.c(dw0Var.b, i3, ysbVar);
                    aVar.updateColors();
                    dw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (kqaVar != null) {
                        int a = dw0Var.a(ctb.G6);
                        kqaVar.setTitleColor(a);
                        i = 0;
                        kqaVar.d0(a, false);
                        kqaVar.c0(dw0Var.a(ctb.u8), false);
                        kqaVar.h0();
                    } else {
                        i = 0;
                    }
                    j22Var.N(i7);
                } else {
                    i = 0;
                    if (j22Var.l3) {
                        j22Var.l3 = false;
                        j22Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        j22Var.v1();
                        j22Var.B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = gl.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = gl.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final int f0() {
        e87 e87Var;
        c87 c87Var;
        e eVar = this.k1;
        if (!(eVar instanceof ov1) || (e87Var = ((ov1) eVar).x5) == null || (c87Var = e87Var.b) == null) {
            return 0;
        }
        return c87Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        j22 j22Var;
        if (this.s1 == null) {
            j22Var = this;
            b82 b82Var = new b82(j22Var, getContext(), false, this.a, bool);
            j22Var.s1 = b82Var;
            j22Var.F1[1] = b82Var;
            b82Var.setDelegate(new l02(j22Var, (byte) 18));
        } else {
            j22Var = this;
        }
        j22Var.e1(j22Var.s1, 9L, z);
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
        d12 d12Var;
        d12 d12Var2;
        d12 d12Var3;
        hn hnVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr == null && (d12Var = this.M1) != null && (d12Var2 = this.Q1) != null && (d12Var3 = this.B2) != null && (hnVar = this.I2) != null && (radialProgressView = this.G2) != null) {
            View[] viewArr2 = {d12Var, d12Var2, d12Var3, hnVar, radialProgressView};
            this.p3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        f22 f22Var = this.o3;
        int i3 = f22Var.c - i;
        if (i3 > 0) {
            x12 x12Var = this.H1;
            if (x12Var != null) {
                recyclerView = x12Var.getKeyboardList();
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
                f22Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<cub> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            x12[] x12VarArr = this.F1;
            if (i < x12VarArr.length) {
                x12 x12Var = x12VarArr[i];
                if (x12Var != null && (themeDescriptions = x12Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new cub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.i5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            return ((ov1) eVar).e;
        }
        return fg7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.v3 = false;
        x12 x12Var = this.u3;
        if (x12Var != null) {
            this.u3 = null;
            x12Var.H();
        }
        x12 x12Var2 = this.H1;
        if (x12Var2 == null) {
            return;
        }
        this.u3 = x12Var2;
        f22 f22Var = this.o3;
        int i2 = f22Var.a;
        int i3 = this.b0;
        if (i3 < 0) {
            i3 = this.T.g;
        }
        this.w3 = Math.max(i2, Math.max(0, i3 - this.T.e));
        this.x3 = f22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof e32) && !this.H2) {
            if (z) {
                i = 8;
            }
            this.B2.setVisibility(i);
        }
        this.u3.I(z);
    }

    public final float i0() {
        d12 d12Var = this.M1;
        float alpha = 1.0f - d12Var.getAlpha();
        return d12Var.getMeasuredHeight() - (alpha * (d12Var.getMeasuredHeight() - gl.M(84.0f)));
    }

    public final void i1() {
        x12 x12Var;
        int i;
        int i2;
        if (this.N1 != null && this.Y1 != null && (x12Var = this.H1) != null) {
            boolean z = true;
            if (x12Var.getOwnEmojiPanelView() != null) {
                if (this.H1.p()) {
                    i2 = this.H1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                uv3 j0 = j0();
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
            ay ayVar = this.H;
            if (i2 > 0) {
                this.q3 = false;
                if (ayVar.w != i2 || ayVar.s == 1 || this.r3) {
                    this.r3 = false;
                    ayVar.g(i2);
                    t0(r0());
                }
            } else if (ayVar.w != 0 && !this.r3) {
                this.r3 = true;
                if (!this.q3 || this.G) {
                    z = false;
                }
                ayVar.i(z);
            }
        }
    }

    public final uv3 j0() {
        x12 x12Var;
        if (this.h1 && ((x12Var = this.H1) == this.p1 || x12Var == this.w1)) {
            return this.Y1;
        }
        return this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        if (eVar instanceof ov1) {
            return ((ov1) eVar).a();
        }
        return this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        x12 x12Var;
        float f;
        int i;
        boolean z3;
        this.u0.a(z, z2);
        d52 d52Var = this.i2;
        if (z != d52Var.f) {
            d52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            d12 d12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                d12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    if (this.h3) {
                        i = ctb.kh;
                    } else {
                        i = ctb.h5;
                    }
                    if (yn2.h(ctb.v0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gl.m3(this, z3);
                } else {
                    gl.m3(this, eVar.isLightStatusBar());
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
                animatorSet2.setDuration(Math.abs(f - d52Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                pm pmVar = d52.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(d52Var, pmVar, f2));
                this.p2.playTogether(arrayList);
                this.p2.addListener(new y7((byte) 15, this, z));
                this.p2.setInterpolator(q53.g);
                this.p2.setDuration(220L);
                this.p2.start();
                return;
            }
            if (z && this.b2 && ((x12Var = this.H1) == null || x12Var.X())) {
                d12Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            d52Var.b(f2);
        }
    }

    public final int l0() {
        c12 c12Var;
        int N0 = N0() + gl.M(7.0f);
        if (this.h1 && (c12Var = this.X1) != null && c12Var.getVisibility() == 0 && c12Var.getAlpha() > 0.0f) {
            return gl.V1(c12Var.getAlpha(), N0, c12Var.getMeasuredHeight() + gl.M(11.0f) + gl.M(1.0f) + m0());
        }
        return N0;
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        g12 g12Var = this.N1;
        g12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            x12 x12Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((x12Var == chatAttachAlertPhotoLayout || x12Var == this.w1) && this.h1) {
                c12 c12Var = this.X1;
                alpha = (c12Var.getAlpha() * c12Var.getMeasuredHeight()) + (c12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-g12Var.getHeight()) - this.o3.a;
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
        return (gl.M(6.0f) + (gl.M(23.0f) + ((N0() / 2) - gl.M(1.0f)))) - gl.M(11.0f);
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j22.m1(int):void");
    }

    public final tqa n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            tqa tqaVar = new tqa(getContext());
            this.k2 = tqaVar;
            this.d.addView(tqaVar, uxe.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        uv3 uv3Var;
        x34 x34Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uv3Var = this.N1;
            } else {
                uv3Var = this.Y1;
            }
            if (uv3Var != null) {
                x34Var = uv3Var.getEmojiView();
            } else {
                x34Var = null;
            }
            if (x34Var != null && x34Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.T.e) {
                    max = height - x34Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - x34Var.getTop());
                }
                if (x34Var.getTranslationY() != max) {
                    x34Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0(x12 x12Var) {
        int q0 = (q0() + x12Var.getButtonsHideOffset()) - gl.M(13.0f);
        if (x12Var == this.p1) {
            return Math.min(q0, l0());
        }
        return q0;
    }

    public final void o1() {
        q15 q15Var = this.d1;
        if (q15Var != null) {
            q15Var.updateColors();
            q15Var.invalidateSelf();
        }
        q15 q15Var2 = this.c1;
        if (q15Var2 != null) {
            q15Var2.updateColors();
            q15Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i < arrayList.size()) {
                ((q15) arrayList.get(i)).updateColors();
                ((q15) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        kqa kqaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.j2 || (kqaVar = this.h2) == null || !kqaVar.S()) {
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
            gl.m3(this, eVar.isLightStatusBar());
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
        ysb ysbVar = this.a;
        if (z) {
            return ctb.v0(ctb.kh, ysbVar);
        }
        if (ysbVar != null) {
            o = ysbVar.b();
        } else {
            o = ctb.I.o();
        }
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            long longValue = ((Long) ca6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += ca6Var.c();
            }
        }
        float a = aze.a(f, 0.0f, 1.0f);
        int v0 = ctb.v0(ctb.h5, ysbVar);
        if (o) {
            i = ctb.a7;
        } else {
            i = ctb.i5;
        }
        return yn2.f(a, v0, ctb.v0(i, ysbVar));
    }

    public final void p1(x12 x12Var) {
        boolean z;
        kqa kqaVar;
        if (x12Var != null && !x12Var.a0()) {
            z = false;
        } else {
            z = true;
        }
        d52 d52Var = this.i2;
        if (d52Var != null && d52Var.h != z) {
            d52Var.h = z;
            d52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (kqaVar = this.h2) != null) {
                kqaVar.w(false);
            }
            this.g2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j22.q():void");
    }

    public final int q0() {
        int i;
        c12 c12Var = this.X1;
        if (c12Var != null) {
            i = (int) (c12Var.getAlpha() * c12Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void q1(x12 x12Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        x12 x12Var2;
        if (x12Var != null && (currentItemTop = x12Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (x12Var == this.H1) {
                this.Y3 = currentItemTop;
                RecyclerView recyclerView2 = this.E3;
                if (recyclerView2 != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView2.getScrollState() == 0))) {
                    this.E3 = null;
                    this.D3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x12Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int A = m00.A(11.0f, i2, currentItemTop);
            x12 x12Var3 = this.H1;
            if (x12Var3 == x12Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((x12Var3 instanceof c72) || (this.I1 instanceof c72)) {
                Object obj = this.z2;
                if ((obj instanceof tua) && ((tua) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.f3.b;
            if (iArr[c] != A || z) {
                iArr[c] = A;
                this.d.invalidate();
            }
            if (i != 0 && x12Var == (x12Var2 = this.H1)) {
                if (x12Var2 != null) {
                    recyclerView = x12Var2.getKeyboardList();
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
        zk7 zk7Var;
        if (this.p1 != null && (zk7Var = this.r2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.h0();
            zk7Var.e = z2;
            if (!z) {
                zk7Var.f.a(z2);
            }
            zk7Var.invalidateSelf();
            F(true);
        }
    }

    public final float s0(ky kyVar) {
        int N0 = N0();
        float M = N0 - ((N0 - gl.M(46.0f)) / 2.0f);
        return Math.max(M, (kyVar.u - this.X1.getTop()) + gl.S1(gl.V1(this.g4, gl.M(13.0f), m0()) + gl.M(9.0f), M - gl.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        x12 x12Var = this.p1;
        if (z) {
            if (!this.N0) {
                return;
            }
            if (this.w1 == null) {
                Context context = getContext();
                ysb ysbVar = this.z0;
                if (ysbVar == null) {
                    ysbVar = this.a;
                }
                ?? x12Var2 = new x12(this, ysbVar, context);
                x12Var2.P = 0.0f;
                x12Var2.Q = 0.0f;
                x12Var2.R = 0.0f;
                x12Var2.S = 0.0f;
                x12Var2.T = 0.0f;
                x12Var2.U = 0.0f;
                x12Var2.V = null;
                x12Var2.W = false;
                x12Var2.b0 = 0.0f;
                x12Var2.f0 = false;
                x12Var2.h0 = Integer.MIN_VALUE;
                x12Var2.i0 = false;
                j22 j22Var = x12Var2.d;
                x12Var2.j0 = !j22Var.o();
                x12Var2.J = ysbVar;
                x12Var2.n = true;
                x12Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                x12Var2.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = ctb.j5;
                ysb ysbVar2 = x12Var2.c;
                aub.X(textView, i, ysbVar2);
                textView.setText(ve6.M0(2131753943, null));
                textView.setTypeface(gl.o());
                textView.setCompoundDrawablePadding(gl.M(4.0f));
                textView.setPadding(0, 0, gl.M(10.0f), 0);
                textView.setAlpha(0.0f);
                eu euVar = new eu(x12Var2, context, ysbVar2, (byte) 10);
                x12Var2.K = euVar;
                euVar.setAdapter(new ir(x12Var2, (byte) 3));
                b86 b86Var = new b86(1, false);
                x12Var2.L = b86Var;
                euVar.setLayoutManager(b86Var);
                euVar.setClipChildren(false);
                euVar.setClipToPadding(false);
                euVar.setOverScrollMode(2);
                euVar.setVerticalScrollBarEnabled(false);
                b72 b72Var = new b72(x12Var2, context);
                x12Var2.M = b72Var;
                b72Var.setClipToPadding(true);
                b72Var.setClipChildren(true);
                x12Var2.addView(euVar, uxe.c(-1.0f, -1));
                x12Var2.setBlur3Capture(euVar);
                x12Var2.e0 = j22Var.p1;
                b72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x12Var2.e0;
                b72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                b72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                b72Var.c();
                UndoView undoView = new UndoView(context, null, false, j22Var.z0);
                x12Var2.N = undoView;
                undoView.setEnterOffsetMargin(gl.M(32.0f));
                x12Var2.addView(undoView, uxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                x12Var2.c0 = context.getResources().getDrawable(2131232568);
                this.w1 = x12Var2;
                x12Var2.bringToFront();
            }
            x12 x12Var3 = this.H1;
            c72 c72Var = this.w1;
            if (x12Var3 != c72Var) {
                x12Var = c72Var;
            }
            d1(x12Var);
            return;
        }
        d1(x12Var);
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
        f22 f22Var = this.o3;
        if (i > f22Var.c) {
            f22Var.c = i;
            s12 s12Var = this.d;
            if (s12Var != null) {
                s12Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        x12 x12Var = this.H1;
        if (x12Var != null && this.i2 != null && this.Y3 != Integer.MAX_VALUE && !this.f3.m) {
            x12 x12Var2 = this.I1;
            if (x12Var2 == null || (!(x12Var instanceof c72) && !(x12Var2 instanceof c72))) {
                this.Z3 = q0();
                if (this.E3 == null) {
                    if (mm9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        uv3 j0;
        this.L3 = true;
        K();
        s12 s12Var = this.d;
        if (s12Var != null) {
            view = s12Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.G) {
            j(view);
        }
        x12 x12Var = this.H1;
        if ((x12Var == null || !x12Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        c12 c12Var = this.X1;
        if (c12Var == null) {
            return;
        }
        c12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            R();
        } else if (i == 3) {
            Q();
        } else if (i == 4) {
            Q();
        } else if (i == 5) {
            Q();
            l12 l12Var = this.R1;
            if (l12Var != null) {
                l12Var.setEphemeralFactor(f);
                l12Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.g4 = f;
            d52 d52Var = this.i2;
            if (d52Var != null && d52Var.e != f) {
                d52Var.e = f;
                d52Var.a();
            }
            s12 s12Var = this.d;
            if (s12Var != null) {
                s12Var.invalidate();
            }
        }
    }

    public final void v0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j22.v0():void");
    }

    public final void v1() {
        int i;
        int i2;
        kqa kqaVar = this.h2;
        if (kqaVar == null) {
            return;
        }
        boolean z = this.h3;
        if (z) {
            i = ctb.Yg;
        } else {
            i = ctb.j5;
        }
        ysb ysbVar = this.a;
        int v0 = ctb.v0(i, ysbVar);
        kqaVar.setTitleColor(v0);
        kqaVar.d0(v0, false);
        if (z) {
            i2 = ctb.Zg;
        } else {
            i2 = ctb.I5;
        }
        kqaVar.c0(ctb.v0(i2, ysbVar), false);
        kqaVar.updateColors();
    }

    public final boolean w0() {
        if (this.h1) {
            x12 x12Var = this.H1;
            if (x12Var == this.p1 || x12Var == this.w1) {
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
        if (i > gl.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final boolean y0(View view) {
        x12 x12Var = this.H1;
        if (r0() > this.T.e && this.I1 == null && J(x12Var) && x12Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public j22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
