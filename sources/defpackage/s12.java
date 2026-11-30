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
import org.telegram.messenger.MediaController;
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
public class s12 extends nx0 implements ap7, ix0, b94 {
    public static final int G4 = 0;
    public boolean A1;
    public final p02 A2;
    public boolean A3;
    public boolean A4;
    public boolean B1;
    public final u02 B2;
    public final hn B3;
    public ob1 B4;
    public int C1;
    public final ImageView C2;
    public float C3;
    public final dr3 C4;
    public c D1;
    public final int[] D2;
    public int D3;
    public final l05 D4;
    public int E1;
    public final p02 E2;
    public y57 E3;
    public final ll0 E4;
    public int F1;
    public final z02 F2;
    public boolean F3;
    public final mr0 F4;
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
    public wo5 K1;
    public long K2;
    public boolean K3;
    public boolean L1;
    public final q02 L2;
    public boolean L3;
    public final e18 M1;
    public final w02 M2;
    public boolean M3;
    public c82 N1;
    public byte N2;
    public boolean N3;
    public yo5 O1;
    public yf0 O2;
    public boolean O3;
    public boolean P1;
    public boolean P2;
    public int P3;
    public boolean Q1;
    public boolean Q2;
    public boolean Q3;
    public p32 R1;
    public boolean R2;
    public boolean R3;
    public z12 S1;
    public final float S2;
    public float S3;
    public long T1;
    public long T2;
    public float T3;
    public boolean U1;
    public final x10 U2;
    public ValueAnimator U3;
    public final rl0 V1;
    public AnimatorSet V2;
    public int V3;
    public boolean W1;
    public AnimatorSet W2;
    public q12 W3;
    public float X1;
    public final r7 X2;
    public u62 X3;
    public final d12 Y1;
    public final wi7 Y2;
    public final int[] Y3;
    public final e Z1;
    public final r7 Z2;
    public int Z3;
    public final boolean a2;
    public jh5 a3;
    public float a4;
    public rx1 b2;
    public final r7 b3;
    public float b4;
    public boolean c2;
    public final t8 c3;
    public boolean c4;
    public final ChatAttachAlertPhotoLayout d2;
    public float d3;
    public float d4;
    public g32 e2;
    public float e3;
    public final boolean e4;
    public c22 f2;
    public final p02 f3;
    public boolean f4;
    public g72 g2;
    public final TextView g3;
    public final ArrayList g4;
    public g72 h2;
    public final r7 h3;
    public final Rect h4;
    public x42 i2;
    public final LinearLayout i3;
    public float i4;
    public z32 j2;
    public final ImageView j3;
    public boolean j4;
    public i62 k2;
    public final LinearLayout k3;
    public int k4;
    public final fm0 l1;
    public r22 l2;
    public final TextView l3;
    public final d12 l4;
    public final fm0 m1;
    public l72 m2;
    public float m3;
    public hsa m4;
    public final fm0 n1;
    public a42 n2;
    public boolean n3;
    public AnimatorSet n4;
    public final fm0 o1;
    public a42 o2;
    public final f12 o3;
    public int o4;
    public final fm0 p1;
    public b82 p2;
    public boolean p3;
    public int p4;
    public final fm0 q1;
    public m42 q2;
    public Object q3;
    public boolean q4;
    public final fd9 r1;
    public boolean r2;
    public boolean r3;
    public boolean r4;
    public av1 s1;
    public float s2;
    public final mz1 s3;
    public boolean s4;
    public final hn t1;
    public final k12[] t2;
    public final s02 t3;
    public w42 t4;
    public final hn u1;
    public final LongSparseArray u2;
    public final p02 u3;
    public boolean u4;
    public final ImageView v1;
    public k12 v2;
    public final r02 v3;
    public boolean v4;
    public final gc w1;
    public k12 w2;
    public final a66 w3;
    public File w4;
    public final ImageView x1;
    public final jl0 x2;
    public final p12 x3;
    public double[] x4;
    public final gc y1;
    public final jl0 y2;
    public boolean y3;
    public boolean y4;
    public boolean z1;
    public final t02 z2;
    public final RadialProgressView z3;
    public boolean z4;

    public s12(Context context, e eVar, boolean z, boolean z2, boolean z3, final kqb kqbVar) {
        super(1, kqbVar, context, false);
        ll0 ll0Var;
        ll0 ll0Var2;
        boolean z4;
        r7 r7Var;
        t8 t8Var;
        float f;
        int i;
        int M;
        t43 t43Var = t43.h;
        this.l1 = new fm0(0, this, t43Var, 380L, false);
        this.m1 = new fm0(1, this, t43Var, 380L, false);
        this.n1 = new fm0(2, this, t43Var, 380L, false);
        this.o1 = new fm0(3, this, t43Var, 380L, false);
        this.p1 = new fm0(4, this, t43Var, 380L, true);
        this.q1 = new fm0(5, this, t43Var, 320L, false);
        fd9 fd9Var = new fd9(new a02(this, (byte) 1), t43Var, 380L);
        this.r1 = fd9Var;
        this.G1 = false;
        this.H1 = false;
        this.I1 = false;
        this.J1 = false;
        this.X1 = 0.0f;
        this.Y1 = new d12(this, (byte) 0);
        this.c2 = false;
        k12[] k12VarArr = new k12[12];
        this.t2 = k12VarArr;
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
        int i2 = pdc.t0;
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
        this.V3 = gl.M(85.0f);
        this.Y3 = new int[2];
        new Paint(1);
        this.f4 = false;
        ArrayList arrayList = new ArrayList();
        this.g4 = arrayList;
        Rect rect = new Rect();
        this.h4 = rect;
        this.l4 = new d12(this, (byte) 1);
        this.r4 = true;
        this.s4 = false;
        this.z4 = false;
        this.A4 = false;
        this.y = true;
        l05 l05Var = new l05();
        this.D4 = l05Var;
        l05Var.a(pqb.v0(pqb.d6, this.J0));
        this.X0.E.add(new qz4(l05Var, new a02(this, (byte) 3)));
        if (Build.VERSION.SDK_INT >= 31 && kha.f()) {
            dr3 dr3Var = new dr3(false);
            this.C4 = dr3Var;
            this.X0.a(dr3Var);
            o05 o05Var = new o05(l05Var);
            o05Var.f = l05Var;
            o05Var.d = dr3Var;
            o05Var.e = -2;
            o05 o05Var2 = new o05(null);
            o05Var2.f = l05Var;
            o05Var2.d = dr3Var;
            o05Var2.e = -3;
            ll0Var = new ll0(o05Var, o05Var, o05Var);
            this.E4 = ll0Var;
            ll0Var.k = true;
            if (l96.e(262144)) {
                M = gl.M(8.0f);
            } else {
                M = gl.M(48.0f);
            }
            ll0Var.d = M;
            ll0Var.e = M;
            ll0Var2 = new ll0(o05Var2, o05Var2, o05Var2);
            ll0Var2.k = true;
            int M2 = gl.M(48.0f);
            ll0Var2.d = M2;
            ll0Var2.e = M2;
        } else {
            this.C4 = null;
            ll0Var = new ll0(l05Var, l05Var, l05Var);
            this.E4 = ll0Var;
            ll0Var2 = new ll0(l05Var, l05Var, l05Var);
        }
        ll0 ll0Var3 = ll0Var;
        ll0 ll0Var4 = new ll0(l05Var, l05Var, l05Var);
        this.F4 = new mr0(this, (byte) 3);
        this.e4 = z;
        if ((eVar instanceof cv1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.a2 = z4;
        this.l0 = new OvershootInterpolator(0.7f);
        this.Z1 = eVar;
        this.G = true;
        this.z0 = this;
        ep7.f(i2).b(this, ep7.T0);
        ep7.f(i2).b(this, ep7.Z4);
        ep7.f(i2).b(this, ep7.i5);
        ep7.f(i2).b(this, ep7.F1);
        arrayList.add(rect);
        f12 f12Var = new f12(this, context);
        this.o3 = f12Var;
        f12Var.setDelegate(new g12(this));
        this.b = f12Var;
        f12Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.setPadding(i3, 0, i3, 0);
        x10 x10Var = new x10(this, context, kqbVar, (byte) 1);
        this.U2 = x10Var;
        x10Var.d1 = true;
        x10Var.setForcedMenuWidth(gl.M(46.0f));
        x10Var.setBackButtonDrawable(new gd0(false));
        int i4 = pqb.j5;
        nrb.l(x10Var, 1, i4, kqbVar);
        int i5 = pqb.I5;
        nrb.l(x10Var, 3, i5, kqbVar);
        nrb.l(x10Var, 5, i4, kqbVar);
        x10Var.setOccupyStatusBar(true);
        x10Var.setAlpha(0.0f);
        x10Var.setActionBarMenuOnItemClick(new r8(this, (byte) 23));
        ll0 ll0Var5 = ll0Var2;
        r7 r7Var2 = new r7(context, null, 0, pqb.v0(i4, this.J0), false, kqbVar);
        this.X2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(2131231250);
        r7Var2.setContentDescription(sc6.M0(2131754834, null));
        r7Var2.setVisibility(4);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setSubMenuOpenSide(2);
        r7Var2.setDelegate(new a02(this, (byte) 9));
        r7Var2.setAdditionalYOffset(gl.M(72.0f));
        r7Var2.setTranslationX(gl.M(1.0f));
        hf0 f0 = pqb.f0(pqb.v0(i5, this.J0), 6, -1);
        jrb M3 = nrb.M(i5);
        r7Var2.setBackground(f0);
        nrb.j(r7Var2, f0, null, M3, kqbVar);
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var3 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i6 = 2131748578;
                            } else {
                                i6 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i6, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var3.getWidth() / 2.0f) + r7Var3.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        r7 r7Var3 = new r7(context, null, 0, pqb.v0(i4, this.J0), false, kqbVar);
        this.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        wi7 wi7Var = new wi7();
        this.Y2 = wi7Var;
        r7Var3.setIcon(wi7Var);
        r7Var3.setContentDescription(sc6.M0(2131754834, null));
        r7Var3.setVisibility(8);
        r7Var3.setAlpha(0.0f);
        r7Var3.setScaleX(0.6f);
        r7Var3.setScaleY(0.6f);
        r7Var3.setAdditionalYOffset(gl.M(72.0f));
        r7Var3.setTranslationX(-gl.M(3.0f));
        hf0 f02 = pqb.f0(pqb.v0(i5, this.J0), 6, -1);
        jrb M4 = nrb.M(i5);
        r7Var3.setBackground(f02);
        nrb.j(r7Var3, f02, null, M4, kqbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i6 = 2131748578;
                            } else {
                                i6 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i6, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        t8 t8Var2 = new t8(this, context);
        nrb.X(t8Var2, pqb.Ji, kqbVar);
        t8Var2.setText(sc6.M0(2131751710, null));
        t8Var2.setTypeface(gl.o());
        t8Var2.setTextSize(1, 14.0f);
        t8Var2.setVisibility(4);
        t8Var2.setAlpha(0.0f);
        t8Var2.setGravity(17);
        t8Var2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        t8Var2.setTranslationX(-gl.M(12.0f));
        t8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i6 = 2131748578;
                            } else {
                                i6 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i6, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        g1f.a(t8Var2);
        this.c3 = t8Var2;
        H1();
        if (eVar != null) {
            r7Var = r7Var3;
            t8Var = t8Var2;
            f = 14.0f;
            r7 r7Var4 = new r7(context, null, 0, pqb.v0(i4, this.J0), false, kqbVar);
            this.b3 = r7Var4;
            r7Var4.setLongClickEnabled(false);
            r7Var4.setIcon(2131232505);
            r7Var4.setContentDescription(sc6.M0(2131745556, null));
            r7Var4.setVisibility(4);
            r7Var4.setAlpha(0.0f);
            r7Var4.setTranslationX(-gl.M(42.0f));
            hf0 f03 = pqb.f0(pqb.v0(i5, this.J0), 6, -1);
            jrb M5 = nrb.M(i5);
            r7Var4.setBackground(f03);
            nrb.j(r7Var4, f03, null, M5, kqbVar);
            r7Var4.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            r7Var = r7Var3;
            t8Var = t8Var2;
            f = 14.0f;
        }
        r7 r7Var5 = new r7(context, null, 0, pqb.v0(i4, this.J0), false, kqbVar);
        this.h3 = r7Var5;
        r7Var5.setLongClickEnabled(false);
        r7Var5.setIcon(2131231250);
        r7Var5.setContentDescription(sc6.M0(2131754834, null));
        r7Var5.setVisibility(8);
        hf0 f04 = pqb.f0(pqb.v0(i5, this.J0), 3, -1);
        jrb M6 = nrb.M(i5);
        r7Var5.setBackground(f04);
        nrb.j(r7Var5, f04, null, M6, kqbVar);
        r7Var5.e(1, 2131232052, sc6.M0(2131744526, null)).setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                cv1 cv1Var;
                byte b = r3;
                kqb kqbVar2 = kqbVar;
                final s12 s12Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b) {
                    case 0:
                        u02 u02Var = s12Var.B2;
                        if (u02Var != null) {
                            ce7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(s12Var.getContext(), kqbVar2);
                            b1Var.q1(u02Var.getText());
                            b1Var.e2 = new gfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.B2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            w02 w02Var = s12Var2.M2;
                                            w02Var.setText(charSequence);
                                            w02Var.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = s12Var.T1;
                            if (s12Var.E3 == null) {
                                z6 = false;
                            }
                            b1Var.o1(j, z6, new h02(s12Var, (byte) 0));
                            b1Var.show();
                            return;
                        }
                        return;
                    case 1:
                        w02 w02Var = s12Var.M2;
                        if (w02Var != null) {
                            ce7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(s12Var.getContext(), kqbVar2);
                            b1Var2.q1(w02Var.getText());
                            b1Var2.e2 = new gfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.B2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            w02 w02Var2 = s12Var2.M2;
                                            w02Var2.setText(charSequence);
                                            w02Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = s12Var.T1;
                            if (s12Var.E3 != null) {
                                z5 = true;
                            }
                            b1Var2.o1(j2, z5, new h02(s12Var, (byte) 1));
                            b1Var2.show();
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = s12Var.Z1;
                        q0.T1(null, eVar2, kqbVar2);
                        PhotoViewer.q0().U1(s12Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i6 = s12Var.P3;
                        boolean z7 = s12Var.Q3;
                        q02.h = i6;
                        q02.n = z7;
                        if (!s12Var.W3.o()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            gl.u1(s12Var.c.findFocus());
                        }
                        File w = rab.w(s12Var.G3, "webp");
                        Point point = gl.q;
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
                            yc4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        rp6 rp6Var = new rp6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(rp6Var);
                        PhotoViewer q03 = PhotoViewer.q0();
                        j12 j12Var = new j12(s12Var, rp6Var);
                        if (eVar2 instanceof cv1) {
                            cv1Var = (cv1) eVar2;
                        } else {
                            cv1Var = null;
                        }
                        q03.o1(arrayList2, 0, 11, false, j12Var, cv1Var);
                        if (s12Var.A1) {
                            PhotoViewer.q0().U(null, null, true, s12Var.D1);
                            return;
                        }
                        return;
                }
            }
        });
        r7Var5.setMenuYOffset(gl.M(-12.0f));
        r7Var5.setAdditionalXOffset(gl.M(12.0f));
        r7Var5.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i6 = 2131748578;
                            } else {
                                i6 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i6, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        p02 p02Var = new p02(this, context, (byte) 0);
        this.f3 = p02Var;
        p02Var.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.F.getChildAt(i7);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i6 = 2131748578;
                            } else {
                                i6 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i6, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        p02Var.setAlpha(0.0f);
        p02Var.setVisibility(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.i3 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.g3 = textView;
        me4.w(textView, i4, kqbVar, 1, 16.0f);
        textView.setGravity(19);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, que.r(-2, -2, 16));
        ImageView imageView = new ImageView(context);
        this.j3 = imageView;
        Drawable mutate = getContext().getResources().getDrawable(2131230878).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.x(imageView, mutate, i4, kqbVar, mode);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        linearLayout.addView(imageView, que.t(-2, -2, 16, 4, 1, 0, 0));
        linearLayout.setAlpha(1.0f);
        p02Var.addView(linearLayout, que.c(-1.0f, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.k3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView2 = new ImageView(context);
        Drawable mutate2 = getContext().getResources().getDrawable(2131230877).mutate();
        nrb.x(imageView2, mutate2, i4, kqbVar, mode);
        imageView2.setImageDrawable(mutate2);
        linearLayout2.addView(imageView2, que.t(-2, -2, 16, 0, 1, 4, 0));
        TextView textView2 = new TextView(context);
        this.l3 = textView2;
        me4.w(textView2, i4, kqbVar, 1, 16.0f);
        ck9.q(textView2, 19, "AttachMediaPreview", 2131753943);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.addView(textView2, que.r(-2, -2, 16));
        p02Var.addView(linearLayout2, que.c(-1.0f, -2));
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, kqbVar);
        this.d2 = chatAttachAlertPhotoLayout;
        k12VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.v2 = chatAttachAlertPhotoLayout;
        this.T2 = 1L;
        this.b.addView(chatAttachAlertPhotoLayout, que.c(-1.0f, -1));
        mz1 mz1Var = new mz1(context);
        this.s3 = mz1Var;
        mz1Var.setup(ll0Var4);
        mz1Var.setFadeTopAlpha(0);
        mz1Var.setFadeHeightTop(gl.M(48.0f));
        mz1Var.setFadeHeightBottom(gl.M(48.0f));
        mz1Var.setFadeZoneTop(gl.M(5.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m);
        this.b.addView(mz1Var, que.g());
        this.b.addView(p02Var, que.d(-1, -2.0f, 51, 23.0f, 0.0f, 21.0f, 0.0f));
        q02 q02Var = new q02(context);
        this.L2 = q02Var;
        this.b.addView(q02Var, que.e(-1, -2, 55));
        this.b.addView(x10Var, que.c(-2.0f, -1));
        this.b.addView(r7Var2, que.e(48, 48, 53));
        this.b.addView(r7Var, que.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
        r7 r7Var6 = this.b3;
        if (r7Var6 != null) {
            this.b.addView(r7Var6, que.e(48, 48, 53));
        }
        p02Var.addView(r7Var5, que.d(32, 32.0f, 21, 0.0f, 0.0f, 0.0f, 8.0f));
        this.b.addView(t8Var, que.e(-2, 48, 53));
        p02 p02Var2 = new p02(this, context, (byte) 1);
        this.u3 = p02Var2;
        r02 r02Var = new r02(context, (byte) 0);
        this.v3 = r02Var;
        r02Var.setClipChildren(true);
        r02Var.setClipToPadding(false);
        p12 p12Var = new p12(this, context);
        this.x3 = p12Var;
        r02Var.setAdapter(p12Var);
        a66 a66Var = new a66(0, false);
        this.w3 = a66Var;
        r02Var.setLayoutManager(a66Var);
        r02Var.setVerticalScrollBarEnabled(false);
        r02Var.setHorizontalScrollBarEnabled(false);
        r02Var.setItemAnimator(null);
        r02Var.setLayoutAnimation(null);
        nrb.l(r02Var, 21, pqb.A5, kqbVar);
        r02Var.z2 = true;
        r02Var.setOverScrollMode(2);
        sz4 sz4Var = this.X0;
        ll0Var3.j = sz4Var;
        ll0Var5.j = sz4Var;
        ll0Var4.j = sz4Var;
        s02 s02Var = new s02(this, context, (byte) 0);
        this.t3 = s02Var;
        rl0 rl0Var = new rl0(ll0Var4.c(s02Var, null, false));
        this.V1 = rl0Var;
        if (kha.f()) {
            l96.e(262144);
        }
        rl0Var.b(gl.M(72.0f), true);
        this.b.addView(s02Var, que.g());
        jl0 c = ll0Var3.c(p02Var2, awd.g(kqbVar), false);
        c.s(gl.M(28.0f));
        c.r(gl.M(7.0f));
        p02Var2.setBackground(c);
        r02Var.setPadding(gl.M(11.0f), gl.M(11.0f), gl.M(11.0f), gl.M(11.0f));
        r02Var.setClipToOutline(true);
        xi xiVar = pkc.a;
        r02Var.setOutlineProvider(new nkc(gl.M(11.0f), gl.M(28.0f)));
        r02Var.setImportantForAccessibility(1);
        p02Var2.addView(r02Var, que.g());
        this.b.addView(p02Var2, que.e(-1, 70, 81));
        r02Var.setOnItemClickListener(new l0(this, kqbVar, (byte) 8));
        r02Var.setOnItemLongClickListener(new a02(this, (byte) 2));
        hn hnVar = new hn(context, true, false, true);
        this.B3 = hnVar;
        hnVar.setVisibility(8);
        hnVar.setAlpha(0.0f);
        hnVar.setGravity(17);
        hnVar.setTypeface(gl.o());
        int M7 = gl.M(16.0f);
        hnVar.setPadding(M7, 0, M7, 0);
        hnVar.setTextSize(gl.M(f));
        hnVar.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i6;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i7);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout2.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i6 = 2131748578;
                            } else {
                                i6 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i6, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        this.b.addView(hnVar, que.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.z3 = radialProgressView;
        radialProgressView.setSize(gl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.b.addView(radialProgressView, que.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView3 = new ImageView(context);
        this.C2 = imageView3;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        int i6 = pqb.z6;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView3, i6, kqbVar, mode2);
        imageView3.setImageResource(2131231845);
        imageView3.setVisibility(8);
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i62;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.F.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i7);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout2.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i62 = 2131748578;
                            } else {
                                i62 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i62, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        p02 p02Var3 = new p02(this, context, (byte) 2);
        this.A2 = p02Var3;
        t02 t02Var = new t02(this, context);
        this.z2 = t02Var;
        p02Var3.addView(t02Var, que.e(-1, -1, 119));
        jl0 c2 = ll0Var5.c(f12Var, awd.n(kqbVar), false);
        this.x2 = c2;
        c2.U = true;
        c2.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
        c2.v(gl.M(32.0f));
        c2.S.g = 0.4f;
        c2.o();
        jl0 c3 = ll0Var3.c(t02Var, awd.n(kqbVar), false);
        this.y2 = c3;
        c3.s(gl.M(22.0f));
        c3.r(gl.M(7.0f));
        t02Var.setPadding(gl.M(7.0f), gl.M(5.0f), gl.M(7.0f), gl.M(5.0f));
        p02Var3.setWillNotDraw(false);
        p02Var3.setVisibility(4);
        p02Var3.setAlpha(0.0f);
        this.b.addView(p02Var3, que.e(-1, -2, 83));
        p02Var3.setOnTouchListener(new e02((byte) 0));
        hn hnVar2 = new hn(context, false, false, false);
        this.t1 = hnVar2;
        hnVar2.setAllowCancel(true);
        hnVar2.setScaleProperty(0.6f);
        hnVar2.setVisibility(8);
        hnVar2.setTextSize(gl.M(15.0f));
        int i7 = pqb.y6;
        nrb.U(hnVar2, i7, kqbVar);
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        t02Var.addView(hnVar2, que.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView4 = new ImageView(context);
        this.v1 = imageView4;
        gc gcVar = new gc(context);
        this.w1 = gcVar;
        imageView4.setImageDrawable(gcVar);
        imageView4.setScaleType(scaleType);
        int i8 = pqb.Nl;
        nrb.s(imageView4, i8, kqbVar, mode);
        int i9 = pqb.i6;
        hf0 f05 = pqb.f0(pqb.v0(i9, this.J0), 1, gl.M(16.0f));
        jrb M8 = nrb.M(i9);
        imageView4.setBackground(f05);
        nrb.j(imageView4, f05, null, M8, kqbVar);
        t02Var.addView(imageView4, que.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(sc6.M0(2131755003, null));
        g1f.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                cv1 cv1Var;
                byte b = r3;
                kqb kqbVar2 = kqbVar;
                final s12 s12Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b) {
                    case 0:
                        u02 u02Var = s12Var.B2;
                        if (u02Var != null) {
                            ce7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(s12Var.getContext(), kqbVar2);
                            b1Var.q1(u02Var.getText());
                            b1Var.e2 = new gfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.B2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            w02 w02Var2 = s12Var2.M2;
                                            w02Var2.setText(charSequence);
                                            w02Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = s12Var.T1;
                            if (s12Var.E3 == null) {
                                z6 = false;
                            }
                            b1Var.o1(j, z6, new h02(s12Var, (byte) 0));
                            b1Var.show();
                            return;
                        }
                        return;
                    case 1:
                        w02 w02Var = s12Var.M2;
                        if (w02Var != null) {
                            ce7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(s12Var.getContext(), kqbVar2);
                            b1Var2.q1(w02Var.getText());
                            b1Var2.e2 = new gfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            u02 u02Var2 = s12Var2.B2;
                                            u02Var2.setText(charSequence);
                                            u02Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            w02 w02Var2 = s12Var2.M2;
                                            w02Var2.setText(charSequence);
                                            w02Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = s12Var.T1;
                            if (s12Var.E3 != null) {
                                z5 = true;
                            }
                            b1Var2.o1(j2, z5, new h02(s12Var, (byte) 1));
                            b1Var2.show();
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = s12Var.Z1;
                        q0.T1(null, eVar2, kqbVar2);
                        PhotoViewer.q0().U1(s12Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i62 = s12Var.P3;
                        boolean z7 = s12Var.Q3;
                        q02.h = i62;
                        q02.n = z7;
                        if (!s12Var.W3.o()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            gl.u1(s12Var.c.findFocus());
                        }
                        File w = rab.w(s12Var.G3, "webp");
                        Point point = gl.q;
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
                            yc4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        rp6 rp6Var = new rp6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(rp6Var);
                        PhotoViewer q03 = PhotoViewer.q0();
                        j12 j12Var = new j12(s12Var, rp6Var);
                        if (eVar2 instanceof cv1) {
                            cv1Var = (cv1) eVar2;
                        } else {
                            cv1Var = null;
                        }
                        q03.o1(arrayList2, 0, 11, false, j12Var, cv1Var);
                        if (s12Var.A1) {
                            PhotoViewer.q0().U(null, null, true, s12Var.D1);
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
        this.E1 = ce7.s1(pdc.t0).H0();
        u02 u02Var = new u02(this, context, f12Var, kqbVar);
        this.B2 = u02Var;
        u02Var.K = true;
        u02Var.setHint(sc6.M0(2131754447, "AddCaption"));
        u02Var.s();
        u02Var.getEditText().setLayoutParams(que.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        u02Var.getEditText().addTextChangedListener(new v02(this, (byte) 0));
        t02Var.addView(u02Var, que.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        t02Var.setClipChildren(false);
        p02Var3.setClipChildren(false);
        u02Var.setClipChildren(false);
        q02Var.setPadding(gl.M(10.0f), gl.M(2.0f), gl.M(10.0f), gl.M(10.0f));
        q02Var.setWillNotDraw(false);
        w02 w02Var = new w02(this, context, f12Var, kqbVar);
        this.M2 = w02Var;
        w02Var.K = true;
        w02Var.getEditText().addTextChangedListener(new y02(this, eVar));
        w02Var.getEditText().setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
        w02Var.getEditText().setLayoutParams(que.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        w02Var.getEditText().setTextSize(1, 17.0f);
        w02Var.getEmojiButton().setLayoutParams(que.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        w02Var.setHint(sc6.M0(2131754447, "AddCaption"));
        q02Var.addView(w02Var, que.e(-1, -2, 119));
        q02Var.setAlpha(0.0f);
        q02Var.setVisibility(8);
        u02Var.addView(imageView3, que.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        jl0 c4 = ll0Var3.c(q02Var, awd.n(kqbVar), false);
        c4.s(gl.M(22.0f));
        c4.r(gl.M(7.0f));
        q02Var.setBackground(c4);
        q02Var.setPadding(gl.M(11.0f), gl.M(9.0f), gl.M(11.0f), gl.M(9.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.u1 = hnVar3;
        hnVar3.setScaleProperty(0.6f);
        hnVar3.setVisibility(8);
        hnVar3.setTextSize(gl.M(15.0f));
        nrb.U(hnVar3, i7, kqbVar);
        hnVar3.setTypeface(gl.o());
        hnVar3.setGravity(17);
        hnVar3.setAllowCancel(true);
        q02Var.addView(hnVar3, que.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView5 = new ImageView(context);
        imageView5.setScaleType(scaleType);
        imageView5.setImageResource(2131231846);
        nrb.s(imageView5, pqb.Oe, kqbVar, mode2);
        w02Var.addView(imageView5, que.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView5.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i62;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.F.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i72);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout2.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i62 = 2131748578;
                            } else {
                                i62 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i62, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        ImageView imageView6 = new ImageView(context);
        this.x1 = imageView6;
        gc gcVar2 = new gc(context);
        this.y1 = gcVar2;
        imageView6.setImageDrawable(gcVar2);
        imageView6.setScaleType(scaleType);
        nrb.s(imageView6, i8, kqbVar, mode);
        hf0 f06 = pqb.f0(pqb.v0(i9, this.J0), 1, gl.M(16.0f));
        jrb M9 = nrb.M(i9);
        imageView6.setBackground(f06);
        nrb.j(imageView6, f06, null, M9, kqbVar);
        q02Var.addView(imageView6, que.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView6.setContentDescription(sc6.M0(2131755003, null));
        g1f.a(imageView6);
        imageView6.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                cv1 cv1Var;
                byte b = r3;
                kqb kqbVar2 = kqbVar;
                final s12 s12Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b) {
                    case 0:
                        u02 u02Var2 = s12Var.B2;
                        if (u02Var2 != null) {
                            ce7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(s12Var.getContext(), kqbVar2);
                            b1Var.q1(u02Var2.getText());
                            b1Var.e2 = new gfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            u02 u02Var22 = s12Var2.B2;
                                            u02Var22.setText(charSequence);
                                            u02Var22.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            w02 w02Var2 = s12Var2.M2;
                                            w02Var2.setText(charSequence);
                                            w02Var2.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = s12Var.T1;
                            if (s12Var.E3 == null) {
                                z6 = false;
                            }
                            b1Var.o1(j, z6, new h02(s12Var, (byte) 0));
                            b1Var.show();
                            return;
                        }
                        return;
                    case 1:
                        w02 w02Var2 = s12Var.M2;
                        if (w02Var2 != null) {
                            ce7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(s12Var.getContext(), kqbVar2);
                            b1Var2.q1(w02Var2.getText());
                            b1Var2.e2 = new gfc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b2 = r2;
                                    s12 s12Var2 = s12Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b2) {
                                        case 0:
                                            u02 u02Var22 = s12Var2.B2;
                                            u02Var22.setText(charSequence);
                                            u02Var22.w(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            w02 w02Var22 = s12Var2.M2;
                                            w02Var22.setText(charSequence);
                                            w02Var22.w(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = s12Var.T1;
                            if (s12Var.E3 != null) {
                                z5 = true;
                            }
                            b1Var2.o1(j2, z5, new h02(s12Var, (byte) 1));
                            b1Var2.show();
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        PhotoViewer q0 = PhotoViewer.q0();
                        e eVar2 = s12Var.Z1;
                        q0.T1(null, eVar2, kqbVar2);
                        PhotoViewer.q0().U1(s12Var);
                        PhotoViewer q02 = PhotoViewer.q0();
                        int i62 = s12Var.P3;
                        boolean z7 = s12Var.Q3;
                        q02.h = i62;
                        q02.n = z7;
                        if (!s12Var.W3.o()) {
                            gl.u1(eVar2.getFragmentView().findFocus());
                            gl.u1(s12Var.c.findFocus());
                        }
                        File w = rab.w(s12Var.G3, "webp");
                        Point point = gl.q;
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
                            yc4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        rp6 rp6Var = new rp6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(rp6Var);
                        PhotoViewer q03 = PhotoViewer.q0();
                        j12 j12Var = new j12(s12Var, rp6Var);
                        if (eVar2 instanceof cv1) {
                            cv1Var = (cv1) eVar2;
                        } else {
                            cv1Var = null;
                        }
                        q03.o1(arrayList2, 0, 11, false, j12Var, cv1Var);
                        if (s12Var.A1) {
                            PhotoViewer.q0().U(null, null, true, s12Var.D1);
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
        p02 p02Var4 = new p02(this, context, (byte) 3);
        this.E2 = p02Var4;
        p02Var4.setFocusable(true);
        p02Var4.setFocusableInTouchMode(true);
        p02Var4.setVisibility(4);
        p02Var4.setScaleX(0.2f);
        p02Var4.setScaleY(0.2f);
        p02Var4.setAlpha(0.0f);
        p02Var4.setClipChildren(false);
        p02Var4.setClipToPadding(false);
        this.b.addView(p02Var4, que.e(110, 50, 85));
        z02 z02Var = new z02(this, kqbVar, context);
        this.F2 = z02Var;
        z02Var.setImportantForAccessibility(2);
        p02Var4.addView(z02Var, que.e(-1, -1, 119));
        z02Var.setTranslationX(this.u0);
        int M10 = gl.M(52.0f);
        int M11 = gl.M(38.0f);
        z02Var.L = M10;
        z02Var.M = M11;
        z02Var.P = gl.M(7.0f);
        z02Var.Q = gl.M(6.0f);
        z02Var.t0 = true;
        z02Var.setOnClickListener(new View.OnClickListener(this) {
            public final s12 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                o22 o22Var;
                int i62;
                byte b = r2;
                boolean z5 = false;
                s12 s12Var = this.b;
                switch (b) {
                    case 0:
                        if (s12Var.v2 != s12Var.k2) {
                            z5 = true;
                        }
                        s12Var.K1(z5);
                        return;
                    case 1:
                        long j = s12Var.T2;
                        if (j < 0 && (o22Var = (o22) s12Var.u2.get(-j)) != null) {
                            rv0 webViewContainer = o22Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = s12Var.W1;
                        if (!z6) {
                            s12Var.r1(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        boolean z7 = s12Var.W1;
                        if (z7) {
                            s12Var.r1(!z7, true);
                            return;
                        }
                        return;
                    case 4:
                        s12Var.j1();
                        return;
                    case 5:
                        s12Var.X2.U(null, null);
                        return;
                    case 6:
                        if (s12Var.d2 != null) {
                            boolean S = ChatAttachAlertPhotoLayout.S();
                            boolean z8 = !S;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = s12Var.d2;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof rp6) {
                                        rp6 rp6Var = (rp6) entry.getValue();
                                        if (rp6Var.d()) {
                                            rp6Var.O = Boolean.valueOf(S);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.F.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.F.getChildAt(i72);
                                                if (childAt instanceof ba8) {
                                                    ba8 ba8Var = (ba8) childAt;
                                                    if (ba8Var.getPhotoEntry() == rp6Var) {
                                                        ba8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                                kha.e1 = z8;
                                edit.putBoolean("photoLiveDefault", z8).apply();
                                chatAttachAlertPhotoLayout2.y0();
                            }
                            s12Var.J1(true);
                            r7 r7Var32 = s12Var.Z2;
                            jh5 jh5Var = s12Var.a3;
                            if (jh5Var != null) {
                                jh5Var.f(true);
                            }
                            jh5 jh5Var2 = new jh5(s12Var.getContext(), 1);
                            s12Var.a3 = jh5Var2;
                            if (!S) {
                                i62 = 2131748578;
                            } else {
                                i62 = 2131748579;
                            }
                            jh5Var2.u(gl.T2(sc6.M0(i62, null)));
                            s12Var.a3.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s12Var.a3.p(1.0f, -((s12Var.b.getWidth() - ((r7Var32.getWidth() / 2.0f) + r7Var32.getX())) - gl.M(14.0f)));
                            s12Var.a3.setTranslationY(s12Var.X2.getTranslationY());
                            jh5 jh5Var3 = s12Var.a3;
                            jh5Var3.r0 = new gy1(s12Var, jh5Var2, (byte) 4);
                            s12Var.b.addView(jh5Var3, que.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            s12Var.a3.w();
                            return;
                        }
                        return;
                    case 7:
                        k12 k12Var = s12Var.v2;
                        if (k12Var != null) {
                            k12Var.x(40);
                            return;
                        }
                        return;
                    default:
                        s12Var.h3.U(null, null);
                        return;
                }
            }
        });
        z02Var.setOnLongClickListener(new cm1(this, context, kqbVar, eVar, (byte) 1));
        textPaint.setTextSize(gl.M(12.0f));
        textPaint.setTypeface(gl.o());
        s02 s02Var2 = new s02(this, context, (byte) 1);
        s02Var2.setAlpha(0.0f);
        s02Var2.setScaleX(0.2f);
        s02Var2.setScaleY(0.2f);
        if (z) {
            I0();
            i = -1;
            this.G0 = -1;
        } else {
            i = -1;
        }
        chatAttachAlertPhotoLayout.F.getFastScroll().a(ll0Var3, awd.n(kqbVar));
        e18 e18Var = new e18(context);
        this.M1 = e18Var;
        this.b.addView(e18Var, que.c(-1.0f, i));
        ol0 ol0Var = new ol0(kqbVar);
        ol0Var.e = new a02(this, (byte) 4);
        ol0Var.c = new a02(this, (byte) 5);
        ol0Var.d = new a02(this, (byte) 6);
        ol0Var.b = new a02(this, (byte) 7);
        float O = gl.O(3.3333333f);
        float O2 = gl.O(0.6666667f);
        ol0Var.n = O;
        ol0Var.r = O2;
        float O3 = gl.O(1.0f);
        float O4 = gl.O(0.6666667f);
        ol0Var.f = O3;
        ol0Var.h = O4;
        x10Var.P(ll0Var3, ol0Var, false);
        fd9Var.h(1L, false);
        this.X0.i(this.b);
        sz4 sz4Var2 = this.X0;
        sz4Var2.a = new a02(this, (byte) 8);
        sz4Var2.d = new d05(gl.M(48.0f));
    }

    public static boolean c1(TLRPC.User user) {
        if (user != null && !cec.D(user) && !cec.v(user) && !cec.z(user) && !cec.C(user.id) && !cec.B(user) && !cec.u(user) && user.id != 489000 && !ce7.K2(user)) {
            return true;
        }
        return false;
    }

    public static void o1(k12 k12Var) {
        if (k12Var != null) {
            int i = nrb.b;
            Object tag = k12Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            k12Var.setTag(2131296712, Integer.valueOf(i));
            try {
                nrb.c0(k12Var, true);
                k12Var.d();
            } catch (Exception e) {
                yc4.g(e, true);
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
        k12 k12Var;
        float f10;
        float M;
        long M1;
        float f11;
        float f12;
        x10 x10Var;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float M2;
        this.m1.a(z, true);
        p02 p02Var = this.A2;
        if (p02Var.getTag() != null) {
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
        p02Var.setTag(num);
        u02 u02Var = this.B2;
        if (u02Var.getEditText().isFocused()) {
            gl.u1(u02Var.getEditText());
        }
        u02Var.k(true);
        this.M2.k(true);
        p02 p02Var2 = this.u3;
        p02 p02Var3 = this.E2;
        if (z) {
            if (!this.H1) {
                p02Var.setVisibility(0);
            }
            p02Var3.setVisibility(0);
        } else if (this.P2) {
            p02Var2.setVisibility(0);
        }
        k12 k12Var2 = this.v2;
        if ((k12Var2 == this.d2 || k12Var2 == this.k2) && this.W1) {
            z4 = true;
        } else {
            z4 = false;
        }
        x10 x10Var2 = this.U2;
        q02 q02Var = this.L2;
        t02 t02Var = this.z2;
        z02 z02Var = this.F2;
        float f20 = 1.0f;
        if (z2) {
            this.J2 = new AnimatorSet();
            if (z4) {
                q02Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(p02Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(t02Var, property, f12));
            if (z && !z4) {
                t02Var.setVisibility(0);
                x10Var = x10Var2;
                arrayList.add(ObjectAnimator.ofFloat(t02Var, View.TRANSLATION_Y, 0.0f));
            } else {
                x10Var = x10Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(q02Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(p02Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z02Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z02Var, property3, f18));
            if (x10Var.getTag() != null) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = gl.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(p02Var, property4, M2));
            } else if (this.P2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = gl.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(p02Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(p02Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new b02(this, (byte) 5));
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
            p02Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            t02Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                t02Var.setVisibility(0);
                f3 = 0.0f;
                t02Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            p02Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            p02Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            p02Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            q02Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            q02Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            z02Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            z02Var.setScaleY(f9);
            if (x10Var2.getTag() != null) {
                if (z) {
                    M = f3;
                } else {
                    M = gl.M(48.0f);
                }
                p02Var.setTranslationY(M);
            } else if (this.P2 && ((k12Var = this.v2) == null || k12Var.M())) {
                if (z) {
                    f10 = gl.M(84.0f);
                } else {
                    f10 = f3;
                }
                p02Var2.setTranslationY(f10);
            }
            if (!z) {
                p02Var.setVisibility(4);
                p02Var3.setVisibility(4);
            }
            if (z4) {
                M1();
            }
        }
        if (z) {
            i = Math.max(1, this.v2.getSelectedItemsCount());
        }
        z02Var.g(i, z2);
        if (this.E3 != null) {
            M1 = 0;
        } else {
            M1 = ce7.s1(this.G3).M1(W0());
        }
        z02Var.i(S0() + this.v2.getSelectedItemsCount(), M1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) u02Var.getLayoutParams();
        int max = Math.max(gl.M(48.0f), z02Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            u02Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public final boolean B0() {
        k12 k12Var = this.v2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (k12Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout.l1) {
            return true;
        }
        return false;
    }

    public final void B1(k12 k12Var) {
        long j = this.T2;
        c82 c82Var = this.N1;
        if (k12Var == c82Var) {
            j = c82Var.s;
        } else if (k12Var == this.d2) {
            j = 1;
        } else if (k12Var == this.f2) {
            j = 3;
        } else if (k12Var == this.j2) {
            j = 4;
        } else if (k12Var == this.e2) {
            j = 5;
        } else if (k12Var == this.i2) {
            j = 6;
        } else if (k12Var == this.g2) {
            j = 9;
        } else if (k12Var == this.l2) {
            j = 10;
        } else if (k12Var == this.m2) {
            j = 11;
        } else if (k12Var == this.h2) {
            j = 12;
        } else if (k12Var == this.n2) {
            j = 14;
        } else if (k12Var == this.o2) {
            j = 13;
        } else if (k12Var == this.p2) {
            j = 16;
        } else if (k12Var == this.q2) {
            j = 17;
        }
        C1(k12Var, j, true);
    }

    public final void C1(k12 k12Var, long j, boolean z) {
        boolean z2;
        int i;
        x52 x52Var;
        boolean z3;
        Integer num;
        x52 x52Var2;
        Float f;
        int i2;
        boolean z4;
        Float valueOf = Float.valueOf(0.0f);
        if (this.q3 == null && this.J2 == null) {
            k12 k12Var2 = this.v2;
            if (k12Var2 == k12Var) {
                k12Var2.J();
                return;
            }
            int i3 = 0;
            if (k12Var == this.h2 && !pdc.h(this.G3).p()) {
                new an8(this.Z1, 39, false).show();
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
            p02 p02Var = this.u3;
            p02Var.setAlpha(1.0f);
            p02Var.setTranslationY(this.C3);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.u2;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((o22) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            this.T2 = j;
            r02 r02Var = this.v3;
            int childCount = r02Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = r02Var.getChildAt(i6);
                if (childAt instanceof m12) {
                    m12 m12Var = (m12) childAt;
                    i2 = childCount;
                    f = valueOf;
                    if (m12Var.b == m12Var.c.T2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    m12Var.a.f(z4, true);
                } else {
                    f = valueOf;
                    i2 = childCount;
                    if (childAt instanceof l12) {
                        ((l12) childAt).a(true);
                    }
                }
                i6++;
                childCount = i2;
                valueOf = f;
            }
            Float f2 = valueOf;
            int firstOffset = (this.v2.getFirstOffset() - gl.M(11.0f)) - this.Y3[0];
            this.w2 = k12Var;
            L0(k12Var);
            if (this.w2.j() != 0) {
                i = 0;
            } else {
                i = 4;
            }
            x10 x10Var = this.U2;
            x10Var.setVisibility(i);
            if (x10Var.o0) {
                x10Var.o(true);
            }
            this.v2.v();
            k12 k12Var3 = this.w2;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
            if (k12Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            this.w2.H(this.v2);
            this.w2.setVisibility(0);
            if (k12Var.getParent() != null) {
                this.b.removeView(this.w2);
            }
            int indexOfChild = this.b.indexOfChild(this.v2);
            if (this.w2.getParent() != this.b) {
                o1(this.w2);
                ViewGroup viewGroup = this.b;
                k12 k12Var4 = this.w2;
                if (k12Var4 != this.i2) {
                    indexOfChild++;
                }
                viewGroup.addView(k12Var4, indexOfChild, que.c(-1.0f, -1));
            }
            vq0 vq0Var = new vq0(this, (byte) 6);
            k12 k12Var5 = this.v2;
            boolean z5 = k12Var5 instanceof i62;
            d12 d12Var = this.Y1;
            if (!z5 && !(this.w2 instanceof i62)) {
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.w2.setAlpha(0.0f);
                    this.w2.setTranslationY(gl.M(78.0f));
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this.v2, View.TRANSLATION_Y, gl.M(78.0f) + firstOffset), ObjectAnimator.ofFloat(this.v2, d12Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(x10Var, View.ALPHA, x10Var.getAlpha(), 0.0f));
                    animatorSet.setDuration(180L);
                    animatorSet.setInterpolator(t43.f);
                    animatorSet.addListener(new a12(this, firstOffset, vq0Var, (byte) 0));
                    this.q3 = animatorSet;
                    k12 k12Var6 = this.v2;
                    d12Var.getClass();
                    d12Var.a(k12Var6, f2);
                    animatorSet.start();
                } else {
                    k12Var5.setAlpha(0.0f);
                    vq0Var.run();
                    L1(0);
                    this.b.invalidate();
                }
            } else {
                int max = Math.max(this.w2.getWidth(), this.v2.getWidth());
                k12 k12Var7 = this.w2;
                if (k12Var7 instanceof i62) {
                    k12Var7.setTranslationX(max);
                    k12 k12Var8 = this.v2;
                    if ((k12Var8 instanceof ChatAttachAlertPhotoLayout) && (x52Var2 = ((ChatAttachAlertPhotoLayout) k12Var8).Q) != null) {
                        x52Var2.setVisibility(4);
                    }
                } else {
                    this.v2.setTranslationX(-max);
                    k12 k12Var9 = this.w2;
                    if (k12Var9 == chatAttachAlertPhotoLayout && (x52Var = ((ChatAttachAlertPhotoLayout) k12Var9).Q) != null) {
                        x52Var.setVisibility(0);
                    }
                }
                this.w2.setAlpha(1.0f);
                this.v2.setAlpha(1.0f);
                if (z) {
                    k12 k12Var10 = this.v2;
                    d12Var.getClass();
                    d12Var.a(k12Var10, f2);
                    gl.d3(new qn1(this, k12Var, vq0Var, (byte) 15));
                } else {
                    if (this.w2.getCurrentItemTop() <= k12Var.getButtonsHideOffset()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.v2.w(1.0f);
                    this.w2.w(1.0f);
                    this.v2.m(this.i4);
                    this.w2.m(this.i4);
                    this.b.invalidate();
                    this.X0.g();
                    k12 k12Var11 = this.v2;
                    Float valueOf2 = Float.valueOf(1.0f);
                    d12Var.getClass();
                    d12Var.a(k12Var11, valueOf2);
                    if (z3) {
                        num = 1;
                    } else {
                        num = null;
                    }
                    x10Var.setTag(num);
                    vq0Var.run();
                }
            }
            if (this.j4 && !(k12Var instanceof o22)) {
                this.j4 = false;
                x10Var.updateColors();
                x10Var.invalidate();
                e1();
            }
            if (i4 != 0 && j != 6 && j != 17 && !(k12Var instanceof o22)) {
                if (j == 4) {
                    i3 = gl.M(84.0f);
                }
            } else {
                i3 = gl.M(46.0f);
            }
            x10Var.setForcedMenuWidth(i3);
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void D1(boolean z, Boolean bool) {
        s12 s12Var;
        if (this.g2 == null) {
            s12Var = this;
            g72 g72Var = new g72(s12Var, getContext(), false, this.J0, bool);
            s12Var.g2 = g72Var;
            s12Var.t2[1] = g72Var;
            g72Var.setDelegate(new a02(s12Var, (byte) 16));
        } else {
            s12Var = this;
        }
        s12Var.C1(s12Var.g2, 9L, z);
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
        k12 k12Var;
        float f3;
        float f4;
        float f5;
        int i;
        boolean z4;
        this.n1.a(z, z2);
        x10 x10Var = this.U2;
        Object tag = x10Var.getTag();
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
        x10Var.setTag(num);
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
        p02 p02Var = this.u3;
        r7 r7Var = this.X2;
        if (z) {
            if (z3) {
                r7Var.setVisibility(0);
                r7Var.setClickable(true);
            }
        } else if (this.P2 && this.A2.getTag() == null) {
            p02Var.setVisibility(0);
        }
        e eVar = this.Z1;
        if (eVar != null) {
            if (z) {
                if (this.e4) {
                    i = pqb.kh;
                } else {
                    i = pqb.h5;
                }
                if (en2.h(pqb.v0(i, this.J0)) > 0.699999988079071d) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                gl.m3(this, z4);
            } else {
                gl.m3(this, eVar.isLightStatusBar());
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
            animatorSet2.setDuration(Math.abs(f3 - x10Var.getAlpha()) * 180.0f);
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x10Var, property, f4);
            ofFloat.addUpdateListener(new b02(this, (byte) 2));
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
            this.V2.setInterpolator(t43.h);
            this.V2.setDuration(380L);
            this.V2.start();
            return;
        }
        if (z && this.P2 && ((k12Var = this.v2) == null || k12Var.M())) {
            p02Var.setVisibility(4);
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        x10Var.setAlpha(f);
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
        u02 u02Var = this.B2;
        u02Var.getLocationOnScreen(iArr);
        if (this.B4 != null) {
            k12 k12Var = this.v2;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
            if ((k12Var == chatAttachAlertPhotoLayout || k12Var == this.k2) && this.W1) {
                q02 q02Var = this.L2;
                alpha = (q02Var.getAlpha() * q02Var.getMeasuredHeight()) + (q02Var.getY() - this.B4.getTop());
            } else {
                alpha = -u02Var.getHeight();
            }
            if (Math.abs(this.B4.getTranslationY() - alpha) > 0.5f) {
                this.B4.setTranslationY(alpha);
                this.B4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.V();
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
            hsa hsaVar = this.m4;
            if (hsaVar != null) {
                hsaVar.d();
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
        if ((eVar instanceof cv1) && ((cv1) eVar).U4()) {
            return true;
        }
        return false;
    }

    public final void G1(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.G1(int):void");
    }

    @Override
    public void H() {
        q12 q12Var = this.W3;
        if (q12Var != null) {
            q12Var.O0(new vq0(this, (byte) 4));
        } else {
            p1();
        }
    }

    public final boolean H0(CharSequence charSequence) {
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            return ChatActivityEnterView.N(this.G3, ((cv1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void H1() {
        boolean i;
        float f;
        float f2;
        float f3;
        k12 k12Var = this.v2;
        int i2 = 0;
        if (k12Var == null) {
            i = false;
        } else {
            i = k12Var.i();
        }
        t8 t8Var = this.c3;
        t8Var.setEnabled(i);
        k12 k12Var2 = this.v2;
        float f4 = 0.5f;
        if (k12Var2 != null) {
            if (k12Var2.i()) {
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
        k12 k12Var3 = this.w2;
        if (k12Var3 != null) {
            if (k12Var3.i()) {
                f4 = 1.0f;
            }
            f = me4.A(1.0f, this.X1, f4, f);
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
        r02 r02Var = this.v3;
        if (r02Var == null) {
            return;
        }
        int childCount = r02Var.getChildCount();
        boolean z2 = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            r02Var.getChildAt(i9);
        }
        boolean z3 = this.e4;
        if (z3) {
            i = pqb.Yg;
        } else {
            i = pqb.j5;
        }
        nrb.X(this.g3, i, this.J0);
        if (z3) {
            i2 = pqb.Yg;
        } else {
            i2 = pqb.j5;
        }
        nrb.X(this.l3, i2, this.J0);
        nrb.X(this.c3, pqb.Ji, this.J0);
        if (z3) {
            i3 = pqb.Yg;
        } else {
            i3 = pqb.j5;
        }
        int v0 = pqb.v0(i3, this.J0);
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
            i4 = pqb.Zg;
        } else {
            i4 = pqb.I5;
        }
        pqb.A1(pqb.v0(i4, this.J0), background);
        int i10 = pqb.E8;
        r7Var.O(pqb.v0(i10, this.J0), false);
        r7Var.O(pqb.v0(i10, this.J0), true);
        r7Var.I(pqb.v0(pqb.G8, this.J0));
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
                i8 = pqb.Zg;
            } else {
                i8 = pqb.I5;
            }
            pqb.A1(pqb.v0(i8, this.J0), background2);
        }
        u02 u02Var = this.B2;
        kqb kqbVar = u02Var.N;
        mu3 mu3Var = u02Var.a;
        int i11 = u02Var.M;
        if (i11 == 0) {
            mu3Var.setHintTextColor(pqb.v0(pqb.H6, kqbVar));
            int i12 = pqb.G6;
            mu3Var.setCursorColor(pqb.v0(i12, kqbVar));
            mu3Var.setTextColor(pqb.v0(i12, kqbVar));
        } else if (i11 != 2 && i11 != 3) {
            mu3Var.setHintTextColor(pqb.v0(pqb.t5, kqbVar));
            mu3Var.setTextColor(pqb.v0(pqb.j5, kqbVar));
        } else {
            mu3Var.setHintTextColor(-1929379841);
            mu3Var.setTextColor(-1);
            mu3Var.setCursorColor(-1);
            mu3Var.setHandlesColor(-1);
            mu3Var.setHighlightColor(822083583);
            mu3Var.E = -1;
        }
        u02Var.c.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.Oe, kqbVar), PorterDuff.Mode.MULTIPLY));
        nu3 nu3Var = u02Var.d;
        if (nu3Var != null) {
            nu3Var.updateColors();
        }
        nrb.l(r02Var, 21, pqb.A5, this.J0);
        if (z3) {
            i5 = pqb.Yg;
        } else {
            i5 = pqb.j5;
        }
        kqb kqbVar2 = this.J0;
        x10 x10Var = this.U2;
        nrb.l(x10Var, 1, i5, kqbVar2);
        if (z3) {
            i6 = pqb.Zg;
        } else {
            i6 = pqb.I5;
        }
        nrb.l(x10Var, 3, i6, this.J0);
        if (z3) {
            i7 = pqb.Yg;
        } else {
            i7 = pqb.j5;
        }
        nrb.l(x10Var, 5, i7, this.J0);
        int Z0 = Z0(false);
        pqb.A1(Z0, this.s0);
        l05 l05Var = this.D4;
        if (l05Var.b != Z0) {
            l05Var.a(Z0);
            mz1 mz1Var = this.s3;
            if (mz1Var != null) {
                mz1Var.invalidate();
            }
            s02 s02Var = this.t3;
            if (s02Var != null) {
                s02Var.invalidate();
            }
        }
        this.b.invalidate();
        int i13 = 0;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i13 >= k12VarArr.length) {
                break;
            }
            k12 k12Var = k12VarArr[i13];
            if (k12Var != null) {
                k12Var.d();
            }
            i13++;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            this.H0 = pqb.v0(pqb.i5, this.J0);
            gl.p3(this, pqb.v0(pqb.h5, this.J0), false, null);
            if (gl.B(this.H0) > 0.721d) {
                z2 = true;
            }
            gl.j3(this, z2);
            return;
        }
        L(pqb.h5);
    }

    public final void I1(k12 k12Var, int i) {
        boolean z;
        int i2;
        int i3;
        if (k12Var != null) {
            dr3 dr3Var = this.C4;
            if (dr3Var != null && Build.VERSION.SDK_INT >= 31) {
                dr3Var.f(0.0f, i);
            }
            int currentItemTop = k12Var.getCurrentItemTop();
            if (currentItemTop != Integer.MAX_VALUE) {
                boolean z2 = false;
                if (k12Var == this.v2 && currentItemTop <= k12Var.getButtonsHideOffset()) {
                    z = true;
                } else {
                    z = false;
                }
                this.L1 = z;
                if (k12Var == this.v2) {
                    E1(z, true);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k12Var.getLayoutParams();
                if (layoutParams == null) {
                    i2 = 0;
                } else {
                    i2 = layoutParams.topMargin;
                }
                int A = b00.A(11.0f, i2, currentItemTop);
                k12 k12Var2 = this.v2;
                if (k12Var2 == k12Var) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                if ((k12Var2 instanceof i62) || (this.w2 instanceof i62)) {
                    Object obj = this.q3;
                    if ((obj instanceof hsa) && ((hsa) obj).f) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.J0(boolean):void");
    }

    public final void J1(boolean z) {
        wi7 wi7Var;
        boolean z2;
        float f;
        float f2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (chatAttachAlertPhotoLayout != null && (wi7Var = this.Y2) != null) {
            int i = 0;
            if (this.n3 && this.c2 && this.v2 == chatAttachAlertPhotoLayout && ChatAttachAlertPhotoLayout.d0()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = !ChatAttachAlertPhotoLayout.S();
            wi7Var.e = z3;
            if (!z) {
                wi7Var.f.a(z3);
            }
            wi7Var.invalidateSelf();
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
                scaleX.scaleY(f4).setDuration(320L).setInterpolator(t43.h).withEndAction(new k02(this, z2, (byte) 0)).start();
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
        this.t3.setTranslationY(gl.M(48.0f) * min);
    }

    public final void K1(boolean z) {
        boolean z2;
        float f;
        k12 k12Var = this.d2;
        if (z) {
            if (!this.G1) {
                return;
            }
            if (this.k2 == null) {
                Context context = getContext();
                kqb kqbVar = this.s1;
                if (kqbVar == null) {
                    kqbVar = this.J0;
                }
                ?? k12Var2 = new k12(this, kqbVar, context);
                k12Var2.E = 0.0f;
                k12Var2.F = 0.0f;
                k12Var2.G = 0.0f;
                k12Var2.H = 0.0f;
                k12Var2.I = 0.0f;
                k12Var2.J = 0.0f;
                k12Var2.K = null;
                k12Var2.L = false;
                k12Var2.N = 0.0f;
                k12Var2.R = false;
                k12Var2.T = false;
                Point point = gl.q;
                if (point.y > point.x) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                k12Var2.U = z2;
                k12Var2.n = kqbVar;
                k12Var2.f = true;
                k12Var2.setWillNotDraw(false);
                s12 s12Var = k12Var2.b;
                r6 u = s12Var.U2.u();
                TextView textView = new TextView(context);
                k12Var2.y = textView;
                kqb kqbVar2 = k12Var2.a;
                s52 s52Var = new s52(k12Var2, context, u, kqbVar2, (byte) 1);
                x10 x10Var = s12Var.U2;
                if (gl.P1()) {
                    f = 64.0f;
                } else {
                    f = 56.0f;
                }
                x10Var.addView(s52Var, 0, que.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                nrb.X(textView, pqb.j5, kqbVar2);
                textView.setText(sc6.M0(2131753943, null));
                textView.setTypeface(gl.o());
                textView.setCompoundDrawablePadding(gl.M(4.0f));
                textView.setPadding(0, 0, gl.M(10.0f), 0);
                textView.setAlpha(0.0f);
                s52Var.addView(textView, que.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
                fu fuVar = new fu(k12Var2, context, kqbVar2, (byte) 10);
                k12Var2.r = fuVar;
                fuVar.setAdapter(new jr(k12Var2, (byte) 3));
                a66 a66Var = new a66(1, false);
                k12Var2.s = a66Var;
                fuVar.setLayoutManager(a66Var);
                fuVar.setClipChildren(false);
                fuVar.setClipToPadding(false);
                fuVar.setOverScrollMode(2);
                fuVar.setVerticalScrollBarEnabled(false);
                h62 h62Var = new h62(k12Var2, context);
                k12Var2.w = h62Var;
                h62Var.setClipToPadding(true);
                h62Var.setClipChildren(true);
                k12Var2.addView(fuVar, que.c(-1.0f, -1));
                k12Var2.Q = s12Var.d2;
                h62Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = k12Var2.Q;
                h62Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                h62Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                h62Var.c();
                UndoView undoView = new UndoView(context, null, false, s12Var.s1);
                k12Var2.x = undoView;
                undoView.setEnterOffsetMargin(gl.M(32.0f));
                k12Var2.addView(undoView, que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                k12Var2.O = context.getResources().getDrawable(2131232568);
                this.k2 = k12Var2;
                k12Var2.bringToFront();
            }
            k12 k12Var3 = this.v2;
            i62 i62Var = this.k2;
            if (k12Var3 != i62Var) {
                k12Var = i62Var;
            }
            B1(k12Var);
            return;
        }
        B1(k12Var);
    }

    public final void L0(k12 k12Var) {
        int M;
        boolean e = k12Var.e();
        int i = 0;
        mz1 mz1Var = this.s3;
        if (mz1Var != null) {
            if (e) {
                M = 0;
            } else {
                M = gl.M(48.0f);
            }
            mz1Var.setFadeHeightBottom(M);
        }
        s02 s02Var = this.t3;
        if (s02Var != null) {
            if (e) {
                i = 4;
            }
            s02Var.setVisibility(i);
        }
    }

    public final void L1(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.L1(int):void");
    }

    public final void M0() {
        x10 x10Var;
        boolean z;
        boolean o;
        int i;
        mz1 mz1Var = this.s3;
        if (mz1Var != null && (x10Var = this.U2) != null) {
            k12 k12Var = this.w2;
            if (k12Var == null) {
                k12Var = this.v2;
            }
            int i2 = 0;
            if (k12Var != null && k12Var.f()) {
                z = true;
            } else {
                z = false;
            }
            kqb kqbVar = this.J0;
            if (kqbVar != null) {
                o = kqbVar.a();
            } else {
                o = pqb.I.o();
            }
            if (!z && x10Var.getVisibility() == 0) {
                if (o) {
                    i = 255;
                } else {
                    i = 160;
                }
                i2 = (int) (x10Var.getAlpha() * i);
            }
            mz1Var.setFadeTopAlpha(i2);
        }
    }

    public final void M1() {
        int i = 0;
        L1(0);
        this.o3.invalidate();
        q02 q02Var = this.L2;
        q02Var.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        if (chatAttachAlertPhotoLayout != null) {
            o52 o52Var = chatAttachAlertPhotoLayout.F;
            chatAttachAlertPhotoLayout.V();
            if (o52Var != null && o52Var.getFastScroll() != null) {
                s89 fastScroll = o52Var.getFastScroll();
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + chatAttachAlertPhotoLayout.s1;
                if (this.W1) {
                    i = (int) (q02Var.getAlpha() * q02Var.getMeasuredHeight());
                }
                fastScroll.i0 = currentActionBarHeight + i;
                o52Var.getFastScroll().invalidate();
            }
        }
        F1();
        O0();
    }

    public final void N0() {
        float f;
        float f2 = this.o1.e;
        float f3 = this.p1.e;
        float a = nne.a(this.q1.e);
        if (this.O3) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        wq4.d(this.C2, mqb.C(f2, f3, a, f));
    }

    public final void O0() {
        z02 z02Var = this.F2;
        p02 p02Var = this.E2;
        q02 q02Var = this.L2;
        if (q02Var != null && q02Var.getVisibility() == 0 && q02Var.getAlpha() != 0.0f) {
            float f = this.l1.e;
            float abs = Math.abs(gl.S1(-1.0f, 1.0f, f));
            z02Var.setAlpha(abs * abs * abs * abs);
            p02Var.setTranslationY(gl.S1(this.d4, ((q02Var.getTranslationY() + q02Var.getTop()) - p02Var.getTop()) + gl.M(8.0f), t43.j.getInterpolation(f)));
            return;
        }
        p02Var.setTranslationY(this.d4);
        z02Var.setAlpha(1.0f);
    }

    public final void P0() {
        ob1 ob1Var = new ob1(this, getContext(), this.T1, LaunchActivity.Q(), this.J0, (byte) 1);
        this.B4 = ob1Var;
        ob1Var.p(new wbd(this, (byte) 19));
        ViewGroup viewGroup = this.b;
        viewGroup.addView(this.B4, viewGroup.indexOfChild(this.A2), que.e(-1, -1, 83));
        ob1 ob1Var2 = this.B4;
        ob1Var2.getAdapter().c = false;
        ob1Var2.getAdapter().d = false;
        ob1Var2.getAdapter().e = false;
        e eVar = this.Z1;
        boolean z = true;
        if (eVar instanceof cv1) {
            ob1Var2.getAdapter().n0 = false;
            cv1 cv1Var = (cv1) eVar;
            v27 adapter = ob1Var2.getAdapter();
            cv1Var.h();
            TLRPC.Chat chat = cv1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            ob1Var2.getAdapter().V(cv1Var.r8);
            v27 adapter2 = ob1Var2.getAdapter();
            if (cv1Var.e == null) {
                z = false;
            }
            adapter2.f0 = z;
        } else {
            ob1Var2.getAdapter().n0 = true;
            ob1Var2.getAdapter().V(null);
            ob1Var2.getAdapter().f0 = false;
        }
        ob1Var2.getAdapter().g0 = false;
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
        String M0 = sc6.M0(2131752079, null);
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
            textView.setTranslationY(-gl.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    @Override
    public final ArrayList S() {
        ArrayList<prb> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i < k12VarArr.length) {
                k12 k12Var = k12VarArr[i];
                if (k12Var != null && (themeDescriptions = k12Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new prb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.i5));
                return arrayList;
            }
        }
    }

    public final int S0() {
        c67 c67Var;
        a67 a67Var;
        e eVar = this.Z1;
        if (!(eVar instanceof cv1) || (c67Var = ((cv1) eVar).x5) == null || (a67Var = c67Var.b) == null) {
            return 0;
        }
        return a67Var.g.size();
    }

    public final TLRPC.Chat T0() {
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).e;
        }
        return ce7.s1(this.G3).M0(Long.valueOf(-this.T1));
    }

    public final float U0() {
        p02 p02Var = this.A2;
        float alpha = 1.0f - p02Var.getAlpha();
        return p02Var.getMeasuredHeight() - (alpha * (p02Var.getMeasuredHeight() - gl.M(84.0f)));
    }

    public final su3 V0() {
        k12 k12Var;
        if (this.W1 && ((k12Var = this.v2) == this.d2 || k12Var == this.k2)) {
            return this.M2;
        }
        return this.B2;
    }

    public final long W0() {
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).a();
        }
        return this.T1;
    }

    public final int X0() {
        k12 k12Var = this.v2;
        g72 g72Var = this.g2;
        if (k12Var == g72Var && g72Var.F != null) {
            return g72Var.getEmojiPadding();
        }
        g72 g72Var2 = this.h2;
        if (k12Var == g72Var2 && g72Var2.F != null) {
            return g72Var2.getEmojiPadding();
        }
        if (this.W1) {
            return this.M2.getEmojiPadding();
        }
        return this.B2.getEmojiPadding();
    }

    public final int Y0(int i) {
        k12 k12Var = this.w2;
        int[] iArr = this.Y3;
        if (k12Var != null && ((this.v2 instanceof i62) || (k12Var instanceof i62))) {
            return gl.V1(this.X1, iArr[0], iArr[1]);
        }
        return iArr[i];
    }

    public final int Z0(boolean z) {
        boolean o;
        int i;
        x10 x10Var;
        if (this.e4) {
            return pqb.v0(pqb.kh, this.J0);
        }
        kqb kqbVar = this.J0;
        if (kqbVar != null) {
            o = kqbVar.a();
        } else {
            o = pqb.I.o();
        }
        Iterator it = this.r1.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            b86 b86Var = (b86) it.next();
            long longValue = ((Long) b86Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += b86Var.c();
            }
        }
        float a = bwe.a(f, 0.0f, 1.0f);
        if (z && (x10Var = this.U2) != null && x10Var.getVisibility() == 0) {
            a *= 1.0f - x10Var.getAlpha();
        }
        int v0 = pqb.v0(pqb.h5, this.J0);
        if (o) {
            i = pqb.a7;
        } else {
            i = pqb.i5;
        }
        return en2.f(a, v0, pqb.v0(i, this.J0));
    }

    @Override
    public final void a(boolean z) {
        if (z) {
            this.A4 = z;
        }
        dismiss();
    }

    public final void a1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.a1():void");
    }

    public final boolean b1() {
        if (this.W1) {
            k12 k12Var = this.v2;
            if (k12Var == this.d2 || k12Var == this.k2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c0(MotionEvent motionEvent) {
        return this.v2.o(motionEvent);
    }

    public final void d1(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        q12 q12Var = this.W3;
        if (q12Var != null && !this.r3) {
            boolean o = q12Var.o();
            this.r3 = true;
            hb7 hb7Var = new hb7(this, editTextBoldCursor, z, (byte) 11);
            if (o) {
                j = 200;
            } else {
                j = 0;
            }
            gl.e3(hb7Var, j);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ep7.T0 && i != ep7.Z4 && i != ep7.F1) {
            if (i == ep7.i5) {
                this.E1 = ce7.s1(pdc.t0).H0();
                return;
            }
            return;
        }
        p12 p12Var = this.x3;
        if (p12Var != null) {
            p12Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        w02 w02Var;
        u02 u02Var;
        if (!this.v2.q() && !this.J) {
            k12 k12Var = this.v2;
            m42 m42Var = this.q2;
            if (k12Var == m42Var && m42Var != null && !m42Var.L && m42Var.Q0 != null) {
                z = true;
            } else {
                z = false;
            }
            this.r2 = z;
            if (!z && (u02Var = this.B2) != null) {
                gl.u1(u02Var.getEditText());
            }
            if (!this.r2 && (w02Var = this.M2) != null) {
                gl.u1(w02Var.getEditText());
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
                    String M0 = sc6.M0(2131751356, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = sc6.M0(2131751357, null);
                    alertDialog$Builder.j(sc6.M0(2131751363, null), new a02(this, (byte) 0));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    hdVar.setOnCancelListener(new cs0(this, (byte) 3));
                    hdVar.O = new o1(this, (byte) 14);
                    hdVar.show();
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        nrb.X(textView, pqb.q7, this.J0);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                k12[] k12VarArr = this.t2;
                if (i >= k12VarArr.length) {
                    break;
                }
                k12 k12Var2 = k12VarArr[i];
                if (k12Var2 != null && this.v2 != k12Var2) {
                    k12Var2.q();
                }
                i++;
            }
            gl.p3(this, en2.o(pqb.v0(pqb.a7, this.J0), 0), true, new a02(this, (byte) 10));
            if (eVar != null) {
                gl.m3(this, eVar.isLightStatusBar());
            }
            this.f4 = false;
            super.dismiss();
            this.A4 = false;
        }
    }

    public final void e1() {
        if (this.s0 != null && this.b != null) {
            int Z0 = Z0(false);
            pqb.A1(Z0, this.s0);
            l05 l05Var = this.D4;
            if (l05Var.b != Z0) {
                l05Var.a(Z0);
                mz1 mz1Var = this.s3;
                if (mz1Var != null) {
                    mz1Var.invalidate();
                }
                s02 s02Var = this.t3;
                if (s02Var != null) {
                    s02Var.invalidate();
                }
            }
            H1();
            this.b.invalidate();
        }
    }

    public final void f1() {
        int i = 0;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i >= k12VarArr.length) {
                break;
            }
            k12 k12Var = k12VarArr[i];
            if (k12Var != null) {
                k12Var.p();
            }
            i++;
        }
        int i2 = this.G3;
        ep7.f(i2).n(this, ep7.T0);
        ep7.f(i2).n(this, ep7.Z4);
        ep7.f(i2).n(this, ep7.i5);
        ep7.f(i2).n(this, ep7.F1);
        this.P1 = true;
        u02 u02Var = this.B2;
        if (u02Var != null) {
            u02Var.o();
        }
        w02 w02Var = this.M2;
        if (w02Var != null) {
            w02Var.o();
        }
    }

    @Override
    public final boolean g0() {
        TL_wallet.walletTransaction wallettransaction;
        final m42 m42Var = this.q2;
        if (m42Var != null && this.v2 == m42Var) {
            final vq0 vq0Var = new vq0(this, (byte) 2);
            int i = m42Var.n;
            ywc ywcVar = m42Var.S;
            s12 s12Var = m42Var.b;
            AnimatorSet animatorSet = null;
            if (!m42Var.L && (wallettransaction = m42Var.Q0) != null && m42Var.R0 == null && m42Var.S0 == null) {
                if (m42Var.T0) {
                    otc otcVar = new otc();
                    otcVar.setCurrentAccount(i);
                    e eVar = s12Var.Z1;
                    if (eVar != null && eVar.presentFragment(otcVar, false, true)) {
                        lxc lxcVar = new lxc(s12Var.c, s12Var.b, ywcVar.getDiamondView(), otcVar, m42Var.Q0, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r3;
                                vq0 vq0Var2 = vq0Var;
                                m42 m42Var2 = m42Var;
                                switch (b) {
                                    case 0:
                                        if (!m42Var2.L) {
                                            vq0Var2.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!m42Var2.L) {
                                            vq0Var2.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, s12Var);
                        m42Var.S0 = lxcVar;
                        animatorSet = lxcVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    uuc diamondView = ywcVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = s12Var.Z1;
                        if (eVar2 instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar2;
                            if (cv1Var.getCurrentAccount() == i && cv1Var.a() == m42Var.r.id && cv1Var.g4 == 0 && cv1Var.getFragmentView() != null && cv1Var.getFragmentView().isAttachedToWindow()) {
                                iuc iucVar = new iuc(s12Var.c, s12Var.b, ywcVar.getDiamondView(), cv1Var, m42Var.Q0, new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        vq0 vq0Var2 = vq0Var;
                                        m42 m42Var2 = m42Var;
                                        switch (b) {
                                            case 0:
                                                if (!m42Var2.L) {
                                                    vq0Var2.run();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (!m42Var2.L) {
                                                    vq0Var2.run();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                }, s12Var);
                                m42Var.R0 = iucVar;
                                animatorSet = iucVar.m;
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

    public final void g1(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = cec.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = ot6.d0(this.G3).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = sc6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = sc6.M0(2131752974, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = sc6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        hdVar.U = gl.T2(a0);
        alertDialog$Builder.j(sc6.M0(2131747550, "OK"), new he(this, tL_attachMenuBot, user, (byte) 20));
        km8.y("Cancel", 2131752562, alertDialog$Builder, null);
    }

    @Override
    public final boolean h0(View view, int i, int i2, int i3, int i4) {
        boolean z;
        int M;
        int measuredWidth;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        o6d o6dVar = chatAttachAlertPhotoLayout.m0;
        yc ycVar = chatAttachAlertPhotoLayout.k0;
        o52 o52Var = chatAttachAlertPhotoLayout.r;
        TextView textView = chatAttachAlertPhotoLayout.q0;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 < i6) {
            z = true;
        } else {
            z = false;
        }
        int i7 = gl.n;
        if (view == ycVar) {
            if (z) {
                if (o52Var.getVisibility() == 0) {
                    ycVar.layout(0, uv6.x(222.0f, i4, i7), i5, uv6.x(96.0f, i4, i7));
                    return true;
                }
                ycVar.layout(0, uv6.x(126.0f, i4, i7), i5, i4 - i7);
                return true;
            } else if (o52Var.getVisibility() == 0) {
                ycVar.layout(uv6.x(222.0f, i3, i7), 0, i3 - gl.M(96.0f), i6 - i7);
                return true;
            } else {
                ycVar.layout(uv6.x(126.0f, i3, i7), 0, i3, i6 - i7);
                return true;
            }
        } else if (view == o6dVar) {
            if (z) {
                if (o52Var.getVisibility() == 0) {
                    o6dVar.layout(0, uv6.x(310.0f, i4, i7), i5, uv6.x(260.0f, i4, i7));
                    return true;
                }
                o6dVar.layout(0, uv6.x(176.0f, i4, i7), i5, uv6.x(126.0f, i4, i7));
                return true;
            } else if (o52Var.getVisibility() == 0) {
                o6dVar.layout(uv6.x(310.0f, i3, i7), 0, i3 - gl.M(260.0f), i6 - i7);
                return true;
            } else {
                o6dVar.layout(uv6.x(176.0f, i3, i7), 0, i3 - gl.M(126.0f), i6 - i7);
                return true;
            }
        } else if (view == textView) {
            if (z) {
                M = (i5 - textView.getMeasuredWidth()) / 2;
                int M2 = i4 - gl.M(167.0f);
                textView.setRotation(0.0f);
                if (o52Var.getVisibility() == 0) {
                    M2 -= gl.M(96.0f);
                }
                measuredWidth = M2 - i7;
            } else {
                M = i3 - gl.M(167.0f);
                measuredWidth = (textView.getMeasuredWidth() / 2) + (i6 / 2);
                textView.setRotation(-90.0f);
                if (o52Var.getVisibility() == 0) {
                    M -= gl.M(96.0f);
                }
            }
            textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
            return true;
        } else if (view != o52Var) {
            return false;
        } else {
            if (z) {
                int x = uv6.x(88.0f, i6, i7);
                view.layout(0, x, view.getMeasuredWidth(), view.getMeasuredHeight() + x);
                return true;
            }
            int M3 = (i + i5) - gl.M(88.0f);
            view.layout(M3, 0, view.getMeasuredWidth() + M3, view.getMeasuredHeight());
            return true;
        }
    }

    public final void h1() {
        int i = 0;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i < k12VarArr.length) {
                k12 k12Var = k12VarArr[i];
                if (k12Var != null) {
                    k12Var.B();
                }
                i++;
            } else {
                this.c4 = true;
                return;
            }
        }
    }

    @Override
    public final boolean i0(View view, int i, int i2) {
        boolean z;
        WindowInsets windowInsets;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.d2;
        a62 a62Var = chatAttachAlertPhotoLayout.w;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        o52 o52Var = chatAttachAlertPhotoLayout.r;
        zr zrVar = chatAttachAlertPhotoLayout.s;
        int i3 = 0;
        if (i < i2) {
            z = true;
        } else {
            z = false;
        }
        if (view == chatAttachAlertPhotoLayout.Q) {
            if (chatAttachAlertPhotoLayout.c0 && !chatAttachAlertPhotoLayout.e0) {
                int Q = s12Var.Q() + i;
                if (s12Var.h != null) {
                    i3 = (int) (windowInsets.getSystemWindowInsetRight() * 1.0f);
                }
                chatAttachAlertPhotoLayout.Q.measure(View.MeasureSpec.makeMeasureSpec(i3 + Q, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                return true;
            }
        } else {
            yc ycVar = chatAttachAlertPhotoLayout.k0;
            if (view == ycVar) {
                if (z) {
                    ycVar.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(126.0f), 1073741824));
                    return true;
                }
                ycVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(126.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                return true;
            }
            o6d o6dVar = chatAttachAlertPhotoLayout.m0;
            if (view == o6dVar) {
                if (z) {
                    o6dVar.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
                    return true;
                }
                o6dVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                return true;
            } else if (view == o52Var) {
                chatAttachAlertPhotoLayout.K0 = true;
                if (z) {
                    o52Var.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824));
                    if (zrVar.o) {
                        o52Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                        zrVar.i1(0);
                        a62Var.f();
                    }
                } else {
                    o52Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                    if (!zrVar.o) {
                        o52Var.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                        zrVar.i1(1);
                        a62Var.f();
                    }
                }
                chatAttachAlertPhotoLayout.K0 = false;
                return true;
            }
        }
        return false;
    }

    public final void i1() {
        int i = 0;
        this.c4 = false;
        while (true) {
            k12[] k12VarArr = this.t2;
            if (i >= k12VarArr.length) {
                break;
            }
            k12 k12Var = k12VarArr[i];
            if (k12Var != null) {
                k12Var.D();
            }
            i++;
        }
        if (isShowing()) {
            this.W3.o();
        }
        p12 p12Var = this.x3;
        if (p12Var != null) {
            p12Var.f();
        }
    }

    @Override
    public final boolean j0() {
        int i;
        this.d2.setTranslationX(0.0f);
        this.k3.setAlpha(0.0f);
        this.i3.setAlpha(1.0f);
        this.b.setTranslationY(this.b.getMeasuredHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        this.n4 = animatorSet;
        d12 d12Var = this.l4;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, d12Var, 0.0f, 400.0f));
        this.n4.setDuration(400L);
        this.n4.setStartDelay(20L);
        Float valueOf = Float.valueOf(0.0f);
        d12Var.getClass();
        d12Var.a(this, valueOf);
        this.n4.start();
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D0, 1.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new b02(this, (byte) 3));
        hsa hsaVar = this.m4;
        if (hsaVar != null) {
            hsaVar.d();
        }
        hsa hsaVar2 = new hsa((Object) this.b, (rl4) hsa.p, 0.0f);
        this.m4 = hsaVar2;
        y57 y57Var = this.E3;
        isa isaVar = hsaVar2.m;
        if (y57Var != null) {
            isaVar.a(0.75f);
            this.m4.m.b(350.0f);
        } else {
            isaVar.a(0.75f);
            this.m4.m.b(350.0f);
        }
        this.m4.h();
        if (this.K) {
            this.c.setLayerType(2, null);
        }
        this.B0 = (byte) 1;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.A0 = animatorSet2;
        pn pnVar = rn.d;
        if (this.p0) {
            i = this.q0;
        } else {
            i = 0;
        }
        animatorSet2.playTogether(ObjectAnimator.ofInt(this.Z, pnVar, i));
        this.A0.setDuration(400L);
        this.A0.setStartDelay(20L);
        this.A0.setInterpolator(this.l0);
        on onVar = new on(null);
        qn1 qn1Var = new qn1(this, onVar, this.z0, (byte) 14);
        this.m4.a(new y11(this, qn1Var, (byte) 1));
        this.A0.addListener(new v5(this, qn1Var, (byte) 14));
        onVar.d();
        ep7.e().k(ep7.j1, 512);
        this.A0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        v1(0.0f);
        ofFloat2.addUpdateListener(new b02(this, (byte) 4));
        ofFloat2.setStartDelay(25L);
        ofFloat2.setDuration(200L);
        ofFloat2.setInterpolator(t43.f);
        ofFloat2.start();
        return true;
    }

    public final void j1() {
        y57 y57Var = this.E3;
        e eVar = this.Z1;
        int i = this.G3;
        if (y57Var != null && y57Var.o5() && !fd2.z(i, 24, y57.B0(this.E3.k)) && (eVar instanceof cv1)) {
            cv1 cv1Var = (cv1) eVar;
            i87 i87Var = cv1Var.y5;
            if (i87Var == null) {
                i87Var = i87.b(this.E3.k.suggested_post);
            }
            if (!wza.R(i, i87Var.a)) {
                cv1Var.vc(i87Var);
                return;
            }
        }
        if (this.E1 - this.F1 < 0) {
            gl.A3(this.t1);
            gl.A3(this.u1);
            try {
                this.F2.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!ce7.s1(i).M3() && ce7.s1(i).l4.p1.f() > this.F1) {
                z1(eVar);
                return;
            }
            return;
        }
        if (this.E3 == null && (eVar instanceof cv1)) {
            cv1 cv1Var2 = (cv1) eVar;
            if (cv1Var2.W7()) {
                ij.J(getContext(), cv1Var2.a(), new a02(this, (byte) 14), this.J0);
                return;
            }
        }
        k12 k12Var = this.v2;
        if (k12Var != this.d2 && k12Var != this.k2) {
            if (!k12Var.L(true, 0, 0, this.K2, b1())) {
                this.A4 = true;
                dismiss();
                return;
            }
            return;
        }
        q1(true, 0, 0, this.K2, b1());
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
        } else if (i == 6 && gl.I1(eVar)) {
            if (this.i2 == null) {
                x42 x42Var = new x42(this, getContext(), this.J0, (this.B1 || this.O3) ? false : false);
                this.i2 = x42Var;
                this.t2[5] = x42Var;
                w42 w42Var = this.t4;
                if (w42Var != null) {
                    x42Var.setDelegate(w42Var);
                } else if (eVar instanceof cv1) {
                    x42Var.setDelegate(new a02(this, (byte) 18));
                }
            }
            B1(this.i2);
        }
    }

    @Override
    public final void l0() {
        if (this.v2.s()) {
            dismiss();
        }
    }

    public final void l1(boolean z) {
        if (!this.K3 && z) {
            c82 c82Var = new c82(3, this, this.J0, getContext());
            this.N1 = c82Var;
            B1(c82Var);
        }
        int i = 1;
        if (this.f2 == null) {
            c22 c22Var = new c22(this, this.J0, getContext());
            this.f2 = c22Var;
            this.t2[3] = c22Var;
            c22Var.setupBlurredSearchField(this.E4);
            this.f2.setDelegate(new a02(this, (byte) 17));
            if (this.B1) {
                this.f2.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            TLRPC.Chat chat = ((cv1) eVar).e;
            c22 c22Var2 = this.f2;
            if ((chat == null || fd2.N(chat) || !chat.slowmode_enabled) && this.E3 == null) {
                i = -1;
            }
            c22Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            B1(this.f2);
        }
    }

    public final void m1() {
        boolean z;
        if (!this.N3) {
            c82 c82Var = new c82(5, this, this.J0, getContext());
            this.N1 = c82Var;
            B1(c82Var);
        }
        if (this.e2 == null) {
            g32 g32Var = new g32(this, this.J0, getContext());
            this.e2 = g32Var;
            this.t2[2] = g32Var;
            g32Var.setupBlurredSearchField(this.E4);
            this.e2.setDelegate(new b12(this));
        }
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            TLRPC.Chat chat = ((cv1) eVar).e;
            g32 g32Var2 = this.e2;
            if (chat != null && !fd2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            g32Var2.setMultipleSelectionAllowed(z);
        }
        B1(this.e2);
    }

    public final void n1(boolean z) {
        int i;
        if (!this.H3 && z) {
            c82 c82Var = new c82(4, this, this.J0, getContext());
            this.N1 = c82Var;
            B1(c82Var);
        }
        boolean z2 = false;
        if (this.j2 == null) {
            if (this.H1) {
                i = 2;
            } else {
                i = 0;
            }
            z32 z32Var = new z32(i, this, this.J0, getContext());
            this.j2 = z32Var;
            this.t2[4] = z32Var;
            z32Var.setDelegate(new c12(this));
        }
        int i2 = 1;
        if (this.B1) {
            this.j2.setMaxSelectedFiles(1);
        } else {
            e eVar = this.Z1;
            if (eVar instanceof cv1) {
                TLRPC.Chat chat = ((cv1) eVar).e;
                z32 z32Var2 = this.j2;
                if ((chat == null || fd2.N(chat) || !chat.slowmode_enabled) && this.E3 == null) {
                    i2 = -1;
                }
                z32Var2.setMaxSelectedFiles(i2);
            } else {
                this.j2.setMaxSelectedFiles(this.P3);
                z32 z32Var3 = this.j2;
                if (!this.H1 && !this.Q1) {
                    z2 = true;
                }
                z32Var3.setCanSelectOnlyImageFiles(z2);
            }
        }
        z32 z32Var4 = this.j2;
        z32Var4.e0 = this.H1;
        if (z) {
            B1(z32Var4);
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
        x10 x10Var = this.U2;
        if (x10Var.o0) {
            x10Var.o(true);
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
            gl.m3(this, eVar.isLightStatusBar());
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

    @Override
    public final void p0() {
        super.p0();
        try {
            I0();
            rl0 rl0Var = this.V1;
            if (rl0Var != null) {
                rl0Var.updateColors();
            }
            int v0 = pqb.v0(pqb.j5, this.J0);
            r7 r7Var = this.h3;
            if (r7Var != null && v0 != this.o4) {
                this.o4 = v0;
                r7Var.setIconColor(v0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p1() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        x10 x10Var = this.U2;
        int i = 1;
        if (x10Var.o0) {
            x10Var.o(true);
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
            k12[] k12VarArr = this.t2;
            if (i >= k12VarArr.length) {
                break;
            }
            k12 k12Var = k12VarArr[i];
            if (k12Var != null) {
                k12Var.p();
                this.b.removeView(k12VarArr[i]);
                k12VarArr[i] = null;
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
                WeakHashMap weakHashMap = zjc.a;
                pjc.c(fragmentView);
            }
        }
    }

    public final boolean q1(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.F3) {
            return false;
        }
        e eVar = this.Z1;
        if (eVar instanceof cv1) {
            cv1 cv1Var = (cv1) eVar;
            TLRPC.Chat chat = cv1Var.e;
            if (cv1Var.h() != null || ((fd2.T(chat) && chat.megagroup) || !fd2.T(chat))) {
                SharedPreferences.Editor edit = ce7.s1(this.G3).X3.edit();
                edit.putBoolean("silent_" + cv1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (H0(V0().getText())) {
            return true;
        }
        F0();
        if (this.q1.f) {
            this.F3 = true;
            this.W3.z0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long W0 = W0();
        k12 k12Var = this.v2;
        if (k12Var != null) {
            i3 = k12Var.getSelectedItemsCount();
        }
        return ij.Y(this.G3, W0, S0() + i3, new gfc() {
            @Override
            public final void a(Object obj) {
                s12 s12Var = s12.this;
                s12Var.F3 = true;
                s12Var.W3.z0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    @Override
    public final void r0(boolean z) {
        this.r0 = true;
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
        su3 V0 = V0();
        this.W1 = z;
        su3 V02 = V0();
        int i2 = 0;
        if (this.A2.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        k12 k12Var = this.v2;
        if (k12Var != this.d2 && k12Var != this.k2) {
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
        q02 q02Var = this.L2;
        float f3 = 1.0f;
        t02 t02Var = this.z2;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            q02Var.setVisibility(i3);
            ViewPropertyAnimator animate = q02Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).setUpdateListener(new b02(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final s12 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    s12 s12Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z7 || !z6) {
                                s12Var.L2.setVisibility(8);
                            }
                            s12Var.M1();
                            return;
                        default:
                            if (z7 || !z6) {
                                s12Var.z2.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            t02Var.setVisibility(0);
            ViewPropertyAnimator animate2 = t02Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = t02Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(t43Var).setUpdateListener(new b02(this, (byte) 1)).withEndAction(new Runnable(this) {
                public final s12 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    s12 s12Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z7 || !z6) {
                                s12Var.L2.setVisibility(8);
                            }
                            s12Var.M1();
                            return;
                        default:
                            if (z7 || !z6) {
                                s12Var.z2.setVisibility(8);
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
            q02Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            q02Var.setAlpha(f);
            M1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            t02Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = t02Var.getMeasuredHeight();
            }
            t02Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            t02Var.setVisibility(i2);
        }
        if (V0 != V02) {
            V0.k(true);
            V02.setText(gm.cloneSpans(V0.getText()));
            V02.getEditText().setAllowTextEntitiesIntersection(V0.getEditText().getAllowTextEntitiesIntersection());
            if (V0.getEditText().isFocused()) {
                V02.getEditText().requestFocus();
                V02.getEditText().setSelection(V0.getEditText().getSelectionStart(), V0.getEditText().getSelectionEnd());
            }
        }
        gl.d3(new vq0(this, (byte) 1));
    }

    public final void s1(int i, y57 y57Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (y57Var != null && (chatAttachAlertPhotoLayout = this.d2) != null) {
            chatAttachAlertPhotoLayout.Z();
        }
        if (this.E3 == y57Var && this.D3 == i) {
            return;
        }
        this.E3 = y57Var;
        if (y57Var != null && y57Var.z2()) {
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
        if (eVar instanceof cv1) {
            this.i0 = ((cv1) eVar).X7();
        }
        H1();
        this.p3 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int o = en2.o(pqb.v0(pqb.a7, this.J0), 0);
            this.H0 = o;
            gl.p3(this, o, false, null);
            if (gl.B(this.H0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            gl.j3(this, z);
        }
        if (this.j4) {
            this.j4 = false;
            x10 x10Var = this.U2;
            x10Var.updateColors();
            x10Var.invalidate();
            e1();
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        int i2;
        if (i == 0) {
            O0();
            K0();
            return;
        }
        int i3 = 1;
        if (i == 2) {
            K0();
            g72 g72Var = this.g2;
            if (g72Var != null) {
                if (this.w2 != g72Var) {
                    if (this.v2 == g72Var) {
                        i2 = 0;
                    }
                } else {
                    i2 = 1;
                }
                L1(i2);
            }
            g72 g72Var2 = this.h2;
            if (g72Var2 != null) {
                if (this.w2 != g72Var2) {
                    if (this.v2 == g72Var2) {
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
            z02 z02Var = this.F2;
            if (z02Var != null) {
                z02Var.setEphemeralFactor(f);
                z02Var.setSameWidthFactor(f);
            }
        }
    }

    public final void t1(float f) {
        int i;
        float translationY = this.b.getTranslationY() - this.s2;
        this.s2 = this.b.getHeight() * f;
        this.b.setTranslationY(translationY);
        m42 m42Var = this.q2;
        if (m42Var != null) {
            m42Var.setSendTransitionProgress(f);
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
        int o = en2.o(pqb.v0(pqb.a7, this.J0), Math.min(255, Math.max(0, (int) (f * 255.0f))));
        this.H0 = o;
        gl.p3(this, o, false, null);
        if (gl.B(this.H0) > 0.721d) {
            z = true;
        }
        gl.j3(this, z);
        this.c.invalidate();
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
            s12 s12Var = chatAttachAlertPhotoLayout.b;
            if (s12Var.N2 == 0 || s12Var.z1) {
                z = false;
            }
            chatAttachAlertPhotoLayout.h1 = z;
        }
    }

    @Override
    public final void x() {
        if (this.Z1 instanceof cv1) {
            String[] strArr = MediaController.W1;
        } else {
            String[] strArr2 = MediaController.W1;
        }
        this.v2.y();
        gl.h2(sc6.M0(2131754917, "AccDescrAttachButton"));
        this.p3 = true;
        if (!this.J3 && !this.I3) {
            G0();
        }
    }

    public final void x1(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.x1(boolean):void");
    }

    @Override
    public final boolean y() {
        return true;
    }

    public final void y1(long r26, java.lang.String r28, boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.y1(long, java.lang.String, boolean, boolean):void");
    }

    public final void z1(e eVar) {
        if ((eVar instanceof cv1) && fd2.V(((cv1) eVar).e)) {
            new e31(this.o3, this.J0).f(ce7.s1(this.G3).l4.p1.f(), new gy1(this, eVar, (byte) 5)).j();
        }
    }

    @Override
    public final void v0(float f, int i) {
    }

    public s12(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
