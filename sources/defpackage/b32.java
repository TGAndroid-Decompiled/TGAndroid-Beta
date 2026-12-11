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
public class b32 extends gz implements nu7, qy0, za4 {
    public final io A0;
    public i52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final io B0;
    public q92 B1;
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
    public final pa6 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final u22 E2;
    public RecyclerView E3;
    public ce E4;
    public final rc F0;
    public final p22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public wc1 G4;
    public boolean H0;
    public p22 H1;
    public boolean H2;
    public int H3;
    public final m35 H4;
    public boolean I0;
    public p22 I1;
    public final io I2;
    public int I3;
    public final q45 I4;
    public int J0;
    public final rm0 J1;
    public float J2;
    public RecyclerView J3;
    public final s45 J4;
    public c K0;
    public final rm0 K1;
    public int K2;
    public final y K3;
    public final tm0 K4;
    public int L0;
    public final x12 L1;
    public ca7 L2;
    public boolean L3;
    public final ic0 L4;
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
    public final yl1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final v12 Q1;
    public boolean Q2;
    public final h22 Q3;
    public jt5 R0;
    public final d22 R1;
    public boolean R2;
    public zxa R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final q68 T0;
    public final RectF T1;
    public boolean T2;
    public wo1 T3;
    public r92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public lt5 V0;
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
    public final md a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final vy b4;
    public final e45 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final e45 d1;
    public boolean d2;
    public v22 d3;
    public final Paint d4;
    public final t12 e1;
    public final float e2;
    public i82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final hz f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final qta h2;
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
    public zta k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final xta l2;
    public boolean l3;
    public Runnable l4;
    public wy1 m1;
    public final xta m2;
    public int m3;
    public byte m4;
    public vy0 n1;
    public final xta n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final xta o2;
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
    public final zm7 r2;
    public boolean r3;
    public float r4;
    public final on0 s0;
    public v82 s1;
    public final t7 s2;
    public boolean s3;
    public boolean s4;
    public final on0 t0;
    public v82 t1;
    public xl5 t2;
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
    public final ri9 y0;
    public a92 y1;
    public final k22 y2;
    public boolean y3;
    public File y4;
    public fw1 z0;
    public i52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public b32(Context context, e eVar, boolean z, boolean z2, boolean z3, final ewb ewbVar) {
        super(context, ewbVar);
        q45 q45Var;
        tm0 tm0Var;
        tm0 tm0Var2;
        v45 v45Var;
        v45 v45Var2;
        m35 m35Var;
        boolean z4;
        int i;
        int i2;
        hr hrVar;
        int M;
        r63 r63Var = r63.h;
        this.s0 = new on0(0, this, r63Var, 380L, false);
        this.t0 = new on0(1, this, r63Var, 380L, false);
        this.u0 = new on0(2, this, r63Var, 380L, false);
        this.v0 = new on0(3, this, r63Var, 380L, false);
        this.w0 = new on0(4, this, r63Var, 380L, true);
        this.x0 = new on0(5, this, r63Var, 320L, false);
        ri9 ri9Var = new ri9(new e12(this, (byte) 1), r63Var, 380L);
        this.y0 = ri9Var;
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
        ou9 ou9Var = new ou9(this, (byte) 22);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = djc.t0;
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
        this.c3 = am.M(85.0f);
        this.f3 = new hz();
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
        xhd xhdVar = new xhd(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new yl1(this, (byte) 3);
        this.Q3 = new h22(this, (byte) 1);
        this.Y3 = Integer.MAX_VALUE;
        this.Z3 = Integer.MIN_VALUE;
        this.a4 = new md(this, (byte) 3);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new on0(6, this, r63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        s45 s45Var = new s45();
        this.J4 = s45Var;
        s45Var.a(jwb.w0(jwb.d6, this.a));
        this.e.G.add(new w35(s45Var, new e12(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && uma.f()) {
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
            tm0Var = new tm0(v45Var3, v45Var, s45Var);
            this.K4 = tm0Var;
            tm0Var.k = true;
            if (ae6.e(262144)) {
                M = am.M(8.0f);
            } else {
                M = am.M(48.0f);
            }
            int i4 = M;
            tm0Var.d = i4;
            tm0Var.e = i4;
            tm0 tm0Var3 = new tm0(v45Var, v45Var, s45Var);
            m35Var = m35Var2;
            tm0Var3.k = true;
            int M2 = am.M(48.0f);
            tm0Var3.d = M2;
            tm0Var3.e = M2;
            tm0Var2 = tm0Var3;
            v45Var2 = v45Var3;
        } else {
            this.H4 = null;
            q45Var = u45.a;
            this.I4 = q45Var;
            tm0Var = new tm0(s45Var, s45Var, s45Var);
            this.K4 = tm0Var;
            tm0Var2 = new tm0(s45Var, s45Var, s45Var);
            v45Var = null;
            v45Var2 = null;
            m35Var = null;
        }
        q45 q45Var2 = q45Var;
        this.L4 = new ic0(this, (byte) 4);
        this.b4 = new vy(this.s, this.r);
        this.f4 = jwb.w0(jwb.h5, this.a);
        this.h3 = z;
        if ((eVar instanceof hw1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.l1 = z4;
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        ru7.f(i3).b(this, ru7.V0);
        ru7.f(i3).b(this, ru7.b5);
        ru7.f(i3).b(this, ru7.k5);
        ru7.f(i3).b(this, ru7.H1);
        arrayList.add(rect);
        k22 k22Var = new k22(this, context);
        this.y2 = k22Var;
        k22Var.setDelegate(new l22(this));
        this.d = k22Var;
        k22Var.addOnAttachStateChangeListener(new hd(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        k22 k22Var2 = this.d;
        int i5 = this.w;
        k22Var2.setPadding(i5, 0, i5, 0);
        a aVar = new a(context, ewbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(am.M(46.0f));
        aVar.setBackButtonDrawable(new oe0(false));
        int i6 = jwb.j5;
        hxb.l(aVar, 1, i6, ewbVar);
        tm0 tm0Var4 = tm0Var2;
        int i7 = jwb.I5;
        hxb.l(aVar, 3, i7, ewbVar);
        hxb.l(aVar, 5, i6, ewbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new m22(this, (byte) 0));
        qta qtaVar = new qta(context, ewbVar);
        this.h2 = qtaVar;
        tm0 tm0Var5 = tm0Var;
        qtaVar.setBackButtonDrawable(new oe0(false));
        qtaVar.setTitleGlass(true);
        qtaVar.setAlpha(0.0f);
        qtaVar.setVisibility(4);
        qtaVar.setMenuOverlayProvider(new gh0(this, (byte) 1));
        this.i2 = new v52(aVar, qtaVar, ou9Var);
        qtaVar.setActionBarMenuOnItemClick(new m22(this, (byte) 1));
        xta a = qtaVar.D().a(-100, 2131231250);
        this.l2 = a;
        a.setContentDescription(jh6.M0(2131754834, null));
        a.Y(false, false);
        wta menu = qtaVar.getMenu();
        zm7 zm7Var = new zm7();
        this.r2 = zm7Var;
        menu.getClass();
        xta b = menu.b(-101, 0, null, zm7Var, am.M(48.0f), null);
        this.m2 = b;
        b.setContentDescription(jh6.M0(2131754834, null));
        b.Y(false, false);
        xta a2 = qtaVar.getMenu().a(-102, 2131232512);
        this.n2 = a2;
        a2.setContentDescription(jh6.M0(2131745492, null));
        a2.Y(false, false);
        xta a3 = qtaVar.getMenu().a(-103, 2131231250);
        this.o2 = a3;
        a3.setContentDescription(jh6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        v45 v45Var4 = v45Var;
        t7 t7Var = new t7(context, null, 0, jwb.w0(i6, this.a), false, ewbVar);
        this.q2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(jh6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new e12(this, (byte) 11));
        t7Var.setAdditionalYOffset(am.M(72.0f));
        t7Var.setTranslationX(am.M(1.0f));
        pg0 f0 = jwb.f0(jwb.w0(i7, this.a), 6, -1);
        dxb M3 = hxb.M(i7);
        t7Var.setBackground(f0);
        hxb.j(t7Var, f0, null, M3, ewbVar);
        t7 t7Var2 = new t7(context, null, 0, jwb.w0(i6, this.a), false, ewbVar);
        this.s2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new zm7());
        t7Var2.setContentDescription(jh6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(am.M(72.0f));
        t7Var2.setTranslationX(-am.M(3.0f));
        pg0 f02 = jwb.f0(jwb.w0(i7, this.a), 6, -1);
        dxb M4 = hxb.M(i7);
        t7Var2.setBackground(f02);
        hxb.j(t7Var2, f02, null, M4, ewbVar);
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vt6) {
                                        vt6 vt6Var = (vt6) entry.getValue();
                                        if (vt6Var.d()) {
                                            vt6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i9);
                                                if (childAt instanceof of8) {
                                                    of8 of8Var = (of8) childAt;
                                                    if (of8Var.getPhotoEntry() == vt6Var) {
                                                        of8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                uma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            b32Var.r1(true);
                            xta xtaVar = b32Var.m2;
                            qta qtaVar2 = b32Var.h2;
                            xl5 xl5Var = b32Var.t2;
                            if (xl5Var != null) {
                                xl5Var.f(true);
                            }
                            xl5 xl5Var2 = new xl5(b32Var.getContext(), 1);
                            b32Var.t2 = xl5Var2;
                            if (!h0) {
                                i8 = 2131748559;
                            } else {
                                i8 = 2131748560;
                            }
                            xl5Var2.u(am.V2(jh6.M0(i8, null)));
                            b32Var.t2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((xtaVar.getWidth() / 2.0f) + (xtaVar.getX() + (qtaVar2.getMenu().getTranslationX() + qtaVar2.getMenu().getX())))) - am.M(14.0f)));
                            b32Var.t2.setTranslationY(((qtaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - am.M(54.0f));
                            xl5 xl5Var3 = b32Var.t2;
                            xl5Var3.r0 = new gz1(b32Var, xl5Var2, (byte) 5);
                            b32Var.d.addView(xl5Var3, b1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i6;
            t7 t7Var3 = new t7(context, null, 0, jwb.w0(i6, this.a), false, ewbVar);
            this.u2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(2131232512);
            t7Var3.setContentDescription(jh6.M0(2131745492, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-am.M(42.0f));
            pg0 f03 = jwb.f0(jwb.w0(i7, this.a), 6, -1);
            dxb M5 = hxb.M(i7);
            t7Var3.setBackground(f03);
            hxb.j(t7Var3, f03, null, M5, ewbVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        } else {
            i = i6;
        }
        t7 t7Var4 = new t7(context, null, 0, jwb.w0(i, this.a), false, ewbVar);
        this.w2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(2131231250);
        t7Var4.setContentDescription(jh6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        pg0 f04 = jwb.f0(jwb.w0(i7, this.a), 3, -1);
        dxb M6 = hxb.M(i7);
        t7Var4.setBackground(f04);
        hxb.j(t7Var4, f04, null, M6, ewbVar);
        t7Var4.e(1, 2131232054, jh6.M0(2131744453, null)).setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                hw1 hw1Var;
                byte b2 = r3;
                ewb ewbVar2 = ewbVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, ewbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i8 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i8;
                        r02.n = z7;
                        if (!b32Var.d3.w()) {
                            am.w1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = kgb.w(b32Var.N2, "webp");
                        Point point = am.q;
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
                            lf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        vt6 vt6Var = new vt6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(vt6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, vt6Var);
                        if (eVar2 instanceof hw1) {
                            hw1Var = (hw1) eVar2;
                        } else {
                            hw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, s12Var, hw1Var);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        y12 y12Var = b32Var.N1;
                        if (y12Var != null) {
                            li7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), ewbVar2);
                            b1Var.k1(y12Var.getText());
                            b1Var.a2 = new xkc() {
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
                            li7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), ewbVar2);
                            b1Var2.k1(b22Var.getText());
                            b1Var2.a2 = new xkc() {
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
        t7Var4.setMenuYOffset(am.M(-12.0f));
        t7Var4.setAdditionalXOffset(am.M(12.0f));
        ny0 ny0Var = new ny0((byte) 2, context, this);
        this.v2 = ny0Var;
        ny0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, ewbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        p22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, b1f.c(-1.0f, -1));
        t12 t12Var = new t12(this, context, (byte) 0);
        this.e1 = t12Var;
        this.d.addView(t12Var, b1f.g());
        u12 u12Var = new u12(context);
        this.X1 = u12Var;
        this.d.addView(u12Var, b1f.e(-1, -2, 55));
        this.d.addView(aVar, b1f.c(-2.0f, -1));
        this.d.addView(qtaVar, b1f.c(-2.0f, -1));
        v12 v12Var = new v12(this, context, (byte) 0);
        this.B2 = v12Var;
        w12 w12Var = new w12(this, context);
        this.C2 = w12Var;
        w12Var.setClipChildren(true);
        w12Var.setClipToPadding(false);
        u22 u22Var = new u22(this, context);
        this.E2 = u22Var;
        w12Var.setAdapter(u22Var);
        pa6 pa6Var = new pa6(0, false);
        this.D2 = pa6Var;
        w12Var.setLayoutManager(pa6Var);
        w12Var.setVerticalScrollBarEnabled(false);
        w12Var.setHorizontalScrollBarEnabled(false);
        w12Var.setItemAnimator(null);
        w12Var.setLayoutAnimation(null);
        hxb.l(w12Var, 21, jwb.A5, ewbVar);
        w12Var.z2 = true;
        w12Var.setOverScrollMode(2);
        y35 y35Var = this.e;
        tm0Var5.j = y35Var;
        tm0Var4.j = y35Var;
        v45 v45Var5 = v45Var2;
        e45 a4 = oh0.a(y35Var, q45Var2, s45Var, t12Var);
        this.c1 = a4;
        e45 c = oh0.c(this.e, q45Var2, s45Var, t12Var, am.M(72.0f), am.M(96.0f), am.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        rm0 c2 = tm0Var5.c(v12Var, o2e.g(ewbVar), false);
        c2.s(am.M(28.0f));
        c2.r(am.M(7.0f));
        v12Var.setBackground(c2);
        w12Var.setPadding(am.M(11.0f), am.M(11.0f), am.M(11.0f), am.M(11.0f));
        w12Var.setClipToOutline(true);
        rj rjVar = gqc.a;
        w12Var.setOutlineProvider(new eqc(am.M(11.0f), am.M(28.0f)));
        w12Var.setImportantForAccessibility(1);
        v12Var.addView(w12Var, b1f.g());
        this.d.addView(v12Var, b1f.e(-1, 70, 81));
        w12Var.setOnItemClickListener(new l0(this, ewbVar, (byte) 8));
        w12Var.setOnItemLongClickListener(new e12(this, (byte) 2));
        io ioVar = new io(context, true, false, true);
        this.I2 = ioVar;
        ioVar.setVisibility(8);
        ioVar.setAlpha(0.0f);
        ioVar.setGravity(17);
        ioVar.setTypeface(am.o());
        int M7 = am.M(16.0f);
        ioVar.setPadding(M7, 0, M7, 0);
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setOnClickListener(new View.OnClickListener(this) {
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vt6) {
                                        vt6 vt6Var = (vt6) entry.getValue();
                                        if (vt6Var.d()) {
                                            vt6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof of8) {
                                                    of8 of8Var = (of8) childAt;
                                                    if (of8Var.getPhotoEntry() == vt6Var) {
                                                        of8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                uma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            xta xtaVar = b32Var.m2;
                            qta qtaVar2 = b32Var.h2;
                            xl5 xl5Var = b32Var.t2;
                            if (xl5Var != null) {
                                xl5Var.f(true);
                            }
                            xl5 xl5Var2 = new xl5(b32Var.getContext(), 1);
                            b32Var.t2 = xl5Var2;
                            if (!h0) {
                                i8 = 2131748559;
                            } else {
                                i8 = 2131748560;
                            }
                            xl5Var2.u(am.V2(jh6.M0(i8, null)));
                            b32Var.t2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((xtaVar.getWidth() / 2.0f) + (xtaVar.getX() + (qtaVar2.getMenu().getTranslationX() + qtaVar2.getMenu().getX())))) - am.M(14.0f)));
                            b32Var.t2.setTranslationY(((qtaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - am.M(54.0f));
                            xl5 xl5Var3 = b32Var.t2;
                            xl5Var3.r0 = new gz1(b32Var, xl5Var2, (byte) 5);
                            b32Var.d.addView(xl5Var3, b1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(ioVar, b1f.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(am.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, b1f.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i8 = jwb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView, i8, ewbVar, mode);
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vt6) {
                                        vt6 vt6Var = (vt6) entry.getValue();
                                        if (vt6Var.d()) {
                                            vt6Var.O = Boolean.valueOf(h0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i9);
                                                if (childAt instanceof of8) {
                                                    of8 of8Var = (of8) childAt;
                                                    if (of8Var.getPhotoEntry() == vt6Var) {
                                                        of8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                uma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            xta xtaVar = b32Var.m2;
                            qta qtaVar2 = b32Var.h2;
                            xl5 xl5Var = b32Var.t2;
                            if (xl5Var != null) {
                                xl5Var.f(true);
                            }
                            xl5 xl5Var2 = new xl5(b32Var.getContext(), 1);
                            b32Var.t2 = xl5Var2;
                            if (!h0) {
                                i82 = 2131748559;
                            } else {
                                i82 = 2131748560;
                            }
                            xl5Var2.u(am.V2(jh6.M0(i82, null)));
                            b32Var.t2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((xtaVar.getWidth() / 2.0f) + (xtaVar.getX() + (qtaVar2.getMenu().getTranslationX() + qtaVar2.getMenu().getX())))) - am.M(14.0f)));
                            b32Var.t2.setTranslationY(((qtaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - am.M(54.0f));
                            xl5 xl5Var3 = b32Var.t2;
                            xl5Var3.r0 = new gz1(b32Var, xl5Var2, (byte) 5);
                            b32Var.d.addView(xl5Var3, b1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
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
        v12Var2.addView(x12Var, b1f.e(-1, -1, 119));
        rm0 c3 = tm0Var4.c(k22Var, o2e.n(ewbVar), false);
        this.J1 = c3;
        c3.V = true;
        c3.t(am.M(29.0f), am.M(29.0f), 0.0f, 0.0f);
        c3.v(am.M(32.0f));
        c3.T.g = 0.4f;
        c3.o();
        rm0 c4 = tm0Var5.c(x12Var, o2e.n(ewbVar), false);
        this.K1 = c4;
        c4.s(am.M(22.0f));
        c4.r(am.M(7.0f));
        x12Var.setPadding(am.M(7.0f), am.M(5.0f), am.M(7.0f), am.M(5.0f));
        v12Var2.setWillNotDraw(false);
        v12Var2.setVisibility(4);
        v12Var2.setAlpha(0.0f);
        this.d.addView(v12Var2, b1f.e(-1, -2, 83));
        v12Var2.setOnTouchListener(new r8((byte) 28));
        io ioVar2 = new io(context, false, false, false);
        this.A0 = ioVar2;
        ioVar2.setAllowCancel(true);
        ioVar2.setScaleProperty(0.6f);
        ioVar2.setVisibility(8);
        ioVar2.setTextSize(am.M(15.0f));
        int i9 = jwb.y6;
        hxb.U(ioVar2, i9, ewbVar);
        ioVar2.setTypeface(am.o());
        ioVar2.setGravity(17);
        x12Var.addView(ioVar2, b1f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        rc rcVar = new rc(context);
        this.D0 = rcVar;
        imageView2.setImageDrawable(rcVar);
        imageView2.setScaleType(scaleType);
        int i10 = jwb.Ll;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView2, i10, ewbVar, mode2);
        int i11 = jwb.i6;
        pg0 f05 = jwb.f0(jwb.w0(i11, this.a), 1, am.M(16.0f));
        dxb M8 = hxb.M(i11);
        imageView2.setBackground(f05);
        hxb.j(imageView2, f05, null, M8, ewbVar);
        x12Var.addView(imageView2, b1f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(jh6.M0(2131755003, null));
        n7f.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                hw1 hw1Var;
                byte b2 = r3;
                ewb ewbVar2 = ewbVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, ewbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!b32Var.d3.w()) {
                            am.w1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = kgb.w(b32Var.N2, "webp");
                        Point point = am.q;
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
                            lf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        vt6 vt6Var = new vt6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(vt6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, vt6Var);
                        if (eVar2 instanceof hw1) {
                            hw1Var = (hw1) eVar2;
                        } else {
                            hw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, s12Var, hw1Var);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        y12 y12Var = b32Var.N1;
                        if (y12Var != null) {
                            li7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), ewbVar2);
                            b1Var.k1(y12Var.getText());
                            b1Var.a2 = new xkc() {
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
                            li7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), ewbVar2);
                            b1Var2.k1(b22Var.getText());
                            b1Var2.a2 = new xkc() {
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
        this.L0 = li7.s1(djc.t0).H0();
        y12 y12Var = new y12(this, context, k22Var, ewbVar);
        this.N1 = y12Var;
        y12Var.K = true;
        y12Var.setKeyboardHost(xhdVar);
        y12Var.setHint(jh6.M0(2131754447, "AddCaption"));
        y12Var.v();
        y12Var.getEditText().setLayoutParams(b1f.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        y12Var.getEditText().addTextChangedListener(new z12(this, (byte) 0));
        x12Var.addView(y12Var, b1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        x12Var.setClipChildren(false);
        v12Var2.setClipChildren(false);
        y12Var.setClipChildren(false);
        u12Var.setPadding(am.M(10.0f), am.M(2.0f), am.M(10.0f), am.M(10.0f));
        u12Var.setWillNotDraw(false);
        b22 b22Var = new b22(this, context, k22Var, ewbVar);
        this.Y1 = b22Var;
        b22Var.K = true;
        b22Var.setKeyboardHost(xhdVar);
        b22Var.getEditText().addTextChangedListener(new c22(this, eVar));
        b22Var.getEditText().setPadding(0, am.M(9.0f), 0, am.M(9.0f));
        b22Var.getEditText().setLayoutParams(b1f.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        b22Var.getEditText().setTextSize(1, 17.0f);
        b22Var.getEmojiButton().setLayoutParams(b1f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        b22Var.setHint(jh6.M0(2131754447, "AddCaption"));
        u12Var.addView(b22Var, b1f.e(-1, -2, 119));
        u12Var.setAlpha(0.0f);
        u12Var.setVisibility(8);
        y12Var.addView(imageView, b1f.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        rm0 c5 = tm0Var5.c(u12Var, o2e.n(ewbVar), false);
        c5.s(am.M(22.0f));
        c5.r(am.M(7.0f));
        u12Var.setBackground(c5);
        u12Var.setPadding(am.M(11.0f), am.M(9.0f), am.M(11.0f), am.M(9.0f));
        io ioVar3 = new io(context, false, false, false);
        this.B0 = ioVar3;
        ioVar3.setScaleProperty(0.6f);
        ioVar3.setVisibility(8);
        ioVar3.setTextSize(am.M(15.0f));
        hxb.U(ioVar3, i9, ewbVar);
        ioVar3.setTypeface(am.o());
        ioVar3.setGravity(17);
        ioVar3.setAllowCancel(true);
        u12Var.addView(ioVar3, b1f.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231847);
        hxb.s(imageView3, jwb.Oe, ewbVar, mode);
        b22Var.addView(imageView3, b1f.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vt6) {
                                        vt6 vt6Var = (vt6) entry.getValue();
                                        if (vt6Var.d()) {
                                            vt6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof of8) {
                                                    of8 of8Var = (of8) childAt;
                                                    if (of8Var.getPhotoEntry() == vt6Var) {
                                                        of8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                uma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            xta xtaVar = b32Var.m2;
                            qta qtaVar2 = b32Var.h2;
                            xl5 xl5Var = b32Var.t2;
                            if (xl5Var != null) {
                                xl5Var.f(true);
                            }
                            xl5 xl5Var2 = new xl5(b32Var.getContext(), 1);
                            b32Var.t2 = xl5Var2;
                            if (!h0) {
                                i82 = 2131748559;
                            } else {
                                i82 = 2131748560;
                            }
                            xl5Var2.u(am.V2(jh6.M0(i82, null)));
                            b32Var.t2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((xtaVar.getWidth() / 2.0f) + (xtaVar.getX() + (qtaVar2.getMenu().getTranslationX() + qtaVar2.getMenu().getX())))) - am.M(14.0f)));
                            b32Var.t2.setTranslationY(((qtaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - am.M(54.0f));
                            xl5 xl5Var3 = b32Var.t2;
                            xl5Var3.r0 = new gz1(b32Var, xl5Var2, (byte) 5);
                            b32Var.d.addView(xl5Var3, b1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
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
        hxb.s(imageView4, i10, ewbVar, mode2);
        pg0 f06 = jwb.f0(jwb.w0(i11, this.a), 1, am.M(16.0f));
        dxb M9 = hxb.M(i11);
        imageView4.setBackground(f06);
        hxb.j(imageView4, f06, null, M9, ewbVar);
        u12Var.addView(imageView4, b1f.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(jh6.M0(2131755003, null));
        n7f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final b32 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                hw1 hw1Var;
                byte b2 = r3;
                ewb ewbVar2 = ewbVar;
                final b32 b32Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        b32Var.h2.w(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = b32Var.k1;
                        r0.T1(null, eVar2, ewbVar2);
                        PhotoViewer.r0().U1(b32Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i82 = b32Var.W2;
                        boolean z7 = b32Var.X2;
                        r02.h = i82;
                        r02.n = z7;
                        if (!b32Var.d3.w()) {
                            am.w1(eVar2.getFragmentView().findFocus());
                            b32Var.j(b32Var.b.findFocus());
                        }
                        File w = kgb.w(b32Var.N2, "webp");
                        Point point = am.q;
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
                            lf4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        vt6 vt6Var = new vt6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(vt6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        s12 s12Var = new s12(b32Var, vt6Var);
                        if (eVar2 instanceof hw1) {
                            hw1Var = (hw1) eVar2;
                        } else {
                            hw1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, s12Var, hw1Var);
                        if (b32Var.H0) {
                            PhotoViewer.r0().V(null, null, true, b32Var.K0);
                            return;
                        }
                        return;
                    case 1:
                        y12 y12Var2 = b32Var.N1;
                        if (y12Var2 != null) {
                            li7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(b32Var.getContext(), ewbVar2);
                            b1Var.k1(y12Var2.getText());
                            b1Var.a2 = new xkc() {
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
                            li7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(b32Var.getContext(), ewbVar2);
                            b1Var2.k1(b22Var2.getText());
                            b1Var2.a2 = new xkc() {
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
        this.d.addView(v12Var3, b1f.e(110, 50, 85));
        d22 d22Var = new d22(this, ewbVar, context);
        this.R1 = d22Var;
        d22Var.setImportantForAccessibility(2);
        v12Var3.addView(d22Var, b1f.e(-1, -1, 119));
        d22Var.setTranslationX(this.w);
        int M10 = am.M(52.0f);
        int M11 = am.M(38.0f);
        d22Var.L = M10;
        d22Var.M = M11;
        d22Var.P = am.M(7.0f);
        d22Var.Q = am.M(6.0f);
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
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z7 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b32Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof vt6) {
                                        vt6 vt6Var = (vt6) entry.getValue();
                                        if (vt6Var.d()) {
                                            vt6Var.O = Boolean.valueOf(h0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i92);
                                                if (childAt instanceof of8) {
                                                    of8 of8Var = (of8) childAt;
                                                    if (of8Var.getPhotoEntry() == vt6Var) {
                                                        of8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                uma.d1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            b32Var.r1(true);
                            xta xtaVar = b32Var.m2;
                            qta qtaVar2 = b32Var.h2;
                            xl5 xl5Var = b32Var.t2;
                            if (xl5Var != null) {
                                xl5Var.f(true);
                            }
                            xl5 xl5Var2 = new xl5(b32Var.getContext(), 1);
                            b32Var.t2 = xl5Var2;
                            if (!h0) {
                                i82 = 2131748559;
                            } else {
                                i82 = 2131748560;
                            }
                            xl5Var2.u(am.V2(jh6.M0(i82, null)));
                            b32Var.t2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                            b32Var.t2.p(1.0f, -((b32Var.d.getWidth() - ((xtaVar.getWidth() / 2.0f) + (xtaVar.getX() + (qtaVar2.getMenu().getTranslationX() + qtaVar2.getMenu().getX())))) - am.M(14.0f)));
                            b32Var.t2.setTranslationY(((qtaVar2.getTranslationY() + b32Var.f3.f) + b32Var.N0()) - am.M(54.0f));
                            xl5 xl5Var3 = b32Var.t2;
                            xl5Var3.r0 = new gz1(b32Var, xl5Var2, (byte) 5);
                            b32Var.d.addView(xl5Var3, b1f.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            b32Var.t2.w();
                            return;
                        }
                        return;
                }
            }
        });
        d22Var.setOnLongClickListener(new jn1(this, context, ewbVar, eVar, (byte) 1));
        textPaint.setTextSize(am.M(12.0f));
        textPaint.setTypeface(am.o());
        t12 t12Var2 = new t12(this, context, (byte) 1);
        t12Var2.setAlpha(0.0f);
        t12Var2.setScaleX(0.2f);
        t12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        q68 q68Var = new q68(context);
        this.T0 = q68Var;
        this.d.addView(q68Var, b1f.c(-1.0f, -1));
        xm0 xm0Var = new xm0(ewbVar);
        xm0Var.e = new e12(this, (byte) 4);
        xm0Var.c = new e12(this, (byte) 5);
        xm0Var.d = new e12(this, (byte) 6);
        xm0Var.b = new e12(this, (byte) 7);
        float O = am.O(3.3333333f);
        float O2 = am.O(0.6666667f);
        xm0Var.n = O;
        xm0Var.r = O2;
        float O3 = am.O(1.0f);
        float O4 = am.O(0.6666667f);
        xm0Var.f = O3;
        xm0Var.h = O4;
        aVar.T(tm0Var5, xm0Var, false);
        qtaVar.a0 = tm0Var5;
        qtaVar.b0 = xm0Var;
        qtaVar.B();
        qtaVar.setMenuGlassColorProvider(o2e.l(ewbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(tm0Var5, xm0Var);
        if (v45Var5 != null && v45Var4 != null) {
            t45 t45Var = new t45(v45Var5, v45Var4);
            tm0 tm0Var6 = new tm0(t45Var, v45Var4, s45Var);
            tm0Var6.k = true;
            int M12 = am.M(48.0f);
            tm0Var6.d = M12;
            tm0Var6.e = M12;
            tm0Var6.j = this.e;
            qtaVar.B0 = tm0Var6;
            qtaVar.C0 = t45Var;
        }
        ri9Var.h(1L, false);
        this.e.i(this.d);
        y35 y35Var2 = this.e;
        y35Var2.a = new e12(this, (byte) 8);
        if (m35Var != null) {
            y35Var2.p = new e12(this, (byte) 9);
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

    public static void A(hz hzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = hzVar.A.isEmpty();
            RectF rectF = hzVar.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            hzVar.B = Math.max(hzVar.B, f2);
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
            int i = hxb.b;
            Object tag = p22Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            p22Var.setTag(2131296712, Integer.valueOf(i));
            try {
                hxb.c0(p22Var, true);
                p22Var.i();
            } catch (Exception e) {
                lf4.g(e, true);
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
        if (user != null && !rjc.D(user) && !rjc.v(user) && !rjc.z(user) && !rjc.C(user.id) && !rjc.B(user) && !rjc.u(user) && user.id != 489000 && !li7.K2(user)) {
            return true;
        }
        return false;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        v22 v22Var = this.d3;
        if (v22Var != null && !this.A2) {
            boolean w = v22Var.w();
            this.A2 = true;
            pf7 pf7Var = new pf7(this, editTextBoldCursor, z, (byte) 11);
            if (w) {
                j = 200;
            } else {
                j = 0;
            }
            am.g3(pf7Var, j);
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
        ofFloat.addListener(new az(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(r63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int p0 = p0();
            jwb.C1(p0, drawable);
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
        ru7.f(i2).n(this, ru7.V0);
        ru7.f(i2).n(this, ru7.b5);
        ru7.f(i2).n(this, ru7.k5);
        ru7.f(i2).n(this, ru7.H1);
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

    public final void D(hz hzVar) {
        int i;
        qta qtaVar = this.h2;
        if (qtaVar != null) {
            qtaVar.setTranslationY(hzVar.D - hzVar.f);
            View backButton = qtaVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = hzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (hzVar.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (hzVar.l < 0.5f) {
                z = true;
            }
            qtaVar.setForceSkipTouches(z);
            if (qtaVar.getDoneButton() != null) {
                qtaVar.b0(1.0f - hzVar.l, m0() - am.M(7.0f), am.M(7.0f));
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
        v72 v72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        qta qtaVar = this.h2;
        if (qtaVar != null) {
            pta ptaVar = qtaVar.c;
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
                    if (z && qtaVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!qtaVar.N()) {
                            qtaVar.setTitle(charSequence);
                            qtaVar.f0(b, ptaVar.h);
                        } else {
                            ptaVar.n = b;
                            ptaVar.e(charSequence, z6, 150L, r63.h);
                            ptaVar.a(0);
                        }
                        this.m4 = b;
                    } else {
                        qtaVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.l4 || b != this.m4) {
                    this.l4 = runnable2;
                    this.m4 = b;
                    qtaVar.f0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231246;
                }
                int i2 = this.n4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        qtaVar.setBackButtonImageAnimated(i);
                    } else {
                        qtaVar.setBackButtonImage(i);
                    }
                    this.n4 = i;
                }
                this.l2.Y(headerSpec.g, z);
                this.m2.Y(headerSpec.h, z);
                this.n2.Y(false, z);
                this.o2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (qtaVar.getDoneButton() == null) {
                        qtaVar.C(40, jh6.M0(2131751712, null), sta.b, rta.b);
                        qtaVar.b0(1.0f - this.f3.l, m0() - am.M(7.0f), am.M(7.0f));
                    }
                    qtaVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    tta ttaVar = qtaVar.n;
                    if (ttaVar != null) {
                        qtaVar.removeView(ttaVar);
                        qtaVar.n = null;
                        qtaVar.s();
                        qtaVar.requestLayout();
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
            r = rjc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = rx6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = jh6.a0("BotRemoveFromMenu", null, 2131752977, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = jh6.M0(2131752976, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = jh6.a0("BotRemoveInlineFromMenu", null, 2131752975, r);
        }
        ceVar.U = am.V2(a0);
        alertDialog$Builder.j(jh6.M0(2131747489, "OK"), new bf(this, tL_attachMenuBot, user, (byte) 20));
        zr8.y("Cancel", 2131752564, alertDialog$Builder, null);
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
        am.r3(this, 0, false, null);
        if (am.B(p0()) > 0.721d) {
            z = true;
        }
        am.l3(this, z);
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
            this.d3.w();
        }
        u22 u22Var = this.E2;
        if (u22Var != null) {
            u22Var.f();
        }
    }

    public final void H() {
        p22 p22Var;
        e45 e45Var;
        y62 y62Var;
        int i;
        hz hzVar = this.f3;
        qta qtaVar = this.h2;
        if (qtaVar != null) {
            qtaVar.setRowHeight(hzVar.C);
        }
        t12 t12Var = this.e1;
        if (t12Var != null && (e45Var = this.c1) != null) {
            int left = t12Var.getLeft();
            int top = t12Var.getTop();
            Rect rect = this.f1;
            rect.set(hzVar.h, (int) Math.max(hzVar.u, 0.0f), hzVar.i, (int) Math.ceil(hzVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            e45Var.setBounds(rect);
            e45Var.setAlpha((int) (hzVar.F * 255.0f));
            rect.set(hzVar.h, (int) Math.floor(hzVar.G), hzVar.i, hzVar.e);
            rect.offset(i2, i3);
            e45 e45Var2 = this.d1;
            e45Var2.setBounds(rect);
            e45Var2.setAlpha((int) (hzVar.H * 255.0f));
            t12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (y62Var = chatAttachAlertPhotoLayout.Q) != null && y62Var.getFastScroll() != null && y62Var.getFastScroll().i0 != (i = ((int) (hzVar.E - hzVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                y62Var.getFastScroll().i0 = i;
                if (y62Var.e1 != null && y62Var.getMeasuredHeight() != 0) {
                    y62Var.q1();
                    y62Var.p1(y62Var.getTop());
                    y62Var.e1.invalidate();
                }
            }
        }
        D(hzVar);
        u12 u12Var = this.X1;
        if (u12Var != null && u12Var.getVisibility() == 0) {
            u1();
        }
        if (hzVar.m && this.I1 != null) {
            p22 p22Var2 = this.H1;
            float f = hzVar.u - hzVar.q;
            if (p22Var2.getTranslationY() != f) {
                p22Var2.setTranslationY(f);
                p22Var2.u();
            }
            p22 p22Var3 = this.I1;
            float f2 = hzVar.u - hzVar.k[1];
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
                p22Var.R(hzVar);
            }
        }
        this.d.invalidate();
    }

    public final void H0() {
        vy0 vy0Var;
        ca7 ca7Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (ca7Var != null && ca7Var.r5() && !ve2.z(i, 24, ca7.B0(this.L2.k)) && (eVar instanceof hw1)) {
            hw1 hw1Var = (hw1) eVar;
            pc7 pc7Var = hw1Var.y5;
            if (pc7Var == null) {
                pc7Var = pc7.b(this.L2.k.suggested_post);
            }
            if (!o5b.R(i, pc7Var.a)) {
                hw1Var.yc(pc7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            am.C3(this.A0);
            am.C3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!li7.s1(i).N3() && li7.s1(i).n4.r1.f() > this.M0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.L2 == null && (eVar instanceof hw1)) {
            hw1 hw1Var2 = (hw1) eVar;
            if (hw1Var2.X7()) {
                xhd I = ck.I(getContext(), hw1Var2.a(), new e12(this, (byte) 13), this.a);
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
            if (!p22Var.W(true, 0, 0, this.W1, w0())) {
                this.F4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.W1, w0());
    }

    @Override
    public final void I(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            E(true);
        }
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
        } else if (i == 6 && am.K1(eVar)) {
            if (this.u1 == null) {
                i62 i62Var = new i62(this, getContext(), this.a, (this.I0 || this.V2) ? false : false);
                this.u1 = i62Var;
                this.F1[5] = i62Var;
                g62 g62Var = this.v4;
                if (g62Var != null) {
                    i62Var.setDelegate(g62Var);
                } else if (eVar instanceof hw1) {
                    i62Var.setDelegate(new e12(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        ewb ewbVar = this.a;
        if (!z2 && z) {
            r92 r92Var = new r92(3, this, ewbVar, getContext());
            this.U0 = r92Var;
            d1(r92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            l32 l32Var = new l32(this, ewbVar, getContext());
            this.r1 = l32Var;
            this.F1[3] = l32Var;
            l32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new e12(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof hw1) {
            TLRPC.Chat chat = ((hw1) eVar).e;
            l32 l32Var2 = this.r1;
            if ((chat == null || ve2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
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
        ewb ewbVar = this.a;
        if (!z2) {
            r92 r92Var = new r92(5, this, ewbVar, getContext());
            this.U0 = r92Var;
            d1(r92Var);
        }
        if (this.q1 == null) {
            o42 o42Var = new o42(this, ewbVar, getContext());
            this.q1 = o42Var;
            this.F1[2] = o42Var;
            o42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new i22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof hw1) {
            TLRPC.Chat chat = ((hw1) eVar).e;
            o42 o42Var2 = this.q1;
            if (chat != null && !ve2.N(chat) && chat.slowmode_enabled) {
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
        if ((eVar instanceof hw1) && ((hw1) eVar).W4()) {
            return true;
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.O2;
        ewb ewbVar = this.a;
        if (!z2 && z) {
            r92 r92Var = new r92(4, this, ewbVar, getContext());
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
            h52 h52Var = new h52(i, this, ewbVar, getContext());
            this.v1 = h52Var;
            this.F1[4] = h52Var;
            h52Var.setDelegate(new j22(this));
        }
        int i2 = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof hw1) {
                TLRPC.Chat chat = ((hw1) eVar).e;
                h52 h52Var2 = this.v1;
                if ((chat == null || ve2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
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
        if (eVar instanceof hw1) {
            return ChatActivityEnterView.O(this.N2, ((hw1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                this.H1.getKeyboardList().B0(currentItemTop - o0, 250, r63.h);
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
                this.m3 = jwb.w0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        s45 s45Var = this.J4;
        if (s45Var.b != i) {
            s45Var.a(i);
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
            i = am.M(configuration.screenWidthDp);
            i2 = am.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= am.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return am.M(f);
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
            i = jwb.Wg;
        } else {
            i = jwb.j5;
        }
        ny0 ny0Var = this.v2;
        ewb ewbVar = this.a;
        hxb.X(ny0Var, i, ewbVar);
        if (z2) {
            i2 = jwb.Wg;
        } else {
            i2 = jwb.j5;
        }
        int w0 = jwb.w0(i2, ewbVar);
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
            i3 = jwb.Xg;
        } else {
            i3 = jwb.I5;
        }
        jwb.C1(jwb.w0(i3, ewbVar), background);
        int i10 = jwb.E8;
        t7Var.O(jwb.w0(i10, ewbVar), false);
        t7Var.O(jwb.w0(i10, ewbVar), true);
        t7Var.I(jwb.w0(jwb.G8, ewbVar));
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
                i7 = jwb.Xg;
            } else {
                i7 = jwb.I5;
            }
            jwb.C1(jwb.w0(i7, ewbVar), background2);
        }
        y12 y12Var = this.N1;
        ewb ewbVar2 = y12Var.M;
        pw3 pw3Var = y12Var.a;
        int i11 = y12Var.L;
        if (i11 == 0) {
            pw3Var.setHintTextColor(jwb.w0(jwb.H6, ewbVar2));
            int i12 = jwb.G6;
            pw3Var.setCursorColor(jwb.w0(i12, ewbVar2));
            pw3Var.setTextColor(jwb.w0(i12, ewbVar2));
        } else if (i11 != 2 && i11 != 3) {
            pw3Var.setHintTextColor(jwb.w0(jwb.t5, ewbVar2));
            pw3Var.setTextColor(jwb.w0(jwb.j5, ewbVar2));
        } else {
            pw3Var.setHintTextColor(-1929379841);
            pw3Var.setTextColor(-1);
            pw3Var.setCursorColor(-1);
            pw3Var.setHandlesColor(-1);
            pw3Var.setHighlightColor(822083583);
            pw3Var.E = -1;
        }
        y12Var.c.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.Oe, ewbVar2), PorterDuff.Mode.MULTIPLY));
        qw3 qw3Var = y12Var.d;
        if (qw3Var != null) {
            qw3Var.updateColors();
        }
        hxb.l(w12Var, 21, jwb.A5, ewbVar);
        if (z2) {
            i4 = jwb.Wg;
        } else {
            i4 = jwb.j5;
        }
        a aVar = this.g2;
        hxb.l(aVar, 1, i4, ewbVar);
        if (z2) {
            i5 = jwb.Xg;
        } else {
            i5 = jwb.I5;
        }
        hxb.l(aVar, 3, i5, ewbVar);
        if (z2) {
            i6 = jwb.Wg;
        } else {
            i6 = jwb.j5;
        }
        hxb.l(aVar, 5, i6, ewbVar);
        v1();
        int p0 = p0();
        jwb.C1(p0, this.r);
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
            } else if (obj instanceof zxa) {
                ((zxa) obj).d();
            }
        }
        K();
        p22 p22Var = this.j4;
        this.j4 = null;
        if (p22Var != null) {
            p22Var.A(false);
        }
        S();
        qta qtaVar = this.h2;
        if (qtaVar != null) {
            qtaVar.w(false);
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
                WeakHashMap weakHashMap = qpc.a;
                gpc.c(fragmentView);
            }
        }
    }

    public final void Q() {
        float f;
        float f2 = this.v0.e;
        float f3 = this.w0.e;
        float a = aue.a(this.x0.e);
        if (this.V2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        gt4.d(this.O1, gwb.C(f2, f3, a, f));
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
            float abs = Math.abs(am.U1(-1.0f, 1.0f, f));
            d22Var.setAlpha(abs * abs * abs * abs);
            v12Var.setTranslationY(am.U1(0.0f, ((u12Var.getTranslationY() + u12Var.getTop()) - v12Var.getTop()) + am.M(8.0f), r63.j.getInterpolation(f)));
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
        if (eVar instanceof hw1) {
            hw1 hw1Var = (hw1) eVar;
            TLRPC.Chat chat = hw1Var.e;
            if (hw1Var.i() != null || ((ve2.T(chat) && chat.megagroup) || !ve2.T(chat))) {
                SharedPreferences.Editor edit = li7.s1(this.N2).Z3.edit();
                edit.putBoolean("silent_" + hw1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (M(j0().getText())) {
            return true;
        }
        C();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.D0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        p22 p22Var = this.H1;
        if (p22Var != null) {
            i3 = p22Var.getSelectedItemsCount();
        }
        return ck.Y(this.N2, k0, f0() + i3, new xkc() {
            @Override
            public final void a(Object obj) {
                b32 b32Var = b32.this;
                b32Var.M2 = true;
                b32Var.d3.D0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.s(true);
        }
        qta qtaVar = this.h2;
        if (qtaVar != null && qtaVar.N) {
            qtaVar.x(true);
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        yl1 yl1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(yl1Var);
            this.P3 = null;
        }
        if (z && (eVar = this.k1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.P3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(yl1Var);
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
            hz hzVar = this.f3;
            hzVar.K = 0;
            RectF rectF = hzVar.A;
            RectF rectF2 = hzVar.y;
            int[] iArr = hzVar.b;
            float[] fArr = hzVar.k;
            hzVar.C = N0();
            dz dzVar = this.b;
            hzVar.a(dzVar.getWidth());
            hzVar.c = dzVar.getHeight();
            hzVar.d = this.d.getWidth();
            hzVar.e = this.d.getHeight();
            boolean z4 = this.l1;
            if (z4) {
                i = 0;
            } else {
                i = this.T.c;
            }
            hzVar.f = i;
            hzVar.g = this.T.e;
            int i3 = this.w;
            hzVar.h = i3;
            hzVar.i = this.d.getWidth() - i3;
            hzVar.j = q0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (hzVar.f + iArr[i4]) - hzVar.j;
            }
            p22 p22Var = this.I1;
            if (p22Var != null && ((this.H1 instanceof v72) || (p22Var instanceof v72))) {
                z = true;
            } else {
                z = false;
            }
            hzVar.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.i1;
            } else {
                f = 0.0f;
            }
            hzVar.s = f;
            v52 v52Var = this.i2;
            if (v52Var != null) {
                f2 = v52Var.d;
            } else {
                f2 = 0.0f;
            }
            hzVar.l = f2;
            hzVar.a(this.g4);
            if (hzVar.m) {
                float f13 = hzVar.p;
                f3 = (am.M(78.0f) * hzVar.o) + ah4.A(fArr[1], f13, hzVar.n, f13);
            } else if (hzVar.r) {
                float f14 = fArr[0];
                f3 = ah4.A(fArr[1], f14, hzVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = hzVar.l;
            hzVar.u = ah4.A(0.0f, max, f15, max) - hzVar.t;
            hzVar.v = 1.0f - f15;
            int i5 = this.f4;
            hzVar.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            hzVar.x = z2;
            int M2 = am.M(7.0f);
            rectF2.setEmpty();
            hzVar.z = 0.0f;
            u12 u12Var2 = this.X1;
            if (u12Var2 != null && u12Var2.getVisibility() == 0 && u12Var2.getAlpha() > 0.0f) {
                float s0 = s0(hzVar) + u12Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(u12Var2.getX() + f16, s0 + f16, (u12Var2.getX() + u12Var2.getWidth()) - f16, (s0 + u12Var2.getHeight()) - f16);
                hzVar.z = u12Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            hzVar.B = 0.0f;
            v12 v12Var = this.B2;
            if (v12Var != null) {
                u12Var = u12Var2;
                A(hzVar, v12Var, v12Var.getY(), M2, M2, v12Var.getAlpha());
            } else {
                u12Var = u12Var2;
            }
            v12 v12Var2 = this.M1;
            if (v12Var2 != null && (x12Var = this.L1) != null && x12Var.getAlpha() > 0.0f) {
                A(hzVar, v12Var2, v12Var2.getY(), M2 + x12Var.getTop() + ((int) this.Z2), 0, v12Var2.getAlpha() * x12Var.getAlpha());
            }
            v12 v12Var3 = this.Q1;
            if (v12Var3 != null) {
                if (u12Var != null && u12Var.getVisibility() == 0 && u12Var.getAlpha() != 0.0f) {
                    f11 = this.s0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    A(hzVar, v12Var3, v12Var3.getTop(), 0, 0, (f4 - f11) * v12Var3.getAlpha());
                }
            }
            io ioVar = this.I2;
            if (ioVar != null) {
                int i6 = i2;
                A(hzVar, ioVar, ioVar.getY(), i6 == 1 ? 1 : 0, i2, ioVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            hzVar.a((int) this.a0);
            hzVar.D = Math.max(hzVar.f, hzVar.u - am.M(f4));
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
                if (hzVar.m) {
                    f9 = hzVar.n;
                } else if (hzVar.r) {
                    f9 = hzVar.s;
                } else {
                    f9 = f4;
                }
                if (p22Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = ah4.A(f10, f5, f9, f5);
            }
            float M3 = am.M(6.0f) + N0() + hzVar.f;
            if (!rectF2.isEmpty()) {
                M3 = ah4.A(rectF2.bottom + am.M(5.33f), M3, hzVar.z, M3);
            }
            hzVar.E = M3;
            if (!p22Var2.l() && v52Var != null && v52Var.h && v52Var.g) {
                f6 = v52Var.d;
            } else {
                f6 = 0.0f;
            }
            hzVar.F = f6;
            if (rectF.isEmpty()) {
                M = hzVar.e;
            } else {
                M = rectF.top - am.M(9.0f);
            }
            hzVar.G = M;
            hzVar.H = hzVar.B * f5;
            p22 p22Var4 = this.H1;
            p22 p22Var5 = this.I1;
            hzVar.a(iArr[r5]);
            hzVar.a(iArr[r17]);
            hzVar.a(hzVar.c);
            hzVar.a(hzVar.d);
            hzVar.a(hzVar.e);
            hzVar.a(hzVar.f);
            hzVar.a(hzVar.g);
            hzVar.a(hzVar.h);
            hzVar.a(hzVar.i);
            hzVar.a(hzVar.j);
            hzVar.a(fArr[r5]);
            hzVar.a(fArr[r17]);
            hzVar.a(hzVar.l);
            if (hzVar.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            hzVar.a(f7);
            hzVar.a(hzVar.n);
            hzVar.a(hzVar.o);
            hzVar.a(hzVar.p);
            hzVar.a(hzVar.q);
            if (hzVar.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            hzVar.a(f8);
            hzVar.a(hzVar.s);
            hzVar.a(hzVar.t);
            hzVar.a(hzVar.u);
            hzVar.a(hzVar.v);
            hzVar.a(hzVar.w >>> 16);
            hzVar.a(hzVar.w & 65535);
            if (hzVar.x) {
                f12 = f4;
            }
            hzVar.a(f12);
            hzVar.a(rectF2.left);
            hzVar.a(rectF2.top);
            hzVar.a(rectF2.right);
            hzVar.a(rectF2.bottom);
            hzVar.a(hzVar.z);
            hzVar.a(rectF.left);
            hzVar.a(rectF.top);
            hzVar.a(rectF.right);
            hzVar.a(rectF.bottom);
            hzVar.a(hzVar.B);
            hzVar.a(hzVar.C);
            hzVar.a(hzVar.D);
            hzVar.a(hzVar.E);
            hzVar.a(hzVar.F);
            hzVar.a(hzVar.G);
            hzVar.a(hzVar.H);
            if (p22Var4 == hzVar.M && p22Var5 == hzVar.N && hzVar.K == hzVar.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= hzVar.K) {
                        break;
                    } else if (Float.compare(hzVar.I[i7], hzVar.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = hzVar.J;
            hzVar.J = hzVar.I;
            hzVar.I = fArr2;
            hzVar.L = hzVar.K;
            hzVar.M = p22Var4;
            hzVar.N = p22Var5;
            if (z3) {
                hzVar.a++;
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
        vw3 j0 = j0();
        this.h1 = z;
        vw3 j02 = j0();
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
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).setUpdateListener(new f12(this, (byte) 4)).withEndAction(new Runnable(this) {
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
            translationY.alpha(f3).setDuration(320L).setInterpolator(r63Var).setUpdateListener(new f12(this, (byte) 0)).withEndAction(new Runnable(this) {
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
            j02.setText(an.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        am.f3(new es0(this, (byte) 1));
    }

    public final void U() {
        wc1 wc1Var = new wc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = wc1Var;
        wc1Var.p(new a55(this));
        k22 k22Var = this.d;
        k22Var.addView(this.G4, k22Var.indexOfChild(this.M1), b1f.e(-1, -1, 83));
        wc1 wc1Var2 = this.G4;
        wc1Var2.getAdapter().c = false;
        wc1Var2.getAdapter().d = false;
        wc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        boolean z = true;
        if (eVar instanceof hw1) {
            wc1Var2.getAdapter().n0 = false;
            hw1 hw1Var = (hw1) eVar;
            y67 adapter = wc1Var2.getAdapter();
            hw1Var.i();
            TLRPC.Chat chat = hw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            wc1Var2.getAdapter().V(hw1Var.s8);
            y67 adapter2 = wc1Var2.getAdapter();
            if (hw1Var.e == null) {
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

    public final void U0(int i, ca7 ca7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (ca7Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == ca7Var && this.K2 == i) {
            return;
        }
        this.L2 = ca7Var;
        if (ca7Var != null && ca7Var.A2()) {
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
        on0 on0Var = this.h4;
        if (on0Var.f == z) {
            ab4 ab4Var = on0Var.h;
            if (ab4Var != null && ab4Var.h) {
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
        ce ceVar = this.E4;
        if (ceVar != null) {
            this.E4 = null;
            ceVar.dismiss();
        }
        v82 v82Var = this.s1;
        if (v82Var != null) {
            ce ceVar2 = v82Var.x1;
            if (ceVar2 != null) {
                v82Var.x1 = null;
                ceVar2.dismiss();
            }
            o51 o51Var = v82Var.w1;
            if (o51Var != null && o51Var.isShowing()) {
                o51Var.X();
                o51Var.C0();
            }
        }
        v82 v82Var2 = this.t1;
        if (v82Var2 != null) {
            ce ceVar3 = v82Var2.x1;
            if (ceVar3 != null) {
                v82Var2.x1 = null;
                ceVar3.dismiss();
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
            chatAttachAlertPhotoLayout.p0(false);
        }
        y12 y12Var = this.N1;
        if (y12Var != null) {
            am.w1(y12Var.getEditText());
        }
        b22 b22Var = this.Y1;
        if (b22Var != null) {
            am.w1(b22Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                am.r(p1Var);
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
            animatorSet.playTogether(ObjectAnimator.ofFloat(k22Var, property, am.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, so.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(r63.g);
            this.y.addListener(new az(this, (byte) 0));
            ru7.e().k(ru7.l1, 512);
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
                    pxa pxaVar = s72Var.s;
                    if (pxaVar != null) {
                        pxaVar.b(s72Var.O.z);
                        s72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            u72Var.c.clear();
            u72Var.h = new ArrayList();
            u72Var.d = new HashMap();
            u72Var.requestLayout();
            v72Var.f0();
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
        am.j2(jh6.M0(2131754917, "AccDescrAttachButton"));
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
        String M0 = jh6.M0(2131752081, null);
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
            ny0Var.setTranslationY(-am.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof hw1) && ve2.V(((hw1) eVar).e)) {
            new m41(this.y2, this.a).f(li7.s1(this.N2).n4.r1.f(), new gz1(this, eVar, (byte) 6)).j();
        }
    }

    @Override
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            zxa zxaVar = this.R3;
            if (zxaVar != null) {
                zxaVar.d();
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
            w22Var.c = jh6.M0(2131753943, null);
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
                    M2 = am.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(v12Var, property4, M2));
            } else if (this.b2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = am.M(36.0f);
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
                    M = am.M(48.0f);
                }
                v12Var.setTranslationY(M);
            } else if (this.b2 && ((p22Var = this.H1) == null || p22Var.X())) {
                if (z) {
                    f10 = am.M(84.0f);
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
            M1 = li7.s1(this.N2).M1(k0());
        }
        d22Var.i(f0() + this.H1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y12Var.getLayoutParams();
        int max = Math.max(am.M(48.0f), d22Var.l());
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
            v22Var.m(p1Var);
            return;
        }
        this.C4 = null;
        P0();
    }

    public final void d0() {
        p22 p22Var;
        if (this.E == 1) {
            hz hzVar = this.f3;
            float f = hzVar.t;
            zxa zxaVar = this.R3;
            if (zxaVar != null) {
                this.R3 = null;
                zxaVar.d();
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
            wo1 wo1Var = this.T3;
            this.T3 = null;
            if (wo1Var != null) {
                wo1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (p22Var = this.H1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new el(this, p22Var, (byte) 7));
                ofFloat.addListener(new v5(this, p22Var, (byte) 15));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(r63.f);
                this.U3 = ofFloat;
                ofFloat.start();
                return;
            }
            hzVar.t = 0.0f;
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
        if (i != ru7.V0 && i != ru7.b5 && i != ru7.H1) {
            if (i == ru7.k5) {
                this.L0 = li7.s1(djc.t0).H0();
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
            ewb ewbVar = this.a;
            if (!z2 && eVar != null && this.H1.getSelectedItemsCount() > 0 && !this.G0) {
                if (!this.D4) {
                    this.D4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, eVar.getParentActivity());
                    String M0 = jh6.M0(2131751358, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131751359, null);
                    alertDialog$Builder.j(jh6.M0(2131751365, null), new e12(this, (byte) 0));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), new e12(this, (byte) 3));
                    ceVar.setOnCancelListener(new lt0(this, (byte) 3));
                    ceVar.O = new o1(this, (byte) 14);
                    this.E4 = ceVar;
                    ceVar.show();
                    TextView textView = (TextView) ceVar.d(-1);
                    if (textView != null) {
                        hxb.X(textView, jwb.q7, ewbVar);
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
            am.r3(this, vo2.o(jwb.w0(jwb.a7, ewbVar), 0), true, new e12(this, (byte) 14));
            if (eVar != null) {
                am.o3(this, eVar.isLightStatusBar());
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
                    am.f3(new gz1(this, editTextBoldCursor, (byte) 7));
                }
            } else if (i > 0) {
                am.g3(new wt1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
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
                p22Var2.V();
                return;
            }
            v82 v82Var = b32Var.t1;
            e eVar = b32Var.k1;
            if (p22Var == v82Var && !djc.h(b32Var.N2).p()) {
                new os8(eVar, 39, false).show();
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
            qta qtaVar = b32Var.h2;
            if (qtaVar != null) {
                qtaVar.w(false);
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
            b32Var.H1.C();
            p22 p22Var3 = b32Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
            if (p22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            b32Var.I1.T(b32Var.H1);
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
                k22Var.addView(p22Var4, indexOfChild, b1f.c(-1.0f, -1));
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
                            am.o3(b32Var, eVar.isLightStatusBar());
                        }
                    }
                    b32Var.T();
                    hz hzVar = b32Var.f3;
                    hzVar.p = Math.max(hzVar.k[0], f3);
                    hzVar.q = hzVar.u;
                    hzVar.n = f3;
                    hzVar.o = f3;
                    hzVar.m = true;
                    b32Var.I1.setAlpha(f3);
                    p22 p22Var6 = b32Var.H1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(b32Var.H1, h22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(v52Var, v52.i, v52Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(r63.f);
                    b32Var = this;
                    animatorSet2.addListener(new g22(b32Var, hzVar, es0Var, p22Var6, (byte) 0));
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
                    b32Var.d.getViewTreeObserver().addOnPreDrawListener(new bh1(b32Var, p22Var, es0Var, (byte) 1));
                } else {
                    p22Var11.D(1.0f);
                    b32Var.I1.D(1.0f);
                    b32Var.H1.u();
                    b32Var.I1.u();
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
                    ewb ewbVar = b32Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = jwb.w0(customActionBarColorKey, ewbVar);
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
                    ax0Var.c(ax0Var.a, i2, ewbVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    ax0Var.c(ax0Var.b, i3, ewbVar);
                    aVar.updateColors();
                    ax0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (qtaVar != null) {
                        int a = ax0Var.a(jwb.G6);
                        qtaVar.setTitleColor(a);
                        i = 0;
                        qtaVar.d0(a, false);
                        qtaVar.c0(ax0Var.a(jwb.u8), false);
                        qtaVar.h0();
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
                        M = am.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = am.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final int f0() {
        ga7 ga7Var;
        ea7 ea7Var;
        e eVar = this.k1;
        if (!(eVar instanceof hw1) || (ga7Var = ((hw1) eVar).x5) == null || (ea7Var = ga7Var.b) == null) {
            return 0;
        }
        return ea7Var.g.size();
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
        io ioVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr == null && (v12Var = this.M1) != null && (v12Var2 = this.Q1) != null && (v12Var3 = this.B2) != null && (ioVar = this.I2) != null && (radialProgressView = this.G2) != null) {
            View[] viewArr2 = {v12Var, v12Var2, v12Var3, ioVar, radialProgressView};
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
        ArrayList<jxb> themeDescriptions;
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
                arrayList.add(new jxb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.i5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        if (eVar instanceof hw1) {
            return ((hw1) eVar).e;
        }
        return li7.s1(this.N2).M0(Long.valueOf(-this.a1));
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
        return v12Var.getMeasuredHeight() - (alpha * (v12Var.getMeasuredHeight() - am.M(84.0f)));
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
                vw3 j0 = j0();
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
            yy yyVar = this.H;
            if (i2 > 0) {
                this.q3 = false;
                if (yyVar.w != i2 || yyVar.s == 1 || this.r3) {
                    this.r3 = false;
                    yyVar.g(i2);
                    t0(r0());
                }
            } else if (yyVar.w != 0 && !this.r3) {
                this.r3 = true;
                if (!this.q3 || this.G) {
                    z = false;
                }
                yyVar.i(z);
            }
        }
    }

    public final vw3 j0() {
        p22 p22Var;
        if (this.h1 && ((p22Var = this.H1) == this.p1 || p22Var == this.w1)) {
            return this.Y1;
        }
        return this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        if (eVar instanceof hw1) {
            return ((hw1) eVar).a();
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
                        i = jwb.ih;
                    } else {
                        i = jwb.h5;
                    }
                    if (vo2.h(jwb.w0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    am.o3(this, z3);
                } else {
                    am.o3(this, eVar.isLightStatusBar());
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
                on onVar = v52.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(v52Var, onVar, f2));
                this.p2.playTogether(arrayList);
                this.p2.addListener(new a8((byte) 15, this, z));
                this.p2.setInterpolator(r63.g);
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
        int N0 = N0() + am.M(7.0f);
        if (this.h1 && (u12Var = this.X1) != null && u12Var.getVisibility() == 0 && u12Var.getAlpha() > 0.0f) {
            return am.X1(u12Var.getAlpha(), N0, u12Var.getMeasuredHeight() + am.M(11.0f) + am.M(1.0f) + m0());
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
        return (am.M(6.0f) + (am.M(23.0f) + ((N0() / 2) - am.M(1.0f)))) - am.M(11.0f);
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.m1(int):void");
    }

    public final zta n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            zta ztaVar = new zta(getContext());
            this.k2 = ztaVar;
            this.d.addView(ztaVar, b1f.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        vw3 vw3Var;
        y44 y44Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                vw3Var = this.N1;
            } else {
                vw3Var = this.Y1;
            }
            if (vw3Var != null) {
                y44Var = vw3Var.getEmojiView();
            } else {
                y44Var = null;
            }
            if (y44Var != null && y44Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.T.e) {
                    max = height - y44Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - y44Var.getTop());
                }
                if (y44Var.getTranslationY() != max) {
                    y44Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0(p22 p22Var) {
        int q0 = (q0() + p22Var.getButtonsHideOffset()) - am.M(13.0f);
        if (p22Var == this.p1) {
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
        qta qtaVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.j2 || (qtaVar = this.h2) == null || !qtaVar.R()) {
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
            am.o3(this, eVar.isLightStatusBar());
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
        ewb ewbVar = this.a;
        if (z) {
            return jwb.w0(jwb.ih, ewbVar);
        }
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            qc6 qc6Var = (qc6) it.next();
            long longValue = ((Long) qc6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += qc6Var.c();
            }
        }
        float a = i2f.a(f, 0.0f, 1.0f);
        int w0 = jwb.w0(jwb.h5, ewbVar);
        if (o) {
            i = jwb.a7;
        } else {
            i = jwb.i5;
        }
        return vo2.f(a, w0, jwb.w0(i, ewbVar));
    }

    public final void p1(p22 p22Var) {
        boolean z;
        qta qtaVar;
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
            if (!z && (qtaVar = this.h2) != null) {
                qtaVar.w(false);
            }
            this.g2.invalidate();
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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
            int A = j10.A(11.0f, i2, currentItemTop);
            p22 p22Var3 = this.H1;
            if (p22Var3 == p22Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((p22Var3 instanceof v72) || (this.I1 instanceof v72)) {
                Object obj = this.z2;
                if ((obj instanceof zxa) && ((zxa) obj).f) {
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
        zm7 zm7Var;
        if (this.p1 != null && (zm7Var = this.r2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.h0();
            zm7Var.e = z2;
            if (!z) {
                zm7Var.f.a(z2);
            }
            zm7Var.invalidateSelf();
            E(true);
        }
    }

    public final float s0(hz hzVar) {
        int N0 = N0();
        float M = N0 - ((N0 - am.M(46.0f)) / 2.0f);
        return Math.max(M, (hzVar.u - this.X1.getTop()) + am.U1(am.X1(this.g4, am.M(13.0f), m0()) + am.M(9.0f), M - am.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        p22 p22Var = this.p1;
        if (z) {
            if (!this.N0) {
                return;
            }
            if (this.w1 == null) {
                Context context = getContext();
                ewb ewbVar = this.z0;
                if (ewbVar == null) {
                    ewbVar = this.a;
                }
                ?? p22Var2 = new p22(this, ewbVar, context);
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
                p22Var2.J = ewbVar;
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
                int i = jwb.j5;
                ewb ewbVar2 = p22Var2.c;
                hxb.X(textView, i, ewbVar2);
                textView.setText(jh6.M0(2131753943, null));
                textView.setTypeface(am.o());
                textView.setCompoundDrawablePadding(am.M(4.0f));
                textView.setPadding(0, 0, am.M(10.0f), 0);
                textView.setAlpha(0.0f);
                bv bvVar = new bv(p22Var2, context, ewbVar2, (byte) 10);
                p22Var2.K = bvVar;
                bvVar.setAdapter(new is(p22Var2, (byte) 3));
                pa6 pa6Var = new pa6(1, false);
                p22Var2.L = pa6Var;
                bvVar.setLayoutManager(pa6Var);
                bvVar.setClipChildren(false);
                bvVar.setClipToPadding(false);
                bvVar.setOverScrollMode(2);
                bvVar.setVerticalScrollBarEnabled(false);
                u72 u72Var = new u72(p22Var2, context);
                p22Var2.M = u72Var;
                u72Var.setClipToPadding(true);
                u72Var.setClipChildren(true);
                p22Var2.addView(bvVar, b1f.c(-1.0f, -1));
                p22Var2.setBlur3Capture(bvVar);
                p22Var2.e0 = b32Var.p1;
                u72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p22Var2.e0;
                u72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                u72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                u72Var.c();
                UndoView undoView = new UndoView(context, null, false, b32Var.z0);
                p22Var2.N = undoView;
                undoView.setEnterOffsetMargin(am.M(32.0f));
                p22Var2.addView(undoView, b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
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
            if (p22Var2 == null || (!(p22Var instanceof v72) && !(p22Var2 instanceof v72))) {
                this.Z3 = q0();
                if (this.E3 == null) {
                    if (gp9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        vw3 j0;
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
        qta qtaVar = this.h2;
        if (qtaVar == null) {
            return;
        }
        boolean z = this.h3;
        if (z) {
            i = jwb.Wg;
        } else {
            i = jwb.j5;
        }
        ewb ewbVar = this.a;
        int w0 = jwb.w0(i, ewbVar);
        qtaVar.setTitleColor(w0);
        qtaVar.d0(w0, false);
        if (z) {
            i2 = jwb.Xg;
        } else {
            i2 = jwb.I5;
        }
        qtaVar.c0(jwb.w0(i2, ewbVar), false);
        qtaVar.updateColors();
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
        if (i > am.M(20.0f)) {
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
