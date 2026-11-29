package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public class o22 extends my0 implements kp7, hy0, v94 {
    public static final int G4 = 0;
    public boolean A1;
    public final l12 A2;
    public boolean A3;
    public boolean A4;
    public boolean B1;
    public final q12 B2;
    public final jo B3;
    public nc1 B4;
    public int C1;
    public final ImageView C2;
    public float C3;
    public final as3 C4;
    public c D1;
    public final int[] D2;
    public int D3;
    public final h15 D4;
    public int E1;
    public final l12 E2;
    public s67 E3;
    public final lm0 E4;
    public int F1;
    public final v12 F2;
    public boolean F3;
    public final ms0 F4;
    public boolean G1;
    public final TextPaint G2;
    public final int G3;
    public boolean H1;
    public final RectF H2;
    public boolean H3;
    public boolean I1;
    public final Paint I2;
    public boolean I3;
    public boolean J1;
    public AnimatorSet J2;
    public boolean J3;
    public sp5 K1;
    public long K2;
    public boolean K3;
    public boolean L1;
    public final m12 L2;
    public boolean L3;
    public final o18 M1;
    public final s12 M2;
    public boolean M3;
    public z82 N1;
    public byte N2;
    public boolean N3;
    public up5 O1;
    public yg0 O2;
    public boolean O3;
    public boolean P1;
    public boolean P2;
    public int P3;
    public boolean Q1;
    public boolean Q2;
    public boolean Q3;
    public l42 R1;
    public boolean R2;
    public boolean R3;
    public v22 S1;
    public final float S2;
    public float S3;
    public long T1;
    public long T2;
    public float T3;
    public boolean U1;
    public final x20 U2;
    public ValueAnimator U3;
    public final rm0 V1;
    public AnimatorSet V2;
    public int V3;
    public boolean W1;
    public AnimatorSet W2;
    public m22 W3;
    public float X1;
    public final r7 X2;
    public r72 X3;
    public final z12 Y1;
    public final rj7 Y2;
    public final int[] Y3;
    public final e Z1;
    public final r7 Z2;
    public int Z3;
    public final boolean a2;
    public ei5 a3;
    public float a4;
    public py1 b2;
    public final r7 b3;
    public float b4;
    public boolean c2;
    public final t8 c3;
    public boolean c4;
    public final ChatAttachAlertPhotoLayout d2;
    public float d3;
    public float d4;
    public c42 e2;
    public float e3;
    public final boolean e4;
    public y22 f2;
    public final l12 f3;
    public boolean f4;
    public d82 g2;
    public final TextView g3;
    public final ArrayList g4;
    public d82 h2;
    public final r7 h3;
    public final Rect h4;
    public t52 i2;
    public final LinearLayout i3;
    public float i4;
    public v42 j2;
    public final ImageView j3;
    public boolean j4;
    public f72 k2;
    public final LinearLayout k3;
    public int k4;
    public final fn0 l1;
    public n32 l2;
    public final TextView l3;
    public final z12 l4;
    public final fn0 m1;
    public i82 m2;
    public float m3;
    public qsa m4;
    public final fn0 n1;
    public w42 n2;
    public boolean n3;
    public AnimatorSet n4;
    public final fn0 o1;
    public w42 o2;
    public final b22 o3;
    public int o4;
    public final fn0 p1;
    public y82 p2;
    public boolean p3;
    public int p4;
    public final fn0 q1;
    public i52 q2;
    public Object q3;
    public boolean q4;
    public final pd9 r1;
    public boolean r2;
    public boolean r3;
    public boolean r4;
    public xv1 s1;
    public float s2;
    public final i02 s3;
    public boolean s4;
    public final jo t1;
    public final g22[] t2;
    public final o12 t3;
    public s52 t4;
    public final jo u1;
    public final LongSparseArray u2;
    public final l12 u3;
    public boolean u4;
    public final ImageView v1;
    public g22 v2;
    public final n12 v3;
    public boolean v4;
    public final id w1;
    public g22 w2;
    public final v66 w3;
    public File w4;
    public final ImageView x1;
    public final jm0 x2;
    public final l22 x3;
    public double[] x4;
    public final id y1;
    public final jm0 y2;
    public boolean y3;
    public boolean y4;
    public boolean z1;
    public final p12 z2;
    public final RadialProgressView z3;
    public boolean z4;

    public o22(Context context, e eVar, boolean z, boolean z2, boolean z3, final wqb wqbVar) {
        super(1, wqbVar, context, false);
        lm0 lm0Var;
        lm0 lm0Var2;
        boolean z4;
        r7 r7Var;
        t8 t8Var;
        float f;
        int i;
        int L;
        r53 r53Var = r53.h;
        this.l1 = new fn0(0, this, r53Var, 380L, false);
        this.m1 = new fn0(1, this, r53Var, 380L, false);
        this.n1 = new fn0(2, this, r53Var, 380L, false);
        this.o1 = new fn0(3, this, r53Var, 380L, false);
        this.p1 = new fn0(4, this, r53Var, 380L, true);
        this.q1 = new fn0(5, this, r53Var, 320L, false);
        pd9 pd9Var = new pd9(new w02(this, (byte) 1), r53Var, 380L);
        this.r1 = pd9Var;
        this.G1 = false;
        this.H1 = false;
        this.I1 = false;
        this.J1 = false;
        this.X1 = 0.0f;
        this.Y1 = new z12(this, (byte) 0);
        this.c2 = false;
        g22[] g22VarArr = new g22[12];
        this.t2 = g22VarArr;
        this.u2 = new LongSparseArray();
        this.D2 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.G2 = textPaint;
        this.H2 = new RectF();
        this.I2 = new Paint(1);
        this.R2 = true;
        this.S2 = 1.0f;
        this.y3 = false;
        this.A3 = false;
        int i2 = aec.t0;
        this.G3 = i2;
        this.H3 = true;
        this.I3 = true;
        this.J3 = true;
        this.K3 = true;
        this.L3 = true;
        this.M3 = true;
        this.N3 = true;
        this.P3 = -1;
        this.Q3 = true;
        this.V3 = hm.L(85.0f);
        this.Y3 = new int[2];
        new Paint(1);
        this.f4 = false;
        ArrayList arrayList = new ArrayList();
        this.g4 = arrayList;
        Rect rect = new Rect();
        this.h4 = rect;
        this.l4 = new z12(this, (byte) 1);
        this.r4 = true;
        this.s4 = false;
        this.z4 = false;
        this.A4 = false;
        this.y = true;
        h15 h15Var = new h15();
        this.D4 = h15Var;
        h15Var.a(brb.v0(brb.d6, this.J0));
        this.X0.E.add(new m05(h15Var, new w02(this, (byte) 3)));
        if (Build.VERSION.SDK_INT >= 31 && rha.f()) {
            as3 as3Var = new as3(false);
            this.C4 = as3Var;
            this.X0.a(as3Var);
            k15 k15Var = new k15(h15Var);
            k15Var.f = h15Var;
            k15Var.d = as3Var;
            k15Var.e = -2;
            k15 k15Var2 = new k15(null);
            k15Var2.f = h15Var;
            k15Var2.d = as3Var;
            k15Var2.e = -3;
            lm0Var = new lm0(k15Var, k15Var, k15Var);
            this.E4 = lm0Var;
            lm0Var.k = true;
            if (ga6.e(262144)) {
                L = hm.L(8.0f);
            } else {
                L = hm.L(48.0f);
            }
            lm0Var.d = L;
            lm0Var.e = L;
            lm0Var2 = new lm0(k15Var2, k15Var2, k15Var2);
            lm0Var2.k = true;
            int L2 = hm.L(48.0f);
            lm0Var2.d = L2;
            lm0Var2.e = L2;
        } else {
            this.C4 = null;
            lm0Var = new lm0(h15Var, h15Var, h15Var);
            this.E4 = lm0Var;
            lm0Var2 = new lm0(h15Var, h15Var, h15Var);
        }
        lm0 lm0Var3 = lm0Var;
        lm0 lm0Var4 = new lm0(h15Var, h15Var, h15Var);
        this.F4 = new ms0(this, (byte) 3);
        this.e4 = z;
        if ((eVar instanceof zv1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.a2 = z4;
        this.l0 = new OvershootInterpolator(0.7f);
        this.Z1 = eVar;
        this.G = true;
        this.z0 = this;
        op7.f(i2).b(this, op7.T0);
        op7.f(i2).b(this, op7.Z4);
        op7.f(i2).b(this, op7.i5);
        op7.f(i2).b(this, op7.F1);
        arrayList.add(rect);
        b22 b22Var = new b22(this, context);
        this.o3 = b22Var;
        b22Var.setDelegate(new c22(this));
        this.b = b22Var;
        b22Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.setPadding(i3, 0, i3, 0);
        x20 x20Var = new x20(this, context, wqbVar, (byte) 1);
        this.U2 = x20Var;
        x20Var.d1 = true;
        x20Var.setForcedMenuWidth(hm.L(46.0f));
        x20Var.setBackButtonDrawable(new ge0(false));
        int i4 = brb.j5;
        asb.l(x20Var, 1, i4, wqbVar);
        int i5 = brb.I5;
        asb.l(x20Var, 3, i5, wqbVar);
        asb.l(x20Var, 5, i4, wqbVar);
        x20Var.setOccupyStatusBar(true);
        x20Var.setAlpha(0.0f);
        x20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 23));
        lm0 lm0Var5 = lm0Var2;
        r7 r7Var2 = new r7(context, null, 0, brb.v0(i4, this.J0), false, wqbVar);
        this.X2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131231248);
        r7Var2.setContentDescription(nd6.M0(2131754834, null));
        r7Var2.setVisibility(4);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setSubMenuOpenSide(2);
        r7Var2.setDelegate(new w02(this, (byte) 9));
        r7Var2.setAdditionalYOffset(hm.L(72.0f));
        r7Var2.setTranslationX(hm.L(1.0f));
        hg0 f0 = brb.f0(brb.v0(i5, this.J0), 6, -1);
        wrb M = asb.M(i5);
        r7Var2.setBackground(f0);
        asb.j(r7Var2, f0, null, M, wqbVar);
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var3 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i6 = 2131748554;
                            } else {
                                i6 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i6, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var3.getWidth() / 2.0f) + r7Var3.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        r7 r7Var3 = new r7(context, null, 0, brb.v0(i4, this.J0), false, wqbVar);
        this.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        rj7 rj7Var = new rj7();
        this.Y2 = rj7Var;
        r7Var3.setIcon(rj7Var);
        r7Var3.setContentDescription(nd6.M0(2131754834, null));
        r7Var3.setVisibility(8);
        r7Var3.setAlpha(0.0f);
        r7Var3.setScaleX(0.6f);
        r7Var3.setScaleY(0.6f);
        r7Var3.setAdditionalYOffset(hm.L(72.0f));
        r7Var3.setTranslationX(-hm.L(3.0f));
        hg0 f02 = brb.f0(brb.v0(i5, this.J0), 6, -1);
        wrb M2 = asb.M(i5);
        r7Var3.setBackground(f02);
        asb.j(r7Var3, f02, null, M2, wqbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var32 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i6 = 2131748554;
                            } else {
                                i6 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i6, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        t8 t8Var2 = new t8(this, context);
        asb.X(t8Var2, brb.Ji, wqbVar);
        t8Var2.setText(nd6.M0(2131751686, null));
        t8Var2.setTypeface(hm.o());
        t8Var2.setTextSize(1, 14.0f);
        t8Var2.setVisibility(4);
        t8Var2.setAlpha(0.0f);
        t8Var2.setGravity(17);
        t8Var2.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        t8Var2.setTranslationX(-hm.L(12.0f));
        t8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var32 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i6 = 2131748554;
                            } else {
                                i6 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i6, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        s1f.a(t8Var2);
        this.c3 = t8Var2;
        H1();
        if (eVar != null) {
            r7Var = r7Var3;
            t8Var = t8Var2;
            f = 14.0f;
            r7 r7Var4 = new r7(context, null, 0, brb.v0(i4, this.J0), false, wqbVar);
            this.b3 = r7Var4;
            r7Var4.setLongClickEnabled(false);
            r7Var4.setIcon(2131232503);
            r7Var4.setContentDescription(nd6.M0(2131745532, null));
            r7Var4.setVisibility(4);
            r7Var4.setAlpha(0.0f);
            r7Var4.setTranslationX(-hm.L(42.0f));
            hg0 f03 = brb.f0(brb.v0(i5, this.J0), 6, -1);
            wrb M3 = asb.M(i5);
            r7Var4.setBackground(f03);
            asb.j(r7Var4, f03, null, M3, wqbVar);
            r7Var4.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            r7Var = r7Var3;
            t8Var = t8Var2;
            f = 14.0f;
        }
        r7 r7Var5 = new r7(context, null, 0, brb.v0(i4, this.J0), false, wqbVar);
        this.h3 = r7Var5;
        r7Var5.setLongClickEnabled(false);
        r7Var5.setIcon(2131231248);
        r7Var5.setContentDescription(nd6.M0(2131754834, null));
        r7Var5.setVisibility(8);
        hg0 f04 = brb.f0(brb.v0(i5, this.J0), 3, -1);
        wrb M4 = asb.M(i5);
        r7Var5.setBackground(f04);
        asb.j(r7Var5, f04, null, M4, wqbVar);
        r7Var5.e(1, 2131232050, nd6.M0(2131744502, null)).setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zv1 zv1Var;
                byte b = r3;
                wqb wqbVar2 = wqbVar;
                final o22 o22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b) {
                    case 0:
                        q12 q12Var = o22Var.B2;
                        if (q12Var != null) {
                            ye7.f1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(o22Var.getContext(), wqbVar2);
                            b1Var.q1(q12Var.getText());
                            b1Var.e2 = new rfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    o22 o22Var2 = o22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            q12 q12Var2 = o22Var2.B2;
                                            q12Var2.setText(charSequence);
                                            q12Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            s12 s12Var = o22Var2.M2;
                                            s12Var.setText(charSequence);
                                            s12Var.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = o22Var.T1;
                            if (o22Var.E3 == null) {
                                z6 = false;
                            }
                            b1Var.o1(j, z6, new d12(o22Var, (byte) 0));
                            b1Var.show();
                            return;
                        }
                        return;
                    case 1:
                        s12 s12Var = o22Var.M2;
                        if (s12Var != null) {
                            ye7.f1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(o22Var.getContext(), wqbVar2);
                            b1Var2.q1(s12Var.getText());
                            b1Var2.e2 = new rfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    o22 o22Var2 = o22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            q12 q12Var2 = o22Var2.B2;
                                            q12Var2.setText(charSequence);
                                            q12Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            s12 s12Var2 = o22Var2.M2;
                                            s12Var2.setText(charSequence);
                                            s12Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = o22Var.T1;
                            if (o22Var.E3 != null) {
                                z5 = true;
                            }
                            b1Var2.o1(j2, z5, new d12(o22Var, (byte) 1));
                            b1Var2.show();
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = o22Var.Z1;
                        r0.T1(null, eVar2, wqbVar2);
                        PhotoViewer.r0().U1(o22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i6 = o22Var.P3;
                        boolean z7 = o22Var.Q3;
                        r02.h = i6;
                        r02.n = z7;
                        if (!o22Var.W3.J()) {
                            hm.t1(eVar2.getFragmentView().findFocus());
                            hm.t1(o22Var.c.findFocus());
                        }
                        File w = zab.w(o22Var.G3, "webp");
                        Point point = hm.q;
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
                            fd4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        lq6 lq6Var = new lq6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(lq6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        f22 f22Var = new f22(o22Var, lq6Var);
                        if (eVar2 instanceof zv1) {
                            zv1Var = (zv1) eVar2;
                        } else {
                            zv1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, f22Var, zv1Var);
                        if (o22Var.A1) {
                            PhotoViewer.r0().U(null, null, true, o22Var.D1);
                            return;
                        }
                        return;
                }
            }
        });
        r7Var5.setMenuYOffset(hm.L(-12.0f));
        r7Var5.setAdditionalXOffset(hm.L(12.0f));
        r7Var5.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var32 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i6 = 2131748554;
                            } else {
                                i6 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i6, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        l12 l12Var = new l12(this, context, (byte) 0);
        this.f3 = l12Var;
        l12Var.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var32 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i6 = 2131748554;
                            } else {
                                i6 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i6, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        l12Var.setAlpha(0.0f);
        l12Var.setVisibility(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.i3 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.g3 = textView;
        te4.w(textView, i4, wqbVar, 1, 16.0f);
        textView.setGravity(19);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, dve.r(-2, -2, 16));
        ImageView imageView = new ImageView(context);
        this.j3 = imageView;
        Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.x(imageView, mutate, i4, wqbVar, mode);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        linearLayout.addView(imageView, dve.t(-2, -2, 16, 4, 1, 0, 0));
        linearLayout.setAlpha(1.0f);
        l12Var.addView(linearLayout, dve.c(-1.0f, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.k3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView2 = new ImageView(context);
        Drawable mutate2 = getContext().getResources().getDrawable(2131230875).mutate();
        asb.x(imageView2, mutate2, i4, wqbVar, mode);
        imageView2.setImageDrawable(mutate2);
        linearLayout2.addView(imageView2, dve.t(-2, -2, 16, 0, 1, 4, 0));
        TextView textView2 = new TextView(context);
        this.l3 = textView2;
        te4.w(textView2, i4, wqbVar, 1, 16.0f);
        mk9.q(textView2, 19, "AttachMediaPreview", 2131753919);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.addView(textView2, dve.r(-2, -2, 16));
        l12Var.addView(linearLayout2, dve.c(-1.0f, -2));
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, wqbVar);
        this.d2 = chatAttachAlertPhotoLayout;
        g22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.v2 = chatAttachAlertPhotoLayout;
        this.T2 = 1L;
        this.b.addView(chatAttachAlertPhotoLayout, dve.c(-1.0f, -1));
        i02 i02Var = new i02(context);
        this.s3 = i02Var;
        i02Var.setup(lm0Var4);
        i02Var.setFadeTopAlpha(0);
        i02Var.setFadeHeightTop(hm.L(48.0f));
        i02Var.setFadeHeightBottom(hm.L(48.0f));
        i02Var.setFadeZoneTop(hm.L(5.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hm.m);
        this.b.addView(i02Var, dve.g());
        this.b.addView(l12Var, dve.d(-1, -2.0f, 51, 23.0f, 0.0f, 21.0f, 0.0f));
        m12 m12Var = new m12(context);
        this.L2 = m12Var;
        this.b.addView(m12Var, dve.e(-1, -2, 55));
        this.b.addView(x20Var, dve.c(-2.0f, -1));
        this.b.addView(r7Var2, dve.e(48, 48, 53));
        this.b.addView(r7Var, dve.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
        r7 r7Var6 = this.b3;
        if (r7Var6 != null) {
            this.b.addView(r7Var6, dve.e(48, 48, 53));
        }
        l12Var.addView(r7Var5, dve.d(32, 32.0f, 21, 0.0f, 0.0f, 0.0f, 8.0f));
        this.b.addView(t8Var, dve.e(-2, 48, 53));
        l12 l12Var2 = new l12(this, context, (byte) 1);
        this.u3 = l12Var2;
        n12 n12Var = new n12(context, (byte) 0);
        this.v3 = n12Var;
        n12Var.setClipChildren(true);
        n12Var.setClipToPadding(false);
        l22 l22Var = new l22(this, context);
        this.x3 = l22Var;
        n12Var.setAdapter(l22Var);
        v66 v66Var = new v66(0, false);
        this.w3 = v66Var;
        n12Var.setLayoutManager(v66Var);
        n12Var.setVerticalScrollBarEnabled(false);
        n12Var.setHorizontalScrollBarEnabled(false);
        n12Var.setItemAnimator(null);
        n12Var.setLayoutAnimation(null);
        asb.l(n12Var, 21, brb.A5, wqbVar);
        n12Var.z2 = true;
        n12Var.setOverScrollMode(2);
        o05 o05Var = this.X0;
        lm0Var3.j = o05Var;
        lm0Var5.j = o05Var;
        lm0Var4.j = o05Var;
        o12 o12Var = new o12(this, context, (byte) 0);
        this.t3 = o12Var;
        rm0 rm0Var = new rm0(lm0Var4.c(o12Var, null, false));
        this.V1 = rm0Var;
        if (rha.f()) {
            ga6.e(262144);
        }
        rm0Var.b(hm.L(72.0f), true);
        this.b.addView(o12Var, dve.g());
        jm0 c = lm0Var3.c(l12Var2, swd.g(wqbVar), false);
        c.s(hm.L(28.0f));
        c.r(hm.L(7.0f));
        l12Var2.setBackground(c);
        n12Var.setPadding(hm.L(11.0f), hm.L(11.0f), hm.L(11.0f), hm.L(11.0f));
        n12Var.setClipToOutline(true);
        yj yjVar = blc.a;
        n12Var.setOutlineProvider(new zkc(hm.L(11.0f), hm.L(28.0f)));
        n12Var.setImportantForAccessibility(1);
        l12Var2.addView(n12Var, dve.g());
        this.b.addView(l12Var2, dve.e(-1, 70, 81));
        n12Var.setOnItemClickListener(new l0(this, wqbVar, (byte) 8));
        n12Var.setOnItemLongClickListener(new w02(this, (byte) 2));
        jo joVar = new jo(context, true, false, true);
        this.B3 = joVar;
        joVar.setVisibility(8);
        joVar.setAlpha(0.0f);
        joVar.setGravity(17);
        joVar.setTypeface(hm.o());
        int L3 = hm.L(16.0f);
        joVar.setPadding(L3, 0, L3, 0);
        joVar.setTextSize(hm.L(f));
        joVar.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o22Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i7);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout2.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var32 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i6 = 2131748554;
                            } else {
                                i6 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i6, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        this.b.addView(joVar, dve.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.z3 = radialProgressView;
        radialProgressView.setSize(hm.L(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.b.addView(radialProgressView, dve.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView3 = new ImageView(context);
        this.C2 = imageView3;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        int i6 = brb.z6;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        asb.s(imageView3, i6, wqbVar, mode2);
        imageView3.setImageResource(2131231843);
        imageView3.setVisibility(8);
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i62;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o22Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i7);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout2.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var32 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i62 = 2131748554;
                            } else {
                                i62 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i62, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        l12 l12Var3 = new l12(this, context, (byte) 2);
        this.A2 = l12Var3;
        p12 p12Var = new p12(this, context);
        this.z2 = p12Var;
        l12Var3.addView(p12Var, dve.e(-1, -1, 119));
        jm0 c2 = lm0Var5.c(b22Var, swd.n(wqbVar), false);
        this.x2 = c2;
        c2.U = true;
        c2.t(hm.L(29.0f), hm.L(29.0f), 0.0f, 0.0f);
        c2.v(hm.L(32.0f));
        c2.S.g = 0.4f;
        c2.o();
        jm0 c3 = lm0Var3.c(p12Var, swd.n(wqbVar), false);
        this.y2 = c3;
        c3.s(hm.L(22.0f));
        c3.r(hm.L(7.0f));
        p12Var.setPadding(hm.L(7.0f), hm.L(5.0f), hm.L(7.0f), hm.L(5.0f));
        l12Var3.setWillNotDraw(false);
        l12Var3.setVisibility(4);
        l12Var3.setAlpha(0.0f);
        this.b.addView(l12Var3, dve.e(-1, -2, 83));
        l12Var3.setOnTouchListener(new a12((byte) 0));
        jo joVar2 = new jo(context, false, false, false);
        this.t1 = joVar2;
        joVar2.setAllowCancel(true);
        joVar2.setScaleProperty(0.6f);
        joVar2.setVisibility(8);
        joVar2.setTextSize(hm.L(15.0f));
        int i7 = brb.y6;
        asb.U(joVar2, i7, wqbVar);
        joVar2.setTypeface(hm.o());
        joVar2.setGravity(17);
        p12Var.addView(joVar2, dve.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView4 = new ImageView(context);
        this.v1 = imageView4;
        id idVar = new id(context);
        this.w1 = idVar;
        imageView4.setImageDrawable(idVar);
        imageView4.setScaleType(scaleType);
        int i8 = brb.Nl;
        asb.s(imageView4, i8, wqbVar, mode);
        int i9 = brb.i6;
        hg0 f05 = brb.f0(brb.v0(i9, this.J0), 1, hm.L(16.0f));
        wrb M5 = asb.M(i9);
        imageView4.setBackground(f05);
        asb.j(imageView4, f05, null, M5, wqbVar);
        p12Var.addView(imageView4, dve.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(nd6.M0(2131755003, null));
        s1f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zv1 zv1Var;
                byte b = r3;
                wqb wqbVar2 = wqbVar;
                final o22 o22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b) {
                    case 0:
                        q12 q12Var = o22Var.B2;
                        if (q12Var != null) {
                            ye7.f1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(o22Var.getContext(), wqbVar2);
                            b1Var.q1(q12Var.getText());
                            b1Var.e2 = new rfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    o22 o22Var2 = o22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            q12 q12Var2 = o22Var2.B2;
                                            q12Var2.setText(charSequence);
                                            q12Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            s12 s12Var2 = o22Var2.M2;
                                            s12Var2.setText(charSequence);
                                            s12Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = o22Var.T1;
                            if (o22Var.E3 == null) {
                                z6 = false;
                            }
                            b1Var.o1(j, z6, new d12(o22Var, (byte) 0));
                            b1Var.show();
                            return;
                        }
                        return;
                    case 1:
                        s12 s12Var = o22Var.M2;
                        if (s12Var != null) {
                            ye7.f1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(o22Var.getContext(), wqbVar2);
                            b1Var2.q1(s12Var.getText());
                            b1Var2.e2 = new rfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    o22 o22Var2 = o22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            q12 q12Var2 = o22Var2.B2;
                                            q12Var2.setText(charSequence);
                                            q12Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            s12 s12Var2 = o22Var2.M2;
                                            s12Var2.setText(charSequence);
                                            s12Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = o22Var.T1;
                            if (o22Var.E3 != null) {
                                z5 = true;
                            }
                            b1Var2.o1(j2, z5, new d12(o22Var, (byte) 1));
                            b1Var2.show();
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = o22Var.Z1;
                        r0.T1(null, eVar2, wqbVar2);
                        PhotoViewer.r0().U1(o22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = o22Var.P3;
                        boolean z7 = o22Var.Q3;
                        r02.h = i62;
                        r02.n = z7;
                        if (!o22Var.W3.J()) {
                            hm.t1(eVar2.getFragmentView().findFocus());
                            hm.t1(o22Var.c.findFocus());
                        }
                        File w = zab.w(o22Var.G3, "webp");
                        Point point = hm.q;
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
                            fd4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        lq6 lq6Var = new lq6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(lq6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        f22 f22Var = new f22(o22Var, lq6Var);
                        if (eVar2 instanceof zv1) {
                            zv1Var = (zv1) eVar2;
                        } else {
                            zv1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, f22Var, zv1Var);
                        if (o22Var.A1) {
                            PhotoViewer.r0().U(null, null, true, o22Var.D1);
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
        this.E1 = ye7.t1(aec.t0).I0();
        q12 q12Var = new q12(this, context, b22Var, wqbVar);
        this.B2 = q12Var;
        q12Var.K = true;
        q12Var.setHint(nd6.M0(2131754447, "AddCaption"));
        q12Var.s();
        q12Var.getEditText().setLayoutParams(dve.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        q12Var.getEditText().addTextChangedListener(new r12(this, (byte) 0));
        p12Var.addView(q12Var, dve.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        p12Var.setClipChildren(false);
        l12Var3.setClipChildren(false);
        q12Var.setClipChildren(false);
        m12Var.setPadding(hm.L(10.0f), hm.L(2.0f), hm.L(10.0f), hm.L(10.0f));
        m12Var.setWillNotDraw(false);
        s12 s12Var = new s12(this, context, b22Var, wqbVar);
        this.M2 = s12Var;
        s12Var.K = true;
        s12Var.getEditText().addTextChangedListener(new u12(this, eVar));
        s12Var.getEditText().setPadding(0, hm.L(9.0f), 0, hm.L(9.0f));
        s12Var.getEditText().setLayoutParams(dve.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        s12Var.getEditText().setTextSize(1, 17.0f);
        s12Var.getEmojiButton().setLayoutParams(dve.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        s12Var.setHint(nd6.M0(2131754447, "AddCaption"));
        m12Var.addView(s12Var, dve.e(-1, -2, 119));
        m12Var.setAlpha(0.0f);
        m12Var.setVisibility(8);
        q12Var.addView(imageView3, dve.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        jm0 c4 = lm0Var3.c(m12Var, swd.n(wqbVar), false);
        c4.s(hm.L(22.0f));
        c4.r(hm.L(7.0f));
        m12Var.setBackground(c4);
        m12Var.setPadding(hm.L(11.0f), hm.L(9.0f), hm.L(11.0f), hm.L(9.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.u1 = joVar3;
        joVar3.setScaleProperty(0.6f);
        joVar3.setVisibility(8);
        joVar3.setTextSize(hm.L(15.0f));
        asb.U(joVar3, i7, wqbVar);
        joVar3.setTypeface(hm.o());
        joVar3.setGravity(17);
        joVar3.setAllowCancel(true);
        m12Var.addView(joVar3, dve.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView5 = new ImageView(context);
        imageView5.setScaleType(scaleType);
        imageView5.setImageResource(2131231844);
        asb.s(imageView5, brb.Oe, wqbVar, mode2);
        s12Var.addView(imageView5, dve.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView5.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i62;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o22Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.F.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i72);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout2.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var32 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i62 = 2131748554;
                            } else {
                                i62 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i62, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        ImageView imageView6 = new ImageView(context);
        this.x1 = imageView6;
        id idVar2 = new id(context);
        this.y1 = idVar2;
        imageView6.setImageDrawable(idVar2);
        imageView6.setScaleType(scaleType);
        asb.s(imageView6, i8, wqbVar, mode);
        hg0 f06 = brb.f0(brb.v0(i9, this.J0), 1, hm.L(16.0f));
        wrb M6 = asb.M(i9);
        imageView6.setBackground(f06);
        asb.j(imageView6, f06, null, M6, wqbVar);
        m12Var.addView(imageView6, dve.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView6.setContentDescription(nd6.M0(2131755003, null));
        s1f.a(imageView6);
        imageView6.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zv1 zv1Var;
                byte b = r3;
                wqb wqbVar2 = wqbVar;
                final o22 o22Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b) {
                    case 0:
                        q12 q12Var2 = o22Var.B2;
                        if (q12Var2 != null) {
                            ye7.f1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(o22Var.getContext(), wqbVar2);
                            b1Var.q1(q12Var2.getText());
                            b1Var.e2 = new rfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    o22 o22Var2 = o22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            q12 q12Var22 = o22Var2.B2;
                                            q12Var22.setText(charSequence);
                                            q12Var22.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            s12 s12Var2 = o22Var2.M2;
                                            s12Var2.setText(charSequence);
                                            s12Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = o22Var.T1;
                            if (o22Var.E3 == null) {
                                z6 = false;
                            }
                            b1Var.o1(j, z6, new d12(o22Var, (byte) 0));
                            b1Var.show();
                            return;
                        }
                        return;
                    case 1:
                        s12 s12Var2 = o22Var.M2;
                        if (s12Var2 != null) {
                            ye7.f1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(o22Var.getContext(), wqbVar2);
                            b1Var2.q1(s12Var2.getText());
                            b1Var2.e2 = new rfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    o22 o22Var2 = o22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            q12 q12Var22 = o22Var2.B2;
                                            q12Var22.setText(charSequence);
                                            q12Var22.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            s12 s12Var22 = o22Var2.M2;
                                            s12Var22.setText(charSequence);
                                            s12Var22.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = o22Var.T1;
                            if (o22Var.E3 != null) {
                                z5 = true;
                            }
                            b1Var2.o1(j2, z5, new d12(o22Var, (byte) 1));
                            b1Var2.show();
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = o22Var.Z1;
                        r0.T1(null, eVar2, wqbVar2);
                        PhotoViewer.r0().U1(o22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = o22Var.P3;
                        boolean z7 = o22Var.Q3;
                        r02.h = i62;
                        r02.n = z7;
                        if (!o22Var.W3.J()) {
                            hm.t1(eVar2.getFragmentView().findFocus());
                            hm.t1(o22Var.c.findFocus());
                        }
                        File w = zab.w(o22Var.G3, "webp");
                        Point point = hm.q;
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
                            fd4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        lq6 lq6Var = new lq6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(lq6Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        f22 f22Var = new f22(o22Var, lq6Var);
                        if (eVar2 instanceof zv1) {
                            zv1Var = (zv1) eVar2;
                        } else {
                            zv1Var = null;
                        }
                        r03.o1(arrayList2, 0, 11, false, f22Var, zv1Var);
                        if (o22Var.A1) {
                            PhotoViewer.r0().U(null, null, true, o22Var.D1);
                            return;
                        }
                        return;
                }
            }
        });
        imageView6.setVisibility(8);
        imageView6.setAlpha(0.0f);
        imageView6.setScaleX(0.6f);
        imageView6.setScaleY(0.6f);
        l12 l12Var4 = new l12(this, context, (byte) 3);
        this.E2 = l12Var4;
        l12Var4.setFocusable(true);
        l12Var4.setFocusableInTouchMode(true);
        l12Var4.setVisibility(4);
        l12Var4.setScaleX(0.2f);
        l12Var4.setScaleY(0.2f);
        l12Var4.setAlpha(0.0f);
        l12Var4.setClipChildren(false);
        l12Var4.setClipToPadding(false);
        this.b.addView(l12Var4, dve.e(110, 50, 85));
        v12 v12Var = new v12(this, wqbVar, context);
        this.F2 = v12Var;
        v12Var.setImportantForAccessibility(2);
        l12Var4.addView(v12Var, dve.e(-1, -1, 119));
        v12Var.setTranslationX(this.u0);
        int L4 = hm.L(52.0f);
        int L5 = hm.L(38.0f);
        v12Var.L = L4;
        v12Var.M = L5;
        v12Var.P = hm.L(7.0f);
        v12Var.Q = hm.L(6.0f);
        v12Var.t0 = true;
        v12Var.setOnClickListener(new View.OnClickListener(this) {
            public final o22 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                k32 k32Var;
                int i62;
                byte b = r2;
                boolean z5 = false;
                o22 o22Var = this.b;
                switch (b) {
                    case 0:
                        if (o22Var.v2 != o22Var.k2) {
                            z5 = true;
                        }
                        o22Var.K1(z5);
                        return;
                    case 1:
                        long j = o22Var.T2;
                        if (j < 0 && (k32Var = (k32) o22Var.u2.get(-j)) != null) {
                            qw0 webViewContainer = k32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = o22Var.W1;
                        if (!z6) {
                            o22Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = o22Var.W1;
                        if (z7) {
                            o22Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        o22Var.j1();
                        return;
                    case 5:
                        o22Var.X2.U(null, null);
                        return;
                    case 6:
                        if (o22Var.d2 != null) {
                            boolean T = ChatAttachAlertPhotoLayout.T();
                            boolean z8 = !T;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o22Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof lq6) {
                                        lq6 lq6Var = (lq6) entry.getValue();
                                        if (lq6Var.d()) {
                                            lq6Var.O = Boolean.valueOf(T);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.F.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i72);
                                                if (childAt instanceof ma8) {
                                                    ma8 ma8Var = (ma8) childAt;
                                                    if (ma8Var.getPhotoEntry() == lq6Var) {
                                                        ma8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                rha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout2.z0();
                            }
                            o22Var.J1(true);
                            r7 r7Var32 = o22Var.Z2;
                            ei5 ei5Var = o22Var.a3;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ei5 ei5Var2 = new ei5(o22Var.getContext(), 1);
                            o22Var.a3 = ei5Var2;
                            if (!T) {
                                i62 = 2131748554;
                            } else {
                                i62 = 2131748555;
                            }
                            ei5Var2.u(hm.S2(nd6.M0(i62, null)));
                            o22Var.a3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            o22Var.a3.p(1.0f, -((o22Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - hm.L(14.0f)));
                            o22Var.a3.setTranslationY(o22Var.X2.getTranslationY());
                            ei5 ei5Var3 = o22Var.a3;
                            ei5Var3.r0 = new zy1(o22Var, ei5Var2, (byte) 5);
                            o22Var.b.addView(ei5Var3, dve.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            o22Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        g22 g22Var = o22Var.v2;
                        if (g22Var != null) {
                            g22Var.w(40);
                            return;
                        }
                        return;
                    default:
                        o22Var.h3.U(null, null);
                        return;
                }
            }
        });
        v12Var.setOnLongClickListener(new an1(this, context, wqbVar, eVar, (byte) 1));
        textPaint.setTextSize(hm.L(12.0f));
        textPaint.setTypeface(hm.o());
        o12 o12Var2 = new o12(this, context, (byte) 1);
        o12Var2.setAlpha(0.0f);
        o12Var2.setScaleX(0.2f);
        o12Var2.setScaleY(0.2f);
        if (z) {
            I0();
            i = -1;
            this.G0 = -1;
        } else {
            i = -1;
        }
        chatAttachAlertPhotoLayout.F.getFastScroll().a(lm0Var3, swd.n(wqbVar));
        o18 o18Var = new o18(context);
        this.M1 = o18Var;
        this.b.addView(o18Var, dve.c(-1.0f, i));
        om0 om0Var = new om0(wqbVar);
        om0Var.e = new w02(this, (byte) 4);
        om0Var.c = new w02(this, (byte) 5);
        om0Var.d = new w02(this, (byte) 6);
        om0Var.b = new w02(this, (byte) 7);
        float N = hm.N(3.3333333f);
        float N2 = hm.N(0.6666667f);
        om0Var.n = N;
        om0Var.r = N2;
        float N3 = hm.N(1.0f);
        float N4 = hm.N(0.6666667f);
        om0Var.f = N3;
        om0Var.h = N4;
        x20Var.Q(lm0Var3, om0Var, false);
        pd9Var.h(1L, false);
        this.X0.i(this.b);
        o05 o05Var2 = this.X0;
        o05Var2.a = new w02(this, (byte) 8);
        o05Var2.d = new z05(hm.L(48.0f));
    }

    public static boolean c1(TLRPC.User user) {
        if (user != null && !nec.D(user) && !nec.v(user) && !nec.z(user) && !nec.C(user.id) && !nec.B(user) && !nec.u(user) && user.id != 489000 && !ye7.L2(user)) {
            return true;
        }
        return false;
    }

    public static void o1(g22 g22Var) {
        if (g22Var != null) {
            int i = asb.b;
            Object tag = g22Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            g22Var.setTag(2131296712, Integer.valueOf(i));
            try {
                asb.c0(g22Var, true);
                g22Var.d();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final boolean A1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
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
        g22 g22Var;
        float f10;
        float L;
        long N1;
        float f11;
        float f12;
        x20 x20Var;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float L2;
        this.m1.a(z, true);
        l12 l12Var = this.A2;
        if (l12Var.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z == z3) {
            return false;
        }
        AnimatorSet animatorSet = this.J2;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        l12Var.setTag(num);
        q12 q12Var = this.B2;
        if (q12Var.getEditText().isFocused()) {
            hm.t1(q12Var.getEditText());
        }
        q12Var.k(true);
        this.M2.k(true);
        l12 l12Var2 = this.u3;
        l12 l12Var3 = this.E2;
        if (z) {
            if (!this.H1) {
                l12Var.setVisibility(0);
            }
            l12Var3.setVisibility(0);
        } else if (this.P2) {
            l12Var2.setVisibility(0);
        }
        g22 g22Var2 = this.v2;
        if ((g22Var2 == this.d2 || g22Var2 == this.k2) && this.W1) {
            z4 = true;
        } else {
            z4 = false;
        }
        x20 x20Var2 = this.U2;
        m12 m12Var = this.L2;
        p12 p12Var = this.z2;
        v12 v12Var = this.F2;
        float f20 = 1.0f;
        if (z2) {
            this.J2 = new AnimatorSet();
            if (z4) {
                m12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(l12Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(p12Var, property, f12));
            if (z && !z4) {
                p12Var.setVisibility(0);
                x20Var = x20Var2;
                arrayList.add(ObjectAnimator.ofFloat(p12Var, View.TRANSLATION_Y, 0.0f));
            } else {
                x20Var = x20Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(m12Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(l12Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(l12Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(l12Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v12Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v12Var, property3, f18));
            if (x20Var.getTag() != null) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    L2 = 0.0f;
                } else {
                    L2 = hm.L(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(l12Var, property4, L2));
            } else if (this.P2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = hm.L(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(l12Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(l12Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new x02(this, (byte) 5));
                arrayList.add(ofFloat);
            }
            this.J2.playTogether(arrayList);
            this.J2.setInterpolator(new DecelerateInterpolator());
            this.J2.setDuration(180L);
            this.J2.addListener(new y5(this, z, z4, (byte) 3));
            this.J2.start();
            i = 0;
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            l12Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            p12Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                p12Var.setVisibility(0);
                f3 = 0.0f;
                p12Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            l12Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            l12Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            l12Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            m12Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            m12Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            v12Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            v12Var.setScaleY(f9);
            if (x20Var2.getTag() != null) {
                if (z) {
                    L = f3;
                } else {
                    L = hm.L(48.0f);
                }
                l12Var.setTranslationY(L);
            } else if (this.P2 && ((g22Var = this.v2) == null || g22Var.M())) {
                if (z) {
                    f10 = hm.L(84.0f);
                } else {
                    f10 = f3;
                }
                l12Var2.setTranslationY(f10);
            }
            if (!z) {
                l12Var.setVisibility(4);
                l12Var3.setVisibility(4);
            }
            if (z4) {
                M1();
            }
        }
        if (z) {
            i = Math.max(1, this.v2.getSelectedItemsCount());
        }
        v12Var.g(i, z2);
        if (this.E3 != null) {
            N1 = 0;
        } else {
            N1 = ye7.t1(this.G3).N1(W0());
        }
        v12Var.i(S0() + this.v2.getSelectedItemsCount(), N1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q12Var.getLayoutParams();
        int max = Math.max(hm.L(48.0f), v12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            q12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2;
        if (i == 0) {
            O0();
            K0();
            return;
        }
        int i3 = 1;
        if (i == 2) {
            K0();
            d82 d82Var = this.g2;
            if (d82Var != null) {
                if (this.w2 != d82Var) {
                    if (this.v2 == d82Var) {
                        i2 = 0;
                    }
                } else {
                    i2 = 1;
                }
                L1(i2);
            }
            d82 d82Var2 = this.h2;
            if (d82Var2 != null) {
                if (this.w2 != d82Var2) {
                    if (this.v2 == d82Var2) {
                        i3 = 0;
                    } else {
                        return;
                    }
                }
                L1(i3);
            }
        } else if (i == 1) {
            K0();
        } else if (i == 3) {
            N0();
        } else if (i == 4) {
            N0();
        } else if (i == 5) {
            N0();
            v12 v12Var = this.F2;
            if (v12Var != null) {
                v12Var.setEphemeralFactor(f);
                v12Var.setSameWidthFactor(f);
            }
        }
    }

    @Override
    public final boolean B0() {
        g22 g22Var = this.v2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (g22Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout.p1) {
            return true;
        }
        return false;
    }

    public final void B1(g22 g22Var) {
        long j = this.T2;
        z82 z82Var = this.N1;
        if (g22Var == z82Var) {
            j = z82Var.s;
        } else if (g22Var == this.d2) {
            j = 1;
        } else if (g22Var == this.f2) {
            j = 3;
        } else if (g22Var == this.j2) {
            j = 4;
        } else if (g22Var == this.e2) {
            j = 5;
        } else if (g22Var == this.i2) {
            j = 6;
        } else if (g22Var == this.g2) {
            j = 9;
        } else if (g22Var == this.l2) {
            j = 10;
        } else if (g22Var == this.m2) {
            j = 11;
        } else if (g22Var == this.h2) {
            j = 12;
        } else if (g22Var == this.n2) {
            j = 14;
        } else if (g22Var == this.o2) {
            j = 13;
        } else if (g22Var == this.p2) {
            j = 16;
        } else if (g22Var == this.q2) {
            j = 17;
        }
        C1(g22Var, j, true);
    }

    public final void C1(g22 g22Var, long j, boolean z) {
        boolean z2;
        int i;
        t62 t62Var;
        boolean z3;
        Integer num;
        t62 t62Var2;
        Float f;
        int i2;
        boolean z4;
        Float valueOf = Float.valueOf(0.0f);
        if (this.q3 == null && this.J2 == null) {
            g22 g22Var2 = this.v2;
            if (g22Var2 == g22Var) {
                g22Var2.J();
                return;
            }
            int i3 = 0;
            if (g22Var == this.h2 && !aec.h(this.G3).p()) {
                new jn8(this.Z1, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.p1.a(z2, z);
            this.r1.h(Long.valueOf(j), z);
            this.A3 = false;
            this.y3 = false;
            this.C3 = 0.0f;
            this.B3.setVisibility(8);
            RadialProgressView radialProgressView = this.z3;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            l12 l12Var = this.u3;
            l12Var.setAlpha(1.0f);
            l12Var.setTranslationY(this.C3);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.u2;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((k32) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            this.T2 = j;
            n12 n12Var = this.v3;
            int childCount = n12Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = n12Var.getChildAt(i6);
                if (childAt instanceof i22) {
                    i22 i22Var = (i22) childAt;
                    i2 = childCount;
                    f = valueOf;
                    if (i22Var.b == i22Var.c.T2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i22Var.a.f(z4, true);
                } else {
                    f = valueOf;
                    i2 = childCount;
                    if (childAt instanceof h22) {
                        ((h22) childAt).a(true);
                    }
                }
                i6++;
                childCount = i2;
                valueOf = f;
            }
            Float f2 = valueOf;
            int firstOffset = (this.v2.getFirstOffset() - hm.L(11.0f)) - this.Y3[0];
            this.w2 = g22Var;
            L0(g22Var);
            if (this.w2.j() != 0) {
                i = 0;
            } else {
                i = 4;
            }
            x20 x20Var = this.U2;
            x20Var.setVisibility(i);
            if (x20Var.o0) {
                x20Var.p(true);
            }
            this.v2.u();
            g22 g22Var3 = this.w2;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
            if (g22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            this.w2.H(this.v2);
            this.w2.setVisibility(0);
            if (g22Var.getParent() != null) {
                this.b.removeView(this.w2);
            }
            int indexOfChild = this.b.indexOfChild(this.v2);
            if (this.w2.getParent() != this.b) {
                o1(this.w2);
                ViewGroup viewGroup = this.b;
                g22 g22Var4 = this.w2;
                if (g22Var4 != this.i2) {
                    indexOfChild++;
                }
                viewGroup.addView(g22Var4, indexOfChild, dve.c(-1.0f, -1));
            }
            vr0 vr0Var = new vr0(this, (byte) 6);
            g22 g22Var5 = this.v2;
            boolean z5 = g22Var5 instanceof f72;
            z12 z12Var = this.Y1;
            if (!z5 && !(this.w2 instanceof f72)) {
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.w2.setAlpha(0.0f);
                    this.w2.setTranslationY(hm.L(78.0f));
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this.v2, View.TRANSLATION_Y, hm.L(78.0f) + firstOffset), ObjectAnimator.ofFloat(this.v2, z12Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(x20Var, View.ALPHA, x20Var.getAlpha(), 0.0f));
                    animatorSet.setDuration(180L);
                    animatorSet.setInterpolator(r53.f);
                    animatorSet.addListener(new w12(this, firstOffset, vr0Var, (byte) 0));
                    this.q3 = animatorSet;
                    g22 g22Var6 = this.v2;
                    z12Var.getClass();
                    z12Var.a(g22Var6, f2);
                    animatorSet.start();
                } else {
                    g22Var5.setAlpha(0.0f);
                    vr0Var.run();
                    L1(0);
                    this.b.invalidate();
                }
            } else {
                int max = Math.max(this.w2.getWidth(), this.v2.getWidth());
                g22 g22Var7 = this.w2;
                if (g22Var7 instanceof f72) {
                    g22Var7.setTranslationX(max);
                    g22 g22Var8 = this.v2;
                    if ((g22Var8 instanceof ChatAttachAlertPhotoLayout) && (t62Var2 = ((ChatAttachAlertPhotoLayout) g22Var8).Q) != null) {
                        t62Var2.setVisibility(4);
                    }
                } else {
                    this.v2.setTranslationX(-max);
                    g22 g22Var9 = this.w2;
                    if (g22Var9 == chatAttachAlertPhotoLayout && (t62Var = ((ChatAttachAlertPhotoLayout) g22Var9).Q) != null) {
                        t62Var.setVisibility(0);
                    }
                }
                this.w2.setAlpha(1.0f);
                this.v2.setAlpha(1.0f);
                if (z) {
                    g22 g22Var10 = this.v2;
                    z12Var.getClass();
                    z12Var.a(g22Var10, f2);
                    hm.c3(new oo1(this, g22Var, vr0Var, (byte) 15));
                } else {
                    if (this.w2.getCurrentItemTop() <= g22Var.getButtonsHideOffset()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.v2.v(1.0f);
                    this.w2.v(1.0f);
                    this.v2.m(this.i4);
                    this.w2.m(this.i4);
                    this.b.invalidate();
                    this.X0.g();
                    g22 g22Var11 = this.v2;
                    Float valueOf2 = Float.valueOf(1.0f);
                    z12Var.getClass();
                    z12Var.a(g22Var11, valueOf2);
                    if (z3) {
                        num = 1;
                    } else {
                        num = null;
                    }
                    x20Var.setTag(num);
                    vr0Var.run();
                }
            }
            if (this.j4 && !(g22Var instanceof k32)) {
                this.j4 = false;
                x20Var.updateColors();
                x20Var.invalidate();
                e1();
            }
            if (i4 != 0 && j != 6 && j != 17 && !(g22Var instanceof k32)) {
                if (j == 4) {
                    i3 = hm.L(84.0f);
                }
            } else {
                i3 = hm.L(46.0f);
            }
            x20Var.setForcedMenuWidth(i3);
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void D1(boolean z, Boolean bool) {
        o22 o22Var;
        if (this.g2 == null) {
            o22Var = this;
            d82 d82Var = new d82(o22Var, getContext(), false, this.J0, bool);
            o22Var.g2 = d82Var;
            o22Var.t2[1] = d82Var;
            d82Var.setDelegate(new w02(o22Var, (byte) 16));
        } else {
            o22Var = this;
        }
        o22Var.C1(o22Var.g2, 9L, z);
    }

    @Override
    public final boolean E() {
        return this.v2.b();
    }

    public final void E1(boolean z, boolean z2) {
        Integer num;
        boolean z3;
        float f;
        float f2;
        g22 g22Var;
        float f3;
        float f4;
        float f5;
        int i;
        boolean z4;
        this.n1.a(z, z2);
        x20 x20Var = this.U2;
        Object tag = x20Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
            } else {
                return;
            }
        } else if (tag != null) {
            num = null;
        } else {
            return;
        }
        x20Var.setTag(num);
        AnimatorSet animatorSet = this.V2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.V2 = null;
        }
        if (!this.z1 && !this.Q2 && ((this.N2 != 0 || !this.n3) && this.v2 == this.d2 && (this.I3 || this.J3))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.v2 == this.N1) {
            z3 = false;
        }
        l12 l12Var = this.u3;
        r7 r7Var = this.X2;
        if (z) {
            if (z3) {
                r7Var.setVisibility(0);
                r7Var.setClickable(true);
            }
        } else if (this.P2 && this.A2.getTag() == null) {
            l12Var.setVisibility(0);
        }
        e eVar = this.Z1;
        if (eVar != null) {
            if (z) {
                if (this.e4) {
                    i = brb.kh;
                } else {
                    i = brb.h5;
                }
                if (co2.h(brb.v0(i, this.J0)) > 0.699999988079071d) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                hm.l3(this, z4);
            } else {
                hm.l3(this, eVar.isLightStatusBar());
            }
        }
        float f6 = 0.6f;
        float f7 = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.V2 = animatorSet2;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            animatorSet2.setDuration(Math.abs(f3 - x20Var.getAlpha()) * 180.0f);
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x20Var, property, f4);
            ofFloat.addUpdateListener(new x02(this, (byte) 2));
            arrayList.add(ofFloat);
            if (z3) {
                if (z) {
                    f7 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(r7Var, property, f7));
                Property property2 = View.SCALE_X;
                if (z) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.6f;
                }
                arrayList.add(ObjectAnimator.ofFloat(r7Var, property2, f5));
                Property property3 = View.SCALE_Y;
                if (z) {
                    f6 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(r7Var, property3, f6));
            }
            this.V2.playTogether(arrayList);
            this.V2.addListener(new y7((byte) 15, this, z));
            this.V2.setInterpolator(r53.h);
            this.V2.setDuration(380L);
            this.V2.start();
            return;
        }
        if (z && this.P2 && ((g22Var = this.v2) == null || g22Var.M())) {
            l12Var.setVisibility(4);
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        x20Var.setAlpha(f);
        if (z3) {
            if (z) {
                f7 = 1.0f;
            }
            r7Var.setAlpha(f7);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            r7Var.setScaleX(f2);
            if (z) {
                f6 = 1.0f;
            }
            r7Var.setScaleY(f6);
        }
        if (!z) {
            r7 r7Var2 = this.b3;
            if (r7Var2 != null) {
                r7Var2.setVisibility(4);
            }
            if (this.N2 != 0 || !this.n3) {
                r7Var.setVisibility(4);
            }
        }
    }

    public final void F0() {
        if (V0().a.length() <= 0) {
            return;
        }
        this.v2.a(V0().getText());
    }

    public final void F1() {
        float alpha;
        int[] iArr = this.D2;
        q12 q12Var = this.B2;
        q12Var.getLocationOnScreen(iArr);
        if (this.B4 != null) {
            g22 g22Var = this.v2;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
            if ((g22Var == chatAttachAlertPhotoLayout || g22Var == this.k2) && this.W1) {
                m12 m12Var = this.L2;
                alpha = (m12Var.getAlpha() * m12Var.getMeasuredHeight()) + (m12Var.getY() - this.B4.getTop());
            } else {
                alpha = -q12Var.getHeight();
            }
            if (Math.abs(this.B4.getTranslationY() - alpha) > 0.5f) {
                this.B4.setTranslationY(alpha);
                this.B4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.W();
                }
            }
        }
        O0();
    }

    @Override
    public final void G() {
        AnimatorSet animatorSet = this.A0;
        if (animatorSet != null) {
            animatorSet.cancel();
            qsa qsaVar = this.m4;
            if (qsaVar != null) {
                qsaVar.d();
            }
            AnimatorSet animatorSet2 = this.n4;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.A0 = null;
            this.B0 = (byte) 0;
        }
    }

    public final boolean G0() {
        e eVar = this.Z1;
        if ((eVar instanceof zv1) && ((zv1) eVar).V4()) {
            return true;
        }
        return false;
    }

    public final void G1(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.G1(int):void");
    }

    @Override
    public void H() {
        m22 m22Var = this.W3;
        if (m22Var != null) {
            m22Var.c1(new vr0(this, (byte) 4));
        } else {
            p1();
        }
    }

    public final boolean H0(CharSequence charSequence) {
        e eVar = this.Z1;
        if (eVar instanceof zv1) {
            return ChatActivityEnterView.N(this.G3, ((zv1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void H1() {
        boolean i;
        float f;
        float f2;
        float f3;
        g22 g22Var = this.v2;
        int i2 = 0;
        if (g22Var == null) {
            i = false;
        } else {
            i = g22Var.i();
        }
        t8 t8Var = this.c3;
        t8Var.setEnabled(i);
        g22 g22Var2 = this.v2;
        float f4 = 0.5f;
        if (g22Var2 != null) {
            if (g22Var2.i()) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            if (this.w2 == null) {
                f3 = 1.0f;
            } else {
                f3 = this.X1;
            }
            f = (f2 * f3) + 0.0f;
        } else {
            f = 0.0f;
        }
        g22 g22Var3 = this.w2;
        if (g22Var3 != null) {
            if (g22Var3.i()) {
                f4 = 1.0f;
            }
            f = te4.A(1.0f, this.X1, f4, f);
        }
        this.d3 = f;
        if (t8Var != null) {
            float f5 = f * this.e3;
            t8Var.setAlpha(f5);
            if (f5 <= 0.0f) {
                i2 = 4;
            }
            t8Var.setVisibility(i2);
        }
    }

    @Override
    public final void I(int i) {
        super.I(i);
        this.v2.r(i);
    }

    public final void I0() {
        int i;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        n12 n12Var = this.v3;
        if (n12Var == null) {
            return;
        }
        int childCount = n12Var.getChildCount();
        boolean z2 = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            n12Var.getChildAt(i9);
        }
        boolean z3 = this.e4;
        if (z3) {
            i = brb.Yg;
        } else {
            i = brb.j5;
        }
        asb.X(this.g3, i, this.J0);
        if (z3) {
            i2 = brb.Yg;
        } else {
            i2 = brb.j5;
        }
        asb.X(this.l3, i2, this.J0);
        asb.X(this.c3, brb.Ji, this.J0);
        if (z3) {
            i3 = brb.Yg;
        } else {
            i3 = brb.j5;
        }
        int v0 = brb.v0(i3, this.J0);
        if (this.q4 && v0 == this.p4) {
            z = false;
        } else {
            z = true;
        }
        this.q4 = true;
        this.p4 = v0;
        r7 r7Var = this.X2;
        if (z) {
            r7Var.setIconColor(v0);
        }
        Drawable background = r7Var.getBackground();
        if (z3) {
            i4 = brb.Zg;
        } else {
            i4 = brb.I5;
        }
        brb.A1(brb.v0(i4, this.J0), background);
        int i10 = brb.E8;
        r7Var.O(brb.v0(i10, this.J0), false);
        r7Var.O(brb.v0(i10, this.J0), true);
        r7Var.I(brb.v0(brb.G8, this.J0));
        r7 r7Var2 = this.Z2;
        if (r7Var2 != null && z) {
            r7Var2.setIconColor(v0);
        }
        r7 r7Var3 = this.b3;
        if (r7Var3 != null) {
            if (z) {
                r7Var3.setIconColor(v0);
            }
            Drawable background2 = r7Var3.getBackground();
            if (z3) {
                i8 = brb.Zg;
            } else {
                i8 = brb.I5;
            }
            brb.A1(brb.v0(i8, this.J0), background2);
        }
        q12 q12Var = this.B2;
        wqb wqbVar = q12Var.N;
        lv3 lv3Var = q12Var.a;
        int i11 = q12Var.M;
        if (i11 == 0) {
            lv3Var.setHintTextColor(brb.v0(brb.H6, wqbVar));
            int i12 = brb.G6;
            lv3Var.setCursorColor(brb.v0(i12, wqbVar));
            lv3Var.setTextColor(brb.v0(i12, wqbVar));
        } else if (i11 != 2 && i11 != 3) {
            lv3Var.setHintTextColor(brb.v0(brb.t5, wqbVar));
            lv3Var.setTextColor(brb.v0(brb.j5, wqbVar));
        } else {
            lv3Var.setHintTextColor(-1929379841);
            lv3Var.setTextColor(-1);
            lv3Var.setCursorColor(-1);
            lv3Var.setHandlesColor(-1);
            lv3Var.setHighlightColor(822083583);
            lv3Var.E = -1;
        }
        q12Var.c.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.Oe, wqbVar), PorterDuff.Mode.MULTIPLY));
        mv3 mv3Var = q12Var.d;
        if (mv3Var != null) {
            mv3Var.updateColors();
        }
        asb.l(n12Var, 21, brb.A5, this.J0);
        if (z3) {
            i5 = brb.Yg;
        } else {
            i5 = brb.j5;
        }
        wqb wqbVar2 = this.J0;
        x20 x20Var = this.U2;
        asb.l(x20Var, 1, i5, wqbVar2);
        if (z3) {
            i6 = brb.Zg;
        } else {
            i6 = brb.I5;
        }
        asb.l(x20Var, 3, i6, this.J0);
        if (z3) {
            i7 = brb.Yg;
        } else {
            i7 = brb.j5;
        }
        asb.l(x20Var, 5, i7, this.J0);
        int Z0 = Z0(false);
        brb.A1(Z0, this.s0);
        h15 h15Var = this.D4;
        if (h15Var.b != Z0) {
            h15Var.a(Z0);
            i02 i02Var = this.s3;
            if (i02Var != null) {
                i02Var.invalidate();
            }
            o12 o12Var = this.t3;
            if (o12Var != null) {
                o12Var.invalidate();
            }
        }
        this.b.invalidate();
        int i13 = 0;
        while (true) {
            g22[] g22VarArr = this.t2;
            if (i13 >= g22VarArr.length) {
                break;
            }
            g22 g22Var = g22VarArr[i13];
            if (g22Var != null) {
                g22Var.d();
            }
            i13++;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            this.H0 = brb.v0(brb.i5, this.J0);
            hm.o3(this, brb.v0(brb.h5, this.J0), false, null);
            if (hm.B(this.H0) > 0.721d) {
                z2 = true;
            }
            hm.i3(this, z2);
            return;
        }
        L(brb.h5);
    }

    public final void I1(g22 g22Var, int i) {
        boolean z;
        int i2;
        int i3;
        if (g22Var != null) {
            as3 as3Var = this.C4;
            if (as3Var != null && Build.VERSION.SDK_INT >= 31) {
                as3Var.f(0.0f, i);
            }
            int currentItemTop = g22Var.getCurrentItemTop();
            if (currentItemTop != Integer.MAX_VALUE) {
                boolean z2 = false;
                if (g22Var == this.v2 && currentItemTop <= g22Var.getButtonsHideOffset()) {
                    z = true;
                } else {
                    z = false;
                }
                this.L1 = z;
                if (g22Var == this.v2) {
                    E1(z, true);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g22Var.getLayoutParams();
                if (layoutParams == null) {
                    i2 = 0;
                } else {
                    i2 = layoutParams.topMargin;
                }
                int A = b10.A(11.0f, i2, currentItemTop);
                g22 g22Var2 = this.v2;
                if (g22Var2 == g22Var) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                if ((g22Var2 instanceof f72) || (this.w2 instanceof f72)) {
                    Object obj = this.q3;
                    if ((obj instanceof qsa) && ((qsa) obj).f) {
                        z2 = true;
                    }
                }
                int[] iArr = this.Y3;
                int i4 = iArr[i3];
                if (i4 == A && !z2) {
                    if (i != 0) {
                        this.Z3 = i4;
                        return;
                    }
                    return;
                }
                this.Z3 = i4;
                iArr[i3] = A;
                L1(i3);
                this.b.invalidate();
            }
        }
    }

    public final void J0(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.J0(boolean):void");
    }

    public final void J1(boolean z) {
        rj7 rj7Var;
        boolean z2;
        float f;
        float f2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (chatAttachAlertPhotoLayout != null && (rj7Var = this.Y2) != null) {
            int i = 0;
            if (this.n3 && this.c2 && this.v2 == chatAttachAlertPhotoLayout && ChatAttachAlertPhotoLayout.f0()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = !ChatAttachAlertPhotoLayout.T();
            rj7Var.e = z3;
            if (!z) {
                rj7Var.f.a(z3);
            }
            rj7Var.invalidateSelf();
            float f3 = 0.0f;
            float f4 = 0.6f;
            r7 r7Var = this.Z2;
            if (z && this.n3) {
                r7Var.setVisibility(0);
                ViewPropertyAnimator animate = r7Var.animate();
                if (z2) {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (z2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.6f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (z2) {
                    f4 = 1.0f;
                }
                scaleX.scaleY(f4).setDuration(320L).setInterpolator(r53.h).withEndAction(new g12(this, z2, (byte) 0)).start();
                return;
            }
            if (!z2) {
                i = 8;
            }
            r7Var.setVisibility(i);
            if (z2) {
                f3 = 1.0f;
            }
            r7Var.setAlpha(f3);
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            r7Var.setScaleX(f);
            if (z2) {
                f4 = 1.0f;
            }
            r7Var.setScaleY(f4);
        }
    }

    public final void K0() {
        float f = this.m1.e;
        float f2 = (1.0f - this.l1.e) * f;
        float min = Math.min(Math.min(1.0f, 1.0f - ((1.0f - f) * (1.0f - this.n1.e))), 1.0f - f2);
        this.t3.setTranslationY(hm.L(48.0f) * min);
    }

    public final void K1(boolean z) {
        boolean z2;
        float f;
        g22 g22Var = this.d2;
        if (z) {
            if (!this.G1) {
                return;
            }
            if (this.k2 == null) {
                Context context = getContext();
                wqb wqbVar = this.s1;
                if (wqbVar == null) {
                    wqbVar = this.J0;
                }
                ?? g22Var2 = new g22(this, wqbVar, context);
                g22Var2.E = 0.0f;
                g22Var2.F = 0.0f;
                g22Var2.G = 0.0f;
                g22Var2.H = 0.0f;
                g22Var2.I = 0.0f;
                g22Var2.J = 0.0f;
                g22Var2.K = null;
                g22Var2.L = false;
                g22Var2.N = 0.0f;
                g22Var2.R = false;
                g22Var2.T = false;
                Point point = hm.q;
                if (point.y > point.x) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                g22Var2.U = z2;
                g22Var2.n = wqbVar;
                g22Var2.f = true;
                g22Var2.setWillNotDraw(false);
                o22 o22Var = g22Var2.b;
                r6 u = o22Var.U2.u();
                TextView textView = new TextView(context);
                g22Var2.y = textView;
                wqb wqbVar2 = g22Var2.a;
                o62 o62Var = new o62(g22Var2, context, u, wqbVar2, (byte) 1);
                x20 x20Var = o22Var.U2;
                if (hm.O1()) {
                    f = 64.0f;
                } else {
                    f = 56.0f;
                }
                x20Var.addView(o62Var, 0, dve.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                asb.X(textView, brb.j5, wqbVar2);
                textView.setText(nd6.M0(2131753919, null));
                textView.setTypeface(hm.o());
                textView.setCompoundDrawablePadding(hm.L(4.0f));
                textView.setPadding(0, 0, hm.L(10.0f), 0);
                textView.setAlpha(0.0f);
                o62Var.addView(textView, dve.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
                fv fvVar = new fv(g22Var2, context, wqbVar2, (byte) 10);
                g22Var2.r = fvVar;
                fvVar.setAdapter(new js(g22Var2, (byte) 3));
                v66 v66Var = new v66(1, false);
                g22Var2.s = v66Var;
                fvVar.setLayoutManager(v66Var);
                fvVar.setClipChildren(false);
                fvVar.setClipToPadding(false);
                fvVar.setOverScrollMode(2);
                fvVar.setVerticalScrollBarEnabled(false);
                e72 e72Var = new e72(g22Var2, context);
                g22Var2.w = e72Var;
                e72Var.setClipToPadding(true);
                e72Var.setClipChildren(true);
                g22Var2.addView(fvVar, dve.c(-1.0f, -1));
                g22Var2.Q = o22Var.d2;
                e72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = g22Var2.Q;
                e72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                e72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                e72Var.c();
                UndoView undoView = new UndoView(context, null, false, o22Var.s1);
                g22Var2.x = undoView;
                undoView.setEnterOffsetMargin(hm.L(32.0f));
                g22Var2.addView(undoView, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                g22Var2.O = context.getResources().getDrawable(2131232566);
                this.k2 = g22Var2;
                g22Var2.bringToFront();
            }
            g22 g22Var3 = this.v2;
            f72 f72Var = this.k2;
            if (g22Var3 != f72Var) {
                g22Var = f72Var;
            }
            B1(g22Var);
            return;
        }
        B1(g22Var);
    }

    public final void L0(g22 g22Var) {
        int L;
        boolean e = g22Var.e();
        int i = 0;
        i02 i02Var = this.s3;
        if (i02Var != null) {
            if (e) {
                L = 0;
            } else {
                L = hm.L(48.0f);
            }
            i02Var.setFadeHeightBottom(L);
        }
        o12 o12Var = this.t3;
        if (o12Var != null) {
            if (e) {
                i = 4;
            }
            o12Var.setVisibility(i);
        }
    }

    public final void L1(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.L1(int):void");
    }

    public final void M0() {
        x20 x20Var;
        boolean z;
        boolean o;
        int i;
        i02 i02Var = this.s3;
        if (i02Var != null && (x20Var = this.U2) != null) {
            g22 g22Var = this.w2;
            if (g22Var == null) {
                g22Var = this.v2;
            }
            int i2 = 0;
            if (g22Var != null && g22Var.f()) {
                z = true;
            } else {
                z = false;
            }
            wqb wqbVar = this.J0;
            if (wqbVar != null) {
                o = wqbVar.a();
            } else {
                o = brb.I.o();
            }
            if (!z && x20Var.getVisibility() == 0) {
                if (o) {
                    i = 255;
                } else {
                    i = 160;
                }
                i2 = (int) (x20Var.getAlpha() * i);
            }
            i02Var.setFadeTopAlpha(i2);
        }
    }

    public final void M1() {
        int i = 0;
        L1(0);
        this.o3.invalidate();
        m12 m12Var = this.L2;
        m12Var.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (chatAttachAlertPhotoLayout != null) {
            j62 j62Var = chatAttachAlertPhotoLayout.F;
            chatAttachAlertPhotoLayout.W();
            if (j62Var != null && j62Var.getFastScroll() != null) {
                b99 fastScroll = j62Var.getFastScroll();
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + chatAttachAlertPhotoLayout.w1;
                if (this.W1) {
                    i = (int) (m12Var.getAlpha() * m12Var.getMeasuredHeight());
                }
                fastScroll.i0 = currentActionBarHeight + i;
                j62Var.getFastScroll().invalidate();
            }
        }
        F1();
        O0();
    }

    public final void N0() {
        float f;
        float f2 = this.o1.e;
        float f3 = this.p1.e;
        float a = eoe.a(this.q1.e);
        if (this.O3) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        br4.d(this.C2, yqb.C(f2, f3, a, f));
    }

    public final void O0() {
        v12 v12Var = this.F2;
        l12 l12Var = this.E2;
        m12 m12Var = this.L2;
        if (m12Var != null && m12Var.getVisibility() == 0 && m12Var.getAlpha() != 0.0f) {
            float f = this.l1.e;
            float abs = Math.abs(hm.R1(-1.0f, 1.0f, f));
            v12Var.setAlpha(abs * abs * abs * abs);
            l12Var.setTranslationY(hm.R1(this.d4, ((m12Var.getTranslationY() + m12Var.getTop()) - l12Var.getTop()) + hm.L(8.0f), r53.j.getInterpolation(f)));
            return;
        }
        l12Var.setTranslationY(this.d4);
        v12Var.setAlpha(1.0f);
    }

    public final void P0() {
        nc1 nc1Var = new nc1(this, getContext(), this.T1, LaunchActivity.Q(), this.J0, (byte) 1);
        this.B4 = nc1Var;
        nc1Var.p(new jcd(this, (byte) 19));
        ViewGroup viewGroup = this.b;
        viewGroup.addView(this.B4, viewGroup.indexOfChild(this.A2), dve.e(-1, -1, 83));
        nc1 nc1Var2 = this.B4;
        nc1Var2.getAdapter().c = false;
        nc1Var2.getAdapter().d = false;
        nc1Var2.getAdapter().e = false;
        e eVar = this.Z1;
        boolean z = true;
        if (eVar instanceof zv1) {
            nc1Var2.getAdapter().n0 = false;
            zv1 zv1Var = (zv1) eVar;
            p37 adapter = nc1Var2.getAdapter();
            zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            nc1Var2.getAdapter().V(zv1Var.r8);
            p37 adapter2 = nc1Var2.getAdapter();
            if (zv1Var.e == null) {
                z = false;
            }
            adapter2.f0 = z;
        } else {
            nc1Var2.getAdapter().n0 = true;
            nc1Var2.getAdapter().V(null);
            nc1Var2.getAdapter().f0 = false;
        }
        nc1Var2.getAdapter().g0 = false;
        F1();
    }

    public final void Q0(int i) {
        this.P2 = true;
        this.u3.setVisibility(0);
        this.B1 = true;
        this.C1 = i;
        this.N2 = (byte) 0;
        this.z1 = false;
        this.A1 = false;
        this.D1 = null;
        r7 r7Var = this.h3;
        if (r7Var != null) {
            this.g3.setTranslationY(0.0f);
            r7Var.setVisibility(8);
        }
    }

    public final void R0(c cVar) {
        String M0 = nd6.M0(2131752055, null);
        TextView textView = this.g3;
        textView.setText(M0);
        this.P2 = false;
        this.u3.setVisibility(8);
        this.N2 = (byte) 1;
        this.z1 = true;
        this.A1 = true;
        this.c2 = false;
        this.D1 = cVar;
        r7 r7Var = this.h3;
        if (r7Var != null) {
            textView.setTranslationY(-hm.L(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    @Override
    public final ArrayList S() {
        ArrayList<csb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            g22[] g22VarArr = this.t2;
            if (i < g22VarArr.length) {
                g22 g22Var = g22VarArr[i];
                if (g22Var != null && (themeDescriptions = g22Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.i5));
                return arrayList;
            }
        }
    }

    public final int S0() {
        w67 w67Var;
        u67 u67Var;
        e eVar = this.Z1;
        if (!(eVar instanceof zv1) || (w67Var = ((zv1) eVar).x5) == null || (u67Var = w67Var.b) == null) {
            return 0;
        }
        return u67Var.g.size();
    }

    public final TLRPC.Chat T0() {
        e eVar = this.Z1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).e;
        }
        return ye7.t1(this.G3).N0(Long.valueOf(-this.T1));
    }

    public final float U0() {
        l12 l12Var = this.A2;
        float alpha = 1.0f - l12Var.getAlpha();
        return l12Var.getMeasuredHeight() - (alpha * (l12Var.getMeasuredHeight() - hm.L(84.0f)));
    }

    public final qv3 V0() {
        g22 g22Var;
        if (this.W1 && ((g22Var = this.v2) == this.d2 || g22Var == this.k2)) {
            return this.M2;
        }
        return this.B2;
    }

    public final long W0() {
        e eVar = this.Z1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).a();
        }
        return this.T1;
    }

    public final int X0() {
        g22 g22Var = this.v2;
        d82 d82Var = this.g2;
        if (g22Var == d82Var && d82Var.F != null) {
            return d82Var.getEmojiPadding();
        }
        d82 d82Var2 = this.h2;
        if (g22Var == d82Var2 && d82Var2.F != null) {
            return d82Var2.getEmojiPadding();
        }
        if (this.W1) {
            return this.M2.getEmojiPadding();
        }
        return this.B2.getEmojiPadding();
    }

    public final int Y0(int i) {
        g22 g22Var = this.w2;
        int[] iArr = this.Y3;
        if (g22Var != null && ((this.v2 instanceof f72) || (g22Var instanceof f72))) {
            return hm.U1(this.X1, iArr[0], iArr[1]);
        }
        return iArr[i];
    }

    public final int Z0(boolean z) {
        boolean o;
        int i;
        x20 x20Var;
        if (this.e4) {
            return brb.v0(brb.kh, this.J0);
        }
        wqb wqbVar = this.J0;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        Iterator it = this.r1.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            w86 w86Var = (w86) it.next();
            long longValue = ((Long) w86Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += w86Var.c();
            }
        }
        float a = owe.a(f, 0.0f, 1.0f);
        if (z && (x20Var = this.U2) != null && x20Var.getVisibility() == 0) {
            a *= 1.0f - x20Var.getAlpha();
        }
        int v0 = brb.v0(brb.h5, this.J0);
        if (o) {
            i = brb.a7;
        } else {
            i = brb.i5;
        }
        return co2.f(a, v0, brb.v0(i, this.J0));
    }

    @Override
    public final void a(boolean z) {
        if (z) {
            this.A4 = z;
        }
        dismiss();
    }

    public final void a1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.a1():void");
    }

    public final boolean b1() {
        if (this.W1) {
            g22 g22Var = this.v2;
            if (g22Var == this.d2 || g22Var == this.k2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent) {
        return this.v2.o(motionEvent);
    }

    public final void d1(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        m22 m22Var = this.W3;
        if (m22Var != null && !this.r3) {
            boolean J = m22Var.J();
            this.r3 = true;
            ec7 ec7Var = new ec7(this, editTextBoldCursor, z, (byte) 11);
            if (J) {
                j = 200;
            } else {
                j = 0;
            }
            hm.d3(ec7Var, j);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.T0 && i != op7.Z4 && i != op7.F1) {
            if (i == op7.i5) {
                this.E1 = ye7.t1(aec.t0).I0();
                return;
            }
            return;
        }
        l22 l22Var = this.x3;
        if (l22Var != null) {
            l22Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        s12 s12Var;
        q12 q12Var;
        if (!this.v2.q() && !this.J) {
            g22 g22Var = this.v2;
            i52 i52Var = this.q2;
            if (g22Var == i52Var && i52Var != null && !i52Var.L && i52Var.Q0 != null) {
                z = true;
            } else {
                z = false;
            }
            this.r2 = z;
            if (!z && (q12Var = this.B2) != null) {
                hm.t1(q12Var.getEditText());
            }
            if (!this.r2 && (s12Var = this.M2) != null) {
                hm.t1(s12Var.getEditText());
            }
            this.u2.clear();
            e eVar = this.Z1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            if (!this.A4 && eVar != null && this.v2.getSelectedItemsCount() > 0 && !this.z1) {
                if (!this.z4) {
                    this.z4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, eVar.getParentActivity());
                    String M0 = nd6.M0(2131751332, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131751333, null);
                    alertDialog$Builder.j(nd6.M0(2131751339, null), new w02(this, (byte) 0));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    ieVar.setOnCancelListener(new dt0(this, (byte) 3));
                    ieVar.O = new o1(this, (byte) 14);
                    ieVar.show();
                    TextView textView = (TextView) ieVar.c(-1);
                    if (textView != null) {
                        asb.X(textView, brb.q7, this.J0);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                g22[] g22VarArr = this.t2;
                if (i >= g22VarArr.length) {
                    break;
                }
                g22 g22Var2 = g22VarArr[i];
                if (g22Var2 != null && this.v2 != g22Var2) {
                    g22Var2.q();
                }
                i++;
            }
            hm.o3(this, co2.p(brb.v0(brb.a7, this.J0), 0), true, new w02(this, (byte) 10));
            if (eVar != null) {
                hm.l3(this, eVar.isLightStatusBar());
            }
            this.f4 = false;
            super.dismiss();
            this.A4 = false;
        }
    }

    public final void e1() {
        if (this.s0 != null && this.b != null) {
            int Z0 = Z0(false);
            brb.A1(Z0, this.s0);
            h15 h15Var = this.D4;
            if (h15Var.b != Z0) {
                h15Var.a(Z0);
                i02 i02Var = this.s3;
                if (i02Var != null) {
                    i02Var.invalidate();
                }
                o12 o12Var = this.t3;
                if (o12Var != null) {
                    o12Var.invalidate();
                }
            }
            H1();
            this.b.invalidate();
        }
    }

    public final void f1() {
        int i = 0;
        while (true) {
            g22[] g22VarArr = this.t2;
            if (i >= g22VarArr.length) {
                break;
            }
            g22 g22Var = g22VarArr[i];
            if (g22Var != null) {
                g22Var.p();
            }
            i++;
        }
        int i2 = this.G3;
        op7.f(i2).n(this, op7.T0);
        op7.f(i2).n(this, op7.Z4);
        op7.f(i2).n(this, op7.i5);
        op7.f(i2).n(this, op7.F1);
        this.P1 = true;
        q12 q12Var = this.B2;
        if (q12Var != null) {
            q12Var.o();
        }
        s12 s12Var = this.M2;
        if (s12Var != null) {
            s12Var.o();
        }
    }

    public final void g1(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = nec.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = iu6.d0(this.G3).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = nd6.a0("BotRemoveFromMenu", null, 2131752951, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = nd6.M0(2131752950, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = nd6.a0("BotRemoveInlineFromMenu", null, 2131752949, r);
        }
        ieVar.U = hm.S2(a0);
        alertDialog$Builder.j(nd6.M0(2131747526, "OK"), new jf(this, tL_attachMenuBot, user, (byte) 20));
        um8.y("Cancel", 2131752538, alertDialog$Builder, null);
    }

    @Override
    public final boolean h0() {
        TL_wallet.walletTransaction wallettransaction;
        final i52 i52Var = this.q2;
        if (i52Var != null && this.v2 == i52Var) {
            final vr0 vr0Var = new vr0(this, (byte) 2);
            int i = i52Var.n;
            ixc ixcVar = i52Var.S;
            o22 o22Var = i52Var.b;
            AnimatorSet animatorSet = null;
            if (!i52Var.L && (wallettransaction = i52Var.Q0) != null && i52Var.R0 == null && i52Var.S0 == null) {
                if (i52Var.T0) {
                    ytc ytcVar = new ytc();
                    ytcVar.setCurrentAccount(i);
                    e eVar = o22Var.Z1;
                    if (eVar != null && eVar.presentFragment(ytcVar, false, true)) {
                        vxc vxcVar = new vxc(o22Var.c, o22Var.b, ixcVar.getDiamondView(), ytcVar, i52Var.Q0, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                vr0 vr0Var2 = vr0Var;
                                i52 i52Var2 = i52Var;
                                switch (b) {
                                    case 0:
                                        if (!i52Var2.L) {
                                            vr0Var2.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!i52Var2.L) {
                                            vr0Var2.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, o22Var);
                        i52Var.S0 = vxcVar;
                        animatorSet = vxcVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    evc diamondView = ixcVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = o22Var.Z1;
                        if (eVar2 instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (zv1Var.getCurrentAccount() == i && zv1Var.a() == i52Var.r.id && zv1Var.g4 == 0 && zv1Var.getFragmentView() != null && zv1Var.getFragmentView().isAttachedToWindow()) {
                                suc sucVar = new suc(o22Var.c, o22Var.b, ixcVar.getDiamondView(), zv1Var, i52Var.Q0, new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        vr0 vr0Var2 = vr0Var;
                                        i52 i52Var2 = i52Var;
                                        switch (b) {
                                            case 0:
                                                if (!i52Var2.L) {
                                                    vr0Var2.run();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (!i52Var2.L) {
                                                    vr0Var2.run();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                }, o22Var);
                                i52Var.R0 = sucVar;
                                animatorSet = sucVar.m;
                            }
                        }
                    }
                }
            }
            if (animatorSet != null) {
                this.A0 = animatorSet;
                this.B0 = (byte) 2;
                return true;
            }
        }
        return false;
    }

    public final void h1() {
        int i = 0;
        while (true) {
            g22[] g22VarArr = this.t2;
            if (i < g22VarArr.length) {
                g22 g22Var = g22VarArr[i];
                if (g22Var != null) {
                    g22Var.A();
                }
                i++;
            } else {
                this.c4 = true;
                return;
            }
        }
    }

    @Override
    public final boolean i0(View view, int i, int i2, int i3, int i4) {
        boolean z;
        int L;
        int measuredWidth;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        a7d a7dVar = chatAttachAlertPhotoLayout.m0;
        zd zdVar = chatAttachAlertPhotoLayout.k0;
        j62 j62Var = chatAttachAlertPhotoLayout.r;
        TextView textView = chatAttachAlertPhotoLayout.q0;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 < i6) {
            z = true;
        } else {
            z = false;
        }
        int i7 = hm.n;
        if (view == zdVar) {
            if (z) {
                if (j62Var.getVisibility() == 0) {
                    zdVar.layout(0, ow6.x(222.0f, i4, i7), i5, ow6.x(96.0f, i4, i7));
                    return true;
                }
                zdVar.layout(0, ow6.x(126.0f, i4, i7), i5, i4 - i7);
                return true;
            } else if (j62Var.getVisibility() == 0) {
                zdVar.layout(ow6.x(222.0f, i3, i7), 0, i3 - hm.L(96.0f), i6 - i7);
                return true;
            } else {
                zdVar.layout(ow6.x(126.0f, i3, i7), 0, i3, i6 - i7);
                return true;
            }
        } else if (view == a7dVar) {
            if (z) {
                if (j62Var.getVisibility() == 0) {
                    a7dVar.layout(0, ow6.x(310.0f, i4, i7), i5, ow6.x(260.0f, i4, i7));
                    return true;
                }
                a7dVar.layout(0, ow6.x(176.0f, i4, i7), i5, ow6.x(126.0f, i4, i7));
                return true;
            } else if (j62Var.getVisibility() == 0) {
                a7dVar.layout(ow6.x(310.0f, i3, i7), 0, i3 - hm.L(260.0f), i6 - i7);
                return true;
            } else {
                a7dVar.layout(ow6.x(176.0f, i3, i7), 0, i3 - hm.L(126.0f), i6 - i7);
                return true;
            }
        } else if (view == textView) {
            if (z) {
                L = (i5 - textView.getMeasuredWidth()) / 2;
                int L2 = i4 - hm.L(167.0f);
                textView.setRotation(0.0f);
                if (j62Var.getVisibility() == 0) {
                    L2 -= hm.L(96.0f);
                }
                measuredWidth = L2 - i7;
            } else {
                L = i3 - hm.L(167.0f);
                measuredWidth = (textView.getMeasuredWidth() / 2) + (i6 / 2);
                textView.setRotation(-90.0f);
                if (j62Var.getVisibility() == 0) {
                    L -= hm.L(96.0f);
                }
            }
            textView.layout(L, measuredWidth, textView.getMeasuredWidth() + L, textView.getMeasuredHeight() + measuredWidth);
            return true;
        } else if (view != j62Var) {
            return false;
        } else {
            if (z) {
                int x = ow6.x(88.0f, i6, i7);
                view.layout(0, x, view.getMeasuredWidth(), view.getMeasuredHeight() + x);
                return true;
            }
            int L3 = (i + i5) - hm.L(88.0f);
            view.layout(L3, 0, view.getMeasuredWidth() + L3, view.getMeasuredHeight());
            return true;
        }
    }

    public final void i1() {
        int i = 0;
        this.c4 = false;
        while (true) {
            g22[] g22VarArr = this.t2;
            if (i >= g22VarArr.length) {
                break;
            }
            g22 g22Var = g22VarArr[i];
            if (g22Var != null) {
                g22Var.D();
            }
            i++;
        }
        if (isShowing()) {
            this.W3.J();
        }
        l22 l22Var = this.x3;
        if (l22Var != null) {
            l22Var.f();
        }
    }

    @Override
    public final boolean j0(View view, int i, int i2) {
        boolean z;
        WindowInsets windowInsets;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        x62 x62Var = chatAttachAlertPhotoLayout.w;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        j62 j62Var = chatAttachAlertPhotoLayout.r;
        zs zsVar = chatAttachAlertPhotoLayout.s;
        int i3 = 0;
        if (i < i2) {
            z = true;
        } else {
            z = false;
        }
        if (view == chatAttachAlertPhotoLayout.Q) {
            if (chatAttachAlertPhotoLayout.c0 && !chatAttachAlertPhotoLayout.e0) {
                int Q = o22Var.Q() + i;
                if (o22Var.h != null) {
                    i3 = (int) (windowInsets.getSystemWindowInsetRight() * 1.0f);
                }
                chatAttachAlertPhotoLayout.Q.measure(View.MeasureSpec.makeMeasureSpec(i3 + Q, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                return true;
            }
        } else {
            zd zdVar = chatAttachAlertPhotoLayout.k0;
            if (view == zdVar) {
                if (z) {
                    zdVar.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(126.0f), 1073741824));
                    return true;
                }
                zdVar.measure(View.MeasureSpec.makeMeasureSpec(hm.L(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                return true;
            }
            a7d a7dVar = chatAttachAlertPhotoLayout.m0;
            if (view == a7dVar) {
                if (z) {
                    a7dVar.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
                    return true;
                }
                a7dVar.measure(View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                return true;
            } else if (view == j62Var) {
                chatAttachAlertPhotoLayout.K0 = true;
                if (z) {
                    j62Var.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), 1073741824));
                    if (zsVar.o) {
                        j62Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                        zsVar.i1(0);
                        x62Var.f();
                    }
                } else {
                    j62Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                    if (!zsVar.o) {
                        j62Var.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
                        zsVar.i1(1);
                        x62Var.f();
                    }
                }
                chatAttachAlertPhotoLayout.K0 = false;
                return true;
            }
        }
        return false;
    }

    public final void j1() {
        s67 s67Var = this.E3;
        e eVar = this.Z1;
        int i = this.G3;
        if (s67Var != null && s67Var.o5() && !de2.z(i, 24, s67.B0(this.E3.k)) && (eVar instanceof zv1)) {
            zv1 zv1Var = (zv1) eVar;
            e97 e97Var = zv1Var.y5;
            if (e97Var == null) {
                e97Var = e97.b(this.E3.k.suggested_post);
            }
            if (!e0b.R(i, e97Var.a)) {
                zv1Var.xc(e97Var);
                return;
            }
        }
        if (this.E1 - this.F1 < 0) {
            hm.z3(this.t1);
            hm.z3(this.u1);
            try {
                this.F2.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!ye7.t1(i).N3() && ye7.t1(i).m4.p1.f() > this.F1) {
                z1(eVar);
                return;
            }
            return;
        }
        if (this.E3 == null && (eVar instanceof zv1)) {
            zv1 zv1Var2 = (zv1) eVar;
            if (zv1Var2.X7()) {
                jk.J(getContext(), zv1Var2.a(), new w02(this, (byte) 14), this.J0);
                return;
            }
        }
        g22 g22Var = this.v2;
        if (g22Var != this.d2 && g22Var != this.k2) {
            if (!g22Var.K(true, 0, 0, this.K2, b1())) {
                this.A4 = true;
                dismiss();
                return;
            }
            return;
        }
        q1(true, 0, 0, this.K2, b1());
    }

    @Override
    public final boolean k0() {
        int i;
        this.d2.setTranslationX(0.0f);
        this.k3.setAlpha(0.0f);
        this.i3.setAlpha(1.0f);
        this.b.setTranslationY(this.b.getMeasuredHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        this.n4 = animatorSet;
        z12 z12Var = this.l4;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, z12Var, 0.0f, 400.0f));
        this.n4.setDuration(400L);
        this.n4.setStartDelay(20L);
        Float valueOf = Float.valueOf(0.0f);
        z12Var.getClass();
        z12Var.a(this, valueOf);
        this.n4.start();
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D0, 1.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new x02(this, (byte) 3));
        qsa qsaVar = this.m4;
        if (qsaVar != null) {
            qsaVar.d();
        }
        qsa qsaVar2 = new qsa((Object) this.b, (zl4) qsa.p, 0.0f);
        this.m4 = qsaVar2;
        s67 s67Var = this.E3;
        rsa rsaVar = qsaVar2.m;
        if (s67Var != null) {
            rsaVar.a(0.75f);
            this.m4.m.b(350.0f);
        } else {
            rsaVar.a(0.75f);
            this.m4.m.b(350.0f);
        }
        this.m4.h();
        if (this.K) {
            this.c.setLayerType(2, null);
        }
        this.B0 = (byte) 1;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.A0 = animatorSet2;
        ro roVar = to.d;
        if (this.p0) {
            i = this.q0;
        } else {
            i = 0;
        }
        animatorSet2.playTogether(ObjectAnimator.ofInt(this.Z, roVar, i));
        this.A0.setDuration(400L);
        this.A0.setStartDelay(20L);
        this.A0.setInterpolator(this.l0);
        qo qoVar = new qo((int[]) null);
        oo1 oo1Var = new oo1(this, qoVar, this.z0, (byte) 14);
        this.m4.a(new x21(this, oo1Var, (byte) 1));
        this.A0.addListener(new v5(this, oo1Var, (byte) 14));
        qoVar.d();
        op7.e().k(op7.j1, 512);
        this.A0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        v1(0.0f);
        ofFloat2.addUpdateListener(new x02(this, (byte) 4));
        ofFloat2.setStartDelay(25L);
        ofFloat2.setDuration(200L);
        ofFloat2.setInterpolator(r53.f);
        ofFloat2.start();
        return true;
    }

    public final void k1(int i) {
        Activity activity;
        boolean z = true;
        e eVar = this.Z1;
        if (i == 3) {
            if (this.K3 || !G0()) {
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
                l1(true);
            }
        } else if (i == 6 && hm.H1(eVar)) {
            if (this.i2 == null) {
                t52 t52Var = new t52(this, getContext(), this.J0, (this.B1 || this.O3) ? false : false);
                this.i2 = t52Var;
                this.t2[5] = t52Var;
                s52 s52Var = this.t4;
                if (s52Var != null) {
                    t52Var.setDelegate(s52Var);
                } else if (eVar instanceof zv1) {
                    t52Var.setDelegate(new w02(this, (byte) 18));
                }
            }
            B1(this.i2);
        }
    }

    public final void l1(boolean z) {
        if (!this.K3 && z) {
            z82 z82Var = new z82(3, this, this.J0, getContext());
            this.N1 = z82Var;
            B1(z82Var);
        }
        int i = 1;
        if (this.f2 == null) {
            y22 y22Var = new y22(this, this.J0, getContext());
            this.f2 = y22Var;
            this.t2[3] = y22Var;
            y22Var.setupBlurredSearchField(this.E4);
            this.f2.setDelegate(new w02(this, (byte) 17));
            if (this.B1) {
                this.f2.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.Z1;
        if (eVar instanceof zv1) {
            TLRPC.Chat chat = ((zv1) eVar).e;
            y22 y22Var2 = this.f2;
            if ((chat == null || de2.N(chat) || !chat.slowmode_enabled) && this.E3 == null) {
                i = -1;
            }
            y22Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            B1(this.f2);
        }
    }

    @Override
    public final void m0() {
        if (this.v2.s()) {
            dismiss();
        }
    }

    public final void m1() {
        boolean z;
        if (!this.N3) {
            z82 z82Var = new z82(5, this, this.J0, getContext());
            this.N1 = z82Var;
            B1(z82Var);
        }
        if (this.e2 == null) {
            c42 c42Var = new c42(this, this.J0, getContext());
            this.e2 = c42Var;
            this.t2[2] = c42Var;
            c42Var.setupBlurredSearchField(this.E4);
            this.e2.setDelegate(new x12(this));
        }
        e eVar = this.Z1;
        if (eVar instanceof zv1) {
            TLRPC.Chat chat = ((zv1) eVar).e;
            c42 c42Var2 = this.e2;
            if (chat != null && !de2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            c42Var2.setMultipleSelectionAllowed(z);
        }
        B1(this.e2);
    }

    public final void n1(boolean z) {
        int i;
        if (!this.H3 && z) {
            z82 z82Var = new z82(4, this, this.J0, getContext());
            this.N1 = z82Var;
            B1(z82Var);
        }
        boolean z2 = false;
        if (this.j2 == null) {
            if (this.H1) {
                i = 2;
            } else {
                i = 0;
            }
            v42 v42Var = new v42(i, this, this.J0, getContext());
            this.j2 = v42Var;
            this.t2[4] = v42Var;
            v42Var.setDelegate(new y12(this));
        }
        int i2 = 1;
        if (this.B1) {
            this.j2.setMaxSelectedFiles(1);
        } else {
            e eVar = this.Z1;
            if (eVar instanceof zv1) {
                TLRPC.Chat chat = ((zv1) eVar).e;
                v42 v42Var2 = this.j2;
                if ((chat == null || de2.N(chat) || !chat.slowmode_enabled) && this.E3 == null) {
                    i2 = -1;
                }
                v42Var2.setMaxSelectedFiles(i2);
            } else {
                this.j2.setMaxSelectedFiles(this.P3);
                v42 v42Var3 = this.j2;
                if (!this.H1 && !this.Q1) {
                    z2 = true;
                }
                v42Var3.setCanSelectOnlyImageFiles(z2);
            }
        }
        v42 v42Var4 = this.j2;
        v42Var4.e0 = this.H1;
        if (z) {
            B1(v42Var4);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.M1.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        x20 x20Var = this.U2;
        if (x20Var.o0) {
            x20Var.p(true);
        } else if (this.v2.k()) {
        } else {
            if (V0() != null && V0().e) {
                V0().k(true);
            } else {
                super.onBackPressed();
            }
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.Z1;
        if (eVar != null) {
            hm.l3(this, eVar.isLightStatusBar());
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.v2.G(i)) {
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
            ((LaunchActivity) context).A0.add(this.M1);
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
            ((LaunchActivity) context).A0.remove(this.M1);
        }
    }

    public final void p1() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        x20 x20Var = this.U2;
        int i = 1;
        if (x20Var.o0) {
            x20Var.p(true);
        }
        this.e2 = null;
        this.m2 = null;
        this.f2 = null;
        this.g2 = null;
        this.h2 = null;
        this.i2 = null;
        this.j2 = null;
        this.q2 = null;
        while (true) {
            g22[] g22VarArr = this.t2;
            if (i >= g22VarArr.length) {
                break;
            }
            g22 g22Var = g22VarArr[i];
            if (g22Var != null) {
                g22Var.p();
                this.b.removeView(g22VarArr[i]);
                g22VarArr[i] = null;
            }
            i++;
        }
        E1(false, false);
        super.H();
        if (this.r2) {
            this.r2 = false;
            this.s2 = 0.0f;
            e eVar = this.Z1;
            if (eVar != null && eVar.getFragmentView() != null) {
                View fragmentView = eVar.getFragmentView();
                WeakHashMap weakHashMap = lkc.a;
                bkc.c(fragmentView);
            }
        }
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            I0();
            rm0 rm0Var = this.V1;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            int v0 = brb.v0(brb.j5, this.J0);
            r7 r7Var = this.h3;
            if (r7Var != null && v0 != this.o4) {
                this.o4 = v0;
                r7Var.setIconColor(v0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final boolean q1(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.F3) {
            return false;
        }
        e eVar = this.Z1;
        if (eVar instanceof zv1) {
            zv1 zv1Var = (zv1) eVar;
            TLRPC.Chat chat = zv1Var.e;
            if (zv1Var.i() != null || ((de2.T(chat) && chat.megagroup) || !de2.T(chat))) {
                SharedPreferences.Editor edit = ye7.t1(this.G3).X3.edit();
                edit.putBoolean("silent_" + zv1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (H0(V0().getText())) {
            return true;
        }
        F0();
        if (this.q1.f) {
            this.F3 = true;
            this.W3.H0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long W0 = W0();
        g22 g22Var = this.v2;
        if (g22Var != null) {
            i3 = g22Var.getSelectedItemsCount();
        }
        return jk.Y(this.G3, W0, S0() + i3, new rfc() {
            @Override
            public final void a(Object obj) {
                o22 o22Var = o22.this;
                o22Var.F3 = true;
                o22Var.W3.H0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void r1(boolean z, boolean z2) {
        final boolean z3;
        boolean z4;
        final boolean z5;
        int i;
        float f;
        float f2;
        float measuredHeight;
        this.l1.a(z, z2);
        qv3 V0 = V0();
        this.W1 = z;
        qv3 V02 = V0();
        int i2 = 0;
        if (this.A2.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        g22 g22Var = this.v2;
        if (g22Var != this.d2 && g22Var != this.k2) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (this.W1 && z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i3 = 8;
        m12 m12Var = this.L2;
        float f3 = 1.0f;
        p12 p12Var = this.z2;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            m12Var.setVisibility(i3);
            ViewPropertyAnimator animate = m12Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).setUpdateListener(new x02(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final o22 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    o22 o22Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z7 || !z6) {
                                o22Var.L2.setVisibility(8);
                            }
                            o22Var.M1();
                            return;
                        default:
                            if (z7 || !z6) {
                                o22Var.z2.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            p12Var.setVisibility(0);
            ViewPropertyAnimator animate2 = p12Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = p12Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(r53Var).setUpdateListener(new x02(this, (byte) 1)).withEndAction(new Runnable(this) {
                public final o22 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    o22 o22Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z7 || !z6) {
                                o22Var.L2.setVisibility(8);
                            }
                            o22Var.M1();
                            return;
                        default:
                            if (z7 || !z6) {
                                o22Var.z2.setVisibility(8);
                                return;
                            }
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
            m12Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            m12Var.setAlpha(f);
            M1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            p12Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = p12Var.getMeasuredHeight();
            }
            p12Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            p12Var.setVisibility(i2);
        }
        if (V0 != V02) {
            V0.k(true);
            V02.setText(hn.cloneSpans(V0.getText()));
            V02.getEditText().setAllowTextEntitiesIntersection(V0.getEditText().getAllowTextEntitiesIntersection());
            if (V0.getEditText().isFocused()) {
                V02.getEditText().requestFocus();
                V02.getEditText().setSelection(V0.getEditText().getSelectionStart(), V0.getEditText().getSelectionEnd());
            }
        }
        hm.c3(new vr0(this, (byte) 1));
    }

    @Override
    public final void s0(boolean z) {
        this.r0 = true;
    }

    public final void s1(int i, s67 s67Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (s67Var != null && (chatAttachAlertPhotoLayout = this.d2) != null) {
            chatAttachAlertPhotoLayout.b0();
        }
        if (this.E3 == s67Var && this.D3 == i) {
            return;
        }
        this.E3 = s67Var;
        if (s67Var != null && s67Var.z2()) {
            if (this.E3.I3()) {
                i = 2;
            } else if (this.E3.U2()) {
                i = 1;
            } else {
                i = 0;
            }
        }
        this.D3 = i;
        if (this.E3 != null) {
            this.P3 = 1;
            this.Q3 = false;
        } else {
            this.P3 = -1;
            this.Q3 = true;
        }
        this.x3.f();
        G1(0);
    }

    @Override
    public final void show() {
        boolean z;
        super.show();
        this.F3 = false;
        e eVar = this.Z1;
        if (eVar instanceof zv1) {
            this.i0 = ((zv1) eVar).Y7();
        }
        H1();
        this.p3 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int p = co2.p(brb.v0(brb.a7, this.J0), 0);
            this.H0 = p;
            hm.o3(this, p, false, null);
            if (hm.B(this.H0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            hm.i3(this, z);
        }
        if (this.j4) {
            this.j4 = false;
            x20 x20Var = this.U2;
            x20Var.updateColors();
            x20Var.invalidate();
            e1();
        }
    }

    public final void t1(float f) {
        int i;
        float translationY = this.b.getTranslationY() - this.s2;
        this.s2 = this.b.getHeight() * f;
        this.b.setTranslationY(translationY);
        i52 i52Var = this.q2;
        if (i52Var != null) {
            i52Var.setSendTransitionProgress(f);
        }
        if (this.p0) {
            i = Math.round((1.0f - f) * this.q0);
        } else {
            i = 0;
        }
        this.Z.setAlpha(i);
        this.D0 = 1.0f - f;
        this.c.invalidate();
    }

    public final void u1(int i, boolean z) {
        if (this.E3 != null) {
            return;
        }
        this.P3 = i;
        this.Q3 = z;
    }

    public final void v1(float f) {
        boolean z = false;
        int p = co2.p(brb.v0(brb.a7, this.J0), Math.min(255, Math.max(0, (int) (f * 255.0f))));
        this.H0 = p;
        hm.o3(this, p, false, null);
        if (hm.B(this.H0) > 0.721d) {
            z = true;
        }
        hm.i3(this, z);
        this.c.invalidate();
    }

    @Override
    public final void w() {
        this.v2.x();
        hm.g2(nd6.M0(2131754917, "AccDescrAttachButton"));
        this.p3 = true;
        if (!this.J3 && !this.I3) {
            G0();
        }
    }

    public final void w1(String str) {
        boolean z = true;
        this.N2 = (byte) 1;
        this.z1 = true;
        this.P2 = false;
        this.J3 = false;
        this.u3.setVisibility(8);
        this.g3.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (chatAttachAlertPhotoLayout != null) {
            o22 o22Var = chatAttachAlertPhotoLayout.b;
            if (o22Var.N2 == 0 || o22Var.z1) {
                z = false;
            }
            chatAttachAlertPhotoLayout.l1 = z;
        }
    }

    @Override
    public final boolean x() {
        return true;
    }

    public final void x1(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.x1(boolean):void");
    }

    public final void y1(long r26, java.lang.String r28, boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.y1(long, java.lang.String, boolean, boolean):void");
    }

    public final void z1(e eVar) {
        if ((eVar instanceof zv1) && de2.V(((zv1) eVar).e)) {
            new d41(this.o3, this.J0).f(ye7.t1(this.G3).m4.p1.f(), new zy1(this, eVar, (byte) 6)).j();
        }
    }

    @Override
    public final void X(float f, int i) {
    }

    public o22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
