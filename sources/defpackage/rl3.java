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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stories;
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
public class rl3 extends e implements zr7, vn4, sa4, dn6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final wh3 G4 = new wh3((byte) 1);
    public static float H4;
    public fl3 A0;
    public ob2 A1;
    public boolean A2;
    public float A3;
    public final RectF A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public int C4;
    public yk3 D0;
    public zj3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public loa E0;
    public bk3 E1;
    public ll3 E2;
    public Drawable E3;
    public boolean F;
    public gk3 F0;
    public r7 F1;
    public ArrayList F2;
    public bm F3;
    public boolean G;
    public sl3 G0;
    public final TextPaint G1;
    public String G2;
    public ln G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public xj3 H1;
    public CharSequence H2;
    public jk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public gka I2;
    public final yj3 I3;
    public ValueAnimator J;
    public float J0;
    public xj3 J1;
    public ui3 J2;
    public final yj3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public zo3 K3;
    public boolean L;
    public tb L0;
    public ul3 L1;
    public boolean L2;
    public gea L3;
    public boolean M;
    public by5 M0;
    public tl3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public lk3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public qm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public wec P1;
    public int P2;
    public final gea P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final aj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public aq2 S1;
    public int S2;
    public boolean S3;
    public t31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final aj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public pd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public pz7 X0;
    public boolean X1;
    public boolean X2;
    public cb3 X3;
    public el3 Y;
    public mh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public c2a Z;
    public mh3 Z0;
    public TLObject Z1;
    public rl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public o1a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final cn0 b;
    public uoc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final cn0 c;
    public lk4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final cn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public af0 d3;
    public float d4;
    public final cn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public oc0 e3;
    public boolean e4;
    public final cn0 f;
    public ql3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public de0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final cn0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public sr5 h4;
    public ps3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public r7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public t31 k4;
    public r7 l0;
    public r7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public r7 m0;
    public r7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final cn0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public l29 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public ek5 q0;
    public a8 q1;
    public String q2;
    public t31 q3;
    public final us3 q4;
    public final cn0 r;
    public ek5 r0;
    public a8 r1;
    public final nj7 r2;
    public final bo r3;
    public final a35 r4;
    public final cn0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final a35 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final x25 t4;
    public qs4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final im0 u4;
    public qs4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final im0 v4;
    public final n9d w;
    public a61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final im0 w4;
    public boolean x;
    public k02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final im0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public ij3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public rl3(Bundle bundle) {
        super(bundle);
        byte b;
        im0 im0Var;
        im0 im0Var2;
        im0 im0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        j63 j63Var = j63.h;
        this.b = new cn0(1, this, j63Var, 350L, false);
        this.c = new cn0(2, this, j63Var, 350L, false);
        this.d = new cn0(3, this, j63Var, 350L, false);
        this.e = new cn0(4, this, j63Var, 350L, false);
        this.f = new cn0(5, this, j63Var, 350L, false);
        this.h = new cn0(6, this, j63Var, 350L, false);
        this.n = new cn0(7, this, j63Var, 350L, false);
        this.r = new cn0(8, this, j63Var, 350L, false);
        this.s = new cn0(9, this, j63Var, 350L, false);
        this.w = new n9d(new aj3(this, (byte) 7));
        this.y = -1;
        this.G = true;
        this.L = false;
        this.M = false;
        this.N = false;
        this.R = true;
        this.d0 = 1.0f;
        this.z0 = new UndoView[2];
        this.c1 = new ArrayList();
        this.h1 = new Paint();
        this.k1 = new ArrayList();
        new Paint(1);
        this.G1 = new TextPaint(1);
        this.W1 = true;
        this.e2 = true;
        this.k2 = true;
        this.r2 = new Object();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new bo((int[]) null);
        this.I3 = new yj3(this, (byte) 0);
        this.J3 = new yj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = vc4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        xt3 xt3Var = new xt3((byte) 23);
        fe feVar = new fe(i2, (byte) 5);
        ?? obj = new Object();
        obj.d = new LinkedHashMap();
        obj.a = xt3Var;
        obj.b = (HashSet) hashMap.get(Integer.valueOf(i2));
        obj.c = feVar;
        this.P3 = obj;
        this.Q3 = new aj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new aj3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.z4 = arrayList;
        RectF rectF = new RectF();
        this.A4 = rectF;
        RectF rectF2 = new RectF();
        this.B4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        x25 d = this.glassEngine.d(new wi3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            us3 us3Var = new us3(false);
            this.q4 = us3Var;
            a35 a35Var = new a35(d);
            this.s4 = a35Var;
            a35Var.f = d;
            a35Var.d = us3Var;
            a35Var.e = -2;
            a35 a35Var2 = new a35(null);
            this.r4 = a35Var2;
            a35Var2.f = d;
            a35Var2.d = us3Var;
            a35Var2.e = -3;
            im0Var2 = new im0(a35Var, a35Var, a35Var);
            this.w4 = im0Var2;
            im0Var2.k = true;
            if (fc6.e(262144)) {
                M = ol.M(8.0f);
            } else {
                M = ol.M(48.0f);
            }
            im0Var2.d = M;
            im0Var2.e = M;
            im0Var = new im0(a35Var2, a35Var2, a35Var2);
            this.u4 = im0Var;
            im0Var.k = true;
            int M2 = ol.M(48.0f);
            im0Var.d = M2;
            im0Var.e = M2;
            im0Var3 = new im0(a35Var2, a35Var2, a35Var2);
            this.v4 = im0Var3;
        } else {
            this.q4 = null;
            this.r4 = null;
            this.s4 = null;
            im0Var = new im0(d, d, d);
            this.u4 = im0Var;
            im0Var2 = new im0(d, d, d);
            this.w4 = im0Var2;
            im0Var3 = new im0(d, d, d);
            this.v4 = im0Var3;
        }
        im0 im0Var4 = new im0(d, d, d);
        this.x4 = im0Var4;
        d25 d25Var = this.glassEngine;
        im0Var2.j = d25Var;
        im0Var.j = d25Var;
        im0Var3.j = d25Var;
        im0Var4.j = d25Var;
    }

    public static void C3(bw1 bw1Var, s87 s87Var) {
        CharSequence charSequence;
        if (s87Var != null && s87Var.r2()) {
            try {
                if (!TextUtils.isEmpty(s87Var.z)) {
                    charSequence = s87Var.z;
                } else {
                    charSequence = s87Var.v;
                }
                CharSequence w1 = ol.w1(charSequence, s87Var.a2, null);
                if (w1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) w1;
                    zq4[] zq4VarArr = (zq4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zq4.class);
                    if (zq4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(zq4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(zq4VarArr[0]);
                        for (int i = 1; i < zq4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(zq4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(zq4VarArr[i]);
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
                        bw1Var.Lb(s87Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    public static mh3 n3(ql3 ql3Var) {
        nl3 nl3Var = ql3Var.a;
        for (int i = 0; i < nl3Var.getChildCount(); i++) {
            View childAt = nl3Var.getChildAt(i);
            if (childAt instanceof mh3) {
                mh3 mh3Var = (mh3) childAt;
                if (mh3Var.Y()) {
                    return mh3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = F4;
        if (!zArr[i]) {
            yg7 s1 = yg7.s1(i);
            if (s1.k2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = yg7.s1(s1.currentAccount).X3;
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
                s1.k2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                    if (i2 == 0) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                    } else if (i2 == 1) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                    } else {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                    }
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new dc7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new jb7(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.l2) {
                s1.l2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new jb7(s1, (byte) 13));
            }
            s1.c3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.u3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.u3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new jb7(s1, (byte) 5));
            }
            s1.n3(0, xgc.h(i).f(), false);
            ix2.r(i).f();
            gw6.d0(i).w(false);
            ol.e3(new bf3(k5Var, (byte) 3), 200L);
            Iterator it = s1.z3.iterator();
            while (it.hasNext()) {
                gw6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    @Override
    public final a35 A() {
        return this.s4;
    }

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().u2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof mh3) {
                ((mh3) view).e0(false, true);
            } else if (view instanceof k09) {
                ((k09) view).x(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof mh3) {
            ((mh3) view).e0(true, true);
        } else if (view instanceof k09) {
            ((k09) view).x(true, true);
        }
        return true;
    }

    public final void A3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.A();
        this.K2.clear();
        de0 de0Var = this.g1;
        if (de0Var != null) {
            de0Var.c(true, 0.0f);
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            fl3Var.c(wtb.K8, wtb.I8, wtb.J8, wtb.L8, wtb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        W4(-q3());
        int i2 = 0;
        while (true) {
            ql3[] ql3VarArr = this.f0;
            if (i2 >= ql3VarArr.length) {
                break;
            }
            ql3 ql3Var = ql3VarArr[i2];
            if (ql3Var != null) {
                ql3Var.a.M0(true);
            }
            i2++;
        }
        if (this.L) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, ol.M(i + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new ej3(this, max, (byte) 1));
        this.x3.addListener(new sk3(this, max, (byte) 0));
        this.x3.setInterpolator(j63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                eg7 eg7Var = (eg7) arrayList.get(i3);
                gi4.z0(eg7Var, eg7Var.g, eg7Var.b, eg7Var.c, eg7Var.n, eg7Var.m, eg7Var.h, eg7Var.i, eg7Var.j, false, false, true, true, false, this, null);
                i3++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().w4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        p5(true);
        if (this.f0 != null) {
            int i4 = z2;
            while (true) {
                ql3[] ql3VarArr2 = this.f0;
                if (i4 >= ql3VarArr2.length) {
                    break;
                }
                ql3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = yg7.s5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        G5(196608 | i6, true);
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !lhc.B(user) && !lhc.z(user)) {
            Boolean bool = tL_requestPeerTypeUser.bot;
            if (bool == null || bool.booleanValue() == user.bot) {
                Boolean bool2 = tL_requestPeerTypeUser.premium;
                if (bool2 == null || bool2.booleanValue() == user.premium) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void A5(boolean z) {
        boolean z2;
        if (this.m0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().H;
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                s87 s87Var = (s87) obj;
                if (s87Var.F0() != null && s87Var.F0().size >= 157286400) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().I;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            s87 s87Var2 = (s87) obj2;
            if (s87Var2.F0() != null && s87Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().L3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void B2(jk4 jk4Var) {
        yk3 yk3Var;
        if (this.s3 && (yk3Var = this.D0) != null) {
            ArrayList arrayList = yk3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (jk4Var.b((jk4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(jk4Var);
            el3 el3Var = this.Y;
            ArrayList arrayList2 = el3Var.H;
            arrayList2.add(jk4Var);
            el3Var.K = arrayList2.size() - 1;
            el3Var.f();
            this.Y.r.getText().clear();
            t5(true, null, null, false, true);
        }
    }

    public final void B3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (!z || !this.d2) {
            this.a4 = z;
            v5(true);
            if (z) {
                ek5 ek5Var = this.q0;
                if (ek5Var != null) {
                    ek5Var.f(true);
                }
                ek5 ek5Var2 = this.r0;
                if (ek5Var2 != null) {
                    ek5Var2.f(true);
                }
            }
        }
    }

    public final void B4(View view) {
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        ky0 i4 = np8.i(getParentActivity(), false, 1, null);
        if (getMessagesStorage().M != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131232223;
        } else {
            i = 0;
        }
        if (lka.l1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = of6.M0(2131748425, null);
        } else {
            str = null;
        }
        if (lka.l1) {
            i3 = 2131746960;
        } else {
            i3 = 2131749070;
        }
        CharSequence[] charSequenceArr = {str, of6.M0(i3, null)};
        o30 o30Var = new o30(this, (byte) 1);
        i4.L = charSequenceArr;
        i4.M = iArr;
        i4.K = o30Var;
        showDialog(i4);
    }

    public final void B5(TLRPC.User user, boolean z) {
        bm bmVar;
        rtb rtbVar;
        gk3 gk3Var = this.F0;
        bm bmVar2 = null;
        if (gk3Var != null && (bmVar = gk3Var.b0) != null && gk3Var.r0 != null) {
            Long i = lhc.i(user);
            if (i != null) {
                bmVar.j(i.longValue(), z);
                bmVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    yg7.s1(gk3Var.f);
                    if (yg7.E2(user)) {
                        if (gk3Var.O0 == null) {
                            gk3Var.O0 = gk3Var.getContext().getResources().getDrawable(2131232315).mutate();
                            gk3Var.O0 = new cm(ol.M(18.0f), ol.M(18.0f), gk3Var.O0);
                        }
                        Drawable drawable = gk3Var.O0;
                        int i2 = wtb.qi;
                        rl3 rl3Var = gk3Var.f0;
                        if (rl3Var != null) {
                            rtbVar = rl3Var.getResourceProvider();
                        } else {
                            rtbVar = null;
                        }
                        uub.x(gk3Var, drawable, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
                        bmVar.g(gk3Var.O0, z);
                        bmVar.m(false, z);
                    }
                }
                bmVar.g(null, z);
                bmVar.m(false, z);
            }
            bmVar.k(Integer.valueOf(gk3Var.f(wtb.qi)));
            gk3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = lhc.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new vi3(this, (byte) 1));
                x6a.s(this.currentAccount);
            } else {
                if (user != null) {
                    yg7.s1(this.currentAccount);
                    if (yg7.E2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232315).mutate();
                            this.M3 = new cm(ol.M(18.0f), ol.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(wtb.qi);
                        this.D4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new vi3(this, (byte) 2));
                        x6a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            bm bmVar3 = this.F3;
            int i4 = wtb.qi;
            bmVar3.k(Integer.valueOf(getThemedColor(i4)));
            ln lnVar = this.G3;
            if (lnVar != null) {
                lnVar.setColor(getThemedColor(i4));
            }
            lk3 lk3Var = this.N0;
            if (lk3Var != null && (lk3Var.getContentView() instanceof x6a)) {
                tra titleTextView = this.actionBar.getTitleTextView();
                x6a x6aVar = (x6a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    bm bmVar4 = this.F3;
                    if (rightDrawable == bmVar4) {
                        bmVar2 = bmVar4;
                    }
                }
                x6aVar.y(bmVar2, titleTextView);
            }
        }
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && nt7.z0(parentActivity)) {
                if (z) {
                    showDialog(new nt7(parentActivity, !h2f.a(), new bj3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    pd pdVar = qj.v(parentActivity, new oi3(this, (byte) 1)).a;
                    this.V1 = pdVar;
                    showDialog(pdVar);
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
            } else if ((i <= 28 || d21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (arrayList.isEmpty()) {
                if (this.B0) {
                    this.B0 = false;
                    e5();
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

    public final void C4(android.view.View r27, int r28, defpackage.kc9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.C4(android.view.View, int, kc9):void");
    }

    public final void C5() {
        ek5 ek5Var;
        boolean j5 = getMessagesController().j5();
        if (this.R3 != j5) {
            u5();
            if (!this.R3 && j5 && (ek5Var = this.q0) != null) {
                ek5Var.w();
            }
            this.R3 = j5;
        }
        qs4 qs4Var = this.u0;
        if (qs4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            qs4Var.setImageResource(2131231201);
            this.u0.setContentDescription(of6.M0(2131751311, null));
            return;
        }
        qs4Var.setImageResource(2131231112);
        this.u0.setContentDescription(of6.M0(2131748013, null));
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            el3 el3Var = this.Y;
            cn0 cn0Var = this.b;
            el3Var.setBlurredBackgroundVisibility(cn0Var.e);
            float a = ure.a(cn0Var.e);
            af0 af0Var = this.d3;
            if (af0Var != null) {
                af0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                af0 af0Var2 = this.d3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                af0Var2.setVisibility(i3);
            }
            if (this.w0 != null) {
                float S1 = ol.S1(0.9f, 1.0f, a);
                this.w0.setScaleX(S1);
                this.w0.setScaleY(S1);
                this.w0.setAlpha(a);
                a61 a61Var = this.w0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                a61Var.setVisibility(i2);
                this.x0.setAlpha(a);
                k02 k02Var = this.x0;
                if (i5 > 0) {
                    i4 = 0;
                }
                k02Var.setVisibility(i4);
            }
        } else if (i == 2) {
            Y2();
            a3();
        } else if (i == 3) {
            W2();
        } else if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        } else if (i == 5) {
            V2();
        } else if (i == 6) {
            Y2();
            a3();
        } else if (i == 7) {
            R2();
        } else if (i == 8) {
            Q2();
            b3();
        } else if (i == 9) {
            b3();
        }
    }

    public final void D2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                gka gkaVar = new gka(getParentActivity(), getResourceProvider());
                this.I2 = gkaVar;
                gkaVar.setLayoutClickListener(new vi3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new wi3(this, (byte) 11));
                zj3 zj3Var = this.D1;
                gka gkaVar2 = this.I2;
                if (gkaVar2 == null) {
                    zj3Var.getClass();
                } else {
                    zj3Var.v2 = gkaVar2;
                    zj3Var.addView(gkaVar2, 0, sye.e(-1, 48, 51));
                    zj3Var.V3 = false;
                    zj3Var.T();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I2.getLayoutParams();
                layoutParams.rightMargin = -this.D1.getPaddingRight();
                this.I2.setLayoutParams(layoutParams);
            }
            if (z3()) {
                this.I2.i(this.currentAccount, this.F2);
            } else {
                String str = this.G2;
                if (str != null) {
                    gka gkaVar3 = this.I2;
                    gkaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        gkaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        gka gkaVar4 = this.I2;
                        gkaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            gkaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            zj3 zj3Var2 = this.D1;
            if (z3()) {
                i = 2131754447;
            } else {
                i = 2131745177;
            }
            zj3Var2.setOverrideHint(of6.M0(i, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.n2(false, false);
            }
            z5();
        }
    }

    public final void D3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.D3(int):void");
    }

    public final boolean D4(View view, int i, float f, kc9 kc9Var) {
        r2a r2aVar;
        long j;
        r2a r2aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof qm3) && kc9Var.d(i) != 21) {
            if (!this.actionBar.B() && !ol.P1() && !this.n2 && (view instanceof mh3)) {
                mh3 mh3Var = (mh3) view;
                if (!getMessagesController().u2(mh3Var.getDialogId()) && !this.H3.c() && mh3Var.b0(f)) {
                    return c5(mh3Var);
                }
            }
            jk3 jk3Var = this.H3;
            if (jk3Var == null || !jk3Var.c()) {
                yk3 yk3Var = this.D0;
                boolean z = true;
                if (yk3Var != null && kc9Var == (r2aVar2 = yk3Var.e0)) {
                    Object I = r2aVar2.I(i);
                    yk3 yk3Var2 = this.D0;
                    if (!yk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = of6.M0(2131752011, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                pdVar.U = of6.a0("ClearSearchSingleChatAlertText", null, 2131752010, jr4.j(this.currentAccount, chat, false));
                            } else {
                                pdVar.U = of6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                pdVar.U = of6.a0("ClearSearchSingleChatAlertText", null, 2131752010, of6.M0(2131745616, null));
                            } else {
                                pdVar.U = of6.a0("ClearSearchSingleUserAlertText", null, 2131752008, ix2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            pdVar.U = of6.a0("ClearSearchSingleUserAlertText", null, 2131752008, ix2.m(0, X1.first_name, X1.last_name));
                            E = uh3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(of6.M0(2131752012, null), new h12(this, E, (byte) 1));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        showDialog(pdVar);
                        TextView textView = (TextView) pdVar.c(-1);
                        if (textView != null) {
                            uub.X(textView, wtb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    yk3Var = yk3Var2;
                }
                if (yk3Var != null && kc9Var == (r2aVar = yk3Var.e0)) {
                    if (this.n2) {
                        C4(view, i, kc9Var);
                        return false;
                    }
                    if ((view instanceof k09) && !r2aVar.N(i)) {
                        j = ((k09) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        h5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((cm3) kc9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && H5(dialog.id)) {
                                if (this.T0 == 1 && e3() && this.o2 && getMessagesController().u2(dialog.id)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", -dialog.id);
                                    bundle.putBoolean("for_select", true);
                                    bundle.putBoolean("forward_to", true);
                                    if (this.T0 != 1) {
                                        z = false;
                                    }
                                    bundle.putBoolean("bot_share_to", z);
                                    bundle.putBoolean("quote", this.P0);
                                    bundle.putBoolean("reply_to", this.O0);
                                    q5c q5cVar = new q5c(bundle);
                                    q5cVar.M0 = this;
                                    presentFragment(q5cVar);
                                    return false;
                                }
                                A2(dialog.id, view);
                                y5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            B4(view);
                            return false;
                        } else if (!this.actionBar.B() || !H3(dialog)) {
                            h5(dialog.id, view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void D5(float f) {
        float f2;
        float f3;
        int i;
        int i2;
        float i3 = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        gk3 gk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        gk3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-ol.M(81.0f))) - ol.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                gk3 gk3Var2 = this.F0;
                gk3Var2.setClipTop((int) (ol.m - gk3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / ol.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-ol.M(81.0f)) - ol.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - ol.M(8.0f));
                this.F0.l(!this.H3.c(), i5);
                if (!this.N) {
                    f3 = this.I0;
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
            aVar.getTitlesContainer().setPivotY(ol.m);
            this.actionBar.getTitlesContainer().setPivotX(ol.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-ol.M(30.0f));
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f7);
            float f8 = (1.0f - this.w3) * f6;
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
        float f9 = 1.0f - this.w3;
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

    @Override
    public final List E() {
        return Arrays.asList(new un4(of6.M0(2131751605, null)), new un4(of6.M0(2131752033, null), new pi3(this, (byte) 28)), new un4(of6.M0(2131751606, null), new pi3(this, (byte) 29)));
    }

    public final String E2() {
        String r;
        ArrayList arrayList = this.K2;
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
                    sb.append(of6.M0(2131745616, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = uh3.k(i2, longValue);
                    } else {
                        r = uh3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return of6.a0(null, null, 2131745154, sb.toString());
        }
        return of6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final boolean E3() {
        if (this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2()) {
            return true;
        }
        return false;
    }

    public final void E4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (xgc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new b23((byte) 12));
        by5 K = by5.K(this, view);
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
                int i3 = wtb.i6;
                Drawable Y = wtb.Y(getThemedColor(i3), 0, 0);
                qub M = uub.M(i3);
                rtb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                uub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = xgc.h(intValue).f();
                oc0 oc0Var = new oc0((rtb) null);
                oc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, sye.t(34, 34, 16, 12, 0, 0, 0));
                af0 af0Var = new af0(getParentActivity());
                if (z) {
                    af0Var.setScaleX(0.833f);
                    af0Var.setScaleY(0.833f);
                }
                af0Var.setRoundRadius(ol.M(16.0f));
                af0Var.getImageReceiver().d = intValue;
                af0Var.g(f, oc0Var);
                dl3Var.addView(af0Var, sye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                uub.X(textView, wtb.j5, getResourceProvider());
                textView.setText(lhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, sye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new he(this, intValue, K, (byte) 7));
                K.r(linearLayout, sye.o(230, 48));
            }
        }
        ShapeDrawable b0 = wtb.b0(ol.M(24.0f), getThemedColor(wtb.d6));
        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
        K.E.set(-ol.M(4.0f), -ol.M(4.0f), -ol.M(4.0f), -ol.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -ol.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        wbb v3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            jk3 jk3Var = this.H3;
            if ((jk3Var == null || !jk3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.B() && !this.n2) {
                nhb nhbVar = nhb.H2;
                int i2 = 0;
                if ((nhbVar != null && nhbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
                    z = false;
                }
                if (!F3() && v3().H()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.a3 != 0) {
                    z3 = false;
                } else if (F3()) {
                    z3 = !v3().h.isEmpty();
                } else {
                    if (!z2 && (((arrayList = (v3 = v3()).g) != null && arrayList.size() > 0) || v3.I())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z2 = v3().H();
                }
                this.M = z2;
                boolean z6 = this.H0;
                if (!z2 && !z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.H0 = z4;
                if (z3 || z4) {
                    gk3 gk3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    gk3Var.p(z, z5);
                }
                boolean z7 = this.H0;
                int i3 = 8;
                float f3 = 0.0f;
                if (z7 != z6) {
                    if (z) {
                        ValueAnimator valueAnimator = this.K;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (this.H0 && !isInPreviewMode()) {
                            this.F0.setVisibility(0);
                        }
                        float f4 = this.I0;
                        if (this.H0) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
                        this.K = ofFloat;
                        ofFloat.addUpdateListener(new ze0(this, (byte) 4));
                        this.K.addListener(new ei2(this, (byte) 10));
                        this.K.setDuration(200L);
                        this.K.setInterpolator(j63.f);
                        this.K.start();
                    } else {
                        gk3 gk3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        gk3Var2.setVisibility(i);
                        if (this.H0) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        this.I0 = f;
                        View view = this.fragmentView;
                        if (view != null) {
                            view.invalidate();
                        }
                    }
                }
                if (z3 != this.N) {
                    this.N = z3;
                    if (z3) {
                        this.F0.l(false, 1.0f);
                    }
                    if (z && !isInPreviewMode()) {
                        this.F0.setVisibility(0);
                        float f5 = -this.O;
                        if (!z3) {
                            f3 = q3();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat2;
                        ofFloat2.addUpdateListener(new xk3(this, f5, z3, f3));
                        this.J.addListener(new pk3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(j63.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    gk3 gk3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    gk3Var3.setVisibility(i3);
                    if (!z3) {
                        W4(0.0f);
                    } else {
                        this.A3 = -ol.M(81.0f);
                        W4(-q3());
                    }
                    while (true) {
                        ql3[] ql3VarArr = this.f0;
                        if (i2 >= ql3VarArr.length) {
                            break;
                        }
                        ql3 ql3Var = ql3VarArr[i2];
                        if (ql3Var != null) {
                            ql3Var.a.requestLayout();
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

    public final int F2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + ol.M(9.0f) + ol.M(7.0f) + ol.M(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return ol.M(72.0f) + i2;
        }
        return i2 + this.o4;
    }

    public final boolean F3() {
        if (this.Y2 == 1) {
            return true;
        }
        return false;
    }

    public final void F4() {
        boolean z = true;
        try {
            ((k79) ((oc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            sr5 sr5Var = new sr5(0, true, true);
            this.h4 = sr5Var;
            sr5Var.I = true;
            sr5Var.a = this;
            sr5Var.b = new cl3(this);
            getMediaDataController().z();
            getMessagesController().k3();
            getMessagesController().n3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = yg7.s1(this.currentAccount).X1(Long.valueOf(xgc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = xgc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        w22 w22Var = this.h4.c;
        if (w22Var != null) {
            w22Var.O();
        }
        sr5 sr5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        sr5Var2.n(z, new pi3(this, (byte) 5), new ri3(this, (byte) 0), 0);
    }

    public final void F5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            eg7 x3 = x3();
            this.U3 = -1;
            boolean z3 = false;
            if (x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().t2(x3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            fl3 fl3Var = this.A0;
            if (z && fl3Var.getVisibility() == 0) {
                z3 = true;
            }
            fl3Var.m(z2, z3);
        }
    }

    @Override
    public final void G(float f, int i) {
        r7 r7Var;
        if (i == 3 && (r7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (lka.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = gw6.d0(this.currentAccount).E;
                    String p0 = PremiumPreviewFragment.p0(2);
                    if (tL_help_premiumPromo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < tL_help_premiumPromo.video_sections.size()) {
                                if (tL_help_premiumPromo.video_sections.get(i2).equals(p0)) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (i2 != -1) {
                            pe4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final boolean G2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (M0 != null && !ne2.l(M0)) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!lhc.w(X1)) {
            return false;
        }
        ArrayList l = yg7.s1(this.currentAccount).h4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !yg7.s1(this.currentAccount).h4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void G4() {
        if (!this.R3) {
            ek5 ek5Var = this.r0;
            if (ek5Var != null) {
                if (ek5Var.W) {
                    return;
                }
                ol.C2(ek5Var);
            }
            SpannableStringBuilder O2 = ol.O2(of6.N0("StoriesPremiumHint2").replace('\n', ' '), wtb.xj, 0, new aj3(this, (byte) 16), null);
            ek5 ek5Var2 = new ek5(getParentActivity(), 2);
            ek5Var2.r(8.0f);
            ek5Var2.d = 8000L;
            ek5Var2.j(true);
            ek5Var2.q(true);
            ek5Var2.h = ol.q.x - ol.M(148.0f);
            ek5Var2.u(O2);
            ek5Var2.o(1.0f, -40.0f);
            ek5Var2.i(getThemedColor(wtb.wj));
            this.r0 = ek5Var2;
            ek5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, sye.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        ek5 ek5Var3 = this.q0;
        if (ek5Var3 != null) {
            ek5Var3.f(true);
        }
        jy n = yg7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new i86(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        nhb D = nhb.D(getParentActivity(), this.currentAccount);
        D.y = new ak3(this);
        D.R(null);
    }

    public final void G5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.G5(int, boolean):void");
    }

    public final void H2() {
        int themedColor;
        ro8 ro8Var;
        vj3 vj3Var;
        r2a r2aVar;
        mub mubVar;
        yk3 yk3Var = this.D0;
        if (yk3Var != null && (r2aVar = yk3Var.e0) != null && (mubVar = r2aVar.l0) != null) {
            int childCount = mubVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = mubVar.getChildAt(i);
                if (childAt instanceof yj5) {
                    yj5 yj5Var = (yj5) childAt;
                    oc0 oc0Var = yj5Var.c;
                    boolean D = uh3.D(yj5Var.f);
                    int i2 = yj5Var.h;
                    if (D) {
                        TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(yj5Var.f));
                        yj5Var.e = X1;
                        oc0Var.q(X1);
                    } else {
                        oc0Var.p(yg7.s1(i2).M0(Long.valueOf(-yj5Var.f)));
                        yj5Var.e = null;
                    }
                    yj5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i3 >= ql3VarArr.length) {
                    break;
                }
                ql3 ql3Var = ql3VarArr[i3];
                if (ql3Var != null && (vj3Var = ql3Var.n) != null) {
                    vj3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(wtb.G8), true);
            this.actionBar.N(getThemedColor(wtb.E8), false, true);
            this.actionBar.N(getThemedColor(wtb.F8), true, true);
            this.actionBar.O(getThemedColor(wtb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(wtb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            bm bmVar = this.F3;
            if (bmVar != null) {
                bmVar.k(Integer.valueOf(themedColor2));
            }
            ln lnVar = this.G3;
            if (lnVar != null) {
                lnVar.setColor(themedColor2);
            }
        }
        qm3 qm3Var = this.O1;
        if (qm3Var != null) {
            wtb.F1(qm3Var.getBackground(), wtb.w0(null, wtb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(wtb.v8));
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.updateColors();
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            gm0 gm0Var = fl3Var.G0;
            if (gm0Var != null) {
                gm0Var.updateColors();
            }
            gp0 gp0Var = fl3Var.A0;
            if (gp0Var != null) {
                gp0Var.e();
            }
            fl3Var.invalidate();
        }
        lk4 lk4Var = this.c0;
        if (lk4Var != null) {
            lk4Var.updateColors();
        }
        yk3 yk3Var2 = this.D0;
        if (yk3Var2 != null && (ro8Var = yk3Var2.s0) != null) {
            ro8Var.c();
        }
        uoc uocVar = this.b0;
        if (uocVar != null) {
            uocVar.updateColors();
        }
        o1a o1aVar = this.a0;
        if (o1aVar != null) {
            o1aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = lo2.o(getThemedColor(wtb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            tb tbVar = this.L0;
            if (z) {
                if (((ColorDrawable) tbVar.getForeground()).getColor() != o) {
                    ((ColorDrawable) this.L0.getForeground()).setColor(o);
                }
            } else {
                tbVar.setForeground(new ColorDrawable(o));
            }
        }
        qs4 qs4Var = this.u0;
        if (qs4Var != null) {
            qs4Var.updateColors();
        }
        qs4 qs4Var2 = this.v0;
        if (qs4Var2 != null) {
            qs4Var2.updateColors();
        }
        int i4 = wtb.d6;
        this.t4.a(getThemedColor(i4));
        ul3 ul3Var = this.L1;
        if (ul3Var != null) {
            ul3Var.updateColors();
        }
        tl3 tl3Var = this.M1;
        if (tl3Var != null) {
            tl3Var.setColor(wtb.w0(null, i4, false));
        }
        xj3 xj3Var = this.J1;
        if (xj3Var != null) {
            xj3Var.updateColors();
        }
        xj3 xj3Var2 = this.H1;
        if (xj3Var2 != null) {
            xj3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            gk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(wtb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        el3 el3Var = this.Y;
        if (el3Var != null) {
            el3Var.updateColors();
        }
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            eg7 eg7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.B() || this.actionBar.C(null))) {
                eg7[] eg7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                eg7Var = eg7VarArr[c];
            }
            if (eg7Var != null) {
                if (eg7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean H4(ql3 ql3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (ql3Var != null && dialog != null) {
            if (!getMessagesController().p4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(ql3Var)) {
                    return true;
                }
                eg7 s3 = s3(ql3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = yg7.s5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (uh3.B(j) && (a1 = yg7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        if (!s3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean H5(long j) {
        TLRPC.Chat M0;
        zj3 zj3Var;
        if ((this.U0 <= 1 && ((zj3Var = this.D1) == null || zj3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !uh3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || ne2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        qj.r0(this, of6.M0(2131745025, null), of6.M0(2131745017, null), null);
        return false;
    }

    public final void I2() {
        ol.e3(new pi3(this, (byte) 7), 300L);
    }

    public final boolean I3(int i) {
        char c;
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            yg7 messagesController = getMessagesController();
            eg7[] eg7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.t2(eg7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(ql3 ql3Var) {
        if (ql3Var == null) {
            return false;
        }
        if (K3(ql3Var)) {
            return true;
        }
        eg7 s3 = s3(ql3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = yg7.s5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J2(ql3 ql3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int q3 = q3();
            int r3 = r3();
            if (i != 0 && i != q3 && i != r3 && ql3Var.a.canScrollVertically(-1)) {
                if (r3 < i && i < q3) {
                    int M = ol.M(48.0f);
                    int i2 = i - r3;
                    int i3 = M / 2;
                    wp wpVar = ql3Var.b;
                    if (i2 < i3) {
                        wpVar.z(-i2);
                        return true;
                    }
                    wpVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / ol.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                wp wpVar2 = ql3Var.b;
                if (i4 < 0) {
                    wpVar2.z(-i);
                    return true;
                }
                wpVar2.z(r3 - i);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean J3() {
        if (this.E2 == null && this.p2 == null) {
            return true;
        }
        return false;
    }

    public final void J4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat != null) {
            if (ne2.r0(chat)) {
                getMessagesController().V(0, j, z2);
            } else {
                getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
            }
        } else {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        }
        if (ol.P1()) {
            getNotificationCenter().k(ds7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean K2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 != 15 && i2 != 16 && this.j2 == null && this.u2) {
            if (uh3.y(j)) {
                long j2 = -j;
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
                if (ne2.T(M0) && !M0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat M02 = yg7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((ne2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = of6.M0(2131745311, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        pdVar.U = of6.M0(2131743730, null);
                    } else if (i3 == 2) {
                        pdVar.U = of6.M0(2131746301, null);
                    } else {
                        pdVar.U = of6.M0(2131752406, null);
                    }
                    alertDialog$Builder.g(of6.M0(2131747545, null), null);
                    showDialog(pdVar);
                    return false;
                }
                return true;
            } else if (uh3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = of6.M0(2131745311, null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        pdVar2.U = of6.M0(2131743729, null);
                    } else if (i4 != 0) {
                        pdVar2.U = of6.M0(2131746890, null);
                    } else {
                        pdVar2.U = of6.M0(2131748850, null);
                    }
                    alertDialog$Builder2.g(of6.M0(2131747545, null), null);
                    showDialog(pdVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean K3(ql3 ql3Var) {
        if (ql3Var != null && I3(ql3Var.s)) {
            return true;
        }
        return false;
    }

    public final void K4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void L2(boolean z) {
        aq2 aq2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        ul3 ul3Var = this.L1;
        if (ul3Var != null && (aq2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            ul3Var.j(aq2Var, z2, z);
            this.S1.setTitle(of6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final void L3() {
        a31 a31Var = new a31(getParentActivity(), this.resourceProvider);
        a31Var.h(2131624009, new String[0]);
        a31Var.b.setText(of6.M0(2131742355, null));
        t31.g(this, a31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, eg7 eg7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean J3;
        int i4 = 0;
        if (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.f0[0].c.K0();
        if (eg7Var != null) {
            int i5 = eg7Var.j.get(j, Integer.MIN_VALUE);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 <= i2 && z2) {
            U4(true, true);
            I2();
            if (this.T1 != null) {
                for (int i7 = 0; i7 < this.T1.size(); i7++) {
                    if (((TLRPC.Dialog) this.T1.get(i7)).id == j) {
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
        if (eg7Var != null) {
            LongSparseIntArray longSparseIntArray = eg7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().E3(eg7Var);
            }
            J3 = true;
        } else {
            J3 = getMessagesController().J3(j, z, null, -1L);
        }
        if (J3) {
            if (z3) {
                if (this.T0 != 10) {
                    B3(false);
                }
                R4(true, false);
            } else {
                ArrayList o3 = o3(this.currentAccount, this.f0[0].s, this.Y2, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= o3.size()) {
                        break;
                    } else if (((TLRPC.Dialog) o3.get(i8)).id == j) {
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
                ArrayList arrayList = this.T1;
                if (arrayList != null && i6 >= 0 && i3 != i6) {
                    arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i3));
                    this.f0[0].y.D();
                    this.f0[0].b(true);
                    ql3 ql3Var = this.f0[0];
                    sj3 sj3Var = ql3Var.c;
                    if (ql3Var.s == 0 && y3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    sj3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    ol.e3(new pi3(this, (byte) 26), 200L);
                    return;
                }
            }
            U4(false, true);
        }
    }

    public final void M2(defpackage.ql3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.M2(ql3):void");
    }

    public final void M3(int i) {
        Object obj;
        bec G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = os0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.Q2(j);
            }
            presentFragment(f0);
        } else if (obj instanceof s87) {
            s87 s87Var = (s87) obj;
            Bundle bundle = new Bundle();
            int i3 = (s87.B0(s87Var.k) > 0L ? 1 : (s87.B0(s87Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = s87Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", s87.B0(message));
            } else {
                bundle.putLong("chat_id", -s87.B0(message));
            }
            bundle.putInt("message_id", s87Var.e1());
            bw1 bw1Var = new bw1(bundle);
            C3(bw1Var, s87Var);
            presentFragment(bw1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(wtb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        X2();
    }

    public final void N2() {
        getMessagesStorage().getClass();
    }

    public final void N3(int i) {
        Object obj;
        TLRPC.User user;
        m2a m2aVar = this.D0.r0;
        if (i >= m2aVar.a0 && i < m2aVar.b0) {
            bec G = m2aVar.G(i);
            if (G != null) {
                obj = G.H;
            } else {
                obj = null;
            }
        } else {
            obj = Boolean.FALSE;
        }
        if (obj instanceof TLRPC.User) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = of6.M0(2131754165, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.a0(null, null, 2131754164, "\"" + lhc.r(user) + "\"");
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            alertDialog$Builder.j(of6.M0(2131746035, null), new e92(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        ql3[] ql3VarArr = this.f0;
        if (ql3VarArr != null && !this.U1) {
            for (ql3 ql3Var : ql3VarArr) {
                if (ql3Var.getVisibility() == 0) {
                    if (z) {
                        qj3 qj3Var = ql3Var.y;
                        qj3Var.D();
                        qj3Var.A = true;
                    }
                    ql3Var.b(z);
                    M2(ql3Var);
                }
            }
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null && fl3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void O2() {
        if (this.f0 != null) {
            int F2 = F2();
            int i = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i < ql3VarArr.length) {
                    ql3 ql3Var = ql3VarArr[i];
                    if (ql3Var != null) {
                        nl3 nl3Var = ql3Var.a;
                        nl3Var.setPadding(0, nl3Var.g3, 0, F2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void O3(ql3 ql3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof g95) {
            return;
        }
        boolean z = view instanceof mh3;
        if (z) {
            mh3 mh3Var = (mh3) view;
            if (mh3Var.o2) {
                i5(mh3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            D4(view, i, 0.0f, ql3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof pqb)) {
            ql3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = wt2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            rg5 rg5Var = new rg5(l);
            rg5Var.Z = new tj3(this);
            presentFragment(rg5Var);
            return;
        }
        if ((view instanceof qm3) && ((i2 = ql3Var.s) == 7 || i2 == 8)) {
            am3 am3Var = (am3) ql3Var.d.N.get(0);
            if (am3Var != null && am3Var.a == 17) {
                tL_chatlists_chatlistUpdates = am3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                eg7 eg7Var = getMessagesController().N[ql3Var.s - 7];
                if (eg7Var != null) {
                    int i5 = eg7Var.a;
                    ?? lz0Var = new lz0(this, false);
                    lz0Var.P1 = -1;
                    lz0Var.T1 = "";
                    lz0Var.U1 = new ArrayList();
                    lz0Var.W1 = "";
                    lz0Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    lz0Var.Z1 = arrayList;
                    lz0Var.q2 = -1;
                    lz0Var.t2 = -5;
                    lz0Var.P1 = i5;
                    lz0Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    lz0Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((eg7) arrayList2.get(i4)).a == i5) {
                                lz0Var.T1 = ((eg7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    lz0Var.V0();
                    showDialog(lz0Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.B() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((mh3) view).Z1;
            ol.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, ql3Var.d);
    }

    public final void O4(ql3 ql3Var) {
        int i;
        kn4 kn4Var;
        if (ql3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ql3Var.d.w;
        if (ql3Var.s == 0 && y3() && ql3Var.a.getChildCount() == 0 && ql3Var.w == 2) {
            ((u86) ql3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        ql3Var.d.getClass();
        ql3Var.d.Q();
        int b = ql3Var.d.b();
        if (b == 1 && i2 == 1 && ql3Var.d.d(0) == 5) {
            ql3Var.b(true);
        } else {
            ql3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                ql3Var.E.b(i2);
            }
        }
        try {
            nl3 nl3Var = ql3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                kn4Var = ql3Var.x;
            } else {
                kn4Var = null;
            }
            nl3Var.setEmptyView(kn4Var);
        } catch (Exception e) {
            ue4.g(e, true);
        }
        M2(ql3Var);
    }

    public final void P2() {
        ob2 ob2Var = this.A1;
        if (ob2Var != null) {
            ob2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + ol.M(9.0f) + ol.M(7.0f));
        }
    }

    public final void P3() {
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).w()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(nj7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.r(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (yg7.s1(this.currentAccount).w2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(wt2.l("destroyAfterSelect", true)));
        }
    }

    public final void P4() {
        boolean z;
        float f = 0.0f;
        if (this.O != 0.0f && !(z = this.L)) {
            if (z) {
                f = -r3();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
            animatorSet.setInterpolator(j63.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Q2() {
        int i;
        ql3 ql3Var;
        boolean z = true;
        float p3 = p3(true);
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            if (fl3Var.getAlpha() == p3) {
                z = false;
            }
            float S1 = ol.S1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(S1);
            this.A0.setScaleY(S1);
            fl3 fl3Var2 = this.A0;
            if (p3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            fl3Var2.setVisibility(i);
            if (z && (ql3Var = this.f0[0]) != null) {
                ql3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void Q3() {
        yg7.s1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    public final void Q4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.Q4(int):void");
    }

    public final void R2() {
        int i;
        int i2;
        float f = this.n.e;
        float S1 = ol.S1(0.2f, 1.0f, f);
        bk3 bk3Var = this.E1;
        int i3 = 8;
        if (bk3Var != null) {
            bk3Var.setScaleX(S1);
            this.E1.setScaleY(S1);
            this.E1.setAlpha(f);
            bk3 bk3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            bk3Var2.setVisibility(i2);
        }
        ob2 ob2Var = this.A1;
        if (ob2Var != null) {
            ob2Var.setAlpha(f);
            ob2 ob2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            ob2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void R3(pd[] pdVarArr) {
        wq2.e(pdVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        int i;
        int i2;
        jk3 jk3Var = this.H3;
        if (jk3Var != null && jk3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -ol.M(81.0f);
        } else {
            i2 = 0;
        }
        ql3[] ql3VarArr = this.f0;
        if (z) {
            d07 d07Var = ql3VarArr[0].r;
            d07Var.b = 1;
            d07Var.o(i, i2, false, false);
            P4();
            return;
        }
        ql3VarArr[0].c.g1(i, i2);
        P4();
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        qs4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e)));
    }

    public final void S3(pd pdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            pdVar.dismiss();
        } catch (Exception e) {
            ue4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            vt vtVar = new vt(this, j, (byte) 14);
            Pattern pattern = qj.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = xgc.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    uub.X(textView, wtb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (of6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    oc0 oc0Var = new oc0((rtb) null);
                    oc0Var.s(ol.M(12.0f));
                    af0 af0Var = new af0(parentActivity);
                    af0Var.setRoundRadius(ol.M(20.0f));
                    if (of6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(af0Var, sye.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    ig4.w(textView2, wtb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (of6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(of6.M0(2131748991, null));
                    boolean z = of6.a0;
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
                    frameLayout.addView(textView2, sye.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (of6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, sye.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (lhc.B(user)) {
                            oc0Var.p = 0.8f;
                            oc0Var.f(12);
                            af0Var.n(null, null, oc0Var, user);
                        } else if (user.id == e2) {
                            oc0Var.p = 0.8f;
                            oc0Var.f(1);
                            af0Var.n(null, null, oc0Var, user);
                        } else {
                            oc0Var.p = 1.0f;
                            oc0Var.q(user);
                            af0Var.g(user, oc0Var);
                        }
                    } else {
                        oc0Var.p(chat);
                        af0Var.g(chat, oc0Var);
                    }
                    textView.setText(ol.T2(str));
                    alertDialog$Builder.j(of6.M0(2131749011, null), new m0(vtVar, (byte) 10));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        qj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(ds7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        c2a c2aVar = this.Z;
        if (c2aVar != null) {
            c2aVar.b(true);
        }
        el3 el3Var = this.Y;
        if (el3Var != null) {
            el3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        float f;
        if (this.j0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qs4.d(this.h0, ttb.C(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final void T3(float f, ValueAnimator valueAnimator) {
        this.f0[0].setTranslationY((1.0f - this.w3) * f);
        this.w3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        a3();
        S2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void T4(float f) {
        ql3[] ql3VarArr;
        this.d0 = f;
        for (ql3 ql3Var : this.f0) {
            nl3 nl3Var = ql3Var.a;
            for (int i = 0; i < nl3Var.getChildCount(); i++) {
                View childAt = nl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= ql3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void U2() {
        float f;
        if (lka.q.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        qs4.d(this.g0, ttb.C(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final void U3() {
        if (this.f0 == null) {
            return;
        }
        if (!this.U1 && !this.isPaused) {
            this.S3 = false;
            getMessagesController().g5(null);
            N4(false);
            return;
        }
        this.S3 = true;
    }

    public final void U4(boolean z, boolean z2) {
        if (this.f0 != null && this.U1 != z) {
            if (z) {
                this.T1 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
            } else {
                this.T1 = null;
            }
            this.U1 = z;
            ql3 ql3Var = this.f0[0];
            ql3Var.d.H = z;
            if (!z && z2) {
                boolean e0 = ql3Var.a.e0();
                ql3[] ql3VarArr = this.f0;
                if (e0) {
                    ql3VarArr[0].a.post(new pi3(this, (byte) 0));
                } else {
                    ql3VarArr[0].d.f();
                }
            }
        }
    }

    public final void V2() {
        float f;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qs4.d(this.k0, ttb.C(f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            gk3Var.invalidate();
        }
    }

    public final void V3(int i, by5 by5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            by5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            ll3 ll3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            zj3 zj3Var = this.D1;
            if (zj3Var != null) {
                charSequence = zj3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            rl3 rl3Var = new rl3(this.arguments);
            rl3Var.E2 = ll3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    rl3Var.F2 = null;
                } else {
                    rl3Var.F2 = arrayList;
                    rl3Var.G2 = null;
                    rl3Var.O2 = false;
                    if (rl3Var.D1 != null) {
                        rl3Var.D2(charSequence);
                    } else {
                        rl3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                rl3Var.Y4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    rl3Var.H2 = null;
                } else {
                    rl3Var.H2 = charSequence2;
                    rl3Var.G2 = null;
                    rl3Var.F2 = null;
                    if (rl3Var.D1 != null) {
                        rl3Var.D2(charSequence);
                    } else {
                        rl3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(rl3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        ql3 ql3Var;
        if (lka.o() > 1 && fc6.e(32768)) {
            ql3[] ql3VarArr = this.f0;
            if (z) {
                if (ql3VarArr != null && (ql3Var = ql3VarArr[0]) != null) {
                    ql3Var.setLayerType(2, null);
                    this.f0[0].setClipChildren(false);
                    this.f0[0].setClipToPadding(false);
                    this.f0[0].a.setClipChildren(false);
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
            if (ql3VarArr != null) {
                int i = 0;
                while (true) {
                    ql3[] ql3VarArr2 = this.f0;
                    if (i >= ql3VarArr2.length) {
                        break;
                    }
                    ql3 ql3Var2 = ql3VarArr2[i];
                    if (ql3Var2 != null) {
                        ql3Var2.setLayerType(0, null);
                        ql3Var2.setClipChildren(true);
                        ql3Var2.setClipToPadding(true);
                        ql3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            gk3 gk3Var = this.F0;
            if (gk3Var != null) {
                gk3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void W2() {
        qs4.d(this.m0, ttb.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final void W3() {
        yg7.s1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        ql3[] ql3VarArr = this.f0;
        int i = 0;
        if (ql3VarArr != null) {
            int paddingTop = ql3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                ql3[] ql3VarArr2 = this.f0;
                if (i2 >= ql3VarArr2.length) {
                    break;
                }
                ql3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.O) {
            this.O = f;
            t31 t31Var = this.q3;
            if (t31Var != null) {
                t31Var.l();
            }
            if (this.G3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                ln lnVar = this.G3;
                float f2 = (int) f;
                float f3 = lnVar.f;
                lnVar.h = f2;
                lnVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(yze.a(currentActionBarHeight, 0.0f, 1.0f));
                ln lnVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                lnVar2.setVisibility(i);
            }
            a3();
            this.fragmentView.invalidate();
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        jk3 jk3Var;
        tb tbVar;
        fl3 fl3Var;
        boolean z2;
        boolean z3;
        if (!this.s3 && (((jk3Var = this.H3) == null || !jk3Var.c()) && (((tbVar = this.L0) == null || tbVar.getVisibility() != 0) && ((fl3Var = this.A0) == null || !fl3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                fl3 fl3Var2 = this.A0;
                if (fl3Var2 != null && fl3Var2.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                fl3 fl3Var3 = this.A0;
                if (fl3Var3 != null && fl3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                lka.m(this.currentAccount);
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

    public final void X2() {
        boolean z;
        tb tbVar;
        if (!this.l2 && ((tbVar = this.L0) == null || tbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        zo3 zo3Var = this.K3;
        if (zo3Var != null) {
            ((en6) zo3Var.b).F.a(z, true);
        }
    }

    public final void X3() {
        if (this.h4.g()) {
            yg7.s1(this.currentAccount).u4(0L, "USERPIC_SETUP");
            q5();
        }
    }

    public final void X4(float f) {
        this.z1 = f;
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (lka.o() != 0) {
            fc6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        S2();
        qs4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final void Y3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        HashSet hashSet2;
        if (i == 102) {
            getMessagesController().j0 = true;
            if (z) {
                hashSet2 = hashSet;
            } else {
                hashSet2 = null;
            }
            K4(arrayList, i, false, false, hashSet2);
            yg7 messagesController = getMessagesController();
            messagesController.j0 = false;
            messagesController.getNotificationCenter().k(ds7.r, Boolean.TRUE);
            getMessagesController().H(this.Y2);
            int i2 = this.Y2;
            if (i2 != 0 && o3(this.currentAccount, this.f0[0].s, i2, false).size() == 0) {
                this.f0[0].a.setEmptyView(null);
                this.f0[0].x.setVisibility(4);
                finishFragment();
                return;
            }
            return;
        }
        K4(arrayList, i, false, false, null);
    }

    public final void Y4(CharSequence charSequence, String str) {
        if (str != null && !str.isEmpty()) {
            this.G2 = str;
            this.H2 = null;
            this.F2 = null;
            if (this.D1 != null) {
                D2(charSequence);
                return;
            } else {
                this.b4 = charSequence;
                return;
            }
        }
        this.G2 = null;
        this.H2 = null;
    }

    public final void Z2() {
        int i;
        if (t3() > 0.5f) {
            i = 2131745421;
        } else {
            i = 2131745528;
        }
        String M0 = of6.M0(i, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Z3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        A3(false);
        if (i == 103 && ne2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || ne2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i5 = this.Y2) != 0 && o3(this.currentAccount, this.f0[0].s, i5, false).size() == 1) {
            this.f0[0].x.setVisibility(4);
        }
        int i6 = -1;
        if (i == 102) {
            U4(true, true);
            if (this.T1 != null) {
                i4 = 0;
                while (i4 < this.T1.size()) {
                    if (((TLRPC.Dialog) this.T1.get(i4)).id == j) {
                        break;
                    }
                    i4++;
                }
            }
            i4 = -1;
            I2();
            i2 = i4;
        } else {
            i2 = -1;
        }
        UndoView w3 = w3();
        if (w3 != null) {
            if (i == 103) {
                i3 = 0;
            } else if (z2) {
                i3 = 1;
            } else {
                i3 = 95;
            }
            w3.j(i3, j, new Runnable() {
                @Override
                public final void run() {
                    rl3.this.J4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
        int i7 = 0;
        while (true) {
            if (i7 >= arrayList2.size()) {
                break;
            } else if (((TLRPC.Dialog) arrayList2.get(i7)).id == j) {
                i6 = i7;
                break;
            } else {
                i7++;
            }
        }
        if (i == 102) {
            if (i2 >= 0 && i6 < 0 && (arrayList = this.T1) != null) {
                arrayList.remove(i2);
                this.f0[0].y.D();
                this.f0[0].b(true);
                return;
            }
            U4(false, true);
        }
    }

    public final void Z4(float f) {
        if (lka.o() <= 0) {
            boolean z = d21.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (lka.o() > 1 && fc6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-ol.M(40.0f));
                gk3 gk3Var = this.F0;
                if (gk3Var != null) {
                    gk3Var.setTranslationX(f2);
                }
                el3 el3Var = this.Y;
                if (el3Var != null) {
                    el3Var.setTranslationX(f2);
                }
                jk3 jk3Var = this.H3;
                if (jk3Var != null && jk3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-ol.M(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            gk3 gk3Var2 = this.F0;
            if (gk3Var2 != null) {
                gk3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            el3 el3Var2 = this.Y;
            if (el3Var2 != null) {
                el3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            jk3 jk3Var2 = this.H3;
            if (jk3Var2 != null && jk3Var2.getFragmentView() != null) {
                if (!this.E) {
                    this.H3.getFragmentView().setScaleX(f5);
                    this.H3.getFragmentView().setScaleY(f5);
                    this.H3.getFragmentView().setTranslationX(f4);
                }
                this.H3.getFragmentView().setPivotX(0.0f);
                this.H3.getFragmentView().setPivotY(0.0f);
            }
        }
    }

    public final void a3() {
        float f;
        int i;
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - yze.a(((-this.O) - r3()) / ol.M(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - t3()) * a);
        this.Y.setAlpha(max2);
        el3 el3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        el3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", xgc.h(this.currentAccount).e());
        presentFragment(new bw1(bundle));
    }

    public final void a5(ql3 ql3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            ql3Var.a.setViewsOffset(f);
            nl3 nl3Var = ql3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            nl3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > ol.M(90.0f) && !this.V) {
                gk3 gk3Var = this.F0;
                ValueAnimator valueAnimator = gk3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    gk3Var.i(gk3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().u(new aj3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.Zk));
        hashSet.add(Integer.valueOf(wtb.Yk));
        hashSet.add(Integer.valueOf(wtb.dl));
        hashSet.add(Integer.valueOf(wtb.cl));
        hashSet.add(Integer.valueOf(wtb.bl));
        hashSet.add(Integer.valueOf(wtb.al));
        hashSet.add(Integer.valueOf(wtb.Ti));
        hashSet.add(Integer.valueOf(wtb.g8));
        hashSet.add(Integer.valueOf(wtb.Ne));
        hashSet.add(Integer.valueOf(wtb.Jj));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Me));
        hashSet.add(Integer.valueOf(wtb.Le));
        hashSet.add(Integer.valueOf(wtb.Ke));
        hashSet.add(Integer.valueOf(wtb.Je));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.xj));
        hashSet.add(Integer.valueOf(wtb.T8));
        hashSet.add(Integer.valueOf(wtb.f9));
        hashSet.add(Integer.valueOf(wtb.W8));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.U8));
        hashSet.add(Integer.valueOf(wtb.S9));
        hashSet.add(Integer.valueOf(wtb.R9));
        hashSet.add(Integer.valueOf(wtb.g9));
        hashSet.add(Integer.valueOf(wtb.m9));
        hashSet.add(Integer.valueOf(wtb.Zl));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.e9));
        hashSet.add(Integer.valueOf(wtb.d9));
        hashSet.add(Integer.valueOf(wtb.c9));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.M7));
        hashSet.add(Integer.valueOf(wtb.N7));
        hashSet.add(Integer.valueOf(wtb.h9));
        hashSet.add(Integer.valueOf(wtb.n9));
        hashSet.add(Integer.valueOf(wtb.l9));
        hashSet.add(Integer.valueOf(wtb.Y8));
        hashSet.add(Integer.valueOf(wtb.o9));
        hashSet.add(Integer.valueOf(wtb.j9));
        hashSet.add(Integer.valueOf(wtb.k9));
        hashSet.add(Integer.valueOf(wtb.L7));
        hashSet.add(Integer.valueOf(wtb.b8));
        hashSet.add(Integer.valueOf(wtb.a8));
        hashSet.add(Integer.valueOf(wtb.Z7));
        hashSet.add(Integer.valueOf(wtb.Y7));
        hashSet.add(Integer.valueOf(wtb.X7));
        hashSet.add(Integer.valueOf(wtb.W7));
        hashSet.add(Integer.valueOf(wtb.V7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.K7));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.p6));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.qk));
        hashSet.add(Integer.valueOf(wtb.Z5));
        hashSet.add(Integer.valueOf(wtb.B9));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.A9));
        hashSet.add(Integer.valueOf(wtb.y9));
        hashSet.add(Integer.valueOf(wtb.x9));
        hashSet.add(Integer.valueOf(wtb.w9));
        hashSet.add(Integer.valueOf(wtb.v9));
        hashSet.add(Integer.valueOf(wtb.u9));
        hashSet.add(Integer.valueOf(wtb.t9));
        hashSet.add(Integer.valueOf(wtb.s9));
        hashSet.add(Integer.valueOf(wtb.r9));
        hashSet.add(Integer.valueOf(wtb.q9));
        hashSet.add(Integer.valueOf(wtb.p9));
        hashSet.add(Integer.valueOf(wtb.i9));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.b9));
        hashSet.add(Integer.valueOf(wtb.a9));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.U9));
        hashSet.add(Integer.valueOf(wtb.T9));
        hashSet.add(Integer.valueOf(wtb.yi));
        hashSet.add(Integer.valueOf(wtb.I5));
        hashSet.add(Integer.valueOf(wtb.E8));
        hashSet.add(Integer.valueOf(wtb.G8));
    }

    public final void b3() {
        int i;
        float f;
        int i2;
        int i3 = 8;
        if (this.a0 != null) {
            if (this.b0 != null) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float f2 = f * this.b.e;
            float S1 = ol.S1(0.98f, 1.0f, f2);
            this.a0.setScaleX(S1);
            this.a0.setScaleY(S1);
            this.a0.setAlpha(f2);
            o1a o1aVar = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            o1aVar.setVisibility(i2);
        }
        uoc uocVar = this.b0;
        cn0 cn0Var = this.s;
        if (uocVar != null) {
            float f3 = 1.0f - cn0Var.e;
            uocVar.setAlpha(f3);
            uoc uocVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            uocVar2.setVisibility(i);
        }
        lk4 lk4Var = this.c0;
        if (lk4Var != null) {
            float f4 = cn0Var.e;
            lk4Var.setAlpha(f4);
            lk4 lk4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            lk4Var2.setVisibility(i3);
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        gw6 d0 = gw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new tb7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ks ksVar = new ks(getParentActivity(), this.currentAccount, getResourceProvider(), new ui3(this, r1, (byte) 1), new bf3(r1, (byte) 2));
        ky0 i = np8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = ksVar;
        i.S0 = (byte) 49;
        i.show();
        ky0[] ky0VarArr = {i};
        i.I(wtb.h5);
    }

    public final void c3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = ol.n;
            int measuredHeight = this.actionBar.getMeasuredHeight() + ol.M(this.a);
            if (this.b0 != null) {
                i = ol.M(50.0f);
            } else {
                i = 0;
            }
            int i4 = measuredHeight + i;
            ul3 ul3Var = this.L1;
            if (ul3Var != null) {
                i2 = (int) ul3Var.c(ol.M(7.0f));
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            yk3 yk3Var = this.D0;
            SparseArray sparseArray = yk3Var.h;
            yk3Var.X0 = i5;
            yk3Var.Y0 = i3;
            r1a r1aVar = yk3Var.b0;
            if (z) {
                r1aVar.x1(0, i5, 0, i3);
            } else {
                r1aVar.setPadding(0, i5, 0, i3);
            }
            yk3Var.P0.j(yk3Var.X0, yk3Var.Y0, z);
            l2a l2aVar = yk3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) l2aVar.getLayoutParams();
            int i6 = marginLayoutParams.topMargin;
            int i7 = yk3Var.X0;
            if (i6 != i7 || marginLayoutParams.bottomMargin != yk3Var.Y0) {
                marginLayoutParams.topMargin = i7;
                marginLayoutParams.bottomMargin = yk3Var.Y0;
                l2aVar.requestLayout();
            }
            y2a.P(yk3Var.i0, yk3Var.l0, yk3Var.X0, yk3Var.Y0, z);
            y2a.P(yk3Var.n0, yk3Var.q0, yk3Var.X0, yk3Var.Y0, z);
            y2a.P(yk3Var.u0, yk3Var.x0, yk3Var.X0, yk3Var.Y0, z);
            ro8 ro8Var = yk3Var.s0;
            int i8 = yk3Var.X0;
            int i9 = yk3Var.Y0;
            ro8Var.setClipToPadding(false);
            pfc pfcVar = ro8Var.c;
            ro8Var.K = z;
            ro8Var.setPadding(0, i8, 0, i9);
            if (z) {
                pfcVar.x1(0, i8, 0, i9);
            } else {
                pfcVar.setPadding(0, i8, 0, i9);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) pfcVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i8;
            marginLayoutParams2.bottomMargin = -i9;
            ro8Var.K = false;
            k1a k1aVar = yk3Var.J0;
            if (k1aVar != null) {
                k1aVar.b(yk3Var.X0, yk3Var.Y0, z);
            }
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) sparseArray.valueAt(i10);
                if (view instanceof tj4) {
                    ((tj4) view).j(yk3Var.X0, yk3Var.Y0, z);
                }
            }
            for (int i11 = 0; i11 < yk3Var.getChildCount(); i11++) {
                if (yk3Var.getChildAt(i11) instanceof tj4) {
                    ((tj4) yk3Var.getChildAt(i11)).j(yk3Var.X0, yk3Var.Y0, z);
                }
            }
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = yg7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new co0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean c5(defpackage.mh3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.c5(mh3):boolean");
    }

    @Override
    public final boolean canBeginSlide() {
        fl3 fl3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (fl3Var = this.A0) != null && fl3Var.getVisibility() == 0 && this.A0.L > 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean closeLastFragment() {
        if (this.H3.c()) {
            this.H3.a();
            yk3 yk3Var = this.D0;
            if (yk3Var != null) {
                yk3Var.R();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        u20 u20Var = new u20(this, context, this.resourceProvider, (byte) 1);
        u20Var.setAllowOverlayTitle(true);
        u20Var.H0 = true;
        if (u20Var.G0 == null) {
            b6 b6Var = new b6(u20Var.getContext(), (byte) 0);
            u20Var.G0 = b6Var;
            u20Var.addView(b6Var);
        }
        uub.l(u20Var, 3, wtb.t8, getResourceProvider());
        uub.a(u20Var, wtb.z8, getResourceProvider(), true);
        uub.l(u20Var, 1, wtb.v8, getResourceProvider());
        uub.b(u20Var, wtb.y8, getResourceProvider(), true);
        if (u20Var.A1 == null) {
            c6 c6Var = new c6(u20Var, u20Var.getContext(), u20Var.K0, u20Var.P0);
            u20Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            u20Var.addView(u20Var.A1);
        }
        u20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(ol.M(4.0f));
        u20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-ol.M(3.0f));
        if (!this.inPreviewMode && (!ol.P1() || this.Y2 == 0 || F3())) {
            return u20Var;
        }
        u20Var.setOccupyStatusBar(false);
        return u20Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.createView(android.content.Context):android.view.View");
    }

    public final void d3() {
        if (this.L1 != null) {
            float S1 = ol.S1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(S1);
            this.L1.setScaleY(S1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            v3d.a(getParentActivity(), new st(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
        }
    }

    public final void d5(boolean z) {
        float f;
        this.c.a(z, true);
        if (this.n0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.V3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.V3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.V3 = animatorSet2;
        animatorSet2.setDuration(180L);
        r7 r7Var = this.n0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        r7 r7Var2 = this.n0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(r7Var2, property, f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new pk3(this, z, (byte) 1));
        this.V3.start();
    }

    @Override
    public final void didReceivedNotification(int r25, int r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof ux0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public boolean e3() {
        if (this.T0 == 10) {
            return true;
        }
        return false;
    }

    public final void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ux0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (!this.B0 && getMessagesController().L0 && getMessagesController().n3 && this.A0 != null && getMessagesController().T0().isEmpty() && !this.isPaused && getUserConfig().Q && !this.inPreviewMode) {
            SharedPreferences e1 = yg7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                ol.e3(new pi3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void f3() {
        if (ol.P1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                yk3 yk3Var = this.D0;
                if (yk3Var != null) {
                    yk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
                return;
            }
            return;
        }
        this.X1 = true;
    }

    public final void f4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.w3 = floatValue;
        this.f0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        a3();
        S2();
    }

    public final void f5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.f5():void");
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        by5 by5Var = this.M0;
        if (by5Var != null) {
            by5Var.v();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.o0) {
            aVar.r(true);
            this.s3 = false;
            s5(true, true);
        }
    }

    public final void g4() {
        presentFragment(new PrivacySettingsActivity());
        ol.g3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = of6.M0(2131749065, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = ol.T2(of6.M0(2131749066, null));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder.j(of6.M0(2131749296, null), new wi3(this, (byte) 5));
                    showDialog(pdVar, new ri3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final lo5 getBackButtonState() {
        if (!F3() && !this.H3.f) {
            return lo5.b;
        }
        return lo5.a;
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        int i;
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        if (getLayoutContainer() != null && getLayoutContainer().getMeasuredWidth() > 0) {
            i = (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        } else {
            i = 150;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new si3(this, (byte) 1));
        this.g4.setInterpolator(j63.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        r6 t = this.actionBar.t(str);
        boolean z = this.X;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new de0(true));
            uub.s(this.i1, wtb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = wtb.z8;
            uub.R(imageView2, wtb.f0(getThemedColor(i), 1, -1), null, uub.M(i), getResourceProvider());
            this.i1.setOnClickListener(new vi3(this, (byte) 5));
            t.addView(this.i1, sye.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(ol.o());
        this.j1.setTextColor(getThemedColor(wtb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        t.addView(numberTextView2, sye.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new d12((byte) 5));
        this.m1 = t.g(100, 2131232301, ol.M(48.0f));
        this.n1 = t.g(104, 2131232264, ol.M(48.0f));
        this.o1 = t.g(107, 2131232059, ol.M(48.0f));
        this.l1 = t.h(102, 2131232116, ol.M(48.0f), of6.M0(2131751555, null));
        r7 h = t.h(0, 2131231250, ol.M(48.0f), of6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), sye.o(5, -1));
        this.s1 = h.e(105, 2131232059, of6.M0(2131754157, null));
        this.p1 = h.e(108, 2131232301, of6.M0(2131751410, null));
        this.q1 = h.e(109, 2131232054, of6.M0(2131750769, null));
        this.r1 = h.e(110, 2131232337, of6.M0(2131750667, null));
        this.u1 = h.e(101, 2131232223, of6.M0(2131748424, null));
        this.t1 = h.e(103, 2131232100, of6.M0(2131752046, null));
        this.v1 = h.e(106, 2131232075, of6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new zi3(this, (byte) 1));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        p5(false);
    }

    public final void h4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void h5(long r13, android.view.View r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.h5(long, android.view.View):void");
    }

    public final void i3() {
        int i;
        yk3 yk3Var = this.D0;
        if ((yk3Var != null && yk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        yk3 yk3Var2 = new yk3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new uu2(this));
        this.D0 = yk3Var2;
        this.glassEngine.c(yk3Var2);
        ((kl3) this.fragmentView).addView(this.D0, this.C0);
        yk3 yk3Var3 = this.D0;
        yk3Var3.e0.V = new al3(this);
        yk3Var3.l0.setOnItemClickListener(new wi3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new wi3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new xi3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new wi3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new wi3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new tj3(this));
        this.D0.setFilteredSearchViewDelegate(new wi3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        String str;
        t31 K;
        int i = -this.N3;
        this.N3 = i;
        ol.B3(i, view, null);
        vx0.APP_ERROR.a();
        if (j >= 0) {
            str = lhc.r(yg7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().L3()) {
            K = b41.b0(this).Q(2131624213, 36, ol.T2(of6.a0(null, null, 2131743401, str)));
        } else {
            K = b41.b0(this).K(2131624213, ol.T2(of6.a0(null, null, 2131743401, str)), of6.M0(2131743400, null), new aj3(this, (byte) 3));
        }
        K.j();
    }

    @Override
    public final boolean isLightStatusBar() {
        jk3 jk3Var;
        if (!this.l2 && (jk3Var = this.H3) != null && jk3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (lo2.h(getThemedColor(wtb.d6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final a35 j() {
        return this.r4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new tk3(this, parentActivity);
                FrameLayout.LayoutParams d = sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((kl3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void j4() {
        yg7.s1(this.currentAccount).u4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i < ql3VarArr.length) {
                    if (z) {
                        ql3VarArr[i].a.setScrollbarFadingEnabled(false);
                    }
                    this.f0[i].a.setVerticalScrollBarEnabled(z);
                    if (z) {
                        this.f0[i].a.setScrollbarFadingEnabled(true);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void k3(final long j, final long j2, boolean z, final q5c q5cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (K2(j)) {
            int i = this.T0;
            if (i != 11 && i != 12 && i != 13) {
                if (z && ((this.h2 != null && this.i2 != null) || this.j2 != null)) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        if (uh3.B(j)) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (X1 != null) {
                                M0 = of6.M0(2131745311, null);
                                b0 = of6.b0(this.h2, lhc.r(X1));
                                M02 = of6.M0(2131745355, null);
                            } else {
                                return;
                            }
                        } else if (uh3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = of6.M0(2131745311, null);
                                b0 = of6.b0(this.i2, of6.M0(2131745616, null));
                                M02 = of6.M0(2131745355, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = of6.M0(2131745311, null);
                                    b0 = of6.b0(this.h2, lhc.r(X12));
                                    M02 = of6.M0(2131745355, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                            if (M03 != null) {
                                String str = M03.title;
                                if (j2 != 0 && (f = getMessagesController().h4.f(M03.id, j2)) != null) {
                                    str = ((Object) str) + " " + f.title;
                                }
                                if (this.j2 != null) {
                                    M0 = of6.M0(2131754359, null);
                                    b0 = of6.b0(this.j2, str);
                                    M02 = of6.M0(2131754479, null);
                                } else {
                                    M0 = of6.M0(2131745311, null);
                                    b0 = of6.b0(this.i2, str);
                                    M02 = of6.M0(2131745355, null);
                                }
                            } else {
                                return;
                            }
                        }
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = ol.T2(b0);
                        alertDialog$Builder.j(M02, new md() {
                            @Override
                            public final void n(pd pdVar2, int i2) {
                                rl3.this.k3(j, j2, false, q5cVar);
                            }
                        });
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        if (showDialog(pdVar) == null) {
                            pdVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable kg2Var = new kg2(this, j, new k40(this, j, j2, q5cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        m5(getMessagesController().M0(Long.valueOf(-j)), kg2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = of6.a0(null, null, 2131754059, lhc.k(X13, true), lhc.k(X14, true));
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = a0;
                    pdVar2.U = TextUtils.concat(ol.T2(of6.a0(null, null, 2131754060, lhc.k(X13, true), lhc.k(X14, true))));
                    alertDialog$Builder2.j(of6.a0("Send", null, 2131745355, new Object[0]), new dv2(kg2Var, (byte) 23));
                    alertDialog$Builder2.g(of6.a0("Cancel", null, 2131752562, new Object[0]), new cx9((byte) 26));
                    showDialog(pdVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(nj7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, q5cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (uh3.D(j)) {
                TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                if (!X15.mutual_contact) {
                    UndoView w3 = w3();
                    if (w3 != null) {
                        w3.j(45, j, null);
                        return;
                    }
                    return;
                }
                user = X15;
                chat = null;
            } else {
                TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                if (ne2.N(M04) && ne2.w(1, M04)) {
                    chat = M04;
                    user = null;
                } else {
                    UndoView w32 = w3();
                    if (w32 != null) {
                        w32.j(46, j, null);
                        return;
                    }
                    return;
                }
            }
            pd pdVar3 = new pd(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new oj3(this, pdVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                pdVar3.q(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void k4() {
        yg7.s1(this.currentAccount).u4(0L, "PREMIUM_GRACE");
        q5();
    }

    public final void k5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.k5(boolean, boolean, boolean, boolean):void");
    }

    public final void l3(Canvas canvas, int i) {
        qo5 qo5Var;
        if (this.parentLayout != null && this.actionBar != null) {
            float max = Math.max(this.e.e, t3());
            float f = 1.0f;
            float f2 = 1.0f - this.z1;
            float f3 = max * f2 * f2;
            int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i2 != 0) {
                if (-1 >= i) {
                    f = 0.0f;
                    i = -1;
                }
                if (f > 0.0f && i2 > 0 && i > 0 && (qo5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) qo5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        yg7.s1(this.currentAccount).u4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !lka.v) {
            if (!this.L || this.F0.g()) {
                n6a[] n6aVarArr = new n6a[1];
                TLRPC.User f = xgc.h(xgc.t0).f();
                tra titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = ol.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - ol.M(16.0f);
                    i = ol.M(4.0f) + (rect.centerX() - ol.M(16.0f));
                    ln lnVar = this.G3;
                    if (lnVar != null) {
                        lnVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                kk3 kk3Var = new kk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), n6aVarArr);
                if (f != null && uh3.g(f.emoji_status) > 0) {
                    kk3Var.setExpireDateHint(uh3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    kk3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof dm) {
                        l = Long.valueOf(((dm) drawable2).h());
                    } else {
                        l = null;
                    }
                    kk3Var.setSelected(l);
                }
                kk3Var.setSaveState(1);
                kk3Var.y(this.F3, titleTextView);
                lk3 lk3Var = new lk3(this, kk3Var);
                this.N0 = lk3Var;
                n6aVarArr[0] = lk3Var;
                lk3Var.showAsDropDown(this.actionBar, ol.M(16.0f), i2, 48);
                n6aVarArr[0].a();
            }
        }
    }

    public final void m3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i < ql3VarArr.length) {
                    int childCount = ql3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof mh3) {
                                mh3 mh3Var = (mh3) childAt;
                                if (mh3Var.getDialogId() == j) {
                                    mh3Var.e0(z, true);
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

    public final void m4() {
        yg7.s1(this.currentAccount).u4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        q5();
    }

    public final void m5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.m5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final void n4(lk0 lk0Var) {
        ArrayList arrayList = lk0Var.c;
        if (arrayList.size() == 1) {
            g15 g15Var = new g15(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            g15Var.V0(true);
            showDialog(g15Var);
            return;
        }
        j05.a1(false, lk0Var);
    }

    public final void n5(boolean z) {
        ql3[] ql3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            ql3VarArr = this.f0;
            if (i2 >= ql3VarArr.length) {
                break;
            }
            ql3VarArr[i2].a.G0();
            i2++;
        }
        if (z && ql3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = ql3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().T0().size()) {
            eg7 eg7Var = (eg7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = eg7Var.d();
            ql3[] ql3VarArr2 = this.f0;
            if (d) {
                ql3 ql3Var = ql3VarArr2[c];
                ql3Var.s = this.T0;
                nl3 nl3Var = ql3Var.a;
                int i4 = nl3.C3;
                nl3Var.K1();
            } else {
                if (ql3VarArr2[c ^ 1].s == 7) {
                    ql3VarArr2[c].s = 8;
                } else {
                    ql3VarArr2[c].s = 7;
                }
                ql3VarArr2[c].a.setScrollEnabled(true);
                yg7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                eg7[] eg7VarArr = messagesController.N;
                eg7 eg7Var2 = eg7VarArr[c2];
                if (eg7Var2 != eg7Var) {
                    eg7VarArr[c2] = eg7Var;
                    int i5 = c2 ^ 1;
                    if (eg7VarArr[i5] == eg7Var) {
                        eg7VarArr[i5] = null;
                    }
                    if (eg7VarArr[c2] == null) {
                        if (eg7Var2 != null) {
                            eg7Var2.k.clear();
                            eg7Var2.l.clear();
                        }
                    } else {
                        messagesController.g5(null);
                    }
                }
            }
            ql3[] ql3VarArr3 = this.f0;
            if (ql3VarArr3.length > 1) {
                ql3VarArr3[1].F = eg7Var.p;
            }
            ql3 ql3Var2 = ql3VarArr3[c];
            wj3 wj3Var = ql3Var2.d;
            wj3Var.h = ql3Var2.s;
            wj3Var.f();
            ql3 ql3Var3 = this.f0[c];
            sj3 sj3Var = ql3Var3.c;
            if (ql3Var3.s == 0 && y3() && this.f0[c].w == 2) {
                i = 1;
            }
            sj3Var.g1(i, (int) this.O);
            M2(this.f0[c]);
        }
    }

    public final java.util.ArrayList o3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.o3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void o4() {
        nk0 a = nk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        lk0 lk0Var = a.c;
        if (lk0Var != null && !set.contains(lk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = yg7.s1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ds7.f(i).k(ds7.j5, new Object[0]);
        }
        yg7.s1(this.currentAccount).u4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        t31 G = b41.b0(this).G(2131624034, 4, of6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void o5() {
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
        o1a o1aVar = this.a0;
        if (o1aVar != null && o1aVar.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = ol.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + ig4.A(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        el3 el3Var = this.Y;
        if (el3Var != null && el3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float M = ol.M(4.0f) * f5;
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            fl3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + ol.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        ul3 ul3Var = this.L1;
        if (ul3Var != null) {
            float f14 = f6 - M;
            int i2 = -ol.M(3.0f);
            if (this.b0 == null) {
                i = ol.M(44.0f);
            } else {
                i = 0;
            }
            ul3Var.setTranslationY(ol.S1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        tl3 tl3Var = this.M1;
        if (tl3Var != null) {
            tl3Var.setTranslationY(f13 - M);
            float V1 = ol.V1(Math.min(f9, f7), ol.M(7.0f), ol.M(50.0f));
            tl3 tl3Var2 = this.M1;
            float min = Math.min(ol.M(40.0f), (f10 + f8) - V1);
            Matrix matrix = tl3Var2.b;
            if (tl3Var2.e != V1 || tl3Var2.f != min) {
                tl3Var2.e = V1;
                tl3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, V1);
                LinearGradient linearGradient = tl3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                tl3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f7, f9));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (this.H3.c() && this.H3.getFragment().onBackPressed(z)) {
            if (z) {
                this.H3.a();
                yk3 yk3Var = this.D0;
                if (yk3Var != null) {
                    yk3Var.R();
                    return false;
                }
            }
        } else {
            by5 by5Var = this.M0;
            if (by5Var != null) {
                if (z) {
                    by5Var.v();
                    this.M0 = null;
                    return false;
                }
            } else {
                fl3 fl3Var = this.A0;
                if (fl3Var != null && fl3Var.n) {
                    if (z) {
                        fl3Var.setIsEditing(false);
                        d5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.B()) {
                        if (z) {
                            yk3 yk3Var2 = this.D0;
                            if (yk3Var2 != null && yk3Var2.getVisibility() == 0) {
                                this.D0.Q(false);
                            }
                            A3(true);
                            return false;
                        }
                    } else if (this.b.f) {
                        if (z) {
                            this.Y.r.getText().clear();
                            this.Z.b(false);
                            this.Y.r.clearFocus();
                            return false;
                        }
                    } else {
                        fl3 fl3Var2 = this.A0;
                        if (fl3Var2 != null && fl3Var2.getVisibility() == 0 && !this.j3) {
                            fl3 fl3Var3 = this.A0;
                            if (!fl3Var3.Q && !this.o3) {
                                ArrayList arrayList = fl3Var3.h;
                                if (!arrayList.isEmpty() && fl3Var3.M != ((vi4) arrayList.get(0)).a) {
                                    if (z) {
                                        fl3 fl3Var4 = this.A0;
                                        ArrayList arrayList2 = fl3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            fl3Var4.i((vi4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        zj3 zj3Var = this.D1;
                        if (zj3Var != null && zj3Var.U0()) {
                            if (z) {
                                this.D1.N0(true);
                            }
                        } else {
                            gk3 gk3Var = this.F0;
                            if (gk3Var.P == 0 && gk3Var.T.K0() != 0) {
                                gk3Var.h.C0(0);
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
        tb tbVar;
        fl3 fl3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                yk3 yk3Var = this.D0;
                if (yk3Var != null) {
                    yk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (fl3Var = this.A0) != null && fl3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.O);
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.f0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        X2();
        this.s0 = true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        ek5 ek5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = yg7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                yg7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (ek5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            ek5Var.w();
        }
        ol.e3(new aj3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        by5 by5Var = this.M0;
        if (by5Var != null) {
            by5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        pd pdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (pdVar = this.V1) != null && dialog == pdVar && getParentActivity() != null) {
            C2(false);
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
            this.n2 = bundle.getBoolean("onlySelect", false);
            this.o2 = this.arguments.getBoolean("canSelectTopics", false);
            this.s2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.T0 = this.arguments.getInt("dialogsType", 0);
            this.P0 = this.arguments.getBoolean("quote", false);
            this.O0 = this.arguments.getBoolean("reply_to", false);
            this.Q0 = this.arguments.getLong("reply_to_author", 0L);
            this.R0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.S0 = this.arguments.getLong("forward_into_channel", 0L);
            this.h2 = this.arguments.getString("selectAlertString");
            this.i2 = this.arguments.getString("selectAlertStringGroup");
            this.j2 = this.arguments.getString("addToGroupAlertString");
            this.t2 = this.arguments.getBoolean("allowSwitchAccount");
            this.u2 = this.arguments.getBoolean("checkCanWrite", true);
            this.v2 = this.arguments.getBoolean("afterSignup", false);
            this.Y2 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.a3 = j;
            if (j != 0) {
                this.b3 = getMessagesController().M0(Long.valueOf(this.a3));
                this.c3 = getMessagesController().N0(this.a3);
            }
            this.k2 = this.arguments.getBoolean("resetDelegate", true);
            this.U0 = this.arguments.getInt("messagesCount", 0);
            this.V0 = this.arguments.getInt("hasPoll", 0);
            this.W0 = this.arguments.getBoolean("hasInvoice", false);
            this.w2 = this.arguments.getBoolean("showSetPasswordConfirm", this.w2);
            this.arguments.getInt("otherwiseRelogin");
            this.x2 = this.arguments.getBoolean("allowGroups", true);
            this.y2 = this.arguments.getBoolean("allowMegagroups", true);
            this.z2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.A2 = this.arguments.getBoolean("allowChannels", true);
            this.B2 = this.arguments.getBoolean("allowUsers", true);
            this.C2 = this.arguments.getBoolean("allowBots", true);
            this.D2 = this.arguments.getBoolean("closeFragment", true);
            this.G = this.arguments.getBoolean("allowGlobalSearch", true);
            this.X = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.H = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.I = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.T0 == 0) {
            this.W1 = yg7.f1().getBoolean("askAboutContacts", true);
            lka.t();
        }
        ds7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new gea(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.d(ds7.l4);
            if (!this.n2) {
                this.L3.d(ds7.L4);
                this.L3.d(ds7.D4);
                this.L3.b(ds7.Q2);
                this.L3.b(ds7.d2);
            }
            gea geaVar = this.L3;
            geaVar.b(ds7.r);
            geaVar.b(ds7.N2);
            geaVar.b(ds7.O2);
            geaVar.b(ds7.P2);
            geaVar.b(2);
            geaVar.b(ds7.Y);
            geaVar.b(ds7.N);
            geaVar.b(ds7.H2);
            geaVar.b(ds7.h0);
            geaVar.b(ds7.f0);
            geaVar.b(ds7.I);
            geaVar.b(ds7.J);
            geaVar.b(ds7.L);
            geaVar.b(ds7.P0);
            geaVar.b(ds7.s0);
            geaVar.b(ds7.t5);
            geaVar.b(ds7.S0);
            geaVar.b(ds7.T1);
            geaVar.b(ds7.e5);
            geaVar.b(ds7.J2);
            geaVar.b(ds7.d0);
            geaVar.b(ds7.s1);
            geaVar.b(ds7.b5);
            geaVar.b(ds7.c5);
            geaVar.b(ds7.M);
            geaVar.b(ds7.p5);
            geaVar.b(ds7.i5);
            this.L3.d(ds7.n0);
        }
        gea geaVar2 = this.L3;
        geaVar2.b(ds7.v);
        geaVar2.b(ds7.V4);
        geaVar2.b(ds7.d5);
        geaVar2.b(ds7.T);
        geaVar2.b(ds7.O4);
        geaVar2.b(ds7.w5);
        geaVar2.b(ds7.y5);
        geaVar2.b(ds7.a3);
        geaVar2.b(ds7.e3);
        geaVar2.b(ds7.j5);
        geaVar2.b(ds7.z3);
        geaVar2.b(ds7.B3);
        geaVar2.b(ds7.V5);
        geaVar2.b(ds7.W5);
        geaVar2.b(ds7.R3);
        geaVar2.b(ds7.S3);
        if (this.T0 == 0) {
            this.L3.b(ds7.C5);
            this.L3.b(ds7.P1);
        }
        x4(getAccountInstance());
        wbb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new abb(O1, (byte) 4));
            }
        }
        getMessagesController().i3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            cb3 cb3Var = this.X3;
            if (cb3Var.getParent() != null) {
                ((ViewGroup) cb3Var.getParent()).removeView(cb3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            wbb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            wy9 F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().d3(0, this.a3, true);
        }
        nk0 a = nk0.a(this.currentAccount);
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
                boolean z2 = d21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new ff(a, (byte) 3));
            }
        }
        if (this.X) {
            i = ol.M(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = ol.M(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        ol.r(this.T3);
        ol.r(this.Q3);
        this.P3.y();
        super.onFragmentDestroy();
        gea geaVar = this.L3;
        if (geaVar != null) {
            geaVar.a();
            this.L3 = null;
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.g1();
        }
        gka gkaVar = this.I2;
        if (gkaVar != null) {
            gkaVar.j();
        }
        ui3 ui3Var = this.J2;
        if (ui3Var != null) {
            ol.r(ui3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = j15.h1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            zj3 zj3Var = this.D1;
            int i = 0;
            if (zj3Var != null && zj3Var.U0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    ql3[] ql3VarArr = this.f0;
                    if (i >= ql3VarArr.length) {
                        break;
                    }
                    ql3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    t31 t31Var = this.q3;
                    if (t31Var != null) {
                        t31Var.l();
                    }
                }
                yk3 yk3Var = this.D0;
                if (yk3Var != null) {
                    yk3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                ql3[] ql3VarArr2 = this.f0;
                if (i >= ql3VarArr2.length) {
                    break;
                }
                ql3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                t31 t31Var2 = this.q3;
                if (t31Var2 != null) {
                    t31Var2.l();
                }
            }
            yk3 yk3Var2 = this.D0;
            if (yk3Var2 != null) {
                yk3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        ol.r(this.Q3);
        this.P3.y();
        t31 t31Var = this.T;
        if (t31Var != null) {
            t31Var.b();
            this.T = null;
        }
        jk3 jk3Var = this.H3;
        if (jk3Var != null) {
            jk3Var.r = true;
            qk3 qk3Var = jk3Var.a;
            if (qk3Var != null) {
                qk3Var.onPause();
            }
        }
        by5 by5Var = this.M0;
        if (by5Var != null) {
            by5Var.v();
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.i1();
        }
        int i = 0;
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.f0 == null) {
            return;
        }
        while (true) {
            ql3[] ql3VarArr = this.f0;
            if (i < ql3VarArr.length) {
                ql3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        xb0 xb0Var;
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
                                eu7.n(this.currentAccount).Y();
                                break;
                            } else {
                                nt7.y0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                br5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                ol.d3(new aj3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = yg7.f1().edit();
                                this.W1 = false;
                                edit.putBoolean("askAboutContacts", false).commit();
                                break;
                            }
                    }
                }
            }
            if (this.B0) {
                this.B0 = false;
                e5();
            }
        } else if (i == 4) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (xb0Var = FilesMigrationService.e) != null) {
                xb0Var.y0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        rl3 rl3Var;
        ql3 ql3Var;
        wj3 wj3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        r2a r2aVar;
        tb tbVar;
        super.onResume();
        w4();
        gk3 gk3Var = this.F0;
        char c = 0;
        if (gk3Var != null) {
            ArrayList arrayList = gk3Var.y;
            wbb wbbVar = gk3Var.s;
            wbbVar.k(wbbVar.g);
            wbbVar.k(wbbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = wbbVar.x(((ki3) arrayList.get(i)).c);
                if (x != null) {
                    wbbVar.Z(x);
                }
            }
        }
        jk3 jk3Var = this.H3;
        if (jk3Var != null) {
            jk3Var.r = false;
            qk3 qk3Var = jk3Var.a;
            if (qk3Var != null) {
                qk3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i2 >= ql3VarArr.length) {
                    break;
                }
                ql3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().g5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    ql3[] ql3VarArr2 = this.f0;
                    if (i3 >= ql3VarArr2.length) {
                        break;
                    }
                    ql3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.j1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null && (r2aVar = yk3Var.e0) != null) {
            r2aVar.f();
        }
        if (!this.v2 && getUserConfig().a0 != null) {
            z = false;
        } else {
            z = true;
        }
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.Y2 == 0 && this.a3 == 0 && this.e2 && !this.n2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.e2 = false;
                if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i4 = Build.VERSION.SDK_INT;
                if ((i4 <= 28 || d21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                rl3Var = this;
                sw2 sw2Var = new sw2(rl3Var, z4, z2, z3, parentActivity);
                if (rl3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                ol.e3(sw2Var, j);
            } else {
                rl3Var = this;
            }
        } else {
            rl3Var = this;
            if (!rl3Var.n2 && rl3Var.Y2 == 0 && rl3Var.a3 == 0 && caf.b() && !caf.a()) {
                if (rl3Var.getParentActivity() != null) {
                    if (!yg7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
                        int i5 = wtb.L5;
                        alertDialog$Builder.l(2131624118, 72, rl3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, rl3Var.getResourceProvider());
                        String M0 = of6.M0(2131747012, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.U = M0;
                        alertDialog$Builder.j(of6.M0(2131747014, null), new wi3(rl3Var, (byte) 8));
                        alertDialog$Builder.g(of6.M0(2131751729, null), new cc3((byte) 17));
                        rl3Var.showDialog(pdVar);
                    }
                } else {
                    return;
                }
            } else if (rl3Var.Y2 == 0 && rl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (rl3Var.getParentActivity() != null) {
                    if (!yg7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl3Var.getParentActivity());
                        int i6 = wtb.L5;
                        alertDialog$Builder2.l(2131624118, 72, rl3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, rl3Var.getResourceProvider());
                        String M02 = of6.M0(2131747028, null);
                        pd pdVar2 = alertDialog$Builder2.a;
                        pdVar2.U = M02;
                        alertDialog$Builder2.j(of6.M0(2131747014, null), new wi3(rl3Var, (byte) 9));
                        alertDialog$Builder2.g(of6.M0(2131751729, null), new cc3((byte) 18));
                        rl3Var.showDialog(pdVar2);
                    }
                } else {
                    return;
                }
            }
        }
        rl3Var.e5();
        if (rl3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                ql3[] ql3VarArr3 = rl3Var.f0;
                if (i7 >= ql3VarArr3.length) {
                    break;
                }
                ql3 ql3Var2 = ql3VarArr3[i7];
                if (ql3Var2.s == 0 && ql3Var2.w == 2 && ql3Var2.c.K0() == 0 && rl3Var.y3()) {
                    rl3Var.f0[i7].c.g1(1, (int) rl3Var.O);
                }
                ql3[] ql3VarArr4 = rl3Var.f0;
                if (i7 == 0) {
                    ql3VarArr4[i7].d.getClass();
                } else {
                    ql3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        rl3Var.g5();
        rl3Var.setBulletinDelegate(new sy(rl3Var, (byte) 9));
        if (rl3Var.s3) {
            ol.W2(rl3Var.getParentActivity(), rl3Var.classGuid);
        }
        rl3Var.G5(0, false);
        rl3Var.w5(false, true);
        rl3Var.E5(false);
        rl3Var.N2();
        rl3Var.X2();
        if (rl3Var.A0 != null && (ql3Var = rl3Var.f0[0]) != null && (wj3Var = ql3Var.d) != null) {
            int i8 = wj3Var.h;
            if (i8 == 7 || i8 == 8) {
                eg7[] eg7VarArr = rl3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                eg7 eg7Var = eg7VarArr[c];
                if (eg7Var != null) {
                    rl3Var.A0.k(eg7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (lka.o() <= 0) {
            boolean z2 = d21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(wtb.d6));
            H2();
            r5();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tb tbVar;
        rl3 rl3Var;
        jk3 jk3Var = this.H3;
        if (jk3Var != null && jk3Var.c()) {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        } else {
            if (z && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
                this.L0.setVisibility(8);
                this.L0.setBackground(null);
            }
            if (z && this.v2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).w0.c(false);
                }
            }
        }
        if (!z && (rl3Var = this.Z2) != null) {
            rl3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        jk3 jk3Var = this.H3;
        if (jk3Var != null && jk3Var.c()) {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        } else {
            tb tbVar = this.L0;
            if (tbVar != null && tbVar.getVisibility() == 0) {
                tb tbVar2 = this.L0;
                if (z) {
                    tbVar2.setAlpha(1.0f - f);
                } else {
                    tbVar2.setAlpha(f);
                }
            }
        }
        X2();
    }

    public final float p3(boolean z) {
        float f;
        if (z) {
            f = 1.0f - this.b.e;
        } else {
            f = 1.0f;
        }
        return f * (1.0f - t3()) * this.r.e;
    }

    public final void p4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            t31 I = b41.b0(this).I(2131624034, of6.M0(2131746572, null), of6.M0(2131746571, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (userFull != null) {
            int i = userFull.flags2;
            if (tL_birthday == null) {
                userFull.flags2 = i & (-33);
            } else {
                userFull.flags2 = i | 32;
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().l2(userFull, false);
        }
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = of6.M0(2131746568, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131746569, null);
                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                showDialog(pdVar);
                return;
            }
            return;
        }
        wt2.v(null, 2131743520, b41.b0(this), 2131624012, 36);
    }

    public final void p5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.p5(boolean):void");
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            V4(true);
            return;
        }
        this.g4 = null;
        this.f4 = false;
        V4(false);
        Z4(1.0f);
    }

    @Override
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i >= ql3VarArr.length) {
                    break;
                }
                ql3VarArr[i].d.getClass();
                i++;
            }
        }
        ek5 ek5Var = this.q0;
        if (ek5Var != null) {
            ek5Var.f(true);
        }
        ek5 ek5Var2 = this.r0;
        if (ek5Var2 != null) {
            ek5Var2.f(true);
        }
        t31.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return ol.M(48.0f) + ol.M(81.0f);
        }
        return ol.M(48.0f);
    }

    public final void q4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
        updatebirthday.flags |= 1;
        updatebirthday.birthday = tL_birthday;
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 != null) {
            tL_birthday2 = Y1.birthday;
            Y1.flags2 |= 32;
            Y1.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().j2();
        getConnectionsManager().sendRequest(updatebirthday, new co0(this, Y1, tL_birthday2, (byte) 21), 1024);
        yg7.s1(this.currentAccount).u4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    public final void q5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.q5():void");
    }

    public final int r3() {
        if (this.L) {
            return ol.M(81.0f);
        }
        return 0;
    }

    public final void r4() {
        yg7.s1(this.currentAccount).u4(0L, "BIRTHDAY_SETUP");
        q5();
        t31 K = b41.b0(this).K(2131623982, of6.M0(2131753699, null), of6.M0(2131745210, null), new pi3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        r1a r1aVar;
        nl3 nl3Var;
        boolean z;
        int i;
        try {
            zj3 zj3Var = this.D1;
            if (zj3Var != null && zj3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(wtb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(wtb.y8));
            }
            fl3 fl3Var = this.A0;
            int i2 = 0;
            if (fl3Var != null && (fl3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.B()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = wtb.xi;
                } else {
                    i = wtb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(wtb.Q8), false);
                    this.actionBar.P(getThemedColor(wtb.R8), true);
                }
                if (this.actionBar.B()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(wtb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    ql3[] ql3VarArr = this.f0;
                    if (i2 >= ql3VarArr.length) {
                        break;
                    }
                    ql3 ql3Var = ql3VarArr[i2];
                    if (ql3Var != null && (nl3Var = ql3Var.a) != null) {
                        nl3Var.setGlowColor(getThemedColor(wtb.d6));
                    }
                    i2++;
                }
            }
            yk3 yk3Var = this.D0;
            if (yk3Var != null && (r1aVar = yk3Var.b0) != null) {
                r1aVar.setGlowColor(getThemedColor(wtb.d6));
            }
            bk3 bk3Var = this.E1;
            if (bk3Var != null) {
                bk3Var.setScrimViewBackgroundColor(getThemedColor(wtb.d6));
            }
            ek5 ek5Var = this.q0;
            if (ek5Var != null) {
                ek5Var.i(getThemedColor(wtb.wj));
            }
            ek5 ek5Var2 = this.r0;
            if (ek5Var2 != null) {
                ek5Var2.i(getThemedColor(wtb.wj));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final eg7 s3(ql3 ql3Var) {
        char c;
        if (ql3Var != null) {
            int i = ql3Var.s;
            if (i == 7 || i == 8) {
                eg7[] eg7VarArr = getMessagesController().N;
                if (ql3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return eg7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void s4() {
        yg7.s1(this.currentAccount).u4(0L, "PREMIUM_CHRISTMAS");
        q5();
        t31 G = b41.b0(this).G(2131624034, 4, of6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void s5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.s5(boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            if (this.H0 && !z) {
                gk3Var.setVisibility(0);
            } else {
                gk3Var.setVisibility(8);
            }
        }
        v5(true);
        q5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final float t3() {
        jk3 jk3Var = this.H3;
        if (jk3Var != null && jk3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void t4() {
        yg7.s1(this.currentAccount).u4(0L, "PREMIUM_RESTORE");
        q5();
    }

    public final void t5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.t5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final float u3() {
        return -ol.V1(this.b.e, ol.M(4.0f), ol.M(48.0f));
    }

    public final void u4() {
        String str;
        yg7 s1 = yg7.s1(this.currentAccount);
        if (this.C3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        s1.u4(0L, str);
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        qs4 qs4Var = this.u0;
        if (qs4Var != null) {
            qs4Var.setTranslationY(f);
        }
        qs4 qs4Var2 = this.v0;
        if (qs4Var2 != null) {
            qs4Var2.setTranslationY(f - ol.M(52.0f));
            ek5 ek5Var = this.q0;
            if (ek5Var != null) {
                ek5Var.setTranslationY(f - ol.M(52.0f));
            }
        }
    }

    @Override
    public final void v() {
        R4(true, true);
    }

    public final wbb v3() {
        return getMessagesController().O1();
    }

    public final void v4() {
        yg7.s1(this.currentAccount).u4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2;
        boolean z3 = this.n2;
        if ((!z3 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && ((!this.l2 || z3) && !this.a4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        qs4 qs4Var = this.u0;
        if (qs4Var != null) {
            qs4Var.e(z2, z);
        }
        qs4 qs4Var2 = this.v0;
        if (qs4Var2 != null) {
            qs4Var2.e(z2, z);
        }
    }

    public final UndoView w3() {
        j3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            kl3 kl3Var = (kl3) this.fragmentView;
            kl3Var.removeView(undoViewArr[0]);
            kl3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void w4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.w4():void");
    }

    public final void w5(boolean z, boolean z2) {
        boolean z3;
        int i;
        if (this.o0 != null) {
            r7 r7Var = this.n0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().H.size()) {
                        if (getFileLoader().U(((s87) getDownloadController().H.get(i2)).S0())) {
                            z3 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z3 = false;
                        break;
                    }
                }
                if (getDownloadController().J.size() <= 0 && !z3 && (this.h0.getVisibility() != 0 || this.h0.getAlpha() != 1.0f || z2)) {
                    this.j0 = false;
                } else {
                    this.j0 = true;
                }
                T2();
                boolean z5 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i3 = this.f2;
                if (i3 == 3 || i3 == 5) {
                    z4 = true;
                }
                a8 a8Var = this.p0;
                if (z5) {
                    if (z4) {
                        i = 2131748351;
                    } else {
                        i = 2131748350;
                    }
                } else {
                    i = 2131748349;
                }
                a8Var.setSubtext(of6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final eg7 x3() {
        ql3[] ql3VarArr = this.f0;
        if (ql3VarArr != null && ql3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (eg7) T0.get(i);
            }
        }
        return null;
    }

    public final void x5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = wtb.v8;
            } else {
                i = wtb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = wtb.y8;
            aVar.L(lo2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(lo2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = wtb.t8;
            } else {
                i2 = wtb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(lo2.f(this.z1, themedColor2, getThemedColor(wtb.z8)), false);
        }
    }

    public final boolean y3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            yg7 messagesController = getMessagesController();
            messagesController.getClass();
            if (lka.l1 && messagesController.R.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void y4(long j) {
        boolean z;
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(j2);
        int i = 0;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(dialog.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        if ((!this.actionBar.B() || this.actionBar.C(null)) && H4(this.f0[0], dialog)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (z) {
            U4(true, true);
            I2();
            if (this.T1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.T1.size()) {
                        break;
                    } else if (((TLRPC.Dialog) this.T1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i2 < 0) {
                    U4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().u2(j2) || getMessagesController().B2(j2)) {
            yg7 messagesController = getMessagesController();
            oj7 messagesStorage = messagesController.getMessagesStorage();
            ae7 ae7Var = new ae7(messagesController, j2);
            uq3 uq3Var = messagesStorage.a;
            kg2 kg2Var = new kg2(messagesStorage, j2, ae7Var, (byte) 5);
            j2 = j2;
            uq3Var.c(kg2Var);
        }
        getMessagesController().v3(j2, 0L);
        yg7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.q3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        gka gkaVar;
        int i;
        zj3 zj3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (zj3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            z5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750527;
                } else {
                    i = 2131745384;
                }
                String M0 = of6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.R(M0, true, 350L, j63.h);
                }
                if (this.D1.getTag() != null) {
                    this.D1.O0(false, false, false);
                    this.D1.V();
                    this.D1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.D1.getTag() == null) {
                    if (!z3() && this.G2 == null) {
                        this.D1.setFieldText("");
                    }
                    this.D1.setTag(1);
                    if (!this.c4 && (gkaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = of6.M0(2131745144, null);
                        gkaVar.j();
                        gkaVar.G = M02;
                        ((tra) gkaVar.a[0].f).l(M02, false);
                        e1a e1aVar = new e1a(gkaVar, (byte) 24);
                        gkaVar.H = e1aVar;
                        ol.e3(e1aVar, 1000L);
                    }
                }
                this.E1.g(Math.max(1, arrayList.size()), true);
                int i2 = this.U0 + (!TextUtils.isEmpty(this.D1.getFieldText()) ? 1 : 0);
                int size = arrayList.size();
                int i3 = 0;
                long j = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    long longValue = ((Long) obj).longValue();
                    long M1 = getMessagesController().M1(longValue);
                    if (M1 <= 0 && longValue > 0) {
                        M1 = uh3.j(getMessagesController().O2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.J2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(of6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.R(of6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, j63.h);
                }
            }
            this.W3 = arrayList.isEmpty();
        } else if (this.T0 == 10) {
            B3(arrayList.isEmpty());
        }
    }

    public final boolean z3() {
        ArrayList arrayList = this.F2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean z4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.z4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void z5() {
        gka gkaVar = this.I2;
        if (gkaVar != null) {
            int i = this.currentAccount;
            gkaVar.h(i);
            gkaVar.d = xgc.h(k5.a(i).a).e();
            ArrayList arrayList = gkaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            cy3 cy3Var = gkaVar.a[0];
            if (gkaVar.b == 1) {
                ((tra) cy3Var.e).l(gkaVar.c(cy3Var), false);
            }
        }
    }

    @Override
    public final void H() {
    }
}
