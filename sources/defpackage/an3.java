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
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public class an3 extends e implements ax7, wp4, lc4, xq6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final ij3 K4 = new ij3((byte) 1);
    public static float L4;
    public o02 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final kn0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final kn0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public uk3 C4;
    public om3 D0;
    public ub2 D1;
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
    public im3 G0;
    public kl3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public gsa H0;
    public ml3 H1;
    public um3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public rl3 I0;
    public r7 I1;
    public ArrayList I2;
    public an I3;
    public boolean J;
    public bn3 J0;
    public final TextPaint J1;
    public String J2;
    public lo J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public il3 K1;
    public CharSequence K2;
    public ul3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public voa L2;
    public final jl3 L3;
    public ValueAnimator M;
    public float M0;
    public il3 M1;
    public ah3 M2;
    public final jl3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public zd3 N3;
    public boolean O;
    public ub O0;
    public dn3 O1;
    public boolean O2;
    public zia O3;
    public boolean P;
    public h16 P0;
    public cn3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public wl3 Q0;
    public m9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public zn3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public q7f S1;
    public int S2;
    public final zzf S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final ok3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public iq2 V1;
    public int V2;
    public boolean V3;
    public o41 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final ok3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public ze Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public g58 a1;
    public boolean a2;
    public boolean a3;
    public eb3 a4;
    public final fo0 b;
    public nm3 b0;
    public yi3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final fo0 c;
    public p6a c0;
    public yi3 c1;
    public TLObject c2;
    public an3 c3;
    public ArrayList c4;
    public final fo0 d;
    public d6a d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final fo0 e;
    public pjf e0;
    public boolean e1;
    public int e2;
    public bxb e3;
    public CharSequence e4;
    public final fo0 f;
    public nm4 f0;
    public final ArrayList f1;
    public boolean f2;
    public dxb f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public cg0 g3;
    public float g4;
    public final fo0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public sd0 h3;
    public boolean h4;
    public zm3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public r7 j0;
    public ff0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public r7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public qu5 k4;
    public eu3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final fo0 n;
    public r7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public o41 n4;
    public r7 o0;
    public r7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public r7 p0;
    public r7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public r7 q0;
    public r7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final fo0 r;
    public j79 r0;
    public r7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final fo0 s;
    public a8 s0;
    public a8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public an5 t0;
    public a8 t1;
    public String t2;
    public o41 t3;
    public int t4;
    public an5 u0;
    public a8 u1;
    public final bn7 u2;
    public final cp u3;
    public final ju3 u4;
    public boolean v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final e75 v4;
    public final j4g w;
    public boolean w0;
    public a8 w1;
    public boolean w2;
    public boolean w3;
    public final e75 w4;
    public boolean x;
    public ru4 x0;
    public a8 x1;
    public boolean x2;
    public boolean x3;
    public final a75 x4;
    public int y;
    public ru4 y0;
    public a8 y1;
    public boolean y2;
    public boolean y3;
    public final kn0 y4;
    public w61 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final kn0 z4;

    public an3(Bundle bundle) {
        super(bundle);
        byte b;
        kn0 kn0Var;
        kn0 kn0Var2;
        kn0 kn0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        i63 i63Var = i63.h;
        this.b = new fo0(1, this, i63Var, 350L, false);
        this.c = new fo0(2, this, i63Var, 350L, false);
        this.d = new fo0(3, this, i63Var, 350L, false);
        this.e = new fo0(4, this, i63Var, 350L, false);
        this.f = new fo0(5, this, i63Var, 350L, false);
        this.h = new fo0(6, this, i63Var, 350L, false);
        this.n = new fo0(7, this, i63Var, 350L, false);
        this.r = new fo0(8, this, i63Var, 350L, false);
        this.s = new fo0(9, this, i63Var, 350L, false);
        this.w = new j4g(new ok3(this, (byte) 7));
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
        this.u3 = new cp((int[]) null);
        this.L3 = new jl3(this, (byte) 0);
        this.M3 = new jl3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ve4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new zzf(new bs3((byte) 27), (HashSet) hashMap.get(Integer.valueOf(i2)), new xf(i2, (byte) 6));
        this.T3 = new ok3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new ok3(this, (byte) 9);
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
        a75 d = this.glassEngine.d(new ik3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            ju3 ju3Var = new ju3(false);
            this.u4 = ju3Var;
            e75 e75Var = new e75(d);
            this.w4 = e75Var;
            e75Var.f = d;
            e75Var.d = ju3Var;
            e75Var.e = -2;
            e75 e75Var2 = new e75(null);
            this.v4 = e75Var2;
            e75Var2.f = d;
            e75Var2.d = ju3Var;
            e75Var2.e = -3;
            kn0Var2 = new kn0(e75Var, e75Var, e75Var);
            this.A4 = kn0Var2;
            kn0Var2.k = true;
            if (tuh.e(262144)) {
                M = nm.M(8.0f);
            } else {
                M = nm.M(48.0f);
            }
            kn0Var2.d = M;
            kn0Var2.e = M;
            kn0Var = new kn0(e75Var2, e75Var2, e75Var2);
            this.y4 = kn0Var;
            kn0Var.k = true;
            int M2 = nm.M(48.0f);
            kn0Var.d = M2;
            kn0Var.e = M2;
            kn0Var3 = new kn0(e75Var2, e75Var2, e75Var2);
            this.z4 = kn0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            kn0Var = new kn0(d, d, d);
            this.y4 = kn0Var;
            kn0Var2 = new kn0(d, d, d);
            this.A4 = kn0Var2;
            kn0Var3 = new kn0(d, d, d);
            this.z4 = kn0Var3;
        }
        kn0 kn0Var4 = new kn0(d, d, d);
        this.B4 = kn0Var4;
        d65 d65Var = this.glassEngine;
        kn0Var2.j = d65Var;
        kn0Var.j = d65Var;
        kn0Var3.j = d65Var;
        kn0Var4.j = d65Var;
    }

    public static void F4(j5 j5Var) {
        SharedPreferences.Editor editor;
        int i = j5Var.a;
        boolean[] zArr = J4;
        if (!zArr[i]) {
            mk7 w1 = mk7.w1(i);
            if (w1.p2 == 0 && !w1.getUserConfig().W) {
                SharedPreferences sharedPreferences = mk7.w1(w1.currentAccount).c4;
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
                        tLMethod.peer = new u7c((byte) 1);
                    } else if (i2 == 1) {
                        tLMethod.peer = new u7c((byte) 2);
                    } else {
                        tLMethod.peer = new u7c((byte) 0);
                    }
                    w1.getConnectionsManager().sendRequest(tLMethod, new pf7(w1, i2, (byte) 1));
                }
                w1.getConnectionsManager().sendRequest(new cnd((byte) 9), new re7(w1, (byte) 7));
            }
            if (!w1.getUserConfig().X && !w1.q2) {
                w1.q2 = true;
                w1.getConnectionsManager().sendRequest(new TLMethod<>(), new re7(w1, (byte) 14));
            }
            w1.g3(0, 0, 100, true, null);
            if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.referer = w1.z3;
                w1.getConnectionsManager().sendRequest(tLMethod2, new re7(w1, (byte) 6));
            }
            w1.r3(0, t9f.h(i).f(), false);
            jx2.r(i).f();
            zz6.e0(i).x(false);
            nm.i3(new fd3(j5Var, (byte) 7), 200L);
            Iterator it = w1.E3.iterator();
            while (it.hasNext()) {
                zz6.e0(i).f1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public static void J3(yv1 yv1Var, dc7 dc7Var) {
        CharSequence charSequence;
        if (dc7Var != null && dc7Var.C2()) {
            try {
                if (!TextUtils.isEmpty(dc7Var.z)) {
                    charSequence = dc7Var.z;
                } else {
                    charSequence = dc7Var.v;
                }
                CharSequence z1 = nm.z1(charSequence, dc7Var.b2, null);
                if (z1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                    bt4[] bt4VarArr = (bt4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bt4.class);
                    if (bt4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(bt4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(bt4VarArr[0]);
                        for (int i = 1; i < bt4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(bt4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(bt4VarArr[i]);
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
                        yv1Var.Yb(dc7Var.Q1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public static yi3 u3(zm3 zm3Var) {
        wm3 wm3Var = zm3Var.a;
        for (int i = 0; i < wm3Var.getChildCount(); i++) {
            View childAt = wm3Var.getChildAt(i);
            if (childAt instanceof yi3) {
                yi3 yi3Var = (yi3) childAt;
                if (yi3Var.W()) {
                    return yi3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        ul3 ul3Var = this.K3;
        if (ul3Var != null && ul3Var.c()) {
            return this.K3.e;
        }
        return 0.0f;
    }

    public final void A4() {
        mk7.w1(this.currentAccount).A4(0L, "PREMIUM_CHRISTMAS");
        y5();
        o41 G = v41.b0(this).G(2131624048, 4, fj6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void A5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.A5(boolean, boolean):void");
    }

    public final float B3() {
        return -nm.Y1(this.b.e, nm.M(4.0f), nm.M(48.0f));
    }

    public final void B4() {
        mk7.w1(this.currentAccount).A4(0L, "PREMIUM_RESTORE");
        y5();
    }

    public final void B5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.B5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final xfb C3() {
        return getMessagesController().S1();
    }

    public final void C4() {
        String str;
        mk7 w1 = mk7.w1(this.currentAccount);
        if (this.F3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        w1.A4(0L, str);
        y5();
    }

    public final void C5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        ru4 ru4Var = this.x0;
        if (ru4Var != null) {
            ru4Var.setTranslationY(f);
        }
        ru4 ru4Var2 = this.y0;
        if (ru4Var2 != null) {
            ru4Var2.setTranslationY(f - nm.M(52.0f));
            an5 an5Var = this.t0;
            if (an5Var != null) {
                an5Var.setTranslationY(f - nm.M(52.0f));
            }
        }
    }

    public final UndoView D3() {
        q3();
        UndoView[] undoViewArr = this.C0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            tm3 tm3Var = (tm3) this.fragmentView;
            tm3Var.removeView(undoViewArr[0]);
            tm3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void D4() {
        mk7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
        y5();
    }

    public final void D5(boolean z) {
        boolean z2;
        boolean z3 = this.q2;
        if ((!z3 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && ((!this.o2 || z3) && !this.d4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ru4 ru4Var = this.x0;
        if (ru4Var != null) {
            ru4Var.e(z2, z);
        }
        ru4 ru4Var2 = this.y0;
        if (ru4Var2 != null) {
            ru4Var2.e(z2, z);
        }
    }

    public final sj7 E3() {
        zm3[] zm3VarArr = this.i0;
        if (zm3VarArr != null && zm3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (sj7) V0.get(i);
            }
        }
        return null;
    }

    public final void E4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.E4():void");
    }

    public final void E5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.r0 != null) {
            r7 r7Var = this.q0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().K.size()) {
                        if (getFileLoader().V(((dc7) getDownloadController().K.get(i2)).W0())) {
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
                boolean z5 = a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i3 = this.i2;
                if (i3 == 3 || i3 == 5) {
                    z4 = true;
                }
                a8 a8Var = this.s0;
                if (z5) {
                    if (z4) {
                        i = 2131748214;
                    } else {
                        i = 2131748213;
                    }
                } else {
                    i = 2131748212;
                }
                a8Var.setSubtext(fj6.M0(i, null));
                this.r0.b(z5, z4, z);
            }
        }
    }

    @Override
    public final e75 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (!this.q2 && this.W0 == 0 && this.d3 == 0 && this.b3 == 0) {
            mk7 messagesController = getMessagesController();
            messagesController.getClass();
            if (apa.m1 && messagesController.W.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void F5() {
        int i;
        int i2;
        if (this.x3 && this.actionBar != null) {
            if (this.b3 == 0 && this.d3 == 0) {
                i = yle.p8;
            } else {
                i = yle.I8;
            }
            int themedColor = getThemedColor(i);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i3 = yle.s8;
            aVar.M(so2.f(this.C1, themedColor, getThemedColor(i3)), false);
            this.actionBar.M(so2.f(this.C1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.b3 == 0 && this.d3 == 0) {
                i2 = yle.n8;
            } else {
                i2 = yle.H8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.L(so2.f(this.C1, themedColor2, getThemedColor(yle.t8)), false);
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            nm3 nm3Var = this.b0;
            fo0 fo0Var = this.b;
            nm3Var.setBlurredBackgroundVisibility(fo0Var.e);
            float a = joh.a(fo0Var.e);
            cg0 cg0Var = this.g3;
            if (cg0Var != null) {
                cg0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                cg0 cg0Var2 = this.g3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                cg0Var2.setVisibility(i3);
            }
            if (this.z0 != null) {
                float V1 = nm.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                w61 w61Var = this.z0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                w61Var.setVisibility(i2);
                this.A0.setAlpha(a);
                o02 o02Var = this.A0;
                if (i5 > 0) {
                    i4 = 0;
                }
                o02Var.setVisibility(i4);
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
        g0c g0cVar = (g0c) getMessagesController().W.f(j2);
        int i = 0;
        if (g0cVar instanceof r0c) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(g0cVar.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((g0c) obj).id);
            }
            return;
        }
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], g0cVar)) {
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
                    } else if (((g0c) this.W1.get(i3)).id == j2) {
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
            mk7 messagesController = getMessagesController();
            cn7 messagesStorage = messagesController.getMessagesStorage();
            ih7 ih7Var = new ih7(messagesController, j2);
            js3 js3Var = messagesStorage.a;
            og2 og2Var = new og2(messagesStorage, j2, ih7Var, (byte) 5);
            j2 = j2;
            js3Var.b(og2Var);
        }
        getMessagesController().z3(j2, 0L);
        mk7 messagesController2 = getMessagesController();
        int i5 = g0cVar.top_message;
        messagesController2.u3(j2, i5, i5, g0cVar.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        voa voaVar;
        int i;
        kl3 kl3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (kl3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            H5();
            if (arrayList.isEmpty()) {
                if (this.W0 == 3 && this.k2 == null) {
                    i = 2131750493;
                } else {
                    i = 2131745192;
                }
                String M0 = fj6.M0(i, null);
                boolean z = this.Z3;
                boolean isEmpty = arrayList.isEmpty();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.S(M0, true, 350L, i63.h);
                }
                if (this.G1.getTag() != null) {
                    this.G1.R0(false, false, false);
                    this.G1.X();
                    this.G1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.G1.getTag() == null) {
                    if (!G3() && this.J2 == null) {
                        this.G1.setFieldText("");
                    }
                    this.G1.setTag(1);
                    if (!this.f4 && (voaVar = this.L2) != null) {
                        this.f4 = true;
                        String M02 = fj6.M0(2131744952, null);
                        voaVar.j();
                        voaVar.J = M02;
                        ((bwa) voaVar.a[0].f).l(M02, false);
                        l8a l8aVar = new l8a(voaVar, (byte) 20);
                        voaVar.K = l8aVar;
                        nm.i3(l8aVar, 1000L);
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
                        Q1 = gj3.j(getMessagesController().R2(longValue));
                    }
                    j += Q1;
                }
                this.H1.i(i2, j, true);
                this.G1.Q2();
                boolean z2 = this.Z3;
                boolean isEmpty2 = arrayList.isEmpty();
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(fj6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.S(fj6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, i63.h);
                }
            }
            this.Z3 = arrayList.isEmpty();
        } else if (this.W0 == 10) {
            I3(arrayList.isEmpty());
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
            if (view instanceof yi3) {
                ((yi3) view).c0(false, true);
            } else if (view instanceof l59) {
                ((l59) view).v(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof yi3) {
            ((yi3) view).c0(true, true);
        } else if (view instanceof l59) {
            ((l59) view).v(true, true);
        }
        return true;
    }

    public final void H3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ff0 ff0Var = this.j1;
        if (ff0Var != null) {
            ff0Var.c(true, 0.0f);
        }
        om3 om3Var = this.D0;
        if (om3Var != null) {
            om3Var.c(yle.E8, yle.C8, yle.D8, yle.F8, yle.X5);
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (this.z3 == 0.0f) {
            return;
        }
        e5(-x3());
        int i2 = 0;
        while (true) {
            zm3[] zm3VarArr = this.i0;
            if (i2 >= zm3VarArr.length) {
                break;
            }
            zm3 zm3Var = zm3VarArr[i2];
            if (zm3Var != null) {
                zm3Var.a.P0(true);
            }
            i2++;
        }
        if (this.O) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, nm.M(i + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new qk3(this, max, (byte) 1));
        this.A3.addListener(new dm3(this, max, (byte) 0));
        this.A3.setInterpolator(i63.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                sj7 sj7Var = (sj7) arrayList.get(i3);
                ik4.H0(sj7Var, sj7Var.g, sj7Var.b, sj7Var.c, sj7Var.n, sj7Var.m, sj7Var.h, sj7Var.i, sj7Var.j, false, false, true, true, false, this, null);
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
        x5(true);
        if (this.i0 != null) {
            int i4 = z2;
            while (true) {
                zm3[] zm3VarArr2 = this.i0;
                if (i4 >= zm3VarArr2.length) {
                    break;
                }
                zm3VarArr2[i4].d.L = z2;
                i4++;
            }
        }
        int i5 = mk7.A5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        O5(196608 | i6, true);
    }

    public final boolean H4(defpackage.bxb r6, defpackage.k2d r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.H4(bxb, k2d):boolean");
    }

    public final void H5() {
        voa voaVar = this.L2;
        if (voaVar != null) {
            int i = this.currentAccount;
            voaVar.h(i);
            voaVar.d = t9f.h(j5.a(i).a).e();
            ArrayList arrayList = voaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            xz3 xz3Var = voaVar.a[0];
            if (voaVar.b == 1) {
                ((bwa) xz3Var.e).l(voaVar.c(xz3Var), false);
            }
        }
    }

    public final void I2(lm4 lm4Var) {
        im3 im3Var;
        if (this.v3 && (im3Var = this.G0) != null) {
            ArrayList arrayList = im3Var.G0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (lm4Var.b((lm4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(lm4Var);
            nm3 nm3Var = this.b0;
            ArrayList arrayList2 = nm3Var.K;
            arrayList2.add(lm4Var);
            nm3Var.N = arrayList2.size() - 1;
            nm3Var.f();
            this.b0.r.getText().clear();
            B5(true, null, null, false, true);
        }
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (!z || !this.g2) {
            this.d4 = z;
            D5(true);
            if (z) {
                an5 an5Var = this.t0;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                an5 an5Var2 = this.u0;
                if (an5Var2 != null) {
                    an5Var2.f(true);
                }
            }
        }
    }

    public final boolean I4(k2d k2dVar) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (k2dVar != null && !faf.B(k2dVar) && !faf.z(k2dVar)) {
            Boolean bool = tL_requestPeerTypeUser.bot;
            if (bool == null || bool.booleanValue() == k2dVar.bot) {
                Boolean bool2 = tL_requestPeerTypeUser.premium;
                if (bool2 == null || bool2.booleanValue() == k2dVar.premium) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void I5(boolean z) {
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
                dc7 dc7Var = (dc7) obj;
                if (dc7Var.I0() != null && dc7Var.I0().size >= 157286400) {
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
            dc7 dc7Var2 = (dc7) obj2;
            if (dc7Var2.I0() != null && dc7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().R3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override
    public final List J() {
        return Arrays.asList(new vp4(fj6.M0(2131751571, null)), new vp4(fj6.M0(2131751999, null), new ck3(this, (byte) 28)), new vp4(fj6.M0(2131751572, null), new ck3(this, (byte) 29)));
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && oy7.A0(parentActivity)) {
                if (z) {
                    showDialog(new oy7(parentActivity, !gyh.a(), new pk3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ze zeVar = qk.v(parentActivity, new bk3(this, (byte) 1)).a;
                    this.Y1 = zeVar;
                    showDialog(zeVar);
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
            } else if ((i <= 28 || z21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                if (this.E0) {
                    this.E0 = false;
                    m5();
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
        dz0 j = nu8.j(getParentActivity(), false, 1, null);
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
        if (apa.m1) {
            i2 = 2131231004;
        } else {
            i2 = 2131231008;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = fj6.M0(2131748288, null);
        } else {
            str = null;
        }
        if (apa.m1) {
            i3 = 2131746777;
        } else {
            i3 = 2131748966;
        }
        CharSequence[] charSequenceArr = {str, fj6.M0(i3, null)};
        s40 s40Var = new s40(this, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = s40Var;
        showDialog(j);
    }

    public final void J5(k2d k2dVar, boolean z) {
        an anVar;
        ule uleVar;
        rl3 rl3Var = this.I0;
        an anVar2 = null;
        if (rl3Var != null && (anVar = rl3Var.e0) != null && rl3Var.u0 != null) {
            Long h = faf.h(k2dVar);
            if (h != null) {
                anVar.j(h.longValue(), z);
                anVar.m(k2dVar.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (k2dVar != null) {
                    mk7.w1(rl3Var.f);
                    if (mk7.J2(k2dVar)) {
                        if (rl3Var.R0 == null) {
                            rl3Var.R0 = rl3Var.getContext().getResources().getDrawable(2131232322).mutate();
                            rl3Var.R0 = new sj3(rl3Var.R0, nm.M(18.0f), nm.M(18.0f), (byte) 0);
                        }
                        Drawable drawable = rl3Var.R0;
                        int i = yle.ii;
                        an3 an3Var = rl3Var.i0;
                        if (an3Var != null) {
                            uleVar = an3Var.getResourceProvider();
                        } else {
                            uleVar = null;
                        }
                        ane.x(rl3Var, drawable, i, uleVar, PorterDuff.Mode.MULTIPLY);
                        anVar.g(rl3Var.R0, z);
                        anVar.m(false, z);
                    }
                }
                anVar.g(null, z);
                anVar.m(false, z);
            }
            anVar.k(Integer.valueOf(rl3Var.f(yle.ii)));
            rl3Var.d0.invalidate();
        }
        if (this.I3 != null && this.actionBar != null) {
            Long h2 = faf.h(k2dVar);
            this.G3 = null;
            if (h2 != null) {
                boolean z2 = k2dVar.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.I3.j(h2.longValue(), z);
                this.I3.m(z2, z);
                if (z2) {
                    this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) k2dVar.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new hk3(this, (byte) 2));
                qba.r(this.currentAccount);
            } else {
                if (k2dVar != null) {
                    mk7.w1(this.currentAccount);
                    if (mk7.J2(k2dVar)) {
                        if (this.P3 == null) {
                            this.P3 = getParentActivity().getResources().getDrawable(2131232322).mutate();
                            this.P3 = new sj3(this.P3, nm.M(18.0f), nm.M(18.0f), (byte) 1);
                        }
                        Drawable drawable2 = this.P3;
                        int themedColor = getThemedColor(yle.ii);
                        this.H4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.I3.g(this.P3, z);
                        this.I3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new hk3(this, (byte) 3));
                        qba.r(this.currentAccount);
                    }
                }
                this.I3.g(null, z);
                this.I3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            an anVar3 = this.I3;
            int i2 = yle.ii;
            anVar3.k(Integer.valueOf(getThemedColor(i2)));
            lo loVar = this.J3;
            if (loVar != null) {
                loVar.setColor(getThemedColor(i2));
            }
            wl3 wl3Var = this.Q0;
            if (wl3Var != null && (wl3Var.getContentView() instanceof qba)) {
                bwa titleTextView = this.actionBar.getTitleTextView();
                qba qbaVar = (qba) this.Q0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    an anVar4 = this.I3;
                    if (rightDrawable == anVar4) {
                        anVar2 = anVar4;
                    }
                }
                qbaVar.x(anVar2, titleTextView);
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
                voa voaVar = new voa(getParentActivity(), getResourceProvider());
                this.L2 = voaVar;
                voaVar.setLayoutClickListener(new hk3(this, (byte) 11));
                this.L2.setOnModeChangeListener(new ik3(this, (byte) 11));
                kl3 kl3Var = this.G1;
                voa voaVar2 = this.L2;
                if (voaVar2 == null) {
                    kl3Var.getClass();
                } else {
                    kl3Var.y2 = voaVar2;
                    kl3Var.addView(voaVar2, 0, euh.e(-1, 48, 51));
                    kl3Var.Y3 = false;
                    kl3Var.U();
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
                    voa voaVar3 = this.L2;
                    voaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        voaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        voa voaVar4 = this.L2;
                        voaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            voaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            kl3 kl3Var2 = this.G1;
            if (G3()) {
                i = 2131754447;
            } else {
                i = 2131744985;
            }
            kl3Var2.setOverrideHint(fj6.M0(i, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.s2(false, false);
            }
            H5();
        }
    }

    public final void K3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.K3(int):void");
    }

    public final void K4(android.view.View r27, int r28, defpackage.bh9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.K4(android.view.View, int, bh9):void");
    }

    public final void K5() {
        boolean p5 = getMessagesController().p5();
        if (this.U3 != p5) {
            C5();
            if (!this.U3 && p5 && this.t0 != null && (jx2.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = p5;
        }
        ru4 ru4Var = this.x0;
        if (ru4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            ru4Var.setImageResource(2131231204);
            this.x0.setContentDescription(fj6.M0(2131751277, null));
            return;
        }
        ru4Var.setImageResource(2131231113);
        this.x0.setContentDescription(fj6.M0(2131747871, null));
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
                    sb.append(fj6.M0(2131745430, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = gj3.k(i2, longValue);
                    } else {
                        r = gj3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return fj6.a0(null, null, 2131744962, sb.toString());
        }
        return fj6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, bh9 bh9Var) {
        e7a e7aVar;
        long j;
        e7a e7aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof zn3) && bh9Var.d(i) != 21) {
            if (!this.actionBar.D() && !nm.S1() && !this.q2 && (view instanceof yi3)) {
                yi3 yi3Var = (yi3) view;
                if (!getMessagesController().z2(yi3Var.getDialogId()) && !this.K3.c() && yi3Var.Z(f)) {
                    return k5(yi3Var);
                }
            }
            ul3 ul3Var = this.K3;
            if (ul3Var == null || !ul3Var.c()) {
                im3 im3Var = this.G0;
                boolean z = true;
                if (im3Var != null && bh9Var == (e7aVar2 = im3Var.h0)) {
                    Object I = e7aVar2.I(i);
                    im3 im3Var2 = this.G0;
                    if (!im3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fj6.M0(2131751977, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        if (I instanceof bxb) {
                            bxb bxbVar = (bxb) I;
                            if (bxbVar.monoforum) {
                                zeVar.X = fj6.a0("ClearSearchSingleChatAlertText", null, 2131751976, lt4.i(this.currentAccount, bxbVar, false));
                            } else {
                                zeVar.X = fj6.a0("ClearSearchSingleChatAlertText", null, 2131751976, bxbVar.title);
                            }
                            E = -bxbVar.id;
                        } else if (I instanceof k2d) {
                            k2d k2dVar = (k2d) I;
                            if (k2dVar.id == getUserConfig().n) {
                                zeVar.X = fj6.a0("ClearSearchSingleChatAlertText", null, 2131751976, fj6.M0(2131745430, null));
                            } else {
                                zeVar.X = fj6.a0("ClearSearchSingleUserAlertText", null, 2131751974, jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                            }
                            E = k2dVar.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            k2d b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            zeVar.X = fj6.a0("ClearSearchSingleUserAlertText", null, 2131751974, jx2.m(0, b2.first_name, b2.last_name));
                            E = gj3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(fj6.M0(2131751978, null), new k12(this, E, (byte) 1));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            ane.X(textView, yle.k7, getResourceProvider());
                        }
                        return true;
                    }
                    im3Var = im3Var2;
                }
                if (im3Var != null && bh9Var == (e7aVar = im3Var.h0)) {
                    if (this.q2) {
                        K4(view, i, bh9Var);
                        return false;
                    }
                    if ((view instanceof l59) && !e7aVar.N(i)) {
                        j = ((l59) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        p5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((ln3) bh9Var).J(i);
                    if (J instanceof g0c) {
                        g0c g0cVar = (g0c) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(g0cVar.id)) {
                                if (this.W0 == 1 && l3() && this.r2 && getMessagesController().z2(g0cVar.id)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -g0cVar.id);
                                    bundle.putBoolean("for_select", true);
                                    bundle.putBoolean("forward_to", true);
                                    if (this.W0 != 1) {
                                        z = false;
                                    }
                                    bundle.putBoolean("bot_share_to", z);
                                    bundle.putBoolean("quote", this.S0);
                                    bundle.putBoolean("reply_to", this.R0);
                                    xxe xxeVar = new xxe(bundle);
                                    xxeVar.P0 = this;
                                    presentFragment(xxeVar);
                                    return false;
                                }
                                H2(g0cVar.id, view);
                                G5();
                                return true;
                            }
                        } else if (g0cVar instanceof s0c) {
                            J4(view);
                            return false;
                        } else if (!this.actionBar.D() || !P3(g0cVar)) {
                            p5(g0cVar.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void L5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        rl3 rl3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i3;
        rl3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.O && !this.Q) {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-nm.M(81.0f))) - nm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                rl3 rl3Var2 = this.I0;
                rl3Var2.setClipTop((int) (nm.m - rl3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.R) / nm.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (!this.O && this.Q) {
                this.I0.setTranslationY((-nm.M(81.0f)) - nm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            } else {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - nm.M(8.0f));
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
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (i7 != 0) {
            aVar.getTitlesContainer().setPivotY(nm.m);
            this.actionBar.getTitlesContainer().setPivotX(nm.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-nm.M(30.0f));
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

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f) + nm.M(2.0f));
        }
        int i = (this.d3 > 0L ? 1 : (this.d3 == 0L ? 0 : -1));
        int i2 = this.p4;
        if (i != 0) {
            return nm.M(72.0f) + i2;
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
            if (t9f.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new b23((byte) 12));
        h16 K = h16.K(this, view);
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
                int i3 = yle.c6;
                Drawable W = yle.W(getThemedColor(i3), 0, 0);
                wme M = ane.M(i3);
                ule resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                ane.j(linearLayout, W, null, M, resourceProvider);
                k2d f = t9f.h(intValue).f();
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.p(f);
                mm3 mm3Var = new mm3(this, getParentActivity(), z);
                linearLayout.addView(mm3Var, euh.t(34, 34, 16, 12, 0, 0, 0));
                cg0 cg0Var = new cg0(getParentActivity());
                if (z) {
                    cg0Var.setScaleX(0.833f);
                    cg0Var.setScaleY(0.833f);
                }
                cg0Var.setRoundRadius(nm.M(16.0f));
                cg0Var.getImageReceiver().d = intValue;
                cg0Var.g(f, sd0Var);
                mm3Var.addView(cg0Var, euh.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                ane.X(textView, yle.d5, getResourceProvider());
                textView.setText(faf.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, euh.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new yf(this, intValue, K, (byte) 7));
                K.r(linearLayout, euh.o(230, 48));
            }
        }
        ShapeDrawable Z = yle.Z(nm.M(24.0f), getThemedColor(yle.X5));
        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
        K.G.set(-nm.M(4.0f), -nm.M(4.0f), -nm.M(4.0f), -nm.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -nm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        boolean z3;
        xfb C3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.I0 != null && this.M == null) {
            ul3 ul3Var = this.K3;
            if ((ul3Var == null || !ul3Var.c()) && !this.v3 && (aVar = this.actionBar) != null && !aVar.D() && !this.q2) {
                rlb rlbVar = rlb.K2;
                int i2 = 0;
                if ((rlbVar != null && rlbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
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
                    rl3 rl3Var = this.I0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    rl3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new bg0(this, (byte) 3));
                        this.N.addListener(new dh2(this, (byte) 12));
                        this.N.setDuration(200L);
                        this.N.setInterpolator(i63.f);
                        this.N.start();
                    } else {
                        rl3 rl3Var2 = this.I0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        rl3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new gm3(this, f5, z3, f3));
                        this.M.addListener(new am3(this, z3, (byte) 2));
                        this.M.setDuration(200L);
                        this.M.setInterpolator(i63.f);
                        this.M.start();
                        return;
                    }
                    this.O = z3;
                    rl3 rl3Var3 = this.I0;
                    if ((z3 || this.P) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    rl3Var3.setVisibility(i3);
                    if (!z3) {
                        e5(0.0f);
                    } else {
                        this.D3 = -nm.M(81.0f);
                        e5(-x3());
                    }
                    while (true) {
                        zm3[] zm3VarArr = this.i0;
                        if (i2 >= zm3VarArr.length) {
                            break;
                        }
                        zm3 zm3Var = zm3VarArr[i2];
                        if (zm3Var != null) {
                            zm3Var.a.requestLayout();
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

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i < arrayList.size()) {
                bxb O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (O0 != null && !qe2.l(O0)) {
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
            ((ic9) ((sd0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.k4 == null) {
            qu5 qu5Var = new qu5(0, true, true);
            this.k4 = qu5Var;
            qu5Var.L = true;
            qu5Var.a = this;
            qu5Var.b = new lm3(this);
            getMediaDataController().A();
            getMessagesController().o3();
            getMessagesController().r3(this.classGuid, getUserConfig().f(), true);
        }
        k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(t9f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = t9f.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        w22 w22Var = this.k4.c;
        if (w22Var != null) {
            w22Var.N();
        }
        qu5 qu5Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        qu5Var2.n(z, new ck3(this, (byte) 5), new ek3(this, (byte) 0), 0);
    }

    public final void N5(int i, boolean z) {
        boolean z2;
        if (this.D0 != null && this.W0 == 0 && !this.q2) {
            this.X3 = i;
            sj7 E3 = E3();
            this.X3 = -1;
            boolean z3 = false;
            if (E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            om3 om3Var = this.D0;
            if (z && om3Var.getVisibility() == 0) {
                z3 = true;
            }
            om3Var.m(z2, z3);
        }
    }

    public final void O2() {
        int themedColor;
        rt8 rt8Var;
        gl3 gl3Var;
        e7a e7aVar;
        ome omeVar;
        im3 im3Var = this.G0;
        if (im3Var != null && (e7aVar = im3Var.h0) != null && (omeVar = e7aVar.o0) != null) {
            int childCount = omeVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = omeVar.getChildAt(i);
                if (childAt instanceof um5) {
                    um5 um5Var = (um5) childAt;
                    sd0 sd0Var = um5Var.c;
                    boolean D = gj3.D(um5Var.f);
                    int i2 = um5Var.h;
                    if (D) {
                        k2d b2 = mk7.w1(i2).b2(Long.valueOf(um5Var.f));
                        um5Var.e = b2;
                        sd0Var.p(b2);
                    } else {
                        sd0Var.o(mk7.w1(i2).O0(Long.valueOf(-um5Var.f)));
                        um5Var.e = null;
                    }
                    um5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i3 >= zm3VarArr.length) {
                    break;
                }
                zm3 zm3Var = zm3VarArr[i3];
                if (zm3Var != null && (gl3Var = zm3Var.n) != null) {
                    gl3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(yle.A8), true);
            this.actionBar.O(getThemedColor(yle.y8), false, true);
            this.actionBar.O(getThemedColor(yle.z8), true, true);
            this.actionBar.P(getThemedColor(yle.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(yle.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            an anVar = this.I3;
            if (anVar != null) {
                anVar.k(Integer.valueOf(themedColor2));
            }
            lo loVar = this.J3;
            if (loVar != null) {
                loVar.setColor(themedColor2);
            }
        }
        zn3 zn3Var = this.R1;
        if (zn3Var != null) {
            yle.G1(zn3Var.getBackground(), yle.v0(null, yle.c6, false), true);
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(yle.p8));
        }
        kl3 kl3Var = this.G1;
        if (kl3Var != null) {
            kl3Var.updateColors();
        }
        om3 om3Var = this.D0;
        if (om3Var != null) {
            in0 in0Var = om3Var.J0;
            if (in0Var != null) {
                in0Var.updateColors();
            }
            fq0 fq0Var = om3Var.D0;
            if (fq0Var != null) {
                fq0Var.e();
            }
            om3Var.invalidate();
        }
        nm4 nm4Var = this.f0;
        if (nm4Var != null) {
            nm4Var.updateColors();
        }
        im3 im3Var2 = this.G0;
        if (im3Var2 != null && (rt8Var = im3Var2.v0) != null) {
            rt8Var.c();
        }
        pjf pjfVar = this.e0;
        if (pjfVar != null) {
            pjfVar.updateColors();
        }
        d6a d6aVar = this.d0;
        if (d6aVar != null) {
            d6aVar.updateColors();
        }
        if (this.O0 != null) {
            int p = so2.p(getThemedColor(yle.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            ub ubVar = this.O0;
            if (z) {
                if (((ColorDrawable) ubVar.getForeground()).getColor() != p) {
                    ((ColorDrawable) this.O0.getForeground()).setColor(p);
                }
            } else {
                ubVar.setForeground(new ColorDrawable(p));
            }
        }
        ru4 ru4Var = this.x0;
        if (ru4Var != null) {
            ru4Var.updateColors();
        }
        ru4 ru4Var2 = this.y0;
        if (ru4Var2 != null) {
            ru4Var2.updateColors();
        }
        int i4 = yle.X5;
        this.x4.a(getThemedColor(i4));
        dn3 dn3Var = this.O1;
        if (dn3Var != null) {
            dn3Var.updateColors();
        }
        cn3 cn3Var = this.P1;
        if (cn3Var != null) {
            cn3Var.setColor(yle.v0(null, i4, false));
        }
        il3 il3Var = this.M1;
        if (il3Var != null) {
            il3Var.updateColors();
        }
        il3 il3Var2 = this.K1;
        if (il3Var2 != null) {
            il3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            rl3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(yle.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        nm3 nm3Var = this.b0;
        if (nm3Var != null) {
            nm3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(j));
        if (!faf.w(b2)) {
            return false;
        }
        ArrayList m = mk7.w1(this.currentAccount).m4.m(-b2.id);
        if ((m != null && !m.isEmpty()) || !mk7.w1(this.currentAccount).m4.f(-b2.id)) {
            return false;
        }
        return true;
    }

    public final void O4() {
        if (!this.U3) {
            an5 an5Var = this.u0;
            if (an5Var != null) {
                if (an5Var.c0) {
                    return;
                }
                nm.F2(an5Var);
            }
            SpannableStringBuilder S2 = nm.S2(fj6.N0("StoriesPremiumHint2").replace('\n', ' '), yle.pj, 0, new ok3(this, (byte) 16), null);
            an5 an5Var2 = new an5(getParentActivity(), 2);
            an5Var2.s(8.0f);
            an5Var2.d = 8000L;
            an5Var2.j(true);
            an5Var2.r(true);
            an5Var2.h = nm.q.x - nm.M(148.0f);
            an5Var2.v(S2);
            an5Var2.p(1.0f, -40.0f);
            an5Var2.i(getThemedColor(yle.oj));
            this.u0 = an5Var2;
            an5Var2.setTranslationY((-this.p4) - this.r4);
            ((ViewGroup) this.fragmentView).addView(this.u0, euh.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.u0.y();
            return;
        }
        an5 an5Var3 = this.t0;
        if (an5Var3 != null) {
            an5Var3.f(true);
        }
        iz n = mk7.w1(this.currentAccount).S1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new kb6(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        rlb D = rlb.D(getParentActivity(), this.currentAccount);
        D.y = new fm3(this);
        D.R(null);
    }

    public final void O5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.O5(int, boolean):void");
    }

    public final void P2() {
        nm.i3(new ck3(this, (byte) 7), 300L);
    }

    public final boolean P3(g0c g0cVar) {
        char c;
        if (g0cVar != null) {
            int i = this.i0[0].s;
            sj7 sj7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                sj7[] sj7VarArr = getMessagesController().Q;
                if (this.i0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                sj7Var = sj7VarArr[c];
            }
            if (sj7Var != null) {
                if (sj7Var.j.indexOfKey(g0cVar.id) >= 0) {
                    return true;
                }
            } else {
                return g0cVar.pinned;
            }
        }
        return false;
    }

    public final boolean P4(zm3 zm3Var, g0c g0cVar) {
        TLRPC.EncryptedChat c1;
        if (zm3Var != null && g0cVar != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(g0cVar.id))) {
                if (S3(zm3Var)) {
                    return true;
                }
                sj7 z3 = z3(zm3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = mk7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = g0cVar.id;
                        if (gj3.B(j) && (c1 = mk7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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

    public final boolean P5(long j) {
        bxb O0;
        kl3 kl3Var;
        if ((this.X0 <= 1 && ((kl3Var = this.G1) == null || kl3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !gj3.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || qe2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        qk.r0(this, fj6.M0(2131744804, null), fj6.M0(2131744796, null), null);
        return false;
    }

    public final boolean Q2(zm3 zm3Var) {
        if (!this.K3.c()) {
            int i = (int) (-this.R);
            int x3 = x3();
            int y3 = y3();
            if (i != 0 && i != x3 && i != y3 && zm3Var.a.canScrollVertically(-1)) {
                if (y3 < i && i < x3) {
                    int M = nm.M(48.0f);
                    int i2 = i - y3;
                    int i3 = M / 2;
                    wq wqVar = zm3Var.b;
                    if (i2 < i3) {
                        wqVar.z(-i2);
                        return true;
                    }
                    wqVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.z3 != 1.0f) {
                    f = Utilities.i((-this.R) / nm.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.I0.F0 ? 1 : (f == this.I0.F0 ? 0 : -1));
                wq wqVar2 = zm3Var.b;
                if (i4 < 0) {
                    wqVar2.z(-i);
                    return true;
                }
                wqVar2.z(y3 - i);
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
            mk7 messagesController = getMessagesController();
            sj7[] sj7VarArr = getMessagesController().Q;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.y2(sj7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(zm3 zm3Var) {
        if (zm3Var == null) {
            return false;
        }
        if (S3(zm3Var)) {
            return true;
        }
        sj7 z3 = z3(zm3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = mk7.A5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 != 15 && i2 != 16 && this.m2 == null && this.x2) {
            if (gj3.y(j)) {
                long j2 = -j;
                bxb O0 = getMessagesController().O0(Long.valueOf(j2));
                if (qe2.T(O0) && !O0.megagroup) {
                    if (!this.v2) {
                        bxb O02 = mk7.w1(this.currentAccount).O0(Long.valueOf(j2));
                        if ((qe2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(2131745119, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    int i3 = this.Y0;
                    if (i3 == 3) {
                        zeVar.X = fj6.M0(2131743504, null);
                    } else if (i3 == 2) {
                        zeVar.X = fj6.M0(2131746118, null);
                    } else {
                        zeVar.X = fj6.M0(2131752376, null);
                    }
                    alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                    showDialog(zeVar);
                    return false;
                }
                return true;
            } else if (gj3.B(j)) {
                if (this.Y0 != 0 || this.Z0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = fj6.M0(2131745119, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    int i4 = this.Y0;
                    if (i4 == 3) {
                        zeVar2.X = fj6.M0(2131743503, null);
                    } else if (i4 != 0) {
                        zeVar2.X = fj6.M0(2131746707, null);
                    } else {
                        zeVar2.X = fj6.M0(2131748746, null);
                    }
                    alertDialog$Builder2.g(fj6.M0(2131747363, null), null);
                    showDialog(zeVar2);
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

    public final void R4(int i, long j, bxb bxbVar, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (bxbVar != null) {
            if (qe2.r0(bxbVar)) {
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
        if (nm.S1()) {
            getNotificationCenter().k(ex7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        iq2 iq2Var;
        dxb dxbVar;
        boolean z2;
        dn3 dn3Var = this.O1;
        if (dn3Var != null && (iq2Var = this.V1) != null && (dxbVar = this.f3) != null) {
            if (this.d3 != 0 && dxbVar.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            dn3Var.j(iq2Var, z2, z);
            this.V1.setTitle(fj6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final boolean S3(zm3 zm3Var) {
        if (zm3Var != null && Q3(zm3Var.s)) {
            return true;
        }
        return false;
    }

    public final void S4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void T2(defpackage.zm3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.T2(zm3):void");
    }

    public final void T3() {
        v31 v31Var = new v31(getParentActivity(), this.resourceProvider);
        v31Var.h(2131624009, new String[0]);
        v31Var.b.setText(fj6.M0(2131742122, null));
        o41.g(this, v31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, sj7 sj7Var, int i, boolean z2) {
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
        if (sj7Var != null) {
            int i5 = sj7Var.j.get(j, Integer.MIN_VALUE);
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
                    if (((g0c) this.W1.get(i7)).id == j) {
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
        if (sj7Var != null) {
            LongSparseIntArray longSparseIntArray = sj7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().K3(sj7Var);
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
                    } else if (((g0c) v3.get(i8)).id == j) {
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
                    arrayList.add(i6, (g0c) arrayList.remove(i3));
                    this.i0[0].y.D();
                    this.i0[0].b(true);
                    zm3 zm3Var = this.i0[0];
                    dl3 dl3Var = zm3Var.c;
                    if (zm3Var.s == 0 && F3() && this.i0[0].w == 2) {
                        i4 = 1;
                    }
                    dl3Var.g1(i4, (int) this.R);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    nm.i3(new ck3(this, (byte) 26), 200L);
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
        v6f G = this.G0.u0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof k2d) {
            int i2 = this.currentAccount;
            long j = ((k2d) obj).id;
            e n0 = kt0.n0(i2, j);
            if (n0 == null) {
                n0 = ProfileActivity.m3(j);
            }
            presentFragment(n0);
        } else if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            Bundle bundle = new Bundle();
            int i3 = (dc7.E0(dc7Var.k) > 0L ? 1 : (dc7.E0(dc7Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = dc7Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", dc7.E0(message));
            } else {
                bundle.putLong("chat_id", -dc7.E0(message));
            }
            bundle.putInt("message_id", dc7Var.j1());
            yv1 yv1Var = new yv1(bundle);
            J3(yv1Var, dc7Var);
            presentFragment(yv1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(yle.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.O0.setBackground(new BitmapDrawable(createBitmap));
        this.O0.setAlpha(0.0f);
        this.O0.setVisibility(0);
        e3();
    }

    @Override
    public final void V(float f, int i) {
        r7 r7Var;
        if (i == 3 && (r7Var = this.p0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (apa.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = zz6.e0(this.currentAccount).H;
                    String x0 = PremiumPreviewFragment.x0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(x0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            pg4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final void V2() {
        if (this.i0 != null) {
            int M2 = M2();
            int i = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i < zm3VarArr.length) {
                    zm3 zm3Var = zm3VarArr[i];
                    if (zm3Var != null) {
                        wm3 wm3Var = zm3Var.a;
                        wm3Var.setPadding(0, wm3Var.j3, 0, M2);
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
        k2d k2dVar;
        z6a z6aVar = this.G0.u0;
        if (i >= z6aVar.d0 && i < z6aVar.e0) {
            v6f G = z6aVar.G(i);
            if (G != null) {
                obj = G.H;
            } else {
                obj = null;
            }
        } else {
            obj = Boolean.FALSE;
        }
        if (obj instanceof k2d) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fj6.M0(2131754133, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.a0(null, null, 2131754132, "\"" + faf.r(k2dVar) + "\"");
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.j(fj6.M0(2131745852, null), new f92(this, (k2d) obj, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        zm3[] zm3VarArr = this.i0;
        if (zm3VarArr != null && !this.X1) {
            for (zm3 zm3Var : zm3VarArr) {
                if (zm3Var.getVisibility() == 0) {
                    if (z) {
                        bl3 bl3Var = zm3Var.y;
                        bl3Var.D();
                        bl3Var.A = true;
                    }
                    zm3Var.b(z);
                    T2(zm3Var);
                }
            }
        }
        om3 om3Var = this.D0;
        if (om3Var != null && om3Var.getVisibility() == 0) {
            this.D0.d();
        }
    }

    public final void W2() {
        ub2 ub2Var = this.D1;
        if (ub2Var != null) {
            ub2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f));
        }
    }

    public final void W3(zm3 zm3Var, View view, int i) {
        int i2;
        q9d q9dVar;
        if (view instanceof kd5) {
            return;
        }
        boolean z = view instanceof yi3;
        if (z) {
            yi3 yi3Var = (yi3) view;
            if (yi3Var.r2) {
                q5(yi3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, zm3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof pie)) {
            zm3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = eu2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            pj5 pj5Var = new pj5(m);
            pj5Var.a0 = new el3(this);
            presentFragment(pj5Var);
            return;
        }
        if ((view instanceof zn3) && ((i2 = zm3Var.s) == 7 || i2 == 8)) {
            jn3 jn3Var = (jn3) zm3Var.d.Q.get(0);
            if (jn3Var != null && jn3Var.a == 17) {
                q9dVar = jn3Var.i;
            } else {
                q9dVar = null;
            }
            if (q9dVar != null) {
                sj7 sj7Var = getMessagesController().Q[zm3Var.s - 7];
                if (sj7Var != null) {
                    int i5 = sj7Var.a;
                    ?? d01Var = new d01(this, false);
                    d01Var.S1 = -1;
                    d01Var.W1 = "";
                    d01Var.X1 = new ArrayList();
                    d01Var.Z1 = "";
                    d01Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    d01Var.c2 = arrayList;
                    d01Var.t2 = -1;
                    d01Var.w2 = -5;
                    d01Var.S1 = i5;
                    d01Var.U1 = q9dVar;
                    arrayList.clear();
                    d01Var.a2 = q9dVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((sj7) arrayList2.get(i4)).a == i5) {
                                d01Var.W1 = ((sj7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    d01Var.W0();
                    showDialog(d01Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((yi3) view).c2;
            nm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, zm3Var.d);
    }

    public final void W4(zm3 zm3Var) {
        int i;
        lp4 lp4Var;
        if (zm3Var.getVisibility() != 0) {
            return;
        }
        int i2 = zm3Var.d.w;
        if (zm3Var.s == 0 && F3() && zm3Var.a.getChildCount() == 0 && zm3Var.w == 2) {
            ((xb6) zm3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        zm3Var.d.getClass();
        zm3Var.d.Q();
        int b = zm3Var.d.b();
        if (b == 1 && i2 == 1 && zm3Var.d.d(0) == 5) {
            zm3Var.b(true);
        } else {
            zm3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                zm3Var.H.b(i2);
            }
        }
        try {
            wm3 wm3Var = zm3Var.a;
            if (this.b3 == 0 && this.d3 == 0) {
                lp4Var = zm3Var.x;
            } else {
                lp4Var = null;
            }
            wm3Var.setEmptyView(lp4Var);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        T2(zm3Var);
    }

    public final void X2() {
        int i;
        zm3 zm3Var;
        boolean z = true;
        float w3 = w3(true);
        om3 om3Var = this.D0;
        if (om3Var != null) {
            if (om3Var.getAlpha() == w3) {
                z = false;
            }
            float V1 = nm.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            om3 om3Var2 = this.D0;
            if (w3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            om3Var2.setVisibility(i);
            if (z && (zm3Var = this.i0[0]) != null) {
                zm3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).w()) {
            finishPreviewFragment();
        } else if (this.W0 == 10) {
            if (this.H2 != null) {
                ArrayList arrayList = this.N2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(bn7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.H2.t(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
                }
            }
        } else if (mk7.w1(this.currentAccount).B2()) {
            csg.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(eu2.m("destroyAfterSelect", true)));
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
            animatorSet.setInterpolator(i63.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Y2() {
        int i;
        int i2;
        float f = this.n.e;
        float V1 = nm.V1(0.2f, 1.0f, f);
        ml3 ml3Var = this.H1;
        int i3 = 8;
        if (ml3Var != null) {
            ml3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            ml3 ml3Var2 = this.H1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ml3Var2.setVisibility(i2);
        }
        ub2 ub2Var = this.D1;
        if (ub2Var != null) {
            ub2Var.setAlpha(f);
            ub2 ub2Var2 = this.D1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            ub2Var2.setVisibility(i);
            this.D1.getFadeView().setAlpha(f);
            View fadeView = this.D1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void Y3() {
        mk7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Y4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.Y4(int):void");
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        ru4.d(this.actionBar.getBackButton(), Math.max(this.z3, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e)));
    }

    public final void Z3(ze[] zeVarArr) {
        dr2.e(zeVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        int i;
        int i2;
        ul3 ul3Var = this.K3;
        if (ul3Var != null && ul3Var.c()) {
            return;
        }
        if (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.O && !z2 && !this.I0.g()) {
            i2 = -nm.M(81.0f);
        } else {
            i2 = 0;
        }
        zm3[] zm3VarArr = this.i0;
        if (z) {
            t37 t37Var = zm3VarArr[0].r;
            t37Var.b = 1;
            t37Var.d(i, i2, false, false);
            X4();
            return;
        }
        zm3VarArr[0].c.g1(i, i2);
        X4();
    }

    public final void a3() {
        float f;
        if (this.m0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ru4.d(this.k0, mob.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ze zeVar, TLObject tLObject, k2d k2dVar, bxb bxbVar, long j, TLRPC.TL_error tL_error, nyd nydVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((rdd) tLObject).confirm_text;
            tu tuVar = new tu(this, j, (byte) 13);
            Pattern pattern = qk.a;
            if (getParentActivity() != null) {
                if (bxbVar != null || k2dVar != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = t9f.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    ane.X(textView, yle.d5, null);
                    textView.setTextSize(1, 16.0f);
                    if (fj6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    sd0 sd0Var = new sd0((ule) null);
                    sd0Var.s(nm.M(12.0f));
                    cg0 cg0Var = new cg0(parentActivity);
                    cg0Var.setRoundRadius(nm.M(20.0f));
                    if (fj6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(cg0Var, euh.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    sh4.w(textView2, yle.y8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (fj6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(fj6.M0(2131748887, null));
                    boolean z = fj6.a0;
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
                    frameLayout.addView(textView2, euh.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (fj6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, euh.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (k2dVar != null) {
                        if (faf.B(k2dVar)) {
                            sd0Var.p = 0.8f;
                            sd0Var.f(12);
                            cg0Var.m(null, null, sd0Var, k2dVar);
                        } else if (k2dVar.id == e2) {
                            sd0Var.p = 0.8f;
                            sd0Var.f(1);
                            cg0Var.m(null, null, sd0Var, k2dVar);
                        } else {
                            sd0Var.p = 1.0f;
                            sd0Var.p(k2dVar);
                            cg0Var.g(k2dVar, sd0Var);
                        }
                    } else {
                        sd0Var.o(bxbVar);
                        cg0Var.g(bxbVar, sd0Var);
                    }
                    textView.setText(nm.X2(str));
                    alertDialog$Builder.j(fj6.M0(2131748907, null), new l0(tuVar, (byte) 14));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        qk.c0(this.currentAccount, tL_error, this, nydVar, new Object[0]);
        getNotificationCenter().k(ex7.x1, Long.valueOf(j), nydVar, tL_error);
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        p6a p6aVar = this.c0;
        if (p6aVar != null) {
            p6aVar.b(true);
        }
        nm3 nm3Var = this.b0;
        if (nm3Var != null) {
            nm3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.Rk));
        hashSet.add(Integer.valueOf(yle.Qk));
        hashSet.add(Integer.valueOf(yle.Vk));
        hashSet.add(Integer.valueOf(yle.Uk));
        hashSet.add(Integer.valueOf(yle.Tk));
        hashSet.add(Integer.valueOf(yle.Sk));
        hashSet.add(Integer.valueOf(yle.Li));
        hashSet.add(Integer.valueOf(yle.a8));
        hashSet.add(Integer.valueOf(yle.He));
        hashSet.add(Integer.valueOf(yle.Bj));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.Ge));
        hashSet.add(Integer.valueOf(yle.Fe));
        hashSet.add(Integer.valueOf(yle.Ee));
        hashSet.add(Integer.valueOf(yle.De));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.N8));
        hashSet.add(Integer.valueOf(yle.Z8));
        hashSet.add(Integer.valueOf(yle.Q8));
        hashSet.add(Integer.valueOf(yle.P8));
        hashSet.add(Integer.valueOf(yle.O8));
        hashSet.add(Integer.valueOf(yle.M9));
        hashSet.add(Integer.valueOf(yle.L9));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.g9));
        hashSet.add(Integer.valueOf(yle.Rl));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.Y8));
        hashSet.add(Integer.valueOf(yle.X8));
        hashSet.add(Integer.valueOf(yle.W8));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.G7));
        hashSet.add(Integer.valueOf(yle.H7));
        hashSet.add(Integer.valueOf(yle.b9));
        hashSet.add(Integer.valueOf(yle.h9));
        hashSet.add(Integer.valueOf(yle.f9));
        hashSet.add(Integer.valueOf(yle.S8));
        hashSet.add(Integer.valueOf(yle.i9));
        hashSet.add(Integer.valueOf(yle.d9));
        hashSet.add(Integer.valueOf(yle.e9));
        hashSet.add(Integer.valueOf(yle.F7));
        hashSet.add(Integer.valueOf(yle.V7));
        hashSet.add(Integer.valueOf(yle.U7));
        hashSet.add(Integer.valueOf(yle.T7));
        hashSet.add(Integer.valueOf(yle.S7));
        hashSet.add(Integer.valueOf(yle.R7));
        hashSet.add(Integer.valueOf(yle.Q7));
        hashSet.add(Integer.valueOf(yle.P7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.E7));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.j6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.e7));
        hashSet.add(Integer.valueOf(yle.ik));
        hashSet.add(Integer.valueOf(yle.T5));
        hashSet.add(Integer.valueOf(yle.v9));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.u9));
        hashSet.add(Integer.valueOf(yle.s9));
        hashSet.add(Integer.valueOf(yle.r9));
        hashSet.add(Integer.valueOf(yle.q9));
        hashSet.add(Integer.valueOf(yle.p9));
        hashSet.add(Integer.valueOf(yle.o9));
        hashSet.add(Integer.valueOf(yle.n9));
        hashSet.add(Integer.valueOf(yle.m9));
        hashSet.add(Integer.valueOf(yle.l9));
        hashSet.add(Integer.valueOf(yle.k9));
        hashSet.add(Integer.valueOf(yle.j9));
        hashSet.add(Integer.valueOf(yle.c9));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.V8));
        hashSet.add(Integer.valueOf(yle.U8));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.O9));
        hashSet.add(Integer.valueOf(yle.N9));
        hashSet.add(Integer.valueOf(yle.qi));
        hashSet.add(Integer.valueOf(yle.C5));
        hashSet.add(Integer.valueOf(yle.y8));
        hashSet.add(Integer.valueOf(yle.A8));
    }

    public final void b3() {
        float f;
        if (apa.q.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ru4.d(this.j0, mob.C(f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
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
        zm3[] zm3VarArr;
        this.g0 = f;
        for (zm3 zm3Var : this.i0) {
            wm3 wm3Var = zm3Var.a;
            for (int i = 0; i < wm3Var.getChildCount(); i++) {
                View childAt = wm3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= zm3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void c3() {
        float f;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ru4.d(this.n0, mob.C(f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            rl3Var.invalidate();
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
            zm3 zm3Var = this.i0[0];
            zm3Var.d.K = z;
            if (!z && z2) {
                boolean g0 = zm3Var.a.g0();
                zm3[] zm3VarArr = this.i0;
                if (g0) {
                    zm3VarArr[0].a.post(new ck3(this, (byte) 0));
                } else {
                    zm3VarArr[0].d.f();
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        om3 om3Var;
        if (!this.K3.c()) {
            if (this.W0 == 3 && (om3Var = this.D0) != null && om3Var.getVisibility() == 0 && this.D0.O > 0) {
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
            im3 im3Var = this.G0;
            if (im3Var != null) {
                im3Var.S();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        y30 y30Var = new y30(this, context, this.resourceProvider, (byte) 1);
        y30Var.setAllowOverlayTitle(true);
        y30Var.K0 = true;
        if (y30Var.J0 == null) {
            a6 a6Var = new a6(y30Var.getContext(), (byte) 0);
            y30Var.J0 = a6Var;
            y30Var.addView(a6Var);
        }
        ane.l(y30Var, 3, yle.n8, getResourceProvider());
        ane.a(y30Var, yle.t8, getResourceProvider(), true);
        ane.l(y30Var, 1, yle.p8, getResourceProvider());
        ane.b(y30Var, yle.s8, getResourceProvider(), true);
        if (y30Var.D1 == null) {
            b6 b6Var = new b6(y30Var, y30Var.getContext(), y30Var.N0, y30Var.S0);
            y30Var.D1 = b6Var;
            b6Var.setClipChildren(false);
            y30Var.addView(y30Var.D1);
        }
        y30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(nm.M(4.0f));
        y30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-nm.M(3.0f));
        if (!this.inPreviewMode && (!nm.S1() || this.b3 == 0 || N3())) {
            return y30Var;
        }
        y30Var.setOccupyStatusBar(false);
        return y30Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.createView(android.content.Context):android.view.View");
    }

    public final void d3() {
        ru4.d(this.p0, mob.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, h16 h16Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            h16Var.v();
            if (getParentActivity() == null) {
                return;
            }
            um3 um3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence2 = this.K2;
            kl3 kl3Var = this.G1;
            if (kl3Var != null) {
                charSequence = kl3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.P0(i);
            an3 an3Var = new an3(this.arguments);
            an3Var.H2 = um3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    an3Var.I2 = null;
                } else {
                    an3Var.I2 = arrayList;
                    an3Var.J2 = null;
                    an3Var.R2 = false;
                    if (an3Var.G1 != null) {
                        an3Var.K2(charSequence);
                    } else {
                        an3Var.e4 = charSequence;
                    }
                }
            } else if (str != null) {
                an3Var.g5(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    an3Var.K2 = null;
                } else {
                    an3Var.K2 = charSequence2;
                    an3Var.J2 = null;
                    an3Var.I2 = null;
                    if (an3Var.G1 != null) {
                        an3Var.K2(charSequence);
                    } else {
                        an3Var.e4 = charSequence;
                    }
                }
            }
            launchActivity.v0(an3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        zm3 zm3Var;
        if (apa.o() > 1 && tuh.e(32768)) {
            zm3[] zm3VarArr = this.i0;
            if (z) {
                if (zm3VarArr != null && (zm3Var = zm3VarArr[0]) != null) {
                    zm3Var.setLayerType(2, null);
                    this.i0[0].setClipChildren(false);
                    this.i0[0].setClipToPadding(false);
                    this.i0[0].a.setClipChildren(false);
                }
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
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
            if (zm3VarArr != null) {
                int i = 0;
                while (true) {
                    zm3[] zm3VarArr2 = this.i0;
                    if (i >= zm3VarArr2.length) {
                        break;
                    }
                    zm3 zm3Var2 = zm3VarArr2[i];
                    if (zm3Var2 != null) {
                        zm3Var2.setLayerType(0, null);
                        zm3Var2.setClipChildren(true);
                        zm3Var2.setClipToPadding(true);
                        zm3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            rl3 rl3Var = this.I0;
            if (rl3Var != null) {
                rl3Var.setLayerType(0, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof ny0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        ul3 ul3Var;
        ub ubVar;
        om3 om3Var;
        boolean z2;
        boolean z3;
        if (!this.v3 && (((ul3Var = this.K3) == null || !ul3Var.c()) && (((ubVar = this.O0) == null || ubVar.getVisibility() != 0) && ((om3Var = this.D0) == null || !om3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                om3 om3Var2 = this.D0;
                if (om3Var2 != null && om3Var2.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                om3 om3Var3 = this.D0;
                if (om3Var3 != null && om3Var3.getTabsCount() >= 2 && this.D0.getCurrentTabId() != this.D0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                apa.m(this.currentAccount);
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

    public final void e3() {
        boolean z;
        ub ubVar;
        if (!this.o2 && ((ubVar = this.O0) == null || ubVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        zd3 zd3Var = this.N3;
        if (zd3Var != null) {
            ((yq6) zd3Var.b).I.a(z, true);
        }
    }

    public final void e4() {
        mk7.w1(this.currentAccount).k0(null);
    }

    public final void e5(float f) {
        zm3[] zm3VarArr = this.i0;
        int i = 0;
        if (zm3VarArr != null) {
            int paddingTop = zm3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                zm3[] zm3VarArr2 = this.i0;
                if (i2 >= zm3VarArr2.length) {
                    break;
                }
                zm3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.R) {
            this.R = f;
            o41 o41Var = this.t3;
            if (o41Var != null) {
                o41Var.l();
            }
            if (this.J3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                lo loVar = this.J3;
                float f2 = (int) f;
                float f3 = loVar.f;
                loVar.h = f2;
                loVar.setTranslationY(f3 + f2);
                this.J3.setAlpha(mvh.a(currentActionBarHeight, 0.0f, 1.0f));
                lo loVar2 = this.J3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                loVar2.setVisibility(i);
            }
            h3();
            this.fragmentView.invalidate();
        }
    }

    public final void f3() {
        Z2();
        ru4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final void f4() {
        if (this.k4.g()) {
            mk7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
            y5();
        }
    }

    public final void f5(float f) {
        this.C1 = f;
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (apa.o() != 0) {
            tuh.e(32768);
        }
        w5();
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        h16 h16Var = this.P0;
        if (h16Var != null) {
            h16Var.v();
        }
    }

    public final void g3() {
        int i;
        if (A3() > 0.5f) {
            i = 2131745235;
        } else {
            i = 2131745342;
        }
        String M0 = fj6.M0(i, null);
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
            mk7 messagesController = getMessagesController();
            messagesController.o0 = false;
            messagesController.getNotificationCenter().k(ex7.r, Boolean.TRUE);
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

    public final void g5(CharSequence charSequence, String str) {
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

    @Override
    public final gr5 getBackButtonState() {
        if (!N3() && !this.K3.f) {
            return gr5.b;
        }
        return gr5.a;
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
        ofFloat2.addUpdateListener(new fk3(this, (byte) 1));
        this.j4.setInterpolator(i63.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3() {
        float f;
        int i;
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - mvh.a(((-this.R) - y3()) / nm.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.z3, this.h.e);
        float f2 = this.b.e;
        if (this.W0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - A3()) * a);
        this.b0.setAlpha(max2);
        nm3 nm3Var = this.b0;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        nm3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void h4(int i, long j, bxb bxbVar, boolean z, boolean z2) {
        bxb bxbVar2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        H3(false);
        if (i == 103 && qe2.T(bxbVar)) {
            bxbVar2 = bxbVar;
            if (!bxbVar2.megagroup || qe2.t0(bxbVar2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            bxbVar2 = bxbVar;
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
                    if (((g0c) this.W1.get(i4)).id == j) {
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
            D3.j(i3, j, new lk3(this, i, j, bxbVar2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i7 = 0;
        while (true) {
            if (i7 >= arrayList2.size()) {
                break;
            } else if (((g0c) arrayList2.get(i7)).id == j) {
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

    public final void h5(float f) {
        if (apa.o() <= 0) {
            boolean z = z21.a;
        } else if (this.g4 != f) {
            boolean z2 = true;
            if (apa.o() > 1 && tuh.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-nm.M(40.0f));
                rl3 rl3Var = this.I0;
                if (rl3Var != null) {
                    rl3Var.setTranslationX(f2);
                }
                nm3 nm3Var = this.b0;
                if (nm3Var != null) {
                    nm3Var.setTranslationX(f2);
                }
                ul3 ul3Var = this.K3;
                if (ul3Var != null && ul3Var.getFragmentView() != null && !this.H) {
                    this.K3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.g4;
            float f4 = (-nm.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            rl3 rl3Var2 = this.I0;
            if (rl3Var2 != null) {
                rl3Var2.setScaleX(f5);
                this.I0.setScaleY(f5);
                this.I0.setTranslationX(f4);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            nm3 nm3Var2 = this.b0;
            if (nm3Var2 != null) {
                nm3Var2.setTranslationX(f4);
                this.b0.setScaleX(f5);
                this.b0.setScaleY(f5);
            }
            ul3 ul3Var2 = this.K3;
            if (ul3Var2 != null && ul3Var2.getFragmentView() != null) {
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
            float V1 = nm.V1(0.98f, 1.0f, f2);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f2);
            d6a d6aVar = this.d0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            d6aVar.setVisibility(i2);
        }
        pjf pjfVar = this.e0;
        fo0 fo0Var = this.s;
        if (pjfVar != null) {
            float f3 = 1.0f - fo0Var.e;
            pjfVar.setAlpha(f3);
            pjf pjfVar2 = this.e0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            pjfVar2.setVisibility(i);
        }
        nm4 nm4Var = this.f0;
        if (nm4Var != null) {
            float f4 = fo0Var.e;
            nm4Var.setAlpha(f4);
            nm4 nm4Var2 = this.f0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            nm4Var2.setVisibility(i3);
        }
    }

    public final void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", t9f.h(this.currentAccount).e());
        presentFragment(new yv1(bundle));
    }

    public final void i5(zm3 zm3Var, float f) {
        int i;
        if (this.X != f) {
            this.X = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            zm3Var.a.setViewsOffset(f);
            wm3 wm3Var = zm3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            wm3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > nm.M(90.0f) && !this.Y) {
                rl3 rl3Var = this.I0;
                ValueAnimator valueAnimator = rl3Var.L0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    rl3Var.i(rl3Var.t0, true);
                    this.Y = true;
                    getOrCreateStoryViewer().u(new ok3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        ul3 ul3Var;
        if (!this.o2 && (ul3Var = this.K3) != null && ul3Var.getFragment() != null) {
            return this.K3.getFragment().isLightStatusBar();
        }
        if (so2.h(getThemedColor(yle.X5)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j3(boolean z) {
        int i;
        int i2;
        if (this.G0 != null && this.actionBar != null) {
            int i3 = nm.n;
            int M = nm.M(this.a);
            int i4 = this.t4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.e0 != null) {
                i = nm.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            dn3 dn3Var = this.O1;
            if (dn3Var != null) {
                i2 = (int) dn3Var.c(nm.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            im3 im3Var = this.G0;
            SparseArray sparseArray = im3Var.h;
            im3Var.Z0 = i7;
            im3Var.a1 = i3;
            le8 le8Var = im3Var.e0;
            if (z) {
                le8Var.y1(0, i7, 0, i3);
            } else {
                le8Var.setPadding(0, i7, 0, i3);
            }
            im3Var.S0.j(im3Var.Z0, im3Var.a1, z);
            y6a y6aVar = im3Var.f0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y6aVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = im3Var.Z0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != im3Var.a1) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = im3Var.a1;
                y6aVar.requestLayout();
            }
            l7a.Q(im3Var.l0, im3Var.o0, im3Var.Z0, im3Var.a1, z);
            l7a.Q(im3Var.q0, im3Var.t0, im3Var.Z0, im3Var.a1, z);
            l7a.Q(im3Var.x0, im3Var.A0, im3Var.Z0, im3Var.a1, z);
            rt8 rt8Var = im3Var.v0;
            int i10 = im3Var.Z0;
            int i11 = im3Var.a1;
            rt8Var.setClipToPadding(false);
            l8f l8fVar = rt8Var.c;
            rt8Var.N = z;
            rt8Var.setPadding(0, i10, 0, i11);
            if (z) {
                l8fVar.y1(0, i10, 0, i11);
            } else {
                l8fVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) l8fVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            rt8Var.N = false;
            z5a z5aVar = im3Var.M0;
            if (z5aVar != null) {
                z5aVar.b(im3Var.Z0, im3Var.a1, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof vl4) {
                    ((vl4) view).j(im3Var.Z0, im3Var.a1, z);
                }
            }
            for (int i13 = 0; i13 < im3Var.getChildCount(); i13++) {
                if (im3Var.getChildAt(i13) instanceof vl4) {
                    ((vl4) im3Var.getChildAt(i13)).j(im3Var.Z0, im3Var.a1, z);
                }
            }
        }
    }

    public final void j4(wrb wrbVar, LaunchActivity launchActivity) {
        wrbVar.side_menu_disclaimer_needed = false;
        wrbVar.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, wrbVar, null, true);
        zz6 e0 = zz6.e0(this.currentAccount);
        esb esbVar = e0.b;
        if (esbVar != null) {
            e0.getMessagesStorage().a.b(new ef7(e0, esbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void j5() {
        getContactsController().B();
        kt ktVar = new kt(getParentActivity(), this.currentAccount, getResourceProvider(), new ah3(this, r1, (byte) 3), new fd3(r1, (byte) 6));
        dz0 j = nu8.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = ktVar;
        j.V0 = (byte) 49;
        j.show();
        dz0[] dz0VarArr = {j};
        j.F(yle.b5);
    }

    @Override
    public final e75 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = nm.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(wrb wrbVar, LaunchActivity launchActivity) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = mk7.w1(this.currentAccount).s1(wrbVar.bot_id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new dp0(this, wrbVar, launchActivity, (byte) 22), 66);
    }

    public final boolean k5(defpackage.yi3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.k5(yi3):boolean");
    }

    public boolean l3() {
        if (this.W0 == 10) {
            return true;
        }
        return false;
    }

    public final void l4(wrb wrbVar, LaunchActivity launchActivity) {
        if (!wrbVar.inactive && !wrbVar.side_menu_disclaimer_needed) {
            LaunchActivity.H0(launchActivity, this.currentAccount, wrbVar, null, true);
        } else {
            cc7.S(getParentActivity(), new xi7(this, wrbVar, launchActivity, (byte) 16), null);
        }
    }

    public final void l5(boolean z) {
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
        r7 r7Var = this.q0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        r7 r7Var2 = this.q0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(r7Var2, property, f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new am3(this, z, (byte) 1));
        this.Y3.start();
    }

    public final void m3() {
        if (nm.S1()) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                im3 im3Var = this.G0;
                if (im3Var != null) {
                    im3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
                return;
            }
            return;
        }
        this.a2 = true;
    }

    public final void m4(wrb wrbVar) {
        ny0.l(this.currentAccount, wrbVar.bot_id, null);
    }

    public final void m5() {
        if (!this.E0 && getMessagesController().Q0 && getMessagesController().s3 && this.D0 != null && getMessagesController().V0().isEmpty() && !this.isPaused && getUserConfig().T && !this.inPreviewMode) {
            SharedPreferences g1 = mk7.g1();
            if (!g1.getBoolean("filterhint", false)) {
                g1.edit().putBoolean("filterhint", true).apply();
                nm.i3(new ck3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.r0) {
            aVar.t(true);
            this.v3 = false;
            A5(true, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.n5():void");
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        r6 v = this.actionBar.v(str);
        boolean z = this.a0;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ff0(true));
            ane.s(this.l1, yle.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = yle.t8;
            ane.R(imageView2, yle.d0(getThemedColor(i), 1, -1), null, ane.M(i), getResourceProvider());
            this.l1.setOnClickListener(new hk3(this, (byte) 5));
            v.addView(this.l1, euh.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(nm.o());
        this.m1.setTextColor(getThemedColor(yle.s8));
        NumberTextView numberTextView2 = this.m1;
        if (!this.a0) {
            i2 = 72;
        }
        v.addView(numberTextView2, euh.m(1.0f, 0, -1, i2, 0, 0));
        this.m1.setOnTouchListener(new r52((byte) 3));
        this.p1 = v.f(100, 2131232308, nm.M(48.0f));
        this.q1 = v.f(104, 2131232271, nm.M(48.0f));
        this.r1 = v.f(107, 2131232066, nm.M(48.0f));
        this.o1 = v.g(102, 2131232123, nm.M(48.0f), fj6.M0(2131751521, null));
        r7 g = v.g(0, 2131231253, nm.M(48.0f), fj6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), euh.o(5, -1));
        this.v1 = g.e(105, 2131232066, fj6.M0(2131754125, null));
        this.s1 = g.e(108, 2131232308, fj6.M0(2131751376, null));
        this.t1 = g.e(109, 2131232061, fj6.M0(2131750735, null));
        this.u1 = g.e(110, 2131232344, fj6.M0(2131750633, null));
        this.x1 = g.e(101, 2131232230, fj6.M0(2131748287, null));
        this.w1 = g.e(103, 2131232107, fj6.M0(2131752012, null));
        this.y1 = g.e(106, 2131232082, fj6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new mk3(this, (byte) 1));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        x5(false);
    }

    public final void o4() {
        presentFragment(new PrivacySettingsActivity());
        nm.k3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(2131748961, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(fj6.M0(2131748962, null));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    alertDialog$Builder.j(fj6.M0(2131749192, null), new ik3(this, (byte) 5));
                    showDialog(zeVar, new ek3(this, (byte) 1));
                    this.b4 = str;
                    return;
                }
            }
        }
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
                im3 im3Var = this.G0;
                if (im3Var != null) {
                    im3Var.S();
                    return false;
                }
            }
        } else {
            h16 h16Var = this.P0;
            if (h16Var != null) {
                if (z) {
                    h16Var.v();
                    this.P0 = null;
                    return false;
                }
            } else {
                om3 om3Var = this.D0;
                if (om3Var != null && om3Var.n) {
                    if (z) {
                        om3Var.setIsEditing(false);
                        l5(false);
                        return false;
                    }
                } else {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar != null && aVar.D()) {
                        if (z) {
                            im3 im3Var2 = this.G0;
                            if (im3Var2 != null && im3Var2.getVisibility() == 0) {
                                this.G0.R(false);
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
                        om3 om3Var2 = this.D0;
                        if (om3Var2 != null && om3Var2.getVisibility() == 0 && !this.m3) {
                            om3 om3Var3 = this.D0;
                            if (!om3Var3.T && !this.r3) {
                                ArrayList arrayList = om3Var3.h;
                                if (!arrayList.isEmpty() && om3Var3.P != ((xk4) arrayList.get(0)).a) {
                                    if (z) {
                                        om3 om3Var4 = this.D0;
                                        ArrayList arrayList2 = om3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            om3Var4.i((xk4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        kl3 kl3Var = this.G1;
                        if (kl3Var != null && kl3Var.Z0()) {
                            if (z) {
                                this.G1.Q0(true);
                            }
                        } else {
                            rl3 rl3Var = this.I0;
                            if (rl3Var.S == 0 && rl3Var.W.K0() != 0) {
                                rl3Var.h.E0(0);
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
        ub ubVar;
        om3 om3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                im3 im3Var = this.G0;
                if (im3Var != null) {
                    im3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (om3Var = this.D0) != null && om3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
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
            SharedPreferences g1 = mk7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                mk7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (jx2.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        nm.i3(new ok3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h16 h16Var = this.P0;
        if (h16Var != null) {
            h16Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ze zeVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (zeVar = this.Y1) != null && dialog == zeVar && getParentActivity() != null) {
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
            this.Z1 = mk7.h1().getBoolean("askAboutContacts", true);
            apa.t();
        }
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new zia(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(ex7.r4);
            if (!this.q2) {
                this.O3.d(ex7.R4);
                this.O3.d(ex7.J4);
                this.O3.b(ex7.S2);
                this.O3.b(ex7.f2);
            }
            zia ziaVar = this.O3;
            ziaVar.b(ex7.r);
            ziaVar.b(ex7.P2);
            ziaVar.b(ex7.Q2);
            ziaVar.b(ex7.R2);
            ziaVar.b(2);
            ziaVar.b(ex7.a0);
            ziaVar.b(ex7.N);
            ziaVar.b(ex7.J2);
            ziaVar.b(ex7.j0);
            ziaVar.b(ex7.h0);
            ziaVar.b(ex7.I);
            ziaVar.b(ex7.J);
            ziaVar.b(ex7.L);
            ziaVar.b(ex7.R0);
            ziaVar.b(ex7.u0);
            ziaVar.b(ex7.z5);
            ziaVar.b(ex7.U0);
            ziaVar.b(ex7.V1);
            ziaVar.b(ex7.k5);
            ziaVar.b(ex7.L2);
            ziaVar.b(ex7.f0);
            ziaVar.b(ex7.u1);
            ziaVar.b(ex7.h5);
            ziaVar.b(ex7.i5);
            ziaVar.b(ex7.M);
            ziaVar.b(ex7.v5);
            ziaVar.b(ex7.o5);
            this.O3.d(ex7.p0);
        }
        zia ziaVar2 = this.O3;
        ziaVar2.b(ex7.v);
        ziaVar2.b(ex7.b5);
        ziaVar2.b(ex7.j5);
        ziaVar2.b(ex7.V);
        ziaVar2.b(ex7.U4);
        ziaVar2.b(ex7.C5);
        ziaVar2.b(ex7.E5);
        ziaVar2.b(ex7.c3);
        ziaVar2.b(ex7.g3);
        ziaVar2.b(ex7.p5);
        ziaVar2.b(ex7.E3);
        ziaVar2.b(ex7.G3);
        ziaVar2.b(ex7.b6);
        ziaVar2.b(ex7.c6);
        ziaVar2.b(ex7.W3);
        ziaVar2.b(ex7.X3);
        if (this.W0 == 0) {
            this.O3.b(ex7.I5);
            this.O3.b(ex7.R1);
        }
        F4(getAccountInstance());
        xfb S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new r0e((byte) 7), new afb(S1, (byte) 4));
            }
        }
        getMessagesController().m3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            eb3 eb3Var = this.a4;
            if (eb3Var.getParent() != null) {
                ((ViewGroup) eb3Var.getParent()).removeView(eb3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            xfb S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            n3a J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().h3(0, this.d3, true);
        }
        ml0 a = ml0.a(this.currentAccount);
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
                boolean z2 = z21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new cnd((byte) 22), new fg(a, (byte) 3));
            }
        }
        if (this.a0) {
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        this.r4 = i;
        if (this.a0) {
            i2 = nm.M(64.0f);
        }
        this.s4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        nm.r(this.W3);
        nm.r(this.T3);
        this.S3.w();
        super.onFragmentDestroy();
        zia ziaVar = this.O3;
        if (ziaVar != null) {
            ziaVar.a();
            this.O3 = null;
        }
        kl3 kl3Var = this.G1;
        if (kl3Var != null) {
            kl3Var.m1();
        }
        voa voaVar = this.L2;
        if (voaVar != null) {
            voaVar.j();
        }
        ah3 ah3Var = this.M2;
        if (ah3Var != null) {
            nm.r(ah3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = au1.m1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            kl3 kl3Var = this.G1;
            int i = 0;
            if (kl3Var != null && kl3Var.Z0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    zm3[] zm3VarArr = this.i0;
                    if (i >= zm3VarArr.length) {
                        break;
                    }
                    zm3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(0.0f);
                    o41 o41Var = this.t3;
                    if (o41Var != null) {
                        o41Var.l();
                    }
                }
                im3 im3Var = this.G0;
                if (im3Var != null) {
                    im3Var.setTranslationY(this.M0);
                    return;
                }
                return;
            }
            while (true) {
                zm3[] zm3VarArr2 = this.i0;
                if (i >= zm3VarArr2.length) {
                    break;
                }
                zm3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(f);
                o41 o41Var2 = this.t3;
                if (o41Var2 != null) {
                    o41Var2.l();
                }
            }
            im3 im3Var2 = this.G0;
            if (im3Var2 != null) {
                im3Var2.setTranslationY(this.N0 + this.M0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        nm.r(this.T3);
        this.S3.w();
        o41 o41Var = this.W;
        if (o41Var != null) {
            o41Var.b();
            this.W = null;
        }
        ul3 ul3Var = this.K3;
        if (ul3Var != null) {
            ul3Var.r = true;
            bm3 bm3Var = ul3Var.a;
            if (bm3Var != null) {
                bm3Var.onPause();
            }
        }
        h16 h16Var = this.P0;
        if (h16Var != null) {
            h16Var.v();
        }
        kl3 kl3Var = this.G1;
        if (kl3Var != null) {
            kl3Var.o1();
        }
        int i = 0;
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.i0 == null) {
            return;
        }
        while (true) {
            zm3[] zm3VarArr = this.i0;
            if (i < zm3VarArr.length) {
                zm3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        dd0 dd0Var;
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
                                dz7.n(this.currentAccount).Y();
                                break;
                            } else {
                                oy7.z0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                zt5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                nm.h3(new ok3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = mk7.h1().edit();
                                this.Z1 = false;
                                edit.putBoolean("askAboutContacts", false).commit();
                                break;
                            }
                    }
                }
            }
            if (this.E0) {
                this.E0 = false;
                m5();
            }
        } else if (i == 4) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (dd0Var = FilesMigrationService.e) != null) {
                dd0Var.z0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        an3 an3Var;
        zm3 zm3Var;
        hl3 hl3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        e7a e7aVar;
        ub ubVar;
        super.onResume();
        E4();
        rl3 rl3Var = this.I0;
        char c = 0;
        if (rl3Var != null) {
            ArrayList arrayList = rl3Var.y;
            xfb xfbVar = rl3Var.s;
            xfbVar.l(xfbVar.g);
            xfbVar.l(xfbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                flc x = xfbVar.x(((xj3) arrayList.get(i)).c);
                if (x != null) {
                    xfbVar.Z(x);
                }
            }
        }
        ul3 ul3Var = this.K3;
        if (ul3Var != null) {
            ul3Var.r = false;
            bm3 bm3Var = ul3Var.a;
            if (bm3Var != null) {
                bm3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i2 >= zm3VarArr.length) {
                    break;
                }
                zm3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().m5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    zm3[] zm3VarArr2 = this.i0;
                    if (i3 >= zm3VarArr2.length) {
                        break;
                    }
                    zm3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        kl3 kl3Var = this.G1;
        if (kl3Var != null) {
            kl3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        im3 im3Var = this.G0;
        if (im3Var != null && (e7aVar = im3Var.h0) != null) {
            e7aVar.f();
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
                if ((i4 <= 28 || z21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                an3Var = this;
                tw2 tw2Var = new tw2(an3Var, z4, z2, z3, parentActivity);
                if (an3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                nm.i3(tw2Var, j);
            } else {
                an3Var = this;
            }
        } else {
            an3Var = this;
            if (!an3Var.q2 && an3Var.b3 == 0 && an3Var.d3 == 0 && n6i.b() && !n6i.a()) {
                if (an3Var.getParentActivity() != null) {
                    if (!mk7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(an3Var.getParentActivity());
                        int i5 = yle.F5;
                        alertDialog$Builder.l(2131624136, 72, an3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, an3Var.getResourceProvider());
                        String M0 = fj6.M0(2131746830, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        alertDialog$Builder.j(fj6.M0(2131746832, null), new ik3(an3Var, (byte) 8));
                        alertDialog$Builder.g(fj6.M0(2131751695, null), new ic3((byte) 22));
                        an3Var.showDialog(zeVar);
                    }
                } else {
                    return;
                }
            } else if (an3Var.b3 == 0 && an3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (an3Var.getParentActivity() != null) {
                    if (!mk7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(an3Var.getParentActivity());
                        int i6 = yle.F5;
                        alertDialog$Builder2.l(2131624136, 72, an3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, an3Var.getResourceProvider());
                        String M02 = fj6.M0(2131746846, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.X = M02;
                        alertDialog$Builder2.j(fj6.M0(2131746832, null), new ik3(an3Var, (byte) 9));
                        alertDialog$Builder2.g(fj6.M0(2131751695, null), new ic3((byte) 23));
                        an3Var.showDialog(zeVar2);
                    }
                } else {
                    return;
                }
            }
        }
        an3Var.m5();
        if (an3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                zm3[] zm3VarArr3 = an3Var.i0;
                if (i7 >= zm3VarArr3.length) {
                    break;
                }
                zm3 zm3Var2 = zm3VarArr3[i7];
                if (zm3Var2.s == 0 && zm3Var2.w == 2 && zm3Var2.c.K0() == 0 && an3Var.F3()) {
                    an3Var.i0[i7].c.g1(1, (int) an3Var.R);
                }
                zm3[] zm3VarArr4 = an3Var.i0;
                if (i7 == 0) {
                    zm3VarArr4[i7].d.getClass();
                } else {
                    zm3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        an3Var.o5();
        an3Var.setBulletinDelegate(new tz(an3Var, (byte) 10));
        if (an3Var.v3) {
            nm.a3(an3Var.getParentActivity(), an3Var.classGuid);
        }
        an3Var.O5(0, false);
        an3Var.E5(false, true);
        an3Var.M5(false);
        an3Var.U2();
        an3Var.e3();
        if (an3Var.D0 != null && (zm3Var = an3Var.i0[0]) != null && (hl3Var = zm3Var.d) != null) {
            int i8 = hl3Var.h;
            if (i8 == 7 || i8 == 8) {
                sj7[] sj7VarArr = an3Var.getMessagesController().Q;
                if (i8 != 7) {
                    c = 1;
                }
                sj7 sj7Var = sj7VarArr[c];
                if (sj7Var != null) {
                    an3Var.D0.k(sj7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (apa.o() <= 0) {
            boolean z2 = z21.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(yle.X5));
            O2();
            z5();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ub ubVar;
        an3 an3Var;
        ul3 ul3Var = this.K3;
        if (ul3Var != null && ul3Var.c()) {
            this.K3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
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
        if (!z && (an3Var = this.c3) != null) {
            an3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ul3 ul3Var = this.K3;
        if (ul3Var != null && ul3Var.c()) {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            ub ubVar = this.O0;
            if (ubVar != null && ubVar.getVisibility() == 0) {
                ub ubVar2 = this.O0;
                if (z) {
                    ubVar2.setAlpha(1.0f - f);
                } else {
                    ubVar2.setAlpha(f);
                }
            }
        }
        e3();
    }

    public final void p3() {
        int i;
        im3 im3Var = this.G0;
        if ((im3Var != null && im3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.s2 != null) {
            i = 2;
        } else if (!this.q2) {
            i = 1;
        } else {
            i = 0;
        }
        im3 im3Var2 = new im3(this, getParentActivity(), this, i, this.W0, this.b3, this.d3, new hm3(this));
        this.G0 = im3Var2;
        this.glassEngine.c(im3Var2);
        ((tm3) this.fragmentView).addView(this.G0, this.F0);
        im3 im3Var3 = this.G0;
        im3Var3.h0.Y = new el3(this);
        im3Var3.o0.setOnItemClickListener(new ik3(this, (byte) 0));
        this.G0.t0.setOnItemClickListener(new ik3(this, (byte) 1));
        this.G0.A0.setOnItemClickListener(new jk3(this, (byte) 0));
        this.G0.t0.setOnItemLongClickListener(new ik3(this, (byte) 2));
        this.G0.e0.setOnItemClickListener(new ik3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new ll3(this));
        this.G0.setFilteredSearchViewDelegate(new ik3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        csg.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void p5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.p5(long, android.view.View):void");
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
        h5(1.0f);
    }

    @Override
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.i0 != null) {
            int i = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i >= zm3VarArr.length) {
                    break;
                }
                zm3VarArr[i].d.getClass();
                i++;
            }
        }
        an5 an5Var = this.t0;
        if (an5Var != null) {
            an5Var.f(true);
        }
        an5 an5Var2 = this.u0;
        if (an5Var2 != null) {
            an5Var2.f(true);
        }
        o41.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new pt1(this, parentActivity, (byte) 1);
                FrameLayout.LayoutParams d = euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.B0 + 1;
                this.B0 = i2;
                ((tm3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void q4() {
        PasskeysActivity.n0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        String str;
        o41 K;
        int i = -this.Q3;
        this.Q3 = i;
        nm.F3(i, view, null);
        oy0.APP_ERROR.a();
        if (j >= 0) {
            str = faf.r(mk7.w1(this.currentAccount).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().R3()) {
            K = v41.b0(this).Q(2131624228, 36, nm.X2(fj6.a0(null, null, 2131743175, str)));
        } else {
            K = v41.b0(this).K(2131624228, nm.X2(fj6.a0(null, null, 2131743175, str)), fj6.M0(2131743174, null), new ok3(this, (byte) 3));
        }
        K.j();
    }

    public final void r3(final long j, final long j2, boolean z, final xxe xxeVar) {
        bxb bxbVar;
        k2d k2dVar;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic g;
        if (R2(j)) {
            int i = this.W0;
            if (i != 11 && i != 12 && i != 13) {
                if (z && ((this.k2 != null && this.l2 != null) || this.m2 != null)) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        if (gj3.B(j)) {
                            k2d b2 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (b2 != null) {
                                M0 = fj6.M0(2131745119, null);
                                b0 = fj6.b0(this.k2, faf.r(b2));
                                M02 = fj6.M0(2131745163, null);
                            } else {
                                return;
                            }
                        } else if (gj3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = fj6.M0(2131745119, null);
                                b0 = fj6.b0(this.l2, fj6.M0(2131745430, null));
                                M02 = fj6.M0(2131745163, null);
                            } else {
                                k2d b22 = getMessagesController().b2(Long.valueOf(j));
                                if (b22 != null && this.k2 != null) {
                                    M0 = fj6.M0(2131745119, null);
                                    b0 = fj6.b0(this.k2, faf.r(b22));
                                    M02 = fj6.M0(2131745163, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            bxb O0 = getMessagesController().O0(Long.valueOf(-j));
                            if (O0 != null) {
                                String str = O0.title;
                                if (j2 != 0 && (g = getMessagesController().m4.g(O0.id, j2)) != null) {
                                    str = ((Object) str) + " " + g.title;
                                }
                                if (this.m2 != null) {
                                    M0 = fj6.M0(2131754359, null);
                                    b0 = fj6.b0(this.m2, str);
                                    M02 = fj6.M0(2131754479, null);
                                } else {
                                    M0 = fj6.M0(2131745119, null);
                                    b0 = fj6.b0(this.l2, str);
                                    M02 = fj6.M0(2131745163, null);
                                }
                            } else {
                                return;
                            }
                        }
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = nm.X2(b0);
                        alertDialog$Builder.j(M02, new re() {
                            @Override
                            public final void u(ze zeVar2, int i2) {
                                an3.this.r3(j, j2, false, xxeVar);
                            }
                        });
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        if (showDialog(zeVar) == null) {
                            zeVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable og2Var = new og2(this, j, new p50(this, j, j2, xxeVar, (byte) 2), (byte) 22);
                    if (j < 0) {
                        u5(getMessagesController().O0(Long.valueOf(-j)), og2Var, null);
                        return;
                    }
                    k2d b23 = getMessagesController().b2(Long.valueOf(j));
                    k2d b24 = getMessagesController().b2(Long.valueOf(this.L));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = fj6.a0(null, null, 2131754027, faf.k(b23, true), faf.k(b24, true));
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = a0;
                    zeVar2.X = TextUtils.concat(nm.X2(fj6.a0(null, null, 2131754028, faf.k(b23, true), faf.k(b24, true))));
                    alertDialog$Builder2.j(fj6.a0("Send", null, 2131745163, new Object[0]), new ao2(og2Var, (byte) 24));
                    alertDialog$Builder2.g(fj6.a0("Cancel", null, 2131752532, new Object[0]), new xha((byte) 7));
                    showDialog(zeVar2);
                    return;
                } else if (this.H2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bn7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, xxeVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (gj3.D(j)) {
                k2d b25 = getMessagesController().b2(Long.valueOf(j));
                if (!b25.mutual_contact) {
                    UndoView D3 = D3();
                    if (D3 != null) {
                        D3.j(45, j, null);
                        return;
                    }
                    return;
                }
                k2dVar = b25;
                bxbVar = null;
            } else {
                bxb O02 = getMessagesController().O0(Long.valueOf(-j));
                if (qe2.N(O02) && qe2.w(1, O02)) {
                    bxbVar = O02;
                    k2dVar = null;
                } else {
                    UndoView D32 = D3();
                    if (D32 != null) {
                        D32.j(46, j, null);
                        return;
                    }
                    return;
                }
            }
            ze zeVar3 = new ze(3, null, getParentActivity());
            ?? tLMethod = new TLMethod();
            tLMethod.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequest(tLMethod, new zk3(this, zeVar3, k2dVar, bxbVar, j, (nyd) tLMethod));
            try {
                zeVar3.r(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void r4() {
        mk7.w1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 != null && this.R3 != z) {
            this.R3 = z;
            int i = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i < zm3VarArr.length) {
                    if (z) {
                        zm3VarArr[i].a.setScrollbarFadingEnabled(false);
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

    public final void s3(Canvas canvas, int i) {
        lr5 lr5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (lr5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) lr5Var).o(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void s4() {
        mk7.w1(this.currentAccount).A4(0L, "PREMIUM_GRACE");
        y5();
    }

    public final void s5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.s5(boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            if (this.K0 && !z) {
                rl3Var.setVisibility(0);
            } else {
                rl3Var.setVisibility(8);
            }
        }
        D5(true);
        y5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final void t3(long j, boolean z) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i < zm3VarArr.length) {
                    int childCount = zm3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.i0[i].a.getChildAt(i2);
                            if (childAt instanceof yi3) {
                                yi3 yi3Var = (yi3) childAt;
                                if (yi3Var.getDialogId() == j) {
                                    yi3Var.c0(z, true);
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

    public final void t4(nlc nlcVar) {
        mk7.w1(this.currentAccount).A4(0L, nlcVar.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        Long l;
        if (this.Q0 == null && !apa.v) {
            if (!this.O || this.I0.g()) {
                hba[] hbaVarArr = new hba[1];
                k2d f = t9f.h(t9f.w0).f();
                bwa titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.I3.f();
                    Drawable drawable = this.I3.f[0];
                    Rect rect = nm.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - nm.M(16.0f);
                    i = nm.M(4.0f) + (rect.centerX() - nm.M(16.0f));
                    lo loVar = this.J3;
                    if (loVar != null) {
                        loVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                vl3 vl3Var = new vl3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), hbaVarArr);
                if (f != null && gj3.g(f.emoji_status) > 0) {
                    vl3Var.setExpireDateHint(gj3.g(f.emoji_status));
                }
                Long l2 = this.G3;
                if (l2 != null) {
                    vl3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.I3.f[0];
                    if (drawable2 instanceof cn) {
                        l = Long.valueOf(((cn) drawable2).h());
                    } else {
                        l = null;
                    }
                    vl3Var.setSelected(l);
                }
                vl3Var.setSaveState(1);
                vl3Var.x(this.I3, titleTextView);
                wl3 wl3Var = new wl3(this, vl3Var);
                this.Q0 = wl3Var;
                hbaVarArr[0] = wl3Var;
                wl3Var.showAsDropDown(this.actionBar, nm.M(16.0f), i2, 48);
                hbaVarArr[0].a();
            }
        }
    }

    public final void u4() {
        mk7.w1(this.currentAccount).A4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        y5();
    }

    public final void u5(defpackage.bxb r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.u5(bxb, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final java.util.ArrayList v3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.v3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void v4(zzf zzfVar) {
        ArrayList arrayList = (ArrayList) zzfVar.d;
        if (arrayList.size() == 1) {
            x45 x45Var = new x45(getParentActivity(), this.currentAccount, ((k2d) arrayList.get(0)).id, null, null);
            x45Var.W0(true);
            showDialog(x45Var);
            return;
        }
        a45.c1(false, zzfVar);
    }

    public final void v5(boolean z) {
        zm3[] zm3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            zm3VarArr = this.i0;
            if (i2 >= zm3VarArr.length) {
                break;
            }
            zm3VarArr[i2].a.I0();
            i2++;
        }
        if (z && zm3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = zm3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().V0().size()) {
            sj7 sj7Var = (sj7) getMessagesController().V0().get(this.i0[c].h);
            boolean d = sj7Var.d();
            zm3[] zm3VarArr2 = this.i0;
            if (d) {
                zm3 zm3Var = zm3VarArr2[c];
                zm3Var.s = this.W0;
                wm3 wm3Var = zm3Var.a;
                int i4 = wm3.F3;
                wm3Var.M1();
            } else {
                if (zm3VarArr2[c ^ 1].s == 7) {
                    zm3VarArr2[c].s = 8;
                } else {
                    zm3VarArr2[c].s = 7;
                }
                zm3VarArr2[c].a.setScrollEnabled(true);
                mk7 messagesController = getMessagesController();
                if (this.i0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                sj7[] sj7VarArr = messagesController.Q;
                sj7 sj7Var2 = sj7VarArr[c2];
                if (sj7Var2 != sj7Var) {
                    sj7VarArr[c2] = sj7Var;
                    int i5 = c2 ^ 1;
                    if (sj7VarArr[i5] == sj7Var) {
                        sj7VarArr[i5] = null;
                    }
                    if (sj7VarArr[c2] == null) {
                        if (sj7Var2 != null) {
                            sj7Var2.k.clear();
                            sj7Var2.l.clear();
                        }
                    } else {
                        messagesController.m5(null);
                    }
                }
            }
            zm3[] zm3VarArr3 = this.i0;
            if (zm3VarArr3.length > 1) {
                zm3VarArr3[1].I = sj7Var.p;
            }
            zm3 zm3Var2 = zm3VarArr3[c];
            hl3 hl3Var = zm3Var2.d;
            hl3Var.h = zm3Var2.s;
            hl3Var.f();
            zm3 zm3Var3 = this.i0[c];
            dl3 dl3Var = zm3Var3.c;
            if (zm3Var3.s == 0 && F3() && this.i0[c].w == 2) {
                i = 1;
            }
            dl3Var.g1(i, (int) this.R);
            T2(this.i0[c]);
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
        ml0 a = ml0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        zzf zzfVar = a.c;
        if (zzfVar != null && !set.contains((String) zzfVar.b)) {
            set.add((String) a.c.b);
            SharedPreferences.Editor edit = mk7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ex7.f(i).k(ex7.p5, new Object[0]);
        }
        mk7.w1(this.currentAccount).A4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        o41 G = v41.b0(this).G(2131624048, 4, fj6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void w5() {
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
        d6a d6aVar = this.d0;
        if (d6aVar != null && d6aVar.getVisibility() != 8) {
            f = this.d0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.O) {
            f2 = nm.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.O;
        float f11 = this.R;
        float f12 = this.C1;
        if (z) {
            f3 = (f * f12) + sh4.z(1.0f, f12, f2, f11);
            f4 = this.C3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.C3;
        }
        float f13 = f3 + f4 + this.X;
        nm3 nm3Var = this.b0;
        if (nm3Var != null && nm3Var.getVisibility() == 0) {
            f5 = this.b0.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = nm.M(4.0f) * f5;
        om3 om3Var = this.D0;
        if (om3Var != null) {
            om3Var.setTranslationY(f13 - M);
            f7 = this.D0.getAlpha();
            f8 = (this.D0.getUnreadOnlyBannerHeight() + nm.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        dn3 dn3Var = this.O1;
        if (dn3Var != null) {
            float f14 = f6 - M;
            int i2 = -nm.M(3.0f);
            if (this.e0 == null) {
                i = nm.M(44.0f);
            } else {
                i = 0;
            }
            dn3Var.setTranslationY(nm.V1(f14, i2 - i, this.b.e));
            f9 = this.O1.getMetadata().c.a;
            f10 = this.O1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        cn3 cn3Var = this.P1;
        if (cn3Var != null) {
            cn3Var.setTranslationY(f13 - M);
            float Y1 = nm.Y1(Math.min(f9, f7), nm.M(7.0f), nm.M(50.0f));
            cn3 cn3Var2 = this.P1;
            float min = Math.min(nm.M(40.0f), (f10 + f8) - Y1);
            Matrix matrix = cn3Var2.b;
            if (cn3Var2.e != Y1 || cn3Var2.f != min) {
                cn3Var2.e = Y1;
                cn3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = cn3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                cn3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f7, f9));
        }
    }

    public final int x3() {
        if (this.O) {
            return nm.M(48.0f) + nm.M(81.0f);
        }
        return nm.M(48.0f);
    }

    public final void x4(TLObject tLObject, l2d l2dVar, osb osbVar, TLRPC.TL_error tL_error) {
        String str;
        if (mob.d(psb.boolTrue, tLObject)) {
            o41 I = v41.b0(this).I(2131624048, fj6.M0(2131746389, null), fj6.M0(2131746388, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (l2dVar != null) {
            int i = l2dVar.flags2;
            if (osbVar == null) {
                l2dVar.flags2 = i & (-33);
            } else {
                l2dVar.flags2 = i | 32;
            }
            l2dVar.birthday = osbVar;
            getMessagesStorage().r2(l2dVar, false);
        }
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = fj6.M0(2131746385, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131746386, null);
                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                showDialog(zeVar);
                return;
            }
            return;
        }
        eu2.v(null, 2131743294, v41.b0(this), 2131624012, 36);
    }

    public final void x5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.x5(boolean):void");
    }

    @Override
    public final void y() {
        Z4(true, true);
    }

    public final int y3() {
        if (this.O) {
            return nm.M(81.0f);
        }
        return 0;
    }

    public final void y4(osb osbVar) {
        osb osbVar2;
        ?? tLMethod = new TLMethod();
        tLMethod.birthday = osbVar;
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            osbVar2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = osbVar;
        } else {
            osbVar2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(tLMethod, new dp0(this, c2, osbVar2, (byte) 21), 1024);
        mk7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        y5();
    }

    public final void y5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.y5():void");
    }

    public final sj7 z3(zm3 zm3Var) {
        char c;
        if (zm3Var != null) {
            int i = zm3Var.s;
            if (i == 7 || i == 8) {
                sj7[] sj7VarArr = getMessagesController().Q;
                if (zm3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return sj7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void z4() {
        mk7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        y5();
        o41 K = v41.b0(this).K(2131623982, fj6.M0(2131753668, null), fj6.M0(2131745018, null), new ck3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        le8 le8Var;
        wm3 wm3Var;
        boolean z;
        int i;
        try {
            kl3 kl3Var = this.G1;
            if (kl3Var != null && kl3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(yle.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(yle.s8));
            }
            om3 om3Var = this.D0;
            int i2 = 0;
            if (om3Var != null && (om3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null && aVar.D()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.D0.getSelectorDrawable();
                if (z) {
                    i = yle.pi;
                } else {
                    i = yle.E8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.Q(getThemedColor(yle.K8), false);
                    this.actionBar.Q(getThemedColor(yle.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(yle.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    zm3[] zm3VarArr = this.i0;
                    if (i2 >= zm3VarArr.length) {
                        break;
                    }
                    zm3 zm3Var = zm3VarArr[i2];
                    if (zm3Var != null && (wm3Var = zm3Var.a) != null) {
                        wm3Var.setGlowColor(getThemedColor(yle.X5));
                    }
                    i2++;
                }
            }
            im3 im3Var = this.G0;
            if (im3Var != null && (le8Var = im3Var.e0) != null) {
                le8Var.setGlowColor(getThemedColor(yle.X5));
            }
            ml3 ml3Var = this.H1;
            if (ml3Var != null) {
                ml3Var.setScrimViewBackgroundColor(getThemedColor(yle.X5));
            }
            an5 an5Var = this.t0;
            if (an5Var != null) {
                an5Var.i(getThemedColor(yle.oj));
            }
            an5 an5Var2 = this.u0;
            if (an5Var2 != null) {
                an5Var2.i(getThemedColor(yle.oj));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void L() {
    }
}
