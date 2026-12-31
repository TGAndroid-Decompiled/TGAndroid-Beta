package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public class jl3 extends e implements ss7, kn4, ka4, gn6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final rh3 K4 = new rh3((byte) 1);
    public static float L4;
    public kz1 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final en0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final en0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public dj3 C4;
    public yk3 D0;
    public ma2 D1;
    public boolean D2;
    public float D3;
    public final ArrayList D4;
    public boolean E0;
    public FrameLayout E1;
    public boolean E2;
    public boolean E3;
    public final RectF E4;
    public int F0;
    public FrameLayout F1;
    public boolean F2;
    public boolean F3;
    public final RectF F4;
    public sk3 G0;
    public uj3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public nla H0;
    public wj3 H1;
    public dl3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public bk3 I0;
    public t7 I1;
    public ArrayList I2;
    public cn I3;
    public boolean J;
    public kl3 J0;
    public final TextPaint J1;
    public String J2;
    public no J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public sj3 K1;
    public CharSequence K2;
    public ek3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public jia L2;
    public final tj3 L3;
    public ValueAnimator M;
    public float M0;
    public sj3 M1;
    public jf3 M2;
    public final tj3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public lh3 N3;
    public boolean O;
    public wb O0;
    public ml3 O1;
    public boolean O2;
    public r7g O3;
    public boolean P;
    public wx5 P0;
    public ll3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public gk3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public hm3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public vff S1;
    public int S2;
    public final r7g S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final xi3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public to2 V1;
    public int V2;
    public boolean V3;
    public c41 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final xi3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public bf Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public w08 a1;
    public boolean a2;
    public boolean a3;
    public q93 a4;
    public final zn0 b;
    public xk3 b0;
    public hh3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final zn0 c;
    public q0a c0;
    public hh3 c1;
    public TLObject c2;
    public jl3 c3;
    public ArrayList c4;
    public final zn0 d;
    public f0a d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final zn0 e;
    public trf e0;
    public boolean e1;
    public int e2;
    public iqb e3;
    public CharSequence e4;
    public final zn0 f;
    public ak4 f0;
    public final ArrayList f1;
    public boolean f2;
    public lqb f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public wf0 g3;
    public float g4;
    public final zn0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public nd0 h3;
    public boolean h4;
    public il3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public ze0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public hr5 k4;
    public os3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final zn0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public c41 n4;
    public t7 o0;
    public t7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public t7 p0;
    public t7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public t7 q0;
    public t7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final zn0 r;
    public b29 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final zn0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public wj5 t0;
    public c8 t1;
    public String t2;
    public c41 t3;
    public int t4;
    public wj5 u0;
    public c8 u1;
    public final vi7 u2;
    public final ep u3;
    public final ts3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final k45 v4;
    public final ybg w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final k45 w4;
    public boolean x;
    public ds4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final g45 x4;
    public int y;
    public ds4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final en0 y4;
    public k61 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final en0 z4;

    public jl3(Bundle bundle) {
        super(bundle);
        byte b;
        en0 en0Var;
        en0 en0Var2;
        en0 en0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        t43 t43Var = t43.h;
        this.b = new zn0(1, this, t43Var, 350L, false);
        this.c = new zn0(2, this, t43Var, 350L, false);
        this.d = new zn0(3, this, t43Var, 350L, false);
        this.e = new zn0(4, this, t43Var, 350L, false);
        this.f = new zn0(5, this, t43Var, 350L, false);
        this.h = new zn0(6, this, t43Var, 350L, false);
        this.n = new zn0(7, this, t43Var, 350L, false);
        this.r = new zn0(8, this, t43Var, 350L, false);
        this.s = new zn0(9, this, t43Var, 350L, false);
        this.w = new ybg(new xi3(this, (byte) 7));
        this.y = -1;
        this.J = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.U = true;
        this.g0 = 1.0f;
        this.C0 = new UndoView[2];
        this.f1 = new ArrayList();
        this.k1 = new Paint();
        this.n1 = new ArrayList();
        new Paint(1);
        this.J1 = new TextPaint(1);
        this.Z1 = true;
        this.h2 = true;
        this.n2 = true;
        this.u2 = new Object();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new ep((int[]) null);
        this.L3 = new tj3(this, (byte) 0);
        this.M3 = new tj3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = sc4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        lq3 lq3Var = new lq3((byte) 27);
        zf zfVar = new zf(i2, (byte) 6);
        ?? obj = new Object();
        obj.d = new LinkedHashMap();
        obj.a = lq3Var;
        obj.b = (HashSet) hashMap.get(Integer.valueOf(i2));
        obj.c = zfVar;
        this.S3 = obj;
        this.T3 = new xi3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new xi3(this, (byte) 9);
        this.X3 = -1;
        this.g4 = 1.0f;
        this.t4 = -1;
        ArrayList arrayList = new ArrayList();
        this.D4 = arrayList;
        RectF rectF = new RectF();
        this.E4 = rectF;
        RectF rectF2 = new RectF();
        this.F4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        g45 d = this.glassEngine.d(new ri3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            ts3 ts3Var = new ts3(false);
            this.u4 = ts3Var;
            k45 k45Var = new k45(d);
            this.w4 = k45Var;
            k45Var.f = d;
            k45Var.d = ts3Var;
            k45Var.e = -2;
            k45 k45Var2 = new k45(null);
            this.v4 = k45Var2;
            k45Var2.f = d;
            k45Var2.d = ts3Var;
            k45Var2.e = -3;
            en0Var2 = new en0(k45Var, k45Var, k45Var);
            this.A4 = en0Var2;
            en0Var2.k = true;
            if (a3i.e(262144)) {
                M = pm.M(8.0f);
            } else {
                M = pm.M(48.0f);
            }
            en0Var2.d = M;
            en0Var2.e = M;
            en0Var = new en0(k45Var2, k45Var2, k45Var2);
            this.y4 = en0Var;
            en0Var.k = true;
            int M2 = pm.M(48.0f);
            en0Var.d = M2;
            en0Var.e = M2;
            en0Var3 = new en0(k45Var2, k45Var2, k45Var2);
            this.z4 = en0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            en0Var = new en0(d, d, d);
            this.y4 = en0Var;
            en0Var2 = new en0(d, d, d);
            this.A4 = en0Var2;
            en0Var3 = new en0(d, d, d);
            this.z4 = en0Var3;
        }
        en0 en0Var4 = new en0(d, d, d);
        this.B4 = en0Var4;
        j35 j35Var = this.glassEngine;
        en0Var2.j = j35Var;
        en0Var.j = j35Var;
        en0Var3.j = j35Var;
        en0Var4.j = j35Var;
    }

    public static void F4(l5 l5Var) {
        SharedPreferences.Editor editor;
        int i = l5Var.a;
        boolean[] zArr = J4;
        if (!zArr[i]) {
            gg7 w1 = gg7.w1(i);
            if (w1.p2 == 0 && !w1.getUserConfig().W) {
                SharedPreferences sharedPreferences = gg7.w1(w1.currentAccount).c4;
                if (sharedPreferences.contains("EnableGroup")) {
                    boolean z = sharedPreferences.getBoolean("EnableGroup", true);
                    editor = sharedPreferences.edit();
                    if (!z) {
                        editor.putInt("EnableGroup2", Integer.MAX_VALUE);
                        editor.putInt("EnableChannel2", Integer.MAX_VALUE);
                    }
                    editor.remove("EnableGroup").commit();
                } else {
                    editor = null;
                }
                if (sharedPreferences.contains("EnableAll")) {
                    boolean z2 = sharedPreferences.getBoolean("EnableAll", true);
                    if (editor == null) {
                        editor = sharedPreferences.edit();
                    }
                    if (!z2) {
                        editor.putInt("EnableAll2", Integer.MAX_VALUE);
                    }
                    editor.remove("EnableAll").commit();
                }
                if (editor != null) {
                    editor.commit();
                }
                w1.p2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    ?? tLMethod = new TLMethod();
                    if (i2 == 0) {
                        tLMethod.peer = new v3c((byte) 1);
                    } else if (i2 == 1) {
                        tLMethod.peer = new v3c((byte) 2);
                    } else {
                        tLMethod.peer = new v3c((byte) 0);
                    }
                    w1.getConnectionsManager().sendRequest(tLMethod, new jb7(w1, i2, (byte) 1));
                }
                w1.getConnectionsManager().sendRequest(new ewd((byte) 9), new ja7(w1, (byte) 9));
            }
            if (!w1.getUserConfig().X && !w1.q2) {
                w1.q2 = true;
                w1.getConnectionsManager().sendRequest(new TLMethod<>(), new ja7(w1, (byte) 16));
            }
            w1.g3(0, 0, 100, true, null);
            if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.referer = w1.z3;
                w1.getConnectionsManager().sendRequest(tLMethod2, new ja7(w1, (byte) 8));
            }
            w1.r3(0, zhf.h(i).f(), false);
            uv2.r(i).f();
            cw6.e0(i).x(false);
            pm.i3(new qb3(l5Var, (byte) 7), 200L);
            Iterator it = w1.E3.iterator();
            while (it.hasNext()) {
                cw6.e0(i).f1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public static void J3(wu1 wu1Var, z77 z77Var) {
        CharSequence charSequence;
        if (z77Var != null && z77Var.C2()) {
            try {
                if (!TextUtils.isEmpty(z77Var.z)) {
                    charSequence = z77Var.z;
                } else {
                    charSequence = z77Var.v;
                }
                CharSequence z1 = pm.z1(charSequence, z77Var.b2, null);
                if (z1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                    nq4[] nq4VarArr = (nq4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nq4.class);
                    if (nq4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(nq4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(nq4VarArr[0]);
                        for (int i = 1; i < nq4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(nq4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(nq4VarArr[i]);
                            if (spanStart2 != spanEnd) {
                                if (spanStart2 > spanEnd) {
                                    for (int i2 = spanEnd; i2 <= spanStart2; i2++) {
                                        if (Character.isWhitespace(spannableStringBuilder.charAt(i2))) {
                                        }
                                    }
                                }
                            }
                            spanEnd = spanStart3;
                        }
                        wu1Var.Yb(z77Var.Q1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public static hh3 u3(il3 il3Var) {
        fl3 fl3Var = il3Var.a;
        for (int i = 0; i < fl3Var.getChildCount(); i++) {
            View childAt = fl3Var.getChildAt(i);
            if (childAt instanceof hh3) {
                hh3 hh3Var = (hh3) childAt;
                if (hh3Var.U()) {
                    return hh3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        ek3 ek3Var = this.K3;
        if (ek3Var != null && ek3Var.c()) {
            return this.K3.e;
        }
        return 0.0f;
    }

    public final void A4() {
        gg7.w1(this.currentAccount).A4(0L, "PREMIUM_CHRISTMAS");
        A5();
        c41 G = j41.b0(this).G(2131624048, 4, rf6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void A5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.A5():void");
    }

    public final float B3() {
        return -pm.Y1(this.b.e, pm.M(4.0f), pm.M(48.0f));
    }

    public final void B4() {
        gg7.w1(this.currentAccount).A4(0L, "PREMIUM_RESTORE");
        A5();
    }

    public final void B5() {
        u98 u98Var;
        fl3 fl3Var;
        boolean z;
        int i;
        try {
            uj3 uj3Var = this.G1;
            if (uj3Var != null && uj3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(ave.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ave.s8));
            }
            yk3 yk3Var = this.D0;
            int i2 = 0;
            if (yk3Var != null && (yk3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.D()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.D0.getSelectorDrawable();
                if (z) {
                    i = ave.pi;
                } else {
                    i = ave.E8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.D0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.P(getThemedColor(ave.K8), false);
                    this.actionBar.P(getThemedColor(ave.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(ave.X5));
                }
                H5();
            }
            if (this.i0 != null) {
                while (true) {
                    il3[] il3VarArr = this.i0;
                    if (i2 >= il3VarArr.length) {
                        break;
                    }
                    il3 il3Var = il3VarArr[i2];
                    if (il3Var != null && (fl3Var = il3Var.a) != null) {
                        fl3Var.setGlowColor(getThemedColor(ave.X5));
                    }
                    i2++;
                }
            }
            sk3 sk3Var = this.G0;
            if (sk3Var != null && (u98Var = sk3Var.e0) != null) {
                u98Var.setGlowColor(getThemedColor(ave.X5));
            }
            wj3 wj3Var = this.H1;
            if (wj3Var != null) {
                wj3Var.setScrimViewBackgroundColor(getThemedColor(ave.X5));
            }
            wj5 wj5Var = this.t0;
            if (wj5Var != null) {
                wj5Var.i(getThemedColor(ave.oj));
            }
            wj5 wj5Var2 = this.u0;
            if (wj5Var2 != null) {
                wj5Var2.i(getThemedColor(ave.oj));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final t8b C3() {
        return getMessagesController().S1();
    }

    public final void C4() {
        String str;
        gg7 w1 = gg7.w1(this.currentAccount);
        if (this.F3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        w1.A4(0L, str);
        A5();
    }

    public final void C5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.C5(boolean, boolean):void");
    }

    public final UndoView D3() {
        q3();
        UndoView[] undoViewArr = this.C0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(true, 2);
            cl3 cl3Var = (cl3) this.fragmentView;
            cl3Var.removeView(undoViewArr[0]);
            cl3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void D4() {
        gg7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
        A5();
    }

    public final void D5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.D5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final mf7 E3() {
        il3[] il3VarArr = this.i0;
        if (il3VarArr != null && il3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (mf7) V0.get(i);
            }
        }
        return null;
    }

    public final void E4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.E4():void");
    }

    public final void E5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        ds4 ds4Var = this.x0;
        if (ds4Var != null) {
            ds4Var.setTranslationY(f);
        }
        ds4 ds4Var2 = this.y0;
        if (ds4Var2 != null) {
            ds4Var2.setTranslationY(f - pm.M(52.0f));
            wj5 wj5Var = this.t0;
            if (wj5Var != null) {
                wj5Var.setTranslationY(f - pm.M(52.0f));
            }
        }
    }

    @Override
    public final k45 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (!this.q2 && this.W0 == 0 && this.d3 == 0 && this.b3 == 0) {
            gg7 messagesController = getMessagesController();
            messagesController.getClass();
            if (oia.m1 && messagesController.W.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void F5(boolean z) {
        boolean z2;
        boolean z3 = this.q2;
        if ((!z3 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && ((!this.o2 || z3) && !this.d4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ds4 ds4Var = this.x0;
        if (ds4Var != null) {
            ds4Var.e(z2, z);
        }
        ds4 ds4Var2 = this.y0;
        if (ds4Var2 != null) {
            ds4Var2.e(z2, z);
        }
    }

    @Override
    public final void G0(float f, int i) {
        t7 t7Var;
        if (i == 3 && (t7Var = this.p0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (oia.o() != 0) {
                    gkd gkdVar = cw6.e0(this.currentAccount).H;
                    String w0 = PremiumPreviewFragment.w0(2);
                    if (gkdVar != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < gkdVar.video_sections.size()) {
                                if (gkdVar.video_sections.get(i2).equals(w0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            le4.I(this.currentAccount).a0(gkdVar.videos.get(i2), gkdVar, 3, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            animatedVectorDrawable.reset();
        }
    }

    public final boolean G3() {
        ArrayList arrayList = this.I2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void G4(long j) {
        boolean z;
        long j2 = j;
        qub qubVar = (qub) getMessagesController().W.f(j2);
        int i = 0;
        if (qubVar instanceof fvb) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(qubVar.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((qub) obj).id);
            }
            return;
        }
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], qubVar)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (z) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.W1.size()) {
                        break;
                    } else if (((qub) this.W1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i2 < 0) {
                    c5(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().z2(j2) || getMessagesController().G2(j2)) {
            gg7 messagesController = getMessagesController();
            wi7 messagesStorage = messagesController.getMessagesStorage();
            id7 id7Var = new id7(messagesController, j2);
            tq3 tq3Var = messagesStorage.a;
            bf2 bf2Var = new bf2(messagesStorage, j2, id7Var, (byte) 5);
            j2 = j2;
            tq3Var.b(bf2Var);
        }
        getMessagesController().z3(j2, 0L);
        gg7 messagesController2 = getMessagesController();
        int i5 = qubVar.top_message;
        messagesController2.u3(j2, i5, i5, qubVar.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.r0 != null) {
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().K.size()) {
                        if (getFileLoader().V(((z77) getDownloadController().K.get(i2)).W0())) {
                            z3 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z3 = false;
                        break;
                    }
                }
                if (getDownloadController().M.size() <= 0 && !z3 && (this.k0.getVisibility() != 0 || this.k0.getAlpha() != 1.0f || z2)) {
                    this.m0 = false;
                } else {
                    this.m0 = true;
                }
                a3();
                boolean z5 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i3 = this.i2;
                if (i3 == 3 || i3 == 5) {
                    z4 = true;
                }
                c8 c8Var = this.s0;
                if (z5) {
                    if (z4) {
                        i = 2131748214;
                    } else {
                        i = 2131748213;
                    }
                } else {
                    i = 2131748212;
                }
                c8Var.setSubtext(rf6.M0(i, null));
                this.r0.b(z5, z4, z);
            }
        }
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof hh3) {
                ((hh3) view).a0(false, true);
            } else if (view instanceof f09) {
                ((f09) view).u(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof hh3) {
            ((hh3) view).a0(true, true);
        } else if (view instanceof f09) {
            ((f09) view).u(true, true);
        }
        return true;
    }

    public final void H3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ze0 ze0Var = this.j1;
        if (ze0Var != null) {
            ze0Var.c(true, 0.0f);
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null) {
            yk3Var.c(ave.E8, ave.C8, ave.D8, ave.F8, ave.X5);
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (this.z3 == 0.0f) {
            return;
        }
        f5(-x3());
        int i2 = 0;
        while (true) {
            il3[] il3VarArr = this.i0;
            if (i2 >= il3VarArr.length) {
                break;
            }
            il3 il3Var = il3VarArr[i2];
            if (il3Var != null) {
                il3Var.a.P0(true);
            }
            i2++;
        }
        if (this.O) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, pm.M(i + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new zi3(this, max, (byte) 1));
        this.A3.addListener(new nk3(this, max, (byte) 0));
        this.A3.setInterpolator(t43.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                mf7 mf7Var = (mf7) arrayList.get(i3);
                yh4.H0(mf7Var, mf7Var.g, mf7Var.b, mf7Var.c, mf7Var.n, mf7Var.m, mf7Var.h, mf7Var.i, mf7Var.j, false, false, true, true, false, this, null);
                i3++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().C4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        z5(true);
        if (this.i0 != null) {
            int i4 = z2;
            while (true) {
                il3[] il3VarArr2 = this.i0;
                if (i4 >= il3VarArr2.length) {
                    break;
                }
                il3VarArr2[i4].d.L = z2;
                i4++;
            }
        }
        int i5 = gg7.A5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        Q5(196608 | i6, true);
    }

    public final boolean H4(defpackage.iqb r6, defpackage.s8d r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.H4(iqb, s8d):boolean");
    }

    public final void H5() {
        int i;
        int i2;
        if (this.x3 && this.actionBar != null) {
            if (this.b3 == 0 && this.d3 == 0) {
                i = ave.p8;
            } else {
                i = ave.I8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = ave.s8;
            aVar.L(en2.f(this.C1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(en2.f(this.C1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.b3 == 0 && this.d3 == 0) {
                i2 = ave.n8;
            } else {
                i2 = ave.H8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(en2.f(this.C1, themedColor2, getThemedColor(ave.t8)), false);
        }
    }

    @Override
    public final List I() {
        return Arrays.asList(new jn4(rf6.M0(2131751571, null)), new jn4(rf6.M0(2131751999, null), new li3(this, (byte) 28)), new jn4(rf6.M0(2131751572, null), new li3(this, (byte) 29)));
    }

    public final void I2(yj4 yj4Var) {
        sk3 sk3Var;
        if (this.v3 && (sk3Var = this.G0) != null) {
            ArrayList arrayList = sk3Var.G0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (yj4Var.b((yj4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(yj4Var);
            xk3 xk3Var = this.b0;
            ArrayList arrayList2 = xk3Var.K;
            arrayList2.add(yj4Var);
            xk3Var.N = arrayList2.size() - 1;
            xk3Var.f();
            this.b0.r.getText().clear();
            D5(true, null, null, false, true);
        }
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (!z || !this.g2) {
            this.d4 = z;
            F5(true);
            if (z) {
                wj5 wj5Var = this.t0;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                wj5 wj5Var2 = this.u0;
                if (wj5Var2 != null) {
                    wj5Var2.f(true);
                }
            }
        }
    }

    public final boolean I4(s8d s8dVar) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (s8dVar != null && !iif.B(s8dVar) && !iif.z(s8dVar)) {
            Boolean bool = tL_requestPeerTypeUser.bot;
            if (bool == null || bool.booleanValue() == s8dVar.bot) {
                Boolean bool2 = tL_requestPeerTypeUser.premium;
                if (bool2 == null || bool2.booleanValue() == s8dVar.premium) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void I5() {
        jia jiaVar;
        int i;
        uj3 uj3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (uj3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            J5();
            if (arrayList.isEmpty()) {
                if (this.W0 == 3 && this.k2 == null) {
                    i = 2131750493;
                } else {
                    i = 2131745192;
                }
                String M0 = rf6.M0(i, null);
                boolean z = this.Z3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.S(M0, true, 350L, t43.h);
                }
                if (this.G1.getTag() != null) {
                    this.G1.S0(false, false, false);
                    this.G1.W();
                    this.G1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.G1.getTag() == null) {
                    if (!G3() && this.J2 == null) {
                        this.G1.setFieldText("");
                    }
                    this.G1.setTag(1);
                    if (!this.f4 && (jiaVar = this.L2) != null) {
                        this.f4 = true;
                        String M02 = rf6.M0(2131744952, null);
                        jiaVar.j();
                        jiaVar.J = M02;
                        ((kpa) jiaVar.a[0].f).l(M02, false);
                        d5a d5aVar = new d5a(jiaVar, (byte) 17);
                        jiaVar.K = d5aVar;
                        pm.i3(d5aVar, 1000L);
                    }
                }
                this.H1.g(Math.max(1, arrayList.size()), true);
                int i2 = this.X0 + (!TextUtils.isEmpty(this.G1.getFieldText()) ? 1 : 0);
                int size = arrayList.size();
                int i3 = 0;
                long j = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    long longValue = ((Long) obj).longValue();
                    long Q1 = getMessagesController().Q1(longValue);
                    if (Q1 <= 0 && longValue > 0) {
                        Q1 = nth.j(getMessagesController().R2(longValue));
                    }
                    j += Q1;
                }
                this.H1.i(i2, j, true);
                this.G1.S2();
                boolean z2 = this.Z3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(rf6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.S(rf6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, t43.h);
                }
            }
            this.Z3 = arrayList.isEmpty();
        } else if (this.W0 == 10) {
            I3(arrayList.isEmpty());
        }
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && gu7.z0(parentActivity)) {
                if (z) {
                    showDialog(new gu7(parentActivity, !l6i.a(), new yi3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    bf bfVar = sk.v(parentActivity, new ki3(this, (byte) 1)).a;
                    this.Y1 = bfVar;
                    showDialog(bfVar);
                    return;
                }
                arrayList.add("android.permission.READ_CONTACTS");
                arrayList.add("android.permission.WRITE_CONTACTS");
                arrayList.add("android.permission.GET_ACCOUNTS");
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                }
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                }
                if (parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if ((i <= 28 || n21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                if (this.E0) {
                    this.E0 = false;
                    n5();
                    return;
                }
                return;
            }
            try {
                parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void J4(View view) {
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        sy0 j = qp8.j(getParentActivity(), false, 1, null);
        if (getMessagesStorage().P != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131232230;
        } else {
            i = 0;
        }
        if (oia.m1) {
            i2 = 2131231004;
        } else {
            i2 = 2131231008;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = rf6.M0(2131748288, null);
        } else {
            str = null;
        }
        if (oia.m1) {
            i3 = 2131746777;
        } else {
            i3 = 2131748966;
        }
        CharSequence[] charSequenceArr = {str, rf6.M0(i3, null)};
        n40 n40Var = new n40(this, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = n40Var;
        showDialog(j);
    }

    public final void J5() {
        jia jiaVar = this.L2;
        if (jiaVar != null) {
            int i = this.currentAccount;
            jiaVar.h(i);
            jiaVar.d = zhf.h(l5.a(i).a).e();
            ArrayList arrayList = jiaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            gy3 gy3Var = jiaVar.a[0];
            if (jiaVar.b == 1) {
                ((kpa) gy3Var.e).l(jiaVar.c(gy3Var), false);
            }
        }
    }

    public final void K2(CharSequence charSequence) {
        int i;
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                jia jiaVar = new jia(getParentActivity(), getResourceProvider());
                this.L2 = jiaVar;
                jiaVar.setLayoutClickListener(new qi3(this, (byte) 11));
                this.L2.setOnModeChangeListener(new ri3(this, (byte) 11));
                uj3 uj3Var = this.G1;
                jia jiaVar2 = this.L2;
                if (jiaVar2 == null) {
                    uj3Var.getClass();
                } else {
                    uj3Var.y2 = jiaVar2;
                    uj3Var.addView(jiaVar2, 0, g2i.e(-1, 48, 51));
                    uj3Var.Y3 = false;
                    uj3Var.U();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L2.getLayoutParams();
                layoutParams.rightMargin = -this.G1.getPaddingRight();
                this.L2.setLayoutParams(layoutParams);
            }
            if (G3()) {
                this.L2.i(this.currentAccount, this.I2);
            } else {
                String str = this.J2;
                if (str != null) {
                    jia jiaVar3 = this.L2;
                    jiaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        jiaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        jia jiaVar4 = this.L2;
                        jiaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            jiaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            uj3 uj3Var2 = this.G1;
            if (G3()) {
                i = 2131754447;
            } else {
                i = 2131744985;
            }
            uj3Var2.setOverrideHint(rf6.M0(i, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.t2(false, false);
            }
            J5();
        }
    }

    public final void K3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.K3(int):void");
    }

    public final void K4(android.view.View r27, int r28, defpackage.qb9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.K4(android.view.View, int, qb9):void");
    }

    public final void K5(boolean z) {
        boolean z2;
        if (this.p0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().K;
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z77 z77Var = (z77) obj;
                if (z77Var.I0() != null && z77Var.I0().size >= 157286400) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().L;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            z77 z77Var2 = (z77) obj2;
            if (z77Var2.I0() != null && z77Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().R3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final String L2() {
        String r;
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() < 3) {
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                if (longValue == getUserConfig().e()) {
                    sb.append(rf6.M0(2131745430, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = nth.k(i2, longValue);
                    } else {
                        r = nth.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return rf6.a0(null, null, 2131744962, sb.toString());
        }
        return rf6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, qb9 qb9Var) {
        e1a e1aVar;
        long j;
        e1a e1aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof hm3) && qb9Var.d(i) != 21) {
            if (!this.actionBar.D() && !pm.S1() && !this.q2 && (view instanceof hh3)) {
                hh3 hh3Var = (hh3) view;
                if (!getMessagesController().z2(hh3Var.getDialogId()) && !this.K3.c() && hh3Var.X(f)) {
                    return l5(hh3Var);
                }
            }
            ek3 ek3Var = this.K3;
            if (ek3Var == null || !ek3Var.c()) {
                sk3 sk3Var = this.G0;
                boolean z = true;
                if (sk3Var != null && qb9Var == (e1aVar2 = sk3Var.h0)) {
                    Object I = e1aVar2.I(i);
                    sk3 sk3Var2 = this.G0;
                    if (!sk3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = rf6.M0(2131751977, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        if (I instanceof iqb) {
                            iqb iqbVar = (iqb) I;
                            if (iqbVar.monoforum) {
                                bfVar.X = rf6.a0("ClearSearchSingleChatAlertText", null, 2131751976, xq4.i(this.currentAccount, iqbVar, false));
                            } else {
                                bfVar.X = rf6.a0("ClearSearchSingleChatAlertText", null, 2131751976, iqbVar.title);
                            }
                            E = -iqbVar.id;
                        } else if (I instanceof s8d) {
                            s8d s8dVar = (s8d) I;
                            if (s8dVar.id == getUserConfig().n) {
                                bfVar.X = rf6.a0("ClearSearchSingleChatAlertText", null, 2131751976, rf6.M0(2131745430, null));
                            } else {
                                bfVar.X = rf6.a0("ClearSearchSingleUserAlertText", null, 2131751974, uv2.m(0, s8dVar.first_name, s8dVar.last_name));
                            }
                            E = s8dVar.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            s8d b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            bfVar.X = rf6.a0("ClearSearchSingleUserAlertText", null, 2131751974, uv2.m(0, b2.first_name, b2.last_name));
                            E = nth.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(rf6.M0(2131751978, null), new g02(this, E, (byte) 1));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        showDialog(bfVar);
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, getResourceProvider());
                        }
                        return true;
                    }
                    sk3Var = sk3Var2;
                }
                if (sk3Var != null && qb9Var == (e1aVar = sk3Var.h0)) {
                    if (this.q2) {
                        K4(view, i, qb9Var);
                        return false;
                    }
                    if ((view instanceof f09) && !e1aVar.N(i)) {
                        j = ((f09) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        q5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((ul3) qb9Var).J(i);
                    if (J instanceof qub) {
                        qub qubVar = (qub) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && R5(qubVar.id)) {
                                if (this.W0 == 1 && l3() && this.r2 && getMessagesController().z2(qubVar.id)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -qubVar.id);
                                    bundle.putBoolean("for_select", true);
                                    bundle.putBoolean("forward_to", true);
                                    if (this.W0 != 1) {
                                        z = false;
                                    }
                                    bundle.putBoolean("bot_share_to", z);
                                    bundle.putBoolean("quote", this.S0);
                                    bundle.putBoolean("reply_to", this.R0);
                                    l6f l6fVar = new l6f(bundle);
                                    l6fVar.P0 = this;
                                    presentFragment(l6fVar);
                                    return false;
                                }
                                H2(qubVar.id, view);
                                I5();
                                return true;
                            }
                        } else if (qubVar instanceof gvb) {
                            J4(view);
                            return false;
                        } else if (!this.actionBar.D() || !P3(qubVar)) {
                            q5(qubVar.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void L5(s8d s8dVar, boolean z) {
        cn cnVar;
        wue wueVar;
        bk3 bk3Var = this.I0;
        cn cnVar2 = null;
        if (bk3Var != null && (cnVar = bk3Var.e0) != null && bk3Var.u0 != null) {
            Long i = iif.i(s8dVar);
            if (i != null) {
                cnVar.j(i.longValue(), z);
                cnVar.m(s8dVar.emoji_status instanceof twb, z);
            } else {
                if (s8dVar != null) {
                    gg7.w1(bk3Var.f);
                    if (gg7.J2(s8dVar)) {
                        if (bk3Var.R0 == null) {
                            bk3Var.R0 = bk3Var.getContext().getResources().getDrawable(2131232322).mutate();
                            bk3Var.R0 = new bi3(bk3Var.R0, pm.M(18.0f), pm.M(18.0f), (byte) 0);
                        }
                        Drawable drawable = bk3Var.R0;
                        int i2 = ave.ii;
                        jl3 jl3Var = bk3Var.i0;
                        if (jl3Var != null) {
                            wueVar = jl3Var.getResourceProvider();
                        } else {
                            wueVar = null;
                        }
                        bwe.x(bk3Var, drawable, i2, wueVar, PorterDuff.Mode.MULTIPLY);
                        cnVar.g(bk3Var.R0, z);
                        cnVar.m(false, z);
                    }
                }
                cnVar.g(null, z);
                cnVar.m(false, z);
            }
            cnVar.k(Integer.valueOf(bk3Var.f(ave.ii)));
            bk3Var.d0.invalidate();
        }
        if (this.I3 != null && this.actionBar != null) {
            Long i3 = iif.i(s8dVar);
            this.G3 = null;
            if (i3 != null) {
                boolean z2 = s8dVar.emoji_status instanceof twb;
                this.I3.j(i3.longValue(), z);
                this.I3.m(z2, z);
                if (z2) {
                    this.G3 = Long.valueOf(((twb) s8dVar.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new qi3(this, (byte) 2));
                q5a.r(this.currentAccount);
            } else {
                if (s8dVar != null) {
                    gg7.w1(this.currentAccount);
                    if (gg7.J2(s8dVar)) {
                        if (this.P3 == null) {
                            this.P3 = getParentActivity().getResources().getDrawable(2131232322).mutate();
                            this.P3 = new bi3(this.P3, pm.M(18.0f), pm.M(18.0f), (byte) 1);
                        }
                        Drawable drawable2 = this.P3;
                        int themedColor = getThemedColor(ave.ii);
                        this.H4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.I3.g(this.P3, z);
                        this.I3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new qi3(this, (byte) 3));
                        q5a.r(this.currentAccount);
                    }
                }
                this.I3.g(null, z);
                this.I3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            cn cnVar3 = this.I3;
            int i4 = ave.ii;
            cnVar3.k(Integer.valueOf(getThemedColor(i4)));
            no noVar = this.J3;
            if (noVar != null) {
                noVar.setColor(getThemedColor(i4));
            }
            gk3 gk3Var = this.Q0;
            if (gk3Var != null && (gk3Var.getContentView() instanceof q5a)) {
                kpa titleTextView = this.actionBar.getTitleTextView();
                q5a q5aVar = (q5a) this.Q0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    cn cnVar4 = this.I3;
                    if (rightDrawable == cnVar4) {
                        cnVar2 = cnVar4;
                    }
                }
                q5aVar.x(cnVar2, titleTextView);
            }
        }
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + pm.M(9.0f) + pm.M(7.0f) + pm.M(2.0f));
        }
        int i = (this.d3 > 0L ? 1 : (this.d3 == 0L ? 0 : -1));
        int i2 = this.p4;
        if (i != 0) {
            return pm.M(72.0f) + i2;
        }
        return i2 + this.r4;
    }

    public final boolean M3() {
        if (this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().p2()) {
            return true;
        }
        return false;
    }

    public final void M4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (zhf.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new m03((byte) 12));
        wx5 K = wx5.K(this, view);
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int intValue = ((Integer) obj).intValue();
                if (this.currentAccount == intValue) {
                    z = true;
                } else {
                    z = false;
                }
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(0);
                int i3 = ave.c6;
                Drawable W = ave.W(getThemedColor(i3), 0, 0);
                xve M = bwe.M(i3);
                wue resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                bwe.j(linearLayout, W, null, M, resourceProvider);
                s8d f = zhf.h(intValue).f();
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.p(f);
                wk3 wk3Var = new wk3(this, getParentActivity(), z);
                linearLayout.addView(wk3Var, g2i.t(34, 34, 16, 12, 0, 0, 0));
                wf0 wf0Var = new wf0(getParentActivity());
                if (z) {
                    wf0Var.setScaleX(0.833f);
                    wf0Var.setScaleY(0.833f);
                }
                wf0Var.setRoundRadius(pm.M(16.0f));
                wf0Var.getImageReceiver().d = intValue;
                wf0Var.g(f, nd0Var);
                wk3Var.addView(wf0Var, g2i.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                bwe.X(textView, ave.d5, getResourceProvider());
                textView.setText(iif.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, g2i.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ag(this, intValue, K, (byte) 7));
                K.r(linearLayout, g2i.o(230, 48));
            }
        }
        ShapeDrawable Z = ave.Z(pm.M(24.0f), getThemedColor(ave.X5));
        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
        K.G.set(-pm.M(4.0f), -pm.M(4.0f), -pm.M(4.0f), -pm.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -pm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5() {
        boolean p5 = getMessagesController().p5();
        if (this.U3 != p5) {
            E5();
            if (!this.U3 && p5 && this.t0 != null && (uv2.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = p5;
        }
        ds4 ds4Var = this.x0;
        if (ds4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            ds4Var.setImageResource(2131231204);
            this.x0.setContentDescription(rf6.M0(2131751277, null));
            return;
        }
        ds4Var.setImageResource(2131231113);
        this.x0.setContentDescription(rf6.M0(2131747871, null));
    }

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i < arrayList.size()) {
                iqb O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (O0 != null && !gd2.l(O0)) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public final boolean N3() {
        if (this.b3 == 1) {
            return true;
        }
        return false;
    }

    public final void N4() {
        boolean z = true;
        try {
            ((a79) ((nd0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.k4 == null) {
            hr5 hr5Var = new hr5(0, true, true);
            this.k4 = hr5Var;
            hr5Var.L = true;
            hr5Var.a = this;
            hr5Var.b = new vk3(this);
            getMediaDataController().A();
            getMessagesController().o3();
            getMessagesController().r3(this.classGuid, getUserConfig().f(), true);
        }
        s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(zhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = zhf.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        s12 s12Var = this.k4.c;
        if (s12Var != null) {
            s12Var.M();
        }
        hr5 hr5Var2 = this.k4;
        q9d q9dVar = b2.photo;
        if (q9dVar == null || q9dVar.photo_big == null || (q9dVar instanceof s9d)) {
            z = false;
        }
        hr5Var2.n(z, new li3(this, (byte) 5), new ni3(this, (byte) 0), 0);
    }

    public final void N5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        bk3 bk3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i3;
        bk3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.O && !this.Q) {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-pm.M(81.0f))) - pm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                bk3 bk3Var2 = this.I0;
                bk3Var2.setClipTop((int) (pm.m - bk3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.R) / pm.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (!this.O && this.Q) {
                this.I0.setTranslationY((-pm.M(81.0f)) - pm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            } else {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - pm.M(8.0f));
                this.I0.l(!this.K3.c(), i5);
                if (!this.Q) {
                    f3 = this.L0;
                } else {
                    f2 = 1.0f - i6;
                    this.actionBar.setTranslationY(0.0f);
                }
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        int i7 = (f6 > 1.0f ? 1 : (f6 == 1.0f ? 0 : -1));
        a aVar = this.actionBar;
        if (i7 != 0) {
            aVar.getTitlesContainer().setPivotY(pm.m);
            this.actionBar.getTitlesContainer().setPivotX(pm.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-pm.M(30.0f));
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f7);
            float f8 = (1.0f - this.z3) * f6;
            this.actionBar.getTitlesContainer().setAlpha(f8);
            FrameLayout titlesContainer = this.actionBar.getTitlesContainer();
            int i8 = (f8 > 0.0f ? 1 : (f8 == 0.0f ? 0 : -1));
            if (i8 > 0) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            titlesContainer.setVisibility(i2);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f8);
            FrameLayout additionalSubTitleOverlayContainer = this.actionBar.getAdditionalSubTitleOverlayContainer();
            if (i8 <= 0) {
                i4 = 4;
            }
            additionalSubTitleOverlayContainer.setVisibility(i4);
            return;
        }
        aVar.getTitlesContainer().setScaleY(1.0f);
        this.actionBar.getTitlesContainer().setScaleX(1.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
        float f9 = 1.0f - this.z3;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        FrameLayout titlesContainer2 = this.actionBar.getTitlesContainer();
        int i9 = (f9 > 0.0f ? 1 : (f9 == 0.0f ? 0 : -1));
        if (i9 > 0) {
            i = 0;
        } else {
            i = 4;
        }
        titlesContainer2.setVisibility(i);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        FrameLayout additionalSubTitleOverlayContainer2 = this.actionBar.getAdditionalSubTitleOverlayContainer();
        if (i9 <= 0) {
            i4 = 4;
        }
        additionalSubTitleOverlayContainer2.setVisibility(i4);
    }

    public final void O2() {
        int themedColor;
        uo8 uo8Var;
        qj3 qj3Var;
        e1a e1aVar;
        pve pveVar;
        sk3 sk3Var = this.G0;
        if (sk3Var != null && (e1aVar = sk3Var.h0) != null && (pveVar = e1aVar.o0) != null) {
            int childCount = pveVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = pveVar.getChildAt(i);
                if (childAt instanceof qj5) {
                    qj5 qj5Var = (qj5) childAt;
                    nd0 nd0Var = qj5Var.c;
                    boolean D = nth.D(qj5Var.f);
                    int i2 = qj5Var.h;
                    if (D) {
                        s8d b2 = gg7.w1(i2).b2(Long.valueOf(qj5Var.f));
                        qj5Var.e = b2;
                        nd0Var.p(b2);
                    } else {
                        nd0Var.o(gg7.w1(i2).O0(Long.valueOf(-qj5Var.f)));
                        qj5Var.e = null;
                    }
                    qj5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i3 >= il3VarArr.length) {
                    break;
                }
                il3 il3Var = il3VarArr[i3];
                if (il3Var != null && (qj3Var = il3Var.n) != null) {
                    qj3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(ave.A8), true);
            this.actionBar.N(getThemedColor(ave.y8), false, true);
            this.actionBar.N(getThemedColor(ave.z8), true, true);
            this.actionBar.O(getThemedColor(ave.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(ave.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            cn cnVar = this.I3;
            if (cnVar != null) {
                cnVar.k(Integer.valueOf(themedColor2));
            }
            no noVar = this.J3;
            if (noVar != null) {
                noVar.setColor(themedColor2);
            }
        }
        hm3 hm3Var = this.R1;
        if (hm3Var != null) {
            ave.G1(hm3Var.getBackground(), ave.v0(null, ave.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(ave.p8));
        }
        uj3 uj3Var = this.G1;
        if (uj3Var != null) {
            uj3Var.updateColors();
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null) {
            cn0 cn0Var = yk3Var.J0;
            if (cn0Var != null) {
                cn0Var.updateColors();
            }
            xp0 xp0Var = yk3Var.D0;
            if (xp0Var != null) {
                xp0Var.e();
            }
            yk3Var.invalidate();
        }
        ak4 ak4Var = this.f0;
        if (ak4Var != null) {
            ak4Var.updateColors();
        }
        sk3 sk3Var2 = this.G0;
        if (sk3Var2 != null && (uo8Var = sk3Var2.v0) != null) {
            uo8Var.c();
        }
        trf trfVar = this.e0;
        if (trfVar != null) {
            trfVar.updateColors();
        }
        f0a f0aVar = this.d0;
        if (f0aVar != null) {
            f0aVar.updateColors();
        }
        if (this.O0 != null) {
            int p = en2.p(getThemedColor(ave.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (z) {
                if (((ColorDrawable) wbVar.getForeground()).getColor() != p) {
                    ((ColorDrawable) this.O0.getForeground()).setColor(p);
                }
            } else {
                wbVar.setForeground(new ColorDrawable(p));
            }
        }
        ds4 ds4Var = this.x0;
        if (ds4Var != null) {
            ds4Var.updateColors();
        }
        ds4 ds4Var2 = this.y0;
        if (ds4Var2 != null) {
            ds4Var2.updateColors();
        }
        int i4 = ave.X5;
        this.x4.a(getThemedColor(i4));
        ml3 ml3Var = this.O1;
        if (ml3Var != null) {
            ml3Var.updateColors();
        }
        ll3 ll3Var = this.P1;
        if (ll3Var != null) {
            ll3Var.setColor(ave.v0(null, i4, false));
        }
        sj3 sj3Var = this.M1;
        if (sj3Var != null) {
            sj3Var.updateColors();
        }
        sj3 sj3Var2 = this.K1;
        if (sj3Var2 != null) {
            sj3Var2.updateColors();
        }
        H5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            bk3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(ave.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        xk3 xk3Var = this.b0;
        if (xk3Var != null) {
            xk3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(j));
        if (!iif.w(b2)) {
            return false;
        }
        ArrayList m = gg7.w1(this.currentAccount).m4.m(-b2.id);
        if ((m != null && !m.isEmpty()) || !gg7.w1(this.currentAccount).m4.f(-b2.id)) {
            return false;
        }
        return true;
    }

    public final void O4() {
        if (!this.U3) {
            wj5 wj5Var = this.u0;
            if (wj5Var != null) {
                if (wj5Var.c0) {
                    return;
                }
                pm.F2(wj5Var);
            }
            SpannableStringBuilder S2 = pm.S2(rf6.N0("StoriesPremiumHint2").replace('\n', ' '), ave.pj, 0, new xi3(this, (byte) 16), null);
            wj5 wj5Var2 = new wj5(getParentActivity(), 2);
            wj5Var2.s(8.0f);
            wj5Var2.d = 8000L;
            wj5Var2.j(true);
            wj5Var2.r(true);
            wj5Var2.h = pm.q.x - pm.M(148.0f);
            wj5Var2.v(S2);
            wj5Var2.p(1.0f, -40.0f);
            wj5Var2.i(getThemedColor(ave.oj));
            this.u0 = wj5Var2;
            wj5Var2.setTranslationY((-this.p4) - this.r4);
            ((ViewGroup) this.fragmentView).addView(this.u0, g2i.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.u0.y();
            return;
        }
        wj5 wj5Var3 = this.t0;
        if (wj5Var3 != null) {
            wj5Var3.f(true);
        }
        ez n = gg7.w1(this.currentAccount).S1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new z76(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        neb D = neb.D(getParentActivity(), this.currentAccount);
        D.y = new pk3(this);
        D.R(null);
    }

    public final void O5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        t8b C3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.I0 != null && this.M == null) {
            ek3 ek3Var = this.K3;
            if ((ek3Var == null || !ek3Var.c()) && !this.v3 && (aVar = this.actionBar) != null && !aVar.D() && !this.q2) {
                neb nebVar = neb.K2;
                int i2 = 0;
                if ((nebVar != null && nebVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
                    z = false;
                }
                if (!N3() && C3().H()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.d3 != 0) {
                    z3 = false;
                } else if (N3()) {
                    z3 = !C3().h.isEmpty();
                } else {
                    if (!z2 && (((arrayList = (C3 = C3()).g) != null && arrayList.size() > 0) || C3.I())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z2 = C3().H();
                }
                this.P = z2;
                boolean z6 = this.K0;
                if (!z2 && !z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.K0 = z4;
                if (z3 || z4) {
                    bk3 bk3Var = this.I0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    bk3Var.p(z, z5);
                }
                boolean z7 = this.K0;
                int i3 = 8;
                float f3 = 0.0f;
                if (z7 != z6) {
                    if (z) {
                        ValueAnimator valueAnimator = this.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (this.K0 && !isInPreviewMode()) {
                            this.I0.setVisibility(0);
                        }
                        float f4 = this.L0;
                        if (this.K0) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
                        this.N = ofFloat;
                        ofFloat.addUpdateListener(new vf0(this, (byte) 3));
                        this.N.addListener(new qf2(this, (byte) 12));
                        this.N.setDuration(200L);
                        this.N.setInterpolator(t43.f);
                        this.N.start();
                    } else {
                        bk3 bk3Var2 = this.I0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        bk3Var2.setVisibility(i);
                        if (this.K0) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        this.L0 = f;
                        View view = this.fragmentView;
                        if (view != null) {
                            view.invalidate();
                        }
                    }
                }
                if (z3 != this.Q) {
                    this.Q = z3;
                    if (z3) {
                        this.I0.l(false, 1.0f);
                    }
                    if (z && !isInPreviewMode()) {
                        this.I0.setVisibility(0);
                        float f5 = -this.R;
                        if (!z3) {
                            f3 = x3();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.M = ofFloat2;
                        ofFloat2.addUpdateListener(new qk3(this, f5, z3, f3));
                        this.M.addListener(new kk3(this, z3, (byte) 2));
                        this.M.setDuration(200L);
                        this.M.setInterpolator(t43.f);
                        this.M.start();
                        return;
                    }
                    this.O = z3;
                    bk3 bk3Var3 = this.I0;
                    if ((z3 || this.P) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    bk3Var3.setVisibility(i3);
                    if (!z3) {
                        f5(0.0f);
                    } else {
                        this.D3 = -pm.M(81.0f);
                        f5(-x3());
                    }
                    while (true) {
                        il3[] il3VarArr = this.i0;
                        if (i2 >= il3VarArr.length) {
                            break;
                        }
                        il3 il3Var = il3VarArr[i2];
                        if (il3Var != null) {
                            il3Var.a.requestLayout();
                        }
                        i2++;
                    }
                    View view2 = this.fragmentView;
                    if (view2 != null) {
                        view2.requestLayout();
                        this.fragmentView.invalidate();
                    }
                }
            }
        }
    }

    public final void P2() {
        pm.i3(new li3(this, (byte) 7), 300L);
    }

    public final boolean P3(qub qubVar) {
        char c;
        if (qubVar != null) {
            int i = this.i0[0].s;
            mf7 mf7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                mf7[] mf7VarArr = getMessagesController().Q;
                if (this.i0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                mf7Var = mf7VarArr[c];
            }
            if (mf7Var != null) {
                if (mf7Var.j.indexOfKey(qubVar.id) >= 0) {
                    return true;
                }
            } else {
                return qubVar.pinned;
            }
        }
        return false;
    }

    public final boolean P4(il3 il3Var, qub qubVar) {
        TLRPC.EncryptedChat c1;
        if (il3Var != null && qubVar != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(qubVar.id))) {
                if (S3(il3Var)) {
                    return true;
                }
                mf7 z3 = z3(il3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = gg7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = qubVar.id;
                        if (nth.B(j) && (c1 = gg7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        if (!z3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void P5(int i, boolean z) {
        boolean z2;
        if (this.D0 != null && this.W0 == 0 && !this.q2) {
            this.X3 = i;
            mf7 E3 = E3();
            this.X3 = -1;
            boolean z3 = false;
            if (E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            yk3 yk3Var = this.D0;
            if (z && yk3Var.getVisibility() == 0) {
                z3 = true;
            }
            yk3Var.m(z2, z3);
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            xk3 xk3Var = this.b0;
            zn0 zn0Var = this.b;
            xk3Var.setBlurredBackgroundVisibility(zn0Var.e);
            float a = qwh.a(zn0Var.e);
            wf0 wf0Var = this.g3;
            if (wf0Var != null) {
                wf0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                wf0 wf0Var2 = this.g3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                wf0Var2.setVisibility(i3);
            }
            if (this.z0 != null) {
                float V1 = pm.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                k61 k61Var = this.z0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                k61Var.setVisibility(i2);
                this.A0.setAlpha(a);
                kz1 kz1Var = this.A0;
                if (i5 > 0) {
                    i4 = 0;
                }
                kz1Var.setVisibility(i4);
            }
        } else if (i == 2) {
            f3();
            h3();
        } else if (i == 3) {
            d3();
        } else if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        } else if (i == 5) {
            c3();
        } else if (i == 6) {
            f3();
            h3();
        } else if (i == 7) {
            Y2();
        } else if (i == 8) {
            X2();
            i3();
        } else if (i == 9) {
            i3();
        }
    }

    public final boolean Q2(il3 il3Var) {
        if (!this.K3.c()) {
            int i = (int) (-this.R);
            int x3 = x3();
            int y3 = y3();
            if (i != 0 && i != x3 && i != y3 && il3Var.a.canScrollVertically(-1)) {
                if (y3 < i && i < x3) {
                    int M = pm.M(48.0f);
                    int i2 = i - y3;
                    int i3 = M / 2;
                    yq yqVar = il3Var.b;
                    if (i2 < i3) {
                        yqVar.B(-i2);
                        return true;
                    }
                    yqVar.B(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.z3 != 1.0f) {
                    f = Utilities.i((-this.R) / pm.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.I0.F0 ? 1 : (f == this.I0.F0 ? 0 : -1));
                yq yqVar2 = il3Var.b;
                if (i4 < 0) {
                    yqVar2.B(-i);
                    return true;
                }
                yqVar2.B(y3 - i);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Q3(int i) {
        char c;
        if (i == 0) {
            return M3();
        }
        if ((i == 7 || i == 8) && this.W0 == 0) {
            gg7 messagesController = getMessagesController();
            mf7[] mf7VarArr = getMessagesController().Q;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.y2(mf7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(il3 il3Var) {
        if (il3Var == null) {
            return false;
        }
        if (S3(il3Var)) {
            return true;
        }
        mf7 z3 = z3(il3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = gg7.A5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void Q5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.Q5(int, boolean):void");
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 != 15 && i2 != 16 && this.m2 == null && this.x2) {
            if (nth.y(j)) {
                long j2 = -j;
                iqb O0 = getMessagesController().O0(Long.valueOf(j2));
                if (gd2.T(O0) && !O0.megagroup) {
                    if (!this.v2) {
                        iqb O02 = gg7.w1(this.currentAccount).O0(Long.valueOf(j2));
                        if ((gd2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131745119, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    int i3 = this.Y0;
                    if (i3 == 3) {
                        bfVar.X = rf6.M0(2131743502, null);
                    } else if (i3 == 2) {
                        bfVar.X = rf6.M0(2131746118, null);
                    } else {
                        bfVar.X = rf6.M0(2131752376, null);
                    }
                    alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                    showDialog(bfVar);
                    return false;
                }
                return true;
            } else if (nth.B(j)) {
                if (this.Y0 != 0 || this.Z0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = rf6.M0(2131745119, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    int i4 = this.Y0;
                    if (i4 == 3) {
                        bfVar2.X = rf6.M0(2131743501, null);
                    } else if (i4 != 0) {
                        bfVar2.X = rf6.M0(2131746707, null);
                    } else {
                        bfVar2.X = rf6.M0(2131748746, null);
                    }
                    alertDialog$Builder2.g(rf6.M0(2131747363, null), null);
                    showDialog(bfVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean R3() {
        if (this.H2 == null && this.s2 == null) {
            return true;
        }
        return false;
    }

    public final void R4(int i, long j, iqb iqbVar, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (iqbVar != null) {
            if (gd2.r0(iqbVar)) {
                getMessagesController().V(0, j, z2);
            } else {
                getMessagesController().f0(-j, getMessagesController().b2(Long.valueOf(getUserConfig().e())), null, z2, false);
            }
        } else {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        }
        if (pm.S1()) {
            getNotificationCenter().k(ws7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final boolean R5(long j) {
        iqb O0;
        uj3 uj3Var;
        if ((this.X0 <= 1 && ((uj3Var = this.G1) == null || uj3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !nth.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || gd2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        sk.r0(this, rf6.M0(2131744802, null), rf6.M0(2131744794, null), null);
        return false;
    }

    public final void S2(boolean z) {
        to2 to2Var;
        lqb lqbVar;
        boolean z2;
        ml3 ml3Var = this.O1;
        if (ml3Var != null && (to2Var = this.V1) != null && (lqbVar = this.f3) != null) {
            if (this.d3 != 0 && lqbVar.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            ml3Var.j(to2Var, z2, z);
            this.V1.setTitle(rf6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean S3(il3 il3Var) {
        if (il3Var != null && Q3(il3Var.s)) {
            return true;
        }
        return false;
    }

    public final void S4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void T2(defpackage.il3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.T2(il3):void");
    }

    public final void T3() {
        j31 j31Var = new j31(getParentActivity(), this.resourceProvider);
        j31Var.h(2131624009, new String[0]);
        j31Var.b.setText(rf6.M0(2131742120, null));
        c41.g(this, j31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, mf7 mf7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean P3;
        int i4 = 0;
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.i0[0].c.K0();
        if (mf7Var != null) {
            int i5 = mf7Var.j.get(j, Integer.MIN_VALUE);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 <= i2 && z2) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                for (int i7 = 0; i7 < this.W1.size(); i7++) {
                    if (((qub) this.W1.get(i7)).id == j) {
                        i3 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        } else {
            z3 = true;
        }
        i3 = -1;
        if (mf7Var != null) {
            LongSparseIntArray longSparseIntArray = mf7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().K3(mf7Var);
            }
            P3 = true;
        } else {
            P3 = getMessagesController().P3(j, z, null, -1L);
        }
        if (P3) {
            if (z3) {
                if (this.W0 != 10) {
                    I3(false);
                }
                Z4(true, false);
            } else {
                ArrayList v3 = v3(this.currentAccount, this.i0[0].s, this.b3, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= v3.size()) {
                        break;
                    } else if (((qub) v3.get(i8)).id == j) {
                        i6 = i8;
                        break;
                    } else {
                        i8++;
                    }
                }
            }
        }
        if (!z3) {
            if (i3 >= 0) {
                ArrayList arrayList = this.W1;
                if (arrayList != null && i6 >= 0 && i3 != i6) {
                    arrayList.add(i6, (qub) arrayList.remove(i3));
                    this.i0[0].y.D();
                    this.i0[0].b(true);
                    il3 il3Var = this.i0[0];
                    mj3 mj3Var = il3Var.c;
                    if (il3Var.s == 0 && F3() && this.i0[0].w == 2) {
                        i4 = 1;
                    }
                    mj3Var.g1(i4, (int) this.R);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    pm.i3(new li3(this, (byte) 26), 200L);
                    return;
                }
            }
            c5(false, true);
        }
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        Object obj;
        aff G = this.G0.u0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof s8d) {
            int i2 = this.currentAccount;
            long j = ((s8d) obj).id;
            e m0 = zs0.m0(i2, j);
            if (m0 == null) {
                m0 = ProfileActivity.m3(j);
            }
            presentFragment(m0);
        } else if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            Bundle bundle = new Bundle();
            int i3 = (z77.E0(z77Var.k) > 0L ? 1 : (z77.E0(z77Var.k) == 0L ? 0 : -1));
            fac facVar = z77Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", z77.E0(facVar));
            } else {
                bundle.putLong("chat_id", -z77.E0(facVar));
            }
            bundle.putInt("message_id", z77Var.j1());
            wu1 wu1Var = new wu1(bundle);
            J3(wu1Var, z77Var);
            presentFragment(wu1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(ave.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.O0.setBackground(new BitmapDrawable(createBitmap));
        this.O0.setAlpha(0.0f);
        this.O0.setVisibility(0);
        e3();
    }

    public final void V2() {
        if (this.i0 != null) {
            int M2 = M2();
            int i = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i < il3VarArr.length) {
                    il3 il3Var = il3VarArr[i];
                    if (il3Var != null) {
                        fl3 fl3Var = il3Var.a;
                        fl3Var.setPadding(0, fl3Var.j3, 0, M2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void V3(int i) {
        Object obj;
        s8d s8dVar;
        z0a z0aVar = this.G0.u0;
        if (i >= z0aVar.d0 && i < z0aVar.e0) {
            aff G = z0aVar.G(i);
            if (G != null) {
                obj = G.H;
            } else {
                obj = null;
            }
        } else {
            obj = Boolean.FALSE;
        }
        if (obj instanceof s8d) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = rf6.M0(2131754133, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.a0(null, null, 2131754132, "\"" + iif.r(s8dVar) + "\"");
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.j(rf6.M0(2131745852, null), new y72(this, (s8d) obj, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        il3[] il3VarArr = this.i0;
        if (il3VarArr != null && !this.X1) {
            for (il3 il3Var : il3VarArr) {
                if (il3Var.getVisibility() == 0) {
                    if (z) {
                        kj3 kj3Var = il3Var.y;
                        kj3Var.D();
                        kj3Var.A = true;
                    }
                    il3Var.b(z);
                    T2(il3Var);
                }
            }
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null && yk3Var.getVisibility() == 0) {
            this.D0.d();
        }
    }

    public final void W2() {
        ma2 ma2Var = this.D1;
        if (ma2Var != null) {
            ma2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + pm.M(9.0f) + pm.M(7.0f));
        }
    }

    public final void W3(il3 il3Var, View view, int i) {
        int i2;
        thd thdVar;
        if (view instanceof qa5) {
            return;
        }
        boolean z = view instanceof hh3;
        if (z) {
            hh3 hh3Var = (hh3) view;
            if (hh3Var.r2) {
                r5(hh3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, il3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof rre)) {
            il3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = os2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            qg5 qg5Var = new qg5(m);
            qg5Var.a0 = new nj3(this);
            presentFragment(qg5Var);
            return;
        }
        if ((view instanceof hm3) && ((i2 = il3Var.s) == 7 || i2 == 8)) {
            sl3 sl3Var = (sl3) il3Var.d.Q.get(0);
            if (sl3Var != null && sl3Var.a == 17) {
                thdVar = sl3Var.i;
            } else {
                thdVar = null;
            }
            if (thdVar != null) {
                mf7 mf7Var = getMessagesController().Q[il3Var.s - 7];
                if (mf7Var != null) {
                    int i5 = mf7Var.a;
                    ?? sz0Var = new sz0(this, false);
                    sz0Var.S1 = -1;
                    sz0Var.W1 = "";
                    sz0Var.X1 = new ArrayList();
                    sz0Var.Z1 = "";
                    sz0Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    sz0Var.c2 = arrayList;
                    sz0Var.t2 = -1;
                    sz0Var.w2 = -5;
                    sz0Var.S1 = i5;
                    sz0Var.U1 = thdVar;
                    arrayList.clear();
                    sz0Var.a2 = thdVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((mf7) arrayList2.get(i4)).a == i5) {
                                sz0Var.W1 = ((mf7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    sz0Var.W0();
                    showDialog(sz0Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((hh3) view).c2;
            pm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, il3Var.d);
    }

    public final void W4(il3 il3Var) {
        int i;
        zm4 zm4Var;
        if (il3Var.getVisibility() != 0) {
            return;
        }
        int i2 = il3Var.d.w;
        if (il3Var.s == 0 && F3() && il3Var.a.getChildCount() == 0 && il3Var.w == 2) {
            ((l86) il3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        il3Var.d.getClass();
        il3Var.d.Q();
        int b = il3Var.d.b();
        if (b == 1 && i2 == 1 && il3Var.d.d(0) == 5) {
            il3Var.b(true);
        } else {
            il3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                il3Var.H.b(i2);
            }
        }
        try {
            fl3 fl3Var = il3Var.a;
            if (this.b3 == 0 && this.d3 == 0) {
                zm4Var = il3Var.x;
            } else {
                zm4Var = null;
            }
            fl3Var.setEmptyView(zm4Var);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        T2(il3Var);
    }

    public final void X2() {
        int i;
        il3 il3Var;
        boolean z = true;
        float w3 = w3(true);
        yk3 yk3Var = this.D0;
        if (yk3Var != null) {
            if (yk3Var.getAlpha() == w3) {
                z = false;
            }
            float V1 = pm.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            yk3 yk3Var2 = this.D0;
            if (w3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            yk3Var2.setVisibility(i);
            if (z && (il3Var = this.i0[0]) != null) {
                il3Var.a.requestLayout();
            }
        }
        y5();
    }

    public final void X3() {
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).w()) {
            finishPreviewFragment();
        } else if (this.W0 == 10) {
            if (this.H2 != null) {
                ArrayList arrayList = this.N2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(vi7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.H2.t(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
                }
            }
        } else if (gg7.w1(this.currentAccount).B2()) {
            rzg.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(os2.m("destroyAfterSelect", true)));
        }
    }

    public final void X4() {
        boolean z;
        float f = 0.0f;
        if (this.R != 0.0f && !(z = this.O)) {
            if (z) {
                f = -y3();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.L3, f));
            animatorSet.setInterpolator(t43.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Y2() {
        int i;
        int i2;
        float f = this.n.e;
        float V1 = pm.V1(0.2f, 1.0f, f);
        wj3 wj3Var = this.H1;
        int i3 = 8;
        if (wj3Var != null) {
            wj3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            wj3 wj3Var2 = this.H1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            wj3Var2.setVisibility(i2);
        }
        ma2 ma2Var = this.D1;
        if (ma2Var != null) {
            ma2Var.setAlpha(f);
            ma2 ma2Var2 = this.D1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            ma2Var2.setVisibility(i);
            this.D1.getFadeView().setAlpha(f);
            View fadeView = this.D1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Y3() {
        gg7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Y4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.Y4(int):void");
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        ds4.d(this.actionBar.getBackButton(), Math.max(this.z3, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e)));
    }

    public final void Z3(bf[] bfVarArr) {
        qoh.e(bfVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        int i;
        int i2;
        ek3 ek3Var = this.K3;
        if (ek3Var != null && ek3Var.c()) {
            return;
        }
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.O && !z2 && !this.I0.g()) {
            i2 = -pm.M(81.0f);
        } else {
            i2 = 0;
        }
        il3[] il3VarArr = this.i0;
        if (z) {
            vz6 vz6Var = il3VarArr[0].r;
            vz6Var.b = 1;
            vz6Var.d(i, i2, false, false);
            X4();
            return;
        }
        il3VarArr[0].c.g1(i, i2);
        X4();
    }

    public final void a3() {
        float f;
        if (this.m0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ds4.d(this.k0, loa.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(bf bfVar, TLObject tLObject, s8d s8dVar, iqb iqbVar, long j, jxb jxbVar, o7e o7eVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((yld) tLObject).confirm_text;
            uu uuVar = new uu(this, j, (byte) 13);
            Pattern pattern = sk.a;
            if (getParentActivity() != null) {
                if (iqbVar != null || s8dVar != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = zhf.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    bwe.X(textView, ave.d5, null);
                    textView.setTextSize(1, 16.0f);
                    if (rf6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    nd0 nd0Var = new nd0((wue) null);
                    nd0Var.s(pm.M(12.0f));
                    wf0 wf0Var = new wf0(parentActivity);
                    wf0Var.setRoundRadius(pm.M(20.0f));
                    if (rf6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(wf0Var, g2i.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    of4.x(textView2, ave.y8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (rf6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(rf6.M0(2131748887, null));
                    boolean z = rf6.a0;
                    if (z) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i8 = i4 | 48;
                    if (z) {
                        i5 = 21;
                    } else {
                        i5 = 76;
                    }
                    float f = i5;
                    if (z) {
                        i6 = 76;
                    } else {
                        i6 = 21;
                    }
                    frameLayout.addView(textView2, g2i.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (rf6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, g2i.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (s8dVar != null) {
                        if (iif.B(s8dVar)) {
                            nd0Var.p = 0.8f;
                            nd0Var.f(12);
                            wf0Var.n(null, null, nd0Var, s8dVar);
                        } else if (s8dVar.id == e2) {
                            nd0Var.p = 0.8f;
                            nd0Var.f(1);
                            wf0Var.n(null, null, nd0Var, s8dVar);
                        } else {
                            nd0Var.p = 1.0f;
                            nd0Var.p(s8dVar);
                            wf0Var.g(s8dVar, nd0Var);
                        }
                    } else {
                        nd0Var.o(iqbVar);
                        wf0Var.g(iqbVar, nd0Var);
                    }
                    textView.setText(pm.X2(str));
                    alertDialog$Builder.j(rf6.M0(2131748907, null), new l0(uuVar, (byte) 14));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        sk.c0(this.currentAccount, jxbVar, this, o7eVar, new Object[0]);
        getNotificationCenter().k(ws7.x1, Long.valueOf(j), o7eVar, jxbVar);
    }

    public final void a5(String str, boolean z) {
        u5(true, false, true, false);
        q0a q0aVar = this.c0;
        if (q0aVar != null) {
            q0aVar.b(true);
        }
        xk3 xk3Var = this.b0;
        if (xk3Var != null) {
            xk3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.Rk));
        hashSet.add(Integer.valueOf(ave.Qk));
        hashSet.add(Integer.valueOf(ave.Vk));
        hashSet.add(Integer.valueOf(ave.Uk));
        hashSet.add(Integer.valueOf(ave.Tk));
        hashSet.add(Integer.valueOf(ave.Sk));
        hashSet.add(Integer.valueOf(ave.Li));
        hashSet.add(Integer.valueOf(ave.a8));
        hashSet.add(Integer.valueOf(ave.He));
        hashSet.add(Integer.valueOf(ave.Bj));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.Ge));
        hashSet.add(Integer.valueOf(ave.Fe));
        hashSet.add(Integer.valueOf(ave.Ee));
        hashSet.add(Integer.valueOf(ave.De));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.N8));
        hashSet.add(Integer.valueOf(ave.Z8));
        hashSet.add(Integer.valueOf(ave.Q8));
        hashSet.add(Integer.valueOf(ave.P8));
        hashSet.add(Integer.valueOf(ave.O8));
        hashSet.add(Integer.valueOf(ave.M9));
        hashSet.add(Integer.valueOf(ave.L9));
        hashSet.add(Integer.valueOf(ave.a9));
        hashSet.add(Integer.valueOf(ave.g9));
        hashSet.add(Integer.valueOf(ave.Rl));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.Y8));
        hashSet.add(Integer.valueOf(ave.X8));
        hashSet.add(Integer.valueOf(ave.W8));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.G7));
        hashSet.add(Integer.valueOf(ave.H7));
        hashSet.add(Integer.valueOf(ave.b9));
        hashSet.add(Integer.valueOf(ave.h9));
        hashSet.add(Integer.valueOf(ave.f9));
        hashSet.add(Integer.valueOf(ave.S8));
        hashSet.add(Integer.valueOf(ave.i9));
        hashSet.add(Integer.valueOf(ave.d9));
        hashSet.add(Integer.valueOf(ave.e9));
        hashSet.add(Integer.valueOf(ave.F7));
        hashSet.add(Integer.valueOf(ave.V7));
        hashSet.add(Integer.valueOf(ave.U7));
        hashSet.add(Integer.valueOf(ave.T7));
        hashSet.add(Integer.valueOf(ave.S7));
        hashSet.add(Integer.valueOf(ave.R7));
        hashSet.add(Integer.valueOf(ave.Q7));
        hashSet.add(Integer.valueOf(ave.P7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.E7));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.j6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.e7));
        hashSet.add(Integer.valueOf(ave.ik));
        hashSet.add(Integer.valueOf(ave.T5));
        hashSet.add(Integer.valueOf(ave.v9));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.u9));
        hashSet.add(Integer.valueOf(ave.s9));
        hashSet.add(Integer.valueOf(ave.r9));
        hashSet.add(Integer.valueOf(ave.q9));
        hashSet.add(Integer.valueOf(ave.p9));
        hashSet.add(Integer.valueOf(ave.o9));
        hashSet.add(Integer.valueOf(ave.n9));
        hashSet.add(Integer.valueOf(ave.m9));
        hashSet.add(Integer.valueOf(ave.l9));
        hashSet.add(Integer.valueOf(ave.k9));
        hashSet.add(Integer.valueOf(ave.j9));
        hashSet.add(Integer.valueOf(ave.c9));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.V8));
        hashSet.add(Integer.valueOf(ave.U8));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.O9));
        hashSet.add(Integer.valueOf(ave.N9));
        hashSet.add(Integer.valueOf(ave.qi));
        hashSet.add(Integer.valueOf(ave.C5));
        hashSet.add(Integer.valueOf(ave.y8));
        hashSet.add(Integer.valueOf(ave.A8));
    }

    public final void b3() {
        float f;
        if (oia.q.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ds4.d(this.j0, loa.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void b4(float f, ValueAnimator valueAnimator) {
        this.i0[0].setTranslationY((1.0f - this.z3) * f);
        this.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        h3();
        Z2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void b5(float f) {
        il3[] il3VarArr;
        this.g0 = f;
        for (il3 il3Var : this.i0) {
            fl3 fl3Var = il3Var.a;
            for (int i = 0; i < fl3Var.getChildCount(); i++) {
                View childAt = fl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= il3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    @Override
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        ek3 ek3Var;
        wb wbVar;
        yk3 yk3Var;
        boolean z2;
        boolean z3;
        if (!this.v3 && (((ek3Var = this.K3) == null || !ek3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((yk3Var = this.D0) == null || !yk3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                yk3 yk3Var2 = this.D0;
                if (yk3Var2 != null && yk3Var2.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                yk3 yk3Var3 = this.D0;
                if (yk3Var3 != null && yk3Var3.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                oia.m(this.currentAccount);
                if (z) {
                    if (!z3 || z2) {
                    }
                } else {
                    return z2;
                }
            }
            return true;
        }
        return false;
    }

    public final void c3() {
        float f;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ds4.d(this.n0, loa.C(f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            bk3Var.invalidate();
        }
    }

    public final void c4() {
        if (this.i0 == null) {
            return;
        }
        if (!this.X1 && !this.isPaused) {
            this.V3 = false;
            getMessagesController().m5(null);
            V4(false);
            return;
        }
        this.V3 = true;
    }

    public final void c5(boolean z, boolean z2) {
        if (this.i0 != null && this.X1 != z) {
            if (z) {
                this.W1 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
            } else {
                this.W1 = null;
            }
            this.X1 = z;
            il3 il3Var = this.i0[0];
            il3Var.d.K = z;
            if (!z && z2) {
                boolean g0 = il3Var.a.g0();
                il3[] il3VarArr = this.i0;
                if (g0) {
                    il3VarArr[0].a.post(new li3(this, (byte) 0));
                } else {
                    il3VarArr[0].d.f();
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        yk3 yk3Var;
        if (!this.K3.c()) {
            if (this.W0 == 3 && (yk3Var = this.D0) != null && yk3Var.getVisibility() == 0 && this.D0.O > 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean closeLastFragment() {
        if (this.K3.c()) {
            this.K3.a();
            sk3 sk3Var = this.G0;
            if (sk3Var != null) {
                sk3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        t30 t30Var = new t30(this, context, this.resourceProvider, (byte) 1);
        t30Var.setAllowOverlayTitle(true);
        t30Var.K0 = true;
        if (t30Var.J0 == null) {
            c6 c6Var = new c6(t30Var.getContext(), (byte) 0);
            t30Var.J0 = c6Var;
            t30Var.addView(c6Var);
        }
        bwe.l(t30Var, 3, ave.n8, getResourceProvider());
        bwe.a(t30Var, ave.t8, getResourceProvider(), true);
        bwe.l(t30Var, 1, ave.p8, getResourceProvider());
        bwe.b(t30Var, ave.s8, getResourceProvider(), true);
        if (t30Var.D1 == null) {
            d6 d6Var = new d6(t30Var, t30Var.getContext(), t30Var.N0, t30Var.S0);
            t30Var.D1 = d6Var;
            d6Var.setClipChildren(false);
            t30Var.addView(t30Var.D1);
        }
        t30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(pm.M(4.0f));
        t30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-pm.M(3.0f));
        if (!this.inPreviewMode && (!pm.S1() || this.b3 == 0 || N3())) {
            return t30Var;
        }
        t30Var.setOccupyStatusBar(false);
        return t30Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.createView(android.content.Context):android.view.View");
    }

    public final void d3() {
        ds4.d(this.p0, loa.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, wx5 wx5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            wx5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            dl3 dl3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence2 = this.K2;
            uj3 uj3Var = this.G1;
            if (uj3Var != null) {
                charSequence = uj3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.P0(i);
            jl3 jl3Var = new jl3(this.arguments);
            jl3Var.H2 = dl3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    jl3Var.I2 = null;
                } else {
                    jl3Var.I2 = arrayList;
                    jl3Var.J2 = null;
                    jl3Var.R2 = false;
                    if (jl3Var.G1 != null) {
                        jl3Var.K2(charSequence);
                    } else {
                        jl3Var.e4 = charSequence;
                    }
                }
            } else if (str != null) {
                jl3Var.h5(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    jl3Var.K2 = null;
                } else {
                    jl3Var.K2 = charSequence2;
                    jl3Var.J2 = null;
                    jl3Var.I2 = null;
                    if (jl3Var.G1 != null) {
                        jl3Var.K2(charSequence);
                    } else {
                        jl3Var.e4 = charSequence;
                    }
                }
            }
            launchActivity.v0(jl3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        il3 il3Var;
        if (oia.o() > 1 && a3i.e(32768)) {
            il3[] il3VarArr = this.i0;
            if (z) {
                if (il3VarArr != null && (il3Var = il3VarArr[0]) != null) {
                    il3Var.setLayerType(2, null);
                    this.i0[0].setClipChildren(false);
                    this.i0[0].setClipToPadding(false);
                    this.i0[0].a.setClipChildren(false);
                }
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setLayerType(2, null);
                }
                View view = this.fragmentView;
                if (view != null) {
                    ((ViewGroup) view).setClipChildren(false);
                    this.fragmentView.requestLayout();
                    return;
                }
                return;
            }
            if (il3VarArr != null) {
                int i = 0;
                while (true) {
                    il3[] il3VarArr2 = this.i0;
                    if (i >= il3VarArr2.length) {
                        break;
                    }
                    il3 il3Var2 = il3VarArr2[i];
                    if (il3Var2 != null) {
                        il3Var2.setLayerType(0, null);
                        il3Var2.setClipChildren(true);
                        il3Var2.setClipToPadding(true);
                        il3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            bk3 bk3Var = this.I0;
            if (bk3Var != null) {
                bk3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r25, int r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof cy0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        boolean z;
        wb wbVar;
        if (!this.o2 && ((wbVar = this.O0) == null || wbVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        lh3 lh3Var = this.N3;
        if (lh3Var != null) {
            ((hn6) lh3Var.b).I.a(z, true);
        }
    }

    public final void e4() {
        gg7.w1(this.currentAccount).k0(null);
    }

    public final void e5(boolean z) {
        fl3 fl3Var;
        l86 l86Var;
        il3[] il3VarArr = this.i0;
        if (il3VarArr != null) {
            for (il3 il3Var : il3VarArr) {
                if (il3Var != null && (fl3Var = il3Var.a) != null && (l86Var = (l86) fl3Var.getLayoutManager()) != null) {
                    l86Var.u = z;
                }
            }
        }
    }

    public final void f3() {
        Z2();
        ds4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final void f4() {
        if (this.k4.g()) {
            gg7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
            A5();
        }
    }

    public final void f5(float f) {
        il3[] il3VarArr = this.i0;
        int i = 0;
        if (il3VarArr != null) {
            int paddingTop = il3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                il3[] il3VarArr2 = this.i0;
                if (i2 >= il3VarArr2.length) {
                    break;
                }
                il3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.R) {
            this.R = f;
            c41 c41Var = this.t3;
            if (c41Var != null) {
                c41Var.l();
            }
            if (this.J3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                no noVar = this.J3;
                float f2 = (int) f;
                float f3 = noVar.f;
                noVar.h = f2;
                noVar.setTranslationY(f3 + f2);
                this.J3.setAlpha(o3i.a(currentActionBarHeight, 0.0f, 1.0f));
                no noVar2 = this.J3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                noVar2.setVisibility(i);
            }
            h3();
            this.fragmentView.invalidate();
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        wx5 wx5Var = this.P0;
        if (wx5Var != null) {
            wx5Var.v();
        }
    }

    public final void g3() {
        int i;
        if (A3() > 0.5f) {
            i = 2131745235;
        } else {
            i = 2131745342;
        }
        String M0 = rf6.M0(i, null);
        this.b0.r.setContentDescription(M0);
        this.b0.r.setHint(M0);
    }

    public final void g4(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        HashSet hashSet2;
        if (i == 102) {
            getMessagesController().o0 = true;
            if (z) {
                hashSet2 = hashSet;
            } else {
                hashSet2 = null;
            }
            S4(arrayList, i, false, false, hashSet2);
            gg7 messagesController = getMessagesController();
            messagesController.o0 = false;
            messagesController.getNotificationCenter().k(ws7.r, Boolean.TRUE);
            getMessagesController().H(this.b3);
            int i2 = this.b3;
            if (i2 != 0 && v3(this.currentAccount, this.i0[0].s, i2, false).size() == 0) {
                this.i0[0].a.setEmptyView(null);
                this.i0[0].x.setVisibility(4);
                finishFragment();
                return;
            }
            return;
        }
        S4(arrayList, i, false, false, null);
    }

    public final void g5(float f) {
        this.C1 = f;
        H5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (oia.o() != 0) {
            a3i.e(32768);
        }
        y5();
    }

    @Override
    public final ao5 getBackButtonState() {
        if (!N3() && !this.K3.f) {
            return ao5.b;
        }
        return ao5.a;
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        int i;
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        if (getLayoutContainer() != null && getLayoutContainer().getMeasuredWidth() > 0) {
            i = (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        } else {
            i = 150;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new oi3(this, (byte) 1));
        this.j4.setInterpolator(t43.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        float f;
        int i;
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - o3i.a(((-this.R) - y3()) / pm.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.z3, this.h.e);
        float f2 = this.b.e;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - A3()) * a);
        this.b0.setAlpha(max2);
        xk3 xk3Var = this.b0;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        xk3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void h4(int i, long j, iqb iqbVar, boolean z, boolean z2) {
        iqb iqbVar2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        H3(false);
        if (i == 103 && gd2.T(iqbVar)) {
            iqbVar2 = iqbVar;
            if (!iqbVar2.megagroup || gd2.t0(iqbVar2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            iqbVar2 = iqbVar;
        }
        if (i == 102 && (i5 = this.b3) != 0 && v3(this.currentAccount, this.i0[0].s, i5, false).size() == 1) {
            this.i0[0].x.setVisibility(4);
        }
        int i6 = -1;
        if (i == 102) {
            c5(true, true);
            if (this.W1 != null) {
                i4 = 0;
                while (i4 < this.W1.size()) {
                    if (((qub) this.W1.get(i4)).id == j) {
                        break;
                    }
                    i4++;
                }
            }
            i4 = -1;
            P2();
            i2 = i4;
        } else {
            i2 = -1;
        }
        UndoView D3 = D3();
        if (D3 != null) {
            if (i == 103) {
                i3 = 0;
            } else if (z2) {
                i3 = 1;
            } else {
                i3 = 95;
            }
            D3.j(i3, j, new ui3(this, i, j, iqbVar2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i7 = 0;
        while (true) {
            if (i7 >= arrayList2.size()) {
                break;
            } else if (((qub) arrayList2.get(i7)).id == j) {
                i6 = i7;
                break;
            } else {
                i7++;
            }
        }
        if (i == 102) {
            if (i2 >= 0 && i6 < 0 && (arrayList = this.W1) != null) {
                arrayList.remove(i2);
                this.i0[0].y.D();
                this.i0[0].b(true);
                return;
            }
            c5(false, true);
        }
    }

    public final void h5(CharSequence charSequence, String str) {
        if (str != null && !str.isEmpty()) {
            this.J2 = str;
            this.K2 = null;
            this.I2 = null;
            if (this.G1 != null) {
                K2(charSequence);
                return;
            } else {
                this.e4 = charSequence;
                return;
            }
        }
        this.J2 = null;
        this.K2 = null;
    }

    public final void i3() {
        int i;
        float f;
        int i2;
        int i3 = 8;
        if (this.d0 != null) {
            if (this.e0 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float f2 = f * this.b.e;
            float V1 = pm.V1(0.98f, 1.0f, f2);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f2);
            f0a f0aVar = this.d0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            f0aVar.setVisibility(i2);
        }
        trf trfVar = this.e0;
        zn0 zn0Var = this.s;
        if (trfVar != null) {
            float f3 = 1.0f - zn0Var.e;
            trfVar.setAlpha(f3);
            trf trfVar2 = this.e0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            trfVar2.setVisibility(i);
        }
        ak4 ak4Var = this.f0;
        if (ak4Var != null) {
            float f4 = zn0Var.e;
            ak4Var.setAlpha(f4);
            ak4 ak4Var2 = this.f0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            ak4Var2.setVisibility(i3);
        }
    }

    public final void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", zhf.h(this.currentAccount).e());
        presentFragment(new wu1(bundle));
    }

    public final void i5(float f) {
        if (oia.o() <= 0) {
            boolean z = n21.a;
        } else if (this.g4 != f) {
            boolean z2 = true;
            if (oia.o() > 1 && a3i.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-pm.M(40.0f));
                bk3 bk3Var = this.I0;
                if (bk3Var != null) {
                    bk3Var.setTranslationX(f2);
                }
                xk3 xk3Var = this.b0;
                if (xk3Var != null) {
                    xk3Var.setTranslationX(f2);
                }
                ek3 ek3Var = this.K3;
                if (ek3Var != null && ek3Var.getFragmentView() != null && !this.H) {
                    this.K3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.g4;
            float f4 = (-pm.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            bk3 bk3Var2 = this.I0;
            if (bk3Var2 != null) {
                bk3Var2.setScaleX(f5);
                this.I0.setScaleY(f5);
                this.I0.setTranslationX(f4);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            xk3 xk3Var2 = this.b0;
            if (xk3Var2 != null) {
                xk3Var2.setTranslationX(f4);
                this.b0.setScaleX(f5);
                this.b0.setScaleY(f5);
            }
            ek3 ek3Var2 = this.K3;
            if (ek3Var2 != null && ek3Var2.getFragmentView() != null) {
                if (!this.H) {
                    this.K3.getFragmentView().setScaleX(f5);
                    this.K3.getFragmentView().setScaleY(f5);
                    this.K3.getFragmentView().setTranslationX(f4);
                }
                this.K3.getFragmentView().setPivotX(0.0f);
                this.K3.getFragmentView().setPivotY(0.0f);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        ek3 ek3Var;
        if (!this.o2 && (ek3Var = this.K3) != null && ek3Var.getFragment() != null) {
            return this.K3.getFragment().isLightStatusBar();
        }
        if (en2.h(getThemedColor(ave.X5)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k45 j() {
        return this.v4;
    }

    public final void j3(boolean z) {
        int i;
        int i2;
        if (this.G0 != null && this.actionBar != null) {
            int i3 = pm.n;
            int M = pm.M(this.a);
            int i4 = this.t4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.e0 != null) {
                i = pm.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            ml3 ml3Var = this.O1;
            if (ml3Var != null) {
                i2 = (int) ml3Var.c(pm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            sk3 sk3Var = this.G0;
            SparseArray sparseArray = sk3Var.h;
            sk3Var.Z0 = i7;
            sk3Var.a1 = i3;
            u98 u98Var = sk3Var.e0;
            if (z) {
                u98Var.y1(0, i7, 0, i3);
            } else {
                u98Var.setPadding(0, i7, 0, i3);
            }
            sk3Var.S0.j(sk3Var.Z0, sk3Var.a1, z);
            y0a y0aVar = sk3Var.f0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y0aVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = sk3Var.Z0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != sk3Var.a1) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = sk3Var.a1;
                y0aVar.requestLayout();
            }
            l1a.P(sk3Var.l0, sk3Var.o0, sk3Var.Z0, sk3Var.a1, z);
            l1a.P(sk3Var.q0, sk3Var.t0, sk3Var.Z0, sk3Var.a1, z);
            l1a.P(sk3Var.x0, sk3Var.A0, sk3Var.Z0, sk3Var.a1, z);
            uo8 uo8Var = sk3Var.v0;
            int i10 = sk3Var.Z0;
            int i11 = sk3Var.a1;
            uo8Var.setClipToPadding(false);
            pgf pgfVar = uo8Var.c;
            uo8Var.N = z;
            uo8Var.setPadding(0, i10, 0, i11);
            if (z) {
                pgfVar.y1(0, i10, 0, i11);
            } else {
                pgfVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) pgfVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            uo8Var.N = false;
            b0a b0aVar = sk3Var.M0;
            if (b0aVar != null) {
                b0aVar.b(sk3Var.Z0, sk3Var.a1, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof hj4) {
                    ((hj4) view).j(sk3Var.Z0, sk3Var.a1, z);
                }
            }
            for (int i13 = 0; i13 < sk3Var.getChildCount(); i13++) {
                if (sk3Var.getChildAt(i13) instanceof hj4) {
                    ((hj4) sk3Var.getChildAt(i13)).j(sk3Var.Z0, sk3Var.a1, z);
                }
            }
        }
    }

    public final void j4(mkb mkbVar, LaunchActivity launchActivity) {
        mkbVar.side_menu_disclaimer_needed = false;
        mkbVar.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, mkbVar, null, true);
        cw6 e0 = cw6.e0(this.currentAccount);
        ukb ukbVar = e0.b;
        if (ukbVar != null) {
            e0.getMessagesStorage().a.b(new bb7(e0, ukbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void j5(il3 il3Var, float f) {
        int i;
        if (this.X != f) {
            this.X = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            il3Var.a.setViewsOffset(f);
            fl3 fl3Var = il3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            fl3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > pm.M(90.0f) && !this.Y) {
                bk3 bk3Var = this.I0;
                ValueAnimator valueAnimator = bk3Var.L0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    bk3Var.i(bk3Var.t0, true);
                    this.Y = true;
                    getOrCreateStoryViewer().u(new xi3(this, (byte) 0));
                }
            }
        }
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = pm.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(mkb mkbVar, LaunchActivity launchActivity) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = gg7.w1(this.currentAccount).s1(mkbVar.bot_id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wo0(this, mkbVar, launchActivity, (byte) 22), 66);
    }

    public final void k5() {
        getContactsController().B();
        mt mtVar = new mt(getParentActivity(), this.currentAccount, getResourceProvider(), new jf3(this, r1, (byte) 3), new qb3(r1, (byte) 6));
        sy0 j = qp8.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = mtVar;
        j.V0 = (byte) 49;
        j.show();
        sy0[] sy0VarArr = {j};
        j.F(ave.b5);
    }

    public boolean l3() {
        if (this.W0 == 10) {
            return true;
        }
        return false;
    }

    public final void l4(mkb mkbVar, LaunchActivity launchActivity) {
        if (!mkbVar.inactive && !mkbVar.side_menu_disclaimer_needed) {
            LaunchActivity.H0(launchActivity, this.currentAccount, mkbVar, null, true);
        } else {
            qqf.c(getParentActivity(), new se7(this, mkbVar, launchActivity, (byte) 16), null);
        }
    }

    public final boolean l5(defpackage.hh3 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.l5(hh3):boolean");
    }

    public final void m3() {
        if (pm.S1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                sk3 sk3Var = this.G0;
                if (sk3Var != null) {
                    sk3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
                return;
            }
            return;
        }
        this.a2 = true;
    }

    public final void m4(mkb mkbVar) {
        cy0.l(this.currentAccount, mkbVar.bot_id, null);
    }

    public final void m5(boolean z) {
        float f;
        this.c.a(z, true);
        if (this.q0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.Y3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Y3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Y3 = animatorSet2;
        animatorSet2.setDuration(180L);
        t7 t7Var = this.q0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        t7 t7Var2 = this.q0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(t7Var2, property, f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new kk3(this, z, (byte) 1));
        this.Y3.start();
    }

    public final void n3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.r0) {
            aVar.t(true);
            this.v3 = false;
            C5(true, true);
        }
    }

    public final void n4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.z3 = floatValue;
        this.i0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        h3();
        Z2();
    }

    public final void n5() {
        if (!this.E0 && getMessagesController().Q0 && getMessagesController().s3 && this.D0 != null && getMessagesController().V0().isEmpty() && !this.isPaused && getUserConfig().T && !this.inPreviewMode) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("filterhint", false)) {
                g1.edit().putBoolean("filterhint", true).apply();
                pm.i3(new li3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        t6 v = this.actionBar.v(str);
        boolean z = this.a0;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ze0(true));
            bwe.s(this.l1, ave.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = ave.t8;
            bwe.R(imageView2, ave.d0(getThemedColor(i), 1, -1), null, bwe.M(i), getResourceProvider());
            this.l1.setOnClickListener(new qi3(this, (byte) 5));
            v.addView(this.l1, g2i.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(pm.o());
        this.m1.setTextColor(getThemedColor(ave.s8));
        NumberTextView numberTextView2 = this.m1;
        if (!this.a0) {
            i2 = 72;
        }
        v.addView(numberTextView2, g2i.m(1.0f, 0, -1, i2, 0, 0));
        this.m1.setOnTouchListener(new n42((byte) 3));
        this.p1 = v.f(100, 2131232308, pm.M(48.0f));
        this.q1 = v.f(104, 2131232271, pm.M(48.0f));
        this.r1 = v.f(107, 2131232066, pm.M(48.0f));
        this.o1 = v.g(102, 2131232123, pm.M(48.0f), rf6.M0(2131751521, null));
        t7 g = v.g(0, 2131231253, pm.M(48.0f), rf6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), g2i.o(5, -1));
        this.v1 = g.e(105, 2131232066, rf6.M0(2131754125, null));
        this.s1 = g.e(108, 2131232308, rf6.M0(2131751376, null));
        this.t1 = g.e(109, 2131232061, rf6.M0(2131750735, null));
        this.u1 = g.e(110, 2131232344, rf6.M0(2131750633, null));
        this.x1 = g.e(101, 2131232230, rf6.M0(2131748287, null));
        this.w1 = g.e(103, 2131232107, rf6.M0(2131752012, null));
        this.y1 = g.e(106, 2131232082, rf6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new wi3(this, (byte) 1));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        z5(false);
    }

    public final void o4() {
        presentFragment(new PrivacySettingsActivity());
        pm.k3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.o5():void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (this.K3.c() && this.K3.getFragment().onBackPressed(z)) {
            if (z) {
                this.K3.a();
                sk3 sk3Var = this.G0;
                if (sk3Var != null) {
                    sk3Var.S();
                    return false;
                }
            }
        } else {
            wx5 wx5Var = this.P0;
            if (wx5Var != null) {
                if (z) {
                    wx5Var.v();
                    this.P0 = null;
                    return false;
                }
            } else {
                yk3 yk3Var = this.D0;
                if (yk3Var != null && yk3Var.n) {
                    if (z) {
                        yk3Var.setIsEditing(false);
                        m5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.D()) {
                        if (z) {
                            sk3 sk3Var2 = this.G0;
                            if (sk3Var2 != null && sk3Var2.getVisibility() == 0) {
                                this.G0.Q(false);
                            }
                            H3(true);
                            return false;
                        }
                    } else if (this.b.f) {
                        if (z) {
                            this.b0.r.getText().clear();
                            this.c0.b(false);
                            this.b0.r.clearFocus();
                            return false;
                        }
                    } else {
                        yk3 yk3Var2 = this.D0;
                        if (yk3Var2 != null && yk3Var2.getVisibility() == 0 && !this.m3) {
                            yk3 yk3Var3 = this.D0;
                            if (!yk3Var3.T && !this.r3) {
                                ArrayList arrayList = yk3Var3.h;
                                if (!arrayList.isEmpty() && yk3Var3.P != ((mi4) arrayList.get(0)).a) {
                                    if (z) {
                                        yk3 yk3Var4 = this.D0;
                                        ArrayList arrayList2 = yk3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            yk3Var4.i((mi4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        uj3 uj3Var = this.G1;
                        if (uj3Var != null && uj3Var.a1()) {
                            if (z) {
                                this.G1.R0(true);
                            }
                        } else {
                            bk3 bk3Var = this.I0;
                            if (bk3Var.S == 0 && bk3Var.W.K0() != 0) {
                                bk3Var.h.E0(0);
                                return false;
                            }
                            return super.onBackPressed(z);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        wb wbVar;
        yk3 yk3Var;
        if (this.a2) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                sk3 sk3Var = this.G0;
                if (sk3Var != null) {
                    sk3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (yk3Var = this.D0) != null && yk3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        if (!isInPreviewMode() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        e3();
        this.v0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (N3()) {
            SharedPreferences g1 = gg7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                gg7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                k5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (uv2.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        pm.i3(new xi3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        wx5 wx5Var = this.P0;
        if (wx5Var != null) {
            wx5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        bf bfVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (bfVar = this.Y1) != null && dialog == bfVar && getParentActivity() != null) {
            J2(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        boolean z;
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        int i2 = 0;
        if (bundle != null) {
            this.q2 = bundle.getBoolean("onlySelect", false);
            this.r2 = this.arguments.getBoolean("canSelectTopics", false);
            this.v2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.W0 = this.arguments.getInt("dialogsType", 0);
            this.S0 = this.arguments.getBoolean("quote", false);
            this.R0 = this.arguments.getBoolean("reply_to", false);
            this.T0 = this.arguments.getLong("reply_to_author", 0L);
            this.U0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.V0 = this.arguments.getLong("forward_into_channel", 0L);
            this.k2 = this.arguments.getString("selectAlertString");
            this.l2 = this.arguments.getString("selectAlertStringGroup");
            this.m2 = this.arguments.getString("addToGroupAlertString");
            this.w2 = this.arguments.getBoolean("allowSwitchAccount");
            this.x2 = this.arguments.getBoolean("checkCanWrite", true);
            this.y2 = this.arguments.getBoolean("afterSignup", false);
            this.b3 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.d3 = j;
            if (j != 0) {
                this.e3 = getMessagesController().O0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().P0(this.d3);
            }
            this.n2 = this.arguments.getBoolean("resetDelegate", true);
            this.X0 = this.arguments.getInt("messagesCount", 0);
            this.Y0 = this.arguments.getInt("hasPoll", 0);
            this.Z0 = this.arguments.getBoolean("hasInvoice", false);
            this.z2 = this.arguments.getBoolean("showSetPasswordConfirm", this.z2);
            this.arguments.getInt("otherwiseRelogin");
            this.A2 = this.arguments.getBoolean("allowGroups", true);
            this.B2 = this.arguments.getBoolean("allowMegagroups", true);
            this.C2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.D2 = this.arguments.getBoolean("allowChannels", true);
            this.E2 = this.arguments.getBoolean("allowUsers", true);
            this.F2 = this.arguments.getBoolean("allowBots", true);
            this.G2 = this.arguments.getBoolean("closeFragment", true);
            this.J = this.arguments.getBoolean("allowGlobalSearch", true);
            this.a0 = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.K = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.L = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.W0 == 0) {
            this.Z1 = gg7.h1().getBoolean("askAboutContacts", true);
            oia.t();
        }
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new r7g(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(ws7.r4);
            if (!this.q2) {
                this.O3.d(ws7.R4);
                this.O3.d(ws7.J4);
                this.O3.b(ws7.S2);
                this.O3.b(ws7.f2);
            }
            r7g r7gVar = this.O3;
            r7gVar.b(ws7.r);
            r7gVar.b(ws7.P2);
            r7gVar.b(ws7.Q2);
            r7gVar.b(ws7.R2);
            r7gVar.b(2);
            r7gVar.b(ws7.a0);
            r7gVar.b(ws7.N);
            r7gVar.b(ws7.J2);
            r7gVar.b(ws7.j0);
            r7gVar.b(ws7.h0);
            r7gVar.b(ws7.I);
            r7gVar.b(ws7.J);
            r7gVar.b(ws7.L);
            r7gVar.b(ws7.R0);
            r7gVar.b(ws7.u0);
            r7gVar.b(ws7.z5);
            r7gVar.b(ws7.U0);
            r7gVar.b(ws7.V1);
            r7gVar.b(ws7.k5);
            r7gVar.b(ws7.L2);
            r7gVar.b(ws7.f0);
            r7gVar.b(ws7.u1);
            r7gVar.b(ws7.h5);
            r7gVar.b(ws7.i5);
            r7gVar.b(ws7.M);
            r7gVar.b(ws7.v5);
            r7gVar.b(ws7.o5);
            this.O3.d(ws7.p0);
        }
        r7g r7gVar2 = this.O3;
        r7gVar2.b(ws7.v);
        r7gVar2.b(ws7.b5);
        r7gVar2.b(ws7.j5);
        r7gVar2.b(ws7.V);
        r7gVar2.b(ws7.U4);
        r7gVar2.b(ws7.C5);
        r7gVar2.b(ws7.E5);
        r7gVar2.b(ws7.c3);
        r7gVar2.b(ws7.g3);
        r7gVar2.b(ws7.p5);
        r7gVar2.b(ws7.E3);
        r7gVar2.b(ws7.G3);
        r7gVar2.b(ws7.b6);
        r7gVar2.b(ws7.c6);
        r7gVar2.b(ws7.W3);
        r7gVar2.b(ws7.X3);
        if (this.W0 == 0) {
            this.O3.b(ws7.I5);
            this.O3.b(ws7.R1);
        }
        F4(getAccountInstance());
        t8b S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new e9e((byte) 8), new y7b(S1, (byte) 4));
            }
        }
        getMessagesController().m3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            q93 q93Var = this.a4;
            if (q93Var.getParent() != null) {
                ((ViewGroup) q93Var.getParent()).removeView(q93Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            t8b S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            px9 J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().h3(0, this.d3, true);
        }
        gl0 a = gl0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            if (j2 == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = n21.a;
                if (j3 > 43200000) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(a.b);
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(currentTimeMillis);
                if (calendar.get(5) == calendar2.get(5) && calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                a.e = true;
                ConnectionsManager.getInstance(a.a).sendRequest(new ewd((byte) 22), new hg(a, (byte) 3));
            }
        }
        if (this.a0) {
            i = pm.M(72.0f);
        } else {
            i = 0;
        }
        this.r4 = i;
        if (this.a0) {
            i2 = pm.M(64.0f);
        }
        this.s4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        pm.r(this.W3);
        pm.r(this.T3);
        this.S3.J();
        super.onFragmentDestroy();
        r7g r7gVar = this.O3;
        if (r7gVar != null) {
            r7gVar.a();
            this.O3 = null;
        }
        uj3 uj3Var = this.G1;
        if (uj3Var != null) {
            uj3Var.n1();
        }
        jia jiaVar = this.L2;
        if (jiaVar != null) {
            jiaVar.j();
        }
        jf3 jf3Var = this.M2;
        if (jf3Var != null) {
            pm.r(jf3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.u3.e();
        this.H2 = null;
        int i = ct1.m1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            uj3 uj3Var = this.G1;
            int i = 0;
            if (uj3Var != null && uj3Var.a1()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    il3[] il3VarArr = this.i0;
                    if (i >= il3VarArr.length) {
                        break;
                    }
                    il3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(0.0f);
                    c41 c41Var = this.t3;
                    if (c41Var != null) {
                        c41Var.l();
                    }
                }
                sk3 sk3Var = this.G0;
                if (sk3Var != null) {
                    sk3Var.setTranslationY(this.M0);
                    return;
                }
                return;
            }
            while (true) {
                il3[] il3VarArr2 = this.i0;
                if (i >= il3VarArr2.length) {
                    break;
                }
                il3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(f);
                c41 c41Var2 = this.t3;
                if (c41Var2 != null) {
                    c41Var2.l();
                }
            }
            sk3 sk3Var2 = this.G0;
            if (sk3Var2 != null) {
                sk3Var2.setTranslationY(this.N0 + this.M0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        pm.r(this.T3);
        this.S3.J();
        c41 c41Var = this.W;
        if (c41Var != null) {
            c41Var.b();
            this.W = null;
        }
        ek3 ek3Var = this.K3;
        if (ek3Var != null) {
            ek3Var.r = true;
            lk3 lk3Var = ek3Var.a;
            if (lk3Var != null) {
                lk3Var.onPause();
            }
        }
        wx5 wx5Var = this.P0;
        if (wx5Var != null) {
            wx5Var.v();
        }
        uj3 uj3Var = this.G1;
        if (uj3Var != null) {
            uj3Var.p1();
        }
        int i = 0;
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        setBulletinDelegate(null);
        if (this.i0 == null) {
            return;
        }
        while (true) {
            il3[] il3VarArr = this.i0;
            if (i < il3VarArr.length) {
                il3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        yc0 yc0Var;
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2) {
                    String str = strArr[i2];
                    str.getClass();
                    char c = 65535;
                    switch (str.hashCode()) {
                        case -1925850455:
                            if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 1365911975:
                            if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1977429404:
                            if (str.equals("android.permission.READ_CONTACTS")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            if (iArr[i2] == 0) {
                                vu7.o(this.currentAccount).b0();
                                break;
                            } else {
                                gu7.y0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                sq5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                pm.h3(new xi3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = gg7.h1().edit();
                                this.Z1 = false;
                                edit.putBoolean("askAboutContacts", false).commit();
                                break;
                            }
                    }
                }
            }
            if (this.E0) {
                this.E0 = false;
                n5();
            }
        } else if (i == 4) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (yc0Var = FilesMigrationService.e) != null) {
                yc0Var.y0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        jl3 jl3Var;
        il3 il3Var;
        rj3 rj3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        e1a e1aVar;
        wb wbVar;
        super.onResume();
        E4();
        bk3 bk3Var = this.I0;
        char c = 0;
        if (bk3Var != null) {
            ArrayList arrayList = bk3Var.y;
            t8b t8bVar = bk3Var.s;
            t8bVar.l(t8bVar.g);
            t8bVar.l(t8bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                qnc x = t8bVar.x(((gi3) arrayList.get(i)).c);
                if (x != null) {
                    t8bVar.Z(x);
                }
            }
        }
        ek3 ek3Var = this.K3;
        if (ek3Var != null) {
            ek3Var.r = false;
            lk3 lk3Var = ek3Var.a;
            if (lk3Var != null) {
                lk3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i2 >= il3VarArr.length) {
                    break;
                }
                il3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().m5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    il3[] il3VarArr2 = this.i0;
                    if (i3 >= il3VarArr2.length) {
                        break;
                    }
                    il3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        P5(-1, false);
        uj3 uj3Var = this.G1;
        if (uj3Var != null) {
            uj3Var.q1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        sk3 sk3Var = this.G0;
        if (sk3Var != null && (e1aVar = sk3Var.h0) != null) {
            e1aVar.f();
        }
        if (!this.y2 && getUserConfig().d0 != null) {
            z = false;
        } else {
            z = true;
        }
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i4 = Build.VERSION.SDK_INT;
                if ((i4 <= 28 || n21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jl3Var = this;
                ev2 ev2Var = new ev2(jl3Var, z4, z2, z3, parentActivity);
                if (jl3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                pm.i3(ev2Var, j);
            } else {
                jl3Var = this;
            }
        } else {
            jl3Var = this;
            if (!jl3Var.q2 && jl3Var.b3 == 0 && jl3Var.d3 == 0 && efi.b() && !efi.a()) {
                if (jl3Var.getParentActivity() != null) {
                    if (!gg7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jl3Var.getParentActivity());
                        int i5 = ave.F5;
                        alertDialog$Builder.l(2131624136, 72, jl3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, jl3Var.getResourceProvider());
                        String M0 = rf6.M0(2131746830, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = M0;
                        alertDialog$Builder.j(rf6.M0(2131746832, null), new ri3(jl3Var, (byte) 8));
                        alertDialog$Builder.g(rf6.M0(2131751695, null), new ta3((byte) 22));
                        jl3Var.showDialog(bfVar);
                    }
                } else {
                    return;
                }
            } else if (jl3Var.b3 == 0 && jl3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (jl3Var.getParentActivity() != null) {
                    if (!gg7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jl3Var.getParentActivity());
                        int i6 = ave.F5;
                        alertDialog$Builder2.l(2131624136, 72, jl3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, jl3Var.getResourceProvider());
                        String M02 = rf6.M0(2131746846, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.X = M02;
                        alertDialog$Builder2.j(rf6.M0(2131746832, null), new ri3(jl3Var, (byte) 9));
                        alertDialog$Builder2.g(rf6.M0(2131751695, null), new ta3((byte) 23));
                        jl3Var.showDialog(bfVar2);
                    }
                } else {
                    return;
                }
            }
        }
        jl3Var.n5();
        if (jl3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                il3[] il3VarArr3 = jl3Var.i0;
                if (i7 >= il3VarArr3.length) {
                    break;
                }
                il3 il3Var2 = il3VarArr3[i7];
                if (il3Var2.s == 0 && il3Var2.w == 2 && il3Var2.c.K0() == 0 && jl3Var.F3()) {
                    jl3Var.i0[i7].c.g1(1, (int) jl3Var.R);
                }
                il3[] il3VarArr4 = jl3Var.i0;
                if (i7 == 0) {
                    il3VarArr4[i7].d.getClass();
                } else {
                    il3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        jl3Var.p5();
        jl3Var.setBulletinDelegate(new pz(jl3Var, (byte) 10));
        if (jl3Var.v3) {
            pm.a3(jl3Var.getParentActivity(), jl3Var.classGuid);
        }
        jl3Var.Q5(0, false);
        jl3Var.G5(false, true);
        jl3Var.O5(false);
        jl3Var.U2();
        jl3Var.e3();
        if (jl3Var.D0 != null && (il3Var = jl3Var.i0[0]) != null && (rj3Var = il3Var.d) != null) {
            int i8 = rj3Var.h;
            if (i8 == 7 || i8 == 8) {
                mf7[] mf7VarArr = jl3Var.getMessagesController().Q;
                if (i8 != 7) {
                    c = 1;
                }
                mf7 mf7Var = mf7VarArr[c];
                if (mf7Var != null) {
                    jl3Var.D0.k(mf7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (oia.o() <= 0) {
            boolean z2 = n21.a;
        } else if (this.i4 && this.j4 == null) {
            i5(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(ave.X5));
            O2();
            B5();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        jl3 jl3Var;
        ek3 ek3Var = this.K3;
        if (ek3Var != null && ek3Var.c()) {
            this.K3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
                this.O0.setVisibility(8);
                this.O0.setBackground(null);
            }
            if (z && this.y2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).z0.c(false);
                }
            }
        }
        if (!z && (jl3Var = this.c3) != null) {
            jl3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ek3 ek3Var = this.K3;
        if (ek3Var != null && ek3Var.c()) {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            wb wbVar = this.O0;
            if (wbVar != null && wbVar.getVisibility() == 0) {
                wb wbVar2 = this.O0;
                if (z) {
                    wbVar2.setAlpha(1.0f - f);
                } else {
                    wbVar2.setAlpha(f);
                }
            }
        }
        e3();
    }

    public final void p3() {
        int i;
        sk3 sk3Var = this.G0;
        if ((sk3Var != null && sk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.s2 != null) {
            i = 2;
        } else if (!this.q2) {
            i = 1;
        } else {
            i = 0;
        }
        sk3 sk3Var2 = new sk3(this, getParentActivity(), this, i, this.W0, this.b3, this.d3, new rk3(this));
        this.G0 = sk3Var2;
        this.glassEngine.c(sk3Var2);
        ((cl3) this.fragmentView).addView(this.G0, this.F0);
        sk3 sk3Var3 = this.G0;
        sk3Var3.h0.Y = new nj3(this);
        sk3Var3.o0.setOnItemClickListener(new ri3(this, (byte) 0));
        this.G0.t0.setOnItemClickListener(new ri3(this, (byte) 1));
        this.G0.A0.setOnItemClickListener(new si3(this, (byte) 0));
        this.G0.t0.setOnItemLongClickListener(new ri3(this, (byte) 2));
        this.G0.e0.setOnItemClickListener(new ri3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new vj3(this));
        this.G0.setFilteredSearchViewDelegate(new ri3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        rzg.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void p5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131748961, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(rf6.M0(2131748962, null));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder.j(rf6.M0(2131749192, null), new ri3(this, (byte) 5));
                    showDialog(bfVar, new ni3(this, (byte) 1));
                    this.b4 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.i4 = true;
            d5(true);
            return;
        }
        this.j4 = null;
        this.i4 = false;
        d5(false);
        i5(1.0f);
    }

    @Override
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.i0 != null) {
            int i = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i >= il3VarArr.length) {
                    break;
                }
                il3VarArr[i].d.getClass();
                i++;
            }
        }
        wj5 wj5Var = this.t0;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        wj5 wj5Var2 = this.u0;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
        c41.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new rs1((byte) 1, parentActivity, this);
                FrameLayout.LayoutParams d = g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.B0 + 1;
                this.B0 = i2;
                ((cl3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void q4() {
        PasskeysActivity.m0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.q5(long, android.view.View):void");
    }

    public final void r3(final long j, final long j2, boolean z, final l6f l6fVar) {
        iqb iqbVar;
        s8d s8dVar;
        String M0;
        String b0;
        String M02;
        fyb g;
        if (R2(j)) {
            int i = this.W0;
            if (i != 11 && i != 12 && i != 13) {
                if (z && ((this.k2 != null && this.l2 != null) || this.m2 != null)) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        if (nth.B(j)) {
                            s8d b2 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (b2 != null) {
                                M0 = rf6.M0(2131745119, null);
                                b0 = rf6.b0(this.k2, iif.r(b2));
                                M02 = rf6.M0(2131745163, null);
                            } else {
                                return;
                            }
                        } else if (nth.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = rf6.M0(2131745119, null);
                                b0 = rf6.b0(this.l2, rf6.M0(2131745430, null));
                                M02 = rf6.M0(2131745163, null);
                            } else {
                                s8d b22 = getMessagesController().b2(Long.valueOf(j));
                                if (b22 != null && this.k2 != null) {
                                    M0 = rf6.M0(2131745119, null);
                                    b0 = rf6.b0(this.k2, iif.r(b22));
                                    M02 = rf6.M0(2131745163, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            iqb O0 = getMessagesController().O0(Long.valueOf(-j));
                            if (O0 != null) {
                                String str = O0.title;
                                if (j2 != 0 && (g = getMessagesController().m4.g(O0.id, j2)) != null) {
                                    str = ((Object) str) + " " + g.title;
                                }
                                if (this.m2 != null) {
                                    M0 = rf6.M0(2131754359, null);
                                    b0 = rf6.b0(this.m2, str);
                                    M02 = rf6.M0(2131754479, null);
                                } else {
                                    M0 = rf6.M0(2131745119, null);
                                    b0 = rf6.b0(this.l2, str);
                                    M02 = rf6.M0(2131745163, null);
                                }
                            } else {
                                return;
                            }
                        }
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = pm.X2(b0);
                        alertDialog$Builder.j(M02, new te() {
                            @Override
                            public final void q(bf bfVar2, int i2) {
                                jl3.this.r3(j, j2, false, l6fVar);
                            }
                        });
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        if (showDialog(bfVar) == null) {
                            bfVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable bf2Var = new bf2(this, j, new k50(this, j, j2, l6fVar, (byte) 2), (byte) 22);
                    if (j < 0) {
                        w5(getMessagesController().O0(Long.valueOf(-j)), bf2Var, null);
                        return;
                    }
                    s8d b23 = getMessagesController().b2(Long.valueOf(j));
                    s8d b24 = getMessagesController().b2(Long.valueOf(this.L));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = rf6.a0(null, null, 2131754027, iif.k(b23, true), iif.k(b24, true));
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = a0;
                    bfVar2.X = TextUtils.concat(pm.X2(rf6.a0(null, null, 2131754028, iif.k(b23, true), iif.k(b24, true))));
                    alertDialog$Builder2.j(rf6.a0("Send", null, 2131745163, new Object[0]), new mm2(bf2Var, (byte) 24));
                    alertDialog$Builder2.g(rf6.a0("Cancel", null, 2131752532, new Object[0]), new qba((byte) 7));
                    showDialog(bfVar2);
                    return;
                } else if (this.H2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(vi7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, l6fVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (nth.D(j)) {
                s8d b25 = getMessagesController().b2(Long.valueOf(j));
                if (!b25.mutual_contact) {
                    UndoView D3 = D3();
                    if (D3 != null) {
                        D3.j(45, j, null);
                        return;
                    }
                    return;
                }
                s8dVar = b25;
                iqbVar = null;
            } else {
                iqb O02 = getMessagesController().O0(Long.valueOf(-j));
                if (gd2.N(O02) && gd2.w(1, O02)) {
                    iqbVar = O02;
                    s8dVar = null;
                } else {
                    UndoView D32 = D3();
                    if (D32 != null) {
                        D32.j(46, j, null);
                        return;
                    }
                    return;
                }
            }
            bf bfVar3 = new bf(3, null, getParentActivity());
            ?? tLMethod = new TLMethod();
            tLMethod.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequest(tLMethod, new ij3(this, bfVar3, s8dVar, iqbVar, j, (o7e) tLMethod));
            try {
                bfVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void r4() {
        gg7.w1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
        A5();
    }

    public final void r5(long j, View view) {
        String str;
        c41 K;
        int i = -this.Q3;
        this.Q3 = i;
        pm.F3(i, view, null);
        dy0.APP_ERROR.a();
        if (j >= 0) {
            str = iif.r(gg7.w1(this.currentAccount).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().R3()) {
            K = j41.b0(this).Q(2131624228, 36, pm.X2(rf6.a0(null, null, 2131743173, str)));
        } else {
            K = j41.b0(this).K(2131624228, pm.X2(rf6.a0(null, null, 2131743173, str)), rf6.M0(2131743172, null), new xi3(this, (byte) 3));
        }
        K.j();
    }

    public final void s3(Canvas canvas, int i) {
        fo5 fo5Var;
        if (this.parentLayout != null && this.actionBar != null) {
            float max = Math.max(this.e.e, A3());
            float f = 1.0f;
            float f2 = 1.0f - this.C1;
            float f3 = max * f2 * f2;
            int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i2 != 0) {
                if (-1 >= i) {
                    f = 0.0f;
                    i = -1;
                }
                if (f > 0.0f && i2 > 0 && i > 0 && (fo5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) fo5Var).o(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void s4() {
        gg7.w1(this.currentAccount).A4(0L, "PREMIUM_GRACE");
        A5();
    }

    public final void s5(boolean z) {
        if (this.i0 != null && this.R3 != z) {
            this.R3 = z;
            int i = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i < il3VarArr.length) {
                    if (z) {
                        il3VarArr[i].a.setScrollbarFadingEnabled(false);
                    }
                    this.i0[i].a.setVerticalScrollBarEnabled(z);
                    if (z) {
                        this.i0[i].a.setScrollbarFadingEnabled(true);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            if (this.K0 && !z) {
                bk3Var.setVisibility(0);
            } else {
                bk3Var.setVisibility(8);
            }
        }
        F5(true);
        A5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final void t3(long j, boolean z) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i < il3VarArr.length) {
                    int childCount = il3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.i0[i].a.getChildAt(i2);
                            if (childAt instanceof hh3) {
                                hh3 hh3Var = (hh3) childAt;
                                if (hh3Var.getDialogId() == j) {
                                    hh3Var.a0(z, true);
                                    break;
                                }
                            }
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void t4(ync yncVar) {
        gg7.w1(this.currentAccount).A4(0L, yncVar.suggestion);
        A5();
    }

    public final void t5(boolean z, boolean z2) {
        u5(z, false, z2, false);
    }

    public final void u4() {
        gg7.w1(this.currentAccount).A4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        A5();
    }

    public final void u5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.u5(boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final void v() {
        Z4(true, true);
    }

    public final java.util.ArrayList v3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.v3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void v4(r7g r7gVar) {
        ArrayList arrayList = (ArrayList) r7gVar.c;
        if (arrayList.size() == 1) {
            d25 d25Var = new d25(getParentActivity(), this.currentAccount, ((s8d) arrayList.get(0)).id, null, null);
            d25Var.W0(true);
            showDialog(d25Var);
            return;
        }
        i15.c1(false, r7gVar);
    }

    public final void v5() {
        int i;
        int i2;
        Long l;
        if (this.Q0 == null && !oia.v) {
            if (!this.O || this.I0.g()) {
                h5a[] h5aVarArr = new h5a[1];
                s8d f = zhf.h(zhf.w0).f();
                kpa titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.I3.f();
                    Drawable drawable = this.I3.f[0];
                    Rect rect = pm.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - pm.M(16.0f);
                    i = pm.M(4.0f) + (rect.centerX() - pm.M(16.0f));
                    no noVar = this.J3;
                    if (noVar != null) {
                        noVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                fk3 fk3Var = new fk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), h5aVarArr);
                if (f != null && nth.g(f.emoji_status) > 0) {
                    fk3Var.setExpireDateHint(nth.g(f.emoji_status));
                }
                Long l2 = this.G3;
                if (l2 != null) {
                    fk3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.I3.f[0];
                    if (drawable2 instanceof en) {
                        l = Long.valueOf(((en) drawable2).h());
                    } else {
                        l = null;
                    }
                    fk3Var.setSelected(l);
                }
                fk3Var.setSaveState(1);
                fk3Var.x(this.I3, titleTextView);
                gk3 gk3Var = new gk3(this, fk3Var);
                this.Q0 = gk3Var;
                h5aVarArr[0] = gk3Var;
                gk3Var.showAsDropDown(this.actionBar, pm.M(16.0f), i2, 48);
                h5aVarArr[0].a();
            }
        }
    }

    public final float w3(boolean z) {
        float f;
        if (z) {
            f = 1.0f - this.b.e;
        } else {
            f = 1.0f;
        }
        return f * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        gl0 a = gl0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        r7g r7gVar = a.c;
        if (r7gVar != null && !set.contains((String) r7gVar.a)) {
            set.add((String) a.c.a);
            SharedPreferences.Editor edit = gg7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ws7.f(i).k(ws7.p5, new Object[0]);
        }
        gg7.w1(this.currentAccount).A4(0L, "BIRTHDAY_CONTACTS_TODAY");
        A5();
        c41 G = j41.b0(this).G(2131624048, 4, rf6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void w5(defpackage.iqb r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.w5(iqb, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final int x3() {
        if (this.O) {
            return pm.M(48.0f) + pm.M(81.0f);
        }
        return pm.M(48.0f);
    }

    public final void x4(TLObject tLObject, t8d t8dVar, elb elbVar, jxb jxbVar) {
        String str;
        if (loa.d(flb.boolTrue, tLObject)) {
            c41 I = j41.b0(this).I(2131624048, rf6.M0(2131746389, null), rf6.M0(2131746388, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (t8dVar != null) {
            int i = t8dVar.flags2;
            if (elbVar == null) {
                t8dVar.flags2 = i & (-33);
            } else {
                t8dVar.flags2 = i | 32;
            }
            t8dVar.birthday = elbVar;
            getMessagesStorage().r2(t8dVar, false);
        }
        if (jxbVar != null && (str = jxbVar.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = rf6.M0(2131746385, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131746386, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                showDialog(bfVar);
                return;
            }
            return;
        }
        os2.v(null, 2131743292, j41.b0(this), 2131624012, 36);
    }

    public final void x5(boolean z) {
        il3[] il3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            il3VarArr = this.i0;
            if (i2 >= il3VarArr.length) {
                break;
            }
            il3VarArr[i2].a.I0();
            i2++;
        }
        if (z && il3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = il3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().V0().size()) {
            mf7 mf7Var = (mf7) getMessagesController().V0().get(this.i0[c].h);
            boolean d = mf7Var.d();
            il3[] il3VarArr2 = this.i0;
            if (d) {
                il3 il3Var = il3VarArr2[c];
                il3Var.s = this.W0;
                fl3 fl3Var = il3Var.a;
                int i4 = fl3.F3;
                fl3Var.M1();
            } else {
                if (il3VarArr2[c ^ 1].s == 7) {
                    il3VarArr2[c].s = 8;
                } else {
                    il3VarArr2[c].s = 7;
                }
                il3VarArr2[c].a.setScrollEnabled(true);
                gg7 messagesController = getMessagesController();
                if (this.i0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                mf7[] mf7VarArr = messagesController.Q;
                mf7 mf7Var2 = mf7VarArr[c2];
                if (mf7Var2 != mf7Var) {
                    mf7VarArr[c2] = mf7Var;
                    int i5 = c2 ^ 1;
                    if (mf7VarArr[i5] == mf7Var) {
                        mf7VarArr[i5] = null;
                    }
                    if (mf7VarArr[c2] == null) {
                        if (mf7Var2 != null) {
                            mf7Var2.k.clear();
                            mf7Var2.l.clear();
                        }
                    } else {
                        messagesController.m5(null);
                    }
                }
            }
            il3[] il3VarArr3 = this.i0;
            if (il3VarArr3.length > 1) {
                il3VarArr3[1].I = mf7Var.p;
            }
            il3 il3Var2 = il3VarArr3[c];
            rj3 rj3Var = il3Var2.d;
            rj3Var.h = il3Var2.s;
            rj3Var.f();
            il3 il3Var3 = this.i0[c];
            mj3 mj3Var = il3Var3.c;
            if (il3Var3.s == 0 && F3() && this.i0[c].w == 2) {
                i = 1;
            }
            mj3Var.g1(i, (int) this.R);
            T2(this.i0[c]);
        }
    }

    public final int y3() {
        if (this.O) {
            return pm.M(81.0f);
        }
        return 0;
    }

    public final void y4(elb elbVar) {
        elb elbVar2;
        ?? tLMethod = new TLMethod();
        tLMethod.birthday = elbVar;
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            elbVar2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = elbVar;
        } else {
            elbVar2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(tLMethod, new wo0(this, c2, elbVar2, (byte) 21), 1024);
        gg7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        A5();
    }

    public final void y5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        int i;
        f0a f0aVar = this.d0;
        if (f0aVar != null && f0aVar.getVisibility() != 8) {
            f = this.d0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.O) {
            f2 = pm.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.O;
        float f11 = this.R;
        float f12 = this.C1;
        if (z) {
            f3 = (f * f12) + of4.A(1.0f, f12, f2, f11);
            f4 = this.C3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.C3;
        }
        float f13 = f3 + f4 + this.X;
        xk3 xk3Var = this.b0;
        if (xk3Var != null && xk3Var.getVisibility() == 0) {
            f5 = this.b0.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = pm.M(4.0f) * f5;
        yk3 yk3Var = this.D0;
        if (yk3Var != null) {
            yk3Var.setTranslationY(f13 - M);
            f7 = this.D0.getAlpha();
            f8 = (this.D0.getUnreadOnlyBannerHeight() + pm.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        ml3 ml3Var = this.O1;
        if (ml3Var != null) {
            float f14 = f6 - M;
            int i2 = -pm.M(3.0f);
            if (this.e0 == null) {
                i = pm.M(44.0f);
            } else {
                i = 0;
            }
            ml3Var.setTranslationY(pm.V1(f14, i2 - i, this.b.e));
            f9 = this.O1.getMetadata().c.a;
            f10 = this.O1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        ll3 ll3Var = this.P1;
        if (ll3Var != null) {
            ll3Var.setTranslationY(f13 - M);
            float Y1 = pm.Y1(Math.min(f9, f7), pm.M(7.0f), pm.M(50.0f));
            ll3 ll3Var2 = this.P1;
            float min = Math.min(pm.M(40.0f), (f10 + f8) - Y1);
            Matrix matrix = ll3Var2.b;
            if (ll3Var2.e != Y1 || ll3Var2.f != min) {
                ll3Var2.e = Y1;
                ll3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = ll3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                ll3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f7, f9));
        }
    }

    public final mf7 z3(il3 il3Var) {
        char c;
        if (il3Var != null) {
            int i = il3Var.s;
            if (i == 7 || i == 8) {
                mf7[] mf7VarArr = getMessagesController().Q;
                if (il3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return mf7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void z4() {
        gg7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        A5();
        c41 K = j41.b0(this).K(2131623982, rf6.M0(2131753668, null), rf6.M0(2131745018, null), new li3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.z5(boolean):void");
    }

    @Override
    public final void K() {
    }
}
