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
public class rl3 extends e implements nt7, go4, sa4, pn6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final wh3 H4 = new wh3((byte) 1);
    public static float I4;
    public fl3 A0;
    public ob2 A1;
    public boolean A2;
    public float A3;
    public final ArrayList A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public final RectF C4;
    public yk3 D0;
    public zj3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public tpa E0;
    public bk3 E1;
    public ll3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public gk3 F0;
    public s7 F1;
    public ArrayList F2;
    public cm F3;
    public boolean G;
    public sl3 G0;
    public final TextPaint G1;
    public String G2;
    public mn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public xj3 H1;
    public CharSequence H2;
    public jk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public nla I2;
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
    public ap3 K3;
    public boolean L;
    public tb L0;
    public ul3 L1;
    public boolean L2;
    public ofa L3;
    public boolean M;
    public ny5 M0;
    public tl3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public lk3 N0;
    public m9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public qm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public mgc P1;
    public int P2;
    public final ofa P3;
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
    public bq2 S1;
    public int S2;
    public boolean S3;
    public u31 T;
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
    public qd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public x08 X0;
    public boolean X1;
    public boolean X2;
    public cb3 X3;
    public el3 Y;
    public mh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public j3a Z;
    public mh3 Z0;
    public TLObject Z1;
    public rl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public v2a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final dn0 b;
    public lqc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final dn0 c;
    public xk4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final dn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public bf0 d3;
    public float d4;
    public final dn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public pc0 e3;
    public boolean e4;
    public final dn0 f;
    public ql3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public s7 g0;
    public ee0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final dn0 h;
    public s7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public bs5 h4;
    public rs3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public s7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public u31 k4;
    public s7 l0;
    public s7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public s7 m0;
    public s7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final dn0 n;
    public s7 n0;
    public s7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public u39 o0;
    public s7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public b8 p0;
    public b8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public ok5 q0;
    public b8 q1;
    public String q2;
    public u31 q3;
    public int q4;
    public final dn0 r;
    public ok5 r0;
    public b8 r1;
    public final zj7 r2;
    public final co r3;
    public final ws3 r4;
    public final dn0 s;
    public boolean s0;
    public b8 s1;
    public boolean s2;
    public boolean s3;
    public final k35 s4;
    public boolean t0;
    public b8 t1;
    public boolean t2;
    public boolean t3;
    public final k35 t4;
    public at4 u0;
    public b8 u1;
    public boolean u2;
    public boolean u3;
    public final h35 u4;
    public at4 v0;
    public b8 v1;
    public boolean v2;
    public boolean v3;
    public final jm0 v4;
    public final cbd w;
    public b61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final jm0 w4;
    public boolean x;
    public k02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final jm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final jm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public ij3 z4;

    public rl3(Bundle bundle) {
        super(bundle);
        byte b;
        jm0 jm0Var;
        jm0 jm0Var2;
        jm0 jm0Var3;
        int M;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        j63 j63Var = j63.h;
        this.b = new dn0(1, this, j63Var, 350L, false);
        this.c = new dn0(2, this, j63Var, 350L, false);
        this.d = new dn0(3, this, j63Var, 350L, false);
        this.e = new dn0(4, this, j63Var, 350L, false);
        this.f = new dn0(5, this, j63Var, 350L, false);
        this.h = new dn0(6, this, j63Var, 350L, false);
        this.n = new dn0(7, this, j63Var, 350L, false);
        this.r = new dn0(8, this, j63Var, 350L, false);
        this.s = new dn0(9, this, j63Var, 350L, false);
        this.w = new cbd(new aj3(this, (byte) 7));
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
        this.r3 = new co((int[]) null);
        this.I3 = new yj3(this, (byte) 0);
        this.J3 = new yj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = gd4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        zt3 zt3Var = new zt3((byte) 23);
        ge geVar = new ge(i2, (byte) 5);
        ?? obj = new Object();
        obj.d = new LinkedHashMap();
        obj.a = zt3Var;
        obj.b = (HashSet) hashMap.get(Integer.valueOf(i2));
        obj.c = geVar;
        this.P3 = obj;
        this.Q3 = new aj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new aj3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        this.q4 = -1;
        ArrayList arrayList = new ArrayList();
        this.A4 = arrayList;
        RectF rectF = new RectF();
        this.B4 = rectF;
        RectF rectF2 = new RectF();
        this.C4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        h35 d = this.glassEngine.d(new wi3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            ws3 ws3Var = new ws3(false);
            this.r4 = ws3Var;
            k35 k35Var = new k35(d);
            this.t4 = k35Var;
            k35Var.f = d;
            k35Var.d = ws3Var;
            k35Var.e = -2;
            k35 k35Var2 = new k35(null);
            this.s4 = k35Var2;
            k35Var2.f = d;
            k35Var2.d = ws3Var;
            k35Var2.e = -3;
            jm0Var2 = new jm0(k35Var, k35Var, k35Var);
            this.x4 = jm0Var2;
            jm0Var2.k = true;
            if (rc6.e(262144)) {
                M = pl.M(8.0f);
            } else {
                M = pl.M(48.0f);
            }
            jm0Var2.d = M;
            jm0Var2.e = M;
            jm0Var = new jm0(k35Var2, k35Var2, k35Var2);
            this.v4 = jm0Var;
            jm0Var.k = true;
            int M2 = pl.M(48.0f);
            jm0Var.d = M2;
            jm0Var.e = M2;
            jm0Var3 = new jm0(k35Var2, k35Var2, k35Var2);
            this.w4 = jm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            jm0Var = new jm0(d, d, d);
            this.v4 = jm0Var;
            jm0Var2 = new jm0(d, d, d);
            this.x4 = jm0Var2;
            jm0Var3 = new jm0(d, d, d);
            this.w4 = jm0Var3;
        }
        jm0 jm0Var4 = new jm0(d, d, d);
        this.y4 = jm0Var4;
        n25 n25Var = this.glassEngine;
        jm0Var2.j = n25Var;
        jm0Var.j = n25Var;
        jm0Var3.j = n25Var;
        jm0Var4.j = n25Var;
    }

    public static void C3(bw1 bw1Var, e97 e97Var) {
        CharSequence charSequence;
        if (e97Var != null && e97Var.s2()) {
            try {
                if (!TextUtils.isEmpty(e97Var.z)) {
                    charSequence = e97Var.z;
                } else {
                    charSequence = e97Var.v;
                }
                CharSequence x1 = pl.x1(charSequence, e97Var.a2, null);
                if (x1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) x1;
                    jr4[] jr4VarArr = (jr4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jr4.class);
                    if (jr4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(jr4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(jr4VarArr[0]);
                        for (int i = 1; i < jr4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(jr4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(jr4VarArr[i]);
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
                        bw1Var.Mb(e97Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public static mh3 n3(ql3 ql3Var) {
        nl3 nl3Var = ql3Var.a;
        for (int i = 0; i < nl3Var.getChildCount(); i++) {
            View childAt = nl3Var.getChildAt(i);
            if (childAt instanceof mh3) {
                mh3 mh3Var = (mh3) childAt;
                if (mh3Var.W()) {
                    return mh3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = G4;
        if (!zArr[i]) {
            kh7 s1 = kh7.s1(i);
            if (s1.m2 == 0 && !s1.getUserConfig().T) {
                SharedPreferences sharedPreferences = kh7.s1(s1.currentAccount).Z3;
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
                s1.m2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                    if (i2 == 0) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                    } else if (i2 == 1) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                    } else {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                    }
                    s1.getConnectionsManager().sendRequest(getnotifysettings, new oc7(s1, i2, (byte) 1));
                }
                s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new vb7(s1, (byte) 7));
            }
            if (!s1.getUserConfig().U && !s1.n2) {
                s1.n2 = true;
                s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new vb7(s1, (byte) 12));
            }
            s1.d3(0, 0, 100, true, null);
            if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = s1.w3;
                s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new vb7(s1, (byte) 6));
            }
            s1.o3(0, nic.h(i).f(), false);
            ix2.r(i).f();
            sw6.d0(i).w(false);
            pl.f3(new bf3(k5Var, (byte) 3), 200L);
            Iterator it = s1.B3.iterator();
            while (it.hasNext()) {
                sw6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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
            dn0 dn0Var = this.b;
            el3Var.setBlurredBackgroundVisibility(dn0Var.e);
            float a = kte.a(dn0Var.e);
            bf0 bf0Var = this.d3;
            if (bf0Var != null) {
                bf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                bf0 bf0Var2 = this.d3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                bf0Var2.setVisibility(i3);
            }
            if (this.w0 != null) {
                float T1 = pl.T1(0.9f, 1.0f, a);
                this.w0.setScaleX(T1);
                this.w0.setScaleY(T1);
                this.w0.setAlpha(a);
                b61 b61Var = this.w0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                b61Var.setVisibility(i2);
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

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof mh3) {
                ((mh3) view).d0(false, true);
            } else if (view instanceof t19) {
                ((t19) view).w(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof mh3) {
            ((mh3) view).d0(true, true);
        } else if (view instanceof t19) {
            ((t19) view).w(true, true);
        }
        return true;
    }

    public final void A3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        ee0 ee0Var = this.g1;
        if (ee0Var != null) {
            ee0Var.c(true, 0.0f);
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            fl3Var.c(lvb.K8, lvb.I8, lvb.J8, lvb.L8, lvb.d6);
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
        float max = Math.max(0.0f, pl.M(i + 48) + this.O);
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
                qg7 qg7Var = (qg7) arrayList.get(i3);
                ri4.z0(qg7Var, qg7Var.g, qg7Var.b, qg7Var.c, qg7Var.n, qg7Var.m, qg7Var.h, qg7Var.i, qg7Var.j, false, false, true, true, false, this, null);
                i3++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().y4(this.Y2, 0L, null);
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
        int i5 = kh7.u5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        G5(196608 | i6, true);
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !bjc.B(user) && !bjc.z(user)) {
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
                e97 e97Var = (e97) obj;
                if (e97Var.F0() != null && e97Var.F0().size >= 157286400) {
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
            e97 e97Var2 = (e97) obj2;
            if (e97Var2.F0() != null && e97Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override
    public final k35 B() {
        return this.t4;
    }

    public final void B2(vk4 vk4Var) {
        yk3 yk3Var;
        if (this.s3 && (yk3Var = this.D0) != null) {
            ArrayList arrayList = yk3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (vk4Var.b((vk4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(vk4Var);
            el3 el3Var = this.Y;
            ArrayList arrayList2 = el3Var.H;
            arrayList2.add(vk4Var);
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
                ok5 ok5Var = this.q0;
                if (ok5Var != null) {
                    ok5Var.f(true);
                }
                ok5 ok5Var2 = this.r0;
                if (ok5Var2 != null) {
                    ok5Var2.f(true);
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
        ly0 i4 = xq8.i(getParentActivity(), false, 1, null);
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
        if (tla.l1) {
            i2 = 2131231003;
        } else {
            i2 = 2131231007;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = ag6.M0(2131748425, null);
        } else {
            str = null;
        }
        if (tla.l1) {
            i3 = 2131746920;
        } else {
            i3 = 2131749070;
        }
        CharSequence[] charSequenceArr = {str, ag6.M0(i3, null)};
        p30 p30Var = new p30(this, (byte) 1);
        i4.L = charSequenceArr;
        i4.M = iArr;
        i4.K = p30Var;
        showDialog(i4);
    }

    public final void B5(TLRPC.User user, boolean z) {
        cm cmVar;
        hvb hvbVar;
        gk3 gk3Var = this.F0;
        cm cmVar2 = null;
        if (gk3Var != null && (cmVar = gk3Var.b0) != null && gk3Var.r0 != null) {
            Long i = bjc.i(user);
            if (i != null) {
                cmVar.j(i.longValue(), z);
                cmVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    kh7.s1(gk3Var.f);
                    if (kh7.F2(user)) {
                        if (gk3Var.O0 == null) {
                            gk3Var.O0 = gk3Var.getContext().getResources().getDrawable(2131232315).mutate();
                            gk3Var.O0 = new dm(pl.M(18.0f), pl.M(18.0f), gk3Var.O0);
                        }
                        Drawable drawable = gk3Var.O0;
                        int i2 = lvb.qi;
                        rl3 rl3Var = gk3Var.f0;
                        if (rl3Var != null) {
                            hvbVar = rl3Var.getResourceProvider();
                        } else {
                            hvbVar = null;
                        }
                        jwb.x(gk3Var, drawable, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
                        cmVar.g(gk3Var.O0, z);
                        cmVar.m(false, z);
                    }
                }
                cmVar.g(null, z);
                cmVar.m(false, z);
            }
            cmVar.k(Integer.valueOf(gk3Var.f(lvb.qi)));
            gk3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = bjc.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new vi3(this, (byte) 1));
                g8a.s(this.currentAccount);
            } else {
                if (user != null) {
                    kh7.s1(this.currentAccount);
                    if (kh7.F2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232315).mutate();
                            this.M3 = new dm(pl.M(18.0f), pl.M(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(lvb.qi);
                        this.E4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new vi3(this, (byte) 2));
                        g8a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            cm cmVar3 = this.F3;
            int i4 = lvb.qi;
            cmVar3.k(Integer.valueOf(getThemedColor(i4)));
            mn mnVar = this.G3;
            if (mnVar != null) {
                mnVar.setColor(getThemedColor(i4));
            }
            lk3 lk3Var = this.N0;
            if (lk3Var != null && (lk3Var.getContentView() instanceof g8a)) {
                gta titleTextView = this.actionBar.getTitleTextView();
                g8a g8aVar = (g8a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    cm cmVar4 = this.F3;
                    if (rightDrawable == cmVar4) {
                        cmVar2 = cmVar4;
                    }
                }
                g8aVar.y(cmVar2, titleTextView);
            }
        }
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && av7.z0(parentActivity)) {
                if (z) {
                    showDialog(new av7(parentActivity, !d4f.a(), new bj3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    qd qdVar = rj.v(parentActivity, new oi3(this, (byte) 1)).a;
                    this.V1 = qdVar;
                    showDialog(qdVar);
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
            } else if ((i <= 28 || e21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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

    public final void C4(android.view.View r27, int r28, defpackage.sd9 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.C4(android.view.View, int, sd9):void");
    }

    public final void C5() {
        ok5 ok5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (ok5Var = this.q0) != null) {
                ok5Var.w();
            }
            this.R3 = l5;
        }
        at4 at4Var = this.u0;
        if (at4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            at4Var.setImageResource(2131231201);
            this.u0.setContentDescription(ag6.M0(2131751311, null));
            return;
        }
        at4Var.setImageResource(2131231112);
        this.u0.setContentDescription(ag6.M0(2131748013, null));
    }

    public final void D2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                nla nlaVar = new nla(getParentActivity(), getResourceProvider());
                this.I2 = nlaVar;
                nlaVar.setLayoutClickListener(new vi3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new wi3(this, (byte) 11));
                zj3 zj3Var = this.D1;
                nla nlaVar2 = this.I2;
                if (nlaVar2 == null) {
                    zj3Var.getClass();
                } else {
                    zj3Var.v2 = nlaVar2;
                    zj3Var.addView(nlaVar2, 0, j0f.e(-1, 48, 51));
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
                    nla nlaVar3 = this.I2;
                    nlaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        nlaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        nla nlaVar4 = this.I2;
                        nlaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            nlaVar4.e(charSequence2, true);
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
                i = 2131745134;
            }
            zj3Var2.setOverrideHint(ag6.M0(i, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.l2(false, false);
            }
            z5();
        }
    }

    public final void D3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.D3(int):void");
    }

    public final boolean D4(View view, int i, float f, sd9 sd9Var) {
        z3a z3aVar;
        long j;
        z3a z3aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof qm3) && sd9Var.d(i) != 21) {
            if (!this.actionBar.C() && !pl.Q1() && !this.n2 && (view instanceof mh3)) {
                mh3 mh3Var = (mh3) view;
                if (!getMessagesController().v2(mh3Var.getDialogId()) && !this.H3.c() && mh3Var.Z(f)) {
                    return c5(mh3Var);
                }
            }
            jk3 jk3Var = this.H3;
            if (jk3Var == null || !jk3Var.c()) {
                yk3 yk3Var = this.D0;
                boolean z = true;
                if (yk3Var != null && sd9Var == (z3aVar2 = yk3Var.e0)) {
                    Object I = z3aVar2.I(i);
                    yk3 yk3Var2 = this.D0;
                    if (!yk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ag6.M0(2131752011, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                qdVar.U = ag6.a0("ClearSearchSingleChatAlertText", null, 2131752010, tr4.j(this.currentAccount, chat, false));
                            } else {
                                qdVar.U = ag6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                qdVar.U = ag6.a0("ClearSearchSingleChatAlertText", null, 2131752010, ag6.M0(2131745573, null));
                            } else {
                                qdVar.U = ag6.a0("ClearSearchSingleUserAlertText", null, 2131752008, ix2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            qdVar.U = ag6.a0("ClearSearchSingleUserAlertText", null, 2131752008, ix2.m(0, X1.first_name, X1.last_name));
                            E = uh3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(ag6.M0(2131752012, null), new h12(this, E, (byte) 1));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        showDialog(qdVar);
                        TextView textView = (TextView) qdVar.c(-1);
                        if (textView != null) {
                            jwb.X(textView, lvb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    yk3Var = yk3Var2;
                }
                if (yk3Var != null && sd9Var == (z3aVar = yk3Var.e0)) {
                    if (this.n2) {
                        C4(view, i, sd9Var);
                        return false;
                    }
                    if ((view instanceof t19) && !z3aVar.N(i)) {
                        j = ((t19) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        h5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((cm3) sd9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && H5(dialog.id)) {
                                if (this.T0 == 1 && e3() && this.o2 && getMessagesController().v2(dialog.id)) {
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
                                    f7c f7cVar = new f7c(bundle);
                                    f7cVar.M0 = this;
                                    presentFragment(f7cVar);
                                    return false;
                                }
                                A2(dialog.id, view);
                                y5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            B4(view);
                            return false;
                        } else if (!this.actionBar.C() || !H3(dialog)) {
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
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-pl.M(81.0f))) - pl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                gk3 gk3Var2 = this.F0;
                gk3Var2.setClipTop((int) (pl.m - gk3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / pl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-pl.M(81.0f)) - pl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - pl.M(8.0f));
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
            aVar.getTitlesContainer().setPivotY(pl.m);
            this.actionBar.getTitlesContainer().setPivotX(pl.M(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-pl.M(30.0f));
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
        return Arrays.asList(new fo4(ag6.M0(2131751605, null)), new fo4(ag6.M0(2131752033, null), new pi3(this, (byte) 28)), new fo4(ag6.M0(2131751606, null), new pi3(this, (byte) 29)));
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
                    sb.append(ag6.M0(2131745573, null));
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
            return ag6.a0(null, null, 2131745111, sb.toString());
        }
        return ag6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
            if (nic.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new b23((byte) 12));
        ny5 K = ny5.K(this, view);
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
                int i3 = lvb.i6;
                Drawable Y = lvb.Y(getThemedColor(i3), 0, 0);
                fwb M = jwb.M(i3);
                hvb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                jwb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = nic.h(intValue).f();
                pc0 pc0Var = new pc0((hvb) null);
                pc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, j0f.t(34, 34, 16, 12, 0, 0, 0));
                bf0 bf0Var = new bf0(getParentActivity());
                if (z) {
                    bf0Var.setScaleX(0.833f);
                    bf0Var.setScaleY(0.833f);
                }
                bf0Var.setRoundRadius(pl.M(16.0f));
                bf0Var.getImageReceiver().d = intValue;
                bf0Var.g(f, pc0Var);
                dl3Var.addView(bf0Var, j0f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                jwb.X(textView, lvb.j5, getResourceProvider());
                textView.setText(bjc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, j0f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ie(this, intValue, K, (byte) 7));
                K.r(linearLayout, j0f.o(230, 48));
            }
        }
        ShapeDrawable b0 = lvb.b0(pl.M(24.0f), getThemedColor(lvb.d6));
        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
        K.F.set(-pl.M(4.0f), -pl.M(4.0f), -pl.M(4.0f), -pl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -pl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        mdb v3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            jk3 jk3Var = this.H3;
            if ((jk3Var == null || !jk3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.C() && !this.n2) {
                bjb bjbVar = bjb.H2;
                int i2 = 0;
                if ((bjbVar != null && bjbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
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
                        ofFloat.addUpdateListener(new af0(this, (byte) 4));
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
                        this.A3 = -pl.M(81.0f);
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
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + pl.M(9.0f) + pl.M(7.0f) + pl.M(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return pl.M(72.0f) + i2;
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
            ((u89) ((pc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            bs5 bs5Var = new bs5(0, true, true);
            this.h4 = bs5Var;
            bs5Var.I = true;
            bs5Var.a = this;
            bs5Var.b = new cl3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(nic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = nic.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        w22 w22Var = this.h4.c;
        if (w22Var != null) {
            w22Var.O();
        }
        bs5 bs5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        bs5Var2.n(z, new pi3(this, (byte) 5), new ri3(this, (byte) 0), 0);
    }

    public final void F5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            qg7 x3 = x3();
            this.U3 = -1;
            boolean z3 = false;
            if (x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(x3)) {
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
        if (!bjc.w(X1)) {
            return false;
        }
        ArrayList l = kh7.s1(this.currentAccount).j4.l(-X1.id);
        if ((l != null && !l.isEmpty()) || !kh7.s1(this.currentAccount).j4.e(-X1.id)) {
            return false;
        }
        return true;
    }

    public final void G4() {
        if (!this.R3) {
            ok5 ok5Var = this.r0;
            if (ok5Var != null) {
                if (ok5Var.W) {
                    return;
                }
                pl.D2(ok5Var);
            }
            SpannableStringBuilder P2 = pl.P2(ag6.N0("StoriesPremiumHint2").replace('\n', ' '), lvb.xj, 0, new aj3(this, (byte) 16), null);
            ok5 ok5Var2 = new ok5(getParentActivity(), 2);
            ok5Var2.r(8.0f);
            ok5Var2.d = 8000L;
            ok5Var2.j(true);
            ok5Var2.q(true);
            ok5Var2.h = pl.q.x - pl.M(148.0f);
            ok5Var2.u(P2);
            ok5Var2.o(1.0f, -40.0f);
            ok5Var2.i(getThemedColor(lvb.wj));
            this.r0 = ok5Var2;
            ok5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, j0f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        ok5 ok5Var3 = this.q0;
        if (ok5Var3 != null) {
            ok5Var3.f(true);
        }
        ky n = kh7.s1(this.currentAccount).O1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new u86(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        bjb D = bjb.D(getParentActivity(), this.currentAccount);
        D.y = new ak3(this);
        D.R(null);
    }

    public final void G5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.G5(int, boolean):void");
    }

    public final void H2() {
        int themedColor;
        bq8 bq8Var;
        vj3 vj3Var;
        z3a z3aVar;
        bwb bwbVar;
        yk3 yk3Var = this.D0;
        if (yk3Var != null && (z3aVar = yk3Var.e0) != null && (bwbVar = z3aVar.l0) != null) {
            int childCount = bwbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = bwbVar.getChildAt(i);
                if (childAt instanceof ik5) {
                    ik5 ik5Var = (ik5) childAt;
                    pc0 pc0Var = ik5Var.c;
                    boolean D = uh3.D(ik5Var.f);
                    int i2 = ik5Var.h;
                    if (D) {
                        TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(ik5Var.f));
                        ik5Var.e = X1;
                        pc0Var.q(X1);
                    } else {
                        pc0Var.p(kh7.s1(i2).M0(Long.valueOf(-ik5Var.f)));
                        ik5Var.e = null;
                    }
                    ik5Var.c(true);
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
            aVar.M(getThemedColor(lvb.G8), true);
            this.actionBar.N(getThemedColor(lvb.E8), false, true);
            this.actionBar.N(getThemedColor(lvb.F8), true, true);
            this.actionBar.O(getThemedColor(lvb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(lvb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            cm cmVar = this.F3;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(themedColor2));
            }
            mn mnVar = this.G3;
            if (mnVar != null) {
                mnVar.setColor(themedColor2);
            }
        }
        qm3 qm3Var = this.O1;
        if (qm3Var != null) {
            lvb.F1(qm3Var.getBackground(), lvb.w0(null, lvb.i6, false), true);
        }
        s7 s7Var = this.n0;
        if (s7Var != null) {
            s7Var.setIconColor(getThemedColor(lvb.v8));
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.updateColors();
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            hm0 hm0Var = fl3Var.G0;
            if (hm0Var != null) {
                hm0Var.updateColors();
            }
            hp0 hp0Var = fl3Var.A0;
            if (hp0Var != null) {
                hp0Var.e();
            }
            fl3Var.invalidate();
        }
        xk4 xk4Var = this.c0;
        if (xk4Var != null) {
            xk4Var.updateColors();
        }
        yk3 yk3Var2 = this.D0;
        if (yk3Var2 != null && (bq8Var = yk3Var2.s0) != null) {
            bq8Var.c();
        }
        lqc lqcVar = this.b0;
        if (lqcVar != null) {
            lqcVar.updateColors();
        }
        v2a v2aVar = this.a0;
        if (v2aVar != null) {
            v2aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = mo2.o(getThemedColor(lvb.d6), 100);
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
        at4 at4Var = this.u0;
        if (at4Var != null) {
            at4Var.updateColors();
        }
        at4 at4Var2 = this.v0;
        if (at4Var2 != null) {
            at4Var2.updateColors();
        }
        int i4 = lvb.d6;
        this.u4.a(getThemedColor(i4));
        ul3 ul3Var = this.L1;
        if (ul3Var != null) {
            ul3Var.updateColors();
        }
        tl3 tl3Var = this.M1;
        if (tl3Var != null) {
            tl3Var.setColor(lvb.w0(null, i4, false));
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
        if (this.E3 != null && (themedColor = getThemedColor(lvb.Xl)) != this.D4) {
            this.D4 = themedColor;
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
            qg7 qg7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.D(null))) {
                qg7[] qg7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                qg7Var = qg7VarArr[c];
            }
            if (qg7Var != null) {
                if (qg7Var.j.indexOfKey(dialog.id) >= 0) {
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
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(ql3Var)) {
                    return true;
                }
                qg7 s3 = s3(ql3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = kh7.u5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (uh3.B(j) && (a1 = kh7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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
        rj.r0(this, ag6.M0(2131744982, null), ag6.M0(2131744974, null), null);
        return false;
    }

    public final void I2() {
        pl.f3(new pi3(this, (byte) 7), 300L);
    }

    public final boolean I3(int i) {
        char c;
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            kh7 messagesController = getMessagesController();
            qg7[] qg7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.u2(qg7VarArr[c])) {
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
        qg7 s3 = s3(ql3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = kh7.u5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void J(float f, int i) {
        s7 s7Var;
        if (i == 3 && (s7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) s7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (tla.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = sw6.d0(this.currentAccount).E;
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
                            ze4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final boolean J2(ql3 ql3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int q3 = q3();
            int r3 = r3();
            if (i != 0 && i != q3 && i != r3 && ql3Var.a.canScrollVertically(-1)) {
                if (r3 < i && i < q3) {
                    int M = pl.M(48.0f);
                    int i2 = i - r3;
                    int i3 = M / 2;
                    xp xpVar = ql3Var.b;
                    if (i2 < i3) {
                        xpVar.z(-i2);
                        return true;
                    }
                    xpVar.z(M - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / pl.M(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                xp xpVar2 = ql3Var.b;
                if (i4 < 0) {
                    xpVar2.z(-i);
                    return true;
                }
                xpVar2.z(r3 - i);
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
        if (pl.Q1()) {
            getNotificationCenter().k(rt7.s, Long.valueOf(j));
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
                        TLRPC.Chat M02 = kh7.s1(this.currentAccount).M0(Long.valueOf(j2));
                        if ((ne2.n(M02) || M02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M03 = ag6.M0(2131745268, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M03;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        qdVar.U = ag6.M0(2131743685, null);
                    } else if (i3 == 2) {
                        qdVar.U = ag6.M0(2131746261, null);
                    } else {
                        qdVar.U = ag6.M0(2131752406, null);
                    }
                    alertDialog$Builder.g(ag6.M0(2131747505, null), null);
                    showDialog(qdVar);
                    return false;
                }
                return true;
            } else if (uh3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M04 = ag6.M0(2131745268, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M04;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        qdVar2.U = ag6.M0(2131743684, null);
                    } else if (i4 != 0) {
                        qdVar2.U = ag6.M0(2131746850, null);
                    } else {
                        qdVar2.U = ag6.M0(2131748850, null);
                    }
                    alertDialog$Builder2.g(ag6.M0(2131747505, null), null);
                    showDialog(qdVar2);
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
        bq2 bq2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        ul3 ul3Var = this.L1;
        if (ul3Var != null && (bq2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            ul3Var.j(bq2Var, z2, z);
            this.S1.setTitle(ag6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final void L3() {
        b31 b31Var = new b31(getParentActivity(), this.resourceProvider);
        b31Var.h(2131624009, new String[0]);
        b31Var.b.setText(ag6.M0(2131742310, null));
        u31.g(this, b31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, qg7 qg7Var, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        boolean L3;
        int i4 = 0;
        if (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int K0 = this.f0[0].c.K0();
        if (qg7Var != null) {
            int i5 = qg7Var.j.get(j, Integer.MIN_VALUE);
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
        if (qg7Var != null) {
            LongSparseIntArray longSparseIntArray = qg7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(qg7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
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
                    pl.f3(new pi3(this, (byte) 26), 200L);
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
        rfc G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = ps0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.Q2(j);
            }
            presentFragment(f0);
        } else if (obj instanceof e97) {
            e97 e97Var = (e97) obj;
            Bundle bundle = new Bundle();
            int i3 = (e97.B0(e97Var.k) > 0L ? 1 : (e97.B0(e97Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = e97Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", e97.B0(message));
            } else {
                bundle.putLong("chat_id", -e97.B0(message));
            }
            bundle.putInt("message_id", e97Var.f1());
            bw1 bw1Var = new bw1(bundle);
            C3(bw1Var, e97Var);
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
        createBitmap.eraseColor(getThemedColor(lvb.d6));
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
        u3a u3aVar = this.D0.r0;
        if (i >= u3aVar.a0 && i < u3aVar.b0) {
            rfc G = u3aVar.G(i);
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
            String M0 = ag6.M0(2131754165, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.a0(null, null, 2131754164, "\"" + bjc.r(user) + "\"");
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            alertDialog$Builder.j(ag6.M0(2131745995, null), new e92(this, (TLRPC.User) obj, (byte) 24));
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
        if (view instanceof q95) {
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
        if (i3 == 15 && (view instanceof dsb)) {
            ql3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = zt2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            ah5 ah5Var = new ah5(l);
            ah5Var.Z = new tj3(this);
            presentFragment(ah5Var);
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
                qg7 qg7Var = getMessagesController().N[ql3Var.s - 7];
                if (qg7Var != null) {
                    int i5 = qg7Var.a;
                    ?? mz0Var = new mz0(this, false);
                    mz0Var.P1 = -1;
                    mz0Var.T1 = "";
                    mz0Var.U1 = new ArrayList();
                    mz0Var.W1 = "";
                    mz0Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    mz0Var.Z1 = arrayList;
                    mz0Var.q2 = -1;
                    mz0Var.t2 = -5;
                    mz0Var.P1 = i5;
                    mz0Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    mz0Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((qg7) arrayList2.get(i4)).a == i5) {
                                mz0Var.T1 = ((qg7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    mz0Var.V0();
                    showDialog(mz0Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((mh3) view).Z1;
            pl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, ql3Var.d);
    }

    public final void O4(ql3 ql3Var) {
        int i;
        vn4 vn4Var;
        if (ql3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ql3Var.d.w;
        if (ql3Var.s == 0 && y3() && ql3Var.a.getChildCount() == 0 && ql3Var.w == 2) {
            ((g96) ql3Var.a.getLayoutManager()).g1(1, (int) this.O);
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
                vn4Var = ql3Var.x;
            } else {
                vn4Var = null;
            }
            nl3Var.setEmptyView(vn4Var);
        } catch (Exception e) {
            ef4.g(e, true);
        }
        M2(ql3Var);
    }

    public final void P2() {
        ob2 ob2Var = this.A1;
        if (ob2Var != null) {
            ob2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + pl.M(9.0f) + pl.M(7.0f));
        }
    }

    public final void P3() {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).w()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(zj7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.r(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (kh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(zt2.l("destroyAfterSelect", true)));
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
            float T1 = pl.T1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(T1);
            this.A0.setScaleY(T1);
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
        kh7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    public final void Q4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.Q4(int):void");
    }

    public final void R2() {
        int i;
        int i2;
        float f = this.n.e;
        float T1 = pl.T1(0.2f, 1.0f, f);
        bk3 bk3Var = this.E1;
        int i3 = 8;
        if (bk3Var != null) {
            bk3Var.setScaleX(T1);
            this.E1.setScaleY(T1);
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

    public final void R3(qd[] qdVarArr) {
        xq2.e(qdVarArr, this, this.currentAccount, this.b3);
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
            i2 = -pl.M(81.0f);
        } else {
            i2 = 0;
        }
        ql3[] ql3VarArr = this.f0;
        if (z) {
            p07 p07Var = ql3VarArr[0].r;
            p07Var.b = 1;
            p07Var.n(i, i2, false, false);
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
        at4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e)));
    }

    public final void S3(qd qdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            wt wtVar = new wt(this, j, (byte) 14);
            Pattern pattern = rj.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = nic.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    jwb.X(textView, lvb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (ag6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    pc0 pc0Var = new pc0((hvb) null);
                    pc0Var.s(pl.M(12.0f));
                    bf0 bf0Var = new bf0(parentActivity);
                    bf0Var.setRoundRadius(pl.M(20.0f));
                    if (ag6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(bf0Var, j0f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    tg4.x(textView2, lvb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (ag6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(ag6.M0(2131748991, null));
                    boolean z = ag6.a0;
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
                    frameLayout.addView(textView2, j0f.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (ag6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, j0f.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (bjc.B(user)) {
                            pc0Var.p = 0.8f;
                            pc0Var.f(12);
                            bf0Var.n(null, null, pc0Var, user);
                        } else if (user.id == e2) {
                            pc0Var.p = 0.8f;
                            pc0Var.f(1);
                            bf0Var.n(null, null, pc0Var, user);
                        } else {
                            pc0Var.p = 1.0f;
                            pc0Var.q(user);
                            bf0Var.g(user, pc0Var);
                        }
                    } else {
                        pc0Var.p(chat);
                        bf0Var.g(chat, pc0Var);
                    }
                    textView.setText(pl.U2(str));
                    alertDialog$Builder.j(ag6.M0(2131749011, null), new m0(wtVar, (byte) 10));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        rj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(rt7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        j3a j3aVar = this.Z;
        if (j3aVar != null) {
            j3aVar.b(true);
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
        at4.d(this.h0, wub.C(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        if (tla.q.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        at4.d(this.g0, wub.C(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final void U3() {
        if (this.f0 == null) {
            return;
        }
        if (!this.U1 && !this.isPaused) {
            this.S3 = false;
            getMessagesController().i5(null);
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
        at4.d(this.k0, wub.C(f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            gk3Var.invalidate();
        }
    }

    public final void V3(int i, ny5 ny5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            ny5Var.v();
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
        if (tla.o() > 1 && rc6.e(32768)) {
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
        at4.d(this.m0, wub.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final void W3() {
        kh7.s1(this.currentAccount).j0(null);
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
            u31 u31Var = this.q3;
            if (u31Var != null) {
                u31Var.l();
            }
            if (this.G3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                mn mnVar = this.G3;
                float f2 = (int) f;
                float f3 = mnVar.f;
                mnVar.h = f2;
                mnVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(p1f.a(currentActionBarHeight, 0.0f, 1.0f));
                mn mnVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                mnVar2.setVisibility(i);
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
                tla.m(this.currentAccount);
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
        ap3 ap3Var = this.K3;
        if (ap3Var != null) {
            ((qn6) ap3Var.a).F.a(z, true);
        }
    }

    public final void X3() {
        if (this.h4.g()) {
            kh7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        if (tla.o() != 0) {
            rc6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        S2();
        at4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final void Y3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        HashSet hashSet2;
        if (i == 102) {
            getMessagesController().l0 = true;
            if (z) {
                hashSet2 = hashSet;
            } else {
                hashSet2 = null;
            }
            K4(arrayList, i, false, false, hashSet2);
            kh7 messagesController = getMessagesController();
            messagesController.l0 = false;
            messagesController.getNotificationCenter().k(rt7.r, Boolean.TRUE);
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
            i = 2131745378;
        } else {
            i = 2131745485;
        }
        String M0 = ag6.M0(i, null);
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
        if (tla.o() <= 0) {
            boolean z = e21.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (tla.o() > 1 && rc6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-pl.M(40.0f));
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
            float f4 = (-pl.M(4.0f)) * f3;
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
        float a = 1.0f - p1f.a(((-this.O) - r3()) / pl.M(48.0f), 0.0f, 1.0f);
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
        bundle.putLong("user_id", nic.h(this.currentAccount).e());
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
            if (f > pl.M(90.0f) && !this.V) {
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
        hashSet.add(Integer.valueOf(lvb.Zk));
        hashSet.add(Integer.valueOf(lvb.Yk));
        hashSet.add(Integer.valueOf(lvb.dl));
        hashSet.add(Integer.valueOf(lvb.cl));
        hashSet.add(Integer.valueOf(lvb.bl));
        hashSet.add(Integer.valueOf(lvb.al));
        hashSet.add(Integer.valueOf(lvb.Ti));
        hashSet.add(Integer.valueOf(lvb.g8));
        hashSet.add(Integer.valueOf(lvb.Ne));
        hashSet.add(Integer.valueOf(lvb.Jj));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Me));
        hashSet.add(Integer.valueOf(lvb.Le));
        hashSet.add(Integer.valueOf(lvb.Ke));
        hashSet.add(Integer.valueOf(lvb.Je));
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.xj));
        hashSet.add(Integer.valueOf(lvb.T8));
        hashSet.add(Integer.valueOf(lvb.f9));
        hashSet.add(Integer.valueOf(lvb.W8));
        hashSet.add(Integer.valueOf(lvb.V8));
        hashSet.add(Integer.valueOf(lvb.U8));
        hashSet.add(Integer.valueOf(lvb.S9));
        hashSet.add(Integer.valueOf(lvb.R9));
        hashSet.add(Integer.valueOf(lvb.g9));
        hashSet.add(Integer.valueOf(lvb.m9));
        hashSet.add(Integer.valueOf(lvb.Zl));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.e9));
        hashSet.add(Integer.valueOf(lvb.d9));
        hashSet.add(Integer.valueOf(lvb.c9));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.M7));
        hashSet.add(Integer.valueOf(lvb.N7));
        hashSet.add(Integer.valueOf(lvb.h9));
        hashSet.add(Integer.valueOf(lvb.n9));
        hashSet.add(Integer.valueOf(lvb.l9));
        hashSet.add(Integer.valueOf(lvb.Y8));
        hashSet.add(Integer.valueOf(lvb.o9));
        hashSet.add(Integer.valueOf(lvb.j9));
        hashSet.add(Integer.valueOf(lvb.k9));
        hashSet.add(Integer.valueOf(lvb.L7));
        hashSet.add(Integer.valueOf(lvb.b8));
        hashSet.add(Integer.valueOf(lvb.a8));
        hashSet.add(Integer.valueOf(lvb.Z7));
        hashSet.add(Integer.valueOf(lvb.Y7));
        hashSet.add(Integer.valueOf(lvb.X7));
        hashSet.add(Integer.valueOf(lvb.W7));
        hashSet.add(Integer.valueOf(lvb.V7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.K7));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.p6));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.k7));
        hashSet.add(Integer.valueOf(lvb.qk));
        hashSet.add(Integer.valueOf(lvb.Z5));
        hashSet.add(Integer.valueOf(lvb.B9));
        hashSet.add(Integer.valueOf(lvb.z9));
        hashSet.add(Integer.valueOf(lvb.A9));
        hashSet.add(Integer.valueOf(lvb.y9));
        hashSet.add(Integer.valueOf(lvb.x9));
        hashSet.add(Integer.valueOf(lvb.w9));
        hashSet.add(Integer.valueOf(lvb.v9));
        hashSet.add(Integer.valueOf(lvb.u9));
        hashSet.add(Integer.valueOf(lvb.t9));
        hashSet.add(Integer.valueOf(lvb.s9));
        hashSet.add(Integer.valueOf(lvb.r9));
        hashSet.add(Integer.valueOf(lvb.q9));
        hashSet.add(Integer.valueOf(lvb.p9));
        hashSet.add(Integer.valueOf(lvb.i9));
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.b9));
        hashSet.add(Integer.valueOf(lvb.a9));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.U9));
        hashSet.add(Integer.valueOf(lvb.T9));
        hashSet.add(Integer.valueOf(lvb.yi));
        hashSet.add(Integer.valueOf(lvb.I5));
        hashSet.add(Integer.valueOf(lvb.E8));
        hashSet.add(Integer.valueOf(lvb.G8));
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
            float T1 = pl.T1(0.98f, 1.0f, f2);
            this.a0.setScaleX(T1);
            this.a0.setScaleY(T1);
            this.a0.setAlpha(f2);
            v2a v2aVar = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            v2aVar.setVisibility(i2);
        }
        lqc lqcVar = this.b0;
        dn0 dn0Var = this.s;
        if (lqcVar != null) {
            float f3 = 1.0f - dn0Var.e;
            lqcVar.setAlpha(f3);
            lqc lqcVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            lqcVar2.setVisibility(i);
        }
        xk4 xk4Var = this.c0;
        if (xk4Var != null) {
            float f4 = dn0Var.e;
            xk4Var.setAlpha(f4);
            xk4 xk4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            xk4Var2.setVisibility(i3);
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        sw6 d0 = sw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new fc7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ls lsVar = new ls(getParentActivity(), this.currentAccount, getResourceProvider(), new ui3(this, r1, (byte) 1), new bf3(r1, (byte) 2));
        ly0 i = xq8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = lsVar;
        i.S0 = (byte) 49;
        i.show();
        ly0[] ly0VarArr = {i};
        i.H(lvb.h5);
    }

    public final void c3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = pl.n;
            int M = pl.M(this.a);
            int i4 = this.q4;
            if (i4 < 0) {
                i4 = this.actionBar.getMeasuredHeight();
            }
            int i5 = M + i4;
            if (this.b0 != null) {
                i = pl.M(50.0f);
            } else {
                i = 0;
            }
            int i6 = i5 + i;
            ul3 ul3Var = this.L1;
            if (ul3Var != null) {
                i2 = (int) ul3Var.c(pl.M(7.0f));
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            yk3 yk3Var = this.D0;
            SparseArray sparseArray = yk3Var.h;
            yk3Var.X0 = i7;
            yk3Var.Y0 = i3;
            y2a y2aVar = yk3Var.b0;
            if (z) {
                y2aVar.w1(0, i7, 0, i3);
            } else {
                y2aVar.setPadding(0, i7, 0, i3);
            }
            yk3Var.P0.j(yk3Var.X0, yk3Var.Y0, z);
            t3a t3aVar = yk3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t3aVar.getLayoutParams();
            int i8 = marginLayoutParams.topMargin;
            int i9 = yk3Var.X0;
            if (i8 != i9 || marginLayoutParams.bottomMargin != yk3Var.Y0) {
                marginLayoutParams.topMargin = i9;
                marginLayoutParams.bottomMargin = yk3Var.Y0;
                t3aVar.requestLayout();
            }
            g4a.P(yk3Var.i0, yk3Var.l0, yk3Var.X0, yk3Var.Y0, z);
            g4a.P(yk3Var.n0, yk3Var.q0, yk3Var.X0, yk3Var.Y0, z);
            g4a.P(yk3Var.u0, yk3Var.x0, yk3Var.X0, yk3Var.Y0, z);
            bq8 bq8Var = yk3Var.s0;
            int i10 = yk3Var.X0;
            int i11 = yk3Var.Y0;
            bq8Var.setClipToPadding(false);
            fhc fhcVar = bq8Var.c;
            bq8Var.K = z;
            bq8Var.setPadding(0, i10, 0, i11);
            if (z) {
                fhcVar.w1(0, i10, 0, i11);
            } else {
                fhcVar.setPadding(0, i10, 0, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) fhcVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i10;
            marginLayoutParams2.bottomMargin = -i11;
            bq8Var.K = false;
            r2a r2aVar = yk3Var.J0;
            if (r2aVar != null) {
                r2aVar.b(yk3Var.X0, yk3Var.Y0, z);
            }
            int size = sparseArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) sparseArray.valueAt(i12);
                if (view instanceof ek4) {
                    ((ek4) view).j(yk3Var.X0, yk3Var.Y0, z);
                }
            }
            for (int i13 = 0; i13 < yk3Var.getChildCount(); i13++) {
                if (yk3Var.getChildAt(i13) instanceof ek4) {
                    ((ek4) yk3Var.getChildAt(i13)).j(yk3Var.X0, yk3Var.Y0, z);
                }
            }
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = kh7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new do0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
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
        v20 v20Var = new v20(this, context, this.resourceProvider, (byte) 1);
        v20Var.setAllowOverlayTitle(true);
        v20Var.H0 = true;
        if (v20Var.G0 == null) {
            b6 b6Var = new b6(v20Var.getContext(), (byte) 0);
            v20Var.G0 = b6Var;
            v20Var.addView(b6Var);
        }
        jwb.l(v20Var, 3, lvb.t8, getResourceProvider());
        jwb.a(v20Var, lvb.z8, getResourceProvider(), true);
        jwb.l(v20Var, 1, lvb.v8, getResourceProvider());
        jwb.b(v20Var, lvb.y8, getResourceProvider(), true);
        if (v20Var.A1 == null) {
            c6 c6Var = new c6(v20Var, v20Var.getContext(), v20Var.K0, v20Var.P0);
            v20Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            v20Var.addView(v20Var.A1);
        }
        v20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(pl.M(4.0f));
        v20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-pl.M(3.0f));
        if (!this.inPreviewMode && (!pl.Q1() || this.Y2 == 0 || F3())) {
            return v20Var;
        }
        v20Var.setOccupyStatusBar(false);
        return v20Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.createView(android.content.Context):android.view.View");
    }

    public final void d3() {
        if (this.L1 != null) {
            float T1 = pl.T1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(T1);
            this.L1.setScaleY(T1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            l5d.a(getParentActivity(), new tt(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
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
        s7 s7Var = this.n0;
        if (z) {
            s7Var.setVisibility(0);
        } else {
            s7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        s7 s7Var2 = this.n0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(s7Var2, property, f));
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
        if (!(dialog instanceof vx0) && super.dismissDialogOnPause(dialog)) {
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
        vx0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (!this.B0 && getMessagesController().N0 && getMessagesController().p3 && this.A0 != null && getMessagesController().T0().isEmpty() && !this.isPaused && getUserConfig().Q && !this.inPreviewMode) {
            SharedPreferences e1 = kh7.e1();
            if (!e1.getBoolean("filterhint", false)) {
                e1.edit().putBoolean("filterhint", true).apply();
                pl.f3(new pi3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void f3() {
        if (pl.Q1()) {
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
        ny5 ny5Var = this.M0;
        if (ny5Var != null) {
            ny5Var.v();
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
        pl.h3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ag6.M0(2131749065, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = pl.U2(ag6.M0(2131749066, null));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ag6.M0(2131749296, null), new wi3(this, (byte) 5));
                    showDialog(qdVar, new ri3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final uo5 getBackButtonState() {
        if (!F3() && !this.H3.f) {
            return uo5.b;
        }
        return uo5.a;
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
            this.i1.setImageDrawable(new ee0(true));
            jwb.s(this.i1, lvb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = lvb.z8;
            jwb.R(imageView2, lvb.f0(getThemedColor(i), 1, -1), null, jwb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new vi3(this, (byte) 5));
            t.addView(this.i1, j0f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(pl.o());
        this.j1.setTextColor(getThemedColor(lvb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        t.addView(numberTextView2, j0f.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new d12((byte) 5));
        this.m1 = t.g(100, 2131232301, pl.M(48.0f));
        this.n1 = t.g(104, 2131232264, pl.M(48.0f));
        this.o1 = t.g(107, 2131232059, pl.M(48.0f));
        this.l1 = t.h(102, 2131232116, pl.M(48.0f), ag6.M0(2131751555, null));
        s7 h = t.h(0, 2131231250, pl.M(48.0f), ag6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), j0f.o(5, -1));
        this.s1 = h.e(105, 2131232059, ag6.M0(2131754157, null));
        this.p1 = h.e(108, 2131232301, ag6.M0(2131751410, null));
        this.q1 = h.e(109, 2131232054, ag6.M0(2131750769, null));
        this.r1 = h.e(110, 2131232337, ag6.M0(2131750667, null));
        this.u1 = h.e(101, 2131232223, ag6.M0(2131748424, null));
        this.t1 = h.e(103, 2131232100, ag6.M0(2131752046, null));
        this.v1 = h.e(106, 2131232075, ag6.M0(2131753677, null));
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
        yk3 yk3Var2 = new yk3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new p35(this));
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
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        String str;
        u31 K;
        int i = -this.N3;
        this.N3 = i;
        pl.C3(i, view, null);
        wx0.APP_ERROR.a();
        if (j >= 0) {
            str = bjc.r(kh7.s1(this.currentAccount).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().N3()) {
            K = c41.b0(this).Q(2131624213, 36, pl.U2(ag6.a0(null, null, 2131743356, str)));
        } else {
            K = c41.b0(this).K(2131624213, pl.U2(ag6.a0(null, null, 2131743356, str)), ag6.M0(2131743355, null), new aj3(this, (byte) 3));
        }
        K.j();
    }

    @Override
    public final boolean isLightStatusBar() {
        jk3 jk3Var;
        if (!this.l2 && (jk3Var = this.H3) != null && jk3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (mo2.h(getThemedColor(lvb.d6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k35 j() {
        return this.s4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new tk3(this, parentActivity);
                FrameLayout.LayoutParams d = j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((kl3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void j4() {
        kh7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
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

    public final void k3(final long j, final long j2, boolean z, final f7c f7cVar) {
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
                                M0 = ag6.M0(2131745268, null);
                                b0 = ag6.b0(this.h2, bjc.r(X1));
                                M02 = ag6.M0(2131745312, null);
                            } else {
                                return;
                            }
                        } else if (uh3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = ag6.M0(2131745268, null);
                                b0 = ag6.b0(this.i2, ag6.M0(2131745573, null));
                                M02 = ag6.M0(2131745312, null);
                            } else {
                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                                if (X12 != null && this.h2 != null) {
                                    M0 = ag6.M0(2131745268, null);
                                    b0 = ag6.b0(this.h2, bjc.r(X12));
                                    M02 = ag6.M0(2131745312, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                            if (M03 != null) {
                                String str = M03.title;
                                if (j2 != 0 && (f = getMessagesController().j4.f(M03.id, j2)) != null) {
                                    str = ((Object) str) + " " + f.title;
                                }
                                if (this.j2 != null) {
                                    M0 = ag6.M0(2131754359, null);
                                    b0 = ag6.b0(this.j2, str);
                                    M02 = ag6.M0(2131754479, null);
                                } else {
                                    M0 = ag6.M0(2131745268, null);
                                    b0 = ag6.b0(this.i2, str);
                                    M02 = ag6.M0(2131745312, null);
                                }
                            } else {
                                return;
                            }
                        }
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = pl.U2(b0);
                        alertDialog$Builder.j(M02, new nd() {
                            @Override
                            public final void n(qd qdVar2, int i2) {
                                rl3.this.k3(j, j2, false, f7cVar);
                            }
                        });
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        if (showDialog(qdVar) == null) {
                            qdVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable kg2Var = new kg2(this, j, new l40(this, j, j2, f7cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        m5(getMessagesController().M0(Long.valueOf(-j)), kg2Var, null);
                        return;
                    }
                    TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j));
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = ag6.a0(null, null, 2131754059, bjc.k(X13, true), bjc.k(X14, true));
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = a0;
                    qdVar2.U = TextUtils.concat(pl.U2(ag6.a0(null, null, 2131754060, bjc.k(X13, true), bjc.k(X14, true))));
                    alertDialog$Builder2.j(ag6.a0("Send", null, 2131745312, new Object[0]), new dv2(kg2Var, (byte) 23));
                    alertDialog$Builder2.g(ag6.a0("Cancel", null, 2131752562, new Object[0]), new rla((byte) 1));
                    showDialog(qdVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(zj7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, f7cVar) && this.k2) {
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
            qd qdVar3 = new qd(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new oj3(this, qdVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                qdVar3.q(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void k4() {
        kh7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        q5();
    }

    public final void k5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.k5(boolean, boolean, boolean, boolean):void");
    }

    public final void l3(Canvas canvas, int i) {
        zo5 zo5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (zo5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) zo5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        kh7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !tla.v) {
            if (!this.L || this.F0.g()) {
                w7a[] w7aVarArr = new w7a[1];
                TLRPC.User f = nic.h(nic.t0).f();
                gta titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = pl.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int M = (-(this.actionBar.getHeight() - rect.centerY())) - pl.M(16.0f);
                    i = pl.M(4.0f) + (rect.centerX() - pl.M(16.0f));
                    mn mnVar = this.G3;
                    if (mnVar != null) {
                        mnVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = M;
                } else {
                    i = 0;
                    i2 = 0;
                }
                kk3 kk3Var = new kk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), w7aVarArr);
                if (f != null && uh3.g(f.emoji_status) > 0) {
                    kk3Var.setExpireDateHint(uh3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    kk3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof em) {
                        l = Long.valueOf(((em) drawable2).h());
                    } else {
                        l = null;
                    }
                    kk3Var.setSelected(l);
                }
                kk3Var.setSaveState(1);
                kk3Var.y(this.F3, titleTextView);
                lk3 lk3Var = new lk3(this, kk3Var);
                this.N0 = lk3Var;
                w7aVarArr[0] = lk3Var;
                lk3Var.showAsDropDown(this.actionBar, pl.M(16.0f), i2, 48);
                w7aVarArr[0].a();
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
                                    mh3Var.d0(z, true);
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
        kh7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        q5();
    }

    public final void m5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.m5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final void n4(mk0 mk0Var) {
        ArrayList arrayList = mk0Var.c;
        if (arrayList.size() == 1) {
            q15 q15Var = new q15(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            q15Var.V0(true);
            showDialog(q15Var);
            return;
        }
        t05.a1(false, mk0Var);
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
            qg7 qg7Var = (qg7) getMessagesController().T0().get(this.f0[c].h);
            boolean d = qg7Var.d();
            ql3[] ql3VarArr2 = this.f0;
            if (d) {
                ql3 ql3Var = ql3VarArr2[c];
                ql3Var.s = this.T0;
                nl3 nl3Var = ql3Var.a;
                int i4 = nl3.C3;
                nl3Var.J1();
            } else {
                if (ql3VarArr2[c ^ 1].s == 7) {
                    ql3VarArr2[c].s = 8;
                } else {
                    ql3VarArr2[c].s = 7;
                }
                ql3VarArr2[c].a.setScrollEnabled(true);
                kh7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                qg7[] qg7VarArr = messagesController.N;
                qg7 qg7Var2 = qg7VarArr[c2];
                if (qg7Var2 != qg7Var) {
                    qg7VarArr[c2] = qg7Var;
                    int i5 = c2 ^ 1;
                    if (qg7VarArr[i5] == qg7Var) {
                        qg7VarArr[i5] = null;
                    }
                    if (qg7VarArr[c2] == null) {
                        if (qg7Var2 != null) {
                            qg7Var2.k.clear();
                            qg7Var2.l.clear();
                        }
                    } else {
                        messagesController.i5(null);
                    }
                }
            }
            ql3[] ql3VarArr3 = this.f0;
            if (ql3VarArr3.length > 1) {
                ql3VarArr3[1].F = qg7Var.p;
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
        ok0 a = ok0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        mk0 mk0Var = a.c;
        if (mk0Var != null && !set.contains(mk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = kh7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            rt7.f(i).k(rt7.l5, new Object[0]);
        }
        kh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        u31 G = c41.b0(this).G(2131624034, 4, ag6.M0(2131753315, null));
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
        v2a v2aVar = this.a0;
        if (v2aVar != null && v2aVar.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = pl.M(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + tg4.A(1.0f, f12, f2, f11);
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
        float M = pl.M(4.0f) * f5;
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            fl3Var.setTranslationY(f13 - M);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + pl.M(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        ul3 ul3Var = this.L1;
        if (ul3Var != null) {
            float f14 = f6 - M;
            int i2 = -pl.M(3.0f);
            if (this.b0 == null) {
                i = pl.M(44.0f);
            } else {
                i = 0;
            }
            ul3Var.setTranslationY(pl.T1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        tl3 tl3Var = this.M1;
        if (tl3Var != null) {
            tl3Var.setTranslationY(f13 - M);
            float W1 = pl.W1(Math.min(f9, f7), pl.M(7.0f), pl.M(50.0f));
            tl3 tl3Var2 = this.M1;
            float min = Math.min(pl.M(40.0f), (f10 + f8) - W1);
            Matrix matrix = tl3Var2.b;
            if (tl3Var2.e != W1 || tl3Var2.f != min) {
                tl3Var2.e = W1;
                tl3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, W1);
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
            ny5 ny5Var = this.M0;
            if (ny5Var != null) {
                if (z) {
                    ny5Var.v();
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
                    if (aVar != null && aVar.C()) {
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
                                if (!arrayList.isEmpty() && fl3Var3.M != ((gj4) arrayList.get(0)).a) {
                                    if (z) {
                                        fl3 fl3Var4 = this.A0;
                                        ArrayList arrayList2 = fl3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            fl3Var4.i((gj4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        zj3 zj3Var = this.D1;
                        if (zj3Var != null && zj3Var.T0()) {
                            if (z) {
                                this.D1.M0(true);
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
        ok5 ok5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = kh7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                kh7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (ok5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            ok5Var.w();
        }
        pl.f3(new aj3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ny5 ny5Var = this.M0;
        if (ny5Var != null) {
            ny5Var.v();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        qd qdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (qdVar = this.V1) != null && dialog == qdVar && getParentActivity() != null) {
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
            this.W1 = kh7.f1().getBoolean("askAboutContacts", true);
            tla.t();
        }
        rt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new ofa(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.e(rt7.n4);
            if (!this.n2) {
                this.L3.e(rt7.N4);
                this.L3.e(rt7.F4);
                this.L3.b(rt7.S2);
                this.L3.b(rt7.f2);
            }
            ofa ofaVar = this.L3;
            ofaVar.b(rt7.r);
            ofaVar.b(rt7.P2);
            ofaVar.b(rt7.Q2);
            ofaVar.b(rt7.R2);
            ofaVar.b(2);
            ofaVar.b(rt7.a0);
            ofaVar.b(rt7.N);
            ofaVar.b(rt7.J2);
            ofaVar.b(rt7.j0);
            ofaVar.b(rt7.h0);
            ofaVar.b(rt7.I);
            ofaVar.b(rt7.J);
            ofaVar.b(rt7.L);
            ofaVar.b(rt7.R0);
            ofaVar.b(rt7.u0);
            ofaVar.b(rt7.v5);
            ofaVar.b(rt7.U0);
            ofaVar.b(rt7.V1);
            ofaVar.b(rt7.g5);
            ofaVar.b(rt7.L2);
            ofaVar.b(rt7.f0);
            ofaVar.b(rt7.u1);
            ofaVar.b(rt7.d5);
            ofaVar.b(rt7.e5);
            ofaVar.b(rt7.M);
            ofaVar.b(rt7.r5);
            ofaVar.b(rt7.k5);
            this.L3.e(rt7.p0);
        }
        ofa ofaVar2 = this.L3;
        ofaVar2.b(rt7.v);
        ofaVar2.b(rt7.X4);
        ofaVar2.b(rt7.f5);
        ofaVar2.b(rt7.V);
        ofaVar2.b(rt7.Q4);
        ofaVar2.b(rt7.y5);
        ofaVar2.b(rt7.A5);
        ofaVar2.b(rt7.c3);
        ofaVar2.b(rt7.g3);
        ofaVar2.b(rt7.l5);
        ofaVar2.b(rt7.B3);
        ofaVar2.b(rt7.D3);
        ofaVar2.b(rt7.X5);
        ofaVar2.b(rt7.Y5);
        ofaVar2.b(rt7.T3);
        ofaVar2.b(rt7.U3);
        if (this.T0 == 0) {
            this.L3.b(rt7.E5);
            this.L3.b(rt7.R1);
        }
        x4(getAccountInstance());
        mdb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new qcb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            cb3 cb3Var = this.X3;
            if (cb3Var.getParent() != null) {
                ((ViewGroup) cb3Var.getParent()).removeView(cb3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            mdb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            e0a F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        ok0 a = ok0.a(this.currentAccount);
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
                boolean z2 = e21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new gf(a, (byte) 3));
            }
        }
        if (this.X) {
            i = pl.M(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = pl.M(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        pl.r(this.T3);
        pl.r(this.Q3);
        this.P3.A();
        super.onFragmentDestroy();
        ofa ofaVar = this.L3;
        if (ofaVar != null) {
            ofaVar.a();
            this.L3 = null;
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.f1();
        }
        nla nlaVar = this.I2;
        if (nlaVar != null) {
            nlaVar.j();
        }
        ui3 ui3Var = this.J2;
        if (ui3Var != null) {
            pl.r(ui3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = t15.h1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            zj3 zj3Var = this.D1;
            int i = 0;
            if (zj3Var != null && zj3Var.T0()) {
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
                    u31 u31Var = this.q3;
                    if (u31Var != null) {
                        u31Var.l();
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
                u31 u31Var2 = this.q3;
                if (u31Var2 != null) {
                    u31Var2.l();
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
        pl.r(this.Q3);
        this.P3.A();
        u31 u31Var = this.T;
        if (u31Var != null) {
            u31Var.b();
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
        ny5 ny5Var = this.M0;
        if (ny5Var != null) {
            ny5Var.v();
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.h1();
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
        yb0 yb0Var;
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
                                qv7.n(this.currentAccount).Y();
                                break;
                            } else {
                                av7.y0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                kr5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                pl.e3(new aj3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = kh7.f1().edit();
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
            if (Build.VERSION.SDK_INT >= 30 && (yb0Var = FilesMigrationService.e) != null) {
                yb0Var.y0();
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
        z3a z3aVar;
        tb tbVar;
        super.onResume();
        w4();
        gk3 gk3Var = this.F0;
        char c = 0;
        if (gk3Var != null) {
            ArrayList arrayList = gk3Var.y;
            mdb mdbVar = gk3Var.s;
            mdbVar.k(mdbVar.g);
            mdbVar.k(mdbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = mdbVar.x(((ki3) arrayList.get(i)).c);
                if (x != null) {
                    mdbVar.Z(x);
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
            getMessagesController().i5(null);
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
            zj3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null && (z3aVar = yk3Var.e0) != null) {
            z3aVar.f();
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
                if ((i4 <= 28 || e21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
                pl.f3(sw2Var, j);
            } else {
                rl3Var = this;
            }
        } else {
            rl3Var = this;
            if (!rl3Var.n2 && rl3Var.Y2 == 0 && rl3Var.a3 == 0 && vbf.b() && !vbf.a()) {
                if (rl3Var.getParentActivity() != null) {
                    if (!kh7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
                        int i5 = lvb.L5;
                        alertDialog$Builder.l(2131624118, 72, rl3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, rl3Var.getResourceProvider());
                        String M0 = ag6.M0(2131746972, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.U = M0;
                        alertDialog$Builder.j(ag6.M0(2131746974, null), new wi3(rl3Var, (byte) 8));
                        alertDialog$Builder.g(ag6.M0(2131751729, null), new cc3((byte) 17));
                        rl3Var.showDialog(qdVar);
                    }
                } else {
                    return;
                }
            } else if (rl3Var.Y2 == 0 && rl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (rl3Var.getParentActivity() != null) {
                    if (!kh7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl3Var.getParentActivity());
                        int i6 = lvb.L5;
                        alertDialog$Builder2.l(2131624118, 72, rl3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, rl3Var.getResourceProvider());
                        String M02 = ag6.M0(2131746988, null);
                        qd qdVar2 = alertDialog$Builder2.a;
                        qdVar2.U = M02;
                        alertDialog$Builder2.j(ag6.M0(2131746974, null), new wi3(rl3Var, (byte) 9));
                        alertDialog$Builder2.g(ag6.M0(2131751729, null), new cc3((byte) 18));
                        rl3Var.showDialog(qdVar2);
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
        rl3Var.setBulletinDelegate(new ty(rl3Var, (byte) 9));
        if (rl3Var.s3) {
            pl.X2(rl3Var.getParentActivity(), rl3Var.classGuid);
        }
        rl3Var.G5(0, false);
        rl3Var.w5(false, true);
        rl3Var.E5(false);
        rl3Var.N2();
        rl3Var.X2();
        if (rl3Var.A0 != null && (ql3Var = rl3Var.f0[0]) != null && (wj3Var = ql3Var.d) != null) {
            int i8 = wj3Var.h;
            if (i8 == 7 || i8 == 8) {
                qg7[] qg7VarArr = rl3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                qg7 qg7Var = qg7VarArr[c];
                if (qg7Var != null) {
                    rl3Var.A0.k(qg7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (tla.o() <= 0) {
            boolean z2 = e21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(lvb.d6));
            H2();
            r5();
        } catch (Exception e) {
            ef4.g(e, true);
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
            u31 I = c41.b0(this).I(2131624034, ag6.M0(2131746532, null), ag6.M0(2131746531, null));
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
            getMessagesStorage().m2(userFull, false);
        }
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = ag6.M0(2131746528, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131746529, null);
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                showDialog(qdVar);
                return;
            }
            return;
        }
        zt2.u(null, 2131743475, c41.b0(this), 2131624012, 36);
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
        ok5 ok5Var = this.q0;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        ok5 ok5Var2 = this.r0;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
        u31.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return pl.M(48.0f) + pl.M(81.0f);
        }
        return pl.M(48.0f);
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
        getConnectionsManager().sendRequest(updatebirthday, new do0(this, Y1, tL_birthday2, (byte) 21), 1024);
        kh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    public final void q5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.q5():void");
    }

    public final int r3() {
        if (this.L) {
            return pl.M(81.0f);
        }
        return 0;
    }

    public final void r4() {
        kh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        u31 K = c41.b0(this).K(2131623982, ag6.M0(2131753699, null), ag6.M0(2131745167, null), new pi3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        y2a y2aVar;
        nl3 nl3Var;
        boolean z;
        int i;
        try {
            zj3 zj3Var = this.D1;
            if (zj3Var != null && zj3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(lvb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(lvb.y8));
            }
            fl3 fl3Var = this.A0;
            int i2 = 0;
            if (fl3Var != null && (fl3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = lvb.xi;
                } else {
                    i = lvb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(lvb.Q8), false);
                    this.actionBar.P(getThemedColor(lvb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(lvb.d6));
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
                        nl3Var.setGlowColor(getThemedColor(lvb.d6));
                    }
                    i2++;
                }
            }
            yk3 yk3Var = this.D0;
            if (yk3Var != null && (y2aVar = yk3Var.b0) != null) {
                y2aVar.setGlowColor(getThemedColor(lvb.d6));
            }
            bk3 bk3Var = this.E1;
            if (bk3Var != null) {
                bk3Var.setScrimViewBackgroundColor(getThemedColor(lvb.d6));
            }
            ok5 ok5Var = this.q0;
            if (ok5Var != null) {
                ok5Var.i(getThemedColor(lvb.wj));
            }
            ok5 ok5Var2 = this.r0;
            if (ok5Var2 != null) {
                ok5Var2.i(getThemedColor(lvb.wj));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final qg7 s3(ql3 ql3Var) {
        char c;
        if (ql3Var != null) {
            int i = ql3Var.s;
            if (i == 7 || i == 8) {
                qg7[] qg7VarArr = getMessagesController().N;
                if (ql3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return qg7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void s4() {
        kh7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        u31 G = c41.b0(this).G(2131624034, 4, ag6.M0(2131753315, null));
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
        kh7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        q5();
    }

    public final void t5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.t5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    public final float u3() {
        return -pl.W1(this.b.e, pl.M(4.0f), pl.M(48.0f));
    }

    public final void u4() {
        String str;
        kh7 s1 = kh7.s1(this.currentAccount);
        if (this.C3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        s1.w4(0L, str);
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        at4 at4Var = this.u0;
        if (at4Var != null) {
            at4Var.setTranslationY(f);
        }
        at4 at4Var2 = this.v0;
        if (at4Var2 != null) {
            at4Var2.setTranslationY(f - pl.M(52.0f));
            ok5 ok5Var = this.q0;
            if (ok5Var != null) {
                ok5Var.setTranslationY(f - pl.M(52.0f));
            }
        }
    }

    @Override
    public final void v() {
        R4(true, true);
    }

    public final mdb v3() {
        return getMessagesController().O1();
    }

    public final void v4() {
        kh7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        at4 at4Var = this.u0;
        if (at4Var != null) {
            at4Var.e(z2, z);
        }
        at4 at4Var2 = this.v0;
        if (at4Var2 != null) {
            at4Var2.e(z2, z);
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
            s7 s7Var = this.n0;
            if (s7Var == null || s7Var.getVisibility() != 0) {
                boolean z4 = false;
                int i2 = 0;
                while (true) {
                    if (i2 < getDownloadController().H.size()) {
                        if (getFileLoader().U(((e97) getDownloadController().H.get(i2)).T0())) {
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
                b8 b8Var = this.p0;
                if (z5) {
                    if (z4) {
                        i = 2131748351;
                    } else {
                        i = 2131748350;
                    }
                } else {
                    i = 2131748349;
                }
                b8Var.setSubtext(ag6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final qg7 x3() {
        ql3[] ql3VarArr = this.f0;
        if (ql3VarArr != null && ql3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (qg7) T0.get(i);
            }
        }
        return null;
    }

    public final void x5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = lvb.v8;
            } else {
                i = lvb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = lvb.y8;
            aVar.L(mo2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.L(mo2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = lvb.t8;
            } else {
                i2 = lvb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.K(mo2.f(this.z1, themedColor2, getThemedColor(lvb.z8)), false);
        }
    }

    public final boolean y3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            kh7 messagesController = getMessagesController();
            messagesController.getClass();
            if (tla.l1 && messagesController.T.f(2305843009213693953L) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void y4(long j) {
        boolean z;
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(j2);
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
        if ((!this.actionBar.C() || this.actionBar.D(null)) && H4(this.f0[0], dialog)) {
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
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            kh7 messagesController = getMessagesController();
            ak7 messagesStorage = messagesController.getMessagesStorage();
            pe7 pe7Var = new pe7(messagesController, j2);
            vq3 vq3Var = messagesStorage.a;
            kg2 kg2Var = new kg2(messagesStorage, j2, pe7Var, (byte) 5);
            j2 = j2;
            vq3Var.b(kg2Var);
        }
        getMessagesController().w3(j2, 0L);
        kh7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        nla nlaVar;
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
                    i = 2131745341;
                }
                String M0 = ag6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.R(M0, true, 350L, j63.h);
                }
                if (this.D1.getTag() != null) {
                    this.D1.N0(false, false, false);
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
                    if (!this.c4 && (nlaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = ag6.M0(2131745101, null);
                        nlaVar.j();
                        nlaVar.G = M02;
                        ((gta) nlaVar.a[0].f).l(M02, false);
                        ax9 ax9Var = new ax9(nlaVar, (byte) 29);
                        nlaVar.H = ax9Var;
                        pl.f3(ax9Var, 1000L);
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
                        M1 = uh3.j(getMessagesController().P2(longValue));
                    }
                    j += M1;
                }
                this.E1.i(i2, j, true);
                this.D1.H2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(ag6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.R(ag6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, j63.h);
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
        nla nlaVar = this.I2;
        if (nlaVar != null) {
            int i = this.currentAccount;
            nlaVar.h(i);
            nlaVar.d = nic.h(k5.a(i).a).e();
            ArrayList arrayList = nlaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ey3 ey3Var = nlaVar.a[0];
            if (nlaVar.b == 1) {
                ((gta) ey3Var.e).l(nlaVar.c(ey3Var), false);
            }
        }
    }

    @Override
    public final void G() {
    }
}
