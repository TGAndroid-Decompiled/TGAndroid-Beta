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
public class t42 extends m00 implements a38, yz0, ag4 {
    public final bp0 A0;
    public r52 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final is9 B0;
    public ta2 B1;
    public final c42 B2;
    public boolean B3;
    public File B4;
    public px1 C0;
    public a72 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final ip D0;
    public a72 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final ip E0;
    public ib2 E1;
    public final n32 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public m72 F1;
    public final o32 F2;
    public int F3;
    public o1 F4;
    public final ud G0;
    public boolean G1;
    public final xh6 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final m42 H2;
    public RecyclerView H3;
    public df H4;
    public final ud I0;
    public final h42[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public je1 J4;
    public boolean K0;
    public h42 K1;
    public boolean K2;
    public int K3;
    public final t95 K4;
    public boolean L0;
    public h42 L1;
    public final ip L2;
    public int L3;
    public final wa5 L4;
    public int M0;
    public final eo0 M1;
    public float M2;
    public RecyclerView M3;
    public final bb5 M4;
    public d N0;
    public final eo0 N1;
    public int N2;
    public final x N3;
    public final go0 N4;
    public int O0;
    public final p32 O1;
    public vh7 O2;
    public boolean O3;
    public final sd0 O4;
    public int P0;
    public final n32 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final q32 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final pn1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final n32 T1;
    public boolean T2;
    public final z32 T3;
    public c06 U0;
    public final v32 U1;
    public boolean U2;
    public z8b U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final vf8 W0;
    public final RectF W1;
    public boolean W2;
    public dr1 W3;
    public jb2 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public e06 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final m32 a2;
    public boolean a3;
    public boolean a4;
    public p62 b1;
    public final t32 b2;
    public boolean b3;
    public int b4;
    public a52 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public pi0 d2;
    public float d3;
    public final gc d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final a00 e4;
    public final ka5 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final ka5 g1;
    public boolean g2;
    public n42 g3;
    public final Paint g4;
    public final l32 h1;
    public final float h2;
    public ba2 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final n00 i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final n4b k2;
    public final boolean k3;
    public final bp0 k4;
    public float l1;
    public final n72 l2;
    public boolean l3;
    public boolean l4;
    public final z32 m1;
    public boolean m2;
    public final ArrayList m3;
    public h42 m4;
    public final e n1;
    public w4b n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final u4b o2;
    public boolean o3;
    public Runnable o4;
    public m02 p1;
    public final u4b p2;
    public int p3;
    public byte p4;
    public d01 q1;
    public final u4b q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final u4b r2;
    public final p42 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public g62 t1;
    public final t7 t2;
    public boolean t3;
    public boolean t4;
    public d52 u1;
    public final bv7 u2;
    public boolean u3;
    public float u4;
    public final bp0 v0;
    public oa2 v1;
    public final t7 v2;
    public boolean v3;
    public boolean v4;
    public final bp0 w0;
    public oa2 w1;
    public ns5 w2;
    public final pt0 w3;
    public boolean w4;
    public final bp0 x0;
    public a82 x1;
    public final t7 x2;
    public h42 x3;
    public boolean x4;
    public final bp0 y0;
    public z62 y1;
    public final vz0 y2;
    public boolean y3;
    public y72 y4;
    public final bp0 z0;
    public o92 z1;
    public final t7 z2;
    public int z3;
    public boolean z4;

    public t42(Context context, e eVar, boolean z, boolean z2, boolean z3, final krd krdVar) {
        super(context, krdVar);
        go0 go0Var;
        go0 go0Var2;
        s95 s95Var;
        fb5 fb5Var;
        fb5 fb5Var2;
        t95 t95Var;
        boolean z4;
        int i;
        hs hsVar;
        int M;
        d93 d93Var = d93.h;
        this.v0 = new bp0(0, this, d93Var, 380L, false);
        this.w0 = new bp0(1, this, d93Var, 380L, false);
        this.x0 = new bp0(2, this, d93Var, 380L, false);
        this.y0 = new bp0(3, this, d93Var, 380L, false);
        this.z0 = new bp0(4, this, d93Var, 380L, true);
        this.A0 = new bp0(5, this, d93Var, 320L, false);
        is9 is9Var = new is9(new w22(this, (byte) 1), d93Var, 380L);
        this.B0 = is9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new z32(this, (byte) 0);
        this.r1 = false;
        h42[] h42VarArr = new h42[14];
        this.I1 = h42VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        g4a g4aVar = new g4a(this, (byte) 21);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = mfe.w0;
        this.Q2 = i2;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.V2 = true;
        this.W2 = true;
        this.X2 = true;
        this.Z2 = -1;
        this.a3 = true;
        this.f3 = an.M(85.0f);
        this.i3 = new n00();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new Object();
        this.w3 = new pt0(this, (byte) 4);
        this.C3 = 1.0f;
        mgf mgfVar = new mgf(this, (byte) 18);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new pn1(this, (byte) 3);
        this.T3 = new z32(this, (byte) 1);
        this.b4 = Integer.MAX_VALUE;
        this.c4 = Integer.MIN_VALUE;
        this.d4 = new gc(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new bp0(6, this, d93.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        bb5 bb5Var = new bb5();
        this.M4 = bb5Var;
        bb5Var.a(ord.u0(ord.X5, this.a));
        this.e.G.add(new ca5(bb5Var, new w22(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && pxa.f()) {
            t95 t95Var2 = new t95();
            this.K4 = t95Var2;
            fb5 fb5Var3 = new fb5(bb5Var);
            fb5Var3.f = bb5Var;
            fb5Var3.h = t95Var2.d(2);
            fb5Var = new fb5(null);
            fb5Var.f = bb5Var;
            fb5Var.h = t95Var2.d(3);
            s95 d = t95Var2.d(1);
            this.L4 = d;
            go0Var = new go0(fb5Var3, fb5Var, bb5Var);
            this.N4 = go0Var;
            go0Var.k = true;
            if (il6.e(262144)) {
                M = an.M(8.0f);
            } else {
                M = an.M(48.0f);
            }
            go0Var.d = M;
            go0Var.e = M;
            go0Var2 = new go0(fb5Var, fb5Var, bb5Var);
            t95Var = t95Var2;
            go0Var2.k = true;
            int M2 = an.M(48.0f);
            go0Var2.d = M2;
            go0Var2.e = M2;
            s95Var = d;
            fb5Var2 = fb5Var3;
        } else {
            this.K4 = null;
            db5 db5Var = db5.a;
            this.L4 = db5Var;
            go0Var = new go0(bb5Var, bb5Var, bb5Var);
            this.N4 = go0Var;
            go0Var2 = new go0(bb5Var, bb5Var, bb5Var);
            s95Var = db5Var;
            fb5Var = null;
            fb5Var2 = null;
            t95Var = null;
        }
        this.O4 = new sd0(this, (byte) 4);
        this.e4 = new a00(this.s, this.r);
        this.i4 = ord.u0(ord.b5, this.a);
        this.k3 = z;
        if ((eVar instanceof rx1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.o1 = z4;
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        e38.f(i2).b(this, e38.V0);
        e38.f(i2).b(this, e38.f5);
        e38.f(i2).b(this, e38.o5);
        e38.f(i2).b(this, e38.H1);
        arrayList.add(rect);
        c42 c42Var = new c42(this, context);
        this.B2 = c42Var;
        c42Var.setDelegate(new d42(this));
        this.d = c42Var;
        c42Var.addOnAttachStateChangeListener(new ke(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        c42 c42Var2 = this.d;
        int i3 = this.w;
        c42Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, krdVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(an.M(46.0f));
        aVar.setBackButtonDrawable(new yf0(false));
        int i4 = ord.d5;
        qsd.l(aVar, 1, i4, krdVar);
        fb5 fb5Var4 = fb5Var;
        int i5 = ord.C5;
        qsd.l(aVar, 3, i5, krdVar);
        qsd.l(aVar, 5, i4, krdVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new e42(this, (byte) 0));
        n4b n4bVar = new n4b(context, krdVar);
        this.k2 = n4bVar;
        go0 go0Var3 = go0Var;
        n4bVar.setBackButtonDrawable(new yf0(false));
        n4bVar.setTitleGlass(true);
        n4bVar.setAlpha(0.0f);
        n4bVar.setVisibility(4);
        n4bVar.setMenuOverlayProvider(new pi0(this, (byte) 1));
        this.l2 = new n72(aVar, n4bVar, g4aVar);
        n4bVar.setActionBarMenuOnItemClick(new e42(this, (byte) 1));
        u4b a = n4bVar.E().a(-100, 2131231253);
        this.o2 = a;
        a.setContentDescription(qo6.M0(2131754834, null));
        a.Y(false, false);
        t4b menu = n4bVar.getMenu();
        bv7 bv7Var = new bv7();
        this.u2 = bv7Var;
        menu.getClass();
        u4b b = menu.b(-101, 0, null, bv7Var, an.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(qo6.M0(2131754834, null));
        b.Y(false, false);
        u4b a2 = n4bVar.getMenu().a(-102, 2131232517);
        this.q2 = a2;
        a2.setContentDescription(qo6.M0(2131745398, null));
        a2.Y(false, false);
        u4b a3 = n4bVar.getMenu().a(-103, 2131231253);
        this.r2 = a3;
        a3.setContentDescription(qo6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        fb5 fb5Var5 = fb5Var2;
        db5 db5Var2 = s95Var;
        go0 go0Var4 = go0Var2;
        t7 t7Var = new t7(context, null, 0, ord.u0(i4, this.a), false, krdVar);
        this.t2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231253);
        t7Var.setContentDescription(qo6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new w22(this, (byte) 11));
        t7Var.setAdditionalYOffset(an.M(72.0f));
        t7Var.setTranslationX(an.M(1.0f));
        e4a d0 = ord.d0(ord.u0(i5, this.a), 6, -1);
        msd M3 = qsd.M(i5);
        t7Var.setBackground(d0);
        qsd.j(t7Var, d0, null, M3, krdVar);
        t7 t7Var2 = new t7(context, null, 0, ord.u0(i4, this.a), false, krdVar);
        this.v2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new bv7());
        t7Var2.setContentDescription(qo6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(an.M(72.0f));
        t7Var2.setTranslationX(-an.M(3.0f));
        e4a d02 = ord.d0(ord.u0(i5, this.a), 6, -1);
        msd M4 = qsd.M(i5);
        t7Var2.setBackground(d02);
        qsd.j(t7Var2, d02, null, M4, krdVar);
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final t42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                n52 n52Var;
                int i6;
                byte b2 = r2;
                t42 t42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = t42Var.k1;
                        if (!z5) {
                            t42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = t42Var.k1;
                        if (z6) {
                            t42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        t42Var.H0();
                        return;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i7);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            if (!j0) {
                                i6 = 2131748471;
                            } else {
                                i6 = 2131748472;
                            }
                            ns5Var2.v(an.X2(qo6.M0(i6, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            t7 t7Var3 = new t7(context, null, 0, ord.u0(i4, this.a), false, krdVar);
            this.x2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(2131232517);
            t7Var3.setContentDescription(qo6.M0(2131745398, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-an.M(42.0f));
            e4a d03 = ord.d0(ord.u0(i5, this.a), 6, -1);
            msd M5 = qsd.M(i5);
            t7Var3.setBackground(d03);
            qsd.j(t7Var3, d03, null, M5, krdVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        }
        t7 t7Var4 = new t7(context, null, 0, ord.u0(i4, this.a), false, krdVar);
        this.z2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(2131231253);
        t7Var4.setContentDescription(qo6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        e4a d04 = ord.d0(ord.u0(i5, this.a), 3, -1);
        msd M6 = qsd.M(i5);
        t7Var4.setBackground(d04);
        qsd.j(t7Var4, d04, null, M6, krdVar);
        t7Var4.e(1, 2131232059, qo6.M0(2131744330, null)).setOnClickListener(new View.OnClickListener(this) {
            public final t42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                rx1 rx1Var;
                byte b2 = r3;
                krd krdVar2 = krdVar;
                final t42 t42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        t42Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = t42Var.n1;
                        s0.U1(null, eVar2, krdVar2);
                        PhotoViewer.s0().V1(t42Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i6 = t42Var.Z2;
                        boolean z7 = t42Var.a3;
                        s02.h = i6;
                        s02.n = z7;
                        if (!t42Var.g3.I()) {
                            an.x1(eVar2.getFragmentView().findFocus());
                            t42Var.j(t42Var.b.findFocus());
                        }
                        File w = urb.w(t42Var.Q2, "webp");
                        Point point = an.q;
                        int i7 = point.x;
                        int i8 = point.y;
                        if (i7 > 1080 || i8 > 1080) {
                            float min = Math.min(i7, i8) / 1080.0f;
                            i7 = (int) (i7 * min);
                            i8 = (int) (i8 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            mk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        t17 t17Var = new t17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(t17Var);
                        PhotoViewer s03 = PhotoViewer.s0();
                        k32 k32Var = new k32(t42Var, t17Var);
                        if (eVar2 instanceof rx1) {
                            rx1Var = (rx1) eVar2;
                        } else {
                            rx1Var = null;
                        }
                        s03.p1(arrayList2, 0, 11, false, k32Var, rx1Var);
                        if (t42Var.K0) {
                            PhotoViewer.s0().V(null, null, true, t42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        q32 q32Var = t42Var.Q1;
                        if (q32Var != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(t42Var.getContext(), krdVar2);
                            a1Var.l1(q32Var.getText());
                            a1Var.d2 = new qhe() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            t32 t32Var = t42Var2.b2;
                                            t32Var.setText(charSequence);
                                            t32Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            q32 q32Var2 = t42Var2.Q1;
                                            q32Var2.setText(charSequence);
                                            q32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = t42Var.d1;
                            if (t42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new c32(t42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        t32 t32Var = t42Var.b2;
                        if (t32Var != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(t42Var.getContext(), krdVar2);
                            a1Var2.l1(t32Var.getText());
                            a1Var2.d2 = new qhe() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            t32 t32Var2 = t42Var2.b2;
                                            t32Var2.setText(charSequence);
                                            t32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            q32 q32Var2 = t42Var2.Q1;
                                            q32Var2.setText(charSequence);
                                            q32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = t42Var.d1;
                            if (t42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new c32(t42Var, (byte) 0));
                            a1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        t7Var4.setMenuYOffset(an.M(-12.0f));
        t7Var4.setAdditionalXOffset(an.M(12.0f));
        vz0 vz0Var = new vz0((byte) 2, context, this);
        this.y2 = vz0Var;
        vz0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, krdVar);
        this.s1 = chatAttachAlertPhotoLayout;
        h42VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, tzg.c(-1.0f, -1));
        l32 l32Var = new l32(this, context, (byte) 0);
        this.h1 = l32Var;
        this.d.addView(l32Var, tzg.g());
        m32 m32Var = new m32(context);
        this.a2 = m32Var;
        this.d.addView(m32Var, tzg.e(-1, -2, 55));
        this.d.addView(aVar, tzg.c(-2.0f, -1));
        this.d.addView(n4bVar, tzg.c(-2.0f, -1));
        n32 n32Var = new n32(this, context, (byte) 0);
        this.E2 = n32Var;
        o32 o32Var = new o32(this, context);
        this.F2 = o32Var;
        o32Var.setClipChildren(true);
        o32Var.setClipToPadding(false);
        m42 m42Var = new m42(this, context);
        this.H2 = m42Var;
        o32Var.setAdapter(m42Var);
        xh6 xh6Var = new xh6(0, false);
        this.G2 = xh6Var;
        o32Var.setLayoutManager(xh6Var);
        o32Var.setVerticalScrollBarEnabled(false);
        o32Var.setHorizontalScrollBarEnabled(false);
        o32Var.setItemAnimator(null);
        o32Var.setLayoutAnimation(null);
        qsd.l(o32Var, 21, ord.u5, krdVar);
        o32Var.C2 = true;
        o32Var.setOverScrollMode(2);
        ea5 ea5Var = this.e;
        go0Var3.j = ea5Var;
        go0Var4.j = ea5Var;
        ka5 a4 = wi0.a(ea5Var, db5Var2, bb5Var, l32Var);
        this.f1 = a4;
        ka5 c = wi0.c(this.e, db5Var2, bb5Var, l32Var, an.M(72.0f), an.M(96.0f), an.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        eo0 c2 = go0Var3.c(n32Var, r1g.g(krdVar), false);
        c2.s(an.M(28.0f));
        c2.r(an.M(7.0f));
        n32Var.setBackground(c2);
        o32Var.setPadding(an.M(11.0f), an.M(11.0f), an.M(11.0f), an.M(11.0f));
        o32Var.setClipToOutline(true);
        sk skVar = joe.a;
        o32Var.setOutlineProvider(new hoe(an.M(11.0f), an.M(28.0f)));
        o32Var.setImportantForAccessibility(1);
        n32Var.addView(o32Var, tzg.g());
        this.d.addView(n32Var, tzg.e(-1, 70, 81));
        o32Var.setOnItemClickListener(new k0(this, krdVar, (byte) 8));
        o32Var.setOnItemLongClickListener(new w22(this, (byte) 2));
        ip ipVar = new ip(context, true, false, true);
        this.L2 = ipVar;
        ipVar.setVisibility(8);
        ipVar.setAlpha(0.0f);
        ipVar.setGravity(17);
        ipVar.setTypeface(an.o());
        int M7 = an.M(16.0f);
        ipVar.setPadding(M7, 0, M7, 0);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setOnClickListener(new View.OnClickListener(this) {
            public final t42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                n52 n52Var;
                int i6;
                byte b2 = r2;
                t42 t42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = t42Var.k1;
                        if (!z5) {
                            t42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = t42Var.k1;
                        if (z6) {
                            t42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        t42Var.H0();
                        return;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i7);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            if (!j0) {
                                i6 = 2131748471;
                            } else {
                                i6 = 2131748472;
                            }
                            ns5Var2.v(an.X2(qo6.M0(i6, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(ipVar, tzg.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(an.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, tzg.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = ord.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i6, krdVar, mode);
        imageView.setImageResource(2131231851);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final t42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                n52 n52Var;
                int i62;
                byte b2 = r2;
                t42 t42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = t42Var.k1;
                        if (!z5) {
                            t42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = t42Var.k1;
                        if (z6) {
                            t42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        t42Var.H0();
                        return;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i7);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            if (!j0) {
                                i62 = 2131748471;
                            } else {
                                i62 = 2131748472;
                            }
                            ns5Var2.v(an.X2(qo6.M0(i62, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        n32 n32Var2 = new n32(this, context, (byte) 1);
        this.P1 = n32Var2;
        p32 p32Var = new p32(this, context);
        this.O1 = p32Var;
        n32Var2.addView(p32Var, tzg.e(-1, -1, 119));
        eo0 c3 = go0Var4.c(c42Var, r1g.o(krdVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(an.M(29.0f), an.M(29.0f), 0.0f, 0.0f);
        c3.v(an.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        eo0 c4 = go0Var3.c(p32Var, r1g.o(krdVar), false);
        this.N1 = c4;
        c4.s(an.M(22.0f));
        c4.r(an.M(7.0f));
        p32Var.setPadding(an.M(7.0f), an.M(5.0f), an.M(7.0f), an.M(5.0f));
        n32Var2.setWillNotDraw(false);
        n32Var2.setVisibility(4);
        n32Var2.setAlpha(0.0f);
        this.d.addView(n32Var2, tzg.e(-1, -2, 83));
        n32Var2.setOnTouchListener(new s8((byte) 28));
        ip ipVar2 = new ip(context, false, false, false);
        this.D0 = ipVar2;
        ipVar2.setAllowCancel(true);
        ipVar2.setScaleProperty(0.6f);
        ipVar2.setVisibility(8);
        ipVar2.setTextSize(an.M(15.0f));
        int i7 = ord.s6;
        qsd.U(ipVar2, i7, krdVar);
        ipVar2.setTypeface(an.o());
        ipVar2.setGravity(17);
        p32Var.addView(ipVar2, tzg.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        ud udVar = new ud(context);
        this.G0 = udVar;
        imageView2.setImageDrawable(udVar);
        imageView2.setScaleType(scaleType);
        int i8 = ord.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView2, i8, krdVar, mode2);
        int i9 = ord.c6;
        e4a d05 = ord.d0(ord.u0(i9, this.a), 1, an.M(16.0f));
        msd M8 = qsd.M(i9);
        imageView2.setBackground(d05);
        qsd.j(imageView2, d05, null, M8, krdVar);
        p32Var.addView(imageView2, tzg.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(qo6.M0(2131755003, null));
        m6h.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final t42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                rx1 rx1Var;
                byte b2 = r3;
                krd krdVar2 = krdVar;
                final t42 t42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        t42Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = t42Var.n1;
                        s0.U1(null, eVar2, krdVar2);
                        PhotoViewer.s0().V1(t42Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = t42Var.Z2;
                        boolean z7 = t42Var.a3;
                        s02.h = i62;
                        s02.n = z7;
                        if (!t42Var.g3.I()) {
                            an.x1(eVar2.getFragmentView().findFocus());
                            t42Var.j(t42Var.b.findFocus());
                        }
                        File w = urb.w(t42Var.Q2, "webp");
                        Point point = an.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            mk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        t17 t17Var = new t17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(t17Var);
                        PhotoViewer s03 = PhotoViewer.s0();
                        k32 k32Var = new k32(t42Var, t17Var);
                        if (eVar2 instanceof rx1) {
                            rx1Var = (rx1) eVar2;
                        } else {
                            rx1Var = null;
                        }
                        s03.p1(arrayList2, 0, 11, false, k32Var, rx1Var);
                        if (t42Var.K0) {
                            PhotoViewer.s0().V(null, null, true, t42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        q32 q32Var = t42Var.Q1;
                        if (q32Var != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(t42Var.getContext(), krdVar2);
                            a1Var.l1(q32Var.getText());
                            a1Var.d2 = new qhe() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            t32 t32Var2 = t42Var2.b2;
                                            t32Var2.setText(charSequence);
                                            t32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            q32 q32Var2 = t42Var2.Q1;
                                            q32Var2.setText(charSequence);
                                            q32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = t42Var.d1;
                            if (t42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new c32(t42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        t32 t32Var = t42Var.b2;
                        if (t32Var != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(t42Var.getContext(), krdVar2);
                            a1Var2.l1(t32Var.getText());
                            a1Var2.d2 = new qhe() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            t32 t32Var2 = t42Var2.b2;
                                            t32Var2.setText(charSequence);
                                            t32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            q32 q32Var2 = t42Var2.Q1;
                                            q32Var2.setText(charSequence);
                                            q32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = t42Var.d1;
                            if (t42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new c32(t42Var, (byte) 0));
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
        this.O0 = kq7.w1(mfe.w0).J0();
        q32 q32Var = new q32(this, context, c42Var, krdVar);
        this.Q1 = q32Var;
        q32Var.N = true;
        q32Var.setKeyboardHost(mgfVar);
        q32Var.setHint(qo6.M0(2131754447, "AddCaption"));
        q32Var.v();
        q32Var.getEditText().setLayoutParams(tzg.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        q32Var.getEditText().addTextChangedListener(new r32(this, (byte) 0));
        p32Var.addView(q32Var, tzg.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        p32Var.setClipChildren(false);
        n32Var2.setClipChildren(false);
        q32Var.setClipChildren(false);
        m32Var.setPadding(an.M(10.0f), an.M(2.0f), an.M(10.0f), an.M(10.0f));
        m32Var.setWillNotDraw(false);
        t32 t32Var = new t32(this, context, c42Var, krdVar);
        this.b2 = t32Var;
        t32Var.N = true;
        t32Var.setKeyboardHost(mgfVar);
        t32Var.getEditText().addTextChangedListener(new u32(this, eVar));
        t32Var.getEditText().setPadding(0, an.M(9.0f), 0, an.M(9.0f));
        t32Var.getEditText().setLayoutParams(tzg.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        t32Var.getEditText().setTextSize(1, 17.0f);
        t32Var.getEmojiButton().setLayoutParams(tzg.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        t32Var.setHint(qo6.M0(2131754447, "AddCaption"));
        m32Var.addView(t32Var, tzg.e(-1, -2, 119));
        m32Var.setAlpha(0.0f);
        m32Var.setVisibility(8);
        q32Var.addView(imageView, tzg.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        eo0 c5 = go0Var3.c(m32Var, r1g.o(krdVar), false);
        c5.s(an.M(22.0f));
        c5.r(an.M(7.0f));
        m32Var.setBackground(c5);
        m32Var.setPadding(an.M(11.0f), an.M(9.0f), an.M(11.0f), an.M(9.0f));
        ip ipVar3 = new ip(context, false, false, false);
        this.E0 = ipVar3;
        ipVar3.setScaleProperty(0.6f);
        ipVar3.setVisibility(8);
        ipVar3.setTextSize(an.M(15.0f));
        qsd.U(ipVar3, i7, krdVar);
        ipVar3.setTypeface(an.o());
        ipVar3.setGravity(17);
        ipVar3.setAllowCancel(true);
        m32Var.addView(ipVar3, tzg.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231852);
        qsd.s(imageView3, ord.Ie, krdVar, mode);
        t32Var.addView(imageView3, tzg.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final t42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                n52 n52Var;
                int i62;
                byte b2 = r2;
                t42 t42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = t42Var.k1;
                        if (!z5) {
                            t42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = t42Var.k1;
                        if (z6) {
                            t42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        t42Var.H0();
                        return;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.T.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i72);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            if (!j0) {
                                i62 = 2131748471;
                            } else {
                                i62 = 2131748472;
                            }
                            ns5Var2.v(an.X2(qo6.M0(i62, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        ud udVar2 = new ud(context);
        this.I0 = udVar2;
        imageView4.setImageDrawable(udVar2);
        imageView4.setScaleType(scaleType);
        qsd.s(imageView4, i8, krdVar, mode2);
        e4a d06 = ord.d0(ord.u0(i9, this.a), 1, an.M(16.0f));
        msd M9 = qsd.M(i9);
        imageView4.setBackground(d06);
        qsd.j(imageView4, d06, null, M9, krdVar);
        m32Var.addView(imageView4, tzg.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(qo6.M0(2131755003, null));
        m6h.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final t42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                rx1 rx1Var;
                byte b2 = r3;
                krd krdVar2 = krdVar;
                final t42 t42Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        t42Var.k2.x(true);
                        PhotoViewer s0 = PhotoViewer.s0();
                        e eVar2 = t42Var.n1;
                        s0.U1(null, eVar2, krdVar2);
                        PhotoViewer.s0().V1(t42Var);
                        PhotoViewer s02 = PhotoViewer.s0();
                        int i62 = t42Var.Z2;
                        boolean z7 = t42Var.a3;
                        s02.h = i62;
                        s02.n = z7;
                        if (!t42Var.g3.I()) {
                            an.x1(eVar2.getFragmentView().findFocus());
                            t42Var.j(t42Var.b.findFocus());
                        }
                        File w = urb.w(t42Var.Q2, "webp");
                        Point point = an.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            mk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        t17 t17Var = new t17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(t17Var);
                        PhotoViewer s03 = PhotoViewer.s0();
                        k32 k32Var = new k32(t42Var, t17Var);
                        if (eVar2 instanceof rx1) {
                            rx1Var = (rx1) eVar2;
                        } else {
                            rx1Var = null;
                        }
                        s03.p1(arrayList2, 0, 11, false, k32Var, rx1Var);
                        if (t42Var.K0) {
                            PhotoViewer.s0().V(null, null, true, t42Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        q32 q32Var2 = t42Var.Q1;
                        if (q32Var2 != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(t42Var.getContext(), krdVar2);
                            a1Var.l1(q32Var2.getText());
                            a1Var.d2 = new qhe() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            t32 t32Var2 = t42Var2.b2;
                                            t32Var2.setText(charSequence);
                                            t32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            q32 q32Var22 = t42Var2.Q1;
                                            q32Var22.setText(charSequence);
                                            q32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = t42Var.d1;
                            if (t42Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new c32(t42Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        t32 t32Var2 = t42Var.b2;
                        if (t32Var2 != null) {
                            kq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(t42Var.getContext(), krdVar2);
                            a1Var2.l1(t32Var2.getText());
                            a1Var2.d2 = new qhe() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    t42 t42Var2 = t42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            t32 t32Var22 = t42Var2.b2;
                                            t32Var22.setText(charSequence);
                                            t32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            q32 q32Var22 = t42Var2.Q1;
                                            q32Var22.setText(charSequence);
                                            q32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = t42Var.d1;
                            if (t42Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new c32(t42Var, (byte) 0));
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
        n32 n32Var3 = new n32(this, context, (byte) 2);
        this.T1 = n32Var3;
        n32Var3.setFocusable(true);
        n32Var3.setFocusableInTouchMode(true);
        n32Var3.setVisibility(4);
        n32Var3.setScaleX(0.2f);
        n32Var3.setScaleY(0.2f);
        n32Var3.setAlpha(0.0f);
        n32Var3.setClipChildren(false);
        n32Var3.setClipToPadding(false);
        this.d.addView(n32Var3, tzg.e(110, 50, 85));
        v32 v32Var = new v32(this, krdVar, context);
        this.U1 = v32Var;
        v32Var.setImportantForAccessibility(2);
        n32Var3.addView(v32Var, tzg.e(-1, -1, 119));
        v32Var.setTranslationX(this.w);
        int M10 = an.M(52.0f);
        int M11 = an.M(38.0f);
        v32Var.O = M10;
        v32Var.P = M11;
        v32Var.S = an.M(7.0f);
        v32Var.T = an.M(6.0f);
        v32Var.w0 = true;
        v32Var.setOnClickListener(new View.OnClickListener(this) {
            public final t42 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                n52 n52Var;
                int i62;
                byte b2 = r2;
                t42 t42Var = this.b;
                switch (b2) {
                    case 0:
                        long j = t42Var.i2;
                        if (j < 0 && (n52Var = (n52) t42Var.J1.get(-j)) != null) {
                            hy0 webViewContainer = n52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = t42Var.k1;
                        if (!z5) {
                            t42Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = t42Var.k1;
                        if (z6) {
                            t42Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        t42Var.H0();
                        return;
                    default:
                        if (t42Var.s1 != null) {
                            boolean j0 = ChatAttachAlertPhotoLayout.j0();
                            boolean z7 = !j0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof t17) {
                                        t17 t17Var = (t17) entry.getValue();
                                        if (t17Var.d()) {
                                            t17Var.O = Boolean.valueOf(j0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.T.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i72);
                                                if (childAt instanceof uo8) {
                                                    uo8 uo8Var = (uo8) childAt;
                                                    if (uo8Var.getPhotoEntry() == t17Var) {
                                                        uo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                pxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            t42Var.r1(true);
                            u4b u4bVar = t42Var.p2;
                            n4b n4bVar2 = t42Var.k2;
                            ns5 ns5Var = t42Var.w2;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            ns5 ns5Var2 = new ns5(t42Var.getContext(), 1);
                            t42Var.w2 = ns5Var2;
                            if (!j0) {
                                i62 = 2131748471;
                            } else {
                                i62 = 2131748472;
                            }
                            ns5Var2.v(an.X2(qo6.M0(i62, null)));
                            t42Var.w2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            t42Var.w2.q(1.0f, -((t42Var.d.getWidth() - ((u4bVar.getWidth() / 2.0f) + (u4bVar.getX() + (n4bVar2.getMenu().getTranslationX() + n4bVar2.getMenu().getX())))) - an.M(14.0f)));
                            t42Var.w2.setTranslationY(((n4bVar2.getTranslationY() + t42Var.i3.f) + t42Var.N0()) - an.M(54.0f));
                            ns5 ns5Var3 = t42Var.w2;
                            ns5Var3.u0 = new v02(t42Var, ns5Var2, (byte) 5);
                            t42Var.d.addView(ns5Var3, tzg.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            t42Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        v32Var.setOnLongClickListener(new wo1(this, context, krdVar, eVar, (byte) 1));
        textPaint.setTextSize(an.M(12.0f));
        textPaint.setTypeface(an.o());
        l32 l32Var2 = new l32(this, context, (byte) 1);
        l32Var2.setAlpha(0.0f);
        l32Var2.setScaleX(0.2f);
        l32Var2.setScaleY(0.2f);
        if (z) {
            M();
        }
        vf8 vf8Var = new vf8(context);
        this.W0 = vf8Var;
        this.d.addView(vf8Var, tzg.c(-1.0f, -1));
        jo0 jo0Var = new jo0(krdVar);
        jo0Var.e = new w22(this, (byte) 4);
        jo0Var.c = new w22(this, (byte) 5);
        jo0Var.d = new w22(this, (byte) 6);
        jo0Var.b = new w22(this, (byte) 7);
        float O = an.O(3.3333333f);
        float O2 = an.O(0.6666667f);
        jo0Var.n = O;
        jo0Var.r = O2;
        float O3 = an.O(1.0f);
        float O4 = an.O(0.6666667f);
        jo0Var.f = O3;
        jo0Var.h = O4;
        aVar.U(go0Var3, jo0Var, false);
        n4bVar.d0 = go0Var3;
        n4bVar.e0 = jo0Var;
        n4bVar.C();
        n4bVar.setMenuGlassColorProvider(r1g.m(krdVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(go0Var3, jo0Var);
        if (fb5Var5 != null && fb5Var4 != null) {
            cb5 cb5Var = new cb5(fb5Var5, fb5Var4);
            go0 go0Var5 = new go0(cb5Var, fb5Var4, bb5Var);
            go0Var5.k = true;
            int M12 = an.M(48.0f);
            go0Var5.d = M12;
            go0Var5.e = M12;
            go0Var5.j = this.e;
            n4bVar.E0 = go0Var5;
            n4bVar.F0 = cb5Var;
        }
        is9Var.c(1L, false);
        this.e.i(this.d);
        ea5 ea5Var2 = this.e;
        ea5Var2.a = new w22(this, (byte) 8);
        if (t95Var != null) {
            ea5Var2.p = new w22(this, (byte) 9);
            hs hsVar2 = ea5Var2.q;
            if (hsVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i = -1;
                obj.b = -1;
                ea5Var2.q = obj;
                hsVar = obj;
            } else {
                i = -1;
                hsVar = hsVar2;
            }
            hsVar.b = i;
        }
    }

    public static boolean H(h42 h42Var) {
        if (h42Var != null && h42Var.getImeMode() == 0 && h42Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(h42 h42Var) {
        if (h42Var != null) {
            int i = qsd.b;
            Object tag = h42Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            h42Var.setTag(2131296712, Integer.valueOf(i));
            try {
                qsd.c0(h42Var, true);
                h42Var.i();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public static float j1(h42 h42Var) {
        if (h42Var != null && !h42Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static void z(n00 n00Var, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = n00Var.A.isEmpty();
            RectF rectF = n00Var.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            n00Var.B = Math.max(n00Var.B, f2);
        }
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !zfe.D(user) && !zfe.v(user) && !zfe.z(user) && !zfe.C(user.id) && !zfe.B(user) && !zfe.u(user) && user.id != 489000 && !kq7.O2(user)) {
            return true;
        }
        return false;
    }

    public final void A(h42 h42Var) {
        float j1 = j1(h42Var);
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
        ofFloat.addUpdateListener(new x22(this, (byte) 2));
        ofFloat.addListener(new g00(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(d93.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        n42 n42Var = this.g3;
        if (n42Var != null && !this.D2) {
            boolean I = n42Var.I();
            this.D2 = true;
            pn7 pn7Var = new pn7(this, editTextBoldCursor, z, (byte) 12);
            if (I) {
                j = 200;
            } else {
                j = 0;
            }
            an.i3(pn7Var, j);
        }
    }

    public final void B() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.K1.c(j0().getText());
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int p0 = p0();
            ord.B1(p0, drawable);
            this.i4 = p0;
            L(p0);
            D(true);
            this.d.invalidate();
        }
    }

    public final void C(n00 n00Var) {
        int i;
        n4b n4bVar = this.k2;
        if (n4bVar != null) {
            n4bVar.setTranslationY(n00Var.D - n00Var.f);
            View backButton = n4bVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = n00Var.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (n00Var.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (n00Var.l < 0.5f) {
                z = true;
            }
            n4bVar.setForceSkipTouches(z);
            if (n4bVar.getDoneButton() != null) {
                n4bVar.b0(1.0f - n00Var.l, m0() - an.M(7.0f), an.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i >= h42VarArr.length) {
                break;
            }
            h42 h42Var = h42VarArr[i];
            if (h42Var != null) {
                h42Var.w();
            }
            i++;
        }
        int i2 = this.Q2;
        e38.f(i2).n(this, e38.V0);
        e38.f(i2).n(this, e38.f5);
        e38.f(i2).n(this, e38.o5);
        e38.f(i2).n(this, e38.H1);
        this.Z0 = true;
        q32 q32Var = this.Q1;
        if (q32Var != null) {
            q32Var.q();
        }
        t32 t32Var = this.b2;
        if (t32Var != null) {
            t32Var.q();
        }
    }

    public final void D(boolean z) {
        h42 h42Var;
        h42 h42Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        o92 o92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        n4b n4bVar = this.k2;
        if (n4bVar != null) {
            m4b m4bVar = n4bVar.c;
            n72 n72Var = this.l2;
            if (n72Var != null && (h42Var = this.K1) != null) {
                h42 h42Var3 = this.L1;
                if (h42Var3 != null && n72Var.d == 0.0f) {
                    h42Var2 = h42Var3;
                } else {
                    h42Var2 = h42Var;
                }
                o42 headerSpec = h42Var2.getHeaderSpec();
                h42 h42Var4 = this.m4;
                boolean z5 = true;
                if (h42Var2 != h42Var4 && (h42Var4 == null || (o92Var = this.z1) == null || ((h42Var2 != (chatAttachAlertPhotoLayout = this.s1) || h42Var4 != o92Var) && (h42Var2 != o92Var || h42Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (n72Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !h42Var2.a0())) {
                    W0(false, z);
                    if (this.j4 > 0.0f) {
                        return;
                    }
                }
                h42 h42Var5 = this.m4;
                if (h42Var5 != h42Var2) {
                    this.m4 = h42Var2;
                    if (h42Var5 != null) {
                        h42Var5.A(false);
                    }
                    h42Var2.A(true);
                }
                if (n72Var.d >= 0.5f) {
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
                    if (z && n4bVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!n4bVar.N()) {
                            n4bVar.setTitle(charSequence);
                            n4bVar.g0(b, m4bVar.h);
                        } else {
                            m4bVar.n = b;
                            m4bVar.f(charSequence, z6, 150L, d93.h);
                            m4bVar.a(0);
                        }
                        this.p4 = b;
                    } else {
                        n4bVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.o4 || b != this.p4) {
                    this.o4 = runnable2;
                    this.p4 = b;
                    n4bVar.g0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231249;
                }
                int i2 = this.q4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        n4bVar.setBackButtonImageAnimated(i);
                    } else {
                        n4bVar.setBackButtonImage(i);
                    }
                    this.q4 = i;
                }
                this.o2.Y(headerSpec.g, z);
                this.p2.Y(headerSpec.h, z);
                this.q2.Y(false, z);
                this.r2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (n4bVar.getDoneButton() == null) {
                        n4bVar.D(40, qo6.M0(2131751676, null), p4b.b, o4b.b);
                        n4bVar.b0(1.0f - this.i3.l, m0() - an.M(7.0f), an.M(7.0f));
                    }
                    n4bVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    q4b q4bVar = n4bVar.n;
                    if (q4bVar != null) {
                        n4bVar.removeView(q4bVar);
                        n4bVar.n = null;
                        n4bVar.t();
                        n4bVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !h42Var2.a0()) {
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
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.D3 == null) {
                this.C3 = j1(this.K1);
            }
            int round = Math.round(i * this.C3);
            p42 p42Var = this.r3;
            if (i == p42Var.a && round == p42Var.b) {
                return;
            }
            for (View view : g0) {
                n32 n32Var = this.E2;
                if (view == n32Var) {
                    i2 = p42Var.b;
                } else {
                    i2 = p42Var.a;
                }
                if (view == n32Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            p42Var.a = i;
            p42Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = zfe.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = qo6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = qo6.M0(2131752944, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        if (tL_attachMenuBot == null) {
            a0 = qo6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        dfVar.X = an.X2(a0);
        alertDialog$Builder.j(qo6.M0(2131747396, "OK"), new dg(this, tL_attachMenuBot, user, (byte) 20));
        g19.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void F() {
        boolean z = false;
        an.t3(this, 0, false, null);
        if (an.B(p0()) > 0.721d) {
            z = true;
        }
        an.n3(this, z);
    }

    public final void F0() {
        int i = 0;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i < h42VarArr.length) {
                h42 h42Var = h42VarArr[i];
                if (h42Var != null) {
                    h42Var.K();
                }
                i++;
            } else {
                this.j3 = true;
                return;
            }
        }
    }

    public final void G() {
        h42 h42Var;
        ka5 ka5Var;
        q82 q82Var;
        int i;
        n00 n00Var = this.i3;
        n4b n4bVar = this.k2;
        if (n4bVar != null) {
            n4bVar.setRowHeight(n00Var.C);
        }
        l32 l32Var = this.h1;
        if (l32Var != null && (ka5Var = this.f1) != null) {
            int left = l32Var.getLeft();
            int top = l32Var.getTop();
            Rect rect = this.i1;
            rect.set(n00Var.h, (int) Math.max(n00Var.u, 0.0f), n00Var.i, (int) Math.ceil(n00Var.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            ka5Var.setBounds(rect);
            ka5Var.setAlpha((int) (n00Var.F * 255.0f));
            rect.set(n00Var.h, (int) Math.floor(n00Var.G), n00Var.i, n00Var.e);
            rect.offset(i2, i3);
            ka5 ka5Var2 = this.g1;
            ka5Var2.setBounds(rect);
            ka5Var2.setAlpha((int) (n00Var.H * 255.0f));
            l32Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (q82Var = chatAttachAlertPhotoLayout.T) != null && q82Var.getFastScroll() != null && q82Var.getFastScroll().l0 != (i = ((int) (n00Var.E - n00Var.f)) + chatAttachAlertPhotoLayout.S1)) {
                q82Var.getFastScroll().l0 = i;
                if (q82Var.h1 != null && q82Var.getMeasuredHeight() != 0) {
                    q82Var.r1();
                    q82Var.q1(q82Var.getTop());
                    q82Var.h1.invalidate();
                }
            }
        }
        C(n00Var);
        m32 m32Var = this.a2;
        if (m32Var != null && m32Var.getVisibility() == 0) {
            u1();
        }
        if (n00Var.m && this.L1 != null) {
            h42 h42Var2 = this.K1;
            float f = n00Var.u - n00Var.q;
            if (h42Var2.getTranslationY() != f) {
                h42Var2.setTranslationY(f);
                h42Var2.u();
            }
            h42 h42Var3 = this.L1;
            float f2 = n00Var.u - n00Var.k[1];
            if (h42Var3.getTranslationY() != f2) {
                h42Var3.setTranslationY(f2);
                h42Var3.u();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                h42Var = this.K1;
            } else {
                h42Var = this.L1;
            }
            if (h42Var != null) {
                h42Var.R(n00Var);
            }
        }
        this.d.invalidate();
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i >= h42VarArr.length) {
                break;
            }
            h42 h42Var = h42VarArr[i];
            if (h42Var != null) {
                h42Var.M();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.I();
        }
        m42 m42Var = this.H2;
        if (m42Var != null) {
            m42Var.f();
        }
    }

    public final void H0() {
        d01 d01Var;
        vh7 vh7Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (vh7Var != null && vh7Var.D5() && !yg2.z(i, 24, vh7.E0(this.O2.k)) && (eVar instanceof rx1)) {
            rx1 rx1Var = (rx1) eVar;
            kk7 kk7Var = rx1Var.D5;
            if (kk7Var == null) {
                kk7Var = kk7.b(this.O2.k.suggested_post);
            }
            if (!sgb.R(i, kk7Var.a)) {
                rx1Var.Lc(kk7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            an.E3(this.D0);
            an.E3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!kq7.w1(i).T3() && kq7.w1(i).r4.y1.f() > this.P0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.O2 == null && (eVar instanceof rx1)) {
            rx1 rx1Var2 = (rx1) eVar;
            if (rx1Var2.f8()) {
                mgf I = dl.I(getContext(), rx1Var2.a(), new w22(this, (byte) 13), this.a);
                if (I != null) {
                    d01Var = (d01) I.b;
                } else {
                    d01Var = null;
                }
                this.q1 = d01Var;
                return;
            }
        }
        h42 h42Var = this.K1;
        if (h42Var != this.s1 && h42Var != this.z1) {
            if (!h42Var.W(true, 0, 0, this.Z1, w0())) {
                this.I4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.Z1, w0());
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
        } else if (i == 6 && an.L1(eVar)) {
            if (this.x1 == null) {
                a82 a82Var = new a82(this, getContext(), this.a, (this.L0 || this.Y2) ? false : false);
                this.x1 = a82Var;
                this.I1[5] = a82Var;
                y72 y72Var = this.y4;
                if (y72Var != null) {
                    a82Var.setDelegate(y72Var);
                } else if (eVar instanceof rx1) {
                    a82Var.setDelegate(new w22(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final boolean J() {
        e eVar = this.n1;
        if ((eVar instanceof rx1) && ((rx1) eVar).c5()) {
            return true;
        }
        return false;
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        krd krdVar = this.a;
        if (!z2 && z) {
            jb2 jb2Var = new jb2(3, this, krdVar, getContext());
            this.X0 = jb2Var;
            d1(jb2Var);
        }
        int i = 1;
        if (this.u1 == null) {
            d52 d52Var = new d52(this, krdVar, getContext());
            this.u1 = d52Var;
            this.I1[3] = d52Var;
            d52Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new w22(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            TLRPC.Chat chat = ((rx1) eVar).e;
            d52 d52Var2 = this.u1;
            if ((chat == null || yg2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            d52Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K(CharSequence charSequence) {
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            return ChatActivityEnterView.N(this.Q2, ((rx1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void K0() {
        boolean z;
        boolean z2 = this.X2;
        krd krdVar = this.a;
        if (!z2) {
            jb2 jb2Var = new jb2(5, this, krdVar, getContext());
            this.X0 = jb2Var;
            d1(jb2Var);
        }
        if (this.t1 == null) {
            g62 g62Var = new g62(this, krdVar, getContext());
            this.t1 = g62Var;
            this.I1[2] = g62Var;
            g62Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new a42(this));
        }
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            TLRPC.Chat chat = ((rx1) eVar).e;
            g62 g62Var2 = this.t1;
            if (chat != null && !yg2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            g62Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.t1);
    }

    public final void L(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            h42 h42Var = this.L1;
            if (h42Var == null) {
                h42Var = this.K1;
            }
            if ((h42Var instanceof n52) && (customActionBarColorKey = ((n52) h42Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = ord.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        bb5 bb5Var = this.M4;
        if (bb5Var.b != i) {
            bb5Var.a(i);
            o1();
            l32 l32Var = this.h1;
            if (l32Var != null) {
                l32Var.invalidate();
            }
        }
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.R2;
        krd krdVar = this.a;
        if (!z2 && z) {
            jb2 jb2Var = new jb2(4, this, krdVar, getContext());
            this.X0 = jb2Var;
            d1(jb2Var);
        }
        boolean z3 = false;
        if (this.y1 == null) {
            if (this.R0) {
                i = 2;
            } else {
                i = 0;
            }
            z62 z62Var = new z62(i, this, krdVar, getContext());
            this.y1 = z62Var;
            this.I1[4] = z62Var;
            z62Var.setDelegate(new b42(this));
        }
        int i2 = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof rx1) {
                TLRPC.Chat chat = ((rx1) eVar).e;
                z62 z62Var2 = this.y1;
                if ((chat == null || yg2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                    i2 = -1;
                }
                z62Var2.setMaxSelectedFiles(i2);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                z62 z62Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                z62Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        z62 z62Var4 = this.y1;
        z62Var4.u0 = this.R0;
        if (z) {
            d1(z62Var4);
        }
    }

    public final void M() {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        o32 o32Var = this.F2;
        if (o32Var == null) {
            return;
        }
        int childCount = o32Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            o32Var.getChildAt(i9);
        }
        boolean z2 = this.k3;
        if (z2) {
            i = ord.Qg;
        } else {
            i = ord.d5;
        }
        vz0 vz0Var = this.y2;
        krd krdVar = this.a;
        qsd.X(vz0Var, i, krdVar);
        if (z2) {
            i2 = ord.Qg;
        } else {
            i2 = ord.d5;
        }
        int u0 = ord.u0(i2, krdVar);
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
            i3 = ord.Rg;
        } else {
            i3 = ord.C5;
        }
        ord.B1(ord.u0(i3, krdVar), background);
        int i10 = ord.y8;
        t7Var.O(ord.u0(i10, krdVar), false);
        t7Var.O(ord.u0(i10, krdVar), true);
        t7Var.I(ord.u0(ord.A8, krdVar));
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
                i7 = ord.Rg;
            } else {
                i7 = ord.C5;
            }
            ord.B1(ord.u0(i7, krdVar), background2);
        }
        q32 q32Var = this.Q1;
        krd krdVar2 = q32Var.P;
        v04 v04Var = q32Var.a;
        int i11 = q32Var.O;
        if (i11 == 0) {
            v04Var.setHintTextColor(ord.u0(ord.B6, krdVar2));
            int i12 = ord.A6;
            v04Var.setCursorColor(ord.u0(i12, krdVar2));
            v04Var.setTextColor(ord.u0(i12, krdVar2));
        } else if (i11 != 2 && i11 != 3) {
            v04Var.setHintTextColor(ord.u0(ord.n5, krdVar2));
            v04Var.setTextColor(ord.u0(ord.d5, krdVar2));
        } else {
            v04Var.setHintTextColor(-1929379841);
            v04Var.setTextColor(-1);
            v04Var.setCursorColor(-1);
            v04Var.setHandlesColor(-1);
            v04Var.setHighlightColor(822083583);
            v04Var.H = -1;
        }
        q32Var.c.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.Ie, krdVar2), PorterDuff.Mode.MULTIPLY));
        w04 w04Var = q32Var.d;
        if (w04Var != null) {
            w04Var.updateColors();
        }
        qsd.l(o32Var, 21, ord.u5, krdVar);
        if (z2) {
            i4 = ord.Qg;
        } else {
            i4 = ord.d5;
        }
        a aVar = this.j2;
        qsd.l(aVar, 1, i4, krdVar);
        if (z2) {
            i5 = ord.Rg;
        } else {
            i5 = ord.C5;
        }
        qsd.l(aVar, 3, i5, krdVar);
        if (z2) {
            i6 = ord.Qg;
        } else {
            i6 = ord.d5;
        }
        qsd.l(aVar, 5, i6, krdVar);
        v1();
        int p0 = p0();
        ord.B1(p0, this.r);
        this.i4 = p0;
        L(p0);
        this.d.invalidate();
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i8 < h42VarArr.length) {
                h42 h42Var = h42VarArr[i8];
                if (h42Var != null) {
                    h42Var.i();
                }
                i8++;
            } else {
                F();
                return;
            }
        }
    }

    public final void M0() {
        if (this.H3 == null && r0() > this.W.e && !this.V0 && this.L1 == null && H(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int o0 = o0(this.K1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                this.K1.getKeyboardList().D0(currentItemTop - o0, 250, d93.h);
            }
        }
    }

    public final void N(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t42.N(boolean):void");
    }

    public final int N0() {
        float f;
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = an.M(configuration.screenWidthDp);
            i2 = an.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= an.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return an.M(f);
    }

    public final void O() {
        float f;
        float f2 = this.y0.e;
        float f3 = this.z0.e;
        float a = ttg.a(this.A0.e);
        if (this.Y2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        qy4.d(this.R1, ayb.C(f2, f3, a, f));
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            Q();
        } else if (i == 3) {
            O();
        } else if (i == 4) {
            O();
        } else if (i == 5) {
            O();
            v32 v32Var = this.U1;
            if (v32Var != null) {
                v32Var.setEphemeralFactor(f);
                v32Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.j4 = f;
            n72 n72Var = this.l2;
            if (n72Var != null && n72Var.e != f) {
                n72Var.e = f;
                n72Var.a();
            }
            c42 c42Var = this.d;
            if (c42Var != null) {
                c42Var.invalidate();
            }
        }
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        c42 c42Var = this.d;
        if (c42Var != null) {
            c42Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof z8b) {
                ((z8b) obj).d();
            }
        }
        I();
        h42 h42Var = this.m4;
        this.m4 = null;
        if (h42Var != null) {
            h42Var.A(false);
        }
        R();
        n4b n4bVar = this.k2;
        if (n4bVar != null) {
            n4bVar.x(false);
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
            n52 n52Var = (n52) longSparseArray.valueAt(i);
            if (n52Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(n52Var)) {
                    arrayList.add(n52Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i2 >= h42VarArr.length) {
                break;
            }
            h42 h42Var2 = h42VarArr[i2];
            if (h42Var2 != null) {
                h42Var2.w();
                this.d.removeView(h42VarArr[i2]);
                h42VarArr[i2] = null;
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
                WeakHashMap weakHashMap = sne.a;
                ine.c(fragmentView);
            }
        }
    }

    public final void Q() {
        v32 v32Var = this.U1;
        n32 n32Var = this.T1;
        m32 m32Var = this.a2;
        if (m32Var != null && m32Var.getVisibility() == 0 && m32Var.getAlpha() != 0.0f) {
            float f = this.v0.e;
            float abs = Math.abs(an.V1(-1.0f, 1.0f, f));
            v32Var.setAlpha(abs * abs * abs * abs);
            n32Var.setTranslationY(an.V1(0.0f, ((m32Var.getTranslationY() + m32Var.getTop()) - n32Var.getTop()) + an.M(8.0f), d93.j.getInterpolation(f)));
            return;
        }
        n32Var.setTranslationY(0.0f);
        v32Var.setAlpha(1.0f);
    }

    public final void Q0() {
        c42 c42Var;
        I();
        this.O3 = false;
        if (g0() != null) {
            E(0);
        }
        p42 p42Var = this.r3;
        p42Var.a = 0;
        p42Var.b = 0;
        p42Var.c = 0;
        p42Var.d = 0;
        p42Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        h42 h42Var = this.x3;
        if (h42Var != null) {
            this.x3 = null;
            h42Var.G();
        }
        this.y3 = false;
        h42 h42Var2 = this.K1;
        if (h42Var2 != null) {
            h42Var2.E();
        }
        h42 h42Var3 = this.L1;
        if (h42Var3 != null && h42Var3 != this.K1) {
            h42Var3.E();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (c42Var = this.d) != null) {
            c42Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        q32 q32Var = this.Q1;
        if (q32Var != null && this.J4 != null) {
            l1();
        }
        if (q32Var != null) {
            q32Var.s(false);
            q32Var.e();
        }
        t32 t32Var = this.b2;
        if (t32Var != null) {
            t32Var.s(false);
            t32Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
        }
        n4b n4bVar = this.k2;
        if (n4bVar != null && n4bVar.Q) {
            n4bVar.y(true);
        }
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            rx1 rx1Var = (rx1) eVar;
            TLRPC.Chat chat = rx1Var.e;
            if (rx1Var.j() != null || ((yg2.T(chat) && chat.megagroup) || !yg2.T(chat))) {
                SharedPreferences.Editor edit = kq7.w1(this.Q2).c4.edit();
                edit.putBoolean("silent_" + rx1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (K(j0().getText())) {
            return true;
        }
        B();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.J0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        h42 h42Var = this.K1;
        if (h42Var != null) {
            i3 = h42Var.getSelectedItemsCount();
        }
        return dl.Y(this.Q2, k0, f0() + i3, new qhe() {
            @Override
            public final void a(Object obj) {
                t42 t42Var = t42.this;
                t42Var.P2 = true;
                t42Var.g3.J0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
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
        m32 m32Var;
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
        p32 p32Var;
        if (this.d != null && this.K1 != null && !this.f4) {
            n00 n00Var = this.i3;
            n00Var.K = 0;
            RectF rectF = n00Var.A;
            RectF rectF2 = n00Var.y;
            int[] iArr = n00Var.b;
            float[] fArr = n00Var.k;
            n00Var.C = N0();
            j00 j00Var = this.b;
            n00Var.a(j00Var.getWidth());
            n00Var.c = j00Var.getHeight();
            n00Var.d = this.d.getWidth();
            n00Var.e = this.d.getHeight();
            boolean z4 = this.o1;
            if (z4) {
                i = 0;
            } else {
                i = this.W.c;
            }
            n00Var.f = i;
            n00Var.g = this.W.e;
            int i3 = this.w;
            n00Var.h = i3;
            n00Var.i = this.d.getWidth() - i3;
            n00Var.j = q0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (n00Var.f + iArr[i4]) - n00Var.j;
            }
            h42 h42Var = this.L1;
            if (h42Var != null && ((this.K1 instanceof o92) || (h42Var instanceof o92))) {
                z = true;
            } else {
                z = false;
            }
            n00Var.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.l1;
            } else {
                f = 0.0f;
            }
            n00Var.s = f;
            n72 n72Var = this.l2;
            if (n72Var != null) {
                f2 = n72Var.d;
            } else {
                f2 = 0.0f;
            }
            n00Var.l = f2;
            n00Var.a(this.j4);
            if (n00Var.m) {
                float f13 = n00Var.p;
                f3 = (an.M(78.0f) * n00Var.o) + kl4.z(fArr[1], f13, n00Var.n, f13);
            } else if (n00Var.r) {
                float f14 = fArr[0];
                f3 = kl4.z(fArr[1], f14, n00Var.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = n00Var.l;
            n00Var.u = kl4.z(0.0f, max, f15, max) - n00Var.t;
            n00Var.v = 1.0f - f15;
            int i5 = this.i4;
            n00Var.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            n00Var.x = z2;
            int M2 = an.M(7.0f);
            rectF2.setEmpty();
            n00Var.z = 0.0f;
            m32 m32Var2 = this.a2;
            if (m32Var2 != null && m32Var2.getVisibility() == 0 && m32Var2.getAlpha() > 0.0f) {
                float s0 = s0(n00Var) + m32Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(m32Var2.getX() + f16, s0 + f16, (m32Var2.getX() + m32Var2.getWidth()) - f16, (s0 + m32Var2.getHeight()) - f16);
                n00Var.z = m32Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            n00Var.B = 0.0f;
            n32 n32Var = this.E2;
            if (n32Var != null) {
                m32Var = m32Var2;
                z(n00Var, n32Var, n32Var.getY(), M2, M2, n32Var.getAlpha());
            } else {
                m32Var = m32Var2;
            }
            n32 n32Var2 = this.P1;
            if (n32Var2 != null && (p32Var = this.O1) != null && p32Var.getAlpha() > 0.0f) {
                z(n00Var, n32Var2, n32Var2.getY(), M2 + p32Var.getTop() + ((int) this.c3), 0, n32Var2.getAlpha() * p32Var.getAlpha());
            }
            n32 n32Var3 = this.T1;
            if (n32Var3 != null) {
                if (m32Var != null && m32Var.getVisibility() == 0 && m32Var.getAlpha() != 0.0f) {
                    f11 = this.v0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    z(n00Var, n32Var3, n32Var3.getTop(), 0, 0, (f4 - f11) * n32Var3.getAlpha());
                }
            }
            ip ipVar = this.L2;
            if (ipVar != null) {
                int i6 = i2;
                z(n00Var, ipVar, ipVar.getY(), i6 == 1 ? 1 : 0, i2, ipVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            n00Var.a((int) this.d0);
            n00Var.D = Math.max(n00Var.f, n00Var.u - an.M(f4));
            h42 h42Var2 = this.L1;
            if (h42Var2 == null || n72Var == null || n72Var.d != 0.0f) {
                h42Var2 = this.K1;
            }
            if (this.K1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            h42 h42Var3 = this.L1;
            if (h42Var3 != null) {
                if (n00Var.m) {
                    f9 = n00Var.n;
                } else if (n00Var.r) {
                    f9 = n00Var.s;
                } else {
                    f9 = f4;
                }
                if (h42Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = kl4.z(f10, f5, f9, f5);
            }
            float M3 = an.M(6.0f) + N0() + n00Var.f;
            if (!rectF2.isEmpty()) {
                M3 = kl4.z(rectF2.bottom + an.M(5.33f), M3, n00Var.z, M3);
            }
            n00Var.E = M3;
            if (!h42Var2.l() && n72Var != null && n72Var.h && n72Var.g) {
                f6 = n72Var.d;
            } else {
                f6 = 0.0f;
            }
            n00Var.F = f6;
            if (rectF.isEmpty()) {
                M = n00Var.e;
            } else {
                M = rectF.top - an.M(9.0f);
            }
            n00Var.G = M;
            n00Var.H = n00Var.B * f5;
            h42 h42Var4 = this.K1;
            h42 h42Var5 = this.L1;
            n00Var.a(iArr[r5]);
            n00Var.a(iArr[r17]);
            n00Var.a(n00Var.c);
            n00Var.a(n00Var.d);
            n00Var.a(n00Var.e);
            n00Var.a(n00Var.f);
            n00Var.a(n00Var.g);
            n00Var.a(n00Var.h);
            n00Var.a(n00Var.i);
            n00Var.a(n00Var.j);
            n00Var.a(fArr[r5]);
            n00Var.a(fArr[r17]);
            n00Var.a(n00Var.l);
            if (n00Var.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            n00Var.a(f7);
            n00Var.a(n00Var.n);
            n00Var.a(n00Var.o);
            n00Var.a(n00Var.p);
            n00Var.a(n00Var.q);
            if (n00Var.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            n00Var.a(f8);
            n00Var.a(n00Var.s);
            n00Var.a(n00Var.t);
            n00Var.a(n00Var.u);
            n00Var.a(n00Var.v);
            n00Var.a(n00Var.w >>> 16);
            n00Var.a(n00Var.w & 65535);
            if (n00Var.x) {
                f12 = f4;
            }
            n00Var.a(f12);
            n00Var.a(rectF2.left);
            n00Var.a(rectF2.top);
            n00Var.a(rectF2.right);
            n00Var.a(rectF2.bottom);
            n00Var.a(n00Var.z);
            n00Var.a(rectF.left);
            n00Var.a(rectF.top);
            n00Var.a(rectF.right);
            n00Var.a(rectF.bottom);
            n00Var.a(n00Var.B);
            n00Var.a(n00Var.C);
            n00Var.a(n00Var.D);
            n00Var.a(n00Var.E);
            n00Var.a(n00Var.F);
            n00Var.a(n00Var.G);
            n00Var.a(n00Var.H);
            if (h42Var4 == n00Var.M && h42Var5 == n00Var.N && n00Var.K == n00Var.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= n00Var.K) {
                        break;
                    } else if (Float.compare(n00Var.I[i7], n00Var.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = n00Var.J;
            n00Var.J = n00Var.I;
            n00Var.I = fArr2;
            n00Var.L = n00Var.K;
            n00Var.M = h42Var4;
            n00Var.N = h42Var5;
            if (z3) {
                n00Var.a++;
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
        pn1 pn1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(pn1Var);
            this.S3 = null;
        }
        if (z && (eVar = this.n1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.S3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(pn1Var);
        }
    }

    public final void T() {
        je1 je1Var = new je1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = je1Var;
        je1Var.p(new kb5(this));
        c42 c42Var = this.d;
        c42Var.addView(this.J4, c42Var.indexOfChild(this.P1), tzg.e(-1, -1, 83));
        je1 je1Var2 = this.J4;
        je1Var2.getAdapter().c = false;
        je1Var2.getAdapter().d = false;
        je1Var2.getAdapter().e = false;
        e eVar = this.n1;
        boolean z = true;
        if (eVar instanceof rx1) {
            je1Var2.getAdapter().q0 = false;
            rx1 rx1Var = (rx1) eVar;
            ue7 adapter = je1Var2.getAdapter();
            rx1Var.j();
            TLRPC.Chat chat = rx1Var.e;
            adapter.getClass();
            adapter.p0 = chat;
            je1Var2.getAdapter().V(rx1Var.y8);
            ue7 adapter2 = je1Var2.getAdapter();
            if (rx1Var.e == null) {
                z = false;
            }
            adapter2.i0 = z;
        } else {
            je1Var2.getAdapter().q0 = true;
            je1Var2.getAdapter().V(null);
            je1Var2.getAdapter().i0 = false;
        }
        je1Var2.getAdapter().j0 = false;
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
        b14 j0 = j0();
        this.k1 = z;
        b14 j02 = j0();
        int i2 = 0;
        if (this.P1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        h42 h42Var = this.K1;
        if (h42Var != this.s1 && h42Var != this.z1) {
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
        m32 m32Var = this.a2;
        float f3 = 1.0f;
        p32 p32Var = this.O1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            m32Var.setVisibility(i3);
            ViewPropertyAnimator animate = m32Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).setUpdateListener(new x22(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final t42 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    t42 t42Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                t42Var.O1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                t42Var.a2.setVisibility(8);
                            }
                            t42Var.w1();
                            return;
                    }
                }
            }).start();
            p32Var.setVisibility(0);
            ViewPropertyAnimator animate2 = p32Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = p32Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(d93Var).setUpdateListener(new x22(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final t42 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    t42 t42Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                t42Var.O1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                t42Var.a2.setVisibility(8);
                            }
                            t42Var.w1();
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
            m32Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            m32Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            p32Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = p32Var.getMeasuredHeight();
            }
            p32Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            p32Var.setVisibility(i2);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(ao.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        an.h3(new pt0(this, (byte) 1));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            n52 n52Var = (n52) arrayList.get(size);
            if ((n52Var != this.K1 || this.Q) && n52Var != this.L1) {
                arrayList.remove(size);
                n52Var.w();
                ViewParent parent = n52Var.getParent();
                c42 c42Var = this.d;
                if (parent == c42Var) {
                    c42Var.removeView(n52Var);
                }
            }
        }
    }

    public final void U0(int i, vh7 vh7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (vh7Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.q0();
        }
        if (this.O2 == vh7Var && this.N2 == i) {
            return;
        }
        this.O2 = vh7Var;
        if (vh7Var != null && vh7Var.J2()) {
            if (this.O2.U3()) {
                i = 2;
            } else if (this.O2.g3()) {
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
        m72 m72Var = this.F1;
        if (m72Var != null) {
            m72Var.setSendTransitionProgress(f);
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
        df dfVar = this.H4;
        if (dfVar != null) {
            this.H4 = null;
            dfVar.dismiss();
        }
        oa2 oa2Var = this.v1;
        if (oa2Var != null) {
            df dfVar2 = oa2Var.A1;
            if (dfVar2 != null) {
                oa2Var.A1 = null;
                dfVar2.dismiss();
            }
            z61 z61Var = oa2Var.z1;
            if (z61Var != null && z61Var.isShowing()) {
                z61Var.W();
                z61Var.C0();
            }
        }
        oa2 oa2Var2 = this.w1;
        if (oa2Var2 != null) {
            df dfVar3 = oa2Var2.A1;
            if (dfVar3 != null) {
                oa2Var2.A1 = null;
                dfVar3.dismiss();
            }
            z61 z61Var2 = oa2Var2.z1;
            if (z61Var2 != null && z61Var2.isShowing()) {
                z61Var2.W();
                z61Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0() && PhotoViewer.s0().e2 == this) {
            PhotoViewer.s0().B(false, true);
        }
        m02 m02Var = this.p1;
        if (m02Var != null) {
            this.p1 = null;
            m02Var.f(false);
        }
        d01 d01Var = this.q1;
        if (d01Var != null) {
            this.q1 = null;
            if (d01Var.isShowing()) {
                d01Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r0(false);
        }
        q32 q32Var = this.Q1;
        if (q32Var != null) {
            an.x1(q32Var.getEditText());
        }
        t32 t32Var = this.b2;
        if (t32Var != null) {
            an.x1(t32Var.getEditText());
        }
        c0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                an.r(o1Var);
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
        c42 c42Var;
        float f;
        bp0 bp0Var = this.k4;
        if (bp0Var.f == z) {
            bg4 bg4Var = bp0Var.h;
            if (bg4Var != null && bg4Var.h) {
                return;
            }
            float f2 = bp0Var.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f2 == f) {
                return;
            }
        }
        if (z2 && (c42Var = this.d) != null && c42Var.isAttachedToWindow()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l4 = !z3;
        try {
            bp0Var.a(z, z3);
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
            c42 c42Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (c42Var != null) {
                i2 = c42Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(c42Var, property, an.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, sp.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(d93.g);
            this.y.addListener(new g00(this, (byte) 0));
            e38.e().k(e38.l1, 512);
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

    public final void Y(h42 h42Var) {
        o92 o92Var = this.z1;
        if (h42Var == o92Var) {
            o92Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = o92Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                o92Var.g0 = null;
            }
            o92Var.R.setAlpha(0.0f);
            o92Var.b0 = null;
            n92 n92Var = o92Var.P;
            ArrayList arrayList = n92Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((m92) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    l92 l92Var = (l92) arrayList2.get(i2);
                    q8b q8bVar = l92Var.s;
                    if (q8bVar != null) {
                        q8bVar.b(l92Var.O.z);
                        l92Var.s = null;
                    }
                }
            }
            arrayList.clear();
            n92Var.c.clear();
            n92Var.h = new ArrayList();
            n92Var.d = new HashMap();
            n92Var.requestLayout();
            o92Var.g0();
        }
        h42Var.setVisibility(8);
        if (h42Var != this.s1) {
            ViewParent parent = h42Var.getParent();
            c42 c42Var = this.d;
            if (parent == c42Var) {
                c42Var.removeView(h42Var);
            }
        }
        h42Var.B();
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
            t42 t42Var = chatAttachAlertPhotoLayout.d;
            if (t42Var.c2 == 0 || t42Var.J0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t42.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.K1.J();
        if (this.k2 != null) {
            n0();
        }
        an.k2(qo6.M0(2131754917, "AccDescrAttachButton"));
        if (!this.T2 && !this.S2) {
            J();
        }
    }

    public final void a0(d dVar) {
        String M0 = qo6.M0(2131752045, null);
        vz0 vz0Var = this.y2;
        vz0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = dVar;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            vz0Var.setTranslationY(-an.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void a1(long r19, java.lang.String r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t42.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(o42 o42Var, boolean z) {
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
            o42Var.c = qo6.M0(2131753911, null);
            o42Var.d = new pt0(this, (byte) 2);
            o42Var.e = (byte) 3;
        } else if (this.A2 || z2) {
            vz0 vz0Var = this.y2;
            if (vz0Var != null) {
                charSequence = vz0Var.getText();
            }
            o42Var.c = charSequence;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z2) {
                o42Var.d = new pt0(this, (byte) 3);
                o42Var.e = (byte) 2;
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
        o42Var.g = z4;
        if (z3 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z5 = true;
                o42Var.h = z5;
                if (z3 || !this.K0 || this.z2 == null) {
                    z6 = false;
                }
                o42Var.i = z6;
            }
        }
        z5 = false;
        o42Var.h = z5;
        if (z3) {
        }
        z6 = false;
        o42Var.i = z6;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof rx1) && yg2.V(((rx1) eVar).e)) {
            new x51(this.B2, this.a).f(kq7.w1(this.Q2).r4.y1.f(), new v02(this, eVar, (byte) 6)).j();
        }
    }

    @Override
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            z8b z8bVar = this.U3;
            if (z8bVar != null) {
                z8bVar.d();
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
        h42 h42Var;
        if (this.H == 1) {
            n00 n00Var = this.i3;
            float f = n00Var.t;
            z8b z8bVar = this.U3;
            if (z8bVar != null) {
                this.U3 = null;
                z8bVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            z32 z32Var = this.T3;
            z32Var.getClass();
            z32Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            dr1 dr1Var = this.W3;
            this.W3 = null;
            if (dr1Var != null) {
                dr1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (h42Var = this.K1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new em(this, h42Var, (byte) 7));
                ofFloat.addListener(new v5(this, h42Var, (byte) 15));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(d93.f);
                this.X3 = ofFloat;
                ofFloat.start();
                return;
            }
            n00Var.t = 0.0f;
            h42 h42Var2 = this.K1;
            if (h42Var2 != null) {
                h42Var2.setTranslationY(0.0f);
            }
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        q32 q32Var;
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
        h42 h42Var;
        float f10;
        float M;
        long Q1;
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
        n32 n32Var = this.P1;
        if (n32Var.getTag() != null) {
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
        n32Var.setTag(num);
        q32 q32Var2 = this.Q1;
        if (q32Var2.getEditText().isFocused()) {
            j(q32Var2.getEditText());
        }
        q32Var2.m(true);
        this.b2.m(true);
        n72 n72Var = this.l2;
        n32 n32Var2 = this.E2;
        n32 n32Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                n32Var.setVisibility(0);
            }
            n32Var3.setVisibility(0);
        } else if (this.e2 && !n72Var.f) {
            n32Var2.setVisibility(0);
        }
        h42 h42Var2 = this.K1;
        if ((h42Var2 == this.s1 || h42Var2 == this.z1) && this.k1) {
            z4 = true;
        } else {
            z4 = false;
        }
        m32 m32Var = this.a2;
        p32 p32Var = this.O1;
        v32 v32Var = this.U1;
        float f20 = 1.0f;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z4) {
                m32Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(n32Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(p32Var, property, f12));
            if (z && !z4) {
                p32Var.setVisibility(0);
                q32Var = q32Var2;
                arrayList.add(ObjectAnimator.ofFloat(p32Var, View.TRANSLATION_Y, 0.0f));
            } else {
                q32Var = q32Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(m32Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(n32Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(n32Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(n32Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v32Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v32Var, property3, f18));
            if (n72Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = an.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(n32Var, property4, M2));
            } else if (this.e2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = an.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(n32Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(n32Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new x22(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new y5(this, z, z4, (byte) 3));
            this.Y1.start();
            i = 0;
        } else {
            q32Var = q32Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            n32Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            p32Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                p32Var.setVisibility(0);
                f3 = 0.0f;
                p32Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            n32Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            n32Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            n32Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            m32Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            m32Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            v32Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            v32Var.setScaleY(f9);
            if (n72Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = an.M(48.0f);
                }
                n32Var.setTranslationY(M);
            } else if (this.e2 && ((h42Var = this.K1) == null || h42Var.X())) {
                if (z) {
                    f10 = an.M(84.0f);
                } else {
                    f10 = f3;
                }
                n32Var2.setTranslationY(f10);
            }
            if (!z) {
                n32Var.setVisibility(4);
                n32Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        v32Var.g(i, z2);
        if (this.O2 != null) {
            Q1 = 0;
        } else {
            Q1 = kq7.w1(this.Q2).Q1(k0());
        }
        v32Var.i(f0() + this.K1.getSelectedItemsCount(), Q1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q32Var.getLayoutParams();
        int max = Math.max(an.M(48.0f), v32Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            q32Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        n42 n42Var = this.g3;
        if (n42Var != null && !this.E4) {
            o1 o1Var = new o1(this, (byte) 16);
            this.F4 = o1Var;
            n42Var.s(o1Var);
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
                    an.h3(new v02(this, editTextBoldCursor, (byte) 7));
                }
            } else if (i > 0) {
                an.i3(new fv1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.D2 = false;
            }
        }
    }

    public final void d1(h42 h42Var) {
        long j = this.i2;
        jb2 jb2Var = this.X0;
        if (h42Var == jb2Var) {
            j = jb2Var.O;
        } else if (h42Var == this.s1) {
            j = 1;
        } else if (h42Var == this.u1) {
            j = 3;
        } else if (h42Var == this.y1) {
            j = 4;
        } else if (h42Var == this.t1) {
            j = 5;
        } else if (h42Var == this.x1) {
            j = 6;
        } else if (h42Var == this.v1) {
            j = 9;
        } else if (h42Var == this.A1) {
            j = 10;
        } else if (h42Var == this.B1) {
            j = 11;
        } else if (h42Var == this.w1) {
            j = 12;
        } else if (h42Var == this.C1) {
            j = 14;
        } else if (h42Var == this.D1) {
            j = 13;
        } else if (h42Var == this.E1) {
            j = 16;
        } else if (h42Var == this.F1) {
            j = 17;
        }
        e1(h42Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.V0 && i != e38.f5 && i != e38.H1) {
            if (i == e38.o5) {
                this.O0 = kq7.w1(mfe.w0).J0();
                return;
            }
            return;
        }
        m42 m42Var = this.H2;
        if (m42Var != null) {
            m42Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        t32 t32Var;
        q32 q32Var;
        if (!this.K1.x() && !this.Q) {
            h42 h42Var = this.K1;
            m72 m72Var = this.F1;
            if (h42Var == m72Var && m72Var != null && !m72Var.c0 && m72Var.d1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.G1 = z;
            if (!z && (q32Var = this.Q1) != null) {
                j(q32Var.getEditText());
            }
            if (!this.G1 && (t32Var = this.b2) != null) {
                j(t32Var.getEditText());
            }
            e eVar = this.n1;
            if (eVar == null) {
                eVar = LaunchActivity.R();
            }
            boolean z2 = this.I4;
            krd krdVar = this.a;
            if (!z2 && eVar != null && this.K1.getSelectedItemsCount() > 0 && !this.J0) {
                if (!this.G4) {
                    this.G4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, eVar.getParentActivity());
                    String M0 = qo6.M0(2131751322, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131751323, null);
                    alertDialog$Builder.j(qo6.M0(2131751329, null), new w22(this, (byte) 0));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), new w22(this, (byte) 3));
                    dfVar.setOnCancelListener(new tu0(this, (byte) 3));
                    dfVar.R = new n1(this, (byte) 14);
                    this.H4 = dfVar;
                    dfVar.show();
                    TextView textView = (TextView) dfVar.d(-1);
                    if (textView != null) {
                        qsd.X(textView, ord.k7, krdVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                h42[] h42VarArr = this.I1;
                if (i >= h42VarArr.length) {
                    break;
                }
                h42 h42Var2 = h42VarArr[i];
                if (h42Var2 != null && this.K1 != h42Var2) {
                    h42Var2.x();
                }
                i++;
            }
            an.t3(this, gr2.p(ord.u0(ord.U6, krdVar), 0), true, new w22(this, (byte) 14));
            if (eVar != null) {
                an.q3(this, eVar.isLightStatusBar());
            }
            this.l3 = false;
            super.dismiss();
            this.I4 = false;
        }
    }

    @Override
    public final void e0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            D(true);
        }
    }

    public final void e1(h42 h42Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        b92 b92Var;
        b92 b92Var2;
        n52 n52Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        t42 t42Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (t42Var.C2 == null && t42Var.L1 == null && t42Var.Y1 == null) {
            h42 h42Var2 = t42Var.K1;
            if (h42Var2 == h42Var) {
                h42Var2.V();
                return;
            }
            oa2 oa2Var = t42Var.w1;
            e eVar = t42Var.n1;
            if (h42Var == oa2Var && !mfe.h(t42Var.Q2).p()) {
                new w19(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            t42Var.z0.a(z2, z);
            t42Var.B0.c(Long.valueOf(j), z);
            t42Var.K2 = false;
            t42Var.I2 = false;
            t42Var.M2 = 0.0f;
            t42Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = t42Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            n32 n32Var = t42Var.E2;
            n32Var.setAlpha(1.0f);
            n32Var.setTranslationY(t42Var.M2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = t42Var.J1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((n52) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            t42Var.i2 = j;
            o32 o32Var = t42Var.F2;
            int childCount = o32Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = o32Var.getChildAt(i6);
                float f2 = f;
                if (childAt instanceof j42) {
                    ((j42) childAt).b(true);
                } else if (childAt instanceof i42) {
                    ((i42) childAt).a(true);
                }
                i6++;
                f = f2;
            }
            float f3 = f;
            t42Var.L1 = h42Var;
            n4b n4bVar = t42Var.k2;
            if (n4bVar != null) {
                n4bVar.x(false);
            }
            n72 n72Var = t42Var.l2;
            if (n72Var.d == f3) {
                t42Var.p1(t42Var.L1);
            }
            if (t42Var.L1.r() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (n72Var.g != z3) {
                n72Var.g = z3;
                n72Var.a();
            }
            t42Var.R();
            t42Var.K1.C();
            h42 h42Var3 = t42Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
            if (h42Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            t42Var.L1.T(t42Var.K1);
            t42Var.L1.setVisibility(0);
            t42Var.A(t42Var.L1);
            t42Var.I();
            if (h42Var.getParent() != null) {
                t42Var.d.removeView(t42Var.L1);
            }
            int indexOfChild = t42Var.d.indexOfChild(t42Var.K1);
            if (t42Var.L1.getParent() != t42Var.d) {
                O0(t42Var.L1);
                c42 c42Var = t42Var.d;
                h42 h42Var4 = t42Var.L1;
                if (h42Var4 != t42Var.x1) {
                    indexOfChild++;
                }
                c42Var.addView(h42Var4, indexOfChild, tzg.c(-1.0f, -1));
            }
            pt0 pt0Var = new pt0(t42Var, (byte) 7);
            h42 h42Var5 = t42Var.K1;
            boolean z4 = h42Var5 instanceof o92;
            z32 z32Var = t42Var.m1;
            if (!z4 && !(t42Var.L1 instanceof o92)) {
                if (z) {
                    AnimatorSet animatorSet = t42Var.s2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        t42Var.s2 = null;
                    }
                    t42Var.V0 = false;
                    if (n72Var.f) {
                        n72Var.f = false;
                        t42Var.x0.a(false, true);
                        if (t42Var.e2 && t42Var.P1.getTag() == null) {
                            n32Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            an.q3(t42Var, eVar.isLightStatusBar());
                        }
                    }
                    t42Var.S();
                    n00 n00Var = t42Var.i3;
                    n00Var.p = Math.max(n00Var.k[0], f3);
                    n00Var.q = n00Var.u;
                    n00Var.n = f3;
                    n00Var.o = f3;
                    n00Var.m = true;
                    t42Var.L1.setAlpha(f3);
                    h42 h42Var6 = t42Var.K1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(t42Var.K1, z32Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(n72Var, n72.i, n72Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(d93.f);
                    t42Var = this;
                    animatorSet2.addListener(new y32(t42Var, n00Var, pt0Var, h42Var6, (byte) 0));
                    t42Var.C2 = animatorSet2;
                    h42 h42Var7 = t42Var.K1;
                    z32Var.getClass();
                    z32Var.a(h42Var7, valueOf);
                    animatorSet2.start();
                } else {
                    h42Var5.setAlpha(f3);
                    pt0Var.run();
                    t42Var.u1();
                    t42Var.d.invalidate();
                }
            } else {
                int max = Math.max(t42Var.L1.getWidth(), t42Var.K1.getWidth());
                h42 h42Var8 = t42Var.L1;
                if (h42Var8 instanceof o92) {
                    h42Var8.setTranslationX(max);
                    h42 h42Var9 = t42Var.K1;
                    if ((h42Var9 instanceof ChatAttachAlertPhotoLayout) && (b92Var2 = ((ChatAttachAlertPhotoLayout) h42Var9).h0) != null) {
                        b92Var2.setVisibility(4);
                    }
                } else {
                    t42Var.K1.setTranslationX(-max);
                    h42 h42Var10 = t42Var.L1;
                    if (h42Var10 == chatAttachAlertPhotoLayout && (b92Var = ((ChatAttachAlertPhotoLayout) h42Var10).h0) != null) {
                        b92Var.setVisibility(0);
                    }
                }
                t42Var.L1.setAlpha(1.0f);
                t42Var.K1.setAlpha(1.0f);
                h42 h42Var11 = t42Var.K1;
                if (z) {
                    z32Var.getClass();
                    z32Var.a(h42Var11, valueOf);
                    t42Var.d.getViewTreeObserver().addOnPreDrawListener(new qi1(t42Var, h42Var, pt0Var, (byte) 1));
                } else {
                    h42Var11.D(1.0f);
                    t42Var.L1.D(1.0f);
                    t42Var.K1.u();
                    t42Var.L1.u();
                    t42Var.d.invalidate();
                    h42 h42Var12 = t42Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    z32Var.getClass();
                    z32Var.a(h42Var12, valueOf2);
                    pt0Var.run();
                }
            }
            a aVar = t42Var.j2;
            if (aVar != null) {
                boolean z5 = h42Var instanceof n52;
                if (z5) {
                    n52Var = (n52) h42Var;
                } else {
                    n52Var = null;
                }
                if (n52Var != null && n52Var.l0) {
                    int customActionBarColorKey = n52Var.getCustomActionBarColorKey();
                    krd krdVar = t42Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = ord.u0(customActionBarColorKey, krdVar);
                    } else {
                        customActionBarBackground = n52Var.getCustomActionBarBackground();
                    }
                    int i7 = customActionBarBackground;
                    boolean z6 = n52Var.o0;
                    t42Var.e1 = z6;
                    t42Var.p3 = i7;
                    t42Var.o3 = true;
                    iy0 iy0Var = new iy0();
                    if (z6) {
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    iy0Var.c(iy0Var.a, i2, krdVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    iy0Var.c(iy0Var.b, i3, krdVar);
                    aVar.updateColors();
                    iy0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (n4bVar != null) {
                        int a = iy0Var.a(ord.A6);
                        n4bVar.setTitleColor(a);
                        i = 0;
                        n4bVar.d0(a, false);
                        n4bVar.c0(iy0Var.a(ord.o8), false);
                        n4bVar.i0();
                    } else {
                        i = 0;
                    }
                    t42Var.L(i7);
                } else {
                    i = 0;
                    if (t42Var.o3) {
                        t42Var.o3 = false;
                        t42Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        t42Var.v1();
                        t42Var.B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = an.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = an.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final int f0() {
        zh7 zh7Var;
        xh7 xh7Var;
        e eVar = this.n1;
        if (!(eVar instanceof rx1) || (zh7Var = ((rx1) eVar).C5) == null || (xh7Var = zh7Var.b) == null) {
            return 0;
        }
        return xh7Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        t42 t42Var;
        if (this.v1 == null) {
            t42Var = this;
            oa2 oa2Var = new oa2(t42Var, getContext(), false, this.a, bool);
            t42Var.v1 = oa2Var;
            t42Var.I1[1] = oa2Var;
            oa2Var.setDelegate(new w22(t42Var, (byte) 18));
        } else {
            t42Var = this;
        }
        t42Var.e1(t42Var.v1, 9L, z);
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

    public final View[] g0() {
        n32 n32Var;
        n32 n32Var2;
        n32 n32Var3;
        ip ipVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr == null && (n32Var = this.P1) != null && (n32Var2 = this.T1) != null && (n32Var3 = this.E2) != null && (ipVar = this.L2) != null && (radialProgressView = this.J2) != null) {
            View[] viewArr2 = {n32Var, n32Var2, n32Var3, ipVar, radialProgressView};
            this.s3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        p42 p42Var = this.r3;
        int i3 = p42Var.c - i;
        if (i3 > 0) {
            h42 h42Var = this.K1;
            if (h42Var != null) {
                recyclerView = h42Var.getKeyboardList();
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
                p42Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<ssd> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            h42[] h42VarArr = this.I1;
            if (i < h42VarArr.length) {
                h42 h42Var = h42VarArr[i];
                if (h42Var != null && (themeDescriptions = h42Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new ssd(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.c5));
                return arrayList;
            }
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            return ((rx1) eVar).e;
        }
        return kq7.w1(this.Q2).O0(Long.valueOf(-this.d1));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.y3 = false;
        h42 h42Var = this.x3;
        if (h42Var != null) {
            this.x3 = null;
            h42Var.G();
        }
        h42 h42Var2 = this.K1;
        if (h42Var2 == null) {
            return;
        }
        this.x3 = h42Var2;
        p42 p42Var = this.r3;
        int i2 = p42Var.a;
        int i3 = this.e0;
        if (i3 < 0) {
            i3 = this.W.g;
        }
        this.z3 = Math.max(i2, Math.max(0, i3 - this.W.e));
        this.A3 = p42Var.a;
        this.B3 = z;
        if ((this.K1 instanceof n52) && !this.K2) {
            if (z) {
                i = 8;
            }
            this.E2.setVisibility(i);
        }
        this.x3.H(z);
    }

    public final float i0() {
        n32 n32Var = this.P1;
        float alpha = 1.0f - n32Var.getAlpha();
        return n32Var.getMeasuredHeight() - (alpha * (n32Var.getMeasuredHeight() - an.M(84.0f)));
    }

    public final void i1() {
        h42 h42Var;
        int i;
        int i2;
        if (this.Q1 != null && this.b2 != null && (h42Var = this.K1) != null) {
            boolean z = true;
            if (h42Var.getOwnEmojiPanelView() != null) {
                if (this.K1.q()) {
                    i2 = this.K1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                b14 j0 = j0();
                if (j0.e) {
                    i = j0.getEmojiPadding();
                } else {
                    i = 0;
                }
                if (j0.Q) {
                    this.t3 = true;
                }
                i2 = i;
            }
            d00 d00Var = this.K;
            if (i2 > 0) {
                this.t3 = false;
                if (d00Var.w != i2 || d00Var.s == 1 || this.u3) {
                    this.u3 = false;
                    d00Var.g(i2);
                    t0(r0());
                }
            } else if (d00Var.w != 0 && !this.u3) {
                this.u3 = true;
                if (!this.t3 || this.J) {
                    z = false;
                }
                d00Var.i(z);
            }
        }
    }

    public final b14 j0() {
        h42 h42Var;
        if (this.k1 && ((h42Var = this.K1) == this.s1 || h42Var == this.z1)) {
            return this.b2;
        }
        return this.Q1;
    }

    public final long k0() {
        e eVar = this.n1;
        if (eVar instanceof rx1) {
            return ((rx1) eVar).a();
        }
        return this.d1;
    }

    public final void k1(boolean z, boolean z2) {
        h42 h42Var;
        float f;
        int i;
        boolean z3;
        this.x0.a(z, z2);
        n72 n72Var = this.l2;
        if (z != n72Var.f) {
            n72Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            n32 n32Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                n32Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    if (this.k3) {
                        i = ord.ch;
                    } else {
                        i = ord.b5;
                    }
                    if (gr2.h(ord.u0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    an.q3(this, z3);
                } else {
                    an.q3(this, eVar.isLightStatusBar());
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
                animatorSet2.setDuration(Math.abs(f - n72Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                po poVar = n72.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(n72Var, poVar, f2));
                this.s2.playTogether(arrayList);
                this.s2.addListener(new a8((byte) 14, this, z));
                this.s2.setInterpolator(d93.g);
                this.s2.setDuration(220L);
                this.s2.start();
                return;
            }
            if (z && this.e2 && ((h42Var = this.K1) == null || h42Var.X())) {
                n32Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            n72Var.b(f2);
        }
    }

    public final int l0() {
        m32 m32Var;
        int N0 = N0() + an.M(7.0f);
        if (this.k1 && (m32Var = this.a2) != null && m32Var.getVisibility() == 0 && m32Var.getAlpha() > 0.0f) {
            return an.Y1(m32Var.getAlpha(), N0, m32Var.getMeasuredHeight() + an.M(11.0f) + an.M(1.0f) + m0());
        }
        return N0;
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        q32 q32Var = this.Q1;
        q32Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            h42 h42Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((h42Var == chatAttachAlertPhotoLayout || h42Var == this.z1) && this.k1) {
                m32 m32Var = this.a2;
                alpha = (m32Var.getAlpha() * m32Var.getMeasuredHeight()) + (m32Var.getY() - this.J4.getTop());
            } else {
                alpha = (-q32Var.getHeight()) - this.r3.a;
            }
            if (Math.abs(this.J4.getTranslationY() - alpha) > 0.5f) {
                this.J4.setTranslationY(alpha);
                this.J4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                }
            }
        }
        Q();
    }

    public final int m0() {
        return (an.M(6.0f) + (an.M(23.0f) + ((N0() / 2) - an.M(1.0f)))) - an.M(11.0f);
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t42.m1(int):void");
    }

    public final w4b n0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            w4b w4bVar = new w4b(getContext());
            this.n2 = w4bVar;
            this.d.addView(w4bVar, tzg.c(-1.0f, -1));
        }
        return this.n2;
    }

    public final void n1(float f) {
        b14 b14Var;
        j94 j94Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                b14Var = this.Q1;
            } else {
                b14Var = this.b2;
            }
            if (b14Var != null) {
                j94Var = b14Var.getEmojiView();
            } else {
                j94Var = null;
            }
            if (j94Var != null && j94Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.W.e) {
                    max = height - j94Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - j94Var.getTop());
                }
                if (j94Var.getTranslationY() != max) {
                    j94Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0(h42 h42Var) {
        int q0 = (q0() + h42Var.getButtonsHideOffset()) - an.M(13.0f);
        if (h42Var == this.s1) {
            return Math.min(q0, l0());
        }
        return q0;
    }

    public final void o1() {
        ka5 ka5Var = this.g1;
        if (ka5Var != null) {
            ka5Var.updateColors();
            ka5Var.invalidateSelf();
        }
        ka5 ka5Var2 = this.f1;
        if (ka5Var2 != null) {
            ka5Var2.updateColors();
            ka5Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i < arrayList.size()) {
                ((ka5) arrayList.get(i)).updateColors();
                ((ka5) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        n4b n4bVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.m2 || (n4bVar = this.k2) == null || !n4bVar.S()) {
            a aVar = this.j2;
            if (aVar.r0) {
                aVar.t(true);
            } else if (this.K1.s()) {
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
        e eVar = this.n1;
        if (eVar != null) {
            an.q3(this, eVar.isLightStatusBar());
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.K1.O(i)) {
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
        boolean o;
        int i;
        boolean z = this.k3;
        krd krdVar = this.a;
        if (z) {
            return ord.u0(ord.ch, krdVar);
        }
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
        }
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            yj6 yj6Var = (yj6) it.next();
            long longValue = ((Long) yj6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += yj6Var.c();
            }
        }
        float a = x0h.a(f, 0.0f, 1.0f);
        int u0 = ord.u0(ord.b5, krdVar);
        if (o) {
            i = ord.U6;
        } else {
            i = ord.c5;
        }
        return gr2.f(a, u0, ord.u0(i, krdVar));
    }

    public final void p1(h42 h42Var) {
        boolean z;
        n4b n4bVar;
        if (h42Var != null && !h42Var.a0()) {
            z = false;
        } else {
            z = true;
        }
        n72 n72Var = this.l2;
        if (n72Var != null && n72Var.h != z) {
            n72Var.h = z;
            n72Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (n4bVar = this.k2) != null) {
                n4bVar.x(false);
            }
            this.j2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t42.q():void");
    }

    public final int q0() {
        int i;
        m32 m32Var = this.a2;
        if (m32Var != null) {
            i = (int) (m32Var.getAlpha() * m32Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void q1(h42 h42Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        h42 h42Var2;
        if (h42Var != null && (currentItemTop = h42Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (h42Var == this.K1) {
                this.b4 = currentItemTop;
                RecyclerView recyclerView2 = this.H3;
                if (recyclerView2 != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView2.getScrollState() == 0))) {
                    this.H3 = null;
                    this.G3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h42Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int h = xr1.h(11.0f, i2, currentItemTop);
            h42 h42Var3 = this.K1;
            if (h42Var3 == h42Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((h42Var3 instanceof o92) || (this.L1 instanceof o92)) {
                Object obj = this.C2;
                if ((obj instanceof z8b) && ((z8b) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.i3.b;
            if (iArr[c] != h || z) {
                iArr[c] = h;
                this.d.invalidate();
            }
            if (i != 0 && h42Var == (h42Var2 = this.K1)) {
                if (h42Var2 != null) {
                    recyclerView = h42Var2.getKeyboardList();
                }
                if (recyclerView != null && recyclerView.getScrollState() != 0 && !k() && this.r3.c > r0()) {
                    g1(r0());
                }
            }
        }
    }

    public final int r0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return Math.max(i, this.K.w);
    }

    public final void r1(boolean z) {
        bv7 bv7Var;
        if (this.s1 != null && (bv7Var = this.u2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.j0();
            bv7Var.e = z2;
            if (!z) {
                bv7Var.f.a(z2);
            }
            bv7Var.invalidateSelf();
            D(true);
        }
    }

    public final float s0(n00 n00Var) {
        int N0 = N0();
        float M = N0 - ((N0 - an.M(46.0f)) / 2.0f);
        return Math.max(M, (n00Var.u - this.a2.getTop()) + an.V1(an.Y1(this.j4, an.M(13.0f), m0()) + an.M(9.0f), M - an.M(1.0f), this.j4));
    }

    public final void s1(boolean z) {
        h42 h42Var = this.s1;
        if (z) {
            if (!this.Q0) {
                return;
            }
            if (this.z1 == null) {
                Context context = getContext();
                krd krdVar = this.C0;
                if (krdVar == null) {
                    krdVar = this.a;
                }
                ?? h42Var2 = new h42(this, krdVar, context);
                h42Var2.S = 0.0f;
                h42Var2.T = 0.0f;
                h42Var2.U = 0.0f;
                h42Var2.V = 0.0f;
                h42Var2.W = 0.0f;
                h42Var2.a0 = 0.0f;
                h42Var2.b0 = null;
                h42Var2.c0 = false;
                h42Var2.e0 = 0.0f;
                h42Var2.i0 = false;
                h42Var2.k0 = Integer.MIN_VALUE;
                h42Var2.l0 = false;
                t42 t42Var = h42Var2.d;
                h42Var2.m0 = !t42Var.o();
                h42Var2.M = krdVar;
                h42Var2.n = true;
                h42Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                h42Var2.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = ord.d5;
                krd krdVar2 = h42Var2.c;
                qsd.X(textView, i, krdVar2);
                textView.setText(qo6.M0(2131753911, null));
                textView.setTypeface(an.o());
                textView.setCompoundDrawablePadding(an.M(4.0f));
                textView.setPadding(0, 0, an.M(10.0f), 0);
                textView.setAlpha(0.0f);
                cw cwVar = new cw(h42Var2, context, krdVar2, (byte) 10);
                h42Var2.N = cwVar;
                cwVar.setAdapter(new jt(h42Var2, (byte) 3));
                xh6 xh6Var = new xh6(1, false);
                h42Var2.O = xh6Var;
                cwVar.setLayoutManager(xh6Var);
                cwVar.setClipChildren(false);
                cwVar.setClipToPadding(false);
                cwVar.setOverScrollMode(2);
                cwVar.setVerticalScrollBarEnabled(false);
                n92 n92Var = new n92(h42Var2, context);
                h42Var2.P = n92Var;
                n92Var.setClipToPadding(true);
                n92Var.setClipChildren(true);
                h42Var2.addView(cwVar, tzg.c(-1.0f, -1));
                h42Var2.setBlur3Capture(cwVar);
                h42Var2.h0 = t42Var.s1;
                n92Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = h42Var2.h0;
                n92Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                n92Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                n92Var.c();
                UndoView undoView = new UndoView(context, null, false, t42Var.C0);
                h42Var2.Q = undoView;
                undoView.setEnterOffsetMargin(an.M(32.0f));
                h42Var2.addView(undoView, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                h42Var2.f0 = context.getResources().getDrawable(2131232580);
                this.z1 = h42Var2;
                h42Var2.bringToFront();
            }
            h42 h42Var3 = this.K1;
            o92 o92Var = this.z1;
            if (h42Var3 != o92Var) {
                h42Var = o92Var;
            }
            d1(h42Var);
            return;
        }
        d1(h42Var);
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

    public final void t0(int i) {
        p42 p42Var = this.r3;
        if (i > p42Var.c) {
            p42Var.c = i;
            c42 c42Var = this.d;
            if (c42Var != null) {
                c42Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        h42 h42Var = this.K1;
        if (h42Var != null && this.l2 != null && this.b4 != Integer.MAX_VALUE && !this.i3.m) {
            h42 h42Var2 = this.L1;
            if (h42Var2 == null || (!(h42Var instanceof o92) && !(h42Var2 instanceof o92))) {
                this.c4 = q0();
                if (this.H3 == null) {
                    if (de9.f(13.0f, q0(), this.b4) > this.K1.getButtonsHideOffset()) {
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
        View view;
        b14 j0;
        this.O3 = true;
        I();
        c42 c42Var = this.d;
        if (c42Var != null) {
            view = c42Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.J) {
            j(view);
        }
        h42 h42Var = this.K1;
        if ((h42Var == null || !h42Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        m32 m32Var = this.a2;
        if (m32Var == null) {
            return;
        }
        m32Var.setTranslationY(s0(this.i3));
        if (this.k1) {
            l1();
        }
        Q();
    }

    public final void v0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t42.v0():void");
    }

    public final void v1() {
        int i;
        int i2;
        n4b n4bVar = this.k2;
        if (n4bVar == null) {
            return;
        }
        boolean z = this.k3;
        if (z) {
            i = ord.Qg;
        } else {
            i = ord.d5;
        }
        krd krdVar = this.a;
        int u0 = ord.u0(i, krdVar);
        n4bVar.setTitleColor(u0);
        n4bVar.d0(u0, false);
        if (z) {
            i2 = ord.Rg;
        } else {
            i2 = ord.C5;
        }
        n4bVar.c0(ord.u0(i2, krdVar), false);
        n4bVar.updateColors();
    }

    public final boolean w0() {
        if (this.k1) {
            h42 h42Var = this.K1;
            if (h42Var == this.s1 || h42Var == this.z1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void w1() {
        u1();
        this.B2.invalidate();
        this.a2.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.m0();
        }
        l1();
        Q();
    }

    public final boolean x0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        if (i > an.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final boolean y0(View view) {
        h42 h42Var = this.K1;
        if (r0() > this.W.e && this.L1 == null && H(h42Var) && h42Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public t42(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
