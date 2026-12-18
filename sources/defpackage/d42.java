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
public class d42 extends mz implements r18, ez0, df4 {
    public final fo0 A0;
    public b52 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final wq9 B0;
    public da2 B1;
    public final m32 B2;
    public boolean B3;
    public File B4;
    public xw1 C0;
    public k62 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final ko D0;
    public k62 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final ko E0;
    public ta2 E1;
    public final x22 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public w62 F1;
    public final y22 F2;
    public int F3;
    public o1 F4;
    public final sc G0;
    public boolean G1;
    public final ug6 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final w32 H2;
    public RecyclerView H3;
    public ee H4;
    public final sc I0;
    public final r32[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public qd1 J4;
    public boolean K0;
    public r32 K1;
    public boolean K2;
    public int K3;
    public final q85 K4;
    public boolean L0;
    public r32 L1;
    public final ko L2;
    public int L3;
    public final t95 L4;
    public int M0;
    public final hn0 M1;
    public float M2;
    public RecyclerView M3;
    public final y95 M4;
    public c N0;
    public final hn0 N1;
    public int N2;
    public final x N3;
    public final jn0 N4;
    public int O0;
    public final z22 O1;
    public ug7 O2;
    public boolean O3;
    public final uc0 O4;
    public int P0;
    public final x22 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final a32 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final xm1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final x22 T1;
    public boolean T2;
    public final j32 T3;
    public dz5 U0;
    public final f32 U1;
    public boolean U2;
    public j7b U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final me8 W0;
    public final RectF W1;
    public boolean W2;
    public hq1 W3;
    public ua2 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public fz5 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final w22 a2;
    public boolean a3;
    public boolean a4;
    public z52 b1;
    public final d32 b2;
    public boolean b3;
    public int b4;
    public k42 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public rh0 d2;
    public float d3;
    public final od d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final bz e4;
    public final h95 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final h95 g1;
    public boolean g2;
    public x32 g3;
    public final Paint g4;
    public final v22 h1;
    public final float h2;
    public l92 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final nz i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final z2b k2;
    public final boolean k3;
    public final fo0 k4;
    public float l1;
    public final x62 l2;
    public boolean l3;
    public boolean l4;
    public final j32 m1;
    public boolean m2;
    public final ArrayList m3;
    public r32 m4;
    public final e n1;
    public i3b n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final g3b o2;
    public boolean o3;
    public Runnable o4;
    public vz1 p1;
    public final g3b p2;
    public int p3;
    public byte p4;
    public jz0 q1;
    public final g3b q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final g3b r2;
    public final z32 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public q52 t1;
    public final t7 t2;
    public boolean t3;
    public boolean t4;
    public n42 u1;
    public final tt7 u2;
    public boolean u3;
    public float u4;
    public final fo0 v0;
    public y92 v1;
    public final t7 v2;
    public boolean v3;
    public boolean v4;
    public final fo0 w0;
    public y92 w1;
    public pr5 w2;
    public final us0 w3;
    public boolean w4;
    public final fo0 x0;
    public k72 x1;
    public final t7 x2;
    public r32 x3;
    public boolean x4;
    public final fo0 y0;
    public j62 y1;
    public final bz0 y2;
    public boolean y3;
    public i72 y4;
    public final fo0 z0;
    public y82 z1;
    public final t7 z2;
    public int z3;
    public boolean z4;

    public d42(Context context, e eVar, boolean z, boolean z2, boolean z3, final f6c f6cVar) {
        super(context, f6cVar);
        t95 t95Var;
        jn0 jn0Var;
        jn0 jn0Var2;
        ca5 ca5Var;
        ca5 ca5Var2;
        q85 q85Var;
        boolean z4;
        int i;
        int i2;
        jr jrVar;
        int M;
        i83 i83Var = i83.h;
        this.v0 = new fo0(0, this, i83Var, 380L, false);
        this.w0 = new fo0(1, this, i83Var, 380L, false);
        this.x0 = new fo0(2, this, i83Var, 380L, false);
        this.y0 = new fo0(3, this, i83Var, 380L, false);
        this.z0 = new fo0(4, this, i83Var, 380L, true);
        this.A0 = new fo0(5, this, i83Var, 320L, false);
        wq9 wq9Var = new wq9(new g22(this, (byte) 1), i83Var, 380L);
        this.B0 = wq9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new j32(this, (byte) 0);
        this.r1 = false;
        r32[] r32VarArr = new r32[14];
        this.I1 = r32VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        y2a y2aVar = new y2a(this, (byte) 21);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i3 = ztc.w0;
        this.Q2 = i3;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.V2 = true;
        this.W2 = true;
        this.X2 = true;
        this.Z2 = -1;
        this.a3 = true;
        this.f3 = cm.M(85.0f);
        this.i3 = new nz();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new Object();
        this.w3 = new us0(this, (byte) 4);
        this.C3 = 1.0f;
        sud sudVar = new sud(this, (byte) 18);
        this.N3 = new x(this, (byte) 16);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new xm1(this, (byte) 3);
        this.T3 = new j32(this, (byte) 1);
        this.b4 = Integer.MAX_VALUE;
        this.c4 = Integer.MIN_VALUE;
        this.d4 = new od(this, (byte) 3);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new fo0(6, this, i83.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        y95 y95Var = new y95();
        this.M4 = y95Var;
        y95Var.a(j6c.u0(j6c.X5, this.a));
        this.e.G.add(new z85(y95Var, new g22(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && hwa.f()) {
            q85 q85Var2 = new q85();
            this.K4 = q85Var2;
            ca5 ca5Var3 = new ca5(y95Var);
            ca5Var3.f = y95Var;
            ca5Var3.h = q85Var2.d(2);
            ca5Var = new ca5(null);
            ca5Var.f = y95Var;
            ca5Var.h = q85Var2.d(3);
            t95Var = q85Var2.d(1);
            this.L4 = t95Var;
            jn0Var = new jn0(ca5Var3, ca5Var, y95Var);
            this.N4 = jn0Var;
            jn0Var.k = true;
            if (fk6.e(262144)) {
                M = cm.M(8.0f);
            } else {
                M = cm.M(48.0f);
            }
            int i4 = M;
            jn0Var.d = i4;
            jn0Var.e = i4;
            jn0 jn0Var3 = new jn0(ca5Var, ca5Var, y95Var);
            q85Var = q85Var2;
            jn0Var3.k = true;
            int M2 = cm.M(48.0f);
            jn0Var3.d = M2;
            jn0Var3.e = M2;
            jn0Var2 = jn0Var3;
            ca5Var2 = ca5Var3;
        } else {
            this.K4 = null;
            t95Var = aa5.a;
            this.L4 = t95Var;
            jn0Var = new jn0(y95Var, y95Var, y95Var);
            this.N4 = jn0Var;
            jn0Var2 = new jn0(y95Var, y95Var, y95Var);
            ca5Var = null;
            ca5Var2 = null;
            q85Var = null;
        }
        t95 t95Var2 = t95Var;
        this.O4 = new uc0(this, (byte) 4);
        this.e4 = new bz(this.s, this.r);
        this.i4 = j6c.u0(j6c.b5, this.a);
        this.k3 = z;
        if ((eVar instanceof zw1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.o1 = z4;
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        v18.f(i3).b(this, v18.V0);
        v18.f(i3).b(this, v18.b5);
        v18.f(i3).b(this, v18.k5);
        v18.f(i3).b(this, v18.H1);
        arrayList.add(rect);
        m32 m32Var = new m32(this, context);
        this.B2 = m32Var;
        m32Var.setDelegate(new n32(this));
        this.d = m32Var;
        m32Var.addOnAttachStateChangeListener(new jd(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        m32 m32Var2 = this.d;
        int i5 = this.w;
        m32Var2.setPadding(i5, 0, i5, 0);
        a aVar = new a(context, f6cVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(cm.M(46.0f));
        aVar.setBackButtonDrawable(new af0(false));
        int i6 = j6c.d5;
        m7c.l(aVar, 1, i6, f6cVar);
        jn0 jn0Var4 = jn0Var2;
        int i7 = j6c.C5;
        m7c.l(aVar, 3, i7, f6cVar);
        m7c.l(aVar, 5, i6, f6cVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new o32(this, (byte) 0));
        z2b z2bVar = new z2b(context, f6cVar);
        this.k2 = z2bVar;
        jn0 jn0Var5 = jn0Var;
        z2bVar.setBackButtonDrawable(new af0(false));
        z2bVar.setTitleGlass(true);
        z2bVar.setAlpha(0.0f);
        z2bVar.setVisibility(4);
        z2bVar.setMenuOverlayProvider(new rh0(this, (byte) 1));
        this.l2 = new x62(aVar, z2bVar, y2aVar);
        z2bVar.setActionBarMenuOnItemClick(new o32(this, (byte) 1));
        g3b a = z2bVar.C().a(-100, 2131231252);
        this.o2 = a;
        a.setContentDescription(on6.M0(2131754834, null));
        a.Y(false, false);
        f3b menu = z2bVar.getMenu();
        tt7 tt7Var = new tt7();
        this.u2 = tt7Var;
        menu.getClass();
        g3b b = menu.b(-101, 0, null, tt7Var, cm.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(on6.M0(2131754834, null));
        b.Y(false, false);
        g3b a2 = z2bVar.getMenu().a(-102, 2131232516);
        this.q2 = a2;
        a2.setContentDescription(on6.M0(2131745440, null));
        a2.Y(false, false);
        g3b a3 = z2bVar.getMenu().a(-103, 2131231252);
        this.r2 = a3;
        a3.setContentDescription(on6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        ca5 ca5Var4 = ca5Var;
        t7 t7Var = new t7(context, null, 0, j6c.u0(i6, this.a), false, f6cVar);
        this.t2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231252);
        t7Var.setContentDescription(on6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new g22(this, (byte) 11));
        t7Var.setAdditionalYOffset(cm.M(72.0f));
        t7Var.setTranslationX(cm.M(1.0f));
        w2a c0 = j6c.c0(j6c.u0(i7, this.a), 6, -1);
        i7c M3 = m7c.M(i7);
        t7Var.setBackground(c0);
        m7c.j(t7Var, c0, null, M3, f6cVar);
        t7 t7Var2 = new t7(context, null, 0, j6c.u0(i6, this.a), false, f6cVar);
        this.v2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new tt7());
        t7Var2.setContentDescription(on6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(cm.M(72.0f));
        t7Var2.setTranslationX(-cm.M(3.0f));
        w2a c02 = j6c.c0(j6c.u0(i7, this.a), 6, -1);
        i7c M4 = m7c.M(i7);
        t7Var2.setBackground(c02);
        m7c.j(t7Var2, c02, null, M4, f6cVar);
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final d42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                x42 x42Var;
                int i8;
                byte b2 = r2;
                d42 d42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = d42Var.i2;
                        if (j < 0 && (x42Var = (x42) d42Var.J1.get(-j)) != null) {
                            nx0 webViewContainer = x42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = d42Var.k1;
                        if (!z5) {
                            d42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = d42Var.k1;
                        if (z6) {
                            d42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        d42Var.H0();
                        return;
                    default:
                        if (d42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof p07) {
                                        p07 p07Var = (p07) entry.getValue();
                                        if (p07Var.d()) {
                                            p07Var.O = Boolean.valueOf(i0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout.T.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i9);
                                                if (childAt instanceof mn8) {
                                                    mn8 mn8Var = (mn8) childAt;
                                                    if (mn8Var.getPhotoEntry() == p07Var) {
                                                        mn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            d42Var.r1(true);
                            g3b g3bVar = d42Var.p2;
                            z2b z2bVar2 = d42Var.k2;
                            pr5 pr5Var = d42Var.w2;
                            if (pr5Var != null) {
                                pr5Var.f(true);
                            }
                            pr5 pr5Var2 = new pr5(d42Var.getContext(), 1);
                            d42Var.w2 = pr5Var2;
                            if (!i0) {
                                i8 = 2131748514;
                            } else {
                                i8 = 2131748515;
                            }
                            pr5Var2.v(cm.V2(on6.M0(i8, null)));
                            d42Var.w2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                            d42Var.w2.q(1.0f, -((d42Var.d.getWidth() - ((g3bVar.getWidth() / 2.0f) + (g3bVar.getX() + (z2bVar2.getMenu().getTranslationX() + z2bVar2.getMenu().getX())))) - cm.M(14.0f)));
                            d42Var.w2.setTranslationY(((z2bVar2.getTranslationY() + d42Var.i3.f) + d42Var.N0()) - cm.M(54.0f));
                            pr5 pr5Var3 = d42Var.w2;
                            pr5Var3.u0 = new e02(d42Var, pr5Var2, (byte) 4);
                            d42Var.d.addView(pr5Var3, zdf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            d42Var.w2.x();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            i = i6;
            t7 t7Var3 = new t7(context, null, 0, j6c.u0(i6, this.a), false, f6cVar);
            this.x2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(2131232516);
            t7Var3.setContentDescription(on6.M0(2131745440, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-cm.M(42.0f));
            w2a c03 = j6c.c0(j6c.u0(i7, this.a), 6, -1);
            i7c M5 = m7c.M(i7);
            t7Var3.setBackground(c03);
            m7c.j(t7Var3, c03, null, M5, f6cVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        } else {
            i = i6;
        }
        t7 t7Var4 = new t7(context, null, 0, j6c.u0(i, this.a), false, f6cVar);
        this.z2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(2131231252);
        t7Var4.setContentDescription(on6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        w2a c04 = j6c.c0(j6c.u0(i7, this.a), 3, -1);
        i7c M6 = m7c.M(i7);
        t7Var4.setBackground(c04);
        m7c.j(t7Var4, c04, null, M6, f6cVar);
        t7Var4.e(1, 2131232058, on6.M0(2131744401, null)).setOnClickListener(new View.OnClickListener(this) {
            public final d42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zw1 zw1Var;
                byte b2 = r3;
                f6c f6cVar2 = f6cVar;
                final d42 d42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        d42Var.k2.v(true);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = d42Var.n1;
                        q0.T1(null, eVar2, f6cVar2);
                        PhotoViewer.q0().U1(d42Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i8 = d42Var.Z2;
                        boolean z7 = d42Var.a3;
                        q02.h = i8;
                        q02.n = z7;
                        if (!d42Var.g3.F()) {
                            cm.w1(eVar2.getFragmentView().findFocus());
                            d42Var.j(d42Var.b.findFocus());
                        }
                        File w = aqb.w(d42Var.Q2, "webp");
                        Point point = cm.q;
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
                            pj4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        p07 p07Var = new p07(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(p07Var);
                        PhotoViewer q03 = PhotoViewer.q0();
                        u22 u22Var = new u22(d42Var, p07Var);
                        if (eVar2 instanceof zw1) {
                            zw1Var = (zw1) eVar2;
                        } else {
                            zw1Var = null;
                        }
                        q03.o1(arrayList2, 0, 11, false, u22Var, zw1Var);
                        if (d42Var.K0) {
                            PhotoViewer.q0().U(null, null, true, d42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        a32 a32Var = d42Var.Q1;
                        if (a32Var != null) {
                            ep7.e1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(d42Var.getContext(), f6cVar2);
                            a1Var.k1(a32Var.getText());
                            a1Var.d2 = new yvc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    d42 d42Var2 = d42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            d32 d32Var = d42Var2.b2;
                                            d32Var.setText(charSequence);
                                            d32Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            a32 a32Var2 = d42Var2.Q1;
                                            a32Var2.setText(charSequence);
                                            a32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = d42Var.d1;
                            if (d42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.i1(j, z5, new m22(d42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        d32 d32Var = d42Var.b2;
                        if (d32Var != null) {
                            ep7.e1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(d42Var.getContext(), f6cVar2);
                            a1Var2.k1(d32Var.getText());
                            a1Var2.d2 = new yvc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    d42 d42Var2 = d42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            d32 d32Var2 = d42Var2.b2;
                                            d32Var2.setText(charSequence);
                                            d32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            a32 a32Var2 = d42Var2.Q1;
                                            a32Var2.setText(charSequence);
                                            a32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = d42Var.d1;
                            if (d42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.i1(j2, z6, new m22(d42Var, (byte) 0));
                            a1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        t7Var4.setMenuYOffset(cm.M(-12.0f));
        t7Var4.setAdditionalXOffset(cm.M(12.0f));
        bz0 bz0Var = new bz0((byte) 2, context, this);
        this.y2 = bz0Var;
        bz0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, f6cVar);
        this.s1 = chatAttachAlertPhotoLayout;
        r32VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, zdf.c(-1.0f, -1));
        v22 v22Var = new v22(this, context, (byte) 0);
        this.h1 = v22Var;
        this.d.addView(v22Var, zdf.g());
        w22 w22Var = new w22(context);
        this.a2 = w22Var;
        this.d.addView(w22Var, zdf.e(-1, -2, 55));
        this.d.addView(aVar, zdf.c(-2.0f, -1));
        this.d.addView(z2bVar, zdf.c(-2.0f, -1));
        x22 x22Var = new x22(this, context, (byte) 0);
        this.E2 = x22Var;
        y22 y22Var = new y22(this, context);
        this.F2 = y22Var;
        y22Var.setClipChildren(true);
        y22Var.setClipToPadding(false);
        w32 w32Var = new w32(this, context);
        this.H2 = w32Var;
        y22Var.setAdapter(w32Var);
        ug6 ug6Var = new ug6(0, false);
        this.G2 = ug6Var;
        y22Var.setLayoutManager(ug6Var);
        y22Var.setVerticalScrollBarEnabled(false);
        y22Var.setHorizontalScrollBarEnabled(false);
        y22Var.setItemAnimator(null);
        y22Var.setLayoutAnimation(null);
        m7c.l(y22Var, 21, j6c.u5, f6cVar);
        y22Var.C2 = true;
        y22Var.setOverScrollMode(2);
        b95 b95Var = this.e;
        jn0Var5.j = b95Var;
        jn0Var4.j = b95Var;
        ca5 ca5Var5 = ca5Var2;
        h95 a4 = zh0.a(b95Var, t95Var2, y95Var, v22Var);
        this.f1 = a4;
        h95 c = zh0.c(this.e, t95Var2, y95Var, v22Var, cm.M(72.0f), cm.M(96.0f), cm.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        hn0 c2 = jn0Var5.c(x22Var, pfe.g(f6cVar), false);
        c2.s(cm.M(28.0f));
        c2.r(cm.M(7.0f));
        x22Var.setBackground(c2);
        y22Var.setPadding(cm.M(11.0f), cm.M(11.0f), cm.M(11.0f), cm.M(11.0f));
        y22Var.setClipToOutline(true);
        tj tjVar = t2d.a;
        y22Var.setOutlineProvider(new r2d(cm.M(11.0f), cm.M(28.0f)));
        y22Var.setImportantForAccessibility(1);
        x22Var.addView(y22Var, zdf.g());
        this.d.addView(x22Var, zdf.e(-1, 70, 81));
        y22Var.setOnItemClickListener(new k0(this, f6cVar, (byte) 8));
        y22Var.setOnItemLongClickListener(new g22(this, (byte) 2));
        ko koVar = new ko(context, true, false, true);
        this.L2 = koVar;
        koVar.setVisibility(8);
        koVar.setAlpha(0.0f);
        koVar.setGravity(17);
        koVar.setTypeface(cm.o());
        int M7 = cm.M(16.0f);
        koVar.setPadding(M7, 0, M7, 0);
        koVar.setTextSize(cm.M(14.0f));
        koVar.setOnClickListener(new View.OnClickListener(this) {
            public final d42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                x42 x42Var;
                int i8;
                byte b2 = r2;
                d42 d42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = d42Var.i2;
                        if (j < 0 && (x42Var = (x42) d42Var.J1.get(-j)) != null) {
                            nx0 webViewContainer = x42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = d42Var.k1;
                        if (!z5) {
                            d42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = d42Var.k1;
                        if (z6) {
                            d42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        d42Var.H0();
                        return;
                    default:
                        if (d42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof p07) {
                                        p07 p07Var = (p07) entry.getValue();
                                        if (p07Var.d()) {
                                            p07Var.O = Boolean.valueOf(i0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.T.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i9);
                                                if (childAt instanceof mn8) {
                                                    mn8 mn8Var = (mn8) childAt;
                                                    if (mn8Var.getPhotoEntry() == p07Var) {
                                                        mn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            d42Var.r1(true);
                            g3b g3bVar = d42Var.p2;
                            z2b z2bVar2 = d42Var.k2;
                            pr5 pr5Var = d42Var.w2;
                            if (pr5Var != null) {
                                pr5Var.f(true);
                            }
                            pr5 pr5Var2 = new pr5(d42Var.getContext(), 1);
                            d42Var.w2 = pr5Var2;
                            if (!i0) {
                                i8 = 2131748514;
                            } else {
                                i8 = 2131748515;
                            }
                            pr5Var2.v(cm.V2(on6.M0(i8, null)));
                            d42Var.w2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                            d42Var.w2.q(1.0f, -((d42Var.d.getWidth() - ((g3bVar.getWidth() / 2.0f) + (g3bVar.getX() + (z2bVar2.getMenu().getTranslationX() + z2bVar2.getMenu().getX())))) - cm.M(14.0f)));
                            d42Var.w2.setTranslationY(((z2bVar2.getTranslationY() + d42Var.i3.f) + d42Var.N0()) - cm.M(54.0f));
                            pr5 pr5Var3 = d42Var.w2;
                            pr5Var3.u0 = new e02(d42Var, pr5Var2, (byte) 4);
                            d42Var.d.addView(pr5Var3, zdf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            d42Var.w2.x();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(koVar, zdf.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(cm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, zdf.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i8 = j6c.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView, i8, f6cVar, mode);
        imageView.setImageResource(2131231850);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final d42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                x42 x42Var;
                int i82;
                byte b2 = r2;
                d42 d42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = d42Var.i2;
                        if (j < 0 && (x42Var = (x42) d42Var.J1.get(-j)) != null) {
                            nx0 webViewContainer = x42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = d42Var.k1;
                        if (!z5) {
                            d42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = d42Var.k1;
                        if (z6) {
                            d42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        d42Var.H0();
                        return;
                    default:
                        if (d42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof p07) {
                                        p07 p07Var = (p07) entry.getValue();
                                        if (p07Var.d()) {
                                            p07Var.O = Boolean.valueOf(i0);
                                            for (int i9 = 0; i9 < chatAttachAlertPhotoLayout2.T.getChildCount(); i9++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i9);
                                                if (childAt instanceof mn8) {
                                                    mn8 mn8Var = (mn8) childAt;
                                                    if (mn8Var.getPhotoEntry() == p07Var) {
                                                        mn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            d42Var.r1(true);
                            g3b g3bVar = d42Var.p2;
                            z2b z2bVar2 = d42Var.k2;
                            pr5 pr5Var = d42Var.w2;
                            if (pr5Var != null) {
                                pr5Var.f(true);
                            }
                            pr5 pr5Var2 = new pr5(d42Var.getContext(), 1);
                            d42Var.w2 = pr5Var2;
                            if (!i0) {
                                i82 = 2131748514;
                            } else {
                                i82 = 2131748515;
                            }
                            pr5Var2.v(cm.V2(on6.M0(i82, null)));
                            d42Var.w2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                            d42Var.w2.q(1.0f, -((d42Var.d.getWidth() - ((g3bVar.getWidth() / 2.0f) + (g3bVar.getX() + (z2bVar2.getMenu().getTranslationX() + z2bVar2.getMenu().getX())))) - cm.M(14.0f)));
                            d42Var.w2.setTranslationY(((z2bVar2.getTranslationY() + d42Var.i3.f) + d42Var.N0()) - cm.M(54.0f));
                            pr5 pr5Var3 = d42Var.w2;
                            pr5Var3.u0 = new e02(d42Var, pr5Var2, (byte) 4);
                            d42Var.d.addView(pr5Var3, zdf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            d42Var.w2.x();
                            return;
                        }
                        return;
                }
            }
        });
        x22 x22Var2 = new x22(this, context, (byte) 1);
        this.P1 = x22Var2;
        z22 z22Var = new z22(this, context);
        this.O1 = z22Var;
        x22Var2.addView(z22Var, zdf.e(-1, -1, 119));
        hn0 c3 = jn0Var4.c(m32Var, pfe.n(f6cVar), false);
        this.M1 = c3;
        c3.Y = true;
        c3.t(cm.M(29.0f), cm.M(29.0f), 0.0f, 0.0f);
        c3.v(cm.M(32.0f));
        c3.W.g = 0.4f;
        c3.o();
        hn0 c4 = jn0Var5.c(z22Var, pfe.n(f6cVar), false);
        this.N1 = c4;
        c4.s(cm.M(22.0f));
        c4.r(cm.M(7.0f));
        z22Var.setPadding(cm.M(7.0f), cm.M(5.0f), cm.M(7.0f), cm.M(5.0f));
        x22Var2.setWillNotDraw(false);
        x22Var2.setVisibility(4);
        x22Var2.setAlpha(0.0f);
        this.d.addView(x22Var2, zdf.e(-1, -2, 83));
        x22Var2.setOnTouchListener(new s8((byte) 28));
        ko koVar2 = new ko(context, false, false, false);
        this.D0 = koVar2;
        koVar2.setAllowCancel(true);
        koVar2.setScaleProperty(0.6f);
        koVar2.setVisibility(8);
        koVar2.setTextSize(cm.M(15.0f));
        int i9 = j6c.s6;
        m7c.U(koVar2, i9, f6cVar);
        koVar2.setTypeface(cm.o());
        koVar2.setGravity(17);
        z22Var.addView(koVar2, zdf.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        sc scVar = new sc(context);
        this.G0 = scVar;
        imageView2.setImageDrawable(scVar);
        imageView2.setScaleType(scaleType);
        int i10 = j6c.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView2, i10, f6cVar, mode2);
        int i11 = j6c.c6;
        w2a c05 = j6c.c0(j6c.u0(i11, this.a), 1, cm.M(16.0f));
        i7c M8 = m7c.M(i11);
        imageView2.setBackground(c05);
        m7c.j(imageView2, c05, null, M8, f6cVar);
        z22Var.addView(imageView2, zdf.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(on6.M0(2131755003, null));
        nkf.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final d42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zw1 zw1Var;
                byte b2 = r3;
                f6c f6cVar2 = f6cVar;
                final d42 d42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        d42Var.k2.v(true);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = d42Var.n1;
                        q0.T1(null, eVar2, f6cVar2);
                        PhotoViewer.q0().U1(d42Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i82 = d42Var.Z2;
                        boolean z7 = d42Var.a3;
                        q02.h = i82;
                        q02.n = z7;
                        if (!d42Var.g3.F()) {
                            cm.w1(eVar2.getFragmentView().findFocus());
                            d42Var.j(d42Var.b.findFocus());
                        }
                        File w = aqb.w(d42Var.Q2, "webp");
                        Point point = cm.q;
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
                            pj4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        p07 p07Var = new p07(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(p07Var);
                        PhotoViewer q03 = PhotoViewer.q0();
                        u22 u22Var = new u22(d42Var, p07Var);
                        if (eVar2 instanceof zw1) {
                            zw1Var = (zw1) eVar2;
                        } else {
                            zw1Var = null;
                        }
                        q03.o1(arrayList2, 0, 11, false, u22Var, zw1Var);
                        if (d42Var.K0) {
                            PhotoViewer.q0().U(null, null, true, d42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        a32 a32Var = d42Var.Q1;
                        if (a32Var != null) {
                            ep7.e1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(d42Var.getContext(), f6cVar2);
                            a1Var.k1(a32Var.getText());
                            a1Var.d2 = new yvc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    d42 d42Var2 = d42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            d32 d32Var2 = d42Var2.b2;
                                            d32Var2.setText(charSequence);
                                            d32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            a32 a32Var2 = d42Var2.Q1;
                                            a32Var2.setText(charSequence);
                                            a32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = d42Var.d1;
                            if (d42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.i1(j, z5, new m22(d42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        d32 d32Var = d42Var.b2;
                        if (d32Var != null) {
                            ep7.e1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(d42Var.getContext(), f6cVar2);
                            a1Var2.k1(d32Var.getText());
                            a1Var2.d2 = new yvc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    d42 d42Var2 = d42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            d32 d32Var2 = d42Var2.b2;
                                            d32Var2.setText(charSequence);
                                            d32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            a32 a32Var2 = d42Var2.Q1;
                                            a32Var2.setText(charSequence);
                                            a32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = d42Var.d1;
                            if (d42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.i1(j2, z6, new m22(d42Var, (byte) 0));
                            a1Var2.show();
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
        this.O0 = ep7.s1(ztc.w0).H0();
        a32 a32Var = new a32(this, context, m32Var, f6cVar);
        this.Q1 = a32Var;
        a32Var.N = true;
        a32Var.setKeyboardHost(sudVar);
        a32Var.setHint(on6.M0(2131754447, "AddCaption"));
        a32Var.v();
        a32Var.getEditText().setLayoutParams(zdf.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        a32Var.getEditText().addTextChangedListener(new b32(this, (byte) 0));
        z22Var.addView(a32Var, zdf.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        z22Var.setClipChildren(false);
        x22Var2.setClipChildren(false);
        a32Var.setClipChildren(false);
        w22Var.setPadding(cm.M(10.0f), cm.M(2.0f), cm.M(10.0f), cm.M(10.0f));
        w22Var.setWillNotDraw(false);
        d32 d32Var = new d32(this, context, m32Var, f6cVar);
        this.b2 = d32Var;
        d32Var.N = true;
        d32Var.setKeyboardHost(sudVar);
        d32Var.getEditText().addTextChangedListener(new e32(this, eVar));
        d32Var.getEditText().setPadding(0, cm.M(9.0f), 0, cm.M(9.0f));
        d32Var.getEditText().setLayoutParams(zdf.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        d32Var.getEditText().setTextSize(1, 17.0f);
        d32Var.getEmojiButton().setLayoutParams(zdf.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        d32Var.setHint(on6.M0(2131754447, "AddCaption"));
        w22Var.addView(d32Var, zdf.e(-1, -2, 119));
        w22Var.setAlpha(0.0f);
        w22Var.setVisibility(8);
        a32Var.addView(imageView, zdf.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        hn0 c5 = jn0Var5.c(w22Var, pfe.n(f6cVar), false);
        c5.s(cm.M(22.0f));
        c5.r(cm.M(7.0f));
        w22Var.setBackground(c5);
        w22Var.setPadding(cm.M(11.0f), cm.M(9.0f), cm.M(11.0f), cm.M(9.0f));
        ko koVar3 = new ko(context, false, false, false);
        this.E0 = koVar3;
        koVar3.setScaleProperty(0.6f);
        koVar3.setVisibility(8);
        koVar3.setTextSize(cm.M(15.0f));
        m7c.U(koVar3, i9, f6cVar);
        koVar3.setTypeface(cm.o());
        koVar3.setGravity(17);
        koVar3.setAllowCancel(true);
        w22Var.addView(koVar3, zdf.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231851);
        m7c.s(imageView3, j6c.Ie, f6cVar, mode);
        d32Var.addView(imageView3, zdf.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final d42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                x42 x42Var;
                int i82;
                byte b2 = r2;
                d42 d42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = d42Var.i2;
                        if (j < 0 && (x42Var = (x42) d42Var.J1.get(-j)) != null) {
                            nx0 webViewContainer = x42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = d42Var.k1;
                        if (!z5) {
                            d42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = d42Var.k1;
                        if (z6) {
                            d42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        d42Var.H0();
                        return;
                    default:
                        if (d42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof p07) {
                                        p07 p07Var = (p07) entry.getValue();
                                        if (p07Var.d()) {
                                            p07Var.O = Boolean.valueOf(i0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.T.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i92);
                                                if (childAt instanceof mn8) {
                                                    mn8 mn8Var = (mn8) childAt;
                                                    if (mn8Var.getPhotoEntry() == p07Var) {
                                                        mn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            d42Var.r1(true);
                            g3b g3bVar = d42Var.p2;
                            z2b z2bVar2 = d42Var.k2;
                            pr5 pr5Var = d42Var.w2;
                            if (pr5Var != null) {
                                pr5Var.f(true);
                            }
                            pr5 pr5Var2 = new pr5(d42Var.getContext(), 1);
                            d42Var.w2 = pr5Var2;
                            if (!i0) {
                                i82 = 2131748514;
                            } else {
                                i82 = 2131748515;
                            }
                            pr5Var2.v(cm.V2(on6.M0(i82, null)));
                            d42Var.w2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                            d42Var.w2.q(1.0f, -((d42Var.d.getWidth() - ((g3bVar.getWidth() / 2.0f) + (g3bVar.getX() + (z2bVar2.getMenu().getTranslationX() + z2bVar2.getMenu().getX())))) - cm.M(14.0f)));
                            d42Var.w2.setTranslationY(((z2bVar2.getTranslationY() + d42Var.i3.f) + d42Var.N0()) - cm.M(54.0f));
                            pr5 pr5Var3 = d42Var.w2;
                            pr5Var3.u0 = new e02(d42Var, pr5Var2, (byte) 4);
                            d42Var.d.addView(pr5Var3, zdf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            d42Var.w2.x();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        sc scVar2 = new sc(context);
        this.I0 = scVar2;
        imageView4.setImageDrawable(scVar2);
        imageView4.setScaleType(scaleType);
        m7c.s(imageView4, i10, f6cVar, mode2);
        w2a c06 = j6c.c0(j6c.u0(i11, this.a), 1, cm.M(16.0f));
        i7c M9 = m7c.M(i11);
        imageView4.setBackground(c06);
        m7c.j(imageView4, c06, null, M9, f6cVar);
        w22Var.addView(imageView4, zdf.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(on6.M0(2131755003, null));
        nkf.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final d42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zw1 zw1Var;
                byte b2 = r3;
                f6c f6cVar2 = f6cVar;
                final d42 d42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        d42Var.k2.v(true);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = d42Var.n1;
                        q0.T1(null, eVar2, f6cVar2);
                        PhotoViewer.q0().U1(d42Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i82 = d42Var.Z2;
                        boolean z7 = d42Var.a3;
                        q02.h = i82;
                        q02.n = z7;
                        if (!d42Var.g3.F()) {
                            cm.w1(eVar2.getFragmentView().findFocus());
                            d42Var.j(d42Var.b.findFocus());
                        }
                        File w = aqb.w(d42Var.Q2, "webp");
                        Point point = cm.q;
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
                            pj4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        p07 p07Var = new p07(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(p07Var);
                        PhotoViewer q03 = PhotoViewer.q0();
                        u22 u22Var = new u22(d42Var, p07Var);
                        if (eVar2 instanceof zw1) {
                            zw1Var = (zw1) eVar2;
                        } else {
                            zw1Var = null;
                        }
                        q03.o1(arrayList2, 0, 11, false, u22Var, zw1Var);
                        if (d42Var.K0) {
                            PhotoViewer.q0().U(null, null, true, d42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        a32 a32Var2 = d42Var.Q1;
                        if (a32Var2 != null) {
                            ep7.e1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(d42Var.getContext(), f6cVar2);
                            a1Var.k1(a32Var2.getText());
                            a1Var.d2 = new yvc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    d42 d42Var2 = d42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            d32 d32Var2 = d42Var2.b2;
                                            d32Var2.setText(charSequence);
                                            d32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            a32 a32Var22 = d42Var2.Q1;
                                            a32Var22.setText(charSequence);
                                            a32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = d42Var.d1;
                            if (d42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.i1(j, z5, new m22(d42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        d32 d32Var2 = d42Var.b2;
                        if (d32Var2 != null) {
                            ep7.e1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(d42Var.getContext(), f6cVar2);
                            a1Var2.k1(d32Var2.getText());
                            a1Var2.d2 = new yvc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    d42 d42Var2 = d42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            d32 d32Var22 = d42Var2.b2;
                                            d32Var22.setText(charSequence);
                                            d32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            a32 a32Var22 = d42Var2.Q1;
                                            a32Var22.setText(charSequence);
                                            a32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = d42Var.d1;
                            if (d42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.i1(j2, z6, new m22(d42Var, (byte) 0));
                            a1Var2.show();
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
        x22 x22Var3 = new x22(this, context, (byte) 2);
        this.T1 = x22Var3;
        x22Var3.setFocusable(true);
        x22Var3.setFocusableInTouchMode(true);
        x22Var3.setVisibility(4);
        x22Var3.setScaleX(0.2f);
        x22Var3.setScaleY(0.2f);
        x22Var3.setAlpha(0.0f);
        x22Var3.setClipChildren(false);
        x22Var3.setClipToPadding(false);
        this.d.addView(x22Var3, zdf.e(110, 50, 85));
        f32 f32Var = new f32(this, f6cVar, context);
        this.U1 = f32Var;
        f32Var.setImportantForAccessibility(2);
        x22Var3.addView(f32Var, zdf.e(-1, -1, 119));
        f32Var.setTranslationX(this.w);
        int M10 = cm.M(52.0f);
        int M11 = cm.M(38.0f);
        f32Var.O = M10;
        f32Var.P = M11;
        f32Var.S = cm.M(7.0f);
        f32Var.T = cm.M(6.0f);
        f32Var.w0 = true;
        f32Var.setOnClickListener(new View.OnClickListener(this) {
            public final d42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                x42 x42Var;
                int i82;
                byte b2 = r2;
                d42 d42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = d42Var.i2;
                        if (j < 0 && (x42Var = (x42) d42Var.J1.get(-j)) != null) {
                            nx0 webViewContainer = x42Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = d42Var.k1;
                        if (!z5) {
                            d42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = d42Var.k1;
                        if (z6) {
                            d42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        d42Var.H0();
                        return;
                    default:
                        if (d42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof p07) {
                                        p07 p07Var = (p07) entry.getValue();
                                        if (p07Var.d()) {
                                            p07Var.O = Boolean.valueOf(i0);
                                            for (int i92 = 0; i92 < chatAttachAlertPhotoLayout2.T.getChildCount(); i92++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i92);
                                                if (childAt instanceof mn8) {
                                                    mn8 mn8Var = (mn8) childAt;
                                                    if (mn8Var.getPhotoEntry() == p07Var) {
                                                        mn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                hwa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            d42Var.r1(true);
                            g3b g3bVar = d42Var.p2;
                            z2b z2bVar2 = d42Var.k2;
                            pr5 pr5Var = d42Var.w2;
                            if (pr5Var != null) {
                                pr5Var.f(true);
                            }
                            pr5 pr5Var2 = new pr5(d42Var.getContext(), 1);
                            d42Var.w2 = pr5Var2;
                            if (!i0) {
                                i82 = 2131748514;
                            } else {
                                i82 = 2131748515;
                            }
                            pr5Var2.v(cm.V2(on6.M0(i82, null)));
                            d42Var.w2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                            d42Var.w2.q(1.0f, -((d42Var.d.getWidth() - ((g3bVar.getWidth() / 2.0f) + (g3bVar.getX() + (z2bVar2.getMenu().getTranslationX() + z2bVar2.getMenu().getX())))) - cm.M(14.0f)));
                            d42Var.w2.setTranslationY(((z2bVar2.getTranslationY() + d42Var.i3.f) + d42Var.N0()) - cm.M(54.0f));
                            pr5 pr5Var3 = d42Var.w2;
                            pr5Var3.u0 = new e02(d42Var, pr5Var2, (byte) 4);
                            d42Var.d.addView(pr5Var3, zdf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            d42Var.w2.x();
                            return;
                        }
                        return;
                }
            }
        });
        f32Var.setOnLongClickListener(new do1(this, context, f6cVar, eVar, (byte) 1));
        textPaint.setTextSize(cm.M(12.0f));
        textPaint.setTypeface(cm.o());
        v22 v22Var2 = new v22(this, context, (byte) 1);
        v22Var2.setAlpha(0.0f);
        v22Var2.setScaleX(0.2f);
        v22Var2.setScaleY(0.2f);
        if (z) {
            N();
        }
        me8 me8Var = new me8(context);
        this.W0 = me8Var;
        this.d.addView(me8Var, zdf.c(-1.0f, -1));
        nn0 nn0Var = new nn0(f6cVar);
        nn0Var.e = new g22(this, (byte) 4);
        nn0Var.c = new g22(this, (byte) 5);
        nn0Var.d = new g22(this, (byte) 6);
        nn0Var.b = new g22(this, (byte) 7);
        float O = cm.O(3.3333333f);
        float O2 = cm.O(0.6666667f);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = cm.O(1.0f);
        float O4 = cm.O(0.6666667f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        aVar.S(jn0Var5, nn0Var, false);
        z2bVar.d0 = jn0Var5;
        z2bVar.e0 = nn0Var;
        z2bVar.A();
        z2bVar.setMenuGlassColorProvider(pfe.l(f6cVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(jn0Var5, nn0Var);
        if (ca5Var5 != null && ca5Var4 != null) {
            z95 z95Var = new z95(ca5Var5, ca5Var4);
            jn0 jn0Var6 = new jn0(z95Var, ca5Var4, y95Var);
            jn0Var6.k = true;
            int M12 = cm.M(48.0f);
            jn0Var6.d = M12;
            jn0Var6.e = M12;
            jn0Var6.j = this.e;
            z2bVar.E0 = jn0Var6;
            z2bVar.F0 = z95Var;
        }
        wq9Var.f(1L, false);
        this.e.i(this.d);
        b95 b95Var2 = this.e;
        b95Var2.a = new g22(this, (byte) 8);
        if (q85Var != null) {
            b95Var2.p = new g22(this, (byte) 9);
            jr jrVar2 = b95Var2.q;
            if (jrVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i2 = -1;
                obj.b = -1;
                b95Var2.q = obj;
                jrVar = obj;
            } else {
                i2 = -1;
                jrVar = jrVar2;
            }
            jrVar.b = i2;
        }
    }

    public static boolean H(r32 r32Var) {
        if (r32Var != null && r32Var.getImeMode() == 0 && r32Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(r32 r32Var) {
        if (r32Var != null) {
            int i = m7c.b;
            Object tag = r32Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            r32Var.setTag(2131296712, Integer.valueOf(i));
            try {
                m7c.c0(r32Var, true);
                r32Var.i();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public static float j1(r32 r32Var) {
        if (r32Var != null && !r32Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static boolean y0(TLRPC.User user) {
        if (user != null && !muc.D(user) && !muc.v(user) && !muc.z(user) && !muc.C(user.id) && !muc.B(user) && !muc.u(user) && user.id != 489000 && !ep7.K2(user)) {
            return true;
        }
        return false;
    }

    public static void z(nz nzVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = nzVar.A.isEmpty();
            RectF rectF = nzVar.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            nzVar.B = Math.max(nzVar.B, f2);
        }
    }

    public final void A(r32 r32Var) {
        float j1 = j1(r32Var);
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        float f = this.C3;
        if (f == j1) {
            return;
        }
        if (this.r3.a == 0) {
            this.C3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new h22(this, (byte) 2));
        ofFloat.addListener(new gz(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i83.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        x32 x32Var = this.g3;
        if (x32Var != null && !this.D2) {
            boolean F = x32Var.F();
            this.D2 = true;
            hm7 hm7Var = new hm7(this, editTextBoldCursor, z, (byte) 12);
            if (F) {
                j = 200;
            } else {
                j = 0;
            }
            cm.g3(hm7Var, j);
        }
    }

    public final void B() {
        if (i0().a.length() <= 0) {
            return;
        }
        this.K1.c(i0().getText());
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int o0 = o0();
            j6c.A1(o0, drawable);
            this.i4 = o0;
            M(o0);
            D(true);
            this.d.invalidate();
        }
    }

    public final void C(nz nzVar) {
        int i;
        z2b z2bVar = this.k2;
        if (z2bVar != null) {
            z2bVar.setTranslationY(nzVar.D - nzVar.f);
            View backButton = z2bVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = nzVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (nzVar.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (nzVar.l < 0.5f) {
                z = true;
            }
            z2bVar.setForceSkipTouches(z);
            if (z2bVar.getDoneButton() != null) {
                z2bVar.Z(1.0f - nzVar.l, l0() - cm.M(7.0f), cm.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            r32[] r32VarArr = this.I1;
            if (i >= r32VarArr.length) {
                break;
            }
            r32 r32Var = r32VarArr[i];
            if (r32Var != null) {
                r32Var.w();
            }
            i++;
        }
        int i2 = this.Q2;
        v18.f(i2).n(this, v18.V0);
        v18.f(i2).n(this, v18.b5);
        v18.f(i2).n(this, v18.k5);
        v18.f(i2).n(this, v18.H1);
        this.Z0 = true;
        a32 a32Var = this.Q1;
        if (a32Var != null) {
            a32Var.q();
        }
        d32 d32Var = this.b2;
        if (d32Var != null) {
            d32Var.q();
        }
    }

    public final void D(boolean z) {
        r32 r32Var;
        r32 r32Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        y82 y82Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        z2b z2bVar = this.k2;
        if (z2bVar != null) {
            y2b y2bVar = z2bVar.c;
            x62 x62Var = this.l2;
            if (x62Var != null && (r32Var = this.K1) != null) {
                r32 r32Var3 = this.L1;
                if (r32Var3 != null && x62Var.d == 0.0f) {
                    r32Var2 = r32Var3;
                } else {
                    r32Var2 = r32Var;
                }
                y32 headerSpec = r32Var2.getHeaderSpec();
                r32 r32Var4 = this.m4;
                boolean z5 = true;
                if (r32Var2 != r32Var4 && (r32Var4 == null || (y82Var = this.z1) == null || ((r32Var2 != (chatAttachAlertPhotoLayout = this.s1) || r32Var4 != y82Var) && (r32Var2 != y82Var || r32Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (x62Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !r32Var2.a0())) {
                    W0(false, z);
                    if (this.j4 > 0.0f) {
                        return;
                    }
                }
                r32 r32Var5 = this.m4;
                if (r32Var5 != r32Var2) {
                    this.m4 = r32Var2;
                    if (r32Var5 != null) {
                        r32Var5.A(false);
                    }
                    r32Var2.A(true);
                }
                if (x62Var.d >= 0.5f) {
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
                if (!TextUtils.equals(charSequence, this.n4)) {
                    this.n4 = charSequence;
                    if (z && z2bVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!z2bVar.M()) {
                            z2bVar.setTitle(charSequence);
                            z2bVar.d0(b, y2bVar.h);
                        } else {
                            y2bVar.n = b;
                            y2bVar.f(charSequence, z6, 150L, i83.h);
                            y2bVar.a(0);
                        }
                        this.p4 = b;
                    } else {
                        z2bVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.o4 || b != this.p4) {
                    this.o4 = runnable2;
                    this.p4 = b;
                    z2bVar.d0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231248;
                }
                int i2 = this.q4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        z2bVar.setBackButtonImageAnimated(i);
                    } else {
                        z2bVar.setBackButtonImage(i);
                    }
                    this.q4 = i;
                }
                this.o2.Y(headerSpec.g, z);
                this.p2.Y(headerSpec.h, z);
                this.q2.Y(false, z);
                this.r2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (z2bVar.getDoneButton() == null) {
                        z2bVar.B(40, on6.M0(2131751712, null), b3b.b, a3b.b);
                        z2bVar.Z(1.0f - this.i3.l, l0() - cm.M(7.0f), cm.M(7.0f));
                    }
                    z2bVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    c3b c3bVar = z2bVar.n;
                    if (c3bVar != null) {
                        z2bVar.removeView(c3bVar);
                        z2bVar.n = null;
                        z2bVar.r();
                        z2bVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !r32Var2.a0()) {
                    z5 = false;
                }
                W0(z5, z);
            }
        }
    }

    public final void D0() {
        if (!this.Q && this.d != null && this.K1 != null) {
            M0();
        }
    }

    public final void E(int i) {
        int i2;
        int i3;
        View[] f0 = f0();
        if (f0 != null) {
            if (i == 0 && this.D3 == null) {
                this.C3 = j1(this.K1);
            }
            int round = Math.round(i * this.C3);
            z32 z32Var = this.r3;
            if (i == z32Var.a && round == z32Var.b) {
                return;
            }
            for (View view : f0) {
                x22 x22Var = this.E2;
                if (view == x22Var) {
                    i2 = z32Var.b;
                } else {
                    i2 = z32Var.a;
                }
                if (view == x22Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            z32Var.a = i;
            z32Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = muc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = on6.a0("BotRemoveFromMenu", null, 2131752977, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = on6.M0(2131752976, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        if (tL_attachMenuBot == null) {
            a0 = on6.a0("BotRemoveInlineFromMenu", null, 2131752975, r);
        }
        eeVar.X = cm.V2(a0);
        alertDialog$Builder.j(on6.M0(2131747437, "OK"), new df(this, tL_attachMenuBot, user, (byte) 20));
        wz8.z("Cancel", 2131752564, alertDialog$Builder, null);
    }

    public final void F() {
        boolean z = false;
        cm.r3(this, 0, false, null);
        if (cm.B(o0()) > 0.721d) {
            z = true;
        }
        cm.l3(this, z);
    }

    public final void F0() {
        int i = 0;
        while (true) {
            r32[] r32VarArr = this.I1;
            if (i < r32VarArr.length) {
                r32 r32Var = r32VarArr[i];
                if (r32Var != null) {
                    r32Var.K();
                }
                i++;
            } else {
                this.j3 = true;
                return;
            }
        }
    }

    public final void G() {
        r32 r32Var;
        h95 h95Var;
        a82 a82Var;
        int i;
        nz nzVar = this.i3;
        z2b z2bVar = this.k2;
        if (z2bVar != null) {
            z2bVar.setRowHeight(nzVar.C);
        }
        v22 v22Var = this.h1;
        if (v22Var != null && (h95Var = this.f1) != null) {
            int left = v22Var.getLeft();
            int top = v22Var.getTop();
            Rect rect = this.i1;
            rect.set(nzVar.h, (int) Math.max(nzVar.u, 0.0f), nzVar.i, (int) Math.ceil(nzVar.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            h95Var.setBounds(rect);
            h95Var.setAlpha((int) (nzVar.F * 255.0f));
            rect.set(nzVar.h, (int) Math.floor(nzVar.G), nzVar.i, nzVar.e);
            rect.offset(i2, i3);
            h95 h95Var2 = this.g1;
            h95Var2.setBounds(rect);
            h95Var2.setAlpha((int) (nzVar.H * 255.0f));
            v22Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (a82Var = chatAttachAlertPhotoLayout.T) != null && a82Var.getFastScroll() != null && a82Var.getFastScroll().l0 != (i = ((int) (nzVar.E - nzVar.f)) + chatAttachAlertPhotoLayout.S1)) {
                a82Var.getFastScroll().l0 = i;
                if (a82Var.h1 != null && a82Var.getMeasuredHeight() != 0) {
                    a82Var.q1();
                    a82Var.p1(a82Var.getTop());
                    a82Var.h1.invalidate();
                }
            }
        }
        C(nzVar);
        w22 w22Var = this.a2;
        if (w22Var != null && w22Var.getVisibility() == 0) {
            u1();
        }
        if (nzVar.m && this.L1 != null) {
            r32 r32Var2 = this.K1;
            float f = nzVar.u - nzVar.q;
            if (r32Var2.getTranslationY() != f) {
                r32Var2.setTranslationY(f);
                r32Var2.u();
            }
            r32 r32Var3 = this.L1;
            float f2 = nzVar.u - nzVar.k[1];
            if (r32Var3.getTranslationY() != f2) {
                r32Var3.setTranslationY(f2);
                r32Var3.u();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                r32Var = this.K1;
            } else {
                r32Var = this.L1;
            }
            if (r32Var != null) {
                r32Var.R(nzVar);
            }
        }
        this.d.invalidate();
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            r32[] r32VarArr = this.I1;
            if (i >= r32VarArr.length) {
                break;
            }
            r32 r32Var = r32VarArr[i];
            if (r32Var != null) {
                r32Var.N();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.F();
        }
        w32 w32Var = this.H2;
        if (w32Var != null) {
            w32Var.f();
        }
    }

    public final void H0() {
        jz0 jz0Var;
        ug7 ug7Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (ug7Var != null && ug7Var.w5() && !dg2.z(i, 24, ug7.B0(this.O2.k)) && (eVar instanceof zw1)) {
            zw1 zw1Var = (zw1) eVar;
            ij7 ij7Var = zw1Var.B5;
            if (ij7Var == null) {
                ij7Var = ij7.b(this.O2.k.suggested_post);
            }
            if (!afb.R(i, ij7Var.a)) {
                zw1Var.Cc(ij7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            cm.C3(this.D0);
            cm.C3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!ep7.s1(i).N3() && ep7.s1(i).q4.r1.f() > this.P0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.O2 == null && (eVar instanceof zw1)) {
            zw1 zw1Var2 = (zw1) eVar;
            if (zw1Var2.a8()) {
                sud I = ek.I(getContext(), zw1Var2.a(), new g22(this, (byte) 13), this.a);
                if (I != null) {
                    jz0Var = (jz0) I.b;
                } else {
                    jz0Var = null;
                }
                this.q1 = jz0Var;
                return;
            }
        }
        r32 r32Var = this.K1;
        if (r32Var != this.s1 && r32Var != this.z1) {
            if (!r32Var.W(true, 0, 0, this.Z1, v0())) {
                this.I4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.Z1, v0());
    }

    public final void I() {
        this.H3 = null;
        this.G3 = false;
        RecyclerView recyclerView = this.M3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.w0(this.N3);
        }
        this.M3 = null;
    }

    public final void I0(int i) {
        Activity activity;
        boolean z = true;
        e eVar = this.n1;
        if (i == 3) {
            if (this.U2 || !J()) {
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
        } else if (i == 6 && cm.K1(eVar)) {
            if (this.x1 == null) {
                k72 k72Var = new k72(this, getContext(), this.a, (this.L0 || this.Y2) ? false : false);
                this.x1 = k72Var;
                this.I1[5] = k72Var;
                i72 i72Var = this.y4;
                if (i72Var != null) {
                    k72Var.setDelegate(i72Var);
                } else if (eVar instanceof zw1) {
                    k72Var.setDelegate(new g22(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final boolean J() {
        e eVar = this.n1;
        if ((eVar instanceof zw1) && ((zw1) eVar).b5()) {
            return true;
        }
        return false;
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        f6c f6cVar = this.a;
        if (!z2 && z) {
            ua2 ua2Var = new ua2(3, this, f6cVar, getContext());
            this.X0 = ua2Var;
            d1(ua2Var);
        }
        int i = 1;
        if (this.u1 == null) {
            n42 n42Var = new n42(this, f6cVar, getContext());
            this.u1 = n42Var;
            this.I1[3] = n42Var;
            n42Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new g22(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof zw1) {
            TLRPC.Chat chat = ((zw1) eVar).e;
            n42 n42Var2 = this.u1;
            if ((chat == null || dg2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            n42Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K(CharSequence charSequence) {
        e eVar = this.n1;
        if (eVar instanceof zw1) {
            return ChatActivityEnterView.N(this.Q2, ((zw1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void K0() {
        boolean z;
        boolean z2 = this.X2;
        f6c f6cVar = this.a;
        if (!z2) {
            ua2 ua2Var = new ua2(5, this, f6cVar, getContext());
            this.X0 = ua2Var;
            d1(ua2Var);
        }
        if (this.t1 == null) {
            q52 q52Var = new q52(this, f6cVar, getContext());
            this.t1 = q52Var;
            this.I1[2] = q52Var;
            q52Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new k32(this));
        }
        e eVar = this.n1;
        if (eVar instanceof zw1) {
            TLRPC.Chat chat = ((zw1) eVar).e;
            q52 q52Var2 = this.t1;
            if (chat != null && !dg2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            q52Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.t1);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            Q();
        } else if (i == 3) {
            P();
        } else if (i == 4) {
            P();
        } else if (i == 5) {
            P();
            f32 f32Var = this.U1;
            if (f32Var != null) {
                f32Var.setEphemeralFactor(f);
                f32Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.j4 = f;
            x62 x62Var = this.l2;
            if (x62Var != null && x62Var.e != f) {
                x62Var.e = f;
                x62Var.a();
            }
            m32 m32Var = this.d;
            if (m32Var != null) {
                m32Var.invalidate();
            }
        }
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.R2;
        f6c f6cVar = this.a;
        if (!z2 && z) {
            ua2 ua2Var = new ua2(4, this, f6cVar, getContext());
            this.X0 = ua2Var;
            d1(ua2Var);
        }
        boolean z3 = false;
        if (this.y1 == null) {
            if (this.R0) {
                i = 2;
            } else {
                i = 0;
            }
            j62 j62Var = new j62(i, this, f6cVar, getContext());
            this.y1 = j62Var;
            this.I1[4] = j62Var;
            j62Var.setDelegate(new l32(this));
        }
        int i2 = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof zw1) {
                TLRPC.Chat chat = ((zw1) eVar).e;
                j62 j62Var2 = this.y1;
                if ((chat == null || dg2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                    i2 = -1;
                }
                j62Var2.setMaxSelectedFiles(i2);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                j62 j62Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                j62Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        j62 j62Var4 = this.y1;
        j62Var4.u0 = this.R0;
        if (z) {
            d1(j62Var4);
        }
    }

    public final void M(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            r32 r32Var = this.L1;
            if (r32Var == null) {
                r32Var = this.K1;
            }
            if ((r32Var instanceof x42) && (customActionBarColorKey = ((x42) r32Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = j6c.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        y95 y95Var = this.M4;
        if (y95Var.b != i) {
            y95Var.a(i);
            o1();
            v22 v22Var = this.h1;
            if (v22Var != null) {
                v22Var.invalidate();
            }
        }
    }

    public final void M0() {
        if (this.H3 == null && q0() > this.W.e && !this.V0 && this.L1 == null && H(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int n0 = n0(this.K1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                this.K1.getKeyboardList().D0(currentItemTop - n0, 250, i83.h);
            }
        }
    }

    public final void N() {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        y22 y22Var = this.F2;
        if (y22Var == null) {
            return;
        }
        int childCount = y22Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            y22Var.getChildAt(i9);
        }
        boolean z2 = this.k3;
        if (z2) {
            i = j6c.Qg;
        } else {
            i = j6c.d5;
        }
        bz0 bz0Var = this.y2;
        f6c f6cVar = this.a;
        m7c.X(bz0Var, i, f6cVar);
        if (z2) {
            i2 = j6c.Qg;
        } else {
            i2 = j6c.d5;
        }
        int u0 = j6c.u0(i2, f6cVar);
        if (this.a4 && u0 == this.Z3) {
            z = false;
        } else {
            z = true;
        }
        this.a4 = true;
        this.Z3 = u0;
        t7 t7Var = this.t2;
        if (z) {
            t7Var.setIconColor(u0);
        }
        Drawable background = t7Var.getBackground();
        if (z2) {
            i3 = j6c.Rg;
        } else {
            i3 = j6c.C5;
        }
        j6c.A1(j6c.u0(i3, f6cVar), background);
        int i10 = j6c.y8;
        t7Var.O(j6c.u0(i10, f6cVar), false);
        t7Var.O(j6c.u0(i10, f6cVar), true);
        t7Var.I(j6c.u0(j6c.A8, f6cVar));
        t7 t7Var2 = this.v2;
        if (t7Var2 != null && z) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.x2;
        if (t7Var3 != null) {
            if (z) {
                t7Var3.setIconColor(u0);
            }
            Drawable background2 = t7Var3.getBackground();
            if (z2) {
                i7 = j6c.Rg;
            } else {
                i7 = j6c.C5;
            }
            j6c.A1(j6c.u0(i7, f6cVar), background2);
        }
        a32 a32Var = this.Q1;
        f6c f6cVar2 = a32Var.P;
        sz3 sz3Var = a32Var.a;
        int i11 = a32Var.O;
        if (i11 == 0) {
            sz3Var.setHintTextColor(j6c.u0(j6c.B6, f6cVar2));
            int i12 = j6c.A6;
            sz3Var.setCursorColor(j6c.u0(i12, f6cVar2));
            sz3Var.setTextColor(j6c.u0(i12, f6cVar2));
        } else if (i11 != 2 && i11 != 3) {
            sz3Var.setHintTextColor(j6c.u0(j6c.n5, f6cVar2));
            sz3Var.setTextColor(j6c.u0(j6c.d5, f6cVar2));
        } else {
            sz3Var.setHintTextColor(-1929379841);
            sz3Var.setTextColor(-1);
            sz3Var.setCursorColor(-1);
            sz3Var.setHandlesColor(-1);
            sz3Var.setHighlightColor(822083583);
            sz3Var.H = -1;
        }
        a32Var.c.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.Ie, f6cVar2), PorterDuff.Mode.MULTIPLY));
        tz3 tz3Var = a32Var.d;
        if (tz3Var != null) {
            tz3Var.updateColors();
        }
        m7c.l(y22Var, 21, j6c.u5, f6cVar);
        if (z2) {
            i4 = j6c.Qg;
        } else {
            i4 = j6c.d5;
        }
        a aVar = this.j2;
        m7c.l(aVar, 1, i4, f6cVar);
        if (z2) {
            i5 = j6c.Rg;
        } else {
            i5 = j6c.C5;
        }
        m7c.l(aVar, 3, i5, f6cVar);
        if (z2) {
            i6 = j6c.Qg;
        } else {
            i6 = j6c.d5;
        }
        m7c.l(aVar, 5, i6, f6cVar);
        v1();
        int o0 = o0();
        j6c.A1(o0, this.r);
        this.i4 = o0;
        M(o0);
        this.d.invalidate();
        while (true) {
            r32[] r32VarArr = this.I1;
            if (i8 < r32VarArr.length) {
                r32 r32Var = r32VarArr[i8];
                if (r32Var != null) {
                    r32Var.i();
                }
                i8++;
            } else {
                F();
                return;
            }
        }
    }

    public final int N0() {
        float f;
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = cm.M(configuration.screenWidthDp);
            i2 = cm.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= cm.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return cm.M(f);
    }

    public final void O(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d42.O(boolean):void");
    }

    public final void P() {
        float f;
        float f2 = this.y0.e;
        float f3 = this.z0.e;
        float a = l7f.a(this.A0.e);
        if (this.Y2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        sx4.d(this.R1, cyb.C(f2, f3, a, f));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        m32 m32Var = this.d;
        if (m32Var != null) {
            m32Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof j7b) {
                ((j7b) obj).d();
            }
        }
        I();
        r32 r32Var = this.m4;
        this.m4 = null;
        if (r32Var != null) {
            r32Var.A(false);
        }
        R();
        z2b z2bVar = this.k2;
        if (z2bVar != null) {
            z2bVar.v(false);
        }
        this.t1 = null;
        this.B1 = null;
        this.u1 = null;
        this.v1 = null;
        this.w1 = null;
        this.x1 = null;
        this.y1 = null;
        this.F1 = null;
        this.D1 = null;
        this.C1 = null;
        this.E1 = null;
        this.A1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.J1;
            if (i >= longSparseArray.size()) {
                break;
            }
            x42 x42Var = (x42) longSparseArray.valueAt(i);
            if (x42Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(x42Var)) {
                    arrayList.add(x42Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            r32[] r32VarArr = this.I1;
            if (i2 >= r32VarArr.length) {
                break;
            }
            r32 r32Var2 = r32VarArr[i2];
            if (r32Var2 != null) {
                r32Var2.w();
                this.d.removeView(r32VarArr[i2]);
                r32VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.G1) {
            this.G1 = false;
            this.H1 = 0.0f;
            e eVar = this.n1;
            if (eVar != null && eVar.getFragmentView() != null) {
                View fragmentView = eVar.getFragmentView();
                WeakHashMap weakHashMap = c2d.a;
                s1d.c(fragmentView);
            }
        }
    }

    public final void Q() {
        f32 f32Var = this.U1;
        x22 x22Var = this.T1;
        w22 w22Var = this.a2;
        if (w22Var != null && w22Var.getVisibility() == 0 && w22Var.getAlpha() != 0.0f) {
            float f = this.v0.e;
            float abs = Math.abs(cm.U1(-1.0f, 1.0f, f));
            f32Var.setAlpha(abs * abs * abs * abs);
            x22Var.setTranslationY(cm.U1(0.0f, ((w22Var.getTranslationY() + w22Var.getTop()) - x22Var.getTop()) + cm.M(8.0f), i83.j.getInterpolation(f)));
            return;
        }
        x22Var.setTranslationY(0.0f);
        f32Var.setAlpha(1.0f);
    }

    public final void Q0() {
        m32 m32Var;
        I();
        this.O3 = false;
        if (f0() != null) {
            E(0);
        }
        z32 z32Var = this.r3;
        z32Var.a = 0;
        z32Var.b = 0;
        z32Var.c = 0;
        z32Var.d = 0;
        z32Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        r32 r32Var = this.x3;
        if (r32Var != null) {
            this.x3 = null;
            r32Var.G();
        }
        this.y3 = false;
        r32 r32Var2 = this.K1;
        if (r32Var2 != null) {
            r32Var2.E();
        }
        r32 r32Var3 = this.L1;
        if (r32Var3 != null && r32Var3 != this.K1) {
            r32Var3.E();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (m32Var = this.d) != null) {
            m32Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        a32 a32Var = this.Q1;
        if (a32Var != null && this.J4 != null) {
            l1();
        }
        if (a32Var != null) {
            a32Var.s(false);
            a32Var.e();
        }
        d32 d32Var = this.b2;
        if (d32Var != null) {
            d32Var.s(false);
            d32Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.r(true);
        }
        z2b z2bVar = this.k2;
        if (z2bVar != null && z2bVar.Q) {
            z2bVar.w(true);
        }
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof zw1) {
            zw1 zw1Var = (zw1) eVar;
            TLRPC.Chat chat = zw1Var.e;
            if (zw1Var.j() != null || ((dg2.T(chat) && chat.megagroup) || !dg2.T(chat))) {
                SharedPreferences.Editor edit = ep7.s1(this.Q2).c4.edit();
                edit.putBoolean("silent_" + zw1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (K(i0().getText())) {
            return true;
        }
        B();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.G0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long j0 = j0();
        r32 r32Var = this.K1;
        if (r32Var != null) {
            i3 = r32Var.getSelectedItemsCount();
        }
        return ek.Y(this.Q2, j0, e0() + i3, new yvc() {
            @Override
            public final void a(Object obj) {
                d42 d42Var = d42.this;
                d42Var.P2 = true;
                d42Var.g3.G0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        int i;
        boolean z;
        float f;
        float f2;
        float f3;
        boolean z2;
        int i2;
        ?? r17;
        float f4;
        w22 w22Var;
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
        z22 z22Var;
        if (this.d != null && this.K1 != null && !this.f4) {
            nz nzVar = this.i3;
            nzVar.K = 0;
            RectF rectF = nzVar.A;
            RectF rectF2 = nzVar.y;
            int[] iArr = nzVar.b;
            float[] fArr = nzVar.k;
            nzVar.C = N0();
            jz jzVar = this.b;
            nzVar.a(jzVar.getWidth());
            nzVar.c = jzVar.getHeight();
            nzVar.d = this.d.getWidth();
            nzVar.e = this.d.getHeight();
            boolean z4 = this.o1;
            if (z4) {
                i = 0;
            } else {
                i = this.W.c;
            }
            nzVar.f = i;
            nzVar.g = this.W.e;
            int i3 = this.w;
            nzVar.h = i3;
            nzVar.i = this.d.getWidth() - i3;
            nzVar.j = p0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (nzVar.f + iArr[i4]) - nzVar.j;
            }
            r32 r32Var = this.L1;
            if (r32Var != null && ((this.K1 instanceof y82) || (r32Var instanceof y82))) {
                z = true;
            } else {
                z = false;
            }
            nzVar.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.l1;
            } else {
                f = 0.0f;
            }
            nzVar.s = f;
            x62 x62Var = this.l2;
            if (x62Var != null) {
                f2 = x62Var.d;
            } else {
                f2 = 0.0f;
            }
            nzVar.l = f2;
            nzVar.a(this.j4);
            if (nzVar.m) {
                float f13 = nzVar.p;
                f3 = (cm.M(78.0f) * nzVar.o) + nk4.z(fArr[1], f13, nzVar.n, f13);
            } else if (nzVar.r) {
                float f14 = fArr[0];
                f3 = nk4.z(fArr[1], f14, nzVar.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = nzVar.l;
            nzVar.u = nk4.z(0.0f, max, f15, max) - nzVar.t;
            nzVar.v = 1.0f - f15;
            int i5 = this.i4;
            nzVar.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            nzVar.x = z2;
            int M2 = cm.M(7.0f);
            rectF2.setEmpty();
            nzVar.z = 0.0f;
            w22 w22Var2 = this.a2;
            if (w22Var2 != null && w22Var2.getVisibility() == 0 && w22Var2.getAlpha() > 0.0f) {
                float r0 = r0(nzVar) + w22Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(w22Var2.getX() + f16, r0 + f16, (w22Var2.getX() + w22Var2.getWidth()) - f16, (r0 + w22Var2.getHeight()) - f16);
                nzVar.z = w22Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            nzVar.B = 0.0f;
            x22 x22Var = this.E2;
            if (x22Var != null) {
                w22Var = w22Var2;
                z(nzVar, x22Var, x22Var.getY(), M2, M2, x22Var.getAlpha());
            } else {
                w22Var = w22Var2;
            }
            x22 x22Var2 = this.P1;
            if (x22Var2 != null && (z22Var = this.O1) != null && z22Var.getAlpha() > 0.0f) {
                z(nzVar, x22Var2, x22Var2.getY(), M2 + z22Var.getTop() + ((int) this.c3), 0, x22Var2.getAlpha() * z22Var.getAlpha());
            }
            x22 x22Var3 = this.T1;
            if (x22Var3 != null) {
                if (w22Var != null && w22Var.getVisibility() == 0 && w22Var.getAlpha() != 0.0f) {
                    f11 = this.v0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    z(nzVar, x22Var3, x22Var3.getTop(), 0, 0, (f4 - f11) * x22Var3.getAlpha());
                }
            }
            ko koVar = this.L2;
            if (koVar != null) {
                int i6 = i2;
                z(nzVar, koVar, koVar.getY(), i6 == 1 ? 1 : 0, i2, koVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            nzVar.a((int) this.d0);
            nzVar.D = Math.max(nzVar.f, nzVar.u - cm.M(f4));
            r32 r32Var2 = this.L1;
            if (r32Var2 == null || x62Var == null || x62Var.d != 0.0f) {
                r32Var2 = this.K1;
            }
            if (this.K1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            r32 r32Var3 = this.L1;
            if (r32Var3 != null) {
                if (nzVar.m) {
                    f9 = nzVar.n;
                } else if (nzVar.r) {
                    f9 = nzVar.s;
                } else {
                    f9 = f4;
                }
                if (r32Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = nk4.z(f10, f5, f9, f5);
            }
            float M3 = cm.M(6.0f) + N0() + nzVar.f;
            if (!rectF2.isEmpty()) {
                M3 = nk4.z(rectF2.bottom + cm.M(5.33f), M3, nzVar.z, M3);
            }
            nzVar.E = M3;
            if (!r32Var2.l() && x62Var != null && x62Var.h && x62Var.g) {
                f6 = x62Var.d;
            } else {
                f6 = 0.0f;
            }
            nzVar.F = f6;
            if (rectF.isEmpty()) {
                M = nzVar.e;
            } else {
                M = rectF.top - cm.M(9.0f);
            }
            nzVar.G = M;
            nzVar.H = nzVar.B * f5;
            r32 r32Var4 = this.K1;
            r32 r32Var5 = this.L1;
            nzVar.a(iArr[r5]);
            nzVar.a(iArr[r17]);
            nzVar.a(nzVar.c);
            nzVar.a(nzVar.d);
            nzVar.a(nzVar.e);
            nzVar.a(nzVar.f);
            nzVar.a(nzVar.g);
            nzVar.a(nzVar.h);
            nzVar.a(nzVar.i);
            nzVar.a(nzVar.j);
            nzVar.a(fArr[r5]);
            nzVar.a(fArr[r17]);
            nzVar.a(nzVar.l);
            if (nzVar.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            nzVar.a(f7);
            nzVar.a(nzVar.n);
            nzVar.a(nzVar.o);
            nzVar.a(nzVar.p);
            nzVar.a(nzVar.q);
            if (nzVar.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            nzVar.a(f8);
            nzVar.a(nzVar.s);
            nzVar.a(nzVar.t);
            nzVar.a(nzVar.u);
            nzVar.a(nzVar.v);
            nzVar.a(nzVar.w >>> 16);
            nzVar.a(nzVar.w & 65535);
            if (nzVar.x) {
                f12 = f4;
            }
            nzVar.a(f12);
            nzVar.a(rectF2.left);
            nzVar.a(rectF2.top);
            nzVar.a(rectF2.right);
            nzVar.a(rectF2.bottom);
            nzVar.a(nzVar.z);
            nzVar.a(rectF.left);
            nzVar.a(rectF.top);
            nzVar.a(rectF.right);
            nzVar.a(rectF.bottom);
            nzVar.a(nzVar.B);
            nzVar.a(nzVar.C);
            nzVar.a(nzVar.D);
            nzVar.a(nzVar.E);
            nzVar.a(nzVar.F);
            nzVar.a(nzVar.G);
            nzVar.a(nzVar.H);
            if (r32Var4 == nzVar.M && r32Var5 == nzVar.N && nzVar.K == nzVar.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= nzVar.K) {
                        break;
                    } else if (Float.compare(nzVar.I[i7], nzVar.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = nzVar.J;
            nzVar.J = nzVar.I;
            nzVar.I = fArr2;
            nzVar.L = nzVar.K;
            nzVar.M = r32Var4;
            nzVar.N = r32Var5;
            if (z3) {
                nzVar.a++;
                this.f4 = r17;
                try {
                    G();
                } finally {
                    this.f4 = r5;
                }
            }
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.S3;
        xm1 xm1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(xm1Var);
            this.S3 = null;
        }
        if (z && (eVar = this.n1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.S3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(xm1Var);
        }
    }

    public final void T() {
        qd1 qd1Var = new qd1(this, getContext(), this.d1, LaunchActivity.Q(), this.a, (byte) 1);
        this.J4 = qd1Var;
        qd1Var.p(new ha5(this));
        m32 m32Var = this.d;
        m32Var.addView(this.J4, m32Var.indexOfChild(this.P1), zdf.e(-1, -1, 83));
        qd1 qd1Var2 = this.J4;
        qd1Var2.getAdapter().c = false;
        qd1Var2.getAdapter().d = false;
        qd1Var2.getAdapter().e = false;
        e eVar = this.n1;
        boolean z = true;
        if (eVar instanceof zw1) {
            qd1Var2.getAdapter().q0 = false;
            zw1 zw1Var = (zw1) eVar;
            pd7 adapter = qd1Var2.getAdapter();
            zw1Var.j();
            TLRPC.Chat chat = zw1Var.e;
            adapter.getClass();
            adapter.p0 = chat;
            qd1Var2.getAdapter().V(zw1Var.v8);
            pd7 adapter2 = qd1Var2.getAdapter();
            if (zw1Var.e == null) {
                z = false;
            }
            adapter2.i0 = z;
        } else {
            qd1Var2.getAdapter().q0 = true;
            qd1Var2.getAdapter().V(null);
            qd1Var2.getAdapter().i0 = false;
        }
        qd1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        final boolean z3;
        boolean z4;
        final boolean z5;
        int i;
        float f;
        float f2;
        float measuredHeight;
        this.v0.a(z, z2);
        yz3 i0 = i0();
        this.k1 = z;
        yz3 i02 = i0();
        int i2 = 0;
        if (this.P1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        r32 r32Var = this.K1;
        if (r32Var != this.s1 && r32Var != this.z1) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (this.k1 && z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i3 = 8;
        w22 w22Var = this.a2;
        float f3 = 1.0f;
        z22 z22Var = this.O1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            w22Var.setVisibility(i3);
            ViewPropertyAnimator animate = w22Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).setUpdateListener(new h22(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final d42 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    d42 d42Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                d42Var.O1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                d42Var.a2.setVisibility(8);
                            }
                            d42Var.w1();
                            return;
                    }
                }
            }).start();
            z22Var.setVisibility(0);
            ViewPropertyAnimator animate2 = z22Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = z22Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(i83Var).setUpdateListener(new h22(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final d42 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    d42 d42Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                d42Var.O1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                d42Var.a2.setVisibility(8);
                            }
                            d42Var.w1();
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
            w22Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            w22Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            z22Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = z22Var.getMeasuredHeight();
            }
            z22Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            z22Var.setVisibility(i2);
        }
        if (i0 != i02) {
            i0.m(true);
            i02.setText(cn.cloneSpans(i0.getText()));
            i02.getEditText().setAllowTextEntitiesIntersection(i0.getEditText().getAllowTextEntitiesIntersection());
            if (i0.getEditText().isFocused()) {
                i02.getEditText().requestFocus();
                i02.getEditText().setSelection(i0.getEditText().getSelectionStart(), i0.getEditText().getSelectionEnd());
            }
        }
        cm.f3(new us0(this, (byte) 1));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            x42 x42Var = (x42) arrayList.get(size);
            if ((x42Var != this.K1 || this.Q) && x42Var != this.L1) {
                arrayList.remove(size);
                x42Var.w();
                ViewParent parent = x42Var.getParent();
                m32 m32Var = this.d;
                if (parent == m32Var) {
                    m32Var.removeView(x42Var);
                }
            }
        }
    }

    public final void U0(int i, ug7 ug7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (ug7Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.p0();
        }
        if (this.O2 == ug7Var && this.N2 == i) {
            return;
        }
        this.O2 = ug7Var;
        if (ug7Var != null && ug7Var.E2()) {
            if (this.O2.N3()) {
                i = 2;
            } else if (this.O2.Z2()) {
                i = 1;
            } else {
                i = 0;
            }
        }
        this.N2 = i;
        if (this.O2 != null) {
            this.Z2 = 1;
            this.a3 = false;
        } else {
            this.Z2 = -1;
            this.a3 = true;
        }
        this.H2.f();
        m1(0);
    }

    public final void V(boolean z) {
        this.I4 = true;
        dismiss();
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.H1;
        this.H1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        w62 w62Var = this.F1;
        if (w62Var != null) {
            w62Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W() {
        ee eeVar = this.H4;
        if (eeVar != null) {
            this.H4 = null;
            eeVar.dismiss();
        }
        y92 y92Var = this.v1;
        if (y92Var != null) {
            ee eeVar2 = y92Var.A1;
            if (eeVar2 != null) {
                y92Var.A1 = null;
                eeVar2.dismiss();
            }
            f61 f61Var = y92Var.z1;
            if (f61Var != null && f61Var.isShowing()) {
                f61Var.W();
                f61Var.C0();
            }
        }
        y92 y92Var2 = this.w1;
        if (y92Var2 != null) {
            ee eeVar3 = y92Var2.A1;
            if (eeVar3 != null) {
                y92Var2.A1 = null;
                eeVar3.dismiss();
            }
            f61 f61Var2 = y92Var2.z1;
            if (f61Var2 != null && f61Var2.isShowing()) {
                f61Var2.W();
                f61Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.q0().V0() && PhotoViewer.q0().e2 == this) {
            PhotoViewer.q0().A(false, true);
        }
        vz1 vz1Var = this.p1;
        if (vz1Var != null) {
            this.p1 = null;
            vz1Var.f(false);
        }
        jz0 jz0Var = this.q1;
        if (jz0Var != null) {
            this.q1 = null;
            if (jz0Var.isShowing()) {
                jz0Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.q0(false);
        }
        a32 a32Var = this.Q1;
        if (a32Var != null) {
            cm.w1(a32Var.getEditText());
        }
        d32 d32Var = this.b2;
        if (d32Var != null) {
            cm.w1(d32Var.getEditText());
        }
        c0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                cm.r(o1Var);
                this.R = null;
            }
            this.S = false;
            c();
            if (!this.Q) {
                this.Q = true;
                DialogInterface.OnDismissListener onDismissListener = this.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.E4 = true;
            try {
                d();
            } finally {
                this.E4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A0(true);
        }
    }

    public final void W0(boolean z, boolean z2) {
        boolean z3;
        m32 m32Var;
        float f;
        fo0 fo0Var = this.k4;
        if (fo0Var.f == z) {
            ef4 ef4Var = fo0Var.h;
            if (ef4Var != null && ef4Var.h) {
                return;
            }
            float f2 = fo0Var.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f2 == f) {
                return;
            }
        }
        if (z2 && (m32Var = this.d) != null && m32Var.isAttachedToWindow()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l4 = !z3;
        try {
            fo0Var.a(z, z3);
        } finally {
            this.l4 = false;
        }
    }

    public final void X(int i) {
        int i2;
        if (!this.Q) {
            this.Q = true;
            c();
            this.H = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            m32 m32Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (m32Var != null) {
                i2 = m32Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(m32Var, property, cm.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, uo.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(i83.g);
            this.y.addListener(new gz(this, (byte) 0));
            v18.e().k(v18.l1, 512);
            this.y.start();
        }
        this.K1.y(i);
    }

    public final void X0(int i, boolean z) {
        if (this.O2 != null) {
            return;
        }
        this.Z2 = i;
        this.a3 = z;
    }

    public final void Y(r32 r32Var) {
        y82 y82Var = this.z1;
        if (r32Var == y82Var) {
            y82Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = y82Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                y82Var.g0 = null;
            }
            y82Var.R.setAlpha(0.0f);
            y82Var.b0 = null;
            x82 x82Var = y82Var.P;
            ArrayList arrayList = x82Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((w82) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    v82 v82Var = (v82) arrayList2.get(i2);
                    a7b a7bVar = v82Var.s;
                    if (a7bVar != null) {
                        a7bVar.b(v82Var.O.z);
                        v82Var.s = null;
                    }
                }
            }
            arrayList.clear();
            x82Var.c.clear();
            x82Var.h = new ArrayList();
            x82Var.d = new HashMap();
            x82Var.requestLayout();
            y82Var.f0();
        }
        r32Var.setVisibility(8);
        if (r32Var != this.s1) {
            ViewParent parent = r32Var.getParent();
            m32 m32Var = this.d;
            if (parent == m32Var) {
                m32Var.removeView(r32Var);
            }
        }
        r32Var.B();
    }

    public final void Y0(String str) {
        boolean z = true;
        this.c2 = (byte) 1;
        this.J0 = true;
        this.e2 = false;
        this.T2 = false;
        this.E2.setVisibility(8);
        this.y2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            d42 d42Var = chatAttachAlertPhotoLayout.d;
            if (d42Var.c2 == 0 || d42Var.J0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.E1 = z;
        }
    }

    public final void Z(int i) {
        this.e2 = true;
        this.E2.setVisibility(0);
        this.L0 = true;
        this.M0 = i;
        this.c2 = (byte) 0;
        this.J0 = false;
        this.K0 = false;
        this.N0 = null;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            this.y2.setTranslationY(0.0f);
            t7Var.setVisibility(8);
        }
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d42.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.K1.J();
        if (this.k2 != null) {
            m0();
        }
        cm.j2(on6.M0(2131754917, "AccDescrAttachButton"));
        if (!this.T2 && !this.S2) {
            J();
        }
    }

    public final void a0(c cVar) {
        String M0 = on6.M0(2131752081, null);
        bz0 bz0Var = this.y2;
        bz0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = cVar;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            bz0Var.setTranslationY(-cm.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void a1(long r20, java.lang.String r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d42.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(y32 y32Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        if (this.c2 == 0 && !this.f2 && !this.J0 && !this.R0) {
            z2 = false;
        } else {
            z2 = true;
        }
        CharSequence charSequence = null;
        if (z) {
            y32Var.c = on6.M0(2131753943, null);
            y32Var.d = new us0(this, (byte) 2);
            y32Var.e = (byte) 3;
        } else if (this.A2 || z2) {
            bz0 bz0Var = this.y2;
            if (bz0Var != null) {
                charSequence = bz0Var.getText();
            }
            y32Var.c = charSequence;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z2) {
                y32Var.d = new us0(this, (byte) 3);
                y32Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (!z && chatAttachAlertPhotoLayout != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((z3 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z3 && !this.J0 && !this.f2 && ((this.c2 != 0 || !this.A2) && (this.S2 || this.T2)))) {
            z4 = true;
        } else {
            z4 = false;
        }
        y32Var.g = z4;
        if (z3 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.y0()) {
                z5 = true;
                y32Var.h = z5;
                if (z3 || !this.K0 || this.z2 == null) {
                    z6 = false;
                }
                y32Var.i = z6;
            }
        }
        z5 = false;
        y32Var.h = z5;
        if (z3) {
        }
        z6 = false;
        y32Var.i = z6;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof zw1) && dg2.V(((zw1) eVar).e)) {
            new d51(this.B2, this.a).f(ep7.s1(this.Q2).q4.r1.f(), new e02(this, eVar, (byte) 5)).j();
        }
    }

    @Override
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            j7b j7bVar = this.U3;
            if (j7bVar != null) {
                j7bVar.d();
            }
            AnimatorSet animatorSet2 = this.V3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.H = (byte) 0;
        }
    }

    public final void c0() {
        r32 r32Var;
        if (this.H == 1) {
            nz nzVar = this.i3;
            float f = nzVar.t;
            j7b j7bVar = this.U3;
            if (j7bVar != null) {
                this.U3 = null;
                j7bVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            j32 j32Var = this.T3;
            j32Var.getClass();
            j32Var.b(this, valueOf.floatValue());
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            hq1 hq1Var = this.W3;
            this.W3 = null;
            if (hq1Var != null) {
                hq1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (r32Var = this.K1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new gl(this, r32Var, (byte) 7));
                ofFloat.addListener(new v5(this, r32Var, (byte) 15));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(i83.f);
                this.X3 = ofFloat;
                ofFloat.start();
                return;
            }
            nzVar.t = 0.0f;
            r32 r32Var2 = this.K1;
            if (r32Var2 != null) {
                r32Var2.setTranslationY(0.0f);
            }
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        a32 a32Var;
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
        r32 r32Var;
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
        this.w0.a(z, true);
        x22 x22Var = this.P1;
        if (x22Var.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z == z3) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        x22Var.setTag(num);
        a32 a32Var2 = this.Q1;
        if (a32Var2.getEditText().isFocused()) {
            j(a32Var2.getEditText());
        }
        a32Var2.m(true);
        this.b2.m(true);
        x62 x62Var = this.l2;
        x22 x22Var2 = this.E2;
        x22 x22Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                x22Var.setVisibility(0);
            }
            x22Var3.setVisibility(0);
        } else if (this.e2 && !x62Var.f) {
            x22Var2.setVisibility(0);
        }
        r32 r32Var2 = this.K1;
        if ((r32Var2 == this.s1 || r32Var2 == this.z1) && this.k1) {
            z4 = true;
        } else {
            z4 = false;
        }
        w22 w22Var = this.a2;
        z22 z22Var = this.O1;
        f32 f32Var = this.U1;
        float f20 = 1.0f;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z4) {
                w22Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(x22Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z22Var, property, f12));
            if (z && !z4) {
                z22Var.setVisibility(0);
                a32Var = a32Var2;
                arrayList.add(ObjectAnimator.ofFloat(z22Var, View.TRANSLATION_Y, 0.0f));
            } else {
                a32Var = a32Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(w22Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(x22Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(x22Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(x22Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(f32Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(f32Var, property3, f18));
            if (x62Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = cm.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(x22Var, property4, M2));
            } else if (this.e2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = cm.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(x22Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(x22Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new h22(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new y5(this, z, z4, (byte) 3));
            this.Y1.start();
            i = 0;
        } else {
            a32Var = a32Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            x22Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            z22Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                z22Var.setVisibility(0);
                f3 = 0.0f;
                z22Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            x22Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            x22Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            x22Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            w22Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            w22Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            f32Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            f32Var.setScaleY(f9);
            if (x62Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = cm.M(48.0f);
                }
                x22Var.setTranslationY(M);
            } else if (this.e2 && ((r32Var = this.K1) == null || r32Var.X())) {
                if (z) {
                    f10 = cm.M(84.0f);
                } else {
                    f10 = f3;
                }
                x22Var2.setTranslationY(f10);
            }
            if (!z) {
                x22Var.setVisibility(4);
                x22Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        f32Var.g(i, z2);
        if (this.O2 != null) {
            M1 = 0;
        } else {
            M1 = ep7.s1(this.Q2).M1(j0());
        }
        f32Var.i(e0() + this.K1.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) a32Var.getLayoutParams();
        int max = Math.max(cm.M(48.0f), f32Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            a32Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        x32 x32Var = this.g3;
        if (x32Var != null && !this.E4) {
            o1 o1Var = new o1(this, (byte) 16);
            this.F4 = o1Var;
            x32Var.u(o1Var);
            return;
        }
        this.F4 = null;
        P0();
    }

    public final void d0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (!this.Q) {
            if (editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                u(true, false);
                editTextBoldCursor.requestFocus();
                if (z) {
                    cm.f3(new e02(this, editTextBoldCursor, (byte) 6));
                }
            } else if (i > 0) {
                cm.g3(new ou1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.D2 = false;
            }
        }
    }

    public final void d1(r32 r32Var) {
        long j = this.i2;
        ua2 ua2Var = this.X0;
        if (r32Var == ua2Var) {
            j = ua2Var.O;
        } else if (r32Var == this.s1) {
            j = 1;
        } else if (r32Var == this.u1) {
            j = 3;
        } else if (r32Var == this.y1) {
            j = 4;
        } else if (r32Var == this.t1) {
            j = 5;
        } else if (r32Var == this.x1) {
            j = 6;
        } else if (r32Var == this.v1) {
            j = 9;
        } else if (r32Var == this.A1) {
            j = 10;
        } else if (r32Var == this.B1) {
            j = 11;
        } else if (r32Var == this.w1) {
            j = 12;
        } else if (r32Var == this.C1) {
            j = 14;
        } else if (r32Var == this.D1) {
            j = 13;
        } else if (r32Var == this.E1) {
            j = 16;
        } else if (r32Var == this.F1) {
            j = 17;
        }
        e1(r32Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.V0 && i != v18.b5 && i != v18.H1) {
            if (i == v18.k5) {
                this.O0 = ep7.s1(ztc.w0).H0();
                return;
            }
            return;
        }
        w32 w32Var = this.H2;
        if (w32Var != null) {
            w32Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        d32 d32Var;
        a32 a32Var;
        if (!this.K1.x() && !this.Q) {
            r32 r32Var = this.K1;
            w62 w62Var = this.F1;
            if (r32Var == w62Var && w62Var != null && !w62Var.c0 && w62Var.d1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.G1 = z;
            if (!z && (a32Var = this.Q1) != null) {
                j(a32Var.getEditText());
            }
            if (!this.G1 && (d32Var = this.b2) != null) {
                j(d32Var.getEditText());
            }
            e eVar = this.n1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            boolean z2 = this.I4;
            f6c f6cVar = this.a;
            if (!z2 && eVar != null && this.K1.getSelectedItemsCount() > 0 && !this.J0) {
                if (!this.G4) {
                    this.G4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, eVar.getParentActivity());
                    String M0 = on6.M0(2131751358, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131751359, null);
                    alertDialog$Builder.j(on6.M0(2131751365, null), new g22(this, (byte) 0));
                    alertDialog$Builder.g(on6.M0(2131752564, null), new g22(this, (byte) 3));
                    eeVar.setOnCancelListener(new zt0(this, (byte) 3));
                    eeVar.R = new n1(this, (byte) 14);
                    this.H4 = eeVar;
                    eeVar.show();
                    TextView textView = (TextView) eeVar.d(-1);
                    if (textView != null) {
                        m7c.X(textView, j6c.k7, f6cVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                r32[] r32VarArr = this.I1;
                if (i >= r32VarArr.length) {
                    break;
                }
                r32 r32Var2 = r32VarArr[i];
                if (r32Var2 != null && this.K1 != r32Var2) {
                    r32Var2.x();
                }
                i++;
            }
            cm.r3(this, lq2.o(j6c.u0(j6c.U6, f6cVar), 0), true, new g22(this, (byte) 14));
            if (eVar != null) {
                cm.o3(this, eVar.isLightStatusBar());
            }
            this.l3 = false;
            super.dismiss();
            this.I4 = false;
        }
    }

    public final int e0() {
        yg7 yg7Var;
        wg7 wg7Var;
        e eVar = this.n1;
        if (!(eVar instanceof zw1) || (yg7Var = ((zw1) eVar).A5) == null || (wg7Var = yg7Var.b) == null) {
            return 0;
        }
        return wg7Var.g.size();
    }

    public final void e1(r32 r32Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        l82 l82Var;
        l82 l82Var2;
        x42 x42Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        if (this.C2 == null && this.L1 == null && this.Y1 == null) {
            r32 r32Var2 = this.K1;
            if (r32Var2 == r32Var) {
                r32Var2.V();
                return;
            }
            y92 y92Var = this.w1;
            e eVar = this.n1;
            if (r32Var == y92Var && !ztc.h(this.Q2).p()) {
                new m09(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.z0.a(z2, z);
            this.B0.f(Long.valueOf(j), z);
            this.K2 = false;
            this.I2 = false;
            this.M2 = 0.0f;
            this.L2.setVisibility(8);
            RadialProgressView radialProgressView = this.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            x22 x22Var = this.E2;
            x22Var.setAlpha(1.0f);
            x22Var.setTranslationY(this.M2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.J1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((x42) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            this.i2 = j;
            y22 y22Var = this.F2;
            int childCount = y22Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = y22Var.getChildAt(i6);
                if (childAt instanceof t32) {
                    ((t32) childAt).b(true);
                } else if (childAt instanceof s32) {
                    ((s32) childAt).a(true);
                }
            }
            this.L1 = r32Var;
            z2b z2bVar = this.k2;
            if (z2bVar != null) {
                z2bVar.v(false);
            }
            x62 x62Var = this.l2;
            if (x62Var.d == 0.0f) {
                p1(this.L1);
            }
            if (this.L1.r() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (x62Var.g != z3) {
                x62Var.g = z3;
                x62Var.a();
            }
            R();
            this.K1.C();
            r32 r32Var3 = this.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (r32Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            this.L1.T(this.K1);
            this.L1.setVisibility(0);
            A(this.L1);
            I();
            if (r32Var.getParent() != null) {
                this.d.removeView(this.L1);
            }
            int indexOfChild = this.d.indexOfChild(this.K1);
            if (this.L1.getParent() != this.d) {
                O0(this.L1);
                m32 m32Var = this.d;
                r32 r32Var4 = this.L1;
                if (r32Var4 != this.x1) {
                    indexOfChild++;
                }
                m32Var.addView(r32Var4, indexOfChild, zdf.c(-1.0f, -1));
            }
            us0 us0Var = new us0(this, (byte) 7);
            r32 r32Var5 = this.K1;
            boolean z4 = r32Var5 instanceof y82;
            j32 j32Var = this.m1;
            if (!z4 && !(this.L1 instanceof y82)) {
                if (z) {
                    AnimatorSet animatorSet = this.s2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.s2 = null;
                    }
                    this.V0 = false;
                    if (x62Var.f) {
                        x62Var.f = false;
                        this.x0.a(false, true);
                        if (this.e2 && this.P1.getTag() == null) {
                            x22Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            cm.o3(this, eVar.isLightStatusBar());
                        }
                    }
                    S();
                    nz nzVar = this.i3;
                    nzVar.p = Math.max(nzVar.k[0], 0.0f);
                    nzVar.q = nzVar.u;
                    nzVar.n = 0.0f;
                    nzVar.o = 0.0f;
                    nzVar.m = true;
                    this.L1.setAlpha(0.0f);
                    r32 r32Var6 = this.K1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(this.K1, j32Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(x62Var, x62.i, x62Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(i83.f);
                    animatorSet2.addListener(new i32(this, nzVar, us0Var, r32Var6, (byte) 0));
                    this.C2 = animatorSet2;
                    r32 r32Var7 = this.K1;
                    j32Var.getClass();
                    j32Var.b(r32Var7, 0.0f);
                    animatorSet2.start();
                } else {
                    r32Var5.setAlpha(0.0f);
                    us0Var.run();
                    u1();
                    this.d.invalidate();
                }
            } else {
                int max = Math.max(this.L1.getWidth(), this.K1.getWidth());
                r32 r32Var8 = this.L1;
                if (r32Var8 instanceof y82) {
                    r32Var8.setTranslationX(max);
                    r32 r32Var9 = this.K1;
                    if ((r32Var9 instanceof ChatAttachAlertPhotoLayout) && (l82Var2 = ((ChatAttachAlertPhotoLayout) r32Var9).h0) != null) {
                        l82Var2.setVisibility(4);
                    }
                } else {
                    this.K1.setTranslationX(-max);
                    r32 r32Var10 = this.L1;
                    if (r32Var10 == chatAttachAlertPhotoLayout && (l82Var = ((ChatAttachAlertPhotoLayout) r32Var10).h0) != null) {
                        l82Var.setVisibility(0);
                    }
                }
                this.L1.setAlpha(1.0f);
                this.K1.setAlpha(1.0f);
                r32 r32Var11 = this.K1;
                if (z) {
                    j32Var.getClass();
                    j32Var.b(r32Var11, 0.0f);
                    this.d.getViewTreeObserver().addOnPreDrawListener(new yh1(this, r32Var, us0Var, (byte) 1));
                } else {
                    r32Var11.D(1.0f);
                    this.L1.D(1.0f);
                    this.K1.u();
                    this.L1.u();
                    this.d.invalidate();
                    r32 r32Var12 = this.K1;
                    j32Var.getClass();
                    j32Var.b(r32Var12, 1.0f);
                    us0Var.run();
                }
            }
            a aVar = this.j2;
            if (aVar != null) {
                boolean z5 = r32Var instanceof x42;
                if (z5) {
                    x42Var = (x42) r32Var;
                } else {
                    x42Var = null;
                }
                if (x42Var != null && x42Var.l0) {
                    int customActionBarColorKey = x42Var.getCustomActionBarColorKey();
                    f6c f6cVar = this.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = j6c.u0(customActionBarColorKey, f6cVar);
                    } else {
                        customActionBarBackground = x42Var.getCustomActionBarBackground();
                    }
                    boolean z6 = x42Var.o0;
                    this.e1 = z6;
                    this.p3 = customActionBarBackground;
                    this.o3 = true;
                    ox0 ox0Var = new ox0();
                    if (z6) {
                        i2 = customActionBarBackground;
                    } else {
                        i2 = 0;
                    }
                    ox0Var.c(ox0Var.a, i2, f6cVar);
                    if (z6) {
                        i3 = customActionBarBackground;
                    } else {
                        i3 = 0;
                    }
                    ox0Var.c(ox0Var.b, i3, f6cVar);
                    aVar.updateColors();
                    ox0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (z2bVar != null) {
                        int a = ox0Var.a(j6c.A6);
                        z2bVar.setTitleColor(a);
                        i = 0;
                        z2bVar.b0(a, false);
                        z2bVar.a0(ox0Var.a(j6c.o8), false);
                        z2bVar.f0();
                    } else {
                        i = 0;
                    }
                    M(customActionBarBackground);
                } else {
                    i = 0;
                    if (this.o3) {
                        this.o3 = false;
                        this.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        v1();
                        B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = cm.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = cm.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final View[] f0() {
        x22 x22Var;
        x22 x22Var2;
        x22 x22Var3;
        ko koVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr == null && (x22Var = this.P1) != null && (x22Var2 = this.T1) != null && (x22Var3 = this.E2) != null && (koVar = this.L2) != null && (radialProgressView = this.J2) != null) {
            View[] viewArr2 = {x22Var, x22Var2, x22Var3, koVar, radialProgressView};
            this.s3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void f1(boolean z, Boolean bool) {
        d42 d42Var;
        if (this.v1 == null) {
            d42Var = this;
            y92 y92Var = new y92(d42Var, getContext(), false, this.a, bool);
            d42Var.v1 = y92Var;
            d42Var.I1[1] = y92Var;
            y92Var.setDelegate(new g22(d42Var, (byte) 18));
        } else {
            d42Var = this;
        }
        d42Var.e1(d42Var.v1, 9L, z);
    }

    @Override
    public final boolean g(Rect rect) {
        View view;
        e eVar = this.n1;
        if (eVar != null) {
            view = eVar.getFragmentView();
        } else {
            view = null;
        }
        if (view == null || !view.isAttachedToWindow() || view.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.P3;
        view.getLocationOnScreen(iArr);
        View view2 = this.b;
        if (view2.getWidth() <= 0) {
            view2 = view.getRootView();
        }
        int[] iArr2 = this.Q3;
        view2.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, view.getWidth() + i, view2.getHeight());
        return true;
    }

    public final TLRPC.Chat g0() {
        e eVar = this.n1;
        if (eVar instanceof zw1) {
            return ((zw1) eVar).e;
        }
        return ep7.s1(this.Q2).M0(Long.valueOf(-this.d1));
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        z32 z32Var = this.r3;
        int i3 = z32Var.c - i;
        if (i3 > 0) {
            r32 r32Var = this.K1;
            if (r32Var != null) {
                recyclerView = r32Var.getKeyboardList();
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
                z32Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<o7c> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            r32[] r32VarArr = this.I1;
            if (i < r32VarArr.length) {
                r32 r32Var = r32VarArr[i];
                if (r32Var != null && (themeDescriptions = r32Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new o7c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c5));
                return arrayList;
            }
        }
    }

    public final float h0() {
        x22 x22Var = this.P1;
        float alpha = 1.0f - x22Var.getAlpha();
        return x22Var.getMeasuredHeight() - (alpha * (x22Var.getMeasuredHeight() - cm.M(84.0f)));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.y3 = false;
        r32 r32Var = this.x3;
        if (r32Var != null) {
            this.x3 = null;
            r32Var.G();
        }
        r32 r32Var2 = this.K1;
        if (r32Var2 == null) {
            return;
        }
        this.x3 = r32Var2;
        z32 z32Var = this.r3;
        int i2 = z32Var.a;
        int i3 = this.e0;
        if (i3 < 0) {
            i3 = this.W.g;
        }
        this.z3 = Math.max(i2, Math.max(0, i3 - this.W.e));
        this.A3 = z32Var.a;
        this.B3 = z;
        if ((this.K1 instanceof x42) && !this.K2) {
            if (z) {
                i = 8;
            }
            this.E2.setVisibility(i);
        }
        this.x3.H(z);
    }

    public final yz3 i0() {
        r32 r32Var;
        if (this.k1 && ((r32Var = this.K1) == this.s1 || r32Var == this.z1)) {
            return this.b2;
        }
        return this.Q1;
    }

    public final void i1() {
        r32 r32Var;
        int i;
        int i2;
        if (this.Q1 != null && this.b2 != null && (r32Var = this.K1) != null) {
            boolean z = true;
            if (r32Var.getOwnEmojiPanelView() != null) {
                if (this.K1.q()) {
                    i2 = this.K1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                yz3 i0 = i0();
                if (i0.e) {
                    i = i0.getEmojiPadding();
                } else {
                    i = 0;
                }
                if (i0.Q) {
                    this.t3 = true;
                }
                i2 = i;
            }
            ez ezVar = this.K;
            if (i2 > 0) {
                this.t3 = false;
                if (ezVar.w != i2 || ezVar.s == 1 || this.u3) {
                    this.u3 = false;
                    ezVar.g(i2);
                    s0(q0());
                }
            } else if (ezVar.w != 0 && !this.u3) {
                this.u3 = true;
                if (!this.t3 || this.J) {
                    z = false;
                }
                ezVar.i(z);
            }
        }
    }

    public final long j0() {
        e eVar = this.n1;
        if (eVar instanceof zw1) {
            return ((zw1) eVar).a();
        }
        return this.d1;
    }

    public final int k0() {
        w22 w22Var;
        int N0 = N0() + cm.M(7.0f);
        if (this.k1 && (w22Var = this.a2) != null && w22Var.getVisibility() == 0 && w22Var.getAlpha() > 0.0f) {
            return cm.X1(w22Var.getAlpha(), N0, w22Var.getMeasuredHeight() + cm.M(11.0f) + cm.M(1.0f) + l0());
        }
        return N0;
    }

    public final void k1(boolean z, boolean z2) {
        r32 r32Var;
        float f;
        int i;
        boolean z3;
        this.x0.a(z, z2);
        x62 x62Var = this.l2;
        if (z != x62Var.f) {
            x62Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            x22 x22Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                x22Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    if (this.k3) {
                        i = j6c.ch;
                    } else {
                        i = j6c.b5;
                    }
                    if (lq2.h(j6c.u0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    cm.o3(this, z3);
                } else {
                    cm.o3(this, eVar.isLightStatusBar());
                }
            }
            float f2 = 0.0f;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.s2 = animatorSet2;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                animatorSet2.setDuration(Math.abs(f - x62Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                qn qnVar = x62.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(x62Var, qnVar, f2));
                this.s2.playTogether(arrayList);
                this.s2.addListener(new a8((byte) 14, this, z));
                this.s2.setInterpolator(i83.g);
                this.s2.setDuration(220L);
                this.s2.start();
                return;
            }
            if (z && this.e2 && ((r32Var = this.K1) == null || r32Var.X())) {
                x22Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            x62Var.b(f2);
        }
    }

    public final int l0() {
        return (cm.M(6.0f) + (cm.M(23.0f) + ((N0() / 2) - cm.M(1.0f)))) - cm.M(11.0f);
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        a32 a32Var = this.Q1;
        a32Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            r32 r32Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((r32Var == chatAttachAlertPhotoLayout || r32Var == this.z1) && this.k1) {
                w22 w22Var = this.a2;
                alpha = (w22Var.getAlpha() * w22Var.getMeasuredHeight()) + (w22Var.getY() - this.J4.getTop());
            } else {
                alpha = (-a32Var.getHeight()) - this.r3.a;
            }
            if (Math.abs(this.J4.getTranslationY() - alpha) > 0.5f) {
                this.J4.setTranslationY(alpha);
                this.J4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                }
            }
        }
        Q();
    }

    public final i3b m0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            i3b i3bVar = new i3b(getContext());
            this.n2 = i3bVar;
            this.d.addView(i3bVar, zdf.c(-1.0f, -1));
        }
        return this.n2;
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d42.m1(int):void");
    }

    public final int n0(r32 r32Var) {
        int p0 = (p0() + r32Var.getButtonsHideOffset()) - cm.M(13.0f);
        if (r32Var == this.s1) {
            return Math.min(p0, k0());
        }
        return p0;
    }

    public final void n1(float f) {
        yz3 yz3Var;
        i84 i84Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                yz3Var = this.Q1;
            } else {
                yz3Var = this.b2;
            }
            if (yz3Var != null) {
                i84Var = yz3Var.getEmojiView();
            } else {
                i84Var = null;
            }
            if (i84Var != null && i84Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.W.e) {
                    max = height - i84Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - i84Var.getTop());
                }
                if (i84Var.getTranslationY() != max) {
                    i84Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0() {
        boolean o;
        int i;
        boolean z = this.k3;
        f6c f6cVar = this.a;
        if (z) {
            return j6c.u0(j6c.ch, f6cVar);
        }
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            vi6 vi6Var = (vi6) it.next();
            long longValue = ((Long) vi6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += vi6Var.c();
            }
        }
        float a = dff.a(f, 0.0f, 1.0f);
        int u0 = j6c.u0(j6c.b5, f6cVar);
        if (o) {
            i = j6c.U6;
        } else {
            i = j6c.c5;
        }
        return lq2.f(a, u0, j6c.u0(i, f6cVar));
    }

    public final void o1() {
        h95 h95Var = this.g1;
        if (h95Var != null) {
            h95Var.updateColors();
            h95Var.invalidateSelf();
        }
        h95 h95Var2 = this.f1;
        if (h95Var2 != null) {
            h95Var2.updateColors();
            h95Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i < arrayList.size()) {
                ((h95) arrayList.get(i)).updateColors();
                ((h95) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        z2b z2bVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.m2 || (z2bVar = this.k2) == null || !z2bVar.Q()) {
            a aVar = this.j2;
            if (aVar.r0) {
                aVar.r(true);
            } else if (this.K1.s()) {
            } else {
                if (i0() != null && i0().e) {
                    i0().m(true);
                } else {
                    super.onBackPressed();
                }
            }
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            cm.o3(this, eVar.isLightStatusBar());
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.K1.P(i)) {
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
            ((LaunchActivity) context).D0.add(this.W0);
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
            ((LaunchActivity) context).D0.remove(this.W0);
        }
    }

    public final int p0() {
        int i;
        w22 w22Var = this.a2;
        if (w22Var != null) {
            i = (int) (w22Var.getAlpha() * w22Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void p1(r32 r32Var) {
        boolean z;
        z2b z2bVar;
        if (r32Var != null && !r32Var.a0()) {
            z = false;
        } else {
            z = true;
        }
        x62 x62Var = this.l2;
        if (x62Var != null && x62Var.h != z) {
            x62Var.h = z;
            x62Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (z2bVar = this.k2) != null) {
                z2bVar.v(false);
            }
            this.j2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d42.q():void");
    }

    public final int q0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return Math.max(i, this.K.w);
    }

    public final void q1(r32 r32Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        r32 r32Var2;
        if (r32Var != null && (currentItemTop = r32Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (r32Var == this.K1) {
                this.b4 = currentItemTop;
                RecyclerView recyclerView2 = this.H3;
                if (recyclerView2 != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView2.getScrollState() == 0))) {
                    this.H3 = null;
                    this.G3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r32Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int h = fr1.h(11.0f, i2, currentItemTop);
            r32 r32Var3 = this.K1;
            if (r32Var3 == r32Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((r32Var3 instanceof y82) || (this.L1 instanceof y82)) {
                Object obj = this.C2;
                if ((obj instanceof j7b) && ((j7b) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.i3.b;
            if (iArr[c] != h || z) {
                iArr[c] = h;
                this.d.invalidate();
            }
            if (i != 0 && r32Var == (r32Var2 = this.K1)) {
                if (r32Var2 != null) {
                    recyclerView = r32Var2.getKeyboardList();
                }
                if (recyclerView != null && recyclerView.getScrollState() != 0 && !k() && this.r3.c > q0()) {
                    g1(q0());
                }
            }
        }
    }

    public final float r0(nz nzVar) {
        int N0 = N0();
        float M = N0 - ((N0 - cm.M(46.0f)) / 2.0f);
        return Math.max(M, (nzVar.u - this.a2.getTop()) + cm.U1(cm.X1(this.j4, cm.M(13.0f), l0()) + cm.M(9.0f), M - cm.M(1.0f), this.j4));
    }

    public final void r1(boolean z) {
        tt7 tt7Var;
        if (this.s1 != null && (tt7Var = this.u2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.i0();
            tt7Var.e = z2;
            if (!z) {
                tt7Var.f.a(z2);
            }
            tt7Var.invalidateSelf();
            D(true);
        }
    }

    public final void s0(int i) {
        z32 z32Var = this.r3;
        if (i > z32Var.c) {
            z32Var.c = i;
            m32 m32Var = this.d;
            if (m32Var != null) {
                m32Var.requestLayout();
            }
        }
    }

    public final void s1(boolean z) {
        r32 r32Var = this.s1;
        if (z) {
            if (!this.Q0) {
                return;
            }
            if (this.z1 == null) {
                Context context = getContext();
                f6c f6cVar = this.C0;
                if (f6cVar == null) {
                    f6cVar = this.a;
                }
                ?? r32Var2 = new r32(this, f6cVar, context);
                r32Var2.S = 0.0f;
                r32Var2.T = 0.0f;
                r32Var2.U = 0.0f;
                r32Var2.V = 0.0f;
                r32Var2.W = 0.0f;
                r32Var2.a0 = 0.0f;
                r32Var2.b0 = null;
                r32Var2.c0 = false;
                r32Var2.e0 = 0.0f;
                r32Var2.i0 = false;
                r32Var2.k0 = Integer.MIN_VALUE;
                r32Var2.l0 = false;
                d42 d42Var = r32Var2.d;
                r32Var2.m0 = !d42Var.o();
                r32Var2.M = f6cVar;
                r32Var2.n = true;
                r32Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                r32Var2.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = j6c.d5;
                f6c f6cVar2 = r32Var2.c;
                m7c.X(textView, i, f6cVar2);
                textView.setText(on6.M0(2131753943, null));
                textView.setTypeface(cm.o());
                textView.setCompoundDrawablePadding(cm.M(4.0f));
                textView.setPadding(0, 0, cm.M(10.0f), 0);
                textView.setAlpha(0.0f);
                ev evVar = new ev(r32Var2, context, f6cVar2, (byte) 10);
                r32Var2.N = evVar;
                evVar.setAdapter(new ks(r32Var2, (byte) 3));
                ug6 ug6Var = new ug6(1, false);
                r32Var2.O = ug6Var;
                evVar.setLayoutManager(ug6Var);
                evVar.setClipChildren(false);
                evVar.setClipToPadding(false);
                evVar.setOverScrollMode(2);
                evVar.setVerticalScrollBarEnabled(false);
                x82 x82Var = new x82(r32Var2, context);
                r32Var2.P = x82Var;
                x82Var.setClipToPadding(true);
                x82Var.setClipChildren(true);
                r32Var2.addView(evVar, zdf.c(-1.0f, -1));
                r32Var2.setBlur3Capture(evVar);
                r32Var2.h0 = d42Var.s1;
                x82Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = r32Var2.h0;
                x82Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                x82Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                x82Var.c();
                UndoView undoView = new UndoView(context, null, false, d42Var.C0);
                r32Var2.Q = undoView;
                undoView.setEnterOffsetMargin(cm.M(32.0f));
                r32Var2.addView(undoView, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                r32Var2.f0 = context.getResources().getDrawable(2131232579);
                this.z1 = r32Var2;
                r32Var2.bringToFront();
            }
            r32 r32Var3 = this.K1;
            y82 y82Var = this.z1;
            if (r32Var3 != y82Var) {
                r32Var = y82Var;
            }
            d1(r32Var);
            return;
        }
        d1(r32Var);
    }

    @Override
    public final void show() {
        super.show();
        this.P2 = false;
        D(true);
        F();
        if (this.o3) {
            this.o3 = false;
            this.e1 = false;
            a aVar = this.j2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0() {
        View view;
        yz3 i0;
        this.O3 = true;
        I();
        m32 m32Var = this.d;
        if (m32Var != null) {
            view = m32Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.J) {
            j(view);
        }
        r32 r32Var = this.K1;
        if ((r32Var == null || !r32Var.m()) && (i0 = i0()) != null && i0.e) {
            i0.m(true);
        }
    }

    public final void t1() {
        boolean z;
        r32 r32Var = this.K1;
        if (r32Var != null && this.l2 != null && this.b4 != Integer.MAX_VALUE && !this.i3.m) {
            r32 r32Var2 = this.L1;
            if (r32Var2 == null || (!(r32Var instanceof y82) && !(r32Var2 instanceof y82))) {
                this.c4 = p0();
                if (this.H3 == null) {
                    if (le9.g(13.0f, p0(), this.b4) > this.K1.getButtonsHideOffset()) {
                        z = false;
                        this.V0 = z;
                        k1(z, true);
                    }
                }
                z = true;
                this.V0 = z;
                k1(z, true);
            }
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d42.u0():void");
    }

    public final void u1() {
        w22 w22Var = this.a2;
        if (w22Var == null) {
            return;
        }
        w22Var.setTranslationY(r0(this.i3));
        if (this.k1) {
            l1();
        }
        Q();
    }

    public final boolean v0() {
        if (this.k1) {
            r32 r32Var = this.K1;
            if (r32Var == this.s1 || r32Var == this.z1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v1() {
        int i;
        int i2;
        z2b z2bVar = this.k2;
        if (z2bVar == null) {
            return;
        }
        boolean z = this.k3;
        if (z) {
            i = j6c.Qg;
        } else {
            i = j6c.d5;
        }
        f6c f6cVar = this.a;
        int u0 = j6c.u0(i, f6cVar);
        z2bVar.setTitleColor(u0);
        z2bVar.b0(u0, false);
        if (z) {
            i2 = j6c.Rg;
        } else {
            i2 = j6c.C5;
        }
        z2bVar.a0(j6c.u0(i2, f6cVar), false);
        z2bVar.updateColors();
    }

    public final boolean w0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        if (i > cm.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void w1() {
        u1();
        this.B2.invalidate();
        this.a2.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.l0();
        }
        l1();
        Q();
    }

    public final boolean x0(View view) {
        r32 r32Var = this.K1;
        if (q0() > this.W.e && this.L1 == null && H(r32Var) && r32Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    @Override
    public final void z0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            D(true);
        }
    }

    public d42(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
