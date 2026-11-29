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
public class bl3 extends e implements kp7, im4, v94, el6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final hh3 G4 = new hh3((byte) 1);
    public static float H4;
    public ok3 A0;
    public db2 A1;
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
    public hk3 D0;
    public ij3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public rla E0;
    public kj3 E1;
    public vk3 E2;
    public Drawable E3;
    public boolean F;
    public pj3 F0;
    public r7 F1;
    public ArrayList F2;
    public um F3;
    public boolean G;
    public cl3 G0;
    public final TextPaint G1;
    public String G2;
    public zn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public gj3 H1;
    public CharSequence H2;
    public sj3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public mha I2;
    public final hj3 I3;
    public ValueAnimator J;
    public float J0;
    public gj3 J1;
    public ye3 J2;
    public final hj3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public a54 K3;
    public boolean L;
    public tb L0;
    public el3 L1;
    public boolean L2;
    public nba L3;
    public boolean M;
    public bw5 M0;
    public dl3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public uj3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public am3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public zbc P1;
    public int P2;
    public final nba P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final ki3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public qp2 S1;
    public int S2;
    public boolean S3;
    public v31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final ki3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public ie V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public yw7 X0;
    public boolean X1;
    public boolean X2;
    public la3 X3;
    public nk3 Y;
    public xg3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public lz9 Z;
    public xg3 Z0;
    public TLObject Z1;
    public bl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public wy9 a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final fn0 b;
    public wlc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final fn0 c;
    public xi4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final fn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public df0 d3;
    public float d4;
    public final fn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public rc0 e3;
    public boolean e4;
    public final fn0 f;
    public al3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public ge0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final fn0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public up5 h4;
    public vr3 i0;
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
    public v31 k4;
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
    public final fn0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public rz8 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public ei5 q0;
    public a8 q1;
    public String q2;
    public v31 q3;
    public final as3 q4;
    public final fn0 r;
    public ei5 r0;
    public a8 r1;
    public final mh7 r2;
    public final qo r3;
    public final k15 r4;
    public final fn0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final k15 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final h15 t4;
    public br4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final lm0 u4;
    public br4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final lm0 v4;
    public final d6d w;
    public c61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final lm0 w4;
    public boolean x;
    public i02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final lm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public si3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public bl3(Bundle bundle) {
        super(bundle);
        byte b;
        lm0 lm0Var;
        lm0 lm0Var2;
        lm0 lm0Var3;
        int L;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        r53 r53Var = r53.h;
        this.b = new fn0(1, this, r53Var, 350L, false);
        this.c = new fn0(2, this, r53Var, 350L, false);
        this.d = new fn0(3, this, r53Var, 350L, false);
        this.e = new fn0(4, this, r53Var, 350L, false);
        this.f = new fn0(5, this, r53Var, 350L, false);
        this.h = new fn0(6, this, r53Var, 350L, false);
        this.n = new fn0(7, this, r53Var, 350L, false);
        this.r = new fn0(8, this, r53Var, 350L, false);
        this.s = new fn0(9, this, r53Var, 350L, false);
        this.w = new d6d(new ki3(this, (byte) 7));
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
        this.r3 = new qo((int[]) null);
        this.I3 = new hj3(this, (byte) 0);
        this.J3 = new hj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = hb4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        et3 et3Var = new et3((byte) 23);
        ye yeVar = new ye(i2, (byte) 5);
        ?? obj = new Object();
        obj.d = new LinkedHashMap();
        obj.a = et3Var;
        obj.b = (HashSet) hashMap.get(Integer.valueOf(i2));
        obj.c = yeVar;
        this.P3 = obj;
        this.Q3 = new ki3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new ki3(this, (byte) 9);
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
        h15 d = this.glassEngine.d(new gi3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            as3 as3Var = new as3(false);
            this.q4 = as3Var;
            k15 k15Var = new k15(d);
            this.s4 = k15Var;
            k15Var.f = d;
            k15Var.d = as3Var;
            k15Var.e = -2;
            k15 k15Var2 = new k15(null);
            this.r4 = k15Var2;
            k15Var2.f = d;
            k15Var2.d = as3Var;
            k15Var2.e = -3;
            lm0Var2 = new lm0(k15Var, k15Var, k15Var);
            this.w4 = lm0Var2;
            lm0Var2.k = true;
            if (ga6.e(262144)) {
                L = hm.L(8.0f);
            } else {
                L = hm.L(48.0f);
            }
            lm0Var2.d = L;
            lm0Var2.e = L;
            lm0Var = new lm0(k15Var2, k15Var2, k15Var2);
            this.u4 = lm0Var;
            lm0Var.k = true;
            int L2 = hm.L(48.0f);
            lm0Var.d = L2;
            lm0Var.e = L2;
            lm0Var3 = new lm0(k15Var2, k15Var2, k15Var2);
            this.v4 = lm0Var3;
        } else {
            this.q4 = null;
            this.r4 = null;
            this.s4 = null;
            lm0Var = new lm0(d, d, d);
            this.u4 = lm0Var;
            lm0Var2 = new lm0(d, d, d);
            this.w4 = lm0Var2;
            lm0Var3 = new lm0(d, d, d);
            this.v4 = lm0Var3;
        }
        lm0 lm0Var4 = new lm0(d, d, d);
        this.x4 = lm0Var4;
        o05 o05Var = this.glassEngine;
        lm0Var2.j = o05Var;
        lm0Var.j = o05Var;
        lm0Var3.j = o05Var;
        lm0Var4.j = o05Var;
    }

    public static void C3(zv1 zv1Var, s67 s67Var) {
        CharSequence charSequence;
        if (s67Var != null && s67Var.r2()) {
            try {
                if (!TextUtils.isEmpty(s67Var.z)) {
                    charSequence = s67Var.z;
                } else {
                    charSequence = s67Var.v;
                }
                CharSequence v1 = hm.v1(charSequence, s67Var.a2, null);
                if (v1 instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) v1;
                    kp4[] kp4VarArr = (kp4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), kp4.class);
                    if (kp4VarArr.length > 0) {
                        int spanStart = spannableStringBuilder.getSpanStart(kp4VarArr[0]);
                        int spanEnd = spannableStringBuilder.getSpanEnd(kp4VarArr[0]);
                        for (int i = 1; i < kp4VarArr.length; i++) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(kp4VarArr[i]);
                            int spanStart3 = spannableStringBuilder.getSpanStart(kp4VarArr[i]);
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
                        zv1Var.Lb(s67Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public static xg3 n3(al3 al3Var) {
        xk3 xk3Var = al3Var.a;
        for (int i = 0; i < xk3Var.getChildCount(); i++) {
            View childAt = xk3Var.getChildAt(i);
            if (childAt instanceof xg3) {
                xg3 xg3Var = (xg3) childAt;
                if (xg3Var.Y()) {
                    return xg3Var;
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
            ye7 t1 = ye7.t1(i);
            if (t1.k2 == 0 && !t1.getUserConfig().T) {
                SharedPreferences sharedPreferences = ye7.t1(t1.currentAccount).X3;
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
                t1.k2 = 4;
                for (int i2 = 0; i2 < 3; i2++) {
                    TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                    if (i2 == 0) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                    } else if (i2 == 1) {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                    } else {
                        getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                    }
                    t1.getConnectionsManager().sendRequest(getnotifysettings, new ea7(t1, i2, (byte) 1));
                }
                t1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new k97(t1, (byte) 7));
            }
            if (!t1.getUserConfig().U && !t1.l2) {
                t1.l2 = true;
                t1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new k97(t1, (byte) 13));
            }
            t1.e3(0, 0, 100, true, null);
            if (t1.s.isEmpty() && !TextUtils.isEmpty(t1.u3)) {
                TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
                tL_help_getRecentMeUrls.referer = t1.u3;
                t1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new k97(t1, (byte) 5));
            }
            t1.p3(0, aec.h(i).f(), false);
            rw2.r(i).f();
            iu6.d0(i).w(false);
            hm.d3(new ke3(k5Var, (byte) 3), 200L);
            Iterator it = t1.z3.iterator();
            while (it.hasNext()) {
                iu6.d0(i).e1((String) it.next(), true, true);
            }
            zArr[i] = true;
        }
    }

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().w2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof xg3) {
                ((xg3) view).e0(false, true);
            } else if (view instanceof rx8) {
                ((rx8) view).y(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof xg3) {
            ((xg3) view).e0(true, true);
        } else if (view instanceof rx8) {
            ((rx8) view).y(true, true);
        }
        return true;
    }

    public final void A3(boolean z) {
        int i;
        boolean z2;
        this.actionBar.y();
        this.K2.clear();
        ge0 ge0Var = this.g1;
        if (ge0Var != null) {
            ge0Var.c(true, 0.0f);
        }
        ok3 ok3Var = this.A0;
        if (ok3Var != null) {
            ok3Var.c(brb.K8, brb.I8, brb.J8, brb.L8, brb.d6);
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
            al3[] al3VarArr = this.f0;
            if (i2 >= al3VarArr.length) {
                break;
            }
            al3 al3Var = al3VarArr[i2];
            if (al3Var != null) {
                al3Var.a.K0(true);
            }
            i2++;
        }
        if (this.L) {
            i = 81;
        } else {
            i = 0;
        }
        float max = Math.max(0.0f, hm.L(i + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new oi3(this, max, (byte) 1));
        this.x3.addListener(new bk3(this, max, (byte) 0));
        this.x3.setInterpolator(r53.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            for (int size = arrayList.size(); i3 < size; size = size) {
                ee7 ee7Var = (ee7) arrayList.get(i3);
                rg4.z0(ee7Var, ee7Var.g, ee7Var.b, ee7Var.c, ee7Var.n, ee7Var.m, ee7Var.h, ee7Var.i, ee7Var.j, false, false, true, true, false, this, null);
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
                al3[] al3VarArr2 = this.f0;
                if (i4 >= al3VarArr2.length) {
                    break;
                }
                al3VarArr2[i4].d.I = z2;
                i4++;
            }
        }
        int i5 = ye7.t5;
        int i6 = z2;
        if (z) {
            i6 = 8192;
        }
        G5(196608 | i6, true);
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user != null && !nec.B(user) && !nec.z(user)) {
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
                s67 s67Var = (s67) obj;
                if (s67Var.F0() != null && s67Var.F0().size >= 157286400) {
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
            s67 s67Var2 = (s67) obj2;
            if (s67Var2.F0() != null && s67Var2.F0().size >= 157286400) {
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
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2;
        int i3;
        int i4 = 8;
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            nk3 nk3Var = this.Y;
            fn0 fn0Var = this.b;
            nk3Var.setBlurredBackgroundVisibility(fn0Var.e);
            float a = eoe.a(fn0Var.e);
            df0 df0Var = this.d3;
            if (df0Var != null) {
                df0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                df0 df0Var2 = this.d3;
                if (a > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                df0Var2.setVisibility(i3);
            }
            if (this.w0 != null) {
                float R1 = hm.R1(0.9f, 1.0f, a);
                this.w0.setScaleX(R1);
                this.w0.setScaleY(R1);
                this.w0.setAlpha(a);
                c61 c61Var = this.w0;
                int i5 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                c61Var.setVisibility(i2);
                this.x0.setAlpha(a);
                i02 i02Var = this.x0;
                if (i5 > 0) {
                    i4 = 0;
                }
                i02Var.setVisibility(i4);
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

    public final void B2(vi4 vi4Var) {
        hk3 hk3Var;
        if (this.s3 && (hk3Var = this.D0) != null) {
            ArrayList arrayList = hk3Var.D0;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (vi4Var.b((vi4) arrayList.get(i))) {
                        return;
                    }
                }
            }
            arrayList.add(vi4Var);
            nk3 nk3Var = this.Y;
            ArrayList arrayList2 = nk3Var.H;
            arrayList2.add(vi4Var);
            nk3Var.K = arrayList2.size() - 1;
            nk3Var.f();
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
                ei5 ei5Var = this.q0;
                if (ei5Var != null) {
                    ei5Var.f(true);
                }
                ei5 ei5Var2 = this.r0;
                if (ei5Var2 != null) {
                    ei5Var2.f(true);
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
        my0 i4 = um8.i(getParentActivity(), false, 1, null);
        if (getMessagesStorage().M != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131232221;
        } else {
            i = 0;
        }
        if (rha.m1) {
            i2 = 2131231001;
        } else {
            i2 = 2131231005;
        }
        int[] iArr = {i, i2};
        if (z) {
            str = nd6.M0(2131748404, null);
        } else {
            str = null;
        }
        if (rha.m1) {
            i3 = 2131746941;
        } else {
            i3 = 2131749046;
        }
        CharSequence[] charSequenceArr = {str, nd6.M0(i3, null)};
        r30 r30Var = new r30(this, (byte) 1);
        i4.M = charSequenceArr;
        i4.N = iArr;
        i4.L = r30Var;
        showDialog(i4);
    }

    public final void B5(TLRPC.User user, boolean z) {
        um umVar;
        wqb wqbVar;
        pj3 pj3Var = this.F0;
        um umVar2 = null;
        if (pj3Var != null && (umVar = pj3Var.b0) != null && pj3Var.r0 != null) {
            Long i = nec.i(user);
            if (i != null) {
                umVar.j(i.longValue(), z);
                umVar.m(user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible, z);
            } else {
                if (user != null) {
                    ye7.t1(pj3Var.f);
                    if (ye7.G2(user)) {
                        if (pj3Var.O0 == null) {
                            pj3Var.O0 = pj3Var.getContext().getResources().getDrawable(2131232313).mutate();
                            pj3Var.O0 = new vm(hm.L(18.0f), hm.L(18.0f), pj3Var.O0);
                        }
                        Drawable drawable = pj3Var.O0;
                        int i2 = brb.qi;
                        bl3 bl3Var = pj3Var.f0;
                        if (bl3Var != null) {
                            wqbVar = bl3Var.getResourceProvider();
                        } else {
                            wqbVar = null;
                        }
                        asb.x(pj3Var, drawable, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
                        umVar.g(pj3Var.O0, z);
                        umVar.m(false, z);
                    }
                }
                umVar.g(null, z);
                umVar.m(false, z);
            }
            umVar.k(Integer.valueOf(pj3Var.f(brb.qi)));
            pj3Var.a0.invalidate();
        }
        if (this.F3 != null && this.actionBar != null) {
            Long i3 = nec.i(user);
            this.D3 = null;
            if (i3 != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                this.F3.j(i3.longValue(), z);
                this.F3.m(z2, z);
                if (z2) {
                    this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
                }
                this.actionBar.setRightDrawableOnClick(new fi3(this, (byte) 1));
                g4a.s(this.currentAccount);
            } else {
                if (user != null) {
                    ye7.t1(this.currentAccount);
                    if (ye7.G2(user)) {
                        if (this.M3 == null) {
                            this.M3 = getParentActivity().getResources().getDrawable(2131232313).mutate();
                            this.M3 = new vm(hm.L(18.0f), hm.L(18.0f), this.M3);
                        }
                        Drawable drawable2 = this.M3;
                        int themedColor = getThemedColor(brb.qi);
                        this.D4 = themedColor;
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                        this.F3.g(this.M3, z);
                        this.F3.m(false, z);
                        this.actionBar.setRightDrawableOnClick(new fi3(this, (byte) 2));
                        g4a.s(this.currentAccount);
                    }
                }
                this.F3.g(null, z);
                this.F3.m(false, z);
                this.actionBar.setRightDrawableOnClick(null);
            }
            um umVar3 = this.F3;
            int i4 = brb.qi;
            umVar3.k(Integer.valueOf(getThemedColor(i4)));
            zn znVar = this.G3;
            if (znVar != null) {
                znVar.setColor(getThemedColor(i4));
            }
            uj3 uj3Var = this.N0;
            if (uj3Var != null && (uj3Var.getContentView() instanceof g4a)) {
                yoa titleTextView = this.actionBar.getTitleTextView();
                g4a g4aVar = (g4a) this.N0.getContentView();
                if (titleTextView != null) {
                    Drawable rightDrawable = titleTextView.getRightDrawable();
                    um umVar4 = this.F3;
                    if (rightDrawable == umVar4) {
                        umVar2 = umVar4;
                    }
                }
                g4aVar.y(umVar2, titleTextView);
            }
        }
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && xq7.F0(parentActivity)) {
                if (z) {
                    showDialog(new xq7(parentActivity, !wye.a(), new li3(parentActivity, (byte) 1)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ie ieVar = jk.v(parentActivity, new zh3(this, (byte) 1)).a;
                    this.V1 = ieVar;
                    showDialog(ieVar);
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
            } else if ((i <= 28 || f21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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

    public final void C4(android.view.View r27, int r28, defpackage.t99 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.C4(android.view.View, int, t99):void");
    }

    public final void C5() {
        ei5 ei5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (ei5Var = this.q0) != null) {
                ei5Var.w();
            }
            this.R3 = l5;
        }
        br4 br4Var = this.u0;
        if (br4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            br4Var.setImageResource(2131231199);
            this.u0.setContentDescription(nd6.M0(2131751287, null));
            return;
        }
        br4Var.setImageResource(2131231110);
        this.u0.setContentDescription(nd6.M0(2131747992, null));
    }

    @Override
    public final List D() {
        return Arrays.asList(new hm4(nd6.M0(2131751581, null)), new hm4(nd6.M0(2131752009, null), new ai3(this, (byte) 28)), new hm4(nd6.M0(2131751582, null), new ai3(this, (byte) 29)));
    }

    public final void D2(CharSequence charSequence) {
        int i;
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                mha mhaVar = new mha(getParentActivity(), getResourceProvider());
                this.I2 = mhaVar;
                mhaVar.setLayoutClickListener(new fi3(this, (byte) 11));
                this.I2.setOnModeChangeListener(new gi3(this, (byte) 11));
                ij3 ij3Var = this.D1;
                mha mhaVar2 = this.I2;
                if (mhaVar2 == null) {
                    ij3Var.getClass();
                } else {
                    ij3Var.v2 = mhaVar2;
                    ij3Var.addView(mhaVar2, 0, dve.e(-1, 48, 51));
                    ij3Var.V3 = false;
                    ij3Var.S();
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
                    mha mhaVar3 = this.I2;
                    mhaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        mhaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        mha mhaVar4 = this.I2;
                        mhaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            mhaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            ij3 ij3Var2 = this.D1;
            if (z3()) {
                i = 2131754447;
            } else {
                i = 2131745158;
            }
            ij3Var2.setOverrideHint(nd6.M0(i, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.p2(false, false);
            }
            z5();
        }
    }

    public final void D3(int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.D3(int):void");
    }

    public final boolean D4(View view, int i, float f, t99 t99Var) {
        a0a a0aVar;
        long j;
        a0a a0aVar2;
        TLRPC.EncryptedChat encryptedChat;
        long E;
        if (getParentActivity() != null && !(view instanceof am3) && t99Var.d(i) != 21) {
            if (!this.actionBar.z() && !hm.O1() && !this.n2 && (view instanceof xg3)) {
                xg3 xg3Var = (xg3) view;
                if (!getMessagesController().w2(xg3Var.getDialogId()) && !this.H3.c() && xg3Var.b0(f)) {
                    return c5(xg3Var);
                }
            }
            sj3 sj3Var = this.H3;
            if (sj3Var == null || !sj3Var.c()) {
                hk3 hk3Var = this.D0;
                boolean z = true;
                if (hk3Var != null && t99Var == (a0aVar2 = hk3Var.e0)) {
                    Object I = a0aVar2.I(i);
                    hk3 hk3Var2 = this.D0;
                    if (!hk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = nd6.M0(2131751987, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                ieVar.U = nd6.a0("ClearSearchSingleChatAlertText", null, 2131751986, up4.j(this.currentAccount, chat, false));
                            } else {
                                ieVar.U = nd6.a0("ClearSearchSingleChatAlertText", null, 2131751986, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                ieVar.U = nd6.a0("ClearSearchSingleChatAlertText", null, 2131751986, nd6.M0(2131745597, null));
                            } else {
                                ieVar.U = nd6.a0("ClearSearchSingleUserAlertText", null, 2131751984, rw2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            ieVar.U = nd6.a0("ClearSearchSingleUserAlertText", null, 2131751984, rw2.m(0, Y1.first_name, Y1.last_name));
                            E = fh3.E(encryptedChat.id);
                        }
                        alertDialog$Builder.j(nd6.M0(2131751988, null), new h12(this, E, (byte) 1));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        showDialog(ieVar);
                        TextView textView = (TextView) ieVar.c(-1);
                        if (textView != null) {
                            asb.X(textView, brb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    hk3Var = hk3Var2;
                }
                if (hk3Var != null && t99Var == (a0aVar = hk3Var.e0)) {
                    if (this.n2) {
                        C4(view, i, t99Var);
                        return false;
                    }
                    if ((view instanceof rx8) && !a0aVar.N(i)) {
                        j = ((rx8) view).getDialogId();
                    } else {
                        j = 0;
                    }
                    if (j != 0) {
                        h5(j, view);
                        return true;
                    }
                } else {
                    Object J = ((ml3) t99Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && H5(dialog.id)) {
                                if (this.T0 == 1 && e3() && this.o2 && getMessagesController().w2(dialog.id)) {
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
                                    u2c u2cVar = new u2c(bundle);
                                    u2cVar.M0 = this;
                                    presentFragment(u2cVar);
                                    return false;
                                }
                                A2(dialog.id, view);
                                y5();
                                return true;
                            }
                        } else if (dialog instanceof TLRPC.TL_dialogFolder) {
                            B4(view);
                            return false;
                        } else if (!this.actionBar.z() || !H3(dialog)) {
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
        pj3 pj3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i3;
        pj3Var.setAlpha(f4 * f5);
        int i4 = 0;
        if (!this.L && !this.N) {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-hm.L(81.0f))) - hm.L(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                pj3 pj3Var2 = this.F0;
                pj3Var2.setClipTop((int) (hm.m - pj3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        } else {
            float i5 = Utilities.i((-this.O) / hm.L(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i5 = 1.0f;
            }
            float i6 = Utilities.i(i5 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (!this.L && this.N) {
                this.F0.setTranslationY((-hm.L(81.0f)) - hm.L(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            } else {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - hm.L(8.0f));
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
            aVar.getTitlesContainer().setPivotY(hm.m);
            this.actionBar.getTitlesContainer().setPivotX(hm.L(20.0f));
            float f7 = (0.6f * f6) + 0.4f;
            this.actionBar.getTitlesContainer().setScaleY(f7);
            this.actionBar.getTitlesContainer().setScaleX(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-hm.L(30.0f));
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
                    sb.append(nd6.M0(2131745597, null));
                } else {
                    int size2 = arrayList.size();
                    int i2 = this.currentAccount;
                    if (size2 == 1) {
                        r = fh3.k(i2, longValue);
                    } else {
                        r = fh3.r(i2, longValue);
                    }
                    sb.append(r);
                }
            }
            return nd6.a0(null, null, 2131745135, sb.toString());
        }
        return nd6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final boolean E3() {
        if (this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().m2()) {
            return true;
        }
        return false;
    }

    public final void E4(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (aec.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new k13((byte) 12));
        bw5 I = bw5.I(this, view);
        if (arrayList.size() > 0) {
            if (I.y() > 0) {
                I.j();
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
                int i3 = brb.i6;
                Drawable Y = brb.Y(getThemedColor(i3), 0, 0);
                wrb M = asb.M(i3);
                wqb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                asb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = aec.h(intValue).f();
                rc0 rc0Var = new rc0((wqb) null);
                rc0Var.q(f);
                mk3 mk3Var = new mk3(this, getParentActivity(), z);
                linearLayout.addView(mk3Var, dve.t(34, 34, 16, 12, 0, 0, 0));
                df0 df0Var = new df0(getParentActivity());
                if (z) {
                    df0Var.setScaleX(0.833f);
                    df0Var.setScaleY(0.833f);
                }
                df0Var.setRoundRadius(hm.L(16.0f));
                df0Var.getImageReceiver().d = intValue;
                df0Var.g(f, rc0Var);
                mk3Var.addView(df0Var, dve.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                asb.X(textView, brb.j5, getResourceProvider());
                textView.setText(nec.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, dve.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new af(this, intValue, I, (byte) 7));
                I.q(linearLayout, dve.o(230, 48));
            }
        }
        ShapeDrawable b0 = brb.b0(hm.L(24.0f), getThemedColor(brb.d6));
        b0.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
        I.z.set(-hm.L(4.0f), -hm.L(4.0f), -hm.L(4.0f), -hm.L(4.0f));
        I.X(b0);
        I.b0(0.0f, -hm.L(4.0f));
        I.W(5);
        I.a0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        boolean z3;
        z8b v3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int i;
        float f;
        float f2;
        if (this.F0 != null && this.J == null) {
            sj3 sj3Var = this.H3;
            if ((sj3Var == null || !sj3Var.c()) && !this.s3 && (aVar = this.actionBar) != null && !aVar.z() && !this.n2) {
                seb sebVar = seb.H2;
                int i2 = 0;
                if ((sebVar != null && sebVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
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
                    pj3 pj3Var = this.F0;
                    if (z4 != z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    pj3Var.p(z, z5);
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
                        ofFloat.addUpdateListener(new cf0(this, (byte) 4));
                        this.K.addListener(new wh2(this, (byte) 10));
                        this.K.setDuration(200L);
                        this.K.setInterpolator(r53.f);
                        this.K.start();
                    } else {
                        pj3 pj3Var2 = this.F0;
                        if (z7 && !isInPreviewMode()) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        pj3Var2.setVisibility(i);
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
                        ofFloat2.addUpdateListener(new gk3(this, f5, z3, f3));
                        this.J.addListener(new yj3(this, z3, (byte) 2));
                        this.J.setDuration(200L);
                        this.J.setInterpolator(r53.f);
                        this.J.start();
                        return;
                    }
                    this.L = z3;
                    pj3 pj3Var3 = this.F0;
                    if ((z3 || this.M) && !isInPreviewMode()) {
                        i3 = 0;
                    }
                    pj3Var3.setVisibility(i3);
                    if (!z3) {
                        W4(0.0f);
                    } else {
                        this.A3 = -hm.L(81.0f);
                        W4(-q3());
                    }
                    while (true) {
                        al3[] al3VarArr = this.f0;
                        if (i2 >= al3VarArr.length) {
                            break;
                        }
                        al3 al3Var = al3VarArr[i2];
                        if (al3Var != null) {
                            al3Var.a.requestLayout();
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
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + hm.L(9.0f) + hm.L(7.0f) + hm.L(2.0f));
        }
        int i = (this.a3 > 0L ? 1 : (this.a3 == 0L ? 0 : -1));
        int i2 = this.m4;
        if (i != 0) {
            return hm.L(72.0f) + i2;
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
            ((q49) ((rc0) this.O1.h.getImageReceiver().n0).K).C(true);
        } catch (Exception unused) {
        }
        if (this.h4 == null) {
            up5 up5Var = new up5(0, true, true);
            this.h4 = up5Var;
            up5Var.I = true;
            up5Var.a = this;
            up5Var.b = new lk3(this);
            getMediaDataController().z();
            getMessagesController().m3();
            getMessagesController().p3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(aec.h(this.currentAccount).e()));
        if (Y1 == null) {
            Y1 = aec.h(this.currentAccount).f();
        }
        if (Y1 == null) {
            return;
        }
        o22 o22Var = this.h4.c;
        if (o22Var != null) {
            o22Var.I0();
        }
        up5 up5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = false;
        }
        up5Var2.n(z, new ai3(this, (byte) 5), new ci3(this, (byte) 0), 0);
    }

    public final void F5(int i, boolean z) {
        boolean z2;
        if (this.A0 != null && this.T0 == 0 && !this.n2) {
            this.U3 = i;
            ee7 x3 = x3();
            this.U3 = -1;
            boolean z3 = false;
            if (x3 != null && getMessagesController().U0().size() > 1 && getMessagesController().v2(x3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ok3 ok3Var = this.A0;
            if (z && ok3Var.getVisibility() == 0) {
                z3 = true;
            }
            ok3Var.m(z2, z3);
        }
    }

    public final boolean G2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i < arrayList.size()) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
                if (N0 != null && !de2.l(N0)) {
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
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
        if (!nec.w(Y1)) {
            return false;
        }
        ArrayList l = ye7.t1(this.currentAccount).h4.l(-Y1.id);
        if ((l != null && !l.isEmpty()) || !ye7.t1(this.currentAccount).h4.e(-Y1.id)) {
            return false;
        }
        return true;
    }

    public final void G4() {
        if (!this.R3) {
            ei5 ei5Var = this.r0;
            if (ei5Var != null) {
                if (ei5Var.W) {
                    return;
                }
                hm.B2(ei5Var);
            }
            SpannableStringBuilder N2 = hm.N2(nd6.N0("StoriesPremiumHint2").replace('\n', ' '), brb.xj, 0, new ki3(this, (byte) 16), null);
            ei5 ei5Var2 = new ei5(getParentActivity(), 2);
            ei5Var2.r(8.0f);
            ei5Var2.d = 8000L;
            ei5Var2.j(true);
            ei5Var2.q(true);
            ei5Var2.h = hm.q.x - hm.L(148.0f);
            ei5Var2.u(N2);
            ei5Var2.o(1.0f, -40.0f);
            ei5Var2.i(getThemedColor(brb.wj));
            this.r0 = ei5Var2;
            ei5Var2.setTranslationY((-this.m4) - this.o4);
            ((ViewGroup) this.fragmentView).addView(this.r0, dve.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
            this.r0.w();
            return;
        }
        ei5 ei5Var3 = this.q0;
        if (ei5Var3 != null) {
            ei5Var3.f(true);
        }
        xy n = ye7.t1(this.currentAccount).P1().n();
        if (n != null && n.a(this.currentAccount, 1)) {
            showDialog(new j66(n.b(), this.currentAccount, null, getParentActivity(), this));
            return;
        }
        seb D = seb.D(getParentActivity(), this.currentAccount);
        D.y = new jj3(this);
        D.R(null);
    }

    public final void G5(int r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.G5(int, boolean):void");
    }

    public final void H2() {
        int themedColor;
        yl8 yl8Var;
        ej3 ej3Var;
        a0a a0aVar;
        srb srbVar;
        hk3 hk3Var = this.D0;
        if (hk3Var != null && (a0aVar = hk3Var.e0) != null && (srbVar = a0aVar.l0) != null) {
            int childCount = srbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = srbVar.getChildAt(i);
                if (childAt instanceof yh5) {
                    yh5 yh5Var = (yh5) childAt;
                    rc0 rc0Var = yh5Var.c;
                    boolean D = fh3.D(yh5Var.f);
                    int i2 = yh5Var.h;
                    if (D) {
                        TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(yh5Var.f));
                        yh5Var.e = Y1;
                        rc0Var.q(Y1);
                    } else {
                        rc0Var.p(ye7.t1(i2).N0(Long.valueOf(-yh5Var.f)));
                        yh5Var.e = null;
                    }
                    yh5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i3 >= al3VarArr.length) {
                    break;
                }
                al3 al3Var = al3VarArr[i3];
                if (al3Var != null && (ej3Var = al3Var.n) != null) {
                    ej3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.J(getThemedColor(brb.G8), true);
            this.actionBar.K(getThemedColor(brb.E8), false, true);
            this.actionBar.K(getThemedColor(brb.F8), true, true);
            this.actionBar.L(getThemedColor(brb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(brb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            um umVar = this.F3;
            if (umVar != null) {
                umVar.k(Integer.valueOf(themedColor2));
            }
            zn znVar = this.G3;
            if (znVar != null) {
                znVar.setColor(themedColor2);
            }
        }
        am3 am3Var = this.O1;
        if (am3Var != null) {
            brb.F1(am3Var.getBackground(), brb.w0(null, brb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(brb.v8));
        }
        ij3 ij3Var = this.D1;
        if (ij3Var != null) {
            ij3Var.updateColors();
        }
        ok3 ok3Var = this.A0;
        if (ok3Var != null) {
            jm0 jm0Var = ok3Var.G0;
            if (jm0Var != null) {
                jm0Var.updateColors();
            }
            jp0 jp0Var = ok3Var.A0;
            if (jp0Var != null) {
                jp0Var.e();
            }
            ok3Var.invalidate();
        }
        xi4 xi4Var = this.c0;
        if (xi4Var != null) {
            xi4Var.updateColors();
        }
        hk3 hk3Var2 = this.D0;
        if (hk3Var2 != null && (yl8Var = hk3Var2.s0) != null) {
            yl8Var.c();
        }
        wlc wlcVar = this.b0;
        if (wlcVar != null) {
            wlcVar.updateColors();
        }
        wy9 wy9Var = this.a0;
        if (wy9Var != null) {
            wy9Var.updateColors();
        }
        if (this.L0 != null) {
            int p = co2.p(getThemedColor(brb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            tb tbVar = this.L0;
            if (z) {
                if (((ColorDrawable) tbVar.getForeground()).getColor() != p) {
                    ((ColorDrawable) this.L0.getForeground()).setColor(p);
                }
            } else {
                tbVar.setForeground(new ColorDrawable(p));
            }
        }
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.updateColors();
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.updateColors();
        }
        int i4 = brb.d6;
        this.t4.a(getThemedColor(i4));
        el3 el3Var = this.L1;
        if (el3Var != null) {
            el3Var.updateColors();
        }
        dl3 dl3Var = this.M1;
        if (dl3Var != null) {
            dl3Var.setColor(brb.w0(null, i4, false));
        }
        gj3 gj3Var = this.J1;
        if (gj3Var != null) {
            gj3Var.updateColors();
        }
        gj3 gj3Var2 = this.H1;
        if (gj3Var2 != null) {
            gj3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            pj3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(brb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        nk3 nk3Var = this.Y;
        if (nk3Var != null) {
            nk3Var.updateColors();
        }
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        char c;
        if (dialog != null) {
            int i = this.f0[0].s;
            ee7 ee7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.z() || this.actionBar.A(null))) {
                ee7[] ee7VarArr = getMessagesController().N;
                if (this.f0[0].s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                ee7Var = ee7VarArr[c];
            }
            if (ee7Var != null) {
                if (ee7Var.j.indexOfKey(dialog.id) >= 0) {
                    return true;
                }
            } else {
                return dialog.pinned;
            }
        }
        return false;
    }

    public final boolean H4(al3 al3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat b1;
        if (al3Var != null && dialog != null) {
            if (!getMessagesController().q4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(al3Var)) {
                    return true;
                }
                ee7 s3 = s3(al3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = ye7.t5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (fh3.B(j) && (b1 = ye7.t1(i3).b1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = b1.user_id;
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
        TLRPC.Chat N0;
        ij3 ij3Var;
        if ((this.U0 <= 1 && ((ij3Var = this.D1) == null || ij3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !fh3.y(j) || (N0 = getMessagesController().N0(Long.valueOf(-j))) == null || de2.N(N0) || !N0.slowmode_enabled) {
            return true;
        }
        jk.r0(this, nd6.M0(2131745006, null), nd6.M0(2131744998, null), null);
        return false;
    }

    public final void I2() {
        hm.d3(new ai3(this, (byte) 7), 300L);
    }

    public final boolean I3(int i) {
        char c;
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            ye7 messagesController = getMessagesController();
            ee7[] ee7VarArr = getMessagesController().N;
            if (i == 8) {
                c = 1;
            } else {
                c = 0;
            }
            if (messagesController.v2(ee7VarArr[c])) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(al3 al3Var) {
        if (al3Var == null) {
            return false;
        }
        if (K3(al3Var)) {
            return true;
        }
        ee7 s3 = s3(al3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = ye7.t5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J2(al3 al3Var) {
        if (!this.H3.c()) {
            int i = (int) (-this.O);
            int q3 = q3();
            int r3 = r3();
            if (i != 0 && i != q3 && i != r3 && al3Var.a.canScrollVertically(-1)) {
                if (r3 < i && i < q3) {
                    int L = hm.L(48.0f);
                    int i2 = i - r3;
                    int i3 = L / 2;
                    kq kqVar = al3Var.b;
                    if (i2 < i3) {
                        kqVar.z(-i2);
                        return true;
                    }
                    kqVar.z(L - i2);
                    return true;
                }
                float f = 1.0f;
                if (this.w3 != 1.0f) {
                    f = Utilities.i((-this.O) / hm.L(81.0f), 1.0f, 0.0f);
                }
                int i4 = (f > this.F0.C0 ? 1 : (f == this.F0.C0 ? 0 : -1));
                kq kqVar2 = al3Var.b;
                if (i4 < 0) {
                    kqVar2.z(-i);
                    return true;
                }
                kqVar2.z(r3 - i);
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
            if (de2.r0(chat)) {
                getMessagesController().V(0, j, z2);
            } else {
                getMessagesController().e0(-j, getMessagesController().Y1(Long.valueOf(getUserConfig().e())), null, z2, false);
            }
        } else {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        }
        if (hm.O1()) {
            getNotificationCenter().k(op7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean K2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 != 15 && i2 != 16 && this.j2 == null && this.u2) {
            if (fh3.y(j)) {
                long j2 = -j;
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j2));
                if (de2.T(N0) && !N0.megagroup) {
                    if (!this.s2) {
                        TLRPC.Chat N02 = ye7.t1(this.currentAccount).N0(Long.valueOf(j2));
                        if ((de2.n(N02) || N02.megagroup) && (i = this.V0) != 2 && i != 3) {
                            return true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = nd6.M0(2131745292, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    int i3 = this.V0;
                    if (i3 == 3) {
                        ieVar.U = nd6.M0(2131743712, null);
                    } else if (i3 == 2) {
                        ieVar.U = nd6.M0(2131746282, null);
                    } else {
                        ieVar.U = nd6.M0(2131752382, null);
                    }
                    alertDialog$Builder.g(nd6.M0(2131747526, null), null);
                    showDialog(ieVar);
                    return false;
                }
                return true;
            } else if (fh3.B(j)) {
                if (this.V0 != 0 || this.W0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = nd6.M0(2131745292, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = M02;
                    int i4 = this.V0;
                    if (i4 == 3) {
                        ieVar2.U = nd6.M0(2131743711, null);
                    } else if (i4 != 0) {
                        ieVar2.U = nd6.M0(2131746871, null);
                    } else {
                        ieVar2.U = nd6.M0(2131748826, null);
                    }
                    alertDialog$Builder2.g(nd6.M0(2131747526, null), null);
                    showDialog(ieVar2);
                    return false;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public final boolean K3(al3 al3Var) {
        if (al3Var != null && I3(al3Var.s)) {
            return true;
        }
        return false;
    }

    public final void K4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void L2(boolean z) {
        qp2 qp2Var;
        TLRPC.ChatFull chatFull;
        boolean z2;
        el3 el3Var = this.L1;
        if (el3Var != null && (qp2Var = this.S1) != null && (chatFull = this.c3) != null) {
            if (this.a3 != 0 && chatFull.requests_pending > 0 && !this.b.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            el3Var.j(qp2Var, z2, z);
            this.S1.setTitle(nd6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
        }
    }

    public final void L3() {
        c31 c31Var = new c31(getParentActivity(), this.resourceProvider);
        c31Var.h(2131624009, new String[0]);
        c31Var.b.setText(nd6.M0(2131742410, null));
        v31.g(this, c31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, ee7 ee7Var, int i, boolean z2) {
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
        if (ee7Var != null) {
            int i5 = ee7Var.j.get(j, Integer.MIN_VALUE);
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
        if (ee7Var != null) {
            LongSparseIntArray longSparseIntArray = ee7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(ee7Var);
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
                    al3 al3Var = this.f0[0];
                    bj3 bj3Var = al3Var.c;
                    if (al3Var.s == 0 && y3() && this.f0[0].w == 2) {
                        i4 = 1;
                    }
                    bj3Var.g1(i4, (int) this.O);
                    return;
                } else if (i6 >= 0 && i3 == i6) {
                    hm.d3(new ai3(this, (byte) 26), 200L);
                    return;
                }
            }
            U4(false, true);
        }
    }

    public final void M2(defpackage.al3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.M2(al3):void");
    }

    public final void M3(int i) {
        Object obj;
        ebc G = this.D0.r0.G(i);
        if (G != null) {
            obj = G.H;
        } else {
            obj = null;
        }
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = rs0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.S2(j);
            }
            presentFragment(f0);
        } else if (obj instanceof s67) {
            s67 s67Var = (s67) obj;
            Bundle bundle = new Bundle();
            int i3 = (s67.B0(s67Var.k) > 0L ? 1 : (s67.B0(s67Var.k) == 0L ? 0 : -1));
            TLRPC.Message message = s67Var.k;
            if (i3 >= 0) {
                bundle.putLong("user_id", s67.B0(message));
            } else {
                bundle.putLong("chat_id", -s67.B0(message));
            }
            bundle.putInt("message_id", s67Var.e1());
            zv1 zv1Var = new zv1(bundle);
            C3(zv1Var, s67Var);
            presentFragment(zv1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(brb.d6));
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
        vz9 vz9Var = this.D0.r0;
        if (i >= vz9Var.a0 && i < vz9Var.b0) {
            ebc G = vz9Var.G(i);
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
            String M0 = nd6.M0(2131754141, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.a0(null, null, 2131754140, "\"" + nec.r(user) + "\"");
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.j(nd6.M0(2131746016, null), new t82(this, (TLRPC.User) obj, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        al3[] al3VarArr = this.f0;
        if (al3VarArr != null && !this.U1) {
            for (al3 al3Var : al3VarArr) {
                if (al3Var.getVisibility() == 0) {
                    if (z) {
                        zi3 zi3Var = al3Var.y;
                        zi3Var.D();
                        zi3Var.A = true;
                    }
                    al3Var.b(z);
                    M2(al3Var);
                }
            }
        }
        ok3 ok3Var = this.A0;
        if (ok3Var != null && ok3Var.getVisibility() == 0) {
            this.A0.d();
        }
    }

    public final void O2() {
        if (this.f0 != null) {
            int F2 = F2();
            int i = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i < al3VarArr.length) {
                    al3 al3Var = al3VarArr[i];
                    if (al3Var != null) {
                        xk3 xk3Var = al3Var.a;
                        xk3Var.setPadding(0, xk3Var.g3, 0, F2);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void O3(al3 al3Var, View view, int i) {
        int i2;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        if (view instanceof h75) {
            return;
        }
        boolean z = view instanceof xg3;
        if (z) {
            xg3 xg3Var = (xg3) view;
            if (xg3Var.o2) {
                i5(xg3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            D4(view, i, 0.0f, al3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof tnb)) {
            al3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = ht2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            re5 re5Var = new re5(l);
            re5Var.Z = new cj3(this);
            presentFragment(re5Var);
            return;
        }
        if ((view instanceof am3) && ((i2 = al3Var.s) == 7 || i2 == 8)) {
            kl3 kl3Var = (kl3) al3Var.d.N.get(0);
            if (kl3Var != null && kl3Var.a == 17) {
                tL_chatlists_chatlistUpdates = kl3Var.i;
            } else {
                tL_chatlists_chatlistUpdates = null;
            }
            if (tL_chatlists_chatlistUpdates != null) {
                ee7 ee7Var = getMessagesController().N[al3Var.s - 7];
                if (ee7Var != null) {
                    int i5 = ee7Var.a;
                    ?? nz0Var = new nz0(this, false);
                    nz0Var.T1 = -1;
                    nz0Var.X1 = "";
                    nz0Var.Y1 = new ArrayList();
                    nz0Var.a2 = "";
                    nz0Var.c2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    nz0Var.d2 = arrayList;
                    nz0Var.u2 = -1;
                    nz0Var.x2 = -5;
                    nz0Var.T1 = i5;
                    nz0Var.V1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    nz0Var.b2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            } else if (((ee7) arrayList2.get(i4)).a == i5) {
                                nz0Var.X1 = ((ee7) arrayList2.get(i4)).b;
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                    nz0Var.b1();
                    showDialog(nz0Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.z() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((xg3) view).Z1;
            hm.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, al3Var.d);
    }

    public final void O4(al3 al3Var) {
        int i;
        xl4 xl4Var;
        if (al3Var.getVisibility() != 0) {
            return;
        }
        int i2 = al3Var.d.w;
        if (al3Var.s == 0 && y3() && al3Var.a.getChildCount() == 0 && al3Var.w == 2) {
            ((v66) al3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        al3Var.d.getClass();
        al3Var.d.Q();
        int b = al3Var.d.b();
        if (b == 1 && i2 == 1 && al3Var.d.d(0) == 5) {
            al3Var.b(true);
        } else {
            al3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                al3Var.E.b(i2);
            }
        }
        try {
            xk3 xk3Var = al3Var.a;
            if (this.Y2 == 0 && this.a3 == 0) {
                xl4Var = al3Var.x;
            } else {
                xl4Var = null;
            }
            xk3Var.setEmptyView(xl4Var);
        } catch (Exception e) {
            fd4.g(e, true);
        }
        M2(al3Var);
    }

    public final void P2() {
        db2 db2Var = this.A1;
        if (db2Var != null) {
            db2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + hm.L(9.0f) + hm.L(7.0f));
        }
    }

    public final void P3() {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).w()) {
            finishPreviewFragment();
        } else if (this.T0 == 10) {
            if (this.E2 != null) {
                ArrayList arrayList = this.K2;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.add(mh7.a(((Long) arrayList.get(i)).longValue(), 0L));
                    }
                    this.E2.q(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
                }
            }
        } else if (ye7.t1(this.currentAccount).y2()) {
            i5.b(this.currentAccount);
        } else {
            presentFragment(new ContactsActivity(ht2.l("destroyAfterSelect", true)));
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
            animatorSet.setInterpolator(r53.f);
            animatorSet.setDuration(250L);
            animatorSet.start();
        }
    }

    public final void Q2() {
        int i;
        al3 al3Var;
        boolean z = true;
        float p3 = p3(true);
        ok3 ok3Var = this.A0;
        if (ok3Var != null) {
            if (ok3Var.getAlpha() == p3) {
                z = false;
            }
            float R1 = hm.R1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(R1);
            this.A0.setScaleY(R1);
            ok3 ok3Var2 = this.A0;
            if (p3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            ok3Var2.setVisibility(i);
            if (z && (al3Var = this.f0[0]) != null) {
                al3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void Q3() {
        ye7.t1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    public final void Q4(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.Q4(int):void");
    }

    public final void R2() {
        int i;
        int i2;
        float f = this.n.e;
        float R1 = hm.R1(0.2f, 1.0f, f);
        kj3 kj3Var = this.E1;
        int i3 = 8;
        if (kj3Var != null) {
            kj3Var.setScaleX(R1);
            this.E1.setScaleY(R1);
            this.E1.setAlpha(f);
            kj3 kj3Var2 = this.E1;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            kj3Var2.setVisibility(i2);
        }
        db2 db2Var = this.A1;
        if (db2Var != null) {
            db2Var.setAlpha(f);
            db2 db2Var2 = this.A1;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            db2Var2.setVisibility(i);
            this.A1.getFadeView().setAlpha(f);
            View fadeView = this.A1.getFadeView();
            if (i4 > 0) {
                i3 = 0;
            }
            fadeView.setVisibility(i3);
        }
    }

    public final void R3(ie[] ieVarArr) {
        mq2.e(ieVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        int i;
        int i2;
        sj3 sj3Var = this.H3;
        if (sj3Var != null && sj3Var.c()) {
            return;
        }
        if (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.L && !z2 && !this.F0.g()) {
            i2 = -hm.L(81.0f);
        } else {
            i2 = 0;
        }
        al3[] al3VarArr = this.f0;
        if (z) {
            ey6 ey6Var = al3VarArr[0].r;
            ey6Var.b = 1;
            ey6Var.m(i, i2, false, false);
            P4();
            return;
        }
        al3VarArr[0].c.g1(i, i2);
        P4();
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        br4.d(this.actionBar.getBackButton(), Math.max(this.w3, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e)));
    }

    public final void S3(ie ieVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (tLObject != null) {
            this.arguments.getString("importTitle");
            String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
            ju juVar = new ju(this, j, (byte) 14);
            Pattern pattern = jk.a;
            if (getParentActivity() != null) {
                if (chat != null || user != null) {
                    int currentAccount = getCurrentAccount();
                    Activity parentActivity = getParentActivity();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    long e2 = aec.h(currentAccount).e();
                    TextView textView = new TextView(parentActivity);
                    asb.X(textView, brb.j5, null);
                    textView.setTextSize(1, 16.0f);
                    if (nd6.a0) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    textView.setGravity(i | 48);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    alertDialog$Builder.n(frameLayout);
                    rc0 rc0Var = new rc0((wqb) null);
                    rc0Var.s(hm.L(12.0f));
                    df0 df0Var = new df0(parentActivity);
                    df0Var.setRoundRadius(hm.L(20.0f));
                    if (nd6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    frameLayout.addView(df0Var, dve.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                    TextView textView2 = new TextView(parentActivity);
                    te4.w(textView2, brb.E8, null, 1, 20.0f);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    if (nd6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView2.setGravity(i3 | 16);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setText(nd6.M0(2131748967, null));
                    boolean z = nd6.a0;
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
                    frameLayout.addView(textView2, dve.d(-1, -2.0f, i8, f, 11.0f, i6, 0.0f));
                    if (nd6.a0) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    frameLayout.addView(textView, dve.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                    if (user != null) {
                        if (nec.B(user)) {
                            rc0Var.p = 0.8f;
                            rc0Var.f(12);
                            df0Var.n(null, null, rc0Var, user);
                        } else if (user.id == e2) {
                            rc0Var.p = 0.8f;
                            rc0Var.f(1);
                            df0Var.n(null, null, rc0Var, user);
                        } else {
                            rc0Var.p = 1.0f;
                            rc0Var.q(user);
                            df0Var.g(user, rc0Var);
                        }
                    } else {
                        rc0Var.p(chat);
                        df0Var.g(chat, rc0Var);
                    }
                    textView.setText(hm.S2(str));
                    alertDialog$Builder.j(nd6.M0(2131748987, null), new m0(juVar, (byte) 12));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            }
            return;
        }
        jk.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
        getNotificationCenter().k(op7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        lz9 lz9Var = this.Z;
        if (lz9Var != null) {
            lz9Var.b(true);
        }
        nk3 nk3Var = this.Y;
        if (nk3Var != null) {
            nk3Var.r.setText(str);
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
        br4.d(this.h0, yqb.C(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        al3[] al3VarArr;
        this.d0 = f;
        for (al3 al3Var : this.f0) {
            xk3 xk3Var = al3Var.a;
            for (int i = 0; i < xk3Var.getChildCount(); i++) {
                View childAt = xk3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= al3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void U2() {
        float f;
        if (rha.r.isEmpty()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        br4.d(this.g0, yqb.C(f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
            al3 al3Var = this.f0[0];
            al3Var.d.H = z;
            if (!z && z2) {
                boolean e0 = al3Var.a.e0();
                al3[] al3VarArr = this.f0;
                if (e0) {
                    al3VarArr[0].a.post(new ai3(this, (byte) 0));
                } else {
                    al3VarArr[0].d.f();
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
        br4.d(this.k0, yqb.C(f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            pj3Var.invalidate();
        }
    }

    public final void V3(int i, bw5 bw5Var) {
        CharSequence charSequence;
        if (this.currentAccount != i) {
            bw5Var.u();
            if (getParentActivity() == null) {
                return;
            }
            vk3 vk3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence2 = this.H2;
            ij3 ij3Var = this.D1;
            if (ij3Var != null) {
                charSequence = ij3Var.getFieldText();
            } else {
                charSequence = null;
            }
            launchActivity.N0(i);
            bl3 bl3Var = new bl3(this.arguments);
            bl3Var.E2 = vk3Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    bl3Var.F2 = null;
                } else {
                    bl3Var.F2 = arrayList;
                    bl3Var.G2 = null;
                    bl3Var.O2 = false;
                    if (bl3Var.D1 != null) {
                        bl3Var.D2(charSequence);
                    } else {
                        bl3Var.b4 = charSequence;
                    }
                }
            } else if (str != null) {
                bl3Var.Y4(charSequence, str);
            } else if (charSequence2 != null) {
                if (charSequence2.length() == 0) {
                    bl3Var.H2 = null;
                } else {
                    bl3Var.H2 = charSequence2;
                    bl3Var.G2 = null;
                    bl3Var.F2 = null;
                    if (bl3Var.D1 != null) {
                        bl3Var.D2(charSequence);
                    } else {
                        bl3Var.b4 = charSequence;
                    }
                }
            }
            launchActivity.u0(bl3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        al3 al3Var;
        if (rha.o() > 1 && ga6.e(32768)) {
            al3[] al3VarArr = this.f0;
            if (z) {
                if (al3VarArr != null && (al3Var = al3VarArr[0]) != null) {
                    al3Var.setLayerType(2, null);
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
            if (al3VarArr != null) {
                int i = 0;
                while (true) {
                    al3[] al3VarArr2 = this.f0;
                    if (i >= al3VarArr2.length) {
                        break;
                    }
                    al3 al3Var2 = al3VarArr2[i];
                    if (al3Var2 != null) {
                        al3Var2.setLayerType(0, null);
                        al3Var2.setClipChildren(true);
                        al3Var2.setClipToPadding(true);
                        al3Var2.a.setClipChildren(true);
                    }
                    i++;
                }
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setLayerType(0, null);
            }
            pj3 pj3Var = this.F0;
            if (pj3Var != null) {
                pj3Var.setLayerType(0, null);
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                ((ViewGroup) view2).setClipChildren(true);
                this.fragmentView.requestLayout();
            }
        }
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        sj3 sj3Var;
        tb tbVar;
        ok3 ok3Var;
        boolean z2;
        boolean z3;
        if (!this.s3 && (((sj3Var = this.H3) == null || !sj3Var.c()) && (((tbVar = this.L0) == null || tbVar.getVisibility() != 0) && ((ok3Var = this.A0) == null || !ok3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                ok3 ok3Var2 = this.A0;
                if (ok3Var2 != null && ok3Var2.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getFirstTabId()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ok3 ok3Var3 = this.A0;
                if (ok3Var3 != null && ok3Var3.getTabsCount() >= 2 && this.A0.getCurrentTabId() != this.A0.getLastTabId()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                rha.m(this.currentAccount);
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

    public final void W2() {
        br4.d(this.m0, yqb.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final void W3() {
        ye7.t1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        al3[] al3VarArr = this.f0;
        int i = 0;
        if (al3VarArr != null) {
            int paddingTop = al3VarArr[0].a.getPaddingTop() + ((int) f);
            int i2 = 0;
            while (true) {
                al3[] al3VarArr2 = this.f0;
                if (i2 >= al3VarArr2.length) {
                    break;
                }
                al3VarArr2[i2].a.setTopGlowOffset(paddingTop);
                i2++;
            }
        }
        if (this.fragmentView != null && f != this.O) {
            this.O = f;
            v31 v31Var = this.q3;
            if (v31Var != null) {
                v31Var.l();
            }
            if (this.G3 != null) {
                float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
                zn znVar = this.G3;
                float f2 = (int) f;
                float f3 = znVar.f;
                znVar.h = f2;
                znVar.setTranslationY(f3 + f2);
                this.G3.setAlpha(owe.a(currentActionBarHeight, 0.0f, 1.0f));
                zn znVar2 = this.G3;
                if (currentActionBarHeight <= 0.0f) {
                    i = 4;
                }
                znVar2.setVisibility(i);
            }
            a3();
            this.fragmentView.invalidate();
        }
    }

    @Override
    public final void X(float f, int i) {
        r7 r7Var;
        if (i == 3 && (r7Var = this.m0) != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
            if (this.d.f) {
                animatedVectorDrawable.start();
                if (rha.o() != 0) {
                    TLRPC.TL_help_premiumPromo tL_help_premiumPromo = iu6.d0(this.currentAccount).E;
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
                            ad4.G(this.currentAccount).X(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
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

    public final void X2() {
        boolean z;
        tb tbVar;
        if (!this.l2 && ((tbVar = this.L0) == null || tbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8)) {
            z = true;
        } else {
            z = false;
        }
        a54 a54Var = this.K3;
        if (a54Var != null) {
            ((fl6) a54Var.b).E.a(z, true);
        }
    }

    public final void X3() {
        if (this.h4.g()) {
            ye7.t1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        if (rha.o() != 0) {
            ga6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        S2();
        br4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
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
            ye7 messagesController = getMessagesController();
            messagesController.j0 = false;
            messagesController.getNotificationCenter().k(op7.r, Boolean.TRUE);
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
            i = 2131745402;
        } else {
            i = 2131745509;
        }
        String M0 = nd6.M0(i, null);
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
        if (i == 103 && de2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || de2.t0(chat2)) {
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
                    bl3.this.J4(i, j, chat2, z, z2);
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
        if (rha.o() <= 0) {
            boolean z = f21.a;
        } else if (this.d4 != f) {
            boolean z2 = true;
            if (rha.o() > 1 && ga6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-hm.L(40.0f));
                pj3 pj3Var = this.F0;
                if (pj3Var != null) {
                    pj3Var.setTranslationX(f2);
                }
                nk3 nk3Var = this.Y;
                if (nk3Var != null) {
                    nk3Var.setTranslationX(f2);
                }
                sj3 sj3Var = this.H3;
                if (sj3Var != null && sj3Var.getFragmentView() != null && !this.E) {
                    this.H3.getFragmentView().setTranslationX(f2);
                    return;
                }
                return;
            }
            float f3 = 1.0f - this.d4;
            float f4 = (-hm.L(4.0f)) * f3;
            float f5 = 1.0f - (f3 * 0.05f);
            pj3 pj3Var2 = this.F0;
            if (pj3Var2 != null) {
                pj3Var2.setScaleX(f5);
                this.F0.setScaleY(f5);
                this.F0.setTranslationX(f4);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            nk3 nk3Var2 = this.Y;
            if (nk3Var2 != null) {
                nk3Var2.setTranslationX(f4);
                this.Y.setScaleX(f5);
                this.Y.setScaleY(f5);
            }
            sj3 sj3Var2 = this.H3;
            if (sj3Var2 != null && sj3Var2.getFragmentView() != null) {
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
        float a = 1.0f - owe.a(((-this.O) - r3()) / hm.L(48.0f), 0.0f, 1.0f);
        float max = Math.max(this.w3, this.h.e);
        float f2 = this.b.e;
        if (this.T0 != 2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float max2 = f * (1.0f - this.c.e) * (1.0f - max) * Math.max(f2, (1.0f - t3()) * a);
        this.Y.setAlpha(max2);
        nk3 nk3Var = this.Y;
        boolean z = false;
        if (max2 > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        nk3Var.setVisibility(i);
        if (max2 <= 0.01f) {
            z = true;
        }
        this.f.a(z, true);
    }

    public final void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", aec.h(this.currentAccount).e());
        presentFragment(new zv1(bundle));
    }

    public final void a5(al3 al3Var, float f) {
        int i;
        if (this.U != f) {
            this.U = f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            al3Var.a.setViewsOffset(f);
            xk3 xk3Var = al3Var.a;
            if (i2 != 0) {
                i = 2;
            } else {
                i = 0;
            }
            xk3Var.setOverScrollMode(i);
            this.fragmentView.invalidate();
            if (f > hm.L(90.0f) && !this.V) {
                pj3 pj3Var = this.F0;
                ValueAnimator valueAnimator = pj3Var.I0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    pj3Var.i(pj3Var.q0, true);
                    this.V = true;
                    getOrCreateStoryViewer().u(new ki3(this, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.Zk));
        hashSet.add(Integer.valueOf(brb.Yk));
        hashSet.add(Integer.valueOf(brb.dl));
        hashSet.add(Integer.valueOf(brb.cl));
        hashSet.add(Integer.valueOf(brb.bl));
        hashSet.add(Integer.valueOf(brb.al));
        hashSet.add(Integer.valueOf(brb.Ti));
        hashSet.add(Integer.valueOf(brb.g8));
        hashSet.add(Integer.valueOf(brb.Ne));
        hashSet.add(Integer.valueOf(brb.Jj));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Me));
        hashSet.add(Integer.valueOf(brb.Le));
        hashSet.add(Integer.valueOf(brb.Ke));
        hashSet.add(Integer.valueOf(brb.Je));
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.xj));
        hashSet.add(Integer.valueOf(brb.T8));
        hashSet.add(Integer.valueOf(brb.f9));
        hashSet.add(Integer.valueOf(brb.W8));
        hashSet.add(Integer.valueOf(brb.V8));
        hashSet.add(Integer.valueOf(brb.U8));
        hashSet.add(Integer.valueOf(brb.S9));
        hashSet.add(Integer.valueOf(brb.R9));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.m9));
        hashSet.add(Integer.valueOf(brb.Zl));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.e9));
        hashSet.add(Integer.valueOf(brb.d9));
        hashSet.add(Integer.valueOf(brb.c9));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.M7));
        hashSet.add(Integer.valueOf(brb.N7));
        hashSet.add(Integer.valueOf(brb.h9));
        hashSet.add(Integer.valueOf(brb.n9));
        hashSet.add(Integer.valueOf(brb.l9));
        hashSet.add(Integer.valueOf(brb.Y8));
        hashSet.add(Integer.valueOf(brb.o9));
        hashSet.add(Integer.valueOf(brb.j9));
        hashSet.add(Integer.valueOf(brb.k9));
        hashSet.add(Integer.valueOf(brb.L7));
        hashSet.add(Integer.valueOf(brb.b8));
        hashSet.add(Integer.valueOf(brb.a8));
        hashSet.add(Integer.valueOf(brb.Z7));
        hashSet.add(Integer.valueOf(brb.Y7));
        hashSet.add(Integer.valueOf(brb.X7));
        hashSet.add(Integer.valueOf(brb.W7));
        hashSet.add(Integer.valueOf(brb.V7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.K7));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.p6));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.qk));
        hashSet.add(Integer.valueOf(brb.Z5));
        hashSet.add(Integer.valueOf(brb.B9));
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.A9));
        hashSet.add(Integer.valueOf(brb.y9));
        hashSet.add(Integer.valueOf(brb.x9));
        hashSet.add(Integer.valueOf(brb.w9));
        hashSet.add(Integer.valueOf(brb.v9));
        hashSet.add(Integer.valueOf(brb.u9));
        hashSet.add(Integer.valueOf(brb.t9));
        hashSet.add(Integer.valueOf(brb.s9));
        hashSet.add(Integer.valueOf(brb.r9));
        hashSet.add(Integer.valueOf(brb.q9));
        hashSet.add(Integer.valueOf(brb.p9));
        hashSet.add(Integer.valueOf(brb.i9));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.b9));
        hashSet.add(Integer.valueOf(brb.a9));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.U9));
        hashSet.add(Integer.valueOf(brb.T9));
        hashSet.add(Integer.valueOf(brb.yi));
        hashSet.add(Integer.valueOf(brb.I5));
        hashSet.add(Integer.valueOf(brb.E8));
        hashSet.add(Integer.valueOf(brb.G8));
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
            float R1 = hm.R1(0.98f, 1.0f, f2);
            this.a0.setScaleX(R1);
            this.a0.setScaleY(R1);
            this.a0.setAlpha(f2);
            wy9 wy9Var = this.a0;
            if (f2 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            wy9Var.setVisibility(i2);
        }
        wlc wlcVar = this.b0;
        fn0 fn0Var = this.s;
        if (wlcVar != null) {
            float f3 = 1.0f - fn0Var.e;
            wlcVar.setAlpha(f3);
            wlc wlcVar2 = this.b0;
            if (f3 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            wlcVar2.setVisibility(i);
        }
        xi4 xi4Var = this.c0;
        if (xi4Var != null) {
            float f4 = fn0Var.e;
            xi4Var.setAlpha(f4);
            xi4 xi4Var2 = this.c0;
            if (f4 > 0.0f) {
                i3 = 0;
            }
            xi4Var2.setVisibility(i3);
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        iu6 d0 = iu6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new u97(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ys ysVar = new ys(getParentActivity(), this.currentAccount, getResourceProvider(), new ye3(this, r1, (byte) 3), new ke3(r1, (byte) 2));
        my0 i = um8.i(getParentActivity(), false, 1, getResourceProvider());
        i.O = ysVar;
        i.U0 = (byte) 49;
        i.show();
        my0[] my0VarArr = {i};
        i.L(brb.h5);
    }

    public final void c3(boolean z) {
        int i;
        int i2;
        if (this.D0 != null && this.actionBar != null) {
            int i3 = hm.n;
            int measuredHeight = this.actionBar.getMeasuredHeight() + hm.L(this.a);
            if (this.b0 != null) {
                i = hm.L(50.0f);
            } else {
                i = 0;
            }
            int i4 = measuredHeight + i;
            el3 el3Var = this.L1;
            if (el3Var != null) {
                i2 = (int) el3Var.c(hm.L(7.0f));
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            hk3 hk3Var = this.D0;
            SparseArray sparseArray = hk3Var.h;
            hk3Var.X0 = i5;
            hk3Var.Y0 = i3;
            az9 az9Var = hk3Var.b0;
            if (z) {
                az9Var.s1(0, i5, 0, i3);
            } else {
                az9Var.setPadding(0, i5, 0, i3);
            }
            hk3Var.P0.j(hk3Var.X0, hk3Var.Y0, z);
            uz9 uz9Var = hk3Var.c0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uz9Var.getLayoutParams();
            int i6 = marginLayoutParams.topMargin;
            int i7 = hk3Var.X0;
            if (i6 != i7 || marginLayoutParams.bottomMargin != hk3Var.Y0) {
                marginLayoutParams.topMargin = i7;
                marginLayoutParams.bottomMargin = hk3Var.Y0;
                uz9Var.requestLayout();
            }
            h0a.R(hk3Var.i0, hk3Var.l0, hk3Var.X0, hk3Var.Y0, z);
            h0a.R(hk3Var.n0, hk3Var.q0, hk3Var.X0, hk3Var.Y0, z);
            h0a.R(hk3Var.u0, hk3Var.x0, hk3Var.X0, hk3Var.Y0, z);
            yl8 yl8Var = hk3Var.s0;
            int i8 = hk3Var.X0;
            int i9 = hk3Var.Y0;
            yl8Var.setClipToPadding(false);
            scc sccVar = yl8Var.c;
            yl8Var.K = z;
            yl8Var.setPadding(0, i8, 0, i9);
            if (z) {
                sccVar.s1(0, i8, 0, i9);
            } else {
                sccVar.setPadding(0, i8, 0, i9);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) sccVar.getLayoutParams();
            marginLayoutParams2.topMargin = -i8;
            marginLayoutParams2.bottomMargin = -i9;
            yl8Var.K = false;
            sy9 sy9Var = hk3Var.J0;
            if (sy9Var != null) {
                sy9Var.b(hk3Var.X0, hk3Var.Y0, z);
            }
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) sparseArray.valueAt(i10);
                if (view instanceof fi4) {
                    ((fi4) view).j(hk3Var.X0, hk3Var.Y0, z);
                }
            }
            for (int i11 = 0; i11 < hk3Var.getChildCount(); i11++) {
                if (hk3Var.getChildAt(i11) instanceof fi4) {
                    ((fi4) hk3Var.getChildAt(i11)).j(hk3Var.X0, hk3Var.Y0, z);
                }
            }
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ye7.t1(this.currentAccount).p1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new fo0(this, tL_attachMenuBot, launchActivity, (byte) 22), 66);
    }

    public final boolean c5(defpackage.xg3 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.c5(xg3):boolean");
    }

    @Override
    public final boolean canBeginSlide() {
        ok3 ok3Var;
        if (!this.H3.c()) {
            if (this.T0 == 3 && (ok3Var = this.A0) != null && ok3Var.getVisibility() == 0 && this.A0.L > 0) {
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
            hk3 hk3Var = this.D0;
            if (hk3Var != null) {
                hk3Var.T();
                return true;
            }
            return true;
        }
        return super.closeLastFragment();
    }

    @Override
    public final a createActionBar(Context context) {
        x20 x20Var = new x20(this, context, this.resourceProvider, (byte) 2);
        x20Var.setAllowOverlayTitle(true);
        x20Var.H0 = true;
        if (x20Var.G0 == null) {
            b6 b6Var = new b6(x20Var.getContext(), (byte) 0);
            x20Var.G0 = b6Var;
            x20Var.addView(b6Var);
        }
        asb.l(x20Var, 3, brb.t8, getResourceProvider());
        asb.a(x20Var, brb.z8, getResourceProvider(), true);
        asb.l(x20Var, 1, brb.v8, getResourceProvider());
        asb.b(x20Var, brb.y8, getResourceProvider(), true);
        if (x20Var.z1 == null) {
            c6 c6Var = new c6(x20Var, x20Var.getContext(), x20Var.K0, x20Var.P0);
            x20Var.z1 = c6Var;
            c6Var.setClipChildren(false);
            x20Var.addView(x20Var.z1);
        }
        x20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(hm.L(4.0f));
        x20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-hm.L(3.0f));
        if (!this.inPreviewMode && (!hm.O1() || this.Y2 == 0 || F3())) {
            return x20Var;
        }
        x20Var.setOccupyStatusBar(false);
        return x20Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.createView(android.content.Context):android.view.View");
    }

    public final void d3() {
        if (this.L1 != null) {
            float R1 = hm.R1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(R1);
            this.L1.setScaleY(R1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        } else {
            m0d.a(getParentActivity(), new gu(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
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
        this.V3.addListener(new yj3(this, z, (byte) 1));
        this.V3.start();
    }

    @Override
    public final void didReceivedNotification(int r25, int r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (!(dialog instanceof wx0) && super.dismissDialogOnPause(dialog)) {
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
        wx0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (!this.B0 && getMessagesController().L0 && getMessagesController().n3 && this.A0 != null && getMessagesController().U0().isEmpty() && !this.isPaused && getUserConfig().Q && !this.inPreviewMode) {
            SharedPreferences f1 = ye7.f1();
            if (!f1.getBoolean("filterhint", false)) {
                f1.edit().putBoolean("filterhint", true).apply();
                hm.d3(new ai3(this, (byte) 2), 1000L);
            }
        }
    }

    public final void f3() {
        if (hm.O1()) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.p(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                hk3 hk3Var = this.D0;
                if (hk3Var != null) {
                    hk3Var.e0.Q(this.Y1, tLObject);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.f5():void");
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        bw5 bw5Var = this.M0;
        if (bw5Var != null) {
            bw5Var.u();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar != null && aVar.o0) {
            aVar.p(true);
            this.s3 = false;
            s5(true, true);
        }
    }

    public final void g4() {
        presentFragment(new PrivacySettingsActivity());
        hm.f3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = nd6.M0(2131749041, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = hm.S2(nd6.M0(2131749042, null));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder.j(nd6.M0(2131749272, null), new gi3(this, (byte) 5));
                    showDialog(ieVar, new ci3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override
    public final lm5 getBackButtonState() {
        if (!F3() && !this.H3.f) {
            return lm5.b;
        }
        return lm5.a;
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
        ofFloat2.addUpdateListener(new di3(this, (byte) 1));
        this.g4.setInterpolator(r53.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    @Override
    public final java.util.ArrayList getThemeDescriptions() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.getThemeDescriptions():java.util.ArrayList");
    }

    public final void h3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        r6 r = this.actionBar.r(str);
        boolean z = this.X;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new ge0(true));
            asb.s(this.i1, brb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = brb.z8;
            asb.R(imageView2, brb.f0(getThemedColor(i), 1, -1), null, asb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new fi3(this, (byte) 5));
            r.addView(this.i1, dve.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(r.getContext());
        this.j1 = numberTextView;
        int i2 = 18;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(hm.o());
        this.j1.setTextColor(getThemedColor(brb.y8));
        NumberTextView numberTextView2 = this.j1;
        if (!this.X) {
            i2 = 72;
        }
        r.addView(numberTextView2, dve.m(1.0f, 0, -1, i2, 0, 0));
        this.j1.setOnTouchListener(new a12((byte) 5));
        this.m1 = r.g(100, 2131232299, hm.L(48.0f));
        this.n1 = r.g(104, 2131232262, hm.L(48.0f));
        this.o1 = r.g(107, 2131232057, hm.L(48.0f));
        this.l1 = r.h(102, 2131232114, hm.L(48.0f), nd6.M0(2131751531, null));
        r7 h = r.h(0, 2131231248, hm.L(48.0f), nd6.M0(2131754834, null));
        r.addView(new View(getParentActivity()), dve.o(5, -1));
        this.s1 = h.e(105, 2131232057, nd6.M0(2131754133, null));
        this.p1 = h.e(108, 2131232299, nd6.M0(2131751386, null));
        this.q1 = h.e(109, 2131232052, nd6.M0(2131750745, null));
        this.r1 = h.e(110, 2131232335, nd6.M0(2131750643, null));
        this.u1 = h.e(101, 2131232221, nd6.M0(2131748403, null));
        this.t1 = h.e(103, 2131232098, nd6.M0(2131752022, null));
        this.v1 = h.e(106, 2131232073, nd6.M0(2131753653, null));
        this.n1.setOnLongClickListener(new ji3(this, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.h5(long, android.view.View):void");
    }

    public final void i3() {
        int i;
        hk3 hk3Var = this.D0;
        if ((hk3Var != null && hk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        if (this.p2 != null) {
            i = 2;
        } else if (!this.n2) {
            i = 1;
        } else {
            i = 0;
        }
        hk3 hk3Var2 = new hk3(this, getParentActivity(), this, i, this.T0, this.Y2, this.a3, new jcd(this, (byte) 29));
        this.D0 = hk3Var2;
        this.glassEngine.c(hk3Var2);
        ((uk3) this.fragmentView).addView(this.D0, this.C0);
        hk3 hk3Var3 = this.D0;
        hk3Var3.e0.V = new jk3(this);
        hk3Var3.l0.setOnItemClickListener(new gi3(this, (byte) 0));
        this.D0.q0.setOnItemClickListener(new gi3(this, (byte) 1));
        this.D0.x0.setOnItemClickListener(new hi3(this, (byte) 0));
        this.D0.q0.setOnItemLongClickListener(new gi3(this, (byte) 2));
        this.D0.b0.setOnItemClickListener(new gi3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new cj3(this));
        this.D0.setFilteredSearchViewDelegate(new gi3(this, (byte) 4));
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
        v31 K;
        int i = -this.N3;
        this.N3 = i;
        hm.A3(i, view, null);
        xx0.APP_ERROR.a();
        if (j >= 0) {
            str = nec.r(ye7.t1(this.currentAccount).Y1(Long.valueOf(j)));
        } else {
            str = "";
        }
        if (getMessagesController().N3()) {
            K = d41.b0(this).Q(2131624211, 36, hm.S2(nd6.a0(null, null, 2131743383, str)));
        } else {
            K = d41.b0(this).K(2131624211, hm.S2(nd6.a0(null, null, 2131743383, str)), nd6.M0(2131743382, null), new ki3(this, (byte) 3));
        }
        K.j();
    }

    @Override
    public final boolean isLightStatusBar() {
        sj3 sj3Var;
        if (!this.l2 && (sj3Var = this.H3) != null && sj3Var.getFragment() != null) {
            return this.H3.getFragment().isLightStatusBar();
        }
        if (co2.h(getThemedColor(brb.d6)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k15 j() {
        return this.r4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] == null && (parentActivity = getParentActivity()) != null) {
            for (int i = 0; i < 2; i++) {
                undoViewArr[i] = new ck3(this, parentActivity);
                FrameLayout.LayoutParams d = dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
                UndoView undoView = undoViewArr[i];
                int i2 = this.y0 + 1;
                this.y0 = i2;
                ((uk3) this.fragmentView).addView(undoView, i2, d);
            }
        }
    }

    public final void j4() {
        ye7.t1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 != null && this.O3 != z) {
            this.O3 = z;
            int i = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i < al3VarArr.length) {
                    if (z) {
                        al3VarArr[i].a.setScrollbarFadingEnabled(false);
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

    public final void k3(final long j, final long j2, boolean z, final u2c u2cVar) {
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
                        if (fh3.B(j)) {
                            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(getMessagesController().b1(Integer.valueOf((int) (4294967295L & j))).user_id));
                            if (Y1 != null) {
                                M0 = nd6.M0(2131745292, null);
                                b0 = nd6.b0(this.h2, nec.r(Y1));
                                M02 = nd6.M0(2131745336, null);
                            } else {
                                return;
                            }
                        } else if (fh3.D(j)) {
                            if (j == getUserConfig().e()) {
                                M0 = nd6.M0(2131745292, null);
                                b0 = nd6.b0(this.i2, nd6.M0(2131745597, null));
                                M02 = nd6.M0(2131745336, null);
                            } else {
                                TLRPC.User Y12 = getMessagesController().Y1(Long.valueOf(j));
                                if (Y12 != null && this.h2 != null) {
                                    M0 = nd6.M0(2131745292, null);
                                    b0 = nd6.b0(this.h2, nec.r(Y12));
                                    M02 = nd6.M0(2131745336, null);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                            if (N0 != null) {
                                String str = N0.title;
                                if (j2 != 0 && (f = getMessagesController().h4.f(N0.id, j2)) != null) {
                                    str = ((Object) str) + " " + f.title;
                                }
                                if (this.j2 != null) {
                                    M0 = nd6.M0(2131754359, null);
                                    b0 = nd6.b0(this.j2, str);
                                    M02 = nd6.M0(2131754479, null);
                                } else {
                                    M0 = nd6.M0(2131745292, null);
                                    b0 = nd6.b0(this.i2, str);
                                    M02 = nd6.M0(2131745336, null);
                                }
                            } else {
                                return;
                            }
                        }
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = hm.S2(b0);
                        alertDialog$Builder.j(M02, new fe() {
                            @Override
                            public final void v(ie ieVar2, int i2) {
                                bl3.this.k3(j, j2, false, u2cVar);
                            }
                        });
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        if (showDialog(ieVar) == null) {
                            ieVar.show();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 15) {
                    Runnable ag2Var = new ag2(this, j, new n40(this, j, j2, u2cVar, (byte) 2), (byte) 21);
                    if (j < 0) {
                        m5(getMessagesController().N0(Long.valueOf(-j)), ag2Var, null);
                        return;
                    }
                    TLRPC.User Y13 = getMessagesController().Y1(Long.valueOf(j));
                    TLRPC.User Y14 = getMessagesController().Y1(Long.valueOf(this.I));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String a0 = nd6.a0(null, null, 2131754035, nec.k(Y13, true), nec.k(Y14, true));
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = a0;
                    ieVar2.U = TextUtils.concat(hm.S2(nd6.a0(null, null, 2131754036, nec.k(Y13, true), nec.k(Y14, true))));
                    alertDialog$Builder2.j(nd6.a0("Send", null, 2131745336, new Object[0]), new uh2(ag2Var, (byte) 25));
                    alertDialog$Builder2.g(nd6.a0("Cancel", null, 2131752538, new Object[0]), new ou9((byte) 22));
                    showDialog(ieVar2);
                    return;
                } else if (this.E2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mh7.a(j, j2));
                    if (this.E2.q(this, arrayList, null, false, this.L2, this.M2, this.N2, u2cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            if (fh3.D(j)) {
                TLRPC.User Y15 = getMessagesController().Y1(Long.valueOf(j));
                if (!Y15.mutual_contact) {
                    UndoView w3 = w3();
                    if (w3 != null) {
                        w3.j(45, j, null);
                        return;
                    }
                    return;
                }
                user = Y15;
                chat = null;
            } else {
                TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(-j));
                if (de2.N(N02) && de2.w(1, N02)) {
                    chat = N02;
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
            ie ieVar3 = new ie(3, null, getParentActivity());
            TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
            tL_messages_checkHistoryImportPeer.peer = getMessagesController().k1(j);
            getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new xi3(this, ieVar3, user, chat, j, tL_messages_checkHistoryImportPeer));
            try {
                ieVar3.q(300L);
            } catch (Exception unused) {
            }
        }
    }

    public final void k4() {
        ye7.t1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        q5();
    }

    public final void k5(boolean r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.k5(boolean, boolean, boolean, boolean):void");
    }

    public final void l3(Canvas canvas, int i) {
        qm5 qm5Var;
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
                if (f > 0.0f && i2 > 0 && i > 0 && (qm5Var = this.parentLayout) != null) {
                    ((ActionBarLayout) qm5Var).n(canvas, (int) (f * 255.0f * f3), i);
                }
            }
        }
    }

    public final void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        ye7.t1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        Long l;
        if (this.N0 == null && !rha.w) {
            if (!this.L || this.F0.g()) {
                w3a[] w3aVarArr = new w3a[1];
                TLRPC.User f = aec.h(aec.t0).f();
                yoa titleTextView = this.actionBar.getTitleTextView();
                if (titleTextView != null && titleTextView.getRightDrawable() != null) {
                    this.F3.f();
                    Drawable drawable = this.F3.f[0];
                    Rect rect = hm.Q;
                    rect.set(titleTextView.getRightDrawable().getBounds());
                    rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                    int L = (-(this.actionBar.getHeight() - rect.centerY())) - hm.L(16.0f);
                    i = hm.L(4.0f) + (rect.centerX() - hm.L(16.0f));
                    zn znVar = this.G3;
                    if (znVar != null) {
                        znVar.b(rect.centerX(), rect.centerY());
                    }
                    i2 = L;
                } else {
                    i = 0;
                    i2 = 0;
                }
                tj3 tj3Var = new tj3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), w3aVarArr);
                if (f != null && fh3.g(f.emoji_status) > 0) {
                    tj3Var.setExpireDateHint(fh3.g(f.emoji_status));
                }
                Long l2 = this.D3;
                if (l2 != null) {
                    tj3Var.setSelected(l2);
                } else {
                    Drawable drawable2 = this.F3.f[0];
                    if (drawable2 instanceof wm) {
                        l = Long.valueOf(((wm) drawable2).h());
                    } else {
                        l = null;
                    }
                    tj3Var.setSelected(l);
                }
                tj3Var.setSaveState(1);
                tj3Var.y(this.F3, titleTextView);
                uj3 uj3Var = new uj3(this, tj3Var);
                this.N0 = uj3Var;
                w3aVarArr[0] = uj3Var;
                uj3Var.showAsDropDown(this.actionBar, hm.L(16.0f), i2, 48);
                w3aVarArr[0].a();
            }
        }
    }

    public final void m3(long j, boolean z) {
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i < al3VarArr.length) {
                    int childCount = al3VarArr[i].a.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 < childCount) {
                            View childAt = this.f0[i].a.getChildAt(i2);
                            if (childAt instanceof xg3) {
                                xg3 xg3Var = (xg3) childAt;
                                if (xg3Var.getDialogId() == j) {
                                    xg3Var.e0(z, true);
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
        ye7.t1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        q5();
    }

    public final void m5(org.telegram.tgnet.TLRPC.Chat r14, java.lang.Runnable r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.m5(org.telegram.tgnet.TLRPC$Chat, java.lang.Runnable, java.lang.Runnable):void");
    }

    public final void n4(nk0 nk0Var) {
        ArrayList arrayList = nk0Var.c;
        if (arrayList.size() == 1) {
            rz4 rz4Var = new rz4(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
            rz4Var.b1(true);
            showDialog(rz4Var);
            return;
        }
        uy4.g1(false, nk0Var);
    }

    public final void n5(boolean z) {
        al3[] al3VarArr;
        char c;
        char c2;
        int i = 0;
        int i2 = 0;
        while (true) {
            al3VarArr = this.f0;
            if (i2 >= al3VarArr.length) {
                break;
            }
            al3VarArr[i2].a.E0();
            i2++;
        }
        if (z && al3VarArr.length > 1) {
            c = 1;
        } else {
            c = 0;
        }
        int i3 = al3VarArr[c].h;
        if (i3 >= 0 && i3 < getMessagesController().U0().size()) {
            ee7 ee7Var = (ee7) getMessagesController().U0().get(this.f0[c].h);
            boolean d = ee7Var.d();
            al3[] al3VarArr2 = this.f0;
            if (d) {
                al3 al3Var = al3VarArr2[c];
                al3Var.s = this.T0;
                xk3 xk3Var = al3Var.a;
                int i4 = xk3.C3;
                xk3Var.F1();
            } else {
                if (al3VarArr2[c ^ 1].s == 7) {
                    al3VarArr2[c].s = 8;
                } else {
                    al3VarArr2[c].s = 7;
                }
                al3VarArr2[c].a.setScrollEnabled(true);
                ye7 messagesController = getMessagesController();
                if (this.f0[c].s == 8) {
                    c2 = 1;
                } else {
                    c2 = 0;
                }
                ee7[] ee7VarArr = messagesController.N;
                ee7 ee7Var2 = ee7VarArr[c2];
                if (ee7Var2 != ee7Var) {
                    ee7VarArr[c2] = ee7Var;
                    int i5 = c2 ^ 1;
                    if (ee7VarArr[i5] == ee7Var) {
                        ee7VarArr[i5] = null;
                    }
                    if (ee7VarArr[c2] == null) {
                        if (ee7Var2 != null) {
                            ee7Var2.k.clear();
                            ee7Var2.l.clear();
                        }
                    } else {
                        messagesController.i5(null);
                    }
                }
            }
            al3[] al3VarArr3 = this.f0;
            if (al3VarArr3.length > 1) {
                al3VarArr3[1].F = ee7Var.p;
            }
            al3 al3Var2 = al3VarArr3[c];
            fj3 fj3Var = al3Var2.d;
            fj3Var.h = al3Var2.s;
            fj3Var.f();
            al3 al3Var3 = this.f0[c];
            bj3 bj3Var = al3Var3.c;
            if (al3Var3.s == 0 && y3() && this.f0[c].w == 2) {
                i = 1;
            }
            bj3Var.g1(i, (int) this.O);
            M2(this.f0[c]);
        }
    }

    public final java.util.ArrayList o3(int r11, int r12, int r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.o3(int, int, int, boolean):java.util.ArrayList");
    }

    public final void o4() {
        pk0 a = pk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        nk0 nk0Var = a.c;
        if (nk0Var != null && !set.contains(nk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = ye7.t1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            op7.f(i).k(op7.j5, new Object[0]);
        }
        ye7.t1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        v31 G = d41.b0(this).G(2131624034, 4, nd6.M0(2131753291, null));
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
        wy9 wy9Var = this.a0;
        if (wy9Var != null && wy9Var.getVisibility() != 8) {
            f = this.a0.getMeasuredHeight();
        } else {
            f = 0.0f;
        }
        if (this.L) {
            f2 = hm.L(81.0f);
        } else {
            f2 = 0.0f;
        }
        boolean z = this.L;
        float f11 = this.O;
        float f12 = this.z1;
        if (z) {
            f3 = (f * f12) + te4.A(1.0f, f12, f2, f11);
            f4 = this.z3;
        } else {
            f3 = (f * f12) + f11;
            f4 = this.z3;
        }
        float f13 = f3 + f4 + this.U;
        nk3 nk3Var = this.Y;
        if (nk3Var != null && nk3Var.getVisibility() == 0) {
            f5 = this.Y.getAlpha();
        } else {
            f5 = 0.0f;
        }
        float L = hm.L(4.0f) * f5;
        ok3 ok3Var = this.A0;
        if (ok3Var != null) {
            ok3Var.setTranslationY(f13 - L);
            f7 = this.A0.getAlpha();
            f8 = (this.A0.getUnreadOnlyBannerHeight() + hm.L(43.0f)) * f7;
            f6 = f13 + f8;
        } else {
            f6 = f13;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        el3 el3Var = this.L1;
        if (el3Var != null) {
            float f14 = f6 - L;
            int i2 = -hm.L(3.0f);
            if (this.b0 == null) {
                i = hm.L(44.0f);
            } else {
                i = 0;
            }
            el3Var.setTranslationY(hm.R1(f14, i2 - i, this.b.e));
            f9 = this.L1.getMetadata().c.a;
            f10 = this.L1.c(0.0f);
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        dl3 dl3Var = this.M1;
        if (dl3Var != null) {
            dl3Var.setTranslationY(f13 - L);
            float U1 = hm.U1(Math.min(f9, f7), hm.L(7.0f), hm.L(50.0f));
            dl3 dl3Var2 = this.M1;
            float min = Math.min(hm.L(40.0f), (f10 + f8) - U1);
            Matrix matrix = dl3Var2.b;
            if (dl3Var2.e != U1 || dl3Var2.f != min) {
                dl3Var2.e = U1;
                dl3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, U1);
                LinearGradient linearGradient = dl3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                dl3Var2.invalidate();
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
                hk3 hk3Var = this.D0;
                if (hk3Var != null) {
                    hk3Var.T();
                    return false;
                }
            }
        } else {
            bw5 bw5Var = this.M0;
            if (bw5Var != null) {
                if (z) {
                    bw5Var.u();
                    this.M0 = null;
                    return false;
                }
            } else {
                ok3 ok3Var = this.A0;
                if (ok3Var != null && ok3Var.n) {
                    if (z) {
                        ok3Var.setIsEditing(false);
                        d5(false);
                        return false;
                    }
                } else {
                    a aVar = this.actionBar;
                    if (aVar != null && aVar.z()) {
                        if (z) {
                            hk3 hk3Var2 = this.D0;
                            if (hk3Var2 != null && hk3Var2.getVisibility() == 0) {
                                this.D0.S(false);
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
                        ok3 ok3Var2 = this.A0;
                        if (ok3Var2 != null && ok3Var2.getVisibility() == 0 && !this.j3) {
                            ok3 ok3Var3 = this.A0;
                            if (!ok3Var3.Q && !this.o3) {
                                ArrayList arrayList = ok3Var3.h;
                                if (!arrayList.isEmpty() && ok3Var3.M != ((gh4) arrayList.get(0)).a) {
                                    if (z) {
                                        ok3 ok3Var4 = this.A0;
                                        ArrayList arrayList2 = ok3Var4.h;
                                        if (!arrayList2.isEmpty()) {
                                            ok3Var4.i((gh4) arrayList2.get(0), 0);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        ij3 ij3Var = this.D1;
                        if (ij3Var != null && ij3Var.V0()) {
                            if (z) {
                                this.D1.N0(true);
                            }
                        } else {
                            pj3 pj3Var = this.F0;
                            if (pj3Var.P == 0 && pj3Var.T.K0() != 0) {
                                pj3Var.h.A0(0);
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
        ok3 ok3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.p(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                hk3 hk3Var = this.D0;
                if (hk3Var != null) {
                    hk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (ok3Var = this.A0) != null && ok3Var.getVisibility() == 0 && this.r.f) {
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
        ei5 ei5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences f1 = ye7.f1();
            boolean z = f1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                ye7.f1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                f1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (ei5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            ei5Var.w();
        }
        hm.d3(new ki3(this, (byte) 11), 200L);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bw5 bw5Var = this.M0;
        if (bw5Var != null) {
            bw5Var.u();
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ie ieVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (ieVar = this.V1) != null && dialog == ieVar && getParentActivity() != null) {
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
                this.b3 = getMessagesController().N0(Long.valueOf(this.a3));
                this.c3 = getMessagesController().O0(this.a3);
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
            this.W1 = ye7.g1().getBoolean("askAboutContacts", true);
            rha.t();
        }
        op7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new nba(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.e(op7.l4);
            if (!this.n2) {
                this.L3.e(op7.L4);
                this.L3.e(op7.D4);
                this.L3.b(op7.Q2);
                this.L3.b(op7.d2);
            }
            nba nbaVar = this.L3;
            nbaVar.b(op7.r);
            nbaVar.b(op7.N2);
            nbaVar.b(op7.O2);
            nbaVar.b(op7.P2);
            nbaVar.b(2);
            nbaVar.b(op7.Y);
            nbaVar.b(op7.N);
            nbaVar.b(op7.H2);
            nbaVar.b(op7.h0);
            nbaVar.b(op7.f0);
            nbaVar.b(op7.I);
            nbaVar.b(op7.J);
            nbaVar.b(op7.L);
            nbaVar.b(op7.P0);
            nbaVar.b(op7.s0);
            nbaVar.b(op7.t5);
            nbaVar.b(op7.S0);
            nbaVar.b(op7.T1);
            nbaVar.b(op7.e5);
            nbaVar.b(op7.J2);
            nbaVar.b(op7.d0);
            nbaVar.b(op7.s1);
            nbaVar.b(op7.b5);
            nbaVar.b(op7.c5);
            nbaVar.b(op7.M);
            nbaVar.b(op7.p5);
            nbaVar.b(op7.i5);
            this.L3.e(op7.n0);
        }
        nba nbaVar2 = this.L3;
        nbaVar2.b(op7.v);
        nbaVar2.b(op7.V4);
        nbaVar2.b(op7.d5);
        nbaVar2.b(op7.T);
        nbaVar2.b(op7.O4);
        nbaVar2.b(op7.w5);
        nbaVar2.b(op7.y5);
        nbaVar2.b(op7.a3);
        nbaVar2.b(op7.e3);
        nbaVar2.b(op7.j5);
        nbaVar2.b(op7.z3);
        nbaVar2.b(op7.B3);
        nbaVar2.b(op7.V5);
        nbaVar2.b(op7.W5);
        nbaVar2.b(op7.R3);
        nbaVar2.b(op7.S3);
        if (this.T0 == 0) {
            this.L3.b(op7.C5);
            this.L3.b(op7.P1);
        }
        x4(getAccountInstance());
        z8b P1 = getMessagesController().P1();
        if (!P1.A) {
            P1.V();
            if (!P1.s) {
                ConnectionsManager.getInstance(P1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new d8b(P1, (byte) 4));
            }
        }
        getMessagesController().k3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            la3 la3Var = this.X3;
            if (la3Var.getParent() != null) {
                ((ViewGroup) la3Var.getParent()).removeView(la3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            z8b P12 = getMessagesController().P1();
            if (P12.z) {
                P12.S(true);
            }
        } else {
            getMessagesController().P1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            gw9 G1 = getMessagesController().G1();
            if (!G1.e) {
                G1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().f3(0, this.a3, true);
        }
        pk0 a = pk0.a(this.currentAccount);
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
                boolean z2 = f21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new zf(a, (byte) 3));
            }
        }
        if (this.X) {
            i = hm.L(72.0f);
        } else {
            i = 0;
        }
        this.o4 = i;
        if (this.X) {
            i2 = hm.L(64.0f);
        }
        this.p4 = i2;
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        hm.r(this.T3);
        hm.r(this.Q3);
        this.P3.y();
        super.onFragmentDestroy();
        nba nbaVar = this.L3;
        if (nbaVar != null) {
            nbaVar.a();
            this.L3 = null;
        }
        ij3 ij3Var = this.D1;
        if (ij3Var != null) {
            ij3Var.i1();
        }
        mha mhaVar = this.I2;
        if (mhaVar != null) {
            mhaVar.j();
        }
        ye3 ye3Var = this.J2;
        if (ye3Var != null) {
            hm.r(ye3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = uz4.l1;
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ij3 ij3Var = this.D1;
            int i = 0;
            if (ij3Var != null && ij3Var.V0()) {
                this.fragmentView.setTranslationY(f);
                while (true) {
                    al3[] al3VarArr = this.f0;
                    if (i >= al3VarArr.length) {
                        break;
                    }
                    al3VarArr[i].setTranslationY(0.0f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(0.0f);
                    v31 v31Var = this.q3;
                    if (v31Var != null) {
                        v31Var.l();
                    }
                }
                hk3 hk3Var = this.D0;
                if (hk3Var != null) {
                    hk3Var.setTranslationY(this.J0);
                    return;
                }
                return;
            }
            while (true) {
                al3[] al3VarArr2 = this.f0;
                if (i >= al3VarArr2.length) {
                    break;
                }
                al3VarArr2[i].setTranslationY(f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(f);
                v31 v31Var2 = this.q3;
                if (v31Var2 != null) {
                    v31Var2.l();
                }
            }
            hk3 hk3Var2 = this.D0;
            if (hk3Var2 != null) {
                hk3Var2.setTranslationY(this.K0 + this.J0);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        hm.r(this.Q3);
        this.P3.y();
        v31 v31Var = this.T;
        if (v31Var != null) {
            v31Var.b();
            this.T = null;
        }
        sj3 sj3Var = this.H3;
        if (sj3Var != null) {
            sj3Var.r = true;
            zj3 zj3Var = sj3Var.a;
            if (zj3Var != null) {
                zj3Var.onPause();
            }
        }
        bw5 bw5Var = this.M0;
        if (bw5Var != null) {
            bw5Var.u();
        }
        ij3 ij3Var = this.D1;
        if (ij3Var != null) {
            ij3Var.k1();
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
            al3[] al3VarArr = this.f0;
            if (i < al3VarArr.length) {
                al3VarArr[i].d.getClass();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ac0 ac0Var;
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
                                nr7.n(this.currentAccount).Y();
                                break;
                            } else {
                                xq7.E0();
                                continue;
                            }
                        case 1:
                            if (iArr[i2] == 0) {
                                dp5.z().e(null);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (iArr[i2] == 0) {
                                hm.c3(new ki3(this, (byte) 10));
                                getContactsController().l();
                                continue;
                            } else {
                                SharedPreferences.Editor edit = ye7.g1().edit();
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
            if (Build.VERSION.SDK_INT >= 30 && (ac0Var = FilesMigrationService.e) != null) {
                ac0Var.E0();
            }
        }
    }

    @Override
    public final void onResume() {
        boolean z;
        bl3 bl3Var;
        al3 al3Var;
        fj3 fj3Var;
        boolean z2;
        boolean z3;
        boolean z4;
        a0a a0aVar;
        tb tbVar;
        super.onResume();
        w4();
        pj3 pj3Var = this.F0;
        char c = 0;
        if (pj3Var != null) {
            ArrayList arrayList = pj3Var.y;
            z8b z8bVar = pj3Var.s;
            z8bVar.k(z8bVar.g);
            z8bVar.k(z8bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = z8bVar.x(((vh3) arrayList.get(i)).c);
                if (x != null) {
                    z8bVar.Z(x);
                }
            }
        }
        sj3 sj3Var = this.H3;
        if (sj3Var != null) {
            sj3Var.r = false;
            zj3 zj3Var = sj3Var.a;
            if (zj3Var != null) {
                zj3Var.onResume();
            }
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i2 >= al3VarArr.length) {
                    break;
                }
                al3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    al3[] al3VarArr2 = this.f0;
                    if (i3 >= al3VarArr2.length) {
                        break;
                    }
                    al3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        ij3 ij3Var = this.D1;
        if (ij3Var != null) {
            ij3Var.l1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        hk3 hk3Var = this.D0;
        if (hk3Var != null && (a0aVar = hk3Var.e0) != null) {
            a0aVar.f();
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
                if ((i4 <= 28 || f21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                bl3Var = this;
                bw2 bw2Var = new bw2(bl3Var, z4, z2, z3, parentActivity);
                if (bl3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                hm.d3(bw2Var, j);
            } else {
                bl3Var = this;
            }
        } else {
            bl3Var = this;
            if (!bl3Var.n2 && bl3Var.Y2 == 0 && bl3Var.a3 == 0 && q6f.b() && !q6f.a()) {
                if (bl3Var.getParentActivity() != null) {
                    if (!ye7.g1().getBoolean("askedAboutMiuiLockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getParentActivity());
                        int i5 = brb.L5;
                        alertDialog$Builder.l(2131624116, 72, bl3Var.getThemedColor(i5), null);
                        alertDialog$Builder.m(i5, bl3Var.getResourceProvider());
                        String M0 = nd6.M0(2131746993, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.U = M0;
                        alertDialog$Builder.j(nd6.M0(2131746995, null), new gi3(bl3Var, (byte) 8));
                        alertDialog$Builder.g(nd6.M0(2131751705, null), new lb3((byte) 17));
                        bl3Var.showDialog(ieVar);
                    }
                } else {
                    return;
                }
            } else if (bl3Var.Y2 == 0 && bl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (bl3Var.getParentActivity() != null) {
                    if (!ye7.g1().getBoolean("askedAboutFSILockscreen", false)) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bl3Var.getParentActivity());
                        int i6 = brb.L5;
                        alertDialog$Builder2.l(2131624116, 72, bl3Var.getThemedColor(i6), null);
                        alertDialog$Builder2.m(i6, bl3Var.getResourceProvider());
                        String M02 = nd6.M0(2131747009, null);
                        ie ieVar2 = alertDialog$Builder2.a;
                        ieVar2.U = M02;
                        alertDialog$Builder2.j(nd6.M0(2131746995, null), new gi3(bl3Var, (byte) 9));
                        alertDialog$Builder2.g(nd6.M0(2131751705, null), new lb3((byte) 18));
                        bl3Var.showDialog(ieVar2);
                    }
                } else {
                    return;
                }
            }
        }
        bl3Var.e5();
        if (bl3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                al3[] al3VarArr3 = bl3Var.f0;
                if (i7 >= al3VarArr3.length) {
                    break;
                }
                al3 al3Var2 = al3VarArr3[i7];
                if (al3Var2.s == 0 && al3Var2.w == 2 && al3Var2.c.K0() == 0 && bl3Var.y3()) {
                    bl3Var.f0[i7].c.g1(1, (int) bl3Var.O);
                }
                al3[] al3VarArr4 = bl3Var.f0;
                if (i7 == 0) {
                    al3VarArr4[i7].d.getClass();
                } else {
                    al3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        bl3Var.g5();
        bl3Var.setBulletinDelegate(new s20(bl3Var, (byte) 9));
        if (bl3Var.s3) {
            hm.V2(bl3Var.getParentActivity(), bl3Var.classGuid);
        }
        bl3Var.G5(0, false);
        bl3Var.w5(false, true);
        bl3Var.E5(false);
        bl3Var.N2();
        bl3Var.X2();
        if (bl3Var.A0 != null && (al3Var = bl3Var.f0[0]) != null && (fj3Var = al3Var.d) != null) {
            int i8 = fj3Var.h;
            if (i8 == 7 || i8 == 8) {
                ee7[] ee7VarArr = bl3Var.getMessagesController().N;
                if (i8 != 7) {
                    c = 1;
                }
                ee7 ee7Var = ee7VarArr[c];
                if (ee7Var != null) {
                    bl3Var.A0.k(ee7Var.o);
                }
            }
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (rha.o() <= 0) {
            boolean z2 = f21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(brb.d6));
            H2();
            r5();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tb tbVar;
        bl3 bl3Var;
        sj3 sj3Var = this.H3;
        if (sj3Var != null && sj3Var.c()) {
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
        if (!z && (bl3Var = this.Z2) != null) {
            bl3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        sj3 sj3Var = this.H3;
        if (sj3Var != null && sj3Var.c()) {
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
            v31 I = d41.b0(this).I(2131624034, nd6.M0(2131746553, null), nd6.M0(2131746552, null));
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
                String M0 = nd6.M0(2131746549, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131746550, null);
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                showDialog(ieVar);
                return;
            }
            return;
        }
        ht2.v(null, 2131743502, d41.b0(this), 2131624012, 36);
    }

    public final void p5(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.p5(boolean):void");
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
                al3[] al3VarArr = this.f0;
                if (i >= al3VarArr.length) {
                    break;
                }
                al3VarArr[i].d.getClass();
                i++;
            }
        }
        ei5 ei5Var = this.q0;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
        ei5 ei5Var2 = this.r0;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
        v31.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return hm.L(48.0f) + hm.L(81.0f);
        }
        return hm.L(48.0f);
    }

    public final void q4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
        updatebirthday.flags |= 1;
        updatebirthday.birthday = tL_birthday;
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        if (Z1 != null) {
            tL_birthday2 = Z1.birthday;
            Z1.flags2 |= 32;
            Z1.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().k2();
        getConnectionsManager().sendRequest(updatebirthday, new fo0(this, Z1, tL_birthday2, (byte) 21), 1024);
        ye7.t1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    public final void q5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.q5():void");
    }

    public final int r3() {
        if (this.L) {
            return hm.L(81.0f);
        }
        return 0;
    }

    public final void r4() {
        ye7.t1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        v31 K = d41.b0(this).K(2131623982, nd6.M0(2131753675, null), nd6.M0(2131745191, null), new ai3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        az9 az9Var;
        xk3 xk3Var;
        boolean z;
        int i;
        try {
            ij3 ij3Var = this.D1;
            if (ij3Var != null && ij3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(brb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(brb.y8));
            }
            ok3 ok3Var = this.A0;
            int i2 = 0;
            if (ok3Var != null && (ok3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                if (aVar != null && aVar.z()) {
                    z = true;
                } else {
                    z = false;
                }
                GradientDrawable gradientDrawable = (GradientDrawable) this.A0.getSelectorDrawable();
                if (z) {
                    i = brb.xi;
                } else {
                    i = brb.K8;
                }
                gradientDrawable.setColor(getThemedColor(i));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.M(getThemedColor(brb.Q8), false);
                    this.actionBar.M(getThemedColor(brb.R8), true);
                }
                if (this.actionBar.z()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(brb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    al3[] al3VarArr = this.f0;
                    if (i2 >= al3VarArr.length) {
                        break;
                    }
                    al3 al3Var = al3VarArr[i2];
                    if (al3Var != null && (xk3Var = al3Var.a) != null) {
                        xk3Var.setGlowColor(getThemedColor(brb.d6));
                    }
                    i2++;
                }
            }
            hk3 hk3Var = this.D0;
            if (hk3Var != null && (az9Var = hk3Var.b0) != null) {
                az9Var.setGlowColor(getThemedColor(brb.d6));
            }
            kj3 kj3Var = this.E1;
            if (kj3Var != null) {
                kj3Var.setScrimViewBackgroundColor(getThemedColor(brb.d6));
            }
            ei5 ei5Var = this.q0;
            if (ei5Var != null) {
                ei5Var.i(getThemedColor(brb.wj));
            }
            ei5 ei5Var2 = this.r0;
            if (ei5Var2 != null) {
                ei5Var2.i(getThemedColor(brb.wj));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final ee7 s3(al3 al3Var) {
        char c;
        if (al3Var != null) {
            int i = al3Var.s;
            if (i == 7 || i == 8) {
                ee7[] ee7VarArr = getMessagesController().N;
                if (al3Var.s == 8) {
                    c = 1;
                } else {
                    c = 0;
                }
                return ee7VarArr[c];
            }
            return null;
        }
        return null;
    }

    public final void s4() {
        ye7.t1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        v31 G = d41.b0(this).G(2131624034, 4, nd6.M0(2131753291, null));
        G.j = 5000;
        G.j();
    }

    public final void s5(boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.s5(boolean, boolean):void");
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            if (this.H0 && !z) {
                pj3Var.setVisibility(0);
            } else {
                pj3Var.setVisibility(8);
            }
        }
        v5(true);
        q5();
    }

    @Override
    public final void setTitleOverlayText(java.lang.String r5, int r6, java.lang.Runnable r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.setTitleOverlayText(java.lang.String, int, java.lang.Runnable):void");
    }

    public final float t3() {
        sj3 sj3Var = this.H3;
        if (sj3Var != null && sj3Var.c()) {
            return this.H3.e;
        }
        return 0.0f;
    }

    public final void t4() {
        ye7.t1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        q5();
    }

    public final void t5(boolean r11, java.util.ArrayList r12, java.util.ArrayList r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.t5(boolean, java.util.ArrayList, java.util.ArrayList, boolean, boolean):void");
    }

    @Override
    public final void u() {
        R4(true, true);
    }

    public final float u3() {
        return -hm.U1(this.b.e, hm.L(4.0f), hm.L(48.0f));
    }

    public final void u4() {
        String str;
        ye7 t1 = ye7.t1(this.currentAccount);
        if (this.C3) {
            str = "PREMIUM_UPGRADE";
        } else {
            str = "PREMIUM_ANNUAL";
        }
        t1.w4(0L, str);
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.setTranslationY(f);
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.setTranslationY(f - hm.L(52.0f));
            ei5 ei5Var = this.q0;
            if (ei5Var != null) {
                ei5Var.setTranslationY(f - hm.L(52.0f));
            }
        }
    }

    public final z8b v3() {
        return getMessagesController().P1();
    }

    public final void v4() {
        ye7.t1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.e(z2, z);
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.e(z2, z);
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
            uk3 uk3Var = (uk3) this.fragmentView;
            uk3Var.removeView(undoViewArr[0]);
            uk3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void w4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.w4():void");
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
                        if (getFileLoader().S(((s67) getDownloadController().H.get(i2)).S0())) {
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
                        i = 2131748330;
                    } else {
                        i = 2131748329;
                    }
                } else {
                    i = 2131748328;
                }
                a8Var.setSubtext(nd6.M0(i, null));
                this.o0.b(z5, z4, z);
            }
        }
    }

    public final ee7 x3() {
        al3[] al3VarArr = this.f0;
        if (al3VarArr != null && al3VarArr[0] != null) {
            ArrayList U0 = getMessagesController().U0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < U0.size()) {
                return (ee7) U0.get(i);
            }
        }
        return null;
    }

    public final void x5() {
        int i;
        int i2;
        if (this.u3 && this.actionBar != null) {
            if (this.Y2 == 0 && this.a3 == 0) {
                i = brb.v8;
            } else {
                i = brb.O8;
            }
            int themedColor = getThemedColor(i);
            a aVar = this.actionBar;
            int i3 = brb.y8;
            aVar.I(co2.f(this.z1, themedColor, getThemedColor(i3)), false);
            this.actionBar.I(co2.f(this.z1, getThemedColor(i3), getThemedColor(i3)), true);
            if (this.Y2 == 0 && this.a3 == 0) {
                i2 = brb.t8;
            } else {
                i2 = brb.N8;
            }
            int themedColor2 = getThemedColor(i2);
            this.actionBar.H(co2.f(this.z1, themedColor2, getThemedColor(brb.z8)), false);
        }
    }

    public final boolean y3() {
        if (!this.n2 && this.T0 == 0 && this.a3 == 0 && this.Y2 == 0) {
            ye7 messagesController = getMessagesController();
            messagesController.getClass();
            if (rha.m1 && messagesController.R.f(2305843009213693953L) != null) {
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
        if ((!this.actionBar.z() || this.actionBar.A(null)) && H4(this.f0[0], dialog)) {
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
        if (getMessagesController().w2(j2) || getMessagesController().D2(j2)) {
            ye7 messagesController = getMessagesController();
            nh7 messagesStorage = messagesController.getMessagesStorage();
            cc7 cc7Var = new cc7(messagesController, j2);
            aq3 aq3Var = messagesStorage.a;
            ag2 ag2Var = new ag2(messagesStorage, j2, cc7Var, (byte) 5);
            j2 = j2;
            aq3Var.c(ag2Var);
        }
        getMessagesController().x3(j2, 0L);
        ye7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.s3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        mha mhaVar;
        int i;
        ij3 ij3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ij3Var != null) {
            this.n.a(!arrayList.isEmpty(), true);
            z5();
            if (arrayList.isEmpty()) {
                if (this.T0 == 3 && this.h2 == null) {
                    i = 2131750503;
                } else {
                    i = 2131745365;
                }
                String M0 = nd6.M0(i, null);
                boolean z = this.W3;
                boolean isEmpty = arrayList.isEmpty();
                a aVar = this.actionBar;
                if (z == isEmpty) {
                    aVar.setTitle(M0);
                } else {
                    aVar.O(M0, true, 350L, r53.h);
                }
                if (this.D1.getTag() != null) {
                    this.D1.O0(false, false, false);
                    this.D1.U();
                    this.D1.setTag(null);
                    this.fragmentView.requestLayout();
                }
            } else {
                if (this.D1.getTag() == null) {
                    if (!z3() && this.G2 == null) {
                        this.D1.setFieldText("");
                    }
                    this.D1.setTag(1);
                    if (!this.c4 && (mhaVar = this.I2) != null) {
                        this.c4 = true;
                        String M02 = nd6.M0(2131745125, null);
                        mhaVar.j();
                        mhaVar.G = M02;
                        ((yoa) mhaVar.a[0].f).l(M02, false);
                        xy9 xy9Var = new xy9(mhaVar, (byte) 22);
                        mhaVar.H = xy9Var;
                        hm.d3(xy9Var, 1000L);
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
                    long N1 = getMessagesController().N1(longValue);
                    if (N1 <= 0 && longValue > 0) {
                        N1 = fh3.j(getMessagesController().Q2(longValue));
                    }
                    j += N1;
                }
                this.E1.i(i2, j, true);
                this.D1.O2();
                boolean z2 = this.W3;
                boolean isEmpty2 = arrayList.isEmpty();
                a aVar2 = this.actionBar;
                if (z2 == isEmpty2) {
                    aVar2.setTitle(nd6.G(arrayList.size(), "Recipient", new Object[0]));
                } else {
                    aVar2.O(nd6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, r53.h);
                }
            }
            this.W3 = arrayList.isEmpty();
        } else if (this.T0 == 10) {
            B3(arrayList.isEmpty());
        }
    }

    @Override
    public final k15 z() {
        return this.s4;
    }

    public final boolean z3() {
        ArrayList arrayList = this.F2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean z4(org.telegram.tgnet.TLRPC.Chat r6, org.telegram.tgnet.TLRPC.User r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl3.z4(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):boolean");
    }

    public final void z5() {
        mha mhaVar = this.I2;
        if (mhaVar != null) {
            int i = this.currentAccount;
            mhaVar.h(i);
            mhaVar.d = aec.h(k5.a(i).a).e();
            ArrayList arrayList = mhaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ex3 ex3Var = mhaVar.a[0];
            if (mhaVar.b == 1) {
                ((yoa) ex3Var.e).l(mhaVar.c(ex3Var), false);
            }
        }
    }

    @Override
    public final void F() {
    }
}
